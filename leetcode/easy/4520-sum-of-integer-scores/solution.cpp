class Solution {
public:
    int scoresSum(vector<int>& nums) {
        unordered_map<int,int>mp;
        int sum=0;
        for(int x:nums){
           while(x!=0){
               int digit = x%10;
               x=x/10;
               mp[digit]++;
               // cout<<"digit "<<digit<<endl;
               // cout<<"x "<<x<<endl;
           }
            for(auto it:mp){
                if(it.second>=2){
                    sum = sum+ it.first*it.second;
                }
            }
            mp.clear();
        }
        return sum;
    }
};