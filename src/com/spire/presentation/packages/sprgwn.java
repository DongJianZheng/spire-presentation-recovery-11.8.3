package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprgwn {
   @sprtea
   public int spr_u00A9_;
   private int spr_u2019_;
   @sprtea
   public static sprgwn spr_u00B6_ = new sprgwn(sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u001d\u0010\u001f\u0012,FKG"), 2, 180);
   @sprtea
   public static sprgwn spr_u201C_ = new sprgwn(sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u001d\u0010\u001f\u0012,G"), 0, 0);
   private static sprdz spr_u2018_ = new sprvrx();
   @sprtea
   public static sprgwn spr_u2020_ = new sprgwn(sprkiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y!\u007f#}\u0010!\u007f"), 1, 90);
   private String spr_u2026_;
   @sprtea
   public static sprgwn spr_u203C_ = new sprgwn(sprkiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000ev(t*G}/\u007f"), 3, 270);
   private static int spr_u201D_ = 0;
   private Integer spr_u2031_;

   @sprtea
   public static sprgwn spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) || sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() == 0) {
         s = "0";
      }

      if (!"0".equals(s) && !"".equals(s)) {
         if (sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("JG").equals(s)) {
            return spr_u2020_;
         } else if (sprkiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("~ \u007f").equals(s)) {
            return spr_u00B6_;
         } else if (sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("EDG").equals(s)) {
            return spr_u203C_;
         } else {
            throw new NumberFormatException(new StringBuilder().insert(0, sprkiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("来矽斄轴覝庾ｕ")).append(s).toString());
         }
      } else {
         return spr_u201C_;
      }
   }

   @sprtea
   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u2019_;
   }

   @sprtea
   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u2018_;
   }

   @sprtea
   public static sprgwn spr_u2535__u250E_/* $VF was: spr┵┎ */(Integer integer) {
      return spr_u2544__u201C_/* $VF was: spr╄“ */(integer.toString());
   }

   @sprtea
   public static sprgwn spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u2018_.iterator();

      while (iterator.hasNext()) {
         sprgwn sprgwn;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprgwn = (sprgwn)iterator.next()).spr_u2026_, s)) {
            return sprgwn;
         }
      }

      throw new IllegalArgumentException(s);
   }

   @sprtea
   public sprgwn(String s, int i, int j) {
      this.spr_u2031_ = j;
      this.spr_u2026_ = s;
      this.spr_u2019_ = spr_u201D_++;
      this.spr_u00A9_ = i;
   }

   static {
      spr_u2018_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u201C_);
      spr_u2018_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2020_);
      spr_u2018_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u00B6_);
      spr_u2018_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u203C_);
   }

   @Override
   public String toString() {
      return this.spr_u2031_.toString();
   }
}
