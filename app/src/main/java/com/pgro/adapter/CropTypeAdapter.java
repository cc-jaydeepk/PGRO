package com.pgro.adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;


import com.pgro.app.R;
import com.pgro.dataBean.CategoryVo;

import java.util.List;

public class CropTypeAdapter extends ArrayAdapter<CategoryVo> {

    LayoutInflater flater;

    public CropTypeAdapter(Activity context, int resouceId, int textviewId, List<CategoryVo> list) {

        super(context, resouceId, textviewId, list);
//        flater = context.getLayoutInflater();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        return rowview(convertView, position);
    }

    @Override
    public View getDropDownView(int position, View convertView, ViewGroup parent) {
        return rowview(convertView, position);
    }

    @SuppressLint("ResourceAsColor")
    private View rowview(View convertView, int position) {

        CategoryVo rowItem = getItem(position);


        viewHolder holder;
        View rowview = convertView;
        if (rowview == null) {

            holder = new viewHolder();
            flater = (LayoutInflater) getContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            rowview = flater.inflate(R.layout.custom_row_spinner, null, false);

            holder.txtTitle = (TextView) rowview.findViewById(R.id.txt);
            // holder.imageView = (ImageView) rowview.findViewById(R.id.icon);


            if (position == 0) {
                // Set the hint text color gray
                holder.txtTitle.setTextColor(Color.GRAY);
            }

            rowview.setTag(holder);
        } else {
            holder = (viewHolder) rowview.getTag();
        }
        // holder.imageView.setImageResource(rowItem.getmCategoryName());
        // holder.txtTitle.setText(rowItem.setmCropType("Crop Type"));
        holder.txtTitle.setText(rowItem.getmCategoryName());

        return rowview;
    }

    private class viewHolder {
        TextView txtTitle;
        ImageView imageView;
    }
}
