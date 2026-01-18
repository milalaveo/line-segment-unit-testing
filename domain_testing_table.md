# Domain Testing Table  
**Task:** Relative position of a line segment with respect to a straight line  
**Line equation:** -3x + 5y - 2 = 0  

---

## 1. Domain Testing for `lineValue(x, y)`

| Case | x | y | Line Value (-3x + 5y - 2) | Interpretation |
|----|---|---|---------------------------|----------------|
| Point lies on the line | 1 | 1 | 0 | Point belongs to the line |
| Point below the line | 0 | 0 | -2 | Point is on one side of the line |
| Point with negative x | -2 | 0 | 4 | Point is on the opposite side of the line |
| Boundary just above the line | 4 | 3 | 1 | Closest positive integer result |
| Boundary just below the line | 3 | 2 | -1 | Closest negative integer result |

---

## 2. Domain Testing for `endpointOnLine(x, y)`

| Case | x | y | Expected Result | Description |
|----|---|---|-----------------|-------------|
| Endpoint on the line | 1 | 1 | `true` | Endpoint satisfies the line equation |
| Another point on the line | 6 | 4 | `true` | Alternate on-line boundary example |
| Endpoint not on the line | 0 | 0 | `false` | Endpoint does not satisfy the line equation |
| Boundary just above the line | 4 | 3 | `false` | Close to the line but off by +1 |
| Boundary just below the line | 3 | 2 | `false` | Close to the line but off by -1 |

---

## 3. Domain Testing for `segmentRelation(x1, y1, x2, y2)`

| Case | x1, y1 | x2, y2 | v1 | v2 | Expected Relation | Description |
|----|--------|--------|----|----|-------------------|-------------|
| Both endpoints on the line | 1, 1 | 6, 4 | 0 | 0 | `LIES_ON_LINE` | Entire segment lies on the line |
| One endpoint on the line | 1, 1 | 0, 0 | 0 | - | `INTERSECTS` | Segment touches the line at one point |
| Endpoints on different sides | 0, 0 | 5, 5 | - | + | `INTERSECTS` | Segment crosses the line |
| Endpoints on the same side | 0, 1 | 2, 3 | + | + | `NO_INTERSECTION` | Segment does not intersect the line |
| Boundary touch (0 and +1) | 1, 1 | 4, 3 | 0 | + | `INTERSECTS` | Touches at endpoint, other just above |
| Boundary cross (+1 and -1) | 4, 3 | 3, 2 | + | - | `INTERSECTS` | Crosses near the line |
| Boundary same side (+1 and +1) | 4, 3 | 9, 6 | + | + | `NO_INTERSECTION` | Close but still no intersection |

---

## 4. Domain Testing for `isPerpendicular(x1, y1, x2, y2)`

| Case | x1, y1 | x2, y2 | Direction Vector (dx, dy) | Expected Result | Description |
|----|--------|--------|---------------------------|-----------------|-------------|
| Perpendicular segment | 0, 0 | 3, -5 | (3, -5) | `true` | Segment is perpendicular to the line |
| Non-perpendicular segment | 0, 0 | 1, 1 | (1, 1) | `false` | Segment is not perpendicular to the line |
| Perpendicular (negative direction) | 1, 1 | -2, 6 | (-3, 5) | `true` | Perpendicularity preserved for opposite direction |
| Perpendicular with intersection | 6, 4 | 3, 9 | (-3, 5) | `true` | Endpoint on the line, so the segment intersects |

---

## 5. Selected Test Values

The following input values were selected based on domain testing and used in unit tests:

- (1, 1)
- (0, 0)
- (-2, 0)
- (6, 4)
- (5, 5)
- (0, 1)
- (2, 3)
- (3, -5)
- (-2, 6)
- (4, 3)
- (3, 2)
- (9, 6)
- (3, 9)

These values cover:
- points lying on the line
- points on both sides of the line
- segments intersecting and not intersecting the line
- perpendicular and non-perpendicular segments
