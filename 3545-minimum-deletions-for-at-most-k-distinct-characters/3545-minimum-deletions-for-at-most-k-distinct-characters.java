class Solution {
    public int minDeletion(String s, int k) {
        Map<Character,Integer> map=new TreeMap<>();

        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        if(map.size()<=k){
            return 0;
        }
        List<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);

        int ans = 0;

        for (int i = 0; i < map.size() - k; i++) {
            ans += list.get(i);
        }
        return ans;
    }
}