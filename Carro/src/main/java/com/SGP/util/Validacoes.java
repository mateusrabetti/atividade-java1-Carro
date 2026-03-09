package com.SGP.util;

public class Validacoes {
    private Validacoes() {

    }

    public static boolean marcaValido(String marca) {
        return !(marca == null ||
                marca.trim().isEmpty() ||
                marca.matches(".*\\d+.*") // validações para digitos (Numeros)
        );
    }



    public static String mensagemErroMarca(String marca) { // +- uma resposta pra de cima
        if (marca == null || marca.trim().isEmpty()) {
            return "Erro: a marca nao pode ser vazia";
        } else if (marca.matches(".*\\d+.*")) {
            return "Erro: a marca nao pode conter número";
        }
        return "";
    }

    public static boolean anoValida(int ano){
        return ano >= 1970;
    }












}
