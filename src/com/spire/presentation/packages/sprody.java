package com.spire.presentation.packages;

import com.spire.presentation.AppException;

public final class sprody {
   public static final int spr_u201C_ = 3;
   public static final int spr_u2018_ = 1;
   public static final int spr_u2020_ = 0;
   public static final int spr_u2026_ = 5;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 6;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprlps.spr_u2156__u201C_/* $VF was: spr⅖“ */("|_\\U");
         case 1:
            return AppException.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002@'L.");
         case 2:
            return "End";
         case 3:
            return sprlps.spr_u2156__u201C_/* $VF was: spr⅖“ */("|UJD");
         case 4:
            return AppException.spr_u2156__u201C_/* $VF was: spr⅖“ */("u2@6L/P3");
         case 5:
            return sprlps.spr_u2156__u201C_/* $VF was: spr⅖“ */("w^VoaI\\S");
         default:
            return AppException.spr_u2156__u201C_/* $VF was: spr⅖“ */("p.N.J7K`f/K$L4L/K\u0005K5H`S!I5@n");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[6];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprlps.spr_u2156__u201C_/* $VF was: spr⅖“ */("|_\\U").equals(s)) {
         return 0;
      } else if (AppException.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002@'L.").equals(s)) {
         return 1;
      } else if ("End".equals(s)) {
         return 2;
      } else if (sprlps.spr_u2156__u201C_/* $VF was: spr⅖“ */("|UJD").equals(s)) {
         return 3;
      } else if (AppException.spr_u2156__u201C_/* $VF was: spr⅖“ */("u2@6L/P3").equals(s)) {
         return 4;
      } else if (sprlps.spr_u2156__u201C_/* $VF was: spr⅖“ */("w^VoaI\\S").equals(s)) {
         return 5;
      } else {
         throw new IllegalArgumentException(AppException.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015K+K/R.\u0005\u0003J.A)Q)J.`.P-\u0005.D-@n"));
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprlps.spr_u2156__u201C_/* $VF was: spr⅖“ */("|_\\U");
         case 1:
            return AppException.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002@'L.");
         case 2:
            return "End";
         case 3:
            return sprlps.spr_u2156__u201C_/* $VF was: spr⅖“ */("|UJD");
         case 4:
            return AppException.spr_u2156__u201C_/* $VF was: spr⅖“ */("u2@6L/P3");
         case 5:
            return sprlps.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\\TaI\\S");
         default:
            return AppException.spr_u2156__u201C_/* $VF was: spr⅖“ */("p.N.J7K`f/K$L4L/K\u0005K5H`S!I5@n");
      }
   }
}
