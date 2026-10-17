package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprcta;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprnnca;
import com.spire.presentation.packages.sprpkja;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrpha;
import com.spire.presentation.packages.sprvfja;
import com.spire.presentation.packages.sprxjg;
public final class sprmbka {
   public static final char spr_u201D_ = '\uffff';
   public static final char spr_u2031_ = '\u0000';

   public static int spr_u2018__u2447__uFEFF__u2014_/* $VF was: spr‘⑇﻿— */(char i, Object object) {
      if (object == null) {
         return 1;
      } else if (object.getClass() != Character.class) {
         throw new sprquha(sprnnca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004w>c76;erx=brwrE+e&s?8\u0011~3d"));
      } else {
         return i - sprpkja.spr_u222F__u2019_/* $VF was: spr∯’ */(object);
      }
   }

   public static boolean spr_u222E__u2440__uFEFF__u2014_/* $VF was: spr∮⑀﻿— */(String s, int i) {
      spr_u258E__u2447__uFEFF__u2014_/* $VF was: spr▎⑇﻿— */(s, i);
      return spr_u25A6__u252A_/* $VF was: spr▦┪ */(s.charAt(i));
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 3;
      int l1 = 2 << 3 ^ 4;
      int i2 = 3 << 3 ^ 4;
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

   public static boolean spr_u2578__u2446__uFEFF__u2014_/* $VF was: spr╸⑆﻿— */(char i) {
      return i >= 56320 && i <= 57343;
   }

   public static boolean spr_u2579__u251F_/* $VF was: spr╹┟ */(char i) {
      int j;
      return (j = spr_u25D1__u2447__uFEFF__u2014_/* $VF was: spr◑⑇﻿— */((char)i)) >= 25 && j <= 28;
   }

   public static boolean spr_u2154__u2447__uFEFF__u2014_/* $VF was: spr⅔⑇﻿— */(String s, int i) {
      return spr_u25A2__u2446__uFEFF__u2014_/* $VF was: spr▢⑆﻿— */(s, i) == 8;
   }

   public static boolean spr_u2522__u2447__uFEFF__u2014_/* $VF was: spr┢⑇﻿— */(char i) {
      return i >= 55296 && i <= 56319;
   }

   public static boolean spr_u06E9__u2523_/* $VF was: spr۩┣ */(String s, int i) {
      spr_u258E__u2447__uFEFF__u2014_/* $VF was: spr▎⑇﻿— */(s, i);
      return i + 1 < s.length() && spr_u00B6__u2447__uFEFF__u2014_/* $VF was: spr¶⑇﻿— */(s.charAt(i), s.charAt(i + 1));
   }

   public static char spr_u2584__u252A_/* $VF was: spr▄┪ */(char i) {
      return Character.toUpperCase((char)i);
   }

   public static boolean spr_u2557__u2447__uFEFF__u2014_/* $VF was: spr╗⑇﻿— */(String s, int i) {
      spr_u258E__u2447__uFEFF__u2014_/* $VF was: spr▎⑇﻿— */(s, i);
      return spr_u2579__u251F_/* $VF was: spr╹┟ */(s.charAt(i));
   }

   public static boolean spr_u2153__u2447__uFEFF__u2014_/* $VF was: spr⅓⑇﻿— */(String s, int i) {
      spr_u258E__u2447__uFEFF__u2014_/* $VF was: spr▎⑇﻿— */(s, i);
      return spr_u25A9__u25D1_/* $VF was: spr▩◑ */(s.charAt(i));
   }

   public static char spr_u25A8__u2446__uFEFF__u2014_/* $VF was: spr▨⑆﻿— */(char i, sprvfja sprvfja) {
      if (sprvfja == null) {
         throw new sprkyja("culture");
      } else {
         return sprvfja.spr_u2555__u232C__uFEFF__u2014_/* $VF was: spr╕⌬﻿— */().spr_u21A0__u232C__uFEFF__u2014_/* $VF was: spr↠⌬﻿— */((char)i);
      }
   }

   public static boolean spr_u2514__u2447__uFEFF__u2014_/* $VF was: spr└⑇﻿— */(String s, int i) {
      return spr_u25A2__u2446__uFEFF__u2014_/* $VF was: spr▢⑆﻿— */(s, i) == 14;
   }

   public static boolean spr_u203C__u25A1_/* $VF was: spr‼□ */(char i) {
      int j;
      return (j = spr_u25D1__u2447__uFEFF__u2014_/* $VF was: spr◑⑇﻿— */((char)i)) <= 4 || j == 8;
   }

   public static char spr_u2242__u2447__uFEFF__u2014_/* $VF was: spr≂⑇﻿— */(char i, sprvfja sprvfja) {
      if (sprvfja == null) {
         throw new sprkyja("culture");
      } else {
         return sprvfja.spr_u2555__u232C__uFEFF__u2014_/* $VF was: spr╕⌬﻿— */().spr_u2547__u232B__uFEFF__u2014_/* $VF was: spr╇⌫﻿— */((char)i);
      }
   }

   public static boolean spr_u2155__u2446__uFEFF__u2014_/* $VF was: spr⅕⑆﻿— */(String s, int i) {
      spr_u258E__u2447__uFEFF__u2014_/* $VF was: spr▎⑇﻿— */(s, i);
      return spr_u252C__u2446__uFEFF__u2014_/* $VF was: spr┬⑆﻿— */(s.charAt(i));
   }

   public static boolean spr_u3028__u2446__uFEFF__u2014_/* $VF was: spr〨⑆﻿— */(char i) {
      return spr_u25D1__u2447__uFEFF__u2014_/* $VF was: spr◑⑇﻿— */((char)i) == 1;
   }

   public static boolean spr_u2109__u252A_/* $VF was: spr℉┪ */(char i) {
      return i >= 55296 && i <= 57343;
   }

   public static boolean spr_u2584__u2447__uFEFF__u2014_/* $VF was: spr▄⑇﻿— */(String s, int i) {
      spr_u258E__u2447__uFEFF__u2014_/* $VF was: spr▎⑇﻿— */(s, i);
      return spr_u2522__u2447__uFEFF__u2014_/* $VF was: spr┢⑇﻿— */(s.charAt(i));
   }

   public static boolean spr_u2500__u2447__uFEFF__u2014_/* $VF was: spr─⑇﻿— */(String s, int i) {
      spr_u258E__u2447__uFEFF__u2014_/* $VF was: spr▎⑇﻿— */(s, i);
      return spr_u3028__u2446__uFEFF__u2014_/* $VF was: spr〨⑆﻿— */(s.charAt(i));
   }

   public static boolean spr_u25A1__u2446__uFEFF__u2014_/* $VF was: spr□⑆﻿— */(String s, int i) {
      spr_u258E__u2447__uFEFF__u2014_/* $VF was: spr▎⑇﻿— */(s, i);
      return spr_u203C__u25A1_/* $VF was: spr‼□ */(s.charAt(i));
   }

   public static boolean spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(char i) {
      int j;
      return i >= 5760 ? (j = spr_u25D1__u2447__uFEFF__u2014_/* $VF was: spr◑⑇﻿— */((char)i)) > 10 && j <= 13 && i != 8203 : i == 32 || i >= 9 && i <= 13 || i == 133 || i == 160;
   }

   public static int spr_u2532__u2447__uFEFF__u2014_/* $VF was: spr┲⑇﻿— */(char i, char j) {
      return i - j;
   }

   public static char spr_u3004__u252A_/* $VF was: spr〄┪ */(char i) {
      return Character.toLowerCase((char)i);
   }

   public static boolean spr_u2509__u2447__uFEFF__u2014_/* $VF was: spr┉⑇﻿— */(char i, Object object) {
      return object.getClass() == Character.class && i == sprpkja.spr_u222F__u2019_/* $VF was: spr∯’ */(object);
   }

   public int spr_u2539__u201C_/* $VF was: spr┹“ */() {
      return 4;
   }

   public static boolean spr_u25CF__u2446__uFEFF__u2014_/* $VF was: spr●⑆﻿— */(String s, int i) {
      spr_u258E__u2447__uFEFF__u2014_/* $VF was: spr▎⑇﻿— */(s, i);
      return spr_u2505__u2447__uFEFF__u2014_/* $VF was: spr┅⑇﻿— */(s.charAt(i));
   }

   public static int spr_u252A__u2447__uFEFF__u2014_/* $VF was: spr┪⑇﻿— */(char i) {
      return i | i << 16;
   }

   public static boolean spr_u25A9__u25D1_/* $VF was: spr▩◑ */(char i) {
      int j;
      return (j = spr_u25D1__u2447__uFEFF__u2014_/* $VF was: spr◑⑇﻿— */((char)i)) >= 11 && j <= 13;
   }

   public static boolean spr_u258E__u2446__uFEFF__u2014_/* $VF was: spr▎⑆﻿— */(char i) {
      return spr_u25D1__u2447__uFEFF__u2014_/* $VF was: spr◑⑇﻿— */((char)i) == 14;
   }

   public static boolean spr_u258A__u2446__uFEFF__u2014_/* $VF was: spr▊⑆﻿— */(String s, int i) {
      spr_u258E__u2447__uFEFF__u2014_/* $VF was: spr▎⑇﻿— */(s, i);
      return spr_u2578__u2446__uFEFF__u2014_/* $VF was: spr╸⑆﻿— */(s.charAt(i));
   }

   public static double spr_u258F__u2447__uFEFF__u2014_/* $VF was: spr▏⑇﻿— */(String s, int i) {
      spr_u258E__u2447__uFEFF__u2014_/* $VF was: spr▎⑇﻿— */(s, i);
      return Character.getNumericValue(s.charAt(i));
   }

   public static char spr_u2547__u232B__uFEFF__u2014_/* $VF was: spr╇⌫﻿— */(char i) {
      return spr_u2242__u2447__uFEFF__u2014_/* $VF was: spr≂⑇﻿— */((char)i, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static boolean spr_u00AE__u2447__uFEFF__u2014_/* $VF was: spr®⑇﻿— */(char i) {
      int j;
      return (j = spr_u25D1__u2447__uFEFF__u2014_/* $VF was: spr◑⑇﻿— */((char)i)) >= 8 && j <= 10;
   }

   public static boolean spr_u233A__u2447__uFEFF__u2014_/* $VF was: spr⌺⑇﻿— */(String s, int i) {
      spr_u258E__u2447__uFEFF__u2014_/* $VF was: spr▎⑇﻿— */(s, i);
      return spr_u2109__u252A_/* $VF was: spr℉┪ */(s.charAt(i));
   }

   public static String spr_u253F__u2447__uFEFF__u2014_/* $VF was: spr┿⑇﻿— */(char i, sprcta sprcta) {
      return spr_u00A9__u2447__uFEFF__u2014_/* $VF was: spr©⑇﻿— */((char)i);
   }

   public static boolean spr_u25CD__u2446__uFEFF__u2014_/* $VF was: spr◍⑆﻿— */(String s, char[] achar) {
      if (s != null && s.length() == 1) {
         achar[0] = s.charAt(0);
         return true;
      } else {
         achar[0] = 0;
         return false;
      }
   }

   public static boolean spr_u222E__u25A1_/* $VF was: spr∮□ */(char i) {
      return spr_u25D1__u2447__uFEFF__u2014_/* $VF was: spr◑⑇﻿— */((char)i) == 8;
   }

   public static char spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      if (s == null) {
         throw new sprkyja("s");
      } else if (s.length() != 1) {
         throw new sprrpha(sprnnca.spr_u2156__u201C_/* $VF was: spr⅖“ */("eru=x&w;x!6?y srb:w<6=x761~3d3u&s 8"));
      } else {
         return s.charAt(0);
      }
   }

   public static int spr_u2525__u252A_/* $VF was: spr┥┪ */(String s, int i) {
      spr_u258E__u2447__uFEFF__u2014_/* $VF was: spr▎⑇﻿— */(s, i);
      if (!spr_u2109__u252A_/* $VF was: spr℉┪ */(s.charAt(i))) {
         return s.charAt(i);
      }

      if (spr_u2522__u2447__uFEFF__u2014_/* $VF was: spr┢⑇﻿— */(s.charAt(i)) && i != s.length() - 1 && spr_u2578__u2446__uFEFF__u2014_/* $VF was: spr╸⑆﻿— */(s.charAt(i + 1))) {
         return spr_u00B6__u2523_/* $VF was: spr¶┣ */(s.charAt(i), s.charAt(i + 1));
      }

      String s1 = sprxjg.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         " -\u0011e\u00071\u0006,\u001a\"T&\u001b+\u0000$\u001d+\u0007e\u001d+\u0002$\u0018,\u0010e\u00070\u00067\u001b\"\u00151\u0011e\u0004$\u001d7T&\u001c$\u0006$\u00171\u00117T$\u0000e\u000fu\t"
      );
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = i;
      throw new sprquha(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject));
   }

   public static boolean spr_u00B6__u2447__uFEFF__u2014_/* $VF was: spr¶⑇﻿— */(char i, char j) {
      return i < 55296 || i > 56319 ? false : j >= 56320 && j <= 57343;
   }

   public static boolean spr_u2505__u2447__uFEFF__u2014_/* $VF was: spr┅⑇﻿— */(char i) {
      int j;
      return (j = spr_u25D1__u2447__uFEFF__u2014_/* $VF was: spr◑⑇﻿— */((char)i)) >= 18 && j <= 24;
   }

   public static String spr_u00A9__u2447__uFEFF__u2014_/* $VF was: spr©⑇﻿— */(char i) {
      return sprraia.spr_u203C__u222B__uFEFF__u2014_/* $VF was: spr‼∫﻿— */((char)i, 1);
   }

   public static boolean spr_u252D__u2447__uFEFF__u2014_/* $VF was: spr┭⑇﻿— */(char i, char j) {
      return i == j;
   }

   public static int spr_u25D1__u2447__uFEFF__u2014_/* $VF was: spr◑⑇﻿— */(char i) {
      int j = Character.getType((char)i);
      if (i == 173) {
         j = 20;
      }

      return spr_u2109__u2446__uFEFF__u2014_/* $VF was: spr℉⑆﻿— */(j);
   }

   public static boolean spr_u251F__u2447__uFEFF__u2014_/* $VF was: spr┟⑇﻿— */(String s, int i) {
      spr_u258E__u2447__uFEFF__u2014_/* $VF was: spr▎⑇﻿— */(s, i);
      return spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(s.charAt(i));
   }

   public static int spr_u00B6__u2523_/* $VF was: spr¶┣ */(char i, char j) {
      if (i < 55296 || 56319 < i) {
         throw new sprawja(sprnnca.spr_u2156__u201C_/* $VF was: spr⅖“ */("~;q:E'd y5w&s"));
      } else if (j >= 56320 && 57343 >= j) {
         return 65536 + (i - 55296 << 10) + (j - 56320);
      } else {
         throw new sprawja(sprxjg.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u001b2'0\u00067\u001b\"\u00151\u0011"));
      }
   }

   public static char spr_u21A0__u232C__uFEFF__u2014_/* $VF was: spr↠⌬﻿— */(char i) {
      return spr_u25A8__u2446__uFEFF__u2014_/* $VF was: spr▨⑆﻿— */((char)i, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static boolean spr_u25A6__u252A_/* $VF was: spr▦┪ */(char i) {
      return spr_u25D1__u2447__uFEFF__u2014_/* $VF was: spr◑⑇﻿— */((char)i) <= 4;
   }

   public static boolean spr_u322B__u20E1__u2447__uFEFF__u2014_/* $VF was: spr㈫⃡⑇﻿— */(String s, int i) {
      spr_u258E__u2447__uFEFF__u2014_/* $VF was: spr▎⑇﻿— */(s, i);
      return spr_u00AE__u2447__uFEFF__u2014_/* $VF was: spr®⑇﻿— */(s.charAt(i));
   }

   public static String spr_u253A__u252A_/* $VF was: spr┺┪ */(int i) {
      if (i < 0 || i > 1114111) {
         throw new sprawja(
            sprnnca.spr_u2156__u201C_/* $VF was: spr⅖“ */("c&pa$"),
            sprxjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u001c T$\u0006\"\u0001(\u0011+\u0000e\u00190\u00071T'\u0011e\u00127\u001b(TuT1\u001beD=Eu2\u00032\u0003Z")
         );
      }

      if (55296 <= i && i <= 57343) {
         throw new sprawja(
            sprnnca.spr_u2156__u201C_/* $VF was: spr⅖“ */("c&pa$"),
            sprxjg.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               " -\u0011e\u00157\u00130\u0019 \u001a1T(\u00016\u0000e\u001a*\u0000e\u0016 T,\u001ae\u00070\u00067\u001b\"\u00151\u0011e\u0004$\u001d7T7\u0015+\u0013 Z"
            )
         );
      }

      if (i < 65536) {
         return sprraia.spr_u203C__u222B__uFEFF__u2014_/* $VF was: spr‼∫﻿— */((char)i, 1);
      }

      i -= 65536;
      char[] achar = new char[2];
      boolean flag = true;
      achar[0] = (char)((i >> 10) + 55296);
      achar[1] = (char)(i % 1024 + 56320);
      return sprraia.spr_u2159__u21C6__uFEFF__u2014_/* $VF was: spr⅙⇆﻿— */(achar);
   }

   public static boolean spr_u252C__u2446__uFEFF__u2014_/* $VF was: spr┬⑆﻿— */(char i) {
      return spr_u25D1__u2447__uFEFF__u2014_/* $VF was: spr◑⑇﻿— */((char)i) == 0;
   }

   public static int spr_u25A2__u2446__uFEFF__u2014_/* $VF was: spr▢⑆﻿— */(String s, int i) {
      spr_u258E__u2447__uFEFF__u2014_/* $VF was: spr▎⑇﻿— */(s, i);
      return spr_u2582__u2447__uFEFF__u2014_/* $VF was: spr▂⑇﻿— */(s.charAt(i))
         ? spr_u25D1__u2447__uFEFF__u2014_/* $VF was: spr◑⑇﻿— */(s.charAt(i))
         : spr_u2109__u2446__uFEFF__u2014_/* $VF was: spr℉⑆﻿— */(Character.getType(Character.codePointAt(s, i)));
   }

   public static double spr_u253E__u2447__uFEFF__u2014_/* $VF was: spr┾⑇﻿— */(char i) {
      return Character.getNumericValue((char)i);
   }

   private static void spr_u258E__u2447__uFEFF__u2014_(String arg0, int arg1) {
      if (arg0 == null) {
         throw new sprkyja("s");
      } else if (arg1 < 0 || arg1 >= arg0.length()) {
         throw new sprawja(sprxjg.spr_u2156__u201C_("\u0011\u001c T3\u0015)\u0001 T*\u0012e\u001d+\u0010 \fe\u001d6T)\u00116\u0007e\u0000-\u0015+T?\u00117\u001biT*\u0006e\u00137\u0011$\u0000 \u0006e\u0000-\u0015+T*\u0006e\u00114\u0001$\u0018e\u0000*T1\u001c T)\u0011+\u00131\u001ce\u001b#T6Z"));
      }
   }

   private static /* synthetic */ int spr_u2109__u2446__uFEFF__u2014_(int arg0) {
        switch (arg0) {
            case 8: {
                int n = 6;
                return 6;
            }
            case 23: {
                int n = 18;
                return 18;
            }
            case 15: {
                int n = 14;
                return 14;
            }
            case 26: {
                int n = 26;
                return 26;
            }
            case 20: {
                int n = 19;
                return 19;
            }
            case 9: {
                int n = 8;
                return 8;
            }
            case 7: {
                int n = 7;
                return 7;
            }
            case 22: {
                int n = 21;
                return 21;
            }
            case 30: {
                int n = 23;
                return 23;
            }
            case 16: {
                int n = 15;
                return 15;
            }
            case 29: {
                int n = 22;
                return 22;
            }
            case 10: {
                int n = 9;
                return 9;
            }
            case 13: {
                int n = 12;
                return 12;
            }
            case 2: {
                int n = 1;
                return 1;
            }
            case 25: {
                int n = 25;
                return 25;
            }
            case 4: {
                int n = 3;
                return 3;
            }
            case 27: {
                int n = 27;
                return 27;
            }
            case 6: {
                int n = 5;
                return 5;
            }
            case 5: {
                int n = 4;
                return 4;
            }
            case 11: {
                int n = 10;
                return 10;
            }
            case 24: {
                int n = 24;
                return 24;
            }
            case 28: {
                int n = 28;
                return 28;
            }
            case 14: {
                int n = 13;
                return 13;
            }
            case 18: {
                int n = 17;
                return 17;
            }
            case 12: {
                int n = 11;
                return 11;
            }
            case 21: {
                int n = 20;
                return 20;
            }
            case 19: {
                int n = 16;
                return 16;
            }
            case 3: {
                int n = 2;
                return 2;
            }
            default: {
                int n = 29;
                return 29;
            }
            case 1: 
        }
        int n = 0;
        return 0;
    }

   private static boolean spr_u2582__u2447__uFEFF__u2014_(char arg0) {
      if (arg0 > 255) {
         return ((0 & 1) != 0);
      } else {
         return ((1 & 1) != 0);
      }
   }
}
