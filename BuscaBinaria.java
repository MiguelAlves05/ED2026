/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aulased3ads;

/**
 *
 * @author migue
 */
public class BuscaBinaria {
    
    public static int buscaBinariaI(Integer[] vetor, Integer valorBusca){
        int ini = 0;
        int fim = vetor.length -1;
                
        while(fim >= ini){
            int meio = (ini + fim) / 2;
            
            if (valorBusca == vetor[meio]){
                return meio;
            }else if(valorBusca > vetor[meio]){
                ini = meio + 1;   
            }else{
                fim = meio - 1;
            }
        } 
        return -1;
    }
    public static int buscaBinariaS(String[]vetor, String valorBusca){
        for(int i=0; i < vetor.length; i++){
            if (vetor[i].equals(valorBusca)){
             return i;   
            }
        }
        return -1;
    }
    
    
    public static void main(String[] args) {
        Integer[] nums = {00, 11, 22, 33, 44, 55, 66, 77, 88, 99, 100};
        String[] nomes = {"ALEXANDRE", "MIGUEL", "ISABELLA", "DAVI", "PEDRO"};
        
        System.out.println("Posição de 77: " + buscaBinariaI(nums, 77));
        System.out.println("Posição de 57: " + buscaBinariaI(nums, 57));
        
        System.out.println("Posição de MIGUEL: " + buscaBinariaS(nomes, "MIGUEL"));
        System.out.println("Posição de JOAO: " + buscaBinariaS(nomes, "JOAO"));
        
    }
}