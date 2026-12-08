def check(s):
  cs=list(s)
  l=len(cs)
  c=0
  if cs.count('a')==0 and cs.count('e')==0 and cs.count('i')==0 and cs.count('o')==0 and cs.count('u')==0:
    return False
  for i in range(0,l-2,1):
    if cs[i] in ['a','e','i','o','u'] and cs[i+1] in ['a','e','i','o','u'] and cs[i+2] in ['a','e','i','o','u']:
      return False
    elif cs[i] not in ['a','e','i','o','u'] and cs[i+1] not in ['a','e','i','o','u'] and cs[i+2] not in ['a','e','i','o','u'] :
      return False
  for i in range(0,l-1,1):
    if cs[i]==cs[i+1]:
      if cs[i] not in ['o', 'e']:
        return False
  return True
while True:
  str=input()
  if str=='end':
    break
  if check(str)==True:
    print("<"+str+"> is acceptable.")
  else:
    print("<"+str+"> is not acceptable.")