import numpy as np

marks = [
    [78,85,90],
    [65,70,75],
    [88,92,80],
    [55,60,58],
    [90,95,93]
]

arr = np.array(marks)
print(arr)
print(arr.sum(axis=1))
print(arr.mean(axis=1))