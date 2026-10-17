package com.spire.presentation.packages;

import java.math.BigDecimal;
import java.math.BigInteger;

public final class sprsvda {
   public static boolean spr_u2541__u2122_/* $VF was: spr╁™ */(char i, boolean j) {
      return !j ? sprmbka.spr_u222E__u25A1_/* $VF was: spr∮□ */((char)i) : sprmbka.spr_u222E__u25A1_/* $VF was: spr∮□ */((char)i) || i >= 65 && i <= 70 || i >= 97 && i <= 102;
   }

   public static int spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      RuntimeException object = null;
      int i = 0;
      int[] aint1 = new int[1];
      boolean flag1 = true;
      aint1[0] = i;
      int[] aint = aint1;
      RuntimeException[] aruntimeexception1 = new RuntimeException[1];
      flag1 = true;
      aruntimeexception1[0] = (RuntimeException)object;
      RuntimeException[] aruntimeexception = aruntimeexception1;
      boolean flag = !spr_u2586__u215F_/* $VF was: spr▆⅟ */(s, false, aint, aruntimeexception);
      i = aint[0];
      object = aruntimeexception[0];
      if (flag) {
         throw object;
      } else {
         return i;
      }
   }

   public static int spr_u215F__u2159_/* $VF was: spr⅟⅙ */(String s, int i) {
      return spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, i, null);
   }

   public static boolean spr_u2242__u2122_/* $VF was: spr≂™ */(boolean i, String s, int j, RuntimeException[] aruntimeexception) {
      int k = s.length();

      int l;
      for (int i1 = l = j; i1 < k; i1 = ++l) {
         char c0;
         if ((c0 = s.charAt(l)) != 0 && !sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(c0)) {
            if (!i) {
               aruntimeexception[0] = spr_u2533__u215F_/* $VF was: spr┳⅟ */();
            }

            return false;
         }
      }

      return true;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 2;
      int l1 = 4 << 4 ^ 5;
      int i2 = 4 << 3;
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

   public static boolean spr_u00AE__u2122_/* $VF was: spr®™ */(int[] aint, String s, int[] aint1, boolean i, RuntimeException[] aruntimeexception) {
      aint1[0] = 0;
      long j = 0L;
      char[] achar = new char[2];
      boolean flag = true;
      achar[0] = 'e';
      achar[1] = 'E';
      int k;
      if ((k = sprraia.spr_u2516__u222B__uFEFF__u2014_/* $VF was: spr┖∫﻿— */(s, achar, aint[0])) < 0) {
         aruntimeexception[0] = null;
         return false;
      }

      if (++k == s.length()) {
         aruntimeexception[0] = i ? null : spr_u2533__u215F_/* $VF was: spr┳⅟ */();
         return true;
      }

      if (s.charAt(k) == '-') {
         aruntimeexception[0] = i
            ? null
            : new sprskia(sprcma.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u001b+\u000f\"Z3\u0015(Z+\u001b5\u001d\"Z(\bg\u000e(\u0015g\t*\u001b+\u0016i"));
         return true;
      }

      if (s.charAt(k) == '+') {
         if (++k == s.length()) {
            aruntimeexception[0] = i ? null : spr_u2533__u215F_/* $VF was: spr┳⅟ */();
            return true;
         }
      }

      for (int l = k; l < s.length(); l = k) {
         if (!sprmbka.spr_u222E__u25A1_/* $VF was: spr∮□ */(s.charAt(k))) {
            aruntimeexception[0] = i ? null : spr_u2533__u215F_/* $VF was: spr┳⅟ */();
            return true;
         }

         BigInteger biginteger;
         if ((biginteger = BigInteger.valueOf(10L * j).subtract(BigInteger.valueOf(s.charAt(k) - '0'))).compareTo(BigInteger.valueOf(-2147483648L)) < 0
            || biginteger.compareTo(BigInteger.valueOf(2147483647L)) > 0) {
            aruntimeexception[0] = i ? null : new sprskia(sprgyj.spr_u2156__u201C_/* $VF was: spr⅖“ */("]?g+n~\u007f1d~g?y9n~d,+*d1+-f?g2%"));
            return true;
         }

         k++;
         j = biginteger.longValue();
      }

      j = -j;
      aruntimeexception[0] = null;
      aint1[0] = (int)j;
      aint[0] = k;
      return true;
   }

   public static int spr_u25A1__u215A_/* $VF was: spr□⅚ */(String s, int i, sprcta sprcta) {
      RuntimeException object = null;
      int j = 0;
      int[] aint1 = new int[1];
      boolean flag1 = true;
      aint1[0] = j;
      int[] aint = aint1;
      RuntimeException[] aruntimeexception1 = new RuntimeException[1];
      flag1 = true;
      aruntimeexception1[0] = (RuntimeException)object;
      RuntimeException[] aruntimeexception = aruntimeexception1;
      boolean flag = !spr_u25A2__u2122_/* $VF was: spr▢™ */(s, i, sprcta, false, aint, aruntimeexception);
      j = aint[0];
      object = aruntimeexception[0];
      if (flag) {
         throw object;
      } else {
         return j;
      }
   }

   public static boolean spr_u232C__u215B_/* $VF was: spr⌬⅛ */(String s, int i, sprcta sprcta, int[] aint) {
      Object object = null;
      RuntimeException[] aruntimeexception1 = new RuntimeException[1];
      boolean flag1 = true;
      aruntimeexception1[0] = (RuntimeException)object;
      RuntimeException[] aruntimeexception = aruntimeexception1;
      boolean flag = !spr_u25A2__u2122_/* $VF was: spr▢™ */(s, i, sprcta, true, aint, aruntimeexception);
      object = aruntimeexception[0];
      if (flag) {
         aint[0] = 0;
         return false;
      }
      return true;
   }

   public static void spr_u2534__u215F_/* $VF was: spr┴⅟ */(int[] aint, String s, sprxija sprxija, boolean[] aboolean) {
      if (aint[0] + sprxija.spr_u2519__u232B__uFEFF__u2014_/* $VF was: spr┙⌫﻿— */().length() <= s.length()
         && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(
            sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, aint[0], sprxija.spr_u2519__u232B__uFEFF__u2014_/* $VF was: spr┙⌫﻿— */().length()), sprxija.spr_u2519__u232B__uFEFF__u2014_/* $VF was: spr┙⌫﻿— */()
         )) {
         aboolean[0] = true;
         aint[0] += sprxija.spr_u2519__u232B__uFEFF__u2014_/* $VF was: spr┙⌫﻿— */().length();
      }
   }

   public static int spr_u258C__u215A_/* $VF was: spr▌⅚ */(String s, sprcta sprcta) {
      return spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, sprcta);
   }

   public static void spr_u2589__u215F_/* $VF was: spr▉⅟ */(int[] aint, String s, sprxija sprxija, boolean[] aboolean, boolean[] aboolean1) {
      if (aint[0] + sprxija.spr_u2579__u232C__uFEFF__u2014_/* $VF was: spr╹⌬﻿— */().length() <= s.length()
         && sprraia.spr_u2579__u21C6__uFEFF__u2014_/* $VF was: spr╹⇆﻿— */(s, sprxija.spr_u2579__u232C__uFEFF__u2014_/* $VF was: spr╹⌬﻿— */(), aint[0], sprxija.spr_u2579__u232C__uFEFF__u2014_/* $VF was: spr╹⌬﻿— */().length())
            == aint[0]) {
         aboolean1[0] = true;
         aboolean[0] = true;
         aint[0] += sprxija.spr_u2579__u232C__uFEFF__u2014_/* $VF was: spr╹⌬﻿— */().length();
      } else {
         if (aint[0] + sprxija.spr_u253C__u232B__uFEFF__u2014_/* $VF was: spr┼⌫﻿— */().length() <= s.length()
            && sprraia.spr_u2579__u21C6__uFEFF__u2014_/* $VF was: spr╹⇆﻿— */(s, sprxija.spr_u253C__u232B__uFEFF__u2014_/* $VF was: spr┼⌫﻿— */(), aint[0], sprxija.spr_u253C__u232B__uFEFF__u2014_/* $VF was: spr┼⌫﻿— */().length())
               == aint[0]) {
            aboolean1[0] = false;
            aint[0] += sprxija.spr_u253C__u232B__uFEFF__u2014_/* $VF was: spr┼⌫﻿— */().length();
            aboolean[0] = true;
         }
      }
   }

   public static boolean spr_u252A__u2122_/* $VF was: spr┪™ */(int[] aint, String s, boolean i, boolean j, RuntimeException[] aruntimeexception) {
      for (int[] aint1 = aint; aint1[0] < s.length() && sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(s.charAt(aint[0])); aint[0]++) {
         aint1 = aint;
      }

      if (i && aint[0] >= s.length()) {
         if (!j) {
            aruntimeexception[0] = spr_u2533__u215F_/* $VF was: spr┳⅟ */();
         }

         return false;
      } else {
         return true;
      }
   }

   public static boolean spr_u258E__u215A_/* $VF was: spr▎⅚ */(String s, int[] aint) {
      Object object = null;
      RuntimeException[] aruntimeexception1 = new RuntimeException[1];
      boolean flag1 = true;
      aruntimeexception1[0] = (RuntimeException)object;
      RuntimeException[] aruntimeexception = aruntimeexception1;
      boolean flag = !spr_u2586__u215F_/* $VF was: spr▆⅟ */(s, true, aint, aruntimeexception);
      object = aruntimeexception[0];
      if (flag) {
         aint[0] = 0;
         return false;
      }
      return true;
   }

   public static boolean spr_u25A2__u2122_/* $VF was: spr▢™ */(String s, int i, sprcta sprcta, boolean j, int[] aint, RuntimeException[] aruntimeexception) {
      aruntimeexception[aint[0] = 0] = null;
      if (s == null) {
         if (!j) {
            boolean flag33 = false;
            aruntimeexception[0] = new sprkyja("s");
         }

         return false;
      } else if (s.length() == 0) {
         if (!j) {
            aruntimeexception[0] = spr_u2533__u215F_/* $VF was: spr┳⅟ */();
         }

         return false;
      } else {
         sprxija sprxija = null;
         if (sprcta != null) {
            sprxija = sprxija.spr_u252D__u232B__uFEFF__u2014_/* $VF was: spr┭⌫﻿— */(sprcta);
         }

         if (sprxija == null) {
            sprxija = sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u2156__u322C__u20DD_/* $VF was: spr⅖㈬⃝ */();
         }

         if (!spr_u25A1__u2122_/* $VF was: spr□™ */(i, (boolean)j, aruntimeexception)) {
            return false;
         }

         boolean flag = (i & 256) != 0;
         boolean flag1 = (i & 512) != 0;
         boolean flag2 = (i & 64) != 0;
         boolean flag3 = (i & 32) != 0;
         boolean flag4 = (i & 16) != 0;
         boolean flag5 = (i & 8) != 0;
         boolean flag6 = (i & 4) != 0;
         boolean flag7 = (i & 2) != 0;
         boolean flag8 = (i & 1) != 0;
         boolean flag9 = (i & 128) != 0;
         int k = 0;
         int[] aint4 = new int[1];
         boolean flag35 = true;
         aint4[0] = k;
         int[] aint1 = aint4;
         boolean flag10 = flag8 && !spr_u252A__u2122_/* $VF was: spr┪™ */(aint1, s, true, (boolean)j, aruntimeexception);
         k = aint1[0];
         if (flag10) {
            return false;
         }

         boolean flag11 = false;
         boolean flag12 = false;
         boolean flag13 = false;
         boolean flag14 = false;
         if (flag4 && s.charAt(k) == '(') {
            flag11 = true;
            k++;
            flag13 = true;
            flag12 = true;
            aint1[0] = k;
            boolean flag15 = flag8 && !spr_u252A__u2122_/* $VF was: spr┪™ */(aint1, s, true, (boolean)j, aruntimeexception);
            k = aint1[0];
            if (flag15) {
               return false;
            }

            if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(
               sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, k, sprxija.spr_u2579__u232C__uFEFF__u2014_/* $VF was: spr╹⌬﻿— */().length()), sprxija.spr_u2579__u232C__uFEFF__u2014_/* $VF was: spr╹⌬﻿— */()
            )) {
               if (!j) {
                  aruntimeexception[0] = spr_u2533__u215F_/* $VF was: spr┳⅟ */();
               }

               return false;
            }

            if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(
               sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, k, sprxija.spr_u253C__u232B__uFEFF__u2014_/* $VF was: spr┼⌫﻿— */().length()), sprxija.spr_u253C__u232B__uFEFF__u2014_/* $VF was: spr┼⌫﻿— */()
            )) {
               if (!j) {
                  aruntimeexception[0] = spr_u2533__u215F_/* $VF was: spr┳⅟ */();
               }

               return false;
            }
         }

         if (flag6 && !flag13) {
            aint1[0] = k;
            boolean[] aboolean11 = new boolean[1];
            boolean flag36 = true;
            aboolean11[0] = flag13;
            boolean[] aboolean4 = aboolean11;
            boolean[] aboolean12 = new boolean[1];
            flag36 = true;
            aboolean12[0] = flag12;
            boolean[] aboolean = aboolean12;
            spr_u2589__u215F_/* $VF was: spr▉⅟ */(aint1, s, sprxija, aboolean4, aboolean);
            k = aint1[0];
            flag13 = aboolean4[0];
            flag12 = aboolean[0];
            if (flag13) {
               int l = k;
               aint1[0] = k;
               boolean flag16 = flag8 && !spr_u252A__u2122_/* $VF was: spr┪™ */(aint1, s, true, (boolean)j, aruntimeexception);
               k = aint1[0];
               if (flag16) {
                  return false;
               }

               if (flag12 && k > l) {
                  return false;
               }

               if (flag) {
                  aint1[0] = k;
                  boolean[] aboolean20 = new boolean[1];
                  boolean flag37 = true;
                  aboolean20[0] = flag14;
                  boolean[] aboolean1 = aboolean20;
                  spr_u2534__u215F_/* $VF was: spr┴⅟ */(aint1, s, sprxija, aboolean1);
                  k = aint1[0];
                  flag14 = aboolean1[0];
                  aint1[0] = k;
                  boolean flag17 = flag14 && flag8 && !spr_u252A__u2122_/* $VF was: spr┪™ */(aint1, s, true, (boolean)j, aruntimeexception);
                  k = aint1[0];
                  if (flag17) {
                     return false;
                  }
               }
            }
         }

         if (flag && !flag14) {
            aint1[0] = k;
            boolean[] aboolean13 = new boolean[1];
            boolean flag30 = true;
            aboolean13[0] = flag14;
            boolean[] aboolean5 = aboolean13;
            spr_u2534__u215F_/* $VF was: spr┴⅟ */(aint1, s, sprxija, aboolean5);
            k = aint1[0];
            if (flag14 = aboolean5[0]) {
               aint1[0] = k;
               boolean flag21 = flag8 && !spr_u252A__u2122_/* $VF was: spr┪™ */(aint1, s, true, (boolean)j, aruntimeexception);
               k = aint1[0];
               if (flag21) {
                  return false;
               }

               if (flag14 && !flag13 && flag6) {
                  aint1[0] = k;
                  boolean[] aboolean19 = new boolean[1];
                  boolean flag34 = true;
                  aboolean19[0] = flag13;
                  boolean[] aboolean6 = aboolean19;
                  aboolean19 = new boolean[1];
                  flag34 = true;
                  aboolean19[0] = flag12;
                  boolean[] aboolean7 = aboolean19;
                  spr_u2589__u215F_/* $VF was: spr▉⅟ */(aint1, s, sprxija, aboolean6, aboolean7);
                  k = aint1[0];
                  flag13 = aboolean6[0];
                  flag12 = aboolean7[0];
                  aint1[0] = k;
                  boolean flag23 = flag13 && flag8 && !spr_u252A__u2122_/* $VF was: spr┪™ */(aint1, s, true, (boolean)j, aruntimeexception);
                  k = aint1[0];
                  if (flag23) {
                     return false;
                  }
               }
            }
         }

         int i1 = 0;
         int j1 = 0;
         boolean flag22 = false;
         int l1 = 0;

         int l2;
         do {
            if (!spr_u2541__u2122_/* $VF was: spr╁™ */(s.charAt(k), flag1)) {
               aint1[0] = k;
               boolean flag18 = flag2
                  && (
                     spr_u25A8__u215F_/* $VF was: spr▨⅟ */(aint1, s, sprxija.spr_u2102__u232B__uFEFF__u2014_/* $VF was: sprℂ⌫﻿— */())
                        || spr_u25A8__u215F_/* $VF was: spr▨⅟ */(aint1, s, sprxija.spr_u2545__u232B__uFEFF__u2014_/* $VF was: spr╅⌫﻿— */())
                  );
               k = aint1[0];
               if (flag18) {
                  l2 = k;
               } else {
                  aint1[0] = k;
                  boolean flag19 = !flag22
                     && flag3
                     && (
                        spr_u25A8__u215F_/* $VF was: spr▨⅟ */(aint1, s, sprxija.spr_u233C__u232C__uFEFF__u2014_/* $VF was: spr⌼⌬﻿— */())
                           || spr_u25A8__u215F_/* $VF was: spr▨⅟ */(aint1, s, sprxija.spr_u2031__u232C__uFEFF__u2014_/* $VF was: spr‱⌬﻿— */())
                     );
                  k = aint1[0];
                  if (flag19) {
                     flag22 = true;
                     l2 = k;
                  } else {
                     if (!flag) {
                        break;
                     }

                     aint1[0] = k;
                     flag19 = flag && spr_u25A8__u215F_/* $VF was: spr▨⅟ */(aint1, s, sprxija.spr_u2519__u232B__uFEFF__u2014_/* $VF was: spr┙⌫﻿— */());
                     k = aint1[0];
                     if (!flag19) {
                        break;
                     }

                     l2 = k;
                  }
               }
            } else {
               if (flag1) {
                  int i4 = k++;
                  j1++;
                  int k1;
                  char c0;
                  int i3;
                  if (sprmbka.spr_u222E__u25A1_/* $VF was: spr∮□ */(c0 = s.charAt(i4))) {
                     k1 = c0 - '0';
                     i3 = i1;
                  } else if (sprmbka.spr_u3028__u2446__uFEFF__u2014_/* $VF was: spr〨⑆﻿— */(c0)) {
                     k1 = c0 - 'a' + 10;
                     i3 = i1;
                  } else {
                     k1 = c0 - 'A' + 10;
                     i3 = i1;
                  }

                  long i2 = i3;
                  if (j) {
                     if ((i2 & 4294967295L & 4026531840L) != 0L) {
                        return false;
                     }

                     i1 = (int)((i2 & 4294967295L) * 16L + (k1 & 4294967295L));
                  } else if ((i1 = (int)((i2 & 4294967295L) * 16L + (k1 & 4294967295L) & 4294967295L)) == 0 && i2 != 0L) {
                     aruntimeexception[0] = new sprskia(
                        sprcma.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u001b+\u000f\"Z3\u0015(Z+\u001b5\u001d\"Z(\bg\u000e(\u0015g\t*\u001b+\u0016i")
                     );
                     return false;
                  }
               } else if (flag22) {
                  int k3 = k++;
                  j1++;
                  if (s.charAt(k3) != '0') {
                     if (!j) {
                        aruntimeexception[0] = new sprskia(sprgyj.spr_u2156__u201C_/* $VF was: spr⅖“ */("]?g+n~\u007f1d~g?y9n~d,+*d1+-f?g2%"));
                     }

                     return false;
                  }
               } else {
                  j1++;
                  BigInteger biginteger1 = BigInteger.valueOf(i1).multiply(BigInteger.valueOf(10L));
                  int l3 = s.charAt(k) - '0';
                  k++;
                  BigInteger biginteger;
                  if ((biginteger = biginteger1.subtract(BigInteger.valueOf(l3))).compareTo(BigInteger.valueOf(2147483647L)) > 0
                     || biginteger.compareTo(BigInteger.valueOf(-2147483648L)) < 0) {
                     if (!j) {
                        aruntimeexception[0] = new sprskia(
                           sprcma.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u001b+\u000f\"Z3\u0015(Z+\u001b5\u001d\"Z(\bg\u000e(\u0015g\t*\u001b+\u0016i")
                        );
                     }

                     return false;
                  }

                  i1 = biginteger.intValue();
               }

               l2 = k;
            }
         } while (l2 < s.length());

         if (j1 == 0) {
            if (!j) {
               aruntimeexception[0] = spr_u2533__u215F_/* $VF was: spr┳⅟ */();
            }

            return false;
         } else {
            if (flag9) {
               aint1[0] = k;
               int[] aint3 = new int[1];
               boolean flag29 = true;
               aint3[0] = l1;
               int[] aint2 = aint3;
               boolean flag26 = spr_u00AE__u2122_/* $VF was: spr®™ */(aint1, s, aint2, (boolean)j, aruntimeexception) && aruntimeexception[0] != null;
               k = aint1[0];
               l1 = aint2[0];
               if (flag26) {
                  return false;
               }
            }

            if (flag5 && !flag13) {
               aint1[0] = k;
               boolean[] aboolean14 = new boolean[1];
               boolean flag31 = true;
               aboolean14[0] = flag13;
               boolean[] aboolean8 = aboolean14;
               boolean[] aboolean15 = new boolean[1];
               flag31 = true;
               aboolean15[0] = flag12;
               boolean[] aboolean9 = aboolean15;
               spr_u2589__u215F_/* $VF was: spr▉⅟ */(aint1, s, sprxija, aboolean8, aboolean9);
               k = aint1[0];
               flag13 = aboolean8[0];
               flag12 = aboolean9[0];
               if (flag13 && k < s.length()) {
                  aint1[0] = k;
                  boolean flag20 = flag7 && !spr_u252A__u2122_/* $VF was: spr┪™ */(aint1, s, true, (boolean)j, aruntimeexception);
                  k = aint1[0];
                  if (flag20) {
                     return false;
                  }
               }
            }

            if (flag && !flag14) {
               aint1[0] = k;
               boolean flag24 = flag7 && k < s.length() && !spr_u252A__u2122_/* $VF was: spr┪™ */(aint1, s, false, (boolean)j, aruntimeexception);
               k = aint1[0];
               if (flag24) {
                  return false;
               }

               aint1[0] = k;
               boolean[] aboolean16 = new boolean[1];
               boolean flag32 = true;
               aboolean16[0] = flag14;
               boolean[] aboolean10 = aboolean16;
               spr_u2534__u215F_/* $VF was: spr┴⅟ */(aint1, s, sprxija, aboolean10);
               k = aint1[0];
               if ((flag14 = aboolean10[0]) && k < s.length()) {
                  aint1[0] = k;
                  boolean flag28 = flag7 && !spr_u252A__u2122_/* $VF was: spr┪™ */(aint1, s, true, (boolean)j, aruntimeexception);
                  k = aint1[0];
                  if (flag28) {
                     return false;
                  }

                  if (!flag13 && flag5) {
                     aint1[0] = k;
                     boolean[] aboolean17 = new boolean[1];
                     flag32 = true;
                     aboolean17[0] = flag13;
                     boolean[] aboolean2 = aboolean17;
                     boolean[] aboolean18 = new boolean[1];
                     flag32 = true;
                     aboolean18[0] = flag12;
                     boolean[] aboolean3 = aboolean18;
                     spr_u2589__u215F_/* $VF was: spr▉⅟ */(aint1, s, sprxija, aboolean2, aboolean3);
                     k = aint1[0];
                     flag13 = aboolean2[0];
                     flag12 = aboolean3[0];
                  }
               }
            }

            aint1[0] = k;
            boolean flag25 = flag7 && k < s.length() && !spr_u252A__u2122_/* $VF was: spr┪™ */(aint1, s, false, (boolean)j, aruntimeexception);
            k = aint1[0];
            if (flag25) {
               return false;
            }

            label574: {
               if (flag11) {
                  if (k >= s.length()) {
                     break label574;
                  }

                  char c1 = s.charAt(k);
                  k++;
                  if (c1 != ')') {
                     break label574;
                  }

                  aint1[0] = k;
                  boolean flag27 = flag7 && k < s.length() && !spr_u252A__u2122_/* $VF was: spr┪™ */(aint1, s, false, (boolean)j, aruntimeexception);
                  k = aint1[0];
                  if (flag27) {
                     return false;
                  }
               }

               int j3;
               label337: {
                  if (!flag12 && !flag1) {
                     if (j) {
                        long k2;
                        if ((k2 = -i1) < -2147483648L || k2 > 2147483647L) {
                           return false;
                        }

                        i1 = (int)k2;
                        j3 = l1;
                        break label337;
                     }

                     long j2;
                     if ((j2 = -i1) > 2147483647L || j2 < -2147483648L) {
                        aruntimeexception[0] = new sprskia(sprgyj.spr_u2156__u201C_/* $VF was: spr⅖“ */("]?g+n~\u007f1d~g?y9n~d,+*d1+-f?g2%"));
                        return false;
                     }

                     i1 = -i1;
                  }

                  j3 = l1;
               }

               if (j3 > 0) {
                  BigDecimal bigdecimal;
                  if ((bigdecimal = BigDecimal.valueOf(Math.pow(10.0, l1)).multiply(BigDecimal.valueOf(i1))).compareTo(BigDecimal.valueOf(-2147483648L)) < 0
                     || bigdecimal.compareTo(BigDecimal.valueOf(2147483647L)) > 0) {
                     if (!j) {
                        aruntimeexception[0] = new sprskia(
                           sprcma.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u001b+\u000f\"Z3\u0015(Z+\u001b5\u001d\"Z(\bg\u000e(\u0015g\t*\u001b+\u0016i")
                        );
                     }

                     return false;
                  }

                  i1 = bigdecimal.intValue();
               }

               aint[0] = i1;
               return true;
            }

            if (!j) {
               aruntimeexception[0] = spr_u2533__u215F_/* $VF was: spr┳⅟ */();
            }

            return false;
         }
      }
   }

   public static sprcqq spr_u2533__u215F_/* $VF was: spr┳⅟ */() {
      return new sprrpha(sprgyj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017e.~*+-\u007f,b0l~|?x~e1\u007f~b0+*c;+=d,y;h*+8d,f?\u007f"));
   }

   public static boolean spr_u25A8__u215F_/* $VF was: spr▨⅟ */(int[] aint, String s, String s1) {
      if (aint[0] + s1.length() <= s.length() && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, aint[0], s1.length()), s1)) {
         aint[0] += s1.length();
         return true;
      } else {
         return false;
      }
   }

   public static boolean spr_u25A1__u2122_/* $VF was: spr□™ */(int i, boolean j, RuntimeException[] aruntimeexception) {
      if ((i & 512) != 0) {
         int k;
         if (((k = i ^ 512) & 1) != 0) {
            k ^= 1;
         }

         if ((k & 2) != 0) {
            k ^= 2;
         }

         if (k != 0) {
            if (!j) {
               boolean flag = false;
               String[] astring = new String[3];
               boolean flag1 = true;
               astring[0] = sprcma.spr_u2156__u201C_/* $VF was: spr⅖“ */("-.\u000e/Z\u0006\u0016+\u001502\"\u0002\u0014\n\"\u0019.\u001c.\u001f5Z(\u0014+\u0003g");
               astring[1] = sprgyj.spr_u2156__u201C_/* $VF was: spr⅖“ */("J2g1|\u0012n?o7e9\\6b*n~j0o~J2g1|\ny?b2b0l\tc7\u007f;+");
               astring[2] = sprcma.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b5\u001fg\n\"\b*\u00133\u000e\"\u001ei");
               aruntimeexception[0] = new sprquha(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
            }

            return false;
         }
      } else if (i > 511) {
         if (!j) {
            aruntimeexception[0] = new sprquha(sprgyj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010d*+?+(j2b:+0~3i;y~x*r2n"));
         }

         return false;
      }

      return true;
   }

   public static boolean spr_u2586__u215F_/* $VF was: spr▆⅟ */(String s, boolean i, int[] aint, RuntimeException[] aruntimeexception) {
      int j = 0;
      byte b0 = 1;
      boolean flag = false;
      aruntimeexception[aint[0] = 0] = null;
      sprxija sprxija = sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u2156__u322C__u20DD_/* $VF was: spr⅖㈬⃝ */();
      if (s == null) {
         if (!i) {
            boolean flag2 = false;
            aruntimeexception[0] = new sprkyja("s");
         }

         return false;
      } else {
         int k = s.length();
         int l;
         int i1 = l = 0;

         while (true) {
            if (i1 >= k) {
               i1 = l;
               break;
            }

            if (!sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(s.charAt(l))) {
               i1 = l;
               break;
            }

            i1 = ++l;
         }

         if (i1 == k) {
            if (!i) {
               aruntimeexception[0] = spr_u2533__u215F_/* $VF was: spr┳⅟ */();
            }

            return false;
         } else {
            if (sprraia.spr_u3028__u21C6__uFEFF__u2014_/* $VF was: spr〨⇆﻿— */(s, l, sprxija.spr_u253C__u232B__uFEFF__u2014_/* $VF was: spr┼⌫﻿— */(), 0, sprxija.spr_u253C__u232B__uFEFF__u2014_/* $VF was: spr┼⌫﻿— */().length()) == 0) {
               i1 = l += sprxija.spr_u253C__u232B__uFEFF__u2014_/* $VF was: spr┼⌫﻿— */().length();
            } else {
               if (sprraia.spr_u3028__u21C6__uFEFF__u2014_/* $VF was: spr〨⇆﻿— */(s, l, sprxija.spr_u2579__u232C__uFEFF__u2014_/* $VF was: spr╹⌬﻿— */(), 0, sprxija.spr_u2579__u232C__uFEFF__u2014_/* $VF was: spr╹⌬﻿— */().length())
                  == 0) {
                  b0 = -1;
                  l += sprxija.spr_u2579__u232C__uFEFF__u2014_/* $VF was: spr╹⌬﻿— */().length();
               }

               i1 = l;
            }

            for (; i1 < k; i1 = ++l) {
               char c0;
               if ((c0 = s.charAt(l)) == 0) {
                  l = k;
               } else if (c0 >= '0' && c0 <= '9') {
                  byte b1 = (byte)(c0 - '0');
                  if (j > 214748364) {
                     if (!i) {
                        aruntimeexception[0] = new sprskia(sprcma.spr_u2156__u201C_/* $VF was: spr⅖“ */(",&\u00162\u001fg\u00134Z3\u0015(Z+\u001b5\u001d\""));
                     }

                     return false;
                  }

                  if (j == 214748364) {
                     if ((b1 & 255) <= 7 || b0 != 1 && (b1 & 255) <= 8) {
                        boolean flag1;
                        if (b0 == -1) {
                           j = j * b0 * 10 - (b1 & 255);
                           flag1 = (boolean)i;
                        } else {
                           j = j * 10 + (b1 & 255);
                           flag1 = (boolean)i;
                        }

                        if (spr_u2242__u2122_/* $VF was: spr≂™ */(flag1, s, l + 1, aruntimeexception)) {
                           aint[0] = j;
                           return true;
                        }

                        if (!i) {
                           aruntimeexception[0] = new sprskia(sprcma.spr_u2156__u201C_/* $VF was: spr⅖“ */(",&\u00162\u001fg\u00134Z3\u0015(Z+\u001b5\u001d\""));
                        }

                        return false;
                     }

                     if (!i) {
                        aruntimeexception[0] = new sprskia(sprgyj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bj2~;+7x~\u007f1d~g?y9n"));
                     }

                     return false;
                  }

                  j = j * 10 + (b1 & 255);
                  flag = true;
               } else if (!spr_u2242__u2122_/* $VF was: spr≂™ */((boolean)i, s, l, aruntimeexception)) {
                  return false;
               }
            }

            if (!flag) {
               if (!i) {
                  aruntimeexception[0] = spr_u2533__u215F_/* $VF was: spr┳⅟ */();
               }

               return false;
            } else {
               if (b0 == -1) {
                  aint[0] = j * b0;
               } else {
                  aint[0] = j;
               }

               return true;
            }
         }
      }
   }
}
