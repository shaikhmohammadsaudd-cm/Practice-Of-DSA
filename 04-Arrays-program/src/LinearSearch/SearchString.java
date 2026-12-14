package LinearSearch;

public class SearchString {
    static void main(String[] args) {
     String[]str = {"saud","payal","like","kill","payar"};
     String target = "like";
     for (int i=0;i<str.length;i++){
         if(str[i].equals(target)){
             System.out.println(i);
         }
     }
    }
}
