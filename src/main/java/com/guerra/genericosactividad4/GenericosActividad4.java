package com.guerra.genericosactividad4;

import java.util.List;

public class GenericosActividad4 {

    public static void main(String[] args) {
        List<Integer> numeros= List.of(101, 202, 303, 404);
        List<String> nombre = List.of("Pepe","Juan","Sabrina");
        
        System.out.println("Lista de numeros:");
        imprimirLista(numeros);
        System.out.println("Lista de Nombres");
        imprimirLista(nombre);
    }
    public static <T> void imprimirLista(List<T> lista){
        for (T elemento: lista){
            System.out.println(elemento);
        }
    }
}
