package edu.cs.utexas.HadoopEx;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

import org.apache.hadoop.io.Writable;

public class PairIntWritable implements Writable {

    private int first;
    private int second;

    public PairIntWritable() {
    }

    public PairIntWritable(int first, int second) {
        this.first = first;
        this.second = second;
    }

    public int getFirst() {
        return first;
    }

    public int getSecond() {
        return second;
    }

    public void setFirst(int first) {
        this.first = first;
    }

    public void setSecond(int second) {
        this.second = second;
    }

    public void inc(int first, int second) {
        this.first += first;
        this.second += second;
    }

    public void inc(PairIntWritable pair) {
        this.first += pair.getFirst();
        this.second += pair.getSecond();
    }

    public String toString() {
        return first + "," + second;
    }

    @Override
    public void readFields(DataInput in) throws IOException {
        this.first = in.readInt();
        this.second = in.readInt();
    }

    @Override
    public void write(DataOutput out) throws IOException {
        out.writeInt(first);
        out.writeInt(second);
    }

}