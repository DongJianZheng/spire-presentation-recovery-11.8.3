package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.charts.ChartType;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprrnba extends spreoba {
   public sprpyba spr_u2020_;
   public sprhfr spr_u2026_;
   public sprzfca spr_u203C_;
   public sprevba spr_u201D_;
   public static final String spr_u2031_ = "stockChart";

   @Override
   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException, sprftaa {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("stockChart", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      super.spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr);
      Iterator a;
      Iterator iterator1 = a = super.spr_u201D_.iterator();

      while (iterator1.hasNext()) {
         sprbwba ax = (sprbwba)a.next();
         iterator1 = a;
         ax.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      iterator1 = a = super.spr_u203C_.iterator();

      while (iterator1.hasNext()) {
         sprlgca sprlgca = (sprlgca)a.next();
         iterator1 = a;
         sprlgca.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2026_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2026_);
      }

      for (java.util.Iterator iteratorR1393_5 = super.spr_u201D_.iterator(); iteratorR1393_5.hasNext();) {
         sprbwba sprbwba = (sprbwba)iteratorR1393_5.next();
         String s1 = sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u00023\u001f:\u0019:\u000f$[\"8:\u00196\u000e,");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = sprxvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u0004S\b");
         String s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
         if (!sprbwba.spr_u00B6_) {
            sprebca.spr_u2584__u3020_/* $VF was: spr▄〠 */(sprbwba, sprhfr, s);
         }
      }
   }

   @Override
   public ChartType spr_u2583_/* $VF was: spr▃ */() {
      return ChartType.STOCK_HIGH_LOW_CLOSE;
   }

   @Override
   public void spr_u2527__u2539_(com.spire.presentation.packages.sprhfr arg0) throws com.spire.presentation.DocumentEditException, java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
      super.spr_u2527__u2539_((com.spire.presentation.packages.sprhfr)(arg0));
      java.lang.String recoveredValue0 = com.spire.presentation.packages.sprzfca.spr_u201D_;
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue2 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      if (recoveredValue2 == null) {
         java.lang.String recoveredValue3 = "extLst";
         java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue5 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue3), (java.lang.String)(recoveredValue4));
         ((com.spire.presentation.packages.sprrnba)(this)).spr_u2026_ = recoveredValue5;
         java.lang.String recoveredValue6 = com.spire.presentation.packages.sprpyba.spr_u2031_;
         java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue8 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue7));
         if (recoveredValue8 == null) {
            com.spire.presentation.packages.sprwvn recoveredValue9 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
            ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).clear();
            java.lang.String recoveredValue10 = com.spire.presentation.packages.sprbwba.spr_u2031_;
            java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
            com.spire.presentation.packages.sprhfr[] recoveredValue12 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue10), (java.lang.String)(recoveredValue11));
            com.spire.presentation.packages.sprhfr[] recoveredValue13 = recoveredValue12;
            int recoveredValue14 = recoveredValue12.length;
            int recoveredValue15 = recoveredValue14;
            int recoveredValue16 = 0;
            int recoveredValue17 = (int)(recoveredValue16);
            int recoveredValue18 = (int)(0);
            looprecoveredValue19: while (true) {
               if (recoveredValue18 >= recoveredValue15) {
                  com.spire.presentation.packages.sprhfr recoveredValue20 = ((com.spire.presentation.packages.sprrnba)(this)).spr_u2026_;
                  if (recoveredValue20 == null) {
                     java.lang.String recoveredValue21 = com.spire.presentation.packages.sprevba.spr_u201D_;
                     java.lang.String recoveredValue22 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                     com.spire.presentation.packages.sprhfr recoveredValue23 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue21), (java.lang.String)(recoveredValue22));
                     if (recoveredValue23 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprevba recoveredValue25 = new com.spire.presentation.packages.sprevba();
                        ((com.spire.presentation.packages.sprrnba)(this)).spr_u201D_ = recoveredValue25;
                        com.spire.presentation.packages.sprevba recoveredValue26 = ((com.spire.presentation.packages.sprrnba)(this)).spr_u201D_;
                        ((com.spire.presentation.packages.sprevba)(recoveredValue26)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                        return;
                     }
                  } else {
                     java.lang.String recoveredValue27 = "9\u00023\u001f:\u0019:\u000f$[\"8:\u00196\u000e,";
                     java.lang.String recoveredValue28 = com.spire.presentation.packages.sprzyfa.spr_u2156__u201C_((java.lang.String)(recoveredValue27));
                     java.lang.Object[] recoveredValue29 = new java.lang.Object[1];
                     java.lang.String recoveredValue30 = "q\u0004S\b";
                     java.lang.String recoveredValue31 = com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(recoveredValue30));
                     ((java.lang.Object[])(recoveredValue29))[0] = recoveredValue31;
                     java.lang.String recoveredValue32 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue28), (java.lang.Object[])(recoveredValue29));
                     java.lang.String recoveredValue33 = recoveredValue32;
                     com.spire.presentation.packages.sprhfr recoveredValue34 = ((com.spire.presentation.packages.sprrnba)(this)).spr_u2026_;
                     com.spire.presentation.packages.sprwvn recoveredValue35 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                     com.spire.presentation.packages.sprebca.spr_u21A1__u3027_((com.spire.presentation.packages.sprhfr)(recoveredValue34), (java.lang.String)(recoveredValue33), (com.spire.presentation.packages.spreoba)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue35));
                     java.lang.String recoveredValue36 = com.spire.presentation.packages.sprevba.spr_u201D_;
                     java.lang.String recoveredValue37 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                     com.spire.presentation.packages.sprhfr recoveredValue38 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue36), (java.lang.String)(recoveredValue37));
                     if (recoveredValue38 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprevba recoveredValue40 = new com.spire.presentation.packages.sprevba();
                        ((com.spire.presentation.packages.sprrnba)(this)).spr_u201D_ = recoveredValue40;
                        com.spire.presentation.packages.sprevba recoveredValue41 = ((com.spire.presentation.packages.sprrnba)(this)).spr_u201D_;
                        ((com.spire.presentation.packages.sprevba)(recoveredValue41)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                        return;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprhfr recoveredValue42 = recoveredValue13[recoveredValue17];
                  com.spire.presentation.packages.sprhfr recoveredValue43 = recoveredValue42;
                  com.spire.presentation.packages.sprbwba recoveredValue45 = new com.spire.presentation.packages.sprbwba();
                  com.spire.presentation.packages.sprbwba recoveredValue46 = recoveredValue45;
                  ((com.spire.presentation.packages.sprbwba)(recoveredValue46)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue43));
                  ((com.spire.presentation.packages.sprjtba)(recoveredValue45)).spr_u203C_ = this;
                  int recoveredValue47 = recoveredValue17 + (1);
                  com.spire.presentation.packages.sprwvn recoveredValue48 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                  int recoveredValue49 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue48), (java.lang.Object)(recoveredValue46));
                  int recoveredValue50 = (int)(recoveredValue47);
                  int recoveredValue51 = (int)(recoveredValue47);
                  recoveredValue17 = recoveredValue50;
                  recoveredValue18 = recoveredValue51;
                  continue looprecoveredValue19;
               }
            }
         } else {
            com.spire.presentation.packages.sprpyba recoveredValue53 = new com.spire.presentation.packages.sprpyba();
            ((com.spire.presentation.packages.sprrnba)(this)).spr_u2020_ = recoveredValue53;
            com.spire.presentation.packages.sprpyba recoveredValue54 = ((com.spire.presentation.packages.sprrnba)(this)).spr_u2020_;
            ((com.spire.presentation.packages.sprpyba)(recoveredValue54)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            com.spire.presentation.packages.sprwvn recoveredValue55 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
            ((com.spire.presentation.packages.sprwvn)(recoveredValue55)).clear();
            java.lang.String recoveredValue56 = com.spire.presentation.packages.sprbwba.spr_u2031_;
            java.lang.String recoveredValue57 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
            com.spire.presentation.packages.sprhfr[] recoveredValue58 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue56), (java.lang.String)(recoveredValue57));
            com.spire.presentation.packages.sprhfr[] recoveredValue59 = recoveredValue58;
            int recoveredValue60 = recoveredValue58.length;
            int recoveredValue61 = recoveredValue60;
            int recoveredValue62 = 0;
            int recoveredValue63 = (int)(recoveredValue62);
            int recoveredValue64 = (int)(0);
            looprecoveredValue65: while (true) {
               if (recoveredValue64 >= recoveredValue61) {
                  com.spire.presentation.packages.sprhfr recoveredValue66 = ((com.spire.presentation.packages.sprrnba)(this)).spr_u2026_;
                  if (recoveredValue66 == null) {
                     java.lang.String recoveredValue67 = com.spire.presentation.packages.sprevba.spr_u201D_;
                     java.lang.String recoveredValue68 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                     com.spire.presentation.packages.sprhfr recoveredValue69 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue67), (java.lang.String)(recoveredValue68));
                     if (recoveredValue69 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprevba recoveredValue71 = new com.spire.presentation.packages.sprevba();
                        ((com.spire.presentation.packages.sprrnba)(this)).spr_u201D_ = recoveredValue71;
                        com.spire.presentation.packages.sprevba recoveredValue72 = ((com.spire.presentation.packages.sprrnba)(this)).spr_u201D_;
                        ((com.spire.presentation.packages.sprevba)(recoveredValue72)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                        return;
                     }
                  } else {
                     java.lang.String recoveredValue73 = "9\u00023\u001f:\u0019:\u000f$[\"8:\u00196\u000e,";
                     java.lang.String recoveredValue74 = com.spire.presentation.packages.sprzyfa.spr_u2156__u201C_((java.lang.String)(recoveredValue73));
                     java.lang.Object[] recoveredValue75 = new java.lang.Object[1];
                     java.lang.String recoveredValue76 = "q\u0004S\b";
                     java.lang.String recoveredValue77 = com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(recoveredValue76));
                     ((java.lang.Object[])(recoveredValue75))[0] = recoveredValue77;
                     java.lang.String recoveredValue78 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue74), (java.lang.Object[])(recoveredValue75));
                     java.lang.String recoveredValue79 = recoveredValue78;
                     com.spire.presentation.packages.sprhfr recoveredValue80 = ((com.spire.presentation.packages.sprrnba)(this)).spr_u2026_;
                     com.spire.presentation.packages.sprwvn recoveredValue81 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                     com.spire.presentation.packages.sprebca.spr_u21A1__u3027_((com.spire.presentation.packages.sprhfr)(recoveredValue80), (java.lang.String)(recoveredValue79), (com.spire.presentation.packages.spreoba)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue81));
                     java.lang.String recoveredValue82 = com.spire.presentation.packages.sprevba.spr_u201D_;
                     java.lang.String recoveredValue83 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                     com.spire.presentation.packages.sprhfr recoveredValue84 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue82), (java.lang.String)(recoveredValue83));
                     if (recoveredValue84 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprevba recoveredValue86 = new com.spire.presentation.packages.sprevba();
                        ((com.spire.presentation.packages.sprrnba)(this)).spr_u201D_ = recoveredValue86;
                        com.spire.presentation.packages.sprevba recoveredValue87 = ((com.spire.presentation.packages.sprrnba)(this)).spr_u201D_;
                        ((com.spire.presentation.packages.sprevba)(recoveredValue87)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                        return;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprhfr recoveredValue88 = recoveredValue59[recoveredValue63];
                  com.spire.presentation.packages.sprhfr recoveredValue89 = recoveredValue88;
                  com.spire.presentation.packages.sprbwba recoveredValue91 = new com.spire.presentation.packages.sprbwba();
                  com.spire.presentation.packages.sprbwba recoveredValue92 = recoveredValue91;
                  ((com.spire.presentation.packages.sprbwba)(recoveredValue92)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue89));
                  ((com.spire.presentation.packages.sprjtba)(recoveredValue91)).spr_u203C_ = this;
                  int recoveredValue93 = recoveredValue63 + (1);
                  com.spire.presentation.packages.sprwvn recoveredValue94 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                  int recoveredValue95 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue94), (java.lang.Object)(recoveredValue92));
                  int recoveredValue96 = (int)(recoveredValue93);
                  int recoveredValue97 = (int)(recoveredValue93);
                  recoveredValue63 = recoveredValue96;
                  recoveredValue64 = recoveredValue97;
                  continue looprecoveredValue65;
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprzfca recoveredValue99 = new com.spire.presentation.packages.sprzfca();
         ((com.spire.presentation.packages.sprrnba)(this)).spr_u203C_ = recoveredValue99;
         com.spire.presentation.packages.sprzfca recoveredValue100 = ((com.spire.presentation.packages.sprrnba)(this)).spr_u203C_;
         ((com.spire.presentation.packages.sprzfca)(recoveredValue100)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
         java.lang.String recoveredValue101 = "extLst";
         java.lang.String recoveredValue102 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue103 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue101), (java.lang.String)(recoveredValue102));
         ((com.spire.presentation.packages.sprrnba)(this)).spr_u2026_ = recoveredValue103;
         java.lang.String recoveredValue104 = com.spire.presentation.packages.sprpyba.spr_u2031_;
         java.lang.String recoveredValue105 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue106 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue104), (java.lang.String)(recoveredValue105));
         if (recoveredValue106 == null) {
            com.spire.presentation.packages.sprwvn recoveredValue107 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
            ((com.spire.presentation.packages.sprwvn)(recoveredValue107)).clear();
            java.lang.String recoveredValue108 = com.spire.presentation.packages.sprbwba.spr_u2031_;
            java.lang.String recoveredValue109 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
            com.spire.presentation.packages.sprhfr[] recoveredValue110 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue108), (java.lang.String)(recoveredValue109));
            com.spire.presentation.packages.sprhfr[] recoveredValue111 = recoveredValue110;
            int recoveredValue112 = recoveredValue110.length;
            int recoveredValue113 = recoveredValue112;
            int recoveredValue114 = 0;
            int recoveredValue115 = (int)(recoveredValue114);
            int recoveredValue116 = (int)(0);
            looprecoveredValue117: while (true) {
               if (recoveredValue116 >= recoveredValue113) {
                  com.spire.presentation.packages.sprhfr recoveredValue118 = ((com.spire.presentation.packages.sprrnba)(this)).spr_u2026_;
                  if (recoveredValue118 == null) {
                     java.lang.String recoveredValue119 = com.spire.presentation.packages.sprevba.spr_u201D_;
                     java.lang.String recoveredValue120 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                     com.spire.presentation.packages.sprhfr recoveredValue121 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue119), (java.lang.String)(recoveredValue120));
                     if (recoveredValue121 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprevba recoveredValue123 = new com.spire.presentation.packages.sprevba();
                        ((com.spire.presentation.packages.sprrnba)(this)).spr_u201D_ = recoveredValue123;
                        com.spire.presentation.packages.sprevba recoveredValue124 = ((com.spire.presentation.packages.sprrnba)(this)).spr_u201D_;
                        ((com.spire.presentation.packages.sprevba)(recoveredValue124)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                        return;
                     }
                  } else {
                     java.lang.String recoveredValue125 = "9\u00023\u001f:\u0019:\u000f$[\"8:\u00196\u000e,";
                     java.lang.String recoveredValue126 = com.spire.presentation.packages.sprzyfa.spr_u2156__u201C_((java.lang.String)(recoveredValue125));
                     java.lang.Object[] recoveredValue127 = new java.lang.Object[1];
                     java.lang.String recoveredValue128 = "q\u0004S\b";
                     java.lang.String recoveredValue129 = com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(recoveredValue128));
                     ((java.lang.Object[])(recoveredValue127))[0] = recoveredValue129;
                     java.lang.String recoveredValue130 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue126), (java.lang.Object[])(recoveredValue127));
                     java.lang.String recoveredValue131 = recoveredValue130;
                     com.spire.presentation.packages.sprhfr recoveredValue132 = ((com.spire.presentation.packages.sprrnba)(this)).spr_u2026_;
                     com.spire.presentation.packages.sprwvn recoveredValue133 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                     com.spire.presentation.packages.sprebca.spr_u21A1__u3027_((com.spire.presentation.packages.sprhfr)(recoveredValue132), (java.lang.String)(recoveredValue131), (com.spire.presentation.packages.spreoba)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue133));
                     java.lang.String recoveredValue134 = com.spire.presentation.packages.sprevba.spr_u201D_;
                     java.lang.String recoveredValue135 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                     com.spire.presentation.packages.sprhfr recoveredValue136 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue134), (java.lang.String)(recoveredValue135));
                     if (recoveredValue136 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprevba recoveredValue138 = new com.spire.presentation.packages.sprevba();
                        ((com.spire.presentation.packages.sprrnba)(this)).spr_u201D_ = recoveredValue138;
                        com.spire.presentation.packages.sprevba recoveredValue139 = ((com.spire.presentation.packages.sprrnba)(this)).spr_u201D_;
                        ((com.spire.presentation.packages.sprevba)(recoveredValue139)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                        return;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprhfr recoveredValue140 = recoveredValue111[recoveredValue115];
                  com.spire.presentation.packages.sprhfr recoveredValue141 = recoveredValue140;
                  com.spire.presentation.packages.sprbwba recoveredValue143 = new com.spire.presentation.packages.sprbwba();
                  com.spire.presentation.packages.sprbwba recoveredValue144 = recoveredValue143;
                  ((com.spire.presentation.packages.sprbwba)(recoveredValue144)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue141));
                  ((com.spire.presentation.packages.sprjtba)(recoveredValue143)).spr_u203C_ = this;
                  int recoveredValue145 = recoveredValue115 + (1);
                  com.spire.presentation.packages.sprwvn recoveredValue146 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                  int recoveredValue147 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue146), (java.lang.Object)(recoveredValue144));
                  int recoveredValue148 = (int)(recoveredValue145);
                  int recoveredValue149 = (int)(recoveredValue145);
                  recoveredValue115 = recoveredValue148;
                  recoveredValue116 = recoveredValue149;
                  continue looprecoveredValue117;
               }
            }
         } else {
            com.spire.presentation.packages.sprpyba recoveredValue151 = new com.spire.presentation.packages.sprpyba();
            ((com.spire.presentation.packages.sprrnba)(this)).spr_u2020_ = recoveredValue151;
            com.spire.presentation.packages.sprpyba recoveredValue152 = ((com.spire.presentation.packages.sprrnba)(this)).spr_u2020_;
            ((com.spire.presentation.packages.sprpyba)(recoveredValue152)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            com.spire.presentation.packages.sprwvn recoveredValue153 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
            ((com.spire.presentation.packages.sprwvn)(recoveredValue153)).clear();
            java.lang.String recoveredValue154 = com.spire.presentation.packages.sprbwba.spr_u2031_;
            java.lang.String recoveredValue155 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
            com.spire.presentation.packages.sprhfr[] recoveredValue156 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue154), (java.lang.String)(recoveredValue155));
            com.spire.presentation.packages.sprhfr[] recoveredValue157 = recoveredValue156;
            int recoveredValue158 = recoveredValue156.length;
            int recoveredValue159 = recoveredValue158;
            int recoveredValue160 = 0;
            int recoveredValue161 = (int)(recoveredValue160);
            int recoveredValue162 = (int)(0);
            looprecoveredValue163: while (true) {
               if (recoveredValue162 >= recoveredValue159) {
                  com.spire.presentation.packages.sprhfr recoveredValue164 = ((com.spire.presentation.packages.sprrnba)(this)).spr_u2026_;
                  if (recoveredValue164 == null) {
                     java.lang.String recoveredValue165 = com.spire.presentation.packages.sprevba.spr_u201D_;
                     java.lang.String recoveredValue166 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                     com.spire.presentation.packages.sprhfr recoveredValue167 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue165), (java.lang.String)(recoveredValue166));
                     if (recoveredValue167 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprevba recoveredValue169 = new com.spire.presentation.packages.sprevba();
                        ((com.spire.presentation.packages.sprrnba)(this)).spr_u201D_ = recoveredValue169;
                        com.spire.presentation.packages.sprevba recoveredValue170 = ((com.spire.presentation.packages.sprrnba)(this)).spr_u201D_;
                        ((com.spire.presentation.packages.sprevba)(recoveredValue170)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                        return;
                     }
                  } else {
                     java.lang.String recoveredValue171 = "9\u00023\u001f:\u0019:\u000f$[\"8:\u00196\u000e,";
                     java.lang.String recoveredValue172 = com.spire.presentation.packages.sprzyfa.spr_u2156__u201C_((java.lang.String)(recoveredValue171));
                     java.lang.Object[] recoveredValue173 = new java.lang.Object[1];
                     java.lang.String recoveredValue174 = "q\u0004S\b";
                     java.lang.String recoveredValue175 = com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(recoveredValue174));
                     ((java.lang.Object[])(recoveredValue173))[0] = recoveredValue175;
                     java.lang.String recoveredValue176 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue172), (java.lang.Object[])(recoveredValue173));
                     java.lang.String recoveredValue177 = recoveredValue176;
                     com.spire.presentation.packages.sprhfr recoveredValue178 = ((com.spire.presentation.packages.sprrnba)(this)).spr_u2026_;
                     com.spire.presentation.packages.sprwvn recoveredValue179 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                     com.spire.presentation.packages.sprebca.spr_u21A1__u3027_((com.spire.presentation.packages.sprhfr)(recoveredValue178), (java.lang.String)(recoveredValue177), (com.spire.presentation.packages.spreoba)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue179));
                     java.lang.String recoveredValue180 = com.spire.presentation.packages.sprevba.spr_u201D_;
                     java.lang.String recoveredValue181 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                     com.spire.presentation.packages.sprhfr recoveredValue182 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue180), (java.lang.String)(recoveredValue181));
                     if (recoveredValue182 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprevba recoveredValue184 = new com.spire.presentation.packages.sprevba();
                        ((com.spire.presentation.packages.sprrnba)(this)).spr_u201D_ = recoveredValue184;
                        com.spire.presentation.packages.sprevba recoveredValue185 = ((com.spire.presentation.packages.sprrnba)(this)).spr_u201D_;
                        ((com.spire.presentation.packages.sprevba)(recoveredValue185)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                        return;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprhfr recoveredValue186 = recoveredValue157[recoveredValue161];
                  com.spire.presentation.packages.sprhfr recoveredValue187 = recoveredValue186;
                  com.spire.presentation.packages.sprbwba recoveredValue189 = new com.spire.presentation.packages.sprbwba();
                  com.spire.presentation.packages.sprbwba recoveredValue190 = recoveredValue189;
                  ((com.spire.presentation.packages.sprbwba)(recoveredValue190)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue187));
                  ((com.spire.presentation.packages.sprjtba)(recoveredValue189)).spr_u203C_ = this;
                  int recoveredValue191 = recoveredValue161 + (1);
                  com.spire.presentation.packages.sprwvn recoveredValue192 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                  int recoveredValue193 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue192), (java.lang.Object)(recoveredValue190));
                  int recoveredValue194 = (int)(recoveredValue191);
                  int recoveredValue195 = (int)(recoveredValue191);
                  recoveredValue161 = recoveredValue194;
                  recoveredValue162 = recoveredValue195;
                  continue looprecoveredValue163;
               }
            }
         }
      }
   }

   @Override
   public void spr_u253D__u3020_/* $VF was: spr┽〠 */(ChartType charttype, sprgpba sprgpba) {
   }

   @Override
   public sprjtba spr_u203C__u3027_/* $VF was: spr‼〧 */() {
      sprbwba sprbwba = new sprbwba();
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(((spreoba)this).spr_u201D_, sprbwba);
      return sprbwba;
   }
}
