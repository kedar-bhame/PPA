import pandas as pd

data = {
    "RollNo": [1, 2, 3, 4, 5],
    "Name": ["Amit", "Neha", "Ravi", "Pooja", "Sneha"],
    "Course": ["MSc", "MSc", "MSc", "MSc", "MSc"],
    "Marks": [85, 65, 90, 72, 55]
}



# 1. DataFrame creation
df = pd.DataFrame(data)

# 2. Filtering students scoring above 70
above_70 = df[df["Marks"] > 70]
print("Students scoring above 70:")
# print(above_70)
for _, row in above_70.iterrows():
    print(f"{row['Name']}   {row['Marks']}")

print()

# 3. Sorting by Marks in descending order
sorted_df = df.sort_values(by="Marks", ascending=False)
print("Sorted by Marks (descending):")
for _, row in sorted_df.iterrows():
    print(f"{row['Name']}   {row['Marks']}")

print()

# 4. Class average
class_avg = df["Marks"].mean()
print(f"Class Average: {class_avg}")
# ```[cite: 1]

### Key Mechanics & Edge Cases
# * **Boolean Masking (`df["Marks"] > 70`)**: Evaluates element-wise across the `Marks` `Series` to produce a boolean `Series`, then indexes `df` to retain only rows where the condition is `True`[cite: 1]. Using strict `>` excludes exact boundary values (`70`); change to `>=` if `70` should be included.
# * **Columnar Storage & `iterrows()`**: Pandas `DataFrame` stores columns as contiguous underlying arrays/blocks rather than row-wise structs, so `iterrows()` reconstructs a `Series` per row (which can coerce mixed dtypes within a single row). For large datasets, vectorized operations or `.itertuples()` avoid per-row `Series` construction overhead.
# * **Sorting Without Mutation**: `sort_values(..., ascending=False)` returns a new sorted `DataFrame` by default (`inplace=False`), keeping the original `df` order intact; `NaN` values are placed at the end by default (`na_position='last'`).
# * **Mean Calculation (`df["Marks"].mean()`)**: Computes the arithmetic mean over non-null values by default (`skipna=True`), returning a floating-point value (`73.4` here)[cite: 1].

# Want to inspect the generated `Series` / `DataFrame` internal attributes (like `.dtypes` or `._mgr`) or try a version without row loops?