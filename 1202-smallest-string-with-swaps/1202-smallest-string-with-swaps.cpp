class Solution {
public:
    string smallestStringWithSwaps(string s, vector<vector<int>>& pairs) {
        map<int,vector<int>> mp;
        map<int,int> fq;
        string ans =s;
        for(auto it: pairs)
        {
            int u = it[0];
            int v = it[1];
            mp[u].push_back(v);
            mp[v].push_back(u);
            fq[u]=1;fq[v]=1;
        }

        for(auto it:fq)
        {
            vector<int> tmp;
            queue<int> q;
            if(it.second==0) continue;
            q.push(it.first);
            while(!q.empty())
            {
                auto node = q.front(); q.pop();
                if(fq[node]==0) continue;
                tmp.push_back(node);
                fq[node]=0;
                for(auto nbr:mp[node])
                {
                    if(fq[nbr]==1){
                        q.push(nbr);
                        
                    }
                }
            }
            string st="";
            for(auto idx:tmp){
                st+=s[idx];
            }
            // for(auto idx:tmp){
            //     cout << idx << " ";
            // }            cout << endl;
            sort(st.begin(),st.end());
            sort(tmp.begin(),tmp.end());

            int i=0;
           // cout << st << endl;
            for(auto idx:tmp){
               // cout << idx << " " << i << endl;
                ans[idx]=st[i];i++;
            }
           // cout << ans << endl;
        }

        return ans;


    }
};