package com.spire.presentation.drawing.animation;

public enum GraphicBuildType {
   BUILD_AS_ONE,
   BUILD_AS_SERIES,
   BUILD_AS_CATEGORY,
   BUILD_AS_SERIES_ELEMENT,
   BUILD_AS_CATEGORY_ELEMENT;

   static {
      GraphicBuildType[] agraphicbuildtype = new GraphicBuildType[5];
      boolean flag = true;
      agraphicbuildtype[0] = BUILD_AS_ONE;
      agraphicbuildtype[1] = BUILD_AS_SERIES;
      agraphicbuildtype[2] = BUILD_AS_CATEGORY;
      agraphicbuildtype[3] = BUILD_AS_SERIES_ELEMENT;
      agraphicbuildtype[4] = BUILD_AS_CATEGORY_ELEMENT;
   }
}
