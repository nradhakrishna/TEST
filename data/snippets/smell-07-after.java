// Proposed refactoring — AFTER

public abstract class IndexOperation implements Runnable {
  protected final LuceneIndexManager manager;

  // Prefer protected: only subclasses can call directly.
  protected IndexOperation(LuceneIndexManager manager) {
    this.manager = manager;
  }

  // If outside code needs construction, expose intent via factories.
  public static IndexOperation newRead(LuceneIndexManager manager, /* params */ Object criteria) {
    return new ReadFromIndexOperation(manager /*, criteria */);
  }

  public static IndexOperation newWrite(LuceneIndexManager manager, /* params */ Object payload) {
    return new WriteToIndexOperation(manager /*, payload */);
  }
}

