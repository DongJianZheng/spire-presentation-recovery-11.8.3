package com.spire.presentation.packages;

public class sprouk implements spraq {
   public long spr_u00AE_;
   public int spr_u00A9_;
   public final int spr_u2019_;
   public long spr_u00B6_;
   public long spr_u201C_;
   public final int spr_u2018_;
   public long spr_u2020_ = 0L;
   public long spr_u2026_;
   public int spr_u203C_;
   public long spr_u201D_;
   public long spr_u2031_;

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) throws sprddl, IllegalStateException {
      int k = 0;
      int l = j & -8;
      if (this.spr_u00A9_ == 0) {
         for (int l1 = k; l1 < l; l1 = k) {
            int i3 = i + k;
            k += 8;
            this.spr_u2020_ = sprpxe.spr_u253E__u201D_/* $VF was: spr┾” */(abyte, i3);
            this.spr_u252A__uFE3C_/* $VF was: spr┪︼ */();
         }

         for (int i2 = k; i2 < j; i2 = k) {
            this.spr_u2020_ >>>= 8;
            long l2 = abyte[i + k] & 255L;
            k++;
            this.spr_u2020_ |= l2 << 56;
         }

         this.spr_u00A9_ = j - l;
      } else {
         int i1 = this.spr_u00A9_ << 3;

         for (int j2 = k; j2 < l; j2 = k) {
            long j1;
            long k2 = j1 = sprpxe.spr_u253E__u201D_/* $VF was: spr┾” */(abyte, i + k);
            long j3 = j1 << i1 | this.spr_u2020_ >>> -i1;
            k += 8;
            this.spr_u2020_ = j3;
            this.spr_u252A__uFE3C_/* $VF was: spr┪︼ */();
            this.spr_u2020_ = k2;
         }

         for (int k1 = k; k1 < j; k1 = ++k) {
            this.spr_u2020_ >>>= 8;
            this.spr_u2020_ = this.spr_u2020_ | (abyte[i + k] & 255L) << 56;
            if (++this.spr_u00A9_ == 8) {
               this.spr_u252A__uFE3C_/* $VF was: spr┪︼ */();
               this.spr_u00A9_ = 0;
            }
         }
      }
   }

   public long spr_u253F__u2046_/* $VF was: spr┿⁆ */() throws sprddl, IllegalStateException {
      this.spr_u2020_ = this.spr_u2020_ >>> (7 - this.spr_u00A9_ << 3);
      this.spr_u2020_ >>>= 8;
      this.spr_u2020_ = this.spr_u2020_ | ((this.spr_u203C_ << 3) + this.spr_u00A9_ & 255L) << 56;
      this.spr_u252A__uFE3C_/* $VF was: spr┪︼ */();
      this.spr_u2031_ ^= 255L;
      this.spr_u2513__uFE3C_/* $VF was: spr┓︼ */(this.spr_u2019_);
      long i = this.spr_u00AE_ ^ this.spr_u00B6_ ^ this.spr_u2031_ ^ this.spr_u201D_;
      this.spr_u2504_/* $VF was: spr┄ */();
      return i;
   }

   public static long spr_u2449__uFE3C_/* $VF was: spr⑉︼ */(long i, int j) {
      return i << j | i >>> -j;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) throws IllegalStateException {
      this.spr_u2020_ >>>= 8;
      this.spr_u2020_ |= (i & 255L) << 56;
      if (++this.spr_u00A9_ == 8) {
         this.spr_u252A__uFE3C_/* $VF was: spr┪︼ */();
         this.spr_u00A9_ = 0;
      }
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) throws IllegalArgumentException {
      if (!(sprbj instanceof sprtpk)) {
         throw new IllegalArgumentException(sprisga.spr_u2156__u201C_/* $VF was: spr⅖“ */("{H=J=U/\u001f|U)K(\u0018>]|Y2\u00185V/L=V?]|W:\u0018\u0017]%h=J=U9L9J"));
      }

      byte[] abyte;
      if ((abyte = ((sprtpk)sprbj).spr_u2447_/* $VF was: spr⑇ */()).length != 16) {
         throw new IllegalArgumentException(spruir.spr_u2156__u201C_/* $VF was: spr⅖“ */("54s6s)ac2)g7fdp!2%2u |?&{02/w="));
      }

      this.spr_u2026_ = sprpxe.spr_u253E__u201D_/* $VF was: spr┾” */(abyte, 0);
      this.spr_u201C_ = sprpxe.spr_u253E__u201D_/* $VF was: spr┾” */(abyte, 8);
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprddl, IllegalStateException {
      sprpxe.spr_u233E__u2021_/* $VF was: spr⌾‡ */(this.spr_u253F__u2046_/* $VF was: spr┿⁆ */(), abyte, i);
      return 8;
   }

   public sprouk(int i, int j) {
      this.spr_u00A9_ = 0;
      this.spr_u203C_ = 0;
      this.spr_u2018_ = i;
      this.spr_u2019_ = j;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u00AE_ = this.spr_u2026_ ^ 8317987319222330741L;
      this.spr_u00B6_ = this.spr_u201C_ ^ 7237128888997146477L;
      this.spr_u2031_ = this.spr_u2026_ ^ 7816392313619706465L;
      this.spr_u201D_ = this.spr_u201C_ ^ 8387220255154660723L;
      this.spr_u2020_ = 0L;
      this.spr_u00A9_ = 0;
      this.spr_u203C_ = 0;
   }

   public void spr_u2513__uFE3C_/* $VF was: spr┓︼ */(int i) {
      long j = this.spr_u00AE_;
      long k = this.spr_u00B6_;
      long l = this.spr_u2031_;
      long i1 = this.spr_u201D_;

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

      this.spr_u00AE_ = j;
      this.spr_u00B6_ = k;
      this.spr_u2031_ = l;
      this.spr_u201D_ = i1;
   }

   public void spr_u252A__uFE3C_/* $VF was: spr┪︼ */() {
      this.spr_u203C_++;
      this.spr_u201D_ = this.spr_u201D_ ^ this.spr_u2020_;
      this.spr_u2513__uFE3C_/* $VF was: spr┓︼ */(this.spr_u2018_);
      this.spr_u00AE_ = this.spr_u00AE_ ^ this.spr_u2020_;
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return 8;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, sprisga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fQ,p=K4\u0015")).append(this.spr_u2018_).append("-").append(this.spr_u2019_).toString();
   }

   public sprouk() {
      this.spr_u00A9_ = 0;
      this.spr_u203C_ = 0;
      this.spr_u2018_ = 2;
      this.spr_u2019_ = 4;
   }
}
