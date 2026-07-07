package dao;

import database.DatabaseConnection;
import model.FileModel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class FileDAO {

    // Save File Details
    public boolean saveFile(FileModel file) {

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "INSERT INTO files(original_name, encrypted_name, file_path, file_size) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, file.getOriginalName());
            ps.setString(2, file.getEncryptedName());
            ps.setString(3, file.getFilePath());
            ps.setLong(4, file.getFileSize());

            int rows = ps.executeUpdate();

            con.close();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }

    // Load All Files
    public ArrayList<FileModel> getAllFiles() {

        ArrayList<FileModel> list = new ArrayList<>();

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "SELECT * FROM files";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                FileModel file = new FileModel();

                file.setId(rs.getInt("id"));
                file.setOriginalName(rs.getString("original_name"));
                file.setEncryptedName(rs.getString("encrypted_name"));
                file.setFilePath(rs.getString("file_path"));
                file.setFileSize(rs.getLong("file_size"));

                list.add(file);

            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return list;

    }

    // Delete File
    public boolean deleteFile(int id) {

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "DELETE FROM files WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            con.close();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;

        }

    }

}