class Solution {
public:
    int findCenter(vector<vector<int>>& edges) {
        int n = edges.size();
        unordered_map<int,int>mp;
        for(int i=0;i<edges.size();i++){
            int node1 = edges[i][0];
            int node2 = edges[i][1];
            mp[node1]++;
            mp[node2]++;
        }
        int center=-1;
        for(auto it:mp){
            if(it.second==n){
                center = it.first;
                return center;
            }
        }
        return center;
    }
};