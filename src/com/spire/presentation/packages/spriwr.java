package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdvr;
import com.spire.presentation.packages.sprfcs;
import com.spire.presentation.packages.sprpgs;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprubs;
import java.util.ArrayList;
public class spriwr extends sprdvr {
   private double spr_u203C_;
   private double[] spr_u201D_;
   private sprsuja[] spr_u2031_;

   

   @Override
   public com.spire.presentation.packages.sprdvr spr_u233E__u2544_() {
      com.spire.presentation.packages.spriwr recoveredValue4 = new com.spire.presentation.packages.spriwr((double)((this.spr_u203C_)), (com.spire.presentation.packages.sprsuja[])((this.spr_u2031_)), (double[])((this.spr_u201D_)));
      return (com.spire.presentation.packages.sprdvr)(recoveredValue4);
   }

   @Override
   public com.spire.presentation.packages.sprdvr spr_u2538__u2545_(double arg0) {
      com.spire.presentation.packages.sprsuja[] recoveredValue0 = ((com.spire.presentation.packages.spriwr)(this)).spr_u2031_;
      int recoveredValue1 = recoveredValue0.length;
      com.spire.presentation.packages.sprsuja[] recoveredValue2 = new com.spire.presentation.packages.sprsuja[recoveredValue1];
      com.spire.presentation.packages.sprsuja[] recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprsuja[] recoveredValue4 = ((com.spire.presentation.packages.spriwr)(this)).spr_u2031_;
      int recoveredValue5 = recoveredValue4.length;
      double[] recoveredValue6 = new double[recoveredValue5];
      double[] recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprsuja[] recoveredValue8 = ((com.spire.presentation.packages.spriwr)(this)).spr_u2031_;
      com.spire.presentation.packages.sprsuja recoveredValue9 = recoveredValue8[0];
      com.spire.presentation.packages.sprsuja recoveredValue10 = recoveredValue9;
      int recoveredValue11 = 0;
      com.spire.presentation.packages.sprsuja recoveredValue12 = (com.spire.presentation.packages.sprsuja)(recoveredValue10);
      int recoveredValue13 = (int)(recoveredValue11);
      int recoveredValue14 = (int)(0);
      looprecoveredValue15: while (true) {
         com.spire.presentation.packages.sprsuja[] recoveredValue16 = ((com.spire.presentation.packages.spriwr)(this)).spr_u2031_;
         int recoveredValue17 = recoveredValue16.length;
         if (recoveredValue14 >= recoveredValue17) {
            double recoveredValue18 = 0.0D;
            int recoveredValue19 = 1;
            double recoveredValue20 = (double)(recoveredValue18);
            int recoveredValue21 = (int)(recoveredValue19);
            int recoveredValue22 = (int)(1);
            looprecoveredValue23: while (true) {
               com.spire.presentation.packages.sprsuja[] recoveredValue24 = ((com.spire.presentation.packages.spriwr)(this)).spr_u2031_;
               int recoveredValue25 = recoveredValue24.length;
               if (recoveredValue22 >= recoveredValue25) {
                  com.spire.presentation.packages.spriwr recoveredValue27 = new com.spire.presentation.packages.spriwr((double)(recoveredValue20), (com.spire.presentation.packages.sprsuja[])(recoveredValue3), (double[])(recoveredValue7));
                  return (com.spire.presentation.packages.sprdvr)(recoveredValue27);
               } else {
                  int recoveredValue28 = (recoveredValue21 - 1);
                  com.spire.presentation.packages.sprsuja recoveredValue29 = recoveredValue3[recoveredValue28];
                  com.spire.presentation.packages.sprsuja recoveredValue30 = recoveredValue3[recoveredValue21];
                  double recoveredValue31 = this.spr_u25A2__u2544_((com.spire.presentation.packages.sprsuja)(recoveredValue29), (com.spire.presentation.packages.sprsuja)(recoveredValue30));
                  recoveredValue7[recoveredValue21] = recoveredValue31;
                  int recoveredValue32 = recoveredValue21 + (1);
                  double recoveredValue33 = recoveredValue7[recoveredValue21];
                  double recoveredValue34 = (recoveredValue20 + recoveredValue33);
                  double recoveredValue35 = recoveredValue34;
                  double recoveredValue36 = (double)(recoveredValue35);
                  int recoveredValue37 = (int)(recoveredValue32);
                  int recoveredValue38 = (int)(recoveredValue32);
                  recoveredValue20 = recoveredValue36;
                  recoveredValue21 = recoveredValue37;
                  recoveredValue22 = recoveredValue38;
                  continue looprecoveredValue23;
               }
            }
         } else {
            com.spire.presentation.packages.sprsuja[] recoveredValue39 = ((com.spire.presentation.packages.spriwr)(this)).spr_u2031_;
            com.spire.presentation.packages.sprsuja recoveredValue40 = recoveredValue39[recoveredValue13];
            com.spire.presentation.packages.sprsuja recoveredValue41 = recoveredValue40;
            if (recoveredValue13 != 0) {
               com.spire.presentation.packages.sprsuja recoveredValue42 = recoveredValue41;
               com.spire.presentation.packages.sprubs recoveredValue52 = new com.spire.presentation.packages.sprubs((double)(((double)((((((com.spire.presentation.packages.sprsuja)(recoveredValue12)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue42)).spr_u2546__uFEFF__u2014_())))))), (double)(((double)((((((com.spire.presentation.packages.sprsuja)(recoveredValue12)).spr_u3181_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue42)).spr_u3181_())))))));
               com.spire.presentation.packages.sprubs recoveredValue53 = recoveredValue52;
               com.spire.presentation.packages.sprubs recoveredValue54 = ((com.spire.presentation.packages.sprubs)(recoveredValue52)).spr_u253D__u203C_();
               com.spire.presentation.packages.sprubs recoveredValue55 = recoveredValue54;
               com.spire.presentation.packages.sprsuja recoveredValue69 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue41)).spr_u2546__uFEFF__u2014_()))) - (((((com.spire.presentation.packages.sprubs)(recoveredValue55)).spr_u3180__u253D_()) * arg0))))))), (float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue41)).spr_u3181_()))) + (((((com.spire.presentation.packages.sprubs)(recoveredValue55)).spr_u2595__u253E_()) * arg0))))))));
               ((java.lang.Object[])(recoveredValue3))[recoveredValue13] = recoveredValue69;
               if (recoveredValue13 != 0) {
                  com.spire.presentation.packages.sprsuja recoveredValue70 = recoveredValue42;
                  int recoveredValue71 = recoveredValue13 + (1);
                  com.spire.presentation.packages.sprsuja recoveredValue72 = (com.spire.presentation.packages.sprsuja)(recoveredValue70);
                  int recoveredValue73 = (int)(recoveredValue71);
                  int recoveredValue74 = (int)(recoveredValue71);
                  recoveredValue12 = recoveredValue72;
                  recoveredValue13 = recoveredValue73;
                  recoveredValue14 = recoveredValue74;
                  continue looprecoveredValue15;
               } else {
                  com.spire.presentation.packages.sprsuja recoveredValue75 = recoveredValue12;
                  int recoveredValue76 = recoveredValue13 + (1);
                  com.spire.presentation.packages.sprsuja recoveredValue77 = (com.spire.presentation.packages.sprsuja)(recoveredValue75);
                  int recoveredValue78 = (int)(recoveredValue76);
                  int recoveredValue79 = (int)(recoveredValue76);
                  recoveredValue12 = recoveredValue77;
                  recoveredValue13 = recoveredValue78;
                  recoveredValue14 = recoveredValue79;
                  continue looprecoveredValue15;
               }
            } else {
               com.spire.presentation.packages.sprsuja[] recoveredValue80 = ((com.spire.presentation.packages.spriwr)(this)).spr_u2031_;
               int recoveredValue81 = (recoveredValue13 + 1);
               com.spire.presentation.packages.sprsuja recoveredValue82 = recoveredValue80[recoveredValue81];
               com.spire.presentation.packages.sprsuja recoveredValue83 = recoveredValue82;
               com.spire.presentation.packages.sprubs recoveredValue93 = new com.spire.presentation.packages.sprubs((double)(((double)((((((com.spire.presentation.packages.sprsuja)(recoveredValue12)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue83)).spr_u2546__uFEFF__u2014_())))))), (double)(((double)((((((com.spire.presentation.packages.sprsuja)(recoveredValue12)).spr_u3181_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue83)).spr_u3181_())))))));
               com.spire.presentation.packages.sprubs recoveredValue94 = recoveredValue93;
               com.spire.presentation.packages.sprubs recoveredValue95 = ((com.spire.presentation.packages.sprubs)(recoveredValue93)).spr_u253D__u203C_();
               com.spire.presentation.packages.sprubs recoveredValue96 = recoveredValue95;
               com.spire.presentation.packages.sprsuja recoveredValue110 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue41)).spr_u2546__uFEFF__u2014_()))) - (((((com.spire.presentation.packages.sprubs)(recoveredValue96)).spr_u3180__u253D_()) * arg0))))))), (float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue41)).spr_u3181_()))) + (((((com.spire.presentation.packages.sprubs)(recoveredValue96)).spr_u2595__u253E_()) * arg0))))))));
               ((java.lang.Object[])(recoveredValue3))[recoveredValue13] = recoveredValue110;
               if (recoveredValue13 != 0) {
                  com.spire.presentation.packages.sprsuja recoveredValue111 = recoveredValue83;
                  int recoveredValue112 = recoveredValue13 + (1);
                  com.spire.presentation.packages.sprsuja recoveredValue113 = (com.spire.presentation.packages.sprsuja)(recoveredValue111);
                  int recoveredValue114 = (int)(recoveredValue112);
                  int recoveredValue115 = (int)(recoveredValue112);
                  recoveredValue12 = recoveredValue113;
                  recoveredValue13 = recoveredValue114;
                  recoveredValue14 = recoveredValue115;
                  continue looprecoveredValue15;
               } else {
                  com.spire.presentation.packages.sprsuja recoveredValue116 = recoveredValue12;
                  int recoveredValue117 = recoveredValue13 + (1);
                  com.spire.presentation.packages.sprsuja recoveredValue118 = (com.spire.presentation.packages.sprsuja)(recoveredValue116);
                  int recoveredValue119 = (int)(recoveredValue117);
                  int recoveredValue120 = (int)(recoveredValue117);
                  recoveredValue12 = recoveredValue118;
                  recoveredValue13 = recoveredValue119;
                  recoveredValue14 = recoveredValue120;
                  continue looprecoveredValue15;
               }
            }
         }
      }
   }

   @Override
   public double spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u203C_;
   }

   @Override
   public com.spire.presentation.packages.sprubs spr_u2523__u2545_(double arg0, double arg1, boolean arg2) {
      double recoveredValue0 = 0.0D;
      java.lang.Object recoveredValue1 = null;
      java.lang.Object recoveredValue2 = null;
      com.spire.presentation.packages.sprsuja[] recoveredValue3 = new com.spire.presentation.packages.sprsuja[1];
      ((java.lang.Object[])(recoveredValue3))[0] = recoveredValue1;
      com.spire.presentation.packages.sprsuja[] recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprsuja[] recoveredValue5 = new com.spire.presentation.packages.sprsuja[1];
      ((java.lang.Object[])(recoveredValue5))[0] = recoveredValue2;
      com.spire.presentation.packages.sprsuja[] recoveredValue6 = recoveredValue5;
      double[] recoveredValue7 = new double[1];
      recoveredValue7[0] = recoveredValue0;
      double[] recoveredValue8 = recoveredValue7;
      this.spr_u2018__u2545_((double)(arg0), (com.spire.presentation.packages.sprsuja[])(recoveredValue4), (com.spire.presentation.packages.sprsuja[])(recoveredValue6), (double[])(recoveredValue8));
      com.spire.presentation.packages.sprsuja recoveredValue9 = recoveredValue4[0];
      com.spire.presentation.packages.sprsuja recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprsuja recoveredValue11 = recoveredValue6[0];
      com.spire.presentation.packages.sprsuja recoveredValue12 = recoveredValue11;
      double recoveredValue13 = recoveredValue8[0];
      double recoveredValue14 = recoveredValue13;
      com.spire.presentation.packages.sprfcs recoveredValue20 = new com.spire.presentation.packages.sprfcs((double)(((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue10)).spr_u2546__uFEFF__u2014_())))), (double)(((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue10)).spr_u3181_())))));
      com.spire.presentation.packages.sprfcs recoveredValue26 = new com.spire.presentation.packages.sprfcs((double)(((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue12)).spr_u2546__uFEFF__u2014_())))), (double)(((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue12)).spr_u3181_())))));
      com.spire.presentation.packages.sprubs recoveredValue27 = com.spire.presentation.packages.sprfcs.spr_u244A__u2543_((com.spire.presentation.packages.sprfcs)(recoveredValue20), (com.spire.presentation.packages.sprfcs)(recoveredValue26));
      com.spire.presentation.packages.sprubs recoveredValue28 = recoveredValue27;
      com.spire.presentation.packages.sprubs recoveredValue29 = ((com.spire.presentation.packages.sprubs)(recoveredValue27)).spr_u253D__u203C_();
      com.spire.presentation.packages.sprubs recoveredValue30 = recoveredValue29;
      if ((arg2 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprubs recoveredValue37 = new com.spire.presentation.packages.sprubs((double)((((((com.spire.presentation.packages.sprubs)(recoveredValue30)).spr_u3180__u253D_()) * arg1))), (double)((((-((((com.spire.presentation.packages.sprubs)(recoveredValue30)).spr_u2595__u253E_()))) * arg1))));
         return (com.spire.presentation.packages.sprubs)(recoveredValue37);
      } else {
         com.spire.presentation.packages.sprubs recoveredValue44 = new com.spire.presentation.packages.sprubs((double)((((-((((com.spire.presentation.packages.sprubs)(recoveredValue30)).spr_u3180__u253D_()))) * arg1))), (double)((((((com.spire.presentation.packages.sprubs)(recoveredValue30)).spr_u2595__u253E_()) * arg1))));
         return (com.spire.presentation.packages.sprubs)(recoveredValue44);
      }
   }

   @Override
   public com.spire.presentation.packages.sprfcs spr_u258E__u2544_(double arg0) {
      double recoveredValue0 = 0.0D;
      java.lang.Object recoveredValue1 = null;
      java.lang.Object recoveredValue2 = null;
      com.spire.presentation.packages.sprsuja[] recoveredValue3 = new com.spire.presentation.packages.sprsuja[1];
      ((java.lang.Object[])(recoveredValue3))[0] = recoveredValue1;
      com.spire.presentation.packages.sprsuja[] recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprsuja[] recoveredValue5 = new com.spire.presentation.packages.sprsuja[1];
      ((java.lang.Object[])(recoveredValue5))[0] = recoveredValue2;
      com.spire.presentation.packages.sprsuja[] recoveredValue6 = recoveredValue5;
      double[] recoveredValue7 = new double[1];
      recoveredValue7[0] = recoveredValue0;
      double[] recoveredValue8 = recoveredValue7;
      this.spr_u2018__u2545_((double)(arg0), (com.spire.presentation.packages.sprsuja[])(recoveredValue4), (com.spire.presentation.packages.sprsuja[])(recoveredValue6), (double[])(recoveredValue8));
      com.spire.presentation.packages.sprsuja recoveredValue9 = recoveredValue4[0];
      com.spire.presentation.packages.sprsuja recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprsuja recoveredValue11 = recoveredValue6[0];
      com.spire.presentation.packages.sprsuja recoveredValue12 = recoveredValue11;
      double recoveredValue13 = recoveredValue8[0];
      double recoveredValue14 = recoveredValue13;
      com.spire.presentation.packages.sprfcs recoveredValue32 = new com.spire.presentation.packages.sprfcs((double)(((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue10)).spr_u2546__uFEFF__u2014_()))) + ((((double)((((((com.spire.presentation.packages.sprsuja)(recoveredValue12)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue10)).spr_u2546__uFEFF__u2014_()))))) * recoveredValue14))))), (double)(((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue10)).spr_u3181_()))) + ((((double)((((((com.spire.presentation.packages.sprsuja)(recoveredValue12)).spr_u3181_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue10)).spr_u3181_()))))) * recoveredValue14))))));
      return (com.spire.presentation.packages.sprfcs)(recoveredValue32);
   }


   private double spr_u25A2__u2544_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue2 = (recoveredValue0 - recoveredValue1);
      float recoveredValue3 = recoveredValue2;
      float recoveredValue4 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      float recoveredValue5 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
      float recoveredValue6 = (recoveredValue4 - recoveredValue5);
      float recoveredValue7 = recoveredValue6;
      float recoveredValue8 = (recoveredValue3 * recoveredValue3);
      float recoveredValue9 = (recoveredValue7 * recoveredValue7);
      float recoveredValue10 = (recoveredValue8 + recoveredValue9);
      double recoveredValue11 = (double)(recoveredValue10);
      double recoveredValue12 = java.lang.Math.sqrt((double)(recoveredValue11));
      return (double)(recoveredValue12);
   }

   private double spr_u25A9__u2544_(com.spire.presentation.packages.sprfcs arg0, com.spire.presentation.packages.sprfcs arg1, com.spire.presentation.packages.sprfcs arg2, com.spire.presentation.packages.sprfcs arg3) {
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprpgs recoveredValue4 = new com.spire.presentation.packages.sprpgs();
      com.spire.presentation.packages.sprpgs recoveredValue5 = recoveredValue4;
      java.util.ArrayList[] recoveredValue6 = new java.util.ArrayList[1];
      ((java.lang.Object[])(recoveredValue6))[0] = recoveredValue2;
      java.util.ArrayList[] recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprsuja recoveredValue8 = ((com.spire.presentation.packages.sprfcs)(arg0)).spr_u2042__u2544_();
      com.spire.presentation.packages.sprsuja recoveredValue9 = ((com.spire.presentation.packages.sprfcs)(arg1)).spr_u2042__u2544_();
      com.spire.presentation.packages.sprsuja recoveredValue10 = ((com.spire.presentation.packages.sprfcs)(arg2)).spr_u2042__u2544_();
      com.spire.presentation.packages.sprsuja recoveredValue11 = ((com.spire.presentation.packages.sprfcs)(arg3)).spr_u2042__u2544_();
      ((com.spire.presentation.packages.sprpgs)(recoveredValue5)).spr_u25A1__u2547_((com.spire.presentation.packages.sprsuja)(recoveredValue8), (com.spire.presentation.packages.sprsuja)(recoveredValue9), (com.spire.presentation.packages.sprsuja)(recoveredValue10), (com.spire.presentation.packages.sprsuja)(recoveredValue11), (java.util.ArrayList[])(recoveredValue7));
      java.util.ArrayList recoveredValue12 = recoveredValue6[0];
      java.util.ArrayList recoveredValue13 = recoveredValue12;
      com.spire.presentation.packages.sprsuja[] recoveredValue14 = new com.spire.presentation.packages.sprsuja[0];
      java.lang.Object[] recoveredValue15 = ((java.util.ArrayList)(recoveredValue13)).toArray((java.lang.Object[])(recoveredValue14));
      com.spire.presentation.packages.sprsuja[] recoveredValue16 = (com.spire.presentation.packages.sprsuja[])(recoveredValue15);
      com.spire.presentation.packages.sprsuja[] recoveredValue17 = (com.spire.presentation.packages.sprsuja[])(recoveredValue16);
      ((com.spire.presentation.packages.spriwr)(this)).spr_u2031_ = recoveredValue17;
      int recoveredValue18 = ((java.util.ArrayList)(recoveredValue13)).size();
      double[] recoveredValue19 = new double[recoveredValue18];
      ((com.spire.presentation.packages.spriwr)(this)).spr_u201D_ = recoveredValue19;
      double recoveredValue20 = 0.0D;
      int recoveredValue21 = 1;
      double recoveredValue22 = (double)(recoveredValue20);
      int recoveredValue23 = (int)(recoveredValue21);
      int recoveredValue24 = (int)(1);
      looprecoveredValue25: while (true) {
         com.spire.presentation.packages.sprsuja[] recoveredValue26 = ((com.spire.presentation.packages.spriwr)(this)).spr_u2031_;
         int recoveredValue27 = recoveredValue26.length;
         if (recoveredValue24 >= recoveredValue27) {
            return (double)(recoveredValue22);
         } else {
            double[] recoveredValue28 = ((com.spire.presentation.packages.spriwr)(this)).spr_u201D_;
            com.spire.presentation.packages.sprsuja[] recoveredValue29 = ((com.spire.presentation.packages.spriwr)(this)).spr_u2031_;
            int recoveredValue30 = (recoveredValue23 - 1);
            com.spire.presentation.packages.sprsuja recoveredValue31 = recoveredValue29[recoveredValue30];
            com.spire.presentation.packages.sprsuja[] recoveredValue32 = ((com.spire.presentation.packages.spriwr)(this)).spr_u2031_;
            com.spire.presentation.packages.sprsuja recoveredValue33 = recoveredValue32[recoveredValue23];
            double recoveredValue34 = this.spr_u25A2__u2544_((com.spire.presentation.packages.sprsuja)(recoveredValue31), (com.spire.presentation.packages.sprsuja)(recoveredValue33));
            recoveredValue28[recoveredValue23] = recoveredValue34;
            double[] recoveredValue35 = ((com.spire.presentation.packages.spriwr)(this)).spr_u201D_;
            int recoveredValue36 = recoveredValue23 + (1);
            double recoveredValue37 = recoveredValue35[recoveredValue23];
            double recoveredValue38 = (recoveredValue22 + recoveredValue37);
            double recoveredValue39 = recoveredValue38;
            double recoveredValue40 = (double)(recoveredValue39);
            int recoveredValue41 = (int)(recoveredValue36);
            int recoveredValue42 = (int)(recoveredValue36);
            recoveredValue22 = recoveredValue40;
            recoveredValue23 = recoveredValue41;
            recoveredValue24 = recoveredValue42;
            continue looprecoveredValue25;
         }
      }
   }

   private void spr_u2018__u2545_(double arg0, com.spire.presentation.packages.sprsuja[] arg1, com.spire.presentation.packages.sprsuja[] arg2, double[] arg3) {
      double recoveredValue0 = 0.0D;
      double recoveredValue1 = ((com.spire.presentation.packages.spriwr)(this)).spr_u203C_;
      double recoveredValue2 = (arg0 * recoveredValue1);
      double recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprsuja[] recoveredValue4 = ((com.spire.presentation.packages.spriwr)(this)).spr_u2031_;
      com.spire.presentation.packages.sprsuja recoveredValue5 = recoveredValue4[0];
      ((java.lang.Object[])(arg1))[0] = recoveredValue5;
      int recoveredValue6 = 1;
      double recoveredValue7 = (double)(recoveredValue0);
      int recoveredValue8 = (int)(recoveredValue6);
      int recoveredValue9 = (int)(1);
      looprecoveredValue10: while (true) {
         com.spire.presentation.packages.sprsuja[] recoveredValue11 = ((com.spire.presentation.packages.spriwr)(this)).spr_u2031_;
         int recoveredValue12 = recoveredValue11.length;
         if (recoveredValue9 >= recoveredValue12) {
            com.spire.presentation.packages.sprsuja[] recoveredValue13 = ((com.spire.presentation.packages.spriwr)(this)).spr_u2031_;
            int recoveredValue14 = recoveredValue13.length;
            int recoveredValue15 = (recoveredValue14 - 1);
            int recoveredValue16 = recoveredValue15;
            double[] recoveredValue17 = ((com.spire.presentation.packages.spriwr)(this)).spr_u201D_;
            double recoveredValue18 = recoveredValue17[recoveredValue16];
            double recoveredValue19 = recoveredValue18;
            com.spire.presentation.packages.sprsuja[] recoveredValue20 = ((com.spire.presentation.packages.spriwr)(this)).spr_u2031_;
            int recoveredValue21 = (recoveredValue16 - 1);
            com.spire.presentation.packages.sprsuja recoveredValue22 = recoveredValue20[recoveredValue21];
            ((java.lang.Object[])(arg1))[0] = recoveredValue22;
            com.spire.presentation.packages.sprsuja[] recoveredValue23 = ((com.spire.presentation.packages.spriwr)(this)).spr_u2031_;
            com.spire.presentation.packages.sprsuja recoveredValue24 = recoveredValue23[recoveredValue16];
            ((java.lang.Object[])(arg2))[0] = recoveredValue24;
            double recoveredValue25 = ((com.spire.presentation.packages.spriwr)(this)).spr_u203C_;
            double recoveredValue26 = (recoveredValue25 - recoveredValue19);
            double recoveredValue27 = recoveredValue26;
            int recoveredValue28 = (recoveredValue19 > 0.0D ? 1 : recoveredValue19 == 0.0D ? 0 : -1);
            if (recoveredValue28 == 0) {
               arg3[0] = 0.0D;
               return;
            } else {
               double recoveredValue29 = (recoveredValue27 - recoveredValue3);
               double recoveredValue30 = (recoveredValue19 - recoveredValue29);
               double recoveredValue31 = (recoveredValue30 / recoveredValue19);
               arg3[0] = recoveredValue31;
               return;
            }
         } else {
            com.spire.presentation.packages.sprsuja[] recoveredValue32 = ((com.spire.presentation.packages.spriwr)(this)).spr_u2031_;
            com.spire.presentation.packages.sprsuja recoveredValue33 = recoveredValue32[recoveredValue8];
            ((java.lang.Object[])(arg2))[0] = recoveredValue33;
            double[] recoveredValue34 = ((com.spire.presentation.packages.spriwr)(this)).spr_u201D_;
            double recoveredValue35 = recoveredValue34[recoveredValue8];
            double recoveredValue36 = recoveredValue35;
            double recoveredValue37 = (recoveredValue7 + recoveredValue36);
            double recoveredValue38 = recoveredValue37;
            int recoveredValue39 = (recoveredValue3 < recoveredValue38 ? -1 : recoveredValue3 == recoveredValue38 ? 0 : 1);
            if (recoveredValue39 > 0) {
               com.spire.presentation.packages.sprsuja recoveredValue40 = arg2[0];
               int recoveredValue41 = recoveredValue8 + (1);
               ((java.lang.Object[])(arg1))[0] = recoveredValue40;
               double recoveredValue42 = (double)(recoveredValue38);
               int recoveredValue43 = (int)(recoveredValue41);
               int recoveredValue44 = (int)(recoveredValue41);
               recoveredValue7 = recoveredValue42;
               recoveredValue8 = recoveredValue43;
               recoveredValue9 = recoveredValue44;
               continue looprecoveredValue10;
            } else {
               int recoveredValue45 = (recoveredValue36 > 0.0D ? 1 : recoveredValue36 == 0.0D ? 0 : -1);
               if (recoveredValue45 == 0) {
                  arg3[0] = 0.0D;
                  return;
               } else {
                  double recoveredValue46 = (recoveredValue38 - recoveredValue3);
                  double recoveredValue47 = (recoveredValue36 - recoveredValue46);
                  double recoveredValue48 = (recoveredValue47 / recoveredValue36);
                  arg3[0] = recoveredValue48;
                  return;
               }
            }
         }
      }
   }


   public spriwr(com.spire.presentation.packages.sprfcs arg0, com.spire.presentation.packages.sprfcs arg1, com.spire.presentation.packages.sprfcs arg2, com.spire.presentation.packages.sprfcs arg3) {
      super();
      double recoveredValue0 = this.spr_u25A9__u2544_((com.spire.presentation.packages.sprfcs)(arg0), (com.spire.presentation.packages.sprfcs)(arg1), (com.spire.presentation.packages.sprfcs)(arg2), (com.spire.presentation.packages.sprfcs)(arg3));
      this.spr_u203C_ = recoveredValue0;
      return;
   }

   private spriwr(double arg0, com.spire.presentation.packages.sprsuja[] arg1, double[] arg2) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u2031_ = arg1;
      this.spr_u201D_ = arg2;
      return;
   }
}
