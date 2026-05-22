package com.example;

import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Read {
    public ArrayList<Berles> readFile(){
        try {
            return tryReadFile();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private ArrayList<Berles> tryReadFile() throws IOException{
        FileReader file = new FileReader("chef_berlesek_2025.csv", StandardCharsets.UTF_8);
        ArrayList<Berles> berlesList = new ArrayList<>();
        try(Scanner sc = new Scanner(file)){
           sc.nextLine();
           while(sc.hasNextLine()){
                String line = sc.nextLine();
                String[] datas = line.split(",");
                Berles berles = new Berles();

                int days = LocalDate.parse(datas[3]).getDayOfYear() - LocalDate.parse(datas[2]).getDayOfYear();
                int daily_rate = Integer.parseInt(datas[4]);

                berles.setUid(Integer.parseInt(datas[0]));
                berles.setChefid(Integer.parseInt(datas[1]));
                berles.setStartdate(LocalDate.parse(datas[2]));
                berles.setEnddate(LocalDate.parse(datas[3]));
                berles.setDaily_rate(Integer.parseInt(datas[4]));
                berles.setName(datas[5]);
                berles.setCuisine(datas[6]);
                berles.setTotalPrice(
                    getTotalPrice(days, daily_rate)
                );

                berlesList.add(berles);
           }
        }
        
        return berlesList;
    }

    Double getTotalPrice(int days, int daily_rate){
        return (double) (days * daily_rate);
    }
}
