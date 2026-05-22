package com.example;

import java.time.LocalDate;

public class Expenses {
    int id;
    String chefname;
    LocalDate datum;
    String kategoria;
    int osszeg;
    String megjegyzes;

    @Override
    public String toString() {
        return "Expenses{" +
                "id=" + id +
                ", chefname='" + chefname + '\'' +
                ", datum=" + datum +
                ", kategoria='" + kategoria + '\'' +
                ", osszeg=" + osszeg +
                ", megjegyzes='" + megjegyzes + '\'' +
                '}';
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getChefname() {
        return chefname;
    }

    public void setChefname(String chefname) {
        this.chefname = chefname;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    public String getKategoria() {
        return kategoria;
    }

    public void setKategoria(String kategoria) {
        this.kategoria = kategoria;
    }

    public int getOsszeg() {
        return osszeg;
    }

    public void setOsszeg(int osszeg) {
        this.osszeg = osszeg;
    }

    public String getMegjegyzes() {
        return megjegyzes;
    }

    public void setMegjegyzes(String megjegyzes) {
        this.megjegyzes = megjegyzes;
    }

    public Expenses(int id, String chefname, LocalDate datum, String kategoria, int osszeg, String megjegyzes) {
        this.id = id;
        this.chefname = chefname;
        this.datum = datum;
        this.kategoria = kategoria;
        this.osszeg = osszeg;
        this.megjegyzes = megjegyzes;
    }

    public Expenses(String chefname, LocalDate datum, String kategoria, int osszeg, String megjegyzes) {
        this.chefname = chefname;
        this.datum = datum;
        this.kategoria = kategoria;
        this.osszeg = osszeg;
        this.megjegyzes = megjegyzes;
    }

    public Expenses() {
    }

}
