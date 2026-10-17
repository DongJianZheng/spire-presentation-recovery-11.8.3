package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprqho {
   @sprtea
   private sprqho(String name, int value) {
      this.spr_u00B6_ = name;
      spr_u203C_++;
      this.spr_u2020_ = spr_u203C_;
      this.spr_u2031_ = value;
   }

   public static sprqho spr_u2019_ = new sprqho(sprgmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("m6E<A"), 0);
   private String spr_u00B6_;
   private static final sprusca spr_u201C_;
   @sprtea
   public static sprqho spr_u2018_ = new sprqho(sprgmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("r2@>K"), 2);
   private int spr_u2020_;
   private static sprdz spr_u2026_ = new sprvrx();
   private static int spr_u203C_ = 0;
   @sprtea
   public static sprqho spr_u201D_ = new sprqho(sprtmha.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\bJ\u0014A"), 1);
   @sprtea
   public int spr_u2031_;

   @sprtea
   public static sprqho spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u2026_.iterator();

      while (iterator.hasNext()) {
         sprqho sprqho;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprqho = (sprqho)iterator.next()).spr_u00B6_, s)) {
            return sprqho;
         }
      }

      throw new IllegalArgumentException(s);
   }

   @sprtea
   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u2026_;
   }

   static {
      spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2019_);
      spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u201D_);
      spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2018_);
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = sprtmha.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0010O\u001aK");
      astring[1] = sprgmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("e.@2K");
      astring[2] = sprtmha.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u0014J\u0018A");
      spr_u201C_ = new sprusca(astring);
   }

   @sprtea
   public static sprqho spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      switch (spr_u201C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:

            return spr_u2019_;
         case 1:
            return spr_u201D_;
         case 2:
            return spr_u2018_;
         default:
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprgmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("夾嫉佷桧弫乖攋捚＾")).append(s).toString());
      }
   }

   @Override
   public String toString() {
      return this.spr_u00B6_;
   }

   @sprtea
   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u2020_;
   }
}
