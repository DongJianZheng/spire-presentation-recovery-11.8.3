package com.spire.presentation.packages;

public class sprrxk extends sprirk {
   private int spr_u2031_;

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprddl, IllegalStateException {
      if (j < 0) {
         throw new IllegalArgumentException(
            spryio.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "0B\u001d\u0004\u0007\u0003\u001bB\u0005FSBSM\u0016D\u0012W\u001aU\u0016\u0003\u001aM\u0003V\u0007\u0003\u001fF\u001dD\u0007KR"
            )
         );
      }

      int l = this.spr_u257C_/* $VF was: spr╼ */();
      int i1;
      if ((i1 = this.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(j)) > 0 && k + i1 > abyte1.length) {
         throw new sprwjl(sprquq.spr_u2156__u201C_/* $VF was: spr⅖“ */("tiolnh;~nz}yi<ost<httno"));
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
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      return i + this.spr_u2020_;
   }

   public sprrxk(sprmr sprmr) {
      if (!(sprmr instanceof sprbwk) && !(sprmr instanceof spretk)) {
         this.spr_u203C_ = sprmr;
         this.spr_u2031_ = sprmr.spr_u257C_/* $VF was: spr╼ */();
         byte[] abyte = new byte[this.spr_u2031_ * 2];
         boolean flag = true;
         this.spr_u2018_ = abyte;
         this.spr_u2020_ = 0;
      } else {
         throw new IllegalArgumentException(
            spryio.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "`\u0007P1O\u001c@\u0018`\u001aS\u001bF\u0001\u0003\u0010B\u001d\u0003\u001cM\u001fZSB\u0010@\u0016S\u0007\u00036`1\u000fSL\u0001\u00030a0\u0003\u0010J\u0003K\u0016Q\u0000"
            )
         );
      }
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      int j;
      int k;
      return (k = (j = i + this.spr_u2020_) % this.spr_u2018_.length) == 0 ? j - this.spr_u2018_.length : j - k;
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
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprddl, IllegalStateException, sprull {
      if (this.spr_u2020_ + i > abyte.length) {
         throw new sprwjl(sprquq.spr_u2156__u201C_/* $VF was: spr⅖“ */("tiolnh;~nz}yi<os;ov}wp;uu<\u007fs]uu}w"));
      }

      int j = this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */();
      int k = this.spr_u2020_ - j;
      byte[] abyte5 = new byte[j];
      boolean flag = true;
      byte[] abyte1 = abyte5;
      sprrxk sprrxk;
      if (this.spr_u201C_) {
         this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, abyte1, 0);
         if (this.spr_u2020_ < j) {
            throw new sprddl(
               spryio.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "M\u0016F\u0017\u0003\u0012WSO\u0016B\u0000WSL\u001dFSA\u001fL\u0010HSL\u0015\u0003\u001aM\u0003V\u0007\u0003\u0015L\u0001\u00030w "
               )
            );
         }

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
         sprrxk = this;
      } else {
         byte[] abyte4 = new byte[j];
         byte b1 = 1;
         byte[] abyte2 = abyte4;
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

         sprrxk = this;
         System.arraycopy(this.spr_u2018_, j, abyte1, 0, k);
         this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(abyte1, 0, abyte, i);
         System.arraycopy(abyte2, 0, abyte, i + j, k);
      }

      int i2 = sprrxk.spr_u2020_;
      this.spr_u2504_/* $VF was: spr┄ */();
      return i2;
   }
}
