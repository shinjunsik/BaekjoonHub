import sys

def place_queens(row, cols, diag1, diag2):
    global result
    if row == n:
        result += 1
        return
    
    for col in range(n):
        if col in cols or (row - col) in diag1 or (row + col) in diag2:
            continue
        cols.add(col)
        diag1.add(row - col)
        diag2.add(row + col)
        
        place_queens(row + 1, cols, diag1, diag2)
        
        cols.remove(col)
        diag1.remove(row - col)
        diag2.remove(row + col)

n = int(sys.stdin.readline())
result = 0
place_queens(0, set(), set(), set())
print(result)