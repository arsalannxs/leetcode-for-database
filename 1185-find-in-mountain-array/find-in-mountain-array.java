/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */

class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int peak = peakIndexInMountainArray(mountainArr);
        
        // Step 1: Pehle left (ascending) part me search karo (minimum index ke liye)
        int firstTry = orderAgnosticBS(mountainArr, target, 0, peak);
        if (firstTry != -1) {
            return firstTry;
        }
        
        // Step 2: Agar left me nahi mila, toh right (descending) part me search karo
        return orderAgnosticBS(mountainArr, target, peak + 1, mountainArr.length() - 1);
    }

    // Peak index nikalne ka wahi code (bas MountainArray ke saath)
    public int peakIndexInMountainArray(MountainArray arr) {
        int start = 0;
        int end = arr.length() - 1;

        while (start < end) {
            int mid = start + (end - start) / 2;
            if (arr.get(mid) > arr.get(mid + 1)) {
                // descending part me ho, yeh ans ho sakta hai par left bhi check karo
                end = mid;
            } else {
                // ascending part me ho, mid+1 bada hai
                start = mid + 1;
            }
        }
        return start; // start aur end dono peak par honge
    }

    // Order-Agnostic Binary Search (Ascending aur Descending dono handle karega)
    public int orderAgnosticBS(MountainArray arr, int target, int start, int end) {
        // Check karo ki array part ascending hai ya descending
        boolean isAsc = arr.get(start) < arr.get(end);

        while (start <= end) {
            int mid = start + (end - start) / 2;
            int midVal = arr.get(mid); // ek baar store kar liya taaki 100 calls limit cross na ho

            if (midVal == target) {
                return mid;
            }

            if (isAsc) {
                if (target < midVal) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } else {
                if (target > midVal) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
        }
        return -1;
    }
}