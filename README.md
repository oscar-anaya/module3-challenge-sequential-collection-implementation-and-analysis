# Module 3 Programming Challenge: Sequential Collection Implementation and Analysis

## Project Information
Student Name: Oscar Anaya<br>
Course: CSC 223 - Data Structures and Algorithms<br>
Professor: Emilia Butu<br>
Java Version: OpenJDK 21.0.12.1<br>
Github link: https://github.com/oscar-anaya/module3-challenge-sequential-collection-implementation-and-analysis

---

## Selection requirement: Dynamic Array-Based List selection

### A dynamic array-based list format was chosen for this project, vs. a singly linked list, due to the project requirements below:
- Frequent append operations
- Occasional indexed access
- Preservation of logical order

The majority of inserted elements are expected to be appended at the end of the list. Time complexity for this operation is O(1) for array lists due to the append operation being amortized, and O(n) for linked lists. While including a tail reference for the singly linked list would achieve (1) append time complexity, the array-based list achieves it without this overhead.  Better efficiency of the array-based list for this operation is supported by the timed experiments from the lab. For the condition the singly linked lists' performance would shine, adding the elements at the beginning of the list, there is the contradictory requirement of preservation of the logical order. Therefore, an array-based setup is more efficient for this operation.

Furthermore, occasional indexed access is also a time complexity of O(1) for array lists, vs O(n) for singly linked list, since the singly linked list contains an access overhead as it needs to traverse the preceding indexes to reach the one being searched. This is the single deciding factor for choosing an array-based setup for this project.

### The requirements below do not represent a strong preference for either type of list:
- Sequential search
- Occasional positional insertion and removal

The time complexity for both of these requirements is O(n) for either type of list. The timed sequential collection experiment from the lab shows slightly better performance for the singly linked list for these operations, but I do not believe it is significant enough to choose preference over Array-based list. Particularly since the positional insertion and removal of elements is expected to be only occasional. 

**The project requirements do not mention a strong preference to remove objects from the beginning of the list. If this were the case, the singly linked list would take preference for this action, but due to the reasons above, it still would not be enough for a strong preference. Therefore, an Array-based list is chosen.**

---

## Functional requirements
| Column 1| Column 2 | Column 3
|:---:|:---|:---:
|FR-1:<br>Construction|Create a valid empty collection.<br>Set logical size to zero.<br>Establish all representation invariants.|Implemented|
|FR-2:<br>Size and emptiness|size() must return the maintained logical size.|isEmpty() must return size == 0.|Implemented|
|FR-3:<br>Indexed access|Return the element at a valid existing index.<br>Do not modify the collection.<br>Reject invalid indices.|Implemented|
|FR-4:<br>Replacement|Replace the element at a valid existing index.<br>Return the previous value.<br>Do not change size.|Implemented
|FR-5:<br>Append|Add the element after the current final logical element.<br>Preserve all earlier elements and their order.<br>Increase size by exactly one.|Implemented|
|FR-6:<br>Positional insertion|Allow positions from 0 through size.<br>Insert the new value at the requested position.<br>Preserve the relative order of existing elements.<br>Increase size by exactly one.|Implemented|
|FR-7:<br>Positional removal|Remove the element at a valid existing index.<br>Return the removed value.<br>Preserve the relative order of remaining elements.<br>Decrease size by exactly one.|Implemented|
|FR-8:<br>Search|Use null-safe logical equality.<br>Return the first matching index.<br>Return -1 when no match exists.<br>Do not change collection state.|Implemented|
|FR-9:<br>Clear|Remove all logical elements.<br>Set size to zero.<br>Restore a valid empty state.<br>Allow the collection to be reused afterward.|Implemented|


---

## Array-Based Requirements

|Column A|Column B|Column C|
|:---:|:---|:---:|
|Required class declaration|public class ArraySequentialCollection<E><br>implements SequentialCollection<E>{<br>}|Implemented|
|Required fields|private Object[] elements;<br>private int size;|Implemented|
|Required constructors|public ArraySequentialCollection()<br>public ArraySequentialCollection(int initialCapacity)<br><br>The default constructor must use a positive default capacity.<br>The explicit constructor must reject negative capacity.<br>Zero initial capacity must be supported.|Implemented|
|Required invariants|The backing array is not null.<br>0 <= size <= elements.length.<br>Logical elements occupy positions 0 through size - 1.<br>Element order in the list matches backing-array order.<br>Unused positions are not treated as logical elements.|Implemented|
|Growth policy|Grow only when the backing array is full.<br>Grow from zero capacity to capacity 1.<br>Otherwise double the current capacity.<br>Copy only logical elements.<br>Do not change size during resizing.|Implemented|
|Required capacity method|Add the following diagnostic method:<br>public int capacity()|Implemented|
|Required removal cleanup|After removal, clear the first unused array position:<br><br>size--;<br>elements[size] = null;|Implemented|

---

## Validation and Exception Requirements

|Column 1|Column 2|Column 3|
|:---:|:---|:---:|
|Existing-element index|The following methods require:<br>0 <= index < size<br><br>get(index)<br>set(index, element)<br>remove(index)|Implemented|
|Insertion index|The positional add method requires:<br><br>0 <= index <= size|Implemented|
|Exception type|Invalid collection indices must throw:<br>IndexOutOfBoundsException<br><br>A negative array initial capacity must throw:IllegalArgumentException|Implemented|
|Required helper distinction|Use separate helpers for existing-element indices and insertion positions.<br><br>private void checkElementIndex(int index)<br>private void checkInsertionIndex(int index)|Implemented|
|Invalid operations must not partially modify the collection.| |Implemented|

---

## JUnit Testing Requirements

Create a JUnit 5 test class containing at least 12 focused tests.

### Required shared tests

[x] New collection is empty.
[x] Append one element.
[x] Append several elements and preserve order.
[x] Insert at the beginning.
[x] Insert in the middle.
[x] Insert at the current size.
[x] Replace an element and return the previous value.
[x] Remove the first element.
[x] Remove a middle element.
[x] Remove the final element.
[x] Search returns the first matching index.
[x] Search returns -1 for a missing element.
[x] Null search and retrieval work correctly.
[x] Clear creates a reusable empty collection.
[x] Invalid indices throw the required exception.

### Additional array-specific tests

For Option A(Array-based list), include:

[x] Growth from zero capacity
[x] Append that triggers resizing
[x] Order preservation after resizing
[x] Multiple resizing events
[x] Capacity remains at least as large as size

---

## Implementation and Complexity Analysis

### Analysis table

|Operation|Best Case|Worst Case|Explanation|
|:---:|:---:|:---:|:---:|
|size()|Ω(1)|O(1)|The ArraySequentialCollection class maintains an int size field which gets updated as elements are added or removed. This is always a single operation, therefore worst-case complexity is O(1)|
|get(index)|Ω(1)|O(1)|In an array, get(index) is a very efficient operation, since only 2 steps are involved, to fetch and to return the element stored in the array. Therefore, worst-case complexity is O(1)|
|indexOf(element)|Ω(1)|O(n)|The indexOf(element) method traverses the sequence to find an element. Best case-scenario, the element is in the first index and the operation performs one single check. Worst-case, the whole sequence gets traversed once, so complexity would be O(n)|
|add(element)|Ω(1)|O(n)|This method appends an element to the end of the list. Since capacity is amortized, most of the time this requires 3 operations. In the infrequent situation capacity needs to be increased, all elements need to be traversed to be moved to a new array, so worst-case complexity is O(n)|
|add(index, element)|Ω(1)|O(n)|This method appends an element at a specific point in the array. As mentioned above, since Capacity is amortized in ArraySequentialCollection, it will be infrequently required to be increased. Most of the time, this operation is very efficient depending how many elements need to be moved to make space for the new one. Very rarely, on the worst-case scenario, when capacity needs to be increased to make space for the new element, and this element is inserted at the beginning of the list it  will need to be traversed twice (2n operations), so complexity would be O(2n) = O(n)|
|remove(index)|Ω(1)|O(n)|Capacity will never need to be modified. Additionally, if the element is to be removed at the end of the sequence, then complexity is very efficient. However, if the element is to be removed at the beginning of the list, all elements after that need to be moved one space to close the gap, therefore worst-case complexity is O(n)|
|clear()|Ω(n)|O(n)|If the list is non-empty, this operation always traverses the array to nullify all elements before reducing size to 0; therefore best-case and worst-case scenario are both n operations + 1|

### Required written responses

    Why did you select the array-based or linked representation?
    What are the most important representation invariants in your implementation?
    How does insertion preserve the order of existing elements?
    How does removal preserve the order of remaining elements?
    Which operation is most expensive in your implementation, and why?
    What boundary case required the most careful implementation?
    How do your tests provide evidence that the implementation preserves its invariants?
    Under what workload might the representation you did not select be preferable?

Array-specific analysis

If you selected Option A, also explain:

    Why geometric growth is preferable to growing by one position
    The difference between a resizing append and amortized append cost
    The time-space trade-off created by unused capacity

Linked-specific analysis

If you selected Option B, also explain:

    Why a tail reference makes append constant time
    Why the tail does not make final removal constant time
    The difference between link-update cost and location cost


---

## Instructions for Compiling and Running Tests

This project contains clean source files inside ('src/') and is structured to be imported directly into a standard Java Integrated Development Environment (IDE) configured for Java 21.

### Recommended Execution: Via IntelliJ IDEA
1. Open the Project: Launch IntelliJ IDEA, click Open, and select this unzipped project root folder.
2. Verify Java Version: Ensure Project SDK/JDK is set to Java 21.0.12.1.
3. Right-click on the main.java package and select Build
4. Right-click on the test.java package and select Build
5. If Intellij IDEA IDE does not automatically add the JUnit classpath: 
    - Click the little red  bulb on a Test and select "Add JUnit to classpath"
    - The IDE will then resolve the standard JUnit 5 testing dependencies
6. Select the JUnit test class you wish to run and click on Run

### Execution via Terminal / Command Line
This approach assumes a standard java development environment with SDK Java 21 and Junit 5 libraries

1. Navigate to the directory containing the src folder with the source code. Do not enter the src folder.
2. Compile the main application code: javac -d out src/main/java/*.java
3. Compile the test JUnit test suite: javac -d out -cp out src/test/java/*.java
4. Execute the output results: java -cp out module2.PairSearchExperiment

---

## Responsible AI Use Disclosure
AI-assisted work: I used Gemini for clarifying structural Java concepts, locating bugs and verifying code logic before submission. I independently wrote, verified, tested, and can explain all submitted work.
