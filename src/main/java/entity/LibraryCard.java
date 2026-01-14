package entity;

import jakarta.persistence.*;

@Entity
@Table(name = "library_cards")
public class LibraryCard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String cardNumber;

    @OneToOne
    @JoinColumn(name = "reader_id")
    private Reader reader;

    public LibraryCard() {}

    public LibraryCard(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCardNumber() { return cardNumber; }
    public void setCardNumber(String cardNumber) { this.cardNumber = cardNumber; }

    public Reader getReader() { return reader; }
    public void setReader(Reader reader) { this.reader = reader; }
}
