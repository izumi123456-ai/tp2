import java.time.LocalDate;

public class Member {
    private final int id;
    private final String fullName;
    private final Email email;
    private final LocalDate registrationDate;

    public Member(int id, String fullName, Email email, LocalDate registrationDate) {
        if (fullName == null || email == null || registrationDate == null)
            throw new IllegalArgumentException("Champs obligatoires");
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.registrationDate = registrationDate;
    }

  
}

