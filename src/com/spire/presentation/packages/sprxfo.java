package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprxfo {
   @sprtea
   public static sprxfo spr_u00A9_ = new sprxfo(sprtbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("o$]\u001f"), 4);
   @sprtea
   public int spr_u2019_;
   @sprtea
   public static sprxfo spr_u00B6_ = new sprxfo(sprtbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015p\u0017"), 0);
   private String spr_u201C_;
   @sprtea
   public static sprxfo spr_u2018_ = new sprxfo(sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\.n"), 1);
   @sprtea
   public static sprxfo spr_u2020_ = new sprxfo(sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001s3L"), 3);
   private static int spr_u2026_ = 0;
   private int spr_u203C_;
   private static sprdz spr_u201D_ = new sprvrx();
   @sprtea
   public static sprxfo spr_u2031_ = new sprxfo(sprtbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("o$]\u0005"), 2);

   @sprtea
   public static sprxfo spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      s = sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) ? "" : sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
      if (sprtbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015p\u0017").equals(s)) {
         return spr_u00B6_;
      } else if (sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\.n").equals(s)) {
         return spr_u2018_;
      } else if (sprtbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("o$]\u0005").equals(s)) {
         return spr_u2031_;
      } else if (sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001s3L").equals(s)) {
         return spr_u2020_;
      } else if (sprtbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("o$]\u001f").equals(s)) {
         return spr_u00A9_;
      } else {
         throw new IllegalArgumentException(new StringBuilder().insert(0, sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("朰瞢直桀匠垘籡埌\uff00")).append(s).toString());
      }
   }

   @sprtea
   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u201D_;
   }

   @sprtea
   public static sprxfo spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u201D_.iterator();

      while (iterator.hasNext()) {
         sprxfo sprxfo;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprxfo = (sprxfo)iterator.next()).spr_u201C_, s)) {
            return sprxfo;
         }
      }

      throw new IllegalArgumentException(s);
   }

   static {
      spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u00B6_);
      spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2018_);
      spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2031_);
      spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2020_);
      spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u00A9_);
   }

   @Override
   public String toString() {
      return this.spr_u201C_;
   }

   private sprxfo(String name, int value) {
      this.spr_u201C_ = name;
      this.spr_u2019_ = spr_u2026_++;
      this.spr_u203C_ = value;
   }
}
