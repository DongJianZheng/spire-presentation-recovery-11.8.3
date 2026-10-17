package com.spire.presentation.packages;

public class spraqaa {
   private static boolean[] spr_u2031_;

   public static byte[] spr_u2557__u25A5_/* $VF was: spr╗▥ */(byte[] abyte) {
      byte[] abyte2 = new byte[abyte.length];
      int l = 1;
      byte[] abyte1 = abyte2;

      int a;
      for (int j = a = 0; j < abyte.length; j = a) {
         l = abyte[a] & 255;
         int k = a;
         byte b0 = (byte)(l ^ a * a);
         a++;
         abyte1[k] = b0;
      }

      return abyte1;
   }

   static {
      int[] aint = new int[11];
      boolean flag = true;
      aint[0] = 32;
      aint[1] = 35;
      aint[2] = 37;
      aint[3] = 38;
      aint[4] = 91;
      aint[5] = 93;
      aint[6] = 94;
      aint[7] = 96;
      aint[8] = 123;
      aint[9] = 125;
      aint[10] = 127;
      spr_u2031_ = spr_u2556__u25A5_/* $VF was: spr╖▥ */(128, aint);
   }

   public static int spr_u2582__u253A_/* $VF was: spr▂┺ */(int i, int j, int k) {
      if (i < j) {
         return j;
      }

      if (i > k) {
         i = k;
      }

      return i;
   }

   public static int spr_u2444__u25A4_/* $VF was: spr⑄▤ */(long i) {
      return (int)((float)i * 255.0F / 65536.0F + 0.5);
   }

   public static float spr_u2581__u25A5_/* $VF was: spr▁▥ */(byte i) {
      return i & 0xFF;
   }

   public static double spr_u2327__u253B_/* $VF was: spr⌧┻ */(double d0, double d1, double d2) {
      if (d0 < d1) {
         return d1;
      }

      if (d0 > d2) {
         d0 = d2;
      }

      return d0;
   }

   public static long spr_u254B__u25A5_/* $VF was: spr╋▥ */(sprgtja sprgtja) {
      long a;
      return ((a = sprgtja.spr_u201C__u2444__uFEFF__u2014_/* $VF was: spr“⑄﻿— */()) & 4294967295L) << 32 | a >> 32 & 4294967295L;
   }

   public static void spr_u222F__u25A4_/* $VF was: spr∯▤ */(byte[] abyte, byte i) {
      int a;
      for (int k = a = 0; k < abyte.length; k = a) {
         abyte[a++] = (byte)i;
      }
   }

   public static boolean spr_u2521__u25A5_/* $VF was: spr┡▥ */(double d0, double d1) {
      boolean i = Double.isNaN(d0);
      boolean j = Double.isNaN(d1);
      if (i == j) {
         if (i) {
            return true;
         }

         boolean ax;
         if ((ax = sprssja.spr_u2544__u233C__uFEFF__u2014_/* $VF was: spr╄⌼﻿— */(d0)) == sprssja.spr_u2544__u233C__uFEFF__u2014_/* $VF was: spr╄⌼﻿— */(d1)) {
            if (ax) {
               boolean flag1;
               double d2;
               if (d0 < 0.0) {
                  flag1 = true;
                  d2 = d1;
               } else {
                  flag1 = false;
                  d2 = d1;
               }

               return flag1 == d2 < 0.0;
            } else {
               return d0 == d1;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static long spr_u253C__u25A5_/* $VF was: spr┼▥ */(sprmqja sprmqja) {
      return (long)sprmqja.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */() << 16 & 4294967295L
         | (long)sprmqja.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */() << 8 & 4294967295L
         | sprmqja.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */();
   }

   public static sprmqja spr_u252D__u25A5_/* $VF was: spr┭▥ */(long i) {
      return sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */((int)(i & 4294967295L & 255L), (int)((i & 4294967295L) >> 8 & 255L), (int)((i & 4294967295L) >> 16 & 255L));
   }

   public static void spr_u21A1__u25A4_/* $VF was: spr↡▤ */(int[] aint, int i) {
      int a;
      for (int k = a = 0; k < aint.length; k = a) {
         aint[a++] = i;
      }
   }

   public static long spr_u00B6__u25A4_/* $VF was: spr¶▤ */(sprmqja sprmqja) {
      return (long)(sprmqja.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() * 65536.0F / 255.0F + 0.5);
   }

   public static String spr_u2511__u25A5_/* $VF was: spr┑▥ */(String s) {
      try {
         sprspga a;
         if (!(a = new sprspga(s)).spr_u25CF__u2022__uFEFF__u2014_/* $VF was: spr●•﻿— */()) {
            return a.spr_u25A5__u2022__uFEFF__u2014_/* $VF was: spr▥•﻿— */();
         }

         StringBuilder stringbuilder = new StringBuilder(sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\u000f4\u0003bIw"));
         String s1 = a.spr_u2440__uFE3B__uFEFF__u2014_/* $VF was: spr⑀︻﻿— */();

         int ax;
         for (int j = ax = 0; j < s1.length(); j = ++ax) {
            char axx;
            if (((axx = s1.charAt(ax)) & 4294967295L) < 128L && spr_u2031_[axx]) {
               String s2 = sprjrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"m7,\u007f$z");
               Object[] aobject = new Object[1];
               boolean flag = true;
               aobject[0] = (long)axx;
               sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder, s2, aobject);
            } else {
               stringbuilder.append(axx);
            }
         }

         return stringbuilder.toString();
      } catch (Exception exception) {
         spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception);
         return s;
      }
   }

   public static sprmy spr_u2023__u25A4_/* $VF was: spr‣▤ */(Object... aobject) {
      sprmy sprmy = new spralq();

      int a;
      for (int j = a = 0; j < aobject.length; j = a) {
         sprmy.spr_u2545__u00AC_/* $VF was: spr╅¬ */(aobject[a], aobject[a++]);
      }

      return sprmy;
   }

   public static void spr_u232C__u25A4_/* $VF was: spr⌬▤ */(Exception exception) {
   }

   public static boolean spr_u2517__u25A5_/* $VF was: spr┗▥ */(byte[] abyte, byte[] abyte1) {
      if (abyte.length != abyte1.length) {
         return false;
      }

      int ax;
      for (int j = ax = 0; j < abyte.length; j = ++ax) {
         if (abyte[ax] != abyte1[ax]) {
            return false;
         }
      }

      return true;
   }

   public static sprmqja spr_u2541__u25A5_/* $VF was: spr╁▥ */(int i, long j) {
      return sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(i, (int)(j & 4294967295L & 255L), (int)((j & 4294967295L) >> 8 & 255L), (int)((j & 4294967295L) >> 16 & 255L));
   }

   public static sprgtja spr_u25A2__u25A5_/* $VF was: spr▢▥ */(long i) {
      return sprgtja.spr_u2339__u2440__uFEFF__u2014_/* $VF was: spr⌹⑀﻿— */((i & 4294967295L) << 32 | i >> 32 & 4294967295L);
   }

   public static long spr_u2153__u25A5_/* $VF was: spr⅓▥ */(long i) {
      long a;
      long k;
      return (
               (
                        (
                              k = ((a = (i & 4294967295L) - ((i & 4294967295L) >> 1 & 1431655765L)) & 4294967295L & 858993459L)
                                 + ((a & 4294967295L) >> 2 & 858993459L)
                           )
                           & 4294967295L
                     )
                     + ((k & 4294967295L) >> 4)
                  & 252645135L
            )
            * 16843009L
         >> 24;
   }

   public static float spr_u3027__u253A_/* $VF was: spr〧┺ */(float f, float f1, float f2) {
      if (f < f1) {
         return f1;
      }

      if (f > f2) {
         f = f2;
      }

      return f;
   }

   public static boolean spr_u252E__u25A5_/* $VF was: spr┮▥ */(float f, float f1) {
      boolean i = Float.isNaN(f);
      boolean j = Float.isNaN(f1);
      if (i == j) {
         if (i) {
            return true;
         }

         boolean ax;
         if ((ax = Float.isInfinite(f)) == Float.isInfinite(f1)) {
            if (ax) {
               boolean flag1;
               float f2;
               if (f < 0.0F) {
                  flag1 = true;
                  f2 = f1;
               } else {
                  flag1 = false;
                  f2 = f1;
               }

               return flag1 == f2 < 0.0F;
            } else {
               return f == f1;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }


    private static  boolean[] spr_u2556__u25A5_(int length, int ... indexToSet) {
        int a;
        boolean[] a2 = new boolean[length];
        int n = a = 0;
        while (n < indexToSet.length) {
            int n2 = indexToSet[a];
            a2[n2] = true;
            n = ++a;
        }
        return a2;
    }
}
