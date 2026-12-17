# AI Log: Test Cases

## Test Case Implementation (`MySet<Integer>`)

### Prompt / Request
ขอโค้ดสำหรับทดสอบการทำงาน (Test Case) ของคลาส `MySet` อย่างง่าย เพื่อตรวจสอบเมธอดพื้นฐานทั้งหมด (`add`, `size`, `contains`, `remove`, `addAll`, `containsAll`, `retainAll`, `removeAll`, `clear`, `isEmpty`)

### Generated Test Code

```java
import java.util.Arrays;
import java.util.List;

void main() {
    MySet<Integer> A = new MySet<>();
    
    // 1. Test add & size (Duplicate handling)
    A.add(10);
    A.add(20);
    A.add(10);
    IO.println("add: " + A + " | size: " + A.size()); // Expected: [20, 10] | size: 2

    // 2. Test contains & remove
    IO.println("contains 20: " + A.contains(20)); // Expected: true
    A.remove(20);
    IO.println("after remove 20: " + A); // Expected: [10]

    // 3. Test addAll (Union)
    List<Integer> list = Arrays.asList(1, 5, 68, 10);
    A.addAll(list);
    IO.println("addAll: " + A); // Expected: [1, 68, 5, 10]

    // 4. Test containsAll (Subset check)
    IO.println("containsAll [1, 5]: " + A.containsAll(Arrays.asList(1, 5))); // Expected: true

    // 5. Test retainAll (Intersection)
    A.retainAll(Arrays.asList(1, 10, 99));
    IO.println("retainAll [1, 10, 99]: " + A); // Expected: [1, 10]

    // 6. Test removeAll (Difference)
    A.removeAll(Arrays.asList(1, 50));
    IO.println("removeAll [1, 50]: " + A); // Expected: [10]

    // 7. Test clear & isEmpty
    A.clear();
    IO.println("isEmpty: " + A.isEmpty()); // Expected: true
}
```

### Summary of Test Scenarios
| Test Case | Operation | Input | Expected Result |
| :--- | :--- | :--- | :--- |
| **Add & Uniqueness** | `add()`, `size()` | `10, 20, 10` | Size is `2`, duplicates ignored |
| **Search & Delete** | `contains()`, `remove()` | `20` | Returns `true`, element removed |
| **Bulk Add** | `addAll()` | `[1, 5, 68, 10]` | Contains `[1, 5, 68, 10]` |
| **Subset Check** | `containsAll()` | `[1, 5]` | Returns `true` |
| **Intersection** | `retainAll()` | `[1, 10, 99]` | Retains only `[1, 10]` |
| **Difference** | `removeAll()` | `[1, 50]` | Removes `1`, leaves `[10]` |
| **Reset** | `clear()`, `isEmpty()` | - | Set becomes empty (`true`) |