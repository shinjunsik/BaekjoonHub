import sys
def back():
  if len(list)==m:
    print(*list)
  for i in range(1,n+1):
    if len(list)<m:
      list.append(i)
      back()
      list.pop()
n,m=map(int, sys.stdin.readline().split())
list=[]
back()