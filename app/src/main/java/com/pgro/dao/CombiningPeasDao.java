package com.pgro.dao;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.pgro.dataBean.CombiningPeasVo;
import com.pgro.database.DataBaseHelper;

import java.io.IOException;
import java.util.ArrayList;

public class CombiningPeasDao {

    public static final String TABLE_COMBINING_PEAS = "CombiningPeas";
    public static final String COLUMN_PRODUCT_ID = "ProductID";
    public static final String COLUMN_PRODUCT_NAME = "ProductName";
    public static final String COLUMN_PRODUCT_PARENT_ID = "ProductParentID";
    public static final String COLUMN_UK_AGENT = "UKAgent";
    public static final String COLUMN_YIELD_PERCENT_CONTROL = "YieldasPercentControl";
    public static final String COLUMN_AGRONOMIC_CHAR_EARLINESS = "Agronomic_char_Earlinessofripe";
    public static final String COLUMN_AGRONOMIC_CHAR_SHORTNESS = "Agronomic_char_shortnessofstraw";
    public static final String COLUMN_AGRONOMIC_CHAR_STANDINGABILITY = "Agronomic_char_standingabilityharvest";
    public static final String COLUMN_RESISTANCE_TO_PEA = "ResistancetoPeawilt";
    public static final String COLUMN_RESISTANCE_TO_DOWNY = "ResistancetoDownymildew";
    public static final String COLUMN_RESISTANCE_TO_POWDERY = "ResistancetoPowderymildew";
    public static final String COLUMN_SEEDCHARACTERS_THOUSAND = "Seedcharacters_Thousandseedweight";
    public static final String COLUMN_SEEDCHARACTERS_PROTIEN = "Seedcharacters_ProteinContent";
    public static final String COLUMN_YEAR_FIRST_LISTED = "Yearfirstlisted";

    private Context context;
    private DataBaseHelper dataBaseHelper;
    private SQLiteDatabase database;


    public CombiningPeasDao(Context pContext) {
        this.context = pContext;
        try {
            dataBaseHelper = new DataBaseHelper(context);
            database = dataBaseHelper.getWritableDatabase();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    /**
     * Creates a CombiningPeasVo from a cursor object
     *
     * @param cursor database cursor object containing data
     * @return CombiningPeasVo
     */
    private CombiningPeasVo cursorToCombiningPeas(Cursor cursor) {

        try {


            CombiningPeasVo combiningPeasVo = new CombiningPeasVo();

            combiningPeasVo.setmProductID(cursor.getInt(0));
            combiningPeasVo.setmProductName(cursor.getString(1));
            combiningPeasVo.setmProductParentID(cursor.getInt(2));
            combiningPeasVo.setmUKAgent(cursor.getString(3));
            combiningPeasVo.setmYieldasPercentControl(cursor.getInt(4));
            combiningPeasVo.setmAgronomic_char_Earlinessofripe(cursor.getInt(5));
            combiningPeasVo.setmAgronomic_char_shortnessofstraw(cursor.getInt(6));
            combiningPeasVo.setmAgronomic_char_standingabilityharvest(cursor.getInt(7));
            combiningPeasVo.setmResistancetoPeawilt(cursor.getString(8));
            combiningPeasVo.setmResistancetoDownymildew(cursor.getInt(9));
            combiningPeasVo.setmSeedcharacters_Thousandseedweight(cursor.getInt(10));
            combiningPeasVo.setmSeedcharacters_ProteinContent(cursor.getDouble(11));
            combiningPeasVo.setmYearfirstlisted(cursor.getInt(12));
            combiningPeasVo.setmResistancetoPowderymildew(cursor.getString(14));


            return combiningPeasVo;

        } catch (SQLException ex) {
            Log.e("", "CombiningPeasVo sqlexc =" + ex.getMessage());

        } catch (Exception ex) {
            Log.e("", "CombiningPeasVo exc =" + ex.getMessage());
        }
        return null;
    }


    /**
     * This method fetched category data from CombiningPeas Table
     *
     * @return List of CombiningPeasVo objects where each CombiningPeasVo represents each row of data.
     */
    public ArrayList<CombiningPeasVo> getCombiningPeas() {
        ArrayList<CombiningPeasVo> categoryVos = new ArrayList<>();

        try {

            Cursor cursor = database.rawQuery("SELECT * FROM " + TABLE_COMBINING_PEAS, null);
            cursor.moveToFirst();

            while (!cursor.isAfterLast()) {
                CombiningPeasVo categoryVo = cursorToCombiningPeas(cursor);
                categoryVos.add(categoryVo);
                cursor.moveToNext();
            }
            // make sure to close the cursor
            cursor.close();

            return categoryVos;
        } catch (SQLException ex) {
            Log.e("", "Category sqlexc =" + ex.getMessage());

        } catch (Exception ex) {
            Log.e("", "Category exc =" + ex.getMessage());
        }
        return null;
    }


    /**
     * This method fetched category data from CombiningPeas Table
     *
     * @return List of CombiningPeasVo objects where each CombiningPeasVo represents each row of data.
     */
    public ArrayList<CombiningPeasVo> getCombiningPeasFromParentId(int parentCategoryId) {
        ArrayList<CombiningPeasVo> categoryVos = new ArrayList<>();

        try {

            Cursor cursor = database.rawQuery("SELECT * FROM " + TABLE_COMBINING_PEAS+ " WHERE " + COLUMN_PRODUCT_PARENT_ID + " = '" + parentCategoryId + "'" , null);
            cursor.moveToFirst();

            while (!cursor.isAfterLast()) {
                CombiningPeasVo categoryVo = cursorToCombiningPeas(cursor);
                categoryVos.add(categoryVo);
                cursor.moveToNext();
            }
            // make sure to close the cursor
            cursor.close();

            return categoryVos;
        } catch (SQLException ex) {
            Log.e("", "Category sqlexc =" + ex.getMessage());

        } catch (Exception ex) {
            Log.e("", "Category exc =" + ex.getMessage());
        }
        return null;
    }


    /**
     * This method inserts data into CombiningPeas Table
     *
     * @param combiningPeasVo POJO instance containing Category data
     * @return id of newly created row
     */
    public long insertCombiningPeas(CombiningPeasVo combiningPeasVo) {

        try {
            if (null != combiningPeasVo) {
                Log.d("", "combiningPeasVo = " + combiningPeasVo.getmProductID() + " " + combiningPeasVo.getmProductName());
                ContentValues initialValues = new ContentValues();
                initialValues.put(COLUMN_PRODUCT_ID, combiningPeasVo.getmProductID());
                initialValues.put(COLUMN_PRODUCT_NAME, combiningPeasVo.getmProductName());
                initialValues.put(COLUMN_PRODUCT_PARENT_ID, combiningPeasVo.getmProductParentID());
                initialValues.put(COLUMN_UK_AGENT, combiningPeasVo.getmUKAgent());
                initialValues.put(COLUMN_YIELD_PERCENT_CONTROL, combiningPeasVo.getmYieldasPercentControl());
                initialValues.put(COLUMN_AGRONOMIC_CHAR_EARLINESS, combiningPeasVo.getmAgronomic_char_Earlinessofripe());
                initialValues.put(COLUMN_AGRONOMIC_CHAR_SHORTNESS, combiningPeasVo.getmAgronomic_char_shortnessofstraw());
                initialValues.put(COLUMN_AGRONOMIC_CHAR_STANDINGABILITY, combiningPeasVo.getmAgronomic_char_standingabilityharvest());
                initialValues.put(COLUMN_RESISTANCE_TO_PEA, combiningPeasVo.getmResistancetoPeawilt());
                initialValues.put(COLUMN_RESISTANCE_TO_DOWNY, combiningPeasVo.getmResistancetoDownymildew());
                initialValues.put(COLUMN_SEEDCHARACTERS_THOUSAND, combiningPeasVo.getmSeedcharacters_Thousandseedweight());
                initialValues.put(COLUMN_SEEDCHARACTERS_PROTIEN, combiningPeasVo.getmSeedcharacters_ProteinContent());
                initialValues.put(COLUMN_YEAR_FIRST_LISTED, combiningPeasVo.getmYearfirstlisted());
                initialValues.put(COLUMN_RESISTANCE_TO_POWDERY, combiningPeasVo.getmResistancetoPowderymildew());

                return database.insert(TABLE_COMBINING_PEAS, null, initialValues);
            } else {
                return 0L;
            }
        } catch (SQLException ex) {
            Log.e("", "combiningPeasVo insert sqlexc =" + ex.getMessage());

        } catch (Exception ex) {
            Log.e("", "combiningPeasVo insert exc =" + ex.getMessage());
        }
        return 0L;
    }


    /**
     * This method deletes data from CombiningPeas table
     */
    public void deleteCombiningPeasData() throws SQLException {

        try {
            database.execSQL("DELETE FROM " + TABLE_COMBINING_PEAS);
        } catch (SQLException ex) {
            Log.e("", "CombiningPeas delete sqlexc =" + ex.getMessage());

        } catch (Exception ex) {
            Log.e("", "CombiningPeas delete exc =" + ex.getMessage());
        }
    }


}
