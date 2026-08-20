package com;

//convert int to romman
import java.io.*;
import java.net.URL;
import java.net.URLConnection;

public class NewMain {

    public static void main(String[] args) {
    }
    public static void sendToTelegram() {
        String urlString = "https://api.telegram.org/bot%s/sendMessage?chat_id=%s&text=%s";

        //Add Telegram token (given Token is fake)
        String apiToken = "1590692109:AAHLtQuoySg3LjoG_ccviw0ToB-2kDbzD5Y";
      
        //Add chatId (given chatId is fake)
        String chatId = "-210987654";
        String text = "Hello world!";

        urlString = String.format(urlString, apiToken, chatId, text);

        try {
            URL url = new URL(urlString);
            URLConnection conn = url.openConnection();
            InputStream is = new BufferedInputStream(conn.getInputStream());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
