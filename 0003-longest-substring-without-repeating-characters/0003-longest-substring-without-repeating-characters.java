class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        int low=0;
        int high=0;

        int longsub=0;
        int n=s.length();
        HashSet<Character> sap =new HashSet<>();

        while(high<n){
            if(s==null){
                return 0;
            }
            char ch=s.charAt(high);
  
            while(sap.contains(ch)){
                 sap.remove(s.charAt(low));
                 low++;
            }
 
             
             sap.add(ch);

            longsub=Math.max(longsub,high-low+1);
             high++;

        }
        return longsub;
    }
}