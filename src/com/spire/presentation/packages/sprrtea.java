package com.spire.presentation.packages;

public abstract class sprrtea {
   private final int spr_u2026_;
   private final int spr_u203C_;
   private final sprxhea spr_u201D_;
   private final int spr_u2031_;

   public static int[][] spr_u2528__u2122__uFEFF__u2014_/* $VF was: spr┨™﻿— */(sprxhea sprxhea) {
      int i = sprxhea.spr_u258F__u25A5_/* $VF was: spr▏▥ */();
      int j = 8 / i;
      int k = 256;
      byte b0 = 8;
      if (i == 16) {
         j = 1;
         k = 65536;
         b0 = 16;
      }

      int l = (int)sprrgga.spr_u258C__u2042__uFEFF__u2014_/* $VF was: spr▌⁂﻿— */(2.0, i);
      sprvna sprvna;
      if ((sprvna = sprxhea.spr_u2579__u2512_/* $VF was: spr╹┒ */()) == null) {
         throw new spreica(
            sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "59\u0004q\u0002>\r>\u0013q\f0\u0011q\b\"A?\u000e%A5\u00047\b?\u00045A8\u000fq\u00159\u0004q\u00110\r4\u0015%\b+\u00045A8\f0\u00064O"
            )
         );
      }

      if (sprvna.spr_u322F__u20E0__u2018_/* $VF was: spr㈯⃠‘ */() != l) {
         throw new spreica(sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014&;&%i:('i2'#;>,$i:<$=w*8'#(>'w{}c\u007f+>=$i',%i$(:9;,~i!(;<2:y"));
      }

      int[] aint = sprvna.spr_u2557__u2019_/* $VF was: spr╗’ */();
      boolean flag = i == 1 || i == 2 || i == 4 || i == 8 || i == 16;
      int[][] aint1;
      if (sprxhea.spr_u2536__u00A9__uFEFF__u2014_/* $VF was: spr┶©﻿— */() != 2 && flag) {
         int[][] aint3 = new int[k][];
         int k3 = 1;
         aint1 = aint3;
         int i2 = (1 << i) - 1;

         int j1;
         for (int k2 = j1 = 0; k2 < k; k2 = ++j1) {
            int l2 = 0;
            int[] aint5 = new int[j];
            boolean flag1 = true;
            aint1[j1] = aint5;

            for (int k1 = 0; l2 < j; l2 = k1) {
               int l1 = j1 >> b0 - (k1 + 1) * i & i2;
               int[] aint4 = aint1[j1];
               int j3 = k1;
               k3 = aint[l1];
               k1++;
               aint4[j3] = k3;
            }
         }
      } else {
         int[][] aint6 = new int[1][];
         int l3 = 1;
         aint1 = aint6;
         int j2 = 0;
         int[] aint7 = new int[l];
         boolean flag2 = true;
         aint6[0] = aint7;

         for (int i1 = 0; j2 < l; j2 = i1) {
            int[] aint2 = aint1[0];
            int i3 = i1;
            l3 = aint[i1];
            i1++;
            aint2[i3] = l3;
         }
      }

      return aint1;
   }

   public int spr_u2503__uFEFF__u2014_/* $VF was: spr┃﻿— */() {
      return this.spr_u203C_;
   }

   public com.spire.presentation.packages.sprxpa spr_u2023__u2122__uFEFF__u2014_(com.spire.presentation.packages.sprxhea arg0, int[][] arg1, com.spire.presentation.packages.sprcrfa arg2) {
      java.lang.Object recoveredValue0 = null;
      int recoveredValue1 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u25A2__u00A9__uFEFF__u2014_();
      switch (recoveredValue1) {
         case 0: case 1: case 3: {
         java.lang.Object recoveredValue2 = (java.lang.Object)((java.lang.Object)(recoveredValue0));
         com.spire.presentation.packages.sprrtea recoveredValue3 = (com.spire.presentation.packages.sprrtea)(this);
         looprecoveredValue4: while (true) {
            if (0 != 0) {
               java.lang.Object recoveredValue5 = (java.lang.Object)((java.lang.Object)(recoveredValue2));
               com.spire.presentation.packages.sprrtea recoveredValue6 = (com.spire.presentation.packages.sprrtea)(recoveredValue3);
               recoveredValue2 = recoveredValue5;
               recoveredValue3 = recoveredValue6;
               continue looprecoveredValue4;
            } else {
               com.spire.presentation.packages.sprcrfa recoveredValue7 = ((com.spire.presentation.packages.sprcrfa)(arg2)).spr_u215C__u2530_();
               com.spire.presentation.packages.sprxpa recoveredValue8 = recoveredValue3.spr_u2522__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[][])(arg1), (com.spire.presentation.packages.sprcrfa)(recoveredValue7));
               com.spire.presentation.packages.sprxpa recoveredValue9 = recoveredValue8;
               if (recoveredValue8 != null) {
                  return (com.spire.presentation.packages.sprxpa)(recoveredValue9);
               } else {
                  com.spire.presentation.packages.sprtrea recoveredValue15 = new com.spire.presentation.packages.sprtrea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg2)).spr_u215C__u2530_())));
                  com.spire.presentation.packages.sprtrea recoveredValue16 = recoveredValue15;
                  return (com.spire.presentation.packages.sprxpa)(recoveredValue16);
               }
            }
         }
         }
         case 2: {
         com.spire.presentation.packages.sprcrfa recoveredValue17 = ((com.spire.presentation.packages.sprcrfa)(arg2)).spr_u215C__u2530_();
         com.spire.presentation.packages.sprxpa recoveredValue18 = this.spr_u2519__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (com.spire.presentation.packages.sprcrfa)(recoveredValue17));
         com.spire.presentation.packages.sprxpa recoveredValue19 = recoveredValue18;
         if (recoveredValue18 != null) {
            return (com.spire.presentation.packages.sprxpa)(recoveredValue19);
         } else {
            com.spire.presentation.packages.sprtrea recoveredValue25 = new com.spire.presentation.packages.sprtrea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg2)).spr_u215C__u2530_())));
            com.spire.presentation.packages.sprtrea recoveredValue26 = recoveredValue25;
            return (com.spire.presentation.packages.sprxpa)(recoveredValue26);
         }
         }
         case 4: case 6: case 7: default: {
         if (recoveredValue0 != null) {
            return (com.spire.presentation.packages.sprxpa)((com.spire.presentation.packages.sprxpa)(recoveredValue0));
         } else {
            com.spire.presentation.packages.sprtrea recoveredValue32 = new com.spire.presentation.packages.sprtrea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg2)).spr_u215C__u2530_())));
            com.spire.presentation.packages.sprtrea recoveredValue33 = recoveredValue32;
            return (com.spire.presentation.packages.sprxpa)(recoveredValue33);
         }
         }
         case 5: {
         java.lang.String recoveredValue34 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_uFE34__u00AE__uFEFF__u2014_();
         if (recoveredValue34 != null) {
            if (recoveredValue0 != null) {
               return (com.spire.presentation.packages.sprxpa)((com.spire.presentation.packages.sprxpa)(recoveredValue0));
            } else {
               com.spire.presentation.packages.sprtrea recoveredValue40 = new com.spire.presentation.packages.sprtrea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg2)).spr_u215C__u2530_())));
               com.spire.presentation.packages.sprtrea recoveredValue41 = recoveredValue40;
               return (com.spire.presentation.packages.sprxpa)(recoveredValue41);
            }
         } else {
            com.spire.presentation.packages.sprcrfa recoveredValue42 = ((com.spire.presentation.packages.sprcrfa)(arg2)).spr_u215C__u2530_();
            com.spire.presentation.packages.sprxpa recoveredValue43 = this.spr_u3181__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (com.spire.presentation.packages.sprcrfa)(recoveredValue42));
            com.spire.presentation.packages.sprxpa recoveredValue44 = recoveredValue43;
            if (recoveredValue43 != null) {
               return (com.spire.presentation.packages.sprxpa)(recoveredValue44);
            } else {
               com.spire.presentation.packages.sprtrea recoveredValue50 = new com.spire.presentation.packages.sprtrea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg2)).spr_u215C__u2530_())));
               com.spire.presentation.packages.sprtrea recoveredValue51 = recoveredValue50;
               return (com.spire.presentation.packages.sprxpa)(recoveredValue51);
            }
         }
         }
         case 8: {
         com.spire.presentation.packages.sprcrfa recoveredValue52 = ((com.spire.presentation.packages.sprcrfa)(arg2)).spr_u215C__u2530_();
         com.spire.presentation.packages.sprxpa recoveredValue53 = this.spr_u2247__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (com.spire.presentation.packages.sprcrfa)(recoveredValue52));
         com.spire.presentation.packages.sprxpa recoveredValue54 = recoveredValue53;
         if (recoveredValue54 != null) {
            return (com.spire.presentation.packages.sprxpa)(recoveredValue54);
         } else {
            com.spire.presentation.packages.sprtrea recoveredValue60 = new com.spire.presentation.packages.sprtrea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg2)).spr_u215C__u2530_())));
            com.spire.presentation.packages.sprtrea recoveredValue61 = recoveredValue60;
            return (com.spire.presentation.packages.sprxpa)(recoveredValue61);
         }
         }
      }
   }

   public sprxhea spr_u253E__u2508_/* $VF was: spr┾┈ */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 5;
      int l1 = 2 << 3 ^ 4;
      int i2 = 4 << 4 ^ 2 << 2 ^ 1;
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

   public static void spr_u2120__u2122__uFEFF__u2014_/* $VF was: spr℠™﻿— */(byte[] abyte, int i, int j) {
      int k = j;

      while (true) {
         j--;
         if (k <= 0) {
            return;
         }

         int l = i;
         byte b0 = sprrnfa.spr_u2031_[abyte[i] & 0xFF];
         i++;
         abyte[l] = b0;
         k = j;
      }
   }

   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2026_;
   }

   public int spr_u252F__u00AE__uFEFF__u2014_/* $VF was: spr┯®﻿— */() {
      return spr_u2550__u2122__uFEFF__u2014_/* $VF was: spr═™﻿— */(this.spr_u201D_);
   }

   public sprrtea(sprxhea sprxhea, int i, int j) {
      if (sprxhea == null) {
         throw new sprkyja(sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("89# 8'$"));
      }

      if (sprxhea.spr_u258F__u25A5_/* $VF was: spr▏▥ */() == 0) {
         throw new IllegalArgumentException(
            sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\t4A3\b%\u0012q\u00114\u0013q\u00120\f!\r4A0\u00134A?\u000e%A5\u00047\b?\u00045O")
         );
      }

      if (sprxhea.spr_u2440__u00AE__uFEFF__u2014_/* $VF was: spr⑀®﻿— */() != 1) {
         throw new IllegalArgumentException(sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00069%.i4&9=>.\"&\":w9;(9(%i4&9/>.\";6=>&9i>:w:\"9'&%=2-w(#i#!2i:&:,9=y"));
      }

      this.spr_u203C_ = sprxhea.spr_u2503__uFEFF__u2014_/* $VF was: spr┃﻿— */();
      this.spr_u201D_ = sprxhea;
      this.spr_u2031_ = i;
      this.spr_u2026_ = j;
   }

   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u2031_;
   }

   public static int spr_u2550__u2122__uFEFF__u2014_/* $VF was: spr═™﻿— */(sprxhea sprxhea) {
      int i = (int)(sprxhea.spr_u257A__u00A9__uFEFF__u2014_/* $VF was: spr╺©﻿— */() & 4294967295L);
      long j;
      int k;
      if ((((j = sprxhea.spr_u252F__u00AE__uFEFF__u2014_/* $VF was: spr┯®﻿— */()) & 4294967295L) > 2147483647L ? (k = Integer.MAX_VALUE) : (k = (int)(j & 4294967295L))) == 0 || k > i) {
         k = i;
      }

      return k;
   }

   public static int[][] spr_uFEFF__u2014__u2122__uFEFF__u2014_(com.spire.presentation.packages.sprxhea arg0) {
      int[][] recoveredValue0 = (int[][])((java.lang.Object)(null));
      int[][] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u25A2__u00A9__uFEFF__u2014_();
      switch (recoveredValue2) {
         case 0: case 1: {
         com.spire.presentation.packages.sprxhea recoveredValue3 = (com.spire.presentation.packages.sprxhea)(arg0);
         looprecoveredValue4: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprxhea recoveredValue5 = (com.spire.presentation.packages.sprxhea)(recoveredValue3);
               recoveredValue3 = recoveredValue5;
               continue looprecoveredValue4;
            } else {
               int[][] recoveredValue6 = com.spire.presentation.packages.sprrtea.spr_u2026__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(recoveredValue3));
               int[][] recoveredValue7 = recoveredValue6;
               return (int[][])(recoveredValue6);
            }
         }
         }
         case 2: default: {
         return (int[][])(recoveredValue1);
         }
         case 3: {
         int[][] recoveredValue8 = com.spire.presentation.packages.sprrtea.spr_u2528__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0));
         int[][] recoveredValue9 = recoveredValue8;
         return (int[][])(recoveredValue9);
         }
      }
   }

   private com.spire.presentation.packages.sprxpa spr_u2247__u2122__uFEFF__u2014_(com.spire.presentation.packages.sprxhea arg0, com.spire.presentation.packages.sprcrfa arg1) {
      java.lang.Object recoveredValue0 = null;
      int[] recoveredValue1 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u215A__u250A_();
      int[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = recoveredValue1.length;
      if (recoveredValue3 < 3) {
         return (com.spire.presentation.packages.sprxpa)(recoveredValue0);
      } else {
         int recoveredValue4 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u25CF__u00AE__uFEFF__u2014_();
         if (recoveredValue4 != 0) {
            return (com.spire.presentation.packages.sprxpa)(recoveredValue0);
         } else {
            int recoveredValue5 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_();
            int recoveredValue6 = recoveredValue5;
            if (recoveredValue5 < 24) {
               com.spire.presentation.packages.sprmpea recoveredValue14 = new com.spire.presentation.packages.sprmpea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((this.spr_u2031_)), (int)((this.spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
               com.spire.presentation.packages.sprmpea recoveredValue15 = recoveredValue14;
               return (com.spire.presentation.packages.sprxpa)(recoveredValue15);
            } else {
               int recoveredValue16 = (recoveredValue6 % 8);
               if (recoveredValue16 != 0) {
                  com.spire.presentation.packages.sprmpea recoveredValue24 = new com.spire.presentation.packages.sprmpea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((this.spr_u2031_)), (int)((this.spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                  com.spire.presentation.packages.sprmpea recoveredValue25 = recoveredValue24;
                  return (com.spire.presentation.packages.sprxpa)(recoveredValue25);
               } else {
                  int recoveredValue26 = recoveredValue2[0];
                  int recoveredValue27 = (recoveredValue26 & 65535);
                  if (recoveredValue27 != 8) {
                     com.spire.presentation.packages.sprmpea recoveredValue35 = new com.spire.presentation.packages.sprmpea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((this.spr_u2031_)), (int)((this.spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                     com.spire.presentation.packages.sprmpea recoveredValue36 = recoveredValue35;
                     return (com.spire.presentation.packages.sprxpa)(recoveredValue36);
                  } else {
                     int recoveredValue37 = recoveredValue2[1];
                     int recoveredValue38 = (recoveredValue37 & 65535);
                     if (recoveredValue38 != 8) {
                        com.spire.presentation.packages.sprmpea recoveredValue46 = new com.spire.presentation.packages.sprmpea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((this.spr_u2031_)), (int)((this.spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                        com.spire.presentation.packages.sprmpea recoveredValue47 = recoveredValue46;
                        return (com.spire.presentation.packages.sprxpa)(recoveredValue47);
                     } else {
                        int recoveredValue48 = recoveredValue2[2];
                        int recoveredValue49 = (recoveredValue48 & 65535);
                        if (recoveredValue49 != 8) {
                           com.spire.presentation.packages.sprmpea recoveredValue57 = new com.spire.presentation.packages.sprmpea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((this.spr_u2031_)), (int)((this.spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                           com.spire.presentation.packages.sprmpea recoveredValue58 = recoveredValue57;
                           return (com.spire.presentation.packages.sprxpa)(recoveredValue58);
                        } else {
                           int recoveredValue59 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u2536__u00A9__uFEFF__u2014_();
                           if (recoveredValue59 != 2) {
                              com.spire.presentation.packages.sprvuea recoveredValue65 = new com.spire.presentation.packages.sprvuea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((this.spr_u2031_)), (int)((this.spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())));
                              com.spire.presentation.packages.sprvuea recoveredValue66 = recoveredValue65;
                              return (com.spire.presentation.packages.sprxpa)(recoveredValue65);
                           } else {
                              com.spire.presentation.packages.sprxwea recoveredValue72 = new com.spire.presentation.packages.sprxwea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((this.spr_u2031_)), (int)((this.spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())));
                              com.spire.presentation.packages.sprxwea recoveredValue73 = recoveredValue72;
                              return (com.spire.presentation.packages.sprxpa)(recoveredValue72);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private com.spire.presentation.packages.sprkoa spr_u251E__u2122__uFEFF__u2014_(com.spire.presentation.packages.sprxhea arg0, int[] arg1, double[] arg2) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u2536__u00A9__uFEFF__u2014_();
      if (recoveredValue0 != 2) {
         com.spire.presentation.packages.sprznea recoveredValue2 = new com.spire.presentation.packages.sprznea((int[])(arg1), (double[])(arg2));
         com.spire.presentation.packages.sprznea recoveredValue3 = recoveredValue2;
         return (com.spire.presentation.packages.sprkoa)(recoveredValue2);
      } else {
         com.spire.presentation.packages.sprkyea recoveredValue5 = new com.spire.presentation.packages.sprkyea((int[])(arg1), (double[])(arg2));
         com.spire.presentation.packages.sprkyea recoveredValue6 = recoveredValue5;
         return (com.spire.presentation.packages.sprkoa)(recoveredValue5);
      }
   }

   private double[] spr_u2243__u2122__uFEFF__u2014_(int[] arg0) {
      int recoveredValue0 = arg0.length;
      double[] recoveredValue1 = new double[recoveredValue0];
      double[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = recoveredValue2.length;
         if (recoveredValue5 >= recoveredValue7) {
            return (double[])(recoveredValue2);
         } else {
            int recoveredValue8 = arg0[recoveredValue4];
            double recoveredValue9 = (double)(recoveredValue8);
            double recoveredValue10 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(2.0D), (double)(recoveredValue9));
            double recoveredValue11 = (recoveredValue10 - 1.0D);
            double recoveredValue12 = (255.0D / recoveredValue11);
            int recoveredValue13 = recoveredValue4 + (1);
            recoveredValue2[recoveredValue4] = recoveredValue12;
            int recoveredValue14 = (int)(recoveredValue13);
            int recoveredValue15 = (int)(recoveredValue13);
            recoveredValue4 = recoveredValue14;
            recoveredValue5 = recoveredValue15;
            continue looprecoveredValue6;
         }
      }
   }

   private static int[][] spr_u2026__u00A7__uFEFF__u2014_(com.spire.presentation.packages.sprxhea arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_();
      int recoveredValue1 = recoveredValue0;
      double recoveredValue2 = (double)(recoveredValue1);
      double recoveredValue3 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(2.0D), (double)(recoveredValue2));
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (8 / recoveredValue1);
      int recoveredValue7 = recoveredValue6;
      double recoveredValue8 = 1.0D;
      int recoveredValue9 = 256;
      int recoveredValue10 = 8;
      int recoveredValue11 = 255;
      int recoveredValue20;
      double recoveredValue21;
      int recoveredValue22;
      int recoveredValue23;
      int recoveredValue24;
      joinrecoveredValue12: {
if (recoveredValue1 != 16) {
         recoveredValue20 = (int)(recoveredValue7);
recoveredValue21 = (double)(recoveredValue8);
recoveredValue22 = (int)(recoveredValue9);
recoveredValue23 = (int)(recoveredValue10);
recoveredValue24 = (int)(recoveredValue11);
         break joinrecoveredValue12;
      } else {
         double recoveredValue14 = 257.0D;
         int recoveredValue15 = 1;
         int recoveredValue16 = 65536;
         int recoveredValue17 = 16;
         int recoveredValue18 = 65536;
         recoveredValue20 = (int)(recoveredValue15);
recoveredValue21 = (double)(recoveredValue14);
recoveredValue22 = (int)(recoveredValue16);
recoveredValue23 = (int)(recoveredValue17);
recoveredValue24 = (int)(recoveredValue18);
         break joinrecoveredValue12;
      }
      }
      int[] recoveredValue25 = new int[recoveredValue5];
      int[] recoveredValue26 = recoveredValue25;
      double recoveredValue27 = (255.0D * recoveredValue21);
      double recoveredValue28 = -(recoveredValue27);
      int recoveredValue29 = (recoveredValue5 - 1);
      double recoveredValue30 = (double)(recoveredValue29);
      double recoveredValue31 = (recoveredValue28 / recoveredValue30);
      double recoveredValue32 = recoveredValue31;
      int recoveredValue33 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u25A2__u00A9__uFEFF__u2014_();
      int recoveredValue40;
      double recoveredValue41;
      joinrecoveredValue34: {
if (recoveredValue33 != 1) {
         recoveredValue40 = (int)(recoveredValue24);
recoveredValue41 = (double)(recoveredValue32);
         break joinrecoveredValue34;
      } else {
         int recoveredValue36 = 0;
         double recoveredValue37 = (recoveredValue32 * -1.0D);
         double recoveredValue38 = recoveredValue37;
         recoveredValue40 = (int)(recoveredValue36);
recoveredValue41 = (double)(recoveredValue38);
         break joinrecoveredValue34;
      }
      }
      double recoveredValue42 = (double)(recoveredValue40);
      double recoveredValue43 = recoveredValue42;
      int recoveredValue44 = 0;
      double recoveredValue45 = (double)(recoveredValue43);
      int recoveredValue46 = (int)(recoveredValue44);
      int recoveredValue47 = (int)(0);
      looprecoveredValue48: while (true) {
         if (recoveredValue47 >= recoveredValue5) {
            int recoveredValue56;
            joinrecoveredValue49: {
      if (recoveredValue1 == 1) {
               recoveredValue56 = (int)(1);
               break joinrecoveredValue49;
            } else {
               if (recoveredValue1 == 2) {
                  recoveredValue56 = (int)(1);
                  break joinrecoveredValue49;
               } else {
                  if (recoveredValue1 == 4) {
                     recoveredValue56 = (int)(1);
                     break joinrecoveredValue49;
                  } else {
                     if (recoveredValue1 == 8) {
                        recoveredValue56 = (int)(1);
                        break joinrecoveredValue49;
                     } else {
                        if (recoveredValue1 != 16) {
                           recoveredValue56 = (int)(0);
                           break joinrecoveredValue49;
                        } else {
                           recoveredValue56 = (int)(1);
                           break joinrecoveredValue49;
                        }
                     }
                  }
               }
            }
            }
            int recoveredValue57 = recoveredValue56;
            int recoveredValue58 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u2536__u00A9__uFEFF__u2014_();
            if (recoveredValue58 == 2) {
               int[][] recoveredValue59 = new int[1][];
               int[][] recoveredValue60 = recoveredValue59;
               ((java.lang.Object[])(recoveredValue59))[0] = recoveredValue26;
               return (int[][])(recoveredValue59);
            } else {
               if (!(recoveredValue57 != 0)) {
                  int[][] recoveredValue61 = new int[1][];
                  int[][] recoveredValue62 = recoveredValue61;
                  ((java.lang.Object[])(recoveredValue61))[0] = recoveredValue26;
                  return (int[][])(recoveredValue61);
               }
               int[][] recoveredValue63 = new int[recoveredValue22][];
               int[][] recoveredValue64 = recoveredValue63;
               int recoveredValue65 = (1 << recoveredValue1);
               int recoveredValue66 = (recoveredValue65 - 1);
               int recoveredValue67 = recoveredValue66;
               int recoveredValue68 = 0;
               int recoveredValue69 = (int)(recoveredValue68);
               int recoveredValue70 = (int)(0);
               looprecoveredValue71: while (true) {
                  if (recoveredValue70 >= recoveredValue22) {
                     return (int[][])(recoveredValue64);
                  } else {
                     int[] recoveredValue72 = new int[recoveredValue20];
                     ((java.lang.Object[])(recoveredValue64))[recoveredValue69] = recoveredValue72;
                     int recoveredValue73 = 0;
                     int recoveredValue74 = (int)(recoveredValue73);
                     int recoveredValue75 = (int)(0);
                     looprecoveredValue76: while (true) {
                        if (recoveredValue75 >= recoveredValue20) {
                           int recoveredValue77 = recoveredValue69 + (1);
                           int recoveredValue78 = (int)(recoveredValue77);
                           int recoveredValue79 = (int)(recoveredValue77);
                           recoveredValue69 = recoveredValue78;
                           recoveredValue70 = recoveredValue79;
                           continue looprecoveredValue71;
                        } else {
                           int recoveredValue80 = (recoveredValue74 + 1);
                           int recoveredValue81 = (recoveredValue80 * recoveredValue1);
                           int recoveredValue82 = (recoveredValue23 - recoveredValue81);
                           int recoveredValue83 = (recoveredValue69 >> recoveredValue82);
                           int recoveredValue84 = (recoveredValue83 & recoveredValue67);
                           int recoveredValue85 = recoveredValue84;
                           int[] recoveredValue86 = recoveredValue64[recoveredValue69];
                           int recoveredValue87 = recoveredValue26[recoveredValue85];
                           int recoveredValue88 = recoveredValue74 + (1);
                           recoveredValue86[recoveredValue74] = recoveredValue87;
                           int recoveredValue89 = (int)(recoveredValue88);
                           int recoveredValue90 = (int)(recoveredValue88);
                           recoveredValue74 = recoveredValue89;
                           recoveredValue75 = recoveredValue90;
                           continue looprecoveredValue76;
                        }
                     }
                  }
               }
            }
         } else {
            double recoveredValue91 = (recoveredValue45 / recoveredValue21);
            double recoveredValue92 = (recoveredValue91 + 0.5D);
            int recoveredValue93 = (int)(recoveredValue92);
            int recoveredValue94 = recoveredValue93;
            int recoveredValue95 = (recoveredValue93 << 8);
            int recoveredValue96 = (recoveredValue94 << 16);
            int recoveredValue97 = (recoveredValue95 | recoveredValue96);
            int recoveredValue98 = (recoveredValue97 | recoveredValue94);
            int recoveredValue99 = (recoveredValue98 | -16777216);
            int recoveredValue100 = recoveredValue99;
            recoveredValue26[recoveredValue46] = recoveredValue100;
            int recoveredValue101 = recoveredValue46 + (1);
            double recoveredValue102 = (recoveredValue45 + recoveredValue41);
            double recoveredValue103 = recoveredValue102;
            double recoveredValue104 = (double)(recoveredValue103);
            int recoveredValue105 = (int)(recoveredValue101);
            int recoveredValue106 = (int)(recoveredValue101);
            recoveredValue45 = recoveredValue104;
            recoveredValue46 = recoveredValue105;
            recoveredValue47 = recoveredValue106;
            continue looprecoveredValue48;
         }
      }
   }

   private com.spire.presentation.packages.sprxpa spr_u2522__u2122__uFEFF__u2014_(com.spire.presentation.packages.sprxhea arg0, int[][] arg1, com.spire.presentation.packages.sprcrfa arg2) {
      if (!(arg1 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprcmca.spr_u2156__u201C_((java.lang.String)(("\r$\u0015"))))));
         throw recoveredValue3;
      }
      java.lang.Object recoveredValue4 = null;
      int recoveredValue5 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_();
      if (!(recoveredValue5 != 16)) {
         int recoveredValue6 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u2536__u00A9__uFEFF__u2014_();
         if (!(recoveredValue6 != 2)) {
            com.spire.presentation.packages.spruvea recoveredValue13 = new com.spire.presentation.packages.spruvea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (int[])((arg1[0])), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg2)).spr_u215C__u2530_())));
            com.spire.presentation.packages.spruvea recoveredValue14 = recoveredValue13;
            return (com.spire.presentation.packages.sprxpa)(recoveredValue13);
         }
         com.spire.presentation.packages.sprvrea recoveredValue20 = new com.spire.presentation.packages.sprvrea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (int[][])(arg1), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg2)).spr_u215C__u2530_())));
         com.spire.presentation.packages.sprvrea recoveredValue21 = recoveredValue20;
         return (com.spire.presentation.packages.sprxpa)(recoveredValue20);
      }
      int recoveredValue22 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_();
      if (recoveredValue22 == 1) {
         int recoveredValue23 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u2536__u00A9__uFEFF__u2014_();
         if (!(recoveredValue23 != 2)) {
            com.spire.presentation.packages.sprksea recoveredValue30 = new com.spire.presentation.packages.sprksea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (int[])((arg1[0])), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg2)).spr_u215C__u2530_())));
            com.spire.presentation.packages.sprksea recoveredValue31 = recoveredValue30;
            return (com.spire.presentation.packages.sprxpa)(recoveredValue30);
         }
         com.spire.presentation.packages.sprgtea recoveredValue37 = new com.spire.presentation.packages.sprgtea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (int[][])(arg1), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg2)).spr_u215C__u2530_())));
         com.spire.presentation.packages.sprgtea recoveredValue38 = recoveredValue37;
         return (com.spire.presentation.packages.sprxpa)(recoveredValue37);
      } else {
         int recoveredValue39 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_();
         if (recoveredValue39 == 2) {
            int recoveredValue40 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u2536__u00A9__uFEFF__u2014_();
            if (!(recoveredValue40 != 2)) {
               com.spire.presentation.packages.sprksea recoveredValue47 = new com.spire.presentation.packages.sprksea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (int[])((arg1[0])), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg2)).spr_u215C__u2530_())));
               com.spire.presentation.packages.sprksea recoveredValue48 = recoveredValue47;
               return (com.spire.presentation.packages.sprxpa)(recoveredValue47);
            }
            com.spire.presentation.packages.sprgtea recoveredValue54 = new com.spire.presentation.packages.sprgtea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (int[][])(arg1), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg2)).spr_u215C__u2530_())));
            com.spire.presentation.packages.sprgtea recoveredValue55 = recoveredValue54;
            return (com.spire.presentation.packages.sprxpa)(recoveredValue54);
         } else {
            int recoveredValue56 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_();
            if (recoveredValue56 == 4) {
               int recoveredValue57 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u2536__u00A9__uFEFF__u2014_();
               if (!(recoveredValue57 != 2)) {
                  com.spire.presentation.packages.sprksea recoveredValue64 = new com.spire.presentation.packages.sprksea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (int[])((arg1[0])), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg2)).spr_u215C__u2530_())));
                  com.spire.presentation.packages.sprksea recoveredValue65 = recoveredValue64;
                  return (com.spire.presentation.packages.sprxpa)(recoveredValue64);
               }
               com.spire.presentation.packages.sprgtea recoveredValue71 = new com.spire.presentation.packages.sprgtea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (int[][])(arg1), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg2)).spr_u215C__u2530_())));
               com.spire.presentation.packages.sprgtea recoveredValue72 = recoveredValue71;
               return (com.spire.presentation.packages.sprxpa)(recoveredValue71);
            } else {
               int recoveredValue73 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_();
               if (!(recoveredValue73 != 8)) {
                  int recoveredValue74 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u2536__u00A9__uFEFF__u2014_();
                  if (!(recoveredValue74 != 2)) {
                     com.spire.presentation.packages.sprksea recoveredValue81 = new com.spire.presentation.packages.sprksea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (int[])((arg1[0])), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg2)).spr_u215C__u2530_())));
                     com.spire.presentation.packages.sprksea recoveredValue82 = recoveredValue81;
                     return (com.spire.presentation.packages.sprxpa)(recoveredValue81);
                  }
                  com.spire.presentation.packages.sprgtea recoveredValue88 = new com.spire.presentation.packages.sprgtea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (int[][])(arg1), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg2)).spr_u215C__u2530_())));
                  com.spire.presentation.packages.sprgtea recoveredValue89 = recoveredValue88;
                  return (com.spire.presentation.packages.sprxpa)(recoveredValue88);
               }
               int[] recoveredValue90 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u215A__u250A_();
               int[] recoveredValue91 = recoveredValue90;
               int recoveredValue92 = recoveredValue90.length;
               if (!(recoveredValue92 == 1)) {
                  java.lang.Object[] recoveredValue94;
                  java.lang.String recoveredValue95;
                  java.lang.String recoveredValue96;
                  int recoveredValue97;
                  java.lang.Integer recoveredValue98;
                  java.lang.String recoveredValue99;
                  java.lang.String recoveredValue100;
                  java.lang.String recoveredValue101;
                  com.spire.presentation.packages.spreica recoveredValue102 = new com.spire.presentation.packages.spreica((switch (0) { default -> {
                     recoveredValue94 = new java.lang.Object[3];
                     recoveredValue95 = "\u001d?,w.%(.:4(;,w*8%8;w*8'!,%=2;w:\"9'&%=$i8';0w:>'0%2i4!6'9,;gw\u000f8<9-w";
                     recoveredValue96 = com.spire.presentation.packages.sprjyy.spr_u2156__u201C_((java.lang.String)(recoveredValue95));
                     ((java.lang.Object[])(recoveredValue94))[0] = recoveredValue96;
                     recoveredValue97 = recoveredValue91.length;
                     recoveredValue98 = java.lang.Integer.valueOf((int)(recoveredValue97));
                     ((java.lang.Object[])(recoveredValue94))[1] = recoveredValue98;
                     recoveredValue99 = "q\u00029\u0000?\u000f4\r\"A8\u000f\"\u00154\u00005O";
                     recoveredValue100 = com.spire.presentation.packages.sprcmca.spr_u2156__u201C_((java.lang.String)(recoveredValue99));
                     ((java.lang.Object[])(recoveredValue94))[2] = recoveredValue100;
                     recoveredValue101 = com.spire.presentation.packages.sprraia.spr_u2531__u21C6__uFEFF__u2014_((java.lang.Object[])(recoveredValue94));
                     yield (java.lang.String)(recoveredValue101);
                  } }));
                  throw recoveredValue102;
               }
               int recoveredValue104;
               int recoveredValue105;
               int recoveredValue106;
               int[] recoveredValue107;
               com.spire.presentation.packages.sprcrfa recoveredValue108;
               double[] recoveredValue109;
               com.spire.presentation.packages.sprkoa recoveredValue110;
               com.spire.presentation.packages.sprhoea recoveredValue111 = new com.spire.presentation.packages.sprhoea((switch (0) { default -> {
                  recoveredValue104 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_();
                  recoveredValue105 = ((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_;
                  recoveredValue106 = ((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_;
                  recoveredValue107 = arg1[0];
                  recoveredValue108 = ((com.spire.presentation.packages.sprcrfa)(arg2)).spr_u215C__u2530_();
                  recoveredValue109 = new double[1];
                  recoveredValue109[0] = 1.0D;
                  recoveredValue110 = this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue91), (double[])(recoveredValue109));
                  yield (int)(recoveredValue104);
               } }), (int)(recoveredValue105), (int)(recoveredValue106), (int[])(recoveredValue107), (com.spire.presentation.packages.sprcrfa)(recoveredValue108), (com.spire.presentation.packages.sprkoa)(recoveredValue110));
               com.spire.presentation.packages.sprhoea recoveredValue112 = recoveredValue111;
               return (com.spire.presentation.packages.sprxpa)(recoveredValue111);
            }
         }
      }
   }

   private com.spire.presentation.packages.sprxpa spr_u2519__u2122__uFEFF__u2014_(com.spire.presentation.packages.sprxhea arg0, com.spire.presentation.packages.sprcrfa arg1) {
      java.lang.Object recoveredValue0 = null;
      int[] recoveredValue1 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u215A__u250A_();
      int[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_();
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u25CF__u00AE__uFEFF__u2014_();
      if (recoveredValue5 != 1) {
         int recoveredValue6 = recoveredValue2.length;
         if (recoveredValue6 < 4) {
            int recoveredValue7 = recoveredValue2.length;
            if (recoveredValue7 < 3) {
               return (com.spire.presentation.packages.sprxpa)((com.spire.presentation.packages.sprxpa)(recoveredValue0));
            } else {
               int recoveredValue8 = recoveredValue4;
               if (recoveredValue4 < 24) {
                  com.spire.presentation.packages.sprupea recoveredValue16 = new com.spire.presentation.packages.sprupea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                  com.spire.presentation.packages.sprupea recoveredValue17 = recoveredValue16;
                  return (com.spire.presentation.packages.sprxpa)(recoveredValue17);
               } else {
                  int recoveredValue18 = (recoveredValue8 % 8);
                  if (recoveredValue18 != 0) {
                     com.spire.presentation.packages.sprupea recoveredValue26 = new com.spire.presentation.packages.sprupea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                     com.spire.presentation.packages.sprupea recoveredValue27 = recoveredValue26;
                     return (com.spire.presentation.packages.sprxpa)(recoveredValue27);
                  } else {
                     int recoveredValue28 = recoveredValue2[0];
                     int recoveredValue29 = (recoveredValue28 & 65535);
                     if (recoveredValue29 != 8) {
                        com.spire.presentation.packages.sprupea recoveredValue37 = new com.spire.presentation.packages.sprupea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                        com.spire.presentation.packages.sprupea recoveredValue38 = recoveredValue37;
                        return (com.spire.presentation.packages.sprxpa)(recoveredValue38);
                     } else {
                        int recoveredValue39 = recoveredValue2[1];
                        int recoveredValue40 = (recoveredValue39 & 65535);
                        if (recoveredValue40 != 8) {
                           com.spire.presentation.packages.sprupea recoveredValue48 = new com.spire.presentation.packages.sprupea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                           com.spire.presentation.packages.sprupea recoveredValue49 = recoveredValue48;
                           return (com.spire.presentation.packages.sprxpa)(recoveredValue49);
                        } else {
                           int recoveredValue50 = recoveredValue2[2];
                           int recoveredValue51 = (recoveredValue50 & 65535);
                           if (!(recoveredValue51 != 8)) {
                              int recoveredValue52 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u2536__u00A9__uFEFF__u2014_();
                              if (!(recoveredValue52 != 2)) {
                                 com.spire.presentation.packages.sprqtea recoveredValue58 = new com.spire.presentation.packages.sprqtea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())));
                                 com.spire.presentation.packages.sprqtea recoveredValue59 = recoveredValue58;
                                 return (com.spire.presentation.packages.sprxpa)(recoveredValue58);
                              }
                              com.spire.presentation.packages.sprytea recoveredValue65 = new com.spire.presentation.packages.sprytea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())));
                              com.spire.presentation.packages.sprytea recoveredValue66 = recoveredValue65;
                              return (com.spire.presentation.packages.sprxpa)(recoveredValue65);
                           }
                           com.spire.presentation.packages.sprupea recoveredValue74 = new com.spire.presentation.packages.sprupea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                           com.spire.presentation.packages.sprupea recoveredValue75 = recoveredValue74;
                           return (com.spire.presentation.packages.sprxpa)(recoveredValue75);
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue76 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u25CF__u00AE__uFEFF__u2014_();
            if (recoveredValue76 != 2) {
               int recoveredValue77 = recoveredValue2.length;
               if (recoveredValue77 < 3) {
                  return (com.spire.presentation.packages.sprxpa)((com.spire.presentation.packages.sprxpa)(recoveredValue0));
               } else {
                  int recoveredValue78 = recoveredValue4;
                  if (recoveredValue4 < 24) {
                     com.spire.presentation.packages.sprupea recoveredValue86 = new com.spire.presentation.packages.sprupea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                     com.spire.presentation.packages.sprupea recoveredValue87 = recoveredValue86;
                     return (com.spire.presentation.packages.sprxpa)(recoveredValue87);
                  } else {
                     int recoveredValue88 = (recoveredValue78 % 8);
                     if (recoveredValue88 != 0) {
                        com.spire.presentation.packages.sprupea recoveredValue96 = new com.spire.presentation.packages.sprupea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                        com.spire.presentation.packages.sprupea recoveredValue97 = recoveredValue96;
                        return (com.spire.presentation.packages.sprxpa)(recoveredValue97);
                     } else {
                        int recoveredValue98 = recoveredValue2[0];
                        int recoveredValue99 = (recoveredValue98 & 65535);
                        if (recoveredValue99 != 8) {
                           com.spire.presentation.packages.sprupea recoveredValue107 = new com.spire.presentation.packages.sprupea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                           com.spire.presentation.packages.sprupea recoveredValue108 = recoveredValue107;
                           return (com.spire.presentation.packages.sprxpa)(recoveredValue108);
                        } else {
                           int recoveredValue109 = recoveredValue2[1];
                           int recoveredValue110 = (recoveredValue109 & 65535);
                           if (recoveredValue110 != 8) {
                              com.spire.presentation.packages.sprupea recoveredValue118 = new com.spire.presentation.packages.sprupea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                              com.spire.presentation.packages.sprupea recoveredValue119 = recoveredValue118;
                              return (com.spire.presentation.packages.sprxpa)(recoveredValue119);
                           } else {
                              int recoveredValue120 = recoveredValue2[2];
                              int recoveredValue121 = (recoveredValue120 & 65535);
                              if (!(recoveredValue121 != 8)) {
                                 int recoveredValue122 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u2536__u00A9__uFEFF__u2014_();
                                 if (!(recoveredValue122 != 2)) {
                                    com.spire.presentation.packages.sprqtea recoveredValue128 = new com.spire.presentation.packages.sprqtea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())));
                                    com.spire.presentation.packages.sprqtea recoveredValue129 = recoveredValue128;
                                    return (com.spire.presentation.packages.sprxpa)(recoveredValue128);
                                 }
                                 com.spire.presentation.packages.sprytea recoveredValue135 = new com.spire.presentation.packages.sprytea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())));
                                 com.spire.presentation.packages.sprytea recoveredValue136 = recoveredValue135;
                                 return (com.spire.presentation.packages.sprxpa)(recoveredValue135);
                              }
                              com.spire.presentation.packages.sprupea recoveredValue144 = new com.spire.presentation.packages.sprupea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                              com.spire.presentation.packages.sprupea recoveredValue145 = recoveredValue144;
                              return (com.spire.presentation.packages.sprxpa)(recoveredValue145);
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue146 = recoveredValue4;
               com.spire.presentation.packages.sprloea recoveredValue234;
               joinrecoveredValue147: {
         if (recoveredValue4 < 32) {
                  com.spire.presentation.packages.sprqqea recoveredValue155 = new com.spire.presentation.packages.sprqqea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                  com.spire.presentation.packages.sprqqea recoveredValue156 = recoveredValue155;
                  recoveredValue234 = (com.spire.presentation.packages.sprloea)(recoveredValue156);
                  break joinrecoveredValue147;
               } else {
                  int recoveredValue158 = (recoveredValue146 % 8);
                  if (recoveredValue158 != 0) {
                     com.spire.presentation.packages.sprqqea recoveredValue166 = new com.spire.presentation.packages.sprqqea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                     com.spire.presentation.packages.sprqqea recoveredValue167 = recoveredValue166;
                     recoveredValue234 = (com.spire.presentation.packages.sprloea)(recoveredValue167);
                     break joinrecoveredValue147;
                  } else {
                     int recoveredValue169 = recoveredValue2[0];
                     int recoveredValue170 = (recoveredValue169 & 65535);
                     if (recoveredValue170 != 8) {
                        com.spire.presentation.packages.sprqqea recoveredValue178 = new com.spire.presentation.packages.sprqqea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                        com.spire.presentation.packages.sprqqea recoveredValue179 = recoveredValue178;
                        recoveredValue234 = (com.spire.presentation.packages.sprloea)(recoveredValue179);
                        break joinrecoveredValue147;
                     } else {
                        int recoveredValue181 = recoveredValue2[1];
                        int recoveredValue182 = (recoveredValue181 & 65535);
                        if (recoveredValue182 != 8) {
                           com.spire.presentation.packages.sprqqea recoveredValue190 = new com.spire.presentation.packages.sprqqea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                           com.spire.presentation.packages.sprqqea recoveredValue191 = recoveredValue190;
                           recoveredValue234 = (com.spire.presentation.packages.sprloea)(recoveredValue191);
                           break joinrecoveredValue147;
                        } else {
                           int recoveredValue193 = recoveredValue2[2];
                           int recoveredValue194 = (recoveredValue193 & 65535);
                           if (recoveredValue194 != 8) {
                              com.spire.presentation.packages.sprqqea recoveredValue202 = new com.spire.presentation.packages.sprqqea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                              com.spire.presentation.packages.sprqqea recoveredValue203 = recoveredValue202;
                              recoveredValue234 = (com.spire.presentation.packages.sprloea)(recoveredValue203);
                              break joinrecoveredValue147;
                           } else {
                              int recoveredValue205 = recoveredValue2[3];
                              int recoveredValue206 = (recoveredValue205 & 65535);
                              if (recoveredValue206 != 8) {
                                 com.spire.presentation.packages.sprqqea recoveredValue214 = new com.spire.presentation.packages.sprqqea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                                 com.spire.presentation.packages.sprqqea recoveredValue215 = recoveredValue214;
                                 recoveredValue234 = (com.spire.presentation.packages.sprloea)(recoveredValue215);
                                 break joinrecoveredValue147;
                              } else {
                                 int recoveredValue217 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u2536__u00A9__uFEFF__u2014_();
                                 if (recoveredValue217 != 2) {
                                    com.spire.presentation.packages.sprftea recoveredValue223 = new com.spire.presentation.packages.sprftea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())));
                                    com.spire.presentation.packages.sprftea recoveredValue224 = recoveredValue223;
                                    recoveredValue234 = (com.spire.presentation.packages.sprloea)(recoveredValue224);
                                    break joinrecoveredValue147;
                                 } else {
                                    com.spire.presentation.packages.sprxsea recoveredValue231 = new com.spire.presentation.packages.sprxsea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())));
                                    com.spire.presentation.packages.sprxsea recoveredValue232 = recoveredValue231;
                                    recoveredValue234 = (com.spire.presentation.packages.sprloea)(recoveredValue232);
                                    break joinrecoveredValue147;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
               }
               return (com.spire.presentation.packages.sprxpa)(recoveredValue234);
            }
         }
      } else {
         int recoveredValue235 = recoveredValue2.length;
         if (recoveredValue235 < 4) {
            int recoveredValue236 = recoveredValue2.length;
            if (recoveredValue236 < 4) {
               int recoveredValue237 = recoveredValue2.length;
               if (recoveredValue237 < 3) {
                  return (com.spire.presentation.packages.sprxpa)((com.spire.presentation.packages.sprxpa)(recoveredValue0));
               } else {
                  int recoveredValue238 = recoveredValue4;
                  if (recoveredValue4 < 24) {
                     com.spire.presentation.packages.sprupea recoveredValue246 = new com.spire.presentation.packages.sprupea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                     com.spire.presentation.packages.sprupea recoveredValue247 = recoveredValue246;
                     return (com.spire.presentation.packages.sprxpa)(recoveredValue247);
                  } else {
                     int recoveredValue248 = (recoveredValue238 % 8);
                     if (recoveredValue248 != 0) {
                        com.spire.presentation.packages.sprupea recoveredValue256 = new com.spire.presentation.packages.sprupea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                        com.spire.presentation.packages.sprupea recoveredValue257 = recoveredValue256;
                        return (com.spire.presentation.packages.sprxpa)(recoveredValue257);
                     } else {
                        int recoveredValue258 = recoveredValue2[0];
                        int recoveredValue259 = (recoveredValue258 & 65535);
                        if (recoveredValue259 != 8) {
                           com.spire.presentation.packages.sprupea recoveredValue267 = new com.spire.presentation.packages.sprupea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                           com.spire.presentation.packages.sprupea recoveredValue268 = recoveredValue267;
                           return (com.spire.presentation.packages.sprxpa)(recoveredValue268);
                        } else {
                           int recoveredValue269 = recoveredValue2[1];
                           int recoveredValue270 = (recoveredValue269 & 65535);
                           if (recoveredValue270 != 8) {
                              com.spire.presentation.packages.sprupea recoveredValue278 = new com.spire.presentation.packages.sprupea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                              com.spire.presentation.packages.sprupea recoveredValue279 = recoveredValue278;
                              return (com.spire.presentation.packages.sprxpa)(recoveredValue279);
                           } else {
                              int recoveredValue280 = recoveredValue2[2];
                              int recoveredValue281 = (recoveredValue280 & 65535);
                              if (!(recoveredValue281 != 8)) {
                                 int recoveredValue282 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u2536__u00A9__uFEFF__u2014_();
                                 if (!(recoveredValue282 != 2)) {
                                    com.spire.presentation.packages.sprqtea recoveredValue288 = new com.spire.presentation.packages.sprqtea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())));
                                    com.spire.presentation.packages.sprqtea recoveredValue289 = recoveredValue288;
                                    return (com.spire.presentation.packages.sprxpa)(recoveredValue288);
                                 }
                                 com.spire.presentation.packages.sprytea recoveredValue295 = new com.spire.presentation.packages.sprytea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())));
                                 com.spire.presentation.packages.sprytea recoveredValue296 = recoveredValue295;
                                 return (com.spire.presentation.packages.sprxpa)(recoveredValue295);
                              }
                              com.spire.presentation.packages.sprupea recoveredValue304 = new com.spire.presentation.packages.sprupea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                              com.spire.presentation.packages.sprupea recoveredValue305 = recoveredValue304;
                              return (com.spire.presentation.packages.sprxpa)(recoveredValue305);
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue306 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u25CF__u00AE__uFEFF__u2014_();
               if (recoveredValue306 != 2) {
                  int recoveredValue307 = recoveredValue2.length;
                  if (recoveredValue307 < 3) {
                     return (com.spire.presentation.packages.sprxpa)((com.spire.presentation.packages.sprxpa)(recoveredValue0));
                  } else {
                     int recoveredValue308 = recoveredValue4;
                     if (recoveredValue4 < 24) {
                        com.spire.presentation.packages.sprupea recoveredValue316 = new com.spire.presentation.packages.sprupea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                        com.spire.presentation.packages.sprupea recoveredValue317 = recoveredValue316;
                        return (com.spire.presentation.packages.sprxpa)(recoveredValue317);
                     } else {
                        int recoveredValue318 = (recoveredValue308 % 8);
                        if (recoveredValue318 != 0) {
                           com.spire.presentation.packages.sprupea recoveredValue326 = new com.spire.presentation.packages.sprupea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                           com.spire.presentation.packages.sprupea recoveredValue327 = recoveredValue326;
                           return (com.spire.presentation.packages.sprxpa)(recoveredValue327);
                        } else {
                           int recoveredValue328 = recoveredValue2[0];
                           int recoveredValue329 = (recoveredValue328 & 65535);
                           if (recoveredValue329 != 8) {
                              com.spire.presentation.packages.sprupea recoveredValue337 = new com.spire.presentation.packages.sprupea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                              com.spire.presentation.packages.sprupea recoveredValue338 = recoveredValue337;
                              return (com.spire.presentation.packages.sprxpa)(recoveredValue338);
                           } else {
                              int recoveredValue339 = recoveredValue2[1];
                              int recoveredValue340 = (recoveredValue339 & 65535);
                              if (recoveredValue340 != 8) {
                                 com.spire.presentation.packages.sprupea recoveredValue348 = new com.spire.presentation.packages.sprupea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                                 com.spire.presentation.packages.sprupea recoveredValue349 = recoveredValue348;
                                 return (com.spire.presentation.packages.sprxpa)(recoveredValue349);
                              } else {
                                 int recoveredValue350 = recoveredValue2[2];
                                 int recoveredValue351 = (recoveredValue350 & 65535);
                                 if (!(recoveredValue351 != 8)) {
                                    int recoveredValue352 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u2536__u00A9__uFEFF__u2014_();
                                    if (!(recoveredValue352 != 2)) {
                                       com.spire.presentation.packages.sprqtea recoveredValue358 = new com.spire.presentation.packages.sprqtea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())));
                                       com.spire.presentation.packages.sprqtea recoveredValue359 = recoveredValue358;
                                       return (com.spire.presentation.packages.sprxpa)(recoveredValue358);
                                    }
                                    com.spire.presentation.packages.sprytea recoveredValue365 = new com.spire.presentation.packages.sprytea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())));
                                    com.spire.presentation.packages.sprytea recoveredValue366 = recoveredValue365;
                                    return (com.spire.presentation.packages.sprxpa)(recoveredValue365);
                                 }
                                 com.spire.presentation.packages.sprupea recoveredValue374 = new com.spire.presentation.packages.sprupea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                                 com.spire.presentation.packages.sprupea recoveredValue375 = recoveredValue374;
                                 return (com.spire.presentation.packages.sprxpa)(recoveredValue375);
                              }
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue376 = recoveredValue4;
                  com.spire.presentation.packages.sprloea recoveredValue464;
                  joinrecoveredValue377: {
            if (recoveredValue4 < 32) {
                     com.spire.presentation.packages.sprqqea recoveredValue385 = new com.spire.presentation.packages.sprqqea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                     com.spire.presentation.packages.sprqqea recoveredValue386 = recoveredValue385;
                     recoveredValue464 = (com.spire.presentation.packages.sprloea)(recoveredValue386);
                     break joinrecoveredValue377;
                  } else {
                     int recoveredValue388 = (recoveredValue376 % 8);
                     if (recoveredValue388 != 0) {
                        com.spire.presentation.packages.sprqqea recoveredValue396 = new com.spire.presentation.packages.sprqqea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                        com.spire.presentation.packages.sprqqea recoveredValue397 = recoveredValue396;
                        recoveredValue464 = (com.spire.presentation.packages.sprloea)(recoveredValue397);
                        break joinrecoveredValue377;
                     } else {
                        int recoveredValue399 = recoveredValue2[0];
                        int recoveredValue400 = (recoveredValue399 & 65535);
                        if (recoveredValue400 != 8) {
                           com.spire.presentation.packages.sprqqea recoveredValue408 = new com.spire.presentation.packages.sprqqea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                           com.spire.presentation.packages.sprqqea recoveredValue409 = recoveredValue408;
                           recoveredValue464 = (com.spire.presentation.packages.sprloea)(recoveredValue409);
                           break joinrecoveredValue377;
                        } else {
                           int recoveredValue411 = recoveredValue2[1];
                           int recoveredValue412 = (recoveredValue411 & 65535);
                           if (recoveredValue412 != 8) {
                              com.spire.presentation.packages.sprqqea recoveredValue420 = new com.spire.presentation.packages.sprqqea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                              com.spire.presentation.packages.sprqqea recoveredValue421 = recoveredValue420;
                              recoveredValue464 = (com.spire.presentation.packages.sprloea)(recoveredValue421);
                              break joinrecoveredValue377;
                           } else {
                              int recoveredValue423 = recoveredValue2[2];
                              int recoveredValue424 = (recoveredValue423 & 65535);
                              if (recoveredValue424 != 8) {
                                 com.spire.presentation.packages.sprqqea recoveredValue432 = new com.spire.presentation.packages.sprqqea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                                 com.spire.presentation.packages.sprqqea recoveredValue433 = recoveredValue432;
                                 recoveredValue464 = (com.spire.presentation.packages.sprloea)(recoveredValue433);
                                 break joinrecoveredValue377;
                              } else {
                                 int recoveredValue435 = recoveredValue2[3];
                                 int recoveredValue436 = (recoveredValue435 & 65535);
                                 if (recoveredValue436 != 8) {
                                    com.spire.presentation.packages.sprqqea recoveredValue444 = new com.spire.presentation.packages.sprqqea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                                    com.spire.presentation.packages.sprqqea recoveredValue445 = recoveredValue444;
                                    recoveredValue464 = (com.spire.presentation.packages.sprloea)(recoveredValue445);
                                    break joinrecoveredValue377;
                                 } else {
                                    int recoveredValue447 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u2536__u00A9__uFEFF__u2014_();
                                    if (recoveredValue447 != 2) {
                                       com.spire.presentation.packages.sprftea recoveredValue453 = new com.spire.presentation.packages.sprftea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())));
                                       com.spire.presentation.packages.sprftea recoveredValue454 = recoveredValue453;
                                       recoveredValue464 = (com.spire.presentation.packages.sprloea)(recoveredValue454);
                                       break joinrecoveredValue377;
                                    } else {
                                       com.spire.presentation.packages.sprxsea recoveredValue461 = new com.spire.presentation.packages.sprxsea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())));
                                       com.spire.presentation.packages.sprxsea recoveredValue462 = recoveredValue461;
                                       recoveredValue464 = (com.spire.presentation.packages.sprloea)(recoveredValue462);
                                       break joinrecoveredValue377;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
                  }
                  return (com.spire.presentation.packages.sprxpa)(recoveredValue464);
               }
            }
         } else {
            int recoveredValue465 = recoveredValue4;
            com.spire.presentation.packages.sprloea recoveredValue547;
            joinrecoveredValue466: {
      if (recoveredValue4 < 32) {
               com.spire.presentation.packages.sproxea recoveredValue473 = new com.spire.presentation.packages.sproxea((int)(recoveredValue4), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
               com.spire.presentation.packages.sproxea recoveredValue474 = recoveredValue473;
               recoveredValue547 = (com.spire.presentation.packages.sprloea)(recoveredValue474);
               break joinrecoveredValue466;
            } else {
               int recoveredValue476 = (recoveredValue465 % 8);
               if (recoveredValue476 != 0) {
                  com.spire.presentation.packages.sproxea recoveredValue483 = new com.spire.presentation.packages.sproxea((int)(recoveredValue4), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                  com.spire.presentation.packages.sproxea recoveredValue484 = recoveredValue483;
                  recoveredValue547 = (com.spire.presentation.packages.sprloea)(recoveredValue484);
                  break joinrecoveredValue466;
               } else {
                  int recoveredValue486 = recoveredValue2[0];
                  int recoveredValue487 = (recoveredValue486 & 65535);
                  if (recoveredValue487 != 8) {
                     com.spire.presentation.packages.sproxea recoveredValue494 = new com.spire.presentation.packages.sproxea((int)(recoveredValue4), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                     com.spire.presentation.packages.sproxea recoveredValue495 = recoveredValue494;
                     recoveredValue547 = (com.spire.presentation.packages.sprloea)(recoveredValue495);
                     break joinrecoveredValue466;
                  } else {
                     int recoveredValue497 = recoveredValue2[1];
                     int recoveredValue498 = (recoveredValue497 & 65535);
                     if (recoveredValue498 != 8) {
                        com.spire.presentation.packages.sproxea recoveredValue505 = new com.spire.presentation.packages.sproxea((int)(recoveredValue4), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                        com.spire.presentation.packages.sproxea recoveredValue506 = recoveredValue505;
                        recoveredValue547 = (com.spire.presentation.packages.sprloea)(recoveredValue506);
                        break joinrecoveredValue466;
                     } else {
                        int recoveredValue508 = recoveredValue2[2];
                        int recoveredValue509 = (recoveredValue508 & 65535);
                        if (recoveredValue509 != 8) {
                           com.spire.presentation.packages.sproxea recoveredValue516 = new com.spire.presentation.packages.sproxea((int)(recoveredValue4), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                           com.spire.presentation.packages.sproxea recoveredValue517 = recoveredValue516;
                           recoveredValue547 = (com.spire.presentation.packages.sprloea)(recoveredValue517);
                           break joinrecoveredValue466;
                        } else {
                           int recoveredValue519 = recoveredValue2[3];
                           int recoveredValue520 = (recoveredValue519 & 65535);
                           if (recoveredValue520 != 8) {
                              com.spire.presentation.packages.sproxea recoveredValue527 = new com.spire.presentation.packages.sproxea((int)(recoveredValue4), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                              com.spire.presentation.packages.sproxea recoveredValue528 = recoveredValue527;
                              recoveredValue547 = (com.spire.presentation.packages.sprloea)(recoveredValue528);
                              break joinrecoveredValue466;
                           } else {
                              int recoveredValue530 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u2536__u00A9__uFEFF__u2014_();
                              if (recoveredValue530 != 2) {
                                 com.spire.presentation.packages.sproqea recoveredValue536 = new com.spire.presentation.packages.sproqea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())));
                                 com.spire.presentation.packages.sproqea recoveredValue537 = recoveredValue536;
                                 recoveredValue547 = (com.spire.presentation.packages.sprloea)(recoveredValue537);
                                 break joinrecoveredValue466;
                              } else {
                                 com.spire.presentation.packages.sprtpea recoveredValue544 = new com.spire.presentation.packages.sprtpea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())));
                                 com.spire.presentation.packages.sprtpea recoveredValue545 = recoveredValue544;
                                 recoveredValue547 = (com.spire.presentation.packages.sprloea)(recoveredValue545);
                                 break joinrecoveredValue466;
                              }
                           }
                        }
                     }
                  }
               }
            }
            }
            return (com.spire.presentation.packages.sprxpa)(recoveredValue547);
         }
      }
   }

   private com.spire.presentation.packages.sprxpa spr_u3181__u2122__uFEFF__u2014_(com.spire.presentation.packages.sprxhea arg0, com.spire.presentation.packages.sprcrfa arg1) {
      java.lang.Object recoveredValue0 = null;
      int[] recoveredValue1 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u215A__u250A_();
      int[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u25CF__u00AE__uFEFF__u2014_();
      if (recoveredValue3 != 1) {
         int recoveredValue4 = recoveredValue2.length;
         if (recoveredValue4 < 4) {
            return (com.spire.presentation.packages.sprxpa)((com.spire.presentation.packages.sprxpa)(recoveredValue0));
         } else {
            int recoveredValue5 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u25CF__u00AE__uFEFF__u2014_();
            if (recoveredValue5 != 0) {
               return (com.spire.presentation.packages.sprxpa)((com.spire.presentation.packages.sprxpa)(recoveredValue0));
            } else {
               int recoveredValue6 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_();
               int recoveredValue7 = recoveredValue6;
               if (recoveredValue6 < 32) {
                  com.spire.presentation.packages.sprsxea recoveredValue15 = new com.spire.presentation.packages.sprsxea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                  com.spire.presentation.packages.sprsxea recoveredValue16 = recoveredValue15;
                  return (com.spire.presentation.packages.sprxpa)(recoveredValue16);
               } else {
                  int recoveredValue17 = (recoveredValue7 % 8);
                  if (recoveredValue17 != 0) {
                     com.spire.presentation.packages.sprsxea recoveredValue25 = new com.spire.presentation.packages.sprsxea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                     com.spire.presentation.packages.sprsxea recoveredValue26 = recoveredValue25;
                     return (com.spire.presentation.packages.sprxpa)(recoveredValue26);
                  } else {
                     int recoveredValue27 = recoveredValue2[0];
                     int recoveredValue28 = (recoveredValue27 & 65535);
                     if (recoveredValue28 != 8) {
                        com.spire.presentation.packages.sprsxea recoveredValue36 = new com.spire.presentation.packages.sprsxea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                        com.spire.presentation.packages.sprsxea recoveredValue37 = recoveredValue36;
                        return (com.spire.presentation.packages.sprxpa)(recoveredValue37);
                     } else {
                        int recoveredValue38 = recoveredValue2[1];
                        int recoveredValue39 = (recoveredValue38 & 65535);
                        if (recoveredValue39 != 8) {
                           com.spire.presentation.packages.sprsxea recoveredValue47 = new com.spire.presentation.packages.sprsxea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                           com.spire.presentation.packages.sprsxea recoveredValue48 = recoveredValue47;
                           return (com.spire.presentation.packages.sprxpa)(recoveredValue48);
                        } else {
                           int recoveredValue49 = recoveredValue2[2];
                           int recoveredValue50 = (recoveredValue49 & 65535);
                           if (recoveredValue50 != 8) {
                              com.spire.presentation.packages.sprsxea recoveredValue58 = new com.spire.presentation.packages.sprsxea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                              com.spire.presentation.packages.sprsxea recoveredValue59 = recoveredValue58;
                              return (com.spire.presentation.packages.sprxpa)(recoveredValue59);
                           } else {
                              int recoveredValue60 = recoveredValue2[3];
                              int recoveredValue61 = (recoveredValue60 & 65535);
                              if (!(recoveredValue61 != 8)) {
                                 int recoveredValue62 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u2536__u00A9__uFEFF__u2014_();
                                 if (!(recoveredValue62 != 2)) {
                                    com.spire.presentation.packages.sprzvea recoveredValue68 = new com.spire.presentation.packages.sprzvea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())));
                                    com.spire.presentation.packages.sprzvea recoveredValue69 = recoveredValue68;
                                    return (com.spire.presentation.packages.sprxpa)(recoveredValue68);
                                 }
                                 com.spire.presentation.packages.sprvoea recoveredValue76 = new com.spire.presentation.packages.sprvoea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (byte[])((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u2550__u00A9__uFEFF__u2014_())));
                                 com.spire.presentation.packages.sprvoea recoveredValue77 = recoveredValue76;
                                 return (com.spire.presentation.packages.sprxpa)(recoveredValue76);
                              }
                              com.spire.presentation.packages.sprsxea recoveredValue85 = new com.spire.presentation.packages.sprsxea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                              com.spire.presentation.packages.sprsxea recoveredValue86 = recoveredValue85;
                              return (com.spire.presentation.packages.sprxpa)(recoveredValue86);
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprvvja recoveredValue87 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue2));
         int recoveredValue88 = ((com.spire.presentation.packages.sprvvja)(recoveredValue87)).spr_u2031__u2013_();
         if (recoveredValue88 < 4) {
            int recoveredValue89 = recoveredValue2.length;
            if (recoveredValue89 < 4) {
               return (com.spire.presentation.packages.sprxpa)((com.spire.presentation.packages.sprxpa)(recoveredValue0));
            } else {
               int recoveredValue90 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u25CF__u00AE__uFEFF__u2014_();
               if (recoveredValue90 != 0) {
                  return (com.spire.presentation.packages.sprxpa)((com.spire.presentation.packages.sprxpa)(recoveredValue0));
               } else {
                  int recoveredValue91 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_();
                  int recoveredValue92 = recoveredValue91;
                  if (recoveredValue91 < 32) {
                     com.spire.presentation.packages.sprsxea recoveredValue100 = new com.spire.presentation.packages.sprsxea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                     com.spire.presentation.packages.sprsxea recoveredValue101 = recoveredValue100;
                     return (com.spire.presentation.packages.sprxpa)(recoveredValue101);
                  } else {
                     int recoveredValue102 = (recoveredValue92 % 8);
                     if (recoveredValue102 != 0) {
                        com.spire.presentation.packages.sprsxea recoveredValue110 = new com.spire.presentation.packages.sprsxea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                        com.spire.presentation.packages.sprsxea recoveredValue111 = recoveredValue110;
                        return (com.spire.presentation.packages.sprxpa)(recoveredValue111);
                     } else {
                        int recoveredValue112 = recoveredValue2[0];
                        int recoveredValue113 = (recoveredValue112 & 65535);
                        if (recoveredValue113 != 8) {
                           com.spire.presentation.packages.sprsxea recoveredValue121 = new com.spire.presentation.packages.sprsxea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                           com.spire.presentation.packages.sprsxea recoveredValue122 = recoveredValue121;
                           return (com.spire.presentation.packages.sprxpa)(recoveredValue122);
                        } else {
                           int recoveredValue123 = recoveredValue2[1];
                           int recoveredValue124 = (recoveredValue123 & 65535);
                           if (recoveredValue124 != 8) {
                              com.spire.presentation.packages.sprsxea recoveredValue132 = new com.spire.presentation.packages.sprsxea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                              com.spire.presentation.packages.sprsxea recoveredValue133 = recoveredValue132;
                              return (com.spire.presentation.packages.sprxpa)(recoveredValue133);
                           } else {
                              int recoveredValue134 = recoveredValue2[2];
                              int recoveredValue135 = (recoveredValue134 & 65535);
                              if (recoveredValue135 != 8) {
                                 com.spire.presentation.packages.sprsxea recoveredValue143 = new com.spire.presentation.packages.sprsxea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                                 com.spire.presentation.packages.sprsxea recoveredValue144 = recoveredValue143;
                                 return (com.spire.presentation.packages.sprxpa)(recoveredValue144);
                              } else {
                                 int recoveredValue145 = recoveredValue2[3];
                                 int recoveredValue146 = (recoveredValue145 & 65535);
                                 if (!(recoveredValue146 != 8)) {
                                    int recoveredValue147 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u2536__u00A9__uFEFF__u2014_();
                                    if (!(recoveredValue147 != 2)) {
                                       com.spire.presentation.packages.sprzvea recoveredValue153 = new com.spire.presentation.packages.sprzvea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())));
                                       com.spire.presentation.packages.sprzvea recoveredValue154 = recoveredValue153;
                                       return (com.spire.presentation.packages.sprxpa)(recoveredValue153);
                                    }
                                    com.spire.presentation.packages.sprvoea recoveredValue161 = new com.spire.presentation.packages.sprvoea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (byte[])((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u2550__u00A9__uFEFF__u2014_())));
                                    com.spire.presentation.packages.sprvoea recoveredValue162 = recoveredValue161;
                                    return (com.spire.presentation.packages.sprxpa)(recoveredValue161);
                                 }
                                 com.spire.presentation.packages.sprsxea recoveredValue170 = new com.spire.presentation.packages.sprsxea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())), (com.spire.presentation.packages.sprkoa)((this.spr_u251E__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprxhea)(arg0), (int[])(recoveredValue2), (double[])((this.spr_u2243__u2122__uFEFF__u2014_((int[])(recoveredValue2))))))));
                                 com.spire.presentation.packages.sprsxea recoveredValue171 = recoveredValue170;
                                 return (com.spire.presentation.packages.sprxpa)(recoveredValue171);
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue172 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_();
            int recoveredValue173 = recoveredValue172;
            com.spire.presentation.packages.sprloea recoveredValue207;
            joinrecoveredValue174: {
      if (recoveredValue172 < 32) {
               recoveredValue207 = (com.spire.presentation.packages.sprloea)((com.spire.presentation.packages.sprloea)(recoveredValue0));
               break joinrecoveredValue174;
            } else {
               int recoveredValue176 = (recoveredValue173 % 8);
               if (recoveredValue176 != 0) {
                  recoveredValue207 = (com.spire.presentation.packages.sprloea)((com.spire.presentation.packages.sprloea)(recoveredValue0));
                  break joinrecoveredValue174;
               } else {
                  int recoveredValue178 = recoveredValue2[0];
                  int recoveredValue179 = (recoveredValue178 & 65535);
                  if (recoveredValue179 != 8) {
                     recoveredValue207 = (com.spire.presentation.packages.sprloea)((com.spire.presentation.packages.sprloea)(recoveredValue0));
                     break joinrecoveredValue174;
                  } else {
                     int recoveredValue181 = recoveredValue2[1];
                     int recoveredValue182 = (recoveredValue181 & 65535);
                     if (recoveredValue182 != 8) {
                        recoveredValue207 = (com.spire.presentation.packages.sprloea)((com.spire.presentation.packages.sprloea)(recoveredValue0));
                        break joinrecoveredValue174;
                     } else {
                        int recoveredValue184 = recoveredValue2[2];
                        int recoveredValue185 = (recoveredValue184 & 65535);
                        if (recoveredValue185 != 8) {
                           recoveredValue207 = (com.spire.presentation.packages.sprloea)((com.spire.presentation.packages.sprloea)(recoveredValue0));
                           break joinrecoveredValue174;
                        } else {
                           int recoveredValue187 = recoveredValue2[3];
                           int recoveredValue188 = (recoveredValue187 & 65535);
                           if (recoveredValue188 != 8) {
                              recoveredValue207 = (com.spire.presentation.packages.sprloea)((com.spire.presentation.packages.sprloea)(recoveredValue0));
                              break joinrecoveredValue174;
                           } else {
                              int recoveredValue190 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u2536__u00A9__uFEFF__u2014_();
                              if (recoveredValue190 != 2) {
                                 com.spire.presentation.packages.sprtxea recoveredValue196 = new com.spire.presentation.packages.sprtxea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())));
                                 com.spire.presentation.packages.sprtxea recoveredValue197 = recoveredValue196;
                                 recoveredValue207 = (com.spire.presentation.packages.sprloea)(recoveredValue197);
                                 break joinrecoveredValue174;
                              } else {
                                 com.spire.presentation.packages.sprhxea recoveredValue204 = new com.spire.presentation.packages.sprhxea((int)((((com.spire.presentation.packages.sprxhea)(arg0)).spr_u258F__u25A5_())), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprrtea)(this)).spr_u2026_)), (com.spire.presentation.packages.sprcrfa)((((com.spire.presentation.packages.sprcrfa)(arg1)).spr_u215C__u2530_())));
                                 com.spire.presentation.packages.sprhxea recoveredValue205 = recoveredValue204;
                                 recoveredValue207 = (com.spire.presentation.packages.sprloea)(recoveredValue205);
                                 break joinrecoveredValue174;
                              }
                           }
                        }
                     }
                  }
               }
            }
            }
            return (com.spire.presentation.packages.sprxpa)(recoveredValue207);
         }
      }
   }
}
