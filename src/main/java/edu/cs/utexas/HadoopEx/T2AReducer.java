package edu.cs.utexas.HadoopEx;

import java.io.IOException;

import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

public class T2AReducer extends  Reducer<Text, PairIntWritable, Text, DoubleWritable> {

   public void reduce(Text text, Iterable<PairIntWritable> values, Context context)
           throws IOException, InterruptedException {
        //calculate delay ratio
    
        double numFlights = 0.0;
        double totalDelay = 0.0;

        for(PairIntWritable pair : values){
            totalDelay += (double)pair.getFirst();
            numFlights += (double)pair.getSecond();
        }

        double delayRatio = totalDelay / numFlights;
        context.write(text, new DoubleWritable(delayRatio));
   }
}