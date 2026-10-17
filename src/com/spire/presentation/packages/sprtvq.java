package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprtvq extends sprlar {
   public sprwvn spr_u00A9_;
   public sprwvn spr_u2019_;
   public sprwvn spr_u00B6_;
   public sprwvn spr_u201C_ = new sprwvn();
   public String spr_u2018_;
   private static sprvqz spr_u2020_;
   public String spr_u2026_;
   public static sprvqz spr_u203C_;
   public sprwvn spr_u201D_;
   public sprwvn spr_u2031_;

   public sprtvq(sprhfr sprhfr) throws sprpvaa {
      this.spr_u00B6_ = new sprwvn();
      this.spr_u00A9_ = new sprwvn();
      this.spr_u2019_ = new sprwvn();
      this.spr_u201D_ = new sprwvn();
      this.spr_u2031_ = new sprwvn();
      this.spr_u2026_ = "";
      this.spr_u2018_ = "";
      this.spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr);
   }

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
      spr_u2020_ = new sprvqz(astring);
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
      spr_u203C_ = new sprvqz(astring);
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) throws sprpvaa {
      this.spr_u2018_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("ref", "", "");
      this.spr_u2026_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("name", "", "");
      this.spr_u201C_.clear();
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
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201C_, spr_u203C_.spr_u251A_/* $VF was: spr┚ */(a));
         }
      }

      this.spr_u2019_.clear();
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
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2019_, spr_u2020_.spr_u251A_/* $VF was: spr┚ */(a));
         }
      }

      this.spr_u00B6_.clear();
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
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u00B6_, Integer.parseInt(a));
         }
      }

      this.spr_u201D_.clear();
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
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, Integer.parseInt(a));
         }
      }

      this.spr_u2031_.clear();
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
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, Integer.parseInt(a));
         }
      }

      this.spr_u00A9_.clear();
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

            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u00A9_, Boolean.valueOf(k != 0));
         }
      }

      super.spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr);
   }

   public sprtvq() {
      this.spr_u00B6_ = new sprwvn();
      this.spr_u00A9_ = new sprwvn();
      this.spr_u2019_ = new sprwvn();
      this.spr_u201D_ = new sprwvn();
      this.spr_u2031_ = new sprwvn();
      this.spr_u2026_ = "";
      this.spr_u2018_ = "";
   }

   @Override
   public void spr_u25A9__u253B_(com.spire.presentation.packages.sprhfr arg0) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException, java.lang.InstantiationException {
      java.lang.String recoveredValue0 = "";
      java.lang.String recoveredValue1 = "name";
      java.lang.String recoveredValue2 = "ref";
      java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprtvq)(this)).spr_u2018_;
      java.lang.String recoveredValue4 = "";
      ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25D1__u253A_((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue4), (java.lang.String)(recoveredValue3), (java.lang.String)(recoveredValue4));
      java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprtvq)(this)).spr_u2026_;
      java.lang.String recoveredValue6 = "";
      ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25D1__u253A_((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue5), (java.lang.String)(recoveredValue6));
      java.lang.String recoveredValue7 = recoveredValue0;
      com.spire.presentation.packages.sprwvn recoveredValue8 = ((com.spire.presentation.packages.sprtvq)(this)).spr_u201C_;
      java.util.Iterator recoveredValue9 = ((java.lang.Iterable)(recoveredValue8)).iterator();
      java.util.Iterator recoveredValue10 = recoveredValue9;
      java.lang.String recoveredValue11 = (java.lang.String)(recoveredValue7);
      java.util.Iterator recoveredValue12 = (java.util.Iterator)(recoveredValue9);
      looprecoveredValue13: while (true) {
         boolean recoveredValue14 = ((java.util.Iterator)(recoveredValue12)).hasNext();
         if ((recoveredValue14 ? 1 : 0) == 0) {
            java.lang.String recoveredValue15 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue11));
            java.lang.String recoveredValue16 = recoveredValue15;
            java.lang.String recoveredValue17 = "axis";
            java.lang.String recoveredValue18 = "";
            java.lang.String recoveredValue19 = "";
            ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25D1__u253A_((java.lang.String)(recoveredValue17), (java.lang.String)(recoveredValue18), (java.lang.String)(recoveredValue16), (java.lang.String)(recoveredValue19));
            java.lang.String recoveredValue20 = recoveredValue18;
            com.spire.presentation.packages.sprwvn recoveredValue21 = ((com.spire.presentation.packages.sprtvq)(this)).spr_u2019_;
            java.util.Iterator recoveredValue22 = ((java.lang.Iterable)(recoveredValue21)).iterator();
            java.util.Iterator recoveredValue23 = recoveredValue22;
            java.lang.String recoveredValue24 = (java.lang.String)(recoveredValue20);
            looprecoveredValue25: while (true) {
               boolean recoveredValue26 = ((java.util.Iterator)(recoveredValue23)).hasNext();
               if ((recoveredValue26 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue27 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue24));
                  java.lang.String recoveredValue28 = recoveredValue27;
                  java.lang.String recoveredValue29 = "ptType";
                  java.lang.String recoveredValue30 = "";
                  java.lang.String recoveredValue31 = "";
                  ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25D1__u253A_((java.lang.String)(recoveredValue29), (java.lang.String)(recoveredValue30), (java.lang.String)(recoveredValue28), (java.lang.String)(recoveredValue31));
                  java.lang.String recoveredValue32 = recoveredValue30;
                  com.spire.presentation.packages.sprwvn recoveredValue33 = ((com.spire.presentation.packages.sprtvq)(this)).spr_u00B6_;
                  java.util.Iterator recoveredValue34 = ((java.lang.Iterable)(recoveredValue33)).iterator();
                  java.util.Iterator recoveredValue35 = recoveredValue34;
                  java.lang.String recoveredValue36 = (java.lang.String)(recoveredValue32);
                  java.util.Iterator recoveredValue37 = (java.util.Iterator)(recoveredValue34);
                  looprecoveredValue38: while (true) {
                     boolean recoveredValue39 = ((java.util.Iterator)(recoveredValue37)).hasNext();
                     if ((recoveredValue39 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue40 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue36));
                        java.lang.String recoveredValue41 = recoveredValue40;
                        java.lang.String recoveredValue42 = "cnt";
                        java.lang.String recoveredValue43 = "";
                        java.lang.String recoveredValue44 = "";
                        ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25D1__u253A_((java.lang.String)(recoveredValue42), (java.lang.String)(recoveredValue43), (java.lang.String)(recoveredValue41), (java.lang.String)(recoveredValue44));
                        java.lang.String recoveredValue45 = recoveredValue43;
                        com.spire.presentation.packages.sprwvn recoveredValue46 = ((com.spire.presentation.packages.sprtvq)(this)).spr_u201D_;
                        java.util.Iterator recoveredValue47 = ((java.lang.Iterable)(recoveredValue46)).iterator();
                        java.util.Iterator recoveredValue48 = recoveredValue47;
                        java.lang.String recoveredValue49 = (java.lang.String)(recoveredValue45);
                        java.util.Iterator recoveredValue50 = (java.util.Iterator)(recoveredValue47);
                        looprecoveredValue51: while (true) {
                           boolean recoveredValue52 = ((java.util.Iterator)(recoveredValue50)).hasNext();
                           if ((recoveredValue52 ? 1 : 0) == 0) {
                              java.lang.String recoveredValue53 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue49));
                              java.lang.String recoveredValue54 = recoveredValue53;
                              java.lang.String recoveredValue55 = "st";
                              java.lang.String recoveredValue56 = "";
                              java.lang.String recoveredValue57 = "";
                              ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25D1__u253A_((java.lang.String)(recoveredValue55), (java.lang.String)(recoveredValue56), (java.lang.String)(recoveredValue54), (java.lang.String)(recoveredValue57));
                              java.lang.String recoveredValue58 = recoveredValue56;
                              com.spire.presentation.packages.sprwvn recoveredValue59 = ((com.spire.presentation.packages.sprtvq)(this)).spr_u2031_;
                              java.util.Iterator recoveredValue60 = ((java.lang.Iterable)(recoveredValue59)).iterator();
                              java.util.Iterator recoveredValue61 = recoveredValue60;
                              java.lang.String recoveredValue62 = (java.lang.String)(recoveredValue58);
                              java.util.Iterator recoveredValue63 = (java.util.Iterator)(recoveredValue60);
                              looprecoveredValue64: while (true) {
                                 boolean recoveredValue65 = ((java.util.Iterator)(recoveredValue63)).hasNext();
                                 if ((recoveredValue65 ? 1 : 0) == 0) {
                                    java.lang.String recoveredValue66 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue62));
                                    java.lang.String recoveredValue67 = recoveredValue66;
                                    java.lang.String recoveredValue68 = "step";
                                    java.lang.String recoveredValue69 = "";
                                    java.lang.String recoveredValue70 = "";
                                    ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25D1__u253A_((java.lang.String)(recoveredValue68), (java.lang.String)(recoveredValue69), (java.lang.String)(recoveredValue67), (java.lang.String)(recoveredValue70));
                                    java.lang.String recoveredValue71 = recoveredValue69;
                                    com.spire.presentation.packages.sprwvn recoveredValue72 = ((com.spire.presentation.packages.sprtvq)(this)).spr_u00A9_;
                                    java.util.Iterator recoveredValue73 = ((java.lang.Iterable)(recoveredValue72)).iterator();
                                    java.util.Iterator recoveredValue74 = recoveredValue73;
                                    java.lang.String recoveredValue75 = (java.lang.String)(recoveredValue71);
                                    java.util.Iterator recoveredValue76 = (java.util.Iterator)(recoveredValue73);
                                    looprecoveredValue77: while (true) {
                                       boolean recoveredValue78 = ((java.util.Iterator)(recoveredValue76)).hasNext();
                                       if ((recoveredValue78 ? 1 : 0) == 0) {
                                          java.lang.String recoveredValue79 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue75));
                                          java.lang.String recoveredValue80 = recoveredValue79;
                                          java.lang.String recoveredValue81 = "hideLastTrans";
                                          java.lang.String recoveredValue82 = "";
                                          ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25D1__u253A_((java.lang.String)(recoveredValue81), (java.lang.String)(recoveredValue82), (java.lang.String)(recoveredValue80), (java.lang.String)(recoveredValue82));
                                          super.spr_u25A9__u253B_((com.spire.presentation.packages.sprhfr)(arg0));
                                          return;
                                       } else {
                                          java.lang.Object recoveredValue83 = ((java.util.Iterator)(recoveredValue74)).next();
                                          java.lang.Boolean recoveredValue84 = (java.lang.Boolean)((java.lang.Object)(recoveredValue83));
                                          boolean recoveredValue85 = ((java.lang.Boolean)(recoveredValue84)).booleanValue();
                                          boolean recoveredValue86 = recoveredValue85;
                                          java.lang.StringBuilder recoveredValue88 = new java.lang.StringBuilder();
                                          if ((recoveredValue86 ? 1 : 0) != 0) {
                                             java.lang.String recoveredValue89 = "true";
                                             java.lang.StringBuilder recoveredValue90 = ((java.lang.StringBuilder)(recoveredValue88)).append((java.lang.String)(recoveredValue89));
                                             java.lang.StringBuilder recoveredValue91 = ((java.lang.StringBuilder)(recoveredValue90)).append((char)((char)(32)));
                                             java.lang.String recoveredValue92 = ((java.lang.StringBuilder)(recoveredValue91)).toString();
                                             java.lang.String recoveredValue93 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue75), (java.lang.String)(recoveredValue92));
                                             java.lang.String recoveredValue94 = recoveredValue93;
                                             java.lang.String recoveredValue95 = (java.lang.String)(recoveredValue94);
                                             java.util.Iterator recoveredValue96 = (java.util.Iterator)(recoveredValue74);
                                             recoveredValue75 = recoveredValue95;
                                             recoveredValue76 = recoveredValue96;
                                             continue looprecoveredValue77;
                                          } else {
                                             java.lang.String recoveredValue97 = "false";
                                             java.lang.StringBuilder recoveredValue98 = ((java.lang.StringBuilder)(recoveredValue88)).append((java.lang.String)(recoveredValue97));
                                             java.lang.StringBuilder recoveredValue99 = ((java.lang.StringBuilder)(recoveredValue98)).append((char)((char)(32)));
                                             java.lang.String recoveredValue100 = ((java.lang.StringBuilder)(recoveredValue99)).toString();
                                             java.lang.String recoveredValue101 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue75), (java.lang.String)(recoveredValue100));
                                             java.lang.String recoveredValue102 = recoveredValue101;
                                             java.lang.String recoveredValue103 = (java.lang.String)(recoveredValue102);
                                             java.util.Iterator recoveredValue104 = (java.util.Iterator)(recoveredValue74);
                                             recoveredValue75 = recoveredValue103;
                                             recoveredValue76 = recoveredValue104;
                                             continue looprecoveredValue77;
                                          }
                                       }
                                    }
                                 } else {
                                    java.lang.Object recoveredValue105 = ((java.util.Iterator)(recoveredValue61)).next();
                                    java.lang.Integer recoveredValue106 = (java.lang.Integer)((java.lang.Object)(recoveredValue105));
                                    int recoveredValue107 = ((java.lang.Integer)(recoveredValue106)).intValue();
                                    int recoveredValue108 = recoveredValue107;
                                    java.lang.StringBuilder recoveredValue110 = new java.lang.StringBuilder();
                                    java.lang.String recoveredValue111 = java.lang.Integer.toString((int)(recoveredValue108));
                                    java.lang.StringBuilder recoveredValue112 = ((java.lang.StringBuilder)(recoveredValue110)).insert((int)(0), (java.lang.String)(recoveredValue111));
                                    java.lang.StringBuilder recoveredValue113 = ((java.lang.StringBuilder)(recoveredValue112)).append((char)((char)(32)));
                                    java.lang.String recoveredValue114 = ((java.lang.StringBuilder)(recoveredValue113)).toString();
                                    java.lang.String recoveredValue115 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue62), (java.lang.String)(recoveredValue114));
                                    java.lang.String recoveredValue116 = recoveredValue115;
                                    java.lang.String recoveredValue117 = (java.lang.String)(recoveredValue116);
                                    java.util.Iterator recoveredValue118 = (java.util.Iterator)(recoveredValue61);
                                    recoveredValue62 = recoveredValue117;
                                    recoveredValue63 = recoveredValue118;
                                    continue looprecoveredValue64;
                                 }
                              }
                           } else {
                              java.lang.Object recoveredValue119 = ((java.util.Iterator)(recoveredValue48)).next();
                              java.lang.Integer recoveredValue120 = (java.lang.Integer)((java.lang.Object)(recoveredValue119));
                              int recoveredValue121 = ((java.lang.Integer)(recoveredValue120)).intValue();
                              int recoveredValue122 = recoveredValue121;
                              java.lang.StringBuilder recoveredValue124 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue125 = java.lang.Integer.toString((int)(recoveredValue122));
                              java.lang.StringBuilder recoveredValue126 = ((java.lang.StringBuilder)(recoveredValue124)).insert((int)(0), (java.lang.String)(recoveredValue125));
                              java.lang.StringBuilder recoveredValue127 = ((java.lang.StringBuilder)(recoveredValue126)).append((char)((char)(32)));
                              java.lang.String recoveredValue128 = ((java.lang.StringBuilder)(recoveredValue127)).toString();
                              java.lang.String recoveredValue129 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue49), (java.lang.String)(recoveredValue128));
                              java.lang.String recoveredValue130 = recoveredValue129;
                              java.lang.String recoveredValue131 = (java.lang.String)(recoveredValue130);
                              java.util.Iterator recoveredValue132 = (java.util.Iterator)(recoveredValue48);
                              recoveredValue49 = recoveredValue131;
                              recoveredValue50 = recoveredValue132;
                              continue looprecoveredValue51;
                           }
                        }
                     } else {
                        java.lang.Object recoveredValue133 = ((java.util.Iterator)(recoveredValue35)).next();
                        java.lang.Integer recoveredValue134 = (java.lang.Integer)((java.lang.Object)(recoveredValue133));
                        int recoveredValue135 = ((java.lang.Integer)(recoveredValue134)).intValue();
                        int recoveredValue136 = recoveredValue135;
                        java.lang.StringBuilder recoveredValue138 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue139 = java.lang.Integer.toString((int)(recoveredValue136));
                        java.lang.StringBuilder recoveredValue140 = ((java.lang.StringBuilder)(recoveredValue138)).insert((int)(0), (java.lang.String)(recoveredValue139));
                        java.lang.StringBuilder recoveredValue141 = ((java.lang.StringBuilder)(recoveredValue140)).append((char)((char)(32)));
                        java.lang.String recoveredValue142 = ((java.lang.StringBuilder)(recoveredValue141)).toString();
                        java.lang.String recoveredValue143 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue36), (java.lang.String)(recoveredValue142));
                        java.lang.String recoveredValue144 = recoveredValue143;
                        java.lang.String recoveredValue145 = (java.lang.String)(recoveredValue144);
                        java.util.Iterator recoveredValue146 = (java.util.Iterator)(recoveredValue35);
                        recoveredValue36 = recoveredValue145;
                        recoveredValue37 = recoveredValue146;
                        continue looprecoveredValue38;
                     }
                  }
               } else {
                  java.lang.Object recoveredValue147 = ((java.util.Iterator)(recoveredValue23)).next();
                  com.spire.presentation.packages.sprjkr recoveredValue148 = (com.spire.presentation.packages.sprjkr)((java.lang.Object)(recoveredValue147));
                  com.spire.presentation.packages.sprjkr recoveredValue149 = recoveredValue148;
                  com.spire.presentation.packages.sprjkr recoveredValue150 = com.spire.presentation.packages.sprjkr.spr_u2018_;
                  if (((java.lang.Object)(recoveredValue148)) == ((java.lang.Object)(recoveredValue150))) {
                     java.lang.String recoveredValue151 = (java.lang.String)(recoveredValue24);
                     recoveredValue24 = recoveredValue151;
                     continue looprecoveredValue25;
                  } else {
                     java.lang.StringBuilder recoveredValue153 = new java.lang.StringBuilder();
                     com.spire.presentation.packages.sprvqz recoveredValue154 = com.spire.presentation.packages.sprtvq.spr_u2020_;
                     int recoveredValue155 = ((com.spire.presentation.packages.sprjkr)(recoveredValue149)).spr_u2540_();
                     java.lang.String recoveredValue156 = ((com.spire.presentation.packages.sprvqz)(recoveredValue154)).spr_u2534_((int)(recoveredValue155));
                     java.lang.StringBuilder recoveredValue157 = ((java.lang.StringBuilder)(recoveredValue153)).insert((int)(0), (java.lang.String)(recoveredValue156));
                     java.lang.StringBuilder recoveredValue158 = ((java.lang.StringBuilder)(recoveredValue157)).append((char)((char)(32)));
                     java.lang.String recoveredValue159 = ((java.lang.StringBuilder)(recoveredValue158)).toString();
                     java.lang.String recoveredValue160 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue24), (java.lang.String)(recoveredValue159));
                     java.lang.String recoveredValue161 = recoveredValue160;
                     java.lang.String recoveredValue162 = (java.lang.String)(recoveredValue161);
                     recoveredValue24 = recoveredValue162;
                     continue looprecoveredValue25;
                  }
               }
            }
         } else {
            java.lang.Object recoveredValue163 = ((java.util.Iterator)(recoveredValue10)).next();
            java.lang.Integer recoveredValue164 = (java.lang.Integer)((java.lang.Object)(recoveredValue163));
            int recoveredValue165 = ((java.lang.Integer)(recoveredValue164)).intValue();
            int recoveredValue166 = recoveredValue165;
            java.lang.StringBuilder recoveredValue168 = new java.lang.StringBuilder();
            com.spire.presentation.packages.sprvqz recoveredValue169 = com.spire.presentation.packages.sprtvq.spr_u203C_;
            java.lang.Integer recoveredValue170 = java.lang.Integer.valueOf((int)(recoveredValue166));
            int recoveredValue171 = ((java.lang.Integer)(recoveredValue170)).intValue();
            java.lang.String recoveredValue172 = ((com.spire.presentation.packages.sprvqz)(recoveredValue169)).spr_u2534_((int)(recoveredValue171));
            java.lang.StringBuilder recoveredValue173 = ((java.lang.StringBuilder)(recoveredValue168)).append((java.lang.String)(recoveredValue172));
            java.lang.StringBuilder recoveredValue174 = ((java.lang.StringBuilder)(recoveredValue173)).append((char)((char)(32)));
            java.lang.String recoveredValue175 = ((java.lang.StringBuilder)(recoveredValue174)).toString();
            java.lang.String recoveredValue176 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue11), (java.lang.String)(recoveredValue175));
            java.lang.String recoveredValue177 = recoveredValue176;
            java.lang.String recoveredValue178 = (java.lang.String)(recoveredValue177);
            java.util.Iterator recoveredValue179 = (java.util.Iterator)(recoveredValue10);
            recoveredValue11 = recoveredValue178;
            recoveredValue12 = recoveredValue179;
            continue looprecoveredValue13;
         }
      }
   }
}
