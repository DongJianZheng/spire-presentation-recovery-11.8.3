package com.spire.presentation.packages;

@sprtea
public class sprriaa {
   private static char[] spr_u2031_;

   @sprtea
   public static int spr_u2527__u25A6_/* $VF was: spr┧▦ */(String s) {
      int i = 0;
      if (sprznp.spr_u2589__u252A_/* $VF was: spr▉┪ */(s)) {
         String[] a;
         String[] astring1 = a = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(s, '.');
         int j = sprebp.spr_u2544__u2521_/* $VF was: spr╄┡ */(astring1[0]);
         int ax = 0;
         if (astring1.length > 1) {
            ax = sprebp.spr_u2544__u2521_/* $VF was: spr╄┡ */(a[1]);
         }

         i = j << 16 | ax;
      }

      return i;
   }

   @sprtea
   public static String spr_uFEFF__u2014__u25A6_/* $VF was: spr﻿—▦ */(int[] aint) {
      StringBuilder stringbuilder = new StringBuilder();

      int a;
      for (int j = a = 0; j < aint.length; j = a) {
         stringbuilder.append(sprebp.spr_u258E__u2521_/* $VF was: spr▎┡ */(aint[a]));
         a++;
         stringbuilder.append(',');
      }

      if (stringbuilder.length() > 0) {
         stringbuilder.setLength(stringbuilder.length() - 1);
      }

      return stringbuilder.toString();
   }

   @sprtea
   public static com.spire.presentation.packages.sprmqja spr_u2516__u25A6_(java.lang.String arg0) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(arg0));
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprmqja recoveredValue1 = com.spire.presentation.packages.sprmqja.spr_u2031_;
         return (com.spire.presentation.packages.sprmqja)(recoveredValue1);
      }
      java.lang.String recoveredValue2 = ((java.lang.String)(arg0)).toLowerCase();
      java.lang.String recoveredValue3 = recoveredValue2;
      java.lang.String recoveredValue4 = "auto";
      boolean recoveredValue5 = ((java.lang.String)(recoveredValue4)).equals((java.lang.Object)(recoveredValue3));
      if (!((recoveredValue5 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprmqja recoveredValue6 = com.spire.presentation.packages.sprmqja.spr_u2031_;
         return (com.spire.presentation.packages.sprmqja)(recoveredValue6);
      }
      java.lang.String recoveredValue7 = ">\b4\rx\u00059\u00133\u00046";
      java.lang.String recoveredValue8 = com.spire.presentation.packages.sprudy.spr_u2156__u201C_((java.lang.String)(recoveredValue7));
      boolean recoveredValue9 = ((java.lang.String)(recoveredValue3)).startsWith((java.lang.String)(recoveredValue8));
      if ((recoveredValue9 ? 1 : 0) != 0) {
         com.spire.presentation.packages.sprmqja recoveredValue10 = com.spire.presentation.packages.sprriaa.spr_u25A9__u25A6_((java.lang.String)(recoveredValue3));
         return (com.spire.presentation.packages.sprmqja)(recoveredValue10);
      } else {
         java.lang.String recoveredValue11 = "|)v,:,s'r4\u007f.";
         java.lang.String recoveredValue12 = com.spire.presentation.packages.sprato.spr_u2156__u201C_((java.lang.String)(recoveredValue11));
         boolean recoveredValue13 = ((java.lang.String)(recoveredValue3)).startsWith((java.lang.String)(recoveredValue12));
         if (!((recoveredValue13 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprmqja recoveredValue14 = com.spire.presentation.packages.sprriaa.spr_u25A9__u25A6_((java.lang.String)(recoveredValue3));
            return (com.spire.presentation.packages.sprmqja)(recoveredValue14);
         }
         char[] recoveredValue15 = com.spire.presentation.packages.sprriaa.spr_u2031_;
         java.lang.String recoveredValue16 = com.spire.presentation.packages.sprraia.spr_u250E__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue3), (char[])(recoveredValue15));
         java.lang.String recoveredValue17 = recoveredValue16;
         boolean recoveredValue18 = com.spire.presentation.packages.sprriaa.spr_u00B6__u25A6_((java.lang.String)(recoveredValue16));
         if (!((recoveredValue18 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprmqja recoveredValue19 = com.spire.presentation.packages.sprriaa.spr_u2243__u25A6_((java.lang.String)(recoveredValue17));
            return (com.spire.presentation.packages.sprmqja)(recoveredValue19);
         }
         com.spire.presentation.packages.sprmqja recoveredValue20 = com.spire.presentation.packages.sprmqja.spr_u322B__u20E1__u222F_((java.lang.String)(recoveredValue17));
         return (com.spire.presentation.packages.sprmqja)(recoveredValue20);
      }
   }

   @sprtea
   public static String spr_u2547__u25A6_/* $VF was: spr╇▦ */(sprmqja sprmqja) {
      return sprmqja.spr_u250A__u2013_/* $VF was: spr┊– */() ? "auto" : sprebp.spr_u2512__u2529_/* $VF was: spr┒┩ */(sprmqja.spr_u2447__u2528_/* $VF was: spr⑇┨ */()).substring(2);
   }

   @sprtea
   public static sprmqja spr_u25A9__u25A6_/* $VF was: spr▩▦ */(String s) {
      int a = s.indexOf("(") + 1;
      int j = s.indexOf(")");
      if (a != -1 && j != -1) {
         int ax = Integer.parseInt(s.substring(a, a + (j - a)));
         String s1 = s.startsWith(sprudy.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\b4\rx\u00059\u00133\u00046")) ? "1" : sprato.spr_u2156__u201C_/* $VF was: spr⅖“ */("r");
         int l = sprsvda.spr_u25A1__u215A_/* $VF was: spr□⅚ */(sprudy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004>"), 515, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         int i1 = sprsvda.spr_u25A1__u215A_/* $VF was: spr□⅚ */(sprato.spr_u2156__u201C_/* $VF was: spr⅖“ */("|p"), 515, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         int j1 = sprsvda.spr_u25A1__u215A_/* $VF was: spr□⅚ */(new StringBuilder().insert(0, "0").append(s1).toString(), 515, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         int k1 = sprsvda.spr_u25A1__u215A_/* $VF was: spr□⅚ */(Integer.toHexString(ax), 515, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         return sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(l, i1, j1, k1);
      } else {
         return sprmqja.spr_u252C__u25A1_/* $VF was: spr┬□ */();
      }
   }

   static {
      char[] achar = new char[1];
      boolean flag = true;
      achar[0] = '#';
      spr_u2031_ = achar;
   }

   @sprtea
   public static int spr_u2447__u25A6_/* $VF was: spr⑇▦ */(String s) {
      if (s.length() == 8) {
         return spr_u2581__u25A6_/* $VF was: spr▁▦ */(s);
      } else {
         return sprznp.spr_u2022__u252A_/* $VF was: spr•┪ */(s) ? (int)(sprebp.spr_u2042__u2529_/* $VF was: spr⁂┩ */(s) & 4294967295L) : spr_u2581__u25A6_/* $VF was: spr▁▦ */(s);
      }
   }

   @sprtea
   public static int spr_u215B__u25A7_/* $VF was: spr⅛▧ */(String s) {
      return sprebp.spr_u2584__u2528_/* $VF was: spr▄┨ */(s);
   }

   @sprtea
   public static String spr_u2506__u25A6_/* $VF was: spr┆▦ */(byte[] abyte, int i) {
      return sprznp.spr_u3181__u252A_/* $VF was: sprㆁ┪ */(abyte, i, 4, true);
   }

   @sprtea
   public static void spr_u2122__u25A6_/* $VF was: spr™▦ */(String s, byte[] abyte, int i) {
      byte a;
      for (byte b1 = a = 0; b1 < s.length(); b1 = a) {
         int j = i++;
         byte b2 = (byte)sprebp.spr_u2529__u2529_/* $VF was: spr┩┩ */(s.substring(a, a + 2));
         a += 2;
         abyte[j] = b2;
      }
   }

   @sprtea
   public static String spr_u257E__u25A6_/* $VF was: spr╾▦ */(Object object) {
      return object instanceof Integer ? sprebp.spr_u2512__u2529_/* $VF was: spr┒┩ */((Integer)object) : null;
   }

   @sprtea
   public static String spr_u222E__u25A6_/* $VF was: spr∮▦ */(byte[] abyte) {
      return sprfym.spr_u21A1__u2507_/* $VF was: spr↡┇ */(abyte, "\n");
   }

   @sprtea
   public static String spr_u2589__u25A7_/* $VF was: spr▉▧ */(int i) {
      int j = i >> 16;
      int k = i % 65536;
      String s = sprebp.spr_u258E__u2521_/* $VF was: spr▎┡ */(j);
      String s1 = sprudy.spr_u2156__u201C_/* $VF was: spr⅖“ */("#Q%O#P%");
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = s;
      aobject[1] = sprebp.spr_u2444__u2521_/* $VF was: spr⑄┡ */(k);
      return String.format(s1, aobject);
   }

   @sprtea
   public static int spr_u253B__u25A6_/* $VF was: spr┻▦ */(String s) {
      if (!sprznp.spr_u2589__u252A_/* $VF was: spr▉┪ */(s)) {
         return Integer.MIN_VALUE;
      }

      int a;
      int j = a = s.length() - 1;

      while (j >= 0 && s.charAt(a) >= '0' && s.charAt(a) <= '9') {
         j = --a;
      }

      return sprebp.spr_u2501__u2528_/* $VF was: spr━┨ */(s.substring(a + 1));
   }

   @sprtea
   public static int spr_u2581__u25A6_/* $VF was: spr▁▦ */(String s) {
      return sprebp.spr_u2529__u2529_/* $VF was: spr┩┩ */(s);
   }

   @sprtea
   public static void spr_u2555__u25A6_/* $VF was: spr╕▦ */(String s, byte[] abyte, int i) {
      i = i + s.length() / 2 - 1;

      byte a;
      for (byte b1 = a = 0; b1 < s.length(); b1 = a) {
         int j = i--;
         byte b2 = (byte)sprebp.spr_u2529__u2529_/* $VF was: spr┩┩ */(s.substring(a, a + 2));
         a += 2;
         abyte[j] = b2;
      }
   }

   @sprtea
   public static String spr_u201D__u25A5_/* $VF was: spr”▥ */(int i) {
      String s = sprato.spr_u2156__u201C_/* $VF was: spr⅖“ */("?;*=");
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = i + 1;
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
   }

   @sprtea
   public static String spr_u253F__u25A6_/* $VF was: spr┿▦ */(int i) {
      return sprebp.spr_u2512__u2529_/* $VF was: spr┒┩ */(i);
   }

   private static com.spire.presentation.packages.sprmqja spr_u2243__u25A6_(java.lang.String arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprriaa.spr_u2581__u25A6_((java.lang.String)(arg0));
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (recoveredValue0 & 16711680);
      int recoveredValue3 = (recoveredValue2 >> 16);
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (recoveredValue1 & 65280);
      int recoveredValue6 = (recoveredValue5 >> 8);
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = (recoveredValue1 & 255);
      int recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprmqja recoveredValue10 = com.spire.presentation.packages.sprmqja.spr_u2581__u2528_((int)(recoveredValue4), (int)(recoveredValue7), (int)(recoveredValue9));
      return (com.spire.presentation.packages.sprmqja)(recoveredValue10);
   }

   private static boolean spr_u00B6__u25A6_(java.lang.String arg0) {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      if (recoveredValue0 == 6) {
         int recoveredValue1 = 0;
         int recoveredValue2 = (int)(recoveredValue1);
         int recoveredValue3 = (int)(0);
         looprecoveredValue4: while (true) {
            int recoveredValue5 = ((java.lang.String)(arg0)).length();
            if (recoveredValue3 >= recoveredValue5) {
               return ((1 & 1) != 0);
            } else {
               char recoveredValue6 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue2));
               boolean recoveredValue7 = com.spire.presentation.packages.sprznp.spr_u2512__u21C7_((char)(recoveredValue6));
               if ((recoveredValue7 ? 1 : 0) != 0) {
                  int recoveredValue8 = recoveredValue2 + (1);
                  int recoveredValue9 = (int)(recoveredValue8);
                  int recoveredValue10 = (int)(recoveredValue8);
                  recoveredValue2 = recoveredValue9;
                  recoveredValue3 = recoveredValue10;
                  continue looprecoveredValue4;
               } else {
                  return ((0 & 1) != 0);
               }
            }
         }
      } else {
         return ((0 & 1) != 0);
      }
   }
}
