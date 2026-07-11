package com.programa.controller;

import com.programa.dao.PessoaDAO;
import com.programa.model.Pessoa;
import com.programa.view.PessoaView;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class PessoaController {

    private PessoaView view;
    private ObservableList<Pessoa> pessoas;
    private PessoaDAO dao;

    public PessoaController(PessoaView view) {
        this.view = view;
        this.pessoas = FXCollections.observableArrayList();
        this.dao = new PessoaDAO();

        this.view.getTabela().setItems(pessoas);

        this.view.getBotaoSalvar().setOnAction(e -> salvarPessoa());
        this.view.getBotaoCancelar().setOnAction(e -> limparCampos());
        this.view.getBotaoListar().setOnAction(e -> listarPessoas());
    }

    private void salvarPessoa() {
        String nome = view.getCampoNome().getText();
        String cpf = view.getCampoCpf().getText();
        String email = view.getCampoEmail().getText();
        String telefone = view.getCampoTelefone().getText();

        Pessoa pessoa = new Pessoa(nome, cpf, email, telefone);

        dao.salvar(pessoa);

        listarPessoas();

        limparCampos();
    }

    private void limparCampos() {
        view.getCampoNome().clear();
        view.getCampoCpf().clear();
        view.getCampoEmail().clear();
        view.getCampoTelefone().clear();
    }

    private void listarPessoas() {
        pessoas.setAll(dao.listar());
    }
}