package com.spire.presentation.packages;

@sprtea
public class sprapp {
   private static int spr_u2122_ = 0;
   private boolean spr_u2021_;
   private static int spr_u2022_ = 2;
   private long[] spr_u00AE_;
   private boolean spr_u00A9_;
   private boolean spr_u2019_;
   private boolean spr_u00B6_;
   private static int spr_u201C_ = 3;
   private static int[] spr_u2018_;
   private static int spr_u2020_ = 4;
   private static long[] spr_u2026_;
   private static int spr_u203C_ = 1;
   private boolean spr_u201D_;
   private int spr_u2031_;

   static {
      byte b0 = 5;
      int[][] aint4 = new int[5][];
      boolean flag = true;
      int[] aint2 = new int[2];
      boolean flag1 = true;
      aint2[0] = 0;
      aint2[1] = 16;
      aint4[0] = aint2;
      int[] aint3 = new int[2];
      flag1 = true;
      aint3[0] = 16;
      aint3[1] = 1;
      aint4[1] = aint3;
      int[] aint5 = new int[2];
      boolean flag2 = true;
      aint5[0] = 17;
      aint5[1] = 7;
      aint4[2] = aint5;
      aint5 = new int[2];
      flag2 = true;
      aint5[0] = 24;
      aint5[1] = 8;
      aint4[3] = aint5;
      aint5 = new int[2];
      flag2 = true;
      aint5[0] = 32;
      aint5[1] = 32;
      aint4[4] = aint5;
      int[][] aint = aint4;
      long[] along = new long[b0];
      flag = true;
      spr_u2026_ = along;
      int[] aint1 = new int[b0];
      flag = true;
      spr_u2018_ = aint1;
      int i = 0;

      int j;
      for (int k1 = j = 0; k1 < b0; k1 = j) {
         int k = aint[j][0];
         int l = aint[j][1];
         int i1 = 64 - (k + l);
         long j1 = (1L << l) - 1L << i1;
         spr_u2026_[j] = j1;
         spr_u2018_[j] = i1;
         j++;
         i = k + l;
      }
   }

   public static boolean spr_u2580__u252A_/* $VF was: spr▀┪ */(char i) {
      return i == 8234 || i == 8235 || i == 8237 || i == 8238 || i == 8236;
   }

   public static sprnnp[] spr_u2586__u252A_/* $VF was: spr▆┪ */(String s, boolean i) {
      sprzpp[] asprzpp = new sprzpp[1];
      boolean flag = true;
      boolean flag1 = false;
      asprzpp[0] = new sprzpp(s);
      return spr_u201C__u2523_/* $VF was: spr“┣ */(asprzpp, (boolean)i, false, false);
   }

   public static com.spire.presentation.packages.sprnnp[] spr_u201C__u2523_(com.spire.presentation.packages.sprzpp[] arg0, boolean arg1, boolean arg2, boolean arg3) {
      com.spire.presentation.packages.sprapp recoveredValue1 = new com.spire.presentation.packages.sprapp((com.spire.presentation.packages.sprzpp[])(arg0), (boolean)(arg1), (boolean)(arg2), (boolean)(arg3));
      recoveredValue1.spr_u322B__u20E1__u252A_();
      com.spire.presentation.packages.sprnnp[] recoveredValue2 = recoveredValue1.spr_u251A__u222D_();
      return (com.spire.presentation.packages.sprnnp[])(recoveredValue2);
   }


   private sprapp(com.spire.presentation.packages.sprzpp[] arg0, boolean arg1, boolean arg2, boolean arg3) {
      super();
      this.spr_u201D_ = arg2;
      this.spr_u2019_ = arg3;
      if ((arg1 ? 1 : 0) != 0) {
         this.spr_u2031_ = 1;
         boolean recoveredValue0 = ((com.spire.presentation.packages.sprapp)(this)).spr_u201D_;
         if ((recoveredValue0 ? 1 : 0) == 0) {
            int recoveredValue1 = 0;
            this.spr_u21C7__u2523_((com.spire.presentation.packages.sprzpp[])(arg0), (boolean)(((recoveredValue1 & 1) != 0)));
            return;
         } else {
            if ((arg1 ? 1 : 0) == 0) {
               int recoveredValue2 = 0;
               this.spr_u21C7__u2523_((com.spire.presentation.packages.sprzpp[])(arg0), (boolean)(((recoveredValue2 & 1) != 0)));
               return;
            } else {
               int recoveredValue3 = 1;
               this.spr_u21C7__u2523_((com.spire.presentation.packages.sprzpp[])(arg0), (boolean)(((recoveredValue3 & 1) != 0)));
               return;
            }
         }
      } else {
         boolean recoveredValue4 = ((com.spire.presentation.packages.sprapp)(this)).spr_u201D_;
         if ((recoveredValue4 ? 1 : 0) == 0) {
            this.spr_u2031_ = 0;
            boolean recoveredValue5 = ((com.spire.presentation.packages.sprapp)(this)).spr_u201D_;
            if ((recoveredValue5 ? 1 : 0) == 0) {
               int recoveredValue6 = 0;
               this.spr_u21C7__u2523_((com.spire.presentation.packages.sprzpp[])(arg0), (boolean)(((recoveredValue6 & 1) != 0)));
               return;
            } else {
               if ((arg1 ? 1 : 0) == 0) {
                  int recoveredValue7 = 0;
                  this.spr_u21C7__u2523_((com.spire.presentation.packages.sprzpp[])(arg0), (boolean)(((recoveredValue7 & 1) != 0)));
                  return;
               } else {
                  int recoveredValue8 = 1;
                  this.spr_u21C7__u2523_((com.spire.presentation.packages.sprzpp[])(arg0), (boolean)(((recoveredValue8 & 1) != 0)));
                  return;
               }
            }
         } else {
            this.spr_u2031_ = 1;
            boolean recoveredValue9 = ((com.spire.presentation.packages.sprapp)(this)).spr_u201D_;
            if ((recoveredValue9 ? 1 : 0) == 0) {
               int recoveredValue10 = 0;
               this.spr_u21C7__u2523_((com.spire.presentation.packages.sprzpp[])(arg0), (boolean)(((recoveredValue10 & 1) != 0)));
               return;
            } else {
               if ((arg1 ? 1 : 0) == 0) {
                  int recoveredValue11 = 0;
                  this.spr_u21C7__u2523_((com.spire.presentation.packages.sprzpp[])(arg0), (boolean)(((recoveredValue11 & 1) != 0)));
                  return;
               } else {
                  int recoveredValue12 = 1;
                  this.spr_u21C7__u2523_((com.spire.presentation.packages.sprzpp[])(arg0), (boolean)(((recoveredValue12 & 1) != 0)));
                  return;
               }
            }
         }
      }
   }

   private void spr_u21C7__u2523_(com.spire.presentation.packages.sprzpp[] arg0, boolean arg1) {
      int[] recoveredValue0 = new int[0];
      int[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = 0;
      int[] recoveredValue4 = (int[])(recoveredValue1);
      int recoveredValue5 = (int)(recoveredValue2);
      int recoveredValue6 = (int)(recoveredValue3);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         int recoveredValue9 = arg0.length;
         if (recoveredValue7 >= recoveredValue9) {
            char[] recoveredValue10 = com.spire.presentation.packages.sprapp.spr_u232B__u2523_((int[])(recoveredValue4));
            int recoveredValue11 = recoveredValue10.length;
            int recoveredValue12 = (recoveredValue5 + recoveredValue11);
            int recoveredValue13 = recoveredValue12;
            long[] recoveredValue14 = new long[recoveredValue13];
            ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_ = recoveredValue14;
            int[] recoveredValue15 = new int[0];
            int[] recoveredValue16 = recoveredValue15;
            int recoveredValue17 = 0;
            int recoveredValue18 = 0;
            int[] recoveredValue19 = (int[])(recoveredValue16);
            int recoveredValue20 = (int)(recoveredValue17);
            int recoveredValue21 = (int)(recoveredValue18);
            int recoveredValue22 = (int)(0);
            looprecoveredValue23: while (true) {
               int recoveredValue24 = arg0.length;
               if (recoveredValue22 >= recoveredValue24) {
                  char[] recoveredValue25 = com.spire.presentation.packages.sprapp.spr_u232B__u2523_((int[])(recoveredValue19));
                  char[] recoveredValue26 = recoveredValue25;
                  int recoveredValue27 = recoveredValue25.length;
                  int recoveredValue28 = recoveredValue27;
                  int recoveredValue29 = 0;
                  int recoveredValue30 = (int)(recoveredValue20);
                  int recoveredValue31 = (int)(recoveredValue29);
                  int recoveredValue32 = (int)(0);
                  looprecoveredValue33: while (true) {
                     if (recoveredValue32 >= recoveredValue28) {
                        return;
                     } else {
                        char recoveredValue34 = recoveredValue26[recoveredValue31];
                        char recoveredValue35 = recoveredValue34;
                        int recoveredValue36 = arg0.length;
                        int recoveredValue37 = recoveredValue30 + (1);
                        int recoveredValue38 = (recoveredValue36 - 1);
                        this.spr_u2504__u252A_((int)(recoveredValue30), (char)(recoveredValue35), (int)(recoveredValue38));
                        int recoveredValue39 = recoveredValue31 + (1);
                        int recoveredValue40 = (int)(recoveredValue37);
                        int recoveredValue41 = (int)(recoveredValue39);
                        int recoveredValue42 = (int)(recoveredValue39);
                        recoveredValue30 = recoveredValue40;
                        recoveredValue31 = recoveredValue41;
                        recoveredValue32 = recoveredValue42;
                        continue looprecoveredValue33;
                     }
                  }
               } else {
                  if ((arg1 ? 1 : 0) == 0) {
                     int recoveredValue43 = recoveredValue21;
                     com.spire.presentation.packages.sprzpp recoveredValue44 = arg0[recoveredValue43];
                     com.spire.presentation.packages.sprzpp recoveredValue45 = recoveredValue44;
                     int[] recoveredValue46 = ((com.spire.presentation.packages.sprzpp)(recoveredValue45)).spr_u2153__u2013_();
                     char[] recoveredValue47 = com.spire.presentation.packages.sprapp.spr_u2553__u252A_((int[])(recoveredValue19), (int[])(recoveredValue46));
                     char[] recoveredValue48 = recoveredValue47;
                     int recoveredValue49 = recoveredValue47.length;
                     int recoveredValue50 = recoveredValue49;
                     int recoveredValue51 = 0;
                     int recoveredValue52 = (int)(recoveredValue20);
                     int recoveredValue53 = (int)(recoveredValue51);
                     int recoveredValue54 = (int)(0);
                     looprecoveredValue55: while (true) {
                        if (recoveredValue54 >= recoveredValue50) {
                           int[] recoveredValue56 = ((com.spire.presentation.packages.sprzpp)(recoveredValue45)).spr_u2153__u2013_();
                           int[] recoveredValue57 = recoveredValue56;
                           int recoveredValue58 = 0;
                           int recoveredValue59 = (int)(recoveredValue52);
                           int recoveredValue60 = (int)(recoveredValue58);
                           int recoveredValue61 = (int)(0);
                           looprecoveredValue62: while (true) {
                              java.lang.String recoveredValue63 = ((com.spire.presentation.packages.sprzpp)(recoveredValue45)).spr_u2523__u00AC_();
                              int recoveredValue64 = ((java.lang.String)(recoveredValue63)).length();
                              if (recoveredValue61 >= recoveredValue64) {
                                 int recoveredValue65 = recoveredValue21 + (1);
                                 int[] recoveredValue66 = (int[])(recoveredValue57);
                                 int recoveredValue67 = (int)(recoveredValue59);
                                 int recoveredValue68 = (int)(recoveredValue65);
                                 int recoveredValue69 = (int)(recoveredValue65);
                                 recoveredValue19 = recoveredValue66;
                                 recoveredValue20 = recoveredValue67;
                                 recoveredValue21 = recoveredValue68;
                                 recoveredValue22 = recoveredValue69;
                                 continue looprecoveredValue23;
                              } else {
                                 java.lang.String recoveredValue70 = ((com.spire.presentation.packages.sprzpp)(recoveredValue45)).spr_u2523__u00AC_();
                                 int recoveredValue71 = recoveredValue59 + (1);
                                 char recoveredValue72 = ((java.lang.String)(recoveredValue70)).charAt((int)(recoveredValue60));
                                 this.spr_u2504__u252A_((int)(recoveredValue59), (char)(recoveredValue72), (int)(recoveredValue43));
                                 int recoveredValue73 = recoveredValue60 + (1);
                                 int recoveredValue74 = (int)(recoveredValue71);
                                 int recoveredValue75 = (int)(recoveredValue73);
                                 int recoveredValue76 = (int)(recoveredValue73);
                                 recoveredValue59 = recoveredValue74;
                                 recoveredValue60 = recoveredValue75;
                                 recoveredValue61 = recoveredValue76;
                                 continue looprecoveredValue62;
                              }
                           }
                        } else {
                           char recoveredValue77 = recoveredValue48[recoveredValue53];
                           char recoveredValue78 = recoveredValue77;
                           int recoveredValue79 = recoveredValue52 + (1);
                           this.spr_u2504__u252A_((int)(recoveredValue52), (char)(recoveredValue78), (int)(recoveredValue43));
                           int recoveredValue80 = recoveredValue53 + (1);
                           int recoveredValue81 = (int)(recoveredValue79);
                           int recoveredValue82 = (int)(recoveredValue80);
                           int recoveredValue83 = (int)(recoveredValue80);
                           recoveredValue52 = recoveredValue81;
                           recoveredValue53 = recoveredValue82;
                           recoveredValue54 = recoveredValue83;
                           continue looprecoveredValue55;
                        }
                     }
                  } else {
                     int recoveredValue84 = arg0.length;
                     int recoveredValue85 = (recoveredValue84 - recoveredValue21);
                     int recoveredValue86 = (recoveredValue85 - 1);
                     int recoveredValue87 = recoveredValue86;
                     com.spire.presentation.packages.sprzpp recoveredValue88 = arg0[recoveredValue87];
                     com.spire.presentation.packages.sprzpp recoveredValue89 = recoveredValue88;
                     int[] recoveredValue90 = ((com.spire.presentation.packages.sprzpp)(recoveredValue89)).spr_u2153__u2013_();
                     char[] recoveredValue91 = com.spire.presentation.packages.sprapp.spr_u2553__u252A_((int[])(recoveredValue19), (int[])(recoveredValue90));
                     char[] recoveredValue92 = recoveredValue91;
                     int recoveredValue93 = recoveredValue91.length;
                     int recoveredValue94 = recoveredValue93;
                     int recoveredValue95 = 0;
                     int recoveredValue96 = (int)(recoveredValue20);
                     int recoveredValue97 = (int)(recoveredValue95);
                     int recoveredValue98 = (int)(0);
                     looprecoveredValue99: while (true) {
                        if (recoveredValue98 >= recoveredValue94) {
                           int[] recoveredValue100 = ((com.spire.presentation.packages.sprzpp)(recoveredValue89)).spr_u2153__u2013_();
                           int[] recoveredValue101 = recoveredValue100;
                           int recoveredValue102 = 0;
                           int recoveredValue103 = (int)(recoveredValue96);
                           int recoveredValue104 = (int)(recoveredValue102);
                           int recoveredValue105 = (int)(0);
                           looprecoveredValue106: while (true) {
                              java.lang.String recoveredValue107 = ((com.spire.presentation.packages.sprzpp)(recoveredValue89)).spr_u2523__u00AC_();
                              int recoveredValue108 = ((java.lang.String)(recoveredValue107)).length();
                              if (recoveredValue105 >= recoveredValue108) {
                                 int recoveredValue109 = recoveredValue21 + (1);
                                 int[] recoveredValue110 = (int[])(recoveredValue101);
                                 int recoveredValue111 = (int)(recoveredValue103);
                                 int recoveredValue112 = (int)(recoveredValue109);
                                 int recoveredValue113 = (int)(recoveredValue109);
                                 recoveredValue19 = recoveredValue110;
                                 recoveredValue20 = recoveredValue111;
                                 recoveredValue21 = recoveredValue112;
                                 recoveredValue22 = recoveredValue113;
                                 continue looprecoveredValue23;
                              } else {
                                 java.lang.String recoveredValue114 = ((com.spire.presentation.packages.sprzpp)(recoveredValue89)).spr_u2523__u00AC_();
                                 int recoveredValue115 = recoveredValue103 + (1);
                                 char recoveredValue116 = ((java.lang.String)(recoveredValue114)).charAt((int)(recoveredValue104));
                                 this.spr_u2504__u252A_((int)(recoveredValue103), (char)(recoveredValue116), (int)(recoveredValue87));
                                 int recoveredValue117 = recoveredValue104 + (1);
                                 int recoveredValue118 = (int)(recoveredValue115);
                                 int recoveredValue119 = (int)(recoveredValue117);
                                 int recoveredValue120 = (int)(recoveredValue117);
                                 recoveredValue103 = recoveredValue118;
                                 recoveredValue104 = recoveredValue119;
                                 recoveredValue105 = recoveredValue120;
                                 continue looprecoveredValue106;
                              }
                           }
                        } else {
                           char recoveredValue121 = recoveredValue92[recoveredValue97];
                           char recoveredValue122 = recoveredValue121;
                           int recoveredValue123 = recoveredValue96 + (1);
                           this.spr_u2504__u252A_((int)(recoveredValue96), (char)(recoveredValue122), (int)(recoveredValue87));
                           int recoveredValue124 = recoveredValue97 + (1);
                           int recoveredValue125 = (int)(recoveredValue123);
                           int recoveredValue126 = (int)(recoveredValue124);
                           int recoveredValue127 = (int)(recoveredValue124);
                           recoveredValue96 = recoveredValue125;
                           recoveredValue97 = recoveredValue126;
                           recoveredValue98 = recoveredValue127;
                           continue looprecoveredValue99;
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprzpp recoveredValue128 = arg0[recoveredValue6];
            com.spire.presentation.packages.sprzpp recoveredValue129 = recoveredValue128;
            java.lang.String recoveredValue130 = ((com.spire.presentation.packages.sprzpp)(recoveredValue129)).spr_u2523__u00AC_();
            int recoveredValue131 = ((java.lang.String)(recoveredValue130)).length();
            int recoveredValue132 = (recoveredValue5 + recoveredValue131);
            int recoveredValue133 = recoveredValue132;
            int[] recoveredValue134 = ((com.spire.presentation.packages.sprzpp)(recoveredValue129)).spr_u2153__u2013_();
            char[] recoveredValue135 = com.spire.presentation.packages.sprapp.spr_u2553__u252A_((int[])(recoveredValue4), (int[])(recoveredValue134));
            int recoveredValue136 = recoveredValue135.length;
            int recoveredValue137 = (recoveredValue132 + recoveredValue136);
            int recoveredValue138 = recoveredValue137;
            int recoveredValue139 = recoveredValue6 + (1);
            int[] recoveredValue140 = ((com.spire.presentation.packages.sprzpp)(recoveredValue129)).spr_u2153__u2013_();
            int[] recoveredValue141 = recoveredValue140;
            int[] recoveredValue142 = (int[])(recoveredValue141);
            int recoveredValue143 = (int)(recoveredValue138);
            int recoveredValue144 = (int)(recoveredValue139);
            int recoveredValue145 = (int)(recoveredValue139);
            recoveredValue4 = recoveredValue142;
            recoveredValue5 = recoveredValue143;
            recoveredValue6 = recoveredValue144;
            recoveredValue7 = recoveredValue145;
            continue looprecoveredValue8;
         }
      }
   }

   private com.spire.presentation.packages.sprnnp[] spr_u251A__u222D_() {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00A9_;
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         com.spire.presentation.packages.sprnnp[] recoveredValue1 = new com.spire.presentation.packages.sprnnp[0];
         return (com.spire.presentation.packages.sprnnp[])(recoveredValue1);
      }
      com.spire.presentation.packages.sprwvn recoveredValue3 = new com.spire.presentation.packages.sprwvn();
      com.spire.presentation.packages.sprwvn recoveredValue4 = recoveredValue3;
      long[] recoveredValue5 = com.spire.presentation.packages.sprapp.spr_u2026_;
      int recoveredValue6 = com.spire.presentation.packages.sprapp.spr_u201C_;
      long recoveredValue7 = recoveredValue5[recoveredValue6];
      long[] recoveredValue8 = com.spire.presentation.packages.sprapp.spr_u2026_;
      int recoveredValue9 = com.spire.presentation.packages.sprapp.spr_u2020_;
      long recoveredValue10 = recoveredValue8[recoveredValue9];
      long recoveredValue11 = (recoveredValue7 | recoveredValue10);
      long[] recoveredValue12 = com.spire.presentation.packages.sprapp.spr_u2026_;
      int recoveredValue13 = com.spire.presentation.packages.sprapp.spr_u203C_;
      long recoveredValue14 = recoveredValue12[recoveredValue13];
      long recoveredValue15 = (recoveredValue11 | recoveredValue14);
      long recoveredValue16 = recoveredValue15;
      long recoveredValue17 = 0L;
      int recoveredValue18 = 0;
      java.lang.StringBuilder recoveredValue20 = new java.lang.StringBuilder();
      java.lang.StringBuilder recoveredValue21 = recoveredValue20;
      int recoveredValue22 = 0;
      long recoveredValue23 = (long)(recoveredValue17);
      int recoveredValue24 = (int)(recoveredValue18);
      int recoveredValue25 = (int)(recoveredValue22);
      int recoveredValue26 = (int)(0);
      looprecoveredValue27: while (true) {
         long[] recoveredValue28 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
         int recoveredValue29 = recoveredValue28.length;
         if (recoveredValue26 > recoveredValue29) {
            java.util.List recoveredValue30 = com.spire.presentation.packages.sprwvn.spr_u233C__u2510_((com.spire.presentation.packages.sprwvn)(recoveredValue4));
            java.util.ArrayList recoveredValue31 = (java.util.ArrayList)((java.lang.Object)(recoveredValue30));
            java.lang.Class recoveredValue32 = com.spire.presentation.packages.sprnnp.class;
            java.lang.Object[] recoveredValue33 = com.spire.presentation.packages.sprovja.spr_u2509__u2444__uFEFF__u2014_((java.util.ArrayList)(recoveredValue31), (java.lang.Class)(recoveredValue32));
            com.spire.presentation.packages.sprnnp[] recoveredValue34 = (com.spire.presentation.packages.sprnnp[])((java.lang.Object)(recoveredValue33));
            com.spire.presentation.packages.sprnnp[] recoveredValue35 = (com.spire.presentation.packages.sprnnp[])((java.lang.Object)(recoveredValue34));
            com.spire.presentation.packages.sprnnp[] recoveredValue36 = recoveredValue35;
            boolean recoveredValue37 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2019_;
            if ((recoveredValue37 ? 1 : 0) == 0) {
               return (com.spire.presentation.packages.sprnnp[])(recoveredValue36);
            } else {
               int recoveredValue38 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2031_;
               com.spire.presentation.packages.sprapp.spr_u2556__u252A_((com.spire.presentation.packages.sprnnp[])(recoveredValue36), (int)(recoveredValue38));
               return (com.spire.presentation.packages.sprnnp[])(recoveredValue36);
            }
         } else {
            long[] recoveredValue39 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
            int recoveredValue40 = recoveredValue39.length;
            if (recoveredValue25 >= recoveredValue40) {
               int recoveredValue41 = 65535;
               boolean recoveredValue42 = com.spire.presentation.packages.sprapp.spr_u2580__u252A_((char)((char)(recoveredValue41)));
               if ((recoveredValue42 ? 1 : 0) == 0) {
                  long[] recoveredValue43 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
                  int recoveredValue44 = recoveredValue43.length;
                  if (recoveredValue25 < recoveredValue44) {
                     long[] recoveredValue45 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
                     long recoveredValue46 = recoveredValue45[recoveredValue25];
                     long recoveredValue47 = (recoveredValue46 & recoveredValue16);
                     long recoveredValue48 = recoveredValue47;
                     int recoveredValue49 = (recoveredValue48 > recoveredValue23 ? 1 : recoveredValue48 == recoveredValue23 ? 0 : -1);
                     if (recoveredValue49 == 0) {
                        java.lang.StringBuilder recoveredValue50 = ((java.lang.StringBuilder)(recoveredValue21)).append((char)((char)(recoveredValue41)));
                        int recoveredValue51 = recoveredValue25 + (1);
                        long recoveredValue52 = (long)(recoveredValue23);
                        int recoveredValue53 = (int)(recoveredValue24);
                        int recoveredValue54 = (int)(recoveredValue51);
                        int recoveredValue55 = (int)(recoveredValue51);
                        recoveredValue23 = recoveredValue52;
                        recoveredValue24 = recoveredValue53;
                        recoveredValue25 = recoveredValue54;
                        recoveredValue26 = recoveredValue55;
                        continue looprecoveredValue27;
                     } else {
                        int recoveredValue56 = ((java.lang.StringBuilder)(recoveredValue21)).length();
                        if (recoveredValue56 <= 0) {
                           long recoveredValue57 = recoveredValue48;
                           int recoveredValue58 = recoveredValue25;
                           ((java.lang.StringBuilder)(recoveredValue21)).setLength((int)(0));
                           java.lang.StringBuilder recoveredValue59 = ((java.lang.StringBuilder)(recoveredValue21)).append((char)((char)(recoveredValue41)));
                           int recoveredValue60 = recoveredValue25 + (1);
                           long recoveredValue61 = (long)(recoveredValue57);
                           int recoveredValue62 = (int)(recoveredValue58);
                           int recoveredValue63 = (int)(recoveredValue60);
                           int recoveredValue64 = (int)(recoveredValue60);
                           recoveredValue23 = recoveredValue61;
                           recoveredValue24 = recoveredValue62;
                           recoveredValue25 = recoveredValue63;
                           recoveredValue26 = recoveredValue64;
                           continue looprecoveredValue27;
                        } else {
                           com.spire.presentation.packages.sprnnp recoveredValue69 = new com.spire.presentation.packages.sprnnp((java.lang.String)((((java.lang.StringBuilder)(recoveredValue21)).toString())), (int)((this.spr_u2327__u2523_((int)(recoveredValue24)))), (int)((this.spr_u2534__u252A_((int)(recoveredValue24)))));
                           com.spire.presentation.packages.sprnnp recoveredValue70 = recoveredValue69;
                           boolean recoveredValue71 = this.spr_u2109__u2522_((int)(recoveredValue24));
                           if ((recoveredValue71 ? 1 : 0) == 0) {
                              int recoveredValue72 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue4), (java.lang.Object)(recoveredValue70));
                              long recoveredValue73 = recoveredValue48;
                              int recoveredValue74 = recoveredValue25;
                              ((java.lang.StringBuilder)(recoveredValue21)).setLength((int)(0));
                              java.lang.StringBuilder recoveredValue75 = ((java.lang.StringBuilder)(recoveredValue21)).append((char)((char)(recoveredValue41)));
                              int recoveredValue76 = recoveredValue25 + (1);
                              long recoveredValue77 = (long)(recoveredValue73);
                              int recoveredValue78 = (int)(recoveredValue74);
                              int recoveredValue79 = (int)(recoveredValue76);
                              int recoveredValue80 = (int)(recoveredValue76);
                              recoveredValue23 = recoveredValue77;
                              recoveredValue24 = recoveredValue78;
                              recoveredValue25 = recoveredValue79;
                              recoveredValue26 = recoveredValue80;
                              continue looprecoveredValue27;
                           } else {
                              ((com.spire.presentation.packages.sprnnp)(recoveredValue70)).spr_u3180__u252A_((boolean)(((1 & 1) != 0)));
                              ((com.spire.presentation.packages.sprnnp)(recoveredValue70)).spr_u2243__u2523_((boolean)(((1 & 1) != 0)));
                              int recoveredValue81 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue4), (java.lang.Object)(recoveredValue70));
                              long recoveredValue82 = recoveredValue48;
                              int recoveredValue83 = recoveredValue25;
                              ((java.lang.StringBuilder)(recoveredValue21)).setLength((int)(0));
                              java.lang.StringBuilder recoveredValue84 = ((java.lang.StringBuilder)(recoveredValue21)).append((char)((char)(recoveredValue41)));
                              int recoveredValue85 = recoveredValue25 + (1);
                              long recoveredValue86 = (long)(recoveredValue82);
                              int recoveredValue87 = (int)(recoveredValue83);
                              int recoveredValue88 = (int)(recoveredValue85);
                              int recoveredValue89 = (int)(recoveredValue85);
                              recoveredValue23 = recoveredValue86;
                              recoveredValue24 = recoveredValue87;
                              recoveredValue25 = recoveredValue88;
                              recoveredValue26 = recoveredValue89;
                              continue looprecoveredValue27;
                           }
                        }
                     }
                  } else {
                     long recoveredValue90 = (recoveredValue23 ^ -1L);
                     long recoveredValue91 = recoveredValue90;
                     int recoveredValue92 = (recoveredValue91 > recoveredValue23 ? 1 : recoveredValue91 == recoveredValue23 ? 0 : -1);
                     if (recoveredValue92 == 0) {
                        java.lang.StringBuilder recoveredValue93 = ((java.lang.StringBuilder)(recoveredValue21)).append((char)((char)(recoveredValue41)));
                        int recoveredValue94 = recoveredValue25 + (1);
                        long recoveredValue95 = (long)(recoveredValue23);
                        int recoveredValue96 = (int)(recoveredValue24);
                        int recoveredValue97 = (int)(recoveredValue94);
                        int recoveredValue98 = (int)(recoveredValue94);
                        recoveredValue23 = recoveredValue95;
                        recoveredValue24 = recoveredValue96;
                        recoveredValue25 = recoveredValue97;
                        recoveredValue26 = recoveredValue98;
                        continue looprecoveredValue27;
                     } else {
                        int recoveredValue99 = ((java.lang.StringBuilder)(recoveredValue21)).length();
                        if (recoveredValue99 <= 0) {
                           long recoveredValue100 = recoveredValue91;
                           int recoveredValue101 = recoveredValue25;
                           ((java.lang.StringBuilder)(recoveredValue21)).setLength((int)(0));
                           java.lang.StringBuilder recoveredValue102 = ((java.lang.StringBuilder)(recoveredValue21)).append((char)((char)(recoveredValue41)));
                           int recoveredValue103 = recoveredValue25 + (1);
                           long recoveredValue104 = (long)(recoveredValue100);
                           int recoveredValue105 = (int)(recoveredValue101);
                           int recoveredValue106 = (int)(recoveredValue103);
                           int recoveredValue107 = (int)(recoveredValue103);
                           recoveredValue23 = recoveredValue104;
                           recoveredValue24 = recoveredValue105;
                           recoveredValue25 = recoveredValue106;
                           recoveredValue26 = recoveredValue107;
                           continue looprecoveredValue27;
                        } else {
                           com.spire.presentation.packages.sprnnp recoveredValue112 = new com.spire.presentation.packages.sprnnp((java.lang.String)((((java.lang.StringBuilder)(recoveredValue21)).toString())), (int)((this.spr_u2327__u2523_((int)(recoveredValue24)))), (int)((this.spr_u2534__u252A_((int)(recoveredValue24)))));
                           com.spire.presentation.packages.sprnnp recoveredValue113 = recoveredValue112;
                           boolean recoveredValue114 = this.spr_u2109__u2522_((int)(recoveredValue24));
                           if ((recoveredValue114 ? 1 : 0) == 0) {
                              int recoveredValue115 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue4), (java.lang.Object)(recoveredValue113));
                              long recoveredValue116 = recoveredValue91;
                              int recoveredValue117 = recoveredValue25;
                              ((java.lang.StringBuilder)(recoveredValue21)).setLength((int)(0));
                              java.lang.StringBuilder recoveredValue118 = ((java.lang.StringBuilder)(recoveredValue21)).append((char)((char)(recoveredValue41)));
                              int recoveredValue119 = recoveredValue25 + (1);
                              long recoveredValue120 = (long)(recoveredValue116);
                              int recoveredValue121 = (int)(recoveredValue117);
                              int recoveredValue122 = (int)(recoveredValue119);
                              int recoveredValue123 = (int)(recoveredValue119);
                              recoveredValue23 = recoveredValue120;
                              recoveredValue24 = recoveredValue121;
                              recoveredValue25 = recoveredValue122;
                              recoveredValue26 = recoveredValue123;
                              continue looprecoveredValue27;
                           } else {
                              ((com.spire.presentation.packages.sprnnp)(recoveredValue113)).spr_u3180__u252A_((boolean)(((1 & 1) != 0)));
                              ((com.spire.presentation.packages.sprnnp)(recoveredValue113)).spr_u2243__u2523_((boolean)(((1 & 1) != 0)));
                              int recoveredValue124 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue4), (java.lang.Object)(recoveredValue113));
                              long recoveredValue125 = recoveredValue91;
                              int recoveredValue126 = recoveredValue25;
                              ((java.lang.StringBuilder)(recoveredValue21)).setLength((int)(0));
                              java.lang.StringBuilder recoveredValue127 = ((java.lang.StringBuilder)(recoveredValue21)).append((char)((char)(recoveredValue41)));
                              int recoveredValue128 = recoveredValue25 + (1);
                              long recoveredValue129 = (long)(recoveredValue125);
                              int recoveredValue130 = (int)(recoveredValue126);
                              int recoveredValue131 = (int)(recoveredValue128);
                              int recoveredValue132 = (int)(recoveredValue128);
                              recoveredValue23 = recoveredValue129;
                              recoveredValue24 = recoveredValue130;
                              recoveredValue25 = recoveredValue131;
                              recoveredValue26 = recoveredValue132;
                              continue looprecoveredValue27;
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue133 = recoveredValue25 + (1);
                  long recoveredValue134 = (long)(recoveredValue23);
                  int recoveredValue135 = (int)(recoveredValue24);
                  int recoveredValue136 = (int)(recoveredValue133);
                  int recoveredValue137 = (int)(recoveredValue133);
                  recoveredValue23 = recoveredValue134;
                  recoveredValue24 = recoveredValue135;
                  recoveredValue25 = recoveredValue136;
                  recoveredValue26 = recoveredValue137;
                  continue looprecoveredValue27;
               }
            } else {
               char recoveredValue138 = this.spr_u2588__u252A_((int)(recoveredValue25));
               char recoveredValue139 = recoveredValue138;
               boolean recoveredValue140 = com.spire.presentation.packages.sprapp.spr_u2580__u252A_((char)(recoveredValue139));
               if ((recoveredValue140 ? 1 : 0) == 0) {
                  long[] recoveredValue141 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
                  int recoveredValue142 = recoveredValue141.length;
                  if (recoveredValue25 < recoveredValue142) {
                     long[] recoveredValue143 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
                     long recoveredValue144 = recoveredValue143[recoveredValue25];
                     long recoveredValue145 = (recoveredValue144 & recoveredValue16);
                     long recoveredValue146 = recoveredValue145;
                     int recoveredValue147 = (recoveredValue146 > recoveredValue23 ? 1 : recoveredValue146 == recoveredValue23 ? 0 : -1);
                     if (recoveredValue147 == 0) {
                        java.lang.StringBuilder recoveredValue148 = ((java.lang.StringBuilder)(recoveredValue21)).append((char)(recoveredValue139));
                        int recoveredValue149 = recoveredValue25 + (1);
                        long recoveredValue150 = (long)(recoveredValue23);
                        int recoveredValue151 = (int)(recoveredValue24);
                        int recoveredValue152 = (int)(recoveredValue149);
                        int recoveredValue153 = (int)(recoveredValue149);
                        recoveredValue23 = recoveredValue150;
                        recoveredValue24 = recoveredValue151;
                        recoveredValue25 = recoveredValue152;
                        recoveredValue26 = recoveredValue153;
                        continue looprecoveredValue27;
                     } else {
                        int recoveredValue154 = ((java.lang.StringBuilder)(recoveredValue21)).length();
                        if (recoveredValue154 <= 0) {
                           long recoveredValue155 = recoveredValue146;
                           int recoveredValue156 = recoveredValue25;
                           ((java.lang.StringBuilder)(recoveredValue21)).setLength((int)(0));
                           java.lang.StringBuilder recoveredValue157 = ((java.lang.StringBuilder)(recoveredValue21)).append((char)(recoveredValue139));
                           int recoveredValue158 = recoveredValue25 + (1);
                           long recoveredValue159 = (long)(recoveredValue155);
                           int recoveredValue160 = (int)(recoveredValue156);
                           int recoveredValue161 = (int)(recoveredValue158);
                           int recoveredValue162 = (int)(recoveredValue158);
                           recoveredValue23 = recoveredValue159;
                           recoveredValue24 = recoveredValue160;
                           recoveredValue25 = recoveredValue161;
                           recoveredValue26 = recoveredValue162;
                           continue looprecoveredValue27;
                        } else {
                           com.spire.presentation.packages.sprnnp recoveredValue167 = new com.spire.presentation.packages.sprnnp((java.lang.String)((((java.lang.StringBuilder)(recoveredValue21)).toString())), (int)((this.spr_u2327__u2523_((int)(recoveredValue24)))), (int)((this.spr_u2534__u252A_((int)(recoveredValue24)))));
                           com.spire.presentation.packages.sprnnp recoveredValue168 = recoveredValue167;
                           boolean recoveredValue169 = this.spr_u2109__u2522_((int)(recoveredValue24));
                           if ((recoveredValue169 ? 1 : 0) == 0) {
                              int recoveredValue170 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue4), (java.lang.Object)(recoveredValue168));
                              long recoveredValue171 = recoveredValue146;
                              int recoveredValue172 = recoveredValue25;
                              ((java.lang.StringBuilder)(recoveredValue21)).setLength((int)(0));
                              java.lang.StringBuilder recoveredValue173 = ((java.lang.StringBuilder)(recoveredValue21)).append((char)(recoveredValue139));
                              int recoveredValue174 = recoveredValue25 + (1);
                              long recoveredValue175 = (long)(recoveredValue171);
                              int recoveredValue176 = (int)(recoveredValue172);
                              int recoveredValue177 = (int)(recoveredValue174);
                              int recoveredValue178 = (int)(recoveredValue174);
                              recoveredValue23 = recoveredValue175;
                              recoveredValue24 = recoveredValue176;
                              recoveredValue25 = recoveredValue177;
                              recoveredValue26 = recoveredValue178;
                              continue looprecoveredValue27;
                           } else {
                              ((com.spire.presentation.packages.sprnnp)(recoveredValue168)).spr_u3180__u252A_((boolean)(((1 & 1) != 0)));
                              ((com.spire.presentation.packages.sprnnp)(recoveredValue168)).spr_u2243__u2523_((boolean)(((1 & 1) != 0)));
                              int recoveredValue179 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue4), (java.lang.Object)(recoveredValue168));
                              long recoveredValue180 = recoveredValue146;
                              int recoveredValue181 = recoveredValue25;
                              ((java.lang.StringBuilder)(recoveredValue21)).setLength((int)(0));
                              java.lang.StringBuilder recoveredValue182 = ((java.lang.StringBuilder)(recoveredValue21)).append((char)(recoveredValue139));
                              int recoveredValue183 = recoveredValue25 + (1);
                              long recoveredValue184 = (long)(recoveredValue180);
                              int recoveredValue185 = (int)(recoveredValue181);
                              int recoveredValue186 = (int)(recoveredValue183);
                              int recoveredValue187 = (int)(recoveredValue183);
                              recoveredValue23 = recoveredValue184;
                              recoveredValue24 = recoveredValue185;
                              recoveredValue25 = recoveredValue186;
                              recoveredValue26 = recoveredValue187;
                              continue looprecoveredValue27;
                           }
                        }
                     }
                  } else {
                     long recoveredValue188 = (recoveredValue23 ^ -1L);
                     long recoveredValue189 = recoveredValue188;
                     int recoveredValue190 = (recoveredValue189 > recoveredValue23 ? 1 : recoveredValue189 == recoveredValue23 ? 0 : -1);
                     if (recoveredValue190 == 0) {
                        java.lang.StringBuilder recoveredValue191 = ((java.lang.StringBuilder)(recoveredValue21)).append((char)(recoveredValue139));
                        int recoveredValue192 = recoveredValue25 + (1);
                        long recoveredValue193 = (long)(recoveredValue23);
                        int recoveredValue194 = (int)(recoveredValue24);
                        int recoveredValue195 = (int)(recoveredValue192);
                        int recoveredValue196 = (int)(recoveredValue192);
                        recoveredValue23 = recoveredValue193;
                        recoveredValue24 = recoveredValue194;
                        recoveredValue25 = recoveredValue195;
                        recoveredValue26 = recoveredValue196;
                        continue looprecoveredValue27;
                     } else {
                        int recoveredValue197 = ((java.lang.StringBuilder)(recoveredValue21)).length();
                        if (recoveredValue197 <= 0) {
                           long recoveredValue198 = recoveredValue189;
                           int recoveredValue199 = recoveredValue25;
                           ((java.lang.StringBuilder)(recoveredValue21)).setLength((int)(0));
                           java.lang.StringBuilder recoveredValue200 = ((java.lang.StringBuilder)(recoveredValue21)).append((char)(recoveredValue139));
                           int recoveredValue201 = recoveredValue25 + (1);
                           long recoveredValue202 = (long)(recoveredValue198);
                           int recoveredValue203 = (int)(recoveredValue199);
                           int recoveredValue204 = (int)(recoveredValue201);
                           int recoveredValue205 = (int)(recoveredValue201);
                           recoveredValue23 = recoveredValue202;
                           recoveredValue24 = recoveredValue203;
                           recoveredValue25 = recoveredValue204;
                           recoveredValue26 = recoveredValue205;
                           continue looprecoveredValue27;
                        } else {
                           com.spire.presentation.packages.sprnnp recoveredValue210 = new com.spire.presentation.packages.sprnnp((java.lang.String)((((java.lang.StringBuilder)(recoveredValue21)).toString())), (int)((this.spr_u2327__u2523_((int)(recoveredValue24)))), (int)((this.spr_u2534__u252A_((int)(recoveredValue24)))));
                           com.spire.presentation.packages.sprnnp recoveredValue211 = recoveredValue210;
                           boolean recoveredValue212 = this.spr_u2109__u2522_((int)(recoveredValue24));
                           if ((recoveredValue212 ? 1 : 0) == 0) {
                              int recoveredValue213 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue4), (java.lang.Object)(recoveredValue211));
                              long recoveredValue214 = recoveredValue189;
                              int recoveredValue215 = recoveredValue25;
                              ((java.lang.StringBuilder)(recoveredValue21)).setLength((int)(0));
                              java.lang.StringBuilder recoveredValue216 = ((java.lang.StringBuilder)(recoveredValue21)).append((char)(recoveredValue139));
                              int recoveredValue217 = recoveredValue25 + (1);
                              long recoveredValue218 = (long)(recoveredValue214);
                              int recoveredValue219 = (int)(recoveredValue215);
                              int recoveredValue220 = (int)(recoveredValue217);
                              int recoveredValue221 = (int)(recoveredValue217);
                              recoveredValue23 = recoveredValue218;
                              recoveredValue24 = recoveredValue219;
                              recoveredValue25 = recoveredValue220;
                              recoveredValue26 = recoveredValue221;
                              continue looprecoveredValue27;
                           } else {
                              ((com.spire.presentation.packages.sprnnp)(recoveredValue211)).spr_u3180__u252A_((boolean)(((1 & 1) != 0)));
                              ((com.spire.presentation.packages.sprnnp)(recoveredValue211)).spr_u2243__u2523_((boolean)(((1 & 1) != 0)));
                              int recoveredValue222 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue4), (java.lang.Object)(recoveredValue211));
                              long recoveredValue223 = recoveredValue189;
                              int recoveredValue224 = recoveredValue25;
                              ((java.lang.StringBuilder)(recoveredValue21)).setLength((int)(0));
                              java.lang.StringBuilder recoveredValue225 = ((java.lang.StringBuilder)(recoveredValue21)).append((char)(recoveredValue139));
                              int recoveredValue226 = recoveredValue25 + (1);
                              long recoveredValue227 = (long)(recoveredValue223);
                              int recoveredValue228 = (int)(recoveredValue224);
                              int recoveredValue229 = (int)(recoveredValue226);
                              int recoveredValue230 = (int)(recoveredValue226);
                              recoveredValue23 = recoveredValue227;
                              recoveredValue24 = recoveredValue228;
                              recoveredValue25 = recoveredValue229;
                              recoveredValue26 = recoveredValue230;
                              continue looprecoveredValue27;
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue231 = recoveredValue25 + (1);
                  long recoveredValue232 = (long)(recoveredValue23);
                  int recoveredValue233 = (int)(recoveredValue24);
                  int recoveredValue234 = (int)(recoveredValue231);
                  int recoveredValue235 = (int)(recoveredValue231);
                  recoveredValue23 = recoveredValue232;
                  recoveredValue24 = recoveredValue233;
                  recoveredValue25 = recoveredValue234;
                  recoveredValue26 = recoveredValue235;
                  continue looprecoveredValue27;
               }
            }
         }
      }
   }

   private void spr_u2504__u252A_(int arg0, char arg1, int arg2) {
      this.spr_u233E__u252A_((int)(arg0), (char)(arg1));
      int recoveredValue0 = com.spire.presentation.packages.sprmnp.spr_u2545__u252A_((char)(arg1));
      int recoveredValue1 = recoveredValue0;
      this.spr_u2326__u252A_((int)(arg0), (int)(recoveredValue1));
      this.spr_u2022__u2523_((int)(arg0), (int)(0));
      this.spr_u244A__u252A_((int)(arg0), (int)(arg2));
      if (recoveredValue1 == 5) {
         ((com.spire.presentation.packages.sprapp)(this)).spr_u2021_ = ((1 & 1) != 0);
         if (recoveredValue1 != 17) {
            return;
         } else {
            ((com.spire.presentation.packages.sprapp)(this)).spr_u00B6_ = ((1 & 1) != 0);
            return;
         }
      } else {
         if (recoveredValue1 != 15) {
            if (recoveredValue1 != 17) {
               return;
            } else {
               ((com.spire.presentation.packages.sprapp)(this)).spr_u00B6_ = ((1 & 1) != 0);
               return;
            }
         } else {
            ((com.spire.presentation.packages.sprapp)(this)).spr_u2021_ = ((1 & 1) != 0);
            if (recoveredValue1 != 17) {
               return;
            } else {
               ((com.spire.presentation.packages.sprapp)(this)).spr_u00B6_ = ((1 & 1) != 0);
               return;
            }
         }
      }
   }

   private static char[] spr_u232B__u2523_(int[] arg0) {
      int[] recoveredValue0 = new int[0];
      char[] recoveredValue1 = com.spire.presentation.packages.sprapp.spr_u2553__u252A_((int[])(arg0), (int[])(recoveredValue0));
      return (char[])(recoveredValue1);
   }

   private static char[] spr_u2553__u252A_(int[] arg0, int[] arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = arg0.length;
         if (recoveredValue2 >= recoveredValue4) {
            int recoveredValue5 = arg0.length;
            int recoveredValue6 = (recoveredValue5 - recoveredValue1);
            int recoveredValue7 = arg1.length;
            int recoveredValue8 = (recoveredValue7 - recoveredValue1);
            int recoveredValue9 = (recoveredValue6 + recoveredValue8);
            char[] recoveredValue10 = new char[recoveredValue9];
            char[] recoveredValue11 = recoveredValue10;
            int recoveredValue12 = 0;
            int recoveredValue13 = recoveredValue1;
            int recoveredValue14 = (int)(recoveredValue12);
            int recoveredValue15 = (int)(recoveredValue13);
            int recoveredValue16 = (int)(recoveredValue1);
            looprecoveredValue17: while (true) {
               int recoveredValue18 = arg0.length;
               if (recoveredValue16 >= recoveredValue18) {
                  int recoveredValue19 = recoveredValue1;
                  int recoveredValue20 = (int)(recoveredValue14);
                  int recoveredValue21 = (int)(recoveredValue19);
                  int recoveredValue22 = (int)(recoveredValue1);
                  looprecoveredValue23: while (true) {
                     int recoveredValue24 = arg1.length;
                     if (recoveredValue22 >= recoveredValue24) {
                        return (char[])(recoveredValue11);
                     } else {
                        int recoveredValue25 = arg1[recoveredValue21];
                        char recoveredValue26 = com.spire.presentation.packages.sprapp.spr_u3027__u2522_((int)(recoveredValue25));
                        int recoveredValue27 = recoveredValue20 + (1);
                        recoveredValue11[recoveredValue20] = recoveredValue26;
                        int recoveredValue28 = recoveredValue21 + (1);
                        int recoveredValue29 = (int)(recoveredValue27);
                        int recoveredValue30 = (int)(recoveredValue28);
                        int recoveredValue31 = (int)(recoveredValue28);
                        recoveredValue20 = recoveredValue29;
                        recoveredValue21 = recoveredValue30;
                        recoveredValue22 = recoveredValue31;
                        continue looprecoveredValue23;
                     }
                  }
               } else {
                  int recoveredValue32 = recoveredValue14 + (1);
                  recoveredValue11[recoveredValue14] = (char)(8236);
                  int recoveredValue33 = recoveredValue15 + (1);
                  int recoveredValue34 = (int)(recoveredValue32);
                  int recoveredValue35 = (int)(recoveredValue33);
                  int recoveredValue36 = (int)(recoveredValue33);
                  recoveredValue14 = recoveredValue34;
                  recoveredValue15 = recoveredValue35;
                  recoveredValue16 = recoveredValue36;
                  continue looprecoveredValue17;
               }
            }
         } else {
            int recoveredValue37 = arg1.length;
            if (recoveredValue1 >= recoveredValue37) {
               int recoveredValue38 = arg0.length;
               int recoveredValue39 = (recoveredValue38 - recoveredValue1);
               int recoveredValue40 = arg1.length;
               int recoveredValue41 = (recoveredValue40 - recoveredValue1);
               int recoveredValue42 = (recoveredValue39 + recoveredValue41);
               char[] recoveredValue43 = new char[recoveredValue42];
               char[] recoveredValue44 = recoveredValue43;
               int recoveredValue45 = 0;
               int recoveredValue46 = recoveredValue1;
               int recoveredValue47 = (int)(recoveredValue45);
               int recoveredValue48 = (int)(recoveredValue46);
               int recoveredValue49 = (int)(recoveredValue1);
               looprecoveredValue50: while (true) {
                  int recoveredValue51 = arg0.length;
                  if (recoveredValue49 >= recoveredValue51) {
                     int recoveredValue52 = recoveredValue1;
                     int recoveredValue53 = (int)(recoveredValue47);
                     int recoveredValue54 = (int)(recoveredValue52);
                     int recoveredValue55 = (int)(recoveredValue1);
                     looprecoveredValue56: while (true) {
                        int recoveredValue57 = arg1.length;
                        if (recoveredValue55 >= recoveredValue57) {
                           return (char[])(recoveredValue44);
                        } else {
                           int recoveredValue58 = arg1[recoveredValue54];
                           char recoveredValue59 = com.spire.presentation.packages.sprapp.spr_u3027__u2522_((int)(recoveredValue58));
                           int recoveredValue60 = recoveredValue53 + (1);
                           recoveredValue44[recoveredValue53] = recoveredValue59;
                           int recoveredValue61 = recoveredValue54 + (1);
                           int recoveredValue62 = (int)(recoveredValue60);
                           int recoveredValue63 = (int)(recoveredValue61);
                           int recoveredValue64 = (int)(recoveredValue61);
                           recoveredValue53 = recoveredValue62;
                           recoveredValue54 = recoveredValue63;
                           recoveredValue55 = recoveredValue64;
                           continue looprecoveredValue56;
                        }
                     }
                  } else {
                     int recoveredValue65 = recoveredValue47 + (1);
                     recoveredValue44[recoveredValue47] = (char)(8236);
                     int recoveredValue66 = recoveredValue48 + (1);
                     int recoveredValue67 = (int)(recoveredValue65);
                     int recoveredValue68 = (int)(recoveredValue66);
                     int recoveredValue69 = (int)(recoveredValue66);
                     recoveredValue47 = recoveredValue67;
                     recoveredValue48 = recoveredValue68;
                     recoveredValue49 = recoveredValue69;
                     continue looprecoveredValue50;
                  }
               }
            } else {
               int recoveredValue70 = arg0[recoveredValue1];
               int recoveredValue71 = arg1[recoveredValue1];
               if (recoveredValue70 != recoveredValue71) {
                  int recoveredValue72 = arg0.length;
                  int recoveredValue73 = (recoveredValue72 - recoveredValue1);
                  int recoveredValue74 = arg1.length;
                  int recoveredValue75 = (recoveredValue74 - recoveredValue1);
                  int recoveredValue76 = (recoveredValue73 + recoveredValue75);
                  char[] recoveredValue77 = new char[recoveredValue76];
                  char[] recoveredValue78 = recoveredValue77;
                  int recoveredValue79 = 0;
                  int recoveredValue80 = recoveredValue1;
                  int recoveredValue81 = (int)(recoveredValue79);
                  int recoveredValue82 = (int)(recoveredValue80);
                  int recoveredValue83 = (int)(recoveredValue1);
                  looprecoveredValue84: while (true) {
                     int recoveredValue85 = arg0.length;
                     if (recoveredValue83 >= recoveredValue85) {
                        int recoveredValue86 = recoveredValue1;
                        int recoveredValue87 = (int)(recoveredValue81);
                        int recoveredValue88 = (int)(recoveredValue86);
                        int recoveredValue89 = (int)(recoveredValue1);
                        looprecoveredValue90: while (true) {
                           int recoveredValue91 = arg1.length;
                           if (recoveredValue89 >= recoveredValue91) {
                              return (char[])(recoveredValue78);
                           } else {
                              int recoveredValue92 = arg1[recoveredValue88];
                              char recoveredValue93 = com.spire.presentation.packages.sprapp.spr_u3027__u2522_((int)(recoveredValue92));
                              int recoveredValue94 = recoveredValue87 + (1);
                              recoveredValue78[recoveredValue87] = recoveredValue93;
                              int recoveredValue95 = recoveredValue88 + (1);
                              int recoveredValue96 = (int)(recoveredValue94);
                              int recoveredValue97 = (int)(recoveredValue95);
                              int recoveredValue98 = (int)(recoveredValue95);
                              recoveredValue87 = recoveredValue96;
                              recoveredValue88 = recoveredValue97;
                              recoveredValue89 = recoveredValue98;
                              continue looprecoveredValue90;
                           }
                        }
                     } else {
                        int recoveredValue99 = recoveredValue81 + (1);
                        recoveredValue78[recoveredValue81] = (char)(8236);
                        int recoveredValue100 = recoveredValue82 + (1);
                        int recoveredValue101 = (int)(recoveredValue99);
                        int recoveredValue102 = (int)(recoveredValue100);
                        int recoveredValue103 = (int)(recoveredValue100);
                        recoveredValue81 = recoveredValue101;
                        recoveredValue82 = recoveredValue102;
                        recoveredValue83 = recoveredValue103;
                        continue looprecoveredValue84;
                     }
                  }
               } else {
                  int recoveredValue104 = recoveredValue1 + (1);
                  int recoveredValue105 = (int)(recoveredValue104);
                  int recoveredValue106 = (int)(recoveredValue104);
                  recoveredValue1 = recoveredValue105;
                  recoveredValue2 = recoveredValue106;
                  continue looprecoveredValue3;
               }
            }
         }
      }
   }

   private char spr_u2588__u252A_(int arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprapp.spr_u2122_;
      long recoveredValue1 = this.spr_u2158__u2522_((int)(arg0), (int)(recoveredValue0));
      int recoveredValue2 = (int)(recoveredValue1);
      char recoveredValue3 = (char)(recoveredValue2);
      return (char)(recoveredValue3);
   }

   private void spr_u2326__u252A_(int arg0, int arg1) {
      int recoveredValue0 = com.spire.presentation.packages.sprapp.spr_u2022_;
      long recoveredValue1 = (long)(arg1);
      this.spr_u2020__u252A_((int)(arg0), (int)(recoveredValue0), (long)(recoveredValue1));
      return;
   }

   private void spr_u2022__u2523_(int arg0, int arg1) {
      int recoveredValue0 = com.spire.presentation.packages.sprapp.spr_u201C_;
      long recoveredValue1 = (long)(arg1);
      this.spr_u2020__u252A_((int)(arg0), (int)(recoveredValue0), (long)(recoveredValue1));
      return;
   }

   private void spr_u244A__u252A_(int arg0, int arg1) {
      int recoveredValue0 = com.spire.presentation.packages.sprapp.spr_u2020_;
      long recoveredValue1 = (long)(arg1);
      this.spr_u2020__u252A_((int)(arg0), (int)(recoveredValue0), (long)(recoveredValue1));
      return;
   }

   private int spr_u2327__u2523_(int arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprapp.spr_u201C_;
      long recoveredValue1 = this.spr_u2158__u2522_((int)(arg0), (int)(recoveredValue0));
      int recoveredValue2 = (int)(recoveredValue1);
      return (int)(recoveredValue2);
   }

   private void spr_u233E__u252A_(int arg0, char arg1) {
      int recoveredValue0 = com.spire.presentation.packages.sprapp.spr_u2122_;
      long recoveredValue1 = (long)(arg1);
      this.spr_u2020__u252A_((int)(arg0), (int)(recoveredValue0), (long)(recoveredValue1));
      return;
   }

   private int spr_u2534__u252A_(int arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprapp.spr_u2020_;
      long recoveredValue1 = this.spr_u2158__u2522_((int)(arg0), (int)(recoveredValue0));
      int recoveredValue2 = (int)(recoveredValue1);
      return (int)(recoveredValue2);
   }

   private boolean spr_u2109__u2522_(int arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprapp.spr_u203C_;
      long recoveredValue1 = this.spr_u2158__u2522_((int)(arg0), (int)(recoveredValue0));
      int recoveredValue2 = (recoveredValue1 > 0L ? 1 : recoveredValue1 == 0L ? 0 : -1);
      if (recoveredValue2 == 0) {
         return ((0 & 1) != 0);
      } else {
         return ((1 & 1) != 0);
      }
   }

   private static void spr_u2556__u252A_(com.spire.presentation.packages.sprnnp[] arg0, int arg1) {
      int recoveredValue0 = 2147483647;
      int recoveredValue1 = -2147483648;
      com.spire.presentation.packages.sprnnp[] recoveredValue2 = arg0;
      int recoveredValue3 = arg0.length;
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue0);
      int recoveredValue7 = (int)(recoveredValue1);
      int recoveredValue8 = (int)(recoveredValue5);
      int recoveredValue9 = (int)(0);
      looprecoveredValue10: while (true) {
         if (recoveredValue9 >= recoveredValue4) {
            int recoveredValue11 = (int)(recoveredValue7);
            int recoveredValue12 = (int)(recoveredValue4);
            int recoveredValue13 = (int)(recoveredValue8);
            int recoveredValue14 = (int)(recoveredValue7);
            looprecoveredValue15: while (true) {
               if (recoveredValue14 <= recoveredValue6) {
                  int recoveredValue16 = (recoveredValue6 % 2);
                  int recoveredValue17 = recoveredValue16;
                  int recoveredValue18 = (arg1 % 2);
                  int recoveredValue19 = recoveredValue18;
                  if (recoveredValue17 == recoveredValue19) {
                     return;
                  } else {
                     int recoveredValue20 = arg0.length;
                     com.spire.presentation.packages.sprapp.spr_u232E__u2523_((com.spire.presentation.packages.sprnnp[])(arg0), (int)(0), (int)(recoveredValue20));
                     return;
                  }
               } else {
                  int recoveredValue21 = 0;
                  int recoveredValue22 = 0;
                  int recoveredValue23 = 0;
                  int recoveredValue24 = (int)(recoveredValue21);
                  int recoveredValue25 = (int)(recoveredValue22);
                  int recoveredValue26 = (int)(recoveredValue23);
                  int recoveredValue27 = (int)(0);
                  looprecoveredValue28: while (true) {
                     int recoveredValue29 = arg0.length;
                     if (recoveredValue27 > recoveredValue29) {
                        int recoveredValue30 = recoveredValue11 + (-1);
                        int recoveredValue31 = (int)(recoveredValue30);
                        int recoveredValue32 = (int)(recoveredValue25);
                        int recoveredValue33 = (int)(recoveredValue26);
                        int recoveredValue34 = (int)(recoveredValue30);
                        recoveredValue11 = recoveredValue31;
                        recoveredValue12 = recoveredValue32;
                        recoveredValue13 = recoveredValue33;
                        recoveredValue14 = recoveredValue34;
                        continue looprecoveredValue15;
                     } else {
                        int recoveredValue35 = arg0.length;
                        if (recoveredValue26 >= recoveredValue35) {
                           int recoveredValue36 = 0;
                           if (recoveredValue36 == 0) {
                              com.spire.presentation.packages.sprapp.spr_u232E__u2523_((com.spire.presentation.packages.sprnnp[])(arg0), (int)(recoveredValue24), (int)(recoveredValue25));
                              int recoveredValue37 = recoveredValue26;
                              int recoveredValue38 = 0;
                              int recoveredValue39 = recoveredValue26 + (1);
                              int recoveredValue40 = (int)(recoveredValue37);
                              int recoveredValue41 = (int)(recoveredValue38);
                              int recoveredValue42 = (int)(recoveredValue39);
                              int recoveredValue43 = (int)(recoveredValue39);
                              recoveredValue24 = recoveredValue40;
                              recoveredValue25 = recoveredValue41;
                              recoveredValue26 = recoveredValue42;
                              recoveredValue27 = recoveredValue43;
                              continue looprecoveredValue28;
                           } else {
                              if (recoveredValue25 != 0) {
                                 int recoveredValue44 = recoveredValue25 + (1);
                                 int recoveredValue45 = recoveredValue26 + (1);
                                 int recoveredValue46 = (int)(recoveredValue24);
                                 int recoveredValue47 = (int)(recoveredValue44);
                                 int recoveredValue48 = (int)(recoveredValue45);
                                 int recoveredValue49 = (int)(recoveredValue45);
                                 recoveredValue24 = recoveredValue46;
                                 recoveredValue25 = recoveredValue47;
                                 recoveredValue26 = recoveredValue48;
                                 recoveredValue27 = recoveredValue49;
                                 continue looprecoveredValue28;
                              } else {
                                 int recoveredValue50 = recoveredValue26;
                                 int recoveredValue51 = recoveredValue25 + (1);
                                 int recoveredValue52 = recoveredValue26 + (1);
                                 int recoveredValue53 = (int)(recoveredValue50);
                                 int recoveredValue54 = (int)(recoveredValue51);
                                 int recoveredValue55 = (int)(recoveredValue52);
                                 int recoveredValue56 = (int)(recoveredValue52);
                                 recoveredValue24 = recoveredValue53;
                                 recoveredValue25 = recoveredValue54;
                                 recoveredValue26 = recoveredValue55;
                                 recoveredValue27 = recoveredValue56;
                                 continue looprecoveredValue28;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprnnp recoveredValue57 = arg0[recoveredValue26];
                           int recoveredValue58 = ((com.spire.presentation.packages.sprnnp)(recoveredValue57)).spr_u203C__u2508_();
                           if (recoveredValue58 < recoveredValue11) {
                              int recoveredValue59 = 0;
                              if (recoveredValue59 == 0) {
                                 com.spire.presentation.packages.sprapp.spr_u232E__u2523_((com.spire.presentation.packages.sprnnp[])(arg0), (int)(recoveredValue24), (int)(recoveredValue25));
                                 int recoveredValue60 = recoveredValue26;
                                 int recoveredValue61 = 0;
                                 int recoveredValue62 = recoveredValue26 + (1);
                                 int recoveredValue63 = (int)(recoveredValue60);
                                 int recoveredValue64 = (int)(recoveredValue61);
                                 int recoveredValue65 = (int)(recoveredValue62);
                                 int recoveredValue66 = (int)(recoveredValue62);
                                 recoveredValue24 = recoveredValue63;
                                 recoveredValue25 = recoveredValue64;
                                 recoveredValue26 = recoveredValue65;
                                 recoveredValue27 = recoveredValue66;
                                 continue looprecoveredValue28;
                              } else {
                                 if (recoveredValue25 != 0) {
                                    int recoveredValue67 = recoveredValue25 + (1);
                                    int recoveredValue68 = recoveredValue26 + (1);
                                    int recoveredValue69 = (int)(recoveredValue24);
                                    int recoveredValue70 = (int)(recoveredValue67);
                                    int recoveredValue71 = (int)(recoveredValue68);
                                    int recoveredValue72 = (int)(recoveredValue68);
                                    recoveredValue24 = recoveredValue69;
                                    recoveredValue25 = recoveredValue70;
                                    recoveredValue26 = recoveredValue71;
                                    recoveredValue27 = recoveredValue72;
                                    continue looprecoveredValue28;
                                 } else {
                                    int recoveredValue73 = recoveredValue26;
                                    int recoveredValue74 = recoveredValue25 + (1);
                                    int recoveredValue75 = recoveredValue26 + (1);
                                    int recoveredValue76 = (int)(recoveredValue73);
                                    int recoveredValue77 = (int)(recoveredValue74);
                                    int recoveredValue78 = (int)(recoveredValue75);
                                    int recoveredValue79 = (int)(recoveredValue75);
                                    recoveredValue24 = recoveredValue76;
                                    recoveredValue25 = recoveredValue77;
                                    recoveredValue26 = recoveredValue78;
                                    recoveredValue27 = recoveredValue79;
                                    continue looprecoveredValue28;
                                 }
                              }
                           } else {
                              int recoveredValue80 = 1;
                              if (recoveredValue80 == 0) {
                                 com.spire.presentation.packages.sprapp.spr_u232E__u2523_((com.spire.presentation.packages.sprnnp[])(arg0), (int)(recoveredValue24), (int)(recoveredValue25));
                                 int recoveredValue81 = recoveredValue26;
                                 int recoveredValue82 = 0;
                                 int recoveredValue83 = recoveredValue26 + (1);
                                 int recoveredValue84 = (int)(recoveredValue81);
                                 int recoveredValue85 = (int)(recoveredValue82);
                                 int recoveredValue86 = (int)(recoveredValue83);
                                 int recoveredValue87 = (int)(recoveredValue83);
                                 recoveredValue24 = recoveredValue84;
                                 recoveredValue25 = recoveredValue85;
                                 recoveredValue26 = recoveredValue86;
                                 recoveredValue27 = recoveredValue87;
                                 continue looprecoveredValue28;
                              } else {
                                 if (recoveredValue25 != 0) {
                                    int recoveredValue88 = recoveredValue25 + (1);
                                    int recoveredValue89 = recoveredValue26 + (1);
                                    int recoveredValue90 = (int)(recoveredValue24);
                                    int recoveredValue91 = (int)(recoveredValue88);
                                    int recoveredValue92 = (int)(recoveredValue89);
                                    int recoveredValue93 = (int)(recoveredValue89);
                                    recoveredValue24 = recoveredValue90;
                                    recoveredValue25 = recoveredValue91;
                                    recoveredValue26 = recoveredValue92;
                                    recoveredValue27 = recoveredValue93;
                                    continue looprecoveredValue28;
                                 } else {
                                    int recoveredValue94 = recoveredValue26;
                                    int recoveredValue95 = recoveredValue25 + (1);
                                    int recoveredValue96 = recoveredValue26 + (1);
                                    int recoveredValue97 = (int)(recoveredValue94);
                                    int recoveredValue98 = (int)(recoveredValue95);
                                    int recoveredValue99 = (int)(recoveredValue96);
                                    int recoveredValue100 = (int)(recoveredValue96);
                                    recoveredValue24 = recoveredValue97;
                                    recoveredValue25 = recoveredValue98;
                                    recoveredValue26 = recoveredValue99;
                                    recoveredValue27 = recoveredValue100;
                                    continue looprecoveredValue28;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprnnp recoveredValue101 = recoveredValue2[recoveredValue8];
            com.spire.presentation.packages.sprnnp recoveredValue102 = recoveredValue101;
            int recoveredValue103 = ((com.spire.presentation.packages.sprnnp)(recoveredValue102)).spr_u203C__u2508_();
            int recoveredValue104 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(recoveredValue6), (int)(recoveredValue103));
            int recoveredValue105 = recoveredValue104;
            int recoveredValue106 = recoveredValue8 + (1);
            int recoveredValue107 = ((com.spire.presentation.packages.sprnnp)(recoveredValue102)).spr_u203C__u2508_();
            int recoveredValue108 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(recoveredValue7), (int)(recoveredValue107));
            int recoveredValue109 = recoveredValue108;
            int recoveredValue110 = (int)(recoveredValue105);
            int recoveredValue111 = (int)(recoveredValue109);
            int recoveredValue112 = (int)(recoveredValue106);
            int recoveredValue113 = (int)(recoveredValue106);
            recoveredValue6 = recoveredValue110;
            recoveredValue7 = recoveredValue111;
            recoveredValue8 = recoveredValue112;
            recoveredValue9 = recoveredValue113;
            continue looprecoveredValue10;
         }
      }
   }

   private void spr_u2020__u252A_(int arg0, int arg1, long arg2) {
      long[] recoveredValue0 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
      long recoveredValue1 = recoveredValue0[arg0];
      long recoveredValue2 = recoveredValue1;
      int[] recoveredValue3 = com.spire.presentation.packages.sprapp.spr_u2018_;
      int recoveredValue4 = recoveredValue3[arg1];
      long recoveredValue5 = (arg2 << recoveredValue4);
      long[] recoveredValue6 = com.spire.presentation.packages.sprapp.spr_u2026_;
      long recoveredValue7 = recoveredValue6[arg1];
      long recoveredValue8 = (recoveredValue5 & recoveredValue7);
      long recoveredValue9 = recoveredValue8;
      long[] recoveredValue10 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
      long recoveredValue11 = (recoveredValue2 ^ recoveredValue9);
      long[] recoveredValue12 = com.spire.presentation.packages.sprapp.spr_u2026_;
      long recoveredValue13 = recoveredValue12[arg1];
      long recoveredValue14 = (recoveredValue11 & recoveredValue13);
      long recoveredValue15 = (recoveredValue2 ^ recoveredValue14);
      recoveredValue10[arg0] = recoveredValue15;
      return;
   }

   private long spr_u2158__u2522_(int arg0, int arg1) {
      long[] recoveredValue0 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
      long recoveredValue1 = recoveredValue0[arg0];
      long[] recoveredValue2 = com.spire.presentation.packages.sprapp.spr_u2026_;
      long recoveredValue3 = recoveredValue2[arg1];
      long recoveredValue4 = (recoveredValue1 & recoveredValue3);
      int[] recoveredValue5 = com.spire.presentation.packages.sprapp.spr_u2018_;
      int recoveredValue6 = recoveredValue5[arg1];
      long recoveredValue7 = (recoveredValue4 >> recoveredValue6);
      return (long)(recoveredValue7);
   }

   private static void spr_u232E__u2523_(com.spire.presentation.packages.sprnnp[] arg0, int arg1, int arg2) {
      if (arg2 > 1) {
         com.spire.presentation.packages.sprnnp[] recoveredValue0 = new com.spire.presentation.packages.sprnnp[arg2];
         com.spire.presentation.packages.sprnnp[] recoveredValue1 = recoveredValue0;
         int recoveredValue2 = arg1;
         int recoveredValue3 = 0;
         int recoveredValue4 = -1;
         int recoveredValue5 = 0;
         int recoveredValue6 = (int)(recoveredValue2);
         int recoveredValue7 = (int)(recoveredValue3);
         int recoveredValue8 = (int)(recoveredValue4);
         int recoveredValue9 = (int)(recoveredValue5);
         int recoveredValue10 = (int)(0);
         looprecoveredValue11: while (true) {
            if (recoveredValue10 > arg2) {
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(0), (java.lang.Object)(arg0), (int)(arg1), (int)(arg2));
               return;
            } else {
               if (recoveredValue9 >= arg2) {
                  int recoveredValue12 = 0;
                  if (recoveredValue12 == 0) {
                     int recoveredValue13 = recoveredValue1.length;
                     int recoveredValue14 = (recoveredValue6 - arg1);
                     int recoveredValue15 = (recoveredValue13 - recoveredValue14);
                     int recoveredValue16 = (recoveredValue15 - recoveredValue7);
                     int recoveredValue17 = recoveredValue16;
                     if (recoveredValue7 != 1) {
                        if (recoveredValue7 <= 1) {
                           int recoveredValue18 = (arg1 + recoveredValue9);
                           int recoveredValue19 = recoveredValue18;
                           int recoveredValue20 = 1;
                           int recoveredValue21 = arg0.length;
                           if (recoveredValue19 >= recoveredValue21) {
                              int recoveredValue22 = -1;
                              int recoveredValue23 = recoveredValue9 + (1);
                              int recoveredValue24 = (int)(recoveredValue19);
                              int recoveredValue25 = (int)(recoveredValue20);
                              int recoveredValue26 = (int)(recoveredValue22);
                              int recoveredValue27 = (int)(recoveredValue23);
                              int recoveredValue28 = (int)(recoveredValue23);
                              recoveredValue6 = recoveredValue24;
                              recoveredValue7 = recoveredValue25;
                              recoveredValue8 = recoveredValue26;
                              recoveredValue9 = recoveredValue27;
                              recoveredValue10 = recoveredValue28;
                              continue looprecoveredValue11;
                           } else {
                              com.spire.presentation.packages.sprnnp recoveredValue29 = arg0[recoveredValue19];
                              int recoveredValue30 = ((com.spire.presentation.packages.sprnnp)(recoveredValue29)).spr_u203C__u2508_();
                              int recoveredValue31 = (recoveredValue30 % 2);
                              int recoveredValue32 = recoveredValue31;
                              int recoveredValue33 = recoveredValue9 + (1);
                              int recoveredValue34 = (int)(recoveredValue19);
                              int recoveredValue35 = (int)(recoveredValue20);
                              int recoveredValue36 = (int)(recoveredValue32);
                              int recoveredValue37 = (int)(recoveredValue33);
                              int recoveredValue38 = (int)(recoveredValue33);
                              recoveredValue6 = recoveredValue34;
                              recoveredValue7 = recoveredValue35;
                              recoveredValue8 = recoveredValue36;
                              recoveredValue9 = recoveredValue37;
                              recoveredValue10 = recoveredValue38;
                              continue looprecoveredValue11;
                           }
                        } else {
                           java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue6), (java.lang.Object)(recoveredValue1), (int)(recoveredValue17), (int)(recoveredValue7));
                           int recoveredValue39 = (arg1 + recoveredValue9);
                           int recoveredValue40 = recoveredValue39;
                           int recoveredValue41 = 1;
                           int recoveredValue42 = arg0.length;
                           if (recoveredValue40 >= recoveredValue42) {
                              int recoveredValue43 = -1;
                              int recoveredValue44 = recoveredValue9 + (1);
                              int recoveredValue45 = (int)(recoveredValue40);
                              int recoveredValue46 = (int)(recoveredValue41);
                              int recoveredValue47 = (int)(recoveredValue43);
                              int recoveredValue48 = (int)(recoveredValue44);
                              int recoveredValue49 = (int)(recoveredValue44);
                              recoveredValue6 = recoveredValue45;
                              recoveredValue7 = recoveredValue46;
                              recoveredValue8 = recoveredValue47;
                              recoveredValue9 = recoveredValue48;
                              recoveredValue10 = recoveredValue49;
                              continue looprecoveredValue11;
                           } else {
                              com.spire.presentation.packages.sprnnp recoveredValue50 = arg0[recoveredValue40];
                              int recoveredValue51 = ((com.spire.presentation.packages.sprnnp)(recoveredValue50)).spr_u203C__u2508_();
                              int recoveredValue52 = (recoveredValue51 % 2);
                              int recoveredValue53 = recoveredValue52;
                              int recoveredValue54 = recoveredValue9 + (1);
                              int recoveredValue55 = (int)(recoveredValue40);
                              int recoveredValue56 = (int)(recoveredValue41);
                              int recoveredValue57 = (int)(recoveredValue53);
                              int recoveredValue58 = (int)(recoveredValue54);
                              int recoveredValue59 = (int)(recoveredValue54);
                              recoveredValue6 = recoveredValue55;
                              recoveredValue7 = recoveredValue56;
                              recoveredValue8 = recoveredValue57;
                              recoveredValue9 = recoveredValue58;
                              recoveredValue10 = recoveredValue59;
                              continue looprecoveredValue11;
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprnnp recoveredValue60 = arg0[recoveredValue6];
                        ((java.lang.Object[])(recoveredValue1))[recoveredValue17] = recoveredValue60;
                        int recoveredValue61 = (arg1 + recoveredValue9);
                        int recoveredValue62 = recoveredValue61;
                        int recoveredValue63 = 1;
                        int recoveredValue64 = arg0.length;
                        if (recoveredValue62 >= recoveredValue64) {
                           int recoveredValue65 = -1;
                           int recoveredValue66 = recoveredValue9 + (1);
                           int recoveredValue67 = (int)(recoveredValue62);
                           int recoveredValue68 = (int)(recoveredValue63);
                           int recoveredValue69 = (int)(recoveredValue65);
                           int recoveredValue70 = (int)(recoveredValue66);
                           int recoveredValue71 = (int)(recoveredValue66);
                           recoveredValue6 = recoveredValue67;
                           recoveredValue7 = recoveredValue68;
                           recoveredValue8 = recoveredValue69;
                           recoveredValue9 = recoveredValue70;
                           recoveredValue10 = recoveredValue71;
                           continue looprecoveredValue11;
                        } else {
                           com.spire.presentation.packages.sprnnp recoveredValue72 = arg0[recoveredValue62];
                           int recoveredValue73 = ((com.spire.presentation.packages.sprnnp)(recoveredValue72)).spr_u203C__u2508_();
                           int recoveredValue74 = (recoveredValue73 % 2);
                           int recoveredValue75 = recoveredValue74;
                           int recoveredValue76 = recoveredValue9 + (1);
                           int recoveredValue77 = (int)(recoveredValue62);
                           int recoveredValue78 = (int)(recoveredValue63);
                           int recoveredValue79 = (int)(recoveredValue75);
                           int recoveredValue80 = (int)(recoveredValue76);
                           int recoveredValue81 = (int)(recoveredValue76);
                           recoveredValue6 = recoveredValue77;
                           recoveredValue7 = recoveredValue78;
                           recoveredValue8 = recoveredValue79;
                           recoveredValue9 = recoveredValue80;
                           recoveredValue10 = recoveredValue81;
                           continue looprecoveredValue11;
                        }
                     }
                  } else {
                     int recoveredValue82 = recoveredValue7 + (1);
                     int recoveredValue83 = recoveredValue9 + (1);
                     int recoveredValue84 = (int)(recoveredValue6);
                     int recoveredValue85 = (int)(recoveredValue82);
                     int recoveredValue86 = (int)(recoveredValue8);
                     int recoveredValue87 = (int)(recoveredValue83);
                     int recoveredValue88 = (int)(recoveredValue83);
                     recoveredValue6 = recoveredValue84;
                     recoveredValue7 = recoveredValue85;
                     recoveredValue8 = recoveredValue86;
                     recoveredValue9 = recoveredValue87;
                     recoveredValue10 = recoveredValue88;
                     continue looprecoveredValue11;
                  }
               } else {
                  int recoveredValue89 = (arg1 + recoveredValue9);
                  com.spire.presentation.packages.sprnnp recoveredValue90 = arg0[recoveredValue89];
                  int recoveredValue91 = ((com.spire.presentation.packages.sprnnp)(recoveredValue90)).spr_u203C__u2508_();
                  int recoveredValue92 = (recoveredValue91 % 2);
                  if (recoveredValue92 != recoveredValue8) {
                     int recoveredValue93 = 0;
                     if (recoveredValue93 == 0) {
                        int recoveredValue94 = recoveredValue1.length;
                        int recoveredValue95 = (recoveredValue6 - arg1);
                        int recoveredValue96 = (recoveredValue94 - recoveredValue95);
                        int recoveredValue97 = (recoveredValue96 - recoveredValue7);
                        int recoveredValue98 = recoveredValue97;
                        if (recoveredValue7 != 1) {
                           if (recoveredValue7 <= 1) {
                              int recoveredValue99 = (arg1 + recoveredValue9);
                              int recoveredValue100 = recoveredValue99;
                              int recoveredValue101 = 1;
                              int recoveredValue102 = arg0.length;
                              if (recoveredValue100 >= recoveredValue102) {
                                 int recoveredValue103 = -1;
                                 int recoveredValue104 = recoveredValue9 + (1);
                                 int recoveredValue105 = (int)(recoveredValue100);
                                 int recoveredValue106 = (int)(recoveredValue101);
                                 int recoveredValue107 = (int)(recoveredValue103);
                                 int recoveredValue108 = (int)(recoveredValue104);
                                 int recoveredValue109 = (int)(recoveredValue104);
                                 recoveredValue6 = recoveredValue105;
                                 recoveredValue7 = recoveredValue106;
                                 recoveredValue8 = recoveredValue107;
                                 recoveredValue9 = recoveredValue108;
                                 recoveredValue10 = recoveredValue109;
                                 continue looprecoveredValue11;
                              } else {
                                 com.spire.presentation.packages.sprnnp recoveredValue110 = arg0[recoveredValue100];
                                 int recoveredValue111 = ((com.spire.presentation.packages.sprnnp)(recoveredValue110)).spr_u203C__u2508_();
                                 int recoveredValue112 = (recoveredValue111 % 2);
                                 int recoveredValue113 = recoveredValue112;
                                 int recoveredValue114 = recoveredValue9 + (1);
                                 int recoveredValue115 = (int)(recoveredValue100);
                                 int recoveredValue116 = (int)(recoveredValue101);
                                 int recoveredValue117 = (int)(recoveredValue113);
                                 int recoveredValue118 = (int)(recoveredValue114);
                                 int recoveredValue119 = (int)(recoveredValue114);
                                 recoveredValue6 = recoveredValue115;
                                 recoveredValue7 = recoveredValue116;
                                 recoveredValue8 = recoveredValue117;
                                 recoveredValue9 = recoveredValue118;
                                 recoveredValue10 = recoveredValue119;
                                 continue looprecoveredValue11;
                              }
                           } else {
                              java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue6), (java.lang.Object)(recoveredValue1), (int)(recoveredValue98), (int)(recoveredValue7));
                              int recoveredValue120 = (arg1 + recoveredValue9);
                              int recoveredValue121 = recoveredValue120;
                              int recoveredValue122 = 1;
                              int recoveredValue123 = arg0.length;
                              if (recoveredValue121 >= recoveredValue123) {
                                 int recoveredValue124 = -1;
                                 int recoveredValue125 = recoveredValue9 + (1);
                                 int recoveredValue126 = (int)(recoveredValue121);
                                 int recoveredValue127 = (int)(recoveredValue122);
                                 int recoveredValue128 = (int)(recoveredValue124);
                                 int recoveredValue129 = (int)(recoveredValue125);
                                 int recoveredValue130 = (int)(recoveredValue125);
                                 recoveredValue6 = recoveredValue126;
                                 recoveredValue7 = recoveredValue127;
                                 recoveredValue8 = recoveredValue128;
                                 recoveredValue9 = recoveredValue129;
                                 recoveredValue10 = recoveredValue130;
                                 continue looprecoveredValue11;
                              } else {
                                 com.spire.presentation.packages.sprnnp recoveredValue131 = arg0[recoveredValue121];
                                 int recoveredValue132 = ((com.spire.presentation.packages.sprnnp)(recoveredValue131)).spr_u203C__u2508_();
                                 int recoveredValue133 = (recoveredValue132 % 2);
                                 int recoveredValue134 = recoveredValue133;
                                 int recoveredValue135 = recoveredValue9 + (1);
                                 int recoveredValue136 = (int)(recoveredValue121);
                                 int recoveredValue137 = (int)(recoveredValue122);
                                 int recoveredValue138 = (int)(recoveredValue134);
                                 int recoveredValue139 = (int)(recoveredValue135);
                                 int recoveredValue140 = (int)(recoveredValue135);
                                 recoveredValue6 = recoveredValue136;
                                 recoveredValue7 = recoveredValue137;
                                 recoveredValue8 = recoveredValue138;
                                 recoveredValue9 = recoveredValue139;
                                 recoveredValue10 = recoveredValue140;
                                 continue looprecoveredValue11;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprnnp recoveredValue141 = arg0[recoveredValue6];
                           ((java.lang.Object[])(recoveredValue1))[recoveredValue98] = recoveredValue141;
                           int recoveredValue142 = (arg1 + recoveredValue9);
                           int recoveredValue143 = recoveredValue142;
                           int recoveredValue144 = 1;
                           int recoveredValue145 = arg0.length;
                           if (recoveredValue143 >= recoveredValue145) {
                              int recoveredValue146 = -1;
                              int recoveredValue147 = recoveredValue9 + (1);
                              int recoveredValue148 = (int)(recoveredValue143);
                              int recoveredValue149 = (int)(recoveredValue144);
                              int recoveredValue150 = (int)(recoveredValue146);
                              int recoveredValue151 = (int)(recoveredValue147);
                              int recoveredValue152 = (int)(recoveredValue147);
                              recoveredValue6 = recoveredValue148;
                              recoveredValue7 = recoveredValue149;
                              recoveredValue8 = recoveredValue150;
                              recoveredValue9 = recoveredValue151;
                              recoveredValue10 = recoveredValue152;
                              continue looprecoveredValue11;
                           } else {
                              com.spire.presentation.packages.sprnnp recoveredValue153 = arg0[recoveredValue143];
                              int recoveredValue154 = ((com.spire.presentation.packages.sprnnp)(recoveredValue153)).spr_u203C__u2508_();
                              int recoveredValue155 = (recoveredValue154 % 2);
                              int recoveredValue156 = recoveredValue155;
                              int recoveredValue157 = recoveredValue9 + (1);
                              int recoveredValue158 = (int)(recoveredValue143);
                              int recoveredValue159 = (int)(recoveredValue144);
                              int recoveredValue160 = (int)(recoveredValue156);
                              int recoveredValue161 = (int)(recoveredValue157);
                              int recoveredValue162 = (int)(recoveredValue157);
                              recoveredValue6 = recoveredValue158;
                              recoveredValue7 = recoveredValue159;
                              recoveredValue8 = recoveredValue160;
                              recoveredValue9 = recoveredValue161;
                              recoveredValue10 = recoveredValue162;
                              continue looprecoveredValue11;
                           }
                        }
                     } else {
                        int recoveredValue163 = recoveredValue7 + (1);
                        int recoveredValue164 = recoveredValue9 + (1);
                        int recoveredValue165 = (int)(recoveredValue6);
                        int recoveredValue166 = (int)(recoveredValue163);
                        int recoveredValue167 = (int)(recoveredValue8);
                        int recoveredValue168 = (int)(recoveredValue164);
                        int recoveredValue169 = (int)(recoveredValue164);
                        recoveredValue6 = recoveredValue165;
                        recoveredValue7 = recoveredValue166;
                        recoveredValue8 = recoveredValue167;
                        recoveredValue9 = recoveredValue168;
                        recoveredValue10 = recoveredValue169;
                        continue looprecoveredValue11;
                     }
                  } else {
                     int recoveredValue170 = 1;
                     if (recoveredValue170 == 0) {
                        int recoveredValue171 = recoveredValue1.length;
                        int recoveredValue172 = (recoveredValue6 - arg1);
                        int recoveredValue173 = (recoveredValue171 - recoveredValue172);
                        int recoveredValue174 = (recoveredValue173 - recoveredValue7);
                        int recoveredValue175 = recoveredValue174;
                        if (recoveredValue7 != 1) {
                           if (recoveredValue7 <= 1) {
                              int recoveredValue176 = (arg1 + recoveredValue9);
                              int recoveredValue177 = recoveredValue176;
                              int recoveredValue178 = 1;
                              int recoveredValue179 = arg0.length;
                              if (recoveredValue177 >= recoveredValue179) {
                                 int recoveredValue180 = -1;
                                 int recoveredValue181 = recoveredValue9 + (1);
                                 int recoveredValue182 = (int)(recoveredValue177);
                                 int recoveredValue183 = (int)(recoveredValue178);
                                 int recoveredValue184 = (int)(recoveredValue180);
                                 int recoveredValue185 = (int)(recoveredValue181);
                                 int recoveredValue186 = (int)(recoveredValue181);
                                 recoveredValue6 = recoveredValue182;
                                 recoveredValue7 = recoveredValue183;
                                 recoveredValue8 = recoveredValue184;
                                 recoveredValue9 = recoveredValue185;
                                 recoveredValue10 = recoveredValue186;
                                 continue looprecoveredValue11;
                              } else {
                                 com.spire.presentation.packages.sprnnp recoveredValue187 = arg0[recoveredValue177];
                                 int recoveredValue188 = ((com.spire.presentation.packages.sprnnp)(recoveredValue187)).spr_u203C__u2508_();
                                 int recoveredValue189 = (recoveredValue188 % 2);
                                 int recoveredValue190 = recoveredValue189;
                                 int recoveredValue191 = recoveredValue9 + (1);
                                 int recoveredValue192 = (int)(recoveredValue177);
                                 int recoveredValue193 = (int)(recoveredValue178);
                                 int recoveredValue194 = (int)(recoveredValue190);
                                 int recoveredValue195 = (int)(recoveredValue191);
                                 int recoveredValue196 = (int)(recoveredValue191);
                                 recoveredValue6 = recoveredValue192;
                                 recoveredValue7 = recoveredValue193;
                                 recoveredValue8 = recoveredValue194;
                                 recoveredValue9 = recoveredValue195;
                                 recoveredValue10 = recoveredValue196;
                                 continue looprecoveredValue11;
                              }
                           } else {
                              java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue6), (java.lang.Object)(recoveredValue1), (int)(recoveredValue175), (int)(recoveredValue7));
                              int recoveredValue197 = (arg1 + recoveredValue9);
                              int recoveredValue198 = recoveredValue197;
                              int recoveredValue199 = 1;
                              int recoveredValue200 = arg0.length;
                              if (recoveredValue198 >= recoveredValue200) {
                                 int recoveredValue201 = -1;
                                 int recoveredValue202 = recoveredValue9 + (1);
                                 int recoveredValue203 = (int)(recoveredValue198);
                                 int recoveredValue204 = (int)(recoveredValue199);
                                 int recoveredValue205 = (int)(recoveredValue201);
                                 int recoveredValue206 = (int)(recoveredValue202);
                                 int recoveredValue207 = (int)(recoveredValue202);
                                 recoveredValue6 = recoveredValue203;
                                 recoveredValue7 = recoveredValue204;
                                 recoveredValue8 = recoveredValue205;
                                 recoveredValue9 = recoveredValue206;
                                 recoveredValue10 = recoveredValue207;
                                 continue looprecoveredValue11;
                              } else {
                                 com.spire.presentation.packages.sprnnp recoveredValue208 = arg0[recoveredValue198];
                                 int recoveredValue209 = ((com.spire.presentation.packages.sprnnp)(recoveredValue208)).spr_u203C__u2508_();
                                 int recoveredValue210 = (recoveredValue209 % 2);
                                 int recoveredValue211 = recoveredValue210;
                                 int recoveredValue212 = recoveredValue9 + (1);
                                 int recoveredValue213 = (int)(recoveredValue198);
                                 int recoveredValue214 = (int)(recoveredValue199);
                                 int recoveredValue215 = (int)(recoveredValue211);
                                 int recoveredValue216 = (int)(recoveredValue212);
                                 int recoveredValue217 = (int)(recoveredValue212);
                                 recoveredValue6 = recoveredValue213;
                                 recoveredValue7 = recoveredValue214;
                                 recoveredValue8 = recoveredValue215;
                                 recoveredValue9 = recoveredValue216;
                                 recoveredValue10 = recoveredValue217;
                                 continue looprecoveredValue11;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprnnp recoveredValue218 = arg0[recoveredValue6];
                           ((java.lang.Object[])(recoveredValue1))[recoveredValue175] = recoveredValue218;
                           int recoveredValue219 = (arg1 + recoveredValue9);
                           int recoveredValue220 = recoveredValue219;
                           int recoveredValue221 = 1;
                           int recoveredValue222 = arg0.length;
                           if (recoveredValue220 >= recoveredValue222) {
                              int recoveredValue223 = -1;
                              int recoveredValue224 = recoveredValue9 + (1);
                              int recoveredValue225 = (int)(recoveredValue220);
                              int recoveredValue226 = (int)(recoveredValue221);
                              int recoveredValue227 = (int)(recoveredValue223);
                              int recoveredValue228 = (int)(recoveredValue224);
                              int recoveredValue229 = (int)(recoveredValue224);
                              recoveredValue6 = recoveredValue225;
                              recoveredValue7 = recoveredValue226;
                              recoveredValue8 = recoveredValue227;
                              recoveredValue9 = recoveredValue228;
                              recoveredValue10 = recoveredValue229;
                              continue looprecoveredValue11;
                           } else {
                              com.spire.presentation.packages.sprnnp recoveredValue230 = arg0[recoveredValue220];
                              int recoveredValue231 = ((com.spire.presentation.packages.sprnnp)(recoveredValue230)).spr_u203C__u2508_();
                              int recoveredValue232 = (recoveredValue231 % 2);
                              int recoveredValue233 = recoveredValue232;
                              int recoveredValue234 = recoveredValue9 + (1);
                              int recoveredValue235 = (int)(recoveredValue220);
                              int recoveredValue236 = (int)(recoveredValue221);
                              int recoveredValue237 = (int)(recoveredValue233);
                              int recoveredValue238 = (int)(recoveredValue234);
                              int recoveredValue239 = (int)(recoveredValue234);
                              recoveredValue6 = recoveredValue235;
                              recoveredValue7 = recoveredValue236;
                              recoveredValue8 = recoveredValue237;
                              recoveredValue9 = recoveredValue238;
                              recoveredValue10 = recoveredValue239;
                              continue looprecoveredValue11;
                           }
                        }
                     } else {
                        int recoveredValue240 = recoveredValue7 + (1);
                        int recoveredValue241 = recoveredValue9 + (1);
                        int recoveredValue242 = (int)(recoveredValue6);
                        int recoveredValue243 = (int)(recoveredValue240);
                        int recoveredValue244 = (int)(recoveredValue8);
                        int recoveredValue245 = (int)(recoveredValue241);
                        int recoveredValue246 = (int)(recoveredValue241);
                        recoveredValue6 = recoveredValue242;
                        recoveredValue7 = recoveredValue243;
                        recoveredValue8 = recoveredValue244;
                        recoveredValue9 = recoveredValue245;
                        recoveredValue10 = recoveredValue246;
                        continue looprecoveredValue11;
                     }
                  }
               }
            }
         }
      } else {
         return;
      }
   }

   private static char spr_u3027__u2522_(int arg0) {
      switch (arg0) {
         case 0: {
         int recoveredValue0 = (int)(8234);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               int recoveredValue2 = (int)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               return (char)((char)(recoveredValue0));
            }
         }
         }
         case 1: {
         return (char)((char)(8235));
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue6 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("C|a|~xgxa=}|~x)=\u007fxex\u007f"))))));
         throw recoveredValue6;
         }
      }
   }

   private void spr_u322B__u20E1__u252A_() {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00A9_;
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         return;
      }
      int recoveredValue1 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2031_;
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2031_;
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      com.spire.presentation.packages.sprhwp recoveredValue7 = new com.spire.presentation.packages.sprhwp();
      com.spire.presentation.packages.sprhwp recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprtvp recoveredValue10 = new com.spire.presentation.packages.sprtvp();
      com.spire.presentation.packages.sprtvp recoveredValue11 = recoveredValue10;
      int recoveredValue12 = 0;
      int recoveredValue13 = (int)(recoveredValue2);
      int recoveredValue14 = (int)(recoveredValue4);
      int recoveredValue15 = (int)(recoveredValue5);
      int recoveredValue16 = (int)(recoveredValue12);
      int recoveredValue17 = (int)(0);
      looprecoveredValue18: while (true) {
         long[] recoveredValue19 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
         int recoveredValue20 = recoveredValue19.length;
         if (recoveredValue17 >= recoveredValue20) {
            com.spire.presentation.packages.sprwvn recoveredValue22 = new com.spire.presentation.packages.sprwvn();
            com.spire.presentation.packages.sprwvn recoveredValue23 = recoveredValue22;
            int recoveredValue24 = 0;
            int recoveredValue25 = (int)(recoveredValue24);
            int recoveredValue26 = (int)(0);
            looprecoveredValue27: while (true) {
               long[] recoveredValue28 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
               int recoveredValue29 = recoveredValue28.length;
               if (recoveredValue26 >= recoveredValue29) {
                  java.util.Iterator recoveredValue30 = ((java.lang.Iterable)(recoveredValue23)).iterator();
                  java.util.Iterator recoveredValue31 = recoveredValue30;
                  java.util.Iterator recoveredValue32 = (java.util.Iterator)(recoveredValue30);
                  looprecoveredValue33: while (true) {
                     boolean recoveredValue34 = ((java.util.Iterator)(recoveredValue32)).hasNext();
                     if ((recoveredValue34 ? 1 : 0) == 0) {
                        this.spr_u2518__u252A_();
                        this.spr_u215D__u2522_();
                        boolean recoveredValue35 = ((com.spire.presentation.packages.sprapp)(this)).spr_u201D_;
                        joinrecoveredValue36: {
                  if ((recoveredValue35 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue36;
                        } else {
                           this.spr_u2517__u252A_();
                           
                           break joinrecoveredValue36;
                        }
                        }
                        boolean recoveredValue39 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2019_;
                        joinrecoveredValue40: {
                  if ((recoveredValue39 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue40;
                        } else {
                           this.spr_u2023__u252A_();
                           
                           break joinrecoveredValue40;
                        }
                        }
                        ((com.spire.presentation.packages.sprapp)(this)).spr_u00A9_ = ((1 & 1) != 0);
                        return;
                     } else {
                        java.lang.Object recoveredValue43 = ((java.util.Iterator)(recoveredValue31)).next();
                        com.spire.presentation.packages.sprttp recoveredValue44 = (com.spire.presentation.packages.sprttp)((java.lang.Object)(recoveredValue43));
                        com.spire.presentation.packages.sprttp recoveredValue45 = recoveredValue44;
                        this.spr_u222E__u2523_((com.spire.presentation.packages.sprttp)(recoveredValue45));
                        this.spr_u2031__u2523_((com.spire.presentation.packages.sprttp)(recoveredValue45));
                        java.util.Iterator recoveredValue46 = (java.util.Iterator)(recoveredValue31);
                        recoveredValue32 = recoveredValue46;
                        continue looprecoveredValue33;
                     }
                  }
               } else {
                  int recoveredValue47 = this.spr_u2327__u2523_((int)(recoveredValue25));
                  int recoveredValue48 = recoveredValue47;
                  int recoveredValue49 = (recoveredValue25 + 1);
                  int recoveredValue50 = recoveredValue49;
                  int recoveredValue51 = (int)(recoveredValue50);
                  int recoveredValue52 = (int)(recoveredValue49);
                  looprecoveredValue53: while (true) {
                     long[] recoveredValue54 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
                     int recoveredValue55 = recoveredValue54.length;
                     if (recoveredValue52 >= recoveredValue55) {
                        int recoveredValue56 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2031_;
                        int recoveredValue57 = recoveredValue56;
                        int recoveredValue58 = (recoveredValue25 - 1);
                        int recoveredValue59 = recoveredValue58;
                        int recoveredValue60 = (int)(recoveredValue57);
                        int recoveredValue61 = (int)(recoveredValue59);
                        int recoveredValue62 = (int)(recoveredValue58);
                        looprecoveredValue63: while (true) {
                           if (recoveredValue62 < 0) {
                              int recoveredValue64 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2031_;
                              int recoveredValue65 = recoveredValue64;
                              int recoveredValue66 = recoveredValue51;
                              int recoveredValue67 = (int)(recoveredValue65);
                              int recoveredValue68 = (int)(recoveredValue66);
                              int recoveredValue69 = (int)(recoveredValue51);
                              looprecoveredValue70: while (true) {
                                 long[] recoveredValue71 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
                                 int recoveredValue72 = recoveredValue71.length;
                                 if (recoveredValue69 >= recoveredValue72) {
                                    int recoveredValue73 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(recoveredValue60), (int)(recoveredValue48));
                                    int recoveredValue74 = com.spire.presentation.packages.sprapp.spr_u257D__u252A_((int)(recoveredValue73));
                                    int recoveredValue75 = recoveredValue74;
                                    int recoveredValue76 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(recoveredValue67), (int)(recoveredValue48));
                                    int recoveredValue77 = com.spire.presentation.packages.sprapp.spr_u257D__u252A_((int)(recoveredValue76));
                                    int recoveredValue78 = recoveredValue77;
                                    com.spire.presentation.packages.sprttp recoveredValue80 = new com.spire.presentation.packages.sprttp((int)(recoveredValue25), (int)(recoveredValue51), (int)(recoveredValue75), (int)(recoveredValue78), (int)(recoveredValue48));
                                    int recoveredValue81 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue23), (java.lang.Object)(recoveredValue80));
                                    int recoveredValue82 = recoveredValue51;
                                    int recoveredValue83 = (int)(recoveredValue82);
                                    int recoveredValue84 = (int)(recoveredValue82);
                                    recoveredValue25 = recoveredValue83;
                                    recoveredValue26 = recoveredValue84;
                                    continue looprecoveredValue27;
                                 } else {
                                    int recoveredValue85 = this.spr_u21A1__u2523_((int)(recoveredValue68));
                                    if (recoveredValue85 == 18) {
                                       int recoveredValue86 = recoveredValue68 + (1);
                                       int recoveredValue87 = (int)(recoveredValue67);
                                       int recoveredValue88 = (int)(recoveredValue86);
                                       int recoveredValue89 = (int)(recoveredValue86);
                                       recoveredValue67 = recoveredValue87;
                                       recoveredValue68 = recoveredValue88;
                                       recoveredValue69 = recoveredValue89;
                                       continue looprecoveredValue70;
                                    } else {
                                       int recoveredValue90 = this.spr_u2327__u2523_((int)(recoveredValue68));
                                       int recoveredValue91 = recoveredValue90;
                                       int recoveredValue92 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(recoveredValue60), (int)(recoveredValue48));
                                       int recoveredValue93 = com.spire.presentation.packages.sprapp.spr_u257D__u252A_((int)(recoveredValue92));
                                       int recoveredValue94 = recoveredValue93;
                                       int recoveredValue95 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(recoveredValue91), (int)(recoveredValue48));
                                       int recoveredValue96 = com.spire.presentation.packages.sprapp.spr_u257D__u252A_((int)(recoveredValue95));
                                       int recoveredValue97 = recoveredValue96;
                                       com.spire.presentation.packages.sprttp recoveredValue99 = new com.spire.presentation.packages.sprttp((int)(recoveredValue25), (int)(recoveredValue51), (int)(recoveredValue94), (int)(recoveredValue97), (int)(recoveredValue48));
                                       int recoveredValue100 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue23), (java.lang.Object)(recoveredValue99));
                                       int recoveredValue101 = recoveredValue51;
                                       int recoveredValue102 = (int)(recoveredValue101);
                                       int recoveredValue103 = (int)(recoveredValue101);
                                       recoveredValue25 = recoveredValue102;
                                       recoveredValue26 = recoveredValue103;
                                       continue looprecoveredValue27;
                                    }
                                 }
                              }
                           } else {
                              int recoveredValue104 = this.spr_u21A1__u2523_((int)(recoveredValue61));
                              if (recoveredValue104 == 18) {
                                 int recoveredValue105 = recoveredValue61 + (-1);
                                 int recoveredValue106 = (int)(recoveredValue60);
                                 int recoveredValue107 = (int)(recoveredValue105);
                                 int recoveredValue108 = (int)(recoveredValue105);
                                 recoveredValue60 = recoveredValue106;
                                 recoveredValue61 = recoveredValue107;
                                 recoveredValue62 = recoveredValue108;
                                 continue looprecoveredValue63;
                              } else {
                                 int recoveredValue109 = this.spr_u2327__u2523_((int)(recoveredValue61));
                                 int recoveredValue110 = recoveredValue109;
                                 int recoveredValue111 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2031_;
                                 int recoveredValue112 = recoveredValue111;
                                 int recoveredValue113 = recoveredValue51;
                                 int recoveredValue114 = (int)(recoveredValue112);
                                 int recoveredValue115 = (int)(recoveredValue113);
                                 int recoveredValue116 = (int)(recoveredValue51);
                                 looprecoveredValue117: while (true) {
                                    long[] recoveredValue118 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
                                    int recoveredValue119 = recoveredValue118.length;
                                    if (recoveredValue116 >= recoveredValue119) {
                                       int recoveredValue120 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(recoveredValue110), (int)(recoveredValue48));
                                       int recoveredValue121 = com.spire.presentation.packages.sprapp.spr_u257D__u252A_((int)(recoveredValue120));
                                       int recoveredValue122 = recoveredValue121;
                                       int recoveredValue123 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(recoveredValue114), (int)(recoveredValue48));
                                       int recoveredValue124 = com.spire.presentation.packages.sprapp.spr_u257D__u252A_((int)(recoveredValue123));
                                       int recoveredValue125 = recoveredValue124;
                                       com.spire.presentation.packages.sprttp recoveredValue127 = new com.spire.presentation.packages.sprttp((int)(recoveredValue25), (int)(recoveredValue51), (int)(recoveredValue122), (int)(recoveredValue125), (int)(recoveredValue48));
                                       int recoveredValue128 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue23), (java.lang.Object)(recoveredValue127));
                                       int recoveredValue129 = recoveredValue51;
                                       int recoveredValue130 = (int)(recoveredValue129);
                                       int recoveredValue131 = (int)(recoveredValue129);
                                       recoveredValue25 = recoveredValue130;
                                       recoveredValue26 = recoveredValue131;
                                       continue looprecoveredValue27;
                                    } else {
                                       int recoveredValue132 = this.spr_u21A1__u2523_((int)(recoveredValue115));
                                       if (recoveredValue132 == 18) {
                                          int recoveredValue133 = recoveredValue115 + (1);
                                          int recoveredValue134 = (int)(recoveredValue114);
                                          int recoveredValue135 = (int)(recoveredValue133);
                                          int recoveredValue136 = (int)(recoveredValue133);
                                          recoveredValue114 = recoveredValue134;
                                          recoveredValue115 = recoveredValue135;
                                          recoveredValue116 = recoveredValue136;
                                          continue looprecoveredValue117;
                                       } else {
                                          int recoveredValue137 = this.spr_u2327__u2523_((int)(recoveredValue115));
                                          int recoveredValue138 = recoveredValue137;
                                          int recoveredValue139 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(recoveredValue110), (int)(recoveredValue48));
                                          int recoveredValue140 = com.spire.presentation.packages.sprapp.spr_u257D__u252A_((int)(recoveredValue139));
                                          int recoveredValue141 = recoveredValue140;
                                          int recoveredValue142 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(recoveredValue138), (int)(recoveredValue48));
                                          int recoveredValue143 = com.spire.presentation.packages.sprapp.spr_u257D__u252A_((int)(recoveredValue142));
                                          int recoveredValue144 = recoveredValue143;
                                          com.spire.presentation.packages.sprttp recoveredValue146 = new com.spire.presentation.packages.sprttp((int)(recoveredValue25), (int)(recoveredValue51), (int)(recoveredValue141), (int)(recoveredValue144), (int)(recoveredValue48));
                                          int recoveredValue147 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue23), (java.lang.Object)(recoveredValue146));
                                          int recoveredValue148 = recoveredValue51;
                                          int recoveredValue149 = (int)(recoveredValue148);
                                          int recoveredValue150 = (int)(recoveredValue148);
                                          recoveredValue25 = recoveredValue149;
                                          recoveredValue26 = recoveredValue150;
                                          continue looprecoveredValue27;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue151 = this.spr_u2327__u2523_((int)(recoveredValue51));
                        if (recoveredValue151 != recoveredValue48) {
                           int recoveredValue152 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2031_;
                           int recoveredValue153 = recoveredValue152;
                           int recoveredValue154 = (recoveredValue25 - 1);
                           int recoveredValue155 = recoveredValue154;
                           int recoveredValue156 = (int)(recoveredValue153);
                           int recoveredValue157 = (int)(recoveredValue155);
                           int recoveredValue158 = (int)(recoveredValue154);
                           looprecoveredValue159: while (true) {
                              if (recoveredValue158 < 0) {
                                 int recoveredValue160 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2031_;
                                 int recoveredValue161 = recoveredValue160;
                                 int recoveredValue162 = recoveredValue51;
                                 int recoveredValue163 = (int)(recoveredValue161);
                                 int recoveredValue164 = (int)(recoveredValue162);
                                 int recoveredValue165 = (int)(recoveredValue51);
                                 looprecoveredValue166: while (true) {
                                    long[] recoveredValue167 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
                                    int recoveredValue168 = recoveredValue167.length;
                                    if (recoveredValue165 >= recoveredValue168) {
                                       int recoveredValue169 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(recoveredValue156), (int)(recoveredValue48));
                                       int recoveredValue170 = com.spire.presentation.packages.sprapp.spr_u257D__u252A_((int)(recoveredValue169));
                                       int recoveredValue171 = recoveredValue170;
                                       int recoveredValue172 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(recoveredValue163), (int)(recoveredValue48));
                                       int recoveredValue173 = com.spire.presentation.packages.sprapp.spr_u257D__u252A_((int)(recoveredValue172));
                                       int recoveredValue174 = recoveredValue173;
                                       com.spire.presentation.packages.sprttp recoveredValue176 = new com.spire.presentation.packages.sprttp((int)(recoveredValue25), (int)(recoveredValue51), (int)(recoveredValue171), (int)(recoveredValue174), (int)(recoveredValue48));
                                       int recoveredValue177 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue23), (java.lang.Object)(recoveredValue176));
                                       int recoveredValue178 = recoveredValue51;
                                       int recoveredValue179 = (int)(recoveredValue178);
                                       int recoveredValue180 = (int)(recoveredValue178);
                                       recoveredValue25 = recoveredValue179;
                                       recoveredValue26 = recoveredValue180;
                                       continue looprecoveredValue27;
                                    } else {
                                       int recoveredValue181 = this.spr_u21A1__u2523_((int)(recoveredValue164));
                                       if (recoveredValue181 == 18) {
                                          int recoveredValue182 = recoveredValue164 + (1);
                                          int recoveredValue183 = (int)(recoveredValue163);
                                          int recoveredValue184 = (int)(recoveredValue182);
                                          int recoveredValue185 = (int)(recoveredValue182);
                                          recoveredValue163 = recoveredValue183;
                                          recoveredValue164 = recoveredValue184;
                                          recoveredValue165 = recoveredValue185;
                                          continue looprecoveredValue166;
                                       } else {
                                          int recoveredValue186 = this.spr_u2327__u2523_((int)(recoveredValue164));
                                          int recoveredValue187 = recoveredValue186;
                                          int recoveredValue188 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(recoveredValue156), (int)(recoveredValue48));
                                          int recoveredValue189 = com.spire.presentation.packages.sprapp.spr_u257D__u252A_((int)(recoveredValue188));
                                          int recoveredValue190 = recoveredValue189;
                                          int recoveredValue191 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(recoveredValue187), (int)(recoveredValue48));
                                          int recoveredValue192 = com.spire.presentation.packages.sprapp.spr_u257D__u252A_((int)(recoveredValue191));
                                          int recoveredValue193 = recoveredValue192;
                                          com.spire.presentation.packages.sprttp recoveredValue195 = new com.spire.presentation.packages.sprttp((int)(recoveredValue25), (int)(recoveredValue51), (int)(recoveredValue190), (int)(recoveredValue193), (int)(recoveredValue48));
                                          int recoveredValue196 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue23), (java.lang.Object)(recoveredValue195));
                                          int recoveredValue197 = recoveredValue51;
                                          int recoveredValue198 = (int)(recoveredValue197);
                                          int recoveredValue199 = (int)(recoveredValue197);
                                          recoveredValue25 = recoveredValue198;
                                          recoveredValue26 = recoveredValue199;
                                          continue looprecoveredValue27;
                                       }
                                    }
                                 }
                              } else {
                                 int recoveredValue200 = this.spr_u21A1__u2523_((int)(recoveredValue157));
                                 if (recoveredValue200 == 18) {
                                    int recoveredValue201 = recoveredValue157 + (-1);
                                    int recoveredValue202 = (int)(recoveredValue156);
                                    int recoveredValue203 = (int)(recoveredValue201);
                                    int recoveredValue204 = (int)(recoveredValue201);
                                    recoveredValue156 = recoveredValue202;
                                    recoveredValue157 = recoveredValue203;
                                    recoveredValue158 = recoveredValue204;
                                    continue looprecoveredValue159;
                                 } else {
                                    int recoveredValue205 = this.spr_u2327__u2523_((int)(recoveredValue157));
                                    int recoveredValue206 = recoveredValue205;
                                    int recoveredValue207 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2031_;
                                    int recoveredValue208 = recoveredValue207;
                                    int recoveredValue209 = recoveredValue51;
                                    int recoveredValue210 = (int)(recoveredValue208);
                                    int recoveredValue211 = (int)(recoveredValue209);
                                    int recoveredValue212 = (int)(recoveredValue51);
                                    looprecoveredValue213: while (true) {
                                       long[] recoveredValue214 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
                                       int recoveredValue215 = recoveredValue214.length;
                                       if (recoveredValue212 >= recoveredValue215) {
                                          int recoveredValue216 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(recoveredValue206), (int)(recoveredValue48));
                                          int recoveredValue217 = com.spire.presentation.packages.sprapp.spr_u257D__u252A_((int)(recoveredValue216));
                                          int recoveredValue218 = recoveredValue217;
                                          int recoveredValue219 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(recoveredValue210), (int)(recoveredValue48));
                                          int recoveredValue220 = com.spire.presentation.packages.sprapp.spr_u257D__u252A_((int)(recoveredValue219));
                                          int recoveredValue221 = recoveredValue220;
                                          com.spire.presentation.packages.sprttp recoveredValue223 = new com.spire.presentation.packages.sprttp((int)(recoveredValue25), (int)(recoveredValue51), (int)(recoveredValue218), (int)(recoveredValue221), (int)(recoveredValue48));
                                          int recoveredValue224 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue23), (java.lang.Object)(recoveredValue223));
                                          int recoveredValue225 = recoveredValue51;
                                          int recoveredValue226 = (int)(recoveredValue225);
                                          int recoveredValue227 = (int)(recoveredValue225);
                                          recoveredValue25 = recoveredValue226;
                                          recoveredValue26 = recoveredValue227;
                                          continue looprecoveredValue27;
                                       } else {
                                          int recoveredValue228 = this.spr_u21A1__u2523_((int)(recoveredValue211));
                                          if (recoveredValue228 == 18) {
                                             int recoveredValue229 = recoveredValue211 + (1);
                                             int recoveredValue230 = (int)(recoveredValue210);
                                             int recoveredValue231 = (int)(recoveredValue229);
                                             int recoveredValue232 = (int)(recoveredValue229);
                                             recoveredValue210 = recoveredValue230;
                                             recoveredValue211 = recoveredValue231;
                                             recoveredValue212 = recoveredValue232;
                                             continue looprecoveredValue213;
                                          } else {
                                             int recoveredValue233 = this.spr_u2327__u2523_((int)(recoveredValue211));
                                             int recoveredValue234 = recoveredValue233;
                                             int recoveredValue235 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(recoveredValue206), (int)(recoveredValue48));
                                             int recoveredValue236 = com.spire.presentation.packages.sprapp.spr_u257D__u252A_((int)(recoveredValue235));
                                             int recoveredValue237 = recoveredValue236;
                                             int recoveredValue238 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(recoveredValue234), (int)(recoveredValue48));
                                             int recoveredValue239 = com.spire.presentation.packages.sprapp.spr_u257D__u252A_((int)(recoveredValue238));
                                             int recoveredValue240 = recoveredValue239;
                                             com.spire.presentation.packages.sprttp recoveredValue242 = new com.spire.presentation.packages.sprttp((int)(recoveredValue25), (int)(recoveredValue51), (int)(recoveredValue237), (int)(recoveredValue240), (int)(recoveredValue48));
                                             int recoveredValue243 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue23), (java.lang.Object)(recoveredValue242));
                                             int recoveredValue244 = recoveredValue51;
                                             int recoveredValue245 = (int)(recoveredValue244);
                                             int recoveredValue246 = (int)(recoveredValue244);
                                             recoveredValue25 = recoveredValue245;
                                             recoveredValue26 = recoveredValue246;
                                             continue looprecoveredValue27;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           int recoveredValue247 = recoveredValue51 + (1);
                           int recoveredValue248 = (int)(recoveredValue247);
                           int recoveredValue249 = (int)(recoveredValue247);
                           recoveredValue51 = recoveredValue248;
                           recoveredValue52 = recoveredValue249;
                           continue looprecoveredValue53;
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue250 = this.spr_u21A1__u2523_((int)(recoveredValue16));
            int recoveredValue251 = recoveredValue250;
            int recoveredValue298;
            int recoveredValue299;
            joinrecoveredValue252: {
      if (recoveredValue250 == 6) {
               this.spr_u2022__u2523_((int)(recoveredValue16), (int)(recoveredValue13));
               if (recoveredValue14 >= 60) {
                  recoveredValue298 = (int)(recoveredValue14);
      recoveredValue299 = (int)(recoveredValue15);
                  break joinrecoveredValue252;
               } else {
                  int recoveredValue254 = recoveredValue14 + (1);
                  ((com.spire.presentation.packages.sprtvp)(recoveredValue11)).spr_u2554__u00B6_((int)(recoveredValue14));
                  ((com.spire.presentation.packages.sprhwp)(recoveredValue8)).spr_u00B6__u2522_((int)(recoveredValue15));
                  int recoveredValue255 = (recoveredValue254 | 1);
                  int recoveredValue256 = recoveredValue255;
                  int recoveredValue260;
                  joinrecoveredValue257: {
            if (recoveredValue251 != 6) {
                     recoveredValue260 = (int)(1);
                     break joinrecoveredValue257;
                  } else {
                     recoveredValue260 = (int)(0);
                     break joinrecoveredValue257;
                  }
                  }
                  int recoveredValue261 = recoveredValue260;
                  recoveredValue298 = (int)(recoveredValue256);
      recoveredValue299 = (int)(recoveredValue261);
                  break joinrecoveredValue252;
               }
            } else {
               if (recoveredValue251 != 7) {
                  int recoveredValue285;
                  int recoveredValue286;
                  joinrecoveredValue263: {
            if (recoveredValue251 == 1) {
                     this.spr_u2022__u2523_((int)(recoveredValue16), (int)(recoveredValue13));
                     if (recoveredValue14 >= 59) {
                        recoveredValue285 = (int)(recoveredValue14);
            recoveredValue286 = (int)(recoveredValue15);
                        break joinrecoveredValue263;
                     } else {
                        ((com.spire.presentation.packages.sprtvp)(recoveredValue11)).spr_u2554__u00B6_((int)(recoveredValue14));
                        ((com.spire.presentation.packages.sprhwp)(recoveredValue8)).spr_u00B6__u2522_((int)(recoveredValue15));
                        int recoveredValue265 = (recoveredValue14 | 1);
                        int recoveredValue266 = recoveredValue265;
                        int recoveredValue267 = recoveredValue266 + (1);
                        int recoveredValue271;
                        joinrecoveredValue268: {
                  if (recoveredValue251 != 1) {
                           recoveredValue271 = (int)(2);
                           break joinrecoveredValue268;
                        } else {
                           recoveredValue271 = (int)(0);
                           break joinrecoveredValue268;
                        }
                        }
                        int recoveredValue272 = recoveredValue271;
                        recoveredValue285 = (int)(recoveredValue267);
            recoveredValue286 = (int)(recoveredValue272);
                        break joinrecoveredValue263;
                     }
                  } else {
                     if (recoveredValue251 != 2) {
                        recoveredValue285 = (int)(recoveredValue14);
            recoveredValue286 = (int)(recoveredValue15);
                        break joinrecoveredValue263;
                     } else {
                        this.spr_u2022__u2523_((int)(recoveredValue16), (int)(recoveredValue13));
                        if (recoveredValue14 >= 59) {
                           recoveredValue285 = (int)(recoveredValue14);
            recoveredValue286 = (int)(recoveredValue15);
                           break joinrecoveredValue263;
                        } else {
                           ((com.spire.presentation.packages.sprtvp)(recoveredValue11)).spr_u2554__u00B6_((int)(recoveredValue14));
                           ((com.spire.presentation.packages.sprhwp)(recoveredValue8)).spr_u00B6__u2522_((int)(recoveredValue15));
                           int recoveredValue276 = (recoveredValue14 | 1);
                           int recoveredValue277 = recoveredValue276;
                           int recoveredValue278 = recoveredValue277 + (1);
                           int recoveredValue282;
                           joinrecoveredValue279: {
                     if (recoveredValue251 != 1) {
                              recoveredValue282 = (int)(2);
                              break joinrecoveredValue279;
                           } else {
                              recoveredValue282 = (int)(0);
                              break joinrecoveredValue279;
                           }
                           }
                           int recoveredValue283 = recoveredValue282;
                           recoveredValue285 = (int)(recoveredValue278);
            recoveredValue286 = (int)(recoveredValue283);
                           break joinrecoveredValue263;
                        }
                     }
                  }
                  }
                  recoveredValue298 = (int)(recoveredValue285);
      recoveredValue299 = (int)(recoveredValue286);
                  break joinrecoveredValue252;
               } else {
                  this.spr_u2022__u2523_((int)(recoveredValue16), (int)(recoveredValue13));
                  if (recoveredValue14 >= 60) {
                     recoveredValue298 = (int)(recoveredValue14);
      recoveredValue299 = (int)(recoveredValue15);
                     break joinrecoveredValue252;
                  } else {
                     int recoveredValue289 = recoveredValue14 + (1);
                     ((com.spire.presentation.packages.sprtvp)(recoveredValue11)).spr_u2554__u00B6_((int)(recoveredValue14));
                     ((com.spire.presentation.packages.sprhwp)(recoveredValue8)).spr_u00B6__u2522_((int)(recoveredValue15));
                     int recoveredValue290 = (recoveredValue289 | 1);
                     int recoveredValue291 = recoveredValue290;
                     int recoveredValue295;
                     joinrecoveredValue292: {
               if (recoveredValue251 != 6) {
                        recoveredValue295 = (int)(1);
                        break joinrecoveredValue292;
                     } else {
                        recoveredValue295 = (int)(0);
                        break joinrecoveredValue292;
                     }
                     }
                     int recoveredValue296 = recoveredValue295;
                     recoveredValue298 = (int)(recoveredValue291);
      recoveredValue299 = (int)(recoveredValue296);
                     break joinrecoveredValue252;
                  }
               }
            }
            }
            int recoveredValue310;
            joinrecoveredValue300: {
      if (recoveredValue251 == 19) {
               recoveredValue310 = (int)(recoveredValue13);
               break joinrecoveredValue300;
            } else {
               char recoveredValue302 = this.spr_u2588__u252A_((int)(recoveredValue16));
               boolean recoveredValue303 = com.spire.presentation.packages.sprapp.spr_u2580__u252A_((char)(recoveredValue302));
               if ((recoveredValue303 ? 1 : 0) != 0) {
                  this.spr_u2022__u2523_((int)(recoveredValue16), (int)(recoveredValue13));
                  this.spr_u2326__u252A_((int)(recoveredValue16), (int)(18));
                  recoveredValue310 = (int)(recoveredValue13);
                  break joinrecoveredValue300;
               } else {
                  if (recoveredValue251 == 18) {
                     this.spr_u2022__u2523_((int)(recoveredValue16), (int)(recoveredValue13));
                     this.spr_u2326__u252A_((int)(recoveredValue16), (int)(18));
                     recoveredValue310 = (int)(recoveredValue13);
                     break joinrecoveredValue300;
                  } else {
                     this.spr_u2022__u2523_((int)(recoveredValue16), (int)(recoveredValue298));
                     int recoveredValue306 = recoveredValue298;
                     if (recoveredValue299 != 2) {
                        if (recoveredValue299 != 1) {
                           recoveredValue310 = (int)(recoveredValue306);
                           break joinrecoveredValue300;
                        } else {
                           this.spr_u2326__u252A_((int)(recoveredValue16), (int)(4));
                           recoveredValue310 = (int)(recoveredValue306);
                           break joinrecoveredValue300;
                        }
                     } else {
                        this.spr_u2326__u252A_((int)(recoveredValue16), (int)(0));
                        recoveredValue310 = (int)(recoveredValue306);
                        break joinrecoveredValue300;
                     }
                  }
               }
            }
            }
            int recoveredValue324;
            int recoveredValue325;
            joinrecoveredValue311: {
      if (recoveredValue251 != 10) {
               recoveredValue324 = (int)(recoveredValue298);
      recoveredValue325 = (int)(recoveredValue299);
               break joinrecoveredValue311;
            } else {
               int recoveredValue313 = ((com.spire.presentation.packages.sprtvp)(recoveredValue11)).spr_u2593__u00AC_();
               if (recoveredValue313 <= 0) {
                  recoveredValue324 = (int)(recoveredValue298);
      recoveredValue325 = (int)(recoveredValue299);
                  break joinrecoveredValue311;
               } else {
                  int recoveredValue315 = ((com.spire.presentation.packages.sprtvp)(recoveredValue11)).spr_u2593__u00AC_();
                  int recoveredValue316 = (recoveredValue315 - 1);
                  int recoveredValue317 = ((com.spire.presentation.packages.sprtvp)(recoveredValue11)).spr_u2534_((int)(recoveredValue316));
                  int recoveredValue318 = recoveredValue317;
                  int recoveredValue319 = ((com.spire.presentation.packages.sprtvp)(recoveredValue11)).spr_u2593__u00AC_();
                  int recoveredValue320 = (recoveredValue319 - 1);
                  ((com.spire.presentation.packages.sprtvp)(recoveredValue11)).spr_u233B__u00A9_((int)(recoveredValue320));
                  int recoveredValue321 = ((com.spire.presentation.packages.sprhwp)(recoveredValue8)).spr_u2153__u2506_();
                  int recoveredValue322 = recoveredValue321;
                  recoveredValue324 = (int)(recoveredValue318);
      recoveredValue325 = (int)(recoveredValue322);
                  break joinrecoveredValue311;
               }
            }
            }
            int recoveredValue333;
            int recoveredValue334;
            joinrecoveredValue326: {
      if (recoveredValue251 != 19) {
               recoveredValue333 = (int)(recoveredValue324);
      recoveredValue334 = (int)(recoveredValue325);
               break joinrecoveredValue326;
            } else {
               int recoveredValue328 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2031_;
               this.spr_u2022__u2523_((int)(recoveredValue16), (int)(recoveredValue328));
               int recoveredValue329 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2031_;
               int recoveredValue330 = recoveredValue329;
               int recoveredValue331 = 0;
               ((com.spire.presentation.packages.sprtvp)(recoveredValue11)).spr_u222D_();
               ((com.spire.presentation.packages.sprhwp)(recoveredValue8)).spr_u222D_();
               recoveredValue333 = (int)(recoveredValue330);
      recoveredValue334 = (int)(recoveredValue331);
               break joinrecoveredValue326;
            }
            }
            int recoveredValue335 = recoveredValue16 + (1);
            int recoveredValue336 = (int)(recoveredValue310);
            int recoveredValue337 = (int)(recoveredValue333);
            int recoveredValue338 = (int)(recoveredValue334);
            int recoveredValue339 = (int)(recoveredValue335);
            int recoveredValue340 = (int)(recoveredValue335);
            recoveredValue13 = recoveredValue336;
            recoveredValue14 = recoveredValue337;
            recoveredValue15 = recoveredValue338;
            recoveredValue16 = recoveredValue339;
            recoveredValue17 = recoveredValue340;
            continue looprecoveredValue18;
         }
      }
   }

   private int spr_u21A1__u2523_(int arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprapp.spr_u2022_;
      long recoveredValue1 = this.spr_u2158__u2522_((int)(arg0), (int)(recoveredValue0));
      int recoveredValue2 = (int)(recoveredValue1);
      return (int)(recoveredValue2);
   }

   private static int spr_u257D__u252A_(int arg0) {
      int recoveredValue0 = (arg0 % 2);
      if (!(recoveredValue0 != 0)) {
         return (int)(0);
      }
      return (int)(4);
   }

   private void spr_u2517__u252A_() {
      long[] recoveredValue0 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
      int recoveredValue1 = recoveredValue0.length;
      long[] recoveredValue2 = new long[recoveredValue1];
      long[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = 0;
      int recoveredValue6 = -1;
      int recoveredValue7 = 0;
      int recoveredValue8 = (int)(recoveredValue4);
      int recoveredValue9 = (int)(recoveredValue5);
      int recoveredValue10 = (int)(recoveredValue6);
      int recoveredValue11 = (int)(recoveredValue7);
      int recoveredValue12 = (int)(0);
      looprecoveredValue13: while (true) {
         long[] recoveredValue14 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
         int recoveredValue15 = recoveredValue14.length;
         int recoveredValue16 = (recoveredValue15 + 1);
         if (recoveredValue12 >= recoveredValue16) {
            ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_ = recoveredValue3;
            return;
         } else {
            long[] recoveredValue17 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
            int recoveredValue18 = recoveredValue17.length;
            int recoveredValue23;
            joinrecoveredValue19: {
      if (recoveredValue11 >= recoveredValue18) {
               recoveredValue23 = (int)(-1);
               break joinrecoveredValue19;
            } else {
               int recoveredValue21 = this.spr_u2327__u2523_((int)(recoveredValue11));
               recoveredValue23 = (int)(recoveredValue21);
               break joinrecoveredValue19;
            }
            }
            int recoveredValue24 = recoveredValue23;
            if (recoveredValue24 == recoveredValue10) {
               int recoveredValue25 = recoveredValue9 + (1);
               int recoveredValue26 = recoveredValue11 + (1);
               int recoveredValue27 = (int)(recoveredValue8);
               int recoveredValue28 = (int)(recoveredValue25);
               int recoveredValue29 = (int)(recoveredValue10);
               int recoveredValue30 = (int)(recoveredValue26);
               int recoveredValue31 = (int)(recoveredValue26);
               recoveredValue8 = recoveredValue27;
               recoveredValue9 = recoveredValue28;
               recoveredValue10 = recoveredValue29;
               recoveredValue11 = recoveredValue30;
               recoveredValue12 = recoveredValue31;
               continue looprecoveredValue13;
            } else {
               if (recoveredValue9 <= 0) {
                  int recoveredValue32 = recoveredValue24;
                  int recoveredValue33 = recoveredValue11;
                  int recoveredValue34 = 0;
                  int recoveredValue35 = recoveredValue34 + (1);
                  int recoveredValue36 = recoveredValue11 + (1);
                  int recoveredValue37 = (int)(recoveredValue33);
                  int recoveredValue38 = (int)(recoveredValue35);
                  int recoveredValue39 = (int)(recoveredValue32);
                  int recoveredValue40 = (int)(recoveredValue36);
                  int recoveredValue41 = (int)(recoveredValue36);
                  recoveredValue8 = recoveredValue37;
                  recoveredValue9 = recoveredValue38;
                  recoveredValue10 = recoveredValue39;
                  recoveredValue11 = recoveredValue40;
                  recoveredValue12 = recoveredValue41;
                  continue looprecoveredValue13;
               } else {
                  int recoveredValue42 = (recoveredValue10 % 2);
                  int recoveredValue46;
                  joinrecoveredValue43: {
            if (recoveredValue42 != 1) {
                     recoveredValue46 = (int)(0);
                     break joinrecoveredValue43;
                  } else {
                     recoveredValue46 = (int)(1);
                     break joinrecoveredValue43;
                  }
                  }
                  int recoveredValue47 = recoveredValue46;
                  if (recoveredValue47 == 0) {
                     long[] recoveredValue48 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
                     int recoveredValue49 = recoveredValue48.length;
                     int recoveredValue50 = (recoveredValue49 - recoveredValue11);
                     int recoveredValue51 = recoveredValue50;
                     long[] recoveredValue52 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue52), (int)(recoveredValue8), (java.lang.Object)(recoveredValue3), (int)(recoveredValue51), (int)(recoveredValue9));
                     int recoveredValue53 = recoveredValue24;
                     int recoveredValue54 = recoveredValue11;
                     int recoveredValue55 = 0;
                     int recoveredValue56 = recoveredValue55 + (1);
                     int recoveredValue57 = recoveredValue11 + (1);
                     int recoveredValue58 = (int)(recoveredValue54);
                     int recoveredValue59 = (int)(recoveredValue56);
                     int recoveredValue60 = (int)(recoveredValue53);
                     int recoveredValue61 = (int)(recoveredValue57);
                     int recoveredValue62 = (int)(recoveredValue57);
                     recoveredValue8 = recoveredValue58;
                     recoveredValue9 = recoveredValue59;
                     recoveredValue10 = recoveredValue60;
                     recoveredValue11 = recoveredValue61;
                     recoveredValue12 = recoveredValue62;
                     continue looprecoveredValue13;
                  } else {
                     long[] recoveredValue63 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
                     com.spire.presentation.packages.sprvvja recoveredValue64 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue63));
                     com.spire.presentation.packages.sprvvja.spr_u232B__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue64), (int)(recoveredValue8), (int)(recoveredValue9));
                     int recoveredValue65 = recoveredValue8;
                     int recoveredValue66 = (int)(recoveredValue65);
                     int recoveredValue67 = (int)(recoveredValue8);
                     looprecoveredValue68: while (true) {
                        int recoveredValue69 = (recoveredValue8 + recoveredValue9);
                        if (recoveredValue67 >= recoveredValue69) {
                           long[] recoveredValue70 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
                           int recoveredValue71 = recoveredValue70.length;
                           int recoveredValue72 = (recoveredValue71 - recoveredValue11);
                           int recoveredValue73 = recoveredValue72;
                           long[] recoveredValue74 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue74), (int)(recoveredValue8), (java.lang.Object)(recoveredValue3), (int)(recoveredValue73), (int)(recoveredValue9));
                           int recoveredValue75 = recoveredValue24;
                           int recoveredValue76 = recoveredValue11;
                           int recoveredValue77 = 0;
                           int recoveredValue78 = recoveredValue77 + (1);
                           int recoveredValue79 = recoveredValue11 + (1);
                           int recoveredValue80 = (int)(recoveredValue76);
                           int recoveredValue81 = (int)(recoveredValue78);
                           int recoveredValue82 = (int)(recoveredValue75);
                           int recoveredValue83 = (int)(recoveredValue79);
                           int recoveredValue84 = (int)(recoveredValue79);
                           recoveredValue8 = recoveredValue80;
                           recoveredValue9 = recoveredValue81;
                           recoveredValue10 = recoveredValue82;
                           recoveredValue11 = recoveredValue83;
                           recoveredValue12 = recoveredValue84;
                           continue looprecoveredValue13;
                        } else {
                           char recoveredValue85 = this.spr_u2588__u252A_((int)(recoveredValue66));
                           char recoveredValue86 = recoveredValue85;
                           char recoveredValue87 = com.spire.presentation.packages.sprvmp.spr_u2530__u252A_((char)(recoveredValue85));
                           char recoveredValue88 = recoveredValue87;
                           joinrecoveredValue89: {
                     if (recoveredValue87 == recoveredValue86) {
                              
                              break joinrecoveredValue89;
                           } else {
                              this.spr_u233E__u252A_((int)(recoveredValue66), (char)(recoveredValue88));
                              
                              break joinrecoveredValue89;
                           }
                           }
                           int recoveredValue92 = recoveredValue66 + (1);
                           int recoveredValue93 = (int)(recoveredValue92);
                           int recoveredValue94 = (int)(recoveredValue92);
                           recoveredValue66 = recoveredValue93;
                           recoveredValue67 = recoveredValue94;
                           continue looprecoveredValue68;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u2031__u2523_(com.spire.presentation.packages.sprttp arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u215D__uFE34_();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (int)(recoveredValue1);
      int recoveredValue3 = (int)(recoveredValue0);
      looprecoveredValue4: while (true) {
         int recoveredValue5 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
         if (recoveredValue3 >= recoveredValue5) {
            return;
         } else {
            int recoveredValue6 = this.spr_u21A1__u2523_((int)(recoveredValue2));
            boolean recoveredValue7 = com.spire.presentation.packages.sprapp.spr_u253C__u252A_((int)(recoveredValue6));
            if ((recoveredValue7 ? 1 : 0) == 0) {
               int recoveredValue8 = recoveredValue2 + (1);
               int recoveredValue9 = (int)(recoveredValue8);
               int recoveredValue10 = (int)(recoveredValue8);
               recoveredValue2 = recoveredValue9;
               recoveredValue3 = recoveredValue10;
               continue looprecoveredValue4;
            } else {
               int recoveredValue11 = recoveredValue2;
               int recoveredValue12 = recoveredValue2;
               int recoveredValue13 = (int)(recoveredValue12);
               int recoveredValue14 = (int)(recoveredValue2);
               looprecoveredValue15: while (true) {
                  int recoveredValue16 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
                  if (recoveredValue14 >= recoveredValue16) {
                     int recoveredValue17 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u215D__uFE34_();
                     int recoveredValue33;
                     joinrecoveredValue18: {
               if (recoveredValue11 != recoveredValue17) {
                        int recoveredValue19 = (recoveredValue11 - 1);
                        int recoveredValue20 = this.spr_u21A1__u2523_((int)(recoveredValue19));
                        int recoveredValue21 = recoveredValue20;
                        int recoveredValue28;
                        joinrecoveredValue22: {
                  if (recoveredValue20 == 15) {
                           int recoveredValue23 = 4;
                           recoveredValue28 = (int)(recoveredValue23);
                           break joinrecoveredValue22;
                        } else {
                           if (recoveredValue21 != 12) {
                              recoveredValue28 = (int)(recoveredValue21);
                              break joinrecoveredValue22;
                           } else {
                              int recoveredValue26 = 4;
                              recoveredValue28 = (int)(recoveredValue26);
                              break joinrecoveredValue22;
                           }
                        }
                        }
                        recoveredValue33 = (int)(recoveredValue28);
                        break joinrecoveredValue18;
                     } else {
                        int recoveredValue30 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u25A1__u252A_();
                        int recoveredValue31 = recoveredValue30;
                        recoveredValue33 = (int)(recoveredValue31);
                        break joinrecoveredValue18;
                     }
                     }
                     int recoveredValue34 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
                     int recoveredValue49;
                     joinrecoveredValue35: {
               if (recoveredValue13 != recoveredValue34) {
                        int recoveredValue36 = this.spr_u21A1__u2523_((int)(recoveredValue13));
                        int recoveredValue37 = recoveredValue36;
                        int recoveredValue44;
                        joinrecoveredValue38: {
                  if (recoveredValue36 == 15) {
                           int recoveredValue39 = 4;
                           recoveredValue44 = (int)(recoveredValue39);
                           break joinrecoveredValue38;
                        } else {
                           if (recoveredValue37 != 12) {
                              recoveredValue44 = (int)(recoveredValue37);
                              break joinrecoveredValue38;
                           } else {
                              int recoveredValue42 = 4;
                              recoveredValue44 = (int)(recoveredValue42);
                              break joinrecoveredValue38;
                           }
                        }
                        }
                        recoveredValue49 = (int)(recoveredValue44);
                        break joinrecoveredValue35;
                     } else {
                        int recoveredValue46 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u215E__u2522_();
                        int recoveredValue47 = recoveredValue46;
                        recoveredValue49 = (int)(recoveredValue47);
                        break joinrecoveredValue35;
                     }
                     }
                     int recoveredValue57;
                     joinrecoveredValue50: {
               if (recoveredValue33 != recoveredValue49) {
                        int recoveredValue51 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2533__u252A_();
                        int recoveredValue52 = com.spire.presentation.packages.sprapp.spr_u257D__u252A_((int)(recoveredValue51));
                        int recoveredValue53 = recoveredValue52;
                        recoveredValue57 = (int)(recoveredValue53);
                        break joinrecoveredValue50;
                     } else {
                        int recoveredValue55 = recoveredValue33;
                        recoveredValue57 = (int)(recoveredValue55);
                        break joinrecoveredValue50;
                     }
                     }
                     int recoveredValue58 = recoveredValue11;
                     int recoveredValue59 = (int)(recoveredValue58);
                     int recoveredValue60 = (int)(recoveredValue58);
                     looprecoveredValue61: while (true) {
                        if (recoveredValue60 >= recoveredValue13) {
                           int recoveredValue62 = recoveredValue13;
                           int recoveredValue63 = recoveredValue62 + (1);
                           int recoveredValue64 = (int)(recoveredValue63);
                           int recoveredValue65 = (int)(recoveredValue63);
                           recoveredValue2 = recoveredValue64;
                           recoveredValue3 = recoveredValue65;
                           continue looprecoveredValue4;
                        } else {
                           int recoveredValue66 = recoveredValue59 + (1);
                           this.spr_u2326__u252A_((int)(recoveredValue59), (int)(recoveredValue57));
                           int recoveredValue67 = (int)(recoveredValue66);
                           int recoveredValue68 = (int)(recoveredValue66);
                           recoveredValue59 = recoveredValue67;
                           recoveredValue60 = recoveredValue68;
                           continue looprecoveredValue61;
                        }
                     }
                  } else {
                     int recoveredValue69 = this.spr_u21A1__u2523_((int)(recoveredValue13));
                     boolean recoveredValue70 = com.spire.presentation.packages.sprapp.spr_u253C__u252A_((int)(recoveredValue69));
                     if ((recoveredValue70 ? 1 : 0) != 0) {
                        int recoveredValue71 = recoveredValue13 + (1);
                        int recoveredValue72 = (int)(recoveredValue71);
                        int recoveredValue73 = (int)(recoveredValue71);
                        recoveredValue13 = recoveredValue72;
                        recoveredValue14 = recoveredValue73;
                        continue looprecoveredValue15;
                     } else {
                        int recoveredValue74 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u215D__uFE34_();
                        int recoveredValue90;
                        joinrecoveredValue75: {
                  if (recoveredValue11 != recoveredValue74) {
                           int recoveredValue76 = (recoveredValue11 - 1);
                           int recoveredValue77 = this.spr_u21A1__u2523_((int)(recoveredValue76));
                           int recoveredValue78 = recoveredValue77;
                           int recoveredValue85;
                           joinrecoveredValue79: {
                     if (recoveredValue77 == 15) {
                              int recoveredValue80 = 4;
                              recoveredValue85 = (int)(recoveredValue80);
                              break joinrecoveredValue79;
                           } else {
                              if (recoveredValue78 != 12) {
                                 recoveredValue85 = (int)(recoveredValue78);
                                 break joinrecoveredValue79;
                              } else {
                                 int recoveredValue83 = 4;
                                 recoveredValue85 = (int)(recoveredValue83);
                                 break joinrecoveredValue79;
                              }
                           }
                           }
                           recoveredValue90 = (int)(recoveredValue85);
                           break joinrecoveredValue75;
                        } else {
                           int recoveredValue87 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u25A1__u252A_();
                           int recoveredValue88 = recoveredValue87;
                           recoveredValue90 = (int)(recoveredValue88);
                           break joinrecoveredValue75;
                        }
                        }
                        int recoveredValue91 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
                        int recoveredValue106;
                        joinrecoveredValue92: {
                  if (recoveredValue13 != recoveredValue91) {
                           int recoveredValue93 = this.spr_u21A1__u2523_((int)(recoveredValue13));
                           int recoveredValue94 = recoveredValue93;
                           int recoveredValue101;
                           joinrecoveredValue95: {
                     if (recoveredValue93 == 15) {
                              int recoveredValue96 = 4;
                              recoveredValue101 = (int)(recoveredValue96);
                              break joinrecoveredValue95;
                           } else {
                              if (recoveredValue94 != 12) {
                                 recoveredValue101 = (int)(recoveredValue94);
                                 break joinrecoveredValue95;
                              } else {
                                 int recoveredValue99 = 4;
                                 recoveredValue101 = (int)(recoveredValue99);
                                 break joinrecoveredValue95;
                              }
                           }
                           }
                           recoveredValue106 = (int)(recoveredValue101);
                           break joinrecoveredValue92;
                        } else {
                           int recoveredValue103 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u215E__u2522_();
                           int recoveredValue104 = recoveredValue103;
                           recoveredValue106 = (int)(recoveredValue104);
                           break joinrecoveredValue92;
                        }
                        }
                        int recoveredValue114;
                        joinrecoveredValue107: {
                  if (recoveredValue90 != recoveredValue106) {
                           int recoveredValue108 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2533__u252A_();
                           int recoveredValue109 = com.spire.presentation.packages.sprapp.spr_u257D__u252A_((int)(recoveredValue108));
                           int recoveredValue110 = recoveredValue109;
                           recoveredValue114 = (int)(recoveredValue110);
                           break joinrecoveredValue107;
                        } else {
                           int recoveredValue112 = recoveredValue90;
                           recoveredValue114 = (int)(recoveredValue112);
                           break joinrecoveredValue107;
                        }
                        }
                        int recoveredValue115 = recoveredValue11;
                        int recoveredValue116 = (int)(recoveredValue115);
                        int recoveredValue117 = (int)(recoveredValue115);
                        looprecoveredValue118: while (true) {
                           if (recoveredValue117 >= recoveredValue13) {
                              int recoveredValue119 = recoveredValue13;
                              int recoveredValue120 = recoveredValue119 + (1);
                              int recoveredValue121 = (int)(recoveredValue120);
                              int recoveredValue122 = (int)(recoveredValue120);
                              recoveredValue2 = recoveredValue121;
                              recoveredValue3 = recoveredValue122;
                              continue looprecoveredValue4;
                           } else {
                              int recoveredValue123 = recoveredValue116 + (1);
                              this.spr_u2326__u252A_((int)(recoveredValue116), (int)(recoveredValue114));
                              int recoveredValue124 = (int)(recoveredValue123);
                              int recoveredValue125 = (int)(recoveredValue123);
                              recoveredValue116 = recoveredValue124;
                              recoveredValue117 = recoveredValue125;
                              continue looprecoveredValue118;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u2518__u252A_() {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         long[] recoveredValue4 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
         int recoveredValue5 = recoveredValue4.length;
         if (recoveredValue2 >= recoveredValue5) {
            return;
         } else {
            int recoveredValue6 = this.spr_u21A1__u2523_((int)(recoveredValue1));
            int recoveredValue7 = recoveredValue6;
            int recoveredValue8 = this.spr_u2327__u2523_((int)(recoveredValue1));
            int recoveredValue9 = recoveredValue8;
            int recoveredValue10 = (recoveredValue8 % 2);
            joinrecoveredValue11: {
      if (recoveredValue10 != 0) {
               if (recoveredValue7 == 0) {
                  int recoveredValue12 = (recoveredValue9 + 1);
                  this.spr_u2022__u2523_((int)(recoveredValue1), (int)(recoveredValue12));
                  
                  break joinrecoveredValue11;
               } else {
                  if (recoveredValue7 == 15) {
                     int recoveredValue14 = (recoveredValue9 + 1);
                     this.spr_u2022__u2523_((int)(recoveredValue1), (int)(recoveredValue14));
                     
                     break joinrecoveredValue11;
                  } else {
                     if (recoveredValue7 != 12) {
                        
                        break joinrecoveredValue11;
                     } else {
                        int recoveredValue17 = (recoveredValue9 + 1);
                        this.spr_u2022__u2523_((int)(recoveredValue1), (int)(recoveredValue17));
                        
                        break joinrecoveredValue11;
                     }
                  }
               }
            } else {
               if (recoveredValue7 != 4) {
                  if (recoveredValue7 == 15) {
                     int recoveredValue19 = (recoveredValue9 + 2);
                     this.spr_u2022__u2523_((int)(recoveredValue1), (int)(recoveredValue19));
                     
                     break joinrecoveredValue11;
                  } else {
                     if (recoveredValue7 != 12) {
                        
                        break joinrecoveredValue11;
                     } else {
                        int recoveredValue22 = (recoveredValue9 + 2);
                        this.spr_u2022__u2523_((int)(recoveredValue1), (int)(recoveredValue22));
                        
                        break joinrecoveredValue11;
                     }
                  }
               } else {
                  int recoveredValue24 = (recoveredValue9 + 1);
                  this.spr_u2022__u2523_((int)(recoveredValue1), (int)(recoveredValue24));
                  
                  break joinrecoveredValue11;
               }
            }
            }
            int recoveredValue26 = recoveredValue1 + (1);
            int recoveredValue27 = (int)(recoveredValue26);
            int recoveredValue28 = (int)(recoveredValue26);
            recoveredValue1 = recoveredValue27;
            recoveredValue2 = recoveredValue28;
            continue looprecoveredValue3;
         }
      }
   }

   private static boolean spr_u253C__u252A_(int arg0) {
      if (arg0 == 21) {
         return ((1 & 1) != 0);
      } else {
         if (arg0 == 22) {
            return ((1 & 1) != 0);
         } else {
            if (arg0 == 19) {
               return ((1 & 1) != 0);
            } else {
               if (arg0 == 20) {
                  return ((1 & 1) != 0);
               } else {
                  if (!(arg0 != 18)) {
                     return ((1 & 1) != 0);
                  }
                  return ((0 & 1) != 0);
               }
            }
         }
      }
   }

   private void spr_u2023__u252A_() {
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      int recoveredValue2 = -1;
      int recoveredValue3 = -1;
      int recoveredValue4 = 0;
      int recoveredValue5 = 0;
      int recoveredValue6 = 0;
      int recoveredValue7 = 0;
      int recoveredValue8 = (int)(recoveredValue0);
      int recoveredValue9 = (int)(recoveredValue1);
      int recoveredValue10 = (int)(recoveredValue2);
      int recoveredValue11 = (int)(recoveredValue3);
      int recoveredValue12 = (int)(recoveredValue4);
      int recoveredValue13 = (int)(recoveredValue5);
      int recoveredValue14 = (int)(recoveredValue6);
      int recoveredValue15 = (int)(recoveredValue7);
      int recoveredValue16 = (int)(0);
      looprecoveredValue17: while (true) {
         long[] recoveredValue18 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
         int recoveredValue19 = recoveredValue18.length;
         int recoveredValue20 = (recoveredValue19 + 1);
         if (recoveredValue16 >= recoveredValue20) {
            return;
         } else {
            long[] recoveredValue21 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
            int recoveredValue22 = recoveredValue21.length;
            int recoveredValue32;
            int recoveredValue33;
            int recoveredValue34;
            joinrecoveredValue23: {
      if (recoveredValue15 >= recoveredValue22) {
               int recoveredValue24 = 65535;
               int recoveredValue25 = -1;
               recoveredValue32 = (int)(recoveredValue24);
      recoveredValue33 = (int)(recoveredValue25);
      recoveredValue34 = (int)(recoveredValue24);
               break joinrecoveredValue23;
            } else {
               char recoveredValue27 = this.spr_u2588__u252A_((int)(recoveredValue15));
               char recoveredValue28 = recoveredValue27;
               int recoveredValue29 = this.spr_u2327__u2523_((int)(recoveredValue15));
               int recoveredValue30 = recoveredValue29;
               recoveredValue32 = (int)(recoveredValue28);
      recoveredValue33 = (int)(recoveredValue30);
      recoveredValue34 = (int)(recoveredValue28);
               break joinrecoveredValue23;
            }
            }
            boolean recoveredValue35 = com.spire.presentation.packages.sprapp.spr_u2580__u252A_((char)((char)(recoveredValue34)));
            if ((recoveredValue35 ? 1 : 0) == 0) {
               if (recoveredValue33 == recoveredValue11) {
                  int recoveredValue36 = recoveredValue9 + (1);
                  int recoveredValue37 = (recoveredValue11 % 2);
                  int recoveredValue41;
                  joinrecoveredValue38: {
            if (recoveredValue37 != 0) {
                     recoveredValue41 = (int)(0);
                     break joinrecoveredValue38;
                  } else {
                     recoveredValue41 = (int)(1);
                     break joinrecoveredValue38;
                  }
                  }
                  int recoveredValue42 = recoveredValue41;
                  int recoveredValue63;
                  int recoveredValue64;
                  int recoveredValue65;
                  joinrecoveredValue43: {
            if (recoveredValue42 == 0) {
                     recoveredValue63 = (int)(recoveredValue12);
            recoveredValue64 = (int)(recoveredValue13);
            recoveredValue65 = (int)(recoveredValue14);
                     break joinrecoveredValue43;
                  } else {
                     int recoveredValue45 = com.spire.presentation.packages.sprmnp.spr_u2545__u252A_((char)((char)(recoveredValue32)));
                     int recoveredValue46 = recoveredValue45;
                     if (recoveredValue45 == 12) {
                        int recoveredValue47 = 1;
                        recoveredValue63 = (int)(recoveredValue47);
            recoveredValue64 = (int)(recoveredValue13);
            recoveredValue65 = (int)(recoveredValue14);
                        break joinrecoveredValue43;
                     } else {
                        if (recoveredValue46 != 15) {
                           if (recoveredValue32 == 43) {
                              int recoveredValue49 = 1;
                              recoveredValue63 = (int)(recoveredValue12);
            recoveredValue64 = (int)(recoveredValue13);
            recoveredValue65 = (int)(recoveredValue49);
                              break joinrecoveredValue43;
                           } else {
                              if (recoveredValue32 == 45) {
                                 int recoveredValue51 = 1;
                                 recoveredValue63 = (int)(recoveredValue12);
            recoveredValue64 = (int)(recoveredValue13);
            recoveredValue65 = (int)(recoveredValue51);
                                 break joinrecoveredValue43;
                              } else {
                                 if (recoveredValue32 != 47) {
                                    if (recoveredValue32 == 44) {
                                       recoveredValue63 = (int)(recoveredValue12);
            recoveredValue64 = (int)(recoveredValue13);
            recoveredValue65 = (int)(recoveredValue14);
                                       break joinrecoveredValue43;
                                    } else {
                                       if (recoveredValue32 == 46) {
                                          recoveredValue63 = (int)(recoveredValue12);
            recoveredValue64 = (int)(recoveredValue13);
            recoveredValue65 = (int)(recoveredValue14);
                                          break joinrecoveredValue43;
                                       } else {
                                          if (recoveredValue32 == 58) {
                                             recoveredValue63 = (int)(recoveredValue12);
            recoveredValue64 = (int)(recoveredValue13);
            recoveredValue65 = (int)(recoveredValue14);
                                             break joinrecoveredValue43;
                                          } else {
                                             if (recoveredValue32 == 1548) {
                                                recoveredValue63 = (int)(recoveredValue12);
            recoveredValue64 = (int)(recoveredValue13);
            recoveredValue65 = (int)(recoveredValue14);
                                                break joinrecoveredValue43;
                                             } else {
                                                int recoveredValue57 = 1;
                                                recoveredValue63 = (int)(recoveredValue12);
            recoveredValue64 = (int)(recoveredValue57);
            recoveredValue65 = (int)(recoveredValue14);
                                                break joinrecoveredValue43;
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue59 = 1;
                                    recoveredValue63 = (int)(recoveredValue12);
            recoveredValue64 = (int)(recoveredValue13);
            recoveredValue65 = (int)(recoveredValue59);
                                    break joinrecoveredValue43;
                                 }
                              }
                           }
                        } else {
                           int recoveredValue61 = 1;
                           recoveredValue63 = (int)(recoveredValue61);
            recoveredValue64 = (int)(recoveredValue13);
            recoveredValue65 = (int)(recoveredValue14);
                           break joinrecoveredValue43;
                        }
                     }
                  }
                  }
                  int recoveredValue66 = recoveredValue15 + (1);
                  int recoveredValue67 = (int)(recoveredValue8);
                  int recoveredValue68 = (int)(recoveredValue36);
                  int recoveredValue69 = (int)(recoveredValue10);
                  int recoveredValue70 = (int)(recoveredValue11);
                  int recoveredValue71 = (int)(recoveredValue63);
                  int recoveredValue72 = (int)(recoveredValue64);
                  int recoveredValue73 = (int)(recoveredValue65);
                  int recoveredValue74 = (int)(recoveredValue66);
                  int recoveredValue75 = (int)(recoveredValue66);
                  recoveredValue8 = recoveredValue67;
                  recoveredValue9 = recoveredValue68;
                  recoveredValue10 = recoveredValue69;
                  recoveredValue11 = recoveredValue70;
                  recoveredValue12 = recoveredValue71;
                  recoveredValue13 = recoveredValue72;
                  recoveredValue14 = recoveredValue73;
                  recoveredValue15 = recoveredValue74;
                  recoveredValue16 = recoveredValue75;
                  continue looprecoveredValue17;
               } else {
                  if (recoveredValue12 == 0) {
                     int recoveredValue76 = recoveredValue11;
                     int recoveredValue77 = recoveredValue33;
                     int recoveredValue78 = recoveredValue15;
                     int recoveredValue79 = 0;
                     int recoveredValue80 = 0;
                     int recoveredValue81 = 0;
                     int recoveredValue82 = 0;
                     int recoveredValue83 = recoveredValue79 + (1);
                     int recoveredValue84 = (recoveredValue77 % 2);
                     int recoveredValue88;
                     joinrecoveredValue85: {
               if (recoveredValue84 != 0) {
                        recoveredValue88 = (int)(0);
                        break joinrecoveredValue85;
                     } else {
                        recoveredValue88 = (int)(1);
                        break joinrecoveredValue85;
                     }
                     }
                     int recoveredValue89 = recoveredValue88;
                     int recoveredValue110;
                     int recoveredValue111;
                     int recoveredValue112;
                     joinrecoveredValue90: {
               if (recoveredValue89 == 0) {
                        recoveredValue110 = (int)(recoveredValue80);
               recoveredValue111 = (int)(recoveredValue81);
               recoveredValue112 = (int)(recoveredValue82);
                        break joinrecoveredValue90;
                     } else {
                        int recoveredValue92 = com.spire.presentation.packages.sprmnp.spr_u2545__u252A_((char)((char)(recoveredValue32)));
                        int recoveredValue93 = recoveredValue92;
                        if (recoveredValue92 == 12) {
                           int recoveredValue94 = 1;
                           recoveredValue110 = (int)(recoveredValue94);
               recoveredValue111 = (int)(recoveredValue81);
               recoveredValue112 = (int)(recoveredValue82);
                           break joinrecoveredValue90;
                        } else {
                           if (recoveredValue93 != 15) {
                              if (recoveredValue32 == 43) {
                                 int recoveredValue96 = 1;
                                 recoveredValue110 = (int)(recoveredValue80);
               recoveredValue111 = (int)(recoveredValue81);
               recoveredValue112 = (int)(recoveredValue96);
                                 break joinrecoveredValue90;
                              } else {
                                 if (recoveredValue32 == 45) {
                                    int recoveredValue98 = 1;
                                    recoveredValue110 = (int)(recoveredValue80);
               recoveredValue111 = (int)(recoveredValue81);
               recoveredValue112 = (int)(recoveredValue98);
                                    break joinrecoveredValue90;
                                 } else {
                                    if (recoveredValue32 != 47) {
                                       if (recoveredValue32 == 44) {
                                          recoveredValue110 = (int)(recoveredValue80);
               recoveredValue111 = (int)(recoveredValue81);
               recoveredValue112 = (int)(recoveredValue82);
                                          break joinrecoveredValue90;
                                       } else {
                                          if (recoveredValue32 == 46) {
                                             recoveredValue110 = (int)(recoveredValue80);
               recoveredValue111 = (int)(recoveredValue81);
               recoveredValue112 = (int)(recoveredValue82);
                                             break joinrecoveredValue90;
                                          } else {
                                             if (recoveredValue32 == 58) {
                                                recoveredValue110 = (int)(recoveredValue80);
               recoveredValue111 = (int)(recoveredValue81);
               recoveredValue112 = (int)(recoveredValue82);
                                                break joinrecoveredValue90;
                                             } else {
                                                if (recoveredValue32 == 1548) {
                                                   recoveredValue110 = (int)(recoveredValue80);
               recoveredValue111 = (int)(recoveredValue81);
               recoveredValue112 = (int)(recoveredValue82);
                                                   break joinrecoveredValue90;
                                                } else {
                                                   int recoveredValue104 = 1;
                                                   recoveredValue110 = (int)(recoveredValue80);
               recoveredValue111 = (int)(recoveredValue104);
               recoveredValue112 = (int)(recoveredValue82);
                                                   break joinrecoveredValue90;
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       int recoveredValue106 = 1;
                                       recoveredValue110 = (int)(recoveredValue80);
               recoveredValue111 = (int)(recoveredValue81);
               recoveredValue112 = (int)(recoveredValue106);
                                       break joinrecoveredValue90;
                                    }
                                 }
                              }
                           } else {
                              int recoveredValue108 = 1;
                              recoveredValue110 = (int)(recoveredValue108);
               recoveredValue111 = (int)(recoveredValue81);
               recoveredValue112 = (int)(recoveredValue82);
                              break joinrecoveredValue90;
                           }
                        }
                     }
                     }
                     int recoveredValue113 = recoveredValue15 + (1);
                     int recoveredValue114 = (int)(recoveredValue78);
                     int recoveredValue115 = (int)(recoveredValue83);
                     int recoveredValue116 = (int)(recoveredValue76);
                     int recoveredValue117 = (int)(recoveredValue77);
                     int recoveredValue118 = (int)(recoveredValue110);
                     int recoveredValue119 = (int)(recoveredValue111);
                     int recoveredValue120 = (int)(recoveredValue112);
                     int recoveredValue121 = (int)(recoveredValue113);
                     int recoveredValue122 = (int)(recoveredValue113);
                     recoveredValue8 = recoveredValue114;
                     recoveredValue9 = recoveredValue115;
                     recoveredValue10 = recoveredValue116;
                     recoveredValue11 = recoveredValue117;
                     recoveredValue12 = recoveredValue118;
                     recoveredValue13 = recoveredValue119;
                     recoveredValue14 = recoveredValue120;
                     recoveredValue15 = recoveredValue121;
                     recoveredValue16 = recoveredValue122;
                     continue looprecoveredValue17;
                  } else {
                     if (recoveredValue13 != 0) {
                        int recoveredValue123 = recoveredValue11;
                        int recoveredValue124 = recoveredValue33;
                        int recoveredValue125 = recoveredValue15;
                        int recoveredValue126 = 0;
                        int recoveredValue127 = 0;
                        int recoveredValue128 = 0;
                        int recoveredValue129 = 0;
                        int recoveredValue130 = recoveredValue126 + (1);
                        int recoveredValue131 = (recoveredValue124 % 2);
                        int recoveredValue135;
                        joinrecoveredValue132: {
                  if (recoveredValue131 != 0) {
                           recoveredValue135 = (int)(0);
                           break joinrecoveredValue132;
                        } else {
                           recoveredValue135 = (int)(1);
                           break joinrecoveredValue132;
                        }
                        }
                        int recoveredValue136 = recoveredValue135;
                        int recoveredValue157;
                        int recoveredValue158;
                        int recoveredValue159;
                        joinrecoveredValue137: {
                  if (recoveredValue136 == 0) {
                           recoveredValue157 = (int)(recoveredValue127);
                  recoveredValue158 = (int)(recoveredValue128);
                  recoveredValue159 = (int)(recoveredValue129);
                           break joinrecoveredValue137;
                        } else {
                           int recoveredValue139 = com.spire.presentation.packages.sprmnp.spr_u2545__u252A_((char)((char)(recoveredValue32)));
                           int recoveredValue140 = recoveredValue139;
                           if (recoveredValue139 == 12) {
                              int recoveredValue141 = 1;
                              recoveredValue157 = (int)(recoveredValue141);
                  recoveredValue158 = (int)(recoveredValue128);
                  recoveredValue159 = (int)(recoveredValue129);
                              break joinrecoveredValue137;
                           } else {
                              if (recoveredValue140 != 15) {
                                 if (recoveredValue32 == 43) {
                                    int recoveredValue143 = 1;
                                    recoveredValue157 = (int)(recoveredValue127);
                  recoveredValue158 = (int)(recoveredValue128);
                  recoveredValue159 = (int)(recoveredValue143);
                                    break joinrecoveredValue137;
                                 } else {
                                    if (recoveredValue32 == 45) {
                                       int recoveredValue145 = 1;
                                       recoveredValue157 = (int)(recoveredValue127);
                  recoveredValue158 = (int)(recoveredValue128);
                  recoveredValue159 = (int)(recoveredValue145);
                                       break joinrecoveredValue137;
                                    } else {
                                       if (recoveredValue32 != 47) {
                                          if (recoveredValue32 == 44) {
                                             recoveredValue157 = (int)(recoveredValue127);
                  recoveredValue158 = (int)(recoveredValue128);
                  recoveredValue159 = (int)(recoveredValue129);
                                             break joinrecoveredValue137;
                                          } else {
                                             if (recoveredValue32 == 46) {
                                                recoveredValue157 = (int)(recoveredValue127);
                  recoveredValue158 = (int)(recoveredValue128);
                  recoveredValue159 = (int)(recoveredValue129);
                                                break joinrecoveredValue137;
                                             } else {
                                                if (recoveredValue32 == 58) {
                                                   recoveredValue157 = (int)(recoveredValue127);
                  recoveredValue158 = (int)(recoveredValue128);
                  recoveredValue159 = (int)(recoveredValue129);
                                                   break joinrecoveredValue137;
                                                } else {
                                                   if (recoveredValue32 == 1548) {
                                                      recoveredValue157 = (int)(recoveredValue127);
                  recoveredValue158 = (int)(recoveredValue128);
                  recoveredValue159 = (int)(recoveredValue129);
                                                      break joinrecoveredValue137;
                                                   } else {
                                                      int recoveredValue151 = 1;
                                                      recoveredValue157 = (int)(recoveredValue127);
                  recoveredValue158 = (int)(recoveredValue151);
                  recoveredValue159 = (int)(recoveredValue129);
                                                      break joinrecoveredValue137;
                                                   }
                                                }
                                             }
                                          }
                                       } else {
                                          int recoveredValue153 = 1;
                                          recoveredValue157 = (int)(recoveredValue127);
                  recoveredValue158 = (int)(recoveredValue128);
                  recoveredValue159 = (int)(recoveredValue153);
                                          break joinrecoveredValue137;
                                       }
                                    }
                                 }
                              } else {
                                 int recoveredValue155 = 1;
                                 recoveredValue157 = (int)(recoveredValue155);
                  recoveredValue158 = (int)(recoveredValue128);
                  recoveredValue159 = (int)(recoveredValue129);
                                 break joinrecoveredValue137;
                              }
                           }
                        }
                        }
                        int recoveredValue160 = recoveredValue15 + (1);
                        int recoveredValue161 = (int)(recoveredValue125);
                        int recoveredValue162 = (int)(recoveredValue130);
                        int recoveredValue163 = (int)(recoveredValue123);
                        int recoveredValue164 = (int)(recoveredValue124);
                        int recoveredValue165 = (int)(recoveredValue157);
                        int recoveredValue166 = (int)(recoveredValue158);
                        int recoveredValue167 = (int)(recoveredValue159);
                        int recoveredValue168 = (int)(recoveredValue160);
                        int recoveredValue169 = (int)(recoveredValue160);
                        recoveredValue8 = recoveredValue161;
                        recoveredValue9 = recoveredValue162;
                        recoveredValue10 = recoveredValue163;
                        recoveredValue11 = recoveredValue164;
                        recoveredValue12 = recoveredValue165;
                        recoveredValue13 = recoveredValue166;
                        recoveredValue14 = recoveredValue167;
                        recoveredValue15 = recoveredValue168;
                        recoveredValue16 = recoveredValue169;
                        continue looprecoveredValue17;
                     } else {
                        int recoveredValue170 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(recoveredValue11), (int)(recoveredValue10));
                        int recoveredValue171 = recoveredValue170;
                        int recoveredValue172 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(recoveredValue11), (int)(recoveredValue33));
                        int recoveredValue173 = recoveredValue172;
                        int recoveredValue174 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(recoveredValue171), (int)(recoveredValue173));
                        int recoveredValue175 = recoveredValue174;
                        int recoveredValue180;
                        joinrecoveredValue176: {
                  if (recoveredValue174 < 0) {
                           recoveredValue180 = (int)(recoveredValue11);
                           break joinrecoveredValue176;
                        } else {
                           int recoveredValue178 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(recoveredValue175), (int)(recoveredValue11));
                           recoveredValue180 = (int)(recoveredValue178);
                           break joinrecoveredValue176;
                        }
                        }
                        int recoveredValue181 = recoveredValue180;
                        if (recoveredValue181 == recoveredValue11) {
                           int recoveredValue182 = (recoveredValue181 % 2);
                           int recoveredValue186;
                           joinrecoveredValue183: {
                     if (recoveredValue182 != 1) {
                              recoveredValue186 = (int)(0);
                              break joinrecoveredValue183;
                           } else {
                              recoveredValue186 = (int)(1);
                              break joinrecoveredValue183;
                           }
                           }
                           int recoveredValue187 = recoveredValue186;
                           if (recoveredValue187 == 0) {
                              int recoveredValue188 = recoveredValue11;
                              int recoveredValue189 = recoveredValue33;
                              int recoveredValue190 = recoveredValue15;
                              int recoveredValue191 = 0;
                              int recoveredValue192 = 0;
                              int recoveredValue193 = 0;
                              int recoveredValue194 = 0;
                              int recoveredValue195 = recoveredValue191 + (1);
                              int recoveredValue196 = (recoveredValue189 % 2);
                              int recoveredValue200;
                              joinrecoveredValue197: {
                        if (recoveredValue196 != 0) {
                                 recoveredValue200 = (int)(0);
                                 break joinrecoveredValue197;
                              } else {
                                 recoveredValue200 = (int)(1);
                                 break joinrecoveredValue197;
                              }
                              }
                              int recoveredValue201 = recoveredValue200;
                              int recoveredValue222;
                              int recoveredValue223;
                              int recoveredValue224;
                              joinrecoveredValue202: {
                        if (recoveredValue201 == 0) {
                                 recoveredValue222 = (int)(recoveredValue192);
                        recoveredValue223 = (int)(recoveredValue193);
                        recoveredValue224 = (int)(recoveredValue194);
                                 break joinrecoveredValue202;
                              } else {
                                 int recoveredValue204 = com.spire.presentation.packages.sprmnp.spr_u2545__u252A_((char)((char)(recoveredValue32)));
                                 int recoveredValue205 = recoveredValue204;
                                 if (recoveredValue204 == 12) {
                                    int recoveredValue206 = 1;
                                    recoveredValue222 = (int)(recoveredValue206);
                        recoveredValue223 = (int)(recoveredValue193);
                        recoveredValue224 = (int)(recoveredValue194);
                                    break joinrecoveredValue202;
                                 } else {
                                    if (recoveredValue205 != 15) {
                                       if (recoveredValue32 == 43) {
                                          int recoveredValue208 = 1;
                                          recoveredValue222 = (int)(recoveredValue192);
                        recoveredValue223 = (int)(recoveredValue193);
                        recoveredValue224 = (int)(recoveredValue208);
                                          break joinrecoveredValue202;
                                       } else {
                                          if (recoveredValue32 == 45) {
                                             int recoveredValue210 = 1;
                                             recoveredValue222 = (int)(recoveredValue192);
                        recoveredValue223 = (int)(recoveredValue193);
                        recoveredValue224 = (int)(recoveredValue210);
                                             break joinrecoveredValue202;
                                          } else {
                                             if (recoveredValue32 != 47) {
                                                if (recoveredValue32 == 44) {
                                                   recoveredValue222 = (int)(recoveredValue192);
                        recoveredValue223 = (int)(recoveredValue193);
                        recoveredValue224 = (int)(recoveredValue194);
                                                   break joinrecoveredValue202;
                                                } else {
                                                   if (recoveredValue32 == 46) {
                                                      recoveredValue222 = (int)(recoveredValue192);
                        recoveredValue223 = (int)(recoveredValue193);
                        recoveredValue224 = (int)(recoveredValue194);
                                                      break joinrecoveredValue202;
                                                   } else {
                                                      if (recoveredValue32 == 58) {
                                                         recoveredValue222 = (int)(recoveredValue192);
                        recoveredValue223 = (int)(recoveredValue193);
                        recoveredValue224 = (int)(recoveredValue194);
                                                         break joinrecoveredValue202;
                                                      } else {
                                                         if (recoveredValue32 == 1548) {
                                                            recoveredValue222 = (int)(recoveredValue192);
                        recoveredValue223 = (int)(recoveredValue193);
                        recoveredValue224 = (int)(recoveredValue194);
                                                            break joinrecoveredValue202;
                                                         } else {
                                                            int recoveredValue216 = 1;
                                                            recoveredValue222 = (int)(recoveredValue192);
                        recoveredValue223 = (int)(recoveredValue216);
                        recoveredValue224 = (int)(recoveredValue194);
                                                            break joinrecoveredValue202;
                                                         }
                                                      }
                                                   }
                                                }
                                             } else {
                                                int recoveredValue218 = 1;
                                                recoveredValue222 = (int)(recoveredValue192);
                        recoveredValue223 = (int)(recoveredValue193);
                        recoveredValue224 = (int)(recoveredValue218);
                                                break joinrecoveredValue202;
                                             }
                                          }
                                       }
                                    } else {
                                       int recoveredValue220 = 1;
                                       recoveredValue222 = (int)(recoveredValue220);
                        recoveredValue223 = (int)(recoveredValue193);
                        recoveredValue224 = (int)(recoveredValue194);
                                       break joinrecoveredValue202;
                                    }
                                 }
                              }
                              }
                              int recoveredValue225 = recoveredValue15 + (1);
                              int recoveredValue226 = (int)(recoveredValue190);
                              int recoveredValue227 = (int)(recoveredValue195);
                              int recoveredValue228 = (int)(recoveredValue188);
                              int recoveredValue229 = (int)(recoveredValue189);
                              int recoveredValue230 = (int)(recoveredValue222);
                              int recoveredValue231 = (int)(recoveredValue223);
                              int recoveredValue232 = (int)(recoveredValue224);
                              int recoveredValue233 = (int)(recoveredValue225);
                              int recoveredValue234 = (int)(recoveredValue225);
                              recoveredValue8 = recoveredValue226;
                              recoveredValue9 = recoveredValue227;
                              recoveredValue10 = recoveredValue228;
                              recoveredValue11 = recoveredValue229;
                              recoveredValue12 = recoveredValue230;
                              recoveredValue13 = recoveredValue231;
                              recoveredValue14 = recoveredValue232;
                              recoveredValue15 = recoveredValue233;
                              recoveredValue16 = recoveredValue234;
                              continue looprecoveredValue17;
                           } else {
                              if (recoveredValue14 == 0) {
                                 int recoveredValue235 = recoveredValue11;
                                 int recoveredValue236 = recoveredValue33;
                                 int recoveredValue237 = recoveredValue15;
                                 int recoveredValue238 = 0;
                                 int recoveredValue239 = 0;
                                 int recoveredValue240 = 0;
                                 int recoveredValue241 = 0;
                                 int recoveredValue242 = recoveredValue238 + (1);
                                 int recoveredValue243 = (recoveredValue236 % 2);
                                 int recoveredValue247;
                                 joinrecoveredValue244: {
                           if (recoveredValue243 != 0) {
                                    recoveredValue247 = (int)(0);
                                    break joinrecoveredValue244;
                                 } else {
                                    recoveredValue247 = (int)(1);
                                    break joinrecoveredValue244;
                                 }
                                 }
                                 int recoveredValue248 = recoveredValue247;
                                 int recoveredValue269;
                                 int recoveredValue270;
                                 int recoveredValue271;
                                 joinrecoveredValue249: {
                           if (recoveredValue248 == 0) {
                                    recoveredValue269 = (int)(recoveredValue239);
                           recoveredValue270 = (int)(recoveredValue240);
                           recoveredValue271 = (int)(recoveredValue241);
                                    break joinrecoveredValue249;
                                 } else {
                                    int recoveredValue251 = com.spire.presentation.packages.sprmnp.spr_u2545__u252A_((char)((char)(recoveredValue32)));
                                    int recoveredValue252 = recoveredValue251;
                                    if (recoveredValue251 == 12) {
                                       int recoveredValue253 = 1;
                                       recoveredValue269 = (int)(recoveredValue253);
                           recoveredValue270 = (int)(recoveredValue240);
                           recoveredValue271 = (int)(recoveredValue241);
                                       break joinrecoveredValue249;
                                    } else {
                                       if (recoveredValue252 != 15) {
                                          if (recoveredValue32 == 43) {
                                             int recoveredValue255 = 1;
                                             recoveredValue269 = (int)(recoveredValue239);
                           recoveredValue270 = (int)(recoveredValue240);
                           recoveredValue271 = (int)(recoveredValue255);
                                             break joinrecoveredValue249;
                                          } else {
                                             if (recoveredValue32 == 45) {
                                                int recoveredValue257 = 1;
                                                recoveredValue269 = (int)(recoveredValue239);
                           recoveredValue270 = (int)(recoveredValue240);
                           recoveredValue271 = (int)(recoveredValue257);
                                                break joinrecoveredValue249;
                                             } else {
                                                if (recoveredValue32 != 47) {
                                                   if (recoveredValue32 == 44) {
                                                      recoveredValue269 = (int)(recoveredValue239);
                           recoveredValue270 = (int)(recoveredValue240);
                           recoveredValue271 = (int)(recoveredValue241);
                                                      break joinrecoveredValue249;
                                                   } else {
                                                      if (recoveredValue32 == 46) {
                                                         recoveredValue269 = (int)(recoveredValue239);
                           recoveredValue270 = (int)(recoveredValue240);
                           recoveredValue271 = (int)(recoveredValue241);
                                                         break joinrecoveredValue249;
                                                      } else {
                                                         if (recoveredValue32 == 58) {
                                                            recoveredValue269 = (int)(recoveredValue239);
                           recoveredValue270 = (int)(recoveredValue240);
                           recoveredValue271 = (int)(recoveredValue241);
                                                            break joinrecoveredValue249;
                                                         } else {
                                                            if (recoveredValue32 == 1548) {
                                                               recoveredValue269 = (int)(recoveredValue239);
                           recoveredValue270 = (int)(recoveredValue240);
                           recoveredValue271 = (int)(recoveredValue241);
                                                               break joinrecoveredValue249;
                                                            } else {
                                                               int recoveredValue263 = 1;
                                                               recoveredValue269 = (int)(recoveredValue239);
                           recoveredValue270 = (int)(recoveredValue263);
                           recoveredValue271 = (int)(recoveredValue241);
                                                               break joinrecoveredValue249;
                                                            }
                                                         }
                                                      }
                                                   }
                                                } else {
                                                   int recoveredValue265 = 1;
                                                   recoveredValue269 = (int)(recoveredValue239);
                           recoveredValue270 = (int)(recoveredValue240);
                           recoveredValue271 = (int)(recoveredValue265);
                                                   break joinrecoveredValue249;
                                                }
                                             }
                                          }
                                       } else {
                                          int recoveredValue267 = 1;
                                          recoveredValue269 = (int)(recoveredValue267);
                           recoveredValue270 = (int)(recoveredValue240);
                           recoveredValue271 = (int)(recoveredValue241);
                                          break joinrecoveredValue249;
                                       }
                                    }
                                 }
                                 }
                                 int recoveredValue272 = recoveredValue15 + (1);
                                 int recoveredValue273 = (int)(recoveredValue237);
                                 int recoveredValue274 = (int)(recoveredValue242);
                                 int recoveredValue275 = (int)(recoveredValue235);
                                 int recoveredValue276 = (int)(recoveredValue236);
                                 int recoveredValue277 = (int)(recoveredValue269);
                                 int recoveredValue278 = (int)(recoveredValue270);
                                 int recoveredValue279 = (int)(recoveredValue271);
                                 int recoveredValue280 = (int)(recoveredValue272);
                                 int recoveredValue281 = (int)(recoveredValue272);
                                 recoveredValue8 = recoveredValue273;
                                 recoveredValue9 = recoveredValue274;
                                 recoveredValue10 = recoveredValue275;
                                 recoveredValue11 = recoveredValue276;
                                 recoveredValue12 = recoveredValue277;
                                 recoveredValue13 = recoveredValue278;
                                 recoveredValue14 = recoveredValue279;
                                 recoveredValue15 = recoveredValue280;
                                 recoveredValue16 = recoveredValue281;
                                 continue looprecoveredValue17;
                              } else {
                                 int recoveredValue282 = 0;
                                 int recoveredValue283 = (int)(recoveredValue282);
                                 int recoveredValue284 = (int)(0);
                                 looprecoveredValue285: while (true) {
                                    if (recoveredValue284 >= recoveredValue9) {
                                       int recoveredValue286 = recoveredValue11;
                                       int recoveredValue287 = recoveredValue33;
                                       int recoveredValue288 = recoveredValue15;
                                       int recoveredValue289 = 0;
                                       int recoveredValue290 = 0;
                                       int recoveredValue291 = 0;
                                       int recoveredValue292 = 0;
                                       int recoveredValue293 = recoveredValue289 + (1);
                                       int recoveredValue294 = (recoveredValue287 % 2);
                                       int recoveredValue298;
                                       joinrecoveredValue295: {
                                 if (recoveredValue294 != 0) {
                                          recoveredValue298 = (int)(0);
                                          break joinrecoveredValue295;
                                       } else {
                                          recoveredValue298 = (int)(1);
                                          break joinrecoveredValue295;
                                       }
                                       }
                                       int recoveredValue299 = recoveredValue298;
                                       int recoveredValue320;
                                       int recoveredValue321;
                                       int recoveredValue322;
                                       joinrecoveredValue300: {
                                 if (recoveredValue299 == 0) {
                                          recoveredValue320 = (int)(recoveredValue290);
                                 recoveredValue321 = (int)(recoveredValue291);
                                 recoveredValue322 = (int)(recoveredValue292);
                                          break joinrecoveredValue300;
                                       } else {
                                          int recoveredValue302 = com.spire.presentation.packages.sprmnp.spr_u2545__u252A_((char)((char)(recoveredValue32)));
                                          int recoveredValue303 = recoveredValue302;
                                          if (recoveredValue302 == 12) {
                                             int recoveredValue304 = 1;
                                             recoveredValue320 = (int)(recoveredValue304);
                                 recoveredValue321 = (int)(recoveredValue291);
                                 recoveredValue322 = (int)(recoveredValue292);
                                             break joinrecoveredValue300;
                                          } else {
                                             if (recoveredValue303 != 15) {
                                                if (recoveredValue32 == 43) {
                                                   int recoveredValue306 = 1;
                                                   recoveredValue320 = (int)(recoveredValue290);
                                 recoveredValue321 = (int)(recoveredValue291);
                                 recoveredValue322 = (int)(recoveredValue306);
                                                   break joinrecoveredValue300;
                                                } else {
                                                   if (recoveredValue32 == 45) {
                                                      int recoveredValue308 = 1;
                                                      recoveredValue320 = (int)(recoveredValue290);
                                 recoveredValue321 = (int)(recoveredValue291);
                                 recoveredValue322 = (int)(recoveredValue308);
                                                      break joinrecoveredValue300;
                                                   } else {
                                                      if (recoveredValue32 != 47) {
                                                         if (recoveredValue32 == 44) {
                                                            recoveredValue320 = (int)(recoveredValue290);
                                 recoveredValue321 = (int)(recoveredValue291);
                                 recoveredValue322 = (int)(recoveredValue292);
                                                            break joinrecoveredValue300;
                                                         } else {
                                                            if (recoveredValue32 == 46) {
                                                               recoveredValue320 = (int)(recoveredValue290);
                                 recoveredValue321 = (int)(recoveredValue291);
                                 recoveredValue322 = (int)(recoveredValue292);
                                                               break joinrecoveredValue300;
                                                            } else {
                                                               if (recoveredValue32 == 58) {
                                                                  recoveredValue320 = (int)(recoveredValue290);
                                 recoveredValue321 = (int)(recoveredValue291);
                                 recoveredValue322 = (int)(recoveredValue292);
                                                                  break joinrecoveredValue300;
                                                               } else {
                                                                  if (recoveredValue32 == 1548) {
                                                                     recoveredValue320 = (int)(recoveredValue290);
                                 recoveredValue321 = (int)(recoveredValue291);
                                 recoveredValue322 = (int)(recoveredValue292);
                                                                     break joinrecoveredValue300;
                                                                  } else {
                                                                     int recoveredValue314 = 1;
                                                                     recoveredValue320 = (int)(recoveredValue290);
                                 recoveredValue321 = (int)(recoveredValue314);
                                 recoveredValue322 = (int)(recoveredValue292);
                                                                     break joinrecoveredValue300;
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      } else {
                                                         int recoveredValue316 = 1;
                                                         recoveredValue320 = (int)(recoveredValue290);
                                 recoveredValue321 = (int)(recoveredValue291);
                                 recoveredValue322 = (int)(recoveredValue316);
                                                         break joinrecoveredValue300;
                                                      }
                                                   }
                                                }
                                             } else {
                                                int recoveredValue318 = 1;
                                                recoveredValue320 = (int)(recoveredValue318);
                                 recoveredValue321 = (int)(recoveredValue291);
                                 recoveredValue322 = (int)(recoveredValue292);
                                                break joinrecoveredValue300;
                                             }
                                          }
                                       }
                                       }
                                       int recoveredValue323 = recoveredValue15 + (1);
                                       int recoveredValue324 = (int)(recoveredValue288);
                                       int recoveredValue325 = (int)(recoveredValue293);
                                       int recoveredValue326 = (int)(recoveredValue286);
                                       int recoveredValue327 = (int)(recoveredValue287);
                                       int recoveredValue328 = (int)(recoveredValue320);
                                       int recoveredValue329 = (int)(recoveredValue321);
                                       int recoveredValue330 = (int)(recoveredValue322);
                                       int recoveredValue331 = (int)(recoveredValue323);
                                       int recoveredValue332 = (int)(recoveredValue323);
                                       recoveredValue8 = recoveredValue324;
                                       recoveredValue9 = recoveredValue325;
                                       recoveredValue10 = recoveredValue326;
                                       recoveredValue11 = recoveredValue327;
                                       recoveredValue12 = recoveredValue328;
                                       recoveredValue13 = recoveredValue329;
                                       recoveredValue14 = recoveredValue330;
                                       recoveredValue15 = recoveredValue331;
                                       recoveredValue16 = recoveredValue332;
                                       continue looprecoveredValue17;
                                    } else {
                                       int recoveredValue333 = recoveredValue283 + (1);
                                       int recoveredValue334 = (recoveredValue8 + recoveredValue283);
                                       this.spr_u00AC__u2523_((int)(recoveredValue334), (boolean)(((1 & 1) != 0)));
                                       int recoveredValue335 = (int)(recoveredValue333);
                                       int recoveredValue336 = (int)(recoveredValue333);
                                       recoveredValue283 = recoveredValue335;
                                       recoveredValue284 = recoveredValue336;
                                       continue looprecoveredValue285;
                                    }
                                 }
                              }
                           }
                        } else {
                           int recoveredValue337 = 0;
                           int recoveredValue338 = (int)(recoveredValue337);
                           int recoveredValue339 = (int)(0);
                           looprecoveredValue340: while (true) {
                              if (recoveredValue339 >= recoveredValue9) {
                                 int recoveredValue341 = (recoveredValue181 % 2);
                                 int recoveredValue345;
                                 joinrecoveredValue342: {
                           if (recoveredValue341 != 1) {
                                    recoveredValue345 = (int)(0);
                                    break joinrecoveredValue342;
                                 } else {
                                    recoveredValue345 = (int)(1);
                                    break joinrecoveredValue342;
                                 }
                                 }
                                 int recoveredValue346 = recoveredValue345;
                                 if (recoveredValue346 == 0) {
                                    int recoveredValue347 = recoveredValue11;
                                    int recoveredValue348 = recoveredValue33;
                                    int recoveredValue349 = recoveredValue15;
                                    int recoveredValue350 = 0;
                                    int recoveredValue351 = 0;
                                    int recoveredValue352 = 0;
                                    int recoveredValue353 = 0;
                                    int recoveredValue354 = recoveredValue350 + (1);
                                    int recoveredValue355 = (recoveredValue348 % 2);
                                    int recoveredValue359;
                                    joinrecoveredValue356: {
                              if (recoveredValue355 != 0) {
                                       recoveredValue359 = (int)(0);
                                       break joinrecoveredValue356;
                                    } else {
                                       recoveredValue359 = (int)(1);
                                       break joinrecoveredValue356;
                                    }
                                    }
                                    int recoveredValue360 = recoveredValue359;
                                    int recoveredValue381;
                                    int recoveredValue382;
                                    int recoveredValue383;
                                    joinrecoveredValue361: {
                              if (recoveredValue360 == 0) {
                                       recoveredValue381 = (int)(recoveredValue351);
                              recoveredValue382 = (int)(recoveredValue352);
                              recoveredValue383 = (int)(recoveredValue353);
                                       break joinrecoveredValue361;
                                    } else {
                                       int recoveredValue363 = com.spire.presentation.packages.sprmnp.spr_u2545__u252A_((char)((char)(recoveredValue32)));
                                       int recoveredValue364 = recoveredValue363;
                                       if (recoveredValue363 == 12) {
                                          int recoveredValue365 = 1;
                                          recoveredValue381 = (int)(recoveredValue365);
                              recoveredValue382 = (int)(recoveredValue352);
                              recoveredValue383 = (int)(recoveredValue353);
                                          break joinrecoveredValue361;
                                       } else {
                                          if (recoveredValue364 != 15) {
                                             if (recoveredValue32 == 43) {
                                                int recoveredValue367 = 1;
                                                recoveredValue381 = (int)(recoveredValue351);
                              recoveredValue382 = (int)(recoveredValue352);
                              recoveredValue383 = (int)(recoveredValue367);
                                                break joinrecoveredValue361;
                                             } else {
                                                if (recoveredValue32 == 45) {
                                                   int recoveredValue369 = 1;
                                                   recoveredValue381 = (int)(recoveredValue351);
                              recoveredValue382 = (int)(recoveredValue352);
                              recoveredValue383 = (int)(recoveredValue369);
                                                   break joinrecoveredValue361;
                                                } else {
                                                   if (recoveredValue32 != 47) {
                                                      if (recoveredValue32 == 44) {
                                                         recoveredValue381 = (int)(recoveredValue351);
                              recoveredValue382 = (int)(recoveredValue352);
                              recoveredValue383 = (int)(recoveredValue353);
                                                         break joinrecoveredValue361;
                                                      } else {
                                                         if (recoveredValue32 == 46) {
                                                            recoveredValue381 = (int)(recoveredValue351);
                              recoveredValue382 = (int)(recoveredValue352);
                              recoveredValue383 = (int)(recoveredValue353);
                                                            break joinrecoveredValue361;
                                                         } else {
                                                            if (recoveredValue32 == 58) {
                                                               recoveredValue381 = (int)(recoveredValue351);
                              recoveredValue382 = (int)(recoveredValue352);
                              recoveredValue383 = (int)(recoveredValue353);
                                                               break joinrecoveredValue361;
                                                            } else {
                                                               if (recoveredValue32 == 1548) {
                                                                  recoveredValue381 = (int)(recoveredValue351);
                              recoveredValue382 = (int)(recoveredValue352);
                              recoveredValue383 = (int)(recoveredValue353);
                                                                  break joinrecoveredValue361;
                                                               } else {
                                                                  int recoveredValue375 = 1;
                                                                  recoveredValue381 = (int)(recoveredValue351);
                              recoveredValue382 = (int)(recoveredValue375);
                              recoveredValue383 = (int)(recoveredValue353);
                                                                  break joinrecoveredValue361;
                                                               }
                                                            }
                                                         }
                                                      }
                                                   } else {
                                                      int recoveredValue377 = 1;
                                                      recoveredValue381 = (int)(recoveredValue351);
                              recoveredValue382 = (int)(recoveredValue352);
                              recoveredValue383 = (int)(recoveredValue377);
                                                      break joinrecoveredValue361;
                                                   }
                                                }
                                             }
                                          } else {
                                             int recoveredValue379 = 1;
                                             recoveredValue381 = (int)(recoveredValue379);
                              recoveredValue382 = (int)(recoveredValue352);
                              recoveredValue383 = (int)(recoveredValue353);
                                             break joinrecoveredValue361;
                                          }
                                       }
                                    }
                                    }
                                    int recoveredValue384 = recoveredValue15 + (1);
                                    int recoveredValue385 = (int)(recoveredValue349);
                                    int recoveredValue386 = (int)(recoveredValue354);
                                    int recoveredValue387 = (int)(recoveredValue347);
                                    int recoveredValue388 = (int)(recoveredValue348);
                                    int recoveredValue389 = (int)(recoveredValue381);
                                    int recoveredValue390 = (int)(recoveredValue382);
                                    int recoveredValue391 = (int)(recoveredValue383);
                                    int recoveredValue392 = (int)(recoveredValue384);
                                    int recoveredValue393 = (int)(recoveredValue384);
                                    recoveredValue8 = recoveredValue385;
                                    recoveredValue9 = recoveredValue386;
                                    recoveredValue10 = recoveredValue387;
                                    recoveredValue11 = recoveredValue388;
                                    recoveredValue12 = recoveredValue389;
                                    recoveredValue13 = recoveredValue390;
                                    recoveredValue14 = recoveredValue391;
                                    recoveredValue15 = recoveredValue392;
                                    recoveredValue16 = recoveredValue393;
                                    continue looprecoveredValue17;
                                 } else {
                                    if (recoveredValue14 == 0) {
                                       int recoveredValue394 = recoveredValue11;
                                       int recoveredValue395 = recoveredValue33;
                                       int recoveredValue396 = recoveredValue15;
                                       int recoveredValue397 = 0;
                                       int recoveredValue398 = 0;
                                       int recoveredValue399 = 0;
                                       int recoveredValue400 = 0;
                                       int recoveredValue401 = recoveredValue397 + (1);
                                       int recoveredValue402 = (recoveredValue395 % 2);
                                       int recoveredValue406;
                                       joinrecoveredValue403: {
                                 if (recoveredValue402 != 0) {
                                          recoveredValue406 = (int)(0);
                                          break joinrecoveredValue403;
                                       } else {
                                          recoveredValue406 = (int)(1);
                                          break joinrecoveredValue403;
                                       }
                                       }
                                       int recoveredValue407 = recoveredValue406;
                                       int recoveredValue428;
                                       int recoveredValue429;
                                       int recoveredValue430;
                                       joinrecoveredValue408: {
                                 if (recoveredValue407 == 0) {
                                          recoveredValue428 = (int)(recoveredValue398);
                                 recoveredValue429 = (int)(recoveredValue399);
                                 recoveredValue430 = (int)(recoveredValue400);
                                          break joinrecoveredValue408;
                                       } else {
                                          int recoveredValue410 = com.spire.presentation.packages.sprmnp.spr_u2545__u252A_((char)((char)(recoveredValue32)));
                                          int recoveredValue411 = recoveredValue410;
                                          if (recoveredValue410 == 12) {
                                             int recoveredValue412 = 1;
                                             recoveredValue428 = (int)(recoveredValue412);
                                 recoveredValue429 = (int)(recoveredValue399);
                                 recoveredValue430 = (int)(recoveredValue400);
                                             break joinrecoveredValue408;
                                          } else {
                                             if (recoveredValue411 != 15) {
                                                if (recoveredValue32 == 43) {
                                                   int recoveredValue414 = 1;
                                                   recoveredValue428 = (int)(recoveredValue398);
                                 recoveredValue429 = (int)(recoveredValue399);
                                 recoveredValue430 = (int)(recoveredValue414);
                                                   break joinrecoveredValue408;
                                                } else {
                                                   if (recoveredValue32 == 45) {
                                                      int recoveredValue416 = 1;
                                                      recoveredValue428 = (int)(recoveredValue398);
                                 recoveredValue429 = (int)(recoveredValue399);
                                 recoveredValue430 = (int)(recoveredValue416);
                                                      break joinrecoveredValue408;
                                                   } else {
                                                      if (recoveredValue32 != 47) {
                                                         if (recoveredValue32 == 44) {
                                                            recoveredValue428 = (int)(recoveredValue398);
                                 recoveredValue429 = (int)(recoveredValue399);
                                 recoveredValue430 = (int)(recoveredValue400);
                                                            break joinrecoveredValue408;
                                                         } else {
                                                            if (recoveredValue32 == 46) {
                                                               recoveredValue428 = (int)(recoveredValue398);
                                 recoveredValue429 = (int)(recoveredValue399);
                                 recoveredValue430 = (int)(recoveredValue400);
                                                               break joinrecoveredValue408;
                                                            } else {
                                                               if (recoveredValue32 == 58) {
                                                                  recoveredValue428 = (int)(recoveredValue398);
                                 recoveredValue429 = (int)(recoveredValue399);
                                 recoveredValue430 = (int)(recoveredValue400);
                                                                  break joinrecoveredValue408;
                                                               } else {
                                                                  if (recoveredValue32 == 1548) {
                                                                     recoveredValue428 = (int)(recoveredValue398);
                                 recoveredValue429 = (int)(recoveredValue399);
                                 recoveredValue430 = (int)(recoveredValue400);
                                                                     break joinrecoveredValue408;
                                                                  } else {
                                                                     int recoveredValue422 = 1;
                                                                     recoveredValue428 = (int)(recoveredValue398);
                                 recoveredValue429 = (int)(recoveredValue422);
                                 recoveredValue430 = (int)(recoveredValue400);
                                                                     break joinrecoveredValue408;
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      } else {
                                                         int recoveredValue424 = 1;
                                                         recoveredValue428 = (int)(recoveredValue398);
                                 recoveredValue429 = (int)(recoveredValue399);
                                 recoveredValue430 = (int)(recoveredValue424);
                                                         break joinrecoveredValue408;
                                                      }
                                                   }
                                                }
                                             } else {
                                                int recoveredValue426 = 1;
                                                recoveredValue428 = (int)(recoveredValue426);
                                 recoveredValue429 = (int)(recoveredValue399);
                                 recoveredValue430 = (int)(recoveredValue400);
                                                break joinrecoveredValue408;
                                             }
                                          }
                                       }
                                       }
                                       int recoveredValue431 = recoveredValue15 + (1);
                                       int recoveredValue432 = (int)(recoveredValue396);
                                       int recoveredValue433 = (int)(recoveredValue401);
                                       int recoveredValue434 = (int)(recoveredValue394);
                                       int recoveredValue435 = (int)(recoveredValue395);
                                       int recoveredValue436 = (int)(recoveredValue428);
                                       int recoveredValue437 = (int)(recoveredValue429);
                                       int recoveredValue438 = (int)(recoveredValue430);
                                       int recoveredValue439 = (int)(recoveredValue431);
                                       int recoveredValue440 = (int)(recoveredValue431);
                                       recoveredValue8 = recoveredValue432;
                                       recoveredValue9 = recoveredValue433;
                                       recoveredValue10 = recoveredValue434;
                                       recoveredValue11 = recoveredValue435;
                                       recoveredValue12 = recoveredValue436;
                                       recoveredValue13 = recoveredValue437;
                                       recoveredValue14 = recoveredValue438;
                                       recoveredValue15 = recoveredValue439;
                                       recoveredValue16 = recoveredValue440;
                                       continue looprecoveredValue17;
                                    } else {
                                       int recoveredValue441 = 0;
                                       int recoveredValue442 = (int)(recoveredValue441);
                                       int recoveredValue443 = (int)(0);
                                       looprecoveredValue444: while (true) {
                                          if (recoveredValue443 >= recoveredValue9) {
                                             int recoveredValue445 = recoveredValue11;
                                             int recoveredValue446 = recoveredValue33;
                                             int recoveredValue447 = recoveredValue15;
                                             int recoveredValue448 = 0;
                                             int recoveredValue449 = 0;
                                             int recoveredValue450 = 0;
                                             int recoveredValue451 = 0;
                                             int recoveredValue452 = recoveredValue448 + (1);
                                             int recoveredValue453 = (recoveredValue446 % 2);
                                             int recoveredValue457;
                                             joinrecoveredValue454: {
                                       if (recoveredValue453 != 0) {
                                                recoveredValue457 = (int)(0);
                                                break joinrecoveredValue454;
                                             } else {
                                                recoveredValue457 = (int)(1);
                                                break joinrecoveredValue454;
                                             }
                                             }
                                             int recoveredValue458 = recoveredValue457;
                                             int recoveredValue479;
                                             int recoveredValue480;
                                             int recoveredValue481;
                                             joinrecoveredValue459: {
                                       if (recoveredValue458 == 0) {
                                                recoveredValue479 = (int)(recoveredValue449);
                                       recoveredValue480 = (int)(recoveredValue450);
                                       recoveredValue481 = (int)(recoveredValue451);
                                                break joinrecoveredValue459;
                                             } else {
                                                int recoveredValue461 = com.spire.presentation.packages.sprmnp.spr_u2545__u252A_((char)((char)(recoveredValue32)));
                                                int recoveredValue462 = recoveredValue461;
                                                if (recoveredValue461 == 12) {
                                                   int recoveredValue463 = 1;
                                                   recoveredValue479 = (int)(recoveredValue463);
                                       recoveredValue480 = (int)(recoveredValue450);
                                       recoveredValue481 = (int)(recoveredValue451);
                                                   break joinrecoveredValue459;
                                                } else {
                                                   if (recoveredValue462 != 15) {
                                                      if (recoveredValue32 == 43) {
                                                         int recoveredValue465 = 1;
                                                         recoveredValue479 = (int)(recoveredValue449);
                                       recoveredValue480 = (int)(recoveredValue450);
                                       recoveredValue481 = (int)(recoveredValue465);
                                                         break joinrecoveredValue459;
                                                      } else {
                                                         if (recoveredValue32 == 45) {
                                                            int recoveredValue467 = 1;
                                                            recoveredValue479 = (int)(recoveredValue449);
                                       recoveredValue480 = (int)(recoveredValue450);
                                       recoveredValue481 = (int)(recoveredValue467);
                                                            break joinrecoveredValue459;
                                                         } else {
                                                            if (recoveredValue32 != 47) {
                                                               if (recoveredValue32 == 44) {
                                                                  recoveredValue479 = (int)(recoveredValue449);
                                       recoveredValue480 = (int)(recoveredValue450);
                                       recoveredValue481 = (int)(recoveredValue451);
                                                                  break joinrecoveredValue459;
                                                               } else {
                                                                  if (recoveredValue32 == 46) {
                                                                     recoveredValue479 = (int)(recoveredValue449);
                                       recoveredValue480 = (int)(recoveredValue450);
                                       recoveredValue481 = (int)(recoveredValue451);
                                                                     break joinrecoveredValue459;
                                                                  } else {
                                                                     if (recoveredValue32 == 58) {
                                                                        recoveredValue479 = (int)(recoveredValue449);
                                       recoveredValue480 = (int)(recoveredValue450);
                                       recoveredValue481 = (int)(recoveredValue451);
                                                                        break joinrecoveredValue459;
                                                                     } else {
                                                                        if (recoveredValue32 == 1548) {
                                                                           recoveredValue479 = (int)(recoveredValue449);
                                       recoveredValue480 = (int)(recoveredValue450);
                                       recoveredValue481 = (int)(recoveredValue451);
                                                                           break joinrecoveredValue459;
                                                                        } else {
                                                                           int recoveredValue473 = 1;
                                                                           recoveredValue479 = (int)(recoveredValue449);
                                       recoveredValue480 = (int)(recoveredValue473);
                                       recoveredValue481 = (int)(recoveredValue451);
                                                                           break joinrecoveredValue459;
                                                                        }
                                                                     }
                                                                  }
                                                               }
                                                            } else {
                                                               int recoveredValue475 = 1;
                                                               recoveredValue479 = (int)(recoveredValue449);
                                       recoveredValue480 = (int)(recoveredValue450);
                                       recoveredValue481 = (int)(recoveredValue475);
                                                               break joinrecoveredValue459;
                                                            }
                                                         }
                                                      }
                                                   } else {
                                                      int recoveredValue477 = 1;
                                                      recoveredValue479 = (int)(recoveredValue477);
                                       recoveredValue480 = (int)(recoveredValue450);
                                       recoveredValue481 = (int)(recoveredValue451);
                                                      break joinrecoveredValue459;
                                                   }
                                                }
                                             }
                                             }
                                             int recoveredValue482 = recoveredValue15 + (1);
                                             int recoveredValue483 = (int)(recoveredValue447);
                                             int recoveredValue484 = (int)(recoveredValue452);
                                             int recoveredValue485 = (int)(recoveredValue445);
                                             int recoveredValue486 = (int)(recoveredValue446);
                                             int recoveredValue487 = (int)(recoveredValue479);
                                             int recoveredValue488 = (int)(recoveredValue480);
                                             int recoveredValue489 = (int)(recoveredValue481);
                                             int recoveredValue490 = (int)(recoveredValue482);
                                             int recoveredValue491 = (int)(recoveredValue482);
                                             recoveredValue8 = recoveredValue483;
                                             recoveredValue9 = recoveredValue484;
                                             recoveredValue10 = recoveredValue485;
                                             recoveredValue11 = recoveredValue486;
                                             recoveredValue12 = recoveredValue487;
                                             recoveredValue13 = recoveredValue488;
                                             recoveredValue14 = recoveredValue489;
                                             recoveredValue15 = recoveredValue490;
                                             recoveredValue16 = recoveredValue491;
                                             continue looprecoveredValue17;
                                          } else {
                                             int recoveredValue492 = recoveredValue442 + (1);
                                             int recoveredValue493 = (recoveredValue8 + recoveredValue442);
                                             this.spr_u00AC__u2523_((int)(recoveredValue493), (boolean)(((1 & 1) != 0)));
                                             int recoveredValue494 = (int)(recoveredValue492);
                                             int recoveredValue495 = (int)(recoveredValue492);
                                             recoveredValue442 = recoveredValue494;
                                             recoveredValue443 = recoveredValue495;
                                             continue looprecoveredValue444;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 int recoveredValue496 = recoveredValue338 + (1);
                                 int recoveredValue497 = (recoveredValue8 + recoveredValue338);
                                 this.spr_u2022__u2523_((int)(recoveredValue497), (int)(recoveredValue181));
                                 int recoveredValue498 = (int)(recoveredValue496);
                                 int recoveredValue499 = (int)(recoveredValue496);
                                 recoveredValue338 = recoveredValue498;
                                 recoveredValue339 = recoveredValue499;
                                 continue looprecoveredValue340;
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue500 = recoveredValue15 + (1);
               int recoveredValue501 = (int)(recoveredValue8);
               int recoveredValue502 = (int)(recoveredValue9);
               int recoveredValue503 = (int)(recoveredValue10);
               int recoveredValue504 = (int)(recoveredValue11);
               int recoveredValue505 = (int)(recoveredValue12);
               int recoveredValue506 = (int)(recoveredValue13);
               int recoveredValue507 = (int)(recoveredValue14);
               int recoveredValue508 = (int)(recoveredValue500);
               int recoveredValue509 = (int)(recoveredValue500);
               recoveredValue8 = recoveredValue501;
               recoveredValue9 = recoveredValue502;
               recoveredValue10 = recoveredValue503;
               recoveredValue11 = recoveredValue504;
               recoveredValue12 = recoveredValue505;
               recoveredValue13 = recoveredValue506;
               recoveredValue14 = recoveredValue507;
               recoveredValue15 = recoveredValue508;
               recoveredValue16 = recoveredValue509;
               continue looprecoveredValue17;
            }
         }
      }
   }

   private void spr_u215D__u2522_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2031_;
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(recoveredValue2);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         long[] recoveredValue7 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
         int recoveredValue8 = recoveredValue7.length;
         if (recoveredValue5 >= recoveredValue8) {
            long[] recoveredValue9 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00AE_;
            int recoveredValue10 = recoveredValue9.length;
            int recoveredValue11 = (recoveredValue10 - 1);
            int recoveredValue12 = recoveredValue11;
            int recoveredValue13 = (int)(recoveredValue12);
            int recoveredValue14 = (int)(recoveredValue11);
            looprecoveredValue15: while (true) {
               if (recoveredValue14 < 0) {
                  return;
               } else {
                  char recoveredValue16 = this.spr_u2588__u252A_((int)(recoveredValue13));
                  int recoveredValue17 = com.spire.presentation.packages.sprmnp.spr_u2545__u252A_((char)(recoveredValue16));
                  int recoveredValue18 = recoveredValue17;
                  if (recoveredValue17 == 21) {
                     int recoveredValue19 = recoveredValue13 + (-1);
                     int recoveredValue20 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2031_;
                     this.spr_u2022__u2523_((int)(recoveredValue13), (int)(recoveredValue20));
                     int recoveredValue21 = (int)(recoveredValue19);
                     int recoveredValue22 = (int)(recoveredValue19);
                     recoveredValue13 = recoveredValue21;
                     recoveredValue14 = recoveredValue22;
                     continue looprecoveredValue15;
                  } else {
                     if (recoveredValue18 == 18) {
                        int recoveredValue23 = recoveredValue13 + (-1);
                        int recoveredValue24 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2031_;
                        this.spr_u2022__u2523_((int)(recoveredValue13), (int)(recoveredValue24));
                        int recoveredValue25 = (int)(recoveredValue23);
                        int recoveredValue26 = (int)(recoveredValue23);
                        recoveredValue13 = recoveredValue25;
                        recoveredValue14 = recoveredValue26;
                        continue looprecoveredValue15;
                     } else {
                        char recoveredValue27 = this.spr_u2588__u252A_((int)(recoveredValue13));
                        boolean recoveredValue28 = com.spire.presentation.packages.sprapp.spr_u2580__u252A_((char)(recoveredValue27));
                        if ((recoveredValue28 ? 1 : 0) == 0) {
                           return;
                        } else {
                           int recoveredValue29 = recoveredValue13 + (-1);
                           int recoveredValue30 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2031_;
                           this.spr_u2022__u2523_((int)(recoveredValue13), (int)(recoveredValue30));
                           int recoveredValue31 = (int)(recoveredValue29);
                           int recoveredValue32 = (int)(recoveredValue29);
                           recoveredValue13 = recoveredValue31;
                           recoveredValue14 = recoveredValue32;
                           continue looprecoveredValue15;
                        }
                     }
                  }
               }
            }
         } else {
            char recoveredValue33 = this.spr_u2588__u252A_((int)(recoveredValue4));
            int recoveredValue34 = com.spire.presentation.packages.sprmnp.spr_u2545__u252A_((char)(recoveredValue33));
            int recoveredValue35 = recoveredValue34;
            if (recoveredValue34 == 19) {
               int recoveredValue36 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2031_;
               this.spr_u2022__u2523_((int)(recoveredValue4), (int)(recoveredValue36));
               int recoveredValue37 = (recoveredValue4 - 1);
               int recoveredValue38 = recoveredValue37;
               int recoveredValue39 = (int)(recoveredValue38);
               int recoveredValue40 = (int)(recoveredValue37);
               looprecoveredValue41: while (true) {
                  if (recoveredValue40 < 0) {
                     char recoveredValue42 = this.spr_u2588__u252A_((int)(recoveredValue4));
                     boolean recoveredValue43 = com.spire.presentation.packages.sprapp.spr_u2580__u252A_((char)(recoveredValue42));
                     int recoveredValue50;
                     joinrecoveredValue44: {
               if ((recoveredValue43 ? 1 : 0) != 0) {
                        this.spr_u2022__u2523_((int)(recoveredValue4), (int)(recoveredValue3));
                        recoveredValue50 = (int)(recoveredValue3);
                        break joinrecoveredValue44;
                     } else {
                        if (recoveredValue35 != 18) {
                           int recoveredValue46 = this.spr_u2327__u2523_((int)(recoveredValue4));
                           int recoveredValue47 = recoveredValue46;
                           recoveredValue50 = (int)(recoveredValue47);
                           break joinrecoveredValue44;
                        } else {
                           this.spr_u2022__u2523_((int)(recoveredValue4), (int)(recoveredValue3));
                           recoveredValue50 = (int)(recoveredValue3);
                           break joinrecoveredValue44;
                        }
                     }
                     }
                     int recoveredValue51 = recoveredValue4 + (1);
                     int recoveredValue52 = (int)(recoveredValue50);
                     int recoveredValue53 = (int)(recoveredValue51);
                     int recoveredValue54 = (int)(recoveredValue51);
                     recoveredValue3 = recoveredValue52;
                     recoveredValue4 = recoveredValue53;
                     recoveredValue5 = recoveredValue54;
                     continue looprecoveredValue6;
                  } else {
                     char recoveredValue55 = this.spr_u2588__u252A_((int)(recoveredValue39));
                     int recoveredValue56 = com.spire.presentation.packages.sprmnp.spr_u2545__u252A_((char)(recoveredValue55));
                     int recoveredValue57 = recoveredValue56;
                     if (recoveredValue56 == 21) {
                        int recoveredValue58 = recoveredValue39 + (-1);
                        int recoveredValue59 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2031_;
                        this.spr_u2022__u2523_((int)(recoveredValue39), (int)(recoveredValue59));
                        int recoveredValue60 = (int)(recoveredValue58);
                        int recoveredValue61 = (int)(recoveredValue58);
                        recoveredValue39 = recoveredValue60;
                        recoveredValue40 = recoveredValue61;
                        continue looprecoveredValue41;
                     } else {
                        if (recoveredValue57 == 18) {
                           int recoveredValue62 = recoveredValue39 + (-1);
                           int recoveredValue63 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2031_;
                           this.spr_u2022__u2523_((int)(recoveredValue39), (int)(recoveredValue63));
                           int recoveredValue64 = (int)(recoveredValue62);
                           int recoveredValue65 = (int)(recoveredValue62);
                           recoveredValue39 = recoveredValue64;
                           recoveredValue40 = recoveredValue65;
                           continue looprecoveredValue41;
                        } else {
                           char recoveredValue66 = this.spr_u2588__u252A_((int)(recoveredValue39));
                           boolean recoveredValue67 = com.spire.presentation.packages.sprapp.spr_u2580__u252A_((char)(recoveredValue66));
                           if ((recoveredValue67 ? 1 : 0) == 0) {
                              char recoveredValue68 = this.spr_u2588__u252A_((int)(recoveredValue4));
                              boolean recoveredValue69 = com.spire.presentation.packages.sprapp.spr_u2580__u252A_((char)(recoveredValue68));
                              int recoveredValue76;
                              joinrecoveredValue70: {
                        if ((recoveredValue69 ? 1 : 0) != 0) {
                                 this.spr_u2022__u2523_((int)(recoveredValue4), (int)(recoveredValue3));
                                 recoveredValue76 = (int)(recoveredValue3);
                                 break joinrecoveredValue70;
                              } else {
                                 if (recoveredValue35 != 18) {
                                    int recoveredValue72 = this.spr_u2327__u2523_((int)(recoveredValue4));
                                    int recoveredValue73 = recoveredValue72;
                                    recoveredValue76 = (int)(recoveredValue73);
                                    break joinrecoveredValue70;
                                 } else {
                                    this.spr_u2022__u2523_((int)(recoveredValue4), (int)(recoveredValue3));
                                    recoveredValue76 = (int)(recoveredValue3);
                                    break joinrecoveredValue70;
                                 }
                              }
                              }
                              int recoveredValue77 = recoveredValue4 + (1);
                              int recoveredValue78 = (int)(recoveredValue76);
                              int recoveredValue79 = (int)(recoveredValue77);
                              int recoveredValue80 = (int)(recoveredValue77);
                              recoveredValue3 = recoveredValue78;
                              recoveredValue4 = recoveredValue79;
                              recoveredValue5 = recoveredValue80;
                              continue looprecoveredValue6;
                           } else {
                              int recoveredValue81 = recoveredValue39 + (-1);
                              int recoveredValue82 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2031_;
                              this.spr_u2022__u2523_((int)(recoveredValue39), (int)(recoveredValue82));
                              int recoveredValue83 = (int)(recoveredValue81);
                              int recoveredValue84 = (int)(recoveredValue81);
                              recoveredValue39 = recoveredValue83;
                              recoveredValue40 = recoveredValue84;
                              continue looprecoveredValue41;
                           }
                        }
                     }
                  }
               }
            } else {
               if (recoveredValue35 != 20) {
                  char recoveredValue85 = this.spr_u2588__u252A_((int)(recoveredValue4));
                  boolean recoveredValue86 = com.spire.presentation.packages.sprapp.spr_u2580__u252A_((char)(recoveredValue85));
                  int recoveredValue93;
                  joinrecoveredValue87: {
            if ((recoveredValue86 ? 1 : 0) != 0) {
                     this.spr_u2022__u2523_((int)(recoveredValue4), (int)(recoveredValue3));
                     recoveredValue93 = (int)(recoveredValue3);
                     break joinrecoveredValue87;
                  } else {
                     if (recoveredValue35 != 18) {
                        int recoveredValue89 = this.spr_u2327__u2523_((int)(recoveredValue4));
                        int recoveredValue90 = recoveredValue89;
                        recoveredValue93 = (int)(recoveredValue90);
                        break joinrecoveredValue87;
                     } else {
                        this.spr_u2022__u2523_((int)(recoveredValue4), (int)(recoveredValue3));
                        recoveredValue93 = (int)(recoveredValue3);
                        break joinrecoveredValue87;
                     }
                  }
                  }
                  int recoveredValue94 = recoveredValue4 + (1);
                  int recoveredValue95 = (int)(recoveredValue93);
                  int recoveredValue96 = (int)(recoveredValue94);
                  int recoveredValue97 = (int)(recoveredValue94);
                  recoveredValue3 = recoveredValue95;
                  recoveredValue4 = recoveredValue96;
                  recoveredValue5 = recoveredValue97;
                  continue looprecoveredValue6;
               } else {
                  int recoveredValue98 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2031_;
                  this.spr_u2022__u2523_((int)(recoveredValue4), (int)(recoveredValue98));
                  int recoveredValue99 = (recoveredValue4 - 1);
                  int recoveredValue100 = recoveredValue99;
                  int recoveredValue101 = (int)(recoveredValue100);
                  int recoveredValue102 = (int)(recoveredValue99);
                  looprecoveredValue103: while (true) {
                     if (recoveredValue102 < 0) {
                        char recoveredValue104 = this.spr_u2588__u252A_((int)(recoveredValue4));
                        boolean recoveredValue105 = com.spire.presentation.packages.sprapp.spr_u2580__u252A_((char)(recoveredValue104));
                        int recoveredValue112;
                        joinrecoveredValue106: {
                  if ((recoveredValue105 ? 1 : 0) != 0) {
                           this.spr_u2022__u2523_((int)(recoveredValue4), (int)(recoveredValue3));
                           recoveredValue112 = (int)(recoveredValue3);
                           break joinrecoveredValue106;
                        } else {
                           if (recoveredValue35 != 18) {
                              int recoveredValue108 = this.spr_u2327__u2523_((int)(recoveredValue4));
                              int recoveredValue109 = recoveredValue108;
                              recoveredValue112 = (int)(recoveredValue109);
                              break joinrecoveredValue106;
                           } else {
                              this.spr_u2022__u2523_((int)(recoveredValue4), (int)(recoveredValue3));
                              recoveredValue112 = (int)(recoveredValue3);
                              break joinrecoveredValue106;
                           }
                        }
                        }
                        int recoveredValue113 = recoveredValue4 + (1);
                        int recoveredValue114 = (int)(recoveredValue112);
                        int recoveredValue115 = (int)(recoveredValue113);
                        int recoveredValue116 = (int)(recoveredValue113);
                        recoveredValue3 = recoveredValue114;
                        recoveredValue4 = recoveredValue115;
                        recoveredValue5 = recoveredValue116;
                        continue looprecoveredValue6;
                     } else {
                        char recoveredValue117 = this.spr_u2588__u252A_((int)(recoveredValue101));
                        int recoveredValue118 = com.spire.presentation.packages.sprmnp.spr_u2545__u252A_((char)(recoveredValue117));
                        int recoveredValue119 = recoveredValue118;
                        if (recoveredValue118 == 21) {
                           int recoveredValue120 = recoveredValue101 + (-1);
                           int recoveredValue121 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2031_;
                           this.spr_u2022__u2523_((int)(recoveredValue101), (int)(recoveredValue121));
                           int recoveredValue122 = (int)(recoveredValue120);
                           int recoveredValue123 = (int)(recoveredValue120);
                           recoveredValue101 = recoveredValue122;
                           recoveredValue102 = recoveredValue123;
                           continue looprecoveredValue103;
                        } else {
                           if (recoveredValue119 == 18) {
                              int recoveredValue124 = recoveredValue101 + (-1);
                              int recoveredValue125 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2031_;
                              this.spr_u2022__u2523_((int)(recoveredValue101), (int)(recoveredValue125));
                              int recoveredValue126 = (int)(recoveredValue124);
                              int recoveredValue127 = (int)(recoveredValue124);
                              recoveredValue101 = recoveredValue126;
                              recoveredValue102 = recoveredValue127;
                              continue looprecoveredValue103;
                           } else {
                              char recoveredValue128 = this.spr_u2588__u252A_((int)(recoveredValue101));
                              boolean recoveredValue129 = com.spire.presentation.packages.sprapp.spr_u2580__u252A_((char)(recoveredValue128));
                              if ((recoveredValue129 ? 1 : 0) == 0) {
                                 char recoveredValue130 = this.spr_u2588__u252A_((int)(recoveredValue4));
                                 boolean recoveredValue131 = com.spire.presentation.packages.sprapp.spr_u2580__u252A_((char)(recoveredValue130));
                                 int recoveredValue138;
                                 joinrecoveredValue132: {
                           if ((recoveredValue131 ? 1 : 0) != 0) {
                                    this.spr_u2022__u2523_((int)(recoveredValue4), (int)(recoveredValue3));
                                    recoveredValue138 = (int)(recoveredValue3);
                                    break joinrecoveredValue132;
                                 } else {
                                    if (recoveredValue35 != 18) {
                                       int recoveredValue134 = this.spr_u2327__u2523_((int)(recoveredValue4));
                                       int recoveredValue135 = recoveredValue134;
                                       recoveredValue138 = (int)(recoveredValue135);
                                       break joinrecoveredValue132;
                                    } else {
                                       this.spr_u2022__u2523_((int)(recoveredValue4), (int)(recoveredValue3));
                                       recoveredValue138 = (int)(recoveredValue3);
                                       break joinrecoveredValue132;
                                    }
                                 }
                                 }
                                 int recoveredValue139 = recoveredValue4 + (1);
                                 int recoveredValue140 = (int)(recoveredValue138);
                                 int recoveredValue141 = (int)(recoveredValue139);
                                 int recoveredValue142 = (int)(recoveredValue139);
                                 recoveredValue3 = recoveredValue140;
                                 recoveredValue4 = recoveredValue141;
                                 recoveredValue5 = recoveredValue142;
                                 continue looprecoveredValue6;
                              } else {
                                 int recoveredValue143 = recoveredValue101 + (-1);
                                 int recoveredValue144 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2031_;
                                 this.spr_u2022__u2523_((int)(recoveredValue101), (int)(recoveredValue144));
                                 int recoveredValue145 = (int)(recoveredValue143);
                                 int recoveredValue146 = (int)(recoveredValue143);
                                 recoveredValue101 = recoveredValue145;
                                 recoveredValue102 = recoveredValue146;
                                 continue looprecoveredValue103;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u00AC__u2523_(int arg0, boolean arg1) {
      int recoveredValue0 = com.spire.presentation.packages.sprapp.spr_u203C_;
      if ((arg1 ? 1 : 0) == 0) {
         this.spr_u2020__u252A_((int)(arg0), (int)(recoveredValue0), (long)(0L));
         return;
      } else {
         this.spr_u2020__u252A_((int)(arg0), (int)(recoveredValue0), (long)(1L));
         return;
      }
   }

   private static boolean spr_u233C__u252A_(int arg0) {
      if (arg0 == 13) {
         return ((1 & 1) != 0);
      } else {
         if (arg0 == 14) {
            return ((1 & 1) != 0);
         } else {
            if (arg0 == 16) {
               return ((1 & 1) != 0);
            } else {
               if (!(arg0 != 18)) {
                  return ((1 & 1) != 0);
               }
               return ((0 & 1) != 0);
            }
         }
      }
   }

   private void spr_u222E__u2523_(com.spire.presentation.packages.sprttp arg0) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprapp)(this)).spr_u00B6_;
      joinrecoveredValue1: {
if ((recoveredValue0 ? 1 : 0) == 0) {
         
         break joinrecoveredValue1;
      } else {
         int recoveredValue3 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u25A1__u252A_();
         int recoveredValue4 = recoveredValue3;
         int recoveredValue5 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u215D__uFE34_();
         int recoveredValue6 = recoveredValue5;
         int recoveredValue7 = (int)(recoveredValue6);
         int recoveredValue8 = (int)(recoveredValue4);
         int recoveredValue9 = (int)(recoveredValue5);
         looprecoveredValue10: while (true) {
            int recoveredValue11 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
            if (recoveredValue9 >= recoveredValue11) {
               
               break joinrecoveredValue1;
            } else {
               int recoveredValue13 = this.spr_u21A1__u2523_((int)(recoveredValue7));
               int recoveredValue14 = recoveredValue13;
               int recoveredValue20;
               joinrecoveredValue15: {
         if (recoveredValue13 != 17) {
                  if (recoveredValue14 == 18) {
                     recoveredValue20 = (int)(recoveredValue8);
                     break joinrecoveredValue15;
                  } else {
                     int recoveredValue17 = recoveredValue14;
                     recoveredValue20 = (int)(recoveredValue17);
                     break joinrecoveredValue15;
                  }
               } else {
                  this.spr_u2326__u252A_((int)(recoveredValue7), (int)(recoveredValue8));
                  recoveredValue20 = (int)(recoveredValue8);
                  break joinrecoveredValue15;
               }
               }
               int recoveredValue21 = recoveredValue7 + (1);
               int recoveredValue22 = (int)(recoveredValue21);
               int recoveredValue23 = (int)(recoveredValue20);
               int recoveredValue24 = (int)(recoveredValue21);
               recoveredValue7 = recoveredValue22;
               recoveredValue8 = recoveredValue23;
               recoveredValue9 = recoveredValue24;
               continue looprecoveredValue10;
            }
         }
      }
      }
      int recoveredValue25 = 12;
      int recoveredValue26 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u215D__uFE34_();
      int recoveredValue27 = recoveredValue26;
      int recoveredValue29 = (int)(recoveredValue27);
      int recoveredValue30 = (int)(recoveredValue25);
      int recoveredValue31 = (int)(recoveredValue26);
      int recoveredValue51;
      int recoveredValue52;
      loopExitrecoveredValue28: {
looprecoveredValue32: while (true) {
         int recoveredValue33 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
         if (recoveredValue31 >= recoveredValue33) {
            recoveredValue51 = (int)(recoveredValue29);
recoveredValue52 = (int)(recoveredValue30);
            break loopExitrecoveredValue28;
         } else {
            int recoveredValue35 = this.spr_u21A1__u2523_((int)(recoveredValue29));
            int recoveredValue36 = recoveredValue35;
            int recoveredValue46;
            joinrecoveredValue37: {
      if (recoveredValue35 == 0) {
               int recoveredValue38 = 12;
               recoveredValue46 = (int)(recoveredValue38);
               break joinrecoveredValue37;
            } else {
               if (recoveredValue36 != 4) {
                  if (recoveredValue36 != 5) {
                     if (recoveredValue36 != 12) {
                        recoveredValue46 = (int)(recoveredValue30);
                        break joinrecoveredValue37;
                     } else {
                        this.spr_u2326__u252A_((int)(recoveredValue29), (int)(recoveredValue30));
                        recoveredValue46 = (int)(recoveredValue30);
                        break joinrecoveredValue37;
                     }
                  } else {
                     int recoveredValue42 = 15;
                     recoveredValue46 = (int)(recoveredValue42);
                     break joinrecoveredValue37;
                  }
               } else {
                  int recoveredValue44 = 12;
                  recoveredValue46 = (int)(recoveredValue44);
                  break joinrecoveredValue37;
               }
            }
            }
            int recoveredValue47 = recoveredValue29 + (1);
            int recoveredValue48 = (int)(recoveredValue47);
            int recoveredValue49 = (int)(recoveredValue46);
            int recoveredValue50 = (int)(recoveredValue47);
            recoveredValue29 = recoveredValue48;
            recoveredValue30 = recoveredValue49;
            recoveredValue31 = recoveredValue50;
            continue looprecoveredValue32;
         }
      }
      }
      boolean recoveredValue53 = ((com.spire.presentation.packages.sprapp)(this)).spr_u2021_;
      int recoveredValue70;
      joinrecoveredValue54: {
if ((recoveredValue53 ? 1 : 0) == 0) {
         recoveredValue70 = (int)(recoveredValue51);
         break joinrecoveredValue54;
      } else {
         int recoveredValue56 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u215D__uFE34_();
         int recoveredValue57 = recoveredValue56;
         int recoveredValue58 = (int)(recoveredValue57);
         int recoveredValue59 = (int)(recoveredValue56);
         looprecoveredValue60: while (true) {
            int recoveredValue61 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
            if (recoveredValue59 >= recoveredValue61) {
               recoveredValue70 = (int)(recoveredValue58);
               break joinrecoveredValue54;
            } else {
               int recoveredValue63 = this.spr_u21A1__u2523_((int)(recoveredValue58));
               joinrecoveredValue64: {
         if (recoveredValue63 != 5) {
                  
                  break joinrecoveredValue64;
               } else {
                  this.spr_u2326__u252A_((int)(recoveredValue58), (int)(4));
                  
                  break joinrecoveredValue64;
               }
               }
               int recoveredValue67 = recoveredValue58 + (1);
               int recoveredValue68 = (int)(recoveredValue67);
               int recoveredValue69 = (int)(recoveredValue67);
               recoveredValue58 = recoveredValue68;
               recoveredValue59 = recoveredValue69;
               continue looprecoveredValue60;
            }
         }
      }
      }
      int recoveredValue71 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u215D__uFE34_();
      int recoveredValue72 = (recoveredValue71 + 1);
      int recoveredValue73 = recoveredValue72;
      int recoveredValue74 = (int)(recoveredValue73);
      int recoveredValue75 = (int)(recoveredValue72);
      looprecoveredValue76: while (true) {
         int recoveredValue77 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
         int recoveredValue78 = (recoveredValue77 - 1);
         joinrecoveredValue79: {
   if (recoveredValue75 >= recoveredValue78) {
            
            break joinrecoveredValue79;
         } else {
            int recoveredValue81 = this.spr_u21A1__u2523_((int)(recoveredValue74));
            int recoveredValue82 = recoveredValue81;
            if (recoveredValue81 == 13) {
               int recoveredValue86;
               joinrecoveredValue83: {
         if (recoveredValue82 != 13) {
                  recoveredValue86 = (int)(0);
                  break joinrecoveredValue83;
               } else {
                  recoveredValue86 = (int)(1);
                  break joinrecoveredValue83;
               }
               }
               int recoveredValue87 = recoveredValue86;
               int recoveredValue88 = recoveredValue74;
               int recoveredValue89 = (recoveredValue74 + 1);
               int recoveredValue90 = recoveredValue89;
               int recoveredValue92 = (int)(recoveredValue87);
               int recoveredValue93 = (int)(recoveredValue90);
               int recoveredValue94 = (int)(recoveredValue89);
               int recoveredValue122;
               int recoveredValue123;
               loopExitrecoveredValue91: {
         looprecoveredValue95: while (true) {
                  int recoveredValue96 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
                  int recoveredValue97 = (recoveredValue96 - 1);
                  if (recoveredValue94 >= recoveredValue97) {
                     recoveredValue122 = (int)(recoveredValue92);
         recoveredValue123 = (int)(recoveredValue93);
                     break loopExitrecoveredValue91;
                  } else {
                     int recoveredValue99 = this.spr_u21A1__u2523_((int)(recoveredValue93));
                     if (recoveredValue99 == 13) {
                        int recoveredValue100 = this.spr_u21A1__u2523_((int)(recoveredValue93));
                        int recoveredValue105;
                        joinrecoveredValue101: {
                  if (recoveredValue100 != 13) {
                           recoveredValue105 = (int)(recoveredValue92);
                           break joinrecoveredValue101;
                        } else {
                           int recoveredValue103 = recoveredValue92 + (1);
                           recoveredValue105 = (int)(recoveredValue103);
                           break joinrecoveredValue101;
                        }
                        }
                        int recoveredValue106 = recoveredValue93 + (1);
                        int recoveredValue107 = (int)(recoveredValue105);
                        int recoveredValue108 = (int)(recoveredValue106);
                        int recoveredValue109 = (int)(recoveredValue106);
                        recoveredValue92 = recoveredValue107;
                        recoveredValue93 = recoveredValue108;
                        recoveredValue94 = recoveredValue109;
                        continue looprecoveredValue95;
                     } else {
                        int recoveredValue110 = this.spr_u21A1__u2523_((int)(recoveredValue93));
                        if (recoveredValue110 != 18) {
                           recoveredValue122 = (int)(recoveredValue92);
         recoveredValue123 = (int)(recoveredValue93);
                           break loopExitrecoveredValue91;
                        } else {
                           int recoveredValue112 = this.spr_u21A1__u2523_((int)(recoveredValue93));
                           int recoveredValue117;
                           joinrecoveredValue113: {
                     if (recoveredValue112 != 13) {
                              recoveredValue117 = (int)(recoveredValue92);
                              break joinrecoveredValue113;
                           } else {
                              int recoveredValue115 = recoveredValue92 + (1);
                              recoveredValue117 = (int)(recoveredValue115);
                              break joinrecoveredValue113;
                           }
                           }
                           int recoveredValue118 = recoveredValue93 + (1);
                           int recoveredValue119 = (int)(recoveredValue117);
                           int recoveredValue120 = (int)(recoveredValue118);
                           int recoveredValue121 = (int)(recoveredValue118);
                           recoveredValue92 = recoveredValue119;
                           recoveredValue93 = recoveredValue120;
                           recoveredValue94 = recoveredValue121;
                           continue looprecoveredValue95;
                        }
                     }
                  }
               }
               }
               int recoveredValue124 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
               if (recoveredValue123 >= recoveredValue124) {
                  
                  break joinrecoveredValue79;
               } else {
                  if (recoveredValue122 <= 1) {
                     int recoveredValue126 = (recoveredValue88 - 1);
                     int recoveredValue127 = this.spr_u21A1__u2523_((int)(recoveredValue126));
                     int recoveredValue128 = recoveredValue127;
                     int recoveredValue129 = this.spr_u21A1__u2523_((int)(recoveredValue123));
                     int recoveredValue130 = recoveredValue129;
                     int recoveredValue145;
                     joinrecoveredValue131: {
               if (recoveredValue128 != recoveredValue130) {
                        recoveredValue145 = (int)(recoveredValue74);
                        break joinrecoveredValue131;
                     } else {
                        if (recoveredValue128 != 12) {
                           recoveredValue145 = (int)(recoveredValue74);
                           break joinrecoveredValue131;
                        } else {
                           int recoveredValue134 = recoveredValue88;
                           int recoveredValue135 = (int)(recoveredValue134);
                           int recoveredValue136 = (int)(recoveredValue88);
                           looprecoveredValue137: while (true) {
                              joinrecoveredValue138: {
                        if (recoveredValue136 >= recoveredValue123) {
                                 
                                 break joinrecoveredValue138;
                              } else {
                                 int recoveredValue140 = recoveredValue135 + (1);
                                 this.spr_u2326__u252A_((int)(recoveredValue135), (int)(12));
                                 int recoveredValue141 = (int)(recoveredValue140);
                                 int recoveredValue142 = (int)(recoveredValue140);
                                 recoveredValue135 = recoveredValue141;
                                 recoveredValue136 = recoveredValue142;
                                 continue looprecoveredValue137;
                              }
                              }
                              int recoveredValue143 = recoveredValue123;
                              recoveredValue145 = (int)(recoveredValue143);
                              break joinrecoveredValue131;
                           }
                        }
                     }
                     }
                     int recoveredValue146 = recoveredValue145 + (1);
                     int recoveredValue147 = (int)(recoveredValue146);
                     int recoveredValue148 = (int)(recoveredValue146);
                     recoveredValue74 = recoveredValue147;
                     recoveredValue75 = recoveredValue148;
                     continue looprecoveredValue76;
                  } else {
                     
                     break joinrecoveredValue79;
                  }
               }
            } else {
               if (recoveredValue82 != 18) {
                  int recoveredValue150 = recoveredValue74 + (1);
                  int recoveredValue151 = (int)(recoveredValue150);
                  int recoveredValue152 = (int)(recoveredValue150);
                  recoveredValue74 = recoveredValue151;
                  recoveredValue75 = recoveredValue152;
                  continue looprecoveredValue76;
               } else {
                  int recoveredValue156;
                  joinrecoveredValue153: {
            if (recoveredValue82 != 13) {
                     recoveredValue156 = (int)(0);
                     break joinrecoveredValue153;
                  } else {
                     recoveredValue156 = (int)(1);
                     break joinrecoveredValue153;
                  }
                  }
                  int recoveredValue157 = recoveredValue156;
                  int recoveredValue158 = recoveredValue74;
                  int recoveredValue159 = (recoveredValue74 + 1);
                  int recoveredValue160 = recoveredValue159;
                  int recoveredValue162 = (int)(recoveredValue157);
                  int recoveredValue163 = (int)(recoveredValue160);
                  int recoveredValue164 = (int)(recoveredValue159);
                  int recoveredValue192;
                  int recoveredValue193;
                  loopExitrecoveredValue161: {
            looprecoveredValue165: while (true) {
                     int recoveredValue166 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
                     int recoveredValue167 = (recoveredValue166 - 1);
                     if (recoveredValue164 >= recoveredValue167) {
                        recoveredValue192 = (int)(recoveredValue162);
            recoveredValue193 = (int)(recoveredValue163);
                        break loopExitrecoveredValue161;
                     } else {
                        int recoveredValue169 = this.spr_u21A1__u2523_((int)(recoveredValue163));
                        if (recoveredValue169 == 13) {
                           int recoveredValue170 = this.spr_u21A1__u2523_((int)(recoveredValue163));
                           int recoveredValue175;
                           joinrecoveredValue171: {
                     if (recoveredValue170 != 13) {
                              recoveredValue175 = (int)(recoveredValue162);
                              break joinrecoveredValue171;
                           } else {
                              int recoveredValue173 = recoveredValue162 + (1);
                              recoveredValue175 = (int)(recoveredValue173);
                              break joinrecoveredValue171;
                           }
                           }
                           int recoveredValue176 = recoveredValue163 + (1);
                           int recoveredValue177 = (int)(recoveredValue175);
                           int recoveredValue178 = (int)(recoveredValue176);
                           int recoveredValue179 = (int)(recoveredValue176);
                           recoveredValue162 = recoveredValue177;
                           recoveredValue163 = recoveredValue178;
                           recoveredValue164 = recoveredValue179;
                           continue looprecoveredValue165;
                        } else {
                           int recoveredValue180 = this.spr_u21A1__u2523_((int)(recoveredValue163));
                           if (recoveredValue180 != 18) {
                              recoveredValue192 = (int)(recoveredValue162);
            recoveredValue193 = (int)(recoveredValue163);
                              break loopExitrecoveredValue161;
                           } else {
                              int recoveredValue182 = this.spr_u21A1__u2523_((int)(recoveredValue163));
                              int recoveredValue187;
                              joinrecoveredValue183: {
                        if (recoveredValue182 != 13) {
                                 recoveredValue187 = (int)(recoveredValue162);
                                 break joinrecoveredValue183;
                              } else {
                                 int recoveredValue185 = recoveredValue162 + (1);
                                 recoveredValue187 = (int)(recoveredValue185);
                                 break joinrecoveredValue183;
                              }
                              }
                              int recoveredValue188 = recoveredValue163 + (1);
                              int recoveredValue189 = (int)(recoveredValue187);
                              int recoveredValue190 = (int)(recoveredValue188);
                              int recoveredValue191 = (int)(recoveredValue188);
                              recoveredValue162 = recoveredValue189;
                              recoveredValue163 = recoveredValue190;
                              recoveredValue164 = recoveredValue191;
                              continue looprecoveredValue165;
                           }
                        }
                     }
                  }
                  }
                  int recoveredValue194 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
                  if (recoveredValue193 >= recoveredValue194) {
                     
                     break joinrecoveredValue79;
                  } else {
                     if (recoveredValue192 <= 1) {
                        int recoveredValue196 = (recoveredValue158 - 1);
                        int recoveredValue197 = this.spr_u21A1__u2523_((int)(recoveredValue196));
                        int recoveredValue198 = recoveredValue197;
                        int recoveredValue199 = this.spr_u21A1__u2523_((int)(recoveredValue193));
                        int recoveredValue200 = recoveredValue199;
                        int recoveredValue215;
                        joinrecoveredValue201: {
                  if (recoveredValue198 != recoveredValue200) {
                           recoveredValue215 = (int)(recoveredValue74);
                           break joinrecoveredValue201;
                        } else {
                           if (recoveredValue198 != 12) {
                              recoveredValue215 = (int)(recoveredValue74);
                              break joinrecoveredValue201;
                           } else {
                              int recoveredValue204 = recoveredValue158;
                              int recoveredValue205 = (int)(recoveredValue204);
                              int recoveredValue206 = (int)(recoveredValue158);
                              looprecoveredValue207: while (true) {
                                 joinrecoveredValue208: {
                           if (recoveredValue206 >= recoveredValue193) {
                                    
                                    break joinrecoveredValue208;
                                 } else {
                                    int recoveredValue210 = recoveredValue205 + (1);
                                    this.spr_u2326__u252A_((int)(recoveredValue205), (int)(12));
                                    int recoveredValue211 = (int)(recoveredValue210);
                                    int recoveredValue212 = (int)(recoveredValue210);
                                    recoveredValue205 = recoveredValue211;
                                    recoveredValue206 = recoveredValue212;
                                    continue looprecoveredValue207;
                                 }
                                 }
                                 int recoveredValue213 = recoveredValue193;
                                 recoveredValue215 = (int)(recoveredValue213);
                                 break joinrecoveredValue201;
                              }
                           }
                        }
                        }
                        int recoveredValue216 = recoveredValue215 + (1);
                        int recoveredValue217 = (int)(recoveredValue216);
                        int recoveredValue218 = (int)(recoveredValue216);
                        recoveredValue74 = recoveredValue217;
                        recoveredValue75 = recoveredValue218;
                        continue looprecoveredValue76;
                     } else {
                        
                        break joinrecoveredValue79;
                     }
                  }
               }
            }
         }
         }
         int recoveredValue220 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u215D__uFE34_();
         int recoveredValue221 = (recoveredValue220 + 1);
         int recoveredValue222 = recoveredValue221;
         int recoveredValue223 = (int)(recoveredValue222);
         int recoveredValue224 = (int)(recoveredValue221);
         looprecoveredValue225: while (true) {
            int recoveredValue226 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
            int recoveredValue227 = (recoveredValue226 - 1);
            joinrecoveredValue228: {
      if (recoveredValue224 >= recoveredValue227) {
               
               break joinrecoveredValue228;
            } else {
               int recoveredValue230 = this.spr_u21A1__u2523_((int)(recoveredValue223));
               int recoveredValue231 = recoveredValue230;
               if (recoveredValue230 == 16) {
                  int recoveredValue235;
                  joinrecoveredValue232: {
            if (recoveredValue231 != 16) {
                     recoveredValue235 = (int)(0);
                     break joinrecoveredValue232;
                  } else {
                     recoveredValue235 = (int)(1);
                     break joinrecoveredValue232;
                  }
                  }
                  int recoveredValue236 = recoveredValue235;
                  int recoveredValue237 = recoveredValue223;
                  int recoveredValue238 = (recoveredValue223 + 1);
                  int recoveredValue239 = recoveredValue238;
                  int recoveredValue241 = (int)(recoveredValue236);
                  int recoveredValue242 = (int)(recoveredValue239);
                  int recoveredValue243 = (int)(recoveredValue238);
                  int recoveredValue271;
                  int recoveredValue272;
                  loopExitrecoveredValue240: {
            looprecoveredValue244: while (true) {
                     int recoveredValue245 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
                     int recoveredValue246 = (recoveredValue245 - 1);
                     if (recoveredValue243 >= recoveredValue246) {
                        recoveredValue271 = (int)(recoveredValue241);
            recoveredValue272 = (int)(recoveredValue242);
                        break loopExitrecoveredValue240;
                     } else {
                        int recoveredValue248 = this.spr_u21A1__u2523_((int)(recoveredValue242));
                        if (recoveredValue248 == 16) {
                           int recoveredValue249 = this.spr_u21A1__u2523_((int)(recoveredValue242));
                           int recoveredValue254;
                           joinrecoveredValue250: {
                     if (recoveredValue249 != 16) {
                              recoveredValue254 = (int)(recoveredValue241);
                              break joinrecoveredValue250;
                           } else {
                              int recoveredValue252 = recoveredValue241 + (1);
                              recoveredValue254 = (int)(recoveredValue252);
                              break joinrecoveredValue250;
                           }
                           }
                           int recoveredValue255 = recoveredValue242 + (1);
                           int recoveredValue256 = (int)(recoveredValue254);
                           int recoveredValue257 = (int)(recoveredValue255);
                           int recoveredValue258 = (int)(recoveredValue255);
                           recoveredValue241 = recoveredValue256;
                           recoveredValue242 = recoveredValue257;
                           recoveredValue243 = recoveredValue258;
                           continue looprecoveredValue244;
                        } else {
                           int recoveredValue259 = this.spr_u21A1__u2523_((int)(recoveredValue242));
                           if (recoveredValue259 != 18) {
                              recoveredValue271 = (int)(recoveredValue241);
            recoveredValue272 = (int)(recoveredValue242);
                              break loopExitrecoveredValue240;
                           } else {
                              int recoveredValue261 = this.spr_u21A1__u2523_((int)(recoveredValue242));
                              int recoveredValue266;
                              joinrecoveredValue262: {
                        if (recoveredValue261 != 16) {
                                 recoveredValue266 = (int)(recoveredValue241);
                                 break joinrecoveredValue262;
                              } else {
                                 int recoveredValue264 = recoveredValue241 + (1);
                                 recoveredValue266 = (int)(recoveredValue264);
                                 break joinrecoveredValue262;
                              }
                              }
                              int recoveredValue267 = recoveredValue242 + (1);
                              int recoveredValue268 = (int)(recoveredValue266);
                              int recoveredValue269 = (int)(recoveredValue267);
                              int recoveredValue270 = (int)(recoveredValue267);
                              recoveredValue241 = recoveredValue268;
                              recoveredValue242 = recoveredValue269;
                              recoveredValue243 = recoveredValue270;
                              continue looprecoveredValue244;
                           }
                        }
                     }
                  }
                  }
                  int recoveredValue273 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
                  if (recoveredValue272 >= recoveredValue273) {
                     
                     break joinrecoveredValue228;
                  } else {
                     if (recoveredValue271 <= 1) {
                        int recoveredValue275 = (recoveredValue237 - 1);
                        int recoveredValue276 = this.spr_u21A1__u2523_((int)(recoveredValue275));
                        int recoveredValue277 = recoveredValue276;
                        int recoveredValue278 = this.spr_u21A1__u2523_((int)(recoveredValue272));
                        int recoveredValue279 = recoveredValue278;
                        int recoveredValue305;
                        joinrecoveredValue280: {
                  if (recoveredValue277 != recoveredValue279) {
                           recoveredValue305 = (int)(recoveredValue223);
                           break joinrecoveredValue280;
                        } else {
                           if (recoveredValue277 == 12) {
                              int recoveredValue282 = recoveredValue237;
                              int recoveredValue283 = (int)(recoveredValue282);
                              int recoveredValue284 = (int)(recoveredValue237);
                              looprecoveredValue285: while (true) {
                                 joinrecoveredValue286: {
                           if (recoveredValue284 >= recoveredValue272) {
                                    
                                    break joinrecoveredValue286;
                                 } else {
                                    int recoveredValue288 = recoveredValue283 + (1);
                                    this.spr_u2326__u252A_((int)(recoveredValue283), (int)(recoveredValue277));
                                    int recoveredValue289 = (int)(recoveredValue288);
                                    int recoveredValue290 = (int)(recoveredValue288);
                                    recoveredValue283 = recoveredValue289;
                                    recoveredValue284 = recoveredValue290;
                                    continue looprecoveredValue285;
                                 }
                                 }
                                 int recoveredValue291 = recoveredValue272;
                                 recoveredValue305 = (int)(recoveredValue291);
                                 break joinrecoveredValue280;
                              }
                           } else {
                              if (recoveredValue277 != 15) {
                                 recoveredValue305 = (int)(recoveredValue223);
                                 break joinrecoveredValue280;
                              } else {
                                 int recoveredValue294 = recoveredValue237;
                                 int recoveredValue295 = (int)(recoveredValue294);
                                 int recoveredValue296 = (int)(recoveredValue237);
                                 looprecoveredValue297: while (true) {
                                    joinrecoveredValue298: {
                              if (recoveredValue296 >= recoveredValue272) {
                                       
                                       break joinrecoveredValue298;
                                    } else {
                                       int recoveredValue300 = recoveredValue295 + (1);
                                       this.spr_u2326__u252A_((int)(recoveredValue295), (int)(recoveredValue277));
                                       int recoveredValue301 = (int)(recoveredValue300);
                                       int recoveredValue302 = (int)(recoveredValue300);
                                       recoveredValue295 = recoveredValue301;
                                       recoveredValue296 = recoveredValue302;
                                       continue looprecoveredValue297;
                                    }
                                    }
                                    int recoveredValue303 = recoveredValue272;
                                    recoveredValue305 = (int)(recoveredValue303);
                                    break joinrecoveredValue280;
                                 }
                              }
                           }
                        }
                        }
                        int recoveredValue306 = recoveredValue305 + (1);
                        int recoveredValue307 = (int)(recoveredValue306);
                        int recoveredValue308 = (int)(recoveredValue306);
                        recoveredValue223 = recoveredValue307;
                        recoveredValue224 = recoveredValue308;
                        continue looprecoveredValue225;
                     } else {
                        
                        break joinrecoveredValue228;
                     }
                  }
               } else {
                  if (recoveredValue231 != 18) {
                     int recoveredValue310 = recoveredValue223 + (1);
                     int recoveredValue311 = (int)(recoveredValue310);
                     int recoveredValue312 = (int)(recoveredValue310);
                     recoveredValue223 = recoveredValue311;
                     recoveredValue224 = recoveredValue312;
                     continue looprecoveredValue225;
                  } else {
                     int recoveredValue316;
                     joinrecoveredValue313: {
               if (recoveredValue231 != 16) {
                        recoveredValue316 = (int)(0);
                        break joinrecoveredValue313;
                     } else {
                        recoveredValue316 = (int)(1);
                        break joinrecoveredValue313;
                     }
                     }
                     int recoveredValue317 = recoveredValue316;
                     int recoveredValue318 = recoveredValue223;
                     int recoveredValue319 = (recoveredValue223 + 1);
                     int recoveredValue320 = recoveredValue319;
                     int recoveredValue322 = (int)(recoveredValue317);
                     int recoveredValue323 = (int)(recoveredValue320);
                     int recoveredValue324 = (int)(recoveredValue319);
                     int recoveredValue352;
                     int recoveredValue353;
                     loopExitrecoveredValue321: {
               looprecoveredValue325: while (true) {
                        int recoveredValue326 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
                        int recoveredValue327 = (recoveredValue326 - 1);
                        if (recoveredValue324 >= recoveredValue327) {
                           recoveredValue352 = (int)(recoveredValue322);
               recoveredValue353 = (int)(recoveredValue323);
                           break loopExitrecoveredValue321;
                        } else {
                           int recoveredValue329 = this.spr_u21A1__u2523_((int)(recoveredValue323));
                           if (recoveredValue329 == 16) {
                              int recoveredValue330 = this.spr_u21A1__u2523_((int)(recoveredValue323));
                              int recoveredValue335;
                              joinrecoveredValue331: {
                        if (recoveredValue330 != 16) {
                                 recoveredValue335 = (int)(recoveredValue322);
                                 break joinrecoveredValue331;
                              } else {
                                 int recoveredValue333 = recoveredValue322 + (1);
                                 recoveredValue335 = (int)(recoveredValue333);
                                 break joinrecoveredValue331;
                              }
                              }
                              int recoveredValue336 = recoveredValue323 + (1);
                              int recoveredValue337 = (int)(recoveredValue335);
                              int recoveredValue338 = (int)(recoveredValue336);
                              int recoveredValue339 = (int)(recoveredValue336);
                              recoveredValue322 = recoveredValue337;
                              recoveredValue323 = recoveredValue338;
                              recoveredValue324 = recoveredValue339;
                              continue looprecoveredValue325;
                           } else {
                              int recoveredValue340 = this.spr_u21A1__u2523_((int)(recoveredValue323));
                              if (recoveredValue340 != 18) {
                                 recoveredValue352 = (int)(recoveredValue322);
               recoveredValue353 = (int)(recoveredValue323);
                                 break loopExitrecoveredValue321;
                              } else {
                                 int recoveredValue342 = this.spr_u21A1__u2523_((int)(recoveredValue323));
                                 int recoveredValue347;
                                 joinrecoveredValue343: {
                           if (recoveredValue342 != 16) {
                                    recoveredValue347 = (int)(recoveredValue322);
                                    break joinrecoveredValue343;
                                 } else {
                                    int recoveredValue345 = recoveredValue322 + (1);
                                    recoveredValue347 = (int)(recoveredValue345);
                                    break joinrecoveredValue343;
                                 }
                                 }
                                 int recoveredValue348 = recoveredValue323 + (1);
                                 int recoveredValue349 = (int)(recoveredValue347);
                                 int recoveredValue350 = (int)(recoveredValue348);
                                 int recoveredValue351 = (int)(recoveredValue348);
                                 recoveredValue322 = recoveredValue349;
                                 recoveredValue323 = recoveredValue350;
                                 recoveredValue324 = recoveredValue351;
                                 continue looprecoveredValue325;
                              }
                           }
                        }
                     }
                     }
                     int recoveredValue354 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
                     if (recoveredValue353 >= recoveredValue354) {
                        
                        break joinrecoveredValue228;
                     } else {
                        if (recoveredValue352 <= 1) {
                           int recoveredValue356 = (recoveredValue318 - 1);
                           int recoveredValue357 = this.spr_u21A1__u2523_((int)(recoveredValue356));
                           int recoveredValue358 = recoveredValue357;
                           int recoveredValue359 = this.spr_u21A1__u2523_((int)(recoveredValue353));
                           int recoveredValue360 = recoveredValue359;
                           int recoveredValue386;
                           joinrecoveredValue361: {
                     if (recoveredValue358 != recoveredValue360) {
                              recoveredValue386 = (int)(recoveredValue223);
                              break joinrecoveredValue361;
                           } else {
                              if (recoveredValue358 == 12) {
                                 int recoveredValue363 = recoveredValue318;
                                 int recoveredValue364 = (int)(recoveredValue363);
                                 int recoveredValue365 = (int)(recoveredValue318);
                                 looprecoveredValue366: while (true) {
                                    joinrecoveredValue367: {
                              if (recoveredValue365 >= recoveredValue353) {
                                       
                                       break joinrecoveredValue367;
                                    } else {
                                       int recoveredValue369 = recoveredValue364 + (1);
                                       this.spr_u2326__u252A_((int)(recoveredValue364), (int)(recoveredValue358));
                                       int recoveredValue370 = (int)(recoveredValue369);
                                       int recoveredValue371 = (int)(recoveredValue369);
                                       recoveredValue364 = recoveredValue370;
                                       recoveredValue365 = recoveredValue371;
                                       continue looprecoveredValue366;
                                    }
                                    }
                                    int recoveredValue372 = recoveredValue353;
                                    recoveredValue386 = (int)(recoveredValue372);
                                    break joinrecoveredValue361;
                                 }
                              } else {
                                 if (recoveredValue358 != 15) {
                                    recoveredValue386 = (int)(recoveredValue223);
                                    break joinrecoveredValue361;
                                 } else {
                                    int recoveredValue375 = recoveredValue318;
                                    int recoveredValue376 = (int)(recoveredValue375);
                                    int recoveredValue377 = (int)(recoveredValue318);
                                    looprecoveredValue378: while (true) {
                                       joinrecoveredValue379: {
                                 if (recoveredValue377 >= recoveredValue353) {
                                          
                                          break joinrecoveredValue379;
                                       } else {
                                          int recoveredValue381 = recoveredValue376 + (1);
                                          this.spr_u2326__u252A_((int)(recoveredValue376), (int)(recoveredValue358));
                                          int recoveredValue382 = (int)(recoveredValue381);
                                          int recoveredValue383 = (int)(recoveredValue381);
                                          recoveredValue376 = recoveredValue382;
                                          recoveredValue377 = recoveredValue383;
                                          continue looprecoveredValue378;
                                       }
                                       }
                                       int recoveredValue384 = recoveredValue353;
                                       recoveredValue386 = (int)(recoveredValue384);
                                       break joinrecoveredValue361;
                                    }
                                 }
                              }
                           }
                           }
                           int recoveredValue387 = recoveredValue386 + (1);
                           int recoveredValue388 = (int)(recoveredValue387);
                           int recoveredValue389 = (int)(recoveredValue387);
                           recoveredValue223 = recoveredValue388;
                           recoveredValue224 = recoveredValue389;
                           continue looprecoveredValue225;
                        } else {
                           
                           break joinrecoveredValue228;
                        }
                     }
                  }
               }
            }
            }
            int recoveredValue391 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u215D__uFE34_();
            int recoveredValue392 = recoveredValue391;
            int recoveredValue394 = (int)(recoveredValue392);
            int recoveredValue395 = (int)(recoveredValue391);
            int recoveredValue555;
            loopExitrecoveredValue393: {
      looprecoveredValue396: while (true) {
               int recoveredValue397 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
               if (recoveredValue395 >= recoveredValue397) {
                  recoveredValue555 = (int)(recoveredValue394);
                  break loopExitrecoveredValue393;
               } else {
                  int recoveredValue399 = this.spr_u21A1__u2523_((int)(recoveredValue394));
                  int recoveredValue551;
                  joinrecoveredValue400: {
            if (recoveredValue399 == 14) {
                     int recoveredValue401 = this.spr_u21A1__u2523_((int)(recoveredValue394));
                     int recoveredValue405;
                     joinrecoveredValue402: {
               if (recoveredValue401 != 18) {
                        recoveredValue405 = (int)(0);
                        break joinrecoveredValue402;
                     } else {
                        recoveredValue405 = (int)(1);
                        break joinrecoveredValue402;
                     }
                     }
                     int recoveredValue406 = recoveredValue405;
                     int recoveredValue407 = recoveredValue394;
                     int recoveredValue408 = recoveredValue394;
                     int recoveredValue410 = (int)(recoveredValue406);
                     int recoveredValue411 = (int)(recoveredValue408);
                     int recoveredValue412 = (int)(recoveredValue394);
                     int recoveredValue439;
                     int recoveredValue440;
                     loopExitrecoveredValue409: {
               looprecoveredValue413: while (true) {
                        int recoveredValue414 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
                        if (recoveredValue412 >= recoveredValue414) {
                           recoveredValue439 = (int)(recoveredValue410);
               recoveredValue440 = (int)(recoveredValue411);
                           break loopExitrecoveredValue409;
                        } else {
                           int recoveredValue416 = this.spr_u21A1__u2523_((int)(recoveredValue411));
                           if (recoveredValue416 == 14) {
                              int recoveredValue417 = this.spr_u21A1__u2523_((int)(recoveredValue411));
                              int recoveredValue422;
                              joinrecoveredValue418: {
                        if (recoveredValue417 == 18) {
                                 recoveredValue422 = (int)(recoveredValue410);
                                 break joinrecoveredValue418;
                              } else {
                                 int recoveredValue420 = 0;
                                 recoveredValue422 = (int)(recoveredValue420);
                                 break joinrecoveredValue418;
                              }
                              }
                              int recoveredValue423 = recoveredValue411 + (1);
                              int recoveredValue424 = (int)(recoveredValue422);
                              int recoveredValue425 = (int)(recoveredValue423);
                              int recoveredValue426 = (int)(recoveredValue423);
                              recoveredValue410 = recoveredValue424;
                              recoveredValue411 = recoveredValue425;
                              recoveredValue412 = recoveredValue426;
                              continue looprecoveredValue413;
                           } else {
                              int recoveredValue427 = this.spr_u21A1__u2523_((int)(recoveredValue411));
                              if (recoveredValue427 != 18) {
                                 recoveredValue439 = (int)(recoveredValue410);
               recoveredValue440 = (int)(recoveredValue411);
                                 break loopExitrecoveredValue409;
                              } else {
                                 int recoveredValue429 = this.spr_u21A1__u2523_((int)(recoveredValue411));
                                 int recoveredValue434;
                                 joinrecoveredValue430: {
                           if (recoveredValue429 == 18) {
                                    recoveredValue434 = (int)(recoveredValue410);
                                    break joinrecoveredValue430;
                                 } else {
                                    int recoveredValue432 = 0;
                                    recoveredValue434 = (int)(recoveredValue432);
                                    break joinrecoveredValue430;
                                 }
                                 }
                                 int recoveredValue435 = recoveredValue411 + (1);
                                 int recoveredValue436 = (int)(recoveredValue434);
                                 int recoveredValue437 = (int)(recoveredValue435);
                                 int recoveredValue438 = (int)(recoveredValue435);
                                 recoveredValue410 = recoveredValue436;
                                 recoveredValue411 = recoveredValue437;
                                 recoveredValue412 = recoveredValue438;
                                 continue looprecoveredValue413;
                              }
                           }
                        }
                     }
                     }
                     joinrecoveredValue441: {
               if (recoveredValue439 != 0) {
                        
                        break joinrecoveredValue441;
                     } else {
                        int recoveredValue443 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u215D__uFE34_();
                        int recoveredValue450;
                        joinrecoveredValue444: {
                  if (recoveredValue407 != recoveredValue443) {
                           int recoveredValue445 = (recoveredValue407 - 1);
                           int recoveredValue446 = this.spr_u21A1__u2523_((int)(recoveredValue445));
                           recoveredValue450 = (int)(recoveredValue446);
                           break joinrecoveredValue444;
                        } else {
                           int recoveredValue448 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u25A1__u252A_();
                           recoveredValue450 = (int)(recoveredValue448);
                           break joinrecoveredValue444;
                        }
                        }
                        int recoveredValue451 = recoveredValue450;
                        int recoveredValue463;
                        joinrecoveredValue452: {
                  if (recoveredValue451 == 12) {
                           recoveredValue463 = (int)(recoveredValue451);
                           break joinrecoveredValue452;
                        } else {
                           int recoveredValue454 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
                           int recoveredValue460;
                           joinrecoveredValue455: {
                     if (recoveredValue440 != recoveredValue454) {
                              int recoveredValue456 = this.spr_u21A1__u2523_((int)(recoveredValue440));
                              recoveredValue460 = (int)(recoveredValue456);
                              break joinrecoveredValue455;
                           } else {
                              int recoveredValue458 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u215E__u2522_();
                              recoveredValue460 = (int)(recoveredValue458);
                              break joinrecoveredValue455;
                           }
                           }
                           int recoveredValue461 = recoveredValue460;
                           recoveredValue463 = (int)(recoveredValue461);
                           break joinrecoveredValue452;
                        }
                        }
                        if (recoveredValue463 != 12) {
                           
                           break joinrecoveredValue441;
                        } else {
                           int recoveredValue465 = recoveredValue407;
                           int recoveredValue466 = (int)(recoveredValue465);
                           int recoveredValue467 = (int)(recoveredValue407);
                           looprecoveredValue468: while (true) {
                              if (recoveredValue467 >= recoveredValue440) {
                                 
                                 break joinrecoveredValue441;
                              } else {
                                 int recoveredValue470 = recoveredValue466 + (1);
                                 this.spr_u2326__u252A_((int)(recoveredValue466), (int)(12));
                                 int recoveredValue471 = (int)(recoveredValue470);
                                 int recoveredValue472 = (int)(recoveredValue470);
                                 recoveredValue466 = recoveredValue471;
                                 recoveredValue467 = recoveredValue472;
                                 continue looprecoveredValue468;
                              }
                           }
                        }
                     }
                     }
                     int recoveredValue473 = recoveredValue440;
                     recoveredValue551 = (int)(recoveredValue473);
                     break joinrecoveredValue400;
                  } else {
                     int recoveredValue475 = this.spr_u21A1__u2523_((int)(recoveredValue394));
                     if (recoveredValue475 != 18) {
                        recoveredValue551 = (int)(recoveredValue394);
                        break joinrecoveredValue400;
                     } else {
                        int recoveredValue477 = this.spr_u21A1__u2523_((int)(recoveredValue394));
                        int recoveredValue481;
                        joinrecoveredValue478: {
                  if (recoveredValue477 != 18) {
                           recoveredValue481 = (int)(0);
                           break joinrecoveredValue478;
                        } else {
                           recoveredValue481 = (int)(1);
                           break joinrecoveredValue478;
                        }
                        }
                        int recoveredValue482 = recoveredValue481;
                        int recoveredValue483 = recoveredValue394;
                        int recoveredValue484 = recoveredValue394;
                        int recoveredValue486 = (int)(recoveredValue482);
                        int recoveredValue487 = (int)(recoveredValue484);
                        int recoveredValue488 = (int)(recoveredValue394);
                        int recoveredValue515;
                        int recoveredValue516;
                        loopExitrecoveredValue485: {
                  looprecoveredValue489: while (true) {
                           int recoveredValue490 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
                           if (recoveredValue488 >= recoveredValue490) {
                              recoveredValue515 = (int)(recoveredValue486);
                  recoveredValue516 = (int)(recoveredValue487);
                              break loopExitrecoveredValue485;
                           } else {
                              int recoveredValue492 = this.spr_u21A1__u2523_((int)(recoveredValue487));
                              if (recoveredValue492 == 14) {
                                 int recoveredValue493 = this.spr_u21A1__u2523_((int)(recoveredValue487));
                                 int recoveredValue498;
                                 joinrecoveredValue494: {
                           if (recoveredValue493 == 18) {
                                    recoveredValue498 = (int)(recoveredValue486);
                                    break joinrecoveredValue494;
                                 } else {
                                    int recoveredValue496 = 0;
                                    recoveredValue498 = (int)(recoveredValue496);
                                    break joinrecoveredValue494;
                                 }
                                 }
                                 int recoveredValue499 = recoveredValue487 + (1);
                                 int recoveredValue500 = (int)(recoveredValue498);
                                 int recoveredValue501 = (int)(recoveredValue499);
                                 int recoveredValue502 = (int)(recoveredValue499);
                                 recoveredValue486 = recoveredValue500;
                                 recoveredValue487 = recoveredValue501;
                                 recoveredValue488 = recoveredValue502;
                                 continue looprecoveredValue489;
                              } else {
                                 int recoveredValue503 = this.spr_u21A1__u2523_((int)(recoveredValue487));
                                 if (recoveredValue503 != 18) {
                                    recoveredValue515 = (int)(recoveredValue486);
                  recoveredValue516 = (int)(recoveredValue487);
                                    break loopExitrecoveredValue485;
                                 } else {
                                    int recoveredValue505 = this.spr_u21A1__u2523_((int)(recoveredValue487));
                                    int recoveredValue510;
                                    joinrecoveredValue506: {
                              if (recoveredValue505 == 18) {
                                       recoveredValue510 = (int)(recoveredValue486);
                                       break joinrecoveredValue506;
                                    } else {
                                       int recoveredValue508 = 0;
                                       recoveredValue510 = (int)(recoveredValue508);
                                       break joinrecoveredValue506;
                                    }
                                    }
                                    int recoveredValue511 = recoveredValue487 + (1);
                                    int recoveredValue512 = (int)(recoveredValue510);
                                    int recoveredValue513 = (int)(recoveredValue511);
                                    int recoveredValue514 = (int)(recoveredValue511);
                                    recoveredValue486 = recoveredValue512;
                                    recoveredValue487 = recoveredValue513;
                                    recoveredValue488 = recoveredValue514;
                                    continue looprecoveredValue489;
                                 }
                              }
                           }
                        }
                        }
                        joinrecoveredValue517: {
                  if (recoveredValue515 != 0) {
                           
                           break joinrecoveredValue517;
                        } else {
                           int recoveredValue519 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u215D__uFE34_();
                           int recoveredValue526;
                           joinrecoveredValue520: {
                     if (recoveredValue483 != recoveredValue519) {
                              int recoveredValue521 = (recoveredValue483 - 1);
                              int recoveredValue522 = this.spr_u21A1__u2523_((int)(recoveredValue521));
                              recoveredValue526 = (int)(recoveredValue522);
                              break joinrecoveredValue520;
                           } else {
                              int recoveredValue524 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u25A1__u252A_();
                              recoveredValue526 = (int)(recoveredValue524);
                              break joinrecoveredValue520;
                           }
                           }
                           int recoveredValue527 = recoveredValue526;
                           int recoveredValue539;
                           joinrecoveredValue528: {
                     if (recoveredValue527 == 12) {
                              recoveredValue539 = (int)(recoveredValue527);
                              break joinrecoveredValue528;
                           } else {
                              int recoveredValue530 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
                              int recoveredValue536;
                              joinrecoveredValue531: {
                        if (recoveredValue516 != recoveredValue530) {
                                 int recoveredValue532 = this.spr_u21A1__u2523_((int)(recoveredValue516));
                                 recoveredValue536 = (int)(recoveredValue532);
                                 break joinrecoveredValue531;
                              } else {
                                 int recoveredValue534 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u215E__u2522_();
                                 recoveredValue536 = (int)(recoveredValue534);
                                 break joinrecoveredValue531;
                              }
                              }
                              int recoveredValue537 = recoveredValue536;
                              recoveredValue539 = (int)(recoveredValue537);
                              break joinrecoveredValue528;
                           }
                           }
                           if (recoveredValue539 != 12) {
                              
                              break joinrecoveredValue517;
                           } else {
                              int recoveredValue541 = recoveredValue483;
                              int recoveredValue542 = (int)(recoveredValue541);
                              int recoveredValue543 = (int)(recoveredValue483);
                              looprecoveredValue544: while (true) {
                                 if (recoveredValue543 >= recoveredValue516) {
                                    
                                    break joinrecoveredValue517;
                                 } else {
                                    int recoveredValue546 = recoveredValue542 + (1);
                                    this.spr_u2326__u252A_((int)(recoveredValue542), (int)(12));
                                    int recoveredValue547 = (int)(recoveredValue546);
                                    int recoveredValue548 = (int)(recoveredValue546);
                                    recoveredValue542 = recoveredValue547;
                                    recoveredValue543 = recoveredValue548;
                                    continue looprecoveredValue544;
                                 }
                              }
                           }
                        }
                        }
                        int recoveredValue549 = recoveredValue516;
                        recoveredValue551 = (int)(recoveredValue549);
                        break joinrecoveredValue400;
                     }
                  }
                  }
                  int recoveredValue552 = recoveredValue551 + (1);
                  int recoveredValue553 = (int)(recoveredValue552);
                  int recoveredValue554 = (int)(recoveredValue552);
                  recoveredValue394 = recoveredValue553;
                  recoveredValue395 = recoveredValue554;
                  continue looprecoveredValue396;
               }
            }
            }
            int recoveredValue556 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u215D__uFE34_();
            int recoveredValue557 = recoveredValue556;
            int recoveredValue559 = (int)(recoveredValue557);
            int recoveredValue560 = (int)(recoveredValue556);
            int recoveredValue610;
            loopExitrecoveredValue558: {
      looprecoveredValue561: while (true) {
               int recoveredValue562 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
               if (recoveredValue560 >= recoveredValue562) {
                  recoveredValue610 = (int)(recoveredValue559);
                  break loopExitrecoveredValue558;
               } else {
                  int recoveredValue564 = this.spr_u21A1__u2523_((int)(recoveredValue559));
                  int recoveredValue565 = recoveredValue564;
                  int recoveredValue566 = this.spr_u21A1__u2523_((int)(recoveredValue559));
                  boolean recoveredValue567 = com.spire.presentation.packages.sprapp.spr_u233C__u252A_((int)(recoveredValue566));
                  joinrecoveredValue568: {
            if ((recoveredValue567 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue568;
                  } else {
                     int recoveredValue573;
                     joinrecoveredValue570: {
               if (recoveredValue565 != 18) {
                        recoveredValue573 = (int)(0);
                        break joinrecoveredValue570;
                     } else {
                        recoveredValue573 = (int)(1);
                        break joinrecoveredValue570;
                     }
                     }
                     int recoveredValue574 = recoveredValue573;
                     int recoveredValue575 = recoveredValue559;
                     int recoveredValue576 = (recoveredValue559 + 1);
                     int recoveredValue577 = recoveredValue576;
                     int recoveredValue578 = (int)(recoveredValue574);
                     int recoveredValue579 = (int)(recoveredValue577);
                     int recoveredValue580 = (int)(recoveredValue576);
                     looprecoveredValue581: while (true) {
                        int recoveredValue582 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
                        joinrecoveredValue583: {
                  if (recoveredValue580 >= recoveredValue582) {
                           
                           break joinrecoveredValue583;
                        } else {
                           int recoveredValue585 = this.spr_u21A1__u2523_((int)(recoveredValue579));
                           boolean recoveredValue586 = com.spire.presentation.packages.sprapp.spr_u233C__u252A_((int)(recoveredValue585));
                           if ((recoveredValue586 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue583;
                           } else {
                              int recoveredValue588 = this.spr_u21A1__u2523_((int)(recoveredValue579));
                              int recoveredValue593;
                              joinrecoveredValue589: {
                        if (recoveredValue588 == 18) {
                                 recoveredValue593 = (int)(recoveredValue578);
                                 break joinrecoveredValue589;
                              } else {
                                 int recoveredValue591 = 0;
                                 recoveredValue593 = (int)(recoveredValue591);
                                 break joinrecoveredValue589;
                              }
                              }
                              int recoveredValue594 = recoveredValue579 + (1);
                              int recoveredValue595 = (int)(recoveredValue593);
                              int recoveredValue596 = (int)(recoveredValue594);
                              int recoveredValue597 = (int)(recoveredValue594);
                              recoveredValue578 = recoveredValue595;
                              recoveredValue579 = recoveredValue596;
                              recoveredValue580 = recoveredValue597;
                              continue looprecoveredValue581;
                           }
                        }
                        }
                        if (recoveredValue578 != 0) {
                           
                           break joinrecoveredValue568;
                        } else {
                           int recoveredValue599 = recoveredValue575;
                           int recoveredValue600 = (int)(recoveredValue599);
                           int recoveredValue601 = (int)(recoveredValue575);
                           looprecoveredValue602: while (true) {
                              if (recoveredValue601 >= recoveredValue579) {
                                 
                                 break joinrecoveredValue568;
                              } else {
                                 int recoveredValue604 = recoveredValue600 + (1);
                                 this.spr_u2326__u252A_((int)(recoveredValue600), (int)(22));
                                 int recoveredValue605 = (int)(recoveredValue604);
                                 int recoveredValue606 = (int)(recoveredValue604);
                                 recoveredValue600 = recoveredValue605;
                                 recoveredValue601 = recoveredValue606;
                                 continue looprecoveredValue602;
                              }
                           }
                        }
                     }
                  }
                  }
                  int recoveredValue607 = recoveredValue559 + (1);
                  int recoveredValue608 = (int)(recoveredValue607);
                  int recoveredValue609 = (int)(recoveredValue607);
                  recoveredValue559 = recoveredValue608;
                  recoveredValue560 = recoveredValue609;
                  continue looprecoveredValue561;
               }
            }
            }
            int recoveredValue611 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u25A1__u252A_();
            int recoveredValue615;
            joinrecoveredValue612: {
      if (recoveredValue611 != 0) {
               recoveredValue615 = (int)(12);
               break joinrecoveredValue612;
            } else {
               recoveredValue615 = (int)(0);
               break joinrecoveredValue612;
            }
            }
            int recoveredValue616 = recoveredValue615;
            int recoveredValue617 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u215D__uFE34_();
            int recoveredValue618 = recoveredValue617;
            int recoveredValue619 = (int)(recoveredValue618);
            int recoveredValue620 = (int)(recoveredValue616);
            int recoveredValue621 = (int)(recoveredValue617);
            looprecoveredValue622: while (true) {
               int recoveredValue623 = ((com.spire.presentation.packages.sprttp)(arg0)).spr_u2589__u222B_();
               joinrecoveredValue624: {
         if (recoveredValue621 >= recoveredValue623) {
                  
                  break joinrecoveredValue624;
               } else {
                  int recoveredValue626 = this.spr_u21A1__u2523_((int)(recoveredValue619));
                  int recoveredValue627 = recoveredValue626;
                  int recoveredValue635;
                  joinrecoveredValue628: {
            if (recoveredValue626 != 4) {
                     if (recoveredValue627 != 0) {
                        if (recoveredValue627 != 12) {
                           recoveredValue635 = (int)(recoveredValue620);
                           break joinrecoveredValue628;
                        } else {
                           this.spr_u2326__u252A_((int)(recoveredValue619), (int)(recoveredValue620));
                           recoveredValue635 = (int)(recoveredValue620);
                           break joinrecoveredValue628;
                        }
                     } else {
                        int recoveredValue631 = 0;
                        recoveredValue635 = (int)(recoveredValue631);
                        break joinrecoveredValue628;
                     }
                  } else {
                     int recoveredValue633 = 12;
                     recoveredValue635 = (int)(recoveredValue633);
                     break joinrecoveredValue628;
                  }
                  }
                  int recoveredValue636 = recoveredValue619 + (1);
                  int recoveredValue637 = (int)(recoveredValue636);
                  int recoveredValue638 = (int)(recoveredValue635);
                  int recoveredValue639 = (int)(recoveredValue636);
                  recoveredValue619 = recoveredValue637;
                  recoveredValue620 = recoveredValue638;
                  recoveredValue621 = recoveredValue639;
                  continue looprecoveredValue622;
               }
               }
               return;
            }
         }
      }
   }
}
