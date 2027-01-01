/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        long start = 1l;
        long end =(long) n;
        long mid = (start + end) / 2;
        while (start < end) {
            mid = (start + end) / 2;
            if (isBadVersion((int)mid) == true) {
                end = mid;

            } else if (isBadVersion((int)mid) == false)
                start = mid + 1;

        }
        return (int)start ;
    }
}