class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> freqMap = new HashMap<>();

        for(char ch : s.toCharArray()) {
            freqMap.put(ch, freqMap.getOrDefault(ch, 0)+1);
        }

        ArrayList<Integer> list = new ArrayList<>();
        for(char key : freqMap.keySet()) {
            list.add(freqMap.get(key
            ));
        }

        Collections.sort(list);

        int ans = 0;
        int diff = list.size() - k;
        if(diff <= 0) return 0;
        for(int i = 0; i < diff; i++) {
            ans += list.get(i);
        }
        return ans;
    }
}