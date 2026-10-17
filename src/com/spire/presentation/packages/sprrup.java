package com.spire.presentation.packages;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.text.Normalizer;
import java.text.Normalizer.Form;

@sprtea
public class sprrup {
   private static final String spr_u2020_ = "file:///";
   private static char[] spr_u2026_;
   private static char[] spr_u203C_;
   private static final String spr_u201D_ = " <>{}|^[]`\"%";
   private static char[] spr_u2031_;

   public static sprspga spr_u2513__u252A_/* $VF was: spr┓┪ */(String s) {
      if (!sprznp.spr_u2589__u252A_/* $VF was: spr▉┪ */(s)) {
         return null;
      }

      try {
         return new sprspga(s, 0);
      } catch (sprpgha sprpgha) {
         return null;
      }
   }

   public static boolean spr_u2339__u2523_/* $VF was: spr⌹┣ */(String s) {
      return s.startsWith(sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u0018fK"));
   }

   public static String spr_u257A__u252A_/* $VF was: spr╺┪ */(String s) {
      if (!sprznp.spr_u2589__u252A_/* $VF was: spr▉┪ */(s)) {
         return s;
      }

      StringBuilder stringbuilder = new StringBuilder();
      int i;
      int j = i = 0;

      while (j < s.length()) {
         char c0;
         String s1;
         if ((c0 = s.charAt(i)) == '%' && i + 2 < s.length() && spr_u2592__u252A_/* $VF was: spr▒┪ */(s1 = s.substring(i, i + 3))) {
            i += 3;
            stringbuilder.append(spr_u2018__u2523_/* $VF was: spr‘┣ */(s1));
            j = i;
         } else {
            i++;
            stringbuilder.append(c0);
            j = i;
         }
      }

      return stringbuilder.toString();
   }

   public static boolean spr_u2122__u2522_/* $VF was: spr™┢ */(String s) {
      return s.startsWith("#");
   }

   public static String spr_u2030__u2523_/* $VF was: spr‰┣ */(String s, String s1) {
      String s2;
      if (!spr_u2524__u252A_/* $VF was: spr┤┪ */(s2 = spr_u3020__u2522_/* $VF was: spr〠┢ */(s, s1))) {
         s2 = spr_u257A__u252A_/* $VF was: spr╺┪ */(s2);
      }

      return s2;
   }

   public static boolean spr_u2031__u252A_/* $VF was: spr‱┪ */(String s) {
      return s.startsWith("file:///");
   }

   public static boolean spr_u203C__u2523_/* $VF was: spr‼┣ */(String s) {
      return s.length() <= 2 || !spr_u233A__u2523_/* $VF was: spr⌺┣ */(s.charAt(0)) || s.charAt(1) != ':' || s.charAt(2) != '\\' && s.charAt(2) != '/'
         ? s.length() > 1 && s.charAt(0) == '/' && s.charAt(1) != '/' && sprnsp.spr_u2326__u2523_/* $VF was: spr⌦┣ */()
         : true;
   }

   public static String spr_u250B__u252A_/* $VF was: spr┋┪ */(String s) {
      int i;
      if ((i = s.length()) == 0) {
         return s;
      }

      int j = 0;

      while (s.charAt(j) < 128) {
         if (++j >= i) {
            return s;
         }
      }

      String s1 = Normalizer.normalize(s, Form.NFC);
      ByteBuffer bytebuffer = null;

      try {
         bytebuffer = Charset.forName("UTF-8").newEncoder().encode(CharBuffer.wrap(s1));
      } catch (CharacterCodingException charactercodingexception) {
         throw new AssertionError();
      }

      StringBuffer stringbuffer = new StringBuffer();

      while (bytebuffer.hasRemaining()) {
         byte b0;
         if (((b0 = bytebuffer.get()) & 255) >= 128) {
            spr_u222F__u2523_/* $VF was: spr∯┣ */(stringbuffer, (byte)b0);
         } else {
            stringbuffer.append((char)b0);
         }
      }

      return stringbuffer.toString();
   }

   public static String spr_u2526__u252A_/* $VF was: spr┦┪ */(String s, String s1) {
      if (!sprznp.spr_u2589__u252A_/* $VF was: spr▉┪ */(s)) {
         return s1;
      }

      String s2;
      if (s.indexOf("\\") != -1) {
         s2 = "\\";
      } else {
         s2 = "/";
      }

      s1 = "\\".equals(s2) ? s1.replace('/', '\\') : s1.replace('\\', '/');
      boolean flag = s.endsWith(s2);
      StringBuilder stringbuilder = new StringBuilder();
      if (flag) {
         stringbuilder = new StringBuilder();
         return stringbuilder.insert(0, s).append(s1).toString();
      } else {
         stringbuilder = new StringBuilder();
         return stringbuilder.insert(0, s).append(s2).append(s1).toString();
      }
   }

   public static String spr_u3020__u2522_/* $VF was: spr〠┢ */(String s, String s1) {
      return spr_u2444__u2523_/* $VF was: spr⑄┣ */(s1) ? s1 : spr_u2526__u252A_/* $VF was: spr┦┪ */(s, s1);
   }

   static {
      char[] achar = new char[16];
      boolean flag = true;
      achar[0] = '0';
      achar[1] = '1';
      achar[2] = '2';
      achar[3] = '3';
      achar[4] = '4';
      achar[5] = '5';
      achar[6] = '6';
      achar[7] = '7';
      achar[8] = '8';
      achar[9] = '9';
      achar[10] = 'A';
      achar[11] = 'B';
      achar[12] = 'C';
      achar[13] = 'D';
      achar[14] = 'E';
      achar[15] = 'F';
      spr_u203C_ = achar;
      achar = new char[11];
      flag = true;
      achar[0] = ' ';
      achar[1] = '<';
      achar[2] = '>';
      achar[3] = '{';
      achar[4] = '}';
      achar[5] = '|';
      achar[6] = '^';
      achar[7] = '[';
      achar[8] = ']';
      achar[9] = '`';
      achar[10] = '"';
      spr_u2026_ = achar;
      achar = new char[2];
      flag = true;
      achar[0] = '/';
      achar[1] = '\\';
      spr_u2031_ = achar;
   }

   public static String spr_u215E__u252A_/* $VF was: spr⅞┪ */(String s) {
      int i;
      if ((i = s.indexOf(35)) < 0) {
         return "";
      }

      String s1 = s.substring(i + 1);
      char[] achar = new char[2];
      boolean flag = true;
      achar[0] = '\'';
      achar[1] = '"';
      return sprraia.spr_u232E__u222B__uFEFF__u2014_/* $VF was: spr⌮∫﻿— */(s1, achar);
   }

   public static String spr_u2122__u252A_/* $VF was: spr™┪ */(String s) {
      int i;
      return (i = s.indexOf(35)) < 0 ? s : s.substring(0, 0 + i);
   }

   public static java.lang.String spr_u3028__u252A_(java.lang.String arg0) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprrup.spr_u233C__u2523_((java.lang.String)(arg0));
      if ((recoveredValue0 ? 1 : 0) == 0) {
         return (java.lang.String)(arg0);
      } else {
         java.lang.String recoveredValue1 = com.spire.presentation.packages.sprrup.spr_u25CF__u252A_((java.lang.String)(arg0));
         return (java.lang.String)(recoveredValue1);
      }
   }

   public static String spr_u25A9__u252A_/* $VF was: spr▩┪ */(String s) {
      String s1;
      if ((s1 = s.substring("file:///".length())).length() > 1 && s1.charAt(0) == '\\' && s1.charAt(1) != '\\') {
         s1 = sprraia.spr_u2522__u222B__uFEFF__u2014_/* $VF was: spr┢∫﻿— */(s1, 0, "\\");
      }

      return s1;
   }

   public static boolean spr_u222D__u2523_/* $VF was: spr∭┣ */(String s) {
      return spr_u203C__u2523_/* $VF was: spr‼┣ */(s) || spr_u21A0__u2523_/* $VF was: spr↠┣ */(s);
   }

   public static boolean spr_u2444__u2523_/* $VF was: spr⑄┣ */(String s) {
      return spr_u2524__u252A_/* $VF was: spr┤┪ */(s) || spr_u203C__u2523_/* $VF was: spr‼┣ */(s) || spr_u21A0__u2523_/* $VF was: spr↠┣ */(s);
   }

   public static boolean spr_u21A0__u2523_/* $VF was: spr↠┣ */(String s) {
      return s.startsWith(sprcep.spr_u2156__u201C_/* $VF was: spr⅖“ */("SH"));
   }

   public static String spr_u2103__u252A_/* $VF was: spr℃┪ */(String s, String s1) {
      if (s == null) {
         s = "";
      }

      return sprznp.spr_u2589__u252A_/* $VF was: spr▉┪ */(s1) ? new StringBuilder().insert(0, s).append("#").append(s1).toString() : s;
   }

   public static String spr_u3027__u252A_/* $VF was: spr〧┪ */(String s) {
      int i;
      return (i = sprraia.spr_u3020__u21C6__uFEFF__u2014_/* $VF was: spr〠⇆﻿— */(s, spr_u2031_)) < 0 ? "." : s.substring(0, 0 + sprrgga.spr_u2042__u2022_/* $VF was: spr⁂• */(i, 1));
   }

   public static boolean spr_u252F__u252A_/* $VF was: spr┯┪ */(String s) {
      int i = s.lastIndexOf(46);
      int j = sprraia.spr_u3020__u21C6__uFEFF__u2014_/* $VF was: spr〠⇆﻿— */(s, spr_u2031_);
      int k = s.indexOf("://");
      return i > j && (k < 0 || k + 2 != j);
   }

   public static String spr_u25CF__u252A_/* $VF was: spr●┪ */(String s) {
      s = sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
      StringBuilder stringbuilder = new StringBuilder();

      int i;
      for (int j = i = 0; j < s.length(); j = ++i) {
         char c0;
         if (spr_u252B__u252A_/* $VF was: spr┫┪ */(c0 = s.charAt(i))) {
            spr_u2247__u2523_/* $VF was: spr≇┣ */(stringbuilder, c0);
         } else {
            stringbuilder.append(c0);
         }
      }

      return stringbuilder.toString();
   }

   public static boolean spr_u2524__u252A_/* $VF was: spr┤┪ */(String s) {
      return s.indexOf(58) > 1;
   }

   public static String spr_u201D__u252A_/* $VF was: spr”┪ */(String s, String s1) {
      return s != null && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprazia.spr_u2579__u2326__uFEFF__u2014_/* $VF was: spr╹⌦﻿— */(s1), s1)
         ? sprazia.spr_u2023__u2326__uFEFF__u2014_/* $VF was: spr‣⌦﻿— */(sprazia.spr_u2026__u2326__uFEFF__u2014_/* $VF was: spr…⌦﻿— */(s), sprazia.spr_u2579__u2326__uFEFF__u2014_/* $VF was: spr╹⌦﻿— */(s1))
         : s1;
   }

   public static boolean spr_u232C__u252A_/* $VF was: spr⌬┪ */(String s) {
      return spr_u222D__u2523_/* $VF was: spr∭┣ */(s) || spr_u21A0__u2523_/* $VF was: spr↠┣ */(s) || spr_u2524__u252A_/* $VF was: spr┤┪ */(s);
   }

   private static boolean spr_u252B__u252A_(char arg0) {
      java.lang.String recoveredValue0 = " <>{}|^[]`\"%";
      int recoveredValue1 = ((java.lang.String)(recoveredValue0)).indexOf((int)(arg0));
      if (!(recoveredValue1 < 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }

   private static void spr_u2247__u2523_(java.lang.StringBuilder arg0, char arg1) {
      java.lang.StringBuilder recoveredValue0 = ((java.lang.StringBuilder)(arg0)).append((char)((char)(37)));
      byte recoveredValue1 = (byte)(arg1);
      char[] recoveredValue2 = com.spire.presentation.packages.sprznp.spr_u2546__u252A_((byte)(recoveredValue1));
      java.lang.StringBuilder recoveredValue3 = ((java.lang.StringBuilder)(arg0)).append((char[])(recoveredValue2));
      return;
   }

   private static char spr_u2018__u2523_(java.lang.String arg0) {
      char recoveredValue0 = ((java.lang.String)(arg0)).charAt((int)(1));
      int recoveredValue1 = com.spire.presentation.packages.sprznp.spr_u2551__u252A_((char)(recoveredValue0));
      int recoveredValue2 = (recoveredValue1 * 16);
      char recoveredValue3 = ((java.lang.String)(arg0)).charAt((int)(2));
      int recoveredValue4 = com.spire.presentation.packages.sprznp.spr_u2551__u252A_((char)(recoveredValue3));
      int recoveredValue5 = (recoveredValue2 + recoveredValue4);
      char recoveredValue6 = (char)(recoveredValue5);
      return (char)(recoveredValue6);
   }

   private static boolean spr_u2592__u252A_(java.lang.String arg0) {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      if (recoveredValue0 != 3) {
         return ((0 & 1) != 0);
      } else {
         char recoveredValue1 = ((java.lang.String)(arg0)).charAt((int)(0));
         if (recoveredValue1 != 37) {
            return ((0 & 1) != 0);
         } else {
            char recoveredValue2 = ((java.lang.String)(arg0)).charAt((int)(1));
            boolean recoveredValue3 = com.spire.presentation.packages.sprznp.spr_u2512__u21C7_((char)(recoveredValue2));
            if ((recoveredValue3 ? 1 : 0) == 0) {
               return ((0 & 1) != 0);
            } else {
               char recoveredValue4 = ((java.lang.String)(arg0)).charAt((int)(2));
               boolean recoveredValue5 = com.spire.presentation.packages.sprznp.spr_u2512__u21C7_((char)(recoveredValue4));
               if ((recoveredValue5 ? 1 : 0) == 0) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            }
         }
      }
   }

   private static boolean spr_u233A__u2523_(char arg0) {
      if (arg0 < 97) {
         if (arg0 < 65) {
            return ((0 & 1) != 0);
         } else {
            if (arg0 > 90) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         }
      } else {
         if (arg0 <= 122) {
            return ((1 & 1) != 0);
         } else {
            if (arg0 < 65) {
               return ((0 & 1) != 0);
            } else {
               if (arg0 > 90) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            }
         }
      }
   }

   private static void spr_u222F__u2523_(java.lang.StringBuffer arg0, byte arg1) {
      java.lang.StringBuffer recoveredValue0 = ((java.lang.StringBuffer)(arg0)).append((char)((char)(37)));
      char[] recoveredValue1 = com.spire.presentation.packages.sprrup.spr_u203C_;
      int recoveredValue2 = (arg1 >> 4);
      int recoveredValue3 = (recoveredValue2 & 15);
      char recoveredValue4 = recoveredValue1[recoveredValue3];
      java.lang.StringBuffer recoveredValue5 = ((java.lang.StringBuffer)(arg0)).append((char)(recoveredValue4));
      char[] recoveredValue6 = com.spire.presentation.packages.sprrup.spr_u203C_;
      int recoveredValue7 = (arg1 & 15);
      char recoveredValue8 = recoveredValue6[recoveredValue7];
      java.lang.StringBuffer recoveredValue9 = ((java.lang.StringBuffer)(arg0)).append((char)(recoveredValue8));
      return;
   }

   private static boolean spr_u233C__u2523_(java.lang.String arg0) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprznp.spr_u2589__u252A_((java.lang.String)(arg0));
      if ((recoveredValue0 ? 1 : 0) != 0) {
         boolean recoveredValue1 = com.spire.presentation.packages.sprrup.spr_u203C__u2523_((java.lang.String)(arg0));
         if ((recoveredValue1 ? 1 : 0) != 0) {
            return ((0 & 1) != 0);
         } else {
            boolean recoveredValue2 = com.spire.presentation.packages.sprrup.spr_u21A0__u2523_((java.lang.String)(arg0));
            if ((recoveredValue2 ? 1 : 0) == 0) {
               char[] recoveredValue3 = com.spire.presentation.packages.sprrup.spr_u2026_;
               int recoveredValue4 = com.spire.presentation.packages.sprraia.spr_u2521__u222B__uFEFF__u2014_((java.lang.String)(arg0), (char[])(recoveredValue3));
               if (recoveredValue4 < 0) {
                  int recoveredValue5 = 0;
                  int recoveredValue6 = (int)(recoveredValue5);
                  int recoveredValue7 = (int)(0);
                  looprecoveredValue8: while (true) {
                     int recoveredValue9 = ((java.lang.String)(arg0)).length();
                     if (recoveredValue7 >= recoveredValue9) {
                        return ((0 & 1) != 0);
                     } else {
                        char recoveredValue10 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue6));
                        if (recoveredValue10 != 37) {
                           int recoveredValue11 = recoveredValue6 + (1);
                           int recoveredValue12 = (int)(recoveredValue11);
                           int recoveredValue13 = (int)(recoveredValue11);
                           recoveredValue6 = recoveredValue12;
                           recoveredValue7 = recoveredValue13;
                           continue looprecoveredValue8;
                        } else {
                           int recoveredValue14 = (recoveredValue6 + 2);
                           int recoveredValue15 = ((java.lang.String)(arg0)).length();
                           if (recoveredValue14 >= recoveredValue15) {
                              int recoveredValue16 = recoveredValue6 + (1);
                              int recoveredValue17 = (int)(recoveredValue16);
                              int recoveredValue18 = (int)(recoveredValue16);
                              recoveredValue6 = recoveredValue17;
                              recoveredValue7 = recoveredValue18;
                              continue looprecoveredValue8;
                           } else {
                              int recoveredValue19 = (recoveredValue6 + 3);
                              java.lang.String recoveredValue20 = ((java.lang.String)(arg0)).substring((int)(recoveredValue6), (int)(recoveredValue19));
                              boolean recoveredValue21 = com.spire.presentation.packages.sprrup.spr_u2592__u252A_((java.lang.String)(recoveredValue20));
                              if ((recoveredValue21 ? 1 : 0) != 0) {
                                 int recoveredValue22 = recoveredValue6 + (1);
                                 int recoveredValue23 = (int)(recoveredValue22);
                                 int recoveredValue24 = (int)(recoveredValue22);
                                 recoveredValue6 = recoveredValue23;
                                 recoveredValue7 = recoveredValue24;
                                 continue looprecoveredValue8;
                              } else {
                                 return ((1 & 1) != 0);
                              }
                           }
                        }
                     }
                  }
               } else {
                  return ((1 & 1) != 0);
               }
            } else {
               return ((0 & 1) != 0);
            }
         }
      } else {
         return ((0 & 1) != 0);
      }
   }
}
