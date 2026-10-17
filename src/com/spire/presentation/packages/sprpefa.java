package com.spire.presentation.packages;

public class sprpefa {
   private static final int spr_u203B_ = 12299;
   private static final int spr_u00A7_ = 20995;
   private static final int spr_u2046_ = 6270;
   private final int[][] spr_u2122_;
   private static final int spr_u2021_ = 2446;
   private static final int spr_u2022_ = 2;
   private static final int spr_u00AE_ = 13;
   private static final int spr_u00A9_ = 16819;
   private static final int spr_u2019_ = 7373;
   private static final int spr_u00B6_ = 9633;
   private static final int spr_u201C_ = 3196;
   private final sprpjfa spr_u2018_;
   private static final int spr_u2020_ = 15137;
   private static final int spr_u2026_ = 16069;
   private final sprkzea[] spr_u203C_;
   private static final int spr_u201D_ = 4433;
   private static final int spr_u2031_ = 25172;

   public sprpefa(sprpjfa sprpjfa) {
      int[][] aint = new int[4][];
      boolean flag = true;
      this.spr_u2122_ = aint;
      sprkzea[] asprkzea = new sprkzea[10];
      flag = true;
      this.spr_u203C_ = asprkzea;
      int j = 0;
      this.spr_u2018_ = sprpjfa;

      for (int i = 0; j < 4; j = i) {
         this.spr_u2122_[i++] = null;
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 2 ^ 5;
      int l1 = 5 << 4 ^ (3 ^ 5) << 1;
      int i2 = 5 << 4 ^ 2 << 1;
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

      public void spr_u250A__u2018_() {
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         com.spire.presentation.packages.sprpjfa recoveredValue6 = ((com.spire.presentation.packages.sprpefa)(this)).spr_u2018_;
         com.spire.presentation.packages.sprsafa recoveredValue7 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue6)).spr_u2546__u2026__uFEFF__u2014_();
         com.spire.presentation.packages.sprgffa[] recoveredValue8 = ((com.spire.presentation.packages.sprsafa)(recoveredValue7)).spr_u2026__u2026__uFEFF__u2014_();
         int recoveredValue9 = recoveredValue8.length;
         if (recoveredValue4 >= recoveredValue9) {
            return;
         } else {
            com.spire.presentation.packages.sprpjfa recoveredValue10 = ((com.spire.presentation.packages.sprpefa)(this)).spr_u2018_;
            com.spire.presentation.packages.sprsafa recoveredValue11 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue10)).spr_u2546__u2026__uFEFF__u2014_();
            com.spire.presentation.packages.sprgffa[] recoveredValue12 = ((com.spire.presentation.packages.sprsafa)(recoveredValue11)).spr_u2026__u2026__uFEFF__u2014_();
            com.spire.presentation.packages.sprgffa recoveredValue13 = recoveredValue12[recoveredValue3];
            com.spire.presentation.packages.sprgffa recoveredValue14 = recoveredValue13;
            byte recoveredValue15 = ((com.spire.presentation.packages.sprgffa)(recoveredValue13)).spr_u2512__u2026__uFEFF__u2014_();
            byte recoveredValue16 = recoveredValue15;
            com.spire.presentation.packages.sprpjfa recoveredValue17 = ((com.spire.presentation.packages.sprpefa)(this)).spr_u2018_;
            com.spire.presentation.packages.sprtyo recoveredValue18 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue17)).spr_u2555__u00AE__uFEFF__u2014_();
            java.lang.Byte recoveredValue19 = java.lang.Byte.valueOf((byte)(recoveredValue16));
            java.lang.Object recoveredValue20 = ((com.spire.presentation.packages.sprtyo)(recoveredValue18)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue19));
            com.spire.presentation.packages.sprkzea recoveredValue21 = (com.spire.presentation.packages.sprkzea)((java.lang.Object)(recoveredValue20));
            com.spire.presentation.packages.sprkzea recoveredValue22 = recoveredValue21;
            int[][] recoveredValue23 = ((com.spire.presentation.packages.sprpefa)(this)).spr_u2122_;
            int recoveredValue24 = (recoveredValue16 & 255);
            int[] recoveredValue25 = recoveredValue23[recoveredValue24];
            if (recoveredValue25 != null) {
               int recoveredValue26 = 0;
               int recoveredValue27 = (int)(recoveredValue2);
               int recoveredValue28 = (int)(recoveredValue26);
               int recoveredValue29 = (int)(0);
               looprecoveredValue30: while (true) {
                  byte recoveredValue31 = ((com.spire.presentation.packages.sprgffa)(recoveredValue14)).spr_u2507__u2046_();
                  int recoveredValue32 = (recoveredValue31 & 255);
                  if (recoveredValue29 >= recoveredValue32) {
                     int recoveredValue33 = recoveredValue3 + (1);
                     int recoveredValue34 = (int)(recoveredValue27);
                     int recoveredValue35 = (int)(recoveredValue33);
                     int recoveredValue36 = (int)(recoveredValue33);
                     recoveredValue2 = recoveredValue34;
                     recoveredValue3 = recoveredValue35;
                     recoveredValue4 = recoveredValue36;
                     continue looprecoveredValue5;
                  } else {
                     int recoveredValue37 = 0;
                     int recoveredValue38 = (int)(recoveredValue27);
                     int recoveredValue39 = (int)(recoveredValue37);
                     int recoveredValue40 = (int)(0);
                     looprecoveredValue41: while (true) {
                        byte recoveredValue42 = ((com.spire.presentation.packages.sprgffa)(recoveredValue14)).spr_u2154__u06E9_();
                        int recoveredValue43 = (recoveredValue42 & 255);
                        if (recoveredValue40 >= recoveredValue43) {
                           int recoveredValue44 = recoveredValue28 + (1);
                           int recoveredValue45 = (int)(recoveredValue38);
                           int recoveredValue46 = (int)(recoveredValue44);
                           int recoveredValue47 = (int)(recoveredValue44);
                           recoveredValue27 = recoveredValue45;
                           recoveredValue28 = recoveredValue46;
                           recoveredValue29 = recoveredValue47;
                           continue looprecoveredValue30;
                        } else {
                           com.spire.presentation.packages.sprkzea[] recoveredValue48 = ((com.spire.presentation.packages.sprpefa)(this)).spr_u203C_;
                           int recoveredValue49 = recoveredValue38 + (1);
                           ((java.lang.Object[])(recoveredValue48))[recoveredValue38] = recoveredValue22;
                           int recoveredValue50 = recoveredValue39 + (1);
                           int recoveredValue51 = (int)(recoveredValue49);
                           int recoveredValue52 = (int)(recoveredValue50);
                           int recoveredValue53 = (int)(recoveredValue50);
                           recoveredValue38 = recoveredValue51;
                           recoveredValue39 = recoveredValue52;
                           recoveredValue40 = recoveredValue53;
                           continue looprecoveredValue41;
                        }
                     }
                  }
               }
            } else {
               int[][] recoveredValue54 = ((com.spire.presentation.packages.sprpefa)(this)).spr_u2122_;
               int recoveredValue55 = (recoveredValue16 & 255);
               int recoveredValue56 = com.spire.presentation.packages.sprnafa.spr_u2031_;
               int[] recoveredValue57 = new int[recoveredValue56];
               ((java.lang.Object[])(recoveredValue54))[recoveredValue55] = recoveredValue57;
               int recoveredValue58 = 0;
               int recoveredValue59 = (int)(recoveredValue58);
               int recoveredValue60 = (int)(0);
               looprecoveredValue61: while (true) {
                  int recoveredValue62 = com.spire.presentation.packages.sprnafa.spr_u2031_;
                  if (recoveredValue60 >= recoveredValue62) {
                     int recoveredValue63 = 0;
                     int recoveredValue64 = (int)(recoveredValue2);
                     int recoveredValue65 = (int)(recoveredValue63);
                     int recoveredValue66 = (int)(0);
                     looprecoveredValue67: while (true) {
                        byte recoveredValue68 = ((com.spire.presentation.packages.sprgffa)(recoveredValue14)).spr_u2507__u2046_();
                        int recoveredValue69 = (recoveredValue68 & 255);
                        if (recoveredValue66 >= recoveredValue69) {
                           int recoveredValue70 = recoveredValue3 + (1);
                           int recoveredValue71 = (int)(recoveredValue64);
                           int recoveredValue72 = (int)(recoveredValue70);
                           int recoveredValue73 = (int)(recoveredValue70);
                           recoveredValue2 = recoveredValue71;
                           recoveredValue3 = recoveredValue72;
                           recoveredValue4 = recoveredValue73;
                           continue looprecoveredValue5;
                        } else {
                           int recoveredValue74 = 0;
                           int recoveredValue75 = (int)(recoveredValue64);
                           int recoveredValue76 = (int)(recoveredValue74);
                           int recoveredValue77 = (int)(0);
                           looprecoveredValue78: while (true) {
                              byte recoveredValue79 = ((com.spire.presentation.packages.sprgffa)(recoveredValue14)).spr_u2154__u06E9_();
                              int recoveredValue80 = (recoveredValue79 & 255);
                              if (recoveredValue77 >= recoveredValue80) {
                                 int recoveredValue81 = recoveredValue65 + (1);
                                 int recoveredValue82 = (int)(recoveredValue75);
                                 int recoveredValue83 = (int)(recoveredValue81);
                                 int recoveredValue84 = (int)(recoveredValue81);
                                 recoveredValue64 = recoveredValue82;
                                 recoveredValue65 = recoveredValue83;
                                 recoveredValue66 = recoveredValue84;
                                 continue looprecoveredValue67;
                              } else {
                                 com.spire.presentation.packages.sprkzea[] recoveredValue85 = ((com.spire.presentation.packages.sprpefa)(this)).spr_u203C_;
                                 int recoveredValue86 = recoveredValue75 + (1);
                                 ((java.lang.Object[])(recoveredValue85))[recoveredValue75] = recoveredValue22;
                                 int recoveredValue87 = recoveredValue76 + (1);
                                 int recoveredValue88 = (int)(recoveredValue86);
                                 int recoveredValue89 = (int)(recoveredValue87);
                                 int recoveredValue90 = (int)(recoveredValue87);
                                 recoveredValue75 = recoveredValue88;
                                 recoveredValue76 = recoveredValue89;
                                 recoveredValue77 = recoveredValue90;
                                 continue looprecoveredValue78;
                              }
                           }
                        }
                     }
                  } else {
                     int[][] recoveredValue91 = ((com.spire.presentation.packages.sprpefa)(this)).spr_u2122_;
                     int recoveredValue92 = (recoveredValue16 & 255);
                     int[] recoveredValue93 = recoveredValue91[recoveredValue92];
                     int[] recoveredValue94 = ((com.spire.presentation.packages.sprkzea)(recoveredValue22)).spr_u2031_;
                     int recoveredValue95 = recoveredValue94[recoveredValue59];
                     int recoveredValue96 = (recoveredValue95 & 65535);
                     int recoveredValue97 = (recoveredValue96 << 3);
                     int recoveredValue98 = recoveredValue59 + (1);
                     recoveredValue93[recoveredValue59] = recoveredValue97;
                     int recoveredValue99 = (int)(recoveredValue98);
                     int recoveredValue100 = (int)(recoveredValue98);
                     recoveredValue59 = recoveredValue99;
                     recoveredValue60 = recoveredValue100;
                     continue looprecoveredValue61;
                  }
               }
            }
         }
      }
   }


   public sprucfa[] spr_u2021__u00B6__uFEFF__u2014_/* $VF was: spr‡¶﻿— */(spracfa spracfa) {
      int i;
      for (int k2 = i = 0; k2 < spracfa.spr_u2476__u2516_/* $VF was: spr⑶┖ */().length; k2 = ++i) {
         int[] aint1 = new int[sprnafa.spr_u2031_];
         int i3 = 1;
         int[] aint = aint1;

         int j;
         for (int l1 = j = 0; l1 < sprnafa.spr_u2031_; l1 = j) {
            short[] ashort1 = spracfa.spr_u2476__u2516_/* $VF was: spr⑶┖ */()[i].spr_u2534__u00AE_/* $VF was: spr┴® */();
            int l2 = j;
            i3 = ashort1[j] - 128;
            j++;
            aint[l2] = i3;
         }

         aint = spr_u2444__u00A7__uFEFF__u2014_/* $VF was: spr⑄§﻿— */(aint);

         for (int i2 = j = 0; i2 < sprnafa.spr_u2031_; i2 = j) {
            int k = this.spr_u2122_[this.spr_u203C_[i].spr_u2501__u00B6__uFEFF__u2014_/* $VF was: spr━¶﻿— */() & 0xFF][j];
            int l;
            spracfa spracfax;
            if ((l = aint[j]) < 0) {
               int i1;
               int j1;
               int k1;
               byte b0;
               l = -((j1 = (i1 = -l) + (k >> 1)) >= k ? (k1 = j1 / k) : (b0 = (byte)0));
               spracfax = spracfa;
            } else if ((l = l + (k >> 1)) >= k) {
               l /= k;
               spracfax = spracfa;
            } else {
               l = 0;
               spracfax = spracfa;
            }

            short[] ashort = spracfax.spr_u2476__u2516_/* $VF was: spr⑶┖ */()[i].spr_u2534__u00AE_/* $VF was: spr┴® */();
            int j2 = j;
            short short1 = (short)l;
            j++;
            ashort[j2] = short1;
         }
      }

      return spracfa.spr_u2476__u2516_/* $VF was: spr⑶┖ */();
   }

   private static int[] spr_u2444__u00A7__uFEFF__u2014_(int[] arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = com.spire.presentation.packages.sprnafa.spr_u201C_;
      int recoveredValue2 = (recoveredValue1 - 1);
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (int)(recoveredValue0);
      int recoveredValue5 = (int)(recoveredValue3);
      int recoveredValue6 = (int)(recoveredValue2);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 < 0) {
            int recoveredValue8 = 0;
            int recoveredValue9 = com.spire.presentation.packages.sprnafa.spr_u201C_;
            int recoveredValue10 = (recoveredValue9 - 1);
            int recoveredValue11 = recoveredValue10;
            int recoveredValue12 = (int)(recoveredValue8);
            int recoveredValue13 = (int)(recoveredValue11);
            int recoveredValue14 = (int)(recoveredValue10);
            looprecoveredValue15: while (true) {
               if (recoveredValue14 < 0) {
                  return (int[])(arg0);
               } else {
                  int recoveredValue16 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue17 = (recoveredValue16 * 0);
                  int recoveredValue18 = (recoveredValue12 + recoveredValue17);
                  int recoveredValue19 = arg0[recoveredValue18];
                  int recoveredValue20 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue21 = (recoveredValue20 * 7);
                  int recoveredValue22 = (recoveredValue12 + recoveredValue21);
                  int recoveredValue23 = arg0[recoveredValue22];
                  int recoveredValue24 = (recoveredValue19 + recoveredValue23);
                  int recoveredValue25 = recoveredValue24;
                  int recoveredValue26 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue27 = (recoveredValue26 * 0);
                  int recoveredValue28 = (recoveredValue12 + recoveredValue27);
                  int recoveredValue29 = arg0[recoveredValue28];
                  int recoveredValue30 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue31 = (recoveredValue30 * 7);
                  int recoveredValue32 = (recoveredValue12 + recoveredValue31);
                  int recoveredValue33 = arg0[recoveredValue32];
                  int recoveredValue34 = (recoveredValue29 - recoveredValue33);
                  int recoveredValue35 = recoveredValue34;
                  int recoveredValue36 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue37 = (recoveredValue36 * 1);
                  int recoveredValue38 = (recoveredValue12 + recoveredValue37);
                  int recoveredValue39 = arg0[recoveredValue38];
                  int recoveredValue40 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue41 = (recoveredValue40 * 6);
                  int recoveredValue42 = (recoveredValue12 + recoveredValue41);
                  int recoveredValue43 = arg0[recoveredValue42];
                  int recoveredValue44 = (recoveredValue39 + recoveredValue43);
                  int recoveredValue45 = recoveredValue44;
                  int recoveredValue46 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue47 = (recoveredValue46 * 1);
                  int recoveredValue48 = (recoveredValue12 + recoveredValue47);
                  int recoveredValue49 = arg0[recoveredValue48];
                  int recoveredValue50 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue51 = (recoveredValue50 * 6);
                  int recoveredValue52 = (recoveredValue12 + recoveredValue51);
                  int recoveredValue53 = arg0[recoveredValue52];
                  int recoveredValue54 = (recoveredValue49 - recoveredValue53);
                  int recoveredValue55 = recoveredValue54;
                  int recoveredValue56 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue57 = (recoveredValue56 * 2);
                  int recoveredValue58 = (recoveredValue12 + recoveredValue57);
                  int recoveredValue59 = arg0[recoveredValue58];
                  int recoveredValue60 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue61 = (recoveredValue60 * 5);
                  int recoveredValue62 = (recoveredValue12 + recoveredValue61);
                  int recoveredValue63 = arg0[recoveredValue62];
                  int recoveredValue64 = (recoveredValue59 + recoveredValue63);
                  int recoveredValue65 = recoveredValue64;
                  int recoveredValue66 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue67 = (recoveredValue66 * 2);
                  int recoveredValue68 = (recoveredValue12 + recoveredValue67);
                  int recoveredValue69 = arg0[recoveredValue68];
                  int recoveredValue70 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue71 = (recoveredValue70 * 5);
                  int recoveredValue72 = (recoveredValue12 + recoveredValue71);
                  int recoveredValue73 = arg0[recoveredValue72];
                  int recoveredValue74 = (recoveredValue69 - recoveredValue73);
                  int recoveredValue75 = recoveredValue74;
                  int recoveredValue76 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue77 = (recoveredValue76 * 3);
                  int recoveredValue78 = (recoveredValue12 + recoveredValue77);
                  int recoveredValue79 = arg0[recoveredValue78];
                  int recoveredValue80 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue81 = (recoveredValue80 * 4);
                  int recoveredValue82 = (recoveredValue12 + recoveredValue81);
                  int recoveredValue83 = arg0[recoveredValue82];
                  int recoveredValue84 = (recoveredValue79 + recoveredValue83);
                  int recoveredValue85 = recoveredValue84;
                  int recoveredValue86 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue87 = (recoveredValue86 * 3);
                  int recoveredValue88 = (recoveredValue12 + recoveredValue87);
                  int recoveredValue89 = arg0[recoveredValue88];
                  int recoveredValue90 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue91 = (recoveredValue90 * 4);
                  int recoveredValue92 = (recoveredValue12 + recoveredValue91);
                  int recoveredValue93 = arg0[recoveredValue92];
                  int recoveredValue94 = (recoveredValue89 - recoveredValue93);
                  int recoveredValue95 = recoveredValue94;
                  int recoveredValue96 = (recoveredValue25 + recoveredValue85);
                  int recoveredValue97 = recoveredValue96;
                  int recoveredValue98 = (recoveredValue25 - recoveredValue85);
                  int recoveredValue99 = recoveredValue98;
                  int recoveredValue100 = (recoveredValue45 + recoveredValue65);
                  int recoveredValue101 = recoveredValue100;
                  int recoveredValue102 = (recoveredValue45 - recoveredValue65);
                  int recoveredValue103 = recoveredValue102;
                  int recoveredValue104 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue105 = (recoveredValue104 * 0);
                  int recoveredValue106 = (recoveredValue12 + recoveredValue105);
                  int recoveredValue107 = (recoveredValue97 + recoveredValue101);
                  int recoveredValue108 = com.spire.presentation.packages.sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_((int)(recoveredValue107), (int)(2));
                  arg0[recoveredValue106] = recoveredValue108;
                  int recoveredValue109 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue110 = (recoveredValue109 * 4);
                  int recoveredValue111 = (recoveredValue12 + recoveredValue110);
                  int recoveredValue112 = (recoveredValue97 - recoveredValue101);
                  int recoveredValue113 = com.spire.presentation.packages.sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_((int)(recoveredValue112), (int)(2));
                  arg0[recoveredValue111] = recoveredValue113;
                  int recoveredValue114 = (recoveredValue103 + recoveredValue99);
                  int recoveredValue115 = (recoveredValue114 * 4433);
                  int recoveredValue116 = recoveredValue115;
                  int recoveredValue117 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue118 = (recoveredValue117 * 2);
                  int recoveredValue119 = (recoveredValue12 + recoveredValue118);
                  int recoveredValue120 = (recoveredValue99 * 6270);
                  int recoveredValue121 = (recoveredValue116 + recoveredValue120);
                  int recoveredValue122 = com.spire.presentation.packages.sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_((int)(recoveredValue121), (int)(15));
                  arg0[recoveredValue119] = recoveredValue122;
                  int recoveredValue123 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue124 = (recoveredValue123 * 6);
                  int recoveredValue125 = (recoveredValue12 + recoveredValue124);
                  int recoveredValue126 = (recoveredValue103 * -15137);
                  int recoveredValue127 = (recoveredValue116 + recoveredValue126);
                  int recoveredValue128 = com.spire.presentation.packages.sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_((int)(recoveredValue127), (int)(15));
                  arg0[recoveredValue125] = recoveredValue128;
                  int recoveredValue129 = (recoveredValue95 + recoveredValue35);
                  int recoveredValue130 = recoveredValue129;
                  int recoveredValue131 = (recoveredValue75 + recoveredValue55);
                  int recoveredValue132 = recoveredValue131;
                  int recoveredValue133 = (recoveredValue95 + recoveredValue55);
                  int recoveredValue134 = recoveredValue133;
                  int recoveredValue135 = (recoveredValue75 + recoveredValue35);
                  int recoveredValue136 = recoveredValue135;
                  int recoveredValue137 = (recoveredValue134 + recoveredValue136);
                  int recoveredValue138 = (recoveredValue137 * 9633);
                  int recoveredValue139 = recoveredValue138;
                  int recoveredValue140 = (recoveredValue95 * 2446);
                  int recoveredValue141 = recoveredValue140;
                  int recoveredValue142 = (recoveredValue75 * 16819);
                  int recoveredValue143 = recoveredValue142;
                  int recoveredValue144 = (recoveredValue55 * 25172);
                  int recoveredValue145 = recoveredValue144;
                  int recoveredValue146 = (recoveredValue35 * 12299);
                  int recoveredValue147 = recoveredValue146;
                  int recoveredValue148 = (recoveredValue130 * -7373);
                  int recoveredValue149 = recoveredValue148;
                  int recoveredValue150 = (recoveredValue132 * -20995);
                  int recoveredValue151 = recoveredValue150;
                  int recoveredValue152 = (recoveredValue134 * -16069);
                  int recoveredValue153 = recoveredValue152;
                  int recoveredValue154 = (recoveredValue136 * -3196);
                  int recoveredValue155 = recoveredValue154;
                  int recoveredValue156 = (recoveredValue153 + recoveredValue139);
                  int recoveredValue157 = recoveredValue156;
                  int recoveredValue158 = (recoveredValue155 + recoveredValue139);
                  int recoveredValue159 = recoveredValue158;
                  int recoveredValue160 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue161 = (recoveredValue160 * 7);
                  int recoveredValue162 = (recoveredValue12 + recoveredValue161);
                  int recoveredValue163 = (recoveredValue141 + recoveredValue149);
                  int recoveredValue164 = (recoveredValue163 + recoveredValue157);
                  int recoveredValue165 = com.spire.presentation.packages.sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_((int)(recoveredValue164), (int)(15));
                  arg0[recoveredValue162] = recoveredValue165;
                  int recoveredValue166 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue167 = (recoveredValue166 * 5);
                  int recoveredValue168 = (recoveredValue12 + recoveredValue167);
                  int recoveredValue169 = (recoveredValue143 + recoveredValue151);
                  int recoveredValue170 = (recoveredValue169 + recoveredValue159);
                  int recoveredValue171 = com.spire.presentation.packages.sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_((int)(recoveredValue170), (int)(15));
                  arg0[recoveredValue168] = recoveredValue171;
                  int recoveredValue172 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue173 = (recoveredValue172 * 3);
                  int recoveredValue174 = (recoveredValue12 + recoveredValue173);
                  int recoveredValue175 = (recoveredValue145 + recoveredValue151);
                  int recoveredValue176 = (recoveredValue175 + recoveredValue157);
                  int recoveredValue177 = com.spire.presentation.packages.sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_((int)(recoveredValue176), (int)(15));
                  arg0[recoveredValue174] = recoveredValue177;
                  int recoveredValue178 = com.spire.presentation.packages.sprnafa.spr_u201C_;
                  int recoveredValue179 = (recoveredValue178 * 1);
                  int recoveredValue180 = (recoveredValue12 + recoveredValue179);
                  int recoveredValue181 = (recoveredValue147 + recoveredValue149);
                  int recoveredValue182 = (recoveredValue181 + recoveredValue159);
                  int recoveredValue183 = com.spire.presentation.packages.sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_((int)(recoveredValue182), (int)(15));
                  int recoveredValue184 = recoveredValue12 + (1);
                  arg0[recoveredValue180] = recoveredValue183;
                  int recoveredValue185 = recoveredValue13 + (-1);
                  int recoveredValue186 = (int)(recoveredValue184);
                  int recoveredValue187 = (int)(recoveredValue185);
                  int recoveredValue188 = (int)(recoveredValue185);
                  recoveredValue12 = recoveredValue186;
                  recoveredValue13 = recoveredValue187;
                  recoveredValue14 = recoveredValue188;
                  continue looprecoveredValue15;
               }
            }
         } else {
            int recoveredValue189 = (recoveredValue4 + 0);
            int recoveredValue190 = arg0[recoveredValue189];
            int recoveredValue191 = (recoveredValue4 + 7);
            int recoveredValue192 = arg0[recoveredValue191];
            int recoveredValue193 = (recoveredValue190 + recoveredValue192);
            int recoveredValue194 = recoveredValue193;
            int recoveredValue195 = (recoveredValue4 + 0);
            int recoveredValue196 = arg0[recoveredValue195];
            int recoveredValue197 = (recoveredValue4 + 7);
            int recoveredValue198 = arg0[recoveredValue197];
            int recoveredValue199 = (recoveredValue196 - recoveredValue198);
            int recoveredValue200 = recoveredValue199;
            int recoveredValue201 = (recoveredValue4 + 1);
            int recoveredValue202 = arg0[recoveredValue201];
            int recoveredValue203 = (recoveredValue4 + 6);
            int recoveredValue204 = arg0[recoveredValue203];
            int recoveredValue205 = (recoveredValue202 + recoveredValue204);
            int recoveredValue206 = recoveredValue205;
            int recoveredValue207 = (recoveredValue4 + 1);
            int recoveredValue208 = arg0[recoveredValue207];
            int recoveredValue209 = (recoveredValue4 + 6);
            int recoveredValue210 = arg0[recoveredValue209];
            int recoveredValue211 = (recoveredValue208 - recoveredValue210);
            int recoveredValue212 = recoveredValue211;
            int recoveredValue213 = (recoveredValue4 + 2);
            int recoveredValue214 = arg0[recoveredValue213];
            int recoveredValue215 = (recoveredValue4 + 5);
            int recoveredValue216 = arg0[recoveredValue215];
            int recoveredValue217 = (recoveredValue214 + recoveredValue216);
            int recoveredValue218 = recoveredValue217;
            int recoveredValue219 = (recoveredValue4 + 2);
            int recoveredValue220 = arg0[recoveredValue219];
            int recoveredValue221 = (recoveredValue4 + 5);
            int recoveredValue222 = arg0[recoveredValue221];
            int recoveredValue223 = (recoveredValue220 - recoveredValue222);
            int recoveredValue224 = recoveredValue223;
            int recoveredValue225 = (recoveredValue4 + 3);
            int recoveredValue226 = arg0[recoveredValue225];
            int recoveredValue227 = (recoveredValue4 + 4);
            int recoveredValue228 = arg0[recoveredValue227];
            int recoveredValue229 = (recoveredValue226 + recoveredValue228);
            int recoveredValue230 = recoveredValue229;
            int recoveredValue231 = (recoveredValue4 + 3);
            int recoveredValue232 = arg0[recoveredValue231];
            int recoveredValue233 = (recoveredValue4 + 4);
            int recoveredValue234 = arg0[recoveredValue233];
            int recoveredValue235 = (recoveredValue232 - recoveredValue234);
            int recoveredValue236 = recoveredValue235;
            int recoveredValue237 = (recoveredValue194 + recoveredValue230);
            int recoveredValue238 = recoveredValue237;
            int recoveredValue239 = (recoveredValue194 - recoveredValue230);
            int recoveredValue240 = recoveredValue239;
            int recoveredValue241 = (recoveredValue206 + recoveredValue218);
            int recoveredValue242 = recoveredValue241;
            int recoveredValue243 = (recoveredValue206 - recoveredValue218);
            int recoveredValue244 = recoveredValue243;
            int recoveredValue245 = (recoveredValue4 + 0);
            int recoveredValue246 = (recoveredValue238 + recoveredValue242);
            int recoveredValue247 = (recoveredValue246 << 2);
            arg0[recoveredValue245] = recoveredValue247;
            int recoveredValue248 = (recoveredValue4 + 4);
            int recoveredValue249 = (recoveredValue238 - recoveredValue242);
            int recoveredValue250 = (recoveredValue249 << 2);
            arg0[recoveredValue248] = recoveredValue250;
            int recoveredValue251 = (recoveredValue244 + recoveredValue240);
            int recoveredValue252 = (recoveredValue251 * 4433);
            int recoveredValue253 = recoveredValue252;
            int recoveredValue254 = (recoveredValue4 + 2);
            int recoveredValue255 = (recoveredValue240 * 6270);
            int recoveredValue256 = (recoveredValue253 + recoveredValue255);
            int recoveredValue257 = com.spire.presentation.packages.sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_((int)(recoveredValue256), (int)(11));
            arg0[recoveredValue254] = recoveredValue257;
            int recoveredValue258 = (recoveredValue4 + 6);
            int recoveredValue259 = (recoveredValue244 * -15137);
            int recoveredValue260 = (recoveredValue253 + recoveredValue259);
            int recoveredValue261 = com.spire.presentation.packages.sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_((int)(recoveredValue260), (int)(11));
            arg0[recoveredValue258] = recoveredValue261;
            int recoveredValue262 = (recoveredValue236 + recoveredValue200);
            int recoveredValue263 = recoveredValue262;
            int recoveredValue264 = (recoveredValue224 + recoveredValue212);
            int recoveredValue265 = recoveredValue264;
            int recoveredValue266 = (recoveredValue236 + recoveredValue212);
            int recoveredValue267 = recoveredValue266;
            int recoveredValue268 = (recoveredValue224 + recoveredValue200);
            int recoveredValue269 = recoveredValue268;
            int recoveredValue270 = (recoveredValue267 + recoveredValue269);
            int recoveredValue271 = (recoveredValue270 * 9633);
            int recoveredValue272 = recoveredValue271;
            int recoveredValue273 = (recoveredValue236 * 2446);
            int recoveredValue274 = recoveredValue273;
            int recoveredValue275 = (recoveredValue224 * 16819);
            int recoveredValue276 = recoveredValue275;
            int recoveredValue277 = (recoveredValue212 * 25172);
            int recoveredValue278 = recoveredValue277;
            int recoveredValue279 = (recoveredValue200 * 12299);
            int recoveredValue280 = recoveredValue279;
            int recoveredValue281 = (recoveredValue263 * -7373);
            int recoveredValue282 = recoveredValue281;
            int recoveredValue283 = (recoveredValue265 * -20995);
            int recoveredValue284 = recoveredValue283;
            int recoveredValue285 = (recoveredValue267 * -16069);
            int recoveredValue286 = recoveredValue285;
            int recoveredValue287 = (recoveredValue269 * -3196);
            int recoveredValue288 = recoveredValue287;
            int recoveredValue289 = (recoveredValue286 + recoveredValue272);
            int recoveredValue290 = recoveredValue289;
            int recoveredValue291 = (recoveredValue288 + recoveredValue272);
            int recoveredValue292 = recoveredValue291;
            int recoveredValue293 = (recoveredValue4 + 7);
            int recoveredValue294 = (recoveredValue274 + recoveredValue282);
            int recoveredValue295 = (recoveredValue294 + recoveredValue290);
            int recoveredValue296 = com.spire.presentation.packages.sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_((int)(recoveredValue295), (int)(11));
            arg0[recoveredValue293] = recoveredValue296;
            int recoveredValue297 = (recoveredValue4 + 5);
            int recoveredValue298 = (recoveredValue276 + recoveredValue284);
            int recoveredValue299 = (recoveredValue298 + recoveredValue292);
            int recoveredValue300 = com.spire.presentation.packages.sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_((int)(recoveredValue299), (int)(11));
            arg0[recoveredValue297] = recoveredValue300;
            int recoveredValue301 = (recoveredValue4 + 3);
            int recoveredValue302 = (recoveredValue278 + recoveredValue284);
            int recoveredValue303 = (recoveredValue302 + recoveredValue290);
            int recoveredValue304 = com.spire.presentation.packages.sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_((int)(recoveredValue303), (int)(11));
            arg0[recoveredValue301] = recoveredValue304;
            int recoveredValue305 = (recoveredValue4 + 1);
            int recoveredValue306 = (recoveredValue280 + recoveredValue282);
            int recoveredValue307 = (recoveredValue306 + recoveredValue292);
            int recoveredValue308 = com.spire.presentation.packages.sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_((int)(recoveredValue307), (int)(11));
            arg0[recoveredValue305] = recoveredValue308;
            int recoveredValue309 = recoveredValue5 + (-1);
            int recoveredValue310 = com.spire.presentation.packages.sprnafa.spr_u201C_;
            int recoveredValue311 = (recoveredValue4 + recoveredValue310);
            int recoveredValue312 = recoveredValue311;
            int recoveredValue313 = (int)(recoveredValue312);
            int recoveredValue314 = (int)(recoveredValue309);
            int recoveredValue315 = (int)(recoveredValue309);
            recoveredValue4 = recoveredValue313;
            recoveredValue5 = recoveredValue314;
            recoveredValue6 = recoveredValue315;
            continue looprecoveredValue7;
         }
      }
   }
}
