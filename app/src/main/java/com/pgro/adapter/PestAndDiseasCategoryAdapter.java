package com.pgro.adapter;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.pgro.R;
import com.pgro.customview.CustomTextView;
import com.pgro.dataBean.CategoryVo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class PestAndDiseasCategoryAdapter extends BaseAdapter {

    private Context mContext;
    private LayoutInflater layoutInflater;
    private List<CategoryVo> categoryList = null;
    private int[] colorList;
    private ArrayList<int[]> colorArray;
    private ArrayList<Integer> colorArrayList;
    private Typeface faceLight, faceBold;

    private Typeface face = null;
    private Typeface faceRegular = null;
    // private Typeface faceBold = null;

    public PestAndDiseasCategoryAdapter(Context mContext, List<CategoryVo> CategoryList) {
        this.mContext = mContext;
        this.categoryList = CategoryList;
        layoutInflater = (LayoutInflater) mContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);

        this.colorArrayList = new ArrayList<>();
        colorList = mContext.getResources().getIntArray(R.array.green_pallets);

        colorArray = new ArrayList<>(Arrays.asList(colorList));

        int colorLength = (CategoryList.size() / 14) + 1; // +1 is to avoid 0 value for ex. 6/14 = 0;

        for (int i = 0; i < colorLength; i++) {
            for (int j = 0; j < 14; j++) {
                colorArrayList.add(colorList[j]);
            }
        }

    }

    @Override
    public int getCount() {
        return categoryList.size();
    }

    @Override
    public CategoryVo getItem(int position) {
        return categoryList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return categoryList.indexOf(getItem(position));
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        PestAndDiseasCategoryAdapter.ViewHolder viewHolder;

        face = Typeface.createFromAsset(mContext.getAssets(), "font/Montserrat-Light.ttf");
        faceRegular = Typeface.createFromAsset(mContext.getAssets(), "font/Montserrat-Regular.ttf");
        faceBold = Typeface.createFromAsset(mContext.getAssets(), "font/Montserrat-Bold.ttf");

        if (convertView == null) {
            convertView = layoutInflater.inflate(R.layout.raw_pest_dieases_list, parent, false);
            viewHolder = new PestAndDiseasCategoryAdapter.ViewHolder(convertView);
            convertView.setTag(viewHolder);
        } else {
            viewHolder = (PestAndDiseasCategoryAdapter.ViewHolder) convertView.getTag();
        }

        if (categoryList.get(position).ismIsHeader()) {
            Log.d("PestAdapter", " isHeader = " + categoryList.get(position).getmCategoryName() + " position = " + position);
            //viewHolder.greenView.setVisibility(View.GONE);
            viewHolder.ivArrow.setVisibility(View.GONE);
            viewHolder.tvCategoryTitle.setTypeface(face);
            viewHolder.tvCategoryTitle.setTextColor(mContext.getResources().getColor(R.color.blue_light));
            viewHolder.tvCategoryTitle.setText(getItem(position).getmCategoryName());
            viewHolder.tvCategoryTitle.setPadding(0, 0, 0, 0);

            /*viewHolder.ivArrow.setVisibility(View.GONE);
            viewHolder.tvHeaderTitle.setTypeface(face);
            viewHolder.tvHeaderTitle.setTextColor(mContext.getResources().getColor(R.color.blue_light));
            viewHolder.tvHeaderTitle.setText(getItem(position).getmCategoryName());
            viewHolder.tvHeaderTitle.setPadding(0, 0, 0, 0);*/

            viewHolder.llContainer.setBackgroundColor(mContext.getResources().getColor(R.color.transparent));
            viewHolder.mIvPeaseImage.setVisibility(View.GONE);
            viewHolder.tvHeaderTitle.setVisibility(View.GONE);

        } else {

            Log.d("PestAdapter", " else part");
            //viewHolder.greenView.setVisibility(View.VISIBLE);
            // viewHolder.ivArrow.setVisibility(View.VISIBLE);
            viewHolder.ivArrow.setVisibility(View.GONE);
            //viewHolder.mIvPeaseImage.
            String imageurl = "";
            if (!TextUtils.isEmpty(getItem(position).getImageUrls())) {
                if (getItem(position).getImageUrls().contains(",")) {
                    imageurl = getItem(position).getImageUrls().split(",")[0];
                } else {
                    imageurl = getItem(position).getImageUrls();
                }
            }

            // ImageView imageView = (ImageView) findViewById(R.id.imageView);
            viewHolder.mIvPeaseImage.setVisibility(View.VISIBLE);
            viewHolder.tvHeaderTitle.setVisibility(View.GONE);


            Glide.with(mContext)
                    .load(imageurl)
                    .error(R.drawable.svg_notes)
                    .into(viewHolder.mIvPeaseImage);


            if (categoryList.get(position).ismIsLastChild() && categoryList.get(position).ismIsLastChild()) {
                Log.d("PestAdapter", " isLastChild = " + getItem(position).getmCategoryName() + " position = " + position);
                // viewHolder.greenView.setBackground(mContext.getResources().getDrawable(R.drawable.round_square_left_top_bottom_corner));
                viewHolder.llContainer.setBackground(mContext.getResources().getDrawable(R.drawable.round_square_right_top_bottom_corner));
                GradientDrawable bgShape = (GradientDrawable) mContext.getResources().getDrawable(R.drawable.round_square_left_top_bottom_corner);
                bgShape.setColor(colorArrayList.get(position));

            } else if (categoryList.get(position).ismIsFirstChild()) {
                Log.d("PestAdapter", " isFirstChild = " + getItem(position).getmCategoryName() + " position = " + position);
                //viewHolder.greenView.setBackground(mContext.getResources().getDrawable(R.drawable.round_square_left_top_corner));
                viewHolder.llContainer.setBackground(mContext.getResources().getDrawable(R.drawable.round_square_right_top_corner));
                GradientDrawable bgShape = (GradientDrawable) mContext.getResources().getDrawable(R.drawable.round_square_left_top_bottom_corner);
                bgShape.setColor(colorArrayList.get(position));


            } else if (categoryList.get(position).ismIsLastChild()) {
                Log.d("PestAdapter", " isLastChild = " + getItem(position).getmCategoryName() + " position = " + position);
                //viewHolder.greenView.setBackground(mContext.getResources().getDrawable(R.drawable.round_bottom_left_corner));
                viewHolder.llContainer.setBackground(mContext.getResources().getDrawable(R.drawable.round_bottom_right_corner));
                GradientDrawable bgShape = (GradientDrawable) mContext.getResources().getDrawable(R.drawable.round_bottom_left_corner);
                bgShape.setColor(colorArrayList.get(position));

            } else {

                Log.d("PestAdapter", " isMidChild = " + getItem(position).getmCategoryName() + " position = " + position);

                if (position % 2 == 0) {
                    viewHolder.llContainer.setBackgroundColor(mContext.getResources().getColor(R.color.offwhite));
                } else {
                    viewHolder.llContainer.setBackgroundColor(mContext.getResources().getColor(R.color.white_bg));
                }
                // viewHolder.greenView.setBackgroundColor(colorArrayList.get(position));
            }

            viewHolder.tvCategoryTitle.setTextColor(mContext.getResources().getColor(R.color.blue_light));
            viewHolder.tvCategoryTitle.setTypeface(faceBold);
            viewHolder.tvCategoryTitle.setPadding((int) mContext.getResources().getDimension(R.dimen.category_list_item_padding_left), 0, 0, 0);
            viewHolder.tvCategoryTitle.setGravity(Gravity.LEFT);
            viewHolder.tvCategoryTitle.setText(getItem(position).getmCategoryName().toUpperCase());
            viewHolder.tvHeaderTitle.setVisibility(View.GONE);

        }

        return convertView;

    }

    private class ViewHolder {
        //View greenView;
        CustomTextView tvCategoryTitle;
        LinearLayout llContainer;
        ImageView ivArrow;
        ImageView mIvPeaseImage;
        TextView tvHeaderTitle;

        public ViewHolder(View view) {
            llContainer = (LinearLayout) view.findViewById(R.id.pcil_llContainer);
            tvCategoryTitle = (CustomTextView) view.findViewById(R.id.pcil_tvCategoryTitle);
            tvHeaderTitle = (TextView) view.findViewById(R.id.txtHeader);
            //  greenView = view.findViewById(R.id.clf_greenView);
            ivArrow = (ImageView) view.findViewById(R.id.pcil_ivArrow);
            mIvPeaseImage = (ImageView) view.findViewById(R.id.ivPeaseImage);
        }
    }
}
