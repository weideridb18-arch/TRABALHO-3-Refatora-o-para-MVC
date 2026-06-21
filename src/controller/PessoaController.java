package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Pessoa;
import view.PessoaView;

public class PessoaController {

    private PessoaView view;

    private ObservableList<Pessoa> listaPessoas =
            FXCollections.observableArrayList();

    public PessoaController(PessoaView view) {

        this.view = view;

        view.tabela.setItems(listaPessoas);

        configurarEventos();
    }

    private void configurarEventos() {

        view.btnSalvar.setOnAction(e -> salvarRegistro());

        view.btnCancelar.setOnAction(e -> limparCampos());
    }

    private void salvarRegistro() {

        String nome = view.txtNome.getText();
        String cpf = view.txtCpf.getText();
        String email = view.txtEmail.getText();
        String telefone = view.txtTelefone.getText();

        if (nome.isEmpty() || cpf.isEmpty()) {
            System.out.println("Erro: Nome e CPF são obrigatórios!");
            return;
        }

        Pessoa pessoa = new Pessoa(nome, cpf, email, telefone);

        listaPessoas.add(pessoa);

        limparCampos();
    }

    private void limparCampos() {

        view.txtNome.clear();
        view.txtCpf.clear();
        view.txtEmail.clear();
        view.txtTelefone.clear();
    }
}
