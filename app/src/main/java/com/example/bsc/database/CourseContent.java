package com.example.bsc.database;

public class CourseContent {
    public static final String TYPE_VIDEO = "video";
    public static final String TYPE_DOCUMENT = "document";
    
    private int id;
    private String courseName;
    private String title;
    private String description;
    private String filePath;
    private String fileUri;
    private String contentType;
    private long fileSize;
    private String uploadedBy;
    private long uploadedAt;

    public CourseContent() {
    }

    public CourseContent(String courseName, String title, String description, 
                         String filePath, String fileUri, String contentType, 
                         String uploadedBy) {
        this.courseName = courseName;
        this.title = title;
        this.description = description;
        this.filePath = filePath;
        this.fileUri = fileUri;
        this.contentType = contentType;
        this.uploadedBy = uploadedBy;
        this.uploadedAt = System.currentTimeMillis();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getFileUri() {
        return fileUri;
    }

    public void setFileUri(String fileUri) {
        this.fileUri = fileUri;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public long getFileSize() {
        return fileSize;
    }

    public void setFileSize(long fileSize) {
        this.fileSize = fileSize;
    }

    public String getUploadedBy() {
        return uploadedBy;
    }

    public void setUploadedBy(String uploadedBy) {
        this.uploadedBy = uploadedBy;
    }

    public long getUploadedAt() {
        return uploadedAt;
    }

    public void setUploadedAt(long uploadedAt) {
        this.uploadedAt = uploadedAt;
    }

    public boolean isVideo() {
        return TYPE_VIDEO.equals(contentType);
    }

    public boolean isDocument() {
        return TYPE_DOCUMENT.equals(contentType);
    }
}
