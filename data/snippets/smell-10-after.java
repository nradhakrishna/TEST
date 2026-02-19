// Resource management examples — AFTER (try-with-resources)

// SharedThemeFromDir.java (template read)
try (FileInputStream stream = new FileInputStream(templateFile);
     InputStreamReader reader = new InputStreamReader(stream, StandardCharsets.UTF_8)) {
  length = reader.read(chars);
}

// JPAMediaFileManagerImpl.java (properties store)
try (FileOutputStream fos = new FileOutputStream(oldDirName + File.separator + MIGRATION_STATUS_FILENAME)) {
  props.store(fos, "Migration is complete!");
}

// DatabaseInstaller.java (JDBC statements/result sets)
try (PreparedStatement selectParents = con.prepareStatement("select ...");
     PreparedStatement updateParent = con.prepareStatement("update ...")) {
  try (ResultSet parentSet = selectParents.executeQuery()) {
    while (parentSet.next()) {
      // ...
    }
  }
}

