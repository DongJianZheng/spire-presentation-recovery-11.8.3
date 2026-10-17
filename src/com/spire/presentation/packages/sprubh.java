package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprubh implements sprtm {
   private sprrwg spr_u2020_;
   private SecureRandom spr_u2026_;
   private int spr_u203C_;
   private sprcvg spr_u201D_ = new sprcvg();
   private int spr_u2031_;

   @Override
   public sprli spr_u25A0__u2013_/* $VF was: spr■– */(int i, sprmah sprmah) throws sprtqg {
      spryye spryye = this.spr_u2020_.spr_u258F__u2326_/* $VF was: spr▏⌦ */(sprmah);
      sprsm sprsm = this.spr_u201D_.spr_u2534_/* $VF was: spr┴ */(this.spr_u2031_);
      sprvm sprvm = sprczg.spr_u2476__u232B_/* $VF was: spr⑶⌫ */(this.spr_u203C_, this.spr_u2031_, spryye);
      if (this.spr_u2026_ != null) {
         boolean flag = true;
         sprvm.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprbgk(spryye, this.spr_u2026_));
      } else {
         sprvm.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, spryye);
      }

      return new sprdwg(this, i, sprmah, sprvm, sprsm);
   }

   public sprubh(int i, int j) {
      this.spr_u2020_ = new sprrwg();
      this.spr_u203C_ = i;
      this.spr_u2031_ = j;
   }

   public sprubh spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u2026_ = securerandom;
      return this;
   }

   public static int spr_u215D__u2326_(com.spire.presentation.packages.sprubh arg0) {
      int recoveredValue0 = arg0.spr_u203C_;
      return recoveredValue0;
   }

   public static int spr_u2553__u2326_(com.spire.presentation.packages.sprubh arg0) {
      int recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }
}
