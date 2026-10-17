package com.spire.presentation.packages;

import java.util.Enumeration;

public class sprydi {
   public static Enumeration spr_u2542__u2019_/* $VF was: spr╂’ */() {
      return sprnhm.spr_u2542__u2019_/* $VF was: spr╂’ */();
   }

   public static spreph spr_u2550__u2031_/* $VF was: spr═‱ */(String s) {
      sprlem sprlemx;
      sprlem sprlem;
      label39: {
         try {
            sprlemx = spr_u25A5__u233E_/* $VF was: spr▥⌾ */(s) ? new sprlem(s) : null;
         } catch (IllegalArgumentException illegalargumentexception) {
            sprlem = sprlemx = null;
            break label39;
         }

         sprlem = sprlemx;
      }

      sprhfm sprhfm;
      if ((sprlem != null ? (sprhfm = sprchl.spr_u2510__u2449_/* $VF was: spr┐⑉ */(sprlemx)) : (sprhfm = sprchl.spr_u2507__u06E9_/* $VF was: spr┇۩ */(s))) == null) {
         if (sprlemx != null) {
            return (sprhfm = sprnhm.spr_u2510__u2449_/* $VF was: spr┐⑉ */(sprlemx)) == null
               ? null
               : new spreph(
                  s,
                  sprhfm.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
                  sprhfm.spr_u2584__u2020_/* $VF was: spr▄† */(),
                  sprhfm.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
                  sprhfm.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
                  sprhfm.spr_u222E__u2031_/* $VF was: spr∮‱ */()
               );
         }

         sprhfm = sprnhm.spr_u2507__u06E9_/* $VF was: spr┇۩ */(s);
      }

      return sprhfm == null
         ? null
         : new spreph(
            s,
            sprhfm.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
            sprhfm.spr_u2584__u2020_/* $VF was: spr▄† */(),
            sprhfm.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprhfm.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
            sprhfm.spr_u222E__u2031_/* $VF was: spr∮‱ */()
         );
   }

   private static boolean spr_u25A5__u233E_(java.lang.String arg0) {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      if (recoveredValue0 < 3) {
         return ((0 & 1) != 0);
      } else {
         char recoveredValue1 = ((java.lang.String)(arg0)).charAt((int)(1));
         if (recoveredValue1 == 46) {
            char recoveredValue2 = ((java.lang.String)(arg0)).charAt((int)(0));
            char recoveredValue3 = recoveredValue2;
            if (recoveredValue2 < 48) {
               return ((0 & 1) != 0);
            } else {
               if (recoveredValue3 <= 50) {
                  return ((1 & 1) != 0);
               } else {
                  return ((0 & 1) != 0);
               }
            }
         } else {
            return ((0 & 1) != 0);
         }
      }
   }
}
