import java.io.IOException;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Mapper;


public class GenreReviewMapper extends Mapper<LongWritable, Text, Text, IntWritable> {
    public void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
        String[] fields = value.toString().split(",");
        if (fields.length >= 5) { // En az 5 sütun olduğundan emin olun
            String genre = fields[3].trim(); // Tür (Genre)
            int reviews = Integer.parseInt(fields[4].trim()); // İnceleme sayısı (Reviews)
            context.write(new Text(genre), new IntWritable(reviews));
        }
    }
}
