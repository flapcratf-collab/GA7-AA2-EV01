package com.mycompany.prueba1.principal;

import com.mycompany.prueba1.dao.usuariodao;

public class principal {

    public static void main(String[] args) {

        usuariodao dao = new usuariodao();

        
                dao.insertarUsuario("Carlos", "EMP002");

    }
}