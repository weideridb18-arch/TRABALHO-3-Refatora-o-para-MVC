import controller.PessoaController;
import javafx.application.Application;
import javafx.stage.Stage;
import view.PessoaView;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        PessoaView view = new PessoaView();

        new PessoaController(view);

        view.mostrar(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
