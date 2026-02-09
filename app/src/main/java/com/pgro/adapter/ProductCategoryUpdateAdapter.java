package com.pgro.adapter;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.pgro.app.R;
import com.pgro.dataBean.CategoryVo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class ProductCategoryUpdateAdapter extends BaseAdapter {

    private Context mContext;
    private LayoutInflater layoutInflater;
    private List<CategoryVo> CategoryList = null;
    private int[] colorList;
    private ArrayList<int[]> colorArray;
    private ArrayList<Integer> colorArrayList;

    private Typeface face = null;
    private Typeface faceRegular = null;
    private Typeface faceBold = null;

    public ProductCategoryUpdateAdapter(Context mContext, List<CategoryVo> CategoryList) {
        this.mContext = mContext;
        this.CategoryList = CategoryList;
        layoutInflater = (LayoutInflater) mContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);

        this.colorArrayList = new ArrayList<>();
        colorList = mContext.getResources().getIntArray(R.array.green_pallets);

        colorArray = new ArrayList<>(Arrays.asList(colorList));

        /*int colorLength = (CategoryList.size() / 14) + 1; // +1 is to avoid 0 value for ex. 6/14 = 0;

        for (int i = 0; i < colorLength; i++) {
            for (int j = 0; j < 14; j++) {
                colorArrayList.add(colorArray.get(0)[j]);
            }
        }*/

    }

    @Override
    public int getCount() {
        return CategoryList.size();
    }

    @Override
    public CategoryVo getItem(int position) {
        return CategoryList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return CategoryList.indexOf(getItem(position));
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder viewHolder;
        if (convertView == null) {
            convertView = layoutInflater.inflate(R.layout.raw_item, parent, false);
            viewHolder = new ViewHolder(convertView);
            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }

        face = Typeface.createFromAsset(mContext.getAssets(), "font/Montserrat-Light.ttf");
        faceRegular = Typeface.createFromAsset(mContext.getAssets(), "font/Montserrat-Regular.ttf");
        faceBold = Typeface.createFromAsset(mContext.getAssets(), "font/Montserrat-Bold.ttf");

        viewHolder.mTxtCategoryName.setTypeface(faceBold);
        viewHolder.mTxtCategoryId.setTypeface(faceRegular);

        viewHolder.mTxtCategoryName.setText(getItem(position).getmCategoryName().toUpperCase());
        viewHolder.mTxtCategoryId.setText("" + getItem(position).getmCategoryId());
        //viewHolder.mIvCategoryLogo.se
        /*Glide.with(mContext)
                .load(getItem(position).getImageUrls())
                .into(viewHolder.mIvCategoryLogo);*/

        Glide.with(mContext)
                .load(getItem(position).getImageUrls())
                .error(R.drawable.iv_default_img)
                .into(viewHolder.mIvCategoryLogo);


        return convertView;

    }

    private class ViewHolder {
        TextView mTxtCategoryName;
        TextView mTxtCategoryId;
        ImageView mIvCategoryLogo;

        public ViewHolder(View view) {
            mTxtCategoryName = (TextView) view.findViewById(R.id.txtCategoryName);
            mTxtCategoryId = (TextView) view.findViewById(R.id.txtCategoryId);
            mIvCategoryLogo = (ImageView) view.findViewById(R.id.ivCategoryLogo);
        }
    }
}
