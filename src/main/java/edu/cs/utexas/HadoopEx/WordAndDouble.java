package edu.cs.utexas.HadoopEx;


import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.Text;


public class WordAndDouble implements Comparable<WordAndDouble> {

        private final Text word;
        private final DoubleWritable value;

        public WordAndDouble(Text word, DoubleWritable value) {
            this.word = word;
            this.value = value;
        }

        public Text getWord() {
            return word;
        }

        public DoubleWritable getValue() {
            return value;
        }
    /**
     * Compares two sort data objects by their value.
     * @param other
     * @return 0 if equal, negative if this < other, positive if this > other
     */
        @Override
        public int compareTo(WordAndDouble other) {

            double diff = value.get() - other.value.get();
            if (diff > 0) {
                return 1;
            } else if (diff < 0) {
                return -1;
            }
            return 0;
        }


        public String toString(){

            return "("+word.toString() +" , "+ value.toString()+")";
        }
    }

