package com.spire.presentation.packages;

import java.util.Comparator;

public abstract class sprocia implements Comparator, sprhwa<String> {
   public static sprocia spr_u2026_ = new sprscia(true);
   public static sprocia spr_u203C_ = new spreqja(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */(), false);
   public static sprocia spr_u201D_ = new sprscia(false);
   public static sprocia spr_u2031_ = new spreqja(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */(), true);

   public static sprocia spr_u201C__u2242__uFEFF__u2014_/* $VF was: spr“≂﻿— */() {
      return spr_u2031_;
   }

   public static sprocia spr_u25A9__u2528_/* $VF was: spr▩┨ */() {
      return new spreqja(sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */(), false);
   }

   public static sprocia spr_u25A4__u2242__uFEFF__u2014_/* $VF was: spr▤≂﻿— */() {
      return spr_u2026_;
   }

   public static sprocia spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */() {
      return spr_u203C_;
   }

   public abstract int spr_u215E__u2521_/* $VF was: spr⅞┡ */(String s);

   public int spr_u252B__u2018_(java.lang.Object arg0) {
      java.lang.String recoveredValue0 = (java.lang.String)((java.lang.Object)(arg0));
      int recoveredValue1 = ((com.spire.presentation.packages.sprocia)(this)).spr_u215E__u2521_((java.lang.String)(recoveredValue0));
      return (int)(recoveredValue1);
   }

   public static sprocia spr_u215F__u2242__uFEFF__u2014_/* $VF was: spr⅟≂﻿— */() {
      return spr_u201D_;
   }

   public static sprocia spr_u2121__u222F__uFEFF__u2014_/* $VF was: spr℡∯﻿— */(sprvfja sprvfja, boolean i) {
      if (sprvfja == null) {
         throw new sprkyja("culture");
      } else {
         return new spreqja(sprvfja, (boolean)i);
      }
   }

   public abstract int spr_u3004__u252B_/* $VF was: spr〄┫ */(String s, String s1);

   public abstract boolean spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(String s, String s1);

   public static sprocia spr_u2109__u2242__uFEFF__u2014_/* $VF was: spr℉≂﻿— */() {
      return new spreqja(sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */(), true);
   }

   public boolean spr_u2533__u2019_(java.lang.Object arg0, java.lang.Object arg1) {
      java.lang.String recoveredValue0 = (java.lang.String)((java.lang.Object)(arg0));
      java.lang.String recoveredValue1 = (java.lang.String)((java.lang.Object)(arg1));
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprocia)(this)).spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      return recoveredValue2;
   }


   public int compare(java.lang.Object arg0, java.lang.Object arg1) {
      java.lang.String recoveredValue0 = (java.lang.String)((java.lang.Object)(arg0));
      java.lang.String recoveredValue1 = (java.lang.String)((java.lang.Object)(arg1));
      int recoveredValue2 = ((com.spire.presentation.packages.sprocia)(this)).spr_u3004__u252B_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      return (int)(recoveredValue2);
   }

}
