class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        if (digits.isEmpty()) return ans;   // empty input -> []

        Map<Integer, List<Character>> mpp = new HashMap<>();
        int x = 2;
        int count = 0;
        for (char ch = 'a'; ch <= 'z'; ch++) {
            int limit = (x == 7 || x == 9) ? 4 : 3;   // 7 and 9 have 4 letters
            if (count == limit) {
                x++;
                count = 0;
            }
            mpp.computeIfAbsent(x, k -> new ArrayList<>()).add(ch);
            count++;
        }

        backtrack(digits, 0, mpp, "", ans);
        return ans;
    }

    void backtrack(String digits, int idx, Map<Integer, List<Character>> mpp,
                   String temp, List<String> ans) {
        if (idx == digits.length()) {
            ans.add(temp);
            return;
        }
        List<Character> letters = mpp.get(digits.charAt(idx) - '0');
        for (int i = 0; i < letters.size(); i++) {   // bound from the list size
            backtrack(digits, idx + 1, mpp, temp + letters.get(i), ans);
        }
    }
}