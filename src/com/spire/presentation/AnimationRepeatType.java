package com.spire.presentation;

public enum AnimationRepeatType {
   Number,
   UtilNextClick,
   UtilEndOfSlide;

   static {
      AnimationRepeatType[] aanimationrepeattype = new AnimationRepeatType[3];
      boolean flag = true;
      aanimationrepeattype[0] = Number;
      aanimationrepeattype[1] = UtilNextClick;
      aanimationrepeattype[2] = UtilEndOfSlide;
   }
}
