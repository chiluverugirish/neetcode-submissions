public class Solution {
    public int characterReplacement(String s, int k) {
        int ans=0;
        int mp[]=new int[26];
        int i=0,maxf=0;
        char ch[]=s.toCharArray();
        for(int j=0;j<ch.length;j++){
            mp[ch[j]-'A']++;
            maxf=Math.max(maxf,mp[ch[j]-'A']);
            // int rem=j-i+1-maxf;
            while(j-i+1-maxf>k){
                mp[ch[i]-'A']--;i++;
            }
            ans=Math.max(ans,j-i+1);
        }
        return ans;

    }
}