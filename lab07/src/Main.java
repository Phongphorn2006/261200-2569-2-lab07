void main() {
    MySet<Integer> A = new MySet<>();

    // add & size
    A.add(10);
    A.add(20);
    A.add(10);
    IO.println("add: " + A + " | size: " + A.size()); // [20, 10] | size: 2

    // contains & remove
    IO.println("contains 20: " + A.contains(20)); // true
    A.remove(20);
    IO.println("after remove 20: " + A); // [10]

    // addAll
    List<Integer> list = Arrays.asList(1, 5, 68, 10);
    A.addAll(list);
    IO.println("addAll: " + A); // [1, 68, 5, 10]

    // containsAll
    IO.println("containsAll [1, 5]: " + A.containsAll(Arrays.asList(1, 5))); // true

    // retainAll
    A.retainAll(Arrays.asList(1, 10, 99));
    IO.println("retainAll [1, 10, 99]: " + A); // [1, 10]

    // removeAll
    A.removeAll(Arrays.asList(1, 50));
    IO.println("removeAll [1, 50]: " + A); // [10]

    IO.println(" ss "+ A.iterator().next());

    // clear & isEmpty
    A.clear();
    IO.println("isEmpty: " + A.isEmpty()); // true

}
