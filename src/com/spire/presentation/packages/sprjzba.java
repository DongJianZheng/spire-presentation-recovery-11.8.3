package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.ISlideComponent;
import com.spire.presentation.Theme;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.FillFormat;
import java.lang.reflect.InvocationTargetException;

public class sprjzba {
   public sprjxba spr_u2020_ = sprjxba.spr_u2018_;
   public ColorFormat spr_u2026_;
   public long spr_u203C_ = 0L;
   private static String[] spr_u201D_;
   public FillFormat spr_u2031_;

   public short spr_u2536__u3028_/* $VF was: spr┶〨 */() {
      return (this.spr_u203C_ & 4294967295L) > 1000L ? (short)(-((this.spr_u203C_ & 4294967295L) % 1000L)) : (short)(this.spr_u203C_ & 4294967295L);
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "fill";
      astring[1] = "fillRef";
      spr_u201D_ = astring;
   }

   public sprjzba(ISlideComponent islidecomponent) {
      this.spr_u2031_ = new FillFormat(islidecomponent);

      try {
         this.spr_u2026_ = new ColorFormat(islidecomponent);
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprefa spr_u2539__u3027_/* $VF was: spr┹〧 */(ActiveSlide activeslide, Theme theme) {
      switch (sprhbca.spr_u2031_[this.spr_u2020_.ordinal()]) {
         case 1:
         default:
            return null;
         case 2:

            return this.spr_u2031_;
         case 3:
            return theme.spr_u2543__u253A_/* $VF was: spr╃┺ */(activeslide, this.spr_u2536__u3028_/* $VF was: spr┶〨 */(), this.spr_u2026_);
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u203B__u253A_(com.spire.presentation.packages.sprhfr arg0) {
      int[] recoveredValue0 = com.spire.presentation.packages.sprhbca.spr_u2031_;
      com.spire.presentation.packages.sprjxba recoveredValue1 = ((com.spire.presentation.packages.sprjzba)(this)).spr_u2020_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprjxba)(recoveredValue1)).ordinal();
      int recoveredValue3 = recoveredValue0[recoveredValue2];
      switch ((int)(recoveredValue3)) {
         case 1: {
         return;
         }
         case 2: {
         try {
            com.spire.presentation.drawing.FillFormat recoveredValue4 = ((com.spire.presentation.packages.sprjzba)(this)).spr_u2031_;
            java.lang.String recoveredValue5 = "fill";
            java.lang.String recoveredValue6 = "http://schemas.openxmlformats.org/drawingml/2006/main";
            com.spire.presentation.packages.sprhfr recoveredValue7 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A1__u253B_((java.lang.String)(recoveredValue5), (java.lang.String)(recoveredValue6));
            ((com.spire.presentation.drawing.FillFormat)(recoveredValue4)).spr_u203B__u253A_((com.spire.presentation.packages.sprhfr)(recoveredValue7));
            return;
         } catch (java.lang.IllegalAccessException recoveredValue8) {
            ((java.lang.IllegalAccessException)(recoveredValue8)).printStackTrace();
            return;
         } catch (java.lang.InstantiationException recoveredValue9) {
            ((java.lang.InstantiationException)(recoveredValue9)).printStackTrace();
            return;
         } catch (java.lang.reflect.InvocationTargetException recoveredValue10) {
            ((java.lang.reflect.InvocationTargetException)(recoveredValue10)).printStackTrace();
            return;
         }
         }
         case 3: {
         java.lang.Object recoveredValue11 = null;
         java.lang.Object recoveredValue12 = (java.lang.Object)((java.lang.Object)(recoveredValue11));
         com.spire.presentation.packages.sprhfr recoveredValue94;
         tryExitrecoveredValue13: {
   try {
            java.lang.String recoveredValue14 = "fillRef";
            java.lang.String recoveredValue15 = "http://schemas.openxmlformats.org/drawingml/2006/main";
            com.spire.presentation.packages.sprhfr recoveredValue16 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A1__u253B_((java.lang.String)(recoveredValue14), (java.lang.String)(recoveredValue15));
            com.spire.presentation.packages.sprhfr recoveredValue17 = recoveredValue16;
            recoveredValue12 = (java.lang.Object)(recoveredValue17);
            recoveredValue94 = (com.spire.presentation.packages.sprhfr)(recoveredValue17);
            break tryExitrecoveredValue13;
         } catch (java.lang.IllegalAccessException recoveredValue19) {
            java.lang.Object recoveredValue20 = recoveredValue12;
            ((java.lang.IllegalAccessException)(recoveredValue19)).printStackTrace();
            tryExitrecoveredValue21: {
      try {
               com.spire.presentation.drawing.ColorFormat recoveredValue22 = ((com.spire.presentation.packages.sprjzba)(this)).spr_u2026_;
               com.spire.presentation.packages.sprhfr recoveredValue23 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue22)).spr_u2521__u2557_((com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue20)), (java.lang.String)(null), (boolean)(((0 & 1) != 0)));
               
               break tryExitrecoveredValue21;
            } catch (java.lang.IllegalAccessException recoveredValue25) {
               ((java.lang.IllegalAccessException)(recoveredValue25)).printStackTrace();
               java.lang.String recoveredValue26 = "idx";
               java.lang.String recoveredValue27 = "";
               long recoveredValue28 = ((com.spire.presentation.packages.sprjzba)(this)).spr_u203C_;
               long recoveredValue29 = (recoveredValue28 & 4294967295L);
               ((com.spire.presentation.packages.sprhfr)(recoveredValue20)).spr_u257C__u253A_((java.lang.String)(recoveredValue26), (java.lang.String)(recoveredValue27), (long)(recoveredValue29));
               return;
            } catch (java.lang.reflect.InvocationTargetException recoveredValue30) {
               ((java.lang.reflect.InvocationTargetException)(recoveredValue30)).printStackTrace();
               java.lang.String recoveredValue31 = "idx";
               java.lang.String recoveredValue32 = "";
               long recoveredValue33 = ((com.spire.presentation.packages.sprjzba)(this)).spr_u203C_;
               long recoveredValue34 = (recoveredValue33 & 4294967295L);
               ((com.spire.presentation.packages.sprhfr)(recoveredValue20)).spr_u257C__u253A_((java.lang.String)(recoveredValue31), (java.lang.String)(recoveredValue32), (long)(recoveredValue34));
               return;
            } catch (java.lang.InstantiationException recoveredValue35) {
               ((java.lang.InstantiationException)(recoveredValue35)).printStackTrace();
               java.lang.String recoveredValue36 = "idx";
               java.lang.String recoveredValue37 = "";
               long recoveredValue38 = ((com.spire.presentation.packages.sprjzba)(this)).spr_u203C_;
               long recoveredValue39 = (recoveredValue38 & 4294967295L);
               ((com.spire.presentation.packages.sprhfr)(recoveredValue20)).spr_u257C__u253A_((java.lang.String)(recoveredValue36), (java.lang.String)(recoveredValue37), (long)(recoveredValue39));
               return;
            }
            }
            java.lang.String recoveredValue40 = "idx";
            java.lang.String recoveredValue41 = "";
            long recoveredValue42 = ((com.spire.presentation.packages.sprjzba)(this)).spr_u203C_;
            long recoveredValue43 = (recoveredValue42 & 4294967295L);
            ((com.spire.presentation.packages.sprhfr)(recoveredValue20)).spr_u257C__u253A_((java.lang.String)(recoveredValue40), (java.lang.String)(recoveredValue41), (long)(recoveredValue43));
            return;
         } catch (java.lang.reflect.InvocationTargetException recoveredValue44) {
            java.lang.Object recoveredValue45 = recoveredValue12;
            ((java.lang.reflect.InvocationTargetException)(recoveredValue44)).printStackTrace();
            tryExitrecoveredValue46: {
      try {
               com.spire.presentation.drawing.ColorFormat recoveredValue47 = ((com.spire.presentation.packages.sprjzba)(this)).spr_u2026_;
               com.spire.presentation.packages.sprhfr recoveredValue48 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue47)).spr_u2521__u2557_((com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue45)), (java.lang.String)(null), (boolean)(((0 & 1) != 0)));
               
               break tryExitrecoveredValue46;
            } catch (java.lang.IllegalAccessException recoveredValue50) {
               ((java.lang.IllegalAccessException)(recoveredValue50)).printStackTrace();
               java.lang.String recoveredValue51 = "idx";
               java.lang.String recoveredValue52 = "";
               long recoveredValue53 = ((com.spire.presentation.packages.sprjzba)(this)).spr_u203C_;
               long recoveredValue54 = (recoveredValue53 & 4294967295L);
               ((com.spire.presentation.packages.sprhfr)(recoveredValue45)).spr_u257C__u253A_((java.lang.String)(recoveredValue51), (java.lang.String)(recoveredValue52), (long)(recoveredValue54));
               return;
            } catch (java.lang.reflect.InvocationTargetException recoveredValue55) {
               ((java.lang.reflect.InvocationTargetException)(recoveredValue55)).printStackTrace();
               java.lang.String recoveredValue56 = "idx";
               java.lang.String recoveredValue57 = "";
               long recoveredValue58 = ((com.spire.presentation.packages.sprjzba)(this)).spr_u203C_;
               long recoveredValue59 = (recoveredValue58 & 4294967295L);
               ((com.spire.presentation.packages.sprhfr)(recoveredValue45)).spr_u257C__u253A_((java.lang.String)(recoveredValue56), (java.lang.String)(recoveredValue57), (long)(recoveredValue59));
               return;
            } catch (java.lang.InstantiationException recoveredValue60) {
               ((java.lang.InstantiationException)(recoveredValue60)).printStackTrace();
               java.lang.String recoveredValue61 = "idx";
               java.lang.String recoveredValue62 = "";
               long recoveredValue63 = ((com.spire.presentation.packages.sprjzba)(this)).spr_u203C_;
               long recoveredValue64 = (recoveredValue63 & 4294967295L);
               ((com.spire.presentation.packages.sprhfr)(recoveredValue45)).spr_u257C__u253A_((java.lang.String)(recoveredValue61), (java.lang.String)(recoveredValue62), (long)(recoveredValue64));
               return;
            }
            }
            java.lang.String recoveredValue65 = "idx";
            java.lang.String recoveredValue66 = "";
            long recoveredValue67 = ((com.spire.presentation.packages.sprjzba)(this)).spr_u203C_;
            long recoveredValue68 = (recoveredValue67 & 4294967295L);
            ((com.spire.presentation.packages.sprhfr)(recoveredValue45)).spr_u257C__u253A_((java.lang.String)(recoveredValue65), (java.lang.String)(recoveredValue66), (long)(recoveredValue68));
            return;
         } catch (java.lang.InstantiationException recoveredValue69) {
            java.lang.Object recoveredValue70 = recoveredValue12;
            ((java.lang.InstantiationException)(recoveredValue69)).printStackTrace();
            tryExitrecoveredValue71: {
      try {
               com.spire.presentation.drawing.ColorFormat recoveredValue72 = ((com.spire.presentation.packages.sprjzba)(this)).spr_u2026_;
               com.spire.presentation.packages.sprhfr recoveredValue73 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue72)).spr_u2521__u2557_((com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue70)), (java.lang.String)(null), (boolean)(((0 & 1) != 0)));
               
               break tryExitrecoveredValue71;
            } catch (java.lang.IllegalAccessException recoveredValue75) {
               ((java.lang.IllegalAccessException)(recoveredValue75)).printStackTrace();
               java.lang.String recoveredValue76 = "idx";
               java.lang.String recoveredValue77 = "";
               long recoveredValue78 = ((com.spire.presentation.packages.sprjzba)(this)).spr_u203C_;
               long recoveredValue79 = (recoveredValue78 & 4294967295L);
               ((com.spire.presentation.packages.sprhfr)(recoveredValue70)).spr_u257C__u253A_((java.lang.String)(recoveredValue76), (java.lang.String)(recoveredValue77), (long)(recoveredValue79));
               return;
            } catch (java.lang.reflect.InvocationTargetException recoveredValue80) {
               ((java.lang.reflect.InvocationTargetException)(recoveredValue80)).printStackTrace();
               java.lang.String recoveredValue81 = "idx";
               java.lang.String recoveredValue82 = "";
               long recoveredValue83 = ((com.spire.presentation.packages.sprjzba)(this)).spr_u203C_;
               long recoveredValue84 = (recoveredValue83 & 4294967295L);
               ((com.spire.presentation.packages.sprhfr)(recoveredValue70)).spr_u257C__u253A_((java.lang.String)(recoveredValue81), (java.lang.String)(recoveredValue82), (long)(recoveredValue84));
               return;
            } catch (java.lang.InstantiationException recoveredValue85) {
               ((java.lang.InstantiationException)(recoveredValue85)).printStackTrace();
               java.lang.String recoveredValue86 = "idx";
               java.lang.String recoveredValue87 = "";
               long recoveredValue88 = ((com.spire.presentation.packages.sprjzba)(this)).spr_u203C_;
               long recoveredValue89 = (recoveredValue88 & 4294967295L);
               ((com.spire.presentation.packages.sprhfr)(recoveredValue70)).spr_u257C__u253A_((java.lang.String)(recoveredValue86), (java.lang.String)(recoveredValue87), (long)(recoveredValue89));
               return;
            }
            }
            java.lang.String recoveredValue90 = "idx";
            java.lang.String recoveredValue91 = "";
            long recoveredValue92 = ((com.spire.presentation.packages.sprjzba)(this)).spr_u203C_;
            long recoveredValue93 = (recoveredValue92 & 4294967295L);
            ((com.spire.presentation.packages.sprhfr)(recoveredValue70)).spr_u257C__u253A_((java.lang.String)(recoveredValue90), (java.lang.String)(recoveredValue91), (long)(recoveredValue93));
            return;
         }
         }
         tryExitrecoveredValue95: {
   try {
            com.spire.presentation.drawing.ColorFormat recoveredValue96 = ((com.spire.presentation.packages.sprjzba)(this)).spr_u2026_;
            com.spire.presentation.packages.sprhfr recoveredValue97 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue96)).spr_u2521__u2557_((com.spire.presentation.packages.sprhfr)(recoveredValue94), (java.lang.String)(null), (boolean)(((0 & 1) != 0)));
            
            break tryExitrecoveredValue95;
         } catch (java.lang.IllegalAccessException recoveredValue99) {
            ((java.lang.IllegalAccessException)(recoveredValue99)).printStackTrace();
            java.lang.String recoveredValue100 = "idx";
            java.lang.String recoveredValue101 = "";
            long recoveredValue102 = ((com.spire.presentation.packages.sprjzba)(this)).spr_u203C_;
            long recoveredValue103 = (recoveredValue102 & 4294967295L);
            ((com.spire.presentation.packages.sprhfr)(recoveredValue94)).spr_u257C__u253A_((java.lang.String)(recoveredValue100), (java.lang.String)(recoveredValue101), (long)(recoveredValue103));
            return;
         } catch (java.lang.reflect.InvocationTargetException recoveredValue104) {
            ((java.lang.reflect.InvocationTargetException)(recoveredValue104)).printStackTrace();
            java.lang.String recoveredValue105 = "idx";
            java.lang.String recoveredValue106 = "";
            long recoveredValue107 = ((com.spire.presentation.packages.sprjzba)(this)).spr_u203C_;
            long recoveredValue108 = (recoveredValue107 & 4294967295L);
            ((com.spire.presentation.packages.sprhfr)(recoveredValue94)).spr_u257C__u253A_((java.lang.String)(recoveredValue105), (java.lang.String)(recoveredValue106), (long)(recoveredValue108));
            return;
         } catch (java.lang.InstantiationException recoveredValue109) {
            ((java.lang.InstantiationException)(recoveredValue109)).printStackTrace();
            java.lang.String recoveredValue110 = "idx";
            java.lang.String recoveredValue111 = "";
            long recoveredValue112 = ((com.spire.presentation.packages.sprjzba)(this)).spr_u203C_;
            long recoveredValue113 = (recoveredValue112 & 4294967295L);
            ((com.spire.presentation.packages.sprhfr)(recoveredValue94)).spr_u257C__u253A_((java.lang.String)(recoveredValue110), (java.lang.String)(recoveredValue111), (long)(recoveredValue113));
            return;
         }
         }
         java.lang.String recoveredValue114 = "idx";
         java.lang.String recoveredValue115 = "";
         long recoveredValue116 = ((com.spire.presentation.packages.sprjzba)(this)).spr_u203C_;
         long recoveredValue117 = (recoveredValue116 & 4294967295L);
         ((com.spire.presentation.packages.sprhfr)(recoveredValue94)).spr_u257C__u253A_((java.lang.String)(recoveredValue114), (java.lang.String)(recoveredValue115), (long)(recoveredValue117));
         return;
         }
         default: {
         return;
         }
      }
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr sprhfrx;
      sprhfr sprhfrx__local141_14 = sprhfrx = sprhfr.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u201D_, "http://schemas.openxmlformats.org/drawingml/2006/main");
      this.spr_u203C_ = 0L;
      this.spr_u2020_ = sprjxba.spr_u2018_;
      if (sprhfrx__local141_14 != null) {
         if ("fill".equals(sprhfrx__local141_14.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            this.spr_u2020_ = sprjxba.spr_u2026_;
            this.spr_u2031_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx__local141_14);
         } else {
            if ("fillRef".equals(sprhfrx__local141_14.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
               this.spr_u2020_ = sprjxba.spr_u201D_;
               this.spr_u2026_.spr_u252A__u2547_/* $VF was: spr┪╇ */(sprhfrx__local141_14, false);
               this.spr_u203C_ = sprhfrx__local141_14.spr_u252D__u253B_/* $VF was: spr┭┻ */("idx", "", 0L);
            }
         }
      }
   }
}
