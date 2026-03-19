package edu.kis.vh.nursery;

public class DefaultCountingOutRhymer {
    public static final int EMPTY_STACK_VALUE = -1;
    public static final int STACK_CAPACITY = 12;
    private final int[] numbers = new int[STACK_CAPACITY];

<<<<<<< HEAD
    public static final int EMPTY_STACK_VALUE = -1;
    public static final int STACK_CAPACITY = 12;
    private final int[] numbers = new int[STACK_CAPACITY];

    public int total = EMPTY_STACK_VALUE;
=======
    public int total = EMPTY_STACK_VALUE ;
>>>>>>> 4c65e8b582af7b55e6a9bb3d175d4e372e5b69a6

    public void countIn(int in) {
        if (!isFull())
            numbers[++total] = in;
    }

    public boolean callCheck() {
<<<<<<< HEAD
        return total == EMPTY_STACK_VALUE;
=======
        return total == EMPTY_STACK_VALUE ;
>>>>>>> 4c65e8b582af7b55e6a9bb3d175d4e372e5b69a6
    }

    public boolean isFull() {
        return total == STACK_CAPACITY-1;
    }

    protected int peek() {
        if (callCheck())
            return EMPTY_STACK_VALUE ;
        return numbers[total];
    }

    public int countOut() {
        if (callCheck())
            return EMPTY_STACK_VALUE ;
        return numbers[total--];
    }

}
