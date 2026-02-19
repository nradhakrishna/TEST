// Resource management examples — BEFORE

// SharedThemeFromDir.java (template read)
FileInputStream stream = new FileInputStream(templateFile);
InputStreamReader reader = new InputStreamReader(stream, StandardCharsets.UTF_8);
length = reader.read(chars);

// JPAMediaFileManagerImpl.java (properties store)
props.store(new FileOutputStream(oldDirName + File.separator + MIGRATION_STATUS_FILENAME),
    "Migration is complete!");

// DatabaseInstaller.java (JDBC statements/result sets)
PreparedStatement selectParents = con.prepareStatement("select ...");
PreparedStatement updateParent = con.prepareStatement("update ...");
ResultSet parentSet = selectParents.executeQuery();
while (parentSet.next()) {
  // ...
}

