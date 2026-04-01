import java.util.*;

// ================= MAIN CLASS =================
public class DAA_Week3_4 {

    // ================= PROBLEM 1 =================
    static class Transaction {
        String id;
        double fee;
        String timestamp;

        Transaction(String id, double fee, String timestamp) {
            this.id = id;
            this.fee = fee;
            this.timestamp = timestamp;
        }
    }

    static class Problem1 {

        // Bubble Sort (Fee ASC)
        static void bubbleSort(List<Transaction> list) {
            int n = list.size();
            for (int i = 0; i < n - 1; i++) {
                boolean swapped = false;
                for (int j = 0; j < n - i - 1; j++) {
                    if (list.get(j).fee > list.get(j + 1).fee) {
                        Collections.swap(list, j, j + 1);
                        swapped = true;
                    }
                }
                if (!swapped) break;
            }
        }

        // Insertion Sort (Fee + Timestamp)
        static void insertionSort(List<Transaction> list) {
            for (int i = 1; i < list.size(); i++) {
                Transaction key = list.get(i);
                int j = i - 1;

                while (j >= 0 &&
                        (list.get(j).fee > key.fee ||
                         (list.get(j).fee == key.fee &&
                          list.get(j).timestamp.compareTo(key.timestamp) > 0))) {
                    list.set(j + 1, list.get(j));
                    j--;
                }
                list.set(j + 1, key);
            }
        }

        static void findOutliers(List<Transaction> list) {
            for (Transaction t : list) {
                if (t.fee > 50) {
                    System.out.println("High fee: " + t.id);
                }
            }
        }
    }

    // ================= PROBLEM 2 =================
    static class Client {
        String name;
        int riskScore;
        double balance;

        Client(String name, int riskScore, double balance) {
            this.name = name;
            this.riskScore = riskScore;
            this.balance = balance;
        }
    }

    static class Problem2 {

        // Bubble Sort ASC
        static void bubbleSort(Client[] arr) {
            for (int i = 0; i < arr.length - 1; i++) {
                for (int j = 0; j < arr.length - i - 1; j++) {
                    if (arr[j].riskScore > arr[j + 1].riskScore) {
                        Client temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                    }
                }
            }
        }

        // Insertion Sort DESC
        static void insertionSort(Client[] arr) {
            for (int i = 1; i < arr.length; i++) {
                Client key = arr[i];
                int j = i - 1;

                while (j >= 0 && arr[j].riskScore < key.riskScore) {
                    arr[j + 1] = arr[j];
                    j--;
                }
                arr[j + 1] = key;
            }
        }

        static void printTop10(Client[] arr) {
            for (int i = 0; i < Math.min(10, arr.length); i++) {
                System.out.println(arr[i].name + " -> " + arr[i].riskScore);
            }
        }
    }

    // ================= PROBLEM 3 =================
    static class Problem3 {

        // Merge Sort (ASC)
        static void mergeSort(int[] arr, int l, int r) {
            if (l < r) {
                int mid = (l + r) / 2;
                mergeSort(arr, l, mid);
                mergeSort(arr, mid + 1, r);
                merge(arr, l, mid, r);
            }
        }

        static void merge(int[] arr, int l, int m, int r) {
            int[] temp = new int[r - l + 1];
            int i = l, j = m + 1, k = 0;

            while (i <= m && j <= r) {
                if (arr[i] <= arr[j]) temp[k++] = arr[i++];
                else temp[k++] = arr[j++];
            }

            while (i <= m) temp[k++] = arr[i++];
            while (j <= r) temp[k++] = arr[j++];

            for (i = l, k = 0; i <= r; i++, k++) {
                arr[i] = temp[k];
            }
        }

        // Quick Sort DESC
        static void quickSort(int[] arr, int low, int high) {
            if (low < high) {
                int pi = partition(arr, low, high);
                quickSort(arr, low, pi - 1);
                quickSort(arr, pi + 1, high);
            }
        }

        static int partition(int[] arr, int low, int high) {
            int pivot = arr[high];
            int i = low - 1;

            for (int j = low; j < high; j++) {
                if (arr[j] > pivot) {
                    i++;
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }

            int temp = arr[i + 1];
            arr[i + 1] = arr[high];
            arr[high] = temp;

            return i + 1;
        }

        static int totalVolume(int[] arr) {
            int sum = 0;
            for (int x : arr) sum += x;
            return sum;
        }
    }

    // ================= PROBLEM 4 =================
    static class Asset {
        String name;
        double returnRate;
        double volatility;

        Asset(String name, double r, double v) {
            this.name = name;
            this.returnRate = r;
            this.volatility = v;
        }
    }

    static class Problem4 {

        // Merge Sort ASC
        static void mergeSort(Asset[] arr, int l, int r) {
            if (l < r) {
                int m = (l + r) / 2;
                mergeSort(arr, l, m);
                mergeSort(arr, m + 1, r);
                merge(arr, l, m, r);
            }
        }

        static void merge(Asset[] arr, int l, int m, int r) {
            Asset[] temp = new Asset[r - l + 1];
            int i = l, j = m + 1, k = 0;

            while (i <= m && j <= r) {
                if (arr[i].returnRate <= arr[j].returnRate)
                    temp[k++] = arr[i++];
                else temp[k++] = arr[j++];
            }

            while (i <= m) temp[k++] = arr[i++];
            while (j <= r) temp[k++] = arr[j++];

            for (i = l, k = 0; i <= r; i++, k++) {
                arr[i] = temp[k];
            }
        }

        // Quick Sort DESC + volatility ASC
        static void quickSort(Asset[] arr, int low, int high) {
            if (low < high) {
                int pi = partition(arr, low, high);
                quickSort(arr, low, pi - 1);
                quickSort(arr, pi + 1, high);
            }
        }

        static int partition(Asset[] arr, int low, int high) {
            Asset pivot = arr[high];
            int i = low - 1;

            for (int j = low; j < high; j++) {
                if (arr[j].returnRate > pivot.returnRate ||
                   (arr[j].returnRate == pivot.returnRate &&
                    arr[j].volatility < pivot.volatility)) {
                    i++;
                    Asset temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }

            Asset temp = arr[i + 1];
            arr[i + 1] = arr[high];
            arr[high] = temp;

            return i + 1;
        }
    }

    // ================= PROBLEM 5 =================
    static class Problem5 {

        static int linearSearch(String[] arr, String target) {
            for (int i = 0; i < arr.length; i++) {
                if (arr[i].equals(target)) return i;
            }
            return -1;
        }

        static int binarySearch(String[] arr, String target) {
            int low = 0, high = arr.length - 1;

            while (low <= high) {
                int mid = (low + high) / 2;

                if (arr[mid].equals(target)) return mid;
                else if (arr[mid].compareTo(target) < 0) low = mid + 1;
                else high = mid - 1;
            }
            return -1;
        }

        static int countOccurrences(String[] arr, String target) {
            int count = 0;
            for (String s : arr) {
                if (s.equals(target)) count++;
            }
            return count;
        }
    }

    // ================= PROBLEM 6 =================
    static class Problem6 {

        static int linearSearch(int[] arr, int target) {
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == target) return i;
            }
            return -1;
        }

        static int floor(int[] arr, int target) {
            int res = -1;
            for (int x : arr) {
                if (x <= target) res = x;
            }
            return res;
        }

        static int ceil(int[] arr, int target) {
            int res = -1;
            for (int x : arr) {
                if (x >= target) {
                    res = x;
                    break;
                }
            }
            return res;
        }
    }

    // ================= MAIN =================
    public static void main(String[] args) {
        System.out.println("DAA Week 3 & 4 Solutions Ready ✅");
    }
}