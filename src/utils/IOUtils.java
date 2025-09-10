package utils;

import java.util.Scanner;

public class IOUtils {
    public static int scanInt(Scanner scan){
        var value = scan.nextInt();
        scan.nextLine();
        return value;
    }
}
