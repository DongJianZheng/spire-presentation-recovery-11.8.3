package com.spire.presentation.packages;

public class sprwld implements spruc {
   public int spr_u00AE_;
   public long spr_u00A9_;
   public long spr_u2019_;
   public int spr_u00B6_;
   public long spr_u201C_;
   public long spr_u2018_;
   public long spr_u2020_;
   public long spr_u2026_;
   public final int spr_u203C_;
   public long spr_u201D_ = 0L;
   public final int spr_u2031_;

   @Override
   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) throws IllegalArgumentException {
      if (!(sprt instanceof sprnld)) {
         throw new IllegalArgumentException(sprukaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("oc)a)~;4h~=`<3*vhr&3!};g)}+vh|.3\u0003v1C)a)~-g-a"));
      }

      byte[] abyte;
      if ((abyte = ((sprnld)sprt).spr_u2447_/* $VF was: spr⑇ */()).length != 16) {
         throw new IllegalArgumentException(sprklg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bb]`]\u007fO5\u001c\u007fIaH2^w\u001cs\u001c#\u000e*\u0011pUf\u001cyYk"));
      }

      this.spr_u201C_ = sprtsa.spr_u253E__u201D_/* $VF was: spr┾” */(abyte, 0);
      this.spr_u2019_ = sprtsa.spr_u253E__u201D_/* $VF was: spr┾” */(abyte, 8);
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   public static long spr_u2449__uFE3C_/* $VF was: spr⑉︼ */(long i, int j) {
      return i << j | i >>> -j;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprjkd, IllegalStateException {
      sprtsa.spr_u233E__u2021_/* $VF was: spr⌾‡ */(this.spr_u253F__u2046_/* $VF was: spr┿⁆ */(), abyte, i);
      return 8;
   }

   public sprwld() {
      this.spr_u00AE_ = 0;
      this.spr_u00B6_ = 0;
      this.spr_u203C_ = 2;
      this.spr_u2031_ = 4;
   }

   public void spr_u2513__uFE3C_/* $VF was: spr┓︼ */(int i) {
      long j = this.spr_u2020_;
      long k = this.spr_u2026_;
      long l = this.spr_u00A9_;
      long i1 = this.spr_u2018_;

      int j1;
      for (int i2 = j1 = 0; i2 < i; i2 = j1) {
         long k1 = j + k;
         l += i1;
         k = spr_u2449__uFE3C_/* $VF was: spr⑉︼ */(k, 13);
         i1 = spr_u2449__uFE3C_/* $VF was: spr⑉︼ */(i1, 16);
         k ^= k1;
         i1 ^= l;
         long l1 = spr_u2449__uFE3C_/* $VF was: spr⑉︼ */(k1, 32);
         l += k;
         j = l1 + i1;
         k = spr_u2449__uFE3C_/* $VF was: spr⑉︼ */(k, 17);
         i1 = spr_u2449__uFE3C_/* $VF was: spr⑉︼ */(i1, 21);
         k ^= l;
         i1 ^= j;
         j1++;
         l = spr_u2449__uFE3C_/* $VF was: spr⑉︼ */(l, 32);
      }

      this.spr_u2020_ = j;
      this.spr_u2026_ = k;
      this.spr_u00A9_ = l;
      this.spr_u2018_ = i1;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) throws IllegalStateException {
      this.spr_u201D_ >>>= 8;
      this.spr_u201D_ |= (i & 255L) << 56;
      if (++this.spr_u00AE_ == 8) {
         this.spr_u252A__uFE3C_/* $VF was: spr┪︼ */();
         this.spr_u00AE_ = 0;
      }
   }

   public void spr_u252A__uFE3C_/* $VF was: spr┪︼ */() {
      this.spr_u00B6_++;
      this.spr_u2018_ = this.spr_u2018_ ^ this.spr_u201D_;
      this.spr_u2513__uFE3C_/* $VF was: spr┓︼ */(this.spr_u203C_);
      this.spr_u2020_ = this.spr_u2020_ ^ this.spr_u201D_;
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) throws sprjkd, IllegalStateException {
      int k = 0;
      int l = j & -8;
      if (this.spr_u00AE_ == 0) {
         for (int l1 = k; l1 < l; l1 = k) {
            int i3 = i + k;
            k += 8;
            this.spr_u201D_ = sprtsa.spr_u253E__u201D_/* $VF was: spr┾” */(abyte, i3);
            this.spr_u252A__uFE3C_/* $VF was: spr┪︼ */();
         }

         for (int i2 = k; i2 < j; i2 = k) {
            this.spr_u201D_ >>>= 8;
            long l2 = abyte[i + k] & 255L;
            k++;
            this.spr_u201D_ |= l2 << 56;
         }

         this.spr_u00AE_ = j - l;
      } else {
         int i1 = this.spr_u00AE_ << 3;

         for (int j2 = k; j2 < l; j2 = k) {
            long j1;
            long k2 = j1 = sprtsa.spr_u253E__u201D_/* $VF was: spr┾” */(abyte, i + k);
            long j3 = j1 << i1 | this.spr_u201D_ >>> -i1;
            k += 8;
            this.spr_u201D_ = j3;
            this.spr_u252A__uFE3C_/* $VF was: spr┪︼ */();
            this.spr_u201D_ = k2;
         }

         for (int k1 = k; k1 < j; k1 = ++k) {
            this.spr_u201D_ >>>= 8;
            this.spr_u201D_ = this.spr_u201D_ | (abyte[i + k] & 255L) << 56;
            if (++this.spr_u00AE_ == 8) {
               this.spr_u252A__uFE3C_/* $VF was: spr┪︼ */();
               this.spr_u00AE_ = 0;
            }
         }
      }
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, sprukaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bz8[)` >")).append(this.spr_u203C_).append("-").append(this.spr_u2031_).toString();
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return 8;
   }

   public sprwld(int i, int j) {
      this.spr_u00AE_ = 0;
      this.spr_u00B6_ = 0;
      this.spr_u203C_ = i;
      this.spr_u2031_ = j;
   }

   public long spr_u253F__u2046_/* $VF was: spr┿⁆ */() throws sprjkd, IllegalStateException {
      this.spr_u201D_ = this.spr_u201D_ >>> (7 - this.spr_u00AE_ << 3);
      this.spr_u201D_ >>>= 8;
      this.spr_u201D_ = this.spr_u201D_ | ((this.spr_u00B6_ << 3) + this.spr_u00AE_ & 255L) << 56;
      this.spr_u252A__uFE3C_/* $VF was: spr┪︼ */();
      this.spr_u00A9_ ^= 255L;
      this.spr_u2513__uFE3C_/* $VF was: spr┓︼ */(this.spr_u2031_);
      long i = this.spr_u2020_ ^ this.spr_u2026_ ^ this.spr_u00A9_ ^ this.spr_u2018_;
      this.spr_u2504_/* $VF was: spr┄ */();
      return i;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2020_ = this.spr_u201C_ ^ 8317987319222330741L;
      this.spr_u2026_ = this.spr_u2019_ ^ 7237128888997146477L;
      this.spr_u00A9_ = this.spr_u201C_ ^ 7816392313619706465L;
      this.spr_u2018_ = this.spr_u2019_ ^ 8387220255154660723L;
      this.spr_u201D_ = 0L;
      this.spr_u00AE_ = 0;
      this.spr_u00B6_ = 0;
   }
}
