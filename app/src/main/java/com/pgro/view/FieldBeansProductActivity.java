package com.pgro.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.pgro.app.R;
import com.pgro.adapter.ExpandableListAdapter;
import com.pgro.app.BaseActivity;
import com.pgro.app.Constants;
import com.pgro.customview.AnimatedExpandableListView;
import com.pgro.dataBean.FieldBeansVo;
import com.pgro.dataBean.ProductDetailVo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class FieldBeansProductActivity extends BaseActivity {

    private Context mContext;
    private ArrayList<FieldBeansVo> fieldBeansVos;
    private ImageView mIvBack, mIvHelp;
    private TextView mTvTitle;
    private String mTitle = "";
    private String mParentTitle = "";
    private int mParentId = Constants.SPRING_BEANS_CATEGORY_ID;

    private ExpandableListAdapter listAdapter;
    private AnimatedExpandableListView expListView;
    private List<String> listDataHeader;
    private List<ProductDetailVo> ItemChildList;
    private HashMap<String, List<ProductDetailVo>> listDataChild;
    private boolean isFromSearch = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_field_beans_product);

        mContext = FieldBeansProductActivity.this;

        if (getIntent().getExtras() != null) {
            Bundle bundle = getIntent().getExtras();
            mTitle = bundle.getString("title", "");
            mParentTitle = bundle.getString("parentTitle", "");
            mParentId = bundle.getInt("parentId");
            isFromSearch = bundle.getBoolean("isSearch");
            fieldBeansVos = (ArrayList<FieldBeansVo>) getIntent().getSerializableExtra("peasList");

        }


        initView();
    }


    private void initView() {

        mIvBack = (ImageView) findViewById(R.id.ahl_ivBack);
        mIvHelp = (ImageView) findViewById(R.id.fbpa_ivHelp);
        mTvTitle = (TextView) findViewById(R.id.fbpa_tvTitle);

        mTvTitle.setText(mTitle.toUpperCase());
        mIvBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
            }
        });

        mIvHelp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent helpIntent = new Intent(FieldBeansProductActivity.this, HelpActivity.class);

                startActivity(helpIntent);
                overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
            }
        });

        prepareListData();

        // get the listview
        expListView = (AnimatedExpandableListView) findViewById(R.id.fbpa_lvVarieties);

        expListView.setGroupIndicator(null);
        // preparing list data

        listAdapter = new ExpandableListAdapter(this, listDataHeader, listDataChild, false);

        // setting list adapter
        expListView.setAdapter(listAdapter);

        expListView.setOnGroupClickListener(new ExpandableListView.OnGroupClickListener() {

            @Override
            public boolean onGroupClick(ExpandableListView parent, View v, int groupPosition, long id) {

                if (expListView.isGroupExpanded(groupPosition)) {
                    expListView.collapseGroup(groupPosition);
                } else {
                    expListView.expandGroup(groupPosition);
                }
                return true;
            }

        });

        expListView.setOnGroupExpandListener(new AnimatedExpandableListView.OnGroupExpandListener() {
            int previousGroup = -1;

            @Override
            public void onGroupExpand(int groupPosition) {
                if(groupPosition != previousGroup)
                    expListView.collapseGroup(previousGroup);
                previousGroup = groupPosition;
            }
        });

        if(isFromSearch)
        {
            expListView.expandGroup(0);
        }
    }


    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
        overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
    }

    /**
     * Preparing the list data
     */
    private void prepareListData() {
        listDataHeader = new ArrayList<>();
        listDataChild = new HashMap<>();


        // Adding child data
        // values logic will be a for loop with size of data rows from table
        // and arraylist of FieldBeansVo type and vo.get(i).getProperty() in following
        //.setmValue() method

        for (int i = 0; i < fieldBeansVos.size(); i++) {

            listDataHeader.add(fieldBeansVos.get(i).getmProductName());

            ItemChildList = new ArrayList<>();

            ProductDetailVo productDetailVo0 = new ProductDetailVo();
            ItemChildList.add(productDetailVo0);

            ProductDetailVo productDetailVo1 = new ProductDetailVo();
            productDetailVo1.setmTitle("UK Agent see appendix");
            productDetailVo1.setmValue(fieldBeansVos.get(i).getmUKAgent());
            productDetailVo1.setHeader(true);
            ItemChildList.add(productDetailVo1);

            ProductDetailVo productDetailVo2 = new ProductDetailVo();
            ItemChildList.add(productDetailVo2);


            ProductDetailVo productDetailVo4 = new ProductDetailVo();
           /* if (mParentId == Constants.SPRING_BEANS_CATEGORY_ID)
                productDetailVo4.setmTitle("Yield as % Control (5.44 t/ha) 5 year mean");
            else
                productDetailVo4.setmTitle("Yield as % Control (4.89/ha) 5 year mean");*/
            productDetailVo4.setmTitle("Yield as % control");
            productDetailVo4.setmValue(String.valueOf(fieldBeansVos.get(i).getmYieldasPercentControl()));
            ItemChildList.add(productDetailVo4);

            ProductDetailVo productDetailVo16 = new ProductDetailVo();
            ItemChildList.add(productDetailVo16);


            ProductDetailVo productDetailVo5 = new ProductDetailVo();
            productDetailVo5.setmTitle("Agronomic characters");
            productDetailVo5.setHeader(true);
            ItemChildList.add(productDetailVo5);

            ProductDetailVo productDetailVo10 = new ProductDetailVo();
            productDetailVo10.setmTitle("Flower colour (C=coloured)");
            productDetailVo10.setmValue(String.valueOf(fieldBeansVos.get(i).getmAgronomic_char_Flowercolour()));
            ItemChildList.add(productDetailVo10);

            ProductDetailVo productDetailVo6 = new ProductDetailVo();
            productDetailVo6.setmTitle("Earliness of ripening");
            productDetailVo6.setmValue(String.valueOf(fieldBeansVos.get(i).getmAgronomic_char_Earlinessofripe()));
            ItemChildList.add(productDetailVo6);

            ProductDetailVo productDetailVo7 = new ProductDetailVo();
            productDetailVo7.setmTitle("Straw length (cm)");
            productDetailVo7.setmValue(String.valueOf(fieldBeansVos.get(i).getmAgronomic_char_shortnessofstraw()));
            ItemChildList.add(productDetailVo7);

            ProductDetailVo productDetailVo8 = new ProductDetailVo();
            productDetailVo8.setmTitle("Standing ability at harvest");
            productDetailVo8.setmValue(String.valueOf(fieldBeansVos.get(i).getmAgronomic_char_standingabilityharvest()));
            ItemChildList.add(productDetailVo8);

            ProductDetailVo productDetailVo17 = new ProductDetailVo();
            ItemChildList.add(productDetailVo17);

            ProductDetailVo productDetailVo9 = new ProductDetailVo();
            productDetailVo9.setmTitle("Resistance to");
            productDetailVo9.setHeader(true);
            ItemChildList.add(productDetailVo9);

            ProductDetailVo productDetailVo11 = new ProductDetailVo();
            productDetailVo11.setmTitle("Downy mildew");
            productDetailVo11.setmValue(String.valueOf(fieldBeansVos.get(i).getmResistancetoDownymildew()));
            ItemChildList.add(productDetailVo11);

            ProductDetailVo productDetailVo9_12 = new ProductDetailVo();
            productDetailVo9_12.setmTitle("Rust");
            productDetailVo9_12.setmValue(String.valueOf(fieldBeansVos.get(i).getmResistancetoRust()));
            ItemChildList.add(productDetailVo9_12);

            ProductDetailVo productDetailVo18 = new ProductDetailVo();
            ItemChildList.add(productDetailVo18);

            ProductDetailVo productDetailVo12 = new ProductDetailVo();
            productDetailVo12.setmTitle("Seed characters");
            productDetailVo12.setHeader(true);
            ItemChildList.add(productDetailVo12);

            ProductDetailVo productDetailVo13 = new ProductDetailVo();
            productDetailVo13.setmTitle("Thousand seed weight (g)(@15%mc)");
            productDetailVo13.setmValue(String.valueOf(fieldBeansVos.get(i).getmSeedcharacters_Thousandseedweight()));
            ItemChildList.add(productDetailVo13);

            ProductDetailVo productDetailVo14 = new ProductDetailVo();
            productDetailVo14.setmTitle("Protein content (% dry)");
            productDetailVo14.setmValue(String.valueOf(fieldBeansVos.get(i).getmSeedcharacters_ProteinContent()));
            ItemChildList.add(productDetailVo14);

            ProductDetailVo productDetailVo19 = new ProductDetailVo();
            ItemChildList.add(productDetailVo19);

            ProductDetailVo productDetailVo15 = new ProductDetailVo();
            productDetailVo15.setmTitle("Year first listed");
            productDetailVo15.setmValue(String.valueOf(fieldBeansVos.get(i).getmYearfirstlisted()));
            productDetailVo15.setHeader(false);
            ItemChildList.add(productDetailVo15);

            ProductDetailVo productDetailVo20 = new ProductDetailVo();
            ItemChildList.add(productDetailVo20);

            listDataChild.put(listDataHeader.get(i), ItemChildList);
        }


    }

    @Override
    protected void onResume() {

        super.onResume();
        FirebaseAnalytics mFirebaseAnalytics = FirebaseAnalytics.getInstance(this);
        mFirebaseAnalytics.setCurrentScreen(this, "FieldBeans" + "_" + mParentTitle.replace(" ", "") + "_" + mTitle.replace(" ", ""), null);

    }

}

