package com.spire.presentation.packages;

public class sprjwf {
   public static void spr_u25A6__u224B_/* $VF was: spr▦≋ */(sprrag sprrag, int i) {
      int j = spr_u232D__u224B_/* $VF was: spr⌭≋ */(i >> 7)
         ^ spr_u232D__u224B_/* $VF was: spr⌭≋ */(i >> 0) & -1431655766
         ^ spr_u232D__u224B_/* $VF was: spr⌭≋ */(i >> 1) & -858993460
         ^ spr_u232D__u224B_/* $VF was: spr⌭≋ */(i >> 2) & -252645136
         ^ spr_u232D__u224B_/* $VF was: spr⌭≋ */(i >> 3) & -16711936
         ^ spr_u232D__u224B_/* $VF was: spr⌭≋ */(i >> 4) & -65536;
      sprrag.spr_u201D_[0] = j;
      j ^= spr_u232D__u224B_/* $VF was: spr⌭≋ */(i >> 5);
      sprrag.spr_u201D_[1] = j;
      j ^= spr_u232D__u224B_/* $VF was: spr⌭≋ */(i >> 6);
      sprrag.spr_u201D_[3] = j;
      j ^= spr_u232D__u224B_/* $VF was: spr⌭≋ */(i >> 5);
      sprrag.spr_u201D_[2] = j;
   }

   public static void spr_u25A5__u2243_/* $VF was: spr▥≃ */(long[] along, byte[] abyte, int i, int j) {
      byte[] abyte1 = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      sprrag[] asprrag1 = new sprrag[i * j];
      boolean flag = true;
      sprrag[] asprrag = asprrag1;

      int k;
      for (int k1 = k = 0; k1 < asprrag.length; k1 = k) {
         int l2 = k;
         sprrag sprrag = new sprrag();
         k++;
         asprrag[l2] = sprrag;
      }

      for (int l1 = k = 0; l1 < i; l1 = ++k) {
         int l = k * j;
         int i2 = 1;
         spr_u25A6__u224B_/* $VF was: spr▦≋ */(asprrag[l], abyte1[k]);

         for (int i1 = 1; i2 < j; i2 = i1) {
            int k2 = l + i1;
            sprrag sprragxx = asprrag[l];
            i1++;
            asprrag[k2] = sprragxx;
         }
      }

      int[] aint1 = new int[asprrag.length * 4];
      flag = true;
      int[] aint = aint1;
      byte b0 = 0;

      int j1;
      for (int j2 = j1 = 0; j2 < asprrag.length; j2 = ++j1) {
         byte b1 = b0;
         sprrag sprragx = asprrag[j1];
         b0 += 4;
         System.arraycopy(asprrag[j1].spr_u201D_, 0, aint, b1, sprragx.spr_u201D_.length);
      }

      spruxf.spr_u224C__u224B_/* $VF was: spr≌≋ */(along, aint);
   }

   public static void spr_u253B__u224B_/* $VF was: spr┻≋ */(byte[] abyte, long[] along, int i, int j) {
      byte[] abyte1 = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      sprrag[] asprrag1 = new sprrag[along.length / 2];
      int i3 = 1;
      sprrag[] asprrag = asprrag1;
      int[] aint4 = new int[along.length * 2];
      i3 = 1;
      int[] aint = aint4;
      int k1 = 0;
      spruxf.spr_u21A0__u224B_/* $VF was: spr↠≋ */(aint, along);

      for (int k = 0; k1 < asprrag.length; k1 = ++k) {
         int l1 = 0;
         asprrag[k] = new sprrag();

         for (int l = 0; l1 < 4; l1 = l) {
            int j3 = k * 4;
            int l2 = l;
            i3 = aint[j3 + l];
            l++;
            asprrag[k].spr_u201D_[l2] = i3;
         }
      }

      int[] aint5 = new int[128];
      byte b1 = 1;
      int[] aint2 = aint5;

      int j1;
      for (int i2 = j1 = 0; i2 < i; i2 = j1) {
         spr_u2519__u224B_/* $VF was: spr┙≋ */(aint2, asprrag, j1 * j, j);
         int[] aint7 = new int[128];
         boolean flag1 = true;
         int[] aint1 = aint7;
         spr_u25CD__u224B_/* $VF was: spr◍≋ */(aint2, aint7);
         int k2 = j1;
         aint1[0] -= 64 * j;
         b1 = (byte)spr_uFE3C__u224B_/* $VF was: spr︼≋ */(aint1);
         j1++;
         abyte1[k2] = b1;
      }

      int[] aint6 = new int[asprrag.length * 4];
      boolean flag = true;
      int[] aint3 = aint6;
      byte b0 = 0;

      int i1;
      for (int j2 = i1 = 0; j2 < asprrag.length; j2 = ++i1) {
         byte b2 = b0;
         sprrag sprrag = asprrag[i1];
         b0 += 4;
         System.arraycopy(asprrag[i1].spr_u201D_, 0, aint3, b2, sprrag.spr_u201D_.length);
      }

      spruxf.spr_u224C__u224B_/* $VF was: spr≌≋ */(along, aint3);
      System.arraycopy(abyte1, 0, abyte, 0, abyte.length);
   }

   private static int spr_u232D__u224B_(int arg0) {
      return -(arg0 & 1) & -1;
   }

   private static int spr_uFE3C__u224B_(int[] arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      int recoveredValue2 = 0;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue0);
      int recoveredValue5 = (int)(recoveredValue1);
      int recoveredValue6 = (int)(recoveredValue2);
      int recoveredValue7 = (int)(recoveredValue3);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         if (recoveredValue8 >= 128) {
            if (recoveredValue5 <= 0) {
               int recoveredValue10 = 0;
               int recoveredValue11 = (128 * recoveredValue10);
               int recoveredValue12 = (recoveredValue6 | recoveredValue11);
               int recoveredValue13 = recoveredValue12;
               return (int)(recoveredValue12);
            } else {
               int recoveredValue14 = 1;
               int recoveredValue15 = (128 * recoveredValue14);
               int recoveredValue16 = (recoveredValue6 | recoveredValue15);
               int recoveredValue17 = recoveredValue16;
               return (int)(recoveredValue16);
            }
         } else {
            int recoveredValue18 = arg0[recoveredValue7];
            int recoveredValue19 = recoveredValue18;
            if (recoveredValue18 <= 0) {
               int recoveredValue20 = 0;
               int recoveredValue21 = (recoveredValue20 & recoveredValue19);
               int recoveredValue22 = (recoveredValue20 ^ -1);
               int recoveredValue23 = -(recoveredValue19);
               int recoveredValue24 = (recoveredValue22 & recoveredValue23);
               int recoveredValue25 = (recoveredValue21 | recoveredValue24);
               int recoveredValue26 = recoveredValue25;
               if (recoveredValue25 <= recoveredValue4) {
                  int recoveredValue27 = recoveredValue5;
                  if (recoveredValue26 <= recoveredValue4) {
                     int recoveredValue28 = recoveredValue6;
                     if (recoveredValue26 <= recoveredValue4) {
                        int recoveredValue29 = recoveredValue4;
                        int recoveredValue30 = recoveredValue7 + (1);
                        int recoveredValue31 = (int)(recoveredValue29);
                        int recoveredValue32 = (int)(recoveredValue27);
                        int recoveredValue33 = (int)(recoveredValue28);
                        int recoveredValue34 = (int)(recoveredValue30);
                        int recoveredValue35 = (int)(recoveredValue30);
                        recoveredValue4 = recoveredValue31;
                        recoveredValue5 = recoveredValue32;
                        recoveredValue6 = recoveredValue33;
                        recoveredValue7 = recoveredValue34;
                        recoveredValue8 = recoveredValue35;
                        continue looprecoveredValue9;
                     } else {
                        int recoveredValue36 = recoveredValue26;
                        int recoveredValue37 = recoveredValue7 + (1);
                        int recoveredValue38 = (int)(recoveredValue36);
                        int recoveredValue39 = (int)(recoveredValue27);
                        int recoveredValue40 = (int)(recoveredValue28);
                        int recoveredValue41 = (int)(recoveredValue37);
                        int recoveredValue42 = (int)(recoveredValue37);
                        recoveredValue4 = recoveredValue38;
                        recoveredValue5 = recoveredValue39;
                        recoveredValue6 = recoveredValue40;
                        recoveredValue7 = recoveredValue41;
                        recoveredValue8 = recoveredValue42;
                        continue looprecoveredValue9;
                     }
                  } else {
                     int recoveredValue43 = recoveredValue7;
                     if (recoveredValue26 <= recoveredValue4) {
                        int recoveredValue44 = recoveredValue4;
                        int recoveredValue45 = recoveredValue7 + (1);
                        int recoveredValue46 = (int)(recoveredValue44);
                        int recoveredValue47 = (int)(recoveredValue27);
                        int recoveredValue48 = (int)(recoveredValue43);
                        int recoveredValue49 = (int)(recoveredValue45);
                        int recoveredValue50 = (int)(recoveredValue45);
                        recoveredValue4 = recoveredValue46;
                        recoveredValue5 = recoveredValue47;
                        recoveredValue6 = recoveredValue48;
                        recoveredValue7 = recoveredValue49;
                        recoveredValue8 = recoveredValue50;
                        continue looprecoveredValue9;
                     } else {
                        int recoveredValue51 = recoveredValue26;
                        int recoveredValue52 = recoveredValue7 + (1);
                        int recoveredValue53 = (int)(recoveredValue51);
                        int recoveredValue54 = (int)(recoveredValue27);
                        int recoveredValue55 = (int)(recoveredValue43);
                        int recoveredValue56 = (int)(recoveredValue52);
                        int recoveredValue57 = (int)(recoveredValue52);
                        recoveredValue4 = recoveredValue53;
                        recoveredValue5 = recoveredValue54;
                        recoveredValue6 = recoveredValue55;
                        recoveredValue7 = recoveredValue56;
                        recoveredValue8 = recoveredValue57;
                        continue looprecoveredValue9;
                     }
                  }
               } else {
                  int recoveredValue58 = recoveredValue19;
                  if (recoveredValue26 <= recoveredValue4) {
                     int recoveredValue59 = recoveredValue6;
                     if (recoveredValue26 <= recoveredValue4) {
                        int recoveredValue60 = recoveredValue4;
                        int recoveredValue61 = recoveredValue7 + (1);
                        int recoveredValue62 = (int)(recoveredValue60);
                        int recoveredValue63 = (int)(recoveredValue58);
                        int recoveredValue64 = (int)(recoveredValue59);
                        int recoveredValue65 = (int)(recoveredValue61);
                        int recoveredValue66 = (int)(recoveredValue61);
                        recoveredValue4 = recoveredValue62;
                        recoveredValue5 = recoveredValue63;
                        recoveredValue6 = recoveredValue64;
                        recoveredValue7 = recoveredValue65;
                        recoveredValue8 = recoveredValue66;
                        continue looprecoveredValue9;
                     } else {
                        int recoveredValue67 = recoveredValue26;
                        int recoveredValue68 = recoveredValue7 + (1);
                        int recoveredValue69 = (int)(recoveredValue67);
                        int recoveredValue70 = (int)(recoveredValue58);
                        int recoveredValue71 = (int)(recoveredValue59);
                        int recoveredValue72 = (int)(recoveredValue68);
                        int recoveredValue73 = (int)(recoveredValue68);
                        recoveredValue4 = recoveredValue69;
                        recoveredValue5 = recoveredValue70;
                        recoveredValue6 = recoveredValue71;
                        recoveredValue7 = recoveredValue72;
                        recoveredValue8 = recoveredValue73;
                        continue looprecoveredValue9;
                     }
                  } else {
                     int recoveredValue74 = recoveredValue7;
                     if (recoveredValue26 <= recoveredValue4) {
                        int recoveredValue75 = recoveredValue4;
                        int recoveredValue76 = recoveredValue7 + (1);
                        int recoveredValue77 = (int)(recoveredValue75);
                        int recoveredValue78 = (int)(recoveredValue58);
                        int recoveredValue79 = (int)(recoveredValue74);
                        int recoveredValue80 = (int)(recoveredValue76);
                        int recoveredValue81 = (int)(recoveredValue76);
                        recoveredValue4 = recoveredValue77;
                        recoveredValue5 = recoveredValue78;
                        recoveredValue6 = recoveredValue79;
                        recoveredValue7 = recoveredValue80;
                        recoveredValue8 = recoveredValue81;
                        continue looprecoveredValue9;
                     } else {
                        int recoveredValue82 = recoveredValue26;
                        int recoveredValue83 = recoveredValue7 + (1);
                        int recoveredValue84 = (int)(recoveredValue82);
                        int recoveredValue85 = (int)(recoveredValue58);
                        int recoveredValue86 = (int)(recoveredValue74);
                        int recoveredValue87 = (int)(recoveredValue83);
                        int recoveredValue88 = (int)(recoveredValue83);
                        recoveredValue4 = recoveredValue84;
                        recoveredValue5 = recoveredValue85;
                        recoveredValue6 = recoveredValue86;
                        recoveredValue7 = recoveredValue87;
                        recoveredValue8 = recoveredValue88;
                        continue looprecoveredValue9;
                     }
                  }
               }
            } else {
               int recoveredValue89 = -1;
               int recoveredValue90 = (recoveredValue89 & recoveredValue19);
               int recoveredValue91 = (recoveredValue89 ^ -1);
               int recoveredValue92 = -(recoveredValue19);
               int recoveredValue93 = (recoveredValue91 & recoveredValue92);
               int recoveredValue94 = (recoveredValue90 | recoveredValue93);
               int recoveredValue95 = recoveredValue94;
               if (recoveredValue94 <= recoveredValue4) {
                  int recoveredValue96 = recoveredValue5;
                  if (recoveredValue95 <= recoveredValue4) {
                     int recoveredValue97 = recoveredValue6;
                     if (recoveredValue95 <= recoveredValue4) {
                        int recoveredValue98 = recoveredValue4;
                        int recoveredValue99 = recoveredValue7 + (1);
                        int recoveredValue100 = (int)(recoveredValue98);
                        int recoveredValue101 = (int)(recoveredValue96);
                        int recoveredValue102 = (int)(recoveredValue97);
                        int recoveredValue103 = (int)(recoveredValue99);
                        int recoveredValue104 = (int)(recoveredValue99);
                        recoveredValue4 = recoveredValue100;
                        recoveredValue5 = recoveredValue101;
                        recoveredValue6 = recoveredValue102;
                        recoveredValue7 = recoveredValue103;
                        recoveredValue8 = recoveredValue104;
                        continue looprecoveredValue9;
                     } else {
                        int recoveredValue105 = recoveredValue95;
                        int recoveredValue106 = recoveredValue7 + (1);
                        int recoveredValue107 = (int)(recoveredValue105);
                        int recoveredValue108 = (int)(recoveredValue96);
                        int recoveredValue109 = (int)(recoveredValue97);
                        int recoveredValue110 = (int)(recoveredValue106);
                        int recoveredValue111 = (int)(recoveredValue106);
                        recoveredValue4 = recoveredValue107;
                        recoveredValue5 = recoveredValue108;
                        recoveredValue6 = recoveredValue109;
                        recoveredValue7 = recoveredValue110;
                        recoveredValue8 = recoveredValue111;
                        continue looprecoveredValue9;
                     }
                  } else {
                     int recoveredValue112 = recoveredValue7;
                     if (recoveredValue95 <= recoveredValue4) {
                        int recoveredValue113 = recoveredValue4;
                        int recoveredValue114 = recoveredValue7 + (1);
                        int recoveredValue115 = (int)(recoveredValue113);
                        int recoveredValue116 = (int)(recoveredValue96);
                        int recoveredValue117 = (int)(recoveredValue112);
                        int recoveredValue118 = (int)(recoveredValue114);
                        int recoveredValue119 = (int)(recoveredValue114);
                        recoveredValue4 = recoveredValue115;
                        recoveredValue5 = recoveredValue116;
                        recoveredValue6 = recoveredValue117;
                        recoveredValue7 = recoveredValue118;
                        recoveredValue8 = recoveredValue119;
                        continue looprecoveredValue9;
                     } else {
                        int recoveredValue120 = recoveredValue95;
                        int recoveredValue121 = recoveredValue7 + (1);
                        int recoveredValue122 = (int)(recoveredValue120);
                        int recoveredValue123 = (int)(recoveredValue96);
                        int recoveredValue124 = (int)(recoveredValue112);
                        int recoveredValue125 = (int)(recoveredValue121);
                        int recoveredValue126 = (int)(recoveredValue121);
                        recoveredValue4 = recoveredValue122;
                        recoveredValue5 = recoveredValue123;
                        recoveredValue6 = recoveredValue124;
                        recoveredValue7 = recoveredValue125;
                        recoveredValue8 = recoveredValue126;
                        continue looprecoveredValue9;
                     }
                  }
               } else {
                  int recoveredValue127 = recoveredValue19;
                  if (recoveredValue95 <= recoveredValue4) {
                     int recoveredValue128 = recoveredValue6;
                     if (recoveredValue95 <= recoveredValue4) {
                        int recoveredValue129 = recoveredValue4;
                        int recoveredValue130 = recoveredValue7 + (1);
                        int recoveredValue131 = (int)(recoveredValue129);
                        int recoveredValue132 = (int)(recoveredValue127);
                        int recoveredValue133 = (int)(recoveredValue128);
                        int recoveredValue134 = (int)(recoveredValue130);
                        int recoveredValue135 = (int)(recoveredValue130);
                        recoveredValue4 = recoveredValue131;
                        recoveredValue5 = recoveredValue132;
                        recoveredValue6 = recoveredValue133;
                        recoveredValue7 = recoveredValue134;
                        recoveredValue8 = recoveredValue135;
                        continue looprecoveredValue9;
                     } else {
                        int recoveredValue136 = recoveredValue95;
                        int recoveredValue137 = recoveredValue7 + (1);
                        int recoveredValue138 = (int)(recoveredValue136);
                        int recoveredValue139 = (int)(recoveredValue127);
                        int recoveredValue140 = (int)(recoveredValue128);
                        int recoveredValue141 = (int)(recoveredValue137);
                        int recoveredValue142 = (int)(recoveredValue137);
                        recoveredValue4 = recoveredValue138;
                        recoveredValue5 = recoveredValue139;
                        recoveredValue6 = recoveredValue140;
                        recoveredValue7 = recoveredValue141;
                        recoveredValue8 = recoveredValue142;
                        continue looprecoveredValue9;
                     }
                  } else {
                     int recoveredValue143 = recoveredValue7;
                     if (recoveredValue95 <= recoveredValue4) {
                        int recoveredValue144 = recoveredValue4;
                        int recoveredValue145 = recoveredValue7 + (1);
                        int recoveredValue146 = (int)(recoveredValue144);
                        int recoveredValue147 = (int)(recoveredValue127);
                        int recoveredValue148 = (int)(recoveredValue143);
                        int recoveredValue149 = (int)(recoveredValue145);
                        int recoveredValue150 = (int)(recoveredValue145);
                        recoveredValue4 = recoveredValue146;
                        recoveredValue5 = recoveredValue147;
                        recoveredValue6 = recoveredValue148;
                        recoveredValue7 = recoveredValue149;
                        recoveredValue8 = recoveredValue150;
                        continue looprecoveredValue9;
                     } else {
                        int recoveredValue151 = recoveredValue95;
                        int recoveredValue152 = recoveredValue7 + (1);
                        int recoveredValue153 = (int)(recoveredValue151);
                        int recoveredValue154 = (int)(recoveredValue127);
                        int recoveredValue155 = (int)(recoveredValue143);
                        int recoveredValue156 = (int)(recoveredValue152);
                        int recoveredValue157 = (int)(recoveredValue152);
                        recoveredValue4 = recoveredValue153;
                        recoveredValue5 = recoveredValue154;
                        recoveredValue6 = recoveredValue155;
                        recoveredValue7 = recoveredValue156;
                        recoveredValue8 = recoveredValue157;
                        continue looprecoveredValue9;
                     }
                  }
               }
            }
         }
      }
   }

   private static void spr_u2519__u224B_(int[] arg0, com.spire.presentation.packages.sprrag[] arg1, int arg2, int arg3) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 4) {
            int recoveredValue4 = 1;
            int recoveredValue5 = (int)(recoveredValue4);
            int recoveredValue6 = (int)(1);
            looprecoveredValue7: while (true) {
               if (recoveredValue6 >= arg3) {
                  return;
               } else {
                  int recoveredValue8 = 0;
                  int recoveredValue9 = (int)(recoveredValue8);
                  int recoveredValue10 = (int)(0);
                  looprecoveredValue11: while (true) {
                     if (recoveredValue10 >= 4) {
                        int recoveredValue12 = recoveredValue5 + (1);
                        int recoveredValue13 = (int)(recoveredValue12);
                        int recoveredValue14 = (int)(recoveredValue12);
                        recoveredValue5 = recoveredValue13;
                        recoveredValue6 = recoveredValue14;
                        continue looprecoveredValue7;
                     } else {
                        int recoveredValue15 = 0;
                        int recoveredValue16 = (int)(recoveredValue15);
                        int recoveredValue17 = (int)(0);
                        looprecoveredValue18: while (true) {
                           if (recoveredValue17 >= 32) {
                              int recoveredValue19 = recoveredValue9 + (1);
                              int recoveredValue20 = (int)(recoveredValue19);
                              int recoveredValue21 = (int)(recoveredValue19);
                              recoveredValue9 = recoveredValue20;
                              recoveredValue10 = recoveredValue21;
                              continue looprecoveredValue11;
                           } else {
                              int recoveredValue22 = (recoveredValue9 * 32);
                              int recoveredValue23 = (recoveredValue22 + recoveredValue16);
                              int recoveredValue24 = arg0[recoveredValue23];
                              int recoveredValue25 = (recoveredValue5 + arg2);
                              com.spire.presentation.packages.sprrag recoveredValue26 = arg1[recoveredValue25];
                              int[] recoveredValue27 = ((com.spire.presentation.packages.sprrag)(recoveredValue26)).spr_u201D_;
                              int recoveredValue28 = recoveredValue27[recoveredValue9];
                              int recoveredValue29 = (recoveredValue28 >> recoveredValue16);
                              int recoveredValue30 = (recoveredValue29 & 1);
                              int recoveredValue31 = (recoveredValue24 + recoveredValue30);
                              int recoveredValue32 = recoveredValue16 + (1);
                              arg0[recoveredValue23] = recoveredValue31;
                              int recoveredValue33 = (int)(recoveredValue32);
                              int recoveredValue34 = (int)(recoveredValue32);
                              recoveredValue16 = recoveredValue33;
                              recoveredValue17 = recoveredValue34;
                              continue looprecoveredValue18;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue35 = 0;
            int recoveredValue36 = (int)(recoveredValue35);
            int recoveredValue37 = (int)(0);
            looprecoveredValue38: while (true) {
               if (recoveredValue37 >= 32) {
                  int recoveredValue39 = recoveredValue1 + (1);
                  int recoveredValue40 = (int)(recoveredValue39);
                  int recoveredValue41 = (int)(recoveredValue39);
                  recoveredValue1 = recoveredValue40;
                  recoveredValue2 = recoveredValue41;
                  continue looprecoveredValue3;
               } else {
                  int recoveredValue42 = (0 + arg2);
                  com.spire.presentation.packages.sprrag recoveredValue43 = arg1[recoveredValue42];
                  int[] recoveredValue44 = ((com.spire.presentation.packages.sprrag)(recoveredValue43)).spr_u201D_;
                  int recoveredValue45 = recoveredValue44[recoveredValue1];
                  int recoveredValue46 = (recoveredValue45 >> recoveredValue36);
                  int recoveredValue47 = (recoveredValue46 & 1);
                  long recoveredValue48 = (long)(recoveredValue47);
                  long recoveredValue49 = recoveredValue48;
                  int recoveredValue50 = (recoveredValue1 * 32);
                  int recoveredValue51 = (recoveredValue50 + recoveredValue36);
                  int recoveredValue52 = (0 + arg2);
                  com.spire.presentation.packages.sprrag recoveredValue53 = arg1[recoveredValue52];
                  int[] recoveredValue54 = ((com.spire.presentation.packages.sprrag)(recoveredValue53)).spr_u201D_;
                  int recoveredValue55 = recoveredValue54[recoveredValue1];
                  int recoveredValue56 = (recoveredValue55 >> recoveredValue36);
                  int recoveredValue57 = (recoveredValue56 & 1);
                  int recoveredValue58 = recoveredValue36 + (1);
                  arg0[recoveredValue51] = recoveredValue57;
                  int recoveredValue59 = (int)(recoveredValue58);
                  int recoveredValue60 = (int)(recoveredValue58);
                  recoveredValue36 = recoveredValue59;
                  recoveredValue37 = recoveredValue60;
                  continue looprecoveredValue38;
               }
            }
         }
      }
   }

   private static void spr_u25CD__u224B_(int[] arg0, int[] arg1) {
      int[] recoveredValue0 = com.spire.presentation.packages.sproze.spr_u2247__u2021_((int[])(arg0));
      int[] recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = com.spire.presentation.packages.sproze.spr_u2247__u2021_((int[])(arg1));
      int[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int[] recoveredValue5 = (int[])(recoveredValue1);
      int[] recoveredValue6 = (int[])(recoveredValue3);
      int recoveredValue7 = (int)(recoveredValue4);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         if (recoveredValue8 >= 7) {
            int recoveredValue10 = arg0.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue6), (int)(0), (java.lang.Object)(arg0), (int)(0), (int)(recoveredValue10));
            int recoveredValue11 = arg1.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue5), (int)(0), (java.lang.Object)(arg1), (int)(0), (int)(recoveredValue11));
            return;
         } else {
            int recoveredValue12 = 0;
            int recoveredValue13 = (int)(recoveredValue12);
            int recoveredValue14 = (int)(0);
            looprecoveredValue15: while (true) {
               if (recoveredValue14 >= 64) {
                  int recoveredValue16 = recoveredValue7 + (1);
                  int[] recoveredValue17 = recoveredValue6;
                  int[] recoveredValue18 = recoveredValue5;
                  int[] recoveredValue19 = (int[])(recoveredValue17);
                  int[] recoveredValue20 = (int[])(recoveredValue18);
                  int recoveredValue21 = (int)(recoveredValue16);
                  int recoveredValue22 = (int)(recoveredValue16);
                  recoveredValue5 = recoveredValue19;
                  recoveredValue6 = recoveredValue20;
                  recoveredValue7 = recoveredValue21;
                  recoveredValue8 = recoveredValue22;
                  continue looprecoveredValue9;
               } else {
                  int recoveredValue23 = (2 * recoveredValue13);
                  int recoveredValue24 = recoveredValue5[recoveredValue23];
                  int recoveredValue25 = (2 * recoveredValue13);
                  int recoveredValue26 = (recoveredValue25 + 1);
                  int recoveredValue27 = recoveredValue5[recoveredValue26];
                  int recoveredValue28 = (recoveredValue24 + recoveredValue27);
                  recoveredValue6[recoveredValue13] = recoveredValue28;
                  int recoveredValue29 = (recoveredValue13 + 64);
                  int recoveredValue30 = (2 * recoveredValue13);
                  int recoveredValue31 = recoveredValue5[recoveredValue30];
                  int recoveredValue32 = (2 * recoveredValue13);
                  int recoveredValue33 = (recoveredValue32 + 1);
                  int recoveredValue34 = recoveredValue5[recoveredValue33];
                  int recoveredValue35 = (recoveredValue31 - recoveredValue34);
                  int recoveredValue36 = recoveredValue13 + (1);
                  recoveredValue6[recoveredValue29] = recoveredValue35;
                  int recoveredValue37 = (int)(recoveredValue36);
                  int recoveredValue38 = (int)(recoveredValue36);
                  recoveredValue13 = recoveredValue37;
                  recoveredValue14 = recoveredValue38;
                  continue looprecoveredValue15;
               }
            }
         }
      }
   }
}
