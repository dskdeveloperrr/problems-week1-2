# problems-week1-2
# Problem Solutions

## Problem 1 – Social Media Username Availability Checker
**Solution File:** `Problem1.java`

* Uses **HashMap** for instant username lookup
* Checks availability in **O(1) time**
* Suggests alternative usernames if the requested one is taken
* Tracks most attempted usernames using **frequency counting**

---

## Problem 2 – Flash Sale Inventory Manager
**Solution File:** `Problem2.java`

* Uses **HashMap** to track product stock levels
* Handles **concurrent purchase requests safely**
* Maintains a **waiting list when stock runs out**
* Provides **instant stock availability checks**

---

## Problem 3 – DNS Cache with TTL
**Solution File:** `Problem3.java`

* Stores **domain → IP mappings**
* Implements **TTL expiration**
* Removes expired entries automatically
* Tracks **cache hit and miss statistics**

---

## Problem 4 – Plagiarism Detection System
**Solution File:** `Problem4.java`

* Breaks documents into **n-grams**
* Stores n-grams using **HashMap indexing**
* Finds **matching text segments** between documents
* Calculates **similarity percentage**

---

## Problem 5 – Real-Time Website Analytics
**Solution File:** `Problem5.java`

* Processes **live page view events**
* Tracks **top visited pages**
* Counts **unique visitors**
* Records **traffic sources** such as Google and Facebook

---

## Problem 6 – API Rate Limiter
**Solution File:** `Problem6.java`

* Implements **Token Bucket algorithm**
* Tracks **request count per client**
* Limits requests per **time window**
* Allows **burst traffic handling**

---

## Problem 7 – Search Engine Autocomplete
**Solution File:** `Problem7.java`

* Stores **query frequencies**
* Uses **Trie + HashMap** for prefix search
* Returns **top suggestions for a given prefix**
* Updates **frequencies dynamically**

---

## Problem 8 – Parking Lot Management
**Solution File:** `Problem8.java`

* Uses **open addressing hash table**
* Implements **linear probing** for collision handling
* Assigns parking spots using **license plate hashing**
* Tracks **entry and exit times**

---

## Problem 9 – Financial Transaction Analysis (Two-Sum)
**Solution File:** `Problem9.java`

* Uses **HashMap complement lookup**
* Detects **suspicious transaction pairs**
* Identifies **duplicate transactions**
* Supports **time-based filtering**

---

## Problem 10 – Multi-Level Cache System
**Solution File:** `Problem10.java`

* Implements **L1, L2, and L3 cache hierarchy**
* Uses **HashMap and LinkedHashMap**
* Applies **LRU eviction strategy**
* Promotes frequently accessed items between cache levels