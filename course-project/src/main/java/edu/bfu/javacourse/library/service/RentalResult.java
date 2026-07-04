package edu.bfu.javacourse.library.service;

import edu.bfu.javacourse.library.model.Book;
import java.math.BigDecimal;

public record RentalResult(Book book, BigDecimal remainingDeposit) {
}
