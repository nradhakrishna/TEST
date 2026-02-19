// Generic exception usage — AFTER (specific types + clearer intent)

// Manager.java
void initialize() throws InitializationException;

// FileContentManagerImpl.java
try {
  long weblogDirSize = this.getDirSize(storageDirectory, true);
  return weblogDirSize > maxDirBytes;
} catch (FilePathException | IOException ex) {
  throw new FileIOException("Error accessing uploads directory for weblog: " + weblog.getHandle(), ex);
}

// ThemeManagerImpl.java
if (themeDir == null || themeDir.isBlank()) {
  throw new InitializationException("couldn't get themes directory from config");
}

