package com.spire.presentation.drawing;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.ISlideComponent;
import com.spire.presentation.PptObject;
import com.spire.presentation.Presentation;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprksaa;
import com.spire.presentation.packages.sprotaa;
import com.spire.presentation.packages.sprvqaa;
import java.lang.reflect.InvocationTargetException;

public class EffectDag extends PptObject implements ISlideComponent {
   public BlendEffect spr_u2021_;
   private static String[] spr_u2022_;
   public InnerShadowEffect spr_u00AE_;
   private ISlideComponent spr_u00A9_;
   public ReflectionEffect spr_u2019_;
   public OuterShadowEffect spr_u00B6_;
   public SoftEdgeEffect spr_u201C_;
   public GlowEffect spr_u2018_;
   public boolean spr_u2020_ = false;
   public boolean spr_u2026_;
   public PresetShadow spr_u201D_;
   public FillOverlayEffect spr_u2031_;

   public void spr_u2555__u2539_/* $VF was: spr╕┹ */(sprksaa sprksaa) {
      sprvqaa a = sprksaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */();
      sprvqaa sprvqaax = sprksaa.spr_u2556__u25A4_/* $VF was: spr╖▤ */();
      sprotaa sprotaa = null;
      if (a != null && a.spr_u25A5__u251F_/* $VF was: spr▥┟ */() != null && a.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u215F__u00AC_/* $VF was: spr⅟¬ */(575)) {
         sprotaa = (sprotaa)a.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(575);
      }

      int i = 0;
      if (a != null && a.spr_u25A5__u251F_/* $VF was: spr▥┟ */() != null && a.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u215F__u00AC_/* $VF was: spr⅟¬ */(512)) {
         i = (int)((sprotaa)a.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(512)).spr_u2540_/* $VF was: spr╀ */();
      }

      if (sprotaa != null
         && (sprotaa.spr_u2540_/* $VF was: spr╀ */() & 131072L) == 131072L
         && (sprotaa.spr_u2540_/* $VF was: spr╀ */() & 2L) == 2L
         && (sprotaa.spr_u2540_/* $VF was: spr╀ */() & 65536L) == 65536L) {
         try {
            this.spr_u00B6_ = new OuterShadowEffect();
            this.spr_u00B6_.spr_u257B__u2539_/* $VF was: spr╻┹ */(sprksaa, a, sprvqaax);
            return;
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

   public void setFillOverlayEffect(FillOverlayEffect filloverlayeffect) {
      this.spr_u2031_ = filloverlayeffect;
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("effectLst", "http://schemas.openxmlformats.org/drawingml/2006/main")) != null) {
         this.spr_u2020_ = true;
         sprhfr ax;
         if ((ax = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("blur", "http://schemas.openxmlformats.org/drawingml/2006/main")) != null) {
            this.spr_u2021_ = new BlendEffect(0.0, false);
            this.spr_u2021_.spr_u2504__u2538_/* $VF was: spr┄┸ */(ax);
         }

         if ((ax = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("fillOverlay", "http://schemas.openxmlformats.org/drawingml/2006/main")) != null) {
            EffectDag effectdag5;
            label90: {
               try {
                  this.spr_u2031_ = new FillOverlayEffect();
               } catch (Exception exception4) {
                  effectdag5 = this;
                  exception4.printStackTrace();
                  break label90;
               }

               effectdag5 = this;
            }

            effectdag5.spr_u2031_.spr_u2504__u2538_/* $VF was: spr┄┸ */(ax);
         }

         if ((ax = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("glow", "http://schemas.openxmlformats.org/drawingml/2006/main")) != null) {
            EffectDag effectdag1;
            label82: {
               try {
                  this.spr_u2018_ = new GlowEffect();
               } catch (Exception exception3) {
                  effectdag1 = this;
                  exception3.printStackTrace();
                  break label82;
               }

               effectdag1 = this;
            }

            effectdag1.spr_u2018_.spr_u2504__u2538_/* $VF was: spr┄┸ */(ax);
         }

         if ((ax = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("innerShdw", "http://schemas.openxmlformats.org/drawingml/2006/main")) != null) {
            EffectDag effectdag2;
            label74: {
               try {
                  this.spr_u00AE_ = new InnerShadowEffect();
               } catch (Exception exception2) {
                  effectdag2 = this;
                  exception2.printStackTrace();
                  break label74;
               }

               effectdag2 = this;
            }

            effectdag2.spr_u00AE_.spr_u2504__u2538_/* $VF was: spr┄┸ */(ax);
         }

         if ((ax = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("outerShdw", "http://schemas.openxmlformats.org/drawingml/2006/main")) != null) {
            EffectDag effectdag3;
            label66: {
               try {
                  this.spr_u00B6_ = new OuterShadowEffect();
               } catch (Exception exception1) {
                  effectdag3 = this;
                  exception1.printStackTrace();
                  break label66;
               }

               effectdag3 = this;
            }

            if (effectdag3.spr_u00B6_.getColorFormat().spr_u222F__u2026_/* $VF was: spr∯… */() == null) {
               this.spr_u00B6_.getColorFormat().spr_u2554__u253A_/* $VF was: spr╔┺ */(this.spr_u222F__u2026_/* $VF was: spr∯… */());
            }

            this.spr_u00B6_.spr_u2504__u2538_/* $VF was: spr┄┸ */(ax);
         }

         if ((ax = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("prstShdw", "http://schemas.openxmlformats.org/drawingml/2006/main")) != null) {
            EffectDag effectdag4;
            label58: {
               try {
                  this.spr_u201D_ = new PresetShadow();
               } catch (Exception exception) {
                  effectdag4 = this;
                  exception.printStackTrace();
                  break label58;
               }

               effectdag4 = this;
            }

            effectdag4.spr_u201D_.spr_u2504__u2538_/* $VF was: spr┄┸ */(ax);
         }

         if ((ax = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("reflection", "http://schemas.openxmlformats.org/drawingml/2006/main")) != null) {
            this.spr_u2019_ = new ReflectionEffect();
            this.spr_u2019_.spr_u2504__u2538_/* $VF was: spr┄┸ */(ax);
         }

         if ((ax = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("softEdge", "http://schemas.openxmlformats.org/drawingml/2006/main")) != null) {
            this.spr_u201C_ = new SoftEdgeEffect();
            this.spr_u201C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(ax);
            return;
         }
      } else {
         this.spr_u2020_ = false;
      }
   }

   public ISlideComponent spr_u222F__u2026_/* $VF was: spr∯… */() {
      return this.spr_u00A9_;
   }

   public EffectDag() {
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "effectLst";
      astring[1] = "effectDag";
      spr_u2022_ = astring;
   }

   public ReflectionEffect getReflectionEffect() {
      return this.spr_u2019_;
   }

   public boolean spr_u2158__u2539_/* $VF was: spr⅘┹ */() {
      return this.spr_u2020_
         || this.spr_u2021_ != null
         || this.spr_u2031_ != null
         || this.spr_u2018_ != null
         || this.spr_u00AE_ != null
         || this.spr_u00B6_ != null
         || this.spr_u201D_ != null
         || this.spr_u2019_ != null
         || this.spr_u201C_ != null;
   }

   public void setInnerShadowEffect(InnerShadowEffect innershadoweffect) {
      this.spr_u00AE_ = innershadoweffect;
   }

   public PresetShadow getPresetShadowEffect() {
      return this.spr_u201D_;
   }

   public BlendEffect getBlendEffect() {
      return this.spr_u2021_;
   }

   public FillOverlayEffect getFillOverlayEffect() {
      return this.spr_u2031_;
   }

   public void setGlowEffect(GlowEffect gloweffect) {
      this.spr_u2018_ = gloweffect;
   }

   public EffectDag(ISlideComponent islidecomponent) {
      this.spr_u00A9_ = islidecomponent;
   }

   @Override
   public Presentation getPresentation() throws Exception {
      return this.spr_u00A9_ != null ? this.spr_u00A9_.getPresentation() : null;
   }

   public void setReflectionEffect(ReflectionEffect reflectioneffect) {
      this.spr_u2019_ = reflectioneffect;
   }

   public InnerShadowEffect getInnerShadowEffect() {
      return this.spr_u00AE_;
   }

   public void setPresetShadowEffect(PresetShadow presetshadow) {
      this.spr_u201D_ = presetshadow;
   }

   public OuterShadowEffect getOuterShadowEffect() {
      return this.spr_u00B6_;
   }

   public void setOuterShadowEffect(OuterShadowEffect outershadoweffect) {
      this.spr_u00B6_ = outershadoweffect;
   }

   public void spr_u252B__u253A_/* $VF was: spr┫┺ */(EffectDag effectdag1) {
      EffectDag effectdag2;
      if (effectdag1.spr_u2021_ != null) {
         effectdag2 = effectdag1;
         this.spr_u2021_ = new BlendEffect(effectdag1.spr_u2021_.getRadius(), effectdag1.spr_u2021_.isGrow());
      } else {
         this.spr_u2021_ = null;
         effectdag2 = effectdag1;
      }

      if (effectdag2.spr_u2031_ != null) {
         label82: {
            try {
               this.spr_u2031_ = new FillOverlayEffect();
            } catch (Exception exception4) {
               effectdag2 = this;
               exception4.printStackTrace();
               break label82;
            }

            effectdag2 = this;
         }

         effectdag2.spr_u2031_.setBlend(effectdag1.spr_u2031_.getBlend());
         FillFormat fillformat = this.spr_u2031_.getFillFormat();
         effectdag2 = effectdag1;
         fillformat.spr_u2589__u2539_/* $VF was: spr▉┹ */(effectdag1.spr_u2031_.getFillFormat());
      } else {
         this.spr_u2031_ = null;
         effectdag2 = effectdag1;
      }

      if (effectdag2.spr_u2018_ != null) {
         label76: {
            try {
               this.spr_u2018_ = new GlowEffect();
            } catch (Exception exception3) {
               effectdag2 = this;
               exception3.printStackTrace();
               break label76;
            }

            effectdag2 = this;
         }

         effectdag2.spr_u2018_.setRadius(effectdag1.getGlowEffect().getRadius());
         ColorFormat colorformat = this.spr_u2018_.getColorFormat();
         effectdag2 = effectdag1;
         colorformat.spr_u25A4__u2547_/* $VF was: spr▤╇ */(effectdag1.getGlowEffect().getColorFormat());
      } else {
         this.spr_u2018_ = null;
         effectdag2 = effectdag1;
      }

      if (effectdag2.spr_u00AE_ != null) {
         label70: {
            try {
               this.spr_u00AE_ = new InnerShadowEffect();
            } catch (Exception exception2) {
               effectdag2 = this;
               exception2.printStackTrace();
               break label70;
            }

            effectdag2 = this;
         }

         effectdag2.spr_u00AE_.setBlurRadius(effectdag1.spr_u00AE_.getBlurRadius());
         this.spr_u00AE_.setDirection(effectdag1.spr_u00AE_.getDirection());
         effectdag2 = effectdag1;
         this.spr_u00AE_.setDistance(effectdag1.spr_u00AE_.getDistance());
         this.spr_u00AE_.getColorFormat().spr_u25A4__u2547_/* $VF was: spr▤╇ */(effectdag1.spr_u00AE_.getColorFormat());
      } else {
         this.spr_u00AE_ = null;
         effectdag2 = effectdag1;
      }

      if (effectdag2.spr_u00B6_ != null) {
         label64: {
            try {
               this.spr_u00B6_ = new OuterShadowEffect();
            } catch (Exception exception1) {
               effectdag2 = this;
               exception1.printStackTrace();
               break label64;
            }

            effectdag2 = this;
         }

         effectdag2.spr_u00B6_.setBlurRadius(effectdag1.spr_u00B6_.getBlurRadius());
         this.spr_u00B6_.setDirection(effectdag1.spr_u00B6_.getDirection());
         this.spr_u00B6_.setDistance(effectdag1.spr_u00B6_.getDistance());
         this.spr_u00B6_.setRectangleAlign(effectdag1.spr_u00B6_.getRectangleAlign());
         this.spr_u00B6_.setRotateWithShape(effectdag1.spr_u00B6_.getRotateWithShape());
         this.spr_u00B6_.setHorizontalScalingFactor(effectdag1.spr_u00B6_.getHorizontalScalingFactor());
         this.spr_u00B6_.setVerticalScalingFactor(effectdag1.spr_u00B6_.getVerticalScalingFactor());
         this.spr_u00B6_.getColorFormat().spr_u25A4__u2547_/* $VF was: spr▤╇ */(effectdag1.spr_u00B6_.getColorFormat());
         effectdag2 = effectdag1;
         this.spr_u00B6_.setHorizontalSkew(effectdag1.spr_u00B6_.getHorizontalSkew());
         this.spr_u00B6_.setVerticalSkew(effectdag1.spr_u00B6_.getVerticalSkew());
      } else {
         this.spr_u00B6_ = null;
         effectdag2 = effectdag1;
      }

      if (effectdag2.spr_u201D_ != null) {
         label58: {
            try {
               this.spr_u201D_ = new PresetShadow();
            } catch (Exception exception) {
               effectdag2 = this;
               exception.printStackTrace();
               break label58;
            }

            effectdag2 = this;
         }

         effectdag2.spr_u201D_.setDirection(effectdag1.getPresetShadowEffect().getDirection());
         this.spr_u201D_.setDistance(effectdag1.getPresetShadowEffect().getDistance());
         effectdag2 = effectdag1;
         this.spr_u201D_.setPreset(effectdag1.getPresetShadowEffect().getPreset());
         this.spr_u201D_.getColorFormat().spr_u25A4__u2547_/* $VF was: spr▤╇ */(effectdag1.getPresetShadowEffect().getColorFormat());
      } else {
         this.spr_u201D_ = null;
         effectdag2 = effectdag1;
      }

      if (effectdag2.spr_u2019_ != null) {
         this.spr_u2019_ = new ReflectionEffect();
         this.spr_u2019_.setBlurRadius(effectdag1.spr_u2019_.getBlurRadius());
         this.spr_u2019_.setDirection(effectdag1.spr_u2019_.getDirection());
         this.spr_u2019_.setDistance(effectdag1.spr_u2019_.getDistance());
         this.spr_u2019_.setEndPosition(effectdag1.spr_u2019_.getEndPosition());
         this.spr_u2019_.setEndOpacity(effectdag1.spr_u2019_.getEndOpacity());
         this.spr_u2019_.setFadeDirection(effectdag1.spr_u2019_.getFadeDirection());
         this.spr_u2019_.setAlignment(effectdag1.spr_u2019_.getAlignment());
         this.spr_u2019_.setRotateWithShape(effectdag1.spr_u2019_.getRotateWithShape());
         this.spr_u2019_.setHorizontalScale(effectdag1.spr_u2019_.getHorizontalScale());
         this.spr_u2019_.setVerticalScale(effectdag1.spr_u2019_.getVerticalScale());
         this.spr_u2019_.setHorizontalSkew(effectdag1.spr_u2019_.getHorizontalSkew());
         this.spr_u2019_.setVerticalSkew(effectdag1.spr_u2019_.getVerticalSkew());
         effectdag2 = effectdag1;
         this.spr_u2019_.setStartPosition(effectdag1.spr_u2019_.getStartPosition());
         this.spr_u2019_.setStartOpacity(effectdag1.spr_u2019_.getStartOpacity());
      } else {
         this.spr_u2019_ = null;
         effectdag2 = effectdag1;
      }

      if (effectdag2.spr_u201C_ != null) {
         this.spr_u201C_ = new SoftEdgeEffect();
         this.spr_u201C_.setRadius(effectdag1.spr_u201C_.getRadius());
      } else {
         this.spr_u201C_ = null;
      }
   }

   public SoftEdgeEffect getSoftEdgeEffect() {
      return this.spr_u201C_;
   }

   public void setSoftEdgeEffect(SoftEdgeEffect softedgeeffect) {
      this.spr_u201C_ = softedgeeffect;
   }

   public void spr_u2512__u253A_/* $VF was: spr┒┺ */(sprhfr sprhfr, boolean i) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("effectLst", "http://schemas.openxmlformats.org/drawingml/2006/main")) != null) {
         sprhfr.spr_u2538__u253B_/* $VF was: spr┸┻ */(sprhfrx);
      }

      if (this.spr_u2158__u2539_/* $VF was: spr⅘┹ */() || i) {
         sprhfr sprhfrxx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("effectLst", "http://schemas.openxmlformats.org/drawingml/2006/main");
         if (this.spr_u2021_ != null) {
            this.spr_u2021_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrxx.spr_u25A1__u253B_/* $VF was: spr□┻ */("blur", "http://schemas.openxmlformats.org/drawingml/2006/main"));
         }

         if (this.spr_u2031_ != null) {
            this.spr_u2031_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrxx.spr_u25A1__u253B_/* $VF was: spr□┻ */("fillOverlay", "http://schemas.openxmlformats.org/drawingml/2006/main"));
         }

         if (this.spr_u2018_ != null) {
            this.spr_u2018_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrxx.spr_u25A1__u253B_/* $VF was: spr□┻ */("glow", "http://schemas.openxmlformats.org/drawingml/2006/main"));
         }

         if (this.spr_u00AE_ != null) {
            this.spr_u00AE_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrxx.spr_u25A1__u253B_/* $VF was: spr□┻ */("innerShdw", "http://schemas.openxmlformats.org/drawingml/2006/main"));
         }

         if (this.spr_u00B6_ != null) {
            this.spr_u00B6_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrxx.spr_u25A1__u253B_/* $VF was: spr□┻ */("outerShdw", "http://schemas.openxmlformats.org/drawingml/2006/main"));
         }

         if (this.spr_u201D_ != null) {
            this.spr_u201D_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrxx.spr_u25A1__u253B_/* $VF was: spr□┻ */("prstShdw", "http://schemas.openxmlformats.org/drawingml/2006/main"));
         }

         if (this.spr_u2019_ != null) {
            this.spr_u2019_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrxx.spr_u25A1__u253B_/* $VF was: spr□┻ */("reflection", "http://schemas.openxmlformats.org/drawingml/2006/main"));
         }

         if (this.spr_u201C_ != null) {
            this.spr_u201C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrxx.spr_u25A1__u253B_/* $VF was: spr□┻ */("softEdge", "http://schemas.openxmlformats.org/drawingml/2006/main"));
         }
      }
   }

   public GlowEffect getGlowEffect() {
      return this.spr_u2018_;
   }

   @Override
   public ActiveSlide getSlide() throws Exception {
      return this.spr_u00A9_ != null ? this.spr_u00A9_.getSlide() : null;
   }

   public void setBlendEffect(BlendEffect blendeffect) {
      this.spr_u2021_ = blendeffect;
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      this.spr_u2512__u253A_/* $VF was: spr┒┺ */(sprhfr, false);
   }

   public java.lang.Object getParent() {
      com.spire.presentation.ISlideComponent recoveredValue0 = ((com.spire.presentation.drawing.EffectDag)(this)).spr_u222F__u2026_();
      return (java.lang.Object)(recoveredValue0);
   }

}
