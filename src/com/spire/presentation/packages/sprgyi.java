package com.spire.presentation.packages;

public class sprgyi implements spriz {
   public final int spr_u201D_;
   public final sprcdj spr_u2031_;

   public final int spr_u203C_;

   @Override
   public byte[] spr_u2557_/* $VF was: spr╗ */() {
      try {
         return this.spr_u2530__u2013_/* $VF was: spr┰– */(0L);
      } catch (InterruptedException interruptedexception) {
         Thread.currentThread().interrupt();
         throw new IllegalStateException(
            sprirp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\u000b\"\u0011\"\u0004'E.\u000b?\u0017$\u00152E-\u0000?\u0006#E\"\u000b?\u00009\u0017>\u0015?\u0000/")
         );
      }
   }

   @Override
   public boolean spr_u258A_/* $VF was: spr▊ */() {
      return sprcdj.spr_u257C__u233C_/* $VF was: spr╼⌼ */(this.spr_u2031_);
   }

   @Override
   public int spr_u2243__uFEFF__u2014_/* $VF was: spr≃﻿— */() {
      return this.spr_u201D_;
   }

   public sprgyi(sprcdj sprcdj, int i) {
      this.spr_u2031_ = sprcdj;
      this.spr_u201D_ = i;
      this.spr_u203C_ = (this.spr_u201D_ + 7) / 8;
   }

   @Override
   public byte[] spr_u2530__u2013_/* $VF was: spr┰– */(long i) throws InterruptedException {
      byte[] abyte3 = new byte[this.spr_u203C_];
      boolean flag = true;
      byte[] abyte = abyte3;

      int j;
      for (int k = j = 0; k < this.spr_u203C_ / 8; k = j) {
         sprcdj.spr_u00A7__u233E_/* $VF was: spr§⌾ */(i);
         byte[] abyte1;
         abyte3 = abyte1 = sprcdj.spr_u25CF__u233C_/* $VF was: spr●⌼ */(this.spr_u2031_).generateSeed(8);
         int l = j * 8;
         j++;
         System.arraycopy(abyte3, 0, abyte, l, abyte1.length);
      }

      if ((j = this.spr_u203C_ - this.spr_u203C_ / 8 * 8) != 0) {
         sprcdj.spr_u00A7__u233E_/* $VF was: spr§⌾ */(i);
         byte[] abyte2;
         System.arraycopy(abyte2 = sprcdj.spr_u25CF__u233C_/* $VF was: spr●⌼ */(this.spr_u2031_).generateSeed(j), 0, abyte, abyte.length - abyte2.length, abyte2.length);
      }

      return abyte;
   }
}
