import sys
def star(a,p,r):
  if(p<r):
    no=(r-p+1)//3
    q=p+no 
    to(a,q,q+no,no*3)
    star(a,p,q-1)
def to(a,p,q,x):
  no1=0
  no2=0
  while no1<len(a):
    while no2<len(a):
      for i in range(p+no1,q+no1):
        for j in range(p+no2,q+no2):
          a[i][j]=" "
      for i in range(p+no2,q+no2):
        for j in range(p+no1,q+no1):
          a[i][j]=" "
      no2+=x
    no1+=x
    no2=0
n=int(sys.stdin.readline())
arr=[["*"]*n for _ in range(n)]
star(arr,0,n-1)
for i in range(n):
  print(''.join(arr[i]))