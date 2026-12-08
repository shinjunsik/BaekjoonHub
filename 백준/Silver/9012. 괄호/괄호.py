import sys
n=int(sys.stdin.readline())
for i in range(n):
  str=sys.stdin.readline()
  arr=list(str)
  no=0
  for i in arr:
    if i=='(':
      no+=1
    elif i==')':
      no-=1
    if no<0:
      break
  if no==0:
    print("YES")
  else:
    print("NO")