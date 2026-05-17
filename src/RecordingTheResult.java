import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class RecordingTheResult {
    public static void writeTheResultToFile(int[] getArr) throws IOException
    {
        FileWriter writer = new FileWriter("C:\\Users\\mi13scusi\\Documents\\randomNums.txt", true);
        writer.write("==========================\n");

        var currentDate = new Date();
        var formatDate = new SimpleDateFormat("dd.MM.yyyy в HH:mm:ss");
        String outDate = formatDate.format(currentDate);
        writer.write(outDate + "\n\n");

        writer.write("Результат: ");
        for (int delayArr : getArr)
            writer.write(delayArr + " ");
        writer.write("\n");
        writer.close();
    }
}
