package com.pgro.dao;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.pgro.dataBean.FieldBeansVo;
import com.pgro.database.DataBaseHelper;

import java.io.IOException;
import java.util.ArrayList;

public class FieldBeansDao {

    public static final String TABLE_FIELD_BEANS = "FieldBeans";
    public static final String COLUMN_PRODUCT_ID = "ProductID";
    public static final String COLUMN_PRODUCT_NAME = "ProductName";
    public static final String COLUMN_PRODUCT_PARENT_ID = "ProductParentID";
    public static final String COLUMN_UK_AGENT = "UKAgent";
    public static final String COLUMN_YIELD_PERCENT_CONTROL = "YieldasPercentControl";
    public static final String COLUMN_AGRONOMIC_CHAR_FLOWER = "Agronomic_char_Flowercolour";
    public static final String COLUMN_AGRONOMIC_CHAR_EARLINESS = "Agronomic_char_Earlinessofripe";
    public static final String COLUMN_AGRONOMIC_CHAR_SHORTNESS = "Agronomic_char_shortnessofstraw";
    public static final String COLUMN_AGRONOMIC_CHAR_STANDINGABILITY = "Agronomic_char_standingabilityharvest";
    public static final String COLUMN_RESISTANCE_TO_DOWNY = "ResistancetoDownymildew";
    public static final String COLUMN_RESISTANCE_TO_RUST = "ResistancetoRust";
    public static final String COLUMN_SEEDCHARACTERS_THOUSAND = "Seedcharacters_Thousandseedweight";
    public static final String COLUMN_SEEDCHARACTERS_PROTIEN = "Seedcharacters_ProteinContent";
    public static final String COLUMN_YEAR_FIRST_LISTED = "Yearfirstlisted";

    private Context context;
    private DataBaseHelper dataBaseHelper;
    private SQLiteDatabase database;


    public FieldBeansDao(Context pContext) {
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
    private FieldBeansVo cursorToCombiningPeas(Cursor cursor) {

        try {


            FieldBeansVo fieldBeansVo = new FieldBeansVo();

            fieldBeansVo.setmProductID(cursor.getInt(0));
            fieldBeansVo.setmProductName(cursor.getString(1));
            fieldBeansVo.setmProductParentID(cursor.getInt(2));
            fieldBeansVo.setmUKAgent(cursor.getString(3));
            fieldBeansVo.setmYieldasPercentControl(cursor.getInt(4));
            fieldBeansVo.setmAgronomic_char_Flowercolour(cursor.getString(5));
            fieldBeansVo.setmAgronomic_char_Earlinessofripe(cursor.getInt(6));
            fieldBeansVo.setmAgronomic_char_shortnessofstraw(cursor.getInt(7));
            fieldBeansVo.setmAgronomic_char_standingabilityharvest(cursor.getInt(8));
            fieldBeansVo.setmResistancetoDownymildew(cursor.getInt(9));
            fieldBeansVo.setmSeedcharacters_Thousandseedweight(cursor.getInt(10));
            fieldBeansVo.setmSeedcharacters_ProteinContent(cursor.getDouble(11));
            fieldBeansVo.setmYearfirstlisted(cursor.getInt(12));
            fieldBeansVo.setmResistancetoRust(cursor.getInt(14));


            return fieldBeansVo;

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
    public ArrayList<FieldBeansVo> getFieldBeans() {
        ArrayList<FieldBeansVo> categoryVos = new ArrayList<>();

        try {

            Cursor cursor = database.rawQuery("SELECT * FROM " + TABLE_FIELD_BEANS, null);
            cursor.moveToFirst();

            while (!cursor.isAfterLast()) {
                FieldBeansVo categoryVo = cursorToCombiningPeas(cursor);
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
    public ArrayList<FieldBeansVo> getFieldBeansFromParentId(int parentCategoryId) {
        ArrayList<FieldBeansVo> categoryVos = new ArrayList<>();

        try {

            Cursor cursor = database.rawQuery("SELECT * FROM " + TABLE_FIELD_BEANS + " WHERE " + COLUMN_PRODUCT_PARENT_ID + " = '" + parentCategoryId + "'" , null);
            cursor.moveToFirst();

            while (!cursor.isAfterLast()) {
                FieldBeansVo categoryVo = cursorToCombiningPeas(cursor);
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
     * @param fieldBeansVo POJO instance containing Category data
     * @return id of newly created row
     */
    public long insertCategory(FieldBeansVo fieldBeansVo) {

        try {
            if (null != fieldBeansVo) {
                Log.d("", "fieldBeansVo = " + fieldBeansVo.getmProductID() + " " + fieldBeansVo.getmProductName());
                ContentValues initialValues = new ContentValues();
                initialValues.put(COLUMN_PRODUCT_ID, fieldBeansVo.getmProductID());
                initialValues.put(COLUMN_PRODUCT_NAME, fieldBeansVo.getmProductName());
                initialValues.put(COLUMN_PRODUCT_PARENT_ID, fieldBeansVo.getmProductParentID());
                initialValues.put(COLUMN_UK_AGENT, fieldBeansVo.getmUKAgent());
                initialValues.put(COLUMN_YIELD_PERCENT_CONTROL, fieldBeansVo.getmYieldasPercentControl());
                initialValues.put(COLUMN_AGRONOMIC_CHAR_FLOWER, fieldBeansVo.getmAgronomic_char_Flowercolour());
                initialValues.put(COLUMN_AGRONOMIC_CHAR_EARLINESS, fieldBeansVo.getmAgronomic_char_Earlinessofripe());
                initialValues.put(COLUMN_AGRONOMIC_CHAR_SHORTNESS, fieldBeansVo.getmAgronomic_char_shortnessofstraw());
                initialValues.put(COLUMN_AGRONOMIC_CHAR_STANDINGABILITY, fieldBeansVo.getmAgronomic_char_standingabilityharvest());
                initialValues.put(COLUMN_RESISTANCE_TO_DOWNY, fieldBeansVo.getmResistancetoDownymildew());
                initialValues.put(COLUMN_SEEDCHARACTERS_THOUSAND, fieldBeansVo.getmSeedcharacters_Thousandseedweight());
                initialValues.put(COLUMN_SEEDCHARACTERS_PROTIEN, fieldBeansVo.getmSeedcharacters_ProteinContent());
                initialValues.put(COLUMN_YEAR_FIRST_LISTED, fieldBeansVo.getmYearfirstlisted());
                initialValues.put(COLUMN_RESISTANCE_TO_RUST, fieldBeansVo.getmResistancetoRust());

                return database.insert(TABLE_FIELD_BEANS, null, initialValues);
            } else {
                return 0L;
            }
        } catch (SQLException ex) {
            Log.e("", "fieldBeansVo insert sqlexc =" + ex.getMessage());

        } catch (Exception ex) {
            Log.e("", "fieldBeansVo insert exc =" + ex.getMessage());
        }
        return 0L;
    }


    /**
     * This method deletes data from CombiningPeas table
     */
    public void deleteFieldBeansData() throws SQLException {

        try {
            database.execSQL("DELETE FROM " + TABLE_FIELD_BEANS);
        } catch (SQLException ex) {
            Log.e("", "CombiningPeas delete sqlexc =" + ex.getMessage());

        } catch (Exception ex) {
            Log.e("", "CombiningPeas delete exc =" + ex.getMessage());
        }
    }


}
