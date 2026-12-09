package kr.windy.testesp32;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private static final String ADMIN_ID = "admin";
    private static final String ADMIN_PW = "admin1234";
    private static final String PREFS = "login";
    private static final String KEY_ID = "saved_id";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText etId       = findViewById(R.id.etId);
        EditText etPassword = findViewById(R.id.etPassword);
        CheckBox cbSaveId   = findViewById(R.id.cbSaveId);
        Button btnAdminLogin = findViewById(R.id.btnAdminLogin);
        Button btnUserLogin  = findViewById(R.id.btnUserLogin);

        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        String savedId = prefs.getString(KEY_ID, null);
        if (savedId != null) {
            etId.setText(savedId);
            cbSaveId.setChecked(true);
        }

        btnAdminLogin.setOnClickListener(v -> {
            String id = etId.getText().toString().trim();
            String pw = etPassword.getText().toString().trim();
            if (id.equals(ADMIN_ID) && pw.equals(ADMIN_PW)) {
                SharedPreferences.Editor editor = prefs.edit();
                if (cbSaveId.isChecked()) {
                    editor.putString(KEY_ID, id);
                } else {
                    editor.remove(KEY_ID);
                }
                editor.apply();
                startActivity(new Intent(this, MainActivity.class));
                finish();
            } else {
                Toast.makeText(this, "아이디 또는 비밀번호가 올바르지 않습니다", Toast.LENGTH_SHORT).show();
            }
        });

        btnUserLogin.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }
}
