package com.spire.presentation.packages;

@sprrsa
public class sprfwja<TKey, TValue> extends spryhea implements sprmba<TKey>, sprxt {
   public static final boolean spr_u203C_ = !sprefka.class.desiredAssertionStatus();

   private int spr_u2018_;
   private static final int spr_u2020_ = -2;
   private int spr_u2026_;
   private sprefka<TKey, TValue> spr_u201D_;
   private static final int spr_u2031_ = -1;

   @Override
   public TKey next() {
      if (this.spr_u2018_ < 0) {
         throw new spreica();
      } else {
         return this.spr_u201D_.spr_u25A0__u2446__uFEFF__u2014_/* $VF was: spr■⑆﻿— */(this.spr_u201D_.size() - 1 - this.spr_u2018_);
      }
   }

   @Override
   public int hashCode() {
      int i = this.spr_u201D_ != null ? this.spr_u201D_.hashCode() : 0;
      i = 31 * i + this.spr_u2018_;
      return 31 * i + this.spr_u2026_;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      if (this.spr_u2026_ != sprefka.spr_u2157__u2446__uFEFF__u2014_/* $VF was: spr⅗⑆﻿— */(this.spr_u201D_)) {
         throw new spreica(
            sprtwg.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "%\u000f\n\f\u0003\u0003\u0012\t\t\u000eF\u0017\u0007\u0013F\r\t\u0004\u000f\u0006\u000f\u0005\u0002@\u0007\u0006\u0012\u0005\u0014@\u0012\b\u0003@\u0003\u000e\u0013\r\u0003\u0012\u0007\u0014\t\u0012F\u0017\u0007\u0013F\t\b\u0013\u0012\u0001\b\u0014\u000f\u0001\u0012\u0005\u0002N"
            )
         );
      }

      this.spr_u2018_ = -2;
   }

   @Override
   public boolean equals(Object object) {
      if (!spr_u203C_ && object == null) {
         throw new AssertionError();
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(null, object)) {
         return false;
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, object)) {
         return true;
      } else {
         return !(object instanceof sprfwja) ? false : this.spr_u25A0__u2447__uFEFF__u2014_/* $VF was: spr■⑇﻿— */((sprfwja)object);
      }
   }

   @Override
   public void remove() {
      throw new sprmmia();
   }

   @Override
   public Object clone() {
      return this.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   public sprfwja() {
   }

   public sprfwja spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprfwja sprfwja = new sprfwja();
      this.spr_u2526__u2447__uFEFF__u2014_/* $VF was: spr┦⑇﻿— */(sprfwja);
      return sprfwja;
   }

   @Override
   public void dispose() {
      this.spr_u2018_ = -2;
   }

   public void spr_u2526__u2447__uFEFF__u2014_/* $VF was: spr┦⑇﻿— */(sprfwja sprfwja) {
      sprfwja.spr_u201D_ = this.spr_u201D_;
      sprfwja.spr_u2018_ = this.spr_u2018_;
      sprfwja.spr_u2026_ = this.spr_u2026_;
   }

      public static boolean spr_u258C__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprfwja arg0, com.spire.presentation.packages.sprfwja arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprfwja)(arg0)).equals((java.lang.Object)(arg1));
      return recoveredValue0;
   }


   public sprfwja(sprefka<TKey, TValue> sprefka) {
      this.spr_u201D_ = sprefka;
      this.spr_u2018_ = -2;
      this.spr_u2026_ = sprefka.spr_u2157__u2446__uFEFF__u2014_/* $VF was: spr⅗⑆﻿— */(sprefka);
   }

   @Override
   public boolean hasNext() {
      if (this.spr_u2026_ != sprefka.spr_u2157__u2446__uFEFF__u2014_/* $VF was: spr⅗⑆﻿— */(this.spr_u201D_)) {
         throw new spreica(sprlob.spr_u2156__u201C_/* $VF was: spr⅖“ */("|dSgZhKbPe\u001f|^x\u001ffPoVmVn[+^mKnM+KcZ+ZeJfZy^\u007fPy\u001f|^x\u001fbQxKjQ\u007fVjKn[%"));
      }

      if (this.spr_u2018_ == -2) {
         this.spr_u2018_ = this.spr_u201D_.size();
      }

      return this.spr_u2018_ != -1 && --this.spr_u2018_ != -1;
   }

   private boolean spr_u25A0__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprfwja arg0) {
      com.spire.presentation.packages.sprefka recoveredValue0 = arg0.spr_u201D_;
      com.spire.presentation.packages.sprefka recoveredValue1 = this.spr_u201D_;
      boolean recoveredValue2 = com.spire.presentation.packages.sprriia.spr_u2533__u2019_((java.lang.Object)(recoveredValue0), (java.lang.Object)(recoveredValue1));
      if ((recoveredValue2 ? 1 : 0) == 0) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue3 = arg0.spr_u2018_;
         int recoveredValue4 = this.spr_u2018_;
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
      com.spire.presentation.packages.sprfwja recoveredValue0 = (com.spire.presentation.packages.sprfwja)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprfwja)(this)).spr_u2526__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprfwja)(recoveredValue0));
      return;
   }

}
