package com.spire.presentation.packages;

@sprila
public final class sprrbja {
   public static final short spr_u201D_ = -32768;
   public static final short spr_u2031_ = 32767;

   public static String spr_u2557__u2326__uFEFF__u2014_/* $VF was: spr╗⌦﻿— */(short i, String s) {
      return sprxwda.spr_u2543__u215F_/* $VF was: spr╃⅟ */(s, (short)i, sprxija.spr_u2122__u232C__uFEFF__u2014_/* $VF was: spr™⌬﻿— */());
   }

   public static boolean spr_u3180__u215F_(java.lang.String arg0, int arg1, com.spire.presentation.packages.sprcta arg2, short[] arg3) {
      try {
         short recoveredValue0 = com.spire.presentation.packages.sprrbja.spr_u25A1__u215A_((java.lang.String)(arg0), (int)(arg1), (com.spire.presentation.packages.sprcta)(arg2));
         arg3[0] = recoveredValue0;
         return ((1 & 1) != 0);
      } catch (java.lang.Exception recoveredValue1) {
         arg3[0] = (short)(0);
         return ((0 & 1) != 0);
      }
   }

   public static short spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return sprmxda.spr_u251E__u2512_/* $VF was: spr┞┒ */(s);
   }

   public static int spr_u2022__u232B__uFEFF__u2014_/* $VF was: spr•⌫﻿— */(short i) {
      return i & 65535 | i << 16;
   }

   public static int spr_u2539__u201C_/* $VF was: spr┹“ */() {
      return 7;
   }

   public static short spr_u25A1__u215A_/* $VF was: spr□⅚ */(String s, int i, sprcta sprcta) {
      return sprmxda.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, i, sprcta);
   }

   public static int spr_u258A__u2326__uFEFF__u2014_/* $VF was: spr▊⌦﻿— */(short i, Object object) {
      if (object == null) {
         return 1;
      } else if (object.getClass() != Short.class) {
         throw new sprquha(sprsnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016F3A:PyI,W-\u0004;AyK?\u0004-])Aym7Ph\u0012"));
      } else {
         short short1 = sprpkja.spr_u201C__u2019_/* $VF was: spr“’ */(object);
         if (i < short1) {
            return -1;
         } else {
            return i > short1 ? 1 : 0;
         }
      }
   }

   public static boolean spr_u252D__u2326__uFEFF__u2014_/* $VF was: spr┭⌦﻿— */(short i, Object object) {
      return object == null || object.getClass() != Short.class ? false : sprpkja.spr_u201C__u2019_/* $VF was: spr“’ */(object) == i;
   }

   public static short spr_u215F__u2159_/* $VF was: spr⅟⅙ */(String s, int i) {
      return sprmxda.spr_u215F__u2159_/* $VF was: spr⅟⅙ */(s, i);
   }

   public static String spr_u2533__u2326__uFEFF__u2014_/* $VF was: spr┳⌦﻿— */(short i, String s, sprcta sprcta) {
      return sprxwda.spr_u2543__u215F_/* $VF was: spr╃⅟ */(s, (short)i, sprcta);
   }

   public static String spr_u2102__u2503_/* $VF was: sprℂ┃ */(short i) {
      return sprxwda.spr_u2543__u215F_/* $VF was: spr╃⅟ */(null, (short)i, sprxija.spr_u2122__u232C__uFEFF__u2014_/* $VF was: spr™⌬﻿— */());
   }

   public static String spr_u2158__u2326__uFEFF__u2014_/* $VF was: spr⅘⌦﻿— */(short i, sprcta sprcta) {
      return sprxwda.spr_u2543__u215F_/* $VF was: spr╃⅟ */(null, (short)i, sprcta);
   }

   public static int spr_u2528__u2326__uFEFF__u2014_/* $VF was: spr┨⌦﻿— */(short i, short j) {
      if (i < j) {
         return -1;
      } else {
         return i > j ? 1 : 0;
      }
   }

   public static short spr_u258C__u215A_/* $VF was: spr▌⅚ */(String s, sprcta sprcta) {
      return sprmxda.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s, sprcta);
   }

   public static boolean spr_u2042__u2122_/* $VF was: spr⁂™ */(String s, short[] ashort) {
      return spr_u3180__u215F_/* $VF was: sprㆀ⅟ */(s, 7, sprxija.spr_u2122__u232C__uFEFF__u2014_/* $VF was: spr™⌬﻿— */(), ashort);
   }

   public static boolean spr_u253D__u2326__uFEFF__u2014_/* $VF was: spr┽⌦﻿— */(short i, short j) {
      return i == j;
   }
}
