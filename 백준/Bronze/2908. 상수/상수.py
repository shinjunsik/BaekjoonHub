no1, no2=map(int,input().split());
re1=int(str(no1)[::-1]);
re2=int(str(no2)[::-1]);
if re1>re2:
  print(re1);
else:
  print(re2);