import sys
n=int(sys.stdin.readline())
a=list(map(int, sys.stdin.readline().split()))
b=list(map(int, sys.stdin.readline().split()))
queue=[]
for i in range(n):
  if a[i]==0:
    queue.append(b[i])
queue.reverse()
m=int(sys.stdin.readline())
c=list(map(int, sys.stdin.readline().split()))
queue.extend(c)
for i in range(m):
  print(queue[i], end=" ")