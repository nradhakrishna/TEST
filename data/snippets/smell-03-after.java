// Proposed refactoring — AFTER (service layer owns lookups; POJO remains persistence-focused)

// POJO no longer calls WebloggerFactory.
public class Weblog {
  private String theme; // or themeId/themeName persisted

  public String getThemeId() {
    return theme;
  }
}

@com.google.inject.Singleton
public class ThemeService {
  private final ThemeManager themeManager;

  @com.google.inject.Inject
  public ThemeService(ThemeManager themeManager) {
    this.themeManager = themeManager;
  }

  public WeblogTheme getTheme(Weblog weblog) throws WebloggerException {
    return themeManager.getTheme(weblog);
  }
}

