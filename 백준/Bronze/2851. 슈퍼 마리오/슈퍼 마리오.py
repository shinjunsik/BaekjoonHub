sum=0
result=0
for i in range(10):
  sum+=int(input());
  if(sum>=100):
    if(sum-100)>(100-result):
      break
    else:
      result=sum
      break
  result=sum
print(result)