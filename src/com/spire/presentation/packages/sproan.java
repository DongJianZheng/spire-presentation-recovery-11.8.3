package com.spire.presentation.packages;

@sprtea
public class sproan {
   private static int spr_u2026_ = 15;
   private static sproan spr_u203C_;
   private static sproan spr_u201D_;
   private short[] spr_u2031_;

   public int spr_u2440__u2503_/* $VF was: spr⑀┃ */(sprlcn sprlcn) {
      int i;
      if ((i = sprlcn.spr_u232D__u2504_/* $VF was: spr⌭┄ */(9)) >= 0) {
         short short2;
         if ((short2 = this.spr_u2031_[i]) >= 0) {
            sprlcn.spr_u2449__u2504_/* $VF was: spr⑉┄ */(short2 & 15);
            return short2 >> 4;
         } else {
            int i1 = -(short2 >> 4);
            int k = short2 & 15;
            if ((i = sprlcn.spr_u232D__u2504_/* $VF was: spr⌭┄ */(k)) >= 0) {
               sprlcn.spr_u2449__u2504_/* $VF was: spr⑉┄ */((short2 = this.spr_u2031_[i1 | i >> 9]) & 15);
               return short2 >> 4;
            } else {
               int l;
               i = sprlcn.spr_u232D__u2504_/* $VF was: spr⌭┄ */(l = sprlcn.spr_uFE34__u2504_/* $VF was: spr︴┄ */());
               if (((short2 = this.spr_u2031_[i1 | i >> 9]) & 15) <= l) {
                  sprlcn.spr_u2449__u2504_/* $VF was: spr⑉┄ */(short2 & 15);
                  return short2 >> 4;
               } else {
                  return -1;
               }
            }
         }
      } else {
         int j;
         i = sprlcn.spr_u232D__u2504_/* $VF was: spr⌭┄ */(j = sprlcn.spr_uFE34__u2504_/* $VF was: spr︴┄ */());
         short short1;
         if ((short1 = this.spr_u2031_[i]) >= 0 && (short1 & 15) <= j) {
            sprlcn.spr_u2449__u2504_/* $VF was: spr⑉┄ */(short1 & 15);
            return short1 >> 4;
         } else {
            return -1;
         }
      }
   }

   public sproan(byte[] abyte) {
      this.spr_u2555__u2503_/* $VF was: spr╕┃ */(abyte);
   }

   public static sproan spr_u258D__u2503_/* $VF was: spr▍┃ */() {
      return spr_u203C_;
   }

   public sproan() throws Exception {
      try {
         byte[] abyte1 = new byte[288];
         boolean flag = true;
         byte[] abyte = abyte1;

         int i;
         for (int j = i = 0; j < 144; j = i) {
            abyte[i++] = 8;
         }

         for (int k = i; k < 256; k = i) {
            abyte[i++] = 9;
         }

         for (int l = i; l < 280; l = i) {
            abyte[i++] = 7;
         }

         for (int i1 = i; i1 < 288; i1 = i) {
            abyte[i++] = 8;
         }

         spr_u201D_ = new sproan(abyte);
         abyte1 = new byte[32];
         flag = true;
         abyte = abyte1;

         for (int j1 = i = 0; j1 < 32; j1 = i) {
            abyte[i++] = 5;
         }

         spr_u203C_ = new sproan(abyte);
      } catch (Exception exception) {
         throw new Exception(sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("L%k/e0z%{3g2@5n&e!f\u0014z%mz(&a8m$(4z%m3('m.m2i4a/f`n!a,m$"), exception);
      }
   }

   public static sproan spr_u25A7__u2503_/* $VF was: spr▧┃ */() {
      return spr_u201D_;
   }

   private void spr_u2555__u2503_(byte[] arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sproan.spr_u2026_;
      int recoveredValue1 = (recoveredValue0 + 1);
      int[] recoveredValue2 = new int[recoveredValue1];
      int[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = com.spire.presentation.packages.sproan.spr_u2026_;
      int recoveredValue5 = (recoveredValue4 + 1);
      int[] recoveredValue6 = new int[recoveredValue5];
      int[] recoveredValue7 = recoveredValue6;
      int recoveredValue8 = 0;
      int[] recoveredValue9 = new int[1];
      recoveredValue9[0] = recoveredValue8;
      int[] recoveredValue10 = recoveredValue9;
      int recoveredValue11 = this.spr_u00AC__u2504_((int[])(recoveredValue3), (int[])(recoveredValue7), (byte[])(arg0), (int[])(recoveredValue10));
      int recoveredValue12 = recoveredValue11;
      int recoveredValue13 = recoveredValue10[0];
      int recoveredValue14 = recoveredValue13;
      short[] recoveredValue15 = this.spr_u2557__u2503_((int[])(recoveredValue3), (int[])(recoveredValue7), (byte[])(arg0), (int)(recoveredValue12), (int)(recoveredValue14));
      this.spr_u2031_ = recoveredValue15;
      return;
   }

   private int spr_u00AC__u2504_(int[] arg0, int[] arg1, byte[] arg2, int[] arg3) {
      int recoveredValue0 = 0;
      arg3[0] = 512;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue1);
      int recoveredValue3 = (int)(0);
      looprecoveredValue4: while (true) {
         int recoveredValue5 = arg2.length;
         if (recoveredValue3 >= recoveredValue5) {
            int recoveredValue6 = 1;
            int recoveredValue7 = (int)(recoveredValue0);
            int recoveredValue8 = (int)(recoveredValue6);
            int recoveredValue9 = (int)(1);
            looprecoveredValue10: while (true) {
               int recoveredValue11 = com.spire.presentation.packages.sproan.spr_u2026_;
               if (recoveredValue9 > recoveredValue11) {
                  return (int)(recoveredValue7);
               } else {
                  arg1[recoveredValue8] = recoveredValue7;
                  int recoveredValue12 = arg0[recoveredValue8];
                  int recoveredValue13 = (16 - recoveredValue8);
                  int recoveredValue14 = (recoveredValue12 << recoveredValue13);
                  int recoveredValue15 = (recoveredValue7 + recoveredValue14);
                  int recoveredValue16 = recoveredValue15;
                  if (recoveredValue8 < 10) {
                     int recoveredValue17 = recoveredValue8 + (1);
                     int recoveredValue18 = (int)(recoveredValue16);
                     int recoveredValue19 = (int)(recoveredValue17);
                     int recoveredValue20 = (int)(recoveredValue17);
                     recoveredValue7 = recoveredValue18;
                     recoveredValue8 = recoveredValue19;
                     recoveredValue9 = recoveredValue20;
                     continue looprecoveredValue10;
                  } else {
                     int recoveredValue21 = arg1[recoveredValue8];
                     int recoveredValue22 = (recoveredValue21 & 130944);
                     int recoveredValue23 = recoveredValue22;
                     int recoveredValue24 = (recoveredValue16 & 130944);
                     int recoveredValue25 = recoveredValue24;
                     int recoveredValue26 = arg3[0];
                     int recoveredValue27 = (recoveredValue25 - recoveredValue23);
                     int recoveredValue28 = (16 - recoveredValue8);
                     int recoveredValue29 = (recoveredValue27 >> recoveredValue28);
                     int recoveredValue30 = (recoveredValue26 + recoveredValue29);
                     arg3[0] = recoveredValue30;
                     int recoveredValue31 = recoveredValue8 + (1);
                     int recoveredValue32 = (int)(recoveredValue16);
                     int recoveredValue33 = (int)(recoveredValue31);
                     int recoveredValue34 = (int)(recoveredValue31);
                     recoveredValue7 = recoveredValue32;
                     recoveredValue8 = recoveredValue33;
                     recoveredValue9 = recoveredValue34;
                     continue looprecoveredValue10;
                  }
               }
            }
         } else {
            byte recoveredValue35 = arg2[recoveredValue2];
            int recoveredValue36 = (recoveredValue35 & 255);
            int recoveredValue37 = recoveredValue36;
            if (recoveredValue36 <= 0) {
               int recoveredValue38 = recoveredValue2 + (1);
               int recoveredValue39 = (int)(recoveredValue38);
               int recoveredValue40 = (int)(recoveredValue38);
               recoveredValue2 = recoveredValue39;
               recoveredValue3 = recoveredValue40;
               continue looprecoveredValue4;
            } else {
               int recoveredValue41 = arg0[recoveredValue37];
               int recoveredValue42 = (recoveredValue41 + 1);
               arg0[recoveredValue37] = recoveredValue42;
               int recoveredValue43 = recoveredValue2 + (1);
               int recoveredValue44 = (int)(recoveredValue43);
               int recoveredValue45 = (int)(recoveredValue43);
               recoveredValue2 = recoveredValue44;
               recoveredValue3 = recoveredValue45;
               continue looprecoveredValue4;
            }
         }
      }
   }

   private short[] spr_u2557__u2503_(int[] arg0, int[] arg1, byte[] arg2, int arg3, int arg4) {
      short[] recoveredValue0 = new short[arg4];
      short[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 512;
      int recoveredValue3 = 128;
      int recoveredValue4 = com.spire.presentation.packages.sproan.spr_u2026_;
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (int)(arg3);
      int recoveredValue7 = (int)(recoveredValue2);
      int recoveredValue8 = (int)(recoveredValue5);
      int recoveredValue9 = (int)(recoveredValue4);
      looprecoveredValue10: while (true) {
         if (recoveredValue9 < 10) {
            int recoveredValue11 = 0;
            int recoveredValue12 = (int)(recoveredValue6);
            int recoveredValue13 = (int)(recoveredValue11);
            int recoveredValue14 = (int)(0);
            looprecoveredValue15: while (true) {
               int recoveredValue16 = arg2.length;
               if (recoveredValue14 >= recoveredValue16) {
                  return (short[])(recoveredValue1);
               } else {
                  byte recoveredValue17 = arg2[recoveredValue13];
                  int recoveredValue18 = (recoveredValue17 & 255);
                  int recoveredValue19 = recoveredValue18;
                  if (recoveredValue18 != 0) {
                     int recoveredValue20 = arg1[recoveredValue19];
                     int recoveredValue21 = recoveredValue20;
                     short recoveredValue22 = com.spire.presentation.packages.sprawm.spr_u2533__u2504_((int)(recoveredValue20));
                     short recoveredValue23 = recoveredValue22;
                     if (recoveredValue19 > 9) {
                        int recoveredValue24 = (recoveredValue23 & 511);
                        short recoveredValue25 = recoveredValue1[recoveredValue24];
                        short recoveredValue26 = recoveredValue25;
                        int recoveredValue27 = (recoveredValue26 & 15);
                        int recoveredValue28 = (1 << recoveredValue27);
                        int recoveredValue29 = recoveredValue28;
                        int recoveredValue30 = (recoveredValue26 >> 4);
                        int recoveredValue31 = -(recoveredValue30);
                        int recoveredValue32 = recoveredValue31;
                        int recoveredValue33 = (int)(recoveredValue23);
                        looprecoveredValue34: while (true) {
                           int recoveredValue35 = (recoveredValue33 >> 9);
                           int recoveredValue36 = (recoveredValue32 | recoveredValue35);
                           int recoveredValue37 = (recoveredValue13 << 4);
                           int recoveredValue38 = (recoveredValue37 | recoveredValue19);
                           short recoveredValue39 = (short)(recoveredValue38);
                           recoveredValue1[recoveredValue36] = recoveredValue39;
                           int recoveredValue40 = (1 << recoveredValue19);
                           int recoveredValue41 = (recoveredValue33 + recoveredValue40);
                           int recoveredValue42 = recoveredValue41;
                           if (recoveredValue41 < recoveredValue29) {
                              int recoveredValue43 = (int)(recoveredValue42);
                              recoveredValue33 = recoveredValue43;
                              continue looprecoveredValue34;
                           } else {
                              int recoveredValue44 = (16 - recoveredValue19);
                              int recoveredValue45 = (1 << recoveredValue44);
                              int recoveredValue46 = (recoveredValue21 + recoveredValue45);
                              arg1[recoveredValue19] = recoveredValue46;
                              int recoveredValue47 = recoveredValue13 + (1);
                              int recoveredValue48 = (int)(recoveredValue21);
                              int recoveredValue49 = (int)(recoveredValue47);
                              int recoveredValue50 = (int)(recoveredValue47);
                              recoveredValue12 = recoveredValue48;
                              recoveredValue13 = recoveredValue49;
                              recoveredValue14 = recoveredValue50;
                              continue looprecoveredValue15;
                           }
                        }
                     } else {
                        int recoveredValue51 = (int)(recoveredValue23);
                        looprecoveredValue52: while (true) {
                           int recoveredValue53 = (recoveredValue13 << 4);
                           int recoveredValue54 = (recoveredValue53 | recoveredValue19);
                           short recoveredValue55 = (short)(recoveredValue54);
                           recoveredValue1[recoveredValue51] = recoveredValue55;
                           int recoveredValue56 = (1 << recoveredValue19);
                           int recoveredValue57 = (recoveredValue51 + recoveredValue56);
                           int recoveredValue58 = recoveredValue57;
                           if (recoveredValue57 < 512) {
                              int recoveredValue59 = (int)(recoveredValue58);
                              recoveredValue51 = recoveredValue59;
                              continue looprecoveredValue52;
                           } else {
                              int recoveredValue60 = (16 - recoveredValue19);
                              int recoveredValue61 = (1 << recoveredValue60);
                              int recoveredValue62 = (recoveredValue21 + recoveredValue61);
                              arg1[recoveredValue19] = recoveredValue62;
                              int recoveredValue63 = recoveredValue13 + (1);
                              int recoveredValue64 = (int)(recoveredValue21);
                              int recoveredValue65 = (int)(recoveredValue63);
                              int recoveredValue66 = (int)(recoveredValue63);
                              recoveredValue12 = recoveredValue64;
                              recoveredValue13 = recoveredValue65;
                              recoveredValue14 = recoveredValue66;
                              continue looprecoveredValue15;
                           }
                        }
                     }
                  } else {
                     int recoveredValue67 = recoveredValue13 + (1);
                     int recoveredValue68 = (int)(recoveredValue12);
                     int recoveredValue69 = (int)(recoveredValue67);
                     int recoveredValue70 = (int)(recoveredValue67);
                     recoveredValue12 = recoveredValue68;
                     recoveredValue13 = recoveredValue69;
                     recoveredValue14 = recoveredValue70;
                     continue looprecoveredValue15;
                  }
               }
            }
         } else {
            int recoveredValue71 = (recoveredValue6 & 130944);
            int recoveredValue72 = recoveredValue71;
            int recoveredValue73 = arg0[recoveredValue8];
            int recoveredValue74 = (16 - recoveredValue8);
            int recoveredValue75 = (recoveredValue73 << recoveredValue74);
            int recoveredValue76 = (recoveredValue6 - recoveredValue75);
            int recoveredValue77 = recoveredValue76;
            int recoveredValue78 = (recoveredValue76 & 130944);
            int recoveredValue79 = recoveredValue78;
            int recoveredValue80 = recoveredValue78;
            int recoveredValue81 = (int)(recoveredValue7);
            int recoveredValue82 = (int)(recoveredValue80);
            int recoveredValue83 = (int)(recoveredValue80);
            looprecoveredValue84: while (true) {
               if (recoveredValue83 >= recoveredValue72) {
                  int recoveredValue85 = recoveredValue8 + (-1);
                  int recoveredValue86 = (int)(recoveredValue77);
                  int recoveredValue87 = (int)(recoveredValue81);
                  int recoveredValue88 = (int)(recoveredValue85);
                  int recoveredValue89 = (int)(recoveredValue85);
                  recoveredValue6 = recoveredValue86;
                  recoveredValue7 = recoveredValue87;
                  recoveredValue8 = recoveredValue88;
                  recoveredValue9 = recoveredValue89;
                  continue looprecoveredValue10;
               } else {
                  short recoveredValue90 = com.spire.presentation.packages.sprawm.spr_u2533__u2504_((int)(recoveredValue82));
                  int recoveredValue91 = -(recoveredValue81);
                  int recoveredValue92 = (recoveredValue91 << 4);
                  int recoveredValue93 = (recoveredValue92 | recoveredValue8);
                  short recoveredValue94 = (short)(recoveredValue93);
                  recoveredValue1[recoveredValue90] = recoveredValue94;
                  int recoveredValue95 = (recoveredValue8 - 9);
                  int recoveredValue96 = (1 << recoveredValue95);
                  int recoveredValue97 = (recoveredValue81 + recoveredValue96);
                  int recoveredValue98 = recoveredValue97;
                  int recoveredValue99 = (recoveredValue82 + recoveredValue3);
                  int recoveredValue100 = recoveredValue99;
                  int recoveredValue101 = (int)(recoveredValue98);
                  int recoveredValue102 = (int)(recoveredValue100);
                  int recoveredValue103 = (int)(recoveredValue99);
                  recoveredValue81 = recoveredValue101;
                  recoveredValue82 = recoveredValue102;
                  recoveredValue83 = recoveredValue103;
                  continue looprecoveredValue84;
               }
            }
         }
      }
   }
}
