package com.spire.presentation.packages;

public class sprckd extends sprxdd {
   private int spr_u2031_;

   public sprckd(sprff sprff) {
      if (!(sprff instanceof sprwid) && !(sprff instanceof sprcgd)) {
         this.spr_u203C_ = sprff;
         this.spr_u2031_ = sprff.spr_u257C_/* $VF was: spr╼ */();
         byte[] abyte = new byte[this.spr_u2031_ * 2];
         boolean flag = true;
         super.spr_u2031_ = abyte;
         this.spr_u201D_ = 0;
      } else {
         throw new IllegalArgumentException(
            sprppx.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "e'u1J\u001cE\u0018e\u001aV\u001bC\u0001\u0006\u0010G\u001d\u0006\u001cH\u001f_SG\u0010E\u0016V\u0007\u00066e1\nSI\u0001\u00060d0\u0006\u0010O\u0003N\u0016T\u0000"
            )
         );
      }
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      int j;
      int k;
      return (k = (j = i + this.spr_u201D_) % super.spr_u2031_.length) == 0 ? j - super.spr_u2031_.length : j - k;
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
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprjkd, IllegalStateException, sprpjd {
      if (this.spr_u201D_ + i > abyte.length) {
         throw new sprjkd(
            sprjzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u001eM\u001bL\u001f\u0019\tL\r_\u000eKKM\u0004\u0019\u0018T\nU\u0007\u0019\u0002WK]\u0004\u007f\u0002W\nU")
         );
      }

      int j = this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */();
      int k = this.spr_u201D_ - j;
      byte[] abyte5 = new byte[j];
      boolean flag = true;
      byte[] abyte1 = abyte5;
      sprckd sprckd;
      if (this.spr_u2018_) {
         this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(super.spr_u2031_, 0, abyte1, 0);
         if (this.spr_u201D_ < j) {
            throw new sprjkd(
               sprppx.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "H\u0016C\u0017\u0006\u0012RSJ\u0016G\u0000RSI\u001dCSD\u001fI\u0010MSI\u0015\u0006\u001aH\u0003S\u0007\u0006\u0015I\u0001\u00060r "
               )
            );
         }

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
         sprckd = this;
      } else {
         byte[] abyte4 = new byte[j];
         byte b1 = 1;
         byte[] abyte2 = abyte4;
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

         sprckd = this;
         System.arraycopy(super.spr_u2031_, j, abyte1, 0, k);
         this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(abyte1, 0, abyte, i);
         System.arraycopy(abyte2, 0, abyte, i + j, k);
      }

      int i2 = sprckd.spr_u201D_;
      this.spr_u2504_/* $VF was: spr┄ */();
      return i2;
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprjkd, IllegalStateException {
      if (j < 0) {
         throw new IllegalArgumentException(
            sprjzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\nWLMKQ\nO\u000e\u0019\n\u0019\u0005\\\fX\u001fP\u001d\\KP\u0005I\u001eMKU\u000eW\fM\u0003\u0018")
         );
      }

      int l = this.spr_u257C_/* $VF was: spr╼ */();
      int i1;
      if ((i1 = this.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(j)) > 0 && k + i1 > abyte1.length) {
         throw new sprjkd(sprppx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cS\u0007V\u0006RSD\u0006@\u0015C\u0001\u0006\u0007I\u001c\u0006\u0000N\u001cT\u0007"));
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
}
