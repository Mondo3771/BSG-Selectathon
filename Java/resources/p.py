from collections import defaultdict

# Load words from file
with open(r"c:\Users\Administrator\Downloads\BSG Selectathon\Java\resources\Dictionary.txt", "r") as f:
    words = [line.strip().upper() for line in f if line.strip()]

# Filter only 4-letter words
words_len4 = [w for w in words if len(w) == 3]

# Group by sorted letters
anagram_groups = defaultdict(list)
for w in words_len4:
    key = "".join(sorted(w))
    anagram_groups[key].append(w)

# Keep only true anagram groups (more than 1 word)
true_anagram_groups = {k: v for k, v in anagram_groups.items() if len(v) > 1}

# Results
print("Number of anagram groups:", len(true_anagram_groups))
print("Total words in these groups:", sum(len(v) for v in true_anagram_groups.values()))
print("\nExample groups:")
for k, v in list(true_anagram_groups.items())[:10]:  # show first 10 groups
    print(v)