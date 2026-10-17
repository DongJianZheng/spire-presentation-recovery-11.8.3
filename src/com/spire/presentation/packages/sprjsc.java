package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprjsc extends sprtvc {
   public sprbbd spr_u2026_;
   public sprzf spr_u203C_;
   public sprhgb spr_u201D_;
   public boolean spr_u2031_;

   @Override
   public byte[] spr_u2553_/* $VF was: spr╓ */(sprhgb sprhgb) {
      this.spr_u203C_.spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(this.spr_u201D_);
      BigInteger biginteger = this.spr_u203C_.spr_u253C__uFEFF__u2014_/* $VF was: spr┼﻿— */(sprhgb);
      return this.spr_u2031_ ? sprvpa.spr_u2508__u201D_/* $VF was: spr┈” */(biginteger) : sprvpa.spr_u2517__u201D_/* $VF was: spr┗” */(this.spr_u203C_.spr_u2588_/* $VF was: spr█ */(), biginteger);
   }

   public sprjsc(sprbbd sprbbd, sprhgb sprhgb) {
      if (sprbbd == null) {
         throw new IllegalArgumentException(sprign.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003*A;P B G(P,\u0003iG(J'K=\u0004+AiJ<H%"));
      }

      if (sprbbd.spr_u250A__u2013_/* $VF was: spr┊– */()) {
         throw new IllegalArgumentException(sprcwda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fZMK\\PNPKX\\\\\u000f\u0019KXFWGM\b[M\u0019MTXMQ"));
      }

      if (sprhgb == null) {
         throw new IllegalArgumentException(sprign.spr_u2156__u201C_/* $VF was: spr⅖“ */("nT;M?E=A\u0002A0\u0003iG(J'K=\u0004+AiJ<H%"));
      }

      if (!sprhgb.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(sprcwda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eXKAOIMMrM@\u000f\u0019EL[M\b[M\u0019XKAOIMM"));
      }

      sprjsc sprjsc;
      if (sprhgb instanceof sprrkd) {
         sprjsc = this;
         this.spr_u203C_ = new sprojd();
         this.spr_u2031_ = true;
      } else {
         if (!(sprhgb instanceof spreed)) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprign.spr_u2156__u201C_/* $VF was: spr⅖“ */("nT;M?E=A\u0002A0\u0003iP0T,\u0004'K=\u0004:Q9T&V=A-\u001ei"))
                  .append(sprhgb.getClass().getName())
                  .toString()
            );
         }

         sprjsc = this;
         this.spr_u203C_ = new spruuca();
         this.spr_u2031_ = false;
      }

      sprjsc.spr_u2026_ = sprbbd;
      this.spr_u201D_ = sprhgb;
   }

   @Override
   public sprbbd spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */() {
      return this.spr_u2026_;
   }
}
