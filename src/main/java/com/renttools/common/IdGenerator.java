package com.renttools.common;

/**
 * Gjeneron identifikues të thjeshtë me parashtesë, p.sh. R-1, R-2.
 */
public class IdGenerator {

    private final String prefix;
    private int counter = 0;

    public IdGenerator(String prefix) {
        this.prefix = prefix;
    }

    public synchronized String next() {
        counter++;
        return prefix + "-" + counter;
    }
}
