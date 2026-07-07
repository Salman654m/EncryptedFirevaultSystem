package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.File;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import dao.FileDAO;
import model.FileModel;
import util.AESUtil;

@SuppressWarnings("serial")
public class MainFrame extends JFrame {

    private JTextField txtFile;

    private JButton btnBrowse;
    private JButton btnEncrypt;
    private JButton btnDecrypt;
    private JButton btnDelete;
    private JButton btnRefresh;

    private JTable table;
    private DefaultTableModel model;

    private FileDAO dao = new FileDAO();

    public MainFrame() {

        setTitle("Secure File Vault");
        setSize(900,550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //======================
        // Top Panel
        //======================

        JPanel topPanel = new JPanel(new FlowLayout());

        topPanel.add(new JLabel("Selected File"));

        txtFile = new JTextField(40);
        topPanel.add(txtFile);

        btnBrowse = new JButton("Browse");
        topPanel.add(btnBrowse);

        btnEncrypt = new JButton("Encrypt & Save");
        topPanel.add(btnEncrypt);

        add(topPanel,BorderLayout.NORTH);

        //======================
        // Table
        //======================

        String columns[]={
                "ID",
                "Original File",
                "Encrypted File",
                "Path",
                "Size"
        };

        model = new DefaultTableModel(columns,0);

        table = new JTable(model);

        add(new JScrollPane(table),BorderLayout.CENTER);

        //======================
        // Bottom Panel
        //======================

        JPanel bottom = new JPanel();

        btnDecrypt = new JButton("Decrypt");

        btnDelete = new JButton("Delete");

        btnRefresh = new JButton("Refresh");

        bottom.add(btnDecrypt);
        bottom.add(btnDelete);
        bottom.add(btnRefresh);

        add(bottom,BorderLayout.SOUTH);

        //======================
        // Browse Button
        //======================

        btnBrowse.addActionListener(e->{

            JFileChooser chooser = new JFileChooser();

            int result = chooser.showOpenDialog(this);

            if(result==JFileChooser.APPROVE_OPTION){

                File file = chooser.getSelectedFile();

                txtFile.setText(file.getAbsolutePath());

            }

        });

        //======================
        // Encrypt Button
        //======================

        btnEncrypt.addActionListener(e->{

            try{

                if(txtFile.getText().trim().isEmpty()){

                    JOptionPane.showMessageDialog(this,
                            "Please select a file.");

                    return;

                }

                File inputFile = new File(txtFile.getText());

                if(!inputFile.exists()){

                    JOptionPane.showMessageDialog(this,
                            "File not found.");

                    return;

                }

                File uploads = new File("uploads");

                if(!uploads.exists()){

                    uploads.mkdir();

                }

                String encryptedName = inputFile.getName()+".enc";

                File outputFile =
                        new File(uploads,encryptedName);

                AESUtil.encryptFile(inputFile,outputFile);

                FileModel file = new FileModel();

                file.setOriginalName(inputFile.getName());

                file.setEncryptedName(encryptedName);

                file.setFilePath(outputFile.getAbsolutePath());

                file.setFileSize(outputFile.length());

                boolean saved = dao.saveFile(file);

                if(saved){

                    JOptionPane.showMessageDialog(this,
                            "Encryption Successful");

                    txtFile.setText("");

                    loadFiles();

                }
                else{

                    JOptionPane.showMessageDialog(this,
                            "Database Save Failed");

                }

            }catch(Exception ex){

                ex.printStackTrace();

                JOptionPane.showMessageDialog(this,
                        ex.getMessage());

            }

        });

        //======================
        // Refresh
        //======================

        btnRefresh.addActionListener(e->{

            loadFiles();

        });btnDecrypt.addActionListener(e -> {

            try {

                int row = table.getSelectedRow();

                if (row == -1) {
                    JOptionPane.showMessageDialog(this, "Select a file first");
                    return;
                }

                String encryptedPath = model.getValueAt(row, 3).toString();

                JFileChooser chooser = new JFileChooser();
                chooser.setDialogTitle("Choose Decrypt Location");

                int result = chooser.showSaveDialog(this);

                if (result == JFileChooser.APPROVE_OPTION) {

                    File outputFile = chooser.getSelectedFile();

                    File inputFile = new File(encryptedPath);

                    AESUtil.decryptFile(inputFile, outputFile);

                    JOptionPane.showMessageDialog(this, "File Decrypted Successfully");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }

        });
        btnDelete.addActionListener(e -> {

            try {

                int row = table.getSelectedRow();

                if (row == -1) {
                    JOptionPane.showMessageDialog(this, "Select a file first");
                    return;
                }

                int id = Integer.parseInt(model.getValueAt(row, 0).toString());
                String encryptedPath = model.getValueAt(row, 3).toString();

                // delete from DB
                boolean deleted = dao.deleteFile(id);

                if (deleted) {

                    // delete file from folder
                    File file = new File(encryptedPath);

                    if (file.exists()) {
                        file.delete();
                    }

                    JOptionPane.showMessageDialog(this, "Deleted Successfully");

                    loadFiles();

                } else {
                    JOptionPane.showMessageDialog(this, "Delete Failed");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }

        });

        // Load table initially
        loadFiles();

        setVisible(true);

    }

    //=========================
    // Load JTable
    //=========================

    private void loadFiles(){

        model.setRowCount(0);

        ArrayList<FileModel> list = dao.getAllFiles();

        for(FileModel file : list){

            Object row[] = {

                    file.getId(),
                    file.getOriginalName(),
                    file.getEncryptedName(),
                    file.getFilePath(),
                    file.getFileSize()

            };

            model.addRow(row);

        }

    }

}