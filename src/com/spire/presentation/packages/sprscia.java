package com.spire.presentation.packages;

public final class sprscia extends sprocia {
   private boolean spr_u2031_;

   @Override
   public boolean spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(String s, String s1) {
      return this.spr_u2031_ ? this.spr_u3004__u252B_/* $VF was: spr〄┫ */(s, s1) == 0 : sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, s1);
   }

   public sprscia(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   @Override
   public int spr_u215E__u2521_/* $VF was: spr⅞┡ */(String s) {
      if (s == null) {
         throw new sprkyja("s");
      } else {
         return this.spr_u2031_ ? s.toLowerCase().hashCode() : s.hashCode();
      }
   }

   @Override
   public int spr_u3004__u252B_/* $VF was: spr〄┫ */(String s, String s1) {
      return this.spr_u2031_ ? s.compareToIgnoreCase(s1) : s.compareTo(s1);
   }
public boolean spr_u2533__u2019_(java.lang.Object arg0, java.lang.Object arg1) {
      java.lang.String recoveredValue0 = (java.lang.String)((java.lang.Object)(arg0));
      java.lang.String recoveredValue1 = (java.lang.String)((java.lang.Object)(arg1));
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprscia)(this)).spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      return recoveredValue2;
   }


   public int spr_u252B__u2018_(java.lang.Object arg0) {
      java.lang.String recoveredValue0 = (java.lang.String)((java.lang.Object)(arg0));
      int recoveredValue1 = ((com.spire.presentation.packages.sprscia)(this)).spr_u215E__u2521_((java.lang.String)(recoveredValue0));
      return (int)(recoveredValue1);
   }


   public int compare(java.lang.Object arg0, java.lang.Object arg1) {
      java.lang.String recoveredValue0 = (java.lang.String)((java.lang.Object)(arg0));
      java.lang.String recoveredValue1 = (java.lang.String)((java.lang.Object)(arg1));
      int recoveredValue2 = ((com.spire.presentation.packages.sprscia)(this)).spr_u3004__u252B_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      return (int)(recoveredValue2);
   }

}
