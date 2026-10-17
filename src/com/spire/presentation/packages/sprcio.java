package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprcio {
   @sprtea
   public static sprcio spr_u00B6_ = new sprcio(sprqyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("zlP`rdQ`"), 0);
   private static sprdz spr_u201C_ = new sprvrx();
   @sprtea
   public static sprcio spr_u2018_ = new sprcio(sprchk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"s\u0005H\u000fh\ny"), 1);
   private static final sprusca spr_u2020_;
   private String spr_u2026_;
   @sprtea
   public int spr_u203C_;
   private int spr_u201D_;
   private static int spr_u2031_ = 0;

   @Override
   public String toString() {
      return this.spr_u2026_;
   }

   @sprtea
   public static sprcio spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u201C_.iterator();

      while (iterator.hasNext()) {
         sprcio sprcio;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprcio = (sprcio)iterator.next()).spr_u2026_, s)) {
            return sprcio;
         }
      }

      throw new IllegalArgumentException(s);
   }

   @sprtea
   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u201C_;
   }

   static {
      spr_u201C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u00B6_);
      spr_u201C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2018_);
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = sprqyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("zlP`rdQ`");
      astring[1] = sprchk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"s\u0005H\u000fh\ny");
      spr_u2020_ = new sprusca(astring);
   }

   @sprtea
   public static sprcio spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      if (!sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0) {
         switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
            case 0:

               return spr_u00B6_;
            case 1:
               return spr_u2018_;
            default:
               throw new IllegalArgumentException(new StringBuilder().insert(0, sprqyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("朖矠皸栂颤栊昂礿樝弊Ｆ%")).append(s).toString());
         }
      } else {
         return spr_u00B6_;
      }
   }

   @sprtea
   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u201D_;
   }


   private sprcio(java.lang.String arg0, int arg1) {
      super();
      this.spr_u2026_ = arg0;
      int recoveredValue0 = com.spire.presentation.packages.sprcio.spr_u2031_;
      int recoveredValue1 = (recoveredValue0 + 1);
      com.spire.presentation.packages.sprcio.spr_u2031_ = recoveredValue1;
      this.spr_u201D_ = recoveredValue0;
      this.spr_u203C_ = arg1;
      return;
   }
}
