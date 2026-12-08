public class Lab1_Z2 {
    public static void main(String[] args) {  //перебираем аргументы в обратном порядке
        for (int i = args.length - 1; i >= 0; i--) {
            String word = args[i];
            StringBuilder reversed = new StringBuilder();
            //перебираем символы слова с конца
                for (int j = word.length() - 1; j >= 0; j--) {
                    reversed.append(word.charAt(j));
                } System.out.println(reversed + " ");
        }
    }
}
