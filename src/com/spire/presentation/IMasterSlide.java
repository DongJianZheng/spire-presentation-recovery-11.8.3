package com.spire.presentation;

import com.spire.presentation.collections.IMasterLayouts;
import com.spire.presentation.collections.TagCollection;
import com.spire.presentation.drawing.ColorSchemeIndex;
import com.spire.presentation.drawing.SchemeColor;
import com.spire.presentation.drawing.animation.TimeLine;
import com.spire.presentation.drawing.transition.SlideShowTransition;
import java.util.HashMap;

public interface IMasterSlide {
   TextStyle getOtherStyle();

   HashMap<SchemeColor, ColorSchemeIndex> getColorMap();

   TagCollection getTagsList();

   SlideBackground getSlideBackground();

   SlideShowTransition getSlideShowTransition();

   long getSlideID();

   void dispose();

   String getName();

   Object getParent();

   TextStyle getBodyStyle();

   void setName(String s);

   void applyTheme(SlideColorScheme slidecolorscheme);

   IMasterLayouts getLayouts();

   ISlide[] getDependingSlides();

   ShapeCollection getShapes();

   TimeLine getTimeline();

   Presentation getPresentation();

   TextStyle getTitleStyle();

   Theme getTheme();
}
