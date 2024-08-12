package com.pgro.requestVo;

import com.google.gson.annotations.SerializedName;

public class GetPestDiseaseReqVo {

    public int getCategory_id() {
        return category_id;
    }

    public void setCategory_id(int category_id) {
        this.category_id = category_id;
    }

    @SerializedName("category_id")
    private int category_id = 0;



    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("{");
        sb.append("category_id='").append(category_id).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
