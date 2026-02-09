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
import com.bumptech.glide.request.RequestOptions;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.assist.ImageScaleType;
import com.pgro.app.R;
import com.pgro.requestVo.CreateReportRequestVo;

import java.util.List;

public class ReportListAdapter extends BaseAdapter {

    private Context mContext;
    private LayoutInflater layoutInflater;
    private List<CreateReportRequestVo> reportList = null;
    private DisplayImageOptions options;

    private Typeface face = null;
    private Typeface faceRegular = null;
    private Typeface faceBold = null;
    private final RequestOptions glideOptions;

    public ReportListAdapter(Context mContext, List<CreateReportRequestVo> reportList) {
        this.mContext = mContext;
        this.reportList = reportList;
        layoutInflater = (LayoutInflater) mContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);

        options = new DisplayImageOptions.Builder()
                .showImageForEmptyUri(R.drawable.iv_default_img)
                .showImageOnFail(R.drawable.iv_default_img)
                .cacheInMemory(true)
                .cacheOnDisk(true)
                .imageScaleType(ImageScaleType.EXACTLY_STRETCHED)
                .considerExifParams(true)
                .build();

        face = Typeface.createFromAsset(mContext.getAssets(), "font/Montserrat-Light.ttf");
        faceRegular = Typeface.createFromAsset(mContext.getAssets(), "font/Montserrat-Regular.ttf");
        faceBold = Typeface.createFromAsset(mContext.getAssets(), "font/Montserrat-Bold.ttf");

        // Increase network timeout for report images to reduce SocketTimeoutException failures
        glideOptions = new RequestOptions()
                .timeout(30000) // 30 seconds
                .placeholder(R.drawable.iv_default_img)
                .error(R.drawable.iv_default_img);
    }

    @Override
    public int getCount() {
        return reportList.size();
    }

    @Override
    public CreateReportRequestVo getItem(int position) {
        return reportList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return reportList.indexOf(getItem(position));
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        ViewHolder viewHolder;

        /*viewHolder.tvFarmName.setTypeface(faceBold);
        viewHolder.mTxtCategoryId.setTypeface(faceRegular);*/

        if (convertView == null) {
            convertView = layoutInflater.inflate(R.layout.report_list_item_layout, parent, false);
            viewHolder = new ViewHolder(convertView);
            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }


        viewHolder.tvFarmName.setTypeface(face);
        viewHolder.tvReportTitle.setTypeface(faceBold);
        viewHolder.tvReportTitle.setText(getItem(position).getPest_disease().toUpperCase());
        viewHolder.tvFarmName.setText(getItem(position).getFarmName());
        viewHolder.tvReportDate.setText(getItem(position).getDatetime());
        // Load report image with Glide and an extended timeout to avoid intermittent timeouts
        String imageUrl = getItem(position).getImageUrl();
        Glide.with(mContext)
                .load(imageUrl)
                .apply(glideOptions)
                .into(viewHolder.ivReportPicture);


        if (position % 2 == 0) {
           // viewHolder.llContainer.setBackgroundColor(mContext.getResources().getColor(R.color.offwhite));
        } else {
            //viewHolder.llContainer.setBackgroundColor(mContext.getResources().getColor(R.color.white_bg));
        }

       /* if (position == 0) {

            viewHolder.llContainer.setBackground(mContext.getResources().getDrawable(R.drawable.round_top_right_corner));

        } else if (position == getCount() - 1) {

            viewHolder.llContainer.setBackground(mContext.getResources().getDrawable(R.drawable.round_bottom_right_corner));
        }

        if(getCount() == 1)
        {
            viewHolder.llContainer.setBackground(mContext.getResources().getDrawable(R.drawable.round_square_right_top_bottom_corner));
        }*/

        return convertView;
    }


    private class ViewHolder {

        ImageView ivReportPicture;
        TextView tvReportTitle, tvFarmName, tvReportDate;
        LinearLayout llContainer;

        public ViewHolder(View view) {

            llContainer = (LinearLayout) view.findViewById(R.id.rlil_llContainer);
            tvReportTitle = (TextView) view.findViewById(R.id.rlil_tvReportTitle);
            tvFarmName = (TextView) view.findViewById(R.id.rlil_tvFarmName);
            tvReportDate = (TextView) view.findViewById(R.id.rlil_tvReportDate);
            ivReportPicture = (ImageView) view.findViewById(R.id.rlil_ivReportImage);

        }
    }
}
