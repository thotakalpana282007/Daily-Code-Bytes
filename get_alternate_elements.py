arr = list(map(int, input("Enter array elements: ").split()))

result = []

for i in range(len(arr)):
    if i % 2 == 0:
        result.append(arr[i])

print("Alternate elements:", result)
