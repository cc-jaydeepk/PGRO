package com.pgro.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.pgro.R;
import com.pgro.adapter.ProductCategoryAdapter;
import com.pgro.app.Constants;
import com.pgro.dao.CategoryDao;
import com.pgro.dataBean.CategoryVo;
import com.pgro.view.CmsProductActivity;
import com.pgro.view.FieldBeansVarietyActivity;
import com.pgro.view.PeasVarietyActivity;
import com.pgro.view.PestAndDiseaseActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import static android.content.Context.LAYOUT_INFLATER_SERVICE;

public class FieldBeansFragment extends Fragment {


    private View rootView;
    private TextView mTvTitle;
    private ProductCategoryAdapter mCategoryListAdapter;
    private ListView mLvCategories;
    private ArrayList<CategoryVo> mCategoryList;
    private CategoryDao categoryDao;


    public FieldBeansFragment() {
        // Required empty public constructor

    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        categoryDao = new CategoryDao(getActivity());

        FirebaseAnalytics mFirebaseAnalytics = FirebaseAnalytics.getInstance(getActivity());
        mFirebaseAnalytics.setCurrentScreen(getActivity(), Constants.ANALYTICS_FIELD_BEANS, null);
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        rootView = inflater.inflate(R.layout.fragment_field_beans, container, false);

        initView(rootView);

        return rootView;


    }


    private void initView(View rootView) {

        mLvCategories = (ListView) rootView.findViewById(R.id.fbf_lvCategories);

        setData();

        mCategoryListAdapter = new ProductCategoryAdapter(getActivity(), mCategoryList);
        mLvCategories.setAdapter(mCategoryListAdapter);

        View footerView = ((LayoutInflater) getActivity().getSystemService(LAYOUT_INFLATER_SERVICE)).inflate(R.layout.category_list_footer_layout, null, false);
        mLvCategories.addFooterView(footerView);

        TextView tvPests = (TextView) footerView.findViewById(R.id.clf_tcFirstItem);
        tvPests.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                navigatePestsDisease();
            }
        });

        LinearLayout tvComments = (LinearLayout) footerView.findViewById(R.id.clf_tcSecondItem);
        tvComments.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                navigate2017Comments();
            }
        });


        mLvCategories.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                if(position < mCategoryList.size())
                openScreen(position);
            }
        });


    }


    private void setData() {

        mCategoryList = new ArrayList<>();

        mCategoryList = categoryDao.getChildCategories(Constants.FIELD_BEANS_CATEGORY_ID);

        if (mCategoryList != null && mCategoryList.size() > 0) {
            Collections.sort(mCategoryList, new Comparator<CategoryVo>() {
                @Override
                public int compare(CategoryVo c1, CategoryVo c2) {
                    return c1.getmSortOrder() - c2.getmSortOrder(); // Ascending
                }

            });
        }
    }


    private void openScreen(int position) {

        Intent intent = null;
        boolean hasChild = mCategoryList.get(position).ismHasChild() == 1;

        if (hasChild) {
            intent = new Intent(getActivity(), FieldBeansVarietyActivity.class);
            intent.putExtra("categoryId", mCategoryList.get(position).getmCategoryId());
            intent.putExtra("title", mCategoryList.get(position).getmCategoryName());
            intent.putExtra(Constants.KEY_ANALYTICS_TITLE, "Field Beans");
        } else {

            intent = new Intent(getActivity(), CmsProductActivity.class);
            intent.putExtra("data", mCategoryList.get(position).getmDiscription());
            intent.putExtra("title", mCategoryList.get(position).getmCategoryName());
            intent.putExtra(Constants.KEY_ANALYTICS_TITLE, "Field Beans");
        }

        getActivity().startActivity(intent);
        getActivity().overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
    }


    private void navigatePestsDisease() {

        Intent intent = new Intent(getActivity(), PestAndDiseaseActivity.class);
        intent.putExtra("categoryId", 98);
        intent.putExtra("title", "Field Beans");
        getActivity().startActivity(intent);
        getActivity().overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
    }


    private void navigate2017Comments() {

        CategoryVo categoryVo = categoryDao.getCategoryVo(Constants.COMMENTS_CATEGORY_ID);
        String data = "";

        if (categoryVo != null) {
            data = categoryVo.getmDiscription();
        }

        Intent intent = new Intent(getActivity(), CmsProductActivity.class);
        intent.putExtra("title", getActivity().getResources().getString(R.string.comments_list));
        intent.putExtra("data", data);
        intent.putExtra(Constants.KEY_ANALYTICS_TITLE, "Field Beans");
        getActivity().startActivity(intent);
        getActivity().overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
    }
}
