package com.spire.presentation.packages;

public class sprqkja extends spryhea {
   public static final boolean spr_u2031_ = !sprqkja.class.desiredAssertionStatus();

   private int spr_u203C_;
   private int spr_u201D_;

   public sprqkja() {
   }

   public int spr_u2530__u21C7_/* $VF was: spr┰⇇ */() {
      return this.spr_u203C_;
   }

   @Override
   public boolean equals(Object object) {
      if (!spr_u2031_ && object == null) {
         throw new AssertionError();
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(null, object)) {
         return false;
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, object)) {
         return true;
      } else {
         return !(object instanceof sprqkja) ? false : this.spr_u2594__u233C__uFEFF__u2014_/* $VF was: spr▔⌼﻿— */((sprqkja)object);
      }
   }

   @Override
   public int hashCode() {
      int i = this.spr_u203C_;
      return 31 * i + this.spr_u201D_;
   }

   public int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u201D_;
   }

   public sprqkja(int i, int j) {
      this.spr_u203C_ = i;
      this.spr_u201D_ = j;
   }

      public static boolean spr_u258A__u233E__uFEFF__u2014_(com.spire.presentation.packages.sprqkja arg0, com.spire.presentation.packages.sprqkja arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprqkja)(arg0)).equals((java.lang.Object)(arg1));
      return recoveredValue0;
   }


   @Override
   public Object clone() {
      return this.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   public sprqkja spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprqkja sprqkja = new sprqkja();
      this.spr_u3004__u233C__uFEFF__u2014_/* $VF was: spr〄⌼﻿— */(sprqkja);
      return sprqkja;
   }

   public void spr_u3004__u233C__uFEFF__u2014_/* $VF was: spr〄⌼﻿— */(sprqkja sprqkja) {
      sprqkja.spr_u203C_ = this.spr_u203C_;
      sprqkja.spr_u201D_ = this.spr_u201D_;
   }

   public void spr_u215B__u2505_/* $VF was: spr⅛┅ */(int i) {
      this.spr_u201D_ = i;
   }

   public void spr_u2444__u233E__uFEFF__u2014_/* $VF was: spr⑄⌾﻿— */(int i) {
      this.spr_u203C_ = i;
   }

   private boolean spr_u2594__u233C__uFEFF__u2014_(com.spire.presentation.packages.sprqkja arg0) {
      int recoveredValue0 = arg0.spr_u203C_;
      int recoveredValue1 = this.spr_u203C_;
      if (recoveredValue0 != recoveredValue1) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue2 = arg0.spr_u201D_;
         int recoveredValue3 = this.spr_u201D_;
         if (recoveredValue2 != recoveredValue3) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   public void spr_uFEFF__u2014__u252F_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprqkja recoveredValue0 = (com.spire.presentation.packages.sprqkja)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprqkja)(this)).spr_u3004__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprqkja)(recoveredValue0));
      return;
   }

}
