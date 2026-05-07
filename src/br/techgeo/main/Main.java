package br.techgeo.main;

import br.techgeo.forma.Cilindro;
import br.techgeo.forma.Circulo;
import br.techgeo.forma.Forma;
import br.techgeo.forma.Volume;
import br.techgeo.ponto.Ponto;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Forma> lista = new ArrayList<>();
        lista.add(new Circulo(2, new Ponto(2, 2)));
        lista.add(new Cilindro(3, 3, new Ponto(3,3)));
        lista.add(new Circulo(2, new Ponto(2, 2)));
        lista.add(new Cilindro(3, 3, new Ponto(3,3)));
        imprimir(lista);//o imrpimir estava dando erro, basta clicar na lampada vermelha e aperta em criar um parametro



    }

    private static void imprimir(List<Forma> lista) {//parametro criado pela lampada vermelha
        for (Forma forma : lista) {//for generico para que a lista apareça
            System.out.println(forma);
            System.out.println("Área: "+forma.calcularArea());//tivemos que criar calcularArea() na super classe (forma)
           if (forma instanceof Volume){//quer dizer: quando forma tem volume
               System.out.println("Volume: " + ((Volume) forma).calcularVolume());
           }
            System.out.println();
        }

    }



}
