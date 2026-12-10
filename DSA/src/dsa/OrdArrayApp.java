package ordarrayapp;

class OrdArray {

    private long[] a;
    private int nElems;

    public OrdArray(int max) {
        a = new long[max];
        nElems = 0;
    }

    public int size() {
        return nElems;
    }

    public int find(long searchKey) {

        int lowerBound = 0;
        int upperBound = nElems - 1;

        while (lowerBound <= upperBound) {

            int mid = (lowerBound + upperBound) / 2;

            if (a[mid] == searchKey) {
                return mid;
            }
            else if (a[mid] < searchKey) {
                lowerBound = mid + 1;
            }
            else {
                upperBound = mid - 1;
            }
        }

        return nElems;
    }

    public void insert(long value) {

        if (nElems == a.length) {
            System.out.println("Array is full!");
            return;
        }

        int j;

        for (j = 0; j < nElems; j++) {
            if (a[j] > value) {
                break;
            }
        }

        for (int k = nElems; k > j; k--) {
            a[k] = a[k - 1];
        }

        a[j] = value;
        nElems++;
    }

    public boolean delete(long value) {

        int j = find(value);

        if (j == nElems) {
            return false;
        }

        for (int k = j; k < nElems - 1; k++) {
            a[k] = a[k + 1];
        }

        nElems--;
        return true;
    }

    public void display() {

        for (int j = 0; j < nElems; j++) {
            System.out.print(a[j] + " ");
        }

        System.out.println();
    }
}

public class OrdArrayApp {

    public static void main(String[] args) {

        OrdArray arr = new OrdArray(10);
        
        arr.insert(50);
        arr.insert(20);
        arr.insert(80);
        arr.insert(10);
        arr.insert(40);
        arr.insert(20);

        System.out.println("Array elements:");
        arr.display();

        System.out.println("Current size: " + arr.size());

        long searchKey1 = 40;
        int result1 = arr.find(searchKey1);

        if (result1 != arr.size()) {
            System.out.println(searchKey1 + " found at index " + result1);
        } else {
            System.out.println(searchKey1 + " not found");
        }

        long searchKey2 = 100;
        int result2 = arr.find(searchKey2);

        if (result2 != arr.size()) {
            System.out.println(searchKey2 + " found at index " + result2);
        } else {
            System.out.println(searchKey2 + " not found");
        }
        
        System.out.println("Deleting 20...");

        if (arr.delete(20)) {
            System.out.println("Value deleted successfully.");
        } else {
            System.out.println("Value not found.");
        }

        System.out.println("Array after deletion:");
        arr.display();

        System.out.println("Current size: " + arr.size());
    }
}
