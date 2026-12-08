size=int(input());
nl=set(map(int, input().split()));
ss=int(input());
num=list(map(int,input().split()));
for i in num:
  if i in nl:
    print("1");
  else:
    print("0");