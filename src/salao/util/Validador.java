package salao.util;

import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;
import salao.exception.ValidacaoException;

/** Métodos utilitários de validação e formatação. */
public final class Validador {
    public static final DateTimeFormatter FORMATO_DATA_HORA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm").withResolverStyle(ResolverStyle.STRICT);
    private static final NumberFormat MOEDA =
            NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

    private Validador() { }

    public static String texto(String valor, String campo) throws ValidacaoException {
        if (valor == null || valor.trim().isEmpty()) {
            throw new ValidacaoException("O campo \"" + campo + "\" é obrigatório.");
        }
        return valor.trim();
    }

    public static String cpf(String valor) throws ValidacaoException {
        String d = texto(valor, "CPF").replaceAll("\\D", "");
        if (d.length() != 11 || d.chars().distinct().count() == 1
                || !d.endsWith(digitoVerificador(d.substring(0, 9)) + digitoVerificador(d.substring(0, 10)))) {
            throw new ValidacaoException("CPF inválido.");
        }
        return d;
    }

    private static String digitoVerificador(String base) {
        int soma = 0;
        for (int i = 0; i < base.length(); i++) {
            soma += (base.charAt(i) - '0') * (base.length() + 1 - i);
        }
        int resto = soma * 10 % 11;
        return String.valueOf(resto == 10 ? 0 : resto);
    }

    public static String telefone(String valor) throws ValidacaoException {
        String d = texto(valor, "Telefone").replaceAll("\\D", "");
        if (d.length() != 10 && d.length() != 11) {
            throw new ValidacaoException("Telefone inválido. Informe DDD + número (10 ou 11 dígitos).");
        }
        return d;
    }

    public static double preco(String valor) throws ValidacaoException {
        try {
            double preco = Double.parseDouble(texto(valor, "Preço").replace(",", "."));
            if (preco <= 0) throw new ValidacaoException("O preço deve ser maior que zero.");
            return preco;
        } catch (NumberFormatException e) {
            throw new ValidacaoException("Preço inválido. Use números, por exemplo 45,90.", e);
        }
    }

    public static int minutos(String valor) throws ValidacaoException {
        try {
            int minutos = Integer.parseInt(texto(valor, "Duração").trim());
            if (minutos <= 0) throw new ValidacaoException("A duração deve ser maior que zero.");
            return minutos;
        } catch (NumberFormatException e) {
            throw new ValidacaoException("Duração inválida. Informe os minutos em número inteiro.", e);
        }
    }

    public static LocalDateTime dataHora(String valor) throws ValidacaoException {
        try {
            return LocalDateTime.parse(texto(valor, "Data e hora"), FORMATO_DATA_HORA);
        } catch (DateTimeParseException e) {
            throw new ValidacaoException("Data/hora inválida. Use o formato dd/MM/aaaa HH:mm.", e);
        }
    }

    public static String formatarCpf(String d) {
        return d.substring(0, 3) + "." + d.substring(3, 6) + "." + d.substring(6, 9) + "-" + d.substring(9);
    }

    public static String formatarTelefone(String d) {
        int corte = d.length() - 4;
        return "(" + d.substring(0, 2) + ") " + d.substring(2, corte) + "-" + d.substring(corte);
    }

    public static String moeda(double valor) {
        return MOEDA.format(valor);
    }
}
