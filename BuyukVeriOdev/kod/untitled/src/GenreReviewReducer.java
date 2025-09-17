import java.io.IOException;
import java.util.*;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Reducer;

public class GenreReviewReducer extends Reducer<Text, IntWritable, Text, IntWritable> {
    public void reduce(Text key, Iterable<IntWritable> values, Context context) throws IOException, InterruptedException {
        int totalReviews = 0;
        for (IntWritable val : values) {
            totalReviews += val.get();
        }
        context.write(key, new IntWritable(totalReviews));
    }
}
