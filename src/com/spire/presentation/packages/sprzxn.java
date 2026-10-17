package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprzxn {
   private sprzxn(String name, int value) {
      this.spr_u201D_ = name;
      this.spr_u203C_ = spr_u00AE_++;
      this.spr_u2019_ = value;
   }

   @sprtea
   public static sprzxn spr_u2022_ = new sprzxn("symbol", 0);
   private static int spr_u00AE_ = 0;
   @sprtea
   public static sprzxn spr_u00A9_ = new sprzxn(sprmwd.spr_u2156__u201C_/* $VF was: spr⅖“ */("a4dh"), 2);
   @sprtea
   public int spr_u2019_;
   @sprtea
   public static sprzxn spr_u00B6_ = new sprzxn(sprmwd.spr_u2156__u201C_/* $VF was: spr⅖“ */("*b3p(m:"), 4);
   @sprtea
   public static sprzxn spr_u201C_ = new sprzxn(sprhty.spr_u2156__u201C_/* $VF was: spr⅖“ */("WeMkPRNdW"), 3);
   @sprtea
   public static sprzxn spr_u2018_ = new sprzxn(sprhty.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u007fG"), 1);
   private static sprdz spr_u2020_ = new sprvrx();
   @sprtea
   public static sprzxn spr_u2026_ = new sprzxn(sprmwd.spr_u2156__u201C_/* $VF was: spr⅖“ */("(m4`2g8"), 6);
   private int spr_u203C_;
   private String spr_u201D_;
   @sprtea
   public static sprzxn spr_u2031_ = new sprzxn(sprhty.spr_u2156__u201C_/* $VF was: spr⅖“ */("NbLlF"), 5);

   @sprtea
   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public static sprzxn spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u2020_.iterator();

      while (iterator.hasNext()) {
         sprzxn sprzxn;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprzxn = (sprzxn)iterator.next()).spr_u201D_, s)) {
            return sprzxn;
         }
      }

      throw new IllegalArgumentException(s);
   }

   @sprtea
   public static sprzxn spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      s = sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) ? "" : sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
      if ("symbol".equals(s)) {
         return spr_u2022_;
      } else if (sprhty.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u007fG").equals(s)) {
         return spr_u2018_;
      } else if (sprmwd.spr_u2156__u201C_/* $VF was: spr⅖“ */("a4dh").equals(s)) {
         return spr_u00A9_;
      } else if (sprhty.spr_u2156__u201C_/* $VF was: spr⅖“ */("WeMkP NdW").equals(s)) {
         return spr_u201C_;
      } else if (sprmwd.spr_u2156__u201C_/* $VF was: spr⅖“ */("*b3p(m:").equals(s)) {
         return spr_u00B6_;
      } else if (sprhty.spr_u2156__u201C_/* $VF was: spr⅖“ */("NbLlF").equals(s)) {
         return spr_u2031_;
      } else if (!sprmwd.spr_u2156__u201C_/* $VF was: spr⅖“ */("(m4`2g8").equals(s) && !"".equals(s)) {
         throw new IllegalArgumentException(new StringBuilder().insert(0, sprhty.spr_u2156__u201C_/* $VF was: spr⅖“ */("朎矨皠孚彆透甌皉孳笫刢籶＾")).append(s).toString());
      } else {
         return spr_u2026_;
      }
   }

   @sprtea
   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u2020_;
   }

   @Override
   public String toString() {
      return this == spr_u201C_ ? sprmwd.spr_u2156__u201C_/* $VF was: spr⅖“ */(".k4e).7j.") : super.toString();
   }

   static {
      spr_u2020_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2022_);
      spr_u2020_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2018_);
      spr_u2020_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u00A9_);
      spr_u2020_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u201C_);
      spr_u2020_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u00B6_);
      spr_u2020_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2031_);
      spr_u2020_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2026_);
   }
}
