package com.spire.presentation.packages;

public class sprgrk extends sprirk {
   public sprcs spr_u2031_;

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      int j;
      int k;
      return (k = (j = i + this.spr_u2020_) % this.spr_u2018_.length) == 0 ? Math.max(0, j - this.spr_u2018_.length) : j - k;
   }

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

   public sprgrk(sprmr sprmr, sprcs sprcs) {
      this.spr_u203C_ = sprmr;
      this.spr_u2031_ = sprcs;
      byte[] abyte = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u2018_ = abyte;
      this.spr_u2020_ = 0;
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
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      this.spr_u201C_ = (boolean)i;
      this.spr_u2504_/* $VF was: spr┄ */();
      if (sprbj instanceof sprbgk) {
         sprbgk sprbgk = (sprbgk)sprbj;
         this.spr_u2031_.spr_u2578_/* $VF was: spr╸ */(sprbgk.spr_u257D__u2046_/* $VF was: spr╽⁆ */());
         this.spr_u203C_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprbgk.spr_u25D1_/* $VF was: spr◑ */());
      } else {
         this.spr_u2031_.spr_u2578_/* $VF was: spr╸ */(null);
         this.spr_u203C_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprbj);
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprddl, IllegalStateException, sprull {
      int j = this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */();
      int k = 0;
      if (this.spr_u201C_) {
         if (this.spr_u2020_ == j) {
            if (i + 2 * j > abyte.length) {
               this.spr_u2504_/* $VF was: spr┄ */();
               throw new sprwjl(sprpug.spr_u2156__u201C_/* $VF was: spr⅖“ */("wMlHmL8Zm^~]j\u0018lWw\u0018kPwJl"));
            }

            k = this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, abyte, i);
            this.spr_u2020_ = 0;
         }

         this.spr_u2031_.spr_u253B__uFEFF__u2014_/* $VF was: spr┻﻿— */(this.spr_u2018_, this.spr_u2020_);
         k += this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, abyte, i + k);
         this.spr_u2504_/* $VF was: spr┄ */();
         return k;
      } else if (this.spr_u2020_ == j) {
         k = this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, this.spr_u2018_, 0);
         this.spr_u2020_ = 0;
         int l = k;

         try {
            k = l - this.spr_u2031_.spr_u2581_/* $VF was: spr▁ */(this.spr_u2018_);
            System.arraycopy(this.spr_u2018_, 0, abyte, i, k);
         } catch (Throwable throwable) {
            this.spr_u2504_/* $VF was: spr┄ */();
            throw throwable;
         }

         this.spr_u2504_/* $VF was: spr┄ */();
         return k;
      } else {
         this.spr_u2504_/* $VF was: spr┄ */();
         throw new sprddl(
            sprndo.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u0007R\u0012\u0001\u0004M\tB\r\u0001\u000fO\u0005N\u000bQ\nD\u0012DFH\b\u0001\u0002D\u0005S\u001fQ\u0012H\tO")
         );
      }
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprddl, IllegalStateException {
      if (j < 0) {
         throw new IllegalArgumentException(sprpug.spr_u2156__u201C_/* $VF was: spr⅖“ */("[Yv\u001fl\u0018pYn]8Y8V}_yLqN}\u0018qVhMl\u0018t]v_lP9"));
      }

      int l = this.spr_u257C_/* $VF was: spr╼ */();
      int i1;
      if ((i1 = this.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(j)) > 0 && k + i1 > abyte1.length) {
         throw new sprwjl(sprndo.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0013U\u0016T\u0012\u0001\u0004T\u0000G\u0003SFU\tNFR\u000eN\u0014U"));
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

   public sprgrk(sprmr sprmr) {
      this(sprmr, new sprxyk());
   }
}
