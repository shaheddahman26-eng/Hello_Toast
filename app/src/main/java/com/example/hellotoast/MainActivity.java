package com.example.hellotoast;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.graphics.Color;

public class MainActivity extends AppCompatActivity {


    private TextView showCountTextView;
    private Button toastButton, countButton, zeroButton;
    private int count = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        showCountTextView = findViewById(R.id.show_count);
        toastButton = findViewById(R.id.button_toast);
        countButton = findViewById(R.id.button_count);
        zeroButton = findViewById(R.id.button_zero);


        zeroButton.setBackgroundColor(Color.GRAY);

        countButton.setBackgroundColor(Color.parseColor("#D3D3D3"));


        toastButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Hello Toast!", Toast.LENGTH_SHORT).show();
            }
        });


        countButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count++;
                showCountTextView.setText(String.valueOf(count));


                if (count % 2 == 0) {
                    countButton.setBackgroundColor(Color.BLUE);
                } else {
                    countButton.setBackgroundColor(Color.GREEN);
                }


                if (count != 0) {
                    zeroButton.setBackgroundColor(Color.parseColor("#FFA500"));
                }
            }
        });


        zeroButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                count = 0;
                showCountTextView.setText("0");


                zeroButton.setBackgroundColor(Color.GRAY);


                countButton.setBackgroundColor(Color.parseColor("#D3D3D3"));
            }
        });
    }
}