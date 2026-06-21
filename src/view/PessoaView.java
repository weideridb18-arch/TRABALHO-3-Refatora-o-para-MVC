package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.Pessoa;

public class PessoaView {

    public TextField txtNome = new TextField();
    public TextField txtCpf = new TextField();
    public TextField txtEmail = new TextField();
    public TextField txtTelefone = new TextField();

    public Button btnSalvar = new Button("Salvar");
    public Button btnCancelar = new Button("Cancelar");

    public TableView<Pessoa> tabela = new TableView<>();

    public void mostrar(Stage stage) {

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));

        grid.add(new Label("Nome:"), 0, 0);
        grid.add(txtNome, 1, 0);

        grid.add(new Label("CPF:"), 0, 1);
        grid.add(txtCpf, 1, 1);

        grid.add(new Label("E-mail:"), 0, 2);
        grid.add(txtEmail, 1, 2);

        grid.add(new Label("Telefone:"), 0, 3);
        grid.add(txtTelefone, 1, 3);

        HBox botoes = new HBox(10);
        botoes.setAlignment(Pos.CENTER);
        botoes.getChildren().addAll(btnSalvar, btnCancelar);

        TableColumn<Pessoa, String> colNome = new TableColumn<>("Nome");
        colNome.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("nome"));

        TableColumn<Pessoa, String> colCpf = new TableColumn<>("CPF");
        colCpf.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("cpf"));

        TableColumn<Pessoa, String> colEmail = new TableColumn<>("E-mail");
        colEmail.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("email"));

        TableColumn<Pessoa, String> colTelefone = new TableColumn<>("Telefone");
        colTelefone.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("telefone"));

        tabela.getColumns().addAll(colNome, colCpf, colEmail, colTelefone);

        VBox layout = new VBox(15);
        layout.setPadding(new Insets(15));
        layout.getChildren().addAll(grid, botoes, tabela);

        Scene scene = new Scene(layout, 750, 500);

        stage.setTitle("Cadastro de Pessoas");
        stage.setScene(scene);
        stage.show();
    }
}
