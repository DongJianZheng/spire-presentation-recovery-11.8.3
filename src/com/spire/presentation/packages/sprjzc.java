package com.spire.presentation.packages;

public abstract class sprjzc extends sprxzc {
   public abstract short spr_u2518__u203B_/* $VF was: spr┘※ */();

   public sprt spr_u2595__u2023_/* $VF was: spr▕‣ */(boolean i, sprt sprt) {
      return sprt;
   }

   @Override
   public sprta spr_u2019__uFEFF__u2014_/* $VF was: spr’﻿— */(sprzuc sprzuc, sprhgb sprhgb) {
      return this.spr_u2046__uFE34_/* $VF was: spr⁆︴ */(sprzuc, false, false, sprhgb);
   }

   @Override
   public boolean spr_u252B__uFEFF__u2014_/* $VF was: spr┫﻿— */(sprzuc sprzuc, byte[] abyte, sprhgb sprhgb, byte[] abyte1) throws sprvmd {
      sprta sprtax = this.spr_u2046__uFE34_/* $VF was: spr⁆︴ */(sprzuc, true, false, sprhgb);
      sprta sprtax__local18_13 = sprtax;
      if (sprzuc == null) {
         sprtax__local18_13.spr_u2449_/* $VF was: spr⑉ */(abyte1, 16, 20);
      } else {
         sprtax__local18_13.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      }

      return sprtax__local18_13.spr_u2505_/* $VF was: spr┅ */(abyte);
   }

   @Override
   public byte[] spr_u00A7__uFEFF__u2014_/* $VF was: spr§﻿— */(sprzuc sprzuc, sprhgb sprhgb, byte[] abyte) throws sprvmd {
      boolean flag = true;
      sprta sprtax = this.spr_u2046__uFE34_/* $VF was: spr⁆︴ */(sprzuc, true, true, new spraed(sprhgb, this.spr_u2031_.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */()));
      sprta sprtax__local34_13 = sprtax;
      if (sprzuc == null) {
         sprtax__local34_13.spr_u2449_/* $VF was: spr⑉ */(abyte, 16, 20);
      } else {
         sprtax__local34_13.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      }

      return sprtax__local34_13.spr_u2511_/* $VF was: spr┑ */();
   }

   public sprta spr_u2046__uFE34_/* $VF was: spr⁆︴ */(sprzuc sprzuc, boolean i, boolean j, sprt sprt) {
      boolean flag;
      sprjzc sprjzc;
      if (sprzuc != null) {
         flag = true;
         sprjzc = this;
      } else {
         flag = false;
         sprjzc = this;
      }

      if (flag != sprzsc.spr_u2553__u2023_/* $VF was: spr╓‣ */(sprjzc.spr_u2031_)) {
         throw new IllegalStateException();
      } else if (sprzuc == null || sprzuc.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */() == 2 && sprzuc.spr_u2046_/* $VF was: spr⁆ */() == this.spr_u2518__u203B_/* $VF was: spr┘※ */()) {
         short short1 = sprzuc == null ? 2 : sprzuc.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */();
         sprlc sprlc = i ? new sprmnd() : sprzsc.spr_u2506__u2023_/* $VF was: spr┆‣ */(short1);
         sprubd sprubd = new sprubd(this.spr_u3027__u2023_/* $VF was: spr〧‣ */(short1), sprlc);
         sprubd.spr_u2510_/* $VF was: spr┐ */((boolean)j, this.spr_u2595__u2023_/* $VF was: spr▕‣ */((boolean)j, sprt));
         return sprubd;
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public sprta spr_u253E_/* $VF was: spr┾ */(sprzuc sprzuc, sprhgb sprhgb) {
      return this.spr_u2046__uFE34_/* $VF was: spr⁆︴ */(sprzuc, false, true, sprhgb);
   }

   public abstract spruj spr_u3027__u2023_/* $VF was: spr〧‣ */(short short1);
}
