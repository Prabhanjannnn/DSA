class Solution{

    class Manacher{
        List<Integer> p;
        String s, t;

        public Manacher(String s){
            this.s = s;
            this.t = build(t);
            p = new ArrayList<>();
            for(int i = 0; i < 2 * s.length() + 1; i++){
                p.add(0);
            }
        }

        public String build(String s){
            StringBuilder sb = new StringBuilder();
            sb.append("^");
            for(char c : s.toCharArray()){
                sb.append("#").append(c);
            }
            sb.append("#$");
            return sb.toString();
        }

        public void manacher(){
            int l = 1, r = 1; //first character is '#'

            for(int i=1; i<n; i++){
                p.get(i) = Math.max(1, Math.min(r-i, p.get(l + r -i)));

                while(t.charAt(i + p.get(i)) == t.charAt(i - p.get(i))){
                    p.get(i)++;
                }

                if(i + p.get(i) > r){
                    l = i - p.get(i);
                    r = i + p.get(i);
                }
            }
            
        }
    }

    public String longestPalindrome(String s) {
        Manacher manacher = new Manacher(s);
        manacher.manacher();
        int maxLen = 0, centerIndex = 0;
        for(int i=1; i<manacher.p.size(); i++){
            if(manacher.p.get(i) > maxLen){
                maxLen = manacher.p.get(i);
                centerIndex = i;
            }
        }
        int start = (centerIndex - maxLen) / 2;
        return s.substring(start, start + maxLen - 1);
    }
}
