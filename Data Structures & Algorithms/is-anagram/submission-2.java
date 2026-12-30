class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        char[] sArr = s.toCharArray();
        char[] tArr = t.toCharArray();
        Arrays.sort(sArr);
        Arrays.sort(tArr);
        for(int i = 0;i<sArr.length;i++){
            char ch = sArr[i];
            char ch1 = tArr[i];
            if(ch != ch1){
                return false;
            }
        }
        return true;

    }
}
