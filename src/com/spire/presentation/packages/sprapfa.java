package com.spire.presentation.packages;

public class sprapfa {
   private static final int spr_u201D_ = 3;
   private static final double[][] spr_u2031_ = new double[7][7];

   static {
      int i;
      int j;
      for (int l = i = -3; l <= 3; l = ++i) {
         for (int k = j = -3; k <= 3; k = j) {
            double d0 = 1.0;
            if (i != 0) {
               d0 = 3.0
                  * sprrgga.spr_u2023__u203B__uFEFF__u2014_/* $VF was: spr‣※﻿— */(i * Math.PI)
                  * sprrgga.spr_u2023__u203B__uFEFF__u2014_/* $VF was: spr‣※﻿— */(i * Math.PI / 3.0)
                  / (9.869604401089358 * i * i);
            }

            double d1 = 1.0;
            if (j != 0) {
               d1 = 3.0
                  * sprrgga.spr_u2023__u203B__uFEFF__u2014_/* $VF was: spr‣※﻿— */(j * Math.PI)
                  * sprrgga.spr_u2023__u203B__uFEFF__u2014_/* $VF was: spr‣※﻿— */(j * Math.PI / 3.0)
                  / (9.869604401089358 * j * j);
            }

            double d2 = d0 * d1;
            double[] adouble = spr_u2031_[i + 3];
            int i1 = j + 3;
            j++;
            adouble[i1] = d2;
         }
      }
   }

   public static void spr_u2516__u201C__uFEFF__u2014_/* $VF was: spr┖“﻿— */(sprlrea sprlrea, int i, int j, int k) {
      sprrta sprrta = sprlrea.spr_u2526__u00B6__uFEFF__u2014_/* $VF was: spr┦¶﻿— */(i, j);

      try {
         if (k != 0) {
            sprcqfa sprcqfa = new sprcqfa(sprrta);
            sprhnfa sprhnfa = com.spire.presentation.packages.sprhnfa.spr_u2515__u201C__uFEFF__u2014_/* $VF was: spr┕“﻿— */(
               k, sprlrea.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprlrea.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), i, j, sprcqfa
            );
            sprlrea.spr_u244A__u2019_/* $VF was: spr⑊’ */(sprlrea.spr_u2122__u2013_/* $VF was: spr™– */().spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprhnfa);
         }

         sprrta.spr_u3028__u2018_/* $VF was: spr〨‘ */();
      } finally {
         if (sprrta != null) {
            sprrta.dispose();
         }
      }
   }

   public static int[] spr_u201C__u201C__uFEFF__u2014_(int[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
      switch (arg5) {
         case 0: {
         if (0 != 0) {
            int recoveredValue0 = (int)(arg3);
            looprecoveredValue1: while (true) {
               if (0 != 0) {
                  int recoveredValue2 = (int)(recoveredValue0);
                  recoveredValue0 = recoveredValue2;
                  continue looprecoveredValue1;
               } else {
                  int recoveredValue3 = (recoveredValue0 * arg4);
                  int[] recoveredValue4 = com.spire.presentation.packages.sprsmfa.spr_u2516__u201D__uFEFF__u2014_((int)(recoveredValue3));
                  int[] recoveredValue5 = recoveredValue4;
                  return (int[])(recoveredValue4);
               }
            }
         } else {
            int recoveredValue6 = (arg3 * arg4);
            int[] recoveredValue7 = com.spire.presentation.packages.sprsmfa.spr_u2516__u201D__uFEFF__u2014_((int)(recoveredValue6));
            int[] recoveredValue8 = recoveredValue7;
            return (int[])(recoveredValue7);
         }
         }
         case 1: case 2: case 3: case 4: case 5: {
         int[] recoveredValue9 = com.spire.presentation.packages.sprapfa.spr_u257B__u201C__uFEFF__u2014_((int[])(arg0), (int)(arg1), (int)(arg2), (int)(arg3), (int)(arg4), (int)(arg5));
         int[] recoveredValue10 = recoveredValue9;
         return (int[])(recoveredValue9);
         }
         case 6: {
         int[] recoveredValue11 = com.spire.presentation.packages.sprapfa.spr_u257A__u201C__uFEFF__u2014_((int[])(arg0), (int)(arg1), (int)(arg2), (int)(arg3), (int)(arg4));
         int[] recoveredValue12 = recoveredValue11;
         return (int[])(recoveredValue11);
         }
         case 7: {
         int[] recoveredValue13 = com.spire.presentation.packages.sprapfa.spr_u253A__u2019__uFEFF__u2014_((int[])(arg0), (int)(arg1), (int)(arg2), (int)(arg3), (int)(arg4));
         int[] recoveredValue14 = recoveredValue13;
         return (int[])(recoveredValue13);
         }
         default: {
         com.spire.presentation.packages.sprawja recoveredValue20 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprsfy.spr_u2156__u201C_((java.lang.String)(("5\u00104\u001c=\u0010\u0013\f7\u0010"))))), (java.lang.String)((com.spire.presentation.packages.sprvfo.spr_u2156__u201C_((java.lang.String)(("f7W\u007f@:A6H:\u0012+K/W\u007f[,\u00121]+\u0012,G/B0@+W;\u001c"))))));
         throw recoveredValue20;
         }
      }
   }

   private static int[] spr_u253A__u2019__uFEFF__u2014_(int[] arg0, int arg1, int arg2, int arg3, int arg4) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprsfy.spr_u2156__u201C_((java.lang.String)(("7\u001c?\u0010+\u0006"))))));
         throw recoveredValue3;
      }
      int recoveredValue4 = arg0.length;
      int recoveredValue5 = (arg1 * arg2);
      if (!(recoveredValue4 == recoveredValue5)) {
         com.spire.presentation.packages.sprawja recoveredValue11 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprvfo.spr_u2156__u201C_((java.lang.String)(("/['W3A"))))), (java.lang.String)((com.spire.presentation.packages.sprsfy.spr_u2156__u201C_((java.lang.String)(("!/\u0010g\u0005.\r\"\u00194U+\u0010)\u00123\u001dg\u0006/\u001a2\u0019#U%\u0010g\u00106\u0000&\u0019g\u0001(U3\u001d\"U0\u001c#\u0001/_/\u0010.\u0012/\u0001"))))));
         throw recoveredValue11;
      }
      double recoveredValue12 = (double)(arg3);
      double recoveredValue13 = (double)(arg1);
      double recoveredValue14 = (recoveredValue12 / recoveredValue13);
      double recoveredValue15 = recoveredValue14;
      double recoveredValue16 = (double)(arg4);
      double recoveredValue17 = (double)(arg2);
      double recoveredValue18 = (recoveredValue16 / recoveredValue17);
      double recoveredValue19 = recoveredValue18;
      double recoveredValue20 = (1.0D / recoveredValue15);
      double recoveredValue21 = recoveredValue20;
      double recoveredValue22 = (1.0D / recoveredValue19);
      double recoveredValue23 = recoveredValue22;
      int recoveredValue24 = (arg3 * arg4);
      int[] recoveredValue25 = com.spire.presentation.packages.sprsmfa.spr_u2516__u201D__uFEFF__u2014_((int)(recoveredValue24));
      int[] recoveredValue26 = recoveredValue25;
      int recoveredValue27 = 0;
      int recoveredValue28 = (int)(recoveredValue27);
      int recoveredValue29 = (int)(0);
      looprecoveredValue30: while (true) {
         if (recoveredValue29 >= arg3) {
            return (int[])(recoveredValue26);
         } else {
            int recoveredValue31 = 0;
            int recoveredValue32 = (int)(recoveredValue31);
            int recoveredValue33 = (int)(0);
            looprecoveredValue34: while (true) {
               if (recoveredValue33 >= arg4) {
                  int recoveredValue35 = recoveredValue28 + (1);
                  int recoveredValue36 = (int)(recoveredValue35);
                  int recoveredValue37 = (int)(recoveredValue35);
                  recoveredValue28 = recoveredValue36;
                  recoveredValue29 = recoveredValue37;
                  continue looprecoveredValue30;
               } else {
                  double recoveredValue38 = (double)(recoveredValue28);
                  double recoveredValue39 = (recoveredValue38 + 0.5D);
                  double recoveredValue40 = (recoveredValue21 * recoveredValue39);
                  int recoveredValue41 = (int)(recoveredValue40);
                  int recoveredValue42 = recoveredValue41;
                  double recoveredValue43 = (double)(recoveredValue32);
                  double recoveredValue44 = (recoveredValue43 + 0.5D);
                  double recoveredValue45 = (recoveredValue23 * recoveredValue44);
                  int recoveredValue46 = (int)(recoveredValue45);
                  int recoveredValue47 = recoveredValue46;
                  int recoveredValue48 = (recoveredValue47 * arg1);
                  int recoveredValue49 = (recoveredValue42 + recoveredValue48);
                  int recoveredValue50 = arg0[recoveredValue49];
                  int recoveredValue51 = recoveredValue50;
                  int recoveredValue52 = (recoveredValue32 * arg3);
                  int recoveredValue53 = (recoveredValue28 + recoveredValue52);
                  int recoveredValue54 = recoveredValue32 + (1);
                  recoveredValue26[recoveredValue53] = recoveredValue51;
                  int recoveredValue55 = (int)(recoveredValue54);
                  int recoveredValue56 = (int)(recoveredValue54);
                  recoveredValue32 = recoveredValue55;
                  recoveredValue33 = recoveredValue56;
                  continue looprecoveredValue34;
               }
            }
         }
      }
   }

   private static int[] spr_u257B__u201C__uFEFF__u2014_(int[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
      int recoveredValue0 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(arg1), (int)(arg3));
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(arg2), (int)(arg4));
      int recoveredValue3 = recoveredValue2;
      switch (arg5) {
         case 1: {
         int recoveredValue4 = (int)(0);
         looprecoveredValue5: while (true) {
            if (0 != 0) {
               int recoveredValue6 = (int)(recoveredValue4);
               recoveredValue4 = recoveredValue6;
               continue looprecoveredValue5;
            } else {
               int recoveredValue7 = recoveredValue4;
               int recoveredValue8 = 0;
               int recoveredValue9 = 0;
               int recoveredValue10 = 0;
               int recoveredValue11 = (arg3 * arg4);
               int[] recoveredValue12 = com.spire.presentation.packages.sprsmfa.spr_u2516__u201D__uFEFF__u2014_((int)(recoveredValue11));
               int[] recoveredValue13 = recoveredValue12;
               int recoveredValue14 = 0;
               int recoveredValue15 = (int)(recoveredValue14);
               int recoveredValue16 = (int)(0);
               looprecoveredValue17: while (true) {
                  if (recoveredValue16 >= recoveredValue3) {
                     return (int[])(recoveredValue13);
                  } else {
                     int recoveredValue18 = 0;
                     int recoveredValue19 = (int)(recoveredValue18);
                     int recoveredValue20 = (int)(0);
                     looprecoveredValue21: while (true) {
                        if (recoveredValue20 >= recoveredValue1) {
                           int recoveredValue22 = recoveredValue15 + (1);
                           int recoveredValue23 = (int)(recoveredValue22);
                           int recoveredValue24 = (int)(recoveredValue22);
                           recoveredValue15 = recoveredValue23;
                           recoveredValue16 = recoveredValue24;
                           continue looprecoveredValue17;
                        } else {
                           int recoveredValue25 = (recoveredValue19 + recoveredValue7);
                           int recoveredValue26 = (recoveredValue15 + recoveredValue8);
                           int recoveredValue27 = (recoveredValue26 * arg1);
                           int recoveredValue28 = (recoveredValue25 + recoveredValue27);
                           int recoveredValue29 = arg0[recoveredValue28];
                           int recoveredValue30 = recoveredValue29;
                           int recoveredValue31 = (recoveredValue19 + recoveredValue9);
                           int recoveredValue32 = (recoveredValue15 + recoveredValue10);
                           int recoveredValue33 = (recoveredValue32 * arg3);
                           int recoveredValue34 = (recoveredValue31 + recoveredValue33);
                           int recoveredValue35 = recoveredValue19 + (1);
                           recoveredValue13[recoveredValue34] = recoveredValue30;
                           int recoveredValue36 = (int)(recoveredValue35);
                           int recoveredValue37 = (int)(recoveredValue35);
                           recoveredValue19 = recoveredValue36;
                           recoveredValue20 = recoveredValue37;
                           continue looprecoveredValue21;
                        }
                     }
                  }
               }
            }
         }
         }
         case 2: {
         int recoveredValue38 = (arg1 - recoveredValue1);
         int recoveredValue39 = recoveredValue38;
         int recoveredValue40 = 0;
         int recoveredValue41 = (arg3 - recoveredValue1);
         int recoveredValue42 = recoveredValue41;
         int recoveredValue43 = 0;
         int recoveredValue44 = (arg3 * arg4);
         int[] recoveredValue45 = com.spire.presentation.packages.sprsmfa.spr_u2516__u201D__uFEFF__u2014_((int)(recoveredValue44));
         int[] recoveredValue46 = recoveredValue45;
         int recoveredValue47 = 0;
         int recoveredValue48 = (int)(recoveredValue47);
         int recoveredValue49 = (int)(0);
         looprecoveredValue50: while (true) {
            if (recoveredValue49 >= recoveredValue3) {
               return (int[])(recoveredValue46);
            } else {
               int recoveredValue51 = 0;
               int recoveredValue52 = (int)(recoveredValue51);
               int recoveredValue53 = (int)(0);
               looprecoveredValue54: while (true) {
                  if (recoveredValue53 >= recoveredValue1) {
                     int recoveredValue55 = recoveredValue48 + (1);
                     int recoveredValue56 = (int)(recoveredValue55);
                     int recoveredValue57 = (int)(recoveredValue55);
                     recoveredValue48 = recoveredValue56;
                     recoveredValue49 = recoveredValue57;
                     continue looprecoveredValue50;
                  } else {
                     int recoveredValue58 = (recoveredValue52 + recoveredValue39);
                     int recoveredValue59 = (recoveredValue48 + recoveredValue40);
                     int recoveredValue60 = (recoveredValue59 * arg1);
                     int recoveredValue61 = (recoveredValue58 + recoveredValue60);
                     int recoveredValue62 = arg0[recoveredValue61];
                     int recoveredValue63 = recoveredValue62;
                     int recoveredValue64 = (recoveredValue52 + recoveredValue42);
                     int recoveredValue65 = (recoveredValue48 + recoveredValue43);
                     int recoveredValue66 = (recoveredValue65 * arg3);
                     int recoveredValue67 = (recoveredValue64 + recoveredValue66);
                     int recoveredValue68 = recoveredValue52 + (1);
                     recoveredValue46[recoveredValue67] = recoveredValue63;
                     int recoveredValue69 = (int)(recoveredValue68);
                     int recoveredValue70 = (int)(recoveredValue68);
                     recoveredValue52 = recoveredValue69;
                     recoveredValue53 = recoveredValue70;
                     continue looprecoveredValue54;
                  }
               }
            }
         }
         }
         case 3: {
         int recoveredValue71 = (arg1 - recoveredValue1);
         int recoveredValue72 = recoveredValue71;
         int recoveredValue73 = (arg2 - recoveredValue3);
         int recoveredValue74 = recoveredValue73;
         int recoveredValue75 = (arg3 - recoveredValue1);
         int recoveredValue76 = recoveredValue75;
         int recoveredValue77 = (arg4 - recoveredValue3);
         int recoveredValue78 = recoveredValue77;
         int recoveredValue79 = (arg3 * arg4);
         int[] recoveredValue80 = com.spire.presentation.packages.sprsmfa.spr_u2516__u201D__uFEFF__u2014_((int)(recoveredValue79));
         int[] recoveredValue81 = recoveredValue80;
         int recoveredValue82 = 0;
         int recoveredValue83 = (int)(recoveredValue82);
         int recoveredValue84 = (int)(0);
         looprecoveredValue85: while (true) {
            if (recoveredValue84 >= recoveredValue3) {
               return (int[])(recoveredValue81);
            } else {
               int recoveredValue86 = 0;
               int recoveredValue87 = (int)(recoveredValue86);
               int recoveredValue88 = (int)(0);
               looprecoveredValue89: while (true) {
                  if (recoveredValue88 >= recoveredValue1) {
                     int recoveredValue90 = recoveredValue83 + (1);
                     int recoveredValue91 = (int)(recoveredValue90);
                     int recoveredValue92 = (int)(recoveredValue90);
                     recoveredValue83 = recoveredValue91;
                     recoveredValue84 = recoveredValue92;
                     continue looprecoveredValue85;
                  } else {
                     int recoveredValue93 = (recoveredValue87 + recoveredValue72);
                     int recoveredValue94 = (recoveredValue83 + recoveredValue74);
                     int recoveredValue95 = (recoveredValue94 * arg1);
                     int recoveredValue96 = (recoveredValue93 + recoveredValue95);
                     int recoveredValue97 = arg0[recoveredValue96];
                     int recoveredValue98 = recoveredValue97;
                     int recoveredValue99 = (recoveredValue87 + recoveredValue76);
                     int recoveredValue100 = (recoveredValue83 + recoveredValue78);
                     int recoveredValue101 = (recoveredValue100 * arg3);
                     int recoveredValue102 = (recoveredValue99 + recoveredValue101);
                     int recoveredValue103 = recoveredValue87 + (1);
                     recoveredValue81[recoveredValue102] = recoveredValue98;
                     int recoveredValue104 = (int)(recoveredValue103);
                     int recoveredValue105 = (int)(recoveredValue103);
                     recoveredValue87 = recoveredValue104;
                     recoveredValue88 = recoveredValue105;
                     continue looprecoveredValue89;
                  }
               }
            }
         }
         }
         case 4: {
         int recoveredValue106 = 0;
         int recoveredValue107 = (arg2 - recoveredValue3);
         int recoveredValue108 = recoveredValue107;
         int recoveredValue109 = 0;
         int recoveredValue110 = (arg4 - recoveredValue3);
         int recoveredValue111 = recoveredValue110;
         int recoveredValue112 = (arg3 * arg4);
         int[] recoveredValue113 = com.spire.presentation.packages.sprsmfa.spr_u2516__u201D__uFEFF__u2014_((int)(recoveredValue112));
         int[] recoveredValue114 = recoveredValue113;
         int recoveredValue115 = 0;
         int recoveredValue116 = (int)(recoveredValue115);
         int recoveredValue117 = (int)(0);
         looprecoveredValue118: while (true) {
            if (recoveredValue117 >= recoveredValue3) {
               return (int[])(recoveredValue114);
            } else {
               int recoveredValue119 = 0;
               int recoveredValue120 = (int)(recoveredValue119);
               int recoveredValue121 = (int)(0);
               looprecoveredValue122: while (true) {
                  if (recoveredValue121 >= recoveredValue1) {
                     int recoveredValue123 = recoveredValue116 + (1);
                     int recoveredValue124 = (int)(recoveredValue123);
                     int recoveredValue125 = (int)(recoveredValue123);
                     recoveredValue116 = recoveredValue124;
                     recoveredValue117 = recoveredValue125;
                     continue looprecoveredValue118;
                  } else {
                     int recoveredValue126 = (recoveredValue120 + recoveredValue106);
                     int recoveredValue127 = (recoveredValue116 + recoveredValue108);
                     int recoveredValue128 = (recoveredValue127 * arg1);
                     int recoveredValue129 = (recoveredValue126 + recoveredValue128);
                     int recoveredValue130 = arg0[recoveredValue129];
                     int recoveredValue131 = recoveredValue130;
                     int recoveredValue132 = (recoveredValue120 + recoveredValue109);
                     int recoveredValue133 = (recoveredValue116 + recoveredValue111);
                     int recoveredValue134 = (recoveredValue133 * arg3);
                     int recoveredValue135 = (recoveredValue132 + recoveredValue134);
                     int recoveredValue136 = recoveredValue120 + (1);
                     recoveredValue114[recoveredValue135] = recoveredValue131;
                     int recoveredValue137 = (int)(recoveredValue136);
                     int recoveredValue138 = (int)(recoveredValue136);
                     recoveredValue120 = recoveredValue137;
                     recoveredValue121 = recoveredValue138;
                     continue looprecoveredValue122;
                  }
               }
            }
         }
         }
         case 5: {
         int recoveredValue139 = (arg1 - recoveredValue1);
         int recoveredValue140 = (recoveredValue139 / 2);
         int recoveredValue141 = recoveredValue140;
         int recoveredValue142 = (arg2 - recoveredValue3);
         int recoveredValue143 = (recoveredValue142 / 2);
         int recoveredValue144 = recoveredValue143;
         int recoveredValue145 = (arg3 - recoveredValue1);
         int recoveredValue146 = (recoveredValue145 / 2);
         int recoveredValue147 = recoveredValue146;
         int recoveredValue148 = (arg4 - recoveredValue3);
         int recoveredValue149 = (recoveredValue148 / 2);
         int recoveredValue150 = recoveredValue149;
         int recoveredValue151 = (arg3 * arg4);
         int[] recoveredValue152 = com.spire.presentation.packages.sprsmfa.spr_u2516__u201D__uFEFF__u2014_((int)(recoveredValue151));
         int[] recoveredValue153 = recoveredValue152;
         int recoveredValue154 = 0;
         int recoveredValue155 = (int)(recoveredValue154);
         int recoveredValue156 = (int)(0);
         looprecoveredValue157: while (true) {
            if (recoveredValue156 >= recoveredValue3) {
               return (int[])(recoveredValue153);
            } else {
               int recoveredValue158 = 0;
               int recoveredValue159 = (int)(recoveredValue158);
               int recoveredValue160 = (int)(0);
               looprecoveredValue161: while (true) {
                  if (recoveredValue160 >= recoveredValue1) {
                     int recoveredValue162 = recoveredValue155 + (1);
                     int recoveredValue163 = (int)(recoveredValue162);
                     int recoveredValue164 = (int)(recoveredValue162);
                     recoveredValue155 = recoveredValue163;
                     recoveredValue156 = recoveredValue164;
                     continue looprecoveredValue157;
                  } else {
                     int recoveredValue165 = (recoveredValue159 + recoveredValue141);
                     int recoveredValue166 = (recoveredValue155 + recoveredValue144);
                     int recoveredValue167 = (recoveredValue166 * arg1);
                     int recoveredValue168 = (recoveredValue165 + recoveredValue167);
                     int recoveredValue169 = arg0[recoveredValue168];
                     int recoveredValue170 = recoveredValue169;
                     int recoveredValue171 = (recoveredValue159 + recoveredValue147);
                     int recoveredValue172 = (recoveredValue155 + recoveredValue150);
                     int recoveredValue173 = (recoveredValue172 * arg3);
                     int recoveredValue174 = (recoveredValue171 + recoveredValue173);
                     int recoveredValue175 = recoveredValue159 + (1);
                     recoveredValue153[recoveredValue174] = recoveredValue170;
                     int recoveredValue176 = (int)(recoveredValue175);
                     int recoveredValue177 = (int)(recoveredValue175);
                     recoveredValue159 = recoveredValue176;
                     recoveredValue160 = recoveredValue177;
                     continue looprecoveredValue161;
                  }
               }
            }
         }
         }
         default: {
         com.spire.presentation.packages.sprawja recoveredValue183 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprvfo.spr_u2156__u201C_((java.lang.String)(("-W,[%W\u000bK/W"))))), (java.lang.String)((com.spire.presentation.packages.sprsfy.spr_u2156__u201C_((java.lang.String)(("!/\u0010g\u0007\"\u0006.\u000f\"U3\f7\u0010g\u001c4U)\u001a3U4\u00007\u0005(\u00073\u0010#["))))));
         throw recoveredValue183;
         }
      }
   }

   private static int[] spr_u257A__u201C__uFEFF__u2014_(int[] arg0, int arg1, int arg2, int arg3, int arg4) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprvfo.spr_u2156__u201C_((java.lang.String)(("/['W3A"))))));
         throw recoveredValue3;
      }
      int recoveredValue4 = arg0.length;
      int recoveredValue5 = (arg1 * arg2);
      if (!(recoveredValue4 == recoveredValue5)) {
         com.spire.presentation.packages.sprawja recoveredValue11 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprsfy.spr_u2156__u201C_((java.lang.String)(("7\u001c?\u0010+\u0006"))))), (java.lang.String)((com.spire.presentation.packages.sprvfo.spr_u2156__u201C_((java.lang.String)(("f7W\u007fB6J:^,\u00123W1U+Z\u007fA7]*^;\u0012=W\u007fW.G>^\u007fF0\u0012+Z:\u0012([;F7\u00187W6U7F"))))));
         throw recoveredValue11;
      }
      double recoveredValue12 = (double)(arg3);
      double recoveredValue13 = (double)(arg1);
      double recoveredValue14 = (recoveredValue12 / recoveredValue13);
      double recoveredValue15 = recoveredValue14;
      double recoveredValue16 = (double)(arg4);
      double recoveredValue17 = (double)(arg2);
      double recoveredValue18 = (recoveredValue16 / recoveredValue17);
      double recoveredValue19 = recoveredValue18;
      double recoveredValue20 = (1.0D / recoveredValue15);
      double recoveredValue21 = recoveredValue20;
      double recoveredValue22 = (1.0D / recoveredValue19);
      double recoveredValue23 = recoveredValue22;
      double[][] recoveredValue24 = new double[arg4][arg3];
      double[][] recoveredValue25 = recoveredValue24;
      double[][] recoveredValue26 = new double[arg4][arg3];
      double[][] recoveredValue27 = recoveredValue26;
      double[][] recoveredValue28 = new double[arg4][arg3];
      double[][] recoveredValue29 = recoveredValue28;
      double[][] recoveredValue30 = new double[arg4][arg3];
      double[][] recoveredValue31 = recoveredValue30;
      double[][] recoveredValue32 = new double[arg4][arg3];
      double[][] recoveredValue33 = recoveredValue32;
      int recoveredValue34 = 0;
      int recoveredValue35 = (int)(recoveredValue34);
      int recoveredValue36 = (int)(0);
      looprecoveredValue37: while (true) {
         if (recoveredValue36 >= arg3) {
            int recoveredValue38 = (arg4 * arg3);
            int[] recoveredValue39 = com.spire.presentation.packages.sprsmfa.spr_u2516__u201D__uFEFF__u2014_((int)(recoveredValue38));
            int[] recoveredValue40 = recoveredValue39;
            int recoveredValue41 = 0;
            int recoveredValue42 = (int)(recoveredValue41);
            int recoveredValue43 = (int)(0);
            looprecoveredValue44: while (true) {
               if (recoveredValue43 >= arg3) {
                  return (int[])(recoveredValue40);
               } else {
                  int recoveredValue45 = 0;
                  int recoveredValue46 = (int)(recoveredValue45);
                  int recoveredValue47 = (int)(0);
                  looprecoveredValue48: while (true) {
                     if (recoveredValue47 >= arg4) {
                        int recoveredValue49 = recoveredValue42 + (1);
                        int recoveredValue50 = (int)(recoveredValue49);
                        int recoveredValue51 = (int)(recoveredValue49);
                        recoveredValue42 = recoveredValue50;
                        recoveredValue43 = recoveredValue51;
                        continue looprecoveredValue44;
                     } else {
                        double[] recoveredValue52 = recoveredValue25[recoveredValue46];
                        double recoveredValue53 = recoveredValue52[recoveredValue42];
                        double[] recoveredValue54 = recoveredValue33[recoveredValue46];
                        double recoveredValue55 = recoveredValue54[recoveredValue42];
                        double recoveredValue56 = (recoveredValue53 / recoveredValue55);
                        double recoveredValue57 = (recoveredValue56 + 0.5D);
                        int recoveredValue58 = (int)(recoveredValue57);
                        int recoveredValue59 = recoveredValue58;
                        double[] recoveredValue60 = recoveredValue27[recoveredValue46];
                        double recoveredValue61 = recoveredValue60[recoveredValue42];
                        double[] recoveredValue62 = recoveredValue33[recoveredValue46];
                        double recoveredValue63 = recoveredValue62[recoveredValue42];
                        double recoveredValue64 = (recoveredValue61 / recoveredValue63);
                        double recoveredValue65 = (recoveredValue64 + 0.5D);
                        int recoveredValue66 = (int)(recoveredValue65);
                        int recoveredValue67 = recoveredValue66;
                        double[] recoveredValue68 = recoveredValue29[recoveredValue46];
                        double recoveredValue69 = recoveredValue68[recoveredValue42];
                        double[] recoveredValue70 = recoveredValue33[recoveredValue46];
                        double recoveredValue71 = recoveredValue70[recoveredValue42];
                        double recoveredValue72 = (recoveredValue69 / recoveredValue71);
                        double recoveredValue73 = (recoveredValue72 + 0.5D);
                        int recoveredValue74 = (int)(recoveredValue73);
                        int recoveredValue75 = recoveredValue74;
                        double[] recoveredValue76 = recoveredValue31[recoveredValue46];
                        double recoveredValue77 = recoveredValue76[recoveredValue42];
                        double[] recoveredValue78 = recoveredValue33[recoveredValue46];
                        double recoveredValue79 = recoveredValue78[recoveredValue42];
                        double recoveredValue80 = (recoveredValue77 / recoveredValue79);
                        double recoveredValue81 = (recoveredValue80 + 0.5D);
                        int recoveredValue82 = (int)(recoveredValue81);
                        int recoveredValue83 = recoveredValue82;
                        int recoveredValue88;
                        joinrecoveredValue84: {
                  if (recoveredValue82 <= 255) {
                           recoveredValue88 = (int)(recoveredValue83);
                           break joinrecoveredValue84;
                        } else {
                           int recoveredValue86 = 255;
                           recoveredValue88 = (int)(recoveredValue86);
                           break joinrecoveredValue84;
                        }
                        }
                        int recoveredValue93;
                        joinrecoveredValue89: {
                  if (recoveredValue88 >= 0) {
                           recoveredValue93 = (int)(recoveredValue88);
                           break joinrecoveredValue89;
                        } else {
                           int recoveredValue91 = 0;
                           recoveredValue93 = (int)(recoveredValue91);
                           break joinrecoveredValue89;
                        }
                        }
                        int recoveredValue98;
                        joinrecoveredValue94: {
                  if (recoveredValue59 <= 255) {
                           recoveredValue98 = (int)(recoveredValue59);
                           break joinrecoveredValue94;
                        } else {
                           int recoveredValue96 = 255;
                           recoveredValue98 = (int)(recoveredValue96);
                           break joinrecoveredValue94;
                        }
                        }
                        int recoveredValue103;
                        joinrecoveredValue99: {
                  if (recoveredValue67 <= 255) {
                           recoveredValue103 = (int)(recoveredValue67);
                           break joinrecoveredValue99;
                        } else {
                           int recoveredValue101 = 255;
                           recoveredValue103 = (int)(recoveredValue101);
                           break joinrecoveredValue99;
                        }
                        }
                        int recoveredValue108;
                        joinrecoveredValue104: {
                  if (recoveredValue75 <= 255) {
                           recoveredValue108 = (int)(recoveredValue75);
                           break joinrecoveredValue104;
                        } else {
                           int recoveredValue106 = 255;
                           recoveredValue108 = (int)(recoveredValue106);
                           break joinrecoveredValue104;
                        }
                        }
                        int recoveredValue113;
                        joinrecoveredValue109: {
                  if (recoveredValue98 >= 0) {
                           recoveredValue113 = (int)(recoveredValue98);
                           break joinrecoveredValue109;
                        } else {
                           int recoveredValue111 = 0;
                           recoveredValue113 = (int)(recoveredValue111);
                           break joinrecoveredValue109;
                        }
                        }
                        int recoveredValue118;
                        joinrecoveredValue114: {
                  if (recoveredValue103 >= 0) {
                           recoveredValue118 = (int)(recoveredValue103);
                           break joinrecoveredValue114;
                        } else {
                           int recoveredValue116 = 0;
                           recoveredValue118 = (int)(recoveredValue116);
                           break joinrecoveredValue114;
                        }
                        }
                        int recoveredValue123;
                        joinrecoveredValue119: {
                  if (recoveredValue108 >= 0) {
                           recoveredValue123 = (int)(recoveredValue108);
                           break joinrecoveredValue119;
                        } else {
                           int recoveredValue121 = 0;
                           recoveredValue123 = (int)(recoveredValue121);
                           break joinrecoveredValue119;
                        }
                        }
                        int recoveredValue124 = (recoveredValue46 * arg3);
                        int recoveredValue125 = (recoveredValue42 + recoveredValue124);
                        java.awt.Color recoveredValue126 = com.spire.presentation.packages.sprlufa.spr_u2579__u2527_((int)(recoveredValue93), (int)(recoveredValue113), (int)(recoveredValue118), (int)(recoveredValue123));
                        int recoveredValue127 = com.spire.presentation.packages.sprlufa.spr_u2593__u2019__uFEFF__u2014_((java.awt.Color)(recoveredValue126));
                        int recoveredValue128 = recoveredValue46 + (1);
                        recoveredValue40[recoveredValue125] = recoveredValue127;
                        int recoveredValue129 = (int)(recoveredValue128);
                        int recoveredValue130 = (int)(recoveredValue128);
                        recoveredValue46 = recoveredValue129;
                        recoveredValue47 = recoveredValue130;
                        continue looprecoveredValue48;
                     }
                  }
               }
            }
         } else {
            int recoveredValue131 = 0;
            int recoveredValue132 = (int)(recoveredValue131);
            int recoveredValue133 = (int)(0);
            looprecoveredValue134: while (true) {
               if (recoveredValue133 >= arg4) {
                  int recoveredValue135 = recoveredValue35 + (1);
                  int recoveredValue136 = (int)(recoveredValue135);
                  int recoveredValue137 = (int)(recoveredValue135);
                  recoveredValue35 = recoveredValue136;
                  recoveredValue36 = recoveredValue137;
                  continue looprecoveredValue37;
               } else {
                  double recoveredValue138 = (double)(recoveredValue35);
                  double recoveredValue139 = (recoveredValue138 + 0.5D);
                  double recoveredValue140 = (recoveredValue21 * recoveredValue139);
                  int recoveredValue141 = (int)(recoveredValue140);
                  int recoveredValue142 = recoveredValue141;
                  double recoveredValue143 = (double)(recoveredValue132);
                  double recoveredValue144 = (recoveredValue143 + 0.5D);
                  double recoveredValue145 = (recoveredValue23 * recoveredValue144);
                  int recoveredValue146 = (int)(recoveredValue145);
                  int recoveredValue147 = recoveredValue146;
                  int recoveredValue148 = -3;
                  int recoveredValue149 = (int)(recoveredValue148);
                  int recoveredValue150 = (int)(-3);
                  looprecoveredValue151: while (true) {
                     if (recoveredValue150 > 3) {
                        int recoveredValue152 = recoveredValue132 + (1);
                        int recoveredValue153 = (int)(recoveredValue152);
                        int recoveredValue154 = (int)(recoveredValue152);
                        recoveredValue132 = recoveredValue153;
                        recoveredValue133 = recoveredValue154;
                        continue looprecoveredValue134;
                     } else {
                        int recoveredValue155 = -3;
                        int recoveredValue156 = (int)(recoveredValue155);
                        int recoveredValue157 = (int)(-3);
                        looprecoveredValue158: while (true) {
                           if (recoveredValue157 > 3) {
                              int recoveredValue159 = recoveredValue149 + (1);
                              int recoveredValue160 = (int)(recoveredValue159);
                              int recoveredValue161 = (int)(recoveredValue159);
                              recoveredValue149 = recoveredValue160;
                              recoveredValue150 = recoveredValue161;
                              continue looprecoveredValue151;
                           } else {
                              int recoveredValue162 = (recoveredValue142 + recoveredValue149);
                              int recoveredValue163 = recoveredValue162;
                              int recoveredValue164 = (recoveredValue147 + recoveredValue156);
                              int recoveredValue165 = recoveredValue164;
                              joinrecoveredValue166: {
                        if (recoveredValue163 < 0) {
                                 
                                 break joinrecoveredValue166;
                              } else {
                                 if (recoveredValue163 >= arg1) {
                                    
                                    break joinrecoveredValue166;
                                 } else {
                                    if (recoveredValue165 < 0) {
                                       
                                       break joinrecoveredValue166;
                                    } else {
                                       if (recoveredValue165 < arg2) {
                                          double[][] recoveredValue170 = com.spire.presentation.packages.sprapfa.spr_u2031_;
                                          int recoveredValue171 = (recoveredValue149 + 3);
                                          double[] recoveredValue172 = recoveredValue170[recoveredValue171];
                                          int recoveredValue173 = (recoveredValue156 + 3);
                                          double recoveredValue174 = recoveredValue172[recoveredValue173];
                                          double recoveredValue175 = recoveredValue174;
                                          double[] recoveredValue176 = recoveredValue33[recoveredValue132];
                                          double recoveredValue177 = recoveredValue176[recoveredValue35];
                                          double recoveredValue178 = (recoveredValue177 + recoveredValue175);
                                          recoveredValue176[recoveredValue35] = recoveredValue178;
                                          int recoveredValue179 = (recoveredValue165 * arg1);
                                          int recoveredValue180 = (recoveredValue163 + recoveredValue179);
                                          int recoveredValue181 = arg0[recoveredValue180];
                                          int recoveredValue182 = recoveredValue181;
                                          int recoveredValue183 = (recoveredValue181 >> 24);
                                          int recoveredValue184 = recoveredValue183;
                                          int recoveredValue185 = (recoveredValue182 >> 16);
                                          int recoveredValue186 = (recoveredValue185 & 255);
                                          int recoveredValue187 = recoveredValue186;
                                          int recoveredValue188 = (recoveredValue182 >> 8);
                                          int recoveredValue189 = (recoveredValue188 & 255);
                                          int recoveredValue190 = recoveredValue189;
                                          int recoveredValue191 = (recoveredValue182 & 255);
                                          int recoveredValue192 = recoveredValue191;
                                          double[] recoveredValue193 = recoveredValue25[recoveredValue132];
                                          double recoveredValue194 = recoveredValue193[recoveredValue35];
                                          double recoveredValue195 = (double)(recoveredValue187);
                                          double recoveredValue196 = (recoveredValue175 * recoveredValue195);
                                          double recoveredValue197 = (recoveredValue194 + recoveredValue196);
                                          recoveredValue193[recoveredValue35] = recoveredValue197;
                                          double[] recoveredValue198 = recoveredValue27[recoveredValue132];
                                          double recoveredValue199 = recoveredValue198[recoveredValue35];
                                          double recoveredValue200 = (double)(recoveredValue190);
                                          double recoveredValue201 = (recoveredValue175 * recoveredValue200);
                                          double recoveredValue202 = (recoveredValue199 + recoveredValue201);
                                          recoveredValue198[recoveredValue35] = recoveredValue202;
                                          double[] recoveredValue203 = recoveredValue29[recoveredValue132];
                                          double recoveredValue204 = recoveredValue203[recoveredValue35];
                                          double recoveredValue205 = (double)(recoveredValue192);
                                          double recoveredValue206 = (recoveredValue175 * recoveredValue205);
                                          double recoveredValue207 = (recoveredValue204 + recoveredValue206);
                                          recoveredValue203[recoveredValue35] = recoveredValue207;
                                          double[] recoveredValue208 = recoveredValue31[recoveredValue132];
                                          double recoveredValue209 = recoveredValue208[recoveredValue35];
                                          double recoveredValue210 = (double)(recoveredValue184);
                                          double recoveredValue211 = (recoveredValue175 * recoveredValue210);
                                          double recoveredValue212 = (recoveredValue209 + recoveredValue211);
                                          recoveredValue208[recoveredValue35] = recoveredValue212;
                                          
                                          break joinrecoveredValue166;
                                       } else {
                                          
                                          break joinrecoveredValue166;
                                       }
                                    }
                                 }
                              }
                              }
                              int recoveredValue215 = recoveredValue156 + (1);
                              int recoveredValue216 = (int)(recoveredValue215);
                              int recoveredValue217 = (int)(recoveredValue215);
                              recoveredValue156 = recoveredValue216;
                              recoveredValue157 = recoveredValue217;
                              continue looprecoveredValue158;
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
