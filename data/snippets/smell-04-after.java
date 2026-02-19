// Proposed refactoring — AFTER (split by responsibility)

public interface CategoryManager {
  void saveWeblogCategory(WeblogCategory cat) throws WebloggerException;
  void removeWeblogCategory(WeblogCategory cat) throws WebloggerException;
}

public interface CommentManager {
  void saveComment(WeblogEntryComment comment) throws WebloggerException;
  void removeComment(WeblogEntryComment comment) throws WebloggerException;
  List<WeblogEntryComment> getComments(CommentSearchCriteria csc) throws WebloggerException;
}

public interface TagManager {
  List<TagStat> getPopularTags(Weblog weblog, Date startDate, Date endDate, int offset, int length)
      throws WebloggerException;
}

public interface StatsService {
  long getCommentCount() throws WebloggerException;
  long getEntryCount() throws WebloggerException;
}

@com.google.inject.Singleton
public class JPAWeblogEntryManagerImpl implements WeblogEntryManager {
  private final CategoryManager categories;
  private final CommentManager comments;
  private final TagManager tags;
  private final StatsService stats;

  // Entry CRUD stays here; other concerns delegate to extracted collaborators.
}

