package com.spire.presentation.packages;

@sprtea
public class sprwfp {
   public static byte[] spr_u222C__u2503_/* $VF was: spr∬┃ */(byte[] abyte, int i) {
      sprpdja sprpdja = new sprpdja(abyte);

      try {
         return spr_u2527__u2504_/* $VF was: spr┧┄ */(sprpdja, i);
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int spr_u21A0__u2504_/* $VF was: spr↠┄ */(byte[] abyte, int i, int j, spreen spreen, int k) {
      int l = (int)spreen.spr_u25A6_/* $VF was: spr▦ */();
      spreen spreenx = spr_u2326__u2504_/* $VF was: spr⌦┄ */(k, spreen, 0);
      boolean flag = false /* VF: Semaphore variable */;

      try {
         flag = true;
         spreenx.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, i, j);
         flag = false;
      } finally {
         if (flag) {
            if (spreenx != null) {
               spreenx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }
      }

      spreen spreenxx;
      if (spreenx != null) {
         spreenxx = spreen;
         spreenx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      } else {
         spreenxx = spreen;
      }

      return (int)spreenxx.spr_u25A6_/* $VF was: spr▦ */() - l;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static byte[] spr_u252B__u2504_/* $VF was: spr┫┄ */(spreen spreen, int i, int j) {
      if (i == 0) {
         i = (int)spreen.spr_u2031__u2013_/* $VF was: spr‱– */();
      }

      sprpdja sprpdjax = new sprpdja(i);
      spreen spreenx = spr_u2326__u2504_/* $VF was: spr⌦┄ */(j, spreen, 1);
      boolean flag = false /* VF: Semaphore variable */;

      try {
         flag = true;
         sprmvo.spr_u25A5__u2516_/* $VF was: spr▥┖ */(spreenx, sprpdjax);
         flag = false;
      } finally {
         if (flag) {
            if (spreenx != null) {
               spreenx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }
      }

      sprpdja sprpdjax__local70_15 = sprpdjax;
      if (spreenx != null) {
         spreenx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      } else {
      }

      return sprpdjax__local70_15.spr_u2584__u222B_/* $VF was: spr▄∫ */();
   }

   public static byte[] spr_u2524__u2503_/* $VF was: spr┤┃ */(byte[] abyte, int i, int j) {
      sprpdja sprpdja = new sprpdja(abyte);

      try {
         return spr_u252B__u2504_/* $VF was: spr┫┄ */(sprpdja, i, j);
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 2 << 1;
      int k1 = (3 ^ 5) << 4;
      int l1 = 5 << 3 ^ 1;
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

   public static byte[] spr_u2527__u2504_/* $VF was: spr┧┄ */(spreen spreen, int i) {
      sprpdja sprpdja = new sprpdja();

      try {
         spr_u2519__u2503_/* $VF was: spr┙┃ */(spreen, sprpdja, i);
         return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int spr_u2519__u2503_/* $VF was: spr┙┃ */(spreen spreen, sprpdja sprpdja, int i) {
      int j = (int)sprpdja.spr_u25A6_/* $VF was: spr▦ */();
      spreen spreenx = spr_u2326__u2504_/* $VF was: spr⌦┄ */(i, sprpdja, 0);
      boolean flag = false /* VF: Semaphore variable */;

      try {
         flag = true;
         sprmvo.spr_u25A5__u2516_/* $VF was: spr▥┖ */(spreen, spreenx);
         flag = false;
      } finally {
         if (flag) {
            if (spreenx != null) {
               spreenx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }
      }

      sprpdja sprpdjax;
      if (spreenx != null) {
         sprpdjax = sprpdja;
         spreenx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      } else {
         sprpdjax = sprpdja;
      }

      return (int)sprpdjax.spr_u25A6_/* $VF was: spr▦ */() - j;
   }

   private static spreen spr_u2326__u2504_(int arg0, spreen arg1, int arg2) {
      switch (arg0) {
         case 0:
            return new sprvwm(arg1, arg2, true);
         case 1:
            return new sprpvm(arg1, arg2, true);
         default:
            throw new IllegalStateException(sprlkaa.spr_u2156__u201C_("nPPPTIU\u001eXQVNI[HMRQU\u001eV[OVTZ\u001bMK[XW]W^Z\u0015"));
      }
   }
}
