package com.spire.presentation.packages;

public class sprqgb implements sprta {
   private final spru spr_u203C_;
   private final sprlc spr_u201D_;
   private boolean spr_u2031_;

   public sprqgb(spru spru, sprlc sprlc) {
      this.spr_u203C_ = spru;
      this.spr_u201D_ = sprlc;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      this.spr_u2031_ = (boolean)i;
      sprhgb sprhgb;
      boolean flag;
      if (sprt instanceof spraed) {
         sprhgb = (sprhgb)((spraed)sprt).spr_u25D1_/* $VF was: spr◑ */();
         flag = (boolean)i;
      } else {
         sprhgb = (sprhgb)sprt;
         flag = (boolean)i;
      }

      if (flag && !sprhgb.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(sprucq.spr_u2156__u201C_/* $VF was: spr⅖“ */("j5^2P2^|k9H)P.\\/\u0019\fK5O=M9\u0019\u0017\\%\u0017"));
      }

      if (!i && sprhgb.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(sprdmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006f\"j6j3b$j?mpQ5r%j\"f##\u0000v2o9`pH5z~"));
      }

      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
   }

   @Override
   public boolean spr_u2505_/* $VF was: spr┅ */(byte[] abyte) {
      return this.spr_u2519_/* $VF was: spr┙ */(abyte);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   public boolean spr_u2519_/* $VF was: spr┙ */(byte[] abyte) {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprucq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eX5W>V+}5^9J(j5^2\\.\u00192V(\u00195W5M5X0P/\\8\u0019:V.\u0019*\\.P:P?X(P3W"));
      }

      byte[] abyte2 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
      return this.spr_u203C_.spr_u2506_/* $VF was: spr┆ */(abyte1, abyte);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u201D_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public byte[] spr_u2511_/* $VF was: spr┑ */() {
      if (!this.spr_u2031_) {
         throw new IllegalStateException(sprdmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002b9m2l'G9d5p$P9d>f\"#>l$#9m9w9b<j#f4#6l\"##j7m1w%q5#7f>f\"b$j?m~"));
      }

      byte[] abyte1 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      return this.spr_u203C_.spr_u2476_/* $VF was: spr⑶ */(abyte);
   }
}
