package com.spire.presentation.packages;

public final class sprqlha extends sprjkha {
   public sprqlha(sprboha sprboha) {
      super(sprboha);
   }

   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_(com.spire.presentation.packages.sprmuha arg0, int arg1, java.lang.CharSequence arg2) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprmuha)(arg0)).spr_u00A7_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprjkha)(this)).spr_u2031_;
      int recoveredValue2 = (recoveredValue0 - recoveredValue1);
      if (arg1 <= recoveredValue2) {
         int recoveredValue3 = 0;
         int recoveredValue4 = ((com.spire.presentation.packages.sprmuha)(arg0)).spr_u00A7_;
         int recoveredValue5 = ((com.spire.presentation.packages.sprjkha)(this)).spr_u2031_;
         int recoveredValue6 = (recoveredValue4 - recoveredValue5);
         int recoveredValue7 = recoveredValue6;
         int recoveredValue8 = (int)(arg1);
         int recoveredValue9 = (int)(recoveredValue3);
         looprecoveredValue10: while (true) {
            int recoveredValue11 = (int)(recoveredValue8);
            int recoveredValue12 = (int)(recoveredValue9);
            int recoveredValue13 = (int)(recoveredValue8);
            looprecoveredValue14: while (true) {
               if (recoveredValue13 > recoveredValue7) {
                  if (recoveredValue12 == 0) {
                     return ((recoveredValue12 & 1) != 0);
                  } else {
                     ((com.spire.presentation.packages.sprmuha)(arg0)).spr_u203C_ = recoveredValue11;
                     int[] recoveredValue15 = ((com.spire.presentation.packages.sprmuha)(arg0)).spr_u00AE_;
                     int recoveredValue16 = ((com.spire.presentation.packages.sprmuha)(arg0)).spr_u203C_;
                     recoveredValue15[0] = recoveredValue16;
                     int[] recoveredValue17 = ((com.spire.presentation.packages.sprmuha)(arg0)).spr_u00AE_;
                     int recoveredValue18 = ((com.spire.presentation.packages.sprmuha)(arg0)).spr_u2122_;
                     recoveredValue17[1] = recoveredValue18;
                     return ((recoveredValue12 & 1) != 0);
                  }
               } else {
                  com.spire.presentation.packages.sprboha recoveredValue19 = ((com.spire.presentation.packages.sprboha)(this)).spr_u2031_;
                  boolean recoveredValue20 = ((com.spire.presentation.packages.sprboha)(recoveredValue19)).spr_u201D__u21C6__uFEFF__u2014_((com.spire.presentation.packages.sprmuha)(arg0), (int)(recoveredValue11), (java.lang.CharSequence)(arg2));
                  boolean recoveredValue21 = recoveredValue20;
                  if ((recoveredValue20 ? 1 : 0) != 0) {
                     if ((recoveredValue21 ? 1 : 0) == 0) {
                        return recoveredValue21;
                     } else {
                        ((com.spire.presentation.packages.sprmuha)(arg0)).spr_u203C_ = recoveredValue11;
                        int[] recoveredValue22 = ((com.spire.presentation.packages.sprmuha)(arg0)).spr_u00AE_;
                        int recoveredValue23 = ((com.spire.presentation.packages.sprmuha)(arg0)).spr_u203C_;
                        recoveredValue22[0] = recoveredValue23;
                        int[] recoveredValue24 = ((com.spire.presentation.packages.sprmuha)(arg0)).spr_u00AE_;
                        int recoveredValue25 = ((com.spire.presentation.packages.sprmuha)(arg0)).spr_u2122_;
                        recoveredValue24[1] = recoveredValue25;
                        return recoveredValue21;
                     }
                  } else {
                     if (recoveredValue11 != recoveredValue7) {
                        char recoveredValue26 = ((java.lang.CharSequence)(arg2)).charAt((int)(recoveredValue11));
                        boolean recoveredValue27 = java.lang.Character.isHighSurrogate((char)(recoveredValue26));
                        int recoveredValue28 = recoveredValue11 + (1);
                        if ((recoveredValue27 ? 1 : 0) == 0) {
                           if (recoveredValue28 != recoveredValue7) {
                              int recoveredValue29 = (int)(recoveredValue28);
                              int recoveredValue30 = (int)((recoveredValue21 ? 1 : 0));
                              recoveredValue8 = recoveredValue29;
                              recoveredValue9 = recoveredValue30;
                              continue looprecoveredValue10;
                           } else {
                              ((com.spire.presentation.packages.sprmuha)(arg0)).spr_u2022_ = ((1 & 1) != 0);
                              int recoveredValue31 = (int)(recoveredValue28);
                              int recoveredValue32 = (int)((recoveredValue21 ? 1 : 0));
                              int recoveredValue33 = (int)(recoveredValue28);
                              recoveredValue11 = recoveredValue31;
                              recoveredValue12 = recoveredValue32;
                              recoveredValue13 = recoveredValue33;
                              continue looprecoveredValue14;
                           }
                        } else {
                           int recoveredValue34 = ((java.lang.CharSequence)(arg2)).length();
                           if (recoveredValue28 >= recoveredValue34) {
                              if (recoveredValue28 != recoveredValue7) {
                                 int recoveredValue35 = (int)(recoveredValue28);
                                 int recoveredValue36 = (int)((recoveredValue21 ? 1 : 0));
                                 recoveredValue8 = recoveredValue35;
                                 recoveredValue9 = recoveredValue36;
                                 continue looprecoveredValue10;
                              } else {
                                 ((com.spire.presentation.packages.sprmuha)(arg0)).spr_u2022_ = ((1 & 1) != 0);
                                 int recoveredValue37 = (int)(recoveredValue28);
                                 int recoveredValue38 = (int)((recoveredValue21 ? 1 : 0));
                                 int recoveredValue39 = (int)(recoveredValue28);
                                 recoveredValue11 = recoveredValue37;
                                 recoveredValue12 = recoveredValue38;
                                 recoveredValue13 = recoveredValue39;
                                 continue looprecoveredValue14;
                              }
                           } else {
                              char recoveredValue40 = ((java.lang.CharSequence)(arg2)).charAt((int)(recoveredValue28));
                              boolean recoveredValue41 = java.lang.Character.isLowSurrogate((char)(recoveredValue40));
                              if ((recoveredValue41 ? 1 : 0) == 0) {
                                 if (recoveredValue28 != recoveredValue7) {
                                    int recoveredValue42 = (int)(recoveredValue28);
                                    int recoveredValue43 = (int)((recoveredValue21 ? 1 : 0));
                                    recoveredValue8 = recoveredValue42;
                                    recoveredValue9 = recoveredValue43;
                                    continue looprecoveredValue10;
                                 } else {
                                    ((com.spire.presentation.packages.sprmuha)(arg0)).spr_u2022_ = ((1 & 1) != 0);
                                    int recoveredValue44 = (int)(recoveredValue28);
                                    int recoveredValue45 = (int)((recoveredValue21 ? 1 : 0));
                                    int recoveredValue46 = (int)(recoveredValue28);
                                    recoveredValue11 = recoveredValue44;
                                    recoveredValue12 = recoveredValue45;
                                    recoveredValue13 = recoveredValue46;
                                    continue looprecoveredValue14;
                                 }
                              } else {
                                 int recoveredValue47 = recoveredValue28 + (1);
                                 if (recoveredValue47 != recoveredValue7) {
                                    int recoveredValue48 = (int)(recoveredValue47);
                                    int recoveredValue49 = (int)((recoveredValue21 ? 1 : 0));
                                    recoveredValue8 = recoveredValue48;
                                    recoveredValue9 = recoveredValue49;
                                    continue looprecoveredValue10;
                                 } else {
                                    ((com.spire.presentation.packages.sprmuha)(arg0)).spr_u2022_ = ((1 & 1) != 0);
                                    int recoveredValue50 = (int)(recoveredValue47);
                                    int recoveredValue51 = (int)((recoveredValue21 ? 1 : 0));
                                    int recoveredValue52 = (int)(recoveredValue47);
                                    recoveredValue11 = recoveredValue50;
                                    recoveredValue12 = recoveredValue51;
                                    recoveredValue13 = recoveredValue52;
                                    continue looprecoveredValue14;
                                 }
                              }
                           }
                        }
                     } else {
                        if ((recoveredValue21 ? 1 : 0) == 0) {
                           return recoveredValue21;
                        } else {
                           ((com.spire.presentation.packages.sprmuha)(arg0)).spr_u203C_ = recoveredValue11;
                           int[] recoveredValue53 = ((com.spire.presentation.packages.sprmuha)(arg0)).spr_u00AE_;
                           int recoveredValue54 = ((com.spire.presentation.packages.sprmuha)(arg0)).spr_u203C_;
                           recoveredValue53[0] = recoveredValue54;
                           int[] recoveredValue55 = ((com.spire.presentation.packages.sprmuha)(arg0)).spr_u00AE_;
                           int recoveredValue56 = ((com.spire.presentation.packages.sprmuha)(arg0)).spr_u2122_;
                           recoveredValue55[1] = recoveredValue56;
                           return recoveredValue21;
                        }
                     }
                  }
               }
            }
         }
      } else {
         ((com.spire.presentation.packages.sprmuha)(arg0)).spr_u2022_ = ((1 & 1) != 0);
         return ((0 & 1) != 0);
      }
   }
}
