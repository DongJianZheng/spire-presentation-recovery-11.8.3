package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprgzn {
   private static final sprusca spr_u00AE_;
   @sprtea
   public static sprgzn spr_u00A9_ = new sprgzn(sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eb"), 1, 1);
   private String spr_u2019_;
   private int spr_u00B6_;
   private static int spr_u201C_ = 0;
   @sprtea
   public static sprgzn spr_u2018_ = new sprgzn(sprceea.spr_u2156__u201C_/* $VF was: spr⅖“ */("Hz"), 0, 0);
   @sprtea
   public int spr_u2020_;
   private int spr_u2026_;
   private static sprdz spr_u203C_ = new sprvrx();
   @sprtea
   public static sprgzn spr_u201D_ = new sprgzn(sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e`"), 3, 3);
   @sprtea
   public static sprgzn spr_u2031_ = new sprgzn(sprceea.spr_u2156__u201C_/* $VF was: spr⅖“ */("Hx"), 2, 2);

   @sprtea
   public static sprgzn spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u203C_.iterator();

      while (iterator.hasNext()) {
         sprgzn sprgzn;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprgzn = (sprgzn)iterator.next()).spr_u2019_, s)) {
            return sprgzn;
         }
      }

      throw new IllegalArgumentException(s);
   }

   @sprtea
   public sprgzn(String s, int i, int j) {
      this.spr_u00B6_ = j;
      this.spr_u2019_ = s;
      this.spr_u2026_ = spr_u201C_++;
      this.spr_u2020_ = i;
   }

   static {
      spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2018_);
      spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u00A9_);
      spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2031_);
      spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u201D_);
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "";
      astring[1] = "0";
      astring[2] = "1";
      astring[3] = sprceea.spr_u2156__u201C_/* $VF was: spr⅖“ */("x");
      astring[4] = sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("`");
      spr_u00AE_ = new sprusca(astring);
   }

   @sprtea
   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u2026_;
   }

   @sprtea
   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u203C_;
   }

   @Override
   public String toString() {
      return Integer.toString(this.spr_u00B6_);
   }

   @sprtea
   public static sprgzn spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      s = sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) ? "" : sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
      switch (spr_u00AE_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:
         case 1:

            return spr_u2018_;
         case 2:
            return spr_u00A9_;
         case 3:
            return spr_u2031_;
         case 4:
            return spr_u201D_;
         default:
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprceea.spr_u2156__u201C_/* $VF was: spr⅖“ */("杠矲盎轣绵廡锵纨旳吆晥吱纭绺纒刡簱垜ｐ")).append(s).toString());
      }
   }
}
