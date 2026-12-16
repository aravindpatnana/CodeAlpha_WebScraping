
package com.codealpha;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class WebScraper {

    public static void main(String[] args) {
        String url = "https://books.toscrape.com/";

        try {
            Document document = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0")
                    .timeout(15000)
                    .get();

            Elements books = document.select("article.product_pod");

            Path filePath = Path.of("books.csv");

            try (BufferedWriter writer = Files.newBufferedWriter(filePath)) {

                writer.write("Book Name,Price");
                writer.newLine();

                for (Element book : books) {
                    String title = book.select("h3 a").attr("title");
                    String price = book.select(".price_color").text();

                    writer.write("\"" + title.replace("\"", "\"\"") + "\",\"" + price + "\"");
                    writer.newLine();

                    System.out.println("Book Name: " + title);
                    System.out.println("Price: " + price);
                    System.out.println("------------------------------");
                }
            }

            System.out.println("Books found: " + books.size());
            System.out.println("CSV file saved at: " + filePath.toAbsolutePath());

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
