n=int(input());
bn=format(n,'b');
bn_reverse=bn[::-1];
reverse=int(bn_reverse,2);
print(reverse);