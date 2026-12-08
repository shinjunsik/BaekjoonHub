import sys
from collections import defaultdict

n, k = map(int, sys.stdin.readline().split())
a = list(map(int, sys.stdin.readline().split()))

best = 0
left = 0
count_map = defaultdict(int)

for right in range(n):
    count_map[a[right]] += 1
    
    while count_map[a[right]] > k:
        count_map[a[left]] -= 1
        left += 1
        
    if right-left+1>best:
      best=right-left+1

print(best)