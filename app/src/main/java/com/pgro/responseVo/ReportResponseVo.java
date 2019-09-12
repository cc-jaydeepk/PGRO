package com.pgro.responseVo;


import com.google.gson.annotations.SerializedName;
import com.pgro.requestVo.CreateReportRequestVo;

import java.io.Serializable;
import java.util.ArrayList;

public class ReportResponseVo implements Serializable {

    @SerializedName("message")
    private String message = "";

    @SerializedName("statusCode")
    private int statusCode = 0;

    @SerializedName("reports")
    private ArrayList<CreateReportRequestVo> reportRequestVo;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public ArrayList<CreateReportRequestVo> getReportRequestVo() {
        return reportRequestVo;
    }

    public void setReportRequestVo(ArrayList<CreateReportRequestVo> reportRequestVo) {
        this.reportRequestVo = reportRequestVo;
    }
}
