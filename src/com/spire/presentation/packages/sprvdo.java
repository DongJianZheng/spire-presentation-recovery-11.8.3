package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprvdo {
   private String spr_u2046_;
   @sprtea
   public Integer spr_u2122_;
   private static int spr_u2021_ = 0;
   @sprtea
   public static sprvdo spr_u2022_ = new sprvdo(sprjoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\r(b*"), 1, 200);
   @sprtea
   public static sprvdo spr_u00AE_ = new sprvdo(spregm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\rdbg"), 2, 300);
   private static sprdz spr_u00A9_ = new sprvrx();
   @sprtea
   public static sprvdo spr_u2019_ = new sprvdo(sprjoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\r\"b*"), 7, 800);
   @sprtea
   public static sprvdo spr_u00B6_ = new sprvdo(spregm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\rfbg"), 0, 100);
   @sprtea
   public static sprvdo spr_u201C_ = new sprvdo(sprjoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\r,b*"), 5, 600);
   @sprtea
   public int spr_u2018_;
   @sprtea
   public static sprvdo spr_u2020_ = new sprvdo(sprjoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\r.b*"), 3, 400);
   @sprtea
   public static sprvdo spr_u2026_ = new sprvdo(spregm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\rbbg"), 4, 500);
   private int spr_u203C_;
   @sprtea
   public static sprvdo spr_u201D_ = new sprvdo(spregm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\rnbg"), 8, 900);
   @sprtea
   public static sprvdo spr_u2031_ = new sprvdo(spregm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\r`bg"), 6, 700);

   @sprtea
   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public static sprvdo spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) || sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() == 0) {
         s = sprjoca.spr_u2156__u201C_/* $VF was: spr⅖“ */(".b*");
      }

      if (spregm.spr_u2156__u201C_/* $VF was: spr⅖“ */("fbg").equals(s)) {
         return spr_u00B6_;
      } else if (sprjoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("(b*").equals(s)) {
         return spr_u2022_;
      } else if (spregm.spr_u2156__u201C_/* $VF was: spr⅖“ */("dbg").equals(s)) {
         return spr_u00AE_;
      } else if (sprjoca.spr_u2156__u201C_/* $VF was: spr⅖“ */(".b*").equals(s)) {
         return spr_u2020_;
      } else if (spregm.spr_u2156__u201C_/* $VF was: spr⅖“ */("bbg").equals(s)) {
         return spr_u2026_;
      } else if (sprjoca.spr_u2156__u201C_/* $VF was: spr⅖“ */(",b*").equals(s)) {
         return spr_u201C_;
      } else if (spregm.spr_u2156__u201C_/* $VF was: spr⅖“ */("`bg").equals(s)) {
         return spr_u2031_;
      } else if (sprjoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"b*").equals(s)) {
         return spr_u2019_;
      } else if (spregm.spr_u2156__u201C_/* $VF was: spr⅖“ */("nbg").equals(s)) {
         return spr_u201D_;
      } else {
         throw new NumberFormatException(new StringBuilder().insert(0, sprjoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("镋诵盖斝嬅寣谳皞糅络偮\uff00")).append(s).toString());
      }
   }

   @sprtea
   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u00A9_;
   }

   @Override
   public String toString() {
      return sprpkja.spr_u2554__u2444__uFEFF__u2014_/* $VF was: spr╔⑄﻿— */(this.spr_u2122_);
   }

   @sprtea
   public sprvdo(String s, int i, Integer integer) {
      this.spr_u2122_ = integer;
      this.spr_u2046_ = s;
      this.spr_u203C_ = spr_u2021_++;
      this.spr_u2018_ = i;
   }

   @sprtea
   public static sprvdo spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u00A9_.iterator();

      while (iterator.hasNext()) {
         sprvdo sprvdo;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprvdo = (sprvdo)iterator.next()).spr_u2046_, s)) {
            return sprvdo;
         }
      }

      throw new IllegalArgumentException(s);
   }

   @sprtea
   public Integer spr_u322F__u20E0__u250E_/* $VF was: spr㈯⃠┎ */() {
      return this.spr_u2122_;
   }

   static {
      spr_u00A9_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u00B6_);
      spr_u00A9_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2022_);
      spr_u00A9_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u00AE_);
      spr_u00A9_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2020_);
      spr_u00A9_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2026_);
      spr_u00A9_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u201C_);
      spr_u00A9_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2031_);
      spr_u00A9_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2019_);
      spr_u00A9_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u201D_);
   }

   @sprtea
   public static sprvdo spr_u2154__u21C6_/* $VF was: spr⅔⇆ */(int i) {
      return spr_u2544__u201C_/* $VF was: spr╄“ */(Integer.toString(i));
   }
}
