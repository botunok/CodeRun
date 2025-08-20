package tasks.MedianOutOfThre;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        String[] parts = (reader.readLine().split(" "));
        int a=Integer.parseInt(parts[0]);
        int b=Integer.parseInt(parts[1]);
        int c=Integer.parseInt(parts[2]);
        if (((a>=b)&(a<=c))||((a<=b)&(a>=c))){
            System.out.println(a);
        }else if (((b>=a)&(b<=c))||((b<=a)&(b>=c))){
            System.out.println(b);
        }else if (((c>=b)&(c<=a))||((c<=b)&(c>=a))){
            System.out.println(c);
        }


        reader.close();
        writer.close();
    }

}