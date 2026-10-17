package com.spire.presentation.packages;

import java.util.Locale;

public class sprviz {
   private static int spr_u2122_ = 2;
   private String spr_u2021_;
   private static sprruha spr_u2022_ = new sprruha(
      sprxad.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         "'\u007fFmQhCtQ\fIz@6T1$,J*QhC\fIz@6T1$,J*PhP~\u0005\u007fFm\u000b0\u001b\u000bQ\u000b\n}Q\fT|$h%3R\u007fFm%y%3S~F~QrPh%$S{%$S\u007f\"zR\nF\u000b\u001d|QhC\u000bW\u000b\u001d}PhP\u007f\\~F\u000b\n}U\u000b\n}Q\fT|$h%3R\u007fFm%y%3S~F~QrPh%$S\u000bP~Ps"
      ),
      0
   );
   private int spr_u00AE_;
   private static int spr_u00A9_ = 3;
   private String spr_u2019_ = "http://www.w3.org/1999/xhtml";
   private static int spr_u00B6_ = 4;
   private String spr_u201C_;
   private static double[] spr_u2018_;
   private int spr_u2020_;
   private static int spr_u2026_ = 1;
   private static int spr_u203C_ = 6;
   private static int spr_u201D_ = 5;
   private static int spr_u2031_ = 7;

   static {
      double[] adouble = new double[7];
      boolean flag = true;
      adouble[0] = 7.5;
      adouble[1] = 10.0;
      adouble[2] = 12.0;
      adouble[3] = 13.5;
      adouble[4] = 18.0;
      adouble[5] = 24.0;
      adouble[6] = 36.0;
      spr_u2018_ = adouble;
   }

   public static boolean spr_u21A0__u253B_/* $VF was: spr↠┻ */(char i) {
      return i == 9 || i == 10 || i == 12 || i == 13 || i == 32;
   }

   public sprviz() {
      this.spr_u2021_ = "http://www.w3.org/1998/Math/MathML";
      this.spr_u201C_ = "http://www.w3.org/2000/svg";
      this.spr_u2020_ = 1;
      this.spr_u00AE_ = 7;
   }

   public static int spr_u232B__u2595_/* $VF was: spr⌫▕ */(String s) {
      if (s == null) {
         return Integer.MIN_VALUE;
      }

      int i = 0;
      int j = 1;
      int k1 = i;

      while (k1 < s.length() && spr_u252A__u2595_/* $VF was: spr┪▕ */(s.charAt(i))) {
         k1 = ++i;
      }

      if (i >= s.length()) {
         return Integer.MIN_VALUE;
      }

      if (s.charAt(i) == '-') {
         i++;
         j = -1;
         k1 = i;
      } else {
         if (s.charAt(i) == '+') {
            i++;
         }

         k1 = i;
      }

      if (k1 >= s.length()) {
         return Integer.MIN_VALUE;
      }

      if (!sprznp.spr_u25CF__u2502_/* $VF was: spr●│ */(s.charAt(i))) {
         return Integer.MIN_VALUE;
      }

      long k = 0L;

      while (i < s.length() && sprznp.spr_u25CF__u2502_/* $VF was: spr●│ */(s.charAt(i))) {
         long j1 = k * 10L;
         int l = s.charAt(i) - '0';
         i++;
         k = j1 + l;
         int i1 = k > 2147483647L ? 1 : 0;
         if (i1 != 0) {
            if (j > 0) {
               return Integer.MAX_VALUE;
            }

            return -2147483647;
         }
      }

      return j > 0 ? (int)k : -((int)k);
   }

   public static byte[] spr_u25A5__u2595_/* $VF was: spr▥▕ */(String s) {
      int a;
      if ((a = s.indexOf("data:")) < 0) {
         return null;
      }

      String s1 = sprvjn.spr_u2156__u201C_/* $VF was: spr⅖“ */("7_&[c\ny");
      int ax;
      if ((ax = s.indexOf(s1)) >= 0 && ax >= a) {
         String s2 = s.substring(ax + s1.length());

         try {
            return sprtue.spr_u250A__u201D_/* $VF was: spr┊” */(s2);
         } catch (Exception exception) {
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean spr_u224C__u25A0_/* $VF was: spr≌■ */(String s, int i) {
      String a;
      if ((a = s.toLowerCase(Locale.ROOT)).equals("left")) {
         boolean flag1 = false;
         return true;
      } else if (a.equals("right")) {
         int b1 = 2;
         return true;
      } else if (a.equals("center")) {
         boolean flag = true;
         return true;
      } else if (a.equals("justify")) {
         int b0 = 3;
         return true;
      } else {
         return false;
      }
   }

   public static boolean spr_u252A__u2595_/* $VF was: spr┪▕ */(char i) {
      return i == 32 || i == 9 || i == 10 || i == 12 || i == 13;
   }

   public static com.spire.presentation.packages.sprwbp spr_u215A__u2594_(java.lang.String arg0) {
      java.util.Locale recoveredValue0 = java.util.Locale.ROOT;
      java.lang.String recoveredValue1 = ((java.lang.String)(arg0)).toLowerCase((java.util.Locale)(recoveredValue0));
      java.lang.String recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprruha recoveredValue3 = com.spire.presentation.packages.sprviz.spr_u2022_;
      com.spire.presentation.packages.sprxwha recoveredValue4 = ((com.spire.presentation.packages.sprruha)(recoveredValue3)).spr_u215A__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue2));
      com.spire.presentation.packages.sprxwha recoveredValue5 = recoveredValue4;
      boolean recoveredValue6 = ((com.spire.presentation.packages.sprxwha)(recoveredValue4)).spr_u2587__u2019__uFEFF__u2014_();
      if ((recoveredValue6 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprwbp recoveredValue7 = com.spire.presentation.packages.sprqlp.spr_u322B__u20E1__u222F_((java.lang.String)(recoveredValue2));
         com.spire.presentation.packages.sprwbp recoveredValue8 = recoveredValue7;
         boolean recoveredValue9 = ((com.spire.presentation.packages.sprwbp)(recoveredValue7)).spr_u250A__u2013_();
         if ((recoveredValue9 ? 1 : 0) == 0) {
            return (com.spire.presentation.packages.sprwbp)(recoveredValue8);
         } else {
            com.spire.presentation.packages.sprwbp recoveredValue10 = com.spire.presentation.packages.sprviz.spr_u222E__u25A0_((java.lang.String)(recoveredValue2));
            com.spire.presentation.packages.sprwbp recoveredValue11 = recoveredValue10;
            return (com.spire.presentation.packages.sprwbp)(recoveredValue11);
         }
      } else {
         com.spire.presentation.packages.spriuha recoveredValue12 = ((com.spire.presentation.packages.sprxwha)(recoveredValue5)).spr_u2120__uFE34__uFEFF__u2014_();
         int recoveredValue13 = com.spire.presentation.packages.sprviz.spr_u2026_;
         com.spire.presentation.packages.sprisha recoveredValue14 = ((com.spire.presentation.packages.spriuha)(recoveredValue12)).spr_u232C__u00A9_((int)(recoveredValue13));
         com.spire.presentation.packages.sprisha recoveredValue15 = recoveredValue14;
         boolean recoveredValue16 = ((com.spire.presentation.packages.sprisha)(recoveredValue14)).spr_u2587__u2019__uFEFF__u2014_();
         if ((recoveredValue16 ? 1 : 0) == 0) {
            com.spire.presentation.packages.spriuha recoveredValue17 = ((com.spire.presentation.packages.sprxwha)(recoveredValue5)).spr_u2120__uFE34__uFEFF__u2014_();
            int recoveredValue18 = com.spire.presentation.packages.sprviz.spr_u2122_;
            com.spire.presentation.packages.sprisha recoveredValue19 = ((com.spire.presentation.packages.spriuha)(recoveredValue17)).spr_u232C__u00A9_((int)(recoveredValue18));
            java.lang.String recoveredValue20 = ((com.spire.presentation.packages.sprisha)(recoveredValue19)).spr_u2540_();
            com.spire.presentation.packages.spriuha recoveredValue21 = ((com.spire.presentation.packages.sprxwha)(recoveredValue5)).spr_u2120__uFE34__uFEFF__u2014_();
            int recoveredValue22 = com.spire.presentation.packages.sprviz.spr_u00A9_;
            com.spire.presentation.packages.sprisha recoveredValue23 = ((com.spire.presentation.packages.spriuha)(recoveredValue21)).spr_u232C__u00A9_((int)(recoveredValue22));
            boolean recoveredValue24 = ((com.spire.presentation.packages.sprisha)(recoveredValue23)).spr_u2587__u2019__uFEFF__u2014_();
            int recoveredValue25 = com.spire.presentation.packages.sprviz.spr_u257C__u2595_((java.lang.String)(recoveredValue20), (boolean)(recoveredValue24));
            int recoveredValue26 = recoveredValue25;
            com.spire.presentation.packages.spriuha recoveredValue27 = ((com.spire.presentation.packages.sprxwha)(recoveredValue5)).spr_u2120__uFE34__uFEFF__u2014_();
            int recoveredValue28 = com.spire.presentation.packages.sprviz.spr_u00B6_;
            com.spire.presentation.packages.sprisha recoveredValue29 = ((com.spire.presentation.packages.spriuha)(recoveredValue27)).spr_u232C__u00A9_((int)(recoveredValue28));
            java.lang.String recoveredValue30 = ((com.spire.presentation.packages.sprisha)(recoveredValue29)).spr_u2540_();
            com.spire.presentation.packages.spriuha recoveredValue31 = ((com.spire.presentation.packages.sprxwha)(recoveredValue5)).spr_u2120__uFE34__uFEFF__u2014_();
            int recoveredValue32 = com.spire.presentation.packages.sprviz.spr_u201D_;
            com.spire.presentation.packages.sprisha recoveredValue33 = ((com.spire.presentation.packages.spriuha)(recoveredValue31)).spr_u232C__u00A9_((int)(recoveredValue32));
            boolean recoveredValue34 = ((com.spire.presentation.packages.sprisha)(recoveredValue33)).spr_u2587__u2019__uFEFF__u2014_();
            int recoveredValue35 = com.spire.presentation.packages.sprviz.spr_u257C__u2595_((java.lang.String)(recoveredValue30), (boolean)(recoveredValue34));
            int recoveredValue36 = recoveredValue35;
            com.spire.presentation.packages.spriuha recoveredValue37 = ((com.spire.presentation.packages.sprxwha)(recoveredValue5)).spr_u2120__uFE34__uFEFF__u2014_();
            int recoveredValue38 = com.spire.presentation.packages.sprviz.spr_u203C_;
            com.spire.presentation.packages.sprisha recoveredValue39 = ((com.spire.presentation.packages.spriuha)(recoveredValue37)).spr_u232C__u00A9_((int)(recoveredValue38));
            java.lang.String recoveredValue40 = ((com.spire.presentation.packages.sprisha)(recoveredValue39)).spr_u2540_();
            com.spire.presentation.packages.spriuha recoveredValue41 = ((com.spire.presentation.packages.sprxwha)(recoveredValue5)).spr_u2120__uFE34__uFEFF__u2014_();
            int recoveredValue42 = com.spire.presentation.packages.sprviz.spr_u2031_;
            com.spire.presentation.packages.sprisha recoveredValue43 = ((com.spire.presentation.packages.spriuha)(recoveredValue41)).spr_u232C__u00A9_((int)(recoveredValue42));
            boolean recoveredValue44 = ((com.spire.presentation.packages.sprisha)(recoveredValue43)).spr_u2587__u2019__uFEFF__u2014_();
            int recoveredValue45 = com.spire.presentation.packages.sprviz.spr_u257C__u2595_((java.lang.String)(recoveredValue40), (boolean)(recoveredValue44));
            int recoveredValue46 = recoveredValue45;
            com.spire.presentation.packages.sprwbp recoveredValue48 = new com.spire.presentation.packages.sprwbp((int)(recoveredValue26), (int)(recoveredValue36), (int)(recoveredValue46));
            return (com.spire.presentation.packages.sprwbp)(recoveredValue48);
         } else {
            java.lang.String recoveredValue49 = ((com.spire.presentation.packages.sprisha)(recoveredValue15)).spr_u2540_();
            java.lang.String recoveredValue50 = recoveredValue49;
            int recoveredValue51 = ((java.lang.String)(recoveredValue49)).length();
            if (recoveredValue51 != 6) {
               char recoveredValue52 = ((java.lang.String)(recoveredValue50)).charAt((int)(0));
               int recoveredValue53 = com.spire.presentation.packages.sprznp.spr_u2551__u252A_((char)(recoveredValue52));
               int recoveredValue54 = recoveredValue53;
               char recoveredValue55 = ((java.lang.String)(recoveredValue50)).charAt((int)(1));
               int recoveredValue56 = com.spire.presentation.packages.sprznp.spr_u2551__u252A_((char)(recoveredValue55));
               int recoveredValue57 = recoveredValue56;
               char recoveredValue58 = ((java.lang.String)(recoveredValue50)).charAt((int)(2));
               int recoveredValue59 = com.spire.presentation.packages.sprznp.spr_u2551__u252A_((char)(recoveredValue58));
               int recoveredValue60 = recoveredValue59;
               com.spire.presentation.packages.sprwbp recoveredValue65 = new com.spire.presentation.packages.sprwbp((int)(((recoveredValue54 * 17))), (int)(((recoveredValue57 * 17))), (int)(((recoveredValue60 * 17))));
               return (com.spire.presentation.packages.sprwbp)(recoveredValue65);
            } else {
               com.spire.presentation.packages.sprwbp recoveredValue69 = new com.spire.presentation.packages.sprwbp((int)(((-16777216 + (com.spire.presentation.packages.sprebp.spr_u2529__u2529_((java.lang.String)(recoveredValue50)))))));
               return (com.spire.presentation.packages.sprwbp)(recoveredValue69);
            }
         }
      }
   }

   private static int spr_u257C__u2595_(String val, boolean isPercent) {
      return spryxp.spr_u2156__u2523_(spryxp.spr_u2447__u252B_(sprebp.spr_u251B__u2521_(val) * (isPercent ? 2.55 : (double)1.0F), (double)0.0F, (double)255.0F));
   }

   private static com.spire.presentation.packages.sprwbp spr_u222E__u25A0_(java.lang.String arg0) {
      java.util.Locale recoveredValue0 = java.util.Locale.ROOT;
      java.lang.String recoveredValue1 = ((java.lang.String)(arg0)).toLowerCase((java.util.Locale)(recoveredValue0));
      java.lang.String recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = "\u00184\r>\u000f2\u001b8\u000b3\u001c%";
      java.lang.String recoveredValue4 = com.spire.presentation.packages.sprxad.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
      boolean recoveredValue5 = ((java.lang.String)(recoveredValue1)).equals((java.lang.Object)(recoveredValue4));
      if ((recoveredValue5 ? 1 : 0) == 0) {
         java.lang.String recoveredValue6 = "4]!W#[6_%J<Q;";
         java.lang.String recoveredValue7 = com.spire.presentation.packages.sprvjn.spr_u2156__u201C_((java.lang.String)(recoveredValue6));
         boolean recoveredValue8 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue7));
         if ((recoveredValue8 ? 1 : 0) == 0) {
            java.lang.String recoveredValue9 = "4\u0018'\r>\u00169\r2\u0001#";
            java.lang.String recoveredValue10 = com.spire.presentation.packages.sprxad.spr_u2156__u201C_((java.lang.String)(recoveredValue9));
            boolean recoveredValue11 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue10));
            if ((recoveredValue11 ? 1 : 0) == 0) {
               java.lang.String recoveredValue12 = "_%N\"Q'U&N4]0";
               java.lang.String recoveredValue13 = com.spire.presentation.packages.sprvjn.spr_u2156__u201C_((java.lang.String)(recoveredValue12));
               boolean recoveredValue14 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue13));
               if ((recoveredValue14 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue15 = "background";
                  boolean recoveredValue16 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue15));
                  if ((recoveredValue16 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue17 = "\u001b\"\r#\u00169\u001f6\u001a2";
                     java.lang.String recoveredValue18 = com.spire.presentation.packages.sprxad.spr_u2156__u201C_((java.lang.String)(recoveredValue17));
                     boolean recoveredValue19 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue18));
                     if ((recoveredValue19 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue20 = "J=L0[1X4]0";
                        java.lang.String recoveredValue21 = com.spire.presentation.packages.sprvjn.spr_u2156__u201C_((java.lang.String)(recoveredValue20));
                        boolean recoveredValue22 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue21));
                        if ((recoveredValue22 ? 1 : 0) == 0) {
                           java.lang.String recoveredValue23 = "5\f#\r8\u0017?\u00100\u0011;\u00100\u0011#";
                           java.lang.String recoveredValue24 = com.spire.presentation.packages.sprxad.spr_u2156__u201C_((java.lang.String)(recoveredValue23));
                           boolean recoveredValue25 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue24));
                           if ((recoveredValue25 ? 1 : 0) == 0) {
                              java.lang.String recoveredValue26 = "\\ J!Q;M=_1Q\"";
                              java.lang.String recoveredValue27 = com.spire.presentation.packages.sprvjn.spr_u2156__u201C_((java.lang.String)(recoveredValue26));
                              boolean recoveredValue28 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue27));
                              if ((recoveredValue28 ? 1 : 0) == 0) {
                                 java.lang.String recoveredValue29 = "\r?\u000b2\u001c3\u001d6\u000b<\n?\u00183\u0016 ";
                                 java.lang.String recoveredValue30 = com.spire.presentation.packages.sprxad.spr_u2156__u201C_((java.lang.String)(recoveredValue29));
                                 boolean recoveredValue31 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue30));
                                 if ((recoveredValue31 ? 1 : 0) == 0) {
                                    java.lang.String recoveredValue32 = "!V'[0Z=W2V9W2V!";
                                    java.lang.String recoveredValue33 = com.spire.presentation.packages.sprvjn.spr_u2156__u201C_((java.lang.String)(recoveredValue32));
                                    boolean recoveredValue34 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue33));
                                    if ((recoveredValue34 ? 1 : 0) == 0) {
                                       java.lang.String recoveredValue35 = "#\u0011%\u001c2\u001d;\u00100\u0011#\n?\u00183\u0016 ";
                                       java.lang.String recoveredValue36 = com.spire.presentation.packages.sprxad.spr_u2156__u201C_((java.lang.String)(recoveredValue35));
                                       boolean recoveredValue37 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue36));
                                       if ((recoveredValue37 ? 1 : 0) == 0) {
                                          java.lang.String recoveredValue38 = "J=L0[1M=_1Q\"";
                                          java.lang.String recoveredValue39 = com.spire.presentation.packages.sprvjn.spr_u2156__u201C_((java.lang.String)(recoveredValue38));
                                          boolean recoveredValue40 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue39));
                                          if ((recoveredValue40 ? 1 : 0) == 0) {
                                             java.lang.String recoveredValue41 = "\u001b\"\r#\u00169\r2\u0001#";
                                             java.lang.String recoveredValue42 = com.spire.presentation.packages.sprxad.spr_u2156__u201C_((java.lang.String)(recoveredValue41));
                                             boolean recoveredValue43 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue42));
                                             if ((recoveredValue43 ? 1 : 0) == 0) {
                                                java.lang.String recoveredValue44 = "Y'_,J0F!";
                                                java.lang.String recoveredValue45 = com.spire.presentation.packages.sprvjn.spr_u2156__u201C_((java.lang.String)(recoveredValue44));
                                                boolean recoveredValue46 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue45));
                                                if ((recoveredValue46 ? 1 : 0) == 0) {
                                                   java.lang.String recoveredValue47 = "highlight";
                                                   boolean recoveredValue48 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue47));
                                                   if ((recoveredValue48 ? 1 : 0) == 0) {
                                                      java.lang.String recoveredValue49 = "?\u00100\u0011;\u00100\u0011#\r2\u0001#";
                                                      java.lang.String recoveredValue50 = com.spire.presentation.packages.sprxad.spr_u2156__u201C_((java.lang.String)(recoveredValue49));
                                                      boolean recoveredValue51 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue50));
                                                      if ((recoveredValue51 ? 1 : 0) == 0) {
                                                         java.lang.String recoveredValue52 = "W;_6J<H0\\:L1['";
                                                         java.lang.String recoveredValue53 = com.spire.presentation.packages.sprvjn.spr_u2156__u201C_((java.lang.String)(recoveredValue52));
                                                         boolean recoveredValue54 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue53));
                                                         if ((recoveredValue54 ? 1 : 0) == 0) {
                                                            java.lang.String recoveredValue55 = ">\u00176\u001a#\u0010!\u001c4\u0018'\r>\u00169";
                                                            java.lang.String recoveredValue56 = com.spire.presentation.packages.sprxad.spr_u2156__u201C_((java.lang.String)(recoveredValue55));
                                                            boolean recoveredValue57 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue56));
                                                            if ((recoveredValue57 ? 1 : 0) == 0) {
                                                               java.lang.String recoveredValue58 = "<P4]!W#[6_%J<Q;J0F!";
                                                               java.lang.String recoveredValue59 = com.spire.presentation.packages.sprvjn.spr_u2156__u201C_((java.lang.String)(recoveredValue58));
                                                               boolean recoveredValue60 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue59));
                                                               if ((recoveredValue60 ? 1 : 0) == 0) {
                                                                  java.lang.String recoveredValue61 = "\u00109\u001f8\u001b6\u001a<\u001e%\u0016\"\u00173";
                                                                  java.lang.String recoveredValue62 = com.spire.presentation.packages.sprxad.spr_u2156__u201C_((java.lang.String)(recoveredValue61));
                                                                  boolean recoveredValue63 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue62));
                                                                  if ((recoveredValue63 ? 1 : 0) == 0) {
                                                                     java.lang.String recoveredValue64 = "W;X:J0F!";
                                                                     java.lang.String recoveredValue65 = com.spire.presentation.packages.sprvjn.spr_u2156__u201C_((java.lang.String)(recoveredValue64));
                                                                     boolean recoveredValue66 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue65));
                                                                     if ((recoveredValue66 ? 1 : 0) == 0) {
                                                                        java.lang.String recoveredValue67 = "menu";
                                                                        boolean recoveredValue68 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue67));
                                                                        if ((recoveredValue68 ? 1 : 0) == 0) {
                                                                           java.lang.String recoveredValue69 = "\u00142\u0017\"\r2\u0001#";
                                                                           java.lang.String recoveredValue70 = com.spire.presentation.packages.sprxad.spr_u2156__u201C_((java.lang.String)(recoveredValue69));
                                                                           boolean recoveredValue71 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue70));
                                                                           if ((recoveredValue71 ? 1 : 0) == 0) {
                                                                              java.lang.String recoveredValue72 = "&]'Q9R7_'";
                                                                              java.lang.String recoveredValue73 = com.spire.presentation.packages.sprvjn.spr_u2156__u201C_((java.lang.String)(recoveredValue72));
                                                                              boolean recoveredValue74 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue73));
                                                                              if ((recoveredValue74 ? 1 : 0) == 0) {
                                                                                 java.lang.String recoveredValue75 = "window";
                                                                                 boolean recoveredValue76 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue75));
                                                                                 if ((recoveredValue76 ? 1 : 0) == 0) {
                                                                                    java.lang.String recoveredValue77 = " \u00109\u001d8\u000e1\u000b6\u00142";
                                                                                    java.lang.String recoveredValue78 = com.spire.presentation.packages.sprxad.spr_u2156__u201C_((java.lang.String)(recoveredValue77));
                                                                                    boolean recoveredValue79 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue78));
                                                                                    if ((recoveredValue79 ? 1 : 0) == 0) {
                                                                                       java.lang.String recoveredValue80 = "I<P1Q\"J0F!";
                                                                                       java.lang.String recoveredValue81 = com.spire.presentation.packages.sprvjn.spr_u2156__u201C_((java.lang.String)(recoveredValue80));
                                                                                       boolean recoveredValue82 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue81));
                                                                                       if ((recoveredValue82 ? 1 : 0) == 0) {
                                                                                          com.spire.presentation.packages.sprwbp recoveredValue83 = com.spire.presentation.packages.sprwbp.spr_u2508_;
                                                                                          return (com.spire.presentation.packages.sprwbp)(recoveredValue83);
                                                                                       } else {
                                                                                          com.spire.presentation.packages.sprmqja recoveredValue84 = com.spire.presentation.packages.sproyia.spr_u257D__u232D__uFEFF__u2014_();
                                                                                          com.spire.presentation.packages.sprmqja recoveredValue85 = recoveredValue84;
                                                                                          com.spire.presentation.packages.sprwbp recoveredValue86 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue84));
                                                                                          return (com.spire.presentation.packages.sprwbp)(recoveredValue86);
                                                                                       }
                                                                                    } else {
                                                                                       com.spire.presentation.packages.sprmqja recoveredValue87 = com.spire.presentation.packages.sproyia.spr_u233A__u232D__uFEFF__u2014_();
                                                                                       com.spire.presentation.packages.sprmqja recoveredValue88 = recoveredValue87;
                                                                                       com.spire.presentation.packages.sprwbp recoveredValue89 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue87));
                                                                                       return (com.spire.presentation.packages.sprwbp)(recoveredValue89);
                                                                                    }
                                                                                 } else {
                                                                                    com.spire.presentation.packages.sprmqja recoveredValue90 = com.spire.presentation.packages.sproyia.spr_u322B__u20E1__u232C__uFEFF__u2014_();
                                                                                    com.spire.presentation.packages.sprmqja recoveredValue91 = recoveredValue90;
                                                                                    com.spire.presentation.packages.sprwbp recoveredValue92 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue90));
                                                                                    return (com.spire.presentation.packages.sprwbp)(recoveredValue92);
                                                                                 }
                                                                              } else {
                                                                                 com.spire.presentation.packages.sprmqja recoveredValue93 = com.spire.presentation.packages.sproyia.spr_u2512__u232D__uFEFF__u2014_();
                                                                                 com.spire.presentation.packages.sprmqja recoveredValue94 = recoveredValue93;
                                                                                 com.spire.presentation.packages.sprwbp recoveredValue95 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue93));
                                                                                 return (com.spire.presentation.packages.sprwbp)(recoveredValue95);
                                                                              }
                                                                           } else {
                                                                              com.spire.presentation.packages.sprmqja recoveredValue96 = com.spire.presentation.packages.sproyia.spr_u246B__u232D__uFEFF__u2014_();
                                                                              com.spire.presentation.packages.sprmqja recoveredValue97 = recoveredValue96;
                                                                              com.spire.presentation.packages.sprwbp recoveredValue98 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue96));
                                                                              return (com.spire.presentation.packages.sprwbp)(recoveredValue98);
                                                                           }
                                                                        } else {
                                                                           com.spire.presentation.packages.sprmqja recoveredValue99 = com.spire.presentation.packages.sproyia.spr_u2504__u232D__uFEFF__u2014_();
                                                                           com.spire.presentation.packages.sprmqja recoveredValue100 = recoveredValue99;
                                                                           com.spire.presentation.packages.sprwbp recoveredValue101 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue99));
                                                                           return (com.spire.presentation.packages.sprwbp)(recoveredValue101);
                                                                        }
                                                                     } else {
                                                                        com.spire.presentation.packages.sprmqja recoveredValue102 = com.spire.presentation.packages.sproyia.spr_u2579__u232D__uFEFF__u2014_();
                                                                        com.spire.presentation.packages.sprmqja recoveredValue103 = recoveredValue102;
                                                                        com.spire.presentation.packages.sprwbp recoveredValue104 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue102));
                                                                        return (com.spire.presentation.packages.sprwbp)(recoveredValue104);
                                                                     }
                                                                  } else {
                                                                     com.spire.presentation.packages.sprmqja recoveredValue105 = com.spire.presentation.packages.sproyia.spr_u2520__u232D__uFEFF__u2014_();
                                                                     com.spire.presentation.packages.sprmqja recoveredValue106 = recoveredValue105;
                                                                     com.spire.presentation.packages.sprwbp recoveredValue107 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue105));
                                                                     return (com.spire.presentation.packages.sprwbp)(recoveredValue107);
                                                                  }
                                                               } else {
                                                                  com.spire.presentation.packages.sprmqja recoveredValue108 = com.spire.presentation.packages.sproyia.spr_u2042__u232E__uFEFF__u2014_();
                                                                  com.spire.presentation.packages.sprmqja recoveredValue109 = recoveredValue108;
                                                                  com.spire.presentation.packages.sprwbp recoveredValue110 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue108));
                                                                  return (com.spire.presentation.packages.sprwbp)(recoveredValue110);
                                                               }
                                                            } else {
                                                               com.spire.presentation.packages.sprmqja recoveredValue111 = com.spire.presentation.packages.sproyia.spr_u215F__u232D__uFEFF__u2014_();
                                                               com.spire.presentation.packages.sprmqja recoveredValue112 = recoveredValue111;
                                                               com.spire.presentation.packages.sprwbp recoveredValue113 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue111));
                                                               return (com.spire.presentation.packages.sprwbp)(recoveredValue113);
                                                            }
                                                         } else {
                                                            com.spire.presentation.packages.sprmqja recoveredValue114 = com.spire.presentation.packages.sproyia.spr_u2553__u232D__uFEFF__u2014_();
                                                            com.spire.presentation.packages.sprmqja recoveredValue115 = recoveredValue114;
                                                            com.spire.presentation.packages.sprwbp recoveredValue116 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue114));
                                                            return (com.spire.presentation.packages.sprwbp)(recoveredValue116);
                                                         }
                                                      } else {
                                                         com.spire.presentation.packages.sprmqja recoveredValue117 = com.spire.presentation.packages.sproyia.spr_u257F__u232D__uFEFF__u2014_();
                                                         com.spire.presentation.packages.sprmqja recoveredValue118 = recoveredValue117;
                                                         com.spire.presentation.packages.sprwbp recoveredValue119 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue117));
                                                         return (com.spire.presentation.packages.sprwbp)(recoveredValue119);
                                                      }
                                                   } else {
                                                      com.spire.presentation.packages.sprmqja recoveredValue120 = com.spire.presentation.packages.sproyia.spr_u2503__u257A_();
                                                      com.spire.presentation.packages.sprmqja recoveredValue121 = recoveredValue120;
                                                      com.spire.presentation.packages.sprwbp recoveredValue122 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue120));
                                                      return (com.spire.presentation.packages.sprwbp)(recoveredValue122);
                                                   }
                                                } else {
                                                   com.spire.presentation.packages.sprmqja recoveredValue123 = com.spire.presentation.packages.sproyia.spr_u203C__u232E__uFEFF__u2014_();
                                                   com.spire.presentation.packages.sprmqja recoveredValue124 = recoveredValue123;
                                                   com.spire.presentation.packages.sprwbp recoveredValue125 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue123));
                                                   return (com.spire.presentation.packages.sprwbp)(recoveredValue125);
                                                }
                                             } else {
                                                com.spire.presentation.packages.sprmqja recoveredValue126 = com.spire.presentation.packages.sproyia.spr_u2031__u232E__uFEFF__u2014_();
                                                com.spire.presentation.packages.sprmqja recoveredValue127 = recoveredValue126;
                                                com.spire.presentation.packages.sprwbp recoveredValue128 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue126));
                                                return (com.spire.presentation.packages.sprwbp)(recoveredValue128);
                                             }
                                          } else {
                                             com.spire.presentation.packages.sprmqja recoveredValue129 = com.spire.presentation.packages.sproyia.spr_u224C__u232D__uFEFF__u2014_();
                                             com.spire.presentation.packages.sprmqja recoveredValue130 = recoveredValue129;
                                             com.spire.presentation.packages.sprwbp recoveredValue131 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue129));
                                             return (com.spire.presentation.packages.sprwbp)(recoveredValue131);
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprmqja recoveredValue132 = com.spire.presentation.packages.sproyia.spr_u224C__u232D__uFEFF__u2014_();
                                          com.spire.presentation.packages.sprmqja recoveredValue133 = recoveredValue132;
                                          com.spire.presentation.packages.sprwbp recoveredValue134 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue132));
                                          return (com.spire.presentation.packages.sprwbp)(recoveredValue134);
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprmqja recoveredValue135 = com.spire.presentation.packages.sproyia.spr_u224C__u232D__uFEFF__u2014_();
                                       com.spire.presentation.packages.sprmqja recoveredValue136 = recoveredValue135;
                                       com.spire.presentation.packages.sprwbp recoveredValue137 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue135));
                                       return (com.spire.presentation.packages.sprwbp)(recoveredValue137);
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprmqja recoveredValue138 = com.spire.presentation.packages.sproyia.spr_u224C__u232D__uFEFF__u2014_();
                                    com.spire.presentation.packages.sprmqja recoveredValue139 = recoveredValue138;
                                    com.spire.presentation.packages.sprwbp recoveredValue140 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue138));
                                    return (com.spire.presentation.packages.sprwbp)(recoveredValue140);
                                 }
                              } else {
                                 com.spire.presentation.packages.sprmqja recoveredValue141 = com.spire.presentation.packages.sproyia.spr_u224C__u232D__uFEFF__u2014_();
                                 com.spire.presentation.packages.sprmqja recoveredValue142 = recoveredValue141;
                                 com.spire.presentation.packages.sprwbp recoveredValue143 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue141));
                                 return (com.spire.presentation.packages.sprwbp)(recoveredValue143);
                              }
                           } else {
                              com.spire.presentation.packages.sprmqja recoveredValue144 = com.spire.presentation.packages.sproyia.spr_u2533__u232D__uFEFF__u2014_();
                              com.spire.presentation.packages.sprmqja recoveredValue145 = recoveredValue144;
                              com.spire.presentation.packages.sprwbp recoveredValue146 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue144));
                              return (com.spire.presentation.packages.sprwbp)(recoveredValue146);
                           }
                        } else {
                           com.spire.presentation.packages.sprmqja recoveredValue147 = com.spire.presentation.packages.sproyia.spr_u2031__u232E__uFEFF__u2014_();
                           com.spire.presentation.packages.sprmqja recoveredValue148 = recoveredValue147;
                           com.spire.presentation.packages.sprwbp recoveredValue149 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue147));
                           return (com.spire.presentation.packages.sprwbp)(recoveredValue149);
                        }
                     } else {
                        com.spire.presentation.packages.sprmqja recoveredValue150 = com.spire.presentation.packages.sproyia.spr_u2031__u232E__uFEFF__u2014_();
                        com.spire.presentation.packages.sprmqja recoveredValue151 = recoveredValue150;
                        com.spire.presentation.packages.sprwbp recoveredValue152 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue150));
                        return (com.spire.presentation.packages.sprwbp)(recoveredValue152);
                     }
                  } else {
                     com.spire.presentation.packages.sprmqja recoveredValue153 = com.spire.presentation.packages.sproyia.spr_u215C__u2594_();
                     com.spire.presentation.packages.sprmqja recoveredValue154 = recoveredValue153;
                     com.spire.presentation.packages.sprwbp recoveredValue155 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue153));
                     return (com.spire.presentation.packages.sprwbp)(recoveredValue155);
                  }
               } else {
                  com.spire.presentation.packages.sprmqja recoveredValue156 = com.spire.presentation.packages.sproyia.spr_u322B__u20E1__u232D__uFEFF__u2014_();
                  com.spire.presentation.packages.sprmqja recoveredValue157 = recoveredValue156;
                  com.spire.presentation.packages.sprwbp recoveredValue158 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue156));
                  return (com.spire.presentation.packages.sprwbp)(recoveredValue158);
               }
            } else {
               com.spire.presentation.packages.sprmqja recoveredValue159 = com.spire.presentation.packages.sproyia.spr_u322F__u20E0__u232C__uFEFF__u2014_();
               com.spire.presentation.packages.sprmqja recoveredValue160 = recoveredValue159;
               com.spire.presentation.packages.sprwbp recoveredValue161 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue159));
               return (com.spire.presentation.packages.sprwbp)(recoveredValue161);
            }
         } else {
            com.spire.presentation.packages.sprmqja recoveredValue162 = com.spire.presentation.packages.sproyia.spr_u322F__u20E0__u232C__uFEFF__u2014_();
            com.spire.presentation.packages.sprmqja recoveredValue163 = recoveredValue162;
            com.spire.presentation.packages.sprwbp recoveredValue164 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue162));
            return (com.spire.presentation.packages.sprwbp)(recoveredValue164);
         }
      } else {
         com.spire.presentation.packages.sprmqja recoveredValue165 = com.spire.presentation.packages.sproyia.spr_u21C6__u232D__uFEFF__u2014_();
         com.spire.presentation.packages.sprmqja recoveredValue166 = recoveredValue165;
         com.spire.presentation.packages.sprwbp recoveredValue167 = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_((com.spire.presentation.packages.sprmqja)(recoveredValue165));
         return (com.spire.presentation.packages.sprwbp)(recoveredValue167);
      }
   }
}
