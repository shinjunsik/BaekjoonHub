import sys
from collections import deque
def pr(n):
  no=len(deck)
  match n:
    case 3:
      if no!=0:
        print(deck[0])
        deck.popleft()
      else:
        print(-1)
    case 4:
      if no!=0:
        print(deck[-1])
        deck.pop()
      else:
        print(-1)
    case 5:
      print(len(deck))
    case 6:
      print(1 if no==0 else 0)
    case 7:
      if no!=0:
        print(deck[0])
      else:
        print(-1)
    case 8:
      if no!=0:
        print(deck[-1])
      else:
        print(-1)
n=int(sys.stdin.readline())
deck=deque()
for i in range(n):
  m=list(map(int, sys.stdin.readline().split()))
  match m[0]:
    case 1:
      deck.appendleft(m[1])
    case 2:
      deck.append(m[1])
    case _:
      pr(m[0])
