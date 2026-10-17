package com.spire.presentation.packages;

import java.security.SecureRandom;

public abstract class sprfob {
   public static void spr_u2506__u203C_/* $VF was: spr┆‼ */(int[] aint, int[] aint1, int[] aint2, int[] aint3) {
      int i;
      if (sprrpb.spr_u2102__u203B_/* $VF was: sprℂ※ */(i = aint.length, aint1, aint2, aint3) != 0) {
         sprrpb.spr_u2551__u203C_/* $VF was: spr║‼ */(i, aint, aint3);
      }
   }

   public static int[] spr_u3027__u203B_/* $VF was: spr〧※ */(int[] aint) {
      int i = aint.length;
      SecureRandom securerandom = new SecureRandom();
      int[] aint1 = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(i);
      int j;
      int i1 = j = aint[i - 1];
      j = i1
         | i1 >>> 1
         | (i1 | i1 >>> 1) >>> 2
         | (i1 | i1 >>> 1 | (i1 | i1 >>> 1) >>> 2) >>> 4
         | (i1 | i1 >>> 1 | (i1 | i1 >>> 1) >>> 2 | (i1 | i1 >>> 1 | (i1 | i1 >>> 1) >>> 2) >>> 4) >>> 8
         | (
               i1
                  | i1 >>> 1
                  | (i1 | i1 >>> 1) >>> 2
                  | (i1 | i1 >>> 1 | (i1 | i1 >>> 1) >>> 2) >>> 4
                  | (i1 | i1 >>> 1 | (i1 | i1 >>> 1) >>> 2 | (i1 | i1 >>> 1 | (i1 | i1 >>> 1) >>> 2) >>> 4) >>> 8
            )
            >>> 16;

      do {
         int k;
         for (int l = k = 0; l != i; l = k) {
            int j1 = k;
            int k1 = securerandom.nextInt();
            k++;
            aint1[j1] = k1;
         }

         aint1[i - 1] = aint1[i - 1] & j;
      } while (sprrpb.spr_u00A7__u203C_/* $VF was: spr§‼ */(i, aint1, aint));

      return aint1;
   }

   public static int spr_u2595__u203C_/* $VF was: spr▕‼ */(int i) {
      int j = i;
      j *= 2 - i * j;
      j *= 2 - i * j;
      j *= 2 - i * j;
      int k;
      return k = j * (2 - i * j);
   }

   public static void spr_u215D__u203B_/* $VF was: spr⅝※ */(int[] aint, int[] aint1, int[] aint2, int[] aint3) {
      int i;
      if (sprrpb.spr_u2580__u203C_/* $VF was: spr▀‼ */(i = aint.length, aint1, aint2, aint3) != 0) {
         sprrpb.spr_u252E__u203C_/* $VF was: spr┮‼ */(i, aint, aint3);
      }
   }

   public static void spr_u2020__u203C_/* $VF was: spr†‼ */(int[] aint, int[] aint1, int[] aint2) {
      int i;
      if (sprrpb.spr_u2578__u2042_/* $VF was: spr╸⁂ */(i = aint.length, aint1)) {
         throw new IllegalArgumentException(sprriia.spr_u2156__u201C_/* $VF was: spr⅖“ */("]t],\u0019m\u0014b\u0015xZn\u001f,J"));
      }

      if (sprrpb.spr_u253F__u203C_/* $VF was: spr┿‼ */(i, aint1)) {
         System.arraycopy(aint1, 0, aint2, 0, i);
      } else {
         int[] aint3 = sprrpb.spr_u2539__u2042_/* $VF was: spr┹⁂ */(i, aint1);
         int[] aint4 = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(i);
         aint4[0] = 1;
         int j = 0;
         if ((aint3[0] & 1) == 0) {
            j = spr_u25A4__u203C_/* $VF was: spr▤‼ */(aint, aint3, i, aint4, j);
         }

         if (sprrpb.spr_u253F__u203C_/* $VF was: spr┿‼ */(i, aint3)) {
            spr_u222E__u203C_/* $VF was: spr∮‼ */(aint, j, aint4, aint2);
         } else {
            int[] aint5 = sprrpb.spr_u2539__u2042_/* $VF was: spr┹⁂ */(i, aint);
            int[] aint6 = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(i);
            int k = 0;
            int l = i;

            while (true) {
               for (int[] aint7 = aint3; aint7[l - 1] == 0 && aint5[l - 1] == 0; l--) {
                  aint7 = aint3;
               }

               if (sprrpb.spr_u00A7__u203C_/* $VF was: spr§‼ */(l, aint3, aint5)) {
                  sprrpb.spr_u2551__u203C_/* $VF was: spr║‼ */(l, aint5, aint3);
                  j += sprrpb.spr_u2551__u203C_/* $VF was: spr║‼ */(i, aint6, aint4) - k;
                  j = spr_u25A4__u203C_/* $VF was: spr▤‼ */(aint, aint3, l, aint4, j);
                  if (sprrpb.spr_u253F__u203C_/* $VF was: spr┿‼ */(l, aint3)) {
                     spr_u222E__u203C_/* $VF was: spr∮‼ */(aint, j, aint4, aint2);
                     return;
                  }
               } else {
                  sprrpb.spr_u2551__u203C_/* $VF was: spr║‼ */(l, aint3, aint5);
                  k += sprrpb.spr_u2551__u203C_/* $VF was: spr║‼ */(i, aint4, aint6) - j;
                  k = spr_u25A4__u203C_/* $VF was: spr▤‼ */(aint, aint5, l, aint6, k);
                  if (sprrpb.spr_u253F__u203C_/* $VF was: spr┿‼ */(l, aint5)) {
                     spr_u222E__u203C_/* $VF was: spr∮‼ */(aint, k, aint6, aint2);
                     return;
                  }
               }
            }
         }
      }
   }

   private static int spr_u25A4__u203C_(int[] arg0, int[] arg1, int arg2, int[] arg3, int arg4) {
      int var5 = arg0.length;
      int var6 = 0;

      for(int[] var10000 = arg1; var10000[0] == 0; var10000 = arg1) {
         var6 += 32;
         sprrpb.spr_u246B__u203B_(arg2, arg1, 0);
      }

      int var7;
      if ((var7 = spr_u2508__u203C_(arg1[0])) > 0) {
         sprrpb.spr_u2550__u203B_(arg2, arg1, var7, 0);
         var6 += var7;
      }

      for(int var9 = var7 = 0; var9 < var6; var9 = var7) {
         label28: {
            if ((arg3[0] & 1) != 0) {
               if (arg4 < 0) {
                  arg4 += sprrpb.spr_u252E__u203C_(var5, arg0, arg3);
                  var9 = var5;
                  break label28;
               }

               arg4 += sprrpb.spr_u2551__u203C_(var5, arg0, arg3);
            }

            var9 = var5;
         }

         ++var7;
         sprrpb.spr_u2505__u2042_(var9, arg3, arg4);
      }

      return arg4;
   }

   private static void spr_u222E__u203C_(int[] arg0, int arg1, int[] arg2, int[] arg3) {
      if (arg1 < 0) {
         sprrpb.spr_u2102__u203B_(arg0.length, arg2, arg0, arg3);
      } else {
         System.arraycopy(arg2, 0, arg3, 0, arg0.length);
      }
   }


    private static  int spr_u2508__u203C_(int arg0) {
        int n = 0;
        int n2 = arg0;
        while ((n2 & 1) == 0) {
            ++n;
            n2 = arg0 >>>= 1;
        }
        return n;
    }
}
