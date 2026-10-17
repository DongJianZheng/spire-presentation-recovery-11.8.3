package com.spire.presentation.packages;

import java.math.BigInteger;

public class spripb extends sprwtb {
   public static final int spr_u201C_ = 3;
   private sprfmb spr_u2018_;
   private int spr_u2020_;
   private int[] spr_u2026_;
   private int spr_u203C_;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 1;

   private spripb(int field, int[] values, sprfmb element) {
      this.spr_u203C_ = field;
      this.spr_u2020_ = values.length == 1 ? 2 : 3;
      this.spr_u2026_ = values;
      this.spr_u2018_ = element;
   }

   public int spr_uFE3B__u2031_/* $VF was: spr︻‱ */() {
      return this.spr_u2026_.length >= 2 ? this.spr_u2026_[1] : 0;
   }

   @Override
   public boolean spr_u224C_/* $VF was: spr≌ */() {
      return this.spr_u2018_.spr_u224C_/* $VF was: spr≌ */();
   }

   @Override
   public boolean spr_u21AE_/* $VF was: spr↮ */() {
      return this.spr_u2018_.spr_u21AE_/* $VF was: spr↮ */();
   }

      public com.spire.presentation.packages.sprwtb spr_u25A7__u203B_(com.spire.presentation.packages.sprwtb arg0, com.spire.presentation.packages.sprwtb arg1) {
      com.spire.presentation.packages.sprwtb recoveredValue0 = ((com.spire.presentation.packages.spripb)(this)).spr_u3020__u203C_((com.spire.presentation.packages.sprwtb)(arg0), (com.spire.presentation.packages.sprwtb)(arg1));
      return (com.spire.presentation.packages.sprwtb)(recoveredValue0);
   }


   /** @deprecated */
   public spripb(int i, int j, BigInteger biginteger) {
      this(i, j, 0, 0, biginteger);
   }

   public int spr_u2585__u2030_/* $VF was: spr▅‰ */() {
      return this.spr_u2026_.length >= 3 ? this.spr_u2026_[2] : 0;
   }

   @Override
   public int spr_u2588_/* $VF was: spr█ */() {
      return this.spr_u203C_;
   }

   @Override
   public sprwtb spr_u2587__u203B_/* $VF was: spr▇※ */(sprwtb sprwtb) {
      sprfmb sprfmb = (sprfmb)this.spr_u2018_.clone();
      spripb spripb = (spripb)sprwtb;
      sprfmb.spr_u2519__u203C_/* $VF was: spr┙‼ */(spripb.spr_u2018_, 0);
      return new spripb(this.spr_u203C_, this.spr_u2026_, sprfmb);
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof spripb)) {
         return false;
      }

      spripb spripb = (spripb)object;
      return this.spr_u203C_ == spripb.spr_u203C_ && this.spr_u2020_ == spripb.spr_u2020_ && sprzra.spr_u2447__u201D_/* $VF was: spr⑇” */(this.spr_u2026_, spripb.spr_u2026_) && this.spr_u2018_.equals(spripb.spr_u2018_);
   }

      public com.spire.presentation.packages.sprwtb spr_u3020__u203C_(com.spire.presentation.packages.sprwtb arg0, com.spire.presentation.packages.sprwtb arg1) {
      com.spire.presentation.packages.sprfmb recoveredValue0 = ((com.spire.presentation.packages.spripb)(this)).spr_u2018_;
      com.spire.presentation.packages.sprfmb recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.spripb recoveredValue2 = (com.spire.presentation.packages.spripb)((java.lang.Object)(arg0));
      com.spire.presentation.packages.sprfmb recoveredValue3 = ((com.spire.presentation.packages.spripb)(recoveredValue2)).spr_u2018_;
      com.spire.presentation.packages.sprfmb recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.spripb recoveredValue5 = (com.spire.presentation.packages.spripb)((java.lang.Object)(arg1));
      com.spire.presentation.packages.sprfmb recoveredValue6 = ((com.spire.presentation.packages.spripb)(recoveredValue5)).spr_u2018_;
      com.spire.presentation.packages.sprfmb recoveredValue7 = recoveredValue6;
      int recoveredValue8 = ((com.spire.presentation.packages.spripb)(this)).spr_u203C_;
      int[] recoveredValue9 = ((com.spire.presentation.packages.spripb)(this)).spr_u2026_;
      com.spire.presentation.packages.sprfmb recoveredValue10 = ((com.spire.presentation.packages.sprfmb)(recoveredValue1)).spr_u2154__u203B_((int)(recoveredValue8), (int[])(recoveredValue9));
      com.spire.presentation.packages.sprfmb recoveredValue11 = recoveredValue10;
      int recoveredValue12 = ((com.spire.presentation.packages.spripb)(this)).spr_u203C_;
      int[] recoveredValue13 = ((com.spire.presentation.packages.spripb)(this)).spr_u2026_;
      com.spire.presentation.packages.sprfmb recoveredValue14 = ((com.spire.presentation.packages.sprfmb)(recoveredValue4)).spr_u00A7__u2031_((com.spire.presentation.packages.sprfmb)(recoveredValue7), (int)(recoveredValue12), (int[])(recoveredValue13));
      com.spire.presentation.packages.sprfmb recoveredValue15 = recoveredValue14;
      if (((java.lang.Object)(recoveredValue11)) != ((java.lang.Object)(recoveredValue1))) {
         ((com.spire.presentation.packages.sprfmb)(recoveredValue11)).spr_u2519__u203C_((com.spire.presentation.packages.sprfmb)(recoveredValue15), (int)(0));
         int recoveredValue16 = ((com.spire.presentation.packages.spripb)(this)).spr_u203C_;
         int[] recoveredValue17 = ((com.spire.presentation.packages.spripb)(this)).spr_u2026_;
         ((com.spire.presentation.packages.sprfmb)(recoveredValue11)).spr_u2579__u203B_((int)(recoveredValue16), (int[])(recoveredValue17));
         com.spire.presentation.packages.spripb recoveredValue21 = new com.spire.presentation.packages.spripb((int)((((com.spire.presentation.packages.spripb)(this)).spr_u203C_)), (int[])((((com.spire.presentation.packages.spripb)(this)).spr_u2026_)), (com.spire.presentation.packages.sprfmb)(recoveredValue11));
         return (com.spire.presentation.packages.sprwtb)(recoveredValue21);
      } else {
         java.lang.Object recoveredValue22 = ((com.spire.presentation.packages.sprfmb)(recoveredValue11)).clone();
         com.spire.presentation.packages.sprfmb recoveredValue23 = (com.spire.presentation.packages.sprfmb)((java.lang.Object)(recoveredValue22));
         com.spire.presentation.packages.sprfmb recoveredValue24 = recoveredValue23;
         ((com.spire.presentation.packages.sprfmb)(recoveredValue24)).spr_u2519__u203C_((com.spire.presentation.packages.sprfmb)(recoveredValue15), (int)(0));
         int recoveredValue25 = ((com.spire.presentation.packages.spripb)(this)).spr_u203C_;
         int[] recoveredValue26 = ((com.spire.presentation.packages.spripb)(this)).spr_u2026_;
         ((com.spire.presentation.packages.sprfmb)(recoveredValue24)).spr_u2579__u203B_((int)(recoveredValue25), (int[])(recoveredValue26));
         com.spire.presentation.packages.spripb recoveredValue30 = new com.spire.presentation.packages.spripb((int)((((com.spire.presentation.packages.spripb)(this)).spr_u203C_)), (int[])((((com.spire.presentation.packages.spripb)(this)).spr_u2026_)), (com.spire.presentation.packages.sprfmb)(recoveredValue24));
         return (com.spire.presentation.packages.sprwtb)(recoveredValue30);
      }
   }


   @Override
   public sprwtb spr_u00AE__u2030_/* $VF was: spr®‰ */() {
      return this;
   }

   @Override
   public sprwtb spr_u2525__u203C_/* $VF was: spr┥‼ */(sprwtb sprwtb) {
      return this.spr_u2587__u203B_/* $VF was: spr▇※ */(sprwtb);
   }

   @Override
   public sprwtb spr_u2582__u203B_/* $VF was: spr▂※ */(sprwtb sprwtb) {
      sprwtb sprwtbx = sprwtb.spr_u233A_/* $VF was: spr⌺ */();
      return this.spr_u258D__u203B_/* $VF was: spr▍※ */(sprwtbx);
   }

   @Override
   public int hashCode() {
      return this.spr_u2018_.hashCode() ^ this.spr_u203C_ ^ sprzra.spr_u215E__u201D_/* $VF was: spr⅞” */(this.spr_u2026_);
   }

   @Override
   public sprwtb spr_u258D__u203B_/* $VF was: spr▍※ */(sprwtb sprwtb) {
      return new spripb(this.spr_u203C_, this.spr_u2026_, this.spr_u2018_.spr_u21A0__u203C_/* $VF was: spr↠‼ */(((spripb)sprwtb).spr_u2018_, this.spr_u203C_, this.spr_u2026_));
   }

      public com.spire.presentation.packages.sprwtb spr_u2504__u203C_(com.spire.presentation.packages.sprwtb arg0, com.spire.presentation.packages.sprwtb arg1, com.spire.presentation.packages.sprwtb arg2) {
      com.spire.presentation.packages.sprwtb recoveredValue0 = ((com.spire.presentation.packages.spripb)(this)).spr_u253E__u203C_((com.spire.presentation.packages.sprwtb)(arg0), (com.spire.presentation.packages.sprwtb)(arg1), (com.spire.presentation.packages.sprwtb)(arg2));
      return (com.spire.presentation.packages.sprwtb)(recoveredValue0);
   }


      public com.spire.presentation.packages.sprwtb spr_u253E__u203C_(com.spire.presentation.packages.sprwtb arg0, com.spire.presentation.packages.sprwtb arg1, com.spire.presentation.packages.sprwtb arg2) {
      com.spire.presentation.packages.sprfmb recoveredValue0 = ((com.spire.presentation.packages.spripb)(this)).spr_u2018_;
      com.spire.presentation.packages.sprfmb recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.spripb recoveredValue2 = (com.spire.presentation.packages.spripb)((java.lang.Object)(arg0));
      com.spire.presentation.packages.sprfmb recoveredValue3 = ((com.spire.presentation.packages.spripb)(recoveredValue2)).spr_u2018_;
      com.spire.presentation.packages.sprfmb recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.spripb recoveredValue5 = (com.spire.presentation.packages.spripb)((java.lang.Object)(arg1));
      com.spire.presentation.packages.sprfmb recoveredValue6 = ((com.spire.presentation.packages.spripb)(recoveredValue5)).spr_u2018_;
      com.spire.presentation.packages.sprfmb recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.spripb recoveredValue8 = (com.spire.presentation.packages.spripb)((java.lang.Object)(arg2));
      com.spire.presentation.packages.sprfmb recoveredValue9 = ((com.spire.presentation.packages.spripb)(recoveredValue8)).spr_u2018_;
      com.spire.presentation.packages.sprfmb recoveredValue10 = recoveredValue9;
      int recoveredValue11 = ((com.spire.presentation.packages.spripb)(this)).spr_u203C_;
      int[] recoveredValue12 = ((com.spire.presentation.packages.spripb)(this)).spr_u2026_;
      com.spire.presentation.packages.sprfmb recoveredValue13 = ((com.spire.presentation.packages.sprfmb)(recoveredValue1)).spr_u00A7__u2031_((com.spire.presentation.packages.sprfmb)(recoveredValue4), (int)(recoveredValue11), (int[])(recoveredValue12));
      com.spire.presentation.packages.sprfmb recoveredValue14 = recoveredValue13;
      int recoveredValue15 = ((com.spire.presentation.packages.spripb)(this)).spr_u203C_;
      int[] recoveredValue16 = ((com.spire.presentation.packages.spripb)(this)).spr_u2026_;
      com.spire.presentation.packages.sprfmb recoveredValue17 = ((com.spire.presentation.packages.sprfmb)(recoveredValue7)).spr_u00A7__u2031_((com.spire.presentation.packages.sprfmb)(recoveredValue10), (int)(recoveredValue15), (int[])(recoveredValue16));
      com.spire.presentation.packages.sprfmb recoveredValue18 = recoveredValue17;
      if (((java.lang.Object)(recoveredValue14)) == ((java.lang.Object)(recoveredValue1))) {
         java.lang.Object recoveredValue19 = ((com.spire.presentation.packages.sprfmb)(recoveredValue14)).clone();
         com.spire.presentation.packages.sprfmb recoveredValue20 = (com.spire.presentation.packages.sprfmb)((java.lang.Object)(recoveredValue19));
         com.spire.presentation.packages.sprfmb recoveredValue21 = recoveredValue20;
         ((com.spire.presentation.packages.sprfmb)(recoveredValue21)).spr_u2519__u203C_((com.spire.presentation.packages.sprfmb)(recoveredValue18), (int)(0));
         int recoveredValue22 = ((com.spire.presentation.packages.spripb)(this)).spr_u203C_;
         int[] recoveredValue23 = ((com.spire.presentation.packages.spripb)(this)).spr_u2026_;
         ((com.spire.presentation.packages.sprfmb)(recoveredValue21)).spr_u2579__u203B_((int)(recoveredValue22), (int[])(recoveredValue23));
         com.spire.presentation.packages.spripb recoveredValue27 = new com.spire.presentation.packages.spripb((int)((((com.spire.presentation.packages.spripb)(this)).spr_u203C_)), (int[])((((com.spire.presentation.packages.spripb)(this)).spr_u2026_)), (com.spire.presentation.packages.sprfmb)(recoveredValue21));
         return (com.spire.presentation.packages.sprwtb)(recoveredValue27);
      } else {
         if (((java.lang.Object)(recoveredValue14)) != ((java.lang.Object)(recoveredValue4))) {
            ((com.spire.presentation.packages.sprfmb)(recoveredValue14)).spr_u2519__u203C_((com.spire.presentation.packages.sprfmb)(recoveredValue18), (int)(0));
            int recoveredValue28 = ((com.spire.presentation.packages.spripb)(this)).spr_u203C_;
            int[] recoveredValue29 = ((com.spire.presentation.packages.spripb)(this)).spr_u2026_;
            ((com.spire.presentation.packages.sprfmb)(recoveredValue14)).spr_u2579__u203B_((int)(recoveredValue28), (int[])(recoveredValue29));
            com.spire.presentation.packages.spripb recoveredValue33 = new com.spire.presentation.packages.spripb((int)((((com.spire.presentation.packages.spripb)(this)).spr_u203C_)), (int[])((((com.spire.presentation.packages.spripb)(this)).spr_u2026_)), (com.spire.presentation.packages.sprfmb)(recoveredValue14));
            return (com.spire.presentation.packages.sprwtb)(recoveredValue33);
         } else {
            java.lang.Object recoveredValue34 = ((com.spire.presentation.packages.sprfmb)(recoveredValue14)).clone();
            com.spire.presentation.packages.sprfmb recoveredValue35 = (com.spire.presentation.packages.sprfmb)((java.lang.Object)(recoveredValue34));
            com.spire.presentation.packages.sprfmb recoveredValue36 = recoveredValue35;
            ((com.spire.presentation.packages.sprfmb)(recoveredValue36)).spr_u2519__u203C_((com.spire.presentation.packages.sprfmb)(recoveredValue18), (int)(0));
            int recoveredValue37 = ((com.spire.presentation.packages.spripb)(this)).spr_u203C_;
            int[] recoveredValue38 = ((com.spire.presentation.packages.spripb)(this)).spr_u2026_;
            ((com.spire.presentation.packages.sprfmb)(recoveredValue36)).spr_u2579__u203B_((int)(recoveredValue37), (int[])(recoveredValue38));
            com.spire.presentation.packages.spripb recoveredValue42 = new com.spire.presentation.packages.spripb((int)((((com.spire.presentation.packages.spripb)(this)).spr_u203C_)), (int[])((((com.spire.presentation.packages.spripb)(this)).spr_u2026_)), (com.spire.presentation.packages.sprfmb)(recoveredValue36));
            return (com.spire.presentation.packages.sprwtb)(recoveredValue42);
         }
      }
   }


   @Override
   public sprwtb spr_u2584__u2021_/* $VF was: spr▄‡ */() {
      return new spripb(this.spr_u203C_, this.spr_u2026_, this.spr_u2018_.spr_u25A0__u203C_/* $VF was: spr■‼ */(this.spr_u203C_, this.spr_u2026_));
   }

   @Override
   public BigInteger spr_u2158__u203C_/* $VF was: spr⅘‼ */() {
      return this.spr_u2018_.spr_u2158__u203C_/* $VF was: spr⅘‼ */();
   }

      public static void spr_u2509__u2031_(com.spire.presentation.packages.sprwtb arg0, com.spire.presentation.packages.sprwtb arg1) {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.spripb);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprbgaa.spr_u2156__u201C_((java.lang.String)(("\u001f}<x=4<x<y<z-gyu+qyz6`yv6`140z*`8z:q*46ryQ\u001aR0q5p\u001cx<y<z-:\u001f&4"))))));
         throw recoveredValue4;
      } else {
         boolean recoveredValue5 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.spripb);
         if (!((recoveredValue5 ? 1 : 0) != 0)) {
            java.lang.IllegalArgumentException recoveredValue9 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprbgaa.spr_u2156__u201C_((java.lang.String)(("\u001f}<x=4<x<y<z-gyu+qyz6`yv6`140z*`8z:q*46ryQ\u001aR0q5p\u001cx<y<z-:\u001f&4"))))));
            throw recoveredValue9;
         }
         com.spire.presentation.packages.spripb recoveredValue10 = (com.spire.presentation.packages.spripb)((java.lang.Object)(arg0));
         com.spire.presentation.packages.spripb recoveredValue11 = recoveredValue10;
         com.spire.presentation.packages.spripb recoveredValue12 = (com.spire.presentation.packages.spripb)((java.lang.Object)(arg1));
         com.spire.presentation.packages.spripb recoveredValue13 = recoveredValue12;
         int recoveredValue14 = ((com.spire.presentation.packages.spripb)(recoveredValue11)).spr_u2020_;
         int recoveredValue15 = ((com.spire.presentation.packages.spripb)(recoveredValue13)).spr_u2020_;
         if (!(recoveredValue14 == recoveredValue15)) {
            java.lang.IllegalArgumentException recoveredValue19 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdlg.spr_u2156__u201C_((java.lang.String)(("]hw&}`2rzc2@ k2`{c~b2c~c\u007fc|ra&zga&{hqi`twef&`cbtwuwhfgfo}h"))))));
            throw recoveredValue19;
         }
         int recoveredValue20 = ((com.spire.presentation.packages.spripb)(recoveredValue11)).spr_u203C_;
         int recoveredValue21 = ((com.spire.presentation.packages.spripb)(recoveredValue13)).spr_u203C_;
         if (recoveredValue20 != recoveredValue21) {
            java.lang.IllegalArgumentException recoveredValue25 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprbgaa.spr_u2156__u201C_((java.lang.String)(("\u001f}<x=4<x<y<z-gyu+qyz6`yq5q4q7`*46ry`1qyg8y<4?}<x=4\u001f&4"))))));
            throw recoveredValue25;
         } else {
            int[] recoveredValue26 = ((com.spire.presentation.packages.spripb)(recoveredValue11)).spr_u2026_;
            int[] recoveredValue27 = ((com.spire.presentation.packages.spripb)(recoveredValue13)).spr_u2026_;
            boolean recoveredValue28 = com.spire.presentation.packages.sprzra.spr_u2447__u201D_((int[])(recoveredValue26), (int[])(recoveredValue27));
            if (!((recoveredValue28 ? 1 : 0) != 0)) {
               java.lang.IllegalArgumentException recoveredValue32 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprbgaa.spr_u2156__u201C_((java.lang.String)(("\u001f}<x=4<x<y<z-gyu+qyz6`yq5q4q7`*46ry`1qyg8y<4?}<x=4\u001f&4"))))));
               throw recoveredValue32;
            }
            return;
         }
      }
   }


   @Override
   public int spr_u251A__u203C_/* $VF was: spr┚‼ */() {
      return this.spr_u2018_.spr_u25A5__u2020_/* $VF was: spr▥† */();
   }

   @Override
   public sprwtb spr_u2505__u203C_/* $VF was: spr┅‼ */() {
      sprfmb sprfmbx = this.spr_u2018_;
      if (!this.spr_u2018_.spr_u224C_/* $VF was: spr≌ */() && !sprfmbx.spr_u21AE_/* $VF was: spr↮ */()) {
         sprfmb sprfmbx__local168_17 = sprfmbx.spr_u201D__u203C_/* $VF was: spr”‼ */(this.spr_u203C_ - 1, this.spr_u203C_, this.spr_u2026_);
         return new spripb(this.spr_u203C_, this.spr_u2026_, sprfmbx__local168_17);
      } else {
         return this;
      }
   }

   public int spr_u2046__u203B_/* $VF was: spr⁆※ */() {
      return this.spr_u2020_;
   }

   @Override
   public String spr_u2155__u203B_/* $VF was: spr⅕※ */() {
      return sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("@ k");
   }

   /** @deprecated */
   public spripb(int i, int j, int k, int l, BigInteger biginteger) {
      spripb spripb;
      if (k == 0 && l == 0) {
         spripb = this;
         this.spr_u2020_ = 2;
         int[] aint = new int[1];
         boolean flag = true;
         aint[0] = j;
         this.spr_u2026_ = aint;
      } else {
         if (k >= l) {
            throw new IllegalArgumentException(sprbgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fk44a*`yv<4*y8x5q+4-|8zy\u007fj"));
         }

         if (k <= 0) {
            throw new IllegalArgumentException(sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("y42kguf&pc2jstuc`&fnsh26"));
         }

         spripb = this;
         this.spr_u2020_ = 3;
         int[] aint1 = new int[3];
         boolean flag1 = true;
         aint1[0] = j;
         aint1[1] = k;
         aint1[2] = l;
         this.spr_u2026_ = aint1;
      }

      spripb.spr_u203C_ = i;
      this.spr_u2018_ = new sprfmb(biginteger);
   }

   @Override
   public sprwtb spr_u233A_/* $VF was: spr⌺ */() {
      return new spripb(this.spr_u203C_, this.spr_u2026_, this.spr_u2018_.spr_u2518__u203C_/* $VF was: spr┘‼ */(this.spr_u203C_, this.spr_u2026_));
   }

   @Override
   public boolean spr_u251C__u203C_/* $VF was: spr├‼ */() {
      return this.spr_u2018_.spr_u251C__u203C_/* $VF was: spr├‼ */();
   }

   public int spr_u244A__u2030_/* $VF was: spr⑊‰ */() {
      return this.spr_u2026_[0];
   }

   @Override
   public sprwtb spr_u2592__u203C_/* $VF was: spr▒‼ */() {
      return new spripb(this.spr_u203C_, this.spr_u2026_, this.spr_u2018_.spr_u2592__u203C_/* $VF was: spr▒‼ */());
   }

   public int spr_u21AE__u2042_/* $VF was: spr↮⁂ */() {
      return this.spr_u203C_;
   }
}
