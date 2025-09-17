import java.io.IOException;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Mapper;

public class YearPriceMapper extends Mapper<LongWritable, Text, Text, FloatWritable> {
    public void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
        String[] fields = value.toString().split(",");
        if (fields.length >= 3) {
            String year = fields[2].trim();
            float price = Float.parseFloat(fields[1].trim());
            context.write(new Text(year), new FloatWritable(price));
        }
    }
}
