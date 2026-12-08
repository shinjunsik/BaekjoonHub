import sys
def kan(a, p, r):
  if(p<r):
    no=(r-p+1)//3
    q=p+no
    to(a,q,q+no)
    kan(a,p,q-1)
    kan(a,q+no,r)
def to(a,p,q):
  for i in range(p,q,1): 
    a[i]=" "
while True:
  try: n=int(sys.stdin.readline())
  except: break
  no=3**n
  arr=["-"]*no
  kan(arr, 0, no-1)
  print(''.join(arr))