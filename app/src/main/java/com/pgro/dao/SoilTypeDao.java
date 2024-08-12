package com.pgro.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.pgro.dataBean.CropTypeVo;
import com.pgro.dataBean.SoilTypeVo;
import com.pgro.database.DataBaseHelper;
import com.pgro.responseVo.PestDiseaseVo;

import java.io.IOException;
import java.util.ArrayList;

public class SoilTypeDao {

    public static final String TABLE_SOILTYPE = "SoilType";
    public static final String COLUMN_SOILTYPE_ID = "id";
    public static final String COLUMN_SOILTYPE_NAME = "name";
    public static final String COLUMN_SOILTYPE_STATUSTEXT = "status_text";

    private Context context;
    private DataBaseHelper dataBaseHelper;
    private SQLiteDatabase database;


    public SoilTypeDao(Context pContext) {
        this.context = pContext;
        try {
            dataBaseHelper = new DataBaseHelper(context);
            database = dataBaseHelper.getWritableDatabase();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private SoilTypeVo cursorToSoilType(Cursor cursor) {

        try {

            SoilTypeVo soilTypeVo = new SoilTypeVo();
            soilTypeVo.setId(cursor.getInt(0));
            soilTypeVo.setmCategoryName(cursor.getString(1));
            soilTypeVo.setStatus_text(cursor.getString(2));

            return soilTypeVo;

        } catch (SQLException ex) {
            Log.e("", "SoilTypeVo sqlexc =" + ex.getMessage());

        } catch (Exception ex) {
            Log.e("", "SoilTypeVo exc =" + ex.getMessage());
        }
        return null;
    }

    public ArrayList<SoilTypeVo> getAllSoilTypes() {
        ArrayList<SoilTypeVo> soilTypeVoList = new ArrayList<>();

        try {

            Cursor cursor = database.rawQuery("SELECT * FROM " + TABLE_SOILTYPE, null);
            cursor.moveToFirst();

            while (!cursor.isAfterLast()) {
                SoilTypeVo soilTypeVo = cursorToSoilType(cursor);
                soilTypeVoList.add(soilTypeVo);
                cursor.moveToNext();
            }
            // make sure to close the cursor
            cursor.close();

            return soilTypeVoList;
        } catch (SQLException ex) {
            Log.e("", "Category sqlexc =" + ex.getMessage());

        } catch (Exception ex) {
            Log.e("", "Category exc =" + ex.getMessage());
        }
        return null;
    }

    public long insertSoilType(SoilTypeVo soilTypeVo) {

        try {
            if (null != soilTypeVo) {
                Log.d("", "cropTypeVo = " + soilTypeVo.getId() + " " + soilTypeVo.getmCategoryName());
                ContentValues initialValues = new ContentValues();
                initialValues.put(COLUMN_SOILTYPE_ID, soilTypeVo.getId());
                initialValues.put(COLUMN_SOILTYPE_NAME, soilTypeVo.getmCategoryName());
                initialValues.put(COLUMN_SOILTYPE_STATUSTEXT, soilTypeVo.getStatus_text());

                return database.insert(TABLE_SOILTYPE, null, initialValues);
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
            database.execSQL("DELETE FROM " + TABLE_SOILTYPE);
        } catch (SQLException ex) {
            Log.e("", "Categories delete sqlexc =" + ex.getMessage());

        } catch (Exception ex) {
            Log.e("", "Categories delete exc =" + ex.getMessage());
        }
    }


}
