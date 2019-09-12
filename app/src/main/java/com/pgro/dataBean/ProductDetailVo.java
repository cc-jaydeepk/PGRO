package com.pgro.dataBean;


import java.io.Serializable;

public class ProductDetailVo implements Serializable {

    private String mTitle = "";
    private String mValue = "";
    private String mHolValue = "";
    private boolean isHeader = false;

    public String getmTitle() {
        return mTitle;
    }

    public void setmTitle(String mTitle) {
        this.mTitle = mTitle;
    }

    public String getmValue() {
        return mValue;
    }

    public void setmValue(String mValue) {
        this.mValue = mValue;
    }

    public boolean isHeader() {
        return isHeader;
    }

    public void setHeader(boolean header) {
        isHeader = header;
    }

    public String getmHolValue() {
        return mHolValue;
    }

    public void setmHolValue(String mHolValue) {
        this.mHolValue = mHolValue;
    }
}
