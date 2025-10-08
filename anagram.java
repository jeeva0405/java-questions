class anagram{
    public static void main(String[] args) {
        String n1 ="jeevajo";
        String n2 ="jeevajo";
        System.out.println(anagram(n1, n2));

    }
    private static boolean anagram(String n1, String n2){
        if(n1.length() != n2.length()){
            return false;
        }
        int [] count=new int[26];
        for(int ch:n1.toCharArray()){
            count[ch-'a']++;
        }
        for(int ch:n2.toCharArray()){
            count [ch-'a']--;

        }
        for(int i=0;i<26;i++){
            if(count[i]!=0){
                return false;
            }
        }
        return true;
    }
}
