package com.spire.presentation.packages;

/** @deprecated */
public class sprawk extends sprirk {
   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprddl, IllegalStateException {
      int k = 0;
      if (this.spr_u2020_ == this.spr_u2018_.length) {
         k = this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, abyte, j);
         this.spr_u2020_ = 0;
      }

      this.spr_u2018_[this.spr_u2020_++] = (byte)i;
      return k;
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprddl, IllegalStateException {
      if (j < 0) {
         throw new IllegalArgumentException(
            sprzpj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "+[\u0006\u001d\u001c\u001a\u0000[\u001e_H[HT\r]\tN\u0001L\r\u001a\u0001T\u0018O\u001c\u001a\u0004_\u0006]\u001cRI"
            )
         );
      }

      int l = this.spr_u257C_/* $VF was: spr╼ */();
      int i1;
      if ((i1 = this.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(j)) > 0 && k + i1 > abyte1.length) {
         throw new sprwjl(sprcjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0017W\u0012V\u0016\u0003\u0000V\u0004E\u0007QBW\rLBP\nL\u0010W"));
      }

      int j1 = 0;
      int k1 = this.spr_u2018_.length - this.spr_u2020_;
      if (j > k1) {
         System.arraycopy(abyte, i, this.spr_u2018_, this.spr_u2020_, k1);
         j1 += this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, abyte1, k);
         this.spr_u2020_ = 0;
         j -= k1;
         i += k1;

         for (int l1 = j; l1 > this.spr_u2018_.length; l1 = j) {
            j1 += this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(abyte, i, abyte1, k + j1);
            j -= l;
            i += l;
         }
      }

      System.arraycopy(abyte, i, this.spr_u2018_, this.spr_u2020_, j);
      this.spr_u2020_ += j;
      return j1;
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      int j;
      int k;
      if ((k = (j = i + this.spr_u2020_) % this.spr_u2018_.length) == 0) {
         return this.spr_u201C_ ? j + this.spr_u2018_.length : j;
      } else {
         return j - k + this.spr_u2018_.length;
      }
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      int j;
      int k;
      return (k = (j = i + this.spr_u2020_) % this.spr_u2018_.length) == 0 ? j - this.spr_u2018_.length : j - k;
   }

   public sprawk(sprmr sprmr) {
      this.spr_u203C_ = sprmr;
      byte[] abyte = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u2018_ = abyte;
      this.spr_u2020_ = 0;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprddl, IllegalStateException, sprull {
      int j = this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */();
      int k = 0;
      sprawk sprawkx;
      if (this.spr_u201C_) {
         if (this.spr_u2020_ == j) {
            if (i + 2 * j > abyte.length) {
               throw new sprwjl(sprzpj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007O\u001cJ\u001dNHX\u001d\\\u000e_\u001a\u001a\u001cU\u0007\u001a\u001bR\u0007H\u001c"));
            }

            k = this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, abyte, i);
            this.spr_u2020_ = 0;
         }

         byte b0 = (byte)(j - this.spr_u2020_);

         for (sprawk sprawkx__local97_22 = this; sprawkx__local97_22.spr_u2020_ < j; this.spr_u2020_++) {
            sprawkx__local97_22 = this;
            this.spr_u2018_[this.spr_u2020_] = b0;
         }

         k += this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, abyte, i + k);
         sprawkx = this;
      } else {
         if (this.spr_u2020_ != j) {
            throw new sprddl(
               sprcjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "O\u0003P\u0016\u0003\u0000O\r@\t\u0003\u000bM\u0001L\u000fS\u000eF\u0016FBJ\f\u0003\u0006F\u0001Q\u001bS\u0016J\rM"
               )
            );
         }

         k = this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, this.spr_u2018_, 0);
         this.spr_u2020_ = 0;
         int l;
         if ((l = this.spr_u2018_[j - 1] & 255) > j) {
            throw new sprull(sprzpj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018[\f\u001a\nV\u0007Y\u0003\u001a\u000bU\u001aH\u001dJ\u001c_\f"));
         }

         k -= l;
         sprawkx = this;
         System.arraycopy(this.spr_u2018_, 0, abyte, i, k);
      }

      sprawkx.spr_u2504_/* $VF was: spr┄ */();
      return k;
   }
}
