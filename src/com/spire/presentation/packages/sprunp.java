package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbhi;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprkpp;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprvmp;
import com.spire.presentation.packages.sprvvja;
@sprtea
public class sprunp {
   private static final int spr_u2020_ = 4;
   private byte[] spr_u2026_;
   private static byte[] spr_u203C_;
   private static byte spr_u201D_;
   private int spr_u2031_;

   public int spr_u2521__u2522_/* $VF was: spr┡┢ */(byte i) {
      return this.spr_u253B__u2522_/* $VF was: spr┻┢ */(0, this.spr_u2031_, (byte)i);
   }

   public void spr_u3004__u2529_/* $VF was: spr〄┩ */(byte[] abyte) {
      this.spr_u25A2__u2522_/* $VF was: spr▢┢ */(abyte, 0);
   }

   public sprunp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprvmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("%=6=%52%"));
      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u2026_ = abyte;
   }

   public int spr_u253A__u00AE_/* $VF was: spr┺® */(byte i) {
      return this.spr_u2535__u2529_/* $VF was: spr┵┩ */((byte)i, 0);
   }

   public int spr_u222E__u2522_/* $VF was: spr∮┢ */(byte i) {
      return this.spr_u2449__u2522_/* $VF was: spr⑉┢ */((byte)i, this.spr_u2031_ - 1);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(this.spr_u2026_, 0, this.spr_u2031_);
      this.spr_u2031_ = 0;
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2031_--;
      if (i < this.spr_u2031_) {
         System.arraycopy(this.spr_u2026_, i + 1, this.spr_u2026_, i, this.spr_u2031_ - i);
      }

      this.spr_u2026_[this.spr_u2031_] = spr_u201D_;
   }

   public boolean spr_u258F__u2522_/* $VF was: spr▏┢ */(byte i) {
      return this.spr_u2031_ == 0 ? false : this.spr_u253A__u00AE_/* $VF was: spr┺® */((byte)i) >= 0;
   }

   public void spr_u25A4__u2444_/* $VF was: spr▤⑄ */() {
      this.spr_u258D__u2510_/* $VF was: spr▍┐ */(0, this.spr_u2031_);
   }

   public sprunp() {
      this.spr_u2026_ = spr_u203C_;
   }

   public sprunp(byte[] abyte, boolean i) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(abyte, "array");
      this.spr_u2031_ = abyte.length;
      if (i) {
         byte[] abyte1 = new byte[this.spr_u2031_];
         boolean flag = true;
         this.spr_u2026_ = abyte1;
         System.arraycopy(abyte, 0, this.spr_u2026_, 0, abyte.length);
      } else {
         this.spr_u2026_ = abyte;
      }
   }

   public void spr_u2522__u2522_/* $VF was: spr┢┢ */(int i, byte[] abyte) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(abyte, "array");
      this.spr_u2504__u2522_/* $VF was: spr┄┢ */(i, abyte, abyte.length);
   }

   public void spr_u2046__u2522_/* $VF was: spr⁆┢ */(sprunp sprunp) {
      this.spr_u2157__u2529_/* $VF was: spr⅗┩ */(this.spr_u2031_, sprunp);
   }

   public int spr_u2449__u2522_/* $VF was: spr⑉┢ */(byte i, int j) {
      return this.spr_u25A8__u2529_/* $VF was: spr▨┩ */((byte)i, j, j + 1);
   }

   public void spr_u2588__u2522_/* $VF was: spr█┢ */(byte[] abyte) {
      this.spr_u2522__u2522_/* $VF was: spr┢┢ */(this.spr_u2031_, abyte);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_;
   }

   public sprunp(byte[] abyte) {
      this(abyte, true);
   }

   public int spr_u2535__u2529_/* $VF was: spr┵┩ */(byte i, int j) {
      return this.spr_uFE3B__u2522_/* $VF was: spr︻┢ */((byte)i, j, this.spr_u2031_ - j);
   }

   public static sprunp spr_u2022__u2521_/* $VF was: spr•┡ */() {
      return new sprunp(16);
   }

   public byte spr_u2534_/* $VF was: spr┴ */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      return this.spr_u2026_[i];
   }

   public void spr_u2523__u2510_/* $VF was: spr┣┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      if (j != 0) {
         this.spr_u2031_ -= j;
         if (i < this.spr_u2031_) {
            System.arraycopy(this.spr_u2026_, i + j, this.spr_u2026_, i, this.spr_u2031_ - i);
         }

         sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(this.spr_u2026_, this.spr_u2031_, j);
      }
   }

   public sprunp spr_u2327__u2510_/* $VF was: spr⌧┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprunp sprunp = new sprunp(j);
      System.arraycopy(this.spr_u2026_, i, sprunp.spr_u2026_, 0, j);
      sprunp.spr_u2031_ = j;
      return sprunp;
   }

   @Override
   public String toString() {
      StringBuilder stringbuilder = new StringBuilder();

      int i;
      for (int j = i = 0; j < this.spr_u2031_; j = i) {
         if (i != 0) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, " ");
         }

         stringbuilder.append(this.spr_u2026_[i++]);
      }

      return stringbuilder.toString();
   }

   public sprunp(sprunp sprunp) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprunp, "list");
      this.spr_u2026_ = sprunp.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      this.spr_u2031_ = sprunp.spr_u2031_;
   }

   public void spr_u2247__u2522_/* $VF was: spr≇┢ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprjgga.spr_u2592__u2042__uFEFF__u2014_/* $VF was: spr▒⁂﻿— */(this.spr_u2026_, i, j);
   }

   public boolean spr_u2532__u2522_/* $VF was: spr┲┢ */(byte i) {
      int j;
      if ((j = this.spr_u253A__u00AE_/* $VF was: spr┺® */((byte)i)) >= 0) {
         this.spr_u233B__u00A9_/* $VF was: spr⌻© */(j);
         return true;
      } else {
         return false;
      }
   }

   public void spr_u25A2__u2522_/* $VF was: spr▢┢ */(byte[] abyte, int i) {
      System.arraycopy(this.spr_u2026_, 0, abyte, i, this.spr_u2031_);
   }

   public void spr_u2533__u2529_/* $VF was: spr┳┩ */(int i, byte[] abyte, int j, int k) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, k);
      System.arraycopy(this.spr_u2026_, i, abyte, j, k);
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2026_.length;
   }

   public void spr_u257A__u2529_/* $VF was: spr╺┩ */(int i, byte j) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2026_[i] = (byte)j;
   }

   public int spr_u25A8__u2529_/* $VF was: spr▨┩ */(byte i, int j, int k) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(j);
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(this.spr_u2031_ - 1 - j, k);
      return sprvvja.spr_u2592__u2447__uFEFF__u2014_/* $VF was: spr▒⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), Byte.valueOf((byte)i), j, k);
   }

   public byte[] spr_u2584__u222B_/* $VF was: spr▄∫ */() {
      byte[] abyte1 = new byte[this.spr_u2031_];
      boolean flag = true;
      byte[] abyte = abyte1;
      System.arraycopy(this.spr_u2026_, 0, abyte, 0, this.spr_u2031_);
      return abyte;
   }

   public int spr_uFE3B__u2522_/* $VF was: spr︻┢ */(byte i, int j, int k) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(j, k);
      return sprjgga.spr_u2523__u2042__uFEFF__u2014_/* $VF was: spr┣⁂﻿— */(this.spr_u2026_, (byte)i, j, k);
   }

   public void spr_u2500__u222B_/* $VF was: spr─∫ */() {
      this.spr_u2247__u2522_/* $VF was: spr≇┢ */(0, this.spr_u2031_);
   }

   public int spr_u253B__u2522_/* $VF was: spr┻┢ */(int i, int j, byte k) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      return sprkpp.spr_u2593__u2523_/* $VF was: spr▓┣ */(this.spr_u2026_, i, j, (byte)k);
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
         if (i < this.spr_u2031_) {
            throw new IllegalArgumentException(
               sprvmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00124#|5,#?/:/9\"|%=6=%52%f55|*95/f(.=(|24#|%)4.#22|55<9hQL\f'.'1#(#.f2'1#ff*'039")
            );
         }

         if (i > 0) {
            byte[] abyte1 = new byte[i];
            boolean flag = true;
            byte[] abyte = abyte1;
            if (this.spr_u2031_ > 0) {
               System.arraycopy(this.spr_u2026_, 0, abyte, 0, this.spr_u2031_);
            }

            this.spr_u2026_ = abyte;
         } else {
            this.spr_u2026_ = spr_u203C_;
         }
      }
   }

   public void spr_u252E__u2522_/* $VF was: spr┮┢ */(int i, byte j) {
      this.spr_u25A0__u2521_/* $VF was: spr■┡ */(i);
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u2031_ + 1);
      if (i < this.spr_u2031_) {
         System.arraycopy(this.spr_u2026_, i, this.spr_u2026_, i + 1, this.spr_u2031_ - i);
      }

      this.spr_u2026_[i] = (byte)j;
      this.spr_u2031_++;
   }

   public void spr_u258D__u2510_/* $VF was: spr▍┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprjgga.spr_u251A__u2042__uFEFF__u2014_/* $VF was: spr┚⁂﻿— */(this.spr_u2026_, i, j);
   }

   public void spr_u2157__u2529_/* $VF was: spr⅗┩ */(int i, sprunp sprunp) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprunp, "list");
      this.spr_u2504__u2522_/* $VF was: spr┄┢ */(i, sprunp.spr_u2026_, sprunp.spr_u2031_);
   }

   public void spr_u2557__u2529_/* $VF was: spr╗┩ */(byte i) {
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u2031_ + 1);
      this.spr_u2026_[this.spr_u2031_++] = (byte)i;
   }

   public void spr_u2510__u2521_/* $VF was: spr┐┡ */() {
      int i = (int)(this.spr_u2026_.length * 0.9);
      if (this.spr_u2031_ < i) {
         this.spr_u233E__u2507_/* $VF was: spr⌾┇ */(this.spr_u2031_);
      }
   }

   static {
      byte[] abyte = new byte[0];
      boolean flag = true;
      spr_u203C_ = abyte;
   }

   
       private /* synthetic */ void spr_u00B6__u2529_(int arg0, int arg1) {
           sprpop.spr_u25A9__u2523_((int)arg0, (String)"index");
           sprpop.spr_u25A9__u2523_((int)arg1, (String)"count");
           if (arg0 + arg1 > this.spr_u2031_) {
               throw new IllegalArgumentException(sprbhi.spr_u2156__u201C_((String)"S\bb@`\tq\u0005i@n\u000ec\u0005\u007f@h\u0012(\u0001i\u0004'\u0003h\u0015i\u0014'\u0013w\u0005d\ta\u0019'\u0001i@n\u000eq\u0001k\tc@h\u0006a\u0013b\u0014'\fb\u000e`\u0014oN"));
           }
       }
   private void spr_u2515__u2521_(int index) { sprpop.spr_u232B__u252B_(index, 0, this.spr_u2031_ - 1, "index"); }



   private /* synthetic */ void spr_u25A0__u2521_(int arg0) {
           sprpop.spr_u232B__u252B_((int)arg0, (int)0, (int)this.spr_u2031_, (String)"index");
       }

   private void spr_u2504__u2522_(int arg0, byte[] arg1, int arg2) {
      this.spr_u25A0__u2521_((int)(arg0));
      if (arg2 != 0) {
         int recoveredValue0 = this.spr_u2031_;
         int recoveredValue1 = (recoveredValue0 + arg2);
         this.spr_u2031__u2510_((int)(recoveredValue1));
         int recoveredValue2 = this.spr_u2031_;
         if (arg0 >= recoveredValue2) {
            byte[] recoveredValue3 = this.spr_u2026_;
            if (((java.lang.Object)(recoveredValue3)) != ((java.lang.Object)(arg1))) {
               byte[] recoveredValue4 = this.spr_u2026_;
               java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue4), (int)(arg0), (int)(arg2));
               int recoveredValue5 = this.spr_u2031_;
               int recoveredValue6 = (recoveredValue5 + arg2);
               this.spr_u2031_ = recoveredValue6;
               return;
            } else {
               byte[] recoveredValue7 = this.spr_u2026_;
               byte[] recoveredValue8 = this.spr_u2026_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue7), (int)(0), (java.lang.Object)(recoveredValue8), (int)(arg0), (int)(arg0));
               byte[] recoveredValue9 = this.spr_u2026_;
               int recoveredValue10 = (arg0 + arg2);
               byte[] recoveredValue11 = this.spr_u2026_;
               int recoveredValue12 = (arg0 * 2);
               int recoveredValue13 = this.spr_u2031_;
               int recoveredValue14 = (recoveredValue13 - arg0);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue9), (int)(recoveredValue10), (java.lang.Object)(recoveredValue11), (int)(recoveredValue12), (int)(recoveredValue14));
               int recoveredValue15 = this.spr_u2031_;
               int recoveredValue16 = (recoveredValue15 + arg2);
               this.spr_u2031_ = recoveredValue16;
               return;
            }
         } else {
            byte[] recoveredValue17 = this.spr_u2026_;
            byte[] recoveredValue18 = this.spr_u2026_;
            int recoveredValue19 = (arg0 + arg2);
            int recoveredValue20 = this.spr_u2031_;
            int recoveredValue21 = (recoveredValue20 - arg0);
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue17), (int)(arg0), (java.lang.Object)(recoveredValue18), (int)(recoveredValue19), (int)(recoveredValue21));
            byte[] recoveredValue22 = this.spr_u2026_;
            if (((java.lang.Object)(recoveredValue22)) != ((java.lang.Object)(arg1))) {
               byte[] recoveredValue23 = this.spr_u2026_;
               java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue23), (int)(arg0), (int)(arg2));
               int recoveredValue24 = this.spr_u2031_;
               int recoveredValue25 = (recoveredValue24 + arg2);
               this.spr_u2031_ = recoveredValue25;
               return;
            } else {
               byte[] recoveredValue26 = this.spr_u2026_;
               byte[] recoveredValue27 = this.spr_u2026_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue26), (int)(0), (java.lang.Object)(recoveredValue27), (int)(arg0), (int)(arg0));
               byte[] recoveredValue28 = this.spr_u2026_;
               int recoveredValue29 = (arg0 + arg2);
               byte[] recoveredValue30 = this.spr_u2026_;
               int recoveredValue31 = (arg0 * 2);
               int recoveredValue32 = this.spr_u2031_;
               int recoveredValue33 = (recoveredValue32 - arg0);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue28), (int)(recoveredValue29), (java.lang.Object)(recoveredValue30), (int)(recoveredValue31), (int)(recoveredValue33));
               int recoveredValue34 = this.spr_u2031_;
               int recoveredValue35 = (recoveredValue34 + arg2);
               this.spr_u2031_ = recoveredValue35;
               return;
            }
         }
      } else {
         return;
      }
   }
}
