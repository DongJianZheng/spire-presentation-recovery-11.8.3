package com.spire.presentation.packages;

import java.util.regex.Matcher;

public class spryyja {
   private int spr_u201D_ = 0;
   private int spr_u2031_ = 0;

   public static spryyja spr_u21A1__u232E__uFEFF__u2014_/* $VF was: spr↡⌮﻿— */(String s) {
      spryyja spryyja = new spryyja();
      spryyja.spr_u201D_ = 0;
      spryyja.spr_u2031_ = 0;
      Matcher matcher;
      if ((matcher = spricka.spr_u2031_.matcher(s)) != null && matcher.matches()) {
         spryyja.spr_u201D_ = Integer.parseInt(matcher.group(1));
         spryyja.spr_u2031_ = Integer.parseInt(matcher.group(2));
      }

      return spryyja;
   }

   public int spr_u2476__uFE34_/* $VF was: spr⑶︴ */() {
      return this.spr_u201D_;
   }

   public int spr_u25A2__uFE34_/* $VF was: spr▢︴ */() {
      return this.spr_u2031_;
   }

   public int spr_u215D__u21C7__uFEFF__u2014_/* $VF was: spr⅝⇇﻿— */(int i, int j) {
      int k;
      return (k = this.spr_u2476__uFE34_/* $VF was: spr⑶︴ */() - i) == 0 ? this.spr_u25A2__uFE34_/* $VF was: spr▢︴ */() - j : k;
   }
}
