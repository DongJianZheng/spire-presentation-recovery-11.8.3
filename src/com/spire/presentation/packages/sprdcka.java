package com.spire.presentation.packages;

public final class sprdcka {
   public static sprgyja spr_u322D__u20DF__u201C__uFEFF__u2014_/* $VF was: spr㈭⃟“﻿— */(sprgyja sprgyja, int i, int j) {
      return new sprgyja(
         spr_u3027__u2122_/* $VF was: spr〧™ */(sprgyja.spr_u2580__u2509_/* $VF was: spr▀┉ */(), i, j),
         spr_u3027__u2122_/* $VF was: spr〧™ */(sprgyja.spr_u2109__u2513_/* $VF was: spr℉┓ */(), i, j),
         spr_u3027__u2122_/* $VF was: spr〧™ */(sprgyja.spr_u250E__u250A_/* $VF was: spr┎┊ */(), i, j),
         spr_u3027__u2122_/* $VF was: spr〧™ */(sprgyja.spr_u2518__u250A_/* $VF was: spr┘┊ */(), i, j)
      );
   }

   public static int spr_u3027__u2122_/* $VF was: spr〧™ */(int i, int j, int k) {
      return (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(spr_u232E__u201D__uFEFF__u2014_/* $VF was: spr⌮”﻿— */(i, j, k));
   }

   public static sprgvja spr_u21A1__u201D__uFEFF__u2014_/* $VF was: spr↡”﻿— */(sprgvja sprgvja, int i, int j) {
      return new sprgvja(spr_u3027__u2122_/* $VF was: spr〧™ */(sprgvja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), i, j), spr_u3027__u2122_/* $VF was: spr〧™ */(sprgvja.spr_u3181_(), i, j));
   }

   public static sprpeja spr_u2588__u201D__uFEFF__u2014_/* $VF was: spr█”﻿— */(sprpeja sprpeja, int i, int j) {
      return new sprpeja(
         spr_u3027__u2122_/* $VF was: spr〧™ */(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), i, j),
         spr_u3027__u2122_/* $VF was: spr〧™ */(sprpeja.spr_u3181_(), i, j),
         spr_u3027__u2122_/* $VF was: spr〧™ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), i, j),
         spr_u3027__u2122_/* $VF was: spr〧™ */(sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), i, j)
      );
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 2 << 2 ^ 1;
      int l1 = 5 << 4 ^ 3 << 2 ^ 1;
      int i2 = 4 << 3 ^ 3 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static sprlfja spr_u2328__u201D__uFEFF__u2014_/* $VF was: spr⌨”﻿— */(sprlfja sprlfja, int i, int j) {
      return new sprlfja(
         spr_u3027__u2122_/* $VF was: spr〧™ */(sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), i, j), spr_u3027__u2122_/* $VF was: spr〧™ */(sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), i, j)
      );
   }

   public static double spr_u232E__u201D__uFEFF__u2014_/* $VF was: spr⌮”﻿— */(double d0, int i, int j) {
      switch (i) {
         case 0:

            switch (j) {
               case 0:

                  return d0;
               case 1:
                  return d0 * 10.0;
               case 2:
                  return d0 * 25.4;
               case 3:
                  return d0 * 2.54;
               default:
                  throw new sprrdia();
            }
         case 1:
            switch (j) {
               case 0:

                  return d0 / 10.0;
               case 1:
                  return d0;
               case 2:
                  return d0 * 2.54;
               case 3:
                  return d0 * 0.254;
               default:
                  throw new sprrdia();
            }
         case 2:
            switch (j) {
               case 0:

                  return d0 / 25.4;
               case 1:
                  return d0 / 2.54;
               case 2:
                  return d0;
               case 3:
                  return d0 / 10.0;
               default:
                  throw new sprrdia();
            }
         case 3:
            switch (j) {
               case 0:

                  return d0 / 2.54;
               case 1:
                  return d0 / 0.254;
               case 2:
                  return d0 * 10.0;
               case 3:
                  return d0;
            }
      }

      throw new sprrdia();
   }
}
