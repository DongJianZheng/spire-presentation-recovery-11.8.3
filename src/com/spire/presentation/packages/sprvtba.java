package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.charts.ChartMarkerType;
import com.spire.presentation.charts.ChartType;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprvtba extends spreoba {
   public sprhfr spr_u203C_;
   public sprtrba spr_u201D_;
   public static final String spr_u2031_ = "scatterChart";

   @Override
   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException, sprftaa {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("scatterChart", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      super.spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr);
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      Iterator a;
      Iterator iterator1 = a = super.spr_u201D_.iterator();

      while (iterator1.hasNext()) {
         sprpuba ax = (sprpuba)a.next();
         iterator1 = a;
         ax.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u203C_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u203C_);
      }

      for (Object __recoveredObject39 : super.spr_u201D_) { sprpuba sprpuba = (sprpuba)__recoveredObject39;
         String s1 = sprqgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004q\u000el\u0007j\u0007|\u0019(\u001fK\u0007j\u000b}\u0011");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = sprnvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rA?V*G,");
         String s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
         if (!sprpuba.spr_u00B6_) {
            sprebca.spr_u2584__u3020_/* $VF was: spr▄〠 */(sprpuba, sprhfr, s);
         }
      }
   }

   @Override
   public void spr_u253D__u3020_/* $VF was: spr┽〠 */(ChartType charttype, sprgpba sprgpba) {
      if (charttype == ChartType.SCATTER_MARKERS) {
         this.spr_u201D_ = new sprtrba();
         this.spr_u201D_.spr_u201D_ = sprwpba.spr_u2026_;
      }

      if (charttype == ChartType.SCATTER_SMOOTH_LINES_AND_MARKERS) {
         this.spr_u201D_ = new sprtrba();
         this.spr_u201D_.spr_u201D_ = sprwpba.spr_u2019_;
         Iterator a;
         Iterator iterator5 = a = super.spr_u201D_.iterator();

         while (iterator5.hasNext()) {
            sprpuba ax = (sprpuba)a.next();
            iterator5 = a;
            ax.spr_u2019_ = new sprhpba();
            ax.spr_u2019_.spr_u2031_ = true;
         }
      }

      if (charttype == ChartType.SCATTER_SMOOTH_LINES) {
         this.spr_u201D_ = new sprtrba();
         this.spr_u201D_.spr_u201D_ = sprwpba.spr_u2019_;
         Iterator iterator1;
         Iterator iterator3 = iterator1 = super.spr_u201D_.iterator();

         while (iterator3.hasNext()) {
            sprpuba sprpubax = (sprpuba)iterator1.next();
            iterator3 = iterator1;
            sprpubax.spr_u2019_ = new sprhpba();
            sprpubax.spr_u2019_.spr_u2031_ = true;
            sprpubax.spr_u00AE_.spr_u201D_ = new sprqpba();
            sprpubax.spr_u00AE_.spr_u201D_.spr_u201D_ = ChartMarkerType.NONE;
         }
      }

      if (charttype == ChartType.SCATTER_STRAIGHT_LINES_AND_MARKERS) {
         this.spr_u201D_ = new sprtrba();
         this.spr_u201D_.spr_u201D_ = sprwpba.spr_u2026_;
      }

      if (charttype == ChartType.SCATTER_STRAIGHT_LINES) {
         this.spr_u201D_ = new sprtrba();
         this.spr_u201D_.spr_u201D_ = sprwpba.spr_u2026_;
         Iterator iterator2;
         Iterator iterator4 = iterator2 = super.spr_u201D_.iterator();

         while (iterator4.hasNext()) {
            sprpuba sprpuba;
            if ((sprpuba = (sprpuba)iterator2.next()).spr_u232D__u3027_/* $VF was: spr⌭〧 */() != null && sprpuba.spr_u00AE_.spr_u203C_ != null) {
               iterator4 = iterator2;
            } else {
               sprpuba.spr_u00AE_ = new sprxrba();
               sprpuba.spr_u00AE_.spr_u201D_ = new sprqpba();
               sprpuba.spr_u00AE_.spr_u201D_.spr_u201D_ = ChartMarkerType.NONE;
               iterator4 = iterator2;
            }
         }
      }
   }

   @Override
   public sprjtba spr_u203C__u3027_/* $VF was: spr‼〧 */() {
      sprpuba sprpuba = new sprpuba();
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(((spreoba)this).spr_u201D_, sprpuba);
      return sprpuba;
   }

   @Override
   public void spr_u2510__u00B6_/* $VF was: spr┐¶ */(boolean i) {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = new sprooba();
      }

      this.spr_u2020_.spr_u201D_ = (boolean)i;
   }

   @Override
   public boolean spr_u257F__u00B6_/* $VF was: spr╿¶ */() {
      return this.spr_u2020_ == null ? false : this.spr_u2020_.spr_u201D_;
   }

   @Override
   public ChartType spr_u2583_/* $VF was: spr▃ */() {
      if (this.spr_u201D_.spr_u201D_ == sprwpba.spr_u2026_) {
         if (super.spr_u201D_ == null || super.spr_u201D_.size() == 0) {
            return ChartType.SCATTER_SMOOTH_LINES_AND_MARKERS;
         } else if (((sprpuba)super.spr_u201D_.get(0)).spr_u00AE_.spr_u201D_ != null && ((sprpuba)super.spr_u201D_.get(0)).spr_u00AE_.spr_u201D_.spr_u201D_ == ChartMarkerType.NONE) {
            return ChartType.SCATTER_STRAIGHT_LINES;
         } else {
            return ((sprpuba)super.spr_u201D_.get(0)).spr_u00A9_ != null ? ChartType.SCATTER_MARKERS : ChartType.SCATTER_STRAIGHT_LINES_AND_MARKERS;
         }
      } else {
         return ((sprpuba)super.spr_u201D_.get(0)).spr_u00AE_.spr_u201D_ != null && ((sprpuba)super.spr_u201D_.get(0)).spr_u00AE_.spr_u201D_.spr_u201D_ == ChartMarkerType.NONE
            ? ChartType.SCATTER_SMOOTH_LINES
            : ChartType.SCATTER_SMOOTH_LINES_AND_MARKERS;
      }
   }

   @Override
   public void spr_u2527__u2539_(com.spire.presentation.packages.sprhfr arg0) throws com.spire.presentation.DocumentEditException, java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
      java.lang.String recoveredValue0 = "extLst";
      super.spr_u2527__u2539_((com.spire.presentation.packages.sprhfr)(arg0));
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue2 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      ((com.spire.presentation.packages.sprvtba)(this)).spr_u203C_ = recoveredValue2;
      java.lang.String recoveredValue3 = com.spire.presentation.packages.sprtrba.spr_u203C_;
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue5 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue3), (java.lang.String)(recoveredValue4));
      if (recoveredValue5 == null) {
         com.spire.presentation.packages.sprwvn recoveredValue6 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprwvn)(recoveredValue6)).clear();
         java.lang.String recoveredValue7 = com.spire.presentation.packages.sprpuba.spr_u2020_;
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
               com.spire.presentation.packages.sprhfr recoveredValue17 = ((com.spire.presentation.packages.sprvtba)(this)).spr_u203C_;
               if (recoveredValue17 == null) {
                  java.lang.String recoveredValue18 = com.spire.presentation.packages.sprooba.spr_u2031_;
                  java.lang.String recoveredValue19 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                  com.spire.presentation.packages.sprhfr recoveredValue20 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue18), (java.lang.String)(recoveredValue19));
                  if (recoveredValue20 == null) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprooba recoveredValue22 = new com.spire.presentation.packages.sprooba();
                     ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue22;
                     com.spire.presentation.packages.sprooba recoveredValue23 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                     ((com.spire.presentation.packages.sprooba)(recoveredValue23)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                     return;
                  }
               } else {
                  java.lang.String recoveredValue24 = "\u0004q\u000el\u0007j\u0007|\u0019(\u001fK\u0007j\u000b}\u0011";
                  java.lang.String recoveredValue25 = com.spire.presentation.packages.sprqgo.spr_u2156__u201C_((java.lang.String)(recoveredValue24));
                  java.lang.Object[] recoveredValue26 = new java.lang.Object[1];
                  java.lang.String recoveredValue27 = "\rA?V*G,";
                  java.lang.String recoveredValue28 = com.spire.presentation.packages.sprnvc.spr_u2156__u201C_((java.lang.String)(recoveredValue27));
                  ((java.lang.Object[])(recoveredValue26))[0] = recoveredValue28;
                  java.lang.String recoveredValue29 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue25), (java.lang.Object[])(recoveredValue26));
                  java.lang.String recoveredValue30 = recoveredValue29;
                  com.spire.presentation.packages.sprhfr recoveredValue31 = ((com.spire.presentation.packages.sprvtba)(this)).spr_u203C_;
                  com.spire.presentation.packages.sprwvn recoveredValue32 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprebca.spr_u21A1__u3027_((com.spire.presentation.packages.sprhfr)(recoveredValue31), (java.lang.String)(recoveredValue30), (com.spire.presentation.packages.spreoba)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue32));
                  java.lang.String recoveredValue33 = com.spire.presentation.packages.sprooba.spr_u2031_;
                  java.lang.String recoveredValue34 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                  com.spire.presentation.packages.sprhfr recoveredValue35 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue33), (java.lang.String)(recoveredValue34));
                  if (recoveredValue35 == null) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprooba recoveredValue37 = new com.spire.presentation.packages.sprooba();
                     ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue37;
                     com.spire.presentation.packages.sprooba recoveredValue38 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                     ((com.spire.presentation.packages.sprooba)(recoveredValue38)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                     return;
                  }
               }
            } else {
               com.spire.presentation.packages.sprhfr recoveredValue39 = recoveredValue10[recoveredValue14];
               com.spire.presentation.packages.sprhfr recoveredValue40 = recoveredValue39;
               com.spire.presentation.packages.sprpuba recoveredValue42 = new com.spire.presentation.packages.sprpuba();
               com.spire.presentation.packages.sprpuba recoveredValue43 = recoveredValue42;
               ((com.spire.presentation.packages.sprpuba)(recoveredValue43)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue40));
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
         com.spire.presentation.packages.sprtrba recoveredValue50 = new com.spire.presentation.packages.sprtrba();
         ((com.spire.presentation.packages.sprvtba)(this)).spr_u201D_ = recoveredValue50;
         com.spire.presentation.packages.sprtrba recoveredValue51 = ((com.spire.presentation.packages.sprvtba)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprtrba)(recoveredValue51)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
         com.spire.presentation.packages.sprwvn recoveredValue52 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprwvn)(recoveredValue52)).clear();
         java.lang.String recoveredValue53 = com.spire.presentation.packages.sprpuba.spr_u2020_;
         java.lang.String recoveredValue54 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr[] recoveredValue55 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue53), (java.lang.String)(recoveredValue54));
         com.spire.presentation.packages.sprhfr[] recoveredValue56 = recoveredValue55;
         int recoveredValue57 = recoveredValue55.length;
         int recoveredValue58 = recoveredValue57;
         int recoveredValue59 = 0;
         int recoveredValue60 = (int)(recoveredValue59);
         int recoveredValue61 = (int)(0);
         looprecoveredValue62: while (true) {
            if (recoveredValue61 >= recoveredValue58) {
               com.spire.presentation.packages.sprhfr recoveredValue63 = ((com.spire.presentation.packages.sprvtba)(this)).spr_u203C_;
               if (recoveredValue63 == null) {
                  java.lang.String recoveredValue64 = com.spire.presentation.packages.sprooba.spr_u2031_;
                  java.lang.String recoveredValue65 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                  com.spire.presentation.packages.sprhfr recoveredValue66 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue64), (java.lang.String)(recoveredValue65));
                  if (recoveredValue66 == null) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprooba recoveredValue68 = new com.spire.presentation.packages.sprooba();
                     ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue68;
                     com.spire.presentation.packages.sprooba recoveredValue69 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                     ((com.spire.presentation.packages.sprooba)(recoveredValue69)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                     return;
                  }
               } else {
                  java.lang.String recoveredValue70 = "\u0004q\u000el\u0007j\u0007|\u0019(\u001fK\u0007j\u000b}\u0011";
                  java.lang.String recoveredValue71 = com.spire.presentation.packages.sprqgo.spr_u2156__u201C_((java.lang.String)(recoveredValue70));
                  java.lang.Object[] recoveredValue72 = new java.lang.Object[1];
                  java.lang.String recoveredValue73 = "\rA?V*G,";
                  java.lang.String recoveredValue74 = com.spire.presentation.packages.sprnvc.spr_u2156__u201C_((java.lang.String)(recoveredValue73));
                  ((java.lang.Object[])(recoveredValue72))[0] = recoveredValue74;
                  java.lang.String recoveredValue75 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue71), (java.lang.Object[])(recoveredValue72));
                  java.lang.String recoveredValue76 = recoveredValue75;
                  com.spire.presentation.packages.sprhfr recoveredValue77 = ((com.spire.presentation.packages.sprvtba)(this)).spr_u203C_;
                  com.spire.presentation.packages.sprwvn recoveredValue78 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprebca.spr_u21A1__u3027_((com.spire.presentation.packages.sprhfr)(recoveredValue77), (java.lang.String)(recoveredValue76), (com.spire.presentation.packages.spreoba)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue78));
                  java.lang.String recoveredValue79 = com.spire.presentation.packages.sprooba.spr_u2031_;
                  java.lang.String recoveredValue80 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
                  com.spire.presentation.packages.sprhfr recoveredValue81 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue79), (java.lang.String)(recoveredValue80));
                  if (recoveredValue81 == null) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprooba recoveredValue83 = new com.spire.presentation.packages.sprooba();
                     ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue83;
                     com.spire.presentation.packages.sprooba recoveredValue84 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                     ((com.spire.presentation.packages.sprooba)(recoveredValue84)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                     return;
                  }
               }
            } else {
               com.spire.presentation.packages.sprhfr recoveredValue85 = recoveredValue56[recoveredValue60];
               com.spire.presentation.packages.sprhfr recoveredValue86 = recoveredValue85;
               com.spire.presentation.packages.sprpuba recoveredValue88 = new com.spire.presentation.packages.sprpuba();
               com.spire.presentation.packages.sprpuba recoveredValue89 = recoveredValue88;
               ((com.spire.presentation.packages.sprpuba)(recoveredValue89)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue86));
               ((com.spire.presentation.packages.sprjtba)(recoveredValue88)).spr_u203C_ = this;
               int recoveredValue90 = recoveredValue60 + (1);
               com.spire.presentation.packages.sprwvn recoveredValue91 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
               int recoveredValue92 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue91), (java.lang.Object)(recoveredValue89));
               int recoveredValue93 = (int)(recoveredValue90);
               int recoveredValue94 = (int)(recoveredValue90);
               recoveredValue60 = recoveredValue93;
               recoveredValue61 = recoveredValue94;
               continue looprecoveredValue62;
            }
         }
      }
   }
}
