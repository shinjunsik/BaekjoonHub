import sys
def back():
  if len(list)==m:
    print(*list)
  for i in range(1,n+1):
    if len(list)<m:
      if len(list)==0 or list[-1]<=i:
        list.append(i)
        back()
        list.pop()
n,m=map(int, sys.stdin.readline().split())
list=[]
back()