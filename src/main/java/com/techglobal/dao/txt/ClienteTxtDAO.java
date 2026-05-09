package com.techglobal.dao.txt;

import com.techglobal.connection.TxtConfig;
import com.techglobal.dao.ClienteDAO;
import com.techglobal.model.Cliente;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteTxtDAO implements ClienteDAO {

    private void ensureFile() throws IOException {
        new File(TxtConfig.BASE_PATH).mkdirs();
        File f = new File(TxtConfig.CLIENTES_FILE);
        if (!f.exists()) f.createNewFile();
    }

    @Override
    public void insertar(Cliente c) throws Exception {
        ensureFile();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TxtConfig.CLIENTES_FILE, true))) {
            bw.write(toLine(c));
            bw.newLine();
        }
    }

    @Override
    public List<Cliente> listar() throws Exception {
        ensureFile();
        List<Cliente> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(TxtConfig.CLIENTES_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                Cliente c = fromLine(line);
                if (c != null) lista.add(c);
            }
        }
        return lista;
    }

    @Override
    public Cliente buscarPorRuc(String ruc) throws Exception {
        for (Cliente c : listar()) {
            if (c.getRuc().equals(ruc)) return c;
        }
        return null;
    }

    @Override
    public void actualizar(Cliente nuevo) throws Exception {
        List<Cliente> lista = listar();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TxtConfig.CLIENTES_FILE, false))) {
            for (Cliente c : lista) {
                bw.write(toLine(c.getRuc().equals(nuevo.getRuc()) ? nuevo : c));
                bw.newLine();
            }
        }
    }

    @Override
    public void eliminar(String ruc) throws Exception {
        List<Cliente> lista = listar();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TxtConfig.CLIENTES_FILE, false))) {
            for (Cliente c : lista) {
                if (!c.getRuc().equals(ruc)) {
                    bw.write(toLine(c));
                    bw.newLine();
                }
            }
        }
    }

    // ── helpers ──────────────────────────────────────────

    private String toLine(Cliente c) {
        return c.getRuc() + "|" + c.getRazonSocial() + "|" + c.getFechaRegistro() + "|" + c.getIdRubro();
    }

    private Cliente fromLine(String line) {
        if (line == null || line.trim().isEmpty()) return null;
        String[] p = line.split("\\|", -1);
        if (p.length < 4) return null;
        return new Cliente(p[0].trim(), p[1].trim(), p[2].trim(), p[3].trim(), "TXT");
    }
}
