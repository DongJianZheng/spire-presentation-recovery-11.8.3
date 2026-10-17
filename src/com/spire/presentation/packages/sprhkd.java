package com.spire.presentation.packages;

import com.spire.presentation.TextHighLightingOptions;

public class sprhkd extends sprxdd {
   private int spr_u2031_;

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprjkd, IllegalStateException {
      if (j < 0) {
         throw new IllegalArgumentException(sprjpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010l=*'-;l%hslsc6j2y:{6-:c#x'-?h=j'er"));
      }

      int l = this.spr_u257C_/* $VF was: spr╼ */();
      int i1;
      if ((i1 = this.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(j)) > 0 && k + i1 > abyte1.length) {
         throw new sprjkd(
            TextHighLightingOptions.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\b\u0012\u0013\u0017\u0012\u0013G\u0005\u0012\u0001\u0001\u0002\u0015G\u0013\b\bG\u0014\u000f\b\u0015\u0013"
            )
         );
      }

      int j1 = 0;
      int k1 = super.spr_u2031_.length - this.spr_u201D_;
      if (j > k1) {
         System.arraycopy(abyte, i, super.spr_u2031_, this.spr_u201D_, k1);
         j1 += this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(super.spr_u2031_, 0, abyte1, k);
         System.arraycopy(super.spr_u2031_, l, super.spr_u2031_, 0, l);
         this.spr_u201D_ = l;
         j -= k1;
         i += k1;

         for (int l1 = j; l1 > l; l1 = j) {
            System.arraycopy(abyte, i, super.spr_u2031_, this.spr_u201D_, l);
            j1 += this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(super.spr_u2031_, 0, abyte1, k + j1);
            System.arraycopy(super.spr_u2031_, l, super.spr_u2031_, 0, l);
            j -= l;
            i += l;
         }
      }

      System.arraycopy(abyte, i, super.spr_u2031_, this.spr_u201D_, j);
      this.spr_u201D_ += j;
      return j1;
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprjkd, IllegalStateException {
      int k = 0;
      if (this.spr_u201D_ == super.spr_u2031_.length) {
         k = this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(super.spr_u2031_, 0, abyte, j);
         System.arraycopy(super.spr_u2031_, this.spr_u2031_, super.spr_u2031_, 0, this.spr_u2031_);
         this.spr_u201D_ = this.spr_u2031_;
      }

      super.spr_u2031_[this.spr_u201D_++] = (byte)i;
      return k;
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      return i + this.spr_u201D_;
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      int j;
      int k;
      return (k = (j = i + this.spr_u201D_) % super.spr_u2031_.length) == 0 ? j - super.spr_u2031_.length : j - k;
   }

   public sprhkd(sprff sprff) {
      if (!(sprff instanceof sprwid) && !(sprff instanceof sprcgd) && !(sprff instanceof sprcmd)) {
         this.spr_u203C_ = sprff;
         this.spr_u2031_ = sprff.spr_u257C_/* $VF was: spr╼ */();
         byte[] abyte = new byte[this.spr_u2031_ * 2];
         boolean flag = true;
         super.spr_u2031_ = abyte;
         this.spr_u201D_ = 0;
      } else {
         throw new IllegalArgumentException(
            sprjpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0007^\u0011a<n8N:};h!-0l=-<c?tsl0n6}'-\u0016N\u0011!sb!-\u0010O\u0010-0d#e6\u007f ")
         );
      }
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprjkd, IllegalStateException, sprpjd {
      if (this.spr_u201D_ + i > abyte.length) {
         throw new sprjkd(
            TextHighLightingOptions.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\b\u0012\u0013\u0017\u0012\u0013G\u0005\u0012\u0001\u0001\u0002\u0015G\u0013\bG\u0014\n\u0006\u000b\u000bG\u000e\tG\u0003\b!\u000e\t\u0006\u000b"
            )
         );
      }

      int j = this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */();
      int k = this.spr_u201D_ - j;
      byte[] abyte5 = new byte[j];
      boolean flag = true;
      byte[] abyte1 = abyte5;
      sprhkd sprhkd;
      if (this.spr_u2018_) {
         if (this.spr_u201D_ < j) {
            throw new sprjkd(sprjpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("c6h7-2ysa6l ysb=hso?b0fsb5-:c#x'-5b!-\u0010Y\u0000"));
         }

         this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(super.spr_u2031_, 0, abyte1, 0);
         if (this.spr_u201D_ > j) {
            int l;
            for (int i3 = l = this.spr_u201D_; i3 != super.spr_u2031_.length; i3 = l) {
               int j2 = l;
               byte b2 = abyte1[l - j];
               l++;
               super.spr_u2031_[j2] = b2;
            }

            for (int j1 = l = j; j1 != this.spr_u201D_; j1 = l) {
               int k2 = l;
               byte b0 = (byte)(super.spr_u2031_[l] ^ abyte1[l - j]);
               l++;
               super.spr_u2031_[k2] = b0;
            }

            byte[] abyte3;
            if (this.spr_u203C_ instanceof sprgnd) {
               sprff sprff = ((sprgnd)this.spr_u203C_).spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */();
               abyte3 = abyte1;
               sprff.spr_u2543_/* $VF was: spr╃ */(super.spr_u2031_, j, abyte, i);
            } else {
               this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(super.spr_u2031_, j, abyte, i);
               abyte3 = abyte1;
            }

            System.arraycopy(abyte3, 0, abyte, i + j, k);
            sprhkd = this;
         } else {
            System.arraycopy(abyte1, 0, abyte, i, j);
            sprhkd = this;
         }
      } else {
         if (this.spr_u201D_ < j) {
            throw new sprjkd(
               TextHighLightingOptions.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\t\u0002\u0002\u0003G\u0006\u0013G\u000b\u0002\u0006\u0014\u0013G\b\t\u0002G\u0005\u000b\b\u0004\fG\b\u0001G\u000e\t\u0017\u0012\u0013G\u0001\b\u0015G$34"
               )
            );
         }

         byte[] abyte4 = new byte[j];
         byte b1 = 1;
         byte[] abyte2 = abyte4;
         if (this.spr_u201D_ > j) {
            int k1;
            if (this.spr_u203C_ instanceof sprgnd) {
               sprff sprffx = ((sprgnd)this.spr_u203C_).spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */();
               k1 = j;
               sprffx.spr_u2543_/* $VF was: spr╃ */(super.spr_u2031_, 0, abyte1, 0);
            } else {
               this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(super.spr_u2031_, 0, abyte1, 0);
               k1 = j;
            }

            int i1 = k1;

            for (int l1 = i1; l1 != this.spr_u201D_; l1 = i1) {
               int l2 = i1 - j;
               b1 = (byte)(abyte1[i1 - j] ^ super.spr_u2031_[i1]);
               i1++;
               abyte2[l2] = b1;
            }

            sprhkd = this;
            System.arraycopy(super.spr_u2031_, j, abyte1, 0, k);
            this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(abyte1, 0, abyte, i);
            System.arraycopy(abyte2, 0, abyte, i + j, k);
         } else {
            sprhkd = this;
            this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(super.spr_u2031_, 0, abyte1, 0);
            System.arraycopy(abyte1, 0, abyte, i, j);
         }
      }

      int i2 = sprhkd.spr_u201D_;
      this.spr_u2504_/* $VF was: spr┄ */();
      return i2;
   }
}
