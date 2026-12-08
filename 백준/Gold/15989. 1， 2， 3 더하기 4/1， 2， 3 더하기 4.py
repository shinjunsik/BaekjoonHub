import sys
def count(n):
    dp = [0] * (n + 1)
    dp[0] = 1 
    for coin in [1, 2, 3]: 
        for x in range(coin, n + 1):
            dp[x] += dp[x - coin]
    print(dp[n])
t=int(sys.stdin.readline())
for i in range(t):
  n=int(sys.stdin.readline())
  count(n)