package com.spire.presentation.packages;

import com.spire.presentation.drawing.animation.TimeNodePresetClassType;

public class sprcss {
   private static sprvqz spr_u2031_;

   static {
      String[] astring = new String[6];
      boolean flag = true;
      astring[0] = "entr";
      astring[1] = "exit";
      astring[2] = "emph";
      astring[3] = "path";
      astring[4] = "verb";
      astring[5] = "mediacall";
      spr_u2031_ = new sprvqz(astring);
   }

   public static String spr_u215F__u2555_/* $VF was: spr⅟╕ */(TimeNodePresetClassType timenodepresetclasstype) {
      return spr_u2031_.spr_u2534_/* $VF was: spr┴ */(timenodepresetclasstype.getValue());
   }

   public static TimeNodePresetClassType spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return TimeNodePresetClassType.getStringAlignmentFromValue(spr_u2031_.spr_u251A_/* $VF was: spr┚ */(s));
   }
}
