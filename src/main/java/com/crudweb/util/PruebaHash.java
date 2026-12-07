package com.crudweb.util;

public class PruebaHash {
    public static void main(String[] args) {
        String hash = ClaveUtil.hash("1234");
        System.out.println("Hash de 1234: " + hash);
        System.out.println("Longitud: " + hash.length());
    }
}