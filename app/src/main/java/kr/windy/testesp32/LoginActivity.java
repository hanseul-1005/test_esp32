package kr.windy.testesp32;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private static final String ADMIN_ID = "admin";
    private static final String ADMIN_PW = "admin1234";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText etId = findViewById(R.id.etId);
        EditText etPassword = findViewById(R.id.etPassword);
        Button btnAdminLogin = findViewById(R.id.btnAdminLogin);
        Button btnUserLogin = findViewById(R.id.btnUserLogin);

        btnAdminLogin.setOnClickListener(v -> {
            String id = etId.getText().toString().trim();
            String pw = etPassword.getText().toString().trim();
            if (id.equals(ADMIN_ID) && pw.equals(ADMIN_PW)) {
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
