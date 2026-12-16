import java.util.Objects;

public class Contact {
    private String name;
    private String phone;
    private String city;

    public Contact(String contactName, String contactPhone, String contactCity) {
        if (contactName == null || contactName.trim().isEmpty()) {
            throw new IllegalArgumentException;
        }
        if (!isValidPhone(contactPhone)) {
            throw new IllegalArgumentException;
        }
        if (contactCity == null || contactCity.trim().isEmpty()) {
            throw new IllegalArgumentException;
        }

        name = contactName.trim();
        phone = contactPhone.trim();
        city = contactCity.trim();
    }

    private boolean isValidPhone(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.length() != 10 || phoneNumber.charAt(0) != '5') {
            return false;
        }
        for (int index = 0; index < phoneNumber.length(); index++) {
            if (!Character.isDigit(phoneNumber.charAt(index))) {
                return false;
            }
        }
        return true;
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
    public boolean equals(Object otherObject) {
        if (this == otherObject) {
            return true;
        }
        if (!(otherObject instanceof Contact)) {
            return false;
        }
        Contact otherContact = (Contact) otherObject;
        return Objects.equals(phone, otherContact.phone);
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
