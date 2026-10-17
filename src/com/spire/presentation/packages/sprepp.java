package com.spire.presentation.packages;


import com.spire.presentation.packages.spretz;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprgvja;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprogf;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprtea;
@sprtea
public class sprepp {
   private static final int spr_u2020_ = 4;
   private sprgvja[] spr_u2026_;
   private static sprgvja[] spr_u203C_;
   private int spr_u201D_;
   private static sprgvja spr_u2031_;

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u201D_--;
      if (i < this.spr_u201D_) {
         System.arraycopy(this.spr_u2026_, i + 1, this.spr_u2026_, i, this.spr_u201D_ - i);
      }

      this.spr_u2026_[this.spr_u201D_] = spr_u2031_;
   }

   public int spr_u2030__u2529_/* $VF was: spr‰┩ */(sprgvja sprgvja) {
      return this.spr_u21C7__u2529_/* $VF was: spr⇇┩ */(sprgvja, this.spr_u201D_ - 1);
   }
   private void spr_u2031__u2510_(int minimumCapacity) {
      if (this.spr_u2026_.length >= minimumCapacity) {
         return;
      }
      int newCapacity = this.spr_u2026_.length == 0 ? 4 : this.spr_u2026_.length * 2;
      if (newCapacity < minimumCapacity) {
         newCapacity = minimumCapacity;
      }
      this.spr_u233E__u2507_(newCapacity);
   }


   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      if (i != this.spr_u2026_.length) {
         sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, "value");
         if (i < this.spr_u201D_) {
            throw new IllegalArgumentException(
               sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("J+{cm3{ w%w&zc}\"n\"}*j:>*mcr&m0>7v\"pcj+{c}6l1{-jcm*d&0N\u0014\u0013\u007f1\u007f.{7{1>-\u007f.{y>5\u007f/k&")
            );
         }

         if (i > 0) {
            sprgvja[] asprgvja1 = new sprgvja[i];
            boolean flag = true;
            sprgvja[] asprgvja = asprgvja1;
            if (this.spr_u201D_ > 0) {
               System.arraycopy(this.spr_u2026_, 0, asprgvja, 0, this.spr_u201D_);
            }

            this.spr_u2026_ = asprgvja;
         } else {
            this.spr_u2026_ = spr_u203C_;
         }
      }
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2026_.length;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_;
   }

   public int spr_u2527__u2521_/* $VF was: spr┧┡ */(sprgvja sprgvja, int i, int j) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(this.spr_u201D_ - 1 - i, j);
      return sprjgga.spr_u2030__u2042__uFEFF__u2014_/* $VF was: spr‰⁂﻿— */(this.spr_u2026_, sprgvja, i, j);
   }

   public int spr_u21C7__u2529_/* $VF was: spr⇇┩ */(sprgvja sprgvja, int i) {
      return this.spr_u2527__u2521_/* $VF was: spr┧┡ */(sprgvja, i, i + 1);
   }

   public void spr_u2523__u2510_/* $VF was: spr┣┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      if (j != 0) {
         this.spr_u201D_ -= j;
         if (i < this.spr_u201D_) {
            System.arraycopy(this.spr_u2026_, i + j, this.spr_u2026_, i, this.spr_u201D_ - i);
         }

         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u2026_, this.spr_u201D_, j);
      }
   }

   public void spr_u222C__u2529_/* $VF was: spr∬┩ */(sprgvja[] asprgvja) {
      this.spr_u2581__u2521_/* $VF was: spr▁┡ */(asprgvja, 0);
   }

   public sprgvja[] spr_u2584__u222B_/* $VF was: spr▄∫ */() {
      sprgvja[] asprgvja1 = new sprgvja[this.spr_u201D_];
      boolean flag = true;
      sprgvja[] asprgvja = asprgvja1;
      System.arraycopy(this.spr_u2026_, 0, asprgvja, 0, this.spr_u201D_);
      return asprgvja;
   }

   public void spr_u250B__u2529_/* $VF was: spr┋┩ */(int i, sprgvja[] asprgvja) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(asprgvja, "array");
      this.spr_u258C__u2521_/* $VF was: spr▌┡ */(i, asprgvja, asprgvja.length);
   }

   public void spr_u246B__u2529_/* $VF was: spr⑫┩ */(sprgvja[] asprgvja) {
      this.spr_u250B__u2529_/* $VF was: spr┋┩ */(this.spr_u201D_, asprgvja);
   }

   public int spr_u2022__u2529_/* $VF was: spr•┩ */(sprgvja sprgvja, int i) {
      return this.spr_u251E__u2529_/* $VF was: spr┞┩ */(sprgvja, i, this.spr_u201D_ - i);
   }

   public sprepp spr_u2327__u2510_/* $VF was: spr⌧┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprepp sprepp = new sprepp(j);
      System.arraycopy(this.spr_u2026_, i, sprepp.spr_u2026_, 0, j);
      sprepp.spr_u201D_ = j;
      return sprepp;
   }

   public sprepp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\"n\"}*j:"));
      sprgvja[] asprgvja = new sprgvja[i];
      boolean flag = true;
      this.spr_u2026_ = asprgvja;
   }

   public sprepp() {
      this.spr_u2026_ = spr_u203C_;
   }

   public void spr_u2510__u2521_/* $VF was: spr┐┡ */() {
      int i = (int)(this.spr_u2026_.length * 0.9);
      if (this.spr_u201D_ < i) {
         this.spr_u233E__u2507_/* $VF was: spr⌾┇ */(this.spr_u201D_);
      }
   }

   public int spr_uFE3C__u2521_/* $VF was: spr︼┡ */(sprgvja sprgvja) {
      return this.spr_u2022__u2529_/* $VF was: spr•┩ */(sprgvja, 0);
   }

   public void spr_u2528__u2521_/* $VF was: spr┨┡ */(int i, sprgvja sprgvja) {
      this.spr_u25A0__u2521_/* $VF was: spr■┡ */(i);
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u201D_ + 1);
      if (i < this.spr_u201D_) {
         System.arraycopy(this.spr_u2026_, i, this.spr_u2026_, i + 1, this.spr_u201D_ - i);
      }

      this.spr_u2026_[i] = sprgvja;
      this.spr_u201D_++;
   }

   public boolean spr_u233A__u2529_/* $VF was: spr⌺┩ */(sprgvja sprgvja) {
      return this.spr_u201D_ == 0 ? false : this.spr_uFE3C__u2521_/* $VF was: spr︼┡ */(sprgvja) >= 0;
   }

   public void spr_u25A4__u2444_/* $VF was: spr▤⑄ */() {
      this.spr_u258D__u2510_/* $VF was: spr▍┐ */(0, this.spr_u201D_);
   }

   public void spr_u2503__u2521_/* $VF was: spr┃┡ */(int i, sprepp sprepp) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprepp, "list");
      this.spr_u258C__u2521_/* $VF was: spr▌┡ */(i, sprepp.spr_u2026_, sprepp.spr_u201D_);
   }

   public void spr_u253A__u2521_/* $VF was: spr┺┡ */(sprepp sprepp) {
      this.spr_u2503__u2521_/* $VF was: spr┃┡ */(this.spr_u201D_, sprepp);
   }

   public sprepp(sprepp sprepp) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprepp, "list");
      this.spr_u2026_ = sprepp.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      this.spr_u201D_ = sprepp.spr_u201D_;
   }

   public static sprepp spr_u2022__u2521_/* $VF was: spr•┡ */() {
      return new sprepp(16);
   }

   public sprepp(sprgvja[] asprgvja) {
      this(asprgvja, true);
   }

   public boolean spr_u21A1__u2521_/* $VF was: spr↡┡ */(sprgvja sprgvja) {
      int i;
      if ((i = this.spr_uFE3C__u2521_/* $VF was: spr︼┡ */(sprgvja)) >= 0) {
         this.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public String toString() {
      StringBuilder stringbuilder = new StringBuilder();

      int i;
      for (int j = i = 0; j < this.spr_u201D_; j = i) {
         if (i != 0) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, " ");
         }

         sprghha.spr_u201C__u21C6__uFEFF__u2014_/* $VF was: spr“⇆﻿— */(stringbuilder, this.spr_u2026_[i++]);
      }

      return stringbuilder.toString();
   }

   public void spr_u2242__u2529_/* $VF was: spr≂┩ */(int i, sprgvja sprgvja) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2026_[i] = sprgvja;
   }

   public void spr_u258D__u2510_/* $VF was: spr▍┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprjgga.spr_u222F__u203B__uFEFF__u2014_/* $VF was: spr∯※﻿— */(this.spr_u2026_, i, j);
   }

   public void spr_u254B__u2521_/* $VF was: spr╋┡ */(sprgvja sprgvja) {
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u201D_ + 1);
      this.spr_u2026_[this.spr_u201D_++] = sprgvja;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u2026_, 0, this.spr_u201D_);
      this.spr_u201D_ = 0;
   }

   static {
      sprgvja[] asprgvja = new sprgvja[0];
      boolean flag = true;
      spr_u203C_ = asprgvja;
   }

   public void spr_u2581__u2521_/* $VF was: spr▁┡ */(sprgvja[] asprgvja, int i) {
      System.arraycopy(this.spr_u2026_, 0, asprgvja, i, this.spr_u201D_);
   }

   public int spr_u251E__u2529_/* $VF was: spr┞┩ */(sprgvja sprgvja, int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      return sprjgga.spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(this.spr_u2026_, sprgvja, i, j);
   }

   public sprepp(sprgvja[] asprgvja, boolean i) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(asprgvja, "array");
      this.spr_u201D_ = asprgvja.length;
      if (i) {
         sprgvja[] asprgvja1 = new sprgvja[this.spr_u201D_];
         boolean flag = true;
         this.spr_u2026_ = asprgvja1;
         System.arraycopy(asprgvja, 0, this.spr_u2026_, 0, asprgvja.length);
      } else {
         this.spr_u2026_ = asprgvja;
      }
   }

   public void spr_u224B__u2529_/* $VF was: spr≋┩ */(int i, sprgvja[] asprgvja, int j, int k) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, k);
      System.arraycopy(this.spr_u2026_, i, asprgvja, j, k);
   }

   public sprgvja spr_u2534_/* $VF was: spr┴ */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      return this.spr_u2026_[i];
   }

   
       private /* synthetic */ void spr_u00B6__u2529_(int arg0, int arg1) {
           sprpop.spr_u25A9__u2523_((int)arg0, (String)"index");
           sprpop.spr_u25A9__u2523_((int)arg1, (String)"count");
           if (arg0 + arg1 > this.spr_u201D_) {
               throw new IllegalArgumentException(spretz.spr_u2156__u201C_((String)"\u001aF+\u000e)G8K \u000e'@*K6\u000e!\\aO JnM![ Zn]>K-G(WnO \u000e'@8O\"G*\u000e!H(]+ZnB+@)Z&\u0000"));
           }
       }
   private void spr_u2515__u2521_(int index) { sprpop.spr_u232B__u252B_(index, 0, this.spr_u201D_ - 1, "index"); }



   private /* synthetic */ void spr_u25A0__u2521_(int arg0) {
           sprpop.spr_u232B__u252B_((int)arg0, (int)0, (int)this.spr_u201D_, (String)"index");
       }

   private void spr_u258C__u2521_(int arg0, com.spire.presentation.packages.sprgvja[] arg1, int arg2) {
      this.spr_u25A0__u2521_((int)(arg0));
      if (arg2 != 0) {
         int recoveredValue0 = this.spr_u201D_;
         int recoveredValue1 = (recoveredValue0 + arg2);
         this.spr_u2031__u2510_((int)(recoveredValue1));
         int recoveredValue2 = this.spr_u201D_;
         if (arg0 >= recoveredValue2) {
            com.spire.presentation.packages.sprgvja[] recoveredValue3 = this.spr_u2026_;
            if (((java.lang.Object)(recoveredValue3)) != ((java.lang.Object)(arg1))) {
               com.spire.presentation.packages.sprgvja[] recoveredValue4 = this.spr_u2026_;
               java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue4), (int)(arg0), (int)(arg2));
               int recoveredValue5 = this.spr_u201D_;
               int recoveredValue6 = (recoveredValue5 + arg2);
               this.spr_u201D_ = recoveredValue6;
               return;
            } else {
               com.spire.presentation.packages.sprgvja[] recoveredValue7 = this.spr_u2026_;
               com.spire.presentation.packages.sprgvja[] recoveredValue8 = this.spr_u2026_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue7), (int)(0), (java.lang.Object)(recoveredValue8), (int)(arg0), (int)(arg0));
               com.spire.presentation.packages.sprgvja[] recoveredValue9 = this.spr_u2026_;
               int recoveredValue10 = (arg0 + arg2);
               com.spire.presentation.packages.sprgvja[] recoveredValue11 = this.spr_u2026_;
               int recoveredValue12 = (arg0 * 2);
               int recoveredValue13 = this.spr_u201D_;
               int recoveredValue14 = (recoveredValue13 - arg0);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue9), (int)(recoveredValue10), (java.lang.Object)(recoveredValue11), (int)(recoveredValue12), (int)(recoveredValue14));
               int recoveredValue15 = this.spr_u201D_;
               int recoveredValue16 = (recoveredValue15 + arg2);
               this.spr_u201D_ = recoveredValue16;
               return;
            }
         } else {
            com.spire.presentation.packages.sprgvja[] recoveredValue17 = this.spr_u2026_;
            com.spire.presentation.packages.sprgvja[] recoveredValue18 = this.spr_u2026_;
            int recoveredValue19 = (arg0 + arg2);
            int recoveredValue20 = this.spr_u201D_;
            int recoveredValue21 = (recoveredValue20 - arg0);
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue17), (int)(arg0), (java.lang.Object)(recoveredValue18), (int)(recoveredValue19), (int)(recoveredValue21));
            com.spire.presentation.packages.sprgvja[] recoveredValue22 = this.spr_u2026_;
            if (((java.lang.Object)(recoveredValue22)) != ((java.lang.Object)(arg1))) {
               com.spire.presentation.packages.sprgvja[] recoveredValue23 = this.spr_u2026_;
               java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue23), (int)(arg0), (int)(arg2));
               int recoveredValue24 = this.spr_u201D_;
               int recoveredValue25 = (recoveredValue24 + arg2);
               this.spr_u201D_ = recoveredValue25;
               return;
            } else {
               com.spire.presentation.packages.sprgvja[] recoveredValue26 = this.spr_u2026_;
               com.spire.presentation.packages.sprgvja[] recoveredValue27 = this.spr_u2026_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue26), (int)(0), (java.lang.Object)(recoveredValue27), (int)(arg0), (int)(arg0));
               com.spire.presentation.packages.sprgvja[] recoveredValue28 = this.spr_u2026_;
               int recoveredValue29 = (arg0 + arg2);
               com.spire.presentation.packages.sprgvja[] recoveredValue30 = this.spr_u2026_;
               int recoveredValue31 = (arg0 * 2);
               int recoveredValue32 = this.spr_u201D_;
               int recoveredValue33 = (recoveredValue32 - arg0);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue28), (int)(recoveredValue29), (java.lang.Object)(recoveredValue30), (int)(recoveredValue31), (int)(recoveredValue33));
               int recoveredValue34 = this.spr_u201D_;
               int recoveredValue35 = (recoveredValue34 + arg2);
               this.spr_u201D_ = recoveredValue35;
               return;
            }
         }
      } else {
         return;
      }
   }
}
