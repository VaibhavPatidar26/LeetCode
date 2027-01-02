class Solution {
public:
    int longestValidSubarray(vector<int>& nums) {
       
        
        int maxi = 0;
        
        for(int i=0;i<nums.size();i++){
             unordered_map<int,int>mp;
            long long sum =0;
            long long  avg = 0;
            for(int j=i;j<nums.size();j++){
                mp[nums[j]]++;
                sum = sum + nums[j];
                avg = sum/ (j-i+1);

                bool valid = true;

                if(sum%(j-i+1)==0 && mp.find(avg)==mp.end()){
                    valid = true;
                }else{
                    valid = false; 
                }


                if(valid){
                    maxi = max(maxi,j-i+1);
                }
                
                
               
            }
            mp.clear();
           
           
        }
        return maxi;
    }
};