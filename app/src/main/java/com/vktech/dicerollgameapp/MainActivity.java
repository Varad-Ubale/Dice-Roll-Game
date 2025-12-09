package com.vktech.dicerollgameapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    ImageView diceImage;
    TextView resultText;
    Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        diceImage = findViewById(R.id.diceImage);
        resultText = findViewById(R.id.resultText);
        Button rollButton = findViewById(R.id.rollButton);

        rollButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                rollDice();
            }
        });
    }

    private void rollDice() {
        int diceNumber = random.nextInt(6) + 1;

        int drawableResource = getResources().getIdentifier(
                "dice_" + diceNumber, "drawable", getPackageName());

        diceImage.setImageResource(drawableResource);
        resultText.setText("You rolled a " + diceNumber);
    }
}