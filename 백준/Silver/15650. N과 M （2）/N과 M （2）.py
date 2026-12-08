import sys
def back():
  if len(list)==m:
    print(*list)
  for i in range(1,n+1):
    if i not in list:
      if len(list)==0:
        list.append(i)
        back()
        list.pop()
      elif i>list[-1]:
        list.append(i)
        back()
        list.pop()
n,m=map(int, sys.stdin.readline().split())
list=[]
back()