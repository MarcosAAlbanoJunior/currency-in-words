package main.java.io.github.marcosalbanocurrency.words;

import main.java.io.github.marcosalbanocurrency.words.currency.BRLWriter;

import java.math.BigDecimal;

public class CurrencyInWords {

    public static String convert(BigDecimal value) {
        return new BRLWriter().write(value);
    }

}