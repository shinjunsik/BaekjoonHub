import sys
from collections import deque
n,k=map(int,sys.stdin.readline().split())
num=1
list=deque()
result=[]
for i in range(n):
  list.append(i+1)
while(len(list)>0):
  if num%k==0:
    result.append(list[0])
    list.popleft()
  else:
    list.rotate(-1)
  num+=1 
print('<' + ', '.join(map(str, result)) + '>')