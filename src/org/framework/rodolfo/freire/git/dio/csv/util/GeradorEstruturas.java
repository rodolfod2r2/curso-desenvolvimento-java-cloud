package org.framework.rodolfo.freire.git.dio.csv.util;

import org.framework.rodolfo.freire.git.dio.csv.model.Campo;

import java.util.*;

public class GeradorEstruturas {

    public static String gerarJson(List<Campo> campos) {
        StringBuilder sb = new StringBuilder("{\n");
        for (Campo c : campos) {
            sb.append("  \"").append(c.getNome()).append("\": \"")
                    .append(c.getValor()).append("\",\n");
        }
        sb.deleteCharAt(sb.length() - 2);
        sb.append("}");
        return sb.toString();
    }

    public static String gerarXml(List<Campo> campos) {
        StringBuilder sb = new StringBuilder("<root>\n");
        for (Campo c : campos) {
            sb.append("  <").append(c.getNome()).append(">")
                    .append(c.getValor())
                    .append("</").append(c.getNome()).append(">\n");
        }
        sb.append("</root>");
        return sb.toString();
    }

    public static String gerarYaml(List<Campo> campos) {
        StringBuilder sb = new StringBuilder();
        for (Campo c : campos) {
            sb.append(c.getNome()).append(": ").append(c.getValor()).append("\n");
        }
        return sb.toString();
    }
}

