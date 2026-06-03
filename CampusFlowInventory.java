import java.util.Scanner;

class SegmentTree {
    int[] tree;
    int n;

    SegmentTree(int[] arr) {
        n = arr.length;
        tree = new int[4 * n];
        build(arr, 1, 0, n - 1);
    }

    void build(int[] arr, int node, int start, int end) {
        if (start == end) {
            tree[node] = arr[start];
        } else {
            int mid = (start + end) / 2;

            build(arr, 2 * node, start, mid);
            build(arr, 2 * node + 1, mid + 1, end);

            tree[node] = tree[2 * node] + tree[2 * node + 1];
        }
    }

    int rangeSum(int node, int start, int end, int l, int r) {
        if (r < start || l > end)
            return 0;

        if (l <= start && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        return rangeSum(2 * node, start, mid, l, r)
                + rangeSum(2 * node + 1, mid + 1, end, l, r);
    }

    void update(int node, int start, int end,
                int index, int value) {

        if (start == end) {
            tree[node] = value;
        } else {

            int mid = (start + end) / 2;

            if (index <= mid)
                update(2 * node, start, mid, index, value);
            else
                update(2 * node + 1, mid + 1, end,
                        index, value);

            tree[node] = tree[2 * node]
                    + tree[2 * node + 1];
        }
    }
}

public class CampusFlowInventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number of Days: ");
        int n = sc.nextInt();

        int[] inventory = new int[n];

        System.out.println("Enter Delivery Volume for Each Day:");

        for (int i = 0; i < n; i++) {
            inventory[i] = sc.nextInt();
        }

        SegmentTree st = new SegmentTree(inventory);

        while (true) {

            System.out.println("\n===== CampusFlow Inventory Analytics =====");
            System.out.println("1. Range Sum Query");
            System.out.println("2. Update Inventory");
            System.out.println("3. Analyze Delivery Volume");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Start Day Index: ");
                    int l = sc.nextInt();

                    System.out.print("Enter End Day Index: ");
                    int r = sc.nextInt();

                    int total =
                            st.rangeSum(1, 0, n - 1, l, r);

                    System.out.println(
                            "Total Inventory Volume = "
                                    + total);
                    break;

                case 2:

                    System.out.print("Enter Day Index: ");
                    int index = sc.nextInt();

                    System.out.print("Enter New Inventory Value: ");
                    int value = sc.nextInt();

                    st.update(1, 0, n - 1,
                            index, value);

                    inventory[index] = value;

                    System.out.println(
                            "Inventory Updated Successfully!");
                    break;

                case 3:

                    System.out.print(
                            "Enter Start Day Index: ");
                    l = sc.nextInt();

                    System.out.print(
                            "Enter End Day Index: ");
                    r = sc.nextInt();

                    total = st.rangeSum(
                            1, 0, n - 1, l, r);

                    System.out.println(
                            "Delivery Volume Between Days "
                                    + l + " and "
                                    + r + " = "
                                    + total);
                    break;

                case 4:

                    System.out.println(
                            "Thank You for Using CampusFlow!");
                    System.exit(0);

                default:

                    System.out.println(
                            "Invalid Choice!");
            }
        }
    }
}
