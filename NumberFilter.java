package sprint;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class NumberFilter {
    
    private final List<Integer> numbers;

    public NumberFilter(int count, long seed) {
        this.numbers = generateRandomNumbers(count, seed);
    }

    private List<Integer> generateRandomNumbers(int count, long seed) {
        List<Integer> randomNumbers = new ArrayList<>();
        Random random = new Random(seed);
        
        for (int i = 0; i < count; i++) {
            int randomNumber = random.nextInt(2001) - 1000; 
            randomNumbers.add(randomNumber);
        }
        return randomNumbers;
    }

    private boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        for (int i = 2; i * i <= number; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    public List<Integer> getAllPrimeNumbers() {
        List<Integer> primes = new ArrayList<>();
        for (int number : this.numbers) {
            if (isPrime(number)) {
                primes.add(number);
            }
        }
        return primes;
    }

    public List<Integer> getDivisibleBy3ButNot5() {
        List<Integer> result = new ArrayList<>();
        for (int number : this.numbers) {
            if (number % 3 == 0 && number % 5 != 0) {
                result.add(number);
            }
        }
        return result;
    }

    public List<Integer> getSortedRemainingNumbers() {
        List<Integer> remaining = new ArrayList<>();
        
        for (int number : this.numbers) {
            if (number % 3 != 0 && number % 5 != 0) {
                remaining.add(number);
            }
        }
        
        Collections.sort(remaining, Collections.reverseOrder());
        
        return remaining;
    }

    public double computeAverageOfRemainingNumbers() {
        List<Integer> remainingNumbers = getSortedRemainingNumbers();
        
        if (remainingNumbers.isEmpty()) {
            return 0.0;
        }
        
        long sum = 0;
        for (int number : remainingNumbers) {
            sum += number;
        }
        
        return (double) sum / remainingNumbers.size();
    }
}