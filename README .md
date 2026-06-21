# Custom Browser Navigation System
## CS3345 – Data Structures and Algorithms

**Name:** Tanaz Lodi  

**NetID:** THL230002 

**Section:** 005

---

## Project Overview

This project implements a browser navigation system using custom-built data structures. It simulates:

- Visiting websites
- Back and forward navigation
- Viewing browsing history
- Saving and restoring browser sessions

All data structures were implemented manually without using Java’s built-in `ArrayList`, `LinkedList`, `Stack`, or `Queue`.

---

## Implementation Summary

### BrowserLinkedList
A custom doubly linked list with sentinel nodes.  
Used to implement the stack.

### BrowserArrayList
A dynamic circular array using modular arithmetic.  
Used to implement the queue.

### BrowserStack
Built using `BrowserLinkedList`.  
Supports `push`, `pop`, `peek`, and iteration.

### BrowserQueue
Built using `BrowserArrayList`.  
Stores browsing history.

### StackIterator
Custom iterator for traversing stack elements when saving sessions.

### BrowserNavigation
Controls browser behavior:
- Visit
- Back/Forward
- Show history
- Save and restore sessions

### Main.java
Menu-driven driver program for testing and interaction.

---

## Design Choices

- A doubly linked list allows O(1) stack operations.
- A circular array avoids shifting during dequeue.
- Temporary stacks are used when restoring sessions to preserve order.
- Section headers in the save file organize stored data clearly.

---

## Time Complexity

### Stack
- `push`, `pop`, `peek` → **O(1)**

### Queue
- `enqueue` → **O(1)** amortized
- `dequeue` → **O(1)**

### Navigation
- `visitWebsite` → **O(1)**
- `goBack`, `goForward` → **O(1)**
- `showHistory` → **O(n)**
- `closeBrowser`, `restoreLastSession` → **O(n)**

All operations are efficient and scale linearly with stored URLs.

---

## Test Cases

### Test Case: Navigation, History, and Session Restore

The following test was performed to verify navigation, history tracking, and session persistence:

1. Three websites were visited in order: `google.com`, `twitter.com`, and `youtube.com`.
2. The Back option was selected, returning to `twitter.com`.
3. The Forward option was selected, returning to `youtube.com`.
4. The browsing history was displayed and correctly showed:

   google.com

   twitter.com

   youtube.com

5. The session was saved using the Close Browser option.
6. Browsing history was cleared and verified to be empty.
7. The previous session was restored.
8. The program was exited normally.

**Result:**  
All operations behaved as expected. Back and forward navigation worked correctly, browsing history was preserved in the correct order, session data was successfully saved and restored, and clearing history did not affect restored data.

---

## Conclusion

This project demonstrates the implementation and use of custom stacks, queues, linked lists, and circular arrays in a browser navigation system. The solution follows all assignment constraints, maintains efficient performance, and correctly handles navigation, history management, and session persistence.