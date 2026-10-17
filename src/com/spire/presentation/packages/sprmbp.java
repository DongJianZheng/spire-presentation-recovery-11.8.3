package com.spire.presentation.packages;

@sprtea
public class sprmbp {
   private static final int spr_u2019_ = 1;
   private static final int spr_u00B6_ = 512;
   private static final int spr_u201C_ = 3;
   private static final int spr_u2018_ = 3;
   private static final int spr_u2020_ = 2;
   private static final int spr_u2026_ = 7;
   private static final int spr_u203C_ = 3;
   private static final int spr_u201D_ = 2;
   private static final int spr_u2031_ = 16;

   @sprtea
   public static byte[] spr_u21A1__u251E_(byte[] arg0) {
      if (arg0 == null) {
         byte[] recoveredValue0 = new byte[4];
         return (byte[])(recoveredValue0);
      } else {
         int recoveredValue1 = arg0.length;
         if (!(recoveredValue1 != 0)) {
            byte[] recoveredValue2 = new byte[4];
            return (byte[])(recoveredValue2);
         }
         int recoveredValue3 = arg0.length;
         long recoveredValue4 = (long)(recoveredValue3);
         long recoveredValue5 = (recoveredValue4 & 4278190080L);
         int recoveredValue6 = (recoveredValue5 > 0L ? 1 : recoveredValue5 == 0L ? 0 : -1);
         if (!(recoveredValue6 == 0)) {
            java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprlzy.spr_u2156__u201C_((java.lang.String)(("j\u0004H\u0004W\u0000N\u0000HET\u0004W\u0000\u0000E^\u0004N\u0004"))))));
            throw recoveredValue10;
         }
         byte[] recoveredValue11 = com.spire.presentation.packages.sprtjp.spr_u251C__u201D_((byte[])(arg0));
         byte[] recoveredValue12 = recoveredValue11;
         int recoveredValue13 = recoveredValue11.length;
         int recoveredValue14 = arg0.length;
         int recoveredValue15 = (recoveredValue14 * 3);
         int recoveredValue16 = (recoveredValue15 / 4);
         if (recoveredValue13 >= recoveredValue16) {
            int recoveredValue17 = 0;
            if (recoveredValue17 == 0) {
               byte[] recoveredValue18 = arg0;
               byte[] recoveredValue19 = com.spire.presentation.packages.sprmbp.spr_u2339__u2525_((byte[])(recoveredValue18), (boolean)(((recoveredValue17 & 1) != 0)));
               return (byte[])(recoveredValue19);
            } else {
               byte[] recoveredValue20 = recoveredValue12;
               byte[] recoveredValue21 = com.spire.presentation.packages.sprmbp.spr_u2339__u2525_((byte[])(recoveredValue20), (boolean)(((recoveredValue17 & 1) != 0)));
               return (byte[])(recoveredValue21);
            }
         } else {
            int recoveredValue22 = 1;
            if (recoveredValue22 == 0) {
               byte[] recoveredValue23 = arg0;
               byte[] recoveredValue24 = com.spire.presentation.packages.sprmbp.spr_u2339__u2525_((byte[])(recoveredValue23), (boolean)(((recoveredValue22 & 1) != 0)));
               return (byte[])(recoveredValue24);
            } else {
               byte[] recoveredValue25 = recoveredValue12;
               byte[] recoveredValue26 = com.spire.presentation.packages.sprmbp.spr_u2339__u2525_((byte[])(recoveredValue25), (boolean)(((recoveredValue22 & 1) != 0)));
               return (byte[])(recoveredValue26);
            }
         }
      }
   }

   private static byte[] spr_u2339__u2525_(byte[] arg0, boolean arg1) {
      com.spire.presentation.packages.sprpdja recoveredValue1 = new com.spire.presentation.packages.sprpdja();
      com.spire.presentation.packages.sprpdja recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.spryqo recoveredValue105;
      com.spire.presentation.packages.sprugp recoveredValue106;
      int recoveredValue107;
      byte[] recoveredValue108;
      tryExitrecoveredValue3: {
try {
         com.spire.presentation.packages.spryqo recoveredValue5 = new com.spire.presentation.packages.spryqo((com.spire.presentation.packages.spreen)(recoveredValue2), (boolean)(((1 & 1) != 0)));
         com.spire.presentation.packages.spryqo recoveredValue6 = recoveredValue5;
         ((com.spire.presentation.packages.spryqo)(recoveredValue6)).spr_u2504__u250D_((boolean)(arg1));
         int recoveredValue7 = arg0.length;
         ((com.spire.presentation.packages.spryqo)(recoveredValue6)).spr_u258E__u251A_((int)(recoveredValue7), (int)(24));
         com.spire.presentation.packages.sprugp recoveredValue9 = new com.spire.presentation.packages.sprugp((byte[])(arg0), (com.spire.presentation.packages.spryqo)(recoveredValue6));
         com.spire.presentation.packages.sprugp recoveredValue10 = recoveredValue9;
         byte[] recoveredValue11 = ((com.spire.presentation.packages.sprugp)(recoveredValue9)).spr_u06E9__u2525_();
         int recoveredValue12 = recoveredValue11.length;
         int recoveredValue13 = recoveredValue12;
         int recoveredValue14 = (int)(recoveredValue13);
         looprecoveredValue15: while (true) {
            int recoveredValue16 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2109__u222E_();
            if (recoveredValue14 >= recoveredValue16) {
               ((com.spire.presentation.packages.spryqo)(recoveredValue6)).spr_u222D__u00AE_();
               byte[] recoveredValue17 = ((com.spire.presentation.packages.sprpdja)(recoveredValue2)).spr_u2584__u222B_();
               byte[] recoveredValue18 = recoveredValue17;
               recoveredValue105 = (com.spire.presentation.packages.spryqo)(recoveredValue6);
recoveredValue106 = (com.spire.presentation.packages.sprugp)(recoveredValue10);
recoveredValue107 = (int)(recoveredValue14);
recoveredValue108 = (byte[])(recoveredValue18);
               break tryExitrecoveredValue3;
            } else {
               int recoveredValue20 = recoveredValue14;
               com.spire.presentation.packages.sprgmp recoveredValue21 = com.spire.presentation.packages.sprmbp.spr_u2102__u251E_((com.spire.presentation.packages.sprugp)(recoveredValue10), (int)(recoveredValue14));
               com.spire.presentation.packages.sprgmp recoveredValue22 = recoveredValue21;
               int recoveredValue23 = recoveredValue14 + (1);
               int recoveredValue24 = ((com.spire.presentation.packages.sprgmp)(recoveredValue21)).spr_u2031__u2013_();
               if (recoveredValue24 <= 0) {
                  byte recoveredValue25 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2521__u2525_((int)(recoveredValue20));
                  byte recoveredValue26 = recoveredValue25;
                  if (recoveredValue20 < 2) {
                     if (recoveredValue20 < 4) {
                        if (recoveredValue20 < 6) {
                           com.spire.presentation.packages.sprrep recoveredValue27 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2509__u251E_();
                           int recoveredValue28 = (recoveredValue26 & 255);
                           ((com.spire.presentation.packages.sprrep)(recoveredValue27)).spr_u257F__u2526_((int)(recoveredValue28));
                           int recoveredValue29 = (int)(recoveredValue23);
                           recoveredValue14 = recoveredValue29;
                           continue looprecoveredValue15;
                        } else {
                           int recoveredValue30 = (recoveredValue20 - 6);
                           byte recoveredValue31 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2521__u2525_((int)(recoveredValue30));
                           if (recoveredValue26 != recoveredValue31) {
                              com.spire.presentation.packages.sprrep recoveredValue32 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2509__u251E_();
                              int recoveredValue33 = (recoveredValue26 & 255);
                              ((com.spire.presentation.packages.sprrep)(recoveredValue32)).spr_u257F__u2526_((int)(recoveredValue33));
                              int recoveredValue34 = (int)(recoveredValue23);
                              recoveredValue14 = recoveredValue34;
                              continue looprecoveredValue15;
                           } else {
                              com.spire.presentation.packages.sprrep recoveredValue35 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2509__u251E_();
                              int recoveredValue36 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2020__u251E_();
                              ((com.spire.presentation.packages.sprrep)(recoveredValue35)).spr_u257F__u2526_((int)(recoveredValue36));
                              int recoveredValue37 = (int)(recoveredValue23);
                              recoveredValue14 = recoveredValue37;
                              continue looprecoveredValue15;
                           }
                        }
                     } else {
                        int recoveredValue38 = (recoveredValue20 - 4);
                        byte recoveredValue39 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2521__u2525_((int)(recoveredValue38));
                        if (recoveredValue26 != recoveredValue39) {
                           if (recoveredValue20 < 6) {
                              com.spire.presentation.packages.sprrep recoveredValue40 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2509__u251E_();
                              int recoveredValue41 = (recoveredValue26 & 255);
                              ((com.spire.presentation.packages.sprrep)(recoveredValue40)).spr_u257F__u2526_((int)(recoveredValue41));
                              int recoveredValue42 = (int)(recoveredValue23);
                              recoveredValue14 = recoveredValue42;
                              continue looprecoveredValue15;
                           } else {
                              int recoveredValue43 = (recoveredValue20 - 6);
                              byte recoveredValue44 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2521__u2525_((int)(recoveredValue43));
                              if (recoveredValue26 != recoveredValue44) {
                                 com.spire.presentation.packages.sprrep recoveredValue45 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2509__u251E_();
                                 int recoveredValue46 = (recoveredValue26 & 255);
                                 ((com.spire.presentation.packages.sprrep)(recoveredValue45)).spr_u257F__u2526_((int)(recoveredValue46));
                                 int recoveredValue47 = (int)(recoveredValue23);
                                 recoveredValue14 = recoveredValue47;
                                 continue looprecoveredValue15;
                              } else {
                                 com.spire.presentation.packages.sprrep recoveredValue48 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2509__u251E_();
                                 int recoveredValue49 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2020__u251E_();
                                 ((com.spire.presentation.packages.sprrep)(recoveredValue48)).spr_u257F__u2526_((int)(recoveredValue49));
                                 int recoveredValue50 = (int)(recoveredValue23);
                                 recoveredValue14 = recoveredValue50;
                                 continue looprecoveredValue15;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprrep recoveredValue51 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2509__u251E_();
                           int recoveredValue52 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u258E__u2525_();
                           ((com.spire.presentation.packages.sprrep)(recoveredValue51)).spr_u257F__u2526_((int)(recoveredValue52));
                           int recoveredValue53 = (int)(recoveredValue23);
                           recoveredValue14 = recoveredValue53;
                           continue looprecoveredValue15;
                        }
                     }
                  } else {
                     int recoveredValue54 = (recoveredValue20 - 2);
                     byte recoveredValue55 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2521__u2525_((int)(recoveredValue54));
                     if (recoveredValue26 != recoveredValue55) {
                        if (recoveredValue20 < 4) {
                           if (recoveredValue20 < 6) {
                              com.spire.presentation.packages.sprrep recoveredValue56 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2509__u251E_();
                              int recoveredValue57 = (recoveredValue26 & 255);
                              ((com.spire.presentation.packages.sprrep)(recoveredValue56)).spr_u257F__u2526_((int)(recoveredValue57));
                              int recoveredValue58 = (int)(recoveredValue23);
                              recoveredValue14 = recoveredValue58;
                              continue looprecoveredValue15;
                           } else {
                              int recoveredValue59 = (recoveredValue20 - 6);
                              byte recoveredValue60 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2521__u2525_((int)(recoveredValue59));
                              if (recoveredValue26 != recoveredValue60) {
                                 com.spire.presentation.packages.sprrep recoveredValue61 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2509__u251E_();
                                 int recoveredValue62 = (recoveredValue26 & 255);
                                 ((com.spire.presentation.packages.sprrep)(recoveredValue61)).spr_u257F__u2526_((int)(recoveredValue62));
                                 int recoveredValue63 = (int)(recoveredValue23);
                                 recoveredValue14 = recoveredValue63;
                                 continue looprecoveredValue15;
                              } else {
                                 com.spire.presentation.packages.sprrep recoveredValue64 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2509__u251E_();
                                 int recoveredValue65 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2020__u251E_();
                                 ((com.spire.presentation.packages.sprrep)(recoveredValue64)).spr_u257F__u2526_((int)(recoveredValue65));
                                 int recoveredValue66 = (int)(recoveredValue23);
                                 recoveredValue14 = recoveredValue66;
                                 continue looprecoveredValue15;
                              }
                           }
                        } else {
                           int recoveredValue67 = (recoveredValue20 - 4);
                           byte recoveredValue68 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2521__u2525_((int)(recoveredValue67));
                           if (recoveredValue26 != recoveredValue68) {
                              if (recoveredValue20 < 6) {
                                 com.spire.presentation.packages.sprrep recoveredValue69 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2509__u251E_();
                                 int recoveredValue70 = (recoveredValue26 & 255);
                                 ((com.spire.presentation.packages.sprrep)(recoveredValue69)).spr_u257F__u2526_((int)(recoveredValue70));
                                 int recoveredValue71 = (int)(recoveredValue23);
                                 recoveredValue14 = recoveredValue71;
                                 continue looprecoveredValue15;
                              } else {
                                 int recoveredValue72 = (recoveredValue20 - 6);
                                 byte recoveredValue73 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2521__u2525_((int)(recoveredValue72));
                                 if (recoveredValue26 != recoveredValue73) {
                                    com.spire.presentation.packages.sprrep recoveredValue74 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2509__u251E_();
                                    int recoveredValue75 = (recoveredValue26 & 255);
                                    ((com.spire.presentation.packages.sprrep)(recoveredValue74)).spr_u257F__u2526_((int)(recoveredValue75));
                                    int recoveredValue76 = (int)(recoveredValue23);
                                    recoveredValue14 = recoveredValue76;
                                    continue looprecoveredValue15;
                                 } else {
                                    com.spire.presentation.packages.sprrep recoveredValue77 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2509__u251E_();
                                    int recoveredValue78 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2020__u251E_();
                                    ((com.spire.presentation.packages.sprrep)(recoveredValue77)).spr_u257F__u2526_((int)(recoveredValue78));
                                    int recoveredValue79 = (int)(recoveredValue23);
                                    recoveredValue14 = recoveredValue79;
                                    continue looprecoveredValue15;
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprrep recoveredValue80 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2509__u251E_();
                              int recoveredValue81 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u258E__u2525_();
                              ((com.spire.presentation.packages.sprrep)(recoveredValue80)).spr_u257F__u2526_((int)(recoveredValue81));
                              int recoveredValue82 = (int)(recoveredValue23);
                              recoveredValue14 = recoveredValue82;
                              continue looprecoveredValue15;
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprrep recoveredValue83 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2509__u251E_();
                        int recoveredValue84 = ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2540__u2525_();
                        ((com.spire.presentation.packages.sprrep)(recoveredValue83)).spr_u257F__u2526_((int)(recoveredValue84));
                        int recoveredValue85 = (int)(recoveredValue23);
                        recoveredValue14 = recoveredValue85;
                        continue looprecoveredValue15;
                     }
                  }
               } else {
                  int recoveredValue86 = ((com.spire.presentation.packages.sprgmp)(recoveredValue22)).spr_u215A__u2525_();
                  int recoveredValue87 = com.spire.presentation.packages.sprmbp.spr_u253C__u2525_((int)(recoveredValue86));
                  int recoveredValue88 = recoveredValue87;
                  int recoveredValue89 = ((com.spire.presentation.packages.sprgmp)(recoveredValue22)).spr_u2031__u2013_();
                  int recoveredValue90 = ((com.spire.presentation.packages.sprgmp)(recoveredValue22)).spr_u215A__u2525_();
                  com.spire.presentation.packages.sprmbp.spr_u2326__u2525_((com.spire.presentation.packages.sprugp)(recoveredValue10), (int)(recoveredValue89), (int)(recoveredValue90), (int)(recoveredValue88));
                  int recoveredValue91 = ((com.spire.presentation.packages.sprgmp)(recoveredValue22)).spr_u215A__u2525_();
                  com.spire.presentation.packages.sprmbp.spr_u2516__u2525_((com.spire.presentation.packages.sprugp)(recoveredValue10), (int)(recoveredValue91), (int)(recoveredValue88));
                  int recoveredValue92 = 1;
                  int recoveredValue93 = (int)(recoveredValue23);
                  int recoveredValue94 = (int)(recoveredValue92);
                  int recoveredValue95 = (int)(1);
                  looprecoveredValue96: while (true) {
                     int recoveredValue97 = ((com.spire.presentation.packages.sprgmp)(recoveredValue22)).spr_u2031__u2013_();
                     if (recoveredValue95 >= recoveredValue97) {
                        int recoveredValue98 = (int)(recoveredValue93);
                        recoveredValue14 = recoveredValue98;
                        continue looprecoveredValue15;
                     } else {
                        ((com.spire.presentation.packages.sprugp)(recoveredValue10)).spr_u2446__u251E_((int)(recoveredValue93));
                        int recoveredValue99 = recoveredValue94 + (1);
                        int recoveredValue100 = recoveredValue93 + (1);
                        int recoveredValue101 = (int)(recoveredValue100);
                        int recoveredValue102 = (int)(recoveredValue99);
                        int recoveredValue103 = (int)(recoveredValue99);
                        recoveredValue93 = recoveredValue101;
                        recoveredValue94 = recoveredValue102;
                        recoveredValue95 = recoveredValue103;
                        continue looprecoveredValue96;
                     }
                  }
               }
            }
         }
      } catch (java.lang.Throwable recoveredValue104) {
         if (recoveredValue2 == null) {
            throw recoveredValue104;
         } else {
            ((com.spire.presentation.packages.sprpdja)(recoveredValue2)).spr_u222C__uFEFF__u2014_();
            throw recoveredValue104;
         }
      }
      }
      if (recoveredValue2 == null) {
         return (byte[])(recoveredValue108);
      } else {
         ((com.spire.presentation.packages.sprpdja)(recoveredValue2)).spr_u222C__uFEFF__u2014_();
         return (byte[])(recoveredValue108);
      }
   }

   private static com.spire.presentation.packages.sprgmp spr_u2102__u251E_(com.spire.presentation.packages.sprugp arg0, int arg1) {
      com.spire.presentation.packages.sprgmp recoveredValue0 = com.spire.presentation.packages.sprmbp.spr_u233C__u2525_((com.spire.presentation.packages.sprugp)(arg0), (int)(arg1));
      com.spire.presentation.packages.sprgmp recoveredValue1 = recoveredValue0;
      int recoveredValue2 = arg1;
      ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2446__u251E_((int)(arg1));
      int recoveredValue3 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2595__u2525_();
      int recoveredValue4 = arg1 + (1);
      if (recoveredValue3 <= 0) {
         return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
      } else {
         com.spire.presentation.packages.sprgmp recoveredValue5 = com.spire.presentation.packages.sprmbp.spr_u233C__u2525_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue4));
         com.spire.presentation.packages.sprgmp recoveredValue6 = recoveredValue5;
         byte recoveredValue7 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue2));
         int recoveredValue8 = (recoveredValue7 & 255);
         int recoveredValue9 = recoveredValue8;
         com.spire.presentation.packages.sprrep recoveredValue10 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
         int recoveredValue11 = ((com.spire.presentation.packages.sprrep)(recoveredValue10)).spr_u2242__u2526_((int)(recoveredValue9));
         int recoveredValue12 = recoveredValue11;
         int recoveredValue13 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
         int recoveredValue14 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2595__u2525_();
         if (recoveredValue13 < recoveredValue14) {
            int recoveredValue15 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
            if (recoveredValue15 <= 3) {
               int recoveredValue16 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
               if (recoveredValue16 != 2) {
                  return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
               } else {
                  if (recoveredValue2 < 2) {
                     if (recoveredValue2 < 1) {
                        return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                     } else {
                        int recoveredValue17 = (recoveredValue2 + 1);
                        int recoveredValue18 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                        if (recoveredValue17 >= recoveredValue18) {
                           return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                        } else {
                           int recoveredValue19 = (recoveredValue2 + 1);
                           byte recoveredValue20 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue19));
                           int recoveredValue21 = (recoveredValue2 - 1);
                           byte recoveredValue22 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue21));
                           if (recoveredValue20 != recoveredValue22) {
                              return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                           } else {
                              com.spire.presentation.packages.sprrep recoveredValue23 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                              int recoveredValue24 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                              int recoveredValue25 = ((com.spire.presentation.packages.sprrep)(recoveredValue23)).spr_u2242__u2526_((int)(recoveredValue24));
                              int recoveredValue26 = recoveredValue25;
                              int recoveredValue27 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                              int recoveredValue28 = (recoveredValue27 * 2);
                              int recoveredValue29 = (recoveredValue12 + recoveredValue26);
                              if (recoveredValue28 <= recoveredValue29) {
                                 return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                              } else {
                                 ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                 return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                              }
                           }
                        }
                     }
                  } else {
                     byte recoveredValue30 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue2));
                     int recoveredValue31 = (recoveredValue2 - 2);
                     byte recoveredValue32 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue31));
                     if (recoveredValue30 != recoveredValue32) {
                        if (recoveredValue2 < 1) {
                           return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                        } else {
                           int recoveredValue33 = (recoveredValue2 + 1);
                           int recoveredValue34 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                           if (recoveredValue33 >= recoveredValue34) {
                              return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                           } else {
                              int recoveredValue35 = (recoveredValue2 + 1);
                              byte recoveredValue36 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue35));
                              int recoveredValue37 = (recoveredValue2 - 1);
                              byte recoveredValue38 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue37));
                              if (recoveredValue36 != recoveredValue38) {
                                 return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                              } else {
                                 com.spire.presentation.packages.sprrep recoveredValue39 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                 int recoveredValue40 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                 int recoveredValue41 = ((com.spire.presentation.packages.sprrep)(recoveredValue39)).spr_u2242__u2526_((int)(recoveredValue40));
                                 int recoveredValue42 = recoveredValue41;
                                 int recoveredValue43 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                 int recoveredValue44 = (recoveredValue43 * 2);
                                 int recoveredValue45 = (recoveredValue12 + recoveredValue42);
                                 if (recoveredValue44 <= recoveredValue45) {
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 } else {
                                    ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 }
                              }
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprrep recoveredValue46 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                        int recoveredValue47 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                        int recoveredValue48 = ((com.spire.presentation.packages.sprrep)(recoveredValue46)).spr_u2242__u2526_((int)(recoveredValue47));
                        int recoveredValue49 = recoveredValue48;
                        int recoveredValue50 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                        int recoveredValue51 = (recoveredValue50 * 2);
                        com.spire.presentation.packages.sprrep recoveredValue52 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                        int recoveredValue53 = (recoveredValue2 + 1);
                        byte recoveredValue54 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue53));
                        int recoveredValue55 = (recoveredValue54 & 255);
                        int recoveredValue56 = ((com.spire.presentation.packages.sprrep)(recoveredValue52)).spr_u2242__u2526_((int)(recoveredValue55));
                        int recoveredValue57 = (recoveredValue49 + recoveredValue56);
                        if (!(recoveredValue51 <= recoveredValue57)) {
                           ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                           return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                        }
                        return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                     }
                  }
               }
            } else {
               int recoveredValue58 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
               int recoveredValue59 = (recoveredValue2 + recoveredValue58);
               com.spire.presentation.packages.sprgmp recoveredValue60 = com.spire.presentation.packages.sprmbp.spr_u233C__u2525_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue59));
               com.spire.presentation.packages.sprgmp recoveredValue61 = recoveredValue60;
               int recoveredValue62 = ((com.spire.presentation.packages.sprgmp)(recoveredValue60)).spr_u2031__u2013_();
               if (recoveredValue62 < 2) {
                  int recoveredValue63 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                  if (recoveredValue63 != 2) {
                     return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                  } else {
                     if (recoveredValue2 < 2) {
                        if (recoveredValue2 < 1) {
                           return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                        } else {
                           int recoveredValue64 = (recoveredValue2 + 1);
                           int recoveredValue65 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                           if (recoveredValue64 >= recoveredValue65) {
                              return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                           } else {
                              int recoveredValue66 = (recoveredValue2 + 1);
                              byte recoveredValue67 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue66));
                              int recoveredValue68 = (recoveredValue2 - 1);
                              byte recoveredValue69 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue68));
                              if (recoveredValue67 != recoveredValue69) {
                                 return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                              } else {
                                 com.spire.presentation.packages.sprrep recoveredValue70 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                 int recoveredValue71 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                 int recoveredValue72 = ((com.spire.presentation.packages.sprrep)(recoveredValue70)).spr_u2242__u2526_((int)(recoveredValue71));
                                 int recoveredValue73 = recoveredValue72;
                                 int recoveredValue74 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                 int recoveredValue75 = (recoveredValue74 * 2);
                                 int recoveredValue76 = (recoveredValue12 + recoveredValue73);
                                 if (recoveredValue75 <= recoveredValue76) {
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 } else {
                                    ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 }
                              }
                           }
                        }
                     } else {
                        byte recoveredValue77 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue2));
                        int recoveredValue78 = (recoveredValue2 - 2);
                        byte recoveredValue79 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue78));
                        if (recoveredValue77 != recoveredValue79) {
                           if (recoveredValue2 < 1) {
                              return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                           } else {
                              int recoveredValue80 = (recoveredValue2 + 1);
                              int recoveredValue81 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                              if (recoveredValue80 >= recoveredValue81) {
                                 return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                              } else {
                                 int recoveredValue82 = (recoveredValue2 + 1);
                                 byte recoveredValue83 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue82));
                                 int recoveredValue84 = (recoveredValue2 - 1);
                                 byte recoveredValue85 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue84));
                                 if (recoveredValue83 != recoveredValue85) {
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 } else {
                                    com.spire.presentation.packages.sprrep recoveredValue86 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                    int recoveredValue87 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                    int recoveredValue88 = ((com.spire.presentation.packages.sprrep)(recoveredValue86)).spr_u2242__u2526_((int)(recoveredValue87));
                                    int recoveredValue89 = recoveredValue88;
                                    int recoveredValue90 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                    int recoveredValue91 = (recoveredValue90 * 2);
                                    int recoveredValue92 = (recoveredValue12 + recoveredValue89);
                                    if (recoveredValue91 <= recoveredValue92) {
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    } else {
                                       ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    }
                                 }
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprrep recoveredValue93 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                           int recoveredValue94 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                           int recoveredValue95 = ((com.spire.presentation.packages.sprrep)(recoveredValue93)).spr_u2242__u2526_((int)(recoveredValue94));
                           int recoveredValue96 = recoveredValue95;
                           int recoveredValue97 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                           int recoveredValue98 = (recoveredValue97 * 2);
                           com.spire.presentation.packages.sprrep recoveredValue99 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                           int recoveredValue100 = (recoveredValue2 + 1);
                           byte recoveredValue101 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue100));
                           int recoveredValue102 = (recoveredValue101 & 255);
                           int recoveredValue103 = ((com.spire.presentation.packages.sprrep)(recoveredValue99)).spr_u2242__u2526_((int)(recoveredValue102));
                           int recoveredValue104 = (recoveredValue96 + recoveredValue103);
                           if (!(recoveredValue98 <= recoveredValue104)) {
                              ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                              return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                           }
                           return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                        }
                     }
                  }
               } else {
                  int recoveredValue105 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                  int recoveredValue106 = (recoveredValue2 + recoveredValue105);
                  int recoveredValue107 = (recoveredValue106 - 1);
                  com.spire.presentation.packages.sprgmp recoveredValue108 = com.spire.presentation.packages.sprmbp.spr_u233C__u2525_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue107));
                  com.spire.presentation.packages.sprgmp recoveredValue109 = recoveredValue108;
                  int recoveredValue110 = ((com.spire.presentation.packages.sprgmp)(recoveredValue108)).spr_u2031__u2013_();
                  int recoveredValue111 = ((com.spire.presentation.packages.sprgmp)(recoveredValue61)).spr_u2031__u2013_();
                  if (recoveredValue110 <= recoveredValue111) {
                     int recoveredValue112 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                     if (recoveredValue112 != 2) {
                        return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                     } else {
                        if (recoveredValue2 < 2) {
                           if (recoveredValue2 < 1) {
                              return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                           } else {
                              int recoveredValue113 = (recoveredValue2 + 1);
                              int recoveredValue114 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                              if (recoveredValue113 >= recoveredValue114) {
                                 return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                              } else {
                                 int recoveredValue115 = (recoveredValue2 + 1);
                                 byte recoveredValue116 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue115));
                                 int recoveredValue117 = (recoveredValue2 - 1);
                                 byte recoveredValue118 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue117));
                                 if (recoveredValue116 != recoveredValue118) {
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 } else {
                                    com.spire.presentation.packages.sprrep recoveredValue119 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                    int recoveredValue120 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                    int recoveredValue121 = ((com.spire.presentation.packages.sprrep)(recoveredValue119)).spr_u2242__u2526_((int)(recoveredValue120));
                                    int recoveredValue122 = recoveredValue121;
                                    int recoveredValue123 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                    int recoveredValue124 = (recoveredValue123 * 2);
                                    int recoveredValue125 = (recoveredValue12 + recoveredValue122);
                                    if (recoveredValue124 <= recoveredValue125) {
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    } else {
                                       ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    }
                                 }
                              }
                           }
                        } else {
                           byte recoveredValue126 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue2));
                           int recoveredValue127 = (recoveredValue2 - 2);
                           byte recoveredValue128 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue127));
                           if (recoveredValue126 != recoveredValue128) {
                              if (recoveredValue2 < 1) {
                                 return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                              } else {
                                 int recoveredValue129 = (recoveredValue2 + 1);
                                 int recoveredValue130 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                                 if (recoveredValue129 >= recoveredValue130) {
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 } else {
                                    int recoveredValue131 = (recoveredValue2 + 1);
                                    byte recoveredValue132 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue131));
                                    int recoveredValue133 = (recoveredValue2 - 1);
                                    byte recoveredValue134 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue133));
                                    if (recoveredValue132 != recoveredValue134) {
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    } else {
                                       com.spire.presentation.packages.sprrep recoveredValue135 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                       int recoveredValue136 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                       int recoveredValue137 = ((com.spire.presentation.packages.sprrep)(recoveredValue135)).spr_u2242__u2526_((int)(recoveredValue136));
                                       int recoveredValue138 = recoveredValue137;
                                       int recoveredValue139 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                       int recoveredValue140 = (recoveredValue139 * 2);
                                       int recoveredValue141 = (recoveredValue12 + recoveredValue138);
                                       if (recoveredValue140 <= recoveredValue141) {
                                          return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                       } else {
                                          ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                          return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                       }
                                    }
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprrep recoveredValue142 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                              int recoveredValue143 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                              int recoveredValue144 = ((com.spire.presentation.packages.sprrep)(recoveredValue142)).spr_u2242__u2526_((int)(recoveredValue143));
                              int recoveredValue145 = recoveredValue144;
                              int recoveredValue146 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                              int recoveredValue147 = (recoveredValue146 * 2);
                              com.spire.presentation.packages.sprrep recoveredValue148 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                              int recoveredValue149 = (recoveredValue2 + 1);
                              byte recoveredValue150 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue149));
                              int recoveredValue151 = (recoveredValue150 & 255);
                              int recoveredValue152 = ((com.spire.presentation.packages.sprrep)(recoveredValue148)).spr_u2242__u2526_((int)(recoveredValue151));
                              int recoveredValue153 = (recoveredValue145 + recoveredValue152);
                              if (!(recoveredValue147 <= recoveredValue153)) {
                                 ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                 return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                              }
                              return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                           }
                        }
                     }
                  } else {
                     int recoveredValue154 = ((com.spire.presentation.packages.sprgmp)(recoveredValue109)).spr_u250A__u2525_();
                     int recoveredValue155 = ((com.spire.presentation.packages.sprgmp)(recoveredValue61)).spr_u250A__u2525_();
                     if (recoveredValue154 >= recoveredValue155) {
                        int recoveredValue156 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                        if (recoveredValue156 != 2) {
                           return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                        } else {
                           if (recoveredValue2 < 2) {
                              if (recoveredValue2 < 1) {
                                 return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                              } else {
                                 int recoveredValue157 = (recoveredValue2 + 1);
                                 int recoveredValue158 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                                 if (recoveredValue157 >= recoveredValue158) {
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 } else {
                                    int recoveredValue159 = (recoveredValue2 + 1);
                                    byte recoveredValue160 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue159));
                                    int recoveredValue161 = (recoveredValue2 - 1);
                                    byte recoveredValue162 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue161));
                                    if (recoveredValue160 != recoveredValue162) {
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    } else {
                                       com.spire.presentation.packages.sprrep recoveredValue163 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                       int recoveredValue164 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                       int recoveredValue165 = ((com.spire.presentation.packages.sprrep)(recoveredValue163)).spr_u2242__u2526_((int)(recoveredValue164));
                                       int recoveredValue166 = recoveredValue165;
                                       int recoveredValue167 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                       int recoveredValue168 = (recoveredValue167 * 2);
                                       int recoveredValue169 = (recoveredValue12 + recoveredValue166);
                                       if (recoveredValue168 <= recoveredValue169) {
                                          return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                       } else {
                                          ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                          return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                       }
                                    }
                                 }
                              }
                           } else {
                              byte recoveredValue170 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue2));
                              int recoveredValue171 = (recoveredValue2 - 2);
                              byte recoveredValue172 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue171));
                              if (recoveredValue170 != recoveredValue172) {
                                 if (recoveredValue2 < 1) {
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 } else {
                                    int recoveredValue173 = (recoveredValue2 + 1);
                                    int recoveredValue174 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                                    if (recoveredValue173 >= recoveredValue174) {
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    } else {
                                       int recoveredValue175 = (recoveredValue2 + 1);
                                       byte recoveredValue176 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue175));
                                       int recoveredValue177 = (recoveredValue2 - 1);
                                       byte recoveredValue178 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue177));
                                       if (recoveredValue176 != recoveredValue178) {
                                          return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                       } else {
                                          com.spire.presentation.packages.sprrep recoveredValue179 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                          int recoveredValue180 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                          int recoveredValue181 = ((com.spire.presentation.packages.sprrep)(recoveredValue179)).spr_u2242__u2526_((int)(recoveredValue180));
                                          int recoveredValue182 = recoveredValue181;
                                          int recoveredValue183 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                          int recoveredValue184 = (recoveredValue183 * 2);
                                          int recoveredValue185 = (recoveredValue12 + recoveredValue182);
                                          if (recoveredValue184 <= recoveredValue185) {
                                             return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                          } else {
                                             ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                             return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sprrep recoveredValue186 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                 int recoveredValue187 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                 int recoveredValue188 = ((com.spire.presentation.packages.sprrep)(recoveredValue186)).spr_u2242__u2526_((int)(recoveredValue187));
                                 int recoveredValue189 = recoveredValue188;
                                 int recoveredValue190 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                 int recoveredValue191 = (recoveredValue190 * 2);
                                 com.spire.presentation.packages.sprrep recoveredValue192 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                 int recoveredValue193 = (recoveredValue2 + 1);
                                 byte recoveredValue194 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue193));
                                 int recoveredValue195 = (recoveredValue194 & 255);
                                 int recoveredValue196 = ((com.spire.presentation.packages.sprrep)(recoveredValue192)).spr_u2242__u2526_((int)(recoveredValue195));
                                 int recoveredValue197 = (recoveredValue189 + recoveredValue196);
                                 if (!(recoveredValue191 <= recoveredValue197)) {
                                    ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 }
                                 return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                              }
                           }
                        }
                     } else {
                        int recoveredValue198 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215A__u2525_();
                        int recoveredValue199 = (recoveredValue198 + 1);
                        int recoveredValue200 = com.spire.presentation.packages.sprmbp.spr_u253C__u2525_((int)(recoveredValue199));
                        int recoveredValue201 = recoveredValue200;
                        int recoveredValue202 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                        int recoveredValue203 = (recoveredValue202 - 1);
                        int recoveredValue204 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215A__u2525_();
                        int recoveredValue205 = (recoveredValue204 + 1);
                        int recoveredValue206 = com.spire.presentation.packages.sprmbp.spr_u2022__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue203), (int)(recoveredValue205), (int)(recoveredValue201));
                        int recoveredValue207 = recoveredValue206;
                        int recoveredValue208 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215A__u2525_();
                        int recoveredValue209 = (recoveredValue208 + 1);
                        int recoveredValue210 = com.spire.presentation.packages.sprmbp.spr_u203C__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue209), (int)(recoveredValue201));
                        int recoveredValue211 = recoveredValue210;
                        int recoveredValue212 = (recoveredValue207 + recoveredValue211);
                        int recoveredValue213 = recoveredValue212;
                        int recoveredValue214 = ((com.spire.presentation.packages.sprgmp)(recoveredValue109)).spr_u250A__u2525_();
                        int recoveredValue215 = ((com.spire.presentation.packages.sprgmp)(recoveredValue109)).spr_u2031__u2013_();
                        int recoveredValue216 = (recoveredValue214 * recoveredValue215);
                        int recoveredValue217 = (recoveredValue212 + recoveredValue216);
                        int recoveredValue218 = recoveredValue217;
                        int recoveredValue219 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                        int recoveredValue220 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                        int recoveredValue221 = (recoveredValue219 * recoveredValue220);
                        int recoveredValue222 = recoveredValue221;
                        int recoveredValue223 = ((com.spire.presentation.packages.sprgmp)(recoveredValue61)).spr_u250A__u2525_();
                        int recoveredValue224 = ((com.spire.presentation.packages.sprgmp)(recoveredValue61)).spr_u2031__u2013_();
                        int recoveredValue225 = (recoveredValue223 * recoveredValue224);
                        int recoveredValue226 = (recoveredValue221 + recoveredValue225);
                        int recoveredValue227 = recoveredValue226;
                        int recoveredValue228 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                        int recoveredValue229 = ((com.spire.presentation.packages.sprgmp)(recoveredValue61)).spr_u2031__u2013_();
                        int recoveredValue230 = (recoveredValue228 + recoveredValue229);
                        int recoveredValue231 = (recoveredValue226 / recoveredValue230);
                        int recoveredValue232 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                        int recoveredValue233 = (recoveredValue232 - 1);
                        int recoveredValue234 = ((com.spire.presentation.packages.sprgmp)(recoveredValue109)).spr_u2031__u2013_();
                        int recoveredValue235 = (recoveredValue233 + recoveredValue234);
                        int recoveredValue236 = (recoveredValue218 / recoveredValue235);
                        if (recoveredValue231 <= recoveredValue236) {
                           int recoveredValue237 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                           if (recoveredValue237 != 2) {
                              return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                           } else {
                              if (recoveredValue2 < 2) {
                                 if (recoveredValue2 < 1) {
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 } else {
                                    int recoveredValue238 = (recoveredValue2 + 1);
                                    int recoveredValue239 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                                    if (recoveredValue238 >= recoveredValue239) {
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    } else {
                                       int recoveredValue240 = (recoveredValue2 + 1);
                                       byte recoveredValue241 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue240));
                                       int recoveredValue242 = (recoveredValue2 - 1);
                                       byte recoveredValue243 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue242));
                                       if (recoveredValue241 != recoveredValue243) {
                                          return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                       } else {
                                          com.spire.presentation.packages.sprrep recoveredValue244 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                          int recoveredValue245 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                          int recoveredValue246 = ((com.spire.presentation.packages.sprrep)(recoveredValue244)).spr_u2242__u2526_((int)(recoveredValue245));
                                          int recoveredValue247 = recoveredValue246;
                                          int recoveredValue248 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                          int recoveredValue249 = (recoveredValue248 * 2);
                                          int recoveredValue250 = (recoveredValue12 + recoveredValue247);
                                          if (recoveredValue249 <= recoveredValue250) {
                                             return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                          } else {
                                             ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                             return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 byte recoveredValue251 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue2));
                                 int recoveredValue252 = (recoveredValue2 - 2);
                                 byte recoveredValue253 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue252));
                                 if (recoveredValue251 != recoveredValue253) {
                                    if (recoveredValue2 < 1) {
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    } else {
                                       int recoveredValue254 = (recoveredValue2 + 1);
                                       int recoveredValue255 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                                       if (recoveredValue254 >= recoveredValue255) {
                                          return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                       } else {
                                          int recoveredValue256 = (recoveredValue2 + 1);
                                          byte recoveredValue257 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue256));
                                          int recoveredValue258 = (recoveredValue2 - 1);
                                          byte recoveredValue259 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue258));
                                          if (recoveredValue257 != recoveredValue259) {
                                             return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                          } else {
                                             com.spire.presentation.packages.sprrep recoveredValue260 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                             int recoveredValue261 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                             int recoveredValue262 = ((com.spire.presentation.packages.sprrep)(recoveredValue260)).spr_u2242__u2526_((int)(recoveredValue261));
                                             int recoveredValue263 = recoveredValue262;
                                             int recoveredValue264 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                             int recoveredValue265 = (recoveredValue264 * 2);
                                             int recoveredValue266 = (recoveredValue12 + recoveredValue263);
                                             if (recoveredValue265 <= recoveredValue266) {
                                                return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                             } else {
                                                ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                                return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprrep recoveredValue267 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                    int recoveredValue268 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                    int recoveredValue269 = ((com.spire.presentation.packages.sprrep)(recoveredValue267)).spr_u2242__u2526_((int)(recoveredValue268));
                                    int recoveredValue270 = recoveredValue269;
                                    int recoveredValue271 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                    int recoveredValue272 = (recoveredValue271 * 2);
                                    com.spire.presentation.packages.sprrep recoveredValue273 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                    int recoveredValue274 = (recoveredValue2 + 1);
                                    byte recoveredValue275 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue274));
                                    int recoveredValue276 = (recoveredValue275 & 255);
                                    int recoveredValue277 = ((com.spire.presentation.packages.sprrep)(recoveredValue273)).spr_u2242__u2526_((int)(recoveredValue276));
                                    int recoveredValue278 = (recoveredValue270 + recoveredValue277);
                                    if (!(recoveredValue272 <= recoveredValue278)) {
                                       ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    }
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 }
                              }
                           }
                        } else {
                           int recoveredValue279 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                           int recoveredValue280 = (recoveredValue279 - 1);
                           ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(recoveredValue280));
                           int recoveredValue281 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215A__u2525_();
                           int recoveredValue282 = (recoveredValue281 + 1);
                           ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2525__u251E_((int)(recoveredValue282));
                           int recoveredValue283 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                           if (recoveredValue283 != 2) {
                              return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                           } else {
                              if (recoveredValue2 < 2) {
                                 if (recoveredValue2 < 1) {
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 } else {
                                    int recoveredValue284 = (recoveredValue2 + 1);
                                    int recoveredValue285 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                                    if (recoveredValue284 >= recoveredValue285) {
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    } else {
                                       int recoveredValue286 = (recoveredValue2 + 1);
                                       byte recoveredValue287 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue286));
                                       int recoveredValue288 = (recoveredValue2 - 1);
                                       byte recoveredValue289 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue288));
                                       if (recoveredValue287 != recoveredValue289) {
                                          return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                       } else {
                                          com.spire.presentation.packages.sprrep recoveredValue290 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                          int recoveredValue291 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                          int recoveredValue292 = ((com.spire.presentation.packages.sprrep)(recoveredValue290)).spr_u2242__u2526_((int)(recoveredValue291));
                                          int recoveredValue293 = recoveredValue292;
                                          int recoveredValue294 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                          int recoveredValue295 = (recoveredValue294 * 2);
                                          int recoveredValue296 = (recoveredValue12 + recoveredValue293);
                                          if (recoveredValue295 <= recoveredValue296) {
                                             return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                          } else {
                                             ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                             return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 byte recoveredValue297 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue2));
                                 int recoveredValue298 = (recoveredValue2 - 2);
                                 byte recoveredValue299 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue298));
                                 if (recoveredValue297 != recoveredValue299) {
                                    if (recoveredValue2 < 1) {
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    } else {
                                       int recoveredValue300 = (recoveredValue2 + 1);
                                       int recoveredValue301 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                                       if (recoveredValue300 >= recoveredValue301) {
                                          return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                       } else {
                                          int recoveredValue302 = (recoveredValue2 + 1);
                                          byte recoveredValue303 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue302));
                                          int recoveredValue304 = (recoveredValue2 - 1);
                                          byte recoveredValue305 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue304));
                                          if (recoveredValue303 != recoveredValue305) {
                                             return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                          } else {
                                             com.spire.presentation.packages.sprrep recoveredValue306 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                             int recoveredValue307 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                             int recoveredValue308 = ((com.spire.presentation.packages.sprrep)(recoveredValue306)).spr_u2242__u2526_((int)(recoveredValue307));
                                             int recoveredValue309 = recoveredValue308;
                                             int recoveredValue310 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                             int recoveredValue311 = (recoveredValue310 * 2);
                                             int recoveredValue312 = (recoveredValue12 + recoveredValue309);
                                             if (recoveredValue311 <= recoveredValue312) {
                                                return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                             } else {
                                                ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                                return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprrep recoveredValue313 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                    int recoveredValue314 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                    int recoveredValue315 = ((com.spire.presentation.packages.sprrep)(recoveredValue313)).spr_u2242__u2526_((int)(recoveredValue314));
                                    int recoveredValue316 = recoveredValue315;
                                    int recoveredValue317 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                    int recoveredValue318 = (recoveredValue317 * 2);
                                    com.spire.presentation.packages.sprrep recoveredValue319 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                    int recoveredValue320 = (recoveredValue2 + 1);
                                    byte recoveredValue321 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue320));
                                    int recoveredValue322 = (recoveredValue321 & 255);
                                    int recoveredValue323 = ((com.spire.presentation.packages.sprrep)(recoveredValue319)).spr_u2242__u2526_((int)(recoveredValue322));
                                    int recoveredValue324 = (recoveredValue316 + recoveredValue323);
                                    if (!(recoveredValue318 <= recoveredValue324)) {
                                       ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    }
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue325 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
            int recoveredValue326 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u250A__u2525_();
            int recoveredValue327 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2031__u2013_();
            int recoveredValue328 = (recoveredValue326 * recoveredValue327);
            int recoveredValue329 = (recoveredValue328 + recoveredValue12);
            int recoveredValue330 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2031__u2013_();
            int recoveredValue331 = (recoveredValue330 + 1);
            int recoveredValue332 = (recoveredValue329 / recoveredValue331);
            if (recoveredValue325 <= recoveredValue332) {
               int recoveredValue333 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
               if (recoveredValue333 <= 3) {
                  int recoveredValue334 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                  if (recoveredValue334 != 2) {
                     return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                  } else {
                     if (recoveredValue2 < 2) {
                        if (recoveredValue2 < 1) {
                           return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                        } else {
                           int recoveredValue335 = (recoveredValue2 + 1);
                           int recoveredValue336 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                           if (recoveredValue335 >= recoveredValue336) {
                              return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                           } else {
                              int recoveredValue337 = (recoveredValue2 + 1);
                              byte recoveredValue338 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue337));
                              int recoveredValue339 = (recoveredValue2 - 1);
                              byte recoveredValue340 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue339));
                              if (recoveredValue338 != recoveredValue340) {
                                 return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                              } else {
                                 com.spire.presentation.packages.sprrep recoveredValue341 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                 int recoveredValue342 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                 int recoveredValue343 = ((com.spire.presentation.packages.sprrep)(recoveredValue341)).spr_u2242__u2526_((int)(recoveredValue342));
                                 int recoveredValue344 = recoveredValue343;
                                 int recoveredValue345 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                 int recoveredValue346 = (recoveredValue345 * 2);
                                 int recoveredValue347 = (recoveredValue12 + recoveredValue344);
                                 if (recoveredValue346 <= recoveredValue347) {
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 } else {
                                    ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 }
                              }
                           }
                        }
                     } else {
                        byte recoveredValue348 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue2));
                        int recoveredValue349 = (recoveredValue2 - 2);
                        byte recoveredValue350 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue349));
                        if (recoveredValue348 != recoveredValue350) {
                           if (recoveredValue2 < 1) {
                              return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                           } else {
                              int recoveredValue351 = (recoveredValue2 + 1);
                              int recoveredValue352 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                              if (recoveredValue351 >= recoveredValue352) {
                                 return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                              } else {
                                 int recoveredValue353 = (recoveredValue2 + 1);
                                 byte recoveredValue354 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue353));
                                 int recoveredValue355 = (recoveredValue2 - 1);
                                 byte recoveredValue356 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue355));
                                 if (recoveredValue354 != recoveredValue356) {
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 } else {
                                    com.spire.presentation.packages.sprrep recoveredValue357 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                    int recoveredValue358 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                    int recoveredValue359 = ((com.spire.presentation.packages.sprrep)(recoveredValue357)).spr_u2242__u2526_((int)(recoveredValue358));
                                    int recoveredValue360 = recoveredValue359;
                                    int recoveredValue361 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                    int recoveredValue362 = (recoveredValue361 * 2);
                                    int recoveredValue363 = (recoveredValue12 + recoveredValue360);
                                    if (recoveredValue362 <= recoveredValue363) {
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    } else {
                                       ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    }
                                 }
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprrep recoveredValue364 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                           int recoveredValue365 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                           int recoveredValue366 = ((com.spire.presentation.packages.sprrep)(recoveredValue364)).spr_u2242__u2526_((int)(recoveredValue365));
                           int recoveredValue367 = recoveredValue366;
                           int recoveredValue368 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                           int recoveredValue369 = (recoveredValue368 * 2);
                           com.spire.presentation.packages.sprrep recoveredValue370 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                           int recoveredValue371 = (recoveredValue2 + 1);
                           byte recoveredValue372 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue371));
                           int recoveredValue373 = (recoveredValue372 & 255);
                           int recoveredValue374 = ((com.spire.presentation.packages.sprrep)(recoveredValue370)).spr_u2242__u2526_((int)(recoveredValue373));
                           int recoveredValue375 = (recoveredValue367 + recoveredValue374);
                           if (!(recoveredValue369 <= recoveredValue375)) {
                              ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                              return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                           }
                           return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                        }
                     }
                  }
               } else {
                  int recoveredValue376 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                  int recoveredValue377 = (recoveredValue2 + recoveredValue376);
                  com.spire.presentation.packages.sprgmp recoveredValue378 = com.spire.presentation.packages.sprmbp.spr_u233C__u2525_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue377));
                  com.spire.presentation.packages.sprgmp recoveredValue379 = recoveredValue378;
                  int recoveredValue380 = ((com.spire.presentation.packages.sprgmp)(recoveredValue378)).spr_u2031__u2013_();
                  if (recoveredValue380 < 2) {
                     int recoveredValue381 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                     if (recoveredValue381 != 2) {
                        return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                     } else {
                        if (recoveredValue2 < 2) {
                           if (recoveredValue2 < 1) {
                              return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                           } else {
                              int recoveredValue382 = (recoveredValue2 + 1);
                              int recoveredValue383 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                              if (recoveredValue382 >= recoveredValue383) {
                                 return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                              } else {
                                 int recoveredValue384 = (recoveredValue2 + 1);
                                 byte recoveredValue385 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue384));
                                 int recoveredValue386 = (recoveredValue2 - 1);
                                 byte recoveredValue387 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue386));
                                 if (recoveredValue385 != recoveredValue387) {
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 } else {
                                    com.spire.presentation.packages.sprrep recoveredValue388 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                    int recoveredValue389 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                    int recoveredValue390 = ((com.spire.presentation.packages.sprrep)(recoveredValue388)).spr_u2242__u2526_((int)(recoveredValue389));
                                    int recoveredValue391 = recoveredValue390;
                                    int recoveredValue392 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                    int recoveredValue393 = (recoveredValue392 * 2);
                                    int recoveredValue394 = (recoveredValue12 + recoveredValue391);
                                    if (recoveredValue393 <= recoveredValue394) {
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    } else {
                                       ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    }
                                 }
                              }
                           }
                        } else {
                           byte recoveredValue395 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue2));
                           int recoveredValue396 = (recoveredValue2 - 2);
                           byte recoveredValue397 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue396));
                           if (recoveredValue395 != recoveredValue397) {
                              if (recoveredValue2 < 1) {
                                 return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                              } else {
                                 int recoveredValue398 = (recoveredValue2 + 1);
                                 int recoveredValue399 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                                 if (recoveredValue398 >= recoveredValue399) {
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 } else {
                                    int recoveredValue400 = (recoveredValue2 + 1);
                                    byte recoveredValue401 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue400));
                                    int recoveredValue402 = (recoveredValue2 - 1);
                                    byte recoveredValue403 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue402));
                                    if (recoveredValue401 != recoveredValue403) {
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    } else {
                                       com.spire.presentation.packages.sprrep recoveredValue404 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                       int recoveredValue405 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                       int recoveredValue406 = ((com.spire.presentation.packages.sprrep)(recoveredValue404)).spr_u2242__u2526_((int)(recoveredValue405));
                                       int recoveredValue407 = recoveredValue406;
                                       int recoveredValue408 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                       int recoveredValue409 = (recoveredValue408 * 2);
                                       int recoveredValue410 = (recoveredValue12 + recoveredValue407);
                                       if (recoveredValue409 <= recoveredValue410) {
                                          return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                       } else {
                                          ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                          return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                       }
                                    }
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprrep recoveredValue411 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                              int recoveredValue412 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                              int recoveredValue413 = ((com.spire.presentation.packages.sprrep)(recoveredValue411)).spr_u2242__u2526_((int)(recoveredValue412));
                              int recoveredValue414 = recoveredValue413;
                              int recoveredValue415 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                              int recoveredValue416 = (recoveredValue415 * 2);
                              com.spire.presentation.packages.sprrep recoveredValue417 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                              int recoveredValue418 = (recoveredValue2 + 1);
                              byte recoveredValue419 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue418));
                              int recoveredValue420 = (recoveredValue419 & 255);
                              int recoveredValue421 = ((com.spire.presentation.packages.sprrep)(recoveredValue417)).spr_u2242__u2526_((int)(recoveredValue420));
                              int recoveredValue422 = (recoveredValue414 + recoveredValue421);
                              if (!(recoveredValue416 <= recoveredValue422)) {
                                 ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                 return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                              }
                              return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                           }
                        }
                     }
                  } else {
                     int recoveredValue423 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                     int recoveredValue424 = (recoveredValue2 + recoveredValue423);
                     int recoveredValue425 = (recoveredValue424 - 1);
                     com.spire.presentation.packages.sprgmp recoveredValue426 = com.spire.presentation.packages.sprmbp.spr_u233C__u2525_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue425));
                     com.spire.presentation.packages.sprgmp recoveredValue427 = recoveredValue426;
                     int recoveredValue428 = ((com.spire.presentation.packages.sprgmp)(recoveredValue426)).spr_u2031__u2013_();
                     int recoveredValue429 = ((com.spire.presentation.packages.sprgmp)(recoveredValue379)).spr_u2031__u2013_();
                     if (recoveredValue428 <= recoveredValue429) {
                        int recoveredValue430 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                        if (recoveredValue430 != 2) {
                           return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                        } else {
                           if (recoveredValue2 < 2) {
                              if (recoveredValue2 < 1) {
                                 return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                              } else {
                                 int recoveredValue431 = (recoveredValue2 + 1);
                                 int recoveredValue432 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                                 if (recoveredValue431 >= recoveredValue432) {
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 } else {
                                    int recoveredValue433 = (recoveredValue2 + 1);
                                    byte recoveredValue434 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue433));
                                    int recoveredValue435 = (recoveredValue2 - 1);
                                    byte recoveredValue436 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue435));
                                    if (recoveredValue434 != recoveredValue436) {
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    } else {
                                       com.spire.presentation.packages.sprrep recoveredValue437 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                       int recoveredValue438 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                       int recoveredValue439 = ((com.spire.presentation.packages.sprrep)(recoveredValue437)).spr_u2242__u2526_((int)(recoveredValue438));
                                       int recoveredValue440 = recoveredValue439;
                                       int recoveredValue441 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                       int recoveredValue442 = (recoveredValue441 * 2);
                                       int recoveredValue443 = (recoveredValue12 + recoveredValue440);
                                       if (recoveredValue442 <= recoveredValue443) {
                                          return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                       } else {
                                          ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                          return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                       }
                                    }
                                 }
                              }
                           } else {
                              byte recoveredValue444 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue2));
                              int recoveredValue445 = (recoveredValue2 - 2);
                              byte recoveredValue446 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue445));
                              if (recoveredValue444 != recoveredValue446) {
                                 if (recoveredValue2 < 1) {
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 } else {
                                    int recoveredValue447 = (recoveredValue2 + 1);
                                    int recoveredValue448 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                                    if (recoveredValue447 >= recoveredValue448) {
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    } else {
                                       int recoveredValue449 = (recoveredValue2 + 1);
                                       byte recoveredValue450 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue449));
                                       int recoveredValue451 = (recoveredValue2 - 1);
                                       byte recoveredValue452 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue451));
                                       if (recoveredValue450 != recoveredValue452) {
                                          return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                       } else {
                                          com.spire.presentation.packages.sprrep recoveredValue453 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                          int recoveredValue454 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                          int recoveredValue455 = ((com.spire.presentation.packages.sprrep)(recoveredValue453)).spr_u2242__u2526_((int)(recoveredValue454));
                                          int recoveredValue456 = recoveredValue455;
                                          int recoveredValue457 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                          int recoveredValue458 = (recoveredValue457 * 2);
                                          int recoveredValue459 = (recoveredValue12 + recoveredValue456);
                                          if (recoveredValue458 <= recoveredValue459) {
                                             return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                          } else {
                                             ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                             return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sprrep recoveredValue460 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                 int recoveredValue461 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                 int recoveredValue462 = ((com.spire.presentation.packages.sprrep)(recoveredValue460)).spr_u2242__u2526_((int)(recoveredValue461));
                                 int recoveredValue463 = recoveredValue462;
                                 int recoveredValue464 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                 int recoveredValue465 = (recoveredValue464 * 2);
                                 com.spire.presentation.packages.sprrep recoveredValue466 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                 int recoveredValue467 = (recoveredValue2 + 1);
                                 byte recoveredValue468 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue467));
                                 int recoveredValue469 = (recoveredValue468 & 255);
                                 int recoveredValue470 = ((com.spire.presentation.packages.sprrep)(recoveredValue466)).spr_u2242__u2526_((int)(recoveredValue469));
                                 int recoveredValue471 = (recoveredValue463 + recoveredValue470);
                                 if (!(recoveredValue465 <= recoveredValue471)) {
                                    ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 }
                                 return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                              }
                           }
                        }
                     } else {
                        int recoveredValue472 = ((com.spire.presentation.packages.sprgmp)(recoveredValue427)).spr_u250A__u2525_();
                        int recoveredValue473 = ((com.spire.presentation.packages.sprgmp)(recoveredValue379)).spr_u250A__u2525_();
                        if (recoveredValue472 >= recoveredValue473) {
                           int recoveredValue474 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                           if (recoveredValue474 != 2) {
                              return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                           } else {
                              if (recoveredValue2 < 2) {
                                 if (recoveredValue2 < 1) {
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 } else {
                                    int recoveredValue475 = (recoveredValue2 + 1);
                                    int recoveredValue476 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                                    if (recoveredValue475 >= recoveredValue476) {
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    } else {
                                       int recoveredValue477 = (recoveredValue2 + 1);
                                       byte recoveredValue478 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue477));
                                       int recoveredValue479 = (recoveredValue2 - 1);
                                       byte recoveredValue480 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue479));
                                       if (recoveredValue478 != recoveredValue480) {
                                          return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                       } else {
                                          com.spire.presentation.packages.sprrep recoveredValue481 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                          int recoveredValue482 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                          int recoveredValue483 = ((com.spire.presentation.packages.sprrep)(recoveredValue481)).spr_u2242__u2526_((int)(recoveredValue482));
                                          int recoveredValue484 = recoveredValue483;
                                          int recoveredValue485 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                          int recoveredValue486 = (recoveredValue485 * 2);
                                          int recoveredValue487 = (recoveredValue12 + recoveredValue484);
                                          if (recoveredValue486 <= recoveredValue487) {
                                             return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                          } else {
                                             ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                             return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 byte recoveredValue488 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue2));
                                 int recoveredValue489 = (recoveredValue2 - 2);
                                 byte recoveredValue490 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue489));
                                 if (recoveredValue488 != recoveredValue490) {
                                    if (recoveredValue2 < 1) {
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    } else {
                                       int recoveredValue491 = (recoveredValue2 + 1);
                                       int recoveredValue492 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                                       if (recoveredValue491 >= recoveredValue492) {
                                          return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                       } else {
                                          int recoveredValue493 = (recoveredValue2 + 1);
                                          byte recoveredValue494 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue493));
                                          int recoveredValue495 = (recoveredValue2 - 1);
                                          byte recoveredValue496 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue495));
                                          if (recoveredValue494 != recoveredValue496) {
                                             return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                          } else {
                                             com.spire.presentation.packages.sprrep recoveredValue497 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                             int recoveredValue498 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                             int recoveredValue499 = ((com.spire.presentation.packages.sprrep)(recoveredValue497)).spr_u2242__u2526_((int)(recoveredValue498));
                                             int recoveredValue500 = recoveredValue499;
                                             int recoveredValue501 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                             int recoveredValue502 = (recoveredValue501 * 2);
                                             int recoveredValue503 = (recoveredValue12 + recoveredValue500);
                                             if (recoveredValue502 <= recoveredValue503) {
                                                return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                             } else {
                                                ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                                return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprrep recoveredValue504 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                    int recoveredValue505 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                    int recoveredValue506 = ((com.spire.presentation.packages.sprrep)(recoveredValue504)).spr_u2242__u2526_((int)(recoveredValue505));
                                    int recoveredValue507 = recoveredValue506;
                                    int recoveredValue508 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                    int recoveredValue509 = (recoveredValue508 * 2);
                                    com.spire.presentation.packages.sprrep recoveredValue510 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                    int recoveredValue511 = (recoveredValue2 + 1);
                                    byte recoveredValue512 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue511));
                                    int recoveredValue513 = (recoveredValue512 & 255);
                                    int recoveredValue514 = ((com.spire.presentation.packages.sprrep)(recoveredValue510)).spr_u2242__u2526_((int)(recoveredValue513));
                                    int recoveredValue515 = (recoveredValue507 + recoveredValue514);
                                    if (!(recoveredValue509 <= recoveredValue515)) {
                                       ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    }
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 }
                              }
                           }
                        } else {
                           int recoveredValue516 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215A__u2525_();
                           int recoveredValue517 = (recoveredValue516 + 1);
                           int recoveredValue518 = com.spire.presentation.packages.sprmbp.spr_u253C__u2525_((int)(recoveredValue517));
                           int recoveredValue519 = recoveredValue518;
                           int recoveredValue520 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                           int recoveredValue521 = (recoveredValue520 - 1);
                           int recoveredValue522 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215A__u2525_();
                           int recoveredValue523 = (recoveredValue522 + 1);
                           int recoveredValue524 = com.spire.presentation.packages.sprmbp.spr_u2022__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue521), (int)(recoveredValue523), (int)(recoveredValue519));
                           int recoveredValue525 = recoveredValue524;
                           int recoveredValue526 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215A__u2525_();
                           int recoveredValue527 = (recoveredValue526 + 1);
                           int recoveredValue528 = com.spire.presentation.packages.sprmbp.spr_u203C__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue527), (int)(recoveredValue519));
                           int recoveredValue529 = recoveredValue528;
                           int recoveredValue530 = (recoveredValue525 + recoveredValue529);
                           int recoveredValue531 = recoveredValue530;
                           int recoveredValue532 = ((com.spire.presentation.packages.sprgmp)(recoveredValue427)).spr_u250A__u2525_();
                           int recoveredValue533 = ((com.spire.presentation.packages.sprgmp)(recoveredValue427)).spr_u2031__u2013_();
                           int recoveredValue534 = (recoveredValue532 * recoveredValue533);
                           int recoveredValue535 = (recoveredValue530 + recoveredValue534);
                           int recoveredValue536 = recoveredValue535;
                           int recoveredValue537 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                           int recoveredValue538 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                           int recoveredValue539 = (recoveredValue537 * recoveredValue538);
                           int recoveredValue540 = recoveredValue539;
                           int recoveredValue541 = ((com.spire.presentation.packages.sprgmp)(recoveredValue379)).spr_u250A__u2525_();
                           int recoveredValue542 = ((com.spire.presentation.packages.sprgmp)(recoveredValue379)).spr_u2031__u2013_();
                           int recoveredValue543 = (recoveredValue541 * recoveredValue542);
                           int recoveredValue544 = (recoveredValue539 + recoveredValue543);
                           int recoveredValue545 = recoveredValue544;
                           int recoveredValue546 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                           int recoveredValue547 = ((com.spire.presentation.packages.sprgmp)(recoveredValue379)).spr_u2031__u2013_();
                           int recoveredValue548 = (recoveredValue546 + recoveredValue547);
                           int recoveredValue549 = (recoveredValue544 / recoveredValue548);
                           int recoveredValue550 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                           int recoveredValue551 = (recoveredValue550 - 1);
                           int recoveredValue552 = ((com.spire.presentation.packages.sprgmp)(recoveredValue427)).spr_u2031__u2013_();
                           int recoveredValue553 = (recoveredValue551 + recoveredValue552);
                           int recoveredValue554 = (recoveredValue536 / recoveredValue553);
                           if (recoveredValue549 <= recoveredValue554) {
                              int recoveredValue555 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                              if (recoveredValue555 != 2) {
                                 return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                              } else {
                                 if (recoveredValue2 < 2) {
                                    if (recoveredValue2 < 1) {
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    } else {
                                       int recoveredValue556 = (recoveredValue2 + 1);
                                       int recoveredValue557 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                                       if (recoveredValue556 >= recoveredValue557) {
                                          return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                       } else {
                                          int recoveredValue558 = (recoveredValue2 + 1);
                                          byte recoveredValue559 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue558));
                                          int recoveredValue560 = (recoveredValue2 - 1);
                                          byte recoveredValue561 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue560));
                                          if (recoveredValue559 != recoveredValue561) {
                                             return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                          } else {
                                             com.spire.presentation.packages.sprrep recoveredValue562 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                             int recoveredValue563 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                             int recoveredValue564 = ((com.spire.presentation.packages.sprrep)(recoveredValue562)).spr_u2242__u2526_((int)(recoveredValue563));
                                             int recoveredValue565 = recoveredValue564;
                                             int recoveredValue566 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                             int recoveredValue567 = (recoveredValue566 * 2);
                                             int recoveredValue568 = (recoveredValue12 + recoveredValue565);
                                             if (recoveredValue567 <= recoveredValue568) {
                                                return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                             } else {
                                                ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                                return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    byte recoveredValue569 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue2));
                                    int recoveredValue570 = (recoveredValue2 - 2);
                                    byte recoveredValue571 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue570));
                                    if (recoveredValue569 != recoveredValue571) {
                                       if (recoveredValue2 < 1) {
                                          return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                       } else {
                                          int recoveredValue572 = (recoveredValue2 + 1);
                                          int recoveredValue573 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                                          if (recoveredValue572 >= recoveredValue573) {
                                             return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                          } else {
                                             int recoveredValue574 = (recoveredValue2 + 1);
                                             byte recoveredValue575 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue574));
                                             int recoveredValue576 = (recoveredValue2 - 1);
                                             byte recoveredValue577 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue576));
                                             if (recoveredValue575 != recoveredValue577) {
                                                return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                             } else {
                                                com.spire.presentation.packages.sprrep recoveredValue578 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                                int recoveredValue579 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                                int recoveredValue580 = ((com.spire.presentation.packages.sprrep)(recoveredValue578)).spr_u2242__u2526_((int)(recoveredValue579));
                                                int recoveredValue581 = recoveredValue580;
                                                int recoveredValue582 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                                int recoveredValue583 = (recoveredValue582 * 2);
                                                int recoveredValue584 = (recoveredValue12 + recoveredValue581);
                                                if (recoveredValue583 <= recoveredValue584) {
                                                   return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                                } else {
                                                   ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                                   return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprrep recoveredValue585 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                       int recoveredValue586 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                       int recoveredValue587 = ((com.spire.presentation.packages.sprrep)(recoveredValue585)).spr_u2242__u2526_((int)(recoveredValue586));
                                       int recoveredValue588 = recoveredValue587;
                                       int recoveredValue589 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                       int recoveredValue590 = (recoveredValue589 * 2);
                                       com.spire.presentation.packages.sprrep recoveredValue591 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                       int recoveredValue592 = (recoveredValue2 + 1);
                                       byte recoveredValue593 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue592));
                                       int recoveredValue594 = (recoveredValue593 & 255);
                                       int recoveredValue595 = ((com.spire.presentation.packages.sprrep)(recoveredValue591)).spr_u2242__u2526_((int)(recoveredValue594));
                                       int recoveredValue596 = (recoveredValue588 + recoveredValue595);
                                       if (!(recoveredValue590 <= recoveredValue596)) {
                                          ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                          return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                       }
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    }
                                 }
                              }
                           } else {
                              int recoveredValue597 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                              int recoveredValue598 = (recoveredValue597 - 1);
                              ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(recoveredValue598));
                              int recoveredValue599 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215A__u2525_();
                              int recoveredValue600 = (recoveredValue599 + 1);
                              ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2525__u251E_((int)(recoveredValue600));
                              int recoveredValue601 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
                              if (recoveredValue601 != 2) {
                                 return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                              } else {
                                 if (recoveredValue2 < 2) {
                                    if (recoveredValue2 < 1) {
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    } else {
                                       int recoveredValue602 = (recoveredValue2 + 1);
                                       int recoveredValue603 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                                       if (recoveredValue602 >= recoveredValue603) {
                                          return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                       } else {
                                          int recoveredValue604 = (recoveredValue2 + 1);
                                          byte recoveredValue605 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue604));
                                          int recoveredValue606 = (recoveredValue2 - 1);
                                          byte recoveredValue607 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue606));
                                          if (recoveredValue605 != recoveredValue607) {
                                             return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                          } else {
                                             com.spire.presentation.packages.sprrep recoveredValue608 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                             int recoveredValue609 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                             int recoveredValue610 = ((com.spire.presentation.packages.sprrep)(recoveredValue608)).spr_u2242__u2526_((int)(recoveredValue609));
                                             int recoveredValue611 = recoveredValue610;
                                             int recoveredValue612 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                             int recoveredValue613 = (recoveredValue612 * 2);
                                             int recoveredValue614 = (recoveredValue12 + recoveredValue611);
                                             if (recoveredValue613 <= recoveredValue614) {
                                                return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                             } else {
                                                ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                                return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    byte recoveredValue615 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue2));
                                    int recoveredValue616 = (recoveredValue2 - 2);
                                    byte recoveredValue617 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue616));
                                    if (recoveredValue615 != recoveredValue617) {
                                       if (recoveredValue2 < 1) {
                                          return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                       } else {
                                          int recoveredValue618 = (recoveredValue2 + 1);
                                          int recoveredValue619 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                                          if (recoveredValue618 >= recoveredValue619) {
                                             return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                          } else {
                                             int recoveredValue620 = (recoveredValue2 + 1);
                                             byte recoveredValue621 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue620));
                                             int recoveredValue622 = (recoveredValue2 - 1);
                                             byte recoveredValue623 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue622));
                                             if (recoveredValue621 != recoveredValue623) {
                                                return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                             } else {
                                                com.spire.presentation.packages.sprrep recoveredValue624 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                                int recoveredValue625 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                                int recoveredValue626 = ((com.spire.presentation.packages.sprrep)(recoveredValue624)).spr_u2242__u2526_((int)(recoveredValue625));
                                                int recoveredValue627 = recoveredValue626;
                                                int recoveredValue628 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                                int recoveredValue629 = (recoveredValue628 * 2);
                                                int recoveredValue630 = (recoveredValue12 + recoveredValue627);
                                                if (recoveredValue629 <= recoveredValue630) {
                                                   return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                                } else {
                                                   ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                                   return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprrep recoveredValue631 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                       int recoveredValue632 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                       int recoveredValue633 = ((com.spire.presentation.packages.sprrep)(recoveredValue631)).spr_u2242__u2526_((int)(recoveredValue632));
                                       int recoveredValue634 = recoveredValue633;
                                       int recoveredValue635 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                       int recoveredValue636 = (recoveredValue635 * 2);
                                       com.spire.presentation.packages.sprrep recoveredValue637 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                       int recoveredValue638 = (recoveredValue2 + 1);
                                       byte recoveredValue639 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue638));
                                       int recoveredValue640 = (recoveredValue639 & 255);
                                       int recoveredValue641 = ((com.spire.presentation.packages.sprrep)(recoveredValue637)).spr_u2242__u2526_((int)(recoveredValue640));
                                       int recoveredValue642 = (recoveredValue634 + recoveredValue641);
                                       if (!(recoveredValue636 <= recoveredValue642)) {
                                          ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                          return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                       }
                                       return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
               int recoveredValue643 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u2031__u2013_();
               if (recoveredValue643 != 2) {
                  return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
               } else {
                  if (recoveredValue2 < 2) {
                     if (recoveredValue2 < 1) {
                        return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                     } else {
                        int recoveredValue644 = (recoveredValue2 + 1);
                        int recoveredValue645 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                        if (recoveredValue644 >= recoveredValue645) {
                           return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                        } else {
                           int recoveredValue646 = (recoveredValue2 + 1);
                           byte recoveredValue647 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue646));
                           int recoveredValue648 = (recoveredValue2 - 1);
                           byte recoveredValue649 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue648));
                           if (recoveredValue647 != recoveredValue649) {
                              return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                           } else {
                              com.spire.presentation.packages.sprrep recoveredValue650 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                              int recoveredValue651 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                              int recoveredValue652 = ((com.spire.presentation.packages.sprrep)(recoveredValue650)).spr_u2242__u2526_((int)(recoveredValue651));
                              int recoveredValue653 = recoveredValue652;
                              int recoveredValue654 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                              int recoveredValue655 = (recoveredValue654 * 2);
                              int recoveredValue656 = (recoveredValue12 + recoveredValue653);
                              if (recoveredValue655 <= recoveredValue656) {
                                 return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                              } else {
                                 ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                 return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                              }
                           }
                        }
                     }
                  } else {
                     byte recoveredValue657 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue2));
                     int recoveredValue658 = (recoveredValue2 - 2);
                     byte recoveredValue659 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue658));
                     if (recoveredValue657 != recoveredValue659) {
                        if (recoveredValue2 < 1) {
                           return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                        } else {
                           int recoveredValue660 = (recoveredValue2 + 1);
                           int recoveredValue661 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
                           if (recoveredValue660 >= recoveredValue661) {
                              return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                           } else {
                              int recoveredValue662 = (recoveredValue2 + 1);
                              byte recoveredValue663 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue662));
                              int recoveredValue664 = (recoveredValue2 - 1);
                              byte recoveredValue665 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue664));
                              if (recoveredValue663 != recoveredValue665) {
                                 return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                              } else {
                                 com.spire.presentation.packages.sprrep recoveredValue666 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                 int recoveredValue667 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                                 int recoveredValue668 = ((com.spire.presentation.packages.sprrep)(recoveredValue666)).spr_u2242__u2526_((int)(recoveredValue667));
                                 int recoveredValue669 = recoveredValue668;
                                 int recoveredValue670 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                                 int recoveredValue671 = (recoveredValue670 * 2);
                                 int recoveredValue672 = (recoveredValue12 + recoveredValue669);
                                 if (recoveredValue671 <= recoveredValue672) {
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 } else {
                                    ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                                    return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                                 }
                              }
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprrep recoveredValue673 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                        int recoveredValue674 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2540__u2525_();
                        int recoveredValue675 = ((com.spire.presentation.packages.sprrep)(recoveredValue673)).spr_u2242__u2526_((int)(recoveredValue674));
                        int recoveredValue676 = recoveredValue675;
                        int recoveredValue677 = ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u250A__u2525_();
                        int recoveredValue678 = (recoveredValue677 * 2);
                        com.spire.presentation.packages.sprrep recoveredValue679 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                        int recoveredValue680 = (recoveredValue2 + 1);
                        byte recoveredValue681 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue680));
                        int recoveredValue682 = (recoveredValue681 & 255);
                        int recoveredValue683 = ((com.spire.presentation.packages.sprrep)(recoveredValue679)).spr_u2242__u2526_((int)(recoveredValue682));
                        int recoveredValue684 = (recoveredValue676 + recoveredValue683);
                        if (!(recoveredValue678 <= recoveredValue684)) {
                           ((com.spire.presentation.packages.sprgmp)(recoveredValue1)).spr_u215B__u2505_((int)(0));
                           return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                        }
                        return (com.spire.presentation.packages.sprgmp)(recoveredValue1);
                     }
                  }
               }
            }
         }
      }
   }

   private static int spr_u253C__u2525_(int arg0) {
      int recoveredValue0 = (arg0 - 1);
      int recoveredValue1 = com.spire.presentation.packages.sproup.spr_u2158__u2523_((int)(recoveredValue0));
      int recoveredValue2 = (recoveredValue1 + 3);
      int recoveredValue3 = (recoveredValue2 - 1);
      int recoveredValue4 = (recoveredValue3 / 3);
      return (int)(recoveredValue4);
   }

   private static void spr_u2516__u2525_(com.spire.presentation.packages.sprugp arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg1 - 1);
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (arg2 - 1);
      int recoveredValue3 = (recoveredValue2 * 3);
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(recoveredValue3);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 < 0) {
            return;
         } else {
            int recoveredValue8 = (recoveredValue1 >> recoveredValue5);
            int recoveredValue9 = (recoveredValue8 & 7);
            int recoveredValue10 = recoveredValue9;
            int recoveredValue11 = recoveredValue5 + (-3);
            com.spire.presentation.packages.sprrep recoveredValue12 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2590__u2525_();
            ((com.spire.presentation.packages.sprrep)(recoveredValue12)).spr_u257F__u2526_((int)(recoveredValue10));
            int recoveredValue13 = (int)(recoveredValue11);
            int recoveredValue14 = (int)(recoveredValue11);
            recoveredValue5 = recoveredValue13;
            recoveredValue6 = recoveredValue14;
            continue looprecoveredValue7;
         }
      }
   }

   private static void spr_u2326__u2525_(com.spire.presentation.packages.sprugp arg0, int arg1, int arg2, int arg3) {
      int recoveredValue3;
      joinrecoveredValue0: {
if (arg2 < 512) {
         recoveredValue3 = (int)(2);
         break joinrecoveredValue0;
      } else {
         recoveredValue3 = (int)(3);
         break joinrecoveredValue0;
      }
      }
      int recoveredValue4 = (arg1 - recoveredValue3);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = com.spire.presentation.packages.sproup.spr_u2158__u2523_((int)(recoveredValue4));
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = 2;
      int recoveredValue9 = (int)(recoveredValue8);
      int recoveredValue10 = (int)(2);
      looprecoveredValue11: while (true) {
         if (recoveredValue10 >= recoveredValue7) {
            int recoveredValue12 = (recoveredValue9 - 1);
            int recoveredValue13 = (1 << recoveredValue12);
            int recoveredValue14 = recoveredValue13;
            int recoveredValue18;
            joinrecoveredValue15: {
      if (recoveredValue7 <= 2) {
               recoveredValue18 = (int)(0);
               break joinrecoveredValue15;
            } else {
               recoveredValue18 = (int)(2);
               break joinrecoveredValue15;
            }
            }
            int recoveredValue19 = recoveredValue18;
            int recoveredValue20 = (recoveredValue5 & recoveredValue14);
            int recoveredValue26;
            joinrecoveredValue21: {
      if (recoveredValue20 == 0) {
               recoveredValue26 = (int)(recoveredValue19);
               break joinrecoveredValue21;
            } else {
               int recoveredValue23 = (recoveredValue19 | 1);
               int recoveredValue24 = recoveredValue23;
               recoveredValue26 = (int)(recoveredValue24);
               break joinrecoveredValue21;
            }
            }
            int recoveredValue27 = (recoveredValue14 >> 1);
            int recoveredValue28 = recoveredValue27;
            int recoveredValue29 = (recoveredValue26 << 1);
            int recoveredValue30 = recoveredValue29;
            int recoveredValue31 = (recoveredValue5 & recoveredValue28);
            int recoveredValue37;
            joinrecoveredValue32: {
      if (recoveredValue31 == 0) {
               recoveredValue37 = (int)(recoveredValue30);
               break joinrecoveredValue32;
            } else {
               int recoveredValue34 = (recoveredValue30 | 1);
               int recoveredValue35 = recoveredValue34;
               recoveredValue37 = (int)(recoveredValue35);
               break joinrecoveredValue32;
            }
            }
            int recoveredValue38 = (recoveredValue28 >> 1);
            int recoveredValue39 = recoveredValue38;
            com.spire.presentation.packages.sprrep recoveredValue40 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
            int recoveredValue41 = (256 + recoveredValue37);
            int recoveredValue42 = (arg3 - 1);
            int recoveredValue43 = (recoveredValue42 * 8);
            int recoveredValue44 = (recoveredValue41 + recoveredValue43);
            ((com.spire.presentation.packages.sprrep)(recoveredValue40)).spr_u257F__u2526_((int)(recoveredValue44));
            int recoveredValue45 = (recoveredValue7 - 2);
            int recoveredValue46 = recoveredValue45;
            int recoveredValue47 = (int)(recoveredValue46);
            int recoveredValue48 = (int)(recoveredValue39);
            int recoveredValue49 = (int)(recoveredValue37);
            int recoveredValue50 = (int)(recoveredValue45);
            looprecoveredValue51: while (true) {
               if (recoveredValue50 < 1) {
                  return;
               } else {
                  int recoveredValue55;
                  joinrecoveredValue52: {
            if (recoveredValue47 <= 2) {
                     recoveredValue55 = (int)(0);
                     break joinrecoveredValue52;
                  } else {
                     recoveredValue55 = (int)(2);
                     break joinrecoveredValue52;
                  }
                  }
                  int recoveredValue56 = recoveredValue55;
                  int recoveredValue57 = (recoveredValue5 & recoveredValue48);
                  int recoveredValue63;
                  joinrecoveredValue58: {
            if (recoveredValue57 == 0) {
                     recoveredValue63 = (int)(recoveredValue56);
                     break joinrecoveredValue58;
                  } else {
                     int recoveredValue60 = (recoveredValue56 | 1);
                     int recoveredValue61 = recoveredValue60;
                     recoveredValue63 = (int)(recoveredValue61);
                     break joinrecoveredValue58;
                  }
                  }
                  int recoveredValue64 = (recoveredValue48 >> 1);
                  int recoveredValue65 = recoveredValue64;
                  int recoveredValue66 = (recoveredValue63 << 1);
                  int recoveredValue67 = recoveredValue66;
                  int recoveredValue68 = (recoveredValue5 & recoveredValue65);
                  int recoveredValue74;
                  joinrecoveredValue69: {
            if (recoveredValue68 == 0) {
                     recoveredValue74 = (int)(recoveredValue67);
                     break joinrecoveredValue69;
                  } else {
                     int recoveredValue71 = (recoveredValue67 | 1);
                     int recoveredValue72 = recoveredValue71;
                     recoveredValue74 = (int)(recoveredValue72);
                     break joinrecoveredValue69;
                  }
                  }
                  int recoveredValue75 = recoveredValue47 + (-2);
                  int recoveredValue76 = (recoveredValue65 >> 1);
                  int recoveredValue77 = recoveredValue76;
                  com.spire.presentation.packages.sprrep recoveredValue78 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2444__u251E_();
                  ((com.spire.presentation.packages.sprrep)(recoveredValue78)).spr_u257F__u2526_((int)(recoveredValue74));
                  int recoveredValue79 = (int)(recoveredValue75);
                  int recoveredValue80 = (int)(recoveredValue77);
                  int recoveredValue81 = (int)(recoveredValue74);
                  int recoveredValue82 = (int)(recoveredValue75);
                  recoveredValue47 = recoveredValue79;
                  recoveredValue48 = recoveredValue80;
                  recoveredValue49 = recoveredValue81;
                  recoveredValue50 = recoveredValue82;
                  continue looprecoveredValue51;
               }
            }
         } else {
            int recoveredValue83 = recoveredValue9 + (2);
            int recoveredValue84 = (int)(recoveredValue83);
            int recoveredValue85 = (int)(recoveredValue83);
            recoveredValue9 = recoveredValue84;
            recoveredValue10 = recoveredValue85;
            continue looprecoveredValue11;
         }
      }
   }

   private static int spr_u2022__u251E_(com.spire.presentation.packages.sprugp arg0, int arg1, int arg2, int arg3) {
      int recoveredValue3;
      joinrecoveredValue0: {
if (arg2 < 512) {
         recoveredValue3 = (int)(2);
         break joinrecoveredValue0;
      } else {
         recoveredValue3 = (int)(3);
         break joinrecoveredValue0;
      }
      }
      int recoveredValue4 = (arg1 - recoveredValue3);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = com.spire.presentation.packages.sproup.spr_u2158__u2523_((int)(recoveredValue4));
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = 2;
      int recoveredValue9 = (int)(recoveredValue8);
      int recoveredValue10 = (int)(2);
      looprecoveredValue11: while (true) {
         if (recoveredValue10 >= recoveredValue7) {
            int recoveredValue12 = (recoveredValue9 - 1);
            int recoveredValue13 = (1 << recoveredValue12);
            int recoveredValue14 = recoveredValue13;
            int recoveredValue18;
            joinrecoveredValue15: {
      if (recoveredValue7 <= 2) {
               recoveredValue18 = (int)(0);
               break joinrecoveredValue15;
            } else {
               recoveredValue18 = (int)(2);
               break joinrecoveredValue15;
            }
            }
            int recoveredValue19 = recoveredValue18;
            int recoveredValue20 = (recoveredValue5 & recoveredValue14);
            int recoveredValue26;
            joinrecoveredValue21: {
      if (recoveredValue20 == 0) {
               recoveredValue26 = (int)(recoveredValue19);
               break joinrecoveredValue21;
            } else {
               int recoveredValue23 = (recoveredValue19 | 1);
               int recoveredValue24 = recoveredValue23;
               recoveredValue26 = (int)(recoveredValue24);
               break joinrecoveredValue21;
            }
            }
            int recoveredValue27 = (recoveredValue14 >> 1);
            int recoveredValue28 = recoveredValue27;
            int recoveredValue29 = (recoveredValue26 << 1);
            int recoveredValue30 = recoveredValue29;
            int recoveredValue31 = (recoveredValue5 & recoveredValue28);
            int recoveredValue37;
            joinrecoveredValue32: {
      if (recoveredValue31 == 0) {
               recoveredValue37 = (int)(recoveredValue30);
               break joinrecoveredValue32;
            } else {
               int recoveredValue34 = (recoveredValue30 | 1);
               int recoveredValue35 = recoveredValue34;
               recoveredValue37 = (int)(recoveredValue35);
               break joinrecoveredValue32;
            }
            }
            int recoveredValue38 = (recoveredValue28 >> 1);
            int recoveredValue39 = recoveredValue38;
            com.spire.presentation.packages.sprrep recoveredValue40 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
            int recoveredValue41 = (256 + recoveredValue37);
            int recoveredValue42 = (arg3 - 1);
            int recoveredValue43 = (recoveredValue42 * 8);
            int recoveredValue44 = (recoveredValue41 + recoveredValue43);
            int recoveredValue45 = ((com.spire.presentation.packages.sprrep)(recoveredValue40)).spr_u2242__u2526_((int)(recoveredValue44));
            int recoveredValue46 = recoveredValue45;
            int recoveredValue47 = (recoveredValue7 - 2);
            int recoveredValue48 = recoveredValue47;
            int recoveredValue49 = (int)(recoveredValue48);
            int recoveredValue50 = (int)(recoveredValue39);
            int recoveredValue51 = (int)(recoveredValue37);
            int recoveredValue52 = (int)(recoveredValue46);
            int recoveredValue53 = (int)(recoveredValue47);
            looprecoveredValue54: while (true) {
               if (recoveredValue53 < 1) {
                  return (int)(recoveredValue52);
               } else {
                  int recoveredValue58;
                  joinrecoveredValue55: {
            if (recoveredValue49 <= 2) {
                     recoveredValue58 = (int)(0);
                     break joinrecoveredValue55;
                  } else {
                     recoveredValue58 = (int)(2);
                     break joinrecoveredValue55;
                  }
                  }
                  int recoveredValue59 = recoveredValue58;
                  int recoveredValue60 = (recoveredValue5 & recoveredValue50);
                  int recoveredValue66;
                  joinrecoveredValue61: {
            if (recoveredValue60 == 0) {
                     recoveredValue66 = (int)(recoveredValue59);
                     break joinrecoveredValue61;
                  } else {
                     int recoveredValue63 = (recoveredValue59 | 1);
                     int recoveredValue64 = recoveredValue63;
                     recoveredValue66 = (int)(recoveredValue64);
                     break joinrecoveredValue61;
                  }
                  }
                  int recoveredValue67 = (recoveredValue50 >> 1);
                  int recoveredValue68 = recoveredValue67;
                  int recoveredValue69 = (recoveredValue66 << 1);
                  int recoveredValue70 = recoveredValue69;
                  int recoveredValue71 = (recoveredValue5 & recoveredValue68);
                  int recoveredValue77;
                  joinrecoveredValue72: {
            if (recoveredValue71 == 0) {
                     recoveredValue77 = (int)(recoveredValue70);
                     break joinrecoveredValue72;
                  } else {
                     int recoveredValue74 = (recoveredValue70 | 1);
                     int recoveredValue75 = recoveredValue74;
                     recoveredValue77 = (int)(recoveredValue75);
                     break joinrecoveredValue72;
                  }
                  }
                  int recoveredValue78 = recoveredValue49 + (-2);
                  int recoveredValue79 = (recoveredValue68 >> 1);
                  int recoveredValue80 = recoveredValue79;
                  com.spire.presentation.packages.sprrep recoveredValue81 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2444__u251E_();
                  int recoveredValue82 = ((com.spire.presentation.packages.sprrep)(recoveredValue81)).spr_u2242__u2526_((int)(recoveredValue77));
                  int recoveredValue83 = (recoveredValue52 + recoveredValue82);
                  int recoveredValue84 = recoveredValue83;
                  int recoveredValue85 = (int)(recoveredValue78);
                  int recoveredValue86 = (int)(recoveredValue80);
                  int recoveredValue87 = (int)(recoveredValue77);
                  int recoveredValue88 = (int)(recoveredValue84);
                  int recoveredValue89 = (int)(recoveredValue78);
                  recoveredValue49 = recoveredValue85;
                  recoveredValue50 = recoveredValue86;
                  recoveredValue51 = recoveredValue87;
                  recoveredValue52 = recoveredValue88;
                  recoveredValue53 = recoveredValue89;
                  continue looprecoveredValue54;
               }
            }
         } else {
            int recoveredValue90 = recoveredValue9 + (2);
            int recoveredValue91 = (int)(recoveredValue90);
            int recoveredValue92 = (int)(recoveredValue90);
            recoveredValue9 = recoveredValue91;
            recoveredValue10 = recoveredValue92;
            continue looprecoveredValue11;
         }
      }
   }

   private static com.spire.presentation.packages.sprgmp spr_u233C__u2525_(com.spire.presentation.packages.sprugp arg0, int arg1) {
      int recoveredValue0 = 32;
      int recoveredValue1 = (32 + 1);
      int[] recoveredValue2 = new int[recoveredValue1];
      int[] recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprgmp recoveredValue5 = new com.spire.presentation.packages.sprgmp((com.spire.presentation.packages.sprxjp)(null));
      com.spire.presentation.packages.sprgmp recoveredValue6 = recoveredValue5;
      int recoveredValue7 = 0;
      int recoveredValue8 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2109__u222E_();
      int recoveredValue9 = (recoveredValue8 - arg1);
      int recoveredValue10 = recoveredValue9;
      int recoveredValue11 = 0;
      if (recoveredValue10 <= 1) {
         return (com.spire.presentation.packages.sprgmp)(recoveredValue6);
      } else {
         int recoveredValue12 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u25A1__u2525_((int)(arg1));
         int recoveredValue13 = recoveredValue12;
         java.lang.Object recoveredValue14 = null;
         com.spire.presentation.packages.sprrpp recoveredValue15 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2553__u2525_();
         java.lang.Object recoveredValue16 = ((com.spire.presentation.packages.sprrpp)(recoveredValue15)).spr_u2534_((int)(recoveredValue13));
         com.spire.presentation.packages.sprgep recoveredValue17 = (com.spire.presentation.packages.sprgep)((java.lang.Object)(recoveredValue16));
         com.spire.presentation.packages.sprgep recoveredValue18 = recoveredValue17;
         int recoveredValue19 = (int)(recoveredValue7);
         int recoveredValue20 = (int)(recoveredValue11);
         com.spire.presentation.packages.sprgep recoveredValue21 = (com.spire.presentation.packages.sprgep)((com.spire.presentation.packages.sprgep)(recoveredValue14));
         com.spire.presentation.packages.sprgep recoveredValue22 = (com.spire.presentation.packages.sprgep)(recoveredValue18);
         looprecoveredValue23: while (true) {
            int recoveredValue24 = (int)(recoveredValue19);
            com.spire.presentation.packages.sprgep recoveredValue25 = (com.spire.presentation.packages.sprgep)(recoveredValue21);
            com.spire.presentation.packages.sprgep recoveredValue26 = (com.spire.presentation.packages.sprgep)(recoveredValue22);
            com.spire.presentation.packages.sprgep recoveredValue27 = (com.spire.presentation.packages.sprgep)(recoveredValue22);
            looprecoveredValue28: while (true) {
               if (recoveredValue27 == null) {
                  return (com.spire.presentation.packages.sprgmp)(recoveredValue6);
               } else {
                  int recoveredValue29 = ((com.spire.presentation.packages.sprgep)(recoveredValue26)).spr_u250D__uFEFF__u2014_();
                  int recoveredValue30 = recoveredValue29;
                  int recoveredValue31 = recoveredValue24 + (1);
                  int recoveredValue32 = (arg1 - recoveredValue30);
                  int recoveredValue33 = recoveredValue32;
                  if (recoveredValue31 > 16) {
                     ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2500__u2525_((int)(recoveredValue13), (com.spire.presentation.packages.sprgep)(recoveredValue25), (com.spire.presentation.packages.sprgep)(recoveredValue26));
                     return (com.spire.presentation.packages.sprgmp)(recoveredValue6);
                  } else {
                     if (!(recoveredValue33 <= 2147483647)) {
                        ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2500__u2525_((int)(recoveredValue13), (com.spire.presentation.packages.sprgep)(recoveredValue25), (com.spire.presentation.packages.sprgep)(recoveredValue26));
                        return (com.spire.presentation.packages.sprgmp)(recoveredValue6);
                     }
                     com.spire.presentation.packages.sprgep recoveredValue34 = recoveredValue26;
                     com.spire.presentation.packages.sprgep recoveredValue35 = ((com.spire.presentation.packages.sprgep)(recoveredValue26)).spr_u215A__u2506_();
                     com.spire.presentation.packages.sprgep recoveredValue36 = recoveredValue35;
                     int recoveredValue37 = (arg1 - recoveredValue30);
                     int recoveredValue38 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(recoveredValue10), (int)(recoveredValue37));
                     int recoveredValue39 = recoveredValue38;
                     if (recoveredValue38 >= 2) {
                        int recoveredValue40 = (recoveredValue30 + 2);
                        int recoveredValue41 = (arg1 + 2);
                        int recoveredValue42 = (recoveredValue39 - 2);
                        int recoveredValue43 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2030__u251E_((int)(recoveredValue40), (int)(recoveredValue41), (int)(recoveredValue42));
                        int recoveredValue44 = (recoveredValue43 + 2);
                        int recoveredValue45 = recoveredValue44;
                        int recoveredValue46 = (recoveredValue33 - recoveredValue45);
                        int recoveredValue47 = (recoveredValue46 + 1);
                        int recoveredValue48 = recoveredValue47;
                        long recoveredValue49 = (long)(recoveredValue47);
                        long recoveredValue50 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u25A0__u2525_();
                        int recoveredValue51 = (recoveredValue49 > recoveredValue50 ? 1 : recoveredValue49 == recoveredValue50 ? 0 : -1);
                        if (recoveredValue51 <= 0) {
                           if (recoveredValue45 != 2) {
                              int recoveredValue52 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2031__u2013_();
                              if (recoveredValue45 > recoveredValue52) {
                                 if (recoveredValue45 <= recoveredValue20) {
                                    int recoveredValue53 = recoveredValue3[recoveredValue45];
                                    int recoveredValue54 = recoveredValue53;
                                    int recoveredValue55 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                    if (recoveredValue54 <= recoveredValue55) {
                                       int recoveredValue56 = (int)(recoveredValue31);
                                       int recoveredValue57 = (int)(recoveredValue20);
                                       com.spire.presentation.packages.sprgep recoveredValue58 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                       com.spire.presentation.packages.sprgep recoveredValue59 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                       recoveredValue19 = recoveredValue56;
                                       recoveredValue20 = recoveredValue57;
                                       recoveredValue21 = recoveredValue58;
                                       recoveredValue22 = recoveredValue59;
                                       continue looprecoveredValue23;
                                    } else {
                                       int recoveredValue60 = com.spire.presentation.packages.sprmbp.spr_u253C__u2525_((int)(recoveredValue48));
                                       int recoveredValue61 = recoveredValue60;
                                       int recoveredValue62 = com.spire.presentation.packages.sprmbp.spr_u2022__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue45), (int)(recoveredValue48), (int)(recoveredValue61));
                                       int recoveredValue63 = recoveredValue62;
                                       int recoveredValue64 = (recoveredValue54 - recoveredValue63);
                                       int recoveredValue65 = (recoveredValue61 << 16);
                                       int recoveredValue66 = (recoveredValue64 - recoveredValue65);
                                       int recoveredValue67 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                       if (recoveredValue66 <= recoveredValue67) {
                                          int recoveredValue68 = (int)(recoveredValue31);
                                          int recoveredValue69 = (int)(recoveredValue20);
                                          com.spire.presentation.packages.sprgep recoveredValue70 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                          com.spire.presentation.packages.sprgep recoveredValue71 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                          recoveredValue19 = recoveredValue68;
                                          recoveredValue20 = recoveredValue69;
                                          recoveredValue21 = recoveredValue70;
                                          recoveredValue22 = recoveredValue71;
                                          continue looprecoveredValue23;
                                       } else {
                                          int recoveredValue72 = com.spire.presentation.packages.sprmbp.spr_u203C__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue48), (int)(recoveredValue61));
                                          int recoveredValue73 = (recoveredValue63 + recoveredValue72);
                                          int recoveredValue74 = recoveredValue73;
                                          int recoveredValue75 = (recoveredValue54 - recoveredValue74);
                                          int recoveredValue76 = recoveredValue75;
                                          int recoveredValue77 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                          if (recoveredValue75 <= recoveredValue77) {
                                             int recoveredValue78 = (int)(recoveredValue31);
                                             int recoveredValue79 = (int)(recoveredValue20);
                                             com.spire.presentation.packages.sprgep recoveredValue80 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                             com.spire.presentation.packages.sprgep recoveredValue81 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                             recoveredValue19 = recoveredValue78;
                                             recoveredValue20 = recoveredValue79;
                                             recoveredValue21 = recoveredValue80;
                                             recoveredValue22 = recoveredValue81;
                                             continue looprecoveredValue23;
                                          } else {
                                             ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2585__u2525_((int)(recoveredValue76));
                                             ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u215B__u2505_((int)(recoveredValue45));
                                             ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2525__u251E_((int)(recoveredValue48));
                                             ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u252F__u2525_((int)(recoveredValue74));
                                             int recoveredValue82 = (int)(recoveredValue31);
                                             int recoveredValue83 = (int)(recoveredValue20);
                                             com.spire.presentation.packages.sprgep recoveredValue84 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                             com.spire.presentation.packages.sprgep recoveredValue85 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                             recoveredValue19 = recoveredValue82;
                                             recoveredValue20 = recoveredValue83;
                                             recoveredValue21 = recoveredValue84;
                                             recoveredValue22 = recoveredValue85;
                                             continue looprecoveredValue23;
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue89;
                                    joinrecoveredValue86: {
                              if (recoveredValue45 <= recoveredValue0) {
                                       recoveredValue89 = (int)(recoveredValue45);
                                       break joinrecoveredValue86;
                                    } else {
                                       recoveredValue89 = (int)(recoveredValue0);
                                       break joinrecoveredValue86;
                                    }
                                    }
                                    int recoveredValue90 = recoveredValue89;
                                    int recoveredValue91 = recoveredValue20;
                                    int recoveredValue92 = (int)(recoveredValue91);
                                    int recoveredValue93 = (int)(recoveredValue20);
                                    looprecoveredValue94: while (true) {
                                       if (recoveredValue93 >= recoveredValue90) {
                                          int recoveredValue95 = recoveredValue90;
                                          int recoveredValue108;
                                          joinrecoveredValue96: {
                                    if (recoveredValue45 <= recoveredValue0) {
                                             int recoveredValue97 = recoveredValue3[recoveredValue45];
                                             int recoveredValue98 = recoveredValue97;
                                             recoveredValue108 = (int)(recoveredValue98);
                                             break joinrecoveredValue96;
                                          } else {
                                             int recoveredValue100 = recoveredValue3[recoveredValue0];
                                             int recoveredValue101 = recoveredValue100;
                                             int recoveredValue102 = (recoveredValue100 / recoveredValue0);
                                             int recoveredValue103 = (recoveredValue45 - recoveredValue0);
                                             int recoveredValue104 = (recoveredValue102 * recoveredValue103);
                                             int recoveredValue105 = (recoveredValue100 + recoveredValue104);
                                             int recoveredValue106 = recoveredValue105;
                                             recoveredValue108 = (int)(recoveredValue106);
                                             break joinrecoveredValue96;
                                          }
                                          }
                                          int recoveredValue109 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                          if (recoveredValue108 <= recoveredValue109) {
                                             int recoveredValue110 = (int)(recoveredValue31);
                                             int recoveredValue111 = (int)(recoveredValue95);
                                             com.spire.presentation.packages.sprgep recoveredValue112 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                             com.spire.presentation.packages.sprgep recoveredValue113 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                             recoveredValue19 = recoveredValue110;
                                             recoveredValue20 = recoveredValue111;
                                             recoveredValue21 = recoveredValue112;
                                             recoveredValue22 = recoveredValue113;
                                             continue looprecoveredValue23;
                                          } else {
                                             int recoveredValue114 = com.spire.presentation.packages.sprmbp.spr_u253C__u2525_((int)(recoveredValue48));
                                             int recoveredValue115 = recoveredValue114;
                                             int recoveredValue116 = com.spire.presentation.packages.sprmbp.spr_u2022__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue45), (int)(recoveredValue48), (int)(recoveredValue115));
                                             int recoveredValue117 = recoveredValue116;
                                             int recoveredValue118 = (recoveredValue108 - recoveredValue117);
                                             int recoveredValue119 = (recoveredValue115 << 16);
                                             int recoveredValue120 = (recoveredValue118 - recoveredValue119);
                                             int recoveredValue121 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                             if (recoveredValue120 <= recoveredValue121) {
                                                int recoveredValue122 = (int)(recoveredValue31);
                                                int recoveredValue123 = (int)(recoveredValue95);
                                                com.spire.presentation.packages.sprgep recoveredValue124 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                com.spire.presentation.packages.sprgep recoveredValue125 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                recoveredValue19 = recoveredValue122;
                                                recoveredValue20 = recoveredValue123;
                                                recoveredValue21 = recoveredValue124;
                                                recoveredValue22 = recoveredValue125;
                                                continue looprecoveredValue23;
                                             } else {
                                                int recoveredValue126 = com.spire.presentation.packages.sprmbp.spr_u203C__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue48), (int)(recoveredValue115));
                                                int recoveredValue127 = (recoveredValue117 + recoveredValue126);
                                                int recoveredValue128 = recoveredValue127;
                                                int recoveredValue129 = (recoveredValue108 - recoveredValue128);
                                                int recoveredValue130 = recoveredValue129;
                                                int recoveredValue131 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                if (recoveredValue129 <= recoveredValue131) {
                                                   int recoveredValue132 = (int)(recoveredValue31);
                                                   int recoveredValue133 = (int)(recoveredValue95);
                                                   com.spire.presentation.packages.sprgep recoveredValue134 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                   com.spire.presentation.packages.sprgep recoveredValue135 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                   recoveredValue19 = recoveredValue132;
                                                   recoveredValue20 = recoveredValue133;
                                                   recoveredValue21 = recoveredValue134;
                                                   recoveredValue22 = recoveredValue135;
                                                   continue looprecoveredValue23;
                                                } else {
                                                   ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2585__u2525_((int)(recoveredValue130));
                                                   ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u215B__u2505_((int)(recoveredValue45));
                                                   ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2525__u251E_((int)(recoveredValue48));
                                                   ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u252F__u2525_((int)(recoveredValue128));
                                                   int recoveredValue136 = (int)(recoveredValue31);
                                                   int recoveredValue137 = (int)(recoveredValue95);
                                                   com.spire.presentation.packages.sprgep recoveredValue138 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                   com.spire.presentation.packages.sprgep recoveredValue139 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                   recoveredValue19 = recoveredValue136;
                                                   recoveredValue20 = recoveredValue137;
                                                   recoveredValue21 = recoveredValue138;
                                                   recoveredValue22 = recoveredValue139;
                                                   continue looprecoveredValue23;
                                                }
                                             }
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprrep recoveredValue140 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                          int recoveredValue141 = (arg1 + recoveredValue92);
                                          byte recoveredValue142 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue141));
                                          int recoveredValue143 = (recoveredValue142 & 255);
                                          int recoveredValue144 = ((com.spire.presentation.packages.sprrep)(recoveredValue140)).spr_u2242__u2526_((int)(recoveredValue143));
                                          int recoveredValue145 = recoveredValue144;
                                          int recoveredValue146 = (recoveredValue92 + 1);
                                          int recoveredValue147 = recoveredValue3[recoveredValue92];
                                          int recoveredValue148 = (recoveredValue147 + recoveredValue145);
                                          int recoveredValue149 = recoveredValue92 + (1);
                                          recoveredValue3[recoveredValue146] = recoveredValue148;
                                          int recoveredValue150 = (int)(recoveredValue149);
                                          int recoveredValue151 = (int)(recoveredValue149);
                                          recoveredValue92 = recoveredValue150;
                                          recoveredValue93 = recoveredValue151;
                                          continue looprecoveredValue94;
                                       }
                                    }
                                 }
                              } else {
                                 int recoveredValue152 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u215A__u2525_();
                                 if (recoveredValue48 <= recoveredValue152) {
                                    if (recoveredValue45 <= recoveredValue20) {
                                       int recoveredValue153 = recoveredValue3[recoveredValue45];
                                       int recoveredValue154 = recoveredValue153;
                                       int recoveredValue155 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                       if (recoveredValue154 <= recoveredValue155) {
                                          int recoveredValue156 = (int)(recoveredValue31);
                                          int recoveredValue157 = (int)(recoveredValue20);
                                          com.spire.presentation.packages.sprgep recoveredValue158 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                          com.spire.presentation.packages.sprgep recoveredValue159 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                          recoveredValue19 = recoveredValue156;
                                          recoveredValue20 = recoveredValue157;
                                          recoveredValue21 = recoveredValue158;
                                          recoveredValue22 = recoveredValue159;
                                          continue looprecoveredValue23;
                                       } else {
                                          int recoveredValue160 = com.spire.presentation.packages.sprmbp.spr_u253C__u2525_((int)(recoveredValue48));
                                          int recoveredValue161 = recoveredValue160;
                                          int recoveredValue162 = com.spire.presentation.packages.sprmbp.spr_u2022__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue45), (int)(recoveredValue48), (int)(recoveredValue161));
                                          int recoveredValue163 = recoveredValue162;
                                          int recoveredValue164 = (recoveredValue154 - recoveredValue163);
                                          int recoveredValue165 = (recoveredValue161 << 16);
                                          int recoveredValue166 = (recoveredValue164 - recoveredValue165);
                                          int recoveredValue167 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                          if (recoveredValue166 <= recoveredValue167) {
                                             int recoveredValue168 = (int)(recoveredValue31);
                                             int recoveredValue169 = (int)(recoveredValue20);
                                             com.spire.presentation.packages.sprgep recoveredValue170 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                             com.spire.presentation.packages.sprgep recoveredValue171 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                             recoveredValue19 = recoveredValue168;
                                             recoveredValue20 = recoveredValue169;
                                             recoveredValue21 = recoveredValue170;
                                             recoveredValue22 = recoveredValue171;
                                             continue looprecoveredValue23;
                                          } else {
                                             int recoveredValue172 = com.spire.presentation.packages.sprmbp.spr_u203C__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue48), (int)(recoveredValue161));
                                             int recoveredValue173 = (recoveredValue163 + recoveredValue172);
                                             int recoveredValue174 = recoveredValue173;
                                             int recoveredValue175 = (recoveredValue154 - recoveredValue174);
                                             int recoveredValue176 = recoveredValue175;
                                             int recoveredValue177 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                             if (recoveredValue175 <= recoveredValue177) {
                                                int recoveredValue178 = (int)(recoveredValue31);
                                                int recoveredValue179 = (int)(recoveredValue20);
                                                com.spire.presentation.packages.sprgep recoveredValue180 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                com.spire.presentation.packages.sprgep recoveredValue181 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                recoveredValue19 = recoveredValue178;
                                                recoveredValue20 = recoveredValue179;
                                                recoveredValue21 = recoveredValue180;
                                                recoveredValue22 = recoveredValue181;
                                                continue looprecoveredValue23;
                                             } else {
                                                ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2585__u2525_((int)(recoveredValue176));
                                                ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u215B__u2505_((int)(recoveredValue45));
                                                ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2525__u251E_((int)(recoveredValue48));
                                                ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u252F__u2525_((int)(recoveredValue174));
                                                int recoveredValue182 = (int)(recoveredValue31);
                                                int recoveredValue183 = (int)(recoveredValue20);
                                                com.spire.presentation.packages.sprgep recoveredValue184 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                com.spire.presentation.packages.sprgep recoveredValue185 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                recoveredValue19 = recoveredValue182;
                                                recoveredValue20 = recoveredValue183;
                                                recoveredValue21 = recoveredValue184;
                                                recoveredValue22 = recoveredValue185;
                                                continue looprecoveredValue23;
                                             }
                                          }
                                       }
                                    } else {
                                       int recoveredValue189;
                                       joinrecoveredValue186: {
                                 if (recoveredValue45 <= recoveredValue0) {
                                          recoveredValue189 = (int)(recoveredValue45);
                                          break joinrecoveredValue186;
                                       } else {
                                          recoveredValue189 = (int)(recoveredValue0);
                                          break joinrecoveredValue186;
                                       }
                                       }
                                       int recoveredValue190 = recoveredValue189;
                                       int recoveredValue191 = recoveredValue20;
                                       int recoveredValue192 = (int)(recoveredValue191);
                                       int recoveredValue193 = (int)(recoveredValue20);
                                       looprecoveredValue194: while (true) {
                                          if (recoveredValue193 >= recoveredValue190) {
                                             int recoveredValue195 = recoveredValue190;
                                             int recoveredValue208;
                                             joinrecoveredValue196: {
                                       if (recoveredValue45 <= recoveredValue0) {
                                                int recoveredValue197 = recoveredValue3[recoveredValue45];
                                                int recoveredValue198 = recoveredValue197;
                                                recoveredValue208 = (int)(recoveredValue198);
                                                break joinrecoveredValue196;
                                             } else {
                                                int recoveredValue200 = recoveredValue3[recoveredValue0];
                                                int recoveredValue201 = recoveredValue200;
                                                int recoveredValue202 = (recoveredValue200 / recoveredValue0);
                                                int recoveredValue203 = (recoveredValue45 - recoveredValue0);
                                                int recoveredValue204 = (recoveredValue202 * recoveredValue203);
                                                int recoveredValue205 = (recoveredValue200 + recoveredValue204);
                                                int recoveredValue206 = recoveredValue205;
                                                recoveredValue208 = (int)(recoveredValue206);
                                                break joinrecoveredValue196;
                                             }
                                             }
                                             int recoveredValue209 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                             if (recoveredValue208 <= recoveredValue209) {
                                                int recoveredValue210 = (int)(recoveredValue31);
                                                int recoveredValue211 = (int)(recoveredValue195);
                                                com.spire.presentation.packages.sprgep recoveredValue212 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                com.spire.presentation.packages.sprgep recoveredValue213 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                recoveredValue19 = recoveredValue210;
                                                recoveredValue20 = recoveredValue211;
                                                recoveredValue21 = recoveredValue212;
                                                recoveredValue22 = recoveredValue213;
                                                continue looprecoveredValue23;
                                             } else {
                                                int recoveredValue214 = com.spire.presentation.packages.sprmbp.spr_u253C__u2525_((int)(recoveredValue48));
                                                int recoveredValue215 = recoveredValue214;
                                                int recoveredValue216 = com.spire.presentation.packages.sprmbp.spr_u2022__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue45), (int)(recoveredValue48), (int)(recoveredValue215));
                                                int recoveredValue217 = recoveredValue216;
                                                int recoveredValue218 = (recoveredValue208 - recoveredValue217);
                                                int recoveredValue219 = (recoveredValue215 << 16);
                                                int recoveredValue220 = (recoveredValue218 - recoveredValue219);
                                                int recoveredValue221 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                if (recoveredValue220 <= recoveredValue221) {
                                                   int recoveredValue222 = (int)(recoveredValue31);
                                                   int recoveredValue223 = (int)(recoveredValue195);
                                                   com.spire.presentation.packages.sprgep recoveredValue224 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                   com.spire.presentation.packages.sprgep recoveredValue225 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                   recoveredValue19 = recoveredValue222;
                                                   recoveredValue20 = recoveredValue223;
                                                   recoveredValue21 = recoveredValue224;
                                                   recoveredValue22 = recoveredValue225;
                                                   continue looprecoveredValue23;
                                                } else {
                                                   int recoveredValue226 = com.spire.presentation.packages.sprmbp.spr_u203C__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue48), (int)(recoveredValue215));
                                                   int recoveredValue227 = (recoveredValue217 + recoveredValue226);
                                                   int recoveredValue228 = recoveredValue227;
                                                   int recoveredValue229 = (recoveredValue208 - recoveredValue228);
                                                   int recoveredValue230 = recoveredValue229;
                                                   int recoveredValue231 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                   if (recoveredValue229 <= recoveredValue231) {
                                                      int recoveredValue232 = (int)(recoveredValue31);
                                                      int recoveredValue233 = (int)(recoveredValue195);
                                                      com.spire.presentation.packages.sprgep recoveredValue234 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                      com.spire.presentation.packages.sprgep recoveredValue235 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                      recoveredValue19 = recoveredValue232;
                                                      recoveredValue20 = recoveredValue233;
                                                      recoveredValue21 = recoveredValue234;
                                                      recoveredValue22 = recoveredValue235;
                                                      continue looprecoveredValue23;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2585__u2525_((int)(recoveredValue230));
                                                      ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u215B__u2505_((int)(recoveredValue45));
                                                      ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2525__u251E_((int)(recoveredValue48));
                                                      ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u252F__u2525_((int)(recoveredValue228));
                                                      int recoveredValue236 = (int)(recoveredValue31);
                                                      int recoveredValue237 = (int)(recoveredValue195);
                                                      com.spire.presentation.packages.sprgep recoveredValue238 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                      com.spire.presentation.packages.sprgep recoveredValue239 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                      recoveredValue19 = recoveredValue236;
                                                      recoveredValue20 = recoveredValue237;
                                                      recoveredValue21 = recoveredValue238;
                                                      recoveredValue22 = recoveredValue239;
                                                      continue looprecoveredValue23;
                                                   }
                                                }
                                             }
                                          } else {
                                             com.spire.presentation.packages.sprrep recoveredValue240 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                             int recoveredValue241 = (arg1 + recoveredValue192);
                                             byte recoveredValue242 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue241));
                                             int recoveredValue243 = (recoveredValue242 & 255);
                                             int recoveredValue244 = ((com.spire.presentation.packages.sprrep)(recoveredValue240)).spr_u2242__u2526_((int)(recoveredValue243));
                                             int recoveredValue245 = recoveredValue244;
                                             int recoveredValue246 = (recoveredValue192 + 1);
                                             int recoveredValue247 = recoveredValue3[recoveredValue192];
                                             int recoveredValue248 = (recoveredValue247 + recoveredValue245);
                                             int recoveredValue249 = recoveredValue192 + (1);
                                             recoveredValue3[recoveredValue246] = recoveredValue248;
                                             int recoveredValue250 = (int)(recoveredValue249);
                                             int recoveredValue251 = (int)(recoveredValue249);
                                             recoveredValue192 = recoveredValue250;
                                             recoveredValue193 = recoveredValue251;
                                             continue looprecoveredValue194;
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue252 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2031__u2013_();
                                    int recoveredValue253 = (recoveredValue252 - 2);
                                    if (recoveredValue45 > recoveredValue253) {
                                       int recoveredValue254 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u215A__u2525_();
                                       int recoveredValue255 = (recoveredValue254 << 3);
                                       if (recoveredValue48 <= recoveredValue255) {
                                          if (recoveredValue45 <= recoveredValue20) {
                                             int recoveredValue256 = recoveredValue3[recoveredValue45];
                                             int recoveredValue257 = recoveredValue256;
                                             int recoveredValue258 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                             if (recoveredValue257 <= recoveredValue258) {
                                                int recoveredValue259 = (int)(recoveredValue31);
                                                int recoveredValue260 = (int)(recoveredValue20);
                                                com.spire.presentation.packages.sprgep recoveredValue261 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                com.spire.presentation.packages.sprgep recoveredValue262 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                recoveredValue19 = recoveredValue259;
                                                recoveredValue20 = recoveredValue260;
                                                recoveredValue21 = recoveredValue261;
                                                recoveredValue22 = recoveredValue262;
                                                continue looprecoveredValue23;
                                             } else {
                                                int recoveredValue263 = com.spire.presentation.packages.sprmbp.spr_u253C__u2525_((int)(recoveredValue48));
                                                int recoveredValue264 = recoveredValue263;
                                                int recoveredValue265 = com.spire.presentation.packages.sprmbp.spr_u2022__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue45), (int)(recoveredValue48), (int)(recoveredValue264));
                                                int recoveredValue266 = recoveredValue265;
                                                int recoveredValue267 = (recoveredValue257 - recoveredValue266);
                                                int recoveredValue268 = (recoveredValue264 << 16);
                                                int recoveredValue269 = (recoveredValue267 - recoveredValue268);
                                                int recoveredValue270 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                if (recoveredValue269 <= recoveredValue270) {
                                                   int recoveredValue271 = (int)(recoveredValue31);
                                                   int recoveredValue272 = (int)(recoveredValue20);
                                                   com.spire.presentation.packages.sprgep recoveredValue273 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                   com.spire.presentation.packages.sprgep recoveredValue274 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                   recoveredValue19 = recoveredValue271;
                                                   recoveredValue20 = recoveredValue272;
                                                   recoveredValue21 = recoveredValue273;
                                                   recoveredValue22 = recoveredValue274;
                                                   continue looprecoveredValue23;
                                                } else {
                                                   int recoveredValue275 = com.spire.presentation.packages.sprmbp.spr_u203C__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue48), (int)(recoveredValue264));
                                                   int recoveredValue276 = (recoveredValue266 + recoveredValue275);
                                                   int recoveredValue277 = recoveredValue276;
                                                   int recoveredValue278 = (recoveredValue257 - recoveredValue277);
                                                   int recoveredValue279 = recoveredValue278;
                                                   int recoveredValue280 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                   if (recoveredValue278 <= recoveredValue280) {
                                                      int recoveredValue281 = (int)(recoveredValue31);
                                                      int recoveredValue282 = (int)(recoveredValue20);
                                                      com.spire.presentation.packages.sprgep recoveredValue283 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                      com.spire.presentation.packages.sprgep recoveredValue284 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                      recoveredValue19 = recoveredValue281;
                                                      recoveredValue20 = recoveredValue282;
                                                      recoveredValue21 = recoveredValue283;
                                                      recoveredValue22 = recoveredValue284;
                                                      continue looprecoveredValue23;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2585__u2525_((int)(recoveredValue279));
                                                      ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u215B__u2505_((int)(recoveredValue45));
                                                      ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2525__u251E_((int)(recoveredValue48));
                                                      ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u252F__u2525_((int)(recoveredValue277));
                                                      int recoveredValue285 = (int)(recoveredValue31);
                                                      int recoveredValue286 = (int)(recoveredValue20);
                                                      com.spire.presentation.packages.sprgep recoveredValue287 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                      com.spire.presentation.packages.sprgep recoveredValue288 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                      recoveredValue19 = recoveredValue285;
                                                      recoveredValue20 = recoveredValue286;
                                                      recoveredValue21 = recoveredValue287;
                                                      recoveredValue22 = recoveredValue288;
                                                      continue looprecoveredValue23;
                                                   }
                                                }
                                             }
                                          } else {
                                             int recoveredValue292;
                                             joinrecoveredValue289: {
                                       if (recoveredValue45 <= recoveredValue0) {
                                                recoveredValue292 = (int)(recoveredValue45);
                                                break joinrecoveredValue289;
                                             } else {
                                                recoveredValue292 = (int)(recoveredValue0);
                                                break joinrecoveredValue289;
                                             }
                                             }
                                             int recoveredValue293 = recoveredValue292;
                                             int recoveredValue294 = recoveredValue20;
                                             int recoveredValue295 = (int)(recoveredValue294);
                                             int recoveredValue296 = (int)(recoveredValue20);
                                             looprecoveredValue297: while (true) {
                                                if (recoveredValue296 >= recoveredValue293) {
                                                   int recoveredValue298 = recoveredValue293;
                                                   int recoveredValue311;
                                                   joinrecoveredValue299: {
                                             if (recoveredValue45 <= recoveredValue0) {
                                                      int recoveredValue300 = recoveredValue3[recoveredValue45];
                                                      int recoveredValue301 = recoveredValue300;
                                                      recoveredValue311 = (int)(recoveredValue301);
                                                      break joinrecoveredValue299;
                                                   } else {
                                                      int recoveredValue303 = recoveredValue3[recoveredValue0];
                                                      int recoveredValue304 = recoveredValue303;
                                                      int recoveredValue305 = (recoveredValue303 / recoveredValue0);
                                                      int recoveredValue306 = (recoveredValue45 - recoveredValue0);
                                                      int recoveredValue307 = (recoveredValue305 * recoveredValue306);
                                                      int recoveredValue308 = (recoveredValue303 + recoveredValue307);
                                                      int recoveredValue309 = recoveredValue308;
                                                      recoveredValue311 = (int)(recoveredValue309);
                                                      break joinrecoveredValue299;
                                                   }
                                                   }
                                                   int recoveredValue312 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                   if (recoveredValue311 <= recoveredValue312) {
                                                      int recoveredValue313 = (int)(recoveredValue31);
                                                      int recoveredValue314 = (int)(recoveredValue298);
                                                      com.spire.presentation.packages.sprgep recoveredValue315 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                      com.spire.presentation.packages.sprgep recoveredValue316 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                      recoveredValue19 = recoveredValue313;
                                                      recoveredValue20 = recoveredValue314;
                                                      recoveredValue21 = recoveredValue315;
                                                      recoveredValue22 = recoveredValue316;
                                                      continue looprecoveredValue23;
                                                   } else {
                                                      int recoveredValue317 = com.spire.presentation.packages.sprmbp.spr_u253C__u2525_((int)(recoveredValue48));
                                                      int recoveredValue318 = recoveredValue317;
                                                      int recoveredValue319 = com.spire.presentation.packages.sprmbp.spr_u2022__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue45), (int)(recoveredValue48), (int)(recoveredValue318));
                                                      int recoveredValue320 = recoveredValue319;
                                                      int recoveredValue321 = (recoveredValue311 - recoveredValue320);
                                                      int recoveredValue322 = (recoveredValue318 << 16);
                                                      int recoveredValue323 = (recoveredValue321 - recoveredValue322);
                                                      int recoveredValue324 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                      if (recoveredValue323 <= recoveredValue324) {
                                                         int recoveredValue325 = (int)(recoveredValue31);
                                                         int recoveredValue326 = (int)(recoveredValue298);
                                                         com.spire.presentation.packages.sprgep recoveredValue327 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                         com.spire.presentation.packages.sprgep recoveredValue328 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                         recoveredValue19 = recoveredValue325;
                                                         recoveredValue20 = recoveredValue326;
                                                         recoveredValue21 = recoveredValue327;
                                                         recoveredValue22 = recoveredValue328;
                                                         continue looprecoveredValue23;
                                                      } else {
                                                         int recoveredValue329 = com.spire.presentation.packages.sprmbp.spr_u203C__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue48), (int)(recoveredValue318));
                                                         int recoveredValue330 = (recoveredValue320 + recoveredValue329);
                                                         int recoveredValue331 = recoveredValue330;
                                                         int recoveredValue332 = (recoveredValue311 - recoveredValue331);
                                                         int recoveredValue333 = recoveredValue332;
                                                         int recoveredValue334 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                         if (recoveredValue332 <= recoveredValue334) {
                                                            int recoveredValue335 = (int)(recoveredValue31);
                                                            int recoveredValue336 = (int)(recoveredValue298);
                                                            com.spire.presentation.packages.sprgep recoveredValue337 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                            com.spire.presentation.packages.sprgep recoveredValue338 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                            recoveredValue19 = recoveredValue335;
                                                            recoveredValue20 = recoveredValue336;
                                                            recoveredValue21 = recoveredValue337;
                                                            recoveredValue22 = recoveredValue338;
                                                            continue looprecoveredValue23;
                                                         } else {
                                                            ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2585__u2525_((int)(recoveredValue333));
                                                            ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u215B__u2505_((int)(recoveredValue45));
                                                            ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2525__u251E_((int)(recoveredValue48));
                                                            ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u252F__u2525_((int)(recoveredValue331));
                                                            int recoveredValue339 = (int)(recoveredValue31);
                                                            int recoveredValue340 = (int)(recoveredValue298);
                                                            com.spire.presentation.packages.sprgep recoveredValue341 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                            com.spire.presentation.packages.sprgep recoveredValue342 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                            recoveredValue19 = recoveredValue339;
                                                            recoveredValue20 = recoveredValue340;
                                                            recoveredValue21 = recoveredValue341;
                                                            recoveredValue22 = recoveredValue342;
                                                            continue looprecoveredValue23;
                                                         }
                                                      }
                                                   }
                                                } else {
                                                   com.spire.presentation.packages.sprrep recoveredValue343 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                                   int recoveredValue344 = (arg1 + recoveredValue295);
                                                   byte recoveredValue345 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue344));
                                                   int recoveredValue346 = (recoveredValue345 & 255);
                                                   int recoveredValue347 = ((com.spire.presentation.packages.sprrep)(recoveredValue343)).spr_u2242__u2526_((int)(recoveredValue346));
                                                   int recoveredValue348 = recoveredValue347;
                                                   int recoveredValue349 = (recoveredValue295 + 1);
                                                   int recoveredValue350 = recoveredValue3[recoveredValue295];
                                                   int recoveredValue351 = (recoveredValue350 + recoveredValue348);
                                                   int recoveredValue352 = recoveredValue295 + (1);
                                                   recoveredValue3[recoveredValue349] = recoveredValue351;
                                                   int recoveredValue353 = (int)(recoveredValue352);
                                                   int recoveredValue354 = (int)(recoveredValue352);
                                                   recoveredValue295 = recoveredValue353;
                                                   recoveredValue296 = recoveredValue354;
                                                   continue looprecoveredValue297;
                                                }
                                             }
                                          }
                                       } else {
                                          int recoveredValue355 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2031__u2013_();
                                          if (recoveredValue45 >= recoveredValue355) {
                                             int recoveredValue356 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u215A__u2525_();
                                             int recoveredValue357 = (recoveredValue356 << 4);
                                             if (recoveredValue48 <= recoveredValue357) {
                                                if (recoveredValue45 <= recoveredValue20) {
                                                   int recoveredValue358 = recoveredValue3[recoveredValue45];
                                                   int recoveredValue359 = recoveredValue358;
                                                   int recoveredValue360 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                   if (recoveredValue359 <= recoveredValue360) {
                                                      int recoveredValue361 = (int)(recoveredValue31);
                                                      int recoveredValue362 = (int)(recoveredValue20);
                                                      com.spire.presentation.packages.sprgep recoveredValue363 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                      com.spire.presentation.packages.sprgep recoveredValue364 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                      recoveredValue19 = recoveredValue361;
                                                      recoveredValue20 = recoveredValue362;
                                                      recoveredValue21 = recoveredValue363;
                                                      recoveredValue22 = recoveredValue364;
                                                      continue looprecoveredValue23;
                                                   } else {
                                                      int recoveredValue365 = com.spire.presentation.packages.sprmbp.spr_u253C__u2525_((int)(recoveredValue48));
                                                      int recoveredValue366 = recoveredValue365;
                                                      int recoveredValue367 = com.spire.presentation.packages.sprmbp.spr_u2022__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue45), (int)(recoveredValue48), (int)(recoveredValue366));
                                                      int recoveredValue368 = recoveredValue367;
                                                      int recoveredValue369 = (recoveredValue359 - recoveredValue368);
                                                      int recoveredValue370 = (recoveredValue366 << 16);
                                                      int recoveredValue371 = (recoveredValue369 - recoveredValue370);
                                                      int recoveredValue372 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                      if (recoveredValue371 <= recoveredValue372) {
                                                         int recoveredValue373 = (int)(recoveredValue31);
                                                         int recoveredValue374 = (int)(recoveredValue20);
                                                         com.spire.presentation.packages.sprgep recoveredValue375 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                         com.spire.presentation.packages.sprgep recoveredValue376 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                         recoveredValue19 = recoveredValue373;
                                                         recoveredValue20 = recoveredValue374;
                                                         recoveredValue21 = recoveredValue375;
                                                         recoveredValue22 = recoveredValue376;
                                                         continue looprecoveredValue23;
                                                      } else {
                                                         int recoveredValue377 = com.spire.presentation.packages.sprmbp.spr_u203C__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue48), (int)(recoveredValue366));
                                                         int recoveredValue378 = (recoveredValue368 + recoveredValue377);
                                                         int recoveredValue379 = recoveredValue378;
                                                         int recoveredValue380 = (recoveredValue359 - recoveredValue379);
                                                         int recoveredValue381 = recoveredValue380;
                                                         int recoveredValue382 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                         if (recoveredValue380 <= recoveredValue382) {
                                                            int recoveredValue383 = (int)(recoveredValue31);
                                                            int recoveredValue384 = (int)(recoveredValue20);
                                                            com.spire.presentation.packages.sprgep recoveredValue385 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                            com.spire.presentation.packages.sprgep recoveredValue386 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                            recoveredValue19 = recoveredValue383;
                                                            recoveredValue20 = recoveredValue384;
                                                            recoveredValue21 = recoveredValue385;
                                                            recoveredValue22 = recoveredValue386;
                                                            continue looprecoveredValue23;
                                                         } else {
                                                            ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2585__u2525_((int)(recoveredValue381));
                                                            ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u215B__u2505_((int)(recoveredValue45));
                                                            ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2525__u251E_((int)(recoveredValue48));
                                                            ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u252F__u2525_((int)(recoveredValue379));
                                                            int recoveredValue387 = (int)(recoveredValue31);
                                                            int recoveredValue388 = (int)(recoveredValue20);
                                                            com.spire.presentation.packages.sprgep recoveredValue389 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                            com.spire.presentation.packages.sprgep recoveredValue390 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                            recoveredValue19 = recoveredValue387;
                                                            recoveredValue20 = recoveredValue388;
                                                            recoveredValue21 = recoveredValue389;
                                                            recoveredValue22 = recoveredValue390;
                                                            continue looprecoveredValue23;
                                                         }
                                                      }
                                                   }
                                                } else {
                                                   int recoveredValue394;
                                                   joinrecoveredValue391: {
                                             if (recoveredValue45 <= recoveredValue0) {
                                                      recoveredValue394 = (int)(recoveredValue45);
                                                      break joinrecoveredValue391;
                                                   } else {
                                                      recoveredValue394 = (int)(recoveredValue0);
                                                      break joinrecoveredValue391;
                                                   }
                                                   }
                                                   int recoveredValue395 = recoveredValue394;
                                                   int recoveredValue396 = recoveredValue20;
                                                   int recoveredValue397 = (int)(recoveredValue396);
                                                   int recoveredValue398 = (int)(recoveredValue20);
                                                   looprecoveredValue399: while (true) {
                                                      if (recoveredValue398 >= recoveredValue395) {
                                                         int recoveredValue400 = recoveredValue395;
                                                         int recoveredValue413;
                                                         joinrecoveredValue401: {
                                                   if (recoveredValue45 <= recoveredValue0) {
                                                            int recoveredValue402 = recoveredValue3[recoveredValue45];
                                                            int recoveredValue403 = recoveredValue402;
                                                            recoveredValue413 = (int)(recoveredValue403);
                                                            break joinrecoveredValue401;
                                                         } else {
                                                            int recoveredValue405 = recoveredValue3[recoveredValue0];
                                                            int recoveredValue406 = recoveredValue405;
                                                            int recoveredValue407 = (recoveredValue405 / recoveredValue0);
                                                            int recoveredValue408 = (recoveredValue45 - recoveredValue0);
                                                            int recoveredValue409 = (recoveredValue407 * recoveredValue408);
                                                            int recoveredValue410 = (recoveredValue405 + recoveredValue409);
                                                            int recoveredValue411 = recoveredValue410;
                                                            recoveredValue413 = (int)(recoveredValue411);
                                                            break joinrecoveredValue401;
                                                         }
                                                         }
                                                         int recoveredValue414 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                         if (recoveredValue413 <= recoveredValue414) {
                                                            int recoveredValue415 = (int)(recoveredValue31);
                                                            int recoveredValue416 = (int)(recoveredValue400);
                                                            com.spire.presentation.packages.sprgep recoveredValue417 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                            com.spire.presentation.packages.sprgep recoveredValue418 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                            recoveredValue19 = recoveredValue415;
                                                            recoveredValue20 = recoveredValue416;
                                                            recoveredValue21 = recoveredValue417;
                                                            recoveredValue22 = recoveredValue418;
                                                            continue looprecoveredValue23;
                                                         } else {
                                                            int recoveredValue419 = com.spire.presentation.packages.sprmbp.spr_u253C__u2525_((int)(recoveredValue48));
                                                            int recoveredValue420 = recoveredValue419;
                                                            int recoveredValue421 = com.spire.presentation.packages.sprmbp.spr_u2022__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue45), (int)(recoveredValue48), (int)(recoveredValue420));
                                                            int recoveredValue422 = recoveredValue421;
                                                            int recoveredValue423 = (recoveredValue413 - recoveredValue422);
                                                            int recoveredValue424 = (recoveredValue420 << 16);
                                                            int recoveredValue425 = (recoveredValue423 - recoveredValue424);
                                                            int recoveredValue426 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                            if (recoveredValue425 <= recoveredValue426) {
                                                               int recoveredValue427 = (int)(recoveredValue31);
                                                               int recoveredValue428 = (int)(recoveredValue400);
                                                               com.spire.presentation.packages.sprgep recoveredValue429 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                               com.spire.presentation.packages.sprgep recoveredValue430 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                               recoveredValue19 = recoveredValue427;
                                                               recoveredValue20 = recoveredValue428;
                                                               recoveredValue21 = recoveredValue429;
                                                               recoveredValue22 = recoveredValue430;
                                                               continue looprecoveredValue23;
                                                            } else {
                                                               int recoveredValue431 = com.spire.presentation.packages.sprmbp.spr_u203C__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue48), (int)(recoveredValue420));
                                                               int recoveredValue432 = (recoveredValue422 + recoveredValue431);
                                                               int recoveredValue433 = recoveredValue432;
                                                               int recoveredValue434 = (recoveredValue413 - recoveredValue433);
                                                               int recoveredValue435 = recoveredValue434;
                                                               int recoveredValue436 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                               if (recoveredValue434 <= recoveredValue436) {
                                                                  int recoveredValue437 = (int)(recoveredValue31);
                                                                  int recoveredValue438 = (int)(recoveredValue400);
                                                                  com.spire.presentation.packages.sprgep recoveredValue439 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                                  com.spire.presentation.packages.sprgep recoveredValue440 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                                  recoveredValue19 = recoveredValue437;
                                                                  recoveredValue20 = recoveredValue438;
                                                                  recoveredValue21 = recoveredValue439;
                                                                  recoveredValue22 = recoveredValue440;
                                                                  continue looprecoveredValue23;
                                                               } else {
                                                                  ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2585__u2525_((int)(recoveredValue435));
                                                                  ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u215B__u2505_((int)(recoveredValue45));
                                                                  ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2525__u251E_((int)(recoveredValue48));
                                                                  ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u252F__u2525_((int)(recoveredValue433));
                                                                  int recoveredValue441 = (int)(recoveredValue31);
                                                                  int recoveredValue442 = (int)(recoveredValue400);
                                                                  com.spire.presentation.packages.sprgep recoveredValue443 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                                  com.spire.presentation.packages.sprgep recoveredValue444 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                                  recoveredValue19 = recoveredValue441;
                                                                  recoveredValue20 = recoveredValue442;
                                                                  recoveredValue21 = recoveredValue443;
                                                                  recoveredValue22 = recoveredValue444;
                                                                  continue looprecoveredValue23;
                                                               }
                                                            }
                                                         }
                                                      } else {
                                                         com.spire.presentation.packages.sprrep recoveredValue445 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                                         int recoveredValue446 = (arg1 + recoveredValue397);
                                                         byte recoveredValue447 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue446));
                                                         int recoveredValue448 = (recoveredValue447 & 255);
                                                         int recoveredValue449 = ((com.spire.presentation.packages.sprrep)(recoveredValue445)).spr_u2242__u2526_((int)(recoveredValue448));
                                                         int recoveredValue450 = recoveredValue449;
                                                         int recoveredValue451 = (recoveredValue397 + 1);
                                                         int recoveredValue452 = recoveredValue3[recoveredValue397];
                                                         int recoveredValue453 = (recoveredValue452 + recoveredValue450);
                                                         int recoveredValue454 = recoveredValue397 + (1);
                                                         recoveredValue3[recoveredValue451] = recoveredValue453;
                                                         int recoveredValue455 = (int)(recoveredValue454);
                                                         int recoveredValue456 = (int)(recoveredValue454);
                                                         recoveredValue397 = recoveredValue455;
                                                         recoveredValue398 = recoveredValue456;
                                                         continue looprecoveredValue399;
                                                      }
                                                   }
                                                }
                                             } else {
                                                int recoveredValue457 = (int)(recoveredValue31);
                                                com.spire.presentation.packages.sprgep recoveredValue458 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                com.spire.presentation.packages.sprgep recoveredValue459 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                com.spire.presentation.packages.sprgep recoveredValue460 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                recoveredValue24 = recoveredValue457;
                                                recoveredValue25 = recoveredValue458;
                                                recoveredValue26 = recoveredValue459;
                                                recoveredValue27 = recoveredValue460;
                                                continue looprecoveredValue28;
                                             }
                                          } else {
                                             int recoveredValue461 = (int)(recoveredValue31);
                                             com.spire.presentation.packages.sprgep recoveredValue462 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                             com.spire.presentation.packages.sprgep recoveredValue463 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                             com.spire.presentation.packages.sprgep recoveredValue464 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                             recoveredValue24 = recoveredValue461;
                                             recoveredValue25 = recoveredValue462;
                                             recoveredValue26 = recoveredValue463;
                                             recoveredValue27 = recoveredValue464;
                                             continue looprecoveredValue28;
                                          }
                                       }
                                    } else {
                                       int recoveredValue465 = (int)(recoveredValue31);
                                       com.spire.presentation.packages.sprgep recoveredValue466 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                       com.spire.presentation.packages.sprgep recoveredValue467 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                       com.spire.presentation.packages.sprgep recoveredValue468 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                       recoveredValue24 = recoveredValue465;
                                       recoveredValue25 = recoveredValue466;
                                       recoveredValue26 = recoveredValue467;
                                       recoveredValue27 = recoveredValue468;
                                       continue looprecoveredValue28;
                                    }
                                 }
                              }
                           } else {
                              if (recoveredValue48 < 512) {
                                 int recoveredValue469 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2031__u2013_();
                                 if (recoveredValue45 > recoveredValue469) {
                                    if (recoveredValue45 <= recoveredValue20) {
                                       int recoveredValue470 = recoveredValue3[recoveredValue45];
                                       int recoveredValue471 = recoveredValue470;
                                       int recoveredValue472 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                       if (recoveredValue471 <= recoveredValue472) {
                                          int recoveredValue473 = (int)(recoveredValue31);
                                          int recoveredValue474 = (int)(recoveredValue20);
                                          com.spire.presentation.packages.sprgep recoveredValue475 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                          com.spire.presentation.packages.sprgep recoveredValue476 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                          recoveredValue19 = recoveredValue473;
                                          recoveredValue20 = recoveredValue474;
                                          recoveredValue21 = recoveredValue475;
                                          recoveredValue22 = recoveredValue476;
                                          continue looprecoveredValue23;
                                       } else {
                                          int recoveredValue477 = com.spire.presentation.packages.sprmbp.spr_u253C__u2525_((int)(recoveredValue48));
                                          int recoveredValue478 = recoveredValue477;
                                          int recoveredValue479 = com.spire.presentation.packages.sprmbp.spr_u2022__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue45), (int)(recoveredValue48), (int)(recoveredValue478));
                                          int recoveredValue480 = recoveredValue479;
                                          int recoveredValue481 = (recoveredValue471 - recoveredValue480);
                                          int recoveredValue482 = (recoveredValue478 << 16);
                                          int recoveredValue483 = (recoveredValue481 - recoveredValue482);
                                          int recoveredValue484 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                          if (recoveredValue483 <= recoveredValue484) {
                                             int recoveredValue485 = (int)(recoveredValue31);
                                             int recoveredValue486 = (int)(recoveredValue20);
                                             com.spire.presentation.packages.sprgep recoveredValue487 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                             com.spire.presentation.packages.sprgep recoveredValue488 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                             recoveredValue19 = recoveredValue485;
                                             recoveredValue20 = recoveredValue486;
                                             recoveredValue21 = recoveredValue487;
                                             recoveredValue22 = recoveredValue488;
                                             continue looprecoveredValue23;
                                          } else {
                                             int recoveredValue489 = com.spire.presentation.packages.sprmbp.spr_u203C__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue48), (int)(recoveredValue478));
                                             int recoveredValue490 = (recoveredValue480 + recoveredValue489);
                                             int recoveredValue491 = recoveredValue490;
                                             int recoveredValue492 = (recoveredValue471 - recoveredValue491);
                                             int recoveredValue493 = recoveredValue492;
                                             int recoveredValue494 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                             if (recoveredValue492 <= recoveredValue494) {
                                                int recoveredValue495 = (int)(recoveredValue31);
                                                int recoveredValue496 = (int)(recoveredValue20);
                                                com.spire.presentation.packages.sprgep recoveredValue497 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                com.spire.presentation.packages.sprgep recoveredValue498 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                recoveredValue19 = recoveredValue495;
                                                recoveredValue20 = recoveredValue496;
                                                recoveredValue21 = recoveredValue497;
                                                recoveredValue22 = recoveredValue498;
                                                continue looprecoveredValue23;
                                             } else {
                                                ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2585__u2525_((int)(recoveredValue493));
                                                ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u215B__u2505_((int)(recoveredValue45));
                                                ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2525__u251E_((int)(recoveredValue48));
                                                ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u252F__u2525_((int)(recoveredValue491));
                                                int recoveredValue499 = (int)(recoveredValue31);
                                                int recoveredValue500 = (int)(recoveredValue20);
                                                com.spire.presentation.packages.sprgep recoveredValue501 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                com.spire.presentation.packages.sprgep recoveredValue502 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                recoveredValue19 = recoveredValue499;
                                                recoveredValue20 = recoveredValue500;
                                                recoveredValue21 = recoveredValue501;
                                                recoveredValue22 = recoveredValue502;
                                                continue looprecoveredValue23;
                                             }
                                          }
                                       }
                                    } else {
                                       int recoveredValue506;
                                       joinrecoveredValue503: {
                                 if (recoveredValue45 <= recoveredValue0) {
                                          recoveredValue506 = (int)(recoveredValue45);
                                          break joinrecoveredValue503;
                                       } else {
                                          recoveredValue506 = (int)(recoveredValue0);
                                          break joinrecoveredValue503;
                                       }
                                       }
                                       int recoveredValue507 = recoveredValue506;
                                       int recoveredValue508 = recoveredValue20;
                                       int recoveredValue509 = (int)(recoveredValue508);
                                       int recoveredValue510 = (int)(recoveredValue20);
                                       looprecoveredValue511: while (true) {
                                          if (recoveredValue510 >= recoveredValue507) {
                                             int recoveredValue512 = recoveredValue507;
                                             int recoveredValue525;
                                             joinrecoveredValue513: {
                                       if (recoveredValue45 <= recoveredValue0) {
                                                int recoveredValue514 = recoveredValue3[recoveredValue45];
                                                int recoveredValue515 = recoveredValue514;
                                                recoveredValue525 = (int)(recoveredValue515);
                                                break joinrecoveredValue513;
                                             } else {
                                                int recoveredValue517 = recoveredValue3[recoveredValue0];
                                                int recoveredValue518 = recoveredValue517;
                                                int recoveredValue519 = (recoveredValue517 / recoveredValue0);
                                                int recoveredValue520 = (recoveredValue45 - recoveredValue0);
                                                int recoveredValue521 = (recoveredValue519 * recoveredValue520);
                                                int recoveredValue522 = (recoveredValue517 + recoveredValue521);
                                                int recoveredValue523 = recoveredValue522;
                                                recoveredValue525 = (int)(recoveredValue523);
                                                break joinrecoveredValue513;
                                             }
                                             }
                                             int recoveredValue526 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                             if (recoveredValue525 <= recoveredValue526) {
                                                int recoveredValue527 = (int)(recoveredValue31);
                                                int recoveredValue528 = (int)(recoveredValue512);
                                                com.spire.presentation.packages.sprgep recoveredValue529 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                com.spire.presentation.packages.sprgep recoveredValue530 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                recoveredValue19 = recoveredValue527;
                                                recoveredValue20 = recoveredValue528;
                                                recoveredValue21 = recoveredValue529;
                                                recoveredValue22 = recoveredValue530;
                                                continue looprecoveredValue23;
                                             } else {
                                                int recoveredValue531 = com.spire.presentation.packages.sprmbp.spr_u253C__u2525_((int)(recoveredValue48));
                                                int recoveredValue532 = recoveredValue531;
                                                int recoveredValue533 = com.spire.presentation.packages.sprmbp.spr_u2022__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue45), (int)(recoveredValue48), (int)(recoveredValue532));
                                                int recoveredValue534 = recoveredValue533;
                                                int recoveredValue535 = (recoveredValue525 - recoveredValue534);
                                                int recoveredValue536 = (recoveredValue532 << 16);
                                                int recoveredValue537 = (recoveredValue535 - recoveredValue536);
                                                int recoveredValue538 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                if (recoveredValue537 <= recoveredValue538) {
                                                   int recoveredValue539 = (int)(recoveredValue31);
                                                   int recoveredValue540 = (int)(recoveredValue512);
                                                   com.spire.presentation.packages.sprgep recoveredValue541 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                   com.spire.presentation.packages.sprgep recoveredValue542 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                   recoveredValue19 = recoveredValue539;
                                                   recoveredValue20 = recoveredValue540;
                                                   recoveredValue21 = recoveredValue541;
                                                   recoveredValue22 = recoveredValue542;
                                                   continue looprecoveredValue23;
                                                } else {
                                                   int recoveredValue543 = com.spire.presentation.packages.sprmbp.spr_u203C__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue48), (int)(recoveredValue532));
                                                   int recoveredValue544 = (recoveredValue534 + recoveredValue543);
                                                   int recoveredValue545 = recoveredValue544;
                                                   int recoveredValue546 = (recoveredValue525 - recoveredValue545);
                                                   int recoveredValue547 = recoveredValue546;
                                                   int recoveredValue548 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                   if (recoveredValue546 <= recoveredValue548) {
                                                      int recoveredValue549 = (int)(recoveredValue31);
                                                      int recoveredValue550 = (int)(recoveredValue512);
                                                      com.spire.presentation.packages.sprgep recoveredValue551 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                      com.spire.presentation.packages.sprgep recoveredValue552 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                      recoveredValue19 = recoveredValue549;
                                                      recoveredValue20 = recoveredValue550;
                                                      recoveredValue21 = recoveredValue551;
                                                      recoveredValue22 = recoveredValue552;
                                                      continue looprecoveredValue23;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2585__u2525_((int)(recoveredValue547));
                                                      ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u215B__u2505_((int)(recoveredValue45));
                                                      ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2525__u251E_((int)(recoveredValue48));
                                                      ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u252F__u2525_((int)(recoveredValue545));
                                                      int recoveredValue553 = (int)(recoveredValue31);
                                                      int recoveredValue554 = (int)(recoveredValue512);
                                                      com.spire.presentation.packages.sprgep recoveredValue555 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                      com.spire.presentation.packages.sprgep recoveredValue556 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                      recoveredValue19 = recoveredValue553;
                                                      recoveredValue20 = recoveredValue554;
                                                      recoveredValue21 = recoveredValue555;
                                                      recoveredValue22 = recoveredValue556;
                                                      continue looprecoveredValue23;
                                                   }
                                                }
                                             }
                                          } else {
                                             com.spire.presentation.packages.sprrep recoveredValue557 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                             int recoveredValue558 = (arg1 + recoveredValue509);
                                             byte recoveredValue559 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue558));
                                             int recoveredValue560 = (recoveredValue559 & 255);
                                             int recoveredValue561 = ((com.spire.presentation.packages.sprrep)(recoveredValue557)).spr_u2242__u2526_((int)(recoveredValue560));
                                             int recoveredValue562 = recoveredValue561;
                                             int recoveredValue563 = (recoveredValue509 + 1);
                                             int recoveredValue564 = recoveredValue3[recoveredValue509];
                                             int recoveredValue565 = (recoveredValue564 + recoveredValue562);
                                             int recoveredValue566 = recoveredValue509 + (1);
                                             recoveredValue3[recoveredValue563] = recoveredValue565;
                                             int recoveredValue567 = (int)(recoveredValue566);
                                             int recoveredValue568 = (int)(recoveredValue566);
                                             recoveredValue509 = recoveredValue567;
                                             recoveredValue510 = recoveredValue568;
                                             continue looprecoveredValue511;
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue569 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u215A__u2525_();
                                    if (recoveredValue48 <= recoveredValue569) {
                                       if (recoveredValue45 <= recoveredValue20) {
                                          int recoveredValue570 = recoveredValue3[recoveredValue45];
                                          int recoveredValue571 = recoveredValue570;
                                          int recoveredValue572 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                          if (recoveredValue571 <= recoveredValue572) {
                                             int recoveredValue573 = (int)(recoveredValue31);
                                             int recoveredValue574 = (int)(recoveredValue20);
                                             com.spire.presentation.packages.sprgep recoveredValue575 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                             com.spire.presentation.packages.sprgep recoveredValue576 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                             recoveredValue19 = recoveredValue573;
                                             recoveredValue20 = recoveredValue574;
                                             recoveredValue21 = recoveredValue575;
                                             recoveredValue22 = recoveredValue576;
                                             continue looprecoveredValue23;
                                          } else {
                                             int recoveredValue577 = com.spire.presentation.packages.sprmbp.spr_u253C__u2525_((int)(recoveredValue48));
                                             int recoveredValue578 = recoveredValue577;
                                             int recoveredValue579 = com.spire.presentation.packages.sprmbp.spr_u2022__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue45), (int)(recoveredValue48), (int)(recoveredValue578));
                                             int recoveredValue580 = recoveredValue579;
                                             int recoveredValue581 = (recoveredValue571 - recoveredValue580);
                                             int recoveredValue582 = (recoveredValue578 << 16);
                                             int recoveredValue583 = (recoveredValue581 - recoveredValue582);
                                             int recoveredValue584 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                             if (recoveredValue583 <= recoveredValue584) {
                                                int recoveredValue585 = (int)(recoveredValue31);
                                                int recoveredValue586 = (int)(recoveredValue20);
                                                com.spire.presentation.packages.sprgep recoveredValue587 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                com.spire.presentation.packages.sprgep recoveredValue588 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                recoveredValue19 = recoveredValue585;
                                                recoveredValue20 = recoveredValue586;
                                                recoveredValue21 = recoveredValue587;
                                                recoveredValue22 = recoveredValue588;
                                                continue looprecoveredValue23;
                                             } else {
                                                int recoveredValue589 = com.spire.presentation.packages.sprmbp.spr_u203C__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue48), (int)(recoveredValue578));
                                                int recoveredValue590 = (recoveredValue580 + recoveredValue589);
                                                int recoveredValue591 = recoveredValue590;
                                                int recoveredValue592 = (recoveredValue571 - recoveredValue591);
                                                int recoveredValue593 = recoveredValue592;
                                                int recoveredValue594 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                if (recoveredValue592 <= recoveredValue594) {
                                                   int recoveredValue595 = (int)(recoveredValue31);
                                                   int recoveredValue596 = (int)(recoveredValue20);
                                                   com.spire.presentation.packages.sprgep recoveredValue597 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                   com.spire.presentation.packages.sprgep recoveredValue598 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                   recoveredValue19 = recoveredValue595;
                                                   recoveredValue20 = recoveredValue596;
                                                   recoveredValue21 = recoveredValue597;
                                                   recoveredValue22 = recoveredValue598;
                                                   continue looprecoveredValue23;
                                                } else {
                                                   ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2585__u2525_((int)(recoveredValue593));
                                                   ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u215B__u2505_((int)(recoveredValue45));
                                                   ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2525__u251E_((int)(recoveredValue48));
                                                   ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u252F__u2525_((int)(recoveredValue591));
                                                   int recoveredValue599 = (int)(recoveredValue31);
                                                   int recoveredValue600 = (int)(recoveredValue20);
                                                   com.spire.presentation.packages.sprgep recoveredValue601 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                   com.spire.presentation.packages.sprgep recoveredValue602 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                   recoveredValue19 = recoveredValue599;
                                                   recoveredValue20 = recoveredValue600;
                                                   recoveredValue21 = recoveredValue601;
                                                   recoveredValue22 = recoveredValue602;
                                                   continue looprecoveredValue23;
                                                }
                                             }
                                          }
                                       } else {
                                          int recoveredValue606;
                                          joinrecoveredValue603: {
                                    if (recoveredValue45 <= recoveredValue0) {
                                             recoveredValue606 = (int)(recoveredValue45);
                                             break joinrecoveredValue603;
                                          } else {
                                             recoveredValue606 = (int)(recoveredValue0);
                                             break joinrecoveredValue603;
                                          }
                                          }
                                          int recoveredValue607 = recoveredValue606;
                                          int recoveredValue608 = recoveredValue20;
                                          int recoveredValue609 = (int)(recoveredValue608);
                                          int recoveredValue610 = (int)(recoveredValue20);
                                          looprecoveredValue611: while (true) {
                                             if (recoveredValue610 >= recoveredValue607) {
                                                int recoveredValue612 = recoveredValue607;
                                                int recoveredValue625;
                                                joinrecoveredValue613: {
                                          if (recoveredValue45 <= recoveredValue0) {
                                                   int recoveredValue614 = recoveredValue3[recoveredValue45];
                                                   int recoveredValue615 = recoveredValue614;
                                                   recoveredValue625 = (int)(recoveredValue615);
                                                   break joinrecoveredValue613;
                                                } else {
                                                   int recoveredValue617 = recoveredValue3[recoveredValue0];
                                                   int recoveredValue618 = recoveredValue617;
                                                   int recoveredValue619 = (recoveredValue617 / recoveredValue0);
                                                   int recoveredValue620 = (recoveredValue45 - recoveredValue0);
                                                   int recoveredValue621 = (recoveredValue619 * recoveredValue620);
                                                   int recoveredValue622 = (recoveredValue617 + recoveredValue621);
                                                   int recoveredValue623 = recoveredValue622;
                                                   recoveredValue625 = (int)(recoveredValue623);
                                                   break joinrecoveredValue613;
                                                }
                                                }
                                                int recoveredValue626 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                if (recoveredValue625 <= recoveredValue626) {
                                                   int recoveredValue627 = (int)(recoveredValue31);
                                                   int recoveredValue628 = (int)(recoveredValue612);
                                                   com.spire.presentation.packages.sprgep recoveredValue629 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                   com.spire.presentation.packages.sprgep recoveredValue630 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                   recoveredValue19 = recoveredValue627;
                                                   recoveredValue20 = recoveredValue628;
                                                   recoveredValue21 = recoveredValue629;
                                                   recoveredValue22 = recoveredValue630;
                                                   continue looprecoveredValue23;
                                                } else {
                                                   int recoveredValue631 = com.spire.presentation.packages.sprmbp.spr_u253C__u2525_((int)(recoveredValue48));
                                                   int recoveredValue632 = recoveredValue631;
                                                   int recoveredValue633 = com.spire.presentation.packages.sprmbp.spr_u2022__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue45), (int)(recoveredValue48), (int)(recoveredValue632));
                                                   int recoveredValue634 = recoveredValue633;
                                                   int recoveredValue635 = (recoveredValue625 - recoveredValue634);
                                                   int recoveredValue636 = (recoveredValue632 << 16);
                                                   int recoveredValue637 = (recoveredValue635 - recoveredValue636);
                                                   int recoveredValue638 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                   if (recoveredValue637 <= recoveredValue638) {
                                                      int recoveredValue639 = (int)(recoveredValue31);
                                                      int recoveredValue640 = (int)(recoveredValue612);
                                                      com.spire.presentation.packages.sprgep recoveredValue641 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                      com.spire.presentation.packages.sprgep recoveredValue642 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                      recoveredValue19 = recoveredValue639;
                                                      recoveredValue20 = recoveredValue640;
                                                      recoveredValue21 = recoveredValue641;
                                                      recoveredValue22 = recoveredValue642;
                                                      continue looprecoveredValue23;
                                                   } else {
                                                      int recoveredValue643 = com.spire.presentation.packages.sprmbp.spr_u203C__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue48), (int)(recoveredValue632));
                                                      int recoveredValue644 = (recoveredValue634 + recoveredValue643);
                                                      int recoveredValue645 = recoveredValue644;
                                                      int recoveredValue646 = (recoveredValue625 - recoveredValue645);
                                                      int recoveredValue647 = recoveredValue646;
                                                      int recoveredValue648 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                      if (recoveredValue646 <= recoveredValue648) {
                                                         int recoveredValue649 = (int)(recoveredValue31);
                                                         int recoveredValue650 = (int)(recoveredValue612);
                                                         com.spire.presentation.packages.sprgep recoveredValue651 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                         com.spire.presentation.packages.sprgep recoveredValue652 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                         recoveredValue19 = recoveredValue649;
                                                         recoveredValue20 = recoveredValue650;
                                                         recoveredValue21 = recoveredValue651;
                                                         recoveredValue22 = recoveredValue652;
                                                         continue looprecoveredValue23;
                                                      } else {
                                                         ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2585__u2525_((int)(recoveredValue647));
                                                         ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u215B__u2505_((int)(recoveredValue45));
                                                         ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2525__u251E_((int)(recoveredValue48));
                                                         ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u252F__u2525_((int)(recoveredValue645));
                                                         int recoveredValue653 = (int)(recoveredValue31);
                                                         int recoveredValue654 = (int)(recoveredValue612);
                                                         com.spire.presentation.packages.sprgep recoveredValue655 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                         com.spire.presentation.packages.sprgep recoveredValue656 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                         recoveredValue19 = recoveredValue653;
                                                         recoveredValue20 = recoveredValue654;
                                                         recoveredValue21 = recoveredValue655;
                                                         recoveredValue22 = recoveredValue656;
                                                         continue looprecoveredValue23;
                                                      }
                                                   }
                                                }
                                             } else {
                                                com.spire.presentation.packages.sprrep recoveredValue657 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                                int recoveredValue658 = (arg1 + recoveredValue609);
                                                byte recoveredValue659 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue658));
                                                int recoveredValue660 = (recoveredValue659 & 255);
                                                int recoveredValue661 = ((com.spire.presentation.packages.sprrep)(recoveredValue657)).spr_u2242__u2526_((int)(recoveredValue660));
                                                int recoveredValue662 = recoveredValue661;
                                                int recoveredValue663 = (recoveredValue609 + 1);
                                                int recoveredValue664 = recoveredValue3[recoveredValue609];
                                                int recoveredValue665 = (recoveredValue664 + recoveredValue662);
                                                int recoveredValue666 = recoveredValue609 + (1);
                                                recoveredValue3[recoveredValue663] = recoveredValue665;
                                                int recoveredValue667 = (int)(recoveredValue666);
                                                int recoveredValue668 = (int)(recoveredValue666);
                                                recoveredValue609 = recoveredValue667;
                                                recoveredValue610 = recoveredValue668;
                                                continue looprecoveredValue611;
                                             }
                                          }
                                       }
                                    } else {
                                       int recoveredValue669 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2031__u2013_();
                                       int recoveredValue670 = (recoveredValue669 - 2);
                                       if (recoveredValue45 > recoveredValue670) {
                                          int recoveredValue671 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u215A__u2525_();
                                          int recoveredValue672 = (recoveredValue671 << 3);
                                          if (recoveredValue48 <= recoveredValue672) {
                                             if (recoveredValue45 <= recoveredValue20) {
                                                int recoveredValue673 = recoveredValue3[recoveredValue45];
                                                int recoveredValue674 = recoveredValue673;
                                                int recoveredValue675 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                if (recoveredValue674 <= recoveredValue675) {
                                                   int recoveredValue676 = (int)(recoveredValue31);
                                                   int recoveredValue677 = (int)(recoveredValue20);
                                                   com.spire.presentation.packages.sprgep recoveredValue678 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                   com.spire.presentation.packages.sprgep recoveredValue679 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                   recoveredValue19 = recoveredValue676;
                                                   recoveredValue20 = recoveredValue677;
                                                   recoveredValue21 = recoveredValue678;
                                                   recoveredValue22 = recoveredValue679;
                                                   continue looprecoveredValue23;
                                                } else {
                                                   int recoveredValue680 = com.spire.presentation.packages.sprmbp.spr_u253C__u2525_((int)(recoveredValue48));
                                                   int recoveredValue681 = recoveredValue680;
                                                   int recoveredValue682 = com.spire.presentation.packages.sprmbp.spr_u2022__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue45), (int)(recoveredValue48), (int)(recoveredValue681));
                                                   int recoveredValue683 = recoveredValue682;
                                                   int recoveredValue684 = (recoveredValue674 - recoveredValue683);
                                                   int recoveredValue685 = (recoveredValue681 << 16);
                                                   int recoveredValue686 = (recoveredValue684 - recoveredValue685);
                                                   int recoveredValue687 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                   if (recoveredValue686 <= recoveredValue687) {
                                                      int recoveredValue688 = (int)(recoveredValue31);
                                                      int recoveredValue689 = (int)(recoveredValue20);
                                                      com.spire.presentation.packages.sprgep recoveredValue690 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                      com.spire.presentation.packages.sprgep recoveredValue691 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                      recoveredValue19 = recoveredValue688;
                                                      recoveredValue20 = recoveredValue689;
                                                      recoveredValue21 = recoveredValue690;
                                                      recoveredValue22 = recoveredValue691;
                                                      continue looprecoveredValue23;
                                                   } else {
                                                      int recoveredValue692 = com.spire.presentation.packages.sprmbp.spr_u203C__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue48), (int)(recoveredValue681));
                                                      int recoveredValue693 = (recoveredValue683 + recoveredValue692);
                                                      int recoveredValue694 = recoveredValue693;
                                                      int recoveredValue695 = (recoveredValue674 - recoveredValue694);
                                                      int recoveredValue696 = recoveredValue695;
                                                      int recoveredValue697 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                      if (recoveredValue695 <= recoveredValue697) {
                                                         int recoveredValue698 = (int)(recoveredValue31);
                                                         int recoveredValue699 = (int)(recoveredValue20);
                                                         com.spire.presentation.packages.sprgep recoveredValue700 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                         com.spire.presentation.packages.sprgep recoveredValue701 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                         recoveredValue19 = recoveredValue698;
                                                         recoveredValue20 = recoveredValue699;
                                                         recoveredValue21 = recoveredValue700;
                                                         recoveredValue22 = recoveredValue701;
                                                         continue looprecoveredValue23;
                                                      } else {
                                                         ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2585__u2525_((int)(recoveredValue696));
                                                         ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u215B__u2505_((int)(recoveredValue45));
                                                         ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2525__u251E_((int)(recoveredValue48));
                                                         ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u252F__u2525_((int)(recoveredValue694));
                                                         int recoveredValue702 = (int)(recoveredValue31);
                                                         int recoveredValue703 = (int)(recoveredValue20);
                                                         com.spire.presentation.packages.sprgep recoveredValue704 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                         com.spire.presentation.packages.sprgep recoveredValue705 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                         recoveredValue19 = recoveredValue702;
                                                         recoveredValue20 = recoveredValue703;
                                                         recoveredValue21 = recoveredValue704;
                                                         recoveredValue22 = recoveredValue705;
                                                         continue looprecoveredValue23;
                                                      }
                                                   }
                                                }
                                             } else {
                                                int recoveredValue709;
                                                joinrecoveredValue706: {
                                          if (recoveredValue45 <= recoveredValue0) {
                                                   recoveredValue709 = (int)(recoveredValue45);
                                                   break joinrecoveredValue706;
                                                } else {
                                                   recoveredValue709 = (int)(recoveredValue0);
                                                   break joinrecoveredValue706;
                                                }
                                                }
                                                int recoveredValue710 = recoveredValue709;
                                                int recoveredValue711 = recoveredValue20;
                                                int recoveredValue712 = (int)(recoveredValue711);
                                                int recoveredValue713 = (int)(recoveredValue20);
                                                looprecoveredValue714: while (true) {
                                                   if (recoveredValue713 >= recoveredValue710) {
                                                      int recoveredValue715 = recoveredValue710;
                                                      int recoveredValue728;
                                                      joinrecoveredValue716: {
                                                if (recoveredValue45 <= recoveredValue0) {
                                                         int recoveredValue717 = recoveredValue3[recoveredValue45];
                                                         int recoveredValue718 = recoveredValue717;
                                                         recoveredValue728 = (int)(recoveredValue718);
                                                         break joinrecoveredValue716;
                                                      } else {
                                                         int recoveredValue720 = recoveredValue3[recoveredValue0];
                                                         int recoveredValue721 = recoveredValue720;
                                                         int recoveredValue722 = (recoveredValue720 / recoveredValue0);
                                                         int recoveredValue723 = (recoveredValue45 - recoveredValue0);
                                                         int recoveredValue724 = (recoveredValue722 * recoveredValue723);
                                                         int recoveredValue725 = (recoveredValue720 + recoveredValue724);
                                                         int recoveredValue726 = recoveredValue725;
                                                         recoveredValue728 = (int)(recoveredValue726);
                                                         break joinrecoveredValue716;
                                                      }
                                                      }
                                                      int recoveredValue729 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                      if (recoveredValue728 <= recoveredValue729) {
                                                         int recoveredValue730 = (int)(recoveredValue31);
                                                         int recoveredValue731 = (int)(recoveredValue715);
                                                         com.spire.presentation.packages.sprgep recoveredValue732 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                         com.spire.presentation.packages.sprgep recoveredValue733 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                         recoveredValue19 = recoveredValue730;
                                                         recoveredValue20 = recoveredValue731;
                                                         recoveredValue21 = recoveredValue732;
                                                         recoveredValue22 = recoveredValue733;
                                                         continue looprecoveredValue23;
                                                      } else {
                                                         int recoveredValue734 = com.spire.presentation.packages.sprmbp.spr_u253C__u2525_((int)(recoveredValue48));
                                                         int recoveredValue735 = recoveredValue734;
                                                         int recoveredValue736 = com.spire.presentation.packages.sprmbp.spr_u2022__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue45), (int)(recoveredValue48), (int)(recoveredValue735));
                                                         int recoveredValue737 = recoveredValue736;
                                                         int recoveredValue738 = (recoveredValue728 - recoveredValue737);
                                                         int recoveredValue739 = (recoveredValue735 << 16);
                                                         int recoveredValue740 = (recoveredValue738 - recoveredValue739);
                                                         int recoveredValue741 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                         if (recoveredValue740 <= recoveredValue741) {
                                                            int recoveredValue742 = (int)(recoveredValue31);
                                                            int recoveredValue743 = (int)(recoveredValue715);
                                                            com.spire.presentation.packages.sprgep recoveredValue744 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                            com.spire.presentation.packages.sprgep recoveredValue745 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                            recoveredValue19 = recoveredValue742;
                                                            recoveredValue20 = recoveredValue743;
                                                            recoveredValue21 = recoveredValue744;
                                                            recoveredValue22 = recoveredValue745;
                                                            continue looprecoveredValue23;
                                                         } else {
                                                            int recoveredValue746 = com.spire.presentation.packages.sprmbp.spr_u203C__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue48), (int)(recoveredValue735));
                                                            int recoveredValue747 = (recoveredValue737 + recoveredValue746);
                                                            int recoveredValue748 = recoveredValue747;
                                                            int recoveredValue749 = (recoveredValue728 - recoveredValue748);
                                                            int recoveredValue750 = recoveredValue749;
                                                            int recoveredValue751 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                            if (recoveredValue749 <= recoveredValue751) {
                                                               int recoveredValue752 = (int)(recoveredValue31);
                                                               int recoveredValue753 = (int)(recoveredValue715);
                                                               com.spire.presentation.packages.sprgep recoveredValue754 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                               com.spire.presentation.packages.sprgep recoveredValue755 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                               recoveredValue19 = recoveredValue752;
                                                               recoveredValue20 = recoveredValue753;
                                                               recoveredValue21 = recoveredValue754;
                                                               recoveredValue22 = recoveredValue755;
                                                               continue looprecoveredValue23;
                                                            } else {
                                                               ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2585__u2525_((int)(recoveredValue750));
                                                               ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u215B__u2505_((int)(recoveredValue45));
                                                               ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2525__u251E_((int)(recoveredValue48));
                                                               ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u252F__u2525_((int)(recoveredValue748));
                                                               int recoveredValue756 = (int)(recoveredValue31);
                                                               int recoveredValue757 = (int)(recoveredValue715);
                                                               com.spire.presentation.packages.sprgep recoveredValue758 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                               com.spire.presentation.packages.sprgep recoveredValue759 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                               recoveredValue19 = recoveredValue756;
                                                               recoveredValue20 = recoveredValue757;
                                                               recoveredValue21 = recoveredValue758;
                                                               recoveredValue22 = recoveredValue759;
                                                               continue looprecoveredValue23;
                                                            }
                                                         }
                                                      }
                                                   } else {
                                                      com.spire.presentation.packages.sprrep recoveredValue760 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                                      int recoveredValue761 = (arg1 + recoveredValue712);
                                                      byte recoveredValue762 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue761));
                                                      int recoveredValue763 = (recoveredValue762 & 255);
                                                      int recoveredValue764 = ((com.spire.presentation.packages.sprrep)(recoveredValue760)).spr_u2242__u2526_((int)(recoveredValue763));
                                                      int recoveredValue765 = recoveredValue764;
                                                      int recoveredValue766 = (recoveredValue712 + 1);
                                                      int recoveredValue767 = recoveredValue3[recoveredValue712];
                                                      int recoveredValue768 = (recoveredValue767 + recoveredValue765);
                                                      int recoveredValue769 = recoveredValue712 + (1);
                                                      recoveredValue3[recoveredValue766] = recoveredValue768;
                                                      int recoveredValue770 = (int)(recoveredValue769);
                                                      int recoveredValue771 = (int)(recoveredValue769);
                                                      recoveredValue712 = recoveredValue770;
                                                      recoveredValue713 = recoveredValue771;
                                                      continue looprecoveredValue714;
                                                   }
                                                }
                                             }
                                          } else {
                                             int recoveredValue772 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2031__u2013_();
                                             if (recoveredValue45 >= recoveredValue772) {
                                                int recoveredValue773 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u215A__u2525_();
                                                int recoveredValue774 = (recoveredValue773 << 4);
                                                if (recoveredValue48 <= recoveredValue774) {
                                                   if (recoveredValue45 <= recoveredValue20) {
                                                      int recoveredValue775 = recoveredValue3[recoveredValue45];
                                                      int recoveredValue776 = recoveredValue775;
                                                      int recoveredValue777 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                      if (recoveredValue776 <= recoveredValue777) {
                                                         int recoveredValue778 = (int)(recoveredValue31);
                                                         int recoveredValue779 = (int)(recoveredValue20);
                                                         com.spire.presentation.packages.sprgep recoveredValue780 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                         com.spire.presentation.packages.sprgep recoveredValue781 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                         recoveredValue19 = recoveredValue778;
                                                         recoveredValue20 = recoveredValue779;
                                                         recoveredValue21 = recoveredValue780;
                                                         recoveredValue22 = recoveredValue781;
                                                         continue looprecoveredValue23;
                                                      } else {
                                                         int recoveredValue782 = com.spire.presentation.packages.sprmbp.spr_u253C__u2525_((int)(recoveredValue48));
                                                         int recoveredValue783 = recoveredValue782;
                                                         int recoveredValue784 = com.spire.presentation.packages.sprmbp.spr_u2022__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue45), (int)(recoveredValue48), (int)(recoveredValue783));
                                                         int recoveredValue785 = recoveredValue784;
                                                         int recoveredValue786 = (recoveredValue776 - recoveredValue785);
                                                         int recoveredValue787 = (recoveredValue783 << 16);
                                                         int recoveredValue788 = (recoveredValue786 - recoveredValue787);
                                                         int recoveredValue789 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                         if (recoveredValue788 <= recoveredValue789) {
                                                            int recoveredValue790 = (int)(recoveredValue31);
                                                            int recoveredValue791 = (int)(recoveredValue20);
                                                            com.spire.presentation.packages.sprgep recoveredValue792 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                            com.spire.presentation.packages.sprgep recoveredValue793 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                            recoveredValue19 = recoveredValue790;
                                                            recoveredValue20 = recoveredValue791;
                                                            recoveredValue21 = recoveredValue792;
                                                            recoveredValue22 = recoveredValue793;
                                                            continue looprecoveredValue23;
                                                         } else {
                                                            int recoveredValue794 = com.spire.presentation.packages.sprmbp.spr_u203C__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue48), (int)(recoveredValue783));
                                                            int recoveredValue795 = (recoveredValue785 + recoveredValue794);
                                                            int recoveredValue796 = recoveredValue795;
                                                            int recoveredValue797 = (recoveredValue776 - recoveredValue796);
                                                            int recoveredValue798 = recoveredValue797;
                                                            int recoveredValue799 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                            if (recoveredValue797 <= recoveredValue799) {
                                                               int recoveredValue800 = (int)(recoveredValue31);
                                                               int recoveredValue801 = (int)(recoveredValue20);
                                                               com.spire.presentation.packages.sprgep recoveredValue802 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                               com.spire.presentation.packages.sprgep recoveredValue803 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                               recoveredValue19 = recoveredValue800;
                                                               recoveredValue20 = recoveredValue801;
                                                               recoveredValue21 = recoveredValue802;
                                                               recoveredValue22 = recoveredValue803;
                                                               continue looprecoveredValue23;
                                                            } else {
                                                               ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2585__u2525_((int)(recoveredValue798));
                                                               ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u215B__u2505_((int)(recoveredValue45));
                                                               ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2525__u251E_((int)(recoveredValue48));
                                                               ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u252F__u2525_((int)(recoveredValue796));
                                                               int recoveredValue804 = (int)(recoveredValue31);
                                                               int recoveredValue805 = (int)(recoveredValue20);
                                                               com.spire.presentation.packages.sprgep recoveredValue806 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                               com.spire.presentation.packages.sprgep recoveredValue807 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                               recoveredValue19 = recoveredValue804;
                                                               recoveredValue20 = recoveredValue805;
                                                               recoveredValue21 = recoveredValue806;
                                                               recoveredValue22 = recoveredValue807;
                                                               continue looprecoveredValue23;
                                                            }
                                                         }
                                                      }
                                                   } else {
                                                      int recoveredValue811;
                                                      joinrecoveredValue808: {
                                                if (recoveredValue45 <= recoveredValue0) {
                                                         recoveredValue811 = (int)(recoveredValue45);
                                                         break joinrecoveredValue808;
                                                      } else {
                                                         recoveredValue811 = (int)(recoveredValue0);
                                                         break joinrecoveredValue808;
                                                      }
                                                      }
                                                      int recoveredValue812 = recoveredValue811;
                                                      int recoveredValue813 = recoveredValue20;
                                                      int recoveredValue814 = (int)(recoveredValue813);
                                                      int recoveredValue815 = (int)(recoveredValue20);
                                                      looprecoveredValue816: while (true) {
                                                         if (recoveredValue815 >= recoveredValue812) {
                                                            int recoveredValue817 = recoveredValue812;
                                                            int recoveredValue830;
                                                            joinrecoveredValue818: {
                                                      if (recoveredValue45 <= recoveredValue0) {
                                                               int recoveredValue819 = recoveredValue3[recoveredValue45];
                                                               int recoveredValue820 = recoveredValue819;
                                                               recoveredValue830 = (int)(recoveredValue820);
                                                               break joinrecoveredValue818;
                                                            } else {
                                                               int recoveredValue822 = recoveredValue3[recoveredValue0];
                                                               int recoveredValue823 = recoveredValue822;
                                                               int recoveredValue824 = (recoveredValue822 / recoveredValue0);
                                                               int recoveredValue825 = (recoveredValue45 - recoveredValue0);
                                                               int recoveredValue826 = (recoveredValue824 * recoveredValue825);
                                                               int recoveredValue827 = (recoveredValue822 + recoveredValue826);
                                                               int recoveredValue828 = recoveredValue827;
                                                               recoveredValue830 = (int)(recoveredValue828);
                                                               break joinrecoveredValue818;
                                                            }
                                                            }
                                                            int recoveredValue831 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                            if (recoveredValue830 <= recoveredValue831) {
                                                               int recoveredValue832 = (int)(recoveredValue31);
                                                               int recoveredValue833 = (int)(recoveredValue817);
                                                               com.spire.presentation.packages.sprgep recoveredValue834 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                               com.spire.presentation.packages.sprgep recoveredValue835 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                               recoveredValue19 = recoveredValue832;
                                                               recoveredValue20 = recoveredValue833;
                                                               recoveredValue21 = recoveredValue834;
                                                               recoveredValue22 = recoveredValue835;
                                                               continue looprecoveredValue23;
                                                            } else {
                                                               int recoveredValue836 = com.spire.presentation.packages.sprmbp.spr_u253C__u2525_((int)(recoveredValue48));
                                                               int recoveredValue837 = recoveredValue836;
                                                               int recoveredValue838 = com.spire.presentation.packages.sprmbp.spr_u2022__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue45), (int)(recoveredValue48), (int)(recoveredValue837));
                                                               int recoveredValue839 = recoveredValue838;
                                                               int recoveredValue840 = (recoveredValue830 - recoveredValue839);
                                                               int recoveredValue841 = (recoveredValue837 << 16);
                                                               int recoveredValue842 = (recoveredValue840 - recoveredValue841);
                                                               int recoveredValue843 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                               if (recoveredValue842 <= recoveredValue843) {
                                                                  int recoveredValue844 = (int)(recoveredValue31);
                                                                  int recoveredValue845 = (int)(recoveredValue817);
                                                                  com.spire.presentation.packages.sprgep recoveredValue846 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                                  com.spire.presentation.packages.sprgep recoveredValue847 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                                  recoveredValue19 = recoveredValue844;
                                                                  recoveredValue20 = recoveredValue845;
                                                                  recoveredValue21 = recoveredValue846;
                                                                  recoveredValue22 = recoveredValue847;
                                                                  continue looprecoveredValue23;
                                                               } else {
                                                                  int recoveredValue848 = com.spire.presentation.packages.sprmbp.spr_u203C__u251E_((com.spire.presentation.packages.sprugp)(arg0), (int)(recoveredValue48), (int)(recoveredValue837));
                                                                  int recoveredValue849 = (recoveredValue839 + recoveredValue848);
                                                                  int recoveredValue850 = recoveredValue849;
                                                                  int recoveredValue851 = (recoveredValue830 - recoveredValue850);
                                                                  int recoveredValue852 = recoveredValue851;
                                                                  int recoveredValue853 = ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2595__u2525_();
                                                                  if (recoveredValue851 <= recoveredValue853) {
                                                                     int recoveredValue854 = (int)(recoveredValue31);
                                                                     int recoveredValue855 = (int)(recoveredValue817);
                                                                     com.spire.presentation.packages.sprgep recoveredValue856 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                                     com.spire.presentation.packages.sprgep recoveredValue857 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                                     recoveredValue19 = recoveredValue854;
                                                                     recoveredValue20 = recoveredValue855;
                                                                     recoveredValue21 = recoveredValue856;
                                                                     recoveredValue22 = recoveredValue857;
                                                                     continue looprecoveredValue23;
                                                                  } else {
                                                                     ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2585__u2525_((int)(recoveredValue852));
                                                                     ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u215B__u2505_((int)(recoveredValue45));
                                                                     ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u2525__u251E_((int)(recoveredValue48));
                                                                     ((com.spire.presentation.packages.sprgmp)(recoveredValue6)).spr_u252F__u2525_((int)(recoveredValue850));
                                                                     int recoveredValue858 = (int)(recoveredValue31);
                                                                     int recoveredValue859 = (int)(recoveredValue817);
                                                                     com.spire.presentation.packages.sprgep recoveredValue860 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                                     com.spire.presentation.packages.sprgep recoveredValue861 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                                     recoveredValue19 = recoveredValue858;
                                                                     recoveredValue20 = recoveredValue859;
                                                                     recoveredValue21 = recoveredValue860;
                                                                     recoveredValue22 = recoveredValue861;
                                                                     continue looprecoveredValue23;
                                                                  }
                                                               }
                                                            }
                                                         } else {
                                                            com.spire.presentation.packages.sprrep recoveredValue862 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2509__u251E_();
                                                            int recoveredValue863 = (arg1 + recoveredValue814);
                                                            byte recoveredValue864 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2521__u2525_((int)(recoveredValue863));
                                                            int recoveredValue865 = (recoveredValue864 & 255);
                                                            int recoveredValue866 = ((com.spire.presentation.packages.sprrep)(recoveredValue862)).spr_u2242__u2526_((int)(recoveredValue865));
                                                            int recoveredValue867 = recoveredValue866;
                                                            int recoveredValue868 = (recoveredValue814 + 1);
                                                            int recoveredValue869 = recoveredValue3[recoveredValue814];
                                                            int recoveredValue870 = (recoveredValue869 + recoveredValue867);
                                                            int recoveredValue871 = recoveredValue814 + (1);
                                                            recoveredValue3[recoveredValue868] = recoveredValue870;
                                                            int recoveredValue872 = (int)(recoveredValue871);
                                                            int recoveredValue873 = (int)(recoveredValue871);
                                                            recoveredValue814 = recoveredValue872;
                                                            recoveredValue815 = recoveredValue873;
                                                            continue looprecoveredValue816;
                                                         }
                                                      }
                                                   }
                                                } else {
                                                   int recoveredValue874 = (int)(recoveredValue31);
                                                   com.spire.presentation.packages.sprgep recoveredValue875 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                   com.spire.presentation.packages.sprgep recoveredValue876 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                   com.spire.presentation.packages.sprgep recoveredValue877 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                   recoveredValue24 = recoveredValue874;
                                                   recoveredValue25 = recoveredValue875;
                                                   recoveredValue26 = recoveredValue876;
                                                   recoveredValue27 = recoveredValue877;
                                                   continue looprecoveredValue28;
                                                }
                                             } else {
                                                int recoveredValue878 = (int)(recoveredValue31);
                                                com.spire.presentation.packages.sprgep recoveredValue879 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                                com.spire.presentation.packages.sprgep recoveredValue880 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                com.spire.presentation.packages.sprgep recoveredValue881 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                                recoveredValue24 = recoveredValue878;
                                                recoveredValue25 = recoveredValue879;
                                                recoveredValue26 = recoveredValue880;
                                                recoveredValue27 = recoveredValue881;
                                                continue looprecoveredValue28;
                                             }
                                          }
                                       } else {
                                          int recoveredValue882 = (int)(recoveredValue31);
                                          com.spire.presentation.packages.sprgep recoveredValue883 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                          com.spire.presentation.packages.sprgep recoveredValue884 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                          com.spire.presentation.packages.sprgep recoveredValue885 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                          recoveredValue24 = recoveredValue882;
                                          recoveredValue25 = recoveredValue883;
                                          recoveredValue26 = recoveredValue884;
                                          recoveredValue27 = recoveredValue885;
                                          continue looprecoveredValue28;
                                       }
                                    }
                                 }
                              } else {
                                 int recoveredValue886 = (int)(recoveredValue31);
                                 com.spire.presentation.packages.sprgep recoveredValue887 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                                 com.spire.presentation.packages.sprgep recoveredValue888 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                 com.spire.presentation.packages.sprgep recoveredValue889 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                                 recoveredValue24 = recoveredValue886;
                                 recoveredValue25 = recoveredValue887;
                                 recoveredValue26 = recoveredValue888;
                                 recoveredValue27 = recoveredValue889;
                                 continue looprecoveredValue28;
                              }
                           }
                        } else {
                           int recoveredValue890 = (int)(recoveredValue31);
                           com.spire.presentation.packages.sprgep recoveredValue891 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                           com.spire.presentation.packages.sprgep recoveredValue892 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                           com.spire.presentation.packages.sprgep recoveredValue893 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                           recoveredValue24 = recoveredValue890;
                           recoveredValue25 = recoveredValue891;
                           recoveredValue26 = recoveredValue892;
                           recoveredValue27 = recoveredValue893;
                           continue looprecoveredValue28;
                        }
                     } else {
                        int recoveredValue894 = (int)(recoveredValue31);
                        com.spire.presentation.packages.sprgep recoveredValue895 = (com.spire.presentation.packages.sprgep)(recoveredValue34);
                        com.spire.presentation.packages.sprgep recoveredValue896 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                        com.spire.presentation.packages.sprgep recoveredValue897 = (com.spire.presentation.packages.sprgep)(recoveredValue36);
                        recoveredValue24 = recoveredValue894;
                        recoveredValue25 = recoveredValue895;
                        recoveredValue26 = recoveredValue896;
                        recoveredValue27 = recoveredValue897;
                        continue looprecoveredValue28;
                     }
                  }
               }
            }
         }
      }
   }

   private static int spr_u203C__u251E_(com.spire.presentation.packages.sprugp arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg1 - 1);
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (arg2 - 1);
      int recoveredValue3 = (recoveredValue2 * 3);
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = recoveredValue4;
      int recoveredValue7 = (int)(recoveredValue5);
      int recoveredValue8 = (int)(recoveredValue6);
      int recoveredValue9 = (int)(recoveredValue4);
      looprecoveredValue10: while (true) {
         if (recoveredValue9 < 0) {
            return (int)(recoveredValue7);
         } else {
            int recoveredValue11 = (recoveredValue1 >> recoveredValue8);
            int recoveredValue12 = (recoveredValue11 & 7);
            int recoveredValue13 = recoveredValue12;
            com.spire.presentation.packages.sprrep recoveredValue14 = ((com.spire.presentation.packages.sprugp)(arg0)).spr_u2590__u2525_();
            int recoveredValue15 = recoveredValue8 + (-3);
            int recoveredValue16 = ((com.spire.presentation.packages.sprrep)(recoveredValue14)).spr_u2242__u2526_((int)(recoveredValue13));
            int recoveredValue17 = (recoveredValue7 + recoveredValue16);
            int recoveredValue18 = recoveredValue17;
            int recoveredValue19 = (int)(recoveredValue18);
            int recoveredValue20 = (int)(recoveredValue15);
            int recoveredValue21 = (int)(recoveredValue15);
            recoveredValue7 = recoveredValue19;
            recoveredValue8 = recoveredValue20;
            recoveredValue9 = recoveredValue21;
            continue looprecoveredValue10;
         }
      }
   }


   public sprmbp() {
      super();
      return;
   }
}
