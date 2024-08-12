package com.pgro.responseVo;

import java.util.ArrayList;

public class GetPestDiseaseResVo {

    //private User user;
    private String message;
    private int statusCode;
    private ArrayList<PestDiseaseVo> pestAndDiseases = new ArrayList<>();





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

    public ArrayList<PestDiseaseVo> getPestDiseaseVo() {
        return pestAndDiseases;
    }

    public void setPestDiseaseVo(ArrayList<PestDiseaseVo> pestDiseaseVo) {
        this.pestAndDiseases = pestDiseaseVo;
    }


}
