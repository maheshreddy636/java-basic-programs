# Algorithms in Java

[Range queries](#repeat-queries) · [Two pointers](#two-pointers-three-decisions) · [Test runs](../../actions)

## Repeat queries

A device sends readings in file order. Its clock can go backwards, so one timestamp can appear many times. Given a window of rows, **how many distinct timestamps occur at least twice inside the window?** Twelve rows with one timestamp count as one repeated key.

This practice problem came from [a real log audit](https://github.com/maheshreddy636/signal-postmortem/tree/main/research). Try it before opening the [Java solution](RepeatQueries.java).

### Input and output

Read `n q`, then `n` signed 64-bit keys in order, followed by `q` inclusive, one-based ranges `L R`. Print one count per line, in query order. Assume 1 ≤ n, q ≤ 200,000 and 1 ≤ L ≤ R ≤ n.

| Keys | Range | Repeated keys | Answer |
| --- | --- | --- | ---: |
| 10 20 10 10 30 20 30 | 1–7 | 10, 20, 30 | 3 |
| Same input | 2–5 | 10 | 1 |
| Same input | 4–4 | None | 0 |

### Why a Fenwick tree works

Group queries by their right endpoint. Sweep from left to right. Each key that has appeared twice or more contributes exactly one mark at its second most recent occurrence. When the key appears again, erase the old mark and put a mark at the previous occurrence.

After reading position R, a key appears at least twice in [L, R] precisely when its mark is at or after L. Its latest occurrence must also be in that range. Sum the marks with `prefix(R) - prefix(L - 1)`. Marking every occurrence except the first would overcount keys that appear three times.

The ordered map and Fenwick updates cost O(log n) per reading. Each query takes two prefix sums. Total time is O((n + q) log n), with O(n + q) space. All queries must be available before the sweep.

### Reproduce the checks

Run from this directory with a JDK 11 or newer.

```sh
mkdir -p classes
javac --release 11 -d classes *.java tests/*.java
java -cp classes RepeatQueries < tests/repeats.in
java -Xmx128m -cp classes RepeatChecks
java -cp classes TwoPointerChecks
```

[RepeatChecks](tests/RepeatChecks.java) compares every nonempty range of every array of length 0–9 over {-1, 0, 1} with a fresh frequency map. That covers **1,203,123 ranges on 29,524 arrays**. Separate checks cover signed 64-bit limits, invalid ranges and 200,000 queries on 200,000 elements. [Sample output](tests/repeats.out)

An optional [Python check](tests/check_nab.py) compares Java with Counter on the seven realKnownCause files from [Numenta NAB](https://github.com/numenta/NAB/tree/ea702d75cc2258d9d7dd35ca8e5e2539d71f3140/data/realKnownCause). With that checkout and Python 3.9+, run `python3 tests/check_nab.py /path/to/NAB`. One whole-file and 100 seeded queries per file gave 707 matches. The machine log has 12 repeated timestamps and the server latency log has one.

These are automated tests of a practice problem. No contest submission is involved.

## Two pointers, three decisions

| Command | Output | Why the pointer can move |
| --- | --- | --- |
| `java TwoPointerLab.java container 1 4 3 1 5` | `12` | Keeping the shorter wall while reducing the width cannot improve the area. |
| `java TwoPointerLab.java rain 0 1 0 1 2 1 0 2 0 1` | `5` | The smaller known boundary determines how much water the next position can hold. |
| `java TwoPointerLab.java squares -7 -3 0 2 6` | `[0, 4, 9, 36, 49]` | The largest absolute value is at one end. Fill the output from the back. |

The first two commands accept non-negative heights. The third accepts sorted signed integers. All three run in O(n) time and use O(1) extra space apart from the returned squares. They use 64-bit arithmetic for areas, totals, and squared values.

### Check the reasoning

The test program compares both water algorithms against direct calculations on every array of length 0 through 6 with heights 0 through 4. It also converts each array to sorted signed input and compares the square result with square-then-sort. Additional cases exercise integer limits and invalid inputs.

```sh
javac -d . TwoPointerLab.java tests/TwoPointerChecks.java
java TwoPointerChecks
```

## Other exercises

| Program | Run | What to try |
| --- | --- | --- |
| Random string generator | `java SimplePasswordGenerator.java` | Enter a length of 12. The result contains at least one lowercase letter, uppercase letter, and digit. |
| Multiples of 9 and 3 | `java MultiplesOf9And3.java` | Enter `1 3 9 10 18 21 27 28 35 36`. The result is `9,18,27,36`. |

The generator samples with `SecureRandom` and shuffles the characters with Fisher–Yates. The multiples exercise only needs to check divisibility by 9, since every multiple of 9 is also divisible by 3.
