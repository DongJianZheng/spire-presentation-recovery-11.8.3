package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprfyn {
   @sprtea
   public static sprfyn spr_u2019_ = new sprfyn(sprwtf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ap\u0000v"), 2);
   @sprtea
   public static sprfyn spr_u00B6_ = new sprfyn(sprwtf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eo\u0018d"), 0);
   private int spr_u201C_;
   private String spr_u2018_;
   private static sprdz spr_u2020_ = new sprvrx();
   private static final sprusca spr_u2026_;
   @sprtea
   public int spr_u203C_;
   private static int spr_u201D_ = 0;
   @sprtea
   public static sprfyn spr_u2031_ = new sprfyn(spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\u000e\u0003"), 1);

   @Override
   public String toString() {
      return this.spr_u2018_;
   }

   static {
      spr_u2020_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u00B6_);
      spr_u2020_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2031_);
      spr_u2020_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2019_);
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\u0013\b\u0018");
      astring[1] = sprwtf.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u001e\u007f");
      astring[2] = spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\f\u0010\n");
      spr_u2026_ = new sprusca(astring);
   }

   @sprtea
   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u201C_;
   }

   @sprtea
   public static sprfyn spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u2020_.iterator();

      while (iterator.hasNext()) {
         sprfyn sprfyn;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprfyn = (sprfyn)iterator.next()).spr_u2018_, s)) {
            return sprfyn;
         }
      }

      throw new IllegalArgumentException(s);
   }

   @sprtea
   public static sprfyn spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      s = sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) ? "" : sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
      switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:

            return spr_u00B6_;
         case 1:
            return spr_u2031_;
         case 2:
            return spr_u2019_;
         default:
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprwtf.spr_u2156__u201C_/* $VF was: spr⅖“ */("杳矘盝颡舫穇閭籆埒Ｇ")).append(s).toString());
      }
   }

   @sprtea
   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u2020_;
   }

   private sprfyn(String name, int value) {
      this.spr_u2018_ = name;
      this.spr_u203C_ = spr_u201D_++;
      this.spr_u201C_ = value;
   }
}
