package com.techglobal.dao.txt;

import com.techglobal.connection.TxtConfig;
import com.techglobal.dao.RubroDAO;
import com.techglobal.model.Rubro;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class RubroTxtDAO implements RubroDAO {

    private void ensureFile() throws IOException {
        new File(TxtConfig.BASE_PATH).mkdirs();
        File f = new File(TxtConfig.RUBROS_FILE);
        if (!f.exists()) f.createNewFile();
    }

    @Override
    public void insertar(Rubro r) throws Exception {
        ensureFile();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TxtConfig.RUBROS_FILE, true))) {
            bw.write(toLine(r));
            bw.newLine();
        }
    }

    @Override
    public List<Rubro> listar() throws Exception {
        ensureFile();
        List<Rubro> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(TxtConfig.RUBROS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                Rubro r = fromLine(line);
                if (r != null) lista.add(r);
            }
        }
        return lista;
    }

    @Override
    public Rubro buscarPorId(String idRubro) throws Exception {
        for (Rubro r : listar()) {
            if (r.getIdRubro().equals(idRubro)) return r;
        }
        return null;
    }

    @Override
    public void actualizar(Rubro nuevo) throws Exception {
        List<Rubro> lista = listar();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TxtConfig.RUBROS_FILE, false))) {
            for (Rubro r : lista) {
                bw.write(toLine(r.getIdRubro().equals(nuevo.getIdRubro()) ? nuevo : r));
                bw.newLine();
            }
        }
    }

    @Override
    public void eliminar(String idRubro) throws Exception {
        List<Rubro> lista = listar();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TxtConfig.RUBROS_FILE, false))) {
            for (Rubro r : lista) {
                if (!r.getIdRubro().equals(idRubro)) {
                    bw.write(toLine(r));
                    bw.newLine();
                }
            }
        }
    }

    // ── helpers ──────────────────────────────────────────

    private String toLine(Rubro r) {
        return r.getIdRubro() + "|" + r.getDescripcion() + "|" + r.getSector() + "|" + r.getNivelRiesgo();
    }

    private Rubro fromLine(String line) {
        if (line == null || line.trim().isEmpty()) return null;
        String[] p = line.split("\\|", -1);
        if (p.length < 4) return null;
        return new Rubro(p[0].trim(), p[1].trim(), p[2].trim(), p[3].trim(), "TXT");
    }
}
