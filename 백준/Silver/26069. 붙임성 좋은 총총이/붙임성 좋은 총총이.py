import sys
n=int(sys.stdin.readline())
dance=set([])
dance.add('ChongChong')
for i in range(n):
  name1, name2=sys.stdin.readline().split()
  if name1 in dance:
    dance.add(name2)
  elif name2 in dance:
    dance.add(name1)
print(len(dance))