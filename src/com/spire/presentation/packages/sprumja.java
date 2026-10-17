package com.spire.presentation.packages;

import java.util.TimeZone;

public class sprumja {
   public static String spr_u2550__u2440__uFEFF__u2014_/* $VF was: spr═⑀﻿— */(sprgtja sprgtja, String s, sprmeja sprmeja) {
      return spr_u2031__u2444__uFEFF__u2014_/* $VF was: spr‱⑄﻿— */(sprgtja.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), null, s, sprmeja);
   }

   public static String spr_u2031__u2444__uFEFF__u2014_/* $VF was: spr‱⑄﻿— */(sprgtja sprgtja, sprfoha sprfoha, String s, sprmeja sprmeja) {
      StringBuilder stringbuilder = new StringBuilder(s.length() + 10);
      int i;
      int k1 = i = 0;

      while (k1 < s.length()) {
         int j;
         label207: {
            boolean flag = false;
            char c0;
            switch (c0 = s.charAt(i)) {
               case '"':
               case '\'':

                  j = spr_u203B__u2444__uFEFF__u2014_/* $VF was: spr※⑄﻿— */(s, i, stringbuilder);
                  k1 = i;
                  break label207;
               case '#':
               case '$':
               case '&':
               case '(':
               case ')':
               case '*':
               case '+':
               case ',':
               case '-':
               case '.':
               case '0':
               case '1':
               case '2':
               case '3':
               case '4':
               case '5':
               case '6':
               case '7':
               case '8':
               case '9':
               case ';':
               case '<':
               case '=':
               case '>':
               case '?':
               case '@':
               case 'A':
               case 'B':
               case 'C':
               case 'D':
               case 'G':
               case 'I':
               case 'J':
               case 'L':
               case 'N':
               case 'O':
               case 'P':
               case 'Q':
               case 'R':
               case 'S':
               case 'T':
               case 'U':
               case 'V':
               case 'W':
               case 'X':
               case 'Y':
               case 'Z':
               case '[':
               case ']':
               case '^':
               case '_':
               case '`':
               case 'b':
               case 'c':
               case 'e':
               case 'i':
               case 'j':
               case 'k':
               case 'l':
               case 'n':
               case 'o':
               case 'p':
               case 'q':
               case 'r':
               case 'u':
               case 'v':
               case 'w':
               case 'x':
               default:
                  stringbuilder.append(c0);
                  j = 1;
                  break;
               case '%':
                  if (i >= s.length() - 1) {
                     throw new sprrpha(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("~9:m{|5}{v=9?x/|{m2t>9(m)p5~"));
                  }

                  if (s.charAt(i + 1) == '%') {
                     throw new sprrpha(sprhig.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0017K[\u0005\u0012\u000fS\u001fWKA\u001f@\u0002\\\f"));
                  }

                  j = 1;
                  k1 = i;
                  break label207;
               case '/':
                  stringbuilder.append(sprmeja.spr_u25CF__u232B__uFEFF__u2014_/* $VF was: spr●⌫﻿— */());
                  j = 1;
                  k1 = i;
                  break label207;
               case ':':
                  stringbuilder.append(sprmeja.spr_u2551__u232B__uFEFF__u2014_/* $VF was: spr║⌫﻿— */());
                  j = 1;
                  k1 = i;
                  break label207;
               case 'E':
                  if ((j = spr_u2544__u2440__uFEFF__u2014_/* $VF was: spr╄⑀﻿— */(s, i, c0)) == 4) {
                     k1 = i;
                     stringbuilder.append(
                        sprmeja.spr_u2019__u232C__uFEFF__u2014_/* $VF was: spr’⌬﻿— */(
                           sprmeja.spr_u258B__u232B__uFEFF__u2014_/* $VF was: spr▋⌫﻿— */().spr_u2525__u2122_/* $VF was: spr┥™ */(sprgtja.spr_u215C__u2530_/* $VF was: spr⅜┰ */())
                        )
                     );
                     break label207;
                  }
                  break;
               case 'F':
               case 'f':
                  if (c0 == 'F') {
                     flag = true;
                  }

                  if ((j = spr_u2544__u2440__uFEFF__u2014_/* $VF was: spr╄⑀﻿— */(s, i, c0)) > 7) {
                     throw new sprrpha(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("P5o:u2}{_4k6x/9\bm)p5~"));
                  }

                  int l = (int)(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() % 10000000L / (long)Math.pow(10.0, 7 - j));
                  int i1 = stringbuilder.length();
                  spr_u3180__u2440__uFEFF__u2014_/* $VF was: sprㆀ⑀﻿— */(stringbuilder, l, j);
                  if (flag) {
                     StringBuilder stringbuilder2 = stringbuilder;

                     while (stringbuilder2.length() > i1 && stringbuilder.charAt(stringbuilder.length() - 1) == '0') {
                        stringbuilder2 = stringbuilder;
                        stringbuilder.setLength(stringbuilder.length() - 1);
                     }

                     if (l == 0 && i1 > 0 && stringbuilder.charAt(i1 - 1) == '.') {
                        k1 = i;
                        stringbuilder.setLength(stringbuilder.length() - 1);
                        break label207;
                     }
                  }
                  break;
               case 'H':
                  j = spr_u2544__u2440__uFEFF__u2014_/* $VF was: spr╄⑀﻿— */(s, i, c0);
                  spr_u3180__u2440__uFEFF__u2014_/* $VF was: sprㆀ⑀﻿— */(stringbuilder, sprgtja.spr_u2155__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅕﻿—﻿— */(), j == 1 ? 1 : 2);
                  k1 = i;
                  break label207;
               case 'K':
                  j = 1;
                  if (sprfoha == null && sprgtja.spr_u25A5__u2530_/* $VF was: spr▥┰ */() != 2L) {
                     if (sprgtja.spr_u25A5__u2530_/* $VF was: spr▥┰ */() == 1L) {
                        k1 = i;
                        stringbuilder.append('Z');
                        break label207;
                     }
                     break;
                  }

                  sprfoha sprfohax = sprfoha != null
                     ? sprfoha
                     : sprdoha.spr_u3028__u21C7__uFEFF__u2014_/* $VF was: spr〨⇇﻿— */(TimeZone.getDefault(), sprgtja.spr_u215C__u2530_/* $VF was: spr⅜┰ */()).spr_u215C__u2530_/* $VF was: spr⅜┰ */();
                  StringBuilder stringbuilder1;
                  if (sprfohax.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() >= 0L) {
                     stringbuilder.append('+');
                     stringbuilder1 = stringbuilder;
                  } else {
                     stringbuilder.append('-');
                     stringbuilder1 = stringbuilder;
                  }

                  stringbuilder1.append(
                     sprmija.spr_u2506__u21C7__uFEFF__u2014_/* $VF was: spr┆⇇﻿— */(Math.abs(sprfohax.spr_u2581__u21C7__uFEFF__u2014_/* $VF was: spr▁⇇﻿— */()), sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f+"))
                  );
                  stringbuilder.append(':');
                  stringbuilder.append(
                     sprmija.spr_u2506__u21C7__uFEFF__u2014_/* $VF was: spr┆⇇﻿— */(Math.abs(sprfohax.spr_u2440__u21C7__uFEFF__u2014_/* $VF was: spr⑀⇇﻿— */()), sprhig.spr_u2156__u201C_/* $VF was: spr⅖“ */("vY"))
                  );
                  k1 = i;
                  break label207;
               case 'M':
                  j = spr_u2544__u2440__uFEFF__u2014_/* $VF was: spr╄⑀﻿— */(s, i, c0);
                  int j1 = sprmeja.spr_u258B__u232B__uFEFF__u2014_/* $VF was: spr▋⌫﻿— */().spr_u2510__u2122_/* $VF was: spr┐™ */(sprgtja.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
                  if (j <= 2) {
                     k1 = i;
                     spr_u3180__u2440__uFEFF__u2014_/* $VF was: sprㆀ⑀﻿— */(stringbuilder, j1, j);
                     break label207;
                  }

                  if (j == 3) {
                     k1 = i;
                     stringbuilder.append(sprmeja.spr_u257F__u232C__uFEFF__u2014_/* $VF was: spr╿⌬﻿— */(j1));
                     break label207;
                  }

                  if (spr_u224B__u2440__uFEFF__u2014_/* $VF was: spr≋⑀﻿— */(s) && sprmeja.spr_u2507__u232C__uFEFF__u2014_/* $VF was: spr┇⌬﻿— */() != null && sprmeja.spr_u2507__u232C__uFEFF__u2014_/* $VF was: spr┇⌬﻿— */().length > 0
                     )
                   {
                     k1 = i;
                     stringbuilder.append(sprmeja.spr_u2507__u232C__uFEFF__u2014_/* $VF was: spr┇⌬﻿— */()[j1 - 1]);
                     break label207;
                  }

                  stringbuilder.append(sprmeja.spr_u2527__u232B__uFEFF__u2014_/* $VF was: spr┧⌫﻿— */(j1));
                  k1 = i;
                  break label207;
               case '\\':
                  if (i >= s.length() - 1) {
                     throw new sprrpha(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00079:m{|5}{v=9?x/|{m2t>9(m)p5~"));
                  }

                  stringbuilder.append(s.charAt(i + 1));
                  j = 2;
                  k1 = i;
                  break label207;
               case 'a':
                  j = spr_u2544__u2440__uFEFF__u2014_/* $VF was: spr╄⑀﻿— */(s, i, c0);
                  String s2 = sprgtja.spr_u2155__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅕﻿—﻿— */() < 12
                     ? sprmeja.spr_u257E__u232B__uFEFF__u2014_/* $VF was: spr╾⌫﻿— */()
                     : sprmeja.spr_u2503__u232C__uFEFF__u2014_/* $VF was: spr┃⌬﻿— */();
                  k1 = i;
                  stringbuilder.append(s2);
                  break label207;
               case 'd':
                  if ((j = spr_u2544__u2440__uFEFF__u2014_/* $VF was: spr╄⑀﻿— */(s, i, c0)) <= 2) {
                     spr_u3180__u2440__uFEFF__u2014_/* $VF was: sprㆀ⑀﻿— */(
                        stringbuilder, sprmeja.spr_u258B__u232B__uFEFF__u2014_/* $VF was: spr▋⌫﻿— */().spr_u252A__u215F_/* $VF was: spr┪⅟ */(sprgtja.spr_u215C__u2530_/* $VF was: spr⅜┰ */()), j == 1 ? 1 : 2
                     );
                     k1 = i;
                  } else if (j == 3) {
                     k1 = i;
                     stringbuilder.append(
                        sprmeja.spr_u215A__u232B__uFEFF__u2014_/* $VF was: spr⅚⌫﻿— */(
                           sprmeja.spr_u258B__u232B__uFEFF__u2014_/* $VF was: spr▋⌫﻿— */().spr_u2525__u2122_/* $VF was: spr┥™ */(sprgtja.spr_u215C__u2530_/* $VF was: spr⅜┰ */())
                        )
                     );
                  } else {
                     stringbuilder.append(
                        sprmeja.spr_u2019__u232C__uFEFF__u2014_/* $VF was: spr’⌬﻿— */(
                           sprmeja.spr_u258B__u232B__uFEFF__u2014_/* $VF was: spr▋⌫﻿— */().spr_u2525__u2122_/* $VF was: spr┥™ */(sprgtja.spr_u215C__u2530_/* $VF was: spr⅜┰ */())
                        )
                     );
                     k1 = i;
                  }
                  break label207;
               case 'g':
                  if ((j = spr_u2544__u2440__uFEFF__u2014_/* $VF was: spr╄⑀﻿— */(s, i, c0)) >= 3) {
                     k1 = i;
                     stringbuilder.append(
                        sprmeja.spr_u2042__u232C__uFEFF__u2014_/* $VF was: spr⁂⌬﻿— */(
                           sprmeja.spr_u258B__u232B__uFEFF__u2014_/* $VF was: spr▋⌫﻿— */().spr_u2555__u215F_/* $VF was: spr╕⅟ */(sprgtja.spr_u215C__u2530_/* $VF was: spr⅜┰ */())
                        )
                     );
                  } else if (j >= 2) {
                     k1 = i;
                     stringbuilder.append(
                        sprmeja.spr_u257C__u232C__uFEFF__u2014_/* $VF was: spr╼⌬﻿— */(
                           sprmeja.spr_u258B__u232B__uFEFF__u2014_/* $VF was: spr▋⌫﻿— */().spr_u2555__u215F_/* $VF was: spr╕⅟ */(sprgtja.spr_u215C__u2530_/* $VF was: spr⅜┰ */())
                        )
                     );
                  } else {
                     stringbuilder.append(
                        sprmeja.spr_u224C__u232C__uFEFF__u2014_/* $VF was: spr≌⌬﻿— */(
                           sprmeja.spr_u258B__u232B__uFEFF__u2014_/* $VF was: spr▋⌫﻿— */().spr_u2555__u215F_/* $VF was: spr╕⅟ */(sprgtja.spr_u215C__u2530_/* $VF was: spr⅜┰ */())
                        )
                     );
                     k1 = i;
                  }
                  break label207;
               case 'h':
                  j = spr_u2544__u2440__uFEFF__u2014_/* $VF was: spr╄⑀﻿— */(s, i, c0);
                  int k;
                  if ((k = sprgtja.spr_u2155__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅕﻿—﻿— */() % 12) == 0) {
                     k = 12;
                  }

                  spr_u3180__u2440__uFEFF__u2014_/* $VF was: sprㆀ⑀﻿— */(stringbuilder, k, j == 1 ? 1 : 2);
                  k1 = i;
                  break label207;
               case 'm':
                  j = spr_u2544__u2440__uFEFF__u2014_/* $VF was: spr╄⑀﻿— */(s, i, c0);
                  spr_u3180__u2440__uFEFF__u2014_/* $VF was: sprㆀ⑀﻿— */(stringbuilder, sprgtja.spr_u215A__u2440__uFEFF__u2014_/* $VF was: spr⅚⑀﻿— */(), j == 1 ? 1 : 2);
                  k1 = i;
                  break label207;
               case 's':
                  j = spr_u2544__u2440__uFEFF__u2014_/* $VF was: spr╄⑀﻿— */(s, i, c0);
                  spr_u3180__u2440__uFEFF__u2014_/* $VF was: sprㆀ⑀﻿— */(stringbuilder, sprgtja.spr_u233E__u2440__uFEFF__u2014_/* $VF was: spr⌾⑀﻿— */(), j == 1 ? 1 : 2);
                  k1 = i;
                  break label207;
               case 't':
                  j = spr_u2544__u2440__uFEFF__u2014_/* $VF was: spr╄⑀﻿— */(s, i, c0);
                  String s1 = sprgtja.spr_u2155__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅕﻿—﻿— */() < 12
                     ? sprmeja.spr_u257E__u232B__uFEFF__u2014_/* $VF was: spr╾⌫﻿— */()
                     : sprmeja.spr_u2503__u232C__uFEFF__u2014_/* $VF was: spr┃⌬﻿— */();
                  if (j != 1) {
                     stringbuilder.append(s1);
                     k1 = i;
                     break label207;
                  }

                  if (s1.length() >= 1) {
                     k1 = i;
                     stringbuilder.append(s1.charAt(0));
                     break label207;
                  }
                  break;
               case 'y':
                  if ((j = spr_u2544__u2440__uFEFF__u2014_/* $VF was: spr╄⑀﻿— */(s, i, c0)) <= 2) {
                     k1 = i;
                     spr_u3180__u2440__uFEFF__u2014_/* $VF was: sprㆀ⑀﻿— */(
                        stringbuilder, sprmeja.spr_u258B__u232B__uFEFF__u2014_/* $VF was: spr▋⌫﻿— */().spr_u2516__u2122_/* $VF was: spr┖™ */(sprgtja.spr_u215C__u2530_/* $VF was: spr⅜┰ */()) % 100, j
                     );
                  } else {
                     spr_u3180__u2440__uFEFF__u2014_/* $VF was: sprㆀ⑀﻿— */(
                        stringbuilder, sprmeja.spr_u258B__u232B__uFEFF__u2014_/* $VF was: spr▋⌫﻿— */().spr_u2516__u2122_/* $VF was: spr┖™ */(sprgtja.spr_u215C__u2530_/* $VF was: spr⅜┰ */()), j
                     );
                     k1 = i;
                  }
                  break label207;
               case 'z':
                  j = spr_u2544__u2440__uFEFF__u2014_/* $VF was: spr╄⑀﻿— */(s, i, c0);
                  sprfoha sprfohax__local338_27 = sprfoha != null
                     ? sprfoha
                     : sprdoha.spr_u3028__u21C7__uFEFF__u2014_/* $VF was: spr〨⇇﻿— */(TimeZone.getDefault(), sprgtja.spr_u215C__u2530_/* $VF was: spr⅜┰ */()).spr_u215C__u2530_/* $VF was: spr⅜┰ */();
                  if (sprfohax__local338_27.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() >= 0L) {
                     stringbuilder.append('+');
                     k1 = j;
                  } else {
                     stringbuilder.append('-');
                     k1 = j;
                  }

                  switch (k1) {
                     case 1:

                        stringbuilder.append(Math.abs(sprfohax__local338_27.spr_u2581__u21C7__uFEFF__u2014_/* $VF was: spr▁⇇﻿— */()));
                        k1 = i;
                        break label207;
                     case 2:
                        stringbuilder.append(
                           sprmija.spr_u2506__u21C7__uFEFF__u2014_/* $VF was: spr┆⇇﻿— */(Math.abs(sprfohax__local338_27.spr_u2581__u21C7__uFEFF__u2014_/* $VF was: spr▁⇇﻿— */()), sprhig.spr_u2156__u201C_/* $VF was: spr⅖“ */("vY"))
                        );
                        k1 = i;
                        break label207;
                     default:
                        stringbuilder.append(
                           sprmija.spr_u2506__u21C7__uFEFF__u2014_/* $VF was: spr┆⇇﻿— */(
                              Math.abs(sprfohax__local338_27.spr_u2581__u21C7__uFEFF__u2014_/* $VF was: spr▁⇇﻿— */()), sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f+")
                           )
                        );
                        stringbuilder.append(':');
                        stringbuilder.append(
                           sprmija.spr_u2506__u21C7__uFEFF__u2014_/* $VF was: spr┆⇇﻿— */(Math.abs(sprfohax__local338_27.spr_u2440__u21C7__uFEFF__u2014_/* $VF was: spr⑀⇇﻿— */()), sprhig.spr_u2156__u201C_/* $VF was: spr⅖“ */("vY"))
                        );
                        k1 = i;
                        break label207;
                  }
            }

            k1 = i;
         }

         k1 = i = k1 + j;
      }

      return stringbuilder.toString();
   }

   public static int spr_u2544__u2440__uFEFF__u2014_/* $VF was: spr╄⑀﻿— */(String s, int i, char j) {
      int k = s.length();
      int l;
      int i1 = l = i + 1;

      while (i1 < k && s.charAt(l) == j) {
         i1 = ++l;
      }

      return l - i;
   }

   public static java.lang.String spr_u2590__u233E__uFEFF__u2014_(char arg0, com.spire.presentation.packages.sprmeja arg1, boolean[] arg2, boolean[] arg3, boolean arg4) {
      arg2[0] = ((0 & 1) != 0);
      arg3[0] = ((0 & 1) != 0);
      switch (arg0) {
         case 68: {
         com.spire.presentation.packages.sprmeja recoveredValue0 = (com.spire.presentation.packages.sprmeja)(arg1);
         looprecoveredValue1: while (true) {
            if (!(0 != 0)) {
               java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprmeja)(recoveredValue0)).spr_u258A__u232B__uFEFF__u2014_();
               java.lang.String recoveredValue3 = recoveredValue2;
               return (java.lang.String)(recoveredValue2);
            }
            com.spire.presentation.packages.sprmeja recoveredValue4 = (com.spire.presentation.packages.sprmeja)(recoveredValue0);
            recoveredValue0 = recoveredValue4;
            continue looprecoveredValue1;
         }
         }
         case 69: case 72: case 73: case 74: case 75: case 76: case 78: case 80: case 81: case 83: case 86: case 87: case 88: case 90: case 91: case 92: case 93: case 94: case 95: case 96: case 97: case 98: case 99: case 101: case 104: case 105: case 106: case 107: case 108: case 110: case 112: case 113: case 118: case 119: case 120: default: {
         java.lang.Object recoveredValue5 = null;
         return (java.lang.String)(null);
         }
         case 70: {
         java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u2153__u232B__uFEFF__u2014_();
         java.lang.String recoveredValue7 = recoveredValue6;
         return (java.lang.String)(recoveredValue6);
         }
         case 71: {
         java.lang.String[] recoveredValue8 = new java.lang.String[3];
         java.lang.String recoveredValue9 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u203B__u232C__uFEFF__u2014_();
         ((java.lang.Object[])(recoveredValue8))[0] = recoveredValue9;
         java.lang.String recoveredValue10 = " ";
         ((java.lang.Object[])(recoveredValue8))[1] = recoveredValue10;
         java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u3028__u232B__uFEFF__u2014_();
         ((java.lang.Object[])(recoveredValue8))[2] = recoveredValue11;
         java.lang.String recoveredValue12 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue8));
         java.lang.String recoveredValue13 = recoveredValue12;
         return (java.lang.String)(recoveredValue12);
         }
         case 77: case 109: {
         java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u222F__u232C__uFEFF__u2014_();
         java.lang.String recoveredValue15 = recoveredValue14;
         return (java.lang.String)(recoveredValue14);
         }
         case 79: case 111: {
         java.lang.String recoveredValue16 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u2538__u232B__uFEFF__u2014_();
         java.lang.String recoveredValue17 = recoveredValue16;
         arg3[0] = ((1 & 1) != 0);
         return (java.lang.String)(recoveredValue16);
         }
         case 82: case 114: {
         java.lang.String recoveredValue18 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u215C__u232B__uFEFF__u2014_();
         java.lang.String recoveredValue19 = recoveredValue18;
         if ((arg4 ? 1 : 0) == 0) {
            arg3[0] = ((1 & 1) != 0);
            return (java.lang.String)(recoveredValue19);
         } else {
            arg2[0] = ((1 & 1) != 0);
            arg3[0] = ((1 & 1) != 0);
            return (java.lang.String)(recoveredValue19);
         }
         }
         case 84: {
         java.lang.String recoveredValue20 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u3028__u232B__uFEFF__u2014_();
         java.lang.String recoveredValue21 = recoveredValue20;
         return (java.lang.String)(recoveredValue20);
         }
         case 85: {
         if (!((arg4 ? 1 : 0) == 0)) {
            java.lang.Object recoveredValue22 = null;
            return (java.lang.String)(null);
         }
         java.lang.String recoveredValue23 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u2153__u232B__uFEFF__u2014_();
         java.lang.String recoveredValue24 = recoveredValue23;
         arg2[0] = ((1 & 1) != 0);
         return (java.lang.String)(recoveredValue23);
         }
         case 89: case 121: {
         java.lang.String recoveredValue25 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u2541__u232B__uFEFF__u2014_();
         java.lang.String recoveredValue26 = recoveredValue25;
         return (java.lang.String)(recoveredValue25);
         }
         case 100: {
         java.lang.String recoveredValue27 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u203B__u232C__uFEFF__u2014_();
         java.lang.String recoveredValue28 = recoveredValue27;
         return (java.lang.String)(recoveredValue27);
         }
         case 102: {
         java.lang.String[] recoveredValue29 = new java.lang.String[3];
         java.lang.String recoveredValue30 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u258A__u232B__uFEFF__u2014_();
         ((java.lang.Object[])(recoveredValue29))[0] = recoveredValue30;
         java.lang.String recoveredValue31 = " ";
         ((java.lang.Object[])(recoveredValue29))[1] = recoveredValue31;
         java.lang.String recoveredValue32 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u250F__u232C__uFEFF__u2014_();
         ((java.lang.Object[])(recoveredValue29))[2] = recoveredValue32;
         java.lang.String recoveredValue33 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue29));
         java.lang.String recoveredValue34 = recoveredValue33;
         return (java.lang.String)(recoveredValue33);
         }
         case 103: {
         java.lang.String[] recoveredValue35 = new java.lang.String[3];
         java.lang.String recoveredValue36 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u203B__u232C__uFEFF__u2014_();
         ((java.lang.Object[])(recoveredValue35))[0] = recoveredValue36;
         java.lang.String recoveredValue37 = " ";
         ((java.lang.Object[])(recoveredValue35))[1] = recoveredValue37;
         java.lang.String recoveredValue38 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u250F__u232C__uFEFF__u2014_();
         ((java.lang.Object[])(recoveredValue35))[2] = recoveredValue38;
         java.lang.String recoveredValue39 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue35));
         java.lang.String recoveredValue40 = recoveredValue39;
         return (java.lang.String)(recoveredValue39);
         }
         case 115: {
         java.lang.String recoveredValue41 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u2553__u232C__uFEFF__u2014_();
         java.lang.String recoveredValue42 = recoveredValue41;
         arg3[0] = ((1 & 1) != 0);
         return (java.lang.String)(recoveredValue41);
         }
         case 116: {
         java.lang.String recoveredValue43 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u250F__u232C__uFEFF__u2014_();
         java.lang.String recoveredValue44 = recoveredValue43;
         return (java.lang.String)(recoveredValue43);
         }
         case 117: {
         java.lang.String recoveredValue45 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u2524__u232C__uFEFF__u2014_();
         java.lang.String recoveredValue46 = recoveredValue45;
         if ((arg4 ? 1 : 0) == 0) {
            arg3[0] = ((1 & 1) != 0);
            return (java.lang.String)(recoveredValue46);
         } else {
            arg2[0] = ((1 & 1) != 0);
            arg3[0] = ((1 & 1) != 0);
            return (java.lang.String)(recoveredValue46);
         }
         }
      }
   }

   public static java.lang.String spr_u2524__u2440__uFEFF__u2014_(char arg0, com.spire.presentation.packages.sprmeja arg1, boolean[] arg2, boolean[] arg3, boolean arg4) {
      arg2[0] = ((0 & 1) != 0);
      arg3[0] = ((0 & 1) != 0);
      switch (arg0) {
         case 68: {
         com.spire.presentation.packages.sprmeja recoveredValue0 = (com.spire.presentation.packages.sprmeja)(arg1);
         looprecoveredValue1: while (true) {
            if (!(0 != 0)) {
               java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprmeja)(recoveredValue0)).spr_u258A__u232B__uFEFF__u2014_();
               java.lang.String recoveredValue3 = recoveredValue2;
               return (java.lang.String)(recoveredValue2);
            }
            com.spire.presentation.packages.sprmeja recoveredValue4 = (com.spire.presentation.packages.sprmeja)(recoveredValue0);
            recoveredValue0 = recoveredValue4;
            continue looprecoveredValue1;
         }
         }
         case 69: case 72: case 73: case 74: case 75: case 76: case 78: case 80: case 81: case 83: case 86: case 87: case 88: case 90: case 91: case 92: case 93: case 94: case 95: case 96: case 97: case 98: case 99: case 101: case 104: case 105: case 106: case 107: case 108: case 110: case 112: case 113: case 118: case 119: case 120: default: {
         java.lang.Object recoveredValue5 = null;
         return (java.lang.String)(null);
         }
         case 70: {
         java.lang.String[] recoveredValue6 = new java.lang.String[3];
         java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u258A__u232B__uFEFF__u2014_();
         ((java.lang.Object[])(recoveredValue6))[0] = recoveredValue7;
         java.lang.String recoveredValue8 = " ";
         ((java.lang.Object[])(recoveredValue6))[1] = recoveredValue8;
         java.lang.String recoveredValue9 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u3028__u232B__uFEFF__u2014_();
         ((java.lang.Object[])(recoveredValue6))[2] = recoveredValue9;
         java.lang.String recoveredValue10 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue6));
         java.lang.String recoveredValue11 = recoveredValue10;
         return (java.lang.String)(recoveredValue10);
         }
         case 71: {
         java.lang.String[] recoveredValue12 = new java.lang.String[3];
         java.lang.String recoveredValue13 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u203B__u232C__uFEFF__u2014_();
         ((java.lang.Object[])(recoveredValue12))[0] = recoveredValue13;
         java.lang.String recoveredValue14 = " ";
         ((java.lang.Object[])(recoveredValue12))[1] = recoveredValue14;
         java.lang.String recoveredValue15 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u3028__u232B__uFEFF__u2014_();
         ((java.lang.Object[])(recoveredValue12))[2] = recoveredValue15;
         java.lang.String recoveredValue16 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue12));
         java.lang.String recoveredValue17 = recoveredValue16;
         return (java.lang.String)(recoveredValue16);
         }
         case 77: case 109: {
         java.lang.String recoveredValue18 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u222F__u232C__uFEFF__u2014_();
         java.lang.String recoveredValue19 = recoveredValue18;
         return (java.lang.String)(recoveredValue18);
         }
         case 79: case 111: {
         java.lang.String recoveredValue20 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u2538__u232B__uFEFF__u2014_();
         java.lang.String recoveredValue21 = recoveredValue20;
         arg3[0] = ((1 & 1) != 0);
         return (java.lang.String)(recoveredValue20);
         }
         case 82: case 114: {
         java.lang.String recoveredValue22 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u215C__u232B__uFEFF__u2014_();
         java.lang.String recoveredValue23 = recoveredValue22;
         if ((arg4 ? 1 : 0) == 0) {
            arg3[0] = ((1 & 1) != 0);
            return (java.lang.String)(recoveredValue23);
         } else {
            arg2[0] = ((1 & 1) != 0);
            arg3[0] = ((1 & 1) != 0);
            return (java.lang.String)(recoveredValue23);
         }
         }
         case 84: {
         java.lang.String recoveredValue24 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u3028__u232B__uFEFF__u2014_();
         java.lang.String recoveredValue25 = recoveredValue24;
         return (java.lang.String)(recoveredValue24);
         }
         case 85: {
         if (!((arg4 ? 1 : 0) == 0)) {
            java.lang.Object recoveredValue26 = null;
            return (java.lang.String)(null);
         }
         java.lang.String[] recoveredValue27 = new java.lang.String[3];
         java.lang.String recoveredValue28 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u258A__u232B__uFEFF__u2014_();
         ((java.lang.Object[])(recoveredValue27))[0] = recoveredValue28;
         java.lang.String recoveredValue29 = " ";
         ((java.lang.Object[])(recoveredValue27))[1] = recoveredValue29;
         java.lang.String recoveredValue30 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u3028__u232B__uFEFF__u2014_();
         ((java.lang.Object[])(recoveredValue27))[2] = recoveredValue30;
         java.lang.String recoveredValue31 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue27));
         java.lang.String recoveredValue32 = recoveredValue31;
         arg2[0] = ((1 & 1) != 0);
         return (java.lang.String)(recoveredValue31);
         }
         case 89: case 121: {
         java.lang.String recoveredValue33 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u2541__u232B__uFEFF__u2014_();
         java.lang.String recoveredValue34 = recoveredValue33;
         return (java.lang.String)(recoveredValue33);
         }
         case 100: {
         java.lang.String recoveredValue35 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u203B__u232C__uFEFF__u2014_();
         java.lang.String recoveredValue36 = recoveredValue35;
         return (java.lang.String)(recoveredValue35);
         }
         case 102: {
         java.lang.String[] recoveredValue37 = new java.lang.String[3];
         java.lang.String recoveredValue38 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u258A__u232B__uFEFF__u2014_();
         ((java.lang.Object[])(recoveredValue37))[0] = recoveredValue38;
         java.lang.String recoveredValue39 = " ";
         ((java.lang.Object[])(recoveredValue37))[1] = recoveredValue39;
         java.lang.String recoveredValue40 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u250F__u232C__uFEFF__u2014_();
         ((java.lang.Object[])(recoveredValue37))[2] = recoveredValue40;
         java.lang.String recoveredValue41 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue37));
         java.lang.String recoveredValue42 = recoveredValue41;
         return (java.lang.String)(recoveredValue41);
         }
         case 103: {
         java.lang.String[] recoveredValue43 = new java.lang.String[3];
         java.lang.String recoveredValue44 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u203B__u232C__uFEFF__u2014_();
         ((java.lang.Object[])(recoveredValue43))[0] = recoveredValue44;
         java.lang.String recoveredValue45 = " ";
         ((java.lang.Object[])(recoveredValue43))[1] = recoveredValue45;
         java.lang.String recoveredValue46 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u250F__u232C__uFEFF__u2014_();
         ((java.lang.Object[])(recoveredValue43))[2] = recoveredValue46;
         java.lang.String recoveredValue47 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue43));
         java.lang.String recoveredValue48 = recoveredValue47;
         return (java.lang.String)(recoveredValue47);
         }
         case 115: {
         java.lang.String recoveredValue49 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u2553__u232C__uFEFF__u2014_();
         java.lang.String recoveredValue50 = recoveredValue49;
         arg3[0] = ((1 & 1) != 0);
         return (java.lang.String)(recoveredValue49);
         }
         case 116: {
         java.lang.String recoveredValue51 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u250F__u232C__uFEFF__u2014_();
         java.lang.String recoveredValue52 = recoveredValue51;
         return (java.lang.String)(recoveredValue51);
         }
         case 117: {
         java.lang.String recoveredValue53 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u2524__u232C__uFEFF__u2014_();
         java.lang.String recoveredValue54 = recoveredValue53;
         if ((arg4 ? 1 : 0) == 0) {
            arg3[0] = ((1 & 1) != 0);
            return (java.lang.String)(recoveredValue54);
         } else {
            arg2[0] = ((1 & 1) != 0);
            arg3[0] = ((1 & 1) != 0);
            return (java.lang.String)(recoveredValue54);
         }
         }
      }
   }

   public static String spr_u322C__u20DD__u233E__uFEFF__u2014_/* $VF was: spr㈬⃝⌾﻿— */(char i, sprmeja sprmeja, boolean[] aboolean, boolean[] aboolean1) {
      return spr_u2590__u233E__uFEFF__u2014_/* $VF was: spr▐⌾﻿— */((char)i, sprmeja, aboolean, aboolean1, false);
   }

   public static void spr_u3180__u2440__uFEFF__u2014_/* $VF was: sprㆀ⑀﻿— */(StringBuilder stringbuilder, int i, int j) {
      char[] achar1 = new char[16];
      boolean flag = true;
      char[] achar = achar1;
      int k = 16;

      do {
         achar[--k] = (char)(48 + i % 10);
         j--;
         i /= 10;
      } while (i > 0);

      int l = j;

      while (true) {
         j--;
         if (l <= 0) {
            stringbuilder.append(new String(achar, k, 16 - k));
            return;
         }

         achar[--k] = '0';
         l = j;
      }
   }

   public static int spr_u203B__u2444__uFEFF__u2014_/* $VF was: spr※⑄﻿— */(String s, int i, StringBuilder stringbuilder) {
      int j = s.length();
      int k = i;
      char c0 = s.charAt(i);
      i++;

      while (i < j) {
         char c1;
         char c2 = c1 = s.charAt(i);
         i++;
         if (c2 == c0) {
            return i - k;
         }

         if (c1 == '\\') {
            if (i >= j) {
               throw new sprrpha(sprhig.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0005\u001f\u000e\\\u000fW\u000f\u0012\u001aG\u0004F\u000e"));
            }

            stringbuilder.append(s.charAt(i));
            i++;
         } else {
            stringbuilder.append(c1);
         }
      }

      throw new sprrpha(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000ewv|5}>}{h.v/|"));
   }

   private static boolean spr_u224B__u2440__uFEFF__u2014_(java.lang.String arg0) {
      int recoveredValue0 = 0;
      char[] recoveredValue1 = com.spire.presentation.packages.sprraia.spr_u2553__u21C6__uFEFF__u2014_((java.lang.String)(arg0));
      char[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = recoveredValue1.length;
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue0);
      int recoveredValue7 = (int)(recoveredValue5);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         if (recoveredValue8 >= recoveredValue4) {
            return ((0 & 1) != 0);
         } else {
            char recoveredValue10 = recoveredValue2[recoveredValue7];
            char recoveredValue11 = recoveredValue10;
            if (recoveredValue10 != 39) {
               if (recoveredValue11 != 100) {
                  int recoveredValue12 = recoveredValue7 + (1);
                  int recoveredValue13 = (int)(recoveredValue6);
                  int recoveredValue14 = (int)(recoveredValue12);
                  int recoveredValue15 = (int)(recoveredValue12);
                  recoveredValue6 = recoveredValue13;
                  recoveredValue7 = recoveredValue14;
                  recoveredValue8 = recoveredValue15;
                  continue looprecoveredValue9;
               } else {
                  if (recoveredValue6 != 0) {
                     int recoveredValue16 = recoveredValue7 + (1);
                     int recoveredValue17 = (int)(recoveredValue6);
                     int recoveredValue18 = (int)(recoveredValue16);
                     int recoveredValue19 = (int)(recoveredValue16);
                     recoveredValue6 = recoveredValue17;
                     recoveredValue7 = recoveredValue18;
                     recoveredValue8 = recoveredValue19;
                     continue looprecoveredValue9;
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            } else {
               if (recoveredValue6 != 0) {
                  int recoveredValue20 = 0;
                  if (recoveredValue11 != 100) {
                     int recoveredValue21 = recoveredValue7 + (1);
                     int recoveredValue22 = (int)(recoveredValue20);
                     int recoveredValue23 = (int)(recoveredValue21);
                     int recoveredValue24 = (int)(recoveredValue21);
                     recoveredValue6 = recoveredValue22;
                     recoveredValue7 = recoveredValue23;
                     recoveredValue8 = recoveredValue24;
                     continue looprecoveredValue9;
                  } else {
                     if (recoveredValue20 != 0) {
                        int recoveredValue25 = recoveredValue7 + (1);
                        int recoveredValue26 = (int)(recoveredValue20);
                        int recoveredValue27 = (int)(recoveredValue25);
                        int recoveredValue28 = (int)(recoveredValue25);
                        recoveredValue6 = recoveredValue26;
                        recoveredValue7 = recoveredValue27;
                        recoveredValue8 = recoveredValue28;
                        continue looprecoveredValue9;
                     } else {
                        return ((1 & 1) != 0);
                     }
                  }
               } else {
                  int recoveredValue29 = 1;
                  if (recoveredValue11 != 100) {
                     int recoveredValue30 = recoveredValue7 + (1);
                     int recoveredValue31 = (int)(recoveredValue29);
                     int recoveredValue32 = (int)(recoveredValue30);
                     int recoveredValue33 = (int)(recoveredValue30);
                     recoveredValue6 = recoveredValue31;
                     recoveredValue7 = recoveredValue32;
                     recoveredValue8 = recoveredValue33;
                     continue looprecoveredValue9;
                  } else {
                     if (recoveredValue29 != 0) {
                        int recoveredValue34 = recoveredValue7 + (1);
                        int recoveredValue35 = (int)(recoveredValue29);
                        int recoveredValue36 = (int)(recoveredValue34);
                        int recoveredValue37 = (int)(recoveredValue34);
                        recoveredValue6 = recoveredValue35;
                        recoveredValue7 = recoveredValue36;
                        recoveredValue8 = recoveredValue37;
                        continue looprecoveredValue9;
                     } else {
                        return ((1 & 1) != 0);
                     }
                  }
               }
            }
         }
      }
   }
}
