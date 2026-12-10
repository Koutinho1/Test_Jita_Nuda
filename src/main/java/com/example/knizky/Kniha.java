package com.example.knizky;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Kniha {

    private String titul;
    private String autor;
    private int rok;

    public Kniha(String titul, String autor, int rok) {

    }

    public void zapisKniha(String titul, String autor, int rok) {
        this.titul = titul;
        this.autor = autor;
        this.rok = rok;
    }

}
