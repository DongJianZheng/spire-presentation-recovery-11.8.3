package com.spire.presentation.drawing;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.IShape;
import com.spire.presentation.ISlideComponent;
import com.spire.presentation.KnownColors;
import com.spire.presentation.PlaceholderEx;
import com.spire.presentation.Presentation;
import com.spire.presentation.ShapeNode;
import com.spire.presentation.TriState;
import com.spire.presentation.packages.sprcjz;
import com.spire.presentation.packages.sprdgr;
import com.spire.presentation.packages.sprefa;
import com.spire.presentation.packages.sprenr;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprgoca;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprksaa;
import com.spire.presentation.packages.sprmoz;
import com.spire.presentation.packages.sprmyaa;
import com.spire.presentation.packages.sprnqz;
import com.spire.presentation.packages.sprnwba;
import com.spire.presentation.packages.spromz;
import com.spire.presentation.packages.sprotaa;
import com.spire.presentation.packages.sproyaa;
import com.spire.presentation.packages.sprpvaa;
import com.spire.presentation.packages.sprusca;
import com.spire.presentation.packages.sprxzq;
import com.spire.presentation.packages.sprzlca;
import java.lang.reflect.InvocationTargetException;

public class FillFormat implements ISlideComponent, sprefa {
   public boolean spr_u00AE_;
   private ISlideComponent spr_u00A9_;
   public static String[] spr_u2019_;
   public FillFormatType spr_u00B6_;
   public float spr_u201C_ ;
   private static final sprusca spr_u2018_;
   public TriState spr_u2020_;
   public PictureFillFormat spr_u2026_;
   public ColorFormat spr_u203C_;
   public PatternFillFormat spr_u201D_;
   public GradientFillFormat spr_u2031_;

   public PictureFillFormat getPictureFill() {
      return this.spr_u2026_;
   }

   public void spr_u2545__u253A_/* $VF was: spr╅┺ */(sprxzq sprxzq) {
      this.spr_u00B6_ = sprxzq.spr_u2031_;
      this.spr_u203C_.spr_u224C__u2557_/* $VF was: spr≌╗ */(sprxzq.spr_u203C_);

      FillFormat fillformat1;
      label20: {
         try {
            this.spr_u2031_.spr_u253B__u253A_/* $VF was: spr┻┺ */(sprxzq.spr_u201D_);
         } catch (Exception exception) {
            fillformat1 = this;
            exception.printStackTrace();
            break label20;
         }

         fillformat1 = this;
      }

      fillformat1.spr_u2026_.spr_u2522__u2539_/* $VF was: spr┢┹ */(sprxzq.spr_u2020_);
      this.spr_u201D_.spr_u2519__u2539_/* $VF was: spr┙┹ */(sprxzq.spr_u2018_);
      this.spr_u2020_ = sprxzq.spr_u2026_ ? TriState.TRUE : TriState.FALSE;
   }

   public PatternFillFormat getPattern() {
      return this.spr_u201D_;
   }

   public void spr_u2527__u2539_/* $VF was: spr┧┹ */(sprhfr sprhfr) {
      if (sprhfr == null) {
         this.spr_u00B6_ = FillFormatType.UN_DEFINED;
      } else {
         this.spr_u2020_ = sprhfr.spr_u251D__u253B_/* $VF was: spr┝┻ */("rotWithShape", "");
         switch (spr_u2018_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprhfr.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            case 0:
            default:
               this.spr_u00B6_ = FillFormatType.NONE;
               return;
            case 1:

               this.spr_u00B6_ = FillFormatType.SOLID;
               this.spr_u203C_.spr_u252A__u2547_/* $VF was: spr┪╇ */(sprhfr, false);
               return;
            case 2:
               this.spr_u00B6_ = FillFormatType.GRADIENT;

               try {
                  this.spr_u2031_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
                  return;
               } catch (Exception exception) {
                  exception.printStackTrace();
                  return;
               }
            case 3:
               this.spr_u00B6_ = FillFormatType.PICTURE;
               this.spr_u2026_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
               return;
            case 4:
               this.spr_u00B6_ = FillFormatType.PATTERN;
               this.spr_u201D_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
               return;
            case 5:
               this.spr_u00B6_ = FillFormatType.GROUP;
         }
      }
   }

   public void spr_u2589__u2539_/* $VF was: spr▉┹ */(FillFormat fillformat1) {
      this.spr_u00B6_ = fillformat1.spr_u00B6_;
      this.spr_u203C_.spr_u25A4__u2547_/* $VF was: spr▤╇ */(fillformat1.spr_u203C_);

      FillFormat fillformat2;
      label14: {
         try {
            this.spr_u2031_.spr_u2500__u253A_/* $VF was: spr─┺ */(fillformat1.spr_u2031_);
         } catch (Exception exception) {
            fillformat2 = this;
            exception.printStackTrace();
            break label14;
         }

         fillformat2 = this;
      }

      fillformat2.spr_u2026_.spr_u2541__u253A_/* $VF was: spr╁┺ */(fillformat1.spr_u2026_);
      this.spr_u201D_.spr_u2519__u253A_/* $VF was: spr┙┺ */(fillformat1.spr_u201D_);
      this.spr_u2020_ = fillformat1.spr_u2020_;
   }

   public void spr_u2554__u253A_/* $VF was: spr╔┺ */(ISlideComponent islidecomponent) {
      this.spr_u00A9_ = islidecomponent;
   }

   public boolean isNoFill() {
      if (this.getFillType() == FillFormatType.NONE) {
         return true;
      }

      if (this.getFillType() == FillFormatType.UN_DEFINED) {
         ShapeNode a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u222F__u2026_/* $VF was: spr∯… */(), ShapeNode.class)).getShapeStyle() != null
            && a.getShapeStyle().getFillStyleIndex() != 0
            && a.getShapeStyle().getFillStyleIndex() != 1000) {
            return false;
         }

         PlaceholderEx ax;
         if ((ax = a.getPlaceholder()) != null && ax.getType().getName() != "") {
            sprzlca sprzlca = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a.getSlide(), sprnwba.class).getLayout(), sprzlca.class);

            int axx;
            for (int j = axx = 0; j < sprzlca.getShapes().getCount(); j = ++axx) {
               IShape axxx;
               if ((axxx = sprzlca.getShapes().get(axx)) != null
                  && axxx.getPlaceholder() != null
                  && ax.getType().getName().equals(axxx.getPlaceholder().getType().getName())
                  && (axxx.getFill().getFillType() != FillFormatType.NONE || axxx.getFill().getFillType() != FillFormatType.UN_DEFINED)) {
                  return false;
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public void setRotateWithShape(TriState tristate) {
      this.spr_u2020_ = tristate;
   }

   

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean equals(Object object) {
      FillFormat a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, FillFormat.class)) == null) {
         return super.equals(object);
      }

      if (this.spr_u00B6_ != a.spr_u00B6_) {
         return false;
      }

      switch (sprdgr.spr_u2031_[this.spr_u00B6_.ordinal()]) {
         case 1:
         case 2:
         case 7:
         default:
            return true;
         case 3:

            return this.spr_u201D_.equals(a.spr_u201D_) && this.spr_u2020_ == a.spr_u2020_;
         case 4:
            return this.spr_u203C_.equals(a.spr_u203C_);
         case 5:
            if (this.spr_u2031_.equals(a.spr_u2031_) && this.spr_u2020_ == a.spr_u2020_) {
               return true;
            }

            return false;
         case 6:
            return this.spr_u2026_.equals(a.spr_u2026_) && this.spr_u2020_ == a.spr_u2020_;
      }
   }

   public void setFillType(FillFormatType fillformattype) {
      if (fillformattype == FillFormatType.SOLID) {
         this.spr_u00AE_ = true;
      }

      this.spr_u00B6_ = fillformattype;
   }

   public GradientFillFormat getGradient() {
      return this.spr_u2031_;
   }

   public float getTransparency() {
      return this.spr_u201C_;
   }

   public boolean isGroupFill() {
      return this.getFillType() == FillFormatType.GROUP;
   }

   public void spr_u215D__u2539_(com.spire.presentation.packages.sprksaa arg0, com.spire.presentation.packages.sprgoca arg1) throws com.spire.presentation.packages.sprpvaa {
      com.spire.presentation.packages.sprany recoveredValue0 = com.spire.presentation.packages.sproyaa.spr_u25A1__u25A2_((com.spire.presentation.packages.sprksaa)(arg0), (int)(447));
      java.lang.Class recoveredValue1 = com.spire.presentation.packages.sprotaa.class;
      java.lang.Object recoveredValue2 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue0), (java.lang.Class)(recoveredValue1));
      com.spire.presentation.packages.sprotaa recoveredValue3 = (com.spire.presentation.packages.sprotaa)((java.lang.Object)(recoveredValue2));
      com.spire.presentation.packages.sprotaa recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprany recoveredValue5 = com.spire.presentation.packages.sproyaa.spr_u25A1__u25A2_((com.spire.presentation.packages.sprksaa)(arg0), (int)(769));
      java.lang.Class recoveredValue6 = com.spire.presentation.packages.sprotaa.class;
      java.lang.Object recoveredValue7 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue5), (java.lang.Class)(recoveredValue6));
      com.spire.presentation.packages.sprotaa recoveredValue8 = (com.spire.presentation.packages.sprotaa)((java.lang.Object)(recoveredValue7));
      com.spire.presentation.packages.sprotaa recoveredValue9 = recoveredValue8;
      java.lang.Object recoveredValue10 = null;
      com.spire.presentation.packages.sprksaa recoveredValue23;
      joinrecoveredValue11: {
if (recoveredValue9 == null) {
         recoveredValue23 = (com.spire.presentation.packages.sprksaa)((com.spire.presentation.packages.sprksaa)(recoveredValue10));
         break joinrecoveredValue11;
      } else {
         com.spire.presentation.packages.sprtxba recoveredValue13 = ((com.spire.presentation.packages.sprgoca)(arg1)).spr_u00B6_;
         com.spire.presentation.packages.sprmy recoveredValue14 = ((com.spire.presentation.packages.sprtxba)(recoveredValue13)).spr_u2021_;
         long recoveredValue15 = ((com.spire.presentation.packages.sprotaa)(recoveredValue9)).spr_u2540_();
         java.lang.Long recoveredValue16 = java.lang.Long.valueOf((long)(recoveredValue15));
         java.lang.Object recoveredValue17 = ((com.spire.presentation.packages.sprmy)(recoveredValue14)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue16));
         java.lang.Class recoveredValue18 = com.spire.presentation.packages.sprksaa.class;
         java.lang.Object recoveredValue19 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue17), (java.lang.Class)(recoveredValue18));
         com.spire.presentation.packages.sprksaa recoveredValue20 = (com.spire.presentation.packages.sprksaa)((java.lang.Object)(recoveredValue19));
         com.spire.presentation.packages.sprksaa recoveredValue21 = recoveredValue20;
         recoveredValue23 = (com.spire.presentation.packages.sprksaa)(recoveredValue21);
         break joinrecoveredValue11;
      }
      }
      com.spire.presentation.packages.sprotaa recoveredValue24 = com.spire.presentation.packages.sproyaa.spr_u322E__u20DE__u25A4_((com.spire.presentation.packages.sprksaa)(arg0), (int)(447));
      com.spire.presentation.packages.sprotaa recoveredValue25 = recoveredValue24;
      java.lang.Object recoveredValue26 = null;
      com.spire.presentation.packages.sprotaa recoveredValue32;
      joinrecoveredValue27: {
if (recoveredValue23 == null) {
         recoveredValue32 = (com.spire.presentation.packages.sprotaa)((com.spire.presentation.packages.sprotaa)(recoveredValue26));
         break joinrecoveredValue27;
      } else {
         com.spire.presentation.packages.sprotaa recoveredValue29 = com.spire.presentation.packages.sproyaa.spr_u322E__u20DE__u25A4_((com.spire.presentation.packages.sprksaa)(recoveredValue23), (int)(447));
         com.spire.presentation.packages.sprotaa recoveredValue30 = recoveredValue29;
         recoveredValue32 = (com.spire.presentation.packages.sprotaa)(recoveredValue30);
         break joinrecoveredValue27;
      }
      }
      long recoveredValue33 = 12L;
      long recoveredValue53;
      joinrecoveredValue34: {
if (recoveredValue32 == null) {
         recoveredValue53 = (long)(recoveredValue33);
         break joinrecoveredValue34;
      } else {
         long recoveredValue36 = ((com.spire.presentation.packages.sprotaa)(recoveredValue32)).spr_u2540_();
         long recoveredValue37 = (recoveredValue36 & 4294967295L);
         long recoveredValue38 = (recoveredValue37 >> 16);
         long recoveredValue39 = (recoveredValue38 & 65535L);
         long recoveredValue40 = recoveredValue39;
         long recoveredValue41 = (recoveredValue33 & 4294967295L);
         long recoveredValue42 = (recoveredValue40 & 4294967295L);
         long recoveredValue43 = (recoveredValue42 ^ -1L);
         long recoveredValue44 = (recoveredValue41 & recoveredValue43);
         long recoveredValue45 = ((com.spire.presentation.packages.sprotaa)(recoveredValue32)).spr_u2540_();
         long recoveredValue46 = (recoveredValue45 & 4294967295L);
         long recoveredValue47 = (recoveredValue40 & 4294967295L);
         long recoveredValue48 = (recoveredValue46 & recoveredValue47);
         long recoveredValue49 = (recoveredValue44 | recoveredValue48);
         long recoveredValue50 = (recoveredValue49 & 65535L);
         long recoveredValue51 = recoveredValue50;
         recoveredValue53 = (long)(recoveredValue51);
         break joinrecoveredValue34;
      }
      }
      long recoveredValue73;
      joinrecoveredValue54: {
if (recoveredValue25 == null) {
         recoveredValue73 = (long)(recoveredValue53);
         break joinrecoveredValue54;
      } else {
         long recoveredValue56 = ((com.spire.presentation.packages.sprotaa)(recoveredValue25)).spr_u2540_();
         long recoveredValue57 = (recoveredValue56 & 4294967295L);
         long recoveredValue58 = (recoveredValue57 >> 16);
         long recoveredValue59 = (recoveredValue58 & 65535L);
         long recoveredValue60 = recoveredValue59;
         long recoveredValue61 = (recoveredValue53 & 4294967295L);
         long recoveredValue62 = (recoveredValue60 & 4294967295L);
         long recoveredValue63 = (recoveredValue62 ^ -1L);
         long recoveredValue64 = (recoveredValue61 & recoveredValue63);
         long recoveredValue65 = ((com.spire.presentation.packages.sprotaa)(recoveredValue25)).spr_u2540_();
         long recoveredValue66 = (recoveredValue65 & 4294967295L);
         long recoveredValue67 = (recoveredValue60 & 4294967295L);
         long recoveredValue68 = (recoveredValue66 & recoveredValue67);
         long recoveredValue69 = (recoveredValue64 | recoveredValue68);
         long recoveredValue70 = (recoveredValue69 & 65535L);
         long recoveredValue71 = recoveredValue70;
         recoveredValue73 = (long)(recoveredValue71);
         break joinrecoveredValue54;
      }
      }
      long recoveredValue74 = (recoveredValue73 & 4294967295L);
      long recoveredValue75 = (recoveredValue74 & 16L);
      int recoveredValue76 = (recoveredValue75 > 0L ? 1 : recoveredValue75 == 0L ? 0 : -1);
      joinrecoveredValue77: {
if (recoveredValue76 != 0) {
         long recoveredValue78 = com.spire.presentation.packages.sproyaa.spr_u252E__u25A4_((com.spire.presentation.packages.sprksaa)(arg0), (com.spire.presentation.packages.sprksaa)(recoveredValue23), (int)(384), (long)(0L));
         long recoveredValue79 = recoveredValue78;
         int recoveredValue80 = (int)(recoveredValue78);
         switch ((int)(recoveredValue80)) {
            case 0: {
            com.spire.presentation.drawing.FillFormat recoveredValue81 = (com.spire.presentation.drawing.FillFormat)(this);
            looprecoveredValue82: while (true) {
               com.spire.presentation.drawing.FillFormatType recoveredValue83 = com.spire.presentation.drawing.FillFormatType.SOLID;
               ((com.spire.presentation.drawing.FillFormat)(recoveredValue81)).spr_u00B6_ = recoveredValue83;
               tryExitrecoveredValue84: {
         try {
                  com.spire.presentation.drawing.ColorFormat recoveredValue85 = ((com.spire.presentation.drawing.FillFormat)(this)).spr_u203C_;
                  ((com.spire.presentation.drawing.ColorFormat)(recoveredValue85)).spr_u2476__u2557_((com.spire.presentation.packages.sprksaa)(arg0), (com.spire.presentation.packages.sprksaa)(recoveredValue23), (int)(385), (int)(386), (long)(16777215L));
                  
                  break tryExitrecoveredValue84;
               } catch (java.lang.Exception recoveredValue87) {
                  ((java.lang.Exception)(recoveredValue87)).printStackTrace();
                  
                  break tryExitrecoveredValue84;
               }
               }
               
               break joinrecoveredValue77;
            }
            }
            case 1: {
            com.spire.presentation.drawing.FillFormatType recoveredValue90 = com.spire.presentation.drawing.FillFormatType.PATTERN;
            ((com.spire.presentation.drawing.FillFormat)(this)).spr_u00B6_ = recoveredValue90;
            com.spire.presentation.drawing.PatternFillFormat recoveredValue91 = ((com.spire.presentation.drawing.FillFormat)(this)).spr_u201D_;
            ((com.spire.presentation.drawing.PatternFillFormat)(recoveredValue91)).spr_u215D__u2539_((com.spire.presentation.packages.sprksaa)(arg0), (com.spire.presentation.packages.sprgoca)(arg1));
            
            break joinrecoveredValue77;
            }
            case 2: {
            com.spire.presentation.drawing.FillFormatType recoveredValue93 = com.spire.presentation.drawing.FillFormatType.PICTURE;
            ((com.spire.presentation.drawing.FillFormat)(this)).spr_u00B6_ = recoveredValue93;
            com.spire.presentation.drawing.PictureFillFormat recoveredValue94 = ((com.spire.presentation.drawing.FillFormat)(this)).spr_u2026_;
            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue94)).spr_u25A2__u2539_((com.spire.presentation.packages.sprksaa)(arg0), (com.spire.presentation.packages.sprgoca)(arg1));
            
            break joinrecoveredValue77;
            }
            case 3: {
            com.spire.presentation.drawing.FillFormatType recoveredValue96 = com.spire.presentation.drawing.FillFormatType.PICTURE;
            ((com.spire.presentation.drawing.FillFormat)(this)).spr_u00B6_ = recoveredValue96;
            com.spire.presentation.drawing.PictureFillFormat recoveredValue97 = ((com.spire.presentation.drawing.FillFormat)(this)).spr_u2026_;
            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue97)).spr_u2510__u253A_((com.spire.presentation.packages.sprksaa)(arg0), (com.spire.presentation.packages.sprgoca)(arg1));
            
            break joinrecoveredValue77;
            }
            case 4: case 5: case 6: case 7: {
            com.spire.presentation.drawing.FillFormatType recoveredValue99 = com.spire.presentation.drawing.FillFormatType.GRADIENT;
            ((com.spire.presentation.drawing.FillFormat)(this)).spr_u00B6_ = recoveredValue99;
            tryExitrecoveredValue100: {
      try {
               com.spire.presentation.drawing.GradientFillFormat recoveredValue101 = ((com.spire.presentation.drawing.FillFormat)(this)).spr_u2031_;
               ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue101)).spr_u2546__u253A_((com.spire.presentation.packages.sprksaa)(arg0), (com.spire.presentation.packages.sprksaa)(recoveredValue23), (com.spire.presentation.packages.sprgoca)(arg1));
               
               break tryExitrecoveredValue100;
            } catch (java.lang.Exception recoveredValue103) {
               ((java.lang.Exception)(recoveredValue103)).printStackTrace();
               
               break tryExitrecoveredValue100;
            }
            }
            
            break joinrecoveredValue77;
            }
            case 8: default: {
            com.spire.presentation.drawing.FillFormatType recoveredValue106 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
            ((com.spire.presentation.drawing.FillFormat)(this)).spr_u00B6_ = recoveredValue106;
            
            break joinrecoveredValue77;
            }
            case 9: {
            com.spire.presentation.ISlideComponent recoveredValue108 = ((com.spire.presentation.drawing.FillFormat)(this)).spr_u00A9_;
            boolean recoveredValue109 = ((java.lang.Object)(recoveredValue108) instanceof com.spire.presentation.packages.sprenr);
            if ((recoveredValue109 ? 1 : 0) == 0) {
               
               break joinrecoveredValue77;
            } else {
               com.spire.presentation.ISlideComponent recoveredValue111 = ((com.spire.presentation.drawing.FillFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprenr recoveredValue112 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue111));
               com.spire.presentation.packages.sprenr recoveredValue113 = recoveredValue112;
               ((com.spire.presentation.packages.sprenr)(recoveredValue113)).setUseBackgroundFill((boolean)(((1 & 1) != 0)));
               
               break joinrecoveredValue77;
            }
            }
         }
      } else {
         long recoveredValue115 = com.spire.presentation.packages.sproyaa.spr_u252E__u25A4_((com.spire.presentation.packages.sprksaa)(arg0), (com.spire.presentation.packages.sprksaa)(recoveredValue23), (int)(384), (long)(0L));
         int recoveredValue116 = (recoveredValue115 > 0L ? 1 : recoveredValue115 == 0L ? 0 : -1);
         if (recoveredValue116 != 0) {
            long recoveredValue117 = com.spire.presentation.packages.sproyaa.spr_u252E__u25A4_((com.spire.presentation.packages.sprksaa)(arg0), (com.spire.presentation.packages.sprksaa)(recoveredValue23), (int)(384), (long)(0L));
            long recoveredValue118 = recoveredValue117;
            int recoveredValue119 = (int)(recoveredValue117);
            switch ((int)(recoveredValue119)) {
               case 0: {
               com.spire.presentation.drawing.FillFormat recoveredValue120 = (com.spire.presentation.drawing.FillFormat)(this);
               looprecoveredValue121: while (true) {
                  com.spire.presentation.drawing.FillFormatType recoveredValue122 = com.spire.presentation.drawing.FillFormatType.SOLID;
                  ((com.spire.presentation.drawing.FillFormat)(recoveredValue120)).spr_u00B6_ = recoveredValue122;
                  tryExitrecoveredValue123: {
            try {
                     com.spire.presentation.drawing.ColorFormat recoveredValue124 = ((com.spire.presentation.drawing.FillFormat)(this)).spr_u203C_;
                     ((com.spire.presentation.drawing.ColorFormat)(recoveredValue124)).spr_u2476__u2557_((com.spire.presentation.packages.sprksaa)(arg0), (com.spire.presentation.packages.sprksaa)(recoveredValue23), (int)(385), (int)(386), (long)(16777215L));
                     
                     break tryExitrecoveredValue123;
                  } catch (java.lang.Exception recoveredValue126) {
                     ((java.lang.Exception)(recoveredValue126)).printStackTrace();
                     
                     break tryExitrecoveredValue123;
                  }
                  }
                  
                  break joinrecoveredValue77;
               }
               }
               case 1: {
               com.spire.presentation.drawing.FillFormatType recoveredValue129 = com.spire.presentation.drawing.FillFormatType.PATTERN;
               ((com.spire.presentation.drawing.FillFormat)(this)).spr_u00B6_ = recoveredValue129;
               com.spire.presentation.drawing.PatternFillFormat recoveredValue130 = ((com.spire.presentation.drawing.FillFormat)(this)).spr_u201D_;
               ((com.spire.presentation.drawing.PatternFillFormat)(recoveredValue130)).spr_u215D__u2539_((com.spire.presentation.packages.sprksaa)(arg0), (com.spire.presentation.packages.sprgoca)(arg1));
               
               break joinrecoveredValue77;
               }
               case 2: {
               com.spire.presentation.drawing.FillFormatType recoveredValue132 = com.spire.presentation.drawing.FillFormatType.PICTURE;
               ((com.spire.presentation.drawing.FillFormat)(this)).spr_u00B6_ = recoveredValue132;
               com.spire.presentation.drawing.PictureFillFormat recoveredValue133 = ((com.spire.presentation.drawing.FillFormat)(this)).spr_u2026_;
               ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue133)).spr_u25A2__u2539_((com.spire.presentation.packages.sprksaa)(arg0), (com.spire.presentation.packages.sprgoca)(arg1));
               
               break joinrecoveredValue77;
               }
               case 3: {
               com.spire.presentation.drawing.FillFormatType recoveredValue135 = com.spire.presentation.drawing.FillFormatType.PICTURE;
               ((com.spire.presentation.drawing.FillFormat)(this)).spr_u00B6_ = recoveredValue135;
               com.spire.presentation.drawing.PictureFillFormat recoveredValue136 = ((com.spire.presentation.drawing.FillFormat)(this)).spr_u2026_;
               ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue136)).spr_u2510__u253A_((com.spire.presentation.packages.sprksaa)(arg0), (com.spire.presentation.packages.sprgoca)(arg1));
               
               break joinrecoveredValue77;
               }
               case 4: case 5: case 6: case 7: {
               com.spire.presentation.drawing.FillFormatType recoveredValue138 = com.spire.presentation.drawing.FillFormatType.GRADIENT;
               ((com.spire.presentation.drawing.FillFormat)(this)).spr_u00B6_ = recoveredValue138;
               tryExitrecoveredValue139: {
         try {
                  com.spire.presentation.drawing.GradientFillFormat recoveredValue140 = ((com.spire.presentation.drawing.FillFormat)(this)).spr_u2031_;
                  ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue140)).spr_u2546__u253A_((com.spire.presentation.packages.sprksaa)(arg0), (com.spire.presentation.packages.sprksaa)(recoveredValue23), (com.spire.presentation.packages.sprgoca)(arg1));
                  
                  break tryExitrecoveredValue139;
               } catch (java.lang.Exception recoveredValue142) {
                  ((java.lang.Exception)(recoveredValue142)).printStackTrace();
                  
                  break tryExitrecoveredValue139;
               }
               }
               
               break joinrecoveredValue77;
               }
               case 8: default: {
               com.spire.presentation.drawing.FillFormatType recoveredValue145 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
               ((com.spire.presentation.drawing.FillFormat)(this)).spr_u00B6_ = recoveredValue145;
               
               break joinrecoveredValue77;
               }
               case 9: {
               com.spire.presentation.ISlideComponent recoveredValue147 = ((com.spire.presentation.drawing.FillFormat)(this)).spr_u00A9_;
               boolean recoveredValue148 = ((java.lang.Object)(recoveredValue147) instanceof com.spire.presentation.packages.sprenr);
               if ((recoveredValue148 ? 1 : 0) == 0) {
                  
                  break joinrecoveredValue77;
               } else {
                  com.spire.presentation.ISlideComponent recoveredValue150 = ((com.spire.presentation.drawing.FillFormat)(this)).spr_u00A9_;
                  com.spire.presentation.packages.sprenr recoveredValue151 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue150));
                  com.spire.presentation.packages.sprenr recoveredValue152 = recoveredValue151;
                  ((com.spire.presentation.packages.sprenr)(recoveredValue152)).setUseBackgroundFill((boolean)(((1 & 1) != 0)));
                  
                  break joinrecoveredValue77;
               }
               }
            }
         } else {
            com.spire.presentation.drawing.FillFormatType recoveredValue154 = com.spire.presentation.drawing.FillFormatType.NONE;
            ((com.spire.presentation.drawing.FillFormat)(this)).spr_u00B6_ = recoveredValue154;
            
            break joinrecoveredValue77;
         }
      }
      }
      com.spire.presentation.packages.sprmyaa recoveredValue156 = ((com.spire.presentation.packages.sprksaa)(arg0)).spr_u2556__u25A4_();
      com.spire.presentation.packages.sprmyaa recoveredValue157 = recoveredValue156;
      com.spire.presentation.packages.sprotaa recoveredValue170;
      joinrecoveredValue158: {
if (recoveredValue156 == null) {
         recoveredValue170 = (com.spire.presentation.packages.sprotaa)(recoveredValue25);
         break joinrecoveredValue158;
      } else {
         com.spire.presentation.packages.sprfuaa recoveredValue160 = ((com.spire.presentation.packages.sprvqaa)(recoveredValue157)).spr_u25A5__u251F_();
         if (recoveredValue160 == null) {
            recoveredValue170 = (com.spire.presentation.packages.sprotaa)(recoveredValue25);
            break joinrecoveredValue158;
         } else {
            com.spire.presentation.packages.sprfuaa recoveredValue162 = ((com.spire.presentation.packages.sprvqaa)(recoveredValue157)).spr_u25A5__u251F_();
            java.lang.Integer recoveredValue163 = java.lang.Integer.valueOf((int)(447));
            java.lang.Object recoveredValue164 = ((com.spire.presentation.packages.sprfuaa)(recoveredValue162)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue163));
            java.lang.Class recoveredValue165 = com.spire.presentation.packages.sprotaa.class;
            java.lang.Object recoveredValue166 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue164), (java.lang.Class)(recoveredValue165));
            com.spire.presentation.packages.sprotaa recoveredValue167 = (com.spire.presentation.packages.sprotaa)((java.lang.Object)(recoveredValue166));
            com.spire.presentation.packages.sprotaa recoveredValue168 = recoveredValue167;
            recoveredValue170 = (com.spire.presentation.packages.sprotaa)(recoveredValue168);
            break joinrecoveredValue158;
         }
      }
      }
      com.spire.presentation.packages.sprotaa recoveredValue176;
      joinrecoveredValue171: {
if (recoveredValue170 != null) {
         recoveredValue176 = (com.spire.presentation.packages.sprotaa)(recoveredValue170);
         break joinrecoveredValue171;
      } else {
         com.spire.presentation.packages.sprotaa recoveredValue173 = com.spire.presentation.packages.sproyaa.spr_u322E__u20DE__u25A4_((com.spire.presentation.packages.sprksaa)(arg0), (int)(447));
         com.spire.presentation.packages.sprotaa recoveredValue174 = recoveredValue173;
         recoveredValue176 = (com.spire.presentation.packages.sprotaa)(recoveredValue174);
         break joinrecoveredValue171;
      }
      }
      java.lang.Object recoveredValue177 = null;
      com.spire.presentation.packages.sprotaa recoveredValue199;
      com.spire.presentation.packages.sprmyaa recoveredValue200;
      joinrecoveredValue178: {
if (recoveredValue23 == null) {
         recoveredValue199 = (com.spire.presentation.packages.sprotaa)((com.spire.presentation.packages.sprotaa)(recoveredValue177));
recoveredValue200 = (com.spire.presentation.packages.sprmyaa)(recoveredValue157);
         break joinrecoveredValue178;
      } else {
         com.spire.presentation.packages.sprmyaa recoveredValue180 = ((com.spire.presentation.packages.sprksaa)(recoveredValue23)).spr_u2556__u25A4_();
         com.spire.presentation.packages.sprmyaa recoveredValue181 = recoveredValue180;
         com.spire.presentation.packages.sprotaa recoveredValue194;
         joinrecoveredValue182: {
   if (recoveredValue180 == null) {
            recoveredValue194 = (com.spire.presentation.packages.sprotaa)((com.spire.presentation.packages.sprotaa)(recoveredValue177));
            break joinrecoveredValue182;
         } else {
            com.spire.presentation.packages.sprfuaa recoveredValue184 = ((com.spire.presentation.packages.sprvqaa)(recoveredValue181)).spr_u25A5__u251F_();
            if (recoveredValue184 == null) {
               recoveredValue194 = (com.spire.presentation.packages.sprotaa)((com.spire.presentation.packages.sprotaa)(recoveredValue177));
               break joinrecoveredValue182;
            } else {
               com.spire.presentation.packages.sprfuaa recoveredValue186 = ((com.spire.presentation.packages.sprvqaa)(recoveredValue181)).spr_u25A5__u251F_();
               java.lang.Integer recoveredValue187 = java.lang.Integer.valueOf((int)(447));
               java.lang.Object recoveredValue188 = ((com.spire.presentation.packages.sprfuaa)(recoveredValue186)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue187));
               java.lang.Class recoveredValue189 = com.spire.presentation.packages.sprotaa.class;
               java.lang.Object recoveredValue190 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue188), (java.lang.Class)(recoveredValue189));
               com.spire.presentation.packages.sprotaa recoveredValue191 = (com.spire.presentation.packages.sprotaa)((java.lang.Object)(recoveredValue190));
               com.spire.presentation.packages.sprotaa recoveredValue192 = recoveredValue191;
               recoveredValue194 = (com.spire.presentation.packages.sprotaa)(recoveredValue192);
               break joinrecoveredValue182;
            }
         }
         }
         if (recoveredValue194 != null) {
            recoveredValue199 = (com.spire.presentation.packages.sprotaa)(recoveredValue194);
recoveredValue200 = (com.spire.presentation.packages.sprmyaa)(recoveredValue181);
            break joinrecoveredValue178;
         } else {
            com.spire.presentation.packages.sprotaa recoveredValue196 = com.spire.presentation.packages.sproyaa.spr_u322E__u20DE__u25A4_((com.spire.presentation.packages.sprksaa)(recoveredValue23), (int)(447));
            com.spire.presentation.packages.sprotaa recoveredValue197 = recoveredValue196;
            recoveredValue199 = (com.spire.presentation.packages.sprotaa)(recoveredValue197);
recoveredValue200 = (com.spire.presentation.packages.sprmyaa)(recoveredValue181);
            break joinrecoveredValue178;
         }
      }
      }
      long recoveredValue233;
      long recoveredValue234;
      joinrecoveredValue201: {
if (recoveredValue176 == null) {
         long recoveredValue208;
         joinrecoveredValue202: {
   if (recoveredValue199 == null) {
            recoveredValue208 = (long)(4294967295L);
            break joinrecoveredValue202;
         } else {
            long recoveredValue204 = ((com.spire.presentation.packages.sprotaa)(recoveredValue199)).spr_u2540_();
            long recoveredValue205 = (recoveredValue204 & 4294967295L);
            long recoveredValue206 = (recoveredValue205 & 65535L);
            recoveredValue208 = (long)(recoveredValue206);
            break joinrecoveredValue202;
         }
         }
         long recoveredValue209 = recoveredValue208;
         recoveredValue233 = (long)(recoveredValue209);
recoveredValue234 = (long)(recoveredValue209);
         break joinrecoveredValue201;
      } else {
         if (recoveredValue199 == null) {
            long recoveredValue211 = ((com.spire.presentation.packages.sprotaa)(recoveredValue176)).spr_u2540_();
            long recoveredValue212 = (recoveredValue211 & 4294967295L);
            long recoveredValue213 = (recoveredValue212 & 65535L);
            long recoveredValue214 = recoveredValue213;
            recoveredValue233 = (long)(recoveredValue214);
recoveredValue234 = (long)(recoveredValue213);
            break joinrecoveredValue201;
         } else {
            long recoveredValue216 = ((com.spire.presentation.packages.sprotaa)(recoveredValue176)).spr_u2540_();
            long recoveredValue217 = (recoveredValue216 & 4294967295L);
            long recoveredValue218 = (recoveredValue217 >> 16);
            long recoveredValue219 = recoveredValue218;
            long recoveredValue220 = ((com.spire.presentation.packages.sprotaa)(recoveredValue199)).spr_u2540_();
            long recoveredValue221 = (recoveredValue220 & 4294967295L);
            long recoveredValue222 = (recoveredValue219 & 4294967295L);
            long recoveredValue223 = (recoveredValue222 ^ -1L);
            long recoveredValue224 = (recoveredValue221 & recoveredValue223);
            long recoveredValue225 = ((com.spire.presentation.packages.sprotaa)(recoveredValue176)).spr_u2540_();
            long recoveredValue226 = (recoveredValue225 & 4294967295L);
            long recoveredValue227 = (recoveredValue219 & 4294967295L);
            long recoveredValue228 = (recoveredValue226 & recoveredValue227);
            long recoveredValue229 = (recoveredValue224 | recoveredValue228);
            long recoveredValue230 = (recoveredValue229 & 65535L);
            long recoveredValue231 = recoveredValue230;
            recoveredValue233 = (long)(recoveredValue231);
recoveredValue234 = (long)(recoveredValue230);
            break joinrecoveredValue201;
         }
      }
      }
      long recoveredValue235 = (recoveredValue234 & 4294967295L);
      int recoveredValue236 = (recoveredValue235 > 4294967295L ? 1 : recoveredValue235 == 4294967295L ? 0 : -1);
      if (!(recoveredValue236 != 0)) {
         com.spire.presentation.TriState recoveredValue237 = com.spire.presentation.TriState.NULL;
         ((com.spire.presentation.drawing.FillFormat)(this)).spr_u2020_ = recoveredValue237;
         return;
      }
      long recoveredValue238 = (recoveredValue233 & 4294967295L);
      long recoveredValue239 = (recoveredValue238 & 32L);
      int recoveredValue240 = (recoveredValue239 > 0L ? 1 : recoveredValue239 == 0L ? 0 : -1);
      com.spire.presentation.TriState recoveredValue246;
      joinrecoveredValue241: {
if (recoveredValue240 == 0) {
         com.spire.presentation.TriState recoveredValue242 = com.spire.presentation.TriState.FALSE;
         recoveredValue246 = (com.spire.presentation.TriState)(recoveredValue242);
         break joinrecoveredValue241;
      } else {
         com.spire.presentation.TriState recoveredValue244 = com.spire.presentation.TriState.TRUE;
         recoveredValue246 = (com.spire.presentation.TriState)(recoveredValue244);
         break joinrecoveredValue241;
      }
      }
      ((com.spire.presentation.drawing.FillFormat)(this)).spr_u2020_ = recoveredValue246;
      return;
   }

   public ISlideComponent spr_u222F__u2026_/* $VF was: spr∯… */() {
      return this.spr_u00A9_;
   }

   public FillFormatType getFillType() {
      return this.spr_u00B6_;
   }

   @Override
   public int hashCode() {
      return 33794;
   }

   public void isGroupFill(boolean i) {
      if (i) {
         this.setFillType(FillFormatType.GROUP);
      } else {
         this.setFillType(FillFormatType.NONE);
      }
   }

   static {
      String[] astring1 = new String[6];
      boolean flag = true;
      astring1[0] = "noFill";
      astring1[1] = "solidFill";
      astring1[2] = "gradFill";
      astring1[3] = "blipFill";
      astring1[4] = "pattFill";
      astring1[5] = "grpFill";
      spr_u2019_ = astring1;
      String[] astring = new String[6];
      boolean flag1 = true;
      astring[0] = "noFill";
      astring[1] = "solidFill";
      astring[2] = "gradFill";
      astring[3] = "blipFill";
      astring[4] = "pattFill";
      astring[5] = "grpFill";
      spr_u2018_ = new sprusca(astring);
   }

   @Override
   public ActiveSlide getSlide() throws Exception {
      return this.spr_u00A9_ != null ? this.spr_u00A9_.getSlide() : null;
   }

   public TriState getRotateWithShape() {
      return this.spr_u2020_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr sprhfrx = null;
      int i = 0;
      int j;
      switch (sprdgr.spr_u2031_[this.spr_u00B6_.ordinal()]) {
         case 1:
         default:
            return;
         case 2:

            sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("noFill", s);
            j = i;
            break;
         case 3:
            sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("pattFill", s);
            j = i;
            this.spr_u201D_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx);
            break;
         case 4:
            this.spr_u203C_.spr_u2521__u2557_/* $VF was: spr┡╗ */(sprhfr, "solidFill", true);
            j = i;
            break;
         case 5:
            sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("gradFill", s);
            j = 1;
            this.spr_u2031_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx);
            boolean flag1 = true;
            break;
         case 6:
            sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("blipFill", s);
            j = 1;
            this.spr_u2026_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx);
            boolean flag = true;
            break;
         case 7:
            sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("grpFill", s);
            j = i;
      }

      if (j != 0) {
         sprhfrx.spr_u3004__u253B_/* $VF was: spr〄┻ */("rotWithShape", "", this.spr_u2020_);
      }
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr sprhfrx = sprhfr.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u2019_, s);
      this.spr_u2527__u2539_/* $VF was: spr┧┹ */(sprhfrx);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2449__u253A_/* $VF was: spr⑉┺ */(sprmoz sprmoz, sprcjz sprcjz) throws Exception {
      switch (sprdgr.spr_u201D_[sprmoz.spr_u250E__u2594_/* $VF was: spr┎▔ */().ordinal()]) {
         case 1:

            this.setFillType(FillFormatType.SOLID);
            this.spr_u203C_.spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmoz.spr_u257F__u00AC_/* $VF was: spr╿¬ */());
            return;
         case 2:
            this.setFillType(FillFormatType.PICTURE);
            this.getPictureFill().spr_u2449__u253A_/* $VF was: spr⑉┺ */(sprmoz, sprcjz);
            return;
         case 3:
            this.setFillType(FillFormatType.GRADIENT);
            sprnqz ax;
            if ((ax = sprcjz.spr_u203C_.spr_u2326__u2593_/* $VF was: spr⌦▓ */(sprmoz.spr_u257B__u2593_/* $VF was: spr╻▓ */())) != null) {
               this.getGradient().spr_u2503__u253A_/* $VF was: spr┃┺ */(ax);
               return;
            }
            break;
         case 4:
            this.setFillType(FillFormatType.PATTERN);
            spromz a;
            if ((a = sprcjz.spr_u203C_.spr_u2505__u2593_/* $VF was: spr┅▓ */(sprmoz.spr_u2516__u2594_/* $VF was: spr┖▔ */())) != null) {
               this.getPattern().spr_u2540__u253A_/* $VF was: spr╀┺ */(a);
               return;
            }
            break;
         default:
            this.setFillType(FillFormatType.NONE);
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr sprhfrx = null;
      int i = 0;
      int j;
      switch (sprdgr.spr_u2031_[this.spr_u00B6_.ordinal()]) {
         case 1:
         default:
            sprhfr.spr_u322C__u20DD__u253B_/* $VF was: spr㈬⃝┻ */(spr_u2019_, s);
            j = i;
            break;
         case 2:

            sprhfr.spr_u2536__u253B_/* $VF was: spr┶┻ */(spr_u2019_, "noFill", s);
            j = i;
            break;
         case 3:
            sprhfrx = sprhfr.spr_u2536__u253B_/* $VF was: spr┶┻ */(spr_u2019_, "pattFill", s);
            j = i;
            this.spr_u201D_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx);
            break;
         case 4:
            sprhfr.spr_u322C__u20DD__u253B_/* $VF was: spr㈬⃝┻ */(spr_u2019_, s);
            j = i;
            this.spr_u203C_.spr_u2447__u2557_/* $VF was: spr⑇╗ */(sprhfr, "solidFill", true);
            break;
         case 5:
            sprhfrx = sprhfr.spr_u2536__u253B_/* $VF was: spr┶┻ */(spr_u2019_, "gradFill", s);
            j = 1;
            this.spr_u2031_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx);
            boolean flag1 = true;
            break;
         case 6:
            sprhfrx = sprhfr.spr_u2536__u253B_/* $VF was: spr┶┻ */(spr_u2019_, "blipFill", s);
            j = 1;
            this.spr_u2026_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx);
            boolean flag = true;
            break;
         case 7:
            sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("grpFill", s);
            j = i;
      }

      if (j != 0) {
         sprhfrx.spr_u3004__u253B_/* $VF was: spr〄┻ */("rotWithShape", "", this.spr_u2020_);
      }
   }

   public void setTransparency(float f) {
      this.spr_u201C_ = f;
   }

   @Override
   public Presentation getPresentation() throws Exception {
      return this.spr_u00A9_ != null ? this.spr_u00A9_.getPresentation() : null;
   }

   public ColorFormat getSolidColor() {
      return this.spr_u203C_;
   }


   public FillFormat(com.spire.presentation.ISlideComponent arg0) {
      super();
      this.spr_u201C_ = 0.0F;
      this.spr_u00AE_ = ((0 & 1) != 0);
      com.spire.presentation.drawing.FillFormatType recoveredValue0 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
      this.spr_u00B6_ = recoveredValue0;
      tryExitrecoveredValue1: {
try {
         com.spire.presentation.drawing.ColorFormat recoveredValue4 = new com.spire.presentation.drawing.ColorFormat((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.KnownColors)((com.spire.presentation.KnownColors.BLACK)));
         this.spr_u203C_ = recoveredValue4;
         
         break tryExitrecoveredValue1;
      } catch (java.lang.Exception recoveredValue6) {
         ((java.lang.Exception)(recoveredValue6)).printStackTrace();
         this.spr_u00A9_ = arg0;
         com.spire.presentation.drawing.GradientFillFormat recoveredValue8 = new com.spire.presentation.drawing.GradientFillFormat((com.spire.presentation.ISlideComponent)(this));
         this.spr_u2031_ = recoveredValue8;
         com.spire.presentation.drawing.PictureFillFormat recoveredValue10 = new com.spire.presentation.drawing.PictureFillFormat((com.spire.presentation.ISlideComponent)(this));
         this.spr_u2026_ = recoveredValue10;
         com.spire.presentation.drawing.PatternFillFormat recoveredValue12 = new com.spire.presentation.drawing.PatternFillFormat((com.spire.presentation.ISlideComponent)(this));
         this.spr_u201D_ = recoveredValue12;
         com.spire.presentation.TriState recoveredValue13 = com.spire.presentation.TriState.NULL;
         this.spr_u2020_ = recoveredValue13;
         return;
      }
      }
      this.spr_u00A9_ = arg0;
      com.spire.presentation.drawing.GradientFillFormat recoveredValue15 = new com.spire.presentation.drawing.GradientFillFormat((com.spire.presentation.ISlideComponent)(this));
      this.spr_u2031_ = recoveredValue15;
      com.spire.presentation.drawing.PictureFillFormat recoveredValue17 = new com.spire.presentation.drawing.PictureFillFormat((com.spire.presentation.ISlideComponent)(this));
      this.spr_u2026_ = recoveredValue17;
      com.spire.presentation.drawing.PatternFillFormat recoveredValue19 = new com.spire.presentation.drawing.PatternFillFormat((com.spire.presentation.ISlideComponent)(this));
      this.spr_u201D_ = recoveredValue19;
      com.spire.presentation.TriState recoveredValue20 = com.spire.presentation.TriState.NULL;
      this.spr_u2020_ = recoveredValue20;
      return;
   }
}
