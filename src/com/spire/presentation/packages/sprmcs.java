package com.spire.presentation.packages;

public final class sprmcs {
   private sprbyr spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3 ^ 5;
      int k1 = 3 << 3 ^ 3;
      int l1 = 4 << 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public com.spire.presentation.packages.sprpas spr_u2593__u2544_() {
      int recoveredValue0 = 0;
      int[] recoveredValue1 = new int[1];
      recoveredValue1[0] = recoveredValue0;
      int[] recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprpas recoveredValue3 = this.spr_u258F__u2545_((int[])(recoveredValue2));
      com.spire.presentation.packages.sprpas recoveredValue4 = recoveredValue3;
      int recoveredValue5 = recoveredValue2[0];
      int recoveredValue6 = recoveredValue5;
      if (recoveredValue5 > 1) {
         com.spire.presentation.packages.sprpas recoveredValue7 = this.spr_u3181__u2544_((int)(recoveredValue6));
         return (com.spire.presentation.packages.sprpas)(recoveredValue7);
      } else {
         return (com.spire.presentation.packages.sprpas)(recoveredValue4);
      }
   }

   public sprmcs(sprbyr sprbyr) {
      this.spr_u2031_ = sprbyr;
   }

   private com.spire.presentation.packages.sprpas spr_u258F__u2545_(int[] arg0) {
      int recoveredValue0 = this.spr_u2554__u2545_();
      arg0[0] = recoveredValue0;
      int recoveredValue1 = arg0[0];
      if (recoveredValue1 == 1) {
         com.spire.presentation.packages.sprpas recoveredValue3 = new com.spire.presentation.packages.sprpas((int)(1));
         com.spire.presentation.packages.sprbyr recoveredValue4 = this.spr_u2031_;
         com.spire.presentation.packages.sprhtr recoveredValue5 = ((com.spire.presentation.packages.sprbyr)(recoveredValue4)).spr_u00B6__u2545_();
         ((com.spire.presentation.packages.sprpas)(recoveredValue3)).spr_u2590__u2545_((com.spire.presentation.packages.sprhtr)(recoveredValue5));
         return (com.spire.presentation.packages.sprpas)(recoveredValue3);
      } else {
         int recoveredValue6 = arg0[0];
         if (recoveredValue6 != 0) {
            int recoveredValue7 = arg0[0];
            if (recoveredValue7 != -1) {
               return (com.spire.presentation.packages.sprpas)(null);
            } else {
               return (com.spire.presentation.packages.sprpas)(null);
            }
         } else {
            com.spire.presentation.packages.sprpas recoveredValue9 = new com.spire.presentation.packages.sprpas((int)(1));
            com.spire.presentation.packages.sprbyr recoveredValue10 = this.spr_u2031_;
            com.spire.presentation.packages.sprhtr recoveredValue11 = ((com.spire.presentation.packages.sprbyr)(recoveredValue10)).spr_u00B6__u2545_();
            ((com.spire.presentation.packages.sprpas)(recoveredValue9)).spr_u2590__u2545_((com.spire.presentation.packages.sprhtr)(recoveredValue11));
            return (com.spire.presentation.packages.sprpas)(recoveredValue9);
         }
      }
   }

   private int spr_u2554__u2545_() {
      com.spire.presentation.packages.sprbyr recoveredValue0 = this.spr_u2031_;
      com.spire.presentation.packages.sprfbs recoveredValue1 = ((com.spire.presentation.packages.sprbyr)(recoveredValue0)).spr_u2582__u2545_();
      if (recoveredValue1 != null) {
         int recoveredValue2 = this.spr_u257A__u2545_();
         int recoveredValue3 = recoveredValue2;
         this.spr_u257D__u2545_();
         return (int)(recoveredValue3);
      } else {
         return (int)(-1);
      }
   }

   private int spr_u257A__u2545_() {
      com.spire.presentation.packages.sprzvr recoveredValue1 = new com.spire.presentation.packages.sprzvr();
      com.spire.presentation.packages.sprzvr recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprbyr recoveredValue3 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
      com.spire.presentation.packages.sprzvr recoveredValue4 = ((com.spire.presentation.packages.sprbyr)(recoveredValue3)).spr_u3180__u2544_();
      int recoveredValue5 = ((com.spire.presentation.packages.sprzvr)(recoveredValue4)).spr_u2593__u00AC_();
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = 0;
      int recoveredValue8 = (int)(recoveredValue7);
      int recoveredValue9 = (int)(0);
      looprecoveredValue10: while (true) {
         if (recoveredValue9 >= recoveredValue6) {
            com.spire.presentation.packages.sprbyr recoveredValue11 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
            com.spire.presentation.packages.sprfbs recoveredValue12 = ((com.spire.presentation.packages.sprbyr)(recoveredValue11)).spr_u2582__u2545_();
            com.spire.presentation.packages.sprzvr recoveredValue13 = ((com.spire.presentation.packages.sprfbs)(recoveredValue12)).spr_u3180__u2544_();
            com.spire.presentation.packages.sprwur recoveredValue14 = ((com.spire.presentation.packages.sprzvr)(recoveredValue13)).spr_u2534_((int)(0));
            com.spire.presentation.packages.sprkbs recoveredValue15 = ((com.spire.presentation.packages.sprwur)(recoveredValue14)).spr_u3180__u2546_();
            com.spire.presentation.packages.sprkbs recoveredValue16 = recoveredValue15;
            int recoveredValue17 = 0;
            int recoveredValue18 = 0;
            this.spr_u2512__u2545_((com.spire.presentation.packages.sprkbs)(recoveredValue16), (int)(recoveredValue17));
            com.spire.presentation.packages.sprhxr recoveredValue20 = new com.spire.presentation.packages.sprhxr();
            com.spire.presentation.packages.sprhxr recoveredValue21 = recoveredValue20;
            com.spire.presentation.packages.sprzvr recoveredValue23 = new com.spire.presentation.packages.sprzvr();
            ((com.spire.presentation.packages.sprhxr)(recoveredValue21)).spr_u2155__u2545_((com.spire.presentation.packages.sprzvr)(recoveredValue23));
            com.spire.presentation.packages.sprzvr recoveredValue25 = new com.spire.presentation.packages.sprzvr();
            ((com.spire.presentation.packages.sprhxr)(recoveredValue21)).spr_u2155__u2545_((com.spire.presentation.packages.sprzvr)(recoveredValue25));
            int recoveredValue26 = ((com.spire.presentation.packages.sprzvr)(recoveredValue2)).spr_u2593__u00AC_();
            int recoveredValue27 = recoveredValue26;
            int recoveredValue28 = 0;
            int recoveredValue29 = (int)(recoveredValue28);
            int recoveredValue30 = (int)(0);
            looprecoveredValue31: while (true) {
               if (recoveredValue30 >= recoveredValue27) {
                  com.spire.presentation.packages.sprkbs recoveredValue32 = (com.spire.presentation.packages.sprkbs)(recoveredValue16);
                  int recoveredValue33 = (int)(recoveredValue17);
                  int recoveredValue34 = (int)(recoveredValue18);
                  com.spire.presentation.packages.sprhxr recoveredValue35 = (com.spire.presentation.packages.sprhxr)(recoveredValue21);
                  looprecoveredValue36: while (true) {
                     com.spire.presentation.packages.sprzvr recoveredValue37 = ((com.spire.presentation.packages.sprhxr)(recoveredValue35)).spr_u2534_((int)(recoveredValue33));
                     int recoveredValue38 = ((com.spire.presentation.packages.sprzvr)(recoveredValue37)).spr_u2593__u00AC_();
                     if (recoveredValue38 <= 0) {
                        return (int)(recoveredValue34);
                     } else {
                        int recoveredValue39 = 0;
                        com.spire.presentation.packages.sprkbs recoveredValue40 = (com.spire.presentation.packages.sprkbs)(recoveredValue32);
                        int recoveredValue41 = (int)(recoveredValue34);
                        int recoveredValue42 = (int)(recoveredValue39);
                        int recoveredValue43 = (int)(0);
                        looprecoveredValue44: while (true) {
                           com.spire.presentation.packages.sprzvr recoveredValue45 = ((com.spire.presentation.packages.sprhxr)(recoveredValue21)).spr_u2534_((int)(recoveredValue33));
                           int recoveredValue46 = ((com.spire.presentation.packages.sprzvr)(recoveredValue45)).spr_u2593__u00AC_();
                           if (recoveredValue43 >= recoveredValue46) {
                              int recoveredValue47 = (recoveredValue33 + 1);
                              com.spire.presentation.packages.sprzvr recoveredValue48 = ((com.spire.presentation.packages.sprhxr)(recoveredValue21)).spr_u2534_((int)(recoveredValue47));
                              com.spire.presentation.packages.sprzvr recoveredValue49 = recoveredValue48;
                              int recoveredValue50 = (recoveredValue33 + 1);
                              com.spire.presentation.packages.sprzvr recoveredValue52 = new com.spire.presentation.packages.sprzvr();
                              ((com.spire.presentation.packages.sprhxr)(recoveredValue21)).spr_u2528__u2546_((int)(recoveredValue50), (com.spire.presentation.packages.sprzvr)(recoveredValue52));
                              com.spire.presentation.packages.sprzvr recoveredValue54 = new com.spire.presentation.packages.sprzvr();
                              ((com.spire.presentation.packages.sprhxr)(recoveredValue21)).spr_u2155__u2545_((com.spire.presentation.packages.sprzvr)(recoveredValue54));
                              int recoveredValue55 = 0;
                              int recoveredValue56 = (int)(recoveredValue55);
                              int recoveredValue57 = (int)(0);
                              looprecoveredValue58: while (true) {
                                 int recoveredValue59 = ((com.spire.presentation.packages.sprzvr)(recoveredValue49)).spr_u2593__u00AC_();
                                 if (recoveredValue57 >= recoveredValue59) {
                                    int recoveredValue60 = recoveredValue33 + (1);
                                    com.spire.presentation.packages.sprkbs recoveredValue61 = (com.spire.presentation.packages.sprkbs)(recoveredValue40);
                                    int recoveredValue62 = (int)(recoveredValue60);
                                    int recoveredValue63 = (int)(recoveredValue41);
                                    com.spire.presentation.packages.sprhxr recoveredValue64 = (com.spire.presentation.packages.sprhxr)(recoveredValue21);
                                    recoveredValue32 = recoveredValue61;
                                    recoveredValue33 = recoveredValue62;
                                    recoveredValue34 = recoveredValue63;
                                    recoveredValue35 = recoveredValue64;
                                    continue looprecoveredValue36;
                                 } else {
                                    com.spire.presentation.packages.sprwur recoveredValue65 = ((com.spire.presentation.packages.sprzvr)(recoveredValue49)).spr_u2534_((int)(recoveredValue56));
                                    com.spire.presentation.packages.sprkbs[] recoveredValue66 = ((com.spire.presentation.packages.sprwur)(recoveredValue65)).spr_u2526__u2544_();
                                    com.spire.presentation.packages.sprkbs recoveredValue67 = recoveredValue66[0];
                                    int recoveredValue68 = ((com.spire.presentation.packages.sprkbs)(recoveredValue67)).spr_uFEFF__u2014__u2546_();
                                    int recoveredValue69 = (recoveredValue33 + 1);
                                    if (recoveredValue68 == recoveredValue69) {
                                       int recoveredValue70 = (recoveredValue33 + 1);
                                       com.spire.presentation.packages.sprzvr recoveredValue71 = ((com.spire.presentation.packages.sprhxr)(recoveredValue21)).spr_u2534_((int)(recoveredValue70));
                                       com.spire.presentation.packages.sprwur recoveredValue72 = ((com.spire.presentation.packages.sprzvr)(recoveredValue49)).spr_u2534_((int)(recoveredValue56));
                                       ((com.spire.presentation.packages.sprzvr)(recoveredValue71)).spr_u2547__u2546_((com.spire.presentation.packages.sprwur)(recoveredValue72));
                                       int recoveredValue73 = recoveredValue56 + (1);
                                       int recoveredValue74 = (int)(recoveredValue73);
                                       int recoveredValue75 = (int)(recoveredValue73);
                                       recoveredValue56 = recoveredValue74;
                                       recoveredValue57 = recoveredValue75;
                                       continue looprecoveredValue58;
                                    } else {
                                       com.spire.presentation.packages.sprwur recoveredValue76 = ((com.spire.presentation.packages.sprzvr)(recoveredValue49)).spr_u2534_((int)(recoveredValue56));
                                       com.spire.presentation.packages.sprkbs[] recoveredValue77 = ((com.spire.presentation.packages.sprwur)(recoveredValue76)).spr_u2526__u2544_();
                                       com.spire.presentation.packages.sprkbs recoveredValue78 = recoveredValue77[1];
                                       int recoveredValue79 = ((com.spire.presentation.packages.sprkbs)(recoveredValue78)).spr_uFEFF__u2014__u2546_();
                                       int recoveredValue80 = (recoveredValue33 + 1);
                                       if (recoveredValue79 != recoveredValue80) {
                                          int recoveredValue81 = (recoveredValue33 + 2);
                                          com.spire.presentation.packages.sprzvr recoveredValue82 = ((com.spire.presentation.packages.sprhxr)(recoveredValue21)).spr_u2534_((int)(recoveredValue81));
                                          com.spire.presentation.packages.sprwur recoveredValue83 = ((com.spire.presentation.packages.sprzvr)(recoveredValue49)).spr_u2534_((int)(recoveredValue56));
                                          ((com.spire.presentation.packages.sprzvr)(recoveredValue82)).spr_u2547__u2546_((com.spire.presentation.packages.sprwur)(recoveredValue83));
                                          int recoveredValue84 = recoveredValue56 + (1);
                                          int recoveredValue85 = (int)(recoveredValue84);
                                          int recoveredValue86 = (int)(recoveredValue84);
                                          recoveredValue56 = recoveredValue85;
                                          recoveredValue57 = recoveredValue86;
                                          continue looprecoveredValue58;
                                       } else {
                                          int recoveredValue87 = (recoveredValue33 + 1);
                                          com.spire.presentation.packages.sprzvr recoveredValue88 = ((com.spire.presentation.packages.sprhxr)(recoveredValue21)).spr_u2534_((int)(recoveredValue87));
                                          com.spire.presentation.packages.sprwur recoveredValue89 = ((com.spire.presentation.packages.sprzvr)(recoveredValue49)).spr_u2534_((int)(recoveredValue56));
                                          ((com.spire.presentation.packages.sprzvr)(recoveredValue88)).spr_u2547__u2546_((com.spire.presentation.packages.sprwur)(recoveredValue89));
                                          int recoveredValue90 = recoveredValue56 + (1);
                                          int recoveredValue91 = (int)(recoveredValue90);
                                          int recoveredValue92 = (int)(recoveredValue90);
                                          recoveredValue56 = recoveredValue91;
                                          recoveredValue57 = recoveredValue92;
                                          continue looprecoveredValue58;
                                       }
                                    }
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprkbs recoveredValue93 = this.spr_u2532__u2544_((com.spire.presentation.packages.sprhxr)(recoveredValue21), (int)(recoveredValue33), (int)(recoveredValue42));
                              com.spire.presentation.packages.sprkbs recoveredValue94 = recoveredValue93;
                              if (recoveredValue93 == null) {
                                 int recoveredValue95 = recoveredValue42 + (1);
                                 com.spire.presentation.packages.sprkbs recoveredValue96 = (com.spire.presentation.packages.sprkbs)(recoveredValue94);
                                 int recoveredValue97 = (int)(recoveredValue41);
                                 int recoveredValue98 = (int)(recoveredValue95);
                                 int recoveredValue99 = (int)(recoveredValue95);
                                 recoveredValue40 = recoveredValue96;
                                 recoveredValue41 = recoveredValue97;
                                 recoveredValue42 = recoveredValue98;
                                 recoveredValue43 = recoveredValue99;
                                 continue looprecoveredValue44;
                              } else {
                                 int recoveredValue100 = (recoveredValue33 + 1);
                                 this.spr_u2512__u2545_((com.spire.presentation.packages.sprkbs)(recoveredValue94), (int)(recoveredValue100));
                                 int recoveredValue101 = (recoveredValue33 + 1);
                                 int recoveredValue102 = (recoveredValue101 % 2);
                                 if (recoveredValue102 != 1) {
                                    int recoveredValue103 = recoveredValue42 + (1);
                                    com.spire.presentation.packages.sprkbs recoveredValue104 = (com.spire.presentation.packages.sprkbs)(recoveredValue94);
                                    int recoveredValue105 = (int)(recoveredValue41);
                                    int recoveredValue106 = (int)(recoveredValue103);
                                    int recoveredValue107 = (int)(recoveredValue103);
                                    recoveredValue40 = recoveredValue104;
                                    recoveredValue41 = recoveredValue105;
                                    recoveredValue42 = recoveredValue106;
                                    recoveredValue43 = recoveredValue107;
                                    continue looprecoveredValue44;
                                 } else {
                                    int recoveredValue108 = recoveredValue41 + (1);
                                    int recoveredValue109 = recoveredValue42 + (1);
                                    com.spire.presentation.packages.sprkbs recoveredValue110 = (com.spire.presentation.packages.sprkbs)(recoveredValue94);
                                    int recoveredValue111 = (int)(recoveredValue108);
                                    int recoveredValue112 = (int)(recoveredValue109);
                                    int recoveredValue113 = (int)(recoveredValue109);
                                    recoveredValue40 = recoveredValue110;
                                    recoveredValue41 = recoveredValue111;
                                    recoveredValue42 = recoveredValue112;
                                    recoveredValue43 = recoveredValue113;
                                    continue looprecoveredValue44;
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprwur recoveredValue114 = ((com.spire.presentation.packages.sprzvr)(recoveredValue2)).spr_u2534_((int)(recoveredValue29));
                  com.spire.presentation.packages.sprkbs[] recoveredValue115 = ((com.spire.presentation.packages.sprwur)(recoveredValue114)).spr_u2526__u2544_();
                  com.spire.presentation.packages.sprkbs recoveredValue116 = recoveredValue115[0];
                  int recoveredValue117 = ((com.spire.presentation.packages.sprkbs)(recoveredValue116)).spr_uFEFF__u2014__u2546_();
                  if (recoveredValue117 == 0) {
                     com.spire.presentation.packages.sprzvr recoveredValue118 = ((com.spire.presentation.packages.sprhxr)(recoveredValue21)).spr_u2534_((int)(0));
                     com.spire.presentation.packages.sprwur recoveredValue119 = ((com.spire.presentation.packages.sprzvr)(recoveredValue2)).spr_u2534_((int)(recoveredValue29));
                     ((com.spire.presentation.packages.sprzvr)(recoveredValue118)).spr_u2547__u2546_((com.spire.presentation.packages.sprwur)(recoveredValue119));
                     int recoveredValue120 = recoveredValue29 + (1);
                     int recoveredValue121 = (int)(recoveredValue120);
                     int recoveredValue122 = (int)(recoveredValue120);
                     recoveredValue29 = recoveredValue121;
                     recoveredValue30 = recoveredValue122;
                     continue looprecoveredValue31;
                  } else {
                     com.spire.presentation.packages.sprwur recoveredValue123 = ((com.spire.presentation.packages.sprzvr)(recoveredValue2)).spr_u2534_((int)(recoveredValue29));
                     com.spire.presentation.packages.sprkbs[] recoveredValue124 = ((com.spire.presentation.packages.sprwur)(recoveredValue123)).spr_u2526__u2544_();
                     com.spire.presentation.packages.sprkbs recoveredValue125 = recoveredValue124[1];
                     int recoveredValue126 = ((com.spire.presentation.packages.sprkbs)(recoveredValue125)).spr_uFEFF__u2014__u2546_();
                     if (recoveredValue126 != 0) {
                        com.spire.presentation.packages.sprzvr recoveredValue127 = ((com.spire.presentation.packages.sprhxr)(recoveredValue21)).spr_u2534_((int)(1));
                        com.spire.presentation.packages.sprwur recoveredValue128 = ((com.spire.presentation.packages.sprzvr)(recoveredValue2)).spr_u2534_((int)(recoveredValue29));
                        ((com.spire.presentation.packages.sprzvr)(recoveredValue127)).spr_u2547__u2546_((com.spire.presentation.packages.sprwur)(recoveredValue128));
                        int recoveredValue129 = recoveredValue29 + (1);
                        int recoveredValue130 = (int)(recoveredValue129);
                        int recoveredValue131 = (int)(recoveredValue129);
                        recoveredValue29 = recoveredValue130;
                        recoveredValue30 = recoveredValue131;
                        continue looprecoveredValue31;
                     } else {
                        com.spire.presentation.packages.sprzvr recoveredValue132 = ((com.spire.presentation.packages.sprhxr)(recoveredValue21)).spr_u2534_((int)(0));
                        com.spire.presentation.packages.sprwur recoveredValue133 = ((com.spire.presentation.packages.sprzvr)(recoveredValue2)).spr_u2534_((int)(recoveredValue29));
                        ((com.spire.presentation.packages.sprzvr)(recoveredValue132)).spr_u2547__u2546_((com.spire.presentation.packages.sprwur)(recoveredValue133));
                        int recoveredValue134 = recoveredValue29 + (1);
                        int recoveredValue135 = (int)(recoveredValue134);
                        int recoveredValue136 = (int)(recoveredValue134);
                        recoveredValue29 = recoveredValue135;
                        recoveredValue30 = recoveredValue136;
                        continue looprecoveredValue31;
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprbyr recoveredValue137 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
            com.spire.presentation.packages.sprzvr recoveredValue138 = ((com.spire.presentation.packages.sprbyr)(recoveredValue137)).spr_u3180__u2544_();
            com.spire.presentation.packages.sprwur recoveredValue139 = ((com.spire.presentation.packages.sprzvr)(recoveredValue138)).spr_u2534_((int)(recoveredValue8));
            boolean recoveredValue140 = ((com.spire.presentation.packages.sprwur)(recoveredValue139)).spr_u25A4__u2545_();
            if ((recoveredValue140 ? 1 : 0) == 0) {
               int recoveredValue141 = recoveredValue8 + (1);
               int recoveredValue142 = (int)(recoveredValue141);
               int recoveredValue143 = (int)(recoveredValue141);
               recoveredValue8 = recoveredValue142;
               recoveredValue9 = recoveredValue143;
               continue looprecoveredValue10;
            } else {
               com.spire.presentation.packages.sprbyr recoveredValue144 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
               com.spire.presentation.packages.sprzvr recoveredValue145 = ((com.spire.presentation.packages.sprbyr)(recoveredValue144)).spr_u3180__u2544_();
               com.spire.presentation.packages.sprwur recoveredValue146 = ((com.spire.presentation.packages.sprzvr)(recoveredValue145)).spr_u2534_((int)(recoveredValue8));
               ((com.spire.presentation.packages.sprzvr)(recoveredValue2)).spr_u2547__u2546_((com.spire.presentation.packages.sprwur)(recoveredValue146));
               int recoveredValue147 = recoveredValue8 + (1);
               int recoveredValue148 = (int)(recoveredValue147);
               int recoveredValue149 = (int)(recoveredValue147);
               recoveredValue8 = recoveredValue148;
               recoveredValue9 = recoveredValue149;
               continue looprecoveredValue10;
            }
         }
      }
   }

   private com.spire.presentation.packages.sprpas spr_u3181__u2544_(int arg0) {
      com.spire.presentation.packages.sprbyr recoveredValue0 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
      com.spire.presentation.packages.sprqcs recoveredValue1 = ((com.spire.presentation.packages.sprbyr)(recoveredValue0)).spr_u2526__u2544_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprqcs)(recoveredValue1)).spr_u2593__u00AC_();
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= recoveredValue3) {
            int recoveredValue8 = 0;
            int recoveredValue9 = 0;
            int recoveredValue10 = (int)(recoveredValue8);
            int recoveredValue11 = (int)(recoveredValue9);
            int recoveredValue12 = (int)(0);
            looprecoveredValue13: while (true) {
               if (recoveredValue12 >= recoveredValue3) {
                  com.spire.presentation.packages.sprytr recoveredValue14 = this.spr_u2589__u2544_((int)(arg0));
                  com.spire.presentation.packages.sprytr recoveredValue15 = recoveredValue14;
                  com.spire.presentation.packages.sprhxr recoveredValue16 = this.spr_u2154__u2544_((int)(arg0));
                  com.spire.presentation.packages.sprhxr recoveredValue17 = recoveredValue16;
                  com.spire.presentation.packages.sprpas recoveredValue19 = new com.spire.presentation.packages.sprpas((int)(arg0));
                  com.spire.presentation.packages.sprpas recoveredValue20 = recoveredValue19;
                  int recoveredValue21 = 0;
                  int recoveredValue22 = (int)(recoveredValue21);
                  int recoveredValue23 = (int)(0);
                  looprecoveredValue24: while (true) {
                     if (recoveredValue23 >= arg0) {
                        return (com.spire.presentation.packages.sprpas)(recoveredValue20);
                     } else {
                        com.spire.presentation.packages.sprhtr recoveredValue28 = new com.spire.presentation.packages.sprhtr((com.spire.presentation.packages.sprnyr)((((com.spire.presentation.packages.sprytr)(recoveredValue15)).spr_u2534_((int)(recoveredValue22)))), (com.spire.presentation.packages.sprzvr)((((com.spire.presentation.packages.sprhxr)(recoveredValue17)).spr_u2534_((int)(recoveredValue22)))));
                        com.spire.presentation.packages.sprhtr recoveredValue29 = recoveredValue28;
                        com.spire.presentation.packages.sprmcs recoveredValue31 = new com.spire.presentation.packages.sprmcs((com.spire.presentation.packages.sprbyr)(recoveredValue29));
                        int recoveredValue32 = recoveredValue31.spr_u2554__u2545_();
                        int recoveredValue33 = recoveredValue22 + (1);
                        ((com.spire.presentation.packages.sprpas)(recoveredValue20)).spr_u2590__u2545_((com.spire.presentation.packages.sprhtr)(recoveredValue29));
                        int recoveredValue34 = (int)(recoveredValue33);
                        int recoveredValue35 = (int)(recoveredValue33);
                        recoveredValue22 = recoveredValue34;
                        recoveredValue23 = recoveredValue35;
                        continue looprecoveredValue24;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprbyr recoveredValue36 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprqcs recoveredValue37 = ((com.spire.presentation.packages.sprbyr)(recoveredValue36)).spr_u2526__u2544_();
                  com.spire.presentation.packages.sprkbs recoveredValue38 = ((com.spire.presentation.packages.sprqcs)(recoveredValue37)).spr_u2534_((int)(recoveredValue11));
                  int recoveredValue39 = ((com.spire.presentation.packages.sprkbs)(recoveredValue38)).spr_uFEFF__u2014__u2546_();
                  if (recoveredValue39 != -1) {
                     int recoveredValue40 = recoveredValue11 + (1);
                     int recoveredValue41 = (int)(recoveredValue10);
                     int recoveredValue42 = (int)(recoveredValue40);
                     int recoveredValue43 = (int)(recoveredValue40);
                     recoveredValue10 = recoveredValue41;
                     recoveredValue11 = recoveredValue42;
                     recoveredValue12 = recoveredValue43;
                     continue looprecoveredValue13;
                  } else {
                     com.spire.presentation.packages.sprbyr recoveredValue44 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
                     com.spire.presentation.packages.sprqcs recoveredValue45 = ((com.spire.presentation.packages.sprbyr)(recoveredValue44)).spr_u2526__u2544_();
                     com.spire.presentation.packages.sprkbs recoveredValue46 = ((com.spire.presentation.packages.sprqcs)(recoveredValue45)).spr_u2534_((int)(recoveredValue11));
                     int recoveredValue47 = recoveredValue10 + (1);
                     this.spr_u2512__u2545_((com.spire.presentation.packages.sprkbs)(recoveredValue46), (int)(recoveredValue10));
                     int recoveredValue48 = recoveredValue11 + (1);
                     int recoveredValue49 = (int)(recoveredValue47);
                     int recoveredValue50 = (int)(recoveredValue48);
                     int recoveredValue51 = (int)(recoveredValue48);
                     recoveredValue10 = recoveredValue49;
                     recoveredValue11 = recoveredValue50;
                     recoveredValue12 = recoveredValue51;
                     continue looprecoveredValue13;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprbyr recoveredValue52 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
            com.spire.presentation.packages.sprqcs recoveredValue53 = ((com.spire.presentation.packages.sprbyr)(recoveredValue52)).spr_u2526__u2544_();
            int recoveredValue54 = recoveredValue5 + (1);
            com.spire.presentation.packages.sprkbs recoveredValue55 = ((com.spire.presentation.packages.sprqcs)(recoveredValue53)).spr_u2534_((int)(recoveredValue5));
            ((com.spire.presentation.packages.sprkbs)(recoveredValue55)).spr_u2156__u2546_((int)(-1));
            int recoveredValue56 = (int)(recoveredValue54);
            int recoveredValue57 = (int)(recoveredValue54);
            recoveredValue5 = recoveredValue56;
            recoveredValue6 = recoveredValue57;
            continue looprecoveredValue7;
         }
      }
   }

   private com.spire.presentation.packages.sprkbs spr_u2532__u2544_(com.spire.presentation.packages.sprhxr arg0, int arg1, int arg2) {
      java.lang.Object recoveredValue0 = null;
      com.spire.presentation.packages.sprzvr recoveredValue1 = ((com.spire.presentation.packages.sprhxr)(arg0)).spr_u2534_((int)(arg1));
      com.spire.presentation.packages.sprwur recoveredValue2 = ((com.spire.presentation.packages.sprzvr)(recoveredValue1)).spr_u2534_((int)(arg2));
      com.spire.presentation.packages.sprkbs[] recoveredValue3 = ((com.spire.presentation.packages.sprwur)(recoveredValue2)).spr_u2526__u2544_();
      com.spire.presentation.packages.sprkbs recoveredValue4 = recoveredValue3[0];
      int recoveredValue5 = ((com.spire.presentation.packages.sprkbs)(recoveredValue4)).spr_uFEFF__u2014__u2546_();
      if (recoveredValue5 != -1) {
         com.spire.presentation.packages.sprzvr recoveredValue6 = ((com.spire.presentation.packages.sprhxr)(arg0)).spr_u2534_((int)(arg1));
         com.spire.presentation.packages.sprwur recoveredValue7 = ((com.spire.presentation.packages.sprzvr)(recoveredValue6)).spr_u2534_((int)(arg2));
         com.spire.presentation.packages.sprkbs[] recoveredValue8 = ((com.spire.presentation.packages.sprwur)(recoveredValue7)).spr_u2526__u2544_();
         com.spire.presentation.packages.sprkbs recoveredValue9 = recoveredValue8[1];
         int recoveredValue10 = ((com.spire.presentation.packages.sprkbs)(recoveredValue9)).spr_uFEFF__u2014__u2546_();
         if (recoveredValue10 != -1) {
            return (com.spire.presentation.packages.sprkbs)((com.spire.presentation.packages.sprkbs)(recoveredValue0));
         } else {
            com.spire.presentation.packages.sprzvr recoveredValue11 = ((com.spire.presentation.packages.sprhxr)(arg0)).spr_u2534_((int)(arg1));
            com.spire.presentation.packages.sprwur recoveredValue12 = ((com.spire.presentation.packages.sprzvr)(recoveredValue11)).spr_u2534_((int)(arg2));
            com.spire.presentation.packages.sprkbs[] recoveredValue13 = ((com.spire.presentation.packages.sprwur)(recoveredValue12)).spr_u2526__u2544_();
            com.spire.presentation.packages.sprkbs recoveredValue14 = recoveredValue13[1];
            com.spire.presentation.packages.sprkbs recoveredValue15 = recoveredValue14;
            return (com.spire.presentation.packages.sprkbs)(recoveredValue15);
         }
      } else {
         com.spire.presentation.packages.sprzvr recoveredValue16 = ((com.spire.presentation.packages.sprhxr)(arg0)).spr_u2534_((int)(arg1));
         com.spire.presentation.packages.sprwur recoveredValue17 = ((com.spire.presentation.packages.sprzvr)(recoveredValue16)).spr_u2534_((int)(arg2));
         com.spire.presentation.packages.sprkbs[] recoveredValue18 = ((com.spire.presentation.packages.sprwur)(recoveredValue17)).spr_u2526__u2544_();
         com.spire.presentation.packages.sprkbs recoveredValue19 = recoveredValue18[0];
         com.spire.presentation.packages.sprkbs recoveredValue20 = recoveredValue19;
         com.spire.presentation.packages.sprzvr recoveredValue21 = ((com.spire.presentation.packages.sprhxr)(arg0)).spr_u2534_((int)(arg1));
         com.spire.presentation.packages.sprwur recoveredValue22 = ((com.spire.presentation.packages.sprzvr)(recoveredValue21)).spr_u2534_((int)(arg2));
         com.spire.presentation.packages.sprkbs[] recoveredValue23 = ((com.spire.presentation.packages.sprwur)(recoveredValue22)).spr_u2526__u2544_();
         com.spire.presentation.packages.sprkbs recoveredValue24 = recoveredValue23[1];
         int recoveredValue25 = ((com.spire.presentation.packages.sprkbs)(recoveredValue24)).spr_uFEFF__u2014__u2546_();
         if (recoveredValue25 != -1) {
            return (com.spire.presentation.packages.sprkbs)(recoveredValue20);
         } else {
            com.spire.presentation.packages.sprzvr recoveredValue26 = ((com.spire.presentation.packages.sprhxr)(arg0)).spr_u2534_((int)(arg1));
            com.spire.presentation.packages.sprwur recoveredValue27 = ((com.spire.presentation.packages.sprzvr)(recoveredValue26)).spr_u2534_((int)(arg2));
            com.spire.presentation.packages.sprkbs[] recoveredValue28 = ((com.spire.presentation.packages.sprwur)(recoveredValue27)).spr_u2526__u2544_();
            com.spire.presentation.packages.sprkbs recoveredValue29 = recoveredValue28[1];
            com.spire.presentation.packages.sprkbs recoveredValue30 = recoveredValue29;
            return (com.spire.presentation.packages.sprkbs)(recoveredValue30);
         }
      }
   }

   private void spr_u2512__u2545_(com.spire.presentation.packages.sprkbs arg0, int arg1) {
      com.spire.presentation.packages.sprlcs recoveredValue4 = new com.spire.presentation.packages.sprlcs((int)((((com.spire.presentation.packages.sprqcs)((((com.spire.presentation.packages.sprbyr)((((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_))).spr_u2526__u2544_()))).spr_u2593__u00AC_())));
      com.spire.presentation.packages.sprlcs recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprkbs recoveredValue6 = arg0;
      ((com.spire.presentation.packages.sprkbs)(recoveredValue6)).spr_u2156__u2546_((int)(arg1));
      int recoveredValue7 = 0;
      com.spire.presentation.packages.sprkbs recoveredValue8 = (com.spire.presentation.packages.sprkbs)(recoveredValue6);
      int recoveredValue9 = (int)(recoveredValue7);
      looprecoveredValue10: while (true) {
         int recoveredValue11 = 0;
         int recoveredValue12 = (int)(recoveredValue9);
         int recoveredValue13 = (int)(recoveredValue11);
         int recoveredValue14 = (int)(0);
         looprecoveredValue15: while (true) {
            if (recoveredValue14 >= 3) {
               int recoveredValue16 = recoveredValue12 + (-1);
               if (recoveredValue16 < 0) {
                  ((com.spire.presentation.packages.sprkbs)(arg0)).spr_u2156__u2546_((int)(arg1));
                  return;
               } else {
                  com.spire.presentation.packages.sprkbs recoveredValue17 = ((com.spire.presentation.packages.sprlcs)(recoveredValue5)).spr_u224C__u2546_();
                  com.spire.presentation.packages.sprkbs recoveredValue18 = recoveredValue17;
                  com.spire.presentation.packages.sprkbs recoveredValue19 = (com.spire.presentation.packages.sprkbs)(recoveredValue18);
                  int recoveredValue20 = (int)(recoveredValue16);
                  recoveredValue8 = recoveredValue19;
                  recoveredValue9 = recoveredValue20;
                  continue looprecoveredValue10;
               }
            } else {
               com.spire.presentation.packages.sprwur[] recoveredValue21 = ((com.spire.presentation.packages.sprkbs)(recoveredValue8)).spr_u3180__u2544_();
               com.spire.presentation.packages.sprwur recoveredValue22 = recoveredValue21[recoveredValue13];
               boolean recoveredValue23 = ((com.spire.presentation.packages.sprwur)(recoveredValue22)).spr_u25A4__u2545_();
               if ((recoveredValue23 ? 1 : 0) != 0) {
                  int recoveredValue24 = recoveredValue13 + (1);
                  int recoveredValue25 = (int)(recoveredValue12);
                  int recoveredValue26 = (int)(recoveredValue24);
                  int recoveredValue27 = (int)(recoveredValue24);
                  recoveredValue12 = recoveredValue25;
                  recoveredValue13 = recoveredValue26;
                  recoveredValue14 = recoveredValue27;
                  continue looprecoveredValue15;
               } else {
                  com.spire.presentation.packages.sprwur[] recoveredValue28 = ((com.spire.presentation.packages.sprkbs)(recoveredValue8)).spr_u3180__u2544_();
                  com.spire.presentation.packages.sprwur recoveredValue29 = recoveredValue28[recoveredValue13];
                  com.spire.presentation.packages.sprkbs recoveredValue30 = ((com.spire.presentation.packages.sprwur)(recoveredValue29)).spr_u25A9__u2546_((com.spire.presentation.packages.sprkbs)(recoveredValue8));
                  com.spire.presentation.packages.sprkbs recoveredValue31 = recoveredValue30;
                  if (recoveredValue30 == null) {
                     int recoveredValue32 = recoveredValue13 + (1);
                     int recoveredValue33 = (int)(recoveredValue12);
                     int recoveredValue34 = (int)(recoveredValue32);
                     int recoveredValue35 = (int)(recoveredValue32);
                     recoveredValue12 = recoveredValue33;
                     recoveredValue13 = recoveredValue34;
                     recoveredValue14 = recoveredValue35;
                     continue looprecoveredValue15;
                  } else {
                     int recoveredValue36 = ((com.spire.presentation.packages.sprkbs)(recoveredValue31)).spr_uFEFF__u2014__u2546_();
                     if (recoveredValue36 != -1) {
                        int recoveredValue37 = recoveredValue13 + (1);
                        int recoveredValue38 = (int)(recoveredValue12);
                        int recoveredValue39 = (int)(recoveredValue37);
                        int recoveredValue40 = (int)(recoveredValue37);
                        recoveredValue12 = recoveredValue38;
                        recoveredValue13 = recoveredValue39;
                        recoveredValue14 = recoveredValue40;
                        continue looprecoveredValue15;
                     } else {
                        int recoveredValue41 = recoveredValue12 + (1);
                        ((com.spire.presentation.packages.sprkbs)(recoveredValue31)).spr_u2156__u2546_((int)(arg1));
                        ((com.spire.presentation.packages.sprlcs)(recoveredValue5)).spr_u2526__u2546_((com.spire.presentation.packages.sprkbs)(recoveredValue31));
                        int recoveredValue42 = recoveredValue13 + (1);
                        int recoveredValue43 = (int)(recoveredValue41);
                        int recoveredValue44 = (int)(recoveredValue42);
                        int recoveredValue45 = (int)(recoveredValue42);
                        recoveredValue12 = recoveredValue43;
                        recoveredValue13 = recoveredValue44;
                        recoveredValue14 = recoveredValue45;
                        continue looprecoveredValue15;
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u257D__u2545_() {
      com.spire.presentation.packages.sprabka recoveredValue4 = new com.spire.presentation.packages.sprabka((int)((((com.spire.presentation.packages.sprzvr)((((com.spire.presentation.packages.sprbyr)((((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_))).spr_u3180__u2544_()))).spr_u2593__u00AC_())));
      com.spire.presentation.packages.sprabka recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         com.spire.presentation.packages.sprbyr recoveredValue10 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
         com.spire.presentation.packages.sprzvr recoveredValue11 = ((com.spire.presentation.packages.sprbyr)(recoveredValue10)).spr_u3180__u2544_();
         int recoveredValue12 = ((com.spire.presentation.packages.sprzvr)(recoveredValue11)).spr_u2593__u00AC_();
         if (recoveredValue8 >= recoveredValue12) {
            int recoveredValue13 = ((com.spire.presentation.packages.sprabka)(recoveredValue5)).size();
            int recoveredValue14 = recoveredValue13;
            int recoveredValue15 = 0;
            int recoveredValue16 = (int)(recoveredValue15);
            int recoveredValue17 = (int)(0);
            looprecoveredValue18: while (true) {
               if (recoveredValue17 >= recoveredValue14) {
                  com.spire.presentation.packages.sprbyr recoveredValue19 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprzvr recoveredValue20 = ((com.spire.presentation.packages.sprbyr)(recoveredValue19)).spr_u3180__u2544_();
                  int recoveredValue21 = ((com.spire.presentation.packages.sprzvr)(recoveredValue20)).spr_u2593__u00AC_();
                  int recoveredValue22 = recoveredValue21;
                  int recoveredValue23 = 0;
                  int recoveredValue24 = (int)(recoveredValue23);
                  int recoveredValue25 = (int)(0);
                  looprecoveredValue26: while (true) {
                     if (recoveredValue25 >= recoveredValue22) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprbyr recoveredValue27 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
                        com.spire.presentation.packages.sprzvr recoveredValue28 = ((com.spire.presentation.packages.sprbyr)(recoveredValue27)).spr_u3180__u2544_();
                        com.spire.presentation.packages.sprwur recoveredValue29 = ((com.spire.presentation.packages.sprzvr)(recoveredValue28)).spr_u2534_((int)(recoveredValue24));
                        com.spire.presentation.packages.sprwur recoveredValue30 = recoveredValue29;
                        boolean recoveredValue31 = ((com.spire.presentation.packages.sprwur)(recoveredValue29)).spr_u25A4__u2545_();
                        joinrecoveredValue32: {
                  if ((recoveredValue31 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue32;
                        } else {
                           com.spire.presentation.packages.sprkbs[] recoveredValue34 = ((com.spire.presentation.packages.sprwur)(recoveredValue30)).spr_u2526__u2544_();
                           com.spire.presentation.packages.sprkbs recoveredValue35 = recoveredValue34[0];
                           if (recoveredValue35 == null) {
                              
                              break joinrecoveredValue32;
                           } else {
                              com.spire.presentation.packages.sprkbs[] recoveredValue37 = ((com.spire.presentation.packages.sprwur)(recoveredValue30)).spr_u2526__u2544_();
                              com.spire.presentation.packages.sprkbs recoveredValue38 = recoveredValue37[1];
                              if (recoveredValue38 == null) {
                                 
                                 break joinrecoveredValue32;
                              } else {
                                 com.spire.presentation.packages.sprkbs[] recoveredValue40 = ((com.spire.presentation.packages.sprwur)(recoveredValue30)).spr_u2526__u2544_();
                                 com.spire.presentation.packages.sprkbs recoveredValue41 = recoveredValue40[0];
                                 int recoveredValue42 = ((com.spire.presentation.packages.sprkbs)(recoveredValue41)).spr_uFEFF__u2014__u2546_();
                                 int recoveredValue43 = (recoveredValue42 % 2);
                                 if (recoveredValue43 != 0) {
                                    com.spire.presentation.packages.sprkbs[] recoveredValue44 = ((com.spire.presentation.packages.sprwur)(recoveredValue30)).spr_u2526__u2544_();
                                    com.spire.presentation.packages.sprkbs recoveredValue45 = recoveredValue44[1];
                                    int recoveredValue46 = ((com.spire.presentation.packages.sprkbs)(recoveredValue45)).spr_uFEFF__u2014__u2546_();
                                    int recoveredValue47 = (recoveredValue46 % 2);
                                    if (recoveredValue47 != 0) {
                                       
                                       break joinrecoveredValue32;
                                    } else {
                                       com.spire.presentation.packages.sprbyr recoveredValue49 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
                                       com.spire.presentation.packages.sprkbs[] recoveredValue50 = ((com.spire.presentation.packages.sprwur)(recoveredValue30)).spr_u2526__u2544_();
                                       com.spire.presentation.packages.sprkbs recoveredValue51 = recoveredValue50[1];
                                       com.spire.presentation.packages.sprjcs.spr_u2120__u2545_((com.spire.presentation.packages.sprbyr)(recoveredValue49), (com.spire.presentation.packages.sprkbs)(recoveredValue51), (boolean)(((1 & 1) != 0)));
                                       
                                       break joinrecoveredValue32;
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprbyr recoveredValue53 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
                                    com.spire.presentation.packages.sprkbs[] recoveredValue54 = ((com.spire.presentation.packages.sprwur)(recoveredValue30)).spr_u2526__u2544_();
                                    com.spire.presentation.packages.sprkbs recoveredValue55 = recoveredValue54[0];
                                    com.spire.presentation.packages.sprjcs.spr_u2120__u2545_((com.spire.presentation.packages.sprbyr)(recoveredValue53), (com.spire.presentation.packages.sprkbs)(recoveredValue55), (boolean)(((1 & 1) != 0)));
                                    
                                    break joinrecoveredValue32;
                                 }
                              }
                           }
                        }
                        }
                        int recoveredValue57 = recoveredValue24 + (1);
                        int recoveredValue58 = (int)(recoveredValue57);
                        int recoveredValue59 = (int)(recoveredValue57);
                        recoveredValue24 = recoveredValue58;
                        recoveredValue25 = recoveredValue59;
                        continue looprecoveredValue26;
                     }
                  }
               } else {
                  java.lang.Object recoveredValue60 = ((com.spire.presentation.packages.sprabka)(recoveredValue5)).spr_u224C__u2546_();
                  com.spire.presentation.packages.sprwur recoveredValue61 = (com.spire.presentation.packages.sprwur)((java.lang.Object)(recoveredValue60));
                  com.spire.presentation.packages.sprwur recoveredValue62 = recoveredValue61;
                  boolean recoveredValue63 = ((com.spire.presentation.packages.sprwur)(recoveredValue61)).spr_u25A4__u2545_();
                  joinrecoveredValue64: {
            if ((recoveredValue63 ? 1 : 0) != 0) {
                     
                     break joinrecoveredValue64;
                  } else {
                     com.spire.presentation.packages.sprkbs[] recoveredValue66 = ((com.spire.presentation.packages.sprwur)(recoveredValue62)).spr_u2526__u2544_();
                     com.spire.presentation.packages.sprkbs recoveredValue67 = recoveredValue66[0];
                     joinrecoveredValue68: {
               if (recoveredValue67 == null) {
                        
                        break joinrecoveredValue68;
                     } else {
                        com.spire.presentation.packages.sprkbs[] recoveredValue70 = ((com.spire.presentation.packages.sprwur)(recoveredValue62)).spr_u2526__u2544_();
                        com.spire.presentation.packages.sprkbs recoveredValue71 = recoveredValue70[1];
                        if (recoveredValue71 == null) {
                           
                           break joinrecoveredValue68;
                        } else {
                           com.spire.presentation.packages.sprkbs[] recoveredValue73 = ((com.spire.presentation.packages.sprwur)(recoveredValue62)).spr_u2526__u2544_();
                           com.spire.presentation.packages.sprkbs recoveredValue74 = recoveredValue73[0];
                           int recoveredValue75 = ((com.spire.presentation.packages.sprkbs)(recoveredValue74)).spr_uFEFF__u2014__u2546_();
                           int recoveredValue76 = (recoveredValue75 % 2);
                           if (recoveredValue76 != 0) {
                              
                              break joinrecoveredValue68;
                           } else {
                              com.spire.presentation.packages.sprkbs[] recoveredValue78 = ((com.spire.presentation.packages.sprwur)(recoveredValue62)).spr_u2526__u2544_();
                              com.spire.presentation.packages.sprkbs recoveredValue79 = recoveredValue78[1];
                              int recoveredValue80 = ((com.spire.presentation.packages.sprkbs)(recoveredValue79)).spr_uFEFF__u2014__u2546_();
                              int recoveredValue81 = (recoveredValue80 % 2);
                              if (recoveredValue81 != 0) {
                                 
                                 break joinrecoveredValue68;
                              } else {
                                 com.spire.presentation.packages.sprbyr recoveredValue83 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
                                 com.spire.presentation.packages.sprjcs.spr_u2242__u2547_((com.spire.presentation.packages.sprbyr)(recoveredValue83), (com.spire.presentation.packages.sprwur)(recoveredValue62), (boolean)(((0 & 1) != 0)));
                                 
                                 break joinrecoveredValue68;
                              }
                           }
                        }
                     }
                     }
                     com.spire.presentation.packages.sprkbs[] recoveredValue85 = ((com.spire.presentation.packages.sprwur)(recoveredValue62)).spr_u2526__u2544_();
                     com.spire.presentation.packages.sprkbs recoveredValue86 = recoveredValue85[0];
                     if (recoveredValue86 != null) {
                        com.spire.presentation.packages.sprkbs[] recoveredValue87 = ((com.spire.presentation.packages.sprwur)(recoveredValue62)).spr_u2526__u2544_();
                        com.spire.presentation.packages.sprkbs recoveredValue88 = recoveredValue87[1];
                        if (recoveredValue88 != null) {
                           
                           break joinrecoveredValue64;
                        } else {
                           com.spire.presentation.packages.sprkbs[] recoveredValue90 = ((com.spire.presentation.packages.sprwur)(recoveredValue62)).spr_u2526__u2544_();
                           com.spire.presentation.packages.sprkbs recoveredValue91 = recoveredValue90[0];
                           if (recoveredValue91 == null) {
                              
                              break joinrecoveredValue64;
                           } else {
                              com.spire.presentation.packages.sprkbs[] recoveredValue93 = ((com.spire.presentation.packages.sprwur)(recoveredValue62)).spr_u2526__u2544_();
                              com.spire.presentation.packages.sprkbs recoveredValue94 = recoveredValue93[0];
                              int recoveredValue95 = ((com.spire.presentation.packages.sprkbs)(recoveredValue94)).spr_uFEFF__u2014__u2546_();
                              int recoveredValue96 = (recoveredValue95 % 2);
                              if (recoveredValue96 != 0) {
                                 
                                 break joinrecoveredValue64;
                              } else {
                                 com.spire.presentation.packages.sprbyr recoveredValue98 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
                                 com.spire.presentation.packages.sprjcs.spr_u2242__u2547_((com.spire.presentation.packages.sprbyr)(recoveredValue98), (com.spire.presentation.packages.sprwur)(recoveredValue62), (boolean)(((0 & 1) != 0)));
                                 
                                 break joinrecoveredValue64;
                              }
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprkbs[] recoveredValue100 = ((com.spire.presentation.packages.sprwur)(recoveredValue62)).spr_u2526__u2544_();
                        com.spire.presentation.packages.sprkbs recoveredValue101 = recoveredValue100[1];
                        if (recoveredValue101 == null) {
                           com.spire.presentation.packages.sprkbs[] recoveredValue102 = ((com.spire.presentation.packages.sprwur)(recoveredValue62)).spr_u2526__u2544_();
                           com.spire.presentation.packages.sprkbs recoveredValue103 = recoveredValue102[1];
                           if (recoveredValue103 != null) {
                              
                              break joinrecoveredValue64;
                           } else {
                              com.spire.presentation.packages.sprkbs[] recoveredValue105 = ((com.spire.presentation.packages.sprwur)(recoveredValue62)).spr_u2526__u2544_();
                              com.spire.presentation.packages.sprkbs recoveredValue106 = recoveredValue105[0];
                              if (recoveredValue106 == null) {
                                 
                                 break joinrecoveredValue64;
                              } else {
                                 com.spire.presentation.packages.sprkbs[] recoveredValue108 = ((com.spire.presentation.packages.sprwur)(recoveredValue62)).spr_u2526__u2544_();
                                 com.spire.presentation.packages.sprkbs recoveredValue109 = recoveredValue108[0];
                                 int recoveredValue110 = ((com.spire.presentation.packages.sprkbs)(recoveredValue109)).spr_uFEFF__u2014__u2546_();
                                 int recoveredValue111 = (recoveredValue110 % 2);
                                 if (recoveredValue111 != 0) {
                                    
                                    break joinrecoveredValue64;
                                 } else {
                                    com.spire.presentation.packages.sprbyr recoveredValue113 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
                                    com.spire.presentation.packages.sprjcs.spr_u2242__u2547_((com.spire.presentation.packages.sprbyr)(recoveredValue113), (com.spire.presentation.packages.sprwur)(recoveredValue62), (boolean)(((0 & 1) != 0)));
                                    
                                    break joinrecoveredValue64;
                                 }
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprkbs[] recoveredValue115 = ((com.spire.presentation.packages.sprwur)(recoveredValue62)).spr_u2526__u2544_();
                           com.spire.presentation.packages.sprkbs recoveredValue116 = recoveredValue115[1];
                           int recoveredValue117 = ((com.spire.presentation.packages.sprkbs)(recoveredValue116)).spr_uFEFF__u2014__u2546_();
                           int recoveredValue118 = (recoveredValue117 % 2);
                           if (recoveredValue118 == 0) {
                              com.spire.presentation.packages.sprbyr recoveredValue119 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
                              com.spire.presentation.packages.sprjcs.spr_u2242__u2547_((com.spire.presentation.packages.sprbyr)(recoveredValue119), (com.spire.presentation.packages.sprwur)(recoveredValue62), (boolean)(((0 & 1) != 0)));
                              
                              break joinrecoveredValue64;
                           } else {
                              com.spire.presentation.packages.sprkbs[] recoveredValue121 = ((com.spire.presentation.packages.sprwur)(recoveredValue62)).spr_u2526__u2544_();
                              com.spire.presentation.packages.sprkbs recoveredValue122 = recoveredValue121[1];
                              if (recoveredValue122 != null) {
                                 
                                 break joinrecoveredValue64;
                              } else {
                                 com.spire.presentation.packages.sprkbs[] recoveredValue124 = ((com.spire.presentation.packages.sprwur)(recoveredValue62)).spr_u2526__u2544_();
                                 com.spire.presentation.packages.sprkbs recoveredValue125 = recoveredValue124[0];
                                 if (recoveredValue125 == null) {
                                    
                                    break joinrecoveredValue64;
                                 } else {
                                    com.spire.presentation.packages.sprkbs[] recoveredValue127 = ((com.spire.presentation.packages.sprwur)(recoveredValue62)).spr_u2526__u2544_();
                                    com.spire.presentation.packages.sprkbs recoveredValue128 = recoveredValue127[0];
                                    int recoveredValue129 = ((com.spire.presentation.packages.sprkbs)(recoveredValue128)).spr_uFEFF__u2014__u2546_();
                                    int recoveredValue130 = (recoveredValue129 % 2);
                                    if (recoveredValue130 != 0) {
                                       
                                       break joinrecoveredValue64;
                                    } else {
                                       com.spire.presentation.packages.sprbyr recoveredValue132 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
                                       com.spire.presentation.packages.sprjcs.spr_u2242__u2547_((com.spire.presentation.packages.sprbyr)(recoveredValue132), (com.spire.presentation.packages.sprwur)(recoveredValue62), (boolean)(((0 & 1) != 0)));
                                       
                                       break joinrecoveredValue64;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
                  }
                  int recoveredValue134 = recoveredValue16 + (1);
                  int recoveredValue135 = (int)(recoveredValue134);
                  int recoveredValue136 = (int)(recoveredValue134);
                  recoveredValue16 = recoveredValue135;
                  recoveredValue17 = recoveredValue136;
                  continue looprecoveredValue18;
               }
            }
         } else {
            com.spire.presentation.packages.sprbyr recoveredValue137 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
            com.spire.presentation.packages.sprzvr recoveredValue138 = ((com.spire.presentation.packages.sprbyr)(recoveredValue137)).spr_u3180__u2544_();
            int recoveredValue139 = recoveredValue7 + (1);
            com.spire.presentation.packages.sprwur recoveredValue140 = ((com.spire.presentation.packages.sprzvr)(recoveredValue138)).spr_u2534_((int)(recoveredValue7));
            ((com.spire.presentation.packages.sprabka)(recoveredValue5)).spr_u232B__u2447__uFEFF__u2014_((java.lang.Object)(recoveredValue140));
            int recoveredValue141 = (int)(recoveredValue139);
            int recoveredValue142 = (int)(recoveredValue139);
            recoveredValue7 = recoveredValue141;
            recoveredValue8 = recoveredValue142;
            continue looprecoveredValue9;
         }
      }
   }

   private com.spire.presentation.packages.sprhxr spr_u2154__u2544_(int arg0) {
      com.spire.presentation.packages.sprhxr recoveredValue1 = new com.spire.presentation.packages.sprhxr((int)(arg0));
      com.spire.presentation.packages.sprhxr recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 >= arg0) {
            com.spire.presentation.packages.sprbyr recoveredValue7 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
            com.spire.presentation.packages.sprzvr recoveredValue8 = ((com.spire.presentation.packages.sprbyr)(recoveredValue7)).spr_u3180__u2544_();
            int recoveredValue9 = ((com.spire.presentation.packages.sprzvr)(recoveredValue8)).spr_u2593__u00AC_();
            int recoveredValue10 = recoveredValue9;
            int recoveredValue11 = 0;
            int recoveredValue12 = (int)(recoveredValue11);
            int recoveredValue13 = (int)(0);
            looprecoveredValue14: while (true) {
               if (recoveredValue13 >= recoveredValue10) {
                  return (com.spire.presentation.packages.sprhxr)(recoveredValue2);
               } else {
                  com.spire.presentation.packages.sprbyr recoveredValue15 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprzvr recoveredValue16 = ((com.spire.presentation.packages.sprbyr)(recoveredValue15)).spr_u3180__u2544_();
                  com.spire.presentation.packages.sprwur recoveredValue17 = ((com.spire.presentation.packages.sprzvr)(recoveredValue16)).spr_u2534_((int)(recoveredValue12));
                  boolean recoveredValue18 = ((com.spire.presentation.packages.sprwur)(recoveredValue17)).spr_u25A4__u2545_();
                  joinrecoveredValue19: {
            if ((recoveredValue18 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue19;
                  } else {
                     com.spire.presentation.packages.sprbyr recoveredValue21 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
                     com.spire.presentation.packages.sprzvr recoveredValue22 = ((com.spire.presentation.packages.sprbyr)(recoveredValue21)).spr_u3180__u2544_();
                     com.spire.presentation.packages.sprwur recoveredValue23 = ((com.spire.presentation.packages.sprzvr)(recoveredValue22)).spr_u2534_((int)(recoveredValue12));
                     com.spire.presentation.packages.sprwur recoveredValue24 = recoveredValue23;
                     com.spire.presentation.packages.sprkbs[] recoveredValue25 = ((com.spire.presentation.packages.sprwur)(recoveredValue23)).spr_u2526__u2544_();
                     com.spire.presentation.packages.sprkbs recoveredValue26 = recoveredValue25[0];
                     com.spire.presentation.packages.sprkbs recoveredValue27 = recoveredValue26;
                     com.spire.presentation.packages.sprkbs[] recoveredValue28 = ((com.spire.presentation.packages.sprwur)(recoveredValue23)).spr_u2526__u2544_();
                     com.spire.presentation.packages.sprkbs recoveredValue29 = recoveredValue28[1];
                     com.spire.presentation.packages.sprkbs recoveredValue30 = recoveredValue29;
                     if (recoveredValue27 == null) {
                        if (recoveredValue27 == null) {
                           if (recoveredValue27 != null) {
                              
                              break joinrecoveredValue19;
                           } else {
                              if (recoveredValue30 == null) {
                                 
                                 break joinrecoveredValue19;
                              } else {
                                 int recoveredValue33 = ((com.spire.presentation.packages.sprkbs)(recoveredValue30)).spr_uFEFF__u2014__u2546_();
                                 this.spr_u252F__u2545_((com.spire.presentation.packages.sprhxr)(recoveredValue2), (com.spire.presentation.packages.sprwur)(recoveredValue24), (int)(recoveredValue33));
                                 
                                 break joinrecoveredValue19;
                              }
                           }
                        } else {
                           if (recoveredValue30 != null) {
                              if (recoveredValue27 != null) {
                                 
                                 break joinrecoveredValue19;
                              } else {
                                 if (recoveredValue30 == null) {
                                    
                                    break joinrecoveredValue19;
                                 } else {
                                    int recoveredValue37 = ((com.spire.presentation.packages.sprkbs)(recoveredValue30)).spr_uFEFF__u2014__u2546_();
                                    this.spr_u252F__u2545_((com.spire.presentation.packages.sprhxr)(recoveredValue2), (com.spire.presentation.packages.sprwur)(recoveredValue24), (int)(recoveredValue37));
                                    
                                    break joinrecoveredValue19;
                                 }
                              }
                           } else {
                              int recoveredValue39 = ((com.spire.presentation.packages.sprkbs)(recoveredValue27)).spr_uFEFF__u2014__u2546_();
                              this.spr_u252F__u2545_((com.spire.presentation.packages.sprhxr)(recoveredValue2), (com.spire.presentation.packages.sprwur)(recoveredValue24), (int)(recoveredValue39));
                              
                              break joinrecoveredValue19;
                           }
                        }
                     } else {
                        if (recoveredValue30 == null) {
                           if (recoveredValue27 == null) {
                              if (recoveredValue27 != null) {
                                 
                                 break joinrecoveredValue19;
                              } else {
                                 if (recoveredValue30 == null) {
                                    
                                    break joinrecoveredValue19;
                                 } else {
                                    int recoveredValue43 = ((com.spire.presentation.packages.sprkbs)(recoveredValue30)).spr_uFEFF__u2014__u2546_();
                                    this.spr_u252F__u2545_((com.spire.presentation.packages.sprhxr)(recoveredValue2), (com.spire.presentation.packages.sprwur)(recoveredValue24), (int)(recoveredValue43));
                                    
                                    break joinrecoveredValue19;
                                 }
                              }
                           } else {
                              if (recoveredValue30 != null) {
                                 if (recoveredValue27 != null) {
                                    
                                    break joinrecoveredValue19;
                                 } else {
                                    if (recoveredValue30 == null) {
                                       
                                       break joinrecoveredValue19;
                                    } else {
                                       int recoveredValue47 = ((com.spire.presentation.packages.sprkbs)(recoveredValue30)).spr_uFEFF__u2014__u2546_();
                                       this.spr_u252F__u2545_((com.spire.presentation.packages.sprhxr)(recoveredValue2), (com.spire.presentation.packages.sprwur)(recoveredValue24), (int)(recoveredValue47));
                                       
                                       break joinrecoveredValue19;
                                    }
                                 }
                              } else {
                                 int recoveredValue49 = ((com.spire.presentation.packages.sprkbs)(recoveredValue27)).spr_uFEFF__u2014__u2546_();
                                 this.spr_u252F__u2545_((com.spire.presentation.packages.sprhxr)(recoveredValue2), (com.spire.presentation.packages.sprwur)(recoveredValue24), (int)(recoveredValue49));
                                 
                                 break joinrecoveredValue19;
                              }
                           }
                        } else {
                           int recoveredValue51 = ((com.spire.presentation.packages.sprkbs)(recoveredValue27)).spr_uFEFF__u2014__u2546_();
                           int recoveredValue52 = ((com.spire.presentation.packages.sprkbs)(recoveredValue30)).spr_uFEFF__u2014__u2546_();
                           if (recoveredValue51 != recoveredValue52) {
                              int recoveredValue53 = ((com.spire.presentation.packages.sprkbs)(recoveredValue27)).spr_uFEFF__u2014__u2546_();
                              this.spr_u252F__u2545_((com.spire.presentation.packages.sprhxr)(recoveredValue2), (com.spire.presentation.packages.sprwur)(recoveredValue24), (int)(recoveredValue53));
                              int recoveredValue54 = ((com.spire.presentation.packages.sprkbs)(recoveredValue30)).spr_uFEFF__u2014__u2546_();
                              this.spr_u252F__u2545_((com.spire.presentation.packages.sprhxr)(recoveredValue2), (com.spire.presentation.packages.sprwur)(recoveredValue24), (int)(recoveredValue54));
                              
                              break joinrecoveredValue19;
                           } else {
                              int recoveredValue56 = ((com.spire.presentation.packages.sprkbs)(recoveredValue27)).spr_uFEFF__u2014__u2546_();
                              this.spr_u252F__u2545_((com.spire.presentation.packages.sprhxr)(recoveredValue2), (com.spire.presentation.packages.sprwur)(recoveredValue24), (int)(recoveredValue56));
                              
                              break joinrecoveredValue19;
                           }
                        }
                     }
                  }
                  }
                  int recoveredValue58 = recoveredValue12 + (1);
                  int recoveredValue59 = (int)(recoveredValue58);
                  int recoveredValue60 = (int)(recoveredValue58);
                  recoveredValue12 = recoveredValue59;
                  recoveredValue13 = recoveredValue60;
                  continue looprecoveredValue14;
               }
            }
         } else {
            int recoveredValue62 = recoveredValue4 + (1);
            com.spire.presentation.packages.sprzvr recoveredValue63 = new com.spire.presentation.packages.sprzvr();
            ((com.spire.presentation.packages.sprhxr)(recoveredValue2)).spr_u2155__u2545_((com.spire.presentation.packages.sprzvr)(recoveredValue63));
            int recoveredValue64 = (int)(recoveredValue62);
            int recoveredValue65 = (int)(recoveredValue62);
            recoveredValue4 = recoveredValue64;
            recoveredValue5 = recoveredValue65;
            continue looprecoveredValue6;
         }
      }
   }

   private void spr_u252F__u2545_(com.spire.presentation.packages.sprhxr arg0, com.spire.presentation.packages.sprwur arg1, int arg2) {
      com.spire.presentation.packages.spracs[] recoveredValue0 = ((com.spire.presentation.packages.sprwur)(arg1)).spr_u252D__u2544_();
      com.spire.presentation.packages.spracs recoveredValue1 = recoveredValue0[0];
      com.spire.presentation.packages.spracs[] recoveredValue2 = ((com.spire.presentation.packages.spracs)(recoveredValue1)).spr_u2509__u2546_();
      com.spire.presentation.packages.spracs recoveredValue3 = recoveredValue2[arg2];
      com.spire.presentation.packages.spracs[] recoveredValue4 = ((com.spire.presentation.packages.sprwur)(arg1)).spr_u252D__u2544_();
      com.spire.presentation.packages.spracs recoveredValue5 = recoveredValue4[1];
      com.spire.presentation.packages.spracs[] recoveredValue6 = ((com.spire.presentation.packages.spracs)(recoveredValue5)).spr_u2509__u2546_();
      com.spire.presentation.packages.spracs recoveredValue7 = recoveredValue6[arg2];
      boolean recoveredValue8 = ((com.spire.presentation.packages.spracs)(recoveredValue3)).spr_u2159__u2546_((com.spire.presentation.packages.spracs)(recoveredValue7));
      if ((recoveredValue8 ? 1 : 0) != 0) {
         return;
      } else {
         com.spire.presentation.packages.sprzvr recoveredValue9 = ((com.spire.presentation.packages.sprhxr)(arg0)).spr_u2534_((int)(arg2));
         com.spire.presentation.packages.sprwur recoveredValue19 = new com.spire.presentation.packages.sprwur((com.spire.presentation.packages.spracs)(((((com.spire.presentation.packages.spracs)(((((com.spire.presentation.packages.sprwur)(arg1)).spr_u252D__u2544_())[0]))).spr_u2509__u2546_())[arg2])), (com.spire.presentation.packages.spracs)(((((com.spire.presentation.packages.spracs)(((((com.spire.presentation.packages.sprwur)(arg1)).spr_u252D__u2544_())[1]))).spr_u2509__u2546_())[arg2])));
         ((com.spire.presentation.packages.sprzvr)(recoveredValue9)).spr_u2547__u2546_((com.spire.presentation.packages.sprwur)(recoveredValue19));
         return;
      }
   }

   private com.spire.presentation.packages.sprytr spr_u2589__u2544_(int arg0) {
      com.spire.presentation.packages.sprytr recoveredValue1 = new com.spire.presentation.packages.sprytr((int)(arg0));
      com.spire.presentation.packages.sprytr recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 >= arg0) {
            com.spire.presentation.packages.sprwvn recoveredValue8 = new com.spire.presentation.packages.sprwvn();
            com.spire.presentation.packages.sprwvn recoveredValue9 = recoveredValue8;
            com.spire.presentation.packages.sprbyr recoveredValue10 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
            com.spire.presentation.packages.sprnyr recoveredValue11 = ((com.spire.presentation.packages.sprbyr)(recoveredValue10)).spr_u252D__u2544_();
            int recoveredValue12 = ((com.spire.presentation.packages.sprnyr)(recoveredValue11)).spr_u2593__u00AC_();
            int recoveredValue13 = recoveredValue12;
            int recoveredValue14 = 0;
            int recoveredValue15 = (int)(recoveredValue14);
            int recoveredValue16 = (int)(0);
            looprecoveredValue17: while (true) {
               if (recoveredValue16 >= recoveredValue13) {
                  return (com.spire.presentation.packages.sprytr)(recoveredValue2);
               } else {
                  ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).clear();
                  com.spire.presentation.packages.sprbyr recoveredValue18 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprnyr recoveredValue19 = ((com.spire.presentation.packages.sprbyr)(recoveredValue18)).spr_u252D__u2544_();
                  com.spire.presentation.packages.spracs recoveredValue20 = ((com.spire.presentation.packages.sprnyr)(recoveredValue19)).spr_u2534_((int)(recoveredValue15));
                  com.spire.presentation.packages.sprqcs recoveredValue21 = ((com.spire.presentation.packages.spracs)(recoveredValue20)).spr_u2526__u2544_();
                  int recoveredValue22 = ((com.spire.presentation.packages.sprqcs)(recoveredValue21)).spr_u2593__u00AC_();
                  int recoveredValue23 = recoveredValue22;
                  int recoveredValue24 = 0;
                  int recoveredValue25 = (int)(recoveredValue24);
                  int recoveredValue26 = (int)(0);
                  looprecoveredValue27: while (true) {
                     if (recoveredValue26 >= recoveredValue23) {
                        int recoveredValue28 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).size();
                        int recoveredValue29 = recoveredValue28;
                        com.spire.presentation.packages.sprbyr recoveredValue30 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
                        com.spire.presentation.packages.sprnyr recoveredValue31 = ((com.spire.presentation.packages.sprbyr)(recoveredValue30)).spr_u252D__u2544_();
                        com.spire.presentation.packages.spracs recoveredValue32 = ((com.spire.presentation.packages.sprnyr)(recoveredValue31)).spr_u2534_((int)(recoveredValue15));
                        com.spire.presentation.packages.spracs[] recoveredValue33 = new com.spire.presentation.packages.spracs[arg0];
                        ((com.spire.presentation.packages.spracs)(recoveredValue32)).spr_u25A2__u2545_((com.spire.presentation.packages.spracs[])(recoveredValue33));
                        int recoveredValue34 = 0;
                        int recoveredValue35 = (int)(recoveredValue34);
                        int recoveredValue36 = (int)(0);
                        looprecoveredValue37: while (true) {
                           if (recoveredValue36 >= recoveredValue29) {
                              int recoveredValue38 = recoveredValue15 + (1);
                              int recoveredValue39 = (int)(recoveredValue38);
                              int recoveredValue40 = (int)(recoveredValue38);
                              recoveredValue15 = recoveredValue39;
                              recoveredValue16 = recoveredValue40;
                              continue looprecoveredValue17;
                           } else {
                              java.lang.Object recoveredValue41 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).get((int)(recoveredValue35));
                              java.lang.Integer recoveredValue42 = (java.lang.Integer)((java.lang.Object)(recoveredValue41));
                              int recoveredValue43 = ((java.lang.Integer)(recoveredValue42)).intValue();
                              com.spire.presentation.packages.sprnyr recoveredValue44 = ((com.spire.presentation.packages.sprytr)(recoveredValue2)).spr_u2534_((int)(recoveredValue43));
                              com.spire.presentation.packages.sprbyr recoveredValue45 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
                              com.spire.presentation.packages.sprnyr recoveredValue46 = ((com.spire.presentation.packages.sprbyr)(recoveredValue45)).spr_u252D__u2544_();
                              com.spire.presentation.packages.spracs recoveredValue47 = ((com.spire.presentation.packages.sprnyr)(recoveredValue46)).spr_u2534_((int)(recoveredValue15));
                              com.spire.presentation.packages.spracs[] recoveredValue48 = ((com.spire.presentation.packages.spracs)(recoveredValue47)).spr_u2509__u2546_();
                              java.lang.Object recoveredValue49 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).get((int)(recoveredValue35));
                              java.lang.Integer recoveredValue50 = (java.lang.Integer)((java.lang.Object)(recoveredValue49));
                              int recoveredValue51 = ((java.lang.Integer)(recoveredValue50)).intValue();
                              com.spire.presentation.packages.spracs recoveredValue56 = new com.spire.presentation.packages.spracs((com.spire.presentation.packages.spracs)((((com.spire.presentation.packages.sprnyr)((((com.spire.presentation.packages.sprbyr)((((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_))).spr_u252D__u2544_()))).spr_u2534_((int)(recoveredValue15)))));
                              int recoveredValue57 = recoveredValue35 + (1);
                              ((java.lang.Object[])(recoveredValue48))[recoveredValue51] = recoveredValue56;
                              ((com.spire.presentation.packages.sprnyr)(recoveredValue44)).spr_u254B__u2546_((com.spire.presentation.packages.spracs)(recoveredValue56));
                              int recoveredValue58 = (int)(recoveredValue57);
                              int recoveredValue59 = (int)(recoveredValue57);
                              recoveredValue35 = recoveredValue58;
                              recoveredValue36 = recoveredValue59;
                              continue looprecoveredValue37;
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprbyr recoveredValue60 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
                        com.spire.presentation.packages.sprnyr recoveredValue61 = ((com.spire.presentation.packages.sprbyr)(recoveredValue60)).spr_u252D__u2544_();
                        com.spire.presentation.packages.spracs recoveredValue62 = ((com.spire.presentation.packages.sprnyr)(recoveredValue61)).spr_u2534_((int)(recoveredValue15));
                        com.spire.presentation.packages.sprqcs recoveredValue63 = ((com.spire.presentation.packages.spracs)(recoveredValue62)).spr_u2526__u2544_();
                        com.spire.presentation.packages.sprkbs recoveredValue64 = ((com.spire.presentation.packages.sprqcs)(recoveredValue63)).spr_u2534_((int)(recoveredValue25));
                        int recoveredValue65 = ((com.spire.presentation.packages.sprkbs)(recoveredValue64)).spr_uFEFF__u2014__u2546_();
                        java.lang.Integer recoveredValue66 = java.lang.Integer.valueOf((int)(recoveredValue65));
                        int recoveredValue67 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).indexOf((java.lang.Object)(recoveredValue66));
                        if (recoveredValue67 != -1) {
                           int recoveredValue68 = recoveredValue25 + (1);
                           int recoveredValue69 = (int)(recoveredValue68);
                           int recoveredValue70 = (int)(recoveredValue68);
                           recoveredValue25 = recoveredValue69;
                           recoveredValue26 = recoveredValue70;
                           continue looprecoveredValue27;
                        } else {
                           com.spire.presentation.packages.sprbyr recoveredValue71 = ((com.spire.presentation.packages.sprmcs)(this)).spr_u2031_;
                           com.spire.presentation.packages.sprnyr recoveredValue72 = ((com.spire.presentation.packages.sprbyr)(recoveredValue71)).spr_u252D__u2544_();
                           com.spire.presentation.packages.spracs recoveredValue73 = ((com.spire.presentation.packages.sprnyr)(recoveredValue72)).spr_u2534_((int)(recoveredValue15));
                           com.spire.presentation.packages.sprqcs recoveredValue74 = ((com.spire.presentation.packages.spracs)(recoveredValue73)).spr_u2526__u2544_();
                           com.spire.presentation.packages.sprkbs recoveredValue75 = ((com.spire.presentation.packages.sprqcs)(recoveredValue74)).spr_u2534_((int)(recoveredValue25));
                           int recoveredValue76 = ((com.spire.presentation.packages.sprkbs)(recoveredValue75)).spr_uFEFF__u2014__u2546_();
                           java.lang.Integer recoveredValue77 = java.lang.Integer.valueOf((int)(recoveredValue76));
                           boolean recoveredValue78 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).add((java.lang.Object)(recoveredValue77));
                           int recoveredValue79 = recoveredValue25 + (1);
                           int recoveredValue80 = (int)(recoveredValue79);
                           int recoveredValue81 = (int)(recoveredValue79);
                           recoveredValue25 = recoveredValue80;
                           recoveredValue26 = recoveredValue81;
                           continue looprecoveredValue27;
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue83 = recoveredValue4 + (1);
            com.spire.presentation.packages.sprnyr recoveredValue84 = new com.spire.presentation.packages.sprnyr();
            ((com.spire.presentation.packages.sprytr)(recoveredValue2)).spr_u2440__u2546_((com.spire.presentation.packages.sprnyr)(recoveredValue84));
            int recoveredValue85 = (int)(recoveredValue83);
            int recoveredValue86 = (int)(recoveredValue83);
            recoveredValue4 = recoveredValue85;
            recoveredValue5 = recoveredValue86;
            continue looprecoveredValue6;
         }
      }
   }
}
