class Solution {
    public int romanToInt(String s) {
        int result = 0;
        for(int i=0;i<s.length();i++){
            int cur = 0;
            int next = 0;
            switch(s.charAt(i)){
                case 'I' : cur = 1;break;
                case 'V' : cur = 5;break;
                case 'X' : cur = 10;break;
                case 'L' : cur = 50;break;
                case 'C' : cur = 100;break;
                case 'D' : cur = 500;break;
                case 'M' : cur = 1000;break;
            }
            if(i + 1 < s.length()){
                 switch(s.charAt(i + 1)) {
                    case 'I': next = 1; break;
                    case 'V': next = 5; break;
                    case 'X': next = 10; break;
                    case 'L': next = 50; break;
                    case 'C': next = 100; break;
                    case 'D': next = 500; break;
                    case 'M': next = 1000; break;
                }
            }
            if(cur < next) {
                result -= cur;
            }else {
                result += cur;
            }  
        }
        return result;
    }
}