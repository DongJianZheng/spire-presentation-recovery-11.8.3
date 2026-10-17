package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprfwn {
   @sprtea
   public static sprfwn spr_u00B6_ = new sprfwn(sprugk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\u000b#\u000f"), 0);
   private int spr_u201C_;
   @sprtea
   public int spr_u2018_;
   private static final sprusca spr_u2020_;
   private static sprdz spr_u2026_ = new sprvrx();
   @sprtea
   public static sprfwn spr_u203C_ = new sprfwn(sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \u0004\u0005\u0003\f\u0012"), 1);
   private String spr_u201D_;
   private static int spr_u2031_ = 0;

   private sprfwn(String name, int value) {
      this.spr_u201D_ = name;
      this.spr_u201C_ = spr_u2031_++;
      this.spr_u2018_ = value;
   }

   @sprtea
   public static sprfwn spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      s = sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) ? "" : sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
      switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:
         case 1:

            return spr_u203C_;
         case 2:
            return spr_u00B6_;
         default:
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("杅瞃盫廳绖匳儬贑妤纾剙伫缁ｼ")).append(s).toString());
      }
   }

   @sprtea
   public static sprfwn spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u2026_.iterator();

      while (iterator.hasNext()) {
         sprfwn sprfwn;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprfwn = (sprfwn)iterator.next()).spr_u201D_, s)) {
            return sprfwn;
         }
      }

      throw new IllegalArgumentException(s);
   }

   @sprtea
   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u201C_;
   }

   @sprtea
   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u2026_;
   }

   @Override
   public String toString() {
      return this.spr_u201D_;
   }

   static {
      spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u00B6_);
      spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u203C_);
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "";
      astring[1] = sprugk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\b.\u000f'\u001e");
      astring[2] = sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u0007\b\u0003");
      spr_u2020_ = new sprusca(astring);
   }
}
