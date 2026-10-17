package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprfko {
   private sprfko(String name, int value) {
      this.spr_u2026_ = name;
      this.spr_u2019_ = spr_u00B6_++;
      this.spr_u201D_ = value;
   }

   @sprtea
   public static sprfko spr_u2022_ = new sprfko(sprhnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("7k\f_\fp\u0016q\rN"), 5);
   private static final sprusca spr_u00AE_;
   private static sprdz spr_u00A9_ = new sprvrx();
   private int spr_u2019_;
   private static int spr_u00B6_ = 0;
   @sprtea
   public static sprfko spr_u201C_ = new sprfko(sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("{0@\u0017N J\u0015"), 4);
   @sprtea
   public static sprfko spr_u2018_ = new sprfko(sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("{0@\u0017N J\u000b"), 2);
   @sprtea
   public static sprfko spr_u2020_ = new sprfko(sprhnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\ry s\u000fi\u000er"), 1);
   private String spr_u2026_;
   @sprtea
   public static sprfko spr_u203C_ = new sprfko(sprhnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("7k\f_\fp\u0016q\rP"), 3);
   @sprtea
   public int spr_u201D_;
   @sprtea
   public static sprfko spr_u2031_ = new sprfko(sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bA\"\u007f&H\""), 0);

   @Override
   public String toString() {
      return this.spr_u2026_;
   }

   @sprtea
   public static sprfko spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      s = sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) ? "" : sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
      switch (spr_u00AE_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:
         case 1:

            return spr_u2031_;
         case 2:
            return spr_u2020_;
         case 3:
            return spr_u2018_;
         case 4:
            return spr_u203C_;
         case 5:
            return spr_u201C_;
         case 6:
            return spr_u2022_;
         default:
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprhnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("杉矹頖靾幠屜簘垗ｹ<")).append(s).toString());
      }
   }

   @sprtea
   public static sprfko spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u00A9_.iterator();

      while (iterator.hasNext()) {
         sprfko sprfko;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprfko = (sprfko)iterator.next()).spr_u2026_, s)) {
            return sprfko;
         }
      }

      throw new IllegalArgumentException(s);
   }

   @sprtea
   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u00A9_;
   }

   @sprtea
   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u2019_;
   }

   static {
      spr_u00A9_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2031_);
      spr_u00A9_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2020_);
      spr_u00A9_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2018_);
      spr_u00A9_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u203C_);
      spr_u00A9_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u201C_);
      spr_u00A9_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2022_);
      String[] astring = new String[7];
      boolean flag = true;
      astring[0] = "";
      astring[1] = sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bA\"\u007f&H\"");
      astring[2] = sprhnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\ry s\u000fi\u000er");
      astring[3] = sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("{0@\u0017N J\u000b");
      astring[4] = sprhnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("7k\f_\fp\u0016q\rP");
      astring[5] = sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("{0@\u0017N J\u0015");
      astring[6] = sprhnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("7k\f_\fp\u0016q\rN");
      spr_u00AE_ = new sprusca(astring);
   }
}
