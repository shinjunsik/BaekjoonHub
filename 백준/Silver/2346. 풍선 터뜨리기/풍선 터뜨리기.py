import sys
from collections import deque
n=int(sys.stdin.readline())
arr=deque(enumerate(map(int,sys.stdin.readline().split())))

for i in range(n):
  result=arr.popleft()
  print(result[0]+1, end=' ')
  if result[1]>0:
    arr.rotate(-(result[1]-1))
  else:
    arr.rotate(-result[1])