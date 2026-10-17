package com.spire.presentation.packages;

public class sprubda extends sprxdd {
   private final int spr_u2031_;

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      int j;
      int k;
      return (k = (j = i + this.spr_u201D_) % super.spr_u2031_.length) == 0 ? j - super.spr_u2031_.length : j - k;
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      return i + this.spr_u201D_;
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      if (j < 0) {
         throw new sprquha(
            sprycga.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u007f\u0014RRHUT\u0014J\u0010\u001c\u0014\u001c\u001bY\u0012]\u0001U\u0003YUU\u001bL\u0000HUS\u0000H9Y\u001b[\u0001TT"
            )
         );
      }

      int l = this.spr_u257C_/* $VF was: spr╼ */();
      int i1;
      if ((i1 = this.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(j)) > 0 && k + i1 > abyte1.length) {
         throw new sprjkd(sprwdga.spr_u2156__u201C_/* $VF was: spr⅖“ */("M;V>W:\u0002,W(D+PnV!MnQ&M<V"));
      }

      int j1 = 0;
      int k1 = super.spr_u2031_.length - this.spr_u201D_;
      if (j > k1) {
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(super.spr_u2031_), this.spr_u201D_, k1);
         j1 += this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(super.spr_u2031_, 0, abyte1, k);
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(super.spr_u2031_), l, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(super.spr_u2031_), 0, l);
         this.spr_u201D_ = l;
         j -= k1;
         i += k1;

         for (int l1 = j; l1 > l; l1 = j) {
            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(super.spr_u2031_), this.spr_u201D_, l);
            j1 += this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(super.spr_u2031_, 0, abyte1, k + j1);
            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(super.spr_u2031_), l, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(super.spr_u2031_), 0, l);
            j -= l;
            i += l;
         }
      }

      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(super.spr_u2031_), this.spr_u201D_, j);
      this.spr_u201D_ += j;
      return j1;
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) {
      int k = 0;
      if (this.spr_u201D_ == super.spr_u2031_.length) {
         spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((k = this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(super.spr_u2031_, 0, abyte, j)) == this.spr_u2031_);
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(super.spr_u2031_), this.spr_u2031_, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(super.spr_u2031_), 0, this.spr_u2031_
         );
         this.spr_u201D_ = this.spr_u2031_;
      }

      super.spr_u2031_[this.spr_u201D_++] = (byte)i;
      return k;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      if (this.spr_u201D_ + i > abyte.length) {
         throw new sprjkd(
            sprycga.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u0000H\u0005I\u0001\u001c\u0017I\u0013Z\u0010NUH\u001aSUO\u0018]\u0019PUU\u001b\u001c\u0011S3U\u001b]\u0019")
         );
      }

      int j = this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */();
      int k = this.spr_u201D_ - j;
      byte[] abyte5 = new byte[j];
      boolean flag = true;
      byte[] abyte1 = abyte5;
      sprubda sprubda;
      if (this.spr_u2018_) {
         this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(super.spr_u2031_, 0, abyte1, 0);
         if (this.spr_u201D_ < j) {
            throw new sprjkd(sprwdga.spr_u2156__u201C_/* $VF was: spr⅖“ */(" G+FnC:\u0002\"G/Q:\u0002!L+\u0002,N!A%\u0002!DnK R;VnD!Pna\u001aq"));
         }

         int l;
         for (int i3 = l = this.spr_u201D_; i3 != super.spr_u2031_.length; i3 = l) {
            int i2 = l;
            byte b2 = abyte1[l - j];
            l++;
            super.spr_u2031_[i2] = b2;
         }

         for (int j1 = l = j; j1 != this.spr_u201D_; j1 = l) {
            byte[] abyte3 = super.spr_u2031_;
            int l2 = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(super.spr_u2031_[l], 6);
            int j2 = l;
            byte b0 = (byte)(l2 ^ spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte1[l - j], 6));
            l++;
            abyte3[j2] = b0;
         }

         sprff sprffx = spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(this.spr_u203C_, sprgnd.class) ? ((sprgnd)this.spr_u203C_).spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() : this.spr_u203C_;
         sprubda = this;
         sprffx.spr_u2543_/* $VF was: spr╃ */(super.spr_u2031_, j, abyte, i);
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i + j, k);
      } else {
         byte[] abyte4 = new byte[j];
         byte b1 = 1;
         byte[] abyte2 = abyte4;
         sprff sprff = spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(this.spr_u203C_, sprgnd.class) ? ((sprgnd)this.spr_u203C_).spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() : this.spr_u203C_;
         sprff.spr_u2543_/* $VF was: spr╃ */(super.spr_u2031_, 0, abyte1, 0);
         int i1 = j;

         for (int k1 = i1; k1 != this.spr_u201D_; k1 = i1) {
            int k2 = i1 - j;
            b1 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(
               spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte1[i1 - j], 6) ^ spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(super.spr_u2031_[i1], 6), 9
            );
            i1++;
            abyte2[k2] = b1;
         }

         sprubda = this;
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(super.spr_u2031_), j, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, k);
         this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(abyte1, 0, abyte, i);
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i + j, k);
      }

      int l1 = sprubda.spr_u201D_;
      this.spr_u2504_/* $VF was: spr┄ */();
      return l1;
   }

   public sprubda(sprff sprff) {
      if (!spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprff, spreuca.class) && !spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprff, sprfada.class)) {
         this.spr_u203C_ = sprff;
         this.spr_u2031_ = sprff.spr_u257C_/* $VF was: spr╼ */();
         byte[] abyte = new byte[this.spr_u2031_ * 2];
         boolean flag = true;
         super.spr_u2031_ = abyte;
         this.spr_u201D_ = 0;
      } else {
         throw new sprquha(
            sprycga.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u007f\u0001O7P\u001a_\u001e\u007f\u001cL\u001dY\u0007\u001c\u0016]\u001b\u001c\u001aR\u0019EU]\u0016_\u0010L\u0001\u001c0\u007f7\u0010US\u0007\u001c6~6\u001c\u0016U\u0005T\u0010N\u0006"
            )
         );
      }
   }
}
