// Proposed refactoring — AFTER (DI-friendly singleton; no global access)

@com.google.inject.Singleton
public final class PingQueueProcessor {
  private final PingQueueManager pingQueueManager;

  @com.google.inject.Inject
  public PingQueueProcessor(PingQueueManager pingQueueManager) {
    this.pingQueueManager = pingQueueManager;
  }

  public void processQueue() {
    // called by scheduler/lifecycle coordinator
    List<PingQueueEntry> entries = pingQueueManager.getAllQueueEntries();
    for (PingQueueEntry entry : entries) {
      // processQueueEntry(entry);
    }
  }
}

