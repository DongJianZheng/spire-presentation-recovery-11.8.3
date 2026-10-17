package com.spire.presentation.packages;

public class sprznea implements sprkoa {
   private final int[] spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private final double[] spr_u2031_;

   public int spr_u258E__u00A7__uFEFF__u2014_/* $VF was: spr▎§﻿— */(int i) {
      return 0;
   }

   @Override
   public byte[] spr_u2013__u2019_/* $VF was: spr–’ */(byte[] abyte, int[] aint) {
      byte[] abyte2 = new byte[this.spr_u2018_.length];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u25A5__u00A7__uFEFF__u2014_/* $VF was: spr▥§﻿— */(abyte1, abyte, aint, this.spr_u203C_, 1);
      return abyte1;
   }

   public void spr_u2122__u00B6__uFEFF__u2014_/* $VF was: spr™¶﻿— */(int i, byte j) {
   }

   @Override
   public void spr_u2522__u2018_/* $VF was: spr┢‘ */(byte[] abyte, int i, int j, int k) {
      this.spr_u203C_ = (k * this.spr_u2026_ + j) % 8;
   }

   public sprznea(int[] aint, double[] adouble) {
      if (aint.length != adouble.length) {
         throw new sprquha(
            sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "?u\u000e=\bu\ns\u0005x\u0007_\u0002i\u0018=\ns\u000f=\bu\ns\u0005x\u0007^\u0004s\u001dx\u0019n\u0002r\u0005[\u001es\bi\u0002r\u0005=\u0007x\u0005z\u001fu\u0018=\no\u000e=\u000ft\r{\u000eo\u000es\u001f3"
            )
         );
      }

      this.spr_u2018_ = aint;
      this.spr_u2031_ = adouble;

      int i;
      for (int j = i = 0; j < aint.length; j = i) {
         int k = aint[i];
         i++;
         this.spr_u2026_ += k & 65535;
      }
   }

   @Override
   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2020_ = this.spr_u201D_ = 0;
      this.spr_u203C_ = 0;
   }

   public void spr_u25A5__u00A7__uFEFF__u2014_/* $VF was: spr▥§﻿— */(byte[] abyte, byte[] abyte1, int[] aint, int i, int j) {
      int k = (1 << 8 - i) - 1;
      int l = j * this.spr_u2026_;

      while (l > 0) {
         int i1 = 0;

         while (i1 < this.spr_u2018_.length) {
            int j1 = this.spr_u2018_[i1] & 65535;

            while (this.spr_u201D_ < j1) {
               this.spr_u2020_ <<= 8 - i;
               this.spr_u2020_ = this.spr_u2020_ | abyte1[aint[0]] & 255 & k;
               int k1 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(8 - i, l);
               if (i + k1 < 8) {
                  this.spr_u2020_ >>= 8 - i - k1;
               }

               this.spr_u201D_ += k1;
               l -= k1;
               if ((i += k1) == 8) {
                  i = 0;
                  k = 255;
                  aint[0]++;
               } else {
                  k = (1 << 8 - i) - 1;
               }
            }

            for (sprznea sprznea = this; sprznea.spr_u201D_ >= j1; j1 = this.spr_u2018_[i1] & 65535) {
               int l1 = this.spr_u2020_ >> this.spr_u201D_ - j1 & (1 << j1) - 1;
               byte b0 = (byte)((int)(this.spr_u2031_[i1] * l1 + 0.5) + this.spr_u258E__u00A7__uFEFF__u2014_/* $VF was: spr▎§﻿— */(i1));
               this.spr_u2122__u00B6__uFEFF__u2014_/* $VF was: spr™¶﻿— */(i1, b0);
               if (abyte != null) {
                  abyte[i1] = b0;
               }

               i1++;
               this.spr_u201D_ -= j1;
               if (i1 == this.spr_u2018_.length) {
                  break;
               }

               sprznea = this;
            }
         }
      }

      this.spr_u203C_ = i;
   }

   @Override
   public int[] spr_u2511__u2019_/* $VF was: spr┑’ */() {
      return this.spr_u2018_;
   }
}
