package com.spire.presentation.packages;


import com.spire.presentation.packages.sprgtja;
import com.spire.presentation.packages.sprpgaa;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprwgs;
@sprtea
public class spreqp {
   public static sprgtja spr_u203C_ = new sprgtja(2006, 1, 5, 19, 9, 1);
   private static boolean spr_u201D_ = false;
   private static final long spr_u2031_ = 504911232000000000L;

   public static sprgtja spr_u246B__u252B_/* $VF was: spr⑫┫ */(int i, int j, int k, int l, int i1, int j1, int k1) {
      return spr_u2520__u2523_/* $VF was: spr┠┣ */(i, j, k, l, i1, j1, k1, 0L);
   }

   public static sprgtja spr_u250E__u2523_/* $VF was: spr┎┣ */() {
      return spr_u201D_ ? spr_u203C_ : sprgtja.spr_u250E__u2523_/* $VF was: spr┎┣ */();
   }

   public static void spr_u224C__u2517_/* $VF was: spr≌┗ */(boolean i) {
      spr_u201D_ = (boolean)i;
   }

   public static void spr_u215E__u2520_/* $VF was: spr⅞┠ */() {
      spr_u201D_ = true;
   }

   public static long spr_u2500__u2523_/* $VF was: spr─┣ */(sprgtja sprgtja, String s) {
      long i;
      if ((i = sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() - 504911232000000000L) < 0L) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprwgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("%f\u0007f\u0018b\u0001b\u0007'\u001bf\u0018bO'")).append(s).toString()
         );
      } else {
         return i;
      }
   }

   public static sprgtja spr_u2589__u2523_/* $VF was: spr▉┣ */(long i, String s) {
      if (i < 0L) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprpgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("5`\u0017`\bd\u0011d\u0017!\u000b`\bd_!")).append(s).toString()
         );
      }

      long j = i + 504911232000000000L;
      return new sprgtja(j, 1L);
   }

   public static sprgtja spr_u2022__u252B_/* $VF was: spr•┫ */(int i, int j, int k, int l, int i1, int j1, int k1) {
      return spr_u2520__u2523_/* $VF was: spr┠┣ */(i, j, k, l, i1, j1, k1, 2L);
   }

   public static sprgtja spr_u2556__u252B_/* $VF was: spr╖┫ */(sprgtja sprgtja) {
      return spr_u201D_ ? sprgtja : sprgtja.spr_u3181__u233E__uFEFF__u2014_/* $VF was: sprㆁ⌾﻿— */();
   }

   private static /* synthetic */ sprgtja spr_u2520__u2523_(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, long arg7) {
        try {
            return new sprgtja(arg0, arg1, arg2, arg3, arg4, arg5, arg6, arg7);
        }
        catch (Exception exception) {
            return sprgtja.spr_u2042_;
        }
    }
}
