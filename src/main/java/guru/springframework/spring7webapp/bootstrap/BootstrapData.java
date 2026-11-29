package guru.springframework.spring7webapp.bootstrap;

import guru.springframework.spring7webapp.domain.Author;
import guru.springframework.spring7webapp.domain.Book;
import guru.springframework.spring7webapp.domain.Publisher;
import guru.springframework.spring7webapp.repositories.AuthorRepositories;
import guru.springframework.spring7webapp.repositories.BookRepositories;
import guru.springframework.spring7webapp.repositories.PublisherRepositories;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BootstrapData implements CommandLineRunner {

    private final AuthorRepositories authorRepositories;
    private final BookRepositories bookRepositories;
    private final PublisherRepositories publisherRepositories;

    public BootstrapData(AuthorRepositories authorRepositories, BookRepositories bookRepositories, PublisherRepositories publisherRepositories) {
        this.authorRepositories = authorRepositories;
        this.bookRepositories = bookRepositories;
        this.publisherRepositories = publisherRepositories;
    }

    @Override
    public void run(String... args) throws Exception {
        Author eric = new Author();
        eric.setFirstName("Eric");
        eric.setLastName("Evans");

        Book ddd = new Book();
        ddd.setTitle("Domain Driven Design");
        ddd.setIsbn("123456");

        Publisher noam =    new Publisher();
        noam.setPublisherName("Noam");
        noam.setAddress("myAddress");
        noam.setCity("myCity");
        noam.setState("myState");
        noam.setZipCode("myZipCode");

        Author ericSaved = authorRepositories.save(eric);
        Book dddSaved = bookRepositories.save(ddd);
        Publisher noamSaved = publisherRepositories.save(noam);

        ddd.setPublisher(noamSaved);

        authorRepositories.save(ericSaved);
        bookRepositories.save(dddSaved);

        ericSaved.getBooks().add(dddSaved);
        System.out.println("In Bootstrap");
        System.out.println("Author Count :" + authorRepositories.count());
        System.out.println("Book Count " + bookRepositories.count());
        System.out.println("Publisher Count " + publisherRepositories.count());

    }


}
