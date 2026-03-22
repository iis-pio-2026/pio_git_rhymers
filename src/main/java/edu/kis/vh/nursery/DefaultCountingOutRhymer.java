package edu.kis.vh.nursery;

public class DefaultCountingOutRhymer {

    public static final int SIZE = 12;
    public static final int EMPTY = -1;
    private int[] numbers = new int[SIZE];

    protected int total = EMPTY;

    public void countIn(int in) {
        if (!isFull())
            numbers[++total] = in;
    }

    public boolean checkCall() {
        return total == EMPTY;
    }

    public boolean isFull() {
        return total == SIZE - 1;
    }

    protected int peekaboo() {
        if (checkCall())
            return EMPTY;
        return numbers[total];
    }

    public int countOut() {
        if (checkCall())
            return EMPTY;
        return numbers[total--];
    }

}
