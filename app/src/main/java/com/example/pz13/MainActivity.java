package com.example.pz13;


import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void click(View v) {
        Intent i = new Intent(this, MediaService.class);

        if (v.getId() == R.id.start) {
            startService(i);
            Toast.makeText(this, "Музыка запущена", Toast.LENGTH_SHORT).show();
        }
        else if (v.getId() == R.id.stop) {
            stopService(i);
            Toast.makeText(this, "Сервис остановлен", Toast.LENGTH_SHORT).show();
        }
        else if (v.getId() == R.id.pause) {
            i.setAction("PAUSE");
            startService(i);
            Toast.makeText(this, "Музыка на паузе", Toast.LENGTH_SHORT).show();
        }
        else if (v.getId() == R.id.resume) {
            i.setAction("RESUME");
            startService(i);
            Toast.makeText(this, "Музыка возобновлена", Toast.LENGTH_SHORT).show();
        }
    }
}