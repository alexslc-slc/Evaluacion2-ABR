package com.techglobal.connection;

public class TxtConfig {
    public static String BASE_PATH     = "";
    public static String CLIENTES_FILE = "";
    public static String RUBROS_FILE   = "";

    public static void init(String realPath) {
        BASE_PATH     = realPath + java.io.File.separator;
        CLIENTES_FILE = BASE_PATH + "clientes.txt";
        RUBROS_FILE   = BASE_PATH + "rubros.txt";
    }
}