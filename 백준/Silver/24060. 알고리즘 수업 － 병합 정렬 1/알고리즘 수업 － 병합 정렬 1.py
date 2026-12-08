import sys
def merge_sort(a,p,r):
  if(p<r):
    q=(p+r)//2
    merge_sort(a,p,q)
    merge_sort(a,q+1,r)
    merge(a,p,q,r)
def merge(a,p,q,r):
  global count
  i=p 
  j=q+1 
  tmp=[]
  while(i<=q and j<=r):
    if a[i]<=a[j]:
      tmp.append(a[i])
      i+=1 
    else:
      tmp.append(a[j])
      j+=1 
  while i<=q:
    tmp.append(a[i])
    i+=1 
  while j<=r:
    tmp.append(a[j])
    j+=1 
  i=p 
  for t in range(len(tmp)):
    a[i]=tmp[t]
    count+=1 
    if count==k:
      print(tmp[t])
    i+=1
n,k=map(int,sys.stdin.readline().split())
a=list(map(int, sys.stdin.readline().split()))
count=0
merge_sort(a,0,len(a)-1)
if k>count:
  print(-1)