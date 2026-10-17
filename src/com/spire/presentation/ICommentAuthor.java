package com.spire.presentation;

import com.spire.presentation.collections.CommentCollection;
import com.spire.presentation.drawing.ExtensionList;

public interface ICommentAuthor {
   CommentCollection getCommentsList();

   String getInitials();

   int getColorIndex();

   int getLastIndex();

   void setName(String s);

   ExtensionList getExtensionList();

   long getId();

   void setInitials(String s);

   String getName();
}
