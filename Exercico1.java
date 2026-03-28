/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aulased3ads;

/**
 *
 * @author migue
 */
public class Exercico1 {
    //public static <T extends Comparable<T>> int buscaSequencial(T[] vetor, T valorBusca){
      //  for (int i = 0; i < vetor.length; i++){
        //    if (vetor[i].compareTo(valorBusca) == 0){
          //      return i;
        //    }
      //  }
    //    return -1;
  //  }
    
    public static <T extends Comparable<T>> int buscaBinaria(T[] vetor, T valorBusca){
        int ini = 0;
        int fim = vetor.length - 1;
        
        while(ini <= fim){
            int meio = (ini + fim) / 2;
            
            int comp = valorBusca.compareTo(vetor[meio]);
            
            if(comp == 0){
                return meio;
            }else if (comp > 0){
                ini = meio + 1;
            } else {
                fim = meio -1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {

    Integer[] nums = {0,11,22,33,44,55,66,77,88,99,100};

    //System.out.println("Possição de 77: " + buscaSequencial(nums,77));
    //System.out.println("Posição de 81: " + buscaSequencial(nums,81));

    System.out.println("Posição de 77: " + buscaBinaria(nums,77));
    System.out.println("Posição de 81: " + buscaBinaria(nums,81));

    String[] nomes = {
        "ADAMASTOR","ALEXANDRE","ANA","CARLOS",
        "DANIEL","FERNANDO","GUSTAVO","JERDERSON",
        "MARIA","ZULEIDE"
    };

    //System.out.println("Posição do ALEXANDRE: " + buscaSequencial(nomes,"ALEXANDRE"));
    System.out.println("Posição da ZULEIDE: " + buscaBinaria(nomes,"ZULEIDE"));
    }
}
