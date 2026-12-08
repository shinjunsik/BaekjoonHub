n=[1]*3
while True:
  n[0],n[1],n[2]=list(map(int, input().split()))
  best=0
  if(n[0]==0 and n[1]==0 and n[2]==0):
    break
  for i in range(3):
    if(n[i]>best):
      best=n[i]
      index=i
  sum=0
  for i in range(3):
    if(i!=index):
      sum+=pow(n[i],2);
  if(pow(best,2)==sum):
    print("right")
  else:
    print("wrong")