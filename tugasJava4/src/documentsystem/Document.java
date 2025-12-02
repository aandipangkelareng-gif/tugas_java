package documentsystem;

public abstract class Document {
    protected String title;
    protected int pages;

    public Document(String title, int pages) {
        this.title = title;
        this.pages = pages;
    }

    public String getTitle() {
        return title;
    }

    public int getPages() {
        return pages;
    }

    public abstract void print();
}
