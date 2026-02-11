package edu.cs.utexas.HadoopEx;

import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class T1AMapper extends Mapper<Object, Text, Text, IntWritable> {

	// Create a counter and initialize with 1
	// Create a hadoop text object to store words
	private Text word = new Text();

	public void map(Object key, Text value, Context context) 
			throws IOException, InterruptedException {
		
        String[] line = value.toString().split(",");
        String origin = line[7];
        context.write(new Text(origin), new IntWritable(1));
	}
}