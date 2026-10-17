package com.spire.presentation.packages;

/** @deprecated */
public class sprrid extends sprxdd {
   public sprrid(sprff sprff) {
      this.spr_u203C_ = sprff;
      byte[] abyte = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u201D_ = 0;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprjkd, IllegalStateException, sprpjd {
      int j = this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */();
      int k = 0;
      sprrid sprridx;
      if (this.spr_u2018_) {
         if (this.spr_u201D_ == j) {
            if (i + 2 * j > abyte.length) {
               throw new sprjkd(sprdqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("}xf}gy2ogkth`-fb}-ae}\u007ff"));
            }

            k = this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2031_, 0, abyte, i);
            this.spr_u201D_ = 0;
         }

         byte b0 = (byte)(j - this.spr_u201D_);

         for (sprrid sprridx__local30_22 = this; sprridx__local30_22.spr_u201D_ < j; this.spr_u201D_++) {
            sprridx__local30_22 = this;
            this.spr_u2031_[this.spr_u201D_] = b0;
         }

         k += this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2031_, 0, abyte, i + k);
         sprridx = this;
      } else {
         if (this.spr_u201D_ != j) {
            throw new sprjkd(sprfvd.spr_u2156__u201C_/* $VF was: spr⅖“ */(".o1zbl.a!ebg,m-c2b'z'.+`bj'm0w2z+a,"));
         }

         k = this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2031_, 0, this.spr_u2031_, 0);
         this.spr_u201D_ = 0;
         int l;
         if ((l = this.spr_u2031_[j - 1] & 255) < 0 || l > j) {
            throw new sprpjd(sprdqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("blv-pa}ny-qb`\u007fg}fhv"));
         }

         k -= l;
         sprridx = this;
         System.arraycopy(this.spr_u2031_, 0, abyte, i, k);
      }

      sprridx.spr_u2504_/* $VF was: spr┄ */();
      return k;
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprjkd, IllegalStateException {
      if (j < 0) {
         throw new IllegalArgumentException(sprfvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001o,)6.*o4kbob`'i#z+x'.+`2{6..k,i6fc"));
      }

      int l = this.spr_u257C_/* $VF was: spr╼ */();
      int i1;
      if ((i1 = this.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(j)) > 0 && k + i1 > abyte1.length) {
         throw new sprjkd(sprdqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("}xf}gy2ogkth`-fb}-ae}\u007ff"));
      }

      int j1 = 0;
      int k1 = this.spr_u2031_.length - this.spr_u201D_;
      if (j > k1) {
         System.arraycopy(abyte, i, this.spr_u2031_, this.spr_u201D_, k1);
         j1 += this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2031_, 0, abyte1, k);
         this.spr_u201D_ = 0;
         j -= k1;
         i += k1;

         for (int l1 = j; l1 > this.spr_u2031_.length; l1 = j) {
            j1 += this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(abyte, i, abyte1, k + j1);
            j -= l;
            i += l;
         }
      }

      System.arraycopy(abyte, i, this.spr_u2031_, this.spr_u201D_, j);
      this.spr_u201D_ += j;
      return j1;
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      int j;
      int k;
      return (k = (j = i + this.spr_u201D_) % this.spr_u2031_.length) == 0 ? j - this.spr_u2031_.length : j - k;
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      int j;
      int k;
      if ((k = (j = i + this.spr_u201D_) % this.spr_u2031_.length) == 0) {
         return this.spr_u2018_ ? j + this.spr_u2031_.length : j;
      } else {
         return j - k + this.spr_u2031_.length;
      }
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprjkd, IllegalStateException {
      int k = 0;
      if (this.spr_u201D_ == this.spr_u2031_.length) {
         k = this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2031_, 0, abyte, j);
         this.spr_u201D_ = 0;
      }

      this.spr_u2031_[this.spr_u201D_++] = (byte)i;
      return k;
   }
}
