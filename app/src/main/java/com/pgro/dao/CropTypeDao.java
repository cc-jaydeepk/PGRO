package com.pgro.dao;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.pgro.dataBean.CategoryVo;
import com.pgro.dataBean.CropTypeVo;
import com.pgro.database.DataBaseHelper;

import java.io.IOException;
import java.util.ArrayList;

public class CropTypeDao {

    public static final String TABLE_CROPTYPE = "CropType";
    public static final String COLUMN_CROPTYPE_ID = "id";
    public static final String COLUMN_CROPTYPE_NAME = "name";
    public static final String COLUMN_CROPTYPE_CREATEDATE = "created_at";
    public static final String COLUMN_CROPTYPE_UPDATEDATE = "updated_at";
    public static final String COLUMN_CROPTYPE_STATUS = "status";
    public static final String COLUMN_CROPTYPE_STATUSTEXT = "status_text";


    private Context context;
    private DataBaseHelper dataBaseHelper;
    private SQLiteDatabase database;


    public CropTypeDao(Context pContext) {
        this.context = pContext;
        try {
            dataBaseHelper = new DataBaseHelper(context);
            database = dataBaseHelper.getWritableDatabase();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    /**
     * Creates a CategoriesVo from a cursor object
     *
     * @param cursor database cursor object containing data
     * @return CategoriesVo
     */
    private CropTypeVo cursorToCropType(Cursor cursor) {

        try {


            CropTypeVo cropTypeVo = new CropTypeVo();

            cropTypeVo.setId(cursor.getInt(0));
            cropTypeVo.setmCategoryName(cursor.getString(1));
            cropTypeVo.setCreated_at(cursor.getString(2));
            cropTypeVo.setUpdated_at(cursor.getString(3));
            cropTypeVo.setStatus(cursor.getInt(4));
            cropTypeVo.setStatus_text(cursor.getString(5));

            return cropTypeVo;

        } catch (SQLException ex) {
            Log.e("", "CropTypeVo sqlexc =" + ex.getMessage());

        } catch (Exception ex) {
            Log.e("", "CropTypeVo exc =" + ex.getMessage());
        }
        return null;
    }


    /**
     * This method fetched category data from Categories Table
     *
     * @return List of CategoryVo objects where each CategoryVo represents each row of data.
     */
    public CropTypeVo getCropTypeVo(int cropTypeID) {
        CropTypeVo cropTypeVo = null;

        try {

            Cursor cursor = database.rawQuery("SELECT * FROM " + TABLE_CROPTYPE + " WHERE " + COLUMN_CROPTYPE_ID + " = '" + cropTypeID + "'", null);
            cursor.moveToFirst();

            while (!cursor.isAfterLast()) {
                cropTypeVo = cursorToCropType(cursor);
                cursor.moveToNext();
            }
            // make sure to close the cursor
            cursor.close();

            return cropTypeVo;
        } catch (SQLException ex) {
            Log.e("", "Category sqlexc =" + ex.getMessage());

        } catch (Exception ex) {
            Log.e("", "Category exc =" + ex.getMessage());
        }
        return null;
    }

    /**
     * This method  fetches Child category data from Categories Table of the Parent Category
     *
     * @return List of CategoryVo objects where each CategoryVo represents each row of data.
     */
    /*public ArrayList<CategoryVo> getChildCategories(int categoryParentId) {
        ArrayList<CategoryVo> categoryVos = new ArrayList<>();

        try {

            Cursor cursor = database.rawQuery("SELECT * FROM " + TABLE_CATEGORIES + " WHERE " + COLUMN_CATEGORY_PARENT_ID + " = '" + categoryParentId + "'", null);
            cursor.moveToFirst();

            while (!cursor.isAfterLast()) {
                CategoryVo categoryVo = cursorToCategories(cursor);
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
    }*/

    /**
     * This method  fetches category data from Categories Table
     *
     * @return List of CategoryVo objects where each CategoryVo represents each row of data.
     */
    public ArrayList<CropTypeVo> getAllCropTypes() {
        ArrayList<CropTypeVo> cropTypeVoList = new ArrayList<>();

        try {

            Cursor cursor = database.rawQuery("SELECT * FROM " + TABLE_CROPTYPE, null);
            cursor.moveToFirst();

            while (!cursor.isAfterLast()) {
                CropTypeVo cropTypeVo = cursorToCropType(cursor);
                cropTypeVoList.add(cropTypeVo);
                cursor.moveToNext();
            }
            // make sure to close the cursor
            cursor.close();

            return cropTypeVoList;
        } catch (SQLException ex) {
            Log.e("", "Category sqlexc =" + ex.getMessage());

        } catch (Exception ex) {
            Log.e("", "Category exc =" + ex.getMessage());
        }
        return null;
    }


    /**
     * This method inserts data into Categories Table
     *
     * @param cropTypeVo POJO instance containing Category data
     * @return id of newly created row
     */
    public long insertCropType(CropTypeVo cropTypeVo) {

        try {
            if (null != cropTypeVo) {
                Log.d("", "cropTypeVo = " + cropTypeVo.getId() + " " + cropTypeVo.getmCategoryName());
                ContentValues initialValues = new ContentValues();
                initialValues.put(COLUMN_CROPTYPE_ID, cropTypeVo.getId());
                initialValues.put(COLUMN_CROPTYPE_NAME, cropTypeVo.getmCategoryName());
                initialValues.put(COLUMN_CROPTYPE_CREATEDATE, cropTypeVo.getCreated_at());
                initialValues.put(COLUMN_CROPTYPE_UPDATEDATE, cropTypeVo.getUpdated_at());
                initialValues.put(COLUMN_CROPTYPE_STATUS, cropTypeVo.getStatus());
                initialValues.put(COLUMN_CROPTYPE_STATUSTEXT, cropTypeVo.getStatus_text());

                return database.insert(TABLE_CROPTYPE, null, initialValues);
            } else {
                return 0L;
            }
        } catch (SQLException ex) {
            Log.e("", "cropTypeVo insert sqlexc =" + ex.getMessage());

        } catch (Exception ex) {
            Log.e("", "cropTypeVo insert exc =" + ex.getMessage());
        }
        return 0L;
    }


    /**
     * This method deletes data from Categories table
     */
    public void deleteCropTypes() throws SQLException {

        try {
            database.execSQL("DELETE FROM " + TABLE_CROPTYPE);
        } catch (SQLException ex) {
            Log.e("", "Categories delete sqlexc =" + ex.getMessage());

        } catch (Exception ex) {
            Log.e("", "Categories delete exc =" + ex.getMessage());
        }
    }


}
