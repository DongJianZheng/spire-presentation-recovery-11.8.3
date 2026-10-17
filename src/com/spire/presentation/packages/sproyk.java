package com.spire.presentation.packages;

public class sproyk extends sprirk {
   private int spr_u2031_;

   public sproyk(sprmr sprmr) {
      if (sprmr instanceof sprsrk) {
         throw new IllegalArgumentException(sprccb.spr_u2156__u201C_/* $VF was: spr⅖“ */("F#v\u0015i8f<F>u?`%%4d9%8k;|wd4f2u#%\u0012F\u0015)wj%%\u0014G\u0014%4l'm2w$"));
      }

      this.spr_u203C_ = sprmr;
      this.spr_u2031_ = sprmr.spr_u257C_/* $VF was: spr╼ */();
      byte[] abyte = new byte[this.spr_u2031_ * 2];
      boolean flag = true;
      this.spr_u2018_ = abyte;
      this.spr_u2020_ = 0;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprddl, IllegalStateException, sprull {
      if (this.spr_u2020_ + i > abyte.length) {
         throw new sprwjl(sprkki.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u001a'\u001f&\u001bs\r&\t5\n!O'\u0000s\u001c>\u000e?\u0003s\u0006=O7\u0000\u0015\u0006=\u000e?"));
      }

      int j = this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */();
      int k = this.spr_u2020_ - j;
      byte[] abyte5 = new byte[j];
      boolean flag = true;
      byte[] abyte1 = abyte5;
      sproyk sproyk;
      if (this.spr_u201C_) {
         if (this.spr_u2020_ < j) {
            throw new sprddl(sprccb.spr_u2156__u201C_/* $VF was: spr⅖“ */("k2`3%6qwi2d$qwj9`wg;j4nwj1%>k'p#%1j%%\u0014Q\u0004"));
         }

         this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, abyte1, 0);
         if (this.spr_u2020_ > j) {
            int l;
            for (int i3 = l = this.spr_u2020_; i3 != this.spr_u2018_.length; i3 = l) {
               int j2 = l;
               byte b2 = abyte1[l - j];
               l++;
               this.spr_u2018_[j2] = b2;
            }

            for (int j1 = l = j; j1 != this.spr_u2020_; j1 = l) {
               int k2 = l;
               byte b0 = (byte)(this.spr_u2018_[l] ^ abyte1[l - j]);
               l++;
               this.spr_u2018_[k2] = b0;
            }

            byte[] abyte3;
            if (this.spr_u203C_ instanceof sprhqk) {
               sprmr sprmr = ((sprhqk)this.spr_u203C_).spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */();
               abyte3 = abyte1;
               sprmr.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, j, abyte, i);
            } else {
               this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, j, abyte, i);
               abyte3 = abyte1;
            }

            System.arraycopy(abyte3, 0, abyte, i + j, k);
            sproyk = this;
         } else {
            System.arraycopy(abyte1, 0, abyte, i, j);
            sproyk = this;
         }
      } else {
         if (this.spr_u2020_ < j) {
            throw new sprddl(
               sprkki.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u00016\n7O2\u001bs\u00036\u000e \u001bs\u0000=\ns\r?\u00000\u0004s\u00005O:\u0001#\u001a'O5\u0000!O\u0010;\u0000"
               )
            );
         }

         byte[] abyte4 = new byte[j];
         byte b1 = 1;
         byte[] abyte2 = abyte4;
         if (this.spr_u2020_ > j) {
            int k1;
            if (this.spr_u203C_ instanceof sprhqk) {
               sprmr sprmrx = ((sprhqk)this.spr_u203C_).spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */();
               k1 = j;
               sprmrx.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, abyte1, 0);
            } else {
               this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, abyte1, 0);
               k1 = j;
            }

            int i1 = k1;

            for (int l1 = i1; l1 != this.spr_u2020_; l1 = i1) {
               int l2 = i1 - j;
               b1 = (byte)(abyte1[i1 - j] ^ this.spr_u2018_[i1]);
               i1++;
               abyte2[l2] = b1;
            }

            sproyk = this;
            System.arraycopy(this.spr_u2018_, j, abyte1, 0, k);
            this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(abyte1, 0, abyte, i);
            System.arraycopy(abyte2, 0, abyte, i + j, k);
         } else {
            sproyk = this;
            this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, abyte1, 0);
            System.arraycopy(abyte1, 0, abyte, i, j);
         }
      }

      int i2 = sproyk.spr_u2020_;
      this.spr_u2504_/* $VF was: spr┄ */();
      return i2;
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprddl, IllegalStateException {
      int k = 0;
      if (this.spr_u2020_ == this.spr_u2018_.length) {
         k = this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, abyte, j);
         System.arraycopy(this.spr_u2018_, this.spr_u2031_, this.spr_u2018_, 0, this.spr_u2031_);
         this.spr_u2020_ = this.spr_u2031_;
      }

      this.spr_u2018_[this.spr_u2020_++] = (byte)i;
      return k;
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprddl, IllegalStateException {
      if (j < 0) {
         throw new IllegalArgumentException(sprccb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014d9\"#%?d!`wdwk2b6q>s2%>k'p#%;`9b#mv"));
      }

      int l = this.spr_u257C_/* $VF was: spr╼ */();
      int i1;
      if ((i1 = this.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(j)) > 0 && k + i1 > abyte1.length) {
         throw new sprwjl(sprkki.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u001a'\u001f&\u001bs\r&\t5\n!O'\u0000<O \u0007<\u001d'"));
      }

      int j1 = 0;
      int k1 = this.spr_u2018_.length - this.spr_u2020_;
      if (j > k1) {
         System.arraycopy(abyte, i, this.spr_u2018_, this.spr_u2020_, k1);
         j1 += this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, abyte1, k);
         System.arraycopy(this.spr_u2018_, l, this.spr_u2018_, 0, l);
         this.spr_u2020_ = l;
         j -= k1;
         i += k1;

         for (int l1 = j; l1 > l; l1 = j) {
            System.arraycopy(abyte, i, this.spr_u2018_, this.spr_u2020_, l);
            j1 += this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, abyte1, k + j1);
            System.arraycopy(this.spr_u2018_, l, this.spr_u2018_, 0, l);
            j -= l;
            i += l;
         }
      }

      System.arraycopy(abyte, i, this.spr_u2018_, this.spr_u2020_, j);
      this.spr_u2020_ += j;
      return j1;
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      int j;
      int k;
      return (k = (j = i + this.spr_u2020_) % this.spr_u2018_.length) == 0 ? j - this.spr_u2018_.length : j - k;
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      return i + this.spr_u2020_;
   }
}
