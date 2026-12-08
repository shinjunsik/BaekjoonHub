n=int(input())
m=int(input())
arr=list(map(int,input().split()))
result=0
for i in arr:
  if m-i in arr:
    result+=1
print(result//2)