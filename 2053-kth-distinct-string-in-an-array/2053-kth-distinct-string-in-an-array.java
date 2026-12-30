class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap <String , Integer> map = new HashMap<>();

        for(String ele : arr) {
            map.put(ele , map.getOrDefault(ele , 0)+1);
        }

        ArrayList<String> list = new ArrayList<>();

        for(String ele : arr) {
            if(map.get(ele)==1) list.add(ele);
        }

        return list.size() < k ? "" : list.get(k-1);
    }
}