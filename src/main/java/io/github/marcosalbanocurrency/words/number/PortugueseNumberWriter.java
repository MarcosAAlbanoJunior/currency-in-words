package main.java.io.github.marcosalbanocurrency.words.number;

public class PortugueseNumberWriter {

    private static final String[] UNITS = {
        "zero", "um", "dois", "três", "quatro",
        "cinco", "seis", "sete", "oito", "nove"
    };

    public String write(long number) {

        if (number < 10) {
            return UNITS[(int) number];
        }

        if (number < 20) {
            switch ((int) number) {
                case 10: return "dez";
                case 11: return "onze";
                case 12: return "doze";
                case 13: return "treze";
                case 14: return "quatorze";
                case 15: return "quinze";
                case 16: return "dezesseis";
                case 17: return "dezessete";
                case 18: return "dezoito";
                case 19: return "dezenove";
            }
        }

        return String.valueOf(number); // simplificado
    }
}