import sys
def check(arr):
  c=[]
  for i in arr:
    if i in '([':
      c.append(i)
    elif i==')':
      if len(c)==0:
        print("no")
        return
      if c[-1]!='(':
        print("no")
        return
      else:
        del c[-1]
    elif i==']':
      if len(c)==0:
        print("no")
        return
      if c[-1]!='[':
        print("no")
        return
      else:
        del c[-1]
  if len(c)==0:
    print("yes")
  else:
    print("no")
while(True):
  str=input()
  if str=='.':
    break
  check(list(str))
  