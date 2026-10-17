package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class spreko {
   private String spr_u2019_;
   private int spr_u00B6_;
   @sprtea
   public static spreko spr_u201C_ = new spreko(sprmkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("I$u "), 1);
   @sprtea
   public static spreko spr_u2018_ = new spreko(sprwmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("6k\u0007~"), 0);
   @sprtea
   public static spreko spr_u2020_ = new spreko(sprmkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("H5i%w5"), 3);
   private static sprdz spr_u2026_ = new sprvrx();
   @sprtea
   public static spreko spr_u203C_ = new spreko(sprwmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0007r\u0015b"), 2);
   @sprtea
   public int spr_u201D_;
   private static int spr_u2031_ = 0;

   @sprtea
   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u2026_;
   }

   @Override
   public String toString() {
      return this.spr_u2019_;
   }

   @sprtea
   public static spreko spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      s = sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) ? "" : sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
      if (sprmkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("J<{)").equals(s)) {
         return spr_u2018_;
      } else if (sprwmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("5s\tw").equals(s)) {
         return spr_u201C_;
      } else if (sprmkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000{%i5").equals(s)) {
         return spr_u203C_;
      } else if (sprwmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("4b\u0015r\u000bb").equals(s)) {
         return spr_u2020_;
      } else {
         throw new IllegalArgumentException(new StringBuilder().insert(0, sprmkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("杺矿盔攤晰变攠\uff00p")).append(s).toString());
      }
   }

   @sprtea
   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u00B6_;
   }

   static {
      spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2018_);
      spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u201C_);
      spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u203C_);
      spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2020_);
   }

   @sprtea
   public static spreko spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u2026_.iterator();

      while (iterator.hasNext()) {
         spreko spreko;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((spreko = (spreko)iterator.next()).spr_u2019_, s)) {
            return spreko;
         }
      }

      throw new IllegalArgumentException(s);
   }

   private spreko(String name, int value) {
      this.spr_u2019_ = name;
      this.spr_u00B6_ = value;
      this.spr_u201D_ = spr_u2031_++;
   }
}
