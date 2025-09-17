import java.io.IOException;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Mapper;

public class ConditionalSplitMapper extends Mapper<LongWritable, Text, Text, Text> {
    public void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
        String[] fields = value.toString().split(",");
        if (fields.length >= 6) {
            int year = Integer.parseInt(fields[2].trim());
            String genre = fields[3].trim();
            String bookName = fields[0].trim();
            int reviews = Integer.parseInt(fields[4].trim());
            float rating = Float.parseFloat(fields[5].trim());
            float price = Float.parseFloat(fields[1].trim());

            String yearGroup;
            if (year >= 2009 && year <= 2012) {
                yearGroup = "2009-2012";
            } else if (year >= 2013 && year <= 2016) {
                yearGroup = "2013-2016";
            } else {
                yearGroup = "2017-2019";
            }

            context.write(new Text(yearGroup), new Text(bookName + "," + genre + "," + reviews + "," + rating + "," + price));
        }
    }
}
