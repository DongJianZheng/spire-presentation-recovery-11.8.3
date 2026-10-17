package com.spire.presentation.packages;

public class sproaka<TKey, TValue> extends spryhea implements sprmba<TKey>, sprxt {
   public static final boolean spr_u2031_ = !sprqbka.class.desiredAssertionStatus();

   private TKey spr_u203C_;
   private sprafka spr_u201D_ = new sprafka();

   public void spr_u257A__u2446__uFEFF__u2014_/* $VF was: spr╺⑆﻿— */() {
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int hashCode() {
      int i = this.spr_u201D_ != null ? this.spr_u201D_.hashCode() : 0;
      return 31 * i + (this.spr_u203C_ != null ? this.spr_u203C_.hashCode() : 0);
   }

   public sproaka() {
   }

   @Override
   public Object clone() {
      return this.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   public sproaka(sprqbka<TKey, TValue> sprqbka) {
      this();
      sprqbka.spr_u2595__u2446__uFEFF__u2014_/* $VF was: spr▕⑆﻿— */(sprqbka).spr_u222D__u00AC_/* $VF was: spr∭¬ */().spr_u2584__u2446__uFEFF__u2014_/* $VF was: spr▄⑆﻿— */(this.spr_u201D_);
   }

   @Override
   public boolean equals(java.lang.Object arg0) {
      boolean recoveredValue0 = com.spire.presentation.packages.sproaka.spr_u2031_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         boolean recoveredValue1 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(null), (java.lang.Object)(arg0));
         if ((recoveredValue1 ? 1 : 0) == 0) {
            boolean recoveredValue2 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(this), (java.lang.Object)(arg0));
            if ((recoveredValue2 ? 1 : 0) == 0) {
               boolean recoveredValue3 = (arg0 instanceof com.spire.presentation.packages.sproaka);
               if ((recoveredValue3 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sproaka recoveredValue4 = (com.spire.presentation.packages.sproaka)(arg0);
                  boolean recoveredValue5 = this.spr_u2530__u2447__uFEFF__u2014_((com.spire.presentation.packages.sproaka)(recoveredValue4));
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
                  boolean recoveredValue8 = (arg0 instanceof com.spire.presentation.packages.sproaka);
                  if ((recoveredValue8 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sproaka recoveredValue9 = (com.spire.presentation.packages.sproaka)(arg0);
                     boolean recoveredValue10 = this.spr_u2530__u2447__uFEFF__u2014_((com.spire.presentation.packages.sproaka)(recoveredValue9));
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

   @Override
   public boolean hasNext() {
      return this.spr_u2593__u2446__uFEFF__u2014_/* $VF was: spr▓⑆﻿— */();
   }

   public TKey spr_u2546__u2446__uFEFF__u2014_/* $VF was: spr╆⑆﻿— */() {
      return this.spr_u203C_;
   }

   public boolean spr_u2593__u2446__uFEFF__u2014_() {
      com.spire.presentation.packages.sprafka recoveredValue0 = ((com.spire.presentation.packages.sproaka)(this)).spr_u201D_;
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprafka)(recoveredValue0)).hasNext();
      if ((recoveredValue1 ? 1 : 0) != 0) {
         com.spire.presentation.packages.sprafka recoveredValue2 = ((com.spire.presentation.packages.sproaka)(this)).spr_u201D_;
         com.spire.presentation.packages.spryfka recoveredValue3 = ((com.spire.presentation.packages.sprafka)(recoveredValue2)).spr_u253A__u2536_();
         com.spire.presentation.packages.sprmdka recoveredValue4 = (com.spire.presentation.packages.sprmdka)(recoveredValue3);
         java.lang.Object recoveredValue5 = ((com.spire.presentation.packages.sprmdka)(recoveredValue4)).spr_u201D_;
         ((com.spire.presentation.packages.sproaka)(this)).spr_u203C_ = recoveredValue5;
         return ((1 & 1) != 0);
      } else {
         return ((0 & 1) != 0);
      }
   }

   @Override
   public void dispose() {
      this.spr_u201D_.dispose();
   }

   public sprtca spr_u322E__u20DE__u2447__uFEFF__u2014_/* $VF was: spr㈮⃞⑇﻿— */() {
      return new sprxeka(this);
   }

   public void spr_u2556__u2447__uFEFF__u2014_/* $VF was: spr╖⑇﻿— */(sproaka sproaka) {
      this.spr_u201D_.spr_u2584__u2446__uFEFF__u2014_/* $VF was: spr▄⑆﻿— */(sproaka.spr_u201D_);
      sproaka.spr_u203C_ = this.spr_u203C_;
   }

   @Override
   public void remove() {
      this.spr_u2446__u2447__uFEFF__u2014_/* $VF was: spr⑆⑇﻿— */();
   }

   @Override
   public TKey next() {
      return this.spr_u2546__u2446__uFEFF__u2014_/* $VF was: spr╆⑆﻿— */();
   }

   public void spr_u2446__u2447__uFEFF__u2014_/* $VF was: spr⑆⑇﻿— */() {
      throw new sprmmia();
   }

      public static boolean spr_u2444__u2447__uFEFF__u2014_(com.spire.presentation.packages.sproaka arg0, com.spire.presentation.packages.sproaka arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sproaka)(arg0)).equals((java.lang.Object)(arg1));
      return recoveredValue0;
   }


   public sproaka spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sproaka sproaka = new sproaka();
      this.spr_u2556__u2447__uFEFF__u2014_/* $VF was: spr╖⑇﻿— */(sproaka);
      return sproaka;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u257A__u2446__uFEFF__u2014_/* $VF was: spr╺⑆﻿— */();
   }

   public static com.spire.presentation.packages.sprafka spr_u2543__u2446__uFEFF__u2014_(com.spire.presentation.packages.sproaka arg0) {
      com.spire.presentation.packages.sprafka recoveredValue0 = ((com.spire.presentation.packages.sproaka)(arg0)).spr_u201D_;
      return (com.spire.presentation.packages.sprafka)(recoveredValue0);
   }

   private boolean spr_u2530__u2447__uFEFF__u2014_(com.spire.presentation.packages.sproaka arg0) {
      com.spire.presentation.packages.sprafka recoveredValue0 = ((com.spire.presentation.packages.sproaka)(arg0)).spr_u201D_;
      com.spire.presentation.packages.sprafka recoveredValue1 = ((com.spire.presentation.packages.sproaka)(this)).spr_u201D_;
      boolean recoveredValue2 = com.spire.presentation.packages.sprriia.spr_u2533__u2019_((java.lang.Object)(recoveredValue0), (java.lang.Object)(recoveredValue1));
      if ((recoveredValue2 ? 1 : 0) == 0) {
         return ((0 & 1) != 0);
      } else {
         java.lang.Object recoveredValue3 = ((com.spire.presentation.packages.sproaka)(arg0)).spr_u203C_;
         java.lang.Object recoveredValue4 = ((com.spire.presentation.packages.sproaka)(this)).spr_u203C_;
         boolean recoveredValue5 = com.spire.presentation.packages.sprriia.spr_u2533__u2019_((java.lang.Object)(recoveredValue3), (java.lang.Object)(recoveredValue4));
         if ((recoveredValue5 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   public static java.lang.Object spr_u257E__u2446__uFEFF__u2014_(com.spire.presentation.packages.sproaka arg0) {
      java.lang.Object recoveredValue0 = ((com.spire.presentation.packages.sproaka)(arg0)).spr_u203C_;
      return (java.lang.Object)(recoveredValue0);
   }

   public void spr_uFEFF__u2014__u252F_(java.lang.Object arg0) {
      com.spire.presentation.packages.sproaka recoveredValue0 = (com.spire.presentation.packages.sproaka)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sproaka)(this)).spr_u2556__u2447__uFEFF__u2014_((com.spire.presentation.packages.sproaka)(recoveredValue0));
      return;
   }

}
