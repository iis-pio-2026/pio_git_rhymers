package edu.kis.vh.nursery;

public class DefaultCountingOutRhymer {
    public static final int EMPTY_STACK_VALUE = -1;
    public static final int STACK_CAPACITY = 12;
    private final int[] numbers = new int[STACK_CAPACITY];

    // Stałe wyekstrahowane z literałów
    public static final int EMPTY_STACK_VALUE = -1;
    public static final int STACK_CAPACITY = 12;
    public static final int FULL_STACK_INDICATOR = STACK_CAPACITY - 1;

    // Atrybut final (niemutowalny referencyjnie)
    private final int[] numbers = new int[STACK_CAPACITY];

    public int total = EMPTY_STACK_VALUE;

    public int getTotal() {
        return total;
    }

    public void countIn(int in) {
        if (!isFull())
            numbers[++total] = in;
    }

    public boolean callCheck() {
        return total == EMPTY_STACK_VALUE;
    }

    public boolean isFull() {
        return total == FULL_STACK_INDICATOR;
    }

    protected int peek() {
        if (callCheck())
            return EMPTY_STACK_VALUE;
        return numbers[total];
    }

    public int countOut() {
        if (callCheck())
            return EMPTY_STACK_VALUE;
        return numbers[total--];
    }
}