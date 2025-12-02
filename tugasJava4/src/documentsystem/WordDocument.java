package documentsystem;

public class WordDocument extends Document {

    public WordDocument(String title, int pages) {
        super(title, pages);
    }

    @Override
    public void print() {
        System.out.println("[WORD] Judul: " + title + " | Halaman: " + pages);
    }
}
