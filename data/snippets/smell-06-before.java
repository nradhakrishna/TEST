// WebloggerImpl.java (excerpt) — BEFORE (long parameter list)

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
  // ...
}

