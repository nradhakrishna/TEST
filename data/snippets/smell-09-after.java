// Weblog.java + WeblogEntry.java (excerpts) — AFTER (explicit, intentional behavior)

public void setCommentModerationRequired(boolean modRequired) {
  throw new UnsupportedOperationException(
      "Comment moderation is derived from configuration and cannot be set directly");
}

public void setPermalink(String string) {
  throw new UnsupportedOperationException("Permalink is derived and cannot be set directly");
}

public void setPermaLink(String string) {
  throw new UnsupportedOperationException("Permalink is derived and cannot be set directly");
}

public void setDisplayTitle(String string) {
  throw new UnsupportedOperationException("Display title is derived and cannot be set directly");
}

public void setRss09xDescription(String string) {
  throw new UnsupportedOperationException("RSS description is derived and cannot be set directly");
}

