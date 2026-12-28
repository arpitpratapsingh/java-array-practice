# Java Array Practice

33 Java exercises grouped by the technique used in each solution. Follow the folders in order or jump straight to [Two Pointers](06_Two_Pointers/).

## Run an exercise

From the repository root with JDK 21 installed, run

```sh
java 06_Two_Pointers/ReverseAnArray.java
```

Each file keeps its original class name and uses the default package.

## Practice index

### [01 · Traversal and Filtering](01_Traversal_and_Filtering/)

Scan each value and decide which ones to print.

- [EvenElementsInAnArray](01_Traversal_and_Filtering/EvenElementsInAnArray.java)
- [OddElementsInAnArray](01_Traversal_and_Filtering/OddElementsInAnArray.java)
- [PrimeElementsInAnArray](01_Traversal_and_Filtering/PrimeElementsInAnArray.java)

### [02 · Search and Extremes](02_Search_and_Extremes/)

Track a target, a minimum or a maximum during one scan.

- [FindTargetElement](02_Search_and_Extremes/FindTargetElement.java)
- [Smallest](02_Search_and_Extremes/Smallest.java)
- [Biggest](02_Search_and_Extremes/Biggest.java)
- [BiggestElementInAnArray](02_Search_and_Extremes/BiggestElementInAnArray.java)
- [CheckIfAscending](02_Search_and_Extremes/CheckIfAscending.java)

### [03 · Array Math](03_Array_Math/)

Use arithmetic to find a missing value or transform each element.

- [MissingElement](03_Array_Math/MissingElement.java)
- [ReplaceElementsWithSumOfTheirDigits](03_Array_Math/ReplaceElementsWithSumOfTheirDigits.java)

### [04 · Sorting and Ranking](04_Sorting_and_Ranking/)

Compare and swap values, then use their positions to find ranks.

- [SimpleSorting](04_Sorting_and_Ranking/SimpleSorting.java)
- [NthBiggestAndSmallestElement](04_Sorting_and_Ranking/NthBiggestAndSmallestElement.java)

### [05 · Nested Loops](05_Nested_Loops/)

Compare pairs or shift values using repeated swaps.

- [PrintPairWhoseSumIsTarget](05_Nested_Loops/PrintPairWhoseSumIsTarget.java)
- [MoveZeroesToTheEnd](05_Nested_Loops/MoveZeroesToTheEnd.java)

### [06 · Two Pointers](06_Two_Pointers/)

Move inward from opposite ends or keep separate read and write positions.

- [ReverseAnArray](06_Two_Pointers/ReverseAnArray.java)
- [MoveZeroesToTheFront](06_Two_Pointers/MoveZeroesToTheFront.java)

### [07 · Merging](07_Merging/)

Copy two inputs into one array, alternate elements or remove duplicates.

- [MergingOfTwoArrays](07_Merging/MergingOfTwoArrays.java)
- [Test](07_Merging/Test.java) — concatenate arrays using two loops
- [MergeInZigZag](07_Merging/MergeInZigZag.java)
- [MergeTwoSortedArrays](07_Merging/MergeTwoSortedArrays.java) — copies both arrays in sequence without comparing values
- [MergeTwoSortedOrderByRemovingDuplicates](07_Merging/MergeTwoSortedOrderByRemovingDuplicates.java)

### [08 · Frequency and Duplicates](08_Frequency_and_Duplicates/)

Count occurrences and distinguish repeated values from unique ones.

- [FrequencyOfTheElements](08_Frequency_and_Duplicates/FrequencyOfTheElements.java)
- [MostRepeatedElement](08_Frequency_and_Duplicates/MostRepeatedElement.java)
- [FirstDuplicate](08_Frequency_and_Duplicates/FirstDuplicate.java)
- [FirstThreeDuplicatedElements](08_Frequency_and_Duplicates/FirstThreeDuplicatedElements.java)
- [FirstUniqueElement](08_Frequency_and_Duplicates/FirstUniqueElement.java)
- [PrintUniqueElements](08_Frequency_and_Duplicates/PrintUniqueElements.java)
- [RemoveDuplicateElements](08_Frequency_and_Duplicates/RemoveDuplicateElements.java)

### [09 · Subarrays](09_Subarrays/)

Choose start and end indices and examine contiguous ranges.

- [PrintAllContiguousSubArray](09_Subarrays/PrintAllContiguousSubArray.java)
- [MaxLengthOfContigousSubarray](09_Subarrays/MaxLengthOfContigousSubarray.java)

### [10 · Consecutive Runs](10_Consecutive_Runs/)

Check whether adjacent values increase by one before extending a run.

- [PrintSubarraysWhereElementsAreConscutive](10_Consecutive_Runs/PrintSubarraysWhereElementsAreConscutive.java)
- [MaxLengthOfContiSubArray](10_Consecutive_Runs/MaxLengthOfContiSubArray.java)
- [MaxSumOfSubarray](10_Consecutive_Runs/MaxSumOfSubarray.java)

## Compare approaches

- Compare [moving zeroes to the end](05_Nested_Loops/MoveZeroesToTheEnd.java) with [moving them to the front](06_Two_Pointers/MoveZeroesToTheFront.java). How many times can each element move?
- Try the [pair sum exercise](05_Nested_Loops/PrintPairWhoseSumIsTarget.java) on sorted input. When the sum is too small, which pointer should move?
