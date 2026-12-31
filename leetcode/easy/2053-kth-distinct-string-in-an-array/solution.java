class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer>mp = new HashMap<>();
        StringBuilder s = new StringBuilder();
        for(int i=0;i<arr.length;i++){
            String c = arr[i];
            mp.put(c,mp.getOrDefault(c,0)+1);
        }
       for(int i=0;i<arr.length;i++){
        StringBuilder temp = new StringBuilder(arr[i]);
        if(mp.get(arr[i])==1 && k==1){
           s = temp;
           break;
        }
        else if(mp.get(arr[i])==1 && k>1){
            k--;
        }
       }
       String ans = s.toString();
       return ans;
    }
}