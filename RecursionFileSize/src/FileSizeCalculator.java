 import java.io.File;
    public class FileSizeCalculator {

        static long calculateSize(File directory) {

            long total = 0;

            // Base case: Check if it is a file
            if (directory.isFile()) {
                return directory.length() / 1024;
            }

            // Recursive case: Check all items inside directory
            File[] files = directory.listFiles();

            if (files != null) {
                for (File file : files) {
                    total = total + calculateSize(file);
                }
            }

            return total;
        }

        public static void main(String[] args) {

            // Give your directory path here
            File folder = new File("C:/Users/YourName/Desktop/project");

            long size = calculateSize(folder);

            System.out.println("Total Directory Size: " + size + " KB");
        }
}
