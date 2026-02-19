// Proposed refactoring — AFTER (parameter object + builder)

public record WebloggerComponents(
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
    URLStrategy urlStrategy
) {
  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private AutoPingManager autoPingManager;
    private BookmarkManager bookmarkManager;
    private IndexManager indexManager;
    private MediaFileManager mediaFileManager;
    private FileContentManager fileContentManager;
    private PingQueueManager pingQueueManager;
    private PingTargetManager pingTargetManager;
    private PluginManager pluginManager;
    private PropertiesManager propertiesManager;
    private ThemeManager themeManager;
    private ThreadManager threadManager;
    private UserManager userManager;
    private WeblogManager weblogManager;
    private WeblogEntryManager weblogEntryManager;
    private OAuthManager oauthManager;
    private FeedFetcher feedFetcher;
    private PlanetManager planetManager;
    private org.apache.roller.planet.business.PlanetURLStrategy planetUrlStrategy;
    private URLStrategy urlStrategy;

    public Builder managers(
        AutoPingManager autoPingManager,
        BookmarkManager bookmarkManager,
        IndexManager indexManager
    ) {
      this.autoPingManager = autoPingManager;
      this.bookmarkManager = bookmarkManager;
      this.indexManager = indexManager;
      return this;
    }

    public WebloggerComponents build() {
      return new WebloggerComponents(
          autoPingManager,
          bookmarkManager,
          indexManager,
          mediaFileManager,
          fileContentManager,
          pingQueueManager,
          pingTargetManager,
          pluginManager,
          propertiesManager,
          themeManager,
          threadManager,
          userManager,
          weblogManager,
          weblogEntryManager,
          oauthManager,
          feedFetcher,
          planetManager,
          planetUrlStrategy,
          urlStrategy
      );
    }
  }
}

