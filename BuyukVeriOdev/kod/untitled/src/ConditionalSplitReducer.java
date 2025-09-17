import java.io.IOException;
import java.util.*;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Reducer;

public class ConditionalSplitReducer extends Reducer<Text, Text, Text, Text> {
    public void reduce(Text key, Iterable<Text> values, Context context) throws IOException, InterruptedException {
        String bestBook = null;
        int maxReviews = -1;

        for (Text val : values) {
            String[] fields = val.toString().split(",");
            String bookName = fields[0];
            String genre = fields[1];
            int reviews = Integer.parseInt(fields[2]);
            float rating = Float.parseFloat(fields[3]);
            float price = Float.parseFloat(fields[4]);

            if (genre.equals("Fiction") && rating > 4.30 && price > 20) {
                if (reviews > maxReviews) {
                    maxReviews = reviews;
                    bestBook = bookName + "," + reviews + "," + rating + "," + price;
                }
            }
        }

        if (bestBook != null) {
            context.write(key, new Text(bestBook));
        } else {
            context.write(key, new Text("No suitable book found."));
        }
    }
}
