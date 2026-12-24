class Solution {
public:
    int lengthOfLongestSubstring(string s) {
        int l = 0;
        int m = 0;
        unordered_set<char> st;
        for(int right = 0;right < s.length();right++){
            while(st.find(s[right]) != st.end()){
                st.erase(s[l]);
                l++;
            }
            st.insert(s[right]);
            m = max(m,right - l + 1);
        }
        return m;
    }
};