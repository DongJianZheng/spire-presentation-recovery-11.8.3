package com.spire.presentation.packages;

public class sprvkd extends sprcnd {
   private long spr_u2020_ = 0L;
   private static final byte[] spr_u2026_;
   private final sprcgd spr_u203C_;
   private boolean spr_u201D_;
   private sprnld spr_u2031_;

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      String s = this.spr_u203C_.spr_u2589_/* $VF was: spr▉ */();
      return new StringBuilder()
         .insert(0, s.substring(0, s.indexOf(47) - 1))
         .append(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("]F"))
         .append(s.substring(s.indexOf(47) + 1))
         .toString();
   }

   public sprvkd(sprff sprff) {
      super(sprff);
      this.spr_u203C_ = new sprcgd(sprff, sprff.spr_u257C_/* $VF was: spr╼ */() * 8);
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) throws IllegalArgumentException {
      this.spr_u2020_ = 0L;
      this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
      this.spr_u201D_ = (boolean)i;
      if (sprt instanceof sprnjd) {
         sprt = ((sprnjd)sprt).spr_u25D1_/* $VF was: spr◑ */();
      }

      if (sprt instanceof spraed) {
         sprt = ((spraed)sprt).spr_u25D1_/* $VF was: spr◑ */();
      }

      if (sprt instanceof sprrfd) {
         sprt = ((sprrfd)sprt).spr_u25D1_/* $VF was: spr◑ */();
      }

      this.spr_u2031_ = (sprnld)sprt;
   }

   static {
      byte[] abyte = new byte[32];
      boolean flag = true;
      abyte[0] = 105;
      abyte[1] = 0;
      abyte[2] = 114;
      abyte[3] = 34;
      abyte[4] = 100;
      abyte[5] = -55;
      abyte[6] = 4;
      abyte[7] = 35;
      abyte[8] = -115;
      abyte[9] = 58;
      abyte[10] = -37;
      abyte[11] = -106;
      abyte[12] = 70;
      abyte[13] = -23;
      abyte[14] = 42;
      abyte[15] = -60;
      abyte[16] = 24;
      abyte[17] = -2;
      abyte[18] = -84;
      abyte[19] = -108;
      abyte[20] = 0;
      abyte[21] = -19;
      abyte[22] = 7;
      abyte[23] = 18;
      abyte[24] = -64;
      abyte[25] = -122;
      abyte[26] = -36;
      abyte[27] = -62;
      abyte[28] = -17;
      abyte[29] = 76;
      abyte[30] = -87;
      abyte[31] = 43;
      spr_u2026_ = abyte;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */();
   }

   @Override
   public byte spr_u00A7__u06E9_/* $VF was: spr§۩ */(byte i) {
      if (this.spr_u2020_ > 0L && this.spr_u2020_ % 1024L == 0L) {
         sprff sprff = this.spr_u203C_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */();
         sprff.spr_u2510_/* $VF was: spr┐ */(false, this.spr_u2031_);
         byte[] abyte2 = new byte[32];
         boolean flag = true;
         byte[] abyte = abyte2;
         sprff.spr_u2543_/* $VF was: spr╃ */(spr_u2026_, 0, abyte, 0);
         sprff.spr_u2543_/* $VF was: spr╃ */(spr_u2026_, 8, abyte, 8);
         sprff.spr_u2543_/* $VF was: spr╃ */(spr_u2026_, 16, abyte, 16);
         sprff.spr_u2543_/* $VF was: spr╃ */(spr_u2026_, 24, abyte, 24);
         this.spr_u2031_ = new sprnld(abyte);
         sprff.spr_u2510_/* $VF was: spr┐ */(true, this.spr_u2031_);
         byte[] abyte1 = this.spr_u203C_.spr_u2550__uFE3B_/* $VF was: spr═︻ */();
         sprff.spr_u2543_/* $VF was: spr╃ */(abyte1, 0, abyte1, 0);
         this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */(this.spr_u201D_, new sprnjd(this.spr_u2031_, abyte1));
      }

      this.spr_u2020_++;
      return this.spr_u203C_.spr_u00A7__u06E9_/* $VF was: spr§۩ */((byte)i);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2020_ = 0L;
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprjkd, IllegalStateException {
      this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */(), abyte1, j);
      return this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */();
   }
}
