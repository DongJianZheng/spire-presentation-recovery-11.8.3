package com.spire.presentation.packages;

public class sprbrk extends sprirk {
   public static final int spr_u2018_ = 3;
   private final int spr_u2026_;
   private final int spr_u203C_;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 1;

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      return i + this.spr_u2020_;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprddl, IllegalStateException, sprull {
      if (this.spr_u2020_ + i > abyte.length) {
         throw new sprwjl(
            sprdiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0007\u0006\u001c\u0003\u001d\u0007H\u0011\u001d\u0015\u000e\u0016\u001aS\u001c\u001cH\u0000\u0005\u0012\u0004\u001fH\u001a\u0006S\f\u001c.\u001a\u0006\u0012\u0004"
            )
         );
      }

      sprbrk sprbrk;
      label85: {
         int j = super.spr_u203C_.spr_u257C_/* $VF was: spr╼ */();
         int k = this.spr_u2020_ - j;
         byte[] abyte6 = new byte[j];
         boolean flag1 = true;
         byte[] abyte1 = abyte6;
         if (this.spr_u201C_) {
            if (this.spr_u2020_ < j) {
               throw new sprddl(
                  sprttc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0006/\r.H+\u001cj\u0004/\t9\u001cj\u0007$\rj\n&\u0007)\u0003j\u0007,H#\u0006:\u001d>H,\u00078H\u0004!\u0019<\t<\u0019"
                  )
               );
            }

            if (this.spr_u2020_ <= j) {
               sprbrk = this;
               super.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(super.spr_u2018_, 0, abyte1, 0);
               System.arraycopy(abyte1, 0, abyte, i, j);
               break label85;
            }

            byte[] abyte5 = new byte[j];
            boolean flag = true;
            byte[] abyte2 = abyte5;
            if (this.spr_u203C_ != 2 && this.spr_u203C_ != 3) {
               System.arraycopy(super.spr_u2018_, 0, abyte1, 0, j);
               super.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(abyte1, 0, abyte1, 0);
               System.arraycopy(abyte1, 0, abyte, i, k);
               System.arraycopy(super.spr_u2018_, this.spr_u2020_ - k, abyte2, 0, k);
               super.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(abyte2, 0, abyte2, 0);
               System.arraycopy(abyte2, 0, abyte, i + k, j);
            } else {
               super.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(super.spr_u2018_, 0, abyte1, 0);
               System.arraycopy(super.spr_u2018_, j, abyte2, 0, k);
               super.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(abyte2, 0, abyte2, 0);
               if (this.spr_u203C_ == 2 && k == j) {
                  System.arraycopy(abyte1, 0, abyte, i, j);
                  System.arraycopy(abyte2, 0, abyte, i + j, k);
               } else {
                  System.arraycopy(abyte2, 0, abyte, i, j);
                  System.arraycopy(abyte1, 0, abyte, i + j, k);
               }
            }
         } else {
            if (this.spr_u2020_ < j) {
               throw new sprddl(
                  sprdiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u001d\r\u0016\fS\t\u0007H\u001f\r\u0012\u001b\u0007H\u001c\u0006\u0016H\u0011\u0004\u001c\u000b\u0018H\u001c\u000eS\u0001\u001d\u0018\u0006\u001cS\u000e\u001c\u001aS+';"
                  )
               );
            }

            byte[] abyte4 = new byte[j];
            byte b0 = 1;
            byte[] abyte3 = abyte4;
            if (this.spr_u2020_ > j) {
               if (this.spr_u203C_ == 3 || this.spr_u203C_ == 2 && (super.spr_u2018_.length - this.spr_u2020_) % j != 0) {
                  int k1;
                  if (super.spr_u203C_ instanceof sprfv) {
                     sprmr sprmrx = ((sprfv)super.spr_u203C_).spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */();
                     k1 = j;
                     sprmrx.spr_u2543_/* $VF was: spr╃ */(super.spr_u2018_, 0, abyte1, 0);
                  } else {
                     super.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(super.spr_u2018_, 0, abyte1, 0);
                     k1 = j;
                  }

                  int i1 = k1;

                  for (int l1 = i1; l1 != this.spr_u2020_; l1 = i1) {
                     int k2 = i1 - j;
                     b0 = (byte)(abyte1[i1 - j] ^ super.spr_u2018_[i1]);
                     i1++;
                     abyte3[k2] = b0;
                  }

                  sprbrk = this;
                  System.arraycopy(super.spr_u2018_, j, abyte1, 0, k);
                  super.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(abyte1, 0, abyte, i);
                  System.arraycopy(abyte3, 0, abyte, i + j, k);
               } else {
                  sprmr sprmr = ((sprfv)super.spr_u203C_).spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */();
                  sprmr.spr_u2543_/* $VF was: spr╃ */(super.spr_u2018_, this.spr_u2020_ - j, abyte3, 0);
                  System.arraycopy(super.spr_u2018_, 0, abyte1, 0, j);
                  if (k != j) {
                     System.arraycopy(abyte3, k, abyte1, k, j - k);
                  }

                  super.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(abyte1, 0, abyte1, 0);
                  System.arraycopy(abyte1, 0, abyte, i, j);
                  int l = 0;

                  for (int j1 = l; j1 != k; j1 = l) {
                     int j2 = l;
                     b0 = (byte)(abyte3[l] ^ super.spr_u2018_[l]);
                     l++;
                     abyte3[j2] = b0;
                  }

                  System.arraycopy(abyte3, 0, abyte, i + j, k);
                  sprbrk = this;
               }
               break label85;
            }

            super.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(super.spr_u2018_, 0, abyte1, 0);
            System.arraycopy(abyte1, 0, abyte, i, j);
         }

         sprbrk = this;
      }

      int i2 = sprbrk.spr_u2020_;
      this.spr_u2504_/* $VF was: spr┄ */();
      return i2;
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprddl, IllegalStateException {
      int k = 0;
      if (this.spr_u2020_ == super.spr_u2018_.length) {
         k = super.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(super.spr_u2018_, 0, abyte, j);
         System.arraycopy(super.spr_u2018_, this.spr_u2026_, super.spr_u2018_, 0, this.spr_u2026_);
         this.spr_u2020_ = this.spr_u2026_;
      }

      super.spr_u2018_[this.spr_u2020_++] = (byte)i;
      return k;
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      int j;
      int k;
      return (k = (j = i + this.spr_u2020_) % super.spr_u2018_.length) == 0 ? j - super.spr_u2018_.length : j - k;
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprddl, IllegalStateException {
      if (j < 0) {
         throw new IllegalArgumentException(
            sprttc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\t$O>H\"\t<\rj\tj\u0006/\u000f+\u001c#\u001e/H#\u0006:\u001d>H&\r$\u000f>\u0000k")
         );
      }

      int l = this.spr_u257C_/* $VF was: spr╼ */();
      int i1;
      if ((i1 = this.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(j)) > 0 && k + i1 > abyte1.length) {
         throw new sprwjl(
            sprdiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0007\u0006\u001c\u0003\u001d\u0007H\u0011\u001d\u0015\u000e\u0016\u001aS\u001c\u001c\u0007S\u001b\u001b\u0007\u0001\u001c"
            )
         );
      }

      int j1 = 0;
      int k1 = super.spr_u2018_.length - this.spr_u2020_;
      if (j > k1) {
         System.arraycopy(abyte, i, super.spr_u2018_, this.spr_u2020_, k1);
         j1 += super.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(super.spr_u2018_, 0, abyte1, k);
         System.arraycopy(super.spr_u2018_, l, super.spr_u2018_, 0, l);
         this.spr_u2020_ = l;
         j -= k1;
         i += k1;

         for (int l1 = j; l1 > l; l1 = j) {
            System.arraycopy(abyte, i, super.spr_u2018_, this.spr_u2020_, l);
            j1 += super.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(super.spr_u2018_, 0, abyte1, k + j1);
            System.arraycopy(super.spr_u2018_, l, super.spr_u2018_, 0, l);
            j -= l;
            i += l;
         }
      }

      System.arraycopy(abyte, i, super.spr_u2018_, this.spr_u2020_, j);
      this.spr_u2020_ += j;
      return j1;
   }

   public sprbrk(int i, sprmr sprmr) {
      this.spr_u203C_ = i;
      super.spr_u203C_ = sprhqk.spr_u253E__u2447_/* $VF was: spr┾⑇ */(sprmr);
      this.spr_u2026_ = sprmr.spr_u257C_/* $VF was: spr╼ */();
      byte[] abyte = new byte[this.spr_u2026_ * 2];
      boolean flag = true;
      super.spr_u2018_ = abyte;
      this.spr_u2020_ = 0;
   }
}
