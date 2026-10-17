package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprlar extends sprbgr {
   private sprvrx<Boolean> spr_u00B6_;
   private sprvrx<Integer> spr_u201C_;
   private sprvrx<Integer> spr_u2018_;
   private static sprvqz spr_u2020_;
   private sprvrx<Integer> spr_u2026_;
   private sprvrx<Integer> spr_u203C_;
   private static sprvqz spr_u201D_;
   private sprvrx<Integer> spr_u2031_ = new sprvrx<>();

   static {
      String[] astring = new String[10];
      boolean flag = true;
      astring[0] = "all";
      astring[1] = "asst";
      astring[2] = "doc";
      astring[3] = "node";
      astring[4] = "nonAsst";
      astring[5] = "nonNorm";
      astring[6] = "norm";
      astring[7] = "parTrans";
      astring[8] = "pres";
      astring[9] = "sibTrans";
      spr_u201D_ = new sprvqz(astring);
      astring = new String[13];
      flag = true;
      astring[0] = "none";
      astring[1] = "ancst";
      astring[2] = "ancstOrSelf";
      astring[3] = "ch";
      astring[4] = "des";
      astring[5] = "desOrSelf";
      astring[6] = "follow";
      astring[7] = "followSib";
      astring[8] = "par";
      astring[9] = "preced";
      astring[10] = "precedSib";
      astring[11] = "root";
      astring[12] = "self";
      spr_u2020_ = new sprvqz(astring);
   }

   public sprvrx<Integer> spr_u25A8__u253A_/* $VF was: spr▨┺ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) throws sprpvaa {
      this.spr_u2031_.clear();
      String s6 = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("axis", "", "");
      char[] achar = new char[1];
      boolean flag = true;
      achar[0] = ' ';
      String[] astring = sprraia.spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(s6, achar);
      int i = astring.length;

      int j;
      for (int i2 = j = 0; i2 < i; i2 = ++j) {
         String a;
         if ((a = astring[j]).length() != 0) {
            this.spr_u2031_.add(spr_u2020_.spr_u251A_/* $VF was: spr┚ */(a));
         }
      }

      this.spr_u2018_.clear();
      s6 = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("ptType", "", "");
      achar = new char[1];
      flag = true;
      achar[0] = ' ';
      String[] astring1 = sprraia.spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(s6, achar);
      j = astring1.length;

      int l;
      for (int j2 = l = 0; j2 < j; j2 = ++l) {
         String a;
         if ((a = astring1[l]).length() != 0) {
            this.spr_u2018_.add(spr_u201D_.spr_u251A_/* $VF was: spr┚ */(a));
         }
      }

      this.spr_u203C_.clear();
      s6 = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("cnt", "", "");
      achar = new char[1];
      flag = true;
      achar[0] = ' ';
      String[] astring2 = sprraia.spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(s6, achar);
      l = astring2.length;

      int i1;
      for (int k2 = i1 = 0; k2 < l; k2 = ++i1) {
         String a;
         if ((a = astring2[i1]).length() != 0) {
            this.spr_u203C_.add(Integer.parseInt(a));
         }
      }

      this.spr_u2026_.clear();
      s6 = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("st", "", "");
      achar = new char[1];
      flag = true;
      achar[0] = ' ';
      String[] astring3 = sprraia.spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(s6, achar);
      i1 = astring3.length;

      int j1;
      for (int l2 = j1 = 0; l2 < i1; l2 = ++j1) {
         String a;
         if ((a = astring3[j1]).length() != 0) {
            this.spr_u2026_.add(Integer.parseInt(a));
         }
      }

      this.spr_u201C_.clear();
      s6 = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("step", "", "");
      achar = new char[1];
      flag = true;
      achar[0] = ' ';
      String[] astring4 = sprraia.spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(s6, achar);
      j1 = astring4.length;

      int k1;
      for (int i3 = k1 = 0; i3 < j1; i3 = ++k1) {
         String a;
         if ((a = astring4[k1]).length() != 0) {
            this.spr_u201C_.add(Integer.parseInt(a));
         }
      }

      this.spr_u00B6_.clear();
      s6 = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("hideLastTrans", "", "");
      achar = new char[1];
      flag = true;
      achar[0] = ' ';
      String[] astring5 = sprraia.spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(s6, achar);
      k1 = astring5.length;

      int l1;
      for (int j3 = l1 = 0; j3 < k1; j3 = ++l1) {
         String a;
         if ((a = astring5[l1]).length() != 0) {
            int k = 1;
            if ("false".equals(a) || "0".equals(a) || "False".equals(a) || "f".equals(a)) {
               k = 0;
            }

            this.spr_u00B6_.add(Boolean.valueOf(k != 0));
         }
      }

      super.spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr);
   }

   public sprvrx<Integer> spr_u322B__u20E1__u253B_/* $VF was: spr㈫⃡┻ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u25A9__u253B_(com.spire.presentation.packages.sprhfr arg0) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
      java.lang.String recoveredValue0 = "";
      java.lang.String recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprvrx recoveredValue2 = ((com.spire.presentation.packages.sprlar)(this)).spr_u2031_;
      java.util.Iterator recoveredValue3 = ((java.lang.Iterable)(recoveredValue2)).iterator();
      java.util.Iterator recoveredValue4 = recoveredValue3;
      java.lang.String recoveredValue5 = (java.lang.String)(recoveredValue1);
      java.util.Iterator recoveredValue6 = (java.util.Iterator)(recoveredValue3);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue6)).hasNext();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            java.lang.String recoveredValue9 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue5));
            java.lang.String recoveredValue10 = recoveredValue9;
            java.lang.String recoveredValue11 = "axis";
            java.lang.String recoveredValue12 = "";
            java.lang.String recoveredValue13 = "";
            ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25D1__u253A_((java.lang.String)(recoveredValue11), (java.lang.String)(recoveredValue12), (java.lang.String)(recoveredValue10), (java.lang.String)(recoveredValue13));
            java.lang.String recoveredValue14 = recoveredValue12;
            com.spire.presentation.packages.sprvrx recoveredValue15 = ((com.spire.presentation.packages.sprlar)(this)).spr_u2018_;
            java.util.Iterator recoveredValue16 = ((java.lang.Iterable)(recoveredValue15)).iterator();
            java.util.Iterator recoveredValue17 = recoveredValue16;
            java.lang.String recoveredValue18 = (java.lang.String)(recoveredValue14);
            looprecoveredValue19: while (true) {
               boolean recoveredValue20 = ((java.util.Iterator)(recoveredValue17)).hasNext();
               if ((recoveredValue20 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue21 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue18));
                  java.lang.String recoveredValue22 = recoveredValue21;
                  java.lang.String recoveredValue23 = "ptType";
                  java.lang.String recoveredValue24 = "";
                  java.lang.String recoveredValue25 = "";
                  ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25D1__u253A_((java.lang.String)(recoveredValue23), (java.lang.String)(recoveredValue24), (java.lang.String)(recoveredValue22), (java.lang.String)(recoveredValue25));
                  java.lang.String recoveredValue26 = recoveredValue24;
                  com.spire.presentation.packages.sprvrx recoveredValue27 = ((com.spire.presentation.packages.sprlar)(this)).spr_u203C_;
                  java.util.Iterator recoveredValue28 = ((java.lang.Iterable)(recoveredValue27)).iterator();
                  java.util.Iterator recoveredValue29 = recoveredValue28;
                  java.lang.String recoveredValue30 = (java.lang.String)(recoveredValue26);
                  java.util.Iterator recoveredValue31 = (java.util.Iterator)(recoveredValue28);
                  looprecoveredValue32: while (true) {
                     boolean recoveredValue33 = ((java.util.Iterator)(recoveredValue31)).hasNext();
                     if ((recoveredValue33 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue34 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue30));
                        java.lang.String recoveredValue35 = recoveredValue34;
                        java.lang.String recoveredValue36 = "cnt";
                        java.lang.String recoveredValue37 = "";
                        java.lang.String recoveredValue38 = "";
                        ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25D1__u253A_((java.lang.String)(recoveredValue36), (java.lang.String)(recoveredValue37), (java.lang.String)(recoveredValue35), (java.lang.String)(recoveredValue38));
                        java.lang.String recoveredValue39 = recoveredValue37;
                        com.spire.presentation.packages.sprvrx recoveredValue40 = ((com.spire.presentation.packages.sprlar)(this)).spr_u2026_;
                        java.util.Iterator recoveredValue41 = ((java.lang.Iterable)(recoveredValue40)).iterator();
                        java.util.Iterator recoveredValue42 = recoveredValue41;
                        java.lang.String recoveredValue43 = (java.lang.String)(recoveredValue39);
                        java.util.Iterator recoveredValue44 = (java.util.Iterator)(recoveredValue41);
                        looprecoveredValue45: while (true) {
                           boolean recoveredValue46 = ((java.util.Iterator)(recoveredValue44)).hasNext();
                           if ((recoveredValue46 ? 1 : 0) == 0) {
                              java.lang.String recoveredValue47 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue43));
                              java.lang.String recoveredValue48 = recoveredValue47;
                              java.lang.String recoveredValue49 = "st";
                              java.lang.String recoveredValue50 = "";
                              java.lang.String recoveredValue51 = "";
                              ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25D1__u253A_((java.lang.String)(recoveredValue49), (java.lang.String)(recoveredValue50), (java.lang.String)(recoveredValue48), (java.lang.String)(recoveredValue51));
                              java.lang.String recoveredValue52 = recoveredValue50;
                              com.spire.presentation.packages.sprvrx recoveredValue53 = ((com.spire.presentation.packages.sprlar)(this)).spr_u201C_;
                              java.util.Iterator recoveredValue54 = ((java.lang.Iterable)(recoveredValue53)).iterator();
                              java.util.Iterator recoveredValue55 = recoveredValue54;
                              java.lang.String recoveredValue56 = (java.lang.String)(recoveredValue52);
                              java.util.Iterator recoveredValue57 = (java.util.Iterator)(recoveredValue54);
                              looprecoveredValue58: while (true) {
                                 boolean recoveredValue59 = ((java.util.Iterator)(recoveredValue57)).hasNext();
                                 if ((recoveredValue59 ? 1 : 0) == 0) {
                                    java.lang.String recoveredValue60 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue56));
                                    java.lang.String recoveredValue61 = recoveredValue60;
                                    java.lang.String recoveredValue62 = "step";
                                    java.lang.String recoveredValue63 = "";
                                    java.lang.String recoveredValue64 = "";
                                    ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25D1__u253A_((java.lang.String)(recoveredValue62), (java.lang.String)(recoveredValue63), (java.lang.String)(recoveredValue61), (java.lang.String)(recoveredValue64));
                                    java.lang.String recoveredValue65 = recoveredValue63;
                                    com.spire.presentation.packages.sprvrx recoveredValue66 = ((com.spire.presentation.packages.sprlar)(this)).spr_u00B6_;
                                    java.util.Iterator recoveredValue67 = ((java.lang.Iterable)(recoveredValue66)).iterator();
                                    java.util.Iterator recoveredValue68 = recoveredValue67;
                                    java.lang.String recoveredValue69 = (java.lang.String)(recoveredValue65);
                                    java.util.Iterator recoveredValue70 = (java.util.Iterator)(recoveredValue67);
                                    looprecoveredValue71: while (true) {
                                       boolean recoveredValue72 = ((java.util.Iterator)(recoveredValue70)).hasNext();
                                       if ((recoveredValue72 ? 1 : 0) == 0) {
                                          java.lang.String recoveredValue73 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue69));
                                          java.lang.String recoveredValue74 = recoveredValue73;
                                          java.lang.String recoveredValue75 = "hideLastTrans";
                                          java.lang.String recoveredValue76 = "";
                                          ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25D1__u253A_((java.lang.String)(recoveredValue75), (java.lang.String)(recoveredValue76), (java.lang.String)(recoveredValue74), (java.lang.String)(recoveredValue76));
                                          super.spr_u25A9__u253B_((com.spire.presentation.packages.sprhfr)(arg0));
                                          return;
                                       } else {
                                          java.lang.Object recoveredValue77 = ((java.util.Iterator)(recoveredValue68)).next();
                                          java.lang.Boolean recoveredValue78 = (java.lang.Boolean)((java.lang.Object)(recoveredValue77));
                                          boolean recoveredValue79 = ((java.lang.Boolean)(recoveredValue78)).booleanValue();
                                          boolean recoveredValue80 = recoveredValue79;
                                          java.lang.StringBuilder recoveredValue82 = new java.lang.StringBuilder();
                                          if ((recoveredValue80 ? 1 : 0) != 0) {
                                             java.lang.String recoveredValue83 = "true";
                                             java.lang.StringBuilder recoveredValue84 = ((java.lang.StringBuilder)(recoveredValue82)).append((java.lang.String)(recoveredValue83));
                                             java.lang.StringBuilder recoveredValue85 = ((java.lang.StringBuilder)(recoveredValue84)).append((char)((char)(32)));
                                             java.lang.String recoveredValue86 = ((java.lang.StringBuilder)(recoveredValue85)).toString();
                                             java.lang.String recoveredValue87 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue69), (java.lang.String)(recoveredValue86));
                                             java.lang.String recoveredValue88 = recoveredValue87;
                                             java.lang.String recoveredValue89 = (java.lang.String)(recoveredValue88);
                                             java.util.Iterator recoveredValue90 = (java.util.Iterator)(recoveredValue68);
                                             recoveredValue69 = recoveredValue89;
                                             recoveredValue70 = recoveredValue90;
                                             continue looprecoveredValue71;
                                          } else {
                                             java.lang.String recoveredValue91 = "false";
                                             java.lang.StringBuilder recoveredValue92 = ((java.lang.StringBuilder)(recoveredValue82)).append((java.lang.String)(recoveredValue91));
                                             java.lang.StringBuilder recoveredValue93 = ((java.lang.StringBuilder)(recoveredValue92)).append((char)((char)(32)));
                                             java.lang.String recoveredValue94 = ((java.lang.StringBuilder)(recoveredValue93)).toString();
                                             java.lang.String recoveredValue95 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue69), (java.lang.String)(recoveredValue94));
                                             java.lang.String recoveredValue96 = recoveredValue95;
                                             java.lang.String recoveredValue97 = (java.lang.String)(recoveredValue96);
                                             java.util.Iterator recoveredValue98 = (java.util.Iterator)(recoveredValue68);
                                             recoveredValue69 = recoveredValue97;
                                             recoveredValue70 = recoveredValue98;
                                             continue looprecoveredValue71;
                                          }
                                       }
                                    }
                                 } else {
                                    java.lang.Object recoveredValue99 = ((java.util.Iterator)(recoveredValue55)).next();
                                    java.lang.Integer recoveredValue100 = (java.lang.Integer)((java.lang.Object)(recoveredValue99));
                                    int recoveredValue101 = ((java.lang.Integer)(recoveredValue100)).intValue();
                                    int recoveredValue102 = recoveredValue101;
                                    java.lang.StringBuilder recoveredValue104 = new java.lang.StringBuilder();
                                    java.lang.String recoveredValue105 = java.lang.Integer.toString((int)(recoveredValue102));
                                    java.lang.StringBuilder recoveredValue106 = ((java.lang.StringBuilder)(recoveredValue104)).insert((int)(0), (java.lang.String)(recoveredValue105));
                                    java.lang.StringBuilder recoveredValue107 = ((java.lang.StringBuilder)(recoveredValue106)).append((char)((char)(32)));
                                    java.lang.String recoveredValue108 = ((java.lang.StringBuilder)(recoveredValue107)).toString();
                                    java.lang.String recoveredValue109 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue56), (java.lang.String)(recoveredValue108));
                                    java.lang.String recoveredValue110 = recoveredValue109;
                                    java.lang.String recoveredValue111 = (java.lang.String)(recoveredValue110);
                                    java.util.Iterator recoveredValue112 = (java.util.Iterator)(recoveredValue55);
                                    recoveredValue56 = recoveredValue111;
                                    recoveredValue57 = recoveredValue112;
                                    continue looprecoveredValue58;
                                 }
                              }
                           } else {
                              java.lang.Object recoveredValue113 = ((java.util.Iterator)(recoveredValue42)).next();
                              java.lang.Integer recoveredValue114 = (java.lang.Integer)((java.lang.Object)(recoveredValue113));
                              int recoveredValue115 = ((java.lang.Integer)(recoveredValue114)).intValue();
                              int recoveredValue116 = recoveredValue115;
                              java.lang.StringBuilder recoveredValue118 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue119 = java.lang.Integer.toString((int)(recoveredValue116));
                              java.lang.StringBuilder recoveredValue120 = ((java.lang.StringBuilder)(recoveredValue118)).insert((int)(0), (java.lang.String)(recoveredValue119));
                              java.lang.StringBuilder recoveredValue121 = ((java.lang.StringBuilder)(recoveredValue120)).append((char)((char)(32)));
                              java.lang.String recoveredValue122 = ((java.lang.StringBuilder)(recoveredValue121)).toString();
                              java.lang.String recoveredValue123 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue43), (java.lang.String)(recoveredValue122));
                              java.lang.String recoveredValue124 = recoveredValue123;
                              java.lang.String recoveredValue125 = (java.lang.String)(recoveredValue124);
                              java.util.Iterator recoveredValue126 = (java.util.Iterator)(recoveredValue42);
                              recoveredValue43 = recoveredValue125;
                              recoveredValue44 = recoveredValue126;
                              continue looprecoveredValue45;
                           }
                        }
                     } else {
                        java.lang.Object recoveredValue127 = ((java.util.Iterator)(recoveredValue29)).next();
                        java.lang.Integer recoveredValue128 = (java.lang.Integer)((java.lang.Object)(recoveredValue127));
                        int recoveredValue129 = ((java.lang.Integer)(recoveredValue128)).intValue();
                        int recoveredValue130 = recoveredValue129;
                        java.lang.StringBuilder recoveredValue132 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue133 = java.lang.Integer.toString((int)(recoveredValue130));
                        java.lang.StringBuilder recoveredValue134 = ((java.lang.StringBuilder)(recoveredValue132)).insert((int)(0), (java.lang.String)(recoveredValue133));
                        java.lang.StringBuilder recoveredValue135 = ((java.lang.StringBuilder)(recoveredValue134)).append((char)((char)(32)));
                        java.lang.String recoveredValue136 = ((java.lang.StringBuilder)(recoveredValue135)).toString();
                        java.lang.String recoveredValue137 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue30), (java.lang.String)(recoveredValue136));
                        java.lang.String recoveredValue138 = recoveredValue137;
                        java.lang.String recoveredValue139 = (java.lang.String)(recoveredValue138);
                        java.util.Iterator recoveredValue140 = (java.util.Iterator)(recoveredValue29);
                        recoveredValue30 = recoveredValue139;
                        recoveredValue31 = recoveredValue140;
                        continue looprecoveredValue32;
                     }
                  }
               } else {
                  java.lang.Object recoveredValue141 = ((java.util.Iterator)(recoveredValue17)).next();
                  java.lang.Integer recoveredValue142 = (java.lang.Integer)((java.lang.Object)(recoveredValue141));
                  int recoveredValue143 = ((java.lang.Integer)(recoveredValue142)).intValue();
                  int recoveredValue144 = recoveredValue143;
                  com.spire.presentation.packages.sprjkr recoveredValue145 = com.spire.presentation.packages.sprjkr.spr_u2021_;
                  int recoveredValue146 = ((com.spire.presentation.packages.sprjkr)(recoveredValue145)).spr_u2540_();
                  if (recoveredValue143 == recoveredValue146) {
                     java.lang.String recoveredValue147 = (java.lang.String)(recoveredValue18);
                     recoveredValue18 = recoveredValue147;
                     continue looprecoveredValue19;
                  } else {
                     java.lang.StringBuilder recoveredValue149 = new java.lang.StringBuilder();
                     com.spire.presentation.packages.sprvqz recoveredValue150 = com.spire.presentation.packages.sprlar.spr_u201D_;
                     java.lang.Integer recoveredValue151 = java.lang.Integer.valueOf((int)(recoveredValue144));
                     int recoveredValue152 = ((java.lang.Integer)(recoveredValue151)).intValue();
                     java.lang.String recoveredValue153 = ((com.spire.presentation.packages.sprvqz)(recoveredValue150)).spr_u2534_((int)(recoveredValue152));
                     java.lang.StringBuilder recoveredValue154 = ((java.lang.StringBuilder)(recoveredValue149)).insert((int)(0), (java.lang.String)(recoveredValue153));
                     java.lang.StringBuilder recoveredValue155 = ((java.lang.StringBuilder)(recoveredValue154)).append((char)((char)(32)));
                     java.lang.String recoveredValue156 = ((java.lang.StringBuilder)(recoveredValue155)).toString();
                     java.lang.String recoveredValue157 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue18), (java.lang.String)(recoveredValue156));
                     java.lang.String recoveredValue158 = recoveredValue157;
                     java.lang.String recoveredValue159 = (java.lang.String)(recoveredValue158);
                     recoveredValue18 = recoveredValue159;
                     continue looprecoveredValue19;
                  }
               }
            }
         } else {
            java.lang.Object recoveredValue160 = ((java.util.Iterator)(recoveredValue4)).next();
            java.lang.Integer recoveredValue161 = (java.lang.Integer)((java.lang.Object)(recoveredValue160));
            java.lang.Integer recoveredValue162 = recoveredValue161;
            java.lang.StringBuilder recoveredValue164 = new java.lang.StringBuilder();
            com.spire.presentation.packages.sprvqz recoveredValue165 = com.spire.presentation.packages.sprlar.spr_u2020_;
            int recoveredValue166 = ((java.lang.Integer)(recoveredValue162)).intValue();
            java.lang.String recoveredValue167 = ((com.spire.presentation.packages.sprvqz)(recoveredValue165)).spr_u2534_((int)(recoveredValue166));
            java.lang.StringBuilder recoveredValue168 = ((java.lang.StringBuilder)(recoveredValue164)).append((java.lang.String)(recoveredValue167));
            java.lang.StringBuilder recoveredValue169 = ((java.lang.StringBuilder)(recoveredValue168)).append((char)((char)(32)));
            java.lang.String recoveredValue170 = ((java.lang.StringBuilder)(recoveredValue169)).toString();
            java.lang.String recoveredValue171 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue5), (java.lang.String)(recoveredValue170));
            java.lang.String recoveredValue172 = recoveredValue171;
            java.lang.String recoveredValue173 = (java.lang.String)(recoveredValue172);
            java.util.Iterator recoveredValue174 = (java.util.Iterator)(recoveredValue4);
            recoveredValue5 = recoveredValue173;
            recoveredValue6 = recoveredValue174;
            continue looprecoveredValue7;
         }
      }
   }

   public sprvrx<Integer> spr_u322C__u20DD__u253A_/* $VF was: spr㈬⃝┺ */() {
      return this.spr_u201C_;
   }

   public sprvrx<Boolean> spr_u2102__u253A_/* $VF was: sprℂ┺ */() {
      return this.spr_u00B6_;
   }

   public sprvrx<Integer> spr_u2503__u253B_/* $VF was: spr┃┻ */() {
      return this.spr_u2026_;
   }

   public sprlar() {
      this.spr_u203C_ = new sprvrx<>();
      this.spr_u2018_ = new sprvrx<>();
      this.spr_u2026_ = new sprvrx<>();
      this.spr_u201C_ = new sprvrx<>();
      this.spr_u00B6_ = new sprvrx<>();
   }

   public sprvrx<Integer> spr_u215F__u253A_/* $VF was: spr⅟┺ */() {
      return this.spr_u2018_;
   }
}
