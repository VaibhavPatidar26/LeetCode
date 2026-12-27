class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer>mp = new HashMap<>();

        for(int i=0;i<bulbs.size();i++){
            mp.put(bulbs.get(i),mp.getOrDefault(bulbs.get(i),0)+1);
        }
        List<Integer>ans = new ArrayList<>();
        mp.forEach((key,value)->{
            
            if(value%2!=0){
                //on
                ans.add(key);
            }
        });
        Collections.sort(ans);
        return ans;

    }
}