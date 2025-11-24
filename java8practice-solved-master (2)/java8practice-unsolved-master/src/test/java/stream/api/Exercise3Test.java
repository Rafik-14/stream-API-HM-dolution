package stream.api;

import common.test.tool.annotation.Easy;
import common.test.tool.dataset.ClassicOnlineStore;
import common.test.tool.entity.Customer;

import org.junit.Test;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import static org.hamcrest.Matchers.is;
import static org.junit.Assert.*;

public class Exercise3Test extends ClassicOnlineStore {

    @Easy
    @Test
    public void howManyItemsWanted() {
        List<Customer> customerList = this.mall.getCustomerList();

        /**
         * Count how many items there are in {@link Customer.wantToBuy} using {@link Stream#count}
         */
        // SOLUTION: FlatMap all items from all customers and count them
        long sum = customerList.stream()
                .flatMap(customer -> customer.getWantToBuy().stream())
                .count();

        assertThat(sum, is(32L));
    }

    @Easy
    @Test
    public void richestCustomer() {
        List<Customer> customerList = this.mall.getCustomerList();

        /**
         * Find the richest customer's budget by using {@link Stream#max} and {@link Comparator#naturalOrder}
         * Don't use {@link Stream#sorted}
         */
        // SOLUTION: Use Comparator.naturalOrder() for natural ordering
        Comparator<Integer> comparator = Comparator.naturalOrder();

        // SOLUTION: Map to budgets and find the maximum using the comparator
        Optional<Integer> richestCustomer = customerList.stream()
                .map(Customer::getBudget)
                .max(comparator);

        assertThat(comparator.getClass().getSimpleName(), is("NaturalOrderComparator"));
        assertThat(richestCustomer.get(), is(12000));
    }

    @Easy
    @Test
    public void youngestCustomer() {
        List<Customer> customerList = this.mall.getCustomerList();

        /**
         * Find the youngest customer by using {@link Stream#min}
         * Don't use {@link Stream#sorted}
         */
        // SOLUTION: Compare customers by age using lambda expression
        Comparator<Customer> comparator = (c1, c2) -> c1.getAge() - c2.getAge();
        // Alternative: Comparator<Customer> comparator = Comparator.comparing(Customer::getAge);

        // SOLUTION: Find the minimum (youngest) customer using the comparator
        Optional<Customer> youngestCustomer = customerList.stream()
                .min(comparator);

        assertThat(youngestCustomer.get(), is(customerList.get(8)));
    }
}