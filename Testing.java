import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class Testing {

    @Test
    @DisplayName("STUDENT TEST - Case #1")
    public void firstTestCase() {
        
        List<Region> result = new ArrayList<>();

        result.add(new Region("Region #1", 500, 200));
        result.add(new Region("Region #2", 300, 800));
        result.add(new Region("Region #3", 200, 400));
        result.add(new Region("Region #4", 700, 200));
        result.add(new Region("Region #5", 400, 500));
        double budget = 1000;

        Allocation allocation = Client.allocateRelief(budget, result);

        Set<Region> test = new HashSet<>();
        test.add(new Region("Region #1", 500, 200));
        test.add(new Region("Region #4", 700, 200));
        test.add(new Region("Region #5", 400, 500));

        assertEquals(test, allocation.getRegions());
    }

    @Test
    @DisplayName("STUDENT TEST - Case #2")
    public void secondTestCase() {
        

        List<Region> result = new ArrayList<>();

        result.add(new Region("Region #1", 442, 410));
        result.add(new Region("Region #2", 525, 500));
        result.add(new Region("Region #3", 511, 490));
        result.add(new Region("Region #4", 593, 590));
        result.add(new Region("Region #5", 546, 550));
        result.add(new Region("Region #6", 564, 570));
        result.add(new Region("Region #7", 617, 600));
        
        double budget = 1700;

        Allocation allocation = Client.allocateRelief(budget, result);


        Set<Region> test = new HashSet<>();
        test.add(new Region("Region #2", 525, 500));
        test.add(new Region("Region #4", 593, 590));
        test.add(new Region("Region #7", 617, 600));

        assertEquals(test, allocation.getRegions());

    }

    @Test
    @DisplayName("STUDENT TEST - Case #3")
    public void thirdTestCase() {
        

        List<Region> result = new ArrayList<>();

        result.add(new Region("Region #1", 600, 800));
        result.add(new Region("Region #2", 450, 200));
        result.add(new Region("Region #3", 100, 1000));
        result.add(new Region("Region #4", 100, 300));
        result.add(new Region("Region #5", 350, 800));
        result.add(new Region("Region #6", 500, 600));
        result.add(new Region("Region #7", 85, 100));

        double budget = 4000;

        Allocation allocation = Client.allocateRelief(budget, result);

        Set<Region> test = new HashSet<>();

        test.add(new Region("Region #1", 600, 800));
        test.add(new Region("Region #2", 450, 200));
        test.add(new Region("Region #3", 100, 1000));
        test.add(new Region("Region #4", 100, 300));
        test.add(new Region("Region #5", 350, 800));
        test.add(new Region("Region #6", 500, 600));
        test.add(new Region("Region #7", 85, 100));


        assertEquals(test, allocation.getRegions());
        assertEquals(200, (budget - allocation.totalCost()));


    }

    @Test
    @DisplayName("STUDENT TEST - Case #4")
    public void fourthTestCase() {
        
        List<Region> result = new ArrayList<>();

        result.add(new Region("Region #1", 600, 300));
        result.add(new Region("Region #2", 600, 1000));
        result.add(new Region("Region #3", 300, 500));
        result.add(new Region("Region #4", 300, 600));
        result.add(new Region("Region #5", 400, 500));

        double budget = 1300;

        Allocation allocation = Client.allocateRelief(budget, result);

        Set<Region> test = new HashSet<>();

        test.add(new Region("Region #1", 600, 300));
        test.add(new Region("Region #3", 300, 500));
        test.add(new Region("Region #5", 400, 500));

        assertEquals(test, allocation.getRegions());
        assertEquals(0, budget - allocation.totalCost());
       
    }



    /**
    * Manually creates a simple list of regions to represent a known scenario.
    * @return A simple list of regions
    */
    

}
