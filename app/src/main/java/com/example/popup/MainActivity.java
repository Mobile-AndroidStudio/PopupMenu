package com.example.popup;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.Toast;
import com.example.popup.R;


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button bt = findViewById(R.id.button_menu);

        bt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                PopupMenu menu = new PopupMenu(MainActivity.this, bt);
                MenuInflater inflater = menu.getMenuInflater();
                inflater.inflate(R.menu.menu_main, menu.getMenu());
                menu.show();

                menu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        int id = item.getItemId();
                            if (id==R.id.action_afficher) {
                                Toast.makeText(MainActivity.this,
                                        "Afficher sélectionné", Toast.LENGTH_SHORT).show();
                                return true;
                            }
                            if(id==R.id.action_settings) {
                                Toast.makeText(MainActivity.this,
                                        "Settings sélectionné", Toast.LENGTH_SHORT).show();
                                return true;

                        }
                        return false;
                    }
                });
            }
        });
    }
}
