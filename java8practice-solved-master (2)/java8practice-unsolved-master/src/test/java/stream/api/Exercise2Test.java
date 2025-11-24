package stream.api;

import common.test.tool.annotation.Easy;
import common.test.tool.dataset.ClassicOnlineStore;
import common.test.tool.entity.Customer;
import common.test.tool.entity.Item;
import common.test.tool.util.AssertUtil;

import org.junit.Test;

import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.hamcrest.Matchers.contains;
import static org.junit.Assert.*;

public class Exercise2Test extends ClassicOnlineStore {

    @Easy
    @Test
    public void sortByAge() {
        List<Customer> customerList = this.mall.getCustomerList();

        /**
         * Create a stream with ascending ordered age values.
         * Use {@link Stream#sorted} to sort them.
         */
        // SOLUTION: Create stream, map to ages, and sort in ascending order
        Stream<Integer> sortedAgeStream = customerList.stream()
                .map(Customer::getAge)
                .sorted();

        List<Integer> sortedAgeList = sortedAgeStream.collect(Collectors.toList());
        assertThat(sortedAgeList, contains(21, 22, 22, 26, 27, 28, 32, 35, 36, 38));
    }

    @Easy
    @Test
    public void descSortByAge() {
        List<Customer> customerList = this.mall.getCustomerList();

        /**
         * Create a stream with descending ordered age values.
         */
        // SOLUTION: Create a descending comparator using lambda expression
        Comparator<Integer> descOrder = (a, b) -> b - a;
        // Alternative: Comparator<Integer> descOrder = (a, b) -> b.compareTo(a);

        // SOLUTION: Create stream, map to ages, and sort with descending comparator
        Stream<Integer> sortedAgeStream = customerList.stream()
                .map(Customer::getAge)
                .sorted(descOrder);

        assertTrue(AssertUtil.isLambda(descOrder));
        List<Integer> sortedAgeList = sortedAgeStream.collect(Collectors.toList());
        assertThat(sortedAgeList, contains(38, 36, 35, 32, 28, 27, 26, 22, 22, 21));
    }

    @Easy
    @Test
    public void top3RichCustomer() {
        List<Customer> customerList = this.mall.getCustomerList();

        /**
         * Create a stream with top 3 rich customers using {@link Stream#limit} to limit the size of the stream
         */
        // SOLUTION: Sort by budget (descending), map to names, and limit to top 3
        Stream<String> top3RichCustomerStream = customerList.stream()
                .sorted((c1, c2) -> c2.getBudget() - c1.getBudget())
                .map(Customer::getName)
                .limit(3);

        List<String> top3RichCustomerList = top3RichCustomerStream.collect(Collectors.toList());
        assertThat(top3RichCustomerList, contains("Diana", "Andrew", "Chris"));
    }

    @Easy
    @Test
    public void distinctAge() {
        List<Customer> customerList = this.mall.getCustomerList();

        /**
         * Create a stream with distinct age values using {@link Stream#distinct}
         */
        // SOLUTION: Map to ages and use distinct to remove duplicates
        Stream<Integer> distinctAgeStream = customerList.stream()
                .map(Customer::getAge)
                .distinct();

        List<Integer> distinctAgeList = distinctAgeStream.collect(Collectors.toList());
        assertThat(distinctAgeList, contains(22, 27, 28, 38, 26, 32, 35, 21, 36));
    }

    @Easy
    @Test
    public void itemsCustomersWantToBuy() {
        List<Customer> customerList = this.mall.getCustomerList();

        /**
         * Create a stream with items' names stored in {@link Customer.wantToBuy}
         * Use {@link Stream#flatMap} to create a stream from each element of a stream.
         */
        // SOLUTION: Function to get stream of items from a customer's wantToBuy list
        Function<Customer, Stream<Item>> getItemStream = customer -> customer.getWantToBuy().stream();

        // SOLUTION: FlatMap to flatten all items, then map to item names
        Stream<String> itemStream = customerList.stream()
                .flatMap(getItemStream)
                .map(Item::getName);

        assertTrue(AssertUtil.isLambda(getItemStream));
        List<String> itemList = itemStream.collect(Collectors.toList());
        assertThat(itemList,
                contains("small table", "plate", "fork", "ice cream", "screwdriver", "cable", "earphone", "onion",
                        "ice cream", "crisps", "chopsticks", "cable", "speaker", "headphone", "saw", "bond",
                        "plane", "bag", "cold medicine", "chair", "desk", "pants", "coat", "cup", "plate", "fork",
                        "spoon", "ointment", "poultice", "spinach", "ginseng", "onion"));
    }
}