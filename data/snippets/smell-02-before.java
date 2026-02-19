// WebloggerImpl.java (excerpt) — BEFORE (hub + long parameter list)

// managers
private final AutoPingManager      autoPingManager;
private final BookmarkManager      bookmarkManager;
private final IndexManager         indexManager;
private final MediaFileManager     mediaFileManager;
private final FileContentManager   fileContentManager;
private final PingQueueManager     pingQueueManager;
private final PingTargetManager    pingTargetManager;
private final PluginManager        pluginManager;
private final PropertiesManager    propertiesManager;
private final ThemeManager         themeManager;
private final ThreadManager        threadManager;
private final UserManager          userManager;
private final WeblogManager        weblogManager;
private final WeblogEntryManager   weblogEntryManager;
private final OAuthManager         oauthManager;
private final FeedFetcher          feedFetcher;
private final PlanetManager        planetManager;

// url strategy
private final URLStrategy urlStrategy;
private final org.apache.roller.planet.business.PlanetURLStrategy planetUrlStrategy;

protected WebloggerImpl(
    AutoPingManager autoPingManager,
    BookmarkManager bookmarkManager,
    IndexManager indexManager,
    MediaFileManager mediaFileManager,
    FileContentManager fileContentManager,
    PingQueueManager pingQueueManager,
    PingTargetManager pingTargetManager,
    PluginManager pluginManager,
    PropertiesManager propertiesManager,
    ThemeManager themeManager,
    ThreadManager threadManager,
    UserManager userManager,
    WeblogManager weblogManager,
    WeblogEntryManager weblogEntryManager,
    OAuthManager oauthManager,
    FeedFetcher feedFetcher,
    PlanetManager planetManager,
    org.apache.roller.planet.business.PlanetURLStrategy planetUrlStrategy,
    URLStrategy urlStrategy) throws WebloggerException {
  // assigns + initialization logic...
}

