package mk.ukim.finki.wp.lab.service.impl;

import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.repository.impl.BookRepositoryImpl;
import mk.ukim.finki.wp.lab.service.BookService;
import org.springframework.stereotype.Service;

import javax.naming.directory.InvalidAttributesException;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {
    private final BookRepositoryImpl bookRepository;

    public BookServiceImpl(BookRepositoryImpl bookRepository){
        this.bookRepository = bookRepository;
    }

    @Override
    public List<Book> listAll() {
        return bookRepository.findAll();
    }

    @Override
    public List<Book> searchBooks(String text, Double rating) {
        if(text == null || text.isEmpty() || rating == null){
            throw new IllegalArgumentException();
        }
        return bookRepository.searchBooks(text,rating);
    }
    @Override
    public Book findById(Long id) {
        return bookRepository.findById(id);
    }

    @Override
    public Book save(Book book) {
        bookRepository.save(book);
        return book;
    }

    @Override
    public void deleteById(Long Id) {
        bookRepository.deleteById(Id);
    }
}
