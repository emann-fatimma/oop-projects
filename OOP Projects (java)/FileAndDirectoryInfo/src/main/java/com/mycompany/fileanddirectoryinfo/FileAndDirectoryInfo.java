/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.fileanddirectoryinfo;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;
/**
 *
 * @author ooohhh
 */
public class FileAndDirectoryInfo {

    public static void main(String[] args) throws IOException {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter file or directory name: ");
        Path path=Paths.get(input.nextLine());
        if(Files.exists(path)){
            System.out.println("\n"+path.getFileName());
            System.out.println(Files.isDirectory(path) ?"Is directory" :"is not directory");
            System.out.println( path.isAbsolute() ?"Is absolute" :"is not absolute");
            System.out.println("Last Modified: " + Files.getLastModifiedTime(path));
            System.out.println("Size: " + Files.size(path));
            System.out.println("Path: "+path);
            System.out.println("Absolute Path: "+path.toAbsolutePath());
            if(Files.isDirectory(path)){
                System.out.println("Directory Contents");
                DirectoryStream<Path> stream=Files.newDirectoryStream(path);
                for(Path p:stream)
                    System.out.println(p.getFileName());
            }
            
            
        }
        else
            System.out.println(path+"does not exist");
    }
}
