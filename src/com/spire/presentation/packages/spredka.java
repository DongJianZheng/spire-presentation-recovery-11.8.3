package com.spire.presentation.packages;

@sprrsa
public class spredka<TKey, TValue> extends spryhea implements sprmba<TValue>, sprxt {
   public static final boolean spr_u2020_ = !sprefka.class.desiredAssertionStatus();

   private sprefka<TKey, TValue> spr_u2018_;
   private int spr_u2026_;
   private static final int spr_u203C_ = -2;
   private static final int spr_u201D_ = -1;
   private int spr_u2031_;

   public void spr_uFE3C__u2447__uFEFF__u2014_/* $VF was: spr︼⑇﻿— */(spredka spredka) {
      spredka.spr_u2018_ = this.spr_u2018_;
      spredka.spr_u2031_ = this.spr_u2031_;
      spredka.spr_u2026_ = this.spr_u2026_;
   }

   @Override
   public void dispose() {
      this.spr_u2031_ = -2;
   }

   public spredka(sprefka<TKey, TValue> sprefka) {
      this.spr_u2018_ = sprefka;
      this.spr_u2031_ = -2;
      this.spr_u2026_ = sprefka.spr_u2157__u2446__uFEFF__u2014_/* $VF was: spr⅗⑆﻿— */(sprefka);
   }

   @Override
   public boolean equals(Object object) {
      if (!spr_u2020_ && object == null) {
         throw new AssertionError();
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(null, object)) {
         return false;
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, object)) {
         return true;
      } else {
         return !(object instanceof spredka) ? false : this.spr_u2581__u2447__uFEFF__u2014_/* $VF was: spr▁⑇﻿— */((spredka)object);
      }
   }

   public spredka spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      spredka spredka = new spredka();
      this.spr_uFE3C__u2447__uFEFF__u2014_/* $VF was: spr︼⑇﻿— */(spredka);
      return spredka;
   }

   public spredka() {
   }

   @Override
   public void remove() {
      throw new sprmmia();
   }

   @Override
   public int hashCode() {
      int i = this.spr_u2018_ != null ? this.spr_u2018_.hashCode() : 0;
      i = 31 * i + this.spr_u2031_;
      return 31 * i + this.spr_u2026_;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      if (this.spr_u2026_ != sprefka.spr_u2157__u2446__uFEFF__u2014_/* $VF was: spr⅗⑆﻿— */(this.spr_u2018_)) {
         throw new spreica(sprixl.spr_u2156__u201C_/* $VF was: spr⅖“ */("x W#^,O&T!\u001b8Z<\u001b\"T+R)R*_oZ)O*IoO'^o^!N\"^=Z;T=\u001b8Z<\u001b&U<O.U;R.O*_a"));
      }

      this.spr_u2031_ = -2;
   }

   @Override
   public boolean hasNext() {
      if (this.spr_u2026_ != sprefka.spr_u2157__u2446__uFEFF__u2014_/* $VF was: spr⅗⑆﻿— */(this.spr_u2018_)) {
         throw new spreica(
            sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "8\u0007\u0017\u0004\u001e\u000b\u000f\u0001\u0014\u0006[\u001f\u001a\u001b[\u0005\u0014\f\u0012\u000e\u0012\r\u001fH\u001a\u000e\u000f\r\tH\u000f\u0000\u001eH\u001e\u0006\u000e\u0005\u001e\u001a\u001a\u001c\u0014\u001a[\u001f\u001a\u001b[\u0001\u0015\u001b\u000f\t\u0015\u001c\u0012\t\u000f\r\u001fF"
            )
         );
      }

      if (this.spr_u2031_ == -2) {
         this.spr_u2031_ = this.spr_u2018_.size();
      }

      return this.spr_u2031_ != -1 && --this.spr_u2031_ != -1;
   }

      public static boolean spr_u2541__u2446__uFEFF__u2014_(com.spire.presentation.packages.spredka arg0, com.spire.presentation.packages.spredka arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.spredka)(arg0)).equals((java.lang.Object)(arg1));
      return recoveredValue0;
   }


   @Override
   public TValue next() {
      if (this.spr_u2031_ < 0) {
         throw new spreica();
      } else {
         return this.spr_u2018_.spr_u244A__u2447__uFEFF__u2014_/* $VF was: spr⑊⑇﻿— */(this.spr_u2018_.size() - 1 - this.spr_u2031_);
      }
   }

   @Override
   public Object clone() {
      return this.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   private boolean spr_u2581__u2447__uFEFF__u2014_(com.spire.presentation.packages.spredka arg0) {
      com.spire.presentation.packages.sprefka recoveredValue0 = arg0.spr_u2018_;
      com.spire.presentation.packages.sprefka recoveredValue1 = this.spr_u2018_;
      boolean recoveredValue2 = com.spire.presentation.packages.sprriia.spr_u2533__u2019_((java.lang.Object)(recoveredValue0), (java.lang.Object)(recoveredValue1));
      if ((recoveredValue2 ? 1 : 0) == 0) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue3 = arg0.spr_u2031_;
         int recoveredValue4 = this.spr_u2031_;
         if (recoveredValue3 != recoveredValue4) {
            return ((0 & 1) != 0);
         } else {
            int recoveredValue5 = arg0.spr_u2026_;
            int recoveredValue6 = this.spr_u2026_;
            if (recoveredValue5 != recoveredValue6) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         }
      }
   }

   public void spr_uFEFF__u2014__u252F_(java.lang.Object arg0) {
      com.spire.presentation.packages.spredka recoveredValue0 = (com.spire.presentation.packages.spredka)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.spredka)(this)).spr_uFE3C__u2447__uFEFF__u2014_((com.spire.presentation.packages.spredka)(recoveredValue0));
      return;
   }

}
