package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprxco {
   @sprtea
   public int spr_u00AE_;
   @sprtea
   public static sprxco spr_u00A9_ = new sprxco(sprrcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("DFRP79"), 4, 16);
   @sprtea
   public static sprxco spr_u2019_ = new sprxco(sprbwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("OTYB5"), 3, 8);
   private int spr_u00B6_;
   @sprtea
   public static sprxco spr_u201C_ = new sprxco(sprrcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("MO[Y>"), 0, 1);
   @sprtea
   public static sprxco spr_u2018_ = new sprxco(sprbwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("OTYB?"), 1, 2);
   private int spr_u2020_;
   private String spr_u2026_;
   private static sprdz spr_u203C_ = new sprvrx();
   private static int spr_u201D_ = 0;
   @sprtea
   public static sprxco spr_u2031_ = new sprxco(sprrcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("MO[Y;"), 2, 4);

   @sprtea
   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u2020_;
   }

   @sprtea
   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u203C_;
   }

   @sprtea
   public static sprxco spr_u2154__u21C6_/* $VF was: spr⅔⇆ */(int i) {
      switch (i) {
         case 1:

            return spr_u201C_;
         case 2:
            return spr_u2018_;
         case 4:
            return spr_u2031_;
         case 8:
            return spr_u2019_;
         case 16:
            return spr_u00A9_;
         default:
            throw new IllegalArgumentException(sprbwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("毒丧颁艿逇遞佢甥皙佀敭！朔故友倱丧７,！/！)！%！,;"));
      }
   }

   @sprtea
   public static sprxco spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      return !sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0
         ? spr_u2154__u21C6_/* $VF was: spr⅔⇆ */(Integer.parseInt(s))
         : spr_u201C_;
   }

   @Override
   public String toString() {
      return sprpkja.spr_u2554__u2444__uFEFF__u2014_/* $VF was: spr╔⑄﻿— */(this.spr_u00B6_);
   }

   static {
      spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u201C_);
      spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2018_);
      spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2031_);
      spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2019_);
      spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u00A9_);
   }

   @sprtea
   public static sprxco spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u203C_.iterator();

      while (iterator.hasNext()) {
         sprxco sprxco;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprxco = (sprxco)iterator.next()).spr_u2026_, s)) {
            return sprxco;
         }
      }

      throw new IllegalArgumentException(s);
   }

   @sprtea
   public int spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u00B6_;
   }

   @sprtea
   public sprxco(String s, int i, int j) {
      this.spr_u00B6_ = j;
      this.spr_u2026_ = s;
      this.spr_u2020_ = spr_u201D_++;
      this.spr_u00AE_ = i;
   }
}
