package com.techglobal.dao;

import com.techglobal.model.Rubro;
import java.util.List;

public interface RubroDAO {
    void        insertar(Rubro r)          throws Exception;
    List<Rubro> listar()                   throws Exception;
    Rubro       buscarPorId(String idRubro) throws Exception;
    void        actualizar(Rubro r)        throws Exception;
    void        eliminar(String idRubro)   throws Exception;
}
