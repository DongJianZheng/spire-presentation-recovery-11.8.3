package com.spire.presentation.packages;

public class sprzwf {
   private final int spr_u203C_;
   private final long spr_u201D_;
   private final int spr_u2031_;

   public sprzwf(int i, int j, long k) {
      this.spr_u2031_ = i;
      this.spr_u203C_ = j;
      this.spr_u201D_ = k;
   }

   public static void spr_u2518__u224C_/* $VF was: spr┘≌ */(long[] along, long[] along1, long[] along2) {
      int i;
      for (int j = i = 0; j < along1.length; j = i) {
         int k = i;
         long l = along1[i] ^ along2[i];
         i++;
         along[k] = l;
      }
   }

   public void spr_u244A__u224C_(long[] arg0, long[] arg1, long[] arg2) {
      int recoveredValue0 = this.spr_u2031_;
      int recoveredValue1 = (recoveredValue0 << 3);
      long[] recoveredValue2 = new long[recoveredValue1];
      long[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = this.spr_u2031_;
      int recoveredValue5 = (recoveredValue4 << 1);
      int recoveredValue6 = (recoveredValue5 + 1);
      long[] recoveredValue7 = new long[recoveredValue6];
      long[] recoveredValue8 = recoveredValue7;
      int recoveredValue9 = this.spr_u2031_;
      this.spr_u222C__u2247_((long[])(recoveredValue7), (int)(0), (long[])(arg1), (int)(0), (long[])(arg2), (int)(0), (int)(recoveredValue9), (long[])(recoveredValue3), (int)(0));
      this.spr_u2327__u2247_((long[])(arg0), (long[])(recoveredValue8));
      return;
   }

   private void spr_u222C__u2247_(long[] arg0, int arg1, long[] arg2, int arg3, long[] arg4, int arg5, int arg6, long[] arg7, int arg8) {
      if (arg6 != 1) {
         int recoveredValue0 = (arg6 / 2);
         int recoveredValue1 = recoveredValue0;
         int recoveredValue2 = (arg6 + 1);
         int recoveredValue3 = (recoveredValue2 / 2);
         int recoveredValue4 = recoveredValue3;
         int recoveredValue5 = arg8;
         int recoveredValue6 = (arg8 + recoveredValue4);
         int recoveredValue7 = recoveredValue6;
         int recoveredValue8 = (recoveredValue6 + recoveredValue4);
         int recoveredValue9 = recoveredValue8;
         int recoveredValue10 = (recoveredValue4 * 2);
         int recoveredValue11 = (arg1 + recoveredValue10);
         int recoveredValue12 = recoveredValue11;
         int recoveredValue13 = (4 * recoveredValue4);
         int recoveredValue14 = (arg8 + recoveredValue13);
         int recoveredValue15 = recoveredValue14;
         int recoveredValue16 = (arg3 + recoveredValue4);
         int recoveredValue17 = recoveredValue16;
         int recoveredValue18 = (arg5 + recoveredValue4);
         int recoveredValue19 = recoveredValue18;
         this.spr_u222C__u2247_((long[])(arg0), (int)(arg1), (long[])(arg2), (int)(arg3), (long[])(arg4), (int)(arg5), (int)(recoveredValue4), (long[])(arg7), (int)(recoveredValue15));
         this.spr_u222C__u2247_((long[])(arg0), (int)(recoveredValue12), (long[])(arg2), (int)(recoveredValue17), (long[])(arg4), (int)(recoveredValue19), (int)(recoveredValue1), (long[])(arg7), (int)(recoveredValue15));
         this.spr_u2102__u224C_((long[])(arg7), (int)(recoveredValue5), (long[])(arg7), (int)(recoveredValue7), (long[])(arg2), (int)(arg3), (long[])(arg4), (int)(arg5), (int)(recoveredValue4), (int)(recoveredValue1));
         this.spr_u222C__u2247_((long[])(arg7), (int)(recoveredValue9), (long[])(arg7), (int)(recoveredValue5), (long[])(arg7), (int)(recoveredValue7), (int)(recoveredValue4), (long[])(arg7), (int)(recoveredValue15));
         this.spr_u2158__u224C_((long[])(arg0), (int)(arg1), (long[])(arg7), (int)(recoveredValue9), (long[])(arg0), (int)(recoveredValue12), (int)(recoveredValue4), (int)(recoveredValue1));
         return;
      } else {
         int recoveredValue20 = (0 + arg3);
         long recoveredValue21 = arg2[recoveredValue20];
         int recoveredValue22 = (0 + arg5);
         long recoveredValue23 = arg4[recoveredValue22];
         this.spr_u253D__u224C_((long[])(arg0), (int)(arg1), (long)(recoveredValue21), (long)(recoveredValue23));
         return;
      }
   }

   private void spr_u2102__u224C_(long[] arg0, int arg1, long[] arg2, int arg3, long[] arg4, int arg5, long[] arg6, int arg7, int arg8, int arg9) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg9) {
            if (arg9 >= arg8) {
               return;
            } else {
               int recoveredValue4 = (arg9 + arg1);
               int recoveredValue5 = (arg9 + arg5);
               long recoveredValue6 = arg4[recoveredValue5];
               arg0[recoveredValue4] = recoveredValue6;
               int recoveredValue7 = (arg9 + arg3);
               int recoveredValue8 = (arg9 + arg7);
               long recoveredValue9 = arg6[recoveredValue8];
               arg2[recoveredValue7] = recoveredValue9;
               return;
            }
         } else {
            int recoveredValue10 = (recoveredValue1 + arg1);
            int recoveredValue11 = (recoveredValue1 + arg5);
            long recoveredValue12 = arg4[recoveredValue11];
            int recoveredValue13 = (recoveredValue1 + arg8);
            int recoveredValue14 = (recoveredValue13 + arg5);
            long recoveredValue15 = arg4[recoveredValue14];
            long recoveredValue16 = (recoveredValue12 ^ recoveredValue15);
            arg0[recoveredValue10] = recoveredValue16;
            int recoveredValue17 = (recoveredValue1 + arg3);
            int recoveredValue18 = (recoveredValue1 + arg7);
            long recoveredValue19 = arg6[recoveredValue18];
            int recoveredValue20 = (recoveredValue1 + arg8);
            int recoveredValue21 = (recoveredValue20 + arg7);
            long recoveredValue22 = arg6[recoveredValue21];
            long recoveredValue23 = (recoveredValue19 ^ recoveredValue22);
            int recoveredValue24 = recoveredValue1 + (1);
            arg2[recoveredValue17] = recoveredValue23;
            int recoveredValue25 = (int)(recoveredValue24);
            int recoveredValue26 = (int)(recoveredValue24);
            recoveredValue1 = recoveredValue25;
            recoveredValue2 = recoveredValue26;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u2327__u2247_(long[] arg0, long[] arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprzwf)(this)).spr_u2031_;
         if (recoveredValue2 >= recoveredValue4) {
            int recoveredValue5 = ((com.spire.presentation.packages.sprzwf)(this)).spr_u2031_;
            int recoveredValue6 = (recoveredValue5 - 1);
            long recoveredValue7 = arg0[recoveredValue6];
            long recoveredValue8 = ((com.spire.presentation.packages.sprzwf)(this)).spr_u201D_;
            long recoveredValue9 = (recoveredValue7 & recoveredValue8);
            arg0[recoveredValue6] = recoveredValue9;
            return;
         } else {
            int recoveredValue10 = ((com.spire.presentation.packages.sprzwf)(this)).spr_u2031_;
            int recoveredValue11 = (recoveredValue1 + recoveredValue10);
            int recoveredValue12 = (recoveredValue11 - 1);
            long recoveredValue13 = arg1[recoveredValue12];
            int recoveredValue14 = ((com.spire.presentation.packages.sprzwf)(this)).spr_u203C_;
            int recoveredValue15 = (recoveredValue14 & 63);
            long recoveredValue16 = (recoveredValue13 >>> recoveredValue15);
            long recoveredValue17 = recoveredValue16;
            int recoveredValue18 = ((com.spire.presentation.packages.sprzwf)(this)).spr_u2031_;
            int recoveredValue19 = (recoveredValue1 + recoveredValue18);
            long recoveredValue20 = arg1[recoveredValue19];
            int recoveredValue21 = ((com.spire.presentation.packages.sprzwf)(this)).spr_u203C_;
            long recoveredValue22 = (long)(recoveredValue21);
            long recoveredValue23 = (recoveredValue22 & 63L);
            long recoveredValue24 = (64L - recoveredValue23);
            int recoveredValue25 = (int)(recoveredValue24);
            long recoveredValue26 = (recoveredValue20 << recoveredValue25);
            long recoveredValue27 = recoveredValue26;
            long recoveredValue28 = arg1[recoveredValue1];
            long recoveredValue29 = (recoveredValue28 ^ recoveredValue17);
            long recoveredValue30 = (recoveredValue29 ^ recoveredValue27);
            int recoveredValue31 = recoveredValue1 + (1);
            arg0[recoveredValue1] = recoveredValue30;
            int recoveredValue32 = (int)(recoveredValue31);
            int recoveredValue33 = (int)(recoveredValue31);
            recoveredValue1 = recoveredValue32;
            recoveredValue2 = recoveredValue33;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u253D__u224C_(long[] arg0, int arg1, long arg2, long arg3) {
      long recoveredValue0 = 0L;
      long recoveredValue1 = 0L;
      long[] recoveredValue2 = new long[16];
      long[] recoveredValue3 = recoveredValue2;
      long[] recoveredValue4 = new long[4];
      long[] recoveredValue5 = recoveredValue4;
      recoveredValue3[0] = 0L;
      long recoveredValue6 = (arg3 & 1152921504606846975L);
      recoveredValue3[1] = recoveredValue6;
      long recoveredValue7 = recoveredValue3[1];
      long recoveredValue8 = (recoveredValue7 << 1);
      recoveredValue3[2] = recoveredValue8;
      long recoveredValue9 = recoveredValue3[2];
      long recoveredValue10 = recoveredValue3[1];
      long recoveredValue11 = (recoveredValue9 ^ recoveredValue10);
      recoveredValue3[3] = recoveredValue11;
      long recoveredValue12 = recoveredValue3[2];
      long recoveredValue13 = (recoveredValue12 << 1);
      recoveredValue3[4] = recoveredValue13;
      long recoveredValue14 = recoveredValue3[4];
      long recoveredValue15 = recoveredValue3[1];
      long recoveredValue16 = (recoveredValue14 ^ recoveredValue15);
      recoveredValue3[5] = recoveredValue16;
      long recoveredValue17 = recoveredValue3[3];
      long recoveredValue18 = (recoveredValue17 << 1);
      recoveredValue3[6] = recoveredValue18;
      long recoveredValue19 = recoveredValue3[6];
      long recoveredValue20 = recoveredValue3[1];
      long recoveredValue21 = (recoveredValue19 ^ recoveredValue20);
      recoveredValue3[7] = recoveredValue21;
      long recoveredValue22 = recoveredValue3[4];
      long recoveredValue23 = (recoveredValue22 << 1);
      recoveredValue3[8] = recoveredValue23;
      long recoveredValue24 = recoveredValue3[8];
      long recoveredValue25 = recoveredValue3[1];
      long recoveredValue26 = (recoveredValue24 ^ recoveredValue25);
      recoveredValue3[9] = recoveredValue26;
      long recoveredValue27 = recoveredValue3[5];
      long recoveredValue28 = (recoveredValue27 << 1);
      recoveredValue3[10] = recoveredValue28;
      long recoveredValue29 = recoveredValue3[10];
      long recoveredValue30 = recoveredValue3[1];
      long recoveredValue31 = (recoveredValue29 ^ recoveredValue30);
      recoveredValue3[11] = recoveredValue31;
      long recoveredValue32 = recoveredValue3[6];
      long recoveredValue33 = (recoveredValue32 << 1);
      recoveredValue3[12] = recoveredValue33;
      long recoveredValue34 = recoveredValue3[12];
      long recoveredValue35 = recoveredValue3[1];
      long recoveredValue36 = (recoveredValue34 ^ recoveredValue35);
      recoveredValue3[13] = recoveredValue36;
      long recoveredValue37 = recoveredValue3[7];
      long recoveredValue38 = (recoveredValue37 << 1);
      recoveredValue3[14] = recoveredValue38;
      long recoveredValue39 = recoveredValue3[14];
      long recoveredValue40 = recoveredValue3[1];
      long recoveredValue41 = (recoveredValue39 ^ recoveredValue40);
      recoveredValue3[15] = recoveredValue41;
      long recoveredValue42 = 0L;
      long recoveredValue43 = (arg2 & 15L);
      long recoveredValue44 = recoveredValue43;
      int recoveredValue45 = 0;
      long recoveredValue46 = (long)(recoveredValue42);
      int recoveredValue47 = (int)(recoveredValue45);
      int recoveredValue48 = (int)(0);
      looprecoveredValue49: while (true) {
         if (recoveredValue48 >= 16) {
            long recoveredValue50 = recoveredValue46;
            long recoveredValue51 = 0L;
            int recoveredValue52 = 4;
            long recoveredValue53 = (long)(recoveredValue51);
            long recoveredValue54 = (long)(recoveredValue50);
            long recoveredValue55 = (long)(recoveredValue46);
            int recoveredValue56 = (int)(recoveredValue52);
            int recoveredValue57 = (int)(4);
            looprecoveredValue58: while (true) {
               if (recoveredValue57 >= 64) {
                  long recoveredValue59 = (arg3 >> 60);
                  long recoveredValue60 = (recoveredValue59 & 1L);
                  long recoveredValue61 = -(recoveredValue60);
                  recoveredValue5[0] = recoveredValue61;
                  long recoveredValue62 = (arg3 >> 61);
                  long recoveredValue63 = (recoveredValue62 & 1L);
                  long recoveredValue64 = -(recoveredValue63);
                  recoveredValue5[1] = recoveredValue64;
                  long recoveredValue65 = (arg3 >> 62);
                  long recoveredValue66 = (recoveredValue65 & 1L);
                  long recoveredValue67 = -(recoveredValue66);
                  recoveredValue5[2] = recoveredValue67;
                  long recoveredValue68 = (arg3 >> 63);
                  long recoveredValue69 = (recoveredValue68 & 1L);
                  long recoveredValue70 = -(recoveredValue69);
                  recoveredValue5[3] = recoveredValue70;
                  long recoveredValue71 = (arg2 << 60);
                  long recoveredValue72 = recoveredValue5[0];
                  long recoveredValue73 = (recoveredValue71 & recoveredValue72);
                  long recoveredValue74 = (recoveredValue54 ^ recoveredValue73);
                  long recoveredValue75 = recoveredValue74;
                  long recoveredValue76 = (arg2 >>> 4);
                  long recoveredValue77 = recoveredValue5[0];
                  long recoveredValue78 = (recoveredValue76 & recoveredValue77);
                  long recoveredValue79 = (recoveredValue53 ^ recoveredValue78);
                  long recoveredValue80 = recoveredValue79;
                  long recoveredValue81 = (arg2 << 61);
                  long recoveredValue82 = recoveredValue5[1];
                  long recoveredValue83 = (recoveredValue81 & recoveredValue82);
                  long recoveredValue84 = (recoveredValue75 ^ recoveredValue83);
                  long recoveredValue85 = recoveredValue84;
                  long recoveredValue86 = (arg2 >>> 3);
                  long recoveredValue87 = recoveredValue5[1];
                  long recoveredValue88 = (recoveredValue86 & recoveredValue87);
                  long recoveredValue89 = (recoveredValue80 ^ recoveredValue88);
                  long recoveredValue90 = recoveredValue89;
                  long recoveredValue91 = (arg2 << 62);
                  long recoveredValue92 = recoveredValue5[2];
                  long recoveredValue93 = (recoveredValue91 & recoveredValue92);
                  long recoveredValue94 = (recoveredValue85 ^ recoveredValue93);
                  long recoveredValue95 = recoveredValue94;
                  long recoveredValue96 = (arg2 >>> 2);
                  long recoveredValue97 = recoveredValue5[2];
                  long recoveredValue98 = (recoveredValue96 & recoveredValue97);
                  long recoveredValue99 = (recoveredValue90 ^ recoveredValue98);
                  long recoveredValue100 = recoveredValue99;
                  long recoveredValue101 = (arg2 << 63);
                  long recoveredValue102 = recoveredValue5[3];
                  long recoveredValue103 = (recoveredValue101 & recoveredValue102);
                  long recoveredValue104 = (recoveredValue95 ^ recoveredValue103);
                  long recoveredValue105 = recoveredValue104;
                  long recoveredValue106 = (arg2 >>> 1);
                  long recoveredValue107 = recoveredValue5[3];
                  long recoveredValue108 = (recoveredValue106 & recoveredValue107);
                  long recoveredValue109 = (recoveredValue100 ^ recoveredValue108);
                  long recoveredValue110 = recoveredValue109;
                  int recoveredValue111 = (0 + arg1);
                  arg0[recoveredValue111] = recoveredValue105;
                  int recoveredValue112 = (1 + arg1);
                  arg0[recoveredValue112] = recoveredValue110;
                  return;
               } else {
                  long recoveredValue113 = 0L;
                  long recoveredValue114 = (arg2 >> recoveredValue56);
                  long recoveredValue115 = (recoveredValue114 & 15L);
                  long recoveredValue116 = recoveredValue115;
                  int recoveredValue117 = 0;
                  long recoveredValue118 = (long)(recoveredValue113);
                  int recoveredValue119 = (int)(recoveredValue117);
                  int recoveredValue120 = (int)(0);
                  looprecoveredValue121: while (true) {
                     if (recoveredValue120 >= 16) {
                        long recoveredValue122 = (recoveredValue118 << recoveredValue56);
                        long recoveredValue123 = (recoveredValue54 ^ recoveredValue122);
                        long recoveredValue124 = recoveredValue123;
                        int recoveredValue125 = (64 - recoveredValue56);
                        long recoveredValue126 = (recoveredValue118 >>> recoveredValue125);
                        long recoveredValue127 = (recoveredValue53 ^ recoveredValue126);
                        long recoveredValue128 = recoveredValue127;
                        int recoveredValue129 = (recoveredValue56 + 4);
                        byte recoveredValue130 = (byte)(recoveredValue129);
                        byte recoveredValue131 = recoveredValue130;
                        long recoveredValue132 = (long)(recoveredValue128);
                        long recoveredValue133 = (long)(recoveredValue124);
                        long recoveredValue134 = (long)(recoveredValue118);
                        int recoveredValue135 = (int)(recoveredValue131);
                        int recoveredValue136 = (int)(recoveredValue130);
                        recoveredValue53 = recoveredValue132;
                        recoveredValue54 = recoveredValue133;
                        recoveredValue55 = recoveredValue134;
                        recoveredValue56 = recoveredValue135;
                        recoveredValue57 = recoveredValue136;
                        continue looprecoveredValue58;
                     } else {
                        long recoveredValue137 = (long)(recoveredValue119);
                        long recoveredValue138 = (recoveredValue116 - recoveredValue137);
                        long recoveredValue139 = recoveredValue138;
                        long recoveredValue140 = recoveredValue3[recoveredValue119];
                        long recoveredValue141 = -(recoveredValue139);
                        long recoveredValue142 = (recoveredValue139 | recoveredValue141);
                        long recoveredValue143 = (recoveredValue142 >>> 63);
                        long recoveredValue144 = (1L - recoveredValue143);
                        long recoveredValue145 = -(recoveredValue144);
                        int recoveredValue146 = recoveredValue119 + (1);
                        long recoveredValue147 = (recoveredValue140 & recoveredValue145);
                        long recoveredValue148 = (recoveredValue118 ^ recoveredValue147);
                        long recoveredValue149 = recoveredValue148;
                        long recoveredValue150 = (long)(recoveredValue149);
                        int recoveredValue151 = (int)(recoveredValue146);
                        int recoveredValue152 = (int)(recoveredValue146);
                        recoveredValue118 = recoveredValue150;
                        recoveredValue119 = recoveredValue151;
                        recoveredValue120 = recoveredValue152;
                        continue looprecoveredValue121;
                     }
                  }
               }
            }
         } else {
            long recoveredValue153 = (long)(recoveredValue47);
            long recoveredValue154 = (recoveredValue44 - recoveredValue153);
            long recoveredValue155 = recoveredValue154;
            long recoveredValue156 = recoveredValue3[recoveredValue47];
            long recoveredValue157 = -(recoveredValue155);
            long recoveredValue158 = (recoveredValue155 | recoveredValue157);
            long recoveredValue159 = (recoveredValue158 >>> 63);
            long recoveredValue160 = (1L - recoveredValue159);
            long recoveredValue161 = -(recoveredValue160);
            int recoveredValue162 = recoveredValue47 + (1);
            long recoveredValue163 = (recoveredValue156 & recoveredValue161);
            long recoveredValue164 = (recoveredValue46 ^ recoveredValue163);
            long recoveredValue165 = recoveredValue164;
            long recoveredValue166 = (long)(recoveredValue165);
            int recoveredValue167 = (int)(recoveredValue162);
            int recoveredValue168 = (int)(recoveredValue162);
            recoveredValue46 = recoveredValue166;
            recoveredValue47 = recoveredValue167;
            recoveredValue48 = recoveredValue168;
            continue looprecoveredValue49;
         }
      }
   }

   private void spr_u2158__u224C_(long[] arg0, int arg1, long[] arg2, int arg3, long[] arg4, int arg5, int arg6, int arg7) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = (2 * arg6);
         if (recoveredValue2 >= recoveredValue4) {
            int recoveredValue5 = 0;
            int recoveredValue6 = (int)(recoveredValue5);
            int recoveredValue7 = (int)(0);
            looprecoveredValue8: while (true) {
               int recoveredValue9 = (2 * arg7);
               if (recoveredValue7 >= recoveredValue9) {
                  int recoveredValue10 = 0;
                  int recoveredValue11 = (int)(recoveredValue10);
                  int recoveredValue12 = (int)(0);
                  looprecoveredValue13: while (true) {
                     int recoveredValue14 = (2 * arg6);
                     if (recoveredValue12 >= recoveredValue14) {
                        return;
                     } else {
                        int recoveredValue15 = (recoveredValue11 + arg6);
                        int recoveredValue16 = (recoveredValue15 + arg1);
                        int recoveredValue17 = (recoveredValue11 + arg6);
                        int recoveredValue18 = (recoveredValue17 + arg1);
                        long recoveredValue19 = arg0[recoveredValue18];
                        int recoveredValue20 = (recoveredValue11 + arg3);
                        long recoveredValue21 = arg2[recoveredValue20];
                        long recoveredValue22 = (recoveredValue19 ^ recoveredValue21);
                        int recoveredValue23 = recoveredValue11 + (1);
                        arg0[recoveredValue16] = recoveredValue22;
                        int recoveredValue24 = (int)(recoveredValue23);
                        int recoveredValue25 = (int)(recoveredValue23);
                        recoveredValue11 = recoveredValue24;
                        recoveredValue12 = recoveredValue25;
                        continue looprecoveredValue13;
                     }
                  }
               } else {
                  int recoveredValue26 = (recoveredValue6 + arg3);
                  int recoveredValue27 = (recoveredValue6 + arg3);
                  long recoveredValue28 = arg2[recoveredValue27];
                  int recoveredValue29 = (recoveredValue6 + arg5);
                  long recoveredValue30 = arg4[recoveredValue29];
                  long recoveredValue31 = (recoveredValue28 ^ recoveredValue30);
                  int recoveredValue32 = recoveredValue6 + (1);
                  arg2[recoveredValue26] = recoveredValue31;
                  int recoveredValue33 = (int)(recoveredValue32);
                  int recoveredValue34 = (int)(recoveredValue32);
                  recoveredValue6 = recoveredValue33;
                  recoveredValue7 = recoveredValue34;
                  continue looprecoveredValue8;
               }
            }
         } else {
            int recoveredValue35 = (recoveredValue1 + arg3);
            int recoveredValue36 = (recoveredValue1 + arg3);
            long recoveredValue37 = arg2[recoveredValue36];
            int recoveredValue38 = (recoveredValue1 + arg1);
            long recoveredValue39 = arg0[recoveredValue38];
            long recoveredValue40 = (recoveredValue37 ^ recoveredValue39);
            int recoveredValue41 = recoveredValue1 + (1);
            arg2[recoveredValue35] = recoveredValue40;
            int recoveredValue42 = (int)(recoveredValue41);
            int recoveredValue43 = (int)(recoveredValue41);
            recoveredValue1 = recoveredValue42;
            recoveredValue2 = recoveredValue43;
            continue looprecoveredValue3;
         }
      }
   }
}
