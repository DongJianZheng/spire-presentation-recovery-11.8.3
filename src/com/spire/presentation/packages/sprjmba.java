package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.charts.ChartType;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprjmba extends spreoba {
   public static final String spr_u2020_ = "line3DChart";
   public sprzfca spr_u2026_;
   public sprgzba spr_u203C_;
   public sprrzba spr_u201D_;
   public sprhfr spr_u2031_;

   @Override
   public int spr_u232E__u2026_/* $VF was: spr⌮… */() {
      return this.spr_u203C_ != null ? this.spr_u203C_.spr_u201D_ : 150;
   }

   @Override
   public void spr_u253D__u3020_/* $VF was: spr┽〠 */(ChartType charttype, sprgpba sprgpba) {
      this.spr_u201D_ = new sprrzba();
      this.spr_u201D_.spr_u203C_ = sprxwba.spr_u2031_;
   }

   @Override
   public boolean spr_u257F__u00B6_() {
      com.spire.presentation.packages.sprooba recoveredValue0 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
      if (recoveredValue0 != null) {
         com.spire.presentation.packages.sprooba recoveredValue1 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
         boolean recoveredValue2 = ((com.spire.presentation.packages.sprooba)(recoveredValue1)).spr_u201D_;
         return recoveredValue2;
      } else {
         return ((0 & 1) != 0);
      }
   }

   @Override
   public void spr_u2510__u00B6_(boolean arg0) {
      com.spire.presentation.packages.sprooba recoveredValue0 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
      if (recoveredValue0 != null) {
         com.spire.presentation.packages.sprooba recoveredValue1 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
         ((com.spire.presentation.packages.sprooba)(recoveredValue1)).spr_u201D_ = arg0;
         return;
      } else {
         com.spire.presentation.packages.sprooba recoveredValue3 = new com.spire.presentation.packages.sprooba();
         ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue3;
         com.spire.presentation.packages.sprooba recoveredValue4 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
         ((com.spire.presentation.packages.sprooba)(recoveredValue4)).spr_u201D_ = arg0;
         return;
      }
   }

   @Override
   public sprjtba spr_u203C__u3027_/* $VF was: spr‼〧 */() {
      sprbwba sprbwba = new sprbwba();
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(((spreoba)this).spr_u201D_, sprbwba);
      return sprbwba;
   }

   @Override
   public boolean spr_u258D__u3020_/* $VF was: spr▍〠 */() {
      return true;
   }

   @Override
   public ChartType spr_u2583_/* $VF was: spr▃ */() {
      return ChartType.LINE_3_D;
   }

   @Override
   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException, sprftaa {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("line3DChart", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      super.spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr);
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2020_ != null) {
         super.spr_u2020_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      Iterator a;
      Iterator iterator1 = a = super.spr_u201D_.iterator();

      while (iterator1.hasNext()) {
         sprbwba ax = (sprbwba)a.next();
         iterator1 = a;
         ax.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2026_ != null) {
         this.spr_u2026_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2031_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2031_);
      }

      for (java.util.Iterator iteratorR1393_2 = super.spr_u201D_.iterator(); iteratorR1393_2.hasNext();) {
         sprbwba sprbwba = (sprbwba)iteratorR1393_2.next();
         String s1 = sprkxb.spr_u2156__u201C_/* $VF was: spr⅖“ */("0R:O3I3_-\u000b+h3I?^%");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = sprljg.spr_u2156__u201C_/* $VF was: spr⅖“ */("pqR}");
         String s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
         if (!sprbwba.spr_u00B6_) {
            sprebca.spr_u2584__u3020_/* $VF was: spr▄〠 */(sprbwba, sprhfr, s);
         }
      }
   }

   @Override
   public void spr_u215D__u00B6_/* $VF was: spr⅝¶ */(int i) {
      (this.spr_u203C_ = new sprgzba()).spr_u201D_ = i;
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
         ((com.spire.presentation.packages.sprjmba)(this)).spr_u2031_ = recoveredValue5;
         java.lang.String recoveredValue6 = com.spire.presentation.packages.sprgzba.spr_u2031_;
         java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue8 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue7));
         if (recoveredValue8 == null) {
            java.lang.String recoveredValue9 = com.spire.presentation.packages.sprrzba.spr_u2031_;
            java.lang.String recoveredValue10 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
            com.spire.presentation.packages.sprhfr recoveredValue11 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue9), (java.lang.String)(recoveredValue10));
            if (recoveredValue11 == null) {
               com.spire.presentation.packages.sprwvn recoveredValue12 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprwvn)(recoveredValue12)).clear();
               java.lang.String recoveredValue13 = com.spire.presentation.packages.sprbwba.spr_u2031_;
               java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
               com.spire.presentation.packages.sprhfr[] recoveredValue15 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue13), (java.lang.String)(recoveredValue14));
               com.spire.presentation.packages.sprhfr[] recoveredValue16 = recoveredValue15;
               int recoveredValue17 = recoveredValue15.length;
               int recoveredValue18 = recoveredValue17;
               int recoveredValue19 = 0;
               int recoveredValue20 = (int)(recoveredValue19);
               int recoveredValue21 = (int)(0);
               looprecoveredValue22: while (true) {
                  if (recoveredValue21 >= recoveredValue18) {
                     com.spire.presentation.packages.sprhfr recoveredValue23 = ((com.spire.presentation.packages.sprjmba)(this)).spr_u2031_;
                     if (recoveredValue23 == null) {
                        java.lang.String recoveredValue24 = com.spire.presentation.packages.sprooba.spr_u2031_;
                        java.lang.String recoveredValue25 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue26 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue24), (java.lang.String)(recoveredValue25));
                        if (recoveredValue26 == null) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprooba recoveredValue28 = new com.spire.presentation.packages.sprooba();
                           ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue28;
                           com.spire.presentation.packages.sprooba recoveredValue29 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                           ((com.spire.presentation.packages.sprooba)(recoveredValue29)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                           return;
                        }
                     } else {
                        java.lang.String recoveredValue30 = "0R:O3I3_-\u000b+h3I?^%";
                        java.lang.String recoveredValue31 = com.spire.presentation.packages.sprkxb.spr_u2156__u201C_((java.lang.String)(recoveredValue30));
                        java.lang.Object[] recoveredValue32 = new java.lang.Object[1];
                        java.lang.String recoveredValue33 = "pqR}";
                        java.lang.String recoveredValue34 = com.spire.presentation.packages.sprljg.spr_u2156__u201C_((java.lang.String)(recoveredValue33));
                        ((java.lang.Object[])(recoveredValue32))[0] = recoveredValue34;
                        java.lang.String recoveredValue35 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue31), (java.lang.Object[])(recoveredValue32));
                        java.lang.String recoveredValue36 = recoveredValue35;
                        com.spire.presentation.packages.sprhfr recoveredValue37 = ((com.spire.presentation.packages.sprjmba)(this)).spr_u2031_;
                        com.spire.presentation.packages.sprwvn recoveredValue38 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                        com.spire.presentation.packages.sprebca.spr_u21A1__u3027_((com.spire.presentation.packages.sprhfr)(recoveredValue37), (java.lang.String)(recoveredValue36), (com.spire.presentation.packages.spreoba)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue38));
                        java.lang.String recoveredValue39 = com.spire.presentation.packages.sprooba.spr_u2031_;
                        java.lang.String recoveredValue40 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue41 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue39), (java.lang.String)(recoveredValue40));
                        if (recoveredValue41 == null) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprooba recoveredValue43 = new com.spire.presentation.packages.sprooba();
                           ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue43;
                           com.spire.presentation.packages.sprooba recoveredValue44 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                           ((com.spire.presentation.packages.sprooba)(recoveredValue44)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprhfr recoveredValue45 = recoveredValue16[recoveredValue20];
                     com.spire.presentation.packages.sprhfr recoveredValue46 = recoveredValue45;
                     com.spire.presentation.packages.sprbwba recoveredValue48 = new com.spire.presentation.packages.sprbwba();
                     com.spire.presentation.packages.sprbwba recoveredValue49 = recoveredValue48;
                     ((com.spire.presentation.packages.sprbwba)(recoveredValue49)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue46));
                     ((com.spire.presentation.packages.sprjtba)(recoveredValue48)).spr_u203C_ = this;
                     int recoveredValue50 = recoveredValue20 + (1);
                     com.spire.presentation.packages.sprwvn recoveredValue51 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                     int recoveredValue52 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue51), (java.lang.Object)(recoveredValue49));
                     int recoveredValue53 = (int)(recoveredValue50);
                     int recoveredValue54 = (int)(recoveredValue50);
                     recoveredValue20 = recoveredValue53;
                     recoveredValue21 = recoveredValue54;
                     continue looprecoveredValue22;
                  }
               }
            } else {
               com.spire.presentation.packages.sprrzba recoveredValue56 = new com.spire.presentation.packages.sprrzba();
               ((com.spire.presentation.packages.sprjmba)(this)).spr_u201D_ = recoveredValue56;
               com.spire.presentation.packages.sprrzba recoveredValue57 = ((com.spire.presentation.packages.sprjmba)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprrzba)(recoveredValue57)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
               com.spire.presentation.packages.sprwvn recoveredValue58 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprwvn)(recoveredValue58)).clear();
               java.lang.String recoveredValue59 = com.spire.presentation.packages.sprbwba.spr_u2031_;
               java.lang.String recoveredValue60 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
               com.spire.presentation.packages.sprhfr[] recoveredValue61 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue59), (java.lang.String)(recoveredValue60));
               com.spire.presentation.packages.sprhfr[] recoveredValue62 = recoveredValue61;
               int recoveredValue63 = recoveredValue61.length;
               int recoveredValue64 = recoveredValue63;
               int recoveredValue65 = 0;
               int recoveredValue66 = (int)(recoveredValue65);
               int recoveredValue67 = (int)(0);
               looprecoveredValue68: while (true) {
                  if (recoveredValue67 >= recoveredValue64) {
                     com.spire.presentation.packages.sprhfr recoveredValue69 = ((com.spire.presentation.packages.sprjmba)(this)).spr_u2031_;
                     if (recoveredValue69 == null) {
                        java.lang.String recoveredValue70 = com.spire.presentation.packages.sprooba.spr_u2031_;
                        java.lang.String recoveredValue71 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue72 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue70), (java.lang.String)(recoveredValue71));
                        if (recoveredValue72 == null) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprooba recoveredValue74 = new com.spire.presentation.packages.sprooba();
                           ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue74;
                           com.spire.presentation.packages.sprooba recoveredValue75 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                           ((com.spire.presentation.packages.sprooba)(recoveredValue75)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                           return;
                        }
                     } else {
                        java.lang.String recoveredValue76 = "0R:O3I3_-\u000b+h3I?^%";
                        java.lang.String recoveredValue77 = com.spire.presentation.packages.sprkxb.spr_u2156__u201C_((java.lang.String)(recoveredValue76));
                        java.lang.Object[] recoveredValue78 = new java.lang.Object[1];
                        java.lang.String recoveredValue79 = "pqR}";
                        java.lang.String recoveredValue80 = com.spire.presentation.packages.sprljg.spr_u2156__u201C_((java.lang.String)(recoveredValue79));
                        ((java.lang.Object[])(recoveredValue78))[0] = recoveredValue80;
                        java.lang.String recoveredValue81 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue77), (java.lang.Object[])(recoveredValue78));
                        java.lang.String recoveredValue82 = recoveredValue81;
                        com.spire.presentation.packages.sprhfr recoveredValue83 = ((com.spire.presentation.packages.sprjmba)(this)).spr_u2031_;
                        com.spire.presentation.packages.sprwvn recoveredValue84 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                        com.spire.presentation.packages.sprebca.spr_u21A1__u3027_((com.spire.presentation.packages.sprhfr)(recoveredValue83), (java.lang.String)(recoveredValue82), (com.spire.presentation.packages.spreoba)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue84));
                        java.lang.String recoveredValue85 = com.spire.presentation.packages.sprooba.spr_u2031_;
                        java.lang.String recoveredValue86 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue87 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue85), (java.lang.String)(recoveredValue86));
                        if (recoveredValue87 == null) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprooba recoveredValue89 = new com.spire.presentation.packages.sprooba();
                           ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue89;
                           com.spire.presentation.packages.sprooba recoveredValue90 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                           ((com.spire.presentation.packages.sprooba)(recoveredValue90)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprhfr recoveredValue91 = recoveredValue62[recoveredValue66];
                     com.spire.presentation.packages.sprhfr recoveredValue92 = recoveredValue91;
                     com.spire.presentation.packages.sprbwba recoveredValue94 = new com.spire.presentation.packages.sprbwba();
                     com.spire.presentation.packages.sprbwba recoveredValue95 = recoveredValue94;
                     ((com.spire.presentation.packages.sprbwba)(recoveredValue95)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue92));
                     ((com.spire.presentation.packages.sprjtba)(recoveredValue94)).spr_u203C_ = this;
                     int recoveredValue96 = recoveredValue66 + (1);
                     com.spire.presentation.packages.sprwvn recoveredValue97 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                     int recoveredValue98 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue97), (java.lang.Object)(recoveredValue95));
                     int recoveredValue99 = (int)(recoveredValue96);
                     int recoveredValue100 = (int)(recoveredValue96);
                     recoveredValue66 = recoveredValue99;
                     recoveredValue67 = recoveredValue100;
                     continue looprecoveredValue68;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprgzba recoveredValue102 = new com.spire.presentation.packages.sprgzba();
            ((com.spire.presentation.packages.sprjmba)(this)).spr_u203C_ = recoveredValue102;
            com.spire.presentation.packages.sprgzba recoveredValue103 = ((com.spire.presentation.packages.sprjmba)(this)).spr_u203C_;
            ((com.spire.presentation.packages.sprgzba)(recoveredValue103)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            java.lang.String recoveredValue104 = com.spire.presentation.packages.sprrzba.spr_u2031_;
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
                     com.spire.presentation.packages.sprhfr recoveredValue118 = ((com.spire.presentation.packages.sprjmba)(this)).spr_u2031_;
                     if (recoveredValue118 == null) {
                        java.lang.String recoveredValue119 = com.spire.presentation.packages.sprooba.spr_u2031_;
                        java.lang.String recoveredValue120 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue121 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue119), (java.lang.String)(recoveredValue120));
                        if (recoveredValue121 == null) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprooba recoveredValue123 = new com.spire.presentation.packages.sprooba();
                           ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue123;
                           com.spire.presentation.packages.sprooba recoveredValue124 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                           ((com.spire.presentation.packages.sprooba)(recoveredValue124)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                           return;
                        }
                     } else {
                        java.lang.String recoveredValue125 = "0R:O3I3_-\u000b+h3I?^%";
                        java.lang.String recoveredValue126 = com.spire.presentation.packages.sprkxb.spr_u2156__u201C_((java.lang.String)(recoveredValue125));
                        java.lang.Object[] recoveredValue127 = new java.lang.Object[1];
                        java.lang.String recoveredValue128 = "pqR}";
                        java.lang.String recoveredValue129 = com.spire.presentation.packages.sprljg.spr_u2156__u201C_((java.lang.String)(recoveredValue128));
                        ((java.lang.Object[])(recoveredValue127))[0] = recoveredValue129;
                        java.lang.String recoveredValue130 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue126), (java.lang.Object[])(recoveredValue127));
                        java.lang.String recoveredValue131 = recoveredValue130;
                        com.spire.presentation.packages.sprhfr recoveredValue132 = ((com.spire.presentation.packages.sprjmba)(this)).spr_u2031_;
                        com.spire.presentation.packages.sprwvn recoveredValue133 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                        com.spire.presentation.packages.sprebca.spr_u21A1__u3027_((com.spire.presentation.packages.sprhfr)(recoveredValue132), (java.lang.String)(recoveredValue131), (com.spire.presentation.packages.spreoba)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue133));
                        java.lang.String recoveredValue134 = com.spire.presentation.packages.sprooba.spr_u2031_;
                        java.lang.String recoveredValue135 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue136 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue134), (java.lang.String)(recoveredValue135));
                        if (recoveredValue136 == null) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprooba recoveredValue138 = new com.spire.presentation.packages.sprooba();
                           ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue138;
                           com.spire.presentation.packages.sprooba recoveredValue139 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                           ((com.spire.presentation.packages.sprooba)(recoveredValue139)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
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
               com.spire.presentation.packages.sprrzba recoveredValue151 = new com.spire.presentation.packages.sprrzba();
               ((com.spire.presentation.packages.sprjmba)(this)).spr_u201D_ = recoveredValue151;
               com.spire.presentation.packages.sprrzba recoveredValue152 = ((com.spire.presentation.packages.sprjmba)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprrzba)(recoveredValue152)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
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
                     com.spire.presentation.packages.sprhfr recoveredValue164 = ((com.spire.presentation.packages.sprjmba)(this)).spr_u2031_;
                     if (recoveredValue164 == null) {
                        java.lang.String recoveredValue165 = com.spire.presentation.packages.sprooba.spr_u2031_;
                        java.lang.String recoveredValue166 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue167 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue165), (java.lang.String)(recoveredValue166));
                        if (recoveredValue167 == null) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprooba recoveredValue169 = new com.spire.presentation.packages.sprooba();
                           ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue169;
                           com.spire.presentation.packages.sprooba recoveredValue170 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                           ((com.spire.presentation.packages.sprooba)(recoveredValue170)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                           return;
                        }
                     } else {
                        java.lang.String recoveredValue171 = "0R:O3I3_-\u000b+h3I?^%";
                        java.lang.String recoveredValue172 = com.spire.presentation.packages.sprkxb.spr_u2156__u201C_((java.lang.String)(recoveredValue171));
                        java.lang.Object[] recoveredValue173 = new java.lang.Object[1];
                        java.lang.String recoveredValue174 = "pqR}";
                        java.lang.String recoveredValue175 = com.spire.presentation.packages.sprljg.spr_u2156__u201C_((java.lang.String)(recoveredValue174));
                        ((java.lang.Object[])(recoveredValue173))[0] = recoveredValue175;
                        java.lang.String recoveredValue176 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue172), (java.lang.Object[])(recoveredValue173));
                        java.lang.String recoveredValue177 = recoveredValue176;
                        com.spire.presentation.packages.sprhfr recoveredValue178 = ((com.spire.presentation.packages.sprjmba)(this)).spr_u2031_;
                        com.spire.presentation.packages.sprwvn recoveredValue179 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                        com.spire.presentation.packages.sprebca.spr_u21A1__u3027_((com.spire.presentation.packages.sprhfr)(recoveredValue178), (java.lang.String)(recoveredValue177), (com.spire.presentation.packages.spreoba)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue179));
                        java.lang.String recoveredValue180 = com.spire.presentation.packages.sprooba.spr_u2031_;
                        java.lang.String recoveredValue181 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue182 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue180), (java.lang.String)(recoveredValue181));
                        if (recoveredValue182 == null) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprooba recoveredValue184 = new com.spire.presentation.packages.sprooba();
                           ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue184;
                           com.spire.presentation.packages.sprooba recoveredValue185 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                           ((com.spire.presentation.packages.sprooba)(recoveredValue185)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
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
      } else {
         com.spire.presentation.packages.sprzfca recoveredValue197 = new com.spire.presentation.packages.sprzfca();
         ((com.spire.presentation.packages.sprjmba)(this)).spr_u2026_ = recoveredValue197;
         com.spire.presentation.packages.sprzfca recoveredValue198 = ((com.spire.presentation.packages.sprjmba)(this)).spr_u2026_;
         ((com.spire.presentation.packages.sprzfca)(recoveredValue198)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
         java.lang.String recoveredValue199 = "extLst";
         java.lang.String recoveredValue200 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue201 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue199), (java.lang.String)(recoveredValue200));
         ((com.spire.presentation.packages.sprjmba)(this)).spr_u2031_ = recoveredValue201;
         java.lang.String recoveredValue202 = com.spire.presentation.packages.sprgzba.spr_u2031_;
         java.lang.String recoveredValue203 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue204 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue202), (java.lang.String)(recoveredValue203));
         if (recoveredValue204 == null) {
            java.lang.String recoveredValue205 = com.spire.presentation.packages.sprrzba.spr_u2031_;
            java.lang.String recoveredValue206 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
            com.spire.presentation.packages.sprhfr recoveredValue207 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue205), (java.lang.String)(recoveredValue206));
            if (recoveredValue207 == null) {
               com.spire.presentation.packages.sprwvn recoveredValue208 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprwvn)(recoveredValue208)).clear();
               java.lang.String recoveredValue209 = com.spire.presentation.packages.sprbwba.spr_u2031_;
               java.lang.String recoveredValue210 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
               com.spire.presentation.packages.sprhfr[] recoveredValue211 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue209), (java.lang.String)(recoveredValue210));
               com.spire.presentation.packages.sprhfr[] recoveredValue212 = recoveredValue211;
               int recoveredValue213 = recoveredValue211.length;
               int recoveredValue214 = recoveredValue213;
               int recoveredValue215 = 0;
               int recoveredValue216 = (int)(recoveredValue215);
               int recoveredValue217 = (int)(0);
               looprecoveredValue218: while (true) {
                  if (recoveredValue217 >= recoveredValue214) {
                     com.spire.presentation.packages.sprhfr recoveredValue219 = ((com.spire.presentation.packages.sprjmba)(this)).spr_u2031_;
                     if (recoveredValue219 == null) {
                        java.lang.String recoveredValue220 = com.spire.presentation.packages.sprooba.spr_u2031_;
                        java.lang.String recoveredValue221 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue222 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue220), (java.lang.String)(recoveredValue221));
                        if (recoveredValue222 == null) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprooba recoveredValue224 = new com.spire.presentation.packages.sprooba();
                           ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue224;
                           com.spire.presentation.packages.sprooba recoveredValue225 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                           ((com.spire.presentation.packages.sprooba)(recoveredValue225)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                           return;
                        }
                     } else {
                        java.lang.String recoveredValue226 = "0R:O3I3_-\u000b+h3I?^%";
                        java.lang.String recoveredValue227 = com.spire.presentation.packages.sprkxb.spr_u2156__u201C_((java.lang.String)(recoveredValue226));
                        java.lang.Object[] recoveredValue228 = new java.lang.Object[1];
                        java.lang.String recoveredValue229 = "pqR}";
                        java.lang.String recoveredValue230 = com.spire.presentation.packages.sprljg.spr_u2156__u201C_((java.lang.String)(recoveredValue229));
                        ((java.lang.Object[])(recoveredValue228))[0] = recoveredValue230;
                        java.lang.String recoveredValue231 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue227), (java.lang.Object[])(recoveredValue228));
                        java.lang.String recoveredValue232 = recoveredValue231;
                        com.spire.presentation.packages.sprhfr recoveredValue233 = ((com.spire.presentation.packages.sprjmba)(this)).spr_u2031_;
                        com.spire.presentation.packages.sprwvn recoveredValue234 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                        com.spire.presentation.packages.sprebca.spr_u21A1__u3027_((com.spire.presentation.packages.sprhfr)(recoveredValue233), (java.lang.String)(recoveredValue232), (com.spire.presentation.packages.spreoba)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue234));
                        java.lang.String recoveredValue235 = com.spire.presentation.packages.sprooba.spr_u2031_;
                        java.lang.String recoveredValue236 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue237 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue235), (java.lang.String)(recoveredValue236));
                        if (recoveredValue237 == null) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprooba recoveredValue239 = new com.spire.presentation.packages.sprooba();
                           ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue239;
                           com.spire.presentation.packages.sprooba recoveredValue240 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                           ((com.spire.presentation.packages.sprooba)(recoveredValue240)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprhfr recoveredValue241 = recoveredValue212[recoveredValue216];
                     com.spire.presentation.packages.sprhfr recoveredValue242 = recoveredValue241;
                     com.spire.presentation.packages.sprbwba recoveredValue244 = new com.spire.presentation.packages.sprbwba();
                     com.spire.presentation.packages.sprbwba recoveredValue245 = recoveredValue244;
                     ((com.spire.presentation.packages.sprbwba)(recoveredValue245)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue242));
                     ((com.spire.presentation.packages.sprjtba)(recoveredValue244)).spr_u203C_ = this;
                     int recoveredValue246 = recoveredValue216 + (1);
                     com.spire.presentation.packages.sprwvn recoveredValue247 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                     int recoveredValue248 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue247), (java.lang.Object)(recoveredValue245));
                     int recoveredValue249 = (int)(recoveredValue246);
                     int recoveredValue250 = (int)(recoveredValue246);
                     recoveredValue216 = recoveredValue249;
                     recoveredValue217 = recoveredValue250;
                     continue looprecoveredValue218;
                  }
               }
            } else {
               com.spire.presentation.packages.sprrzba recoveredValue252 = new com.spire.presentation.packages.sprrzba();
               ((com.spire.presentation.packages.sprjmba)(this)).spr_u201D_ = recoveredValue252;
               com.spire.presentation.packages.sprrzba recoveredValue253 = ((com.spire.presentation.packages.sprjmba)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprrzba)(recoveredValue253)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
               com.spire.presentation.packages.sprwvn recoveredValue254 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprwvn)(recoveredValue254)).clear();
               java.lang.String recoveredValue255 = com.spire.presentation.packages.sprbwba.spr_u2031_;
               java.lang.String recoveredValue256 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
               com.spire.presentation.packages.sprhfr[] recoveredValue257 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue255), (java.lang.String)(recoveredValue256));
               com.spire.presentation.packages.sprhfr[] recoveredValue258 = recoveredValue257;
               int recoveredValue259 = recoveredValue257.length;
               int recoveredValue260 = recoveredValue259;
               int recoveredValue261 = 0;
               int recoveredValue262 = (int)(recoveredValue261);
               int recoveredValue263 = (int)(0);
               looprecoveredValue264: while (true) {
                  if (recoveredValue263 >= recoveredValue260) {
                     com.spire.presentation.packages.sprhfr recoveredValue265 = ((com.spire.presentation.packages.sprjmba)(this)).spr_u2031_;
                     if (recoveredValue265 == null) {
                        java.lang.String recoveredValue266 = com.spire.presentation.packages.sprooba.spr_u2031_;
                        java.lang.String recoveredValue267 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue268 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue266), (java.lang.String)(recoveredValue267));
                        if (recoveredValue268 == null) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprooba recoveredValue270 = new com.spire.presentation.packages.sprooba();
                           ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue270;
                           com.spire.presentation.packages.sprooba recoveredValue271 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                           ((com.spire.presentation.packages.sprooba)(recoveredValue271)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                           return;
                        }
                     } else {
                        java.lang.String recoveredValue272 = "0R:O3I3_-\u000b+h3I?^%";
                        java.lang.String recoveredValue273 = com.spire.presentation.packages.sprkxb.spr_u2156__u201C_((java.lang.String)(recoveredValue272));
                        java.lang.Object[] recoveredValue274 = new java.lang.Object[1];
                        java.lang.String recoveredValue275 = "pqR}";
                        java.lang.String recoveredValue276 = com.spire.presentation.packages.sprljg.spr_u2156__u201C_((java.lang.String)(recoveredValue275));
                        ((java.lang.Object[])(recoveredValue274))[0] = recoveredValue276;
                        java.lang.String recoveredValue277 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue273), (java.lang.Object[])(recoveredValue274));
                        java.lang.String recoveredValue278 = recoveredValue277;
                        com.spire.presentation.packages.sprhfr recoveredValue279 = ((com.spire.presentation.packages.sprjmba)(this)).spr_u2031_;
                        com.spire.presentation.packages.sprwvn recoveredValue280 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                        com.spire.presentation.packages.sprebca.spr_u21A1__u3027_((com.spire.presentation.packages.sprhfr)(recoveredValue279), (java.lang.String)(recoveredValue278), (com.spire.presentation.packages.spreoba)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue280));
                        java.lang.String recoveredValue281 = com.spire.presentation.packages.sprooba.spr_u2031_;
                        java.lang.String recoveredValue282 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue283 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue281), (java.lang.String)(recoveredValue282));
                        if (recoveredValue283 == null) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprooba recoveredValue285 = new com.spire.presentation.packages.sprooba();
                           ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue285;
                           com.spire.presentation.packages.sprooba recoveredValue286 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                           ((com.spire.presentation.packages.sprooba)(recoveredValue286)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprhfr recoveredValue287 = recoveredValue258[recoveredValue262];
                     com.spire.presentation.packages.sprhfr recoveredValue288 = recoveredValue287;
                     com.spire.presentation.packages.sprbwba recoveredValue290 = new com.spire.presentation.packages.sprbwba();
                     com.spire.presentation.packages.sprbwba recoveredValue291 = recoveredValue290;
                     ((com.spire.presentation.packages.sprbwba)(recoveredValue291)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue288));
                     ((com.spire.presentation.packages.sprjtba)(recoveredValue290)).spr_u203C_ = this;
                     int recoveredValue292 = recoveredValue262 + (1);
                     com.spire.presentation.packages.sprwvn recoveredValue293 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                     int recoveredValue294 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue293), (java.lang.Object)(recoveredValue291));
                     int recoveredValue295 = (int)(recoveredValue292);
                     int recoveredValue296 = (int)(recoveredValue292);
                     recoveredValue262 = recoveredValue295;
                     recoveredValue263 = recoveredValue296;
                     continue looprecoveredValue264;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprgzba recoveredValue298 = new com.spire.presentation.packages.sprgzba();
            ((com.spire.presentation.packages.sprjmba)(this)).spr_u203C_ = recoveredValue298;
            com.spire.presentation.packages.sprgzba recoveredValue299 = ((com.spire.presentation.packages.sprjmba)(this)).spr_u203C_;
            ((com.spire.presentation.packages.sprgzba)(recoveredValue299)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            java.lang.String recoveredValue300 = com.spire.presentation.packages.sprrzba.spr_u2031_;
            java.lang.String recoveredValue301 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
            com.spire.presentation.packages.sprhfr recoveredValue302 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue300), (java.lang.String)(recoveredValue301));
            if (recoveredValue302 == null) {
               com.spire.presentation.packages.sprwvn recoveredValue303 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprwvn)(recoveredValue303)).clear();
               java.lang.String recoveredValue304 = com.spire.presentation.packages.sprbwba.spr_u2031_;
               java.lang.String recoveredValue305 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
               com.spire.presentation.packages.sprhfr[] recoveredValue306 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue304), (java.lang.String)(recoveredValue305));
               com.spire.presentation.packages.sprhfr[] recoveredValue307 = recoveredValue306;
               int recoveredValue308 = recoveredValue306.length;
               int recoveredValue309 = recoveredValue308;
               int recoveredValue310 = 0;
               int recoveredValue311 = (int)(recoveredValue310);
               int recoveredValue312 = (int)(0);
               looprecoveredValue313: while (true) {
                  if (recoveredValue312 >= recoveredValue309) {
                     com.spire.presentation.packages.sprhfr recoveredValue314 = ((com.spire.presentation.packages.sprjmba)(this)).spr_u2031_;
                     if (recoveredValue314 == null) {
                        java.lang.String recoveredValue315 = com.spire.presentation.packages.sprooba.spr_u2031_;
                        java.lang.String recoveredValue316 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue317 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue315), (java.lang.String)(recoveredValue316));
                        if (recoveredValue317 == null) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprooba recoveredValue319 = new com.spire.presentation.packages.sprooba();
                           ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue319;
                           com.spire.presentation.packages.sprooba recoveredValue320 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                           ((com.spire.presentation.packages.sprooba)(recoveredValue320)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                           return;
                        }
                     } else {
                        java.lang.String recoveredValue321 = "0R:O3I3_-\u000b+h3I?^%";
                        java.lang.String recoveredValue322 = com.spire.presentation.packages.sprkxb.spr_u2156__u201C_((java.lang.String)(recoveredValue321));
                        java.lang.Object[] recoveredValue323 = new java.lang.Object[1];
                        java.lang.String recoveredValue324 = "pqR}";
                        java.lang.String recoveredValue325 = com.spire.presentation.packages.sprljg.spr_u2156__u201C_((java.lang.String)(recoveredValue324));
                        ((java.lang.Object[])(recoveredValue323))[0] = recoveredValue325;
                        java.lang.String recoveredValue326 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue322), (java.lang.Object[])(recoveredValue323));
                        java.lang.String recoveredValue327 = recoveredValue326;
                        com.spire.presentation.packages.sprhfr recoveredValue328 = ((com.spire.presentation.packages.sprjmba)(this)).spr_u2031_;
                        com.spire.presentation.packages.sprwvn recoveredValue329 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                        com.spire.presentation.packages.sprebca.spr_u21A1__u3027_((com.spire.presentation.packages.sprhfr)(recoveredValue328), (java.lang.String)(recoveredValue327), (com.spire.presentation.packages.spreoba)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue329));
                        java.lang.String recoveredValue330 = com.spire.presentation.packages.sprooba.spr_u2031_;
                        java.lang.String recoveredValue331 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue332 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue330), (java.lang.String)(recoveredValue331));
                        if (recoveredValue332 == null) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprooba recoveredValue334 = new com.spire.presentation.packages.sprooba();
                           ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue334;
                           com.spire.presentation.packages.sprooba recoveredValue335 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                           ((com.spire.presentation.packages.sprooba)(recoveredValue335)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprhfr recoveredValue336 = recoveredValue307[recoveredValue311];
                     com.spire.presentation.packages.sprhfr recoveredValue337 = recoveredValue336;
                     com.spire.presentation.packages.sprbwba recoveredValue339 = new com.spire.presentation.packages.sprbwba();
                     com.spire.presentation.packages.sprbwba recoveredValue340 = recoveredValue339;
                     ((com.spire.presentation.packages.sprbwba)(recoveredValue340)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue337));
                     ((com.spire.presentation.packages.sprjtba)(recoveredValue339)).spr_u203C_ = this;
                     int recoveredValue341 = recoveredValue311 + (1);
                     com.spire.presentation.packages.sprwvn recoveredValue342 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                     int recoveredValue343 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue342), (java.lang.Object)(recoveredValue340));
                     int recoveredValue344 = (int)(recoveredValue341);
                     int recoveredValue345 = (int)(recoveredValue341);
                     recoveredValue311 = recoveredValue344;
                     recoveredValue312 = recoveredValue345;
                     continue looprecoveredValue313;
                  }
               }
            } else {
               com.spire.presentation.packages.sprrzba recoveredValue347 = new com.spire.presentation.packages.sprrzba();
               ((com.spire.presentation.packages.sprjmba)(this)).spr_u201D_ = recoveredValue347;
               com.spire.presentation.packages.sprrzba recoveredValue348 = ((com.spire.presentation.packages.sprjmba)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprrzba)(recoveredValue348)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
               com.spire.presentation.packages.sprwvn recoveredValue349 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprwvn)(recoveredValue349)).clear();
               java.lang.String recoveredValue350 = com.spire.presentation.packages.sprbwba.spr_u2031_;
               java.lang.String recoveredValue351 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
               com.spire.presentation.packages.sprhfr[] recoveredValue352 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue350), (java.lang.String)(recoveredValue351));
               com.spire.presentation.packages.sprhfr[] recoveredValue353 = recoveredValue352;
               int recoveredValue354 = recoveredValue352.length;
               int recoveredValue355 = recoveredValue354;
               int recoveredValue356 = 0;
               int recoveredValue357 = (int)(recoveredValue356);
               int recoveredValue358 = (int)(0);
               looprecoveredValue359: while (true) {
                  if (recoveredValue358 >= recoveredValue355) {
                     com.spire.presentation.packages.sprhfr recoveredValue360 = ((com.spire.presentation.packages.sprjmba)(this)).spr_u2031_;
                     if (recoveredValue360 == null) {
                        java.lang.String recoveredValue361 = com.spire.presentation.packages.sprooba.spr_u2031_;
                        java.lang.String recoveredValue362 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue363 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue361), (java.lang.String)(recoveredValue362));
                        if (recoveredValue363 == null) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprooba recoveredValue365 = new com.spire.presentation.packages.sprooba();
                           ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue365;
                           com.spire.presentation.packages.sprooba recoveredValue366 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                           ((com.spire.presentation.packages.sprooba)(recoveredValue366)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                           return;
                        }
                     } else {
                        java.lang.String recoveredValue367 = "0R:O3I3_-\u000b+h3I?^%";
                        java.lang.String recoveredValue368 = com.spire.presentation.packages.sprkxb.spr_u2156__u201C_((java.lang.String)(recoveredValue367));
                        java.lang.Object[] recoveredValue369 = new java.lang.Object[1];
                        java.lang.String recoveredValue370 = "pqR}";
                        java.lang.String recoveredValue371 = com.spire.presentation.packages.sprljg.spr_u2156__u201C_((java.lang.String)(recoveredValue370));
                        ((java.lang.Object[])(recoveredValue369))[0] = recoveredValue371;
                        java.lang.String recoveredValue372 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue368), (java.lang.Object[])(recoveredValue369));
                        java.lang.String recoveredValue373 = recoveredValue372;
                        com.spire.presentation.packages.sprhfr recoveredValue374 = ((com.spire.presentation.packages.sprjmba)(this)).spr_u2031_;
                        com.spire.presentation.packages.sprwvn recoveredValue375 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                        com.spire.presentation.packages.sprebca.spr_u21A1__u3027_((com.spire.presentation.packages.sprhfr)(recoveredValue374), (java.lang.String)(recoveredValue373), (com.spire.presentation.packages.spreoba)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue375));
                        java.lang.String recoveredValue376 = com.spire.presentation.packages.sprooba.spr_u2031_;
                        java.lang.String recoveredValue377 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue378 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue376), (java.lang.String)(recoveredValue377));
                        if (recoveredValue378 == null) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprooba recoveredValue380 = new com.spire.presentation.packages.sprooba();
                           ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue380;
                           com.spire.presentation.packages.sprooba recoveredValue381 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                           ((com.spire.presentation.packages.sprooba)(recoveredValue381)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprhfr recoveredValue382 = recoveredValue353[recoveredValue357];
                     com.spire.presentation.packages.sprhfr recoveredValue383 = recoveredValue382;
                     com.spire.presentation.packages.sprbwba recoveredValue385 = new com.spire.presentation.packages.sprbwba();
                     com.spire.presentation.packages.sprbwba recoveredValue386 = recoveredValue385;
                     ((com.spire.presentation.packages.sprbwba)(recoveredValue386)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue383));
                     ((com.spire.presentation.packages.sprjtba)(recoveredValue385)).spr_u203C_ = this;
                     int recoveredValue387 = recoveredValue357 + (1);
                     com.spire.presentation.packages.sprwvn recoveredValue388 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                     int recoveredValue389 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue388), (java.lang.Object)(recoveredValue386));
                     int recoveredValue390 = (int)(recoveredValue387);
                     int recoveredValue391 = (int)(recoveredValue387);
                     recoveredValue357 = recoveredValue390;
                     recoveredValue358 = recoveredValue391;
                     continue looprecoveredValue359;
                  }
               }
            }
         }
      }
   }
}
