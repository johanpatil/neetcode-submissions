class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
      List<List<String>> ans = new ArrayList<>();
      boolean[] visited = new boolean[strs.length];
      String[] sorted = new String[strs.length];
      for(int i=0;i<strs.length;i++)
      {
        sorted[i]=sort(strs[i]);
      }
      for(int i=0;i<strs.length;i++)
      {
        if (visited[i]) continue;
        List<String> list = new ArrayList<>();
        String temp = sorted[i];
        for(int j=0;j<sorted.length;j++)
         if(temp.equals(sorted[j]))
         {
           list.add(strs[j]);
           visited[j] = true; 
         }
         ans.add(list);
      }
      return ans;
    }
    private String sort(String s)
    {
        char[] ch = s.toCharArray();
        Arrays.sort(ch);
        String ans = new String(ch);
        return ans;
    }
}