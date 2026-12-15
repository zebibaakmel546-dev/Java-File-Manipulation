
package com.mycompany.fil_emanpulation;

import java.io.*;

public class File_manipulation {

    public static void main(String[] args) throws IOException {

        try ( // STEP 1: Create a file and write data
        // FileOutputStream is used to write bytes into a file
                OutputStream fout = new FileOutputStream("myfile.txt")) {
            String message = "Hello! Welcome to Java File Handling.";
            // Convert String into byte array
            byte[] data = message.getBytes();
            // Write byte array into the file
            fout.write(data);
            // Close the output stream
        }

        System.out.println("Text written successfully!");

        try ( // STEP 2: Read data from the same file
        // FileInputStream is used to read bytes from a file
                InputStream fin = new FileInputStream("myfile.txt")) {
            int c;
            // Read one byte at a time until the end of file
            while ((c = fin.read()) != -1) {
                // Convert byte into character and display it
                System.out.print((char) c);
            }
            // Close the input stream
        }
    }
}
