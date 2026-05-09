package com.techglobal.dao.mongo;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.techglobal.connection.MongoConnection;
import com.techglobal.dao.ClienteDAO;
import com.techglobal.model.Cliente;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class ClienteMongoDAO implements ClienteDAO {

    private MongoCollection<Document> col() {
        return MongoConnection.getDatabase().getCollection("clientes");
    }

    @Override
    public void insertar(Cliente c) throws Exception {
        col().insertOne(new Document("ruc", c.getRuc())
                .append("razon_social",   c.getRazonSocial())
                .append("fecha_registro", c.getFechaRegistro())
                .append("id_rubro",       c.getIdRubro()));
    }

    @Override
    public List<Cliente> listar() throws Exception {
        List<Cliente> lista = new ArrayList<>();
        for (Document d : col().find()) {
            lista.add(fromDoc(d));
        }
        return lista;
    }

    @Override
    public Cliente buscarPorRuc(String ruc) throws Exception {
        Document d = col().find(Filters.eq("ruc", ruc)).first();
        return d == null ? null : fromDoc(d);
    }

    @Override
    public void actualizar(Cliente c) throws Exception {
        col().updateOne(
            Filters.eq("ruc", c.getRuc()),
            Updates.combine(
                Updates.set("razon_social",   c.getRazonSocial()),
                Updates.set("fecha_registro", c.getFechaRegistro()),
                Updates.set("id_rubro",       c.getIdRubro())
            )
        );
    }

    @Override
    public void eliminar(String ruc) throws Exception {
        col().deleteOne(Filters.eq("ruc", ruc));
    }

    // ── helper ──────────────────────────────────────────

    private Cliente fromDoc(Document d) {
        return new Cliente(
            d.getString("ruc"),
            d.getString("razon_social"),
            d.getString("fecha_registro"),
            d.getString("id_rubro"),
            "MONGO"
        );
    }
}
