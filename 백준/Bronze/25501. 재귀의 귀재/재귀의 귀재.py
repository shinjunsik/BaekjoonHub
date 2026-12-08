import sys
from operator import eq
def recursion(s,l,r,count):
  count+=1
  if l>=r:
    print(1,count)
    return
  elif eq(s[l],s[r])==False:
    print(0,count)
    return
  else: return recursion(s,l+1,r-1,count)
def isPalindrom(s):
  return recursion(s,0,len(s)-2, 0)
t=int(sys.stdin.readline())
for i in range(t):
  s=sys.stdin.readline()
  isPalindrom(s)