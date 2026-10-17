package com.spire.presentation.packages;

@sprtea
public class sprsaaa {
   private static final sprusca spr_u2031_;

   public static sprpdja spr_u250C__u2505_/* $VF was: spr┌┅ */(sprlnga sprlnga) throws Exception {
      sprpdja sprpdja = new sprpdja();
      sprnmga a = spr_u215A__u2504_/* $VF was: spr⅚┄ */(sprpdja, sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */());
      a.spr_u2593__u25A8_/* $VF was: spr▓▨ */(sprlnga, false);
      a.spr_u222D__u00AE_/* $VF was: spr∭® */();
      sprpdja.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      return sprpdja;
   }

      public static void spr_u253D__u25A0_(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.spreen arg1) throws java.lang.Exception {
      if (!(arg0 != null)) {
         java.lang.NullPointerException recoveredValue2 = new java.lang.NullPointerException((java.lang.String)(("source")));
         throw recoveredValue2;
      }
      if (!(arg1 != null)) {
         java.lang.NullPointerException recoveredValue5 = new java.lang.NullPointerException((java.lang.String)(("destination")));
         throw recoveredValue5;
      }
      int recoveredValue6 = 32768;
      byte[] recoveredValue7 = new byte[32768];
      byte[] recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.spreen recoveredValue9 = (com.spire.presentation.packages.spreen)(arg0);
      looprecoveredValue10: while (true) {
         int recoveredValue11 = ((com.spire.presentation.packages.spreen)(recoveredValue9)).spr_u2586__u00AC_((byte[])(recoveredValue8), (int)(0), (int)(recoveredValue6));
         int recoveredValue12 = recoveredValue11;
         if (recoveredValue11 <= 0) {
            return;
         } else {
            ((com.spire.presentation.packages.spreen)(arg1)).spr_u215F__u00A9_((byte[])(recoveredValue8), (int)(0), (int)(recoveredValue12));
            com.spire.presentation.packages.spreen recoveredValue13 = (com.spire.presentation.packages.spreen)(arg0);
            recoveredValue9 = recoveredValue13;
            continue looprecoveredValue10;
         }
      }
   }


   public static sprlnga spr_u3020__u2504_/* $VF was: spr〠┄ */(spreen spreen) throws Exception {
      return spr_u2154__u2504_/* $VF was: spr⅔┄ */(spreen, true);
   }

   @sprtea
   public static byte[] spr_u2157__u25A0_/* $VF was: spr⅗■ */(String s) {
      if (sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s = s.replace(" ", "").replace("\r", "").replace("\n", ""))) {
         return null;
      }

      sprvrx sprvrx = new sprvrx();
      int i = 0;
      int j = s.length();

      for (int k = i; k < j; k = i) {
         char c0 = spr_u252D__u25A1_/* $VF was: spr┭□ */(s.charAt(i), s.charAt(i + 1));
         i += 2;
         sprvrx.add((byte)c0);
      }

      return spr_u2538__u25A0_/* $VF was: spr┸■ */(sprvrx.toArray());
   }

   @sprtea
   public static char[] spr_u257E__u25A1_/* $VF was: spr╾□ */(sprujo sprujo, boolean i, int j) throws Exception {
      byte[] abyte = sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(i ? j * 2 : j);
      return i
         ? sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u2449__u215C_/* $VF was: spr⑉⅜ */(abyte)
         : sprszca.spr_u2545__u215C_/* $VF was: spr╅⅜ */(1252).spr_u2449__u215C_/* $VF was: spr⑉⅜ */(abyte);
   }

   public static spreen spr_u2511__u2502_/* $VF was: spr┑│ */(spreen spreen) throws Exception {
      spreen spreenx = new sprpdja((int)spreen.spr_u2031__u2013_/* $VF was: spr‱– */());
      long a = spreen.spr_u25A6_/* $VF was: spr▦ */();
      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      spr_u253D__u25A0_/* $VF was: spr┽■ */(spreen, spreenx);
      spreenx.spr_u25CF__u2501_/* $VF was: spr●━ */(a);
      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(a);
      return spreenx;
   }

   @sprtea
   public static sprgtja spr_u251C__u25A1_/* $VF was: spr├□ */(double d0) {
      if (d0 < 61.0) {
         d0++;
      }

      return sprgtja.spr_u2551__u2440__uFEFF__u2014_/* $VF was: spr║⑀﻿— */(d0);
   }

   @sprtea
   public static boolean spr_u232E__u2508_/* $VF was: spr⌮┈ */(int i) {
      return i == 9 || i == 10 || i == 13 || i >= 32 && i <= 55295 || i >= 57344 && i <= 65533 || i >= 65536 && i <= 1114111;
   }

   @sprtea
   public static boolean spr_u257F__u25A1_/* $VF was: spr╿□ */(char i) {
      return i == 9;
   }

   @sprtea
   public static byte[] spr_u25A2__u2516_/* $VF was: spr▢┖ */(spreen spreen) throws Exception {
      if (spreen == null) {
         throw new NullPointerException(sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("e#u\u0002b#s0{"));
      }

      byte[] abyte1 = new byte[(int)spreen.spr_u2031__u2013_/* $VF was: spr‱– */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprpdja sprpdja = new sprpdja(abyte);

      try {
         spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
         spr_u253D__u25A0_/* $VF was: spr┽■ */(spreen, sprpdja);
         return abyte;
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   @sprtea
   public static boolean spr_u203C__u25A1_/* $VF was: spr‼□ */(char i) {
      return spr_u25A6__u252A_/* $VF was: spr▦┪ */((char)i) || spr_u222E__u25A1_/* $VF was: spr∮□ */((char)i);
   }

   public static sprlnga spr_u2154__u2504_/* $VF was: spr⅔┄ */(spreen spreen, boolean i) throws Exception {
      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      sprlnga sprlnga = com.spire.presentation.packages.sprlnga.spr_u2546__u2030__uFEFF__u2014_/* $VF was: spr╆‰﻿— */(spreen);
      if (i) {
         sprlnga sprlngax = sprlnga;

         while (sprlngax.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
            sprlngax = sprlnga;
            sprlnga.spr_u00A7_/* $VF was: spr§ */();
         }
      }

      return sprlnga;
   }

   @sprtea
   public static int spr_u253A__u25A1_/* $VF was: spr┺□ */(String s) {
      int i = 0;
      int a;
      if (!sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s)) {
         for (int k = a = 0; k < s.length(); k = ++a) {
            if ((i = spr_u2583__u25A0_/* $VF was: spr▃■ */(s.charAt(a))) != 0 && i != 255) {
               return i;
            }
         }
      }

      return i;
   }

   @sprtea
   public static String spr_u25A8__u25A0_/* $VF was: spr▨■ */(int i) {
      switch (i) {
         case 1:

            return spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("SANGsANG");
         case 2:
            return "thickThin";
         case 3:
            return "thinThick";
         case 4:
            return sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("%~8u:T4b&s4x\u0005~8x");
         default:
            return null;
      }
   }

   public static sprnmga spr_u215A__u2504_/* $VF was: spr⅚┄ */(spreen spreen, sprszca sprszca) {
      sprvmga a = new sprvmga();
      a.spr_u2585__u2515_/* $VF was: spr▅┕ */(sprszca);
      return sprnmga.spr_u2557__u2030__uFEFF__u2014_/* $VF was: spr╗‰﻿— */(spreen, a);
   }

   public static void spr_u253D__u2505_/* $VF was: spr┽┅ */(sprlnga sprlnga) {
      if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
         sprlnga sprlngax = sprlnga;

         while (sprlngax.spr_u2586__u2122_/* $VF was: spr▆™ */() == 13) {
            sprlngax = sprlnga;
            sprlnga.spr_u00A7_/* $VF was: spr§ */();
         }
      }
   }

   @sprtea
   public static String spr_u25D0__u25A0_/* $VF was: spr◐■ */(int i) {
      switch (i) {
         case 2:

            return spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\u0007\u0018");
         case 3:
         case 4:
         case 5:
         default:
            return null;
         case 6:
            return "dash";
         case 7:
            return sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("=y?q\u0015w\"~");
         case 8:
            return "dashDot";
         case 9:
            return spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("EHG@mFZOmH]");
         case 10:
            return sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("=y?q\u0015w\"~\u0015y%R>b");
      }
   }

   @sprtea
   public static boolean spr_u2523__u25A1_/* $VF was: spr┣□ */(char i) {
      return i >= 65280 && i <= 65519;
   }

   @sprtea
   public static int spr_u2506__u25A1_/* $VF was: spr┆□ */(int i) {
      if (i >= 0 && i <= 255) {
         return 0;
      } else if (i >= 11904 && i <= 55215) {
         return 1;
      } else if (i >= 63744 && i <= 64255) {
         return 1;
      } else if (i >= 65280 && i <= 65519) {
         return 1;
      } else if (i >= 1424 && i <= 3583) {
         return 2;
      } else if (i >= 64285 && i <= 64335) {
         return 2;
      } else {
         return (i < 64336 || i > 65023) && (i < 65136 || i > 65279) ? 255 : 2;
      }
   }

   @sprtea
   public static double spr_u2582__u25A1_/* $VF was: spr▂□ */(sprgtja sprgtja) {
      double a;
      if ((a = sprgtja.spr_u25A6__u233E__uFEFF__u2014_/* $VF was: spr▦⌾﻿— */()) < 61.0) {
         a--;
      }

      return a;
   }

   @sprtea
   public static int spr_u3027__u25A0_/* $VF was: spr〧■ */(String s) {
      switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:
         case 1:

            return 2;
         case 2:
            return 6;
         case 3:
            return 3;
         case 4:
            return 7;
         case 5:
            return 9;
         case 6:
            return 10;
         default:
            return 0;
      }
   }

   @sprtea
   public static int spr_u250B__u25A1_/* $VF was: spr┋□ */(int i) {
      switch (i) {
         case 0:

            return 1;
         case 1:
            return 3;
         case 2:
            return 15;
         case 3:
            return 14;
         case 4:
            return 10;
         default:
            return 0;
      }
   }

   static {
      String[] astring = new String[11];
      boolean flag = true;
      astring[0] = spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\u0007\u0018");
      astring[1] = "dot";
      astring[2] = "dash";
      astring[3] = "dashDot";
      astring[4] = sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("=y?q\u0015w\"~");
      astring[5] = spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("EHG@mFZOmH]");
      astring[6] = sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("=y?q\u0015w\"~\u0015y%R>b");
      astring[7] = spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("SANGsANG");
      astring[8] = "thinThick";
      astring[9] = "thickThin";
      astring[10] = sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("%~8u:T4b&s4x\u0005~8x");
      spr_u2031_ = new sprusca(astring);
   }

   public static sprnmga spr_u25A7__u2505_/* $VF was: spr▧┅ */(sprtbja sprtbja, boolean i) {
      sprvmga a = new sprvmga();
      a.spr_u2583__u2030__uFEFF__u2014_/* $VF was: spr▃‰﻿— */((boolean)i);
      return sprnmga.spr_u2511__u2030__uFEFF__u2014_/* $VF was: spr┑‰﻿— */(sprtbja, a);
   }

   @sprtea
   public static int spr_u233B__u25A1_/* $VF was: spr⌻□ */(String s) {
      switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 7:

            return 1;
         case 8:
            return 3;
         case 9:
            return 2;
         case 10:
            return 4;
         default:
            return 0;
      }
   }

   @sprtea
   public static boolean spr_u25A6__u252A_/* $VF was: spr▦┪ */(char i) {
      return Character.isLowerCase((char)i) || Character.isUpperCase((char)i);
   }

   @sprtea
   public static int spr_u2583__u25A0_/* $VF was: spr▃■ */(char i) {
      if (i >= 0 && i <= 255) {
         return 0;
      } else if (i >= 11904 && i <= 55215) {
         return 1;
      } else if (i >= 63744 && i <= 64255) {
         return 1;
      } else if (i >= 65280 && i <= 65519) {
         return 1;
      } else if (i >= 1424 && i <= 3583) {
         return 2;
      } else if (i >= 64285 && i <= 64335) {
         return 2;
      } else {
         return (i < 64336 || i > 65023) && (i < 65136 || i > 65279) ? 255 : 2;
      }
   }

   @sprtea
   public static int spr_u2546__u25A1_/* $VF was: spr╆□ */(String s, int i, sprfgja sprfgja, boolean j, boolean k) throws Exception {
      int a = (int)sprfgja.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      s = s != null ? s : "";
      if (s.length() > i) {
         s = s.substring(0, 0 + i);
      }

      if (j) {
         sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(s.length());
         sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u2557__u2513_/* $VF was: spr╗┓ */(s));
         if (k) {
            sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(0);
         }
      } else {
         int i1 = 255;
         int ax = (byte)Math.min(s.length(), i1) & 255;
         sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)ax);
         sprfgja.spr_u2581__u2513_/* $VF was: spr▁┓ */(sprszca.spr_u2545__u215C_/* $VF was: spr╅⅜ */(1252).spr_u2557__u2513_/* $VF was: spr╗┓ */(s), 0, ax);
         if (k) {
            sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)0);
         }
      }

      return (int)sprfgja.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() - a;
   }

   public static sprnmga spr_u2042__u2505_/* $VF was: spr⁂┅ */(sprtbja sprtbja) {
      sprvmga sprvmga = new sprvmga();
      return sprnmga.spr_u2511__u2030__uFEFF__u2014_/* $VF was: spr┑‰﻿— */(sprtbja, sprvmga);
   }

   @sprtea
   public static boolean spr_u222E__u25A1_/* $VF was: spr∮□ */(char i) {
      return Character.isDigit((char)i);
   }

   private static char spr_u252D__u25A1_(char arg0, char arg1) {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
      java.lang.String recoveredValue2 = java.lang.Character.toString((char)(arg0));
      java.lang.StringBuilder recoveredValue3 = ((java.lang.StringBuilder)(recoveredValue1)).insert((int)(0), (java.lang.String)(recoveredValue2));
      java.lang.StringBuilder recoveredValue4 = ((java.lang.StringBuilder)(recoveredValue3)).append((char)(arg1));
      java.lang.String recoveredValue5 = ((java.lang.StringBuilder)(recoveredValue4)).toString();
      byte recoveredValue6 = com.spire.presentation.packages.sprjcga.spr_u215F__u2159_((java.lang.String)(recoveredValue5), (int)(515));
      int recoveredValue7 = (recoveredValue6 & 255);
      char recoveredValue8 = (char)(recoveredValue7);
      return (char)(recoveredValue8);
   }

   private static byte[] spr_u2538__u25A0_(java.lang.Object[] arg0) {
      int recoveredValue0 = arg0.length;
      if (recoveredValue0 >= 0) {
         int recoveredValue1 = arg0.length;
         byte[] recoveredValue2 = new byte[recoveredValue1];
         byte[] recoveredValue3 = recoveredValue2;
         int recoveredValue4 = 0;
         int recoveredValue5 = (int)(recoveredValue4);
         int recoveredValue6 = (int)(0);
         looprecoveredValue7: while (true) {
            int recoveredValue8 = arg0.length;
            if (recoveredValue6 >= recoveredValue8) {
               return (byte[])(recoveredValue3);
            } else {
               java.lang.Object recoveredValue9 = arg0[recoveredValue5];
               java.lang.String recoveredValue10 = ((java.lang.Object)(recoveredValue9)).toString();
               byte[] recoveredValue11 = ((java.lang.String)(recoveredValue10)).getBytes();
               int recoveredValue12 = recoveredValue11.length;
               if (recoveredValue12 == 1) {
                  java.lang.String recoveredValue13 = ((java.lang.Object)(arg0)).toString();
                  byte[] recoveredValue14 = ((java.lang.String)(recoveredValue13)).getBytes();
                  byte recoveredValue15 = recoveredValue14[0];
                  int recoveredValue16 = recoveredValue5 + (1);
                  recoveredValue3[recoveredValue5] = recoveredValue15;
                  int recoveredValue17 = (int)(recoveredValue16);
                  int recoveredValue18 = (int)(recoveredValue16);
                  recoveredValue5 = recoveredValue17;
                  recoveredValue6 = recoveredValue18;
                  continue looprecoveredValue7;
               } else {
                  return (byte[])(null);
               }
            }
         }
      } else {
         return (byte[])(null);
      }
   }
}
