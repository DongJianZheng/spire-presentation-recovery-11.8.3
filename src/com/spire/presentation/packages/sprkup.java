package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbql;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprkpp;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprvei;
import com.spire.presentation.packages.sprvvja;
@sprtea
public class sprkup {
   private static float[] spr_u2020_;
   private static final int spr_u2026_ = 4;
   private static float spr_u203C_;
   private int spr_u201D_;
   private float[] spr_u2031_;

   public float spr_u2534_/* $VF was: spr┴ */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      return this.spr_u2031_[i];
   }

   public int spr_u25D0__u2522_/* $VF was: spr◐┢ */(float f) {
      return this.spr_u233A__u2522_/* $VF was: spr⌺┢ */(f, this.spr_u201D_ - 1);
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

   public void spr_u253D__u2522_/* $VF was: spr┽┢ */(float[] afloat) {
      this.spr_u254B__u2529_/* $VF was: spr╋┩ */(afloat, 0);
   }

   public void spr_u258D__u2510_/* $VF was: spr▍┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprjgga.spr_u2595__u2042__uFEFF__u2014_/* $VF was: spr▕⁂﻿— */(this.spr_u2031_, i, j);
   }

   public int spr_u233A__u2522_/* $VF was: spr⌺┢ */(float f, int i) {
      return this.spr_u2545__u2522_/* $VF was: spr╅┢ */(f, i, i + 1);
   }

   public void spr_u2588__u2529_/* $VF was: spr█┩ */(float f) {
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u201D_ + 1);
      this.spr_u2031_[this.spr_u201D_++] = f;
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2031_.length;
   }

   public void spr_u224B__u2522_/* $VF was: spr≋┢ */(int i, sprkup sprkup) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprkup, "list");
      this.spr_u2538__u2529_/* $VF was: spr┸┩ */(i, sprkup.spr_u2031_, sprkup.spr_u201D_);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      sprvvja.spr_u246B__u2447__uFEFF__u2014_/* $VF was: spr⑫⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), 0, this.spr_u201D_);
      this.spr_u201D_ = 0;
   }

   public void spr_u2021__u2522_/* $VF was: spr‡┢ */(float[] afloat) {
      this.spr_u2512__u2522_/* $VF was: spr┒┢ */(this.spr_u201D_, afloat);
   }

   public boolean spr_u2586__u2529_/* $VF was: spr▆┩ */(float f) {
      return this.spr_u201D_ == 0 ? false : this.spr_u2505__u2522_/* $VF was: spr┅┢ */(f) >= 0;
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
               sprvei.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007n6& v6e:`:c7&0g#g0o'\u007fso &?c usr;g=&'n6&0s!t6h'& o)c}\u000bYV2t2k6r6tsh2k6<sp2j&c")
            );
         }

         if (i > 0) {
            float[] afloat1 = new float[i];
            boolean flag = true;
            float[] afloat = afloat1;
            if (this.spr_u201D_ > 0) {
               System.arraycopy(this.spr_u2031_, 0, afloat, 0, this.spr_u201D_);
            }

            this.spr_u2031_ = afloat;
         } else {
            this.spr_u2031_ = spr_u2020_;
         }
      }
   }

   public float[] spr_u2584__u222B_/* $VF was: spr▄∫ */() {
      float[] afloat1 = new float[this.spr_u201D_];
      boolean flag = true;
      float[] afloat = afloat1;
      System.arraycopy(this.spr_u2031_, 0, afloat, 0, this.spr_u201D_);
      return afloat;
   }

   public sprkup(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprbql.spr_u2156__u201C_/* $VF was: spr⅖“ */("UFFFUNB^"));
      float[] afloat = new float[i];
      boolean flag = true;
      this.spr_u2031_ = afloat;
   }

   public int spr_u2545__u2522_/* $VF was: spr╅┢ */(float f, int i, int j) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(this.spr_u201D_ - 1 - i, j);
      return sprvvja.spr_u2592__u2447__uFEFF__u2014_/* $VF was: spr▒⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), f, i, j);
   }

   public void spr_u2247__u2522_/* $VF was: spr≇┢ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprvvja.spr_u257E__u2449__uFEFF__u2014_/* $VF was: spr╾⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), i, j);
   }

   public sprkup(float[] afloat) {
      this(afloat, true);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_;
   }

   public sprkup spr_u2327__u2510_/* $VF was: spr⌧┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprkup sprkup = new sprkup(j);
      System.arraycopy(this.spr_u2031_, i, sprkup.spr_u2031_, 0, j);
      sprkup.spr_u201D_ = j;
      return sprkup;
   }

   public static sprkup spr_u2022__u2521_/* $VF was: spr•┡ */() {
      return new sprkup(16);
   }

   public void spr_u2547__u2529_/* $VF was: spr╇┩ */(int i, float f) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2031_[i] = f;
   }

   public sprkup(float[] afloat, boolean i) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(afloat, "array");
      this.spr_u201D_ = afloat.length;
      if (i) {
         float[] afloat1 = new float[this.spr_u201D_];
         boolean flag = true;
         this.spr_u2031_ = afloat1;
         System.arraycopy(afloat, 0, this.spr_u2031_, 0, afloat.length);
      } else {
         this.spr_u2031_ = afloat;
      }
   }

   public boolean spr_u253A__u2522_/* $VF was: spr┺┢ */(float f) {
      int i;
      if ((i = this.spr_u2505__u2522_/* $VF was: spr┅┢ */(f)) >= 0) {
         this.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
         return true;
      } else {
         return false;
      }
   }

   public void spr_u254B__u2529_/* $VF was: spr╋┩ */(float[] afloat, int i) {
      System.arraycopy(this.spr_u2031_, 0, afloat, i, this.spr_u201D_);
   }

   public int spr_u2539__u2522_/* $VF was: spr┹┢ */(int i, int j, float f) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      return sprkpp.spr_u2585__u2523_/* $VF was: spr▅┣ */(this.spr_u2031_, i, j, f);
   }

   public int spr_u2505__u2522_/* $VF was: spr┅┢ */(float f) {
      return this.spr_u232E__u2522_/* $VF was: spr⌮┢ */(f, 0);
   }

   public void spr_u25D1__u2522_/* $VF was: spr◑┢ */(int i, float f) {
      this.spr_u25A0__u2521_/* $VF was: spr■┡ */(i);
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u201D_ + 1);
      if (i < this.spr_u201D_) {
         System.arraycopy(this.spr_u2031_, i, this.spr_u2031_, i + 1, this.spr_u201D_ - i);
      }

      this.spr_u2031_[i] = f;
      this.spr_u201D_++;
   }

   public sprkup(sprkup sprkup) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprkup, "list");
      this.spr_u2031_ = sprkup.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      this.spr_u201D_ = sprkup.spr_u201D_;
   }

   public void spr_u2500__u222B_/* $VF was: spr─∫ */() {
      this.spr_u2247__u2522_/* $VF was: spr≇┢ */(0, this.spr_u201D_);
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u201D_--;
      if (i < this.spr_u201D_) {
         System.arraycopy(this.spr_u2031_, i + 1, this.spr_u2031_, i, this.spr_u201D_ - i);
      }

      this.spr_u2031_[this.spr_u201D_] = spr_u203C_;
   }

   public int spr_u232E__u2522_/* $VF was: spr⌮┢ */(float f, int i) {
      return this.spr_u251C__u2522_/* $VF was: spr├┢ */(f, i, this.spr_u201D_ - i);
   }

   public void spr_u258C__u2529_/* $VF was: spr▌┩ */(sprkup sprkup) {
      this.spr_u224B__u2522_/* $VF was: spr≋┢ */(this.spr_u201D_, sprkup);
   }

   public void spr_u25A4__u2444_/* $VF was: spr▤⑄ */() {
      this.spr_u258D__u2510_/* $VF was: spr▍┐ */(0, this.spr_u201D_);
   }

   public void spr_u2510__u2521_/* $VF was: spr┐┡ */() {
      int i = (int)(this.spr_u2031_.length * 0.9);
      if (this.spr_u201D_ < i) {
         this.spr_u233E__u2507_/* $VF was: spr⌾┇ */(this.spr_u201D_);
      }
   }

   public void spr_u2512__u2522_/* $VF was: spr┒┢ */(int i, float[] afloat) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(afloat, "array");
      this.spr_u2538__u2529_/* $VF was: spr┸┩ */(i, afloat, afloat.length);
   }

   public sprkup() {
      this.spr_u2031_ = spr_u2020_;
   }

   static {
      float[] afloat = new float[0];
      boolean flag = true;
      spr_u2020_ = afloat;
   }

   public int spr_u251C__u2522_/* $VF was: spr├┢ */(float f, int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      return sprvvja.spr_u2554__u2449__uFEFF__u2014_/* $VF was: spr╔⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), f, i, j);
   }

   public void spr_u00A9__u2522_/* $VF was: spr©┢ */(int i, float[] afloat, int j, int k) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, k);
      System.arraycopy(this.spr_u2031_, i, afloat, j, k);
   }

   public int spr_u25A7__u2529_/* $VF was: spr▧┩ */(float f) {
      return this.spr_u2539__u2522_/* $VF was: spr┹┢ */(0, this.spr_u201D_, f);
   }

   
       private /* synthetic */ void spr_u00B6__u2529_(int arg0, int arg1) {
           sprpop.spr_u25A9__u2523_((int)arg0, (String)"index");
           sprpop.spr_u25A9__u2523_((int)arg1, (String)"count");
           if (arg0 + arg1 > this.spr_u201D_) {
               throw new IllegalArgumentException(sprvei.spr_u2156__u201C_((String)"\u0007n6&4o%c=&:h7c+&<t|g=bse<s=rsu#c0o5\u007fsg=&:h%g?o7&<`5u6rsj6h4r;("));
           }
       }
   private void spr_u2515__u2521_(int index) { sprpop.spr_u232B__u252B_(index, 0, this.spr_u201D_ - 1, "index"); }



   private /* synthetic */ void spr_u25A0__u2521_(int arg0) {
           sprpop.spr_u232B__u252B_((int)arg0, (int)0, (int)this.spr_u201D_, (String)"index");
       }

   private void spr_u2538__u2529_(int arg0, float[] arg1, int arg2) {
      this.spr_u25A0__u2521_((int)(arg0));
      if (arg2 != 0) {
         int recoveredValue0 = this.spr_u201D_;
         int recoveredValue1 = (recoveredValue0 + arg2);
         this.spr_u2031__u2510_((int)(recoveredValue1));
         int recoveredValue2 = this.spr_u201D_;
         if (arg0 >= recoveredValue2) {
            float[] recoveredValue3 = this.spr_u2031_;
            if (((java.lang.Object)(recoveredValue3)) != ((java.lang.Object)(arg1))) {
               float[] recoveredValue4 = this.spr_u2031_;
               java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue4), (int)(arg0), (int)(arg2));
               int recoveredValue5 = this.spr_u201D_;
               int recoveredValue6 = (recoveredValue5 + arg2);
               this.spr_u201D_ = recoveredValue6;
               return;
            } else {
               float[] recoveredValue7 = this.spr_u2031_;
               float[] recoveredValue8 = this.spr_u2031_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue7), (int)(0), (java.lang.Object)(recoveredValue8), (int)(arg0), (int)(arg0));
               float[] recoveredValue9 = this.spr_u2031_;
               int recoveredValue10 = (arg0 + arg2);
               float[] recoveredValue11 = this.spr_u2031_;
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
            float[] recoveredValue17 = this.spr_u2031_;
            float[] recoveredValue18 = this.spr_u2031_;
            int recoveredValue19 = (arg0 + arg2);
            int recoveredValue20 = this.spr_u201D_;
            int recoveredValue21 = (recoveredValue20 - arg0);
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue17), (int)(arg0), (java.lang.Object)(recoveredValue18), (int)(recoveredValue19), (int)(recoveredValue21));
            float[] recoveredValue22 = this.spr_u2031_;
            if (((java.lang.Object)(recoveredValue22)) != ((java.lang.Object)(arg1))) {
               float[] recoveredValue23 = this.spr_u2031_;
               java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue23), (int)(arg0), (int)(arg2));
               int recoveredValue24 = this.spr_u201D_;
               int recoveredValue25 = (recoveredValue24 + arg2);
               this.spr_u201D_ = recoveredValue25;
               return;
            } else {
               float[] recoveredValue26 = this.spr_u2031_;
               float[] recoveredValue27 = this.spr_u2031_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue26), (int)(0), (java.lang.Object)(recoveredValue27), (int)(arg0), (int)(arg0));
               float[] recoveredValue28 = this.spr_u2031_;
               int recoveredValue29 = (arg0 + arg2);
               float[] recoveredValue30 = this.spr_u2031_;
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
