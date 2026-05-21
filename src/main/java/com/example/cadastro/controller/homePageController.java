package com.example.cadastro.controller;

import com.example.cadastro.Contato;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class homePageController {

    @FXML
    private Button btnLimpar;

    @FXML
    private Button btnSalvar;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtNumero;

    @FXML
    private PasswordField txtSenha;

    @FXML
    private Label Usuario;

    public void receberDados(Contato contato){
        Usuario.setText("Seja Bem vindo(a)" + contato.getNome());
    }


}