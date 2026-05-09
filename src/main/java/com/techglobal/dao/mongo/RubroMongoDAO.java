package com.techglobal.dao.mongo;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.techglobal.connection.MongoConnection;
import com.techglobal.dao.RubroDAO;
import com.techglobal.model.Rubro;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class RubroMongoDAO implements RubroDAO {

    private MongoCollection<Document> col() {
        return MongoConnection.getDatabase().getCollection("rubros");
    }

    @Override
    public void insertar(Rubro r) throws Exception {
        col().insertOne(new Document("id_rubro",     r.getIdRubro())
                .append("descripcion",  r.getDescripcion())
                .append("sector",       r.getSector())
                .append("nivel_riesgo", r.getNivelRiesgo()));
    }

    @Override
    public List<Rubro> listar() throws Exception {
        List<Rubro> lista = new ArrayList<>();
        for (Document d : col().find()) {
            lista.add(fromDoc(d));
        }
        return lista;
    }

    @Override
    public Rubro buscarPorId(String idRubro) throws Exception {
        Document d = col().find(Filters.eq("id_rubro", idRubro)).first();
        return d == null ? null : fromDoc(d);
    }

    @Override
    public void actualizar(Rubro r) throws Exception {
        col().updateOne(
            Filters.eq("id_rubro", r.getIdRubro()),
            Updates.combine(
                Updates.set("descripcion",  r.getDescripcion()),
                Updates.set("sector",       r.getSector()),
                Updates.set("nivel_riesgo", r.getNivelRiesgo())
            )
        );
    }

    @Override
    public void eliminar(String idRubro) throws Exception {
        col().deleteOne(Filters.eq("id_rubro", idRubro));
    }

    // ── helper ──────────────────────────────────────────

    private Rubro fromDoc(Document d) {
        return new Rubro(
            d.getString("id_rubro"),
            d.getString("descripcion"),
            d.getString("sector"),
            d.getString("nivel_riesgo"),
            "MONGO"
        );
    }
}
