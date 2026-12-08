import sys
n=int(sys.stdin.readline())
num=0
name=set([])
for i in range(n):
  str=sys.stdin.readline().strip()
  if str=='ENTER':
    name.clear()
    continue
  elif str in name:
    continue
  else:
    name.add(str)
    num+=1
print(num)