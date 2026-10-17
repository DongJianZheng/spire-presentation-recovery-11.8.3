package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;

public class sprjml implements sprgf {
   private long spr_u00AE_;
   private long spr_u00A9_;
   private long spr_u2019_;
   private long spr_u00B6_;
   private long spr_u201C_;
   private long spr_u2018_;
   private long spr_u2020_;
   private ByteArrayOutputStream spr_u2026_ = new ByteArrayOutputStream();
   private long spr_u203C_;
   private long spr_u201D_;
   private long spr_u2031_;

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (i + j > abyte.length) {
         throw new sprddl(sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("(Y1B5\u0017#B'Q$EaC.XaD)X3C"));
      }

      this.spr_u2026_.write(abyte, i, j);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2026_.reset();
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 32;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2026_.write(i);
   }

   public long spr_u251D__u2449_/* $VF was: spr┝⑉ */(long i) {
      return this.spr_u2326__u2449_/* $VF was: spr⌦⑉ */(i, 8L) & -72057589759737856L
         | this.spr_u2326__u2449_/* $VF was: spr⌦⑉ */(i, 24L) & 71776119077928960L
         | this.spr_u2326__u2449_/* $VF was: spr⌦⑉ */(i, 40L) & 280375465148160L
         | this.spr_u2326__u2449_/* $VF was: spr⌦⑉ */(i, 56L) & 1095216660735L;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      if (32 + i > abyte.length) {
         throw new sprwjl(sprsdn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018Z\u0003_\u0002[WM\u0002I\u0011J\u0005\u000f\u001e\\W[\u0018@W\\\u001f@\u0005["));
      }

      this.spr_u203C_ = this.spr_u00A9_ = this.spr_u2031_ = this.spr_u2019_ = this.spr_u00AE_ = 0L;
      this.spr_u00B6_ = -1255492011513352131L;
      this.spr_u201C_ = -8380609354527731710L;
      this.spr_u2018_ = -5437372128236807582L;
      this.spr_u2020_ = 4834782570098516968L;
      this.spr_u201D_ = 3787428097924915520L;
      byte[] abyte1;
      int j;
      long[] along2 = new long[(j = (abyte1 = this.spr_u2026_.toByteArray()).length) >> 3];
      int l1 = 1;
      long[] along = along2;
      sprpxe.spr_u2543__u222C_/* $VF was: spr╃∬ */(abyte1, 0, along, 0, along.length);
      int k = 0;

      for (int l = j; l >= 8; l = j) {
         long k1 = this.spr_u00B6_ ^ this.spr_u251D__u2449_/* $VF was: spr┝⑉ */(along[k]);
         j -= 8;
         k++;
         this.spr_u00B6_ = k1;
         this.spr_u2507__u2449_/* $VF was: spr┇⑉ */();
      }

      this.spr_u00B6_ ^= 128L << (7 - j << 3);

      for (int i1 = j; i1 > 0; i1 = j) {
         this.spr_u00B6_ = this.spr_u00B6_ ^ (abyte1[(k << 3) + --j] & 255L) << (7 - j << 3);
      }

      this.spr_u2507__u2449_/* $VF was: spr┇⑉ */();
      along2 = new long[4];
      l1 = 1;
      long[] along1 = along2;

      for (int j1 = k = 0; j1 < 3; j1 = k) {
         l1 = k;
         long i2 = this.spr_u251D__u2449_/* $VF was: spr┝⑉ */(this.spr_u00B6_);
         k++;
         along1[l1] = i2;
         this.spr_u2507__u2449_/* $VF was: spr┇⑉ */();
      }

      along1[k] = this.spr_u251D__u2449_/* $VF was: spr┝⑉ */(this.spr_u00B6_);
      sprpxe.spr_u222F__u2021_/* $VF was: spr∯‡ */(along1, abyte, i);
      this.spr_u2026_.reset();
      return 32;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("~\u0012v\u0011\u0017\tV2_");
   }

   private long spr_u2326__u2449_(long arg0, long arg1) {
      return arg0 >>> (int)arg1 | arg0 << (int)(64L - arg1);
   }

   private void spr_u2507__u2449_() {
      this.spr_u2517__u2449_(240L);
      this.spr_u2517__u2449_(225L);
      this.spr_u2517__u2449_(210L);
      this.spr_u2517__u2449_(195L);
      this.spr_u2517__u2449_(180L);
      this.spr_u2517__u2449_(165L);
      this.spr_u2517__u2449_(150L);
      this.spr_u2517__u2449_(135L);
      this.spr_u2517__u2449_(120L);
      this.spr_u2517__u2449_(105L);
      this.spr_u2517__u2449_(90L);
      this.spr_u2517__u2449_(75L);
   }

   private void spr_u2517__u2449_(long arg0) {
      this.spr_u203C_ = this.spr_u00B6_ ^ this.spr_u201C_ ^ this.spr_u2018_ ^ this.spr_u2020_ ^ arg0 ^ this.spr_u201C_ & (this.spr_u00B6_ ^ this.spr_u2018_ ^ this.spr_u201D_ ^ arg0);
      this.spr_u00A9_ = this.spr_u00B6_ ^ this.spr_u2018_ ^ this.spr_u2020_ ^ this.spr_u201D_ ^ arg0 ^ (this.spr_u201C_ ^ this.spr_u2018_ ^ arg0) & (this.spr_u201C_ ^ this.spr_u2020_);
      this.spr_u2031_ = this.spr_u201C_ ^ this.spr_u2018_ ^ this.spr_u201D_ ^ arg0 ^ this.spr_u2020_ & this.spr_u201D_;
      this.spr_u2019_ = this.spr_u00B6_ ^ this.spr_u201C_ ^ this.spr_u2018_ ^ arg0 ^ ~this.spr_u00B6_ & (this.spr_u2020_ ^ this.spr_u201D_);
      this.spr_u00AE_ = this.spr_u201C_ ^ this.spr_u2020_ ^ this.spr_u201D_ ^ (this.spr_u00B6_ ^ this.spr_u201D_) & this.spr_u201C_;
      this.spr_u00B6_ = this.spr_u203C_ ^ this.spr_u2326__u2449_(this.spr_u203C_, 19L) ^ this.spr_u2326__u2449_(this.spr_u203C_, 28L);
      this.spr_u201C_ = this.spr_u00A9_ ^ this.spr_u2326__u2449_(this.spr_u00A9_, 39L) ^ this.spr_u2326__u2449_(this.spr_u00A9_, 61L);
      this.spr_u2018_ = ~(this.spr_u2031_ ^ this.spr_u2326__u2449_(this.spr_u2031_, 1L) ^ this.spr_u2326__u2449_(this.spr_u2031_, 6L));
      this.spr_u2020_ = this.spr_u2019_ ^ this.spr_u2326__u2449_(this.spr_u2019_, 10L) ^ this.spr_u2326__u2449_(this.spr_u2019_, 17L);
      this.spr_u201D_ = this.spr_u00AE_ ^ this.spr_u2326__u2449_(this.spr_u00AE_, 7L) ^ this.spr_u2326__u2449_(this.spr_u00AE_, 41L);
   }
}
