package model;

public class FileModel {

    private String originalName;
    private String encryptedName;
    private String filePath;
    private long fileSize;
    private int id;

    public FileModel() {
    }

    public FileModel(String originalName, String encryptedName,
                     String filePath, long fileSize) {

        this.originalName = originalName;
        this.encryptedName = encryptedName;
        this.filePath = filePath;
        this.fileSize = fileSize;
    }

    public String getOriginalName() {
        return originalName;
    }

    public void setOriginalName(String originalName) {
        this.originalName = originalName;
    }

    public String getEncryptedName() {
        return encryptedName;
    }

    public void setEncryptedName(String encryptedName) {
        this.encryptedName = encryptedName;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public long getFileSize() {
        return fileSize;
    }

    public void setFileSize(long fileSize) {
        this.fileSize = fileSize;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}