// DatabaseInstaller.java (excerpt) — BEFORE

// the name of the property which holds the dbversion value
private static final String DBVERSION_PROP = "roller.database.version";

// ...

try {
    // ...
} catch (Exception ex) {
    if (messages != null) {
        messages.addAll(runner.getMessages());
    }

    errorMessage("Problem upgrading database to version 400", ex);
    throw new StartupException("Problem upgrading database to version 400", ex);
}

// ...

PreparedStatement selectParents = con.prepareStatement(
    "select categoryid, ancestorid from weblogcategoryassoc where relation='PARENT'");
PreparedStatement updateParent = con.prepareStatement(
    "update weblogcategory set parentid=? where id=?");
ResultSet parentSet = selectParents.executeQuery();
while (parentSet.next()) {
    String categoryid = parentSet.getString(1);
    String parentid = parentSet.getString(2);
    updateParent.clearParameters();
    updateParent.setString(1, parentid);
    updateParent.setString(2, categoryid);
    updateParent.executeUpdate();
}
