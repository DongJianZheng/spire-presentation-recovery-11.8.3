package com.spire.presentation.packages;

@sprtea
public class sprtqo {
   private double spr_u2026_;
   private double spr_u203C_;
   private double spr_u201D_;
   private double spr_u2031_;

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u2031_ == 0.0 && this.spr_u203C_ == 0.0 && this.spr_u201D_ == 0.0 && this.spr_u2026_ == 0.0;
   }

   public boolean spr_u2588__u251B_/* $VF was: spr█┛ */() {
      return this.spr_u2031_ < 0.0 || this.spr_u203C_ < 0.0 || this.spr_u201D_ < 0.0 || this.spr_u2026_ < 0.0;
   }

   public static int spr_u2440__u251C_/* $VF was: spr⑀├ */(byte[] abyte, sprtqo sprtqo) {
      int i = sprsfp.spr_u252C__u2528_/* $VF was: spr┬┨ */(abyte).hashCode();
      int j = sprtqo != null && sprtqo.spr_u25A2__u251B_/* $VF was: spr▢┛ */() ? sprtqo.hashCode() : 0;
      return i ^ j;
   }

   public sprgeja spr_u2551__u251B_/* $VF was: spr║┛ */(sprgeja sprgeja) {
      double d0 = sprgeja.spr_u2580__u2509_/* $VF was: spr▀┉ */() + sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * this.spr_u2031_;
      double d1 = sprgeja.spr_u2580__u2509_/* $VF was: spr▀┉ */() + sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * (1.0 - this.spr_u203C_);
      double d2 = sprgeja.spr_u250E__u250A_/* $VF was: spr┎┊ */() + sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * this.spr_u201D_;
      double d3 = sprgeja.spr_u250E__u250A_/* $VF was: spr┎┊ */() + sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * (1.0 - this.spr_u2026_);
      return sprgeja.spr_u2530__u2153_/* $VF was: spr┰⅓ */((float)d0, (float)d2, (float)d1, (float)d3);
   }

   public static int spr_u201C__u251C_/* $VF was: spr“├ */(byte[] abyte, sprtqo sprtqo, sprwgp sprwgp) {
      int i = spr_u2440__u251C_/* $VF was: spr⑀├ */(abyte, sprtqo);
      if (sprwgp != null) {
         i = i * 397 ^ sprwgp.hashCode();
      }

      return i;
   }

   public sprpeja spr_u232B__u251B_/* $VF was: spr⌫┛ */(sprpeja sprpeja) {
      double d0 = sprpeja.spr_u2580__u2509_/* $VF was: spr▀┉ */() + sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, this.spr_u2031_);
      double d1 = sprpeja.spr_u2580__u2509_/* $VF was: spr▀┉ */() + sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * (1.0 - sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, this.spr_u203C_));
      double d2 = sprpeja.spr_u250E__u250A_/* $VF was: spr┎┊ */() + sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, this.spr_u201D_);
      double d3 = sprpeja.spr_u250E__u250A_/* $VF was: spr┎┊ */() + sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * (1.0 - sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, this.spr_u2026_));
      return sprpeja.spr_u2022__u2339__uFEFF__u2014_/* $VF was: spr•⌹﻿— */(
         spryxp.spr_u2156__u2523_/* $VF was: spr⅖┣ */(d0), spryxp.spr_u2156__u2523_/* $VF was: spr⅖┣ */(d2), spryxp.spr_u2156__u2523_/* $VF was: spr⅖┣ */(d1), spryxp.spr_u2156__u2523_/* $VF was: spr⅖┣ */(d3)
      );
   }

   public static boolean spr_u2501__u251C_/* $VF was: spr━├ */(sprtqo sprtqo) {
      return sprtqo == null || sprtqo.spr_u250A__u2013_/* $VF was: spr┊– */();
   }

   public boolean spr_u25A2__u251B_/* $VF was: spr▢┛ */() {
      return this.spr_u2031_ > 0.0 || this.spr_u203C_ > 0.0 || this.spr_u201D_ > 0.0 || this.spr_u2026_ > 0.0;
   }

   @Override
   public int hashCode() {
      return sprlup.spr_u25CD__u2529_/* $VF was: spr◍┩ */(this.spr_u2031_) >> 1
         ^ sprlup.spr_u25CD__u2529_/* $VF was: spr◍┩ */(this.spr_u203C_) << 3
         ^ sprlup.spr_u25CD__u2529_/* $VF was: spr◍┩ */(this.spr_u201D_) << 1
         ^ sprlup.spr_u25CD__u2529_/* $VF was: spr◍┩ */(this.spr_u2026_) >> 3;
   }

   public sprgeja spr_u2154__u251B_/* $VF was: spr⅔┛ */(sprgeja sprgeja) {
      double d0 = 1.0 / (1.0 - sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(0.0, this.spr_u2031_ + this.spr_u203C_));
      double d1 = 1.0 / (1.0 - sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(0.0, this.spr_u201D_ + this.spr_u2026_));
      double d2 = -sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(0.0, this.spr_u2031_);
      double d3 = -sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(0.0, this.spr_u203C_);
      double d4 = -sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(0.0, this.spr_u201D_);
      double d5 = -sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(0.0, this.spr_u2026_);
      double d6 = sprgeja.spr_u2580__u2509_/* $VF was: spr▀┉ */() + sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * d2 * d0;
      double d7 = sprgeja.spr_u2580__u2509_/* $VF was: spr▀┉ */() + sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * (1.0 - d3 * d0);
      double d8 = sprgeja.spr_u250E__u250A_/* $VF was: spr┎┊ */() + sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * d4 * d1;
      double d9 = sprgeja.spr_u250E__u250A_/* $VF was: spr┎┊ */() + sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * (1.0 - d5 * d1);
      return sprgeja.spr_u2530__u2153_/* $VF was: spr┰⅓ */((float)d6, (float)d8, (float)d7, (float)d9);
   }

   public sprvyo spr_u244A__u251B_/* $VF was: spr⑊┛ */(byte[] abyte) {
      sprvyo sprvyo = new sprvyo(abyte);

      try {
         sprpeja sprpeja = this.spr_u232B__u251B_/* $VF was: spr⌫┛ */(new sprpeja(0, 0, sprvyo.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprvyo.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()));
         return sprvyo.spr_u25A0__u251A_/* $VF was: spr■┚ */(sprpeja);
      } finally {
         if (sprvyo != null) {
            sprvyo.spr_u215D__u2122_/* $VF was: spr⅝™ */();
         }
      }
   }

   public sprtqo(double d0, double d1, double d2, double d3) {
      this.spr_u2031_ = d0;
      this.spr_u203C_ = d1;
      this.spr_u201D_ = d2;
      this.spr_u2026_ = d3;
   }
}
