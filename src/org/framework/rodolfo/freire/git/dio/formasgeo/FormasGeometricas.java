package org.framework.rodolfo.freire.git.dio.formasgeo;

import org.framework.rodolfo.freire.git.dio.formasgeo.model.Circulo;
import org.framework.rodolfo.freire.git.dio.formasgeo.model.FormaGeometrica;
import org.framework.rodolfo.freire.git.dio.formasgeo.model.Quadrado;
import org.framework.rodolfo.freire.git.dio.formasgeo.model.Retangulo;

public class FormasGeometricas {

    public static void main(String[] args) {
        FormaGeometrica[] formas = {
                new Quadrado(4),
                new Retangulo(5, 3),
                new Circulo(2)
        };

        for (FormaGeometrica forma : formas) {
            System.out.println("Área: " + forma.calcularArea());
        }
    }

}
