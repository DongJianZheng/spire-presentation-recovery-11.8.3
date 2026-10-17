package com.spire.presentation.packages;

public class sprfal extends sprsrk {
   private boolean spr_u2020_;
   private long spr_u2026_ = 0L;
   private sprtpk spr_u203C_;
   private static final byte[] spr_u201D_;
   private final spretk spr_u2031_;

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprddl, IllegalStateException {
      this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, this.spr_u2031_.spr_u257C_/* $VF was: spr╼ */(), abyte1, j);
      return this.spr_u2031_.spr_u257C_/* $VF was: spr╼ */();
   }

   @Override
   public byte spr_u00A7__u06E9_/* $VF was: spr§۩ */(byte i) {
      if (this.spr_u2026_ > 0L && this.spr_u2026_ % 1024L == 0L) {
         sprmr sprmr = this.spr_u2031_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */();
         sprmr.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, this.spr_u203C_);
         byte[] abyte2 = new byte[32];
         boolean flag = true;
         byte[] abyte = abyte2;
         sprmr.spr_u2543_/* $VF was: spr╃ */(spr_u201D_, 0, abyte, 0);
         sprmr.spr_u2543_/* $VF was: spr╃ */(spr_u201D_, 8, abyte, 8);
         sprmr.spr_u2543_/* $VF was: spr╃ */(spr_u201D_, 16, abyte, 16);
         sprmr.spr_u2543_/* $VF was: spr╃ */(spr_u201D_, 24, abyte, 24);
         this.spr_u203C_ = new sprtpk(abyte);
         sprmr.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, this.spr_u203C_);
         byte[] abyte1 = this.spr_u2031_.spr_u2550__uFE3B_/* $VF was: spr═︻ */();
         sprmr.spr_u2543_/* $VF was: spr╃ */(abyte1, 0, abyte1, 0);
         this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(this.spr_u2020_, new sprkpk(this.spr_u203C_, abyte1));
      }

      this.spr_u2026_++;
      return this.spr_u2031_.spr_u00A7__u06E9_/* $VF was: spr§۩ */((byte)i);
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2031_.spr_u257C_/* $VF was: spr╼ */();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2026_ = 0L;
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      this.spr_u2026_ = 0L;
      this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprbj);
      this.spr_u2020_ = (boolean)i;
      if (sprbj instanceof sprkpk) {
         sprbj = ((sprkpk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
      }

      if (sprbj instanceof sprbgk) {
         sprbj = ((sprbgk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
      }

      if (sprbj instanceof sprjlk) {
         sprbj = ((sprjlk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
      }

      this.spr_u203C_ = (sprtpk)sprbj;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      String s = this.spr_u2031_.spr_u2589_/* $VF was: spr▉ */();
      return new StringBuilder()
         .insert(0, s.substring(0, s.indexOf(47)))
         .append(sprbki.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u0001"))
         .append(s.substring(s.indexOf(47) + 1))
         .toString();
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
      spr_u201D_ = abyte;
   }

   public sprfal(sprmr sprmr) {
      super(sprmr);
      this.spr_u2031_ = new spretk(sprmr, sprmr.spr_u257C_/* $VF was: spr╼ */() * 8);
   }
}
