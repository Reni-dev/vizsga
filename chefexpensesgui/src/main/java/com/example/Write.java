package com.example;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class Write {
    public void writeFile(ArrayList<Expenses> expensesList){
        try {
            tryWriteFile(expensesList);
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }

    private void tryWriteFile(ArrayList<Expenses> expensesList) throws IOException{
        FileWriter fw = new FileWriter("chef_koltsegek_2025.csv", StandardCharsets.UTF_8);
        try(fw){
            for (Expenses expense : expensesList) {
                fw.write(expense.getId() + ";" + 
                expense.getChefname() + ";" + 
                expense.getDatum() + ";" + 
                expense.getKategoria() + ";" + 
                expense.getOsszeg() + ";" + 
                expense.getMegjegyzes() + 
                "\n");
            }
        }

        fw.close();
    }  
}
