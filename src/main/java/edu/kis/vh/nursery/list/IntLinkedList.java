package edu.kis.vh.nursery.list;

public class IntLinkedList {
    public static final int DEFAULT_VALUE = -1;

    Node last;
    int i;

    public void push(int i) {
        if (last == null)
            last = new Node(i);
        else {
            Node temp = new Node(i);
            last.setNext(temp);
            temp.setPrev(last);
            last = temp;
        }
    }

    public boolean isEmpty() {
        return last == null;
    }

    public boolean isFull() {
        return false;
    }

    public int top() {
        if (isEmpty())
            return DEFAULT_VALUE;
        return last.getValue();
    }

    public int pop() {
        if (isEmpty())
            return DEFAULT_VALUE;
        int ret = last.getValue();
        last = last.getPrev();
        return ret;
    }

}
