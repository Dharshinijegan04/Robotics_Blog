package com.example.blog.Utils;


import java.text.SimpleDateFormat;
import java.util.Date;

public class ThymeleafDateUtils {

    public String format(Date date, String pattern) {
        return new SimpleDateFormat(pattern).format(date);
    }
}
