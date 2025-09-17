import java.io.IOException;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Mapper;

public class YearGenreRatingMapper extends Mapper<LongWritable, Text, Text, FloatWritable> {
    public void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
        String[] fields = value.toString().split(",");
        if (fields.length >= 6) {
            String yearGenre = fields[2].trim() + "," + fields[3].trim(); // Yıl ve Tür
            float rating = Float.parseFloat(fields[5].trim()); // Kullanıcı Puanı
            context.write(new Text(yearGenre), new FloatWritable(rating));
        }
    }
}
