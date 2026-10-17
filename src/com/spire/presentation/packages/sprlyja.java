package com.spire.presentation.packages;

import com.spire.presentation.TextHighLightingOptions;

@sprila
public final class sprlyja {
   public static final int spr_u201D_ = 255;
   public static final int spr_u2031_ = 0;

   public static byte spr_u258C__u215A_/* $VF was: spr▌⅚ */(String s, sprcta sprcta) {
      return sprjcga.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s, sprcta);
   }

   public static boolean spr_u232E__u215F_(java.lang.String arg0, int arg1, com.spire.presentation.packages.sprcta arg2, byte[] arg3) {
      try {
         byte recoveredValue0 = com.spire.presentation.packages.sprlyja.spr_u25A1__u215A_((java.lang.String)(arg0), (int)(arg1), (com.spire.presentation.packages.sprcta)(arg2));
         arg3[0] = recoveredValue0;
         return ((1 & 1) != 0);
      } catch (java.lang.Exception recoveredValue1) {
         arg3[0] = (byte)(0);
         return ((0 & 1) != 0);
      }
   }

   public static byte spr_u215F__u2159_/* $VF was: spr⅟⅙ */(String s, int i) {
      return sprjcga.spr_u215F__u2159_/* $VF was: spr⅟⅙ */(s, i);
   }

   public static boolean spr_u252E__u222E__uFEFF__u2014_/* $VF was: spr┮∮﻿— */(byte i, byte j) {
      return (i & 0xFF) == (j & 0xFF);
   }

   public static String spr_u2534__u222E__uFEFF__u2014_/* $VF was: spr┴∮﻿— */(byte i, sprcta sprcta) {
      return sprxwda.spr_u233A__u215E_/* $VF was: spr⌺⅞ */(null, (byte)i, sprcta);
   }

   public static boolean spr_u3020__u222D__uFEFF__u2014_/* $VF was: spr〠∭﻿— */(byte i, Object object) {
      return object == null || object.getClass() != Byte.class ? false : sprpkja.spr_u252C__u2018_/* $VF was: spr┬‘ */(object) == (i & 0xFF);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 3 << 2 ^ 3;
      int k1 = 4 << 4 ^ 3;
      int l1 = 5 << 3 ^ 3 ^ 5;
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

   public static int spr_uFE3B__u222E__uFEFF__u2014_/* $VF was: spr︻∮﻿— */(byte i) {
      return i & 0xFF;
   }

   public static String spr_u232E__u222D__uFEFF__u2014_/* $VF was: spr⌮∭﻿— */(byte i, String s) {
      return sprxwda.spr_u233A__u215E_/* $VF was: spr⌺⅞ */(s, (byte)i, sprxija.spr_u2122__u232C__uFEFF__u2014_/* $VF was: spr™⌬﻿— */());
   }

   public static int spr_u322B__u20E1__u222D__uFEFF__u2014_/* $VF was: spr㈫⃡∭﻿— */(byte i, byte j) {
      if ((i & 0xFF) < (j & 0xFF)) {
         return -1;
      } else {
         return (i & 0xFF) > (j & 0xFF) ? 1 : 0;
      }
   }

   public static boolean spr_u2582__u215E_/* $VF was: spr▂⅞ */(String s, byte[] abyte) {
      return spr_u232E__u215F_/* $VF was: spr⌮⅟ */(s, 7, sprxija.spr_u2122__u232C__uFEFF__u2014_/* $VF was: spr™⌬﻿— */(), abyte);
   }

   public static String spr_uFE34__u2503_/* $VF was: spr︴┃ */(byte i) {
      return sprxwda.spr_u233A__u215E_/* $VF was: spr⌺⅞ */(null, (byte)i, sprxija.spr_u2122__u232C__uFEFF__u2014_/* $VF was: spr™⌬﻿— */());
   }

   public static int spr_u252C__u222E__uFEFF__u2014_/* $VF was: spr┬∮﻿— */(byte i, Object object) {
      if (object == null) {
         return 1;
      } else if (object.getClass() != Byte.class) {
         throw new sprquha(
            TextHighLightingOptions.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "(\u0005\r\u0002\u0004\u0013G\n\u0012\u0014\u0013G\u0005\u0002G\b\u0001G\u0013\u001e\u0017\u0002G%\u001e\u0013\u0002"
            )
         );
      } else {
         byte b0 = sprpkja.spr_u252C__u2018_/* $VF was: spr┬‘ */(object);
         if ((i & 0xFF) < (b0 & 255)) {
            return -1;
         } else {
            return (i & 0xFF) > (b0 & 0xFF) ? 1 : 0;
         }
      }
   }

   public static int spr_u2539__u201C_/* $VF was: spr┹“ */() {
      return 6;
   }

   public static byte spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return sprjcga.spr_u251E__u2512_/* $VF was: spr┞┒ */(s);
   }

   public static byte spr_u25A1__u215A_/* $VF was: spr□⅚ */(String s, int i, sprcta sprcta) {
      return sprjcga.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, i, sprcta);
   }

   public static String spr_u2026__u222E__uFEFF__u2014_/* $VF was: spr…∮﻿— */(byte i, String s, sprcta sprcta) {
      return sprxwda.spr_u233A__u215E_/* $VF was: spr⌺⅞ */(s, (byte)i, sprcta);
   }
}
