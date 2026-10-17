package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.DocumentEditException;
import com.spire.presentation.Presentation;
import com.spire.presentation.charts.ChartType;
import java.lang.reflect.InvocationTargetException;

public class sprztba extends spreoba implements sprzia {
   public static final String spr_u00B6_ = "barChart";
   private boolean spr_u201C_ ;
   public sprzxba spr_u2018_;
   public sprfuba spr_u2026_;
   public sprkgca spr_u2020_;
   public sprhfr spr_u2026_hfr;
   public sprsvba spr_u203C_;
   public sprleca spr_u201D_;
   public sprkxba spr_u2031_;

   @Override
   public void spr_u2511__u00B6_/* $VF was: spr┑¶ */(int i) {
      (this.spr_u203C_ = new sprsvba()).spr_u2031_ = i;
   }

   @Override
   public ActiveSlide getSlide() throws Exception {
      return null;
   }

   @Override
   public int spr_u232E__u00B6_/* $VF was: spr⌮¶ */() {
      return this.spr_u2018_ != null ? this.spr_u2018_.spr_u201D_ : 150;
   }

   @Override
   public void spr_u253E__u00A7_/* $VF was: spr┾§ */(int i) {
      (this.spr_u2018_ = new sprzxba()).spr_u201D_ = i;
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
   public sprfuba spr_u3027__u3020_/* $VF was: spr〧〠 */() {
      return this.spr_u2026_;
   }

   @Override
   public boolean spr_u2326__u3020_/* $VF was: spr⌦〠 */() {
      return this.spr_u201C_;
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
   public void spr_u251F__u3020_/* $VF was: spr┟〠 */(sprfuba sprfuba) {
      this.spr_u2026_ = sprfuba;
   }

   @Override
   public ChartType spr_u2583_/* $VF was: spr▃ */() {
      if (this.spr_u201D_.spr_u203C_ == spriaca.spr_u201D_) {
         if (this.spr_u2020_.spr_u201D_ == sprtzba.spr_u2031_ || this.spr_u2020_.spr_u201D_ == sprtzba.spr_u2020_) {
            return ChartType.BAR_CLUSTERED;
         }

         if (this.spr_u2020_.spr_u201D_ == sprtzba.spr_u203C_) {
            return ChartType.BAR_STACKED;
         }

         if (this.spr_u2020_.spr_u201D_ == sprtzba.spr_u2026_) {
            return ChartType.BAR_100_PERCENT_STACKED;
         }
      }

      if (this.spr_u201D_.spr_u203C_ == spriaca.spr_u2031_) {
         if (this.spr_u2020_.spr_u201D_ == sprtzba.spr_u2031_ || this.spr_u2020_.spr_u201D_ == sprtzba.spr_u2020_) {
            return ChartType.COLUMN_CLUSTERED;
         }

         if (this.spr_u2020_.spr_u201D_ == sprtzba.spr_u203C_) {
            return ChartType.COLUMN_STACKED;
         }

         if (this.spr_u2020_.spr_u201D_ == sprtzba.spr_u2026_) {
            return ChartType.COLUMN_100_PERCENT_STACKED;
         }
      }

      return ChartType.BAR_CLUSTERED;
   }

   @Override
   public void spr_u203B__u253A_(com.spire.presentation.packages.sprhfr arg0) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
      java.lang.String recoveredValue0 = "barChart";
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
      com.spire.presentation.packages.sprleca recoveredValue8 = ((com.spire.presentation.packages.sprztba)(this)).spr_u201D_;
      joinrecoveredValue9: {
if (recoveredValue8 == null) {
         
         break joinrecoveredValue9;
      } else {
         com.spire.presentation.packages.sprleca recoveredValue11 = ((com.spire.presentation.packages.sprztba)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprleca)(recoveredValue11)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue3));
         
         break joinrecoveredValue9;
      }
      }
      com.spire.presentation.packages.sprkgca recoveredValue13 = ((com.spire.presentation.packages.sprztba)(this)).spr_u2020_;
      joinrecoveredValue14: {
if (recoveredValue13 == null) {
         
         break joinrecoveredValue14;
      } else {
         com.spire.presentation.packages.sprkgca recoveredValue16 = ((com.spire.presentation.packages.sprztba)(this)).spr_u2020_;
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
            com.spire.presentation.packages.sprzxba recoveredValue28 = ((com.spire.presentation.packages.sprztba)(this)).spr_u2018_;
            joinrecoveredValue29: {
      if (recoveredValue28 == null) {
               
               break joinrecoveredValue29;
            } else {
               com.spire.presentation.packages.sprzxba recoveredValue31 = ((com.spire.presentation.packages.sprztba)(this)).spr_u2018_;
               ((com.spire.presentation.packages.sprzxba)(recoveredValue31)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue3));
               
               break joinrecoveredValue29;
            }
            }
            com.spire.presentation.packages.sprsvba recoveredValue33 = ((com.spire.presentation.packages.sprztba)(this)).spr_u203C_;
            joinrecoveredValue34: {
      if (recoveredValue33 == null) {
               
               break joinrecoveredValue34;
            } else {
               com.spire.presentation.packages.sprsvba recoveredValue36 = ((com.spire.presentation.packages.sprztba)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprsvba)(recoveredValue36)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue3));
               
               break joinrecoveredValue34;
            }
            }
            boolean recoveredValue38 = ((com.spire.presentation.packages.sprztba)(this)).spr_u201C_;
            joinrecoveredValue39: {
      if ((recoveredValue38 ? 1 : 0) == 0) {
               
               break joinrecoveredValue39;
            } else {
               com.spire.presentation.packages.sprfuba recoveredValue41 = ((com.spire.presentation.packages.sprztba)(this)).spr_u2026_;
               joinrecoveredValue42: {
         if (recoveredValue41 != null) {
                  
                  break joinrecoveredValue42;
               } else {
                  com.spire.presentation.packages.sprfuba recoveredValue45 = new com.spire.presentation.packages.sprfuba((com.spire.presentation.packages.sprzia)(this));
                  ((com.spire.presentation.packages.sprztba)(this)).spr_u2026_ = recoveredValue45;
                  
                  break joinrecoveredValue42;
               }
               }
               com.spire.presentation.packages.sprfuba recoveredValue47 = ((com.spire.presentation.packages.sprztba)(this)).spr_u2026_;
               ((com.spire.presentation.packages.sprfuba)(recoveredValue47)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue3));
               
               break joinrecoveredValue39;
            }
            }
            com.spire.presentation.packages.sprhfr recoveredValue49 = ((com.spire.presentation.packages.sprztba)(this)).spr_u2026_hfr;
            joinrecoveredValue50: {
      if (recoveredValue49 == null) {
               
               break joinrecoveredValue50;
            } else {
               com.spire.presentation.packages.sprhfr recoveredValue52 = ((com.spire.presentation.packages.sprztba)(this)).spr_u2026_hfr;
               com.spire.presentation.packages.sprkgr recoveredValue53 = ((com.spire.presentation.packages.sprhfr)(recoveredValue3)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue52));
               
               break joinrecoveredValue50;
            }
            }
            com.spire.presentation.packages.sprwvn recoveredValue55 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
            java.util.Iterator recoveredValue56 = ((java.lang.Iterable)(recoveredValue55)).iterator();
            java.util.Iterator recoveredValue57 = recoveredValue56;
            looprecoveredValue58: while (true) {
               boolean recoveredValue59 = ((java.util.Iterator)(recoveredValue57)).hasNext();
               if ((recoveredValue59 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue60 = ((java.util.Iterator)(recoveredValue57)).next();
                  com.spire.presentation.packages.sprldca recoveredValue61 = (com.spire.presentation.packages.sprldca)((java.lang.Object)(recoveredValue60));
                  com.spire.presentation.packages.sprldca recoveredValue62 = recoveredValue61;
                  java.lang.String recoveredValue63 = "]vWk^m^{@/FL^mRzH";
                  java.lang.String recoveredValue64 = com.spire.presentation.packages.sprgeh.spr_u2156__u201C_((java.lang.String)(recoveredValue63));
                  java.lang.Object[] recoveredValue65 = new java.lang.Object[1];
                  java.lang.String recoveredValue66 = "\u0014=$";
                  java.lang.String recoveredValue67 = com.spire.presentation.packages.sprhsd.spr_u2156__u201C_((java.lang.String)(recoveredValue66));
                  ((java.lang.Object[])(recoveredValue65))[0] = recoveredValue67;
                  java.lang.String recoveredValue68 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue64), (java.lang.Object[])(recoveredValue65));
                  java.lang.String recoveredValue69 = recoveredValue68;
                  boolean recoveredValue70 = ((com.spire.presentation.packages.sprjtba)(recoveredValue62)).spr_u00B6_;
                  if ((recoveredValue70 ? 1 : 0) != 0) {
                     continue looprecoveredValue58;
                  } else {
                     com.spire.presentation.packages.sprebca.spr_u2584__u3020_((com.spire.presentation.packages.sprjtba)(recoveredValue62), (com.spire.presentation.packages.sprhfr)(recoveredValue3), (java.lang.String)(recoveredValue69));
                     continue looprecoveredValue58;
                  }
               }
            }
         } else {
            java.lang.Object recoveredValue71 = ((java.util.Iterator)(recoveredValue25)).next();
            com.spire.presentation.packages.sprldca recoveredValue72 = (com.spire.presentation.packages.sprldca)((java.lang.Object)(recoveredValue71));
            com.spire.presentation.packages.sprldca recoveredValue73 = recoveredValue72;
            tryExitrecoveredValue74: {
      try {
               ((com.spire.presentation.packages.sprldca)(recoveredValue73)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue3));
               
               break tryExitrecoveredValue74;
            } catch (com.spire.presentation.packages.sprftaa recoveredValue76) {
               ((com.spire.presentation.packages.sprftaa)(recoveredValue76)).printStackTrace();
               continue looprecoveredValue26;
            }
            }
            continue looprecoveredValue26;
         }
      }
   }

   @Override
   public sprjtba spr_u203C__u3027_/* $VF was: spr‼〧 */() {
      sprldca sprldca = new sprldca();
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(((spreoba)this).spr_u201D_, sprldca);
      return sprldca;
   }

   @Override
   public int spr_u2542__u00A7_/* $VF was: spr╂§ */() {
      return this.spr_u203C_ != null ? this.spr_u203C_.spr_u2031_ : 0;
   }

   @Override
   public Presentation getPresentation() throws Exception {
      return null;
   }

   @Override
   public void spr_u2525__u3027_/* $VF was: spr┥〧 */(boolean i) {
      this.spr_u201C_ = (boolean)i;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u253D__u3020_/* $VF was: spr┽〠 */(ChartType charttype, sprgpba sprgpba) {
      this.spr_u201D_ = new sprleca();
      this.spr_u2020_ = new sprkgca();
      switch (sprklba.spr_u2031_[charttype.ordinal()]) {
         case 1:

            this.spr_u201D_.spr_u203C_ = spriaca.spr_u201D_;
            this.spr_u2020_.spr_u201D_ = sprtzba.spr_u2031_;
            return;
         case 2:
            this.spr_u201D_.spr_u203C_ = spriaca.spr_u201D_;
            this.spr_u2020_.spr_u201D_ = sprtzba.spr_u203C_;
            return;
         case 3:
            this.spr_u201D_.spr_u203C_ = spriaca.spr_u201D_;
            this.spr_u2020_.spr_u201D_ = sprtzba.spr_u2026_;
            return;
         case 4:
            this.spr_u201D_.spr_u203C_ = spriaca.spr_u2031_;
            this.spr_u2020_.spr_u201D_ = sprtzba.spr_u2031_;
            return;
         case 5:
            this.spr_u201D_.spr_u203C_ = spriaca.spr_u2031_;
            this.spr_u2020_.spr_u201D_ = sprtzba.spr_u203C_;
            return;
         case 6:
            this.spr_u201D_.spr_u203C_ = spriaca.spr_u2031_;
            this.spr_u2020_.spr_u201D_ = sprtzba.spr_u2026_;
      }
   }

   @Override
   public boolean spr_u25A7__u3020_/* $VF was: spr▧〠 */() {
      return true;
   }

   @Override
   public void spr_u2527__u2539_(com.spire.presentation.packages.sprhfr arg0) {
      tryExitrecoveredValue0: {
try {
         super.spr_u2527__u2539_((com.spire.presentation.packages.sprhfr)(arg0));
         
         break tryExitrecoveredValue0;
      } catch (java.lang.reflect.InvocationTargetException recoveredValue2) {
         ((java.lang.reflect.InvocationTargetException)(recoveredValue2)).printStackTrace();
         
         break tryExitrecoveredValue0;
      } catch (com.spire.presentation.DocumentEditException recoveredValue4) {
         ((com.spire.presentation.DocumentEditException)(recoveredValue4)).printStackTrace();
         
         break tryExitrecoveredValue0;
      } catch (java.lang.InstantiationException recoveredValue6) {
         ((java.lang.InstantiationException)(recoveredValue6)).printStackTrace();
         
         break tryExitrecoveredValue0;
      } catch (java.lang.IllegalAccessException recoveredValue8) {
         ((java.lang.IllegalAccessException)(recoveredValue8)).printStackTrace();
         
         break tryExitrecoveredValue0;
      }
      }
      java.lang.String recoveredValue10 = "extLst";
      java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue12 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue10), (java.lang.String)(recoveredValue11));
      ((com.spire.presentation.packages.sprztba)(this)).spr_u2026_hfr = recoveredValue12;
      java.lang.String recoveredValue13 = com.spire.presentation.packages.sprzxba.spr_u2031_;
      java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue15 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue13), (java.lang.String)(recoveredValue14));
      joinrecoveredValue16: {
if (recoveredValue15 == null) {
         
         break joinrecoveredValue16;
      } else {
         com.spire.presentation.packages.sprzxba recoveredValue19 = new com.spire.presentation.packages.sprzxba();
         ((com.spire.presentation.packages.sprztba)(this)).spr_u2018_ = recoveredValue19;
         com.spire.presentation.packages.sprzxba recoveredValue20 = ((com.spire.presentation.packages.sprztba)(this)).spr_u2018_;
         ((com.spire.presentation.packages.sprzxba)(recoveredValue20)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
         
         break joinrecoveredValue16;
      }
      }
      java.lang.String recoveredValue22 = com.spire.presentation.packages.sprkgca.spr_u2031_;
      java.lang.String recoveredValue23 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue24 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue22), (java.lang.String)(recoveredValue23));
      joinrecoveredValue25: {
if (recoveredValue24 == null) {
         
         break joinrecoveredValue25;
      } else {
         com.spire.presentation.packages.sprkgca recoveredValue28 = new com.spire.presentation.packages.sprkgca();
         ((com.spire.presentation.packages.sprztba)(this)).spr_u2020_ = recoveredValue28;
         com.spire.presentation.packages.sprkgca recoveredValue29 = ((com.spire.presentation.packages.sprztba)(this)).spr_u2020_;
         ((com.spire.presentation.packages.sprkgca)(recoveredValue29)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
         
         break joinrecoveredValue25;
      }
      }
      java.lang.String recoveredValue31 = com.spire.presentation.packages.sprsvba.spr_u201D_;
      java.lang.String recoveredValue32 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue33 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue31), (java.lang.String)(recoveredValue32));
      joinrecoveredValue34: {
if (recoveredValue33 == null) {
         
         break joinrecoveredValue34;
      } else {
         com.spire.presentation.packages.sprsvba recoveredValue37 = new com.spire.presentation.packages.sprsvba();
         ((com.spire.presentation.packages.sprztba)(this)).spr_u203C_ = recoveredValue37;
         com.spire.presentation.packages.sprsvba recoveredValue38 = ((com.spire.presentation.packages.sprztba)(this)).spr_u203C_;
         ((com.spire.presentation.packages.sprsvba)(recoveredValue38)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
         
         break joinrecoveredValue34;
      }
      }
      java.lang.String recoveredValue40 = com.spire.presentation.packages.sprkxba.spr_u203C_;
      java.lang.String recoveredValue41 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue42 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue40), (java.lang.String)(recoveredValue41));
      joinrecoveredValue43: {
if (recoveredValue42 == null) {
         
         break joinrecoveredValue43;
      } else {
         com.spire.presentation.packages.sprkxba recoveredValue46 = new com.spire.presentation.packages.sprkxba();
         ((com.spire.presentation.packages.sprztba)(this)).spr_u2031_ = recoveredValue46;
         com.spire.presentation.packages.sprkxba recoveredValue47 = ((com.spire.presentation.packages.sprztba)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprkxba)(recoveredValue47)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
         
         break joinrecoveredValue43;
      }
      }
      com.spire.presentation.packages.sprwvn recoveredValue49 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
      ((com.spire.presentation.packages.sprwvn)(recoveredValue49)).clear();
      java.lang.String recoveredValue50 = com.spire.presentation.packages.sprldca.spr_u201C_;
      java.lang.String recoveredValue51 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr[] recoveredValue52 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue50), (java.lang.String)(recoveredValue51));
      com.spire.presentation.packages.sprhfr[] recoveredValue53 = recoveredValue52;
      com.spire.presentation.packages.sprhfr[] recoveredValue54 = recoveredValue52;
      int recoveredValue55 = recoveredValue54.length;
      int recoveredValue56 = recoveredValue55;
      int recoveredValue57 = 0;
      int recoveredValue58 = (int)(recoveredValue57);
      int recoveredValue59 = (int)(0);
      looprecoveredValue60: while (true) {
         if (recoveredValue59 >= recoveredValue56) {
            java.lang.String recoveredValue61 = com.spire.presentation.packages.sprfuba.spr_u2020_;
            java.lang.String recoveredValue62 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
            com.spire.presentation.packages.sprhfr recoveredValue63 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue61), (java.lang.String)(recoveredValue62));
            joinrecoveredValue64: {
      if (recoveredValue63 == null) {
               
               break joinrecoveredValue64;
            } else {
               com.spire.presentation.packages.sprfuba recoveredValue67 = new com.spire.presentation.packages.sprfuba((com.spire.presentation.packages.sprzia)(this));
               ((com.spire.presentation.packages.sprztba)(this)).spr_u2026_ = recoveredValue67;
               com.spire.presentation.packages.sprfuba recoveredValue68 = ((com.spire.presentation.packages.sprztba)(this)).spr_u2026_;
               ((com.spire.presentation.packages.sprfuba)(recoveredValue68)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
               ((com.spire.presentation.packages.sprztba)(this)).spr_u201C_ = ((1 & 1) != 0);
               
               break joinrecoveredValue64;
            }
            }
            java.lang.String recoveredValue70 = com.spire.presentation.packages.sprooba.spr_u2031_;
            java.lang.String recoveredValue71 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
            com.spire.presentation.packages.sprhfr recoveredValue72 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue70), (java.lang.String)(recoveredValue71));
            joinrecoveredValue73: {
      if (recoveredValue72 == null) {
               
               break joinrecoveredValue73;
            } else {
               com.spire.presentation.packages.sprooba recoveredValue76 = new com.spire.presentation.packages.sprooba();
               ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue76;
               com.spire.presentation.packages.sprooba recoveredValue77 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
               ((com.spire.presentation.packages.sprooba)(recoveredValue77)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
               
               break joinrecoveredValue73;
            }
            }
            java.lang.String recoveredValue79 = com.spire.presentation.packages.sprleca.spr_u201D_;
            java.lang.String recoveredValue80 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
            com.spire.presentation.packages.sprhfr recoveredValue81 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue79), (java.lang.String)(recoveredValue80));
            joinrecoveredValue82: {
      if (recoveredValue81 == null) {
               
               break joinrecoveredValue82;
            } else {
               com.spire.presentation.packages.sprleca recoveredValue85 = new com.spire.presentation.packages.sprleca();
               ((com.spire.presentation.packages.sprztba)(this)).spr_u201D_ = recoveredValue85;
               com.spire.presentation.packages.sprleca recoveredValue86 = ((com.spire.presentation.packages.sprztba)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprleca)(recoveredValue86)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
               
               break joinrecoveredValue82;
            }
            }
            com.spire.presentation.packages.sprhfr recoveredValue88 = ((com.spire.presentation.packages.sprztba)(this)).spr_u2026_hfr;
            java.lang.Object recoveredValue101;
            joinrecoveredValue89: {
      if (recoveredValue88 == null) {
               recoveredValue101 = (java.lang.Object)(recoveredValue54);
               break joinrecoveredValue89;
            } else {
               java.lang.String recoveredValue91 = "]vWk^m^{@/FL^mRzH";
               java.lang.String recoveredValue92 = com.spire.presentation.packages.sprgeh.spr_u2156__u201C_((java.lang.String)(recoveredValue91));
               java.lang.Object[] recoveredValue93 = new java.lang.Object[1];
               java.lang.String recoveredValue94 = "\u0014=$";
               java.lang.String recoveredValue95 = com.spire.presentation.packages.sprhsd.spr_u2156__u201C_((java.lang.String)(recoveredValue94));
               ((java.lang.Object[])(recoveredValue93))[0] = recoveredValue95;
               java.lang.String recoveredValue96 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue92), (java.lang.Object[])(recoveredValue93));
               java.lang.String recoveredValue97 = recoveredValue96;
               com.spire.presentation.packages.sprhfr recoveredValue98 = ((com.spire.presentation.packages.sprztba)(this)).spr_u2026_hfr;
               com.spire.presentation.packages.sprwvn recoveredValue99 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
               com.spire.presentation.packages.sprebca.spr_u21A1__u3027_((com.spire.presentation.packages.sprhfr)(recoveredValue98), (java.lang.String)(recoveredValue97), (com.spire.presentation.packages.spreoba)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue99));
               recoveredValue101 = (java.lang.Object)(recoveredValue97);
               break joinrecoveredValue89;
            }
            }
            return;
         } else {
            com.spire.presentation.packages.sprhfr recoveredValue102 = recoveredValue54[recoveredValue58];
            com.spire.presentation.packages.sprhfr recoveredValue103 = recoveredValue102;
            com.spire.presentation.packages.sprldca recoveredValue105 = new com.spire.presentation.packages.sprldca();
            com.spire.presentation.packages.sprldca recoveredValue106 = recoveredValue105;
            ((com.spire.presentation.packages.sprjtba)(recoveredValue106)).spr_u203C_ = this;
            ((com.spire.presentation.packages.sprldca)(recoveredValue106)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue103));
            int recoveredValue107 = recoveredValue58 + (1);
            com.spire.presentation.packages.sprwvn recoveredValue108 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
            int recoveredValue109 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue108), (java.lang.Object)(recoveredValue106));
            int recoveredValue110 = (int)(recoveredValue107);
            int recoveredValue111 = (int)(recoveredValue107);
            recoveredValue58 = recoveredValue110;
            recoveredValue59 = recoveredValue111;
            continue looprecoveredValue60;
         }
      }
   }


   public sprztba() {
      super();
      this.spr_u201C_ = ((0 & 1) != 0);
      return;
   }
}
