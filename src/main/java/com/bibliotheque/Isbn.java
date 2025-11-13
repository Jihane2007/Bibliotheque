public final class Isbn {
    private final String isbn;

    public Isbn(String isbn) {
        if (!isValidIsbn(isbn)) {
            throw new IllegalArgumentException("Invalid ISBN: must contain exactly 10 digits");
        }
        this.isbn = isbn;
    }

    private boolean isValidIsbn(String isbn) {
        return isbn != null && (isbn.matches("\\d{10}"));
    }

    public String getIsbn() {
        return isbn;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Isbn)) return false;
        Isbn other = (Isbn) obj;
        return this.isbn.equals(other.isbn);
    }

    @Override
    public int hashCode() {
        return isbn.hashCode();
    }

    @Override
    public String toString() {
        return "ISBN{" + isbn + "}";
    }
}
