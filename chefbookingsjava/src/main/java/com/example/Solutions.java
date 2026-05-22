package com.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Solutions {
    Read read = new Read();
    ArrayList<Berles> berlesList = read.readFile();

    public void monthlyIncome(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Adjon meg egy hónapot (1-12): ");
        int month = sc.nextInt();

        double income = 0;
        for (Berles berles : berlesList) {
            if(berles.getStartdate().getMonthValue() == month || berles.getEnddate().getMonthValue() == month){
                income += berles.getTotalPrice();
            }
        }

        System.out.println("A(z) " + month + ". hónapban a bevétel: " + income + " euró");
    }

    public void yearlyIncome(){
        int income = 0;

        for (Berles berles : berlesList) {
            income += berles.getTotalPrice();
        }

        System.out.println("A teljes 2025-es év bevétel: " + income + " Ft");
    }

    public void bestIncome(){
        Berles bestBerles = berlesList.get(0);
        for (Berles berles : berlesList) {
            if(bestBerles.getTotalPrice() < berles.getTotalPrice()){
                bestBerles = berles;
            }
        }

        System.out.println("A legdrágább bérlés  " + bestBerles.getName() + " séftől volt, a teljes ár: " + bestBerles.getTotalPrice() + " euró");
    }


    public void chefsNumber(){
        Set<Integer> chefSet = new HashSet<>();

        for (Berles berles : berlesList) {
            chefSet.add(berles.getChefid());
        }

        System.out.println("Összesen " + chefSet.size() + " különböző séfet béreltek ki.");
    }

    public void bestChef(){
        Map<String, Integer> chefSet = new HashMap<>();

        for (Berles berles : berlesList) {
            String chefName = berles.getName();

            chefSet.put(chefName, chefSet.getOrDefault(chefName, 0) + 1);
        }

        int maxRentals = 0;
        String bestChef = "";
        for (Map.Entry<String, Integer> entry : chefSet.entrySet()) {
            if(entry.getValue() > maxRentals){
                maxRentals = entry.getValue();
                bestChef = entry.getKey();
            }
        }

        System.out.println("A legtöbbször bérelt séf: " + bestChef + " (" + maxRentals + " bérlés)");
    }

    public void cuisinesRents(){
        Map<String, Integer> cuisineSet = new HashMap<>();

        for (Berles berles : berlesList) {
            String cuisine = berles.getCuisine();

            cuisineSet.put(cuisine, cuisineSet.getOrDefault(cuisine, 0) + 1);
        }

        System.out.println("Konyhák bérléseinek száma:");
        for (Map.Entry<String, Integer> entry : cuisineSet.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " bérlés");
        }
    }

    public void avarageRentDays(){

        double totalDays = 0;
        
        for (Berles berles : berlesList) {
            totalDays += berles.getEnddate().getDayOfYear() - berles.getStartdate().getDayOfYear();
        }

        int totalRentals = berlesList.size();
        double average = totalDays / totalRentals;
        System.out.println("Átlagos bérlési időtartam: " + average + " nap");
    }
}
