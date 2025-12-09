package sprint;

import java.util.List;
import java.util.stream.Collectors;


public class StreamPolice {
    //Create method
    public List<Integer> processNumbers(List<Integer> numbers) {
        //
        return numbers.stream()
            //No negative numbers
            .filter(n -> n >= 0)
            //Remove numbers that are divisible by 5 but not by 10 (e.g. 15, 5)
            //Retention condition: (Not divisible by 5) OR (Divisible by 10)
            .filter(n -> (n % 5 != 0) || (n % 10 == 0))
            //collect and get result
            .collect(Collectors.toList());
    }
}
