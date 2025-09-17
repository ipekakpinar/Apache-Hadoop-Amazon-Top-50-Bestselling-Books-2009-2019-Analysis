import java.io.IOException;
import java.util.*;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Reducer;

public class YearGenreRatingReducer extends Reducer<Text, FloatWritable, Text, FloatWritable> {
    public void reduce(Text key, Iterable<FloatWritable> values, Context context) throws IOException, InterruptedException {
        float total = 0;
        int count = 0;
        for (FloatWritable val : values) {
            total += val.get();
            count++;
        }
        context.write(key, new FloatWritable(total / count));
    }
}
