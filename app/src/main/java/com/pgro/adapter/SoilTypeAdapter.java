package com.pgro.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.pgro.R;
import com.pgro.dataBean.CategoryVo;
import com.pgro.dataBean.SoilTypeVo;

import java.util.List;

public class SoilTypeAdapter extends ArrayAdapter<SoilTypeVo> {

    LayoutInflater flater;

    public SoilTypeAdapter(Activity context, int resouceId, int textviewId, List<SoilTypeVo> list){

        super(context,resouceId,textviewId, list);
//        flater = context.getLayoutInflater();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        return rowview(convertView,position);
    }

    @Override
    public View getDropDownView(int position, View convertView, ViewGroup parent) {
        return rowview(convertView,position);
    }

    private View rowview(View convertView , int position){

        SoilTypeVo rowItem = getItem(position);

        viewHolder holder ;
        View rowview = convertView;
        if (rowview==null) {

            holder = new viewHolder();
            flater = (LayoutInflater) getContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            rowview = flater.inflate(R.layout.custom_row_spinner, null, false);

            holder.txtTitle = (TextView) rowview.findViewById(R.id.txt);
           // holder.imageView = (ImageView) rowview.findViewById(R.id.icon);
            rowview.setTag(holder);
        }else{
            holder = (viewHolder) rowview.getTag();
        }
       // holder.imageView.setImageResource(rowItem.getmCategoryName());
        holder.txtTitle.setText(rowItem.getmCategoryName());

        return rowview;
    }

    private class viewHolder{
        TextView txtTitle;
        ImageView imageView;
    }
}
