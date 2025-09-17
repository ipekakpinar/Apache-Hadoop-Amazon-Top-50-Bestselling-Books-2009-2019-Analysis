import java.io.IOException;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Mapper;

public class PopularAuthorMapper extends Mapper<LongWritable, Text, Text, Text> {
    public void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
        String[] fields = value.toString().split(",");
        if (fields.length >= 5) {
            String genre = fields[3].trim(); // Tür
            String author = fields[2].trim(); // Yazar
            int reviews = Integer.parseInt(fields[4].trim()); // İnceleme sayısı
            context.write(new Text(genre), new Text(author + ":" + reviews));
        }
    }
}
