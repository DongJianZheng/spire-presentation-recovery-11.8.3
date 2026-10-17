package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprpzz {
   private static final int spr_u2018_ = 56320;
   private static final int spr_u2020_ = 55296;
   private static final int spr_u2026_ = 57343;
   private static final int spr_u203C_ = 56319;
   private static final int spr_u201D_ = 1114111;
   private static final int spr_u2031_ = 65536;

   public static int spr_u00B6__u2523_/* $VF was: spr¶┣ */(char i, char j) {
      if (!spr_u00A7__u2523_/* $VF was: spr§┣ */((char)i)) {
         throw new IllegalArgumentException(sprrfz.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u0003J\u0003U\u0007L\u0007JBV\u0003U\u0007\u0002BT\u0007Y\u0006"));
      } else if (!spr_u2503__u252A_/* $VF was: spr┃┪ */((char)j)) {
         throw new IllegalArgumentException(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ljnjqnhnn+rjqn&+hjug"));
      } else {
         return (i - 55296) * 1024 + (j - 56320) + 65536;
      }
   }

   public static boolean spr_u2109__u252A_/* $VF was: spr℉┪ */(char i) {
      return spr_u00A7__u2523_/* $VF was: spr§┣ */((char)i) || spr_u2503__u252A_/* $VF was: spr┃┪ */((char)i);
   }

   public static boolean spr_u2449__u252A_/* $VF was: spr⑉┪ */(int i) {
      return i >= 65536 && i <= 1114111;
   }

   public static String spr_u215D__u252A_/* $VF was: spr⅝┪ */(int[] aint) {
      if (aint != null && aint.length >= 1) {
         StringBuilder stringbuilder = new StringBuilder();
         int[] a = aint;
         int i = aint.length;

         int ax;
         for (int k = ax = 0; k < i; k = ax) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, spr_u253A__u252A_/* $VF was: spr┺┪ */(a[ax++]));
         }

         return stringbuilder.toString();
      } else {
         return "";
      }
   }

   public static String spr_u253A__u252A_/* $VF was: spr┺┪ */(int i) {
      if (!spr_u2510__u252A_/* $VF was: spr┐┪ */(i)) {
         throw new IllegalArgumentException(
            sprrfz.spr_u2156__u201C_/* $VF was: spr⅖“ */("2Y\u0010Y\u000f]\u0016]\u0010\u0018\fY\u000f]X\u0018\u0017L\u0004\u000bP{\nY\u0010")
         );
      } else if (spr_u2449__u252A_/* $VF was: spr⑉┪ */(i)) {
         int j = (char)((i - 65536) / 1024 + 55296);
         int k = (char)((i - 65536) % 1024 + 56320);
         char[] achar = new char[2];
         boolean flag = true;
         achar[0] = (char)j;
         achar[1] = (char)k;
         return new String(achar);
      } else {
         return sprraia.spr_u203C__u222B__uFEFF__u2014_/* $VF was: spr‼∫﻿— */((char)i, 1);
      }
   }

   public static boolean spr_u2510__u252A_/* $VF was: spr┐┪ */(int i) {
      return i >= 0 && i < 55296 || i > 57343 && i <= 1114111;
   }

   public static boolean spr_u06E9__u2523_/* $VF was: spr۩┣ */(String s, int i) {
      if (s == null) {
         throw new NullPointerException("s");
      } else if (i >= 0 && i < s.length()) {
         return i == s.length() - 1 ? false : spr_u00A7__u2523_/* $VF was: spr§┣ */(s.charAt(i)) && spr_u2503__u252A_/* $VF was: spr┃┪ */(s.charAt(i + 1));
      } else {
         throw new IllegalArgumentException(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ljnjqnhnn+rjqn&+ldobhbse"));
      }
   }

   public static String spr_u257F__u252A_/* $VF was: spr╿┪ */(int[] aint, int i, int j) {
      if (aint == null || aint.length < 1) {
         return "";
      }

      if (i < 0 || i >= aint.length) {
         throw new IllegalArgumentException(sprrfz.spr_u2156__u201C_/* $VF was: spr⅖“ */("2Y\u0010Y\u000f]\u0016]\u0010\u0018\fY\u000f]X\u0018\u0011L\u0003J\u0016"));
      }

      if (j >= i && j <= aint.length) {
         StringBuilder stringbuilder = new StringBuilder();

         int a;
         for (int l = a = i; l < j; l = a) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, spr_u253A__u252A_/* $VF was: spr┺┪ */(aint[a++]));
         }

         return stringbuilder.toString();
      } else {
         throw new IllegalArgumentException(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("[}y}fy\u007fyy<e}fy1<nro"));
      }
   }

   public static int spr_u2525__u252A_/* $VF was: spr┥┪ */(String s, int i) {
      if (s == null) {
         throw new NullPointerException("s");
      } else if (i < 0 || i >= s.length()) {
         throw new IllegalArgumentException(sprrfz.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u0003J\u0003U\u0007L\u0007JBV\u0003U\u0007\u0002BH\rK\u000bL\u000bW\f"));
      } else if (!spr_u2109__u252A_/* $VF was: spr℉┪ */(s.charAt(i))) {
         return s.charAt(i);
      } else if (spr_u06E9__u2523_/* $VF was: spr۩┣ */(s, i)) {
         return spr_u00B6__u2523_/* $VF was: spr¶┣ */(s.charAt(i), s.charAt(i + 1));
      } else {
         throw new IllegalArgumentException(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Htjnj\u007f\u007fyyo+ux<es\u007f<j<}}guo<xiynd{jhn<{}bn%"));
      }
   }

   @sprtea
   public static int spr_u2512__u252A_/* $VF was: spr┒┪ */(int i) {
      if (!spr_u2510__u252A_/* $VF was: spr┐┪ */(i)) {
         throw new IllegalArgumentException(
            sprrfz.spr_u2156__u201C_/* $VF was: spr⅖“ */("2Y\u0010Y\u000f]\u0016]\u0010\u0018\fY\u000f]X\u0018\u0017L\u0004\u000bP{\nY\u0010")
         );
      } else {
         return spr_u2449__u252A_/* $VF was: spr⑉┪ */(i) ? 2 : 1;
      }
   }

   public static int[] spr_u2541__u252A_/* $VF was: spr╁┪ */(String s) {
      if (sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s)) {
         int[] aint = new int[0];
         boolean flag = true;
         return aint;
      }

      sprvrx sprvrx = new sprvrx();
      Iterator a;
      Iterator iterator1 = a = new sprdyz(s).iterator();

      while (iterator1.hasNext()) {
         int ax = (Integer)a.next();
         iterator1 = a;
         sprvrx.add(ax);
      }

      return spr_u2539__u25A1_/* $VF was: spr┹□ */(sprvrx.toArray());
   }

   public static boolean spr_u2503__u252A_/* $VF was: spr┃┪ */(char i) {
      return i >= 56320 && i <= 57343;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 1 << 1;
      int k1 = (3 ^ 5) << 3 ^ 4;
      int l1 = 5 << 4 ^ 3 << 2 ^ 1;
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

   public static boolean spr_u00A7__u2523_/* $VF was: spr§┣ */(char i) {
      return i >= 55296 && i <= 56319;
   }

   private static int[] spr_u2539__u25A1_(java.lang.Object[] arg0) {
      int recoveredValue0 = arg0.length;
      if (recoveredValue0 > 0) {
         int recoveredValue1 = arg0.length;
         int[] recoveredValue2 = new int[recoveredValue1];
         int[] recoveredValue3 = recoveredValue2;
         int recoveredValue4 = 0;
         int recoveredValue5 = (int)(recoveredValue4);
         int recoveredValue6 = (int)(0);
         looprecoveredValue7: while (true) {
            int recoveredValue8 = arg0.length;
            if (recoveredValue6 >= recoveredValue8) {
               return (int[])(recoveredValue3);
            } else {
               java.lang.String recoveredValue9 = ((java.lang.Object)(arg0)).toString();
               char[] recoveredValue10 = ((java.lang.String)(recoveredValue9)).toCharArray();
               char[] recoveredValue11 = recoveredValue10;
               int recoveredValue12 = recoveredValue10.length;
               int recoveredValue13 = recoveredValue12;
               int recoveredValue14 = 0;
               int recoveredValue15 = (int)(recoveredValue14);
               int recoveredValue16 = (int)(0);
               looprecoveredValue17: while (true) {
                  if (recoveredValue16 >= recoveredValue13) {
                     java.lang.Object recoveredValue18 = arg0[recoveredValue5];
                     java.lang.String recoveredValue19 = ((java.lang.Object)(recoveredValue18)).toString();
                     int recoveredValue20 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue19));
                     int recoveredValue21 = recoveredValue5 + (1);
                     recoveredValue3[recoveredValue5] = recoveredValue20;
                     int recoveredValue22 = (int)(recoveredValue21);
                     int recoveredValue23 = (int)(recoveredValue21);
                     recoveredValue5 = recoveredValue22;
                     recoveredValue6 = recoveredValue23;
                     continue looprecoveredValue7;
                  } else {
                     char recoveredValue24 = recoveredValue11[recoveredValue15];
                     boolean recoveredValue25 = java.lang.Character.isDigit((char)(recoveredValue24));
                     if ((recoveredValue25 ? 1 : 0) != 0) {
                        int recoveredValue26 = recoveredValue15 + (1);
                        int recoveredValue27 = (int)(recoveredValue26);
                        int recoveredValue28 = (int)(recoveredValue26);
                        recoveredValue15 = recoveredValue27;
                        recoveredValue16 = recoveredValue28;
                        continue looprecoveredValue17;
                     } else {
                        return (int[])(null);
                     }
                  }
               }
            }
         }
      } else {
         return (int[])(null);
      }
   }
}
