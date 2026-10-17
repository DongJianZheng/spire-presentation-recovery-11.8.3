package com.spire.presentation.packages;

public class spruuea {
   private sprpsa spr_u2031_;

   public com.spire.presentation.packages.sprgmfa spr_u25A9__uFEFF__u2014_(byte[] arg0) {
      com.spire.presentation.packages.sprgmfa recoveredValue1 = new com.spire.presentation.packages.sprgmfa();
      com.spire.presentation.packages.sprgmfa recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprpsa recoveredValue3 = ((com.spire.presentation.packages.spruuea)(this)).spr_u2031_;
      com.spire.presentation.packages.sprhtfa recoveredValue4 = ((com.spire.presentation.packages.sprpsa)(recoveredValue3)).spr_u2326__u2019_();
      com.spire.presentation.packages.sprhtfa recoveredValue5 = ((com.spire.presentation.packages.sprhtfa)(recoveredValue4)).spr_u215C__u2530_();
      com.spire.presentation.packages.sprhtfa recoveredValue6 = recoveredValue5;
      int recoveredValue7 = ((com.spire.presentation.packages.sprhtfa)(recoveredValue5)).spr_u2031_;
      if (recoveredValue7 == 0) {
         byte[] recoveredValue8 = ((com.spire.presentation.packages.sprhtfa)(recoveredValue6)).spr_u2026_;
         byte[] recoveredValue9 = recoveredValue8;
         byte[] recoveredValue10 = arg0;
         int recoveredValue11 = com.spire.presentation.packages.spruuea.spr_u251D__u2122__uFEFF__u2014_((byte[])(recoveredValue9), (int)(0), (byte[])(recoveredValue10), (int)(0));
         int recoveredValue12 = recoveredValue11;
         com.spire.presentation.packages.sprgmfa recoveredValue14 = new com.spire.presentation.packages.sprgmfa();
         com.spire.presentation.packages.sprgmfa recoveredValue15 = recoveredValue14;
         ((com.spire.presentation.packages.sprgmfa)(recoveredValue15)).spr_u203C_ = ((1 & 1) != 0);
         ((com.spire.presentation.packages.sprgmfa)(recoveredValue15)).spr_u201D_ = recoveredValue12;
         return (com.spire.presentation.packages.sprgmfa)(recoveredValue15);
      } else {
         com.spire.presentation.packages.sprgmfa recoveredValue17 = new com.spire.presentation.packages.sprgmfa();
         com.spire.presentation.packages.sprgmfa recoveredValue18 = recoveredValue17;
         ((com.spire.presentation.packages.sprgmfa)(recoveredValue18)).spr_u203C_ = ((0 & 1) != 0);
         java.lang.String recoveredValue19 = ((com.spire.presentation.packages.sprhtfa)(recoveredValue6)).spr_u201D_;
         ((com.spire.presentation.packages.sprgmfa)(recoveredValue18)).spr_u2026_ = recoveredValue19;
         return (com.spire.presentation.packages.sprgmfa)(recoveredValue18);
      }
   }

   public spruuea(sprpsa sprpsa) {
      this.spr_u2031_ = sprpsa;
   }

   private static int spr_u251D__u2122__uFEFF__u2014_(byte[] arg0, int arg1, byte[] arg2, int arg3) {
      int recoveredValue0 = arg1;
      int recoveredValue1 = arg3;
      int recoveredValue2 = arg2.length;
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = arg0.length;
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (int)(recoveredValue0);
      int recoveredValue7 = (int)(recoveredValue1);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 >= recoveredValue3) {
            int recoveredValue9 = (recoveredValue7 - arg3);
            return (int)(recoveredValue9);
         } else {
            if (recoveredValue6 >= recoveredValue5) {
               int recoveredValue10 = (recoveredValue7 - arg3);
               return (int)(recoveredValue10);
            } else {
               byte recoveredValue11 = arg0[recoveredValue6];
               byte recoveredValue12 = recoveredValue11;
               int recoveredValue13 = recoveredValue6 + (1);
               if (recoveredValue11 < 0) {
                  if (recoveredValue12 > -1) {
                     int recoveredValue14 = recoveredValue13 + (1);
                     int recoveredValue15 = (int)(recoveredValue14);
                     int recoveredValue16 = (int)(recoveredValue7);
                     recoveredValue6 = recoveredValue15;
                     recoveredValue7 = recoveredValue16;
                     continue looprecoveredValue8;
                  } else {
                     if (recoveredValue12 < -127) {
                        int recoveredValue17 = recoveredValue13 + (1);
                        int recoveredValue18 = (int)(recoveredValue17);
                        int recoveredValue19 = (int)(recoveredValue7);
                        recoveredValue6 = recoveredValue18;
                        recoveredValue7 = recoveredValue19;
                        continue looprecoveredValue8;
                     } else {
                        byte recoveredValue20 = arg0[recoveredValue13];
                        byte recoveredValue21 = recoveredValue20;
                        int recoveredValue22 = recoveredValue13 + (1);
                        int recoveredValue23 = 0;
                        int recoveredValue24 = (int)(recoveredValue7);
                        int recoveredValue25 = (int)(recoveredValue23);
                        int recoveredValue26 = (int)(0);
                        looprecoveredValue27: while (true) {
                           int recoveredValue28 = -(recoveredValue12);
                           int recoveredValue29 = (recoveredValue28 + 1);
                           if (recoveredValue26 >= recoveredValue29) {
                              int recoveredValue30 = (int)(recoveredValue22);
                              int recoveredValue31 = (int)(recoveredValue24);
                              recoveredValue6 = recoveredValue30;
                              recoveredValue7 = recoveredValue31;
                              continue looprecoveredValue8;
                           } else {
                              int recoveredValue32 = recoveredValue24 + (1);
                              int recoveredValue33 = recoveredValue25 + (1);
                              arg2[recoveredValue24] = recoveredValue21;
                              int recoveredValue34 = (int)(recoveredValue32);
                              int recoveredValue35 = (int)(recoveredValue33);
                              int recoveredValue36 = (int)(recoveredValue33);
                              recoveredValue24 = recoveredValue34;
                              recoveredValue25 = recoveredValue35;
                              recoveredValue26 = recoveredValue36;
                              continue looprecoveredValue27;
                           }
                        }
                     }
                  }
               } else {
                  if (recoveredValue12 > 127) {
                     if (recoveredValue12 > -1) {
                        int recoveredValue37 = recoveredValue13 + (1);
                        int recoveredValue38 = (int)(recoveredValue37);
                        int recoveredValue39 = (int)(recoveredValue7);
                        recoveredValue6 = recoveredValue38;
                        recoveredValue7 = recoveredValue39;
                        continue looprecoveredValue8;
                     } else {
                        if (recoveredValue12 < -127) {
                           int recoveredValue40 = recoveredValue13 + (1);
                           int recoveredValue41 = (int)(recoveredValue40);
                           int recoveredValue42 = (int)(recoveredValue7);
                           recoveredValue6 = recoveredValue41;
                           recoveredValue7 = recoveredValue42;
                           continue looprecoveredValue8;
                        } else {
                           byte recoveredValue43 = arg0[recoveredValue13];
                           byte recoveredValue44 = recoveredValue43;
                           int recoveredValue45 = recoveredValue13 + (1);
                           int recoveredValue46 = 0;
                           int recoveredValue47 = (int)(recoveredValue7);
                           int recoveredValue48 = (int)(recoveredValue46);
                           int recoveredValue49 = (int)(0);
                           looprecoveredValue50: while (true) {
                              int recoveredValue51 = -(recoveredValue12);
                              int recoveredValue52 = (recoveredValue51 + 1);
                              if (recoveredValue49 >= recoveredValue52) {
                                 int recoveredValue53 = (int)(recoveredValue45);
                                 int recoveredValue54 = (int)(recoveredValue47);
                                 recoveredValue6 = recoveredValue53;
                                 recoveredValue7 = recoveredValue54;
                                 continue looprecoveredValue8;
                              } else {
                                 int recoveredValue55 = recoveredValue47 + (1);
                                 int recoveredValue56 = recoveredValue48 + (1);
                                 arg2[recoveredValue47] = recoveredValue44;
                                 int recoveredValue57 = (int)(recoveredValue55);
                                 int recoveredValue58 = (int)(recoveredValue56);
                                 int recoveredValue59 = (int)(recoveredValue56);
                                 recoveredValue47 = recoveredValue57;
                                 recoveredValue48 = recoveredValue58;
                                 recoveredValue49 = recoveredValue59;
                                 continue looprecoveredValue50;
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue60 = 0;
                     int recoveredValue61 = (int)(recoveredValue13);
                     int recoveredValue62 = (int)(recoveredValue7);
                     int recoveredValue63 = (int)(recoveredValue60);
                     int recoveredValue64 = (int)(0);
                     looprecoveredValue65: while (true) {
                        int recoveredValue66 = (recoveredValue12 + 1);
                        if (recoveredValue64 >= recoveredValue66) {
                           int recoveredValue67 = (int)(recoveredValue61);
                           int recoveredValue68 = (int)(recoveredValue62);
                           recoveredValue6 = recoveredValue67;
                           recoveredValue7 = recoveredValue68;
                           continue looprecoveredValue8;
                        } else {
                           if (recoveredValue62 >= recoveredValue3) {
                              int recoveredValue69 = (int)(recoveredValue61);
                              int recoveredValue70 = (int)(recoveredValue62);
                              recoveredValue6 = recoveredValue69;
                              recoveredValue7 = recoveredValue70;
                              continue looprecoveredValue8;
                           } else {
                              if (recoveredValue61 >= recoveredValue5) {
                                 int recoveredValue71 = (int)(recoveredValue61);
                                 int recoveredValue72 = (int)(recoveredValue62);
                                 recoveredValue6 = recoveredValue71;
                                 recoveredValue7 = recoveredValue72;
                                 continue looprecoveredValue8;
                              } else {
                                 int recoveredValue73 = recoveredValue61 + (1);
                                 int recoveredValue74 = recoveredValue62 + (1);
                                 byte recoveredValue75 = arg0[recoveredValue61];
                                 int recoveredValue76 = recoveredValue63 + (1);
                                 arg2[recoveredValue62] = recoveredValue75;
                                 int recoveredValue77 = (int)(recoveredValue73);
                                 int recoveredValue78 = (int)(recoveredValue74);
                                 int recoveredValue79 = (int)(recoveredValue76);
                                 int recoveredValue80 = (int)(recoveredValue76);
                                 recoveredValue61 = recoveredValue77;
                                 recoveredValue62 = recoveredValue78;
                                 recoveredValue63 = recoveredValue79;
                                 recoveredValue64 = recoveredValue80;
                                 continue looprecoveredValue65;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
