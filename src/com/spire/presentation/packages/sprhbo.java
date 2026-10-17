package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprhbo {
   private int spr_u2019_;
   private String spr_u00B6_;
   @sprtea
   public static sprhbo spr_u201C_ = new sprhbo(sprjgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("]r}Gvo|"), 0, sprrol.spr_u2156__u201C_/* $VF was: spr⅖“ */("G`gUl}f"));
   @sprtea
   public int spr_u2018_;
   private static final sprusca spr_u2020_;
   @sprtea
   public static sprhbo spr_u2026_ = new sprhbo(sprjgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Xex}0\\yw"), 1, sprrol.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u007fjg\"Fkm"));
   private static sprdz spr_u203C_ = new sprvrx();
   private String spr_u201D_;
   private static int spr_u2031_ = 0;

   @Override
   public String toString() {
      return this.spr_u201D_;
   }

   @sprtea
   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u203C_;
   }

   @sprtea
   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u2019_;
   }

   @sprtea
   public static sprhbo spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u203C_.iterator();

      while (iterator.hasNext()) {
         sprhbo sprhbo;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprhbo = (sprhbo)iterator.next()).spr_u00B6_, s)) {
            return sprhbo;
         }
      }

      throw new IllegalArgumentException(s);
   }

   @sprtea
   public sprhbo(String s, int i, String s1) {
      this.spr_u201D_ = s;
      this.spr_u00B6_ = s1;
      this.spr_u2019_ = spr_u2031_++;
      this.spr_u2018_ = i;
   }

   static {
      spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u201C_);
      spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2026_);
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "";
      astring[1] = sprjgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("]r}Gvo|");
      astring[2] = sprrol.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u007fjg\"Fkm");
      spr_u2020_ = new sprusca(astring);
   }

   @sprtea
   public static sprhbo spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      s = sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) ? "" : sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
      switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:
         case 1:

            return spr_u201C_;
         case 2:
            return spr_u2026_;
         default:
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprjgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("朹矸皗団影皙塸兘觗刄籨垖）")).append(s).toString());
      }
   }
}
