/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package br.com.fatec.controller;

import br.com.fatec.entities.Pessoa;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

/**
 * FXML Controller class
 *
 * @author Aluno
 */
public class Formulario implements Initializable {

    @FXML
    private TextField txtIdade;
    @FXML
    private TextField txtNome;
    @FXML
    private ToggleGroup SexoRadioGroup;
    @FXML
    private RadioButton txtMasculino;
    @FXML
    private RadioButton txtFeminino;
    @FXML
    private Button btnInserir;
    @FXML
    private Button btnCriarColecao;
    @FXML
    private ComboBox<Pessoa> cbPessoas;
    
    ObservableList<Pessoa> pessoas = FXCollections.observableArrayList();


    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cbPessoas.setItems(pessoas);
    }    

    @FXML
    private void inserirPessoa(ActionEvent event) {
        if(isAllFieldsValids()){
            String nome = txtNome.getText();
            
            if(isAlreadyInCollection(nome)){
                showMessage("Uma pessoa com esse nome já está cadastrada! Cadastre outro nome!");
                clear();
                return;
            }
            
            int idade = Integer.parseInt(txtIdade.getText());
            
            String sexo = SexoRadioGroup.getSelectedToggle().toString().contains("Masculino") ? "Masculino" : "Feminino";
            
            pessoas.add(new Pessoa(nome, idade, sexo));
            
            showMessage("Nova pessoa cadastrada com sucesso!");
            clear();
        }
    }

    @FXML
    private void criarColecao(ActionEvent event) {
        ArrayList<Pessoa> colecaoPessoas = new ArrayList<>();
        for(Pessoa p : pessoas){
            colecaoPessoas.add(p);
        }
        showMessage("Nova coleção criada! \nQuantidade de itens dentro da coleção: " + colecaoPessoas.size());
    }
    
    @FXML
    private void mostrarPessoa(ActionEvent event) {
        txtNome.setText(cbPessoas.getValue().getNome());
        txtIdade.setText(String.valueOf(cbPessoas.getValue().getIdade()));
        String sexo = cbPessoas.getValue().getSexo();
        if(cbPessoas.getValue().getSexo().equals("Masculino")){
            SexoRadioGroup.selectToggle(txtMasculino);
        } else SexoRadioGroup.selectToggle(txtFeminino);
    }
    
    public boolean isAllFieldsValids(){
        if(txtIdade.getText().isEmpty() || txtNome.getText().isEmpty() || !SexoRadioGroup.getSelectedToggle().isSelected()){
            showMessage("Preencha todos os campos!");
            return false;
        }
        
        try{
            Integer.parseInt(txtIdade.getText());
        } catch(NumberFormatException e){
            showMessage("Coloque um número no campo de idade!");
            return false;
        }
        
        return true;
    }
    
    public void showMessage(String msg){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("ALERTA");
        alert.setContentText(msg);
        alert.show();
    }
    
    public boolean isAlreadyInCollection(String nome){
        for(Pessoa p : cbPessoas.getItems()){
            if(p.getNome().equals(nome)){
                return true;
            }
        }
        return false;
    }
    
    public void clear(){
        txtNome.clear();
        txtIdade.clear();
        SexoRadioGroup.selectToggle(txtMasculino);
    }
}
