package com.spire.presentation.packages;


import com.spire.presentation.packages.sprebb;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprkpp;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprugg;
import com.spire.presentation.packages.sprvvja;
@sprtea
public class sprwtp {
   private static char spr_u2020_;
   private int spr_u2026_;
   private static final int spr_u203C_ = 4;
   private static char[] spr_u201D_;
   private char[] spr_u2031_;

   public int spr_u2530__u2529_/* $VF was: spr┰┩ */(char i) {
      return this.spr_u25A4__u2522_/* $VF was: spr▤┢ */((char)i, this.spr_u2026_ - 1);
   }

   public int spr_u2583__u2529_/* $VF was: spr▃┩ */(char i, int j) {
      return this.spr_u251B__u2522_/* $VF was: spr┛┢ */((char)i, j, this.spr_u2026_ - j);
   }

   public void spr_u2550__u2529_/* $VF was: spr═┩ */(sprwtp sprwtp) {
      this.spr_u2533__u2522_/* $VF was: spr┳┢ */(this.spr_u2026_, sprwtp);
   }

   public void spr_u252B__u2522_/* $VF was: spr┫┢ */(char[] achar) {
      this.spr_u258C__u2522_/* $VF was: spr▌┢ */(achar, 0);
   }

   public void spr_u258C__u2522_/* $VF was: spr▌┢ */(char[] achar, int i) {
      System.arraycopy(this.spr_u2031_, 0, achar, i, this.spr_u2026_);
   }

   public int spr_u257D__u2522_/* $VF was: spr╽┢ */(char i, int j, int k) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(j);
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(this.spr_u2026_ - 1 - j, k);
      return sprvvja.spr_u2592__u2447__uFEFF__u2014_/* $VF was: spr▒⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), Character.valueOf((char)i), j, k);
   }

   public char[] spr_u2584__u222B_/* $VF was: spr▄∫ */() {
      char[] achar1 = new char[this.spr_u2026_];
      boolean flag = true;
      char[] achar = achar1;
      System.arraycopy(this.spr_u2031_, 0, achar, 0, this.spr_u2026_);
      return achar;
   }

   public sprwtp spr_u2327__u2510_/* $VF was: spr⌧┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprwtp sprwtp = new sprwtp(j);
      System.arraycopy(this.spr_u2031_, i, sprwtp.spr_u2031_, 0, j);
      sprwtp.spr_u2026_ = j;
      return sprwtp;
   }

   public void spr_u25A4__u2444_/* $VF was: spr▤⑄ */() {
      this.spr_u258D__u2510_/* $VF was: spr▍┐ */(0, this.spr_u2026_);
   }

   public int spr_u251B__u2522_/* $VF was: spr┛┢ */(char i, int j, int k) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(j, k);
      return sprvvja.spr_u2554__u2449__uFEFF__u2014_/* $VF was: spr╔⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), Character.valueOf((char)i), j, k);
   }

   public sprwtp() {
      this.spr_u2031_ = spr_u201D_;
   }

   public sprwtp(sprwtp sprwtp) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprwtp, "list");
      this.spr_u2031_ = sprwtp.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      this.spr_u2026_ = sprwtp.spr_u2026_;
   }

   public void spr_u2447__u2522_/* $VF was: spr⑇┢ */(char i) {
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u2026_ + 1);
      this.spr_u2031_[this.spr_u2026_++] = (char)i;
   }

   public void spr_u2247__u2522_/* $VF was: spr≇┢ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprvvja.spr_u257E__u2449__uFEFF__u2014_/* $VF was: spr╾⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), i, j);
   }

   public void spr_u2585__u2529_/* $VF was: spr▅┩ */(int i, char j) {
      this.spr_u25A0__u2521_/* $VF was: spr■┡ */(i);
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u2026_ + 1);
      if (i < this.spr_u2026_) {
         System.arraycopy(this.spr_u2031_, i, this.spr_u2031_, i + 1, this.spr_u2026_ - i);
      }

      this.spr_u2031_[i] = (char)j;
      this.spr_u2026_++;
   }

   public int spr_u2542__u2529_/* $VF was: spr╂┩ */(char i) {
      return this.spr_u215E__u2529_/* $VF was: spr⅞┩ */(0, this.spr_u2026_, (char)i);
   }

   public char spr_u2534_/* $VF was: spr┴ */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      return this.spr_u2031_[i];
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2031_.length;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2026_;
   }

   public void spr_u2533__u2522_/* $VF was: spr┳┢ */(int i, sprwtp sprwtp) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprwtp, "list");
      this.spr_u257F__u2522_/* $VF was: spr╿┢ */(i, sprwtp.spr_u2031_, sprwtp.spr_u2026_);
   }

   public void spr_u2339__u2522_/* $VF was: spr⌹┢ */(int i, char[] achar) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(achar, "array");
      this.spr_u257F__u2522_/* $VF was: spr╿┢ */(i, achar, achar.length);
   }

   public void spr_u2510__u2521_/* $VF was: spr┐┡ */() {
      int i = (int)(this.spr_u2031_.length * 0.9);
      if (this.spr_u2026_ < i) {
         this.spr_u233E__u2507_/* $VF was: spr⌾┇ */(this.spr_u2026_);
      }
   }

   public boolean spr_u2534__u2529_/* $VF was: spr┴┩ */(char i) {
      return this.spr_u2026_ == 0 ? false : this.spr_u25A6__u2522_/* $VF was: spr▦┢ */((char)i) >= 0;
   }

   public int spr_u215E__u2529_/* $VF was: spr⅞┩ */(int i, int j, char k) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      return sprkpp.spr_u2020__u252B_/* $VF was: spr†┫ */(this.spr_u2031_, i, j, (char)k);
   }

   public void spr_u258D__u2510_/* $VF was: spr▍┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprjgga.spr_u2500__u2042__uFEFF__u2014_/* $VF was: spr─⁂﻿— */(this.spr_u2031_, i, j);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      sprjgga.spr_u3180__u2042__uFEFF__u2014_/* $VF was: sprㆀ⁂﻿— */(this.spr_u2031_, 0, this.spr_u2026_);
      this.spr_u2026_ = 0;
   }

   public void spr_u252D__u2529_/* $VF was: spr┭┩ */(char[] achar) {
      this.spr_u2339__u2522_/* $VF was: spr⌹┢ */(this.spr_u2026_, achar);
   }

   public void spr_u25A1__u2529_/* $VF was: spr□┩ */(int i, char j) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2031_[i] = (char)j;
   }

   public sprwtp(char[] achar) {
      this(achar, true);
   }

   public sprwtp(char[] achar, boolean i) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(achar, "array");
      this.spr_u2026_ = achar.length;
      if (i) {
         char[] achar1 = new char[this.spr_u2026_];
         boolean flag = true;
         this.spr_u2031_ = achar1;
         System.arraycopy(achar, 0, this.spr_u2031_, 0, achar.length);
      } else {
         this.spr_u2031_ = achar;
      }
   }

   public int spr_u25A6__u2522_/* $VF was: spr▦┢ */(char i) {
      return this.spr_u2583__u2529_/* $VF was: spr▃┩ */((char)i, 0);
   }

   public static sprwtp spr_u2022__u2521_/* $VF was: spr•┡ */() {
      return new sprwtp(16);
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2026_--;
      if (i < this.spr_u2026_) {
         System.arraycopy(this.spr_u2031_, i + 1, this.spr_u2031_, i, this.spr_u2026_ - i);
      }

      this.spr_u2031_[this.spr_u2026_] = spr_u2020_;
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
         if (i < this.spr_u2026_) {
            throw new IllegalArgumentException(
               sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\b\u001c9T/\u00049\u00175\u00125\u00118T?\u0015,\u0015?\u001d(\r|\u001d/T0\u0011/\u0007|\u00004\u00152T(\u001c9T?\u0001.\u00069\u001a(T/\u001d&\u0011ryV$=\u0006=\u00199\u00009\u0006|\u001a=\u00199N|\u0002=\u0018)\u0011"
               )
            );
         }

         if (i > 0) {
            char[] achar1 = new char[i];
            boolean flag = true;
            char[] achar = achar1;
            if (this.spr_u2026_ > 0) {
               System.arraycopy(this.spr_u2031_, 0, achar, 0, this.spr_u2026_);
            }

            this.spr_u2031_ = achar;
         } else {
            this.spr_u2031_ = spr_u201D_;
         }
      }
   }

   public sprwtp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprugg.spr_u2156__u201C_/* $VF was: spr⅖“ */("f}u}fuqe"));
      char[] achar = new char[i];
      boolean flag = true;
      this.spr_u2031_ = achar;
   }

   @Override
   public String toString() {
      StringBuilder stringbuilder = new StringBuilder();

      int i;
      for (int j = i = 0; j < this.spr_u2026_; j = i) {
         if (i != 0) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, " ");
         }

         stringbuilder.append(this.spr_u2031_[i++]);
      }

      return stringbuilder.toString();
   }

   public void spr_u258F__u2529_/* $VF was: spr▏┩ */(int i, char[] achar, int j, int k) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, k);
      System.arraycopy(this.spr_u2031_, i, achar, j, k);
   }

   public void spr_u2523__u2510_/* $VF was: spr┣┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      if (j != 0) {
         this.spr_u2026_ -= j;
         if (i < this.spr_u2026_) {
            System.arraycopy(this.spr_u2031_, i + j, this.spr_u2031_, i, this.spr_u2026_ - i);
         }

         sprjgga.spr_u3180__u2042__uFEFF__u2014_/* $VF was: sprㆀ⁂﻿— */(this.spr_u2031_, this.spr_u2026_, j);
      }
   }

   public int spr_u25A4__u2522_/* $VF was: spr▤┢ */(char i, int j) {
      return this.spr_u257D__u2522_/* $VF was: spr╽┢ */((char)i, j, j + 1);
   }

   static {
      char[] achar = new char[0];
      boolean flag = true;
      spr_u201D_ = achar;
   }

   public boolean spr_u2587__u2529_/* $VF was: spr▇┩ */(char i) {
      int j;
      if ((j = this.spr_u25A6__u2522_/* $VF was: spr▦┢ */((char)i)) >= 0) {
         this.spr_u233B__u00A9_/* $VF was: spr⌻© */(j);
         return true;
      } else {
         return false;
      }
   }

   public void spr_u2500__u222B_/* $VF was: spr─∫ */() {
      this.spr_u2247__u2522_/* $VF was: spr≇┢ */(0, this.spr_u2026_);
   }

   
       private /* synthetic */ void spr_u00B6__u2529_(int arg0, int arg1) {
           sprpop.spr_u25A9__u2523_((int)arg0, (String)"index");
           sprpop.spr_u25A9__u2523_((int)arg1, (String)"count");
           if (arg0 + arg1 > this.spr_u2026_) {
               throw new IllegalArgumentException(sprugg.spr_u2156__u201C_((String)"Qt`<busyk<lray}<jn*}kx%\u007fjikh%ouyfuce%}k<lrs}iua<jzco`h%p`rbhm2"));
           }
       }
   private void spr_u2515__u2521_(int index) { sprpop.spr_u232B__u252B_(index, 0, this.spr_u2026_ - 1, "index"); }



   private /* synthetic */ void spr_u25A0__u2521_(int arg0) {
           sprpop.spr_u232B__u252B_((int)arg0, (int)0, (int)this.spr_u2026_, (String)"index");
       }

   private void spr_u257F__u2522_(int arg0, char[] arg1, int arg2) {
      this.spr_u25A0__u2521_((int)(arg0));
      if (arg2 != 0) {
         int recoveredValue0 = this.spr_u2026_;
         int recoveredValue1 = (recoveredValue0 + arg2);
         this.spr_u2031__u2510_((int)(recoveredValue1));
         int recoveredValue2 = this.spr_u2026_;
         if (arg0 >= recoveredValue2) {
            char[] recoveredValue3 = this.spr_u2031_;
            if (((java.lang.Object)(recoveredValue3)) != ((java.lang.Object)(arg1))) {
               char[] recoveredValue4 = this.spr_u2031_;
               java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue4), (int)(arg0), (int)(arg2));
               int recoveredValue5 = this.spr_u2026_;
               int recoveredValue6 = (recoveredValue5 + arg2);
               this.spr_u2026_ = recoveredValue6;
               return;
            } else {
               char[] recoveredValue7 = this.spr_u2031_;
               char[] recoveredValue8 = this.spr_u2031_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue7), (int)(0), (java.lang.Object)(recoveredValue8), (int)(arg0), (int)(arg0));
               char[] recoveredValue9 = this.spr_u2031_;
               int recoveredValue10 = (arg0 + arg2);
               char[] recoveredValue11 = this.spr_u2031_;
               int recoveredValue12 = (arg0 * 2);
               int recoveredValue13 = this.spr_u2026_;
               int recoveredValue14 = (recoveredValue13 - arg0);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue9), (int)(recoveredValue10), (java.lang.Object)(recoveredValue11), (int)(recoveredValue12), (int)(recoveredValue14));
               int recoveredValue15 = this.spr_u2026_;
               int recoveredValue16 = (recoveredValue15 + arg2);
               this.spr_u2026_ = recoveredValue16;
               return;
            }
         } else {
            char[] recoveredValue17 = this.spr_u2031_;
            char[] recoveredValue18 = this.spr_u2031_;
            int recoveredValue19 = (arg0 + arg2);
            int recoveredValue20 = this.spr_u2026_;
            int recoveredValue21 = (recoveredValue20 - arg0);
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue17), (int)(arg0), (java.lang.Object)(recoveredValue18), (int)(recoveredValue19), (int)(recoveredValue21));
            char[] recoveredValue22 = this.spr_u2031_;
            if (((java.lang.Object)(recoveredValue22)) != ((java.lang.Object)(arg1))) {
               char[] recoveredValue23 = this.spr_u2031_;
               java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue23), (int)(arg0), (int)(arg2));
               int recoveredValue24 = this.spr_u2026_;
               int recoveredValue25 = (recoveredValue24 + arg2);
               this.spr_u2026_ = recoveredValue25;
               return;
            } else {
               char[] recoveredValue26 = this.spr_u2031_;
               char[] recoveredValue27 = this.spr_u2031_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue26), (int)(0), (java.lang.Object)(recoveredValue27), (int)(arg0), (int)(arg0));
               char[] recoveredValue28 = this.spr_u2031_;
               int recoveredValue29 = (arg0 + arg2);
               char[] recoveredValue30 = this.spr_u2031_;
               int recoveredValue31 = (arg0 * 2);
               int recoveredValue32 = this.spr_u2026_;
               int recoveredValue33 = (recoveredValue32 - arg0);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue28), (int)(recoveredValue29), (java.lang.Object)(recoveredValue30), (int)(recoveredValue31), (int)(recoveredValue33));
               int recoveredValue34 = this.spr_u2026_;
               int recoveredValue35 = (recoveredValue34 + arg2);
               this.spr_u2026_ = recoveredValue35;
               return;
            }
         }
      } else {
         return;
      }
   }
}
