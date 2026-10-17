package com.spire.presentation.packages;

import java.math.BigInteger;

public final class sproqda {
   public static boolean spr_u222D__u215A_/* $VF was: spr∭⅚ */(String s, long[] along) {
      Object object = null;
      RuntimeException[] aruntimeexception1 = new RuntimeException[1];
      boolean flag1 = true;
      aruntimeexception1[0] = (RuntimeException)object;
      RuntimeException[] aruntimeexception = aruntimeexception1;
      boolean flag = !spr_u2154__u2159_/* $VF was: spr⅔⅙ */(s, true, along, aruntimeexception);
      object = aruntimeexception[0];
      if (flag) {
         along[0] = 0L;
         return false;
      } else {
         return true;
      }
   }

   public static boolean spr_u222F__u215A_/* $VF was: spr∯⅚ */(String s, int i, sprcta sprcta, long[] along) {
      Object object = null;
      RuntimeException[] aruntimeexception1 = new RuntimeException[1];
      boolean flag1 = true;
      aruntimeexception1[0] = (RuntimeException)object;
      RuntimeException[] aruntimeexception = aruntimeexception1;
      boolean flag = !spr_u2103__u215A_/* $VF was: spr℃⅚ */(s, i, sprcta, true, along, aruntimeexception);
      object = aruntimeexception[0];
      if (flag) {
         along[0] = 0L;
         return false;
      } else {
         return true;
      }
   }

   public static long spr_u215F__u2159_/* $VF was: spr⅟⅙ */(String s, int i) {
      return spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, i, null);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int k1 = 3 << 3 ^ 2;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 3;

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

   public static long spr_u258C__u215A_/* $VF was: spr▌⅚ */(String s, sprcta sprcta) {
      return spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, sprcta);
   }

   public static long spr_u25A1__u215A_(java.lang.String arg0, int arg1, com.spire.presentation.packages.sprcta arg2) {
      java.lang.Object recoveredValue0 = null;
      long recoveredValue1 = 0L;
      long[] recoveredValue2 = new long[1];
      recoveredValue2[0] = recoveredValue1;
      long[] recoveredValue3 = recoveredValue2;
      java.lang.RuntimeException[] recoveredValue4 = new java.lang.RuntimeException[1];
      ((java.lang.Object[])(recoveredValue4))[0] = recoveredValue0;
      java.lang.RuntimeException[] recoveredValue5 = recoveredValue4;
      boolean recoveredValue6 = com.spire.presentation.packages.sproqda.spr_u2103__u215A_((java.lang.String)(arg0), (int)(arg1), (com.spire.presentation.packages.sprcta)(arg2), (boolean)(((0 & 1) != 0)), (long[])(recoveredValue3), (java.lang.RuntimeException[])(recoveredValue5));
      if ((recoveredValue6 ? 1 : 0) != 0) {
         int recoveredValue7 = 0;
         long recoveredValue8 = recoveredValue3[0];
         long recoveredValue9 = recoveredValue8;
         java.lang.RuntimeException recoveredValue10 = recoveredValue5[0];
         java.lang.RuntimeException recoveredValue11 = recoveredValue10;
         if (recoveredValue7 == 0) {
            return (long)(recoveredValue9);
         } else {
            throw recoveredValue11;
         }
      } else {
         int recoveredValue12 = 1;
         long recoveredValue13 = recoveredValue3[0];
         long recoveredValue14 = recoveredValue13;
         java.lang.RuntimeException recoveredValue15 = recoveredValue5[0];
         java.lang.RuntimeException recoveredValue16 = recoveredValue15;
         if (recoveredValue12 == 0) {
            return (long)(recoveredValue14);
         } else {
            throw recoveredValue16;
         }
      }
   }

   public static boolean spr_u2154__u2159_/* $VF was: spr⅔⅙ */(String s, boolean i, long[] along, RuntimeException[] aruntimeexception) {
      long j = 0L;
      byte b0 = 1;
      boolean flag = false;
      along[0] = 0L;
      aruntimeexception[0] = null;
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
               aruntimeexception[0] = sprsvda.spr_u2533__u215F_/* $VF was: spr┳⅟ */();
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
               if ((c0 = s.charAt(l)) >= '0' && c0 <= '9') {
                  byte b1 = (byte)(c0 - '0');
                  if (j > 922337203685477580L) {
                     if (!i) {
                        aruntimeexception[0] = new sprskia(sprzpj.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\tV\u001d_HS\u001b\u001a\u001cU\u0007\u001a\u0004[\u001a]\r"));
                     }

                     return false;
                  }

                  if (j == 922337203685477580L) {
                     if ((b1 & 0xFF) <= 7L || b0 != 1 && (b1 & 0xFF) <= 8L) {
                        boolean flag1;
                        if (b0 == -1) {
                           j = j * b0 * 10L - (b1 & 0xFF);
                           flag1 = (boolean)i;
                        } else {
                           j = j * 10L + (b1 & 0xFF);
                           flag1 = (boolean)i;
                        }

                        if (sprsvda.spr_u2242__u2122_/* $VF was: spr≂™ */(flag1, s, l + 1, aruntimeexception)) {
                           along[0] = j;
                           return true;
                        }

                        if (!i) {
                           aruntimeexception[0] = new sprskia(sprzpj.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\tV\u001d_HS\u001b\u001a\u001cU\u0007\u001a\u0004[\u001a]\r"));
                        }

                        return false;
                     }

                     if (!i) {
                        aruntimeexception[0] = new sprskia(sprhxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("AU{Ar\u0014~G7@x[7XvFpQ"));
                     }

                     return false;
                  }

                  j = j * 10L + (b1 & 0xFF);
                  flag = true;
               } else if (!sprsvda.spr_u2242__u2122_/* $VF was: spr≂™ */((boolean)i, s, l, aruntimeexception)) {
                  return false;
               }
            }

            if (!flag) {
               if (!i) {
                  aruntimeexception[0] = sprsvda.spr_u2533__u215F_/* $VF was: spr┳⅟ */();
               }

               return false;
            } else {
               if (b0 == -1) {
                  along[0] = j * b0;
               } else {
                  along[0] = j;
               }

               return true;
            }
         }
      }
   }

   public static boolean spr_u2103__u215A_/* $VF was: spr℃⅚ */(String s, int i, sprcta sprcta, boolean j, long[] along, RuntimeException[] aruntimeexception) {
      int l1;
      along[0] = 0L;
      aruntimeexception[0] = null;
      if (s == null) {
         if (!j) {
            boolean flag33 = false;
            aruntimeexception[0] = new sprkyja("s");
         }

         return false;
      } else if (s.length() == 0) {
         if (!j) {
            aruntimeexception[0] = sprsvda.spr_u2533__u215F_/* $VF was: spr┳⅟ */();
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

         if (!sprsvda.spr_u25A1__u2122_/* $VF was: spr□™ */(i, (boolean)j, aruntimeexception)) {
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
         int[] aint3 = new int[1];
         boolean flag35 = true;
         aint3[0] = k;
         int[] aint = aint3;
         boolean flag10 = flag8 && !sprsvda.spr_u252A__u2122_/* $VF was: spr┪™ */(aint, s, true, (boolean)j, aruntimeexception);
         k = aint[0];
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
            aint[0] = k;
            boolean flag15 = flag8 && !sprsvda.spr_u252A__u2122_/* $VF was: spr┪™ */(aint, s, true, (boolean)j, aruntimeexception);
            k = aint[0];
            if (flag15) {
               return false;
            }

            if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(
               sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, k, sprxija.spr_u2579__u232C__uFEFF__u2014_/* $VF was: spr╹⌬﻿— */().length()), sprxija.spr_u2579__u232C__uFEFF__u2014_/* $VF was: spr╹⌬﻿— */()
            )) {
               if (!j) {
                  aruntimeexception[0] = sprsvda.spr_u2533__u215F_/* $VF was: spr┳⅟ */();
               }

               return false;
            }

            if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(
               sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, k, sprxija.spr_u253C__u232B__uFEFF__u2014_/* $VF was: spr┼⌫﻿— */().length()), sprxija.spr_u253C__u232B__uFEFF__u2014_/* $VF was: spr┼⌫﻿— */()
            )) {
               if (!j) {
                  aruntimeexception[0] = sprsvda.spr_u2533__u215F_/* $VF was: spr┳⅟ */();
               }

               return false;
            }
         }

         if (flag6 && !flag13) {
            aint[0] = k;
            boolean[] aboolean11 = new boolean[1];
            boolean flag36 = true;
            aboolean11[0] = flag13;
            boolean[] aboolean4 = aboolean11;
            boolean[] aboolean12 = new boolean[1];
            flag36 = true;
            aboolean12[0] = flag12;
            boolean[] aboolean = aboolean12;
            sprsvda.spr_u2589__u215F_/* $VF was: spr▉⅟ */(aint, s, sprxija, aboolean4, aboolean);
            k = aint[0];
            flag13 = aboolean4[0];
            flag12 = aboolean[0];
            if (flag13) {
               aint[0] = k;
               boolean flag16 = flag8 && !sprsvda.spr_u252A__u2122_/* $VF was: spr┪™ */(aint, s, true, (boolean)j, aruntimeexception);
               k = aint[0];
               if (flag16) {
                  return false;
               }

               if (flag) {
                  aint[0] = k;
                  boolean[] aboolean20 = new boolean[1];
                  boolean flag37 = true;
                  aboolean20[0] = flag14;
                  boolean[] aboolean1 = aboolean20;
                  sprsvda.spr_u2534__u215F_/* $VF was: spr┴⅟ */(aint, s, sprxija, aboolean1);
                  k = aint[0];
                  flag14 = aboolean1[0];
                  aint[0] = k;
                  boolean flag17 = flag14 && flag8 && !sprsvda.spr_u252A__u2122_/* $VF was: spr┪™ */(aint, s, true, (boolean)j, aruntimeexception);
                  k = aint[0];
                  if (flag17) {
                     return false;
                  }
               }
            }
         }

         if (flag && !flag14) {
            aint[0] = k;
            boolean[] aboolean13 = new boolean[1];
            boolean flag30 = true;
            aboolean13[0] = flag14;
            boolean[] aboolean5 = aboolean13;
            sprsvda.spr_u2534__u215F_/* $VF was: spr┴⅟ */(aint, s, sprxija, aboolean5);
            k = aint[0];
            if (flag14 = aboolean5[0]) {
               aint[0] = k;
               boolean flag21 = flag8 && !sprsvda.spr_u252A__u2122_/* $VF was: spr┪™ */(aint, s, true, (boolean)j, aruntimeexception);
               k = aint[0];
               if (flag21) {
                  return false;
               }

               if (flag14 && !flag13 && flag6) {
                  aint[0] = k;
                  boolean[] aboolean19 = new boolean[1];
                  boolean flag34 = true;
                  aboolean19[0] = flag13;
                  boolean[] aboolean6 = aboolean19;
                  aboolean19 = new boolean[1];
                  flag34 = true;
                  aboolean19[0] = flag12;
                  boolean[] aboolean7 = aboolean19;
                  sprsvda.spr_u2589__u215F_/* $VF was: spr▉⅟ */(aint, s, sprxija, aboolean6, aboolean7);
                  k = aint[0];
                  flag13 = aboolean6[0];
                  flag12 = aboolean7[0];
                  aint[0] = k;
                  boolean flag23 = flag13 && flag8 && !sprsvda.spr_u252A__u2122_/* $VF was: spr┪™ */(aint, s, true, (boolean)j, aruntimeexception);
                  k = aint[0];
                  if (flag23) {
                     return false;
                  }
               }
            }
         }

         long i1 = 0L;
         int j1 = 0;
         boolean flag22 = false;
         int l = 0;

         do {
            if (!sprsvda.spr_u2541__u2122_/* $VF was: spr╁™ */(s.charAt(k), flag1)) {
               aint[0] = k;
               boolean flag18 = flag2
                  && (
                     sprsvda.spr_u25A8__u215F_/* $VF was: spr▨⅟ */(aint, s, sprxija.spr_u2102__u232B__uFEFF__u2014_/* $VF was: sprℂ⌫﻿— */())
                        || sprsvda.spr_u25A8__u215F_/* $VF was: spr▨⅟ */(aint, s, sprxija.spr_u2545__u232B__uFEFF__u2014_/* $VF was: spr╅⌫﻿— */())
                  );
               k = aint[0];
               if (flag18) {
                  l1 = k;
               } else {
                  aint[0] = k;
                  boolean flag19 = !flag22
                     && flag3
                     && (
                        sprsvda.spr_u25A8__u215F_/* $VF was: spr▨⅟ */(aint, s, sprxija.spr_u233C__u232C__uFEFF__u2014_/* $VF was: spr⌼⌬﻿— */())
                           || sprsvda.spr_u25A8__u215F_/* $VF was: spr▨⅟ */(aint, s, sprxija.spr_u2031__u232C__uFEFF__u2014_/* $VF was: spr‱⌬﻿— */())
                     );
                  k = aint[0];
                  if (flag19) {
                     flag22 = true;
                     l1 = k;
                  } else {
                     if (!flag) {
                        break;
                     }

                     aint[0] = k;
                     flag19 = flag && sprsvda.spr_u25A8__u215F_/* $VF was: spr▨⅟ */(aint, s, sprxija.spr_u2519__u232B__uFEFF__u2014_/* $VF was: spr┙⌫﻿— */());
                     k = aint[0];
                     if (!flag19) {
                        break;
                     }

                     l1 = k;
                  }
               }
            } else {
               if (flag1) {
                  int l2 = k++;
                  j1++;
                  char c0;
                  int k1;
                  long i2;
                  if (sprmbka.spr_u222E__u25A1_/* $VF was: spr∮□ */(c0 = s.charAt(l2))) {
                     k1 = c0 - '0';
                     i2 = i1;
                  } else if (sprmbka.spr_u3028__u2446__uFEFF__u2014_/* $VF was: spr〨⑆﻿— */(c0)) {
                     k1 = c0 - 'a' + 10;
                     i2 = i1;
                  } else {
                     k1 = c0 - 'A' + 10;
                     i2 = i1;
                  }

                  BigInteger biginteger;
                  if ((i1 = (biginteger = BigInteger.valueOf(i2)).multiply(BigInteger.valueOf(16L)).add(BigInteger.valueOf(k1)).longValue()) == 0L
                     && !biginteger.equals(BigInteger.ZERO)) {
                     if (!j) {
                        aruntimeexception[0] = new sprskia(sprhxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("bvXbQ7@x[7XvFpQ7[e\u0014c[x\u0014dYvX{\u001a"));
                     }

                     return false;
                  }
               } else if (flag22) {
                  int j2 = k++;
                  j1++;
                  if (s.charAt(j2) != '0') {
                     if (!j) {
                        String[] astring = new String[2];
                        boolean flag38 = true;
                        astring[0] = sprzpj.spr_u2156__u201C_/* $VF was: spr⅖“ */(">[\u0004O\r\u001a\u001cU\u0007\u001a\u0004[\u001a]\r\u001a\u0007HHN\u0007UH");
                        astring[1] = sprhxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("dYvX{\u001a");
                        aruntimeexception[0] = new sprskia(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
                     }

                     return false;
                  }
               } else {
                  j1++;
                  BigInteger biginteger3 = BigInteger.valueOf(i1 * 10L);
                  int k2 = s.charAt(k) - '0';
                  k++;
                  BigInteger biginteger1;
                  if ((biginteger1 = biginteger3.subtract(BigInteger.valueOf(k2))).compareTo(BigInteger.valueOf(Long.MIN_VALUE)) < 0
                     || biginteger1.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
                     if (!j) {
                        aruntimeexception[0] = new sprskia(
                           sprzpj.spr_u2156__u201C_/* $VF was: spr⅖“ */(">[\u0004O\r\u001a\u001cU\u0007\u001a\u0004[\u001a]\r\u001a\u0007HHN\u0007UHI\u0005[\u0004VF")
                        );
                     }

                     return false;
                  }

                  i1 = biginteger1.longValue();
               }

               l1 = k;
            }
         } while (l1 < s.length());

         if (j1 == 0) {
            if (!j) {
               aruntimeexception[0] = sprsvda.spr_u2533__u215F_/* $VF was: spr┳⅟ */();
            }

            return false;
         } else {
            if (flag9) {
               aint[0] = k;
               int[] aint2 = new int[1];
               boolean flag29 = true;
               aint2[0] = l;
               int[] aint1 = aint2;
               boolean flag26 = sprsvda.spr_u00AE__u2122_/* $VF was: spr®™ */(aint, s, aint1, (boolean)j, aruntimeexception) && aruntimeexception[0] != null;
               k = aint[0];
               l = aint1[0];
               if (flag26) {
                  return false;
               }
            }

            if (flag5 && !flag13) {
               aint[0] = k;
               boolean[] aboolean14 = new boolean[1];
               boolean flag31 = true;
               aboolean14[0] = flag13;
               boolean[] aboolean8 = aboolean14;
               boolean[] aboolean15 = new boolean[1];
               flag31 = true;
               aboolean15[0] = flag12;
               boolean[] aboolean9 = aboolean15;
               sprsvda.spr_u2589__u215F_/* $VF was: spr▉⅟ */(aint, s, sprxija, aboolean8, aboolean9);
               k = aint[0];
               flag13 = aboolean8[0];
               flag12 = aboolean9[0];
               if (flag13 && k < s.length()) {
                  aint[0] = k;
                  boolean flag20 = flag7 && !sprsvda.spr_u252A__u2122_/* $VF was: spr┪™ */(aint, s, true, (boolean)j, aruntimeexception);
                  k = aint[0];
                  if (flag20) {
                     return false;
                  }
               }
            }

            if (flag && !flag14) {
               aint[0] = k;
               boolean flag24 = flag7 && k < s.length() && !sprsvda.spr_u252A__u2122_/* $VF was: spr┪™ */(aint, s, false, (boolean)j, aruntimeexception);
               k = aint[0];
               if (flag24) {
                  return false;
               }

               aint[0] = k;
               boolean[] aboolean16 = new boolean[1];
               boolean flag32 = true;
               aboolean16[0] = flag14;
               boolean[] aboolean10 = aboolean16;
               sprsvda.spr_u2534__u215F_/* $VF was: spr┴⅟ */(aint, s, sprxija, aboolean10);
               k = aint[0];
               if ((flag14 = aboolean10[0]) && k < s.length()) {
                  aint[0] = k;
                  boolean flag28 = flag7 && !sprsvda.spr_u252A__u2122_/* $VF was: spr┪™ */(aint, s, true, (boolean)j, aruntimeexception);
                  k = aint[0];
                  if (flag28) {
                     return false;
                  }

                  if (!flag13 && flag5) {
                     aint[0] = k;
                     boolean[] aboolean17 = new boolean[1];
                     flag32 = true;
                     aboolean17[0] = flag13;
                     boolean[] aboolean2 = aboolean17;
                     boolean[] aboolean18 = new boolean[1];
                     flag32 = true;
                     aboolean18[0] = flag12;
                     boolean[] aboolean3 = aboolean18;
                     sprsvda.spr_u2589__u215F_/* $VF was: spr▉⅟ */(aint, s, sprxija, aboolean2, aboolean3);
                     k = aint[0];
                     flag13 = aboolean2[0];
                     flag12 = aboolean3[0];
                  }
               }
            }

            aint[0] = k;
            boolean flag25 = flag7 && k < s.length() && !sprsvda.spr_u252A__u2122_/* $VF was: spr┪™ */(aint, s, false, (boolean)j, aruntimeexception);
            k = aint[0];
            if (flag25) {
               return false;
            }

            label561: {
               if (flag11) {
                  if (k >= s.length()) {
                     break label561;
                  }

                  char c1 = s.charAt(k);
                  k++;
                  if (c1 != ')') {
                     break label561;
                  }

                  aint[0] = k;
                  boolean flag27 = flag7 && k < s.length() && !sprsvda.spr_u252A__u2122_/* $VF was: spr┪™ */(aint, s, false, (boolean)j, aruntimeexception);
                  k = aint[0];
                  if (flag27) {
                     return false;
                  }
               }

               if (k < s.length() && s.charAt(k) != 0) {
                  if (!j) {
                     aruntimeexception[0] = sprsvda.spr_u2533__u215F_/* $VF was: spr┳⅟ */();
                  }

                  return false;
               }

               if (!flag12 && !flag1) {
                  BigInteger biginteger2;
                  if ((biginteger2 = BigInteger.valueOf(i1).negate()).compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0
                     || biginteger2.compareTo(BigInteger.valueOf(Long.MIN_VALUE)) < 0) {
                     if (!j) {
                        aruntimeexception[0] = new sprskia();
                     }

                     return false;
                  }

                  i1 = biginteger2.longValue();
               }

               if (l > 0) {
                  double d0;
                  if ((d0 = Math.pow(10.0, l) * i1) < -2.1474836E9F || d0 > 2.147483647E9) {
                     if (!j) {
                        aruntimeexception[0] = new sprskia(sprhxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("bvXbQ7@x[7XvFpQ7[e\u0014c[x\u0014dYvX{\u001a"));
                     }

                     return false;
                  }

                  i1 = (long)d0;
               }

               along[0] = i1;
               return true;
            }

            if (!j) {
               aruntimeexception[0] = sprsvda.spr_u2533__u215F_/* $VF was: spr┳⅟ */();
            }

            return false;
         }
      }
   }

   public static long spr_u251E__u2512_(java.lang.String arg0) {
      java.lang.Object recoveredValue0 = null;
      long recoveredValue1 = 0L;
      long[] recoveredValue2 = new long[1];
      recoveredValue2[0] = recoveredValue1;
      long[] recoveredValue3 = recoveredValue2;
      java.lang.RuntimeException[] recoveredValue4 = new java.lang.RuntimeException[1];
      ((java.lang.Object[])(recoveredValue4))[0] = recoveredValue0;
      java.lang.RuntimeException[] recoveredValue5 = recoveredValue4;
      boolean recoveredValue6 = com.spire.presentation.packages.sproqda.spr_u2154__u2159_((java.lang.String)(arg0), (boolean)(((0 & 1) != 0)), (long[])(recoveredValue3), (java.lang.RuntimeException[])(recoveredValue5));
      if ((recoveredValue6 ? 1 : 0) != 0) {
         int recoveredValue7 = 0;
         long recoveredValue8 = recoveredValue3[0];
         long recoveredValue9 = recoveredValue8;
         java.lang.RuntimeException recoveredValue10 = recoveredValue5[0];
         java.lang.RuntimeException recoveredValue11 = recoveredValue10;
         if (recoveredValue7 == 0) {
            return (long)(recoveredValue9);
         } else {
            throw recoveredValue11;
         }
      } else {
         int recoveredValue12 = 1;
         long recoveredValue13 = recoveredValue3[0];
         long recoveredValue14 = recoveredValue13;
         java.lang.RuntimeException recoveredValue15 = recoveredValue5[0];
         java.lang.RuntimeException recoveredValue16 = recoveredValue15;
         if (recoveredValue12 == 0) {
            return (long)(recoveredValue14);
         } else {
            throw recoveredValue16;
         }
      }
   }
}
