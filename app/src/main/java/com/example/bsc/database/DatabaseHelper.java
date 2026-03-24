package com.example.bsc.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    
    private static final String DATABASE_NAME = "BSCDatabase.db";
    private static final int DATABASE_VERSION = 2;
    
    private static final String TABLE_USERS = "users";
    private static final String TABLE_COURSE_CONTENT = "course_content";
    
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_EMAIL = "email";
    private static final String COLUMN_PHONE = "phone";
    private static final String COLUMN_PASSWORD = "password";
    private static final String COLUMN_ROLE = "role";
    private static final String COLUMN_SECURITY_QUESTION = "security_question";
    private static final String COLUMN_SECURITY_ANSWER = "security_answer";
    private static final String COLUMN_CREATED_AT = "created_at";
    
    private static final String CREATE_TABLE_USERS = 
        "CREATE TABLE " + TABLE_USERS + "(" +
        COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
        COLUMN_NAME + " TEXT NOT NULL, " +
        COLUMN_EMAIL + " TEXT UNIQUE NOT NULL, " +
        COLUMN_PHONE + " TEXT UNIQUE NOT NULL, " +
        COLUMN_PASSWORD + " TEXT NOT NULL, " +
        COLUMN_ROLE + " TEXT DEFAULT '" + User.ROLE_STUDENT + "', " +
        COLUMN_SECURITY_QUESTION + " TEXT, " +
        COLUMN_SECURITY_ANSWER + " TEXT, " +
        COLUMN_CREATED_AT + " INTEGER" +
        ")";
    
    // Course Content Table Columns
    private static final String COLUMN_COURSE_NAME = "course_name";
    private static final String COLUMN_TITLE = "title";
    private static final String COLUMN_DESCRIPTION = "description";
    private static final String COLUMN_FILE_PATH = "file_path";
    private static final String COLUMN_FILE_URI = "file_uri";
    private static final String COLUMN_CONTENT_TYPE = "content_type";
    private static final String COLUMN_FILE_SIZE = "file_size";
    private static final String COLUMN_UPLOADED_BY = "uploaded_by";
    private static final String COLUMN_UPLOADED_AT = "uploaded_at";
    
    private static final String CREATE_TABLE_COURSE_CONTENT = 
        "CREATE TABLE " + TABLE_COURSE_CONTENT + "(" +
        COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
        COLUMN_COURSE_NAME + " TEXT NOT NULL, " +
        COLUMN_TITLE + " TEXT NOT NULL, " +
        COLUMN_DESCRIPTION + " TEXT, " +
        COLUMN_FILE_PATH + " TEXT, " +
        COLUMN_FILE_URI + " TEXT, " +
        COLUMN_CONTENT_TYPE + " TEXT, " +
        COLUMN_FILE_SIZE + " INTEGER, " +
        COLUMN_UPLOADED_BY + " TEXT, " +
        COLUMN_UPLOADED_AT + " INTEGER" +
        ")";
    
    private static DatabaseHelper instance;
    
    public static synchronized DatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new DatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }
    
    private DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }
    
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_USERS);
        db.execSQL(CREATE_TABLE_COURSE_CONTENT);
        insertDefaultAdmin(db);
    }
    
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            db.execSQL(CREATE_TABLE_COURSE_CONTENT);
        }
    }
    
    private void insertDefaultAdmin(SQLiteDatabase db) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, "Administrator");
        values.put(COLUMN_EMAIL, "admin@bsc.com");
        values.put(COLUMN_PHONE, "0745994400");
        values.put(COLUMN_PASSWORD, "admin123");
        values.put(COLUMN_ROLE, User.ROLE_ADMIN);
        values.put(COLUMN_CREATED_AT, System.currentTimeMillis());
        db.insert(TABLE_USERS, null, values);
    }
    
    public long insertUser(User user) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        
        values.put(COLUMN_NAME, user.getName());
        values.put(COLUMN_EMAIL, user.getEmail());
        values.put(COLUMN_PHONE, user.getPhone());
        values.put(COLUMN_PASSWORD, user.getPassword());
        values.put(COLUMN_ROLE, user.getRole());
        values.put(COLUMN_SECURITY_QUESTION, user.getSecurityQuestion());
        values.put(COLUMN_SECURITY_ANSWER, user.getSecurityAnswer());
        values.put(COLUMN_CREATED_AT, System.currentTimeMillis());
        
        return db.insert(TABLE_USERS, null, values);
    }
    
    public User getUserByEmail(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, null, COLUMN_EMAIL + "=?", 
                new String[]{email}, null, null, null);
        
        User user = null;
        if (cursor.moveToFirst()) {
            user = cursorToUser(cursor);
        }
        cursor.close();
        return user;
    }
    
    public User getUserByPhone(String phone) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, null, COLUMN_PHONE + "=?", 
                new String[]{phone}, null, null, null);
        
        User user = null;
        if (cursor.moveToFirst()) {
            user = cursorToUser(cursor);
        }
        cursor.close();
        return user;
    }
    
    public User getUserByEmailAndPassword(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, null, 
                COLUMN_EMAIL + "=? AND " + COLUMN_PASSWORD + "=?", 
                new String[]{email, password}, null, null, null);
        
        User user = null;
        if (cursor.moveToFirst()) {
            user = cursorToUser(cursor);
        }
        cursor.close();
        return user;
    }
    
    public boolean updatePassword(String email, String newPassword) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_PASSWORD, newPassword);
        
        int rowsAffected = db.update(TABLE_USERS, values, COLUMN_EMAIL + "=?", 
                new String[]{email});
        return rowsAffected > 0;
    }
    
    public boolean updatePasswordByPhone(String phone, String newPassword) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_PASSWORD, newPassword);
        
        int rowsAffected = db.update(TABLE_USERS, values, COLUMN_PHONE + "=?", 
                new String[]{phone});
        return rowsAffected > 0;
    }
    
    public boolean checkEmailExists(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, new String[]{COLUMN_ID}, 
                COLUMN_EMAIL + "=?", new String[]{email}, null, null, null);
        
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }
    
    public boolean checkPhoneExists(String phone) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, new String[]{COLUMN_ID}, 
                COLUMN_PHONE + "=?", new String[]{phone}, null, null, null);
        
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }
    
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, null, null, null, null, null, 
                COLUMN_CREATED_AT + " DESC");
        
        if (cursor.moveToFirst()) {
            do {
                users.add(cursorToUser(cursor));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return users;
    }
    
    public boolean deleteUser(int userId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsDeleted = db.delete(TABLE_USERS, COLUMN_ID + "=?", 
                new String[]{String.valueOf(userId)});
        return rowsDeleted > 0;
    }
    
    private User cursorToUser(Cursor cursor) {
        User user = new User();
        user.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
        user.setName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME)));
        user.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL)));
        user.setPhone(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PHONE)));
        user.setPassword(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PASSWORD)));
        user.setRole(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROLE)));
        user.setSecurityQuestion(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SECURITY_QUESTION)));
        user.setSecurityAnswer(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SECURITY_ANSWER)));
        user.setCreatedAt(cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_CREATED_AT)));
        return user;
    }

    // ==================== COURSE CONTENT METHODS ====================

    public long insertCourseContent(CourseContent content) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_COURSE_NAME, content.getCourseName());
        values.put(COLUMN_TITLE, content.getTitle());
        values.put(COLUMN_DESCRIPTION, content.getDescription());
        values.put(COLUMN_FILE_PATH, content.getFilePath());
        values.put(COLUMN_FILE_URI, content.getFileUri());
        values.put(COLUMN_CONTENT_TYPE, content.getContentType());
        values.put(COLUMN_FILE_SIZE, content.getFileSize());
        values.put(COLUMN_UPLOADED_BY, content.getUploadedBy());
        values.put(COLUMN_UPLOADED_AT, System.currentTimeMillis());

        return db.insert(TABLE_COURSE_CONTENT, null, values);
    }

    public List<CourseContent> getContentByCourse(String courseName) {
        List<CourseContent> contents = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_COURSE_CONTENT, null,
                COLUMN_COURSE_NAME + "=?",
                new String[]{courseName}, null, null,
                COLUMN_UPLOADED_AT + " DESC");

        if (cursor.moveToFirst()) {
            do {
                contents.add(cursorToCourseContent(cursor));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return contents;
    }

    public List<CourseContent> getAllCourseContent() {
        List<CourseContent> contents = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_COURSE_CONTENT, null, null, null, null, null,
                COLUMN_UPLOADED_AT + " DESC");

        if (cursor.moveToFirst()) {
            do {
                contents.add(cursorToCourseContent(cursor));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return contents;
    }

    public List<CourseContent> getVideosByCourse(String courseName) {
        List<CourseContent> contents = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_COURSE_CONTENT, null,
                COLUMN_COURSE_NAME + "=? AND " + COLUMN_CONTENT_TYPE + "=?",
                new String[]{courseName, CourseContent.TYPE_VIDEO},
                null, null, COLUMN_UPLOADED_AT + " DESC");

        if (cursor.moveToFirst()) {
            do {
                contents.add(cursorToCourseContent(cursor));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return contents;
    }

    public List<CourseContent> getDocumentsByCourse(String courseName) {
        List<CourseContent> contents = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_COURSE_CONTENT, null,
                COLUMN_COURSE_NAME + "=? AND " + COLUMN_CONTENT_TYPE + "=?",
                new String[]{courseName, CourseContent.TYPE_DOCUMENT},
                null, null, COLUMN_UPLOADED_AT + " DESC");

        if (cursor.moveToFirst()) {
            do {
                contents.add(cursorToCourseContent(cursor));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return contents;
    }

    public boolean deleteCourseContent(int contentId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsDeleted = db.delete(TABLE_COURSE_CONTENT, COLUMN_ID + "=?",
                new String[]{String.valueOf(contentId)});
        return rowsDeleted > 0;
    }

    public int getContentCountByCourse(String courseName) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_COURSE_CONTENT +
                " WHERE " + COLUMN_COURSE_NAME + "=?", new String[]{courseName});

        int count = 0;
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }
        cursor.close();
        return count;
    }

    private CourseContent cursorToCourseContent(Cursor cursor) {
        CourseContent content = new CourseContent();
        content.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
        content.setCourseName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_COURSE_NAME)));
        content.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE)));
        content.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION)));
        content.setFilePath(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FILE_PATH)));
        content.setFileUri(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FILE_URI)));
        content.setContentType(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CONTENT_TYPE)));
        content.setFileSize(cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_FILE_SIZE)));
        content.setUploadedBy(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_UPLOADED_BY)));
        content.setUploadedAt(cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_UPLOADED_AT)));
        return content;
    }
}
