package com.spire.presentation.packages;

@sprtea
public class sprmvo {
   public static void spr_u2595__u2516_/* $VF was: spr▕┖ */(long i, spreen spreen) {
      int j;
      for (int l = j = 0; l < 4; l = j) {
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)(i & 4294967295L));
         long k = i & 4294967295L;
         j++;
         i = k >> 8;
      }
   }

   public static byte[] spr_u25A2__u2516_/* $VF was: spr▢┖ */(spreen spreen) {
      if (spreen == null) {
         throw new NullPointerException(sprfvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("1|!]6|'o/"));
      }

      byte[] abyte1 = new byte[(int)spreen.spr_u2031__u2013_/* $VF was: spr‱– */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprpdja sprpdja = new sprpdja(abyte);

      try {
         spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
         spr_u25A5__u2516_/* $VF was: spr▥┖ */(spreen, sprpdja);
         return abyte;
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public static void spr_u2102__u2516_/* $VF was: sprℂ┖ */(spreen spreen, int i) {
      int j = spryxp.spr_u252D__u252B_/* $VF was: spr┭┫ */(spreen.spr_u25A6_/* $VF was: spr▦ */(), i);
      if (spreen.spr_u2031__u2013_/* $VF was: spr‱– */() < j) {
         spreen.spr_u215C__u2501_/* $VF was: spr⅜━ */(j);
      }

      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(j);
   }

   public static byte[] spr_u2557__u2516_/* $VF was: spr╗┖ */(spreen spreen, int i) {
      sprpdja sprpdja;
      sprpdja sprpdjax = new sprpdja();

      try {
         byte[] abyte1 = new byte[i];
         boolean flag = true;
         byte[] abyte = abyte1;
         int j;
         int l = j = 0;

         while (true) {
            if (l >= i) {
               sprpdja = sprpdjax;
               break;
            }

            int k = spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length);
            j += k;
            if (k <= 0) {
               sprpdja = sprpdjax;
               break;
            }

            sprpdjax.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, k);
            l = j;
         }

         return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      } finally {
         if (sprpdjax != null) {
            sprpdjax.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public static byte[] spr_u2526__u2516_/* $VF was: spr┦┖ */(spreen spreen, int i) {
      long j = spreen.spr_u25A6_/* $VF was: spr▦ */();
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length);
      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(j);
      return abyte;
   }

   public static void spr_u2505__u251A_/* $VF was: spr┅┚ */(String s, spreen spreen) {
      int i;
      for (int j = i = 0; j < s.length(); j = i) {
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)s.charAt(i++));
      }
   }

   public static boolean spr_u2159__u2516_/* $VF was: spr⅙┖ */(sprujo sprujo, int i) {
      return i <= sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2031__u2013_/* $VF was: spr‱– */() - sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
   }

   public static void spr_u232B__u251A_/* $VF was: spr⌫┚ */(String s, spreen spreen) {
      sprgfja sprgfja = sprbhja.spr_u203C__u2326__uFEFF__u2014_/* $VF was: spr‼⌦﻿— */(s);

      try {
         spr_u25A5__u2516_/* $VF was: spr▥┖ */(sprgfja, spreen);
      } finally {
         if (sprgfja != null) {
            sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = (2 ^ 5) << 3 ^ 1;
      int k1 = 5 << 3 ^ 2 ^ 5;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 1;

      while (i1 >= 0) {
         int j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public static sprpdja spr_u2449__u2516_/* $VF was: spr⑉┖ */(spreen spreen) {
      if (spreen instanceof sprpdja) {
         return (sprpdja)spreen;
      }

      sprpdja sprpdja = new sprpdja((int)spreen.spr_u2031__u2013_/* $VF was: spr‱– */());
      spr_u25A5__u2516_/* $VF was: spr▥┖ */(spreen, sprpdja);
      return sprpdja;
   }

      public static void spr_u25A5__u2516_(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.spreen arg1) {
      if (!(arg0 != null)) {
         java.lang.NullPointerException recoveredValue3 = new java.lang.NullPointerException((java.lang.String)((com.spire.presentation.packages.sprmaaa.spr_u2156__u201C_((java.lang.String)(("v\u0003f\"q\u0003`\u0010h"))))));
         throw recoveredValue3;
      }
      if (!(arg1 != null)) {
         java.lang.NullPointerException recoveredValue7 = new java.lang.NullPointerException((java.lang.String)((com.spire.presentation.packages.sprfvd.spr_u2156__u201C_((java.lang.String)(("&}6]6|'o/"))))));
         throw recoveredValue7;
      }
      byte[] recoveredValue8 = new byte[4096];
      byte[] recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.spreen recoveredValue10 = (com.spire.presentation.packages.spreen)(arg0);
      looprecoveredValue11: while (true) {
         int recoveredValue12 = recoveredValue9.length;
         int recoveredValue13 = ((com.spire.presentation.packages.spreen)(recoveredValue10)).spr_u2586__u00AC_((byte[])(recoveredValue9), (int)(0), (int)(recoveredValue12));
         int recoveredValue14 = recoveredValue13;
         if (!(recoveredValue13 > 0)) {
            return;
         }
         ((com.spire.presentation.packages.spreen)(arg1)).spr_u215F__u00A9_((byte[])(recoveredValue9), (int)(0), (int)(recoveredValue14));
         com.spire.presentation.packages.spreen recoveredValue15 = (com.spire.presentation.packages.spreen)(arg0);
         recoveredValue10 = recoveredValue15;
         continue looprecoveredValue11;
      }
   }


   public static void spr_u2515__u251A_/* $VF was: spr┕┚ */(sprpdja sprpdja) {
      sprpdja.dispose();
   }

   public static byte[] spr_u2018__u251A_/* $VF was: spr‘┚ */(String s) {
      sprgfja sprgfja = sprbhja.spr_u203C__u2326__uFEFF__u2014_/* $VF was: spr‼⌦﻿— */(s);

      try {
         return spr_u25A2__u2516_/* $VF was: spr▢┖ */(sprgfja);
      } finally {
         if (sprgfja != null) {
            sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }
}
