# Java fundamentals

A two-pointer lab compares three linear scans of an array. Two shorter console exercises cover random selection and divisibility. All examples run from the repository root with JDK 11 or newer.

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
