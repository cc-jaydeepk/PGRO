package com.pgro.view;

import android.content.Intent;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.pgro.R;
import com.pgro.app.BaseActivity;
import com.pgro.fragment.CalculatorFragment;
import com.pgro.fragment.HomeFragment;

public class CalculatorActivity extends BaseActivity {

    private ImageView ivBack, ivHelp;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);

        initView();
    }


    private void initView()
    {
        ivBack = (ImageView) findViewById(R.id.ahl_ivBack);
        ivHelp = (ImageView) findViewById(R.id.cala_ivHelp);

        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
            }
        });

        ivHelp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent helpIntent = new Intent(CalculatorActivity.this, HelpActivity.class);

                startActivity(helpIntent);
                overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
            }
        });


    }


}
