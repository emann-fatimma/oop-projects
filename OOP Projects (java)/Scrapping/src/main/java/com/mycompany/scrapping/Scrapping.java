/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.scrapping;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;

public class Scrapping {

    public static void main(String[] args) {
         String url = "https://myshop.pk/laptops-desktops-computers/laptops";
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Scraped Data");
            Document document = Jsoup.connect(url).get();
            Elements elements = document.select("CSS_SELECTOR_FOR_YOUR_DATA");
            
            int rowNum = 0;
            for (Element element : elements) {
                Row row = sheet.createRow(rowNum++);
                
                // Select individual data points within each element
                String data1 = element.select("SELECTOR_FOR_DATA_1").text();
                String data2 = element.select("SELECTOR_FOR_DATA_2").text();
                row.createCell(0).setCellValue(data1);
                row.createCell(1).setCellValue(data2);
            }
            try (FileOutputStream outputStream = new FileOutputStream("scraped_data.xlsx")) {
                workbook.write(outputStream);
                System.out.println("Data scraped successfully and saved to Excel file.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
