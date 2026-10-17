package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.charts.ChartType;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprbsba extends spreoba {
   public sprhfr spr_u2026_;
   public static final String spr_u203C_ = "surface3DChart";
   public sprthca spr_u201D_;
   public sprelba spr_u2031_;

   @Override
   public void spr_u253D__u3020_/* $VF was: spr┽〠 */(ChartType charttype, sprgpba sprgpba) {
      if (charttype == ChartType.SURFACE_3_D_NO_COLOR) {
         this.spr_u2031_ = new sprelba();
         this.spr_u2031_.spr_u201D_ = true;
      }
   }

   @Override
   public boolean spr_u258D__u3020_/* $VF was: spr▍〠 */() {
      return true;
   }

   @Override
   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException, sprftaa {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("surface3DChart", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      super.spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr);
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      Iterator a;
      Iterator iterator1 = a = super.spr_u201D_.iterator();

      while (iterator1.hasNext()) {
         sprssba ax = (sprssba)a.next();
         iterator1 = a;
         ax.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (super.spr_u203C_.size() != 3) {
         throw new sprftaa(sprrcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("kPgwOk(Lizh{&fhygcok"));
      }

      if (this.spr_u2026_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2026_);
      }

      for (Object __recoveredObject56 : super.spr_u201D_) { sprssba sprssba = (sprssba)__recoveredObject56;
         String s1 = sprbcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f<u!|'|1bed\u0006|'p0j");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = sprrcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\s}`nej");
         String s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
         if (!sprssba.spr_u00B6_) {
            sprebca.spr_u2584__u3020_/* $VF was: spr▄〠 */(sprssba, sprhfr, s);
         }
      }
   }

   @Override
   public void spr_u2527__u2539_(com.spire.presentation.packages.sprhfr arg0) throws com.spire.presentation.DocumentEditException, java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
      super.spr_u2527__u2539_((com.spire.presentation.packages.sprhfr)(arg0));
      java.lang.String recoveredValue0 = com.spire.presentation.packages.sprthca.spr_u201D_;
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue2 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      if (recoveredValue2 == null) {
         java.lang.String recoveredValue3 = "extLst";
         java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue5 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue3), (java.lang.String)(recoveredValue4));
         ((com.spire.presentation.packages.sprbsba)(this)).spr_u2026_ = recoveredValue5;
         com.spire.presentation.packages.sprwvn recoveredValue6 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprwvn)(recoveredValue6)).clear();
         java.lang.String recoveredValue7 = com.spire.presentation.packages.sprssba.spr_u201D_;
         java.lang.String recoveredValue8 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr[] recoveredValue9 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue7), (java.lang.String)(recoveredValue8));
         com.spire.presentation.packages.sprhfr[] recoveredValue10 = recoveredValue9;
         int recoveredValue11 = recoveredValue9.length;
         int recoveredValue12 = recoveredValue11;
         int recoveredValue13 = 0;
         int recoveredValue14 = (int)(recoveredValue13);
         int recoveredValue15 = (int)(0);
         looprecoveredValue16: while (true) {
            if (recoveredValue15 >= recoveredValue12) {
               com.spire.presentation.packages.sprhfr recoveredValue17 = ((com.spire.presentation.packages.sprbsba)(this)).spr_u2026_;
               if (recoveredValue17 == null) {
                  java.lang.String recoveredValue18 = com.spire.presentation.packages.sprelba.spr_u2031_;
                  java.lang.String recoveredValue19 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                  com.spire.presentation.packages.sprhfr recoveredValue20 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue18), (java.lang.String)(recoveredValue19));
                  if (recoveredValue20 == null) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprelba recoveredValue22 = new com.spire.presentation.packages.sprelba();
                     ((com.spire.presentation.packages.sprbsba)(this)).spr_u2031_ = recoveredValue22;
                     com.spire.presentation.packages.sprelba recoveredValue23 = ((com.spire.presentation.packages.sprbsba)(this)).spr_u2031_;
                     ((com.spire.presentation.packages.sprelba)(recoveredValue23)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                     return;
                  }
               } else {
                  java.lang.String recoveredValue24 = "\u007f<u!|'|1bed\u0006|'p0j";
                  java.lang.String recoveredValue25 = com.spire.presentation.packages.sprbcca.spr_u2156__u201C_((java.lang.String)(recoveredValue24));
                  java.lang.Object[] recoveredValue26 = new java.lang.Object[1];
                  java.lang.String recoveredValue27 = "\\s}`nej";
                  java.lang.String recoveredValue28 = com.spire.presentation.packages.sprrcba.spr_u2156__u201C_((java.lang.String)(recoveredValue27));
                  ((java.lang.Object[])(recoveredValue26))[0] = recoveredValue28;
                  java.lang.String recoveredValue29 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue25), (java.lang.Object[])(recoveredValue26));
                  java.lang.String recoveredValue30 = recoveredValue29;
                  com.spire.presentation.packages.sprhfr recoveredValue31 = ((com.spire.presentation.packages.sprbsba)(this)).spr_u2026_;
                  com.spire.presentation.packages.sprwvn recoveredValue32 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprebca.spr_u21A1__u3027_((com.spire.presentation.packages.sprhfr)(recoveredValue31), (java.lang.String)(recoveredValue30), (com.spire.presentation.packages.spreoba)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue32));
                  java.lang.String recoveredValue33 = com.spire.presentation.packages.sprelba.spr_u2031_;
                  java.lang.String recoveredValue34 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                  com.spire.presentation.packages.sprhfr recoveredValue35 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue33), (java.lang.String)(recoveredValue34));
                  if (recoveredValue35 == null) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprelba recoveredValue37 = new com.spire.presentation.packages.sprelba();
                     ((com.spire.presentation.packages.sprbsba)(this)).spr_u2031_ = recoveredValue37;
                     com.spire.presentation.packages.sprelba recoveredValue38 = ((com.spire.presentation.packages.sprbsba)(this)).spr_u2031_;
                     ((com.spire.presentation.packages.sprelba)(recoveredValue38)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                     return;
                  }
               }
            } else {
               com.spire.presentation.packages.sprhfr recoveredValue39 = recoveredValue10[recoveredValue14];
               com.spire.presentation.packages.sprhfr recoveredValue40 = recoveredValue39;
               com.spire.presentation.packages.sprssba recoveredValue42 = new com.spire.presentation.packages.sprssba();
               com.spire.presentation.packages.sprssba recoveredValue43 = recoveredValue42;
               ((com.spire.presentation.packages.sprssba)(recoveredValue43)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue40));
               ((com.spire.presentation.packages.sprjtba)(recoveredValue42)).spr_u203C_ = this;
               int recoveredValue44 = recoveredValue14 + (1);
               com.spire.presentation.packages.sprwvn recoveredValue45 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
               int recoveredValue46 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue45), (java.lang.Object)(recoveredValue43));
               int recoveredValue47 = (int)(recoveredValue44);
               int recoveredValue48 = (int)(recoveredValue44);
               recoveredValue14 = recoveredValue47;
               recoveredValue15 = recoveredValue48;
               continue looprecoveredValue16;
            }
         }
      } else {
         com.spire.presentation.packages.sprthca recoveredValue50 = new com.spire.presentation.packages.sprthca();
         ((com.spire.presentation.packages.sprbsba)(this)).spr_u201D_ = recoveredValue50;
         com.spire.presentation.packages.sprthca recoveredValue51 = ((com.spire.presentation.packages.sprbsba)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprthca)(recoveredValue51)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
         java.lang.String recoveredValue52 = "extLst";
         java.lang.String recoveredValue53 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue54 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue52), (java.lang.String)(recoveredValue53));
         ((com.spire.presentation.packages.sprbsba)(this)).spr_u2026_ = recoveredValue54;
         com.spire.presentation.packages.sprwvn recoveredValue55 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprwvn)(recoveredValue55)).clear();
         java.lang.String recoveredValue56 = com.spire.presentation.packages.sprssba.spr_u201D_;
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
               com.spire.presentation.packages.sprhfr recoveredValue66 = ((com.spire.presentation.packages.sprbsba)(this)).spr_u2026_;
               if (recoveredValue66 == null) {
                  java.lang.String recoveredValue67 = com.spire.presentation.packages.sprelba.spr_u2031_;
                  java.lang.String recoveredValue68 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                  com.spire.presentation.packages.sprhfr recoveredValue69 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue67), (java.lang.String)(recoveredValue68));
                  if (recoveredValue69 == null) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprelba recoveredValue71 = new com.spire.presentation.packages.sprelba();
                     ((com.spire.presentation.packages.sprbsba)(this)).spr_u2031_ = recoveredValue71;
                     com.spire.presentation.packages.sprelba recoveredValue72 = ((com.spire.presentation.packages.sprbsba)(this)).spr_u2031_;
                     ((com.spire.presentation.packages.sprelba)(recoveredValue72)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                     return;
                  }
               } else {
                  java.lang.String recoveredValue73 = "\u007f<u!|'|1bed\u0006|'p0j";
                  java.lang.String recoveredValue74 = com.spire.presentation.packages.sprbcca.spr_u2156__u201C_((java.lang.String)(recoveredValue73));
                  java.lang.Object[] recoveredValue75 = new java.lang.Object[1];
                  java.lang.String recoveredValue76 = "\\s}`nej";
                  java.lang.String recoveredValue77 = com.spire.presentation.packages.sprrcba.spr_u2156__u201C_((java.lang.String)(recoveredValue76));
                  ((java.lang.Object[])(recoveredValue75))[0] = recoveredValue77;
                  java.lang.String recoveredValue78 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue74), (java.lang.Object[])(recoveredValue75));
                  java.lang.String recoveredValue79 = recoveredValue78;
                  com.spire.presentation.packages.sprhfr recoveredValue80 = ((com.spire.presentation.packages.sprbsba)(this)).spr_u2026_;
                  com.spire.presentation.packages.sprwvn recoveredValue81 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprebca.spr_u21A1__u3027_((com.spire.presentation.packages.sprhfr)(recoveredValue80), (java.lang.String)(recoveredValue79), (com.spire.presentation.packages.spreoba)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue81));
                  java.lang.String recoveredValue82 = com.spire.presentation.packages.sprelba.spr_u2031_;
                  java.lang.String recoveredValue83 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                  com.spire.presentation.packages.sprhfr recoveredValue84 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue82), (java.lang.String)(recoveredValue83));
                  if (recoveredValue84 == null) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprelba recoveredValue86 = new com.spire.presentation.packages.sprelba();
                     ((com.spire.presentation.packages.sprbsba)(this)).spr_u2031_ = recoveredValue86;
                     com.spire.presentation.packages.sprelba recoveredValue87 = ((com.spire.presentation.packages.sprbsba)(this)).spr_u2031_;
                     ((com.spire.presentation.packages.sprelba)(recoveredValue87)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                     return;
                  }
               }
            } else {
               com.spire.presentation.packages.sprhfr recoveredValue88 = recoveredValue59[recoveredValue63];
               com.spire.presentation.packages.sprhfr recoveredValue89 = recoveredValue88;
               com.spire.presentation.packages.sprssba recoveredValue91 = new com.spire.presentation.packages.sprssba();
               com.spire.presentation.packages.sprssba recoveredValue92 = recoveredValue91;
               ((com.spire.presentation.packages.sprssba)(recoveredValue92)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue89));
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
   }

   @Override
   public ChartType spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2031_ != null && this.spr_u2031_.spr_u201D_ ? ChartType.SURFACE_3_D_NO_COLOR : ChartType.SURFACE_3_D;
   }

   @Override
   public sprjtba spr_u203C__u3027_/* $VF was: spr‼〧 */() {
      sprssba sprssba = new sprssba();
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(((spreoba)this).spr_u201D_, sprssba);
      return sprssba;
   }
}
