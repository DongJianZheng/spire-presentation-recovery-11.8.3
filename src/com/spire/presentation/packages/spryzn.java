package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class spryzn {
   @sprtea
   public int spr_u2019_;
   @sprtea
   public static spryzn spr_u00B6_ = new spryzn(sprppx.spr_u2156__u201C_/* $VF was: spr⅖“ */(">O\u0007C\u0001"), 0);
   @sprtea
   public static spryzn spr_u201C_ = new spryzn(sprppx.spr_u2156__u201C_/* $VF was: spr⅖“ */("1C\u0005C\u001f"), 2);
   private static int spr_u2018_ = 0;
   private int spr_u2020_;
   private static final sprusca spr_u2026_;
   @sprtea
   public static spryzn spr_u203C_ = new spryzn(sprgon.spr_u2156__u201C_/* $VF was: spr⅖“ */("/<\b=\u0019"), 1);
   private String spr_u201D_;
   private static sprdz spr_u2031_ = new sprvrx();

   @sprtea
   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u2020_;
   }

   static {
      spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u00B6_);
      spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u203C_);
      spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u201C_);
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "";
      astring[1] = sprgon.spr_u2156__u201C_/* $VF was: spr⅖“ */("0:\t6\u000f");
      astring[2] = sprppx.spr_u2156__u201C_/* $VF was: spr⅖“ */("!I\u0006H\u0017");
      astring[3] = sprgon.spr_u2156__u201C_/* $VF was: spr⅖“ */("?6\u000b6\u0011");
      spr_u2026_ = new sprusca(astring);
   }

   @Override
   public String toString() {
      return this.spr_u201D_;
   }

   @sprtea
   public static spryzn spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u2031_.iterator();

      while (iterator.hasNext()) {
         spryzn spryzn;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((spryzn = (spryzn)iterator.next()).spr_u201D_, s)) {
            return spryzn;
         }
      }

      throw new IllegalArgumentException(s);
   }

   @sprtea
   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u2031_;
   }

   @sprtea
   public static spryzn spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      s = sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) ? "" : sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
      switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:
         case 1:

            return spr_u00B6_;
         case 2:
            return spr_u203C_;
         case 3:
            return spr_u201C_;
         default:
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprppx.spr_u2156__u201C_/* $VF was: spr⅖“ */("杙矃绌杇辭掃桄弩ｩ")).append(s).toString());
      }
   }

   private spryzn(String name, int value) {
      this.spr_u201D_ = name;
      this.spr_u2019_ = spr_u2018_++;
      this.spr_u2020_ = value;
   }
}
