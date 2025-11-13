package mk.ukim.finki.wp.lab.web.controller;

import jakarta.servlet.http.HttpServletRequest;
import mk.ukim.finki.wp.lab.service.BookReservationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequestMapping("/bookReservation")
public class BookReservationController {

    private final BookReservationService bookReservationService;

    public BookReservationController(BookReservationService bookReservationService) {
        this.bookReservationService = bookReservationService;
    }

    @PostMapping
    public String placeReservation(
            @RequestParam("selectedBook") String bookTitle,
            @RequestParam("readerName") String readerName,
            @RequestParam("readerAddress") String readerAddress,
            @RequestParam("numCopies") int numberOfCopies,
            HttpServletRequest request,
            Model model
    ) {
        bookReservationService.placeReservation(bookTitle, readerName, readerAddress, numberOfCopies);

        model.addAttribute("readerName", readerName);
        model.addAttribute("bookTitle", bookTitle);
        model.addAttribute("numberOfCopies", numberOfCopies);
        model.addAttribute("clientIp", request.getRemoteAddr());

        return "reservationConfirmation";
    }
}
