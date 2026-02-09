package com.pgro.adapter;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.pgro.app.R;
import com.pgro.dataBean.CategoryVo;
import com.pgro.dataBean.CombiningPeasVo;
import com.pgro.dataBean.FieldBeansVo;
import com.pgro.dataBean.ViningPeasVo;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SearchListAdapter extends BaseAdapter {

    private Context mContext;
    private LayoutInflater layoutInflater;
    private List<Object> reportList = null;

    public SearchListAdapter(Context mContext, List<Object> reportList) {
        this.mContext = mContext;
        this.reportList = reportList;
        layoutInflater = (LayoutInflater) mContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    }

    @Override
    public int getCount() {
        return reportList.size();
    }

    @Override
    public Object getItem(int position) {
        return reportList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return reportList.indexOf(getItem(position));
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        ViewHolder viewHolder;

        if (convertView == null) {
            convertView = layoutInflater.inflate(R.layout.search_list_item_layout, parent, false);
            viewHolder = new ViewHolder(convertView);
            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }

        if (getItem(position) instanceof CategoryVo) {
            viewHolder.tvReportTitle.setText(((CategoryVo) getItem(position)).getmCategoryName().toUpperCase());
            Glide.with(mContext)
                    .load(((CategoryVo) getItem(position)).getImageUrls())
                    .error(R.drawable.iv_default_img)
                    .into(viewHolder.ivCategoryImage);
        } else if (getItem(position) instanceof CombiningPeasVo) {
            viewHolder.tvReportTitle.setText(((CombiningPeasVo) getItem(position)).getmProductName().toUpperCase());
           /* Glide.with(mContext)
                    .load(((CombiningPeasVo) getItem(position)).get())
                    .error(R.drawable.iv_default_img)
                    .into(viewHolder.ivCategoryImage);*/
        } else if (getItem(position) instanceof FieldBeansVo) {
            viewHolder.tvReportTitle.setText(((FieldBeansVo) getItem(position)).getmProductName().toUpperCase());
          /*  Glide.with(mContext)
                    .load(((FieldBeansVo) getItem(position)).getmProductName())
                    .error(R.drawable.iv_default_img)
                    .into(viewHolder.ivCategoryImage);*/
        } else if (getItem(position) instanceof ViningPeasVo) {
            viewHolder.tvReportTitle.setText(((ViningPeasVo) getItem(position)).getmProductName().toUpperCase());
            /*Glide.with(mContext)
                    .load(((ViningPeasVo) getItem(position)).get())
                    .error(R.drawable.iv_default_img)
                    .into(viewHolder.ivCategoryImage);*/
        }

        if (position % 2 == 0) {
            viewHolder.llContainer.setBackgroundColor(mContext.getResources().getColor(R.color.offwhite));
        } else {
            viewHolder.llContainer.setBackgroundColor(mContext.getResources().getColor(R.color.white_bg));
        }

        return convertView;
    }


    private class ViewHolder {

        TextView tvReportTitle;
        RelativeLayout llContainer;
        ImageView ivCategoryImage;

        public ViewHolder(View view) {

            llContainer = (RelativeLayout) view.findViewById(R.id.slil_rlContainer);
            tvReportTitle = (TextView) view.findViewById(R.id.slil_tvCategoryTitle);
            ivCategoryImage = (ImageView) view.findViewById(R.id.ivCategoryLogo);

        }
    }

}
