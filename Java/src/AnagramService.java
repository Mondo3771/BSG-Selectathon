import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AnagramService {

    public List<AnagramCounter> compute(List<String> words) throws IOException {
        List<AnagramCounter>  output = new ArrayList<>(Arrays.asList());
        // Map<String, Integer> anagramGroups = new HashMap<>();
        
        List<String> sortedWords = new ArrayList<>();
        for (String word : words) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars); 
            sortedWords.add(new String(chars));
        }
        Collections.sort(sortedWords);

        for(int i = 0; i < sortedWords.size() - 1; i++){
            if (sortedWords.get(i).equals(sortedWords.get(i+1))){
                boolean found = false;
                for(AnagramCounter ac: output){
                    if (ac.getWordLength() ==sortedWords.get(i).length()){
                        int count = ac.getCount();
                        ac.setCount(count+1);
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    output.add(new AnagramCounter(sortedWords.get(i).length(), 1));
                }
            }
        }
        return output;
    }
}