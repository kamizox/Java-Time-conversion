import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

class Result {

    /*
     * Complete the 'timeConversion' function below.
     *
     * The function is expected to return a STRING.
     * The function accepts STRING s as parameter.
     */

 public static String timeConversion(String s) {
        
        String hhs = s.substring(0,2);
        int hhi = Integer.parseInt(hhs);
        String mm = s.substring(3,5);
        String ss = s.substring(6,8);
        String AmPm = s.substring(8,10);
        if(AmPm.equalsIgnoreCase("am"))
        {
             hhi = hhi%12;
        }else{
            hhi = (hhi%12)+12;
        }
        String hh = String.format("%02d", hhi);
        String time = hh+":"+mm+":"+ss;
        
        return time;

    }

}

public class Solution {
    public static void main(String[] args) throws IOException {

        String  m = Result.timeConversion("07:05:45PM");
        System.out.println("Time"+m);
    }
}
