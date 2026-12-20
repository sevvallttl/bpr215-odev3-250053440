import java.util.Objects;

public class Contact {
    private String name;
    private String phone;
    private String city;

    public Contact(String name, String phone, String city) {
        if (name == null || name.trim().isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        String trimmedName = name.trim();

        if (phone == null) {
            throw new IllegalArgumentException("Phone number cannot be null.");
        }
        String trimmedPhone = phone.trim();
        if (trimmedPhone.length() != 10 || !trimmedPhone.startsWith("5")) {
            throw new IllegalArgumentException("Phone number must be 10 digits and start with 5.");
        }
        for (int index = 0; index < trimmedPhone.length(); index++) {
            if (!Character.isDigit(trimmedPhone.charAt(index))) {
                throw new IllegalArgumentException("Phone number must contain only digits.");
            }
        }

        this.name = trimmedName;
        this.phone = trimmedPhone;
        this.city = (city == null) ? "" : city.trim();
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getCity() {
        return city;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Contact)) {
            return false;
        }
        Contact otherContact = (Contact) other;
        return Objects.equals(this.phone, otherContact.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(phone);
    }

    @Override
    public String toString() {
        return name + " " + phone + " (" + city + ")";
    }
}