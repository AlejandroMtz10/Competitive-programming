import sys

for line in sys.stdin:
    line = line.strip()
    if line:
        n = int(line)
        print(n - 1)
