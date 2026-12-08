import sys
def stack(arr, num):
  match arr[0]:
    case 1:
      num.append(arr[-1])
    case 2:
      if len(num)==0:
        print(-1)
      else:
        print(num[-1])
        del num[-1]
    case 3:
      print(len(num))
    case 4:
      if len(num)==0:
        print(1)
      else:
        print(0)
    case 5:
      if len(num)!=0:
        print(num[-1])
      else:
        print(-1)

n=int(sys.stdin.readline())
num=[]
for i in range(n):
  data=list(map(int, sys.stdin.readline().split()))
  stack(data,num)