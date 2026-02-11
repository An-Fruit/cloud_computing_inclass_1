package edu.cs.utexas.HadoopEx;

import java.io.IOException;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.conf.Configured;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.input.KeyValueTextInputFormat;
import org.apache.hadoop.mapreduce.lib.input.TextInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;
import org.apache.hadoop.mapreduce.lib.output.TextOutputFormat;
import org.apache.hadoop.util.Tool;
import org.apache.hadoop.util.ToolRunner;

public class T2Driver extends Configured implements Tool {
    /**
     * 
     * @param args
     * @throws Exception
     */

    public static void main(String[] args) throws Exception {
        int res = ToolRunner.run(new Configuration(), new T2Driver(), args);
        System.exit(res);
    }

    /**
     * 
     */
    public int run(String args[]) {
        try {

            // Task 2
            // T2 First MapReduce
            Configuration conf = new Configuration();

            Job groupAirline = new Job(conf, "T2A");
            groupAirline.setJarByClass(T2Driver.class);

            // specify a Mapper
            groupAirline.setMapperClass(T2AMapper.class);
            groupAirline.setCombinerClass(T2ACombiner.class);

            // specify a Reducer
            groupAirline.setReducerClass(T2AReducer.class);

            // specify output types
            groupAirline.setMapOutputKeyClass(Text.class);
            groupAirline.setMapOutputValueClass(PairIntWritable.class);
            groupAirline.setOutputKeyClass(Text.class);
            groupAirline.setOutputValueClass(DoubleWritable.class);

            // specify input and output directories
            FileInputFormat.addInputPath(groupAirline, new Path(args[0]));
            groupAirline.setInputFormatClass(TextInputFormat.class);

            FileOutputFormat.setOutputPath(groupAirline, new Path(args[1]));
            groupAirline.setOutputFormatClass(TextOutputFormat.class);

            if (!groupAirline.waitForCompletion(true)) {
                System.out.println("Task 2 First MapReduce failed");
                return 1;
            }


			Job job2 = new Job(conf, "TopK");
			job2.setJarByClass(T2Driver.class);

			// specify a Mapper
			job2.setMapperClass(T2BMapper.class);

			// specify a Reducer
			job2.setReducerClass(T2BReducer.class);

			// specify output types
			job2.setOutputKeyClass(Text.class);
			job2.setOutputValueClass(DoubleWritable.class);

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