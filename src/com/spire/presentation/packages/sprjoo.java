package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprjoo {
   private static int spr_u00A9_ = 0;
   @sprtea
   public static sprjoo spr_u2019_ = new sprjoo("Normal", 0);
   private static sprdz spr_u00B6_ = new sprvrx();
   private int spr_u201C_;
   @sprtea
   public static sprjoo spr_u2018_ = new sprjoo(sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("`}@DVcDC@A"), 2);
   @sprtea
   public static sprjoo spr_u2020_ = new sprjoo(sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("`~DT_ZKV"), 3);
   private String spr_u2026_;
   private static final sprusca spr_u203C_;
   @sprtea
   public static sprjoo spr_u201D_ = new sprjoo(sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("vg\\JX"), 1);
   @sprtea
   public int spr_u2031_;

   static {
      spr_u00B6_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2019_);
      spr_u00B6_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u201D_);
      spr_u00B6_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2018_);
      spr_u00B6_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2020_);
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "Normal";
      astring[1] = sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("vg\\JX");
      astring[2] = sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("`}@DVcDC@A");
      astring[3] = sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("`~DT_ZKV");
      spr_u203C_ = new sprusca(astring);
   }

   @sprtea
   public static sprjoo spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      s = sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) ? "" : sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
      switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:

            return spr_u2019_;
         case 1:
            return spr_u201D_;
         case 2:
            return spr_u2018_;
         case 3:
            return spr_u2020_;
         default:
            return spr_u2019_;
      }
   }

   public static sprjoo spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u00B6_.iterator();

      while (iterator.hasNext()) {
         sprjoo sprjoo;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprjoo = (sprjoo)iterator.next()).spr_u2026_, s)) {
            return sprjoo;
         }
      }

      throw new IllegalArgumentException(s);
   }

   @sprtea
   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u00B6_;
   }

   @sprtea
   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u201C_;
   }

   @Override
   public String toString() {
      return this.spr_u2026_;
   }

   private sprjoo(String name, int value) {
      this.spr_u2026_ = name;
      this.spr_u201C_ = value;
      this.spr_u2031_ = spr_u00A9_++;
   }
}
