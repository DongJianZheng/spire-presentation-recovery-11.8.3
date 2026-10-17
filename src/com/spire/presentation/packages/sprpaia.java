package com.spire.presentation.packages;

@sprila
public final class sprpaia {
   public static final float spr_u2018_ = Float.MIN_VALUE;
   public static final float spr_u2020_ = Float.NEGATIVE_INFINITY;
   public static final float spr_u2026_ = Float.POSITIVE_INFINITY;
   public static final float spr_u203C_ = Float.NaN;
   public static final float spr_u201D_ = Float.MAX_VALUE;
   public static final float spr_u2031_ = -Float.MAX_VALUE;

   public static int spr_u252D__u222B__uFEFF__u2014_/* $VF was: spr┭∫﻿— */(float f, float f1) {
      if (spr_u2517__u222B__uFEFF__u2014_/* $VF was: spr┗∫﻿— */(f) && spr_u2517__u222B__uFEFF__u2014_/* $VF was: spr┗∫﻿— */(f1)) {
         return 0;
      } else if (spr_u25CF__u21C6__uFEFF__u2014_/* $VF was: spr●⇆﻿— */(f) && spr_u25CF__u21C6__uFEFF__u2014_/* $VF was: spr●⇆﻿— */(f1)) {
         return 0;
      } else if (spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(f1)) {
         return spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(f) ? 0 : 1;
      } else if (spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(f) && !spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(f1)) {
         return -1;
      } else if (f > f1) {
         return 1;
      } else {
         return f < f1 ? -1 : 0;
      }
   }

   public static boolean spr_u2018__u222B__uFEFF__u2014_/* $VF was: spr‘∫﻿— */(String s, float[] afloat, boolean i) {
      return i
         ? spr_u215C__u215B_/* $VF was: spr⅜⅛ */(s, 231, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */(), afloat)
         : spr_u215C__u215B_/* $VF was: spr⅜⅛ */(s, 231, sprxija.spr_u2122__u232C__uFEFF__u2014_/* $VF was: spr™⌬﻿— */(), afloat);
   }

   public static String spr_u251C__u222B__uFEFF__u2014_/* $VF was: spr├∫﻿— */(float f, sprcta sprcta) {
      return sprxwda.spr_u322D__u20DF__u215F_/* $VF was: spr㈭⃟⅟ */(null, f, sprxija.spr_u252D__u232B__uFEFF__u2014_/* $VF was: spr┭⌫﻿— */(sprcta));
   }

   public static int spr_u2449__u222B__uFEFF__u2014_/* $VF was: spr⑉∫﻿— */(float f) {
      return new Float(f).hashCode();
   }

   public static boolean spr_u215C__u215B_/* $VF was: spr⅜⅛ */(String s, int i, sprcta sprcta, float[] afloat) {
      try {
         afloat[0] = spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, i, sprcta);
         return true;
      } catch (Exception exception) {
         afloat[0] = 0.0F;
         return false;
      }
   }

   public static int spr_u2529__u222B__uFEFF__u2014_/* $VF was: spr┩∫﻿— */(float f, Object object) {
      if (object == null) {
         return 1;
      } else if (object.getClass() != Float.class) {
         throw new sprquha(sprsqaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("&S\u001cG\u0015\u0012\u0019AP\\\u001fFPSPa\tA\u0004W\u001d\u001c#[\u001eU\u001cW"));
      } else {
         float f1 = sprpkja.spr_u00A7__u2019_/* $VF was: spr§’ */(object);
         if (spr_u2517__u222B__uFEFF__u2014_/* $VF was: spr┗∫﻿— */(f) && spr_u2517__u222B__uFEFF__u2014_/* $VF was: spr┗∫﻿— */(f1)) {
            return 0;
         } else if (spr_u25CF__u21C6__uFEFF__u2014_/* $VF was: spr●⇆﻿— */(f) && spr_u25CF__u21C6__uFEFF__u2014_/* $VF was: spr●⇆﻿— */(f1)) {
            return 0;
         } else if (spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(f1)) {
            return spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(f) ? 0 : 1;
         } else if (spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(f) && !spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(f1)) {
            return -1;
         } else if (f > f1) {
            return 1;
         } else {
            return f < f1 ? -1 : 0;
         }
      }
   }

   public static int spr_u2539__u201C_/* $VF was: spr┹“ */() {
      return 13;
   }

   public static boolean spr_u25CF__u21C6__uFEFF__u2014_/* $VF was: spr●⇆﻿— */(float f) {
      return f == Float.NEGATIVE_INFINITY;
   }

   public static String spr_u252F__u21C6__uFEFF__u2014_/* $VF was: spr┯⇆﻿— */(float f, String s, sprcta sprcta) {
      return sprxwda.spr_u322D__u20DF__u215F_/* $VF was: spr㈭⃟⅟ */(s, f, sprxija.spr_u252D__u232B__uFEFF__u2014_/* $VF was: spr┭⌫﻿— */(sprcta));
   }

   public static boolean spr_u2594__u215B_/* $VF was: spr▔⅛ */(String s, float[] afloat) {
      return spr_u2018__u222B__uFEFF__u2014_/* $VF was: spr‘∫﻿— */(s, afloat, false);
   }

   public static float spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return sprpgda.spr_u251E__u2512_/* $VF was: spr┞┒ */(s);
   }

   public static float spr_u258C__u215A_/* $VF was: spr▌⅚ */(String s, sprcta sprcta) {
      return sprpgda.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s, sprcta);
   }

   public static boolean spr_u2157__u250B_/* $VF was: spr⅗┋ */(float f, float f1) {
      return f1 == f || spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(f1) && spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(f);
   }

   public static boolean spr_u215F__u21C6__uFEFF__u2014_/* $VF was: spr⅟⇆﻿— */(float f) {
      return f == Float.POSITIVE_INFINITY || f == Float.NEGATIVE_INFINITY;
   }

   public static boolean spr_u2517__u21C6__uFEFF__u2014_/* $VF was: spr┗⇆﻿— */(float f, Object object) {
      if (object.getClass() != Float.class) {
         return false;
      }

      float f1 = sprpkja.spr_u00A7__u2019_/* $VF was: spr§’ */(object);
      return spr_u2157__u250B_/* $VF was: spr⅗┋ */(f, f1);
   }

   public static float spr_u25A1__u215A_/* $VF was: spr□⅚ */(String s, int i, sprcta sprcta) {
      return sprpgda.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, i, sprcta);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int k1 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int l1 = (2 ^ 5) << 4 ^ 5 << 1;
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

   public static boolean spr_u2517__u222B__uFEFF__u2014_/* $VF was: spr┗∫﻿— */(float f) {
      return f == Float.POSITIVE_INFINITY;
   }

   public static float spr_u215F__u2159_/* $VF was: spr⅟⅙ */(String s, int i) {
      return sprpgda.spr_u215F__u2159_/* $VF was: spr⅟⅙ */(s, i);
   }

   public static boolean spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(float f) {
      return Double.isNaN(f);
   }

   public static String spr_u258D__u222B__uFEFF__u2014_/* $VF was: spr▍∫﻿— */(float f, String s) {
      return sprxwda.spr_u322D__u20DF__u215F_/* $VF was: spr㈭⃟⅟ */(s, f, sprxija.spr_u2122__u232C__uFEFF__u2014_/* $VF was: spr™⌬﻿— */());
   }

   public static String spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(float f) {
      return sprxwda.spr_u322D__u20DF__u215F_/* $VF was: spr㈭⃟⅟ */(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("t"), f, sprxija.spr_u2122__u232C__uFEFF__u2014_/* $VF was: spr™⌬﻿— */());
   }
}
