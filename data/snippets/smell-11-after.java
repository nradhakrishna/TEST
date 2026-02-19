// Magic strings / duplicate literals — AFTER (named constants)

// DatabaseInstaller.java
private static final String ERROR_UPGRADING_TO_VERSION_400 =
    "Problem upgrading database to version 400";

errorMessage(ERROR_UPGRADING_TO_VERSION_400, ex);
throw new StartupException(ERROR_UPGRADING_TO_VERSION_400, ex);

// JPAUserManagerImpl.java (named query)
private static final String QUERY_GET_BY_USERNAME_AND_WEBLOG_ID_INCLUDING_PENDING =
    "WeblogPermission.getByUserName&WeblogIdIncludingPending";

TypedQuery<WeblogPermission> q =
    strategy.getNamedQuery(QUERY_GET_BY_USERNAME_AND_WEBLOG_ID_INCLUDING_PENDING, WeblogPermission.class);

// LuceneIndexManager.java
private static final String ERROR_ACCESSING_INDEX_DIRECTORY = "Problem accessing index directory";
logger.error(ERROR_ACCESSING_INDEX_DIRECTORY, e);

