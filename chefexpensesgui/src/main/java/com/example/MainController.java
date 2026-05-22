package com.example;

import java.time.LocalDate;
import java.util.ArrayList;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private TableColumn<Expenses, String> chefNameCol;

    @FXML
    private TextField chefNameField;

    @FXML
    private DatePicker datePicker;

    @FXML
    private TableColumn<Expenses, LocalDate> datumCol;

    @FXML
    private TableColumn<Expenses, Integer> idCol;

    @FXML
    private TableColumn<Expenses, String> kategoriaCol;

    @FXML
    private ChoiceBox<String> kategoriaSelection;

    @FXML
    private TableColumn<Expenses, String> megjegyzesCol;

    @FXML
    private TextField megjegyzesField;

    @FXML
    private TableColumn<Expenses, Integer> osszegCol;

    @FXML
    private TextField osszegField;

    @FXML
    private TableView<Expenses> table;


    Read read = new Read();
    ArrayList<Expenses> expensesList = read.readFile();

    @FXML
    public void initialize(){        
        for (Expenses expense : expensesList) {
            idCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getId()).asObject());
            chefNameCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getChefname()));
            datumCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getDatum()));
            kategoriaCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getKategoria()));
            osszegCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getOsszeg()).asObject());
            megjegyzesCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getMegjegyzes()));
            kategoriaSelection.getItems().add(expense.getKategoria());
        }
        
        datePicker.setValue(LocalDate.now());        
        table.getItems().addAll(expensesList);
    }

    @FXML
    void onClickAddButton(ActionEvent event) {
        Expenses newExpense = new Expenses();

        newExpense.setId(generateId());
        newExpense.setChefname(chefNameField.getText());
        newExpense.setDatum(datePicker.getValue());
        newExpense.setKategoria(kategoriaSelection.getValue());
        newExpense.setOsszeg(Integer.parseInt(osszegField.getText()));
        newExpense.setMegjegyzes(megjegyzesField.getText());

        expensesList.add(newExpense);
        table.getItems().add(newExpense);

        Write write = new Write();
        write.writeFile(expensesList);
        
        clearFields();
    }

    int generateId(){
        return expensesList.size() + 1;
    }

    void clearFields(){
        chefNameField.clear();
        datePicker.setValue(LocalDate.now());
        kategoriaSelection.setValue(null);
        osszegField.clear();
        megjegyzesField.clear();
    }


}
