package com.pgro.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.pgro.app.R;
import com.pgro.adapter.ExpandableListAdapter;
import com.pgro.adapter.ProductCategoryAdapter;
import com.pgro.app.BaseActivity;
import com.pgro.app.Constants;
import com.pgro.customview.AnimatedExpandableListView;
import com.pgro.dao.CategoryDao;
import com.pgro.dao.CombiningPeasDao;
import com.pgro.dataBean.CombiningPeasVo;
import com.pgro.dataBean.ProductDetailVo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PeasProductsActivity extends BaseActivity {

    private Context mContext;
    private ArrayList<CombiningPeasVo> combiningPeasVos;
    private ImageView mIvBack, mIvHelp;
    private TextView mTvTitle;
    private String mTitle = "";
    private String mAnaltyicsTitle = "";

    private ExpandableListAdapter listAdapter;
    private AnimatedExpandableListView expListView;
    private List<String> listDataHeader;
    private List<ProductDetailVo> ItemChildList;
    private HashMap<String, List<ProductDetailVo>> listDataChild;
    private boolean isFromSearch = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_peas_products);

        mContext = PeasProductsActivity.this;

        if (getIntent().getExtras() != null) {
            Bundle bundle = getIntent().getExtras();
            mTitle = bundle.getString("title");
            mAnaltyicsTitle = bundle.getString(Constants.KEY_ANALYTICS_TITLE);
            isFromSearch = bundle.getBoolean("isSearch");
            combiningPeasVos = (ArrayList<CombiningPeasVo>) getIntent().getSerializableExtra("peasList");

        }


        initView();
    }


    private void initView() {

        mIvBack = (ImageView) findViewById(R.id.ahl_ivBack);
        mIvHelp = (ImageView) findViewById(R.id.ppa_ivHelp);
        mTvTitle = (TextView) findViewById(R.id.ppa_tvTitle);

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

                Intent helpIntent = new Intent(PeasProductsActivity.this, HelpActivity.class);
                startActivity(helpIntent);
                overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
            }
        });

        prepareListData();

        // get the listview
        expListView = (AnimatedExpandableListView) findViewById(R.id.ppa_lvVarieties);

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
                if (groupPosition != previousGroup)
                    expListView.collapseGroup(previousGroup);
                previousGroup = groupPosition;
            }
        });

        if (isFromSearch) {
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
        // and arraylist of CombiningPeasVo type and vo.get(i).getProperty() in following
        //.setmValue() method

        for (int i = 0; i < combiningPeasVos.size(); i++) {

            listDataHeader.add(combiningPeasVos.get(i).getmProductName());

            ItemChildList = new ArrayList<>();

            ProductDetailVo productDetailVo0 = new ProductDetailVo();
            ItemChildList.add(productDetailVo0);

            ProductDetailVo productDetailVo1 = new ProductDetailVo();
            productDetailVo1.setmTitle("UK Agent: see page 8");
            productDetailVo1.setmValue(combiningPeasVos.get(i).getmUKAgent());
            productDetailVo1.setHeader(true);
            ItemChildList.add(productDetailVo1);

            ProductDetailVo productDetailVo2 = new ProductDetailVo();
            ItemChildList.add(productDetailVo2);


            ProductDetailVo productDetailVo4 = new ProductDetailVo();
            productDetailVo4.setmTitle("Yield as % control");
            productDetailVo4.setmValue(String.valueOf(combiningPeasVos.get(i).getmYieldasPercentControl()));
            ItemChildList.add(productDetailVo4);

            ProductDetailVo productDetailVo16 = new ProductDetailVo();
            ItemChildList.add(productDetailVo16);


            ProductDetailVo productDetailVo5 = new ProductDetailVo();
            productDetailVo5.setmTitle("Agronomic characters");
            productDetailVo5.setHeader(true);
            ItemChildList.add(productDetailVo5);

            ProductDetailVo productDetailVo6 = new ProductDetailVo();
            productDetailVo6.setmTitle("Earliness of ripening");
            productDetailVo6.setmValue(String.valueOf(combiningPeasVos.get(i).getmAgronomic_char_Earlinessofripe()));
            ItemChildList.add(productDetailVo6);

            ProductDetailVo productDetailVo7 = new ProductDetailVo();
            productDetailVo7.setmTitle("Straw length (cm)");
            productDetailVo7.setmValue(String.valueOf(combiningPeasVos.get(i).getmAgronomic_char_shortnessofstraw()));
            ItemChildList.add(productDetailVo7);

            ProductDetailVo productDetailVo8 = new ProductDetailVo();
            productDetailVo8.setmTitle("Standing ability at harvest");
            productDetailVo8.setmValue(String.valueOf(combiningPeasVos.get(i).getmAgronomic_char_standingabilityharvest()));
            ItemChildList.add(productDetailVo8);

            ProductDetailVo productDetailVo17 = new ProductDetailVo();
            ItemChildList.add(productDetailVo17);

            ProductDetailVo productDetailVo9 = new ProductDetailVo();
            productDetailVo9.setmTitle("Resistance to");
            productDetailVo9.setHeader(true);
            ItemChildList.add(productDetailVo9);

            ProductDetailVo productDetailVo10 = new ProductDetailVo();
            productDetailVo10.setmTitle("Pea wilt (Race 1)");
            productDetailVo10.setmValue(combiningPeasVos.get(i).getmResistancetoPeawilt());
            ItemChildList.add(productDetailVo10);

            ProductDetailVo productDetailVo11 = new ProductDetailVo();
            productDetailVo11.setmTitle("Downy mildew");
            productDetailVo11.setmValue(String.valueOf(combiningPeasVos.get(i).getmResistancetoDownymildew()));
            ItemChildList.add(productDetailVo11);

            ProductDetailVo productDetailVo9_12 = new ProductDetailVo();
            productDetailVo9_12.setmTitle("Powdery mildew");
            if (combiningPeasVos.get(i).getmResistancetoPowderymildew() != null)
                productDetailVo9_12.setmValue(String.valueOf(combiningPeasVos.get(i).getmResistancetoPowderymildew()));
            else
                productDetailVo9_12.setmValue("");
            ItemChildList.add(productDetailVo9_12);


            ProductDetailVo productDetailVo18 = new ProductDetailVo();
            ItemChildList.add(productDetailVo18);

            ProductDetailVo productDetailVo12 = new ProductDetailVo();
            productDetailVo12.setmTitle("Seed characters");
            productDetailVo12.setHeader(true);
            ItemChildList.add(productDetailVo12);

            ProductDetailVo productDetailVo13 = new ProductDetailVo();
            productDetailVo13.setmTitle("Thousand seed weight (g)(@15%mc)");
            productDetailVo13.setmValue(String.valueOf(combiningPeasVos.get(i).getmSeedcharacters_Thousandseedweight()));
            ItemChildList.add(productDetailVo13);

            ProductDetailVo productDetailVo14 = new ProductDetailVo();
            productDetailVo14.setmTitle("Protein content (% dry)");
            productDetailVo14.setmValue(String.valueOf(combiningPeasVos.get(i).getmSeedcharacters_ProteinContent()));
            ItemChildList.add(productDetailVo14);

            ProductDetailVo productDetailVo19 = new ProductDetailVo();
            ItemChildList.add(productDetailVo19);

            ProductDetailVo productDetailVo15 = new ProductDetailVo();
            productDetailVo15.setmTitle("Year first listed");
            productDetailVo15.setmValue(String.valueOf(combiningPeasVos.get(i).getmYearfirstlisted()));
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
        mFirebaseAnalytics.setCurrentScreen(this, mAnaltyicsTitle + "_" + mTitle.replace(" ", ""), null);

    }

}
