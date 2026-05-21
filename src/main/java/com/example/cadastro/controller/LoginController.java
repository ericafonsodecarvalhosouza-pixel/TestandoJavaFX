package com.example.cadastro.controller;
import com.example.cadastro.Contato;
import com.example.cadastro.Main;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import javax.swing.*;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

public class LoginController {



    @FXML
    private Button btnEntrar;

    @FXML
    private Button btnLimpar;

    @FXML
    private TextField txtEmail;

    @FXML
    private PasswordField txtSenha;

    @FXML
    public void entrar(ActionEvent event) throws Exception{
        List<Contato> contatos = init();
        String email = txtEmail.getText();
        String senha = txtSenha.getText();

        Contato contatoEncontrado = contatos.stream().filter(contato -> contato.getEmail().equals(email) && contato.getSenha().equals(senha)).findFirst().orElse(null);

        if (Objects.nonNull(contatoEncontrado)){
            //Carregando a proxima tela
            FXMLLoader Loader = new FXMLLoader(getClass().getResource("/com/example/cadastro/home_page.fxml"));
            Parent root = Loader.load();

            homePageController principalController = Loader.getController();

            principalController.receberDados(contatoEncontrado);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.show();

        }else {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Login");
            alert.setContentText("E-mail ou senha inválido.");
            alert.setHeaderText("Error");
            alert.showAndWait();
        }
    }

    public void limpar(){
        txtEmail.clear();
        txtSenha.clear();
    }

    public List<Contato> init(){
        return List
                .of(new Contato("Erico", "83994036006", "ericafonso@gmail.com", "1000000"),
                        new Contato("Camila", "400289000", "camiladoida@gmail.com", "0000000001"));

    }





}
