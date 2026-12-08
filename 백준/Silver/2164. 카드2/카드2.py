import sys
from collections import deque
n=int(sys.stdin.readline())
no=deque()
for i in range(n):
  no.append(i+1)
while(len(no)!=1):
  no.popleft()
  no.rotate(-1)
print(no[0])