class Solution {
    public boolean isAnagram(String s, String t) {
       char[] ch = s.toCharArray();
       Arrays.sort(ch);
       char[] ch1 = t.toCharArray();
       Arrays.sort(ch1);
       String temp = new String(ch);
       String temp1 = new String(ch1);
       if(temp.equals(temp1))
       {
        return true;
       }
       return false;
    }
}
