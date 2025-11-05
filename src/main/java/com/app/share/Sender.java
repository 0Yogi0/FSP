package com.app.share;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.text.DecimalFormat;

@Service
public class Sender {

    @Value("${file.share.host}")
    private String host;

    @Value("${file.share.port}")
    private int port;

    public int getFileSize(File fileToSend){
        return 12;
    }

    public String getFileName(File fileToSend){
        return "name";
    }

    public int getFileLength(){
        return 12;
    }

    public void sendFile(String filePath) throws IOException {

        File fileToSend = new File(filePath);

        if(!fileToSend.exists() || fileToSend.isDirectory() || !fileToSend.isFile()){
            System.err.println("Invalid file path or a directory: "+filePath);
            return;
        }

        try(Socket socket = new Socket(host,port)){

            DataOutputStream dos = new DataOutputStream(new BufferedOutputStream(socket.getOutputStream()));

            //Send file metadata
            dos.writeUTF(fileToSend.getName());
            dos.writeLong(fileToSend.length());
            dos.flush();

            System.out.println("file Name and Size sent");

            try(BufferedInputStream bis = new BufferedInputStream(new FileInputStream(fileToSend))){
                final int BUFFER_SIZE = 4096;
                byte[] buffer = new byte[BUFFER_SIZE];
                int bytesRead;
                long totalSent = 0;

                while(-1 != (bytesRead = bis.read(buffer))){
                    dos.write(buffer,0,bytesRead);
                    totalSent += bytesRead;

                    double progress = (totalSent*100.0)/fileToSend.length();
                    System.out.printf("Progress: %.2f%%\r", progress);
                }
                dos.flush();
                System.out.println("\nFile transfer complete!");
             }


        } catch (IOException e) {
            System.err.println("Error sending file: "+e.getMessage());
        }

    }

    public long getFilesSizeBytes(String filePath){
        File file = new File(filePath);

        return file.exists() ? file.length() : 0;
    }

    public String formatFileSize(long bytes){
        if(bytes <= 0) return "0 B";
        final String[] units = new String[]{"B","KB","MB","GB","TB"};
        int digitGroups = (int) (Math.log10(bytes)/Math.log10(1024));
        return new DecimalFormat("#,##0.#").format(bytes/Math.pow(1024,digitGroups)) + " " + units[digitGroups];

    }




}
