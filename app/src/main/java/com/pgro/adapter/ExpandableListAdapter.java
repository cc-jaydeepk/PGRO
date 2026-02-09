package com.pgro.adapter;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.pgro.app.R;
import com.pgro.customview.AnimatedExpandableListView;
import com.pgro.dataBean.ProductDetailVo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class ExpandableListAdapter extends AnimatedExpandableListView.AnimatedExpandableListAdapter {

    private Context mContext;
    private List<String> mListDataHeader; // header titles
    // child data in format of header title, child title
    private HashMap<String, List<ProductDetailVo>> mListDataChild;
    private ImageView ivArrow;
    private View greenView;
    private LinearLayout llContainer;
    private int[] colorList;
    private ArrayList<int[]> colorArray;
    private ArrayList<Integer> colorArrayList;
    private boolean isVining = false;
    private Typeface faceBold, faceRegular;

    public ExpandableListAdapter(Context context, List<String> listDataHeader,
                                 HashMap<String, List<ProductDetailVo>> listChildData, boolean isVining) {
        this.mContext = context;
        this.mListDataHeader = listDataHeader;
        this.mListDataChild = listChildData;
        this.isVining = isVining;
        this.colorArrayList = new ArrayList<>();
        colorList = mContext.getResources().getIntArray(R.array.green_pallets);

        colorArray = new ArrayList<>(Arrays.asList(colorList));

        int colorLength = (listDataHeader.size() / 14) + 1; // +1 is to avoid 0 value for ex. 6/14 = 0;

        for (int i = 0; i < colorLength; i++) {
            for (int j = 0; j < 14; j++) {
                colorArrayList.add(colorArray.get(0)[j]);
            }
        }

        faceBold = Typeface.createFromAsset(mContext.getAssets(), "font/Montserrat-Bold.ttf");
        faceRegular = Typeface.createFromAsset(mContext.getAssets(), "font/Montserrat-Regular.ttf");
    }

    @Override
    public Object getChild(int groupPosition, int childPosititon) {
        return this.mListDataChild.get(this.mListDataHeader.get(groupPosition))
                .get(childPosititon);
    }

    @Override
    public long getChildId(int groupPosition, int childPosition) {
        return childPosition;
    }

    @Override
    public View getRealChildView(int groupPosition, int childPosition, boolean isLastChild, View convertView, ViewGroup parent) {
        final ProductDetailVo childText = (ProductDetailVo) getChild(groupPosition, childPosition);
        ViewHolder viewHolder;

        if (convertView == null) {
            LayoutInflater infalInflater = (LayoutInflater) this.mContext
                    .getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = infalInflater.inflate(R.layout.expandable_child_item_layout, null);
            viewHolder = new ViewHolder(convertView);
            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }


        viewHolder.txtListChild.setText(childText.getmTitle());

        if (!isVining)
            viewHolder.tvDataValue.setText(childText.getmValue());
        else
            viewHolder.tvDataValue.setText(childText.getmHolValue());

        if (isVining && childPosition == 1) {
            viewHolder.txtListChild.setTypeface(faceBold);
            viewHolder.tvDataValue.setTypeface(faceBold);
        } else {
            viewHolder.txtListChild.setTypeface(faceRegular);
            viewHolder.tvDataValue.setTypeface(faceRegular);
        }

        if (childText.isHeader()) {
            viewHolder.txtListChild.setTypeface(faceBold);
        } else {
            viewHolder.txtListChild.setTypeface(faceRegular);
        }

        return convertView;
    }

    @Override
    public int getRealChildrenCount(int groupPosition) {
        return this.mListDataChild.get(this.mListDataHeader.get(groupPosition))
                .size();
    }

    @Override
    public Object getGroup(int groupPosition) {
        return this.mListDataHeader.get(groupPosition);
    }

    @Override
    public int getGroupCount() {
        return this.mListDataHeader.size();
    }

    @Override
    public long getGroupId(int groupPosition) {
        return groupPosition;
    }

    @Override
    public View getGroupView(int groupPosition, boolean isExpanded,
                             View convertView, ViewGroup parent) {
        String headerTitle = (String) getGroup(groupPosition);
        if (convertView == null) {
            LayoutInflater infalInflater = (LayoutInflater) this.mContext
                    .getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = infalInflater.inflate(R.layout.expandable_group_item_layout, null);
        }

        TextView lblListHeader = (TextView) convertView
                .findViewById(R.id.egil_tvCategoryTitle);
        lblListHeader.setText(headerTitle.toUpperCase());

        llContainer = (LinearLayout) convertView.findViewById(R.id.egil_llContainer);
        greenView = convertView.findViewById(R.id.egil_greenView);

        ivArrow = (ImageView) convertView
                .findViewById(R.id.egil_ivArrow);

        if (isExpanded) {
            ivArrow.setImageResource(R.drawable.ic_up_arrow);
        } else {
            ivArrow.setImageResource(R.drawable.ic_down_arrow);
        }

        if (groupPosition % 2 == 0) {
            llContainer.setBackgroundColor(mContext.getResources().getColor(R.color.offwhite));
        } else {
            llContainer.setBackgroundColor(mContext.getResources().getColor(R.color.white_bg));
        }

        if (groupPosition == 0) {
            greenView.setBackground(mContext.getResources().getDrawable(R.drawable.round_top_left_corner));
            llContainer.setBackground(mContext.getResources().getDrawable(R.drawable.round_top_right_corner));
        } else if (!isExpanded && groupPosition == getGroupCount() - 1) {

            greenView.setBackground(mContext.getResources().getDrawable(R.drawable.round_bottom_left_corner));
            llContainer.setBackground(mContext.getResources().getDrawable(R.drawable.round_bottom_right_corner));
            GradientDrawable bgShape = (GradientDrawable) mContext.getResources().getDrawable(R.drawable.round_bottom_left_corner);
            bgShape.setColor(colorArrayList.get(groupPosition));
            bgShape.setCornerRadii(new float[]{0, 0, 0, 0, 0, 0, 4f, 4f});

            GradientDrawable bgShape2 = (GradientDrawable) mContext.getResources().getDrawable(R.drawable.round_bottom_right_corner);
            bgShape2.setCornerRadii(new float[]{0, 0, 0, 0, 4f, 4f, 0, 0});

        } else if (isExpanded && groupPosition == getGroupCount() - 1) {

            greenView.setBackground(mContext.getResources().getDrawable(R.drawable.round_bottom_left_corner));
            llContainer.setBackground(mContext.getResources().getDrawable(R.drawable.round_bottom_right_corner));
            GradientDrawable bgShape = (GradientDrawable) mContext.getResources().getDrawable(R.drawable.round_bottom_left_corner);
            bgShape.setColor(colorArrayList.get(groupPosition));
            bgShape.setCornerRadius(0f);

            GradientDrawable bgShape2 = (GradientDrawable) mContext.getResources().getDrawable(R.drawable.round_bottom_right_corner);
            bgShape2.setCornerRadius(0f);

        } else {
            greenView.setBackgroundColor(colorArrayList.get(groupPosition));
        }

        if (!isExpanded && getGroupCount() == 1) {
            greenView.setBackground(mContext.getResources().getDrawable(R.drawable.round_square_left_top_bottom_corner));
            llContainer.setBackground(mContext.getResources().getDrawable(R.drawable.round_square_right_top_bottom_corner));
            GradientDrawable bgShape = (GradientDrawable) mContext.getResources().getDrawable(R.drawable.round_square_left_top_bottom_corner);
            bgShape.setColor(colorArrayList.get(groupPosition));
            bgShape.setCornerRadii(new float[]{4f, 4f, 0, 0, 0, 0, 4f, 4f});

            GradientDrawable bgShape2 = (GradientDrawable) mContext.getResources().getDrawable(R.drawable.round_square_right_top_bottom_corner);
            bgShape2.setCornerRadii(new float[]{0, 0, 4f, 4f, 4f, 4f, 0, 0});

        } else if (isExpanded && getGroupCount() == 1) {
            greenView.setBackground(mContext.getResources().getDrawable(R.drawable.round_square_left_top_bottom_corner));
            llContainer.setBackground(mContext.getResources().getDrawable(R.drawable.round_square_right_top_bottom_corner));
            GradientDrawable bgShape = (GradientDrawable) mContext.getResources().getDrawable(R.drawable.round_square_left_top_bottom_corner);
            bgShape.setColor(colorArrayList.get(0));
            bgShape.setCornerRadii(new float[]{4f, 4f, 0, 0, 0, 0, 0, 0});

            GradientDrawable bgShape2 = (GradientDrawable) mContext.getResources().getDrawable(R.drawable.round_square_right_top_bottom_corner);
            bgShape2.setCornerRadii(new float[]{0, 0, 4f, 4f, 0, 0, 0, 0});
        }
        return convertView;
    }

    @Override
    public boolean hasStableIds() {
        return false;
    }

    @Override
    public boolean isChildSelectable(int groupPosition, int childPosition) {
        return true;
    }

    private class ViewHolder {
        TextView txtListChild, tvDataValue;

        public ViewHolder(View view) {
            txtListChild = (TextView) view.findViewById(R.id.expand_tvTitle);
            tvDataValue = (TextView) view.findViewById(R.id.expand_tvValue);

        }
    }

}
