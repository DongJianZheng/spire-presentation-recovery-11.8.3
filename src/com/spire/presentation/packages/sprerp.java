package com.spire.presentation.packages;


import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprkpp;
import com.spire.presentation.packages.sprkuh;
import com.spire.presentation.packages.sprpch;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprvvja;
@sprtea
public class sprerp {
   private static final int spr_u2020_ = 4;
   private static double[] spr_u2026_;
   private static double spr_u203C_;
   private int spr_u201D_;
   private double[] spr_u2031_;

   public boolean spr_u2589__u2522_/* $VF was: spr▉┢ */(double d0) {
      return this.spr_u201D_ == 0 ? false : this.spr_u258A__u2522_/* $VF was: spr▊┢ */(d0) >= 0;
   }

   public void spr_u2510__u2521_/* $VF was: spr┐┡ */() {
      int i = (int)(this.spr_u2031_.length * 0.9);
      if (this.spr_u201D_ < i) {
         this.spr_u233E__u2507_/* $VF was: spr⌾┇ */(this.spr_u201D_);
      }
   }

   public void spr_u25A4__u2444_/* $VF was: spr▤⑄ */() {
      this.spr_u258D__u2510_/* $VF was: spr▍┐ */(0, this.spr_u201D_);
   }

   public int spr_u2523__u2529_/* $VF was: spr┣┩ */(double d0, int i) {
      return this.spr_u2531__u2522_/* $VF was: spr┱┢ */(d0, i, this.spr_u201D_ - i);
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2031_.length;
   }

   public void spr_u253C__u2529_/* $VF was: spr┼┩ */(int i, double d0) {
      this.spr_u25A0__u2521_/* $VF was: spr■┡ */(i);
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u201D_ + 1);
      if (i < this.spr_u201D_) {
         System.arraycopy(this.spr_u2031_, i, this.spr_u2031_, i + 1, this.spr_u201D_ - i);
      }

      this.spr_u2031_[i] = d0;
      this.spr_u201D_++;
   }

   public int spr_u2536__u2529_/* $VF was: spr┶┩ */(double d0, int i, int j) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(this.spr_u201D_ - 1 - i, j);
      return sprvvja.spr_u2592__u2447__uFEFF__u2014_/* $VF was: spr▒⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), d0, i, j);
   }

   public void spr_u2030__u2026_/* $VF was: spr‰… */(double d0) {
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u201D_ + 1);
      this.spr_u2031_[this.spr_u201D_++] = d0;
   }

   public sprerp(double[] adouble, boolean i) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(adouble, "array");
      this.spr_u201D_ = adouble.length;
      if (i) {
         double[] adouble1 = new double[this.spr_u201D_];
         boolean flag = true;
         this.spr_u2031_ = adouble1;
         System.arraycopy(adouble, 0, this.spr_u2031_, 0, adouble.length);
      } else {
         this.spr_u2031_ = adouble;
      }
   }

   public void spr_u2507__u2522_/* $VF was: spr┇┢ */(int i, double d0) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2031_[i] = d0;
   }

   public void spr_u2523__u2510_/* $VF was: spr┣┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      if (j != 0) {
         this.spr_u201D_ -= j;
         if (i < this.spr_u201D_) {
            System.arraycopy(this.spr_u2031_, i + j, this.spr_u2031_, i, this.spr_u201D_ - i);
         }

         sprvvja.spr_u246B__u2447__uFEFF__u2014_/* $VF was: spr⑫⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), this.spr_u201D_, j);
      }
   }

   public void spr_u2545__u2529_/* $VF was: spr╅┩ */(int i, double[] adouble, int j, int k) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, k);
      System.arraycopy(this.spr_u2031_, i, adouble, j, k);
   }

   @Override
   public String toString() {
      StringBuilder stringbuilder = new StringBuilder();

      int i;
      for (int j = i = 0; j < this.spr_u201D_; j = i) {
         if (i != 0) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, " ");
         }

         stringbuilder.append(this.spr_u2031_[i++]);
      }

      return stringbuilder.toString();
   }

   public void spr_u3020__u2529_/* $VF was: spr〠┩ */(sprerp sprerp) {
      this.spr_u25A1__u2522_/* $VF was: spr□┢ */(this.spr_u201D_, sprerp);
   }

   public void spr_u2500__u222B_/* $VF was: spr─∫ */() {
      this.spr_u2247__u2522_/* $VF was: spr≇┢ */(0, this.spr_u201D_);
   }

   public void spr_u25A1__u2522_/* $VF was: spr□┢ */(int i, sprerp sprerp) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprerp, "list");
      this.spr_u2595__u2522_/* $VF was: spr▕┢ */(i, sprerp.spr_u2031_, sprerp.spr_u201D_);
   }

   public sprerp spr_u2327__u2510_/* $VF was: spr⌧┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprerp sprerp = new sprerp(j);
      System.arraycopy(this.spr_u2031_, i, sprerp.spr_u2031_, 0, j);
      sprerp.spr_u201D_ = j;
      return sprerp;
   }

   public int spr_u2593__u2529_/* $VF was: spr▓┩ */(double d0) {
      return this.spr_u2541__u2522_/* $VF was: spr╁┢ */(d0, this.spr_u201D_ - 1);
   }

   static {
      double[] adouble = new double[0];
      boolean flag = true;
      spr_u2026_ = adouble;
   }

   public sprerp() {
      this.spr_u2031_ = spr_u2026_;
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u201D_--;
      if (i < this.spr_u201D_) {
         System.arraycopy(this.spr_u2031_, i + 1, this.spr_u2031_, i, this.spr_u201D_ - i);
      }

      this.spr_u2031_[this.spr_u201D_] = spr_u203C_;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_;
   }

   public void spr_u2247__u2522_/* $VF was: spr≇┢ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprvvja.spr_u257E__u2449__uFEFF__u2014_/* $VF was: spr╾⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), i, j);
   }

   public sprerp(sprerp sprerp) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprerp, "list");
      this.spr_u2031_ = sprerp.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      this.spr_u201D_ = sprerp.spr_u201D_;
   }

   public void spr_u2476__u2522_/* $VF was: spr⑶┢ */(double[] adouble) {
      this.spr_u2527__u2522_/* $VF was: spr┧┢ */(this.spr_u201D_, adouble);
   }

   public boolean spr_u2018__u2522_/* $VF was: spr‘┢ */(double d0) {
      int i;
      if ((i = this.spr_u258A__u2522_/* $VF was: spr▊┢ */(d0)) >= 0) {
         this.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
         return true;
      } else {
         return false;
      }
   }

   public sprerp(double[] adouble) {
      this(adouble, true);
   }

   public int spr_u2541__u2522_/* $VF was: spr╁┢ */(double d0, int i) {
      return this.spr_u2536__u2529_/* $VF was: spr┶┩ */(d0, i, i + 1);
   }

   public int spr_u2109__u2529_/* $VF was: spr℉┩ */(int i, int j, double d0) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      return sprkpp.spr_u2328__u252B_/* $VF was: spr⌨┫ */(this.spr_u2031_, i, j, d0);
   }

   public int spr_u258A__u2522_/* $VF was: spr▊┢ */(double d0) {
      return this.spr_u2523__u2529_/* $VF was: spr┣┩ */(d0, 0);
   }

   public double[] spr_u2584__u222B_/* $VF was: spr▄∫ */() {
      double[] adouble1 = new double[this.spr_u201D_];
      boolean flag = true;
      double[] adouble = adouble1;
      System.arraycopy(this.spr_u2031_, 0, adouble, 0, this.spr_u201D_);
      return adouble;
   }

   public void spr_u2591__u2522_/* $VF was: spr░┢ */(double[] adouble) {
      this.spr_u2581__u2529_/* $VF was: spr▁┩ */(adouble, 0);
   }

   public static sprerp spr_u2022__u2521_/* $VF was: spr•┡ */() {
      return new sprerp(16);
   }

   public void spr_u258D__u2510_/* $VF was: spr▍┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprvvja.spr_u232B__u244A__uFEFF__u2014_/* $VF was: spr⌫⑊﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), i, j);
   }

   public int spr_u2531__u2522_/* $VF was: spr┱┢ */(double d0, int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      return sprvvja.spr_u2554__u2449__uFEFF__u2014_/* $VF was: spr╔⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), d0, i, j);
   }

   public int spr_u2555__u2529_/* $VF was: spr╕┩ */(double d0) {
      return this.spr_u2109__u2529_/* $VF was: spr℉┩ */(0, this.spr_u201D_, d0);
   }

   public void spr_u2581__u2529_/* $VF was: spr▁┩ */(double[] adouble, int i) {
      System.arraycopy(this.spr_u2031_, 0, adouble, i, this.spr_u201D_);
   }
   private void spr_u2031__u2510_(int minimumCapacity) {
      if (this.spr_u2031_.length >= minimumCapacity) {
         return;
      }
      int newCapacity = this.spr_u2031_.length == 0 ? 4 : this.spr_u2031_.length * 2;
      if (newCapacity < minimumCapacity) {
         newCapacity = minimumCapacity;
      }
      this.spr_u233E__u2507_(newCapacity);
   }


   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      if (i != this.spr_u2031_.length) {
         sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, "value");
         if (i < this.spr_u201D_) {
            throw new IllegalArgumentException(
               sprpch.spr_u2156__u201C_/* $VF was: spr⅖“ */("^$oly<o/c*c)nli-z-i%~5*%ylf)y?*8b-dl~$oli9x>o\"~ly%p)$A\u0000\u001ck>k!o8o>*\"k!ov*:k \u007f)")
            );
         }

         if (i > 0) {
            double[] adouble1 = new double[i];
            boolean flag = true;
            double[] adouble = adouble1;
            if (this.spr_u201D_ > 0) {
               System.arraycopy(this.spr_u2031_, 0, adouble, 0, this.spr_u201D_);
            }

            this.spr_u2031_ = adouble;
         } else {
            this.spr_u2031_ = spr_u2026_;
         }
      }
   }

   public double spr_u2534_/* $VF was: spr┴ */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      return this.spr_u2031_[i];
   }

   public sprerp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprkuh.spr_u2156__u201C_/* $VF was: spr⅖“ */("CPPPCXTH"));
      double[] adouble = new double[i];
      boolean flag = true;
      this.spr_u2031_ = adouble;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      sprvvja.spr_u246B__u2447__uFEFF__u2014_/* $VF was: spr⑫⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), 0, this.spr_u201D_);
      this.spr_u201D_ = 0;
   }

   public void spr_u2527__u2522_/* $VF was: spr┧┢ */(int i, double[] adouble) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(adouble, "array");
      this.spr_u2595__u2522_/* $VF was: spr▕┢ */(i, adouble, adouble.length);
   }

   
       private /* synthetic */ void spr_u00B6__u2529_(int arg0, int arg1) {
           sprpop.spr_u25A9__u2523_((int)arg0, (String)"index");
           sprpop.spr_u25A9__u2523_((int)arg1, (String)"count");
           if (arg0 + arg1 > this.spr_u201D_) {
               throw new IllegalArgumentException(sprkuh.spr_u2156__u201C_((String)"tYE\u0011GXVTN\u0011I_DTX\u0011OC\u000fPNU\u0000RODNE\u0000BPTCXFH\u0000PN\u0011I_VPLXD\u0011OWFBEE\u0000]E_GEH\u001f"));
           }
       }
   private void spr_u2515__u2521_(int index) { sprpop.spr_u232B__u252B_(index, 0, this.spr_u201D_ - 1, "index"); }



   private /* synthetic */ void spr_u25A0__u2521_(int arg0) {
           sprpop.spr_u232B__u252B_((int)arg0, (int)0, (int)this.spr_u201D_, (String)"index");
       }

   private void spr_u2595__u2522_(int arg0, double[] arg1, int arg2) {
      this.spr_u25A0__u2521_((int)(arg0));
      if (arg2 != 0) {
         int recoveredValue0 = this.spr_u201D_;
         int recoveredValue1 = (recoveredValue0 + arg2);
         this.spr_u2031__u2510_((int)(recoveredValue1));
         int recoveredValue2 = this.spr_u201D_;
         if (arg0 >= recoveredValue2) {
            double[] recoveredValue3 = this.spr_u2031_;
            if (((java.lang.Object)(recoveredValue3)) != ((java.lang.Object)(arg1))) {
               double[] recoveredValue4 = this.spr_u2031_;
               java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue4), (int)(arg0), (int)(arg2));
               int recoveredValue5 = this.spr_u201D_;
               int recoveredValue6 = (recoveredValue5 + arg2);
               this.spr_u201D_ = recoveredValue6;
               return;
            } else {
               double[] recoveredValue7 = this.spr_u2031_;
               double[] recoveredValue8 = this.spr_u2031_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue7), (int)(0), (java.lang.Object)(recoveredValue8), (int)(arg0), (int)(arg0));
               double[] recoveredValue9 = this.spr_u2031_;
               int recoveredValue10 = (arg0 + arg2);
               double[] recoveredValue11 = this.spr_u2031_;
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
            double[] recoveredValue17 = this.spr_u2031_;
            double[] recoveredValue18 = this.spr_u2031_;
            int recoveredValue19 = (arg0 + arg2);
            int recoveredValue20 = this.spr_u201D_;
            int recoveredValue21 = (recoveredValue20 - arg0);
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue17), (int)(arg0), (java.lang.Object)(recoveredValue18), (int)(recoveredValue19), (int)(recoveredValue21));
            double[] recoveredValue22 = this.spr_u2031_;
            if (((java.lang.Object)(recoveredValue22)) != ((java.lang.Object)(arg1))) {
               double[] recoveredValue23 = this.spr_u2031_;
               java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue23), (int)(arg0), (int)(arg2));
               int recoveredValue24 = this.spr_u201D_;
               int recoveredValue25 = (recoveredValue24 + arg2);
               this.spr_u201D_ = recoveredValue25;
               return;
            } else {
               double[] recoveredValue26 = this.spr_u2031_;
               double[] recoveredValue27 = this.spr_u2031_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue26), (int)(0), (java.lang.Object)(recoveredValue27), (int)(arg0), (int)(arg0));
               double[] recoveredValue28 = this.spr_u2031_;
               int recoveredValue29 = (arg0 + arg2);
               double[] recoveredValue30 = this.spr_u2031_;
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
