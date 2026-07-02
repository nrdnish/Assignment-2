import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Assignment2 {

    static class Item {
        String name;
        int worth;
        int weight;
        double ratio;

        public Item(String name, int worth, int weight) {
            this.name = name;
            this.worth = worth;
            this.weight = weight;
            this.ratio = (double) worth / weight;
        }
    }

    static class Result {
        List<Item> selectedItems = new ArrayList<>();
        int totalWeight = 0;
        int totalWorth = 0;
        long timeTaken = 0;
    }

    public static void main(String[] args) {
        // --- 1. Sanity Check ---
        System.out.println("=== SANITY CHECK ===");
        List<Item> sanityItems = new ArrayList<>();
        sanityItems.add(new Item("Item 1", 1, 2));
        sanityItems.add(new Item("Item 2", 2, 3));
        sanityItems.add(new Item("Item 3", 5, 4));
        sanityItems.add(new Item("Item 4", 6, 5));

        Result sanityResult = dpKnapsack(sanityItems, 8);
        System.out.println("Expected: 8 | Actual DP Output: " + sanityResult.totalWorth + "\n");

        // --- 2. Full 40-Item Dataset ---
        List<Item> items = getAssignmentItems();
        int capacity = 4000;

        System.out.println("=== GREEDY ALGORITHM ===");
        Result greedyRes = greedyKnapsack(items, capacity);
        printResult(greedyRes);

        System.out.println("=== DYNAMIC PROGRAMMING ===");
        Result dpRes = dpKnapsack(items, capacity);
        printResult(dpRes);

        System.out.println("=== COMPARISON TABLE DATA ===");
        System.out.println("Greedy -> Weight: " + greedyRes.totalWeight + "g | Worth: " + greedyRes.totalWorth + " | Time: " + greedyRes.timeTaken + " ns");
        System.out.println("DP     -> Weight: " + dpRes.totalWeight + "g | Worth: " + dpRes.totalWorth + " | Time: " + dpRes.timeTaken + " ns");
    }

    // --- GREEDY ALGORITHM ---
    public static Result greedyKnapsack(List<Item> items, int capacity) {
        long startTime = System.nanoTime();

        // Clone to avoid modifying the original list order
        List<Item> sortedItems = new ArrayList<>(items);
        // Sort by worth/weight ratio descending
        Collections.sort(sortedItems, (a, b) -> Double.compare(b.ratio, a.ratio));

        Result result = new Result();
        int currentWeight = 0;

        for (Item item : sortedItems) {
            if (currentWeight + item.weight <= capacity) {
                result.selectedItems.add(item);
                currentWeight += item.weight;
                result.totalWorth += item.worth;
            }
        }

        result.totalWeight = currentWeight;
        result.timeTaken = System.nanoTime() - startTime;
        return result;
    }

    // --- DYNAMIC PROGRAMMING ALGORITHM ---
    public static Result dpKnapsack(List<Item> items, int capacity) {
        long startTime = System.nanoTime();
        int n = items.size();
        int[][] dp = new int[n + 1][capacity + 1];

        // Build the table bottom-up
        for (int i = 1; i <= n; i++) {
            Item item = items.get(i - 1);
            for (int c = 1; c <= capacity; c++) {
                if (item.weight <= c) {
                    dp[i][c] = Math.max(dp[i - 1][c], item.worth + dp[i - 1][c - item.weight]);
                } else {
                    dp[i][c] = dp[i - 1][c];
                }
            }
        }

        // Traceback to find selected items
        Result result = new Result();
        result.totalWorth = dp[n][capacity];

        int res = result.totalWorth;
        int w = capacity;
        for (int i = n; i > 0 && res > 0; i--) {
            if (res == dp[i - 1][w]) {
                continue; // This item was not included
            } else {
                // This item was included
                Item item = items.get(i - 1);
                result.selectedItems.add(item);
                result.totalWeight += item.weight;
                res -= item.worth;
                w -= item.weight;
            }
        }

        result.timeTaken = System.nanoTime() - startTime;
        return result;
    }

    private static void printResult(Result res) {
        System.out.println("Total Worth: " + res.totalWorth);
        System.out.println("Total Weight: " + res.totalWeight + "g");
        System.out.println("Time Taken: " + res.timeTaken + " ns");
        System.out.println("Items Selected (" + res.selectedItems.size() + "):");
        for (Item i : res.selectedItems) {
            System.out.println(" - " + i.name + " (Worth: " + i.worth + ", Weight: " + i.weight + "g)");
        }
        System.out.println();
    }

    private static List<Item> getAssignmentItems() {
        List<Item> list = new ArrayList<>();
        list.add(new Item("Lenovo X1 Carbon (5th Gen)", 40, 112));
        list.add(new Item("10 pairs thongs", 39, 80));
        list.add(new Item("5 Underarmour Strappy", 38, 305));
        list.add(new Item("1 pair Uniqlo leggings", 37, 185));
        list.add(new Item("2 Lululemon Cool Racerback", 36, 174));
        list.add(new Item("Chargers/cables in Mini Bomber", 35, 665));
        list.add(new Item("The Roost Stand", 34, 170));
        list.add(new Item("ThinkPad Compact Bluetooth Keyboard", 33, 460));
        list.add(new Item("Seagate Backup PlusSlim", 32, 159));
        list.add(new Item("1 pair black denim shorts", 31, 197));
        list.add(new Item("2 pairs Nike Pro shorts", 30, 112));
        list.add(new Item("2 pairs Lululemon shorts", 29, 184));
        list.add(new Item("Isabella T-Strap Croc sandals", 28, 200));
        list.add(new Item("2 Underarmour HeatGear tank tops", 27, 138));
        list.add(new Item("5 pairs black socks", 26, 95));
        list.add(new Item("2 pairs Injinji Socks", 25, 54));
        list.add(new Item("1 fancy tank top", 24, 71));
        list.add(new Item("1 light long-sleeve shirt", 23, 147));
        list.add(new Item("Uniqlo Ultralight Down jacket", 22, 235));
        list.add(new Item("Patagonia Torrentshell", 21, 301));
        list.add(new Item("Lightweight Merino Wool Buff", 20, 50));
        list.add(new Item("1 LBD (H&M)", 19, 174));
        list.add(new Item("Field Notes Memo Book", 18, 68));
        list.add(new Item("Innergie PocketCell power bank", 17, 14));
        list.add(new Item("Important papers", 16, 228));
        list.add(new Item("Deuter First Aid Kit Active", 15, 144));
        list.add(new Item("Stanley Classic Vacuum Camp Mug", 14, 454));
        // Corrected Data from markdown notes
        list.add(new Item("JBL Reflect Mini Bluetooth Sport Headphones", 13, 61));
        list.add(new Item("Anker SoundCore nano Speaker", 12, 89));
        list.add(new Item("Oakley Latch Sunglasses", 11, 30));
        list.add(new Item("Ray Ban Wayfarer Classic", 10, 45));
        list.add(new Item("Zip bag of toiletries", 9, 236));
        list.add(new Item("Petzl E+LITE Emergency Headlamp", 8, 27));
        list.add(new Item("Laptop Bag", 7, 20));
        list.add(new Item("Peak Design Cuff Camera Strap", 6, 26));
        list.add(new Item("Travelon Micro Scale", 5, 125));
        list.add(new Item("BlitzWolf Bluetooth Tripod", 4, 150));
        list.add(new Item("Humangear GoBites Duo", 3, 22));
        list.add(new Item("Touchlight", 2, 10));
        list.add(new Item("Vapur Bottle 1L", 1, 41));
        return list;
    }
}