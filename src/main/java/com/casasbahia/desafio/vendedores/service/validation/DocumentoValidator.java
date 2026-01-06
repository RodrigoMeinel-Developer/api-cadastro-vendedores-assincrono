package com.casasbahia.desafio.vendedores.service.validation;

public class DocumentoValidator {

    public static String somenteNumeros(String s) {
        return s == null ? null : s.replaceAll("\\D+", "");
    }

    public static boolean isCpfValido(String cpf) {
        cpf = somenteNumeros(cpf);
        if (cpf == null || cpf.length() != 11) return false;
        if (cpf.chars().distinct().count() == 1) return false;

        int d1 = calcDigito(cpf.substring(0, 9), 10);
        int d2 = calcDigito(cpf.substring(0, 9) + d1, 11);
        return cpf.equals(cpf.substring(0, 9) + d1 + d2);
    }

    public static boolean isCnpjValido(String cnpj) {
        cnpj = somenteNumeros(cnpj);
        if (cnpj == null || cnpj.length() != 14) return false;
        if (cnpj.chars().distinct().count() == 1) return false;

        int d1 = calcDigitoCnpj(cnpj.substring(0, 12));
        int d2 = calcDigitoCnpj(cnpj.substring(0, 12) + d1);
        return cnpj.equals(cnpj.substring(0, 12) + d1 + d2);
    }

    private static int calcDigito(String base, int pesoInicial) {
        int soma = 0;
        int peso = pesoInicial;
        for (int i = 0; i < base.length(); i++) soma += Character.getNumericValue(base.charAt(i)) * peso--;
        int resto = soma % 11;
        return (resto < 2) ? 0 : (11 - resto);
    }

    private static int calcDigitoCnpj(String base) {
        int[] pesos = base.length() == 12
                ? new int[]{5,4,3,2,9,8,7,6,5,4,3,2}
                : new int[]{6,5,4,3,2,9,8,7,6,5,4,3,2};

        int soma = 0;
        for (int i = 0; i < base.length(); i++) {
            soma += Character.getNumericValue(base.charAt(i)) * pesos[i];
        }
        int resto = soma % 11;
        return (resto < 2) ? 0 : (11 - resto);
    }
}
