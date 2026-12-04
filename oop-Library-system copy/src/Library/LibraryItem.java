package Library;

public abstract class LibraryItem {
    private String id;
    private String title;
    private boolean borrowed;
    private static int totallitemscreated = 0;
    private static int nextNumber = 1;

    public LibraryItem(String title){
        if(title == null || title.trim().isEmpty()){
            throw new IllegalArgumentException("title cannot be embty");
        }
        this.id = "ITEM-"+ nextNumber;
        nextNumber++;
        this.title = title;
        this.borrowed= false;
        totallitemscreated++;
    }

    public static String getTotalItemsCreated() {
        return null;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return borrowed;
    }
    public static int getTotallitemscreated(){
        return totallitemscreated;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()){
            throw new IllegalArgumentException("Title cannot be empty");
        }
        this.title = title;
    }
    public void markBorrowed(){
        this.borrowed = true;
    }
    public void markReturned(){
        this.borrowed = false;
    }
    public abstract int getLoanPeriodDays();
    public abstract String getType();

    public void displayInfo(){
        System.out.println( getId()+"|"+
                getTitle()+"|"+
                getType()+"| loan: "+
                getLoanPeriodDays() +"days|"+
                (isBorrowed()? "OUT": "available"));
    }
}


