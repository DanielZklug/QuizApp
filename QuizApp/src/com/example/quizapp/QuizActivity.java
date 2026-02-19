package com.example.quizapp;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import java.util.ArrayList;

public class QuizActivity extends Activity {

    TextView questionText, validityText;
    Button a1, a2, a3, a4, nextBtn;

    ArrayList<Question> questions = new ArrayList<>();

    int index = 0;
    int score = 0;
    boolean answered = false;
    String playerName;

    Button[] buttons;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        playerName = getIntent().getStringExtra("name");

        questionText = findViewById(R.id.questionText);
        validityText = findViewById(R.id.validityText);
        a1 = findViewById(R.id.a1);
        a2 = findViewById(R.id.a2);
        a3 = findViewById(R.id.a3);
        a4 = findViewById(R.id.a4);
        nextBtn = findViewById(R.id.nextBtn);

        buttons = new Button[]{a1, a2, a3, a4};

        loadQuestions();
        showQuestion();

        for (int i = 0; i < buttons.length; i++) {
            final int pos = i;
                        buttons[i].setOnClickListener(new android.view.View.OnClickListener() {
                @Override
                public void onClick(android.view.View v) {
                    checkAnswer(pos);
                }
            });
        }

        nextBtn.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                index++;
                if (index < questions.size()) {
                    showQuestion();
                } else {
                    showResult();
                }
            }
        });    
    }

    void loadQuestions() {

        questions.add(new Question(
                "Quelle est la capitale du Cameroun ?",
                new String[]{"Douala", "Yaoundé", "Bafoussam", "Garoua"},
                1
        ));

        questions.add(new Question(
                "Android est basé sur quel noyau ?",
                new String[]{"Windows", "Linux", "MacOS", "Unix"},
                1
        ));

        questions.add(new Question(
                "Java est un langage...",
                new String[]{"Compilé uniquement", "Interprété uniquement", "Compilé et exécuté sur JVM", "Script"},
                2
        ));

        questions.add(new Question(
                "Quel composant affiche du texte ?",
                new String[]{"Button", "EditText", "TextView", "ImageView"},
                2
        ));

        questions.add(new Question(
                "Quelle extension pour un layout Android ?",
                new String[]{".java", ".kt", ".xml", ".html"},
                2
        ));
    }

    void showQuestion() {

        answered = false;
        nextBtn.setVisibility(View.INVISIBLE);
        validityText.setVisibility(View.INVISIBLE);

        Question q = questions.get(index);

        questionText.setText(q.question);

        for (int i = 0; i < buttons.length; i++) {
            buttons[i].setText(q.answers[i]);
            buttons[i].setBackgroundColor(Color.parseColor("#6200EE"));
            buttons[i].setEnabled(true);
        }
    }

    void checkAnswer(int selected) {

        if (answered) return;

        answered = true;

        Question q = questions.get(index);
        validityText.setVisibility(View.VISIBLE);

        if (selected == q.correctIndex) {
            validityText.setText("💪 Bonne Reponse !");
            buttons[selected].setBackgroundColor(Color.GREEN);
            score++;
        } else {
            validityText.setText("😢 Mauvaise Reponse !");
            buttons[selected].setBackgroundColor(Color.RED);
            buttons[q.correctIndex].setBackgroundColor(Color.GREEN);
        }

        for (Button b : buttons) {
            b.setEnabled(false);
        }

        nextBtn.setVisibility(View.VISIBLE);
    }

    void showResult() {

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Résultat");
        builder.setMessage(playerName + "\nScore : " + score + " / " + questions.size());
        builder.setCancelable(false);

        builder.setPositiveButton("OK",
                new android.content.DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(android.content.DialogInterface dialog, int which) {
                        finish();
                    }
                });

        builder.show();
    }
}