package com.spire.presentation.packages;

public final class sprhcn {
   @sprtea
   public short[] spr_u2030_;
   private static final int spr_uFE3C_ = 19;
   @sprtea
   public static final int spr_u2023_ = 7;
   @sprtea
   public static final int spr_u2013_ = 256;
   private static int spr_uFEFF__u2014_ = 286;
   private static final int spr_u00AC_ = 30;
   private static final int spr_uFE3B_ = 256;
   @sprtea
   public static final int spr_u203B_ = 18;
   @sprtea
   public static final int spr_u00A7_ = 17;
   @sprtea
   public static int[] spr_u2046_;
   private static final int spr_u2122_ = 29;
   @sprtea
   public static int[] spr_u2021_;
   @sprtea
   public static final int spr_u2022_ = 16;
   @sprtea
   public int spr_u00AE_;
   private static int spr_u00A9_ = 2 * spr_uFEFF__u2014_ + 1;
   @sprtea
   public static int[] spr_u2019_;
   @sprtea
   public static int[] spr_u00B6_;
   @sprtea
   public static byte[] spr_u201C_;
   @sprtea
   public static final int spr_u2018_ = 16;
   @sprtea
   public static int[] spr_u2020_;
   @sprtea
   public sprlen spr_u2026_;
   private static final int spr_u203C_ = 15;
   private static byte[] spr_u201D_;
   @sprtea
   public static byte[] spr_u2031_;

      public static int spr_u2551__u2505_(int arg0, int arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(arg0);
      int recoveredValue2 = (int)(arg1);
      int recoveredValue3 = (int)(recoveredValue0);
      looprecoveredValue4: while (true) {
         int recoveredValue5 = (recoveredValue1 & 1);
         int recoveredValue6 = (recoveredValue3 | recoveredValue5);
         int recoveredValue7 = recoveredValue6;
         int recoveredValue8 = com.spire.presentation.packages.sprwxm.spr_u322F__u20E0__u2505_((int)(recoveredValue1), (int)(1));
         int recoveredValue9 = recoveredValue8;
         int recoveredValue10 = recoveredValue2 + (-1);
         int recoveredValue11 = (recoveredValue7 << 1);
         int recoveredValue12 = recoveredValue11;
         if (recoveredValue10 > 0) {
            int recoveredValue13 = (int)(recoveredValue9);
            int recoveredValue14 = (int)(recoveredValue10);
            int recoveredValue15 = (int)(recoveredValue12);
            recoveredValue1 = recoveredValue13;
            recoveredValue2 = recoveredValue14;
            recoveredValue3 = recoveredValue15;
            continue looprecoveredValue4;
         } else {
            int recoveredValue16 = com.spire.presentation.packages.sprwxm.spr_u322F__u20E0__u2505_((int)(recoveredValue12), (int)(1));
            return (int)(recoveredValue16);
         }
      }
   }


      public static int spr_u2476__u2505_(int arg0) {
      if (!(arg0 >= 256)) {
         byte[] recoveredValue0 = com.spire.presentation.packages.sprhcn.spr_u201D_;
         byte recoveredValue1 = recoveredValue0[arg0];
         return (int)(recoveredValue1);
      }
      byte[] recoveredValue2 = com.spire.presentation.packages.sprhcn.spr_u201D_;
      int recoveredValue3 = com.spire.presentation.packages.sprwxm.spr_u322F__u20E0__u2505_((int)(arg0), (int)(7));
      int recoveredValue4 = (256 + recoveredValue3);
      byte recoveredValue5 = recoveredValue2[recoveredValue4];
      return (int)(recoveredValue5);
   }


      public void spr_u2592__u2505_(com.spire.presentation.packages.sprexm arg0) {
      short[] recoveredValue0 = ((com.spire.presentation.packages.sprhcn)(this)).spr_u2030_;
      short[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprlen recoveredValue2 = ((com.spire.presentation.packages.sprhcn)(this)).spr_u2026_;
      short[] recoveredValue3 = ((com.spire.presentation.packages.sprlen)(recoveredValue2)).spr_u2046_;
      short[] recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprlen recoveredValue5 = ((com.spire.presentation.packages.sprhcn)(this)).spr_u2026_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprlen)(recoveredValue5)).spr_u2031_;
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = -1;
      ((com.spire.presentation.packages.sprexm)(arg0)).spr_u2529_ = 0;
      int recoveredValue9 = com.spire.presentation.packages.sprhcn.spr_u00A9_;
      ((com.spire.presentation.packages.sprexm)(arg0)).spr_u222B_ = recoveredValue9;
      int recoveredValue10 = 0;
      int recoveredValue11 = (int)(recoveredValue10);
      int recoveredValue12 = (int)(recoveredValue8);
      int recoveredValue13 = (int)(0);
      looprecoveredValue14: while (true) {
         if (recoveredValue13 >= recoveredValue7) {
            int recoveredValue15 = (int)(recoveredValue12);
            looprecoveredValue16: while (true) {
               int recoveredValue17 = (int)(recoveredValue15);
               com.spire.presentation.packages.sprexm recoveredValue18 = (com.spire.presentation.packages.sprexm)(arg0);
               looprecoveredValue19: while (true) {
                  int recoveredValue20 = ((com.spire.presentation.packages.sprexm)(recoveredValue18)).spr_u2529_;
                  if (recoveredValue20 >= 2) {
                     ((com.spire.presentation.packages.sprhcn)(this)).spr_u00AE_ = recoveredValue17;
                     int recoveredValue21 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u2529_;
                     int recoveredValue22 = (recoveredValue21 / 2);
                     int recoveredValue23 = recoveredValue22;
                     int recoveredValue24 = (int)(recoveredValue23);
                     int recoveredValue25 = (int)(recoveredValue22);
                     looprecoveredValue26: while (true) {
                        if (recoveredValue25 < 1) {
                           int recoveredValue27 = recoveredValue7;
                           int recoveredValue28 = (int)(recoveredValue24);
                           int recoveredValue29 = (int)(recoveredValue27);
                           looprecoveredValue30: while (true) {
                              int[] recoveredValue31 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u246B_;
                              int recoveredValue32 = recoveredValue31[1];
                              int recoveredValue33 = recoveredValue32;
                              int[] recoveredValue34 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u246B_;
                              int[] recoveredValue35 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u246B_;
                              int recoveredValue36 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u2529_;
                              int recoveredValue37 = (recoveredValue36 - 1);
                              ((com.spire.presentation.packages.sprexm)(arg0)).spr_u2529_ = recoveredValue37;
                              int recoveredValue38 = recoveredValue35[recoveredValue36];
                              recoveredValue34[1] = recoveredValue38;
                              ((com.spire.presentation.packages.sprexm)(arg0)).spr_u250D__u2505_((short[])(recoveredValue1), (int)(1));
                              int[] recoveredValue39 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u246B_;
                              int recoveredValue40 = recoveredValue39[1];
                              int recoveredValue41 = recoveredValue40;
                              int[] recoveredValue42 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u246B_;
                              int recoveredValue43 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u222B_;
                              int recoveredValue44 = (recoveredValue43 - 1);
                              ((com.spire.presentation.packages.sprexm)(arg0)).spr_u222B_ = recoveredValue44;
                              recoveredValue42[recoveredValue44] = recoveredValue33;
                              int[] recoveredValue45 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u246B_;
                              int recoveredValue46 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u222B_;
                              int recoveredValue47 = (recoveredValue46 - 1);
                              ((com.spire.presentation.packages.sprexm)(arg0)).spr_u222B_ = recoveredValue47;
                              recoveredValue45[recoveredValue47] = recoveredValue41;
                              int recoveredValue48 = (recoveredValue29 * 2);
                              int recoveredValue49 = (recoveredValue33 * 2);
                              short recoveredValue50 = recoveredValue1[recoveredValue49];
                              int recoveredValue51 = (recoveredValue41 * 2);
                              short recoveredValue52 = recoveredValue1[recoveredValue51];
                              int recoveredValue53 = (recoveredValue50 + recoveredValue52);
                              short recoveredValue54 = (short)(recoveredValue53);
                              recoveredValue1[recoveredValue48] = recoveredValue54;
                              byte[] recoveredValue55 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_uFE3B_;
                              byte[] recoveredValue56 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_uFE3B_;
                              byte recoveredValue57 = recoveredValue56[recoveredValue33];
                              byte[] recoveredValue58 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_uFE3B_;
                              byte recoveredValue59 = recoveredValue58[recoveredValue41];
                              byte recoveredValue60 = com.spire.presentation.packages.sprrgga.spr_u2449__u203B__uFEFF__u2014_((byte)(recoveredValue57), (byte)(recoveredValue59));
                              int recoveredValue61 = (recoveredValue60 & 255);
                              int recoveredValue62 = (recoveredValue61 + 1);
                              byte recoveredValue63 = (byte)(recoveredValue62);
                              recoveredValue55[recoveredValue29] = recoveredValue63;
                              int recoveredValue64 = (recoveredValue33 * 2);
                              int recoveredValue65 = (recoveredValue64 + 1);
                              int recoveredValue66 = (recoveredValue41 * 2);
                              int recoveredValue67 = (recoveredValue66 + 1);
                              short recoveredValue68 = (short)(recoveredValue29);
                              recoveredValue1[recoveredValue67] = recoveredValue68;
                              recoveredValue1[recoveredValue65] = recoveredValue68;
                              int[] recoveredValue69 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u246B_;
                              recoveredValue69[1] = recoveredValue29;
                              ((com.spire.presentation.packages.sprexm)(arg0)).spr_u250D__u2505_((short[])(recoveredValue1), (int)(1));
                              int recoveredValue70 = recoveredValue29 + (1);
                              int recoveredValue71 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u2529_;
                              if (recoveredValue71 >= 2) {
                                 int recoveredValue72 = (int)(recoveredValue33);
                                 int recoveredValue73 = (int)(recoveredValue70);
                                 recoveredValue28 = recoveredValue72;
                                 recoveredValue29 = recoveredValue73;
                                 continue looprecoveredValue30;
                              } else {
                                 int[] recoveredValue74 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u246B_;
                                 int recoveredValue75 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u222B_;
                                 int recoveredValue76 = (recoveredValue75 - 1);
                                 ((com.spire.presentation.packages.sprexm)(arg0)).spr_u222B_ = recoveredValue76;
                                 int[] recoveredValue77 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u246B_;
                                 int recoveredValue78 = recoveredValue77[1];
                                 recoveredValue74[recoveredValue76] = recoveredValue78;
                                 ((com.spire.presentation.packages.sprhcn)(this)).spr_u2158__u2504_((com.spire.presentation.packages.sprexm)(arg0));
                                 short[] recoveredValue79 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u2447_;
                                 com.spire.presentation.packages.sprhcn.spr_u258B__u2505_((short[])(recoveredValue1), (int)(recoveredValue17), (short[])(recoveredValue79));
                                 return;
                              }
                           }
                        } else {
                           int recoveredValue80 = recoveredValue24 + (-1);
                           ((com.spire.presentation.packages.sprexm)(arg0)).spr_u250D__u2505_((short[])(recoveredValue1), (int)(recoveredValue24));
                           int recoveredValue81 = (int)(recoveredValue80);
                           int recoveredValue82 = (int)(recoveredValue80);
                           recoveredValue24 = recoveredValue81;
                           recoveredValue25 = recoveredValue82;
                           continue looprecoveredValue26;
                        }
                     }
                  } else {
                     int[] recoveredValue83 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u246B_;
                     int recoveredValue84 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u2529_;
                     int recoveredValue85 = (recoveredValue84 + 1);
                     ((com.spire.presentation.packages.sprexm)(arg0)).spr_u2529_ = recoveredValue85;
                     int recoveredValue90;
                     int recoveredValue91;
                     joinrecoveredValue86: {
               if (recoveredValue17 >= 2) {
                        recoveredValue90 = (int)(recoveredValue17);
               recoveredValue91 = (int)(0);
                        break joinrecoveredValue86;
                     } else {
                        int recoveredValue88 = recoveredValue17 + (1);
                        recoveredValue90 = (int)(recoveredValue88);
               recoveredValue91 = (int)(recoveredValue88);
                        break joinrecoveredValue86;
                     }
                     }
                     recoveredValue83[recoveredValue85] = recoveredValue91;
                     int recoveredValue92 = recoveredValue91;
                     int recoveredValue93 = (recoveredValue92 * 2);
                     recoveredValue1[recoveredValue93] = (short)(1);
                     byte[] recoveredValue94 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_uFE3B_;
                     recoveredValue94[recoveredValue92] = (byte)(0);
                     int recoveredValue95 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u203B_;
                     int recoveredValue96 = (recoveredValue95 - 1);
                     ((com.spire.presentation.packages.sprexm)(arg0)).spr_u203B_ = recoveredValue96;
                     if (recoveredValue4 == null) {
                        int recoveredValue97 = (int)(recoveredValue90);
                        recoveredValue15 = recoveredValue97;
                        continue looprecoveredValue16;
                     } else {
                        int recoveredValue98 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u2440_;
                        int recoveredValue99 = (recoveredValue92 * 2);
                        int recoveredValue100 = (recoveredValue99 + 1);
                        short recoveredValue101 = recoveredValue4[recoveredValue100];
                        int recoveredValue102 = (recoveredValue98 - recoveredValue101);
                        ((com.spire.presentation.packages.sprexm)(arg0)).spr_u2440_ = recoveredValue102;
                        int recoveredValue103 = (int)(recoveredValue90);
                        com.spire.presentation.packages.sprexm recoveredValue104 = (com.spire.presentation.packages.sprexm)(arg0);
                        recoveredValue17 = recoveredValue103;
                        recoveredValue18 = recoveredValue104;
                        continue looprecoveredValue19;
                     }
                  }
               }
            }
         } else {
            int recoveredValue105 = (recoveredValue11 * 2);
            short recoveredValue106 = recoveredValue1[recoveredValue105];
            int recoveredValue117;
            joinrecoveredValue107: {
      if (recoveredValue106 == 0) {
               int recoveredValue108 = (recoveredValue11 * 2);
               int recoveredValue109 = (recoveredValue108 + 1);
               recoveredValue1[recoveredValue109] = (short)(0);
               recoveredValue117 = (int)(recoveredValue12);
               break joinrecoveredValue107;
            } else {
               int[] recoveredValue111 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u246B_;
               int recoveredValue112 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u2529_;
               int recoveredValue113 = (recoveredValue112 + 1);
               ((com.spire.presentation.packages.sprexm)(arg0)).spr_u2529_ = recoveredValue113;
               int recoveredValue114 = recoveredValue11;
               recoveredValue111[recoveredValue113] = recoveredValue11;
               byte[] recoveredValue115 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_uFE3B_;
               recoveredValue115[recoveredValue11] = (byte)(0);
               recoveredValue117 = (int)(recoveredValue114);
               break joinrecoveredValue107;
            }
            }
            int recoveredValue118 = recoveredValue11 + (1);
            int recoveredValue119 = (int)(recoveredValue118);
            int recoveredValue120 = (int)(recoveredValue117);
            int recoveredValue121 = (int)(recoveredValue118);
            recoveredValue11 = recoveredValue119;
            recoveredValue12 = recoveredValue120;
            recoveredValue13 = recoveredValue121;
            continue looprecoveredValue14;
         }
      }
   }


   static {
      int[] aint1 = new int[29];
      boolean flag = true;
      aint1[0] = 0;
      aint1[1] = 0;
      aint1[2] = 0;
      aint1[3] = 0;
      aint1[4] = 0;
      aint1[5] = 0;
      aint1[6] = 0;
      aint1[7] = 0;
      aint1[8] = 1;
      aint1[9] = 1;
      aint1[10] = 1;
      aint1[11] = 1;
      aint1[12] = 2;
      aint1[13] = 2;
      aint1[14] = 2;
      aint1[15] = 2;
      aint1[16] = 3;
      aint1[17] = 3;
      aint1[18] = 3;
      aint1[19] = 3;
      aint1[20] = 4;
      aint1[21] = 4;
      aint1[22] = 4;
      aint1[23] = 4;
      aint1[24] = 5;
      aint1[25] = 5;
      aint1[26] = 5;
      aint1[27] = 5;
      aint1[28] = 0;
      spr_u00B6_ = aint1;
      aint1 = new int[30];
      flag = true;
      aint1[0] = 0;
      aint1[1] = 0;
      aint1[2] = 0;
      aint1[3] = 0;
      aint1[4] = 1;
      aint1[5] = 1;
      aint1[6] = 2;
      aint1[7] = 2;
      aint1[8] = 3;
      aint1[9] = 3;
      aint1[10] = 4;
      aint1[11] = 4;
      aint1[12] = 5;
      aint1[13] = 5;
      aint1[14] = 6;
      aint1[15] = 6;
      aint1[16] = 7;
      aint1[17] = 7;
      aint1[18] = 8;
      aint1[19] = 8;
      aint1[20] = 9;
      aint1[21] = 9;
      aint1[22] = 10;
      aint1[23] = 10;
      aint1[24] = 11;
      aint1[25] = 11;
      aint1[26] = 12;
      aint1[27] = 12;
      aint1[28] = 13;
      aint1[29] = 13;
      spr_u2021_ = aint1;
      aint1 = new int[19];
      flag = true;
      aint1[0] = 0;
      aint1[1] = 0;
      aint1[2] = 0;
      aint1[3] = 0;
      aint1[4] = 0;
      aint1[5] = 0;
      aint1[6] = 0;
      aint1[7] = 0;
      aint1[8] = 0;
      aint1[9] = 0;
      aint1[10] = 0;
      aint1[11] = 0;
      aint1[12] = 0;
      aint1[13] = 0;
      aint1[14] = 0;
      aint1[15] = 0;
      aint1[16] = 2;
      aint1[17] = 3;
      aint1[18] = 7;
      spr_u2020_ = aint1;
      byte[] aint = new byte[19];
      flag = true;
      aint[0] = 16;
      aint[1] = 17;
      aint[2] = 18;
      aint[3] = 0;
      aint[4] = 8;
      aint[5] = 7;
      aint[6] = 9;
      aint[7] = 6;
      aint[8] = 10;
      aint[9] = 5;
      aint[10] = 11;
      aint[11] = 4;
      aint[12] = 12;
      aint[13] = 3;
      aint[14] = 13;
      aint[15] = 2;
      aint[16] = 14;
      aint[17] = 1;
      aint[18] = 15;
      spr_u2031_ = (byte[])aint;
      aint = new byte[512];
      flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 4;
      aint[6] = 5;
      aint[7] = 5;
      aint[8] = 6;
      aint[9] = 6;
      aint[10] = 6;
      aint[11] = 6;
      aint[12] = 7;
      aint[13] = 7;
      aint[14] = 7;
      aint[15] = 7;
      aint[16] = 8;
      aint[17] = 8;
      aint[18] = 8;
      aint[19] = 8;
      aint[20] = 8;
      aint[21] = 8;
      aint[22] = 8;
      aint[23] = 8;
      aint[24] = 9;
      aint[25] = 9;
      aint[26] = 9;
      aint[27] = 9;
      aint[28] = 9;
      aint[29] = 9;
      aint[30] = 9;
      aint[31] = 9;
      aint[32] = 10;
      aint[33] = 10;
      aint[34] = 10;
      aint[35] = 10;
      aint[36] = 10;
      aint[37] = 10;
      aint[38] = 10;
      aint[39] = 10;
      aint[40] = 10;
      aint[41] = 10;
      aint[42] = 10;
      aint[43] = 10;
      aint[44] = 10;
      aint[45] = 10;
      aint[46] = 10;
      aint[47] = 10;
      aint[48] = 11;
      aint[49] = 11;
      aint[50] = 11;
      aint[51] = 11;
      aint[52] = 11;
      aint[53] = 11;
      aint[54] = 11;
      aint[55] = 11;
      aint[56] = 11;
      aint[57] = 11;
      aint[58] = 11;
      aint[59] = 11;
      aint[60] = 11;
      aint[61] = 11;
      aint[62] = 11;
      aint[63] = 11;
      aint[64] = 12;
      aint[65] = 12;
      aint[66] = 12;
      aint[67] = 12;
      aint[68] = 12;
      aint[69] = 12;
      aint[70] = 12;
      aint[71] = 12;
      aint[72] = 12;
      aint[73] = 12;
      aint[74] = 12;
      aint[75] = 12;
      aint[76] = 12;
      aint[77] = 12;
      aint[78] = 12;
      aint[79] = 12;
      aint[80] = 12;
      aint[81] = 12;
      aint[82] = 12;
      aint[83] = 12;
      aint[84] = 12;
      aint[85] = 12;
      aint[86] = 12;
      aint[87] = 12;
      aint[88] = 12;
      aint[89] = 12;
      aint[90] = 12;
      aint[91] = 12;
      aint[92] = 12;
      aint[93] = 12;
      aint[94] = 12;
      aint[95] = 12;
      aint[96] = 13;
      aint[97] = 13;
      aint[98] = 13;
      aint[99] = 13;
      aint[100] = 13;
      aint[101] = 13;
      aint[102] = 13;
      aint[103] = 13;
      aint[104] = 13;
      aint[105] = 13;
      aint[106] = 13;
      aint[107] = 13;
      aint[108] = 13;
      aint[109] = 13;
      aint[110] = 13;
      aint[111] = 13;
      aint[112] = 13;
      aint[113] = 13;
      aint[114] = 13;
      aint[115] = 13;
      aint[116] = 13;
      aint[117] = 13;
      aint[118] = 13;
      aint[119] = 13;
      aint[120] = 13;
      aint[121] = 13;
      aint[122] = 13;
      aint[123] = 13;
      aint[124] = 13;
      aint[125] = 13;
      aint[126] = 13;
      aint[127] = 13;
      aint[128] = 14;
      aint[129] = 14;
      aint[130] = 14;
      aint[131] = 14;
      aint[132] = 14;
      aint[133] = 14;
      aint[134] = 14;
      aint[135] = 14;
      aint[136] = 14;
      aint[137] = 14;
      aint[138] = 14;
      aint[139] = 14;
      aint[140] = 14;
      aint[141] = 14;
      aint[142] = 14;
      aint[143] = 14;
      aint[144] = 14;
      aint[145] = 14;
      aint[146] = 14;
      aint[147] = 14;
      aint[148] = 14;
      aint[149] = 14;
      aint[150] = 14;
      aint[151] = 14;
      aint[152] = 14;
      aint[153] = 14;
      aint[154] = 14;
      aint[155] = 14;
      aint[156] = 14;
      aint[157] = 14;
      aint[158] = 14;
      aint[159] = 14;
      aint[160] = 14;
      aint[161] = 14;
      aint[162] = 14;
      aint[163] = 14;
      aint[164] = 14;
      aint[165] = 14;
      aint[166] = 14;
      aint[167] = 14;
      aint[168] = 14;
      aint[169] = 14;
      aint[170] = 14;
      aint[171] = 14;
      aint[172] = 14;
      aint[173] = 14;
      aint[174] = 14;
      aint[175] = 14;
      aint[176] = 14;
      aint[177] = 14;
      aint[178] = 14;
      aint[179] = 14;
      aint[180] = 14;
      aint[181] = 14;
      aint[182] = 14;
      aint[183] = 14;
      aint[184] = 14;
      aint[185] = 14;
      aint[186] = 14;
      aint[187] = 14;
      aint[188] = 14;
      aint[189] = 14;
      aint[190] = 14;
      aint[191] = 14;
      aint[192] = 15;
      aint[193] = 15;
      aint[194] = 15;
      aint[195] = 15;
      aint[196] = 15;
      aint[197] = 15;
      aint[198] = 15;
      aint[199] = 15;
      aint[200] = 15;
      aint[201] = 15;
      aint[202] = 15;
      aint[203] = 15;
      aint[204] = 15;
      aint[205] = 15;
      aint[206] = 15;
      aint[207] = 15;
      aint[208] = 15;
      aint[209] = 15;
      aint[210] = 15;
      aint[211] = 15;
      aint[212] = 15;
      aint[213] = 15;
      aint[214] = 15;
      aint[215] = 15;
      aint[216] = 15;
      aint[217] = 15;
      aint[218] = 15;
      aint[219] = 15;
      aint[220] = 15;
      aint[221] = 15;
      aint[222] = 15;
      aint[223] = 15;
      aint[224] = 15;
      aint[225] = 15;
      aint[226] = 15;
      aint[227] = 15;
      aint[228] = 15;
      aint[229] = 15;
      aint[230] = 15;
      aint[231] = 15;
      aint[232] = 15;
      aint[233] = 15;
      aint[234] = 15;
      aint[235] = 15;
      aint[236] = 15;
      aint[237] = 15;
      aint[238] = 15;
      aint[239] = 15;
      aint[240] = 15;
      aint[241] = 15;
      aint[242] = 15;
      aint[243] = 15;
      aint[244] = 15;
      aint[245] = 15;
      aint[246] = 15;
      aint[247] = 15;
      aint[248] = 15;
      aint[249] = 15;
      aint[250] = 15;
      aint[251] = 15;
      aint[252] = 15;
      aint[253] = 15;
      aint[254] = 15;
      aint[255] = 15;
      aint[256] = 0;
      aint[257] = 0;
      aint[258] = 16;
      aint[259] = 17;
      aint[260] = 18;
      aint[261] = 18;
      aint[262] = 19;
      aint[263] = 19;
      aint[264] = 20;
      aint[265] = 20;
      aint[266] = 20;
      aint[267] = 20;
      aint[268] = 21;
      aint[269] = 21;
      aint[270] = 21;
      aint[271] = 21;
      aint[272] = 22;
      aint[273] = 22;
      aint[274] = 22;
      aint[275] = 22;
      aint[276] = 22;
      aint[277] = 22;
      aint[278] = 22;
      aint[279] = 22;
      aint[280] = 23;
      aint[281] = 23;
      aint[282] = 23;
      aint[283] = 23;
      aint[284] = 23;
      aint[285] = 23;
      aint[286] = 23;
      aint[287] = 23;
      aint[288] = 24;
      aint[289] = 24;
      aint[290] = 24;
      aint[291] = 24;
      aint[292] = 24;
      aint[293] = 24;
      aint[294] = 24;
      aint[295] = 24;
      aint[296] = 24;
      aint[297] = 24;
      aint[298] = 24;
      aint[299] = 24;
      aint[300] = 24;
      aint[301] = 24;
      aint[302] = 24;
      aint[303] = 24;
      aint[304] = 25;
      aint[305] = 25;
      aint[306] = 25;
      aint[307] = 25;
      aint[308] = 25;
      aint[309] = 25;
      aint[310] = 25;
      aint[311] = 25;
      aint[312] = 25;
      aint[313] = 25;
      aint[314] = 25;
      aint[315] = 25;
      aint[316] = 25;
      aint[317] = 25;
      aint[318] = 25;
      aint[319] = 25;
      aint[320] = 26;
      aint[321] = 26;
      aint[322] = 26;
      aint[323] = 26;
      aint[324] = 26;
      aint[325] = 26;
      aint[326] = 26;
      aint[327] = 26;
      aint[328] = 26;
      aint[329] = 26;
      aint[330] = 26;
      aint[331] = 26;
      aint[332] = 26;
      aint[333] = 26;
      aint[334] = 26;
      aint[335] = 26;
      aint[336] = 26;
      aint[337] = 26;
      aint[338] = 26;
      aint[339] = 26;
      aint[340] = 26;
      aint[341] = 26;
      aint[342] = 26;
      aint[343] = 26;
      aint[344] = 26;
      aint[345] = 26;
      aint[346] = 26;
      aint[347] = 26;
      aint[348] = 26;
      aint[349] = 26;
      aint[350] = 26;
      aint[351] = 26;
      aint[352] = 27;
      aint[353] = 27;
      aint[354] = 27;
      aint[355] = 27;
      aint[356] = 27;
      aint[357] = 27;
      aint[358] = 27;
      aint[359] = 27;
      aint[360] = 27;
      aint[361] = 27;
      aint[362] = 27;
      aint[363] = 27;
      aint[364] = 27;
      aint[365] = 27;
      aint[366] = 27;
      aint[367] = 27;
      aint[368] = 27;
      aint[369] = 27;
      aint[370] = 27;
      aint[371] = 27;
      aint[372] = 27;
      aint[373] = 27;
      aint[374] = 27;
      aint[375] = 27;
      aint[376] = 27;
      aint[377] = 27;
      aint[378] = 27;
      aint[379] = 27;
      aint[380] = 27;
      aint[381] = 27;
      aint[382] = 27;
      aint[383] = 27;
      aint[384] = 28;
      aint[385] = 28;
      aint[386] = 28;
      aint[387] = 28;
      aint[388] = 28;
      aint[389] = 28;
      aint[390] = 28;
      aint[391] = 28;
      aint[392] = 28;
      aint[393] = 28;
      aint[394] = 28;
      aint[395] = 28;
      aint[396] = 28;
      aint[397] = 28;
      aint[398] = 28;
      aint[399] = 28;
      aint[400] = 28;
      aint[401] = 28;
      aint[402] = 28;
      aint[403] = 28;
      aint[404] = 28;
      aint[405] = 28;
      aint[406] = 28;
      aint[407] = 28;
      aint[408] = 28;
      aint[409] = 28;
      aint[410] = 28;
      aint[411] = 28;
      aint[412] = 28;
      aint[413] = 28;
      aint[414] = 28;
      aint[415] = 28;
      aint[416] = 28;
      aint[417] = 28;
      aint[418] = 28;
      aint[419] = 28;
      aint[420] = 28;
      aint[421] = 28;
      aint[422] = 28;
      aint[423] = 28;
      aint[424] = 28;
      aint[425] = 28;
      aint[426] = 28;
      aint[427] = 28;
      aint[428] = 28;
      aint[429] = 28;
      aint[430] = 28;
      aint[431] = 28;
      aint[432] = 28;
      aint[433] = 28;
      aint[434] = 28;
      aint[435] = 28;
      aint[436] = 28;
      aint[437] = 28;
      aint[438] = 28;
      aint[439] = 28;
      aint[440] = 28;
      aint[441] = 28;
      aint[442] = 28;
      aint[443] = 28;
      aint[444] = 28;
      aint[445] = 28;
      aint[446] = 28;
      aint[447] = 28;
      aint[448] = 29;
      aint[449] = 29;
      aint[450] = 29;
      aint[451] = 29;
      aint[452] = 29;
      aint[453] = 29;
      aint[454] = 29;
      aint[455] = 29;
      aint[456] = 29;
      aint[457] = 29;
      aint[458] = 29;
      aint[459] = 29;
      aint[460] = 29;
      aint[461] = 29;
      aint[462] = 29;
      aint[463] = 29;
      aint[464] = 29;
      aint[465] = 29;
      aint[466] = 29;
      aint[467] = 29;
      aint[468] = 29;
      aint[469] = 29;
      aint[470] = 29;
      aint[471] = 29;
      aint[472] = 29;
      aint[473] = 29;
      aint[474] = 29;
      aint[475] = 29;
      aint[476] = 29;
      aint[477] = 29;
      aint[478] = 29;
      aint[479] = 29;
      aint[480] = 29;
      aint[481] = 29;
      aint[482] = 29;
      aint[483] = 29;
      aint[484] = 29;
      aint[485] = 29;
      aint[486] = 29;
      aint[487] = 29;
      aint[488] = 29;
      aint[489] = 29;
      aint[490] = 29;
      aint[491] = 29;
      aint[492] = 29;
      aint[493] = 29;
      aint[494] = 29;
      aint[495] = 29;
      aint[496] = 29;
      aint[497] = 29;
      aint[498] = 29;
      aint[499] = 29;
      aint[500] = 29;
      aint[501] = 29;
      aint[502] = 29;
      aint[503] = 29;
      aint[504] = 29;
      aint[505] = 29;
      aint[506] = 29;
      aint[507] = 29;
      aint[508] = 29;
      aint[509] = 29;
      aint[510] = 29;
      aint[511] = 29;
      spr_u201D_ = aint;
      aint = new byte[256];
      flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = 6;
      aint[7] = 7;
      aint[8] = 8;
      aint[9] = 8;
      aint[10] = 9;
      aint[11] = 9;
      aint[12] = 10;
      aint[13] = 10;
      aint[14] = 11;
      aint[15] = 11;
      aint[16] = 12;
      aint[17] = 12;
      aint[18] = 12;
      aint[19] = 12;
      aint[20] = 13;
      aint[21] = 13;
      aint[22] = 13;
      aint[23] = 13;
      aint[24] = 14;
      aint[25] = 14;
      aint[26] = 14;
      aint[27] = 14;
      aint[28] = 15;
      aint[29] = 15;
      aint[30] = 15;
      aint[31] = 15;
      aint[32] = 16;
      aint[33] = 16;
      aint[34] = 16;
      aint[35] = 16;
      aint[36] = 16;
      aint[37] = 16;
      aint[38] = 16;
      aint[39] = 16;
      aint[40] = 17;
      aint[41] = 17;
      aint[42] = 17;
      aint[43] = 17;
      aint[44] = 17;
      aint[45] = 17;
      aint[46] = 17;
      aint[47] = 17;
      aint[48] = 18;
      aint[49] = 18;
      aint[50] = 18;
      aint[51] = 18;
      aint[52] = 18;
      aint[53] = 18;
      aint[54] = 18;
      aint[55] = 18;
      aint[56] = 19;
      aint[57] = 19;
      aint[58] = 19;
      aint[59] = 19;
      aint[60] = 19;
      aint[61] = 19;
      aint[62] = 19;
      aint[63] = 19;
      aint[64] = 20;
      aint[65] = 20;
      aint[66] = 20;
      aint[67] = 20;
      aint[68] = 20;
      aint[69] = 20;
      aint[70] = 20;
      aint[71] = 20;
      aint[72] = 20;
      aint[73] = 20;
      aint[74] = 20;
      aint[75] = 20;
      aint[76] = 20;
      aint[77] = 20;
      aint[78] = 20;
      aint[79] = 20;
      aint[80] = 21;
      aint[81] = 21;
      aint[82] = 21;
      aint[83] = 21;
      aint[84] = 21;
      aint[85] = 21;
      aint[86] = 21;
      aint[87] = 21;
      aint[88] = 21;
      aint[89] = 21;
      aint[90] = 21;
      aint[91] = 21;
      aint[92] = 21;
      aint[93] = 21;
      aint[94] = 21;
      aint[95] = 21;
      aint[96] = 22;
      aint[97] = 22;
      aint[98] = 22;
      aint[99] = 22;
      aint[100] = 22;
      aint[101] = 22;
      aint[102] = 22;
      aint[103] = 22;
      aint[104] = 22;
      aint[105] = 22;
      aint[106] = 22;
      aint[107] = 22;
      aint[108] = 22;
      aint[109] = 22;
      aint[110] = 22;
      aint[111] = 22;
      aint[112] = 23;
      aint[113] = 23;
      aint[114] = 23;
      aint[115] = 23;
      aint[116] = 23;
      aint[117] = 23;
      aint[118] = 23;
      aint[119] = 23;
      aint[120] = 23;
      aint[121] = 23;
      aint[122] = 23;
      aint[123] = 23;
      aint[124] = 23;
      aint[125] = 23;
      aint[126] = 23;
      aint[127] = 23;
      aint[128] = 24;
      aint[129] = 24;
      aint[130] = 24;
      aint[131] = 24;
      aint[132] = 24;
      aint[133] = 24;
      aint[134] = 24;
      aint[135] = 24;
      aint[136] = 24;
      aint[137] = 24;
      aint[138] = 24;
      aint[139] = 24;
      aint[140] = 24;
      aint[141] = 24;
      aint[142] = 24;
      aint[143] = 24;
      aint[144] = 24;
      aint[145] = 24;
      aint[146] = 24;
      aint[147] = 24;
      aint[148] = 24;
      aint[149] = 24;
      aint[150] = 24;
      aint[151] = 24;
      aint[152] = 24;
      aint[153] = 24;
      aint[154] = 24;
      aint[155] = 24;
      aint[156] = 24;
      aint[157] = 24;
      aint[158] = 24;
      aint[159] = 24;
      aint[160] = 25;
      aint[161] = 25;
      aint[162] = 25;
      aint[163] = 25;
      aint[164] = 25;
      aint[165] = 25;
      aint[166] = 25;
      aint[167] = 25;
      aint[168] = 25;
      aint[169] = 25;
      aint[170] = 25;
      aint[171] = 25;
      aint[172] = 25;
      aint[173] = 25;
      aint[174] = 25;
      aint[175] = 25;
      aint[176] = 25;
      aint[177] = 25;
      aint[178] = 25;
      aint[179] = 25;
      aint[180] = 25;
      aint[181] = 25;
      aint[182] = 25;
      aint[183] = 25;
      aint[184] = 25;
      aint[185] = 25;
      aint[186] = 25;
      aint[187] = 25;
      aint[188] = 25;
      aint[189] = 25;
      aint[190] = 25;
      aint[191] = 25;
      aint[192] = 26;
      aint[193] = 26;
      aint[194] = 26;
      aint[195] = 26;
      aint[196] = 26;
      aint[197] = 26;
      aint[198] = 26;
      aint[199] = 26;
      aint[200] = 26;
      aint[201] = 26;
      aint[202] = 26;
      aint[203] = 26;
      aint[204] = 26;
      aint[205] = 26;
      aint[206] = 26;
      aint[207] = 26;
      aint[208] = 26;
      aint[209] = 26;
      aint[210] = 26;
      aint[211] = 26;
      aint[212] = 26;
      aint[213] = 26;
      aint[214] = 26;
      aint[215] = 26;
      aint[216] = 26;
      aint[217] = 26;
      aint[218] = 26;
      aint[219] = 26;
      aint[220] = 26;
      aint[221] = 26;
      aint[222] = 26;
      aint[223] = 26;
      aint[224] = 27;
      aint[225] = 27;
      aint[226] = 27;
      aint[227] = 27;
      aint[228] = 27;
      aint[229] = 27;
      aint[230] = 27;
      aint[231] = 27;
      aint[232] = 27;
      aint[233] = 27;
      aint[234] = 27;
      aint[235] = 27;
      aint[236] = 27;
      aint[237] = 27;
      aint[238] = 27;
      aint[239] = 27;
      aint[240] = 27;
      aint[241] = 27;
      aint[242] = 27;
      aint[243] = 27;
      aint[244] = 27;
      aint[245] = 27;
      aint[246] = 27;
      aint[247] = 27;
      aint[248] = 27;
      aint[249] = 27;
      aint[250] = 27;
      aint[251] = 27;
      aint[252] = 27;
      aint[253] = 27;
      aint[254] = 27;
      aint[255] = 28;
      spr_u201C_ = aint;
      int[] aint__int_array_735_221 = new int[29];
      flag = true;
      aint__int_array_735_221[0] = 0;
      aint__int_array_735_221[1] = 1;
      aint__int_array_735_221[2] = 2;
      aint__int_array_735_221[3] = 3;
      aint__int_array_735_221[4] = 4;
      aint__int_array_735_221[5] = 5;
      aint__int_array_735_221[6] = 6;
      aint__int_array_735_221[7] = 7;
      aint__int_array_735_221[8] = 8;
      aint__int_array_735_221[9] = 10;
      aint__int_array_735_221[10] = 12;
      aint__int_array_735_221[11] = 14;
      aint__int_array_735_221[12] = 16;
      aint__int_array_735_221[13] = 20;
      aint__int_array_735_221[14] = 24;
      aint__int_array_735_221[15] = 28;
      aint__int_array_735_221[16] = 32;
      aint__int_array_735_221[17] = 40;
      aint__int_array_735_221[18] = 48;
      aint__int_array_735_221[19] = 56;
      aint__int_array_735_221[20] = 64;
      aint__int_array_735_221[21] = 80;
      aint__int_array_735_221[22] = 96;
      aint__int_array_735_221[23] = 112;
      aint__int_array_735_221[24] = 128;
      aint__int_array_735_221[25] = 160;
      aint__int_array_735_221[26] = 192;
      aint__int_array_735_221[27] = 224;
      aint__int_array_735_221[28] = 0;
      spr_u2019_ = aint__int_array_735_221;
      aint__int_array_735_221 = new int[30];
      flag = true;
      aint__int_array_735_221[0] = 0;
      aint__int_array_735_221[1] = 1;
      aint__int_array_735_221[2] = 2;
      aint__int_array_735_221[3] = 3;
      aint__int_array_735_221[4] = 4;
      aint__int_array_735_221[5] = 6;
      aint__int_array_735_221[6] = 8;
      aint__int_array_735_221[7] = 12;
      aint__int_array_735_221[8] = 16;
      aint__int_array_735_221[9] = 24;
      aint__int_array_735_221[10] = 32;
      aint__int_array_735_221[11] = 48;
      aint__int_array_735_221[12] = 64;
      aint__int_array_735_221[13] = 96;
      aint__int_array_735_221[14] = 128;
      aint__int_array_735_221[15] = 192;
      aint__int_array_735_221[16] = 256;
      aint__int_array_735_221[17] = 384;
      aint__int_array_735_221[18] = 512;
      aint__int_array_735_221[19] = 768;
      aint__int_array_735_221[20] = 1024;
      aint__int_array_735_221[21] = 1536;
      aint__int_array_735_221[22] = 2048;
      aint__int_array_735_221[23] = 3072;
      aint__int_array_735_221[24] = 4096;
      aint__int_array_735_221[25] = 6144;
      aint__int_array_735_221[26] = 8192;
      aint__int_array_735_221[27] = 12288;
      aint__int_array_735_221[28] = 16384;
      aint__int_array_735_221[29] = 24576;
      spr_u2046_ = aint__int_array_735_221;
   }

      public void spr_u2158__u2504_(com.spire.presentation.packages.sprexm arg0) {
      short[] recoveredValue0 = ((com.spire.presentation.packages.sprhcn)(this)).spr_u2030_;
      short[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprlen recoveredValue2 = ((com.spire.presentation.packages.sprhcn)(this)).spr_u2026_;
      short[] recoveredValue3 = ((com.spire.presentation.packages.sprlen)(recoveredValue2)).spr_u2046_;
      short[] recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprlen recoveredValue5 = ((com.spire.presentation.packages.sprhcn)(this)).spr_u2026_;
      int[] recoveredValue6 = ((com.spire.presentation.packages.sprlen)(recoveredValue5)).spr_u2020_;
      int[] recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprlen recoveredValue8 = ((com.spire.presentation.packages.sprhcn)(this)).spr_u2026_;
      int recoveredValue9 = ((com.spire.presentation.packages.sprlen)(recoveredValue8)).spr_u2021_;
      int recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprlen recoveredValue11 = ((com.spire.presentation.packages.sprhcn)(this)).spr_u2026_;
      int recoveredValue12 = ((com.spire.presentation.packages.sprlen)(recoveredValue11)).spr_u201C_;
      int recoveredValue13 = recoveredValue12;
      int recoveredValue14 = 0;
      int recoveredValue15 = 0;
      int recoveredValue16 = (int)(recoveredValue15);
      int recoveredValue17 = (int)(0);
      looprecoveredValue18: while (true) {
         if (recoveredValue17 > 15) {
            int[] recoveredValue19 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u246B_;
            int recoveredValue20 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u222B_;
            int recoveredValue21 = recoveredValue19[recoveredValue20];
            int recoveredValue22 = (recoveredValue21 * 2);
            int recoveredValue23 = (recoveredValue22 + 1);
            recoveredValue1[recoveredValue23] = (short)(0);
            int recoveredValue24 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u222B_;
            int recoveredValue25 = (recoveredValue24 + 1);
            int recoveredValue26 = recoveredValue25;
            int recoveredValue27 = (int)(recoveredValue26);
            int recoveredValue28 = (int)(recoveredValue16);
            int recoveredValue29 = (int)(recoveredValue14);
            int recoveredValue30 = (int)(recoveredValue25);
            looprecoveredValue31: while (true) {
               int recoveredValue32 = com.spire.presentation.packages.sprhcn.spr_u00A9_;
               if (recoveredValue30 >= recoveredValue32) {
                  if (!(recoveredValue29 != 0)) {
                     return;
                  }
                  int recoveredValue33 = (int)(recoveredValue28);
                  int recoveredValue34 = (int)(recoveredValue29);
                  looprecoveredValue35: while (true) {
                     int recoveredValue36 = (recoveredValue13 - 1);
                     int recoveredValue37 = recoveredValue36;
                     int recoveredValue38 = (int)(recoveredValue37);
                     com.spire.presentation.packages.sprexm recoveredValue39 = (com.spire.presentation.packages.sprexm)(arg0);
                     looprecoveredValue40: while (true) {
                        short[] recoveredValue41 = ((com.spire.presentation.packages.sprexm)(recoveredValue39)).spr_u2447_;
                        short recoveredValue42 = recoveredValue41[recoveredValue38];
                        if (recoveredValue42 != 0) {
                           short[] recoveredValue43 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u2447_;
                           short recoveredValue44 = recoveredValue43[recoveredValue38];
                           int recoveredValue45 = (recoveredValue44 - 1);
                           short recoveredValue46 = (short)(recoveredValue45);
                           recoveredValue43[recoveredValue38] = recoveredValue46;
                           short[] recoveredValue47 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u2447_;
                           int recoveredValue48 = (recoveredValue38 + 1);
                           short[] recoveredValue49 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u2447_;
                           int recoveredValue50 = (recoveredValue38 + 1);
                           short recoveredValue51 = recoveredValue49[recoveredValue50];
                           int recoveredValue52 = (recoveredValue51 + 2);
                           short recoveredValue53 = (short)(recoveredValue52);
                           recoveredValue47[recoveredValue48] = recoveredValue53;
                           short[] recoveredValue54 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u2447_;
                           short recoveredValue55 = recoveredValue54[recoveredValue13];
                           int recoveredValue56 = (recoveredValue55 - 1);
                           short recoveredValue57 = (short)(recoveredValue56);
                           int recoveredValue58 = recoveredValue34 + (-2);
                           recoveredValue54[recoveredValue13] = recoveredValue57;
                           if (recoveredValue58 > 0) {
                              int recoveredValue59 = (int)(recoveredValue38);
                              int recoveredValue60 = (int)(recoveredValue58);
                              recoveredValue33 = recoveredValue59;
                              recoveredValue34 = recoveredValue60;
                              continue looprecoveredValue35;
                           } else {
                              int recoveredValue61 = recoveredValue13;
                              int recoveredValue62 = (int)(recoveredValue27);
                              int recoveredValue63 = (int)(recoveredValue61);
                              int recoveredValue64 = (int)(recoveredValue13);
                              looprecoveredValue65: while (true) {
                                 if (recoveredValue64 == 0) {
                                    return;
                                 } else {
                                    short[] recoveredValue66 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u2447_;
                                    short recoveredValue67 = recoveredValue66[recoveredValue63];
                                    short recoveredValue68 = recoveredValue67;
                                    int recoveredValue69 = (int)(recoveredValue62);
                                    int recoveredValue70 = (int)(recoveredValue68);
                                    int recoveredValue71 = (int)(recoveredValue67);
                                    looprecoveredValue72: while (true) {
                                       if (recoveredValue71 == 0) {
                                          int recoveredValue73 = recoveredValue63 + (-1);
                                          int recoveredValue74 = (int)(recoveredValue69);
                                          int recoveredValue75 = (int)(recoveredValue73);
                                          int recoveredValue76 = (int)(recoveredValue73);
                                          recoveredValue62 = recoveredValue74;
                                          recoveredValue63 = recoveredValue75;
                                          recoveredValue64 = recoveredValue76;
                                          continue looprecoveredValue65;
                                       } else {
                                          int recoveredValue77 = recoveredValue69 + (-1);
                                          int[] recoveredValue78 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u246B_;
                                          int recoveredValue79 = recoveredValue78[recoveredValue77];
                                          int recoveredValue80 = recoveredValue79;
                                          int recoveredValue81 = ((com.spire.presentation.packages.sprhcn)(this)).spr_u00AE_;
                                          if (recoveredValue79 <= recoveredValue81) {
                                             int recoveredValue82 = (recoveredValue80 * 2);
                                             int recoveredValue83 = (recoveredValue82 + 1);
                                             short recoveredValue84 = recoveredValue1[recoveredValue83];
                                             joinrecoveredValue85: {
                                       if (recoveredValue84 == recoveredValue63) {
                                                
                                                break joinrecoveredValue85;
                                             } else {
                                                int recoveredValue87 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u203B_;
                                                long recoveredValue88 = (long)(recoveredValue87);
                                                long recoveredValue89 = (long)(recoveredValue63);
                                                int recoveredValue90 = (recoveredValue80 * 2);
                                                int recoveredValue91 = (recoveredValue90 + 1);
                                                short recoveredValue92 = recoveredValue1[recoveredValue91];
                                                long recoveredValue93 = (long)(recoveredValue92);
                                                long recoveredValue94 = (recoveredValue89 - recoveredValue93);
                                                int recoveredValue95 = (recoveredValue80 * 2);
                                                short recoveredValue96 = recoveredValue1[recoveredValue95];
                                                long recoveredValue97 = (long)(recoveredValue96);
                                                long recoveredValue98 = (recoveredValue94 * recoveredValue97);
                                                long recoveredValue99 = (recoveredValue88 + recoveredValue98);
                                                int recoveredValue100 = (int)(recoveredValue99);
                                                ((com.spire.presentation.packages.sprexm)(arg0)).spr_u203B_ = recoveredValue100;
                                                int recoveredValue101 = (recoveredValue80 * 2);
                                                int recoveredValue102 = (recoveredValue101 + 1);
                                                short recoveredValue103 = (short)(recoveredValue63);
                                                recoveredValue1[recoveredValue102] = recoveredValue103;
                                                
                                                break joinrecoveredValue85;
                                             }
                                             }
                                             int recoveredValue105 = recoveredValue70 + (-1);
                                             int recoveredValue106 = (int)(recoveredValue77);
                                             int recoveredValue107 = (int)(recoveredValue105);
                                             int recoveredValue108 = (int)(recoveredValue105);
                                             recoveredValue69 = recoveredValue106;
                                             recoveredValue70 = recoveredValue107;
                                             recoveredValue71 = recoveredValue108;
                                             continue looprecoveredValue72;
                                          } else {
                                             int recoveredValue109 = (int)(recoveredValue77);
                                             int recoveredValue110 = (int)(recoveredValue70);
                                             int recoveredValue111 = (int)(recoveredValue70);
                                             recoveredValue69 = recoveredValue109;
                                             recoveredValue70 = recoveredValue110;
                                             recoveredValue71 = recoveredValue111;
                                             continue looprecoveredValue72;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           int recoveredValue112 = recoveredValue38 + (-1);
                           int recoveredValue113 = (int)(recoveredValue112);
                           com.spire.presentation.packages.sprexm recoveredValue114 = (com.spire.presentation.packages.sprexm)(arg0);
                           recoveredValue38 = recoveredValue113;
                           recoveredValue39 = recoveredValue114;
                           continue looprecoveredValue40;
                        }
                     }
                  }
               } else {
                  int[] recoveredValue115 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u246B_;
                  int recoveredValue116 = recoveredValue115[recoveredValue27];
                  int recoveredValue117 = recoveredValue116;
                  int recoveredValue118 = (recoveredValue117 * 2);
                  int recoveredValue119 = (recoveredValue118 + 1);
                  short recoveredValue120 = recoveredValue1[recoveredValue119];
                  int recoveredValue121 = (recoveredValue120 * 2);
                  int recoveredValue122 = (recoveredValue121 + 1);
                  short recoveredValue123 = recoveredValue1[recoveredValue122];
                  int recoveredValue124 = (recoveredValue123 + 1);
                  int recoveredValue125 = recoveredValue124;
                  int recoveredValue131;
                  int recoveredValue132;
                  joinrecoveredValue126: {
            if (recoveredValue124 <= recoveredValue13) {
                     recoveredValue131 = (int)(recoveredValue125);
            recoveredValue132 = (int)(recoveredValue29);
                     break joinrecoveredValue126;
                  } else {
                     int recoveredValue128 = recoveredValue29 + (1);
                     int recoveredValue129 = recoveredValue13;
                     recoveredValue131 = (int)(recoveredValue129);
            recoveredValue132 = (int)(recoveredValue128);
                     break joinrecoveredValue126;
                  }
                  }
                  int recoveredValue133 = (recoveredValue117 * 2);
                  int recoveredValue134 = (recoveredValue133 + 1);
                  short recoveredValue135 = (short)(recoveredValue131);
                  recoveredValue1[recoveredValue134] = recoveredValue135;
                  int recoveredValue136 = ((com.spire.presentation.packages.sprhcn)(this)).spr_u00AE_;
                  joinrecoveredValue137: {
            if (recoveredValue117 <= recoveredValue136) {
                     short[] recoveredValue138 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u2447_;
                     short recoveredValue139 = recoveredValue138[recoveredValue131];
                     int recoveredValue140 = (recoveredValue139 + 1);
                     short recoveredValue141 = (short)(recoveredValue140);
                     recoveredValue138[recoveredValue131] = recoveredValue141;
                     int recoveredValue142 = 0;
                     int recoveredValue149;
                     joinrecoveredValue143: {
               if (recoveredValue117 < recoveredValue10) {
                        recoveredValue149 = (int)(recoveredValue142);
                        break joinrecoveredValue143;
                     } else {
                        int recoveredValue145 = (recoveredValue117 - recoveredValue10);
                        int recoveredValue146 = recoveredValue7[recoveredValue145];
                        int recoveredValue147 = recoveredValue146;
                        recoveredValue149 = (int)(recoveredValue147);
                        break joinrecoveredValue143;
                     }
                     }
                     int recoveredValue150 = (recoveredValue117 * 2);
                     short recoveredValue151 = recoveredValue1[recoveredValue150];
                     short recoveredValue152 = recoveredValue151;
                     int recoveredValue153 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u203B_;
                     int recoveredValue154 = (recoveredValue131 + recoveredValue149);
                     int recoveredValue155 = (recoveredValue152 * recoveredValue154);
                     int recoveredValue156 = (recoveredValue153 + recoveredValue155);
                     ((com.spire.presentation.packages.sprexm)(arg0)).spr_u203B_ = recoveredValue156;
                     if (recoveredValue4 == null) {
                        
                        break joinrecoveredValue137;
                     } else {
                        int recoveredValue158 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u2440_;
                        int recoveredValue159 = (recoveredValue117 * 2);
                        int recoveredValue160 = (recoveredValue159 + 1);
                        short recoveredValue161 = recoveredValue4[recoveredValue160];
                        int recoveredValue162 = (recoveredValue161 + recoveredValue149);
                        int recoveredValue163 = (recoveredValue152 * recoveredValue162);
                        int recoveredValue164 = (recoveredValue158 + recoveredValue163);
                        ((com.spire.presentation.packages.sprexm)(arg0)).spr_u2440_ = recoveredValue164;
                        
                        break joinrecoveredValue137;
                     }
                  } else {
                     
                     break joinrecoveredValue137;
                  }
                  }
                  int recoveredValue167 = recoveredValue27 + (1);
                  int recoveredValue168 = (int)(recoveredValue167);
                  int recoveredValue169 = (int)(recoveredValue131);
                  int recoveredValue170 = (int)(recoveredValue132);
                  int recoveredValue171 = (int)(recoveredValue167);
                  recoveredValue27 = recoveredValue168;
                  recoveredValue28 = recoveredValue169;
                  recoveredValue29 = recoveredValue170;
                  recoveredValue30 = recoveredValue171;
                  continue looprecoveredValue31;
               }
            }
         } else {
            short[] recoveredValue172 = ((com.spire.presentation.packages.sprexm)(arg0)).spr_u2447_;
            int recoveredValue173 = recoveredValue16 + (1);
            recoveredValue172[recoveredValue16] = (short)(0);
            int recoveredValue174 = (int)(recoveredValue173);
            int recoveredValue175 = (int)(recoveredValue173);
            recoveredValue16 = recoveredValue174;
            recoveredValue17 = recoveredValue175;
            continue looprecoveredValue18;
         }
      }
   }


      public static void spr_u258B__u2505_(short[] arg0, int arg1, short[] arg2) {
      short[] recoveredValue0 = new short[16];
      short[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = 1;
      int recoveredValue4 = (int)(recoveredValue2);
      int recoveredValue5 = (int)(recoveredValue3);
      int recoveredValue6 = (int)(1);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 > 15) {
            int recoveredValue8 = 0;
            int recoveredValue9 = (int)(recoveredValue8);
            int recoveredValue10 = (int)(0);
            looprecoveredValue11: while (true) {
               if (recoveredValue10 > arg1) {
                  return;
               } else {
                  int recoveredValue12 = (recoveredValue9 * 2);
                  int recoveredValue13 = (recoveredValue12 + 1);
                  short recoveredValue14 = arg0[recoveredValue13];
                  short recoveredValue15 = recoveredValue14;
                  joinrecoveredValue16: {
            if (recoveredValue14 != 0) {
                     int recoveredValue17 = (recoveredValue9 * 2);
                     short recoveredValue18 = recoveredValue1[recoveredValue15];
                     int recoveredValue19 = (recoveredValue18 + 1);
                     short recoveredValue20 = (short)(recoveredValue19);
                     recoveredValue1[recoveredValue15] = recoveredValue20;
                     int recoveredValue21 = com.spire.presentation.packages.sprhcn.spr_u2551__u2505_((int)(recoveredValue18), (int)(recoveredValue15));
                     short recoveredValue22 = (short)(recoveredValue21);
                     arg0[recoveredValue17] = recoveredValue22;
                     
                     break joinrecoveredValue16;
                  } else {
                     
                     break joinrecoveredValue16;
                  }
                  }
                  int recoveredValue25 = recoveredValue9 + (1);
                  int recoveredValue26 = (int)(recoveredValue25);
                  int recoveredValue27 = (int)(recoveredValue25);
                  recoveredValue9 = recoveredValue26;
                  recoveredValue10 = recoveredValue27;
                  continue looprecoveredValue11;
               }
            }
         } else {
            int recoveredValue28 = (recoveredValue5 - 1);
            short recoveredValue29 = arg2[recoveredValue28];
            int recoveredValue30 = (recoveredValue4 + recoveredValue29);
            int recoveredValue31 = (recoveredValue30 << 1);
            short recoveredValue32 = (short)(recoveredValue31);
            short recoveredValue33 = recoveredValue32;
            int recoveredValue34 = recoveredValue5 + (1);
            recoveredValue1[recoveredValue5] = recoveredValue32;
            int recoveredValue35 = (int)(recoveredValue33);
            int recoveredValue36 = (int)(recoveredValue34);
            int recoveredValue37 = (int)(recoveredValue34);
            recoveredValue4 = recoveredValue35;
            recoveredValue5 = recoveredValue36;
            recoveredValue6 = recoveredValue37;
            continue looprecoveredValue7;
         }
      }
   }

}
