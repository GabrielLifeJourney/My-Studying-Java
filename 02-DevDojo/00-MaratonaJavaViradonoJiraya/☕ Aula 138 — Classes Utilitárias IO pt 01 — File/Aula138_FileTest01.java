import java.io.File;
import java.io.IOException;
import java.time.Instant;
import java.time.ZoneId;

public class Aula138_FileTest01 {
    public static void main(String[] args) {
        File file = new File("D:\\IntelliJ\\My-Studying-Java\\02-DevDojo\\00-MaratonaJavaViradonoJiraya\\☕ Aula 138 — Classes Utilitárias IO pt 01 — File\\file.txt");
        try {
            boolean isCreated = file.createNewFile();
            System.out.println("Created " + isCreated);
            System.out.println("path " + file.getPath());
            System.out.println("path absolute " + file.getAbsolutePath());
            System.out.println("is directory " + file.isDirectory());
            System.out.println("is file " + file.isFile());
            System.out.println("is hidden " + file.isHidden());
            System.out.println("last modified " + Instant.ofEpochMilli(file.lastModified()).atZone(ZoneId.systemDefault()));

            boolean exists = file.exists();
            if (exists) {
                System.out.println("Deleted " + file.delete());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}