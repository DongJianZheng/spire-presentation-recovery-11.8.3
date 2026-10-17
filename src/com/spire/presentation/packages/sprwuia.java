package com.spire.presentation.packages;

public class sprwuia {
   public static final char[] spr_u203C_;
   public static final char[] spr_u201D_;
   public static final Long[] spr_u2031_;

   public static boolean spr_u253D__u2327__uFEFF__u2014_(java.lang.String arg0, char[] arg1) {
      long recoveredValue0 = com.spire.presentation.packages.sprwuia.spr_u250F__u2327__uFEFF__u2014_((java.lang.String)(arg0));
      long recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (recoveredValue0 > 0L ? 1 : recoveredValue0 == 0L ? 0 : -1);
      if (recoveredValue2 != 0) {
         java.lang.Long[] recoveredValue3 = com.spire.presentation.packages.sprwuia.spr_u2031_;
         java.lang.Long recoveredValue4 = java.lang.Long.valueOf((long)(recoveredValue1));
         int recoveredValue5 = com.spire.presentation.packages.sprvvja.spr_u2550__u2042__uFEFF__u2014_((java.lang.Object[])(recoveredValue3), (java.lang.Object)(recoveredValue4));
         int recoveredValue6 = recoveredValue5;
         if (recoveredValue5 >= 0) {
            char[] recoveredValue7 = com.spire.presentation.packages.sprwuia.spr_u201D_;
            char recoveredValue8 = recoveredValue7[recoveredValue6];
            arg1[0] = recoveredValue8;
            return ((1 & 1) != 0);
         } else {
            arg1[0] = (char)(0);
            return ((0 & 1) != 0);
         }
      } else {
         arg1[0] = (char)(0);
         return ((0 & 1) != 0);
      }
   }

   public static String spr_u2242__u2327__uFEFF__u2014_/* $VF was: spr≂⌧﻿— */(String s) {
      return s == null ? null : sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(spr_u233B__u2327__uFEFF__u2014_/* $VF was: spr⌻⌧﻿— */(s));
   }

   public static boolean spr_u2587__u2327__uFEFF__u2014_/* $VF was: spr▇⌧﻿— */(char i) {
      return i == 33 || i == 40 || i == 41 || i == 42 || i == 45 || i == 46 || i == 95;
   }

   public static String spr_u2589__u2328__uFEFF__u2014_/* $VF was: spr▉⌨﻿— */(String s) {
      if (s == null) {
         throw new sprkyja("s");
      }

      if (sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s, '&') == -1) {
         return s;
      }

      sprghha sprghhaxxx = new sprghha();
      sprghha sprghhax = new sprghha();
      int i = s.length();
      byte b0 = 0;
      int j = 0;
      int k = 0;
      boolean flag = false;

      int l;
      for (int i1 = l = 0; i1 < i; i1 = ++l) {
         char c0 = s.charAt(l);
         if (b0 == 0) {
            if (c0 == '&') {
               sprghhaxxx.spr_u257D__u2523_/* $VF was: spr╽┣ */(c0);
               b0 = 1;
            } else {
               sprghhax.spr_u257D__u2523_/* $VF was: spr╽┣ */(c0);
            }
         } else if (c0 == '&') {
            b0 = 1;
            if (k > 0) {
               sprghhaxxx.spr_u00AC__u21C7__uFEFF__u2014_/* $VF was: spr¬⇇﻿— */(s, k, l - k);
               k = 0;
            }

            sprghhax.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprghhaxxx.toString());
            sprghhaxxx.spr_u215B__u2505_/* $VF was: spr⅛┅ */(0);
            sprghhaxxx.spr_u257D__u2523_/* $VF was: spr╽┣ */('&');
         } else {
            switch (b0) {
               case 1:

                  if (c0 == ';') {
                     b0 = 0;
                     sprghhax.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprghhaxxx.toString());
                     sprghhax.spr_u257D__u2523_/* $VF was: spr╽┣ */(c0);
                     sprghhaxxx.spr_u215B__u2505_/* $VF was: spr⅛┅ */(0);
                  } else {
                     j = 0;
                     flag = false;
                     sprghha sprghhaxx;
                     if (c0 != '#') {
                        b0 = 2;
                        sprghhaxx = sprghhaxxx;
                     } else {
                        b0 = 3;
                        sprghhaxx = sprghhaxxx;
                     }

                     sprghhaxx.spr_u257D__u2523_/* $VF was: spr╽┣ */(c0);
                  }
                  break;
               case 2:
                  sprghhaxxx.spr_u257D__u2523_/* $VF was: spr╽┣ */(c0);
                  if (c0 != ';') {
                     break;
                  }

                  String s1 = sprghhaxxx.toString();
                  b0 = 0;
                  sprghhaxxx.spr_u215B__u2505_/* $VF was: spr⅛┅ */(0);
                  if (s1.length() > 1) {
                     String s2 = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s1, 1, s1.length() - 2);
                     char[] achar1 = new char[1];
                     boolean flag2 = true;
                     achar1[0] = c0;
                     char[] achar = achar1;
                     boolean flag1 = spr_u253D__u2327__uFEFF__u2014_/* $VF was: spr┽⌧﻿— */(s2, achar);
                     c0 = achar[0];
                     if (flag1) {
                        sprghhax.spr_u257D__u2523_/* $VF was: spr╽┣ */(c0);
                        break;
                     }
                  }

                  sprghhax.spr_u253F__u2523_/* $VF was: spr┿┣ */(s1);
                  break;
               case 3:
                  if (c0 == ';') {
                     if (j < 65536) {
                        sprghhax.spr_u257D__u2523_/* $VF was: spr╽┣ */(spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(j, 9));
                     } else {
                        sprghhax.spr_u257D__u2523_/* $VF was: spr╽┣ */(spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(55296 + (j - 65536 >> 10), 9));
                        sprghhax.spr_u257D__u2523_/* $VF was: spr╽┣ */(spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(56320 + (j - 65536 & 1023), 9));
                     }

                     b0 = 0;
                     sprghhaxxx.spr_u215B__u2505_/* $VF was: spr⅛┅ */(0);
                     k = 0;
                  } else if (c0 != 'x' && (c0 != 'X' || flag)) {
                     if (sprmbka.spr_u222E__u25A1_/* $VF was: spr∮□ */(c0)) {
                        if (k == 0) {
                           k = l;
                        }

                        j = j * (flag ? 16 : 10) + (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(c0, 4) - 48);
                     } else {
                        if (flag) {
                           if (c0 >= 'a' && c0 <= 'f') {
                              j = j * 16 + 10 + (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(c0, 4) - 97);
                              continue;
                           }

                           if (c0 >= 'A' && c0 <= 'F') {
                              j = j * 16 + 10 + (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(c0, 4) - 65);
                              continue;
                           }
                        }

                        b0 = 2;
                        if (k > 0) {
                           sprghhaxxx.spr_u00AC__u21C7__uFEFF__u2014_/* $VF was: spr¬⇇﻿— */(s, k, l - k);
                           k = 0;
                        }

                        sprghhaxxx.spr_u257D__u2523_/* $VF was: spr╽┣ */(c0);
                     }
                  } else {
                     k = l;
                     flag = true;
                  }
            }
         }
      }

      sprghha sprghhaxx;
      if (sprghhaxxx.spr_u2031__u2013_/* $VF was: spr‱– */() > 0) {
         sprghhaxx = sprghhax;
         sprghhax.spr_u2526__u21C7__uFEFF__u2014_/* $VF was: spr┦⇇﻿— */(sprghhaxxx);
      } else {
         if (k > 0) {
            sprghhax.spr_u00AC__u21C7__uFEFF__u2014_/* $VF was: spr¬⇇﻿— */(s, k, s.length() - k);
         }

         sprghhaxx = sprghhax;
      }

      return sprghhaxx.toString();
   }

   public static String spr_u2102__u2327__uFEFF__u2014_/* $VF was: sprℂ⌧﻿— */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         return null;
      } else {
         return abyte.length == 0 ? "" : sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(spr_u322C__u20DD__u2327__uFEFF__u2014_/* $VF was: spr㈬⃝⌧﻿— */(abyte, i, j));
      }
   }

   public static String spr_u2555__u2328__uFEFF__u2014_/* $VF was: spr╕⌨﻿— */(byte[] abyte, int i, int j, sprszca sprszca) {
      if (abyte == null) {
         return null;
      }

      if (j == 0) {
         return sprraia.spr_u201D_;
      }

      if (abyte == null) {
         throw new sprkyja(sprhxr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\b\u0014\u0014\u0013"));
      }

      if (i >= 0 && i <= abyte.length) {
         if (j >= 0 && i + j <= abyte.length) {
            sprghha sprghha = new sprghha();
            sprpdja sprpdja = new sprpdja();
            int k = j + i;

            int i1;
            for (int k1 = i1 = i; k1 < k; k1 = ++i1) {
               if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i1], 6) == 37 && i1 + 2 < j && spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i1 + 1], 6) != 37) {
                  if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i1 + 1], 6) == spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('u', 4), 6)
                     && i1 + 5 < k) {
                     if (sprpdja.spr_u2031__u2013_/* $VF was: spr‱– */() > 0L) {
                        sprghha.spr_u2328__u21C7__uFEFF__u2014_/* $VF was: spr⌨⇇﻿— */(spr_u222D__uFE3B__uFEFF__u2014_/* $VF was: spr∭︻﻿— */(sprpdja, sprszca));
                        sprpdja.spr_u215C__u2501_/* $VF was: spr⅜━ */(0L);
                     }

                     int j1;
                     if ((j1 = spr_u2020__u2327__uFEFF__u2014_/* $VF was: spr†⌧﻿— */(abyte, i1 + 2, 4)) != -1) {
                        Integer integer = j1;
                        i1 += 5;
                        sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(integer, 9));
                        continue;
                     }
                  } else {
                     int l;
                     if ((l = spr_u2020__u2327__uFEFF__u2014_/* $VF was: spr†⌧﻿— */(abyte, i1 + 1, 2)) != -1) {
                        Integer integer1 = l;
                        i1 += 2;
                        sprpdja.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(integer1, 9));
                        continue;
                     }
                  }
               }

               if (sprpdja.spr_u2031__u2013_/* $VF was: spr‱– */() > 0L) {
                  sprghha.spr_u2328__u21C7__uFEFF__u2014_/* $VF was: spr⌨⇇﻿— */(spr_u222D__uFE3B__uFEFF__u2014_/* $VF was: spr∭︻﻿— */(sprpdja, sprszca));
                  sprpdja.spr_u215C__u2501_/* $VF was: spr⅜━ */(0L);
               }

               if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i1], 6) == 43) {
                  sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(' ');
               } else {
                  sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(abyte[i1], 6));
               }
            }

            if (sprpdja.spr_u2031__u2013_/* $VF was: spr‱– */() > 0L) {
               sprghha.spr_u2328__u21C7__uFEFF__u2014_/* $VF was: spr⌨⇇﻿— */(spr_u222D__uFE3B__uFEFF__u2014_/* $VF was: spr∭︻﻿— */(sprpdja, sprszca));
            }

            Object object = null;
            return sprghha.toString();
         } else {
            throw new sprawja("count");
         }
      } else {
         throw new sprawja("offset");
      }
   }

   public static char[] spr_u222D__uFE3B__uFEFF__u2014_/* $VF was: spr∭︻﻿— */(sprpdja sprpdja, sprszca sprszca) {
      return sprszca.spr_u25A5__u215B_/* $VF was: spr▥⅛ */(
         sprpdja.spr_u2157__uFE3B_/* $VF was: spr⅗︻ */(), 0, spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprpdja.spr_u2031__u2013_/* $VF was: spr‱– */(), 11)
      );
   }

   public static String spr_u25D0__u2327__uFEFF__u2014_/* $VF was: spr◐⌧﻿— */(String s, sprszca sprszca) {
      if (null == s) {
         return null;
      }

      if (sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s, '%') == -1 && sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s, '+') == -1) {
         return s;
      }

      if (sprszca == null) {
         sprszca = sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */();
      }

      long i = s.length();
      sprvrx sprvrx = new sprvrx();

      int k;
      for (int l1 = k = 0; l1 < i; l1 = ++k) {
         char c0;
         if ((c0 = s.charAt(k)) == '%' && k + 2 < i && s.charAt(k + 1) != '%') {
            if (s.charAt(k + 1) == 'u' && k + 5 < i) {
               int i1;
               if ((i1 = spr_u322B__u20E1__u2327__uFEFF__u2014_/* $VF was: spr㈫⃡⌧﻿— */(s, k + 2, 4)) != -1) {
                  Integer integer = i1;
                  k += 5;
                  spr_u2021__u2327__uFEFF__u2014_/* $VF was: spr‡⌧﻿— */(sprvrx, spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(integer, 9), sprszca);
               } else {
                  spr_u2021__u2327__uFEFF__u2014_/* $VF was: spr‡⌧﻿— */(sprvrx, '%', sprszca);
               }
            } else {
               int j;
               if ((j = spr_u322B__u20E1__u2327__uFEFF__u2014_/* $VF was: spr㈫⃡⌧﻿— */(s, k + 1, 2)) != -1) {
                  Integer integer1 = j;
                  k += 2;
                  spr_u2021__u2327__uFEFF__u2014_/* $VF was: spr‡⌧﻿— */(sprvrx, spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(integer1, 9), sprszca);
               } else {
                  spr_u2021__u2327__uFEFF__u2014_/* $VF was: spr‡⌧﻿— */(sprvrx, '%', sprszca);
               }
            }
         } else if (c0 == '+') {
            spr_u2021__u2327__uFEFF__u2014_/* $VF was: spr‡⌧﻿— */(sprvrx, ' ', sprszca);
         } else {
            spr_u2021__u2327__uFEFF__u2014_/* $VF was: spr‡⌧﻿— */(sprvrx, c0, sprszca);
         }
      }

      byte[] abyte1 = new byte[k = sprvrx.size()];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int l;
      for (int j1 = l = 0; j1 < k; j1 = l) {
         int k1 = l;
         b0 = (Byte)sprvrx.get(l);
         l++;
         abyte[k1] = b0;
      }

      Object object = null;
      return sprszca.spr_u2532__u2518_/* $VF was: spr┲┘ */(abyte);
   }

   public static byte[] spr_u253E__u2328__uFEFF__u2014_/* $VF was: spr┾⌨﻿— */(String s) {
      return spr_u257C__u2328__uFEFF__u2014_/* $VF was: spr╼⌨﻿— */(s, sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */());
   }

   public static String spr_u3020__u2328__uFEFF__u2014_/* $VF was: spr〠⌨﻿— */(String s, sprszca sprszca) {
      if (sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s)) {
         return s;
      }

      boolean flag = false;
      int i = s.length();
      int j;
      int l = j = 0;

      while (true) {
         if (l >= i) {
            /* same verifier local as flag */
            break;
         }

         char c0;
         if (((c0 = s.charAt(j)) < '0' || c0 < 'A' && c0 > '9' || c0 > 'Z' && c0 < 'a' || c0 > 'z') && !spr_u2587__u2327__uFEFF__u2014_/* $VF was: spr▇⌧﻿— */(c0)) {
            flag = true;
            break;
         }

         l = ++j;
      }

      if (!flag) {
         return s;
      }

      byte[] abyte1 = new byte[sprszca.spr_u21A1__u215B_/* $VF was: spr↡⅛ */(s.length())];
      boolean flag2 = true;
      byte[] abyte = abyte1;
      int k = sprszca.spr_u322B__u20E1__u215B_/* $VF was: spr㈫⃡⅛ */(s, 0, s.length(), abyte, 0);
      return sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(spr_u322C__u20DD__u2327__uFEFF__u2014_/* $VF was: spr㈬⃝⌧﻿— */(abyte, 0, k));
   }

   public static void spr_u201C__u2327__uFEFF__u2014_/* $VF was: spr“⌧﻿— */(String s, sprtbja sprtbja) {
      sprtbja.spr_u251D__u250B_/* $VF was: spr┝┋ */(spr_u25A9__u2328__uFEFF__u2014_/* $VF was: spr▩⌨﻿— */(s));
   }

   public static void spr_u246B__u2327__uFEFF__u2014_/* $VF was: spr⑫⌧﻿— */(String s, sprtbja sprtbja) {
      if (s != null) {
         sprtbja.spr_u251D__u250B_/* $VF was: spr┝┋ */(spr_u2589__u2328__uFEFF__u2014_/* $VF was: spr▉⌨﻿— */(s));
      }
   }

   public static void spr_u2103__u2327__uFEFF__u2014_/* $VF was: spr℃⌧﻿— */(char i, spreen spreen) {
      if (i >= 33 && i <= 126) {
         if (i == 32) {
            spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('%', 4));
            spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('2', 4));
            spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('0', 4));
            return;
         }

         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(Character.valueOf((char)i), 4));
      } else {
         byte[] abyte = sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(sprmbka.spr_u00A9__u2447__uFEFF__u2014_/* $VF was: spr©⑇﻿— */((char)i));

         int j;
         for (int l = j = 0; l < abyte.length; l = j) {
            spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('%', 4));
            int k = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[j], 6) >> 4;
            spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spr_u203C_[k], 4));
            k = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[j], 6) & 15;
            Character character = spr_u203C_[k];
            j++;
            spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(character, 4));
         }
      }
   }

   public static byte[] spr_u322C__u20DD__u2327__uFEFF__u2014_/* $VF was: spr㈬⃝⌧﻿— */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         return null;
      }

      int k;
      if ((k = abyte.length) == 0) {
         byte[] abyte1 = new byte[0];
         boolean flag = true;
         return abyte1;
      }

      if (i < 0 || i >= k) {
         throw new sprawja("offset");
      }

      if (j >= 0 && j <= k - i) {
         sprpdja sprpdja = new sprpdja(j);
         int l = i + j;

         int i1;
         for (int j1 = i1 = i; j1 < l; j1 = i1) {
            char c0 = spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(abyte[i1], 6);
            i1++;
            spr_u2540__u2328__uFEFF__u2014_/* $VF was: spr╀⌨﻿— */(c0, sprpdja, false);
         }

         return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      } else {
         throw new sprawja("count");
      }
   }

   public static byte[] spr_u2547__u2328__uFEFF__u2014_/* $VF was: spr╇⌨﻿— */(String s, sprszca sprszca) {
      if (s == null) {
         return null;
      } else if (sprszca == null) {
         throw new sprkyja("e");
      } else {
         return spr_u2514__u2327__uFEFF__u2014_/* $VF was: spr└⌧﻿— */(sprszca.spr_u2557__u2513_/* $VF was: spr╗┓ */(s));
      }
   }

   public static int spr_u322B__u20E1__u2327__uFEFF__u2014_/* $VF was: spr㈫⃡⌧﻿— */(String s, int i, int j) {
      int k = 0;
      int l = j + i;

      int i1;
      for (int k1 = i1 = i; k1 < l; k1 = i1) {
         char c0;
         if ((c0 = s.charAt(i1)) > 127) {
            return -1;
         }

         int j1;
         if ((j1 = spr_u203C__u2023__uFEFF__u2014_/* $VF was: spr‼‣﻿— */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(c0, 4))) == -1) {
            return -1;
         }

         k1 = k << 4;
         i1++;
         k = k1 + j1;
      }

      return k;
   }

   public static spryiia spr_u25A5__u2328__uFEFF__u2014_/* $VF was: spr▥⌨﻿— */(String s, sprszca sprszca) {
      if (s == null) {
         throw new sprkyja("query");
      }

      if (sprszca == null) {
         throw new sprkyja("encoding");
      }

      if (s.length() != 0 && (s.length() != 1 || s.charAt(0) != '?')) {
         if (s.charAt(0) == '?') {
            s = sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s, 1);
         }

         sprmqia sprmqia = new sprmqia();
         spr_u2542__u2328__uFEFF__u2014_/* $VF was: spr╂⌨﻿— */(s, sprszca, sprmqia);
         return sprmqia;
      } else {
         return new spryiia();
      }
   }

   public static byte[] spr_u2586__u2328__uFEFF__u2014_/* $VF was: spr▆⌨﻿— */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         return null;
      }

      if (j == 0) {
         byte[] abyte1 = new byte[0];
         boolean flag = true;
         return abyte1;
      }

      int k = abyte.length;
      if (i >= 0 && i < k) {
         if (j >= 0 && i <= k - j) {
            sprpdja sprpdjax = new sprpdja();
            int l = i + j;

            int i1;
            for (int k1 = i1 = i; k1 < l; k1 = i1) {
               char c0;
               sprpdja sprpdjax__local514_24 = sprpdjax;
               if ((c0 = spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(abyte[i1], 6)) == '+') {
                  c0 = ' ';
               } else {
                  int j1;
                  if (c0 == '%' && i1 < l - 2 && (j1 = spr_u2020__u2327__uFEFF__u2014_/* $VF was: spr†⌧﻿— */(abyte, i1 + 1, 2)) != -1) {
                     Integer integer = j1;
                     i1 += 2;
                     c0 = spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(integer, 9);
                  }

               }

               Character character = c0;
               i1++;
               sprpdjax__local514_24.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(character, 4));
            }

            return sprpdjax.spr_u2584__u222B_/* $VF was: spr▄∫ */();
         } else {
            throw new sprawja("count");
         }
      } else {
         throw new sprawja("offset");
      }
   }

   public static String spr_u2519__u2327__uFEFF__u2014_/* $VF was: spr┙⌧﻿— */(byte[] abyte) {
      if (abyte == null) {
         return null;
      } else {
         return abyte.length == 0 ? "" : sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(spr_u322C__u20DD__u2327__uFEFF__u2014_/* $VF was: spr㈬⃝⌧﻿— */(abyte, 0, abyte.length));
      }
   }

   public static int spr_u2020__u2327__uFEFF__u2014_/* $VF was: spr†⌧﻿— */(byte[] abyte, int i, int j) {
      int k = 0;
      int l = j + i;

      int i1;
      for (int k1 = i1 = i; k1 < l; k1 = i1) {
         int j1;
         if ((j1 = spr_u203C__u2023__uFEFF__u2014_/* $VF was: spr‼‣﻿— */(abyte[i1])) == -1) {
            return -1;
         }

         k1 = k << 4;
         i1++;
         k = k1 + j1;
      }

      return k;
   }

   public static byte[] spr_u2153__u2327__uFEFF__u2014_/* $VF was: spr⅓⌧﻿— */(String s) {
      return spr_u2547__u2328__uFEFF__u2014_/* $VF was: spr╇⌨﻿— */(s, sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */());
   }

   public static byte[] spr_u25CD__u2328__uFEFF__u2014_/* $VF was: spr◍⌨﻿— */(byte[] abyte) {
      if (abyte == null) {
         return null;
      } else if (abyte.length == 0) {
         byte[] abyte1 = new byte[0];
         boolean flag = true;
         return abyte1;
      } else {
         return spr_u322C__u20DD__u2327__uFEFF__u2014_/* $VF was: spr㈬⃝⌧﻿— */(abyte, 0, abyte.length);
      }
   }

   public static void spr_u2540__u2328__uFEFF__u2014_/* $VF was: spr╀⌨﻿— */(char i, spreen spreen, boolean j) {
      if (i > 255) {
         int l = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(Character.valueOf((char)i), 4);
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('%', 4));
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('u', 4));
         int i1 = l >> 12;
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spr_u203C_[i1], 4));
         i1 = l >> 8 & 15;
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spr_u203C_[i1], 4));
         i1 = l >> 4 & 15;
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spr_u203C_[i1], 4));
         i1 = l & 15;
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spr_u203C_[i1], 4));
      } else if (i > 32 && spr_u2587__u2327__uFEFF__u2014_/* $VF was: spr▇⌧﻿— */((char)i)) {
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(Character.valueOf((char)i), 4));
      } else if (i == 32) {
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('+', 4));
      } else if (i >= 48 && (i >= 65 || i <= 57) && (i <= 90 || i >= 97) && i <= 122) {
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(Character.valueOf((char)i), 4));
      } else {
         char c0;
         if (j && i > 127) {
            c0 = (char)i;
            spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('%', 4));
            spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('u', 4));
            spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('0', 4));
            spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('0', 4));
         } else {
            spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('%', 4));
            c0 = (char)i;
         }

         int k = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(c0, 4) >> 4;
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spr_u203C_[k], 4));
         k = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(Character.valueOf((char)i), 4) & 15;
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spr_u203C_[k], 4));
      }
   }

   public static byte[] spr_u2514__u2327__uFEFF__u2014_/* $VF was: spr└⌧﻿— */(byte[] abyte) {
      return abyte == null ? null : spr_u2586__u2328__uFEFF__u2014_/* $VF was: spr▆⌨﻿— */(abyte, 0, abyte.length);
   }

   public static String spr_u250B__u2327__uFEFF__u2014_/* $VF was: spr┋⌧﻿— */(String s) {
      return spr_u25D0__u2327__uFEFF__u2014_/* $VF was: spr◐⌧﻿— */(s, sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */());
   }

   public static void spr_u2021__u2327__uFEFF__u2014_/* $VF was: spr‡⌧﻿— */(sprdz<Byte> sprdz, char i, sprszca sprszca) {
      if (i > 255) {
         char[] achar = new char[1];
         boolean flag = true;
         achar[0] = (char)i;
         byte[] abyte;
         int j = (abyte = sprszca.spr_u2544__u215C_/* $VF was: spr╄⅜ */(achar)).length;

         int k;
         for (int l = k = 0; l < j; l = k) {
            sprdz.spr_u3028__u00AC_/* $VF was: spr〨¬ */(abyte[k++]);
         }
      } else {
         sprdz.spr_u3028__u00AC_/* $VF was: spr〨¬ */((byte)i);
      }
   }

   public static long spr_u250F__u2327__uFEFF__u2014_/* $VF was: spr┏⌧﻿— */(String s) {
      if (s.length() > 8) {
         return 0L;
      }

      long i = 0L;

      int j;
      for (int l = j = 0; l < s.length(); l = j) {
         long k;
         if ((k = s.charAt(j)) > 122L || k < 48L) {
            return 0L;
         }

         int i1 = (7 - j) * 8;
         j++;
         i |= k << i1;
      }

      return i;
   }

   public static byte[] spr_u233B__u2327__uFEFF__u2014_/* $VF was: spr⌻⌧﻿— */(String s) {
      if (s == null) {
         return null;
      }

      if ("".equals(s)) {
         byte[] abyte = new byte[0];
         boolean flag = true;
         return abyte;
      }

      sprpdja sprpdja = new sprpdja(s.length());

      int i;
      for (int j = i = 0; j < s.length(); j = i) {
         char c0 = s.charAt(i);
         i++;
         spr_u2540__u2328__uFEFF__u2014_/* $VF was: spr╀⌨﻿— */(c0, sprpdja, true);
      }

      return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
   }

   public static int spr_u203C__u2023__uFEFF__u2014_/* $VF was: spr‼‣﻿— */(byte i) {
      char c0;
      if ((c0 = spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(Byte.valueOf((byte)i), 6)) >= '0' && c0 <= '9') {
         return c0 - 48;
      } else if (c0 >= 'a' && c0 <= 'f') {
         return c0 - 97 + 10;
      } else {
         return c0 >= 65 && c0 <= 70 ? c0 - 65 + 10 : -1;
      }
   }

   public static String spr_u2013__u2327__uFEFF__u2014_/* $VF was: spr–⌧﻿— */(String s) {
      if (s != null && s.length() != 0) {
         sprpdja sprpdja = new sprpdja();
         int i = s.length();

         int j;
         for (int k = j = 0; k < i; k = j) {
            spr_u2103__u2327__uFEFF__u2014_/* $VF was: spr℃⌧﻿— */(s.charAt(j++), sprpdja);
         }

         return sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */());
      } else {
         return s;
      }
   }

   public static java.lang.String spr_u2545__u25A1_(java.lang.String arg0) {
      if (!(arg0 != null)) {
         return (java.lang.String)(null);
      }
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = ((java.lang.String)(arg0)).length();
         if (recoveredValue4 >= recoveredValue6) {
            if (!(recoveredValue2 != 0)) {
               return (java.lang.String)(arg0);
            }
            com.spire.presentation.packages.sprghha recoveredValue10 = new com.spire.presentation.packages.sprghha((java.lang.String)(arg0), (int)(0), (int)(recoveredValue3), (int)((((((java.lang.String)(arg0)).length()) * 2))));
            com.spire.presentation.packages.sprghha recoveredValue11 = recoveredValue10;
            int recoveredValue12 = (int)(recoveredValue3);
            int recoveredValue13 = (int)(recoveredValue3);
            looprecoveredValue14: while (true) {
               int recoveredValue15 = ((java.lang.String)(arg0)).length();
               if (recoveredValue13 >= recoveredValue15) {
                  java.lang.String recoveredValue16 = ((com.spire.presentation.packages.sprghha)(recoveredValue11)).toString();
                  return (java.lang.String)(recoveredValue16);
               } else {
                  char recoveredValue17 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue12));
                  char recoveredValue18 = recoveredValue17;
                  switch (recoveredValue17) {
                     case 34: {
                     if (0 != 0) {
                        com.spire.presentation.packages.sprghha recoveredValue19 = (com.spire.presentation.packages.sprghha)(recoveredValue11);
                        looprecoveredValue20: while (true) {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprghha recoveredValue21 = (com.spire.presentation.packages.sprghha)(recoveredValue19);
                              recoveredValue19 = recoveredValue21;
                              continue looprecoveredValue20;
                           } else {
                              java.lang.String recoveredValue22 = "W\u0011\u0004\u000f\u0005[";
                              java.lang.String recoveredValue23 = com.spire.presentation.packages.sprhxr.spr_u2156__u201C_((java.lang.String)(recoveredValue22));
                              com.spire.presentation.packages.sprghha recoveredValue24 = ((com.spire.presentation.packages.sprghha)(recoveredValue19)).spr_u253F__u2523_((java.lang.String)(recoveredValue23));
                              int recoveredValue25 = recoveredValue12 + (1);
                              int recoveredValue26 = (int)(recoveredValue25);
                              int recoveredValue27 = (int)(recoveredValue25);
                              recoveredValue12 = recoveredValue26;
                              recoveredValue13 = recoveredValue27;
                              continue looprecoveredValue14;
                           }
                        }
                     } else {
                        java.lang.String recoveredValue28 = "W\u0011\u0004\u000f\u0005[";
                        java.lang.String recoveredValue29 = com.spire.presentation.packages.sprhxr.spr_u2156__u201C_((java.lang.String)(recoveredValue28));
                        com.spire.presentation.packages.sprghha recoveredValue30 = ((com.spire.presentation.packages.sprghha)(recoveredValue11)).spr_u253F__u2523_((java.lang.String)(recoveredValue29));
                        int recoveredValue31 = recoveredValue12 + (1);
                        int recoveredValue32 = (int)(recoveredValue31);
                        int recoveredValue33 = (int)(recoveredValue31);
                        recoveredValue12 = recoveredValue32;
                        recoveredValue13 = recoveredValue33;
                        continue looprecoveredValue14;
                     }
                     }
                     case 38: {
                     java.lang.String recoveredValue34 = "\u001b\u000bP\u001a\u0006";
                     java.lang.String recoveredValue35 = com.spire.presentation.packages.sprvnd.spr_u2156__u201C_((java.lang.String)(recoveredValue34));
                     com.spire.presentation.packages.sprghha recoveredValue36 = ((com.spire.presentation.packages.sprghha)(recoveredValue11)).spr_u253F__u2523_((java.lang.String)(recoveredValue35));
                     int recoveredValue37 = recoveredValue12 + (1);
                     int recoveredValue38 = (int)(recoveredValue37);
                     int recoveredValue39 = (int)(recoveredValue37);
                     recoveredValue12 = recoveredValue38;
                     recoveredValue13 = recoveredValue39;
                     continue looprecoveredValue14;
                     }
                     case 39: {
                     java.lang.String recoveredValue40 = "\u001bI\u000eS\u0006";
                     java.lang.String recoveredValue41 = com.spire.presentation.packages.sprvnd.spr_u2156__u201C_((java.lang.String)(recoveredValue40));
                     com.spire.presentation.packages.sprghha recoveredValue42 = ((com.spire.presentation.packages.sprghha)(recoveredValue11)).spr_u253F__u2523_((java.lang.String)(recoveredValue41));
                     int recoveredValue43 = recoveredValue12 + (1);
                     int recoveredValue44 = (int)(recoveredValue43);
                     int recoveredValue45 = (int)(recoveredValue43);
                     recoveredValue12 = recoveredValue44;
                     recoveredValue13 = recoveredValue45;
                     continue looprecoveredValue14;
                     }
                     case 60: {
                     java.lang.String recoveredValue46 = "LQ\u001e\u0006";
                     java.lang.String recoveredValue47 = com.spire.presentation.packages.sprvnd.spr_u2156__u201C_((java.lang.String)(recoveredValue46));
                     com.spire.presentation.packages.sprghha recoveredValue48 = ((com.spire.presentation.packages.sprghha)(recoveredValue11)).spr_u253F__u2523_((java.lang.String)(recoveredValue47));
                     int recoveredValue49 = recoveredValue12 + (1);
                     int recoveredValue50 = (int)(recoveredValue49);
                     int recoveredValue51 = (int)(recoveredValue49);
                     recoveredValue12 = recoveredValue50;
                     recoveredValue13 = recoveredValue51;
                     continue looprecoveredValue14;
                     }
                     case 62: {
                     java.lang.String recoveredValue52 = "W\u0007\u0005[";
                     java.lang.String recoveredValue53 = com.spire.presentation.packages.sprhxr.spr_u2156__u201C_((java.lang.String)(recoveredValue52));
                     com.spire.presentation.packages.sprghha recoveredValue54 = ((com.spire.presentation.packages.sprghha)(recoveredValue11)).spr_u253F__u2523_((java.lang.String)(recoveredValue53));
                     int recoveredValue55 = recoveredValue12 + (1);
                     int recoveredValue56 = (int)(recoveredValue55);
                     int recoveredValue57 = (int)(recoveredValue55);
                     recoveredValue12 = recoveredValue56;
                     recoveredValue13 = recoveredValue57;
                     continue looprecoveredValue14;
                     }
                     default: {
                     if (recoveredValue18 <= 159) {
                        com.spire.presentation.packages.sprghha recoveredValue58 = ((com.spire.presentation.packages.sprghha)(recoveredValue11)).spr_u257D__u2523_((char)(recoveredValue18));
                        int recoveredValue59 = recoveredValue12 + (1);
                        int recoveredValue60 = (int)(recoveredValue59);
                        int recoveredValue61 = (int)(recoveredValue59);
                        recoveredValue12 = recoveredValue60;
                        recoveredValue13 = recoveredValue61;
                        continue looprecoveredValue14;
                     } else {
                        if (recoveredValue18 >= 256) {
                           com.spire.presentation.packages.sprghha recoveredValue62 = ((com.spire.presentation.packages.sprghha)(recoveredValue11)).spr_u257D__u2523_((char)(recoveredValue18));
                           int recoveredValue63 = recoveredValue12 + (1);
                           int recoveredValue64 = (int)(recoveredValue63);
                           int recoveredValue65 = (int)(recoveredValue63);
                           recoveredValue12 = recoveredValue64;
                           recoveredValue13 = recoveredValue65;
                           continue looprecoveredValue14;
                        } else {
                           java.lang.String recoveredValue66 = "WC";
                           java.lang.String recoveredValue67 = com.spire.presentation.packages.sprhxr.spr_u2156__u201C_((java.lang.String)(recoveredValue66));
                           com.spire.presentation.packages.sprghha recoveredValue68 = ((com.spire.presentation.packages.sprghha)(recoveredValue11)).spr_u253F__u2523_((java.lang.String)(recoveredValue67));
                           boolean recoveredValue69 = com.spire.presentation.packages.sprmbka.spr_u2109__u252A_((char)(recoveredValue18));
                           if ((recoveredValue69 ? 1 : 0) == 0) {
                              java.lang.Character recoveredValue70 = java.lang.Character.valueOf((char)(recoveredValue18));
                              int recoveredValue71 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue70), (int)(4));
                              com.spire.presentation.packages.sprvfja recoveredValue72 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                              java.lang.String recoveredValue73 = com.spire.presentation.packages.sprmija.spr_u2525__u21C7__uFEFF__u2014_((int)(recoveredValue71), (com.spire.presentation.packages.sprcta)(recoveredValue72));
                              com.spire.presentation.packages.sprghha recoveredValue74 = ((com.spire.presentation.packages.sprghha)(recoveredValue11)).spr_u253F__u2523_((java.lang.String)(recoveredValue73));
                              java.lang.String recoveredValue75 = "\u0006";
                              java.lang.String recoveredValue76 = com.spire.presentation.packages.sprvnd.spr_u2156__u201C_((java.lang.String)(recoveredValue75));
                              com.spire.presentation.packages.sprghha recoveredValue77 = ((com.spire.presentation.packages.sprghha)(recoveredValue11)).spr_u253F__u2523_((java.lang.String)(recoveredValue76));
                              int recoveredValue78 = recoveredValue12 + (1);
                              int recoveredValue79 = (int)(recoveredValue78);
                              int recoveredValue80 = (int)(recoveredValue78);
                              recoveredValue12 = recoveredValue79;
                              recoveredValue13 = recoveredValue80;
                              continue looprecoveredValue14;
                           } else {
                              int recoveredValue81 = com.spire.presentation.packages.sprmbka.spr_u2525__u252A_((java.lang.String)(arg0), (int)(recoveredValue12));
                              com.spire.presentation.packages.sprghha recoveredValue82 = ((com.spire.presentation.packages.sprghha)(recoveredValue11)).spr_u06E9__u21C6__uFEFF__u2014_((int)(recoveredValue81));
                              int recoveredValue83 = recoveredValue12 + (1);
                              java.lang.String recoveredValue84 = "\u0006";
                              java.lang.String recoveredValue85 = com.spire.presentation.packages.sprvnd.spr_u2156__u201C_((java.lang.String)(recoveredValue84));
                              com.spire.presentation.packages.sprghha recoveredValue86 = ((com.spire.presentation.packages.sprghha)(recoveredValue11)).spr_u253F__u2523_((java.lang.String)(recoveredValue85));
                              int recoveredValue87 = recoveredValue83 + (1);
                              int recoveredValue88 = (int)(recoveredValue87);
                              int recoveredValue89 = (int)(recoveredValue87);
                              recoveredValue12 = recoveredValue88;
                              recoveredValue13 = recoveredValue89;
                              continue looprecoveredValue14;
                           }
                        }
                     }
                     }
                  }
               }
            }
         } else {
            char recoveredValue90 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue3));
            char recoveredValue91 = recoveredValue90;
            switch (recoveredValue90) {
               case 34: case 38: case 39: case 60: case 62: {
               int recoveredValue92 = (int)(1);
               looprecoveredValue93: while (true) {
                  if (0 != 0) {
                     int recoveredValue94 = (int)(recoveredValue92);
                     recoveredValue92 = recoveredValue94;
                     continue looprecoveredValue93;
                  } else {
                     int recoveredValue95 = recoveredValue92;
                     if (!(recoveredValue92 != 0)) {
                        return (java.lang.String)(arg0);
                     }
                     com.spire.presentation.packages.sprghha recoveredValue99 = new com.spire.presentation.packages.sprghha((java.lang.String)(arg0), (int)(0), (int)(recoveredValue3), (int)((((((java.lang.String)(arg0)).length()) * 2))));
                     com.spire.presentation.packages.sprghha recoveredValue100 = recoveredValue99;
                     int recoveredValue101 = (int)(recoveredValue3);
                     int recoveredValue102 = (int)(recoveredValue3);
                     looprecoveredValue103: while (true) {
                        int recoveredValue104 = ((java.lang.String)(arg0)).length();
                        if (recoveredValue102 >= recoveredValue104) {
                           java.lang.String recoveredValue105 = ((com.spire.presentation.packages.sprghha)(recoveredValue100)).toString();
                           return (java.lang.String)(recoveredValue105);
                        } else {
                           char recoveredValue106 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue101));
                           char recoveredValue107 = recoveredValue106;
                           switch (recoveredValue106) {
                              case 34: {
                              if (0 != 0) {
                                 com.spire.presentation.packages.sprghha recoveredValue108 = (com.spire.presentation.packages.sprghha)(recoveredValue100);
                                 looprecoveredValue109: while (true) {
                                    if (0 != 0) {
                                       com.spire.presentation.packages.sprghha recoveredValue110 = (com.spire.presentation.packages.sprghha)(recoveredValue108);
                                       recoveredValue108 = recoveredValue110;
                                       continue looprecoveredValue109;
                                    } else {
                                       java.lang.String recoveredValue111 = "W\u0011\u0004\u000f\u0005[";
                                       java.lang.String recoveredValue112 = com.spire.presentation.packages.sprhxr.spr_u2156__u201C_((java.lang.String)(recoveredValue111));
                                       com.spire.presentation.packages.sprghha recoveredValue113 = ((com.spire.presentation.packages.sprghha)(recoveredValue108)).spr_u253F__u2523_((java.lang.String)(recoveredValue112));
                                       int recoveredValue114 = recoveredValue101 + (1);
                                       int recoveredValue115 = (int)(recoveredValue114);
                                       int recoveredValue116 = (int)(recoveredValue114);
                                       recoveredValue101 = recoveredValue115;
                                       recoveredValue102 = recoveredValue116;
                                       continue looprecoveredValue103;
                                    }
                                 }
                              } else {
                                 java.lang.String recoveredValue117 = "W\u0011\u0004\u000f\u0005[";
                                 java.lang.String recoveredValue118 = com.spire.presentation.packages.sprhxr.spr_u2156__u201C_((java.lang.String)(recoveredValue117));
                                 com.spire.presentation.packages.sprghha recoveredValue119 = ((com.spire.presentation.packages.sprghha)(recoveredValue100)).spr_u253F__u2523_((java.lang.String)(recoveredValue118));
                                 int recoveredValue120 = recoveredValue101 + (1);
                                 int recoveredValue121 = (int)(recoveredValue120);
                                 int recoveredValue122 = (int)(recoveredValue120);
                                 recoveredValue101 = recoveredValue121;
                                 recoveredValue102 = recoveredValue122;
                                 continue looprecoveredValue103;
                              }
                              }
                              case 38: {
                              java.lang.String recoveredValue123 = "\u001b\u000bP\u001a\u0006";
                              java.lang.String recoveredValue124 = com.spire.presentation.packages.sprvnd.spr_u2156__u201C_((java.lang.String)(recoveredValue123));
                              com.spire.presentation.packages.sprghha recoveredValue125 = ((com.spire.presentation.packages.sprghha)(recoveredValue100)).spr_u253F__u2523_((java.lang.String)(recoveredValue124));
                              int recoveredValue126 = recoveredValue101 + (1);
                              int recoveredValue127 = (int)(recoveredValue126);
                              int recoveredValue128 = (int)(recoveredValue126);
                              recoveredValue101 = recoveredValue127;
                              recoveredValue102 = recoveredValue128;
                              continue looprecoveredValue103;
                              }
                              case 39: {
                              java.lang.String recoveredValue129 = "\u001bI\u000eS\u0006";
                              java.lang.String recoveredValue130 = com.spire.presentation.packages.sprvnd.spr_u2156__u201C_((java.lang.String)(recoveredValue129));
                              com.spire.presentation.packages.sprghha recoveredValue131 = ((com.spire.presentation.packages.sprghha)(recoveredValue100)).spr_u253F__u2523_((java.lang.String)(recoveredValue130));
                              int recoveredValue132 = recoveredValue101 + (1);
                              int recoveredValue133 = (int)(recoveredValue132);
                              int recoveredValue134 = (int)(recoveredValue132);
                              recoveredValue101 = recoveredValue133;
                              recoveredValue102 = recoveredValue134;
                              continue looprecoveredValue103;
                              }
                              case 60: {
                              java.lang.String recoveredValue135 = "LQ\u001e\u0006";
                              java.lang.String recoveredValue136 = com.spire.presentation.packages.sprvnd.spr_u2156__u201C_((java.lang.String)(recoveredValue135));
                              com.spire.presentation.packages.sprghha recoveredValue137 = ((com.spire.presentation.packages.sprghha)(recoveredValue100)).spr_u253F__u2523_((java.lang.String)(recoveredValue136));
                              int recoveredValue138 = recoveredValue101 + (1);
                              int recoveredValue139 = (int)(recoveredValue138);
                              int recoveredValue140 = (int)(recoveredValue138);
                              recoveredValue101 = recoveredValue139;
                              recoveredValue102 = recoveredValue140;
                              continue looprecoveredValue103;
                              }
                              case 62: {
                              java.lang.String recoveredValue141 = "W\u0007\u0005[";
                              java.lang.String recoveredValue142 = com.spire.presentation.packages.sprhxr.spr_u2156__u201C_((java.lang.String)(recoveredValue141));
                              com.spire.presentation.packages.sprghha recoveredValue143 = ((com.spire.presentation.packages.sprghha)(recoveredValue100)).spr_u253F__u2523_((java.lang.String)(recoveredValue142));
                              int recoveredValue144 = recoveredValue101 + (1);
                              int recoveredValue145 = (int)(recoveredValue144);
                              int recoveredValue146 = (int)(recoveredValue144);
                              recoveredValue101 = recoveredValue145;
                              recoveredValue102 = recoveredValue146;
                              continue looprecoveredValue103;
                              }
                              default: {
                              if (recoveredValue107 <= 159) {
                                 com.spire.presentation.packages.sprghha recoveredValue147 = ((com.spire.presentation.packages.sprghha)(recoveredValue100)).spr_u257D__u2523_((char)(recoveredValue107));
                                 int recoveredValue148 = recoveredValue101 + (1);
                                 int recoveredValue149 = (int)(recoveredValue148);
                                 int recoveredValue150 = (int)(recoveredValue148);
                                 recoveredValue101 = recoveredValue149;
                                 recoveredValue102 = recoveredValue150;
                                 continue looprecoveredValue103;
                              } else {
                                 if (recoveredValue107 >= 256) {
                                    com.spire.presentation.packages.sprghha recoveredValue151 = ((com.spire.presentation.packages.sprghha)(recoveredValue100)).spr_u257D__u2523_((char)(recoveredValue107));
                                    int recoveredValue152 = recoveredValue101 + (1);
                                    int recoveredValue153 = (int)(recoveredValue152);
                                    int recoveredValue154 = (int)(recoveredValue152);
                                    recoveredValue101 = recoveredValue153;
                                    recoveredValue102 = recoveredValue154;
                                    continue looprecoveredValue103;
                                 } else {
                                    java.lang.String recoveredValue155 = "WC";
                                    java.lang.String recoveredValue156 = com.spire.presentation.packages.sprhxr.spr_u2156__u201C_((java.lang.String)(recoveredValue155));
                                    com.spire.presentation.packages.sprghha recoveredValue157 = ((com.spire.presentation.packages.sprghha)(recoveredValue100)).spr_u253F__u2523_((java.lang.String)(recoveredValue156));
                                    boolean recoveredValue158 = com.spire.presentation.packages.sprmbka.spr_u2109__u252A_((char)(recoveredValue107));
                                    if ((recoveredValue158 ? 1 : 0) == 0) {
                                       java.lang.Character recoveredValue159 = java.lang.Character.valueOf((char)(recoveredValue107));
                                       int recoveredValue160 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue159), (int)(4));
                                       com.spire.presentation.packages.sprvfja recoveredValue161 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                                       java.lang.String recoveredValue162 = com.spire.presentation.packages.sprmija.spr_u2525__u21C7__uFEFF__u2014_((int)(recoveredValue160), (com.spire.presentation.packages.sprcta)(recoveredValue161));
                                       com.spire.presentation.packages.sprghha recoveredValue163 = ((com.spire.presentation.packages.sprghha)(recoveredValue100)).spr_u253F__u2523_((java.lang.String)(recoveredValue162));
                                       java.lang.String recoveredValue164 = "\u0006";
                                       java.lang.String recoveredValue165 = com.spire.presentation.packages.sprvnd.spr_u2156__u201C_((java.lang.String)(recoveredValue164));
                                       com.spire.presentation.packages.sprghha recoveredValue166 = ((com.spire.presentation.packages.sprghha)(recoveredValue100)).spr_u253F__u2523_((java.lang.String)(recoveredValue165));
                                       int recoveredValue167 = recoveredValue101 + (1);
                                       int recoveredValue168 = (int)(recoveredValue167);
                                       int recoveredValue169 = (int)(recoveredValue167);
                                       recoveredValue101 = recoveredValue168;
                                       recoveredValue102 = recoveredValue169;
                                       continue looprecoveredValue103;
                                    } else {
                                       int recoveredValue170 = com.spire.presentation.packages.sprmbka.spr_u2525__u252A_((java.lang.String)(arg0), (int)(recoveredValue101));
                                       com.spire.presentation.packages.sprghha recoveredValue171 = ((com.spire.presentation.packages.sprghha)(recoveredValue100)).spr_u06E9__u21C6__uFEFF__u2014_((int)(recoveredValue170));
                                       int recoveredValue172 = recoveredValue101 + (1);
                                       java.lang.String recoveredValue173 = "\u0006";
                                       java.lang.String recoveredValue174 = com.spire.presentation.packages.sprvnd.spr_u2156__u201C_((java.lang.String)(recoveredValue173));
                                       com.spire.presentation.packages.sprghha recoveredValue175 = ((com.spire.presentation.packages.sprghha)(recoveredValue100)).spr_u253F__u2523_((java.lang.String)(recoveredValue174));
                                       int recoveredValue176 = recoveredValue172 + (1);
                                       int recoveredValue177 = (int)(recoveredValue176);
                                       int recoveredValue178 = (int)(recoveredValue176);
                                       recoveredValue101 = recoveredValue177;
                                       recoveredValue102 = recoveredValue178;
                                       continue looprecoveredValue103;
                                    }
                                 }
                              }
                              }
                           }
                        }
                     }
                  }
               }
               }
               default: {
               if (recoveredValue91 <= 159) {
                  int recoveredValue179 = recoveredValue3 + (1);
                  int recoveredValue180 = (int)(recoveredValue2);
                  int recoveredValue181 = (int)(recoveredValue179);
                  int recoveredValue182 = (int)(recoveredValue179);
                  recoveredValue2 = recoveredValue180;
                  recoveredValue3 = recoveredValue181;
                  recoveredValue4 = recoveredValue182;
                  continue looprecoveredValue5;
               } else {
                  int recoveredValue183 = 1;
                  if (!(1 != 0)) {
                     return (java.lang.String)(arg0);
                  }
                  com.spire.presentation.packages.sprghha recoveredValue187 = new com.spire.presentation.packages.sprghha((java.lang.String)(arg0), (int)(0), (int)(recoveredValue3), (int)((((((java.lang.String)(arg0)).length()) * 2))));
                  com.spire.presentation.packages.sprghha recoveredValue188 = recoveredValue187;
                  int recoveredValue189 = (int)(recoveredValue3);
                  int recoveredValue190 = (int)(recoveredValue3);
                  looprecoveredValue191: while (true) {
                     int recoveredValue192 = ((java.lang.String)(arg0)).length();
                     if (recoveredValue190 >= recoveredValue192) {
                        java.lang.String recoveredValue193 = ((com.spire.presentation.packages.sprghha)(recoveredValue188)).toString();
                        return (java.lang.String)(recoveredValue193);
                     } else {
                        char recoveredValue194 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue189));
                        char recoveredValue195 = recoveredValue194;
                        switch (recoveredValue194) {
                           case 34: {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprghha recoveredValue196 = (com.spire.presentation.packages.sprghha)(recoveredValue188);
                              looprecoveredValue197: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprghha recoveredValue198 = (com.spire.presentation.packages.sprghha)(recoveredValue196);
                                    recoveredValue196 = recoveredValue198;
                                    continue looprecoveredValue197;
                                 } else {
                                    java.lang.String recoveredValue199 = "W\u0011\u0004\u000f\u0005[";
                                    java.lang.String recoveredValue200 = com.spire.presentation.packages.sprhxr.spr_u2156__u201C_((java.lang.String)(recoveredValue199));
                                    com.spire.presentation.packages.sprghha recoveredValue201 = ((com.spire.presentation.packages.sprghha)(recoveredValue196)).spr_u253F__u2523_((java.lang.String)(recoveredValue200));
                                    int recoveredValue202 = recoveredValue189 + (1);
                                    int recoveredValue203 = (int)(recoveredValue202);
                                    int recoveredValue204 = (int)(recoveredValue202);
                                    recoveredValue189 = recoveredValue203;
                                    recoveredValue190 = recoveredValue204;
                                    continue looprecoveredValue191;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue205 = "W\u0011\u0004\u000f\u0005[";
                              java.lang.String recoveredValue206 = com.spire.presentation.packages.sprhxr.spr_u2156__u201C_((java.lang.String)(recoveredValue205));
                              com.spire.presentation.packages.sprghha recoveredValue207 = ((com.spire.presentation.packages.sprghha)(recoveredValue188)).spr_u253F__u2523_((java.lang.String)(recoveredValue206));
                              int recoveredValue208 = recoveredValue189 + (1);
                              int recoveredValue209 = (int)(recoveredValue208);
                              int recoveredValue210 = (int)(recoveredValue208);
                              recoveredValue189 = recoveredValue209;
                              recoveredValue190 = recoveredValue210;
                              continue looprecoveredValue191;
                           }
                           }
                           case 38: {
                           java.lang.String recoveredValue211 = "\u001b\u000bP\u001a\u0006";
                           java.lang.String recoveredValue212 = com.spire.presentation.packages.sprvnd.spr_u2156__u201C_((java.lang.String)(recoveredValue211));
                           com.spire.presentation.packages.sprghha recoveredValue213 = ((com.spire.presentation.packages.sprghha)(recoveredValue188)).spr_u253F__u2523_((java.lang.String)(recoveredValue212));
                           int recoveredValue214 = recoveredValue189 + (1);
                           int recoveredValue215 = (int)(recoveredValue214);
                           int recoveredValue216 = (int)(recoveredValue214);
                           recoveredValue189 = recoveredValue215;
                           recoveredValue190 = recoveredValue216;
                           continue looprecoveredValue191;
                           }
                           case 39: {
                           java.lang.String recoveredValue217 = "\u001bI\u000eS\u0006";
                           java.lang.String recoveredValue218 = com.spire.presentation.packages.sprvnd.spr_u2156__u201C_((java.lang.String)(recoveredValue217));
                           com.spire.presentation.packages.sprghha recoveredValue219 = ((com.spire.presentation.packages.sprghha)(recoveredValue188)).spr_u253F__u2523_((java.lang.String)(recoveredValue218));
                           int recoveredValue220 = recoveredValue189 + (1);
                           int recoveredValue221 = (int)(recoveredValue220);
                           int recoveredValue222 = (int)(recoveredValue220);
                           recoveredValue189 = recoveredValue221;
                           recoveredValue190 = recoveredValue222;
                           continue looprecoveredValue191;
                           }
                           case 60: {
                           java.lang.String recoveredValue223 = "LQ\u001e\u0006";
                           java.lang.String recoveredValue224 = com.spire.presentation.packages.sprvnd.spr_u2156__u201C_((java.lang.String)(recoveredValue223));
                           com.spire.presentation.packages.sprghha recoveredValue225 = ((com.spire.presentation.packages.sprghha)(recoveredValue188)).spr_u253F__u2523_((java.lang.String)(recoveredValue224));
                           int recoveredValue226 = recoveredValue189 + (1);
                           int recoveredValue227 = (int)(recoveredValue226);
                           int recoveredValue228 = (int)(recoveredValue226);
                           recoveredValue189 = recoveredValue227;
                           recoveredValue190 = recoveredValue228;
                           continue looprecoveredValue191;
                           }
                           case 62: {
                           java.lang.String recoveredValue229 = "W\u0007\u0005[";
                           java.lang.String recoveredValue230 = com.spire.presentation.packages.sprhxr.spr_u2156__u201C_((java.lang.String)(recoveredValue229));
                           com.spire.presentation.packages.sprghha recoveredValue231 = ((com.spire.presentation.packages.sprghha)(recoveredValue188)).spr_u253F__u2523_((java.lang.String)(recoveredValue230));
                           int recoveredValue232 = recoveredValue189 + (1);
                           int recoveredValue233 = (int)(recoveredValue232);
                           int recoveredValue234 = (int)(recoveredValue232);
                           recoveredValue189 = recoveredValue233;
                           recoveredValue190 = recoveredValue234;
                           continue looprecoveredValue191;
                           }
                           default: {
                           if (recoveredValue195 <= 159) {
                              com.spire.presentation.packages.sprghha recoveredValue235 = ((com.spire.presentation.packages.sprghha)(recoveredValue188)).spr_u257D__u2523_((char)(recoveredValue195));
                              int recoveredValue236 = recoveredValue189 + (1);
                              int recoveredValue237 = (int)(recoveredValue236);
                              int recoveredValue238 = (int)(recoveredValue236);
                              recoveredValue189 = recoveredValue237;
                              recoveredValue190 = recoveredValue238;
                              continue looprecoveredValue191;
                           } else {
                              if (recoveredValue195 >= 256) {
                                 com.spire.presentation.packages.sprghha recoveredValue239 = ((com.spire.presentation.packages.sprghha)(recoveredValue188)).spr_u257D__u2523_((char)(recoveredValue195));
                                 int recoveredValue240 = recoveredValue189 + (1);
                                 int recoveredValue241 = (int)(recoveredValue240);
                                 int recoveredValue242 = (int)(recoveredValue240);
                                 recoveredValue189 = recoveredValue241;
                                 recoveredValue190 = recoveredValue242;
                                 continue looprecoveredValue191;
                              } else {
                                 java.lang.String recoveredValue243 = "WC";
                                 java.lang.String recoveredValue244 = com.spire.presentation.packages.sprhxr.spr_u2156__u201C_((java.lang.String)(recoveredValue243));
                                 com.spire.presentation.packages.sprghha recoveredValue245 = ((com.spire.presentation.packages.sprghha)(recoveredValue188)).spr_u253F__u2523_((java.lang.String)(recoveredValue244));
                                 boolean recoveredValue246 = com.spire.presentation.packages.sprmbka.spr_u2109__u252A_((char)(recoveredValue195));
                                 if ((recoveredValue246 ? 1 : 0) == 0) {
                                    java.lang.Character recoveredValue247 = java.lang.Character.valueOf((char)(recoveredValue195));
                                    int recoveredValue248 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue247), (int)(4));
                                    com.spire.presentation.packages.sprvfja recoveredValue249 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                                    java.lang.String recoveredValue250 = com.spire.presentation.packages.sprmija.spr_u2525__u21C7__uFEFF__u2014_((int)(recoveredValue248), (com.spire.presentation.packages.sprcta)(recoveredValue249));
                                    com.spire.presentation.packages.sprghha recoveredValue251 = ((com.spire.presentation.packages.sprghha)(recoveredValue188)).spr_u253F__u2523_((java.lang.String)(recoveredValue250));
                                    java.lang.String recoveredValue252 = "\u0006";
                                    java.lang.String recoveredValue253 = com.spire.presentation.packages.sprvnd.spr_u2156__u201C_((java.lang.String)(recoveredValue252));
                                    com.spire.presentation.packages.sprghha recoveredValue254 = ((com.spire.presentation.packages.sprghha)(recoveredValue188)).spr_u253F__u2523_((java.lang.String)(recoveredValue253));
                                    int recoveredValue255 = recoveredValue189 + (1);
                                    int recoveredValue256 = (int)(recoveredValue255);
                                    int recoveredValue257 = (int)(recoveredValue255);
                                    recoveredValue189 = recoveredValue256;
                                    recoveredValue190 = recoveredValue257;
                                    continue looprecoveredValue191;
                                 } else {
                                    int recoveredValue258 = com.spire.presentation.packages.sprmbka.spr_u2525__u252A_((java.lang.String)(arg0), (int)(recoveredValue189));
                                    com.spire.presentation.packages.sprghha recoveredValue259 = ((com.spire.presentation.packages.sprghha)(recoveredValue188)).spr_u06E9__u21C6__uFEFF__u2014_((int)(recoveredValue258));
                                    int recoveredValue260 = recoveredValue189 + (1);
                                    java.lang.String recoveredValue261 = "\u0006";
                                    java.lang.String recoveredValue262 = com.spire.presentation.packages.sprvnd.spr_u2156__u201C_((java.lang.String)(recoveredValue261));
                                    com.spire.presentation.packages.sprghha recoveredValue263 = ((com.spire.presentation.packages.sprghha)(recoveredValue188)).spr_u253F__u2523_((java.lang.String)(recoveredValue262));
                                    int recoveredValue264 = recoveredValue260 + (1);
                                    int recoveredValue265 = (int)(recoveredValue264);
                                    int recoveredValue266 = (int)(recoveredValue264);
                                    recoveredValue189 = recoveredValue265;
                                    recoveredValue190 = recoveredValue266;
                                    continue looprecoveredValue191;
                                 }
                              }
                           }
                           }
                        }
                     }
                  }
               }
               }
            }
         }
      }
   }

   public static void spr_u00AC__u2327__uFEFF__u2014_/* $VF was: spr¬⌧﻿— */(String s, sprtbja sprtbja) {
      if (s != null) {
         sprtbja.spr_u251D__u250B_/* $VF was: spr┝┋ */(spr_u2545__u25A1_/* $VF was: spr╅□ */(s));
      }
   }

   public static String spr_u2120__u2328__uFEFF__u2014_/* $VF was: spr℠⌨﻿— */(String s) {
      return spr_u3020__u2328__uFEFF__u2014_/* $VF was: spr〠⌨﻿— */(s, sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */());
   }

   public static spryiia spr_u3028__u2327__uFEFF__u2014_/* $VF was: spr〨⌧﻿— */(String s) {
      return spr_u25A5__u2328__uFEFF__u2014_/* $VF was: spr▥⌨﻿— */(s, sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */());
   }

   public static byte[] spr_u257C__u2328__uFEFF__u2014_/* $VF was: spr╼⌨﻿— */(String s, sprszca sprszca) {
      if (s == null) {
         return null;
      } else if ("".equals(s)) {
         byte[] abyte1 = new byte[0];
         boolean flag = true;
         return abyte1;
      } else {
         byte[] abyte = sprszca.spr_u2557__u2513_/* $VF was: spr╗┓ */(s);
         return spr_u322C__u20DD__u2327__uFEFF__u2014_/* $VF was: spr㈬⃝⌧﻿— */(abyte, 0, abyte.length);
      }
   }

   public static String spr_u251C__u2327__uFEFF__u2014_/* $VF was: spr├⌧﻿— */(byte[] abyte, sprszca sprszca) {
      return abyte == null ? null : spr_u2555__u2328__uFEFF__u2014_/* $VF was: spr╕⌨﻿— */(abyte, 0, abyte.length, sprszca);
   }

   static {
      Long[] along = new Long[253];
      boolean flag = true;
      along[0] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('A', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('E', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 24;
      along[1] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('A', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[2] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('A', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 24;
      along[3] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('A', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('v', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[4] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('A', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 24;
      along[5] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('A', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 24;
      along[6] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('A', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[7] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('A', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 32;
      along[8] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('B', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 32;
      along[9] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('C', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 16;
      along[10] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('C', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40;
      along[11] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('D', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 16;
      along[12] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('D', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 24;
      along[13] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('E', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('T', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('H', 4) << 40;
      along[14] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('E', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[15] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('E', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 24;
      along[16] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('E', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('v', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[17] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('E', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 16
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 8;
      along[18] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('E', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 40;
      along[19] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('E', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 32;
      along[20] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('G', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 24;
      along[21] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('I', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[22] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('I', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 24;
      along[23] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('I', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('v', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[24] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('I', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 32;
      along[25] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('I', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 32;
      along[26] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('K', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 24;
      along[27] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('L', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('b', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 16;
      along[28] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('M', 4) << 56 | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48;
      along[29] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('N', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[30] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('N', 4) << 56 | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48;
      along[31] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('O', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('E', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 24;
      along[32] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('O', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[33] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('O', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 24;
      along[34] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('O', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('v', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[35] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('O', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 24;
      along[36] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('O', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 16
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 8;
      along[37] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('O', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 16;
      along[38] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('O', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[39] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('O', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 32;
      along[40] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('P', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40;
      along[41] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('P', 4) << 56 | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 48;
      along[42] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('P', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 24;
      along[43] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('P', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40;
      along[44] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('R', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 40;
      along[45] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('S', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 16;
      along[46] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('S', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 24;
      along[47] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('T', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('H', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('O', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('R', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('N', 4) << 24;
      along[48] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('T', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 40;
      along[49] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('T', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 24;
      along[50] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('U', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[51] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('U', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 24;
      along[52] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('U', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('v', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[53] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('U', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 16
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 8;
      along[54] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('U', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 32;
      along[55] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('X', 4) << 56 | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 48;
      along[56] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('Y', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[57] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('Y', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 32;
      along[58] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('Z', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 32;
      along[59] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[60] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 24;
      along[61] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 24;
      along[62] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 24;
      along[63] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('v', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[64] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('f', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('y', 4) << 16
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 8;
      along[65] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 24;
      along[66] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 40;
      along[67] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 40;
      along[68] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 40;
      along[69] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 32;
      along[70] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 24;
      along[71] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('y', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 24;
      along[72] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[73] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 32;
      along[74] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('b', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('q', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 24;
      along[75] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('b', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 32;
      along[76] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('b', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('v', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('b', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 16;
      along[77] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('b', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 32;
      along[78] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 40;
      along[79] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 16;
      along[80] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 24;
      along[81] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 32;
      along[82] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40;
      along[83] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 32;
      along[84] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('b', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 24;
      along[85] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 32;
      along[86] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('y', 4) << 32;
      along[87] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 24;
      along[88] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 40;
      along[89] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 16;
      along[90] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('A', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32;
      along[91] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 16;
      along[92] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32;
      along[93] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 40;
      along[94] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 24;
      along[95] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 24;
      along[96] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('v', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[97] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[98] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 24;
      along[99] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('v', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[100] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('y', 4) << 24;
      along[101] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 32;
      along[102] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 32;
      along[103] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 16
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 8;
      along[104] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('q', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('v', 4) << 24;
      along[105] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 40;
      along[106] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 40;
      along[107] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 32;
      along[108] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 32;
      along[109] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('x', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 24;
      along[110] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('f', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('f', 4) << 32;
      along[111] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('f', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 16;
      along[112] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('f', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('1', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('2', 4) << 16;
      along[113] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('f', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('1', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('4', 4) << 16;
      along[114] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('f', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('3', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('4', 4) << 16;
      along[115] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('f', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 24;
      along[116] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 24;
      along[117] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 56 | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48;
      along[118] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 56 | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 48;
      along[119] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('A', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32;
      along[120] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32;
      along[121] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 16;
      along[122] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 16;
      along[123] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[124] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 24;
      along[125] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('x', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 24;
      along[126] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('v', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[127] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 24;
      along[128] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('f', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 24;
      along[129] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 40;
      along[130] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 32;
      along[131] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('q', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 16;
      along[132] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 32;
      along[133] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 32;
      along[134] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('k', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 24;
      along[135] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('A', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32;
      along[136] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('b', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 16;
      along[137] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 32;
      along[138] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('q', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 24;
      along[139] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32;
      along[140] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 24;
      along[141] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('q', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 24;
      along[142] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 56 | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48;
      along[143] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('f', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 16;
      along[144] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('w', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 16;
      along[145] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('z', 4) << 40;
      along[146] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 40;
      along[147] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('q', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 16;
      along[148] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('q', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 24;
      along[149] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 56 | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 48;
      along[150] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32;
      along[151] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 24;
      along[152] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 24;
      along[153] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 16;
      along[154] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 24;
      along[155] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 56 | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48;
      along[156] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('b', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 24;
      along[157] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('b', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 32;
      along[158] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 24;
      along[159] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 56 | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48;
      along[160] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 56 | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 48;
      along[161] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 40;
      along[162] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 24;
      along[163] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('b', 4) << 32;
      along[164] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[165] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 56 | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48;
      along[166] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[167] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 24;
      along[168] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 24;
      along[169] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('v', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[170] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 24;
      along[171] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 24;
      along[172] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 16
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 8;
      along[173] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 24;
      along[174] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 56 | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 48;
      along[175] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('f', 4) << 32;
      along[176] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 32;
      along[177] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 16;
      along[178] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[179] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 16;
      along[180] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 32;
      along[181] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 32;
      along[182] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 32;
      along[183] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 16;
      along[184] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 32;
      along[185] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40;
      along[186] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 56 | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 48;
      along[187] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('v', 4) << 40;
      along[188] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 16;
      along[189] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 24;
      along[190] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 24;
      along[191] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 32;
      along[192] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 32;
      along[193] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40;
      along[194] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('q', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 32;
      along[195] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('A', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32;
      along[196] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 24;
      along[197] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 32;
      along[198] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('q', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 24;
      along[199] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32;
      along[200] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 24;
      along[201] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('q', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 24;
      along[202] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 32;
      along[203] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 40;
      along[204] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('f', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 16;
      along[205] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 40;
      along[206] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 40;
      along[207] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('q', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 16;
      along[208] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('q', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 24;
      along[209] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('b', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('q', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 24;
      along[210] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 16;
      along[211] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 32;
      along[212] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 32;
      along[213] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('y', 4) << 40;
      along[214] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 24;
      along[215] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('f', 4) << 16;
      along[216] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 40;
      along[217] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 16;
      along[218] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('b', 4) << 40;
      along[219] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('b', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 32;
      along[220] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 40;
      along[221] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 40;
      along[222] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('1', 4) << 32;
      along[223] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('2', 4) << 32;
      along[224] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('3', 4) << 32;
      along[225] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 32;
      along[226] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('z', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 24;
      along[227] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 40;
      along[228] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('4', 4) << 16;
      along[229] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 24;
      along[230] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 16
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('y', 4) << 8
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 0;
      along[231] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 16;
      along[232] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 24;
      along[233] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 24;
      along[234] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 24;
      along[235] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('d', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 24;
      along[236] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('A', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32;
      along[237] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[238] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32;
      along[239] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 24;
      along[240] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('g', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('v', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[241] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 40;
      along[242] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('h', 4) << 24;
      along[243] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('s', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('o', 4) << 16
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 8;
      along[244] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 32;
      along[245] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('w', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('r', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('p', 4) << 16;
      along[246] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('x', 4) << 56 | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('i', 4) << 48;
      along[247] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('y', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('c', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 32
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 24
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 16;
      along[248] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('y', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 40;
      along[249] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('y', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('u', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('m', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('l', 4) << 32;
      along[250] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('z', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('e', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('t', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('a', 4) << 32;
      along[251] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('z', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('w', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('j', 4) << 40;
      along[252] = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('z', 4) << 56
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('w', 4) << 48
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('n', 4) << 40
         | spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */('j', 4) << 32;
      spr_u2031_ = along;
      char[] achar = new char[253];
      flag = true;
      achar[0] = 198;
      achar[1] = 193;
      achar[2] = 194;
      achar[3] = 192;
      achar[4] = 913;
      achar[5] = 197;
      achar[6] = 195;
      achar[7] = 196;
      achar[8] = 914;
      achar[9] = 199;
      achar[10] = 935;
      achar[11] = 8225;
      achar[12] = 916;
      achar[13] = 208;
      achar[14] = 201;
      achar[15] = 202;
      achar[16] = 200;
      achar[17] = 917;
      achar[18] = 919;
      achar[19] = 203;
      achar[20] = 915;
      achar[21] = 205;
      achar[22] = 206;
      achar[23] = 204;
      achar[24] = 921;
      achar[25] = 207;
      achar[26] = 922;
      achar[27] = 923;
      achar[28] = 924;
      achar[29] = 209;
      achar[30] = 925;
      achar[31] = 338;
      achar[32] = 211;
      achar[33] = 212;
      achar[34] = 210;
      achar[35] = 937;
      achar[36] = 927;
      achar[37] = 216;
      achar[38] = 213;
      achar[39] = 214;
      achar[40] = 934;
      achar[41] = 928;
      achar[42] = 8243;
      achar[43] = 936;
      achar[44] = 929;
      achar[45] = 352;
      achar[46] = 931;
      achar[47] = 222;
      achar[48] = 932;
      achar[49] = 920;
      achar[50] = 218;
      achar[51] = 219;
      achar[52] = 217;
      achar[53] = 933;
      achar[54] = 220;
      achar[55] = 926;
      achar[56] = 221;
      achar[57] = 376;
      achar[58] = 918;
      achar[59] = 225;
      achar[60] = 226;
      achar[61] = 180;
      achar[62] = 230;
      achar[63] = 224;
      achar[64] = 8501;
      achar[65] = 945;
      achar[66] = '&';
      achar[67] = 8743;
      achar[68] = 8736;
      achar[69] = '\'';
      achar[70] = 229;
      achar[71] = 8776;
      achar[72] = 227;
      achar[73] = 228;
      achar[74] = 8222;
      achar[75] = 946;
      achar[76] = 166;
      achar[77] = 8226;
      achar[78] = 8745;
      achar[79] = 231;
      achar[80] = 184;
      achar[81] = 162;
      achar[82] = 967;
      achar[83] = 710;
      achar[84] = 9827;
      achar[85] = 8773;
      achar[86] = 169;
      achar[87] = 8629;
      achar[88] = 8746;
      achar[89] = 164;
      achar[90] = 8659;
      achar[91] = 8224;
      achar[92] = 8595;
      achar[93] = 176;
      achar[94] = 948;
      achar[95] = 9830;
      achar[96] = 247;
      achar[97] = 233;
      achar[98] = 234;
      achar[99] = 232;
      achar[100] = 8709;
      achar[101] = 8195;
      achar[102] = 8194;
      achar[103] = 949;
      achar[104] = 8801;
      achar[105] = 951;
      achar[106] = 240;
      achar[107] = 235;
      achar[108] = 8364;
      achar[109] = 8707;
      achar[110] = 402;
      achar[111] = 8704;
      achar[112] = 189;
      achar[113] = 188;
      achar[114] = 190;
      achar[115] = 8260;
      achar[116] = 947;
      achar[117] = 8805;
      achar[118] = '>';
      achar[119] = 8660;
      achar[120] = 8596;
      achar[121] = 9829;
      achar[122] = 8230;
      achar[123] = 237;
      achar[124] = 238;
      achar[125] = 161;
      achar[126] = 236;
      achar[127] = 8465;
      achar[128] = 8734;
      achar[129] = 8747;
      achar[130] = 953;
      achar[131] = 191;
      achar[132] = 8712;
      achar[133] = 239;
      achar[134] = 954;
      achar[135] = 8656;
      achar[136] = 955;
      achar[137] = 9001;
      achar[138] = 171;
      achar[139] = 8592;
      achar[140] = 8968;
      achar[141] = 8220;
      achar[142] = 8804;
      achar[143] = 8970;
      achar[144] = 8727;
      achar[145] = 9674;
      achar[146] = 8206;
      achar[147] = 8249;
      achar[148] = 8216;
      achar[149] = '<';
      achar[150] = 175;
      achar[151] = 8212;
      achar[152] = 181;
      achar[153] = 183;
      achar[154] = 8722;
      achar[155] = 956;
      achar[156] = 8711;
      achar[157] = 160;
      achar[158] = 8211;
      achar[159] = 8800;
      achar[160] = 8715;
      achar[161] = 172;
      achar[162] = 8713;
      achar[163] = 8836;
      achar[164] = 241;
      achar[165] = 957;
      achar[166] = 243;
      achar[167] = 244;
      achar[168] = 339;
      achar[169] = 242;
      achar[170] = 8254;
      achar[171] = 969;
      achar[172] = 959;
      achar[173] = 8853;
      achar[174] = 8744;
      achar[175] = 170;
      achar[176] = 186;
      achar[177] = 248;
      achar[178] = 245;
      achar[179] = 8855;
      achar[180] = 246;
      achar[181] = 182;
      achar[182] = 8706;
      achar[183] = 8240;
      achar[184] = 8869;
      achar[185] = 966;
      achar[186] = 960;
      achar[187] = 982;
      achar[188] = 177;
      achar[189] = 163;
      achar[190] = 8242;
      achar[191] = 8719;
      achar[192] = 8733;
      achar[193] = 968;
      achar[194] = '"';
      achar[195] = 8658;
      achar[196] = 8730;
      achar[197] = 9002;
      achar[198] = 187;
      achar[199] = 8594;
      achar[200] = 8969;
      achar[201] = 8221;
      achar[202] = 8476;
      achar[203] = 174;
      achar[204] = 8971;
      achar[205] = 961;
      achar[206] = 8207;
      achar[207] = 8250;
      achar[208] = 8217;
      achar[209] = 8218;
      achar[210] = 353;
      achar[211] = 8901;
      achar[212] = 167;
      achar[213] = 173;
      achar[214] = 963;
      achar[215] = 962;
      achar[216] = 8764;
      achar[217] = 9824;
      achar[218] = 8834;
      achar[219] = 8838;
      achar[220] = 8721;
      achar[221] = 8835;
      achar[222] = 185;
      achar[223] = 178;
      achar[224] = 179;
      achar[225] = 8839;
      achar[226] = 223;
      achar[227] = 964;
      achar[228] = 8756;
      achar[229] = 952;
      achar[230] = 977;
      achar[231] = 8201;
      achar[232] = 254;
      achar[233] = 732;
      achar[234] = 215;
      achar[235] = 8482;
      achar[236] = 8657;
      achar[237] = 250;
      achar[238] = 8593;
      achar[239] = 251;
      achar[240] = 249;
      achar[241] = 168;
      achar[242] = 978;
      achar[243] = 965;
      achar[244] = 252;
      achar[245] = 8472;
      achar[246] = 958;
      achar[247] = 253;
      achar[248] = 165;
      achar[249] = 255;
      achar[250] = 950;
      achar[251] = 8205;
      achar[252] = 8204;
      spr_u201D_ = achar;
      char[] achar1 = new char[16];
      flag = true;
      achar1[0] = '0';
      achar1[1] = '1';
      achar1[2] = '2';
      achar1[3] = '3';
      achar1[4] = '4';
      achar1[5] = '5';
      achar1[6] = '6';
      achar1[7] = '7';
      achar1[8] = '8';
      achar1[9] = '9';
      achar1[10] = 'A';
      achar1[11] = 'B';
      achar1[12] = 'C';
      achar1[13] = 'D';
      achar1[14] = 'E';
      achar1[15] = 'F';
      spr_u203C_ = achar1;
   }

   public static void spr_u2542__u2328__uFEFF__u2014_/* $VF was: spr╂⌨﻿— */(String s, sprszca sprszca, spryiia spryiia) {
      if (s.length() != 0) {
         String s1;
         int i = (s1 = spr_u2589__u2328__uFEFF__u2014_/* $VF was: spr▉⌨﻿— */(s)).length();
         int j = 0;
         boolean flag = true;

         while (j <= i) {
            int k = -1;
            int l = -1;
            int i1;
            int j1 = i1 = j;

            while (true) {
               if (j1 >= i) {
                  /* same verifier local as flag */
                  break;
               }

               if (k == -1 && s1.charAt(i1) == '=') {
                  k = i1 + 1;
               } else if (s1.charAt(i1) == '&') {
                  l = i1;
                  /* same verifier local as flag */
                  break;
               }

               j1 = ++i1;
            }

            if (flag) {
               flag = false;
               if (s1.charAt(j) == '?') {
                  j++;
               }
            }

            String s3;
            if (k == -1) {
               s3 = null;
               k = j;
               j1 = l;
            } else {
               s3 = spr_u25D0__u2327__uFEFF__u2014_/* $VF was: spr◐⌧﻿— */(sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s1, j, k - j - 1), sprszca);
               j1 = l;
            }

            String s4;
            if (j1 < 0) {
               j = -1;
               s4 = s1;
               l = s1.length();
            } else {
               j = l + 1;
               s4 = s1;
            }

            String s2 = spr_u25D0__u2327__uFEFF__u2014_/* $VF was: spr◐⌧﻿— */(sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s4, k, l - k), sprszca);
            spryiia.spr_u2533__u2444_/* $VF was: spr┳⑄ */(s3, s2);
            if (j == -1) {
               return;
            }
         }
      }
   }

   public static String spr_u25A9__u2328__uFEFF__u2014_/* $VF was: spr▩⌨﻿— */(String s) {
      if (null == s) {
         return null;
      }

      boolean flag = false;
      int i;
      int i1 = i = 0;

      while (true) {
         if (i1 < s.length()) {
            if (s.charAt(i) != '&' && s.charAt(i) != '"' && s.charAt(i) != '<') {
               i1 = ++i;
               continue;
            }

            flag = true;
            break;
         }

         /* same verifier local as flag */
         break;
      }

      if (!flag) {
         return s;
      }

      sprghha sprghha = new sprghha();
      int j = s.length();

      int k;
      for (int l = k = 0; l < j; l = ++k) {
         switch (s.charAt(k)) {
            case '"':

               sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprvnd.spr_u2156__u201C_/* $VF was: spr⅖“ */("LL\u001fR\u001e\u0006"));
               break;
            case '&':
               sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprhxr.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u0010\r\u0001["));
               break;
            case '<':
               sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprhxr.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\f\u0005["));
               break;
            default:
               sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(s.charAt(k));
         }
      }

      return sprghha.toString();
   }
}
