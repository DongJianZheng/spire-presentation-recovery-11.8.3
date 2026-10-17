package com.spire.presentation.packages;

public class sprnlea extends spryhea {
   public float spr_u203C_;
   public float spr_u201D_;
   public float spr_u2031_;

      public static boolean spr_u2021__u00AE__uFEFF__u2014_(com.spire.presentation.packages.sprnlea arg0, com.spire.presentation.packages.sprnlea arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprnlea)(arg0)).spr_u203C_;
      float recoveredValue1 = ((com.spire.presentation.packages.sprnlea)(arg1)).spr_u203C_;
      int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
      if (recoveredValue2 != 0) {
         return ((0 & 1) != 0);
      } else {
         float recoveredValue3 = ((com.spire.presentation.packages.sprnlea)(arg0)).spr_u201D_;
         float recoveredValue4 = ((com.spire.presentation.packages.sprnlea)(arg1)).spr_u201D_;
         int recoveredValue5 = (recoveredValue3 > recoveredValue4 ? 1 : recoveredValue3 == recoveredValue4 ? 0 : -1);
         if (recoveredValue5 != 0) {
            return ((0 & 1) != 0);
         } else {
            float recoveredValue6 = ((com.spire.presentation.packages.sprnlea)(arg0)).spr_u2031_;
            float recoveredValue7 = ((com.spire.presentation.packages.sprnlea)(arg1)).spr_u2031_;
            int recoveredValue8 = (recoveredValue6 > recoveredValue7 ? 1 : recoveredValue6 == recoveredValue7 ? 0 : -1);
            if (!(recoveredValue8 != 0)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
      }
   }


   @Override
   public boolean equals(Object object) {
      return object instanceof sprnlea ? spr_u2021__u00AE__uFEFF__u2014_/* $VF was: spr‡®﻿— */((sprnlea)object, this) : false;
   }

   public sprnlea spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprnlea sprnlea = new sprnlea();
      this.spr_u258E__u00AE__uFEFF__u2014_/* $VF was: spr▎®﻿— */(sprnlea);
      return sprnlea;
   }

      public static boolean spr_u2533__u00A9__uFEFF__u2014_(com.spire.presentation.packages.sprnlea arg0, com.spire.presentation.packages.sprnlea arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprnlea.spr_u2021__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprnlea)(arg0), (com.spire.presentation.packages.sprnlea)(arg1));
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


   @Override
   public int hashCode() {
      return super.hashCode();
   }

   public void spr_u258E__u00AE__uFEFF__u2014_/* $VF was: spr▎®﻿— */(sprnlea sprnlea) {
      sprnlea.spr_u203C_ = this.spr_u203C_;
      sprnlea.spr_u201D_ = this.spr_u201D_;
      sprnlea.spr_u2031_ = this.spr_u2031_;
   }

      public static boolean spr_u25A1__u00AE__uFEFF__u2014_(com.spire.presentation.packages.sprnlea arg0, com.spire.presentation.packages.sprnlea arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprnlea)(arg0)).equals((java.lang.Object)(arg1));
      return recoveredValue0;
   }


   @Override
   public Object clone() {
      return this.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   @Override
   public String toString() {
      sprghha sprghhax;
      sprghha sprghhax__local50_15 = sprghhax = new sprghha();
      String s = sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("Pu6V;\u0017M\u0019v\u0016");
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = this.spr_u203C_;
      sprghhax__local50_15.spr_u2447__u21C7__uFEFF__u2014_/* $VF was: spr⑇⇇﻿— */(s, aobject);
      s = sprmpd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004v\u0019T\u0014\u0015b\u001bY\u0014");
      aobject = new Object[1];
      flag = true;
      aobject[0] = this.spr_u201D_;
      sprghhax__local50_15.spr_u2447__u21C7__uFEFF__u2014_/* $VF was: spr⑇⇇﻿— */(s, aobject);
      s = sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("+w6V;\u0017M\u0019vp");
      aobject = new Object[1];
      flag = true;
      aobject[0] = this.spr_u2031_;
      sprghhax__local50_15.spr_u2447__u21C7__uFEFF__u2014_/* $VF was: spr⑇⇇﻿— */(s, aobject);
      return sprghhax__local50_15.toString();
   }

   public void spr_uFEFF__u2014__u252F_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprnlea recoveredValue0 = (com.spire.presentation.packages.sprnlea)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprnlea)(this)).spr_u258E__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprnlea)(recoveredValue0));
      return;
   }

}
