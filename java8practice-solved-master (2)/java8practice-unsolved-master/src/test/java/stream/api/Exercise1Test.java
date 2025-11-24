package stream.api;

import common.test.tool.annotation.Easy;
import common.test.tool.dataset.ClassicOnlineStore;
import common.test.tool.entity.Customer;
import common.test.tool.util.AssertUtil;

import org.junit.Test;

import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.hasSize;
import static org.junit.Assert.*;

public class Exercise1Test extends ClassicOnlineStore {

    @Easy
    @Test
    public void findRichCustomers() {
        List<Customer> customerList = this.mall.getCustomerList();

        /**
         * Create a {@link Stream} from customerList only including customer who has more budget than 10000.
         * Use lambda expression for Predicate and {@link Stream#filter} for filtering.
         */
        // SOLUTION: Create a Predicate using lambda expression to check if budget > 10000
        Predicate<Customer> richCustomerCondition = customer -> customer.getBudget() > 10000;

        // SOLUTION: Create a stream from customerList and filter using the predicate
        Stream<Customer> richCustomerStream = customerList.stream()
                .filter(richCustomerCondition);

        assertTrue("Solution for Predicate should be lambda expression", AssertUtil.isLambda(richCustomerCondition));

        // SOLUTION: Collect the filtered stream into a list
        List<Customer> richCustomer = richCustomerStream.collect(Collectors.toList());

        assertThat(richCustomer, hasSize(2));
        assertThat(richCustomer, contains(customerList.get(3), customerList.get(7)));
    }

    @Easy
    @Test
    public void howOldAreTheCustomers() {
        List<Customer> customerList = this.mall.getCustomerList();

        /**
         * Create a {@link Stream} from customerList with age values.
         * Use method reference(best) or lambda expression(okay) for creating {@link Function} which will
         * convert {@link Customer} to {@link Integer}, and then apply it by using {@link Stream#map}.
         */
        // SOLUTION: Create a Function using method reference to get age from Customer
        // Method reference is preferred: Customer::getAge
        Function<Customer, Integer> getAgeFunction = Customer::getAge;

        // Alternative with lambda expression (also acceptable):
        // Function<Customer, Integer> getAgeFunction = customer -> customer.getAge();

        // SOLUTION: Create a stream and map customers to their ages
        Stream<Integer> ageStream = customerList.stream()
                .map(getAgeFunction);

        assertTrue(AssertUtil.isLambda(getAgeFunction));
        List<Integer> ages = ageStream.collect(Collectors.toList());
        assertThat(ages, hasSize(10));
        assertThat(ages, contains(22, 27, 28, 38, 26, 22, 32, 35, 21, 36));
    }
}