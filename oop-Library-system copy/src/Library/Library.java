package Library;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Library {

    // Fields
    private Map<String, LibraryItem> catalog;
    private Map<String, Member> members;
    private Set<String> borrowedIds;

    // Constructor
    public Library() {

        catalog = new HashMap<>();
        members = new HashMap<>();
        borrowedIds = new HashSet<>();
    }

    // Add Item
    public void addItem(LibraryItem item) {

        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }

        if (catalog.containsKey(item.getId())) {
            throw new IllegalArgumentException("Item already exists");
        }

        catalog.put(item.getId(), item);
    }

    // Add Member
    public void addMember(Member member) {

        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null");
        }

        if (members.containsKey(member.getMemberId())) {
            throw new IllegalArgumentException("Member already exists");
        }

        members.put(member.getMemberId(), member);
    }

    // Borrow Item
    public void borrowItem(String memberId, String itemId)
            throws LibraryException {

        Member member = members.get(memberId);
        LibraryItem item = catalog.get(itemId);

        if (member == null) {
            throw new LibraryException("Member " + memberId + " does not exist.");
        }

        if (item == null) {
            throw new LibraryException("Item " + itemId + " does not exist.");
        }

        if (borrowedIds.contains(itemId)) {
            throw new LibraryException("Item " + itemId + " is already out.");
        }

        if (!member.canBorrowMore()) {
            throw new LibraryException("Member has reached the borrowing limit.");
        }

        item.markBorrowed();
        member.addBorrowedItem(item);
        borrowedIds.add(itemId);

        System.out.println("Borrowed " + itemId + " to " + memberId + ".");
    }

    // Return Item
    public void returnItem(String memberId, String itemId)
            throws LibraryException {

        Member member = members.get(memberId);
        LibraryItem item = catalog.get(itemId);

        if (member == null) {
            throw new LibraryException("Member " + memberId + " does not exist.");
        }

        if (item == null) {
            throw new LibraryException("Item " + itemId + " does not exist.");
        }

        boolean memberHasItem = false;

        for (LibraryItem borrowedItem : member.getBorrowedItems()) {

            if (borrowedItem.getId().equals(itemId)) {
                memberHasItem = true;
                break;
            }
        }

        if (!memberHasItem) {
            throw new LibraryException(
                    "Member " + memberId + " does not hold item " + itemId
            );
        }

        member.removeBorrowedItem(item);
        item.markReturned();
        borrowedIds.remove(itemId);

        System.out.println("Returned " + itemId + " from " + memberId + ".");
    }

    // List Catalog
    public void listCatalog() {

        if (catalog.isEmpty()) {
            System.out.println("Catalog is empty.");
            return;
        }

        for (LibraryItem item : catalog.values()) {
            item.displayInfo();
        }
    }

    // Print Report
    public void printReport() {

        Map<String, Integer> typeCounts = new HashMap<>();

        for (LibraryItem item : catalog.values()) {

            String type = item.getType();

            typeCounts.put(
                    type,
                    typeCounts.getOrDefault(type, 0) + 1
            );
        }

        System.out.println("---------- REPORT ----------");

        System.out.println("Total items : " + catalog.size());

        System.out.println("Currently out : " + borrowedIds.size());

        System.out.println("Borrowed ids : " + borrowedIds);

        System.out.println("Items by type : " + typeCounts);

        System.out.println(
                "Total created : " +
                        LibraryItem.getTotalItemsCreated()
        );
    }
}
