package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprwno {
   private int spr_u00A9_;
   @sprtea
   public int spr_u2019_;
   @sprtea
   public static sprwno spr_u00B6_ = new sprwno(sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("j,^&K1C6B'"), 0, 5);
   @sprtea
   public static sprwno spr_u201C_ = new sprwno(sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\"O(K1C6B'"), 2, 1);
   @sprtea
   public static sprwno spr_u2018_ = new sprwno(sprxuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("|sZe"), 1, 3);
   private static final sprusca spr_u2020_;
   private String spr_u2026_;
   private int spr_u203C_;
   private static sprdz spr_u201D_ = new sprvrx();
   private static int spr_u2031_ = 0;

   static {
      spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u00B6_);
      spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2018_);
      spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u201C_);
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "";
      astring[1] = sprxuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("|sZe");
      astring[2] = sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("j,^&K1C6B'");
      astring[3] = sprxuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("|}]wYnQiPx");
      spr_u2020_ = new sprusca(astring);
   }

   @sprtea
   public int spr_u2516__u2019_/* $VF was: spr┖’ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public static sprwno spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      s = sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) ? "" : sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
      switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:
         case 1:

            return spr_u2018_;
         case 2:
            return spr_u00B6_;
         case 3:
            return spr_u201C_;
         default:
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("朆瞦皨嚽屮簸垧ｙ")).append(s).toString());
      }
   }

   @sprtea
   public sprwno(String s, int i, int j) {
      this.spr_u203C_ = j;
      this.spr_u2026_ = s;
      this.spr_u00A9_ = spr_u2031_++;
      this.spr_u2019_ = i;
   }

   @Override
   public String toString() {
      return this.spr_u2026_;
   }

   public static sprwno spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u201D_.iterator();

      while (iterator.hasNext()) {
         sprwno sprwno;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprwno = (sprwno)iterator.next()).spr_u2026_, s)) {
            return sprwno;
         }
      }

      throw new IllegalArgumentException(s);
   }

   @sprtea
   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u201D_;
   }

   @sprtea
   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u00A9_;
   }
}
