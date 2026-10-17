package com.spire.presentation.packages;

@sprtea
public class sprjln extends sprsmn {
   private sprffp spr_u2020_;
   private static float[] spr_u2026_;
   private sprxln spr_u203C_;
   private static sprphja[][] spr_u201D_;
   private sprlsn spr_u2031_;

   static {
      float[] afloat = new float[3];
      boolean flag = true;
      afloat[0] = 0.65F;
      afloat[1] = 1.0F;
      afloat[2] = 1.68F;
      spr_u2026_ = afloat;
      sprphja[][] asprphja = new sprphja[3][];
      flag = true;
      sprphja[] asprphja1 = new sprphja[3];
      boolean flag1 = true;
      boolean flag2 = false;
      asprphja1[0] = new sprphja(0.7F, 0.75F);
      asprphja1[1] = new sprphja(0.7F, 1.1F);
      asprphja1[2] = new sprphja(0.7F, 1.63F);
      asprphja[0] = asprphja1;
      asprphja1 = new sprphja[3];
      flag1 = true;
      asprphja1[0] = new sprphja(1.0F, 0.67F);
      asprphja1[1] = new sprphja(0.97F, 1.0F);
      asprphja1[2] = new sprphja(1.0F, 1.5F);
      asprphja[1] = asprphja1;
      asprphja1 = new sprphja[3];
      flag1 = true;
      asprphja1[0] = new sprphja(1.4F, 0.65F);
      asprphja1[1] = new sprphja(1.4F, 0.97F);
      asprphja1[2] = new sprphja(1.4F, 1.4F);
      asprphja[2] = asprphja1;
      spr_u201D_ = asprphja;
   }

   @Override
   public void spr_u2510__u2508_/* $VF was: spr┐┈ */(sprxnn sprxnn) {
      sprxnn = this.spr_u2339__u250B_/* $VF was: spr⌹┋ */(this.spr_u2339__u250B_/* $VF was: spr⌹┋ */(sprxnn, true), false);
      this.spr_u2031_.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprxnn);
   }

   @Override
   public void spr_u232B__u2508_/* $VF was: spr⌫┈ */(sprlsn sprlsn) {
      this.spr_u203C_.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(this.spr_u2031_);
      super.spr_u232B__u2508_/* $VF was: spr⌫┈ */(sprlsn);
   }

   @Override
   public void spr_u251C__u2508_(com.spire.presentation.packages.sprfqn arg0) {
      com.spire.presentation.packages.sprktp recoveredValue0 = ((com.spire.presentation.packages.sprfqn)(arg0)).spr_u2593__u00A7_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprktp)(recoveredValue0)).spr_u2593__u00AC_();
      if (recoveredValue1 >= 2) {
         com.spire.presentation.packages.sprfqn recoveredValue2 = this.spr_u232E__u250B_((com.spire.presentation.packages.sprfqn)(arg0), (boolean)(((1 & 1) != 0)));
         com.spire.presentation.packages.sprfqn recoveredValue3 = recoveredValue2;
         com.spire.presentation.packages.sprfqn recoveredValue4 = this.spr_u232E__u250B_((com.spire.presentation.packages.sprfqn)(recoveredValue2), (boolean)(((0 & 1) != 0)));
         com.spire.presentation.packages.sprfqn recoveredValue5 = recoveredValue4;
         com.spire.presentation.packages.sprlsn recoveredValue6 = this.spr_u2031_;
         int recoveredValue7 = ((com.spire.presentation.packages.sprlsn)(recoveredValue6)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue5));
         return;
      } else {
         return;
      }
   }

   @Override
   public void spr_u253E__u2507_/* $VF was: spr┾┇ */(sprlsn sprlsn) {
      this.spr_u2031_ = new sprlsn();
      super.spr_u253E__u2507_/* $VF was: spr┾┇ */(sprlsn);
   }

   public static sprxln spr_u2583__u250A_/* $VF was: spr▃┊ */(sprxln sprxln, sprffp sprffp) {
      return sprffp == null ? sprxln : new sprjln().spr_u2521__u250B_/* $VF was: spr┡┋ */(sprxln, sprffp);
   }

   private com.spire.presentation.packages.sprxnn spr_u2339__u250B_(com.spire.presentation.packages.sprxnn arg0, boolean arg1) {
      float recoveredValue0 = this.spr_u233C__u250A_((boolean)(arg1));
      float recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (recoveredValue0 < 0.0F ? -1 : recoveredValue0 == 0.0F ? 0 : 1);
      if (recoveredValue2 > 0) {
         if ((arg1 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprsuja recoveredValue3 = ((com.spire.presentation.packages.sprxnn)(arg0)).spr_u2525__u250A_();
            com.spire.presentation.packages.sprsuja recoveredValue4 = recoveredValue3;
            com.spire.presentation.packages.sprsuja recoveredValue5 = ((com.spire.presentation.packages.sprxnn)(arg0)).spr_u00B6__u250B_();
            com.spire.presentation.packages.sprsuja recoveredValue6 = recoveredValue5;
            com.spire.presentation.packages.sprxnn recoveredValue7 = this.spr_u257B__u250A_((float)(recoveredValue1), (com.spire.presentation.packages.sprxnn)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue4), (com.spire.presentation.packages.sprsuja)(recoveredValue6), (boolean)(arg1));
            return (com.spire.presentation.packages.sprxnn)(recoveredValue7);
         } else {
            com.spire.presentation.packages.sprsuja recoveredValue8 = ((com.spire.presentation.packages.sprxnn)(arg0)).spr_u3004__u2509_();
            com.spire.presentation.packages.sprsuja recoveredValue9 = recoveredValue8;
            com.spire.presentation.packages.sprsuja recoveredValue10 = ((com.spire.presentation.packages.sprxnn)(arg0)).spr_u215C__u250A_();
            com.spire.presentation.packages.sprsuja recoveredValue11 = recoveredValue10;
            com.spire.presentation.packages.sprxnn recoveredValue12 = this.spr_u257B__u250A_((float)(recoveredValue1), (com.spire.presentation.packages.sprxnn)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue9), (com.spire.presentation.packages.sprsuja)(recoveredValue11), (boolean)(arg1));
            return (com.spire.presentation.packages.sprxnn)(recoveredValue12);
         }
      } else {
         return (com.spire.presentation.packages.sprxnn)(arg0);
      }
   }

   private com.spire.presentation.packages.sprxln spr_u2521__u250B_(com.spire.presentation.packages.sprxln arg0, com.spire.presentation.packages.sprffp arg1) {
      this.spr_u2020_ = arg1;
      com.spire.presentation.packages.sprxln recoveredValue0 = ((com.spire.presentation.packages.sprxln)(arg0)).spr_u322E__u20DE__u2013_();
      com.spire.presentation.packages.sprxln recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprxln recoveredValue4 = new com.spire.presentation.packages.sprxln((com.spire.presentation.packages.sprtbp)((((com.spire.presentation.packages.sprxln)(arg0)).spr_u253F__u2509_())));
      this.spr_u203C_ = recoveredValue4;
      ((com.spire.presentation.packages.sprxln)(recoveredValue1)).spr_u2591__u2509_((com.spire.presentation.packages.sprsmn)(this));
      com.spire.presentation.packages.sprxln recoveredValue5 = this.spr_u203C_;
      return (com.spire.presentation.packages.sprxln)(recoveredValue5);
   }

   private com.spire.presentation.packages.sprxnn spr_u257B__u250A_(float arg0, com.spire.presentation.packages.sprxnn arg1, com.spire.presentation.packages.sprsuja arg2, com.spire.presentation.packages.sprsuja arg3, boolean arg4) {
      if ((arg4 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprsuja recoveredValue0 = ((com.spire.presentation.packages.sprxnn)(arg1)).spr_u3004__u2509_();
         ((com.spire.presentation.packages.sprxnn)(arg1)).spr_u250C__u2509_((com.spire.presentation.packages.sprsuja)(recoveredValue0));
         if ((arg4 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprsuja recoveredValue1 = com.spire.presentation.packages.sprjln.spr_u222B__u250B_((com.spire.presentation.packages.sprsuja)(arg2), (com.spire.presentation.packages.sprsuja)(arg3), (float)(arg0));
            ((com.spire.presentation.packages.sprxnn)(arg1)).spr_u21C7__u250A_((com.spire.presentation.packages.sprsuja)(recoveredValue1));
            return (com.spire.presentation.packages.sprxnn)(arg1);
         } else {
            com.spire.presentation.packages.sprsuja recoveredValue2 = ((com.spire.presentation.packages.sprxnn)(arg1)).spr_u2525__u250A_();
            ((com.spire.presentation.packages.sprxnn)(arg1)).spr_u21C7__u250A_((com.spire.presentation.packages.sprsuja)(recoveredValue2));
            return (com.spire.presentation.packages.sprxnn)(arg1);
         }
      } else {
         com.spire.presentation.packages.sprsuja recoveredValue3 = com.spire.presentation.packages.sprjln.spr_u222B__u250B_((com.spire.presentation.packages.sprsuja)(arg2), (com.spire.presentation.packages.sprsuja)(arg3), (float)(arg0));
         ((com.spire.presentation.packages.sprxnn)(arg1)).spr_u250C__u2509_((com.spire.presentation.packages.sprsuja)(recoveredValue3));
         if ((arg4 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprsuja recoveredValue4 = com.spire.presentation.packages.sprjln.spr_u222B__u250B_((com.spire.presentation.packages.sprsuja)(arg2), (com.spire.presentation.packages.sprsuja)(arg3), (float)(arg0));
            ((com.spire.presentation.packages.sprxnn)(arg1)).spr_u21C7__u250A_((com.spire.presentation.packages.sprsuja)(recoveredValue4));
            return (com.spire.presentation.packages.sprxnn)(arg1);
         } else {
            com.spire.presentation.packages.sprsuja recoveredValue5 = ((com.spire.presentation.packages.sprxnn)(arg1)).spr_u2525__u250A_();
            ((com.spire.presentation.packages.sprxnn)(arg1)).spr_u21C7__u250A_((com.spire.presentation.packages.sprsuja)(recoveredValue5));
            return (com.spire.presentation.packages.sprxnn)(arg1);
         }
      }
   }

   private static com.spire.presentation.packages.sprsuja spr_u222B__u250B_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1, float arg2) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue2 = (recoveredValue0 - recoveredValue1);
      double recoveredValue3 = (double)(recoveredValue2);
      double recoveredValue4 = recoveredValue3;
      float recoveredValue5 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
      float recoveredValue6 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      float recoveredValue7 = (recoveredValue5 - recoveredValue6);
      double recoveredValue8 = (double)(recoveredValue7);
      double recoveredValue9 = recoveredValue8;
      double recoveredValue10 = com.spire.presentation.packages.sprjln.spr_u2527__u250A_((double)(recoveredValue4));
      double recoveredValue11 = com.spire.presentation.packages.sprjln.spr_u2527__u250A_((double)(recoveredValue9));
      double recoveredValue12 = (recoveredValue10 + recoveredValue11);
      double recoveredValue13 = com.spire.presentation.packages.sprrgga.spr_u3004__u252D_((double)(recoveredValue12));
      double recoveredValue14 = recoveredValue13;
      double recoveredValue15 = 0.0D;
      int recoveredValue16 = (recoveredValue14 > 0.0D ? 1 : recoveredValue14 == 0.0D ? 0 : -1);
      if (recoveredValue16 == 0) {
         com.spire.presentation.packages.sprsuja recoveredValue28 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_()))) + ((recoveredValue4 * recoveredValue15))))))), (float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_()))) + ((recoveredValue9 * recoveredValue15))))))));
         return (com.spire.presentation.packages.sprsuja)(recoveredValue28);
      } else {
         double recoveredValue29 = (double)(arg2);
         double recoveredValue30 = (recoveredValue29 / recoveredValue14);
         double recoveredValue31 = recoveredValue30;
         com.spire.presentation.packages.sprsuja recoveredValue43 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_()))) + ((recoveredValue4 * recoveredValue31))))))), (float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_()))) + ((recoveredValue9 * recoveredValue31))))))));
         return (com.spire.presentation.packages.sprsuja)(recoveredValue43);
      }
   }

   private static double spr_u2527__u250A_(double arg0) {
      double recoveredValue0 = (arg0 * arg0);
      return (double)(recoveredValue0);
   }

   private com.spire.presentation.packages.sprfqn spr_u232E__u250B_(com.spire.presentation.packages.sprfqn arg0, boolean arg1) {
      float recoveredValue0 = this.spr_u233C__u250A_((boolean)(arg1));
      float recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = com.spire.presentation.packages.spryxp.spr_u2541__u2523_((float)(recoveredValue0));
      if ((recoveredValue2 ? 1 : 0) == 0) {
         int recoveredValue3 = (recoveredValue1 < 0.0F ? -1 : recoveredValue1 == 0.0F ? 0 : 1);
         if (recoveredValue3 >= 0) {
            int recoveredValue4 = com.spire.presentation.packages.sprphn.spr_u2030__u250B_((com.spire.presentation.packages.sprfqn)(arg0), (boolean)(arg1));
            int recoveredValue5 = recoveredValue4;
            if (recoveredValue4 != -1) {
               com.spire.presentation.packages.sprktp recoveredValue6 = ((com.spire.presentation.packages.sprfqn)(arg0)).spr_u2593__u00A7_();
               com.spire.presentation.packages.sprsuja recoveredValue7 = ((com.spire.presentation.packages.sprktp)(recoveredValue6)).spr_u2534_((int)(recoveredValue5));
               com.spire.presentation.packages.sprsuja recoveredValue8 = recoveredValue7;
               com.spire.presentation.packages.sprktp recoveredValue9 = ((com.spire.presentation.packages.sprfqn)(arg0)).spr_u2593__u00A7_();
               if ((arg1 ? 1 : 0) == 0) {
                  int recoveredValue10 = (recoveredValue5 + -1);
                  com.spire.presentation.packages.sprsuja recoveredValue11 = ((com.spire.presentation.packages.sprktp)(recoveredValue9)).spr_u2534_((int)(recoveredValue10));
                  com.spire.presentation.packages.sprsuja recoveredValue12 = recoveredValue11;
                  if ((arg1 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprktp recoveredValue13 = ((com.spire.presentation.packages.sprfqn)(arg0)).spr_u2593__u00A7_();
                     int recoveredValue14 = ((com.spire.presentation.packages.sprktp)(recoveredValue13)).spr_u2593__u00AC_();
                     int recoveredValue15 = (recoveredValue14 - 1);
                     int recoveredValue16 = recoveredValue15;
                     int recoveredValue17 = (int)(recoveredValue16);
                     int recoveredValue18 = (int)(recoveredValue15);
                     looprecoveredValue19: while (true) {
                        if (recoveredValue18 <= recoveredValue5) {
                           com.spire.presentation.packages.sprfqn recoveredValue20 = this.spr_u2510__u250B_((float)(recoveredValue1), (com.spire.presentation.packages.sprfqn)(arg0), (int)(recoveredValue5), (com.spire.presentation.packages.sprsuja)(recoveredValue8), (com.spire.presentation.packages.sprsuja)(recoveredValue12), (boolean)(arg1));
                           return (com.spire.presentation.packages.sprfqn)(recoveredValue20);
                        } else {
                           com.spire.presentation.packages.sprktp recoveredValue21 = ((com.spire.presentation.packages.sprfqn)(arg0)).spr_u2593__u00A7_();
                           int recoveredValue22 = recoveredValue17 + (-1);
                           ((com.spire.presentation.packages.sprktp)(recoveredValue21)).spr_u233B__u00A9_((int)(recoveredValue17));
                           int recoveredValue23 = (int)(recoveredValue22);
                           int recoveredValue24 = (int)(recoveredValue22);
                           recoveredValue17 = recoveredValue23;
                           recoveredValue18 = recoveredValue24;
                           continue looprecoveredValue19;
                        }
                     }
                  } else {
                     int recoveredValue25 = (int)(recoveredValue5);
                     int recoveredValue26 = (int)(recoveredValue5);
                     looprecoveredValue27: while (true) {
                        if (recoveredValue26 <= 0) {
                           com.spire.presentation.packages.sprfqn recoveredValue28 = this.spr_u2510__u250B_((float)(recoveredValue1), (com.spire.presentation.packages.sprfqn)(arg0), (int)(recoveredValue25), (com.spire.presentation.packages.sprsuja)(recoveredValue8), (com.spire.presentation.packages.sprsuja)(recoveredValue12), (boolean)(arg1));
                           return (com.spire.presentation.packages.sprfqn)(recoveredValue28);
                        } else {
                           int recoveredValue29 = recoveredValue25 + (-1);
                           com.spire.presentation.packages.sprktp recoveredValue30 = ((com.spire.presentation.packages.sprfqn)(arg0)).spr_u2593__u00A7_();
                           ((com.spire.presentation.packages.sprktp)(recoveredValue30)).spr_u233B__u00A9_((int)(0));
                           int recoveredValue31 = (int)(recoveredValue29);
                           int recoveredValue32 = (int)(recoveredValue29);
                           recoveredValue25 = recoveredValue31;
                           recoveredValue26 = recoveredValue32;
                           continue looprecoveredValue27;
                        }
                     }
                  }
               } else {
                  int recoveredValue33 = (recoveredValue5 + 1);
                  com.spire.presentation.packages.sprsuja recoveredValue34 = ((com.spire.presentation.packages.sprktp)(recoveredValue9)).spr_u2534_((int)(recoveredValue33));
                  com.spire.presentation.packages.sprsuja recoveredValue35 = recoveredValue34;
                  if ((arg1 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprktp recoveredValue36 = ((com.spire.presentation.packages.sprfqn)(arg0)).spr_u2593__u00A7_();
                     int recoveredValue37 = ((com.spire.presentation.packages.sprktp)(recoveredValue36)).spr_u2593__u00AC_();
                     int recoveredValue38 = (recoveredValue37 - 1);
                     int recoveredValue39 = recoveredValue38;
                     int recoveredValue40 = (int)(recoveredValue39);
                     int recoveredValue41 = (int)(recoveredValue38);
                     looprecoveredValue42: while (true) {
                        if (recoveredValue41 <= recoveredValue5) {
                           com.spire.presentation.packages.sprfqn recoveredValue43 = this.spr_u2510__u250B_((float)(recoveredValue1), (com.spire.presentation.packages.sprfqn)(arg0), (int)(recoveredValue5), (com.spire.presentation.packages.sprsuja)(recoveredValue8), (com.spire.presentation.packages.sprsuja)(recoveredValue35), (boolean)(arg1));
                           return (com.spire.presentation.packages.sprfqn)(recoveredValue43);
                        } else {
                           com.spire.presentation.packages.sprktp recoveredValue44 = ((com.spire.presentation.packages.sprfqn)(arg0)).spr_u2593__u00A7_();
                           int recoveredValue45 = recoveredValue40 + (-1);
                           ((com.spire.presentation.packages.sprktp)(recoveredValue44)).spr_u233B__u00A9_((int)(recoveredValue40));
                           int recoveredValue46 = (int)(recoveredValue45);
                           int recoveredValue47 = (int)(recoveredValue45);
                           recoveredValue40 = recoveredValue46;
                           recoveredValue41 = recoveredValue47;
                           continue looprecoveredValue42;
                        }
                     }
                  } else {
                     int recoveredValue48 = (int)(recoveredValue5);
                     int recoveredValue49 = (int)(recoveredValue5);
                     looprecoveredValue50: while (true) {
                        if (recoveredValue49 <= 0) {
                           com.spire.presentation.packages.sprfqn recoveredValue51 = this.spr_u2510__u250B_((float)(recoveredValue1), (com.spire.presentation.packages.sprfqn)(arg0), (int)(recoveredValue48), (com.spire.presentation.packages.sprsuja)(recoveredValue8), (com.spire.presentation.packages.sprsuja)(recoveredValue35), (boolean)(arg1));
                           return (com.spire.presentation.packages.sprfqn)(recoveredValue51);
                        } else {
                           int recoveredValue52 = recoveredValue48 + (-1);
                           com.spire.presentation.packages.sprktp recoveredValue53 = ((com.spire.presentation.packages.sprfqn)(arg0)).spr_u2593__u00A7_();
                           ((com.spire.presentation.packages.sprktp)(recoveredValue53)).spr_u233B__u00A9_((int)(0));
                           int recoveredValue54 = (int)(recoveredValue52);
                           int recoveredValue55 = (int)(recoveredValue52);
                           recoveredValue48 = recoveredValue54;
                           recoveredValue49 = recoveredValue55;
                           continue looprecoveredValue50;
                        }
                     }
                  }
               }
            } else {
               return (com.spire.presentation.packages.sprfqn)(arg0);
            }
         } else {
            int recoveredValue56 = this.spr_u2588__u250A_((boolean)(arg1));
            if (recoveredValue56 == 6) {
               int recoveredValue57 = com.spire.presentation.packages.sprphn.spr_u2030__u250B_((com.spire.presentation.packages.sprfqn)(arg0), (boolean)(arg1));
               int recoveredValue58 = recoveredValue57;
               if (recoveredValue57 != -1) {
                  com.spire.presentation.packages.sprktp recoveredValue59 = ((com.spire.presentation.packages.sprfqn)(arg0)).spr_u2593__u00A7_();
                  com.spire.presentation.packages.sprsuja recoveredValue60 = ((com.spire.presentation.packages.sprktp)(recoveredValue59)).spr_u2534_((int)(recoveredValue58));
                  com.spire.presentation.packages.sprsuja recoveredValue61 = recoveredValue60;
                  com.spire.presentation.packages.sprktp recoveredValue62 = ((com.spire.presentation.packages.sprfqn)(arg0)).spr_u2593__u00A7_();
                  if ((arg1 ? 1 : 0) == 0) {
                     int recoveredValue63 = (recoveredValue58 + -1);
                     com.spire.presentation.packages.sprsuja recoveredValue64 = ((com.spire.presentation.packages.sprktp)(recoveredValue62)).spr_u2534_((int)(recoveredValue63));
                     com.spire.presentation.packages.sprsuja recoveredValue65 = recoveredValue64;
                     if ((arg1 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprktp recoveredValue66 = ((com.spire.presentation.packages.sprfqn)(arg0)).spr_u2593__u00A7_();
                        int recoveredValue67 = ((com.spire.presentation.packages.sprktp)(recoveredValue66)).spr_u2593__u00AC_();
                        int recoveredValue68 = (recoveredValue67 - 1);
                        int recoveredValue69 = recoveredValue68;
                        int recoveredValue70 = (int)(recoveredValue69);
                        int recoveredValue71 = (int)(recoveredValue68);
                        looprecoveredValue72: while (true) {
                           if (recoveredValue71 <= recoveredValue58) {
                              com.spire.presentation.packages.sprfqn recoveredValue73 = this.spr_u2510__u250B_((float)(recoveredValue1), (com.spire.presentation.packages.sprfqn)(arg0), (int)(recoveredValue58), (com.spire.presentation.packages.sprsuja)(recoveredValue61), (com.spire.presentation.packages.sprsuja)(recoveredValue65), (boolean)(arg1));
                              return (com.spire.presentation.packages.sprfqn)(recoveredValue73);
                           } else {
                              com.spire.presentation.packages.sprktp recoveredValue74 = ((com.spire.presentation.packages.sprfqn)(arg0)).spr_u2593__u00A7_();
                              int recoveredValue75 = recoveredValue70 + (-1);
                              ((com.spire.presentation.packages.sprktp)(recoveredValue74)).spr_u233B__u00A9_((int)(recoveredValue70));
                              int recoveredValue76 = (int)(recoveredValue75);
                              int recoveredValue77 = (int)(recoveredValue75);
                              recoveredValue70 = recoveredValue76;
                              recoveredValue71 = recoveredValue77;
                              continue looprecoveredValue72;
                           }
                        }
                     } else {
                        int recoveredValue78 = (int)(recoveredValue58);
                        int recoveredValue79 = (int)(recoveredValue58);
                        looprecoveredValue80: while (true) {
                           if (recoveredValue79 <= 0) {
                              com.spire.presentation.packages.sprfqn recoveredValue81 = this.spr_u2510__u250B_((float)(recoveredValue1), (com.spire.presentation.packages.sprfqn)(arg0), (int)(recoveredValue78), (com.spire.presentation.packages.sprsuja)(recoveredValue61), (com.spire.presentation.packages.sprsuja)(recoveredValue65), (boolean)(arg1));
                              return (com.spire.presentation.packages.sprfqn)(recoveredValue81);
                           } else {
                              int recoveredValue82 = recoveredValue78 + (-1);
                              com.spire.presentation.packages.sprktp recoveredValue83 = ((com.spire.presentation.packages.sprfqn)(arg0)).spr_u2593__u00A7_();
                              ((com.spire.presentation.packages.sprktp)(recoveredValue83)).spr_u233B__u00A9_((int)(0));
                              int recoveredValue84 = (int)(recoveredValue82);
                              int recoveredValue85 = (int)(recoveredValue82);
                              recoveredValue78 = recoveredValue84;
                              recoveredValue79 = recoveredValue85;
                              continue looprecoveredValue80;
                           }
                        }
                     }
                  } else {
                     int recoveredValue86 = (recoveredValue58 + 1);
                     com.spire.presentation.packages.sprsuja recoveredValue87 = ((com.spire.presentation.packages.sprktp)(recoveredValue62)).spr_u2534_((int)(recoveredValue86));
                     com.spire.presentation.packages.sprsuja recoveredValue88 = recoveredValue87;
                     if ((arg1 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprktp recoveredValue89 = ((com.spire.presentation.packages.sprfqn)(arg0)).spr_u2593__u00A7_();
                        int recoveredValue90 = ((com.spire.presentation.packages.sprktp)(recoveredValue89)).spr_u2593__u00AC_();
                        int recoveredValue91 = (recoveredValue90 - 1);
                        int recoveredValue92 = recoveredValue91;
                        int recoveredValue93 = (int)(recoveredValue92);
                        int recoveredValue94 = (int)(recoveredValue91);
                        looprecoveredValue95: while (true) {
                           if (recoveredValue94 <= recoveredValue58) {
                              com.spire.presentation.packages.sprfqn recoveredValue96 = this.spr_u2510__u250B_((float)(recoveredValue1), (com.spire.presentation.packages.sprfqn)(arg0), (int)(recoveredValue58), (com.spire.presentation.packages.sprsuja)(recoveredValue61), (com.spire.presentation.packages.sprsuja)(recoveredValue88), (boolean)(arg1));
                              return (com.spire.presentation.packages.sprfqn)(recoveredValue96);
                           } else {
                              com.spire.presentation.packages.sprktp recoveredValue97 = ((com.spire.presentation.packages.sprfqn)(arg0)).spr_u2593__u00A7_();
                              int recoveredValue98 = recoveredValue93 + (-1);
                              ((com.spire.presentation.packages.sprktp)(recoveredValue97)).spr_u233B__u00A9_((int)(recoveredValue93));
                              int recoveredValue99 = (int)(recoveredValue98);
                              int recoveredValue100 = (int)(recoveredValue98);
                              recoveredValue93 = recoveredValue99;
                              recoveredValue94 = recoveredValue100;
                              continue looprecoveredValue95;
                           }
                        }
                     } else {
                        int recoveredValue101 = (int)(recoveredValue58);
                        int recoveredValue102 = (int)(recoveredValue58);
                        looprecoveredValue103: while (true) {
                           if (recoveredValue102 <= 0) {
                              com.spire.presentation.packages.sprfqn recoveredValue104 = this.spr_u2510__u250B_((float)(recoveredValue1), (com.spire.presentation.packages.sprfqn)(arg0), (int)(recoveredValue101), (com.spire.presentation.packages.sprsuja)(recoveredValue61), (com.spire.presentation.packages.sprsuja)(recoveredValue88), (boolean)(arg1));
                              return (com.spire.presentation.packages.sprfqn)(recoveredValue104);
                           } else {
                              int recoveredValue105 = recoveredValue101 + (-1);
                              com.spire.presentation.packages.sprktp recoveredValue106 = ((com.spire.presentation.packages.sprfqn)(arg0)).spr_u2593__u00A7_();
                              ((com.spire.presentation.packages.sprktp)(recoveredValue106)).spr_u233B__u00A9_((int)(0));
                              int recoveredValue107 = (int)(recoveredValue105);
                              int recoveredValue108 = (int)(recoveredValue105);
                              recoveredValue101 = recoveredValue107;
                              recoveredValue102 = recoveredValue108;
                              continue looprecoveredValue103;
                           }
                        }
                     }
                  }
               } else {
                  return (com.spire.presentation.packages.sprfqn)(arg0);
               }
            } else {
               return (com.spire.presentation.packages.sprfqn)(arg0);
            }
         }
      } else {
         return (com.spire.presentation.packages.sprfqn)(arg0);
      }
   }

   private int spr_u2588__u250A_(boolean arg0) {
      if ((arg0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprffp recoveredValue0 = ((com.spire.presentation.packages.sprjln)(this)).spr_u2020_;
         com.spire.presentation.packages.sprkkp recoveredValue1 = ((com.spire.presentation.packages.sprffp)(recoveredValue0)).spr_u2579__u2520_();
         int recoveredValue2 = ((com.spire.presentation.packages.sprkkp)(recoveredValue1)).spr_u2583_();
         return (int)(recoveredValue2);
      } else {
         com.spire.presentation.packages.sprffp recoveredValue3 = ((com.spire.presentation.packages.sprjln)(this)).spr_u2020_;
         com.spire.presentation.packages.sprkkp recoveredValue4 = ((com.spire.presentation.packages.sprffp)(recoveredValue3)).spr_u222D__u2520_();
         int recoveredValue5 = ((com.spire.presentation.packages.sprkkp)(recoveredValue4)).spr_u2583_();
         return (int)(recoveredValue5);
      }
   }

   private com.spire.presentation.packages.sprfqn spr_u2510__u250B_(float arg0, com.spire.presentation.packages.sprfqn arg1, int arg2, com.spire.presentation.packages.sprsuja arg3, com.spire.presentation.packages.sprsuja arg4, boolean arg5) {
      com.spire.presentation.packages.sprsuja recoveredValue0 = com.spire.presentation.packages.sprjln.spr_u222B__u250B_((com.spire.presentation.packages.sprsuja)(arg3), (com.spire.presentation.packages.sprsuja)(arg4), (float)(arg0));
      com.spire.presentation.packages.sprsuja recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprjcp recoveredValue3 = new com.spire.presentation.packages.sprjcp((com.spire.presentation.packages.sprsuja)(arg4), (com.spire.presentation.packages.sprsuja)(recoveredValue1));
      com.spire.presentation.packages.sprjcp recoveredValue4 = ((com.spire.presentation.packages.sprjcp)(recoveredValue3)).spr_u322C__u20DD__u2527_((com.spire.presentation.packages.sprsuja)(recoveredValue1), (boolean)(((0 & 1) != 0)));
      com.spire.presentation.packages.sprjcp recoveredValue5 = recoveredValue4;
      boolean recoveredValue6 = ((com.spire.presentation.packages.sprjcp)(recoveredValue5)).spr_u2543__u2527_((com.spire.presentation.packages.sprsuja)(arg3));
      boolean recoveredValue7 = recoveredValue6;
      boolean recoveredValue8 = ((com.spire.presentation.packages.sprjcp)(recoveredValue5)).spr_u2543__u2527_((com.spire.presentation.packages.sprsuja)(arg3));
      boolean recoveredValue9 = recoveredValue8;
      int recoveredValue10 = arg2;
      int recoveredValue11 = (int)((recoveredValue9 ? 1 : 0));
      int recoveredValue12 = (int)(recoveredValue10);
      int recoveredValue13 = (int)((recoveredValue9 ? 1 : 0));
      looprecoveredValue14: while (true) {
         if (recoveredValue13 != (recoveredValue7 ? 1 : 0)) {
            if ((arg5 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprktp recoveredValue15 = ((com.spire.presentation.packages.sprfqn)(arg1)).spr_u2593__u00A7_();
               ((com.spire.presentation.packages.sprktp)(recoveredValue15)).spr_u250A__u2522_((com.spire.presentation.packages.sprsuja)(recoveredValue1));
               return (com.spire.presentation.packages.sprfqn)(arg1);
            } else {
               com.spire.presentation.packages.sprktp recoveredValue16 = ((com.spire.presentation.packages.sprfqn)(arg1)).spr_u2593__u00A7_();
               ((com.spire.presentation.packages.sprktp)(recoveredValue16)).spr_u258D__u2529_((int)(0), (com.spire.presentation.packages.sprsuja)(recoveredValue1));
               return (com.spire.presentation.packages.sprfqn)(arg1);
            }
         } else {
            com.spire.presentation.packages.sprktp recoveredValue17 = ((com.spire.presentation.packages.sprfqn)(arg1)).spr_u2593__u00A7_();
            int recoveredValue18 = ((com.spire.presentation.packages.sprktp)(recoveredValue17)).spr_u2593__u00AC_();
            if (recoveredValue18 != 1) {
               com.spire.presentation.packages.sprktp recoveredValue19 = ((com.spire.presentation.packages.sprfqn)(arg1)).spr_u2593__u00A7_();
               ((com.spire.presentation.packages.sprktp)(recoveredValue19)).spr_u233B__u00A9_((int)(recoveredValue12));
               if ((arg5 ? 1 : 0) == 0) {
                  int recoveredValue20 = (recoveredValue12 + -1);
                  int recoveredValue21 = recoveredValue20;
                  com.spire.presentation.packages.sprktp recoveredValue22 = ((com.spire.presentation.packages.sprfqn)(arg1)).spr_u2593__u00A7_();
                  com.spire.presentation.packages.sprsuja recoveredValue23 = ((com.spire.presentation.packages.sprktp)(recoveredValue22)).spr_u2534_((int)(recoveredValue21));
                  boolean recoveredValue24 = ((com.spire.presentation.packages.sprjcp)(recoveredValue5)).spr_u2543__u2527_((com.spire.presentation.packages.sprsuja)(recoveredValue23));
                  boolean recoveredValue25 = recoveredValue24;
                  int recoveredValue26 = (int)((recoveredValue25 ? 1 : 0));
                  int recoveredValue27 = (int)(recoveredValue21);
                  int recoveredValue28 = (int)((recoveredValue24 ? 1 : 0));
                  recoveredValue11 = recoveredValue26;
                  recoveredValue12 = recoveredValue27;
                  recoveredValue13 = recoveredValue28;
                  continue looprecoveredValue14;
               } else {
                  int recoveredValue29 = (recoveredValue12 + 0);
                  int recoveredValue30 = recoveredValue29;
                  com.spire.presentation.packages.sprktp recoveredValue31 = ((com.spire.presentation.packages.sprfqn)(arg1)).spr_u2593__u00A7_();
                  com.spire.presentation.packages.sprsuja recoveredValue32 = ((com.spire.presentation.packages.sprktp)(recoveredValue31)).spr_u2534_((int)(recoveredValue30));
                  boolean recoveredValue33 = ((com.spire.presentation.packages.sprjcp)(recoveredValue5)).spr_u2543__u2527_((com.spire.presentation.packages.sprsuja)(recoveredValue32));
                  boolean recoveredValue34 = recoveredValue33;
                  int recoveredValue35 = (int)((recoveredValue34 ? 1 : 0));
                  int recoveredValue36 = (int)(recoveredValue30);
                  int recoveredValue37 = (int)((recoveredValue33 ? 1 : 0));
                  recoveredValue11 = recoveredValue35;
                  recoveredValue12 = recoveredValue36;
                  recoveredValue13 = recoveredValue37;
                  continue looprecoveredValue14;
               }
            } else {
               if ((arg5 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprktp recoveredValue38 = ((com.spire.presentation.packages.sprfqn)(arg1)).spr_u2593__u00A7_();
                  ((com.spire.presentation.packages.sprktp)(recoveredValue38)).spr_u250A__u2522_((com.spire.presentation.packages.sprsuja)(recoveredValue1));
                  return (com.spire.presentation.packages.sprfqn)(arg1);
               } else {
                  com.spire.presentation.packages.sprktp recoveredValue39 = ((com.spire.presentation.packages.sprfqn)(arg1)).spr_u2593__u00A7_();
                  ((com.spire.presentation.packages.sprktp)(recoveredValue39)).spr_u258D__u2529_((int)(0), (com.spire.presentation.packages.sprsuja)(recoveredValue1));
                  return (com.spire.presentation.packages.sprfqn)(arg1);
               }
            }
         }
      }
   }

   private float spr_u233C__u250A_(boolean arg0) {
      int recoveredValue0 = this.spr_u2588__u250A_((boolean)(arg0));
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = this.spr_u2532__u250B_((boolean)(arg0));
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = this.spr_uFEFF__u2014__u250B_((boolean)(arg0));
      int recoveredValue5 = recoveredValue4;
      switch (recoveredValue1) {
         case 1: case 2: {
         float recoveredValue6 = (float)(1.5F);
         looprecoveredValue7: while (true) {
            if (0 != 0) {
               float recoveredValue8 = (float)(recoveredValue6);
               recoveredValue6 = recoveredValue8;
               continue looprecoveredValue7;
            } else {
               com.spire.presentation.packages.sprffp recoveredValue9 = ((com.spire.presentation.packages.sprjln)(this)).spr_u2020_;
               float recoveredValue10 = ((com.spire.presentation.packages.sprffp)(recoveredValue9)).spr_u222B__u00AC_();
               float recoveredValue11 = (recoveredValue6 * recoveredValue10);
               float[] recoveredValue12 = com.spire.presentation.packages.sprjln.spr_u2026_;
               float recoveredValue13 = recoveredValue12[recoveredValue5];
               float recoveredValue14 = (recoveredValue11 * recoveredValue13);
               float recoveredValue15 = recoveredValue14;
               return (float)(recoveredValue14);
            }
         }
         }
         case 3: case 4: {
         float recoveredValue16 = 0.0F;
         return (float)(0.0F);
         }
         case 5: {
         com.spire.presentation.packages.sprphja[][] recoveredValue17 = com.spire.presentation.packages.sprjln.spr_u201D_;
         com.spire.presentation.packages.sprphja[] recoveredValue18 = recoveredValue17[recoveredValue3];
         com.spire.presentation.packages.sprphja recoveredValue19 = recoveredValue18[recoveredValue5];
         com.spire.presentation.packages.sprphja recoveredValue20 = recoveredValue19;
         com.spire.presentation.packages.sprffp recoveredValue21 = ((com.spire.presentation.packages.sprjln)(this)).spr_u2020_;
         float recoveredValue22 = ((com.spire.presentation.packages.sprffp)(recoveredValue21)).spr_u222B__u00AC_();
         float recoveredValue23 = ((com.spire.presentation.packages.sprphja)(recoveredValue20)).spr_u2525__uFEFF__u2014_();
         float recoveredValue24 = (recoveredValue22 * recoveredValue23);
         float recoveredValue25 = recoveredValue24;
         if (recoveredValue5 != 2) {
            float recoveredValue26 = (recoveredValue25 * 1.2999999523162842F);
            float recoveredValue27 = recoveredValue26;
            return (float)(recoveredValue26);
         } else {
            if (recoveredValue3 != 0) {
               float recoveredValue28 = (recoveredValue25 * 1.2999999523162842F);
               float recoveredValue29 = recoveredValue28;
               return (float)(recoveredValue28);
            } else {
               float recoveredValue30 = (recoveredValue25 * 1.5F);
               float recoveredValue31 = recoveredValue30;
               return (float)(recoveredValue30);
            }
         }
         }
         case 6: {
         com.spire.presentation.packages.sprffp recoveredValue32 = ((com.spire.presentation.packages.sprjln)(this)).spr_u2020_;
         float recoveredValue33 = ((com.spire.presentation.packages.sprffp)(recoveredValue32)).spr_u222B__u00AC_();
         float recoveredValue34 = this.spr_u222F__u250A_((boolean)(arg0));
         float recoveredValue35 = (recoveredValue33 * recoveredValue34);
         float recoveredValue36 = recoveredValue35;
         return (float)(recoveredValue35);
         }
         default: {
         float recoveredValue37 = 0.0F;
         return (float)(0.0F);
         }
      }
   }

   private int spr_u2532__u250B_(boolean arg0) {
      if ((arg0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprffp recoveredValue0 = ((com.spire.presentation.packages.sprjln)(this)).spr_u2020_;
         com.spire.presentation.packages.sprkkp recoveredValue1 = ((com.spire.presentation.packages.sprffp)(recoveredValue0)).spr_u2579__u2520_();
         int recoveredValue2 = ((com.spire.presentation.packages.sprkkp)(recoveredValue1)).spr_u222B__u00AC_();
         return (int)(recoveredValue2);
      } else {
         com.spire.presentation.packages.sprffp recoveredValue3 = ((com.spire.presentation.packages.sprjln)(this)).spr_u2020_;
         com.spire.presentation.packages.sprkkp recoveredValue4 = ((com.spire.presentation.packages.sprffp)(recoveredValue3)).spr_u222D__u2520_();
         int recoveredValue5 = ((com.spire.presentation.packages.sprkkp)(recoveredValue4)).spr_u222B__u00AC_();
         return (int)(recoveredValue5);
      }
   }

   private int spr_uFEFF__u2014__u250B_(boolean arg0) {
      if ((arg0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprffp recoveredValue0 = ((com.spire.presentation.packages.sprjln)(this)).spr_u2020_;
         com.spire.presentation.packages.sprkkp recoveredValue1 = ((com.spire.presentation.packages.sprffp)(recoveredValue0)).spr_u2579__u2520_();
         int recoveredValue2 = ((com.spire.presentation.packages.sprkkp)(recoveredValue1)).spr_u2031__u2013_();
         return (int)(recoveredValue2);
      } else {
         com.spire.presentation.packages.sprffp recoveredValue3 = ((com.spire.presentation.packages.sprjln)(this)).spr_u2020_;
         com.spire.presentation.packages.sprkkp recoveredValue4 = ((com.spire.presentation.packages.sprffp)(recoveredValue3)).spr_u222D__u2520_();
         int recoveredValue5 = ((com.spire.presentation.packages.sprkkp)(recoveredValue4)).spr_u2031__u2013_();
         return (int)(recoveredValue5);
      }
   }

   private float spr_u222F__u250A_(boolean arg0) {
      if ((arg0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprffp recoveredValue0 = ((com.spire.presentation.packages.sprjln)(this)).spr_u2020_;
         com.spire.presentation.packages.sprkkp recoveredValue1 = ((com.spire.presentation.packages.sprffp)(recoveredValue0)).spr_u2579__u2520_();
         com.spire.presentation.packages.sprkjn recoveredValue2 = ((com.spire.presentation.packages.sprkkp)(recoveredValue1)).spr_u25A0__u2527_();
         com.spire.presentation.packages.sprkjn recoveredValue3 = recoveredValue2;
         java.lang.Class recoveredValue4 = com.spire.presentation.packages.sprxhn.class;
         java.lang.Object recoveredValue5 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue3), (java.lang.Class)(recoveredValue4));
         com.spire.presentation.packages.sprxhn recoveredValue6 = (com.spire.presentation.packages.sprxhn)((java.lang.Object)(recoveredValue5));
         com.spire.presentation.packages.sprxhn recoveredValue7 = recoveredValue6;
         if (!(recoveredValue6 == null)) {
            float recoveredValue8 = ((com.spire.presentation.packages.sprxhn)(recoveredValue7)).spr_u2541__u250A_();
            return (float)(recoveredValue8);
         }
         return (float)(0.0F);
      } else {
         com.spire.presentation.packages.sprffp recoveredValue9 = ((com.spire.presentation.packages.sprjln)(this)).spr_u2020_;
         com.spire.presentation.packages.sprkkp recoveredValue10 = ((com.spire.presentation.packages.sprffp)(recoveredValue9)).spr_u222D__u2520_();
         com.spire.presentation.packages.sprkjn recoveredValue11 = ((com.spire.presentation.packages.sprkkp)(recoveredValue10)).spr_u25A0__u2527_();
         com.spire.presentation.packages.sprkjn recoveredValue12 = recoveredValue11;
         java.lang.Class recoveredValue13 = com.spire.presentation.packages.sprxhn.class;
         java.lang.Object recoveredValue14 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue12), (java.lang.Class)(recoveredValue13));
         com.spire.presentation.packages.sprxhn recoveredValue15 = (com.spire.presentation.packages.sprxhn)((java.lang.Object)(recoveredValue14));
         com.spire.presentation.packages.sprxhn recoveredValue16 = recoveredValue15;
         if (!(recoveredValue15 == null)) {
            float recoveredValue17 = ((com.spire.presentation.packages.sprxhn)(recoveredValue16)).spr_u2541__u250A_();
            return (float)(recoveredValue17);
         }
         return (float)(0.0F);
      }
   }
}
