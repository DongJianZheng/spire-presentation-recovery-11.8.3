package com.spire.presentation.packages;

@sprtea
public class sprjdp {
   public float[][] spr_u201D_ ;
   public static final int spr_u2031_ = 5;

   public void spr_u2512__u2520_/* $VF was: spr┒┠ */(int i, int j, float f) {
      if (i <= 4 && j <= 4) {
         this.spr_u201D_[i][j] = f;
      } else {
         throw new IndexOutOfBoundsException(
            sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("+b,\u007f\u0003\u007f\u001d]\u000ed\u001dy\u00170\u0007q\u001c0\u001cy\u0015uO%\u0017%A")
         );
      }
   }

   public boolean spr_u251D__u2520_/* $VF was: spr┝┠ */() {
      int i;
      int j;
      for (int l = i = 0; l < 5; l = ++i) {
         for (int k = j = 0; k < 5; k = ++j) {
            float f = this.spr_u201D_[i][j];
            if (i == j && f != 1.0F || i != j && f != 0.0F) {
               return false;
            }
         }
      }

      return true;
   }

   

   public static sprwbp spr_u2533__u2527_/* $VF was: spr┳┧ */(sprwbp sprwbp, sprjdp sprjdp) {
      int i = spryxp.spr_u2553__u252B_/* $VF was: spr╓┫ */(
         sprwbp.spr_u2557__uFE3C_/* $VF was: spr╗︼ */() * sprjdp.spr_u21AE__u2013_/* $VF was: spr↮– */(0, 0)
            + sprwbp.spr_u2584__u2020_/* $VF was: spr▄† */() * sprjdp.spr_u21AE__u2013_/* $VF was: spr↮– */(1, 0)
            + sprwbp.spr_u2512__u00AC_/* $VF was: spr┒¬ */() * sprjdp.spr_u21AE__u2013_/* $VF was: spr↮– */(2, 0)
            + sprwbp.spr_u2026__u00A9_/* $VF was: spr…© */() * sprjdp.spr_u21AE__u2013_/* $VF was: spr↮– */(3, 0)
            + 255.0F * sprjdp.spr_u21AE__u2013_/* $VF was: spr↮– */(4, 0)
      );
      int j = spryxp.spr_u2553__u252B_/* $VF was: spr╓┫ */(
         sprwbp.spr_u2557__uFE3C_/* $VF was: spr╗︼ */() * sprjdp.spr_u21AE__u2013_/* $VF was: spr↮– */(0, 1)
            + sprwbp.spr_u2584__u2020_/* $VF was: spr▄† */() * sprjdp.spr_u21AE__u2013_/* $VF was: spr↮– */(1, 1)
            + sprwbp.spr_u2512__u00AC_/* $VF was: spr┒¬ */() * sprjdp.spr_u21AE__u2013_/* $VF was: spr↮– */(2, 1)
            + sprwbp.spr_u2026__u00A9_/* $VF was: spr…© */() * sprjdp.spr_u21AE__u2013_/* $VF was: spr↮– */(3, 1)
            + 255.0F * sprjdp.spr_u21AE__u2013_/* $VF was: spr↮– */(4, 1)
      );
      int k = spryxp.spr_u2553__u252B_/* $VF was: spr╓┫ */(
         sprwbp.spr_u2557__uFE3C_/* $VF was: spr╗︼ */() * sprjdp.spr_u21AE__u2013_/* $VF was: spr↮– */(0, 2)
            + sprwbp.spr_u2584__u2020_/* $VF was: spr▄† */() * sprjdp.spr_u21AE__u2013_/* $VF was: spr↮– */(1, 2)
            + sprwbp.spr_u2512__u00AC_/* $VF was: spr┒¬ */() * sprjdp.spr_u21AE__u2013_/* $VF was: spr↮– */(2, 2)
            + sprwbp.spr_u2026__u00A9_/* $VF was: spr…© */() * sprjdp.spr_u21AE__u2013_/* $VF was: spr↮– */(3, 2)
            + 255.0F * sprjdp.spr_u21AE__u2013_/* $VF was: spr↮– */(4, 2)
      );
      int l = spryxp.spr_u2553__u252B_/* $VF was: spr╓┫ */(
         sprwbp.spr_u2557__uFE3C_/* $VF was: spr╗︼ */() * sprjdp.spr_u21AE__u2013_/* $VF was: spr↮– */(0, 3)
            + sprwbp.spr_u2584__u2020_/* $VF was: spr▄† */() * sprjdp.spr_u21AE__u2013_/* $VF was: spr↮– */(1, 3)
            + sprwbp.spr_u2512__u00AC_/* $VF was: spr┒¬ */() * sprjdp.spr_u21AE__u2013_/* $VF was: spr↮– */(2, 3)
            + sprwbp.spr_u2026__u00A9_/* $VF was: spr…© */() * sprjdp.spr_u21AE__u2013_/* $VF was: spr↮– */(3, 3)
            + 255.0F * sprjdp.spr_u21AE__u2013_/* $VF was: spr↮– */(4, 3)
      );
      return new sprwbp(l, i, j, k);
   }

   

   public static com.spire.presentation.packages.sprjdp spr_u2534__u2527_(com.spire.presentation.packages.sprjdp arg0, com.spire.presentation.packages.sprjdp arg1) {
      if (!(arg0 != null)) {
         java.lang.NullPointerException recoveredValue3 = new java.lang.NullPointerException((java.lang.String)((com.spire.presentation.packages.sprplc.spr_u2156__u201C_((java.lang.String)(("\n(\u00009+,\u0012?\u000f5"))))));
         throw recoveredValue3;
      }
      if (!(arg1 != null)) {
         java.lang.NullPointerException recoveredValue7 = new java.lang.NullPointerException((java.lang.String)((com.spire.presentation.packages.sprrdz.spr_u2156__u201C_((java.lang.String)(("\u001dy\bx\u001b]\u000ed\u001dy\u0017"))))));
         throw recoveredValue7;
      }
      com.spire.presentation.packages.sprjdp recoveredValue9 = new com.spire.presentation.packages.sprjdp((boolean)(((0 & 1) != 0)));
      com.spire.presentation.packages.sprjdp recoveredValue10 = recoveredValue9;
      int recoveredValue11 = 0;
      int recoveredValue12 = (int)(recoveredValue11);
      int recoveredValue13 = (int)(0);
      looprecoveredValue14: while (true) {
         if (recoveredValue13 >= 5) {
            return (com.spire.presentation.packages.sprjdp)(recoveredValue10);
         } else {
            int recoveredValue15 = 0;
            int recoveredValue16 = (int)(recoveredValue15);
            int recoveredValue17 = (int)(0);
            looprecoveredValue18: while (true) {
               if (recoveredValue17 >= 5) {
                  int recoveredValue19 = recoveredValue12 + (1);
                  int recoveredValue20 = (int)(recoveredValue19);
                  int recoveredValue21 = (int)(recoveredValue19);
                  recoveredValue12 = recoveredValue20;
                  recoveredValue13 = recoveredValue21;
                  continue looprecoveredValue14;
               } else {
                  int recoveredValue22 = 0;
                  int recoveredValue23 = (int)(recoveredValue22);
                  int recoveredValue24 = (int)(0);
                  looprecoveredValue25: while (true) {
                     if (recoveredValue24 >= 5) {
                        int recoveredValue26 = recoveredValue16 + (1);
                        int recoveredValue27 = (int)(recoveredValue26);
                        int recoveredValue28 = (int)(recoveredValue26);
                        recoveredValue16 = recoveredValue27;
                        recoveredValue17 = recoveredValue28;
                        continue looprecoveredValue18;
                     } else {
                        float recoveredValue29 = ((com.spire.presentation.packages.sprjdp)(recoveredValue10)).spr_u21AE__u2013_((int)(recoveredValue12), (int)(recoveredValue16));
                        float recoveredValue30 = ((com.spire.presentation.packages.sprjdp)(arg0)).spr_u21AE__u2013_((int)(recoveredValue12), (int)(recoveredValue23));
                        float recoveredValue31 = ((com.spire.presentation.packages.sprjdp)(arg1)).spr_u21AE__u2013_((int)(recoveredValue23), (int)(recoveredValue16));
                        int recoveredValue32 = recoveredValue23 + (1);
                        float recoveredValue33 = (recoveredValue30 * recoveredValue31);
                        float recoveredValue34 = (recoveredValue29 + recoveredValue33);
                        ((com.spire.presentation.packages.sprjdp)(recoveredValue10)).spr_u2512__u2520_((int)(recoveredValue12), (int)(recoveredValue16), (float)(recoveredValue34));
                        int recoveredValue35 = (int)(recoveredValue32);
                        int recoveredValue36 = (int)(recoveredValue32);
                        recoveredValue23 = recoveredValue35;
                        recoveredValue24 = recoveredValue36;
                        continue looprecoveredValue25;
                     }
                  }
               }
            }
         }
      }
   }

   public float spr_u21AE__u2013_/* $VF was: spr↮– */(int i, int j) {
      return this.spr_u201D_[i][j];
   }


   public sprjdp(float[][] arg0) {
      super();
      float[][] recoveredValue0 = new float[5][5];
      this.spr_u201D_ = recoveredValue0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue1);
      int recoveredValue3 = (int)(0);
      looprecoveredValue4: while (true) {
         if (recoveredValue3 >= 5) {
            return;
         } else {
            int recoveredValue5 = 0;
            int recoveredValue6 = (int)(recoveredValue5);
            int recoveredValue7 = (int)(0);
            looprecoveredValue8: while (true) {
               if (recoveredValue7 >= 5) {
                  int recoveredValue9 = recoveredValue2 + (1);
                  int recoveredValue10 = (int)(recoveredValue9);
                  int recoveredValue11 = (int)(recoveredValue9);
                  recoveredValue2 = recoveredValue10;
                  recoveredValue3 = recoveredValue11;
                  continue looprecoveredValue4;
               } else {
                  float[][] recoveredValue12 = ((com.spire.presentation.packages.sprjdp)(this)).spr_u201D_;
                  float[] recoveredValue13 = recoveredValue12[recoveredValue2];
                  float[] recoveredValue14 = arg0[recoveredValue2];
                  float recoveredValue15 = recoveredValue14[recoveredValue6];
                  int recoveredValue16 = recoveredValue6 + (1);
                  recoveredValue13[recoveredValue6] = recoveredValue15;
                  int recoveredValue17 = (int)(recoveredValue16);
                  int recoveredValue18 = (int)(recoveredValue16);
                  recoveredValue6 = recoveredValue17;
                  recoveredValue7 = recoveredValue18;
                  continue looprecoveredValue8;
               }
            }
         }
      }
   }

   private sprjdp(boolean arg0) {
      super();
      float[][] recoveredValue0 = new float[5][5];
      this.spr_u201D_ = recoveredValue0;
      if ((arg0 ? 1 : 0) == 0) {
         return;
      } else {
         int recoveredValue1 = 0;
         int recoveredValue2 = (int)(recoveredValue1);
         int recoveredValue3 = (int)(0);
         looprecoveredValue4: while (true) {
            if (recoveredValue3 >= 5) {
               return;
            } else {
               float[][] recoveredValue5 = ((com.spire.presentation.packages.sprjdp)(this)).spr_u201D_;
               float[] recoveredValue6 = recoveredValue5[recoveredValue2];
               int recoveredValue7 = recoveredValue2 + (1);
               recoveredValue6[recoveredValue2] = 1.0F;
               int recoveredValue8 = (int)(recoveredValue7);
               int recoveredValue9 = (int)(recoveredValue7);
               recoveredValue2 = recoveredValue8;
               recoveredValue3 = recoveredValue9;
               continue looprecoveredValue4;
            }
         }
      }
   }

   public sprjdp() {
      this((boolean)(((1 & 1) != 0)));
      return;
   }
}
