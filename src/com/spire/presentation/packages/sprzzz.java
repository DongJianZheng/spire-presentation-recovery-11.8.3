package com.spire.presentation.packages;

@sprtea
public class sprzzz {
   public static final double spr_u201D_ = 0.5;
   public static final double spr_u2031_ = 0.75;

   @sprtea
   public static sprphja spr_u25A1__u25A1_/* $VF was: spr□□ */(float f, float f1, float f2) {
      if ((f = (f % 360.0F + 360.0F) % 360.0F) > 90.0F && f <= 180.0F) {
         f = 180.0F - f;
      } else if (f > 270.0F && f < 360.0F) {
         f = 360.0F - f;
      } else if (f > 180.0F && f <= 270.0F) {
         f -= 180.0F;
      }

      double a;
      float f3 = (float)(Math.cos(a = (Math.PI / 180.0) * f) * f1 + Math.sin(a) * f2);
      float f4 = (float)(Math.sin(a) * f1 + Math.cos(a) * f2);
      return new sprphja(f3, f4);
   }

   @sprtea
   public static sprphja spr_u3004__u25A1_/* $VF was: spr〄□ */(float f, sprphja sprphja) {
      return spr_u25A1__u25A1_/* $VF was: spr□□ */(f, sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

   public static byte spr_u2155__u25D1_/* $VF was: spr⅕◑ */(double d0, double d1, double d2) {
      if (Math.abs(d0 - d1) < d2) {
         return 0;
      } else {
         return (byte)(d0 > d1 ? 1 : -1);
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @sprtea
   public static spreen spr_u2511__u2502_/* $VF was: spr┑│ */(spreen spreen) throws Exception {
      spreen spreenx = new sprpdja();
      spridja spridja = new spridja(spreen);
      boolean flag = false /* VF: Semaphore variable */;

      spridja spridjax;
      label97: {
         try {
            flag = true;
            sprmcja a = new sprmcja(spreenx);
            boolean flag1 = false /* VF: Semaphore variable */;

            try {
               flag1 = true;
               a.spr_u251D__u250B_/* $VF was: spr┝┋ */(spridja.spr_u232C__u2590_/* $VF was: spr⌬▐ */());
               flag1 = false;
            } finally {
               if (flag1) {
                  if (a != null) {
                     a.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                  }
               }
            }

            if (a != null) {
               spridjax = spridja;
               a.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
               flag = false;
               break label97;
            }

            flag = false;
         } finally {
            if (flag) {
               if (spridja != null) {
                  spridja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
               }
            }
         }

         spridjax = spridja;
      }

      spreen spreenxx;
      if (spridjax != null) {
         spreenxx = spreen;
         spridja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      } else {
         spreenxx = spreen;
      }

      spreenxx.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      spreenx.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      return spreenx;
   }

   public static byte spr_u2506__u25D1_/* $VF was: spr┆◑ */(float f, float f1, float f2) {
      if (Math.abs(f - f1) < f2) {
         return 0;
      } else {
         return (byte)(f > f1 ? 1 : -1);
      }
   }

   public static int spr_u215A__u25A1_/* $VF was: spr⅚□ */(float f, int i) {
      return (int)sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(f, i);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 5;
      int k1 = 5 << 4 ^ 3 << 2 ^ 3;
      int l1 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static int spr_u250A__u25D1_/* $VF was: spr┊◑ */(double d0, double d1, double d2) {
      if (d0 > d1) {
         return d0 - d1 < d2 ? 0 : 1;
      } else if (d0 < d1) {
         return d1 - d0 < d2 ? 0 : -1;
      } else {
         return 0;
      }
   }

   public static int spr_u252A__u25D1_/* $VF was: spr┪◑ */(double d0, double d1) {
      return spr_u253D__u25A1_/* $VF was: spr┽□ */(d0, d1, true);
   }

   public static float spr_u322F__u20E0__u25A0_/* $VF was: spr㈯⃠■ */(float f) {
      return spr_u2522__u25A0_/* $VF was: spr┢■ */(f, (byte)2);
   }

   public static float spr_u2522__u25A0_/* $VF was: spr┢■ */(float f, byte i) {
      double d0 = 1.0;
      float f1;
      switch (i) {
         case 1:

            d0 = 10.0;
            f1 = f;
            break;
         case 2:
            d0 = 100.0;
            f1 = f;
            break;
         case 3:
            d0 = 1000.0;
            f1 = f;
            break;
         case 4:
            d0 = 10000.0;
            f1 = f;
            break;
         case 5:
            d0 = 100000.0;
            f1 = f;
            break;
         case 6:
            d0 = 1000000.0;
         default:
            f1 = f;
      }

      return (float)((int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f1 * d0) / d0);
   }

   public static int spr_u253D__u25A1_/* $VF was: spr┽□ */(double d0, double d1, boolean i) {
      return i ? spr_u250A__u25D1_/* $VF was: spr┊◑ */(d0, d1, 0.75) : spr_u250A__u25D1_/* $VF was: spr┊◑ */(d0, d1, 0.5);
   }
}
