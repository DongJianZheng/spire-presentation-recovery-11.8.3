package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprwfo {
   private static final sprusca spr_u00AE_;
   @sprtea
   public static sprwfo spr_u00A9_ = new sprwfo(sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("osKz"), 1);
   private static sprdz spr_u2019_ = new sprvrx();
   @sprtea
   public int spr_u00B6_;
   @sprtea
   public static sprwfo spr_u201C_ = new sprwfo(sprigf.spr_u2156__u201C_/* $VF was: spr⅖“ */("uvZwQvZwI"), 2);
   private static int spr_u2018_ = 0;
   @sprtea
   public static sprwfo spr_u2020_ = new sprwfo(sprigf.spr_u2156__u201C_/* $VF was: spr⅖“ */("j~IzOr\\mV"), 4);
   private int spr_u2026_;
   @sprtea
   public static sprwfo spr_u203C_ = new sprwfo(sprigf.spr_u2156__u201C_/* $VF was: spr⅖“ */("STqV"), 0);
   @sprtea
   public static sprwfo spr_u201D_ = new sprwfo(sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("AKsRb"), 3);
   private String spr_u2031_;

   @sprtea
   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u2026_;
   }

   @sprtea
   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u2019_;
   }

   @sprtea
   public static sprwfo spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u2019_.iterator();

      while (iterator.hasNext()) {
         sprwfo sprwfo;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprwfo = (sprwfo)iterator.next()).spr_u2031_, s)) {
            return sprwfo;
         }
      }

      throw new IllegalArgumentException(s);
   }

   static {
      spr_u2019_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u203C_);
      spr_u2019_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u00A9_);
      spr_u2019_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u201C_);
      spr_u2019_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u201D_);
      spr_u2019_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2020_);
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("s{Qy");
      astring[1] = sprigf.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\\kU");
      astring[2] = sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZVuW~VuWf");
      astring[3] = sprigf.spr_u2156__u201C_/* $VF was: spr⅖“ */("nk\\rM");
      astring[4] = sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("E^fZ`RsMy");
      spr_u00AE_ = new sprusca(astring);
   }

   @sprtea
   public static sprwfo spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      switch (spr_u00AE_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:

            return spr_u203C_;
         case 1:
            return spr_u00A9_;
         case 2:
            return spr_u201C_;
         case 3:
            return spr_u201D_;
         case 4:
            return spr_u2020_;
         default:
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprigf.spr_u2156__u201C_/* $VF was: spr⅖“ */("朵矘皛法釕籆垔叫倣Ｇ")).append(s).toString());
      }
   }

   @Override
   public String toString() {
      return this.spr_u2031_;
   }

   private sprwfo(String name, int value) {
      this.spr_u2031_ = name;
      this.spr_u2026_ = value;
      this.spr_u00B6_ = spr_u2018_++;
   }
}
