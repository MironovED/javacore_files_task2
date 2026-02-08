import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class Main {

    public static void main(String[] args) {
        String pathDir = "C:\\Games\\savegames";
        String absolutPathZip = "C:\\Games\\savegames\\zip.zip";
        String path1 = "C:\\Games\\savegames\\save1.dat";
        String path2 = "C:\\Games\\savegames\\save2.dat";
        String path3 = "C:\\Games\\savegames\\save3.dat";

        // 1. Создать три экземпляра класса GameProgress.
        GameProgress game1 = new GameProgress(100, 100, 100, 100.00);
        GameProgress game2 = new GameProgress(200, 200, 200, 200.00);
        GameProgress game3 = new GameProgress(300, 300, 300, 300.00);

        // 2. Сохранить сериализованные объекты GameProgress в папку savegames из предыдущей задачи.
        saveGame(path1, game1);
        saveGame(path2, game2);
        saveGame(path3, game3);

        List<String> listPath = Arrays.asList(path1, path3, path2);
        // 3. Созданные файлы сохранений из папки savegames запаковать в один архив zip.
        zipFiles(absolutPathZip, listPath);

        // 4. Удалить файлы сохранений, лежащие вне архива.
        File dir = new File(pathDir);
        File[] list = dir.listFiles();

        for(int i = 0; i < list.length; i++) {
            if(!list[i].getName().contains("zip")) {
                list[i].delete();
            }
        }
    }

    public static void saveGame(String absolutPath, GameProgress gameProgress) {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(absolutPath))) {
            oos.writeObject(gameProgress);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void zipFiles(String absolutPathZip, List<String> saveGames) {
        try(ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(absolutPathZip))) {
            ZipEntry zipEntry;
            int count = 1;
            Iterator<String> it = saveGames.iterator();
            // нужно вытащить содержимое из FileInputStream
            while(it.hasNext()) {
                try(FileInputStream fis = new FileInputStream(it.next())) {
                    zipEntry = new ZipEntry("packed_save" + count + ".dat");
                    zos.putNextEntry(zipEntry);
                    count++;
                    // считываем содержимое из FileInputStream
                    byte[] buffer = new byte[fis.available()];
                    fis.read(buffer);
                    // кладем в архив
                    zos.write(buffer);
                    zos.closeEntry();
                } catch (FileNotFoundException e) {
                    System.out.println(e.getMessage());
                }
            }
        } catch (IOException e) {
            e.getMessage();
        }
    }
}