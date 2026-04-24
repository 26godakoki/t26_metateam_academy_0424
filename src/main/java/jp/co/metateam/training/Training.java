package jp.co.metateam.training;

public class Training {
    public static void main(String[] args) {
    // 問1　
       int pastWeight = 10; //　一年前の体重
       int currentWeight = 30; // 現在の体重（Nに相当）
       int increase = currentWeight - pastWeight;
       System.out.println(increase);
       
    // 問2
       int n = 50; // カードの総数
       int m = 3;  // 人数
       int p = 10; // 1人あたりの枚数
       int result = n - (m * p);
       System.out.println(result);

    // 問3
       String[] words = {"book", "pen","car", "computer"};
        int max = words[0].length();
        int min = words[0].length();
        for (int i = 0; i < words.length; i++) {
            int len = words[i].length();
            if (len > max) {
                max = len;
            }
            if (len < min) {
                min = len;
            }
        }
        int diff = max - min;
        System.out.println(diff);
   }
}

    

 


        

     

        


