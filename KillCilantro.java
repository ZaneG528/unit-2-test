public class KillCilantro{
   public static void main(String args[]){
      System.out.println(killCilantro("cilantro is good"));
   }
   public static String killCilantro(String word){
      while(word.indexOf("cilantro")!=-1){
         int cilantroTest = word.indexOf("cilantro");
         word=word.substring(0,cilantroTest)+"parsley"+word.substring(cilantroTest+8);
         
      }
      return word;
   }
}