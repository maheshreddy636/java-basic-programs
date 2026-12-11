# Java fundamentals

Two console exercises cover arrays, loops, random selection, and integer arithmetic. From the repository root, run either exercise with JDK 11 or newer.

| Program | Run | What to try |
| --- | --- | --- |
| Random string generator | `java SimplePasswordGenerator.java` | Enter a length of 12. The result contains at least one lowercase letter, uppercase letter, and digit. |
| Multiples of 9 and 3 | `java MultiplesOf9And3.java` | Enter `1 3 9 10 18 21 27 28 35 36`. The result is `9,18,27,36`. |

The generator samples with `SecureRandom` and shuffles the characters with Fisher–Yates. The multiples exercise only needs to check divisibility by 9, since every multiple of 9 is also divisible by 3.
