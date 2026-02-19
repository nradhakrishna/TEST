// Proposed refactoring — AFTER (ISP-aligned interfaces)

public interface UserCrudManager {
  void addUser(User newUser) throws WebloggerException;
  void saveUser(User user) throws WebloggerException;
  void removeUser(User user) throws WebloggerException;
}

public interface UserQueryService {
  User getUser(String id) throws WebloggerException;
  User getUserByUserName(String userName) throws WebloggerException;
  List<User> getUsers(Boolean enabled, Date startDate, Date endDate, int offset, int length)
      throws WebloggerException;
}

public interface RoleManager {
  void grantRole(String roleName, User user) throws WebloggerException;
  void revokeRole(String roleName, User user) throws WebloggerException;
  boolean hasRole(String roleName, User user) throws WebloggerException;
}

public interface WeblogPermissionManager {
  void grantWeblogPermission(Weblog weblog, User user, List<String> actions) throws WebloggerException;
  void confirmWeblogPermission(Weblog weblog, User user) throws WebloggerException;
  void declineWeblogPermission(Weblog weblog, User user) throws WebloggerException;
}

// Compatibility bridge (optional, gradual migration):
public interface UserManager extends UserCrudManager, UserQueryService, RoleManager, WeblogPermissionManager {}

