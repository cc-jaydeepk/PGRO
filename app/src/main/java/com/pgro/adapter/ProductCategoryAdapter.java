package com.pgro.adapter;

import android.content.Context;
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


public class ProductCategoryAdapter extends BaseAdapter {

    private Context mContext;
    private LayoutInflater layoutInflater;
    private List<CategoryVo> CategoryList = null;
    private int[] colorList;
    private ArrayList<int[]> colorArray;
    private ArrayList<Integer> colorArrayList;

    public ProductCategoryAdapter(Context mContext, List<CategoryVo> CategoryList) {
        this.mContext = mContext;
        this.CategoryList = CategoryList;
        layoutInflater = (LayoutInflater) mContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);

        this.colorArrayList = new ArrayList<>();
        colorList = mContext.getResources().getIntArray(R.array.green_pallets);

        colorArray = new ArrayList<>(Arrays.asList(colorList));

        int colorLength = (CategoryList.size() / 14) + 1; // +1 is to avoid 0 value for ex. 6/14 = 0;

        for (int i = 0; i < colorLength; i++) {
            for (int j = 0; j < 14; j++) {
                colorArrayList.add(colorArray.get(0)[j]);
            }
        }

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
            convertView = layoutInflater.inflate(R.layout.product_category_item_layout, parent, false);
            //convertView = layoutInflater.inflate(R.layout.product_category_item_layout_new, parent, false);
            viewHolder = new ViewHolder(convertView);
            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }

        if (position % 2 == 0) {
            //comment write by denisha
            // * bg for even no.
            viewHolder.llContainer.setBackgroundColor(mContext.getResources().getColor(R.color.offwhite));
        } else {
            // * bg for odd no.
            viewHolder.llContainer.setBackgroundColor(mContext.getResources().getColor(R.color.white_bg));
        }

        if (position == 0) {
            viewHolder.greenView.setBackground(mContext.getResources().getDrawable(R.drawable.round_top_left_corner));
            viewHolder.llContainer.setBackground(mContext.getResources().getDrawable(R.drawable.round_top_right_corner));
        } else if (position == getCount() - 1) {

            viewHolder.greenView.setBackground(mContext.getResources().getDrawable(R.drawable.round_bottom_left_corner));

            if (position % 2 == 0) {
                viewHolder.llContainer.setBackground(mContext.getResources().getDrawable(R.drawable.round_bottom_right_corner));
                GradientDrawable bgShape = (GradientDrawable) mContext.getResources().getDrawable(R.drawable.round_bottom_right_corner);
                bgShape.setColor(mContext.getResources().getColor(R.color.offwhite));
            } else {
                viewHolder.llContainer.setBackground(mContext.getResources().getDrawable(R.drawable.round_bottom_right_corner));
                GradientDrawable bgShape = (GradientDrawable) mContext.getResources().getDrawable(R.drawable.round_bottom_right_corner);
                bgShape.setColor(mContext.getResources().getColor(R.color.white_bg));
            }


            GradientDrawable bgShape = (GradientDrawable) mContext.getResources().getDrawable(R.drawable.round_bottom_left_corner);
            bgShape.setColor(colorArrayList.get(position));

        } else {
            viewHolder.greenView.setBackgroundColor(colorArrayList.get(position));
        }

        if (getCount() == 1) {
            viewHolder.greenView.setBackground(mContext.getResources().getDrawable(R.drawable.round_square_left_top_bottom_corner));
            viewHolder.llContainer.setBackground(mContext.getResources().getDrawable(R.drawable.round_square_right_top_bottom_corner));
            GradientDrawable bgShape = (GradientDrawable) mContext.getResources().getDrawable(R.drawable.round_square_left_top_bottom_corner);
            bgShape.setColor(colorArrayList.get(0));
        }

        viewHolder.tvCategoryTitle.setText(getItem(position).getmCategoryName().toUpperCase());
        Glide.with(mContext)
                .load(getItem(position).getImageUrls())
                .error(R.drawable.iv_default_img)
                .into(viewHolder.mCategoryLogo);

        return convertView;

    }

    private class ViewHolder {
        View greenView;
        TextView tvCategoryTitle;
        LinearLayout llContainer;
        ImageView mCategoryLogo;

        public ViewHolder(View view) {
            llContainer = (LinearLayout) view.findViewById(R.id.pcil_llContainer);
            tvCategoryTitle = (TextView) view.findViewById(R.id.pcil_tvCategoryTitle);
            greenView = view.findViewById(R.id.clf_greenView);
            mCategoryLogo = view.findViewById(R.id.ivCategoryLogo);

        }
    }
}
