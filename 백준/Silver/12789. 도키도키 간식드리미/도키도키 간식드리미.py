import sys
n=int(sys.stdin.readline())
no=list(map(int, sys.stdin.readline().split()))
check="Nice"
sn=[0]
fn=1 
for i in no:
  if i==fn:
    fn+=1 
  elif fn==sn[-1]:
    while(fn==sn[-1]):
      sn.remove(fn)
      fn+=1
    if i==fn:
      fn+=1
    else:
      sn.append(i)
  else:
    sn.append(i)
sn.reverse()
for i in sn:
  if i==fn:
    fn+=1
if fn!=n+1:
  check="Sad"
print(check)