package com.spire.presentation.packages;

import java.io.EOFException;

public class sprdqq implements spreda {
   private sprjbr spr_u201D_;
   private sprrbr spr_u2031_;

   @Override
   public com.spire.presentation.packages.sprjbr spr_u2585__u00AE_(com.spire.presentation.packages.sprrbr arg0) {
      tryExitrecoveredValue0: {
try {
         ((com.spire.presentation.packages.sprdqq)(this)).spr_u2031_ = arg0;
         this.spr_u2523__u2013_();
         this.spr_u2046__u252E_();
         
         break tryExitrecoveredValue0;
      } catch (java.io.EOFException recoveredValue2) {
         com.spire.presentation.packages.sprpbr recoveredValue3 = com.spire.presentation.packages.sprpbr.spr_u2102__u2511_();
         com.spire.presentation.packages.sprpdr recoveredValue4 = ((com.spire.presentation.packages.sprpbr)(recoveredValue3)).spr_u2523__u252C_();
         com.spire.presentation.packages.sprpdr recoveredValue5 = com.spire.presentation.packages.sprpdr.spr_u2020_;
         if (((java.lang.Object)(recoveredValue4)) != ((java.lang.Object)(recoveredValue5))) {
            com.spire.presentation.packages.sprbrq recoveredValue8 = new com.spire.presentation.packages.sprbrq((java.lang.String)(("Font parsing exception")), (java.lang.Exception)(recoveredValue2));
            throw recoveredValue8;
         } else {
            com.spire.presentation.packages.sprjbr recoveredValue9 = ((com.spire.presentation.packages.sprdqq)(this)).spr_u201D_;
            return (com.spire.presentation.packages.sprjbr)(recoveredValue9);
         }
      } catch (com.spire.presentation.packages.sprmmq recoveredValue10) {
         throw recoveredValue10;
      } catch (java.lang.Exception recoveredValue11) {
         com.spire.presentation.packages.sprbrq recoveredValue14 = new com.spire.presentation.packages.sprbrq((java.lang.String)(("Font parsing exception")), (java.lang.Exception)(recoveredValue11));
         throw recoveredValue14;
      }
      }
      com.spire.presentation.packages.sprjbr recoveredValue15 = ((com.spire.presentation.packages.sprdqq)(this)).spr_u201D_;
      return (com.spire.presentation.packages.sprjbr)(recoveredValue15);
   }

   
       private /* synthetic */ void spr_u2523__u2013_() {
       }

   private void spr_u2046__u252E_() throws java.lang.Exception {
      com.spire.presentation.packages.sprinq recoveredValue2 = new com.spire.presentation.packages.sprinq((com.spire.presentation.packages.sprrbr)((((com.spire.presentation.packages.sprdqq)(this)).spr_u2031_)));
      com.spire.presentation.packages.sprinq recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprxsq recoveredValue193;
      com.spire.presentation.packages.spralq recoveredValue194;
      com.spire.presentation.packages.spralq recoveredValue195;
      com.spire.presentation.packages.spryyq recoveredValue196;
      com.spire.presentation.packages.spryyq recoveredValue197;
      java.util.Iterator recoveredValue198;
      tryExitrecoveredValue4: {
try {
         com.spire.presentation.packages.sprxsq recoveredValue5 = com.spire.presentation.packages.sprxsq.spr_u2510__u252E_();
         com.spire.presentation.packages.sprxsq recoveredValue6 = recoveredValue5;
         com.spire.presentation.packages.sprrbr recoveredValue7 = ((com.spire.presentation.packages.sprdqq)(this)).spr_u2031_;
         long recoveredValue8 = ((com.spire.presentation.packages.sprrbr)(recoveredValue7)).spr_u257B__u00A7_();
         ((com.spire.presentation.packages.sprinq)(recoveredValue3)).spr_u233C__u252D_((long)(recoveredValue8));
         com.spire.presentation.packages.sprgpq recoveredValue15 = new com.spire.presentation.packages.sprgpq((long)((((com.spire.presentation.packages.sprinq)(recoveredValue3)).spr_u00AC__u2518_())), (int)((((com.spire.presentation.packages.sprinq)(recoveredValue3)).spr_u201C__u2514_())), (int)((((com.spire.presentation.packages.sprinq)(recoveredValue3)).spr_u201C__u2514_())), (int)((((com.spire.presentation.packages.sprinq)(recoveredValue3)).spr_u201C__u2514_())), (int)((((com.spire.presentation.packages.sprinq)(recoveredValue3)).spr_u201C__u2514_())));
         ((com.spire.presentation.packages.sprxsq)(recoveredValue6)).spr_u2242__u252E_((com.spire.presentation.packages.sprgpq)(recoveredValue15));
         com.spire.presentation.packages.spralq recoveredValue17 = new com.spire.presentation.packages.spralq();
         com.spire.presentation.packages.spralq recoveredValue18 = recoveredValue17;
         com.spire.presentation.packages.spralq recoveredValue20 = new com.spire.presentation.packages.spralq();
         com.spire.presentation.packages.spralq recoveredValue21 = recoveredValue20;
         int recoveredValue22 = 0;
         int recoveredValue23 = (int)(recoveredValue22);
         int recoveredValue24 = (int)(0);
         looprecoveredValue25: while (true) {
            com.spire.presentation.packages.sprgpq recoveredValue26 = ((com.spire.presentation.packages.sprxsq)(recoveredValue6)).spr_u250A__u252D_();
            int recoveredValue27 = ((com.spire.presentation.packages.sprgpq)(recoveredValue26)).spr_u222C__u252E_();
            int recoveredValue28 = (recoveredValue27 & 65535);
            if (recoveredValue24 >= recoveredValue28) {
               com.spire.presentation.packages.spryyq recoveredValue30 = new com.spire.presentation.packages.spryyq();
               com.spire.presentation.packages.spryyq recoveredValue31 = recoveredValue30;
               com.spire.presentation.packages.spryyq recoveredValue33 = new com.spire.presentation.packages.spryyq();
               com.spire.presentation.packages.spryyq recoveredValue34 = recoveredValue33;
               java.util.Set recoveredValue35 = ((com.spire.presentation.packages.spralq)(recoveredValue18)).keySet();
               java.util.Iterator recoveredValue36 = ((java.lang.Iterable)(recoveredValue35)).iterator();
               java.util.Iterator recoveredValue37 = recoveredValue36;
               java.util.Iterator recoveredValue38 = (java.util.Iterator)(recoveredValue36);
               looprecoveredValue39: while (true) {
                  boolean recoveredValue40 = ((java.util.Iterator)(recoveredValue38)).hasNext();
                  if ((recoveredValue40 ? 1 : 0) == 0) {
                     java.util.Set recoveredValue41 = ((com.spire.presentation.packages.spralq)(recoveredValue21)).keySet();
                     java.util.Iterator recoveredValue42 = ((java.lang.Iterable)(recoveredValue41)).iterator();
                     java.util.Iterator recoveredValue43 = recoveredValue42;
                     java.util.Iterator recoveredValue44 = (java.util.Iterator)(recoveredValue42);
                     looprecoveredValue45: while (true) {
                        boolean recoveredValue46 = ((java.util.Iterator)(recoveredValue44)).hasNext();
                        if ((recoveredValue46 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprjbr recoveredValue52 = new com.spire.presentation.packages.sprjbr((com.spire.presentation.packages.spryyq)(recoveredValue31), (com.spire.presentation.packages.spryyq)(recoveredValue34), (com.spire.presentation.packages.sprtsq)((com.spire.presentation.packages.sprnwq.spr_u2023__u2539_())), (com.spire.presentation.packages.sprokq)((new com.spire.presentation.packages.sprokq((com.spire.presentation.packages.sprrbr)((((com.spire.presentation.packages.sprdqq)(this)).spr_u2031_))))));
                           ((com.spire.presentation.packages.sprdqq)(this)).spr_u201D_ = recoveredValue52;
                           recoveredValue193 = (com.spire.presentation.packages.sprxsq)(recoveredValue6);
recoveredValue194 = (com.spire.presentation.packages.spralq)(recoveredValue18);
recoveredValue195 = (com.spire.presentation.packages.spralq)(recoveredValue21);
recoveredValue196 = (com.spire.presentation.packages.spryyq)(recoveredValue31);
recoveredValue197 = (com.spire.presentation.packages.spryyq)(recoveredValue34);
recoveredValue198 = (java.util.Iterator)(recoveredValue43);
                           break tryExitrecoveredValue4;
                        } else {
                           java.lang.Object recoveredValue54 = ((java.util.Iterator)(recoveredValue43)).next();
                           java.lang.Integer recoveredValue55 = (java.lang.Integer)((java.lang.Object)(recoveredValue54));
                           int recoveredValue56 = ((java.lang.Integer)(recoveredValue55)).intValue();
                           int recoveredValue57 = recoveredValue56;
                           java.lang.Integer recoveredValue58 = java.lang.Integer.valueOf((int)(recoveredValue57));
                           java.lang.Object recoveredValue59 = ((com.spire.presentation.packages.spralq)(recoveredValue21)).get((java.lang.Object)(recoveredValue58));
                           java.lang.String recoveredValue60 = (java.lang.String)((java.lang.Object)(recoveredValue59));
                           int recoveredValue61 = (recoveredValue57 & 65535);
                           ((com.spire.presentation.packages.spryyq)(recoveredValue34)).spr_u2528__u252C_((java.lang.String)(recoveredValue60), (int)(recoveredValue61));
                           java.util.Iterator recoveredValue62 = (java.util.Iterator)(recoveredValue43);
                           recoveredValue44 = recoveredValue62;
                           continue looprecoveredValue45;
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue63 = ((java.util.Iterator)(recoveredValue37)).next();
                     java.lang.Integer recoveredValue64 = (java.lang.Integer)((java.lang.Object)(recoveredValue63));
                     int recoveredValue65 = ((java.lang.Integer)(recoveredValue64)).intValue();
                     int recoveredValue66 = recoveredValue65;
                     java.lang.Integer recoveredValue67 = java.lang.Integer.valueOf((int)(recoveredValue66));
                     java.lang.Object recoveredValue68 = ((com.spire.presentation.packages.spralq)(recoveredValue18)).get((java.lang.Object)(recoveredValue67));
                     java.lang.String recoveredValue69 = (java.lang.String)((java.lang.Object)(recoveredValue68));
                     int recoveredValue70 = (recoveredValue66 & 65535);
                     ((com.spire.presentation.packages.spryyq)(recoveredValue31)).spr_u2528__u252C_((java.lang.String)(recoveredValue69), (int)(recoveredValue70));
                     java.util.Iterator recoveredValue71 = (java.util.Iterator)(recoveredValue37);
                     recoveredValue38 = recoveredValue71;
                     continue looprecoveredValue39;
                  }
               }
            } else {
               java.lang.String recoveredValue72 = ((com.spire.presentation.packages.sprinq)(recoveredValue3)).spr_u21AE__u252D_((int)(4));
               java.lang.String recoveredValue73 = recoveredValue72;
               long recoveredValue74 = ((com.spire.presentation.packages.sprinq)(recoveredValue3)).spr_u00AC__u2518_();
               long recoveredValue75 = ((com.spire.presentation.packages.sprinq)(recoveredValue3)).spr_u00AC__u2518_();
               long recoveredValue76 = recoveredValue75;
               long recoveredValue77 = ((com.spire.presentation.packages.sprinq)(recoveredValue3)).spr_u00AC__u2518_();
               java.lang.String recoveredValue78 = "name";
               java.lang.String recoveredValue79 = ((java.lang.String)(recoveredValue73)).toLowerCase();
               java.lang.String recoveredValue80 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue79));
               boolean recoveredValue81 = ((java.lang.String)(recoveredValue78)).equals((java.lang.Object)(recoveredValue80));
               if ((recoveredValue81 ? 1 : 0) == 0) {
                  int recoveredValue82 = recoveredValue23 + (1);
                  int recoveredValue83 = (int)(recoveredValue82);
                  int recoveredValue84 = (int)(recoveredValue82);
                  recoveredValue23 = recoveredValue83;
                  recoveredValue24 = recoveredValue84;
                  continue looprecoveredValue25;
               } else {
                  long recoveredValue85 = (recoveredValue76 & 4294967295L);
                  ((com.spire.presentation.packages.sprinq)(recoveredValue3)).spr_u233C__u252D_((long)(recoveredValue85));
                  int recoveredValue86 = ((com.spire.presentation.packages.sprinq)(recoveredValue3)).spr_u201C__u2514_();
                  int recoveredValue87 = ((com.spire.presentation.packages.sprinq)(recoveredValue3)).spr_u201C__u2514_();
                  int recoveredValue88 = recoveredValue87;
                  int recoveredValue89 = ((com.spire.presentation.packages.sprinq)(recoveredValue3)).spr_u201C__u2514_();
                  int recoveredValue90 = recoveredValue89;
                  int recoveredValue91 = 0;
                  int recoveredValue92 = (int)(recoveredValue91);
                  int recoveredValue93 = (int)(recoveredValue91);
                  looprecoveredValue94: while (true) {
                     int recoveredValue95 = (recoveredValue88 & 65535);
                     if (recoveredValue93 >= recoveredValue95) {
                        com.spire.presentation.packages.spryyq recoveredValue97 = new com.spire.presentation.packages.spryyq();
                        com.spire.presentation.packages.spryyq recoveredValue98 = recoveredValue97;
                        com.spire.presentation.packages.spryyq recoveredValue100 = new com.spire.presentation.packages.spryyq();
                        com.spire.presentation.packages.spryyq recoveredValue101 = recoveredValue100;
                        java.util.Set recoveredValue102 = ((com.spire.presentation.packages.spralq)(recoveredValue18)).keySet();
                        java.util.Iterator recoveredValue103 = ((java.lang.Iterable)(recoveredValue102)).iterator();
                        java.util.Iterator recoveredValue104 = recoveredValue103;
                        java.util.Iterator recoveredValue105 = (java.util.Iterator)(recoveredValue103);
                        looprecoveredValue106: while (true) {
                           boolean recoveredValue107 = ((java.util.Iterator)(recoveredValue105)).hasNext();
                           if ((recoveredValue107 ? 1 : 0) == 0) {
                              java.util.Set recoveredValue108 = ((com.spire.presentation.packages.spralq)(recoveredValue21)).keySet();
                              java.util.Iterator recoveredValue109 = ((java.lang.Iterable)(recoveredValue108)).iterator();
                              java.util.Iterator recoveredValue110 = recoveredValue109;
                              java.util.Iterator recoveredValue111 = (java.util.Iterator)(recoveredValue109);
                              looprecoveredValue112: while (true) {
                                 boolean recoveredValue113 = ((java.util.Iterator)(recoveredValue111)).hasNext();
                                 if ((recoveredValue113 ? 1 : 0) == 0) {
                                    com.spire.presentation.packages.sprjbr recoveredValue119 = new com.spire.presentation.packages.sprjbr((com.spire.presentation.packages.spryyq)(recoveredValue98), (com.spire.presentation.packages.spryyq)(recoveredValue101), (com.spire.presentation.packages.sprtsq)((com.spire.presentation.packages.sprnwq.spr_u2023__u2539_())), (com.spire.presentation.packages.sprokq)((new com.spire.presentation.packages.sprokq((com.spire.presentation.packages.sprrbr)((((com.spire.presentation.packages.sprdqq)(this)).spr_u2031_))))));
                                    ((com.spire.presentation.packages.sprdqq)(this)).spr_u201D_ = recoveredValue119;
                                    recoveredValue193 = (com.spire.presentation.packages.sprxsq)(recoveredValue6);
recoveredValue194 = (com.spire.presentation.packages.spralq)(recoveredValue18);
recoveredValue195 = (com.spire.presentation.packages.spralq)(recoveredValue21);
recoveredValue196 = (com.spire.presentation.packages.spryyq)(recoveredValue98);
recoveredValue197 = (com.spire.presentation.packages.spryyq)(recoveredValue101);
recoveredValue198 = (java.util.Iterator)(recoveredValue110);
                                    break tryExitrecoveredValue4;
                                 } else {
                                    java.lang.Object recoveredValue121 = ((java.util.Iterator)(recoveredValue110)).next();
                                    java.lang.Integer recoveredValue122 = (java.lang.Integer)((java.lang.Object)(recoveredValue121));
                                    int recoveredValue123 = ((java.lang.Integer)(recoveredValue122)).intValue();
                                    int recoveredValue124 = recoveredValue123;
                                    java.lang.Integer recoveredValue125 = java.lang.Integer.valueOf((int)(recoveredValue124));
                                    java.lang.Object recoveredValue126 = ((com.spire.presentation.packages.spralq)(recoveredValue21)).get((java.lang.Object)(recoveredValue125));
                                    java.lang.String recoveredValue127 = (java.lang.String)((java.lang.Object)(recoveredValue126));
                                    int recoveredValue128 = (recoveredValue124 & 65535);
                                    ((com.spire.presentation.packages.spryyq)(recoveredValue101)).spr_u2528__u252C_((java.lang.String)(recoveredValue127), (int)(recoveredValue128));
                                    java.util.Iterator recoveredValue129 = (java.util.Iterator)(recoveredValue110);
                                    recoveredValue111 = recoveredValue129;
                                    continue looprecoveredValue112;
                                 }
                              }
                           } else {
                              java.lang.Object recoveredValue130 = ((java.util.Iterator)(recoveredValue104)).next();
                              java.lang.Integer recoveredValue131 = (java.lang.Integer)((java.lang.Object)(recoveredValue130));
                              int recoveredValue132 = ((java.lang.Integer)(recoveredValue131)).intValue();
                              int recoveredValue133 = recoveredValue132;
                              java.lang.Integer recoveredValue134 = java.lang.Integer.valueOf((int)(recoveredValue133));
                              java.lang.Object recoveredValue135 = ((com.spire.presentation.packages.spralq)(recoveredValue18)).get((java.lang.Object)(recoveredValue134));
                              java.lang.String recoveredValue136 = (java.lang.String)((java.lang.Object)(recoveredValue135));
                              int recoveredValue137 = (recoveredValue133 & 65535);
                              ((com.spire.presentation.packages.spryyq)(recoveredValue98)).spr_u2528__u252C_((java.lang.String)(recoveredValue136), (int)(recoveredValue137));
                              java.util.Iterator recoveredValue138 = (java.util.Iterator)(recoveredValue104);
                              recoveredValue105 = recoveredValue138;
                              continue looprecoveredValue106;
                           }
                        }
                     } else {
                        int recoveredValue139 = ((com.spire.presentation.packages.sprinq)(recoveredValue3)).spr_u201C__u2514_();
                        int recoveredValue140 = recoveredValue139;
                        int recoveredValue141 = ((com.spire.presentation.packages.sprinq)(recoveredValue3)).spr_u201C__u2514_();
                        int recoveredValue142 = recoveredValue141;
                        int recoveredValue143 = ((com.spire.presentation.packages.sprinq)(recoveredValue3)).spr_u201C__u2514_();
                        int recoveredValue144 = recoveredValue143;
                        int recoveredValue145 = ((com.spire.presentation.packages.sprinq)(recoveredValue3)).spr_u201C__u2514_();
                        int recoveredValue146 = recoveredValue145;
                        int recoveredValue147 = ((com.spire.presentation.packages.sprinq)(recoveredValue3)).spr_u201C__u2514_();
                        int recoveredValue148 = (recoveredValue147 & 65535);
                        int recoveredValue149 = recoveredValue148;
                        int recoveredValue150 = ((com.spire.presentation.packages.sprinq)(recoveredValue3)).spr_u201C__u2514_();
                        int recoveredValue151 = (recoveredValue150 & 65535);
                        int recoveredValue152 = recoveredValue151;
                        com.spire.presentation.packages.sprwsq recoveredValue153 = com.spire.presentation.packages.sprwsq.spr_u2031_;
                        int recoveredValue154 = ((com.spire.presentation.packages.sprwsq)(recoveredValue153)).spr_u2540_();
                        if (recoveredValue146 != recoveredValue154) {
                           com.spire.presentation.packages.sprwsq recoveredValue155 = com.spire.presentation.packages.sprwsq.spr_u2023_;
                           int recoveredValue156 = ((com.spire.presentation.packages.sprwsq)(recoveredValue155)).spr_u2540_();
                           if (recoveredValue146 != recoveredValue156) {
                              int recoveredValue157 = recoveredValue92 + (1);
                              int recoveredValue158 = (int)(recoveredValue157);
                              int recoveredValue159 = (int)(recoveredValue157);
                              recoveredValue92 = recoveredValue158;
                              recoveredValue93 = recoveredValue159;
                              continue looprecoveredValue94;
                           } else {
                              java.lang.String recoveredValue160 = this.spr_u25D0__u252D_((com.spire.presentation.packages.sprinq)(recoveredValue3), (long)(recoveredValue76), (int)(recoveredValue140), (int)(recoveredValue144), (int)(recoveredValue142), (int)(recoveredValue90), (int)(recoveredValue152), (int)(recoveredValue149));
                              java.lang.String recoveredValue161 = recoveredValue160;
                              java.lang.String recoveredValue162 = "";
                              boolean recoveredValue163 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue160), (java.lang.String)(recoveredValue162));
                              if ((recoveredValue163 ? 1 : 0) != 0) {
                                 int recoveredValue164 = recoveredValue92 + (1);
                                 int recoveredValue165 = (int)(recoveredValue164);
                                 int recoveredValue166 = (int)(recoveredValue164);
                                 recoveredValue92 = recoveredValue165;
                                 recoveredValue93 = recoveredValue166;
                                 continue looprecoveredValue94;
                              } else {
                                 java.lang.Integer recoveredValue167 = java.lang.Integer.valueOf((int)(recoveredValue144));
                                 boolean recoveredValue168 = ((com.spire.presentation.packages.spralq)(recoveredValue21)).containsKey((java.lang.Object)(recoveredValue167));
                                 if ((recoveredValue168 ? 1 : 0) != 0) {
                                    int recoveredValue169 = recoveredValue92 + (1);
                                    int recoveredValue170 = (int)(recoveredValue169);
                                    int recoveredValue171 = (int)(recoveredValue169);
                                    recoveredValue92 = recoveredValue170;
                                    recoveredValue93 = recoveredValue171;
                                    continue looprecoveredValue94;
                                 } else {
                                    java.lang.Integer recoveredValue172 = java.lang.Integer.valueOf((int)(recoveredValue144));
                                    ((com.spire.presentation.packages.spralq)(recoveredValue21)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue172), (java.lang.Object)(recoveredValue161));
                                    int recoveredValue173 = recoveredValue92 + (1);
                                    int recoveredValue174 = (int)(recoveredValue173);
                                    int recoveredValue175 = (int)(recoveredValue173);
                                    recoveredValue92 = recoveredValue174;
                                    recoveredValue93 = recoveredValue175;
                                    continue looprecoveredValue94;
                                 }
                              }
                           }
                        } else {
                           java.lang.String recoveredValue176 = this.spr_u25D0__u252D_((com.spire.presentation.packages.sprinq)(recoveredValue3), (long)(recoveredValue76), (int)(recoveredValue140), (int)(recoveredValue144), (int)(recoveredValue142), (int)(recoveredValue90), (int)(recoveredValue152), (int)(recoveredValue149));
                           java.lang.String recoveredValue177 = recoveredValue176;
                           java.lang.String recoveredValue178 = "";
                           boolean recoveredValue179 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue176), (java.lang.String)(recoveredValue178));
                           if ((recoveredValue179 ? 1 : 0) != 0) {
                              int recoveredValue180 = recoveredValue92 + (1);
                              int recoveredValue181 = (int)(recoveredValue180);
                              int recoveredValue182 = (int)(recoveredValue180);
                              recoveredValue92 = recoveredValue181;
                              recoveredValue93 = recoveredValue182;
                              continue looprecoveredValue94;
                           } else {
                              java.lang.Integer recoveredValue183 = java.lang.Integer.valueOf((int)(recoveredValue144));
                              boolean recoveredValue184 = ((com.spire.presentation.packages.spralq)(recoveredValue18)).containsKey((java.lang.Object)(recoveredValue183));
                              if ((recoveredValue184 ? 1 : 0) != 0) {
                                 int recoveredValue185 = recoveredValue92 + (1);
                                 int recoveredValue186 = (int)(recoveredValue185);
                                 int recoveredValue187 = (int)(recoveredValue185);
                                 recoveredValue92 = recoveredValue186;
                                 recoveredValue93 = recoveredValue187;
                                 continue looprecoveredValue94;
                              } else {
                                 java.lang.Integer recoveredValue188 = java.lang.Integer.valueOf((int)(recoveredValue144));
                                 ((com.spire.presentation.packages.spralq)(recoveredValue18)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue188), (java.lang.Object)(recoveredValue177));
                                 int recoveredValue189 = recoveredValue92 + (1);
                                 int recoveredValue190 = (int)(recoveredValue189);
                                 int recoveredValue191 = (int)(recoveredValue189);
                                 recoveredValue92 = recoveredValue190;
                                 recoveredValue93 = recoveredValue191;
                                 continue looprecoveredValue94;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } catch (java.lang.Throwable recoveredValue192) {
         if (recoveredValue3 == null) {
            throw recoveredValue192;
         } else {
            ((com.spire.presentation.packages.sprinq)(recoveredValue3)).spr_u215D__u2122_();
            throw recoveredValue192;
         }
      }
      }
      if (!(recoveredValue3 == null)) {
         ((com.spire.presentation.packages.sprinq)(recoveredValue3)).spr_u215D__u2122_();
         return;
      }
      return;
   }

   private java.lang.String spr_u25D0__u252D_(com.spire.presentation.packages.sprinq arg0, long arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7) throws java.lang.Exception {
      java.lang.String recoveredValue0 = "";
      java.lang.String recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (arg2 & 65535);
      com.spire.presentation.packages.sprpbr recoveredValue3 = com.spire.presentation.packages.sprpbr.spr_u2102__u2511_();
      int recoveredValue4 = ((com.spire.presentation.packages.sprpbr)(recoveredValue3)).spr_u246B__u252C_();
      if (recoveredValue2 != recoveredValue4) {
         return (java.lang.String)(recoveredValue1);
      } else {
         long recoveredValue5 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u25A6_();
         long recoveredValue6 = recoveredValue5;
         java.lang.String recoveredValue7 = "ISO-8859-1";
         java.lang.String recoveredValue8 = recoveredValue7;
         int recoveredValue9 = (arg2 & 65535);
         com.spire.presentation.packages.sprhoq recoveredValue10 = com.spire.presentation.packages.sprhoq.spr_u2031_;
         int recoveredValue11 = ((com.spire.presentation.packages.sprhoq)(recoveredValue10)).spr_u2540_();
         if (recoveredValue9 != recoveredValue11) {
            int recoveredValue12 = (arg2 & 65535);
            com.spire.presentation.packages.sprhoq recoveredValue13 = com.spire.presentation.packages.sprhoq.spr_u201C_;
            int recoveredValue14 = ((com.spire.presentation.packages.sprhoq)(recoveredValue13)).spr_u2540_();
            if (recoveredValue12 != recoveredValue14) {
               int recoveredValue15 = (arg2 & 65535);
               com.spire.presentation.packages.sprhoq recoveredValue16 = com.spire.presentation.packages.sprhoq.spr_u2020_;
               int recoveredValue17 = ((com.spire.presentation.packages.sprhoq)(recoveredValue16)).spr_u2540_();
               if (recoveredValue15 != recoveredValue17) {
                  int recoveredValue18 = (arg2 & 65535);
                  com.spire.presentation.packages.sprhoq recoveredValue19 = com.spire.presentation.packages.sprhoq.spr_u203C_;
                  int recoveredValue20 = ((com.spire.presentation.packages.sprhoq)(recoveredValue19)).spr_u2540_();
                  if (recoveredValue18 != recoveredValue20) {
                     long recoveredValue21 = (arg1 & 4294967295L);
                     int recoveredValue22 = (arg5 & 65535);
                     long recoveredValue23 = (long)(recoveredValue22);
                     long recoveredValue24 = (recoveredValue21 + recoveredValue23);
                     long recoveredValue25 = (long)(arg6);
                     long recoveredValue26 = (recoveredValue24 + recoveredValue25);
                     ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue26));
                     java.lang.String recoveredValue27 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2242__u252D_((int)(arg7), (java.lang.String)(recoveredValue8), (boolean)(((1 & 1) != 0)));
                     java.lang.String recoveredValue28 = recoveredValue27;
                     ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue6));
                     return (java.lang.String)(recoveredValue28);
                  } else {
                     int recoveredValue29 = (arg4 & 65535);
                     if (recoveredValue29 != 0) {
                        int recoveredValue30 = (arg4 & 65535);
                        if (recoveredValue30 != 1) {
                           int recoveredValue31 = (arg4 & 65535);
                           if (recoveredValue31 != 2) {
                              long recoveredValue32 = (arg1 & 4294967295L);
                              int recoveredValue33 = (arg5 & 65535);
                              long recoveredValue34 = (long)(recoveredValue33);
                              long recoveredValue35 = (recoveredValue32 + recoveredValue34);
                              long recoveredValue36 = (long)(arg6);
                              long recoveredValue37 = (recoveredValue35 + recoveredValue36);
                              ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue37));
                              java.lang.String recoveredValue38 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2242__u252D_((int)(arg7), (java.lang.String)(recoveredValue8), (boolean)(((1 & 1) != 0)));
                              java.lang.String recoveredValue39 = recoveredValue38;
                              ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue6));
                              return (java.lang.String)(recoveredValue39);
                           } else {
                              java.lang.String recoveredValue40 = "ISO-8859-1";
                              java.lang.String recoveredValue41 = recoveredValue40;
                              long recoveredValue42 = (arg1 & 4294967295L);
                              int recoveredValue43 = (arg5 & 65535);
                              long recoveredValue44 = (long)(recoveredValue43);
                              long recoveredValue45 = (recoveredValue42 + recoveredValue44);
                              long recoveredValue46 = (long)(arg6);
                              long recoveredValue47 = (recoveredValue45 + recoveredValue46);
                              ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue47));
                              java.lang.String recoveredValue48 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2242__u252D_((int)(arg7), (java.lang.String)(recoveredValue41), (boolean)(((1 & 1) != 0)));
                              java.lang.String recoveredValue49 = recoveredValue48;
                              ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue6));
                              return (java.lang.String)(recoveredValue49);
                           }
                        } else {
                           java.lang.String recoveredValue50 = "RHT6*+-/-6NXH6)";
                           java.lang.String recoveredValue51 = com.spire.presentation.packages.sprucda.spr_u2156__u201C_((java.lang.String)(recoveredValue50));
                           java.lang.String recoveredValue52 = recoveredValue51;
                           long recoveredValue53 = (arg1 & 4294967295L);
                           int recoveredValue54 = (arg5 & 65535);
                           long recoveredValue55 = (long)(recoveredValue54);
                           long recoveredValue56 = (recoveredValue53 + recoveredValue55);
                           long recoveredValue57 = (long)(arg6);
                           long recoveredValue58 = (recoveredValue56 + recoveredValue57);
                           ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue58));
                           java.lang.String recoveredValue59 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2242__u252D_((int)(arg7), (java.lang.String)(recoveredValue52), (boolean)(((1 & 1) != 0)));
                           java.lang.String recoveredValue60 = recoveredValue59;
                           ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue6));
                           return (java.lang.String)(recoveredValue60);
                        }
                     } else {
                        java.lang.String recoveredValue61 = "*[rI,K6A";
                        java.lang.String recoveredValue62 = com.spire.presentation.packages.sprvao.spr_u2156__u201C_((java.lang.String)(recoveredValue61));
                        java.lang.String recoveredValue63 = recoveredValue62;
                        long recoveredValue64 = (arg1 & 4294967295L);
                        int recoveredValue65 = (arg5 & 65535);
                        long recoveredValue66 = (long)(recoveredValue65);
                        long recoveredValue67 = (recoveredValue64 + recoveredValue66);
                        long recoveredValue68 = (long)(arg6);
                        long recoveredValue69 = (recoveredValue67 + recoveredValue68);
                        ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue69));
                        java.lang.String recoveredValue70 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2242__u252D_((int)(arg7), (java.lang.String)(recoveredValue63), (boolean)(((1 & 1) != 0)));
                        java.lang.String recoveredValue71 = recoveredValue70;
                        ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue6));
                        return (java.lang.String)(recoveredValue71);
                     }
                  }
               } else {
                  java.lang.String recoveredValue72 = "no}6*-y~";
                  java.lang.String recoveredValue73 = com.spire.presentation.packages.sprucda.spr_u2156__u201C_((java.lang.String)(recoveredValue72));
                  java.lang.String recoveredValue74 = recoveredValue73;
                  long recoveredValue75 = (arg1 & 4294967295L);
                  int recoveredValue76 = (arg5 & 65535);
                  long recoveredValue77 = (long)(recoveredValue76);
                  long recoveredValue78 = (recoveredValue75 + recoveredValue77);
                  long recoveredValue79 = (long)(arg6);
                  long recoveredValue80 = (recoveredValue78 + recoveredValue79);
                  ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue80));
                  java.lang.String recoveredValue81 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2242__u252D_((int)(arg7), (java.lang.String)(recoveredValue74), (boolean)(((1 & 1) != 0)));
                  java.lang.String recoveredValue82 = recoveredValue81;
                  ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue6));
                  return (java.lang.String)(recoveredValue82);
               }
            } else {
               long recoveredValue83 = (arg1 & 4294967295L);
               int recoveredValue84 = (arg5 & 65535);
               long recoveredValue85 = (long)(recoveredValue84);
               long recoveredValue86 = (recoveredValue83 + recoveredValue85);
               long recoveredValue87 = (long)(arg6);
               long recoveredValue88 = (recoveredValue86 + recoveredValue87);
               ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue88));
               java.lang.String recoveredValue89 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2242__u252D_((int)(arg7), (java.lang.String)(recoveredValue8), (boolean)(((1 & 1) != 0)));
               java.lang.String recoveredValue90 = recoveredValue89;
               ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue6));
               return (java.lang.String)(recoveredValue90);
            }
         } else {
            java.lang.String recoveredValue91 = "*\\9\u0005n\u001e=M";
            java.lang.String recoveredValue92 = com.spire.presentation.packages.sprvao.spr_u2156__u201C_((java.lang.String)(recoveredValue91));
            java.lang.String recoveredValue93 = recoveredValue92;
            long recoveredValue94 = (arg1 & 4294967295L);
            int recoveredValue95 = (arg5 & 65535);
            long recoveredValue96 = (long)(recoveredValue95);
            long recoveredValue97 = (recoveredValue94 + recoveredValue96);
            long recoveredValue98 = (long)(arg6);
            long recoveredValue99 = (recoveredValue97 + recoveredValue98);
            ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue99));
            java.lang.String recoveredValue100 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2242__u252D_((int)(arg7), (java.lang.String)(recoveredValue93), (boolean)(((1 & 1) != 0)));
            java.lang.String recoveredValue101 = recoveredValue100;
            ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue6));
            return (java.lang.String)(recoveredValue101);
         }
      }
   }
}
