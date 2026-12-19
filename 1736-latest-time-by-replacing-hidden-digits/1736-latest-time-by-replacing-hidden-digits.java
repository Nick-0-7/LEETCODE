class Solution {
    public String maximumTime(String time) {
        char[]clock= time.toCharArray();

        if(clock[0]=='?'){
            if(clock[1]=='?'|| clock[1]<'4')
            clock[0]='2';
            
            else
            clock[0]='1';
        }
         if(clock[1]=='?'){
            if(clock[0]=='2')
            clock[1]='3';
            
            else
            clock[1]='9';
        }
        if(clock[3]=='?')
         clock[3]='5';

        if(clock[4]=='?')
         clock[4]='9';

    return new String(clock);
    }
}