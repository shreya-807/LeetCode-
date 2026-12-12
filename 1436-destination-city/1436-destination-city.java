class Solution {
    public String destCity(List<List<String>> paths) {
        ArrayList<String> arr = new ArrayList<>(); //MAP as it has O(1) search complexity 
        for (int i = 0; i < paths.size(); i++) {
            arr.add(paths.get(i).get(1));
        }

        for (int i = 0; i < paths.size(); i++) {
            boolean found = false;
            String find = paths.get(i).get(0);
            for (int j = 0; j < arr.size(); j++) {
                if (find.equals(arr.get(j))) {
                    arr.remove(j);
                    found = true;
                    break;
                }

            }
            if (!found) {
                arr.add(find);
            }
        }
        if (arr.size() > 0) {
            return arr.get(0);
        }
        return "NULL";
    }
}