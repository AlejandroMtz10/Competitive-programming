op = input().strip()

sum = 0.0
cont = 0

for i in range(12):
    for j in range(12):
        val = float(input())

        if i < 5 and j > i and (i + j) < 11:
            sum += val
            cont += 1

if op == 'S':
    print(f"{sum:.1f}")
elif op == 'M':
    avg = sum / cont
    print(f"{avg:.1f}")
