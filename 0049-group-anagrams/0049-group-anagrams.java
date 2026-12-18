class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        String brr[] = strs.clone();
        int n = strs.length;

        for(int i = 0; i < n; i++) {
            char[] arr = strs[i].toCharArray();
Arrays.sort(arr);
strs[i] = new String(arr);
        }

        HashMap<String, ArrayList<String>> hm = new HashMap<>();

        for(int i = 0; i < n; i++) {
            if(!hm.containsKey(strs[i])) {
                hm.put(strs[i], new ArrayList<String>(List.of(brr[i])));
            }
            else {
                hm.get(strs[i]).add(brr[i]);
            }
        }

        List<List<String>> ans = new ArrayList<>();

        hm.forEach((key, value) -> {
            ans.add(value);
        });

        return ans;
    }
}