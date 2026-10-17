package com.spire.presentation.packages;

@sprtea
public class sprfmn {
   private static float[] spr_u2020_;
   private static float[] spr_u2026_;
   private static float[] spr_u203C_;
   private static float[] spr_u201D_;
   private static float[] spr_u2031_;

   @sprtea
   public static boolean spr_u232D__u250B_/* $VF was: spr⌭┋ */(int i, int j) {
      switch (j) {
         case 0:

            return i == 0;
         case 1:
            if (i == 2) {
               return true;
            }

            return false;
         default:
            return false;
      }
   }

   @sprtea
   public static int spr_u2243__u250B_/* $VF was: spr≃┋ */(sprtbp sprtbp) {
      switch (sprtbp.spr_u2525__u2520_/* $VF was: spr┥┠ */()) {
         case 1:

            return 2;
         case 2:
            return 1;
         default:
            switch (sprtbp.spr_u257F__u2527_/* $VF was: spr╿┧ */()) {
               case 1:

                  return 2;
               case 2:
                  return 1;
               default:
                  if (sprtbp.spr_u252E__u00A7_/* $VF was: spr┮§ */() != 0) {
                     switch (sprtbp.spr_u252A__u2527_/* $VF was: spr┪┧ */()) {
                        case 2:

                           return 1;
                     }
                  }

                  return 0;
            }
      }
   }

   @sprtea
   public static int spr_u25A6__u250A_/* $VF was: spr▦┊ */(sprtbp sprtbp) {
      switch (sprtbp.spr_u2547__u00A9_/* $VF was: spr╇© */()) {
         case 1:

            return 2;
         case 2:
            return 1;
         default:
            return 0;
      }
   }

   @sprtea
   public static float[] spr_u2516__u250A_/* $VF was: spr┖┊ */(sprtbp sprtbp, boolean i) {
      float[] afloat;
      float[] afloat2;
      switch (sprtbp.spr_u252E__u00A7_/* $VF was: spr┮§ */()) {
         case 0:
            afloat2 = spr_u2031_;


            afloat = spr_u2031_;
            break;
         case 1:
            afloat2 = afloat = spr_u203C_;
            break;
         case 2:
            afloat2 = afloat = spr_u2026_;
            break;
         case 3:
            afloat2 = afloat = spr_u2020_;
            break;
         case 4:
            afloat2 = afloat = spr_u201D_;
            break;
         case 5:
            afloat2 = afloat = sprtbp.spr_u2500__u250F_/* $VF was: spr─┏ */();
            break;
         default:
            throw new IllegalStateException(sprbgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fz2z6c74=u*|yg-m5qw"));
      }

      afloat2 = new float[afloat2.length];
      boolean flag = true;
      float[] afloat1 = afloat2;
      System.arraycopy(afloat, 0, afloat1, 0, afloat.length);
      spr_u244A__u250B_/* $VF was: spr⑊┋ */(sprtbp, afloat1, (boolean)i);
      return afloat1;
   }

   static {
      float[] afloat = new float[0];
      boolean flag = true;
      spr_u2031_ = afloat;
      afloat = new float[2];
      flag = true;
      afloat[0] = 3.0F;
      afloat[1] = 1.0F;
      spr_u203C_ = afloat;
      afloat = new float[2];
      flag = true;
      afloat[0] = 1.0F;
      afloat[1] = 1.0F;
      spr_u2026_ = afloat;
      afloat = new float[4];
      flag = true;
      afloat[0] = 3.0F;
      afloat[1] = 1.0F;
      afloat[2] = 1.0F;
      afloat[3] = 1.0F;
      spr_u2020_ = afloat;
      afloat = new float[6];
      flag = true;
      afloat[0] = 3.0F;
      afloat[1] = 1.0F;
      afloat[2] = 1.0F;
      afloat[3] = 1.0F;
      afloat[4] = 1.0F;
      afloat[5] = 1.0F;
      spr_u201D_ = afloat;
   }

   @sprtea
   public static boolean spr_u257A__u250A_/* $VF was: spr╺┊ */(int i, int j) {
      switch (j) {
         case 0:

            return i == 0;
         case 1:
            if (i == 2) {
               return true;
            }

            return false;
         case 2:
            if (i == 1) {
               return true;
            }

            return false;
         default:
            return false;
      }
   }


    private static  void spr_u244A__u250B_(sprtbp arg0, float[] arg1, boolean arg2) {
        int n;
        float f = spryxp.spr_u2541__u2523_(arg0.spr_u222B__u00AC_()) ? 1.0f : arg0.spr_u222B__u00AC_();
        int n2 = n = 0;
        while (n2 < arg1.length) {
            float f2;
            if (spryxp.spr_u253C__u2523_(n)) {
                f2 = arg1[n];
                if (arg2) {
                    f2 += 1.0f;
                }
                arg1[n] = f2 * f;
            } else {
                f2 = arg1[n];
                if (arg2) {
                    f2 -= 1.0f;
                }
                arg1[n] = f2 * f;
            }
            n2 = ++n;
        }
    }
}
