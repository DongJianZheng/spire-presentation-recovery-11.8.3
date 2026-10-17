package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprqun {
   private int spr_u2019_;
   @sprtea
   public int spr_u00B6_;
   @sprtea
   public static sprqun spr_u201C_ = new sprqun(sprnoq.spr_u2156__u201C_/* $VF was: spr⅖“ */("zr"), 2, 2);
   private static int spr_u2018_ = 0;
   private String spr_u2020_;
   private static sprdz spr_u2026_ = new sprvrx();
   @sprtea
   public static sprqun spr_u203C_ = new sprqun(spruab.spr_u2156__u201C_/* $VF was: spr⅖“ */(",8"), 1, 1);
   @sprtea
   public static sprqun spr_u201D_ = new sprqun(sprnoq.spr_u2156__u201C_/* $VF was: spr⅖“ */("zp"), 0, 0);
   private int spr_u2031_;

   @sprtea
   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u2026_;
   }

   @Override
   public String toString() {
      return sprpkja.spr_u2554__u2444__uFEFF__u2014_/* $VF was: spr╔⑄﻿— */(this.spr_u2019_);
   }

   @sprtea
   public sprqun(String s, int i, int j) {
      this.spr_u2019_ = j;
      this.spr_u2020_ = s;
      this.spr_u2031_ = spr_u2018_++;
      this.spr_u00B6_ = i;
   }

   @sprtea
   public static sprqun spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u2026_.iterator();

      while (iterator.hasNext()) {
         sprqun sprqun;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprqun = (sprqun)iterator.next()).spr_u2020_, s)) {
            return sprqun;
         }
      }

      throw new IllegalArgumentException(s);
   }

   static {
      spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u201D_);
      spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u203C_);
      spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u201C_);
   }

   @sprtea
   public static sprqun spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) || sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() == 0) {
         s = "";
      }

      if ("0".equals(s) || "".equals(s)) {
         return spr_u201D_;
      } else if ("1".equals(s)) {
         return spr_u203C_;
      } else if (spruab.spr_u2156__u201C_/* $VF was: spr⅖“ */(";").equals(s)) {
         return spr_u201C_;
      } else {
         throw new IllegalArgumentException(new StringBuilder().insert(0, sprnoq.spr_u2156__u201C_/* $VF was: spr⅖“ */("杪矀盄丬覒印儃刢挢皡旹吴桇忲ｚ")).append(s).toString());
      }
   }

   @sprtea
   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u2031_;
   }
}
