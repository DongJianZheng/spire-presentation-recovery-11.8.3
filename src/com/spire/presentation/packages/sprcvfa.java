package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Map;

public class sprcvfa extends sprrqfa {
   private final Map<Integer, Integer> spr_u2031_ = new HashMap<>();

   @Override
   public int spr_u00A9__u2019_(int arg0) {
      java.util.Map recoveredValue0 = ((com.spire.presentation.packages.sprcvfa)(this)).spr_u2031_;
      java.lang.Integer recoveredValue1 = java.lang.Integer.valueOf((int)(arg0));
      java.lang.Object recoveredValue2 = ((java.util.Map)(recoveredValue0)).get((java.lang.Object)(recoveredValue1));
      java.lang.Integer recoveredValue3 = (java.lang.Integer)(recoveredValue2);
      java.lang.Integer recoveredValue4 = recoveredValue3;
      if (recoveredValue3 != null) {
         int recoveredValue5 = ((java.lang.Integer)(recoveredValue4)).intValue();
         return (int)(recoveredValue5);
      } else {
         com.spire.presentation.packages.sprvna recoveredValue6 = ((com.spire.presentation.packages.sprrqfa)(this)).spr_u2031_;
         int recoveredValue7 = ((com.spire.presentation.packages.sprvna)(recoveredValue6)).spr_u00A9__u2019_((int)(arg0));
         java.lang.Integer recoveredValue8 = java.lang.Integer.valueOf((int)(recoveredValue7));
         java.lang.Integer recoveredValue9 = recoveredValue8;
         java.util.Map recoveredValue10 = ((com.spire.presentation.packages.sprcvfa)(this)).spr_u2031_;
         java.lang.Integer recoveredValue11 = java.lang.Integer.valueOf((int)(arg0));
         java.lang.Object recoveredValue12 = ((java.util.Map)(recoveredValue10)).put((java.lang.Object)(recoveredValue11), (java.lang.Object)(recoveredValue9));
         int recoveredValue13 = ((java.lang.Integer)(recoveredValue9)).intValue();
         return (int)(recoveredValue13);
      }
   }

   public sprcvfa(sprvna sprvna) {
      super(sprvna);
   }
}
