import java.util.Arrays;

public class SubsequenceCounterCompleted {

  // Record to encapsulate subsequence checking logic
  private record SubsequenceChecker(String target) {
    boolean isSubsequence(String pattern) {
      var index = 0;
      for (var c : target.toCharArray()) {
        if (index < pattern.length() && pattern.charAt(index) == c) {
          index++;
        }
      }
      return index == pattern.length();
    }

    void printCheck(String pattern) {
      if (isSubsequence(pattern)) {
        System.out.println(pattern + " is a subsequence of " + target);
      } else {
        System.out.println(pattern + " is NOT a subsequence of " + target);
      }
    }
  }

  public static void main(String[] args) {
    var s = "abcde";
    var stringArr = new String[]{"a", "acd", "ace"};
    var seqNumber = sequenceCounter(stringArr, s);
    System.out.println("Number of subsequences in " + s + " is: " + seqNumber);
  }

  private static int sequenceCounter(String[] stringArr, String s) {
    var checker = new SubsequenceChecker(s);
    return (int) Arrays.stream(stringArr)
        .peek(checker::printCheck)
        .filter(checker::isSubsequence)
        .count();
  }
}