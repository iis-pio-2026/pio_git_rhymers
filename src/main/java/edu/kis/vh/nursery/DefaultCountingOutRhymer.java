package edu.kis.vh.nursery;

/**
 * Bazowa klasa wyliczankowa dzialajaca na zasadzie stosu.
 * Przechowuje liczby calkowite i udostepnia je w kolejnosci LIFO.
 */
public class DefaultCountingOutRhymer {

    private static final int CAPACITY = 12;
    private static final int EMPTY_INDEX = -1;
    private static final int FULL_INDEX = 11;

    private final int[] numbers = new int[CAPACITY];

    private int total = EMPTY_INDEX;

    /**
     * Zwraca indeks ostatnio dodanego elementu.
     *
     * @return aktualny indeks wierzcholka stosu
     */
    public int getTotal() {
        return total;
    }

    /**
     * Dodaje liczbe na wierzcholek stosu, jezeli stos nie jest pelny.
     *
     * @param in liczba do dodania
     */
    public void countIn(final int in) {
        if (!isFull())
            numbers[++total] = in;
    }

    /**
     * Sprawdza, czy stos jest pusty.
     *
     * @return true jezeli stos jest pusty, false w przeciwnym razie
     */
    public boolean callCheck() {
        return total == EMPTY_INDEX;
    }

    /**
     * Sprawdza, czy stos jest pelny.
     *
     * @return true jezeli stos jest pelny, false w przeciwnym razie
     */
    public boolean isFull() {
        return total == FULL_INDEX;
    }

    /**
     * Zwraca wartosc z wierzcholka stosu bez jej usuwania.
     *
     * @return wartosc z wierzcholka lub EMPTY_INDEX jezeli stos jest pusty
     */
    protected int peekaboo() {
        if (callCheck())
            return EMPTY_INDEX;
        return numbers[total];
    }

    /**
     * Zdejmuje i zwraca wartosc z wierzcholka stosu.
     *
     * @return zdjeta wartosc lub EMPTY_INDEX jezeli stos jest pusty
     */
    public int countOut() {
        if (callCheck())
            return EMPTY_INDEX;
        return numbers[total--];
    }

}
