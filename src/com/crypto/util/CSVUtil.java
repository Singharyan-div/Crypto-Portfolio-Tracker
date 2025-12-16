package com.crypto.util;

import java.io.*;
import java.util.*;

public class CSVUtil {

    public static List<String[]> readCSV(String file) throws IOException {
        List<String[]> data = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(file));
        
        String line;
        while ((line = br.readLine()) != null) {
            data.add(line.split(","));
        }
        
        br.close();
        return data;
    }

    public static void writeLine(PrintWriter pw, String... fields) {
        pw.println(String.join(",", fields));
    }
}

