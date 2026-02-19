// UserManager.java (excerpt) — BEFORE (interface bloat)

/**
 * Interface to user, role and permissions management.
 */
public interface UserManager {

  // user CRUD
  void addUser(User newUser) throws WebloggerException;
  void saveUser(User user) throws WebloggerException;
  void removeUser(User user) throws WebloggerException;

  // user queries/search
  User getUser(String id) throws WebloggerException;
  User getUserByUserName(String userName) throws WebloggerException;
  List<User> getUsers(Boolean enabled, Date startDate, Date endDate, int offset, int length)
      throws WebloggerException;

  // permissions workflows
  void grantWeblogPermission(Weblog weblog, User user, List<String> actions) throws WebloggerException;
  void confirmWeblogPermission(Weblog weblog, User user) throws WebloggerException;
  void declineWeblogPermission(Weblog weblog, User user) throws WebloggerException;

  // roles
  void grantRole(String roleName, User user) throws WebloggerException;
  boolean hasRole(String roleName, User user) throws WebloggerException;

  // ... many more ...
}

