package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.charts.ChartShapeType;
import com.spire.presentation.charts.ChartType;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class spryqba extends spreoba {
   public static sprwvn spr_u00B6_ = new sprwvn();
   public static final String spr_u201C_ = "bar3DChart";
   public sprleca spr_u2018_;
   public sprzxba spr_u2020_;
   public sprkgca spr_u2026_;
   public sprhfr spr_u203C_;
   public sprgzba spr_u201D_;
   public sprkxba spr_u2031_;

   @Override
   public ChartType spr_u2583_/* $VF was: spr▃ */() {
      for (Object object : spr_u00B6_) {
         if (this.spr_u2018_.spr_u203C_ == (spriaca)((Object[])object)[1]
            && this.spr_u2026_.spr_u201D_ == (sprtzba)((Object[])object)[2]
            && this.spr_u2031_.spr_u2031_ == (ChartShapeType)((Object[])object)[3]) {
            return (ChartType)((Object[])object)[0];
         }
      }

      return ChartType.COLUMN_3_D_CLUSTERED;
   }

   @Override
   public void spr_u253D__u3020_/* $VF was: spr┽〠 */(ChartType charttype, sprgpba sprgpba) {
      this.spr_u2018_ = new sprleca();
      this.spr_u2026_ = new sprkgca();
      Iterator iterator = spr_u00B6_.iterator();

      while (iterator.hasNext()) {
         Object a;
         if ((ChartType)((Object[])(a = iterator.next()))[0] == charttype) {
            this.spr_u2018_.spr_u203C_ = (spriaca)((Object[])a)[1];
            this.spr_u2026_.spr_u201D_ = (sprtzba)((Object[])a)[2];
            ChartShapeType chartshapetype = (ChartShapeType)((Object[])a)[3];
            this.spr_u2031_ = new sprkxba(chartshapetype);
            return;
         }
      }
   }

   @Override
   public sprjtba spr_u203C__u3027_/* $VF was: spr‼〧 */() {
      sprldca sprldca = new sprldca();
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(((spreoba)this).spr_u201D_, sprldca);
      return sprldca;
   }

   static {
      sprwvn sprwvn = spr_u00B6_;
      Object[] aobject = new Object[4];
      boolean flag = true;
      aobject[0] = ChartType.COLUMN_3_D_CLUSTERED;
      aobject[1] = spriaca.spr_u2031_;
      aobject[2] = sprtzba.spr_u2031_;
      aobject[3] = ChartShapeType.BOX;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.COLUMN_3_D_STACKED;
      aobject[1] = spriaca.spr_u2031_;
      aobject[2] = sprtzba.spr_u203C_;
      aobject[3] = ChartShapeType.BOX;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.COLUMN_3_D_100_PERCENT_STACKED;
      aobject[1] = spriaca.spr_u2031_;
      aobject[2] = sprtzba.spr_u2026_;
      aobject[3] = ChartShapeType.BOX;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.COLUMN_3_D;
      aobject[1] = spriaca.spr_u2031_;
      aobject[2] = sprtzba.spr_u2020_;
      aobject[3] = ChartShapeType.BOX;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.CYLINDER_CLUSTERED;
      aobject[1] = spriaca.spr_u2031_;
      aobject[2] = sprtzba.spr_u2031_;
      aobject[3] = ChartShapeType.CYLINDER;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.CYLINDER_STACKED;
      aobject[1] = spriaca.spr_u2031_;
      aobject[2] = sprtzba.spr_u203C_;
      aobject[3] = ChartShapeType.CYLINDER;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.CYLINDER_100_PERCENT_STACKED;
      aobject[1] = spriaca.spr_u2031_;
      aobject[2] = sprtzba.spr_u2026_;
      aobject[3] = ChartShapeType.CYLINDER;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.CYLINDER_3_D_CLUSTERED;
      aobject[1] = spriaca.spr_u2031_;
      aobject[2] = sprtzba.spr_u2020_;
      aobject[3] = ChartShapeType.CYLINDER;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.CONE_CLUSTERED;
      aobject[1] = spriaca.spr_u2031_;
      aobject[2] = sprtzba.spr_u2031_;
      aobject[3] = ChartShapeType.CONE;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.CONE_STACKED;
      aobject[1] = spriaca.spr_u2031_;
      aobject[2] = sprtzba.spr_u203C_;
      aobject[3] = ChartShapeType.CONE;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.CONE_100_PERCENT_STACKED;
      aobject[1] = spriaca.spr_u2031_;
      aobject[2] = sprtzba.spr_u2026_;
      aobject[3] = ChartShapeType.CONE;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.CONE_3_D_CLUSTERED;
      aobject[1] = spriaca.spr_u2031_;
      aobject[2] = sprtzba.spr_u2020_;
      aobject[3] = ChartShapeType.CONE;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.PYRAMID_CLUSTERED;
      aobject[1] = spriaca.spr_u2031_;
      aobject[2] = sprtzba.spr_u2031_;
      aobject[3] = ChartShapeType.PYRAMID;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.PYRAMID_STACKED;
      aobject[1] = spriaca.spr_u2031_;
      aobject[2] = sprtzba.spr_u203C_;
      aobject[3] = ChartShapeType.PYRAMID;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.PYRAMID_100_PERCENT_STACKED;
      aobject[1] = spriaca.spr_u2031_;
      aobject[2] = sprtzba.spr_u2026_;
      aobject[3] = ChartShapeType.PYRAMID;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.PYRAMID_3_D_CLUSTERED;
      aobject[1] = spriaca.spr_u2031_;
      aobject[2] = sprtzba.spr_u2020_;
      aobject[3] = ChartShapeType.PYRAMID;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.BAR_3_D_CLUSTERED;
      aobject[1] = spriaca.spr_u201D_;
      aobject[2] = sprtzba.spr_u2031_;
      aobject[3] = ChartShapeType.BOX;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.BAR_3_D_STACKED;
      aobject[1] = spriaca.spr_u201D_;
      aobject[2] = sprtzba.spr_u203C_;
      aobject[3] = ChartShapeType.BOX;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.BAR_3_D_100_PERCENT_STACKED;
      aobject[1] = spriaca.spr_u201D_;
      aobject[2] = sprtzba.spr_u2026_;
      aobject[3] = ChartShapeType.BOX;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.CYLINDER_CLUSTERED_HORIZONTAL;
      aobject[1] = spriaca.spr_u201D_;
      aobject[2] = sprtzba.spr_u2031_;
      aobject[3] = ChartShapeType.CYLINDER;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.CYLINDER_STACKED_HORIZONTAL;
      aobject[1] = spriaca.spr_u201D_;
      aobject[2] = sprtzba.spr_u203C_;
      aobject[3] = ChartShapeType.CYLINDER;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.CYLINDER_PERCENTS_STACKED_HORIZONTAL;
      aobject[1] = spriaca.spr_u201D_;
      aobject[2] = sprtzba.spr_u2026_;
      aobject[3] = ChartShapeType.CYLINDER;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.CONE_CLUSTERED_HORIZONTAL;
      aobject[1] = spriaca.spr_u201D_;
      aobject[2] = sprtzba.spr_u2031_;
      aobject[3] = ChartShapeType.CONE;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.CONE_STACKED_HORIZONTAL;
      aobject[1] = spriaca.spr_u201D_;
      aobject[2] = sprtzba.spr_u203C_;
      aobject[3] = ChartShapeType.CONE;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.PYRAMID_CLUSTERED_HORIZONTAL;
      aobject[1] = spriaca.spr_u201D_;
      aobject[2] = sprtzba.spr_u2031_;
      aobject[3] = ChartShapeType.PYRAMID;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.PYRAMID_STACKED_HORIZONTAL;
      aobject[1] = spriaca.spr_u201D_;
      aobject[2] = sprtzba.spr_u203C_;
      aobject[3] = ChartShapeType.PYRAMID;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
      sprwvn = spr_u00B6_;
      aobject = new Object[4];
      flag = true;
      aobject[0] = ChartType.PYRAMID_PERCENTS_STACKED_HORIZONTAL;
      aobject[1] = spriaca.spr_u201D_;
      aobject[2] = sprtzba.spr_u2026_;
      aobject[3] = ChartShapeType.PYRAMID;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, aobject);
   }

   @Override
   public boolean spr_u258D__u3020_/* $VF was: spr▍〠 */() {
      return true;
   }

   @Override
   public void spr_u253E__u00A7_/* $VF was: spr┾§ */(int i) {
      (this.spr_u2020_ = new sprzxba()).spr_u201D_ = i;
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
   public void spr_u2581__u3020_/* $VF was: spr▁〠 */(sprkxba sprkxba) {
      this.spr_u2031_ = sprkxba;
   }

   @Override
   public int spr_u232E__u00B6_/* $VF was: spr⌮¶ */() {
      return this.spr_u2020_ != null ? this.spr_u2020_.spr_u201D_ : 150;
   }

   @Override
   public void spr_u203B__u253A_(com.spire.presentation.packages.sprhfr arg0) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
      java.lang.String recoveredValue0 = "bar3DChart";
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue2 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A1__u253B_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      com.spire.presentation.packages.sprhfr recoveredValue3 = recoveredValue2;
      tryExitrecoveredValue4: {
try {
         super.spr_u203B__u253A_((com.spire.presentation.packages.sprhfr)(recoveredValue3));
         
         break tryExitrecoveredValue4;
      } catch (com.spire.presentation.packages.sprftaa recoveredValue6) {
         ((com.spire.presentation.packages.sprftaa)(recoveredValue6)).printStackTrace();
         
         break tryExitrecoveredValue4;
      }
      }
      com.spire.presentation.packages.sprleca recoveredValue8 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2018_;
      joinrecoveredValue9: {
if (recoveredValue8 == null) {
         
         break joinrecoveredValue9;
      } else {
         com.spire.presentation.packages.sprleca recoveredValue11 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2018_;
         ((com.spire.presentation.packages.sprleca)(recoveredValue11)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue3));
         
         break joinrecoveredValue9;
      }
      }
      com.spire.presentation.packages.sprkgca recoveredValue13 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2026_;
      joinrecoveredValue14: {
if (recoveredValue13 == null) {
         
         break joinrecoveredValue14;
      } else {
         com.spire.presentation.packages.sprkgca recoveredValue16 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2026_;
         ((com.spire.presentation.packages.sprkgca)(recoveredValue16)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue3));
         
         break joinrecoveredValue14;
      }
      }
      com.spire.presentation.packages.sprooba recoveredValue18 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
      joinrecoveredValue19: {
if (recoveredValue18 == null) {
         
         break joinrecoveredValue19;
      } else {
         com.spire.presentation.packages.sprooba recoveredValue21 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
         ((com.spire.presentation.packages.sprooba)(recoveredValue21)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue3));
         
         break joinrecoveredValue19;
      }
      }
      com.spire.presentation.packages.sprwvn recoveredValue23 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
      java.util.Iterator recoveredValue24 = ((java.lang.Iterable)(recoveredValue23)).iterator();
      java.util.Iterator recoveredValue25 = recoveredValue24;
      looprecoveredValue26: while (true) {
         boolean recoveredValue27 = ((java.util.Iterator)(recoveredValue25)).hasNext();
         if ((recoveredValue27 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprzxba recoveredValue28 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2020_;
            joinrecoveredValue29: {
      if (recoveredValue28 == null) {
               
               break joinrecoveredValue29;
            } else {
               com.spire.presentation.packages.sprzxba recoveredValue31 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2020_;
               ((com.spire.presentation.packages.sprzxba)(recoveredValue31)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue3));
               
               break joinrecoveredValue29;
            }
            }
            com.spire.presentation.packages.sprgzba recoveredValue33 = ((com.spire.presentation.packages.spryqba)(this)).spr_u201D_;
            joinrecoveredValue34: {
      if (recoveredValue33 == null) {
               
               break joinrecoveredValue34;
            } else {
               com.spire.presentation.packages.sprgzba recoveredValue36 = ((com.spire.presentation.packages.spryqba)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprgzba)(recoveredValue36)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue3));
               
               break joinrecoveredValue34;
            }
            }
            com.spire.presentation.packages.sprkxba recoveredValue38 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2031_;
            joinrecoveredValue39: {
      if (recoveredValue38 == null) {
               
               break joinrecoveredValue39;
            } else {
               com.spire.presentation.packages.sprkxba recoveredValue41 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2031_;
               ((com.spire.presentation.packages.sprkxba)(recoveredValue41)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue3));
               
               break joinrecoveredValue39;
            }
            }
            com.spire.presentation.packages.sprhfr recoveredValue43 = ((com.spire.presentation.packages.spryqba)(this)).spr_u203C_;
            joinrecoveredValue44: {
      if (recoveredValue43 == null) {
               
               break joinrecoveredValue44;
            } else {
               com.spire.presentation.packages.sprhfr recoveredValue46 = ((com.spire.presentation.packages.spryqba)(this)).spr_u203C_;
               com.spire.presentation.packages.sprkgr recoveredValue47 = ((com.spire.presentation.packages.sprhfr)(recoveredValue3)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue46));
               
               break joinrecoveredValue44;
            }
            }
            com.spire.presentation.packages.sprwvn recoveredValue49 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
            java.util.Iterator recoveredValue50 = ((java.lang.Iterable)(recoveredValue49)).iterator();
            java.util.Iterator recoveredValue51 = recoveredValue50;
            looprecoveredValue52: while (true) {
               boolean recoveredValue53 = ((java.util.Iterator)(recoveredValue51)).hasNext();
               if ((recoveredValue53 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue54 = ((java.util.Iterator)(recoveredValue51)).next();
                  com.spire.presentation.packages.sprldca recoveredValue55 = (com.spire.presentation.packages.sprldca)((java.lang.Object)(recoveredValue54));
                  com.spire.presentation.packages.sprldca recoveredValue56 = recoveredValue55;
                  java.lang.String recoveredValue57 = "o+e6l0l&rrt\u0011l0`'z";
                  java.lang.String recoveredValue58 = com.spire.presentation.packages.sprivy.spr_u2156__u201C_((java.lang.String)(recoveredValue57));
                  java.lang.Object[] recoveredValue59 = new java.lang.Object[1];
                  java.lang.String recoveredValue60 = "*s\u001a";
                  java.lang.String recoveredValue61 = com.spire.presentation.packages.sprerz.spr_u2156__u201C_((java.lang.String)(recoveredValue60));
                  ((java.lang.Object[])(recoveredValue59))[0] = recoveredValue61;
                  java.lang.String recoveredValue62 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue58), (java.lang.Object[])(recoveredValue59));
                  java.lang.String recoveredValue63 = recoveredValue62;
                  boolean recoveredValue64 = ((com.spire.presentation.packages.sprjtba)(recoveredValue56)).spr_u00B6_;
                  if ((recoveredValue64 ? 1 : 0) != 0) {
                     continue looprecoveredValue52;
                  } else {
                     com.spire.presentation.packages.sprebca.spr_u2584__u3020_((com.spire.presentation.packages.sprjtba)(recoveredValue56), (com.spire.presentation.packages.sprhfr)(recoveredValue3), (java.lang.String)(recoveredValue63));
                     continue looprecoveredValue52;
                  }
               }
            }
         } else {
            java.lang.Object recoveredValue65 = ((java.util.Iterator)(recoveredValue25)).next();
            com.spire.presentation.packages.sprldca recoveredValue66 = (com.spire.presentation.packages.sprldca)((java.lang.Object)(recoveredValue65));
            com.spire.presentation.packages.sprldca recoveredValue67 = recoveredValue66;
            tryExitrecoveredValue68: {
      try {
               ((com.spire.presentation.packages.sprldca)(recoveredValue67)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue3));
               
               break tryExitrecoveredValue68;
            } catch (com.spire.presentation.packages.sprftaa recoveredValue70) {
               ((com.spire.presentation.packages.sprftaa)(recoveredValue70)).printStackTrace();
               continue looprecoveredValue26;
            }
            }
            continue looprecoveredValue26;
         }
      }
   }

   @Override
   public sprkxba spr_u2582__u2520_/* $VF was: spr▂┠ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2527__u2539_(com.spire.presentation.packages.sprhfr arg0) {
      tryExitrecoveredValue0: {
try {
         super.spr_u2527__u2539_((com.spire.presentation.packages.sprhfr)(arg0));
         
         break tryExitrecoveredValue0;
      } catch (java.lang.reflect.InvocationTargetException recoveredValue2) {
         ((java.lang.reflect.InvocationTargetException)(recoveredValue2)).printStackTrace();
         java.lang.String recoveredValue3 = com.spire.presentation.packages.sprleca.spr_u201D_;
         java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue5 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue3), (java.lang.String)(recoveredValue4));
         joinrecoveredValue6: {
   if (recoveredValue5 == null) {
            
            break joinrecoveredValue6;
         } else {
            com.spire.presentation.packages.sprleca recoveredValue9 = new com.spire.presentation.packages.sprleca();
            ((com.spire.presentation.packages.spryqba)(this)).spr_u2018_ = recoveredValue9;
            com.spire.presentation.packages.sprleca recoveredValue10 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2018_;
            ((com.spire.presentation.packages.sprleca)(recoveredValue10)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            
            break joinrecoveredValue6;
         }
         }
         java.lang.String recoveredValue12 = "extLst";
         java.lang.String recoveredValue13 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue14 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue12), (java.lang.String)(recoveredValue13));
         ((com.spire.presentation.packages.spryqba)(this)).spr_u203C_ = recoveredValue14;
         java.lang.String recoveredValue15 = com.spire.presentation.packages.sprgzba.spr_u2031_;
         java.lang.String recoveredValue16 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue17 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue15), (java.lang.String)(recoveredValue16));
         joinrecoveredValue18: {
   if (recoveredValue17 == null) {
            
            break joinrecoveredValue18;
         } else {
            com.spire.presentation.packages.sprgzba recoveredValue21 = new com.spire.presentation.packages.sprgzba();
            ((com.spire.presentation.packages.spryqba)(this)).spr_u201D_ = recoveredValue21;
            com.spire.presentation.packages.sprgzba recoveredValue22 = ((com.spire.presentation.packages.spryqba)(this)).spr_u201D_;
            ((com.spire.presentation.packages.sprgzba)(recoveredValue22)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            
            break joinrecoveredValue18;
         }
         }
         java.lang.String recoveredValue24 = com.spire.presentation.packages.sprzxba.spr_u2031_;
         java.lang.String recoveredValue25 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue26 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue24), (java.lang.String)(recoveredValue25));
         joinrecoveredValue27: {
   if (recoveredValue26 == null) {
            
            break joinrecoveredValue27;
         } else {
            com.spire.presentation.packages.sprzxba recoveredValue30 = new com.spire.presentation.packages.sprzxba();
            ((com.spire.presentation.packages.spryqba)(this)).spr_u2020_ = recoveredValue30;
            com.spire.presentation.packages.sprzxba recoveredValue31 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2020_;
            ((com.spire.presentation.packages.sprzxba)(recoveredValue31)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            
            break joinrecoveredValue27;
         }
         }
         java.lang.String recoveredValue33 = com.spire.presentation.packages.sprrzba.spr_u2031_;
         java.lang.String recoveredValue34 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue35 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue33), (java.lang.String)(recoveredValue34));
         joinrecoveredValue36: {
   if (recoveredValue35 == null) {
            
            break joinrecoveredValue36;
         } else {
            com.spire.presentation.packages.sprkgca recoveredValue39 = new com.spire.presentation.packages.sprkgca();
            ((com.spire.presentation.packages.spryqba)(this)).spr_u2026_ = recoveredValue39;
            com.spire.presentation.packages.sprkgca recoveredValue40 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2026_;
            ((com.spire.presentation.packages.sprkgca)(recoveredValue40)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            
            break joinrecoveredValue36;
         }
         }
         java.lang.String recoveredValue42 = com.spire.presentation.packages.sprkxba.spr_u203C_;
         java.lang.String recoveredValue43 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue44 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue42), (java.lang.String)(recoveredValue43));
         joinrecoveredValue45: {
   if (recoveredValue44 == null) {
            
            break joinrecoveredValue45;
         } else {
            com.spire.presentation.packages.sprkxba recoveredValue48 = new com.spire.presentation.packages.sprkxba();
            ((com.spire.presentation.packages.spryqba)(this)).spr_u2031_ = recoveredValue48;
            com.spire.presentation.packages.sprkxba recoveredValue49 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprkxba)(recoveredValue49)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            
            break joinrecoveredValue45;
         }
         }
         com.spire.presentation.packages.sprwvn recoveredValue51 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprwvn)(recoveredValue51)).clear();
         java.lang.String recoveredValue52 = com.spire.presentation.packages.sprldca.spr_u201C_;
         java.lang.String recoveredValue53 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr[] recoveredValue54 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue52), (java.lang.String)(recoveredValue53));
         com.spire.presentation.packages.sprhfr[] recoveredValue55 = recoveredValue54;
         com.spire.presentation.packages.sprhfr[] recoveredValue56 = recoveredValue54;
         int recoveredValue57 = recoveredValue56.length;
         int recoveredValue58 = recoveredValue57;
         int recoveredValue59 = 0;
         int recoveredValue60 = (int)(recoveredValue59);
         int recoveredValue61 = (int)(0);
         looprecoveredValue62: while (true) {
            if (recoveredValue61 >= recoveredValue58) {
               com.spire.presentation.packages.sprhfr recoveredValue63 = ((com.spire.presentation.packages.spryqba)(this)).spr_u203C_;
               java.lang.Object recoveredValue76;
               joinrecoveredValue64: {
         if (recoveredValue63 == null) {
                  recoveredValue76 = (java.lang.Object)(recoveredValue56);
                  break joinrecoveredValue64;
               } else {
                  java.lang.String recoveredValue66 = "o+e6l0l&rrt\u0011l0`'z";
                  java.lang.String recoveredValue67 = com.spire.presentation.packages.sprivy.spr_u2156__u201C_((java.lang.String)(recoveredValue66));
                  java.lang.Object[] recoveredValue68 = new java.lang.Object[1];
                  java.lang.String recoveredValue69 = "*s\u001a";
                  java.lang.String recoveredValue70 = com.spire.presentation.packages.sprerz.spr_u2156__u201C_((java.lang.String)(recoveredValue69));
                  ((java.lang.Object[])(recoveredValue68))[0] = recoveredValue70;
                  java.lang.String recoveredValue71 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue67), (java.lang.Object[])(recoveredValue68));
                  java.lang.String recoveredValue72 = recoveredValue71;
                  com.spire.presentation.packages.sprhfr recoveredValue73 = ((com.spire.presentation.packages.spryqba)(this)).spr_u203C_;
                  com.spire.presentation.packages.sprwvn recoveredValue74 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprebca.spr_u21A1__u3027_((com.spire.presentation.packages.sprhfr)(recoveredValue73), (java.lang.String)(recoveredValue72), (com.spire.presentation.packages.spreoba)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue74));
                  recoveredValue76 = (java.lang.Object)(recoveredValue72);
                  break joinrecoveredValue64;
               }
               }
               java.lang.String recoveredValue77 = com.spire.presentation.packages.sprooba.spr_u2031_;
               java.lang.String recoveredValue78 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
               com.spire.presentation.packages.sprhfr recoveredValue79 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue77), (java.lang.String)(recoveredValue78));
               joinrecoveredValue80: {
         if (recoveredValue79 == null) {
                  
                  break joinrecoveredValue80;
               } else {
                  com.spire.presentation.packages.sprooba recoveredValue83 = new com.spire.presentation.packages.sprooba();
                  ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue83;
                  com.spire.presentation.packages.sprooba recoveredValue84 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                  ((com.spire.presentation.packages.sprooba)(recoveredValue84)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                  
                  break joinrecoveredValue80;
               }
               }
               return;
            } else {
               com.spire.presentation.packages.sprhfr recoveredValue86 = recoveredValue56[recoveredValue60];
               com.spire.presentation.packages.sprhfr recoveredValue87 = recoveredValue86;
               com.spire.presentation.packages.sprldca recoveredValue89 = new com.spire.presentation.packages.sprldca();
               com.spire.presentation.packages.sprldca recoveredValue90 = recoveredValue89;
               ((com.spire.presentation.packages.sprjtba)(recoveredValue90)).spr_u203C_ = this;
               ((com.spire.presentation.packages.sprldca)(recoveredValue90)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue87));
               int recoveredValue91 = recoveredValue60 + (1);
               com.spire.presentation.packages.sprwvn recoveredValue92 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
               int recoveredValue93 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue92), (java.lang.Object)(recoveredValue90));
               int recoveredValue94 = (int)(recoveredValue91);
               int recoveredValue95 = (int)(recoveredValue91);
               recoveredValue60 = recoveredValue94;
               recoveredValue61 = recoveredValue95;
               continue looprecoveredValue62;
            }
         }
      } catch (com.spire.presentation.DocumentEditException recoveredValue96) {
         ((com.spire.presentation.DocumentEditException)(recoveredValue96)).printStackTrace();
         java.lang.String recoveredValue97 = com.spire.presentation.packages.sprleca.spr_u201D_;
         java.lang.String recoveredValue98 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue99 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue97), (java.lang.String)(recoveredValue98));
         joinrecoveredValue100: {
   if (recoveredValue99 == null) {
            
            break joinrecoveredValue100;
         } else {
            com.spire.presentation.packages.sprleca recoveredValue103 = new com.spire.presentation.packages.sprleca();
            ((com.spire.presentation.packages.spryqba)(this)).spr_u2018_ = recoveredValue103;
            com.spire.presentation.packages.sprleca recoveredValue104 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2018_;
            ((com.spire.presentation.packages.sprleca)(recoveredValue104)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            
            break joinrecoveredValue100;
         }
         }
         java.lang.String recoveredValue106 = "extLst";
         java.lang.String recoveredValue107 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue108 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue106), (java.lang.String)(recoveredValue107));
         ((com.spire.presentation.packages.spryqba)(this)).spr_u203C_ = recoveredValue108;
         java.lang.String recoveredValue109 = com.spire.presentation.packages.sprgzba.spr_u2031_;
         java.lang.String recoveredValue110 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue111 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue109), (java.lang.String)(recoveredValue110));
         joinrecoveredValue112: {
   if (recoveredValue111 == null) {
            
            break joinrecoveredValue112;
         } else {
            com.spire.presentation.packages.sprgzba recoveredValue115 = new com.spire.presentation.packages.sprgzba();
            ((com.spire.presentation.packages.spryqba)(this)).spr_u201D_ = recoveredValue115;
            com.spire.presentation.packages.sprgzba recoveredValue116 = ((com.spire.presentation.packages.spryqba)(this)).spr_u201D_;
            ((com.spire.presentation.packages.sprgzba)(recoveredValue116)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            
            break joinrecoveredValue112;
         }
         }
         java.lang.String recoveredValue118 = com.spire.presentation.packages.sprzxba.spr_u2031_;
         java.lang.String recoveredValue119 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue120 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue118), (java.lang.String)(recoveredValue119));
         joinrecoveredValue121: {
   if (recoveredValue120 == null) {
            
            break joinrecoveredValue121;
         } else {
            com.spire.presentation.packages.sprzxba recoveredValue124 = new com.spire.presentation.packages.sprzxba();
            ((com.spire.presentation.packages.spryqba)(this)).spr_u2020_ = recoveredValue124;
            com.spire.presentation.packages.sprzxba recoveredValue125 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2020_;
            ((com.spire.presentation.packages.sprzxba)(recoveredValue125)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            
            break joinrecoveredValue121;
         }
         }
         java.lang.String recoveredValue127 = com.spire.presentation.packages.sprrzba.spr_u2031_;
         java.lang.String recoveredValue128 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue129 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue127), (java.lang.String)(recoveredValue128));
         joinrecoveredValue130: {
   if (recoveredValue129 == null) {
            
            break joinrecoveredValue130;
         } else {
            com.spire.presentation.packages.sprkgca recoveredValue133 = new com.spire.presentation.packages.sprkgca();
            ((com.spire.presentation.packages.spryqba)(this)).spr_u2026_ = recoveredValue133;
            com.spire.presentation.packages.sprkgca recoveredValue134 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2026_;
            ((com.spire.presentation.packages.sprkgca)(recoveredValue134)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            
            break joinrecoveredValue130;
         }
         }
         java.lang.String recoveredValue136 = com.spire.presentation.packages.sprkxba.spr_u203C_;
         java.lang.String recoveredValue137 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue138 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue136), (java.lang.String)(recoveredValue137));
         joinrecoveredValue139: {
   if (recoveredValue138 == null) {
            
            break joinrecoveredValue139;
         } else {
            com.spire.presentation.packages.sprkxba recoveredValue142 = new com.spire.presentation.packages.sprkxba();
            ((com.spire.presentation.packages.spryqba)(this)).spr_u2031_ = recoveredValue142;
            com.spire.presentation.packages.sprkxba recoveredValue143 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprkxba)(recoveredValue143)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            
            break joinrecoveredValue139;
         }
         }
         com.spire.presentation.packages.sprwvn recoveredValue145 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprwvn)(recoveredValue145)).clear();
         java.lang.String recoveredValue146 = com.spire.presentation.packages.sprldca.spr_u201C_;
         java.lang.String recoveredValue147 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr[] recoveredValue148 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue146), (java.lang.String)(recoveredValue147));
         com.spire.presentation.packages.sprhfr[] recoveredValue149 = recoveredValue148;
         com.spire.presentation.packages.sprhfr[] recoveredValue150 = recoveredValue148;
         int recoveredValue151 = recoveredValue150.length;
         int recoveredValue152 = recoveredValue151;
         int recoveredValue153 = 0;
         int recoveredValue154 = (int)(recoveredValue153);
         int recoveredValue155 = (int)(0);
         looprecoveredValue156: while (true) {
            if (recoveredValue155 >= recoveredValue152) {
               com.spire.presentation.packages.sprhfr recoveredValue157 = ((com.spire.presentation.packages.spryqba)(this)).spr_u203C_;
               java.lang.Object recoveredValue170;
               joinrecoveredValue158: {
         if (recoveredValue157 == null) {
                  recoveredValue170 = (java.lang.Object)(recoveredValue150);
                  break joinrecoveredValue158;
               } else {
                  java.lang.String recoveredValue160 = "o+e6l0l&rrt\u0011l0`'z";
                  java.lang.String recoveredValue161 = com.spire.presentation.packages.sprivy.spr_u2156__u201C_((java.lang.String)(recoveredValue160));
                  java.lang.Object[] recoveredValue162 = new java.lang.Object[1];
                  java.lang.String recoveredValue163 = "*s\u001a";
                  java.lang.String recoveredValue164 = com.spire.presentation.packages.sprerz.spr_u2156__u201C_((java.lang.String)(recoveredValue163));
                  ((java.lang.Object[])(recoveredValue162))[0] = recoveredValue164;
                  java.lang.String recoveredValue165 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue161), (java.lang.Object[])(recoveredValue162));
                  java.lang.String recoveredValue166 = recoveredValue165;
                  com.spire.presentation.packages.sprhfr recoveredValue167 = ((com.spire.presentation.packages.spryqba)(this)).spr_u203C_;
                  com.spire.presentation.packages.sprwvn recoveredValue168 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprebca.spr_u21A1__u3027_((com.spire.presentation.packages.sprhfr)(recoveredValue167), (java.lang.String)(recoveredValue166), (com.spire.presentation.packages.spreoba)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue168));
                  recoveredValue170 = (java.lang.Object)(recoveredValue166);
                  break joinrecoveredValue158;
               }
               }
               java.lang.String recoveredValue171 = com.spire.presentation.packages.sprooba.spr_u2031_;
               java.lang.String recoveredValue172 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
               com.spire.presentation.packages.sprhfr recoveredValue173 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue171), (java.lang.String)(recoveredValue172));
               joinrecoveredValue174: {
         if (recoveredValue173 == null) {
                  
                  break joinrecoveredValue174;
               } else {
                  com.spire.presentation.packages.sprooba recoveredValue177 = new com.spire.presentation.packages.sprooba();
                  ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue177;
                  com.spire.presentation.packages.sprooba recoveredValue178 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                  ((com.spire.presentation.packages.sprooba)(recoveredValue178)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                  
                  break joinrecoveredValue174;
               }
               }
               return;
            } else {
               com.spire.presentation.packages.sprhfr recoveredValue180 = recoveredValue150[recoveredValue154];
               com.spire.presentation.packages.sprhfr recoveredValue181 = recoveredValue180;
               com.spire.presentation.packages.sprldca recoveredValue183 = new com.spire.presentation.packages.sprldca();
               com.spire.presentation.packages.sprldca recoveredValue184 = recoveredValue183;
               ((com.spire.presentation.packages.sprjtba)(recoveredValue184)).spr_u203C_ = this;
               ((com.spire.presentation.packages.sprldca)(recoveredValue184)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue181));
               int recoveredValue185 = recoveredValue154 + (1);
               com.spire.presentation.packages.sprwvn recoveredValue186 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
               int recoveredValue187 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue186), (java.lang.Object)(recoveredValue184));
               int recoveredValue188 = (int)(recoveredValue185);
               int recoveredValue189 = (int)(recoveredValue185);
               recoveredValue154 = recoveredValue188;
               recoveredValue155 = recoveredValue189;
               continue looprecoveredValue156;
            }
         }
      } catch (java.lang.InstantiationException recoveredValue190) {
         ((java.lang.InstantiationException)(recoveredValue190)).printStackTrace();
         java.lang.String recoveredValue191 = com.spire.presentation.packages.sprleca.spr_u201D_;
         java.lang.String recoveredValue192 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue193 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue191), (java.lang.String)(recoveredValue192));
         joinrecoveredValue194: {
   if (recoveredValue193 == null) {
            
            break joinrecoveredValue194;
         } else {
            com.spire.presentation.packages.sprleca recoveredValue197 = new com.spire.presentation.packages.sprleca();
            ((com.spire.presentation.packages.spryqba)(this)).spr_u2018_ = recoveredValue197;
            com.spire.presentation.packages.sprleca recoveredValue198 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2018_;
            ((com.spire.presentation.packages.sprleca)(recoveredValue198)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            
            break joinrecoveredValue194;
         }
         }
         java.lang.String recoveredValue200 = "extLst";
         java.lang.String recoveredValue201 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue202 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue200), (java.lang.String)(recoveredValue201));
         ((com.spire.presentation.packages.spryqba)(this)).spr_u203C_ = recoveredValue202;
         java.lang.String recoveredValue203 = com.spire.presentation.packages.sprgzba.spr_u2031_;
         java.lang.String recoveredValue204 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue205 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue203), (java.lang.String)(recoveredValue204));
         joinrecoveredValue206: {
   if (recoveredValue205 == null) {
            
            break joinrecoveredValue206;
         } else {
            com.spire.presentation.packages.sprgzba recoveredValue209 = new com.spire.presentation.packages.sprgzba();
            ((com.spire.presentation.packages.spryqba)(this)).spr_u201D_ = recoveredValue209;
            com.spire.presentation.packages.sprgzba recoveredValue210 = ((com.spire.presentation.packages.spryqba)(this)).spr_u201D_;
            ((com.spire.presentation.packages.sprgzba)(recoveredValue210)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            
            break joinrecoveredValue206;
         }
         }
         java.lang.String recoveredValue212 = com.spire.presentation.packages.sprzxba.spr_u2031_;
         java.lang.String recoveredValue213 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue214 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue212), (java.lang.String)(recoveredValue213));
         joinrecoveredValue215: {
   if (recoveredValue214 == null) {
            
            break joinrecoveredValue215;
         } else {
            com.spire.presentation.packages.sprzxba recoveredValue218 = new com.spire.presentation.packages.sprzxba();
            ((com.spire.presentation.packages.spryqba)(this)).spr_u2020_ = recoveredValue218;
            com.spire.presentation.packages.sprzxba recoveredValue219 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2020_;
            ((com.spire.presentation.packages.sprzxba)(recoveredValue219)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            
            break joinrecoveredValue215;
         }
         }
         java.lang.String recoveredValue221 = com.spire.presentation.packages.sprrzba.spr_u2031_;
         java.lang.String recoveredValue222 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue223 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue221), (java.lang.String)(recoveredValue222));
         joinrecoveredValue224: {
   if (recoveredValue223 == null) {
            
            break joinrecoveredValue224;
         } else {
            com.spire.presentation.packages.sprkgca recoveredValue227 = new com.spire.presentation.packages.sprkgca();
            ((com.spire.presentation.packages.spryqba)(this)).spr_u2026_ = recoveredValue227;
            com.spire.presentation.packages.sprkgca recoveredValue228 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2026_;
            ((com.spire.presentation.packages.sprkgca)(recoveredValue228)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            
            break joinrecoveredValue224;
         }
         }
         java.lang.String recoveredValue230 = com.spire.presentation.packages.sprkxba.spr_u203C_;
         java.lang.String recoveredValue231 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue232 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue230), (java.lang.String)(recoveredValue231));
         joinrecoveredValue233: {
   if (recoveredValue232 == null) {
            
            break joinrecoveredValue233;
         } else {
            com.spire.presentation.packages.sprkxba recoveredValue236 = new com.spire.presentation.packages.sprkxba();
            ((com.spire.presentation.packages.spryqba)(this)).spr_u2031_ = recoveredValue236;
            com.spire.presentation.packages.sprkxba recoveredValue237 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprkxba)(recoveredValue237)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            
            break joinrecoveredValue233;
         }
         }
         com.spire.presentation.packages.sprwvn recoveredValue239 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprwvn)(recoveredValue239)).clear();
         java.lang.String recoveredValue240 = com.spire.presentation.packages.sprldca.spr_u201C_;
         java.lang.String recoveredValue241 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr[] recoveredValue242 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue240), (java.lang.String)(recoveredValue241));
         com.spire.presentation.packages.sprhfr[] recoveredValue243 = recoveredValue242;
         com.spire.presentation.packages.sprhfr[] recoveredValue244 = recoveredValue242;
         int recoveredValue245 = recoveredValue244.length;
         int recoveredValue246 = recoveredValue245;
         int recoveredValue247 = 0;
         int recoveredValue248 = (int)(recoveredValue247);
         int recoveredValue249 = (int)(0);
         looprecoveredValue250: while (true) {
            if (recoveredValue249 >= recoveredValue246) {
               com.spire.presentation.packages.sprhfr recoveredValue251 = ((com.spire.presentation.packages.spryqba)(this)).spr_u203C_;
               java.lang.Object recoveredValue264;
               joinrecoveredValue252: {
         if (recoveredValue251 == null) {
                  recoveredValue264 = (java.lang.Object)(recoveredValue244);
                  break joinrecoveredValue252;
               } else {
                  java.lang.String recoveredValue254 = "o+e6l0l&rrt\u0011l0`'z";
                  java.lang.String recoveredValue255 = com.spire.presentation.packages.sprivy.spr_u2156__u201C_((java.lang.String)(recoveredValue254));
                  java.lang.Object[] recoveredValue256 = new java.lang.Object[1];
                  java.lang.String recoveredValue257 = "*s\u001a";
                  java.lang.String recoveredValue258 = com.spire.presentation.packages.sprerz.spr_u2156__u201C_((java.lang.String)(recoveredValue257));
                  ((java.lang.Object[])(recoveredValue256))[0] = recoveredValue258;
                  java.lang.String recoveredValue259 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue255), (java.lang.Object[])(recoveredValue256));
                  java.lang.String recoveredValue260 = recoveredValue259;
                  com.spire.presentation.packages.sprhfr recoveredValue261 = ((com.spire.presentation.packages.spryqba)(this)).spr_u203C_;
                  com.spire.presentation.packages.sprwvn recoveredValue262 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprebca.spr_u21A1__u3027_((com.spire.presentation.packages.sprhfr)(recoveredValue261), (java.lang.String)(recoveredValue260), (com.spire.presentation.packages.spreoba)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue262));
                  recoveredValue264 = (java.lang.Object)(recoveredValue260);
                  break joinrecoveredValue252;
               }
               }
               java.lang.String recoveredValue265 = com.spire.presentation.packages.sprooba.spr_u2031_;
               java.lang.String recoveredValue266 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
               com.spire.presentation.packages.sprhfr recoveredValue267 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue265), (java.lang.String)(recoveredValue266));
               joinrecoveredValue268: {
         if (recoveredValue267 == null) {
                  
                  break joinrecoveredValue268;
               } else {
                  com.spire.presentation.packages.sprooba recoveredValue271 = new com.spire.presentation.packages.sprooba();
                  ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue271;
                  com.spire.presentation.packages.sprooba recoveredValue272 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                  ((com.spire.presentation.packages.sprooba)(recoveredValue272)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                  
                  break joinrecoveredValue268;
               }
               }
               return;
            } else {
               com.spire.presentation.packages.sprhfr recoveredValue274 = recoveredValue244[recoveredValue248];
               com.spire.presentation.packages.sprhfr recoveredValue275 = recoveredValue274;
               com.spire.presentation.packages.sprldca recoveredValue277 = new com.spire.presentation.packages.sprldca();
               com.spire.presentation.packages.sprldca recoveredValue278 = recoveredValue277;
               ((com.spire.presentation.packages.sprjtba)(recoveredValue278)).spr_u203C_ = this;
               ((com.spire.presentation.packages.sprldca)(recoveredValue278)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue275));
               int recoveredValue279 = recoveredValue248 + (1);
               com.spire.presentation.packages.sprwvn recoveredValue280 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
               int recoveredValue281 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue280), (java.lang.Object)(recoveredValue278));
               int recoveredValue282 = (int)(recoveredValue279);
               int recoveredValue283 = (int)(recoveredValue279);
               recoveredValue248 = recoveredValue282;
               recoveredValue249 = recoveredValue283;
               continue looprecoveredValue250;
            }
         }
      } catch (java.lang.IllegalAccessException recoveredValue284) {
         ((java.lang.IllegalAccessException)(recoveredValue284)).printStackTrace();
         java.lang.String recoveredValue285 = com.spire.presentation.packages.sprleca.spr_u201D_;
         java.lang.String recoveredValue286 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue287 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue285), (java.lang.String)(recoveredValue286));
         joinrecoveredValue288: {
   if (recoveredValue287 == null) {
            
            break joinrecoveredValue288;
         } else {
            com.spire.presentation.packages.sprleca recoveredValue291 = new com.spire.presentation.packages.sprleca();
            ((com.spire.presentation.packages.spryqba)(this)).spr_u2018_ = recoveredValue291;
            com.spire.presentation.packages.sprleca recoveredValue292 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2018_;
            ((com.spire.presentation.packages.sprleca)(recoveredValue292)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            
            break joinrecoveredValue288;
         }
         }
         java.lang.String recoveredValue294 = "extLst";
         java.lang.String recoveredValue295 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue296 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue294), (java.lang.String)(recoveredValue295));
         ((com.spire.presentation.packages.spryqba)(this)).spr_u203C_ = recoveredValue296;
         java.lang.String recoveredValue297 = com.spire.presentation.packages.sprgzba.spr_u2031_;
         java.lang.String recoveredValue298 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue299 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue297), (java.lang.String)(recoveredValue298));
         joinrecoveredValue300: {
   if (recoveredValue299 == null) {
            
            break joinrecoveredValue300;
         } else {
            com.spire.presentation.packages.sprgzba recoveredValue303 = new com.spire.presentation.packages.sprgzba();
            ((com.spire.presentation.packages.spryqba)(this)).spr_u201D_ = recoveredValue303;
            com.spire.presentation.packages.sprgzba recoveredValue304 = ((com.spire.presentation.packages.spryqba)(this)).spr_u201D_;
            ((com.spire.presentation.packages.sprgzba)(recoveredValue304)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            
            break joinrecoveredValue300;
         }
         }
         java.lang.String recoveredValue306 = com.spire.presentation.packages.sprzxba.spr_u2031_;
         java.lang.String recoveredValue307 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue308 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue306), (java.lang.String)(recoveredValue307));
         joinrecoveredValue309: {
   if (recoveredValue308 == null) {
            
            break joinrecoveredValue309;
         } else {
            com.spire.presentation.packages.sprzxba recoveredValue312 = new com.spire.presentation.packages.sprzxba();
            ((com.spire.presentation.packages.spryqba)(this)).spr_u2020_ = recoveredValue312;
            com.spire.presentation.packages.sprzxba recoveredValue313 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2020_;
            ((com.spire.presentation.packages.sprzxba)(recoveredValue313)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            
            break joinrecoveredValue309;
         }
         }
         java.lang.String recoveredValue315 = com.spire.presentation.packages.sprrzba.spr_u2031_;
         java.lang.String recoveredValue316 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue317 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue315), (java.lang.String)(recoveredValue316));
         joinrecoveredValue318: {
   if (recoveredValue317 == null) {
            
            break joinrecoveredValue318;
         } else {
            com.spire.presentation.packages.sprkgca recoveredValue321 = new com.spire.presentation.packages.sprkgca();
            ((com.spire.presentation.packages.spryqba)(this)).spr_u2026_ = recoveredValue321;
            com.spire.presentation.packages.sprkgca recoveredValue322 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2026_;
            ((com.spire.presentation.packages.sprkgca)(recoveredValue322)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            
            break joinrecoveredValue318;
         }
         }
         java.lang.String recoveredValue324 = com.spire.presentation.packages.sprkxba.spr_u203C_;
         java.lang.String recoveredValue325 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue326 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue324), (java.lang.String)(recoveredValue325));
         joinrecoveredValue327: {
   if (recoveredValue326 == null) {
            
            break joinrecoveredValue327;
         } else {
            com.spire.presentation.packages.sprkxba recoveredValue330 = new com.spire.presentation.packages.sprkxba();
            ((com.spire.presentation.packages.spryqba)(this)).spr_u2031_ = recoveredValue330;
            com.spire.presentation.packages.sprkxba recoveredValue331 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprkxba)(recoveredValue331)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
            
            break joinrecoveredValue327;
         }
         }
         com.spire.presentation.packages.sprwvn recoveredValue333 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprwvn)(recoveredValue333)).clear();
         java.lang.String recoveredValue334 = com.spire.presentation.packages.sprldca.spr_u201C_;
         java.lang.String recoveredValue335 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr[] recoveredValue336 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue334), (java.lang.String)(recoveredValue335));
         com.spire.presentation.packages.sprhfr[] recoveredValue337 = recoveredValue336;
         com.spire.presentation.packages.sprhfr[] recoveredValue338 = recoveredValue336;
         int recoveredValue339 = recoveredValue338.length;
         int recoveredValue340 = recoveredValue339;
         int recoveredValue341 = 0;
         int recoveredValue342 = (int)(recoveredValue341);
         int recoveredValue343 = (int)(0);
         looprecoveredValue344: while (true) {
            if (recoveredValue343 >= recoveredValue340) {
               com.spire.presentation.packages.sprhfr recoveredValue345 = ((com.spire.presentation.packages.spryqba)(this)).spr_u203C_;
               java.lang.Object recoveredValue358;
               joinrecoveredValue346: {
         if (recoveredValue345 == null) {
                  recoveredValue358 = (java.lang.Object)(recoveredValue338);
                  break joinrecoveredValue346;
               } else {
                  java.lang.String recoveredValue348 = "o+e6l0l&rrt\u0011l0`'z";
                  java.lang.String recoveredValue349 = com.spire.presentation.packages.sprivy.spr_u2156__u201C_((java.lang.String)(recoveredValue348));
                  java.lang.Object[] recoveredValue350 = new java.lang.Object[1];
                  java.lang.String recoveredValue351 = "*s\u001a";
                  java.lang.String recoveredValue352 = com.spire.presentation.packages.sprerz.spr_u2156__u201C_((java.lang.String)(recoveredValue351));
                  ((java.lang.Object[])(recoveredValue350))[0] = recoveredValue352;
                  java.lang.String recoveredValue353 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue349), (java.lang.Object[])(recoveredValue350));
                  java.lang.String recoveredValue354 = recoveredValue353;
                  com.spire.presentation.packages.sprhfr recoveredValue355 = ((com.spire.presentation.packages.spryqba)(this)).spr_u203C_;
                  com.spire.presentation.packages.sprwvn recoveredValue356 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprebca.spr_u21A1__u3027_((com.spire.presentation.packages.sprhfr)(recoveredValue355), (java.lang.String)(recoveredValue354), (com.spire.presentation.packages.spreoba)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue356));
                  recoveredValue358 = (java.lang.Object)(recoveredValue354);
                  break joinrecoveredValue346;
               }
               }
               java.lang.String recoveredValue359 = com.spire.presentation.packages.sprooba.spr_u2031_;
               java.lang.String recoveredValue360 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
               com.spire.presentation.packages.sprhfr recoveredValue361 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue359), (java.lang.String)(recoveredValue360));
               joinrecoveredValue362: {
         if (recoveredValue361 == null) {
                  
                  break joinrecoveredValue362;
               } else {
                  com.spire.presentation.packages.sprooba recoveredValue365 = new com.spire.presentation.packages.sprooba();
                  ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue365;
                  com.spire.presentation.packages.sprooba recoveredValue366 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                  ((com.spire.presentation.packages.sprooba)(recoveredValue366)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                  
                  break joinrecoveredValue362;
               }
               }
               return;
            } else {
               com.spire.presentation.packages.sprhfr recoveredValue368 = recoveredValue338[recoveredValue342];
               com.spire.presentation.packages.sprhfr recoveredValue369 = recoveredValue368;
               com.spire.presentation.packages.sprldca recoveredValue371 = new com.spire.presentation.packages.sprldca();
               com.spire.presentation.packages.sprldca recoveredValue372 = recoveredValue371;
               ((com.spire.presentation.packages.sprjtba)(recoveredValue372)).spr_u203C_ = this;
               ((com.spire.presentation.packages.sprldca)(recoveredValue372)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue369));
               int recoveredValue373 = recoveredValue342 + (1);
               com.spire.presentation.packages.sprwvn recoveredValue374 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
               int recoveredValue375 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue374), (java.lang.Object)(recoveredValue372));
               int recoveredValue376 = (int)(recoveredValue373);
               int recoveredValue377 = (int)(recoveredValue373);
               recoveredValue342 = recoveredValue376;
               recoveredValue343 = recoveredValue377;
               continue looprecoveredValue344;
            }
         }
      }
      }
      java.lang.String recoveredValue378 = com.spire.presentation.packages.sprleca.spr_u201D_;
      java.lang.String recoveredValue379 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue380 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue378), (java.lang.String)(recoveredValue379));
      joinrecoveredValue381: {
if (recoveredValue380 == null) {
         
         break joinrecoveredValue381;
      } else {
         com.spire.presentation.packages.sprleca recoveredValue384 = new com.spire.presentation.packages.sprleca();
         ((com.spire.presentation.packages.spryqba)(this)).spr_u2018_ = recoveredValue384;
         com.spire.presentation.packages.sprleca recoveredValue385 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2018_;
         ((com.spire.presentation.packages.sprleca)(recoveredValue385)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
         
         break joinrecoveredValue381;
      }
      }
      java.lang.String recoveredValue387 = "extLst";
      java.lang.String recoveredValue388 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue389 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue387), (java.lang.String)(recoveredValue388));
      ((com.spire.presentation.packages.spryqba)(this)).spr_u203C_ = recoveredValue389;
      java.lang.String recoveredValue390 = com.spire.presentation.packages.sprgzba.spr_u2031_;
      java.lang.String recoveredValue391 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue392 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue390), (java.lang.String)(recoveredValue391));
      joinrecoveredValue393: {
if (recoveredValue392 == null) {
         
         break joinrecoveredValue393;
      } else {
         com.spire.presentation.packages.sprgzba recoveredValue396 = new com.spire.presentation.packages.sprgzba();
         ((com.spire.presentation.packages.spryqba)(this)).spr_u201D_ = recoveredValue396;
         com.spire.presentation.packages.sprgzba recoveredValue397 = ((com.spire.presentation.packages.spryqba)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprgzba)(recoveredValue397)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
         
         break joinrecoveredValue393;
      }
      }
      java.lang.String recoveredValue399 = com.spire.presentation.packages.sprzxba.spr_u2031_;
      java.lang.String recoveredValue400 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue401 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue399), (java.lang.String)(recoveredValue400));
      joinrecoveredValue402: {
if (recoveredValue401 == null) {
         
         break joinrecoveredValue402;
      } else {
         com.spire.presentation.packages.sprzxba recoveredValue405 = new com.spire.presentation.packages.sprzxba();
         ((com.spire.presentation.packages.spryqba)(this)).spr_u2020_ = recoveredValue405;
         com.spire.presentation.packages.sprzxba recoveredValue406 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2020_;
         ((com.spire.presentation.packages.sprzxba)(recoveredValue406)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
         
         break joinrecoveredValue402;
      }
      }
      java.lang.String recoveredValue408 = com.spire.presentation.packages.sprrzba.spr_u2031_;
      java.lang.String recoveredValue409 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue410 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue408), (java.lang.String)(recoveredValue409));
      joinrecoveredValue411: {
if (recoveredValue410 == null) {
         
         break joinrecoveredValue411;
      } else {
         com.spire.presentation.packages.sprkgca recoveredValue414 = new com.spire.presentation.packages.sprkgca();
         ((com.spire.presentation.packages.spryqba)(this)).spr_u2026_ = recoveredValue414;
         com.spire.presentation.packages.sprkgca recoveredValue415 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2026_;
         ((com.spire.presentation.packages.sprkgca)(recoveredValue415)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
         
         break joinrecoveredValue411;
      }
      }
      java.lang.String recoveredValue417 = com.spire.presentation.packages.sprkxba.spr_u203C_;
      java.lang.String recoveredValue418 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue419 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue417), (java.lang.String)(recoveredValue418));
      joinrecoveredValue420: {
if (recoveredValue419 == null) {
         
         break joinrecoveredValue420;
      } else {
         com.spire.presentation.packages.sprkxba recoveredValue423 = new com.spire.presentation.packages.sprkxba();
         ((com.spire.presentation.packages.spryqba)(this)).spr_u2031_ = recoveredValue423;
         com.spire.presentation.packages.sprkxba recoveredValue424 = ((com.spire.presentation.packages.spryqba)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprkxba)(recoveredValue424)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
         
         break joinrecoveredValue420;
      }
      }
      com.spire.presentation.packages.sprwvn recoveredValue426 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
      ((com.spire.presentation.packages.sprwvn)(recoveredValue426)).clear();
      java.lang.String recoveredValue427 = com.spire.presentation.packages.sprldca.spr_u201C_;
      java.lang.String recoveredValue428 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr[] recoveredValue429 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue427), (java.lang.String)(recoveredValue428));
      com.spire.presentation.packages.sprhfr[] recoveredValue430 = recoveredValue429;
      com.spire.presentation.packages.sprhfr[] recoveredValue431 = recoveredValue429;
      int recoveredValue432 = recoveredValue431.length;
      int recoveredValue433 = recoveredValue432;
      int recoveredValue434 = 0;
      int recoveredValue435 = (int)(recoveredValue434);
      int recoveredValue436 = (int)(0);
      looprecoveredValue437: while (true) {
         if (recoveredValue436 >= recoveredValue433) {
            com.spire.presentation.packages.sprhfr recoveredValue438 = ((com.spire.presentation.packages.spryqba)(this)).spr_u203C_;
            java.lang.Object recoveredValue451;
            joinrecoveredValue439: {
      if (recoveredValue438 == null) {
               recoveredValue451 = (java.lang.Object)(recoveredValue431);
               break joinrecoveredValue439;
            } else {
               java.lang.String recoveredValue441 = "o+e6l0l&rrt\u0011l0`'z";
               java.lang.String recoveredValue442 = com.spire.presentation.packages.sprivy.spr_u2156__u201C_((java.lang.String)(recoveredValue441));
               java.lang.Object[] recoveredValue443 = new java.lang.Object[1];
               java.lang.String recoveredValue444 = "*s\u001a";
               java.lang.String recoveredValue445 = com.spire.presentation.packages.sprerz.spr_u2156__u201C_((java.lang.String)(recoveredValue444));
               ((java.lang.Object[])(recoveredValue443))[0] = recoveredValue445;
               java.lang.String recoveredValue446 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue442), (java.lang.Object[])(recoveredValue443));
               java.lang.String recoveredValue447 = recoveredValue446;
               com.spire.presentation.packages.sprhfr recoveredValue448 = ((com.spire.presentation.packages.spryqba)(this)).spr_u203C_;
               com.spire.presentation.packages.sprwvn recoveredValue449 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
               com.spire.presentation.packages.sprebca.spr_u21A1__u3027_((com.spire.presentation.packages.sprhfr)(recoveredValue448), (java.lang.String)(recoveredValue447), (com.spire.presentation.packages.spreoba)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue449));
               recoveredValue451 = (java.lang.Object)(recoveredValue447);
               break joinrecoveredValue439;
            }
            }
            java.lang.String recoveredValue452 = com.spire.presentation.packages.sprooba.spr_u2031_;
            java.lang.String recoveredValue453 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
            com.spire.presentation.packages.sprhfr recoveredValue454 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue452), (java.lang.String)(recoveredValue453));
            joinrecoveredValue455: {
      if (recoveredValue454 == null) {
               
               break joinrecoveredValue455;
            } else {
               com.spire.presentation.packages.sprooba recoveredValue458 = new com.spire.presentation.packages.sprooba();
               ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue458;
               com.spire.presentation.packages.sprooba recoveredValue459 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
               ((com.spire.presentation.packages.sprooba)(recoveredValue459)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
               
               break joinrecoveredValue455;
            }
            }
            return;
         } else {
            com.spire.presentation.packages.sprhfr recoveredValue461 = recoveredValue431[recoveredValue435];
            com.spire.presentation.packages.sprhfr recoveredValue462 = recoveredValue461;
            com.spire.presentation.packages.sprldca recoveredValue464 = new com.spire.presentation.packages.sprldca();
            com.spire.presentation.packages.sprldca recoveredValue465 = recoveredValue464;
            ((com.spire.presentation.packages.sprjtba)(recoveredValue465)).spr_u203C_ = this;
            ((com.spire.presentation.packages.sprldca)(recoveredValue465)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue462));
            int recoveredValue466 = recoveredValue435 + (1);
            com.spire.presentation.packages.sprwvn recoveredValue467 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
            int recoveredValue468 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue467), (java.lang.Object)(recoveredValue465));
            int recoveredValue469 = (int)(recoveredValue466);
            int recoveredValue470 = (int)(recoveredValue466);
            recoveredValue435 = recoveredValue469;
            recoveredValue436 = recoveredValue470;
            continue looprecoveredValue437;
         }
      }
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
   public int spr_u232E__u2026_/* $VF was: spr⌮… */() {
      return this.spr_u201D_ != null ? this.spr_u201D_.spr_u201D_ : 150;
   }

   @Override
   public void spr_u215D__u00B6_/* $VF was: spr⅝¶ */(int i) {
      (this.spr_u201D_ = new sprgzba()).spr_u201D_ = i;
   }


   public spryqba() {
      super();
      return;
   }
}
