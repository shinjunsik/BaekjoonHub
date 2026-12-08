d=[0]*100
def fibonacci(n):
  if(n==0):
    return 0
  elif(n==1):
    return 1
  if d[n]!=0:
    return d[n]
  d[n]=fibonacci(n-1)+fibonacci(n-2)
  return d[n]
t=int(input())
for i in range(t):
  n=int(input())
  if n==0:
    print(1,0)
  else:
    print(fibonacci(n-1),fibonacci(n))