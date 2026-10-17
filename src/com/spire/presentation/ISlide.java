package com.spire.presentation;

import com.spire.presentation.collections.OleObjectCollection;
import com.spire.presentation.collections.TagCollection;
import com.spire.presentation.drawing.animation.TimeLine;
import com.spire.presentation.drawing.transition.SlideShowTransition;
import com.spire.presentation.packages.spralq;
import com.spire.presentation.packages.sprgtja;
import com.spire.presentation.packages.sprmrz;
import com.spire.presentation.packages.sprsuja;
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;

public interface ISlide {
   Comment[] getComments();

   void replaceFirstText(String s, String s1, boolean flag);

   BufferedImage saveAsImage(int i, int j);

   void spr_u2102__u00B6_/* $VF was: sprℂ¶ */(sprmrz sprmrz, spralq spralq, int[] aint) throws IOException;

   void setShowMasterShape(boolean flag);

   NotesSlide addNotesSlide();

   ArrayList getAllTextFrame();

   void setMasterSlideID(long i);

   boolean getHidden();

   void spr_u233A__u2026_/* $VF was: spr⌺… */(ICommentAuthor icommentauthor, String s, sprsuja sprsuja, sprgtja sprgtja);

   void setTitle(String s);

   Comment[] getComments(String s);

   void deleteComment(Comment comment);

   GroupShape groupShapes(ArrayList<Shape> arraylist);

   OleObjectCollection getOleObjects();

   BufferedImage saveAsImage();

   PortionEx getFindFirstTextAsRange(String s);

   byte[] saveToSVG();

   void setLayout(ILayout ilayout) throws Exception;

   ShapeCollection getShapes();

   IShape[] getPlaceholderShapes(PlaceholderEx placeholderex);

   void deleteComment(ICommentAuthor icommentauthor, String s);

   NotesSlide getNotesSlide();

   void applyTheme(SlideColorScheme slidecolorscheme);

   void setName(String s);

   SlideBackground getDisplaySlideBackground();

   void deleteComment(ICommentAuthor icommentauthor);

   void deleteComment(String s);

   SlideBackground getSlideBackground();

   void getReplaceAndFormatText(String s, String s1, PortionFormatEx portionformatex);

   String getName();

   boolean getShowMasterShape();

   Theme getTheme();

   Comment[] getComments(ICommentAuthor icommentauthor);

   Presentation getPresentation();

   void setHidden(boolean flag);

   TagCollection getTagsList();

   int getSlideNumber();

   void setSlideNumber(int i);

   void addComment(Comment comment);

   long getMasterSlideID();

   void replaceAllText(String s, String s1, boolean flag);

   BufferedImage saveAsImage(int i, int j, boolean flag);

   long getSlideID();

   String getTitle();

   SlideShowTransition getSlideShowTransition();

   void saveToFile(String s, FileFormat fileformat) throws Exception;

   void addComment(ICommentAuthor icommentauthor, String s, Point2D point2d, Date date);

   void ungroup(GroupShape groupshape);

   void dispose();

   TimeLine getTimeline();

   Comment[] getComments(ICommentAuthor icommentauthor, String s);

   ILayout getLayout();
}
