package edu.cs.utexas.HadoopEx;

import java.io.IOException;
import java.util.PriorityQueue;

import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;
import org.apache.log4j.Logger;


public class T2BMapper extends Mapper<Text, Text, Text, DoubleWritable> {

	private Logger logger = Logger.getLogger(T2BMapper.class);


	private PriorityQueue<WordAndDouble> pq;

	public void setup(Context context) {
		pq = new PriorityQueue<>();

	}

	/**
	 * Reads in results from the first job and filters the topk results
	 *
	 * @param key
	 * @param value a float value stored as a string
	 */
	public void map(Text key, Text value, Context context)
			throws IOException, InterruptedException {

        
        double ratio = Double.parseDouble(value.toString());


		pq.add(new WordAndDouble(new Text(key), new DoubleWritable(ratio)) );

		if (pq.size() > 3) {
			pq.poll();
		}
	}

	public void cleanup(Context context) throws IOException, InterruptedException {


		while (pq.size() > 0) {
			WordAndDouble wordAndDouble = pq.poll();
			context.write(wordAndDouble.getWord(), wordAndDouble.getValue());
			logger.info("Task1 PQ Status: " + pq.toString());
		}
	}

}