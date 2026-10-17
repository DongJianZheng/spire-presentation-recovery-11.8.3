package com.spire.presentation.packages;

@sprtea
public class sprhto {
   private static float[] spr_u2020_;
   private static float[] spr_u2026_;
   private static float[] spr_u203C_;
   private static float[] spr_u201D_;
   private static float[] spr_u2031_;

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
            afloat2 = spr_u201D_;


            afloat = spr_u201D_;
            break;
         case 1:
            afloat2 = afloat = spr_u2020_;
            break;
         case 2:
            afloat2 = afloat = spr_u2026_;
            break;
         case 3:
            afloat2 = afloat = spr_u2031_;
            break;
         case 4:
            afloat2 = afloat = spr_u203C_;
            break;
         case 5:
            afloat2 = afloat = sprtbp.spr_u2500__u250F_/* $VF was: spr─┏ */();
            break;
         default:
            throw new IllegalStateException(sprcma.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u0014,\u0014(\r)Z#\u001b4\u0012g\t3\u0003+\u001fi"));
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
      spr_u201D_ = afloat;
      afloat = new float[2];
      flag = true;
      afloat[0] = 3.0F;
      afloat[1] = 1.0F;
      spr_u2020_ = afloat;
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
      spr_u2031_ = afloat;
      afloat = new float[6];
      flag = true;
      afloat[0] = 3.0F;
      afloat[1] = 1.0F;
      afloat[2] = 1.0F;
      afloat[3] = 1.0F;
      afloat[4] = 1.0F;
      afloat[5] = 1.0F;
      spr_u203C_ = afloat;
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

   private static void spr_u244A__u250B_(com.spire.presentation.packages.sprtbp arg0, float[] arg1, boolean arg2) {
      float[] recoveredValue0 = new float[2];
      recoveredValue0[0] = 1.0F;
      float recoveredValue1 = ((com.spire.presentation.packages.sprtbp)(arg0)).spr_u222B__u00AC_();
      recoveredValue0[1] = recoveredValue1;
      float recoveredValue2 = com.spire.presentation.packages.spryxp.spr_u2512__u252B_((float[])(recoveredValue0));
      float recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = arg1.length;
         if (recoveredValue6 >= recoveredValue8) {
            return;
         } else {
            long recoveredValue9 = (long)(recoveredValue5);
            boolean recoveredValue10 = com.spire.presentation.packages.spryxp.spr_u253C__u2523_((long)(recoveredValue9));
            if ((recoveredValue10 ? 1 : 0) == 0) {
               float recoveredValue11 = arg1[recoveredValue5];
               float recoveredValue12 = recoveredValue11;
               if ((arg2 ? 1 : 0) == 0) {
                  float recoveredValue13 = (recoveredValue12 * recoveredValue3);
                  arg1[recoveredValue5] = recoveredValue13;
                  int recoveredValue14 = recoveredValue5 + (1);
                  int recoveredValue15 = (int)(recoveredValue14);
                  int recoveredValue16 = (int)(recoveredValue14);
                  recoveredValue5 = recoveredValue15;
                  recoveredValue6 = recoveredValue16;
                  continue looprecoveredValue7;
               } else {
                  float recoveredValue17 = (recoveredValue12 - 1.0F);
                  float recoveredValue18 = recoveredValue17;
                  float recoveredValue19 = (recoveredValue18 * recoveredValue3);
                  arg1[recoveredValue5] = recoveredValue19;
                  int recoveredValue20 = recoveredValue5 + (1);
                  int recoveredValue21 = (int)(recoveredValue20);
                  int recoveredValue22 = (int)(recoveredValue20);
                  recoveredValue5 = recoveredValue21;
                  recoveredValue6 = recoveredValue22;
                  continue looprecoveredValue7;
               }
            } else {
               float recoveredValue23 = arg1[recoveredValue5];
               float recoveredValue24 = recoveredValue23;
               if ((arg2 ? 1 : 0) == 0) {
                  float recoveredValue25 = (recoveredValue24 * recoveredValue3);
                  arg1[recoveredValue5] = recoveredValue25;
                  int recoveredValue26 = recoveredValue5 + (1);
                  int recoveredValue27 = (int)(recoveredValue26);
                  int recoveredValue28 = (int)(recoveredValue26);
                  recoveredValue5 = recoveredValue27;
                  recoveredValue6 = recoveredValue28;
                  continue looprecoveredValue7;
               } else {
                  float recoveredValue29 = (recoveredValue24 + 1.0F);
                  float recoveredValue30 = recoveredValue29;
                  float recoveredValue31 = (recoveredValue30 * recoveredValue3);
                  arg1[recoveredValue5] = recoveredValue31;
                  int recoveredValue32 = recoveredValue5 + (1);
                  int recoveredValue33 = (int)(recoveredValue32);
                  int recoveredValue34 = (int)(recoveredValue32);
                  recoveredValue5 = recoveredValue33;
                  recoveredValue6 = recoveredValue34;
                  continue looprecoveredValue7;
               }
            }
         }
      }
   }
}
