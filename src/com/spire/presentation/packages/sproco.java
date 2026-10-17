package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sproco {
   @sprtea
   public static sproco spr_u2019_ = new sproco(sprssa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012554$"), 1);
   private int spr_u00B6_;
   @sprtea
   public int spr_u201C_;
   @sprtea
   public static sproco spr_u2018_ = new sproco(sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fuYe^a"), 2);
   private String spr_u2020_;
   @sprtea
   public static sproco spr_u2026_ = new sproco(sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("nqXp"), 0);
   private static final sprusca spr_u203C_;
   private static sprdz spr_u201D_ = new sprvrx();
   private static int spr_u2031_ = 0;

   @sprtea
   public static sproco spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      s = sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) ? "" : sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
      switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:
         case 1:

            return spr_u2026_;
         case 2:
            return spr_u2019_;
         case 3:
            return spr_u2018_;
         default:
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprssa.spr_u2156__u201C_/* $VF was: spr⅖“ */("杪瞿盄绥窯烣桷录ｚ")).append(s).toString());
      }
   }

   @sprtea
   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u00B6_;
   }

   @sprtea
   public static sproco spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u201D_.iterator();

      while (iterator.hasNext()) {
         sproco sproco;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sproco = (sproco)iterator.next()).spr_u2020_, s)) {
            return sproco;
         }
      }

      throw new IllegalArgumentException(s);
   }

   static {
      spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2026_);
      spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2019_);
      spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2018_);
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "";
      astring[1] = sprssa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00185.4");
      astring[2] = sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("VCqB`");
      astring[3] = sprssa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t1/!(%");
      spr_u203C_ = new sprusca(astring);
   }

   @Override
   public String toString() {
      return this.spr_u2020_;
   }

   @sprtea
   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u201D_;
   }

   private sproco(String name, int value) {
      this.spr_u2020_ = name;
      this.spr_u00B6_ = value;
      this.spr_u201C_ = spr_u2031_++;
   }
}
