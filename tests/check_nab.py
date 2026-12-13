"""Check Java query results on a local Numenta NAB checkout. Python 3.9+."""
import collections
import csv
import datetime as dt
from pathlib import Path
import random
import subprocess
import sys

rng = random.Random(636)
checks = total = 0
files = sorted((Path(sys.argv[1]) / "data/realKnownCause").glob("*.csv"))
if len(files) != 7:
    raise ValueError("Expected seven realKnownCause files")
for file in files:
    with file.open(encoding="utf8", newline="") as stream:
        keys = [
            int(dt.datetime.fromisoformat(row["timestamp"]).replace(
                tzinfo=dt.timezone.utc).timestamp()) for row in csv.DictReader(stream)
        ]
    total += len(keys)
    queries = [(1, len(keys))]
    queries.extend(sorted(rng.sample(range(1, len(keys)+1), 2)) for _ in range(100))
    data = f"{len(keys)} {len(queries)}\n" + " ".join(map(str, keys)) + "\n"
    data += "".join(f"{left} {right}\n" for left, right in queries)
    values = list(map(int, subprocess.check_output(
        ["java", "-cp", "classes", "RepeatQueries"], input=data.encode()).split()))
    expected = [
        sum(n > 1 for n in collections.Counter(keys[left-1:right]).values())
        for left, right in queries
    ]
    if values != expected:
        raise AssertionError(file.name)
    print(file.name, values[0], "repeated timestamps")
    checks += len(values)
print(total, "rows,", checks, "ranges verified")
