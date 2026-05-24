public class Abiturient {
    private int id;
    private String surname;
    private String address;
    private String phone;
    private double averageScore;

    // Конструктор
    public Abiturient(int id, String surname, String address, String phone, double averageScore) {
        this.id = id;
        this.surname = surname;
        this.address = address;
        this.phone = phone;
        this.averageScore = averageScore;
    }

    // Геттери
    public int getId() { return id; }
    public String getSurname() { return surname; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public double getAverageScore() { return averageScore; }

    // Метод для виведення в табличному вигляді
    public void printInfo() {
        System.out.printf("%-5d %-15s %-25s %-15s %.2f%n", 
                id, surname, address, phone, averageScore);
    }
}