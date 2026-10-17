package com.spire.presentation;

import com.spire.presentation.collections.TagCollection;
import com.spire.presentation.drawing.animation.TimeLine;
import com.spire.presentation.drawing.transition.SlideShowTransition;

public interface INoteMasterSlide {
   Object getParent();

   long getSlideID();

   Theme getTheme();

   void setName(String s);

   Presentation getPresentation();

   ShapeCollection getShapes();

   void applyTheme(SlideColorScheme slidecolorscheme);

   SlideShowTransition getSlideShowTransition();

   void dispose();

   TimeLine getTimeline();

   SlideBackground getSlideBackground();

   TagCollection getTagsList();

   String getName();
}
