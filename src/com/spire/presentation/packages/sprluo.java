package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprluo {
   public static boolean spr_u2103__u2515_/* $VF was: spr℃┕ */(int i, sprfzo sprfzo) {
      return sprfzo.spr_u232D__u2524_/* $VF was: spr⌭┤ */(i);
   }

   public static boolean spr_u00A9__u2516_/* $VF was: spr©┖ */(String s, sprfzo sprfzo) {
      Iterator iterator = new sprcop(s).iterator();

      while (iterator.hasNext()) {
         if (spr_u2155__u2519_/* $VF was: spr⅕┙ */((Integer)iterator.next(), sprfzo)) {
            return true;
         }
      }

      return false;
   }

   public static boolean spr_u2155__u2519_/* $VF was: spr⅕┙ */(int i, sprfzo sprfzo) {
      if (sprfzo == null) {
         return false;
      } else {
         sprivo sprivo;
         if ((sprivo = sprfzo.spr_u2440__u2506_/* $VF was: spr⑀┆ */().spr_u2534_/* $VF was: spr┴ */(i)) == null) {
            return true;
         } else {
            return sprfzo.spr_u2440__u2506_/* $VF was: spr⑀┆ */().spr_u25D0__u251C_/* $VF was: spr◐├ */() == null
               ? false
               : sprivo.spr_u2520__u2507_/* $VF was: spr┠┇ */() == sprfzo.spr_u2440__u2506_/* $VF was: spr⑀┆ */().spr_u25D0__u251C_/* $VF was: spr◐├ */().spr_u2520__u2507_/* $VF was: spr┠┇ */();
         }
      }
   }
}
