import java.io.IOException;
import java.util.*;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Reducer;

public class YearPartitionReducer extends Reducer<Text, IntWritable, Text, FloatWritable> {
    public void reduce(Text key, Iterable<IntWritable> values, Context context) throws IOException, InterruptedException {
        int totalReviews = 0;
        int count = 0;

        for (IntWritable val : values) {
            totalReviews += val.get();
            count++;
        }

        context.write(key, new FloatWritable((float) totalReviews / count));
    }
}
