package com.spire.presentation.packages;

public class sprepga extends sprspga {
   public String spr_u201D_;

      public static boolean spr_u251E__uFE34__uFEFF__u2014_(com.spire.presentation.packages.sprepga arg0, com.spire.presentation.packages.sprepga arg1) {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprepga)(arg0)).spr_u201D_;
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprepga)(arg1)).spr_u201D_;
      boolean recoveredValue2 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      return recoveredValue2;
   }


   @Override
   public boolean equals(Object object) {
      return object instanceof sprepga ? spr_u251E__uFE34__uFEFF__u2014_/* $VF was: spr┞︴﻿— */((sprepga)object, this) : false;
   }

   @Override
   public String toString() {
      return this.spr_u201D_;
   }

   public static boolean spr_u25A5__uFE34__uFEFF__u2014_/* $VF was: spr▥︴﻿— */(String s) {
      int i;
      if ((i = sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s, ':')) < 0) {
         return false;
      }

      int j;
      int k = j = 0;

      while (k < i) {
         switch (s.charAt(j)) {
            case ',':
            default:
               if (!Character.isLetterOrDigit(s.charAt(j))) {
                  return false;
               }
            case '+':
            case '-':
            case '.':
               k = ++j;
         }
      }

      return true;
   }

   

   @Override
   public int hashCode() {
      return this.spr_u201D_.hashCode();
   }

      public static boolean spr_u21A1__uFE3B__uFEFF__u2014_(com.spire.presentation.packages.sprepga arg0, com.spire.presentation.packages.sprepga arg1) {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprepga)(arg0)).spr_u201D_;
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprepga)(arg1)).spr_u201D_;
      boolean recoveredValue2 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      if (!((recoveredValue2 ? 1 : 0) != 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }



   public sprepga(java.lang.String arg0) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprepga.spr_u25A5__uFE34__uFEFF__u2014_((java.lang.String)(arg0));
      this((java.lang.String)(arg0), (boolean)(recoveredValue0));
      return;
   }

   private sprepga(java.lang.String arg0, boolean arg1) {
      java.lang.String recoveredValue7;
      joinrecoveredValue0: {
if ((arg1 ? 1 : 0) == 0) {
         java.lang.String[] recoveredValue1 = new java.lang.String[2];
         java.lang.String recoveredValue2 = "N\u0015V\u000e]\u0012\u0015";
         java.lang.String recoveredValue3 = com.spire.presentation.packages.sprspq.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
         ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue3;
         ((java.lang.Object[])(recoveredValue1))[1] = arg0;
         java.lang.String recoveredValue4 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue1));
         recoveredValue7 = (java.lang.String)(recoveredValue4);
         break joinrecoveredValue0;
      } else {
         recoveredValue7 = (java.lang.String)(arg0);
         break joinrecoveredValue0;
      }
      }
      int recoveredValue11;
      joinrecoveredValue8: {
if ((arg1 ? 1 : 0) != 0) {
         recoveredValue11 = (int)(0);
         break joinrecoveredValue8;
      } else {
         recoveredValue11 = (int)(1);
         break joinrecoveredValue8;
      }
      }
      super((java.lang.String)(recoveredValue7), (boolean)(((recoveredValue11 & 1) != 0)));
      this.spr_u201D_ = arg0;
      return;
   }
}
