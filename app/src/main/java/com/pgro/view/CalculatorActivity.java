package com.pgro.view;

import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.pgro.R;
import com.pgro.app.BaseActivity;
import com.pgro.app.Constants;
import com.pgro.customview.CustomTextView;
import com.pgro.util.Utils;

public class CalculatorActivity extends BaseActivity implements View.OnClickListener {

    private Typeface face = null;
    private Typeface faceRegular = null;
    private Typeface faceBold = null;

    private View rootView;
    public CustomTextView tvTitle;
    private TextView mTvSeedRate, mTvLossWeigth;
    private TextView mTvCalculate, mTvClearAll, mTvRestart;
    private TextView mTvLable1, mTvLable2, mTvLable3, mTvLable4, mTvUnit1, mTvUnit2, mTvUnit3;
    private TextView mTvFormulae, mTvResultLabel, mTvResult;
    private EditText mEtInput1, mEtInput2, mEtInput3, mEtInput4;
    private LinearLayout mLlResultContainer, mLlInputContainer, mLlFirstInputContainer, mlSeedRate, mllWeightLoss;
    private boolean isResultShow = false;
    private boolean isSeedRate = true;
    private boolean isError = false;
    private GradientDrawable bgShape1, bgShape2;

    private int calculatorType = 0;
    private String categoryName;
    private ImageView ivBack;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);

        face = Typeface.createFromAsset(getAssets(), "font/Montserrat-Light.ttf");
        faceRegular = Typeface.createFromAsset(getAssets(), "font/Montserrat-Regular.ttf");
        faceBold = Typeface.createFromAsset(getAssets(), "font/Montserrat-Bold.ttf");

        if (getIntent().getExtras() != null) {
            Bundle bundle = getIntent().getExtras();
            calculatorType = bundle.getInt("calculatortype", 0); // Default value is -1 if the key doesn't exist
            categoryName = bundle.getString("title", "");
        }

        Log.e("TYPE", "onCreate: "+ calculatorType );
        Log.e("TYPE", "onCreate: "+ categoryName );

        initView();
    }


    private void initView() {
        ivBack = (ImageView) findViewById(R.id.ahl_ivBack);
        mTvSeedRate = (TextView) findViewById(R.id.fcl_tvSeed);
        mTvLossWeigth = (TextView) findViewById(R.id.fcl_tvLossInRate);
        mTvCalculate = (TextView) findViewById(R.id.fcl_tvCalculate);
        mTvClearAll = (TextView) findViewById(R.id.fcl_tvClear);
        mTvRestart = (TextView) findViewById(R.id.fcl_tvRestart);
        tvTitle = (CustomTextView) findViewById(R.id.fcl_tvTitle);

        mlSeedRate = (LinearLayout) findViewById(R.id.llSeedRate);
        mllWeightLoss = (LinearLayout) findViewById(R.id.llWeightLoss);

        mTvLable1 = (TextView) findViewById(R.id.fcl_tvLabel1);
        mTvLable2 = (TextView) findViewById(R.id.fcl_tvLabel2);
        mTvLable3 = (TextView) findViewById(R.id.fcl_tvLabel3);
        mTvLable4 = (TextView) findViewById(R.id.fcl_tvLabel4);

        mTvUnit1 = (TextView) findViewById(R.id.fcl_tvUnit1);
        mTvUnit2 = (TextView) findViewById(R.id.fcl_tvUnit2);
        mTvUnit3 = (TextView) findViewById(R.id.fcl_tvUnit3);

        mTvFormulae = (TextView) findViewById(R.id.fcl_tvFormulaeLabel);
        mTvResultLabel = (TextView) findViewById(R.id.fcl_tvResultLabel);
        mTvResult = (TextView) findViewById(R.id.fcl_tvResult);


        mEtInput1 = (EditText) findViewById(R.id.fcl_etInput1);
        mEtInput2 = (EditText) findViewById(R.id.fcl_etInput2);
        mEtInput3 = (EditText) findViewById(R.id.fcl_etInput3);
        mEtInput4 = (EditText) findViewById(R.id.fcl_etInput4);

        mLlInputContainer = (LinearLayout) findViewById(R.id.fcl_llCalcInputContainer);
        mLlResultContainer = (LinearLayout) findViewById(R.id.fcl_llCalResultContainer);
        mLlFirstInputContainer = (LinearLayout) findViewById(R.id.fcl_llFirstInputContainer);

        mTvLable1.setTypeface(face);
        mTvLable2.setTypeface(face);
        mTvLable3.setTypeface(face);
        mTvLable4.setTypeface(face);

        mEtInput1.setTypeface(face);
        mEtInput2.setTypeface(face);
        mEtInput3.setTypeface(face);
        mEtInput4.setTypeface(face);

        mTvUnit1.setTypeface(face);
        mTvUnit2.setTypeface(face);
        mTvUnit3.setTypeface(face);

        tvTitle.setTypeface(face);

        /*ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
            }
        });*/

        mTvSeedRate.setOnClickListener(this);
        mTvLossWeigth.setOnClickListener(this);
        mTvCalculate.setOnClickListener(this);
        mTvClearAll.setOnClickListener(this);
        mTvRestart.setOnClickListener(this);

        mTvLable1.setText(getResources().getString(R.string.calc_lable_thousand_seed_weight));
        mTvLable2.setText(getResources().getString(R.string.calc_lable_target_population));
        mTvLable3.setText(getResources().getString(R.string.calc_lable_germination));
        mTvLable4.setText(getResources().getString(R.string.calc_label_field_losses));

        mTvUnit1.setText("Sq/m");
        mTvUnit2.setText("%");
        mTvUnit3.setText("%");

        bgShape1 = (GradientDrawable) getResources().getDrawable(R.drawable.round_square_left_top_bottom_corner);
        bgShape2 = (GradientDrawable) getResources().getDrawable(R.drawable.round_square_right_top_bottom_corner);

        if (calculatorType == Constants.LOSS_IN_WEIGHT_CALCULATOR_TYPE) {
            isSeedRate = false;
            clearAllInput();
            mLlResultContainer.setVisibility(View.GONE);
            mLlInputContainer.setVisibility(View.VISIBLE);
            showLossWeightCalc();
        } else {
            isSeedRate = true;
            clearAllInput();
            mLlResultContainer.setVisibility(View.GONE);
            mLlInputContainer.setVisibility(View.VISIBLE);
            showSeedRateCalc();
        }
    }


    @Override
    public void onClick(View view) {
        switch (view.getId()) {

            case R.id.fcl_tvSeed:
                isSeedRate = true;
                clearAllInput();
                mLlResultContainer.setVisibility(View.GONE);
                mLlInputContainer.setVisibility(View.VISIBLE);
                showSeedRateCalc();
                break;

            case R.id.fcl_tvLossInRate:
                isSeedRate = false;
                clearAllInput();
                mLlResultContainer.setVisibility(View.GONE);
                mLlInputContainer.setVisibility(View.VISIBLE);
                showLossWeightCalc();
                break;

            case R.id.fcl_tvCalculate:
                validateInputs();
                break;

            case R.id.fcl_tvClear:

                clearAllInput();
                break;

            case R.id.fcl_tvRestart:

                clearAllInput();
                mLlResultContainer.setVisibility(View.GONE);
                mLlInputContainer.setVisibility(View.VISIBLE);
                if (isSeedRate) {
                    showSeedRateCalc();
                } else {
                    showLossWeightCalc();
                }
                break;
        }
    }

    private void showSeedRateCalc() {
        mTvLable1.setVisibility(View.VISIBLE);
        mLlFirstInputContainer.setVisibility(View.VISIBLE);

        // bgShape1.mutate();
        //  bgShape1.setColor(getContext().getResources().getColor(R.color.green_5));
        mTvSeedRate.setTextColor(getResources().getColor(R.color.offwhite));

        //bgShape2.mutate();
        // bgShape2.setColor(getContext().getResources().getColor(R.color.offwhite));
        mTvLossWeigth.setTextColor(getResources().getColor(R.color.blue_light));

        //layout.setBackgroundResource(R.drawable.background_image);
        mlSeedRate.setBackgroundResource(R.drawable.round_square_left_top_bottom_corner);
        mllWeightLoss.setBackgroundResource(R.drawable.round_square_right_top_bottom_corner);


        mTvLable1.setText(getResources().getString(R.string.calc_lable_thousand_seed_weight));
        mTvLable2.setText(getResources().getString(R.string.calc_lable_target_population));
        mTvLable3.setText(getResources().getString(R.string.calc_lable_germination));
        mTvLable4.setText(getResources().getString(R.string.calc_label_field_losses));

        mTvUnit1.setText("Sq/m");
        mTvUnit2.setText("%");
        mTvUnit3.setText("%");


    }

    private void showLossWeightCalc() {

        mTvLable1.setVisibility(View.GONE);
        mLlFirstInputContainer.setVisibility(View.GONE);

        //bgShape1.mutate();
        // bgShape1.setColor(getContext().getResources().getColor(R.color.offwhite));
        // mTvSeedRate.setBackground(bgShape1);
        mTvSeedRate.setTextColor(getResources().getColor(R.color.blue_light));

        //mTvSeedRate.setBackgroundResource(R.drawable.round_square_right_top_bottom_corner);

        //  bgShape2.mutate();
        //  bgShape2.setColor(getContext().getResources().getColor(R.color.green_5));
        // mTvLossWeigth.setBackground(bgShape2);
        mTvLossWeigth.setTextColor(getResources().getColor(R.color.offwhite));

        mllWeightLoss.setBackgroundResource(R.drawable.round_square_left_top_bottom_corner);
        mlSeedRate.setBackgroundResource(R.drawable.round_square_right_top_bottom_corner);

        mTvLable2.setText(getResources().getString(R.string.calc_label_initial_weight));
        mTvLable3.setText(getResources().getString(R.string.calc_label_initial_moisture));
        mTvLable4.setText(getResources().getString(R.string.calc_label_final_moisture));

        mTvUnit1.setText("(t)");
        mTvUnit2.setText("%");
        mTvUnit3.setText("%");

    }

    private void clearAllInput() {
        mEtInput1.setText("");
        mEtInput2.setText("");
        mEtInput3.setText("");
        mEtInput4.setText("");
    }

    private void validateInputs() {

        if (isSeedRate) {
            if (TextUtils.isEmpty(mEtInput1.getText().toString().trim()) || TextUtils.isEmpty(mEtInput2.getText().toString().trim()) || TextUtils.isEmpty(mEtInput3.getText().toString().trim()) || TextUtils.isEmpty(mEtInput4.getText().toString().trim())) {
                isError = true;
            } else {
                isError = false;
            }
        } else {
            if (TextUtils.isEmpty(mEtInput2.getText().toString().trim()) || TextUtils.isEmpty(mEtInput3.getText().toString().trim()) || TextUtils.isEmpty(mEtInput4.getText().toString().trim())) {
                isError = true;
            } else {
                isError = false;
            }
        }

        if (!isError) {
            calculate();
        } else {
            Utils.showDialog(CalculatorActivity.this, getString(R.string.app_name), "All fields are required.", false, Constants.DLG_NO_ACTION, true);
        }

    }


    private void calculate() {

        double result = 0;
        double input1;
        double input2;
        double input3;
        double input4;

        input2 = Double.parseDouble(mEtInput2.getText().toString());
        input3 = Double.parseDouble(mEtInput3.getText().toString());
        input4 = Double.parseDouble(mEtInput4.getText().toString());


        if (isSeedRate) {

            if (input3 == 0) {
                Utils.showDialog(CalculatorActivity.this, getResources().getString(R.string.app_name), "Germination value can not be 0.", false, Constants.DLG_NO_ACTION, true);
            } else if (input4 >= 100) {
                Utils.showDialog(CalculatorActivity.this, getResources().getString(R.string.app_name), "Field losses must be less than 100.", false, Constants.DLG_NO_ACTION, true);
            } else {
                input1 = Double.parseDouble(mEtInput1.getText().toString());

                result = (((input1 * input2) / input3) * 100) / (100 - input4);
                mTvFormulae.setText("((" + input1 + " x " + input2 + ") / " + input3 + ") x 100 / (100 - " + input4 + ")");
                mTvResultLabel.setText("CALCULATED SEED RATE (kg/ha)");
                mLlResultContainer.setVisibility(View.VISIBLE);
                mLlInputContainer.setVisibility(View.GONE);


                mTvResult.setText(Double.toString(Utils.roundDouble(result, 2)));
            }


        } else {

            if (input4 >= 100) {
                Utils.showDialog(CalculatorActivity.this, getResources().getString(R.string.app_name), "Final moisture content must be less than 100.", false, Constants.DLG_NO_ACTION, true);
            } else {
                result = input2 - (input2 * (100 - input3) / (100 - input4));
                mTvFormulae.setText(input2 + " - (" + input2 + " x (100" + " - " + input3 + ") / (100 - " + input4 + "))");
                mTvResultLabel.setText("CALCULATED LOSS IN WEIGHT (tonnes)");
                mLlResultContainer.setVisibility(View.VISIBLE);
                mLlInputContainer.setVisibility(View.GONE);


                mTvResult.setText(Double.toString(Utils.roundDouble(result, 2)));
            }
        }


    }
}
