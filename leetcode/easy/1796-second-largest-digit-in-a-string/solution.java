class Solution {
    public int secondHighest(String s) {
       
        List<Integer>arr = new ArrayList<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>='0' && s.charAt(i)<='9'){
               int num = s.charAt(i)-'0';
               arr.add(num);
                }
        }
         Collections.sort(arr);
        for(int i=arr.size()-1;i>=1;i--){
            if(arr.get(i)>arr.get(i-1)){
                return arr.get(i-1);
            }
        }
        return -1;

    }
         
    }
