package com.pgro.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.pgro.dataBean.CategoryVo;
import com.pgro.database.DataBaseHelper;

import java.io.IOException;

public class CategoryDataDao {

    public static final String TABLE_CATEGORIES = "Categories";
    public static final String COLUMN_CATEGORY_ID = "CategoryId";
    public static final String COLUMN_CATEGORY_NAME = "CategoryName";
    public static final String COLUMN_CATEGORY_PARENT_ID = "CategoryParentID";
    public static final String COLUMN_HAS_CHILD = "HasChild";
    public static final String COLUMN_DESCRIPTION = "Description";
    public static final String COLUMN_IS_PRODUCT = "IsProduct";
    public static final String COLUMN_PRODUCT_ID = "ProductId";
    public static final String COLUMN_CROP_TYPE_ID = "CropTypeId";
    public static final String COLUMN_IMAGE_URLS = "ImageUrls";
    public static final String COLUMN_PEST_OR_DISEASES = "PestOrDiseases";
    public static final String COLUMN_CROP_TYPE = "CropType";
    public static final String COLUMN_SORT_ORDER = "SortOrder";

    private Context context;
    private DataBaseHelper dataBaseHelper;
    private SQLiteDatabase database;

    public CategoryDataDao(Context pContext) {
        this.context = pContext;
        try {
            dataBaseHelper = new DataBaseHelper(context);
            database = dataBaseHelper.getWritableDatabase();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private CategoryVo cursorToCategories(Cursor cursor) {

        try {


            CategoryVo categoryVo = new CategoryVo();

            categoryVo.setmCategoryId(cursor.getInt(0));
            categoryVo.setmCategoryName(cursor.getString(1));
            categoryVo.setmCategoryParentID(cursor.getInt(2));
            categoryVo.setmHasChild(cursor.getInt(3));
            categoryVo.setmDiscription(cursor.getString(4));
            categoryVo.setmHasProduct(cursor.getInt(5));
            categoryVo.setmProductId(cursor.getInt(6));
            categoryVo.setmCropTypeId(cursor.getInt(7));
            categoryVo.setImageUrls(cursor.getString(8));
            categoryVo.setPestOrDiseases(cursor.getString(9));
            categoryVo.setmCropType(cursor.getString(10));
            categoryVo.setmSortOrder(cursor.getInt(11));

            return categoryVo;

        } catch (SQLException ex) {
            Log.e("", "CategoryVo sqlexc =" + ex.getMessage());

        } catch (Exception ex) {
            Log.e("", "CategoryVo exc =" + ex.getMessage());
        }
        return null;
    }

    //CategoryParentID
    public CategoryVo getCategoryParentIDVo(int categoryID) {
        CategoryVo categoryVo = null;

        try {
            //SELECT * FROM Categories WHERE CategoryName in (SELECT name FROM CropType) AND CategoryParentID = 0
            //SELECT * FROM " + TABLE_CATEGORIES + " WHERE " COLUMN_CATEGORY_NAME in (SELECT name FROM CropType) AND COLUMN_CATEGORY_PARENT_ID = 0

            Cursor cursor = database.rawQuery("SELECT * FROM " + TABLE_CATEGORIES,null);
            //Cursor cursor = database.rawQuery("SELECT * FROM " + TABLE_CATEGORIES + " WHERE " + COLUMN_CATEGORY_ID + " = '" + categoryID + "'", null);
            //Cursor cursor1 = database.rawQuery("SELECT * FROM " + TABLE_CATEGORIES + " WHERE " +  COLUMN_CATEGORY_NAME + IN(SELECT name FROM CropType) AND COLUMN_CATEGORY_PARENT_ID = 0);
            cursor.moveToFirst();

            while (!cursor.isAfterLast()) {
                categoryVo = cursorToCategories(cursor);
                cursor.moveToNext();
            }
            // make sure to close the cursor
            cursor.close();

            return categoryVo;
        } catch (SQLException ex) {
            Log.e("", "Category sqlexc =" + ex.getMessage());

        } catch (Exception ex) {
            Log.e("", "Category exc =" + ex.getMessage());
        }
        return null;
    }

    public long insertCategory(CategoryVo categoryVo) {

        try {
            if (null != categoryVo) {
                Log.d("", "categoryVo = " + categoryVo.getmCategoryId() + " " + categoryVo.getmCategoryName());
                ContentValues initialValues = new ContentValues();
                initialValues.put(COLUMN_CATEGORY_ID, categoryVo.getmCategoryId());
                initialValues.put(COLUMN_CATEGORY_NAME, categoryVo.getmCategoryName());
                initialValues.put(COLUMN_CATEGORY_PARENT_ID, categoryVo.getmCategoryParentID());
                initialValues.put(COLUMN_DESCRIPTION, categoryVo.getmDiscription());
                initialValues.put(COLUMN_PRODUCT_ID, categoryVo.getmProductId());
                initialValues.put(COLUMN_CROP_TYPE_ID, categoryVo.getmCropTypeId());
                initialValues.put(COLUMN_HAS_CHILD, categoryVo.ismHasChild());
                initialValues.put(COLUMN_IS_PRODUCT, categoryVo.ismHasProduct());
                initialValues.put(COLUMN_IMAGE_URLS, categoryVo.getImageUrls());
                initialValues.put(COLUMN_PEST_OR_DISEASES, categoryVo.getPestOrDiseases());
                initialValues.put(COLUMN_CROP_TYPE, categoryVo.getmCropType());
                initialValues.put(COLUMN_SORT_ORDER, categoryVo.getmSortOrder());
                return database.insert(TABLE_CATEGORIES, null, initialValues);
            } else {
                return 0L;
            }
        } catch (SQLException ex) {
            Log.e("", "categoryVo insert sqlexc =" + ex.getMessage());

        } catch (Exception ex) {
            Log.e("", "categoryVo insert exc =" + ex.getMessage());
        }
        return 0L;
    }


    /**
     * This method deletes data from Categories table
     */
    public void deleteCategories() throws SQLException {

        try {
            database.execSQL("DELETE FROM " + TABLE_CATEGORIES);
        } catch (SQLException ex) {
            Log.e("", "Categories delete sqlexc =" + ex.getMessage());

        } catch (Exception ex) {
            Log.e("", "Categories delete exc =" + ex.getMessage());
        }
    }
}
