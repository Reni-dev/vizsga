package com.example;

import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Read {
    public ArrayList<Expenses> readFile(){
        try {
            return tryReadFile();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private ArrayList<Expenses> tryReadFile() throws IOException{
        FileReader file = new FileReader("chef_koltsegek_2025.csv", StandardCharsets.UTF_8);
        ArrayList<Expenses> expensesList = new ArrayList<>();
        try(Scanner sc = new Scanner(file)){
           sc.nextLine();
           while(sc.hasNextLine()){
                String line = sc.nextLine();
                String[] datas = line.split(";");
                Expenses expense = new Expenses();

                expense.setId(Integer.parseInt(datas[0]));
                expense.setChefname(datas[1]);
                expense.setDatum(LocalDate.parse(datas[2]));
                expense.setKategoria(datas[3]);
                expense.setOsszeg(Integer.parseInt(datas[4]));
                expense.setMegjegyzes(datas[5]);

                expensesList.add(expense);
           }
        }
        
        return expensesList;
    }
}
