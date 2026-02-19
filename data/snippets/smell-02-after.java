// WebloggerImpl.java (proposed) — AFTER
// Goal: reduce hub-like coupling and long parameter lists.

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
) {}

// Optional: subsystem-oriented facades so clients depend on less.
public interface UserSubsystemFacade {
  UserManager users();
}

public interface WeblogSubsystemFacade {
  WeblogManager weblogs();
  WeblogEntryManager entries();
  MediaFileManager media();
  ThemeManager themes();
}

@com.google.inject.Singleton
public abstract class WebloggerImpl implements Weblogger {
  protected WebloggerImpl(WebloggerComponents c) throws WebloggerException {
    // assign from c; initialization stays in a focused coordinator if needed
  }
}

