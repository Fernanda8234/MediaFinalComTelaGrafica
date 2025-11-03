package br.senai.sp.jandira.media_final;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javax.swing.*;
import javax.swing.border.Border;
import java.util.Optional;

public class MediaFinalApp extends Application {

    public static void main(String[] args) {
        launch(args);
    }
    @Override
    public void start(Stage stage) throws Exception {
        // determinar o tamanho do stage (tela)
        stage.setWidth(600);
        stage.setHeight(600);

        // determinar o título do stage (tela)
        stage.setTitle("Média Final");

        // painel root (raiz)
        BorderPane root = new BorderPane();

        // painel título - cima
        Label labelTitulo = new Label();
        labelTitulo.setText("Escola \"Prof. Vicente Amato\"");

        // formatação do texto da Label título
        labelTitulo.setStyle("-fx-text-fill: #B22222; -fx-font-size: 32; -fx-font-weight: bold;");
        labelTitulo.setPadding(new Insets(10,0,10,10));


        // painel de formulário - esquerda
        VBox painelDeFormulario = new VBox();
        painelDeFormulario.setPadding(new Insets(0,10,10,10));
        Label labelNome = new Label("Nome do aluno: ");
        Label labelNota1 = new Label("Nota 1: ");
        Label labelNota2 = new Label("Nota 2: ");
        Label labelNota3 = new Label("Nota 3: ");
        Label labelNota4 = new Label("Nota 4: ");
        TextField textFieldNome = new TextField();
        TextField textFieldNota1 = new TextField();
        TextField textFieldNota2 = new TextField();
        TextField textFieldNota3 = new TextField();
        TextField textFieldNota4 = new TextField();
        painelDeFormulario.getChildren().addAll(
                labelNome,  textFieldNome,
                labelNota1, textFieldNota1,
                labelNota2, textFieldNota2,
                labelNota3, textFieldNota3,
                labelNota4, textFieldNota4
        );

        // painel de botões - direita
        VBox painelDeBotoes = new VBox();
        painelDeBotoes.setPadding(new Insets(20,10,10,0));
        painelDeBotoes.setSpacing(25);
        Button buttonCalcularMedia = new Button("Calcular Média");
        buttonCalcularMedia.setPrefWidth(100);
        buttonCalcularMedia.setPrefHeight(40);
        Button buttonLimpar = new Button("Limpar");
        buttonLimpar.setPrefWidth(100);
        buttonLimpar.setPrefHeight(40);
        Button buttonSair = new Button("Sair");
        buttonSair.setPrefWidth(100);
        buttonSair.setPrefHeight(40);
        painelDeBotoes.getChildren().addAll(buttonCalcularMedia,buttonLimpar, buttonSair);

        // painel de resultado - baixo
        VBox painelResultado = new VBox();
        painelResultado.setPadding(new Insets(0,0,10,10));
        Label labelAluno = new Label("Nome do Aluno(a): ");
        Label labelMediaFinal = new Label("Média Final: ");
        Label labelSituacao = new Label("Situação: ");
        painelResultado.getChildren().addAll(labelAluno, labelMediaFinal, labelSituacao);

        root.setTop(labelTitulo);
        root.setLeft(painelDeFormulario);
        root.setRight(painelDeBotoes);
        root.setBottom(painelResultado);

        Scene scene = new Scene(root);

        stage.setScene(scene);

        // mostrar o stage (tela)
        stage.show();

        // eventos de clique dos botões
        buttonCalcularMedia.setOnAction(click ->{
            System.out.println("Botão clicado!");
            String nomeDigitado = textFieldNome.getText();
            labelAluno.setText("Nome do Aluno(a): " + nomeDigitado);

            // criar um vetor (array) de notas
            double notas[] = new double[4];
            String notasStr[] = new String[4];

            notasStr[0] = textFieldNota1.getText();
            notas[0] = Double.parseDouble(notasStr[0]);

            notasStr[1] = textFieldNota2.getText();
            notas[1] = Double.parseDouble(notasStr[1]);

            notasStr[2] = textFieldNota3.getText();
            notas[2] = Double.parseDouble(notasStr[2]);

            notasStr[3] = textFieldNota4.getText();
            notas[3] = Double.parseDouble(notasStr[3]);

            // somar notas com loop
            double mediaFinal = 0.0;
            int i = 0;
            while (i < notas.length){
                mediaFinal = mediaFinal + notas[i];
                i = i + 1;
            }

            mediaFinal = mediaFinal/ notas.length;

            String mediaFinalStr = String.format("%.2f", mediaFinal);

            labelMediaFinal.setText("Média Final: " + mediaFinalStr);

            // situação

            if (mediaFinal >= 6) {
                labelSituacao.setText("Situação: " + "Aprovado");
            }
                else if (mediaFinal <= 4) {
                labelSituacao.setText("Situação: " + "Reprovado");
            }
                else {
                labelSituacao.setText("Situação: "+ "Em recuperação");
            }

        } );

        // limpar
        buttonLimpar.setOnAction( click -> {
            System.out.println("Botão clicado!");
            textFieldNome.clear();
            textFieldNota1.clear();
            textFieldNota2.clear();
            textFieldNota3.clear();
            textFieldNota4.clear();
            labelAluno.setText("Nome do Aluno(a): ");
            labelMediaFinal.setText("Média Final: ");
            labelSituacao.setText("Situação:");
            textFieldNome.requestFocus();
        });

        // sair
        buttonSair.setOnAction(click -> {
            Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, "Confirmar a Saída?", ButtonType.YES, ButtonType.NO);
            Optional<ButtonType> botaoPressionado = alerta.showAndWait();

            if (botaoPressionado.get() == ButtonType.YES){
                Alert alerta2 = new Alert(Alert.AlertType.INFORMATION, "Até logo!");
                alerta2.showAndWait();
                System.exit(0);
            }
        });
    }


}
