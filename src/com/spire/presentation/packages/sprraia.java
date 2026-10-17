package com.spire.presentation.packages;

@sprila
public final class sprraia {
   public static String spr_u201D_ = "";
   public static final char[] spr_u2031_;

   public static String spr_u252E__u222B__uFEFF__u2014_/* $VF was: spr┮∫﻿— */(Byte obyte, int i, int j, sprszca sprszca) {
      if (j < 0) {
         throw new sprawja("length");
      }

      if (i < 0) {
         throw new sprawja(sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000ff\ts2i\u001fb\u0003"));
      }

      if (obyte == null) {
         if (j > 0 || i > 0) {
            throw new sprkyja("value");
         } else if (sprszca == null) {
            throw new sprkyja("value");
         } else {
            return spr_u201D_;
         }
      } else {
         byte[] abyte1 = new byte[1];
         boolean flag = true;
         abyte1[0] = obyte;
         byte[] abyte = abyte1;
         if (i + j >= abyte.length) {
            throw new sprawja(sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("m~\u007fxjCpn{r"));
         } else {
            return new String(abyte, i, j);
         }
      }
   }

   public static String spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(String... astring) {
      if (astring == null) {
         return null;
      } else {
         return astring.length == 0 ? "" : spr_u2545__u21C6__uFEFF__u2014_/* $VF was: spr╅⇆﻿— */(astring).toString();
      }
   }

   public static String spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(String s, String s1) {
      if (s == null) {
         s = "";
      }

      if (s1 == null) {
         s1 = "";
      }

      return new StringBuilder().insert(0, s).append(s1).toString();
   }

   public static int spr_uFE3B__u222B__uFEFF__u2014_/* $VF was: spr︻∫﻿— */(String s, int i, String s1, int j, int k) {
      if (i <= s.length() && j <= s1.length() && i >= 0 && j >= 0 && k >= 0) {
         String s2 = s.substring(i, Math.min(i + k, s.length()));
         String s3 = s1.substring(j, Math.min(j + k, s1.length()));
         return s2.compareTo(s3);
      } else {
         throw new sprquha();
      }
   }

   public static String spr_u2522__u222B__uFEFF__u2014_/* $VF was: spr┢∫﻿— */(String s, int i, String s1) {
      if (s == null) {
         throw new sprdmia();
      } else if (s1 == null) {
         throw new sprkyja("value");
      } else if (i < 0 || i > s.length()) {
         throw new sprawja(
            sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000ff\ts2i\u001fb\u0003"),
            sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("]kpdq~>h{*poykjcho>kpn>gkyj*|o>f{ym*jb\u007fd>el*{{kkr*je>f{dy~v*ql>yjxwdy$")
         );
      } else if (s1.length() == 0) {
         return s;
      } else {
         return s.length() == 0 ? s1 : new StringBuilder(s).insert(i, s1).toString();
      }
   }

   public static int spr_u2533__u21C6__uFEFF__u2014_/* $VF was: spr┳⇆﻿— */(String s, char i) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return s.length() == 0 ? -1 : spr_u2524__u21C6__uFEFF__u2014_/* $VF was: spr┤⇆﻿— */(s, (char)i, s.length() - 1, s.length());
      }
   }

   public static boolean spr_u2551__u2540_/* $VF was: spr║╀ */(String s) {
      return s == null || s.length() == 0;
   }

   public static String spr_u222C__u222B__uFEFF__u2014_/* $VF was: spr∬∫﻿— */(String s, int i) {
      if (s == null) {
         s = "";
      }

      return new StringBuilder().insert(0, s).append(i).toString();
   }

   public static String spr_u2578__u21C6__uFEFF__u2014_/* $VF was: spr╸⇆﻿— */(String s, Object object) {
      if (s == null) {
         s = "";
      }

      return new StringBuilder().insert(0, s).append(object).toString();
   }

   public static String spr_u232B__u222B__uFEFF__u2014_/* $VF was: spr⌫∫﻿— */(String s, String[] astring, int i, int j) {
      if (astring == null) {
         throw new sprkyja("value");
      }

      if (i < 0) {
         throw new sprawja(sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000ff\ts2i\u001fb\u0003"), sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("6>:"));
      }

      if (j < 0) {
         throw new sprawja("count", sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("G'K"));
      }

      if (i > astring.length - j) {
         throw new sprawja(
            sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("m~\u007fxjCpn{r"),
            sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bs\u001au\u000fN\u0015c\u001e\u007f[,[d\u0014r\u0015s[9[q\u001ak\u000ebUk\u001ei\u001cs\u0013")
         );
      }

      if (i == astring.length) {
         return spr_u201D_;
      }

      if (s == null) {
         s = spr_u201D_;
      }

      String s1 = spr_u201D_;
      boolean flag = true;

      int k;
      for (int l = k = i; l < i + j; l = ++k) {
         String s2;
         if ((s2 = astring[k]) == null) {
            s2 = spr_u201D_;
         }

         if (flag) {
            flag = false;
            s1 = spr_u2156__u21C6__uFEFF__u2014_/* $VF was: spr⅖⇆﻿— */(astring[k]);
         } else {
            String[] astring1 = new String[3];
            boolean flag1 = true;
            astring1[0] = s1;
            astring1[1] = s;
            astring1[2] = s2;
            s1 = spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring1);
         }
      }

      return s1;
   }

   public static String spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(String s, int i, int j) {
      if (s == null) {
         throw new sprdmia();
      } else if (j < 0) {
         throw new sprawja("length", sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u007fdpej*|o>d{m\u007f~w|{$"));
      } else if (i < 0) {
         throw new sprawja(sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000ff\ts2i\u001fb\u0003"), sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u007fdpej*|o>d{m\u007f~w|{$"));
      } else if (i > s.length()) {
         throw new sprawja(
            sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000ff\ts2i\u001fb\u0003"), sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u007fdpej*{r}o{n>f{dy~v*ql>yjxwdy$")
         );
      } else if (i > s.length() - j) {
         throw new sprawja(
            "length",
            sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\bs\u001au\u000fN\u0015c\u001e\u007f[,[k\u001ei\u001cs\u0013'\u0018f\u0015i\u0014s[b\u0003d\u001eb\u001f'\u0017b\u0015`\u000fo[h\u001d'\bs\tn\u0015`U"
            )
         );
      } else {
         return i == 0 && j == s.length() ? s : s.substring(i, i + j);
      }
   }

   public static int spr_u00B6__u222B__uFEFF__u2014_/* $VF was: spr¶∫﻿— */(String s, String s1, int i) {
      if (s == null) {
         throw new sprdmia();
      }

      int j = i;
      if (i < s.length()) {
         j++;
      }

      return spr_u2538__u222B__uFEFF__u2014_/* $VF was: spr┸∫﻿— */(s, s1, i, j);
   }

   public static String spr_u222E__u222B__uFEFF__u2014_/* $VF was: spr∮∫﻿— */(String s) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return spr_u2550__u21C6__uFEFF__u2014_/* $VF was: spr═⇆﻿— */(s, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
      }
   }

   public static int spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(String s, char i) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return spr_u2538__u21C6__uFEFF__u2014_/* $VF was: spr┸⇆﻿— */(s, (char)i, 0);
      }
   }

   public static String spr_u251D__u222B__uFEFF__u2014_/* $VF was: spr┝∫﻿— */(String s, int i, char j) {
      if (s == null) {
         throw new sprdmia();
      }

      if (i < 0) {
         throw new sprawja(sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("jejkr]wnjb"), sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("G'K"));
      }

      if (s == null) {
         return null;
      }

      int k;
      return (k = i - s.length()) <= 0 ? s : spr_u2557__u21C6__uFEFF__u2014_/* $VF was: spr╗⇆﻿— */(k, (char)j).concat(s);
   }

   public static String[] spr_u2554__u222B__uFEFF__u2014_/* $VF was: spr╔∫﻿— */(String s, String[] astring, int i, int j) {
      if (s == null) {
         throw new sprdmia();
      }

      if (i < 0) {
         throw new sprawja("count", sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("Iq\u007fp~>i\u007fdpej*|o>f{ym*jb\u007fd>p{xq$"));
      }

      if (j != 0 && j != 1) {
         Object[] aobject = new Object[3];
         boolean flag7 = true;
         aobject[0] = sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0017k\u001e`\u001ak[b\u0015r\u0016'\rf\u0017r\u001e=[");
         aobject[1] = j;
         aobject[2] = ".";
         throw new sprquha(spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject));
      }

      if (i <= 1) {
         if (i == 0) {
            String[] astring5 = new String[0];
            boolean flag4 = true;
            return astring5;
         } else {
            String[] astring4 = new String[1];
            boolean flag3 = true;
            astring4[0] = s;
            return astring4;
         }
      } else {
         boolean flag = (j & 1) != 0;
         if (astring == null || astring.length == 0) {
            return spr_u232D__u222B__uFEFF__u2014_/* $VF was: spr⌭∫﻿— */(s, null, i, flag);
         }

         if (s.length() == 0 && flag) {
            String[] astring3 = new String[0];
            boolean flag2 = true;
            return astring3;
         }

         sprvrx sprvrx = new sprvrx();
         int k = 0;
         int l = 0;
         int j2 = k;

         while (true) {
            if (j2 >= s.length()) {
               j2 = l;
               break;
            }

            int i1 = -1;
            int j1 = Integer.MAX_VALUE;

            int k1;
            for (int i2 = k1 = 0; i2 < astring.length; i2 = ++k1) {
               String s1;
               int l1;
               if ((s1 = astring[k1]) != null && s1.length() != 0 && (l1 = spr_u2504__u222B__uFEFF__u2014_/* $VF was: spr┄∫﻿— */(s, s1, k, s.length() - k, (short)4)) >= 0 && l1 < j1) {
                  i1 = k1;
                  j1 = l1;
               }
            }

            if (i1 == -1) {
               j2 = l;
               break;
            }

            if (j1 != k || !flag) {
               if (sprvrx.size() == i - 1) {
                  j2 = l;
                  break;
               }

               sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, k, j1 - k));
            }

            String s2 = astring[i1];
            l++;
            k = j1 + s2.length();
            j2 = k;
         }

         if (j2 == 0) {
            String[] astring2 = new String[1];
            boolean flag1 = true;
            astring2[0] = s;
            return astring2;
         }

         if (flag && l != 0 && k == s.length() && sprvrx.size() == 0) {
            String[] astring1 = new String[0];
            boolean flag5 = true;
            return astring1;
         }

         if (!flag || k != s.length()) {
            sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s, k));
         }

         String[] astring6 = new String[0];
         boolean flag6 = true;
         return (String[])sprvrx.toArray(astring6);
      }
   }

   public static String[] spr_u2511__u222B__uFEFF__u2014_/* $VF was: spr┑∫﻿— */(String s, char[] achar, int i, int j) {
      if (s == null) {
         throw new sprdmia();
      }

      if (i < 0) {
         throw new sprawja("count", sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("Iq\u007fp~>i\u007fdpej*|o>f{ym*jb\u007fd>p{xq$"));
      }

      if (j != 0 && j != 1) {
         Object[] aobject = new Object[3];
         boolean flag3 = true;
         aobject[0] = sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0017k\u001e`\u001ak[b\u0015r\u0016'\rf\u0017r\u001e=[");
         aobject[1] = j;
         aobject[2] = ".";
         throw new sprquha(spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject));
      }

      if (s.length() == 0 && (j & 1) != 0) {
         String[] astring1 = new String[0];
         boolean flag1 = true;
         return astring1;
      }

      if (i <= 1) {
         if (i == 0) {
            String[] astring = new String[0];
            boolean flag = true;
            return astring;
         } else {
            String[] astring2 = new String[1];
            boolean flag2 = true;
            astring2[0] = s;
            return astring2;
         }
      } else {
         return spr_u232D__u222B__uFEFF__u2014_/* $VF was: spr⌭∫﻿— */(s, achar, i, j != 0);
      }
   }

   public static int spr_u2533__u222B__uFEFF__u2014_/* $VF was: spr┳∫﻿— */(String s, char i, int j) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return spr_u2524__u21C6__uFEFF__u2014_/* $VF was: spr┤⇆﻿— */(s, (char)i, j, j + 1);
      }
   }

   public static int spr_u2538__u222B__uFEFF__u2014_/* $VF was: spr┸∫﻿— */(String s, String s1, int i, int j) {
      if (s == null) {
         throw new sprdmia();
      }

      if (s1 == null) {
         throw new sprkyja("value");
      }

      if (s.length() == 0) {
         return s1.length() == 0 ? 0 : -1;
      }

      if (i < -1 || i > s.length()) {
         throw new sprawja(
            sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("m~\u007fxjCpn{r"), sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */(";[7[{\u0007'E'\u000fo\u0012tUK\u001ei\u001cs\u0013")
         );
      }

      if (j >= 0 && j <= s.length()) {
         if (i - j + 1 < 0) {
            throw new sprawja(sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000ff\ts2i\u001fb\u0003'V'\u0018h\u000ei\u000f'P'J'G'K"));
         }

         if (s1.length() == 0) {
            return Math.min(s.length() - 1, i);
         }

         if (i == 0 && s.length() == 0) {
            return -1;
         }

         if (s.length() == 0 && s1.length() > 0) {
            return -1;
         }

         if (j == 0) {
            return -1;
         }

         if (i == s.length()) {
            i--;
         }

         return sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u2538__u222B__uFEFF__u2014_/* $VF was: spr┸∫﻿— */(s, s1, i, j);
      } else {
         throw new sprawja("count", sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"*.*bv>4>~vcm$Ropmjb"));
      }
   }

   public static boolean spr_uFE34__u222B__uFEFF__u2014_/* $VF was: spr︴∫﻿— */(String s, String s1, short i) {
      return s == s1 || s != null && s1 != null && spr_u2339__u222B__uFEFF__u2014_/* $VF was: spr⌹∫﻿— */(s, s1, (short)i) == 0;
   }

   public static int spr_u2588__u222B__uFEFF__u2014_/* $VF was: spr█∫﻿— */(String s, String s1, int i, int j, short k) {
      if (s == null) {
         throw new sprdmia();
      }

      if (s1 == null) {
         throw new sprkyja("value");
      }

      if (s.length() == 0) {
         return s1.length() == 0 ? 0 : -1;
      }

      if (k < 0 || k > 5) {
         throw new sprquha(sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("}esz\u007fxwyqdJsno"));
      }

      if (s1.length() == 0) {
         return Math.min(s.length() - 1, i);
      }

      if (i < 0 || i > s.length()) {
         throw new sprawja(sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000ff\ts2i\u001fb\u0003"));
      }

      if (j >= 0 && i >= j - 1) {
         switch (k) {
            case 0:

               return sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u2585__u232C__uFEFF__u2014_/* $VF was: spr▅⌬﻿— */(s, s1, i, j, 0L);
            case 1:
               return sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u2585__u232C__uFEFF__u2014_/* $VF was: spr▅⌬﻿— */(s, s1, i, j, 1L);
            case 2:
               return sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u2585__u232C__uFEFF__u2014_/* $VF was: spr▅⌬﻿— */(s, s1, i, j, 0L);
            case 3:
               return sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u2585__u232C__uFEFF__u2014_/* $VF was: spr▅⌬﻿— */(s, s1, i, j, 1L);
            case 4:
               return sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u2585__u232C__uFEFF__u2014_/* $VF was: spr▅⌬﻿— */(s, s1, i, j, 1073741824L);
            case 5:
               return sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u2585__u232C__uFEFF__u2014_/* $VF was: spr▅⌬﻿— */(s, s1, i, j, 268435456L);
            default:
               String s3 = sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("Wdhkrcz*hkr\u007f{*9q.w9*xel*M~lcpm]esz\u007fxwyqd");
               Object[] aobject = new Object[1];
               boolean flag = true;
               aobject[0] = Short.valueOf((short)k);
               String s2 = spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s3, aobject);
               throw new sprquha(s2, sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0014j\u000bf\tn\bh\u0015S\u0002w\u001e"));
         }
      } else {
         throw new sprawja("count");
      }
   }

   public static String spr_u25A1__u21C6__uFEFF__u2014_/* $VF was: spr□⇆﻿— */(String s, String[] astring) {
      if (astring == null) {
         throw new sprkyja("value");
      }

      if (s == null) {
         s = "";
      }

      StringBuilder stringbuilder = new StringBuilder();
      boolean flag = true;
      String[] astring1 = astring;
      int i = astring.length;

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         String s1 = astring1[j];
         String s2;
         if (flag) {
            flag = false;
            s2 = s1;
         } else {
            stringbuilder.append(s);
            s2 = s1;
         }

         if (s2 != null) {
            stringbuilder.append(s1);
         }
      }

      return stringbuilder.toString();
   }

   public static String spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(String s, char i) {
      if (s == null) {
         s = "";
      }

      return new StringBuilder().insert(0, s).append((char)i).toString();
   }

   public static String spr_u250E__u222B__uFEFF__u2014_/* $VF was: spr┎∫﻿— */(String s, char... achar) {
      if (s == null) {
         throw new sprdmia();
      }

      if (achar == null || achar.length == 0) {
         return spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
      }

      if (s.length() == 0) {
         return spr_u201D_;
      }

      int i = s.length();
      int j;
      int l = j = 0;

      while (l < i && spr_u257F__u222B__uFEFF__u2014_/* $VF was: spr╿∫﻿— */(achar, s.charAt(j))) {
         l = ++j;
      }

      for (int k = j; k < i && spr_u257F__u222B__uFEFF__u2014_/* $VF was: spr╿∫﻿— */(achar, s.charAt(i - 1)); i--) {
         k = j;
      }

      return j <= 0 && i >= s.length() ? s : s.substring(j, i);
   }

   public static String spr_u2550__u21C6__uFEFF__u2014_/* $VF was: spr═⇆﻿— */(String s, sprvfja sprvfja) {
      if (s == null) {
         throw new sprdmia();
      } else if (sprvfja == null) {
         throw new sprkyja("culture");
      } else {
         return s.toLowerCase(sprvfja.spr_u2522__u232C__uFEFF__u2014_/* $VF was: spr┢⌬﻿— */(sprvfja));
      }
   }

   public static int spr_u21C6__u222B__uFEFF__u2014_/* $VF was: spr⇆∫﻿— */(String s, String s1, sprvfja sprvfja, long i) {
      if (sprvfja == null) {
         throw new sprkyja("culture");
      } else {
         return sprvfja.spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u2554__u232C__uFEFF__u2014_/* $VF was: spr╔⌬﻿— */(s, s1, i);
      }
   }

   public static String spr_u2516__u21C6__uFEFF__u2014_/* $VF was: spr┖⇆﻿— */(String s) {
      if (s == null) {
         throw new sprkyja("str");
      }

      String s1 = new String(s).intern();
      return s != null && s.equals(s1) ? s1 : null;
   }

   public static String spr_u232E__u222B__uFEFF__u2014_/* $VF was: spr⌮∫﻿— */(String s, char... achar) {
      if (s == null) {
         throw new sprdmia();
      }

      if (s.length() == 0) {
         return spr_u201D_;
      }

      int i = s.length();
      byte b0 = 0;
      int j;
      if (achar != null && achar.length != 0) {
         for (byte b1 = b0; b1 < i && spr_u257F__u222B__uFEFF__u2014_/* $VF was: spr╿∫﻿— */(achar, s.charAt(i - 1)); i--) {
            b1 = b0;
         }

         j = i;
      } else {
         i = spr_u2021__u222B__uFEFF__u2014_/* $VF was: spr‡∫﻿— */(s, s.length() - 1, -1, -1);
         j = ++i;
      }

      return j < s.length() ? s.substring(b0, i) : s;
   }

   public static String spr_u258F__u222B__uFEFF__u2014_/* $VF was: spr▏∫﻿— */(Object object) {
      if (object == null) {
         return spr_u201D_;
      } else {
         return object.getClass() == byte.class ? spr_u258F__u222B__uFEFF__u2014_/* $VF was: spr▏∫﻿— */((Byte)object) : new String(object.toString());
      }
   }

   public static String spr_u203C__u222B__uFEFF__u2014_/* $VF was: spr‼∫﻿— */(char i, int j) {
      if (j < 0) {
         throw new sprawja("count");
      }

      if (j == 0) {
         return "";
      }

      char[] achar1 = new char[j];
      boolean flag = true;
      char[] achar = achar1;

      int k;
      for (int l = k = 0; l < j; l = k) {
         achar[k++] = (char)i;
      }

      return new String(achar);
   }

   public static String spr_u2155__u21C6__uFEFF__u2014_/* $VF was: spr⅕⇆﻿— */(String s) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return spr_u2550__u21C6__uFEFF__u2014_/* $VF was: spr═⇆﻿— */(s, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
      }
   }

   public static int spr_u2023__u222B__uFEFF__u2014_/* $VF was: spr‣∫﻿— */(String s, String s1, int i, short j) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return spr_u2504__u222B__uFEFF__u2014_/* $VF was: spr┄∫﻿— */(s, s1, i, s.length() - i, (short)j);
      }
   }

   public static String spr_u00A9__u222B__uFEFF__u2014_/* $VF was: spr©∫﻿— */(String s, int i) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return spr_u201C__u222B__uFEFF__u2014_/* $VF was: spr“∫﻿— */(s, i, ' ');
      }
   }

   public static String spr_u2527__u222B__uFEFF__u2014_/* $VF was: spr┧∫﻿— */(byte i) {
      byte[] abyte = new byte[1];
      boolean flag = true;
      abyte[0] = (byte)i;
      return new String(abyte);
   }

   public static int spr_u251B__u222B__uFEFF__u2014_/* $VF was: spr┛∫﻿— */(String s, char[] achar, int i, int j) {
      if (s == null) {
         throw new sprdmia();
      }

      if (achar == null) {
         throw new sprkyja();
      }

      if (s.length() == 0) {
         return -1;
      }

      if (i < 0 || i >= s.length()) {
         throw new sprawja(sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000ff\ts2i\u001fb\u0003"), sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"*.*bv>4>~vcm$Ropmjb"));
      }

      if (j >= 0 && j <= s.length()) {
         if (i - j + 1 < 0) {
            throw new sprawja(sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("m~\u007fxjCpn{r>'>iq\u007fp~>!>;>6>:"));
         }

         if (s.length() == 0) {
            return -1;
         }

         if (i > s.length() - 1) {
            i = s.length() - 1;
         }

         int k;
         int l;
         for (int j1 = k = i; j1 >= 0 && k > i - j; j1 = --k) {
            for (int i1 = l = 0; i1 < achar.length; i1 = ++l) {
               if (s.charAt(k) == achar[l]) {
                  return k;
               }
            }
         }

         return -1;
      } else {
         throw new sprawja("count", sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */(";[7[{\u0007'E'\u000fo\u0012tUK\u001ei\u001cs\u0013"));
      }
   }

   public static int spr_u2579__u21C6__uFEFF__u2014_/* $VF was: spr╹⇆﻿— */(String s, String s1, int i, int j) {
      if (s == null) {
         throw new sprdmia();
      }

      if (s1 == null) {
         throw new sprkyja("value");
      }

      if (i >= 0 && i <= s.length()) {
         if (j < 0 || i > s.length() - j) {
            throw new sprawja(
               "count",
               sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "8f\u0015i\u0014s[e\u001e'\u0015b\u001cf\u000fn\rbW'\u001ai\u001f'\bo\u0014r\u0017c[w\u0014n\u0015s[s\u0014'\u0017h\u0018f\u000fn\u0014i[n\u0015'\bs\tn\u0015`U"
               )
            );
         } else if (s1.length() == 0) {
            return i;
         } else if (i == 0 && s.length() == 0) {
            return -1;
         } else {
            return j == 0 ? -1 : sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u2579__u21C6__uFEFF__u2014_/* $VF was: spr╹⇆﻿— */(s, s1, i, j);
         }
      } else {
         throw new sprawja(
            sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000ff\ts2i\u001fb\u0003"),
            sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u007fdpej*|o>d{m\u007f~w|{&>kpn>yvekfz*pej*{r}o{n>f{dy~v*ql>yjxwdy$")
         );
      }
   }

   public static String spr_u258A__u222B__uFEFF__u2014_/* $VF was: spr▊∫﻿— */(byte i, int j, int k) {
      byte[] abyte1 = new byte[1];
      boolean flag = true;
      abyte1[0] = (byte)i;
      byte[] abyte = abyte1;
      if (k < 0) {
         throw new sprawja("length");
      } else if (j < 0) {
         throw new sprawja(sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("m~\u007fxjCpn{r"));
      } else if (j + k >= abyte.length) {
         throw new sprawja(sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000ff\ts2i\u001fb\u0003"));
      } else {
         return new String(abyte, j, k);
      }
   }

   public static char spr_u233E__u222B__uFEFF__u2014_/* $VF was: spr⌾∫﻿— */(String s, int i) {
      if (s == null) {
         throw new sprkyja("str");
      } else if (i >= 0 && i < s.length()) {
         return s.charAt(i);
      } else {
         throw new sprdeja();
      }
   }

   public static String spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(String s, Object... aobject) {
      if (s == null) {
         throw new sprkyja("format");
      } else if (aobject == null) {
         throw new sprkyja(sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fxyy"));
      } else {
         return spr_u252E__u21C6__uFEFF__u2014_/* $VF was: spr┮⇆﻿— */((sprcta)null, s, aobject);
      }
   }

   public static int spr_u2581__u222B__uFEFF__u2014_/* $VF was: spr▁∫﻿— */(String s, String s1, int i) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return spr_u2579__u21C6__uFEFF__u2014_/* $VF was: spr╹⇆﻿— */(s, s1, i, s.length() - i);
      }
   }

   public static int spr_u2504__u222B__uFEFF__u2014_/* $VF was: spr┄∫﻿— */(String s, String s1, int i, int j, short k) {
      if (s == null) {
         throw new sprdmia();
      }

      switch (k) {
         case 0:

            return sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u322F__u20E0__u232B__uFEFF__u2014_/* $VF was: spr㈯⃠⌫﻿— */(s, s1, i, j, 0L);
         case 1:
            return sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u322F__u20E0__u232B__uFEFF__u2014_/* $VF was: spr㈯⃠⌫﻿— */(s, s1, i, j, 1L);
         case 2:
            return sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u322F__u20E0__u232B__uFEFF__u2014_/* $VF was: spr㈯⃠⌫﻿— */(s, s1, i, j, 0L);
         case 3:
            return sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u322F__u20E0__u232B__uFEFF__u2014_/* $VF was: spr㈯⃠⌫﻿— */(s, s1, i, j, 1L);
         case 4:
            return sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u322F__u20E0__u232B__uFEFF__u2014_/* $VF was: spr㈯⃠⌫﻿— */(s, s1, i, j, 1073741824L);
         case 5:
            return sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u322F__u20E0__u232B__uFEFF__u2014_/* $VF was: spr㈯⃠⌫﻿— */(s, s1, i, j, 268435456L);
         default:
            String s3 = sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("Wdhkrcz*hkr\u007f{*9q.w9*xel*M~lcpm]esz\u007fxwyqd");
            Object[] aobject = new Object[1];
            boolean flag = true;
            aobject[0] = Short.valueOf((short)k);
            String s2 = spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s3, aobject);
            throw new sprquha(s2, sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0014j\u000bf\tn\bh\u0015S\u0002w\u001e"));
      }
   }

   public static int spr_u2046__u222B__uFEFF__u2014_/* $VF was: spr⁆∫﻿— */(String s, char[] achar, int i, int j) {
      if (s == null) {
         throw new sprdmia();
      }

      if (achar == null) {
         throw new sprkyja();
      }

      if (i >= 0 && i <= s.length()) {
         if (j >= 0 && i <= s.length() - j) {
            int k;
            int l = (k = i + j) - 1;
            int i1;
            int j1 = (i1 = achar.length) - 1;

            int k1;
            for (int j2 = k1 = i; j2 < k; j2 = ++k1) {
               char c0 = s.charAt(k1);

               int l1;
               for (int i2 = l1 = 0; i2 < i1; i2 = ++l1) {
                  if (achar[l1] == c0) {
                     if (k1 >= l || l1 >= j1 || !Character.isHighSurrogate(c0)) {
                        return k1;
                     }

                     if (achar[l1 + 1] == s.charAt(k1 + 1)) {
                        return k1;
                     }
                  }
               }
            }

            return -1;
         } else {
            throw new sprawja(
               "count",
               sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("]ekdj*}kpdq~>h{*poykjcho2*\u007fdz*m~\u007fxjCpn{r>!>iq\u007fp~>gkyj*|o>f{ym*jb\u007fd>f{dy~v*ql>~vo>yjxwdy$")
            );
         }
      } else {
         throw new sprawja();
      }
   }

   public static String[] spr_u224C__u201D_/* $VF was: spr≌” */(String s, char i) {
      if (s == null) {
         throw new sprdmia();
      }

      int[] aint1 = new int[s.length()];
      boolean flag = true;
      int[] aint = aint1;
      int j = 0;

      int k;
      for (int l1 = k = 0; l1 < s.length(); l1 = ++k) {
         if (s.charAt(k) == i) {
            aint[j++] = k;
         }
      }

      String[] astring1 = new String[j + 1];
      flag = true;
      String[] astring = astring1;
      if (j == 0) {
         astring[0] = s;
         return astring;
      }

      int l = 0;
      int i1 = 0;

      int j1;
      for (int i2 = j1 = 0; i2 < j; i2 = j1) {
         int k1 = aint[j1];
         astring[l++] = s.substring(i1, k1);
         j1++;
         i1 = k1 + 1;
      }

      astring[l] = s.substring(i1, s.length());
      return astring;
   }

   public static boolean spr_u25A8__u21C6__uFEFF__u2014_/* $VF was: spr▨⇆﻿— */(String s, String s1, short i) {
      if (s == null) {
         throw new sprdmia();
      }

      if (s1 == null) {
         throw new sprkyja("value");
      }

      switch (i) {
         case 0:

            return sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u252D__u232C__uFEFF__u2014_/* $VF was: spr┭⌬﻿— */(s, s1, 0L);
         case 1:
            return sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u252D__u232C__uFEFF__u2014_/* $VF was: spr┭⌬﻿— */(s, s1, 1L);
         case 2:
            return sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u252D__u232C__uFEFF__u2014_/* $VF was: spr┭⌬﻿— */(s, s1, 0L);
         case 3:
            return sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u252D__u232C__uFEFF__u2014_/* $VF was: spr┭⌬﻿— */(s, s1, 1L);
         case 4:
            return sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u252D__u232C__uFEFF__u2014_/* $VF was: spr┭⌬﻿— */(s, s1, 1073741824L);
         case 5:
            return sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u252D__u232C__uFEFF__u2014_/* $VF was: spr┭⌬﻿— */(s, s1, 268435456L);
         default:
            String s2 = sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "N\u0015q\u001ak\u0012c[q\u001ak\u000eb[ \u00007\u0006 [a\u0014u[T\u000fu\u0012i\u001cD\u0014j\u000bf\tn\bh\u0015"
            );
            Object[] aobject = new Object[1];
            boolean flag = true;
            aobject[0] = Short.valueOf((short)i);
            throw new sprquha(spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s2, aobject), sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("}esz\u007fxwyqdJsno"));
      }
   }

   public static int spr_u2339__u222B__uFEFF__u2014_/* $VF was: spr⌹∫﻿— */(String s, String s1, short i) {
      switch (i) {
         case 0:

            return spr_u322D__u20DF__u21C6__uFEFF__u2014_/* $VF was: spr㈭⃟⇆﻿— */(s, s1, false, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
         case 1:
            return spr_u322D__u20DF__u21C6__uFEFF__u2014_/* $VF was: spr㈭⃟⇆﻿— */(s, s1, true, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
         case 2:
            return spr_u322D__u20DF__u21C6__uFEFF__u2014_/* $VF was: spr㈭⃟⇆﻿— */(s, s1, false, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         case 3:
            return spr_u322D__u20DF__u21C6__uFEFF__u2014_/* $VF was: spr㈭⃟⇆﻿— */(s, s1, true, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         case 4:
            return spr_u2589__u222B__uFEFF__u2014_/* $VF was: spr▉∫﻿— */(s, s1);
         case 5:
            return spr_u2520__u222B__uFEFF__u2014_/* $VF was: spr┠∫﻿— */(s, s1);
         default:
            String s3 = sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "N\u0015q\u001ak\u0012c[q\u001ak\u000eb[ \u00007\u0006 [a\u0014u[T\u000fu\u0012i\u001cD\u0014j\u000bf\tn\bh\u0015"
            );
            Object[] aobject = new Object[1];
            boolean flag = true;
            aobject[0] = Short.valueOf((short)i);
            String s2 = spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s3, aobject);
            throw new sprquha(
               new StringBuilder()
                  .insert(0, s2)
                  .append(sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\u0000Nklksojol*pkso$*"))
                  .append(sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0014j\u000bf\tn\bh\u0015S\u0002w\u001e"))
                  .toString()
            );
      }
   }

   public static String[] spr_u2581__u21C6__uFEFF__u2014_/* $VF was: spr▁⇆﻿— */(String s) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(s, null);
      }
   }

   public static int spr_u222D__u222B__uFEFF__u2014_/* $VF was: spr∭∫﻿— */(String s, int i, String s1, int j, int k, sprvfja sprvfja, long l) {
      if (sprvfja == null) {
         throw new sprkyja("culture");
      }

      int i1 = k;
      int j1 = k;
      if (k > s.length() - i) {
         i1 = s.length() - i;
      }

      if (k > s1.length() - j) {
         j1 = s1.length() - j;
      }

      return sprvfja.spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u2584__u232B__uFEFF__u2014_/* $VF was: spr▄⌫﻿— */(s, i, i1, s1, j, j1, l);
   }

   public static String spr_u232C__u222B__uFEFF__u2014_/* $VF was: spr⌬∫﻿— */(String s) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return spr_u2019__u222B__uFEFF__u2014_/* $VF was: spr’∫﻿— */(s, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
      }
   }

   public static String spr_u2159__u21C6__uFEFF__u2014_/* $VF was: spr⅙⇆﻿— */(char[] achar) {
      return achar == null ? spr_u201D_ : new String(achar);
   }

   public static boolean spr_u2555__u21C6__uFEFF__u2014_/* $VF was: spr╕⇆﻿— */(String s, String s1, boolean i, sprvfja sprvfja) {
      if (s == null) {
         throw new sprdmia();
      }

      if (s1 == null) {
         throw new sprkyja("value");
      }

      if (sprvfja == null) {
         sprvfja = sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */();
      }

      return sprvfja.spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u252D__u232C__uFEFF__u2014_/* $VF was: spr┭⌬﻿— */(s, s1, i ? 1L : 0L);
   }

   public static int spr_u2589__u222B__uFEFF__u2014_/* $VF was: spr▉∫﻿— */(String s, String s1) {
      if (s == null && s1 == null) {
         return 0;
      } else {
         return s1 == null ? 1 : s.compareTo(s1);
      }
   }

   public static char[] spr_u2553__u21C6__uFEFF__u2014_/* $VF was: spr╓⇆﻿— */(String s) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return spr_u254B__u21C6__uFEFF__u2014_/* $VF was: spr╋⇆﻿— */(s, 0, s.length());
      }
   }

   public static int spr_u257A__u21C6__uFEFF__u2014_/* $VF was: spr╺⇆﻿— */(String s, String s1, short i) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return spr_u2504__u222B__uFEFF__u2014_/* $VF was: spr┄∫﻿— */(s, s1, 0, s.length(), (short)i);
      }
   }

   public static char[] spr_u254B__u21C6__uFEFF__u2014_/* $VF was: spr╋⇆﻿— */(String s, int i, int j) {
      if (s == null) {
         throw new sprdmia();
      }

      if (i < 0) {
         throw new sprawja(sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("m~\u007fxjCpn{r"), sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("G'K"));
      }

      if (j < 0) {
         throw new sprawja("length", sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("6>:"));
      }

      if (i > s.length() - j) {
         throw new sprawja(
            sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000ff\ts2i\u001fb\u0003"),
            sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u007fm~>h{*yx{kjol*jb\u007fd>~vo>f{dy~v*ql>~vo>yjxwdy$")
         );
      }

      char[] achar1 = new char[j];
      boolean flag = true;
      char[] achar = achar1;
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(s.toCharArray()), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(achar), 0, j);
      return achar;
   }

   public static String spr_u2584__u222B__uFEFF__u2014_/* $VF was: spr▄∫﻿— */(String s, StringBuilder stringbuilder) {
      if (s == null) {
         s = "";
      }

      return new StringBuilder().insert(0, s).append(stringbuilder).toString();
   }

   public static int spr_u2524__u21C6__uFEFF__u2014_/* $VF was: spr┤⇆﻿— */(String s, char i, int j, int k) {
      if (s == null) {
         throw new sprdmia();
      }

      if (s.length() == 0) {
         return -1;
      }

      if (j < 0 || j >= s.length()) {
         throw new sprawja(sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000ff\ts2i\u001fb\u0003"), sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("6>:>vb* 7>~vcm$Ropmjb"));
      }

      if (k >= 0 && k <= s.length()) {
         if (j - k + 1 < 0) {
            throw new sprawja(sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("m~\u007fxjCpn{r>'>iq\u007fp~>!>;>6>:"));
         }

         int l = j - k + 1;
         int i1 = j + 1;
         int j1;
         int k1;
         return (j1 = s.substring(l, i1).lastIndexOf(i, k - 1)) >= 0 ? (k1 = j1 + l) : j1;
      } else {
         throw new sprawja("count", sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */(";[7[{\u0007'E'\u000fo\u0012tUK\u001ei\u001cs\u0013"));
      }
   }

   public static String spr_u257F__u21C6__uFEFF__u2014_/* $VF was: spr╿⇆﻿— */(String s, char... achar) {
      if (s == null) {
         throw new sprdmia();
      }

      if (s.length() == 0) {
         return spr_u201D_;
      }

      int i = s.length();
      int j = 0;
      int k;
      if (achar != null && achar.length != 0) {
         k = j;

         while (k < i && spr_u257F__u222B__uFEFF__u2014_/* $VF was: spr╿∫﻿— */(achar, s.charAt(j))) {
            k = ++j;
         }

         k = j;
      } else {
         k = j = spr_u2021__u222B__uFEFF__u2014_/* $VF was: spr‡∫﻿— */(s, 0, s.length(), 1);
      }

      return k > 0 ? s.substring(j) : s;
   }

   public static int spr_u252B__u21C6__uFEFF__u2014_/* $VF was: spr┫⇆﻿— */(String s, char i, int j, int k) {
      if (s == null) {
         throw new sprdmia();
      } else if (j < 0 || j > s.length()) {
         throw new sprawja(
            sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000ff\ts2i\u001fb\u0003"),
            sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u007fdpej*|o>d{m\u007f~w|{*\u007fdz*s\u007fm~>h{6>:")
         );
      } else if (k < 0) {
         throw new sprawja("count", sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("G'K"));
      } else if (j > s.length() - k) {
         throw new sprawja("count", sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("m~\u007fxjCpn{r>!>iq\u007fp~>4>~vcm$ropmjb"));
      } else if ((j != 0 || s.length() != 0) && j != s.length() && k != 0) {
         int l;
         return (l = s.indexOf(i, j)) >= j + k ? -1 : l;
      } else {
         return -1;
      }
   }

   public static String spr_u00A7__u222B__uFEFF__u2014_/* $VF was: spr§∫﻿— */(String s, int i, int j) {
      if (s == null) {
         throw new sprdmia();
      } else if (i < 0) {
         throw new sprawja(sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000ff\ts2i\u001fb\u0003"), sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u007fdpej*|o>d{m\u007f~w|{$"));
      } else if (j < 0) {
         throw new sprawja("count", sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("8f\u0015i\u0014s[e\u001e'\u0015b\u001cf\u000fn\rbU"));
      } else if (i > s.length() - j) {
         throw new sprawja("count", sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("m~\u007fxjCpn{r>!>iq\u007fp~>4>~vcm$ropmjb"));
      } else {
         return new StringBuilder(s).delete(i, i + j).toString();
      }
   }

   public static String spr_u2551__u21C6__uFEFF__u2014_/* $VF was: spr║⇆﻿— */(String s, char i, char j) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return s.replace((char)i, (char)j);
      }
   }

   public static boolean spr_u222B__u222B__uFEFF__u2014_/* $VF was: spr∫∫﻿— */(String s, Object object) {
      return s == object || s != null && s.equals(object);
   }

   public static void spr_u2013__u222B__uFEFF__u2014_/* $VF was: spr–∫﻿— */(String s, int i, char[] achar, int j, int k) {
      if (s == null) {
         throw new sprdmia();
      }

      if (achar == null) {
         throw new sprkyja("destination");
      }

      if (i < 0) {
         throw new sprawja(sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bh\u000eu\u0018b2i\u001fb\u0003"), sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("]kpdq~>h{*poykjcho"));
      }

      if (j < 0) {
         throw new sprawja(
            sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u001et\u000fn\u0015f\u000fn\u0014i2i\u001fb\u0003"),
            sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u007fdpej*|o>d{m\u007f~w|{$")
         );
      }

      if (k < 0) {
         throw new sprawja("count", sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("8f\u0015i\u0014s[e\u001e'\u0015b\u001cf\u000fn\rbU"));
      }

      if (i > s.length() - k) {
         throw new sprawja(
            sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("yq\u007fli{Cpn{r"),
            sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u0014r\td\u001eN\u0015c\u001e\u007f[,[d\u0014r\u0015s[9[K\u001ei\u001cs\u0013")
         );
      }

      if (j > achar.length - k) {
         throw new sprawja(
            sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("zom~wd\u007f~wepCpn{r"),
            sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001fb\bs\u0012i\u001as\u0012h\u0015N\u0015c\u001e\u007f[,[d\u0014r\u0015s[9[c\u001et\u000fn\u0015f\u000fn\u0014iUK\u001ei\u001cs\u0013"
            )
         );
      }

      s.getChars(i, i + k, achar, j);
   }

   public static int spr_u3020__u21C6__uFEFF__u2014_/* $VF was: spr〠⇆﻿— */(String s, char[] achar) {
      if (s == null) {
         throw new sprdmia();
      }

      if (achar == null) {
         throw new sprkyja();
      }

      if (s.length() == 0) {
         return -1;
      }

      int i;
      int j;
      for (int l = i = s.length() - 1; l >= 0; l = --i) {
         for (int k = j = 0; k < achar.length; k = ++j) {
            if (s.charAt(i) == achar[j]) {
               return i;
            }
         }
      }

      return -1;
   }

   public static String spr_u2509__u222B__uFEFF__u2014_/* $VF was: spr┉∫﻿— */(String s) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return spr_u257F__u21C6__uFEFF__u2014_/* $VF was: spr╿⇆﻿— */(s, spr_u2031_);
      }
   }

   public static boolean spr_u2476__u222B__uFEFF__u2014_/* $VF was: spr⑶∫﻿— */(String s, String s1, short i) {
      if (s == null) {
         throw new sprdmia();
      }

      if (s1 == null) {
         throw new sprkyja("value");
      }

      switch (i) {
         case 0:

            return sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u2046__u232C__uFEFF__u2014_/* $VF was: spr⁆⌬﻿— */(s, s1, 0L);
         case 1:
            return sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u2046__u232C__uFEFF__u2014_/* $VF was: spr⁆⌬﻿— */(s, s1, 1L);
         case 2:
            return sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u2046__u232C__uFEFF__u2014_/* $VF was: spr⁆⌬﻿— */(s, s1, 0L);
         case 3:
            return sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u2046__u232C__uFEFF__u2014_/* $VF was: spr⁆⌬﻿— */(s, s1, 1L);
         case 4:
            return sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u2046__u232C__uFEFF__u2014_/* $VF was: spr⁆⌬﻿— */(s, s1, 1073741824L);
         case 5:
            return sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u2046__u232C__uFEFF__u2014_/* $VF was: spr⁆⌬﻿— */(s, s1, 268435456L);
         default:
            String s3 = sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("Wdhkrcz*hkr\u007f{*9q.w9*xel*M~lcpm]esz\u007fxwyqd");
            Object[] aobject = new Object[1];
            boolean flag = true;
            aobject[0] = Short.valueOf((short)i);
            String s2 = spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s3, aobject);
            throw new sprquha(s2, sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0014j\u000bf\tn\bh\u0015S\u0002w\u001e"));
      }
   }

   public static int spr_u2120__u21C6__uFEFF__u2014_/* $VF was: spr℠⇆﻿— */(String s, int i, String s1, int j, int k, boolean l, sprvfja sprvfja) {
      if (sprvfja == null) {
         throw new sprkyja("culture");
      }

      if (k == 0) {
         return 0;
      }

      if (s == null) {
         return s1 == null ? 0 : -1;
      }

      if (s1 == null) {
         return 1;
      }

      if (i <= s.length() && j <= s1.length() && i >= 0 && j >= 0 && k >= 0) {
         long i1;
         int l1;
         if (l) {
            i1 = 1L;
            l1 = k;
         } else {
            i1 = 0L;
            l1 = k;
         }

         int j1 = l1;
         int k1 = k;
         if (k > s.length() - i) {
            j1 = s.length() - i;
         }

         if (k > s1.length() - j) {
            k1 = s1.length() - j;
         }

         return sprvfja.spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u2584__u232B__uFEFF__u2014_/* $VF was: spr▄⌫﻿— */(s, i, j1, s1, j, k1, i1);
      } else {
         throw new sprquha();
      }
   }

   public static String spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(Object... aobject) {
      if (aobject == null) {
         return null;
      } else {
         return aobject.length == 0 ? "" : spr_u2545__u21C6__uFEFF__u2014_/* $VF was: spr╅⇆﻿— */(spr_u2539__u21C6__uFEFF__u2014_/* $VF was: spr┹⇆﻿— */(aobject)).toString();
      }
   }

   public static int spr_u2516__u222B__uFEFF__u2014_/* $VF was: spr┖∫﻿— */(String s, char[] achar, int i) {
      if (s == null) {
         throw new sprdmia();
      } else if (achar == null) {
         throw new sprkyja();
      } else if (i < 0 || i > s.length()) {
         throw new sprawja();
      } else {
         return !spr_u2551__u2540_/* $VF was: spr║╀ */(s) && achar != null && achar.length != 0 && i <= s.length()
            ? spr_u2046__u222B__uFEFF__u2014_/* $VF was: spr⁆∫﻿— */(s, achar, i, s.length() - i)
            : -1;
      }
   }

   public static sprghha spr_u2534__u222B__uFEFF__u2014_/* $VF was: spr┴∫﻿— */(sprghha sprghha, sprcta sprcta, String s, Object... aobject) {
      if (sprcta == null) {
         sprcta = sprxija.spr_u2550__u232C__uFEFF__u2014_/* $VF was: spr═⌬﻿— */();
      }

      if (s == null) {
         throw new sprkyja("format");
      }

      if (aobject == null) {
         throw new sprkyja(sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fxyy"));
      }

      if (sprghha == null) {
         int j = 0;

         int i;
         for (int i2 = i = 0; i2 < aobject.length; i2 = i) {
            Object object;
            String s1 = (object = aobject[i]) instanceof String ? (String)object : null;
            if (s1 == null) {
               break;
            }

            i++;
            j += s1.length();
         }

         if (i == aobject.length) {
            sprghha = new sprghha(j + s.length());
         } else {
            sprghha = new sprghha();
         }
      }

      int i1 = 0;
      int j1 = 0;

      label96:
      while (true) {
         for (int l1 = i1; l1 < s.length(); l1 = i1) {
            char c1;
            char c2 = c1 = s.charAt(i1);
            i1++;
            if (c2 != '{') {
               if (c1 == '}' && i1 < s.length() && s.charAt(i1) == '}') {
                  sprghha.spr_u00AC__u21C7__uFEFF__u2014_/* $VF was: spr¬⇇﻿— */(s, j1, i1 - j1 - 1);
                  j1 = i1++;
                  continue label96;
               }

               if (c1 == '}') {
                  throw new sprrpha(sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("Cpzk~>yjxwdy*ikm*pej*wd>k>iqxlo}~>lqxskj$"));
               }
               continue label96;
            }

            sprghha.spr_u00AC__u21C7__uFEFF__u2014_/* $VF was: spr¬⇇﻿— */(s, j1, i1 - j1 - 1);
            if (s.charAt(i1) != '{') {
               int k1 = 0;
               int k = 0;
               boolean flag = false;
               String s2 = null;
               int[] aint3 = new int[1];
               boolean flag1 = true;
               aint3[0] = i1;
               int[] aint = aint3;
               int[] aint4 = new int[1];
               flag1 = true;
               aint4[0] = k1;
               int[] aint1 = aint4;
               int[] aint5 = new int[1];
               flag1 = true;
               aint5[0] = k;
               int[] aint2 = aint5;
               boolean[] aboolean1 = new boolean[1];
               flag1 = true;
               aboolean1[0] = flag;
               boolean[] aboolean = aboolean1;
               String[] astring1 = new String[1];
               flag1 = true;
               astring1[0] = s2;
               String[] astring = astring1;
               spr_u2544__u21C6__uFEFF__u2014_/* $VF was: spr╄⇆﻿— */(s, aint, aint1, aint2, aboolean, astring);
               i1 = aint[0];
               k1 = aint1[0];
               k = aint2[0];
               flag = aboolean[0];
               s2 = astring1[0];
               if (k1 >= aobject.length) {
                  throw new sprrpha(
                     sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "2i\u001fb\u0003'S}\u001eu\u0014'\u0019f\bb\u001f.[j\u000et\u000f'\u0019b[`\tb\u001as\u001eu[s\u0013f\u0015'\u0014u[b\nr\u001ak[s\u0014'\u0001b\th[f\u0015c[k\u001et\b'\u000fo\u001ai[s\u0013b[t\u0012}\u001e'\u0014a[s\u0013b[f\t`\u000ej\u001ei\u000f'\u0017n\bsU"
                     )
                  );
               }

               Object object1 = aobject[k1];
               sprwra sprwra = null;
               if (sprcta != null) {
                  sprwra = (sprwra)sprcta.spr_u2503__u201C_/* $VF was: spr┃“ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprwra.class));
               }

               String s3;
               if ((
                     object1 == null
                        ? (s3 = spr_u201D_)
                        : (
                           sprwra != null
                              ? (s3 = sprwra.spr_u2505__u201C_/* $VF was: spr┅“ */(s2, object1, sprcta))
                              : (
                                 spr_u2592__u222B__uFEFF__u2014_/* $VF was: spr▒∫﻿— */(object1)
                                    ? (s3 = sprxwda.spr_u258E__u215E_/* $VF was: spr▎⅞ */(object1, s2, sprcta))
                                    : (object1 instanceof sprlda ? (s3 = ((sprlda)object1).spr_u21A1__u00A7_/* $VF was: spr↡§ */(s2, sprcta)) : (s3 = object1.toString()))
                              )
                        )
                  )
                  == null) {
                  s3 = spr_u201D_;
               }

               if (k > s3.length()) {
                  char c0 = ' ';
                  int l = k - s3.length();
                  if (flag) {
                     sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(s3);
                     sprghha.spr_u2120__u2523_/* $VF was: spr℠┣ */(c0, l);
                  } else {
                     sprghha.spr_u2120__u2523_/* $VF was: spr℠┣ */(c0, l);
                     sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(s3);
                  }
               } else {
                  sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(s3);
               }

               j1 = i1;
               continue label96;
            }

            j1 = i1++;
         }

         if (j1 < s.length()) {
            sprghha.spr_u00AC__u21C7__uFEFF__u2014_/* $VF was: spr¬⇇﻿— */(s, j1, s.length() - j1);
         }

         return sprghha;
      }
   }

   public static String spr_u251E__u222B__uFEFF__u2014_/* $VF was: spr┞∫﻿— */(String s) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return spr_u2019__u222B__uFEFF__u2014_/* $VF was: spr’∫﻿— */(s, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
      }
   }

   public static int spr_u3004__u252B_/* $VF was: spr〄┫ */(String s, String s1) {
      return sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u2554__u232C__uFEFF__u2014_/* $VF was: spr╔⌬﻿— */(s, s1, 0L);
   }

   public static String spr_u3027__u21C6__uFEFF__u2014_/* $VF was: spr〧⇆﻿— */(char[] achar, int i, int j) {
      if (j < 0) {
         throw new sprawja("length");
      } else if (i < 0) {
         throw new sprawja(sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000ff\ts2i\u001fb\u0003"));
      } else if (achar == null) {
         throw new sprkyja("value");
      } else if ((long)i + j > achar.length) {
         throw new sprawja(sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("m~\u007fxjCpn{r"));
      } else {
         return new String(achar, i, j);
      }
   }

   public static String[] spr_u215C__u21C6__uFEFF__u2014_/* $VF was: spr⅜⇆﻿— */(String s, char[] achar, short i) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return spr_u2511__u222B__uFEFF__u2014_/* $VF was: spr┑∫﻿— */(s, achar, Integer.MAX_VALUE, i);
      }
   }

   public static String spr_u252A__u222B__uFEFF__u2014_/* $VF was: spr┪∫﻿— */(String s, int i) {
      if (s == null) {
         throw new sprdmia();
      } else if (i < 0) {
         throw new sprawja(
            sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000ff\ts2i\u001fb\u0003"), sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("M~\u007fxjCpn{r>i\u007fd>dq~>h{*romy>~vkp*dole")
         );
      } else if (i >= s.length()) {
         throw new sprawja(
            sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000ff\ts2i\u001fb\u0003"),
            sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("Yjkl~Wdzof*s\u007fm~>h{*romy>~vkp*jb{*ropmjb>ex*jb{*m~lcpm")
         );
      } else {
         return spr_u00A7__u222B__uFEFF__u2014_/* $VF was: spr§∫﻿— */(s, i, s.length() - i);
      }
   }

   public static int spr_u322D__u20DF__u21C6__uFEFF__u2014_/* $VF was: spr㈭⃟⇆﻿— */(String s, String s1, boolean i, sprvfja sprvfja) {
      if (sprvfja == null) {
         throw new sprkyja("culture");
      } else {
         return sprvfja.spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u2554__u232C__uFEFF__u2014_/* $VF was: spr╔⌬﻿— */(s, s1, i ? 1L : 0L);
      }
   }

   public static int spr_u2506__u222B__uFEFF__u2014_/* $VF was: spr┆∫﻿— */(String s, String s1, int i, short j) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return spr_u2588__u222B__uFEFF__u2014_/* $VF was: spr█∫﻿— */(s, s1, i, i + 1, (short)j);
      }
   }

   public static int spr_u251C__u21C6__uFEFF__u2014_/* $VF was: spr├⇆﻿— */(String s, char[] achar, int i) {
      if (s == null) {
         throw new sprdmia();
      }

      if (achar == null) {
         throw new sprkyja();
      }

      if (s.length() == 0) {
         return -1;
      }

      if (i >= 0 && i < s.length()) {
         if (s.length() == 0) {
            return -1;
         }

         if (i > s.length() - 1) {
            i = s.length() - 1;
         }

         int j;
         int k;
         for (int i1 = j = i; i1 >= 0; i1 = --j) {
            for (int l = k = 0; l < achar.length; l = ++k) {
               if (s.charAt(j) == achar[k]) {
                  return j;
               }
            }
         }

         return -1;
      } else {
         throw new sprawja(
            sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000ff\ts2i\u001fb\u0003"),
            sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u007fdpej*|o>d{m\u007f~w|{&>kpn>yvekfz*|o>f{ym*jb\u007fd>f{dy~v*ql>yjxwdy$")
         );
      }
   }

   public static String spr_u252E__u21C6__uFEFF__u2014_/* $VF was: spr┮⇆﻿— */(sprcta sprcta, String s, Object... aobject) {
      return spr_u2534__u222B__uFEFF__u2014_/* $VF was: spr┴∫﻿— */(null, sprcta, s, aobject).toString();
   }

   public static String spr_u224C__u222B__uFEFF__u2014_/* $VF was: spr≌∫﻿— */(String s, String s1, String s2) {
      if (s == null) {
         throw new sprdmia();
      }

      if (s1 == null) {
         throw new sprkyja(sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u0017c-f\u0017r\u001e"));
      }

      if (s1.length() == 0) {
         throw new sprquha(sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("ernHkr\u007f{*wy>~vo>oszjs>yjxwdy$"));
      }

      if (s.length() == 0) {
         return s;
      }

      if (s2 == null) {
         s2 = spr_u201D_;
      }

      return s.replace(s1, s2);
   }

   public static int spr_u222E__u2022__uFEFF__u2014_/* $VF was: spr∮•﻿— */(String s, String s1) {
      if (s == null) {
         throw new sprdmia();
      } else if (s1 == null) {
         throw new sprkyja("value");
      } else if (s1.length() == 0) {
         return 0;
      } else {
         return s.length() == 0
            ? -1
            : sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u322F__u20E0__u232B__uFEFF__u2014_/* $VF was: spr㈯⃠⌫﻿— */(s, s1, 0, s.length(), 1073741824L);
      }
   }

   public static int spr_u322C__u20DD__u21C6__uFEFF__u2014_/* $VF was: spr㈬⃝⇆﻿— */(String s, String s1, boolean i) {
      return sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u2554__u232C__uFEFF__u2014_/* $VF was: spr╔⌬﻿— */(s, s1, i ? 1L : 0L);
   }

   public static int spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(String s, char[] achar) {
      if (s == null) {
         throw new sprdmia();
      } else if (achar == null) {
         throw new sprkyja();
      } else {
         return s.length() == 0 ? -1 : spr_u2516__u222B__uFEFF__u2014_/* $VF was: spr┖∫﻿— */(s, achar, 0);
      }
   }

   public static String spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(String s) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return spr_u250E__u222B__uFEFF__u2014_/* $VF was: spr┎∫﻿— */(s, spr_u2031_);
      }
   }

   public static int spr_u253E__u21C6__uFEFF__u2014_/* $VF was: spr┾⇆﻿— */(String s, int i, String s1, int j, int k, boolean l) {
      return spr_u2120__u21C6__uFEFF__u2014_/* $VF was: spr℠⇆﻿— */(s, i, s1, j, k, (boolean)l, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static String[] spr_u25A9__u21C6__uFEFF__u2014_/* $VF was: spr▩⇆﻿— */(String s, char[] achar, int i) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return spr_u2511__u222B__uFEFF__u2014_/* $VF was: spr┑∫﻿— */(s, achar, i, 0);
      }
   }

   public static String[] spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(String s, char... achar) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return spr_u2511__u222B__uFEFF__u2014_/* $VF was: spr┑∫﻿— */(s, achar, Integer.MAX_VALUE, 0);
      }
   }

   public static String spr_u253B__u222B__uFEFF__u2014_/* $VF was: spr┻∫﻿— */(String s, int i) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return spr_u251D__u222B__uFEFF__u2014_/* $VF was: spr┝∫﻿— */(s, i, ' ');
      }
   }

   static {
      char[] achar = new char[25];
      boolean flag = true;
      achar[0] = '\t';
      achar[1] = '\n';
      achar[2] = 11;
      achar[3] = '\f';
      achar[4] = '\r';
      achar[5] = ' ';
      achar[6] = 133;
      achar[7] = 160;
      achar[8] = 5760;
      achar[9] = 8192;
      achar[10] = 8193;
      achar[11] = 8194;
      achar[12] = 8195;
      achar[13] = 8196;
      achar[14] = 8197;
      achar[15] = 8198;
      achar[16] = 8199;
      achar[17] = 8200;
      achar[18] = 8201;
      achar[19] = 8202;
      achar[20] = 8203;
      achar[21] = 8232;
      achar[22] = 8233;
      achar[23] = 12288;
      achar[24] = '\ufeff';
      spr_u2031_ = achar;
   }

   public static int spr_u2556__u21C6__uFEFF__u2014_/* $VF was: spr╖⇆﻿— */(String s, String s1, short i) {
      if (s == null) {
         throw new sprdmia();
      } else if (s.length() == 0) {
         return s1.length() == 0 ? 0 : -1;
      } else {
         return spr_u2588__u222B__uFEFF__u2014_/* $VF was: spr█∫﻿— */(s, s1, s.length() - 1, s.length(), (short)i);
      }
   }

   public static boolean spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(String s, String s1) {
      return s == s1 || s != null && s.equals(s1);
   }

   public static String spr_u2243__u222B__uFEFF__u2014_/* $VF was: spr≃∫﻿— */(String s) {
      throw new sprrdia();
   }

   public static String spr_u2156__u21C6__uFEFF__u2014_/* $VF was: spr⅖⇆﻿— */(String s) {
      if (s == null) {
         throw new sprkyja("str");
      }

      int i = s.length();
      return new String(s.toCharArray(), 0, i);
   }

   public static int spr_u322F__u20E0__u21C6__uFEFF__u2014_/* $VF was: spr㈯⃠⇆﻿— */(String s, int i, String s1, int j, int k, short l) {
      switch (l) {
         case 0:

            return spr_u2120__u21C6__uFEFF__u2014_/* $VF was: spr℠⇆﻿— */(s, i, s1, j, k, false, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
         case 1:
            return spr_u2120__u21C6__uFEFF__u2014_/* $VF was: spr℠⇆﻿— */(s, i, s1, j, k, true, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
         case 2:
            return spr_u2120__u21C6__uFEFF__u2014_/* $VF was: spr℠⇆﻿— */(s, i, s1, j, k, false, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         case 3:
            return spr_u2120__u21C6__uFEFF__u2014_/* $VF was: spr℠⇆﻿— */(s, i, s1, j, k, true, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         case 4:
            return spr_uFE3B__u222B__uFEFF__u2014_/* $VF was: spr︻∫﻿— */(s, i, s1, j, k);
         case 5:
            return spr_u2536__u21C6__uFEFF__u2014_/* $VF was: spr┶⇆﻿— */(s, i, s1, j, k);
         default:
            String s3 = sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "N\u0015q\u001ak\u0012c[q\u001ak\u000eb[ \u00007\u0006 [a\u0014u[T\u000fu\u0012i\u001cD\u0014j\u000bf\tn\bh\u0015"
            );
            Object[] aobject = new Object[1];
            boolean flag = true;
            aobject[0] = Short.valueOf((short)l);
            String s2 = spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s3, aobject);
            throw new sprquha(
               new StringBuilder()
                  .insert(0, s2)
                  .append(sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\u0000Nklksojol*pkso$*"))
                  .append(sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0014j\u000bf\tn\bh\u0015S\u0002w\u001e"))
                  .toString()
            );
      }
   }

   public static boolean spr_u2557__u222B__uFEFF__u2014_/* $VF was: spr╗∫﻿— */(String s, String s1, boolean i, sprvfja sprvfja) {
      if (s == null) {
         throw new sprdmia();
      }

      if (sprvfja == null) {
         sprvfja = sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */();
      }

      return sprvfja.spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u2046__u232C__uFEFF__u2014_/* $VF was: spr⁆⌬﻿— */(s, s1, i ? 1L : 0L);
   }

   public static String[] spr_u257D__u222B__uFEFF__u2014_/* $VF was: spr╽∫﻿— */(String s, String[] astring, int i) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return spr_u2554__u222B__uFEFF__u2014_/* $VF was: spr╔∫﻿— */(s, astring, Integer.MAX_VALUE, i);
      }
   }

   public static boolean spr_u2521__u21C6__uFEFF__u2014_/* $VF was: spr┡⇆﻿— */(String s, String s1) {
      if (s == null) {
         throw new sprdmia();
      } else if (s1 == null) {
         throw new sprkyja("value");
      } else {
         return sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u2046__u232C__uFEFF__u2014_/* $VF was: spr⁆⌬﻿— */(s, s1, 0L);
      }
   }

   public static String spr_u2019__u222B__uFEFF__u2014_/* $VF was: spr’∫﻿— */(String s, sprvfja sprvfja) {
      if (s == null) {
         throw new sprdmia();
      } else if (sprvfja == null) {
         throw new sprkyja("culture");
      } else {
         return s.toUpperCase(sprvfja.spr_u2522__u232C__uFEFF__u2014_/* $VF was: spr┢⌬﻿— */(sprvfja));
      }
   }

   public static String spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(String s, int i) {
      if (s == null) {
         throw new sprdmia();
      } else if (i == 0) {
         return s;
      } else if (i >= 0 && i <= s.length()) {
         return s.substring(i);
      } else {
         throw new sprawja(sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("m~\u007fxjCpn{r"));
      }
   }

   public static boolean spr_u2594__u21C6__uFEFF__u2014_/* $VF was: spr▔⇆﻿— */(String s, String s1) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return spr_u222E__u2022__uFEFF__u2014_/* $VF was: spr∮•﻿— */(s, s1) != -1;
      }
   }

   public static int spr_u251F__u21C6__uFEFF__u2014_/* $VF was: spr┟⇆﻿— */(String s, String s1) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return spr_u2538__u222B__uFEFF__u2014_/* $VF was: spr┸∫﻿— */(s, s1, s.length() - 1, s.length());
      }
   }

   public static int spr_u3028__u21C6__uFEFF__u2014_/* $VF was: spr〨⇆﻿— */(String s, int i, String s1, int j, int k) {
      return spr_u2120__u21C6__uFEFF__u2014_/* $VF was: spr℠⇆﻿— */(s, i, s1, j, k, false, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static String spr_u201C__u222B__uFEFF__u2014_/* $VF was: spr“∫﻿— */(String s, int i, char j) {
      if (s == null) {
         throw new sprdmia();
      }

      if (i < 0) {
         throw new sprawja(sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u0014s\u001ak,n\u001fs\u0013"), sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("6>:"));
      }

      if (s == null) {
         return null;
      }

      int k;
      return (k = i - s.length()) <= 0 ? s : s.concat(spr_u2557__u21C6__uFEFF__u2014_/* $VF was: spr╗⇆﻿— */(k, (char)j));
   }

   public static int spr_u2538__u21C6__uFEFF__u2014_/* $VF was: spr┸⇆﻿— */(String s, char i, int j) {
      if (s == null) {
         throw new sprdmia();
      } else if (j < 0) {
         throw new sprawja(sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000ff\ts2i\u001fb\u0003"), sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("6>:"));
      } else if (j > s.length()) {
         throw new sprawja(sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000ff\ts2i\u001fb\u0003"), sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("m~\u007fxjCpn{r>4>~vcm$ropmjb"));
      } else {
         return (j != 0 || s.length() != 0) && j != s.length() ? s.indexOf(i, j) : -1;
      }
   }

   public static String spr_u258C__u21C6__uFEFF__u2014_/* $VF was: spr▌⇆﻿— */(String s) {
      if (s == null) {
         throw new sprkyja("str");
      } else {
         return s.intern();
      }
   }

   public static boolean spr_u2586__u21C6__uFEFF__u2014_/* $VF was: spr▆⇆﻿— */(String s, String s1) {
      if (s == null) {
         throw new sprdmia();
      } else if (s1 == null) {
         throw new sprkyja("value");
      } else {
         return sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */().spr_u252D__u232C__uFEFF__u2014_/* $VF was: spr┭⌬﻿— */(s, s1, 0L);
      }
   }

   public static String spr_u21C6__u2030_/* $VF was: spr⇆‰ */(String s) {
      if (s == null) {
         throw new sprdmia();
      } else {
         return s;
      }
   }


// Source body decompiled from original Code; verify per-method before use.
   private static boolean spr_u257F__u222B__uFEFF__u2014_/* $VF was: spr╿∫﻿— */(char[] arg0, char arg1) {
      int var2;
      for (int var10000 = var2 = 0; var10000 < arg0.length; var10000 = ++var2) {
         if (arg0[var2] == arg1) {
            return true;
         }
      }

      return false;
   }

// Source body decompiled from original Code; verify per-method before use.
   private static int spr_u2514__u222B__uFEFF__u2014_/* $VF was: spr└∫﻿— */(String arg0, int[] arg1) {
      int var2 = arg1[0];
      int var3 = 0;
      int var4 = arg0.length();
      int var10000 = var2;

      while (true) {
         char var5;
         if (var10000 >= var4 || (var5 = arg0.charAt(var2)) < '0') {
            var10000 = var2;
            break;
         }

         if ('9' < var5) {
            var10000 = var2;
            break;
         }

         var10000 = var3 * 10 + var5;
         var2++;
         var3 = var10000 - 48;
         var10000 = var2;
      }

      if (var10000 != arg1[0] && var2 != var4) {
         arg1[0] = var2;
         return var3;
      } else {
         return -1;
      }
   }

// Source body decompiled from original Code; verify per-method before use.
   private static int spr_u2536__u21C6__uFEFF__u2014_/* $VF was: spr┶⇆﻿— */(String arg0, int arg1, String arg2, int arg3, int arg4) {
      if (arg1 <= arg0.length() && arg3 <= arg2.length() && arg1 >= 0 && arg3 >= 0 && arg4 >= 0) {
         String var5 = arg0.substring(arg1, arg1 + arg4);
         String var6 = arg2.substring(arg3, arg3 + arg4);
         return var5.compareToIgnoreCase(var6);
      } else {
         throw new sprquha();
      }
   }

// Source body decompiled from original Code; verify per-method before use.
   private static String spr_u2557__u21C6__uFEFF__u2014_/* $VF was: spr╗⇆﻿— */(int arg0, char arg1) throws IndexOutOfBoundsException {
      if (arg0 < 0) {
         throw new IndexOutOfBoundsException(
            new StringBuilder().insert(0, sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("]kpdq~>z\u007fn>k>d{m\u007f~w|{*\u007fgq\u007fp~$*")).append(arg0).toString()
         );
      }

      char[] var10000 = new char[arg0];
      boolean var10002 = true;
      char[] var2 = var10000;

      int var3;
      for (int var4 = var3 = 0; var4 < var2.length; var4 = var3) {
         var2[var3++] = (char)arg1;
      }

      return new String(var2);
   }

// Source body decompiled from original Code; verify per-method before use.
   private static void spr_u2544__u21C6__uFEFF__u2014_/* $VF was: spr╄⇆﻿— */(String arg0, int[] arg1, int[] arg2, int[] arg3, boolean[] arg4, String[] arg5) {
      int var6 = arg0.length();
      arg2[0] = spr_u2514__u222B__uFEFF__u2014_/* $VF was: spr└∫﻿— */(arg0, arg1);
      if (arg2[0] < 0) {
         throw new sprrpha(
            sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("2i\u000br\u000f'\bs\tn\u0015`[p\u001at[i\u0014s[n\u0015'\u001a'\u0018h\tu\u001ed\u000f'\u001dh\tj\u001asU")
         );
      }

      if (arg1[0] < var6 && arg0.charAt(arg1[0]) == ',') {
         int[] var10000 = arg1;
         arg1[0]++;

         while (var10000[0] < var6 && sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(arg0.charAt(arg1[0]))) {
            var10000 = arg1;
            arg1[0]++;
         }

         int var7 = arg1[0];
         arg5[0] = spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(arg0, var7, arg1[0] - var7);
         arg4[0] = arg1[0] < var6 && arg0.charAt(arg1[0]) == '-';
         if (arg4[0]) {
            arg1[0]++;
         }

         arg3[0] = spr_u2514__u222B__uFEFF__u2014_/* $VF was: spr└∫﻿— */(arg0, arg1);
         if (arg3[0] < 0) {
            throw new sprrpha(sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("Cpzk~>yjxwdy*ikm*pej*wd>k>iqxlo}~>lqxskj$"));
         }
      } else {
         arg3[0] = 0;
         arg4[0] = false;
         arg5[0] = spr_u201D_;
      }

      int[] var9;
      if (arg1[0] < var6 && arg0.charAt(arg1[0]) == ':') {
         int var8 = ++arg1[0];

         for (int[] var10 = arg1; var10[0] < var6 && arg0.charAt(arg1[0]) != '}'; arg1[0]++) {
            var10 = arg1;
         }

         arg5[0] = spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(arg5[0], spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(arg0, var8, arg1[0] - var8));
         var9 = arg1;
      } else {
         arg5[0] = null;
         var9 = arg1;
      }

      if (var9[0] >= var6 || arg0.charAt(arg1[0]++) != '}') {
         throw new sprrpha(
            sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("2i\u000br\u000f'\bs\tn\u0015`[p\u001at[i\u0014s[n\u0015'\u001a'\u0018h\tu\u001ed\u000f'\u001dh\tj\u001asU")
         );
      }
   }

// Source body decompiled from original Code; verify per-method before use.
   private static String[] spr_u2539__u21C6__uFEFF__u2014_/* $VF was: spr┹⇆﻿— */(Object[] arg0) {
      String[] var10000 = new String[arg0.length];
      boolean var10002 = true;
      String[] var1 = var10000;
      int var2 = 0;
      int var3 = arg0.length;

      for (int var4 = var2; var4 < var3; var4 = ++var2) {
         var1[var2] = arg0[var2] == null ? spr_u201D_ : arg0[var2].toString();
      }

      return var1;
   }

// Source body decompiled from original Code; verify per-method before use.
   private static String[] spr_u232D__u222B__uFEFF__u2014_/* $VF was: spr⌭∫﻿— */(String arg0, char[] arg1, int arg2, boolean arg3) {
      if (arg1 == null || arg1.length == 0) {
         arg1 = spr_u2031_;
      }

      int[] var10000 = new int[arg0.length()];
      boolean var10002 = true;
      int[] var4 = var10000;
      int var5 = 0;

      int var6;
      int var7;
      for (int var28 = var6 = 0; var28 < arg0.length(); var28 = ++var6) {
         for (int var29 = var7 = 0; var29 < arg1.length; var29 = ++var7) {
            if (arg0.charAt(var6) == arg1[var7]) {
               var4[var5++] = var6;
               break;
            }
         }
      }

      if (var5 == arg0.length() && arg3) {
         String[] var40 = new String[0];
         var10002 = true;
         return var40;
      }

      var6 = var5;
      if (arg2 != Integer.MAX_VALUE && arg2 < var5) {
         var6 = arg2;
      }

      String[] var30 = new String[var6 + 1];
      var10002 = true;
      String[] var19 = var30;
      if (var5 == 0) {
         var19[0] = arg0;
         return var19;
      }

      int var8 = 0;
      int var9 = 0;
      int var10;
      int var31 = var10 = 0;

      while (true) {
         if (var31 >= var6) {
            
            break;
         }

         if (arg2 != Integer.MAX_VALUE && var10 >= arg2 - 1) {
            
            break;
         }

         int var11 = var4[var10];
         String var12;
         if (!(var12 = arg0.substring(var9, var11)).equals(spr_u201D_) || !arg3) {
            var19[var8++] = var12;
         }

         var10++;
         var9 = var11 + 1;
         var31 = var10;
      }

      String var20 = arg0.substring(var9, arg0.length());
      if (!arg3 || !var20.equals(spr_u201D_)) {
         if (var20.length() > 0) {
            var20 = spr_u2525__u222B__uFEFF__u2014_/* $VF was: spr┥∫﻿— */(var20, arg1);
         }

         var19[var8] = var20;
      }

      if (var19.length > arg2 && !arg3) {
         String[] var39 = new String[arg2];
         var10002 = true;
         String[] var22 = var39;
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(var19), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(var22), 0, arg2);
         return var22;
      }

      if (!arg3) {
         return var19;
      }

      int var21 = 0;
      int var23 = 0;
      var10000 = new int[var19.length];
      var10002 = true;
      int[] var13 = var10000;
      String[] var14 = var19;
      int var15 = var19.length;

      int var16;
      for (int var34 = var16 = 0; var34 < var15; var34 = ++var16) {
         String var17;
         if ((var17 = var14[var16]) != null && !var17.equals(spr_u201D_)) {
            var13[var21++] = var23;
         }

         var23++;
      }

      if (var21 <= 0) {
         String[] var38 = new String[0];
         var10002 = true;
         return var38;
      }

      String[] var35 = new String[var21];
      var10002 = true;
      var14 = var35;

      for (int var36 = var15 = 0; var36 < var21; var36 = var15) {
         int var43 = var15;
         String var48 = var19[var13[var15]];
         var15++;
         var14[var43] = var48;
      }

      if (var21 >= arg2 || spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(var14[var21 - 1], arg1) == -1) {
         return var14;
      }

      if (var21 == 1) {
         return spr_u232D__u222B__uFEFF__u2014_/* $VF was: spr⌭∫﻿— */(var14[var21 - 1], arg1, arg2, (boolean)arg3);
      }

      String[] var26 = spr_u232D__u222B__uFEFF__u2014_/* $VF was: spr⌭∫﻿— */(var14[var21 - 1], arg1, arg2 - var21, (boolean)arg3);

      for (int var37 = var16 = 0; var37 < var26.length; var37 = var16) {
         int var44 = var21 - 1 + var16;
         String var49 = var26[0];
         var16++;
         var14[var44] = var49;
      }

      return var14;
   }

// Source body decompiled from original Code; verify per-method before use.
   private static boolean spr_u2592__u222B__uFEFF__u2014_/* $VF was: spr▒∫﻿— */(Object arg0) {
      boolean var1 = false;
      if (arg0 instanceof Byte
         || arg0 instanceof Short
         || arg0 instanceof Integer
         || arg0 instanceof Long
         || arg0 instanceof Double
         || arg0 instanceof Float
         || arg0 instanceof sprxrja) {
         var1 = true;
      }

      return var1;
   }

// Source body decompiled from original Code; verify per-method before use.
   private static StringBuilder spr_u2545__u21C6__uFEFF__u2014_/* $VF was: spr╅⇆﻿— */(String[] arg0) {
      int var1 = 0;
      String[] var2 = arg0;
      int var3 = arg0.length;

      int var4;
      for (int var10000 = var4 = 0; var10000 < var3; var10000 = ++var4) {
         String var5;
         if ((var5 = var2[var4]) != null) {
            var1 += var5.length();
         }
      }

      StringBuilder var7 = new StringBuilder(var1);
      String[] var8 = arg0;
      var4 = arg0.length;

      int var10;
      for (int var11 = var10 = 0; var11 < var4; var11 = ++var10) {
         String var6;
         if ((var6 = var8[var10]) != null) {
            var7.append(var6);
         }
      }

      return var7;
   }

// Source body decompiled from original Code; verify per-method before use.
   private static int spr_u2021__u222B__uFEFF__u2014_/* $VF was: spr‡∫﻿— */(String arg0, int arg1, int arg2, int arg3) {
      int var10000 = arg1;

      while (var10000 != arg2) {
         char var4;
         if ((var4 = arg0.charAt(arg1)) < 133) {
            if (var4 != ' ' && (var4 < '\t' || var4 > '\r')) {
               return arg1;
            }
         } else if (var4 != 160
            && var4 != '\ufeff'
            && var4 != 12288
            && var4 != 133
            && var4 != 5760
            && var4 != 8232
            && var4 != 8233
            && (var4 < 8192 || var4 > 8203)) {
            return arg1;
         }

         var10000 = arg1 += arg3;
      }

      return arg1;
   }

// Source body decompiled from original Code; verify per-method before use.
   private static String spr_u2525__u222B__uFEFF__u2014_/* $VF was: spr┥∫﻿— */(String arg0, char[] arg1) {
      String var2;
      String var10000 = var2 = arg0;

      while (spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(var10000, arg1) == 0) {
         var10000 = var2 = spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(var2, 1);
      }

      return var2;
   }

// Source body decompiled from original Code; verify per-method before use.
   private static int spr_u2520__u222B__uFEFF__u2014_/* $VF was: spr┠∫﻿— */(String arg0, String arg1) {
      return arg0.compareToIgnoreCase(arg1);
   }
}
