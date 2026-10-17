package com.spire.presentation.packages;

public class sprrgd implements sprmo {
   private byte[] spr_u201D_;
   private int[][][] spr_u2031_;

   @Override
   public void spr_u2020__uFEFF__u2014_/* $VF was: spr†﻿— */(byte[] abyte) {
      int[] aint2 = new int[4];
      int k = 1;
      int[] aint = aint2;

      int i;
      for (int j = i = 15; j >= 0; j = i) {
         int[] aint1 = this.spr_u2031_[i][abyte[i] & 0xFF];
         aint[0] ^= aint1[0];
         aint[1] ^= aint1[1];
         aint[2] ^= aint1[2];
         k = aint[3] ^ aint1[3];
         i--;
         aint[3] = k;
      }

      sprtsa.spr_u3020__u201D_/* $VF was: spr〠” */(aint, abyte, 0);
   }

   @Override
   public void spr_u252F__uFEFF__u2014_(byte[] arg0) {
      int[][][] recoveredValue0 = ((com.spire.presentation.packages.sprrgd)(this)).spr_u2031_;
      if (recoveredValue0 != null) {
         byte[] recoveredValue1 = ((com.spire.presentation.packages.sprrgd)(this)).spr_u201D_;
         boolean recoveredValue2 = com.spire.presentation.packages.sprzra.spr_u2520__u201D_((byte[])(recoveredValue1), (byte[])(arg0));
         if ((recoveredValue2 ? 1 : 0) == 0) {
            byte[] recoveredValue3 = com.spire.presentation.packages.sprzra.spr_u2592__u201D_((byte[])(arg0));
            ((com.spire.presentation.packages.sprrgd)(this)).spr_u201D_ = recoveredValue3;
            int[][][] recoveredValue4 = ((com.spire.presentation.packages.sprrgd)(this)).spr_u2031_;
            int[][] recoveredValue5 = recoveredValue4[0];
            int[] recoveredValue6 = recoveredValue5[128];
            com.spire.presentation.packages.sprdnd.spr_u25D1__uFE3C_((byte[])(arg0), (int[])(recoveredValue6));
            int recoveredValue7 = 64;
            int recoveredValue8 = (int)(recoveredValue7);
            int recoveredValue9 = (int)(64);
            looprecoveredValue10: while (true) {
               if (recoveredValue9 < 1) {
                  int recoveredValue11 = 0;
                  int recoveredValue12 = (int)(recoveredValue11);
                  looprecoveredValue13: while (true) {
                     int recoveredValue14 = 2;
                     int recoveredValue15 = (int)(recoveredValue14);
                     int recoveredValue16 = (int)(2);
                     looprecoveredValue17: while (true) {
                        if (recoveredValue16 >= 256) {
                           int recoveredValue18 = recoveredValue12 + (1);
                           if (recoveredValue18 != 16) {
                              int recoveredValue19 = 128;
                              int recoveredValue20 = (int)(recoveredValue19);
                              int recoveredValue21 = (int)(128);
                              looprecoveredValue22: while (true) {
                                 if (recoveredValue21 <= 0) {
                                    int recoveredValue23 = (int)(recoveredValue18);
                                    recoveredValue12 = recoveredValue23;
                                    continue looprecoveredValue13;
                                 } else {
                                    int[][][] recoveredValue24 = ((com.spire.presentation.packages.sprrgd)(this)).spr_u2031_;
                                    int recoveredValue25 = (recoveredValue18 - 1);
                                    int[][] recoveredValue26 = recoveredValue24[recoveredValue25];
                                    int[] recoveredValue27 = recoveredValue26[recoveredValue20];
                                    int[][][] recoveredValue28 = ((com.spire.presentation.packages.sprrgd)(this)).spr_u2031_;
                                    int[][] recoveredValue29 = recoveredValue28[recoveredValue18];
                                    int[] recoveredValue30 = recoveredValue29[recoveredValue20];
                                    com.spire.presentation.packages.sprdnd.spr_u2020__uFE3C_((int[])(recoveredValue27), (int[])(recoveredValue30));
                                    int recoveredValue31 = (recoveredValue20 >> 1);
                                    int recoveredValue32 = recoveredValue31;
                                    int recoveredValue33 = (int)(recoveredValue32);
                                    int recoveredValue34 = (int)(recoveredValue31);
                                    recoveredValue20 = recoveredValue33;
                                    recoveredValue21 = recoveredValue34;
                                    continue looprecoveredValue22;
                                 }
                              }
                           } else {
                              return;
                           }
                        } else {
                           int recoveredValue35 = 1;
                           int recoveredValue36 = (int)(recoveredValue35);
                           int recoveredValue37 = (int)(1);
                           looprecoveredValue38: while (true) {
                              if (recoveredValue37 >= recoveredValue15) {
                                 int recoveredValue39 = (recoveredValue15 + recoveredValue15);
                                 int recoveredValue40 = recoveredValue39;
                                 int recoveredValue41 = (int)(recoveredValue40);
                                 int recoveredValue42 = (int)(recoveredValue39);
                                 recoveredValue15 = recoveredValue41;
                                 recoveredValue16 = recoveredValue42;
                                 continue looprecoveredValue17;
                              } else {
                                 int[][][] recoveredValue43 = ((com.spire.presentation.packages.sprrgd)(this)).spr_u2031_;
                                 int[][] recoveredValue44 = recoveredValue43[recoveredValue12];
                                 int[] recoveredValue45 = recoveredValue44[recoveredValue15];
                                 int[][][] recoveredValue46 = ((com.spire.presentation.packages.sprrgd)(this)).spr_u2031_;
                                 int[][] recoveredValue47 = recoveredValue46[recoveredValue12];
                                 int[] recoveredValue48 = recoveredValue47[recoveredValue36];
                                 int[][][] recoveredValue49 = ((com.spire.presentation.packages.sprrgd)(this)).spr_u2031_;
                                 int[][] recoveredValue50 = recoveredValue49[recoveredValue12];
                                 int recoveredValue51 = (recoveredValue15 + recoveredValue36);
                                 int recoveredValue52 = recoveredValue36 + (1);
                                 int[] recoveredValue53 = recoveredValue50[recoveredValue51];
                                 com.spire.presentation.packages.sprdnd.spr_u2534__uFE3C_((int[])(recoveredValue45), (int[])(recoveredValue48), (int[])(recoveredValue53));
                                 int recoveredValue54 = (int)(recoveredValue52);
                                 int recoveredValue55 = (int)(recoveredValue52);
                                 recoveredValue36 = recoveredValue54;
                                 recoveredValue37 = recoveredValue55;
                                 continue looprecoveredValue38;
                              }
                           }
                        }
                     }
                  }
               } else {
                  int[][][] recoveredValue56 = ((com.spire.presentation.packages.sprrgd)(this)).spr_u2031_;
                  int[][] recoveredValue57 = recoveredValue56[0];
                  int recoveredValue58 = (recoveredValue8 + recoveredValue8);
                  int[] recoveredValue59 = recoveredValue57[recoveredValue58];
                  int[][][] recoveredValue60 = ((com.spire.presentation.packages.sprrgd)(this)).spr_u2031_;
                  int[][] recoveredValue61 = recoveredValue60[0];
                  int[] recoveredValue62 = recoveredValue61[recoveredValue8];
                  com.spire.presentation.packages.sprdnd.spr_u258E__uFE3B_((int[])(recoveredValue59), (int[])(recoveredValue62));
                  int recoveredValue63 = (recoveredValue8 >> 1);
                  int recoveredValue64 = recoveredValue63;
                  int recoveredValue65 = (int)(recoveredValue64);
                  int recoveredValue66 = (int)(recoveredValue63);
                  recoveredValue8 = recoveredValue65;
                  recoveredValue9 = recoveredValue66;
                  continue looprecoveredValue10;
               }
            }
         } else {
            return;
         }
      } else {
         int[][][] recoveredValue67 = new int[16][256][4];
         ((com.spire.presentation.packages.sprrgd)(this)).spr_u2031_ = recoveredValue67;
         byte[] recoveredValue68 = com.spire.presentation.packages.sprzra.spr_u2592__u201D_((byte[])(arg0));
         ((com.spire.presentation.packages.sprrgd)(this)).spr_u201D_ = recoveredValue68;
         int[][][] recoveredValue69 = ((com.spire.presentation.packages.sprrgd)(this)).spr_u2031_;
         int[][] recoveredValue70 = recoveredValue69[0];
         int[] recoveredValue71 = recoveredValue70[128];
         com.spire.presentation.packages.sprdnd.spr_u25D1__uFE3C_((byte[])(arg0), (int[])(recoveredValue71));
         int recoveredValue72 = 64;
         int recoveredValue73 = (int)(recoveredValue72);
         int recoveredValue74 = (int)(64);
         looprecoveredValue75: while (true) {
            if (recoveredValue74 < 1) {
               int recoveredValue76 = 0;
               int recoveredValue77 = (int)(recoveredValue76);
               looprecoveredValue78: while (true) {
                  int recoveredValue79 = 2;
                  int recoveredValue80 = (int)(recoveredValue79);
                  int recoveredValue81 = (int)(2);
                  looprecoveredValue82: while (true) {
                     if (recoveredValue81 >= 256) {
                        int recoveredValue83 = recoveredValue77 + (1);
                        if (recoveredValue83 != 16) {
                           int recoveredValue84 = 128;
                           int recoveredValue85 = (int)(recoveredValue84);
                           int recoveredValue86 = (int)(128);
                           looprecoveredValue87: while (true) {
                              if (recoveredValue86 <= 0) {
                                 int recoveredValue88 = (int)(recoveredValue83);
                                 recoveredValue77 = recoveredValue88;
                                 continue looprecoveredValue78;
                              } else {
                                 int[][][] recoveredValue89 = ((com.spire.presentation.packages.sprrgd)(this)).spr_u2031_;
                                 int recoveredValue90 = (recoveredValue83 - 1);
                                 int[][] recoveredValue91 = recoveredValue89[recoveredValue90];
                                 int[] recoveredValue92 = recoveredValue91[recoveredValue85];
                                 int[][][] recoveredValue93 = ((com.spire.presentation.packages.sprrgd)(this)).spr_u2031_;
                                 int[][] recoveredValue94 = recoveredValue93[recoveredValue83];
                                 int[] recoveredValue95 = recoveredValue94[recoveredValue85];
                                 com.spire.presentation.packages.sprdnd.spr_u2020__uFE3C_((int[])(recoveredValue92), (int[])(recoveredValue95));
                                 int recoveredValue96 = (recoveredValue85 >> 1);
                                 int recoveredValue97 = recoveredValue96;
                                 int recoveredValue98 = (int)(recoveredValue97);
                                 int recoveredValue99 = (int)(recoveredValue96);
                                 recoveredValue85 = recoveredValue98;
                                 recoveredValue86 = recoveredValue99;
                                 continue looprecoveredValue87;
                              }
                           }
                        } else {
                           return;
                        }
                     } else {
                        int recoveredValue100 = 1;
                        int recoveredValue101 = (int)(recoveredValue100);
                        int recoveredValue102 = (int)(1);
                        looprecoveredValue103: while (true) {
                           if (recoveredValue102 >= recoveredValue80) {
                              int recoveredValue104 = (recoveredValue80 + recoveredValue80);
                              int recoveredValue105 = recoveredValue104;
                              int recoveredValue106 = (int)(recoveredValue105);
                              int recoveredValue107 = (int)(recoveredValue104);
                              recoveredValue80 = recoveredValue106;
                              recoveredValue81 = recoveredValue107;
                              continue looprecoveredValue82;
                           } else {
                              int[][][] recoveredValue108 = ((com.spire.presentation.packages.sprrgd)(this)).spr_u2031_;
                              int[][] recoveredValue109 = recoveredValue108[recoveredValue77];
                              int[] recoveredValue110 = recoveredValue109[recoveredValue80];
                              int[][][] recoveredValue111 = ((com.spire.presentation.packages.sprrgd)(this)).spr_u2031_;
                              int[][] recoveredValue112 = recoveredValue111[recoveredValue77];
                              int[] recoveredValue113 = recoveredValue112[recoveredValue101];
                              int[][][] recoveredValue114 = ((com.spire.presentation.packages.sprrgd)(this)).spr_u2031_;
                              int[][] recoveredValue115 = recoveredValue114[recoveredValue77];
                              int recoveredValue116 = (recoveredValue80 + recoveredValue101);
                              int recoveredValue117 = recoveredValue101 + (1);
                              int[] recoveredValue118 = recoveredValue115[recoveredValue116];
                              com.spire.presentation.packages.sprdnd.spr_u2534__uFE3C_((int[])(recoveredValue110), (int[])(recoveredValue113), (int[])(recoveredValue118));
                              int recoveredValue119 = (int)(recoveredValue117);
                              int recoveredValue120 = (int)(recoveredValue117);
                              recoveredValue101 = recoveredValue119;
                              recoveredValue102 = recoveredValue120;
                              continue looprecoveredValue103;
                           }
                        }
                     }
                  }
               }
            } else {
               int[][][] recoveredValue121 = ((com.spire.presentation.packages.sprrgd)(this)).spr_u2031_;
               int[][] recoveredValue122 = recoveredValue121[0];
               int recoveredValue123 = (recoveredValue73 + recoveredValue73);
               int[] recoveredValue124 = recoveredValue122[recoveredValue123];
               int[][][] recoveredValue125 = ((com.spire.presentation.packages.sprrgd)(this)).spr_u2031_;
               int[][] recoveredValue126 = recoveredValue125[0];
               int[] recoveredValue127 = recoveredValue126[recoveredValue73];
               com.spire.presentation.packages.sprdnd.spr_u258E__uFE3B_((int[])(recoveredValue124), (int[])(recoveredValue127));
               int recoveredValue128 = (recoveredValue73 >> 1);
               int recoveredValue129 = recoveredValue128;
               int recoveredValue130 = (int)(recoveredValue129);
               int recoveredValue131 = (int)(recoveredValue128);
               recoveredValue73 = recoveredValue130;
               recoveredValue74 = recoveredValue131;
               continue looprecoveredValue75;
            }
         }
      }
   }
}
