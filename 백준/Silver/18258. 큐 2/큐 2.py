import sys
from collections import deque
n=int(sys.stdin.readline())
que=deque()
for i in range(n):
  read=list(sys.stdin.readline().split())
  match read[0]:
    case 'push':
      que.append(read[1])
    case 'pop':
      if len(que)==0:
        print(-1)
      else:
        print(que[0])
        del que[0]
    case 'size':
      print(len(que))
    case 'empty':
      if len(que)==0:
        print(1)
      else:
        print(0)
    case 'front':
      if len(que)==0:
        print(-1)
      else:
        print(que[0])
    case 'back':
      if len(que)==0:
        print(-1)
      else:
        print(que[-1])
