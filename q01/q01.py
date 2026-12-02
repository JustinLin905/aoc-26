MAX_ID = 1000
LEN_INPUT = 2008

with open("input.txt") as file:
    lines = [line.strip() for line in file]

count = [0] * MAX_ID

for line in lines:
    id_ = int(line)
    count[id_] += 1

freq = [[] for _ in range(LEN_INPUT)]
for id_ in range(len(count)):
    if count[id_] > 0:
        freq[count[id_]].append(id_)


# Bucket sort
def topK(freq, k=3):
    product = 1

    for i in range(len(freq) - 1, -1, -1):
        for id_ in freq[i]:
            product *= id_
            k -= 1

            if k == 0:
                return product


def bottomK(freq, k=3):
    product = 1

    for i in range(len(freq)):
        for id_ in freq[i]:
            product *= id_
            k -= 1

            if k == 0:
                return product


print(topK(freq))
print(bottomK(freq))
