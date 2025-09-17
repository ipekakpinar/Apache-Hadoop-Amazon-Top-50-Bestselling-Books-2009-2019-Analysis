import java.io.IOException;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Mapper;

public class YearPartitionMapper extends Mapper<LongWritable, Text, Text, IntWritable> {
    public void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
        String[] fields = value.toString().split(",");
        if (fields.length >= 5) {
            int year = Integer.parseInt(fields[3].trim()); // Yıl
            String genre = fields[4].trim(); // Tür
            int reviews = Integer.parseInt(fields[5].trim()); // İnceleme

            String yearGroup;
            if (year >= 2009 && year <= 2012) {
                yearGroup = "2009-2012";
            } else if (year >= 2013 && year <= 2016) {
                yearGroup = "2013-2016";
            } else {
                yearGroup = "2017-2019";
            }

            context.write(new Text(yearGroup + "," + genre), new IntWritable(reviews));
        }
    }
}
