package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprfun {
   private static final sprusca spr_u00A9_;
   @sprtea
   public static sprfun spr_u2019_ = new sprfun(sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u001fh1q\u0014\\\u001fs\u0005r\u001e"), 3);
   @sprtea
   public static sprfun spr_u00B6_ = new sprfun("Normal", 0);
   private static sprdz spr_u201C_ = new sprvrx();
   private String spr_u2018_;
   @sprtea
   public int spr_u2020_;
   private static int spr_u2026_ = 0;
   @sprtea
   public static sprfun spr_u203C_ = new sprfun(sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u001fs\u0005r\u001e"), 1);
   @sprtea
   public static sprfun spr_u201D_ = new sprfun(sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u007f\u0018"), 2);
   private int spr_u2031_;

   @Override
   public String toString() {
      return this.spr_u2018_;
   }

   @sprtea
   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public static sprfun spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      s = sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) ? "" : sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
      switch (spr_u00A9_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:
         case 1:

            return spr_u00B6_;
         case 2:
            return spr_u203C_;
         case 3:
            return spr_u201D_;
         case 4:
            return spr_u2019_;
         default:
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("机瞊皔羔轼纷刦攧枌ｵ")).append(s).toString());
      }
   }

   @sprtea
   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u201C_;
   }

   static {
      spr_u201C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u00B6_);
      spr_u201C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u203C_);
      spr_u201C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u201D_);
      spr_u201C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2019_);
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "";
      astring[1] = "Normal";
      astring[2] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u0000|\u001a}\u0001");
      astring[3] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"p\u0007");
      astring[4] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0000g.~\u000bS\u0000|\u001a}\u0001");
      spr_u00A9_ = new sprusca(astring);
   }

   @sprtea
   public static sprfun spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u201C_.iterator();

      while (iterator.hasNext()) {
         sprfun sprfun;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprfun = (sprfun)iterator.next()).spr_u2018_, s)) {
            return sprfun;
         }
      }

      throw new IllegalArgumentException(s);
   }

   private sprfun(String name, int value) {
      this.spr_u2018_ = name;
      this.spr_u2026_ = spr_u2026_ + 1;
      this.spr_u2031_ = value;
      this.spr_u2020_ = spr_u2026_ - 1;
   }
}
