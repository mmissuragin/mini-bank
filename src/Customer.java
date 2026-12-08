public class Customer {
    private String name;
    private String surname;

    public Customer(String name, String surname) {
        if (!name.isBlank()){
            this.name = name;
        }  else {
            this.name = "Unknown";
        }

        if (!surname.isBlank()){
            this.surname = surname;
        }  else {
            this.surname = "Unknown";
        }
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    @Override
    public String toString() {
        return name + " " + surname;
    }
}
