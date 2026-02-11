package edu.cs.utexas.HadoopEx;

import java.io.IOException;

import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

public class T2ACombiner extends  Reducer<Text, PairIntWritable, Text, PairIntWritable> {

   public void reduce(Text text, Iterable<PairIntWritable> values, Context context)
           throws IOException, InterruptedException {
        //combine flights and delay
    
        int numFlights = 0;
        int totalDelay = 0;

        for(PairIntWritable pair : values){
            totalDelay += pair.getFirst();
            numFlights += pair.getSecond();
        }

        context.write(text, new PairIntWritable(totalDelay, numFlights));
   }
}