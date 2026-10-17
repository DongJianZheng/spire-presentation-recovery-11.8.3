package com.spire.presentation.packages;

import java.util.Date;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class sprfbka {
   public static String spr_u2512__u2449__uFEFF__u2014_/* $VF was: spr┒⑉﻿— */(String s, Date date) {
      Matcher matcher;
      if ((matcher = Pattern.compile(sprxjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("g7+@f0a6g7+@f")).matcher(s)).matches()) {
         int i = date.getMonth() + 1;
         int j = sprpkja.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(matcher.group(1));
         int k = sprpkja.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(matcher.group(2));
         String s1 = sprkto.spr_u2156__u201C_/* $VF was: spr⅖“ */(",u*k,t*");
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = j;
         aobject[1] = k < i ? i : k;
         return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
      } else {
         return s;
      }
   }

   public static boolean spr_u2525__u2449__uFEFF__u2014_(com.spire.presentation.packages.sprtvja arg0, com.spire.presentation.packages.sprheka arg1, java.lang.String[] arg2) {
      if (!(arg0 != null)) {
         return ((0 & 1) != 0);
      }
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprheka)(arg1)).spr_u2019__u2018_();
      java.lang.String recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = "E\u0000\r)\u0002,\u000ea";
      java.lang.String recoveredValue3 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
      java.lang.String recoveredValue4 = ".";
      java.lang.String recoveredValue5 = ((java.lang.String)(recoveredValue0)).replace((java.lang.CharSequence)(recoveredValue3), (java.lang.CharSequence)(recoveredValue4));
      java.lang.String recoveredValue6 = "y\u0006;*\"!y";
      java.lang.String recoveredValue7 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue6));
      java.lang.String recoveredValue8 = ".";
      java.lang.String recoveredValue9 = ((java.lang.String)(recoveredValue5)).replace((java.lang.CharSequence)(recoveredValue7), (java.lang.CharSequence)(recoveredValue8));
      java.lang.String recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprzxja[] recoveredValue11 = ((com.spire.presentation.packages.sprheka)(arg1)).spr_u2510__u250E_();
      com.spire.presentation.packages.sprzxja[] recoveredValue12 = recoveredValue11;
      java.lang.Object recoveredValue13 = null;
      java.lang.Object recoveredValue14 = null;
      com.spire.presentation.packages.sprvxja[] recoveredValue15 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u233A__u2449__uFEFF__u2014_();
      com.spire.presentation.packages.sprvxja[] recoveredValue16 = recoveredValue15;
      int recoveredValue17 = recoveredValue15.length;
      int recoveredValue18 = recoveredValue17;
      int recoveredValue19 = 0;
      com.spire.presentation.packages.sprzxja recoveredValue20 = (com.spire.presentation.packages.sprzxja)((com.spire.presentation.packages.sprzxja)(recoveredValue13));
      com.spire.presentation.packages.sprvxja recoveredValue21 = (com.spire.presentation.packages.sprvxja)((com.spire.presentation.packages.sprvxja)(recoveredValue14));
      int recoveredValue22 = (int)(recoveredValue19);
      int recoveredValue23 = (int)(0);
      looprecoveredValue24: while (true) {
         if (recoveredValue23 >= recoveredValue18) {
            if (!(recoveredValue21 != null)) {
               return ((0 & 1) != 0);
            }
            java.lang.Boolean recoveredValue25 = com.spire.presentation.packages.sprfbka.spr_u21AE__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprtvja)(arg0));
            boolean recoveredValue26 = ((java.lang.Boolean)(recoveredValue25)).booleanValue();
            if (!((recoveredValue26 ? 1 : 0) == 0)) {
               java.lang.String recoveredValue27 = "Your license has been blacklisted, please contact E-ICEBLUE sales to obtain a new license.";
               ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
               ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2242__u244A__uFEFF__u2014_((java.lang.String)(recoveredValue27));
               return ((0 & 1) != 0);
            }
            com.spire.presentation.packages.sprnaka recoveredValue28 = ((com.spire.presentation.packages.sprvxja)(recoveredValue21)).spr_u2542__u2449__uFEFF__u2014_();
            com.spire.presentation.packages.sprkwja recoveredValue29 = ((com.spire.presentation.packages.sprnaka)(recoveredValue28)).spr_u252F__u2449__uFEFF__u2014_();
            com.spire.presentation.packages.sprkwja recoveredValue30 = recoveredValue29;
            com.spire.presentation.packages.sprkwja recoveredValue31 = com.spire.presentation.packages.sprkwja.spr_u2018_;
            joinrecoveredValue32: {
      if (((java.lang.Object)(recoveredValue29)) != ((java.lang.Object)(recoveredValue31))) {
               
               break joinrecoveredValue32;
            } else {
               java.lang.String recoveredValue34 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2509__u244A__uFEFF__u2014_();
               boolean recoveredValue35 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue34));
               if (!((recoveredValue35 ? 1 : 0) == 0)) {
                  return ((0 & 1) != 0);
               }
               java.util.Map recoveredValue36 = com.spire.presentation.packages.sprnzja.spr_u2449__u2449__uFEFF__u2014_();
               java.util.Map recoveredValue37 = recoveredValue36;
               joinrecoveredValue38: {
         if (recoveredValue36 == null) {
                  
                  break joinrecoveredValue38;
               } else {
                  joinrecoveredValue40: {
            if (recoveredValue37 == null) {
                     
                     break joinrecoveredValue40;
                  } else {
                     java.lang.String recoveredValue42 = "\"\n,";
                     java.lang.String recoveredValue43 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue42));
                     boolean recoveredValue44 = ((java.util.Map)(recoveredValue37)).containsKey((java.lang.Object)(recoveredValue43));
                     if ((recoveredValue44 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue40;
                     } else {
                        java.lang.String recoveredValue46 = ",'";
                        java.lang.String recoveredValue47 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue46));
                        boolean recoveredValue48 = ((java.util.Map)(recoveredValue37)).containsKey((java.lang.Object)(recoveredValue47));
                        if ((recoveredValue48 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue40;
                        } else {
                           java.lang.String recoveredValue50 = "\"\n,";
                           java.lang.String recoveredValue51 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue50));
                           java.lang.Object recoveredValue52 = ((java.util.Map)(recoveredValue37)).get((java.lang.Object)(recoveredValue51));
                           java.lang.String recoveredValue53 = (java.lang.String)((java.lang.Object)(recoveredValue52));
                           boolean recoveredValue54 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue53));
                           if ((recoveredValue54 ? 1 : 0) != 0) {
                              
                              break joinrecoveredValue38;
                           } else {
                              java.lang.String recoveredValue56 = ",'";
                              java.lang.String recoveredValue57 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue56));
                              java.lang.Object recoveredValue58 = ((java.util.Map)(recoveredValue37)).get((java.lang.Object)(recoveredValue57));
                              java.lang.String recoveredValue59 = (java.lang.String)((java.lang.Object)(recoveredValue58));
                              boolean recoveredValue60 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue59));
                              if (!((recoveredValue60 ? 1 : 0) == 0)) {
                                 
                                 break joinrecoveredValue38;
                              }
                              
                              break joinrecoveredValue40;
                           }
                        }
                     }
                  }
                  }
                  java.lang.String recoveredValue63 = "\"\n,";
                  java.lang.String recoveredValue64 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue63));
                  java.lang.Object recoveredValue65 = ((java.util.Map)(recoveredValue37)).get((java.lang.Object)(recoveredValue64));
                  java.lang.String recoveredValue66 = (java.lang.String)((java.lang.Object)(recoveredValue65));
                  java.lang.String recoveredValue67 = recoveredValue66;
                  java.lang.String recoveredValue68 = ",'";
                  java.lang.String recoveredValue69 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue68));
                  java.lang.Object recoveredValue70 = ((java.util.Map)(recoveredValue37)).get((java.lang.Object)(recoveredValue69));
                  java.lang.String recoveredValue71 = (java.lang.String)((java.lang.Object)(recoveredValue70));
                  java.lang.String recoveredValue72 = recoveredValue71;
                  java.lang.String recoveredValue73 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2509__u244A__uFEFF__u2014_();
                  java.lang.String recoveredValue74 = com.spire.presentation.packages.spricka.spr_u25CD__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue73));
                  java.lang.String recoveredValue75 = recoveredValue74;
                  com.spire.presentation.packages.sprpeka recoveredValue77 = new com.spire.presentation.packages.sprpeka((java.lang.String)(recoveredValue75));
                  com.spire.presentation.packages.sprpeka recoveredValue78 = recoveredValue77;
                  java.lang.String recoveredValue79 = ((com.spire.presentation.packages.sprpeka)(recoveredValue77)).spr_u2242__u2449__uFEFF__u2014_();
                  boolean recoveredValue80 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue79));
                  joinrecoveredValue81: {
            if ((recoveredValue80 ? 1 : 0) != 0) {
                     
                     break joinrecoveredValue81;
                  } else {
                     java.lang.String recoveredValue83 = ((com.spire.presentation.packages.sprpeka)(recoveredValue78)).spr_u2046__u2449__uFEFF__u2014_();
                     boolean recoveredValue84 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue83));
                     if (!((recoveredValue84 ? 1 : 0) == 0)) {
                        
                        break joinrecoveredValue81;
                     }
                     java.lang.String recoveredValue86 = ((com.spire.presentation.packages.sprpeka)(recoveredValue78)).spr_u2046__u2449__uFEFF__u2014_();
                     boolean recoveredValue87 = ((java.lang.String)(recoveredValue86)).contains((java.lang.CharSequence)(recoveredValue67));
                     if ((recoveredValue87 ? 1 : 0) == 0) {
                        int recoveredValue88 = 0;
                        if (!(recoveredValue88 != 0)) {
                           return ((0 & 1) != 0);
                        }
                        
                        break joinrecoveredValue32;
                     } else {
                        java.lang.String recoveredValue90 = ((com.spire.presentation.packages.sprpeka)(recoveredValue78)).spr_u2242__u2449__uFEFF__u2014_();
                        boolean recoveredValue91 = ((java.lang.String)(recoveredValue90)).contains((java.lang.CharSequence)(recoveredValue72));
                        if ((recoveredValue91 ? 1 : 0) == 0) {
                           int recoveredValue92 = 0;
                           if (!(recoveredValue92 != 0)) {
                              return ((0 & 1) != 0);
                           }
                           
                           break joinrecoveredValue32;
                        } else {
                           int recoveredValue94 = 1;
                           if (!(recoveredValue94 != 0)) {
                              return ((0 & 1) != 0);
                           }
                           
                           break joinrecoveredValue32;
                        }
                     }
                  }
                  }
                  return ((0 & 1) != 0);
               }
               }
               return ((0 & 1) != 0);
            }
            }
            java.util.Date recoveredValue97 = new java.util.Date();
            java.util.Date recoveredValue98 = recoveredValue97;
            com.spire.presentation.packages.spryyja recoveredValue99 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2553__u2449__uFEFF__u2014_();
            joinrecoveredValue100: {
      if (recoveredValue99 == null) {
               
               break joinrecoveredValue100;
            } else {
               com.spire.presentation.packages.spryyja recoveredValue102 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2553__u2449__uFEFF__u2014_();
               int recoveredValue103 = ((com.spire.presentation.packages.spryyja)(recoveredValue102)).spr_u215D__u21C7__uFEFF__u2014_((int)(1), (int)(5));
               if (recoveredValue103 != 0) {
                  
                  break joinrecoveredValue100;
               } else {
                  com.spire.presentation.packages.sprnaka recoveredValue105 = ((com.spire.presentation.packages.sprvxja)(recoveredValue21)).spr_u2542__u2449__uFEFF__u2014_();
                  java.lang.Boolean recoveredValue106 = ((com.spire.presentation.packages.sprnaka)(recoveredValue105)).spr_u2532__u2449__uFEFF__u2014_();
                  boolean recoveredValue107 = ((java.lang.Boolean)(recoveredValue106)).booleanValue();
                  if ((recoveredValue107 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue100;
                  } else {
                     java.util.Date recoveredValue109 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                     int recoveredValue110 = ((java.util.Date)(recoveredValue109)).compareTo((java.util.Date)(recoveredValue98));
                     int recoveredValue114;
                     joinrecoveredValue111: {
               if (recoveredValue110 >= 0) {
                        recoveredValue114 = (int)(0);
                        break joinrecoveredValue111;
                     } else {
                        recoveredValue114 = (int)(1);
                        break joinrecoveredValue111;
                     }
                     }
                     ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue114 & 1) != 0)));
                     
                     break joinrecoveredValue100;
                  }
               }
            }
            }
            boolean recoveredValue116 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
            if (!((recoveredValue116 ? 1 : 0) == 0)) {
               return ((0 & 1) != 0);
            }
            com.spire.presentation.packages.sprscka recoveredValue117 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
            com.spire.presentation.packages.sprscka recoveredValue118 = com.spire.presentation.packages.sprscka.spr_u2020_;
            joinrecoveredValue119: {
      if (((java.lang.Object)(recoveredValue117)) == ((java.lang.Object)(recoveredValue118))) {
               java.util.Date recoveredValue120 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
               int recoveredValue121 = ((java.util.Date)(recoveredValue120)).compareTo((java.util.Date)(recoveredValue98));
               int recoveredValue125;
               joinrecoveredValue122: {
         if (recoveredValue121 >= 0) {
                  recoveredValue125 = (int)(0);
                  break joinrecoveredValue122;
               } else {
                  recoveredValue125 = (int)(1);
                  break joinrecoveredValue122;
               }
               }
               ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue125 & 1) != 0)));
               
               break joinrecoveredValue119;
            } else {
               com.spire.presentation.packages.sprscka recoveredValue127 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
               com.spire.presentation.packages.sprscka recoveredValue128 = com.spire.presentation.packages.sprscka.spr_u2031_;
               if (((java.lang.Object)(recoveredValue127)) != ((java.lang.Object)(recoveredValue128))) {
                  
                  break joinrecoveredValue119;
               } else {
                  java.util.Date recoveredValue130 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                  int recoveredValue131 = ((java.util.Date)(recoveredValue130)).compareTo((java.util.Date)(recoveredValue98));
                  int recoveredValue135;
                  joinrecoveredValue132: {
            if (recoveredValue131 >= 0) {
                     recoveredValue135 = (int)(0);
                     break joinrecoveredValue132;
                  } else {
                     recoveredValue135 = (int)(1);
                     break joinrecoveredValue132;
                  }
                  }
                  ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue135 & 1) != 0)));
                  
                  break joinrecoveredValue119;
               }
            }
            }
            boolean recoveredValue137 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
            if (!((recoveredValue137 ? 1 : 0) == 0)) {
               return ((0 & 1) != 0);
            }
            java.util.Date recoveredValue138 = ((com.spire.presentation.packages.sprheka)(arg1)).spr_u222D__u244A__uFEFF__u2014_();
            java.util.Date recoveredValue139 = recoveredValue138;
            joinrecoveredValue140: {
      if (recoveredValue138 == null) {
               
               break joinrecoveredValue140;
            } else {
               java.util.Date recoveredValue142 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
               int recoveredValue143 = ((java.util.Date)(recoveredValue142)).compareTo((java.util.Date)(recoveredValue139));
               int recoveredValue147;
               joinrecoveredValue144: {
         if (recoveredValue143 >= 0) {
                  recoveredValue147 = (int)(0);
                  break joinrecoveredValue144;
               } else {
                  recoveredValue147 = (int)(1);
                  break joinrecoveredValue144;
               }
               }
               ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue147 & 1) != 0)));
               
               break joinrecoveredValue140;
            }
            }
            boolean recoveredValue149 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
            if (!((recoveredValue149 ? 1 : 0) == 0)) {
               return ((0 & 1) != 0);
            }
            java.util.Date recoveredValue154 = new java.util.Date((long)((((((java.util.Date)((((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_()))).getTime()) - 189216000000L))));
            int recoveredValue155 = ((java.util.Date)(recoveredValue154)).compareTo((java.util.Date)(recoveredValue98));
            int recoveredValue159;
            joinrecoveredValue156: {
      if (recoveredValue155 <= 0) {
               recoveredValue159 = (int)(0);
               break joinrecoveredValue156;
            } else {
               recoveredValue159 = (int)(1);
               break joinrecoveredValue156;
            }
            }
            ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue159 & 1) != 0)));
            boolean recoveredValue160 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
            if (!((recoveredValue160 ? 1 : 0) == 0)) {
               return ((0 & 1) != 0);
            }
            java.util.Date recoveredValue161 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u250A__u2449__uFEFF__u2014_();
            java.util.Date recoveredValue162 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
            int recoveredValue163 = com.spire.presentation.packages.sprfbka.spr_u224C__u244A__uFEFF__u2014_((java.util.Date)(recoveredValue161), (java.util.Date)(recoveredValue162));
            int recoveredValue164 = recoveredValue163;
            java.lang.String recoveredValue165 = ((com.spire.presentation.packages.sprvxja)(recoveredValue21)).spr_u201D_();
            java.util.Date recoveredValue166 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u250A__u2449__uFEFF__u2014_();
            java.lang.String recoveredValue167 = com.spire.presentation.packages.sprfbka.spr_u2512__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue165), (java.util.Date)(recoveredValue166));
            java.lang.String recoveredValue168 = recoveredValue167;
            java.lang.String recoveredValue183;
            joinrecoveredValue169: {
      if (recoveredValue20 == null) {
               java.lang.String recoveredValue170 = "4[2E4Z2";
               java.lang.String recoveredValue171 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue170));
               java.lang.Object[] recoveredValue172 = new java.lang.Object[2];
               com.spire.presentation.packages.spryyja recoveredValue173 = ((com.spire.presentation.packages.sprheka)(arg1)).spr_u201D_();
               int recoveredValue174 = ((com.spire.presentation.packages.spryyja)(recoveredValue173)).spr_u2476__uFE34_();
               java.lang.Integer recoveredValue175 = java.lang.Integer.valueOf((int)(recoveredValue174));
               ((java.lang.Object[])(recoveredValue172))[0] = recoveredValue175;
               com.spire.presentation.packages.spryyja recoveredValue176 = ((com.spire.presentation.packages.sprheka)(arg1)).spr_u201D_();
               int recoveredValue177 = ((com.spire.presentation.packages.spryyja)(recoveredValue176)).spr_u25A2__uFE34_();
               java.lang.Integer recoveredValue178 = java.lang.Integer.valueOf((int)(recoveredValue177));
               ((java.lang.Object[])(recoveredValue172))[1] = recoveredValue178;
               java.lang.String recoveredValue179 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue171), (java.lang.Object[])(recoveredValue172));
               recoveredValue183 = (java.lang.String)(recoveredValue179);
               break joinrecoveredValue169;
            } else {
               java.lang.String recoveredValue181 = ((com.spire.presentation.packages.sprzxja)(recoveredValue20)).spr_u201D_();
               recoveredValue183 = (java.lang.String)(recoveredValue181);
               break joinrecoveredValue169;
            }
            }
            int recoveredValue184 = com.spire.presentation.packages.sprfbka.spr_u2476__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue167), (java.lang.String)(recoveredValue183));
            int recoveredValue185 = recoveredValue184;
            joinrecoveredValue186: {
      if (recoveredValue184 <= recoveredValue164) {
               
               break joinrecoveredValue186;
            } else {
               ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
               
               break joinrecoveredValue186;
            }
            }
            boolean recoveredValue189 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
            if (!((recoveredValue189 ? 1 : 0) == 0)) {
               return ((0 & 1) != 0);
            }
            boolean recoveredValue190 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
            joinrecoveredValue191: {
      if ((recoveredValue190 ? 1 : 0) != 0) {
               
               break joinrecoveredValue191;
            } else {
               boolean recoveredValue193 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2103__u2449__uFEFF__u2014_();
               if ((recoveredValue193 ? 1 : 0) != 0) {
                  
                  break joinrecoveredValue191;
               } else {
                  com.spire.presentation.packages.sprkwja recoveredValue195 = com.spire.presentation.packages.sprkwja.spr_u2018_;
                  if (((java.lang.Object)(recoveredValue30)) == ((java.lang.Object)(recoveredValue195))) {
                     
                     break joinrecoveredValue191;
                  } else {
                     java.util.Date recoveredValue197 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                     java.util.Date recoveredValue199 = new java.util.Date();
                     int recoveredValue200 = ((java.util.Date)(recoveredValue197)).compareTo((java.util.Date)(recoveredValue199));
                     if (!(recoveredValue200 < 0)) {
                        try {
                           boolean recoveredValue201 = com.spire.presentation.packages.sprgxja.spr_u2156__u2447__uFEFF__u2014_();
                           if (!((recoveredValue201 ? 1 : 0) == 0)) {
                              ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                              return ((0 & 1) != 0);
                           }
                           com.spire.presentation.packages.spryxja recoveredValue203 = new com.spire.presentation.packages.spryxja((com.spire.presentation.packages.sprtvja)(arg0), (com.spire.presentation.packages.sprvxja)(recoveredValue21), (com.spire.presentation.packages.sprkwja)(recoveredValue30), (java.util.Date)(recoveredValue139));
                           boolean recoveredValue204 = com.spire.presentation.packages.sprgbka.spr_u2543__u2449__uFEFF__u2014_((com.spire.presentation.packages.spryxja)(recoveredValue203), (java.lang.String[])(arg2));
                           return recoveredValue204;
                        } catch (java.lang.Exception recoveredValue205) {
                           java.lang.String recoveredValue206 = ((java.lang.Exception)(recoveredValue205)).getMessage();
                           ((java.lang.Object[])(arg2))[0] = recoveredValue206;
                           return ((0 & 1) != 0);
                        }
                     }
                     
                     break joinrecoveredValue191;
                  }
               }
            }
            }
            com.spire.presentation.packages.sprscka recoveredValue208 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
            com.spire.presentation.packages.sprscka recoveredValue209 = com.spire.presentation.packages.sprscka.spr_u2031_;
            joinrecoveredValue210: {
      if (((java.lang.Object)(recoveredValue208)) == ((java.lang.Object)(recoveredValue209))) {
               com.spire.presentation.packages.sprscka recoveredValue211 = com.spire.presentation.packages.sprscka.spr_u00B6_;
               ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u253B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprscka)(recoveredValue211));
               
               break joinrecoveredValue210;
            } else {
               com.spire.presentation.packages.sprscka recoveredValue213 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
               com.spire.presentation.packages.sprscka recoveredValue214 = com.spire.presentation.packages.sprscka.spr_u201D_;
               if (((java.lang.Object)(recoveredValue213)) != ((java.lang.Object)(recoveredValue214))) {
                  
                  break joinrecoveredValue210;
               } else {
                  com.spire.presentation.packages.sprscka recoveredValue216 = com.spire.presentation.packages.sprscka.spr_u00B6_;
                  ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u253B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprscka)(recoveredValue216));
                  
                  break joinrecoveredValue210;
               }
            }
            }
            ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2530__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvxja)(recoveredValue21));
            return ((0 & 1) != 0);
         } else {
            com.spire.presentation.packages.sprvxja recoveredValue218 = recoveredValue16[recoveredValue22];
            com.spire.presentation.packages.sprvxja recoveredValue219 = recoveredValue218;
            java.lang.String recoveredValue220 = ((com.spire.presentation.packages.sprvxja)(recoveredValue218)).spr_u232D__uFEFF__u2014_();
            java.lang.String recoveredValue221 = "E\u0000\r)\u0002,\u000ea";
            java.lang.String recoveredValue222 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue221));
            java.lang.String recoveredValue223 = ".";
            java.lang.String recoveredValue224 = ((java.lang.String)(recoveredValue220)).replace((java.lang.CharSequence)(recoveredValue222), (java.lang.CharSequence)(recoveredValue223));
            java.lang.String recoveredValue225 = "y\u0006;*\"!y";
            java.lang.String recoveredValue226 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue225));
            java.lang.String recoveredValue227 = ".";
            java.lang.String recoveredValue228 = ((java.lang.String)(recoveredValue224)).replace((java.lang.CharSequence)(recoveredValue226), (java.lang.CharSequence)(recoveredValue227));
            java.lang.String recoveredValue229 = recoveredValue228;
            com.spire.presentation.packages.spryyja recoveredValue230 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2587__u2449__uFEFF__u2014_();
            if (recoveredValue230 == null) {
               com.spire.presentation.packages.spryyja recoveredValue231 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2587__u2449__uFEFF__u2014_();
               if (recoveredValue231 != null) {
                  int recoveredValue232 = recoveredValue22 + (1);
                  com.spire.presentation.packages.sprzxja recoveredValue233 = (com.spire.presentation.packages.sprzxja)(recoveredValue20);
                  com.spire.presentation.packages.sprvxja recoveredValue234 = (com.spire.presentation.packages.sprvxja)(recoveredValue21);
                  int recoveredValue235 = (int)(recoveredValue232);
                  int recoveredValue236 = (int)(recoveredValue232);
                  recoveredValue20 = recoveredValue233;
                  recoveredValue21 = recoveredValue234;
                  recoveredValue22 = recoveredValue235;
                  recoveredValue23 = recoveredValue236;
                  continue looprecoveredValue24;
               } else {
                  com.spire.presentation.packages.spryyja recoveredValue237 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2553__u2449__uFEFF__u2014_();
                  int recoveredValue238 = ((com.spire.presentation.packages.spryyja)(recoveredValue237)).spr_u215D__u21C7__uFEFF__u2014_((int)(1), (int)(3));
                  if (recoveredValue238 < 0) {
                     int recoveredValue239 = recoveredValue22 + (1);
                     com.spire.presentation.packages.sprzxja recoveredValue240 = (com.spire.presentation.packages.sprzxja)(recoveredValue20);
                     com.spire.presentation.packages.sprvxja recoveredValue241 = (com.spire.presentation.packages.sprvxja)(recoveredValue21);
                     int recoveredValue242 = (int)(recoveredValue239);
                     int recoveredValue243 = (int)(recoveredValue239);
                     recoveredValue20 = recoveredValue240;
                     recoveredValue21 = recoveredValue241;
                     recoveredValue22 = recoveredValue242;
                     recoveredValue23 = recoveredValue243;
                     continue looprecoveredValue24;
                  } else {
                     if (recoveredValue12 == null) {
                        int recoveredValue244 = recoveredValue22 + (1);
                        com.spire.presentation.packages.sprzxja recoveredValue245 = (com.spire.presentation.packages.sprzxja)(recoveredValue20);
                        com.spire.presentation.packages.sprvxja recoveredValue246 = (com.spire.presentation.packages.sprvxja)(recoveredValue21);
                        int recoveredValue247 = (int)(recoveredValue244);
                        int recoveredValue248 = (int)(recoveredValue244);
                        recoveredValue20 = recoveredValue245;
                        recoveredValue21 = recoveredValue246;
                        recoveredValue22 = recoveredValue247;
                        recoveredValue23 = recoveredValue248;
                        continue looprecoveredValue24;
                     } else {
                        int recoveredValue249 = recoveredValue12.length;
                        if (recoveredValue249 <= 0) {
                           int recoveredValue250 = recoveredValue22 + (1);
                           com.spire.presentation.packages.sprzxja recoveredValue251 = (com.spire.presentation.packages.sprzxja)(recoveredValue20);
                           com.spire.presentation.packages.sprvxja recoveredValue252 = (com.spire.presentation.packages.sprvxja)(recoveredValue21);
                           int recoveredValue253 = (int)(recoveredValue250);
                           int recoveredValue254 = (int)(recoveredValue250);
                           recoveredValue20 = recoveredValue251;
                           recoveredValue21 = recoveredValue252;
                           recoveredValue22 = recoveredValue253;
                           recoveredValue23 = recoveredValue254;
                           continue looprecoveredValue24;
                        } else {
                           com.spire.presentation.packages.sprzxja[] recoveredValue255 = recoveredValue12;
                           int recoveredValue256 = recoveredValue12.length;
                           int recoveredValue257 = recoveredValue256;
                           int recoveredValue258 = 0;
                           com.spire.presentation.packages.sprzxja recoveredValue259 = (com.spire.presentation.packages.sprzxja)(recoveredValue20);
                           com.spire.presentation.packages.sprvxja recoveredValue260 = (com.spire.presentation.packages.sprvxja)(recoveredValue21);
                           int recoveredValue261 = (int)(recoveredValue258);
                           int recoveredValue262 = (int)(0);
                           looprecoveredValue263: while (true) {
                              if (recoveredValue262 >= recoveredValue257) {
                                 if (recoveredValue260 == null) {
                                    int recoveredValue264 = recoveredValue22 + (1);
                                    com.spire.presentation.packages.sprzxja recoveredValue265 = (com.spire.presentation.packages.sprzxja)(recoveredValue259);
                                    com.spire.presentation.packages.sprvxja recoveredValue266 = (com.spire.presentation.packages.sprvxja)(recoveredValue260);
                                    int recoveredValue267 = (int)(recoveredValue264);
                                    int recoveredValue268 = (int)(recoveredValue264);
                                    recoveredValue20 = recoveredValue265;
                                    recoveredValue21 = recoveredValue266;
                                    recoveredValue22 = recoveredValue267;
                                    recoveredValue23 = recoveredValue268;
                                    continue looprecoveredValue24;
                                 } else {
                                    if (!(recoveredValue260 != null)) {
                                       return ((0 & 1) != 0);
                                    }
                                    java.lang.Boolean recoveredValue269 = com.spire.presentation.packages.sprfbka.spr_u21AE__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprtvja)(arg0));
                                    boolean recoveredValue270 = ((java.lang.Boolean)(recoveredValue269)).booleanValue();
                                    if (!((recoveredValue270 ? 1 : 0) == 0)) {
                                       java.lang.String recoveredValue271 = "Your license has been blacklisted, please contact E-ICEBLUE sales to obtain a new license.";
                                       ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                                       ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2242__u244A__uFEFF__u2014_((java.lang.String)(recoveredValue271));
                                       return ((0 & 1) != 0);
                                    }
                                    com.spire.presentation.packages.sprnaka recoveredValue272 = ((com.spire.presentation.packages.sprvxja)(recoveredValue260)).spr_u2542__u2449__uFEFF__u2014_();
                                    com.spire.presentation.packages.sprkwja recoveredValue273 = ((com.spire.presentation.packages.sprnaka)(recoveredValue272)).spr_u252F__u2449__uFEFF__u2014_();
                                    com.spire.presentation.packages.sprkwja recoveredValue274 = recoveredValue273;
                                    com.spire.presentation.packages.sprkwja recoveredValue275 = com.spire.presentation.packages.sprkwja.spr_u2018_;
                                    joinrecoveredValue276: {
                              if (((java.lang.Object)(recoveredValue273)) != ((java.lang.Object)(recoveredValue275))) {
                                       
                                       break joinrecoveredValue276;
                                    } else {
                                       java.lang.String recoveredValue278 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2509__u244A__uFEFF__u2014_();
                                       boolean recoveredValue279 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue278));
                                       if (!((recoveredValue279 ? 1 : 0) == 0)) {
                                          return ((0 & 1) != 0);
                                       }
                                       java.util.Map recoveredValue280 = com.spire.presentation.packages.sprnzja.spr_u2449__u2449__uFEFF__u2014_();
                                       java.util.Map recoveredValue281 = recoveredValue280;
                                       joinrecoveredValue282: {
                                 if (recoveredValue280 == null) {
                                          
                                          break joinrecoveredValue282;
                                       } else {
                                          joinrecoveredValue284: {
                                    if (recoveredValue281 == null) {
                                             
                                             break joinrecoveredValue284;
                                          } else {
                                             java.lang.String recoveredValue286 = "\"\n,";
                                             java.lang.String recoveredValue287 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue286));
                                             boolean recoveredValue288 = ((java.util.Map)(recoveredValue281)).containsKey((java.lang.Object)(recoveredValue287));
                                             if ((recoveredValue288 ? 1 : 0) == 0) {
                                                
                                                break joinrecoveredValue284;
                                             } else {
                                                java.lang.String recoveredValue290 = ",'";
                                                java.lang.String recoveredValue291 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue290));
                                                boolean recoveredValue292 = ((java.util.Map)(recoveredValue281)).containsKey((java.lang.Object)(recoveredValue291));
                                                if ((recoveredValue292 ? 1 : 0) == 0) {
                                                   
                                                   break joinrecoveredValue284;
                                                } else {
                                                   java.lang.String recoveredValue294 = "\"\n,";
                                                   java.lang.String recoveredValue295 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue294));
                                                   java.lang.Object recoveredValue296 = ((java.util.Map)(recoveredValue281)).get((java.lang.Object)(recoveredValue295));
                                                   java.lang.String recoveredValue297 = (java.lang.String)((java.lang.Object)(recoveredValue296));
                                                   boolean recoveredValue298 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue297));
                                                   if ((recoveredValue298 ? 1 : 0) != 0) {
                                                      
                                                      break joinrecoveredValue282;
                                                   } else {
                                                      java.lang.String recoveredValue300 = ",'";
                                                      java.lang.String recoveredValue301 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue300));
                                                      java.lang.Object recoveredValue302 = ((java.util.Map)(recoveredValue281)).get((java.lang.Object)(recoveredValue301));
                                                      java.lang.String recoveredValue303 = (java.lang.String)((java.lang.Object)(recoveredValue302));
                                                      boolean recoveredValue304 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue303));
                                                      if (!((recoveredValue304 ? 1 : 0) == 0)) {
                                                         
                                                         break joinrecoveredValue282;
                                                      }
                                                      
                                                      break joinrecoveredValue284;
                                                   }
                                                }
                                             }
                                          }
                                          }
                                          java.lang.String recoveredValue307 = "\"\n,";
                                          java.lang.String recoveredValue308 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue307));
                                          java.lang.Object recoveredValue309 = ((java.util.Map)(recoveredValue281)).get((java.lang.Object)(recoveredValue308));
                                          java.lang.String recoveredValue310 = (java.lang.String)((java.lang.Object)(recoveredValue309));
                                          java.lang.String recoveredValue311 = recoveredValue310;
                                          java.lang.String recoveredValue312 = ",'";
                                          java.lang.String recoveredValue313 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue312));
                                          java.lang.Object recoveredValue314 = ((java.util.Map)(recoveredValue281)).get((java.lang.Object)(recoveredValue313));
                                          java.lang.String recoveredValue315 = (java.lang.String)((java.lang.Object)(recoveredValue314));
                                          java.lang.String recoveredValue316 = recoveredValue315;
                                          java.lang.String recoveredValue317 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2509__u244A__uFEFF__u2014_();
                                          java.lang.String recoveredValue318 = com.spire.presentation.packages.spricka.spr_u25CD__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue317));
                                          java.lang.String recoveredValue319 = recoveredValue318;
                                          com.spire.presentation.packages.sprpeka recoveredValue321 = new com.spire.presentation.packages.sprpeka((java.lang.String)(recoveredValue319));
                                          com.spire.presentation.packages.sprpeka recoveredValue322 = recoveredValue321;
                                          java.lang.String recoveredValue323 = ((com.spire.presentation.packages.sprpeka)(recoveredValue321)).spr_u2242__u2449__uFEFF__u2014_();
                                          boolean recoveredValue324 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue323));
                                          joinrecoveredValue325: {
                                    if ((recoveredValue324 ? 1 : 0) != 0) {
                                             
                                             break joinrecoveredValue325;
                                          } else {
                                             java.lang.String recoveredValue327 = ((com.spire.presentation.packages.sprpeka)(recoveredValue322)).spr_u2046__u2449__uFEFF__u2014_();
                                             boolean recoveredValue328 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue327));
                                             if (!((recoveredValue328 ? 1 : 0) == 0)) {
                                                
                                                break joinrecoveredValue325;
                                             }
                                             java.lang.String recoveredValue330 = ((com.spire.presentation.packages.sprpeka)(recoveredValue322)).spr_u2046__u2449__uFEFF__u2014_();
                                             boolean recoveredValue331 = ((java.lang.String)(recoveredValue330)).contains((java.lang.CharSequence)(recoveredValue311));
                                             if ((recoveredValue331 ? 1 : 0) == 0) {
                                                int recoveredValue332 = 0;
                                                if (!(recoveredValue332 != 0)) {
                                                   return ((0 & 1) != 0);
                                                }
                                                
                                                break joinrecoveredValue276;
                                             } else {
                                                java.lang.String recoveredValue334 = ((com.spire.presentation.packages.sprpeka)(recoveredValue322)).spr_u2242__u2449__uFEFF__u2014_();
                                                boolean recoveredValue335 = ((java.lang.String)(recoveredValue334)).contains((java.lang.CharSequence)(recoveredValue316));
                                                if ((recoveredValue335 ? 1 : 0) == 0) {
                                                   int recoveredValue336 = 0;
                                                   if (!(recoveredValue336 != 0)) {
                                                      return ((0 & 1) != 0);
                                                   }
                                                   
                                                   break joinrecoveredValue276;
                                                } else {
                                                   int recoveredValue338 = 1;
                                                   if (!(recoveredValue338 != 0)) {
                                                      return ((0 & 1) != 0);
                                                   }
                                                   
                                                   break joinrecoveredValue276;
                                                }
                                             }
                                          }
                                          }
                                          return ((0 & 1) != 0);
                                       }
                                       }
                                       return ((0 & 1) != 0);
                                    }
                                    }
                                    java.util.Date recoveredValue341 = new java.util.Date();
                                    java.util.Date recoveredValue342 = recoveredValue341;
                                    com.spire.presentation.packages.spryyja recoveredValue343 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2553__u2449__uFEFF__u2014_();
                                    joinrecoveredValue344: {
                              if (recoveredValue343 == null) {
                                       
                                       break joinrecoveredValue344;
                                    } else {
                                       com.spire.presentation.packages.spryyja recoveredValue346 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2553__u2449__uFEFF__u2014_();
                                       int recoveredValue347 = ((com.spire.presentation.packages.spryyja)(recoveredValue346)).spr_u215D__u21C7__uFEFF__u2014_((int)(1), (int)(5));
                                       if (recoveredValue347 != 0) {
                                          
                                          break joinrecoveredValue344;
                                       } else {
                                          com.spire.presentation.packages.sprnaka recoveredValue349 = ((com.spire.presentation.packages.sprvxja)(recoveredValue260)).spr_u2542__u2449__uFEFF__u2014_();
                                          java.lang.Boolean recoveredValue350 = ((com.spire.presentation.packages.sprnaka)(recoveredValue349)).spr_u2532__u2449__uFEFF__u2014_();
                                          boolean recoveredValue351 = ((java.lang.Boolean)(recoveredValue350)).booleanValue();
                                          if ((recoveredValue351 ? 1 : 0) == 0) {
                                             
                                             break joinrecoveredValue344;
                                          } else {
                                             java.util.Date recoveredValue353 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                             int recoveredValue354 = ((java.util.Date)(recoveredValue353)).compareTo((java.util.Date)(recoveredValue342));
                                             int recoveredValue358;
                                             joinrecoveredValue355: {
                                       if (recoveredValue354 >= 0) {
                                                recoveredValue358 = (int)(0);
                                                break joinrecoveredValue355;
                                             } else {
                                                recoveredValue358 = (int)(1);
                                                break joinrecoveredValue355;
                                             }
                                             }
                                             ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue358 & 1) != 0)));
                                             
                                             break joinrecoveredValue344;
                                          }
                                       }
                                    }
                                    }
                                    boolean recoveredValue360 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                    if (!((recoveredValue360 ? 1 : 0) == 0)) {
                                       return ((0 & 1) != 0);
                                    }
                                    com.spire.presentation.packages.sprscka recoveredValue361 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                    com.spire.presentation.packages.sprscka recoveredValue362 = com.spire.presentation.packages.sprscka.spr_u2020_;
                                    joinrecoveredValue363: {
                              if (((java.lang.Object)(recoveredValue361)) == ((java.lang.Object)(recoveredValue362))) {
                                       java.util.Date recoveredValue364 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                       int recoveredValue365 = ((java.util.Date)(recoveredValue364)).compareTo((java.util.Date)(recoveredValue342));
                                       int recoveredValue369;
                                       joinrecoveredValue366: {
                                 if (recoveredValue365 >= 0) {
                                          recoveredValue369 = (int)(0);
                                          break joinrecoveredValue366;
                                       } else {
                                          recoveredValue369 = (int)(1);
                                          break joinrecoveredValue366;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue369 & 1) != 0)));
                                       
                                       break joinrecoveredValue363;
                                    } else {
                                       com.spire.presentation.packages.sprscka recoveredValue371 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                       com.spire.presentation.packages.sprscka recoveredValue372 = com.spire.presentation.packages.sprscka.spr_u2031_;
                                       if (((java.lang.Object)(recoveredValue371)) != ((java.lang.Object)(recoveredValue372))) {
                                          
                                          break joinrecoveredValue363;
                                       } else {
                                          java.util.Date recoveredValue374 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                          int recoveredValue375 = ((java.util.Date)(recoveredValue374)).compareTo((java.util.Date)(recoveredValue342));
                                          int recoveredValue379;
                                          joinrecoveredValue376: {
                                    if (recoveredValue375 >= 0) {
                                             recoveredValue379 = (int)(0);
                                             break joinrecoveredValue376;
                                          } else {
                                             recoveredValue379 = (int)(1);
                                             break joinrecoveredValue376;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue379 & 1) != 0)));
                                          
                                          break joinrecoveredValue363;
                                       }
                                    }
                                    }
                                    boolean recoveredValue381 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                    if (!((recoveredValue381 ? 1 : 0) == 0)) {
                                       return ((0 & 1) != 0);
                                    }
                                    java.util.Date recoveredValue382 = ((com.spire.presentation.packages.sprheka)(arg1)).spr_u222D__u244A__uFEFF__u2014_();
                                    java.util.Date recoveredValue383 = recoveredValue382;
                                    joinrecoveredValue384: {
                              if (recoveredValue382 == null) {
                                       
                                       break joinrecoveredValue384;
                                    } else {
                                       java.util.Date recoveredValue386 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                       int recoveredValue387 = ((java.util.Date)(recoveredValue386)).compareTo((java.util.Date)(recoveredValue383));
                                       int recoveredValue391;
                                       joinrecoveredValue388: {
                                 if (recoveredValue387 >= 0) {
                                          recoveredValue391 = (int)(0);
                                          break joinrecoveredValue388;
                                       } else {
                                          recoveredValue391 = (int)(1);
                                          break joinrecoveredValue388;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue391 & 1) != 0)));
                                       
                                       break joinrecoveredValue384;
                                    }
                                    }
                                    boolean recoveredValue393 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                    if (!((recoveredValue393 ? 1 : 0) == 0)) {
                                       return ((0 & 1) != 0);
                                    }
                                    java.util.Date recoveredValue398 = new java.util.Date((long)((((((java.util.Date)((((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_()))).getTime()) - 189216000000L))));
                                    int recoveredValue399 = ((java.util.Date)(recoveredValue398)).compareTo((java.util.Date)(recoveredValue342));
                                    int recoveredValue403;
                                    joinrecoveredValue400: {
                              if (recoveredValue399 <= 0) {
                                       recoveredValue403 = (int)(0);
                                       break joinrecoveredValue400;
                                    } else {
                                       recoveredValue403 = (int)(1);
                                       break joinrecoveredValue400;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue403 & 1) != 0)));
                                    boolean recoveredValue404 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                    if (!((recoveredValue404 ? 1 : 0) == 0)) {
                                       return ((0 & 1) != 0);
                                    }
                                    java.util.Date recoveredValue405 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u250A__u2449__uFEFF__u2014_();
                                    java.util.Date recoveredValue406 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                    int recoveredValue407 = com.spire.presentation.packages.sprfbka.spr_u224C__u244A__uFEFF__u2014_((java.util.Date)(recoveredValue405), (java.util.Date)(recoveredValue406));
                                    int recoveredValue408 = recoveredValue407;
                                    java.lang.String recoveredValue409 = ((com.spire.presentation.packages.sprvxja)(recoveredValue260)).spr_u201D_();
                                    java.util.Date recoveredValue410 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u250A__u2449__uFEFF__u2014_();
                                    java.lang.String recoveredValue411 = com.spire.presentation.packages.sprfbka.spr_u2512__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue409), (java.util.Date)(recoveredValue410));
                                    java.lang.String recoveredValue412 = recoveredValue411;
                                    java.lang.String recoveredValue427;
                                    joinrecoveredValue413: {
                              if (recoveredValue259 == null) {
                                       java.lang.String recoveredValue414 = "4[2E4Z2";
                                       java.lang.String recoveredValue415 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue414));
                                       java.lang.Object[] recoveredValue416 = new java.lang.Object[2];
                                       com.spire.presentation.packages.spryyja recoveredValue417 = ((com.spire.presentation.packages.sprheka)(arg1)).spr_u201D_();
                                       int recoveredValue418 = ((com.spire.presentation.packages.spryyja)(recoveredValue417)).spr_u2476__uFE34_();
                                       java.lang.Integer recoveredValue419 = java.lang.Integer.valueOf((int)(recoveredValue418));
                                       ((java.lang.Object[])(recoveredValue416))[0] = recoveredValue419;
                                       com.spire.presentation.packages.spryyja recoveredValue420 = ((com.spire.presentation.packages.sprheka)(arg1)).spr_u201D_();
                                       int recoveredValue421 = ((com.spire.presentation.packages.spryyja)(recoveredValue420)).spr_u25A2__uFE34_();
                                       java.lang.Integer recoveredValue422 = java.lang.Integer.valueOf((int)(recoveredValue421));
                                       ((java.lang.Object[])(recoveredValue416))[1] = recoveredValue422;
                                       java.lang.String recoveredValue423 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue415), (java.lang.Object[])(recoveredValue416));
                                       recoveredValue427 = (java.lang.String)(recoveredValue423);
                                       break joinrecoveredValue413;
                                    } else {
                                       java.lang.String recoveredValue425 = ((com.spire.presentation.packages.sprzxja)(recoveredValue259)).spr_u201D_();
                                       recoveredValue427 = (java.lang.String)(recoveredValue425);
                                       break joinrecoveredValue413;
                                    }
                                    }
                                    int recoveredValue428 = com.spire.presentation.packages.sprfbka.spr_u2476__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue411), (java.lang.String)(recoveredValue427));
                                    int recoveredValue429 = recoveredValue428;
                                    joinrecoveredValue430: {
                              if (recoveredValue428 <= recoveredValue408) {
                                       
                                       break joinrecoveredValue430;
                                    } else {
                                       ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                                       
                                       break joinrecoveredValue430;
                                    }
                                    }
                                    boolean recoveredValue433 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                    if (!((recoveredValue433 ? 1 : 0) == 0)) {
                                       return ((0 & 1) != 0);
                                    }
                                    boolean recoveredValue434 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                    joinrecoveredValue435: {
                              if ((recoveredValue434 ? 1 : 0) != 0) {
                                       
                                       break joinrecoveredValue435;
                                    } else {
                                       boolean recoveredValue437 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2103__u2449__uFEFF__u2014_();
                                       if ((recoveredValue437 ? 1 : 0) != 0) {
                                          
                                          break joinrecoveredValue435;
                                       } else {
                                          com.spire.presentation.packages.sprkwja recoveredValue439 = com.spire.presentation.packages.sprkwja.spr_u2018_;
                                          if (((java.lang.Object)(recoveredValue274)) == ((java.lang.Object)(recoveredValue439))) {
                                             
                                             break joinrecoveredValue435;
                                          } else {
                                             java.util.Date recoveredValue441 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                             java.util.Date recoveredValue443 = new java.util.Date();
                                             int recoveredValue444 = ((java.util.Date)(recoveredValue441)).compareTo((java.util.Date)(recoveredValue443));
                                             if (!(recoveredValue444 < 0)) {
                                                try {
                                                   boolean recoveredValue445 = com.spire.presentation.packages.sprgxja.spr_u2156__u2447__uFEFF__u2014_();
                                                   if (!((recoveredValue445 ? 1 : 0) == 0)) {
                                                      ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                                                      return ((0 & 1) != 0);
                                                   }
                                                   com.spire.presentation.packages.spryxja recoveredValue447 = new com.spire.presentation.packages.spryxja((com.spire.presentation.packages.sprtvja)(arg0), (com.spire.presentation.packages.sprvxja)(recoveredValue260), (com.spire.presentation.packages.sprkwja)(recoveredValue274), (java.util.Date)(recoveredValue383));
                                                   boolean recoveredValue448 = com.spire.presentation.packages.sprgbka.spr_u2543__u2449__uFEFF__u2014_((com.spire.presentation.packages.spryxja)(recoveredValue447), (java.lang.String[])(arg2));
                                                   return recoveredValue448;
                                                } catch (java.lang.Exception recoveredValue449) {
                                                   java.lang.String recoveredValue450 = ((java.lang.Exception)(recoveredValue449)).getMessage();
                                                   ((java.lang.Object[])(arg2))[0] = recoveredValue450;
                                                   return ((0 & 1) != 0);
                                                }
                                             }
                                             
                                             break joinrecoveredValue435;
                                          }
                                       }
                                    }
                                    }
                                    com.spire.presentation.packages.sprscka recoveredValue452 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                    com.spire.presentation.packages.sprscka recoveredValue453 = com.spire.presentation.packages.sprscka.spr_u2031_;
                                    joinrecoveredValue454: {
                              if (((java.lang.Object)(recoveredValue452)) == ((java.lang.Object)(recoveredValue453))) {
                                       com.spire.presentation.packages.sprscka recoveredValue455 = com.spire.presentation.packages.sprscka.spr_u00B6_;
                                       ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u253B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprscka)(recoveredValue455));
                                       
                                       break joinrecoveredValue454;
                                    } else {
                                       com.spire.presentation.packages.sprscka recoveredValue457 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                       com.spire.presentation.packages.sprscka recoveredValue458 = com.spire.presentation.packages.sprscka.spr_u201D_;
                                       if (((java.lang.Object)(recoveredValue457)) != ((java.lang.Object)(recoveredValue458))) {
                                          
                                          break joinrecoveredValue454;
                                       } else {
                                          com.spire.presentation.packages.sprscka recoveredValue460 = com.spire.presentation.packages.sprscka.spr_u00B6_;
                                          ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u253B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprscka)(recoveredValue460));
                                          
                                          break joinrecoveredValue454;
                                       }
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2530__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvxja)(recoveredValue260));
                                    return ((0 & 1) != 0);
                                 }
                              } else {
                                 com.spire.presentation.packages.sprzxja recoveredValue462 = recoveredValue255[recoveredValue261];
                                 com.spire.presentation.packages.sprzxja recoveredValue463 = recoveredValue462;
                                 java.lang.String recoveredValue464 = ((com.spire.presentation.packages.sprzxja)(recoveredValue462)).spr_u232D__uFEFF__u2014_();
                                 boolean recoveredValue465 = ((java.lang.String)(recoveredValue464)).equals((java.lang.Object)(recoveredValue229));
                                 if ((recoveredValue465 ? 1 : 0) == 0) {
                                    int recoveredValue466 = recoveredValue261 + (1);
                                    com.spire.presentation.packages.sprzxja recoveredValue467 = (com.spire.presentation.packages.sprzxja)(recoveredValue259);
                                    com.spire.presentation.packages.sprvxja recoveredValue468 = (com.spire.presentation.packages.sprvxja)(recoveredValue260);
                                    int recoveredValue469 = (int)(recoveredValue466);
                                    int recoveredValue470 = (int)(recoveredValue466);
                                    recoveredValue259 = recoveredValue467;
                                    recoveredValue260 = recoveredValue468;
                                    recoveredValue261 = recoveredValue469;
                                    recoveredValue262 = recoveredValue470;
                                    continue looprecoveredValue263;
                                 } else {
                                    com.spire.presentation.packages.sprzxja recoveredValue471 = recoveredValue463;
                                    com.spire.presentation.packages.sprvxja recoveredValue472 = recoveredValue219;
                                    if (recoveredValue219 == null) {
                                       int recoveredValue473 = recoveredValue22 + (1);
                                       com.spire.presentation.packages.sprzxja recoveredValue474 = (com.spire.presentation.packages.sprzxja)(recoveredValue471);
                                       com.spire.presentation.packages.sprvxja recoveredValue475 = (com.spire.presentation.packages.sprvxja)(recoveredValue472);
                                       int recoveredValue476 = (int)(recoveredValue473);
                                       int recoveredValue477 = (int)(recoveredValue473);
                                       recoveredValue20 = recoveredValue474;
                                       recoveredValue21 = recoveredValue475;
                                       recoveredValue22 = recoveredValue476;
                                       recoveredValue23 = recoveredValue477;
                                       continue looprecoveredValue24;
                                    } else {
                                       if (!(recoveredValue472 != null)) {
                                          return ((0 & 1) != 0);
                                       }
                                       java.lang.Boolean recoveredValue478 = com.spire.presentation.packages.sprfbka.spr_u21AE__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprtvja)(arg0));
                                       boolean recoveredValue479 = ((java.lang.Boolean)(recoveredValue478)).booleanValue();
                                       if (!((recoveredValue479 ? 1 : 0) == 0)) {
                                          java.lang.String recoveredValue480 = "Your license has been blacklisted, please contact E-ICEBLUE sales to obtain a new license.";
                                          ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                                          ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2242__u244A__uFEFF__u2014_((java.lang.String)(recoveredValue480));
                                          return ((0 & 1) != 0);
                                       }
                                       com.spire.presentation.packages.sprnaka recoveredValue481 = ((com.spire.presentation.packages.sprvxja)(recoveredValue472)).spr_u2542__u2449__uFEFF__u2014_();
                                       com.spire.presentation.packages.sprkwja recoveredValue482 = ((com.spire.presentation.packages.sprnaka)(recoveredValue481)).spr_u252F__u2449__uFEFF__u2014_();
                                       com.spire.presentation.packages.sprkwja recoveredValue483 = recoveredValue482;
                                       com.spire.presentation.packages.sprkwja recoveredValue484 = com.spire.presentation.packages.sprkwja.spr_u2018_;
                                       joinrecoveredValue485: {
                                 if (((java.lang.Object)(recoveredValue482)) != ((java.lang.Object)(recoveredValue484))) {
                                          
                                          break joinrecoveredValue485;
                                       } else {
                                          java.lang.String recoveredValue487 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2509__u244A__uFEFF__u2014_();
                                          boolean recoveredValue488 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue487));
                                          if (!((recoveredValue488 ? 1 : 0) == 0)) {
                                             return ((0 & 1) != 0);
                                          }
                                          java.util.Map recoveredValue489 = com.spire.presentation.packages.sprnzja.spr_u2449__u2449__uFEFF__u2014_();
                                          java.util.Map recoveredValue490 = recoveredValue489;
                                          joinrecoveredValue491: {
                                    if (recoveredValue489 == null) {
                                             
                                             break joinrecoveredValue491;
                                          } else {
                                             joinrecoveredValue493: {
                                       if (recoveredValue490 == null) {
                                                
                                                break joinrecoveredValue493;
                                             } else {
                                                java.lang.String recoveredValue495 = "\"\n,";
                                                java.lang.String recoveredValue496 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue495));
                                                boolean recoveredValue497 = ((java.util.Map)(recoveredValue490)).containsKey((java.lang.Object)(recoveredValue496));
                                                if ((recoveredValue497 ? 1 : 0) == 0) {
                                                   
                                                   break joinrecoveredValue493;
                                                } else {
                                                   java.lang.String recoveredValue499 = ",'";
                                                   java.lang.String recoveredValue500 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue499));
                                                   boolean recoveredValue501 = ((java.util.Map)(recoveredValue490)).containsKey((java.lang.Object)(recoveredValue500));
                                                   if ((recoveredValue501 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue493;
                                                   } else {
                                                      java.lang.String recoveredValue503 = "\"\n,";
                                                      java.lang.String recoveredValue504 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue503));
                                                      java.lang.Object recoveredValue505 = ((java.util.Map)(recoveredValue490)).get((java.lang.Object)(recoveredValue504));
                                                      java.lang.String recoveredValue506 = (java.lang.String)((java.lang.Object)(recoveredValue505));
                                                      boolean recoveredValue507 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue506));
                                                      if ((recoveredValue507 ? 1 : 0) != 0) {
                                                         
                                                         break joinrecoveredValue491;
                                                      } else {
                                                         java.lang.String recoveredValue509 = ",'";
                                                         java.lang.String recoveredValue510 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue509));
                                                         java.lang.Object recoveredValue511 = ((java.util.Map)(recoveredValue490)).get((java.lang.Object)(recoveredValue510));
                                                         java.lang.String recoveredValue512 = (java.lang.String)((java.lang.Object)(recoveredValue511));
                                                         boolean recoveredValue513 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue512));
                                                         if (!((recoveredValue513 ? 1 : 0) == 0)) {
                                                            
                                                            break joinrecoveredValue491;
                                                         }
                                                         
                                                         break joinrecoveredValue493;
                                                      }
                                                   }
                                                }
                                             }
                                             }
                                             java.lang.String recoveredValue516 = "\"\n,";
                                             java.lang.String recoveredValue517 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue516));
                                             java.lang.Object recoveredValue518 = ((java.util.Map)(recoveredValue490)).get((java.lang.Object)(recoveredValue517));
                                             java.lang.String recoveredValue519 = (java.lang.String)((java.lang.Object)(recoveredValue518));
                                             java.lang.String recoveredValue520 = recoveredValue519;
                                             java.lang.String recoveredValue521 = ",'";
                                             java.lang.String recoveredValue522 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue521));
                                             java.lang.Object recoveredValue523 = ((java.util.Map)(recoveredValue490)).get((java.lang.Object)(recoveredValue522));
                                             java.lang.String recoveredValue524 = (java.lang.String)((java.lang.Object)(recoveredValue523));
                                             java.lang.String recoveredValue525 = recoveredValue524;
                                             java.lang.String recoveredValue526 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2509__u244A__uFEFF__u2014_();
                                             java.lang.String recoveredValue527 = com.spire.presentation.packages.spricka.spr_u25CD__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue526));
                                             java.lang.String recoveredValue528 = recoveredValue527;
                                             com.spire.presentation.packages.sprpeka recoveredValue530 = new com.spire.presentation.packages.sprpeka((java.lang.String)(recoveredValue528));
                                             com.spire.presentation.packages.sprpeka recoveredValue531 = recoveredValue530;
                                             java.lang.String recoveredValue532 = ((com.spire.presentation.packages.sprpeka)(recoveredValue530)).spr_u2242__u2449__uFEFF__u2014_();
                                             boolean recoveredValue533 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue532));
                                             joinrecoveredValue534: {
                                       if ((recoveredValue533 ? 1 : 0) != 0) {
                                                
                                                break joinrecoveredValue534;
                                             } else {
                                                java.lang.String recoveredValue536 = ((com.spire.presentation.packages.sprpeka)(recoveredValue531)).spr_u2046__u2449__uFEFF__u2014_();
                                                boolean recoveredValue537 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue536));
                                                if (!((recoveredValue537 ? 1 : 0) == 0)) {
                                                   
                                                   break joinrecoveredValue534;
                                                }
                                                java.lang.String recoveredValue539 = ((com.spire.presentation.packages.sprpeka)(recoveredValue531)).spr_u2046__u2449__uFEFF__u2014_();
                                                boolean recoveredValue540 = ((java.lang.String)(recoveredValue539)).contains((java.lang.CharSequence)(recoveredValue520));
                                                if ((recoveredValue540 ? 1 : 0) == 0) {
                                                   int recoveredValue541 = 0;
                                                   if (!(recoveredValue541 != 0)) {
                                                      return ((0 & 1) != 0);
                                                   }
                                                   
                                                   break joinrecoveredValue485;
                                                } else {
                                                   java.lang.String recoveredValue543 = ((com.spire.presentation.packages.sprpeka)(recoveredValue531)).spr_u2242__u2449__uFEFF__u2014_();
                                                   boolean recoveredValue544 = ((java.lang.String)(recoveredValue543)).contains((java.lang.CharSequence)(recoveredValue525));
                                                   if ((recoveredValue544 ? 1 : 0) == 0) {
                                                      int recoveredValue545 = 0;
                                                      if (!(recoveredValue545 != 0)) {
                                                         return ((0 & 1) != 0);
                                                      }
                                                      
                                                      break joinrecoveredValue485;
                                                   } else {
                                                      int recoveredValue547 = 1;
                                                      if (!(recoveredValue547 != 0)) {
                                                         return ((0 & 1) != 0);
                                                      }
                                                      
                                                      break joinrecoveredValue485;
                                                   }
                                                }
                                             }
                                             }
                                             return ((0 & 1) != 0);
                                          }
                                          }
                                          return ((0 & 1) != 0);
                                       }
                                       }
                                       java.util.Date recoveredValue550 = new java.util.Date();
                                       java.util.Date recoveredValue551 = recoveredValue550;
                                       com.spire.presentation.packages.spryyja recoveredValue552 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2553__u2449__uFEFF__u2014_();
                                       joinrecoveredValue553: {
                                 if (recoveredValue552 == null) {
                                          
                                          break joinrecoveredValue553;
                                       } else {
                                          com.spire.presentation.packages.spryyja recoveredValue555 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2553__u2449__uFEFF__u2014_();
                                          int recoveredValue556 = ((com.spire.presentation.packages.spryyja)(recoveredValue555)).spr_u215D__u21C7__uFEFF__u2014_((int)(1), (int)(5));
                                          if (recoveredValue556 != 0) {
                                             
                                             break joinrecoveredValue553;
                                          } else {
                                             com.spire.presentation.packages.sprnaka recoveredValue558 = ((com.spire.presentation.packages.sprvxja)(recoveredValue472)).spr_u2542__u2449__uFEFF__u2014_();
                                             java.lang.Boolean recoveredValue559 = ((com.spire.presentation.packages.sprnaka)(recoveredValue558)).spr_u2532__u2449__uFEFF__u2014_();
                                             boolean recoveredValue560 = ((java.lang.Boolean)(recoveredValue559)).booleanValue();
                                             if ((recoveredValue560 ? 1 : 0) == 0) {
                                                
                                                break joinrecoveredValue553;
                                             } else {
                                                java.util.Date recoveredValue562 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                                int recoveredValue563 = ((java.util.Date)(recoveredValue562)).compareTo((java.util.Date)(recoveredValue551));
                                                int recoveredValue567;
                                                joinrecoveredValue564: {
                                          if (recoveredValue563 >= 0) {
                                                   recoveredValue567 = (int)(0);
                                                   break joinrecoveredValue564;
                                                } else {
                                                   recoveredValue567 = (int)(1);
                                                   break joinrecoveredValue564;
                                                }
                                                }
                                                ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue567 & 1) != 0)));
                                                
                                                break joinrecoveredValue553;
                                             }
                                          }
                                       }
                                       }
                                       boolean recoveredValue569 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                       if (!((recoveredValue569 ? 1 : 0) == 0)) {
                                          return ((0 & 1) != 0);
                                       }
                                       com.spire.presentation.packages.sprscka recoveredValue570 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                       com.spire.presentation.packages.sprscka recoveredValue571 = com.spire.presentation.packages.sprscka.spr_u2020_;
                                       joinrecoveredValue572: {
                                 if (((java.lang.Object)(recoveredValue570)) == ((java.lang.Object)(recoveredValue571))) {
                                          java.util.Date recoveredValue573 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                          int recoveredValue574 = ((java.util.Date)(recoveredValue573)).compareTo((java.util.Date)(recoveredValue551));
                                          int recoveredValue578;
                                          joinrecoveredValue575: {
                                    if (recoveredValue574 >= 0) {
                                             recoveredValue578 = (int)(0);
                                             break joinrecoveredValue575;
                                          } else {
                                             recoveredValue578 = (int)(1);
                                             break joinrecoveredValue575;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue578 & 1) != 0)));
                                          
                                          break joinrecoveredValue572;
                                       } else {
                                          com.spire.presentation.packages.sprscka recoveredValue580 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                          com.spire.presentation.packages.sprscka recoveredValue581 = com.spire.presentation.packages.sprscka.spr_u2031_;
                                          if (((java.lang.Object)(recoveredValue580)) != ((java.lang.Object)(recoveredValue581))) {
                                             
                                             break joinrecoveredValue572;
                                          } else {
                                             java.util.Date recoveredValue583 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                             int recoveredValue584 = ((java.util.Date)(recoveredValue583)).compareTo((java.util.Date)(recoveredValue551));
                                             int recoveredValue588;
                                             joinrecoveredValue585: {
                                       if (recoveredValue584 >= 0) {
                                                recoveredValue588 = (int)(0);
                                                break joinrecoveredValue585;
                                             } else {
                                                recoveredValue588 = (int)(1);
                                                break joinrecoveredValue585;
                                             }
                                             }
                                             ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue588 & 1) != 0)));
                                             
                                             break joinrecoveredValue572;
                                          }
                                       }
                                       }
                                       boolean recoveredValue590 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                       if (!((recoveredValue590 ? 1 : 0) == 0)) {
                                          return ((0 & 1) != 0);
                                       }
                                       java.util.Date recoveredValue591 = ((com.spire.presentation.packages.sprheka)(arg1)).spr_u222D__u244A__uFEFF__u2014_();
                                       java.util.Date recoveredValue592 = recoveredValue591;
                                       joinrecoveredValue593: {
                                 if (recoveredValue591 == null) {
                                          
                                          break joinrecoveredValue593;
                                       } else {
                                          java.util.Date recoveredValue595 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                          int recoveredValue596 = ((java.util.Date)(recoveredValue595)).compareTo((java.util.Date)(recoveredValue592));
                                          int recoveredValue600;
                                          joinrecoveredValue597: {
                                    if (recoveredValue596 >= 0) {
                                             recoveredValue600 = (int)(0);
                                             break joinrecoveredValue597;
                                          } else {
                                             recoveredValue600 = (int)(1);
                                             break joinrecoveredValue597;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue600 & 1) != 0)));
                                          
                                          break joinrecoveredValue593;
                                       }
                                       }
                                       boolean recoveredValue602 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                       if (!((recoveredValue602 ? 1 : 0) == 0)) {
                                          return ((0 & 1) != 0);
                                       }
                                       java.util.Date recoveredValue607 = new java.util.Date((long)((((((java.util.Date)((((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_()))).getTime()) - 189216000000L))));
                                       int recoveredValue608 = ((java.util.Date)(recoveredValue607)).compareTo((java.util.Date)(recoveredValue551));
                                       int recoveredValue612;
                                       joinrecoveredValue609: {
                                 if (recoveredValue608 <= 0) {
                                          recoveredValue612 = (int)(0);
                                          break joinrecoveredValue609;
                                       } else {
                                          recoveredValue612 = (int)(1);
                                          break joinrecoveredValue609;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue612 & 1) != 0)));
                                       boolean recoveredValue613 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                       if (!((recoveredValue613 ? 1 : 0) == 0)) {
                                          return ((0 & 1) != 0);
                                       }
                                       java.util.Date recoveredValue614 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u250A__u2449__uFEFF__u2014_();
                                       java.util.Date recoveredValue615 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                       int recoveredValue616 = com.spire.presentation.packages.sprfbka.spr_u224C__u244A__uFEFF__u2014_((java.util.Date)(recoveredValue614), (java.util.Date)(recoveredValue615));
                                       int recoveredValue617 = recoveredValue616;
                                       java.lang.String recoveredValue618 = ((com.spire.presentation.packages.sprvxja)(recoveredValue472)).spr_u201D_();
                                       java.util.Date recoveredValue619 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u250A__u2449__uFEFF__u2014_();
                                       java.lang.String recoveredValue620 = com.spire.presentation.packages.sprfbka.spr_u2512__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue618), (java.util.Date)(recoveredValue619));
                                       java.lang.String recoveredValue621 = recoveredValue620;
                                       java.lang.String recoveredValue636;
                                       joinrecoveredValue622: {
                                 if (recoveredValue471 == null) {
                                          java.lang.String recoveredValue623 = "4[2E4Z2";
                                          java.lang.String recoveredValue624 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue623));
                                          java.lang.Object[] recoveredValue625 = new java.lang.Object[2];
                                          com.spire.presentation.packages.spryyja recoveredValue626 = ((com.spire.presentation.packages.sprheka)(arg1)).spr_u201D_();
                                          int recoveredValue627 = ((com.spire.presentation.packages.spryyja)(recoveredValue626)).spr_u2476__uFE34_();
                                          java.lang.Integer recoveredValue628 = java.lang.Integer.valueOf((int)(recoveredValue627));
                                          ((java.lang.Object[])(recoveredValue625))[0] = recoveredValue628;
                                          com.spire.presentation.packages.spryyja recoveredValue629 = ((com.spire.presentation.packages.sprheka)(arg1)).spr_u201D_();
                                          int recoveredValue630 = ((com.spire.presentation.packages.spryyja)(recoveredValue629)).spr_u25A2__uFE34_();
                                          java.lang.Integer recoveredValue631 = java.lang.Integer.valueOf((int)(recoveredValue630));
                                          ((java.lang.Object[])(recoveredValue625))[1] = recoveredValue631;
                                          java.lang.String recoveredValue632 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue624), (java.lang.Object[])(recoveredValue625));
                                          recoveredValue636 = (java.lang.String)(recoveredValue632);
                                          break joinrecoveredValue622;
                                       } else {
                                          java.lang.String recoveredValue634 = ((com.spire.presentation.packages.sprzxja)(recoveredValue471)).spr_u201D_();
                                          recoveredValue636 = (java.lang.String)(recoveredValue634);
                                          break joinrecoveredValue622;
                                       }
                                       }
                                       int recoveredValue637 = com.spire.presentation.packages.sprfbka.spr_u2476__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue620), (java.lang.String)(recoveredValue636));
                                       int recoveredValue638 = recoveredValue637;
                                       joinrecoveredValue639: {
                                 if (recoveredValue637 <= recoveredValue617) {
                                          
                                          break joinrecoveredValue639;
                                       } else {
                                          ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                                          
                                          break joinrecoveredValue639;
                                       }
                                       }
                                       boolean recoveredValue642 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                       if (!((recoveredValue642 ? 1 : 0) == 0)) {
                                          return ((0 & 1) != 0);
                                       }
                                       boolean recoveredValue643 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                       joinrecoveredValue644: {
                                 if ((recoveredValue643 ? 1 : 0) != 0) {
                                          
                                          break joinrecoveredValue644;
                                       } else {
                                          boolean recoveredValue646 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2103__u2449__uFEFF__u2014_();
                                          if ((recoveredValue646 ? 1 : 0) != 0) {
                                             
                                             break joinrecoveredValue644;
                                          } else {
                                             com.spire.presentation.packages.sprkwja recoveredValue648 = com.spire.presentation.packages.sprkwja.spr_u2018_;
                                             if (((java.lang.Object)(recoveredValue483)) == ((java.lang.Object)(recoveredValue648))) {
                                                
                                                break joinrecoveredValue644;
                                             } else {
                                                java.util.Date recoveredValue650 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                                java.util.Date recoveredValue652 = new java.util.Date();
                                                int recoveredValue653 = ((java.util.Date)(recoveredValue650)).compareTo((java.util.Date)(recoveredValue652));
                                                if (!(recoveredValue653 < 0)) {
                                                   try {
                                                      boolean recoveredValue654 = com.spire.presentation.packages.sprgxja.spr_u2156__u2447__uFEFF__u2014_();
                                                      if (!((recoveredValue654 ? 1 : 0) == 0)) {
                                                         ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                                                         return ((0 & 1) != 0);
                                                      }
                                                      com.spire.presentation.packages.spryxja recoveredValue656 = new com.spire.presentation.packages.spryxja((com.spire.presentation.packages.sprtvja)(arg0), (com.spire.presentation.packages.sprvxja)(recoveredValue472), (com.spire.presentation.packages.sprkwja)(recoveredValue483), (java.util.Date)(recoveredValue592));
                                                      boolean recoveredValue657 = com.spire.presentation.packages.sprgbka.spr_u2543__u2449__uFEFF__u2014_((com.spire.presentation.packages.spryxja)(recoveredValue656), (java.lang.String[])(arg2));
                                                      return recoveredValue657;
                                                   } catch (java.lang.Exception recoveredValue658) {
                                                      java.lang.String recoveredValue659 = ((java.lang.Exception)(recoveredValue658)).getMessage();
                                                      ((java.lang.Object[])(arg2))[0] = recoveredValue659;
                                                      return ((0 & 1) != 0);
                                                   }
                                                }
                                                
                                                break joinrecoveredValue644;
                                             }
                                          }
                                       }
                                       }
                                       com.spire.presentation.packages.sprscka recoveredValue661 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                       com.spire.presentation.packages.sprscka recoveredValue662 = com.spire.presentation.packages.sprscka.spr_u2031_;
                                       joinrecoveredValue663: {
                                 if (((java.lang.Object)(recoveredValue661)) == ((java.lang.Object)(recoveredValue662))) {
                                          com.spire.presentation.packages.sprscka recoveredValue664 = com.spire.presentation.packages.sprscka.spr_u00B6_;
                                          ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u253B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprscka)(recoveredValue664));
                                          
                                          break joinrecoveredValue663;
                                       } else {
                                          com.spire.presentation.packages.sprscka recoveredValue666 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                          com.spire.presentation.packages.sprscka recoveredValue667 = com.spire.presentation.packages.sprscka.spr_u201D_;
                                          if (((java.lang.Object)(recoveredValue666)) != ((java.lang.Object)(recoveredValue667))) {
                                             
                                             break joinrecoveredValue663;
                                          } else {
                                             com.spire.presentation.packages.sprscka recoveredValue669 = com.spire.presentation.packages.sprscka.spr_u00B6_;
                                             ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u253B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprscka)(recoveredValue669));
                                             
                                             break joinrecoveredValue663;
                                          }
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2530__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvxja)(recoveredValue472));
                                       return ((0 & 1) != 0);
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.spryyja recoveredValue671 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2587__u2449__uFEFF__u2014_();
               int recoveredValue672 = ((com.spire.presentation.packages.spryyja)(recoveredValue671)).spr_u215D__u21C7__uFEFF__u2014_((int)(1), (int)(3));
               if (recoveredValue672 >= 0) {
                  if (recoveredValue12 == null) {
                     int recoveredValue673 = recoveredValue22 + (1);
                     com.spire.presentation.packages.sprzxja recoveredValue674 = (com.spire.presentation.packages.sprzxja)(recoveredValue20);
                     com.spire.presentation.packages.sprvxja recoveredValue675 = (com.spire.presentation.packages.sprvxja)(recoveredValue21);
                     int recoveredValue676 = (int)(recoveredValue673);
                     int recoveredValue677 = (int)(recoveredValue673);
                     recoveredValue20 = recoveredValue674;
                     recoveredValue21 = recoveredValue675;
                     recoveredValue22 = recoveredValue676;
                     recoveredValue23 = recoveredValue677;
                     continue looprecoveredValue24;
                  } else {
                     int recoveredValue678 = recoveredValue12.length;
                     if (recoveredValue678 <= 0) {
                        int recoveredValue679 = recoveredValue22 + (1);
                        com.spire.presentation.packages.sprzxja recoveredValue680 = (com.spire.presentation.packages.sprzxja)(recoveredValue20);
                        com.spire.presentation.packages.sprvxja recoveredValue681 = (com.spire.presentation.packages.sprvxja)(recoveredValue21);
                        int recoveredValue682 = (int)(recoveredValue679);
                        int recoveredValue683 = (int)(recoveredValue679);
                        recoveredValue20 = recoveredValue680;
                        recoveredValue21 = recoveredValue681;
                        recoveredValue22 = recoveredValue682;
                        recoveredValue23 = recoveredValue683;
                        continue looprecoveredValue24;
                     } else {
                        com.spire.presentation.packages.sprzxja[] recoveredValue684 = recoveredValue12;
                        int recoveredValue685 = recoveredValue12.length;
                        int recoveredValue686 = recoveredValue685;
                        int recoveredValue687 = 0;
                        com.spire.presentation.packages.sprzxja recoveredValue688 = (com.spire.presentation.packages.sprzxja)(recoveredValue20);
                        com.spire.presentation.packages.sprvxja recoveredValue689 = (com.spire.presentation.packages.sprvxja)(recoveredValue21);
                        int recoveredValue690 = (int)(recoveredValue687);
                        int recoveredValue691 = (int)(0);
                        looprecoveredValue692: while (true) {
                           if (recoveredValue691 >= recoveredValue686) {
                              if (recoveredValue689 == null) {
                                 int recoveredValue693 = recoveredValue22 + (1);
                                 com.spire.presentation.packages.sprzxja recoveredValue694 = (com.spire.presentation.packages.sprzxja)(recoveredValue688);
                                 com.spire.presentation.packages.sprvxja recoveredValue695 = (com.spire.presentation.packages.sprvxja)(recoveredValue689);
                                 int recoveredValue696 = (int)(recoveredValue693);
                                 int recoveredValue697 = (int)(recoveredValue693);
                                 recoveredValue20 = recoveredValue694;
                                 recoveredValue21 = recoveredValue695;
                                 recoveredValue22 = recoveredValue696;
                                 recoveredValue23 = recoveredValue697;
                                 continue looprecoveredValue24;
                              } else {
                                 if (!(recoveredValue689 != null)) {
                                    return ((0 & 1) != 0);
                                 }
                                 java.lang.Boolean recoveredValue698 = com.spire.presentation.packages.sprfbka.spr_u21AE__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprtvja)(arg0));
                                 boolean recoveredValue699 = ((java.lang.Boolean)(recoveredValue698)).booleanValue();
                                 if (!((recoveredValue699 ? 1 : 0) == 0)) {
                                    java.lang.String recoveredValue700 = "Your license has been blacklisted, please contact E-ICEBLUE sales to obtain a new license.";
                                    ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                                    ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2242__u244A__uFEFF__u2014_((java.lang.String)(recoveredValue700));
                                    return ((0 & 1) != 0);
                                 }
                                 com.spire.presentation.packages.sprnaka recoveredValue701 = ((com.spire.presentation.packages.sprvxja)(recoveredValue689)).spr_u2542__u2449__uFEFF__u2014_();
                                 com.spire.presentation.packages.sprkwja recoveredValue702 = ((com.spire.presentation.packages.sprnaka)(recoveredValue701)).spr_u252F__u2449__uFEFF__u2014_();
                                 com.spire.presentation.packages.sprkwja recoveredValue703 = recoveredValue702;
                                 com.spire.presentation.packages.sprkwja recoveredValue704 = com.spire.presentation.packages.sprkwja.spr_u2018_;
                                 joinrecoveredValue705: {
                           if (((java.lang.Object)(recoveredValue702)) != ((java.lang.Object)(recoveredValue704))) {
                                    
                                    break joinrecoveredValue705;
                                 } else {
                                    java.lang.String recoveredValue707 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2509__u244A__uFEFF__u2014_();
                                    boolean recoveredValue708 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue707));
                                    if (!((recoveredValue708 ? 1 : 0) == 0)) {
                                       return ((0 & 1) != 0);
                                    }
                                    java.util.Map recoveredValue709 = com.spire.presentation.packages.sprnzja.spr_u2449__u2449__uFEFF__u2014_();
                                    java.util.Map recoveredValue710 = recoveredValue709;
                                    joinrecoveredValue711: {
                              if (recoveredValue709 == null) {
                                       
                                       break joinrecoveredValue711;
                                    } else {
                                       joinrecoveredValue713: {
                                 if (recoveredValue710 == null) {
                                          
                                          break joinrecoveredValue713;
                                       } else {
                                          java.lang.String recoveredValue715 = "\"\n,";
                                          java.lang.String recoveredValue716 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue715));
                                          boolean recoveredValue717 = ((java.util.Map)(recoveredValue710)).containsKey((java.lang.Object)(recoveredValue716));
                                          if ((recoveredValue717 ? 1 : 0) == 0) {
                                             
                                             break joinrecoveredValue713;
                                          } else {
                                             java.lang.String recoveredValue719 = ",'";
                                             java.lang.String recoveredValue720 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue719));
                                             boolean recoveredValue721 = ((java.util.Map)(recoveredValue710)).containsKey((java.lang.Object)(recoveredValue720));
                                             if ((recoveredValue721 ? 1 : 0) == 0) {
                                                
                                                break joinrecoveredValue713;
                                             } else {
                                                java.lang.String recoveredValue723 = "\"\n,";
                                                java.lang.String recoveredValue724 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue723));
                                                java.lang.Object recoveredValue725 = ((java.util.Map)(recoveredValue710)).get((java.lang.Object)(recoveredValue724));
                                                java.lang.String recoveredValue726 = (java.lang.String)((java.lang.Object)(recoveredValue725));
                                                boolean recoveredValue727 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue726));
                                                if ((recoveredValue727 ? 1 : 0) != 0) {
                                                   
                                                   break joinrecoveredValue711;
                                                } else {
                                                   java.lang.String recoveredValue729 = ",'";
                                                   java.lang.String recoveredValue730 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue729));
                                                   java.lang.Object recoveredValue731 = ((java.util.Map)(recoveredValue710)).get((java.lang.Object)(recoveredValue730));
                                                   java.lang.String recoveredValue732 = (java.lang.String)((java.lang.Object)(recoveredValue731));
                                                   boolean recoveredValue733 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue732));
                                                   if (!((recoveredValue733 ? 1 : 0) == 0)) {
                                                      
                                                      break joinrecoveredValue711;
                                                   }
                                                   
                                                   break joinrecoveredValue713;
                                                }
                                             }
                                          }
                                       }
                                       }
                                       java.lang.String recoveredValue736 = "\"\n,";
                                       java.lang.String recoveredValue737 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue736));
                                       java.lang.Object recoveredValue738 = ((java.util.Map)(recoveredValue710)).get((java.lang.Object)(recoveredValue737));
                                       java.lang.String recoveredValue739 = (java.lang.String)((java.lang.Object)(recoveredValue738));
                                       java.lang.String recoveredValue740 = recoveredValue739;
                                       java.lang.String recoveredValue741 = ",'";
                                       java.lang.String recoveredValue742 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue741));
                                       java.lang.Object recoveredValue743 = ((java.util.Map)(recoveredValue710)).get((java.lang.Object)(recoveredValue742));
                                       java.lang.String recoveredValue744 = (java.lang.String)((java.lang.Object)(recoveredValue743));
                                       java.lang.String recoveredValue745 = recoveredValue744;
                                       java.lang.String recoveredValue746 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2509__u244A__uFEFF__u2014_();
                                       java.lang.String recoveredValue747 = com.spire.presentation.packages.spricka.spr_u25CD__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue746));
                                       java.lang.String recoveredValue748 = recoveredValue747;
                                       com.spire.presentation.packages.sprpeka recoveredValue750 = new com.spire.presentation.packages.sprpeka((java.lang.String)(recoveredValue748));
                                       com.spire.presentation.packages.sprpeka recoveredValue751 = recoveredValue750;
                                       java.lang.String recoveredValue752 = ((com.spire.presentation.packages.sprpeka)(recoveredValue750)).spr_u2242__u2449__uFEFF__u2014_();
                                       boolean recoveredValue753 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue752));
                                       joinrecoveredValue754: {
                                 if ((recoveredValue753 ? 1 : 0) != 0) {
                                          
                                          break joinrecoveredValue754;
                                       } else {
                                          java.lang.String recoveredValue756 = ((com.spire.presentation.packages.sprpeka)(recoveredValue751)).spr_u2046__u2449__uFEFF__u2014_();
                                          boolean recoveredValue757 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue756));
                                          if (!((recoveredValue757 ? 1 : 0) == 0)) {
                                             
                                             break joinrecoveredValue754;
                                          }
                                          java.lang.String recoveredValue759 = ((com.spire.presentation.packages.sprpeka)(recoveredValue751)).spr_u2046__u2449__uFEFF__u2014_();
                                          boolean recoveredValue760 = ((java.lang.String)(recoveredValue759)).contains((java.lang.CharSequence)(recoveredValue740));
                                          if ((recoveredValue760 ? 1 : 0) == 0) {
                                             int recoveredValue761 = 0;
                                             if (!(recoveredValue761 != 0)) {
                                                return ((0 & 1) != 0);
                                             }
                                             
                                             break joinrecoveredValue705;
                                          } else {
                                             java.lang.String recoveredValue763 = ((com.spire.presentation.packages.sprpeka)(recoveredValue751)).spr_u2242__u2449__uFEFF__u2014_();
                                             boolean recoveredValue764 = ((java.lang.String)(recoveredValue763)).contains((java.lang.CharSequence)(recoveredValue745));
                                             if ((recoveredValue764 ? 1 : 0) == 0) {
                                                int recoveredValue765 = 0;
                                                if (!(recoveredValue765 != 0)) {
                                                   return ((0 & 1) != 0);
                                                }
                                                
                                                break joinrecoveredValue705;
                                             } else {
                                                int recoveredValue767 = 1;
                                                if (!(recoveredValue767 != 0)) {
                                                   return ((0 & 1) != 0);
                                                }
                                                
                                                break joinrecoveredValue705;
                                             }
                                          }
                                       }
                                       }
                                       return ((0 & 1) != 0);
                                    }
                                    }
                                    return ((0 & 1) != 0);
                                 }
                                 }
                                 java.util.Date recoveredValue770 = new java.util.Date();
                                 java.util.Date recoveredValue771 = recoveredValue770;
                                 com.spire.presentation.packages.spryyja recoveredValue772 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2553__u2449__uFEFF__u2014_();
                                 joinrecoveredValue773: {
                           if (recoveredValue772 == null) {
                                    
                                    break joinrecoveredValue773;
                                 } else {
                                    com.spire.presentation.packages.spryyja recoveredValue775 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2553__u2449__uFEFF__u2014_();
                                    int recoveredValue776 = ((com.spire.presentation.packages.spryyja)(recoveredValue775)).spr_u215D__u21C7__uFEFF__u2014_((int)(1), (int)(5));
                                    if (recoveredValue776 != 0) {
                                       
                                       break joinrecoveredValue773;
                                    } else {
                                       com.spire.presentation.packages.sprnaka recoveredValue778 = ((com.spire.presentation.packages.sprvxja)(recoveredValue689)).spr_u2542__u2449__uFEFF__u2014_();
                                       java.lang.Boolean recoveredValue779 = ((com.spire.presentation.packages.sprnaka)(recoveredValue778)).spr_u2532__u2449__uFEFF__u2014_();
                                       boolean recoveredValue780 = ((java.lang.Boolean)(recoveredValue779)).booleanValue();
                                       if ((recoveredValue780 ? 1 : 0) == 0) {
                                          
                                          break joinrecoveredValue773;
                                       } else {
                                          java.util.Date recoveredValue782 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                          int recoveredValue783 = ((java.util.Date)(recoveredValue782)).compareTo((java.util.Date)(recoveredValue771));
                                          int recoveredValue787;
                                          joinrecoveredValue784: {
                                    if (recoveredValue783 >= 0) {
                                             recoveredValue787 = (int)(0);
                                             break joinrecoveredValue784;
                                          } else {
                                             recoveredValue787 = (int)(1);
                                             break joinrecoveredValue784;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue787 & 1) != 0)));
                                          
                                          break joinrecoveredValue773;
                                       }
                                    }
                                 }
                                 }
                                 boolean recoveredValue789 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                 if (!((recoveredValue789 ? 1 : 0) == 0)) {
                                    return ((0 & 1) != 0);
                                 }
                                 com.spire.presentation.packages.sprscka recoveredValue790 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                 com.spire.presentation.packages.sprscka recoveredValue791 = com.spire.presentation.packages.sprscka.spr_u2020_;
                                 joinrecoveredValue792: {
                           if (((java.lang.Object)(recoveredValue790)) == ((java.lang.Object)(recoveredValue791))) {
                                    java.util.Date recoveredValue793 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                    int recoveredValue794 = ((java.util.Date)(recoveredValue793)).compareTo((java.util.Date)(recoveredValue771));
                                    int recoveredValue798;
                                    joinrecoveredValue795: {
                              if (recoveredValue794 >= 0) {
                                       recoveredValue798 = (int)(0);
                                       break joinrecoveredValue795;
                                    } else {
                                       recoveredValue798 = (int)(1);
                                       break joinrecoveredValue795;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue798 & 1) != 0)));
                                    
                                    break joinrecoveredValue792;
                                 } else {
                                    com.spire.presentation.packages.sprscka recoveredValue800 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                    com.spire.presentation.packages.sprscka recoveredValue801 = com.spire.presentation.packages.sprscka.spr_u2031_;
                                    if (((java.lang.Object)(recoveredValue800)) != ((java.lang.Object)(recoveredValue801))) {
                                       
                                       break joinrecoveredValue792;
                                    } else {
                                       java.util.Date recoveredValue803 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                       int recoveredValue804 = ((java.util.Date)(recoveredValue803)).compareTo((java.util.Date)(recoveredValue771));
                                       int recoveredValue808;
                                       joinrecoveredValue805: {
                                 if (recoveredValue804 >= 0) {
                                          recoveredValue808 = (int)(0);
                                          break joinrecoveredValue805;
                                       } else {
                                          recoveredValue808 = (int)(1);
                                          break joinrecoveredValue805;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue808 & 1) != 0)));
                                       
                                       break joinrecoveredValue792;
                                    }
                                 }
                                 }
                                 boolean recoveredValue810 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                 if (!((recoveredValue810 ? 1 : 0) == 0)) {
                                    return ((0 & 1) != 0);
                                 }
                                 java.util.Date recoveredValue811 = ((com.spire.presentation.packages.sprheka)(arg1)).spr_u222D__u244A__uFEFF__u2014_();
                                 java.util.Date recoveredValue812 = recoveredValue811;
                                 joinrecoveredValue813: {
                           if (recoveredValue811 == null) {
                                    
                                    break joinrecoveredValue813;
                                 } else {
                                    java.util.Date recoveredValue815 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                    int recoveredValue816 = ((java.util.Date)(recoveredValue815)).compareTo((java.util.Date)(recoveredValue812));
                                    int recoveredValue820;
                                    joinrecoveredValue817: {
                              if (recoveredValue816 >= 0) {
                                       recoveredValue820 = (int)(0);
                                       break joinrecoveredValue817;
                                    } else {
                                       recoveredValue820 = (int)(1);
                                       break joinrecoveredValue817;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue820 & 1) != 0)));
                                    
                                    break joinrecoveredValue813;
                                 }
                                 }
                                 boolean recoveredValue822 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                 if (!((recoveredValue822 ? 1 : 0) == 0)) {
                                    return ((0 & 1) != 0);
                                 }
                                 java.util.Date recoveredValue827 = new java.util.Date((long)((((((java.util.Date)((((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_()))).getTime()) - 189216000000L))));
                                 int recoveredValue828 = ((java.util.Date)(recoveredValue827)).compareTo((java.util.Date)(recoveredValue771));
                                 int recoveredValue832;
                                 joinrecoveredValue829: {
                           if (recoveredValue828 <= 0) {
                                    recoveredValue832 = (int)(0);
                                    break joinrecoveredValue829;
                                 } else {
                                    recoveredValue832 = (int)(1);
                                    break joinrecoveredValue829;
                                 }
                                 }
                                 ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue832 & 1) != 0)));
                                 boolean recoveredValue833 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                 if (!((recoveredValue833 ? 1 : 0) == 0)) {
                                    return ((0 & 1) != 0);
                                 }
                                 java.util.Date recoveredValue834 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u250A__u2449__uFEFF__u2014_();
                                 java.util.Date recoveredValue835 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                 int recoveredValue836 = com.spire.presentation.packages.sprfbka.spr_u224C__u244A__uFEFF__u2014_((java.util.Date)(recoveredValue834), (java.util.Date)(recoveredValue835));
                                 int recoveredValue837 = recoveredValue836;
                                 java.lang.String recoveredValue838 = ((com.spire.presentation.packages.sprvxja)(recoveredValue689)).spr_u201D_();
                                 java.util.Date recoveredValue839 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u250A__u2449__uFEFF__u2014_();
                                 java.lang.String recoveredValue840 = com.spire.presentation.packages.sprfbka.spr_u2512__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue838), (java.util.Date)(recoveredValue839));
                                 java.lang.String recoveredValue841 = recoveredValue840;
                                 java.lang.String recoveredValue856;
                                 joinrecoveredValue842: {
                           if (recoveredValue688 == null) {
                                    java.lang.String recoveredValue843 = "4[2E4Z2";
                                    java.lang.String recoveredValue844 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue843));
                                    java.lang.Object[] recoveredValue845 = new java.lang.Object[2];
                                    com.spire.presentation.packages.spryyja recoveredValue846 = ((com.spire.presentation.packages.sprheka)(arg1)).spr_u201D_();
                                    int recoveredValue847 = ((com.spire.presentation.packages.spryyja)(recoveredValue846)).spr_u2476__uFE34_();
                                    java.lang.Integer recoveredValue848 = java.lang.Integer.valueOf((int)(recoveredValue847));
                                    ((java.lang.Object[])(recoveredValue845))[0] = recoveredValue848;
                                    com.spire.presentation.packages.spryyja recoveredValue849 = ((com.spire.presentation.packages.sprheka)(arg1)).spr_u201D_();
                                    int recoveredValue850 = ((com.spire.presentation.packages.spryyja)(recoveredValue849)).spr_u25A2__uFE34_();
                                    java.lang.Integer recoveredValue851 = java.lang.Integer.valueOf((int)(recoveredValue850));
                                    ((java.lang.Object[])(recoveredValue845))[1] = recoveredValue851;
                                    java.lang.String recoveredValue852 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue844), (java.lang.Object[])(recoveredValue845));
                                    recoveredValue856 = (java.lang.String)(recoveredValue852);
                                    break joinrecoveredValue842;
                                 } else {
                                    java.lang.String recoveredValue854 = ((com.spire.presentation.packages.sprzxja)(recoveredValue688)).spr_u201D_();
                                    recoveredValue856 = (java.lang.String)(recoveredValue854);
                                    break joinrecoveredValue842;
                                 }
                                 }
                                 int recoveredValue857 = com.spire.presentation.packages.sprfbka.spr_u2476__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue840), (java.lang.String)(recoveredValue856));
                                 int recoveredValue858 = recoveredValue857;
                                 joinrecoveredValue859: {
                           if (recoveredValue857 <= recoveredValue837) {
                                    
                                    break joinrecoveredValue859;
                                 } else {
                                    ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                                    
                                    break joinrecoveredValue859;
                                 }
                                 }
                                 boolean recoveredValue862 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                 if (!((recoveredValue862 ? 1 : 0) == 0)) {
                                    return ((0 & 1) != 0);
                                 }
                                 boolean recoveredValue863 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                 joinrecoveredValue864: {
                           if ((recoveredValue863 ? 1 : 0) != 0) {
                                    
                                    break joinrecoveredValue864;
                                 } else {
                                    boolean recoveredValue866 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2103__u2449__uFEFF__u2014_();
                                    if ((recoveredValue866 ? 1 : 0) != 0) {
                                       
                                       break joinrecoveredValue864;
                                    } else {
                                       com.spire.presentation.packages.sprkwja recoveredValue868 = com.spire.presentation.packages.sprkwja.spr_u2018_;
                                       if (((java.lang.Object)(recoveredValue703)) == ((java.lang.Object)(recoveredValue868))) {
                                          
                                          break joinrecoveredValue864;
                                       } else {
                                          java.util.Date recoveredValue870 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                          java.util.Date recoveredValue872 = new java.util.Date();
                                          int recoveredValue873 = ((java.util.Date)(recoveredValue870)).compareTo((java.util.Date)(recoveredValue872));
                                          if (!(recoveredValue873 < 0)) {
                                             try {
                                                boolean recoveredValue874 = com.spire.presentation.packages.sprgxja.spr_u2156__u2447__uFEFF__u2014_();
                                                if (!((recoveredValue874 ? 1 : 0) == 0)) {
                                                   ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                                                   return ((0 & 1) != 0);
                                                }
                                                com.spire.presentation.packages.spryxja recoveredValue876 = new com.spire.presentation.packages.spryxja((com.spire.presentation.packages.sprtvja)(arg0), (com.spire.presentation.packages.sprvxja)(recoveredValue689), (com.spire.presentation.packages.sprkwja)(recoveredValue703), (java.util.Date)(recoveredValue812));
                                                boolean recoveredValue877 = com.spire.presentation.packages.sprgbka.spr_u2543__u2449__uFEFF__u2014_((com.spire.presentation.packages.spryxja)(recoveredValue876), (java.lang.String[])(arg2));
                                                return recoveredValue877;
                                             } catch (java.lang.Exception recoveredValue878) {
                                                java.lang.String recoveredValue879 = ((java.lang.Exception)(recoveredValue878)).getMessage();
                                                ((java.lang.Object[])(arg2))[0] = recoveredValue879;
                                                return ((0 & 1) != 0);
                                             }
                                          }
                                          
                                          break joinrecoveredValue864;
                                       }
                                    }
                                 }
                                 }
                                 com.spire.presentation.packages.sprscka recoveredValue881 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                 com.spire.presentation.packages.sprscka recoveredValue882 = com.spire.presentation.packages.sprscka.spr_u2031_;
                                 joinrecoveredValue883: {
                           if (((java.lang.Object)(recoveredValue881)) == ((java.lang.Object)(recoveredValue882))) {
                                    com.spire.presentation.packages.sprscka recoveredValue884 = com.spire.presentation.packages.sprscka.spr_u00B6_;
                                    ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u253B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprscka)(recoveredValue884));
                                    
                                    break joinrecoveredValue883;
                                 } else {
                                    com.spire.presentation.packages.sprscka recoveredValue886 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                    com.spire.presentation.packages.sprscka recoveredValue887 = com.spire.presentation.packages.sprscka.spr_u201D_;
                                    if (((java.lang.Object)(recoveredValue886)) != ((java.lang.Object)(recoveredValue887))) {
                                       
                                       break joinrecoveredValue883;
                                    } else {
                                       com.spire.presentation.packages.sprscka recoveredValue889 = com.spire.presentation.packages.sprscka.spr_u00B6_;
                                       ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u253B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprscka)(recoveredValue889));
                                       
                                       break joinrecoveredValue883;
                                    }
                                 }
                                 }
                                 ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2530__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvxja)(recoveredValue689));
                                 return ((0 & 1) != 0);
                              }
                           } else {
                              com.spire.presentation.packages.sprzxja recoveredValue891 = recoveredValue684[recoveredValue690];
                              com.spire.presentation.packages.sprzxja recoveredValue892 = recoveredValue891;
                              java.lang.String recoveredValue893 = ((com.spire.presentation.packages.sprzxja)(recoveredValue891)).spr_u232D__uFEFF__u2014_();
                              boolean recoveredValue894 = ((java.lang.String)(recoveredValue893)).equals((java.lang.Object)(recoveredValue229));
                              if ((recoveredValue894 ? 1 : 0) == 0) {
                                 int recoveredValue895 = recoveredValue690 + (1);
                                 com.spire.presentation.packages.sprzxja recoveredValue896 = (com.spire.presentation.packages.sprzxja)(recoveredValue688);
                                 com.spire.presentation.packages.sprvxja recoveredValue897 = (com.spire.presentation.packages.sprvxja)(recoveredValue689);
                                 int recoveredValue898 = (int)(recoveredValue895);
                                 int recoveredValue899 = (int)(recoveredValue895);
                                 recoveredValue688 = recoveredValue896;
                                 recoveredValue689 = recoveredValue897;
                                 recoveredValue690 = recoveredValue898;
                                 recoveredValue691 = recoveredValue899;
                                 continue looprecoveredValue692;
                              } else {
                                 com.spire.presentation.packages.sprzxja recoveredValue900 = recoveredValue892;
                                 com.spire.presentation.packages.sprvxja recoveredValue901 = recoveredValue219;
                                 if (recoveredValue219 == null) {
                                    int recoveredValue902 = recoveredValue22 + (1);
                                    com.spire.presentation.packages.sprzxja recoveredValue903 = (com.spire.presentation.packages.sprzxja)(recoveredValue900);
                                    com.spire.presentation.packages.sprvxja recoveredValue904 = (com.spire.presentation.packages.sprvxja)(recoveredValue901);
                                    int recoveredValue905 = (int)(recoveredValue902);
                                    int recoveredValue906 = (int)(recoveredValue902);
                                    recoveredValue20 = recoveredValue903;
                                    recoveredValue21 = recoveredValue904;
                                    recoveredValue22 = recoveredValue905;
                                    recoveredValue23 = recoveredValue906;
                                    continue looprecoveredValue24;
                                 } else {
                                    if (!(recoveredValue901 != null)) {
                                       return ((0 & 1) != 0);
                                    }
                                    java.lang.Boolean recoveredValue907 = com.spire.presentation.packages.sprfbka.spr_u21AE__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprtvja)(arg0));
                                    boolean recoveredValue908 = ((java.lang.Boolean)(recoveredValue907)).booleanValue();
                                    if (!((recoveredValue908 ? 1 : 0) == 0)) {
                                       java.lang.String recoveredValue909 = "Your license has been blacklisted, please contact E-ICEBLUE sales to obtain a new license.";
                                       ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                                       ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2242__u244A__uFEFF__u2014_((java.lang.String)(recoveredValue909));
                                       return ((0 & 1) != 0);
                                    }
                                    com.spire.presentation.packages.sprnaka recoveredValue910 = ((com.spire.presentation.packages.sprvxja)(recoveredValue901)).spr_u2542__u2449__uFEFF__u2014_();
                                    com.spire.presentation.packages.sprkwja recoveredValue911 = ((com.spire.presentation.packages.sprnaka)(recoveredValue910)).spr_u252F__u2449__uFEFF__u2014_();
                                    com.spire.presentation.packages.sprkwja recoveredValue912 = recoveredValue911;
                                    com.spire.presentation.packages.sprkwja recoveredValue913 = com.spire.presentation.packages.sprkwja.spr_u2018_;
                                    joinrecoveredValue914: {
                              if (((java.lang.Object)(recoveredValue911)) != ((java.lang.Object)(recoveredValue913))) {
                                       
                                       break joinrecoveredValue914;
                                    } else {
                                       java.lang.String recoveredValue916 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2509__u244A__uFEFF__u2014_();
                                       boolean recoveredValue917 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue916));
                                       if (!((recoveredValue917 ? 1 : 0) == 0)) {
                                          return ((0 & 1) != 0);
                                       }
                                       java.util.Map recoveredValue918 = com.spire.presentation.packages.sprnzja.spr_u2449__u2449__uFEFF__u2014_();
                                       java.util.Map recoveredValue919 = recoveredValue918;
                                       joinrecoveredValue920: {
                                 if (recoveredValue918 == null) {
                                          
                                          break joinrecoveredValue920;
                                       } else {
                                          joinrecoveredValue922: {
                                    if (recoveredValue919 == null) {
                                             
                                             break joinrecoveredValue922;
                                          } else {
                                             java.lang.String recoveredValue924 = "\"\n,";
                                             java.lang.String recoveredValue925 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue924));
                                             boolean recoveredValue926 = ((java.util.Map)(recoveredValue919)).containsKey((java.lang.Object)(recoveredValue925));
                                             if ((recoveredValue926 ? 1 : 0) == 0) {
                                                
                                                break joinrecoveredValue922;
                                             } else {
                                                java.lang.String recoveredValue928 = ",'";
                                                java.lang.String recoveredValue929 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue928));
                                                boolean recoveredValue930 = ((java.util.Map)(recoveredValue919)).containsKey((java.lang.Object)(recoveredValue929));
                                                if ((recoveredValue930 ? 1 : 0) == 0) {
                                                   
                                                   break joinrecoveredValue922;
                                                } else {
                                                   java.lang.String recoveredValue932 = "\"\n,";
                                                   java.lang.String recoveredValue933 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue932));
                                                   java.lang.Object recoveredValue934 = ((java.util.Map)(recoveredValue919)).get((java.lang.Object)(recoveredValue933));
                                                   java.lang.String recoveredValue935 = (java.lang.String)((java.lang.Object)(recoveredValue934));
                                                   boolean recoveredValue936 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue935));
                                                   if ((recoveredValue936 ? 1 : 0) != 0) {
                                                      
                                                      break joinrecoveredValue920;
                                                   } else {
                                                      java.lang.String recoveredValue938 = ",'";
                                                      java.lang.String recoveredValue939 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue938));
                                                      java.lang.Object recoveredValue940 = ((java.util.Map)(recoveredValue919)).get((java.lang.Object)(recoveredValue939));
                                                      java.lang.String recoveredValue941 = (java.lang.String)((java.lang.Object)(recoveredValue940));
                                                      boolean recoveredValue942 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue941));
                                                      if (!((recoveredValue942 ? 1 : 0) == 0)) {
                                                         
                                                         break joinrecoveredValue920;
                                                      }
                                                      
                                                      break joinrecoveredValue922;
                                                   }
                                                }
                                             }
                                          }
                                          }
                                          java.lang.String recoveredValue945 = "\"\n,";
                                          java.lang.String recoveredValue946 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue945));
                                          java.lang.Object recoveredValue947 = ((java.util.Map)(recoveredValue919)).get((java.lang.Object)(recoveredValue946));
                                          java.lang.String recoveredValue948 = (java.lang.String)((java.lang.Object)(recoveredValue947));
                                          java.lang.String recoveredValue949 = recoveredValue948;
                                          java.lang.String recoveredValue950 = ",'";
                                          java.lang.String recoveredValue951 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue950));
                                          java.lang.Object recoveredValue952 = ((java.util.Map)(recoveredValue919)).get((java.lang.Object)(recoveredValue951));
                                          java.lang.String recoveredValue953 = (java.lang.String)((java.lang.Object)(recoveredValue952));
                                          java.lang.String recoveredValue954 = recoveredValue953;
                                          java.lang.String recoveredValue955 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2509__u244A__uFEFF__u2014_();
                                          java.lang.String recoveredValue956 = com.spire.presentation.packages.spricka.spr_u25CD__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue955));
                                          java.lang.String recoveredValue957 = recoveredValue956;
                                          com.spire.presentation.packages.sprpeka recoveredValue959 = new com.spire.presentation.packages.sprpeka((java.lang.String)(recoveredValue957));
                                          com.spire.presentation.packages.sprpeka recoveredValue960 = recoveredValue959;
                                          java.lang.String recoveredValue961 = ((com.spire.presentation.packages.sprpeka)(recoveredValue959)).spr_u2242__u2449__uFEFF__u2014_();
                                          boolean recoveredValue962 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue961));
                                          joinrecoveredValue963: {
                                    if ((recoveredValue962 ? 1 : 0) != 0) {
                                             
                                             break joinrecoveredValue963;
                                          } else {
                                             java.lang.String recoveredValue965 = ((com.spire.presentation.packages.sprpeka)(recoveredValue960)).spr_u2046__u2449__uFEFF__u2014_();
                                             boolean recoveredValue966 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue965));
                                             if (!((recoveredValue966 ? 1 : 0) == 0)) {
                                                
                                                break joinrecoveredValue963;
                                             }
                                             java.lang.String recoveredValue968 = ((com.spire.presentation.packages.sprpeka)(recoveredValue960)).spr_u2046__u2449__uFEFF__u2014_();
                                             boolean recoveredValue969 = ((java.lang.String)(recoveredValue968)).contains((java.lang.CharSequence)(recoveredValue949));
                                             if ((recoveredValue969 ? 1 : 0) == 0) {
                                                int recoveredValue970 = 0;
                                                if (!(recoveredValue970 != 0)) {
                                                   return ((0 & 1) != 0);
                                                }
                                                
                                                break joinrecoveredValue914;
                                             } else {
                                                java.lang.String recoveredValue972 = ((com.spire.presentation.packages.sprpeka)(recoveredValue960)).spr_u2242__u2449__uFEFF__u2014_();
                                                boolean recoveredValue973 = ((java.lang.String)(recoveredValue972)).contains((java.lang.CharSequence)(recoveredValue954));
                                                if ((recoveredValue973 ? 1 : 0) == 0) {
                                                   int recoveredValue974 = 0;
                                                   if (!(recoveredValue974 != 0)) {
                                                      return ((0 & 1) != 0);
                                                   }
                                                   
                                                   break joinrecoveredValue914;
                                                } else {
                                                   int recoveredValue976 = 1;
                                                   if (!(recoveredValue976 != 0)) {
                                                      return ((0 & 1) != 0);
                                                   }
                                                   
                                                   break joinrecoveredValue914;
                                                }
                                             }
                                          }
                                          }
                                          return ((0 & 1) != 0);
                                       }
                                       }
                                       return ((0 & 1) != 0);
                                    }
                                    }
                                    java.util.Date recoveredValue979 = new java.util.Date();
                                    java.util.Date recoveredValue980 = recoveredValue979;
                                    com.spire.presentation.packages.spryyja recoveredValue981 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2553__u2449__uFEFF__u2014_();
                                    joinrecoveredValue982: {
                              if (recoveredValue981 == null) {
                                       
                                       break joinrecoveredValue982;
                                    } else {
                                       com.spire.presentation.packages.spryyja recoveredValue984 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2553__u2449__uFEFF__u2014_();
                                       int recoveredValue985 = ((com.spire.presentation.packages.spryyja)(recoveredValue984)).spr_u215D__u21C7__uFEFF__u2014_((int)(1), (int)(5));
                                       if (recoveredValue985 != 0) {
                                          
                                          break joinrecoveredValue982;
                                       } else {
                                          com.spire.presentation.packages.sprnaka recoveredValue987 = ((com.spire.presentation.packages.sprvxja)(recoveredValue901)).spr_u2542__u2449__uFEFF__u2014_();
                                          java.lang.Boolean recoveredValue988 = ((com.spire.presentation.packages.sprnaka)(recoveredValue987)).spr_u2532__u2449__uFEFF__u2014_();
                                          boolean recoveredValue989 = ((java.lang.Boolean)(recoveredValue988)).booleanValue();
                                          if ((recoveredValue989 ? 1 : 0) == 0) {
                                             
                                             break joinrecoveredValue982;
                                          } else {
                                             java.util.Date recoveredValue991 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                             int recoveredValue992 = ((java.util.Date)(recoveredValue991)).compareTo((java.util.Date)(recoveredValue980));
                                             int recoveredValue996;
                                             joinrecoveredValue993: {
                                       if (recoveredValue992 >= 0) {
                                                recoveredValue996 = (int)(0);
                                                break joinrecoveredValue993;
                                             } else {
                                                recoveredValue996 = (int)(1);
                                                break joinrecoveredValue993;
                                             }
                                             }
                                             ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue996 & 1) != 0)));
                                             
                                             break joinrecoveredValue982;
                                          }
                                       }
                                    }
                                    }
                                    boolean recoveredValue998 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                    if (!((recoveredValue998 ? 1 : 0) == 0)) {
                                       return ((0 & 1) != 0);
                                    }
                                    com.spire.presentation.packages.sprscka recoveredValue999 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                    com.spire.presentation.packages.sprscka recoveredValue1000 = com.spire.presentation.packages.sprscka.spr_u2020_;
                                    joinrecoveredValue1001: {
                              if (((java.lang.Object)(recoveredValue999)) == ((java.lang.Object)(recoveredValue1000))) {
                                       java.util.Date recoveredValue1002 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                       int recoveredValue1003 = ((java.util.Date)(recoveredValue1002)).compareTo((java.util.Date)(recoveredValue980));
                                       int recoveredValue1007;
                                       joinrecoveredValue1004: {
                                 if (recoveredValue1003 >= 0) {
                                          recoveredValue1007 = (int)(0);
                                          break joinrecoveredValue1004;
                                       } else {
                                          recoveredValue1007 = (int)(1);
                                          break joinrecoveredValue1004;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue1007 & 1) != 0)));
                                       
                                       break joinrecoveredValue1001;
                                    } else {
                                       com.spire.presentation.packages.sprscka recoveredValue1009 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                       com.spire.presentation.packages.sprscka recoveredValue1010 = com.spire.presentation.packages.sprscka.spr_u2031_;
                                       if (((java.lang.Object)(recoveredValue1009)) != ((java.lang.Object)(recoveredValue1010))) {
                                          
                                          break joinrecoveredValue1001;
                                       } else {
                                          java.util.Date recoveredValue1012 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                          int recoveredValue1013 = ((java.util.Date)(recoveredValue1012)).compareTo((java.util.Date)(recoveredValue980));
                                          int recoveredValue1017;
                                          joinrecoveredValue1014: {
                                    if (recoveredValue1013 >= 0) {
                                             recoveredValue1017 = (int)(0);
                                             break joinrecoveredValue1014;
                                          } else {
                                             recoveredValue1017 = (int)(1);
                                             break joinrecoveredValue1014;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue1017 & 1) != 0)));
                                          
                                          break joinrecoveredValue1001;
                                       }
                                    }
                                    }
                                    boolean recoveredValue1019 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                    if (!((recoveredValue1019 ? 1 : 0) == 0)) {
                                       return ((0 & 1) != 0);
                                    }
                                    java.util.Date recoveredValue1020 = ((com.spire.presentation.packages.sprheka)(arg1)).spr_u222D__u244A__uFEFF__u2014_();
                                    java.util.Date recoveredValue1021 = recoveredValue1020;
                                    joinrecoveredValue1022: {
                              if (recoveredValue1020 == null) {
                                       
                                       break joinrecoveredValue1022;
                                    } else {
                                       java.util.Date recoveredValue1024 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                       int recoveredValue1025 = ((java.util.Date)(recoveredValue1024)).compareTo((java.util.Date)(recoveredValue1021));
                                       int recoveredValue1029;
                                       joinrecoveredValue1026: {
                                 if (recoveredValue1025 >= 0) {
                                          recoveredValue1029 = (int)(0);
                                          break joinrecoveredValue1026;
                                       } else {
                                          recoveredValue1029 = (int)(1);
                                          break joinrecoveredValue1026;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue1029 & 1) != 0)));
                                       
                                       break joinrecoveredValue1022;
                                    }
                                    }
                                    boolean recoveredValue1031 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                    if (!((recoveredValue1031 ? 1 : 0) == 0)) {
                                       return ((0 & 1) != 0);
                                    }
                                    java.util.Date recoveredValue1036 = new java.util.Date((long)((((((java.util.Date)((((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_()))).getTime()) - 189216000000L))));
                                    int recoveredValue1037 = ((java.util.Date)(recoveredValue1036)).compareTo((java.util.Date)(recoveredValue980));
                                    int recoveredValue1041;
                                    joinrecoveredValue1038: {
                              if (recoveredValue1037 <= 0) {
                                       recoveredValue1041 = (int)(0);
                                       break joinrecoveredValue1038;
                                    } else {
                                       recoveredValue1041 = (int)(1);
                                       break joinrecoveredValue1038;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue1041 & 1) != 0)));
                                    boolean recoveredValue1042 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                    if (!((recoveredValue1042 ? 1 : 0) == 0)) {
                                       return ((0 & 1) != 0);
                                    }
                                    java.util.Date recoveredValue1043 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u250A__u2449__uFEFF__u2014_();
                                    java.util.Date recoveredValue1044 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                    int recoveredValue1045 = com.spire.presentation.packages.sprfbka.spr_u224C__u244A__uFEFF__u2014_((java.util.Date)(recoveredValue1043), (java.util.Date)(recoveredValue1044));
                                    int recoveredValue1046 = recoveredValue1045;
                                    java.lang.String recoveredValue1047 = ((com.spire.presentation.packages.sprvxja)(recoveredValue901)).spr_u201D_();
                                    java.util.Date recoveredValue1048 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u250A__u2449__uFEFF__u2014_();
                                    java.lang.String recoveredValue1049 = com.spire.presentation.packages.sprfbka.spr_u2512__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue1047), (java.util.Date)(recoveredValue1048));
                                    java.lang.String recoveredValue1050 = recoveredValue1049;
                                    java.lang.String recoveredValue1065;
                                    joinrecoveredValue1051: {
                              if (recoveredValue900 == null) {
                                       java.lang.String recoveredValue1052 = "4[2E4Z2";
                                       java.lang.String recoveredValue1053 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue1052));
                                       java.lang.Object[] recoveredValue1054 = new java.lang.Object[2];
                                       com.spire.presentation.packages.spryyja recoveredValue1055 = ((com.spire.presentation.packages.sprheka)(arg1)).spr_u201D_();
                                       int recoveredValue1056 = ((com.spire.presentation.packages.spryyja)(recoveredValue1055)).spr_u2476__uFE34_();
                                       java.lang.Integer recoveredValue1057 = java.lang.Integer.valueOf((int)(recoveredValue1056));
                                       ((java.lang.Object[])(recoveredValue1054))[0] = recoveredValue1057;
                                       com.spire.presentation.packages.spryyja recoveredValue1058 = ((com.spire.presentation.packages.sprheka)(arg1)).spr_u201D_();
                                       int recoveredValue1059 = ((com.spire.presentation.packages.spryyja)(recoveredValue1058)).spr_u25A2__uFE34_();
                                       java.lang.Integer recoveredValue1060 = java.lang.Integer.valueOf((int)(recoveredValue1059));
                                       ((java.lang.Object[])(recoveredValue1054))[1] = recoveredValue1060;
                                       java.lang.String recoveredValue1061 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue1053), (java.lang.Object[])(recoveredValue1054));
                                       recoveredValue1065 = (java.lang.String)(recoveredValue1061);
                                       break joinrecoveredValue1051;
                                    } else {
                                       java.lang.String recoveredValue1063 = ((com.spire.presentation.packages.sprzxja)(recoveredValue900)).spr_u201D_();
                                       recoveredValue1065 = (java.lang.String)(recoveredValue1063);
                                       break joinrecoveredValue1051;
                                    }
                                    }
                                    int recoveredValue1066 = com.spire.presentation.packages.sprfbka.spr_u2476__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue1049), (java.lang.String)(recoveredValue1065));
                                    int recoveredValue1067 = recoveredValue1066;
                                    joinrecoveredValue1068: {
                              if (recoveredValue1066 <= recoveredValue1046) {
                                       
                                       break joinrecoveredValue1068;
                                    } else {
                                       ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                                       
                                       break joinrecoveredValue1068;
                                    }
                                    }
                                    boolean recoveredValue1071 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                    if (!((recoveredValue1071 ? 1 : 0) == 0)) {
                                       return ((0 & 1) != 0);
                                    }
                                    boolean recoveredValue1072 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                    joinrecoveredValue1073: {
                              if ((recoveredValue1072 ? 1 : 0) != 0) {
                                       
                                       break joinrecoveredValue1073;
                                    } else {
                                       boolean recoveredValue1075 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2103__u2449__uFEFF__u2014_();
                                       if ((recoveredValue1075 ? 1 : 0) != 0) {
                                          
                                          break joinrecoveredValue1073;
                                       } else {
                                          com.spire.presentation.packages.sprkwja recoveredValue1077 = com.spire.presentation.packages.sprkwja.spr_u2018_;
                                          if (((java.lang.Object)(recoveredValue912)) == ((java.lang.Object)(recoveredValue1077))) {
                                             
                                             break joinrecoveredValue1073;
                                          } else {
                                             java.util.Date recoveredValue1079 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                             java.util.Date recoveredValue1081 = new java.util.Date();
                                             int recoveredValue1082 = ((java.util.Date)(recoveredValue1079)).compareTo((java.util.Date)(recoveredValue1081));
                                             if (!(recoveredValue1082 < 0)) {
                                                try {
                                                   boolean recoveredValue1083 = com.spire.presentation.packages.sprgxja.spr_u2156__u2447__uFEFF__u2014_();
                                                   if (!((recoveredValue1083 ? 1 : 0) == 0)) {
                                                      ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                                                      return ((0 & 1) != 0);
                                                   }
                                                   com.spire.presentation.packages.spryxja recoveredValue1085 = new com.spire.presentation.packages.spryxja((com.spire.presentation.packages.sprtvja)(arg0), (com.spire.presentation.packages.sprvxja)(recoveredValue901), (com.spire.presentation.packages.sprkwja)(recoveredValue912), (java.util.Date)(recoveredValue1021));
                                                   boolean recoveredValue1086 = com.spire.presentation.packages.sprgbka.spr_u2543__u2449__uFEFF__u2014_((com.spire.presentation.packages.spryxja)(recoveredValue1085), (java.lang.String[])(arg2));
                                                   return recoveredValue1086;
                                                } catch (java.lang.Exception recoveredValue1087) {
                                                   java.lang.String recoveredValue1088 = ((java.lang.Exception)(recoveredValue1087)).getMessage();
                                                   ((java.lang.Object[])(arg2))[0] = recoveredValue1088;
                                                   return ((0 & 1) != 0);
                                                }
                                             }
                                             
                                             break joinrecoveredValue1073;
                                          }
                                       }
                                    }
                                    }
                                    com.spire.presentation.packages.sprscka recoveredValue1090 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                    com.spire.presentation.packages.sprscka recoveredValue1091 = com.spire.presentation.packages.sprscka.spr_u2031_;
                                    joinrecoveredValue1092: {
                              if (((java.lang.Object)(recoveredValue1090)) == ((java.lang.Object)(recoveredValue1091))) {
                                       com.spire.presentation.packages.sprscka recoveredValue1093 = com.spire.presentation.packages.sprscka.spr_u00B6_;
                                       ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u253B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprscka)(recoveredValue1093));
                                       
                                       break joinrecoveredValue1092;
                                    } else {
                                       com.spire.presentation.packages.sprscka recoveredValue1095 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                       com.spire.presentation.packages.sprscka recoveredValue1096 = com.spire.presentation.packages.sprscka.spr_u201D_;
                                       if (((java.lang.Object)(recoveredValue1095)) != ((java.lang.Object)(recoveredValue1096))) {
                                          
                                          break joinrecoveredValue1092;
                                       } else {
                                          com.spire.presentation.packages.sprscka recoveredValue1098 = com.spire.presentation.packages.sprscka.spr_u00B6_;
                                          ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u253B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprscka)(recoveredValue1098));
                                          
                                          break joinrecoveredValue1092;
                                       }
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2530__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvxja)(recoveredValue901));
                                    return ((0 & 1) != 0);
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.spryyja recoveredValue1100 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2587__u2449__uFEFF__u2014_();
                  if (recoveredValue1100 != null) {
                     int recoveredValue1101 = recoveredValue22 + (1);
                     com.spire.presentation.packages.sprzxja recoveredValue1102 = (com.spire.presentation.packages.sprzxja)(recoveredValue20);
                     com.spire.presentation.packages.sprvxja recoveredValue1103 = (com.spire.presentation.packages.sprvxja)(recoveredValue21);
                     int recoveredValue1104 = (int)(recoveredValue1101);
                     int recoveredValue1105 = (int)(recoveredValue1101);
                     recoveredValue20 = recoveredValue1102;
                     recoveredValue21 = recoveredValue1103;
                     recoveredValue22 = recoveredValue1104;
                     recoveredValue23 = recoveredValue1105;
                     continue looprecoveredValue24;
                  } else {
                     com.spire.presentation.packages.spryyja recoveredValue1106 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2553__u2449__uFEFF__u2014_();
                     int recoveredValue1107 = ((com.spire.presentation.packages.spryyja)(recoveredValue1106)).spr_u215D__u21C7__uFEFF__u2014_((int)(1), (int)(3));
                     if (recoveredValue1107 < 0) {
                        int recoveredValue1108 = recoveredValue22 + (1);
                        com.spire.presentation.packages.sprzxja recoveredValue1109 = (com.spire.presentation.packages.sprzxja)(recoveredValue20);
                        com.spire.presentation.packages.sprvxja recoveredValue1110 = (com.spire.presentation.packages.sprvxja)(recoveredValue21);
                        int recoveredValue1111 = (int)(recoveredValue1108);
                        int recoveredValue1112 = (int)(recoveredValue1108);
                        recoveredValue20 = recoveredValue1109;
                        recoveredValue21 = recoveredValue1110;
                        recoveredValue22 = recoveredValue1111;
                        recoveredValue23 = recoveredValue1112;
                        continue looprecoveredValue24;
                     } else {
                        if (recoveredValue12 == null) {
                           int recoveredValue1113 = recoveredValue22 + (1);
                           com.spire.presentation.packages.sprzxja recoveredValue1114 = (com.spire.presentation.packages.sprzxja)(recoveredValue20);
                           com.spire.presentation.packages.sprvxja recoveredValue1115 = (com.spire.presentation.packages.sprvxja)(recoveredValue21);
                           int recoveredValue1116 = (int)(recoveredValue1113);
                           int recoveredValue1117 = (int)(recoveredValue1113);
                           recoveredValue20 = recoveredValue1114;
                           recoveredValue21 = recoveredValue1115;
                           recoveredValue22 = recoveredValue1116;
                           recoveredValue23 = recoveredValue1117;
                           continue looprecoveredValue24;
                        } else {
                           int recoveredValue1118 = recoveredValue12.length;
                           if (recoveredValue1118 <= 0) {
                              int recoveredValue1119 = recoveredValue22 + (1);
                              com.spire.presentation.packages.sprzxja recoveredValue1120 = (com.spire.presentation.packages.sprzxja)(recoveredValue20);
                              com.spire.presentation.packages.sprvxja recoveredValue1121 = (com.spire.presentation.packages.sprvxja)(recoveredValue21);
                              int recoveredValue1122 = (int)(recoveredValue1119);
                              int recoveredValue1123 = (int)(recoveredValue1119);
                              recoveredValue20 = recoveredValue1120;
                              recoveredValue21 = recoveredValue1121;
                              recoveredValue22 = recoveredValue1122;
                              recoveredValue23 = recoveredValue1123;
                              continue looprecoveredValue24;
                           } else {
                              com.spire.presentation.packages.sprzxja[] recoveredValue1124 = recoveredValue12;
                              int recoveredValue1125 = recoveredValue12.length;
                              int recoveredValue1126 = recoveredValue1125;
                              int recoveredValue1127 = 0;
                              com.spire.presentation.packages.sprzxja recoveredValue1128 = (com.spire.presentation.packages.sprzxja)(recoveredValue20);
                              com.spire.presentation.packages.sprvxja recoveredValue1129 = (com.spire.presentation.packages.sprvxja)(recoveredValue21);
                              int recoveredValue1130 = (int)(recoveredValue1127);
                              int recoveredValue1131 = (int)(0);
                              looprecoveredValue1132: while (true) {
                                 if (recoveredValue1131 >= recoveredValue1126) {
                                    if (recoveredValue1129 == null) {
                                       int recoveredValue1133 = recoveredValue22 + (1);
                                       com.spire.presentation.packages.sprzxja recoveredValue1134 = (com.spire.presentation.packages.sprzxja)(recoveredValue1128);
                                       com.spire.presentation.packages.sprvxja recoveredValue1135 = (com.spire.presentation.packages.sprvxja)(recoveredValue1129);
                                       int recoveredValue1136 = (int)(recoveredValue1133);
                                       int recoveredValue1137 = (int)(recoveredValue1133);
                                       recoveredValue20 = recoveredValue1134;
                                       recoveredValue21 = recoveredValue1135;
                                       recoveredValue22 = recoveredValue1136;
                                       recoveredValue23 = recoveredValue1137;
                                       continue looprecoveredValue24;
                                    } else {
                                       if (!(recoveredValue1129 != null)) {
                                          return ((0 & 1) != 0);
                                       }
                                       java.lang.Boolean recoveredValue1138 = com.spire.presentation.packages.sprfbka.spr_u21AE__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprtvja)(arg0));
                                       boolean recoveredValue1139 = ((java.lang.Boolean)(recoveredValue1138)).booleanValue();
                                       if (!((recoveredValue1139 ? 1 : 0) == 0)) {
                                          java.lang.String recoveredValue1140 = "Your license has been blacklisted, please contact E-ICEBLUE sales to obtain a new license.";
                                          ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                                          ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2242__u244A__uFEFF__u2014_((java.lang.String)(recoveredValue1140));
                                          return ((0 & 1) != 0);
                                       }
                                       com.spire.presentation.packages.sprnaka recoveredValue1141 = ((com.spire.presentation.packages.sprvxja)(recoveredValue1129)).spr_u2542__u2449__uFEFF__u2014_();
                                       com.spire.presentation.packages.sprkwja recoveredValue1142 = ((com.spire.presentation.packages.sprnaka)(recoveredValue1141)).spr_u252F__u2449__uFEFF__u2014_();
                                       com.spire.presentation.packages.sprkwja recoveredValue1143 = recoveredValue1142;
                                       com.spire.presentation.packages.sprkwja recoveredValue1144 = com.spire.presentation.packages.sprkwja.spr_u2018_;
                                       joinrecoveredValue1145: {
                                 if (((java.lang.Object)(recoveredValue1142)) != ((java.lang.Object)(recoveredValue1144))) {
                                          
                                          break joinrecoveredValue1145;
                                       } else {
                                          java.lang.String recoveredValue1147 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2509__u244A__uFEFF__u2014_();
                                          boolean recoveredValue1148 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue1147));
                                          if (!((recoveredValue1148 ? 1 : 0) == 0)) {
                                             return ((0 & 1) != 0);
                                          }
                                          java.util.Map recoveredValue1149 = com.spire.presentation.packages.sprnzja.spr_u2449__u2449__uFEFF__u2014_();
                                          java.util.Map recoveredValue1150 = recoveredValue1149;
                                          joinrecoveredValue1151: {
                                    if (recoveredValue1149 == null) {
                                             
                                             break joinrecoveredValue1151;
                                          } else {
                                             joinrecoveredValue1153: {
                                       if (recoveredValue1150 == null) {
                                                
                                                break joinrecoveredValue1153;
                                             } else {
                                                java.lang.String recoveredValue1155 = "\"\n,";
                                                java.lang.String recoveredValue1156 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue1155));
                                                boolean recoveredValue1157 = ((java.util.Map)(recoveredValue1150)).containsKey((java.lang.Object)(recoveredValue1156));
                                                if ((recoveredValue1157 ? 1 : 0) == 0) {
                                                   
                                                   break joinrecoveredValue1153;
                                                } else {
                                                   java.lang.String recoveredValue1159 = ",'";
                                                   java.lang.String recoveredValue1160 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue1159));
                                                   boolean recoveredValue1161 = ((java.util.Map)(recoveredValue1150)).containsKey((java.lang.Object)(recoveredValue1160));
                                                   if ((recoveredValue1161 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue1153;
                                                   } else {
                                                      java.lang.String recoveredValue1163 = "\"\n,";
                                                      java.lang.String recoveredValue1164 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue1163));
                                                      java.lang.Object recoveredValue1165 = ((java.util.Map)(recoveredValue1150)).get((java.lang.Object)(recoveredValue1164));
                                                      java.lang.String recoveredValue1166 = (java.lang.String)((java.lang.Object)(recoveredValue1165));
                                                      boolean recoveredValue1167 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue1166));
                                                      if ((recoveredValue1167 ? 1 : 0) != 0) {
                                                         
                                                         break joinrecoveredValue1151;
                                                      } else {
                                                         java.lang.String recoveredValue1169 = ",'";
                                                         java.lang.String recoveredValue1170 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue1169));
                                                         java.lang.Object recoveredValue1171 = ((java.util.Map)(recoveredValue1150)).get((java.lang.Object)(recoveredValue1170));
                                                         java.lang.String recoveredValue1172 = (java.lang.String)((java.lang.Object)(recoveredValue1171));
                                                         boolean recoveredValue1173 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue1172));
                                                         if (!((recoveredValue1173 ? 1 : 0) == 0)) {
                                                            
                                                            break joinrecoveredValue1151;
                                                         }
                                                         
                                                         break joinrecoveredValue1153;
                                                      }
                                                   }
                                                }
                                             }
                                             }
                                             java.lang.String recoveredValue1176 = "\"\n,";
                                             java.lang.String recoveredValue1177 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue1176));
                                             java.lang.Object recoveredValue1178 = ((java.util.Map)(recoveredValue1150)).get((java.lang.Object)(recoveredValue1177));
                                             java.lang.String recoveredValue1179 = (java.lang.String)((java.lang.Object)(recoveredValue1178));
                                             java.lang.String recoveredValue1180 = recoveredValue1179;
                                             java.lang.String recoveredValue1181 = ",'";
                                             java.lang.String recoveredValue1182 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue1181));
                                             java.lang.Object recoveredValue1183 = ((java.util.Map)(recoveredValue1150)).get((java.lang.Object)(recoveredValue1182));
                                             java.lang.String recoveredValue1184 = (java.lang.String)((java.lang.Object)(recoveredValue1183));
                                             java.lang.String recoveredValue1185 = recoveredValue1184;
                                             java.lang.String recoveredValue1186 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2509__u244A__uFEFF__u2014_();
                                             java.lang.String recoveredValue1187 = com.spire.presentation.packages.spricka.spr_u25CD__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue1186));
                                             java.lang.String recoveredValue1188 = recoveredValue1187;
                                             com.spire.presentation.packages.sprpeka recoveredValue1190 = new com.spire.presentation.packages.sprpeka((java.lang.String)(recoveredValue1188));
                                             com.spire.presentation.packages.sprpeka recoveredValue1191 = recoveredValue1190;
                                             java.lang.String recoveredValue1192 = ((com.spire.presentation.packages.sprpeka)(recoveredValue1190)).spr_u2242__u2449__uFEFF__u2014_();
                                             boolean recoveredValue1193 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue1192));
                                             joinrecoveredValue1194: {
                                       if ((recoveredValue1193 ? 1 : 0) != 0) {
                                                
                                                break joinrecoveredValue1194;
                                             } else {
                                                java.lang.String recoveredValue1196 = ((com.spire.presentation.packages.sprpeka)(recoveredValue1191)).spr_u2046__u2449__uFEFF__u2014_();
                                                boolean recoveredValue1197 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue1196));
                                                if (!((recoveredValue1197 ? 1 : 0) == 0)) {
                                                   
                                                   break joinrecoveredValue1194;
                                                }
                                                java.lang.String recoveredValue1199 = ((com.spire.presentation.packages.sprpeka)(recoveredValue1191)).spr_u2046__u2449__uFEFF__u2014_();
                                                boolean recoveredValue1200 = ((java.lang.String)(recoveredValue1199)).contains((java.lang.CharSequence)(recoveredValue1180));
                                                if ((recoveredValue1200 ? 1 : 0) == 0) {
                                                   int recoveredValue1201 = 0;
                                                   if (!(recoveredValue1201 != 0)) {
                                                      return ((0 & 1) != 0);
                                                   }
                                                   
                                                   break joinrecoveredValue1145;
                                                } else {
                                                   java.lang.String recoveredValue1203 = ((com.spire.presentation.packages.sprpeka)(recoveredValue1191)).spr_u2242__u2449__uFEFF__u2014_();
                                                   boolean recoveredValue1204 = ((java.lang.String)(recoveredValue1203)).contains((java.lang.CharSequence)(recoveredValue1185));
                                                   if ((recoveredValue1204 ? 1 : 0) == 0) {
                                                      int recoveredValue1205 = 0;
                                                      if (!(recoveredValue1205 != 0)) {
                                                         return ((0 & 1) != 0);
                                                      }
                                                      
                                                      break joinrecoveredValue1145;
                                                   } else {
                                                      int recoveredValue1207 = 1;
                                                      if (!(recoveredValue1207 != 0)) {
                                                         return ((0 & 1) != 0);
                                                      }
                                                      
                                                      break joinrecoveredValue1145;
                                                   }
                                                }
                                             }
                                             }
                                             return ((0 & 1) != 0);
                                          }
                                          }
                                          return ((0 & 1) != 0);
                                       }
                                       }
                                       java.util.Date recoveredValue1210 = new java.util.Date();
                                       java.util.Date recoveredValue1211 = recoveredValue1210;
                                       com.spire.presentation.packages.spryyja recoveredValue1212 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2553__u2449__uFEFF__u2014_();
                                       joinrecoveredValue1213: {
                                 if (recoveredValue1212 == null) {
                                          
                                          break joinrecoveredValue1213;
                                       } else {
                                          com.spire.presentation.packages.spryyja recoveredValue1215 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2553__u2449__uFEFF__u2014_();
                                          int recoveredValue1216 = ((com.spire.presentation.packages.spryyja)(recoveredValue1215)).spr_u215D__u21C7__uFEFF__u2014_((int)(1), (int)(5));
                                          if (recoveredValue1216 != 0) {
                                             
                                             break joinrecoveredValue1213;
                                          } else {
                                             com.spire.presentation.packages.sprnaka recoveredValue1218 = ((com.spire.presentation.packages.sprvxja)(recoveredValue1129)).spr_u2542__u2449__uFEFF__u2014_();
                                             java.lang.Boolean recoveredValue1219 = ((com.spire.presentation.packages.sprnaka)(recoveredValue1218)).spr_u2532__u2449__uFEFF__u2014_();
                                             boolean recoveredValue1220 = ((java.lang.Boolean)(recoveredValue1219)).booleanValue();
                                             if ((recoveredValue1220 ? 1 : 0) == 0) {
                                                
                                                break joinrecoveredValue1213;
                                             } else {
                                                java.util.Date recoveredValue1222 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                                int recoveredValue1223 = ((java.util.Date)(recoveredValue1222)).compareTo((java.util.Date)(recoveredValue1211));
                                                int recoveredValue1227;
                                                joinrecoveredValue1224: {
                                          if (recoveredValue1223 >= 0) {
                                                   recoveredValue1227 = (int)(0);
                                                   break joinrecoveredValue1224;
                                                } else {
                                                   recoveredValue1227 = (int)(1);
                                                   break joinrecoveredValue1224;
                                                }
                                                }
                                                ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue1227 & 1) != 0)));
                                                
                                                break joinrecoveredValue1213;
                                             }
                                          }
                                       }
                                       }
                                       boolean recoveredValue1229 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                       if (!((recoveredValue1229 ? 1 : 0) == 0)) {
                                          return ((0 & 1) != 0);
                                       }
                                       com.spire.presentation.packages.sprscka recoveredValue1230 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                       com.spire.presentation.packages.sprscka recoveredValue1231 = com.spire.presentation.packages.sprscka.spr_u2020_;
                                       joinrecoveredValue1232: {
                                 if (((java.lang.Object)(recoveredValue1230)) == ((java.lang.Object)(recoveredValue1231))) {
                                          java.util.Date recoveredValue1233 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                          int recoveredValue1234 = ((java.util.Date)(recoveredValue1233)).compareTo((java.util.Date)(recoveredValue1211));
                                          int recoveredValue1238;
                                          joinrecoveredValue1235: {
                                    if (recoveredValue1234 >= 0) {
                                             recoveredValue1238 = (int)(0);
                                             break joinrecoveredValue1235;
                                          } else {
                                             recoveredValue1238 = (int)(1);
                                             break joinrecoveredValue1235;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue1238 & 1) != 0)));
                                          
                                          break joinrecoveredValue1232;
                                       } else {
                                          com.spire.presentation.packages.sprscka recoveredValue1240 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                          com.spire.presentation.packages.sprscka recoveredValue1241 = com.spire.presentation.packages.sprscka.spr_u2031_;
                                          if (((java.lang.Object)(recoveredValue1240)) != ((java.lang.Object)(recoveredValue1241))) {
                                             
                                             break joinrecoveredValue1232;
                                          } else {
                                             java.util.Date recoveredValue1243 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                             int recoveredValue1244 = ((java.util.Date)(recoveredValue1243)).compareTo((java.util.Date)(recoveredValue1211));
                                             int recoveredValue1248;
                                             joinrecoveredValue1245: {
                                       if (recoveredValue1244 >= 0) {
                                                recoveredValue1248 = (int)(0);
                                                break joinrecoveredValue1245;
                                             } else {
                                                recoveredValue1248 = (int)(1);
                                                break joinrecoveredValue1245;
                                             }
                                             }
                                             ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue1248 & 1) != 0)));
                                             
                                             break joinrecoveredValue1232;
                                          }
                                       }
                                       }
                                       boolean recoveredValue1250 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                       if (!((recoveredValue1250 ? 1 : 0) == 0)) {
                                          return ((0 & 1) != 0);
                                       }
                                       java.util.Date recoveredValue1251 = ((com.spire.presentation.packages.sprheka)(arg1)).spr_u222D__u244A__uFEFF__u2014_();
                                       java.util.Date recoveredValue1252 = recoveredValue1251;
                                       joinrecoveredValue1253: {
                                 if (recoveredValue1251 == null) {
                                          
                                          break joinrecoveredValue1253;
                                       } else {
                                          java.util.Date recoveredValue1255 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                          int recoveredValue1256 = ((java.util.Date)(recoveredValue1255)).compareTo((java.util.Date)(recoveredValue1252));
                                          int recoveredValue1260;
                                          joinrecoveredValue1257: {
                                    if (recoveredValue1256 >= 0) {
                                             recoveredValue1260 = (int)(0);
                                             break joinrecoveredValue1257;
                                          } else {
                                             recoveredValue1260 = (int)(1);
                                             break joinrecoveredValue1257;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue1260 & 1) != 0)));
                                          
                                          break joinrecoveredValue1253;
                                       }
                                       }
                                       boolean recoveredValue1262 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                       if (!((recoveredValue1262 ? 1 : 0) == 0)) {
                                          return ((0 & 1) != 0);
                                       }
                                       java.util.Date recoveredValue1267 = new java.util.Date((long)((((((java.util.Date)((((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_()))).getTime()) - 189216000000L))));
                                       int recoveredValue1268 = ((java.util.Date)(recoveredValue1267)).compareTo((java.util.Date)(recoveredValue1211));
                                       int recoveredValue1272;
                                       joinrecoveredValue1269: {
                                 if (recoveredValue1268 <= 0) {
                                          recoveredValue1272 = (int)(0);
                                          break joinrecoveredValue1269;
                                       } else {
                                          recoveredValue1272 = (int)(1);
                                          break joinrecoveredValue1269;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue1272 & 1) != 0)));
                                       boolean recoveredValue1273 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                       if (!((recoveredValue1273 ? 1 : 0) == 0)) {
                                          return ((0 & 1) != 0);
                                       }
                                       java.util.Date recoveredValue1274 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u250A__u2449__uFEFF__u2014_();
                                       java.util.Date recoveredValue1275 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                       int recoveredValue1276 = com.spire.presentation.packages.sprfbka.spr_u224C__u244A__uFEFF__u2014_((java.util.Date)(recoveredValue1274), (java.util.Date)(recoveredValue1275));
                                       int recoveredValue1277 = recoveredValue1276;
                                       java.lang.String recoveredValue1278 = ((com.spire.presentation.packages.sprvxja)(recoveredValue1129)).spr_u201D_();
                                       java.util.Date recoveredValue1279 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u250A__u2449__uFEFF__u2014_();
                                       java.lang.String recoveredValue1280 = com.spire.presentation.packages.sprfbka.spr_u2512__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue1278), (java.util.Date)(recoveredValue1279));
                                       java.lang.String recoveredValue1281 = recoveredValue1280;
                                       java.lang.String recoveredValue1296;
                                       joinrecoveredValue1282: {
                                 if (recoveredValue1128 == null) {
                                          java.lang.String recoveredValue1283 = "4[2E4Z2";
                                          java.lang.String recoveredValue1284 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue1283));
                                          java.lang.Object[] recoveredValue1285 = new java.lang.Object[2];
                                          com.spire.presentation.packages.spryyja recoveredValue1286 = ((com.spire.presentation.packages.sprheka)(arg1)).spr_u201D_();
                                          int recoveredValue1287 = ((com.spire.presentation.packages.spryyja)(recoveredValue1286)).spr_u2476__uFE34_();
                                          java.lang.Integer recoveredValue1288 = java.lang.Integer.valueOf((int)(recoveredValue1287));
                                          ((java.lang.Object[])(recoveredValue1285))[0] = recoveredValue1288;
                                          com.spire.presentation.packages.spryyja recoveredValue1289 = ((com.spire.presentation.packages.sprheka)(arg1)).spr_u201D_();
                                          int recoveredValue1290 = ((com.spire.presentation.packages.spryyja)(recoveredValue1289)).spr_u25A2__uFE34_();
                                          java.lang.Integer recoveredValue1291 = java.lang.Integer.valueOf((int)(recoveredValue1290));
                                          ((java.lang.Object[])(recoveredValue1285))[1] = recoveredValue1291;
                                          java.lang.String recoveredValue1292 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue1284), (java.lang.Object[])(recoveredValue1285));
                                          recoveredValue1296 = (java.lang.String)(recoveredValue1292);
                                          break joinrecoveredValue1282;
                                       } else {
                                          java.lang.String recoveredValue1294 = ((com.spire.presentation.packages.sprzxja)(recoveredValue1128)).spr_u201D_();
                                          recoveredValue1296 = (java.lang.String)(recoveredValue1294);
                                          break joinrecoveredValue1282;
                                       }
                                       }
                                       int recoveredValue1297 = com.spire.presentation.packages.sprfbka.spr_u2476__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue1280), (java.lang.String)(recoveredValue1296));
                                       int recoveredValue1298 = recoveredValue1297;
                                       joinrecoveredValue1299: {
                                 if (recoveredValue1297 <= recoveredValue1277) {
                                          
                                          break joinrecoveredValue1299;
                                       } else {
                                          ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                                          
                                          break joinrecoveredValue1299;
                                       }
                                       }
                                       boolean recoveredValue1302 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                       if (!((recoveredValue1302 ? 1 : 0) == 0)) {
                                          return ((0 & 1) != 0);
                                       }
                                       boolean recoveredValue1303 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                       joinrecoveredValue1304: {
                                 if ((recoveredValue1303 ? 1 : 0) != 0) {
                                          
                                          break joinrecoveredValue1304;
                                       } else {
                                          boolean recoveredValue1306 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2103__u2449__uFEFF__u2014_();
                                          if ((recoveredValue1306 ? 1 : 0) != 0) {
                                             
                                             break joinrecoveredValue1304;
                                          } else {
                                             com.spire.presentation.packages.sprkwja recoveredValue1308 = com.spire.presentation.packages.sprkwja.spr_u2018_;
                                             if (((java.lang.Object)(recoveredValue1143)) == ((java.lang.Object)(recoveredValue1308))) {
                                                
                                                break joinrecoveredValue1304;
                                             } else {
                                                java.util.Date recoveredValue1310 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                                java.util.Date recoveredValue1312 = new java.util.Date();
                                                int recoveredValue1313 = ((java.util.Date)(recoveredValue1310)).compareTo((java.util.Date)(recoveredValue1312));
                                                if (!(recoveredValue1313 < 0)) {
                                                   try {
                                                      boolean recoveredValue1314 = com.spire.presentation.packages.sprgxja.spr_u2156__u2447__uFEFF__u2014_();
                                                      if (!((recoveredValue1314 ? 1 : 0) == 0)) {
                                                         ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                                                         return ((0 & 1) != 0);
                                                      }
                                                      com.spire.presentation.packages.spryxja recoveredValue1316 = new com.spire.presentation.packages.spryxja((com.spire.presentation.packages.sprtvja)(arg0), (com.spire.presentation.packages.sprvxja)(recoveredValue1129), (com.spire.presentation.packages.sprkwja)(recoveredValue1143), (java.util.Date)(recoveredValue1252));
                                                      boolean recoveredValue1317 = com.spire.presentation.packages.sprgbka.spr_u2543__u2449__uFEFF__u2014_((com.spire.presentation.packages.spryxja)(recoveredValue1316), (java.lang.String[])(arg2));
                                                      return recoveredValue1317;
                                                   } catch (java.lang.Exception recoveredValue1318) {
                                                      java.lang.String recoveredValue1319 = ((java.lang.Exception)(recoveredValue1318)).getMessage();
                                                      ((java.lang.Object[])(arg2))[0] = recoveredValue1319;
                                                      return ((0 & 1) != 0);
                                                   }
                                                }
                                                
                                                break joinrecoveredValue1304;
                                             }
                                          }
                                       }
                                       }
                                       com.spire.presentation.packages.sprscka recoveredValue1321 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                       com.spire.presentation.packages.sprscka recoveredValue1322 = com.spire.presentation.packages.sprscka.spr_u2031_;
                                       joinrecoveredValue1323: {
                                 if (((java.lang.Object)(recoveredValue1321)) == ((java.lang.Object)(recoveredValue1322))) {
                                          com.spire.presentation.packages.sprscka recoveredValue1324 = com.spire.presentation.packages.sprscka.spr_u00B6_;
                                          ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u253B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprscka)(recoveredValue1324));
                                          
                                          break joinrecoveredValue1323;
                                       } else {
                                          com.spire.presentation.packages.sprscka recoveredValue1326 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                          com.spire.presentation.packages.sprscka recoveredValue1327 = com.spire.presentation.packages.sprscka.spr_u201D_;
                                          if (((java.lang.Object)(recoveredValue1326)) != ((java.lang.Object)(recoveredValue1327))) {
                                             
                                             break joinrecoveredValue1323;
                                          } else {
                                             com.spire.presentation.packages.sprscka recoveredValue1329 = com.spire.presentation.packages.sprscka.spr_u00B6_;
                                             ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u253B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprscka)(recoveredValue1329));
                                             
                                             break joinrecoveredValue1323;
                                          }
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2530__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvxja)(recoveredValue1129));
                                       return ((0 & 1) != 0);
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprzxja recoveredValue1331 = recoveredValue1124[recoveredValue1130];
                                    com.spire.presentation.packages.sprzxja recoveredValue1332 = recoveredValue1331;
                                    java.lang.String recoveredValue1333 = ((com.spire.presentation.packages.sprzxja)(recoveredValue1331)).spr_u232D__uFEFF__u2014_();
                                    boolean recoveredValue1334 = ((java.lang.String)(recoveredValue1333)).equals((java.lang.Object)(recoveredValue229));
                                    if ((recoveredValue1334 ? 1 : 0) == 0) {
                                       int recoveredValue1335 = recoveredValue1130 + (1);
                                       com.spire.presentation.packages.sprzxja recoveredValue1336 = (com.spire.presentation.packages.sprzxja)(recoveredValue1128);
                                       com.spire.presentation.packages.sprvxja recoveredValue1337 = (com.spire.presentation.packages.sprvxja)(recoveredValue1129);
                                       int recoveredValue1338 = (int)(recoveredValue1335);
                                       int recoveredValue1339 = (int)(recoveredValue1335);
                                       recoveredValue1128 = recoveredValue1336;
                                       recoveredValue1129 = recoveredValue1337;
                                       recoveredValue1130 = recoveredValue1338;
                                       recoveredValue1131 = recoveredValue1339;
                                       continue looprecoveredValue1132;
                                    } else {
                                       com.spire.presentation.packages.sprzxja recoveredValue1340 = recoveredValue1332;
                                       com.spire.presentation.packages.sprvxja recoveredValue1341 = recoveredValue219;
                                       if (recoveredValue219 == null) {
                                          int recoveredValue1342 = recoveredValue22 + (1);
                                          com.spire.presentation.packages.sprzxja recoveredValue1343 = (com.spire.presentation.packages.sprzxja)(recoveredValue1340);
                                          com.spire.presentation.packages.sprvxja recoveredValue1344 = (com.spire.presentation.packages.sprvxja)(recoveredValue1341);
                                          int recoveredValue1345 = (int)(recoveredValue1342);
                                          int recoveredValue1346 = (int)(recoveredValue1342);
                                          recoveredValue20 = recoveredValue1343;
                                          recoveredValue21 = recoveredValue1344;
                                          recoveredValue22 = recoveredValue1345;
                                          recoveredValue23 = recoveredValue1346;
                                          continue looprecoveredValue24;
                                       } else {
                                          if (!(recoveredValue1341 != null)) {
                                             return ((0 & 1) != 0);
                                          }
                                          java.lang.Boolean recoveredValue1347 = com.spire.presentation.packages.sprfbka.spr_u21AE__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprtvja)(arg0));
                                          boolean recoveredValue1348 = ((java.lang.Boolean)(recoveredValue1347)).booleanValue();
                                          if (!((recoveredValue1348 ? 1 : 0) == 0)) {
                                             java.lang.String recoveredValue1349 = "Your license has been blacklisted, please contact E-ICEBLUE sales to obtain a new license.";
                                             ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                                             ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2242__u244A__uFEFF__u2014_((java.lang.String)(recoveredValue1349));
                                             return ((0 & 1) != 0);
                                          }
                                          com.spire.presentation.packages.sprnaka recoveredValue1350 = ((com.spire.presentation.packages.sprvxja)(recoveredValue1341)).spr_u2542__u2449__uFEFF__u2014_();
                                          com.spire.presentation.packages.sprkwja recoveredValue1351 = ((com.spire.presentation.packages.sprnaka)(recoveredValue1350)).spr_u252F__u2449__uFEFF__u2014_();
                                          com.spire.presentation.packages.sprkwja recoveredValue1352 = recoveredValue1351;
                                          com.spire.presentation.packages.sprkwja recoveredValue1353 = com.spire.presentation.packages.sprkwja.spr_u2018_;
                                          joinrecoveredValue1354: {
                                    if (((java.lang.Object)(recoveredValue1351)) != ((java.lang.Object)(recoveredValue1353))) {
                                             
                                             break joinrecoveredValue1354;
                                          } else {
                                             java.lang.String recoveredValue1356 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2509__u244A__uFEFF__u2014_();
                                             boolean recoveredValue1357 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue1356));
                                             if (!((recoveredValue1357 ? 1 : 0) == 0)) {
                                                return ((0 & 1) != 0);
                                             }
                                             java.util.Map recoveredValue1358 = com.spire.presentation.packages.sprnzja.spr_u2449__u2449__uFEFF__u2014_();
                                             java.util.Map recoveredValue1359 = recoveredValue1358;
                                             joinrecoveredValue1360: {
                                       if (recoveredValue1358 == null) {
                                                
                                                break joinrecoveredValue1360;
                                             } else {
                                                joinrecoveredValue1362: {
                                          if (recoveredValue1359 == null) {
                                                   
                                                   break joinrecoveredValue1362;
                                                } else {
                                                   java.lang.String recoveredValue1364 = "\"\n,";
                                                   java.lang.String recoveredValue1365 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue1364));
                                                   boolean recoveredValue1366 = ((java.util.Map)(recoveredValue1359)).containsKey((java.lang.Object)(recoveredValue1365));
                                                   if ((recoveredValue1366 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue1362;
                                                   } else {
                                                      java.lang.String recoveredValue1368 = ",'";
                                                      java.lang.String recoveredValue1369 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue1368));
                                                      boolean recoveredValue1370 = ((java.util.Map)(recoveredValue1359)).containsKey((java.lang.Object)(recoveredValue1369));
                                                      if ((recoveredValue1370 ? 1 : 0) == 0) {
                                                         
                                                         break joinrecoveredValue1362;
                                                      } else {
                                                         java.lang.String recoveredValue1372 = "\"\n,";
                                                         java.lang.String recoveredValue1373 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue1372));
                                                         java.lang.Object recoveredValue1374 = ((java.util.Map)(recoveredValue1359)).get((java.lang.Object)(recoveredValue1373));
                                                         java.lang.String recoveredValue1375 = (java.lang.String)((java.lang.Object)(recoveredValue1374));
                                                         boolean recoveredValue1376 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue1375));
                                                         if ((recoveredValue1376 ? 1 : 0) != 0) {
                                                            
                                                            break joinrecoveredValue1360;
                                                         } else {
                                                            java.lang.String recoveredValue1378 = ",'";
                                                            java.lang.String recoveredValue1379 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue1378));
                                                            java.lang.Object recoveredValue1380 = ((java.util.Map)(recoveredValue1359)).get((java.lang.Object)(recoveredValue1379));
                                                            java.lang.String recoveredValue1381 = (java.lang.String)((java.lang.Object)(recoveredValue1380));
                                                            boolean recoveredValue1382 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue1381));
                                                            if (!((recoveredValue1382 ? 1 : 0) == 0)) {
                                                               
                                                               break joinrecoveredValue1360;
                                                            }
                                                            
                                                            break joinrecoveredValue1362;
                                                         }
                                                      }
                                                   }
                                                }
                                                }
                                                java.lang.String recoveredValue1385 = "\"\n,";
                                                java.lang.String recoveredValue1386 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue1385));
                                                java.lang.Object recoveredValue1387 = ((java.util.Map)(recoveredValue1359)).get((java.lang.Object)(recoveredValue1386));
                                                java.lang.String recoveredValue1388 = (java.lang.String)((java.lang.Object)(recoveredValue1387));
                                                java.lang.String recoveredValue1389 = recoveredValue1388;
                                                java.lang.String recoveredValue1390 = ",'";
                                                java.lang.String recoveredValue1391 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue1390));
                                                java.lang.Object recoveredValue1392 = ((java.util.Map)(recoveredValue1359)).get((java.lang.Object)(recoveredValue1391));
                                                java.lang.String recoveredValue1393 = (java.lang.String)((java.lang.Object)(recoveredValue1392));
                                                java.lang.String recoveredValue1394 = recoveredValue1393;
                                                java.lang.String recoveredValue1395 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2509__u244A__uFEFF__u2014_();
                                                java.lang.String recoveredValue1396 = com.spire.presentation.packages.spricka.spr_u25CD__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue1395));
                                                java.lang.String recoveredValue1397 = recoveredValue1396;
                                                com.spire.presentation.packages.sprpeka recoveredValue1399 = new com.spire.presentation.packages.sprpeka((java.lang.String)(recoveredValue1397));
                                                com.spire.presentation.packages.sprpeka recoveredValue1400 = recoveredValue1399;
                                                java.lang.String recoveredValue1401 = ((com.spire.presentation.packages.sprpeka)(recoveredValue1399)).spr_u2242__u2449__uFEFF__u2014_();
                                                boolean recoveredValue1402 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue1401));
                                                joinrecoveredValue1403: {
                                          if ((recoveredValue1402 ? 1 : 0) != 0) {
                                                   
                                                   break joinrecoveredValue1403;
                                                } else {
                                                   java.lang.String recoveredValue1405 = ((com.spire.presentation.packages.sprpeka)(recoveredValue1400)).spr_u2046__u2449__uFEFF__u2014_();
                                                   boolean recoveredValue1406 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue1405));
                                                   if (!((recoveredValue1406 ? 1 : 0) == 0)) {
                                                      
                                                      break joinrecoveredValue1403;
                                                   }
                                                   java.lang.String recoveredValue1408 = ((com.spire.presentation.packages.sprpeka)(recoveredValue1400)).spr_u2046__u2449__uFEFF__u2014_();
                                                   boolean recoveredValue1409 = ((java.lang.String)(recoveredValue1408)).contains((java.lang.CharSequence)(recoveredValue1389));
                                                   if ((recoveredValue1409 ? 1 : 0) == 0) {
                                                      int recoveredValue1410 = 0;
                                                      if (!(recoveredValue1410 != 0)) {
                                                         return ((0 & 1) != 0);
                                                      }
                                                      
                                                      break joinrecoveredValue1354;
                                                   } else {
                                                      java.lang.String recoveredValue1412 = ((com.spire.presentation.packages.sprpeka)(recoveredValue1400)).spr_u2242__u2449__uFEFF__u2014_();
                                                      boolean recoveredValue1413 = ((java.lang.String)(recoveredValue1412)).contains((java.lang.CharSequence)(recoveredValue1394));
                                                      if ((recoveredValue1413 ? 1 : 0) == 0) {
                                                         int recoveredValue1414 = 0;
                                                         if (!(recoveredValue1414 != 0)) {
                                                            return ((0 & 1) != 0);
                                                         }
                                                         
                                                         break joinrecoveredValue1354;
                                                      } else {
                                                         int recoveredValue1416 = 1;
                                                         if (!(recoveredValue1416 != 0)) {
                                                            return ((0 & 1) != 0);
                                                         }
                                                         
                                                         break joinrecoveredValue1354;
                                                      }
                                                   }
                                                }
                                                }
                                                return ((0 & 1) != 0);
                                             }
                                             }
                                             return ((0 & 1) != 0);
                                          }
                                          }
                                          java.util.Date recoveredValue1419 = new java.util.Date();
                                          java.util.Date recoveredValue1420 = recoveredValue1419;
                                          com.spire.presentation.packages.spryyja recoveredValue1421 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2553__u2449__uFEFF__u2014_();
                                          joinrecoveredValue1422: {
                                    if (recoveredValue1421 == null) {
                                             
                                             break joinrecoveredValue1422;
                                          } else {
                                             com.spire.presentation.packages.spryyja recoveredValue1424 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2553__u2449__uFEFF__u2014_();
                                             int recoveredValue1425 = ((com.spire.presentation.packages.spryyja)(recoveredValue1424)).spr_u215D__u21C7__uFEFF__u2014_((int)(1), (int)(5));
                                             if (recoveredValue1425 != 0) {
                                                
                                                break joinrecoveredValue1422;
                                             } else {
                                                com.spire.presentation.packages.sprnaka recoveredValue1427 = ((com.spire.presentation.packages.sprvxja)(recoveredValue1341)).spr_u2542__u2449__uFEFF__u2014_();
                                                java.lang.Boolean recoveredValue1428 = ((com.spire.presentation.packages.sprnaka)(recoveredValue1427)).spr_u2532__u2449__uFEFF__u2014_();
                                                boolean recoveredValue1429 = ((java.lang.Boolean)(recoveredValue1428)).booleanValue();
                                                if ((recoveredValue1429 ? 1 : 0) == 0) {
                                                   
                                                   break joinrecoveredValue1422;
                                                } else {
                                                   java.util.Date recoveredValue1431 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                                   int recoveredValue1432 = ((java.util.Date)(recoveredValue1431)).compareTo((java.util.Date)(recoveredValue1420));
                                                   int recoveredValue1436;
                                                   joinrecoveredValue1433: {
                                             if (recoveredValue1432 >= 0) {
                                                      recoveredValue1436 = (int)(0);
                                                      break joinrecoveredValue1433;
                                                   } else {
                                                      recoveredValue1436 = (int)(1);
                                                      break joinrecoveredValue1433;
                                                   }
                                                   }
                                                   ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue1436 & 1) != 0)));
                                                   
                                                   break joinrecoveredValue1422;
                                                }
                                             }
                                          }
                                          }
                                          boolean recoveredValue1438 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                          if (!((recoveredValue1438 ? 1 : 0) == 0)) {
                                             return ((0 & 1) != 0);
                                          }
                                          com.spire.presentation.packages.sprscka recoveredValue1439 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                          com.spire.presentation.packages.sprscka recoveredValue1440 = com.spire.presentation.packages.sprscka.spr_u2020_;
                                          joinrecoveredValue1441: {
                                    if (((java.lang.Object)(recoveredValue1439)) == ((java.lang.Object)(recoveredValue1440))) {
                                             java.util.Date recoveredValue1442 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                             int recoveredValue1443 = ((java.util.Date)(recoveredValue1442)).compareTo((java.util.Date)(recoveredValue1420));
                                             int recoveredValue1447;
                                             joinrecoveredValue1444: {
                                       if (recoveredValue1443 >= 0) {
                                                recoveredValue1447 = (int)(0);
                                                break joinrecoveredValue1444;
                                             } else {
                                                recoveredValue1447 = (int)(1);
                                                break joinrecoveredValue1444;
                                             }
                                             }
                                             ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue1447 & 1) != 0)));
                                             
                                             break joinrecoveredValue1441;
                                          } else {
                                             com.spire.presentation.packages.sprscka recoveredValue1449 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                             com.spire.presentation.packages.sprscka recoveredValue1450 = com.spire.presentation.packages.sprscka.spr_u2031_;
                                             if (((java.lang.Object)(recoveredValue1449)) != ((java.lang.Object)(recoveredValue1450))) {
                                                
                                                break joinrecoveredValue1441;
                                             } else {
                                                java.util.Date recoveredValue1452 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                                int recoveredValue1453 = ((java.util.Date)(recoveredValue1452)).compareTo((java.util.Date)(recoveredValue1420));
                                                int recoveredValue1457;
                                                joinrecoveredValue1454: {
                                          if (recoveredValue1453 >= 0) {
                                                   recoveredValue1457 = (int)(0);
                                                   break joinrecoveredValue1454;
                                                } else {
                                                   recoveredValue1457 = (int)(1);
                                                   break joinrecoveredValue1454;
                                                }
                                                }
                                                ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue1457 & 1) != 0)));
                                                
                                                break joinrecoveredValue1441;
                                             }
                                          }
                                          }
                                          boolean recoveredValue1459 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                          if (!((recoveredValue1459 ? 1 : 0) == 0)) {
                                             return ((0 & 1) != 0);
                                          }
                                          java.util.Date recoveredValue1460 = ((com.spire.presentation.packages.sprheka)(arg1)).spr_u222D__u244A__uFEFF__u2014_();
                                          java.util.Date recoveredValue1461 = recoveredValue1460;
                                          joinrecoveredValue1462: {
                                    if (recoveredValue1460 == null) {
                                             
                                             break joinrecoveredValue1462;
                                          } else {
                                             java.util.Date recoveredValue1464 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                             int recoveredValue1465 = ((java.util.Date)(recoveredValue1464)).compareTo((java.util.Date)(recoveredValue1461));
                                             int recoveredValue1469;
                                             joinrecoveredValue1466: {
                                       if (recoveredValue1465 >= 0) {
                                                recoveredValue1469 = (int)(0);
                                                break joinrecoveredValue1466;
                                             } else {
                                                recoveredValue1469 = (int)(1);
                                                break joinrecoveredValue1466;
                                             }
                                             }
                                             ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue1469 & 1) != 0)));
                                             
                                             break joinrecoveredValue1462;
                                          }
                                          }
                                          boolean recoveredValue1471 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                          if (!((recoveredValue1471 ? 1 : 0) == 0)) {
                                             return ((0 & 1) != 0);
                                          }
                                          java.util.Date recoveredValue1476 = new java.util.Date((long)((((((java.util.Date)((((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_()))).getTime()) - 189216000000L))));
                                          int recoveredValue1477 = ((java.util.Date)(recoveredValue1476)).compareTo((java.util.Date)(recoveredValue1420));
                                          int recoveredValue1481;
                                          joinrecoveredValue1478: {
                                    if (recoveredValue1477 <= 0) {
                                             recoveredValue1481 = (int)(0);
                                             break joinrecoveredValue1478;
                                          } else {
                                             recoveredValue1481 = (int)(1);
                                             break joinrecoveredValue1478;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((recoveredValue1481 & 1) != 0)));
                                          boolean recoveredValue1482 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                          if (!((recoveredValue1482 ? 1 : 0) == 0)) {
                                             return ((0 & 1) != 0);
                                          }
                                          java.util.Date recoveredValue1483 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u250A__u2449__uFEFF__u2014_();
                                          java.util.Date recoveredValue1484 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                          int recoveredValue1485 = com.spire.presentation.packages.sprfbka.spr_u224C__u244A__uFEFF__u2014_((java.util.Date)(recoveredValue1483), (java.util.Date)(recoveredValue1484));
                                          int recoveredValue1486 = recoveredValue1485;
                                          java.lang.String recoveredValue1487 = ((com.spire.presentation.packages.sprvxja)(recoveredValue1341)).spr_u201D_();
                                          java.util.Date recoveredValue1488 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u250A__u2449__uFEFF__u2014_();
                                          java.lang.String recoveredValue1489 = com.spire.presentation.packages.sprfbka.spr_u2512__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue1487), (java.util.Date)(recoveredValue1488));
                                          java.lang.String recoveredValue1490 = recoveredValue1489;
                                          java.lang.String recoveredValue1505;
                                          joinrecoveredValue1491: {
                                    if (recoveredValue1340 == null) {
                                             java.lang.String recoveredValue1492 = "4[2E4Z2";
                                             java.lang.String recoveredValue1493 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue1492));
                                             java.lang.Object[] recoveredValue1494 = new java.lang.Object[2];
                                             com.spire.presentation.packages.spryyja recoveredValue1495 = ((com.spire.presentation.packages.sprheka)(arg1)).spr_u201D_();
                                             int recoveredValue1496 = ((com.spire.presentation.packages.spryyja)(recoveredValue1495)).spr_u2476__uFE34_();
                                             java.lang.Integer recoveredValue1497 = java.lang.Integer.valueOf((int)(recoveredValue1496));
                                             ((java.lang.Object[])(recoveredValue1494))[0] = recoveredValue1497;
                                             com.spire.presentation.packages.spryyja recoveredValue1498 = ((com.spire.presentation.packages.sprheka)(arg1)).spr_u201D_();
                                             int recoveredValue1499 = ((com.spire.presentation.packages.spryyja)(recoveredValue1498)).spr_u25A2__uFE34_();
                                             java.lang.Integer recoveredValue1500 = java.lang.Integer.valueOf((int)(recoveredValue1499));
                                             ((java.lang.Object[])(recoveredValue1494))[1] = recoveredValue1500;
                                             java.lang.String recoveredValue1501 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue1493), (java.lang.Object[])(recoveredValue1494));
                                             recoveredValue1505 = (java.lang.String)(recoveredValue1501);
                                             break joinrecoveredValue1491;
                                          } else {
                                             java.lang.String recoveredValue1503 = ((com.spire.presentation.packages.sprzxja)(recoveredValue1340)).spr_u201D_();
                                             recoveredValue1505 = (java.lang.String)(recoveredValue1503);
                                             break joinrecoveredValue1491;
                                          }
                                          }
                                          int recoveredValue1506 = com.spire.presentation.packages.sprfbka.spr_u2476__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue1489), (java.lang.String)(recoveredValue1505));
                                          int recoveredValue1507 = recoveredValue1506;
                                          joinrecoveredValue1508: {
                                    if (recoveredValue1506 <= recoveredValue1486) {
                                             
                                             break joinrecoveredValue1508;
                                          } else {
                                             ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                                             
                                             break joinrecoveredValue1508;
                                          }
                                          }
                                          boolean recoveredValue1511 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                          if (!((recoveredValue1511 ? 1 : 0) == 0)) {
                                             return ((0 & 1) != 0);
                                          }
                                          boolean recoveredValue1512 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u254B__u2449__uFEFF__u2014_();
                                          joinrecoveredValue1513: {
                                    if ((recoveredValue1512 ? 1 : 0) != 0) {
                                             
                                             break joinrecoveredValue1513;
                                          } else {
                                             boolean recoveredValue1515 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2103__u2449__uFEFF__u2014_();
                                             if ((recoveredValue1515 ? 1 : 0) != 0) {
                                                
                                                break joinrecoveredValue1513;
                                             } else {
                                                com.spire.presentation.packages.sprkwja recoveredValue1517 = com.spire.presentation.packages.sprkwja.spr_u2018_;
                                                if (((java.lang.Object)(recoveredValue1352)) == ((java.lang.Object)(recoveredValue1517))) {
                                                   
                                                   break joinrecoveredValue1513;
                                                } else {
                                                   java.util.Date recoveredValue1519 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u21A1__u2449__uFEFF__u2014_();
                                                   java.util.Date recoveredValue1521 = new java.util.Date();
                                                   int recoveredValue1522 = ((java.util.Date)(recoveredValue1519)).compareTo((java.util.Date)(recoveredValue1521));
                                                   if (!(recoveredValue1522 < 0)) {
                                                      try {
                                                         boolean recoveredValue1523 = com.spire.presentation.packages.sprgxja.spr_u2156__u2447__uFEFF__u2014_();
                                                         if (!((recoveredValue1523 ? 1 : 0) == 0)) {
                                                            ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u322F__u20E0__u2449__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                                                            return ((0 & 1) != 0);
                                                         }
                                                         com.spire.presentation.packages.spryxja recoveredValue1525 = new com.spire.presentation.packages.spryxja((com.spire.presentation.packages.sprtvja)(arg0), (com.spire.presentation.packages.sprvxja)(recoveredValue1341), (com.spire.presentation.packages.sprkwja)(recoveredValue1352), (java.util.Date)(recoveredValue1461));
                                                         boolean recoveredValue1526 = com.spire.presentation.packages.sprgbka.spr_u2543__u2449__uFEFF__u2014_((com.spire.presentation.packages.spryxja)(recoveredValue1525), (java.lang.String[])(arg2));
                                                         return recoveredValue1526;
                                                      } catch (java.lang.Exception recoveredValue1527) {
                                                         java.lang.String recoveredValue1528 = ((java.lang.Exception)(recoveredValue1527)).getMessage();
                                                         ((java.lang.Object[])(arg2))[0] = recoveredValue1528;
                                                         return ((0 & 1) != 0);
                                                      }
                                                   }
                                                   
                                                   break joinrecoveredValue1513;
                                                }
                                             }
                                          }
                                          }
                                          com.spire.presentation.packages.sprscka recoveredValue1530 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                          com.spire.presentation.packages.sprscka recoveredValue1531 = com.spire.presentation.packages.sprscka.spr_u2031_;
                                          joinrecoveredValue1532: {
                                    if (((java.lang.Object)(recoveredValue1530)) == ((java.lang.Object)(recoveredValue1531))) {
                                             com.spire.presentation.packages.sprscka recoveredValue1533 = com.spire.presentation.packages.sprscka.spr_u00B6_;
                                             ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u253B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprscka)(recoveredValue1533));
                                             
                                             break joinrecoveredValue1532;
                                          } else {
                                             com.spire.presentation.packages.sprscka recoveredValue1535 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2583_();
                                             com.spire.presentation.packages.sprscka recoveredValue1536 = com.spire.presentation.packages.sprscka.spr_u201D_;
                                             if (((java.lang.Object)(recoveredValue1535)) != ((java.lang.Object)(recoveredValue1536))) {
                                                
                                                break joinrecoveredValue1532;
                                             } else {
                                                com.spire.presentation.packages.sprscka recoveredValue1538 = com.spire.presentation.packages.sprscka.spr_u00B6_;
                                                ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u253B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprscka)(recoveredValue1538));
                                                
                                                break joinrecoveredValue1532;
                                             }
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2530__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvxja)(recoveredValue1341));
                                          return ((0 & 1) != 0);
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
         }
      }
   }

   private static int spr_u224C__u244A__uFEFF__u2014_(java.util.Date arg0, java.util.Date arg1) {
      int recoveredValue0 = ((java.util.Date)(arg1)).getYear();
      int recoveredValue1 = ((java.util.Date)(arg0)).getYear();
      int recoveredValue2 = (recoveredValue0 - recoveredValue1);
      int recoveredValue3 = (recoveredValue2 * 12);
      int recoveredValue4 = ((java.util.Date)(arg1)).getMonth();
      int recoveredValue5 = ((java.util.Date)(arg0)).getMonth();
      int recoveredValue6 = (recoveredValue4 - recoveredValue5);
      int recoveredValue7 = (recoveredValue3 + recoveredValue6);
      return (int)(recoveredValue7);
   }

   private static int spr_u2476__u2449__uFEFF__u2014_(java.lang.String arg0, java.lang.String arg1) {
      com.spire.presentation.packages.spryyja recoveredValue0 = com.spire.presentation.packages.spryyja.spr_u21A1__u232E__uFEFF__u2014_((java.lang.String)(arg0));
      com.spire.presentation.packages.spryyja recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.spryyja recoveredValue2 = com.spire.presentation.packages.spryyja.spr_u21A1__u232E__uFEFF__u2014_((java.lang.String)(arg1));
      com.spire.presentation.packages.spryyja recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((com.spire.presentation.packages.spryyja)(recoveredValue2)).spr_u2476__uFE34_();
      int recoveredValue5 = ((com.spire.presentation.packages.spryyja)(recoveredValue1)).spr_u2476__uFE34_();
      int recoveredValue6 = (recoveredValue4 - recoveredValue5);
      int recoveredValue7 = (recoveredValue6 * 12);
      int recoveredValue8 = ((com.spire.presentation.packages.spryyja)(recoveredValue3)).spr_u25A2__uFE34_();
      int recoveredValue9 = ((com.spire.presentation.packages.spryyja)(recoveredValue1)).spr_u25A2__uFE34_();
      int recoveredValue10 = (recoveredValue8 - recoveredValue9);
      int recoveredValue11 = (recoveredValue7 + recoveredValue10);
      return (int)(recoveredValue11);
   }

   private static java.lang.Boolean spr_u21AE__u2449__uFEFF__u2014_(com.spire.presentation.packages.sprtvja arg0) {
      byte[] recoveredValue0 = com.spire.presentation.packages.spryvja.spr_u2019__u2449__uFEFF__u2014_();
      byte[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprszca recoveredValue2 = com.spire.presentation.packages.sprszca.spr_u2517__u2536_();
      java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprszca)(recoveredValue2)).spr_u2532__u2518_((byte[])(recoveredValue1));
      java.lang.String recoveredValue4 = recoveredValue3;
      java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u00AC_();
      boolean recoveredValue6 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue5));
      if ((recoveredValue6 ? 1 : 0) == 0) {
         java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u00AC_();
         java.lang.String recoveredValue8 = recoveredValue7;
         java.lang.String recoveredValue9 = com.spire.presentation.packages.spricka.spr_u2243__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue8));
         java.lang.String recoveredValue10 = recoveredValue9;
         int recoveredValue11 = ((java.lang.String)(recoveredValue4)).indexOf((java.lang.String)(recoveredValue10));
         if (recoveredValue11 < 0) {
            java.lang.Boolean recoveredValue12 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
            return (java.lang.Boolean)(recoveredValue12);
         } else {
            java.lang.Boolean recoveredValue13 = java.lang.Boolean.valueOf((boolean)(((1 & 1) != 0)));
            return (java.lang.Boolean)(recoveredValue13);
         }
      } else {
         java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprtvja)(arg0)).spr_u2447_();
         java.lang.String recoveredValue15 = com.spire.presentation.packages.spricka.spr_u2243__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue14));
         java.lang.String recoveredValue16 = recoveredValue15;
         java.lang.String recoveredValue17 = com.spire.presentation.packages.spricka.spr_u2243__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue16));
         java.lang.String recoveredValue18 = recoveredValue17;
         int recoveredValue19 = ((java.lang.String)(recoveredValue4)).indexOf((java.lang.String)(recoveredValue18));
         if (recoveredValue19 < 0) {
            java.lang.Boolean recoveredValue20 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
            return (java.lang.Boolean)(recoveredValue20);
         } else {
            java.lang.Boolean recoveredValue21 = java.lang.Boolean.valueOf((boolean)(((1 & 1) != 0)));
            return (java.lang.Boolean)(recoveredValue21);
         }
      }
   }


   public sprfbka() {
      super();
      return;
   }
}
