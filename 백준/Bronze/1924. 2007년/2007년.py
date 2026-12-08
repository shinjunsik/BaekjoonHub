x,y=map(int,input().split())
if x==9:
  week=(x-1)*30+x//2-1+y
elif x==11:
  week=(x-1)*30+x//2-1+y
elif x>=3:
  week=(x-1)*30+x//2-2+y
elif x==2:
  week=31+y;
else:
  week=y
def switch(no):
  return {1:"MON", 2:"TUE", 3:"WED", 4:"THU", 5:"FRI", 6:"SAT", 0:"SUN"}.get(no);
print(switch(week%7))