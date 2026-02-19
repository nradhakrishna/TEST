// PingQueueProcessor.java (excerpt) — BEFORE (singleton + service locator)

public final class PingQueueProcessor {

  private static PingQueueProcessor theInstance;
  private PingQueueManager pingQueueMgr;

  public static PingQueueProcessor getInstance() {
    return theInstance;
  }

  private PingQueueProcessor() throws WebloggerException {
    pingQueueMgr = WebloggerFactory.getWeblogger().getPingQueueManager();
  }

  public static synchronized void init() throws WebloggerException {
    if (theInstance != null) return;
    theInstance = new PingQueueProcessor();
  }
}

