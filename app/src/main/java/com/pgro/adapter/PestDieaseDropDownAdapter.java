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
import com.pgro.requestVo.RowItem;

import java.util.List;

public class PestDieaseDropDownAdapter extends ArrayAdapter<RowItem> {

    LayoutInflater flater;
    private List<String> dataList;

    public PestDieaseDropDownAdapter(Activity context, int resouceId, int textviewId, List<RowItem> list) {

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

        //String rowItem = getItem(position);
        RowItem rowItem = getItem(position);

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
        holder.txtTitle.setText(rowItem.getTitle());

        return rowview;
    }

    private class viewHolder {
        TextView txtTitle;
    }
}
