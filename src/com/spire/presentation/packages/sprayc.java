package com.spire.presentation.packages;

public class sprayc extends sprxzc {
   @Override
   public sprta spr_u253E_/* $VF was: spr┾ */(sprzuc sprzuc, sprhgb sprhgb) {
      boolean flag = true;
      return this.spr_u2046__uFE34_/* $VF was: spr⁆︴ */(sprzuc, false, true, new spraed(sprhgb, this.spr_u2031_.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */()));
   }

   public sprta spr_u2046__uFE34_/* $VF was: spr⁆︴ */(sprzuc sprzuc, boolean i, boolean j, sprt sprt) {
      boolean flag;
      sprayc sprayc;
      if (sprzuc != null) {
         flag = true;
         sprayc = this;
      } else {
         flag = false;
         sprayc = this;
      }

      if (flag != sprzsc.spr_u2553__u2023_/* $VF was: spr╓‣ */(sprayc.spr_u2031_)) {
         throw new IllegalStateException();
      }

      if (sprzuc != null && sprzuc.spr_u2046_/* $VF was: spr⁆ */() != 1) {
         throw new IllegalStateException();
      }

      sprlc sprlc;
      sprzuc sprzucx;
      if (i) {
         sprlc = new sprmnd();
         sprzucx = sprzuc;
      } else if (sprzuc == null) {
         sprlc = new sprfzc();
         sprzucx = sprzuc;
      } else {
         sprzucx = sprzuc;
         sprlc = sprzsc.spr_u2506__u2023_/* $VF was: spr┆‣ */(sprzuc.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */());
      }

      sprta sprta;
      (sprzucx != null
            ? (sprta = new sprzvc(sprlc, sprzsc.spr_u233A__u2023_/* $VF was: spr⌺‣ */(sprzuc.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */())))
            : (sprta = new sprkbd(this.spr_u2020__uFE34_/* $VF was: spr†︴ */(), sprlc)))
         .spr_u2510_/* $VF was: spr┐ */((boolean)j, sprt);
      return sprta;
   }

   @Override
   public boolean spr_u2444__uFEFF__u2014_/* $VF was: spr⑄﻿— */(sprhgb sprhgb) {
      return sprhgb instanceof sprmtc && !sprhgb.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */();
   }

   @Override
   public byte[] spr_u00A7__uFEFF__u2014_/* $VF was: spr§﻿— */(sprzuc sprzuc, sprhgb sprhgb, byte[] abyte) throws sprvmd {
      boolean flag = true;
      sprta sprta;
      (sprta = this.spr_u2046__uFE34_/* $VF was: spr⁆︴ */(sprzuc, true, true, new spraed(sprhgb, this.spr_u2031_.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */())))
         .spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      return sprta.spr_u2511_/* $VF was: spr┑ */();
   }

   public sprh spr_u2020__uFE34_/* $VF was: spr†︴ */() {
      return new sprpmd(new sprrcd());
   }

   @Override
   public boolean spr_u252B__uFEFF__u2014_/* $VF was: spr┫﻿— */(sprzuc sprzuc, byte[] abyte, sprhgb sprhgb, byte[] abyte1) throws sprvmd {
      sprta sprta;
      (sprta = this.spr_u2046__uFE34_/* $VF was: spr⁆︴ */(sprzuc, true, false, sprhgb)).spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      return sprta.spr_u2505_/* $VF was: spr┅ */(abyte);
   }

   @Override
   public sprta spr_u2019__uFEFF__u2014_/* $VF was: spr’﻿— */(sprzuc sprzuc, sprhgb sprhgb) {
      return this.spr_u2046__uFE34_/* $VF was: spr⁆︴ */(sprzuc, false, false, sprhgb);
   }
}
