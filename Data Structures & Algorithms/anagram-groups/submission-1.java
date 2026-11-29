class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        if (strs.length == 0) {
            return new ArrayList<>();
        }

        Map<String, List<String>> hmap = new HashMap<>();

        for (String str : strs) {
            char[] strArr = str.toCharArray();
            Arrays.sort(strArr);

            hmap.computeIfAbsent(new String(strArr), k -> new ArrayList<>()).add(str);
        }

        List<List<String>> list = new ArrayList<>();

        for (List<String> lstr : hmap.values()) {
            list.add(lstr);
        }

        return list;
    }
}
