package com.spire.presentation.packages;

@sprtea
public class sprirk {
   public boolean spr_u201C_;
   public byte[] spr_u2018_;
   public int spr_u2020_;
   public boolean spr_u2026_;
   public sprmr spr_u203C_;
   public boolean spr_u201D_;
   public sprcw spr_u2031_;

   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprddl, IllegalStateException {
      if (j < 0) {
         throw new IllegalArgumentException(sprtig.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\"kdqcm\"s&%\"%-`$d7l5`cl-u6qci&k$q+$"));
      }

      int l = this.spr_u257C_/* $VF was: spr╼ */();
      int i1;
      if ((i1 = this.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(j)) > 0 && k + i1 > abyte1.length) {
         throw new sprwjl(sprvkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("eG~B\u007fF*P\u007fTlWx\u0012~]e\u0012yZe@~"));
      }

      int j1 = 0;
      int k1 = this.spr_u2018_.length - this.spr_u2020_;
      if (j > k1) {
         System.arraycopy(abyte, i, this.spr_u2018_, this.spr_u2020_, k1);
         j1 += this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, abyte1, k);
         this.spr_u2020_ = 0;
         j -= k1;
         i += k1;
         if (this.spr_u2031_ != null) {
            int l1;
            if ((l1 = j / this.spr_u2031_.spr_u2109__uFEFF__u2014_/* $VF was: spr℉﻿— */()) > 0) {
               j1 += this.spr_u2031_.spr_u215C__u2013_/* $VF was: spr⅜– */(abyte, i, l1, abyte1, k + j1);
               int i2 = l1 * this.spr_u2031_.spr_u2109__uFEFF__u2014_/* $VF was: spr℉﻿— */();
               j -= i2;
               i += i2;
            }
         } else {
            for (int j2 = j; j2 > this.spr_u2018_.length; j2 = j) {
               j1 += this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(abyte, i, abyte1, k + j1);
               j -= l;
               i += l;
            }
         }
      }

      System.arraycopy(abyte, i, this.spr_u2018_, this.spr_u2020_, j);
      this.spr_u2020_ += j;
      if (this.spr_u2020_ == this.spr_u2018_.length) {
         j1 += this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, abyte1, k + j1);
         this.spr_u2020_ = 0;
      }

      return j1;
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      int i;
      for (int j = i = 0; j < this.spr_u2018_.length; j = i) {
         this.spr_u2018_[i++] = 0;
      }

      this.spr_u2020_ = 0;
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprirk() {
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprddl, IllegalStateException, sprull {
      int k;
      try {
         int j = 0;
         if (i + this.spr_u2020_ > abyte.length) {
            throw new sprwjl(sprtig.spr_u2156__u201C_/* $VF was: spr⅖“ */("j6q3p7%!p%c&wcq,jcv+j1qcc,wca,C*k\"ik,"));
         }

         if (this.spr_u2020_ != 0) {
            if (!this.spr_u201D_) {
               throw new sprddl(sprvkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("nS~S*\\eF*Pf]iY*AcHo\u0012k^cUdWn"));
            }

            this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, this.spr_u2018_, 0);
            j = this.spr_u2020_;
            this.spr_u2020_ = 0;
            System.arraycopy(this.spr_u2018_, 0, abyte, i, j);
         }

         k = j;
      } catch (Throwable throwable) {
         this.spr_u2504_/* $VF was: spr┄ */();
         throw throwable;
      }

      this.spr_u2504_/* $VF was: spr┄ */();
      return k;
   }

   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      this.spr_u201C_ = (boolean)i;
      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprbj);
   }

   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      int j = i + this.spr_u2020_;
      int k;
      int l;
      if (this.spr_u2026_) {
         if (this.spr_u201C_) {
            k = j % this.spr_u2018_.length - (this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */() + 2);
            l = j;
         } else {
            k = j % this.spr_u2018_.length;
            l = j;
         }
      } else {
         k = j % this.spr_u2018_.length;
         l = j;
      }

      return l - k;
   }

   public sprmr spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u203C_;
   }

   public sprirk(sprmr sprmr) {
      this.spr_u203C_ = sprmr;
      sprirk sprirk;
      if (sprmr instanceof sprcw) {
         this.spr_u2031_ = (sprcw)sprmr;
         sprirk = this;
         byte[] abyte1 = new byte[this.spr_u2031_.spr_u2109__uFEFF__u2014_/* $VF was: spr℉﻿— */()];
         boolean flag1 = true;
         this.spr_u2018_ = abyte1;
      } else {
         sprirk = this;
         this.spr_u2031_ = null;
         byte[] abyte = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
         boolean flag = true;
         this.spr_u2018_ = abyte;
      }

      sprirk.spr_u2020_ = 0;
      String s = sprmr.spr_u2589_/* $VF was: spr▉ */();
      int i;
      this.spr_u2026_ = (i = s.indexOf(47) + 1) > 0 && s.startsWith(sprtig.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u0004U"), i);
      if (!this.spr_u2026_ && !(sprmr instanceof sprvv)) {
         this.spr_u201D_ = i > 0 && s.startsWith(sprvkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("EBo\\ZuZ"), i);
      } else {
         this.spr_u201D_ = true;
      }
   }

   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      return this.spr_u2026_ && this.spr_u201C_ ? i + this.spr_u2020_ + this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */() + 2 : i + this.spr_u2020_;
   }

   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprddl, IllegalStateException {
      int k = 0;
      this.spr_u2018_[this.spr_u2020_++] = (byte)i;
      if (this.spr_u2020_ == this.spr_u2018_.length) {
         k = this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, abyte, j);
         this.spr_u2020_ = 0;
      }

      return k;
   }

   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */();
   }
}
