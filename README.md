# Module 3 Programming Challenge: Sequential Collection Implementation and Analysis

## Project Information
Student Name: Oscar Anaya
Course: CSC 223 - Data Structures and Algorithms
Professor: Emilia Butu

Java Version: OpenJDK 21.0.12.1

---

## Selection requirement: Dynamic Array-Based List selection

### A dynamic array-based list format was chosen for this project, vs. a singly linked list, due to the project requirements below:
- Frequent append operations
- Occasional indexed access
- Preservation of logical order

The majority of inserted elements are expected to be appended at the end of the list. Time complexity for this operation is O(1) for array lists due to the append operation being amortized, and O(n) for linked lists. While including a tail reference for the singly linked list would achieve (1) append time complexity, the array-based list achieves it without this overhead.  Better efficiency of the array-based list for this operation is supported by the timed experiments. For the condition the singly linked lists' performance would shine, adding the elements at the beginning of the list, there is the contradictory requirement of preservation of the logical order. Therefore, an array-based setup is more efficient for this operation.
Furthermore, occasional indexed access is also a time complexity of O(1) for array lists, vs O(n) for singly linked list, since the singly linked list contains an access overhead as it needs to traverse the preceding indexes to reach the one being searched. This is the single deciding factor for choosing an array-based setup for this project.

### The requirements below do not represent a strong preference for either type of list:
- Sequential search
- Occasional positional insertion and removal

The time complexity for both of these requirements is O(n) for either type of list. The timed sequential collection experiment from the lab shows slightly better performance for the singly linked list for these operations, but I do not believe it is significant enough to choose preference over Array-based list. Particularly since the positional insertion and removal of elements is expected to be only occasional. 

The project requirements do not mention a strong preference to remove objects from the beginning of the list. If this were the case, the singly linked list would take preference for this action, but due to the reasons above, it still would not be enough for a strong preference. Therefore, an Array-based list is chosen.

---

## Functional requirements
| Column 1| Column 2 | Column 3
|:---:|:---:|:---:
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
|:---:|:---:|:---:|
|Required class declaration|public class ArraySequentialCollection<E><br>implements SequentialCollection<E>{<br>}|Implemented|
|Required fields|private Object[] elements;<br>private int size;|Implemented|
|Required constructors|public ArraySequentialCollection()<br>public ArraySequentialCollection(int initialCapacity)<br><br>The default constructor must use a positive default capacity.<br>The explicit constructor must reject negative capacity.<br>Zero initial capacity must be supported.|Implemented|
|Required invariants|The backing array is not null.<br>0 <= size <= elements.length.<br>Logical elements occupy positions 0 through size - 1.<br>Element order in the list matches backing-array order.<br>Unused positions are not treated as logical elements.|Implemented|
|Growth policy|Grow only when the backing array is full.<br>Grow from zero capacity to capacity 1.<br>Otherwise double the current capacity.<br>Copy only logical elements.<br>Do not change size during resizing.|Implemented|
|Required capacity method|Add the following diagnostic method:<br>public int capacity()|Implemented|
|Required removal cleanup|After removal, clear the first unused array position:<br><br>size--;<br>elements[size] = null;|Implemented|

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
