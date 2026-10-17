package com.spire.presentation.packages;

public class sprmze {
   public spricf[] spr_u2026_;
   private sprnhf spr_u203C_;
   private spricf spr_u201D_;
   public spricf[] spr_u2031_;

   public spricf[] spr_u2109__u2021_/* $VF was: spr℉‡ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 2 << 1;
      int l1 = 1 << 3 ^ 5;
      int i2 = 5 << 4 ^ 2 << 2 ^ 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprmze(sprnhf sprnhf, spricf spricf) {
      this.spr_u203C_ = sprnhf;
      this.spr_u201D_ = spricf;
      this.spr_u2121__u2021_/* $VF was: spr℡‡ */();
      this.spr_u2578__u2021_/* $VF was: spr╸‡ */();
   }

   public spricf[] spr_u251E__u2020_/* $VF was: spr┞† */() {
      return this.spr_u2026_;
   }

   private void spr_u2121__u2021_() {
      com.spire.presentation.packages.spricf recoveredValue0 = ((com.spire.presentation.packages.sprmze)(this)).spr_u201D_;
      int recoveredValue1 = ((com.spire.presentation.packages.spricf)(recoveredValue0)).spr_u2528_();
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.spricf[] recoveredValue3 = new com.spire.presentation.packages.spricf[recoveredValue1];
      ((com.spire.presentation.packages.sprmze)(this)).spr_u2031_ = recoveredValue3;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = (recoveredValue2 >> 1);
         if (recoveredValue6 >= recoveredValue8) {
            int recoveredValue9 = (recoveredValue2 >> 1);
            int recoveredValue10 = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue9);
            looprecoveredValue13: while (true) {
               if (recoveredValue12 >= recoveredValue2) {
                  return;
               } else {
                  int recoveredValue14 = (recoveredValue11 << 1);
                  int recoveredValue15 = (recoveredValue14 + 1);
                  int[] recoveredValue16 = new int[recoveredValue15];
                  int[] recoveredValue17 = recoveredValue16;
                  int recoveredValue18 = (recoveredValue11 << 1);
                  recoveredValue16[recoveredValue18] = 1;
                  com.spire.presentation.packages.spricf recoveredValue21 = new com.spire.presentation.packages.spricf((com.spire.presentation.packages.sprnhf)((((com.spire.presentation.packages.sprmze)(this)).spr_u203C_)), (int[])(recoveredValue17));
                  com.spire.presentation.packages.spricf recoveredValue22 = recoveredValue21;
                  com.spire.presentation.packages.spricf[] recoveredValue23 = ((com.spire.presentation.packages.sprmze)(this)).spr_u2031_;
                  com.spire.presentation.packages.spricf recoveredValue24 = ((com.spire.presentation.packages.sprmze)(this)).spr_u201D_;
                  com.spire.presentation.packages.spricf recoveredValue25 = ((com.spire.presentation.packages.spricf)(recoveredValue22)).spr_u25D1__u222D_((com.spire.presentation.packages.spricf)(recoveredValue24));
                  int recoveredValue26 = recoveredValue11 + (1);
                  ((java.lang.Object[])(recoveredValue23))[recoveredValue11] = recoveredValue25;
                  int recoveredValue27 = (int)(recoveredValue26);
                  int recoveredValue28 = (int)(recoveredValue26);
                  recoveredValue11 = recoveredValue27;
                  recoveredValue12 = recoveredValue28;
                  continue looprecoveredValue13;
               }
            }
         } else {
            int recoveredValue29 = (recoveredValue5 << 1);
            int recoveredValue30 = (recoveredValue29 + 1);
            int[] recoveredValue31 = new int[recoveredValue30];
            int[] recoveredValue32 = recoveredValue31;
            int recoveredValue33 = (recoveredValue5 << 1);
            recoveredValue32[recoveredValue33] = 1;
            com.spire.presentation.packages.spricf[] recoveredValue34 = ((com.spire.presentation.packages.sprmze)(this)).spr_u2031_;
            com.spire.presentation.packages.spricf recoveredValue37 = new com.spire.presentation.packages.spricf((com.spire.presentation.packages.sprnhf)((((com.spire.presentation.packages.sprmze)(this)).spr_u203C_)), (int[])(recoveredValue32));
            int recoveredValue38 = recoveredValue5 + (1);
            ((java.lang.Object[])(recoveredValue34))[recoveredValue5] = recoveredValue37;
            int recoveredValue39 = (int)(recoveredValue38);
            int recoveredValue40 = (int)(recoveredValue38);
            recoveredValue5 = recoveredValue39;
            recoveredValue6 = recoveredValue40;
            continue looprecoveredValue7;
         }
      }
   }

   private void spr_u2578__u2021_() {
      com.spire.presentation.packages.spricf recoveredValue0 = ((com.spire.presentation.packages.sprmze)(this)).spr_u201D_;
      int recoveredValue1 = ((com.spire.presentation.packages.spricf)(recoveredValue0)).spr_u2528_();
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.spricf[] recoveredValue3 = new com.spire.presentation.packages.spricf[recoveredValue1];
      com.spire.presentation.packages.spricf[] recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (recoveredValue2 - 1);
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(recoveredValue5);
      looprecoveredValue9: while (true) {
         if (recoveredValue8 < 0) {
            com.spire.presentation.packages.spricf[] recoveredValue10 = new com.spire.presentation.packages.spricf[recoveredValue2];
            ((com.spire.presentation.packages.sprmze)(this)).spr_u2026_ = recoveredValue10;
            int recoveredValue11 = (recoveredValue2 - 1);
            int recoveredValue12 = recoveredValue11;
            int recoveredValue13 = (int)(recoveredValue12);
            int recoveredValue14 = (int)(recoveredValue11);
            looprecoveredValue15: while (true) {
               if (recoveredValue14 < 0) {
                  int recoveredValue16 = 0;
                  int recoveredValue17 = (int)(recoveredValue16);
                  int recoveredValue18 = (int)(0);
                  looprecoveredValue19: while (true) {
                     if (recoveredValue18 >= recoveredValue2) {
                        return;
                     } else {
                        com.spire.presentation.packages.spricf recoveredValue20 = recoveredValue4[recoveredValue17];
                        int recoveredValue21 = ((com.spire.presentation.packages.spricf)(recoveredValue20)).spr_u2243__u2020_((int)(recoveredValue17));
                        if (recoveredValue21 != 0) {
                           com.spire.presentation.packages.spricf recoveredValue22 = recoveredValue4[recoveredValue17];
                           int recoveredValue23 = ((com.spire.presentation.packages.spricf)(recoveredValue22)).spr_u2243__u2020_((int)(recoveredValue17));
                           int recoveredValue24 = recoveredValue23;
                           com.spire.presentation.packages.sprnhf recoveredValue25 = ((com.spire.presentation.packages.sprmze)(this)).spr_u203C_;
                           int recoveredValue26 = ((com.spire.presentation.packages.sprnhf)(recoveredValue25)).spr_u232C__u2042_((int)(recoveredValue24));
                           int recoveredValue27 = recoveredValue26;
                           com.spire.presentation.packages.spricf recoveredValue28 = recoveredValue4[recoveredValue17];
                           ((com.spire.presentation.packages.spricf)(recoveredValue28)).spr_u2515__u2020_((int)(recoveredValue27));
                           com.spire.presentation.packages.spricf[] recoveredValue29 = ((com.spire.presentation.packages.sprmze)(this)).spr_u2026_;
                           com.spire.presentation.packages.spricf recoveredValue30 = recoveredValue29[recoveredValue17];
                           ((com.spire.presentation.packages.spricf)(recoveredValue30)).spr_u2515__u2020_((int)(recoveredValue27));
                           int recoveredValue31 = 0;
                           int recoveredValue32 = (int)(recoveredValue24);
                           int recoveredValue33 = (int)(recoveredValue31);
                           int recoveredValue34 = (int)(0);
                           looprecoveredValue35: while (true) {
                              if (recoveredValue34 >= recoveredValue2) {
                                 int recoveredValue36 = recoveredValue17 + (1);
                                 int recoveredValue37 = (int)(recoveredValue36);
                                 int recoveredValue38 = (int)(recoveredValue36);
                                 recoveredValue17 = recoveredValue37;
                                 recoveredValue18 = recoveredValue38;
                                 continue looprecoveredValue19;
                              } else {
                                 if (recoveredValue33 == recoveredValue17) {
                                    int recoveredValue39 = recoveredValue33 + (1);
                                    int recoveredValue40 = (int)(recoveredValue32);
                                    int recoveredValue41 = (int)(recoveredValue39);
                                    int recoveredValue42 = (int)(recoveredValue39);
                                    recoveredValue32 = recoveredValue40;
                                    recoveredValue33 = recoveredValue41;
                                    recoveredValue34 = recoveredValue42;
                                    continue looprecoveredValue35;
                                 } else {
                                    com.spire.presentation.packages.spricf recoveredValue43 = recoveredValue4[recoveredValue33];
                                    int recoveredValue44 = ((com.spire.presentation.packages.spricf)(recoveredValue43)).spr_u2243__u2020_((int)(recoveredValue17));
                                    int recoveredValue45 = recoveredValue44;
                                    if (recoveredValue44 == 0) {
                                       int recoveredValue46 = recoveredValue33 + (1);
                                       int recoveredValue47 = (int)(recoveredValue45);
                                       int recoveredValue48 = (int)(recoveredValue46);
                                       int recoveredValue49 = (int)(recoveredValue46);
                                       recoveredValue32 = recoveredValue47;
                                       recoveredValue33 = recoveredValue48;
                                       recoveredValue34 = recoveredValue49;
                                       continue looprecoveredValue35;
                                    } else {
                                       com.spire.presentation.packages.spricf recoveredValue50 = recoveredValue4[recoveredValue17];
                                       com.spire.presentation.packages.spricf recoveredValue51 = ((com.spire.presentation.packages.spricf)(recoveredValue50)).spr_u2588__u2020_((int)(recoveredValue45));
                                       com.spire.presentation.packages.spricf recoveredValue52 = recoveredValue51;
                                       com.spire.presentation.packages.spricf[] recoveredValue53 = ((com.spire.presentation.packages.sprmze)(this)).spr_u2026_;
                                       com.spire.presentation.packages.spricf recoveredValue54 = recoveredValue53[recoveredValue17];
                                       com.spire.presentation.packages.spricf recoveredValue55 = ((com.spire.presentation.packages.spricf)(recoveredValue54)).spr_u2588__u2020_((int)(recoveredValue45));
                                       com.spire.presentation.packages.spricf recoveredValue56 = recoveredValue55;
                                       com.spire.presentation.packages.spricf recoveredValue57 = recoveredValue4[recoveredValue33];
                                       ((com.spire.presentation.packages.spricf)(recoveredValue57)).spr_u2546__u222D_((com.spire.presentation.packages.spricf)(recoveredValue52));
                                       com.spire.presentation.packages.spricf[] recoveredValue58 = ((com.spire.presentation.packages.sprmze)(this)).spr_u2026_;
                                       com.spire.presentation.packages.spricf recoveredValue59 = recoveredValue58[recoveredValue33];
                                       ((com.spire.presentation.packages.spricf)(recoveredValue59)).spr_u2546__u222D_((com.spire.presentation.packages.spricf)(recoveredValue56));
                                       int recoveredValue60 = recoveredValue33 + (1);
                                       int recoveredValue61 = (int)(recoveredValue45);
                                       int recoveredValue62 = (int)(recoveredValue60);
                                       int recoveredValue63 = (int)(recoveredValue60);
                                       recoveredValue32 = recoveredValue61;
                                       recoveredValue33 = recoveredValue62;
                                       recoveredValue34 = recoveredValue63;
                                       continue looprecoveredValue35;
                                    }
                                 }
                              }
                           }
                        } else {
                           int recoveredValue64 = 0;
                           int recoveredValue65 = (recoveredValue17 + 1);
                           int recoveredValue66 = recoveredValue65;
                           int recoveredValue67 = (int)(recoveredValue64);
                           int recoveredValue68 = (int)(recoveredValue66);
                           int recoveredValue69 = (int)(recoveredValue65);
                           looprecoveredValue70: while (true) {
                              if (recoveredValue69 >= recoveredValue2) {
                                 if (!(recoveredValue67 != 0)) {
                                    java.lang.ArithmeticException recoveredValue74 = new java.lang.ArithmeticException((java.lang.String)((com.spire.presentation.packages.spryxaa.spr_u2156__u201C_((java.lang.String)(("\u0016L0\\7T+ZeP$I7T=\u001d,NeS*IeT+K O1T'Q \u0013"))))));
                                    throw recoveredValue74;
                                 }
                                 com.spire.presentation.packages.spricf recoveredValue75 = recoveredValue4[recoveredValue17];
                                 int recoveredValue76 = ((com.spire.presentation.packages.spricf)(recoveredValue75)).spr_u2243__u2020_((int)(recoveredValue17));
                                 int recoveredValue77 = recoveredValue76;
                                 com.spire.presentation.packages.sprnhf recoveredValue78 = ((com.spire.presentation.packages.sprmze)(this)).spr_u203C_;
                                 int recoveredValue79 = ((com.spire.presentation.packages.sprnhf)(recoveredValue78)).spr_u232C__u2042_((int)(recoveredValue77));
                                 int recoveredValue80 = recoveredValue79;
                                 com.spire.presentation.packages.spricf recoveredValue81 = recoveredValue4[recoveredValue17];
                                 ((com.spire.presentation.packages.spricf)(recoveredValue81)).spr_u2515__u2020_((int)(recoveredValue80));
                                 com.spire.presentation.packages.spricf[] recoveredValue82 = ((com.spire.presentation.packages.sprmze)(this)).spr_u2026_;
                                 com.spire.presentation.packages.spricf recoveredValue83 = recoveredValue82[recoveredValue17];
                                 ((com.spire.presentation.packages.spricf)(recoveredValue83)).spr_u2515__u2020_((int)(recoveredValue80));
                                 int recoveredValue84 = 0;
                                 int recoveredValue85 = (int)(recoveredValue77);
                                 int recoveredValue86 = (int)(recoveredValue84);
                                 int recoveredValue87 = (int)(0);
                                 looprecoveredValue88: while (true) {
                                    if (recoveredValue87 >= recoveredValue2) {
                                       int recoveredValue89 = recoveredValue17 + (1);
                                       int recoveredValue90 = (int)(recoveredValue89);
                                       int recoveredValue91 = (int)(recoveredValue89);
                                       recoveredValue17 = recoveredValue90;
                                       recoveredValue18 = recoveredValue91;
                                       continue looprecoveredValue19;
                                    } else {
                                       if (recoveredValue86 == recoveredValue17) {
                                          int recoveredValue92 = recoveredValue86 + (1);
                                          int recoveredValue93 = (int)(recoveredValue85);
                                          int recoveredValue94 = (int)(recoveredValue92);
                                          int recoveredValue95 = (int)(recoveredValue92);
                                          recoveredValue85 = recoveredValue93;
                                          recoveredValue86 = recoveredValue94;
                                          recoveredValue87 = recoveredValue95;
                                          continue looprecoveredValue88;
                                       } else {
                                          com.spire.presentation.packages.spricf recoveredValue96 = recoveredValue4[recoveredValue86];
                                          int recoveredValue97 = ((com.spire.presentation.packages.spricf)(recoveredValue96)).spr_u2243__u2020_((int)(recoveredValue17));
                                          int recoveredValue98 = recoveredValue97;
                                          if (recoveredValue97 == 0) {
                                             int recoveredValue99 = recoveredValue86 + (1);
                                             int recoveredValue100 = (int)(recoveredValue98);
                                             int recoveredValue101 = (int)(recoveredValue99);
                                             int recoveredValue102 = (int)(recoveredValue99);
                                             recoveredValue85 = recoveredValue100;
                                             recoveredValue86 = recoveredValue101;
                                             recoveredValue87 = recoveredValue102;
                                             continue looprecoveredValue88;
                                          } else {
                                             com.spire.presentation.packages.spricf recoveredValue103 = recoveredValue4[recoveredValue17];
                                             com.spire.presentation.packages.spricf recoveredValue104 = ((com.spire.presentation.packages.spricf)(recoveredValue103)).spr_u2588__u2020_((int)(recoveredValue98));
                                             com.spire.presentation.packages.spricf recoveredValue105 = recoveredValue104;
                                             com.spire.presentation.packages.spricf[] recoveredValue106 = ((com.spire.presentation.packages.sprmze)(this)).spr_u2026_;
                                             com.spire.presentation.packages.spricf recoveredValue107 = recoveredValue106[recoveredValue17];
                                             com.spire.presentation.packages.spricf recoveredValue108 = ((com.spire.presentation.packages.spricf)(recoveredValue107)).spr_u2588__u2020_((int)(recoveredValue98));
                                             com.spire.presentation.packages.spricf recoveredValue109 = recoveredValue108;
                                             com.spire.presentation.packages.spricf recoveredValue110 = recoveredValue4[recoveredValue86];
                                             ((com.spire.presentation.packages.spricf)(recoveredValue110)).spr_u2546__u222D_((com.spire.presentation.packages.spricf)(recoveredValue105));
                                             com.spire.presentation.packages.spricf[] recoveredValue111 = ((com.spire.presentation.packages.sprmze)(this)).spr_u2026_;
                                             com.spire.presentation.packages.spricf recoveredValue112 = recoveredValue111[recoveredValue86];
                                             ((com.spire.presentation.packages.spricf)(recoveredValue112)).spr_u2546__u222D_((com.spire.presentation.packages.spricf)(recoveredValue109));
                                             int recoveredValue113 = recoveredValue86 + (1);
                                             int recoveredValue114 = (int)(recoveredValue98);
                                             int recoveredValue115 = (int)(recoveredValue113);
                                             int recoveredValue116 = (int)(recoveredValue113);
                                             recoveredValue85 = recoveredValue114;
                                             recoveredValue86 = recoveredValue115;
                                             recoveredValue87 = recoveredValue116;
                                             continue looprecoveredValue88;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.spricf recoveredValue117 = recoveredValue4[recoveredValue68];
                                 int recoveredValue118 = ((com.spire.presentation.packages.spricf)(recoveredValue117)).spr_u2243__u2020_((int)(recoveredValue17));
                                 if (recoveredValue118 == 0) {
                                    int recoveredValue119 = recoveredValue68 + (1);
                                    int recoveredValue120 = (int)(recoveredValue67);
                                    int recoveredValue121 = (int)(recoveredValue119);
                                    int recoveredValue122 = (int)(recoveredValue119);
                                    recoveredValue67 = recoveredValue120;
                                    recoveredValue68 = recoveredValue121;
                                    recoveredValue69 = recoveredValue122;
                                    continue looprecoveredValue70;
                                 } else {
                                    int recoveredValue123 = 1;
                                    com.spire.presentation.packages.sprmze.spr_u2551__u222E_((com.spire.presentation.packages.spricf[])(recoveredValue4), (int)(recoveredValue17), (int)(recoveredValue68));
                                    com.spire.presentation.packages.spricf[] recoveredValue124 = ((com.spire.presentation.packages.sprmze)(this)).spr_u2026_;
                                    com.spire.presentation.packages.sprmze.spr_u2551__u222E_((com.spire.presentation.packages.spricf[])(recoveredValue124), (int)(recoveredValue17), (int)(recoveredValue68));
                                    int recoveredValue125 = recoveredValue2;
                                    int recoveredValue126 = recoveredValue125 + (1);
                                    int recoveredValue127 = (int)(recoveredValue123);
                                    int recoveredValue128 = (int)(recoveredValue126);
                                    int recoveredValue129 = (int)(recoveredValue126);
                                    recoveredValue67 = recoveredValue127;
                                    recoveredValue68 = recoveredValue128;
                                    recoveredValue69 = recoveredValue129;
                                    continue looprecoveredValue70;
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.spricf[] recoveredValue130 = ((com.spire.presentation.packages.sprmze)(this)).spr_u2026_;
                  com.spire.presentation.packages.spricf recoveredValue133 = new com.spire.presentation.packages.spricf((com.spire.presentation.packages.sprnhf)((((com.spire.presentation.packages.sprmze)(this)).spr_u203C_)), (int)(recoveredValue13));
                  int recoveredValue134 = recoveredValue13 + (-1);
                  ((java.lang.Object[])(recoveredValue130))[recoveredValue13] = recoveredValue133;
                  int recoveredValue135 = (int)(recoveredValue134);
                  int recoveredValue136 = (int)(recoveredValue134);
                  recoveredValue13 = recoveredValue135;
                  recoveredValue14 = recoveredValue136;
                  continue looprecoveredValue15;
               }
            }
         } else {
            com.spire.presentation.packages.spricf recoveredValue140 = new com.spire.presentation.packages.spricf((com.spire.presentation.packages.spricf)(((((com.spire.presentation.packages.sprmze)(this)).spr_u2031_)[recoveredValue7])));
            int recoveredValue141 = recoveredValue7 + (-1);
            ((java.lang.Object[])(recoveredValue4))[recoveredValue7] = recoveredValue140;
            int recoveredValue142 = (int)(recoveredValue141);
            int recoveredValue143 = (int)(recoveredValue141);
            recoveredValue7 = recoveredValue142;
            recoveredValue8 = recoveredValue143;
            continue looprecoveredValue9;
         }
      }
   }

   private static void spr_u2551__u222E_(com.spire.presentation.packages.spricf[] arg0, int arg1, int arg2) {
      com.spire.presentation.packages.spricf recoveredValue0 = arg0[arg1];
      com.spire.presentation.packages.spricf recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.spricf recoveredValue2 = arg0[arg2];
      ((java.lang.Object[])(arg0))[arg1] = recoveredValue2;
      ((java.lang.Object[])(arg0))[arg2] = recoveredValue1;
      return;
   }
}
