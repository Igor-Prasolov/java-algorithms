package IgorPrasolov.Wengrow.array.zadaniya;

import java.util.HashMap;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;


public class MissingLetter {
    public static void missingLetter(String s) {

        String st = "qazwsxedcrfvtgbyhnujmikolp";

        Set<Character> charSet = new HashSet<>();
        for (char v : s.toCharArray()) {
            charSet.add(v);
        }
        System.out.println(charSet);

        for (char v : st.toCharArray()) {
            if (!charSet.contains(v)) {
                System.out.println(v);
            }
        }

    }

    public static void main(String[] args) {
        String s = "the quick brown box jumps over a lazy dog";
        missingLetter(s);
    }
}
