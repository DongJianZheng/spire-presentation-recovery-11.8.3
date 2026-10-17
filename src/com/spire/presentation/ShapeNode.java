package com.spire.presentation;

import com.spire.presentation.collections.ShapeAdjustCollection;
import com.spire.presentation.drawing.ColorType;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.EffectStyle;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.FormatThreeD;
import com.spire.presentation.drawing.GlowEffect;
import com.spire.presentation.drawing.GradientStop;
import com.spire.presentation.drawing.GraphicFrame;
import com.spire.presentation.drawing.OuterShadowEffect;
import com.spire.presentation.drawing.PictureFillType;
import com.spire.presentation.drawing.ReflectionEffect;
import com.spire.presentation.packages.spraeca;
import com.spire.presentation.packages.spragp;
import com.spire.presentation.packages.spralq;
import com.spire.presentation.packages.sprcjz;
import com.spire.presentation.packages.sprdrja;
import com.spire.presentation.packages.sprdtz;
import com.spire.presentation.packages.sprefa;
import com.spire.presentation.packages.spreiba;
import com.spire.presentation.packages.sprenr;
import com.spire.presentation.packages.sprepr;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfcba;
import com.spire.presentation.packages.sprfrja;
import com.spire.presentation.packages.sprgeja;
import com.spire.presentation.packages.sprgmja;
import com.spire.presentation.packages.sprgoca;
import com.spire.presentation.packages.sprhcr;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprhjca;
import com.spire.presentation.packages.sprhzba;
import com.spire.presentation.packages.spricja;
import com.spire.presentation.packages.sprimz;
import com.spire.presentation.packages.sprjwaa;
import com.spire.presentation.packages.sprksaa;
import com.spire.presentation.packages.sprmgba;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprmsca;
import com.spire.presentation.packages.sprmy;
import com.spire.presentation.packages.sprneca;
import com.spire.presentation.packages.sprodr;
import com.spire.presentation.packages.sprokz;
import com.spire.presentation.packages.sprouaa;
import com.spire.presentation.packages.sprpgja;
import com.spire.presentation.packages.sprpwba;
import com.spire.presentation.packages.sprqbca;
import com.spire.presentation.packages.sprqgp;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprszq;
import com.spire.presentation.packages.sprucr;
import com.spire.presentation.packages.spruzaa;
import com.spire.presentation.packages.sprvba;
import com.spire.presentation.packages.sprvkja;
import com.spire.presentation.packages.sprvwq;
import com.spire.presentation.packages.sprwkca;
import com.spire.presentation.packages.sprxhz;
import com.spire.presentation.packages.sprxzq;
import com.spire.presentation.packages.spryar;
import com.spire.presentation.packages.sprybba;
import com.spire.presentation.packages.sprzmz;
import com.spire.presentation.packages.sprzsaa;
import com.spire.presentation.packages.sprzwba;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public abstract class ShapeNode extends Shape {
   public static final int spr_u2026_ = 1 + ShapeElementFillSource.OWN_FILL.getValue();
   public ShapeStyleEx spr_u203C_ ;
   private ShapeAdjustCollection spr_u201D_;
   public sprepr spr_u2031_ ;

   @Override
   public void spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz sprdtz, spraeca spraeca) throws Exception {
      if (!this.isHidden()) {
         if (this.getClick() != null) {
            sprdtz.spr_u2516__u25A0_/* $VF was: spr┖■ */(this.getClick());
            this.getClick().spr_u2013_ = this.getSlide();
         }

         Shape[] a;
         GraphicFrame ax;
         GraphicFrame graphicframe2 = ax = this.spr_u246B__u253F_/* $VF was: spr⑫┿ */(a = this.spr_u2510__u253F_/* $VF was: spr┐┿ */());
         float axx = graphicframe2.getLeft();
         float axxx = graphicframe2.getTop();
         float axxxx = graphicframe2.getWidth();
         float f3 = graphicframe2.getHeight();
         if (!Float.isNaN(axx) && !Float.isNaN(axxx) && !Float.isNaN(axxxx) && !Float.isNaN(f3)) {
            label197: {
               if (this instanceof sprmsca
                  && this.getLine() != null
                  && this.getLine().getFillFormat() != null
                  && this.getLine().getFillFormat().getFillType() == FillFormatType.GRADIENT) {
                  if (axxxx == 0.0F) {
                     axxxx = (float)this.getLine().getWidth();
                     break label197;
                  }

                  if (f3 == 0.0F) {
                     f3 = (float)this.getLine().getWidth();
                  }
               }

            }

            if (this.getShapeType() == ShapeType.LINE
               && sprdtz.spr_u00A9_ == FileFormat.XPS
               && this.getLine().getLineBeginType() == LineEndType.UN_DEFINED
               && this.getLine().getLineEndType() == LineEndType.UN_DEFINED
               && this.getFrame().getHeight() == 0.0F) {
               ax.isFlipX(false);
            }

            sprdtz.spr_u2523__u250B_/* $VF was: spr┣┋ */(spr_u25A2__u253F_/* $VF was: spr▢┿ */(ax));
            if ((ax.isFlipX() || ax.isFlipY())
               && ax.getRotation() == 0.0F
               && this.getFill().getFillType() == FillFormatType.PICTURE
               && this.getFill().getRotateWithShape() == TriState.FALSE) {
               GraphicFrame graphicframe1 = new GraphicFrame(
                  ax.getLeft(), ax.getTop(), ax.getWidth(), ax.getHeight(), ax.isFlipX(), ax.isFlipY(), ax.getRotation()
               );
               sprdtz.spr_u00B6_ = spr_u25A2__u253F_/* $VF was: spr▢┿ */(graphicframe1);
            }

            sprepr sprepr;
            label182: {
               sprepr = this.spr_u2031_;
               int axxxxx;
               if (this.spr_u2031_.spr_u2584__u253D_/* $VF was: spr▄┽ */() == ShapeType.NONE) {
                  for (int k = axxxxx = 0; k < a.length; k = ++axxxxx) {
                     ShapeNode axxxxxx;
                     if ((axxxxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a[axxxxx], ShapeNode.class)) != null
                        && axxxxxx.spr_u2031_.spr_u2584__u253D_/* $VF was: spr▄┽ */() != ShapeType.NONE) {
                        sprepr = axxxxxx.spr_u2031_;
                        break label182;
                     }
                  }
               }

            }

            if (this.spr_u3020__u253E_/* $VF was: spr〠┾ */() && this.getEffectDag().getSoftEdgeEffect().getRadius() != 0.0) {
               axxxx = (float)(axxxx - axxxx * 4.0F / 12.0F * this.getEffectDag().getSoftEdgeEffect().getRadius() / 100.0);
               f3 = (float)(f3 - f3 * 7.0F / 12.0F * this.getEffectDag().getSoftEdgeEffect().getRadius() / 100.0);
            }

            sprneca[] asprneca = sprepr.spr_u258D__u253E_/* $VF was: spr▍┾ */(this, axx, axxx, axxxx, f3);
            sprneca[] asprneca1;
            if (this.getEffectDag().getFillOverlayEffect() != null && this.getEffectDag().getFillOverlayEffect().getFillFormat() != null) {
               asprneca1 = asprneca;
               this.spr_u00B6__u2540_/* $VF was: spr¶╀ */(sprdtz, spraeca, asprneca, ax, this.getEffectDag().getFillOverlayEffect().getFillFormat(), a);
            } else if (this.getEffectDag().getOuterShadowEffect() != null) {
               this.spr_u215D__u253E_/* $VF was: spr⅝┾ */(sprdtz, spraeca, sprepr, ax, a);
               asprneca1 = asprneca;
            } else {
               if (!this.getEffectDag().spr_u2020_ && this.spr_u203C_ != null && this.spr_u203C_.getEffectStyleIndex() > 0L) {
                  EffectStyle effectstyle = this.getParent().getTheme().getFormatScheme().getEffectStyles().get((int)this.spr_u203C_.getEffectStyleIndex() - 1);
                  if (this.getFill().getFillType() == FillFormatType.SOLID
                     && effectstyle.getEffectDag() != null
                     && effectstyle.getEffectDag().getOuterShadowEffect() != null) {
                     this.spr_u203C__u253F_/* $VF was: spr‼┿ */(sprdtz, spraeca, sprepr, ax, a, effectstyle.getEffectDag());
                  }
               }

               asprneca1 = asprneca;
            }

            if (asprneca1.length != 0) {
               sprmgba axxxxx;
               sprmgba sprmgbax;
               if ((axxxxx = this.spr_u232B__u2540_/* $VF was: spr⌫╀ */(ax, sprdtz.spr_u203B__u2122_/* $VF was: spr※™ */(), asprneca[0].spr_u201D_, a, spraeca)).spr_u2524__u2539_/* $VF was: spr┤┹ */()
                     == spreiba.spr_u00B6_
                  && axxxxx.spr_u2510__u2539_/* $VF was: spr┐┹ */() == spreiba.spr_u00B6_) {
                  sprmgbax = axxxxx;
               } else {
                  sprmgba sprmgbaxx = sprmgbax = new sprmgba(axxxxx);
                  sprmgbaxx.spr_u252E__u322D__u20DF_/* $VF was: spr┮㈭⃟ */(spreiba.spr_u00B6_);
                  sprmgbaxx.spr_u2555__u322D__u20DF_/* $VF was: spr╕㈭⃟ */(spreiba.spr_u00B6_);
               }

               int axxxxxx;
               for (int l = axxxxxx = 0; l < asprneca.length; l = ++axxxxxx) {
                  if (asprneca[axxxxxx].spr_u244A__u3181_/* $VF was: spr⑊ㆁ */() != ShapeElementStrokeSource.NO_STROKE
                     && this.getEffectDag().getGlowEffect() != null
                     && !(sprdtz instanceof sprjwaa)) {
                     sprdrja sprdrja = (sprdrja)asprneca[axxxxxx].spr_u201D_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
                     GlowEffect axxxxxxx;
                     if ((axxxxxxx = this.getEffectDag().getGlowEffect()).spr_u2031_ > 0.0) {
                        sprmgba sprmgbaxx;
                        GraphicFrame graphicframe3;
                        if (asprneca[axxxxxx].spr_u2019_) {
                           sprmgbaxx = sprmgbax;
                           graphicframe3 = ax;
                        } else {
                           sprmgbaxx = axxxxx;
                           graphicframe3 = ax;
                        }

                        axxxxxxx.spr_u2018__u253A_/* $VF was: spr‘┺ */(sprdtz, sprdrja, null, sprmgbaxx, graphicframe3.spr_u2524__u253A_/* $VF was: spr┤┺ */());
                     }
                  }
               }
            }

            if (this.getFill().getRotateWithShape() == TriState.FALSE
               && this.getFill().getFillType() == FillFormatType.GRADIENT
               && this.getFill().getGradient().getLinearGradientFill() != null
               && this.getFill().getGradient().getLinearGradientFill().getAngle() != 0.0F) {
               this.getFill().spr_u2020_ = TriState.TRUE;
               this.getFill()
                  .getGradient()
                  .getLinearGradientFill()
                  .setAngle(this.getFill().getGradient().getLinearGradientFill().getAngle() - this.getRotation());
            }

            label217: {
               if (!(this instanceof sprenr)
                  || spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this, sprenr.class).spr_u201C_ == null
                  || spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this, sprenr.class).spr_u201C_.spr_u222E_ == null
                  || spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this, sprenr.class).spr_u201C_.spr_u222E_.spr_u201D__u253C_/* $VF was: spr”┼ */() != TextShapeType.NONE
                  || this.spr_u233B_.getFillType() != FillFormatType.NONE) {
                  if (this.spr_u3020__u253E_/* $VF was: spr〠┾ */()) {
                     this.spr_u257D__u253F_/* $VF was: spr╽┿ */(sprdtz, spraeca, asprneca, ax, a);
                     graphicframe2 = ax;
                     break label217;
                  }

                  this.spr_u00B6__u2540_/* $VF was: spr¶╀ */(sprdtz, spraeca, asprneca, ax, this.getFill(), a);
               }

               graphicframe2 = ax;
            }

            if (graphicframe2.getHeight() == 0.0F
               && this instanceof sprmsca
               && this.getLine() != null
               && this.getLine().getFillFormat() != null
               && this.getLine().getFillFormat().getFillType() == FillFormatType.GRADIENT
               && this.getLine().getLineBeginType() == LineEndType.OVAL) {
               ax.spr_u2581__u2539_/* $VF was: spr▁┹ */(f3 * 3.0F);
            }

            this.spr_u232D__u253F_/* $VF was: spr⌭┿ */(sprdtz, spraeca, asprneca, ax, a);
            if (this.getClick() != null) {
               sprdtz.spr_u253F__u25A1_/* $VF was: spr┿□ */();
            }
         }
      }
   }

   public sprvwq spr_u322F__u20E0__u253E_/* $VF was: spr㈯⃠┾ */(ActiveSlide activeslide) {
      Theme a = this.getParent().getTheme();
      ShapeStyleEx shapestyleex = this.getShapeStyle();
      return a != null && shapestyleex != null ? a.spr_u2543__u253A_/* $VF was: spr╃┺ */(activeslide, shapestyleex.getFillStyleIndex(), shapestyleex.getFillColor()) : null;
   }

   public ShapeType getShapeType() {
      return this.spr_u2031_.spr_u2584__u253D_/* $VF was: spr▄┽ */();
   }

   public void setShapeType(ShapeType shapetype) throws DocumentEditException {
      this.spr_u2031_.spr_u2590__u253E_/* $VF was: spr▐┾ */(shapetype);
   }

   public sprneca[] spr_u222C__u253F_/* $VF was: spr∬┿ */() throws Exception {
      Shape[] a;
      GraphicFrame graphicframe = this.spr_u246B__u253F_/* $VF was: spr⑫┿ */(a = this.spr_u2510__u253F_/* $VF was: spr┐┿ */());
      float ax = graphicframe.getLeft();
      float axx = graphicframe.getTop();
      float axxx = graphicframe.getWidth();
      float f3 = graphicframe.getHeight();
      if (!Float.isNaN(ax) && !Float.isNaN(axx) && !Float.isNaN(axxx) && !Float.isNaN(f3)) {
         sprepr axxxx = this.spr_u2031_;
         int axxxxx;
         if (this.spr_u2031_.spr_u2584__u253D_/* $VF was: spr▄┽ */() == ShapeType.NONE) {
            for (int j = axxxxx = 0; j < a.length; j = ++axxxxx) {
               ShapeNode axxxxxx;
               if ((axxxxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a[axxxxx], ShapeNode.class)) != null
                  && axxxxxx.spr_u2031_.spr_u2584__u253D_/* $VF was: spr▄┽ */() != ShapeType.NONE) {
                  return (axxxx = axxxxxx.spr_u2031_).spr_u258D__u253E_/* $VF was: spr▍┾ */(this, ax, axx, axxx, f3);
               }
            }
         }

         return axxxx.spr_u258D__u253E_/* $VF was: spr▍┾ */(this, ax, axx, axxx, f3);
      } else {
         return null;
      }
   }

   public static sprmy spr_u252E__u253F_/* $VF was: spr┮┿ */(ShapeType... ashapetype) {
      spralq spralq = new spralq(ashapetype.length);

      int a;
      for (int j = a = 0; j < ashapetype.length; j = a) {
         spralq.put(ashapetype[a], ashapetype[a++]);
      }

      return spralq;
   }

   

   public sprhzba spr_u215B__u253F_/* $VF was: spr⅛┿ */(ActiveSlide activeslide) {
      Theme a = this.getParent().getTheme();
      ShapeStyleEx shapestyleex = this.getShapeStyle();
      return a != null && shapestyleex != null
         ? a.spr_u00AE__u253A_/* $VF was: spr®┺ */(activeslide, shapestyleex.getEffectStyleIndex(), shapestyleex.getEffectColor())
         : null;
   }

   public boolean spr_u2328__u2540_/* $VF was: spr⌨╀ */() {
      int i = this.getLine() != null && this.getLine().getFillType() != FillFormatType.NONE ? 1 : 0;
      int j = this.getLine().getSolidFillColor().spr_u2121__u2539_/* $VF was: spr℡┹ */().spr_u2026__u00A9_/* $VF was: spr…© */() < 50.999996F ? 1 : 0;
      if (i != 0) {
         if (this.getLine().getFillType() == FillFormatType.UN_DEFINED) {
            return false;
         }

         if (i != 0 && this.getLine().spr_u00A7_ < 1.5) {
            return false;
         }

         if (i != 0 && this.getLine().spr_u00A7_ >= 1.5 && this.getLine().spr_u00A7_ <= 5.0) {
            if (j != 0
               || this.getEffectDag().getSoftEdgeEffect().getRadius() >= 5.0
               || this.getLine().spr_u00A7_ < this.getEffectDag().getSoftEdgeEffect().getRadius() + 1.0) {
               return false;
            }

            if (this.getLine().spr_u00A7_ >= 1.5 && this.getLine().spr_u00A7_ < 2.25 && this.getEffectDag().getSoftEdgeEffect().getRadius() > 1.0) {
               return false;
            }

            if (this.getEffectDag().getSoftEdgeEffect().getRadius() >= 2.0
               && this.getEffectDag().getSoftEdgeEffect().getRadius() < 5.0
               && (
                  this.getLine().getStyle() != TextLineStyle.SINGLE && this.getLine().getStyle() != TextLineStyle.THICK_THIN
                     || this.getLine().getDashStyle() == LineDashStyleType.SYSTEM_DOT
               )) {
               return false;
            }
         } else if (j != 0
            || this.getEffectDag().getSoftEdgeEffect().getRadius() > 15.0
            || this.getEffectDag().getSoftEdgeEffect().getRadius() - this.getLine().spr_u00A7_ >= -5.0) {
            return false;
         }
      }

      return true;
   }

   public static sprmy spr_u2031__u2540_/* $VF was: spr‱╀ */(boolean i, ShapeType... ashapetype) {
      if (!i) {
         return spr_u252E__u253F_/* $VF was: spr┮┿ */(ashapetype);
      }

      sprmy sprmy = spr_u252E__u253F_/* $VF was: spr┮┿ */(ShapeType.values());

      int a;
      for (int k = a = 0; k < ashapetype.length; k = a) {
         sprmy.spr_u2527__u00AC_/* $VF was: spr┧¬ */(ashapetype[a++]);
      }

      return sprmy;
   }

   public void spr_u215D__u253E_/* $VF was: spr⅝┾ */(sprdtz sprdtz, spraeca spraeca, sprepr sprepr, GraphicFrame graphicframe, Shape[] ashape) throws Exception {
      this.spr_u203C__u253F_/* $VF was: spr‼┿ */(sprdtz, spraeca, sprepr, graphicframe, ashape, this.getEffectDag());
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void spr_u2519__u253F_(com.spire.presentation.packages.sprokz arg0, com.spire.presentation.packages.sprcjz arg1, com.spire.presentation.Shape[] arg2) {
      int recoveredValue0 = arg2.length;
      int recoveredValue1 = (recoveredValue0 * 2);
      int recoveredValue2 = (recoveredValue1 + 2);
      com.spire.presentation.packages.sprvba[] recoveredValue3 = new com.spire.presentation.packages.sprvba[recoveredValue2];
      com.spire.presentation.packages.sprvba[] recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      com.spire.presentation.ActiveSlide recoveredValue6 = ((com.spire.presentation.ShapeNode)(this)).getParent();
      com.spire.presentation.ActiveSlide recoveredValue7 = recoveredValue6;
      int recoveredValue8 = 0;
      int recoveredValue9 = (int)(recoveredValue5);
      int recoveredValue10 = (int)(recoveredValue8);
      int recoveredValue11 = (int)(0);
      looprecoveredValue12: while (true) {
         int recoveredValue13 = arg2.length;
         if (recoveredValue11 >= recoveredValue13) {
            com.spire.presentation.packages.sprwkca recoveredValue14 = ((com.spire.presentation.ShapeNode)(this)).spr_u322C__u20DD__u253F_((com.spire.presentation.ActiveSlide)(recoveredValue7));
            int recoveredValue15 = recoveredValue9 + (1);
            ((java.lang.Object[])(recoveredValue4))[recoveredValue9] = recoveredValue14;
            com.spire.presentation.TextLineFormat recoveredValue16 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
            int recoveredValue17 = recoveredValue15 + (1);
            ((java.lang.Object[])(recoveredValue4))[recoveredValue15] = recoveredValue16;
            java.lang.Object recoveredValue18 = null;
            java.lang.Object recoveredValue19 = (java.lang.Object)((java.lang.Object)(recoveredValue18));
            com.spire.presentation.packages.sprxhz recoveredValue30;
            tryExitrecoveredValue20: {
      try {
               com.spire.presentation.packages.sprxhz recoveredValue22 = new com.spire.presentation.packages.sprxhz((com.spire.presentation.packages.sprvba[])(recoveredValue4));
               com.spire.presentation.packages.sprxhz recoveredValue23 = recoveredValue22;
               recoveredValue19 = (java.lang.Object)(recoveredValue23);
               recoveredValue30 = (com.spire.presentation.packages.sprxhz)(recoveredValue23);
               break tryExitrecoveredValue20;
            } catch (java.lang.Exception recoveredValue25) {
               java.lang.Object recoveredValue26 = recoveredValue19;
               ((java.lang.Exception)(recoveredValue25)).printStackTrace();
               try {
                  ((com.spire.presentation.packages.sprxhz)(recoveredValue26)).spr_u2444__u2594_((com.spire.presentation.packages.sprokz)(arg0), (com.spire.presentation.packages.sprcjz)(arg1));
                  return;
               } catch (java.lang.IllegalAccessException recoveredValue27) {
                  ((java.lang.IllegalAccessException)(recoveredValue27)).printStackTrace();
                  return;
               } catch (java.lang.reflect.InvocationTargetException recoveredValue28) {
                  ((java.lang.reflect.InvocationTargetException)(recoveredValue28)).printStackTrace();
                  return;
               } catch (java.lang.InstantiationException recoveredValue29) {
                  ((java.lang.InstantiationException)(recoveredValue29)).printStackTrace();
                  return;
               }
            }
            }
            try {
               ((com.spire.presentation.packages.sprxhz)(recoveredValue30)).spr_u2444__u2594_((com.spire.presentation.packages.sprokz)(arg0), (com.spire.presentation.packages.sprcjz)(arg1));
               return;
            } catch (java.lang.IllegalAccessException recoveredValue31) {
               ((java.lang.IllegalAccessException)(recoveredValue31)).printStackTrace();
               return;
            } catch (java.lang.reflect.InvocationTargetException recoveredValue32) {
               ((java.lang.reflect.InvocationTargetException)(recoveredValue32)).printStackTrace();
               return;
            } catch (java.lang.InstantiationException recoveredValue33) {
               ((java.lang.InstantiationException)(recoveredValue33)).printStackTrace();
               return;
            }
         } else {
            com.spire.presentation.Shape recoveredValue34 = arg2[recoveredValue10];
            java.lang.Class recoveredValue35 = com.spire.presentation.ShapeNode.class;
            java.lang.Object recoveredValue36 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue34), (java.lang.Class)(recoveredValue35));
            com.spire.presentation.ShapeNode recoveredValue37 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue36));
            com.spire.presentation.ShapeNode recoveredValue38 = recoveredValue37;
            if (recoveredValue37 == null) {
               int recoveredValue39 = recoveredValue9 + (1);
               com.spire.presentation.Shape recoveredValue40 = arg2[recoveredValue10];
               com.spire.presentation.TextLineFormat recoveredValue41 = ((com.spire.presentation.Shape)(recoveredValue40)).getLine();
               int recoveredValue42 = recoveredValue10 + (1);
               ((java.lang.Object[])(recoveredValue4))[recoveredValue9] = recoveredValue41;
               int recoveredValue43 = (int)(recoveredValue39);
               int recoveredValue44 = (int)(recoveredValue42);
               int recoveredValue45 = (int)(recoveredValue42);
               recoveredValue9 = recoveredValue43;
               recoveredValue10 = recoveredValue44;
               recoveredValue11 = recoveredValue45;
               continue looprecoveredValue12;
            } else {
               com.spire.presentation.packages.sprwkca recoveredValue46 = ((com.spire.presentation.ShapeNode)(recoveredValue38)).spr_u322C__u20DD__u253F_((com.spire.presentation.ActiveSlide)(recoveredValue7));
               int recoveredValue47 = recoveredValue9 + (1);
               ((java.lang.Object[])(recoveredValue4))[recoveredValue9] = recoveredValue46;
               int recoveredValue48 = recoveredValue47 + (1);
               com.spire.presentation.Shape recoveredValue49 = arg2[recoveredValue10];
               com.spire.presentation.TextLineFormat recoveredValue50 = ((com.spire.presentation.Shape)(recoveredValue49)).getLine();
               int recoveredValue51 = recoveredValue10 + (1);
               ((java.lang.Object[])(recoveredValue4))[recoveredValue47] = recoveredValue50;
               int recoveredValue52 = (int)(recoveredValue48);
               int recoveredValue53 = (int)(recoveredValue51);
               int recoveredValue54 = (int)(recoveredValue51);
               recoveredValue9 = recoveredValue52;
               recoveredValue10 = recoveredValue53;
               recoveredValue11 = recoveredValue54;
               continue looprecoveredValue12;
            }
         }
      }
   }

   public void spr_u25A7__u253F_/* $VF was: spr▧┿ */(sprdtz sprdtz, spraeca spraeca, sprneca[] asprneca, GraphicFrame graphicframe, sprefa sprefa, Shape[] ashape) throws Exception {
      sprybba[] asprybba1 = new sprybba[spr_u2026_];
      boolean flag = true;
      sprybba[] asprybba = asprybba1;

      int a;
      for (int k = a = 0; k < asprneca.length; k = ++a) {
         if (asprneca[a].spr_u2031_ != ShapeElementFillSource.NO_FILL) {
            sprybba sprybba = (sprybba)this.spr_u2021__u253F_/* $VF was: spr‡┿ */(
                  sprdtz, graphicframe, asprneca[0].spr_u201D_, asprybba, asprneca[a].spr_u2031_, asprneca[a].spr_u201C_, sprefa, ashape, spraeca
               )
               .spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
            sprdrja sprdrja = (sprdrja)asprneca[a].spr_u201D_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
            if (this.getEffectDag().getReflectionEffect() != null) {
               this.getEffectDag().getReflectionEffect().spr_u2018__u253A_/* $VF was: spr‘┺ */(sprdtz, sprdrja, sprybba, null, graphicframe.spr_u2524__u253A_/* $VF was: spr┤┺ */());
            }
         }
      }

      if (asprneca.length != 0) {
         sprmgba sprmgba;
         sprmgba sprmgbax;
         if ((sprmgbax = this.spr_u232B__u2540_/* $VF was: spr⌫╀ */(graphicframe, sprdtz.spr_u203B__u2122_/* $VF was: spr※™ */(), asprneca[0].spr_u201D_, ashape, spraeca))
                  .spr_u2524__u2539_/* $VF was: spr┤┹ */()
               == spreiba.spr_u00B6_
            && sprmgbax.spr_u2510__u2539_/* $VF was: spr┐┹ */() == spreiba.spr_u00B6_) {
            sprmgba = sprmgbax;
         } else {
            sprmgba sprmgbaxx = sprmgba = new sprmgba(sprmgbax);
            sprmgbaxx.spr_u252E__u322D__u20DF_/* $VF was: spr┮㈭⃟ */(spreiba.spr_u00B6_);
            sprmgbaxx.spr_u2555__u322D__u20DF_/* $VF was: spr╕㈭⃟ */(spreiba.spr_u00B6_);
         }

         int j;
         for (int l = j = 0; l < asprneca.length; l = ++j) {
            if (asprneca[j].spr_u244A__u3181_/* $VF was: spr⑊ㆁ */() != ShapeElementStrokeSource.NO_STROKE && this.getEffectDag().getReflectionEffect() != null) {
               sprdrja sprdrja = (sprdrja)super.clone();
               ReflectionEffect reflectioneffect = this.getEffectDag().getReflectionEffect();
               sprmgba sprmgbax__local508_24;
               GraphicFrame graphicframe1;
               if (asprneca[j].spr_u2019_) {
                  sprmgbax__local508_24 = sprmgba;
                  graphicframe1 = graphicframe;
               } else {
                  sprmgbax__local508_24 = sprmgbax;
                  graphicframe1 = graphicframe;
               }

               reflectioneffect.spr_u2018__u253A_/* $VF was: spr‘┺ */(sprdtz, sprdrja, null, sprmgbax__local508_24, graphicframe1.spr_u2524__u253A_/* $VF was: spr┤┺ */());
            }
         }
      }
   }

   public void spr_u215A__u253F_/* $VF was: spr⅚┿ */(sprokz sprokz, sprokz sprokz2, sprcjz sprcjz, sprzmz sprzmz) throws Exception {
      if (sprokz != null) {
         this.getFill().spr_u2449__u253A_/* $VF was: spr⑉┺ */(sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u2556__u254B_/* $VF was: spr╖╋ */(), sprcjz);
         if (sprokz.spr_u246B__u2592_/* $VF was: spr⑫▒ */() != null) {
            this.getLine().spr_u257E__u3027_/* $VF was: spr╾〧 */(sprokz.spr_u246B__u2592_/* $VF was: spr⑫▒ */(), sprcjz);
         }

         this.getLine().spr_u257E__u3027_/* $VF was: spr╾〧 */(sprokz, sprcjz);
      }
   }

   public void spr_u2022__u253F_/* $VF was: spr•┿ */(sprokz sprokz, sprcjz sprcjz, Shape[] ashape) throws Exception {
      sprefa[] asprefa1 = new sprefa[ashape.length * 2 + 2];
      int k1 = 1;
      sprefa[] asprefa = asprefa1;
      int i = 0;

      int a;
      for (int k = a = 0; k < ashape.length; k = a) {
         ShapeNode ax;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ashape[a], ShapeNode.class)) != null) {
            int j1 = i;
            ActiveSlide activeslide = this.getParent();
            i++;
            asprefa[j1] = ax.spr_u322F__u20E0__u253E_/* $VF was: spr㈯⃠┾ */(activeslide);
         }

         int l = i++;
         FillFormat fillformat = ashape[a].getFill();
         a++;
         asprefa[l] = fillformat;
      }

      k1 = i;
      ActiveSlide activeslide1 = this.getParent();
      i++;
      asprefa[k1] = this.spr_u322F__u20E0__u253E_/* $VF was: spr㈯⃠┾ */(activeslide1);
      int i1 = i;
      FillFormat fillformat1 = this.getFill();
      i++;
      asprefa[i1] = fillformat1;
      new sprimz(asprefa).spr_u232E__u2594_/* $VF was: spr⌮▔ */(sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u2556__u254B_/* $VF was: spr╖╋ */(), this.getSlide(), sprcjz, sprodr.spr_u201D_);
   }

   public ShapeStyleEx getShapeStyle() {
      return this.spr_u203C_;
   }

   

   public void spr_u2538__u253F_/* $VF was: spr┸┿ */(sprdtz sprdtz, spraeca spraeca, sprneca[] asprneca, GraphicFrame graphicframe, sprefa sprefa, Shape[] ashape) throws Exception {
      sprybba[] asprybba1 = new sprybba[spr_u2026_];
      boolean flag = true;
      sprybba[] asprybba = asprybba1;

      int a;
      for (int k = a = 0; k < asprneca.length; k = ++a) {
         if (asprneca[a].spr_u2031_ != ShapeElementFillSource.NO_FILL) {
            sprybba sprybba = (sprybba)this.spr_u2021__u253F_/* $VF was: spr‡┿ */(
                  sprdtz, graphicframe, asprneca[0].spr_u201D_, asprybba, asprneca[a].spr_u2031_, asprneca[a].spr_u201C_, sprefa, ashape, spraeca
               )
               .spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
            sprdrja sprdrja = (sprdrja)super.clone();
            if (this.getEffectDag().getOuterShadowEffect() != null) {
               this.getEffectDag()
                  .getOuterShadowEffect()
                  .spr_u2018__u253A_/* $VF was: spr‘┺ */(sprdtz, sprdrja, sprybba, null, this.getFrame().spr_u2524__u253A_/* $VF was: spr┤┺ */());
            }

            if (this.getEffectDag().getGlowEffect() != null) {
               GlowEffect ax = this.getEffectDag().getGlowEffect();
               ax.spr_u250F__u253A_/* $VF was: spr┏┺ */(this.getParent());
               ax.spr_u2018__u253A_/* $VF was: spr‘┺ */(sprdtz, sprdrja, sprybba, null, this.getFrame().spr_u2524__u253A_/* $VF was: spr┤┺ */());
            }
         }
      }

      if (asprneca.length != 0) {
         sprmgba sprmgba;
         sprmgba sprmgbax;
         if ((sprmgbax = this.spr_u232B__u2540_/* $VF was: spr⌫╀ */(graphicframe, sprdtz.spr_u203B__u2122_/* $VF was: spr※™ */(), asprneca[0].spr_u201D_, ashape, spraeca))
                  .spr_u2524__u2539_/* $VF was: spr┤┹ */()
               == spreiba.spr_u00B6_
            && sprmgbax.spr_u2510__u2539_/* $VF was: spr┐┹ */() == spreiba.spr_u00B6_) {
            sprmgba = sprmgbax;
         } else {
            sprmgba sprmgbaxx = sprmgba = new sprmgba(sprmgbax);
            sprmgbaxx.spr_u252E__u322D__u20DF_/* $VF was: spr┮㈭⃟ */(spreiba.spr_u00B6_);
            sprmgbaxx.spr_u2555__u322D__u20DF_/* $VF was: spr╕㈭⃟ */(spreiba.spr_u00B6_);
         }

         int j;
         for (int l = j = 0; l < asprneca.length; l = ++j) {
            if (asprneca[j].spr_u244A__u3181_/* $VF was: spr⑊ㆁ */() != ShapeElementStrokeSource.NO_STROKE) {
               if (this.getEffectDag().getOuterShadowEffect() != null) {
                  sprdrja sprdrja = (sprdrja)asprneca[j].spr_u201D_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
                  OuterShadowEffect outershadoweffect = this.getEffectDag().getOuterShadowEffect();
                  sprmgba sprmgbaxx;
                  GraphicFrame graphicframe2;
                  if (asprneca[j].spr_u2019_) {
                     sprmgbaxx = sprmgba;
                     graphicframe2 = graphicframe;
                  } else {
                     sprmgbaxx = sprmgbax;
                     graphicframe2 = graphicframe;
                  }

                  outershadoweffect.spr_u2018__u253A_/* $VF was: spr‘┺ */(sprdtz, sprdrja, null, sprmgbaxx, graphicframe2.spr_u2524__u253A_/* $VF was: spr┤┺ */());
               }

               if (this.getEffectDag().getGlowEffect() != null) {
                  sprdrja sprdrja = (sprdrja)asprneca[j].spr_u201D_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
                  GlowEffect gloweffect1 = this.getEffectDag().getGlowEffect();
                  sprmgba sprmgbax__local639_27;
                  GraphicFrame graphicframe1;
                  if (asprneca[j].spr_u2019_) {
                     sprmgbax__local639_27 = sprmgba;
                     graphicframe1 = graphicframe;
                  } else {
                     sprmgbax__local639_27 = sprmgbax;
                     graphicframe1 = graphicframe;
                  }

                  gloweffect1.spr_u2018__u253A_/* $VF was: spr‘┺ */(sprdtz, sprdrja, null, sprmgbax__local639_27, graphicframe1.spr_u2524__u253A_/* $VF was: spr┤┺ */());
               }
            }
         }
      }
   }

   public sprepr spr_u257C__u2026_/* $VF was: spr╼… */() {
      return this.spr_u2031_;
   }

   public sprucr spr_u2517__u253F_/* $VF was: spr┗┿ */(ActiveSlide activeslide) {
      Theme a = this.getParent().getTheme();
      ShapeStyleEx shapestyleex = this.getShapeStyle();
      return a != null && shapestyleex != null
         ? a.spr_u232E__u253A_/* $VF was: spr⌮┺ */(activeslide, shapestyleex.getEffectStyleIndex(), shapestyleex.getEffectColor())
         : null;
   }

   @Override
   public sprszq spr_u258D__u253F_/* $VF was: spr▍┿ */() {
      Shape[] ashape = this.spr_u2510__u253F_/* $VF was: spr┐┿ */();
      sprszq sprszq = new sprszq();
      sprodr sprodr = com.spire.presentation.packages.sprodr.spr_u201D_;

      int a;
      for (int j = a = 0; j < ashape.length; j = a) {
         sprwkca ax;
         ShapeNode axx;
         if ((axx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ashape[a], ShapeNode.class)) != null && (ax = axx.spr_u322C__u20DD__u253F_/* $VF was: spr㈬⃝┿ */(this.spr_u203B_)) != null) {
            sprodr = ax.spr_u2031_;
            sprszq.spr_u2506__u253A_/* $VF was: spr┆┺ */(ax.spr_u201D_, this.spr_u203B_, sprodr);
         }

         TextLineFormat textlineformat = ashape[a].spr_u232B_;
         a++;
         sprszq.spr_u2506__u253A_/* $VF was: spr┆┺ */(textlineformat, this.spr_u203B_, sprodr);
      }

      sprwkca sprwkca;
      if ((sprwkca = this.spr_u322C__u20DD__u253F_/* $VF was: spr㈬⃝┿ */(this.spr_u203B_)) != null) {
         sprodr = sprwkca.spr_u2031_;
         sprszq.spr_u2506__u253A_/* $VF was: spr┆┺ */(sprwkca.spr_u201D_, this.spr_u203B_, sprodr);
      }

      sprszq.spr_u2506__u253A_/* $VF was: spr┆┺ */(this.spr_u232B_, this.spr_u203B_, sprodr);
      return sprszq;
   }

   @Override
   public com.spire.presentation.packages.sprxzq spr_u3180__u253E_() {
      com.spire.presentation.Shape[] recoveredValue0 = ((com.spire.presentation.ShapeNode)(this)).spr_u2510__u253F_();
      com.spire.presentation.Shape[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprxzq recoveredValue3 = new com.spire.presentation.packages.sprxzq();
      com.spire.presentation.packages.sprxzq recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprodr recoveredValue5 = com.spire.presentation.packages.sprodr.spr_u2018_;
      com.spire.presentation.packages.sprodr recoveredValue6 = recoveredValue5;
      int recoveredValue7 = 0;
      int recoveredValue8 = recoveredValue1.length;
      int recoveredValue9 = (recoveredValue8 - 1);
      int recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprodr recoveredValue11 = (com.spire.presentation.packages.sprodr)(recoveredValue6);
      int recoveredValue12 = (int)(recoveredValue7);
      int recoveredValue13 = (int)(recoveredValue10);
      int recoveredValue14 = (int)(recoveredValue9);
      looprecoveredValue15: while (true) {
         if (recoveredValue14 < 0) {
            com.spire.presentation.ActiveSlide recoveredValue16 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
            com.spire.presentation.packages.sprvwq recoveredValue17 = ((com.spire.presentation.ShapeNode)(this)).spr_u322F__u20E0__u253E_((com.spire.presentation.ActiveSlide)(recoveredValue16));
            com.spire.presentation.packages.sprvwq recoveredValue18 = recoveredValue17;
            if (recoveredValue17 == null) {
               com.spire.presentation.drawing.FillFormat recoveredValue19 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
               com.spire.presentation.drawing.FillFormatType recoveredValue20 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue19)).getFillType();
               com.spire.presentation.drawing.FillFormatType recoveredValue21 = com.spire.presentation.drawing.FillFormatType.GROUP;
               if (((java.lang.Object)(recoveredValue20)) != ((java.lang.Object)(recoveredValue21))) {
                  com.spire.presentation.drawing.FillFormat recoveredValue22 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
                  com.spire.presentation.drawing.FillFormatType recoveredValue23 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue22)).getFillType();
                  com.spire.presentation.drawing.FillFormatType recoveredValue24 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
                  if (((java.lang.Object)(recoveredValue23)) == ((java.lang.Object)(recoveredValue24))) {
                     if (recoveredValue12 == 0) {
                        return (com.spire.presentation.packages.sprxzq)(recoveredValue4);
                     } else {
                        com.spire.presentation.ShapeCollection recoveredValue25 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                        com.spire.presentation.GroupShape recoveredValue26 = ((com.spire.presentation.collections.ShapeList)(recoveredValue25)).spr_u2023_;
                        com.spire.presentation.ShapeCollection recoveredValue27 = ((com.spire.presentation.Shape)(recoveredValue26)).spr_u00AC_;
                        if (!(recoveredValue27 == null)) {
                           com.spire.presentation.ShapeCollection recoveredValue28 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                           com.spire.presentation.GroupShape recoveredValue29 = ((com.spire.presentation.collections.ShapeList)(recoveredValue28)).spr_u2023_;
                           com.spire.presentation.packages.sprxzq recoveredValue30 = ((com.spire.presentation.GroupShape)(recoveredValue29)).spr_u3027__u2156_();
                           return (com.spire.presentation.packages.sprxzq)(recoveredValue30);
                        }
                        com.spire.presentation.packages.sprxzq recoveredValue32 = new com.spire.presentation.packages.sprxzq();
                        com.spire.presentation.packages.sprxzq recoveredValue33 = recoveredValue32;
                        com.spire.presentation.drawing.FillFormatType recoveredValue34 = com.spire.presentation.drawing.FillFormatType.NONE;
                        ((com.spire.presentation.packages.sprxzq)(recoveredValue32)).spr_u2031_ = recoveredValue34;
                        return (com.spire.presentation.packages.sprxzq)(recoveredValue33);
                     }
                  } else {
                     int recoveredValue35 = 0;
                     com.spire.presentation.drawing.FillFormat recoveredValue36 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
                     com.spire.presentation.ActiveSlide recoveredValue37 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
                     ((com.spire.presentation.packages.sprxzq)(recoveredValue4)).spr_u2507__u253A_((com.spire.presentation.drawing.FillFormat)(recoveredValue36), (com.spire.presentation.ActiveSlide)(recoveredValue37), (com.spire.presentation.packages.sprodr)(recoveredValue11));
                     if (recoveredValue35 == 0) {
                        return (com.spire.presentation.packages.sprxzq)(recoveredValue4);
                     } else {
                        com.spire.presentation.ShapeCollection recoveredValue38 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                        com.spire.presentation.GroupShape recoveredValue39 = ((com.spire.presentation.collections.ShapeList)(recoveredValue38)).spr_u2023_;
                        com.spire.presentation.ShapeCollection recoveredValue40 = ((com.spire.presentation.Shape)(recoveredValue39)).spr_u00AC_;
                        if (!(recoveredValue40 == null)) {
                           com.spire.presentation.ShapeCollection recoveredValue41 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                           com.spire.presentation.GroupShape recoveredValue42 = ((com.spire.presentation.collections.ShapeList)(recoveredValue41)).spr_u2023_;
                           com.spire.presentation.packages.sprxzq recoveredValue43 = ((com.spire.presentation.GroupShape)(recoveredValue42)).spr_u3027__u2156_();
                           return (com.spire.presentation.packages.sprxzq)(recoveredValue43);
                        }
                        com.spire.presentation.packages.sprxzq recoveredValue45 = new com.spire.presentation.packages.sprxzq();
                        com.spire.presentation.packages.sprxzq recoveredValue46 = recoveredValue45;
                        com.spire.presentation.drawing.FillFormatType recoveredValue47 = com.spire.presentation.drawing.FillFormatType.NONE;
                        ((com.spire.presentation.packages.sprxzq)(recoveredValue45)).spr_u2031_ = recoveredValue47;
                        return (com.spire.presentation.packages.sprxzq)(recoveredValue46);
                     }
                  }
               } else {
                  int recoveredValue48 = 1;
                  if (1 == 0) {
                     return (com.spire.presentation.packages.sprxzq)(recoveredValue4);
                  } else {
                     com.spire.presentation.ShapeCollection recoveredValue49 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                     com.spire.presentation.GroupShape recoveredValue50 = ((com.spire.presentation.collections.ShapeList)(recoveredValue49)).spr_u2023_;
                     com.spire.presentation.ShapeCollection recoveredValue51 = ((com.spire.presentation.Shape)(recoveredValue50)).spr_u00AC_;
                     if (!(recoveredValue51 == null)) {
                        com.spire.presentation.ShapeCollection recoveredValue52 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                        com.spire.presentation.GroupShape recoveredValue53 = ((com.spire.presentation.collections.ShapeList)(recoveredValue52)).spr_u2023_;
                        com.spire.presentation.packages.sprxzq recoveredValue54 = ((com.spire.presentation.GroupShape)(recoveredValue53)).spr_u3027__u2156_();
                        return (com.spire.presentation.packages.sprxzq)(recoveredValue54);
                     }
                     com.spire.presentation.packages.sprxzq recoveredValue56 = new com.spire.presentation.packages.sprxzq();
                     com.spire.presentation.packages.sprxzq recoveredValue57 = recoveredValue56;
                     com.spire.presentation.drawing.FillFormatType recoveredValue58 = com.spire.presentation.drawing.FillFormatType.NONE;
                     ((com.spire.presentation.packages.sprxzq)(recoveredValue56)).spr_u2031_ = recoveredValue58;
                     return (com.spire.presentation.packages.sprxzq)(recoveredValue57);
                  }
               }
            } else {
               com.spire.presentation.packages.sprodr recoveredValue59 = ((com.spire.presentation.packages.sprvwq)(recoveredValue18)).spr_u201D_;
               com.spire.presentation.packages.sprodr recoveredValue60 = recoveredValue59;
               com.spire.presentation.drawing.FillFormat recoveredValue61 = ((com.spire.presentation.packages.sprvwq)(recoveredValue18)).spr_u2031_;
               com.spire.presentation.drawing.FillFormatType recoveredValue62 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue61)).getFillType();
               com.spire.presentation.drawing.FillFormatType recoveredValue63 = com.spire.presentation.drawing.FillFormatType.GROUP;
               if (((java.lang.Object)(recoveredValue62)) != ((java.lang.Object)(recoveredValue63))) {
                  com.spire.presentation.drawing.FillFormat recoveredValue64 = ((com.spire.presentation.packages.sprvwq)(recoveredValue18)).spr_u2031_;
                  com.spire.presentation.drawing.FillFormatType recoveredValue65 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue64)).getFillType();
                  com.spire.presentation.drawing.FillFormatType recoveredValue66 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
                  if (((java.lang.Object)(recoveredValue65)) == ((java.lang.Object)(recoveredValue66))) {
                     com.spire.presentation.drawing.FillFormat recoveredValue67 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
                     com.spire.presentation.drawing.FillFormatType recoveredValue68 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue67)).getFillType();
                     com.spire.presentation.drawing.FillFormatType recoveredValue69 = com.spire.presentation.drawing.FillFormatType.GROUP;
                     if (((java.lang.Object)(recoveredValue68)) != ((java.lang.Object)(recoveredValue69))) {
                        com.spire.presentation.drawing.FillFormat recoveredValue70 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
                        com.spire.presentation.drawing.FillFormatType recoveredValue71 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue70)).getFillType();
                        com.spire.presentation.drawing.FillFormatType recoveredValue72 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
                        if (((java.lang.Object)(recoveredValue71)) == ((java.lang.Object)(recoveredValue72))) {
                           if (recoveredValue12 == 0) {
                              return (com.spire.presentation.packages.sprxzq)(recoveredValue4);
                           } else {
                              com.spire.presentation.ShapeCollection recoveredValue73 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                              com.spire.presentation.GroupShape recoveredValue74 = ((com.spire.presentation.collections.ShapeList)(recoveredValue73)).spr_u2023_;
                              com.spire.presentation.ShapeCollection recoveredValue75 = ((com.spire.presentation.Shape)(recoveredValue74)).spr_u00AC_;
                              if (!(recoveredValue75 == null)) {
                                 com.spire.presentation.ShapeCollection recoveredValue76 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                                 com.spire.presentation.GroupShape recoveredValue77 = ((com.spire.presentation.collections.ShapeList)(recoveredValue76)).spr_u2023_;
                                 com.spire.presentation.packages.sprxzq recoveredValue78 = ((com.spire.presentation.GroupShape)(recoveredValue77)).spr_u3027__u2156_();
                                 return (com.spire.presentation.packages.sprxzq)(recoveredValue78);
                              }
                              com.spire.presentation.packages.sprxzq recoveredValue80 = new com.spire.presentation.packages.sprxzq();
                              com.spire.presentation.packages.sprxzq recoveredValue81 = recoveredValue80;
                              com.spire.presentation.drawing.FillFormatType recoveredValue82 = com.spire.presentation.drawing.FillFormatType.NONE;
                              ((com.spire.presentation.packages.sprxzq)(recoveredValue80)).spr_u2031_ = recoveredValue82;
                              return (com.spire.presentation.packages.sprxzq)(recoveredValue81);
                           }
                        } else {
                           int recoveredValue83 = 0;
                           com.spire.presentation.drawing.FillFormat recoveredValue84 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
                           com.spire.presentation.ActiveSlide recoveredValue85 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
                           ((com.spire.presentation.packages.sprxzq)(recoveredValue4)).spr_u2507__u253A_((com.spire.presentation.drawing.FillFormat)(recoveredValue84), (com.spire.presentation.ActiveSlide)(recoveredValue85), (com.spire.presentation.packages.sprodr)(recoveredValue60));
                           if (recoveredValue83 == 0) {
                              return (com.spire.presentation.packages.sprxzq)(recoveredValue4);
                           } else {
                              com.spire.presentation.ShapeCollection recoveredValue86 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                              com.spire.presentation.GroupShape recoveredValue87 = ((com.spire.presentation.collections.ShapeList)(recoveredValue86)).spr_u2023_;
                              com.spire.presentation.ShapeCollection recoveredValue88 = ((com.spire.presentation.Shape)(recoveredValue87)).spr_u00AC_;
                              if (!(recoveredValue88 == null)) {
                                 com.spire.presentation.ShapeCollection recoveredValue89 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                                 com.spire.presentation.GroupShape recoveredValue90 = ((com.spire.presentation.collections.ShapeList)(recoveredValue89)).spr_u2023_;
                                 com.spire.presentation.packages.sprxzq recoveredValue91 = ((com.spire.presentation.GroupShape)(recoveredValue90)).spr_u3027__u2156_();
                                 return (com.spire.presentation.packages.sprxzq)(recoveredValue91);
                              }
                              com.spire.presentation.packages.sprxzq recoveredValue93 = new com.spire.presentation.packages.sprxzq();
                              com.spire.presentation.packages.sprxzq recoveredValue94 = recoveredValue93;
                              com.spire.presentation.drawing.FillFormatType recoveredValue95 = com.spire.presentation.drawing.FillFormatType.NONE;
                              ((com.spire.presentation.packages.sprxzq)(recoveredValue93)).spr_u2031_ = recoveredValue95;
                              return (com.spire.presentation.packages.sprxzq)(recoveredValue94);
                           }
                        }
                     } else {
                        int recoveredValue96 = 1;
                        if (1 == 0) {
                           return (com.spire.presentation.packages.sprxzq)(recoveredValue4);
                        } else {
                           com.spire.presentation.ShapeCollection recoveredValue97 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                           com.spire.presentation.GroupShape recoveredValue98 = ((com.spire.presentation.collections.ShapeList)(recoveredValue97)).spr_u2023_;
                           com.spire.presentation.ShapeCollection recoveredValue99 = ((com.spire.presentation.Shape)(recoveredValue98)).spr_u00AC_;
                           if (!(recoveredValue99 == null)) {
                              com.spire.presentation.ShapeCollection recoveredValue100 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                              com.spire.presentation.GroupShape recoveredValue101 = ((com.spire.presentation.collections.ShapeList)(recoveredValue100)).spr_u2023_;
                              com.spire.presentation.packages.sprxzq recoveredValue102 = ((com.spire.presentation.GroupShape)(recoveredValue101)).spr_u3027__u2156_();
                              return (com.spire.presentation.packages.sprxzq)(recoveredValue102);
                           }
                           com.spire.presentation.packages.sprxzq recoveredValue104 = new com.spire.presentation.packages.sprxzq();
                           com.spire.presentation.packages.sprxzq recoveredValue105 = recoveredValue104;
                           com.spire.presentation.drawing.FillFormatType recoveredValue106 = com.spire.presentation.drawing.FillFormatType.NONE;
                           ((com.spire.presentation.packages.sprxzq)(recoveredValue104)).spr_u2031_ = recoveredValue106;
                           return (com.spire.presentation.packages.sprxzq)(recoveredValue105);
                        }
                     }
                  } else {
                     int recoveredValue107 = 0;
                     com.spire.presentation.drawing.FillFormat recoveredValue108 = ((com.spire.presentation.packages.sprvwq)(recoveredValue18)).spr_u2031_;
                     com.spire.presentation.ActiveSlide recoveredValue109 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
                     ((com.spire.presentation.packages.sprxzq)(recoveredValue4)).spr_u2507__u253A_((com.spire.presentation.drawing.FillFormat)(recoveredValue108), (com.spire.presentation.ActiveSlide)(recoveredValue109), (com.spire.presentation.packages.sprodr)(recoveredValue60));
                     com.spire.presentation.drawing.FillFormat recoveredValue110 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
                     com.spire.presentation.drawing.FillFormatType recoveredValue111 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue110)).getFillType();
                     com.spire.presentation.drawing.FillFormatType recoveredValue112 = com.spire.presentation.drawing.FillFormatType.GROUP;
                     if (((java.lang.Object)(recoveredValue111)) != ((java.lang.Object)(recoveredValue112))) {
                        com.spire.presentation.drawing.FillFormat recoveredValue113 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
                        com.spire.presentation.drawing.FillFormatType recoveredValue114 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue113)).getFillType();
                        com.spire.presentation.drawing.FillFormatType recoveredValue115 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
                        if (((java.lang.Object)(recoveredValue114)) == ((java.lang.Object)(recoveredValue115))) {
                           if (recoveredValue107 == 0) {
                              return (com.spire.presentation.packages.sprxzq)(recoveredValue4);
                           } else {
                              com.spire.presentation.ShapeCollection recoveredValue116 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                              com.spire.presentation.GroupShape recoveredValue117 = ((com.spire.presentation.collections.ShapeList)(recoveredValue116)).spr_u2023_;
                              com.spire.presentation.ShapeCollection recoveredValue118 = ((com.spire.presentation.Shape)(recoveredValue117)).spr_u00AC_;
                              if (!(recoveredValue118 == null)) {
                                 com.spire.presentation.ShapeCollection recoveredValue119 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                                 com.spire.presentation.GroupShape recoveredValue120 = ((com.spire.presentation.collections.ShapeList)(recoveredValue119)).spr_u2023_;
                                 com.spire.presentation.packages.sprxzq recoveredValue121 = ((com.spire.presentation.GroupShape)(recoveredValue120)).spr_u3027__u2156_();
                                 return (com.spire.presentation.packages.sprxzq)(recoveredValue121);
                              }
                              com.spire.presentation.packages.sprxzq recoveredValue123 = new com.spire.presentation.packages.sprxzq();
                              com.spire.presentation.packages.sprxzq recoveredValue124 = recoveredValue123;
                              com.spire.presentation.drawing.FillFormatType recoveredValue125 = com.spire.presentation.drawing.FillFormatType.NONE;
                              ((com.spire.presentation.packages.sprxzq)(recoveredValue123)).spr_u2031_ = recoveredValue125;
                              return (com.spire.presentation.packages.sprxzq)(recoveredValue124);
                           }
                        } else {
                           int recoveredValue126 = 0;
                           com.spire.presentation.drawing.FillFormat recoveredValue127 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
                           com.spire.presentation.ActiveSlide recoveredValue128 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
                           ((com.spire.presentation.packages.sprxzq)(recoveredValue4)).spr_u2507__u253A_((com.spire.presentation.drawing.FillFormat)(recoveredValue127), (com.spire.presentation.ActiveSlide)(recoveredValue128), (com.spire.presentation.packages.sprodr)(recoveredValue60));
                           if (recoveredValue126 == 0) {
                              return (com.spire.presentation.packages.sprxzq)(recoveredValue4);
                           } else {
                              com.spire.presentation.ShapeCollection recoveredValue129 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                              com.spire.presentation.GroupShape recoveredValue130 = ((com.spire.presentation.collections.ShapeList)(recoveredValue129)).spr_u2023_;
                              com.spire.presentation.ShapeCollection recoveredValue131 = ((com.spire.presentation.Shape)(recoveredValue130)).spr_u00AC_;
                              if (!(recoveredValue131 == null)) {
                                 com.spire.presentation.ShapeCollection recoveredValue132 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                                 com.spire.presentation.GroupShape recoveredValue133 = ((com.spire.presentation.collections.ShapeList)(recoveredValue132)).spr_u2023_;
                                 com.spire.presentation.packages.sprxzq recoveredValue134 = ((com.spire.presentation.GroupShape)(recoveredValue133)).spr_u3027__u2156_();
                                 return (com.spire.presentation.packages.sprxzq)(recoveredValue134);
                              }
                              com.spire.presentation.packages.sprxzq recoveredValue136 = new com.spire.presentation.packages.sprxzq();
                              com.spire.presentation.packages.sprxzq recoveredValue137 = recoveredValue136;
                              com.spire.presentation.drawing.FillFormatType recoveredValue138 = com.spire.presentation.drawing.FillFormatType.NONE;
                              ((com.spire.presentation.packages.sprxzq)(recoveredValue136)).spr_u2031_ = recoveredValue138;
                              return (com.spire.presentation.packages.sprxzq)(recoveredValue137);
                           }
                        }
                     } else {
                        int recoveredValue139 = 1;
                        if (1 == 0) {
                           return (com.spire.presentation.packages.sprxzq)(recoveredValue4);
                        } else {
                           com.spire.presentation.ShapeCollection recoveredValue140 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                           com.spire.presentation.GroupShape recoveredValue141 = ((com.spire.presentation.collections.ShapeList)(recoveredValue140)).spr_u2023_;
                           com.spire.presentation.ShapeCollection recoveredValue142 = ((com.spire.presentation.Shape)(recoveredValue141)).spr_u00AC_;
                           if (!(recoveredValue142 == null)) {
                              com.spire.presentation.ShapeCollection recoveredValue143 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                              com.spire.presentation.GroupShape recoveredValue144 = ((com.spire.presentation.collections.ShapeList)(recoveredValue143)).spr_u2023_;
                              com.spire.presentation.packages.sprxzq recoveredValue145 = ((com.spire.presentation.GroupShape)(recoveredValue144)).spr_u3027__u2156_();
                              return (com.spire.presentation.packages.sprxzq)(recoveredValue145);
                           }
                           com.spire.presentation.packages.sprxzq recoveredValue147 = new com.spire.presentation.packages.sprxzq();
                           com.spire.presentation.packages.sprxzq recoveredValue148 = recoveredValue147;
                           com.spire.presentation.drawing.FillFormatType recoveredValue149 = com.spire.presentation.drawing.FillFormatType.NONE;
                           ((com.spire.presentation.packages.sprxzq)(recoveredValue147)).spr_u2031_ = recoveredValue149;
                           return (com.spire.presentation.packages.sprxzq)(recoveredValue148);
                        }
                     }
                  }
               } else {
                  int recoveredValue150 = 1;
                  com.spire.presentation.drawing.FillFormat recoveredValue151 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
                  com.spire.presentation.drawing.FillFormatType recoveredValue152 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue151)).getFillType();
                  com.spire.presentation.drawing.FillFormatType recoveredValue153 = com.spire.presentation.drawing.FillFormatType.GROUP;
                  if (((java.lang.Object)(recoveredValue152)) != ((java.lang.Object)(recoveredValue153))) {
                     com.spire.presentation.drawing.FillFormat recoveredValue154 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
                     com.spire.presentation.drawing.FillFormatType recoveredValue155 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue154)).getFillType();
                     com.spire.presentation.drawing.FillFormatType recoveredValue156 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
                     if (((java.lang.Object)(recoveredValue155)) == ((java.lang.Object)(recoveredValue156))) {
                        if (recoveredValue150 == 0) {
                           return (com.spire.presentation.packages.sprxzq)(recoveredValue4);
                        } else {
                           com.spire.presentation.ShapeCollection recoveredValue157 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                           com.spire.presentation.GroupShape recoveredValue158 = ((com.spire.presentation.collections.ShapeList)(recoveredValue157)).spr_u2023_;
                           com.spire.presentation.ShapeCollection recoveredValue159 = ((com.spire.presentation.Shape)(recoveredValue158)).spr_u00AC_;
                           if (!(recoveredValue159 == null)) {
                              com.spire.presentation.ShapeCollection recoveredValue160 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                              com.spire.presentation.GroupShape recoveredValue161 = ((com.spire.presentation.collections.ShapeList)(recoveredValue160)).spr_u2023_;
                              com.spire.presentation.packages.sprxzq recoveredValue162 = ((com.spire.presentation.GroupShape)(recoveredValue161)).spr_u3027__u2156_();
                              return (com.spire.presentation.packages.sprxzq)(recoveredValue162);
                           }
                           com.spire.presentation.packages.sprxzq recoveredValue164 = new com.spire.presentation.packages.sprxzq();
                           com.spire.presentation.packages.sprxzq recoveredValue165 = recoveredValue164;
                           com.spire.presentation.drawing.FillFormatType recoveredValue166 = com.spire.presentation.drawing.FillFormatType.NONE;
                           ((com.spire.presentation.packages.sprxzq)(recoveredValue164)).spr_u2031_ = recoveredValue166;
                           return (com.spire.presentation.packages.sprxzq)(recoveredValue165);
                        }
                     } else {
                        int recoveredValue167 = 0;
                        com.spire.presentation.drawing.FillFormat recoveredValue168 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
                        com.spire.presentation.ActiveSlide recoveredValue169 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
                        ((com.spire.presentation.packages.sprxzq)(recoveredValue4)).spr_u2507__u253A_((com.spire.presentation.drawing.FillFormat)(recoveredValue168), (com.spire.presentation.ActiveSlide)(recoveredValue169), (com.spire.presentation.packages.sprodr)(recoveredValue60));
                        if (recoveredValue167 == 0) {
                           return (com.spire.presentation.packages.sprxzq)(recoveredValue4);
                        } else {
                           com.spire.presentation.ShapeCollection recoveredValue170 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                           com.spire.presentation.GroupShape recoveredValue171 = ((com.spire.presentation.collections.ShapeList)(recoveredValue170)).spr_u2023_;
                           com.spire.presentation.ShapeCollection recoveredValue172 = ((com.spire.presentation.Shape)(recoveredValue171)).spr_u00AC_;
                           if (!(recoveredValue172 == null)) {
                              com.spire.presentation.ShapeCollection recoveredValue173 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                              com.spire.presentation.GroupShape recoveredValue174 = ((com.spire.presentation.collections.ShapeList)(recoveredValue173)).spr_u2023_;
                              com.spire.presentation.packages.sprxzq recoveredValue175 = ((com.spire.presentation.GroupShape)(recoveredValue174)).spr_u3027__u2156_();
                              return (com.spire.presentation.packages.sprxzq)(recoveredValue175);
                           }
                           com.spire.presentation.packages.sprxzq recoveredValue177 = new com.spire.presentation.packages.sprxzq();
                           com.spire.presentation.packages.sprxzq recoveredValue178 = recoveredValue177;
                           com.spire.presentation.drawing.FillFormatType recoveredValue179 = com.spire.presentation.drawing.FillFormatType.NONE;
                           ((com.spire.presentation.packages.sprxzq)(recoveredValue177)).spr_u2031_ = recoveredValue179;
                           return (com.spire.presentation.packages.sprxzq)(recoveredValue178);
                        }
                     }
                  } else {
                     int recoveredValue180 = 1;
                     if (1 == 0) {
                        return (com.spire.presentation.packages.sprxzq)(recoveredValue4);
                     } else {
                        com.spire.presentation.ShapeCollection recoveredValue181 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                        com.spire.presentation.GroupShape recoveredValue182 = ((com.spire.presentation.collections.ShapeList)(recoveredValue181)).spr_u2023_;
                        com.spire.presentation.ShapeCollection recoveredValue183 = ((com.spire.presentation.Shape)(recoveredValue182)).spr_u00AC_;
                        if (!(recoveredValue183 == null)) {
                           com.spire.presentation.ShapeCollection recoveredValue184 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
                           com.spire.presentation.GroupShape recoveredValue185 = ((com.spire.presentation.collections.ShapeList)(recoveredValue184)).spr_u2023_;
                           com.spire.presentation.packages.sprxzq recoveredValue186 = ((com.spire.presentation.GroupShape)(recoveredValue185)).spr_u3027__u2156_();
                           return (com.spire.presentation.packages.sprxzq)(recoveredValue186);
                        }
                        com.spire.presentation.packages.sprxzq recoveredValue188 = new com.spire.presentation.packages.sprxzq();
                        com.spire.presentation.packages.sprxzq recoveredValue189 = recoveredValue188;
                        com.spire.presentation.drawing.FillFormatType recoveredValue190 = com.spire.presentation.drawing.FillFormatType.NONE;
                        ((com.spire.presentation.packages.sprxzq)(recoveredValue188)).spr_u2031_ = recoveredValue190;
                        return (com.spire.presentation.packages.sprxzq)(recoveredValue189);
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.Shape recoveredValue191 = recoveredValue1[recoveredValue13];
            java.lang.Class recoveredValue192 = com.spire.presentation.ShapeNode.class;
            java.lang.Object recoveredValue193 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue191), (java.lang.Class)(recoveredValue192));
            com.spire.presentation.ShapeNode recoveredValue194 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue193));
            com.spire.presentation.ShapeNode recoveredValue195 = recoveredValue194;
            if (recoveredValue194 == null) {
               com.spire.presentation.Shape recoveredValue196 = recoveredValue1[recoveredValue13];
               com.spire.presentation.drawing.FillFormat recoveredValue197 = ((com.spire.presentation.Shape)(recoveredValue196)).spr_u233B_;
               com.spire.presentation.drawing.FillFormatType recoveredValue198 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue197)).getFillType();
               com.spire.presentation.drawing.FillFormatType recoveredValue199 = com.spire.presentation.drawing.FillFormatType.GROUP;
               if (((java.lang.Object)(recoveredValue198)) != ((java.lang.Object)(recoveredValue199))) {
                  com.spire.presentation.Shape recoveredValue200 = recoveredValue1[recoveredValue13];
                  com.spire.presentation.drawing.FillFormat recoveredValue201 = ((com.spire.presentation.Shape)(recoveredValue200)).spr_u233B_;
                  com.spire.presentation.drawing.FillFormatType recoveredValue202 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue201)).getFillType();
                  com.spire.presentation.drawing.FillFormatType recoveredValue203 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
                  if (((java.lang.Object)(recoveredValue202)) == ((java.lang.Object)(recoveredValue203))) {
                     int recoveredValue204 = recoveredValue13 + (-1);
                     com.spire.presentation.packages.sprodr recoveredValue205 = (com.spire.presentation.packages.sprodr)(recoveredValue11);
                     int recoveredValue206 = (int)(recoveredValue12);
                     int recoveredValue207 = (int)(recoveredValue204);
                     int recoveredValue208 = (int)(recoveredValue204);
                     recoveredValue11 = recoveredValue205;
                     recoveredValue12 = recoveredValue206;
                     recoveredValue13 = recoveredValue207;
                     recoveredValue14 = recoveredValue208;
                     continue looprecoveredValue15;
                  } else {
                     int recoveredValue209 = 0;
                     com.spire.presentation.Shape recoveredValue210 = recoveredValue1[recoveredValue13];
                     com.spire.presentation.drawing.FillFormat recoveredValue211 = ((com.spire.presentation.Shape)(recoveredValue210)).spr_u233B_;
                     com.spire.presentation.ActiveSlide recoveredValue212 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
                     ((com.spire.presentation.packages.sprxzq)(recoveredValue4)).spr_u2507__u253A_((com.spire.presentation.drawing.FillFormat)(recoveredValue211), (com.spire.presentation.ActiveSlide)(recoveredValue212), (com.spire.presentation.packages.sprodr)(recoveredValue11));
                     int recoveredValue213 = recoveredValue13 + (-1);
                     com.spire.presentation.packages.sprodr recoveredValue214 = (com.spire.presentation.packages.sprodr)(recoveredValue11);
                     int recoveredValue215 = (int)(recoveredValue209);
                     int recoveredValue216 = (int)(recoveredValue213);
                     int recoveredValue217 = (int)(recoveredValue213);
                     recoveredValue11 = recoveredValue214;
                     recoveredValue12 = recoveredValue215;
                     recoveredValue13 = recoveredValue216;
                     recoveredValue14 = recoveredValue217;
                     continue looprecoveredValue15;
                  }
               } else {
                  int recoveredValue218 = 1;
                  int recoveredValue219 = recoveredValue13 + (-1);
                  com.spire.presentation.packages.sprodr recoveredValue220 = (com.spire.presentation.packages.sprodr)(recoveredValue11);
                  int recoveredValue221 = (int)(recoveredValue218);
                  int recoveredValue222 = (int)(recoveredValue219);
                  int recoveredValue223 = (int)(recoveredValue219);
                  recoveredValue11 = recoveredValue220;
                  recoveredValue12 = recoveredValue221;
                  recoveredValue13 = recoveredValue222;
                  recoveredValue14 = recoveredValue223;
                  continue looprecoveredValue15;
               }
            } else {
               com.spire.presentation.ActiveSlide recoveredValue224 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
               com.spire.presentation.packages.sprvwq recoveredValue225 = ((com.spire.presentation.ShapeNode)(recoveredValue195)).spr_u322F__u20E0__u253E_((com.spire.presentation.ActiveSlide)(recoveredValue224));
               com.spire.presentation.packages.sprvwq recoveredValue226 = recoveredValue225;
               if (recoveredValue225 == null) {
                  com.spire.presentation.Shape recoveredValue227 = recoveredValue1[recoveredValue13];
                  com.spire.presentation.drawing.FillFormat recoveredValue228 = ((com.spire.presentation.Shape)(recoveredValue227)).spr_u233B_;
                  com.spire.presentation.drawing.FillFormatType recoveredValue229 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue228)).getFillType();
                  com.spire.presentation.drawing.FillFormatType recoveredValue230 = com.spire.presentation.drawing.FillFormatType.GROUP;
                  if (((java.lang.Object)(recoveredValue229)) != ((java.lang.Object)(recoveredValue230))) {
                     com.spire.presentation.Shape recoveredValue231 = recoveredValue1[recoveredValue13];
                     com.spire.presentation.drawing.FillFormat recoveredValue232 = ((com.spire.presentation.Shape)(recoveredValue231)).spr_u233B_;
                     com.spire.presentation.drawing.FillFormatType recoveredValue233 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue232)).getFillType();
                     com.spire.presentation.drawing.FillFormatType recoveredValue234 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
                     if (((java.lang.Object)(recoveredValue233)) == ((java.lang.Object)(recoveredValue234))) {
                        int recoveredValue235 = recoveredValue13 + (-1);
                        com.spire.presentation.packages.sprodr recoveredValue236 = (com.spire.presentation.packages.sprodr)(recoveredValue11);
                        int recoveredValue237 = (int)(recoveredValue12);
                        int recoveredValue238 = (int)(recoveredValue235);
                        int recoveredValue239 = (int)(recoveredValue235);
                        recoveredValue11 = recoveredValue236;
                        recoveredValue12 = recoveredValue237;
                        recoveredValue13 = recoveredValue238;
                        recoveredValue14 = recoveredValue239;
                        continue looprecoveredValue15;
                     } else {
                        int recoveredValue240 = 0;
                        com.spire.presentation.Shape recoveredValue241 = recoveredValue1[recoveredValue13];
                        com.spire.presentation.drawing.FillFormat recoveredValue242 = ((com.spire.presentation.Shape)(recoveredValue241)).spr_u233B_;
                        com.spire.presentation.ActiveSlide recoveredValue243 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
                        ((com.spire.presentation.packages.sprxzq)(recoveredValue4)).spr_u2507__u253A_((com.spire.presentation.drawing.FillFormat)(recoveredValue242), (com.spire.presentation.ActiveSlide)(recoveredValue243), (com.spire.presentation.packages.sprodr)(recoveredValue11));
                        int recoveredValue244 = recoveredValue13 + (-1);
                        com.spire.presentation.packages.sprodr recoveredValue245 = (com.spire.presentation.packages.sprodr)(recoveredValue11);
                        int recoveredValue246 = (int)(recoveredValue240);
                        int recoveredValue247 = (int)(recoveredValue244);
                        int recoveredValue248 = (int)(recoveredValue244);
                        recoveredValue11 = recoveredValue245;
                        recoveredValue12 = recoveredValue246;
                        recoveredValue13 = recoveredValue247;
                        recoveredValue14 = recoveredValue248;
                        continue looprecoveredValue15;
                     }
                  } else {
                     int recoveredValue249 = 1;
                     int recoveredValue250 = recoveredValue13 + (-1);
                     com.spire.presentation.packages.sprodr recoveredValue251 = (com.spire.presentation.packages.sprodr)(recoveredValue11);
                     int recoveredValue252 = (int)(recoveredValue249);
                     int recoveredValue253 = (int)(recoveredValue250);
                     int recoveredValue254 = (int)(recoveredValue250);
                     recoveredValue11 = recoveredValue251;
                     recoveredValue12 = recoveredValue252;
                     recoveredValue13 = recoveredValue253;
                     recoveredValue14 = recoveredValue254;
                     continue looprecoveredValue15;
                  }
               } else {
                  com.spire.presentation.packages.sprodr recoveredValue255 = ((com.spire.presentation.packages.sprvwq)(recoveredValue226)).spr_u201D_;
                  com.spire.presentation.packages.sprodr recoveredValue256 = recoveredValue255;
                  com.spire.presentation.drawing.FillFormat recoveredValue257 = ((com.spire.presentation.packages.sprvwq)(recoveredValue226)).spr_u2031_;
                  com.spire.presentation.drawing.FillFormatType recoveredValue258 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue257)).getFillType();
                  com.spire.presentation.drawing.FillFormatType recoveredValue259 = com.spire.presentation.drawing.FillFormatType.GROUP;
                  if (((java.lang.Object)(recoveredValue258)) != ((java.lang.Object)(recoveredValue259))) {
                     com.spire.presentation.drawing.FillFormat recoveredValue260 = ((com.spire.presentation.packages.sprvwq)(recoveredValue226)).spr_u2031_;
                     com.spire.presentation.drawing.FillFormatType recoveredValue261 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue260)).getFillType();
                     com.spire.presentation.drawing.FillFormatType recoveredValue262 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
                     if (((java.lang.Object)(recoveredValue261)) == ((java.lang.Object)(recoveredValue262))) {
                        com.spire.presentation.Shape recoveredValue263 = recoveredValue1[recoveredValue13];
                        com.spire.presentation.drawing.FillFormat recoveredValue264 = ((com.spire.presentation.Shape)(recoveredValue263)).spr_u233B_;
                        com.spire.presentation.drawing.FillFormatType recoveredValue265 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue264)).getFillType();
                        com.spire.presentation.drawing.FillFormatType recoveredValue266 = com.spire.presentation.drawing.FillFormatType.GROUP;
                        if (((java.lang.Object)(recoveredValue265)) != ((java.lang.Object)(recoveredValue266))) {
                           com.spire.presentation.Shape recoveredValue267 = recoveredValue1[recoveredValue13];
                           com.spire.presentation.drawing.FillFormat recoveredValue268 = ((com.spire.presentation.Shape)(recoveredValue267)).spr_u233B_;
                           com.spire.presentation.drawing.FillFormatType recoveredValue269 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue268)).getFillType();
                           com.spire.presentation.drawing.FillFormatType recoveredValue270 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
                           if (((java.lang.Object)(recoveredValue269)) == ((java.lang.Object)(recoveredValue270))) {
                              int recoveredValue271 = recoveredValue13 + (-1);
                              com.spire.presentation.packages.sprodr recoveredValue272 = (com.spire.presentation.packages.sprodr)(recoveredValue256);
                              int recoveredValue273 = (int)(recoveredValue12);
                              int recoveredValue274 = (int)(recoveredValue271);
                              int recoveredValue275 = (int)(recoveredValue271);
                              recoveredValue11 = recoveredValue272;
                              recoveredValue12 = recoveredValue273;
                              recoveredValue13 = recoveredValue274;
                              recoveredValue14 = recoveredValue275;
                              continue looprecoveredValue15;
                           } else {
                              int recoveredValue276 = 0;
                              com.spire.presentation.Shape recoveredValue277 = recoveredValue1[recoveredValue13];
                              com.spire.presentation.drawing.FillFormat recoveredValue278 = ((com.spire.presentation.Shape)(recoveredValue277)).spr_u233B_;
                              com.spire.presentation.ActiveSlide recoveredValue279 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
                              ((com.spire.presentation.packages.sprxzq)(recoveredValue4)).spr_u2507__u253A_((com.spire.presentation.drawing.FillFormat)(recoveredValue278), (com.spire.presentation.ActiveSlide)(recoveredValue279), (com.spire.presentation.packages.sprodr)(recoveredValue256));
                              int recoveredValue280 = recoveredValue13 + (-1);
                              com.spire.presentation.packages.sprodr recoveredValue281 = (com.spire.presentation.packages.sprodr)(recoveredValue256);
                              int recoveredValue282 = (int)(recoveredValue276);
                              int recoveredValue283 = (int)(recoveredValue280);
                              int recoveredValue284 = (int)(recoveredValue280);
                              recoveredValue11 = recoveredValue281;
                              recoveredValue12 = recoveredValue282;
                              recoveredValue13 = recoveredValue283;
                              recoveredValue14 = recoveredValue284;
                              continue looprecoveredValue15;
                           }
                        } else {
                           int recoveredValue285 = 1;
                           int recoveredValue286 = recoveredValue13 + (-1);
                           com.spire.presentation.packages.sprodr recoveredValue287 = (com.spire.presentation.packages.sprodr)(recoveredValue256);
                           int recoveredValue288 = (int)(recoveredValue285);
                           int recoveredValue289 = (int)(recoveredValue286);
                           int recoveredValue290 = (int)(recoveredValue286);
                           recoveredValue11 = recoveredValue287;
                           recoveredValue12 = recoveredValue288;
                           recoveredValue13 = recoveredValue289;
                           recoveredValue14 = recoveredValue290;
                           continue looprecoveredValue15;
                        }
                     } else {
                        int recoveredValue291 = 0;
                        com.spire.presentation.drawing.FillFormat recoveredValue292 = ((com.spire.presentation.packages.sprvwq)(recoveredValue226)).spr_u2031_;
                        com.spire.presentation.ActiveSlide recoveredValue293 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
                        ((com.spire.presentation.packages.sprxzq)(recoveredValue4)).spr_u2507__u253A_((com.spire.presentation.drawing.FillFormat)(recoveredValue292), (com.spire.presentation.ActiveSlide)(recoveredValue293), (com.spire.presentation.packages.sprodr)(recoveredValue256));
                        com.spire.presentation.Shape recoveredValue294 = recoveredValue1[recoveredValue13];
                        com.spire.presentation.drawing.FillFormat recoveredValue295 = ((com.spire.presentation.Shape)(recoveredValue294)).spr_u233B_;
                        com.spire.presentation.drawing.FillFormatType recoveredValue296 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue295)).getFillType();
                        com.spire.presentation.drawing.FillFormatType recoveredValue297 = com.spire.presentation.drawing.FillFormatType.GROUP;
                        if (((java.lang.Object)(recoveredValue296)) != ((java.lang.Object)(recoveredValue297))) {
                           com.spire.presentation.Shape recoveredValue298 = recoveredValue1[recoveredValue13];
                           com.spire.presentation.drawing.FillFormat recoveredValue299 = ((com.spire.presentation.Shape)(recoveredValue298)).spr_u233B_;
                           com.spire.presentation.drawing.FillFormatType recoveredValue300 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue299)).getFillType();
                           com.spire.presentation.drawing.FillFormatType recoveredValue301 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
                           if (((java.lang.Object)(recoveredValue300)) == ((java.lang.Object)(recoveredValue301))) {
                              int recoveredValue302 = recoveredValue13 + (-1);
                              com.spire.presentation.packages.sprodr recoveredValue303 = (com.spire.presentation.packages.sprodr)(recoveredValue256);
                              int recoveredValue304 = (int)(recoveredValue291);
                              int recoveredValue305 = (int)(recoveredValue302);
                              int recoveredValue306 = (int)(recoveredValue302);
                              recoveredValue11 = recoveredValue303;
                              recoveredValue12 = recoveredValue304;
                              recoveredValue13 = recoveredValue305;
                              recoveredValue14 = recoveredValue306;
                              continue looprecoveredValue15;
                           } else {
                              int recoveredValue307 = 0;
                              com.spire.presentation.Shape recoveredValue308 = recoveredValue1[recoveredValue13];
                              com.spire.presentation.drawing.FillFormat recoveredValue309 = ((com.spire.presentation.Shape)(recoveredValue308)).spr_u233B_;
                              com.spire.presentation.ActiveSlide recoveredValue310 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
                              ((com.spire.presentation.packages.sprxzq)(recoveredValue4)).spr_u2507__u253A_((com.spire.presentation.drawing.FillFormat)(recoveredValue309), (com.spire.presentation.ActiveSlide)(recoveredValue310), (com.spire.presentation.packages.sprodr)(recoveredValue256));
                              int recoveredValue311 = recoveredValue13 + (-1);
                              com.spire.presentation.packages.sprodr recoveredValue312 = (com.spire.presentation.packages.sprodr)(recoveredValue256);
                              int recoveredValue313 = (int)(recoveredValue307);
                              int recoveredValue314 = (int)(recoveredValue311);
                              int recoveredValue315 = (int)(recoveredValue311);
                              recoveredValue11 = recoveredValue312;
                              recoveredValue12 = recoveredValue313;
                              recoveredValue13 = recoveredValue314;
                              recoveredValue14 = recoveredValue315;
                              continue looprecoveredValue15;
                           }
                        } else {
                           int recoveredValue316 = 1;
                           int recoveredValue317 = recoveredValue13 + (-1);
                           com.spire.presentation.packages.sprodr recoveredValue318 = (com.spire.presentation.packages.sprodr)(recoveredValue256);
                           int recoveredValue319 = (int)(recoveredValue316);
                           int recoveredValue320 = (int)(recoveredValue317);
                           int recoveredValue321 = (int)(recoveredValue317);
                           recoveredValue11 = recoveredValue318;
                           recoveredValue12 = recoveredValue319;
                           recoveredValue13 = recoveredValue320;
                           recoveredValue14 = recoveredValue321;
                           continue looprecoveredValue15;
                        }
                     }
                  } else {
                     int recoveredValue322 = 1;
                     com.spire.presentation.Shape recoveredValue323 = recoveredValue1[recoveredValue13];
                     com.spire.presentation.drawing.FillFormat recoveredValue324 = ((com.spire.presentation.Shape)(recoveredValue323)).spr_u233B_;
                     com.spire.presentation.drawing.FillFormatType recoveredValue325 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue324)).getFillType();
                     com.spire.presentation.drawing.FillFormatType recoveredValue326 = com.spire.presentation.drawing.FillFormatType.GROUP;
                     if (((java.lang.Object)(recoveredValue325)) != ((java.lang.Object)(recoveredValue326))) {
                        com.spire.presentation.Shape recoveredValue327 = recoveredValue1[recoveredValue13];
                        com.spire.presentation.drawing.FillFormat recoveredValue328 = ((com.spire.presentation.Shape)(recoveredValue327)).spr_u233B_;
                        com.spire.presentation.drawing.FillFormatType recoveredValue329 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue328)).getFillType();
                        com.spire.presentation.drawing.FillFormatType recoveredValue330 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
                        if (((java.lang.Object)(recoveredValue329)) == ((java.lang.Object)(recoveredValue330))) {
                           int recoveredValue331 = recoveredValue13 + (-1);
                           com.spire.presentation.packages.sprodr recoveredValue332 = (com.spire.presentation.packages.sprodr)(recoveredValue256);
                           int recoveredValue333 = (int)(recoveredValue322);
                           int recoveredValue334 = (int)(recoveredValue331);
                           int recoveredValue335 = (int)(recoveredValue331);
                           recoveredValue11 = recoveredValue332;
                           recoveredValue12 = recoveredValue333;
                           recoveredValue13 = recoveredValue334;
                           recoveredValue14 = recoveredValue335;
                           continue looprecoveredValue15;
                        } else {
                           int recoveredValue336 = 0;
                           com.spire.presentation.Shape recoveredValue337 = recoveredValue1[recoveredValue13];
                           com.spire.presentation.drawing.FillFormat recoveredValue338 = ((com.spire.presentation.Shape)(recoveredValue337)).spr_u233B_;
                           com.spire.presentation.ActiveSlide recoveredValue339 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
                           ((com.spire.presentation.packages.sprxzq)(recoveredValue4)).spr_u2507__u253A_((com.spire.presentation.drawing.FillFormat)(recoveredValue338), (com.spire.presentation.ActiveSlide)(recoveredValue339), (com.spire.presentation.packages.sprodr)(recoveredValue256));
                           int recoveredValue340 = recoveredValue13 + (-1);
                           com.spire.presentation.packages.sprodr recoveredValue341 = (com.spire.presentation.packages.sprodr)(recoveredValue256);
                           int recoveredValue342 = (int)(recoveredValue336);
                           int recoveredValue343 = (int)(recoveredValue340);
                           int recoveredValue344 = (int)(recoveredValue340);
                           recoveredValue11 = recoveredValue341;
                           recoveredValue12 = recoveredValue342;
                           recoveredValue13 = recoveredValue343;
                           recoveredValue14 = recoveredValue344;
                           continue looprecoveredValue15;
                        }
                     } else {
                        int recoveredValue345 = 1;
                        int recoveredValue346 = recoveredValue13 + (-1);
                        com.spire.presentation.packages.sprodr recoveredValue347 = (com.spire.presentation.packages.sprodr)(recoveredValue256);
                        int recoveredValue348 = (int)(recoveredValue345);
                        int recoveredValue349 = (int)(recoveredValue346);
                        int recoveredValue350 = (int)(recoveredValue346);
                        recoveredValue11 = recoveredValue347;
                        recoveredValue12 = recoveredValue348;
                        recoveredValue13 = recoveredValue349;
                        recoveredValue14 = recoveredValue350;
                        continue looprecoveredValue15;
                     }
                  }
               }
            }
         }
      }
   }

   

   public ShapeAdjustCollection getAdjustments() {
      return this.spr_u201D_;
   }

   public sprwkca spr_u322C__u20DD__u253F_/* $VF was: spr㈬⃝┿ */(ActiveSlide activeslide) {
      Theme a = this.getParent().getTheme();
      ShapeStyleEx shapestyleex = this.getShapeStyle();
      return a != null && shapestyleex != null
         ? a.spr_u2533__u253A_/* $VF was: spr┳┺ */(activeslide, shapestyleex.getLineStyleIndex() & 65535, shapestyleex.getLineColor())
         : null;
   }

   

   public sprmgba spr_u232B__u2540_/* $VF was: spr⌫╀ */(GraphicFrame graphicframe, sprqgp sprqgp, sprdrja sprdrja, Shape[] ashape, spraeca spraeca) throws Exception {
      sprvba[] asprvba1 = new sprvba[ashape.length * 2 + 2];
      int j1 = 1;
      sprvba[] asprvba = asprvba1;
      int i = 0;

      int a;
      for (int k = a = 0; k < ashape.length; k = a) {
         ShapeNode ax;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ashape[a], ShapeNode.class)) != null) {
            int i1 = i;
            ActiveSlide activeslide = spraeca.spr_u3004__u2153_/* $VF was: spr〄⅓ */();
            i++;
            asprvba[i1] = ax.spr_u322C__u20DD__u253F_/* $VF was: spr㈬⃝┿ */(activeslide);
         }

         int l = i++;
         TextLineFormat textlineformat = ashape[a].getLine();
         a++;
         asprvba[l] = textlineformat;
      }

      j1 = i;
      ActiveSlide activeslide1 = spraeca.spr_u3004__u2153_/* $VF was: spr〄⅓ */();
      i++;
      asprvba[j1] = this.spr_u322C__u20DD__u253F_/* $VF was: spr㈬⃝┿ */(activeslide1);
      asprvba[i++] = this.spr_u232B_;
      return new sprmgba(new sprfcba(graphicframe, sprqgp, sprdrja, spraeca.spr_u3004__u2153_/* $VF was: spr〄⅓ */(), spraeca), asprvba);
   }

   public void spr_uFE3B__u253F_/* $VF was: spr︻┿ */(sprokz sprokz, sprcjz sprcjz, sprzmz sprzmz) throws Exception {
      sprokz.spr_u244A__u2593_/* $VF was: spr⑊▓ */();
      Shape[] a = this.spr_u2510__u253F_/* $VF was: spr┐┿ */();
      this.spr_u2022__u253F_/* $VF was: spr•┿ */(sprokz, sprcjz, a);
      this.spr_u2519__u253F_/* $VF was: spr┙┿ */(sprokz, sprcjz, a);
   }

   public void spr_u232D__u253F_/* $VF was: spr⌭┿ */(sprdtz sprdtz, spraeca spraeca, sprneca[] asprneca, GraphicFrame graphicframe, Shape[] ashape) throws Exception {
      if (asprneca.length != 0) {
         FillFormatType a = this.getLine().getFillType();
         if (this.spr_u3020__u253E_/* $VF was: spr〠┾ */() && !this.spr_u2328__u2540_/* $VF was: spr⌨╀ */()) {
            this.getLine().setFillType(FillFormatType.NONE);
         }

         sprmgba ax;
         if ((ax = this.spr_u232B__u2540_/* $VF was: spr⌫╀ */(graphicframe, sprdtz.spr_u203B__u2122_/* $VF was: spr※™ */(), asprneca[0].spr_u201D_, ashape, spraeca))
                  .spr_u2584__u322D__u20DF_/* $VF was: spr▄㈭⃟ */()
               == LineJoinType.ROUND
            && (this.spr_u2031_.spr_u2584__u253D_/* $VF was: spr▄┽ */() == ShapeType.RIGHT_ARROW || this.spr_u2031_.spr_u2584__u253D_/* $VF was: spr▄┽ */() == ShapeType.DOWN_ARROW)) {
            ax.spr_u00A9__u322D__u20DF_/* $VF was: spr©㈭⃟ */(LineJoinType.MITER);
         }

         sprmgba sprmgbax;
         if (ax.spr_u2524__u2539_/* $VF was: spr┤┹ */() == spreiba.spr_u00B6_ && ax.spr_u2510__u2539_/* $VF was: spr┐┹ */() == spreiba.spr_u00B6_) {
            sprmgbax = ax;
         } else {
            sprmgba sprmgbax__local893_21 = sprmgbax = new sprmgba(ax);
            sprmgbax__local893_21.spr_u252E__u322D__u20DF_/* $VF was: spr┮㈭⃟ */(spreiba.spr_u00B6_);
            sprmgbax__local893_21.spr_u2555__u322D__u20DF_/* $VF was: spr╕㈭⃟ */(spreiba.spr_u00B6_);
         }

         int axx;
         for (int j = axx = 0; j < asprneca.length; j = ++axx) {
            if (asprneca[axx].spr_u244A__u3181_/* $VF was: spr⑊ㆁ */() != ShapeElementStrokeSource.NO_STROKE && asprneca[axx].spr_u201D_.spr_u2528__u2519_/* $VF was: spr┨┙ */() >= 1) {
               sprdtz.spr_u232C__u25A1_/* $VF was: spr⌬□ */(asprneca[axx].spr_u201D_, asprneca[axx].spr_u2019_ ? sprmgbax : ax, null);
            }
         }

         this.getLine().setFillType(a);
      }
   }

   @Override
   public sprqbca spr_u25A8__u253F_/* $VF was: spr▨┿ */() {
      Shape[] ashape = this.spr_u2510__u253F_/* $VF was: spr┐┿ */();
      sprqbca sprqbca = new sprqbca();
      sprodr sprodr = com.spire.presentation.packages.sprodr.spr_u2018_;

      int a;
      for (int j = a = 0; j < ashape.length; j = a) {
         sprhzba ax;
         ShapeNode axx;
         if ((axx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ashape[a], ShapeNode.class)) != null && (ax = axx.spr_u215B__u253F_/* $VF was: spr⅛┿ */(this.spr_u203B_)) != null) {
            sprodr = ax.spr_u201D_;
            sprqbca.spr_u252E__u3028_/* $VF was: spr┮〨 */(ax.spr_u2031_, this.spr_u203B_, sprodr);
         }

         FormatThreeD formatthreed = ashape[a].spr_u2018_;
         a++;
         sprqbca.spr_u252E__u3028_/* $VF was: spr┮〨 */(formatthreed, this.spr_u203B_, sprodr);
      }

      sprhzba sprhzba;
      if ((sprhzba = this.spr_u215B__u253F_/* $VF was: spr⅛┿ */(this.spr_u203B_)) != null) {
         sprodr = sprhzba.spr_u201D_;
         sprqbca.spr_u252E__u3028_/* $VF was: spr┮〨 */(sprhzba.spr_u2031_, this.spr_u203B_, sprodr);
      }

      sprqbca.spr_u252E__u3028_/* $VF was: spr┮〨 */(this.spr_u2018_, this.spr_u203B_, sprodr);
      return sprqbca;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprybba spr_u2021__u253F_/* $VF was: spr‡┿ */(
      sprdtz sprdtz,
      GraphicFrame graphicframe,
      sprdrja sprdrja,
      sprybba[] asprybba,
      ShapeElementFillSource shapeelementfillsource,
      sprouaa sprouaa,
      sprefa sprefa,
      Shape[] ashape,
      spraeca spraeca
   ) throws Exception {
      sprybba a;
      if ((a = asprybba[shapeelementfillsource.getValue()]) != null) {
         return a;
      }

      ActiveSlide activeslide = spraeca.spr_u3004__u2153_/* $VF was: spr〄⅓ */();
      switch (sprpwba.spr_u2031_[shapeelementfillsource.ordinal()]) {
         case 1:
         case 2:
         case 3:
         case 4:

            a = (sprybba)this.spr_u2021__u253F_/* $VF was: spr‡┿ */(sprdtz, graphicframe, sprdrja, asprybba, ShapeElementFillSource.SHAPE, sprouaa, sprefa, ashape, spraeca)
               .spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
            sprybba[] asprybba2;
            switch (sprpwba.spr_u201D_[a.spr_u2583_/* $VF was: spr▃ */().ordinal()]) {
               case 1:

                  a.spr_u2504__u322D__u20DF_/* $VF was: spr┄㈭⃟ */(this.spr_u2593__u253F_/* $VF was: spr▓┿ */(a.spr_u25A9__u322D__u20DF_/* $VF was: spr▩㈭⃟ */(), shapeelementfillsource));
                  asprybba2 = asprybba;
                  break;
               case 2:
                  a.spr_u2504__u322D__u20DF_/* $VF was: spr┄㈭⃟ */(this.spr_u2593__u253F_/* $VF was: spr▓┿ */(a.spr_u25A9__u322D__u20DF_/* $VF was: spr▩㈭⃟ */(), shapeelementfillsource));
                  a.spr_u2595__u3180_/* $VF was: spr▕ㆀ */(this.spr_u2593__u253F_/* $VF was: spr▓┿ */(a.spr_u2515__u250F_/* $VF was: spr┕┏ */(), shapeelementfillsource));
                  asprybba2 = asprybba;
                  break;
               case 3:
                  spragp spragp = a.spr_u25A5__u322D__u20DF_/* $VF was: spr▥㈭⃟ */();

                  int j2;
                  for (int k5 = j2 = 0; k5 < spragp.size(); k5 = j2) {
                     Object object = spragp.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(j2);
                     sprmqja sprmqja = (sprmqja)spragp.spr_u253C__u250D_/* $VF was: spr┼┍ */(j2);
                     j2++;
                     spragp.spr_u257A__u00AC_/* $VF was: spr╺¬ */(object, this.spr_u2593__u253F_/* $VF was: spr▓┿ */(sprmqja, shapeelementfillsource));
                  }

                  a.spr_u25A0__u322E__u20DE_/* $VF was: spr■㈮⃞ */(spragp);
                  asprybba2 = asprybba;
                  break;
               case 4:
               case 5:
                  sprgmja sprgmja = a.spr_u2523__u00A7_/* $VF was: spr┣§ */();
                  String s;
                  if ((s = spraeca.spr_u222F__u2154_/* $VF was: spr∯⅔ */(sprgmja)) != null) {
                     int k2 = 0;
                     String s1;
                     switch (sprpwba.spr_u2031_[shapeelementfillsource.ordinal()]) {
                        case 1:

                           k2 = 6;
                           s1 = s;
                           break;
                        case 2:
                           k2 = 8;
                           s1 = s;
                           break;
                        case 3:
                           k2 = -6;
                           s1 = s;
                           break;
                        case 4:
                           k2 = -8;
                        default:
                           s1 = s;
                     }

                     s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s1, new StringBuilder().insert(0, " ").append(k2).toString());
                     spruzaa spruzaa;
                     if ((spruzaa = spraeca.spr_uFE3C__u2154_/* $VF was: spr︼⅔ */(s)) == null) {
                        sprvkja sprvkja;
                        sprzsaa sprzsaa = com.spire.presentation.packages.sprzsaa.spr_u2243__u25A2_/* $VF was: spr≃▢ */(sprgmja instanceof sprvkja ? (sprvkja = (sprvkja)sprgmja) : new sprvkja(sprgmja));
                        int ax;
                        if (k2 > 0) {
                           for (int i5 = ax = 0; i5 < sprzsaa.spr_u201D_.length; i5 = ax) {
                              int axx;
                              int j1 = (axx = sprzsaa.spr_u201D_[ax]) >> 24 & 0xFF;
                              int k1 = (axx >> 16 & 0xFF) / 10 * k2;
                              int l1 = (axx >> 8 & 0xFF) / 10 * k2;
                              int axxx = (axx & 0xFF) / 10 * k2;
                              int i6 = ax;
                              int k6 = (j1 << 24) + (k1 << 16) + (l1 << 8) + axxx;
                              ax++;
                              sprzsaa.spr_u201D_[i6] = k6;
                           }
                        } else {
                           k2 = -k2;

                           for (int j5 = ax = 0; j5 < sprzsaa.spr_u201D_.length; j5 = ax) {
                              int l2;
                              int i3 = (l2 = sprzsaa.spr_u201D_[ax]) >> 24 & 0xFF;
                              int j3 = 255 - (255 - (l2 >> 16 & 0xFF)) / 10 * k2;
                              int k3 = 255 - (255 - (l2 >> 8 & 0xFF)) / 10 * k2;
                              int l3 = 255 - (255 - (l2 & 0xFF)) / 10 * k2;
                              int j6 = ax;
                              int l6 = (i3 << 24) + (j3 << 16) + (k3 << 8) + l3;
                              ax++;
                              sprzsaa.spr_u201D_[j6] = l6;
                           }
                        }

                        spruzaa = new spruzaa(sprzsaa.spr_u2586__u25A2_/* $VF was: spr▆▢ */(), s);
                        spraeca.spr_u3020__u2153_/* $VF was: spr〠⅓ */(s, spruzaa);
                     }

                     a.spr_u2550__u322D__u20DF_/* $VF was: spr═㈭⃟ */(spruzaa);
                  }
               default:
                  asprybba2 = asprybba;
            }

            asprybba2[shapeelementfillsource.getValue()] = a;
            return a;
         case 5:
         default:
            return null;
         case 6:
            sprefa[] asprefa1 = new sprefa[ashape.length * 2 + 2];
            int j7 = 1;
            sprefa[] asprefa = asprefa1;
            int i = 0;

            int ax;
            for (int i4 = ax = ashape.length - 1; i4 >= 0; i4 = ax) {
               ShapeNode axx;
               if ((axx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ashape[ax], ShapeNode.class)) != null) {
                  int i7 = i;
                  sprvwq sprvwq = axx.spr_u322F__u20E0__u253E_/* $VF was: spr㈯⃠┾ */(activeslide);
                  i++;
                  asprefa[i7] = sprvwq;
               }

               int l5 = i++;
               FillFormat fillformat2 = ashape[ax].getFill();
               ax--;
               asprefa[l5] = fillformat2;
            }

            j7 = i;
            sprvwq sprvwqx = this.spr_u322F__u20E0__u253E_/* $VF was: spr㈯⃠┾ */(activeslide);
            i++;
            asprefa[j7] = sprvwqx;
            asprefa[i++] = sprefa;

            for (int j4 = ax = 0; j4 < asprefa.length; j4 = ++ax) {
               FillFormat fillformat;
               if (asprefa[ax] instanceof FillFormat
                  && (fillformat = (FillFormat)asprefa[ax]).getFillType() == FillFormatType.PICTURE
                  && fillformat.spr_u2026_.getFillType() != null
                  && fillformat.spr_u2026_.getFillType() == PictureFillType.STRETCH) {
                  graphicframe.setWidth(graphicframe.getWidth() + 1.0F);
                  break;
               }
            }

            i--;
            boolean flag = false;
            int k4 = i;

            while (true) {
               if (k4 <= 0) {
                  
                  break;
               }

               FillFormat fillformat1;
               if ((fillformat1 = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(asprefa[i], FillFormat.class)) == null && asprefa[i] instanceof sprvwq) {
                  fillformat1 = ((sprvwq)asprefa[i]).spr_u2031_;
               }

               if (fillformat1 != null) {
                  if (fillformat1.getFillType() == FillFormatType.GROUP) {
                     flag = true;
                     break;
                  }

                  if (fillformat1.getFillType() != FillFormatType.UN_DEFINED) {
                     
                     break;
                  }
               }

               k4 = --i;
            }

            sprybba[] asprybba1;
            if (flag) {
               if (this.spr_u00AC_.spr_u2023_.spr_u00AC_ != null) {
                  a = this.spr_u00AC_.spr_u2023_.spr_u2540__u2156_/* $VF was: spr╀⅖ */(sprdtz.spr_u203B__u2122_/* $VF was: spr※™ */(), spraeca);
                  asprybba1 = asprybba;
               } else {
                  a = null;
                  asprybba1 = asprybba;
               }
            } else {
               sprfcba sprfcba = new sprfcba(graphicframe, sprdtz.spr_u203B__u2122_/* $VF was: spr※™ */(), sprdrja, this.getParent(), spraeca);
               a = new sprybba(sprfcba, asprefa);
               a.spr_u00A7_ = sprdtz.spr_u00B6_;
               if (this.getShapeType() == ShapeType.CALLOUT_WEDGE_ROUND_RECTANGLE
                  && sprfcba.spr_u257F__u322D__u20DF_/* $VF was: spr╿㈭⃟ */() != null
                  && sprfcba.spr_u257F__u322D__u20DF_/* $VF was: spr╿㈭⃟ */().spr_u2528__u2519_/* $VF was: spr┨┙ */() > 0) {
                  float axx = sprfcba.spr_u257F__u322D__u20DF_/* $VF was: spr╿㈭⃟ */().spr_u258D__u2515_/* $VF was: spr▍┕ */()[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
                  float axxx = sprfcba.spr_u257F__u322D__u20DF_/* $VF was: spr╿㈭⃟ */().spr_u258D__u2515_/* $VF was: spr▍┕ */()[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
                  float axxxx = sprfcba.spr_u257F__u322D__u20DF_/* $VF was: spr╿㈭⃟ */().spr_u258D__u2515_/* $VF was: spr▍┕ */()[0].spr_u3181_();
                  float f3 = sprfcba.spr_u257F__u322D__u20DF_/* $VF was: spr╿㈭⃟ */().spr_u258D__u2515_/* $VF was: spr▍┕ */()[0].spr_u3181_();

                  int axxxxx;
                  for (int l4 = axxxxx = 0; l4 < sprfcba.spr_u257F__u322D__u20DF_/* $VF was: spr╿㈭⃟ */().spr_u2528__u2519_/* $VF was: spr┨┙ */(); l4 = ++axxxxx) {
                     if (axx > sprfcba.spr_u257F__u322D__u20DF_/* $VF was: spr╿㈭⃟ */().spr_u258D__u2515_/* $VF was: spr▍┕ */()[axxxxx].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) {
                        axx = sprfcba.spr_u257F__u322D__u20DF_/* $VF was: spr╿㈭⃟ */().spr_u258D__u2515_/* $VF was: spr▍┕ */()[axxxxx].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
                     }

                     if (axxx < sprfcba.spr_u257F__u322D__u20DF_/* $VF was: spr╿㈭⃟ */().spr_u258D__u2515_/* $VF was: spr▍┕ */()[axxxxx].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) {
                        axxx = sprfcba.spr_u257F__u322D__u20DF_/* $VF was: spr╿㈭⃟ */().spr_u258D__u2515_/* $VF was: spr▍┕ */()[axxxxx].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
                     }

                     if (axxxx > sprfcba.spr_u257F__u322D__u20DF_/* $VF was: spr╿㈭⃟ */().spr_u258D__u2515_/* $VF was: spr▍┕ */()[axxxxx].spr_u3181_()) {
                        axxxx = sprfcba.spr_u257F__u322D__u20DF_/* $VF was: spr╿㈭⃟ */().spr_u258D__u2515_/* $VF was: spr▍┕ */()[axxxxx].spr_u3181_();
                     }

                     if (f3 < sprfcba.spr_u257F__u322D__u20DF_/* $VF was: spr╿㈭⃟ */().spr_u258D__u2515_/* $VF was: spr▍┕ */()[axxxxx].spr_u3181_()) {
                        f3 = sprfcba.spr_u257F__u322D__u20DF_/* $VF was: spr╿㈭⃟ */().spr_u258D__u2515_/* $VF was: spr▍┕ */()[axxxxx].spr_u3181_();
                     }
                  }

                  sprgeja sprgeja = new sprgeja();
                  sprgeja.spr_u25A0__u253F_/* $VF was: spr■┿ */(axx);
                  sprgeja.spr_u2514__u253F_/* $VF was: spr└┿ */(axxxx);
                  sprgeja.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(axxx - axx);
                  sprgeja.spr_u2581__u2539_/* $VF was: spr▁┹ */(f3 - axxxx);
                  a.spr_u2507__u2527_/* $VF was: spr┇┧ */(sprgeja);
                  a.spr_u253A__u250A_/* $VF was: spr┺┊ */(new sprsuja((axx + axxx) / 2.0F, (axxxx + f3) / 2.0F));
               }

               asprybba1 = asprybba;
            }

            asprybba1[shapeelementfillsource.getValue()] = a;
            return a;
         case 7:
            return new sprybba(sprouaa.spr_u224C__u00B6_/* $VF was: spr≌¶ */());
      }
   }

   public void spr_u203C__u253F_/* $VF was: spr‼┿ */(sprdtz sprdtz, spraeca spraeca, sprepr sprepr, GraphicFrame graphicframe, Shape[] ashape, EffectDag effectdag) throws Exception {
      if (effectdag.getOuterShadowEffect().spr_u201D_ == effectdag.getOuterShadowEffect().spr_u2031_) {
         float a = (float)effectdag.getOuterShadowEffect().getDistance();
         float ax = (float)effectdag.getOuterShadowEffect().getBlurRadius();
         double d0;
         float f15;
         if (effectdag.getOuterShadowEffect().spr_u00A9_) {
            d0 = effectdag.getOuterShadowEffect().getDirection() * Math.PI / 180.0;
            f15 = a;
         } else {
            d0 = (effectdag.getOuterShadowEffect().getDirection() - this.getRotation()) * Math.PI / 180.0;
            f15 = a;
         }

         float f2 = f15 * (float)Math.cos(d0);
         float axx = a * (float)Math.sin(d0);
         float axxx = effectdag.getOuterShadowEffect().spr_u201D_;
         float axxxx = effectdag.getOuterShadowEffect().spr_u2031_;
         float axxxxx = graphicframe.getWidth() * (axxx / 100.0F);
         float axxxxxx = graphicframe.getHeight() * (axxxx / 100.0F);
         float axxxxxxx = graphicframe.getLeft() - graphicframe.getWidth() * (axxx / 100.0F - 1.0F) / 2.0F;
         float f9 = graphicframe.getTop() - graphicframe.getHeight() * (axxxx / 100.0F - 1.0F) / 2.0F;
         float f10 = axxxxxxx - ax / 2.0F;
         float axxxxxxxx = f9 - ax / 2.0F;
         sprneca[] axxxxxxxxx = sprepr.spr_u258D__u253E_/* $VF was: spr▍┾ */(this, axxxxxxx, f9, axxxxx, axxxxxx);
         if (effectdag.getOuterShadowEffect().getColorFormat().spr_u222F__u2026_/* $VF was: spr∯… */() == null) {
            effectdag.getOuterShadowEffect().getColorFormat().spr_u2554__u253A_/* $VF was: spr╔┺ */(this.getSlide());
         }

         sprmqja sprmqja = effectdag.getOuterShadowEffect().getColorFormat().spr_u2121__u2539_/* $VF was: spr℡┹ */();
         if (this.getFill().getFillType() == FillFormatType.SOLID) {
            sprmqja = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(
               (int)(
                  this.getFill().getSolidColor().spr_u2121__u2539_/* $VF was: spr℡┹ */().spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() * sprmqja.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() / 255.0F
               ),
               sprmqja
            );
         }

         if (ax < 3.0F
            || this.getFill().getFillType() == FillFormatType.NONE
            || this.getFill().getFillType() == FillFormatType.GROUP
               && this.spr_u00AC_.spr_u2023_ != null
               && this.spr_u00AC_.spr_u2023_.getFill() != null
               && this.spr_u00AC_.spr_u2023_.getFill().getFillType() == FillFormatType.NONE) {
            FillFormat fillformat1;
            FillFormat fillformat3 = fillformat1 = new FillFormat(this.getSlide());
            fillformat3.spr_u2589__u2539_/* $VF was: spr▉┹ */(this.getFill());
            if (fillformat3.getFillType() == FillFormatType.GRADIENT) {
               fillformat1.setFillType(FillFormatType.SOLID);
            }

            fillformat1.spr_u203C_ = effectdag.getOuterShadowEffect().getColorFormat();
            if (this.getFill().getFillType() == FillFormatType.SOLID && this.getFill().spr_u203C_.spr_u2121__u2539_/* $VF was: spr℡┹ */().spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() < 255) {
               int k = fillformat1.spr_u203C_.spr_u2121__u2539_/* $VF was: spr℡┹ */().spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */()
                  * this.getFill().spr_u203C_.spr_u2121__u2539_/* $VF was: spr℡┹ */().spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */()
                  / 255;
               fillformat1.spr_u203C_.spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(k, fillformat1.spr_u203C_.spr_u2121__u2539_/* $VF was: spr℡┹ */()));
            }

            sprdtz.spr_u2535__u00B6_/* $VF was: spr┵¶ */(f2, axx);
            this.spr_u00B6__u2540_/* $VF was: spr¶╀ */(sprdtz, spraeca, axxxxxxxxx, graphicframe, fillformat1, ashape);
            sprdtz.spr_u2535__u00B6_/* $VF was: spr┵¶ */(-f2, -axx);
            return;
         }

         if (axxxxxxxxx.length > 0 && !(sprdtz instanceof sprjwaa)) {
            int i = (int)(axxxxx + ax);
            int j = (int)(axxxxxx + ax);
            sprvkja axxxxxxxxxx;
            sprfrja axxxxxxxxxxx;
            (axxxxxxxxxxx = sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(axxxxxxxxxx = new sprvkja(i, j))).spr_u2535__u00B6_/* $VF was: spr┵¶ */(-f10, -axxxxxxxx);
            sprybba[] asprybba1 = new sprybba[spr_u2026_];
            boolean flag = true;
            sprybba[] asprybba = asprybba1;
            FillFormat axxxxxxxxxxxx;
            FillFormat fillformat2 = axxxxxxxxxxxx = new FillFormat(this);
            fillformat2.spr_u2589__u2539_/* $VF was: spr▉┹ */(this.getFill());
            spricja spricja;
            sprfrja sprfrjax;
            if (fillformat2.getFillType() == FillFormatType.GRADIENT
               && axxxxxxxxxxxx.spr_u2031_ != null
               && axxxxxxxxxxxx.spr_u2031_.getGradientStops().getCount() > 0
               && axxxxxxxxxxxx.spr_u2031_.getGradientStops().get(0).getColor().getColor().getAlpha() != 255) {
               sprmqja sprmqjax = effectdag.getOuterShadowEffect().getColorFormat().spr_u2121__u2539_/* $VF was: spr℡┹ */();
               Iterator axxxxxxxxxxxxx;
               Iterator iterator1 = axxxxxxxxxxxxx = axxxxxxxxxxxx.getGradient().getGradientStops().iterator();

               while (iterator1.hasNext()) {
                  GradientStop axxxxxxxxxxxxxx = (GradientStop)axxxxxxxxxxxxx.next();
                  iterator1 = axxxxxxxxxxxxx;
                  float axxxxxxxxxxxxxxx = axxxxxxxxxxxxxx.getColor().getColor().getAlpha() / 255;
                  float f13 = sprmqjax.spr_u2026__u00A9_/* $VF was: spr…© */() / 255;
                  float axxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxx * f13;
                  axxxxxxxxxxxxxx.getColor()
                     .spr_u25A9__u00A7_/* $VF was: spr▩§ */(
                        sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(
                           (int)axxxxxxxxxxxxxxxx * 255,
                           sprmqjax.spr_u2557__uFE3C_/* $VF was: spr╗︼ */(),
                           sprmqjax.spr_u2584__u2020_/* $VF was: spr▄† */(),
                           sprmqjax.spr_u2512__u00AC_/* $VF was: spr┒¬ */()
                        )
                     );
               }

               spricja = this.spr_u2021__u253F_/* $VF was: spr‡┿ */(
                     sprdtz, graphicframe, axxxxxxxxx[0].spr_u201D_, asprybba, axxxxxxxxx[0].spr_u2031_, axxxxxxxxx[0].spr_u201C_, axxxxxxxxxxxx, ashape, spraeca
                  )
                  .spr_u2122__u322D__u20DF_/* $VF was: spr™㈭⃟ */();
               sprfrjax = axxxxxxxxxxx;
            } else {
               spricja = new sprpgja(sprmqja);
               sprfrjax = axxxxxxxxxxx;
            }

            sprfrjax.spr_u2546__u00B6_/* $VF was: spr╆¶ */(spricja, axxxxxxxxx[0].spr_u201D_);
            axxxxxxxxxx = new spryar((int)ax).spr_u25A0__u2539_/* $VF was: spr■┹ */(axxxxxxxxxx);
            sprdtz.spr_u2541__u25A0_/* $VF was: spr╁■ */(axxxxxxxxxx, (int)(axxxxxxx - ax * 0.4F + f2), (int)(f9 - ax * 0.4F + axx));
         }
      }
   }

   @Override
   public com.spire.presentation.packages.sprhcr spr_u252C__u253F_() {
      com.spire.presentation.Shape[] recoveredValue0 = ((com.spire.presentation.ShapeNode)(this)).spr_u2510__u253F_();
      com.spire.presentation.Shape[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprhcr recoveredValue3 = new com.spire.presentation.packages.sprhcr();
      com.spire.presentation.packages.sprhcr recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprodr recoveredValue5 = com.spire.presentation.packages.sprodr.spr_u2018_;
      com.spire.presentation.packages.sprodr recoveredValue6 = recoveredValue5;
      int recoveredValue7 = 0;
      com.spire.presentation.packages.sprodr recoveredValue8 = (com.spire.presentation.packages.sprodr)(recoveredValue6);
      int recoveredValue9 = (int)(recoveredValue7);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         int recoveredValue12 = recoveredValue1.length;
         if (recoveredValue10 >= recoveredValue12) {
            com.spire.presentation.ActiveSlide recoveredValue13 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
            com.spire.presentation.packages.sprucr recoveredValue14 = ((com.spire.presentation.ShapeNode)(this)).spr_u2517__u253F_((com.spire.presentation.ActiveSlide)(recoveredValue13));
            com.spire.presentation.packages.sprucr recoveredValue15 = recoveredValue14;
            if (recoveredValue14 == null) {
               com.spire.presentation.drawing.EffectDag recoveredValue16 = ((com.spire.presentation.Shape)(this)).spr_u203C_;
               com.spire.presentation.ActiveSlide recoveredValue17 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
               ((com.spire.presentation.packages.sprhcr)(recoveredValue4)).spr_u2023__u253A_((com.spire.presentation.drawing.EffectDag)(recoveredValue16), (com.spire.presentation.ActiveSlide)(recoveredValue17), (com.spire.presentation.packages.sprodr)(recoveredValue8));
               return (com.spire.presentation.packages.sprhcr)(recoveredValue4);
            } else {
               com.spire.presentation.packages.sprodr recoveredValue18 = ((com.spire.presentation.packages.sprucr)(recoveredValue15)).spr_u2031_;
               com.spire.presentation.packages.sprodr recoveredValue19 = recoveredValue18;
               com.spire.presentation.drawing.EffectDag recoveredValue20 = ((com.spire.presentation.packages.sprucr)(recoveredValue15)).spr_u201D_;
               com.spire.presentation.ActiveSlide recoveredValue21 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
               ((com.spire.presentation.packages.sprhcr)(recoveredValue4)).spr_u2023__u253A_((com.spire.presentation.drawing.EffectDag)(recoveredValue20), (com.spire.presentation.ActiveSlide)(recoveredValue21), (com.spire.presentation.packages.sprodr)(recoveredValue19));
               com.spire.presentation.drawing.EffectDag recoveredValue22 = ((com.spire.presentation.Shape)(this)).spr_u203C_;
               com.spire.presentation.ActiveSlide recoveredValue23 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
               ((com.spire.presentation.packages.sprhcr)(recoveredValue4)).spr_u2023__u253A_((com.spire.presentation.drawing.EffectDag)(recoveredValue22), (com.spire.presentation.ActiveSlide)(recoveredValue23), (com.spire.presentation.packages.sprodr)(recoveredValue19));
               return (com.spire.presentation.packages.sprhcr)(recoveredValue4);
            }
         } else {
            com.spire.presentation.Shape recoveredValue24 = recoveredValue1[recoveredValue9];
            java.lang.Class recoveredValue25 = com.spire.presentation.ShapeNode.class;
            java.lang.Object recoveredValue26 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue24), (java.lang.Class)(recoveredValue25));
            com.spire.presentation.ShapeNode recoveredValue27 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue26));
            com.spire.presentation.ShapeNode recoveredValue28 = recoveredValue27;
            if (recoveredValue27 == null) {
               com.spire.presentation.Shape recoveredValue29 = recoveredValue1[recoveredValue9];
               com.spire.presentation.drawing.EffectDag recoveredValue30 = ((com.spire.presentation.Shape)(recoveredValue29)).spr_u203C_;
               int recoveredValue31 = recoveredValue9 + (1);
               com.spire.presentation.ActiveSlide recoveredValue32 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
               ((com.spire.presentation.packages.sprhcr)(recoveredValue4)).spr_u2023__u253A_((com.spire.presentation.drawing.EffectDag)(recoveredValue30), (com.spire.presentation.ActiveSlide)(recoveredValue32), (com.spire.presentation.packages.sprodr)(recoveredValue8));
               com.spire.presentation.packages.sprodr recoveredValue33 = (com.spire.presentation.packages.sprodr)(recoveredValue8);
               int recoveredValue34 = (int)(recoveredValue31);
               int recoveredValue35 = (int)(recoveredValue31);
               recoveredValue8 = recoveredValue33;
               recoveredValue9 = recoveredValue34;
               recoveredValue10 = recoveredValue35;
               continue looprecoveredValue11;
            } else {
               com.spire.presentation.ActiveSlide recoveredValue36 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
               com.spire.presentation.packages.sprucr recoveredValue37 = ((com.spire.presentation.ShapeNode)(recoveredValue28)).spr_u2517__u253F_((com.spire.presentation.ActiveSlide)(recoveredValue36));
               com.spire.presentation.packages.sprucr recoveredValue38 = recoveredValue37;
               if (recoveredValue37 == null) {
                  com.spire.presentation.Shape recoveredValue39 = recoveredValue1[recoveredValue9];
                  com.spire.presentation.drawing.EffectDag recoveredValue40 = ((com.spire.presentation.Shape)(recoveredValue39)).spr_u203C_;
                  int recoveredValue41 = recoveredValue9 + (1);
                  com.spire.presentation.ActiveSlide recoveredValue42 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
                  ((com.spire.presentation.packages.sprhcr)(recoveredValue4)).spr_u2023__u253A_((com.spire.presentation.drawing.EffectDag)(recoveredValue40), (com.spire.presentation.ActiveSlide)(recoveredValue42), (com.spire.presentation.packages.sprodr)(recoveredValue8));
                  com.spire.presentation.packages.sprodr recoveredValue43 = (com.spire.presentation.packages.sprodr)(recoveredValue8);
                  int recoveredValue44 = (int)(recoveredValue41);
                  int recoveredValue45 = (int)(recoveredValue41);
                  recoveredValue8 = recoveredValue43;
                  recoveredValue9 = recoveredValue44;
                  recoveredValue10 = recoveredValue45;
                  continue looprecoveredValue11;
               } else {
                  com.spire.presentation.packages.sprodr recoveredValue46 = ((com.spire.presentation.packages.sprucr)(recoveredValue38)).spr_u2031_;
                  com.spire.presentation.packages.sprodr recoveredValue47 = recoveredValue46;
                  com.spire.presentation.drawing.EffectDag recoveredValue48 = ((com.spire.presentation.packages.sprucr)(recoveredValue38)).spr_u201D_;
                  com.spire.presentation.ActiveSlide recoveredValue49 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
                  ((com.spire.presentation.packages.sprhcr)(recoveredValue4)).spr_u2023__u253A_((com.spire.presentation.drawing.EffectDag)(recoveredValue48), (com.spire.presentation.ActiveSlide)(recoveredValue49), (com.spire.presentation.packages.sprodr)(recoveredValue47));
                  com.spire.presentation.Shape recoveredValue50 = recoveredValue1[recoveredValue9];
                  com.spire.presentation.drawing.EffectDag recoveredValue51 = ((com.spire.presentation.Shape)(recoveredValue50)).spr_u203C_;
                  int recoveredValue52 = recoveredValue9 + (1);
                  com.spire.presentation.ActiveSlide recoveredValue53 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
                  ((com.spire.presentation.packages.sprhcr)(recoveredValue4)).spr_u2023__u253A_((com.spire.presentation.drawing.EffectDag)(recoveredValue51), (com.spire.presentation.ActiveSlide)(recoveredValue53), (com.spire.presentation.packages.sprodr)(recoveredValue47));
                  com.spire.presentation.packages.sprodr recoveredValue54 = (com.spire.presentation.packages.sprodr)(recoveredValue47);
                  int recoveredValue55 = (int)(recoveredValue52);
                  int recoveredValue56 = (int)(recoveredValue52);
                  recoveredValue8 = recoveredValue54;
                  recoveredValue9 = recoveredValue55;
                  recoveredValue10 = recoveredValue56;
                  continue looprecoveredValue11;
               }
            }
         }
      }
   }

   public void spr_u00B6__u2540_/* $VF was: spr¶╀ */(sprdtz sprdtz, spraeca spraeca, sprneca[] asprneca, GraphicFrame graphicframe, sprefa sprefa, Shape[] ashape) throws Exception {
      sprybba[] asprybba1 = new sprybba[spr_u2026_];
      boolean flag = true;
      sprybba[] asprybba = asprybba1;

      int a;
      for (int i1 = a = 0; i1 < asprneca.length; i1 = ++a) {
         if (asprneca[a].spr_u201D_.spr_u2528__u2519_/* $VF was: spr┨┙ */() >= 1) {
            if (this.spr_u2031_ != null && this.spr_u2031_.spr_u2584__u253D_/* $VF was: spr▄┽ */() == ShapeType.CALLOUT_WEDGE_ELLIPSE) {
               ArrayList arraylist = new ArrayList();
               ArrayList arraylist1 = new ArrayList();
               sprsuja[] asprsuja = asprneca[a].spr_u201D_.spr_u258A__u2515_/* $VF was: spr▊┕ */().spr_u2593__u00A7_/* $VF was: spr▓§ */();
               int j = asprsuja.length;

               int ax;
               for (int j1 = ax = 0; j1 < j; j1 = ax) {
                  sprsuja sprsuja = asprsuja[ax];
                  arraylist.add(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
                  ax++;
                  arraylist1.add(sprsuja.spr_u3181_());
               }

               Collections.sort(arraylist);
               Collections.sort(arraylist1);
               int l = arraylist.size() - 1;
               j = arraylist1.size() - 1;
               float f1 = (Float)arraylist.get(l) - (Float)arraylist.get(0);
               float f2 = (Float)arraylist1.get(j) - (Float)arraylist1.get(0);
               if (graphicframe != null) {
                  graphicframe.spr_u2031_ = (Float)arraylist.get(0);
                  graphicframe.spr_u201D_ = (Float)arraylist1.get(0);
                  graphicframe.spr_u2020_ = f2;
                  graphicframe.spr_u2026_ = f1;
               }
            }

            if (asprneca[a].spr_u2031_ != ShapeElementFillSource.NO_FILL) {
               if (this.spr_u2018_.getShapeThreeD().getContourWidth() > 0.0) {
                  if (this instanceof sprenr && ((sprenr)this).spr_u2023__u2540_/* $VF was: spr‣╀ */()) {
                     sprdtz.spr_u232C__u25A1_/* $VF was: spr⌬□ */(
                        asprneca[a].spr_u201D_,
                        null,
                        this.spr_u2021__u253F_/* $VF was: spr‡┿ */(
                           sprdtz, graphicframe, asprneca[a].spr_u201D_, asprybba, asprneca[a].spr_u2031_, asprneca[a].spr_u201C_, sprefa, ashape, spraeca
                        )
                     );
                  } else {
                     float f = (float)this.spr_u2018_.getShapeThreeD().getContourWidth();
                     new sprgeja(graphicframe.getLeft(), graphicframe.getTop(), graphicframe.getWidth(), graphicframe.getHeight());
                     sprmgba ax = new sprmgba(sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */(), f / 8.0F);
                     if (this.spr_u2018_.getShapeThreeD().getContourColor().getColorType() != ColorType.NONE) {
                        ax = new sprmgba(this.spr_u2018_.getShapeThreeD().getContourColor().spr_u2121__u2539_/* $VF was: spr℡┹ */(), f / 8.0F);
                     }

                     sprdtz.spr_u232C__u25A1_/* $VF was: spr⌬□ */(
                        asprneca[a].spr_u201D_,
                        ax,
                        this.spr_u2021__u253F_/* $VF was: spr‡┿ */(
                           sprdtz, graphicframe, asprneca[a].spr_u201D_, asprybba, asprneca[a].spr_u2031_, asprneca[a].spr_u201C_, sprefa, ashape, spraeca
                        )
                     );
                  }
               } else if (!asprneca[a].spr_u2545__u25A9_/* $VF was: spr╅▩ */().getParent().spr_u222F__u2026_/* $VF was: spr∯… */().spr_u21A1_) {
                  sprdtz.spr_u232C__u25A1_/* $VF was: spr⌬□ */(
                     asprneca[a].spr_u201D_,
                     null,
                     this.spr_u2021__u253F_/* $VF was: spr‡┿ */(
                        sprdtz, graphicframe, asprneca[a].spr_u201D_, asprybba, asprneca[a].spr_u2031_, asprneca[a].spr_u201C_, sprefa, ashape, spraeca
                     )
                  );
               } else if (!(asprneca[a].spr_u2545__u25A9_/* $VF was: spr╅▩ */() instanceof sprhjca) && !(asprneca[a].spr_u2545__u25A9_/* $VF was: spr╅▩ */() instanceof sprzwba)) {
                  sprdtz.spr_u232C__u25A1_/* $VF was: spr⌬□ */(
                     asprneca[a].spr_u201D_,
                     null,
                     this.spr_u2021__u253F_/* $VF was: spr‡┿ */(
                        sprdtz, graphicframe, asprneca[a].spr_u201D_, asprybba, asprneca[a].spr_u2031_, asprneca[a].spr_u201C_, sprefa, ashape, spraeca
                     )
                  );
               }
            }
         }
      }
   }

   private sprmqja spr_u2593__u253F_(sprmqja c, ShapeElementFillSource fillSource) {
      switch (sprpwba.spr_u2031_[fillSource.ordinal()]) {
         case 1:

            return sprmqja.spr_u2579__u2527_(c.spr_u2589__u233C__uFEFF__u2014_(), c.spr_u201D__u233E__uFEFF__u2014_() * 6 / 10, c.spr_u2156__u233C__uFEFF__u2014_() * 6 / 10, c.spr_u2018__u233E__uFEFF__u2014_() * 6 / 10);
         case 2:
            return sprmqja.spr_u2579__u2527_(c.spr_u2589__u233C__uFEFF__u2014_(), c.spr_u201D__u233E__uFEFF__u2014_() * 8 / 10, c.spr_u2156__u233C__uFEFF__u2014_() * 8 / 10, c.spr_u2018__u233E__uFEFF__u2014_() * 8 / 10);
         case 3:
            return sprmqja.spr_u2579__u2527_(c.spr_u2589__u233C__uFEFF__u2014_(), 255 - (255 - c.spr_u201D__u233E__uFEFF__u2014_()) * 6 / 10, 255 - (255 - c.spr_u2156__u233C__uFEFF__u2014_()) * 6 / 10, 255 - (255 - c.spr_u2018__u233E__uFEFF__u2014_()) * 6 / 10);
         case 4:
            return sprmqja.spr_u2579__u2527_(c.spr_u2589__u233C__uFEFF__u2014_(), 255 - (255 - c.spr_u201D__u233E__uFEFF__u2014_()) * 8 / 10, 255 - (255 - c.spr_u2156__u233C__uFEFF__u2014_()) * 8 / 10, 255 - (255 - c.spr_u2018__u233E__uFEFF__u2014_()) * 8 / 10);
         default:
            return c;
      }
   }

   private boolean spr_u3020__u253E_() {
      if (this.getEffectDag().getGlowEffect() != null) {
         return false;
      } else {
         return this.getEffectDag().getGlowEffect() != null && this.getEffectDag().getSoftEdgeEffect() != null && this.getFill().getFillType() != FillFormatType.NONE && this.getFill().getFillType() != FillFormatType.PICTURE && this.getFill().getFillType() != FillFormatType.PATTERN;
      }
   }

   private void spr_u257D__u253F_(com.spire.presentation.packages.sprdtz arg0, com.spire.presentation.packages.spraeca arg1, com.spire.presentation.packages.sprneca[] arg2, com.spire.presentation.drawing.GraphicFrame arg3, com.spire.presentation.Shape[] arg4) throws java.lang.Exception {
      com.spire.presentation.drawing.EffectDag recoveredValue0 = ((com.spire.presentation.ShapeNode)(this)).getEffectDag();
      com.spire.presentation.drawing.SoftEdgeEffect recoveredValue1 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue0)).getSoftEdgeEffect();
      double recoveredValue2 = ((com.spire.presentation.drawing.SoftEdgeEffect)(recoveredValue1)).getRadius();
      int recoveredValue3 = (recoveredValue2 > 0.0D ? 1 : recoveredValue2 == 0.0D ? 0 : -1);
      if (recoveredValue3 != 0) {
         com.spire.presentation.drawing.EffectDag recoveredValue4 = ((com.spire.presentation.ShapeNode)(this)).getEffectDag();
         com.spire.presentation.drawing.SoftEdgeEffect recoveredValue5 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue4)).getSoftEdgeEffect();
         double recoveredValue6 = ((com.spire.presentation.drawing.SoftEdgeEffect)(recoveredValue5)).getRadius();
         int recoveredValue7 = (recoveredValue6 > 0.0D ? 1 : recoveredValue6 == 0.0D ? 0 : -1);
         if (recoveredValue7 != 0) {
            this.spr_u00AE__u253F_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(arg2), (com.spire.presentation.drawing.GraphicFrame)(arg3), (com.spire.presentation.Shape[])(arg4));
            return;
         } else {
            com.spire.presentation.drawing.FillFormat recoveredValue8 = ((com.spire.presentation.ShapeNode)(this)).getFill();
            com.spire.presentation.drawing.FillFormatType recoveredValue9 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue8)).getFillType();
            com.spire.presentation.drawing.FillFormatType recoveredValue10 = com.spire.presentation.drawing.FillFormatType.GRADIENT;
            if (((java.lang.Object)(recoveredValue9)) != ((java.lang.Object)(recoveredValue10))) {
               this.spr_u00AE__u253F_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(arg2), (com.spire.presentation.drawing.GraphicFrame)(arg3), (com.spire.presentation.Shape[])(arg4));
               return;
            } else {
               com.spire.presentation.drawing.FillFormat recoveredValue11 = ((com.spire.presentation.ShapeNode)(this)).getFill();
               com.spire.presentation.drawing.GradientFillFormat recoveredValue12 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue11)).getGradient();
               com.spire.presentation.collections.GradientStopCollection recoveredValue13 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue12)).getGradientStops();
               int recoveredValue14 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue13)).getCount();
               com.spire.presentation.packages.sprmqja[] recoveredValue15 = new com.spire.presentation.packages.sprmqja[recoveredValue14];
               com.spire.presentation.packages.sprmqja[] recoveredValue16 = recoveredValue15;
               int recoveredValue17 = 0;
               int recoveredValue18 = 0;
               int recoveredValue19 = (int)(recoveredValue17);
               int recoveredValue20 = (int)(recoveredValue18);
               int recoveredValue21 = (int)(0);
               looprecoveredValue22: while (true) {
                  com.spire.presentation.drawing.FillFormat recoveredValue23 = ((com.spire.presentation.ShapeNode)(this)).getFill();
                  com.spire.presentation.drawing.GradientFillFormat recoveredValue24 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue23)).getGradient();
                  com.spire.presentation.collections.GradientStopCollection recoveredValue25 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue24)).getGradientStops();
                  int recoveredValue26 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue25)).getCount();
                  if (recoveredValue21 >= recoveredValue26) {
                     com.spire.presentation.drawing.FillFormat recoveredValue27 = ((com.spire.presentation.ShapeNode)(this)).getFill();
                     ((com.spire.presentation.ShapeNode)(this)).spr_u00B6__u2540_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(arg2), (com.spire.presentation.drawing.GraphicFrame)(arg3), (com.spire.presentation.packages.sprefa)(recoveredValue27), (com.spire.presentation.Shape[])(arg4));
                     int recoveredValue28 = 0;
                     int recoveredValue29 = 0;
                     int recoveredValue30 = (int)(recoveredValue28);
                     int recoveredValue31 = (int)(recoveredValue29);
                     int recoveredValue32 = (int)(0);
                     looprecoveredValue33: while (true) {
                        com.spire.presentation.drawing.FillFormat recoveredValue34 = ((com.spire.presentation.ShapeNode)(this)).getFill();
                        com.spire.presentation.drawing.GradientFillFormat recoveredValue35 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue34)).getGradient();
                        com.spire.presentation.collections.GradientStopCollection recoveredValue36 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue35)).getGradientStops();
                        int recoveredValue37 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue36)).getCount();
                        if (recoveredValue32 >= recoveredValue37) {
                           return;
                        } else {
                           com.spire.presentation.drawing.FillFormat recoveredValue38 = ((com.spire.presentation.ShapeNode)(this)).getFill();
                           com.spire.presentation.drawing.GradientFillFormat recoveredValue39 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue38)).getGradient();
                           com.spire.presentation.collections.GradientStopCollection recoveredValue40 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue39)).getGradientStops();
                           com.spire.presentation.drawing.GradientStop recoveredValue41 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue40)).get((int)(recoveredValue31));
                           com.spire.presentation.drawing.GradientStop recoveredValue42 = recoveredValue41;
                           com.spire.presentation.drawing.ColorFormat recoveredValue43 = ((com.spire.presentation.drawing.GradientStop)(recoveredValue41)).getColor();
                           com.spire.presentation.packages.sprmqja recoveredValue44 = recoveredValue16[recoveredValue30];
                           ((com.spire.presentation.drawing.ColorFormat)(recoveredValue43)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue44));
                           int recoveredValue45 = recoveredValue31 + (1);
                           int recoveredValue46 = recoveredValue30 + (1);
                           int recoveredValue47 = (int)(recoveredValue46);
                           int recoveredValue48 = (int)(recoveredValue45);
                           int recoveredValue49 = (int)(recoveredValue45);
                           recoveredValue30 = recoveredValue47;
                           recoveredValue31 = recoveredValue48;
                           recoveredValue32 = recoveredValue49;
                           continue looprecoveredValue33;
                        }
                     }
                  } else {
                     com.spire.presentation.drawing.FillFormat recoveredValue50 = ((com.spire.presentation.ShapeNode)(this)).getFill();
                     com.spire.presentation.drawing.GradientFillFormat recoveredValue51 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue50)).getGradient();
                     com.spire.presentation.collections.GradientStopCollection recoveredValue52 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue51)).getGradientStops();
                     com.spire.presentation.drawing.GradientStop recoveredValue53 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue52)).get((int)(recoveredValue20));
                     com.spire.presentation.drawing.GradientStop recoveredValue54 = recoveredValue53;
                     com.spire.presentation.drawing.ColorFormat recoveredValue55 = ((com.spire.presentation.drawing.GradientStop)(recoveredValue53)).getColor();
                     com.spire.presentation.packages.sprmqja recoveredValue56 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue55)).spr_u2121__u2539_();
                     com.spire.presentation.packages.sprmqja recoveredValue57 = recoveredValue56;
                     com.spire.presentation.drawing.ColorFormat recoveredValue58 = ((com.spire.presentation.drawing.GradientStop)(recoveredValue54)).getColor();
                     com.spire.presentation.packages.sprmqja recoveredValue59 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue58)).spr_u2121__u2539_();
                     int recoveredValue60 = recoveredValue19 + (1);
                     ((java.lang.Object[])(recoveredValue16))[recoveredValue19] = recoveredValue59;
                     byte recoveredValue61 = ((com.spire.presentation.packages.sprmqja)(recoveredValue56)).spr_u2026__u00A9_();
                     float recoveredValue62 = (float)(recoveredValue61);
                     byte recoveredValue63 = ((com.spire.presentation.packages.sprmqja)(recoveredValue57)).spr_u2026__u00A9_();
                     float recoveredValue64 = (float)(recoveredValue63);
                     byte recoveredValue65 = ((com.spire.presentation.packages.sprmqja)(recoveredValue57)).spr_u2026__u00A9_();
                     float recoveredValue66 = (float)(recoveredValue65);
                     float recoveredValue67 = (recoveredValue66 / 255.0F);
                     float recoveredValue68 = (1.0F - recoveredValue67);
                     float recoveredValue69 = (recoveredValue64 * recoveredValue68);
                     float recoveredValue70 = (recoveredValue62 - recoveredValue69);
                     int recoveredValue71 = (int)(recoveredValue70);
                     int recoveredValue72 = recoveredValue71;
                     com.spire.presentation.drawing.ColorFormat recoveredValue73 = ((com.spire.presentation.drawing.GradientStop)(recoveredValue53)).getColor();
                     byte recoveredValue74 = ((com.spire.presentation.packages.sprmqja)(recoveredValue57)).spr_u2557__uFE3C_();
                     byte recoveredValue75 = ((com.spire.presentation.packages.sprmqja)(recoveredValue57)).spr_u2584__u2020_();
                     int recoveredValue76 = recoveredValue20 + (1);
                     byte recoveredValue77 = ((com.spire.presentation.packages.sprmqja)(recoveredValue57)).spr_u2512__u00AC_();
                     com.spire.presentation.packages.sprmqja recoveredValue78 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue72), (int)(recoveredValue74), (int)(recoveredValue75), (int)(recoveredValue77));
                     ((com.spire.presentation.drawing.ColorFormat)(recoveredValue73)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue78));
                     int recoveredValue79 = (int)(recoveredValue60);
                     int recoveredValue80 = (int)(recoveredValue76);
                     int recoveredValue81 = (int)(recoveredValue76);
                     recoveredValue19 = recoveredValue79;
                     recoveredValue20 = recoveredValue80;
                     recoveredValue21 = recoveredValue81;
                     continue looprecoveredValue22;
                  }
               }
            }
         }
      } else {
         com.spire.presentation.drawing.FillFormat recoveredValue82 = ((com.spire.presentation.ShapeNode)(this)).getFill();
         com.spire.presentation.drawing.FillFormatType recoveredValue83 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue82)).getFillType();
         com.spire.presentation.drawing.FillFormatType recoveredValue84 = com.spire.presentation.drawing.FillFormatType.SOLID;
         if (((java.lang.Object)(recoveredValue83)) == ((java.lang.Object)(recoveredValue84))) {
            com.spire.presentation.drawing.FillFormat recoveredValue85 = ((com.spire.presentation.ShapeNode)(this)).getFill();
            com.spire.presentation.drawing.ColorFormat recoveredValue86 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue85)).getSolidColor();
            com.spire.presentation.packages.sprmqja recoveredValue87 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue86)).spr_u2121__u2539_();
            com.spire.presentation.packages.sprmqja recoveredValue88 = recoveredValue87;
            byte recoveredValue89 = ((com.spire.presentation.packages.sprmqja)(recoveredValue87)).spr_u2026__u00A9_();
            float recoveredValue90 = (float)(recoveredValue89);
            byte recoveredValue91 = ((com.spire.presentation.packages.sprmqja)(recoveredValue88)).spr_u2026__u00A9_();
            float recoveredValue92 = (float)(recoveredValue91);
            byte recoveredValue93 = ((com.spire.presentation.packages.sprmqja)(recoveredValue88)).spr_u2026__u00A9_();
            float recoveredValue94 = (float)(recoveredValue93);
            float recoveredValue95 = (recoveredValue94 / 255.0F);
            float recoveredValue96 = (1.0F - recoveredValue95);
            float recoveredValue97 = (recoveredValue92 * recoveredValue96);
            float recoveredValue98 = (recoveredValue90 - recoveredValue97);
            int recoveredValue99 = (int)(recoveredValue98);
            int recoveredValue100 = recoveredValue99;
            com.spire.presentation.drawing.FillFormat recoveredValue101 = ((com.spire.presentation.ShapeNode)(this)).getFill();
            com.spire.presentation.drawing.ColorFormat recoveredValue102 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue101)).getSolidColor();
            byte recoveredValue103 = ((com.spire.presentation.packages.sprmqja)(recoveredValue88)).spr_u2557__uFE3C_();
            byte recoveredValue104 = ((com.spire.presentation.packages.sprmqja)(recoveredValue88)).spr_u2584__u2020_();
            byte recoveredValue105 = ((com.spire.presentation.packages.sprmqja)(recoveredValue88)).spr_u2512__u00AC_();
            com.spire.presentation.packages.sprmqja recoveredValue106 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue100), (int)(recoveredValue103), (int)(recoveredValue104), (int)(recoveredValue105));
            ((com.spire.presentation.drawing.ColorFormat)(recoveredValue102)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue106));
            com.spire.presentation.drawing.FillFormat recoveredValue107 = ((com.spire.presentation.ShapeNode)(this)).getFill();
            ((com.spire.presentation.ShapeNode)(this)).spr_u00B6__u2540_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(arg2), (com.spire.presentation.drawing.GraphicFrame)(arg3), (com.spire.presentation.packages.sprefa)(recoveredValue107), (com.spire.presentation.Shape[])(arg4));
            com.spire.presentation.drawing.FillFormat recoveredValue108 = ((com.spire.presentation.ShapeNode)(this)).getFill();
            com.spire.presentation.drawing.ColorFormat recoveredValue109 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue108)).getSolidColor();
            ((com.spire.presentation.drawing.ColorFormat)(recoveredValue109)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue88));
            return;
         } else {
            com.spire.presentation.drawing.FillFormat recoveredValue110 = ((com.spire.presentation.ShapeNode)(this)).getFill();
            com.spire.presentation.drawing.FillFormatType recoveredValue111 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue110)).getFillType();
            com.spire.presentation.drawing.FillFormatType recoveredValue112 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
            if (((java.lang.Object)(recoveredValue111)) != ((java.lang.Object)(recoveredValue112))) {
               com.spire.presentation.drawing.EffectDag recoveredValue113 = ((com.spire.presentation.ShapeNode)(this)).getEffectDag();
               com.spire.presentation.drawing.SoftEdgeEffect recoveredValue114 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue113)).getSoftEdgeEffect();
               double recoveredValue115 = ((com.spire.presentation.drawing.SoftEdgeEffect)(recoveredValue114)).getRadius();
               int recoveredValue116 = (recoveredValue115 > 0.0D ? 1 : recoveredValue115 == 0.0D ? 0 : -1);
               if (recoveredValue116 != 0) {
                  this.spr_u00AE__u253F_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(arg2), (com.spire.presentation.drawing.GraphicFrame)(arg3), (com.spire.presentation.Shape[])(arg4));
                  return;
               } else {
                  com.spire.presentation.drawing.FillFormat recoveredValue117 = ((com.spire.presentation.ShapeNode)(this)).getFill();
                  com.spire.presentation.drawing.FillFormatType recoveredValue118 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue117)).getFillType();
                  com.spire.presentation.drawing.FillFormatType recoveredValue119 = com.spire.presentation.drawing.FillFormatType.GRADIENT;
                  if (((java.lang.Object)(recoveredValue118)) != ((java.lang.Object)(recoveredValue119))) {
                     this.spr_u00AE__u253F_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(arg2), (com.spire.presentation.drawing.GraphicFrame)(arg3), (com.spire.presentation.Shape[])(arg4));
                     return;
                  } else {
                     com.spire.presentation.drawing.FillFormat recoveredValue120 = ((com.spire.presentation.ShapeNode)(this)).getFill();
                     com.spire.presentation.drawing.GradientFillFormat recoveredValue121 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue120)).getGradient();
                     com.spire.presentation.collections.GradientStopCollection recoveredValue122 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue121)).getGradientStops();
                     int recoveredValue123 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue122)).getCount();
                     com.spire.presentation.packages.sprmqja[] recoveredValue124 = new com.spire.presentation.packages.sprmqja[recoveredValue123];
                     com.spire.presentation.packages.sprmqja[] recoveredValue125 = recoveredValue124;
                     int recoveredValue126 = 0;
                     int recoveredValue127 = 0;
                     int recoveredValue128 = (int)(recoveredValue126);
                     int recoveredValue129 = (int)(recoveredValue127);
                     int recoveredValue130 = (int)(0);
                     looprecoveredValue131: while (true) {
                        com.spire.presentation.drawing.FillFormat recoveredValue132 = ((com.spire.presentation.ShapeNode)(this)).getFill();
                        com.spire.presentation.drawing.GradientFillFormat recoveredValue133 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue132)).getGradient();
                        com.spire.presentation.collections.GradientStopCollection recoveredValue134 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue133)).getGradientStops();
                        int recoveredValue135 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue134)).getCount();
                        if (recoveredValue130 >= recoveredValue135) {
                           com.spire.presentation.drawing.FillFormat recoveredValue136 = ((com.spire.presentation.ShapeNode)(this)).getFill();
                           ((com.spire.presentation.ShapeNode)(this)).spr_u00B6__u2540_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(arg2), (com.spire.presentation.drawing.GraphicFrame)(arg3), (com.spire.presentation.packages.sprefa)(recoveredValue136), (com.spire.presentation.Shape[])(arg4));
                           int recoveredValue137 = 0;
                           int recoveredValue138 = 0;
                           int recoveredValue139 = (int)(recoveredValue137);
                           int recoveredValue140 = (int)(recoveredValue138);
                           int recoveredValue141 = (int)(0);
                           looprecoveredValue142: while (true) {
                              com.spire.presentation.drawing.FillFormat recoveredValue143 = ((com.spire.presentation.ShapeNode)(this)).getFill();
                              com.spire.presentation.drawing.GradientFillFormat recoveredValue144 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue143)).getGradient();
                              com.spire.presentation.collections.GradientStopCollection recoveredValue145 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue144)).getGradientStops();
                              int recoveredValue146 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue145)).getCount();
                              if (recoveredValue141 >= recoveredValue146) {
                                 return;
                              } else {
                                 com.spire.presentation.drawing.FillFormat recoveredValue147 = ((com.spire.presentation.ShapeNode)(this)).getFill();
                                 com.spire.presentation.drawing.GradientFillFormat recoveredValue148 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue147)).getGradient();
                                 com.spire.presentation.collections.GradientStopCollection recoveredValue149 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue148)).getGradientStops();
                                 com.spire.presentation.drawing.GradientStop recoveredValue150 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue149)).get((int)(recoveredValue140));
                                 com.spire.presentation.drawing.GradientStop recoveredValue151 = recoveredValue150;
                                 com.spire.presentation.drawing.ColorFormat recoveredValue152 = ((com.spire.presentation.drawing.GradientStop)(recoveredValue150)).getColor();
                                 com.spire.presentation.packages.sprmqja recoveredValue153 = recoveredValue125[recoveredValue139];
                                 ((com.spire.presentation.drawing.ColorFormat)(recoveredValue152)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue153));
                                 int recoveredValue154 = recoveredValue140 + (1);
                                 int recoveredValue155 = recoveredValue139 + (1);
                                 int recoveredValue156 = (int)(recoveredValue155);
                                 int recoveredValue157 = (int)(recoveredValue154);
                                 int recoveredValue158 = (int)(recoveredValue154);
                                 recoveredValue139 = recoveredValue156;
                                 recoveredValue140 = recoveredValue157;
                                 recoveredValue141 = recoveredValue158;
                                 continue looprecoveredValue142;
                              }
                           }
                        } else {
                           com.spire.presentation.drawing.FillFormat recoveredValue159 = ((com.spire.presentation.ShapeNode)(this)).getFill();
                           com.spire.presentation.drawing.GradientFillFormat recoveredValue160 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue159)).getGradient();
                           com.spire.presentation.collections.GradientStopCollection recoveredValue161 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue160)).getGradientStops();
                           com.spire.presentation.drawing.GradientStop recoveredValue162 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue161)).get((int)(recoveredValue129));
                           com.spire.presentation.drawing.GradientStop recoveredValue163 = recoveredValue162;
                           com.spire.presentation.drawing.ColorFormat recoveredValue164 = ((com.spire.presentation.drawing.GradientStop)(recoveredValue162)).getColor();
                           com.spire.presentation.packages.sprmqja recoveredValue165 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue164)).spr_u2121__u2539_();
                           com.spire.presentation.packages.sprmqja recoveredValue166 = recoveredValue165;
                           com.spire.presentation.drawing.ColorFormat recoveredValue167 = ((com.spire.presentation.drawing.GradientStop)(recoveredValue163)).getColor();
                           com.spire.presentation.packages.sprmqja recoveredValue168 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue167)).spr_u2121__u2539_();
                           int recoveredValue169 = recoveredValue128 + (1);
                           ((java.lang.Object[])(recoveredValue125))[recoveredValue128] = recoveredValue168;
                           byte recoveredValue170 = ((com.spire.presentation.packages.sprmqja)(recoveredValue165)).spr_u2026__u00A9_();
                           float recoveredValue171 = (float)(recoveredValue170);
                           byte recoveredValue172 = ((com.spire.presentation.packages.sprmqja)(recoveredValue166)).spr_u2026__u00A9_();
                           float recoveredValue173 = (float)(recoveredValue172);
                           byte recoveredValue174 = ((com.spire.presentation.packages.sprmqja)(recoveredValue166)).spr_u2026__u00A9_();
                           float recoveredValue175 = (float)(recoveredValue174);
                           float recoveredValue176 = (recoveredValue175 / 255.0F);
                           float recoveredValue177 = (1.0F - recoveredValue176);
                           float recoveredValue178 = (recoveredValue173 * recoveredValue177);
                           float recoveredValue179 = (recoveredValue171 - recoveredValue178);
                           int recoveredValue180 = (int)(recoveredValue179);
                           int recoveredValue181 = recoveredValue180;
                           com.spire.presentation.drawing.ColorFormat recoveredValue182 = ((com.spire.presentation.drawing.GradientStop)(recoveredValue162)).getColor();
                           byte recoveredValue183 = ((com.spire.presentation.packages.sprmqja)(recoveredValue166)).spr_u2557__uFE3C_();
                           byte recoveredValue184 = ((com.spire.presentation.packages.sprmqja)(recoveredValue166)).spr_u2584__u2020_();
                           int recoveredValue185 = recoveredValue129 + (1);
                           byte recoveredValue186 = ((com.spire.presentation.packages.sprmqja)(recoveredValue166)).spr_u2512__u00AC_();
                           com.spire.presentation.packages.sprmqja recoveredValue187 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue181), (int)(recoveredValue183), (int)(recoveredValue184), (int)(recoveredValue186));
                           ((com.spire.presentation.drawing.ColorFormat)(recoveredValue182)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue187));
                           int recoveredValue188 = (int)(recoveredValue169);
                           int recoveredValue189 = (int)(recoveredValue185);
                           int recoveredValue190 = (int)(recoveredValue185);
                           recoveredValue128 = recoveredValue188;
                           recoveredValue129 = recoveredValue189;
                           recoveredValue130 = recoveredValue190;
                           continue looprecoveredValue131;
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.drawing.FillFormat recoveredValue191 = ((com.spire.presentation.ShapeNode)(this)).getFill();
               com.spire.presentation.drawing.ColorFormat recoveredValue192 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue191)).getSolidColor();
               com.spire.presentation.packages.sprmqja recoveredValue193 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue192)).spr_u2121__u2539_();
               com.spire.presentation.packages.sprmqja recoveredValue194 = recoveredValue193;
               byte recoveredValue195 = ((com.spire.presentation.packages.sprmqja)(recoveredValue193)).spr_u2026__u00A9_();
               float recoveredValue196 = (float)(recoveredValue195);
               byte recoveredValue197 = ((com.spire.presentation.packages.sprmqja)(recoveredValue194)).spr_u2026__u00A9_();
               float recoveredValue198 = (float)(recoveredValue197);
               byte recoveredValue199 = ((com.spire.presentation.packages.sprmqja)(recoveredValue194)).spr_u2026__u00A9_();
               float recoveredValue200 = (float)(recoveredValue199);
               float recoveredValue201 = (recoveredValue200 / 255.0F);
               float recoveredValue202 = (1.0F - recoveredValue201);
               float recoveredValue203 = (recoveredValue198 * recoveredValue202);
               float recoveredValue204 = (recoveredValue196 - recoveredValue203);
               int recoveredValue205 = (int)(recoveredValue204);
               int recoveredValue206 = recoveredValue205;
               com.spire.presentation.drawing.FillFormat recoveredValue207 = ((com.spire.presentation.ShapeNode)(this)).getFill();
               com.spire.presentation.drawing.ColorFormat recoveredValue208 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue207)).getSolidColor();
               byte recoveredValue209 = ((com.spire.presentation.packages.sprmqja)(recoveredValue194)).spr_u2557__uFE3C_();
               byte recoveredValue210 = ((com.spire.presentation.packages.sprmqja)(recoveredValue194)).spr_u2584__u2020_();
               byte recoveredValue211 = ((com.spire.presentation.packages.sprmqja)(recoveredValue194)).spr_u2512__u00AC_();
               com.spire.presentation.packages.sprmqja recoveredValue212 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue206), (int)(recoveredValue209), (int)(recoveredValue210), (int)(recoveredValue211));
               ((com.spire.presentation.drawing.ColorFormat)(recoveredValue208)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue212));
               com.spire.presentation.drawing.FillFormat recoveredValue213 = ((com.spire.presentation.ShapeNode)(this)).getFill();
               ((com.spire.presentation.ShapeNode)(this)).spr_u00B6__u2540_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(arg2), (com.spire.presentation.drawing.GraphicFrame)(arg3), (com.spire.presentation.packages.sprefa)(recoveredValue213), (com.spire.presentation.Shape[])(arg4));
               com.spire.presentation.drawing.FillFormat recoveredValue214 = ((com.spire.presentation.ShapeNode)(this)).getFill();
               com.spire.presentation.drawing.ColorFormat recoveredValue215 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue214)).getSolidColor();
               ((com.spire.presentation.drawing.ColorFormat)(recoveredValue215)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue194));
               return;
            }
         }
      }
   }

   private void spr_u00AE__u253F_(com.spire.presentation.packages.sprdtz arg0, com.spire.presentation.packages.spraeca arg1, com.spire.presentation.packages.sprneca[] arg2, com.spire.presentation.drawing.GraphicFrame arg3, com.spire.presentation.Shape[] arg4) throws java.lang.Exception {
      com.spire.presentation.drawing.EffectDag recoveredValue0 = ((com.spire.presentation.ShapeNode)(this)).getEffectDag();
      com.spire.presentation.drawing.SoftEdgeEffect recoveredValue1 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue0)).getSoftEdgeEffect();
      double recoveredValue2 = ((com.spire.presentation.drawing.SoftEdgeEffect)(recoveredValue1)).getRadius();
      double recoveredValue3 = recoveredValue2;
      float recoveredValue4 = ((com.spire.presentation.drawing.GraphicFrame)(arg3)).getLeft();
      double recoveredValue5 = (double)(recoveredValue4);
      double recoveredValue6 = (recoveredValue3 / 3.0D);
      double recoveredValue7 = (recoveredValue5 - recoveredValue6);
      float recoveredValue8 = (float)(recoveredValue7);
      float recoveredValue9 = recoveredValue8;
      float recoveredValue10 = ((com.spire.presentation.drawing.GraphicFrame)(arg3)).getTop();
      double recoveredValue11 = (double)(recoveredValue10);
      double recoveredValue12 = (recoveredValue3 / 3.0D);
      double recoveredValue13 = (recoveredValue11 - recoveredValue12);
      float recoveredValue14 = (float)(recoveredValue13);
      float recoveredValue15 = recoveredValue14;
      float recoveredValue16 = ((com.spire.presentation.drawing.GraphicFrame)(arg3)).getWidth();
      double recoveredValue17 = (double)(recoveredValue16);
      double recoveredValue18 = (recoveredValue17 + recoveredValue3);
      int recoveredValue19 = (int)(recoveredValue18);
      int recoveredValue20 = recoveredValue19;
      float recoveredValue21 = ((com.spire.presentation.drawing.GraphicFrame)(arg3)).getHeight();
      double recoveredValue22 = (double)(recoveredValue21);
      double recoveredValue23 = (recoveredValue22 + recoveredValue3);
      int recoveredValue24 = (int)(recoveredValue23);
      int recoveredValue25 = recoveredValue24;
      com.spire.presentation.packages.sprvkja recoveredValue26 = com.spire.presentation.packages.sprzyaa.spr_u2042__u25A4_((int)(recoveredValue20), (int)(recoveredValue25));
      com.spire.presentation.packages.sprvkja recoveredValue27 = recoveredValue26;
      com.spire.presentation.packages.sprfrja recoveredValue28 = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(recoveredValue26));
      com.spire.presentation.packages.sprfrja recoveredValue29 = recoveredValue28;
      float recoveredValue30 = -(recoveredValue9);
      float recoveredValue31 = -(recoveredValue15);
      ((com.spire.presentation.packages.sprfrja)(recoveredValue28)).spr_u2535__u00B6_((float)(recoveredValue30), (float)(recoveredValue31));
      int recoveredValue32 = com.spire.presentation.ShapeNode.spr_u2026_;
      com.spire.presentation.packages.sprybba[] recoveredValue33 = new com.spire.presentation.packages.sprybba[recoveredValue32];
      com.spire.presentation.packages.sprybba[] recoveredValue34 = recoveredValue33;
      com.spire.presentation.drawing.FillFormat recoveredValue36 = new com.spire.presentation.drawing.FillFormat((com.spire.presentation.ISlideComponent)(this));
      com.spire.presentation.drawing.FillFormat recoveredValue37 = recoveredValue36;
      com.spire.presentation.drawing.FillFormat recoveredValue38 = ((com.spire.presentation.ShapeNode)(this)).getFill();
      ((com.spire.presentation.drawing.FillFormat)(recoveredValue36)).spr_u2589__u2539_((com.spire.presentation.drawing.FillFormat)(recoveredValue38));
      com.spire.presentation.drawing.FillFormatType recoveredValue39 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue36)).getFillType();
      com.spire.presentation.drawing.FillFormatType recoveredValue40 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
      if (((java.lang.Object)(recoveredValue39)) == ((java.lang.Object)(recoveredValue40))) {
         com.spire.presentation.packages.sprneca recoveredValue41 = arg2[0];
         com.spire.presentation.packages.sprdrja recoveredValue42 = ((com.spire.presentation.packages.sprneca)(recoveredValue41)).spr_u201D_;
         com.spire.presentation.packages.sprneca recoveredValue43 = arg2[0];
         com.spire.presentation.ShapeElementFillSource recoveredValue44 = ((com.spire.presentation.packages.sprneca)(recoveredValue43)).spr_u2031_;
         com.spire.presentation.packages.sprneca recoveredValue45 = arg2[0];
         com.spire.presentation.packages.sprouaa recoveredValue46 = ((com.spire.presentation.packages.sprneca)(recoveredValue45)).spr_u201C_;
         com.spire.presentation.packages.sprybba recoveredValue47 = ((com.spire.presentation.ShapeNode)(this)).spr_u2021__u253F_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.drawing.GraphicFrame)(arg3), (com.spire.presentation.packages.sprdrja)(recoveredValue42), (com.spire.presentation.packages.sprybba[])(recoveredValue34), (com.spire.presentation.ShapeElementFillSource)(recoveredValue44), (com.spire.presentation.packages.sprouaa)(recoveredValue46), (com.spire.presentation.packages.sprefa)(recoveredValue37), (com.spire.presentation.Shape[])(arg4), (com.spire.presentation.packages.spraeca)(arg1));
         com.spire.presentation.packages.sprybba recoveredValue48 = recoveredValue47;
         com.spire.presentation.packages.spricja recoveredValue49 = ((com.spire.presentation.packages.sprybba)(recoveredValue47)).spr_u2122__u322D__u20DF_();
         com.spire.presentation.packages.spricja recoveredValue50 = recoveredValue49;
         com.spire.presentation.packages.sprneca recoveredValue51 = arg2[0];
         com.spire.presentation.packages.sprdrja recoveredValue52 = ((com.spire.presentation.packages.sprneca)(recoveredValue51)).spr_u201D_;
         ((com.spire.presentation.packages.sprfrja)(recoveredValue29)).spr_u2546__u00B6_((com.spire.presentation.packages.spricja)(recoveredValue50), (com.spire.presentation.packages.sprdrja)(recoveredValue52));
         com.spire.presentation.packages.spryar recoveredValue55 = new com.spire.presentation.packages.spryar((int)(((int)(recoveredValue3))));
         com.spire.presentation.packages.spryar recoveredValue56 = recoveredValue55;
         com.spire.presentation.packages.sprvkja recoveredValue57 = ((com.spire.presentation.packages.spryar)(recoveredValue55)).spr_u25A0__u2539_((com.spire.presentation.packages.sprgmja)(recoveredValue27));
         com.spire.presentation.packages.sprvkja recoveredValue58 = recoveredValue57;
         float recoveredValue59 = ((com.spire.presentation.drawing.GraphicFrame)(arg3)).getLeft();
         double recoveredValue60 = (double)(recoveredValue59);
         double recoveredValue61 = (recoveredValue3 / 250.0D);
         double recoveredValue62 = (recoveredValue3 * recoveredValue61);
         double recoveredValue63 = (recoveredValue60 + recoveredValue62);
         int recoveredValue64 = (int)(recoveredValue63);
         float recoveredValue65 = ((com.spire.presentation.drawing.GraphicFrame)(arg3)).getTop();
         double recoveredValue66 = (double)(recoveredValue65);
         double recoveredValue67 = (recoveredValue3 / 250.0D);
         double recoveredValue68 = (recoveredValue3 * recoveredValue67);
         double recoveredValue69 = (recoveredValue66 + recoveredValue68);
         int recoveredValue70 = (int)(recoveredValue69);
         ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u2541__u25A0_((com.spire.presentation.packages.sprvkja)(recoveredValue58), (int)(recoveredValue64), (int)(recoveredValue70));
         return;
      } else {
         com.spire.presentation.drawing.FillFormatType recoveredValue71 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue37)).getFillType();
         com.spire.presentation.drawing.FillFormatType recoveredValue72 = com.spire.presentation.drawing.FillFormatType.GROUP;
         if (((java.lang.Object)(recoveredValue71)) == ((java.lang.Object)(recoveredValue72))) {
            com.spire.presentation.packages.sprneca recoveredValue73 = arg2[0];
            com.spire.presentation.packages.sprdrja recoveredValue74 = ((com.spire.presentation.packages.sprneca)(recoveredValue73)).spr_u201D_;
            com.spire.presentation.packages.sprneca recoveredValue75 = arg2[0];
            com.spire.presentation.ShapeElementFillSource recoveredValue76 = ((com.spire.presentation.packages.sprneca)(recoveredValue75)).spr_u2031_;
            com.spire.presentation.packages.sprneca recoveredValue77 = arg2[0];
            com.spire.presentation.packages.sprouaa recoveredValue78 = ((com.spire.presentation.packages.sprneca)(recoveredValue77)).spr_u201C_;
            com.spire.presentation.packages.sprybba recoveredValue79 = ((com.spire.presentation.ShapeNode)(this)).spr_u2021__u253F_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.drawing.GraphicFrame)(arg3), (com.spire.presentation.packages.sprdrja)(recoveredValue74), (com.spire.presentation.packages.sprybba[])(recoveredValue34), (com.spire.presentation.ShapeElementFillSource)(recoveredValue76), (com.spire.presentation.packages.sprouaa)(recoveredValue78), (com.spire.presentation.packages.sprefa)(recoveredValue37), (com.spire.presentation.Shape[])(arg4), (com.spire.presentation.packages.spraeca)(arg1));
            com.spire.presentation.packages.sprybba recoveredValue80 = recoveredValue79;
            com.spire.presentation.packages.spricja recoveredValue81 = ((com.spire.presentation.packages.sprybba)(recoveredValue79)).spr_u2122__u322D__u20DF_();
            com.spire.presentation.packages.spricja recoveredValue82 = recoveredValue81;
            com.spire.presentation.packages.sprneca recoveredValue83 = arg2[0];
            com.spire.presentation.packages.sprdrja recoveredValue84 = ((com.spire.presentation.packages.sprneca)(recoveredValue83)).spr_u201D_;
            ((com.spire.presentation.packages.sprfrja)(recoveredValue29)).spr_u2546__u00B6_((com.spire.presentation.packages.spricja)(recoveredValue82), (com.spire.presentation.packages.sprdrja)(recoveredValue84));
            com.spire.presentation.packages.spryar recoveredValue87 = new com.spire.presentation.packages.spryar((int)(((int)(recoveredValue3))));
            com.spire.presentation.packages.spryar recoveredValue88 = recoveredValue87;
            com.spire.presentation.packages.sprvkja recoveredValue89 = ((com.spire.presentation.packages.spryar)(recoveredValue87)).spr_u25A0__u2539_((com.spire.presentation.packages.sprgmja)(recoveredValue27));
            com.spire.presentation.packages.sprvkja recoveredValue90 = recoveredValue89;
            float recoveredValue91 = ((com.spire.presentation.drawing.GraphicFrame)(arg3)).getLeft();
            double recoveredValue92 = (double)(recoveredValue91);
            double recoveredValue93 = (recoveredValue3 / 250.0D);
            double recoveredValue94 = (recoveredValue3 * recoveredValue93);
            double recoveredValue95 = (recoveredValue92 + recoveredValue94);
            int recoveredValue96 = (int)(recoveredValue95);
            float recoveredValue97 = ((com.spire.presentation.drawing.GraphicFrame)(arg3)).getTop();
            double recoveredValue98 = (double)(recoveredValue97);
            double recoveredValue99 = (recoveredValue3 / 250.0D);
            double recoveredValue100 = (recoveredValue3 * recoveredValue99);
            double recoveredValue101 = (recoveredValue98 + recoveredValue100);
            int recoveredValue102 = (int)(recoveredValue101);
            ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u2541__u25A0_((com.spire.presentation.packages.sprvkja)(recoveredValue90), (int)(recoveredValue96), (int)(recoveredValue102));
            return;
         } else {
            com.spire.presentation.drawing.FillFormatType recoveredValue103 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue37)).getFillType();
            com.spire.presentation.drawing.FillFormatType recoveredValue104 = com.spire.presentation.drawing.FillFormatType.GRADIENT;
            if (((java.lang.Object)(recoveredValue103)) != ((java.lang.Object)(recoveredValue104))) {
               com.spire.presentation.packages.sprpgja recoveredValue109 = new com.spire.presentation.packages.sprpgja((com.spire.presentation.packages.sprmqja)((((com.spire.presentation.drawing.ColorFormat)((((com.spire.presentation.drawing.FillFormat)((((com.spire.presentation.ShapeNode)(this)).getFill()))).getSolidColor()))).spr_u2121__u2539_())));
               com.spire.presentation.packages.sprpgja recoveredValue110 = recoveredValue109;
               com.spire.presentation.packages.sprneca recoveredValue111 = arg2[0];
               com.spire.presentation.packages.sprdrja recoveredValue112 = ((com.spire.presentation.packages.sprneca)(recoveredValue111)).spr_u201D_;
               ((com.spire.presentation.packages.sprfrja)(recoveredValue29)).spr_u2546__u00B6_((com.spire.presentation.packages.spricja)(recoveredValue110), (com.spire.presentation.packages.sprdrja)(recoveredValue112));
               com.spire.presentation.packages.spryar recoveredValue115 = new com.spire.presentation.packages.spryar((int)(((int)(recoveredValue3))));
               com.spire.presentation.packages.spryar recoveredValue116 = recoveredValue115;
               com.spire.presentation.packages.sprvkja recoveredValue117 = ((com.spire.presentation.packages.spryar)(recoveredValue115)).spr_u25A0__u2539_((com.spire.presentation.packages.sprgmja)(recoveredValue27));
               com.spire.presentation.packages.sprvkja recoveredValue118 = recoveredValue117;
               float recoveredValue119 = ((com.spire.presentation.drawing.GraphicFrame)(arg3)).getLeft();
               double recoveredValue120 = (double)(recoveredValue119);
               double recoveredValue121 = (recoveredValue3 / 250.0D);
               double recoveredValue122 = (recoveredValue3 * recoveredValue121);
               double recoveredValue123 = (recoveredValue120 + recoveredValue122);
               int recoveredValue124 = (int)(recoveredValue123);
               float recoveredValue125 = ((com.spire.presentation.drawing.GraphicFrame)(arg3)).getTop();
               double recoveredValue126 = (double)(recoveredValue125);
               double recoveredValue127 = (recoveredValue3 / 250.0D);
               double recoveredValue128 = (recoveredValue3 * recoveredValue127);
               double recoveredValue129 = (recoveredValue126 + recoveredValue128);
               int recoveredValue130 = (int)(recoveredValue129);
               ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u2541__u25A0_((com.spire.presentation.packages.sprvkja)(recoveredValue118), (int)(recoveredValue124), (int)(recoveredValue130));
               return;
            } else {
               com.spire.presentation.drawing.GradientFillFormat recoveredValue131 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue37)).getGradient();
               if (recoveredValue131 == null) {
                  com.spire.presentation.packages.sprpgja recoveredValue136 = new com.spire.presentation.packages.sprpgja((com.spire.presentation.packages.sprmqja)((((com.spire.presentation.drawing.ColorFormat)((((com.spire.presentation.drawing.FillFormat)((((com.spire.presentation.ShapeNode)(this)).getFill()))).getSolidColor()))).spr_u2121__u2539_())));
                  com.spire.presentation.packages.sprpgja recoveredValue137 = recoveredValue136;
                  com.spire.presentation.packages.sprneca recoveredValue138 = arg2[0];
                  com.spire.presentation.packages.sprdrja recoveredValue139 = ((com.spire.presentation.packages.sprneca)(recoveredValue138)).spr_u201D_;
                  ((com.spire.presentation.packages.sprfrja)(recoveredValue29)).spr_u2546__u00B6_((com.spire.presentation.packages.spricja)(recoveredValue137), (com.spire.presentation.packages.sprdrja)(recoveredValue139));
                  com.spire.presentation.packages.spryar recoveredValue142 = new com.spire.presentation.packages.spryar((int)(((int)(recoveredValue3))));
                  com.spire.presentation.packages.spryar recoveredValue143 = recoveredValue142;
                  com.spire.presentation.packages.sprvkja recoveredValue144 = ((com.spire.presentation.packages.spryar)(recoveredValue142)).spr_u25A0__u2539_((com.spire.presentation.packages.sprgmja)(recoveredValue27));
                  com.spire.presentation.packages.sprvkja recoveredValue145 = recoveredValue144;
                  float recoveredValue146 = ((com.spire.presentation.drawing.GraphicFrame)(arg3)).getLeft();
                  double recoveredValue147 = (double)(recoveredValue146);
                  double recoveredValue148 = (recoveredValue3 / 250.0D);
                  double recoveredValue149 = (recoveredValue3 * recoveredValue148);
                  double recoveredValue150 = (recoveredValue147 + recoveredValue149);
                  int recoveredValue151 = (int)(recoveredValue150);
                  float recoveredValue152 = ((com.spire.presentation.drawing.GraphicFrame)(arg3)).getTop();
                  double recoveredValue153 = (double)(recoveredValue152);
                  double recoveredValue154 = (recoveredValue3 / 250.0D);
                  double recoveredValue155 = (recoveredValue3 * recoveredValue154);
                  double recoveredValue156 = (recoveredValue153 + recoveredValue155);
                  int recoveredValue157 = (int)(recoveredValue156);
                  ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u2541__u25A0_((com.spire.presentation.packages.sprvkja)(recoveredValue145), (int)(recoveredValue151), (int)(recoveredValue157));
                  return;
               } else {
                  com.spire.presentation.drawing.GradientFillFormat recoveredValue158 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue37)).getGradient();
                  com.spire.presentation.collections.GradientStopCollection recoveredValue159 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue158)).getGradientStops();
                  int recoveredValue160 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue159)).getCount();
                  if (recoveredValue160 <= 0) {
                     com.spire.presentation.packages.sprpgja recoveredValue165 = new com.spire.presentation.packages.sprpgja((com.spire.presentation.packages.sprmqja)((((com.spire.presentation.drawing.ColorFormat)((((com.spire.presentation.drawing.FillFormat)((((com.spire.presentation.ShapeNode)(this)).getFill()))).getSolidColor()))).spr_u2121__u2539_())));
                     com.spire.presentation.packages.sprpgja recoveredValue166 = recoveredValue165;
                     com.spire.presentation.packages.sprneca recoveredValue167 = arg2[0];
                     com.spire.presentation.packages.sprdrja recoveredValue168 = ((com.spire.presentation.packages.sprneca)(recoveredValue167)).spr_u201D_;
                     ((com.spire.presentation.packages.sprfrja)(recoveredValue29)).spr_u2546__u00B6_((com.spire.presentation.packages.spricja)(recoveredValue166), (com.spire.presentation.packages.sprdrja)(recoveredValue168));
                     com.spire.presentation.packages.spryar recoveredValue171 = new com.spire.presentation.packages.spryar((int)(((int)(recoveredValue3))));
                     com.spire.presentation.packages.spryar recoveredValue172 = recoveredValue171;
                     com.spire.presentation.packages.sprvkja recoveredValue173 = ((com.spire.presentation.packages.spryar)(recoveredValue171)).spr_u25A0__u2539_((com.spire.presentation.packages.sprgmja)(recoveredValue27));
                     com.spire.presentation.packages.sprvkja recoveredValue174 = recoveredValue173;
                     float recoveredValue175 = ((com.spire.presentation.drawing.GraphicFrame)(arg3)).getLeft();
                     double recoveredValue176 = (double)(recoveredValue175);
                     double recoveredValue177 = (recoveredValue3 / 250.0D);
                     double recoveredValue178 = (recoveredValue3 * recoveredValue177);
                     double recoveredValue179 = (recoveredValue176 + recoveredValue178);
                     int recoveredValue180 = (int)(recoveredValue179);
                     float recoveredValue181 = ((com.spire.presentation.drawing.GraphicFrame)(arg3)).getTop();
                     double recoveredValue182 = (double)(recoveredValue181);
                     double recoveredValue183 = (recoveredValue3 / 250.0D);
                     double recoveredValue184 = (recoveredValue3 * recoveredValue183);
                     double recoveredValue185 = (recoveredValue182 + recoveredValue184);
                     int recoveredValue186 = (int)(recoveredValue185);
                     ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u2541__u25A0_((com.spire.presentation.packages.sprvkja)(recoveredValue174), (int)(recoveredValue180), (int)(recoveredValue186));
                     return;
                  } else {
                     com.spire.presentation.packages.sprneca recoveredValue187 = arg2[0];
                     com.spire.presentation.packages.sprdrja recoveredValue188 = ((com.spire.presentation.packages.sprneca)(recoveredValue187)).spr_u201D_;
                     com.spire.presentation.packages.sprneca recoveredValue189 = arg2[0];
                     com.spire.presentation.ShapeElementFillSource recoveredValue190 = ((com.spire.presentation.packages.sprneca)(recoveredValue189)).spr_u2031_;
                     com.spire.presentation.packages.sprneca recoveredValue191 = arg2[0];
                     com.spire.presentation.packages.sprouaa recoveredValue192 = ((com.spire.presentation.packages.sprneca)(recoveredValue191)).spr_u201C_;
                     com.spire.presentation.packages.sprybba recoveredValue193 = ((com.spire.presentation.ShapeNode)(this)).spr_u2021__u253F_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.drawing.GraphicFrame)(arg3), (com.spire.presentation.packages.sprdrja)(recoveredValue188), (com.spire.presentation.packages.sprybba[])(recoveredValue34), (com.spire.presentation.ShapeElementFillSource)(recoveredValue190), (com.spire.presentation.packages.sprouaa)(recoveredValue192), (com.spire.presentation.packages.sprefa)(recoveredValue37), (com.spire.presentation.Shape[])(arg4), (com.spire.presentation.packages.spraeca)(arg1));
                     com.spire.presentation.packages.sprybba recoveredValue194 = recoveredValue193;
                     com.spire.presentation.packages.spricja recoveredValue195 = ((com.spire.presentation.packages.sprybba)(recoveredValue193)).spr_u2122__u322D__u20DF_();
                     com.spire.presentation.packages.spricja recoveredValue196 = recoveredValue195;
                     com.spire.presentation.packages.sprneca recoveredValue197 = arg2[0];
                     com.spire.presentation.packages.sprdrja recoveredValue198 = ((com.spire.presentation.packages.sprneca)(recoveredValue197)).spr_u201D_;
                     ((com.spire.presentation.packages.sprfrja)(recoveredValue29)).spr_u2546__u00B6_((com.spire.presentation.packages.spricja)(recoveredValue196), (com.spire.presentation.packages.sprdrja)(recoveredValue198));
                     com.spire.presentation.packages.spryar recoveredValue201 = new com.spire.presentation.packages.spryar((int)(((int)(recoveredValue3))));
                     com.spire.presentation.packages.spryar recoveredValue202 = recoveredValue201;
                     com.spire.presentation.packages.sprvkja recoveredValue203 = ((com.spire.presentation.packages.spryar)(recoveredValue201)).spr_u25A0__u2539_((com.spire.presentation.packages.sprgmja)(recoveredValue27));
                     com.spire.presentation.packages.sprvkja recoveredValue204 = recoveredValue203;
                     float recoveredValue205 = ((com.spire.presentation.drawing.GraphicFrame)(arg3)).getLeft();
                     double recoveredValue206 = (double)(recoveredValue205);
                     double recoveredValue207 = (recoveredValue3 / 250.0D);
                     double recoveredValue208 = (recoveredValue3 * recoveredValue207);
                     double recoveredValue209 = (recoveredValue206 + recoveredValue208);
                     int recoveredValue210 = (int)(recoveredValue209);
                     float recoveredValue211 = ((com.spire.presentation.drawing.GraphicFrame)(arg3)).getTop();
                     double recoveredValue212 = (double)(recoveredValue211);
                     double recoveredValue213 = (recoveredValue3 / 250.0D);
                     double recoveredValue214 = (recoveredValue3 * recoveredValue213);
                     double recoveredValue215 = (recoveredValue212 + recoveredValue214);
                     int recoveredValue216 = (int)(recoveredValue215);
                     ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u2541__u25A0_((com.spire.presentation.packages.sprvkja)(recoveredValue204), (int)(recoveredValue210), (int)(recoveredValue216));
                     return;
                  }
               }
            }
         }
      }
   }


      public ShapeNode(com.spire.presentation.ActiveSlide arg0, com.spire.presentation.packages.sprhfr arg1) {
      super((com.spire.presentation.ActiveSlide)(arg0), (com.spire.presentation.packages.sprhfr)(arg1));
      this.spr_u203C_ = null;
      this.spr_u2031_ = null;
      this.spr_u201D_ = null;
      com.spire.presentation.drawing.FillFormat recoveredValue1 = new com.spire.presentation.drawing.FillFormat((com.spire.presentation.ISlideComponent)(this));
      ((com.spire.presentation.Shape)(this)).spr_u233B_ = recoveredValue1;
      com.spire.presentation.TextLineFormat recoveredValue3 = new com.spire.presentation.TextLineFormat((com.spire.presentation.ISlideComponent)(this));
      ((com.spire.presentation.Shape)(this)).spr_u232B_ = recoveredValue3;
      tryExitrecoveredValue4: {
try {
         com.spire.presentation.drawing.FormatThreeD recoveredValue6 = new com.spire.presentation.drawing.FormatThreeD((com.spire.presentation.ISlideComponent)(this));
         ((com.spire.presentation.Shape)(this)).spr_u2018_ = recoveredValue6;
         
         break tryExitrecoveredValue4;
      } catch (java.lang.Exception recoveredValue8) {
         ((java.lang.Exception)(recoveredValue8)).printStackTrace();
         com.spire.presentation.drawing.EffectDag recoveredValue10 = new com.spire.presentation.drawing.EffectDag((com.spire.presentation.ISlideComponent)(this));
         ((com.spire.presentation.Shape)(this)).spr_u203C_ = recoveredValue10;
         com.spire.presentation.collections.ShapeAdjustCollection recoveredValue12 = new com.spire.presentation.collections.ShapeAdjustCollection((com.spire.presentation.ShapeNode)(this));
         this.spr_u201D_ = recoveredValue12;
         return;
      }
      }
      com.spire.presentation.drawing.EffectDag recoveredValue14 = new com.spire.presentation.drawing.EffectDag((com.spire.presentation.ISlideComponent)(this));
      ((com.spire.presentation.Shape)(this)).spr_u203C_ = recoveredValue14;
      com.spire.presentation.collections.ShapeAdjustCollection recoveredValue16 = new com.spire.presentation.collections.ShapeAdjustCollection((com.spire.presentation.ShapeNode)(this));
      this.spr_u201D_ = recoveredValue16;
      return;
   }


      public ShapeNode() {
      super();
      this.spr_u203C_ = null;
      this.spr_u2031_ = null;
      this.spr_u201D_ = null;
      return;
   }


      public ShapeNode(com.spire.presentation.ActiveSlide arg0) {
      super((com.spire.presentation.ActiveSlide)(arg0));
      this.spr_u203C_ = null;
      this.spr_u2031_ = null;
      this.spr_u201D_ = null;
      com.spire.presentation.drawing.FillFormat recoveredValue1 = new com.spire.presentation.drawing.FillFormat((com.spire.presentation.ISlideComponent)(this));
      ((com.spire.presentation.Shape)(this)).spr_u233B_ = recoveredValue1;
      com.spire.presentation.TextLineFormat recoveredValue3 = new com.spire.presentation.TextLineFormat((com.spire.presentation.ISlideComponent)(this));
      ((com.spire.presentation.Shape)(this)).spr_u232B_ = recoveredValue3;
      tryExitrecoveredValue4: {
try {
         com.spire.presentation.drawing.FormatThreeD recoveredValue6 = new com.spire.presentation.drawing.FormatThreeD((com.spire.presentation.ISlideComponent)(this));
         ((com.spire.presentation.Shape)(this)).spr_u2018_ = recoveredValue6;
         
         break tryExitrecoveredValue4;
      } catch (java.lang.Exception recoveredValue8) {
         ((java.lang.Exception)(recoveredValue8)).printStackTrace();
         com.spire.presentation.drawing.EffectDag recoveredValue10 = new com.spire.presentation.drawing.EffectDag((com.spire.presentation.ISlideComponent)(this));
         ((com.spire.presentation.Shape)(this)).spr_u203C_ = recoveredValue10;
         com.spire.presentation.collections.ShapeAdjustCollection recoveredValue12 = new com.spire.presentation.collections.ShapeAdjustCollection((com.spire.presentation.ShapeNode)(this));
         this.spr_u201D_ = recoveredValue12;
         return;
      }
      }
      com.spire.presentation.drawing.EffectDag recoveredValue14 = new com.spire.presentation.drawing.EffectDag((com.spire.presentation.ISlideComponent)(this));
      ((com.spire.presentation.Shape)(this)).spr_u203C_ = recoveredValue14;
      com.spire.presentation.collections.ShapeAdjustCollection recoveredValue16 = new com.spire.presentation.collections.ShapeAdjustCollection((com.spire.presentation.ShapeNode)(this));
      this.spr_u201D_ = recoveredValue16;
      return;
   }


      public ShapeNode(com.spire.presentation.ShapeCollection arg0, com.spire.presentation.packages.sprksaa arg1, com.spire.presentation.packages.sprgoca arg2) {
      super((com.spire.presentation.ShapeCollection)(arg0), (com.spire.presentation.packages.sprrvaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
      this.spr_u203C_ = null;
      this.spr_u2031_ = null;
      this.spr_u201D_ = null;
      com.spire.presentation.drawing.FillFormat recoveredValue1 = new com.spire.presentation.drawing.FillFormat((com.spire.presentation.ISlideComponent)(this));
      ((com.spire.presentation.Shape)(this)).spr_u233B_ = recoveredValue1;
      com.spire.presentation.TextLineFormat recoveredValue3 = new com.spire.presentation.TextLineFormat((com.spire.presentation.ISlideComponent)(this));
      ((com.spire.presentation.Shape)(this)).spr_u232B_ = recoveredValue3;
      tryExitrecoveredValue4: {
try {
         com.spire.presentation.drawing.FormatThreeD recoveredValue6 = new com.spire.presentation.drawing.FormatThreeD((com.spire.presentation.ISlideComponent)(this));
         ((com.spire.presentation.Shape)(this)).spr_u2018_ = recoveredValue6;
         
         break tryExitrecoveredValue4;
      } catch (java.lang.Exception recoveredValue8) {
         ((java.lang.Exception)(recoveredValue8)).printStackTrace();
         
         break tryExitrecoveredValue4;
      }
      }
      com.spire.presentation.drawing.EffectDag recoveredValue11 = new com.spire.presentation.drawing.EffectDag((com.spire.presentation.ISlideComponent)(this));
      ((com.spire.presentation.Shape)(this)).spr_u203C_ = recoveredValue11;
      com.spire.presentation.collections.ShapeAdjustCollection recoveredValue13 = new com.spire.presentation.collections.ShapeAdjustCollection((com.spire.presentation.ShapeNode)(this));
      this.spr_u201D_ = recoveredValue13;
      return;
   }

}
