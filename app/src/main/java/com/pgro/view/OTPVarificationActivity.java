package com.pgro.view;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.pgro.R;

public class OTPVarificationActivity extends AppCompatActivity implements View.OnClickListener {
    private Button codeSubmitButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_otpvarification);

        initView();
    }

    private void initView() {
        codeSubmitButton = findViewById(R.id.btnCodeSubmit);
        codeSubmitButton.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnCodeSubmit:
                Intent intent = new Intent(OTPVarificationActivity.this, ResetPasswordactivity.class);
                startActivity(intent);
                break;

        }
    }
}