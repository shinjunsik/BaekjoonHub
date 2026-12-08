from collections import Counter
import sys
n,m=map(int, sys.stdin.readline().split())
word=[]
for i in range(n):
  new=sys.stdin.readline().strip('\n')
  if len(new)>=m:
    word.append(new)
word.sort()
word.sort(key=len, reverse=True)
w2=Counter(word).most_common()
for key,num in w2:
  print(key)