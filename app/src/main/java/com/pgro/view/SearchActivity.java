package com.pgro.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.pgro.app.R;
import com.pgro.adapter.SearchListAdapter;
import com.pgro.app.BaseActivity;
import com.pgro.app.Constants;
import com.pgro.dao.CategoryDao;
import com.pgro.dao.CombiningPeasDao;
import com.pgro.dao.FieldBeansDao;
import com.pgro.dao.ViningPeasDao;
import com.pgro.dataBean.CategoryVo;
import com.pgro.dataBean.CombiningPeasVo;
import com.pgro.dataBean.FieldBeansVo;
import com.pgro.dataBean.ViningPeasVo;
import com.pgro.fragment.CmsProductFragment;
import com.pgro.fragment.PeasVarietyFragment;
import com.pgro.fragment.PestAndDiseaseFragment;
import com.pgro.fragment.PetsAndDiseaseDetailFragment;
import com.pgro.fragment.SubCategoryFragment;
import com.pgro.util.Utils;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SearchActivity extends BaseActivity {

    private Context mContext;
    private SearchListAdapter mSearchListAdapter;
    private ListView mLvSearchResults;
    private EditText etSearch;
    private TextView tvNoResults;
    private ArrayList<CategoryVo> mCategoryList;
    //private ArrayList<CombiningPeasVo> mCombiningPeasList;
    // private ArrayList<FieldBeansVo> mFieldBeansList;
    // private ArrayList<ViningPeasVo> mViningPeasList;
    private ArrayList<Object> mSearchList;
    private CategoryDao categoryDao;
    private CombiningPeasDao combiningPeasDao;
    private FieldBeansDao fieldBeansDao;
    private ViningPeasDao viningPeasDao;
    private ImageView ivBack, ivSearch;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        mContext = SearchActivity.this;
        categoryDao = new CategoryDao(mContext);
        combiningPeasDao = new CombiningPeasDao(mContext);
        fieldBeansDao = new FieldBeansDao(mContext);
        viningPeasDao = new ViningPeasDao(mContext);

        mCategoryList = new ArrayList<>();
        /*mCombiningPeasList = new ArrayList<>();
        mFieldBeansList = new ArrayList<>();
        mViningPeasList = new ArrayList<>();*/

        mCategoryList = categoryDao.getAllCategories();
       /* mCombiningPeasList = combiningPeasDao.getCombiningPeas();
        mFieldBeansList = fieldBeansDao.getFieldBeans();
        mViningPeasList = viningPeasDao.getAllViningPeas();*/


        initView();
    }


    private void initView() {

        mLvSearchResults = (ListView) findViewById(R.id.sa_lvSearchResult);
        ivBack = (ImageView) findViewById(R.id.ahl_ivBack);
        ivSearch = (ImageView) findViewById(R.id.sa_ivSearch);
        etSearch = (EditText) findViewById(R.id.sa_etSearch);
        tvNoResults = (TextView) findViewById(R.id.sa_tvNoResuult);

        etSearch.setHintTextColor(getResources().getColor(R.color.grey_text));

        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
            }
        });

        ivSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                InputMethodManager imm = (InputMethodManager) mContext.getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.hideSoftInputFromWindow(etSearch.getWindowToken(), 0);

                doSearch();
            }
        });


        mLvSearchResults.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                openScreen(position);
            }
        });


    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
        overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
    }

    private void doSearch() {

        if (etSearch.getText().toString().trim().isEmpty()) {

            etSearch.setError("Please enter the search term.");
        } else {

            String searchTerm = etSearch.getText().toString().trim();

            if (searchTerm.contains(">")) {
                searchTerm = searchTerm.replace(">", "&gt;");
            }
            if (searchTerm.contains("<")) {
                searchTerm = searchTerm.replace("<", "&lt;");
            }
            if (searchTerm.contains("'")) {
                searchTerm = searchTerm.replace("'", "&apos;");
            }
            if (searchTerm.contains("\"")) {
                searchTerm = searchTerm.replace("\"", "&quot;");
            }

            if (mSearchList == null) {
                mSearchList = new ArrayList<>();
            } else {
                mSearchList.clear();
            }

            for (int i = 0; i < mCategoryList.size(); i++) {

                String s1 = mCategoryList.get(i).getmDiscription();
                s1 = s1.replace("&lsquo;", "&apos;");
                s1 = s1.replace("&rsquo;", "&apos;");

                String s3 = mCategoryList.get(i).getmCategoryName();

                if ((Pattern.compile(Pattern.quote(searchTerm), Pattern.CASE_INSENSITIVE).matcher(s1).find() || Pattern.compile(Pattern.quote(searchTerm), Pattern.CASE_INSENSITIVE).matcher(s3).find()) && mCategoryList.get(i).getmCategoryParentID() != 0) {
                    mSearchList.add(mCategoryList.get(i));
                }
            }

            /*for (int i = 0; i < mCombiningPeasList.size(); i++) {

                String s1 = mCombiningPeasList.get(i).getmProductName();
                if (Pattern.compile(Pattern.quote(searchTerm), Pattern.CASE_INSENSITIVE).matcher(s1).find()) {
                    mSearchList.add(mCombiningPeasList.get(i));
                }
            }
            for (int i = 0; i < mFieldBeansList.size(); i++) {
                String s1 = mFieldBeansList.get(i).getmProductName();
                if (Pattern.compile(Pattern.quote(searchTerm), Pattern.CASE_INSENSITIVE).matcher(s1).find()) {
                    mSearchList.add(mFieldBeansList.get(i));
                }
            }
            for (int i = 0; i < mViningPeasList.size(); i++) {
                String s1 = mViningPeasList.get(i).getmProductName();
                if (Pattern.compile(Pattern.quote(searchTerm), Pattern.CASE_INSENSITIVE).matcher(s1).find()) {
                    mSearchList.add(mViningPeasList.get(i));
                }
            }*/


            if (mSearchList.size() > 0) {
                mLvSearchResults.setVisibility(View.VISIBLE);
                tvNoResults.setVisibility(View.GONE);

                if (mSearchListAdapter == null) {
                    mSearchListAdapter = new SearchListAdapter(mContext, mSearchList);
                    mLvSearchResults.setAdapter(mSearchListAdapter);
                } else {

                    mSearchListAdapter.notifyDataSetChanged();
                }
            } else {

                if (mSearchListAdapter != null) {
                    mSearchListAdapter.notifyDataSetChanged();
                }

                mLvSearchResults.setVisibility(View.GONE);
                tvNoResults.setVisibility(View.VISIBLE);

            }
        }

    }


    private void openScreen(int position) {

        boolean isCms = false;
        Intent intent = null;

        if (mSearchList.get(position) instanceof CategoryVo) {

            boolean hasChild = ((CategoryVo) mSearchList.get(position)).ismHasChild() == 1;
            boolean hasProduct = ((CategoryVo) mSearchList.get(position)).ismHasProduct() == 1;
            int parentId = (categoryDao.getCategoryVo(((CategoryVo) mSearchList.get(position)).getmCategoryParentID())).getmCategoryParentID();
            String parentTitle = (categoryDao.getCategoryVo(((CategoryVo) mSearchList.get(position)).getmCategoryParentID())).getmCategoryName();
            String mainParentTitle = "";

            if (parentId != 0) {
                mainParentTitle = ((categoryDao.getCategoryVo(parentId)).getmCategoryName());
                mainParentTitle = mainParentTitle + " > ";
            }

            if (mainParentTitle == null) {
                mainParentTitle = "";
            }

            if (hasProduct && parentId == Constants.COMBINING_PEAS_CATEGORY_ID) {

                ArrayList<CombiningPeasVo> combiningPeasVos;
                combiningPeasVos = combiningPeasDao.getCombiningPeasFromParentId(((CategoryVo) mSearchList.get(position)).getmCategoryId());

                intent = new Intent(SearchActivity.this, PeasProductsActivity.class);
                intent.putExtra("peasList", combiningPeasVos);
                intent.putExtra("title", parentTitle + " > " + ((CategoryVo) mSearchList.get(position)).getmCategoryName());
                intent.putExtra(Constants.KEY_ANALYTICS_TITLE, "Peas_" + ((CategoryVo) mSearchList.get(position)).getmCategoryName());

            } else if (hasProduct && parentId == Constants.FIELD_BEANS_CATEGORY_ID) {

                ArrayList<FieldBeansVo> fieldBeansVos;
                fieldBeansVos = fieldBeansDao.getFieldBeansFromParentId(((CategoryVo) mSearchList.get(position)).getmCategoryId());

                intent = new Intent(SearchActivity.this, FieldBeansProductActivity.class);
                intent.putExtra("peasList", fieldBeansVos);
                intent.putExtra("title", parentTitle + " > " + ((CategoryVo) mSearchList.get(position)).getmCategoryName());
                intent.putExtra("parentTitle", parentTitle);
                intent.putExtra("parentId", ((CategoryVo) mSearchList.get(position)).getmCategoryParentID());
            } else if (((CategoryVo) mSearchList.get(position)).getmCategoryParentID() == Constants.VINING_PEAS_CATEGORY_ID && hasProduct) {

                intent = new Intent(SearchActivity.this, ViningPeasMaturityActivity.class);
                intent.putExtra("categoryId", ((CategoryVo) mSearchList.get(position)).getmCategoryId());
                intent.putExtra("title", parentTitle + " > " + ((CategoryVo) mSearchList.get(position)).getmCategoryName());

            } else if (((CategoryVo) mSearchList.get(position)).getmCategoryParentID() == Constants.VINING_PEAS_CATEGORY_ID && !hasProduct && hasChild) {

                intent = new Intent(SearchActivity.this, PeasVarietyActivity.class);
                intent.putExtra("categoryId", ((CategoryVo) mSearchList.get(position)).getmCategoryId());
                intent.putExtra("title", parentTitle + " > " + ((CategoryVo) mSearchList.get(position)).getmCategoryName());

            } else if (((CategoryVo) mSearchList.get(position)).getmCategoryParentID() == Constants.COMBINING_PEAS_CATEGORY_ID && hasChild) {

                intent = new Intent(SearchActivity.this, PeasVarietyActivity.class);
                intent.putExtra("categoryId", ((CategoryVo) mSearchList.get(position)).getmCategoryId());
                intent.putExtra("title", parentTitle + " > " + ((CategoryVo) mSearchList.get(position)).getmCategoryName());


                /*Bundle bundle = new Bundle();
                bundle.putInt("categoryId",  ((CategoryVo) mSearchList.get(position)).getmCategoryId());
                bundle.putString("title", parentTitle + " > " + ((CategoryVo) mSearchList.get(position)).getmCategoryName());


                Fragment fragment = new PeasVarietyFragment();
                fragment.setArguments(bundle);
                changeFragment(fragment);*/

            } else if (((CategoryVo) mSearchList.get(position)).getmCategoryParentID() == Constants.FIELD_BEANS_CATEGORY_ID && hasChild) {

                intent = new Intent(SearchActivity.this, FieldBeansVarietyActivity.class);
                intent.putExtra("categoryId", ((CategoryVo) mSearchList.get(position)).getmCategoryId());
                intent.putExtra("title", parentTitle + " > " + ((CategoryVo) mSearchList.get(position)).getmCategoryName());
                intent.putExtra(Constants.KEY_ANALYTICS_TITLE, "Field Beans");

            } else if (((CategoryVo) mSearchList.get(position)).getmCategoryParentID() == Constants.PEST_DISEASE_CATEGORY_ID && hasChild) {

               /* intent = new Intent(SearchActivity.this, PestAndDiseaseActivity.class);
                intent.putExtra("categoryId", ((CategoryVo) mSearchList.get(position)).getmCategoryId());
                intent.putExtra("title", parentTitle + " > " + ((CategoryVo) mSearchList.get(position)).getmCategoryName());*/

                Bundle bundle = new Bundle();
                bundle.putInt("categoryId", ((CategoryVo) mSearchList.get(position)).getmCategoryId());
                bundle.putString("title", parentTitle + " > " + ((CategoryVo) mSearchList.get(position)).getmCategoryName());

                Fragment fragment = new PestAndDiseaseFragment();
                fragment.setArguments(bundle);
                replaceFragment(fragment);

            } else if (((CategoryVo) mSearchList.get(position)).getmCategoryParentID() == Constants.GROWTH_STAGE_CATEGORY_ID) {

                intent = new Intent(SearchActivity.this, GrowthStageDetailActivity.class);
                intent.putExtra("title", ((CategoryVo) mSearchList.get(position)).getmCategoryName());
                intent.putExtra("data", ((CategoryVo) mSearchList.get(position)).getmDiscription());

            } else if (((CategoryVo) mSearchList.get(position)).getmCategoryParentID() == Constants.FIELD_BEANS_CATEGORY_ID && hasChild) {
                intent = new Intent(SearchActivity.this, FieldBeansVarietyActivity.class);
                intent.putExtra("categoryId", ((CategoryVo) mSearchList.get(position)).getmCategoryId());
                intent.putExtra("title", parentTitle + " > " + ((CategoryVo) mSearchList.get(position)).getmCategoryName());
                intent.putExtra(Constants.KEY_ANALYTICS_TITLE, "Field Beans");
            } else if (((CategoryVo) mSearchList.get(position)).getmCategoryParentID() == Constants.VINING_PEAS_CATEGORY_ID && hasChild) {
                intent = new Intent(SearchActivity.this, PeasVarietyActivity.class);
                intent.putExtra("categoryId", mCategoryList.get(position).getmCategoryId());
                intent.putExtra("title", parentTitle + " > " + mCategoryList.get(position).getmCategoryName());
            } else {
                if (((CategoryVo) mSearchList.get(position)).getPestOrDiseases().equalsIgnoreCase("pest") || ((CategoryVo) mSearchList.get(position)).getPestOrDiseases().equalsIgnoreCase("disease")) {
                    isCms = false;
                } else {
                    isCms = true;
                }

                if (isCms) {

                    intent = new Intent(SearchActivity.this, CmsProductActivity.class);
                    intent.putExtra("data", ((CategoryVo) mSearchList.get(position)).getmDiscription());
                    intent.putExtra("urls", ((CategoryVo) mSearchList.get(position)).getImageUrls());
                    intent.putExtra("title", mainParentTitle + parentTitle + " > " + ((CategoryVo) mSearchList.get(position)).getmCategoryName());
                    intent.putExtra(Constants.KEY_ANALYTICS_TITLE, "Search");
                    // ggggg

                    /*Bundle bundle = new Bundle();
                    bundle.putString("data", ((CategoryVo) mSearchList.get(position)).getmDiscription());
                    bundle.putString("title", mainParentTitle + parentTitle + " > " + ((CategoryVo) mSearchList.get(position)).getmCategoryName());
                    bundle.putString(Constants.KEY_ANALYTICS_TITLE, "Search");

                    Fragment fragment = new CmsProductFragment();
                    fragment.setArguments(bundle);
                    replaceFragment(fragment);*/

                } else {

                   /* intent = new Intent(SearchActivity.this, PestsAndDiseaseDetailActivity.class);
                    intent.putExtra("data", ((CategoryVo) mSearchList.get(position)).getmDiscription());
                    intent.putExtra("urls", ((CategoryVo) mSearchList.get(position)).getImageUrls());
                    intent.putExtra("title", mainParentTitle + parentTitle + " > " + ((CategoryVo) mSearchList.get(position)).getmCategoryName());
                    intent.putExtra("pestOrDisease", ((CategoryVo) mSearchList.get(position)).getPestOrDiseases());
                    intent.putExtra("cropType", ((CategoryVo) mSearchList.get(position)).getmCropType());
                    fgfhtghyjukj,k,k,k*/

                    Bundle bundle = new Bundle();
                    bundle.putString("data", ((CategoryVo) mSearchList.get(position)).getmDiscription());
                    bundle.putString("urls", ((CategoryVo) mSearchList.get(position)).getImageUrls());
                    bundle.putString("title", mainParentTitle + parentTitle + " > " + ((CategoryVo) mSearchList.get(position)).getmCategoryName());
                    bundle.putString("pestOrDisease", ((CategoryVo) mSearchList.get(position)).getPestOrDiseases());
                    bundle.putString("cropType", ((CategoryVo) mSearchList.get(position)).getmCropType());
                    //bundle.putString(Constants.KEY_ANALYTICS_TITLE, Constants.ANALYTICS_PEST_AND_DISEASE + "_" + categoryName.replace(" ", ""));

                    Fragment fragment = new PetsAndDiseaseDetailFragment();
                    fragment.setArguments(bundle);
                    replaceFragment(fragment);
                }

            }
        } else if ((mSearchList.get(position) instanceof CombiningPeasVo)) {

            ArrayList<CombiningPeasVo> combiningPeasVos = new ArrayList<>();
            combiningPeasVos.add((CombiningPeasVo) mSearchList.get(position));
            int parentId = (categoryDao.getCategoryVo(((CombiningPeasVo) mSearchList.get(position)).getmProductParentID())).getmCategoryParentID();
            String title = (categoryDao.getCategoryVo(((CombiningPeasVo) mSearchList.get(position)).getmProductParentID())).getmCategoryName();

            if (parentId != 0)
                title = (categoryDao.getCategoryVo(parentId)).getmCategoryName() + " > " + title;

            intent = new Intent(SearchActivity.this, PeasProductsActivity.class);
            intent.putExtra("peasList", combiningPeasVos);
            intent.putExtra("title", title);
            intent.putExtra(Constants.KEY_ANALYTICS_TITLE, "");
            intent.putExtra("isSearch", true);

        } else if (mSearchList.get(position) instanceof FieldBeansVo) {
            ArrayList<FieldBeansVo> fieldBeansVos = new ArrayList<>();
            fieldBeansVos.add((FieldBeansVo) mSearchList.get(position));

            int parentId = (categoryDao.getCategoryVo(((FieldBeansVo) mSearchList.get(position)).getmProductParentID())).getmCategoryParentID();
            String title = (categoryDao.getCategoryVo(((FieldBeansVo) mSearchList.get(position)).getmProductParentID())).getmCategoryName();

            if (parentId != 0)
                title = (categoryDao.getCategoryVo(parentId)).getmCategoryName() + " > " + title;

            intent = new Intent(SearchActivity.this, FieldBeansProductActivity.class);
            intent.putExtra("peasList", fieldBeansVos);
            intent.putExtra("title", title);
            intent.putExtra("parentTitle", "");
            intent.putExtra("parentId", parentId);
            intent.putExtra("isSearch", true);

        } else if (mSearchList.get(position) instanceof ViningPeasVo) {
            ArrayList<ViningPeasVo> viningPeasVos = new ArrayList<>();
            viningPeasVos.add((ViningPeasVo) mSearchList.get(position));
            int parentId = (categoryDao.getCategoryVo(((ViningPeasVo) mSearchList.get(position)).getmProductParentID())).getmCategoryParentID();
            String title = (categoryDao.getCategoryVo(((ViningPeasVo) mSearchList.get(position)).getmProductParentID())).getmCategoryName();

            if (parentId != 0)
                title = (categoryDao.getCategoryVo(parentId)).getmCategoryName() + " > " + title;

            intent = new Intent(SearchActivity.this, ViningPeasProductActivity.class);
            intent.putExtra("viningPeasList", viningPeasVos);
            intent.putExtra("title", title);
            intent.putExtra("parentTitle", "");
            intent.putExtra("isSearch", true);
        }

        if (intent != null) {
            startActivity(intent);
            overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
        }
    }

    @Override
    protected void onResume() {

        super.onResume();

        FirebaseAnalytics mFirebaseAnalytics = FirebaseAnalytics.getInstance(this);
        mFirebaseAnalytics.setCurrentScreen(this, Constants.ANALYTICS_SEARCH, null);

    }

    private void replaceFragment(Fragment fragment) {
        if (fragment != null) {

            FragmentManager fragmentManager = getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
            fragmentTransaction.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left, R.anim.enter_from_left, R.anim.exit_to_right);
            fragmentTransaction.replace(R.id.container_body, fragment);
            fragmentTransaction.addToBackStack("" + fragmentManager.getBackStackEntryCount());
            // getActivity().overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
            fragmentTransaction.commit();

        }
    }
}
