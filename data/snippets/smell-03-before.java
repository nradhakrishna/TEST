// Weblog.java (excerpt) — BEFORE (POJO calling business layer via WebloggerFactory)

/**
 * Get the Theme object in use by this weblog, or null if no theme selected.
 */
public WeblogTheme getTheme() {
    try {
        // let the ThemeManager handle it
        ThemeManager themeMgr = WebloggerFactory.getWeblogger().getThemeManager();
        return themeMgr.getTheme(this);
    } catch (WebloggerException ex) {
        log.error("Error getting theme for weblog - " + getHandle(), ex);
    }

    // TODO: maybe we should return a default theme in this case?
    return null;
}

