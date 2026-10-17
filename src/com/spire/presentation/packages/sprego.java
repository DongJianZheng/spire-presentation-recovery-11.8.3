package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprego {
   private String spr_u2019_;
   @sprtea
   public static sprego spr_u00B6_ = new sprego(spridc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019e"), 1);
   private static sprdz spr_u201C_ = new sprvrx();
   @sprtea
   public static sprego spr_u2018_ = new sprego(sprasg.spr_u2156__u201C_/* $VF was: spr⅖“ */("cviyk"), 2);
   @sprtea
   public static sprego spr_u2020_ = new sprego(sprasg.spr_u2156__u201C_/* $VF was: spr⅖“ */("~o"), 0);
   private static final sprusca spr_u2026_;
   private static int spr_u203C_ = 0;
   private int spr_u201D_;
   @sprtea
   public int spr_u2031_;

   @sprtea
   public static sprego spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u201C_.iterator();

      while (iterator.hasNext()) {
         sprego sprego;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprego = (sprego)iterator.next()).spr_u2019_, s)) {
            return sprego;
         }
      }

      throw new IllegalArgumentException(s);
   }

   @Override
   public String toString() {
      return this.spr_u2019_;
   }

   @sprtea
   public static sprego spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      s = sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) ? "" : sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
      switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:

            return spr_u2020_;
         case 1:
            return spr_u00B6_;
         case 2:
            return spr_u2018_;
         default:
            throw new IllegalArgumentException(new StringBuilder().insert(0, spridc.spr_u2156__u201C_/* $VF was: spr⅖“ */("杣矏簲垡仂仜ｓ\n")).append(s).toString());
      }
   }

   @sprtea
   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u201D_;
   }

   @sprtea
   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u201C_;
   }

   static {
      spr_u201C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2020_);
      spr_u201C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u00B6_);
      spr_u201C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2018_);
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = spridc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\re");
      astring[1] = sprasg.spr_u2156__u201C_/* $VF was: spr⅖“ */("jo");
      astring[2] = spridc.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u0005c\na");
      spr_u2026_ = new sprusca(astring);
   }

   private sprego(String name, int value) {
      this.spr_u2019_ = name;
      this.spr_u2031_ = spr_u203C_++;
      this.spr_u201D_ = value;
   }
}
