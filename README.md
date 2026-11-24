# LeetCode practice

Problems are grouped by technique, with one folder per problem. Start with the [four selected exercises](PRACTICE.md).

| Technique | Problem | Code |
| --- | --- | --- |
| Two pointers | 9. Palindrome Number — Easy | [Starter](two-pointers/0009-palindrome-number/PalindromeNumber.java) |
| Expand around center | 5. Longest Palindromic Substring — Medium | [Starter](expand-around-center/0005-longest-palindromic-substring/LongestPalindromicSubstring.java) |
| String matching | 28. First Occurrence in a String — Easy | [Starter](string-matching/0028-first-occurrence/FirstOccurrence.java) |
| String matching | 686. Repeated String Match — Medium | [Starter](string-matching/0686-repeated-string-match/RepeatedStringMatch.java) |
| Candidate generation | 564. Find the Closest Palindrome — Hard | [Starter](candidate-generation/0564-closest-palindrome/ClosestPalindrome.java) |
| String matching | Non-overlapping prefix/suffix — Custom | [Statement](string-matching/non-overlapping-prefix-suffix/README.md) · [Starter](string-matching/non-overlapping-prefix-suffix/NonOverlappingPrefixSuffix.java) · [Solution](string-matching/non-overlapping-prefix-suffix/LongestPrefixSuffix.java) |
| Prefix sum | 560. Subarray Sum Equals K | [Walkthrough](prefix-sum/0560-subarray-sum-equals-k/README.md) · [Code](prefix-sum/0560-subarray-sum-equals-k/SubarraySumEqualsK.java) |
| Dynamic programming | 322. Coin Change | [Solution](dynamic-programming/0322-coin-change/CoinChange.java) |
| Dijkstra | 743. Network Delay Time | [Code](dijkstra/0743-network-delay-time/NetworkDelayTime.java) |

Folders indicate the technique to practice; a problem can have other valid approaches. General notes are in [CHEATSHEET.md](CHEATSHEET.md).

## Run locally

From the repository root, with Java 11 or newer:

```sh
java two-pointers/0009-palindrome-number/PalindromeNumber.java
```

Use the path to the Java file you want to run. Unfinished starters throw an exception until you implement the method.

For LeetCode submission, copy your method into its provided `Solution` class and remove `static` if present. Leave out the local `main` and `check` helpers.
