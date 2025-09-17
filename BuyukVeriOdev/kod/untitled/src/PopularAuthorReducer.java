import java.io.IOException;
import java.util.*;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Reducer;

public class PopularAuthorReducer extends Reducer<Text, Text, Text, Text> {
    public void reduce(Text key, Iterable<Text> values, Context context) throws IOException, InterruptedException {
        PriorityQueue<String> topAuthors = new PriorityQueue<>((a, b) -> {
            int reviewsA = Integer.parseInt(a.split(":")[1]);
            int reviewsB = Integer.parseInt(b.split(":")[1]);
            return Integer.compare(reviewsA, reviewsB);
        });

        for (Text val : values) {
            topAuthors.add(val.toString());
            if (topAuthors.size() > 3) {
                topAuthors.poll();
            }
        }

        List<String> result = new ArrayList<>(topAuthors);
        Collections.sort(result, (a, b) -> Integer.compare(Integer.parseInt(b.split(":")[1]), Integer.parseInt(a.split(":")[1])));
        context.write(key, new Text(String.join(", ", result)));
    }
}
