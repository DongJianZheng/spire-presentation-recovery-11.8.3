package com.spire.presentation.packages;

@sprrsa
public class sprhcka<T> extends spryhea implements sprmba<T>, sprxt {
   public static final boolean spr_u2018_ = !sprnfka.class.desiredAssertionStatus();

   private static final int spr_u2020_ = -1;
   private sprnfka<T> spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private static final int spr_u2031_ = -2;

   @Override
   public boolean hasNext() {
      if (this.spr_u203C_ != sprnfka.spr_u322C__u20DD__u2446__uFEFF__u2014_/* $VF was: spr㈬⃝⑆﻿— */(this.spr_u2026_)) {
         throw new IllegalStateException();
      }

      if (this.spr_u201D_ == -2) {
         this.spr_u201D_ = sprnfka.spr_u25A5__u2447__uFEFF__u2014_/* $VF was: spr▥⑇﻿— */(this.spr_u2026_);
      }

      return this.spr_u201D_ != -1 && --this.spr_u201D_ != -1;
   }

   @Override
   public Object clone() {
      return this.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   @Override
   public void dispose() {
      this.spr_u201D_ = -1;
   }

   public void spr_u257C__u2446__uFEFF__u2014_/* $VF was: spr╼⑆﻿— */(sprhcka sprhcka) {
      sprhcka.spr_u2026_ = this.spr_u2026_;
      sprhcka.spr_u201D_ = this.spr_u201D_;
      sprhcka.spr_u203C_ = this.spr_u203C_;
   }

   public sprhcka() {
   }

   @Override
   public boolean equals(Object object) {
      if (!spr_u2018_ && object == null) {
         throw new AssertionError();
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(null, object)) {
         return false;
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, object)) {
         return true;
      } else {
         return !(object instanceof sprhcka) ? false : this.spr_u222C__u2447__uFEFF__u2014_/* $VF was: spr∬⑇﻿— */((sprhcka)object);
      }
   }

   @Override
   public T next() {
      if (this.spr_u201D_ < 0) {
         throw new spreica();
      } else {
         return (T)sprnfka.spr_u2030__u2447__uFEFF__u2014_/* $VF was: spr‰⑇﻿— */(this.spr_u2026_)[this.spr_u201D_];
      }
   }

   @Override
   public void remove() {
      throw new sprrdia();
   }

   public sprhcka(sprnfka<T> sprnfka) {
      this.spr_u2026_ = sprnfka;
      this.spr_u201D_ = -2;
      this.spr_u203C_ = sprnfka.spr_u322C__u20DD__u2446__uFEFF__u2014_/* $VF was: spr㈬⃝⑆﻿— */(sprnfka);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      if (this.spr_u203C_ != sprnfka.spr_u322C__u20DD__u2446__uFEFF__u2014_/* $VF was: spr㈬⃝⑆﻿— */(this.spr_u2026_)) {
         throw new IllegalStateException();
      }

      this.spr_u201D_ = -2;
   }

   @Override
   public int hashCode() {
      int i = this.spr_u2026_ != null ? this.spr_u2026_.hashCode() : 0;
      i = 31 * i + this.spr_u201D_;
      return 31 * i + this.spr_u203C_;
   }

   public sprhcka spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprhcka sprhcka = new sprhcka();
      this.spr_u257C__u2446__uFEFF__u2014_/* $VF was: spr╼⑆﻿— */(sprhcka);
      return sprhcka;
   }

      public static boolean spr_u2580__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprhcka arg0, com.spire.presentation.packages.sprhcka arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprhcka)(arg0)).equals((java.lang.Object)(arg1));
      return recoveredValue0;
   }


   private boolean spr_u222C__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprhcka arg0) {
      com.spire.presentation.packages.sprnfka recoveredValue0 = arg0.spr_u2026_;
      com.spire.presentation.packages.sprnfka recoveredValue1 = this.spr_u2026_;
      boolean recoveredValue2 = com.spire.presentation.packages.sprriia.spr_u2533__u2019_((java.lang.Object)(recoveredValue0), (java.lang.Object)(recoveredValue1));
      if ((recoveredValue2 ? 1 : 0) == 0) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue3 = arg0.spr_u201D_;
         int recoveredValue4 = this.spr_u201D_;
         if (recoveredValue3 != recoveredValue4) {
            return ((0 & 1) != 0);
         } else {
            int recoveredValue5 = arg0.spr_u203C_;
            int recoveredValue6 = this.spr_u203C_;
            if (recoveredValue5 != recoveredValue6) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         }
      }
   }

   public void spr_uFEFF__u2014__u252F_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprhcka recoveredValue0 = (com.spire.presentation.packages.sprhcka)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprhcka)(this)).spr_u257C__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprhcka)(recoveredValue0));
      return;
   }

}
