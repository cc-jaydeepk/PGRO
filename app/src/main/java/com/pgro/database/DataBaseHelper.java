package com.pgro.database;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class DataBaseHelper extends SQLiteOpenHelper {

    private String TAG = this.getClass().getSimpleName();
    private Context mContext;
    private static final int PREVIOUS_DATABASE_VERSION = 1;
    private static final int DATABASE_VERSION = 3;
    private String DB_PATH = "";
    private static String DB_NAME = "pgrodb.sqlite";//the extension may be .sqlite or .db
    public SQLiteDatabase myDataBase;


    public DataBaseHelper(Context context) throws IOException {
        super(context, DB_NAME, null, DATABASE_VERSION);

        this.mContext = context;

        DB_PATH = mContext.getApplicationInfo().dataDir + "/databases/";

        boolean dbexist = checkdatabase();

        if (dbexist) {

            System.out.println("Database exists");
            opendatabase();
        } else {
            System.out.println("Database doesn't exist");
            createdatabase();
        }

    }

    public static void manageDBVersion(Context context) {
        try {
            String myPath = context.getDatabasePath(DB_NAME).toString();
            //open a database directly without Sqliteopenhelper
            SQLiteDatabase myDataBase = SQLiteDatabase.openDatabase(myPath, null, SQLiteDatabase.OPEN_READWRITE | SQLiteDatabase.NO_LOCALIZED_COLLATORS);
            //if the version is default 0 the update the version
            if (myDataBase.getVersion() == 0) {
                //update the database version to the previous one
                myDataBase.execSQL("PRAGMA user_version = " + PREVIOUS_DATABASE_VERSION);
            }
            //Close DataBase
            myDataBase.close();
        } catch (Exception e) {
            Log.e("DBHelper manage version", e.getMessage());
        }
    }

    public void createdatabase() throws IOException {
        boolean dbexist = checkdatabase();

        if (dbexist) {
            // By calling this method here onUpgrade will be called on a
            // writable database, but only if the version number has been increased

            this.getWritableDatabase();
        }

        if (!dbexist) {

            this.getReadableDatabase();

            try {
                copydatabase();
            } catch (IOException e) {
                throw new Error(e.getMessage());
            }
        }
    }

    private boolean checkdatabase() {
        //SQLiteDatabase checkdb = null;
        boolean checkdb = false;

        try {
            String myPath = DB_PATH + DB_NAME;
            File dbfile = new File(myPath);
            checkdb = dbfile.exists();
        } catch (SQLiteException e) {
            System.out.println("Database doesn't exist");
        }

        return checkdb;
    }

    /**
     * To copy a Database file from assets to sdcard
     *
     * @throws IOException
     */
    private void copydatabase() throws IOException {

        //Open your local db as the input stream
        InputStream myinput = mContext.getAssets().open(DB_NAME);

        // Path to the just created empty db
        String outfilename = DB_PATH + DB_NAME;

        //Open the empty db as the output stream
        OutputStream myoutput = new FileOutputStream(outfilename);

        // transfer byte to inputfile to outputfile
        byte[] buffer = new byte[1024 * 2];
        int length;

        while ((length = myinput.read(buffer)) > 0) {
            myoutput.write(buffer, 0, length);
        }

        //Close the streams
        myoutput.flush();
        myoutput.close();
        myinput.close();

    }

    /**
     * This method opens a database instance
     *
     * @throws SQLException
     */
    public void opendatabase() throws SQLException {
        //Open the database
        String mypath = DB_PATH + DB_NAME;
        myDataBase = SQLiteDatabase.openDatabase(mypath, null, SQLiteDatabase.OPEN_READWRITE);
        System.out.println("Database ver = " + myDataBase.getVersion());
    }


    public synchronized void close() {
        if (myDataBase != null) {
            myDataBase.close();
        }
        super.close();
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        System.out.println("onUpgrade() from " + oldVersion + " to " + newVersion);

        // NOTE: This switch statement is designed to handle cascading database
        // updates, starting at the current version and falling through to all
        // future upgrade cases. Only use "break;" when you want to drop and
        // recreate the entire database.
        // int version = oldVersion;

        /*if (oldVersion == 1) {
            db.execSQL("ALTER TABLE CombiningPeas ADD COLUMN ResistancetoPowderymildewnew TEXT DEFAULT 0");
            db.execSQL("ALTER TABLE FieldBeans ADD COLUMN ResistancetoRustnew INTEGER DEFAULT 0");
        }*/

        /*if (newVersion > oldVersion) {
            // db.execSQL("ALTER TABLE CombiningPeas ADD COLUMN ResistancetoPowderymildew TEXT DEFAULT 0");
            //  db.execSQL("ALTER TABLE FieldBeans ADD COLUMN ResistancetoRust INTEGER DEFAULT 0");

            db.execSQL("ALTER TABLE CombiningPeas ADD COLUMN ResistancetoPowderymildew");
            db.execSQL("ALTER TABLE FieldBeans ADD COLUMN ResistancetoRust");
        }*/
        if (oldVersion <= 2) {
            db.execSQL("CREATE TABLE IF NOT EXISTS CropType " +
                    "(id INTEGER,name TEXT,created_at TEXT,updated_at TEXT,status TEXT,status_text TEXT)");

            db.execSQL("CREATE TABLE IF NOT EXISTS SoilType " +
                    "(id INTEGER,name TEXT,status_text TEXT)");
        }
    }

    @Override
    public void onOpen(SQLiteDatabase db) {
        super.onOpen(db);
        db.disableWriteAheadLogging();
    }
}
