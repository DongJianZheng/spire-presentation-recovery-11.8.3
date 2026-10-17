package com.spire.presentation.packages;

public final class sprtyda {
   public static byte[] spr_u203B_;
   public static byte[] spr_u00A7_;
   public static byte[] spr_u2046_;
   public static byte[] spr_u2122_;
   public static byte[] spr_u2021_;
   public static byte[] spr_u2022_;
   public static byte[] spr_u00AE_;
   public static byte[] spr_u00A9_;
   private static final sprusca spr_u2019_;
   public static byte[] spr_u00B6_;
   public static byte[] spr_u201C_;
   public static byte[] spr_u2018_;
   public static byte[] spr_u2020_;
   public static byte[] spr_u2026_;
   public static byte[] spr_u203C_;
   public static byte[] spr_u201D_;
   public static byte[] spr_u2031_;

   public static com.spire.presentation.packages.sprosda spr_u00B6__uFEFF__u2014_(java.lang.String arg0) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue2 = new com.spire.presentation.packages.sprkyja((java.lang.String)(("rdn")));
         throw recoveredValue2;
      }
      int recoveredValue3 = 0;
      com.spire.presentation.packages.sprosda recoveredValue5 = new com.spire.presentation.packages.sprosda((byte)((byte)(48)));
      com.spire.presentation.packages.sprosda recoveredValue6 = recoveredValue5;
      int recoveredValue7 = (int)(recoveredValue3);
      int recoveredValue8 = (int)(recoveredValue3);
      looprecoveredValue9: while (true) {
         int recoveredValue10 = ((java.lang.String)(arg0)).length();
         if (recoveredValue8 >= recoveredValue10) {
            return (com.spire.presentation.packages.sprosda)(recoveredValue6);
         } else {
            int[] recoveredValue11 = new int[1];
            recoveredValue11[0] = recoveredValue7;
            int[] recoveredValue12 = recoveredValue11;
            com.spire.presentation.packages.sprzyda recoveredValue13 = com.spire.presentation.packages.sprtyda.spr_u2517__u215F_((java.lang.String)(arg0), (int[])(recoveredValue12));
            com.spire.presentation.packages.sprzyda recoveredValue14 = recoveredValue13;
            int recoveredValue15 = recoveredValue12[0];
            int recoveredValue16 = recoveredValue15;
            recoveredValue12[0] = recoveredValue16;
            java.lang.String recoveredValue17 = com.spire.presentation.packages.sprtyda.spr_u2328__u215F_((java.lang.String)(arg0), (int[])(recoveredValue12));
            ((com.spire.presentation.packages.sprzyda)(recoveredValue13)).spr_u25CD__u2506_((java.lang.String)(recoveredValue17));
            int recoveredValue18 = recoveredValue12[0];
            int recoveredValue19 = recoveredValue18;
            com.spire.presentation.packages.sprosda recoveredValue21 = new com.spire.presentation.packages.sprosda((byte)((byte)(49)));
            com.spire.presentation.packages.sprosda recoveredValue22 = recoveredValue21;
            com.spire.presentation.packages.sprosda recoveredValue23 = ((com.spire.presentation.packages.sprzyda)(recoveredValue14)).spr_u2026__u215E_();
            com.spire.presentation.packages.sprosda recoveredValue24 = ((com.spire.presentation.packages.sprosda)(recoveredValue22)).spr_uFE3C__u215E_((com.spire.presentation.packages.sprosda)(recoveredValue23));
            com.spire.presentation.packages.sprosda recoveredValue25 = ((com.spire.presentation.packages.sprosda)(recoveredValue6)).spr_uFE3C__u215E_((com.spire.presentation.packages.sprosda)(recoveredValue22));
            int recoveredValue26 = (int)(recoveredValue19);
            int recoveredValue27 = (int)(recoveredValue19);
            recoveredValue7 = recoveredValue26;
            recoveredValue8 = recoveredValue27;
            continue looprecoveredValue9;
         }
      }
   }

   public static String spr_u3181__u215E_/* $VF was: sprㆁ⅞ */(String s, int[] aint) {
      sprghha sprghha;
      (sprghha = new sprghha()).spr_u257D__u2523_/* $VF was: spr╽┣ */(s.charAt((int)(aint[0]++)));
      sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(s.charAt(aint[0]));
      if (aint[0] < s.length() - 4 && s.charAt(aint[0] + 1) == '\\' && spr_u253A__u215E_/* $VF was: spr┺⅞ */(s.charAt(aint[0] + 2))) {
         aint[0] += 2;
         sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(s.charAt((int)(aint[0]++)));
         sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(s.charAt(aint[0]));
      }

      byte[] abyte = sprmuda.spr_u2503__u21C6_/* $VF was: spr┃⇆ */(sprghha.toString());
      return sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(abyte);
   }

   static {
      byte[] abyte = new byte[3];
      boolean flag = true;
      abyte[0] = 85;
      abyte[1] = 4;
      abyte[2] = 6;
      spr_u203B_ = abyte;
      abyte = new byte[3];
      flag = true;
      abyte[0] = 85;
      abyte[1] = 4;
      abyte[2] = 10;
      spr_u00AE_ = abyte;
      abyte = new byte[3];
      flag = true;
      abyte[0] = 85;
      abyte[1] = 4;
      abyte[2] = 11;
      spr_u201C_ = abyte;
      abyte = new byte[3];
      flag = true;
      abyte[0] = 85;
      abyte[1] = 4;
      abyte[2] = 3;
      spr_u2122_ = abyte;
      abyte = new byte[3];
      flag = true;
      abyte[0] = 85;
      abyte[1] = 4;
      abyte[2] = 7;
      spr_u201D_ = abyte;
      abyte = new byte[3];
      flag = true;
      abyte[0] = 85;
      abyte[1] = 4;
      abyte[2] = 8;
      spr_u2020_ = abyte;
      abyte = new byte[3];
      flag = true;
      abyte[0] = 85;
      abyte[1] = 4;
      abyte[2] = 9;
      spr_u2018_ = abyte;
      abyte = new byte[3];
      flag = true;
      abyte[0] = 85;
      abyte[1] = 4;
      abyte[2] = 5;
      spr_u2026_ = abyte;
      abyte = new byte[10];
      flag = true;
      abyte[0] = 9;
      abyte[1] = -110;
      abyte[2] = 38;
      abyte[3] = -119;
      abyte[4] = -109;
      abyte[5] = -14;
      abyte[6] = 44;
      abyte[7] = 100;
      abyte[8] = 1;
      abyte[9] = 25;
      spr_u2046_ = abyte;
      abyte = new byte[10];
      flag = true;
      abyte[0] = 9;
      abyte[1] = -110;
      abyte[2] = 38;
      abyte[3] = -119;
      abyte[4] = -109;
      abyte[5] = -14;
      abyte[6] = 44;
      abyte[7] = 100;
      abyte[8] = 1;
      abyte[9] = 1;
      spr_u00B6_ = abyte;
      abyte = new byte[9];
      flag = true;
      abyte[0] = 42;
      abyte[1] = -122;
      abyte[2] = 72;
      abyte[3] = -122;
      abyte[4] = -9;
      abyte[5] = 13;
      abyte[6] = 1;
      abyte[7] = 9;
      abyte[8] = 1;
      spr_u2021_ = abyte;
      abyte = new byte[3];
      flag = true;
      abyte[0] = 85;
      abyte[1] = 4;
      abyte[2] = 46;
      spr_u00A9_ = abyte;
      abyte = new byte[3];
      flag = true;
      abyte[0] = 85;
      abyte[1] = 4;
      abyte[2] = 12;
      spr_u2031_ = abyte;
      abyte = new byte[3];
      flag = true;
      abyte[0] = 85;
      abyte[1] = 4;
      abyte[2] = 4;
      spr_u2022_ = abyte;
      abyte = new byte[3];
      flag = true;
      abyte[0] = 85;
      abyte[1] = 4;
      abyte[2] = 42;
      spr_u00A7_ = abyte;
      abyte = new byte[3];
      flag = true;
      abyte[0] = 85;
      abyte[1] = 4;
      abyte[2] = 43;
      spr_u203C_ = abyte;
      String[] astring = new String[15];
      boolean flag1 = true;
      astring[0] = sprnwj.spr_u2156__u201C_/* $VF was: spr⅖“ */("P");
      astring[1] = sprgnz.spr_u2156__u201C_/* $VF was: spr⅖“ */("3");
      astring[2] = sprnwj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002F");
      astring[3] = sprgnz.spr_u2156__u201C_/* $VF was: spr⅖“ */("92");
      astring[4] = sprnwj.spr_u2156__u201C_/* $VF was: spr⅖“ */("_");
      astring[5] = sprgnz.spr_u2156__u201C_/* $VF was: spr⅖“ */("/");
      astring[6] = sprnwj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eG");
      astring[7] = sprgnz.spr_u2156__u201C_/* $VF was: spr⅖“ */("9");
      astring[8] = sprnwj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tP");
      astring[9] = sprgnz.spr_u2156__u201C_/* $VF was: spr⅖“ */(")38");
      astring[10] = sprnwj.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0003B\u0018R\u0001Z\u000bZ\bA");
      astring[11] = sprgnz.spr_u2156__u201C_/* $VF was: spr⅖“ */("(");
      astring[12] = sprnwj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e]");
      astring[13] = sprgnz.spr_u2156__u201C_/* $VF was: spr⅖“ */(";");
      astring[14] = sprnwj.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z");
      spr_u2019_ = new sprusca(astring);
   }

   public static String spr_u251B__u215F_/* $VF was: spr┛⅟ */(sprosda sprosda, boolean i, String s, boolean j) {
      sprghha sprghha = new sprghha();
      int k;
      if (i) {
         for (int i1 = k = sprosda.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1; i1 >= 0; i1 = --k) {
            sprosda sprosdax = sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(k);
            spr_u2520__u215E_/* $VF was: spr┠⅞ */(sprghha, sprosdax, (boolean)j);
            if (k > 0) {
               sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(s);
            }
         }
      } else {
         for (int l = k = 0; l < sprosda.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l = ++k) {
            sprosda sprosdax = sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(k);
            spr_u2520__u215E_/* $VF was: spr┠⅞ */(sprghha, sprosdax, (boolean)j);
            if (k < sprosda.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1) {
               sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(s);
            }
         }
      }

      return sprghha.toString();
   }

   public static String spr_u25D0__u215E_/* $VF was: spr◐⅞ */(sprosda sprosda) {
      sprghha sprghha = new sprghha();

      int i;
      for (int j = i = 0; j < sprosda.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = ++i) {
         sprosda sprosdax = sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
         spr_u2520__u215E_/* $VF was: spr┠⅞ */(sprghha, sprosdax, true);
         if (i < sprosda.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1) {
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprgnz.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\\"));
         }
      }

      return sprghha.toString();
   }

   private static void spr_u2520__u215E_(sprghha arg0, sprosda arg1, boolean arg2) {
      int var3;
      for(int var10000 = var3 = 0; var10000 < arg1.spr_u2593__u00AC_(); var10000 = var3) {
         sprosda var4;
         sprosda var5;
         sprosda var6;
         if ((var5 = (var4 = arg1.spr_u232C__u00A9_(var3)).spr_u232C__u00A9_(1)) != null && (var6 = var4.spr_u232C__u00A9_(0)) != null) {
            if (var6.spr_u2518__u215F_(spr_u203B_)) {
               arg0.spr_u253F__u2523_(sprnwj.spr_u2156__u201C_("\u000e."));
            } else if (var6.spr_u2518__u215F_(spr_u00AE_)) {
               arg0.spr_u253F__u2523_(sprgnz.spr_u2156__u201C_("5A"));
            } else if (var6.spr_u2518__u215F_(spr_u201C_)) {
               arg0.spr_u253F__u2523_(sprnwj.spr_u2156__u201C_("\\\u0018."));
            } else if (var6.spr_u2518__u215F_(spr_u2122_)) {
               arg0.spr_u253F__u2523_(sprgnz.spr_u2156__u201C_("?4A"));
            } else if (var6.spr_u2518__u215F_(spr_u201D_)) {
               arg0.spr_u253F__u2523_(sprnwj.spr_u2156__u201C_("\u0001."));
            } else if (var6.spr_u2518__u215F_(spr_u2020_)) {
               arg0.spr_u253F__u2523_(sprgnz.spr_u2156__u201C_(")A"));
            } else if (var6.spr_u2518__u215F_(spr_u2018_)) {
               arg0.spr_u253F__u2523_(sprnwj.spr_u2156__u201C_("@\u0019A\bV\u0019."));
            } else if (var6.spr_u2518__u215F_(spr_u2046_)) {
               arg0.spr_u253F__u2523_(sprgnz.spr_u2156__u201C_("89A"));
            } else if (var6.spr_u2518__u215F_(spr_u00B6_)) {
               arg0.spr_u253F__u2523_(sprnwj.spr_u2156__u201C_("\u0018Z\t."));
            } else if (var6.spr_u2518__u215F_(spr_u2021_)) {
               arg0.spr_u253F__u2523_(sprgnz.spr_u2156__u201C_("?A"));
            } else if (var6.spr_u2518__u215F_(spr_u00A9_)) {
               arg0.spr_u253F__u2523_(sprnwj.spr_u2156__u201C_(")}\u001cf,\u007f$u$v?."));
            } else if (var6.spr_u2518__u215F_(spr_u2031_)) {
               arg0.spr_u253F__u2523_(sprgnz.spr_u2156__u201C_(".A"));
            } else if (var6.spr_u2518__u215F_(spr_u2022_)) {
               arg0.spr_u253F__u2523_(sprnwj.spr_u2156__u201C_("@\u0003."));
            } else if (var6.spr_u2518__u215F_(spr_u00A7_)) {
               arg0.spr_u253F__u2523_(sprgnz.spr_u2156__u201C_("=A"));
            } else if (var6.spr_u2518__u215F_(spr_u203C_)) {
               arg0.spr_u253F__u2523_(sprnwj.spr_u2156__u201C_("\u0004."));
            } else if (var6.spr_u2518__u215F_(spr_u2026_)) {
               arg0.spr_u253F__u2523_(sprgnz.spr_u2156__u201C_("/?.3=62/189(A"));
            } else {
               arg0.spr_u253F__u2523_(sprnwj.spr_u2156__u201C_("\u0002Z\t="));
               arg0.spr_u253F__u2523_(sprvuda.spr_u00B6__u215F_(var6));
               arg0.spr_u253F__u2523_("=");
            }

            Object var7 = null;
            String var10;
            sprghha var13;
            if (var5.spr_u232E__u00AC_() == 30) {
               sprghha var8 = new sprghha();

               int var9;
               for(int var12 = var9 = 1; var12 < var5.spr_u2540_().length; var12 = var9) {
                  byte[] var10001 = var5.spr_u2540_();
                  int var10002 = var9;
                  var9 += 2;
                  var8.spr_u257D__u2523_((char)var10001[var10002]);
               }

               var10 = var8.toString();
               var13 = arg0;
            } else {
               if (var5.spr_u232E__u00AC_() == 20) {
                  var10 = sprszca.spr_u2532__u215B_().spr_u2532__u2518_(var5.spr_u2540_());
               } else {
                  var10 = sprszca.spr_u2517__u2536_().spr_u2532__u2518_(var5.spr_u2540_());
               }

               char[] var14 = new char[7];
               boolean var16 = true;
               var14[0] = ',';
               var14[1] = '+';
               var14[2] = '"';
               var14[3] = '\\';
               var14[4] = '<';
               var14[5] = '>';
               var14[6] = ';';
               char[] var11 = var14;
               if (arg2 && (sprraia.spr_u2046__u222B__uFEFF__u2014_(var10, var11, 0, var10.length()) > 0 || sprraia.spr_u2521__u21C6__uFEFF__u2014_(var10, " ") || sprraia.spr_u2586__u21C6__uFEFF__u2014_(var10, " "))) {
                  String[] var15 = new String[3];
                  var16 = true;
                  var15[0] = sprgnz.spr_u2156__u201C_("^");
                  var15[1] = var10;
                  var15[2] = sprnwj.spr_u2156__u201C_("1");
                  var10 = sprraia.spr_u2553__u222B__uFEFF__u2014_(var15);
               }

               var13 = arg0;
            }

            var13.spr_u253F__u2523_(var10);
            if (var3 < arg1.spr_u2593__u00AC_() - 1) {
               arg0.spr_u253F__u2523_(sprgnz.spr_u2156__u201C_("V\\"));
            }
         }

         ++var3;
      }

   }

   private static boolean spr_u253A__u215E_(char arg0) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprmbka.spr_u222E__u25A1_((char)(arg0));
      if ((recoveredValue0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprvfja recoveredValue1 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
         char recoveredValue2 = com.spire.presentation.packages.sprmbka.spr_u2242__u2447__uFEFF__u2014_((char)(arg0), (com.spire.presentation.packages.sprvfja)(recoveredValue1));
         char recoveredValue3 = recoveredValue2;
         if (recoveredValue2 < 65) {
            return ((0 & 1) != 0);
         } else {
            if (recoveredValue3 > 70) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         }
      } else {
         return ((1 & 1) != 0);
      }
   }

   private static java.lang.String spr_u2328__u215F_(java.lang.String arg0, int[] arg1) {
      int recoveredValue0 = arg1[0];
      int recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprghha recoveredValue3 = new com.spire.presentation.packages.sprghha();
      com.spire.presentation.packages.sprghha recoveredValue4 = recoveredValue3;
      int[] recoveredValue5 = (int[])(arg1);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = recoveredValue5[0];
         int recoveredValue8 = ((java.lang.String)(arg0)).length();
         if (recoveredValue7 >= recoveredValue8) {
            java.lang.String recoveredValue9 = ((com.spire.presentation.packages.sprghha)(recoveredValue4)).toString();
            return (java.lang.String)(recoveredValue9);
         } else {
            int recoveredValue10 = arg1[0];
            char recoveredValue11 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue10));
            switch (recoveredValue11) {
               case 34: {
               int[] recoveredValue12 = (int[])(arg1);
               looprecoveredValue13: while (true) {
                  if (0 != 0) {
                     int[] recoveredValue14 = (int[])(recoveredValue12);
                     recoveredValue12 = recoveredValue14;
                     continue looprecoveredValue13;
                  } else {
                     int recoveredValue15 = arg1[0];
                     int recoveredValue16 = (recoveredValue15 + 1);
                     arg1[0] = recoveredValue16;
                     int recoveredValue17 = com.spire.presentation.packages.sprtyda.spr_u21AE__u215F_((com.spire.presentation.packages.sprghha)(recoveredValue4), (java.lang.String)(arg0), (int)(recoveredValue16));
                     recoveredValue12[0] = recoveredValue17;
                     int recoveredValue18 = arg1[0];
                     int recoveredValue19 = (recoveredValue18 + 1);
                     arg1[0] = recoveredValue19;
                     int[] recoveredValue20 = (int[])(arg1);
                     recoveredValue5 = recoveredValue20;
                     continue looprecoveredValue6;
                  }
               }
               }
               case 35: case 43: {
               com.spire.presentation.packages.sprrdia recoveredValue22 = new com.spire.presentation.packages.sprrdia();
               throw recoveredValue22;
               }
               case 44: {
               int recoveredValue23 = arg1[0];
               int recoveredValue24 = (recoveredValue23 + 1);
               arg1[0] = recoveredValue24;
               java.lang.String recoveredValue25 = ((com.spire.presentation.packages.sprghha)(recoveredValue4)).toString();
               return (java.lang.String)(recoveredValue25);
               }
               case 59: case 60: case 61: case 62: {
               java.lang.String recoveredValue26 = "\u0000r!u\"a v)3;r!f(3jh}nj3.|#g,z#`m46\"04m|8g>z)vmb8|9v>=";
               java.lang.String recoveredValue27 = com.spire.presentation.packages.sprnwj.spr_u2156__u201C_((java.lang.String)(recoveredValue26));
               java.lang.Object[] recoveredValue28 = new java.lang.Object[0];
               java.lang.String recoveredValue29 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue27), (java.lang.Object[])(recoveredValue28));
               java.lang.String recoveredValue30 = recoveredValue29;
               java.lang.Object[] recoveredValue32;
               java.lang.String recoveredValue33;
               int recoveredValue34;
               char recoveredValue35;
               java.lang.Character recoveredValue36;
               java.lang.String recoveredValue37;
               com.spire.presentation.packages.sprrpha recoveredValue38 = new com.spire.presentation.packages.sprrpha((switch (0) { default -> {
                  recoveredValue32 = new java.lang.Object[2];
                  recoveredValue33 = com.spire.presentation.packages.sprraia.spr_u2545__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue1));
                  ((java.lang.Object[])(recoveredValue32))[0] = recoveredValue33;
                  recoveredValue34 = arg1[0];
                  recoveredValue35 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue34));
                  recoveredValue36 = java.lang.Character.valueOf((char)(recoveredValue35));
                  ((java.lang.Object[])(recoveredValue32))[1] = recoveredValue36;
                  recoveredValue37 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue30), (java.lang.Object[])(recoveredValue32));
                  yield (java.lang.String)(recoveredValue37);
               } }));
               throw recoveredValue38;
               }
               case 92: {
               int recoveredValue39 = arg1[0];
               int recoveredValue40 = (recoveredValue39 + 1);
               arg1[0] = recoveredValue40;
               int recoveredValue41 = com.spire.presentation.packages.sprtyda.spr_u2507__u215E_((com.spire.presentation.packages.sprghha)(recoveredValue4), (java.lang.String)(arg0), (int)(recoveredValue40));
               arg1[0] = recoveredValue41;
               int recoveredValue42 = arg1[0];
               int recoveredValue43 = (recoveredValue42 + 1);
               arg1[0] = recoveredValue43;
               int[] recoveredValue44 = (int[])(arg1);
               recoveredValue5 = recoveredValue44;
               continue looprecoveredValue6;
               }
               default: {
               int recoveredValue45 = arg1[0];
               char recoveredValue46 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue45));
               com.spire.presentation.packages.sprghha recoveredValue47 = ((com.spire.presentation.packages.sprghha)(recoveredValue4)).spr_u257D__u2523_((char)(recoveredValue46));
               int recoveredValue48 = arg1[0];
               int recoveredValue49 = (recoveredValue48 + 1);
               arg1[0] = recoveredValue49;
               int[] recoveredValue50 = (int[])(arg1);
               recoveredValue5 = recoveredValue50;
               continue looprecoveredValue6;
               }
            }
         }
      }
   }

   private static com.spire.presentation.packages.sprzyda spr_u2517__u215F_(java.lang.String arg0, int[] arg1) {
      java.lang.String recoveredValue0 = (java.lang.String)(arg0);
      looprecoveredValue1: while (true) {
         int recoveredValue2 = arg1[0];
         char recoveredValue3 = ((java.lang.String)(recoveredValue0)).charAt((int)(recoveredValue2));
         if (recoveredValue3 != 32) {
            int recoveredValue4 = arg1[0];
            int recoveredValue5 = com.spire.presentation.packages.sprraia.spr_u2538__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (char)((char)(61)), (int)(recoveredValue4));
            int recoveredValue6 = recoveredValue5;
            if (!(recoveredValue5 != -1)) {
               java.lang.String recoveredValue7 = "]\"3,g9a$q8g(3+|8})=";
               java.lang.String recoveredValue8 = com.spire.presentation.packages.sprnwj.spr_u2156__u201C_((java.lang.String)(recoveredValue7));
               java.lang.Object[] recoveredValue9 = new java.lang.Object[0];
               java.lang.String recoveredValue10 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue8), (java.lang.Object[])(recoveredValue9));
               java.lang.String recoveredValue11 = recoveredValue10;
               com.spire.presentation.packages.sprrpha recoveredValue13 = new com.spire.presentation.packages.sprrpha((java.lang.String)(recoveredValue11));
               throw recoveredValue13;
            }
            int recoveredValue14 = arg1[0];
            int recoveredValue15 = arg1[0];
            int recoveredValue16 = (recoveredValue6 - recoveredValue15);
            java.lang.String recoveredValue17 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue14), (int)(recoveredValue16));
            java.lang.String recoveredValue18 = recoveredValue17;
            com.spire.presentation.packages.sprzyda recoveredValue19 = com.spire.presentation.packages.sprtyda.spr_u2525__u215F_((java.lang.String)(recoveredValue17));
            com.spire.presentation.packages.sprzyda recoveredValue20 = recoveredValue19;
            if (!(recoveredValue19 != null)) {
               java.lang.String recoveredValue21 = "/\u0012\u0011\u0012\u0015\u000b\u0014\\\u001b\b\u000e\u000e\u0013\u001e\u000f\b\u001f\\]\u0007J\u0001]R";
               java.lang.String recoveredValue22 = com.spire.presentation.packages.sprgnz.spr_u2156__u201C_((java.lang.String)(recoveredValue21));
               java.lang.Object[] recoveredValue23 = new java.lang.Object[0];
               java.lang.String recoveredValue24 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue22), (java.lang.Object[])(recoveredValue23));
               java.lang.String recoveredValue25 = recoveredValue24;
               java.lang.Object[] recoveredValue27;
               java.lang.String recoveredValue28;
               com.spire.presentation.packages.sprrpha recoveredValue29 = new com.spire.presentation.packages.sprrpha((switch (0) { default -> {
                  recoveredValue27 = new java.lang.Object[1];
                  ((java.lang.Object[])(recoveredValue27))[0] = recoveredValue18;
                  recoveredValue28 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue25), (java.lang.Object[])(recoveredValue27));
                  yield (java.lang.String)(recoveredValue28);
               } }));
               throw recoveredValue29;
            }
            int recoveredValue30 = (recoveredValue6 + 1);
            arg1[0] = recoveredValue30;
            return (com.spire.presentation.packages.sprzyda)(recoveredValue20);
         } else {
            int recoveredValue31 = arg1[0];
            int recoveredValue32 = ((java.lang.String)(arg0)).length();
            if (recoveredValue31 >= recoveredValue32) {
               int recoveredValue33 = arg1[0];
               int recoveredValue34 = com.spire.presentation.packages.sprraia.spr_u2538__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (char)((char)(61)), (int)(recoveredValue33));
               int recoveredValue35 = recoveredValue34;
               if (!(recoveredValue34 != -1)) {
                  java.lang.String recoveredValue36 = "]\"3,g9a$q8g(3+|8})=";
                  java.lang.String recoveredValue37 = com.spire.presentation.packages.sprnwj.spr_u2156__u201C_((java.lang.String)(recoveredValue36));
                  java.lang.Object[] recoveredValue38 = new java.lang.Object[0];
                  java.lang.String recoveredValue39 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue37), (java.lang.Object[])(recoveredValue38));
                  java.lang.String recoveredValue40 = recoveredValue39;
                  com.spire.presentation.packages.sprrpha recoveredValue42 = new com.spire.presentation.packages.sprrpha((java.lang.String)(recoveredValue40));
                  throw recoveredValue42;
               }
               int recoveredValue43 = arg1[0];
               int recoveredValue44 = arg1[0];
               int recoveredValue45 = (recoveredValue35 - recoveredValue44);
               java.lang.String recoveredValue46 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue43), (int)(recoveredValue45));
               java.lang.String recoveredValue47 = recoveredValue46;
               com.spire.presentation.packages.sprzyda recoveredValue48 = com.spire.presentation.packages.sprtyda.spr_u2525__u215F_((java.lang.String)(recoveredValue46));
               com.spire.presentation.packages.sprzyda recoveredValue49 = recoveredValue48;
               if (!(recoveredValue48 != null)) {
                  java.lang.String recoveredValue50 = "/\u0012\u0011\u0012\u0015\u000b\u0014\\\u001b\b\u000e\u000e\u0013\u001e\u000f\b\u001f\\]\u0007J\u0001]R";
                  java.lang.String recoveredValue51 = com.spire.presentation.packages.sprgnz.spr_u2156__u201C_((java.lang.String)(recoveredValue50));
                  java.lang.Object[] recoveredValue52 = new java.lang.Object[0];
                  java.lang.String recoveredValue53 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue51), (java.lang.Object[])(recoveredValue52));
                  java.lang.String recoveredValue54 = recoveredValue53;
                  java.lang.Object[] recoveredValue56;
                  java.lang.String recoveredValue57;
                  com.spire.presentation.packages.sprrpha recoveredValue58 = new com.spire.presentation.packages.sprrpha((switch (0) { default -> {
                     recoveredValue56 = new java.lang.Object[1];
                     ((java.lang.Object[])(recoveredValue56))[0] = recoveredValue47;
                     recoveredValue57 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue54), (java.lang.Object[])(recoveredValue56));
                     yield (java.lang.String)(recoveredValue57);
                  } }));
                  throw recoveredValue58;
               }
               int recoveredValue59 = (recoveredValue35 + 1);
               arg1[0] = recoveredValue59;
               return (com.spire.presentation.packages.sprzyda)(recoveredValue49);
            } else {
               int recoveredValue60 = arg1[0];
               int recoveredValue61 = (recoveredValue60 + 1);
               arg1[0] = recoveredValue61;
               java.lang.String recoveredValue62 = (java.lang.String)(arg0);
               recoveredValue0 = recoveredValue62;
               continue looprecoveredValue1;
            }
         }
      }
   }

   private static com.spire.presentation.packages.sprzyda spr_u2525__u215F_(java.lang.String arg0) {
      com.spire.presentation.packages.sprvfja recoveredValue0 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprraia.spr_u2019__u222B__uFEFF__u2014_((java.lang.String)(arg0), (com.spire.presentation.packages.sprvfja)(recoveredValue0));
      java.lang.String recoveredValue2 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue1));
      java.lang.String recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprusca recoveredValue4 = com.spire.presentation.packages.sprtyda.spr_u2019_;
      int recoveredValue5 = ((com.spire.presentation.packages.sprusca)(recoveredValue4)).spr_u2327__u2157_((java.lang.String)(recoveredValue3));
      switch (recoveredValue5) {
         case 0: {
         com.spire.presentation.packages.sprqvda recoveredValue7 = new com.spire.presentation.packages.sprqvda();
         return (com.spire.presentation.packages.sprzyda)(recoveredValue7);
         }
         case 1: {
         com.spire.presentation.packages.sprfxda recoveredValue9 = new com.spire.presentation.packages.sprfxda();
         return (com.spire.presentation.packages.sprzyda)(recoveredValue9);
         }
         case 2: {
         com.spire.presentation.packages.sprdtda recoveredValue11 = new com.spire.presentation.packages.sprdtda();
         return (com.spire.presentation.packages.sprzyda)(recoveredValue11);
         }
         case 3: {
         com.spire.presentation.packages.sprhxda recoveredValue13 = new com.spire.presentation.packages.sprhxda();
         return (com.spire.presentation.packages.sprzyda)(recoveredValue13);
         }
         case 4: {
         com.spire.presentation.packages.sprawda recoveredValue15 = new com.spire.presentation.packages.sprawda();
         return (com.spire.presentation.packages.sprzyda)(recoveredValue15);
         }
         case 5: case 6: {
         com.spire.presentation.packages.sprqwda recoveredValue17 = new com.spire.presentation.packages.sprqwda();
         return (com.spire.presentation.packages.sprzyda)(recoveredValue17);
         }
         case 7: {
         com.spire.presentation.packages.sprzsda recoveredValue19 = new com.spire.presentation.packages.sprzsda();
         return (com.spire.presentation.packages.sprzyda)(recoveredValue19);
         }
         case 8: {
         com.spire.presentation.packages.sprwbea recoveredValue21 = new com.spire.presentation.packages.sprwbea();
         return (com.spire.presentation.packages.sprzyda)(recoveredValue21);
         }
         case 9: {
         com.spire.presentation.packages.sprgsda recoveredValue23 = new com.spire.presentation.packages.sprgsda();
         return (com.spire.presentation.packages.sprzyda)(recoveredValue23);
         }
         case 10: {
         com.spire.presentation.packages.spryuda recoveredValue25 = new com.spire.presentation.packages.spryuda();
         return (com.spire.presentation.packages.sprzyda)(recoveredValue25);
         }
         case 11: {
         com.spire.presentation.packages.sprfrda recoveredValue27 = new com.spire.presentation.packages.sprfrda();
         return (com.spire.presentation.packages.sprzyda)(recoveredValue27);
         }
         case 12: {
         com.spire.presentation.packages.sprjsda recoveredValue29 = new com.spire.presentation.packages.sprjsda();
         return (com.spire.presentation.packages.sprzyda)(recoveredValue29);
         }
         case 13: {
         com.spire.presentation.packages.sprkbea recoveredValue31 = new com.spire.presentation.packages.sprkbea();
         return (com.spire.presentation.packages.sprzyda)(recoveredValue31);
         }
         case 14: {
         com.spire.presentation.packages.sprrxda recoveredValue33 = new com.spire.presentation.packages.sprrxda();
         return (com.spire.presentation.packages.sprzyda)(recoveredValue33);
         }
         default: {
         java.lang.String recoveredValue34 = "\u0002Z\t=";
         java.lang.String recoveredValue35 = com.spire.presentation.packages.sprnwj.spr_u2156__u201C_((java.lang.String)(recoveredValue34));
         boolean recoveredValue36 = com.spire.presentation.packages.sprraia.spr_u2521__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue3), (java.lang.String)(recoveredValue35));
         if (!((recoveredValue36 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprvbea recoveredValue39 = new com.spire.presentation.packages.sprvbea((java.lang.String)((com.spire.presentation.packages.sprraia.spr_u2545__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue3), (int)(4)))));
            return (com.spire.presentation.packages.sprzyda)(recoveredValue39);
         }
         boolean recoveredValue40 = com.spire.presentation.packages.sprtyda.spr_u253D__u215E_((java.lang.String)(recoveredValue3));
         if (!((recoveredValue40 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprvbea recoveredValue42 = new com.spire.presentation.packages.sprvbea((java.lang.String)(recoveredValue3));
            return (com.spire.presentation.packages.sprzyda)(recoveredValue42);
         }
         return (com.spire.presentation.packages.sprzyda)(null);
         }
      }
   }

   private static int spr_u2507__u215E_(com.spire.presentation.packages.sprghha arg0, java.lang.String arg1, int arg2) {
      char recoveredValue0 = ((java.lang.String)(arg1)).charAt((int)(arg2));
      switch (recoveredValue0) {
         case 34: case 35: case 43: case 44: case 59: case 60: case 61: case 62: case 92: {
         com.spire.presentation.packages.sprghha recoveredValue1 = (com.spire.presentation.packages.sprghha)(arg0);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprghha recoveredValue3 = (com.spire.presentation.packages.sprghha)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               char recoveredValue4 = ((java.lang.String)(arg1)).charAt((int)(arg2));
               com.spire.presentation.packages.sprghha recoveredValue5 = ((com.spire.presentation.packages.sprghha)(recoveredValue1)).spr_u257D__u2523_((char)(recoveredValue4));
               return (int)(arg2);
            }
         }
         }
         default: {
         int recoveredValue6 = ((java.lang.String)(arg1)).length();
         int recoveredValue7 = (recoveredValue6 - 2);
         if (!(arg2 < recoveredValue7)) {
            java.lang.String recoveredValue8 = "7\u001d\u0016\u001a\u0015\u000e\u0017\u0019\u001e\\\u001f\u000f\u0019\u001d\n\u0019\u001e\\\f\u001d\u0016\t\u001f\\]\u0007J\u0001]R";
            java.lang.String recoveredValue9 = com.spire.presentation.packages.sprgnz.spr_u2156__u201C_((java.lang.String)(recoveredValue8));
            java.lang.Object[] recoveredValue10 = new java.lang.Object[0];
            java.lang.String recoveredValue11 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue9), (java.lang.Object[])(recoveredValue10));
            java.lang.String recoveredValue12 = recoveredValue11;
            java.lang.Object[] recoveredValue14;
            java.lang.String recoveredValue15;
            java.lang.String recoveredValue16;
            com.spire.presentation.packages.sprrpha recoveredValue17 = new com.spire.presentation.packages.sprrpha((switch (0) { default -> {
               recoveredValue14 = new java.lang.Object[1];
               recoveredValue15 = com.spire.presentation.packages.sprraia.spr_u2545__u222B__uFEFF__u2014_((java.lang.String)(arg1), (int)(arg2));
               ((java.lang.Object[])(recoveredValue14))[0] = recoveredValue15;
               recoveredValue16 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue12), (java.lang.Object[])(recoveredValue14));
               yield (java.lang.String)(recoveredValue16);
            } }));
            throw recoveredValue17;
         }
         int[] recoveredValue18 = new int[1];
         recoveredValue18[0] = arg2;
         int[] recoveredValue19 = recoveredValue18;
         java.lang.String recoveredValue20 = com.spire.presentation.packages.sprtyda.spr_u3181__u215E_((java.lang.String)(arg1), (int[])(recoveredValue19));
         com.spire.presentation.packages.sprghha recoveredValue21 = ((com.spire.presentation.packages.sprghha)(arg0)).spr_u253F__u2523_((java.lang.String)(recoveredValue20));
         int recoveredValue22 = recoveredValue19[0];
         int recoveredValue23 = recoveredValue22;
         return (int)(recoveredValue23);
         }
      }
   }

   private static int spr_u21AE__u215F_(com.spire.presentation.packages.sprghha arg0, java.lang.String arg1, int arg2) {
      int recoveredValue0 = arg2;
      int recoveredValue1 = (int)(arg2);
      int recoveredValue2 = (int)(arg2);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((java.lang.String)(arg1)).length();
         if (recoveredValue2 > recoveredValue4) {
            java.lang.String recoveredValue5 = "1\u001b\u0010\u001c\u0013\b\u0011\u001f\u0018Z\r\u000f\u0013\u000e\u0019\u001e\\\f\u001d\u0016\t\u001f\\]\u0007J\u0001]R";
            java.lang.String recoveredValue6 = com.spire.presentation.packages.sprgnz.spr_u2156__u201C_((java.lang.String)(recoveredValue5));
            java.lang.Object[] recoveredValue7 = new java.lang.Object[0];
            java.lang.String recoveredValue8 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue6), (java.lang.Object[])(recoveredValue7));
            java.lang.String recoveredValue9 = recoveredValue8;
            java.lang.Object[] recoveredValue11;
            java.lang.String recoveredValue12;
            java.lang.String recoveredValue13;
            com.spire.presentation.packages.sprrpha recoveredValue14 = new com.spire.presentation.packages.sprrpha((switch (0) { default -> {
               recoveredValue11 = new java.lang.Object[1];
               recoveredValue12 = com.spire.presentation.packages.sprraia.spr_u2545__u222B__uFEFF__u2014_((java.lang.String)(arg1), (int)(recoveredValue0));
               ((java.lang.Object[])(recoveredValue11))[0] = recoveredValue12;
               recoveredValue13 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue9), (java.lang.Object[])(recoveredValue11));
               yield (java.lang.String)(recoveredValue13);
            } }));
            throw recoveredValue14;
         } else {
            char recoveredValue15 = ((java.lang.String)(arg1)).charAt((int)(recoveredValue1));
            switch (recoveredValue15) {
               case 34: {
               int recoveredValue16 = (int)(recoveredValue1);
               looprecoveredValue17: while (true) {
                  if (0 != 0) {
                     int recoveredValue18 = (int)(recoveredValue16);
                     recoveredValue16 = recoveredValue18;
                     continue looprecoveredValue17;
                  } else {
                     return (int)(recoveredValue16);
                  }
               }
               }
               case 92: {
               int recoveredValue19 = com.spire.presentation.packages.sprtyda.spr_u2507__u215E_((com.spire.presentation.packages.sprghha)(arg0), (java.lang.String)(arg1), (int)(recoveredValue1));
               return (int)(recoveredValue19);
               }
               default: {
               int recoveredValue20 = recoveredValue1 + (1);
               char recoveredValue21 = ((java.lang.String)(arg1)).charAt((int)(recoveredValue1));
               com.spire.presentation.packages.sprghha recoveredValue22 = ((com.spire.presentation.packages.sprghha)(arg0)).spr_u257D__u2523_((char)(recoveredValue21));
               int recoveredValue23 = (int)(recoveredValue20);
               int recoveredValue24 = (int)(recoveredValue20);
               recoveredValue1 = recoveredValue23;
               recoveredValue2 = recoveredValue24;
               continue looprecoveredValue3;
               }
            }
         }
      }
   }

   private static boolean spr_u253D__u215E_(java.lang.String arg0) {
      try {
         com.spire.presentation.packages.sprosda recoveredValue0 = com.spire.presentation.packages.sprvuda.spr_u222B__u215E_((java.lang.String)(arg0));
         com.spire.presentation.packages.sprosda recoveredValue1 = recoveredValue0;
         byte recoveredValue2 = ((com.spire.presentation.packages.sprosda)(recoveredValue0)).spr_u232E__u00AC_();
         if (!(recoveredValue2 != 6)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      } catch (java.lang.Exception recoveredValue3) {
         return ((0 & 1) != 0);
      }
   }
}
