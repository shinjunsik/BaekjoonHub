from collections import Counter
import sys
import statistics as st

n=int(sys.stdin.readline())
nums=[]
for i in range(n):
  nums.append(int(sys.stdin.readline()))
nums.sort()
no = Counter(nums)
best=no.most_common()

print(round(sum(nums)/n))
print(st.median(nums))
if len(best)>1 and best[0][1]==best[1][1]:
  print(best[1][0])
else:
  print(best[0][0])
print(max(no.keys())-min(no.keys()))