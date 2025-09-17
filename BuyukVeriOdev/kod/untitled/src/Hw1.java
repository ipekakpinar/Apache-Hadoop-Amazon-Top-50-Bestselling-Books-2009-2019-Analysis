import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class Hw1 {
    public static void main(String[] args) throws Exception {
        if (args.length < 3) {
            System.err.println("Usage: Hw1 <operation> <input> <output>");
            System.exit(-1);
        }

        Configuration conf = new Configuration();
        Job job = Job.getInstance(conf, "Hadoop Assignment");

        job.setJarByClass(Hw1.class);

        switch (args[0]) {
            case "total-reviews":
                job.setMapperClass(GenreReviewMapper.class);
                job.setReducerClass(GenreReviewReducer.class);
                job.setOutputKeyClass(Text.class);
                job.setOutputValueClass(IntWritable.class);
                break;

            case "average-price":
                job.setMapperClass(YearPriceMapper.class);
                job.setReducerClass(YearPriceReducer.class);
                job.setOutputKeyClass(Text.class);
                job.setOutputValueClass(FloatWritable.class);
                break;

            case "user-rating":
                job.setMapperClass(YearGenreRatingMapper.class);
                job.setReducerClass(YearGenreRatingReducer.class);
                job.setOutputKeyClass(Text.class);
                job.setOutputValueClass(FloatWritable.class);
                break;

            case "popular-authors":
                job.setMapperClass(PopularAuthorMapper.class);
                job.setReducerClass(PopularAuthorReducer.class);
                job.setOutputKeyClass(Text.class);
                job.setOutputValueClass(Text.class);
                break;

            case "year-partition":
                job.setMapperClass(YearPartitionMapper.class);
                job.setReducerClass(YearPartitionReducer.class);
                job.setOutputKeyClass(Text.class);
                job.setOutputValueClass(FloatWritable.class);
                break;

            case "conditional-split":
                job.setMapperClass(ConditionalSplitMapper.class);
                job.setReducerClass(ConditionalSplitReducer.class);
                job.setOutputKeyClass(Text.class);
                job.setOutputValueClass(Text.class);
                break;

            default:
                System.err.println("Invalid operation: " + args[0]);
                System.exit(-1);
        }

        FileInputFormat.addInputPath(job, new Path(args[1]));
        FileOutputFormat.setOutputPath(job, new Path(args[2]));

        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}
