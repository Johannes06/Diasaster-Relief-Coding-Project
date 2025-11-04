import java.util.*;

// A client class for creating scenarios (list of regions) and allocating relief to said regions.
public class Client {
    private static final Random RAND = new Random();

    public static void main(String[] args) throws Exception {
        // List<Region> scenario = createRandomScenario(10, 10, 100, 1000, 100000);
        List<Region> scenario = createSimpleScenario();
        System.out.println(scenario);
        
        double budget = 1700;
        Allocation allocation = allocateRelief(budget, scenario);
        printResult(allocation, budget);
    }

    public static Allocation allocateRelief(double budget, List<Region> sites) {
        // TODO: implement your method here
        if (sites == null) {
            throw new IllegalArgumentException("Sites cannot be null");
        }
        int regionsLeft = sites.size();

        return allocateRelief(budget, sites, new Allocation(), regionsLeft);

    }

    private static Allocation allocateRelief(double budget, List<Region> sites, Allocation soFar, int regionsLeft) {
        // region soFar
        // base case is when budget is 0
        
        if (budget <= 0 || regionsLeft == 0) {
           
            return soFar;
        } 

        // if not 0 choose from one of the regions 
        // if money left over add region
        Allocation best = soFar; 
        // choose
        for (int i = 0; i < sites.size(); i++) {
            // move check budget up here if site can be added remove it from regions, if not go to next index in loop
            if (budget >= sites.get(i).getCost() ) { // ask if I need second chech
                Region curr = sites.get(i);
                sites.remove(i); 

                Allocation soFar2 = soFar.withRegion(curr);
                
                
                Allocation result = allocateRelief(budget - curr.getCost(), sites, soFar2, regionsLeft - 1);

                // put check in to make sure result isn't null
                
                    // lower avg cost is better
                  if( result != null && best.totalPeople() < result.totalPeople() ) {
                   
                    best = result;
                    
                    
                    // lower avg cost is better
                } else if( result != null && avgCost(best) > avgCost(result) &&  best.totalPeople() == result.totalPeople() ) {
                    best = result;
                }
                sites.add(i, curr);
                
            }
            
            
        }
        return best; 

    }

    // TODO: add any of your own helper methods here
    private static double avgCost(Allocation curr) {
        return curr.totalCost() /  curr.totalPeople();
    }
    

    ///////////////////////////////////////////////////////////////////////////
    // PROVIDED HELPER METHODS - **DO NOT MODIFY ANYTHING BELOW THIS LINE!** //
    ///////////////////////////////////////////////////////////////////////////
    
    /**
    * Prints each allocation in the provided set. Useful for getting a quick overview
    * of all allocations currently in the system.
    * @param allocations Set of allocations to print
    */
    public static void printAllocations(Set<Allocation> allocations) {
        System.out.println("All Allocations:");
        for (Allocation a : allocations) {
            System.out.println("  " + a);
        }
    }

    /**
    * Prints details about a specific allocation result, including the total people
    * helped, total cost, and any leftover budget. Handy for checking if we're
    * within budget limits!
    * @param alloc The allocation to print
    * @param budget The budget to compare against
    */
    public static void printResult(Allocation alloc, double budget) {
        System.out.println("Result: ");
        System.out.println("  " + alloc);
        System.out.println("  People helped: " + alloc.totalPeople());
        System.out.printf("  Cost: $%.2f\n", alloc.totalCost());
        System.out.printf("  Unused budget: $%.2f\n", (budget - alloc.totalCost()));
    }

    /**
    * Creates a scenario with numRegions regions by randomly choosing the population 
    * and cost of each region.
    * @param numRegions Number of regions to create
    * @param minPop Minimum population per region
    * @param maxPop Maximum population per region
    * @param minCostPer Minimum cost per person
    * @param maxCostPer Maximum cost per person
    * @return A list of randomly generated regions
    */
    public static List<Region> createRandomScenario(int numRegions, int minPop, int maxPop,
                                                    double minCostPer, double maxCostPer) {
        List<Region> result = new ArrayList<>();

        for (int i = 0; i < numRegions; i++) {
            int pop = RAND.nextInt(maxPop - minPop + 1) + minPop;
            double cost = (RAND.nextDouble(maxCostPer - minCostPer) + minCostPer) * pop;
            result.add(new Region("Region #" + i, pop, round2(cost)));
        }

        return result;
    }

    /**
    * Manually creates a simple list of regions to represent a known scenario.
    * @return A simple list of regions
    */
    public static List<Region> createSimpleScenario() {
        List<Region> result = new ArrayList<>();

        result.add(new Region("Region #1", 442, 410));
        result.add(new Region("Region #2", 525, 500));
        result.add(new Region("Region #3", 511, 490));
        result.add(new Region("Region #4", 593, 590));
        result.add(new Region("Region #5", 546, 550));
        result.add(new Region("Region #6", 564, 570));
        result.add(new Region("Region #7", 617, 600));

        return result;
    }    

    /**
    * Rounds a number to two decimal places.
    * @param num The number to round
    * @return The number rounded to two decimal places
    */
    private static double round2(double num) {
        return Math.round(num * 100) / 100.0;
    }
}
