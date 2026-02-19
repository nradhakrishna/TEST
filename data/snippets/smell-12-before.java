// Generic exception usage — BEFORE

// Manager.java
void initialize() throws Exception;

// FileContentManagerImpl.java
try {
  long weblogDirSize = this.getDirSize(storageDirectory, true);
  return weblogDirSize > maxDirBytes;
} catch (Exception ex) {
  throw new RuntimeException(ex);
}

// ThemeManagerImpl.java
if (themeDir == null || themeDir.isBlank()) {
  throw new RuntimeException("couldn't get themes directory from config");
}

