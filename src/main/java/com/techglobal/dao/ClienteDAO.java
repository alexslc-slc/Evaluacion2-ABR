package com.techglobal.dao;

import com.techglobal.model.Cliente;
import java.util.List;

public interface ClienteDAO {
    void          insertar(Cliente c)      throws Exception;
    List<Cliente> listar()                 throws Exception;
    Cliente       buscarPorRuc(String ruc) throws Exception;
    void          actualizar(Cliente c)    throws Exception;
    void          eliminar(String ruc)     throws Exception;
}
