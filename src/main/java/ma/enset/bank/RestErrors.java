package ma.enset.bank;
import org.springframework.web.bind.annotation.*; import org.springframework.http.*; import java.util.NoSuchElementException;
@RestControllerAdvice public class RestErrors {
 @ExceptionHandler(NoSuchElementException.class) public ProblemDetail missing(NoSuchElementException e){return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND,e.getMessage());}
 @ExceptionHandler(IllegalArgumentException.class) public ProblemDetail invalid(IllegalArgumentException e){return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,e.getMessage());}
}
