public class Sheep implements Comparable<Sheep> {
    private String name;
    private int shearTime;
    private int arrivalTime;
    public Sheep(String name, int shearTime, int arrivalTime) {
        this.name = name;
        this.shearTime = shearTime;
        this.arrivalTime = arrivalTime;
    }
    public String getName() {
        return name;
    }
    public int getShearTime() {
        return shearTime;
    }
    public int getArrivalTime() {
        return arrivalTime;
    }
    @Override
    public int compareTo(Sheep other) {
        return Integer.compare(this.arrivalTime, other.arrivalTime);
    }
    public String toString() {
        return "Name: " + name + ", Shear Time: " + shearTime + ", Arrival Time: " + arrivalTime;
    }
}
