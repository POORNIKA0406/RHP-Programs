import java.util.*;
public class Main{
    static int find(char ch){
        if(!Character.isLetter(ch)) return 1;
        else if (ch=='a'|| ch=='e' || ch=='i'|| ch=='o'|| ch=='u') return 2;
        else return 3;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int sum=0;
        int maxlen=0;
        int st =0;
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,0);
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            ch = Character.toLowerCase(ch);
            int r = find(ch);
            if(r==2) sum++;
            else if(r==3) sum--;
            if(map.containsKey(sum)){
                int len = i-map.get(sum);
                if(len>maxlen){
                    maxlen=len;
                    st=map.get(sum);
                }
            }
            else map.put(sum,i);
        }
        System.out.println(s.substring(st,st+maxlen));
    }
}
