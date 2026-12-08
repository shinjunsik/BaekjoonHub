n,m=map(int, input().split());
num=1
division=1
for i in range(n-m+1,n+1):
  num=num*i;
for i in range(1,m+1):
  division=division*i;
print(num//division);