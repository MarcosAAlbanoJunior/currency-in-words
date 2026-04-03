package main.java.io.github.marcosalbanocurrency.words.currency;

import main.java.io.github.marcosalbanocurrency.words.number.PortugueseNumberWriter;

import java.math.BigDecimal;
import java.math.RoundingMode;


public class BRLWriter {

    private final PortugueseNumberWriter numberWriter = new PortugueseNumberWriter();

    public String write(BigDecimal value) {

        value = value.setScale(2, RoundingMode.DOWN);

        long reais = value.longValue();
        int centavos = value
                .remainder(BigDecimal.ONE)
                .movePointRight(2)
                .intValue();

        String reaisText = numberWriter.write(reais);
        String centavosText = numberWriter.write(centavos);

        StringBuilder result = new StringBuilder();

        if (reais > 0) {
            result.append(reaisText)
                  .append(reais == 1 ? " real" : " reais");
        }

        if (centavos > 0) {

            if (reais > 0) {
                result.append(" e ");
            }

            result.append(centavosText)
                  .append(centavos == 1 ? " centavo" : " centavos");
        }

        return result.toString();
    }
}