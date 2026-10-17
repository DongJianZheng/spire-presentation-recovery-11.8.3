package com.spire.presentation.drawing;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.KnownColors;
import com.spire.presentation.RectangleAlignment;
import com.spire.presentation.packages.sprbhba;
import com.spire.presentation.packages.sprdrja;
import com.spire.presentation.packages.sprdtz;
import com.spire.presentation.packages.sprfqja;
import com.spire.presentation.packages.sprgeja;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprica;
import com.spire.presentation.packages.sprksaa;
import com.spire.presentation.packages.sprmgba;
import com.spire.presentation.packages.sprodr;
import com.spire.presentation.packages.sprotaa;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprvqaa;
import com.spire.presentation.packages.sprvqz;
import com.spire.presentation.packages.sprybba;
import java.lang.reflect.InvocationTargetException;

public class OuterShadowEffect implements sprica {
   public double spr_u00AE_;
   public boolean spr_u00A9_;
   public RectangleAlignment spr_u2019_;
   public ColorFormat spr_u00B6_ = new ColorFormat(null, KnownColors.BLACK);
   private static sprvqz spr_u201C_;
   public float spr_u2018_;
   public float spr_u2020_;
   public double spr_u2026_;
   public float spr_u203C_;
   public float spr_u201D_;
   public float spr_u2031_;

   public void spr_u2018__u253A_/* $VF was: spr‘┺ */(sprdtz sprdtz, sprdrja sprdrja, sprybba sprybba, sprmgba sprmgba, sprgeja sprgeja) throws Exception {
      int i = 0;
      if (sprmgba != null) {
         i = (int)sprmgba.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      }

      sprfqja a = new sprfqja();
      a.spr_u2539__u2520_/* $VF was: spr┹┠ */(this.getHorizontalScalingFactor() / 100.0F, this.getVerticalScalingFactor() / 100.0F);
      a.spr_u3181__u233B__uFEFF__u2014_/* $VF was: sprㆁ⌻﻿— */(this.getHorizontalSkew(), this.getVerticalSkew());
      a.spr_u203C__u2520_/* $VF was: spr‼┠ */(
         this.getDirection(),
         new sprsuja(
            sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F, sprgeja.spr_u3181_() + sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2.0F
         )
      );
      a.spr_u252F__u00A9_/* $VF was: spr┯© */((float)this.getDistance(), 0.0F);
      a.spr_u203C__u2520_/* $VF was: spr‼┠ */(
         -this.getDirection(),
         new sprsuja(
            sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F, sprgeja.spr_u3181_() + sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2.0F
         )
      );
      sprdrja.spr_u00AE__u2154_/* $VF was: spr®⅔ */(a);
      if (sprybba != null) {
         sprybba.spr_u258F__u322D__u20DF_/* $VF was: spr▏㈭⃟ */(sprbhba.spr_u2031_);
         sprybba.spr_u2504__u322D__u20DF_/* $VF was: spr┄㈭⃟ */(this.getColorFormat().spr_u2121__u2539_/* $VF was: spr℡┹ */());
      }

      if (sprmgba != null) {
         sprmgba.spr_u2504__u322D__u20DF_/* $VF was: spr┄㈭⃟ */(this.getColorFormat().spr_u2121__u2539_/* $VF was: spr℡┹ */());
      }

      sprdtz.spr_u232C__u25A1_/* $VF was: spr⌬□ */(sprdrja, sprmgba, sprybba);
   }

   public OuterShadowEffect() throws Exception {
      this.spr_u2019_ = RectangleAlignment.BOTTOM;
      this.spr_u00A9_ = true;
      this.spr_u201D_ = 100.0F;
      this.spr_u2031_ = 100.0F;
   }

   public float getHorizontalScalingFactor() {
      return this.spr_u201D_;
   }

   public void setRectangleAlign(RectangleAlignment rectanglealignment) {
      this.spr_u2019_ = rectanglealignment;
   }

   public float getDirection() {
      return this.spr_u203C_;
   }

   public void setBlurRadius(double d0) {
      this.spr_u2026_ = d0;
   }

   public void setVerticalScalingFactor(float f) {
      this.spr_u2031_ = f;
   }

   public void setHorizontalScalingFactor(float f) {
      this.spr_u201D_ = f;
   }

   public void setRotateWithShape(boolean i) {
      this.spr_u00A9_ = (boolean)i;
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u2550__u253B_/* $VF was: spr═┻ */("blurRad", "", this.spr_u2026_, 0.0);
      sprhfr.spr_u257A__u253B_/* $VF was: spr╺┻ */("dir", "", this.spr_u203C_, 0.0F);
      sprhfr.spr_u2550__u253B_/* $VF was: spr═┻ */("dist", "", this.spr_u00AE_, 0.0);
      this.spr_u00B6_.spr_u2521__u2557_/* $VF was: spr┡╗ */(sprhfr, null, true);
      sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u201C_, "algn", "", this.spr_u2019_.getValue(), RectangleAlignment.BOTTOM.getValue());
      sprhfr.spr_u257A__u253B_/* $VF was: spr╺┻ */("kx", "", this.spr_u2020_, 0.0F);
      sprhfr.spr_u257A__u253B_/* $VF was: spr╺┻ */("ky", "", this.spr_u2018_, 0.0F);
      sprhfr.spr_u258B__u253A_/* $VF was: spr▋┺ */("rotWithShape", "", this.spr_u00A9_, true);
      sprhfr.spr_u2013__u253C_/* $VF was: spr–┼ */("sx", "", this.spr_u201D_, 100.0F);
      sprhfr.spr_u2013__u253C_/* $VF was: spr–┼ */("sy", "", this.spr_u2031_, 100.0F);
   }

      public void spr_u257B__u2539_(com.spire.presentation.packages.sprksaa arg0, com.spire.presentation.packages.sprvqaa arg1, com.spire.presentation.packages.sprvqaa arg2) {
      joinrecoveredValue0: {
if (arg2 == null) {
         
         break joinrecoveredValue0;
      } else {
         com.spire.presentation.packages.sprfuaa recoveredValue2 = ((com.spire.presentation.packages.sprvqaa)(arg2)).spr_u25A5__u251F_();
         java.lang.Integer recoveredValue3 = java.lang.Integer.valueOf((int)(540));
         boolean recoveredValue4 = ((com.spire.presentation.packages.sprfuaa)(recoveredValue2)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue3));
         if ((recoveredValue4 ? 1 : 0) == 0) {
            
            break joinrecoveredValue0;
         } else {
            com.spire.presentation.packages.sprfuaa recoveredValue6 = ((com.spire.presentation.packages.sprvqaa)(arg2)).spr_u25A5__u251F_();
            java.lang.Integer recoveredValue7 = java.lang.Integer.valueOf((int)(540));
            java.lang.Object recoveredValue8 = ((com.spire.presentation.packages.sprfuaa)(recoveredValue6)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue7));
            com.spire.presentation.packages.sprotaa recoveredValue9 = (com.spire.presentation.packages.sprotaa)((java.lang.Object)(recoveredValue8));
            long recoveredValue10 = ((com.spire.presentation.packages.sprotaa)(recoveredValue9)).spr_u2540_();
            long recoveredValue11 = (recoveredValue10 / 12700L);
            double recoveredValue12 = (double)(recoveredValue11);
            ((com.spire.presentation.drawing.OuterShadowEffect)(this)).spr_u2026_ = recoveredValue12;
            
            break joinrecoveredValue0;
         }
      }
      }
      double recoveredValue14 = 2.0D;
      double recoveredValue15 = 2.0D;
      com.spire.presentation.packages.sprfuaa recoveredValue16 = ((com.spire.presentation.packages.sprvqaa)(arg1)).spr_u25A5__u251F_();
      java.lang.Integer recoveredValue17 = java.lang.Integer.valueOf((int)(517));
      boolean recoveredValue18 = ((com.spire.presentation.packages.sprfuaa)(recoveredValue16)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue17));
      double recoveredValue32;
      joinrecoveredValue19: {
if ((recoveredValue18 ? 1 : 0) == 0) {
         recoveredValue32 = (double)(recoveredValue14);
         break joinrecoveredValue19;
      } else {
         com.spire.presentation.packages.sprfuaa recoveredValue21 = ((com.spire.presentation.packages.sprvqaa)(arg1)).spr_u25A5__u251F_();
         java.lang.Integer recoveredValue22 = java.lang.Integer.valueOf((int)(517));
         java.lang.Object recoveredValue23 = ((com.spire.presentation.packages.sprfuaa)(recoveredValue21)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue22));
         com.spire.presentation.packages.sprotaa recoveredValue24 = (com.spire.presentation.packages.sprotaa)((java.lang.Object)(recoveredValue23));
         long recoveredValue25 = ((com.spire.presentation.packages.sprotaa)(recoveredValue24)).spr_u2540_();
         int recoveredValue26 = (int)(recoveredValue25);
         float recoveredValue27 = (float)(recoveredValue26);
         float recoveredValue28 = (recoveredValue27 / 12700.0F);
         double recoveredValue29 = (double)(recoveredValue28);
         double recoveredValue30 = recoveredValue29;
         recoveredValue32 = (double)(recoveredValue30);
         break joinrecoveredValue19;
      }
      }
      com.spire.presentation.packages.sprfuaa recoveredValue33 = ((com.spire.presentation.packages.sprvqaa)(arg1)).spr_u25A5__u251F_();
      java.lang.Integer recoveredValue34 = java.lang.Integer.valueOf((int)(518));
      boolean recoveredValue35 = ((com.spire.presentation.packages.sprfuaa)(recoveredValue33)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue34));
      double recoveredValue49;
      joinrecoveredValue36: {
if ((recoveredValue35 ? 1 : 0) == 0) {
         recoveredValue49 = (double)(recoveredValue15);
         break joinrecoveredValue36;
      } else {
         com.spire.presentation.packages.sprfuaa recoveredValue38 = ((com.spire.presentation.packages.sprvqaa)(arg1)).spr_u25A5__u251F_();
         java.lang.Integer recoveredValue39 = java.lang.Integer.valueOf((int)(518));
         java.lang.Object recoveredValue40 = ((com.spire.presentation.packages.sprfuaa)(recoveredValue38)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue39));
         com.spire.presentation.packages.sprotaa recoveredValue41 = (com.spire.presentation.packages.sprotaa)((java.lang.Object)(recoveredValue40));
         long recoveredValue42 = ((com.spire.presentation.packages.sprotaa)(recoveredValue41)).spr_u2540_();
         int recoveredValue43 = (int)(recoveredValue42);
         float recoveredValue44 = (float)(recoveredValue43);
         float recoveredValue45 = (recoveredValue44 / 12700.0F);
         double recoveredValue46 = (double)(recoveredValue45);
         double recoveredValue47 = recoveredValue46;
         recoveredValue49 = (double)(recoveredValue47);
         break joinrecoveredValue36;
      }
      }
      double recoveredValue50 = (recoveredValue32 * recoveredValue32);
      double recoveredValue51 = (recoveredValue49 * recoveredValue49);
      double recoveredValue52 = (recoveredValue50 + recoveredValue51);
      double recoveredValue53 = java.lang.Math.sqrt((double)(recoveredValue52));
      ((com.spire.presentation.drawing.OuterShadowEffect)(this)).spr_u00AE_ = recoveredValue53;
      int recoveredValue54 = (recoveredValue32 > 0.0D ? 1 : recoveredValue32 == 0.0D ? 0 : -1);
      joinrecoveredValue55: {
if (recoveredValue54 != 0) {
         int recoveredValue56 = (recoveredValue32 > 0.0D ? 1 : recoveredValue32 == 0.0D ? 0 : -1);
         if (recoveredValue56 != 0) {
            int recoveredValue57 = (recoveredValue32 > 0.0D ? 1 : recoveredValue32 == 0.0D ? 0 : -1);
            if (recoveredValue57 != 0) {
               double recoveredValue58 = (recoveredValue49 / recoveredValue32);
               double recoveredValue59 = java.lang.Math.atan((double)(recoveredValue58));
               double recoveredValue60 = (recoveredValue59 / 3.141592653589793D);
               double recoveredValue61 = (recoveredValue60 * 180.0D);
               float recoveredValue62 = (float)(recoveredValue61);
               ((com.spire.presentation.drawing.OuterShadowEffect)(this)).spr_u203C_ = recoveredValue62;
               
               break joinrecoveredValue55;
            } else {
               int recoveredValue64 = (recoveredValue49 < 0.0D ? -1 : recoveredValue49 == 0.0D ? 0 : 1);
               if (recoveredValue64 >= 0) {
                  double recoveredValue65 = (recoveredValue49 / recoveredValue32);
                  double recoveredValue66 = java.lang.Math.atan((double)(recoveredValue65));
                  double recoveredValue67 = (recoveredValue66 / 3.141592653589793D);
                  double recoveredValue68 = (recoveredValue67 * 180.0D);
                  float recoveredValue69 = (float)(recoveredValue68);
                  ((com.spire.presentation.drawing.OuterShadowEffect)(this)).spr_u203C_ = recoveredValue69;
                  
                  break joinrecoveredValue55;
               } else {
                  ((com.spire.presentation.drawing.OuterShadowEffect)(this)).spr_u203C_ = -90.0F;
                  
                  break joinrecoveredValue55;
               }
            }
         } else {
            int recoveredValue72 = (recoveredValue49 > 0.0D ? 1 : recoveredValue49 == 0.0D ? 0 : -1);
            if (recoveredValue72 <= 0) {
               int recoveredValue73 = (recoveredValue32 > 0.0D ? 1 : recoveredValue32 == 0.0D ? 0 : -1);
               if (recoveredValue73 != 0) {
                  double recoveredValue74 = (recoveredValue49 / recoveredValue32);
                  double recoveredValue75 = java.lang.Math.atan((double)(recoveredValue74));
                  double recoveredValue76 = (recoveredValue75 / 3.141592653589793D);
                  double recoveredValue77 = (recoveredValue76 * 180.0D);
                  float recoveredValue78 = (float)(recoveredValue77);
                  ((com.spire.presentation.drawing.OuterShadowEffect)(this)).spr_u203C_ = recoveredValue78;
                  
                  break joinrecoveredValue55;
               } else {
                  int recoveredValue80 = (recoveredValue49 < 0.0D ? -1 : recoveredValue49 == 0.0D ? 0 : 1);
                  if (recoveredValue80 >= 0) {
                     double recoveredValue81 = (recoveredValue49 / recoveredValue32);
                     double recoveredValue82 = java.lang.Math.atan((double)(recoveredValue81));
                     double recoveredValue83 = (recoveredValue82 / 3.141592653589793D);
                     double recoveredValue84 = (recoveredValue83 * 180.0D);
                     float recoveredValue85 = (float)(recoveredValue84);
                     ((com.spire.presentation.drawing.OuterShadowEffect)(this)).spr_u203C_ = recoveredValue85;
                     
                     break joinrecoveredValue55;
                  } else {
                     ((com.spire.presentation.drawing.OuterShadowEffect)(this)).spr_u203C_ = -90.0F;
                     
                     break joinrecoveredValue55;
                  }
               }
            } else {
               ((com.spire.presentation.drawing.OuterShadowEffect)(this)).spr_u203C_ = 90.0F;
               
               break joinrecoveredValue55;
            }
         }
      } else {
         int recoveredValue89 = (recoveredValue49 > 0.0D ? 1 : recoveredValue49 == 0.0D ? 0 : -1);
         if (recoveredValue89 != 0) {
            int recoveredValue90 = (recoveredValue32 > 0.0D ? 1 : recoveredValue32 == 0.0D ? 0 : -1);
            if (recoveredValue90 != 0) {
               int recoveredValue91 = (recoveredValue32 > 0.0D ? 1 : recoveredValue32 == 0.0D ? 0 : -1);
               if (recoveredValue91 != 0) {
                  double recoveredValue92 = (recoveredValue49 / recoveredValue32);
                  double recoveredValue93 = java.lang.Math.atan((double)(recoveredValue92));
                  double recoveredValue94 = (recoveredValue93 / 3.141592653589793D);
                  double recoveredValue95 = (recoveredValue94 * 180.0D);
                  float recoveredValue96 = (float)(recoveredValue95);
                  ((com.spire.presentation.drawing.OuterShadowEffect)(this)).spr_u203C_ = recoveredValue96;
                  
                  break joinrecoveredValue55;
               } else {
                  int recoveredValue98 = (recoveredValue49 < 0.0D ? -1 : recoveredValue49 == 0.0D ? 0 : 1);
                  if (recoveredValue98 >= 0) {
                     double recoveredValue99 = (recoveredValue49 / recoveredValue32);
                     double recoveredValue100 = java.lang.Math.atan((double)(recoveredValue99));
                     double recoveredValue101 = (recoveredValue100 / 3.141592653589793D);
                     double recoveredValue102 = (recoveredValue101 * 180.0D);
                     float recoveredValue103 = (float)(recoveredValue102);
                     ((com.spire.presentation.drawing.OuterShadowEffect)(this)).spr_u203C_ = recoveredValue103;
                     
                     break joinrecoveredValue55;
                  } else {
                     ((com.spire.presentation.drawing.OuterShadowEffect)(this)).spr_u203C_ = -90.0F;
                     
                     break joinrecoveredValue55;
                  }
               }
            } else {
               int recoveredValue106 = (recoveredValue49 > 0.0D ? 1 : recoveredValue49 == 0.0D ? 0 : -1);
               if (recoveredValue106 <= 0) {
                  int recoveredValue107 = (recoveredValue32 > 0.0D ? 1 : recoveredValue32 == 0.0D ? 0 : -1);
                  if (recoveredValue107 != 0) {
                     double recoveredValue108 = (recoveredValue49 / recoveredValue32);
                     double recoveredValue109 = java.lang.Math.atan((double)(recoveredValue108));
                     double recoveredValue110 = (recoveredValue109 / 3.141592653589793D);
                     double recoveredValue111 = (recoveredValue110 * 180.0D);
                     float recoveredValue112 = (float)(recoveredValue111);
                     ((com.spire.presentation.drawing.OuterShadowEffect)(this)).spr_u203C_ = recoveredValue112;
                     
                     break joinrecoveredValue55;
                  } else {
                     int recoveredValue114 = (recoveredValue49 < 0.0D ? -1 : recoveredValue49 == 0.0D ? 0 : 1);
                     if (recoveredValue114 >= 0) {
                        double recoveredValue115 = (recoveredValue49 / recoveredValue32);
                        double recoveredValue116 = java.lang.Math.atan((double)(recoveredValue115));
                        double recoveredValue117 = (recoveredValue116 / 3.141592653589793D);
                        double recoveredValue118 = (recoveredValue117 * 180.0D);
                        float recoveredValue119 = (float)(recoveredValue118);
                        ((com.spire.presentation.drawing.OuterShadowEffect)(this)).spr_u203C_ = recoveredValue119;
                        
                        break joinrecoveredValue55;
                     } else {
                        ((com.spire.presentation.drawing.OuterShadowEffect)(this)).spr_u203C_ = -90.0F;
                        
                        break joinrecoveredValue55;
                     }
                  }
               } else {
                  ((com.spire.presentation.drawing.OuterShadowEffect)(this)).spr_u203C_ = 90.0F;
                  
                  break joinrecoveredValue55;
               }
            }
         } else {
            ((com.spire.presentation.drawing.OuterShadowEffect)(this)).spr_u203C_ = 0.0F;
            
            break joinrecoveredValue55;
         }
      }
      }
      float recoveredValue124 = ((com.spire.presentation.drawing.OuterShadowEffect)(this)).spr_u203C_;
      int recoveredValue125 = (recoveredValue124 < 0.0F ? -1 : recoveredValue124 == 0.0F ? 0 : 1);
      float recoveredValue132;
      joinrecoveredValue126: {
if (recoveredValue125 >= 0) {
         float recoveredValue127 = ((com.spire.presentation.drawing.OuterShadowEffect)(this)).spr_u203C_;
         recoveredValue132 = (float)(recoveredValue127);
         break joinrecoveredValue126;
      } else {
         float recoveredValue129 = ((com.spire.presentation.drawing.OuterShadowEffect)(this)).spr_u203C_;
         float recoveredValue130 = (360.0F + recoveredValue129);
         recoveredValue132 = (float)(recoveredValue130);
         break joinrecoveredValue126;
      }
      }
      ((com.spire.presentation.drawing.OuterShadowEffect)(this)).spr_u203C_ = recoveredValue132;
      com.spire.presentation.packages.sprfuaa recoveredValue133 = ((com.spire.presentation.packages.sprvqaa)(arg1)).spr_u25A5__u251F_();
      java.lang.Integer recoveredValue134 = java.lang.Integer.valueOf((int)(513));
      boolean recoveredValue135 = ((com.spire.presentation.packages.sprfuaa)(recoveredValue133)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue134));
      if (!((recoveredValue135 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprfuaa recoveredValue136 = ((com.spire.presentation.packages.sprvqaa)(arg1)).spr_u25A5__u251F_();
         java.lang.Integer recoveredValue137 = java.lang.Integer.valueOf((int)(513));
         java.lang.Object recoveredValue138 = ((com.spire.presentation.packages.sprfuaa)(recoveredValue136)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue137));
         com.spire.presentation.packages.sprotaa recoveredValue139 = (com.spire.presentation.packages.sprotaa)((java.lang.Object)(recoveredValue138));
         long recoveredValue140 = ((com.spire.presentation.packages.sprotaa)(recoveredValue139)).spr_u2540_();
         int recoveredValue141 = (int)(recoveredValue140);
         int recoveredValue142 = recoveredValue141;
         int recoveredValue143 = 255;
         com.spire.presentation.packages.sprfuaa recoveredValue144 = ((com.spire.presentation.packages.sprvqaa)(arg1)).spr_u25A5__u251F_();
         java.lang.Integer recoveredValue145 = java.lang.Integer.valueOf((int)(516));
         boolean recoveredValue146 = ((com.spire.presentation.packages.sprfuaa)(recoveredValue144)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue145));
         int recoveredValue160;
         joinrecoveredValue147: {
   if ((recoveredValue146 ? 1 : 0) == 0) {
            recoveredValue160 = (int)(recoveredValue143);
            break joinrecoveredValue147;
         } else {
            com.spire.presentation.packages.sprfuaa recoveredValue149 = ((com.spire.presentation.packages.sprvqaa)(arg1)).spr_u25A5__u251F_();
            java.lang.Integer recoveredValue150 = java.lang.Integer.valueOf((int)(516));
            java.lang.Object recoveredValue151 = ((com.spire.presentation.packages.sprfuaa)(recoveredValue149)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue150));
            com.spire.presentation.packages.sprotaa recoveredValue152 = (com.spire.presentation.packages.sprotaa)((java.lang.Object)(recoveredValue151));
            long recoveredValue153 = ((com.spire.presentation.packages.sprotaa)(recoveredValue152)).spr_u2540_();
            float recoveredValue154 = (float)(recoveredValue153);
            float recoveredValue155 = (recoveredValue154 / 65563.0F);
            float recoveredValue156 = (recoveredValue155 * 255.0F);
            int recoveredValue157 = (int)(recoveredValue156);
            int recoveredValue158 = recoveredValue157;
            recoveredValue160 = (int)(recoveredValue158);
            break joinrecoveredValue147;
         }
         }
         try {
            com.spire.presentation.drawing.ColorFormat recoveredValue161 = ((com.spire.presentation.drawing.OuterShadowEffect)(this)).spr_u00B6_;
            ((com.spire.presentation.drawing.ColorFormat)(recoveredValue161)).spr_u2447__u2547_((int)(recoveredValue142), (int)(recoveredValue160), (int)(0));
            return;
         } catch (java.lang.Exception recoveredValue162) {
            ((java.lang.Exception)(recoveredValue162)).printStackTrace();
            return;
         }
      }
      return;
   }


   public ColorFormat getColorFormat() {
      return this.spr_u00B6_;
   }

   public void setHorizontalSkew(float f) {
      this.spr_u2020_ = f;
   }

   public float getVerticalScalingFactor() {
      return this.spr_u2031_;
   }

   public double getDistance() {
      return this.spr_u00AE_;
   }

   public void setDirection(float f) {
      this.spr_u203C_ = f;
   }

   public double getBlurRadius() {
      return this.spr_u2026_;
   }

   public RectangleAlignment getRectangleAlign() {
      return this.spr_u2019_;
   }

   public OuterShadowEffect(sprhfr sprhfr) throws Exception {
      this.spr_u2019_ = RectangleAlignment.BOTTOM;
      this.spr_u00A9_ = true;
      this.spr_u201D_ = 100.0F;
      this.spr_u2031_ = 100.0F;
      this.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
   }

   static {
      String[] astring = new String[9];
      boolean flag = true;
      astring[0] = "tl";
      astring[1] = "t";
      astring[2] = "tr";
      astring[3] = "l";
      astring[4] = "ctr";
      astring[5] = "r";
      astring[6] = "bl";
      astring[7] = "b";
      astring[8] = "br";
      spr_u201C_ = new sprvqz(astring);
   }

   public float getVerticalSkew() {
      return this.spr_u2018_;
   }

   public void setVerticalSkew(float f) {
      this.spr_u2018_ = f;
   }

   public float getHorizontalSkew() {
      return this.spr_u2020_;
   }

   public boolean getRotateWithShape() {
      return this.spr_u00A9_;
   }

   @Override
   public EffectNode spr_u322D__u20DF__u00A9_/* $VF was: spr㈭⃟© */(ActiveSlide activeslide, sprodr sprodr) {
      return new OuterShadowNode(
         this.spr_u2019_,
         this.spr_u2026_,
         this.spr_u203C_,
         this.spr_u00AE_,
         this.spr_u2020_,
         this.spr_u2018_,
         this.spr_u00A9_,
         this.spr_u201D_,
         this.spr_u2031_,
         this.spr_u00B6_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr)
      );
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      this.spr_u2026_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("blurRad", "", 0.0);
      this.spr_u203C_ = sprhfr.spr_u25A4__u253A_/* $VF was: spr▤┺ */("dir", "", 0.0F);
      this.spr_u00AE_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("dist", "", 0.0);
      this.spr_u00B6_.spr_u252A__u2547_/* $VF was: spr┪╇ */(sprhfr, false);
      this.spr_u2019_ = RectangleAlignment.getRectangleAlignmentFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u201C_, "algn", "", RectangleAlignment.BOTTOM.getValue()));
      this.spr_u2020_ = sprhfr.spr_u25A4__u253A_/* $VF was: spr▤┺ */("kx", "", 0.0F);
      this.spr_u2018_ = sprhfr.spr_u25A4__u253A_/* $VF was: spr▤┺ */("ky", "", 0.0F);
      this.spr_u00A9_ = sprhfr.spr_u00AE__u253C_/* $VF was: spr®┼ */("rotWithShape", "", true);
      this.spr_u201D_ = sprhfr.spr_u2511__u253B_/* $VF was: spr┑┻ */("sx", "", 100.0F);
      this.spr_u2031_ = sprhfr.spr_u2511__u253B_/* $VF was: spr┑┻ */("sy", "", 100.0F);
   }

   public void setDistance(double d0) {
      this.spr_u00AE_ = d0;
   }
}
