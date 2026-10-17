package com.spire.presentation.packages;

public class sprxdd {
   public boolean spr_u2018_;
   public boolean spr_u2020_;
   public boolean spr_u2026_;
   public sprff spr_u203C_;
   public int spr_u201D_;
   public byte[] spr_u2031_;

   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      return i + this.spr_u201D_;
   }

   public sprxdd() {
   }

   public sprxdd(sprff sprff) {
      this.spr_u203C_ = sprff;
      byte[] abyte = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u201D_ = 0;
      String s;
      int i;
      this.spr_u2026_ = (i = (s = sprff.spr_u2589_/* $VF was: spr▉ */()).indexOf(47) + 1) > 0 && s.startsWith(spronb.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\"s"), i);
      if (!this.spr_u2026_ && !(sprff instanceof sprqk)) {
         this.spr_u2020_ = i > 0 && s.startsWith(sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */(">d\u0014z!S!"), i);
      } else {
         this.spr_u2020_ = true;
      }
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      int i;
      for (int j = i = 0; j < this.spr_u2031_.length; j = i) {
         this.spr_u2031_[i++] = 0;
      }

      this.spr_u201D_ = 0;
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprff spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u203C_;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprjkd, IllegalStateException, sprpjd {
      int k;
      try {
         int j = 0;
         if (i + this.spr_u201D_ > abyte.length) {
            throw new spreid(spronb.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0010W\u0015V\u0011\u0003\u0007V\u0003E\u0000QEW\nLEP\rL\u0017WEE\nQEG\ne\fM\u0004OM\n"));
         }

         if (this.spr_u201D_ != 0) {
            if (!this.spr_u2020_) {
               throw new sprjkd(sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015u\u0005uQz\u001e`Qv\u001d{\u0012\u007fQg\u0018n\u00144\u0010x\u0018s\u001fq\u0015"));
            }

            this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2031_, 0, this.spr_u2031_, 0);
            j = this.spr_u201D_;
            this.spr_u201D_ = 0;
            System.arraycopy(this.spr_u2031_, 0, abyte, i, j);
         }

         k = j;
      } catch (Throwable throwable) {
         this.spr_u2504_/* $VF was: spr┄ */();
         throw throwable;
      }

      this.spr_u2504_/* $VF was: spr┄ */();
      return k;
   }

   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */();
   }

   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) throws IllegalArgumentException {
      this.spr_u2018_ = (boolean)i;
      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
   }

   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprjkd, IllegalStateException {
      int k = 0;
      this.spr_u2031_[this.spr_u201D_++] = (byte)i;
      if (this.spr_u201D_ == this.spr_u2031_.length) {
         k = this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2031_, 0, abyte, j);
         this.spr_u201D_ = 0;
      }

      return k;
   }

   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      int j = i + this.spr_u201D_;
      int k;
      int l;
      if (this.spr_u2026_) {
         k = j % this.spr_u2031_.length - (this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */() + 2);
         l = j;
      } else {
         k = j % this.spr_u2031_.length;
         l = j;
      }

      return l - k;
   }

   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprjkd, IllegalStateException {
      if (j < 0) {
         throw new IllegalArgumentException(
            spronb.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u0004MBWEK\u0004U\u0000\u0003\u0004\u0003\u000bF\u0002B\u0011J\u0013FEJ\u000bS\u0010WEO\u0000M\u0002W\r\u0002")
         );
      }

      int l = this.spr_u257C_/* $VF was: spr╼ */();
      int i1;
      if ((i1 = this.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(j)) > 0 && k + i1 > abyte1.length) {
         throw new spreid(sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ea\u0005d\u0004`Qv\u0004r\u0017q\u00034\u0005{\u001e4\u0002|\u001ef\u0005"));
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
      if (this.spr_u201D_ == this.spr_u2031_.length) {
         j1 += this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2031_, 0, abyte1, k + j1);
         this.spr_u201D_ = 0;
      }

      return j1;
   }
}
