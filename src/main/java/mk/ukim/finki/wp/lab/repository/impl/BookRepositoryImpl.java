package mk.ukim.finki.wp.lab.repository.impl;

import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.repository.BookRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class BookRepositoryImpl implements BookRepository {
    @Override
    public List<Book> findAll() {
        return DataHolder.books;
    }

    @Override
    public List<Book> searchBooks(String text, Double rating) {
        return DataHolder.books.stream().filter(r -> r.getTitle().contains(text) && r.getAverageRating() >= rating).collect(Collectors.toList());
    }

    @Override
    public Book findById(Long id) {
        return DataHolder.books.stream().filter(r -> r.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public Book save(Book book) {
        DataHolder.books.removeIf(r -> r.getId().equals(book.getId()));
        DataHolder.books.add(book);
        return book;
    }

    @Override
    public void deleteById(Long id) {
        DataHolder.books.removeIf(r -> r.getId().equals(id));
    }
}
