package com.spire.presentation.packages;

import java.util.List;

public final class sprqwr {
   private List<sprrsr> spr_u2020_;
   private sprksr spr_u2026_;
   private double spr_u203C_;
   private sprgms spr_u201D_;
   private sprgms spr_u2031_;

   public sprqwr(sprksr sprksr, sprgms sprgms, double d0) throws Exception {
      this.spr_u2026_ = sprksr;
      this.spr_u201D_ = sprgms;
      this.spr_u2031_ = new sprgms(
         new spryxr(
            sprgms.spr_u257B__u00A7_/* $VF was: spr╻§ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprksr.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u258A__u2543_/* $VF was: spr▊╃ */(),
            sprgms.spr_u257B__u00A7_/* $VF was: spr╻§ */().spr_u3181_() + sprksr.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2476__u2544_/* $VF was: spr⑶╄ */()
         ),
         new sprdxr(
            sprgms.spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */()
               - sprksr.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u258A__u2543_/* $VF was: spr▊╃ */()
               - sprksr.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u222F__u2543_/* $VF was: spr∯╃ */(),
            sprgms.spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */()
               - sprksr.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2476__u2544_/* $VF was: spr⑶╄ */()
               - sprksr.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2591__u2544_/* $VF was: spr░╄ */()
         )
      );
      this.spr_u203C_ = d0;
      this.spr_u2020_ = new sprvrx<>();
      this.spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   public sprrsr[] spr_u2339__u2545_/* $VF was: spr⌹╅ */() {
      List list = this.spr_u2020_;
      sprrsr[] asprrsr = new sprrsr[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprrsr[])list.toArray(asprrsr);
   }

   public static sprrks spr_u25CD__u2544_/* $VF was: spr◍╄ */(sprgos sprgos) {
      sprrks sprrks = new sprrks();
      sprsuja[] a = sprgos.spr_u258D__u2515_/* $VF was: spr▍┕ */();
      int[] aint = sprgos.spr_u203B__u2516_/* $VF was: spr※┖ */();
      int i = 1;
      int j = -1;
      int k = 0;

      for (int[] aint1 = aint; aint1 != null && k < aint.length; aint1 = aint) {
         int ax;
         if ((ax = aint[k]) == 0) {
            j = k;
            boolean flag = false;
         } else if ((ax & 128) == 128) {
            int i1 = k - j + 1;
            sprxls sprxls = new sprxls(sprpis.spr_u2020_);

            int axx;
            for (int k1 = axx = 0; k1 < i1; k1 = axx) {
               sprsuja axxx = a[j + axx];
               double d0 = axxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               float f = axxx.spr_u3181_();
               axx++;
               sprxls.spr_u2153__u2547_/* $VF was: spr⅓╇ */(new sprfcs(d0, f));
            }

            sprxls.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            sprrks.spr_u2019__u2547_/* $VF was: spr’╇ */(sprxls);
            boolean flag1 = true;
            j = -1;
         }

         k++;
      }

      return sprrks;
   }

   private void spr_u2535__u2013_() throws java.lang.Exception {
      com.spire.presentation.packages.spriyr recoveredValue1 = new com.spire.presentation.packages.spriyr();
      com.spire.presentation.packages.spriyr recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprksr recoveredValue3 = ((com.spire.presentation.packages.sprqwr)(this)).spr_u2026_;
      com.spire.presentation.packages.sprfsr recoveredValue4 = ((com.spire.presentation.packages.sprksr)(recoveredValue3)).spr_u25A5__u251F_();
      com.spire.presentation.packages.sprwyr recoveredValue5 = ((com.spire.presentation.packages.sprfsr)(recoveredValue4)).spr_u254B__u2543_();
      int recoveredValue9;
      joinrecoveredValue6: {
if (recoveredValue5 == null) {
         recoveredValue9 = (int)(0);
         break joinrecoveredValue6;
      } else {
         recoveredValue9 = (int)(1);
         break joinrecoveredValue6;
      }
      }
      int recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprksr recoveredValue11 = ((com.spire.presentation.packages.sprqwr)(this)).spr_u2026_;
      com.spire.presentation.packages.sprgos[] recoveredValue12 = ((com.spire.presentation.packages.sprksr)(recoveredValue11)).spr_u224C__u2545_();
      if (recoveredValue12 == null) {
         com.spire.presentation.packages.sprgsr recoveredValue16 = new com.spire.presentation.packages.sprgsr((com.spire.presentation.packages.sprksr)((((com.spire.presentation.packages.sprqwr)(this)).spr_u2026_)), (com.spire.presentation.packages.sprgms)((((com.spire.presentation.packages.sprqwr)(this)).spr_u2031_)), (com.spire.presentation.packages.spriyr)(recoveredValue2));
         com.spire.presentation.packages.sprgsr recoveredValue17 = recoveredValue16;
         com.spire.presentation.packages.sprzbs[] recoveredValue18 = ((com.spire.presentation.packages.sprgsr)(recoveredValue16)).spr_u2327__u2545_();
         com.spire.presentation.packages.sprzbs[] recoveredValue19 = recoveredValue18;
         com.spire.presentation.packages.sprvrx recoveredValue25;
         joinrecoveredValue20: {
   if (recoveredValue10 == 0) {
            recoveredValue25 = (com.spire.presentation.packages.sprvrx)(null);
            break joinrecoveredValue20;
         } else {
            com.spire.presentation.packages.sprvrx recoveredValue23 = new com.spire.presentation.packages.sprvrx();
            recoveredValue25 = (com.spire.presentation.packages.sprvrx)(recoveredValue23);
            break joinrecoveredValue20;
         }
         }
         com.spire.presentation.packages.sprvrx recoveredValue26 = recoveredValue25;
         com.spire.presentation.packages.sprzbs[] recoveredValue27 = recoveredValue19;
         int recoveredValue28 = recoveredValue19.length;
         int recoveredValue29 = recoveredValue28;
         int recoveredValue30 = 0;
         int recoveredValue31 = (int)(recoveredValue30);
         int recoveredValue32 = (int)(0);
         looprecoveredValue33: while (true) {
            if (recoveredValue32 >= recoveredValue29) {
               joinrecoveredValue34: {
         if (recoveredValue10 == 0) {
                  
                  break joinrecoveredValue34;
               } else {
                  this.spr_u257E__u2544_((com.spire.presentation.packages.sprqq<com.spire.presentation.packages.sprctr>)(recoveredValue26));
                  
                  break joinrecoveredValue34;
               }
               }
               return;
            } else {
               com.spire.presentation.packages.sprzbs recoveredValue37 = recoveredValue27[recoveredValue31];
               com.spire.presentation.packages.spryzr recoveredValue38 = (com.spire.presentation.packages.spryzr)((java.lang.Object)(recoveredValue37));
               com.spire.presentation.packages.spryzr recoveredValue39 = recoveredValue38;
               com.spire.presentation.packages.sprzbs[] recoveredValue40 = ((com.spire.presentation.packages.spryzr)(recoveredValue38)).spr_u2327__u2545_();
               com.spire.presentation.packages.sprzbs[] recoveredValue41 = recoveredValue40;
               int recoveredValue42 = recoveredValue40.length;
               int recoveredValue43 = recoveredValue42;
               int recoveredValue44 = 0;
               int recoveredValue45 = (int)(recoveredValue44);
               int recoveredValue46 = (int)(0);
               looprecoveredValue47: while (true) {
                  if (recoveredValue46 >= recoveredValue43) {
                     int recoveredValue48 = recoveredValue31 + (1);
                     int recoveredValue49 = (int)(recoveredValue48);
                     int recoveredValue50 = (int)(recoveredValue48);
                     recoveredValue31 = recoveredValue49;
                     recoveredValue32 = recoveredValue50;
                     continue looprecoveredValue33;
                  } else {
                     com.spire.presentation.packages.sprzbs recoveredValue51 = recoveredValue41[recoveredValue45];
                     com.spire.presentation.packages.sprjzr recoveredValue52 = (com.spire.presentation.packages.sprjzr)((java.lang.Object)(recoveredValue51));
                     com.spire.presentation.packages.sprjzr recoveredValue53 = recoveredValue52;
                     com.spire.presentation.packages.spryxr recoveredValue54 = ((com.spire.presentation.packages.spryzr)(recoveredValue39)).spr_u25A8__u21A0_();
                     double recoveredValue55 = ((com.spire.presentation.packages.spryxr)(recoveredValue54)).spr_u2546__uFEFF__u2014_();
                     com.spire.presentation.packages.spryxr recoveredValue56 = ((com.spire.presentation.packages.sprjzr)(recoveredValue53)).spr_u25A8__u21A0_();
                     double recoveredValue57 = ((com.spire.presentation.packages.spryxr)(recoveredValue56)).spr_u2546__uFEFF__u2014_();
                     double recoveredValue58 = (recoveredValue55 + recoveredValue57);
                     double recoveredValue59 = recoveredValue58;
                     com.spire.presentation.packages.spryxr recoveredValue60 = ((com.spire.presentation.packages.spryzr)(recoveredValue39)).spr_u25A8__u21A0_();
                     double recoveredValue61 = ((com.spire.presentation.packages.spryxr)(recoveredValue60)).spr_u3181_();
                     com.spire.presentation.packages.spryxr recoveredValue62 = ((com.spire.presentation.packages.sprjzr)(recoveredValue53)).spr_u25A8__u21A0_();
                     double recoveredValue63 = ((com.spire.presentation.packages.spryxr)(recoveredValue62)).spr_u3181_();
                     double recoveredValue64 = (recoveredValue61 + recoveredValue63);
                     double recoveredValue65 = recoveredValue64;
                     com.spire.presentation.packages.sprixr recoveredValue66 = ((com.spire.presentation.packages.sprjzr)(recoveredValue53)).spr_u232C__u2545_();
                     joinrecoveredValue67: {
               if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue66))) {
                        
                        break joinrecoveredValue67;
                     } else {
                        com.spire.presentation.packages.sprixr recoveredValue69 = ((com.spire.presentation.packages.sprjzr)(recoveredValue53)).spr_u232C__u2545_();
                        this.spr_u2522__u2545_((double)(recoveredValue59), (double)(recoveredValue65), (com.spire.presentation.packages.sprixr)(recoveredValue69));
                        
                        break joinrecoveredValue67;
                     }
                     }
                     com.spire.presentation.packages.sprzbs[] recoveredValue71 = ((com.spire.presentation.packages.sprjzr)(recoveredValue53)).spr_u2327__u2545_();
                     com.spire.presentation.packages.sprzbs[] recoveredValue72 = recoveredValue71;
                     int recoveredValue73 = recoveredValue71.length;
                     int recoveredValue74 = recoveredValue73;
                     int recoveredValue75 = 0;
                     int recoveredValue76 = (int)(recoveredValue75);
                     int recoveredValue77 = (int)(0);
                     looprecoveredValue78: while (true) {
                        if (recoveredValue77 >= recoveredValue74) {
                           int recoveredValue79 = recoveredValue45 + (1);
                           int recoveredValue80 = (int)(recoveredValue79);
                           int recoveredValue81 = (int)(recoveredValue79);
                           recoveredValue45 = recoveredValue80;
                           recoveredValue46 = recoveredValue81;
                           continue looprecoveredValue47;
                        } else {
                           com.spire.presentation.packages.sprzbs recoveredValue82 = recoveredValue72[recoveredValue76];
                           com.spire.presentation.packages.sprczr recoveredValue83 = (com.spire.presentation.packages.sprczr)((java.lang.Object)(recoveredValue82));
                           com.spire.presentation.packages.sprczr recoveredValue84 = recoveredValue83;
                           com.spire.presentation.packages.sprzbs[] recoveredValue85 = ((com.spire.presentation.packages.sprczr)(recoveredValue83)).spr_u2327__u2545_();
                           com.spire.presentation.packages.sprzbs[] recoveredValue86 = recoveredValue85;
                           int recoveredValue87 = recoveredValue85.length;
                           int recoveredValue88 = recoveredValue87;
                           int recoveredValue89 = 0;
                           int recoveredValue90 = (int)(recoveredValue89);
                           int recoveredValue91 = (int)(0);
                           looprecoveredValue92: while (true) {
                              if (recoveredValue91 >= recoveredValue88) {
                                 int recoveredValue93 = recoveredValue76 + (1);
                                 int recoveredValue94 = (int)(recoveredValue93);
                                 int recoveredValue95 = (int)(recoveredValue93);
                                 recoveredValue76 = recoveredValue94;
                                 recoveredValue77 = recoveredValue95;
                                 continue looprecoveredValue78;
                              } else {
                                 com.spire.presentation.packages.sprzbs recoveredValue96 = recoveredValue86[recoveredValue90];
                                 com.spire.presentation.packages.spruas recoveredValue97 = (com.spire.presentation.packages.spruas)((java.lang.Object)(recoveredValue96));
                                 com.spire.presentation.packages.spruas recoveredValue98 = recoveredValue97;
                                 com.spire.presentation.packages.spryxr recoveredValue99 = ((com.spire.presentation.packages.sprczr)(recoveredValue84)).spr_u25A8__u21A0_();
                                 double recoveredValue100 = ((com.spire.presentation.packages.spryxr)(recoveredValue99)).spr_u2546__uFEFF__u2014_();
                                 double recoveredValue101 = (recoveredValue59 + recoveredValue100);
                                 com.spire.presentation.packages.spryxr recoveredValue102 = ((com.spire.presentation.packages.sprczr)(recoveredValue84)).spr_u25A8__u21A0_();
                                 double recoveredValue103 = ((com.spire.presentation.packages.spryxr)(recoveredValue102)).spr_u3181_();
                                 double recoveredValue104 = (recoveredValue65 + recoveredValue103);
                                 this.spr_u2528__u2545_((double)(recoveredValue101), (double)(recoveredValue104), (com.spire.presentation.packages.spruas)(recoveredValue98));
                                 joinrecoveredValue105: {
                           if (recoveredValue10 == 0) {
                                    
                                    break joinrecoveredValue105;
                                 } else {
                                    com.spire.presentation.packages.sprfcs recoveredValue128 = new com.spire.presentation.packages.sprfcs((double)(((((((recoveredValue59 + (((com.spire.presentation.packages.spryxr)((((com.spire.presentation.packages.sprczr)(recoveredValue84)).spr_u25A8__u21A0_()))).spr_u2546__uFEFF__u2014_()))) + (((com.spire.presentation.packages.spryxr)((((com.spire.presentation.packages.spruas)(recoveredValue98)).spr_u25A8__u21A0_()))).spr_u2546__uFEFF__u2014_()))) + (((com.spire.presentation.packages.spryxr)((((com.spire.presentation.packages.sprgms)((((com.spire.presentation.packages.sprqwr)(this)).spr_u2031_))).spr_u257B__u00A7_()))).spr_u2546__uFEFF__u2014_())))), (double)(((((((recoveredValue65 + (((com.spire.presentation.packages.spryxr)((((com.spire.presentation.packages.sprczr)(recoveredValue84)).spr_u25A8__u21A0_()))).spr_u3181_()))) + (((com.spire.presentation.packages.spryxr)((((com.spire.presentation.packages.spruas)(recoveredValue98)).spr_u25A8__u21A0_()))).spr_u3181_()))) + (((com.spire.presentation.packages.spryxr)((((com.spire.presentation.packages.sprgms)((((com.spire.presentation.packages.sprqwr)(this)).spr_u2031_))).spr_u257B__u00A7_()))).spr_u3181_())))));
                                    com.spire.presentation.packages.sprfcs recoveredValue129 = recoveredValue128;
                                    com.spire.presentation.packages.sprbbs recoveredValue141 = new com.spire.presentation.packages.sprbbs((double)((((com.spire.presentation.packages.sprfcs)(recoveredValue129)).spr_u2546__uFEFF__u2014_())), (double)((((com.spire.presentation.packages.sprfcs)(recoveredValue129)).spr_u3181_())), (double)((((((com.spire.presentation.packages.sprfcs)(recoveredValue129)).spr_u2546__uFEFF__u2014_()) + (((com.spire.presentation.packages.sprdxr)((((com.spire.presentation.packages.spruas)(recoveredValue98)).spr_u215A__u2543_()))).spr_u2018__u2544_())))), (double)((((((com.spire.presentation.packages.sprfcs)(recoveredValue129)).spr_u3181_()) - (((com.spire.presentation.packages.sprdxr)((((com.spire.presentation.packages.spruas)(recoveredValue98)).spr_u215A__u2543_()))).spr_u2242__u2543_())))));
                                    com.spire.presentation.packages.sprbbs recoveredValue142 = recoveredValue141;
                                    com.spire.presentation.packages.sprctr recoveredValue150 = new com.spire.presentation.packages.sprctr((com.spire.presentation.packages.sprrsr)(((com.spire.presentation.packages.sprrsr)((java.lang.Object)((((java.util.List)((((com.spire.presentation.packages.sprqwr)(this)).spr_u2020_))).get((int)((((((java.util.List)((((com.spire.presentation.packages.sprqwr)(this)).spr_u2020_))).size()) - 1))))))))), (com.spire.presentation.packages.sprbbs)(recoveredValue142));
                                    boolean recoveredValue151 = ((com.spire.presentation.packages.sprvrx)(recoveredValue26)).add((java.lang.Object)(recoveredValue150));
                                    
                                    break joinrecoveredValue105;
                                 }
                                 }
                                 int recoveredValue153 = recoveredValue90 + (1);
                                 int recoveredValue154 = (int)(recoveredValue153);
                                 int recoveredValue155 = (int)(recoveredValue153);
                                 recoveredValue90 = recoveredValue154;
                                 recoveredValue91 = recoveredValue155;
                                 continue looprecoveredValue92;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprucs recoveredValue159 = new com.spire.presentation.packages.sprucs((com.spire.presentation.packages.sprksr)((((com.spire.presentation.packages.sprqwr)(this)).spr_u2026_)), (com.spire.presentation.packages.sprgms)((((com.spire.presentation.packages.sprqwr)(this)).spr_u2031_)), (com.spire.presentation.packages.spriyr)(recoveredValue2));
         com.spire.presentation.packages.sprucs recoveredValue160 = recoveredValue159;
         java.util.List recoveredValue161 = ((com.spire.presentation.packages.sprqwr)(this)).spr_u2020_;
         com.spire.presentation.packages.sprrsr[] recoveredValue162 = ((com.spire.presentation.packages.sprucs)(recoveredValue160)).spr_u258C__u2543_();
         java.util.List recoveredValue163 = java.util.Arrays.asList((java.lang.Object[])(recoveredValue162));
         boolean recoveredValue164 = ((java.util.List)(recoveredValue161)).addAll((java.util.Collection)(recoveredValue163));
         if (!(recoveredValue10 == 0)) {
            com.spire.presentation.packages.sprctr[] recoveredValue165 = ((com.spire.presentation.packages.sprucs)(recoveredValue160)).spr_u2530__u2545_();
            com.spire.presentation.packages.sprdz recoveredValue166 = com.spire.presentation.packages.sprvvja.spr_u3020__u2449__uFEFF__u2014_((java.lang.Object[])(recoveredValue165));
            this.spr_u257E__u2544_((com.spire.presentation.packages.sprqq<com.spire.presentation.packages.sprctr>)(recoveredValue166));
            return;
         }
         return;
      }
   }

   private void spr_u257E__u2544_(com.spire.presentation.packages.sprqq<com.spire.presentation.packages.sprctr> arg0) {
      com.spire.presentation.packages.sprksr recoveredValue0 = ((com.spire.presentation.packages.sprqwr)(this)).spr_u2026_;
      com.spire.presentation.packages.sprfsr recoveredValue1 = ((com.spire.presentation.packages.sprksr)(recoveredValue0)).spr_u25A5__u251F_();
      com.spire.presentation.packages.sprwyr recoveredValue2 = ((com.spire.presentation.packages.sprfsr)(recoveredValue1)).spr_u254B__u2543_();
      com.spire.presentation.packages.sprwyr recoveredValue3 = recoveredValue2;
      if (recoveredValue2 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprgms recoveredValue4 = ((com.spire.presentation.packages.sprqwr)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprwyr)(recoveredValue3)).spr_u2030__u2544_((com.spire.presentation.packages.sprgms)(recoveredValue4));
         com.spire.presentation.packages.sprksr recoveredValue5 = ((com.spire.presentation.packages.sprqwr)(this)).spr_u2026_;
         com.spire.presentation.packages.sprrsr[] recoveredValue6 = ((com.spire.presentation.packages.sprwyr)(recoveredValue3)).spr_u2046__u2543_((com.spire.presentation.packages.sproq)(arg0), (com.spire.presentation.packages.sprksr)(recoveredValue5));
         com.spire.presentation.packages.sprrsr[] recoveredValue7 = recoveredValue6;
         java.util.List recoveredValue8 = ((com.spire.presentation.packages.sprqwr)(this)).spr_u2020_;
         ((java.util.List)(recoveredValue8)).clear();
         java.util.List recoveredValue9 = ((com.spire.presentation.packages.sprqwr)(this)).spr_u2020_;
         java.util.List recoveredValue10 = java.util.Arrays.asList((java.lang.Object[])(recoveredValue7));
         boolean recoveredValue11 = ((java.util.List)(recoveredValue9)).addAll((java.util.Collection)(recoveredValue10));
         return;
      }
   }

   private void spr_u2522__u2545_(double arg0, double arg1, com.spire.presentation.packages.sprixr arg2) throws java.lang.Exception {
      com.spire.presentation.packages.sprzbs[] recoveredValue0 = ((com.spire.presentation.packages.sprixr)(arg2)).spr_u2327__u2545_();
      com.spire.presentation.packages.sprzbs[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = recoveredValue0.length;
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= recoveredValue3) {
            return;
         } else {
            com.spire.presentation.packages.sprzbs recoveredValue8 = recoveredValue1[recoveredValue5];
            com.spire.presentation.packages.sprczr recoveredValue9 = (com.spire.presentation.packages.sprczr)((java.lang.Object)(recoveredValue8));
            com.spire.presentation.packages.sprczr recoveredValue10 = recoveredValue9;
            com.spire.presentation.packages.sprzbs[] recoveredValue11 = ((com.spire.presentation.packages.sprczr)(recoveredValue9)).spr_u2327__u2545_();
            com.spire.presentation.packages.sprzbs[] recoveredValue12 = recoveredValue11;
            int recoveredValue13 = recoveredValue11.length;
            int recoveredValue14 = recoveredValue13;
            int recoveredValue15 = 0;
            int recoveredValue16 = (int)(recoveredValue15);
            int recoveredValue17 = (int)(0);
            looprecoveredValue18: while (true) {
               if (recoveredValue17 >= recoveredValue14) {
                  int recoveredValue19 = recoveredValue5 + (1);
                  int recoveredValue20 = (int)(recoveredValue19);
                  int recoveredValue21 = (int)(recoveredValue19);
                  recoveredValue5 = recoveredValue20;
                  recoveredValue6 = recoveredValue21;
                  continue looprecoveredValue7;
               } else {
                  com.spire.presentation.packages.sprzbs recoveredValue22 = recoveredValue12[recoveredValue16];
                  com.spire.presentation.packages.spruas recoveredValue23 = (com.spire.presentation.packages.spruas)((java.lang.Object)(recoveredValue22));
                  com.spire.presentation.packages.spruas recoveredValue24 = recoveredValue23;
                  com.spire.presentation.packages.spryxr recoveredValue25 = ((com.spire.presentation.packages.sprixr)(arg2)).spr_u25A8__u21A0_();
                  double recoveredValue26 = ((com.spire.presentation.packages.spryxr)(recoveredValue25)).spr_u2546__uFEFF__u2014_();
                  double recoveredValue27 = (arg0 + recoveredValue26);
                  com.spire.presentation.packages.spryxr recoveredValue28 = ((com.spire.presentation.packages.sprczr)(recoveredValue10)).spr_u25A8__u21A0_();
                  double recoveredValue29 = ((com.spire.presentation.packages.spryxr)(recoveredValue28)).spr_u2546__uFEFF__u2014_();
                  double recoveredValue30 = (recoveredValue27 + recoveredValue29);
                  com.spire.presentation.packages.spryxr recoveredValue31 = ((com.spire.presentation.packages.sprixr)(arg2)).spr_u25A8__u21A0_();
                  double recoveredValue32 = ((com.spire.presentation.packages.spryxr)(recoveredValue31)).spr_u3181_();
                  double recoveredValue33 = (arg1 + recoveredValue32);
                  com.spire.presentation.packages.spryxr recoveredValue34 = ((com.spire.presentation.packages.sprczr)(recoveredValue10)).spr_u25A8__u21A0_();
                  double recoveredValue35 = ((com.spire.presentation.packages.spryxr)(recoveredValue34)).spr_u3181_();
                  int recoveredValue36 = recoveredValue16 + (1);
                  double recoveredValue37 = (recoveredValue33 + recoveredValue35);
                  this.spr_u2528__u2545_((double)(recoveredValue30), (double)(recoveredValue37), (com.spire.presentation.packages.spruas)(recoveredValue24));
                  int recoveredValue38 = (int)(recoveredValue36);
                  int recoveredValue39 = (int)(recoveredValue36);
                  recoveredValue16 = recoveredValue38;
                  recoveredValue17 = recoveredValue39;
                  continue looprecoveredValue18;
               }
            }
         }
      }
   }

   private void spr_u2528__u2545_(double arg0, double arg1, com.spire.presentation.packages.spruas arg2) throws java.lang.Exception {
      com.spire.presentation.packages.sprgos recoveredValue0 = ((com.spire.presentation.packages.spruas)(arg2)).spr_u2535__u2013_();
      com.spire.presentation.packages.sprgos recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprfqja recoveredValue3 = new com.spire.presentation.packages.sprfqja();
      com.spire.presentation.packages.sprfqja recoveredValue4 = recoveredValue3;
      tryExitrecoveredValue5: {
try {
         ((com.spire.presentation.packages.sprgos)(recoveredValue1)).spr_u2018__u2547_();
         ((com.spire.presentation.packages.sprgos)(recoveredValue1)).spr_u222F__u2546_((double)(arg0), (double)(arg1), (boolean)(((0 & 1) != 0)));
         ((com.spire.presentation.packages.sprgos)(recoveredValue1)).spr_u201D__u2546_();
         com.spire.presentation.packages.spriyr recoveredValue6 = ((com.spire.presentation.packages.spruas)(arg2)).spr_u25A5__u251F_();
         this.spr_u2509__u2545_((com.spire.presentation.packages.sprgos)(recoveredValue1), (com.spire.presentation.packages.spriyr)(recoveredValue6));
         
         break tryExitrecoveredValue5;
      } catch (java.lang.Throwable recoveredValue8) {
         joinrecoveredValue9: {
   if (recoveredValue4 == null) {
            
            break joinrecoveredValue9;
         } else {
            ((com.spire.presentation.packages.sprfqja)(recoveredValue4)).dispose();
            
            break joinrecoveredValue9;
         }
         }
         throw recoveredValue8;
      }
      }
      if (!(recoveredValue4 == null)) {
         ((com.spire.presentation.packages.sprfqja)(recoveredValue4)).dispose();
         return;
      }
      return;
   }

   private void spr_u2509__u2545_(com.spire.presentation.packages.sprgos arg0, com.spire.presentation.packages.spriyr arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprgos)(arg0)).spr_u2528__u2519_();
      if (!(recoveredValue0 != 0)) {
         com.spire.presentation.packages.sprrks recoveredValue2 = new com.spire.presentation.packages.sprrks();
         com.spire.presentation.packages.sprrks recoveredValue3 = recoveredValue2;
         java.util.List recoveredValue4 = ((com.spire.presentation.packages.sprqwr)(this)).spr_u2020_;
         com.spire.presentation.packages.sprrsr recoveredValue6 = new com.spire.presentation.packages.sprrsr((com.spire.presentation.packages.sprrks)(recoveredValue3), (com.spire.presentation.packages.spriyr)(arg1));
         boolean recoveredValue7 = ((java.util.List)(recoveredValue4)).add((java.lang.Object)(recoveredValue6));
         return;
      }
      com.spire.presentation.packages.sprgms recoveredValue8 = ((com.spire.presentation.packages.sprqwr)(this)).spr_u2031_;
      com.spire.presentation.packages.spryxr recoveredValue9 = ((com.spire.presentation.packages.sprgms)(recoveredValue8)).spr_u257B__u00A7_();
      double recoveredValue10 = ((com.spire.presentation.packages.spryxr)(recoveredValue9)).spr_u2546__uFEFF__u2014_();
      com.spire.presentation.packages.sprgms recoveredValue11 = ((com.spire.presentation.packages.sprqwr)(this)).spr_u2031_;
      com.spire.presentation.packages.spryxr recoveredValue12 = ((com.spire.presentation.packages.sprgms)(recoveredValue11)).spr_u257B__u00A7_();
      double recoveredValue13 = ((com.spire.presentation.packages.spryxr)(recoveredValue12)).spr_u3181_();
      ((com.spire.presentation.packages.sprgos)(arg0)).spr_u222F__u2546_((double)(recoveredValue10), (double)(recoveredValue13), (boolean)(((0 & 1) != 0)));
      ((com.spire.presentation.packages.sprgos)(arg0)).spr_u201D__u2546_();
      com.spire.presentation.packages.sprrks recoveredValue14 = com.spire.presentation.packages.sprqwr.spr_u25CD__u2544_((com.spire.presentation.packages.sprgos)(arg0));
      com.spire.presentation.packages.sprrks recoveredValue15 = recoveredValue14;
      java.util.List recoveredValue16 = ((com.spire.presentation.packages.sprqwr)(this)).spr_u2020_;
      com.spire.presentation.packages.sprrsr recoveredValue18 = new com.spire.presentation.packages.sprrsr((com.spire.presentation.packages.sprrks)(recoveredValue15), (com.spire.presentation.packages.spriyr)(arg1));
      boolean recoveredValue19 = ((java.util.List)(recoveredValue16)).add((java.lang.Object)(recoveredValue18));
      return;
   }
}
