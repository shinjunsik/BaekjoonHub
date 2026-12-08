import sys
def hanoi(n,fr,by,to):
  if n==0: return
  hanoi(n-1,fr,to,by)
  print(fr,to)
  hanoi(n-1,by,fr,to)
n=int(sys.stdin.readline())
print(2**n-1)
hanoi(n,1,2,3)