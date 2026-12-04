package Library;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class Member {
    private String memberld;
    private String name;
    private int maxAllowed;
    private List<LibraryItem>borroweditems;
    public Member(String memberId, String name, int maxAllowed) {

        setMemberId(memberId);
        setName(name);
        setMaxAllowed(maxAllowed);

        borroweditems = new ArrayList<>();
    }

    public String getMemberId() {
        return memberld;
    }

    public String getName() {
        return name;
    }

    public int getMaxAllowed() {
        return maxAllowed;
    }

    public List<LibraryItem> getBorrowedItems() {
        return Collections.unmodifiableList(borroweditems);
    }


    public void setMemberId(String memberId) {

        if (memberId == null || memberId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Member ID cannot be empty"
            );
        }

        this.memberld= memberId;
    }

    public void setName(String name) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Name cannot be empty"
            );
        }

        this.name = name;
    }

    public void setMaxAllowed(int maxAllowed) {

        if (maxAllowed <= 0) {
            throw new IllegalArgumentException(
                    "Max allowed must be positive"
            );
        }

        if (borroweditems != null &&
                borroweditems.size() > maxAllowed) {
            throw new IllegalArgumentException(
                    "Max allowed cannot be less than borrowed items"
            );
        }

        this.maxAllowed = maxAllowed;
    }

    // Get borrowed items count
    public int getBorrowedCount() {
        return borroweditems.size();
    }

    // Check if member can borrow more items
    public boolean canBorrowMore() {
        return borroweditems.size() < maxAllowed;
    }

    // Helper method to add borrowed item
    void addBorrowedItem(LibraryItem item) {
        borroweditems.add(item);
    }

    // Helper method to remove borrowed item
    void removeBorrowedItem(LibraryItem item) {
        borroweditems.remove(item);
    }
}