package com.dedigo.pmdm06_juego;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    // 2) Variables
    Button btJugar;
    TextView txtRecord;
    Toast toast;
    int record = 0;
    ActivityResultLauncher<Intent> activityResultLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    new ActivityResultCallback<ActivityResult>() {
                        @Override
                        public void onActivityResult(ActivityResult activityResult) {
    // 1) crear una variable entera resultado que almacene activityResult.getResultCode()
                            int result = activityResult.getResultCode();
    // 2) crear una variable data de tipo Intent que almacene activityResult.getData()
                            Intent data = activityResult.getData();
    // 3) Hacer una condición que, si result es igual (==) a RESULT_OK, entonces la

                            if (result == RESULT_OK && data != null) {
                                    int record = data.getIntExtra("record", 0);
                                    txtRecord.setText("" + record);
                            }
                        }
                    }
         );

    @Override
    protected void onCreate(Bundle savedInstanceSate) {
        super.onCreate(savedInstanceSate);
        setContentView(R.layout.activity_main);

        txtRecord = findViewById(R.id.txtRecord);
        txtRecord.setText("" + record);

        btJugar = findViewById(R.id.btnJugar);

        btJugar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                toast = Toast.makeText(getApplicationContext(), "A Jugar!!", Toast.LENGTH_SHORT);
                toast.show();

                jugar();
            }


        });
    }

    public void jugar() {

        Intent gameActivity = new Intent(this, GameActivity.class);
        gameActivity.putExtra("record", record);
        activityResultLauncher.launch(gameActivity);
    }

    }
