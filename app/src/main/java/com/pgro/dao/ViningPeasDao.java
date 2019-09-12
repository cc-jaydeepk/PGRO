package com.pgro.dao;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.pgro.dataBean.ViningPeasVo;
import com.pgro.dataBean.ViningPeasWsVo;
import com.pgro.database.DataBaseHelper;

import java.io.IOException;
import java.util.ArrayList;

public class ViningPeasDao {

    public static final String TABLE_VINING_PEAS = "ViningPeas";
    public static final String COLUMN_PRODUCT_ID = "ProductID";
    public static final String COLUMN_PRODUCT_NAME = "ProductName";
    public static final String COLUMN_PRODUCT_PARENT_ID = "ProductParentID";

    public static final String COLUMN_NUMBER_OF_TRIALS_NOC = "NumberofTrials_noc";
    public static final String COLUMN_BREEDER_NOC = "Breeder_noc";
    public static final String COLUMN_TSW_G_NOC = "TSW_g_noc";
    public static final String COLUMN_TR100MATURITY_NOC = "TR100MaturityAvola_noc";
    public static final String COLUMN_TR100YIELDPERCENT_NOC = "TR100YieldpercentOasis_noc";
    public static final String COLUMN_TR100PERCENTSIZELARGE_NOC = "TR100PercentSizeLarge_noc";
    public static final String COLUMN_TR100PERCENTSIZEMEDIUM_NOC = "TR100PercentSizeMedium_noc";
    public static final String COLUMN_TR100PERCENTSIZESMALL_NOC = "TR100PercentSizeSmall_noc";
    public static final String COLUMN_TR100PERCENTSIZEVERYSMALL_NOC = "TR100PercentSizeVerySmall_noc";
    public static final String COLUMN_TR120YIELDPERCENT_NOC = "TR120YieldpercentOasis_noc";
    public static final String COLUMN_HAULM_LENGTH_NOC = "HaulmLength_cm_noc";
    public static final String COLUMN_DISEASE_DOWNY_NOC = "Disease_Downymildew_noc";
    public static final String COLUMN_DIESEASE_POWDERY_NOC = "Disease_Powderymildew_noc";


    public static final String COLUMN_NUMBER_OF_TRIALS_HOL = "NumberofTrials_hol";
    public static final String COLUMN_BREEDER_HOL = "Breeder_hol";
    public static final String COLUMN_TSW_G_HOL = "TSW_g_hol";
    public static final String COLUMN_TR100MATURITY_HOL = "TR100MaturityAvola_hol";
    public static final String COLUMN_TR100YIELDPERCENT_HOL = "TR100YieldpercentOasis_hol";
    public static final String COLUMN_TR100PERCENTSIZELARGE_HOL = "TR100PercentSizeLarge_hol";
    public static final String COLUMN_TR100PERCENTSIZEMEDIUM_HOL = "TR100PercentSizeMedium_hol";
    public static final String COLUMN_TR100PERCENTSIZESMALL_HOL = "TR100PercentSizeSmall_hol";
    public static final String COLUMN_TR100PERCENTSIZEVERYSMALL_HOL = "TR100PercentSizeVerySmall_hol";
    public static final String COLUMN_TR120YIELDPERCENT_HOL = "TR120YieldpercentOasis_hol";
    public static final String COLUMN_HAULM_LENGTH_HOL = "HaulmLength_cm_hol";
    public static final String COLUMN_DISEASE_DOWNY_HOL = "Disease_Downymildew_hol";
    public static final String COLUMN_DIESEASE_POWDERY_HOL = "Disease_Powderymildew_hol";

    public static final String COLUMN_IS_TITLE = "isTitle";


    private Context context;
    private DataBaseHelper dataBaseHelper;
    private SQLiteDatabase database;


    public ViningPeasDao(Context pContext) {
        this.context = pContext;
        try {
            dataBaseHelper = new DataBaseHelper(context);
            database = dataBaseHelper.getWritableDatabase();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    /**
     * Creates a ViningPeasVo from a cursor object
     *
     * @param cursor database cursor object containing data
     * @return ViningPeasVo
     */
    private ViningPeasVo cursorToViningPeas(Cursor cursor) {

        try {


            ViningPeasVo viningPeasVo = new ViningPeasVo();

            viningPeasVo.setmProductID(cursor.getInt(0));
            viningPeasVo.setmProductName(cursor.getString(1));
            viningPeasVo.setmProductParentID(cursor.getInt(2));
            viningPeasVo.setmNumberofTrials_noc(cursor.getString(3));
            viningPeasVo.setmBreeder_noc(cursor.getString(4));
            viningPeasVo.setmTSW_g_noc(cursor.getString(5));
            viningPeasVo.setmTR100MaturityAvola_noc(cursor.getInt(6));
            viningPeasVo.setmTR100YieldpercentOasis_noc(cursor.getString(7));
            viningPeasVo.setmTR100PercentSizeLarge_noc(cursor.getString(8));
            viningPeasVo.setmTR100PercentSizeMedium_noc(cursor.getString(9));
            viningPeasVo.setmTR100PercentSizeSmall_noc(cursor.getString(10));
            viningPeasVo.setmTR100PercentSizeVerySmall_noc(cursor.getString(11));
            viningPeasVo.setmTR120YieldpercentOasis_noc(cursor.getString(12));
            viningPeasVo.setmHaulmLength_cm_noc(cursor.getString(13));
            viningPeasVo.setmDisease_Downymildew_noc(cursor.getString(14));
            viningPeasVo.setmDisease_Powderymildew_noc(cursor.getString(15));

            viningPeasVo.setmNumberofTrials_hol(cursor.getString(17));
            viningPeasVo.setmBreeder_hol(cursor.getString(18));
            viningPeasVo.setmTSW_g_hol(cursor.getString(19));
            viningPeasVo.setmTR100MaturityAvola_hol(cursor.getInt(20));
            viningPeasVo.setmTR100YieldpercentOasis_hol(cursor.getString(21));
            viningPeasVo.setmTR100PercentSizeLarge_hol(cursor.getString(22));
            viningPeasVo.setmTR100PercentSizeMedium_hol(cursor.getString(23));
            viningPeasVo.setmTR100PercentSizeSmall_hol(cursor.getString(24));
            viningPeasVo.setmTR100PercentSizeVerySmall_hol(cursor.getString(25));
            viningPeasVo.setmTR120YieldpercentOasis_hol(cursor.getString(26));
            viningPeasVo.setmHaulmLength_cm_hol(cursor.getString(27));
            viningPeasVo.setmDisease_Downymildew_hol(cursor.getString(28));
            viningPeasVo.setmDisease_Powderymildew_hol(cursor.getString(29));

            if (cursor.getInt(16) == 0) {
                viningPeasVo.setmIsTitle(false);
            } else {
                viningPeasVo.setmIsTitle(true);
            }


            return viningPeasVo;

        } catch (SQLException ex) {
            Log.e("", "ViningPeasVo sqlexc =" + ex.getMessage());

        } catch (Exception ex) {
            Log.e("", "ViningPeasVo exc =" + ex.getMessage());
        }
        return null;
    }


    /**
     * This method fetched category data from ViningPeas Table
     *
     * @return List of ViningPeasVo objects where each ViningPeasVo represents each row of data.
     */
    public ArrayList<ViningPeasVo> getAllViningPeas() {
        ArrayList<ViningPeasVo> viningPeasVos = new ArrayList<>();

        try {

            Cursor cursor = database.rawQuery("SELECT * FROM " + TABLE_VINING_PEAS, null);
            cursor.moveToFirst();

            while (!cursor.isAfterLast()) {
                ViningPeasVo viningPeasVo = cursorToViningPeas(cursor);
                viningPeasVos.add(viningPeasVo);
                cursor.moveToNext();
            }
            // make sure to close the cursor
            cursor.close();

            return viningPeasVos;
        } catch (SQLException ex) {
            Log.e("", "Category sqlexc =" + ex.getMessage());

        } catch (Exception ex) {
            Log.e("", "Category exc =" + ex.getMessage());
        }
        return null;
    }


    /**
     * This method inserts data into ViningPeas Table
     *
     * @param viningPeasVo POJO instance containing Category data
     * @return id of newly created row
     */
    public long insertViningPeas(ViningPeasVo viningPeasVo) {

        try {
            if (null != viningPeasVo) {
                Log.d("", "viningPeasVo = " + viningPeasVo.getmProductID() + " " + viningPeasVo.getmProductName());
                ContentValues initialValues = new ContentValues();
                initialValues.put(COLUMN_PRODUCT_ID, viningPeasVo.getmProductID());
                initialValues.put(COLUMN_PRODUCT_NAME, viningPeasVo.getmProductName());
                initialValues.put(COLUMN_PRODUCT_PARENT_ID, viningPeasVo.getmProductParentID());

                initialValues.put(COLUMN_NUMBER_OF_TRIALS_NOC, viningPeasVo.getmNumberofTrials_noc());
                initialValues.put(COLUMN_BREEDER_NOC, viningPeasVo.getmBreeder_noc());
                initialValues.put(COLUMN_TSW_G_NOC, viningPeasVo.getmTSW_g_noc());
                initialValues.put(COLUMN_TR100MATURITY_NOC, viningPeasVo.getmTR100MaturityAvola_noc());
                initialValues.put(COLUMN_TR100YIELDPERCENT_NOC, viningPeasVo.getmTR100YieldpercentOasis_noc());
                initialValues.put(COLUMN_TR100PERCENTSIZELARGE_NOC, viningPeasVo.getmTR100PercentSizeLarge_noc());
                initialValues.put(COLUMN_TR100PERCENTSIZEMEDIUM_NOC, viningPeasVo.getmTR100PercentSizeMedium_noc());
                initialValues.put(COLUMN_TR100PERCENTSIZESMALL_NOC, viningPeasVo.getmTR100PercentSizeSmall_noc());
                initialValues.put(COLUMN_TR100PERCENTSIZEVERYSMALL_NOC, viningPeasVo.getmTR100PercentSizeVerySmall_noc());
                initialValues.put(COLUMN_TR120YIELDPERCENT_NOC, viningPeasVo.getmTR120YieldpercentOasis_noc());
                initialValues.put(COLUMN_HAULM_LENGTH_NOC, viningPeasVo.getmHaulmLength_cm_noc());
                initialValues.put(COLUMN_DISEASE_DOWNY_NOC, viningPeasVo.getmDisease_Downymildew_noc());
                initialValues.put(COLUMN_DIESEASE_POWDERY_NOC, viningPeasVo.getmDisease_Powderymildew_noc());

                initialValues.put(COLUMN_NUMBER_OF_TRIALS_HOL, viningPeasVo.getmNumberofTrials_hol());
                initialValues.put(COLUMN_BREEDER_HOL, viningPeasVo.getmBreeder_hol());
                initialValues.put(COLUMN_TSW_G_HOL, viningPeasVo.getmTSW_g_hol());
                initialValues.put(COLUMN_TR100MATURITY_HOL, viningPeasVo.getmTR100MaturityAvola_hol());
                initialValues.put(COLUMN_TR100YIELDPERCENT_HOL, viningPeasVo.getmTR100YieldpercentOasis_hol());
                initialValues.put(COLUMN_TR100PERCENTSIZELARGE_HOL, viningPeasVo.getmTR100PercentSizeLarge_hol());
                initialValues.put(COLUMN_TR100PERCENTSIZEMEDIUM_HOL, viningPeasVo.getmTR100PercentSizeMedium_hol());
                initialValues.put(COLUMN_TR100PERCENTSIZESMALL_HOL, viningPeasVo.getmTR100PercentSizeSmall_hol());
                initialValues.put(COLUMN_TR100PERCENTSIZEVERYSMALL_HOL, viningPeasVo.getmTR100PercentSizeVerySmall_hol());
                initialValues.put(COLUMN_TR120YIELDPERCENT_HOL, viningPeasVo.getmTR120YieldpercentOasis_hol());
                initialValues.put(COLUMN_HAULM_LENGTH_HOL, viningPeasVo.getmHaulmLength_cm_hol());
                initialValues.put(COLUMN_DISEASE_DOWNY_HOL, viningPeasVo.getmDisease_Downymildew_hol());
                initialValues.put(COLUMN_DIESEASE_POWDERY_HOL, viningPeasVo.getmDisease_Powderymildew_hol());

                initialValues.put(COLUMN_IS_TITLE, viningPeasVo.ismIsTitle());

                return database.insert(TABLE_VINING_PEAS, null, initialValues);
            } else {
                return 0L;
            }
        } catch (SQLException ex) {
            Log.e("", "viningPeasVo insert sqlexc =" + ex.getMessage());

        } catch (Exception ex) {
            Log.e("", "viningPeasVo insert exc =" + ex.getMessage());
        }
        return 0L;
    }


    /**
     * This method deletes data from ViningPeas table
     */
    public void deleteViningPeasData() throws SQLException {

        try {
            database.execSQL("DELETE FROM " + TABLE_VINING_PEAS);
        } catch (SQLException ex) {
            Log.e("", "ViningPeas delete sqlexc =" + ex.getMessage());

        } catch (Exception ex) {
            Log.e("", "ViningPeas delete exc =" + ex.getMessage());
        }
    }


}
