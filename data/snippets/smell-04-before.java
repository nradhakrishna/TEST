// JPAWeblogEntryManagerImpl.java (excerpt) — BEFORE (broken modularization)

@com.google.inject.Singleton
public class JPAWeblogEntryManagerImpl implements WeblogEntryManager {

  // Entries + Categories + Comments + Tags + HitCounts + Statistics all in one class...

  @Override
  public void saveWeblogCategory(WeblogCategory cat) throws WebloggerException {
    boolean exists = getWeblogCategory(cat.getId()) != null;
    if (!exists && isDuplicateWeblogCategoryName(cat)) {
      throw new WebloggerException("Duplicate category name, cannot save category");
    }

    // update weblog last modified date. date updated by saveWebsite()
    roller.getWeblogManager().saveWeblog(cat.getWeblog());
    this.strategy.store(cat);
  }

  @Override
  public void saveComment(WeblogEntryComment comment) throws WebloggerException {
    // comment persistence + business rules...
  }

  @Override
  public long getCommentCount() {
    // reporting/statistics...
    return 0L;
  }
}

