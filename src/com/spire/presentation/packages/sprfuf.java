package com.spire.presentation.packages;

public class sprfuf extends sprncg {
   private sprhxf spr_u203C_;
   private sprmwf spr_u201D_;
   private sprgxf spr_u2031_;

   @Override
   public byte[] spr_u2521__u2243_/* $VF was: spr┡≃ */(byte[] abyte, sprydg sprydg, byte[] abyte1, byte[] abyte2) {
      byte[] abyte5 = new byte[this.spr_u00B6_];
      boolean flag = true;
      byte[] abyte3 = abyte5;
      abyte5 = new byte[abyte1.length + abyte2.length];
      flag = true;
      byte[] abyte4 = abyte5;
      System.arraycopy(abyte1, 0, abyte4, 0, abyte1.length);
      System.arraycopy(abyte2, 0, abyte4, abyte1.length, abyte2.length);
      abyte4 = this.spr_u2584__u2242_/* $VF was: spr▄≂ */(sprydg, abyte4);
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(sprydg.spr_u2019_, 0, sprydg.spr_u2019_.length);
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte4, 0, abyte4.length);
      this.spr_u2031_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte3, 0, abyte3.length);
      return abyte3;
   }

   @Override
   public byte[] spr_u2500__u2242_/* $VF was: spr─≂ */(byte[] abyte, sprydg sprydg, byte[] abyte1) {
      byte[] abyte3 = new byte[32];
      byte b0 = 1;
      byte[] abyte2 = abyte3;
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(sprydg.spr_u2019_, 0, sprydg.spr_u2019_.length);
      sprfuf sprfuf;
      if (this.spr_u2026_) {
         this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(sprydg.spr_u2019_, 0, sprydg.spr_u2019_.length);
         this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
         int i = 0;

         for (int j = i; j < abyte1.length; j = i) {
            int k = i;
            b0 = (byte)(abyte2[i] ^ abyte1[i]);
            i++;
            abyte2[k] = b0;
         }

         this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte1.length);
         sprfuf = this;
      } else {
         this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
         sprfuf = this;
      }

      sprfuf.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
      return sproze.spr_u2023__u201D_/* $VF was: spr‣” */(abyte2, this.spr_u00B6_);
   }

   @Override
   public void spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(byte[] abyte) {
      this.spr_u2031_ = new sprgxf(abyte);
      this.spr_u203C_ = new sprhxf(this.spr_u2031_);
      this.spr_u201D_ = new sprmwf(this.spr_u2031_);
   }

   @Override
   public byte[] spr_u232B__u2242_/* $VF was: spr⌫≂ */(byte[] abyte, sprydg sprydg, byte[] abyte1) {
      byte[] abyte3 = new byte[this.spr_u00B6_];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      abyte1 = this.spr_u2584__u2242_/* $VF was: spr▄≂ */(sprydg, abyte1);
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(sprydg.spr_u2019_, 0, sprydg.spr_u2019_.length);
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      this.spr_u2031_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte2, 0, abyte2.length);
      return abyte2;
   }

   public sprfuf(boolean i, int j, int k, int l, int i1, int j1, int k1) {
      super((boolean)i, j, k, l, i1, j1, k1);
   }

   public byte[] spr_u2584__u2242_/* $VF was: spr▄≂ */(sprydg sprydg, byte[] abyte) {
      if (!this.spr_u2026_) {
         return abyte;
      }

      byte[] abyte2 = new byte[abyte.length];
      byte b0 = 1;
      byte[] abyte1 = abyte2;
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(sprydg.spr_u2019_, 0, sprydg.spr_u2019_.length);
      this.spr_u2031_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte1, 0, abyte1.length);
      int i = 0;

      for (int j = i; j < abyte.length; j = i) {
         int k = i;
         b0 = (byte)(abyte[i] ^ abyte1[i]);
         i++;
         abyte[k] = b0;
      }

      return abyte;
   }

   @Override
   public byte[] spr_u2511__u2243_/* $VF was: spr┑≃ */(byte[] abyte, byte[] abyte1, sprydg sprydg) {
      byte[] abyte3 = new byte[32];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(sprydg.spr_u2019_, 0, sprydg.spr_u2019_.length);
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
      return sproze.spr_u2023__u201D_/* $VF was: spr‣” */(abyte2, this.spr_u00B6_);
   }

   @Override
   public byte[] spr_u00A7__u2243_/* $VF was: spr§≃ */(byte[] abyte, byte[] abyte1, byte[] abyte2) {
      byte[] abyte4 = new byte[this.spr_u00B6_];
      boolean flag = true;
      byte[] abyte3 = abyte4;
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
      this.spr_u2031_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte3, 0, abyte3.length);
      return abyte3;
   }

   @Override
   public sprcwf spr_u258E__u2242_/* $VF was: spr▎≂ */(byte[] abyte, byte[] abyte1, byte[] abyte2, byte[] abyte3) {
      int i = this.spr_u00AE_ * this.spr_u2019_ + 7 >> 3;
      int j = this.spr_u2018_ / this.spr_u2020_;
      int k = this.spr_u2018_ - j;
      int l = j + 7 >> 3;
      int i1 = k + 7 >> 3;
      byte[] abyte7 = new byte[i + l + i1];
      boolean flag = true;
      byte[] abyte4 = abyte7;
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
      this.spr_u2031_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte4, 0, abyte4.length);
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
}
