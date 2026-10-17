package com.spire.presentation.drawing.timeline;

import com.spire.presentation.packages.sprfap;

public enum AnimateType {
   All,
   Word,
   Letter;

   public static AnimateType getByTimelineIterateTypeValue(int i) {
      if (i == 0) {
         return All;
      } else if (i == 1) {
         return Word;
      } else if (i == 2) {
         return Letter;
      } else {
         throw new RuntimeException(sprfap.spr_u2156__u201C_/* $VF was: spr⅖“ */("][G\u0014[U@\u0014@AP\\\u0013Q]A^\u0014"));
      }
   }

   static {
      AnimateType[] aanimatetype = new AnimateType[3];
      boolean flag = true;
      aanimatetype[0] = All;
      aanimatetype[1] = Word;
      aanimatetype[2] = Letter;
   }
}
