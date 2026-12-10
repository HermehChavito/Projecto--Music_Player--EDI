package controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;

public class PrincipalController implements Initializable {

    @FXML
    private StackPane conteudoCentro;

    @FXML
    private Button btnInicio;

    @FXML
    private Button btnMusicas;

    @FXML
    private Button btnPlaylist;

    @FXML
    private Button btnDefinicoes;

    private static final String CLASSE_ATIVO = "menu-ativo";

    private void mostrarTela(String nomeFxml) {
        try {
            URL url = getClass().getResource("/fxml/" + nomeFxml);
            if (url == null) {
                System.err.println("Não foi possível encontrar: /fxml/" + nomeFxml);
                return;
            }
            Parent tela = FXMLLoader.load(url);
            conteudoCentro.getChildren().setAll(tela);
        } catch (IOException e) {
            System.err.println("Erro ao carregar " + nomeFxml + ": " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void marcarAtivo(Button botaoAtivo) {
        Button[] botoes = { btnInicio, btnMusicas, btnPlaylist, btnDefinicoes };
        for (Button btn : botoes) {
            if (btn != null) {
                btn.getStyleClass().remove(CLASSE_ATIVO);
            }
        }
        if (botaoAtivo != null && !botaoAtivo.getStyleClass().contains(CLASSE_ATIVO)) {
            botaoAtivo.getStyleClass().add(CLASSE_ATIVO);
        }
    }

    @FXML
    private void abrirInicio(ActionEvent event) {
        mostrarTela("Inicio.fxml");
        marcarAtivo(btnInicio);
    }

    @FXML
    private void abrirMusica(ActionEvent event) {
        mostrarTela("Musica.fxml");
        marcarAtivo(btnMusicas);
    }

    @FXML
    private void abrirPlaylist(ActionEvent event) {
        mostrarTela("Playlist.fxml");
        marcarAtivo(btnPlaylist);
    }

    @FXML
    private void abrirDefinicoes(ActionEvent event) {
        mostrarTela("Definicoes.fxml");
        marcarAtivo(btnDefinicoes);
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        mostrarTela("Inicio.fxml");
        marcarAtivo(btnInicio);
    }
}
