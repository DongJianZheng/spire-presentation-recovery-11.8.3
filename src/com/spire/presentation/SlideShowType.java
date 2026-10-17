package com.spire.presentation;

public enum SlideShowType {
   Present,
   Browse,
   Kiosk;

   static {
      SlideShowType[] aslideshowtype = new SlideShowType[3];
      boolean flag = true;
      aslideshowtype[0] = Present;
      aslideshowtype[1] = Browse;
      aslideshowtype[2] = Kiosk;
   }
}
