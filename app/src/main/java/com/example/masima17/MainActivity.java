package com.example.ex172026;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

/**
 * MainActivity demonstrates the use of five different types of AlertDialogs
 * and includes an options menu to navigate to the credits screen.
 */
public class MainActivity extends AppCompatActivity {

    private Button btn1, btn2, btn3, btn4, btn5;

    /**
     * Initializes the activity layout, buttons, and dialog click listeners.
     *
     * @param savedInstanceState previously saved instance state, or {@code null}
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);
        btn5 = findViewById(R.id.btn5);

        btn1.setOnClickListener(v -> showMessageOnlyDialog());
        btn2.setOnClickListener(v -> showIconDialog());
        btn3.setOnClickListener(v -> showIconAndCloseDialog());
        btn4.setOnClickListener(v -> showInputDialog());
        btn5.setOnClickListener(v -> showRandomColorDialog());
    }

    /**
     * Shows an AlertDialog with a message only.
     */
    private void showMessageOnlyDialog() {
        new AlertDialog.Builder(this)
                .setMessage("הודעה בלבד")
                .show();
    }

    /**
     * Shows an AlertDialog with a message and an icon.
     */
    private void showIconDialog() {
        new AlertDialog.Builder(this)
                .setIcon(android.R.drawable.ic_dialog_info)
                .setMessage("הודעה עם איור")
                .show();
    }

    /**
     * Shows an AlertDialog with an icon, message, and a close button.
     */
    private void showIconAndCloseDialog() {
        new AlertDialog.Builder(this)
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setTitle("הודעה")
                .setMessage("הודעה עם איור ולחצן סגירה")
                .setPositiveButton("סגור", (dialog, which) -> dialog.dismiss())
                .show();
    }

    /**
     * Shows an AlertDialog with an input field and action buttons.
     */
    private void showInputDialog() {
        EditText input = new EditText(this);
        input.setHint("הכנס טקסט");

        new AlertDialog.Builder(this)
                .setTitle("קלט")
                .setView(input)
                .setPositiveButton("אישור", (dialog, which) -> {
                    String text = input.getText().toString().trim();
                    Toast.makeText(this, text.isEmpty() ? "לא הוזן טקסט" : text, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("ביטול", null)
                .show();
    }

    /**
     * Shows an AlertDialog that changes the root background color randomly or resets it.
     */
    private void showRandomColorDialog() {
        View root = findViewById(R.id.mainLayout);
        new AlertDialog.Builder(this)
                .setTitle("צבע רקע")
                .setMessage("לבחור צבע אקראי או לאפס?")
                .setPositiveButton("אקראי", (dialog, which) -> {
                    Random rnd = new Random();
                    int color = Color.rgb(rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
                    if (root != null) {
                        root.setBackgroundColor(color);
                    }
                })
                .setNeutralButton("איפוס", (dialog, which) -> {
                    if (root != null) {
                        root.setBackgroundColor(Color.WHITE);
                    }
                })
                .setNegativeButton("סגור", null)
                .show();
    }

    /**
     * Inflates the options menu from {@code res/menu/main.xml}.
     *
     * @param menu the options menu
     * @return {@code true} if created
     */
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    /**
     * Handles options menu clicks and opens {@link MainActivity2}.
     *
     * @param item selected menu item
     * @return {@code true} if handled
     */
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.menu_credits) {
            startActivity(new Intent(this, MainActivity2.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}