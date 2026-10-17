package com.spire.presentation.packages;

@sprtea
public class spryvm {
   public static sprwbp spr_u21AE__u2506_/* $VF was: spr↮┆ */(spryx spryx, double d0) {
      sprwbp sprwbp;
      if ((sprwbp = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spryx, sprwbp.class)) != null) {
         return new sprwbp((int)(d0 * 255.0), sprwbp.spr_u2557__uFE3C_/* $VF was: spr╗︼ */(), sprwbp.spr_u2584__u2020_/* $VF was: spr▄† */(), sprwbp.spr_u2512__u00AC_/* $VF was: spr┒¬ */());
      }

      sprvnn sprvnn;
      return (sprvnn = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spryx, sprvnn.class)) != null
         ? new sprwbp(
            sprvnn.spr_u252E__u00AC_/* $VF was: spr┮¬ */() & 255,
            sprvnn.spr_u2557__uFE3C_/* $VF was: spr╗︼ */() & 255,
            sprvnn.spr_u2584__u2020_/* $VF was: spr▄† */() & 255,
            sprvnn.spr_u2512__u00AC_/* $VF was: spr┒¬ */() & 255
         )
         : new sprwbp(0, 0, 0);
   }

   public static int spr_u222D__u2507_/* $VF was: spr∭┇ */(int i) {
      byte b0 = 0;
      if ((i & 2) != 0) {
         b0 |= 2;
      }

      if ((i & 1) != 0) {
         b0 |= 1;
      }

      return b0;
   }

   public static sprqgp spr_u2556__u2506_/* $VF was: spr╖┆ */(sprvp sprvp) {
      return new sprqgp(
         sprvp.spr_u2026__u00A9_/* $VF was: spr…© */(),
         sprvp.spr_u2512__u00AC_/* $VF was: spr┒¬ */(),
         sprvp.spr_u2532__u00AC_/* $VF was: spr┲¬ */(),
         sprvp.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */(),
         sprvp.spr_u253C__u00A9_/* $VF was: spr┼© */(),
         sprvp.spr_u222B__u00A9_/* $VF was: spr∫© */()
      );
   }
}
