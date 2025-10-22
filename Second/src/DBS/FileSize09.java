package DBS;

import java.io.File;

public class FileSize09 {
    public static void main(String[] args) {
        // Specify file paths
        String[] filePaths = {
            "/home/mustan/eclipse-workspace/Second/src/DBS/AddDigit28.java",
            "/home/mustan/eclipse-workspace/Second/src/DBS/EvenOdd13.java"
        };

        for (String path : filePaths) {
            File file = new File(path);

            if (file.exists()) {
                System.out.println(path + " : " + file.length() + " bytes");
            } else {
                System.out.println(path + " : File does not exist");
            }
        }
    }
}
