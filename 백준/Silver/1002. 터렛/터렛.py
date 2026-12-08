n=int(input())
for i in range(n):
  x1,y1,r1,x2,y2,r2=map(int,input().split())
  no=pow(x2-x1,2)+pow(y2-y1,2)
  d=pow(no,1/2)
  if d==0 and r1==r2:
    print(-1)
  elif r2+r1<d or abs(r2-r1)>d or (d==0 and r1!=r2):
    print(0)
  elif r1+r2==d or abs(r2-r1)==d:
    print(1)
  elif abs(r2-r1)<d and r2+r1>d:
    print(2)