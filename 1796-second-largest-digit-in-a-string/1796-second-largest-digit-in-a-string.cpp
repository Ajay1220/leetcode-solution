class Solution {
public:
    int secondHighest(string s) {
        int l = -1;
        int second = -1;

        for(char ch : s){
            if(isdigit(ch)){
                int digit = ch - '0';
                if(digit > l){
                    second = l;
                    l = digit;
                }
                else if(digit < l && digit > second){
                    second = digit;
                }
            }
         }
            return second;
        }
};