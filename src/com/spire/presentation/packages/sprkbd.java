package com.spire.presentation.packages;

public class sprkbd implements sprta {
   private final sprlc spr_u203C_;
   private boolean spr_u201D_;
   private final sprh spr_u2031_;

   @Override
   public byte[] spr_u2511_/* $VF was: spr┑ */() throws sprvmd, sprjkd {
      if (!this.spr_u201D_) {
         throw new IllegalStateException(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aq3q/}>G4s3q/43{)44z4`4u1}.q94;{/4.}:z<`(f84:q3q/u)}2zs"));
      }

      byte[] abyte1 = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      return this.spr_u2031_.spr_u250A_/* $VF was: spr┊ */(abyte, 0, abyte.length);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u203C_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   public sprkbd(sprh sprh, sprlc sprlc) {
      this.spr_u2031_ = sprh;
      this.spr_u203C_ = sprlc;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public boolean spr_u2505_/* $VF was: spr┅ */(byte[] abyte) {
      if (this.spr_u201D_) {
         throw new IllegalStateException(
            sprxmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "7S\u001eS\u0002_\u0013e\u0019Q\u001eS\u0002\u0016\u001eY\u0004\u0016\u0019X\u0019B\u0019W\u001c_\u0003S\u0014\u0016\u0016Y\u0002\u0016\u0006S\u0002_\u0016_\u0013W\u0004_\u001fX"
            )
         );
      }

      byte[] abyte2 = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);

      try {
         return sprzra.spr_u233C__u2021_/* $VF was: spr⌼‡ */(this.spr_u2031_.spr_u250A_/* $VF was: spr┊ */(abyte, 0, abyte.length), abyte1);
      } catch (Exception exception) {
         return false;
      }
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      this.spr_u201D_ = (boolean)i;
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
         throw new IllegalArgumentException(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("g4s3}3s}f8e(}/q.4-f4b<`846q$"));
      }

      if (!i && sprhgb.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(
            sprxmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006S\u0002_\u0016_\u0013W\u0004_\u001fXPD\u0015G\u0005_\u0002S\u0003\u0016\u0000C\u0012Z\u0019UP]\u0015O")
         );
      }

      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
   }
}
