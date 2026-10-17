package com.spire.presentation.packages;

@sprrsa
public class sprugka<T> extends spryhea implements sprmba<T>, sprxt {
   public static final boolean spr_u203C_ = !sprabka.class.desiredAssertionStatus();

   private int spr_u2018_;
   private static final int spr_u2020_ = -2;
   private int spr_u2026_;
   private static final int spr_u201D_ = -1;
   private sprabka<T> spr_u2031_;

   @sprtea
   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      if (this.spr_u2018_ != sprabka.spr_u2022__u2447__uFEFF__u2014_/* $VF was: spr•⑇﻿— */(this.spr_u2031_)) {
         throw new spreica();
      }

      this.spr_u2026_ = -2;
   }

   @Override
   public Object clone() {
      return this.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   @Override
   public void dispose() {
      this.spr_u2026_ = -2;
   }

   public sprugka spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprugka sprugka = new sprugka();
      this.spr_u322D__u20DF__u2446__uFEFF__u2014_/* $VF was: spr㈭⃟⑆﻿— */(sprugka);
      return sprugka;
   }

   @Override
   public boolean hasNext() {
      if (this.spr_u2018_ != sprabka.spr_u2022__u2447__uFEFF__u2014_/* $VF was: spr•⑇﻿— */(this.spr_u2031_)) {
         throw new spreica();
      }

      if (this.spr_u2026_ == -2) {
         this.spr_u2026_ = sprabka.spr_u2326__u2447__uFEFF__u2014_/* $VF was: spr⌦⑇﻿— */(this.spr_u2031_);
      }

      return this.spr_u2026_ != -1 && --this.spr_u2026_ != -1;
   }

   @Override
   public T next() {
      if (this.spr_u2026_ < 0) {
         throw new spreica();
      } else {
         return (T)sprabka.spr_u06E9__u2447__uFEFF__u2014_/* $VF was: spr۩⑇﻿— */(this.spr_u2031_)[(
               sprabka.spr_u2326__u2447__uFEFF__u2014_/* $VF was: spr⌦⑇﻿— */(this.spr_u2031_) - 1 - this.spr_u2026_ + sprabka.spr_u2155__u2447__uFEFF__u2014_/* $VF was: spr⅕⑇﻿— */(this.spr_u2031_)
            )
            % sprabka.spr_u06E9__u2447__uFEFF__u2014_/* $VF was: spr۩⑇﻿— */(this.spr_u2031_).length];
      }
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
         return !(object instanceof sprugka) ? false : this.spr_u2553__u2447__uFEFF__u2014_/* $VF was: spr╓⑇﻿— */((sprugka)object);
      }
   }

      public static boolean spr_u3180__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprugka arg0, com.spire.presentation.packages.sprugka arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprugka)(arg0)).equals((java.lang.Object)(arg1));
      return recoveredValue0;
   }


   public sprugka() {
   }

   @Override
   public void remove() {
      throw new sprmmia();
   }

   @Override
   public int hashCode() {
      int i = this.spr_u2031_ != null ? this.spr_u2031_.hashCode() : 0;
      i = 31 * i + this.spr_u2026_;
      return 31 * i + this.spr_u2018_;
   }

   public void spr_u322D__u20DF__u2446__uFEFF__u2014_/* $VF was: spr㈭⃟⑆﻿— */(sprugka sprugka) {
      sprugka.spr_u2031_ = this.spr_u2031_;
      sprugka.spr_u2026_ = this.spr_u2026_;
      sprugka.spr_u2018_ = this.spr_u2018_;
   }

   public sprugka(sprabka<T> sprabka) {
      this.spr_u2031_ = sprabka;
      this.spr_u2026_ = -2;
      this.spr_u2018_ = sprabka.spr_u2022__u2447__uFEFF__u2014_/* $VF was: spr•⑇﻿— */(sprabka);
   }

   private boolean spr_u2553__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprugka arg0) {
      com.spire.presentation.packages.sprabka recoveredValue0 = arg0.spr_u2031_;
      com.spire.presentation.packages.sprabka recoveredValue1 = this.spr_u2031_;
      boolean recoveredValue2 = com.spire.presentation.packages.sprriia.spr_u2533__u2019_((java.lang.Object)(recoveredValue0), (java.lang.Object)(recoveredValue1));
      if ((recoveredValue2 ? 1 : 0) == 0) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue3 = arg0.spr_u2026_;
         int recoveredValue4 = this.spr_u2026_;
         if (recoveredValue3 != recoveredValue4) {
            return ((0 & 1) != 0);
         } else {
            int recoveredValue5 = arg0.spr_u2018_;
            int recoveredValue6 = this.spr_u2018_;
            if (recoveredValue5 != recoveredValue6) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         }
      }
   }

   public void spr_uFEFF__u2014__u252F_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprugka recoveredValue0 = (com.spire.presentation.packages.sprugka)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprugka)(this)).spr_u322D__u20DF__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprugka)(recoveredValue0));
      return;
   }

}
