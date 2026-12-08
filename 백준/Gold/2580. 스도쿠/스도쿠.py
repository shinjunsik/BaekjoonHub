import sys
def sudoku(a,row,col):
  if row==9: 
    for i in a: print(*i)
    exit()
  if a[row][col]==0:
    for i in range(1,10):
      if check(a,i,row,col):
        a[row][col]=i
        if col==8: sudoku(a,row+1,0)
        else: sudoku(a,row,col+1)
        a[row][col]=0 
  else:
    if col==8: sudoku(a,row+1,0)
    else: sudoku(a,row,col+1)
def check(a,no,row,col):
  ccol,crow=(col//3)*3,(row//3)*3
  for i in range(9):
    if a[i][col]==no or a[row][i]==no:
      return False
  for i in range(ccol,ccol+3):
    for j in range(crow,crow+3):
      if a[j][i]==no:
        return False
  return True
arr=[]
for i in range(9): arr.append(list(map(int,sys.stdin.readline().split())))
sudoku(arr,0,0)