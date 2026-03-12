# Smart Adaptive Traffic Signal System (SATSS)

A smart traffic control simulation built as a Problem Based Learning (PBL) project for KL University Hyderabad.

Monitors 15 Hyderabad roads and 10 city junctions. Classifies congestion in real time using a flow ratio engine, fetches real road names via OpenStreetMap, and demonstrates all CO1–CO4 DSA concepts through an interactive web app and Java console application.

---

## Live Demo
> Open `index.html` directly in a browser — no build tools, no server needed.

---

## Features

### Frontend (FWD)
- **Dashboard** — 15 Hyderabad roads with live flow ratio bars, congestion status pills, and speed editor
- **Search** — Linear Search O(n) vs Binary Search O(log n) with step-by-step trace
- **Sort** — 5 algorithms (Bubble, Selection, Insertion, Merge, Quick) with animated bar chart
- **Signal Control** — Circular Queue lane buffers (N/E/S/W) + Circular Linked List phase rotation
- **Incident Stack** — LIFO push/pop for Heavy & Jam alerts with operations log
- **Priority Heap** — Max-Heap surfaces most congested road; extract-max for emergency response
- **Hash Table** — 97-bucket road registry with O(1) lookup and visible chain grid
- **Shortest Path** — Dijkstra's algorithm on canvas graph across 10 Hyderabad junctions
- **Live Nearby** — Browser GPS + OpenStreetMap Overpass API fetches real roads near you; offline Hyderabad fallback

### Flow Ratio Engine
| Ratio | Status |
|-------|--------|
| > 0.80 | Free Flow |
| > 0.42 | Slow |
| > 0.15 | Heavy |
| ≤ 0.15 | Jam |

### DSA (Java)
| File | CO | Concepts |
|------|----|----------|
| `TrafficDSA.java` | CO1 | Linear Search O(n), Binary Search O(log n) |
| `TrafficDSA.java` | CO1 | Bubble, Selection, Insertion, Merge, Quick Sort |
| `TrafficDSA.java` | CO2 | Singly LL, Doubly LL, Circular Linked List |
| `TrafficDSA.java` | CO3 | Stack (Array + LL), Linear Queue, Circular Queue |
| `TrafficDSA.java` | CO3 | Priority Queue (Max-Heap) |
| `TrafficDSA.java` | CO4 | Division, Mid-Square, Folding, Multiplication Hashing |
| `TrafficDSA.java` | CO4 | Separate Chaining, Linear Probing, Quadratic Probing, Double Hashing |
| `SmartTrafficSystem.java` | All | Interactive console app with full menu |

---

## Tech Stack
- HTML, CSS, Vanilla JavaScript — frontend, zero dependencies
- [OpenStreetMap Overpass API](https://overpass-api.de) — real road names (free, no key)
- Browser Geolocation API — GPS coordinates
- OSM Map iframe — embedded map centered on user location
- Java — full DSA console application

---

## Project Structure
```
├── index.html
├── style.css
├── script.js
└── dsa/
    ├── TrafficDSA.java          ← standalone DSA demo (all COs)
    └── SmartTrafficSystem.java  ← interactive console app
```

---

## Running the Java App

```bash
# Standalone DSA demo — runs top to bottom, prints all algorithms
javac TrafficDSA.java && java TrafficDSA

# Interactive console app — full menu
javac SmartTrafficSystem.java && java SmartTrafficSystem
```

---

## Road Network
15 Hyderabad roads including Outer Ring Road, Hitec City Main Road, Rajiv Gandhi International Airport Road, Jubilee Hills Road, Gachibowli–Miyapur Road, and more.

10 junctions: Hitec City, Gachibowli, Jubilee Hills, Ameerpet, Begumpet, Secunderabad, Paradise, Kukatpally, LB Nagar, Dilsukhnagar.

---

## Setup
No build tools needed. Open `index.html` in Chrome. For the Live Nearby tab, allow location access when prompted.
