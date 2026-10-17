package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprtvn {
   @sprtea
   public static sprtvn spr_u201C_ = new sprtvn(sprspo.spr_u2156__u201C_/* $VF was: spr⅖“ */("JIx@"), 0);
   @sprtea
   public int spr_u2018_;
   private int spr_u2020_;
   @sprtea
   public static sprtvn spr_u2026_ = new sprtvn(sprsno.spr_u2156__u201C_/* $VF was: spr⅖“ */("y[M\\"), 1);
   private static int spr_u203C_ = 0;
   private static sprdz spr_u201D_ = new sprvrx();
   private String spr_u2031_;

   @sprtea
   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u2020_;
   }

   @sprtea
   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u201D_;
   }

   @sprtea
   public static sprtvn spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      s = sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) ? "" : sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
      if ("".equals(s) || sprsno.spr_u2156__u201C_/* $VF was: spr⅖“ */("yWK^").equals(s)) {
         return spr_u201C_;
      } else if (sprspo.spr_u2156__u201C_/* $VF was: spr⅖“ */("JE~B").equals(s)) {
         return spr_u2026_;
      } else {
         throw new IllegalArgumentException(new StringBuilder().insert(0, sprsno.spr_u2156__u201C_/* $VF was: spr⅖“ */("朘矏皶答吿芨炋皮籉垡Ｈ")).append(s).toString());
      }
   }

   static {
      spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u201C_);
      spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2026_);
   }

   @sprtea
   public static sprtvn spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u201D_.iterator();

      while (iterator.hasNext()) {
         sprtvn sprtvn;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprtvn = (sprtvn)iterator.next()).spr_u2031_, s)) {
            return sprtvn;
         }
      }

      throw new IllegalArgumentException(s);
   }

   @Override
   public String toString() {
      return this.spr_u2031_;
   }


   private sprtvn(java.lang.String arg0, int arg1) {
      super();
      this.spr_u2031_ = arg0;
      int recoveredValue0 = com.spire.presentation.packages.sprtvn.spr_u203C_;
      int recoveredValue1 = (recoveredValue0 + 1);
      com.spire.presentation.packages.sprtvn.spr_u203C_ = recoveredValue1;
      this.spr_u2020_ = recoveredValue0;
      this.spr_u2018_ = arg1;
      return;
   }
}
