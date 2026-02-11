package edu.cs.utexas.HadoopEx;

import java.io.IOException;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.conf.Configured;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.input.KeyValueTextInputFormat;
import org.apache.hadoop.mapreduce.lib.input.TextInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;
import org.apache.hadoop.mapreduce.lib.output.TextOutputFormat;
import org.apache.hadoop.util.Tool;
import org.apache.hadoop.util.ToolRunner;

public class T1Driver extends Configured implements Tool {
    /**
     * 
     * @param args
     * @throws Exception
     */

    public static void main(String[] args) throws Exception {
        int res = ToolRunner.run(new Configuration(), new T1Driver(), args);
        System.exit(res);
    }

    /**
     * 
     */
    public int run(String args[]) {
        try {

            // Task 1
            // T1 First MapReduce
            Configuration conf = new Configuration();

            Job count = new Job(conf, "T1A");
            count.setJarByClass(T1Driver.class);

            // specify a Mapper
            count.setMapperClass(T1AMapper.class);
            count.setCombinerClass(T1ACombiner.class);

            // specify a Reducer
            count.setReducerClass(T1AReducer.class);

            // specify output types
            count.setMapOutputKeyClass(Text.class);
            count.setMapOutputValueClass(IntWritable.class);
            count.setOutputKeyClass(Text.class);
            count.setOutputValueClass(IntWritable.class);

            // specify input and output directories
            FileInputFormat.addInputPath(count, new Path(args[0]));
            count.setInputFormatClass(TextInputFormat.class);

            FileOutputFormat.setOutputPath(count, new Path(args[1]));
            count.setOutputFormatClass(TextOutputFormat.class);

            if (!count.waitForCompletion(true)) {
                System.out.println("Task 1 First MapReduce failed");
                return 1;
            }


			Job job2 = new Job(conf, "TopK");
			job2.setJarByClass(T1Driver.class);

			// specify a Mapper
			job2.setMapperClass(T1BMapper.class);

			// specify a Reducer
			job2.setReducerClass(T1BReducer.class);

			// specify output types
			job2.setOutputKeyClass(Text.class);
			job2.setOutputValueClass(IntWritable.class);

			// set the number of reducer to 1
			job2.setNumReduceTasks(1);

			// specify input and output directories
			FileInputFormat.addInputPath(job2, new Path(args[1]));
			job2.setInputFormatClass(KeyValueTextInputFormat.class);

			FileOutputFormat.setOutputPath(job2, new Path(args[2]));
			job2.setOutputFormatClass(TextOutputFormat.class);

			return (job2.waitForCompletion(true) ? 0 : 1);

        } catch (InterruptedException | ClassNotFoundException | IOException e) {
            System.err.println("Error during mapreduce job.");
            e.printStackTrace();
            return 2;
        }
    }
}