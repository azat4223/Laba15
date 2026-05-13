import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.io.*;

public class Main {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String s = scan.nextLine();
        Pattern pattern = Pattern.compile("\\b(\\d|\\d\\d|1\\d\\d|2[0-4]\\d|25[0-5])\\.(\\d|\\d\\d|1\\d\\d|2[0-4]\\d|25[0-5])\\.(\\d|\\d\\d|1\\d\\d|2[0-4]\\d|25[0-5])\\.(\\d|\\d\\d|1\\d\\d|2[0-4]\\d|25[0-5])\\b");
        Matcher matcher = pattern.matcher(s);
        String filename = "lab15.txt";
        File file = new File(filename);

        try {
            if (matcher.find()) {
                String ip = matcher.group();
                System.out.println("IP адрес найден: " + ip);
                if (file.createNewFile()) {
                    System.out.println("File created");
                } else {
                    System.out.println("File already exists");
                }
                try (FileWriter fw = new FileWriter(filename)) {
                    for (int i = 0; i < ip.length(); i++) {
                        fw.write(ip.charAt(i));
                    }
                } catch (IOException ex) {
                    ex.printStackTrace(System.out);
                }
            } else {
                System.out.println("IP адрес не найден");
                if (file.createNewFile()) {
                    System.out.println("File created");
                } else {
                    System.out.println("File already exists");
                }
                try (FileWriter fw = new FileWriter(filename)) {
                    fw.write("IP адрес не найден");

                } catch (IOException ex) {
                    ex.printStackTrace(System.out);
                }
            }
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }

    }
}
