package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.charts.ChartType;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprupba extends spreoba {
   public static final String spr_u2026_ = "doughnutChart";
   public sprhfr spr_u203C_;
   public sproeca spr_u201D_;
   public sprsgca spr_u2031_;

   @Override
   public void spr_u2510__u00B6_/* $VF was: spr┐¶ */(boolean i) {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = new sprooba();
      }

      this.spr_u2020_.spr_u201D_ = (boolean)i;
   }

   @Override
   public void spr_u2120__u3020_/* $VF was: spr℠〠 */(int i) {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new sprsgca();
      }

      this.spr_u2031_.spr_u201D_ = i;
   }

   @Override
   public ChartType spr_u2583_/* $VF was: spr▃ */() {
      return super.spr_u201D_.size() > 0 && ((spryoba)super.spr_u201D_.get(0)).spr_u203C_ != null ? ChartType.DOUGHNUT_EXPLODED : ChartType.DOUGHNUT;
   }

   @Override
   public void spr_u253D__u3020_/* $VF was: spr┽〠 */(ChartType charttype, sprgpba sprgpba) {
      if (charttype == ChartType.DOUGHNUT_EXPLODED) {
         Iterator iterator = super.spr_u201D_.iterator();

         while (iterator.hasNext()) {
            spryoba a;
            if ((a = (spryoba)iterator.next()).spr_u203C_ == null) {
               a.spr_u203C_ = new sprxdca();
               a.spr_u203C_.spr_u2031_ = 25;
            }
         }
      }

      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new sprsgca();
         this.spr_u2031_.spr_u201D_ = 0;
      }

      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new sproeca();
         this.spr_u201D_.spr_u2031_ = 50;
      }

      this.spr_u2020_ = new sprooba();
      this.spr_u2020_.spr_u201D_ = true;
   }

   @Override
   public int spr_u2585__u3020_/* $VF was: spr▅〠 */() {
      return this.spr_u2031_ == null ? 0 : this.spr_u2031_.spr_u201D_;
   }

   @Override
   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("doughnutChart", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());

      sprupba sprupba;
      label40: {
         try {
            super.spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr);
         } catch (sprftaa sprftaa) {
            sprupba = this;
            sprftaa.printStackTrace();
            break label40;
         }

         sprupba = this;
      }

      if (sprupba.spr_u2020_ != null) {
         this.spr_u2020_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      Iterator a;
      for (Iterator iterator1 = a = super.spr_u201D_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((spryoba)a.next()).spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u203C_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u203C_);
      }
   }

   @Override
   public void spr_u2527__u2539_(com.spire.presentation.packages.sprhfr arg0) throws com.spire.presentation.DocumentEditException, java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
      java.lang.String recoveredValue0 = "extLst";
      super.spr_u2527__u2539_((com.spire.presentation.packages.sprhfr)(arg0));
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue2 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      ((com.spire.presentation.packages.sprupba)(this)).spr_u203C_ = recoveredValue2;
      java.lang.String recoveredValue3 = com.spire.presentation.packages.sprsgca.spr_u2031_;
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue5 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue3), (java.lang.String)(recoveredValue4));
      if (recoveredValue5 == null) {
         java.lang.String recoveredValue6 = com.spire.presentation.packages.sproeca.spr_u201D_;
         java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue8 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue7));
         if (recoveredValue8 == null) {
            com.spire.presentation.packages.sprwvn recoveredValue9 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
            ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).clear();
            java.lang.String recoveredValue10 = com.spire.presentation.packages.spryoba.spr_u2026_;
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
                  java.lang.String recoveredValue20 = com.spire.presentation.packages.sprooba.spr_u2031_;
                  java.lang.String recoveredValue21 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                  com.spire.presentation.packages.sprhfr recoveredValue22 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue20), (java.lang.String)(recoveredValue21));
                  if (recoveredValue22 == null) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprooba recoveredValue24 = new com.spire.presentation.packages.sprooba();
                     ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue24;
                     com.spire.presentation.packages.sprooba recoveredValue25 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                     ((com.spire.presentation.packages.sprooba)(recoveredValue25)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                     return;
                  }
               } else {
                  com.spire.presentation.packages.sprhfr recoveredValue26 = recoveredValue13[recoveredValue17];
                  com.spire.presentation.packages.sprhfr recoveredValue27 = recoveredValue26;
                  com.spire.presentation.packages.spryoba recoveredValue29 = new com.spire.presentation.packages.spryoba();
                  com.spire.presentation.packages.spryoba recoveredValue30 = recoveredValue29;
                  ((com.spire.presentation.packages.spryoba)(recoveredValue30)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue27));
                  ((com.spire.presentation.packages.sprjtba)(recoveredValue29)).spr_u203C_ = this;
                  int recoveredValue31 = recoveredValue17 + (1);
                  com.spire.presentation.packages.sprwvn recoveredValue32 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                  int recoveredValue33 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue32), (java.lang.Object)(recoveredValue30));
                  int recoveredValue34 = (int)(recoveredValue31);
                  int recoveredValue35 = (int)(recoveredValue31);
                  recoveredValue17 = recoveredValue34;
                  recoveredValue18 = recoveredValue35;
                  continue looprecoveredValue19;
               }
            }
         } else {
            com.spire.presentation.packages.sproeca recoveredValue37 = new com.spire.presentation.packages.sproeca();
            ((com.spire.presentation.packages.sprupba)(this)).spr_u201D_ = recoveredValue37;
            com.spire.presentation.packages.sproeca recoveredValue38 = ((com.spire.presentation.packages.sprupba)(this)).spr_u201D_;
            ((com.spire.presentation.packages.sproeca)(recoveredValue38)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            com.spire.presentation.packages.sprwvn recoveredValue39 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
            ((com.spire.presentation.packages.sprwvn)(recoveredValue39)).clear();
            java.lang.String recoveredValue40 = com.spire.presentation.packages.spryoba.spr_u2026_;
            java.lang.String recoveredValue41 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
            com.spire.presentation.packages.sprhfr[] recoveredValue42 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue40), (java.lang.String)(recoveredValue41));
            com.spire.presentation.packages.sprhfr[] recoveredValue43 = recoveredValue42;
            int recoveredValue44 = recoveredValue42.length;
            int recoveredValue45 = recoveredValue44;
            int recoveredValue46 = 0;
            int recoveredValue47 = (int)(recoveredValue46);
            int recoveredValue48 = (int)(0);
            looprecoveredValue49: while (true) {
               if (recoveredValue48 >= recoveredValue45) {
                  java.lang.String recoveredValue50 = com.spire.presentation.packages.sprooba.spr_u2031_;
                  java.lang.String recoveredValue51 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                  com.spire.presentation.packages.sprhfr recoveredValue52 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue50), (java.lang.String)(recoveredValue51));
                  if (recoveredValue52 == null) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprooba recoveredValue54 = new com.spire.presentation.packages.sprooba();
                     ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue54;
                     com.spire.presentation.packages.sprooba recoveredValue55 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                     ((com.spire.presentation.packages.sprooba)(recoveredValue55)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                     return;
                  }
               } else {
                  com.spire.presentation.packages.sprhfr recoveredValue56 = recoveredValue43[recoveredValue47];
                  com.spire.presentation.packages.sprhfr recoveredValue57 = recoveredValue56;
                  com.spire.presentation.packages.spryoba recoveredValue59 = new com.spire.presentation.packages.spryoba();
                  com.spire.presentation.packages.spryoba recoveredValue60 = recoveredValue59;
                  ((com.spire.presentation.packages.spryoba)(recoveredValue60)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue57));
                  ((com.spire.presentation.packages.sprjtba)(recoveredValue59)).spr_u203C_ = this;
                  int recoveredValue61 = recoveredValue47 + (1);
                  com.spire.presentation.packages.sprwvn recoveredValue62 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                  int recoveredValue63 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue62), (java.lang.Object)(recoveredValue60));
                  int recoveredValue64 = (int)(recoveredValue61);
                  int recoveredValue65 = (int)(recoveredValue61);
                  recoveredValue47 = recoveredValue64;
                  recoveredValue48 = recoveredValue65;
                  continue looprecoveredValue49;
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprsgca recoveredValue67 = new com.spire.presentation.packages.sprsgca();
         ((com.spire.presentation.packages.sprupba)(this)).spr_u2031_ = recoveredValue67;
         com.spire.presentation.packages.sprsgca recoveredValue68 = ((com.spire.presentation.packages.sprupba)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprsgca)(recoveredValue68)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
         java.lang.String recoveredValue69 = com.spire.presentation.packages.sproeca.spr_u201D_;
         java.lang.String recoveredValue70 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue71 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue69), (java.lang.String)(recoveredValue70));
         if (recoveredValue71 == null) {
            com.spire.presentation.packages.sprwvn recoveredValue72 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
            ((com.spire.presentation.packages.sprwvn)(recoveredValue72)).clear();
            java.lang.String recoveredValue73 = com.spire.presentation.packages.spryoba.spr_u2026_;
            java.lang.String recoveredValue74 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
            com.spire.presentation.packages.sprhfr[] recoveredValue75 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue73), (java.lang.String)(recoveredValue74));
            com.spire.presentation.packages.sprhfr[] recoveredValue76 = recoveredValue75;
            int recoveredValue77 = recoveredValue75.length;
            int recoveredValue78 = recoveredValue77;
            int recoveredValue79 = 0;
            int recoveredValue80 = (int)(recoveredValue79);
            int recoveredValue81 = (int)(0);
            looprecoveredValue82: while (true) {
               if (recoveredValue81 >= recoveredValue78) {
                  java.lang.String recoveredValue83 = com.spire.presentation.packages.sprooba.spr_u2031_;
                  java.lang.String recoveredValue84 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                  com.spire.presentation.packages.sprhfr recoveredValue85 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue83), (java.lang.String)(recoveredValue84));
                  if (recoveredValue85 == null) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprooba recoveredValue87 = new com.spire.presentation.packages.sprooba();
                     ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue87;
                     com.spire.presentation.packages.sprooba recoveredValue88 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                     ((com.spire.presentation.packages.sprooba)(recoveredValue88)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                     return;
                  }
               } else {
                  com.spire.presentation.packages.sprhfr recoveredValue89 = recoveredValue76[recoveredValue80];
                  com.spire.presentation.packages.sprhfr recoveredValue90 = recoveredValue89;
                  com.spire.presentation.packages.spryoba recoveredValue92 = new com.spire.presentation.packages.spryoba();
                  com.spire.presentation.packages.spryoba recoveredValue93 = recoveredValue92;
                  ((com.spire.presentation.packages.spryoba)(recoveredValue93)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue90));
                  ((com.spire.presentation.packages.sprjtba)(recoveredValue92)).spr_u203C_ = this;
                  int recoveredValue94 = recoveredValue80 + (1);
                  com.spire.presentation.packages.sprwvn recoveredValue95 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                  int recoveredValue96 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue95), (java.lang.Object)(recoveredValue93));
                  int recoveredValue97 = (int)(recoveredValue94);
                  int recoveredValue98 = (int)(recoveredValue94);
                  recoveredValue80 = recoveredValue97;
                  recoveredValue81 = recoveredValue98;
                  continue looprecoveredValue82;
               }
            }
         } else {
            com.spire.presentation.packages.sproeca recoveredValue100 = new com.spire.presentation.packages.sproeca();
            ((com.spire.presentation.packages.sprupba)(this)).spr_u201D_ = recoveredValue100;
            com.spire.presentation.packages.sproeca recoveredValue101 = ((com.spire.presentation.packages.sprupba)(this)).spr_u201D_;
            ((com.spire.presentation.packages.sproeca)(recoveredValue101)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            com.spire.presentation.packages.sprwvn recoveredValue102 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
            ((com.spire.presentation.packages.sprwvn)(recoveredValue102)).clear();
            java.lang.String recoveredValue103 = com.spire.presentation.packages.spryoba.spr_u2026_;
            java.lang.String recoveredValue104 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
            com.spire.presentation.packages.sprhfr[] recoveredValue105 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue103), (java.lang.String)(recoveredValue104));
            com.spire.presentation.packages.sprhfr[] recoveredValue106 = recoveredValue105;
            int recoveredValue107 = recoveredValue105.length;
            int recoveredValue108 = recoveredValue107;
            int recoveredValue109 = 0;
            int recoveredValue110 = (int)(recoveredValue109);
            int recoveredValue111 = (int)(0);
            looprecoveredValue112: while (true) {
               if (recoveredValue111 >= recoveredValue108) {
                  java.lang.String recoveredValue113 = com.spire.presentation.packages.sprooba.spr_u2031_;
                  java.lang.String recoveredValue114 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                  com.spire.presentation.packages.sprhfr recoveredValue115 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue113), (java.lang.String)(recoveredValue114));
                  if (recoveredValue115 == null) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprooba recoveredValue117 = new com.spire.presentation.packages.sprooba();
                     ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue117;
                     com.spire.presentation.packages.sprooba recoveredValue118 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                     ((com.spire.presentation.packages.sprooba)(recoveredValue118)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                     return;
                  }
               } else {
                  com.spire.presentation.packages.sprhfr recoveredValue119 = recoveredValue106[recoveredValue110];
                  com.spire.presentation.packages.sprhfr recoveredValue120 = recoveredValue119;
                  com.spire.presentation.packages.spryoba recoveredValue122 = new com.spire.presentation.packages.spryoba();
                  com.spire.presentation.packages.spryoba recoveredValue123 = recoveredValue122;
                  ((com.spire.presentation.packages.spryoba)(recoveredValue123)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue120));
                  ((com.spire.presentation.packages.sprjtba)(recoveredValue122)).spr_u203C_ = this;
                  int recoveredValue124 = recoveredValue110 + (1);
                  com.spire.presentation.packages.sprwvn recoveredValue125 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                  int recoveredValue126 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue125), (java.lang.Object)(recoveredValue123));
                  int recoveredValue127 = (int)(recoveredValue124);
                  int recoveredValue128 = (int)(recoveredValue124);
                  recoveredValue110 = recoveredValue127;
                  recoveredValue111 = recoveredValue128;
                  continue looprecoveredValue112;
               }
            }
         }
      }
   }

   @Override
   public sprjtba spr_u203C__u3027_/* $VF was: spr‼〧 */() {
      spryoba spryoba = new spryoba();
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(((spreoba)this).spr_u201D_, spryoba);
      return spryoba;
   }

   @Override
   public boolean spr_u257F__u00B6_/* $VF was: spr╿¶ */() {
      return this.spr_u2020_ == null ? false : this.spr_u2020_.spr_u201D_;
   }
}
