package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprszn {
   private static sprdz spr_u2019_ = new sprvrx();
   private int spr_u00B6_;
   private static final sprusca spr_u201C_;
   @sprtea
   private sprszn(String name, int value) {
      this.spr_u2031_ = name;
      this.spr_u201D_++;
      this.spr_u2026_ = this.spr_u201D_;
      this.spr_u00B6_ = value;
   }

   public static sprszn spr_u2018_ = new sprszn(sprktk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002F6O5@$"), 2);
   @sprtea
   public static sprszn spr_u2020_ = new sprszn(sproyh.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u001ff\u001fw\u000e"), 1);
   @sprtea
   public int spr_u2026_;
   @sprtea
   public static sprszn spr_u203C_ = new sprszn(sprktk.spr_u2156__u201C_/* $VF was: spr⅖“ */("g9Q5@$"), 0);
   private static int spr_u201D_ = 0;
   private String spr_u2031_;

   @sprtea
   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u2019_;
   }

   static {
      spr_u2019_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u203C_);
      spr_u2019_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2020_);
      spr_u2019_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2018_);
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "";
      astring[1] = sproyh.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\u0013d\u001fu\u000e");
      astring[2] = sprktk.spr_u2156__u201C_/* $VF was: spr⅖“ */("q5S5B$");
      astring[3] = sproyh.spr_u2156__u201C_/* $VF was: spr⅖“ */("(s\u001cz\u001fu\u000e");
      spr_u201C_ = new sprusca(astring);
   }

   @sprtea
   public static sprszn spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u2019_.iterator();

      while (iterator.hasNext()) {
         sprszn sprszn;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprszn = (sprszn)iterator.next()).spr_u2031_, s)) {
            return sprszn;
         }
      }

      throw new IllegalArgumentException(s);
   }

   @sprtea
   public static sprszn spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      s = sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) ? "" : sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
      switch (spr_u201C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:
         case 1:

            return spr_u203C_;
         case 2:
            return spr_u2020_;
         case 3:
            return spr_u2018_;
         default:
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprktk.spr_u2156__u201C_/* $VF was: spr⅖“ */("佮缾渳厈绻剦皧早弬ｊ")).append(s).toString());
      }
   }

   @sprtea
   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u00B6_;
   }

   @Override
   public String toString() {
      return this.spr_u2031_;
   }
}
