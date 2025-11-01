=====================================================================

Java DSA by Telusko(https://youtu.be/4_HOnhB64Dg?si=HF9R60kgGecPauEd)

=====================================================================

Note -> whenever u write think about steps u required.
Why DSA?
Reduce cost
faster api

What is DSA?
organize and store data in multiple way.
Algorithms: Steps which write to solve an algorithms.

What is ADT?
Primitive Datatype -> int,float,string,boolean,etc.
Abstract Datatype -> want to store physical thing in virtual world.
        Whenever you have datatype and u can also perform operations on them, we called is as Abstract.
        class -> template or blueprint to create an object.
        Eg. Array, List, graph, tree, etc.

Array -> int[] nums = {5,6,7,8,9};
        int[] newArray = new int[size];
        operation perform on array-> 
            Search, 
            insert, 
            update, 
            delete,
            Sorted an array
Queue -> first is last out.
Stack -> last in first out.

Time Complexity:
Big O notation
Complexity Chart:  O(1) < O(log n) < O(n) < O(nlogn) < O(n^2) < O(2^n) < O(n!)


1) Searching an element in a sorted array?

    Linear Search:
        Time Complexity: O(n)
        int[] arr = {5,7,9,12,17};
        target = 12;

        procedure LinearSearch(A: list of items, target: item to search for)
            n = length(A)
            for i from 0 to n-1
                if A[i] equals target then
                    return i
                end if
            end for
            return -1
        end procedure

    Binary Search:
        Time Complexity: O(log n) -> in betwee O(1) to O(n)
        No. of operations is lesser than linear search.
        int[] arr = {5,6,8,9,12,13,17};
        target = 8;

        procedure BinarySearch(A: list of sorted items, target: item to search for)
            left = 0
            right = length(A) - 1

            while left <= right
                mid = (left + right) / 2
                if A[mid] equals target then
                    return mid
                else if A[mid] < target then
                    left = mid + 1
                else
                    right = mid - 1
                end if
            end while

            return -1
        end procedure

=================================================
Sorting
=================================================

Bubble sort -> 
    create a bubble
    compare two values at a time.
    Not efficient alog.
    O(n^2)

Selection sort ->
    reducing no. of steps.
    we wont swap each element everytme like bubble sort.
    find min. and max value from an array and put it at start.
    O(n^2)

Insertion sort ->
    Insertion sort usually performs better on small or nearly sorted arrays.

Quick sort ->
O(nlogn)
Divide and Conquer -> Divide and Conquer algorithm.
It divides the array into smaller parts, sorts them individually, and then combines the results.

Pick a pivot element.
Put all smaller elements to the left of the pivot.
Put all larger elements to the right of the pivot.
Then recursively sort the left and right parts.

// 5 3 6 1 4 2
// pi=2(always last value) j=0 i=-1
            
Merge Sort -> uses divide and conquer technique
Divide → Split the array into two halves.
Conquer → Sort each half recursively.
Combine (Merge) → Merge the two sorted halves into one sorted array.

Step-by-Step

Suppose we have this array:
[6, 3, 9, 5, 2, 8]

Step 1 – Divide
[6, 3, 9]   [5, 2, 8]

Step 2 – Divide again
[6] [3, 9]   [5] [2, 8]

Step 3 – Divide until single elements
[6] [3] [9] [5] [2] [8]

Step 4 – Merge and sort
[3, 6, 9]   [2, 5, 8]

Step 5 – Final merge
[2, 3, 5, 6, 8, 9]

✅ Sorted!

=================================================
Linked List
=================================================






















