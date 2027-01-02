class Solution {
public:
    int findRadius(vector<int>& houses, vector<int>& heaters) {
       sort(heaters.begin(),heaters.end());
       int maxi = 0;
       for(int house:houses){

        //found the lowerboud;
        auto it = lower_bound(heaters.begin(),heaters.end(),house);

        
        int left = INT_MAX;
        int right = INT_MAX;

       if(it!=heaters.end()){
        right = abs(*it-house);
       }

        if(it!=heaters.begin()){
            left = abs(*prev(it)-house);
        }

        int mini = min(left,right);
        maxi = max(maxi,mini);


       }

   return maxi;


    }
};