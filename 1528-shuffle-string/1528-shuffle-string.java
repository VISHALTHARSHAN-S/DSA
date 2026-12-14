class Solution {
    public String restoreString(String s, int[] indices) {
      HashMap<Integer,Character> map=new HashMap<>();
      StringBuffer sb=new StringBuffer();
      int i=0;
      for(int n:indices)
       map.put(n,s.charAt(i++));
      Arrays.sort(indices);
      for(int n:indices)
       sb.append(map.get(n));
       return sb.toString();
    }
}