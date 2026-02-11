package edu.cs.utexas.HadoopEx;

import java.io.IOException;

import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class T2AMapper extends Mapper<Object, Text, Text, PairIntWritable> {

	public void map(Object key, Text value, Context context) 
			throws IOException, InterruptedException {
		
        //<Airline, <Delay, NumFlights>>

        String[] line = value.toString().split(",");
		try{
			String airline = line[4];
			int delay = Integer.parseInt(line[11]);
			context.write(new Text(airline), new PairIntWritable(delay, 1));
		} catch(Exception e) {
			return;
		}
        
	}
}