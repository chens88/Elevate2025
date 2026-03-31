package Hotel_Project;

import java.util.Objects;

public class Customer {
    private String firstName;
    private String lastName;
    private int customerId;
    private double discount;

    public Customer(String firstName, String lastName, int customerId, double discount) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.customerId = customerId;
        this.discount = discount;
    }

    public Customer(String firstName, String lastName, int customerId) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.customerId = customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getCustomerId() {
        return customerId;
    }


    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        discount *= 0.01;
        this.discount += discount;
        if (this.discount > 0.20){
            this.discount = 0.20;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Customer customer = (Customer) o;
        return customerId == customer.customerId && Double.compare(discount, customer.discount) == 0 && Objects.equals(firstName, customer.firstName) && Objects.equals(lastName, customer.lastName);
    }

    @Override
    public String toString() {
        return "Customer{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", customerId=" + customerId +
                '}';
    }
}
