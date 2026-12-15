package com.renttools.common;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Periudha nga data e fillimit deri te data e mbarimit (të dyja përfshihen).
 */
public record DateRange(LocalDate start, LocalDate end) {

    public DateRange {
        if (start == null || end == null) {
            throw new BusinessException("Datat e periudhës janë të detyrueshme.");
        }
        if (end.isBefore(start)) {
            throw new BusinessException("Data e mbarimit nuk mund të jetë para datës së fillimit.");
        }
    }

    public boolean overlaps(DateRange other) {
        return !start.isAfter(other.end) && !end.isBefore(other.start);
    }

    public long days() {
        return ChronoUnit.DAYS.between(start, end) + 1;
    }

    @Override
    public String toString() {
        return start + " – " + end;
    }
}
