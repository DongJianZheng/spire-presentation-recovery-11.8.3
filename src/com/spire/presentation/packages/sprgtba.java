package com.spire.presentation.packages;


import com.spire.presentation.packages.sprciba;
import com.spire.presentation.packages.sprctba;
import com.spire.presentation.packages.sprdmba;
import com.spire.presentation.packages.sprdrja;
import com.spire.presentation.packages.sprfnba;
import com.spire.presentation.packages.sprfvja;
import com.spire.presentation.packages.sprgeja;
import com.spire.presentation.packages.sprhhp;
import com.spire.presentation.packages.spricja;
import com.spire.presentation.packages.sprilba;
import com.spire.presentation.packages.sprkcba;
import com.spire.presentation.packages.sprkqba;
import com.spire.presentation.packages.sprlmba;
import com.spire.presentation.packages.sprloba;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprpeja;
import com.spire.presentation.packages.sprpgja;
import com.spire.presentation.packages.sprphja;
import com.spire.presentation.packages.sprqrba;
import com.spire.presentation.packages.sprquba;
import com.spire.presentation.packages.sprrvja;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprtkba;
import com.spire.presentation.packages.sprtyo;
import com.spire.presentation.packages.sprvuba;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprvz;
import com.spire.presentation.packages.sprwjba;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprxaa;
import com.spire.presentation.packages.sprykba;
import com.spire.presentation.packages.sprysba;
import com.spire.presentation.packages.sprzdba;
public class sprgtba {
   public static void spr_u2553__u322B__u20E1_/* $VF was: spr╓㈫⃡ */(sprvz sprvz) {
      if (sprvz != null) {
         sprlmba sprlmba = ((sprqrba)sprvz.spr_u232C__u00A9_/* $VF was: spr⌬© */(0)).spr_u252C__u2103_/* $VF was: spr┬℃ */();
         sprdmba a = sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */();
         sprdmba sprdmbax = sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */();
         sprtyo[] asprtyo = spr_u2447__u2109_/* $VF was: spr⑇℉ */(sprvz);
         a.spr_u00AC_.clear();
         sprwvn sprwvn = new sprwvn();
         double d0 = -Double.MAX_VALUE;
         double d1 = Double.MAX_VALUE;

         int ax;
         label99:
         for (int l = ax = 0; l < asprtyo.length; l = ++ax) {
            sprqrba axx = (sprqrba)sprvz.spr_u232C__u00A9_/* $VF was: spr⌬© */(ax);
            sprtyo axxx;
            sprrvja sprrvja = (axxx = asprtyo[ax]).spr_u257C__u00AC_/* $VF was: spr╼¬ */().spr_u222D__u00AC_/* $VF was: spr∭¬ */();

            while (true) {
               sprrvja sprrvjax = sprrvja;

               while (true) {
                  if (!sprrvjax.hasNext()) {
                     continue label99;
                  }

                  String s = (String)sprrvja.next();
                  if (!sprwvn.contains(s)) {
                     a.spr_u00AC_.add(s);
                     sprwvn.add(s);
                  }

                  sprwvn axxxx;
                  Double[] adouble2 = new Double[(axxxx = (sprwvn)axxx.spr_u2447__u00A9_/* $VF was: spr⑇© */(s)).size()];
                  boolean flag = true;
                  Double[] adouble = adouble2;

                  int axxxxx;
                  for (int i1 = axxxxx = 0; i1 < adouble.length; i1 = axxxxx) {
                     int k1 = axxxxx;
                     Double d6 = (Double)axxxx.get(axxxxx);
                     axxxxx++;
                     adouble[k1] = d6;
                  }

                  Double[] adouble1;
                  if ((adouble1 = spr_u2520__u2103_/* $VF was: spr┠℃ */(adouble, axx)) != null) {
                     if (!axx.spr_u2545__u2109_/* $VF was: spr╅℉ */()) {
                        double axxxxxx = adouble1[1] - adouble1[3];
                        double axxxxxxx = adouble1[1] + axxxxxx * 1.5;
                        double d4 = adouble1[3] - axxxxxx * 1.5;

                        int axxxxxxxx;
                        for (int j1 = axxxxxxxx = 0; j1 < adouble.length; j1 = ++axxxxxxxx) {
                           double d5 = adouble[axxxxxxxx];
                           if (d0 < d5 && d5 <= axxxxxxx) {
                              d0 = d5;
                           }

                           if (d1 > d5 && d5 >= d4) {
                              d1 = d5;
                           }
                        }

                        d0 = d0 < adouble1[1] ? adouble1[1] : d0;
                        d1 = d1 > adouble1[3] ? adouble1[3] : d1;
                        break;
                     }

                     if (d0 < adouble1[0]) {
                        d0 = adouble1[0];
                     }

                     if (d1 > adouble1[4]) {
                        d1 = adouble1[4];
                     }
                     break;
                  }

                  sprrvjax = sprrvja;
               }
            }
         }

         if (sprdmbax.spr_u244A__u2026_/* $VF was: spr⑊… */()) {
            sprdmbax.spr_u2524__u2026_/* $VF was: spr┤… */(d0);
            sprdmbax.spr_u322D__u20DF__u2026_/* $VF was: spr㈭⃟… */(true);
         }

         if (sprdmbax.spr_u2510__u2026_/* $VF was: spr┐… */()) {
            sprdmbax.spr_u201C__u2018_/* $VF was: spr“‘ */(d1);
            sprdmbax.spr_u2529__u2026_/* $VF was: spr┩… */(true);
         }
      }
   }

   public static com.spire.presentation.packages.sprwvn spr_u215B__u2103_(com.spire.presentation.packages.sprxaa arg0, com.spire.presentation.packages.sprvz arg1, com.spire.presentation.packages.sprpeja arg2, float arg3) {
      if (!(arg1 != null)) {
         com.spire.presentation.packages.sprwvn recoveredValue1 = new com.spire.presentation.packages.sprwvn();
         return (com.spire.presentation.packages.sprwvn)(recoveredValue1);
      }
      com.spire.presentation.packages.sprwvn recoveredValue3 = new com.spire.presentation.packages.sprwvn();
      com.spire.presentation.packages.sprwvn recoveredValue4 = recoveredValue3;
      java.lang.Object recoveredValue5 = ((com.spire.presentation.packages.sprvz)(arg1)).spr_u232C__u00A9_((int)(0));
      com.spire.presentation.packages.sprqrba recoveredValue6 = (com.spire.presentation.packages.sprqrba)((java.lang.Object)(recoveredValue5));
      com.spire.presentation.packages.sprqrba recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprlmba recoveredValue8 = ((com.spire.presentation.packages.sprqrba)(recoveredValue6)).spr_u252C__u2103_();
      com.spire.presentation.packages.sprlmba recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprdmba recoveredValue10 = ((com.spire.presentation.packages.sprlmba)(recoveredValue8)).spr_u2247__u3004_();
      com.spire.presentation.packages.sprdmba recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprdmba recoveredValue12 = ((com.spire.presentation.packages.sprlmba)(recoveredValue8)).spr_u2156__u3004_();
      com.spire.presentation.packages.sprdmba recoveredValue13 = recoveredValue12;
      boolean recoveredValue14 = ((com.spire.presentation.packages.sprdmba)(recoveredValue12)).spr_u232E__u2018_();
      double recoveredValue21;
      joinrecoveredValue15: {
if ((recoveredValue14 ? 1 : 0) == 0) {
         double recoveredValue16 = ((com.spire.presentation.packages.sprdmba)(recoveredValue13)).spr_u2510__u00A9_();
         recoveredValue21 = (double)(recoveredValue16);
         break joinrecoveredValue15;
      } else {
         double recoveredValue18 = ((com.spire.presentation.packages.sprdmba)(recoveredValue13)).spr_u2510__u00A9_();
         double recoveredValue19 = ((com.spire.presentation.packages.sprdmba)(recoveredValue13)).spr_u2021__u3004_((double)(recoveredValue18));
         recoveredValue21 = (double)(recoveredValue19);
         break joinrecoveredValue15;
      }
      }
      java.lang.Double recoveredValue22 = java.lang.Double.valueOf((double)(recoveredValue21));
      java.lang.Double recoveredValue23 = recoveredValue22;
      boolean recoveredValue24 = ((com.spire.presentation.packages.sprdmba)(recoveredValue13)).spr_u232E__u2018_();
      double recoveredValue31;
      joinrecoveredValue25: {
if ((recoveredValue24 ? 1 : 0) == 0) {
         double recoveredValue26 = ((com.spire.presentation.packages.sprdmba)(recoveredValue13)).spr_u2551__u00A9_();
         recoveredValue31 = (double)(recoveredValue26);
         break joinrecoveredValue25;
      } else {
         double recoveredValue28 = ((com.spire.presentation.packages.sprdmba)(recoveredValue13)).spr_u2551__u00A9_();
         double recoveredValue29 = ((com.spire.presentation.packages.sprdmba)(recoveredValue13)).spr_u2021__u3004_((double)(recoveredValue28));
         recoveredValue31 = (double)(recoveredValue29);
         break joinrecoveredValue25;
      }
      }
      java.lang.Double recoveredValue32 = java.lang.Double.valueOf((double)(recoveredValue31));
      java.lang.Double recoveredValue33 = recoveredValue32;
      com.spire.presentation.packages.sprwvn recoveredValue34 = ((com.spire.presentation.packages.sprdmba)(recoveredValue11)).spr_u00AC_;
      int recoveredValue35 = ((com.spire.presentation.packages.sprwvn)(recoveredValue34)).size();
      int recoveredValue36 = recoveredValue35;
      int recoveredValue37 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u222B__u00AC_();
      int recoveredValue38 = (recoveredValue37 / recoveredValue36);
      float recoveredValue39 = (float)(recoveredValue38);
      int recoveredValue40 = ((com.spire.presentation.packages.sprlmba)(recoveredValue9)).spr_u232E__u00B6_();
      float recoveredValue41 = (float)(recoveredValue40);
      int recoveredValue42 = ((com.spire.presentation.packages.sprlmba)(recoveredValue9)).spr_u232E__u00B6_();
      float recoveredValue43 = (float)(recoveredValue42);
      float recoveredValue44 = (100.0F + recoveredValue43);
      float recoveredValue45 = (recoveredValue41 / recoveredValue44);
      float recoveredValue46 = (recoveredValue39 * recoveredValue45);
      float recoveredValue47 = recoveredValue46;
      int recoveredValue48 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u222B__u00AC_();
      int recoveredValue49 = (recoveredValue48 / recoveredValue36);
      float recoveredValue50 = (float)(recoveredValue49);
      float recoveredValue51 = (recoveredValue50 - recoveredValue47);
      float recoveredValue52 = recoveredValue51;
      int recoveredValue53 = ((com.spire.presentation.packages.sprvz)(arg1)).size();
      float recoveredValue54 = (float)(recoveredValue53);
      float recoveredValue55 = (recoveredValue51 / recoveredValue54);
      float recoveredValue56 = (recoveredValue55 * 0.10000000149011612F);
      float recoveredValue57 = recoveredValue56;
      int recoveredValue58 = ((com.spire.presentation.packages.sprvz)(arg1)).size();
      int recoveredValue59 = (recoveredValue58 - 1);
      float recoveredValue60 = (float)(recoveredValue59);
      float recoveredValue61 = (recoveredValue57 * recoveredValue60);
      float recoveredValue62 = (recoveredValue52 - recoveredValue61);
      int recoveredValue63 = ((com.spire.presentation.packages.sprvz)(arg1)).size();
      float recoveredValue64 = (float)(recoveredValue63);
      float recoveredValue65 = (recoveredValue62 / recoveredValue64);
      float recoveredValue66 = recoveredValue65;
      com.spire.presentation.packages.sprtyo[] recoveredValue67 = com.spire.presentation.packages.sprgtba.spr_u2447__u2109_((com.spire.presentation.packages.sprvz)(arg1));
      com.spire.presentation.packages.sprtyo[] recoveredValue68 = recoveredValue67;
      int recoveredValue69 = 0;
      com.spire.presentation.packages.sprqrba recoveredValue70 = (com.spire.presentation.packages.sprqrba)(recoveredValue7);
      int recoveredValue71 = (int)(recoveredValue69);
      int recoveredValue72 = (int)(0);
      looprecoveredValue73: while (true) {
         int recoveredValue74 = recoveredValue68.length;
         if (recoveredValue72 >= recoveredValue74) {
            return (com.spire.presentation.packages.sprwvn)(recoveredValue4);
         } else {
            java.lang.Object recoveredValue75 = ((com.spire.presentation.packages.sprvz)(arg1)).spr_u232C__u00A9_((int)(recoveredValue71));
            com.spire.presentation.packages.sprqrba recoveredValue76 = (com.spire.presentation.packages.sprqrba)((java.lang.Object)(recoveredValue75));
            com.spire.presentation.packages.sprqrba recoveredValue77 = recoveredValue76;
            com.spire.presentation.packages.sprtyo recoveredValue78 = recoveredValue68[recoveredValue71];
            com.spire.presentation.packages.sprtyo recoveredValue79 = recoveredValue78;
            int recoveredValue80 = -1;
            int recoveredValue81 = ((com.spire.presentation.packages.sprtyo)(recoveredValue79)).size();
            com.spire.presentation.packages.sprsuja[] recoveredValue82 = new com.spire.presentation.packages.sprsuja[recoveredValue81];
            com.spire.presentation.packages.sprsuja[] recoveredValue83 = recoveredValue82;
            int recoveredValue84 = 0;
            com.spire.presentation.packages.spriaka recoveredValue85 = ((com.spire.presentation.packages.sprtyo)(recoveredValue79)).spr_u257C__u00AC_();
            com.spire.presentation.packages.sprrvja recoveredValue86 = ((com.spire.presentation.packages.spriaka)(recoveredValue85)).spr_u222D__u00AC_();
            com.spire.presentation.packages.sprrvja recoveredValue87 = recoveredValue86;
            int recoveredValue88 = (int)(recoveredValue80);
            int recoveredValue89 = (int)(recoveredValue84);
            looprecoveredValue90: while (true) {
               boolean recoveredValue91 = ((com.spire.presentation.packages.sprrvja)(recoveredValue87)).hasNext();
               if ((recoveredValue91 ? 1 : 0) == 0) {
                  boolean recoveredValue92 = ((com.spire.presentation.packages.sprqrba)(recoveredValue77)).spr_u2524__u2109_();
                  if ((recoveredValue92 ? 1 : 0) == 0) {
                     int recoveredValue93 = recoveredValue71 + (1);
                     com.spire.presentation.packages.sprqrba recoveredValue94 = (com.spire.presentation.packages.sprqrba)(recoveredValue77);
                     int recoveredValue95 = (int)(recoveredValue93);
                     int recoveredValue96 = (int)(recoveredValue93);
                     recoveredValue70 = recoveredValue94;
                     recoveredValue71 = recoveredValue95;
                     recoveredValue72 = recoveredValue96;
                     continue looprecoveredValue73;
                  } else {
                     com.spire.presentation.packages.sprsuja[] recoveredValue97 = new com.spire.presentation.packages.sprsuja[recoveredValue89];
                     com.spire.presentation.packages.sprsuja[] recoveredValue98 = recoveredValue97;
                     int recoveredValue99 = 0;
                     int recoveredValue100 = 0;
                     int recoveredValue101 = (int)(recoveredValue99);
                     int recoveredValue102 = (int)(recoveredValue100);
                     int recoveredValue103 = (int)(0);
                     looprecoveredValue104: while (true) {
                        int recoveredValue105 = recoveredValue83.length;
                        if (recoveredValue103 >= recoveredValue105) {
                           com.spire.presentation.packages.sprwoba recoveredValue106 = ((com.spire.presentation.packages.sprqrba)(recoveredValue77)).spr_u251C__u2103_();
                           boolean recoveredValue107 = ((com.spire.presentation.packages.sprwoba)(recoveredValue106)).spr_u2518__u3004_();
                           com.spire.presentation.packages.sprmqja recoveredValue117;
                           joinrecoveredValue108: {
                     if ((recoveredValue107 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sprwoba recoveredValue109 = ((com.spire.presentation.packages.sprqrba)(recoveredValue77)).spr_u251C__u2103_();
                              com.spire.presentation.packages.sprmqja recoveredValue110 = ((com.spire.presentation.packages.sprwoba)(recoveredValue109)).spr_u203C__u2026_();
                              com.spire.presentation.packages.sprmqja recoveredValue111 = recoveredValue110;
                              recoveredValue117 = (com.spire.presentation.packages.sprmqja)(recoveredValue111);
                              break joinrecoveredValue108;
                           } else {
                              com.spire.presentation.packages.sprwoba recoveredValue113 = ((com.spire.presentation.packages.sprqrba)(recoveredValue77)).spr_u251C__u2103_();
                              com.spire.presentation.packages.sprmqja recoveredValue114 = ((com.spire.presentation.packages.sprwoba)(recoveredValue113)).spr_u253B__u2026_();
                              com.spire.presentation.packages.sprmqja recoveredValue115 = recoveredValue114;
                              recoveredValue117 = (com.spire.presentation.packages.sprmqja)(recoveredValue115);
                              break joinrecoveredValue108;
                           }
                           }
                           com.spire.presentation.packages.sprsnba recoveredValue118 = ((com.spire.presentation.packages.sprqrba)(recoveredValue77)).spr_u2510__u2103_();
                           boolean recoveredValue119 = ((com.spire.presentation.packages.sprsnba)(recoveredValue118)).spr_u2579__u00B6_();
                           com.spire.presentation.packages.sprfvja recoveredValue161;
                           joinrecoveredValue120: {
                     if ((recoveredValue119 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sprfvja recoveredValue126 = new com.spire.presentation.packages.sprfvja((com.spire.presentation.packages.sprmqja)((((com.spire.presentation.packages.sprsnba)((((com.spire.presentation.packages.sprqrba)(recoveredValue77)).spr_u2510__u2103_()))).spr_u224C__u00B6_())), (float)((((com.spire.presentation.packages.sprsnba)((((com.spire.presentation.packages.sprqrba)(recoveredValue77)).spr_u2510__u2103_()))).spr_u222B__u00AC_())));
                              com.spire.presentation.packages.sprfvja recoveredValue127 = recoveredValue126;
                              recoveredValue161 = (com.spire.presentation.packages.sprfvja)(recoveredValue127);
                              break joinrecoveredValue120;
                           } else {
                              int recoveredValue129 = ((com.spire.presentation.packages.sprmqja)(recoveredValue117)).spr_u201D__u233E__uFEFF__u2014_();
                              int recoveredValue130 = (recoveredValue129 - 50);
                              int recoveredValue136;
                              joinrecoveredValue131: {
                        if (recoveredValue130 >= 0) {
                                 int recoveredValue132 = ((com.spire.presentation.packages.sprmqja)(recoveredValue117)).spr_u201D__u233E__uFEFF__u2014_();
                                 int recoveredValue133 = (recoveredValue132 - 50);
                                 recoveredValue136 = (int)(recoveredValue133);
                                 break joinrecoveredValue131;
                              } else {
                                 recoveredValue136 = (int)(0);
                                 break joinrecoveredValue131;
                              }
                              }
                              int recoveredValue137 = ((com.spire.presentation.packages.sprmqja)(recoveredValue117)).spr_u2156__u233C__uFEFF__u2014_();
                              int recoveredValue138 = (recoveredValue137 - 50);
                              int recoveredValue144;
                              joinrecoveredValue139: {
                        if (recoveredValue138 >= 0) {
                                 int recoveredValue140 = ((com.spire.presentation.packages.sprmqja)(recoveredValue117)).spr_u2156__u233C__uFEFF__u2014_();
                                 int recoveredValue141 = (recoveredValue140 - 50);
                                 recoveredValue144 = (int)(recoveredValue141);
                                 break joinrecoveredValue139;
                              } else {
                                 recoveredValue144 = (int)(0);
                                 break joinrecoveredValue139;
                              }
                              }
                              int recoveredValue145 = ((com.spire.presentation.packages.sprmqja)(recoveredValue117)).spr_u2018__u233E__uFEFF__u2014_();
                              int recoveredValue146 = (recoveredValue145 - 50);
                              int recoveredValue152;
                              joinrecoveredValue147: {
                        if (recoveredValue146 >= 0) {
                                 int recoveredValue148 = ((com.spire.presentation.packages.sprmqja)(recoveredValue117)).spr_u2018__u233E__uFEFF__u2014_();
                                 int recoveredValue149 = (recoveredValue148 - 50);
                                 recoveredValue152 = (int)(recoveredValue149);
                                 break joinrecoveredValue147;
                              } else {
                                 recoveredValue152 = (int)(0);
                                 break joinrecoveredValue147;
                              }
                              }
                              com.spire.presentation.packages.sprmqja recoveredValue153 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(255), (int)(recoveredValue136), (int)(recoveredValue144), (int)(recoveredValue152));
                              com.spire.presentation.packages.sprmqja recoveredValue154 = recoveredValue153;
                              com.spire.presentation.packages.sprfvja recoveredValue158 = new com.spire.presentation.packages.sprfvja((com.spire.presentation.packages.sprmqja)(recoveredValue154), (float)((((com.spire.presentation.packages.sprsnba)((((com.spire.presentation.packages.sprqrba)(recoveredValue77)).spr_u2510__u2103_()))).spr_u222B__u00AC_())));
                              com.spire.presentation.packages.sprfvja recoveredValue159 = recoveredValue158;
                              recoveredValue161 = (com.spire.presentation.packages.sprfvja)(recoveredValue159);
                              break joinrecoveredValue120;
                           }
                           }
                           com.spire.presentation.packages.sprdrja recoveredValue163 = new com.spire.presentation.packages.sprdrja();
                           com.spire.presentation.packages.sprdrja recoveredValue164 = recoveredValue163;
                           ((com.spire.presentation.packages.sprdrja)(recoveredValue164)).spr_u257D__u2519_((com.spire.presentation.packages.sprsuja[])(recoveredValue98));
                           ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue161), (com.spire.presentation.packages.sprdrja)(recoveredValue164));
                           int recoveredValue165 = recoveredValue71 + (1);
                           com.spire.presentation.packages.sprqrba recoveredValue166 = (com.spire.presentation.packages.sprqrba)(recoveredValue77);
                           int recoveredValue167 = (int)(recoveredValue165);
                           int recoveredValue168 = (int)(recoveredValue165);
                           recoveredValue70 = recoveredValue166;
                           recoveredValue71 = recoveredValue167;
                           recoveredValue72 = recoveredValue168;
                           continue looprecoveredValue73;
                        } else {
                           com.spire.presentation.packages.sprsuja recoveredValue169 = recoveredValue83[recoveredValue102];
                           com.spire.presentation.packages.sprsuja recoveredValue170 = recoveredValue169;
                           boolean recoveredValue171 = ((com.spire.presentation.packages.sprsuja)(recoveredValue169)).spr_u250A__u2013_();
                           int recoveredValue176;
                           joinrecoveredValue172: {
                     if ((recoveredValue171 ? 1 : 0) != 0) {
                              recoveredValue176 = (int)(recoveredValue101);
                              break joinrecoveredValue172;
                           } else {
                              int recoveredValue174 = recoveredValue101 + (1);
                              ((java.lang.Object[])(recoveredValue98))[recoveredValue101] = recoveredValue170;
                              recoveredValue176 = (int)(recoveredValue174);
                              break joinrecoveredValue172;
                           }
                           }
                           int recoveredValue177 = recoveredValue102 + (1);
                           int recoveredValue178 = (int)(recoveredValue176);
                           int recoveredValue179 = (int)(recoveredValue177);
                           int recoveredValue180 = (int)(recoveredValue177);
                           recoveredValue101 = recoveredValue178;
                           recoveredValue102 = recoveredValue179;
                           recoveredValue103 = recoveredValue180;
                           continue looprecoveredValue104;
                        }
                     }
                  }
               } else {
                  int recoveredValue181 = recoveredValue88 + (1);
                  java.lang.Object recoveredValue182 = ((com.spire.presentation.packages.sprrvja)(recoveredValue87)).next();
                  java.lang.String recoveredValue183 = (java.lang.String)((java.lang.Object)(recoveredValue182));
                  java.lang.String recoveredValue184 = recoveredValue183;
                  java.lang.Object recoveredValue185 = ((com.spire.presentation.packages.sprtyo)(recoveredValue79)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue184));
                  com.spire.presentation.packages.sprwvn recoveredValue186 = (com.spire.presentation.packages.sprwvn)((java.lang.Object)(recoveredValue185));
                  com.spire.presentation.packages.sprwvn recoveredValue187 = recoveredValue186;
                  int recoveredValue188 = ((com.spire.presentation.packages.sprwvn)(recoveredValue186)).size();
                  java.lang.Double[] recoveredValue189 = new java.lang.Double[recoveredValue188];
                  java.lang.Double[] recoveredValue190 = recoveredValue189;
                  int recoveredValue191 = 0;
                  int recoveredValue192 = (int)(recoveredValue191);
                  int recoveredValue193 = (int)(0);
                  looprecoveredValue194: while (true) {
                     int recoveredValue195 = recoveredValue190.length;
                     if (recoveredValue193 >= recoveredValue195) {
                        java.lang.Double[] recoveredValue196 = com.spire.presentation.packages.sprgtba.spr_u2520__u2103_((java.lang.Double[])(recoveredValue190), (com.spire.presentation.packages.sprqrba)(recoveredValue77));
                        java.lang.Double[] recoveredValue197 = recoveredValue196;
                        int recoveredValue198 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2546__uFEFF__u2014_();
                        float recoveredValue199 = (float)(recoveredValue198);
                        float recoveredValue200 = (recoveredValue52 + recoveredValue47);
                        float recoveredValue201 = (float)(recoveredValue181);
                        float recoveredValue202 = (recoveredValue200 * recoveredValue201);
                        float recoveredValue203 = (recoveredValue199 + recoveredValue202);
                        float recoveredValue204 = (recoveredValue47 / 2.0F);
                        float recoveredValue205 = (recoveredValue203 + recoveredValue204);
                        float recoveredValue206 = (recoveredValue66 + recoveredValue57);
                        float recoveredValue207 = (float)(recoveredValue71);
                        float recoveredValue208 = (recoveredValue206 * recoveredValue207);
                        float recoveredValue209 = (recoveredValue205 + recoveredValue208);
                        float recoveredValue210 = recoveredValue209;
                        com.spire.presentation.packages.sprrja recoveredValue211 = ((com.spire.presentation.packages.sprqrba)(recoveredValue77)).spr_u2593__u00A7_();
                        int recoveredValue212 = ((com.spire.presentation.packages.sprrja)(recoveredValue211)).spr_u2593__u00AC_();
                        com.spire.presentation.packages.sprwka[] recoveredValue213 = ((com.spire.presentation.packages.sprqrba)(recoveredValue77)).spr_u2522__u00B6_();
                        int recoveredValue214 = recoveredValue213.length;
                        int recoveredValue215 = (recoveredValue212 + recoveredValue214);
                        java.lang.Object[] recoveredValue216 = new java.lang.Object[recoveredValue215];
                        java.lang.Object[] recoveredValue217 = recoveredValue216;
                        double recoveredValue218 = ((java.lang.Double)(recoveredValue23)).doubleValue();
                        double recoveredValue219 = ((java.lang.Double)(recoveredValue33)).doubleValue();
                        com.spire.presentation.packages.sprsuja recoveredValue220 = com.spire.presentation.packages.sprgtba.spr_u250C__u2103_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprqrba)(recoveredValue77), (float)(arg3), (float)(recoveredValue210), (float)(recoveredValue66), (com.spire.presentation.packages.sprpeja)(arg2), (double)(recoveredValue218), (double)(recoveredValue219), (java.lang.Double[])(recoveredValue197), (java.lang.Double[])(recoveredValue190), (java.lang.Object[])(recoveredValue217), (java.lang.String)(recoveredValue184));
                        com.spire.presentation.packages.sprsuja recoveredValue221 = recoveredValue220;
                        boolean recoveredValue222 = ((com.spire.presentation.packages.sprwvn)(recoveredValue4)).add((java.lang.Object)(recoveredValue217));
                        ((java.lang.Object[])(recoveredValue83))[recoveredValue181] = recoveredValue221;
                        boolean recoveredValue223 = ((com.spire.presentation.packages.sprsuja)(recoveredValue220)).spr_u250A__u2013_();
                        if ((recoveredValue223 ? 1 : 0) != 0) {
                           int recoveredValue224 = (int)(recoveredValue181);
                           int recoveredValue225 = (int)(recoveredValue89);
                           recoveredValue88 = recoveredValue224;
                           recoveredValue89 = recoveredValue225;
                           continue looprecoveredValue90;
                        } else {
                           int recoveredValue226 = recoveredValue89 + (1);
                           int recoveredValue227 = (int)(recoveredValue181);
                           int recoveredValue228 = (int)(recoveredValue226);
                           recoveredValue88 = recoveredValue227;
                           recoveredValue89 = recoveredValue228;
                           continue looprecoveredValue90;
                        }
                     } else {
                        java.lang.Object recoveredValue229 = ((com.spire.presentation.packages.sprwvn)(recoveredValue187)).get((int)(recoveredValue192));
                        java.lang.Double recoveredValue230 = (java.lang.Double)((java.lang.Object)(recoveredValue229));
                        int recoveredValue231 = recoveredValue192 + (1);
                        ((java.lang.Object[])(recoveredValue190))[recoveredValue192] = recoveredValue230;
                        int recoveredValue232 = (int)(recoveredValue231);
                        int recoveredValue233 = (int)(recoveredValue231);
                        recoveredValue192 = recoveredValue232;
                        recoveredValue193 = recoveredValue233;
                        continue looprecoveredValue194;
                     }
                  }
               }
            }
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void spr_u2542__u2103_(com.spire.presentation.packages.sprxaa arg0, com.spire.presentation.packages.sprlmba arg1, com.spire.presentation.packages.sprpeja arg2, com.spire.presentation.packages.sprwvn arg3) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprwvn)(arg3)).size();
         if (recoveredValue2 >= recoveredValue4) {
            return;
         } else {
            java.lang.Object recoveredValue5 = ((com.spire.presentation.packages.sprwvn)(arg3)).get((int)(recoveredValue1));
            java.lang.Object[] recoveredValue6 = (java.lang.Object[])((java.lang.Object)(recoveredValue5));
            java.lang.Object[] recoveredValue7 = (java.lang.Object[])((java.lang.Object)(recoveredValue6));
            java.lang.Object[] recoveredValue8 = recoveredValue7;
            int recoveredValue9 = 0;
            int recoveredValue10 = (int)(recoveredValue9);
            int recoveredValue11 = (int)(0);
            looprecoveredValue12: while (true) {
               int recoveredValue13 = recoveredValue8.length;
               if (recoveredValue11 >= recoveredValue13) {
                  int recoveredValue14 = recoveredValue1 + (1);
                  int recoveredValue15 = (int)(recoveredValue14);
                  int recoveredValue16 = (int)(recoveredValue14);
                  recoveredValue1 = recoveredValue15;
                  recoveredValue2 = recoveredValue16;
                  continue looprecoveredValue3;
               } else {
                  java.lang.Object recoveredValue17 = recoveredValue8[recoveredValue10];
                  if (recoveredValue17 != null) {
                     java.lang.Object recoveredValue18 = recoveredValue8[recoveredValue10];
                     java.lang.Object[] recoveredValue19 = (java.lang.Object[])((java.lang.Object)(recoveredValue18));
                     java.lang.Object[] recoveredValue20 = (java.lang.Object[])((java.lang.Object)(recoveredValue19));
                     java.lang.Object[] recoveredValue21 = recoveredValue20;
                     java.lang.Object recoveredValue22 = recoveredValue20[0];
                     java.lang.Double recoveredValue23 = (java.lang.Double)((java.lang.Object)(recoveredValue22));
                     java.lang.Double recoveredValue24 = recoveredValue23;
                     java.lang.Object recoveredValue25 = recoveredValue21[1];
                     com.spire.presentation.packages.sprsuja recoveredValue26 = (com.spire.presentation.packages.sprsuja)((java.lang.Object)(recoveredValue25));
                     com.spire.presentation.packages.sprsuja recoveredValue27 = recoveredValue26;
                     java.lang.Object recoveredValue28 = recoveredValue21[2];
                     com.spire.presentation.packages.sprsuja recoveredValue29 = (com.spire.presentation.packages.sprsuja)((java.lang.Object)(recoveredValue28));
                     com.spire.presentation.packages.sprsuja recoveredValue30 = recoveredValue29;
                     java.lang.Object recoveredValue31 = recoveredValue21[3];
                     com.spire.presentation.packages.sprqrba recoveredValue32 = (com.spire.presentation.packages.sprqrba)((java.lang.Object)(recoveredValue31));
                     com.spire.presentation.packages.sprqrba recoveredValue33 = recoveredValue32;
                     java.lang.Object recoveredValue34 = recoveredValue21[4];
                     java.lang.String recoveredValue35 = (java.lang.String)((java.lang.Object)(recoveredValue34));
                     java.lang.String recoveredValue36 = recoveredValue35;
                     java.lang.Object recoveredValue37 = null;
                     com.spire.presentation.packages.sprrja recoveredValue38 = ((com.spire.presentation.packages.sprqrba)(recoveredValue33)).spr_u2593__u00A7_();
                     int recoveredValue39 = ((com.spire.presentation.packages.sprrja)(recoveredValue38)).spr_u2593__u00AC_();
                     com.spire.presentation.packages.sprloba recoveredValue53;
                     com.spire.presentation.packages.sprloba recoveredValue54;
                     joinrecoveredValue40: {
               if (recoveredValue10 < recoveredValue39) {
                        com.spire.presentation.packages.sprvuba recoveredValue41 = ((com.spire.presentation.packages.sprqrba)(recoveredValue33)).spr_u2550__u2109_();
                        com.spire.presentation.packages.sprloba recoveredValue42 = ((com.spire.presentation.packages.sprvuba)(recoveredValue41)).spr_u258A__u2109_((int)(recoveredValue10));
                        com.spire.presentation.packages.sprloba recoveredValue43 = recoveredValue42;
                        recoveredValue53 = (com.spire.presentation.packages.sprloba)(recoveredValue43);
               recoveredValue54 = (com.spire.presentation.packages.sprloba)(recoveredValue42);
                        break joinrecoveredValue40;
                     } else {
                        com.spire.presentation.packages.sprwka[] recoveredValue45 = ((com.spire.presentation.packages.sprqrba)(recoveredValue33)).spr_u2522__u00B6_();
                        com.spire.presentation.packages.sprrja recoveredValue46 = ((com.spire.presentation.packages.sprqrba)(recoveredValue33)).spr_u2593__u00A7_();
                        int recoveredValue47 = ((com.spire.presentation.packages.sprrja)(recoveredValue46)).spr_u2593__u00AC_();
                        int recoveredValue48 = (recoveredValue10 - recoveredValue47);
                        com.spire.presentation.packages.sprwka recoveredValue49 = recoveredValue45[recoveredValue48];
                        com.spire.presentation.packages.sprloba recoveredValue50 = (com.spire.presentation.packages.sprloba)((java.lang.Object)(recoveredValue49));
                        com.spire.presentation.packages.sprloba recoveredValue51 = recoveredValue50;
                        recoveredValue53 = (com.spire.presentation.packages.sprloba)(recoveredValue51);
               recoveredValue54 = (com.spire.presentation.packages.sprloba)(recoveredValue50);
                        break joinrecoveredValue40;
                     }
                     }
                     if (recoveredValue54 != null) {
                        com.spire.presentation.packages.sprctba recoveredValue55 = ((com.spire.presentation.packages.sprloba)(recoveredValue53)).spr_u251E__u2109_();
                        com.spire.presentation.packages.sprctba recoveredValue56 = recoveredValue55;
                        java.lang.String recoveredValue57 = ((com.spire.presentation.packages.sprctba)(recoveredValue55)).spr_u2440__u00AC_();
                        java.lang.String recoveredValue58 = recoveredValue57;
                        boolean recoveredValue59 = ((com.spire.presentation.packages.sprctba)(recoveredValue55)).spr_u257C__u00B6_();
                        boolean recoveredValue60 = recoveredValue59;
                        boolean recoveredValue61 = ((com.spire.presentation.packages.sprctba)(recoveredValue55)).spr_u2158__u00A7_();
                        boolean recoveredValue62 = recoveredValue61;
                        java.lang.String recoveredValue63 = com.spire.presentation.packages.sprilba.spr_u224B__u2102_((java.lang.Object)(recoveredValue24), (java.lang.String)(recoveredValue58), (boolean)(recoveredValue60));
                        java.lang.String recoveredValue64 = recoveredValue63;
                        java.lang.String recoveredValue72;
                        joinrecoveredValue65: {
                  if ((recoveredValue62 ? 1 : 0) == 0) {
                           recoveredValue72 = (java.lang.String)(recoveredValue64);
                           break joinrecoveredValue65;
                        } else {
                           java.lang.String recoveredValue67 = ((com.spire.presentation.packages.sprloba)(recoveredValue53)).spr_u2579__u2026_();
                           boolean recoveredValue68 = ((com.spire.presentation.packages.sprloba)(recoveredValue53)).spr_u2447__u2026_();
                           java.lang.String recoveredValue69 = com.spire.presentation.packages.sprilba.spr_u224B__u2102_((java.lang.Object)(recoveredValue24), (java.lang.String)(recoveredValue67), (boolean)(recoveredValue68));
                           java.lang.String recoveredValue70 = recoveredValue69;
                           recoveredValue72 = (java.lang.String)(recoveredValue70);
                           break joinrecoveredValue65;
                        }
                        }
                        com.spire.presentation.packages.sprkcba recoveredValue73 = ((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2528__u2026_();
                        java.lang.String recoveredValue74 = com.spire.presentation.packages.sprilba.spr_u2507__u2102_((com.spire.presentation.packages.sprkcba)(recoveredValue73));
                        java.lang.String recoveredValue75 = recoveredValue74;
                        java.lang.String recoveredValue76 = "";
                        java.lang.String recoveredValue77 = recoveredValue76;
                        boolean recoveredValue78 = ((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2582__u2026_();
                        java.lang.String recoveredValue89;
                        joinrecoveredValue79: {
                  if ((recoveredValue78 ? 1 : 0) == 0) {
                           recoveredValue89 = (java.lang.String)(recoveredValue77);
                           break joinrecoveredValue79;
                        } else {
                           java.lang.StringBuilder recoveredValue82 = new java.lang.StringBuilder();
                           java.lang.StringBuilder recoveredValue83 = ((java.lang.StringBuilder)(recoveredValue82)).insert((int)(0), (java.lang.String)(recoveredValue77));
                           java.lang.String recoveredValue84 = ((com.spire.presentation.packages.sprqrba)(recoveredValue33)).spr_u232D__uFEFF__u2014_();
                           java.lang.StringBuilder recoveredValue85 = ((java.lang.StringBuilder)(recoveredValue83)).append((java.lang.String)(recoveredValue84));
                           java.lang.String recoveredValue86 = ((java.lang.StringBuilder)(recoveredValue85)).toString();
                           java.lang.String recoveredValue87 = recoveredValue86;
                           recoveredValue89 = (java.lang.String)(recoveredValue87);
                           break joinrecoveredValue79;
                        }
                        }
                        boolean recoveredValue90 = ((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2440__u2026_();
                        java.lang.String recoveredValue110;
                        joinrecoveredValue91: {
                  if ((recoveredValue90 ? 1 : 0) == 0) {
                           recoveredValue110 = (java.lang.String)(recoveredValue89);
                           break joinrecoveredValue91;
                        } else {
                           java.lang.String recoveredValue93 = "";
                           if (((java.lang.Object)(recoveredValue89)) == ((java.lang.Object)(recoveredValue93))) {
                              java.lang.StringBuilder recoveredValue95 = new java.lang.StringBuilder();
                              java.lang.StringBuilder recoveredValue96 = ((java.lang.StringBuilder)(recoveredValue95)).insert((int)(0), (java.lang.String)(recoveredValue89));
                              java.lang.StringBuilder recoveredValue97 = ((java.lang.StringBuilder)(recoveredValue96)).append((java.lang.String)(recoveredValue36));
                              java.lang.String recoveredValue98 = ((java.lang.StringBuilder)(recoveredValue97)).toString();
                              java.lang.String recoveredValue99 = recoveredValue98;
                              recoveredValue110 = (java.lang.String)(recoveredValue99);
                              break joinrecoveredValue91;
                           } else {
                              java.lang.StringBuilder recoveredValue102 = new java.lang.StringBuilder();
                              java.lang.StringBuilder recoveredValue103 = ((java.lang.StringBuilder)(recoveredValue102)).insert((int)(0), (java.lang.String)(recoveredValue89));
                              java.lang.String recoveredValue104 = ",";
                              java.lang.StringBuilder recoveredValue105 = ((java.lang.StringBuilder)(recoveredValue103)).append((java.lang.String)(recoveredValue104));
                              java.lang.StringBuilder recoveredValue106 = ((java.lang.StringBuilder)(recoveredValue105)).append((java.lang.String)(recoveredValue36));
                              java.lang.String recoveredValue107 = ((java.lang.StringBuilder)(recoveredValue106)).toString();
                              java.lang.String recoveredValue108 = recoveredValue107;
                              recoveredValue110 = (java.lang.String)(recoveredValue108);
                              break joinrecoveredValue91;
                           }
                        }
                        }
                        boolean recoveredValue111 = ((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u25A1__u2026_();
                        java.lang.String recoveredValue131;
                        joinrecoveredValue112: {
                  if ((recoveredValue111 ? 1 : 0) == 0) {
                           recoveredValue131 = (java.lang.String)(recoveredValue110);
                           break joinrecoveredValue112;
                        } else {
                           java.lang.String recoveredValue114 = "";
                           if (((java.lang.Object)(recoveredValue110)) == ((java.lang.Object)(recoveredValue114))) {
                              java.lang.StringBuilder recoveredValue116 = new java.lang.StringBuilder();
                              java.lang.StringBuilder recoveredValue117 = ((java.lang.StringBuilder)(recoveredValue116)).insert((int)(0), (java.lang.String)(recoveredValue110));
                              java.lang.StringBuilder recoveredValue118 = ((java.lang.StringBuilder)(recoveredValue117)).append((java.lang.String)(recoveredValue72));
                              java.lang.String recoveredValue119 = ((java.lang.StringBuilder)(recoveredValue118)).toString();
                              java.lang.String recoveredValue120 = recoveredValue119;
                              recoveredValue131 = (java.lang.String)(recoveredValue120);
                              break joinrecoveredValue112;
                           } else {
                              java.lang.StringBuilder recoveredValue123 = new java.lang.StringBuilder();
                              java.lang.StringBuilder recoveredValue124 = ((java.lang.StringBuilder)(recoveredValue123)).insert((int)(0), (java.lang.String)(recoveredValue110));
                              java.lang.String recoveredValue125 = ",";
                              java.lang.StringBuilder recoveredValue126 = ((java.lang.StringBuilder)(recoveredValue124)).append((java.lang.String)(recoveredValue125));
                              java.lang.StringBuilder recoveredValue127 = ((java.lang.StringBuilder)(recoveredValue126)).append((java.lang.String)(recoveredValue72));
                              java.lang.String recoveredValue128 = ((java.lang.StringBuilder)(recoveredValue127)).toString();
                              java.lang.String recoveredValue129 = recoveredValue128;
                              recoveredValue131 = (java.lang.String)(recoveredValue129);
                              break joinrecoveredValue112;
                           }
                        }
                        }
                        com.spire.presentation.packages.sprwjba recoveredValue132 = ((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u258A__u00A7_();
                        com.spire.presentation.packages.sprwjba recoveredValue133 = recoveredValue132;
                        com.spire.presentation.packages.sprwjba recoveredValue134 = ((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2585__u00A7_();
                        com.spire.presentation.packages.sprwjba recoveredValue135 = recoveredValue134;
                        com.spire.presentation.packages.sprtmba recoveredValue136 = ((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_();
                        com.spire.presentation.packages.sprhhp recoveredValue137 = ((com.spire.presentation.packages.sprtmba)(recoveredValue136)).spr_u224B__u2018_();
                        com.spire.presentation.packages.sprhhp recoveredValue138 = recoveredValue137;
                        com.spire.presentation.packages.sprtmba recoveredValue139 = ((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_();
                        com.spire.presentation.packages.sprmqja recoveredValue140 = ((com.spire.presentation.packages.sprtmba)(recoveredValue139)).spr_u2592__u00A7_();
                        com.spire.presentation.packages.sprmqja recoveredValue141 = recoveredValue140;
                        int recoveredValue142 = ((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u250C__u00B6_();
                        int recoveredValue143 = recoveredValue142;
                        int recoveredValue144 = ((com.spire.presentation.packages.sprlmba)(arg1)).spr_u222B__u00AC_();
                        float recoveredValue145 = (float)(recoveredValue144);
                        float recoveredValue146 = com.spire.presentation.packages.sprtkba.spr_u2026_;
                        float recoveredValue147 = (recoveredValue145 * recoveredValue146);
                        int recoveredValue148 = (int)(recoveredValue147);
                        int recoveredValue149 = recoveredValue148;
                        com.spire.presentation.packages.sprphja recoveredValue156 = new com.spire.presentation.packages.sprphja((float)(((float)(recoveredValue149))), (float)(((((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprlmba)(arg1)).spr_u25A6_()))).spr_u2525__uFEFF__u2014_()))) * 0.5F))));
                        com.spire.presentation.packages.sprphja recoveredValue157 = recoveredValue156;
                        com.spire.presentation.packages.sprlfja recoveredValue158 = com.spire.presentation.packages.sprzdba.spr_u2515__u2102_((com.spire.presentation.packages.sprxaa)(arg0), (java.lang.String)(recoveredValue131), (int)(recoveredValue143), (com.spire.presentation.packages.sprhhp)(recoveredValue138), (com.spire.presentation.packages.sprphja)(recoveredValue157), (com.spire.presentation.packages.sprwjba)(recoveredValue133), (com.spire.presentation.packages.sprwjba)(recoveredValue135));
                        com.spire.presentation.packages.sprlfja recoveredValue159 = recoveredValue158;
                        float recoveredValue160 = 0.0F;
                        float recoveredValue161 = 0.0F;
                        com.spire.presentation.packages.sprdjba recoveredValue162 = ((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u258B__u2026_();
                        com.spire.presentation.packages.sprdjba recoveredValue163 = recoveredValue162;
                        int[] recoveredValue164 = com.spire.presentation.packages.sprysba.spr_u2031_;
                        int recoveredValue165 = ((com.spire.presentation.packages.sprdjba)(recoveredValue163)).ordinal();
                        int recoveredValue166 = recoveredValue164[recoveredValue165];
                        switch (recoveredValue166) {
                           case 1: {
                           float recoveredValue167 = (float)(recoveredValue160);
                           float recoveredValue168 = (float)(recoveredValue161);
                           com.spire.presentation.packages.sprsuja recoveredValue169 = (com.spire.presentation.packages.sprsuja)(recoveredValue27);
                           looprecoveredValue170: while (true) {
                              if (0 != 0) {
                                 float recoveredValue171 = (float)(recoveredValue167);
                                 float recoveredValue172 = (float)(recoveredValue168);
                                 com.spire.presentation.packages.sprsuja recoveredValue173 = (com.spire.presentation.packages.sprsuja)(recoveredValue169);
                                 recoveredValue167 = recoveredValue171;
                                 recoveredValue168 = recoveredValue172;
                                 recoveredValue169 = recoveredValue173;
                                 continue looprecoveredValue170;
                              } else {
                                 float recoveredValue174 = ((com.spire.presentation.packages.sprsuja)(recoveredValue169)).spr_u2546__uFEFF__u2014_();
                                 int recoveredValue175 = ((com.spire.presentation.packages.sprlfja)(recoveredValue159)).spr_u222B__u00AC_();
                                 float recoveredValue176 = (float)(recoveredValue175);
                                 float recoveredValue177 = (recoveredValue174 - recoveredValue176);
                                 float recoveredValue178 = (recoveredValue177 + 1.0F);
                                 float recoveredValue179 = recoveredValue178;
                                 int recoveredValue180 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue181 = (float)(recoveredValue180);
                                 int recoveredValue182 = (recoveredValue178 < recoveredValue181 ? -1 : recoveredValue178 == recoveredValue181 ? 0 : 1);
                                 float recoveredValue189;
                                 joinrecoveredValue183: {
                           if (recoveredValue182 >= 0) {
                                    recoveredValue189 = (float)(recoveredValue179);
                                    break joinrecoveredValue183;
                                 } else {
                                    int recoveredValue185 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2546__uFEFF__u2014_();
                                    float recoveredValue186 = (float)(recoveredValue185);
                                    float recoveredValue187 = recoveredValue186;
                                    recoveredValue189 = (float)(recoveredValue187);
                                    break joinrecoveredValue183;
                                 }
                                 }
                                 float recoveredValue190 = ((com.spire.presentation.packages.sprsuja)(recoveredValue27)).spr_u3181_();
                                 int recoveredValue191 = ((com.spire.presentation.packages.sprlfja)(recoveredValue159)).spr_u2525__uFEFF__u2014_();
                                 float recoveredValue192 = (float)(recoveredValue191);
                                 float recoveredValue193 = (recoveredValue192 / 2.0F);
                                 float recoveredValue194 = (recoveredValue190 - recoveredValue193);
                                 float recoveredValue195 = recoveredValue194;
                                 com.spire.presentation.packages.sprtmba recoveredValue196 = ((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_();
                                 com.spire.presentation.packages.sprpeja recoveredValue208 = new com.spire.presentation.packages.sprpeja((int)((com.spire.presentation.packages.sprtkba.spr_u2542__u322F__u20E0_((double)(((double)(recoveredValue189)))))), (int)((com.spire.presentation.packages.sprtkba.spr_u2542__u322F__u20E0_((double)(((double)(recoveredValue195)))))), (int)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)((((com.spire.presentation.packages.sprlfja)(recoveredValue159)).spr_u222B__u00AC_()))))))), (int)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)((((com.spire.presentation.packages.sprlfja)(recoveredValue159)).spr_u2525__uFEFF__u2014_()))))))));
                                 ((com.spire.presentation.packages.sprtmba)(recoveredValue196)).spr_u00AE_ = recoveredValue208;
                                 com.spire.presentation.packages.sprtmba recoveredValue209 = ((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_();
                                 ((com.spire.presentation.packages.sprtmba)(recoveredValue209)).spr_u258A__u3004_();
                                 com.spire.presentation.packages.sprgeja recoveredValue227 = new com.spire.presentation.packages.sprgeja((float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u2546__uFEFF__u2014_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u3181_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u222B__u00AC_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u2525__uFEFF__u2014_())))));
                                 com.spire.presentation.packages.sprgeja recoveredValue228 = recoveredValue227;
                                 com.spire.presentation.packages.sprgeja[] recoveredValue229 = new com.spire.presentation.packages.sprgeja[1];
                                 ((java.lang.Object[])(recoveredValue229))[0] = recoveredValue228;
                                 com.spire.presentation.packages.sprgeja[] recoveredValue230 = recoveredValue229;
                                 ((com.spire.presentation.packages.sprlmba)(arg1)).spr_u2582__u3004_((com.spire.presentation.packages.sprgeja[])(recoveredValue230));
                                 com.spire.presentation.packages.sprgeja recoveredValue231 = recoveredValue230[0];
                                 com.spire.presentation.packages.sprgeja recoveredValue232 = recoveredValue231;
                                 com.spire.presentation.packages.sprpeja recoveredValue242 = new com.spire.presentation.packages.sprpeja((int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue232)).spr_u2546__uFEFF__u2014_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue232)).spr_u3181_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue232)).spr_u222B__u00AC_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue232)).spr_u2525__uFEFF__u2014_())))));
                                 com.spire.presentation.packages.sprpeja recoveredValue243 = recoveredValue242;
                                 com.spire.presentation.packages.sprilba.spr_u215C__u322B__u20E1_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprctba)(recoveredValue56), (com.spire.presentation.packages.sprpeja)(recoveredValue243), (java.lang.String)(recoveredValue131), (int)(recoveredValue143), (com.spire.presentation.packages.sprhhp)(recoveredValue138), (com.spire.presentation.packages.sprmqja)(recoveredValue141), (com.spire.presentation.packages.sprwjba)(recoveredValue133), (com.spire.presentation.packages.sprwjba)(recoveredValue135));
                                 int recoveredValue244 = recoveredValue10 + (1);
                                 int recoveredValue245 = (int)(recoveredValue244);
                                 int recoveredValue246 = (int)(recoveredValue244);
                                 recoveredValue10 = recoveredValue245;
                                 recoveredValue11 = recoveredValue246;
                                 continue looprecoveredValue12;
                              }
                           }
                           }
                           case 2: {
                           float recoveredValue247 = ((com.spire.presentation.packages.sprsuja)(recoveredValue30)).spr_u2546__uFEFF__u2014_();
                           float recoveredValue248 = recoveredValue247;
                           int recoveredValue249 = ((com.spire.presentation.packages.sprlfja)(recoveredValue159)).spr_u222B__u00AC_();
                           float recoveredValue250 = (float)(recoveredValue249);
                           float recoveredValue251 = (recoveredValue247 + recoveredValue250);
                           int recoveredValue252 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2109__u2513_();
                           float recoveredValue253 = (float)(recoveredValue252);
                           int recoveredValue254 = (recoveredValue251 > recoveredValue253 ? 1 : recoveredValue251 == recoveredValue253 ? 0 : -1);
                           float recoveredValue263;
                           joinrecoveredValue255: {
                     if (recoveredValue254 <= 0) {
                              recoveredValue263 = (float)(recoveredValue248);
                              break joinrecoveredValue255;
                           } else {
                              int recoveredValue257 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2109__u2513_();
                              int recoveredValue258 = ((com.spire.presentation.packages.sprlfja)(recoveredValue159)).spr_u222B__u00AC_();
                              int recoveredValue259 = (recoveredValue257 - recoveredValue258);
                              float recoveredValue260 = (float)(recoveredValue259);
                              float recoveredValue261 = recoveredValue260;
                              recoveredValue263 = (float)(recoveredValue261);
                              break joinrecoveredValue255;
                           }
                           }
                           float recoveredValue264 = ((com.spire.presentation.packages.sprsuja)(recoveredValue27)).spr_u3181_();
                           int recoveredValue265 = ((com.spire.presentation.packages.sprlfja)(recoveredValue159)).spr_u2525__uFEFF__u2014_();
                           float recoveredValue266 = (float)(recoveredValue265);
                           float recoveredValue267 = (recoveredValue266 / 2.0F);
                           float recoveredValue268 = (recoveredValue264 - recoveredValue267);
                           float recoveredValue269 = recoveredValue268;
                           com.spire.presentation.packages.sprtmba recoveredValue270 = ((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_();
                           com.spire.presentation.packages.sprpeja recoveredValue282 = new com.spire.presentation.packages.sprpeja((int)((com.spire.presentation.packages.sprtkba.spr_u2542__u322F__u20E0_((double)(((double)(recoveredValue263)))))), (int)((com.spire.presentation.packages.sprtkba.spr_u2542__u322F__u20E0_((double)(((double)(recoveredValue269)))))), (int)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)((((com.spire.presentation.packages.sprlfja)(recoveredValue159)).spr_u222B__u00AC_()))))))), (int)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)((((com.spire.presentation.packages.sprlfja)(recoveredValue159)).spr_u2525__uFEFF__u2014_()))))))));
                           ((com.spire.presentation.packages.sprtmba)(recoveredValue270)).spr_u00AE_ = recoveredValue282;
                           com.spire.presentation.packages.sprtmba recoveredValue283 = ((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_();
                           ((com.spire.presentation.packages.sprtmba)(recoveredValue283)).spr_u258A__u3004_();
                           com.spire.presentation.packages.sprgeja recoveredValue301 = new com.spire.presentation.packages.sprgeja((float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u2546__uFEFF__u2014_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u3181_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u222B__u00AC_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u2525__uFEFF__u2014_())))));
                           com.spire.presentation.packages.sprgeja recoveredValue302 = recoveredValue301;
                           com.spire.presentation.packages.sprgeja[] recoveredValue303 = new com.spire.presentation.packages.sprgeja[1];
                           ((java.lang.Object[])(recoveredValue303))[0] = recoveredValue302;
                           com.spire.presentation.packages.sprgeja[] recoveredValue304 = recoveredValue303;
                           ((com.spire.presentation.packages.sprlmba)(arg1)).spr_u2582__u3004_((com.spire.presentation.packages.sprgeja[])(recoveredValue304));
                           com.spire.presentation.packages.sprgeja recoveredValue305 = recoveredValue304[0];
                           com.spire.presentation.packages.sprgeja recoveredValue306 = recoveredValue305;
                           com.spire.presentation.packages.sprpeja recoveredValue316 = new com.spire.presentation.packages.sprpeja((int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue306)).spr_u2546__uFEFF__u2014_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue306)).spr_u3181_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue306)).spr_u222B__u00AC_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue306)).spr_u2525__uFEFF__u2014_())))));
                           com.spire.presentation.packages.sprpeja recoveredValue317 = recoveredValue316;
                           com.spire.presentation.packages.sprilba.spr_u215C__u322B__u20E1_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprctba)(recoveredValue56), (com.spire.presentation.packages.sprpeja)(recoveredValue317), (java.lang.String)(recoveredValue131), (int)(recoveredValue143), (com.spire.presentation.packages.sprhhp)(recoveredValue138), (com.spire.presentation.packages.sprmqja)(recoveredValue141), (com.spire.presentation.packages.sprwjba)(recoveredValue133), (com.spire.presentation.packages.sprwjba)(recoveredValue135));
                           int recoveredValue318 = recoveredValue10 + (1);
                           int recoveredValue319 = (int)(recoveredValue318);
                           int recoveredValue320 = (int)(recoveredValue318);
                           recoveredValue10 = recoveredValue319;
                           recoveredValue11 = recoveredValue320;
                           continue looprecoveredValue12;
                           }
                           case 3: {
                           float recoveredValue321 = ((com.spire.presentation.packages.sprsuja)(recoveredValue27)).spr_u2546__uFEFF__u2014_();
                           float recoveredValue322 = ((com.spire.presentation.packages.sprsuja)(recoveredValue30)).spr_u2546__uFEFF__u2014_();
                           float recoveredValue323 = (recoveredValue321 + recoveredValue322);
                           float recoveredValue324 = (recoveredValue323 / 2.0F);
                           int recoveredValue325 = ((com.spire.presentation.packages.sprlfja)(recoveredValue159)).spr_u222B__u00AC_();
                           float recoveredValue326 = (float)(recoveredValue325);
                           float recoveredValue327 = (recoveredValue326 / 2.0F);
                           float recoveredValue328 = (recoveredValue324 - recoveredValue327);
                           float recoveredValue329 = recoveredValue328;
                           float recoveredValue330 = ((com.spire.presentation.packages.sprsuja)(recoveredValue27)).spr_u3181_();
                           int recoveredValue331 = ((com.spire.presentation.packages.sprlfja)(recoveredValue159)).spr_u2525__uFEFF__u2014_();
                           float recoveredValue332 = (float)(recoveredValue331);
                           float recoveredValue333 = (recoveredValue330 - recoveredValue332);
                           float recoveredValue334 = recoveredValue333;
                           com.spire.presentation.packages.sprtmba recoveredValue335 = ((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_();
                           com.spire.presentation.packages.sprpeja recoveredValue347 = new com.spire.presentation.packages.sprpeja((int)((com.spire.presentation.packages.sprtkba.spr_u2542__u322F__u20E0_((double)(((double)(recoveredValue329)))))), (int)((com.spire.presentation.packages.sprtkba.spr_u2542__u322F__u20E0_((double)(((double)(recoveredValue334)))))), (int)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)((((com.spire.presentation.packages.sprlfja)(recoveredValue159)).spr_u222B__u00AC_()))))))), (int)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)((((com.spire.presentation.packages.sprlfja)(recoveredValue159)).spr_u2525__uFEFF__u2014_()))))))));
                           ((com.spire.presentation.packages.sprtmba)(recoveredValue335)).spr_u00AE_ = recoveredValue347;
                           com.spire.presentation.packages.sprtmba recoveredValue348 = ((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_();
                           ((com.spire.presentation.packages.sprtmba)(recoveredValue348)).spr_u258A__u3004_();
                           com.spire.presentation.packages.sprgeja recoveredValue366 = new com.spire.presentation.packages.sprgeja((float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u2546__uFEFF__u2014_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u3181_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u222B__u00AC_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u2525__uFEFF__u2014_())))));
                           com.spire.presentation.packages.sprgeja recoveredValue367 = recoveredValue366;
                           com.spire.presentation.packages.sprgeja[] recoveredValue368 = new com.spire.presentation.packages.sprgeja[1];
                           ((java.lang.Object[])(recoveredValue368))[0] = recoveredValue367;
                           com.spire.presentation.packages.sprgeja[] recoveredValue369 = recoveredValue368;
                           ((com.spire.presentation.packages.sprlmba)(arg1)).spr_u2582__u3004_((com.spire.presentation.packages.sprgeja[])(recoveredValue369));
                           com.spire.presentation.packages.sprgeja recoveredValue370 = recoveredValue369[0];
                           com.spire.presentation.packages.sprgeja recoveredValue371 = recoveredValue370;
                           com.spire.presentation.packages.sprpeja recoveredValue381 = new com.spire.presentation.packages.sprpeja((int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue371)).spr_u2546__uFEFF__u2014_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue371)).spr_u3181_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue371)).spr_u222B__u00AC_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue371)).spr_u2525__uFEFF__u2014_())))));
                           com.spire.presentation.packages.sprpeja recoveredValue382 = recoveredValue381;
                           com.spire.presentation.packages.sprilba.spr_u215C__u322B__u20E1_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprctba)(recoveredValue56), (com.spire.presentation.packages.sprpeja)(recoveredValue382), (java.lang.String)(recoveredValue131), (int)(recoveredValue143), (com.spire.presentation.packages.sprhhp)(recoveredValue138), (com.spire.presentation.packages.sprmqja)(recoveredValue141), (com.spire.presentation.packages.sprwjba)(recoveredValue133), (com.spire.presentation.packages.sprwjba)(recoveredValue135));
                           int recoveredValue383 = recoveredValue10 + (1);
                           int recoveredValue384 = (int)(recoveredValue383);
                           int recoveredValue385 = (int)(recoveredValue383);
                           recoveredValue10 = recoveredValue384;
                           recoveredValue11 = recoveredValue385;
                           continue looprecoveredValue12;
                           }
                           case 4: {
                           float recoveredValue386 = ((com.spire.presentation.packages.sprsuja)(recoveredValue27)).spr_u2546__uFEFF__u2014_();
                           float recoveredValue387 = ((com.spire.presentation.packages.sprsuja)(recoveredValue30)).spr_u2546__uFEFF__u2014_();
                           float recoveredValue388 = (recoveredValue386 + recoveredValue387);
                           float recoveredValue389 = (recoveredValue388 / 2.0F);
                           int recoveredValue390 = ((com.spire.presentation.packages.sprlfja)(recoveredValue159)).spr_u222B__u00AC_();
                           float recoveredValue391 = (float)(recoveredValue390);
                           float recoveredValue392 = (recoveredValue391 / 2.0F);
                           float recoveredValue393 = (recoveredValue389 - recoveredValue392);
                           float recoveredValue394 = recoveredValue393;
                           float recoveredValue395 = ((com.spire.presentation.packages.sprsuja)(recoveredValue27)).spr_u3181_();
                           float recoveredValue396 = recoveredValue395;
                           com.spire.presentation.packages.sprtmba recoveredValue397 = ((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_();
                           com.spire.presentation.packages.sprpeja recoveredValue409 = new com.spire.presentation.packages.sprpeja((int)((com.spire.presentation.packages.sprtkba.spr_u2542__u322F__u20E0_((double)(((double)(recoveredValue394)))))), (int)((com.spire.presentation.packages.sprtkba.spr_u2542__u322F__u20E0_((double)(((double)(recoveredValue396)))))), (int)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)((((com.spire.presentation.packages.sprlfja)(recoveredValue159)).spr_u222B__u00AC_()))))))), (int)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)((((com.spire.presentation.packages.sprlfja)(recoveredValue159)).spr_u2525__uFEFF__u2014_()))))))));
                           ((com.spire.presentation.packages.sprtmba)(recoveredValue397)).spr_u00AE_ = recoveredValue409;
                           com.spire.presentation.packages.sprtmba recoveredValue410 = ((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_();
                           ((com.spire.presentation.packages.sprtmba)(recoveredValue410)).spr_u258A__u3004_();
                           com.spire.presentation.packages.sprgeja recoveredValue428 = new com.spire.presentation.packages.sprgeja((float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u2546__uFEFF__u2014_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u3181_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u222B__u00AC_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u2525__uFEFF__u2014_())))));
                           com.spire.presentation.packages.sprgeja recoveredValue429 = recoveredValue428;
                           com.spire.presentation.packages.sprgeja[] recoveredValue430 = new com.spire.presentation.packages.sprgeja[1];
                           ((java.lang.Object[])(recoveredValue430))[0] = recoveredValue429;
                           com.spire.presentation.packages.sprgeja[] recoveredValue431 = recoveredValue430;
                           ((com.spire.presentation.packages.sprlmba)(arg1)).spr_u2582__u3004_((com.spire.presentation.packages.sprgeja[])(recoveredValue431));
                           com.spire.presentation.packages.sprgeja recoveredValue432 = recoveredValue431[0];
                           com.spire.presentation.packages.sprgeja recoveredValue433 = recoveredValue432;
                           com.spire.presentation.packages.sprpeja recoveredValue443 = new com.spire.presentation.packages.sprpeja((int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue433)).spr_u2546__uFEFF__u2014_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue433)).spr_u3181_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue433)).spr_u222B__u00AC_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue433)).spr_u2525__uFEFF__u2014_())))));
                           com.spire.presentation.packages.sprpeja recoveredValue444 = recoveredValue443;
                           com.spire.presentation.packages.sprilba.spr_u215C__u322B__u20E1_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprctba)(recoveredValue56), (com.spire.presentation.packages.sprpeja)(recoveredValue444), (java.lang.String)(recoveredValue131), (int)(recoveredValue143), (com.spire.presentation.packages.sprhhp)(recoveredValue138), (com.spire.presentation.packages.sprmqja)(recoveredValue141), (com.spire.presentation.packages.sprwjba)(recoveredValue133), (com.spire.presentation.packages.sprwjba)(recoveredValue135));
                           int recoveredValue445 = recoveredValue10 + (1);
                           int recoveredValue446 = (int)(recoveredValue445);
                           int recoveredValue447 = (int)(recoveredValue445);
                           recoveredValue10 = recoveredValue446;
                           recoveredValue11 = recoveredValue447;
                           continue looprecoveredValue12;
                           }
                           default: {
                           com.spire.presentation.packages.sprtmba recoveredValue448 = ((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_();
                           com.spire.presentation.packages.sprpeja recoveredValue460 = new com.spire.presentation.packages.sprpeja((int)((com.spire.presentation.packages.sprtkba.spr_u2542__u322F__u20E0_((double)(((double)(recoveredValue160)))))), (int)((com.spire.presentation.packages.sprtkba.spr_u2542__u322F__u20E0_((double)(((double)(recoveredValue161)))))), (int)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)((((com.spire.presentation.packages.sprlfja)(recoveredValue159)).spr_u222B__u00AC_()))))))), (int)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)((((com.spire.presentation.packages.sprlfja)(recoveredValue159)).spr_u2525__uFEFF__u2014_()))))))));
                           ((com.spire.presentation.packages.sprtmba)(recoveredValue448)).spr_u00AE_ = recoveredValue460;
                           com.spire.presentation.packages.sprtmba recoveredValue461 = ((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_();
                           ((com.spire.presentation.packages.sprtmba)(recoveredValue461)).spr_u258A__u3004_();
                           com.spire.presentation.packages.sprgeja recoveredValue479 = new com.spire.presentation.packages.sprgeja((float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u2546__uFEFF__u2014_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u3181_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u222B__u00AC_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue56)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u2525__uFEFF__u2014_())))));
                           com.spire.presentation.packages.sprgeja recoveredValue480 = recoveredValue479;
                           com.spire.presentation.packages.sprgeja[] recoveredValue481 = new com.spire.presentation.packages.sprgeja[1];
                           ((java.lang.Object[])(recoveredValue481))[0] = recoveredValue480;
                           com.spire.presentation.packages.sprgeja[] recoveredValue482 = recoveredValue481;
                           ((com.spire.presentation.packages.sprlmba)(arg1)).spr_u2582__u3004_((com.spire.presentation.packages.sprgeja[])(recoveredValue482));
                           com.spire.presentation.packages.sprgeja recoveredValue483 = recoveredValue482[0];
                           com.spire.presentation.packages.sprgeja recoveredValue484 = recoveredValue483;
                           com.spire.presentation.packages.sprpeja recoveredValue494 = new com.spire.presentation.packages.sprpeja((int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue484)).spr_u2546__uFEFF__u2014_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue484)).spr_u3181_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue484)).spr_u222B__u00AC_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue484)).spr_u2525__uFEFF__u2014_())))));
                           com.spire.presentation.packages.sprpeja recoveredValue495 = recoveredValue494;
                           com.spire.presentation.packages.sprilba.spr_u215C__u322B__u20E1_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprctba)(recoveredValue56), (com.spire.presentation.packages.sprpeja)(recoveredValue495), (java.lang.String)(recoveredValue131), (int)(recoveredValue143), (com.spire.presentation.packages.sprhhp)(recoveredValue138), (com.spire.presentation.packages.sprmqja)(recoveredValue141), (com.spire.presentation.packages.sprwjba)(recoveredValue133), (com.spire.presentation.packages.sprwjba)(recoveredValue135));
                           int recoveredValue496 = recoveredValue10 + (1);
                           int recoveredValue497 = (int)(recoveredValue496);
                           int recoveredValue498 = (int)(recoveredValue496);
                           recoveredValue10 = recoveredValue497;
                           recoveredValue11 = recoveredValue498;
                           continue looprecoveredValue12;
                           }
                        }
                     } else {
                        int recoveredValue499 = recoveredValue10 + (1);
                        int recoveredValue500 = (int)(recoveredValue499);
                        int recoveredValue501 = (int)(recoveredValue499);
                        recoveredValue10 = recoveredValue500;
                        recoveredValue11 = recoveredValue501;
                        continue looprecoveredValue12;
                     }
                  } else {
                     int recoveredValue502 = recoveredValue10 + (1);
                     int recoveredValue503 = (int)(recoveredValue502);
                     int recoveredValue504 = (int)(recoveredValue502);
                     recoveredValue10 = recoveredValue503;
                     recoveredValue11 = recoveredValue504;
                     continue looprecoveredValue12;
                  }
               }
            }
         }
      }
   }


   private static java.lang.Double[] spr_u2520__u2103_(java.lang.Double[] arg0, com.spire.presentation.packages.sprqrba arg1) {
      java.lang.Double[] recoveredValue0 = new java.lang.Double[5];
      java.lang.Double[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = arg0.length;
      int recoveredValue3 = recoveredValue2;
      if (recoveredValue2 != 0) {
         if (recoveredValue3 != 1) {
            int recoveredValue4 = 0;
            int recoveredValue5 = (int)(recoveredValue4);
            int recoveredValue6 = (int)(0);
            looprecoveredValue7: while (true) {
               if (recoveredValue6 >= recoveredValue3) {
                  int recoveredValue8 = (recoveredValue3 % 2);
                  if (recoveredValue8 != 0) {
                     int recoveredValue9 = (recoveredValue3 / 2);
                     java.lang.Double recoveredValue10 = arg0[recoveredValue9];
                     double recoveredValue11 = ((java.lang.Double)(recoveredValue10)).doubleValue();
                     double recoveredValue12 = recoveredValue11;
                     boolean recoveredValue13 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2521__u2103_();
                     if ((recoveredValue13 ? 1 : 0) == 0) {
                        int recoveredValue14 = (recoveredValue3 + 1);
                        int recoveredValue15 = recoveredValue14;
                        float recoveredValue16 = (float)(recoveredValue14);
                        float recoveredValue17 = (recoveredValue16 / 4.0F);
                        float recoveredValue18 = recoveredValue17;
                        int recoveredValue19 = (int)(recoveredValue17);
                        int recoveredValue20 = recoveredValue19;
                        int recoveredValue21 = (recoveredValue20 - 1);
                        java.lang.Double recoveredValue22 = arg0[recoveredValue21];
                        double recoveredValue23 = ((java.lang.Double)(recoveredValue22)).doubleValue();
                        int recoveredValue24 = (recoveredValue20 + 1);
                        float recoveredValue25 = (float)(recoveredValue24);
                        float recoveredValue26 = (recoveredValue25 - recoveredValue18);
                        double recoveredValue27 = (double)(recoveredValue26);
                        double recoveredValue28 = (recoveredValue23 * recoveredValue27);
                        java.lang.Double recoveredValue29 = arg0[recoveredValue20];
                        double recoveredValue30 = ((java.lang.Double)(recoveredValue29)).doubleValue();
                        float recoveredValue31 = (float)(recoveredValue20);
                        float recoveredValue32 = (recoveredValue18 - recoveredValue31);
                        double recoveredValue33 = (double)(recoveredValue32);
                        double recoveredValue34 = (recoveredValue30 * recoveredValue33);
                        double recoveredValue35 = (recoveredValue28 + recoveredValue34);
                        double recoveredValue36 = recoveredValue35;
                        float recoveredValue37 = (float)(recoveredValue15);
                        float recoveredValue38 = (recoveredValue37 / 4.0F);
                        float recoveredValue39 = (recoveredValue38 * 3.0F);
                        float recoveredValue40 = recoveredValue39;
                        int recoveredValue41 = (int)(recoveredValue39);
                        int recoveredValue42 = recoveredValue41;
                        int recoveredValue43 = (recoveredValue41 - 1);
                        java.lang.Double recoveredValue44 = arg0[recoveredValue43];
                        double recoveredValue45 = ((java.lang.Double)(recoveredValue44)).doubleValue();
                        int recoveredValue46 = (recoveredValue42 + 1);
                        float recoveredValue47 = (float)(recoveredValue46);
                        float recoveredValue48 = (recoveredValue47 - recoveredValue40);
                        double recoveredValue49 = (double)(recoveredValue48);
                        double recoveredValue50 = (recoveredValue45 * recoveredValue49);
                        java.lang.Double recoveredValue51 = arg0[recoveredValue42];
                        double recoveredValue52 = ((java.lang.Double)(recoveredValue51)).doubleValue();
                        float recoveredValue53 = (float)(recoveredValue42);
                        float recoveredValue54 = (recoveredValue40 - recoveredValue53);
                        double recoveredValue55 = (double)(recoveredValue54);
                        double recoveredValue56 = (recoveredValue52 * recoveredValue55);
                        double recoveredValue57 = (recoveredValue50 + recoveredValue56);
                        double recoveredValue58 = recoveredValue57;
                        int recoveredValue59 = arg0.length;
                        int recoveredValue60 = (recoveredValue59 - 1);
                        java.lang.Double recoveredValue61 = arg0[recoveredValue60];
                        ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue61;
                        java.lang.Double recoveredValue62 = java.lang.Double.valueOf((double)(recoveredValue58));
                        ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue62;
                        java.lang.Double recoveredValue63 = java.lang.Double.valueOf((double)(recoveredValue12));
                        ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue63;
                        java.lang.Double recoveredValue64 = java.lang.Double.valueOf((double)(recoveredValue36));
                        ((java.lang.Object[])(recoveredValue1))[3] = recoveredValue64;
                        java.lang.Double recoveredValue65 = arg0[0];
                        ((java.lang.Object[])(recoveredValue1))[4] = recoveredValue65;
                        return (java.lang.Double[])(recoveredValue1);
                     } else {
                        int recoveredValue66 = (recoveredValue3 % 2);
                        if (recoveredValue66 != 0) {
                           int recoveredValue67 = (recoveredValue3 / 2);
                           int recoveredValue68 = (recoveredValue67 + 1);
                           int recoveredValue69 = recoveredValue68;
                           int recoveredValue70 = (recoveredValue68 % 2);
                           if (recoveredValue70 != 0) {
                              int recoveredValue71 = (recoveredValue69 / 2);
                              java.lang.Double recoveredValue72 = arg0[recoveredValue71];
                              double recoveredValue73 = ((java.lang.Double)(recoveredValue72)).doubleValue();
                              double recoveredValue74 = recoveredValue73;
                              int recoveredValue75 = (recoveredValue69 / 2);
                              int recoveredValue76 = (recoveredValue75 + recoveredValue69);
                              int recoveredValue77 = (recoveredValue76 - 1);
                              java.lang.Double recoveredValue78 = arg0[recoveredValue77];
                              double recoveredValue79 = ((java.lang.Double)(recoveredValue78)).doubleValue();
                              double recoveredValue80 = recoveredValue79;
                              int recoveredValue81 = arg0.length;
                              int recoveredValue82 = (recoveredValue81 - 1);
                              java.lang.Double recoveredValue83 = arg0[recoveredValue82];
                              ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue83;
                              java.lang.Double recoveredValue84 = java.lang.Double.valueOf((double)(recoveredValue80));
                              ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue84;
                              java.lang.Double recoveredValue85 = java.lang.Double.valueOf((double)(recoveredValue12));
                              ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue85;
                              java.lang.Double recoveredValue86 = java.lang.Double.valueOf((double)(recoveredValue74));
                              ((java.lang.Object[])(recoveredValue1))[3] = recoveredValue86;
                              java.lang.Double recoveredValue87 = arg0[0];
                              ((java.lang.Object[])(recoveredValue1))[4] = recoveredValue87;
                              return (java.lang.Double[])(recoveredValue1);
                           } else {
                              int recoveredValue88 = (recoveredValue69 / 2);
                              int recoveredValue89 = (recoveredValue88 - 1);
                              java.lang.Double recoveredValue90 = arg0[recoveredValue89];
                              double recoveredValue91 = ((java.lang.Double)(recoveredValue90)).doubleValue();
                              int recoveredValue92 = (recoveredValue69 / 2);
                              java.lang.Double recoveredValue93 = arg0[recoveredValue92];
                              double recoveredValue94 = ((java.lang.Double)(recoveredValue93)).doubleValue();
                              double recoveredValue95 = (recoveredValue91 + recoveredValue94);
                              double recoveredValue96 = (recoveredValue95 / 2.0D);
                              double recoveredValue97 = recoveredValue96;
                              int recoveredValue98 = (recoveredValue69 / 2);
                              int recoveredValue99 = (recoveredValue98 - 1);
                              int recoveredValue100 = (recoveredValue99 + recoveredValue69);
                              int recoveredValue101 = (recoveredValue100 - 1);
                              java.lang.Double recoveredValue102 = arg0[recoveredValue101];
                              double recoveredValue103 = ((java.lang.Double)(recoveredValue102)).doubleValue();
                              int recoveredValue104 = (recoveredValue69 / 2);
                              int recoveredValue105 = (recoveredValue104 + recoveredValue69);
                              int recoveredValue106 = (recoveredValue105 - 1);
                              java.lang.Double recoveredValue107 = arg0[recoveredValue106];
                              double recoveredValue108 = ((java.lang.Double)(recoveredValue107)).doubleValue();
                              double recoveredValue109 = (recoveredValue103 + recoveredValue108);
                              double recoveredValue110 = (recoveredValue109 / 2.0D);
                              double recoveredValue111 = recoveredValue110;
                              int recoveredValue112 = arg0.length;
                              int recoveredValue113 = (recoveredValue112 - 1);
                              java.lang.Double recoveredValue114 = arg0[recoveredValue113];
                              ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue114;
                              java.lang.Double recoveredValue115 = java.lang.Double.valueOf((double)(recoveredValue111));
                              ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue115;
                              java.lang.Double recoveredValue116 = java.lang.Double.valueOf((double)(recoveredValue12));
                              ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue116;
                              java.lang.Double recoveredValue117 = java.lang.Double.valueOf((double)(recoveredValue97));
                              ((java.lang.Object[])(recoveredValue1))[3] = recoveredValue117;
                              java.lang.Double recoveredValue118 = arg0[0];
                              ((java.lang.Object[])(recoveredValue1))[4] = recoveredValue118;
                              return (java.lang.Double[])(recoveredValue1);
                           }
                        } else {
                           int recoveredValue119 = (recoveredValue3 + 3);
                           int recoveredValue120 = recoveredValue119;
                           float recoveredValue121 = (float)(recoveredValue119);
                           float recoveredValue122 = (recoveredValue121 / 4.0F);
                           float recoveredValue123 = recoveredValue122;
                           int recoveredValue124 = (int)(recoveredValue122);
                           int recoveredValue125 = recoveredValue124;
                           int recoveredValue126 = (recoveredValue125 - 1);
                           java.lang.Double recoveredValue127 = arg0[recoveredValue126];
                           double recoveredValue128 = ((java.lang.Double)(recoveredValue127)).doubleValue();
                           float recoveredValue129 = (float)(recoveredValue125);
                           float recoveredValue130 = (recoveredValue123 - recoveredValue129);
                           double recoveredValue131 = (double)(recoveredValue130);
                           double recoveredValue132 = (recoveredValue128 * recoveredValue131);
                           java.lang.Double recoveredValue133 = arg0[recoveredValue125];
                           double recoveredValue134 = ((java.lang.Double)(recoveredValue133)).doubleValue();
                           int recoveredValue135 = (recoveredValue125 + 1);
                           float recoveredValue136 = (float)(recoveredValue135);
                           float recoveredValue137 = (recoveredValue136 - recoveredValue123);
                           double recoveredValue138 = (double)(recoveredValue137);
                           double recoveredValue139 = (recoveredValue134 * recoveredValue138);
                           double recoveredValue140 = (recoveredValue132 + recoveredValue139);
                           double recoveredValue141 = recoveredValue140;
                           float recoveredValue142 = (float)(recoveredValue120);
                           float recoveredValue143 = (recoveredValue142 / 4.0F);
                           float recoveredValue144 = (recoveredValue143 * 3.0F);
                           float recoveredValue145 = recoveredValue144;
                           int recoveredValue146 = (int)(recoveredValue144);
                           int recoveredValue147 = recoveredValue146;
                           int recoveredValue148 = (recoveredValue146 - 3);
                           java.lang.Double recoveredValue149 = arg0[recoveredValue148];
                           double recoveredValue150 = ((java.lang.Double)(recoveredValue149)).doubleValue();
                           float recoveredValue151 = (float)(recoveredValue147);
                           float recoveredValue152 = (recoveredValue145 - recoveredValue151);
                           double recoveredValue153 = (double)(recoveredValue152);
                           double recoveredValue154 = (recoveredValue150 * recoveredValue153);
                           int recoveredValue155 = (recoveredValue147 - 2);
                           java.lang.Double recoveredValue156 = arg0[recoveredValue155];
                           double recoveredValue157 = ((java.lang.Double)(recoveredValue156)).doubleValue();
                           int recoveredValue158 = (recoveredValue147 + 1);
                           float recoveredValue159 = (float)(recoveredValue158);
                           float recoveredValue160 = (recoveredValue159 - recoveredValue145);
                           double recoveredValue161 = (double)(recoveredValue160);
                           double recoveredValue162 = (recoveredValue157 * recoveredValue161);
                           double recoveredValue163 = (recoveredValue154 + recoveredValue162);
                           double recoveredValue164 = recoveredValue163;
                           int recoveredValue165 = arg0.length;
                           int recoveredValue166 = (recoveredValue165 - 1);
                           java.lang.Double recoveredValue167 = arg0[recoveredValue166];
                           ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue167;
                           java.lang.Double recoveredValue168 = java.lang.Double.valueOf((double)(recoveredValue164));
                           ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue168;
                           java.lang.Double recoveredValue169 = java.lang.Double.valueOf((double)(recoveredValue12));
                           ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue169;
                           java.lang.Double recoveredValue170 = java.lang.Double.valueOf((double)(recoveredValue141));
                           ((java.lang.Object[])(recoveredValue1))[3] = recoveredValue170;
                           java.lang.Double recoveredValue171 = arg0[0];
                           ((java.lang.Object[])(recoveredValue1))[4] = recoveredValue171;
                           return (java.lang.Double[])(recoveredValue1);
                        }
                     }
                  } else {
                     int recoveredValue172 = (recoveredValue3 / 2);
                     int recoveredValue173 = (recoveredValue172 - 1);
                     java.lang.Double recoveredValue174 = arg0[recoveredValue173];
                     double recoveredValue175 = ((java.lang.Double)(recoveredValue174)).doubleValue();
                     int recoveredValue176 = (recoveredValue3 / 2);
                     java.lang.Double recoveredValue177 = arg0[recoveredValue176];
                     double recoveredValue178 = ((java.lang.Double)(recoveredValue177)).doubleValue();
                     double recoveredValue179 = (recoveredValue175 + recoveredValue178);
                     double recoveredValue180 = (recoveredValue179 / 2.0D);
                     double recoveredValue181 = recoveredValue180;
                     boolean recoveredValue182 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2521__u2103_();
                     if ((recoveredValue182 ? 1 : 0) == 0) {
                        int recoveredValue183 = (recoveredValue3 + 1);
                        int recoveredValue184 = recoveredValue183;
                        float recoveredValue185 = (float)(recoveredValue183);
                        float recoveredValue186 = (recoveredValue185 / 4.0F);
                        float recoveredValue187 = recoveredValue186;
                        int recoveredValue188 = (int)(recoveredValue186);
                        int recoveredValue189 = recoveredValue188;
                        int recoveredValue190 = (recoveredValue189 - 1);
                        java.lang.Double recoveredValue191 = arg0[recoveredValue190];
                        double recoveredValue192 = ((java.lang.Double)(recoveredValue191)).doubleValue();
                        int recoveredValue193 = (recoveredValue189 + 1);
                        float recoveredValue194 = (float)(recoveredValue193);
                        float recoveredValue195 = (recoveredValue194 - recoveredValue187);
                        double recoveredValue196 = (double)(recoveredValue195);
                        double recoveredValue197 = (recoveredValue192 * recoveredValue196);
                        java.lang.Double recoveredValue198 = arg0[recoveredValue189];
                        double recoveredValue199 = ((java.lang.Double)(recoveredValue198)).doubleValue();
                        float recoveredValue200 = (float)(recoveredValue189);
                        float recoveredValue201 = (recoveredValue187 - recoveredValue200);
                        double recoveredValue202 = (double)(recoveredValue201);
                        double recoveredValue203 = (recoveredValue199 * recoveredValue202);
                        double recoveredValue204 = (recoveredValue197 + recoveredValue203);
                        double recoveredValue205 = recoveredValue204;
                        float recoveredValue206 = (float)(recoveredValue184);
                        float recoveredValue207 = (recoveredValue206 / 4.0F);
                        float recoveredValue208 = (recoveredValue207 * 3.0F);
                        float recoveredValue209 = recoveredValue208;
                        int recoveredValue210 = (int)(recoveredValue208);
                        int recoveredValue211 = recoveredValue210;
                        int recoveredValue212 = (recoveredValue210 - 1);
                        java.lang.Double recoveredValue213 = arg0[recoveredValue212];
                        double recoveredValue214 = ((java.lang.Double)(recoveredValue213)).doubleValue();
                        int recoveredValue215 = (recoveredValue211 + 1);
                        float recoveredValue216 = (float)(recoveredValue215);
                        float recoveredValue217 = (recoveredValue216 - recoveredValue209);
                        double recoveredValue218 = (double)(recoveredValue217);
                        double recoveredValue219 = (recoveredValue214 * recoveredValue218);
                        java.lang.Double recoveredValue220 = arg0[recoveredValue211];
                        double recoveredValue221 = ((java.lang.Double)(recoveredValue220)).doubleValue();
                        float recoveredValue222 = (float)(recoveredValue211);
                        float recoveredValue223 = (recoveredValue209 - recoveredValue222);
                        double recoveredValue224 = (double)(recoveredValue223);
                        double recoveredValue225 = (recoveredValue221 * recoveredValue224);
                        double recoveredValue226 = (recoveredValue219 + recoveredValue225);
                        double recoveredValue227 = recoveredValue226;
                        int recoveredValue228 = arg0.length;
                        int recoveredValue229 = (recoveredValue228 - 1);
                        java.lang.Double recoveredValue230 = arg0[recoveredValue229];
                        ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue230;
                        java.lang.Double recoveredValue231 = java.lang.Double.valueOf((double)(recoveredValue227));
                        ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue231;
                        java.lang.Double recoveredValue232 = java.lang.Double.valueOf((double)(recoveredValue181));
                        ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue232;
                        java.lang.Double recoveredValue233 = java.lang.Double.valueOf((double)(recoveredValue205));
                        ((java.lang.Object[])(recoveredValue1))[3] = recoveredValue233;
                        java.lang.Double recoveredValue234 = arg0[0];
                        ((java.lang.Object[])(recoveredValue1))[4] = recoveredValue234;
                        return (java.lang.Double[])(recoveredValue1);
                     } else {
                        int recoveredValue235 = (recoveredValue3 % 2);
                        if (recoveredValue235 != 0) {
                           int recoveredValue236 = (recoveredValue3 / 2);
                           int recoveredValue237 = (recoveredValue236 + 1);
                           int recoveredValue238 = recoveredValue237;
                           int recoveredValue239 = (recoveredValue237 % 2);
                           if (recoveredValue239 != 0) {
                              int recoveredValue240 = (recoveredValue238 / 2);
                              java.lang.Double recoveredValue241 = arg0[recoveredValue240];
                              double recoveredValue242 = ((java.lang.Double)(recoveredValue241)).doubleValue();
                              double recoveredValue243 = recoveredValue242;
                              int recoveredValue244 = (recoveredValue238 / 2);
                              int recoveredValue245 = (recoveredValue244 + recoveredValue238);
                              int recoveredValue246 = (recoveredValue245 - 1);
                              java.lang.Double recoveredValue247 = arg0[recoveredValue246];
                              double recoveredValue248 = ((java.lang.Double)(recoveredValue247)).doubleValue();
                              double recoveredValue249 = recoveredValue248;
                              int recoveredValue250 = arg0.length;
                              int recoveredValue251 = (recoveredValue250 - 1);
                              java.lang.Double recoveredValue252 = arg0[recoveredValue251];
                              ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue252;
                              java.lang.Double recoveredValue253 = java.lang.Double.valueOf((double)(recoveredValue249));
                              ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue253;
                              java.lang.Double recoveredValue254 = java.lang.Double.valueOf((double)(recoveredValue181));
                              ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue254;
                              java.lang.Double recoveredValue255 = java.lang.Double.valueOf((double)(recoveredValue243));
                              ((java.lang.Object[])(recoveredValue1))[3] = recoveredValue255;
                              java.lang.Double recoveredValue256 = arg0[0];
                              ((java.lang.Object[])(recoveredValue1))[4] = recoveredValue256;
                              return (java.lang.Double[])(recoveredValue1);
                           } else {
                              int recoveredValue257 = (recoveredValue238 / 2);
                              int recoveredValue258 = (recoveredValue257 - 1);
                              java.lang.Double recoveredValue259 = arg0[recoveredValue258];
                              double recoveredValue260 = ((java.lang.Double)(recoveredValue259)).doubleValue();
                              int recoveredValue261 = (recoveredValue238 / 2);
                              java.lang.Double recoveredValue262 = arg0[recoveredValue261];
                              double recoveredValue263 = ((java.lang.Double)(recoveredValue262)).doubleValue();
                              double recoveredValue264 = (recoveredValue260 + recoveredValue263);
                              double recoveredValue265 = (recoveredValue264 / 2.0D);
                              double recoveredValue266 = recoveredValue265;
                              int recoveredValue267 = (recoveredValue238 / 2);
                              int recoveredValue268 = (recoveredValue267 - 1);
                              int recoveredValue269 = (recoveredValue268 + recoveredValue238);
                              int recoveredValue270 = (recoveredValue269 - 1);
                              java.lang.Double recoveredValue271 = arg0[recoveredValue270];
                              double recoveredValue272 = ((java.lang.Double)(recoveredValue271)).doubleValue();
                              int recoveredValue273 = (recoveredValue238 / 2);
                              int recoveredValue274 = (recoveredValue273 + recoveredValue238);
                              int recoveredValue275 = (recoveredValue274 - 1);
                              java.lang.Double recoveredValue276 = arg0[recoveredValue275];
                              double recoveredValue277 = ((java.lang.Double)(recoveredValue276)).doubleValue();
                              double recoveredValue278 = (recoveredValue272 + recoveredValue277);
                              double recoveredValue279 = (recoveredValue278 / 2.0D);
                              double recoveredValue280 = recoveredValue279;
                              int recoveredValue281 = arg0.length;
                              int recoveredValue282 = (recoveredValue281 - 1);
                              java.lang.Double recoveredValue283 = arg0[recoveredValue282];
                              ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue283;
                              java.lang.Double recoveredValue284 = java.lang.Double.valueOf((double)(recoveredValue280));
                              ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue284;
                              java.lang.Double recoveredValue285 = java.lang.Double.valueOf((double)(recoveredValue181));
                              ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue285;
                              java.lang.Double recoveredValue286 = java.lang.Double.valueOf((double)(recoveredValue266));
                              ((java.lang.Object[])(recoveredValue1))[3] = recoveredValue286;
                              java.lang.Double recoveredValue287 = arg0[0];
                              ((java.lang.Object[])(recoveredValue1))[4] = recoveredValue287;
                              return (java.lang.Double[])(recoveredValue1);
                           }
                        } else {
                           int recoveredValue288 = (recoveredValue3 + 3);
                           int recoveredValue289 = recoveredValue288;
                           float recoveredValue290 = (float)(recoveredValue288);
                           float recoveredValue291 = (recoveredValue290 / 4.0F);
                           float recoveredValue292 = recoveredValue291;
                           int recoveredValue293 = (int)(recoveredValue291);
                           int recoveredValue294 = recoveredValue293;
                           int recoveredValue295 = (recoveredValue294 - 1);
                           java.lang.Double recoveredValue296 = arg0[recoveredValue295];
                           double recoveredValue297 = ((java.lang.Double)(recoveredValue296)).doubleValue();
                           float recoveredValue298 = (float)(recoveredValue294);
                           float recoveredValue299 = (recoveredValue292 - recoveredValue298);
                           double recoveredValue300 = (double)(recoveredValue299);
                           double recoveredValue301 = (recoveredValue297 * recoveredValue300);
                           java.lang.Double recoveredValue302 = arg0[recoveredValue294];
                           double recoveredValue303 = ((java.lang.Double)(recoveredValue302)).doubleValue();
                           int recoveredValue304 = (recoveredValue294 + 1);
                           float recoveredValue305 = (float)(recoveredValue304);
                           float recoveredValue306 = (recoveredValue305 - recoveredValue292);
                           double recoveredValue307 = (double)(recoveredValue306);
                           double recoveredValue308 = (recoveredValue303 * recoveredValue307);
                           double recoveredValue309 = (recoveredValue301 + recoveredValue308);
                           double recoveredValue310 = recoveredValue309;
                           float recoveredValue311 = (float)(recoveredValue289);
                           float recoveredValue312 = (recoveredValue311 / 4.0F);
                           float recoveredValue313 = (recoveredValue312 * 3.0F);
                           float recoveredValue314 = recoveredValue313;
                           int recoveredValue315 = (int)(recoveredValue313);
                           int recoveredValue316 = recoveredValue315;
                           int recoveredValue317 = (recoveredValue315 - 3);
                           java.lang.Double recoveredValue318 = arg0[recoveredValue317];
                           double recoveredValue319 = ((java.lang.Double)(recoveredValue318)).doubleValue();
                           float recoveredValue320 = (float)(recoveredValue316);
                           float recoveredValue321 = (recoveredValue314 - recoveredValue320);
                           double recoveredValue322 = (double)(recoveredValue321);
                           double recoveredValue323 = (recoveredValue319 * recoveredValue322);
                           int recoveredValue324 = (recoveredValue316 - 2);
                           java.lang.Double recoveredValue325 = arg0[recoveredValue324];
                           double recoveredValue326 = ((java.lang.Double)(recoveredValue325)).doubleValue();
                           int recoveredValue327 = (recoveredValue316 + 1);
                           float recoveredValue328 = (float)(recoveredValue327);
                           float recoveredValue329 = (recoveredValue328 - recoveredValue314);
                           double recoveredValue330 = (double)(recoveredValue329);
                           double recoveredValue331 = (recoveredValue326 * recoveredValue330);
                           double recoveredValue332 = (recoveredValue323 + recoveredValue331);
                           double recoveredValue333 = recoveredValue332;
                           int recoveredValue334 = arg0.length;
                           int recoveredValue335 = (recoveredValue334 - 1);
                           java.lang.Double recoveredValue336 = arg0[recoveredValue335];
                           ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue336;
                           java.lang.Double recoveredValue337 = java.lang.Double.valueOf((double)(recoveredValue333));
                           ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue337;
                           java.lang.Double recoveredValue338 = java.lang.Double.valueOf((double)(recoveredValue181));
                           ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue338;
                           java.lang.Double recoveredValue339 = java.lang.Double.valueOf((double)(recoveredValue310));
                           ((java.lang.Object[])(recoveredValue1))[3] = recoveredValue339;
                           java.lang.Double recoveredValue340 = arg0[0];
                           ((java.lang.Object[])(recoveredValue1))[4] = recoveredValue340;
                           return (java.lang.Double[])(recoveredValue1);
                        }
                     }
                  }
               } else {
                  int recoveredValue341 = (recoveredValue5 + 1);
                  int recoveredValue342 = recoveredValue341;
                  int recoveredValue343 = (int)(recoveredValue342);
                  int recoveredValue344 = (int)(recoveredValue341);
                  looprecoveredValue345: while (true) {
                     if (recoveredValue344 >= recoveredValue3) {
                        int recoveredValue346 = recoveredValue5 + (1);
                        int recoveredValue347 = (int)(recoveredValue346);
                        int recoveredValue348 = (int)(recoveredValue346);
                        recoveredValue5 = recoveredValue347;
                        recoveredValue6 = recoveredValue348;
                        continue looprecoveredValue7;
                     } else {
                        java.lang.Double recoveredValue349 = arg0[recoveredValue343];
                        double recoveredValue350 = ((java.lang.Double)(recoveredValue349)).doubleValue();
                        java.lang.Double recoveredValue351 = arg0[recoveredValue5];
                        double recoveredValue352 = ((java.lang.Double)(recoveredValue351)).doubleValue();
                        int recoveredValue353 = (recoveredValue350 < recoveredValue352 ? -1 : recoveredValue350 == recoveredValue352 ? 0 : 1);
                        if (recoveredValue353 >= 0) {
                           int recoveredValue354 = recoveredValue343 + (1);
                           int recoveredValue355 = (int)(recoveredValue354);
                           int recoveredValue356 = (int)(recoveredValue354);
                           recoveredValue343 = recoveredValue355;
                           recoveredValue344 = recoveredValue356;
                           continue looprecoveredValue345;
                        } else {
                           java.lang.Double recoveredValue357 = arg0[recoveredValue5];
                           double recoveredValue358 = ((java.lang.Double)(recoveredValue357)).doubleValue();
                           double recoveredValue359 = recoveredValue358;
                           java.lang.Double recoveredValue360 = arg0[recoveredValue343];
                           ((java.lang.Object[])(arg0))[recoveredValue5] = recoveredValue360;
                           java.lang.Double recoveredValue361 = java.lang.Double.valueOf((double)(recoveredValue359));
                           ((java.lang.Object[])(arg0))[recoveredValue343] = recoveredValue361;
                           int recoveredValue362 = recoveredValue343 + (1);
                           int recoveredValue363 = (int)(recoveredValue362);
                           int recoveredValue364 = (int)(recoveredValue362);
                           recoveredValue343 = recoveredValue363;
                           recoveredValue344 = recoveredValue364;
                           continue looprecoveredValue345;
                        }
                     }
                  }
               }
            }
         } else {
            java.lang.Double recoveredValue365 = arg0[0];
            ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue365;
            java.lang.Double recoveredValue366 = arg0[0];
            ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue366;
            java.lang.Double recoveredValue367 = arg0[0];
            ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue367;
            java.lang.Double recoveredValue368 = arg0[0];
            ((java.lang.Object[])(recoveredValue1))[3] = recoveredValue368;
            java.lang.Double recoveredValue369 = arg0[0];
            ((java.lang.Object[])(recoveredValue1))[4] = recoveredValue369;
            return (java.lang.Double[])(recoveredValue1);
         }
      } else {
         return (java.lang.Double[])(null);
      }
   }

   private static com.spire.presentation.packages.sprtyo<java.lang.String, com.spire.presentation.packages.sprwvn>[] spr_u2447__u2109_(com.spire.presentation.packages.sprvz arg0) {
      java.lang.Object recoveredValue0 = ((com.spire.presentation.packages.sprvz)(arg0)).spr_u232C__u00A9_((int)(0));
      com.spire.presentation.packages.sprqrba recoveredValue1 = (com.spire.presentation.packages.sprqrba)((java.lang.Object)(recoveredValue0));
      com.spire.presentation.packages.sprqrba recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprlmba recoveredValue3 = ((com.spire.presentation.packages.sprqrba)(recoveredValue1)).spr_u252C__u2103_();
      com.spire.presentation.packages.sprlmba recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprdmba recoveredValue5 = ((com.spire.presentation.packages.sprlmba)(recoveredValue3)).spr_u2247__u3004_();
      com.spire.presentation.packages.sprdmba recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprykba recoveredValue7 = ((com.spire.presentation.packages.sprdmba)(recoveredValue5)).spr_u2121__u2109_();
      com.spire.presentation.packages.sprykba recoveredValue8 = com.spire.presentation.packages.sprykba.spr_u00B6_;
      com.spire.presentation.packages.sprwvn recoveredValue18;
      joinrecoveredValue9: {
if (((java.lang.Object)(recoveredValue7)) != ((java.lang.Object)(recoveredValue8))) {
         com.spire.presentation.packages.sprumba recoveredValue10 = ((com.spire.presentation.packages.sprlmba)(recoveredValue4)).spr_u2026__u3004_();
         com.spire.presentation.packages.sprwvn recoveredValue11 = ((com.spire.presentation.packages.sprumba)(recoveredValue10)).spr_u203B__u2109_();
         com.spire.presentation.packages.sprwvn recoveredValue12 = recoveredValue11;
         recoveredValue18 = (com.spire.presentation.packages.sprwvn)(recoveredValue12);
         break joinrecoveredValue9;
      } else {
         com.spire.presentation.packages.sprumba recoveredValue14 = ((com.spire.presentation.packages.sprlmba)(recoveredValue4)).spr_u2026__u3004_();
         com.spire.presentation.packages.sprwvn recoveredValue15 = ((com.spire.presentation.packages.sprumba)(recoveredValue14)).spr_u258B__u2103_();
         com.spire.presentation.packages.sprwvn recoveredValue16 = recoveredValue15;
         recoveredValue18 = (com.spire.presentation.packages.sprwvn)(recoveredValue16);
         break joinrecoveredValue9;
      }
      }
      com.spire.presentation.packages.sprkqba recoveredValue19 = ((com.spire.presentation.packages.sprdmba)(recoveredValue6)).spr_u2588__u3004_();
      com.spire.presentation.packages.sprkqba recoveredValue20 = recoveredValue19;
      boolean recoveredValue21 = ((com.spire.presentation.packages.sprkqba)(recoveredValue19)).spr_u2158__u00A7_();
      boolean recoveredValue22 = recoveredValue21;
      java.lang.String recoveredValue23 = "";
      java.lang.String recoveredValue24 = recoveredValue23;
      int recoveredValue25 = 0;
      java.lang.String recoveredValue50;
      int recoveredValue51;
      joinrecoveredValue26: {
if ((recoveredValue22 ? 1 : 0) != 0) {
         int recoveredValue27 = ((com.spire.presentation.packages.sprwvn)(recoveredValue18)).size();
         java.lang.String recoveredValue35;
         joinrecoveredValue28: {
   if (0 >= recoveredValue27) {
            java.lang.String recoveredValue29 = "";
            recoveredValue35 = (java.lang.String)(recoveredValue29);
            break joinrecoveredValue28;
         } else {
            java.lang.Object recoveredValue31 = ((com.spire.presentation.packages.sprwvn)(recoveredValue18)).get((int)(0));
            com.spire.presentation.packages.sprfnba recoveredValue32 = (com.spire.presentation.packages.sprfnba)((java.lang.Object)(recoveredValue31));
            java.lang.String recoveredValue33 = ((com.spire.presentation.packages.sprfnba)(recoveredValue32)).spr_u2591__u2026_();
            recoveredValue35 = (java.lang.String)(recoveredValue33);
            break joinrecoveredValue28;
         }
         }
         java.lang.String recoveredValue36 = recoveredValue35;
         int recoveredValue37 = ((com.spire.presentation.packages.sprwvn)(recoveredValue18)).size();
         int recoveredValue44;
         joinrecoveredValue38: {
   if (0 >= recoveredValue37) {
            recoveredValue44 = (int)(0);
            break joinrecoveredValue38;
         } else {
            java.lang.Object recoveredValue40 = ((com.spire.presentation.packages.sprwvn)(recoveredValue18)).get((int)(0));
            com.spire.presentation.packages.sprfnba recoveredValue41 = (com.spire.presentation.packages.sprfnba)((java.lang.Object)(recoveredValue40));
            boolean recoveredValue42 = ((com.spire.presentation.packages.sprfnba)(recoveredValue41)).spr_u257C__u00B6_();
            recoveredValue44 = (int)((recoveredValue42 ? 1 : 0));
            break joinrecoveredValue38;
         }
         }
         int recoveredValue45 = recoveredValue44;
         recoveredValue50 = (java.lang.String)(recoveredValue36);
recoveredValue51 = (int)(recoveredValue45);
         break joinrecoveredValue26;
      } else {
         java.lang.String recoveredValue47 = ((com.spire.presentation.packages.sprkqba)(recoveredValue20)).spr_u2440__u00AC_();
         java.lang.String recoveredValue48 = recoveredValue47;
         recoveredValue50 = (java.lang.String)(recoveredValue48);
recoveredValue51 = (int)(recoveredValue25);
         break joinrecoveredValue26;
      }
      }
      int recoveredValue52 = ((com.spire.presentation.packages.sprvz)(arg0)).size();
      com.spire.presentation.packages.sprtyo[] recoveredValue53 = new com.spire.presentation.packages.sprtyo[recoveredValue52];
      com.spire.presentation.packages.sprtyo[] recoveredValue54 = recoveredValue53;
      int recoveredValue55 = 0;
      com.spire.presentation.packages.sprqrba recoveredValue56 = (com.spire.presentation.packages.sprqrba)(recoveredValue2);
      int recoveredValue57 = (int)(recoveredValue55);
      int recoveredValue58 = (int)(0);
      looprecoveredValue59: while (true) {
         int recoveredValue60 = ((com.spire.presentation.packages.sprvz)(arg0)).size();
         if (recoveredValue58 >= recoveredValue60) {
            return (com.spire.presentation.packages.sprtyo<java.lang.String, com.spire.presentation.packages.sprwvn>[])((com.spire.presentation.packages.sprtyo[])(recoveredValue54));
         } else {
            java.lang.Object recoveredValue61 = ((com.spire.presentation.packages.sprvz)(arg0)).spr_u232C__u00A9_((int)(recoveredValue57));
            com.spire.presentation.packages.sprqrba recoveredValue62 = (com.spire.presentation.packages.sprqrba)((java.lang.Object)(recoveredValue61));
            com.spire.presentation.packages.sprqrba recoveredValue63 = recoveredValue62;
            com.spire.presentation.packages.sprvuba recoveredValue64 = ((com.spire.presentation.packages.sprqrba)(recoveredValue62)).spr_u2550__u2109_();
            com.spire.presentation.packages.sprvuba recoveredValue65 = recoveredValue64;
            com.spire.presentation.packages.sprtyo recoveredValue67 = new com.spire.presentation.packages.sprtyo();
            com.spire.presentation.packages.sprtyo recoveredValue68 = recoveredValue67;
            int recoveredValue69 = ((com.spire.presentation.packages.sprvuba)(recoveredValue65)).spr_u2593__u00AC_();
            int recoveredValue70 = recoveredValue69;
            int recoveredValue71 = 0;
            int recoveredValue72 = (int)(recoveredValue71);
            int recoveredValue73 = (int)(0);
            looprecoveredValue74: while (true) {
               if (recoveredValue73 >= recoveredValue70) {
                  int recoveredValue75 = recoveredValue57 + (1);
                  ((java.lang.Object[])(recoveredValue54))[recoveredValue57] = recoveredValue68;
                  com.spire.presentation.packages.sprqrba recoveredValue76 = (com.spire.presentation.packages.sprqrba)(recoveredValue63);
                  int recoveredValue77 = (int)(recoveredValue75);
                  int recoveredValue78 = (int)(recoveredValue75);
                  recoveredValue56 = recoveredValue76;
                  recoveredValue57 = recoveredValue77;
                  recoveredValue58 = recoveredValue78;
                  continue looprecoveredValue59;
               } else {
                  int recoveredValue79 = ((com.spire.presentation.packages.sprwvn)(recoveredValue18)).size();
                  java.lang.String recoveredValue95;
                  joinrecoveredValue80: {
            if (recoveredValue79 != 0) {
                     java.lang.Object recoveredValue81 = ((com.spire.presentation.packages.sprwvn)(recoveredValue18)).get((int)(recoveredValue72));
                     com.spire.presentation.packages.sprfnba recoveredValue82 = (com.spire.presentation.packages.sprfnba)((java.lang.Object)(recoveredValue81));
                     com.spire.presentation.packages.sprfnba recoveredValue83 = recoveredValue82;
                     if ((recoveredValue22 ? 1 : 0) != 0) {
                        java.lang.Object recoveredValue84 = ((com.spire.presentation.packages.sprfnba)(recoveredValue83)).spr_u00A9__u2018_();
                        java.lang.String recoveredValue85 = com.spire.presentation.packages.sprilba.spr_u224B__u2102_((java.lang.Object)(recoveredValue84), (java.lang.String)(recoveredValue50), (boolean)(((recoveredValue51 & 1) != 0)));
                        java.lang.String recoveredValue86 = recoveredValue85;
                        recoveredValue95 = (java.lang.String)(recoveredValue86);
                        break joinrecoveredValue80;
                     } else {
                        java.lang.Object recoveredValue88 = ((com.spire.presentation.packages.sprfnba)(recoveredValue83)).spr_u00A9__u2018_();
                        java.lang.String recoveredValue89 = com.spire.presentation.packages.sprquba.spr_u2513__u2103_((com.spire.presentation.packages.sprdmba)(recoveredValue6), (java.lang.Object)(recoveredValue88));
                        java.lang.String recoveredValue90 = recoveredValue89;
                        recoveredValue95 = (java.lang.String)(recoveredValue90);
                        break joinrecoveredValue80;
                     }
                  } else {
                     java.lang.String recoveredValue92 = "1";
                     java.lang.String recoveredValue93 = recoveredValue92;
                     recoveredValue95 = (java.lang.String)(recoveredValue93);
                     break joinrecoveredValue80;
                  }
                  }
                  boolean recoveredValue96 = ((com.spire.presentation.packages.sprtyo)(recoveredValue68)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue95));
                  joinrecoveredValue97: {
            if ((recoveredValue96 ? 1 : 0) != 0) {
                     
                     break joinrecoveredValue97;
                  } else {
                     com.spire.presentation.packages.sprwvn recoveredValue100 = new com.spire.presentation.packages.sprwvn();
                     ((com.spire.presentation.packages.sprtyo)(recoveredValue68)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue95), (java.lang.Object)(recoveredValue100));
                     
                     break joinrecoveredValue97;
                  }
                  }
                  com.spire.presentation.packages.sprwka recoveredValue102 = ((com.spire.presentation.packages.sprvuba)(recoveredValue65)).spr_u2534_((int)(recoveredValue57));
                  com.spire.presentation.packages.sprciba recoveredValue103 = ((com.spire.presentation.packages.sprwka)(recoveredValue102)).spr_u2554__u2026_();
                  com.spire.presentation.packages.sprciba recoveredValue104 = com.spire.presentation.packages.sprciba.spr_u203C_;
                  joinrecoveredValue105: {
            if (((java.lang.Object)(recoveredValue103)) == ((java.lang.Object)(recoveredValue104))) {
                     
                     break joinrecoveredValue105;
                  } else {
                     com.spire.presentation.packages.sprwka recoveredValue107 = ((com.spire.presentation.packages.sprvuba)(recoveredValue65)).spr_u2534_((int)(recoveredValue72));
                     double recoveredValue108 = ((com.spire.presentation.packages.sprwka)(recoveredValue107)).spr_u215F__u2026_();
                     double recoveredValue109 = recoveredValue108;
                     java.lang.Object recoveredValue110 = ((com.spire.presentation.packages.sprtyo)(recoveredValue68)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue95));
                     com.spire.presentation.packages.sprwvn recoveredValue111 = (com.spire.presentation.packages.sprwvn)((java.lang.Object)(recoveredValue110));
                     com.spire.presentation.packages.sprwvn recoveredValue112 = (com.spire.presentation.packages.sprwvn)((java.lang.Object)(recoveredValue111));
                     java.lang.Double recoveredValue113 = java.lang.Double.valueOf((double)(recoveredValue109));
                     boolean recoveredValue114 = ((com.spire.presentation.packages.sprwvn)(recoveredValue112)).add((java.lang.Object)(recoveredValue113));
                     
                     break joinrecoveredValue105;
                  }
                  }
                  int recoveredValue116 = recoveredValue72 + (1);
                  int recoveredValue117 = (int)(recoveredValue116);
                  int recoveredValue118 = (int)(recoveredValue116);
                  recoveredValue72 = recoveredValue117;
                  recoveredValue73 = recoveredValue118;
                  continue looprecoveredValue74;
               }
            }
         }
      }
   }

   private static com.spire.presentation.packages.sprsuja spr_u250C__u2103_(com.spire.presentation.packages.sprxaa arg0, com.spire.presentation.packages.sprqrba arg1, float arg2, float arg3, float arg4, com.spire.presentation.packages.sprpeja arg5, double arg6, double arg7, java.lang.Double[] arg8, java.lang.Double[] arg9, java.lang.Object[] arg10, java.lang.String arg11) {
      if (arg9 == null) {
         com.spire.presentation.packages.sprsuja recoveredValue0 = com.spire.presentation.packages.sprsuja.spr_u2518__u25A0_();
         return (com.spire.presentation.packages.sprsuja)(recoveredValue0);
      } else {
         int recoveredValue1 = arg9.length;
         if (recoveredValue1 <= 0) {
            com.spire.presentation.packages.sprsuja recoveredValue2 = com.spire.presentation.packages.sprsuja.spr_u2518__u25A0_();
            return (com.spire.presentation.packages.sprsuja)(recoveredValue2);
         } else {
            if (!(arg8 != null)) {
               com.spire.presentation.packages.sprsuja recoveredValue3 = com.spire.presentation.packages.sprsuja.spr_u2518__u25A0_();
               return (com.spire.presentation.packages.sprsuja)(recoveredValue3);
            }
            java.lang.Double recoveredValue4 = arg8[3];
            double recoveredValue5 = ((java.lang.Double)(recoveredValue4)).doubleValue();
            double recoveredValue6 = recoveredValue5;
            double recoveredValue7 = (recoveredValue6 - arg7);
            float recoveredValue8 = (float)(recoveredValue7);
            double recoveredValue9 = (arg6 - arg7);
            float recoveredValue10 = (float)(recoveredValue9);
            float recoveredValue11 = (recoveredValue8 / recoveredValue10);
            int recoveredValue12 = ((com.spire.presentation.packages.sprpeja)(arg5)).spr_u2525__uFEFF__u2014_();
            float recoveredValue13 = (float)(recoveredValue12);
            float recoveredValue14 = (recoveredValue11 * recoveredValue13);
            float recoveredValue15 = (arg2 - recoveredValue14);
            float recoveredValue16 = recoveredValue15;
            java.lang.Double recoveredValue17 = arg8[1];
            double recoveredValue18 = ((java.lang.Double)(recoveredValue17)).doubleValue();
            double recoveredValue19 = recoveredValue18;
            double recoveredValue20 = (recoveredValue19 - arg7);
            float recoveredValue21 = (float)(recoveredValue20);
            double recoveredValue22 = (arg6 - arg7);
            float recoveredValue23 = (float)(recoveredValue22);
            float recoveredValue24 = (recoveredValue21 / recoveredValue23);
            int recoveredValue25 = ((com.spire.presentation.packages.sprpeja)(arg5)).spr_u2525__uFEFF__u2014_();
            float recoveredValue26 = (float)(recoveredValue25);
            float recoveredValue27 = (recoveredValue24 * recoveredValue26);
            float recoveredValue28 = (arg2 - recoveredValue27);
            float recoveredValue29 = recoveredValue28;
            java.lang.Double recoveredValue30 = arg8[2];
            double recoveredValue31 = ((java.lang.Double)(recoveredValue30)).doubleValue();
            double recoveredValue32 = recoveredValue31;
            double recoveredValue33 = (recoveredValue32 - arg7);
            float recoveredValue34 = (float)(recoveredValue33);
            double recoveredValue35 = (arg6 - arg7);
            float recoveredValue36 = (float)(recoveredValue35);
            float recoveredValue37 = (recoveredValue34 / recoveredValue36);
            int recoveredValue38 = ((com.spire.presentation.packages.sprpeja)(arg5)).spr_u2525__uFEFF__u2014_();
            float recoveredValue39 = (float)(recoveredValue38);
            float recoveredValue40 = (recoveredValue37 * recoveredValue39);
            float recoveredValue41 = (arg2 - recoveredValue40);
            float recoveredValue42 = recoveredValue41;
            com.spire.presentation.packages.sprgeja recoveredValue45 = new com.spire.presentation.packages.sprgeja((float)(arg3), (float)(recoveredValue29), (float)(arg4), (float)(((recoveredValue16 - recoveredValue29))));
            com.spire.presentation.packages.sprgeja recoveredValue46 = recoveredValue45;
            com.spire.presentation.packages.sprwoba recoveredValue47 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u251C__u2103_();
            ((com.spire.presentation.packages.sprwoba)(recoveredValue47)).spr_u257B__u3004_((com.spire.presentation.packages.sprgeja)(recoveredValue46));
            com.spire.presentation.packages.sprsuja recoveredValue49 = new com.spire.presentation.packages.sprsuja((float)(arg3), (float)(recoveredValue16));
            com.spire.presentation.packages.sprsuja recoveredValue50 = recoveredValue49;
            com.spire.presentation.packages.sprsuja recoveredValue53 = new com.spire.presentation.packages.sprsuja((float)(((arg3 + arg4))), (float)(recoveredValue16));
            com.spire.presentation.packages.sprsuja recoveredValue54 = recoveredValue53;
            com.spire.presentation.packages.sprsuja recoveredValue56 = new com.spire.presentation.packages.sprsuja((float)(arg3), (float)(recoveredValue29));
            com.spire.presentation.packages.sprsuja recoveredValue57 = recoveredValue56;
            com.spire.presentation.packages.sprsuja recoveredValue60 = new com.spire.presentation.packages.sprsuja((float)(((arg3 + arg4))), (float)(recoveredValue29));
            com.spire.presentation.packages.sprsuja recoveredValue61 = recoveredValue60;
            com.spire.presentation.packages.sprsuja recoveredValue63 = new com.spire.presentation.packages.sprsuja((float)(arg3), (float)(recoveredValue42));
            com.spire.presentation.packages.sprsuja recoveredValue64 = recoveredValue63;
            com.spire.presentation.packages.sprsuja recoveredValue67 = new com.spire.presentation.packages.sprsuja((float)(((arg3 + arg4))), (float)(recoveredValue42));
            com.spire.presentation.packages.sprsuja recoveredValue68 = recoveredValue67;
            com.spire.presentation.packages.sprwoba recoveredValue69 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u251C__u2103_();
            boolean recoveredValue70 = ((com.spire.presentation.packages.sprwoba)(recoveredValue69)).spr_u2518__u3004_();
            com.spire.presentation.packages.sprmqja recoveredValue80;
            joinrecoveredValue71: {
      if ((recoveredValue70 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprwoba recoveredValue72 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u251C__u2103_();
               com.spire.presentation.packages.sprmqja recoveredValue73 = ((com.spire.presentation.packages.sprwoba)(recoveredValue72)).spr_u203C__u2026_();
               com.spire.presentation.packages.sprmqja recoveredValue74 = recoveredValue73;
               recoveredValue80 = (com.spire.presentation.packages.sprmqja)(recoveredValue74);
               break joinrecoveredValue71;
            } else {
               com.spire.presentation.packages.sprwoba recoveredValue76 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u251C__u2103_();
               com.spire.presentation.packages.sprmqja recoveredValue77 = ((com.spire.presentation.packages.sprwoba)(recoveredValue76)).spr_u253B__u2026_();
               com.spire.presentation.packages.sprmqja recoveredValue78 = recoveredValue77;
               recoveredValue80 = (com.spire.presentation.packages.sprmqja)(recoveredValue78);
               break joinrecoveredValue71;
            }
            }
            com.spire.presentation.packages.sprpgja recoveredValue82 = new com.spire.presentation.packages.sprpgja((com.spire.presentation.packages.sprmqja)(recoveredValue80));
            com.spire.presentation.packages.sprpgja recoveredValue83 = recoveredValue82;
            com.spire.presentation.packages.sprsnba recoveredValue84 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2510__u2103_();
            boolean recoveredValue85 = ((com.spire.presentation.packages.sprsnba)(recoveredValue84)).spr_u2579__u00B6_();
            com.spire.presentation.packages.sprfvja recoveredValue127;
            joinrecoveredValue86: {
      if ((recoveredValue85 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprfvja recoveredValue92 = new com.spire.presentation.packages.sprfvja((com.spire.presentation.packages.sprmqja)((((com.spire.presentation.packages.sprsnba)((((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2510__u2103_()))).spr_u224C__u00B6_())), (float)((((com.spire.presentation.packages.sprsnba)((((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2510__u2103_()))).spr_u222B__u00AC_())));
               com.spire.presentation.packages.sprfvja recoveredValue93 = recoveredValue92;
               recoveredValue127 = (com.spire.presentation.packages.sprfvja)(recoveredValue93);
               break joinrecoveredValue86;
            } else {
               int recoveredValue95 = ((com.spire.presentation.packages.sprmqja)(recoveredValue80)).spr_u201D__u233E__uFEFF__u2014_();
               int recoveredValue96 = (recoveredValue95 - 50);
               int recoveredValue102;
               joinrecoveredValue97: {
         if (recoveredValue96 >= 0) {
                  int recoveredValue98 = ((com.spire.presentation.packages.sprmqja)(recoveredValue80)).spr_u201D__u233E__uFEFF__u2014_();
                  int recoveredValue99 = (recoveredValue98 - 50);
                  recoveredValue102 = (int)(recoveredValue99);
                  break joinrecoveredValue97;
               } else {
                  recoveredValue102 = (int)(0);
                  break joinrecoveredValue97;
               }
               }
               int recoveredValue103 = ((com.spire.presentation.packages.sprmqja)(recoveredValue80)).spr_u2156__u233C__uFEFF__u2014_();
               int recoveredValue104 = (recoveredValue103 - 50);
               int recoveredValue110;
               joinrecoveredValue105: {
         if (recoveredValue104 >= 0) {
                  int recoveredValue106 = ((com.spire.presentation.packages.sprmqja)(recoveredValue80)).spr_u2156__u233C__uFEFF__u2014_();
                  int recoveredValue107 = (recoveredValue106 - 50);
                  recoveredValue110 = (int)(recoveredValue107);
                  break joinrecoveredValue105;
               } else {
                  recoveredValue110 = (int)(0);
                  break joinrecoveredValue105;
               }
               }
               int recoveredValue111 = ((com.spire.presentation.packages.sprmqja)(recoveredValue80)).spr_u2018__u233E__uFEFF__u2014_();
               int recoveredValue112 = (recoveredValue111 - 50);
               int recoveredValue118;
               joinrecoveredValue113: {
         if (recoveredValue112 >= 0) {
                  int recoveredValue114 = ((com.spire.presentation.packages.sprmqja)(recoveredValue80)).spr_u2018__u233E__uFEFF__u2014_();
                  int recoveredValue115 = (recoveredValue114 - 50);
                  recoveredValue118 = (int)(recoveredValue115);
                  break joinrecoveredValue113;
               } else {
                  recoveredValue118 = (int)(0);
                  break joinrecoveredValue113;
               }
               }
               com.spire.presentation.packages.sprmqja recoveredValue119 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(255), (int)(recoveredValue102), (int)(recoveredValue110), (int)(recoveredValue118));
               com.spire.presentation.packages.sprmqja recoveredValue120 = recoveredValue119;
               com.spire.presentation.packages.sprfvja recoveredValue124 = new com.spire.presentation.packages.sprfvja((com.spire.presentation.packages.sprmqja)(recoveredValue120), (float)((((com.spire.presentation.packages.sprsnba)((((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2510__u2103_()))).spr_u222B__u00AC_())));
               com.spire.presentation.packages.sprfvja recoveredValue125 = recoveredValue124;
               recoveredValue127 = (com.spire.presentation.packages.sprfvja)(recoveredValue125);
               break joinrecoveredValue86;
            }
            }
            com.spire.presentation.packages.sprdrja recoveredValue129 = new com.spire.presentation.packages.sprdrja();
            com.spire.presentation.packages.sprdrja recoveredValue130 = recoveredValue129;
            com.spire.presentation.packages.sprsuja[] recoveredValue131 = new com.spire.presentation.packages.sprsuja[5];
            com.spire.presentation.packages.sprsuja[] recoveredValue132 = recoveredValue131;
            ((java.lang.Object[])(recoveredValue132))[0] = recoveredValue50;
            ((java.lang.Object[])(recoveredValue132))[1] = recoveredValue54;
            ((java.lang.Object[])(recoveredValue132))[2] = recoveredValue61;
            ((java.lang.Object[])(recoveredValue132))[3] = recoveredValue57;
            ((java.lang.Object[])(recoveredValue132))[4] = recoveredValue50;
            ((com.spire.presentation.packages.sprdrja)(recoveredValue130)).spr_u257D__u2519_((com.spire.presentation.packages.sprsuja[])(recoveredValue132));
            ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue127), (com.spire.presentation.packages.sprdrja)(recoveredValue130));
            ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u258E__u00A7_((com.spire.presentation.packages.sprfvja)(recoveredValue127), (com.spire.presentation.packages.sprsuja)(recoveredValue64), (com.spire.presentation.packages.sprsuja)(recoveredValue68));
            java.lang.Object[] recoveredValue133 = new java.lang.Object[5];
            java.lang.Object[] recoveredValue134 = recoveredValue133;
            java.lang.Double recoveredValue135 = java.lang.Double.valueOf((double)(recoveredValue6));
            ((java.lang.Object[])(recoveredValue134))[0] = recoveredValue135;
            ((java.lang.Object[])(recoveredValue134))[1] = recoveredValue50;
            ((java.lang.Object[])(recoveredValue134))[2] = recoveredValue54;
            ((java.lang.Object[])(recoveredValue134))[3] = arg1;
            ((java.lang.Object[])(recoveredValue134))[4] = arg11;
            com.spire.presentation.packages.sprrja recoveredValue136 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2593__u00A7_();
            int recoveredValue137 = ((com.spire.presentation.packages.sprrja)(recoveredValue136)).spr_u2593__u00AC_();
            ((java.lang.Object[])(arg10))[recoveredValue137] = recoveredValue134;
            java.lang.Object[] recoveredValue138 = new java.lang.Object[5];
            java.lang.Object[] recoveredValue139 = recoveredValue138;
            java.lang.Double recoveredValue140 = java.lang.Double.valueOf((double)(recoveredValue32));
            ((java.lang.Object[])(recoveredValue139))[0] = recoveredValue140;
            ((java.lang.Object[])(recoveredValue139))[1] = recoveredValue64;
            ((java.lang.Object[])(recoveredValue139))[2] = recoveredValue68;
            ((java.lang.Object[])(recoveredValue139))[3] = arg1;
            ((java.lang.Object[])(recoveredValue139))[4] = arg11;
            com.spire.presentation.packages.sprrja recoveredValue141 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2593__u00A7_();
            int recoveredValue142 = ((com.spire.presentation.packages.sprrja)(recoveredValue141)).spr_u2593__u00AC_();
            int recoveredValue143 = (recoveredValue142 + 1);
            ((java.lang.Object[])(arg10))[recoveredValue143] = recoveredValue139;
            java.lang.Object[] recoveredValue144 = new java.lang.Object[5];
            java.lang.Object[] recoveredValue145 = recoveredValue144;
            java.lang.Double recoveredValue146 = java.lang.Double.valueOf((double)(recoveredValue19));
            ((java.lang.Object[])(recoveredValue145))[0] = recoveredValue146;
            ((java.lang.Object[])(recoveredValue145))[1] = recoveredValue57;
            ((java.lang.Object[])(recoveredValue145))[2] = recoveredValue61;
            ((java.lang.Object[])(recoveredValue145))[3] = arg1;
            ((java.lang.Object[])(recoveredValue145))[4] = arg11;
            com.spire.presentation.packages.sprrja recoveredValue147 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2593__u00A7_();
            int recoveredValue148 = ((com.spire.presentation.packages.sprrja)(recoveredValue147)).spr_u2593__u00AC_();
            int recoveredValue149 = (recoveredValue148 + 2);
            ((java.lang.Object[])(arg10))[recoveredValue149] = recoveredValue145;
            float recoveredValue150 = (arg4 / 3.0F);
            float recoveredValue151 = recoveredValue150;
            float recoveredValue152 = (arg4 / 2.0F);
            float recoveredValue153 = (arg3 + recoveredValue152);
            float recoveredValue154 = recoveredValue153;
            java.lang.Double recoveredValue155 = arg8[1];
            double recoveredValue156 = ((java.lang.Double)(recoveredValue155)).doubleValue();
            java.lang.Double recoveredValue157 = arg8[3];
            double recoveredValue158 = ((java.lang.Double)(recoveredValue157)).doubleValue();
            double recoveredValue159 = (recoveredValue156 - recoveredValue158);
            double recoveredValue160 = recoveredValue159;
            java.lang.Double recoveredValue161 = arg8[1];
            double recoveredValue162 = ((java.lang.Double)(recoveredValue161)).doubleValue();
            double recoveredValue163 = (recoveredValue160 * 1.5D);
            double recoveredValue164 = (recoveredValue162 + recoveredValue163);
            double recoveredValue165 = recoveredValue164;
            java.lang.Double recoveredValue166 = arg8[3];
            double recoveredValue167 = ((java.lang.Double)(recoveredValue166)).doubleValue();
            double recoveredValue168 = (recoveredValue160 * 1.5D);
            double recoveredValue169 = (recoveredValue167 - recoveredValue168);
            double recoveredValue170 = recoveredValue169;
            double recoveredValue171 = -1.7976931348623157e+308D;
            double recoveredValue172 = 1.7976931348623157e+308D;
            double recoveredValue173 = 0.0D;
            int recoveredValue174 = 0;
            double recoveredValue175 = (double)(recoveredValue171);
            double recoveredValue176 = (double)(recoveredValue173);
            int recoveredValue177 = (int)(recoveredValue174);
            int recoveredValue178 = (int)(0);
            looprecoveredValue179: while (true) {
               int recoveredValue180 = arg9.length;
               if (recoveredValue178 >= recoveredValue180) {
                  int recoveredValue181 = 0;
                  double recoveredValue182 = (double)(recoveredValue172);
                  int recoveredValue183 = (int)(recoveredValue181);
                  int recoveredValue184 = (int)(0);
                  looprecoveredValue185: while (true) {
                     int recoveredValue186 = arg9.length;
                     if (recoveredValue184 >= recoveredValue186) {
                        int recoveredValue187 = (recoveredValue175 > -1.7976931348623157e+308D ? 1 : recoveredValue175 == -1.7976931348623157e+308D ? 0 : -1);
                        java.lang.Object[] recoveredValue249;
                        com.spire.presentation.packages.sprdrja recoveredValue250;
                        com.spire.presentation.packages.sprsuja[] recoveredValue251;
                        joinrecoveredValue188: {
                  if (recoveredValue187 == 0) {
                           java.lang.Double recoveredValue189 = java.lang.Double.valueOf((double)(recoveredValue19));
                           int recoveredValue190 = com.spire.presentation.packages.sprvvja.spr_u2440__u2531_((java.lang.Object[])(arg9), (java.lang.Object)(recoveredValue189));
                           java.lang.Object[] recoveredValue207;
                           joinrecoveredValue191: {
                     if (recoveredValue190 < 0) {
                              recoveredValue207 = (java.lang.Object[])(recoveredValue145);
                              break joinrecoveredValue191;
                           } else {
                              java.lang.Object[] recoveredValue193 = new java.lang.Object[5];
                              java.lang.Object[] recoveredValue194 = recoveredValue193;
                              java.lang.Double recoveredValue195 = java.lang.Double.valueOf((double)(recoveredValue19));
                              ((java.lang.Object[])(recoveredValue194))[0] = recoveredValue195;
                              com.spire.presentation.packages.sprsuja recoveredValue199 = new com.spire.presentation.packages.sprsuja((float)(((recoveredValue154 - ((recoveredValue151 / 2.0F))))), (float)(recoveredValue29));
                              ((java.lang.Object[])(recoveredValue194))[1] = recoveredValue199;
                              com.spire.presentation.packages.sprsuja recoveredValue203 = new com.spire.presentation.packages.sprsuja((float)(((recoveredValue154 + ((recoveredValue151 / 2.0F))))), (float)(recoveredValue29));
                              ((java.lang.Object[])(recoveredValue194))[2] = recoveredValue203;
                              ((java.lang.Object[])(recoveredValue194))[3] = arg1;
                              ((java.lang.Object[])(recoveredValue194))[4] = arg11;
                              java.lang.Double recoveredValue204 = java.lang.Double.valueOf((double)(recoveredValue19));
                              int recoveredValue205 = com.spire.presentation.packages.sprvvja.spr_u2440__u2531_((java.lang.Object[])(arg9), (java.lang.Object)(recoveredValue204));
                              ((java.lang.Object[])(arg10))[recoveredValue205] = recoveredValue194;
                              recoveredValue207 = (java.lang.Object[])(recoveredValue194);
                              break joinrecoveredValue191;
                           }
                           }
                           recoveredValue249 = (java.lang.Object[])(recoveredValue207);
                  recoveredValue250 = (com.spire.presentation.packages.sprdrja)(recoveredValue130);
                  recoveredValue251 = (com.spire.presentation.packages.sprsuja[])(recoveredValue132);
                           break joinrecoveredValue188;
                        } else {
                           double recoveredValue209 = (recoveredValue175 - arg7);
                           float recoveredValue210 = (float)(recoveredValue209);
                           double recoveredValue211 = (arg6 - arg7);
                           float recoveredValue212 = (float)(recoveredValue211);
                           float recoveredValue213 = (recoveredValue210 / recoveredValue212);
                           int recoveredValue214 = ((com.spire.presentation.packages.sprpeja)(arg5)).spr_u2525__uFEFF__u2014_();
                           float recoveredValue215 = (float)(recoveredValue214);
                           float recoveredValue216 = (recoveredValue213 * recoveredValue215);
                           float recoveredValue217 = (arg2 - recoveredValue216);
                           float recoveredValue218 = recoveredValue217;
                           com.spire.presentation.packages.sprdrja recoveredValue220 = new com.spire.presentation.packages.sprdrja();
                           com.spire.presentation.packages.sprdrja recoveredValue221 = recoveredValue220;
                           com.spire.presentation.packages.sprsuja[] recoveredValue222 = new com.spire.presentation.packages.sprsuja[2];
                           com.spire.presentation.packages.sprsuja[] recoveredValue223 = recoveredValue222;
                           com.spire.presentation.packages.sprsuja recoveredValue227 = new com.spire.presentation.packages.sprsuja((float)(((recoveredValue154 - ((recoveredValue151 / 2.0F))))), (float)(recoveredValue218));
                           ((java.lang.Object[])(recoveredValue223))[0] = recoveredValue227;
                           com.spire.presentation.packages.sprsuja recoveredValue231 = new com.spire.presentation.packages.sprsuja((float)(((recoveredValue154 + ((recoveredValue151 / 2.0F))))), (float)(recoveredValue218));
                           ((java.lang.Object[])(recoveredValue223))[1] = recoveredValue231;
                           ((com.spire.presentation.packages.sprdrja)(recoveredValue221)).spr_u257D__u2519_((com.spire.presentation.packages.sprsuja[])(recoveredValue223));
                           ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue127), (com.spire.presentation.packages.sprdrja)(recoveredValue221));
                           java.lang.Object[] recoveredValue232 = new java.lang.Object[5];
                           java.lang.Object[] recoveredValue233 = recoveredValue232;
                           java.lang.Double recoveredValue234 = java.lang.Double.valueOf((double)(recoveredValue175));
                           ((java.lang.Object[])(recoveredValue233))[0] = recoveredValue234;
                           com.spire.presentation.packages.sprsuja recoveredValue235 = recoveredValue223[0];
                           ((java.lang.Object[])(recoveredValue233))[1] = recoveredValue235;
                           com.spire.presentation.packages.sprsuja recoveredValue236 = recoveredValue223[1];
                           ((java.lang.Object[])(recoveredValue233))[2] = recoveredValue236;
                           ((java.lang.Object[])(recoveredValue233))[3] = arg1;
                           ((java.lang.Object[])(recoveredValue233))[4] = arg11;
                           java.lang.Double recoveredValue237 = java.lang.Double.valueOf((double)(recoveredValue175));
                           int recoveredValue238 = com.spire.presentation.packages.sprvvja.spr_u2440__u2531_((java.lang.Object[])(arg9), (java.lang.Object)(recoveredValue237));
                           ((java.lang.Object[])(arg10))[recoveredValue238] = recoveredValue233;
                           com.spire.presentation.packages.sprdrja recoveredValue240 = new com.spire.presentation.packages.sprdrja();
                           com.spire.presentation.packages.sprdrja recoveredValue241 = recoveredValue240;
                           com.spire.presentation.packages.sprsuja[] recoveredValue242 = new com.spire.presentation.packages.sprsuja[2];
                           com.spire.presentation.packages.sprsuja[] recoveredValue243 = recoveredValue242;
                           com.spire.presentation.packages.sprsuja recoveredValue245 = new com.spire.presentation.packages.sprsuja((float)(recoveredValue154), (float)(recoveredValue218));
                           ((java.lang.Object[])(recoveredValue243))[0] = recoveredValue245;
                           com.spire.presentation.packages.sprsuja recoveredValue247 = new com.spire.presentation.packages.sprsuja((float)(recoveredValue154), (float)(recoveredValue29));
                           ((java.lang.Object[])(recoveredValue243))[1] = recoveredValue247;
                           ((com.spire.presentation.packages.sprdrja)(recoveredValue241)).spr_u257D__u2519_((com.spire.presentation.packages.sprsuja[])(recoveredValue243));
                           ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue127), (com.spire.presentation.packages.sprdrja)(recoveredValue241));
                           recoveredValue249 = (java.lang.Object[])(recoveredValue233);
                  recoveredValue250 = (com.spire.presentation.packages.sprdrja)(recoveredValue241);
                  recoveredValue251 = (com.spire.presentation.packages.sprsuja[])(recoveredValue243);
                           break joinrecoveredValue188;
                        }
                        }
                        int recoveredValue252 = (recoveredValue182 > 1.7976931348623157e+308D ? 1 : recoveredValue182 == 1.7976931348623157e+308D ? 0 : -1);
                        java.lang.Object[] recoveredValue311;
                        com.spire.presentation.packages.sprdrja recoveredValue312;
                        com.spire.presentation.packages.sprsuja[] recoveredValue313;
                        joinrecoveredValue253: {
                  if (recoveredValue252 == 0) {
                           java.lang.Double recoveredValue254 = java.lang.Double.valueOf((double)(recoveredValue6));
                           int recoveredValue255 = com.spire.presentation.packages.sprvvja.spr_u2440__u2531_((java.lang.Object[])(arg9), (java.lang.Object)(recoveredValue254));
                           if (recoveredValue255 < 0) {
                              recoveredValue311 = (java.lang.Object[])(recoveredValue249);
                  recoveredValue312 = (com.spire.presentation.packages.sprdrja)(recoveredValue250);
                  recoveredValue313 = (com.spire.presentation.packages.sprsuja[])(recoveredValue251);
                              break joinrecoveredValue253;
                           } else {
                              java.lang.Object[] recoveredValue257 = new java.lang.Object[5];
                              java.lang.Object[] recoveredValue258 = recoveredValue257;
                              java.lang.Double recoveredValue259 = java.lang.Double.valueOf((double)(recoveredValue6));
                              ((java.lang.Object[])(recoveredValue258))[0] = recoveredValue259;
                              com.spire.presentation.packages.sprsuja recoveredValue263 = new com.spire.presentation.packages.sprsuja((float)(((recoveredValue154 - ((recoveredValue151 / 2.0F))))), (float)(recoveredValue16));
                              ((java.lang.Object[])(recoveredValue258))[1] = recoveredValue263;
                              com.spire.presentation.packages.sprsuja recoveredValue267 = new com.spire.presentation.packages.sprsuja((float)(((recoveredValue154 + ((recoveredValue151 / 2.0F))))), (float)(recoveredValue16));
                              ((java.lang.Object[])(recoveredValue258))[2] = recoveredValue267;
                              ((java.lang.Object[])(recoveredValue258))[3] = arg1;
                              ((java.lang.Object[])(recoveredValue258))[4] = arg11;
                              java.lang.Double recoveredValue268 = java.lang.Double.valueOf((double)(recoveredValue6));
                              int recoveredValue269 = com.spire.presentation.packages.sprvvja.spr_u2440__u2531_((java.lang.Object[])(arg9), (java.lang.Object)(recoveredValue268));
                              ((java.lang.Object[])(arg10))[recoveredValue269] = recoveredValue258;
                              recoveredValue311 = (java.lang.Object[])(recoveredValue258);
                  recoveredValue312 = (com.spire.presentation.packages.sprdrja)(recoveredValue250);
                  recoveredValue313 = (com.spire.presentation.packages.sprsuja[])(recoveredValue251);
                              break joinrecoveredValue253;
                           }
                        } else {
                           double recoveredValue271 = (recoveredValue182 - arg7);
                           float recoveredValue272 = (float)(recoveredValue271);
                           double recoveredValue273 = (arg6 - arg7);
                           float recoveredValue274 = (float)(recoveredValue273);
                           float recoveredValue275 = (recoveredValue272 / recoveredValue274);
                           int recoveredValue276 = ((com.spire.presentation.packages.sprpeja)(arg5)).spr_u2525__uFEFF__u2014_();
                           float recoveredValue277 = (float)(recoveredValue276);
                           float recoveredValue278 = (recoveredValue275 * recoveredValue277);
                           float recoveredValue279 = (arg2 - recoveredValue278);
                           float recoveredValue280 = recoveredValue279;
                           com.spire.presentation.packages.sprdrja recoveredValue282 = new com.spire.presentation.packages.sprdrja();
                           com.spire.presentation.packages.sprdrja recoveredValue283 = recoveredValue282;
                           com.spire.presentation.packages.sprsuja[] recoveredValue284 = new com.spire.presentation.packages.sprsuja[2];
                           com.spire.presentation.packages.sprsuja[] recoveredValue285 = recoveredValue284;
                           com.spire.presentation.packages.sprsuja recoveredValue289 = new com.spire.presentation.packages.sprsuja((float)(((recoveredValue154 - ((recoveredValue151 / 2.0F))))), (float)(recoveredValue280));
                           ((java.lang.Object[])(recoveredValue285))[0] = recoveredValue289;
                           com.spire.presentation.packages.sprsuja recoveredValue293 = new com.spire.presentation.packages.sprsuja((float)(((recoveredValue154 + ((recoveredValue151 / 2.0F))))), (float)(recoveredValue280));
                           ((java.lang.Object[])(recoveredValue285))[1] = recoveredValue293;
                           ((com.spire.presentation.packages.sprdrja)(recoveredValue283)).spr_u257D__u2519_((com.spire.presentation.packages.sprsuja[])(recoveredValue285));
                           ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue127), (com.spire.presentation.packages.sprdrja)(recoveredValue283));
                           java.lang.Object[] recoveredValue294 = new java.lang.Object[5];
                           java.lang.Object[] recoveredValue295 = recoveredValue294;
                           java.lang.Double recoveredValue296 = java.lang.Double.valueOf((double)(recoveredValue182));
                           ((java.lang.Object[])(recoveredValue295))[0] = recoveredValue296;
                           com.spire.presentation.packages.sprsuja recoveredValue297 = recoveredValue285[0];
                           ((java.lang.Object[])(recoveredValue295))[1] = recoveredValue297;
                           com.spire.presentation.packages.sprsuja recoveredValue298 = recoveredValue285[1];
                           ((java.lang.Object[])(recoveredValue295))[2] = recoveredValue298;
                           ((java.lang.Object[])(recoveredValue295))[3] = arg1;
                           ((java.lang.Object[])(recoveredValue295))[4] = arg11;
                           java.lang.Double recoveredValue299 = java.lang.Double.valueOf((double)(recoveredValue182));
                           int recoveredValue300 = com.spire.presentation.packages.sprvvja.spr_u2440__u2531_((java.lang.Object[])(arg9), (java.lang.Object)(recoveredValue299));
                           ((java.lang.Object[])(arg10))[recoveredValue300] = recoveredValue295;
                           com.spire.presentation.packages.sprdrja recoveredValue302 = new com.spire.presentation.packages.sprdrja();
                           com.spire.presentation.packages.sprdrja recoveredValue303 = recoveredValue302;
                           com.spire.presentation.packages.sprsuja[] recoveredValue304 = new com.spire.presentation.packages.sprsuja[2];
                           com.spire.presentation.packages.sprsuja[] recoveredValue305 = recoveredValue304;
                           com.spire.presentation.packages.sprsuja recoveredValue307 = new com.spire.presentation.packages.sprsuja((float)(recoveredValue154), (float)(recoveredValue280));
                           ((java.lang.Object[])(recoveredValue305))[0] = recoveredValue307;
                           com.spire.presentation.packages.sprsuja recoveredValue309 = new com.spire.presentation.packages.sprsuja((float)(recoveredValue154), (float)(recoveredValue16));
                           ((java.lang.Object[])(recoveredValue305))[1] = recoveredValue309;
                           ((com.spire.presentation.packages.sprdrja)(recoveredValue303)).spr_u257D__u2519_((com.spire.presentation.packages.sprsuja[])(recoveredValue305));
                           ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue127), (com.spire.presentation.packages.sprdrja)(recoveredValue303));
                           recoveredValue311 = (java.lang.Object[])(recoveredValue295);
                  recoveredValue312 = (com.spire.presentation.packages.sprdrja)(recoveredValue303);
                  recoveredValue313 = (com.spire.presentation.packages.sprsuja[])(recoveredValue305);
                           break joinrecoveredValue253;
                        }
                        }
                        float recoveredValue314 = 8.0F;
                        int recoveredValue315 = arg9.length;
                        double recoveredValue316 = (double)(recoveredValue315);
                        double recoveredValue317 = (recoveredValue176 / recoveredValue316);
                        double recoveredValue318 = recoveredValue317;
                        double recoveredValue319 = (recoveredValue318 - arg7);
                        float recoveredValue320 = (float)(recoveredValue319);
                        double recoveredValue321 = (arg6 - arg7);
                        float recoveredValue322 = (float)(recoveredValue321);
                        float recoveredValue323 = (recoveredValue320 / recoveredValue322);
                        int recoveredValue324 = ((com.spire.presentation.packages.sprpeja)(arg5)).spr_u2525__uFEFF__u2014_();
                        float recoveredValue325 = (float)(recoveredValue324);
                        float recoveredValue326 = (recoveredValue323 * recoveredValue325);
                        float recoveredValue327 = (arg2 - recoveredValue326);
                        float recoveredValue328 = recoveredValue327;
                        boolean recoveredValue329 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2508__u2109_();
                        java.lang.Object[] recoveredValue377;
                        com.spire.presentation.packages.sprdrja recoveredValue378;
                        com.spire.presentation.packages.sprsuja[] recoveredValue379;
                        joinrecoveredValue330: {
                  if ((recoveredValue329 ? 1 : 0) == 0) {
                           recoveredValue377 = (java.lang.Object[])(recoveredValue311);
                  recoveredValue378 = (com.spire.presentation.packages.sprdrja)(recoveredValue312);
                  recoveredValue379 = (com.spire.presentation.packages.sprsuja[])(recoveredValue313);
                           break joinrecoveredValue330;
                        } else {
                           com.spire.presentation.packages.sprdrja recoveredValue333 = new com.spire.presentation.packages.sprdrja();
                           com.spire.presentation.packages.sprdrja recoveredValue334 = recoveredValue333;
                           com.spire.presentation.packages.sprsuja[] recoveredValue335 = new com.spire.presentation.packages.sprsuja[2];
                           com.spire.presentation.packages.sprsuja[] recoveredValue336 = recoveredValue335;
                           com.spire.presentation.packages.sprsuja recoveredValue342 = new com.spire.presentation.packages.sprsuja((float)(((recoveredValue154 - ((recoveredValue314 / 2.0F))))), (float)(((recoveredValue328 - ((recoveredValue314 / 2.0F))))));
                           ((java.lang.Object[])(recoveredValue336))[0] = recoveredValue342;
                           com.spire.presentation.packages.sprsuja recoveredValue348 = new com.spire.presentation.packages.sprsuja((float)(((recoveredValue154 + ((recoveredValue314 / 2.0F))))), (float)(((recoveredValue328 + ((recoveredValue314 / 2.0F))))));
                           ((java.lang.Object[])(recoveredValue336))[1] = recoveredValue348;
                           ((com.spire.presentation.packages.sprdrja)(recoveredValue334)).spr_u257D__u2519_((com.spire.presentation.packages.sprsuja[])(recoveredValue336));
                           ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue127), (com.spire.presentation.packages.sprdrja)(recoveredValue334));
                           com.spire.presentation.packages.sprdrja recoveredValue350 = new com.spire.presentation.packages.sprdrja();
                           com.spire.presentation.packages.sprdrja recoveredValue351 = recoveredValue350;
                           com.spire.presentation.packages.sprsuja[] recoveredValue352 = new com.spire.presentation.packages.sprsuja[2];
                           com.spire.presentation.packages.sprsuja[] recoveredValue353 = recoveredValue352;
                           com.spire.presentation.packages.sprsuja recoveredValue359 = new com.spire.presentation.packages.sprsuja((float)(((recoveredValue154 + ((recoveredValue314 / 2.0F))))), (float)(((recoveredValue328 - ((recoveredValue314 / 2.0F))))));
                           ((java.lang.Object[])(recoveredValue353))[0] = recoveredValue359;
                           com.spire.presentation.packages.sprsuja recoveredValue365 = new com.spire.presentation.packages.sprsuja((float)(((recoveredValue154 - ((recoveredValue314 / 2.0F))))), (float)(((recoveredValue328 + ((recoveredValue314 / 2.0F))))));
                           ((java.lang.Object[])(recoveredValue353))[1] = recoveredValue365;
                           ((com.spire.presentation.packages.sprdrja)(recoveredValue351)).spr_u257D__u2519_((com.spire.presentation.packages.sprsuja[])(recoveredValue353));
                           ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue127), (com.spire.presentation.packages.sprdrja)(recoveredValue351));
                           java.lang.Object[] recoveredValue366 = new java.lang.Object[5];
                           java.lang.Object[] recoveredValue367 = recoveredValue366;
                           java.lang.Double recoveredValue368 = java.lang.Double.valueOf((double)(recoveredValue318));
                           ((java.lang.Object[])(recoveredValue367))[0] = recoveredValue368;
                           com.spire.presentation.packages.sprsuja recoveredValue370 = new com.spire.presentation.packages.sprsuja((float)(recoveredValue154), (float)(recoveredValue328));
                           ((java.lang.Object[])(recoveredValue367))[1] = recoveredValue370;
                           com.spire.presentation.packages.sprsuja recoveredValue372 = new com.spire.presentation.packages.sprsuja((float)(recoveredValue154), (float)(recoveredValue328));
                           ((java.lang.Object[])(recoveredValue367))[2] = recoveredValue372;
                           ((java.lang.Object[])(recoveredValue367))[3] = arg1;
                           ((java.lang.Object[])(recoveredValue367))[4] = arg11;
                           com.spire.presentation.packages.sprrja recoveredValue373 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2593__u00A7_();
                           int recoveredValue374 = ((com.spire.presentation.packages.sprrja)(recoveredValue373)).spr_u2593__u00AC_();
                           int recoveredValue375 = (recoveredValue374 + 3);
                           ((java.lang.Object[])(arg10))[recoveredValue375] = recoveredValue367;
                           recoveredValue377 = (java.lang.Object[])(recoveredValue367);
                  recoveredValue378 = (com.spire.presentation.packages.sprdrja)(recoveredValue351);
                  recoveredValue379 = (com.spire.presentation.packages.sprsuja[])(recoveredValue353);
                           break joinrecoveredValue330;
                        }
                        }
                        float recoveredValue380 = 3.0F;
                        int recoveredValue381 = (recoveredValue175 > -1.7976931348623157e+308D ? 1 : recoveredValue175 == -1.7976931348623157e+308D ? 0 : -1);
                        double recoveredValue385;
                        joinrecoveredValue382: {
                  if (recoveredValue381 != 0) {
                           recoveredValue385 = (double)(recoveredValue175);
                           break joinrecoveredValue382;
                        } else {
                           recoveredValue385 = (double)(recoveredValue19);
                           break joinrecoveredValue382;
                        }
                        }
                        double recoveredValue386 = recoveredValue385;
                        int recoveredValue387 = (recoveredValue182 > 1.7976931348623157e+308D ? 1 : recoveredValue182 == 1.7976931348623157e+308D ? 0 : -1);
                        double recoveredValue391;
                        joinrecoveredValue388: {
                  if (recoveredValue387 != 0) {
                           recoveredValue391 = (double)(recoveredValue182);
                           break joinrecoveredValue388;
                        } else {
                           recoveredValue391 = (double)(recoveredValue6);
                           break joinrecoveredValue388;
                        }
                        }
                        double recoveredValue392 = recoveredValue391;
                        int recoveredValue393 = 0;
                        java.lang.Object[] recoveredValue394 = (java.lang.Object[])(recoveredValue377);
                        int recoveredValue395 = (int)(recoveredValue393);
                        int recoveredValue396 = (int)(0);
                        looprecoveredValue397: while (true) {
                           int recoveredValue398 = arg9.length;
                           if (recoveredValue396 >= recoveredValue398) {
                              com.spire.presentation.packages.sprsuja recoveredValue400 = new com.spire.presentation.packages.sprsuja((float)(recoveredValue154), (float)(recoveredValue328));
                              com.spire.presentation.packages.sprsuja recoveredValue401 = recoveredValue400;
                              return (com.spire.presentation.packages.sprsuja)(recoveredValue400);
                           } else {
                              java.lang.Double recoveredValue402 = arg9[recoveredValue395];
                              double recoveredValue403 = ((java.lang.Double)(recoveredValue402)).doubleValue();
                              double recoveredValue404 = recoveredValue403;
                              double recoveredValue405 = (recoveredValue404 - arg7);
                              float recoveredValue406 = (float)(recoveredValue405);
                              double recoveredValue407 = (arg6 - arg7);
                              float recoveredValue408 = (float)(recoveredValue407);
                              float recoveredValue409 = (recoveredValue406 / recoveredValue408);
                              int recoveredValue410 = ((com.spire.presentation.packages.sprpeja)(arg5)).spr_u2525__uFEFF__u2014_();
                              float recoveredValue411 = (float)(recoveredValue410);
                              float recoveredValue412 = (recoveredValue409 * recoveredValue411);
                              float recoveredValue413 = (arg2 - recoveredValue412);
                              float recoveredValue414 = recoveredValue413;
                              com.spire.presentation.packages.sprgeja recoveredValue432 = new com.spire.presentation.packages.sprgeja((float)(((recoveredValue154 - ((((recoveredValue380 + (((com.spire.presentation.packages.sprsnba)((((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2510__u2103_()))).spr_u222B__u00AC_()))) / 2.0F))))), (float)(((recoveredValue414 - ((((recoveredValue380 + (((com.spire.presentation.packages.sprsnba)((((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2510__u2103_()))).spr_u222B__u00AC_()))) / 2.0F))))), (float)(((recoveredValue380 + (((com.spire.presentation.packages.sprsnba)((((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2510__u2103_()))).spr_u222B__u00AC_())))), (float)(((recoveredValue380 + (((com.spire.presentation.packages.sprsnba)((((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2510__u2103_()))).spr_u222B__u00AC_())))));
                              com.spire.presentation.packages.sprgeja recoveredValue433 = recoveredValue432;
                              com.spire.presentation.packages.sprgeja recoveredValue439 = new com.spire.presentation.packages.sprgeja((float)(((recoveredValue154 - ((recoveredValue380 / 2.0F))))), (float)(((recoveredValue414 - ((recoveredValue380 / 2.0F))))), (float)(recoveredValue380), (float)(recoveredValue380));
                              com.spire.presentation.packages.sprgeja recoveredValue440 = recoveredValue439;
                              boolean recoveredValue441 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2545__u2109_();
                              java.lang.Object[] recoveredValue497;
                              joinrecoveredValue442: {
                        if ((recoveredValue441 ? 1 : 0) == 0) {
                                 boolean recoveredValue443 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2527__u2103_();
                                 if ((recoveredValue443 ? 1 : 0) == 0) {
                                    recoveredValue497 = (java.lang.Object[])(recoveredValue394);
                                    break joinrecoveredValue442;
                                 } else {
                                    int recoveredValue445 = (recoveredValue404 < recoveredValue386 ? -1 : recoveredValue404 == recoveredValue386 ? 0 : 1);
                                    if (recoveredValue445 >= 0) {
                                       recoveredValue497 = (java.lang.Object[])(recoveredValue394);
                                       break joinrecoveredValue442;
                                    } else {
                                       int recoveredValue447 = (recoveredValue404 > recoveredValue392 ? 1 : recoveredValue404 == recoveredValue392 ? 0 : -1);
                                       if (recoveredValue447 <= 0) {
                                          recoveredValue497 = (java.lang.Object[])(recoveredValue394);
                                          break joinrecoveredValue442;
                                       } else {
                                          ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2578__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue127), (com.spire.presentation.packages.sprgeja)(recoveredValue433));
                                          ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u258E__u2122_((com.spire.presentation.packages.spricja)(recoveredValue83), (com.spire.presentation.packages.sprgeja)(recoveredValue440));
                                          java.lang.Object[] recoveredValue449 = new java.lang.Object[5];
                                          java.lang.Object[] recoveredValue450 = recoveredValue449;
                                          java.lang.Double recoveredValue451 = java.lang.Double.valueOf((double)(recoveredValue404));
                                          ((java.lang.Object[])(recoveredValue450))[0] = recoveredValue451;
                                          com.spire.presentation.packages.sprsuja recoveredValue453 = new com.spire.presentation.packages.sprsuja((float)(recoveredValue154), (float)(recoveredValue414));
                                          ((java.lang.Object[])(recoveredValue450))[1] = recoveredValue453;
                                          com.spire.presentation.packages.sprsuja recoveredValue455 = new com.spire.presentation.packages.sprsuja((float)(recoveredValue154), (float)(recoveredValue414));
                                          ((java.lang.Object[])(recoveredValue450))[2] = recoveredValue455;
                                          ((java.lang.Object[])(recoveredValue450))[3] = arg1;
                                          ((java.lang.Object[])(recoveredValue450))[4] = arg11;
                                          java.lang.Double recoveredValue456 = java.lang.Double.valueOf((double)(recoveredValue404));
                                          int recoveredValue457 = com.spire.presentation.packages.sprvvja.spr_u2440__u2531_((java.lang.Object[])(arg9), (java.lang.Object)(recoveredValue456));
                                          ((java.lang.Object[])(arg10))[recoveredValue457] = recoveredValue450;
                                          recoveredValue497 = (java.lang.Object[])(recoveredValue450);
                                          break joinrecoveredValue442;
                                       }
                                    }
                                 }
                              } else {
                                 int recoveredValue459 = (recoveredValue404 > recoveredValue165 ? 1 : recoveredValue404 == recoveredValue165 ? 0 : -1);
                                 if (recoveredValue459 > 0) {
                                    ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2578__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue127), (com.spire.presentation.packages.sprgeja)(recoveredValue433));
                                    ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u258E__u2122_((com.spire.presentation.packages.spricja)(recoveredValue83), (com.spire.presentation.packages.sprgeja)(recoveredValue440));
                                    java.lang.Object[] recoveredValue460 = new java.lang.Object[5];
                                    java.lang.Object[] recoveredValue461 = recoveredValue460;
                                    java.lang.Double recoveredValue462 = java.lang.Double.valueOf((double)(recoveredValue404));
                                    ((java.lang.Object[])(recoveredValue461))[0] = recoveredValue462;
                                    com.spire.presentation.packages.sprsuja recoveredValue464 = new com.spire.presentation.packages.sprsuja((float)(recoveredValue154), (float)(recoveredValue414));
                                    ((java.lang.Object[])(recoveredValue461))[1] = recoveredValue464;
                                    com.spire.presentation.packages.sprsuja recoveredValue466 = new com.spire.presentation.packages.sprsuja((float)(recoveredValue154), (float)(recoveredValue414));
                                    ((java.lang.Object[])(recoveredValue461))[2] = recoveredValue466;
                                    ((java.lang.Object[])(recoveredValue461))[3] = arg1;
                                    ((java.lang.Object[])(recoveredValue461))[4] = arg11;
                                    java.lang.Double recoveredValue467 = java.lang.Double.valueOf((double)(recoveredValue404));
                                    int recoveredValue468 = com.spire.presentation.packages.sprvvja.spr_u2440__u2531_((java.lang.Object[])(arg9), (java.lang.Object)(recoveredValue467));
                                    ((java.lang.Object[])(arg10))[recoveredValue468] = recoveredValue461;
                                    recoveredValue497 = (java.lang.Object[])(recoveredValue461);
                                    break joinrecoveredValue442;
                                 } else {
                                    int recoveredValue470 = (recoveredValue404 < recoveredValue170 ? -1 : recoveredValue404 == recoveredValue170 ? 0 : 1);
                                    if (recoveredValue470 >= 0) {
                                       boolean recoveredValue471 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2527__u2103_();
                                       if ((recoveredValue471 ? 1 : 0) == 0) {
                                          recoveredValue497 = (java.lang.Object[])(recoveredValue394);
                                          break joinrecoveredValue442;
                                       } else {
                                          int recoveredValue473 = (recoveredValue404 < recoveredValue386 ? -1 : recoveredValue404 == recoveredValue386 ? 0 : 1);
                                          if (recoveredValue473 >= 0) {
                                             recoveredValue497 = (java.lang.Object[])(recoveredValue394);
                                             break joinrecoveredValue442;
                                          } else {
                                             int recoveredValue475 = (recoveredValue404 > recoveredValue392 ? 1 : recoveredValue404 == recoveredValue392 ? 0 : -1);
                                             if (recoveredValue475 <= 0) {
                                                recoveredValue497 = (java.lang.Object[])(recoveredValue394);
                                                break joinrecoveredValue442;
                                             } else {
                                                ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2578__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue127), (com.spire.presentation.packages.sprgeja)(recoveredValue433));
                                                ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u258E__u2122_((com.spire.presentation.packages.spricja)(recoveredValue83), (com.spire.presentation.packages.sprgeja)(recoveredValue440));
                                                java.lang.Object[] recoveredValue477 = new java.lang.Object[5];
                                                java.lang.Object[] recoveredValue478 = recoveredValue477;
                                                java.lang.Double recoveredValue479 = java.lang.Double.valueOf((double)(recoveredValue404));
                                                ((java.lang.Object[])(recoveredValue478))[0] = recoveredValue479;
                                                com.spire.presentation.packages.sprsuja recoveredValue481 = new com.spire.presentation.packages.sprsuja((float)(recoveredValue154), (float)(recoveredValue414));
                                                ((java.lang.Object[])(recoveredValue478))[1] = recoveredValue481;
                                                com.spire.presentation.packages.sprsuja recoveredValue483 = new com.spire.presentation.packages.sprsuja((float)(recoveredValue154), (float)(recoveredValue414));
                                                ((java.lang.Object[])(recoveredValue478))[2] = recoveredValue483;
                                                ((java.lang.Object[])(recoveredValue478))[3] = arg1;
                                                ((java.lang.Object[])(recoveredValue478))[4] = arg11;
                                                java.lang.Double recoveredValue484 = java.lang.Double.valueOf((double)(recoveredValue404));
                                                int recoveredValue485 = com.spire.presentation.packages.sprvvja.spr_u2440__u2531_((java.lang.Object[])(arg9), (java.lang.Object)(recoveredValue484));
                                                ((java.lang.Object[])(arg10))[recoveredValue485] = recoveredValue478;
                                                recoveredValue497 = (java.lang.Object[])(recoveredValue478);
                                                break joinrecoveredValue442;
                                             }
                                          }
                                       }
                                    } else {
                                       ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2578__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue127), (com.spire.presentation.packages.sprgeja)(recoveredValue433));
                                       ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u258E__u2122_((com.spire.presentation.packages.spricja)(recoveredValue83), (com.spire.presentation.packages.sprgeja)(recoveredValue440));
                                       java.lang.Object[] recoveredValue487 = new java.lang.Object[5];
                                       java.lang.Object[] recoveredValue488 = recoveredValue487;
                                       java.lang.Double recoveredValue489 = java.lang.Double.valueOf((double)(recoveredValue404));
                                       ((java.lang.Object[])(recoveredValue488))[0] = recoveredValue489;
                                       com.spire.presentation.packages.sprsuja recoveredValue491 = new com.spire.presentation.packages.sprsuja((float)(recoveredValue154), (float)(recoveredValue414));
                                       ((java.lang.Object[])(recoveredValue488))[1] = recoveredValue491;
                                       com.spire.presentation.packages.sprsuja recoveredValue493 = new com.spire.presentation.packages.sprsuja((float)(recoveredValue154), (float)(recoveredValue414));
                                       ((java.lang.Object[])(recoveredValue488))[2] = recoveredValue493;
                                       ((java.lang.Object[])(recoveredValue488))[3] = arg1;
                                       ((java.lang.Object[])(recoveredValue488))[4] = arg11;
                                       java.lang.Double recoveredValue494 = java.lang.Double.valueOf((double)(recoveredValue404));
                                       int recoveredValue495 = com.spire.presentation.packages.sprvvja.spr_u2440__u2531_((java.lang.Object[])(arg9), (java.lang.Object)(recoveredValue494));
                                       ((java.lang.Object[])(arg10))[recoveredValue495] = recoveredValue488;
                                       recoveredValue497 = (java.lang.Object[])(recoveredValue488);
                                       break joinrecoveredValue442;
                                    }
                                 }
                              }
                              }
                              int recoveredValue498 = recoveredValue395 + (1);
                              java.lang.Object[] recoveredValue499 = (java.lang.Object[])(recoveredValue497);
                              int recoveredValue500 = (int)(recoveredValue498);
                              int recoveredValue501 = (int)(recoveredValue498);
                              recoveredValue394 = recoveredValue499;
                              recoveredValue395 = recoveredValue500;
                              recoveredValue396 = recoveredValue501;
                              continue looprecoveredValue397;
                           }
                        }
                     } else {
                        java.lang.Double recoveredValue502 = arg9[recoveredValue183];
                        double recoveredValue503 = ((java.lang.Double)(recoveredValue502)).doubleValue();
                        double recoveredValue504 = recoveredValue503;
                        int recoveredValue505 = (recoveredValue503 > recoveredValue170 ? 1 : recoveredValue503 == recoveredValue170 ? 0 : -1);
                        double recoveredValue514;
                        joinrecoveredValue506: {
                  if (recoveredValue505 <= 0) {
                           recoveredValue514 = (double)(recoveredValue182);
                           break joinrecoveredValue506;
                        } else {
                           int recoveredValue508 = (recoveredValue504 < recoveredValue6 ? -1 : recoveredValue504 == recoveredValue6 ? 0 : 1);
                           if (recoveredValue508 >= 0) {
                              recoveredValue514 = (double)(recoveredValue182);
                              break joinrecoveredValue506;
                           } else {
                              int recoveredValue510 = (recoveredValue182 > recoveredValue504 ? 1 : recoveredValue182 == recoveredValue504 ? 0 : -1);
                              if (recoveredValue510 <= 0) {
                                 recoveredValue514 = (double)(recoveredValue182);
                                 break joinrecoveredValue506;
                              } else {
                                 double recoveredValue512 = recoveredValue504;
                                 recoveredValue514 = (double)(recoveredValue512);
                                 break joinrecoveredValue506;
                              }
                           }
                        }
                        }
                        int recoveredValue515 = recoveredValue183 + (1);
                        double recoveredValue516 = (double)(recoveredValue514);
                        int recoveredValue517 = (int)(recoveredValue515);
                        int recoveredValue518 = (int)(recoveredValue515);
                        recoveredValue182 = recoveredValue516;
                        recoveredValue183 = recoveredValue517;
                        recoveredValue184 = recoveredValue518;
                        continue looprecoveredValue185;
                     }
                  }
               } else {
                  java.lang.Double recoveredValue519 = arg9[recoveredValue177];
                  double recoveredValue520 = ((java.lang.Double)(recoveredValue519)).doubleValue();
                  double recoveredValue521 = recoveredValue520;
                  double recoveredValue522 = (recoveredValue176 + recoveredValue521);
                  double recoveredValue523 = recoveredValue522;
                  int recoveredValue524 = (recoveredValue521 < recoveredValue165 ? -1 : recoveredValue521 == recoveredValue165 ? 0 : 1);
                  double recoveredValue533;
                  joinrecoveredValue525: {
            if (recoveredValue524 >= 0) {
                     recoveredValue533 = (double)(recoveredValue175);
                     break joinrecoveredValue525;
                  } else {
                     int recoveredValue527 = (recoveredValue521 > recoveredValue19 ? 1 : recoveredValue521 == recoveredValue19 ? 0 : -1);
                     if (recoveredValue527 <= 0) {
                        recoveredValue533 = (double)(recoveredValue175);
                        break joinrecoveredValue525;
                     } else {
                        int recoveredValue529 = (recoveredValue175 < recoveredValue521 ? -1 : recoveredValue175 == recoveredValue521 ? 0 : 1);
                        if (recoveredValue529 >= 0) {
                           recoveredValue533 = (double)(recoveredValue175);
                           break joinrecoveredValue525;
                        } else {
                           double recoveredValue531 = recoveredValue521;
                           recoveredValue533 = (double)(recoveredValue531);
                           break joinrecoveredValue525;
                        }
                     }
                  }
                  }
                  int recoveredValue534 = recoveredValue177 + (1);
                  double recoveredValue535 = (double)(recoveredValue533);
                  double recoveredValue536 = (double)(recoveredValue523);
                  int recoveredValue537 = (int)(recoveredValue534);
                  int recoveredValue538 = (int)(recoveredValue534);
                  recoveredValue175 = recoveredValue535;
                  recoveredValue176 = recoveredValue536;
                  recoveredValue177 = recoveredValue537;
                  recoveredValue178 = recoveredValue538;
                  continue looprecoveredValue179;
               }
            }
         }
      }
   }
}
