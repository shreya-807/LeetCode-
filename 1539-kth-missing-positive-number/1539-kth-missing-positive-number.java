class Solution {
    public int findKthPositive(int[] arr, int k) {
       Set<Integer> diff = new LinkedHashSet<>();
        for (int i = 1; i <= 2000; i++) {
            diff.add(i);
        }
  for (int num : arr) {
            diff.remove(num);
        }

        List<Integer> diffList = new ArrayList<>(diff);
  return diffList.get(k - 1);
    }
}
