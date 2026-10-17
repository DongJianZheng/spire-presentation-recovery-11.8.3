package com.spire.presentation.packages;

@sprrsa
public class sprueka<TKey, TValue> extends spryhea {
   public static final boolean spr_u201D_ = !sprueka.class.desiredAssertionStatus();

   private TKey spr_u203C_;
   private TValue spr_u2031_;

   @Override
   public String toString() {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "[";
      astring[1] = this.spr_u2447_/* $VF was: spr⑇ */() != null ? this.spr_u2447_/* $VF was: spr⑇ */().toString() : "";
      astring[2] = spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("?f");
      astring[3] = this.spr_u2540_/* $VF was: spr╀ */() != null ? this.spr_u2540_/* $VF was: spr╀ */().toString() : "";
      astring[4] = "]";
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   @Override
   public boolean equals(java.lang.Object arg0) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprueka.spr_u201D_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         boolean recoveredValue1 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(null), (java.lang.Object)(arg0));
         if ((recoveredValue1 ? 1 : 0) == 0) {
            boolean recoveredValue2 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(this), (java.lang.Object)(arg0));
            if ((recoveredValue2 ? 1 : 0) == 0) {
               boolean recoveredValue3 = (arg0 instanceof com.spire.presentation.packages.sprueka);
               if ((recoveredValue3 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprueka recoveredValue4 = (com.spire.presentation.packages.sprueka)(arg0);
                  boolean recoveredValue5 = this.spr_u2591__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprueka)(recoveredValue4));
                  return recoveredValue5;
               } else {
                  return ((0 & 1) != 0);
               }
            } else {
               return ((1 & 1) != 0);
            }
         } else {
            return ((0 & 1) != 0);
         }
      } else {
         if (arg0 != null) {
            boolean recoveredValue6 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(null), (java.lang.Object)(arg0));
            if ((recoveredValue6 ? 1 : 0) == 0) {
               boolean recoveredValue7 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(this), (java.lang.Object)(arg0));
               if ((recoveredValue7 ? 1 : 0) == 0) {
                  boolean recoveredValue8 = (arg0 instanceof com.spire.presentation.packages.sprueka);
                  if ((recoveredValue8 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprueka recoveredValue9 = (com.spire.presentation.packages.sprueka)(arg0);
                     boolean recoveredValue10 = this.spr_u2591__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprueka)(recoveredValue9));
                     return recoveredValue10;
                  } else {
                     return ((0 & 1) != 0);
                  }
               } else {
                  return ((1 & 1) != 0);
               }
            } else {
               return ((0 & 1) != 0);
            }
         } else {
            java.lang.AssertionError recoveredValue12 = new java.lang.AssertionError();
            throw recoveredValue12;
         }
      }
   }

   public sprueka() {
   }

      public static boolean spr_u2020__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprueka arg0, com.spire.presentation.packages.sprueka arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprueka)(arg0)).equals((java.lang.Object)(arg1));
      return recoveredValue0;
   }


   public TValue spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   public sprueka spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprueka sprueka = new sprueka();
      this.spr_u25A8__u2447__uFEFF__u2014_/* $VF was: spr▨⑇﻿— */(sprueka);
      return sprueka;
   }

   public TKey spr_u2447_/* $VF was: spr⑇ */() {
      return this.spr_u203C_;
   }

   public void spr_u25A8__u2447__uFEFF__u2014_/* $VF was: spr▨⑇﻿— */(sprueka sprueka) {
      sprueka.spr_u203C_ = this.spr_u203C_;
      sprueka.spr_u2031_ = this.spr_u2031_;
   }

   @Override
   public int hashCode() {
      int i = this.spr_u203C_ != null ? this.spr_u203C_.hashCode() : 0;
      return 31 * i + (this.spr_u2031_ != null ? this.spr_u2031_.hashCode() : 0);
   }

   @Override
   public Object clone() {
      return this.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   public sprueka(TKey object, TValue object1) {
      this.spr_u203C_ = (TKey)object;
      this.spr_u2031_ = (TValue)object1;
   }

   private boolean spr_u2591__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprueka arg0) {
      java.lang.Object recoveredValue0 = ((com.spire.presentation.packages.sprueka)(arg0)).spr_u203C_;
      java.lang.Object recoveredValue1 = ((com.spire.presentation.packages.sprueka)(this)).spr_u203C_;
      boolean recoveredValue2 = com.spire.presentation.packages.sprriia.spr_u2533__u2019_((java.lang.Object)(recoveredValue0), (java.lang.Object)(recoveredValue1));
      if ((recoveredValue2 ? 1 : 0) == 0) {
         return ((0 & 1) != 0);
      } else {
         java.lang.Object recoveredValue3 = ((com.spire.presentation.packages.sprueka)(arg0)).spr_u2031_;
         java.lang.Object recoveredValue4 = ((com.spire.presentation.packages.sprueka)(this)).spr_u2031_;
         boolean recoveredValue5 = com.spire.presentation.packages.sprriia.spr_u2533__u2019_((java.lang.Object)(recoveredValue3), (java.lang.Object)(recoveredValue4));
         if ((recoveredValue5 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   public void spr_uFEFF__u2014__u252F_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprueka recoveredValue0 = (com.spire.presentation.packages.sprueka)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprueka)(this)).spr_u25A8__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprueka)(recoveredValue0));
      return;
   }

}
