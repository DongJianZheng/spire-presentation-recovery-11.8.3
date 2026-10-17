package com.spire.presentation.packages;

@sprtea
public class sprxen {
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

      sprpdja sprpdjax__local83_15 = sprpdjax;
      if (spreenx != null) {
         spreenx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      } else {
      }

      return sprpdjax__local83_15.spr_u2584__u222B_/* $VF was: spr▄∫ */();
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

   private static spreen spr_u2326__u2504_(int arg0, spreen arg1, int arg2) {
      switch (arg0) {
         case 0:
            return new sprpvm(arg1, arg2, true);
         case 8:
            return new sprvwm(arg1, arg2, true);
         default:
            throw new IllegalStateException(sprepaa.spr_u2156__u201C_("u\u0017K\u0017O\u000eNYC\u0016M\tR\u001cS\nI\u0016NYM\u001cT\u0011O\u001d\u0000\nP\u001cC\u0010F\u0010E\u001d\u000e"));
      }
   }
}
