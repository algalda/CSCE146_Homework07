//Written by Robert Albetel
import java.io.*;
import java.util.*;
public class SheepShearer {
    public static final String INPUT_FILE = "Sheep.txt";
    public static final String DELIM = "\t";
    public static void main(String[] args) {
        // Read all sheep into a compact array
        Sheep[] raw = readFile(INPUT_FILE);
        int count = 0;
        for (Sheep s : raw) if (s != null) count++;
        if (count == 0) {
            System.out.println("No sheep loaded from " + INPUT_FILE);
            return;
        }

        Sheep[] arrivals = new Sheep[count];
        int p = 0;
        for (Sheep s : raw) if (s != null) arrivals[p++] = s;

        // sort arrivals by arrival time
        Arrays.sort(arrivals, 0, count, Comparator.comparingInt(Sheep::getArrivalTime)
                .thenComparingInt(Sheep::getShearTime).thenComparing(Sheep::getName));

        // sort a waiting heap by shearTime then name
        class WaitSheep implements Comparable<WaitSheep> {
            Sheep s;
            WaitSheep(Sheep s) { this.s = s; }
            @Override
            public int compareTo(WaitSheep o) {
                int c = Integer.compare(this.s.getShearTime(), o.s.getShearTime());
                if (c != 0) return c;
                return this.s.getName().compareTo(o.s.getName());
            }
        }

        sheepHeap<WaitSheep> waitHeap = new sheepHeap<>(count);

        // schedule array to hold final shearing order
        Sheep[] schedule = new Sheep[count];
        int schedIdx = 0;

        int idx = 0; // next arrival index

        // start with first arrival
        Sheep current = arrivals[idx++];
        int currentStart = current.getArrivalTime();
        int currentFinish = currentStart + current.getShearTime();
        schedule[schedIdx++] = current;

        while (true) {
            // add all arrivals that come while current is being sheared (arrival < currentFinish)
            while (idx < count && arrivals[idx].getArrivalTime() < currentFinish) {
                waitHeap.insert(new WaitSheep(arrivals[idx]));
                idx++;
            }

            if (waitHeap.getSize() > 0) {
                WaitSheep ws = waitHeap.extractMin();
                current = ws.s;
                currentStart = currentFinish;
                currentFinish = currentStart + current.getShearTime();
                schedule[schedIdx++] = current;
            } else if (idx < count) {
                current = arrivals[idx++];
                currentStart = Math.max(currentFinish, current.getArrivalTime());
                currentFinish = currentStart + current.getShearTime();
                schedule[schedIdx++] = current;
            } else {
                break;
            }
        }

        // print final schedule
        System.out.println("Schedule (shearing order):");
        for (int i = 0; i < schedIdx; i++) {
            Sheep s = schedule[i];
            System.out.println(s.toString());
        }
        System.out.println("Would you like to run again? (y/n)");
        Scanner scanner = new Scanner(System.in);
        String response = scanner.nextLine();
        if (response.equalsIgnoreCase("y")) {
            main(args);
        } else {
            System.out.println("Goodbye!");
        }
    }
    public static Sheep[] readFile(String filename) {
        Sheep[] sheep = new Sheep[60];
        try {
            Scanner fileScanner = new Scanner(new File(filename));
            int index = 0;
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(DELIM);
                String name = parts[0];
                int shearTime = Integer.parseInt(parts[1]);
                int arrivalTime = Integer.parseInt(parts[2]);
                Sheep newSheep = new Sheep(name, shearTime, arrivalTime);
                sheep[index] = newSheep;
                index++;
            }
        } catch (Exception e) {
        }
        return sheep;
    }
    public static boolean empty(Sheep[] arr) {
        if (arr == null)
            return true;
        for (Sheep s : arr) 
            if (s != null) 
                return false;
        return true;
    }
}
