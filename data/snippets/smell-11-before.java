// Magic strings / duplicate literals — BEFORE

// DatabaseInstaller.java
errorMessage("Problem upgrading database to version 400", ex);
throw new StartupException("Problem upgrading database to version 400", ex);

// JPAUserManagerImpl.java (named query)
TypedQuery<WeblogPermission> q =
    strategy.getNamedQuery("WeblogPermission.getByUserName&WeblogIdIncludingPending", WeblogPermission.class);

// LuceneIndexManager.java
logger.error("Problem accessing index directory", e);

