package com.spire.presentation.packages;

public class sprteg extends sprncg {
   private final sprud spr_u201D_ = new sprnil(256);
   private final sprud spr_u2031_ = new sprnil(256);

   public sprteg(boolean i, int j, int k, int l, int i1, int j1, int k1) {
      super((boolean)i, j, k, l, i1, j1, k1);
   }

   @Override
   public sprcwf spr_u258E__u2242_/* $VF was: spr▎≂ */(byte[] abyte, byte[] abyte1, byte[] abyte2, byte[] abyte3) {
      int i = (this.spr_u00AE_ * this.spr_u2019_ + 7) / 8;
      int j = this.spr_u2018_ / this.spr_u2020_;
      int k = this.spr_u2018_ - j;
      int l = (j + 7) / 8;
      int i1 = (k + 7) / 8;
      byte[] abyte7 = new byte[i + l + i1];
      boolean flag = true;
      byte[] abyte4 = abyte7;
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
      this.spr_u201D_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte4, 0, abyte4.length);
      abyte7 = new byte[8];
      flag = true;
      byte[] abyte5 = abyte7;
      System.arraycopy(abyte4, i, abyte5, 8 - i1, i1);
      long j1 = sprpxe.spr_u251B__u2021_/* $VF was: spr┛‡ */(abyte7, 0) & -1L >>> 64 - k;
      byte[] abyte8 = new byte[4];
      boolean flag1 = true;
      byte[] abyte6 = abyte8;
      System.arraycopy(abyte4, i + i1, abyte6, 4 - l, l);
      int k1 = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte6, 0) & -1 >>> 32 - j;
      return new sprcwf(j1, k1, sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte4, 0, i));
   }

   @Override
   public void spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(byte[] abyte) {
   }

   public byte[] spr_u2593__u2242_/* $VF was: spr▓≂ */(byte[] abyte, sprydg sprydg, byte[] abyte1, byte[] abyte2) {
      byte[] abyte4 = new byte[abyte1.length + abyte2.length];
      byte b0 = 1;
      byte[] abyte3 = abyte4;
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(sprydg.spr_u2019_, 0, sprydg.spr_u2019_.length);
      this.spr_u2031_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte3, 0, abyte3.length);
      int i = 0;

      for (int j = i; j < abyte1.length; j = i) {
         int i1 = i;
         b0 = (byte)(abyte3[i] ^ abyte1[i]);
         i++;
         abyte3[i1] = b0;
      }

      for (int k = i = 0; k < abyte2.length; k = i) {
         int l = i + abyte1.length;
         b0 = (byte)(abyte3[i + abyte1.length] ^ abyte2[i]);
         i++;
         abyte3[l] = b0;
      }

      return abyte3;
   }

   @Override
   public byte[] spr_u2500__u2242_/* $VF was: spr─≂ */(byte[] abyte, sprydg sprydg, byte[] abyte1) {
      byte[] abyte2 = abyte1;
      if (this.spr_u2026_) {
         abyte2 = this.spr_u2550__u2242_/* $VF was: spr═≂ */(abyte, sprydg, abyte1);
      }

      byte[] abyte4 = new byte[this.spr_u00B6_];
      boolean flag = true;
      byte[] abyte3 = abyte4;
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(sprydg.spr_u2019_, 0, sprydg.spr_u2019_.length);
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
      this.spr_u201D_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte3, 0, abyte3.length);
      return abyte3;
   }

   @Override
   public byte[] spr_u232B__u2242_/* $VF was: spr⌫≂ */(byte[] abyte, sprydg sprydg, byte[] abyte1) {
      byte[] abyte2 = abyte1;
      if (this.spr_u2026_) {
         abyte2 = this.spr_u2550__u2242_/* $VF was: spr═≂ */(abyte, sprydg, abyte1);
      }

      byte[] abyte4 = new byte[this.spr_u00B6_];
      boolean flag = true;
      byte[] abyte3 = abyte4;
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(sprydg.spr_u2019_, 0, sprydg.spr_u2019_.length);
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
      this.spr_u201D_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte3, 0, abyte3.length);
      return abyte3;
   }

   @Override
   public byte[] spr_u2511__u2243_/* $VF was: spr┑≃ */(byte[] abyte, byte[] abyte1, sprydg sprydg) {
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(sprydg.spr_u2019_, 0, sprydg.spr_u2019_.length);
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      byte[] abyte3 = new byte[this.spr_u00B6_];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      this.spr_u201D_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte2, 0, this.spr_u00B6_);
      return abyte2;
   }

   public byte[] spr_u2550__u2242_/* $VF was: spr═≂ */(byte[] abyte, sprydg sprydg, byte[] abyte1) {
      byte[] abyte3 = new byte[abyte1.length];
      byte b0 = 1;
      byte[] abyte2 = abyte3;
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(sprydg.spr_u2019_, 0, sprydg.spr_u2019_.length);
      this.spr_u2031_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte2, 0, abyte2.length);
      int i = 0;

      for (int j = i; j < abyte1.length; j = i) {
         int k = i;
         b0 = (byte)(abyte2[i] ^ abyte1[i]);
         i++;
         abyte2[k] = b0;
      }

      return abyte2;
   }

   @Override
   public byte[] spr_u2521__u2243_/* $VF was: spr┡≃ */(byte[] abyte, sprydg sprydg, byte[] abyte1, byte[] abyte2) {
      byte[] abyte5 = new byte[this.spr_u00B6_];
      boolean flag = true;
      byte[] abyte3 = abyte5;
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(sprydg.spr_u2019_, 0, sprydg.spr_u2019_.length);
      sprteg sprteg;
      if (this.spr_u2026_) {
         byte[] abyte4 = this.spr_u2593__u2242_/* $VF was: spr▓≂ */(abyte, sprydg, abyte1, abyte2);
         this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte4, 0, abyte4.length);
         sprteg = this;
      } else {
         this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
         this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
         sprteg = this;
      }

      sprteg.spr_u201D_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte3, 0, abyte3.length);
      return abyte3;
   }

   @Override
   public byte[] spr_u00A7__u2243_/* $VF was: spr§≃ */(byte[] abyte, byte[] abyte1, byte[] abyte2) {
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
      byte[] abyte4 = new byte[this.spr_u00B6_];
      boolean flag = true;
      byte[] abyte3 = abyte4;
      this.spr_u201D_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte3, 0, abyte3.length);
      return abyte3;
   }
}
