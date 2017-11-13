# Dynamic programming in Java

## House Robber — top-down memoization

Let H(i) be the most money available from houses 0 through i without taking adjacent houses. Either skip house i for H(i − 1), or take it for its value plus H(i − 2). Cache the larger total. A prefix ending before index zero contributes zero. For [2, 7, 9, 3, 1], taking 2, 9, and 1 yields 12.

## Coin Change — bottom-up tabulation

Let C(s) be the fewest coins that make sum s using unlimited copies of positive denominations. Start with C(0) = 0. For each larger sum, try each possible last coin c and minimize 1 + C(s − c) over reachable smaller sums. Return -1 if the amount is unreachable. With coins [1, 3, 4], the best way to make 6 is 3 + 3.

## Longest Common Subsequence — rolling rows

Let L(i, j) be the longest common subsequence length of the first i and j characters of two strings, measured in Java UTF-16 code units. An empty prefix gives zero. When the last characters match, take 1 + L(i − 1, j − 1). Otherwise take the larger of L(i − 1, j) and L(i, j − 1). Fill rows from left to right. Only the previous and current rows are needed to compute the length. For abcde and ace, the answer is 3.

## Big O complexity

| Example | Worst-case time | Auxiliary space |
| --- | --- | --- |
| House Robber, n houses | O(n) | O(n) for the cache and recursion stack |
| Coin Change, amount A and d denominations | O((A + 1)(d + 1)) | O(A + 1) |
| Longest Common Subsequence, nonempty strings of lengths m and n | O(mn) | O(min(m, n)) |

Coin Change is pseudo-polynomial because its running time depends on the numeric amount. An empty string makes the subsequence result zero immediately.

## Run

```sh
javac DynamicProgramming.java
java DynamicProgramming
```

Expected output

```text
12
2
3
```
