// IndexOperation.java (excerpt) — BEFORE

public abstract class IndexOperation implements Runnable {
  protected LuceneIndexManager manager;

  // Public constructor on abstract class
  public IndexOperation(LuceneIndexManager manager) {
    this.manager = manager;
  }
}

