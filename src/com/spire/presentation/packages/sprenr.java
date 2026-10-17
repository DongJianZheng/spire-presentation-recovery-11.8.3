package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.ClickHyperlink;
import com.spire.presentation.DocumentEditException;
import com.spire.presentation.FieldType;
import com.spire.presentation.IAutoShape;
import com.spire.presentation.ITextFrameProperties;
import com.spire.presentation.NotesSlide;
import com.spire.presentation.PlaceholderType;
import com.spire.presentation.PresetMaterialType;
import com.spire.presentation.Shape;
import com.spire.presentation.ShapeAdjust;
import com.spire.presentation.ShapeCollection;
import com.spire.presentation.ShapeElementFillSource;
import com.spire.presentation.ShapeLocking;
import com.spire.presentation.ShapeNode;
import com.spire.presentation.ShapeStyleEx;
import com.spire.presentation.ShapeType;
import com.spire.presentation.TextAutofitType;
import com.spire.presentation.VerticalTextType;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.ExtensionList;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.GradientShapeType;
import com.spire.presentation.drawing.GradientStyle;
import com.spire.presentation.drawing.GraphicFrame;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

public class sprenr extends ShapeNode implements IAutoShape {
   private boolean spr_u2122_;
   public String spr_u2021_;
   public boolean spr_u2022_;
   private ExtensionList spr_u00AE_;
   public boolean spr_u00A9_;
   private ExtensionList spr_u2019_;
   public boolean spr_u00B6_;
   public sprxbca spr_u201C_;
   public boolean spr_u2018_;
   private boolean spr_u2020_;
   private ExtensionList spr_u2026_;
   public String spr_u203C_;
   private boolean spr_u201D_;
   public ShapeLocking spr_u2031_ ;

   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() {
      if (this.getTextFrame() instanceof sprxbca) {
         ((sprxbca)this.getTextFrame()).spr_u2515__u253B_/* $VF was: spr┕┻ */();
      }
   }

   @Override
   public ITextFrameProperties getTextFrame() {
      return this.spr_u201C_;
   }

   @Override
   public boolean isContainMathEquation() {
      return this.spr_u00A9_;
   }

   private void spr_u233C__u253F_(GraphicFrame[] frame, sprgeja[] textRect, float[] lm, float[] tm, float[] rm, float[] bm, spraeca rc) throws Exception {
      Shape[] prototypes = this.spr_u2510__u253F_/* $VF was: spr┐┿ */();
      frame[0] = this.spr_u246B__u253F_/* $VF was: spr⑫┿ */(prototypes);
      sprxbca[][] protoFrames = new sprxbca[1][];
      textRect[0] = this.spr_u2589__u253F_/* $VF was: spr▉┿ */(frame[0], prototypes, lm, tm, rm, bm, protoFrames);
      this.spr_u201C_.spr_u2158__u3027_/* $VF was: spr⅘〧 */(textRect[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */() - lm[0] - rm[0], textRect[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - tm[0] - bm[0], super.spr_u203C_, protoFrames[0], rc);
   }

   @Override
   public FillFormat getFill() {
      if (this.spr_u233B_.getFillType() == FillFormatType.GROUP) {
         if (this.spr_u00AC_.spr_u2023_.getFill().getFillType() == FillFormatType.SOLID) {
            this.spr_u233B_.getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(this.spr_u00AC_.spr_u2023_.getFill().getSolidColor().spr_u2121__u2539_/* $VF was: spr℡┹ */());
         }

         if (this.spr_u00AC_.spr_u2023_.getFill().getFillType() == FillFormatType.PATTERN && this.spr_u233B_.getPattern().getBackgroundColor() != null) {
            this.spr_u233B_.getPattern().getBackgroundColor().setColor(this.spr_u00AC_.spr_u2023_.getFill().getPattern().getBackgroundColor().getColor());
         }
      }

      return this.spr_u233B_;
   }

   @Override
   public void spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz sprdtz, spraeca spraeca) throws Exception {
      if ((this.spr_u203B_ instanceof sprwmca || this.spr_u203B_ instanceof sprzlca)
         && this.spr_u201C_ != null
         && this.spr_u201C_.getTextRange() != null
         && this.spr_u201C_.getTextRange().getField() != null
         && this.spr_u201C_.getTextRange().getField().getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */().equals(FieldType.spr_u2500__u2540_/* $VF was: spr─╀ */().spr_u2447__u2158_/* $VF was: spr⑇⅘ */())
         )
       {
         this.spr_u2556__u253F_/* $VF was: spr╖┿ */(sprdtz, spraeca);
      } else {
         this.spr_u215B__u253E_/* $VF was: spr⅛┾ */(sprdtz, spraeca);
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u215B__u253E_/* $VF was: spr⅛┾ */(sprdtz sprdtz, spraeca spraeca) throws Exception {
      int i = 0;
      GradientStyle gradientstyle = GradientStyle.NONE;
      if (super.spr_u2031_.spr_u2584__u253D_/* $VF was: spr▄┽ */() == ShapeType.CUSTOM
         && this.spr_u233B_.getFillType() == FillFormatType.GRADIENT
         && this.spr_u233B_.getGradient() != null
         && this.spr_u233B_.getGradient().getGradientShape() == GradientShapeType.PATH) {
         i = 1;
         this.spr_u233B_.getGradient().setGradientShape(GradientShapeType.RADIAL);
         gradientstyle = this.spr_u233B_.getGradient().spr_u2022_;
         this.spr_u233B_.getGradient().spr_u2022_ = GradientStyle.FROM_CENTER;
      }

      if (this.getThreeD() != null
         && this.getThreeD().getShapeThreeD() != null
         && this.getFill().getFillType() != FillFormatType.UN_DEFINED
         && this.getFill().getSolidColor() != null) {
         sprmqja a = this.getFill().getSolidColor().spr_u2121__u2539_/* $VF was: spr℡┹ */();
         if (this.getThreeD().getShapeThreeD().spr_u2031_ == PresetMaterialType.CLEAR) {
            this.getFill()
               .getSolidColor()
               .spr_u25A9__u00A7_/* $VF was: spr▩§ */(
                  sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(30, a.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */(), a.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */(), a.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */())
               );
         }
      }

      super.spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz, spraeca);
      if (i != 0) {
         this.spr_u233B_.getGradient().setGradientShape(GradientShapeType.PATH);
         this.spr_u233B_.getGradient().spr_u2022_ = gradientstyle;
      }

      if (!this.isHidden()) {
         if (this.spr_u201C_ != null) {
            if (this.spr_u201C_.getTextRange() != null
               && super.spr_u203C_ != null
               && this.spr_u2023__u2540_/* $VF was: spr‣╀ */()
               && this.spr_u201C_.getTextRange().getFormat().getFill().getFillType() == FillFormatType.UN_DEFINED
               && ColorFormat.spr_u251A__u2547_/* $VF was: spr┚╇ */(
                  super.spr_u203C_.getFontColor().spr_u2121__u2539_/* $VF was: spr℡┹ */(), super.spr_u203C_.getFillColor().spr_u2121__u2539_/* $VF was: spr℡┹ */()
               )
               && this.getFill().getFillType() == FillFormatType.NONE) {
               super.spr_u203C_.getFontColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */());
            }

            sprqgp sprqgp = this.spr_u201C_.spr_u2594__u3027_/* $VF was: spr▔〧 */(this, spraeca);
            float a = 0.0F;
            if (this.spr_u201C_.spr_u2326_.spr_u21A1_.length > 0) {
               a = this.spr_u201C_.spr_u2326_.spr_u21A1_[0].spr_u2019_;
               sprfdca[] ax = this.spr_u201C_.spr_u2326_.spr_u21A1_;
               int j = this.spr_u201C_.spr_u2326_.spr_u21A1_.length;

               int axx;
               for (int l = axx = 0; l < j; l = ++axx) {
                  sprfdca axxx;
                  if ((axxx = ax[axx]).spr_u2019_ < a) {
                     a = axxx.spr_u2019_;
                  }
               }
            }

            this.spr_u201C_.spr_u2339_ = new sprsuja(sprqgp.spr_u251F__u2520_/* $VF was: spr┟┠ */() + this.spr_u201C_.spr_u2326_.spr_u2328_ + a, sprqgp.spr_u2505__u2527_/* $VF was: spr┅┧ */() + this.spr_u201C_.spr_u2326_.spr_u21C6_);
            if (this.spr_u201C_.spr_u25A5__u3027_/* $VF was: spr▥〧 */()) {
               sprsvz sprsvz = new sprsvz(null);

               try {
                  sprsvz.spr_u2539__u25A0_/* $VF was: spr┹■ */(sprdtz, spraeca, this, this.spr_u201C_, sprqgp);
               } finally {
                  if (sprsvz != null) {
                     sprsvz.spr_u215D__u2122_/* $VF was: spr⅝™ */();
                  }
               }
            } else {
               try {
                  sprdtz.spr_u21C6__u250A_/* $VF was: spr⇆┊ */(sprqgp);
                  this.spr_u201C_.spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz, spraeca);
               } catch (Throwable throwable) {
                  sprdtz.spr_u2154__u2508_/* $VF was: spr⅔┈ */();
                  throw throwable;
               }

               sprdtz.spr_u2154__u2508_/* $VF was: spr⅔┈ */();
            }
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u06E9__u2540_/* $VF was: spr۩╀ */() throws Exception {
      if (this.spr_u201C_ != null
         && this.spr_u201C_.getParagraphs().getCount() != 0
         && this.spr_u201C_.spr_u2046_ == TextAutofitType.SHAPE
         && !this.spr_u2020_
         && this.spr_uFE3C_ != this.spr_u201D_/* $VF was: spr” */()
         && !sprmsca.spr_u00A9_.spr_u2444__u00A9_/* $VF was: spr⑄© */(this.getShapeType())
         && !this.spr_u203B_.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u251F__u2154_/* $VF was: spr┟⅔ */()) {
         this.spr_u2020_ = true;
         float f = 0.0F;
         float f1 = 0.0F;
         switch (sprmtca.spr_u203C_[this.spr_u201C_.getParagraphs().get(0).getParagraphProperties().spr_u203C_.ordinal()]) {
            case 1:
            default:
               break;
            case 2:
            case 3:

               f = 0.5F;
               break;
            case 4:
               f = 1.0F;
         }

         sprenr sprenr;
         switch (sprmtca.spr_u201D_[this.spr_u201C_.getAnchoringType().ordinal()]) {
            case 1:
            case 2:

               f1 = 0.5F;
               sprenr = this;
               break;
            case 5:
               f1 = 1.0F;
            case 3:
            case 4:
            default:
               sprenr = this;
         }

         Shape[] ashape = sprenr.spr_u2510__u253F_/* $VF was: spr┐┿ */();
         GraphicFrame a;
         if (Float.isNaN((a = this.spr_u246B__u253F_/* $VF was: spr⑫┿ */(ashape)).getCenterX() + a.getCenterY())) {
            this.spr_u2020_ = false;
         } else {
            float f2 = 0.0F;
            float f3 = 0.0F;
            float f4 = 0.0F;
            float f5 = 0.0F;
            sprxbca[] asprxbca = null;
            float[] afloat4 = new float[1];
            boolean flag = true;
            afloat4[0] = f2;
            float[] afloat = afloat4;
            float[] afloat5 = new float[1];
            flag = true;
            afloat5[0] = f3;
            float[] afloat1 = afloat5;
            float[] afloat6 = new float[1];
            flag = true;
            afloat6[0] = f4;
            float[] afloat2 = afloat6;
            float[] afloat7 = new float[1];
            flag = true;
            afloat7[0] = f5;
            float[] afloat3 = afloat7;
            sprxbca[][] asprxbca2 = new sprxbca[1][];
            flag = true;
            asprxbca2[0] = asprxbca;
            sprxbca[][] asprxbca1 = asprxbca2;
            sprgeja ax = this.spr_u2589__u253F_/* $VF was: spr▉┿ */(a, ashape, afloat, afloat1, afloat2, afloat3, asprxbca1);
            f2 = afloat[0];
            f3 = afloat1[0];
            f4 = afloat2[0];
            f5 = afloat3[0];
            asprxbca = asprxbca1[0];
            sprqgp sprqgp = spr_u258B__u253F_/* $VF was: spr▋┿ */(a, ax, f2, f3, f4, f5, VerticalTextType.HORIZONTAL, 0.0F);
            sprsuja[] asprsuja1 = new sprsuja[1];
            flag = true;
            boolean flag1 = false;
            asprsuja1[0] = new sprsuja(f * ax.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), f1 * ax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
            sprsuja[] asprsuja = asprsuja1;
            sprqgp.spr_u2525__u2515_/* $VF was: spr┥┕ */(asprsuja);
            sprsuja sprsuja = asprsuja[0].spr_u215C__u2530_/* $VF was: spr⅜┰ */();
            this.spr_u201C_
               .spr_u2158__u3027_/* $VF was: spr⅘〧 */(ax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - f2 - f4, ax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - f3 - f5, super.spr_u203C_, asprxbca, null);
            sprphja axx = this.spr_u201C_.spr_u2339__u3180_/* $VF was: spr⌹ㆀ */();
            this.spr_u222B__u253F_/* $VF was: spr∫┿ */(ashape, axx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + f2 + f4, axx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + f3 + f5);
            GraphicFrame graphicframe1 = a = this.spr_u246B__u253F_/* $VF was: spr⑫┿ */(ashape);
            sprqgp = spr_u258B__u253F_/* $VF was: spr▋┿ */(graphicframe1, ax, f2, f3, f4, f5, VerticalTextType.HORIZONTAL, 0.0F);
            afloat[0] = f2;
            afloat1[0] = f3;
            afloat2[0] = f4;
            afloat3[0] = f5;
            asprxbca1[0] = asprxbca;
            ax = this.spr_u2589__u253F_/* $VF was: spr▉┿ */(graphicframe1, ashape, afloat, afloat1, afloat2, afloat3, asprxbca1);
            f2 = afloat[0];
            f3 = afloat1[0];
            f4 = afloat2[0];
            f5 = afloat3[0];
            asprxbca = asprxbca1[0];
            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(f * ax.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(f1 * ax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
            sprqgp.spr_u2525__u2515_/* $VF was: spr┥┕ */(asprsuja);
            a = new GraphicFrame(
               a.getLeft() + sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
               a.getTop() + sprsuja.spr_u3181_() - asprsuja[0].spr_u3181_(),
               a.getWidth(),
               a.getHeight(),
               a.isFlipX(),
               a.isFlipY(),
               a.getRotation()
            );
            this.spr_u322E__u20DE__u253F_/* $VF was: spr㈮⃞┿ */(a);
            this.spr_u201C_.spr_u2326_ = null;
            this.spr_u2020_ = false;
            this.spr_uFE3C_ = this.spr_u201D_/* $VF was: spr” */();
         }
      }
   }

   public void spr_u233B__u253F_/* $VF was: spr⌻┿ */() throws Exception {
      float f = 0.0F;
      float f1 = 0.0F;
      float f2 = 0.0F;
      float f3 = 0.0F;
      GraphicFrame graphicframe = null;
      sprgeja sprgeja = null;
      GraphicFrame[] agraphicframe1 = new GraphicFrame[1];
      boolean flag = true;
      agraphicframe1[0] = graphicframe;
      GraphicFrame[] agraphicframe = agraphicframe1;
      sprgeja[] asprgeja1 = new sprgeja[1];
      flag = true;
      asprgeja1[0] = sprgeja;
      sprgeja[] asprgeja = asprgeja1;
      float[] afloat4 = new float[1];
      flag = true;
      afloat4[0] = f;
      float[] afloat = afloat4;
      float[] afloat5 = new float[1];
      flag = true;
      afloat5[0] = f1;
      float[] afloat1 = afloat5;
      float[] afloat6 = new float[1];
      flag = true;
      afloat6[0] = f3;
      float[] afloat2 = afloat6;
      float[] afloat7 = new float[1];
      flag = true;
      afloat7[0] = f2;
      float[] a = afloat7;
      this.spr_u233C__u253F_/* $VF was: spr⌼┿ */(agraphicframe, asprgeja, afloat, afloat1, afloat2, a, null);
      graphicframe = agraphicframe[0];
      sprgeja = asprgeja[0];
      f = afloat[0];
      f1 = afloat1[0];
      f3 = afloat2[0];
      f2 = a[0];
   }

   private com.spire.presentation.TextStyle[] spr_u3004__u253F_() {
      sprwmca layoutMaster = null;
      ActiveSlide slide = this.getSlide();
      if (slide instanceof sprnwba) {
         layoutMaster = ((sprnwba)slide).spr_u2585__u2153_();
      } else if (slide instanceof sprzlca) {
         layoutMaster = ((sprzlca)slide).spr_u2585__u2153_();
      } else if (slide instanceof sprwmca) {
         layoutMaster = (sprwmca)slide;
      }
      com.spire.presentation.TextStyle textStyle = slide.spr_u222F__u2026_().spr_u2509_;
      if (layoutMaster != null && this.getPlaceholder() != null) {
         byte type = this.getPlaceholder().getType().getValue();
         this.spr_u2557__u253F_();
         if (type < sprxbca.spr_u2243_.spr_u2031_.size()) {
            sprmdca placeholderStyle = sprmdca.spr_u2589__u3027_((int)((sprmdca)sprxbca.spr_u2243_.spr_u2580__u2521_(this.getPlaceholder().getType())).spr_u2540_());
            switch (sprmtca.spr_u2031_[placeholderStyle.ordinal()]) {
               case 2:
                  textStyle = layoutMaster.spr_u201C_;
                  break;
               case 3:
                  textStyle = layoutMaster.spr_u201D_;
                  break;
               case 4:
                  textStyle = layoutMaster.spr_u00A9_;
            }
         }
      }
      ArrayList styles = new ArrayList(3);
      if (textStyle != null) {
         sprovja.spr_u25D0__u2444__uFEFF__u2014_(styles, textStyle);
      }
      Shape[] shapes = this.spr_u2510__u253F_();
      for (int i = 0; i < shapes.length; i++) {
         sprenr shape = (sprenr)spresca.spr_u2527__u2158_(shapes[i], sprenr.class);
         if (shape != null && shape.getTextFrame() != null && shape.getTextFrame().getTextStyle() != null) {
            sprovja.spr_u25D0__u2444__uFEFF__u2014_(styles, shape.getTextFrame().getTextStyle());
         }
      }
      return (com.spire.presentation.TextStyle[])sprovja.spr_u2509__u2444__uFEFF__u2014_(styles, com.spire.presentation.TextStyle.class);
   }

   private sprphja spr_u25CD__u253F_/* $VF was: spr◍┿ */(Shape[] prototypes, float width, float height) {
      float left = 0.0F;
      float top = 0.0F;
      float right = 0.0F;
      float bottom = 0.0F;
      sprxbca[] protoFrames = null;
      if (width < 1.0F) width = 1.0F;
      if (height < 1.0F) height = 1.0F;
      float[] lm = new float[] { left };
      float[] tm = new float[] { top };
      float[] rm = new float[] { right };
      float[] bm = new float[] { bottom };
      sprxbca[][] protoFrameRef = new sprxbca[][] { protoFrames };
      sprgeja frame = this.spr_u2046__u2540_(0.0F, 0.0F, width, height, prototypes, lm, tm, rm, bm, protoFrameRef);
      left = lm[0];
      top = tm[0];
      right = rm[0];
      bottom = bm[0];
      protoFrames = protoFrameRef[0];
      if (frame.spr_u222B__u00AC_() < 1.0F) frame.spr_u2339__u00AC_(1.0F);
      if (frame.spr_u2525__uFEFF__u2014_() < 1.0F) frame.spr_u2581__u2539_(1.0F);
      double targetRatio = (double)width / (double)height;
      double scale = 1.0;
      double previousRatio = (double)frame.spr_u222B__u00AC_() / (double)frame.spr_u2525__uFEFF__u2014_();
      double ratioStep = targetRatio / previousRatio;
      ratioStep *= ratioStep;
      do {
         float candidateWidth = (float)((double)width * scale);
         float candidateHeight = (float)((double)height / scale);
         lm[0] = left;
         tm[0] = top;
         rm[0] = right;
         bm[0] = bottom;
         protoFrameRef[0] = protoFrames;
         frame = this.spr_u2046__u2540_(0.0F, 0.0F, candidateWidth, candidateHeight, prototypes, lm, tm, rm, bm, protoFrameRef);
         left = lm[0];
         top = tm[0];
         right = rm[0];
         bottom = bm[0];
         protoFrames = protoFrameRef[0];
         double currentRatio = (double)frame.spr_u222B__u00AC_() / (double)frame.spr_u2525__uFEFF__u2014_();
         if (Math.abs(currentRatio - targetRatio) < 1.0E-4) {
            float correction = width / frame.spr_u222B__u00AC_() + 0.001F;
            return new sprphja(candidateWidth * correction, candidateHeight * correction);
         }
         if (currentRatio < targetRatio && previousRatio > targetRatio || currentRatio > targetRatio && previousRatio < targetRatio) {
            ratioStep = 1.0 / Math.sqrt(ratioStep);
         }
         previousRatio = currentRatio;
      } while (!sprssja.spr_u2544__u233C__uFEFF__u2014_(scale *= ratioStep) && scale != 0.0);
      throw new IllegalStateException(sprfcs.spr_u2156__u201C_("1\u000e\u0001\u0018\u0014\u0005\u0007\u0014\u0001\u0004D\u0005\u0016\u0012\u000b\u0012"));
   }

   private sprgeja spr_u2046__u2540_(float x, float y, float width, float height, Shape[] prototypes, float[] lm, float[] tm, float[] rm, float[] bm, sprxbca[][] protoFrames) {
      lm[0] = (float)this.spr_u201C_.spr_u203C_;
      tm[0] = (float)this.spr_u201C_.spr_u222B_;
      rm[0] = (float)this.spr_u201C_.spr_u2030_;
      bm[0] = (float)this.spr_u201C_.spr_u2328_;
      protoFrames[0] = prototypes.length == 0 ? null : new sprxbca[prototypes.length];
      for (int i = 0; i < prototypes.length; i++) {
         sprenr prototype = (sprenr)spresca.spr_u2527__u2158_(prototypes[i], sprenr.class);
         if (prototype != null && prototype.spr_u201C_ != null) {
            protoFrames[0][i] = prototype.spr_u201C_;
            if (Float.isNaN(lm[0])) lm[0] = (float)prototype.spr_u201C_.spr_u203C_;
            if (Float.isNaN(tm[0])) tm[0] = (float)prototype.spr_u201C_.spr_u222B_;
            if (Float.isNaN(rm[0])) rm[0] = (float)prototype.spr_u201C_.spr_u2030_;
            if (Float.isNaN(bm[0])) bm[0] = (float)prototype.spr_u201C_.spr_u2328_;
         }
      }
      if (Float.isNaN(lm[0] + tm[0] + rm[0] + bm[0])) {
         if (Float.isNaN(lm[0])) lm[0] = 7.2F;
         if (Float.isNaN(tm[0])) tm[0] = 3.6F;
         if (Float.isNaN(rm[0])) rm[0] = 7.2F;
         if (Float.isNaN(bm[0])) bm[0] = 3.6F;
      }
      sprepr geometry = super.spr_u2031_;
      if (geometry.spr_u2584__u253D_() == ShapeType.NONE) {
         for (int i = 0; i < prototypes.length; i++) {
            ShapeNode prototype = (ShapeNode)spresca.spr_u2527__u2158_(prototypes[i], ShapeNode.class);
            if (prototype != null && prototype.spr_u2031_.spr_u2584__u253D_() != ShapeType.NONE) {
               geometry = prototype.spr_u2031_;
               break;
            }
         }
      }
      return geometry.spr_u251F__u253D_((Shape)this, x, y, width, height);
   }

   @Override
   public void spr_u2508__u253F_/* $VF was: spr┈┿ */(sprgoca sprgoca, spragp spragp) throws Exception {
      super.spr_u2508__u253F_/* $VF was: spr┈┿ */(sprgoca, spragp);
      if (this.spr_u201C_ != null && this.spr_u201C_.spr_u222D_ != null) {
         this.spr_u201C_.spr_u222D_.spr_u252D__u3028_/* $VF was: spr┭〨 */(this.spr_u3004__u253F_/* $VF was: spr〄┿ */());
      }
   }

   @Override
   public String spr_u2242__u253F_/* $VF was: spr≂┿ */() {
      return this.spr_u201C_ != null ? this.spr_u201C_.spr_u2242__u253F_/* $VF was: spr≂┿ */() : "";
   }

      public sprenr(com.spire.presentation.ActiveSlide arg0, com.spire.presentation.packages.sprfyy arg1) throws java.lang.Exception {
      java.lang.String recoveredValue0 = "http://schemas.openxmlformats.org/presentationml/2006/main";
      super((com.spire.presentation.ActiveSlide)(arg0));
      com.spire.presentation.ShapeLocking recoveredValue2 = new com.spire.presentation.ShapeLocking();
      this.spr_u2031_ = recoveredValue2;
      com.spire.presentation.drawing.ExtensionList recoveredValue4 = new com.spire.presentation.drawing.ExtensionList();
      this.spr_u00AE_ = recoveredValue4;
      this.spr_u00B6_ = ((0 & 1) != 0);
      com.spire.presentation.drawing.ExtensionList recoveredValue6 = new com.spire.presentation.drawing.ExtensionList();
      this.spr_u2026_ = recoveredValue6;
      com.spire.presentation.drawing.ExtensionList recoveredValue8 = new com.spire.presentation.drawing.ExtensionList();
      this.spr_u2019_ = recoveredValue8;
      this.spr_u201D_ = ((0 & 1) != 0);
      this.spr_u2020_ = ((0 & 1) != 0);
      this.spr_u2022_ = ((0 & 1) != 0);
      this.spr_u2018_ = ((0 & 1) != 0);
      this.spr_u2122_ = ((0 & 1) != 0);
      java.lang.String recoveredValue9 = recoveredValue0;
      java.lang.String recoveredValue10 = "http://schemas.openxmlformats.org/drawingml/2006/main";
      java.lang.String recoveredValue11 = recoveredValue10;
      java.lang.String recoveredValue12 = "http://schemas.microsoft.com/office/drawing/2008/diagram";
      java.lang.String recoveredValue13 = ((com.spire.presentation.packages.sprfyy)(arg1)).spr_u25A0__u250E_();
      boolean recoveredValue14 = ((java.lang.String)(recoveredValue12)).equals((java.lang.Object)(recoveredValue13));
      java.lang.String recoveredValue22;
      joinrecoveredValue15: {
if ((recoveredValue14 ? 1 : 0) == 0) {
         recoveredValue22 = (java.lang.String)(recoveredValue9);
         break joinrecoveredValue15;
      } else {
         java.lang.String recoveredValue17 = ((com.spire.presentation.packages.sprfyy)(arg1)).spr_u25A0__u250E_();
         java.lang.String recoveredValue18 = recoveredValue17;
         java.lang.String recoveredValue19 = "modelId";
         java.lang.String recoveredValue20 = ((com.spire.presentation.packages.sprfyy)(arg1)).spr_u251B__u253B_((java.lang.String)(recoveredValue19));
         this.spr_u2021_ = recoveredValue20;
         recoveredValue22 = (java.lang.String)(recoveredValue18);
         break joinrecoveredValue15;
      }
      }
      java.lang.String recoveredValue23 = "http://schemas.openxmlformats.org/drawingml/2006/chartDrawing";
      java.lang.String recoveredValue24 = ((com.spire.presentation.packages.sprfyy)(arg1)).spr_u25A0__u250E_();
      boolean recoveredValue25 = ((java.lang.String)(recoveredValue23)).equals((java.lang.Object)(recoveredValue24));
      java.lang.String recoveredValue31;
      joinrecoveredValue26: {
if ((recoveredValue25 ? 1 : 0) == 0) {
         recoveredValue31 = (java.lang.String)(recoveredValue22);
         break joinrecoveredValue26;
      } else {
         java.lang.String recoveredValue28 = ((com.spire.presentation.packages.sprfyy)(arg1)).spr_u25A0__u250E_();
         java.lang.String recoveredValue29 = recoveredValue28;
         recoveredValue31 = (java.lang.String)(recoveredValue29);
         break joinrecoveredValue26;
      }
      }
      ((com.spire.presentation.Shape)(this)).spr_uFE3B_ = arg1;
      com.spire.presentation.packages.sprecz recoveredValue32 = ((com.spire.presentation.packages.sprfyy)(arg1)).spr_u2541__u2591_();
      com.spire.presentation.packages.sprecz recoveredValue33 = recoveredValue32;
      boolean recoveredValue34 = ((com.spire.presentation.packages.sprfyy)(arg1)).spr_u21A0__u2591_();
      this.spr_u201D_ = recoveredValue34;
      java.lang.String recoveredValue35 = "xfrm";
      com.spire.presentation.packages.sprhfr recoveredValue36 = ((com.spire.presentation.packages.sprecz)(recoveredValue33)).spr_u2120__u253A_((java.lang.String)(recoveredValue35), (java.lang.String)(recoveredValue11));
      com.spire.presentation.packages.sprhfr recoveredValue37 = recoveredValue36;
      joinrecoveredValue38: {
if (recoveredValue36 == null) {
         com.spire.presentation.packages.sprnpz recoveredValue40 = new com.spire.presentation.packages.sprnpz();
         ((com.spire.presentation.Shape)(this)).spr_u00B6_ = recoveredValue40;
         
         break joinrecoveredValue38;
      } else {
         com.spire.presentation.packages.sprnpz recoveredValue43 = new com.spire.presentation.packages.sprnpz((com.spire.presentation.packages.sprhfr)(recoveredValue37));
         ((com.spire.presentation.Shape)(this)).spr_u00B6_ = recoveredValue43;
         
         break joinrecoveredValue38;
      }
      }
      com.spire.presentation.packages.sprepr recoveredValue46 = new com.spire.presentation.packages.sprepr();
      ((com.spire.presentation.ShapeNode)(this)).spr_u2031_ = recoveredValue46;
      java.lang.String recoveredValue47 = "ln";
      com.spire.presentation.packages.sprepr recoveredValue48 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
      ((com.spire.presentation.packages.sprepr)(recoveredValue48)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue33));
      com.spire.presentation.drawing.FillFormat recoveredValue50 = new com.spire.presentation.drawing.FillFormat((com.spire.presentation.ISlideComponent)(this));
      ((com.spire.presentation.Shape)(this)).spr_u233B_ = recoveredValue50;
      com.spire.presentation.drawing.FillFormat recoveredValue51 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
      ((com.spire.presentation.drawing.FillFormat)(recoveredValue51)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue33));
      com.spire.presentation.packages.sprhfr recoveredValue52 = ((com.spire.presentation.packages.sprecz)(recoveredValue33)).spr_u2120__u253A_((java.lang.String)(recoveredValue47), (java.lang.String)(recoveredValue11));
      com.spire.presentation.packages.sprhfr recoveredValue53 = recoveredValue52;
      joinrecoveredValue54: {
if (recoveredValue52 == null) {
         
         break joinrecoveredValue54;
      } else {
         com.spire.presentation.TextLineFormat recoveredValue56 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
         ((com.spire.presentation.TextLineFormat)(recoveredValue56)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue53));
         
         break joinrecoveredValue54;
      }
      }
      java.lang.String recoveredValue58 = "spPr";
      java.lang.String recoveredValue59 = ((com.spire.presentation.packages.sprecz)(recoveredValue33)).spr_u25A7__u253B_();
      boolean recoveredValue60 = ((java.lang.String)(recoveredValue58)).equals((java.lang.Object)(recoveredValue59));
      joinrecoveredValue61: {
if ((recoveredValue60 ? 1 : 0) == 0) {
         
         break joinrecoveredValue61;
      } else {
         boolean recoveredValue63 = ((com.spire.presentation.packages.sprecz)(recoveredValue33)).spr_u250A__u2013_();
         if ((recoveredValue63 ? 1 : 0) != 0) {
            
            break joinrecoveredValue61;
         } else {
            java.lang.String[] recoveredValue65 = new java.lang.String[3];
            java.lang.String[] recoveredValue66 = recoveredValue65;
            java.lang.String recoveredValue67 = "custGeom";
            ((java.lang.Object[])(recoveredValue66))[0] = recoveredValue67;
            java.lang.String recoveredValue68 = "prstGeom";
            ((java.lang.Object[])(recoveredValue66))[1] = recoveredValue68;
            java.lang.String recoveredValue69 = "fillRect";
            ((java.lang.Object[])(recoveredValue66))[2] = recoveredValue69;
            java.lang.Object recoveredValue70 = null;
            com.spire.presentation.packages.sprtdz recoveredValue71 = ((com.spire.presentation.packages.sprfyy)(arg1)).spr_u2155__u2591_();
            com.spire.presentation.packages.sprhfr recoveredValue82;
            joinrecoveredValue72: {
      if (recoveredValue71 == null) {
               recoveredValue82 = (com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue70));
               break joinrecoveredValue72;
            } else {
               com.spire.presentation.packages.sprtdz recoveredValue74 = ((com.spire.presentation.packages.sprfyy)(arg1)).spr_u2155__u2591_();
               com.spire.presentation.packages.sprbgz recoveredValue75 = ((com.spire.presentation.packages.sprtdz)(recoveredValue74)).spr_u25A5__u2590_();
               if (recoveredValue75 == null) {
                  recoveredValue82 = (com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue70));
                  break joinrecoveredValue72;
               } else {
                  com.spire.presentation.packages.sprtdz recoveredValue77 = ((com.spire.presentation.packages.sprfyy)(arg1)).spr_u2155__u2591_();
                  com.spire.presentation.packages.sprbgz recoveredValue78 = ((com.spire.presentation.packages.sprtdz)(recoveredValue77)).spr_u25A5__u2590_();
                  com.spire.presentation.packages.sprhfr recoveredValue79 = ((com.spire.presentation.packages.sprbgz)(recoveredValue78)).spr_uFEFF__u2014__u253F_();
                  com.spire.presentation.packages.sprhfr recoveredValue80 = recoveredValue79;
                  recoveredValue82 = (com.spire.presentation.packages.sprhfr)(recoveredValue80);
                  break joinrecoveredValue72;
               }
            }
            }
            java.lang.String[] recoveredValue83 = com.spire.presentation.drawing.FillFormat.spr_u2019_;
            com.spire.presentation.packages.sprhfr recoveredValue84 = ((com.spire.presentation.packages.sprecz)(recoveredValue33)).spr_u2501__u253B_((java.lang.String[])(recoveredValue83), (java.lang.String)(recoveredValue11));
            com.spire.presentation.packages.sprhfr recoveredValue85 = recoveredValue84;
            com.spire.presentation.packages.sprhfr recoveredValue86 = ((com.spire.presentation.packages.sprecz)(recoveredValue33)).spr_u2501__u253B_((java.lang.String[])(recoveredValue66), (java.lang.String)(recoveredValue11));
            if (recoveredValue86 != null) {
               com.spire.presentation.TextLineFormat recoveredValue87 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
               boolean recoveredValue88 = ((com.spire.presentation.TextLineFormat)(recoveredValue87)).spr_u2512__u3028_();
               joinrecoveredValue89: {
         if ((recoveredValue88 ? 1 : 0) == 0) {
                  
                  break joinrecoveredValue89;
               } else {
                  com.spire.presentation.TextLineFormat recoveredValue91 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
                  ((com.spire.presentation.TextLineFormat)(recoveredValue91)).spr_u2557__u3028_((boolean)(((0 & 1) != 0)));
                  
                  break joinrecoveredValue89;
               }
               }
               
               break joinrecoveredValue61;
            } else {
               if (recoveredValue82 != null) {
                  com.spire.presentation.TextLineFormat recoveredValue94 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
                  boolean recoveredValue95 = ((com.spire.presentation.TextLineFormat)(recoveredValue94)).spr_u2512__u3028_();
                  joinrecoveredValue96: {
            if ((recoveredValue95 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue96;
                  } else {
                     com.spire.presentation.TextLineFormat recoveredValue98 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
                     ((com.spire.presentation.TextLineFormat)(recoveredValue98)).spr_u2557__u3028_((boolean)(((0 & 1) != 0)));
                     
                     break joinrecoveredValue96;
                  }
                  }
                  
                  break joinrecoveredValue61;
               } else {
                  if (recoveredValue53 != null) {
                     if (recoveredValue53 != null) {
                        com.spire.presentation.drawing.FillFormat recoveredValue101 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
                        com.spire.presentation.drawing.FillFormatType recoveredValue102 = com.spire.presentation.drawing.FillFormatType.NONE;
                        ((com.spire.presentation.drawing.FillFormat)(recoveredValue101)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue102));
                        com.spire.presentation.TextLineFormat recoveredValue103 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
                        ((com.spire.presentation.TextLineFormat)(recoveredValue103)).spr_u2557__u3028_((boolean)(((1 & 1) != 0)));
                        
                        break joinrecoveredValue61;
                     } else {
                        if (recoveredValue85 == null) {
                           com.spire.presentation.TextLineFormat recoveredValue105 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
                           boolean recoveredValue106 = ((com.spire.presentation.TextLineFormat)(recoveredValue105)).spr_u2512__u3028_();
                           joinrecoveredValue107: {
                     if ((recoveredValue106 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue107;
                           } else {
                              com.spire.presentation.TextLineFormat recoveredValue109 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
                              ((com.spire.presentation.TextLineFormat)(recoveredValue109)).spr_u2557__u3028_((boolean)(((0 & 1) != 0)));
                              
                              break joinrecoveredValue107;
                           }
                           }
                           
                           break joinrecoveredValue61;
                        } else {
                           java.lang.String recoveredValue112 = "blipFill";
                           java.lang.String recoveredValue113 = ((com.spire.presentation.packages.sprhfr)(recoveredValue85)).spr_u25A7__u253B_();
                           boolean recoveredValue114 = ((java.lang.String)(recoveredValue112)).equals((java.lang.Object)(recoveredValue113));
                           if ((recoveredValue114 ? 1 : 0) != 0) {
                              com.spire.presentation.TextLineFormat recoveredValue115 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
                              boolean recoveredValue116 = ((com.spire.presentation.TextLineFormat)(recoveredValue115)).spr_u2512__u3028_();
                              joinrecoveredValue117: {
                        if ((recoveredValue116 ? 1 : 0) == 0) {
                                 
                                 break joinrecoveredValue117;
                              } else {
                                 com.spire.presentation.TextLineFormat recoveredValue119 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
                                 ((com.spire.presentation.TextLineFormat)(recoveredValue119)).spr_u2557__u3028_((boolean)(((0 & 1) != 0)));
                                 
                                 break joinrecoveredValue117;
                              }
                              }
                              
                              break joinrecoveredValue61;
                           } else {
                              com.spire.presentation.drawing.FillFormat recoveredValue122 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
                              com.spire.presentation.drawing.FillFormatType recoveredValue123 = com.spire.presentation.drawing.FillFormatType.NONE;
                              ((com.spire.presentation.drawing.FillFormat)(recoveredValue122)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue123));
                              com.spire.presentation.TextLineFormat recoveredValue124 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
                              ((com.spire.presentation.TextLineFormat)(recoveredValue124)).spr_u2557__u3028_((boolean)(((1 & 1) != 0)));
                              
                              break joinrecoveredValue61;
                           }
                        }
                     }
                  } else {
                     if (recoveredValue85 == null) {
                        com.spire.presentation.drawing.FillFormat recoveredValue126 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
                        com.spire.presentation.drawing.FillFormatType recoveredValue127 = com.spire.presentation.drawing.FillFormatType.NONE;
                        ((com.spire.presentation.drawing.FillFormat)(recoveredValue126)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue127));
                        com.spire.presentation.TextLineFormat recoveredValue128 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
                        ((com.spire.presentation.TextLineFormat)(recoveredValue128)).spr_u2557__u3028_((boolean)(((1 & 1) != 0)));
                        
                        break joinrecoveredValue61;
                     } else {
                        if (recoveredValue53 != null) {
                           com.spire.presentation.drawing.FillFormat recoveredValue130 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
                           com.spire.presentation.drawing.FillFormatType recoveredValue131 = com.spire.presentation.drawing.FillFormatType.NONE;
                           ((com.spire.presentation.drawing.FillFormat)(recoveredValue130)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue131));
                           com.spire.presentation.TextLineFormat recoveredValue132 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
                           ((com.spire.presentation.TextLineFormat)(recoveredValue132)).spr_u2557__u3028_((boolean)(((1 & 1) != 0)));
                           
                           break joinrecoveredValue61;
                        } else {
                           if (recoveredValue85 == null) {
                              com.spire.presentation.TextLineFormat recoveredValue134 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
                              boolean recoveredValue135 = ((com.spire.presentation.TextLineFormat)(recoveredValue134)).spr_u2512__u3028_();
                              joinrecoveredValue136: {
                        if ((recoveredValue135 ? 1 : 0) == 0) {
                                 
                                 break joinrecoveredValue136;
                              } else {
                                 com.spire.presentation.TextLineFormat recoveredValue138 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
                                 ((com.spire.presentation.TextLineFormat)(recoveredValue138)).spr_u2557__u3028_((boolean)(((0 & 1) != 0)));
                                 
                                 break joinrecoveredValue136;
                              }
                              }
                              
                              break joinrecoveredValue61;
                           } else {
                              java.lang.String recoveredValue141 = "blipFill";
                              java.lang.String recoveredValue142 = ((com.spire.presentation.packages.sprhfr)(recoveredValue85)).spr_u25A7__u253B_();
                              boolean recoveredValue143 = ((java.lang.String)(recoveredValue141)).equals((java.lang.Object)(recoveredValue142));
                              if ((recoveredValue143 ? 1 : 0) != 0) {
                                 com.spire.presentation.TextLineFormat recoveredValue144 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
                                 boolean recoveredValue145 = ((com.spire.presentation.TextLineFormat)(recoveredValue144)).spr_u2512__u3028_();
                                 joinrecoveredValue146: {
                           if ((recoveredValue145 ? 1 : 0) == 0) {
                                    
                                    break joinrecoveredValue146;
                                 } else {
                                    com.spire.presentation.TextLineFormat recoveredValue148 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
                                    ((com.spire.presentation.TextLineFormat)(recoveredValue148)).spr_u2557__u3028_((boolean)(((0 & 1) != 0)));
                                    
                                    break joinrecoveredValue146;
                                 }
                                 }
                                 
                                 break joinrecoveredValue61;
                              } else {
                                 com.spire.presentation.drawing.FillFormat recoveredValue151 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
                                 com.spire.presentation.drawing.FillFormatType recoveredValue152 = com.spire.presentation.drawing.FillFormatType.NONE;
                                 ((com.spire.presentation.drawing.FillFormat)(recoveredValue151)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue152));
                                 com.spire.presentation.TextLineFormat recoveredValue153 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
                                 ((com.spire.presentation.TextLineFormat)(recoveredValue153)).spr_u2557__u3028_((boolean)(((1 & 1) != 0)));
                                 
                                 break joinrecoveredValue61;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
      }
      com.spire.presentation.drawing.EffectDag recoveredValue155 = ((com.spire.presentation.Shape)(this)).spr_u203C_;
      ((com.spire.presentation.drawing.EffectDag)(recoveredValue155)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue33));
      java.lang.String recoveredValue156 = "http://schemas.microsoft.com/office/drawing/2008/diagram";
      com.spire.presentation.drawing.FormatThreeD recoveredValue157 = ((com.spire.presentation.Shape)(this)).spr_u2018_;
      ((com.spire.presentation.drawing.FormatThreeD)(recoveredValue157)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue33));
      com.spire.presentation.drawing.ExtensionList recoveredValue158 = ((com.spire.presentation.packages.sprenr)(this)).spr_u2026_;
      ((com.spire.presentation.drawing.ExtensionList)(recoveredValue158)).spr_u25A5__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue33), (java.lang.String)(recoveredValue11));
      java.lang.String recoveredValue159 = ((com.spire.presentation.packages.sprfyy)(arg1)).spr_u25A0__u250E_();
      boolean recoveredValue160 = ((java.lang.String)(recoveredValue156)).equals((java.lang.Object)(recoveredValue159));
      joinrecoveredValue161: {
if ((recoveredValue160 ? 1 : 0) != 0) {
         
         break joinrecoveredValue161;
      } else {
         com.spire.presentation.packages.sprtdz recoveredValue163 = ((com.spire.presentation.packages.sprfyy)(arg1)).spr_u2155__u2591_();
         com.spire.presentation.packages.sprtdz recoveredValue164 = recoveredValue163;
         java.lang.String recoveredValue165 = "cNvSpPr";
         ((com.spire.presentation.packages.sprenr)(this)).spr_u06E9__u253F_((com.spire.presentation.packages.sprpvy)(recoveredValue164));
         com.spire.presentation.packages.sprhfr recoveredValue166 = ((com.spire.presentation.packages.sprtdz)(recoveredValue164)).spr_u2120__u253A_((java.lang.String)(recoveredValue165), (java.lang.String)(recoveredValue31));
         com.spire.presentation.packages.sprhfr recoveredValue167 = recoveredValue166;
         com.spire.presentation.ShapeLocking recoveredValue168 = ((com.spire.presentation.packages.sprenr)(this)).spr_u2031_;
         ((com.spire.presentation.ShapeLocking)(recoveredValue168)).spr_u2031_ = this;
         com.spire.presentation.ShapeLocking recoveredValue169 = ((com.spire.presentation.packages.sprenr)(this)).spr_u2031_;
         java.lang.String recoveredValue170 = "spLocks";
         ((com.spire.presentation.ShapeLocking)(recoveredValue169)).spr_u2587__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue167), (java.lang.String)(recoveredValue170), (java.lang.String)(recoveredValue11));
         com.spire.presentation.drawing.ExtensionList recoveredValue171 = ((com.spire.presentation.packages.sprenr)(this)).spr_u00AE_;
         ((com.spire.presentation.drawing.ExtensionList)(recoveredValue171)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue167));
         java.lang.String recoveredValue172 = "txBox";
         java.lang.String recoveredValue173 = "";
         boolean recoveredValue174 = ((com.spire.presentation.packages.sprhfr)(recoveredValue167)).spr_u00AE__u253C_((java.lang.String)(recoveredValue172), (java.lang.String)(recoveredValue173), (boolean)(((0 & 1) != 0)));
         this.spr_u00B6_ = recoveredValue174;
         
         break joinrecoveredValue161;
      }
      }
      java.lang.String recoveredValue176 = "txBody";
      java.lang.String recoveredValue177 = "style";
      com.spire.presentation.ShapeStyleEx recoveredValue178 = com.spire.presentation.ShapeStyleEx.spr_u2538__u3028_((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprhfr)(arg1), (java.lang.String)(recoveredValue177), (java.lang.String)(recoveredValue31));
      ((com.spire.presentation.ShapeNode)(this)).spr_u203C_ = recoveredValue178;
      com.spire.presentation.packages.sprxbca recoveredValue179 = com.spire.presentation.packages.sprxbca.spr_u2538__u3028_((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprhfr)(arg1), (java.lang.String)(recoveredValue176), (java.lang.String)(recoveredValue31));
      this.spr_u201C_ = recoveredValue179;
      com.spire.presentation.drawing.ExtensionList recoveredValue180 = ((com.spire.presentation.packages.sprenr)(this)).spr_u2019_;
      com.spire.presentation.packages.sprhfr recoveredValue181 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
      ((com.spire.presentation.drawing.ExtensionList)(recoveredValue180)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue181));
      long recoveredValue182 = ((com.spire.presentation.packages.sprenr)(this)).spr_u201D_();
      ((com.spire.presentation.Shape)(this)).spr_uFE3C_ = recoveredValue182;
      return;
   }


      public void spr_u215A__u253F_(com.spire.presentation.packages.sprokz arg0, com.spire.presentation.packages.sprokz arg1, com.spire.presentation.packages.sprcjz arg2, com.spire.presentation.packages.sprzmz arg3) throws java.lang.Exception {
      super.spr_u215A__u253F_((com.spire.presentation.packages.sprokz)(arg0), (com.spire.presentation.packages.sprokz)(arg1), (com.spire.presentation.packages.sprcjz)(arg2), (com.spire.presentation.packages.sprzmz)(arg3));
      if (arg0 == null) {
         return;
      } else {
         com.spire.presentation.ITextFrameProperties recoveredValue0 = ((com.spire.presentation.packages.sprenr)(this)).getTextFrame();
         java.lang.Class recoveredValue1 = com.spire.presentation.packages.sprxbca.class;
         java.lang.Object recoveredValue2 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue0), (java.lang.Class)(recoveredValue1));
         com.spire.presentation.packages.sprxbca recoveredValue3 = (com.spire.presentation.packages.sprxbca)((java.lang.Object)(recoveredValue2));
         ((com.spire.presentation.packages.sprxbca)(recoveredValue3)).spr_u2510__u3028_((com.spire.presentation.packages.sprzmz)(arg3), (com.spire.presentation.packages.sprokz)(arg0), (com.spire.presentation.packages.sprokz)(arg1));
         return;
      }
   }


   private void spr_uFE3B__u2540_(com.spire.presentation.packages.sprmsca arg0, float arg1, float arg2, float arg3, float arg4) {
      float recoveredValue0 = 6.133999824523926F;
      tryExitrecoveredValue1: {
try {
         com.spire.presentation.packages.sprnpz recoveredValue2 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
         com.spire.presentation.packages.sprxbca recoveredValue3 = ((com.spire.presentation.packages.sprenr)(this)).spr_u201C_;
         com.spire.presentation.packages.sprphja recoveredValue4 = ((com.spire.presentation.packages.sprxbca)(recoveredValue3)).spr_u2339__u3180_();
         float recoveredValue5 = ((com.spire.presentation.packages.sprphja)(recoveredValue4)).spr_u222B__u00AC_();
         float recoveredValue6 = (recoveredValue5 + arg2);
         float recoveredValue7 = (recoveredValue6 + arg1);
         float recoveredValue8 = (recoveredValue7 + recoveredValue0);
         ((com.spire.presentation.packages.sprnpz)(recoveredValue2)).spr_u2339__u00AC_((float)(recoveredValue8));
         com.spire.presentation.packages.sprnpz recoveredValue9 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
         com.spire.presentation.packages.sprxbca recoveredValue10 = ((com.spire.presentation.packages.sprenr)(this)).spr_u201C_;
         com.spire.presentation.packages.sprphja recoveredValue11 = ((com.spire.presentation.packages.sprxbca)(recoveredValue10)).spr_u2339__u3180_();
         float recoveredValue12 = ((com.spire.presentation.packages.sprphja)(recoveredValue11)).spr_u2525__uFEFF__u2014_();
         float recoveredValue13 = (recoveredValue12 + arg3);
         float recoveredValue14 = (recoveredValue13 + arg4);
         float recoveredValue15 = (recoveredValue14 + recoveredValue0);
         ((com.spire.presentation.packages.sprnpz)(recoveredValue9)).spr_u2581__u2539_((float)(recoveredValue15));
         
         break tryExitrecoveredValue1;
      } catch (java.lang.Exception recoveredValue17) {
         ((java.lang.Exception)(recoveredValue17)).printStackTrace();
         com.spire.presentation.packages.sprhfr recoveredValue18 = ((com.spire.presentation.Shape)(arg0)).spr_uFE3B_;
         com.spire.presentation.packages.sprvpz recoveredValue19 = (com.spire.presentation.packages.sprvpz)((java.lang.Object)(recoveredValue18));
         com.spire.presentation.packages.sprecz recoveredValue20 = ((com.spire.presentation.packages.sprvpz)(recoveredValue19)).spr_u2541__u2591_();
         com.spire.presentation.packages.sprecz recoveredValue21 = recoveredValue20;
         com.spire.presentation.packages.sprnpz recoveredValue22 = ((com.spire.presentation.Shape)(arg0)).spr_u00B6_;
         com.spire.presentation.packages.sprnpz recoveredValue23 = ((com.spire.presentation.Shape)(arg0)).spr_u00B6_;
         float recoveredValue24 = ((com.spire.presentation.packages.sprnpz)(recoveredValue23)).spr_u3181_();
         com.spire.presentation.packages.sprnpz recoveredValue25 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
         float recoveredValue26 = ((com.spire.presentation.packages.sprnpz)(recoveredValue25)).spr_u3181_();
         float recoveredValue27 = (recoveredValue24 - recoveredValue26);
         com.spire.presentation.packages.sprnpz recoveredValue28 = ((com.spire.presentation.Shape)(arg0)).spr_u00B6_;
         float recoveredValue29 = ((com.spire.presentation.packages.sprnpz)(recoveredValue28)).spr_u2525__uFEFF__u2014_();
         float recoveredValue30 = (recoveredValue27 + recoveredValue29);
         com.spire.presentation.packages.sprnpz recoveredValue31 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
         float recoveredValue32 = ((com.spire.presentation.packages.sprnpz)(recoveredValue31)).spr_u2525__uFEFF__u2014_();
         float recoveredValue33 = (recoveredValue32 / 2.0F);
         float recoveredValue34 = (recoveredValue30 - recoveredValue33);
         ((com.spire.presentation.packages.sprnpz)(recoveredValue22)).spr_u2581__u2539_((float)(recoveredValue34));
         com.spire.presentation.packages.sprnpz recoveredValue35 = ((com.spire.presentation.Shape)(arg0)).spr_u00B6_;
         com.spire.presentation.packages.sprnpz recoveredValue36 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
         float recoveredValue37 = ((com.spire.presentation.packages.sprnpz)(recoveredValue36)).spr_u3181_();
         com.spire.presentation.packages.sprnpz recoveredValue38 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
         float recoveredValue39 = ((com.spire.presentation.packages.sprnpz)(recoveredValue38)).spr_u2525__uFEFF__u2014_();
         float recoveredValue40 = (recoveredValue39 / 2.0F);
         float recoveredValue41 = (recoveredValue37 + recoveredValue40);
         ((com.spire.presentation.packages.sprnpz)(recoveredValue35)).spr_u2514__u253F_((float)(recoveredValue41));
         try {
            com.spire.presentation.packages.sprnpz recoveredValue42 = ((com.spire.presentation.Shape)(arg0)).spr_u00B6_;
            java.lang.String recoveredValue43 = "xfrm";
            ((com.spire.presentation.packages.sprnpz)(recoveredValue42)).spr_u2153__u253B_((com.spire.presentation.packages.sprhfr)(recoveredValue21), (java.lang.String)(recoveredValue43));
            return;
         } catch (java.lang.IllegalAccessException recoveredValue44) {
            ((java.lang.IllegalAccessException)(recoveredValue44)).printStackTrace();
            return;
         } catch (java.lang.InstantiationException recoveredValue45) {
            ((java.lang.InstantiationException)(recoveredValue45)).printStackTrace();
            return;
         } catch (java.lang.reflect.InvocationTargetException recoveredValue46) {
            ((java.lang.reflect.InvocationTargetException)(recoveredValue46)).printStackTrace();
            return;
         }
      }
      }
      com.spire.presentation.packages.sprhfr recoveredValue47 = ((com.spire.presentation.Shape)(arg0)).spr_uFE3B_;
      com.spire.presentation.packages.sprvpz recoveredValue48 = (com.spire.presentation.packages.sprvpz)((java.lang.Object)(recoveredValue47));
      com.spire.presentation.packages.sprecz recoveredValue49 = ((com.spire.presentation.packages.sprvpz)(recoveredValue48)).spr_u2541__u2591_();
      com.spire.presentation.packages.sprecz recoveredValue50 = recoveredValue49;
      com.spire.presentation.packages.sprnpz recoveredValue51 = ((com.spire.presentation.Shape)(arg0)).spr_u00B6_;
      com.spire.presentation.packages.sprnpz recoveredValue52 = ((com.spire.presentation.Shape)(arg0)).spr_u00B6_;
      float recoveredValue53 = ((com.spire.presentation.packages.sprnpz)(recoveredValue52)).spr_u3181_();
      com.spire.presentation.packages.sprnpz recoveredValue54 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
      float recoveredValue55 = ((com.spire.presentation.packages.sprnpz)(recoveredValue54)).spr_u3181_();
      float recoveredValue56 = (recoveredValue53 - recoveredValue55);
      com.spire.presentation.packages.sprnpz recoveredValue57 = ((com.spire.presentation.Shape)(arg0)).spr_u00B6_;
      float recoveredValue58 = ((com.spire.presentation.packages.sprnpz)(recoveredValue57)).spr_u2525__uFEFF__u2014_();
      float recoveredValue59 = (recoveredValue56 + recoveredValue58);
      com.spire.presentation.packages.sprnpz recoveredValue60 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
      float recoveredValue61 = ((com.spire.presentation.packages.sprnpz)(recoveredValue60)).spr_u2525__uFEFF__u2014_();
      float recoveredValue62 = (recoveredValue61 / 2.0F);
      float recoveredValue63 = (recoveredValue59 - recoveredValue62);
      ((com.spire.presentation.packages.sprnpz)(recoveredValue51)).spr_u2581__u2539_((float)(recoveredValue63));
      com.spire.presentation.packages.sprnpz recoveredValue64 = ((com.spire.presentation.Shape)(arg0)).spr_u00B6_;
      com.spire.presentation.packages.sprnpz recoveredValue65 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
      float recoveredValue66 = ((com.spire.presentation.packages.sprnpz)(recoveredValue65)).spr_u3181_();
      com.spire.presentation.packages.sprnpz recoveredValue67 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
      float recoveredValue68 = ((com.spire.presentation.packages.sprnpz)(recoveredValue67)).spr_u2525__uFEFF__u2014_();
      float recoveredValue69 = (recoveredValue68 / 2.0F);
      float recoveredValue70 = (recoveredValue66 + recoveredValue69);
      ((com.spire.presentation.packages.sprnpz)(recoveredValue64)).spr_u2514__u253F_((float)(recoveredValue70));
      try {
         com.spire.presentation.packages.sprnpz recoveredValue71 = ((com.spire.presentation.Shape)(arg0)).spr_u00B6_;
         java.lang.String recoveredValue72 = "xfrm";
         ((com.spire.presentation.packages.sprnpz)(recoveredValue71)).spr_u2153__u253B_((com.spire.presentation.packages.sprhfr)(recoveredValue50), (java.lang.String)(recoveredValue72));
         return;
      } catch (java.lang.IllegalAccessException recoveredValue73) {
         ((java.lang.IllegalAccessException)(recoveredValue73)).printStackTrace();
         return;
      } catch (java.lang.InstantiationException recoveredValue74) {
         ((java.lang.InstantiationException)(recoveredValue74)).printStackTrace();
         return;
      } catch (java.lang.reflect.InvocationTargetException recoveredValue75) {
         ((java.lang.reflect.InvocationTargetException)(recoveredValue75)).printStackTrace();
         return;
      }
   }

   public void spr_u2550__u253F_/* $VF was: spr═┿ */(String s) {
      this.spr_u203C_ = s;
   }

   @Override
   public void setShapeType(ShapeType shapetype) {
      super.spr_u2031_.spr_u2590__u253E_/* $VF was: spr▐┾ */(shapetype);
   }

   @Override
   public void appendTextFrame(String s) throws DocumentEditException {
      if (this.spr_u201C_ == null) {
         this.spr_u201C_ = new sprxbca(this);
      }

      try {
         this.spr_u201C_.getParagraphs().spr_u2511__u00A7_/* $VF was: spr┑§ */(s);
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   private void spr_u25A4__u253E_/* $VF was: spr▤┾ */() throws Exception {
      float left = 0.0F;
      float top = 0.0F;
      float right = 0.0F;
      float bottom = 0.0F;
      GraphicFrame[] frame = new GraphicFrame[1];
      sprgeja[] textRect = new sprgeja[1];
      float[] leftRef = new float[1];
      float[] topRef = new float[1];
      float[] rightRef = new float[1];
      float[] bottomRef = new float[1];
      this.spr_u233C__u253F_/* $VF was: spr⌼┿ */(frame, textRect, leftRef, topRef, rightRef, bottomRef, null);
      left = leftRef[0];
      top = topRef[0];
      right = rightRef[0];
      bottom = bottomRef[0];
      Iterator iterator = this.getParent().getShapes().iterator();
      while (iterator.hasNext()) {
         Object shape = iterator.next();
         if (shape instanceof sprmsca && ((sprmsca)shape).getShapeType() == ShapeType.STRAIGHT_CONNECTOR_1) {
            this.spr_uFE3B__u2540_/* $VF was: spr︻╀ */((sprmsca)shape, left, right, top, bottom);
         }
      }
   }

   @Override
   public FillFormat getDisplayFill() {
      FillFormat fillformat = new FillFormat(this);
      if (this.spr_u233B_.spr_u00B6_ == FillFormatType.UN_DEFINED) {
         if (this.spr_u233B_.getFillType() == FillFormatType.GROUP && this.spr_u00AC_.spr_u2023_.getFill().getFillType() != FillFormatType.UN_DEFINED) {
            fillformat.spr_u2589__u2539_/* $VF was: spr▉┹ */(this.spr_u00AC_.spr_u2023_.getFill());
            return fillformat;
         }

         sprvwq a;
         if ((a = this.spr_u322F__u20E0__u253E_/* $VF was: spr㈯⃠┾ */(this.spr_u203B_)).spr_u2031_ != null && a.spr_u2031_.getFillType() != FillFormatType.UN_DEFINED) {
            fillformat.spr_u2589__u2539_/* $VF was: spr▉┹ */(a.spr_u2031_);
            if (a.spr_u2031_.getFillType() == FillFormatType.SOLID) {
               sprodr sprodr = null;

               FillFormat fillformat2;
               label37: {
                  try {
                     sprodr = a.spr_u2031_.spr_u203C_.spr_u2121__u2547_/* $VF was: spr℡╇ */(this.spr_u203B_, a.spr_u201D_);
                  } catch (Exception exception) {
                     fillformat2 = fillformat;
                     break label37;
                  }

                  fillformat2 = fillformat;
               }

               fillformat2.getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprodr.spr_u224C__u00B6_/* $VF was: spr≌¶ */());
               return fillformat;
            }

            int j;
            if (a.spr_u2031_.getFillType() == FillFormatType.GRADIENT) {
               for (int k = j = 0; k < a.spr_u2031_.getGradient().getGradientStops().getCount(); k = j) {
                  sprodr sprodr = a.spr_u2031_.getGradient().getGradientStops().get(j).getColor().spr_u2532__u2547_/* $VF was: spr┲╇ */(this.spr_u203B_);
                  ColorFormat colorformat = fillformat.getGradient().getGradientStops().get(j).getColor();
                  j++;
                  colorformat.spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprodr.spr_u224C__u00B6_/* $VF was: spr≌¶ */());
               }
            }

            return fillformat;
         }

         Shape[] ashape = this.spr_u2510__u253F_/* $VF was: spr┐┿ */();

         int ax;
         for (int l = ax = 0; l < ashape.length; l = ++ax) {
            FillFormat axx;
            if ((axx = ((sprenr)ashape[ax]).getDisplayFill()).getFillType() != FillFormatType.UN_DEFINED) {
               return axx;
            }
         }
      }

      return this.spr_u233B_;
   }

   public void spr_u3027__u253E_/* $VF was: spr〧┾ */(sprxbca sprxbca) {
      this.spr_u201C_ = sprxbca;
   }

   @Override
   public boolean isTextBox() {
      return this.spr_u00B6_;
   }

   @Override
   public boolean getUseBackgroundFill() {
      return this.spr_u201D_;
   }

   public boolean spr_u2023__u2540_/* $VF was: spr‣╀ */() {
      return this.spr_u2122_;
   }

   @Override
   public void setRoundRadius(float f) {
      if (this.getShapeType() == ShapeType.ROUND_CORNER_RECTANGLE
         || this.getShapeType() == ShapeType.ONE_ROUND_CORNER_RECTANGLE
         || this.getShapeType() == ShapeType.ONE_SNIP_ONE_ROUND_CORNER_RECTANGLE
         || this.getShapeType() == ShapeType.TWO_SAMESIDE_ROUND_CORNER_RECTANGLE
         || this.getShapeType() == ShapeType.TWO_DIAGONAL_ROUND_CORNER_RECTANGLE) {
         this.spr_u258A__u253F_/* $VF was: spr▊┿ */(f);
      }
   }

   public static sprqgp spr_u258B__u253F_/* $VF was: spr▋┿ */(
      GraphicFrame graphicframe, sprgeja sprgeja, float f, float f1, float f2, float f3, VerticalTextType verticaltexttype, float f4
   ) {
      float a;
      if (Float.isNaN(a = graphicframe.getRotation())) {
         a = 0.0F;
      }

      if (!Float.isNaN(f4)) {
         a += f4;
      }

      if (graphicframe.isFlipX() || graphicframe.isFlipY()) {
         float f8;
         GraphicFrame graphicframe1;
         if (graphicframe.isFlipX()) {
            f8 = (graphicframe.getCenterX() - sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) * 2.0F - sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            graphicframe1 = graphicframe;
         } else {
            f8 = 0.0F;
            graphicframe1 = graphicframe;
         }

         sprgeja.spr_u2530__u201C__uFEFF__u2014_/* $VF was: spr┰“﻿— */(
            f8, graphicframe1.isFlipY() ? (graphicframe.getCenterY() - sprgeja.spr_u3181_()) * 2.0F - sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() : 0.0F
         );
      }

      if ((f4 = f4 % 360.0F) < 0.0F) {
         f4 += 360.0F;
      }

      if (f4 >= 135.0F && f4 < 225.0F) {
         sprgeja.spr_u2530__u201C__uFEFF__u2014_/* $VF was: spr┰“﻿— */(
            (graphicframe.getCenterX() - sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) * 2.0F - sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
            (graphicframe.getCenterY() - sprgeja.spr_u3181_()) * 2.0F - sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
         );
      }

      float ax;
      float f7;
      if (verticaltexttype == VerticalTextType.VERTICAL
         || verticaltexttype == VerticalTextType.EAST_ASIAN_VERTICAL
         || verticaltexttype == VerticalTextType.MONGOLIAN_VERTICAL) {
         a += 90.0F;
         ax = sprgeja.spr_u3181_() - graphicframe.getCenterY() + f1;
         f7 = graphicframe.getCenterX() - sprgeja.spr_u2109__u2513_/* $VF was: spr℉┓ */() + f2;
      } else if (verticaltexttype == VerticalTextType.VERTICAL_270) {
         a -= 90.0F;
         ax = graphicframe.getCenterY() - sprgeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() + f3;
         f7 = sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - graphicframe.getCenterX() + f;
      } else {
         ax = sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - graphicframe.getCenterX() + f;
         f7 = sprgeja.spr_u3181_() - graphicframe.getCenterY() + f1;
      }

      sprqgp axx;
      (axx = new sprqgp())
         .spr_u250D__u2520_/* $VF was: spr┍┠ */(graphicframe.isFlipY() ? a + 180.0F : a, new sprsuja(graphicframe.getCenterX(), graphicframe.getCenterY()), 0);
      axx.spr_u2444__u2520_/* $VF was: spr⑄┠ */(graphicframe.getCenterX() + ax, graphicframe.getCenterY() + f7, 0);
      return axx;
   }

   public void spr_u258A__u253F_/* $VF was: spr▊┿ */(float f) {
      float f1 = Math.min(this.getWidth(), this.getHeight());
      int i = f <= f1 / 2.0F ? (int)(f / f1 * 100000.0F) : 50000;
      this.spr_u257C__u2026_/* $VF was: spr╼… */().spr_uFE3C__u253E_/* $VF was: spr︼┾ */()[0].spr_u2525__u2153_/* $VF was: spr┥⅓ */(i);
   }

   @Override
   public ShapeLocking getLocking() {
      return this.spr_u2031_;
   }

   @Override
   public ArrayList<Point2D> getPoints() {
      LinkedHashSet linkedhashset = new LinkedHashSet();

      try {
         GraphicFrame graphicframe = this.spr_u246B__u253F_/* $VF was: spr⑫┿ */(this.spr_u2510__u253F_/* $VF was: spr┐┿ */());
         float a = graphicframe.getLeft();
         float ax = graphicframe.getTop();
         float axx = graphicframe.getWidth();
         float axxx = graphicframe.getHeight();
         sprneca[] asprneca = super.spr_u2031_.spr_u258D__u253E_/* $VF was: spr▍┾ */(this, a, ax, axx, axxx);

         for (int i = 0; i < asprneca.length; i++) {
            sprsuja[] axxxx = asprneca[i].spr_u201D_.spr_u258D__u2515_/* $VF was: spr▍┕ */();
            byte[] abyte = asprneca[i].spr_u201D_.spr_u203B__u2516_/* $VF was: spr※┖ */();
            int j = 0;
            int k = 0;
            int l = j;

            while (l < axxxx.length && k < abyte.length) {
               Point2D point2d = sprsuja.spr_u2544__u232E__uFEFF__u2014_/* $VF was: spr╄⌮﻿— */(axxxx[j]);
               if (linkedhashset.contains(point2d)) {
                  k++;
                  l = ++j;
               } else {
                  if (abyte[k] <= 1) {
                     linkedhashset.add(point2d);
                  } else if (abyte[k] == 3) {
                     k += 2;
                     j += 2;
                     linkedhashset.add(sprsuja.spr_u2544__u232E__uFEFF__u2014_/* $VF was: spr╄⌮﻿— */(axxxx[j]));
                  }

                  l = ++j;
                  k++;
               }
            }
         }
      } catch (Exception exception) {
      }

      ArrayList arraylist = new ArrayList();
      Iterator a;
      Iterator iterator1 = a = linkedhashset.iterator();

      while (iterator1.hasNext()) {
         Point2D point2d1 = (Point2D)a.next();
         iterator1 = a;
         arraylist.add(point2d1);
      }

      return arraylist;
   }

   @Override
   public long spr_u201D_/* $VF was: spr” */() throws Exception {
      return (((Shape)this).spr_u201D_ & 4294967295L)
         + (this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u201D_/* $VF was: spr” */() & 4294967295L)
         + (this.spr_u201C_ != null ? this.spr_u201C_.spr_u201D_/* $VF was: spr” */() & 4294967295L : 0L);
   }

   @Override
   public void spr_uFE3B__u253F_/* $VF was: spr︻┿ */(sprokz sprokz, sprcjz sprcjz, sprzmz sprzmz) throws Exception {
      super.spr_uFE3B__u253F_/* $VF was: spr︻┿ */(sprokz, sprcjz, sprzmz);
      if (this.getTextFrame() != null) {
         spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.getTextFrame(), sprxbca.class)
            .spr_u222D__u3028_/* $VF was: spr∭〨 */(sprcjz, sprzmz, (sprfoz)sprokz.spr_u00A9__u253B_/* $VF was: spr©┻ */(), sprokz);
      }
   }

   public void spr_u25A6__u253E_/* $VF was: spr▦┾ */(sprksaa sprksaa, sprrtaa sprrtaa, sprgoca sprgoca) throws Exception {
      this.spr_u201C_ = new sprxbca(this, sprksaa, sprgoca);
   }

   @Override
   public void spr_u232C__u2540_/* $VF was: spr⌬╀ */(sprdpz sprdpz) throws Exception {
      if (this.spr_uFE3B_ == null) {
         sprnxy a = this.getParent().spr_u203B__u2591_/* $VF was: spr※░ */();
         this.spr_uFE3B_ = this.spr_u00AC_.spr_u2023_.spr_uFE3B_.spr_u25A1__u253B_/* $VF was: spr□┻ */("sp", "http://schemas.openxmlformats.org/presentationml/2006/main");
         this.spr_u2587__u253F_/* $VF was: spr▇┿ */("nvSpPr", "spPr");
      }

      this.spr_u224C_ = true;
      if (this.spr_u201C_ != null && this.spr_u201C_.getAutofitType() == TextAutofitType.NORMAL) {
         this.spr_u233B__u253F_/* $VF was: spr⌻┿ */();
      }

      this.spr_u224C_ = false;
      if (this.spr_u201C_ != null && this.spr_u201C_.getAutofitType() == TextAutofitType.SHAPE && this.spr_u2018_) {
         this.spr_u25A4__u253E_/* $VF was: spr▤┾ */();
      }

      String s1 = "http://schemas.openxmlformats.org/drawingml/2006/main";
      String s = "http://schemas.openxmlformats.org/presentationml/2006/main";
      sprecz a = ((sprfyy)this.spr_uFE3B_).spr_u2541__u2591_/* $VF was: spr╁░ */();
      this.spr_uFE3B_.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
      this.spr_uFE3B_.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2586__u253F_/* $VF was: spr▆┿ */());
      sprhfr ax;
      (ax = this.spr_u2586__u253F_/* $VF was: spr▆┿ */().spr_u2120__u253A_/* $VF was: spr℠┺ */("cNvSpPr", this.spr_u2586__u253F_/* $VF was: spr▆┿ */().spr_u25A0__u250E_/* $VF was: spr■┎ */()))
         .spr_u25A9__u250E_/* $VF was: spr▩┎ */();
      this.spr_u2031_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(ax, "spLocks", s1);
      this.spr_u00AE_.spr_u2021__u2539_/* $VF was: spr‡┹ */(ax);
      ax.spr_u258B__u253A_/* $VF was: spr▋┺ */("txBox", "", this.spr_u00B6_, false);
      this.spr_uFE3B_.spr_u2554__u253B_/* $VF was: spr╔┻ */(a);
      a.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
      sprenr sprenr;
      if (this.getSlide() instanceof NotesSlide && this.getPlaceholder() != null && this.getPlaceholder().getType() == PlaceholderType.SLIDE_IMAGE) {
         sprenr = this;
         ((Shape)this).spr_u00B6_.spr_u250D__u2591_/* $VF was: spr┍░ */(a, "xfrm", "http://schemas.openxmlformats.org/drawingml/2006/main", true);
      } else {
         sprenr = this;
         ((Shape)this).spr_u00B6_.spr_u2153__u253B_/* $VF was: spr⅓┻ */(a, "xfrm");
      }

      ((ShapeNode)sprenr).spr_u2031_.spr_u2021__u2539_/* $VF was: spr‡┹ */(a);
      this.spr_u233B_.spr_u2021__u2539_/* $VF was: spr‡┹ */(a);
      this.spr_u232B_.spr_u2153__u253B_/* $VF was: spr⅓┻ */(a, "ln");
      ((Shape)this).spr_u203C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(a);
      ((Shape)this).spr_u2018_.spr_u2512__u253A_/* $VF was: spr┒┺ */(a, true);
      this.spr_u2026_.spr_u2021__u2539_/* $VF was: spr‡┹ */(a);
      if (super.spr_u203C_ != null) {
         super.spr_u203C_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(this.spr_uFE3B_, "style", s);
      }

      if (this.spr_u201C_ != null) {
         this.spr_u201C_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(this.spr_uFE3B_, "txBody", this.spr_uFE3B_.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      }

      this.spr_u2019_.spr_u2021__u2539_/* $VF was: spr‡┹ */(this.spr_uFE3B_);
      ((sprfyy)this.spr_uFE3B_).spr_u258C__u2591_/* $VF was: spr▌░ */(this.spr_u201D_);
      super.spr_u232C__u2540_/* $VF was: spr⌬╀ */(sprdpz);
   }

   @Override
   public void setUseBackgroundFill(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

      public sprenr(com.spire.presentation.ActiveSlide arg0) {
      super((com.spire.presentation.ActiveSlide)(arg0));
      com.spire.presentation.ShapeLocking recoveredValue1 = new com.spire.presentation.ShapeLocking();
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.drawing.ExtensionList recoveredValue3 = new com.spire.presentation.drawing.ExtensionList();
      this.spr_u00AE_ = recoveredValue3;
      this.spr_u00B6_ = ((0 & 1) != 0);
      com.spire.presentation.drawing.ExtensionList recoveredValue5 = new com.spire.presentation.drawing.ExtensionList();
      this.spr_u2026_ = recoveredValue5;
      com.spire.presentation.drawing.ExtensionList recoveredValue7 = new com.spire.presentation.drawing.ExtensionList();
      this.spr_u2019_ = recoveredValue7;
      this.spr_u201D_ = ((0 & 1) != 0);
      this.spr_u2020_ = ((0 & 1) != 0);
      this.spr_u2022_ = ((0 & 1) != 0);
      this.spr_u2018_ = ((0 & 1) != 0);
      this.spr_u2122_ = ((0 & 1) != 0);
      return;
   }


   public sprxbca spr_u2557__u253F_/* $VF was: spr╗┿ */() {
      return this.spr_u201C_;
   }

   public synchronized void spr_u2556__u253F_/* $VF was: spr╖┿ */(sprdtz sprdtz, spraeca spraeca) throws Exception {
      this.spr_u215B__u253E_/* $VF was: spr⅛┾ */(sprdtz, spraeca);
   }

   @Override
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
      sprimz sprimz = this.getUseBackgroundFill() ? new sprimz() : new sprimz(asprefa);
      sprimz.spr_u232E__u2594_/* $VF was: spr⌮▔ */(sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u2556__u254B_/* $VF was: spr╖╋ */(), this.getSlide(), sprcjz, sprodr.spr_u201D_);
   }

   public void spr_u215F__u253E_/* $VF was: spr⅟┾ */(boolean i) {
      this.spr_u2122_ = (boolean)i;
   }

   @Override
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
      return this.spr_u201D_
         ? spraeca.spr_u250C__u2153_/* $VF was: spr┌⅓ */()
         : super.spr_u2021__u253F_/* $VF was: spr‡┿ */(sprdtz, graphicframe, sprdrja, asprybba, shapeelementfillsource, sprouaa, sprefa, ashape, spraeca);
   }

   public String spr_u00A7__u2540_/* $VF was: spr§╀ */() {
      return this.spr_u203C_;
   }

   public void spr_u203C__u2153_(String value) {
      this.spr_u203C_ = value;
   }

      public sprenr(com.spire.presentation.ShapeCollection arg0, com.spire.presentation.packages.sprksaa arg1, com.spire.presentation.packages.sprgoca arg2) throws java.lang.Exception {
      super((com.spire.presentation.ShapeCollection)(arg0), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
      com.spire.presentation.ShapeLocking recoveredValue1 = new com.spire.presentation.ShapeLocking();
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.drawing.ExtensionList recoveredValue3 = new com.spire.presentation.drawing.ExtensionList();
      this.spr_u00AE_ = recoveredValue3;
      this.spr_u00B6_ = ((0 & 1) != 0);
      com.spire.presentation.drawing.ExtensionList recoveredValue5 = new com.spire.presentation.drawing.ExtensionList();
      this.spr_u2026_ = recoveredValue5;
      com.spire.presentation.drawing.ExtensionList recoveredValue7 = new com.spire.presentation.drawing.ExtensionList();
      this.spr_u2019_ = recoveredValue7;
      this.spr_u201D_ = ((0 & 1) != 0);
      this.spr_u2020_ = ((0 & 1) != 0);
      this.spr_u2022_ = ((0 & 1) != 0);
      this.spr_u2018_ = ((0 & 1) != 0);
      this.spr_u2122_ = ((0 & 1) != 0);
      com.spire.presentation.packages.sprepr recoveredValue9 = new com.spire.presentation.packages.sprepr();
      ((com.spire.presentation.ShapeNode)(this)).spr_u2031_ = recoveredValue9;
      com.spire.presentation.packages.sprlraa recoveredValue10 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u2582__u2520_();
      com.spire.presentation.packages.sprgvaa recoveredValue11 = ((com.spire.presentation.packages.sprlraa)(recoveredValue10)).spr_u201D__u253C_();
      int recoveredValue12 = ((com.spire.presentation.packages.sprgvaa)(recoveredValue11)).spr_u2540_();
      com.spire.presentation.ShapeType recoveredValue13 = com.spire.presentation.packages.spronca.spr_u2504__u2155_((int)(recoveredValue12));
      com.spire.presentation.ShapeType recoveredValue14 = recoveredValue13;
      com.spire.presentation.ShapeType recoveredValue15 = com.spire.presentation.ShapeType.CUSTOM;
      joinrecoveredValue16: {
if (((java.lang.Object)(recoveredValue13)) != ((java.lang.Object)(recoveredValue15))) {
         com.spire.presentation.packages.sprepr recoveredValue17 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprepr)(recoveredValue17)).spr_u2590__u253E_((com.spire.presentation.ShapeType)(recoveredValue14));
         
         break joinrecoveredValue16;
      } else {
         com.spire.presentation.packages.sprlraa recoveredValue19 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u2582__u2520_();
         com.spire.presentation.packages.sprgvaa recoveredValue20 = ((com.spire.presentation.packages.sprlraa)(recoveredValue19)).spr_u201D__u253C_();
         com.spire.presentation.packages.sprgvaa recoveredValue21 = com.spire.presentation.packages.sprgvaa.spr_u2019_;
         if (((java.lang.Object)(recoveredValue20)) == ((java.lang.Object)(recoveredValue21))) {
            com.spire.presentation.packages.sprepr recoveredValue22 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprepr)(recoveredValue22)).spr_u258E__u253D_((com.spire.presentation.packages.sprenr)(this), (com.spire.presentation.packages.sprksaa)(arg1));
            
            break joinrecoveredValue16;
         } else {
            com.spire.presentation.packages.sprlraa recoveredValue24 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u2582__u2520_();
            com.spire.presentation.packages.sprgvaa recoveredValue25 = ((com.spire.presentation.packages.sprlraa)(recoveredValue24)).spr_u201D__u253C_();
            int recoveredValue26 = ((com.spire.presentation.packages.sprgvaa)(recoveredValue25)).spr_u2540_();
            if (recoveredValue26 != 100) {
               com.spire.presentation.packages.sprlraa recoveredValue27 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u2582__u2520_();
               com.spire.presentation.packages.sprgvaa recoveredValue28 = ((com.spire.presentation.packages.sprlraa)(recoveredValue27)).spr_u201D__u253C_();
               int recoveredValue29 = ((com.spire.presentation.packages.sprgvaa)(recoveredValue28)).spr_u2540_();
               com.spire.presentation.packages.sprubba recoveredValue30 = com.spire.presentation.packages.sprubba.spr_u2157__u322C__u20DD_((int)(recoveredValue29));
               com.spire.presentation.packages.sprzkba recoveredValue31 = com.spire.presentation.packages.sprzkba.spr_u251C__u322F__u20E0_((com.spire.presentation.packages.sprubba)(recoveredValue30));
               com.spire.presentation.packages.sprzkba recoveredValue32 = recoveredValue31;
               com.spire.presentation.packages.sprepr recoveredValue33 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
               ((com.spire.presentation.packages.sprepr)(recoveredValue33)).spr_u2530__u253E_((com.spire.presentation.packages.sprzkba)(recoveredValue32));
               
               break joinrecoveredValue16;
            } else {
               com.spire.presentation.packages.sprepr recoveredValue35 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
               ((com.spire.presentation.packages.sprepr)(recoveredValue35)).spr_u258E__u253D_((com.spire.presentation.packages.sprenr)(this), (com.spire.presentation.packages.sprksaa)(arg1));
               
               break joinrecoveredValue16;
            }
         }
      }
      }
      com.spire.presentation.drawing.FillFormat recoveredValue37 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
      ((com.spire.presentation.drawing.FillFormat)(recoveredValue37)).spr_u215D__u2539_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
      com.spire.presentation.drawing.GraphicFrame recoveredValue38 = ((com.spire.presentation.packages.sprenr)(this)).getFrame();
      com.spire.presentation.drawing.GraphicFrame recoveredValue39 = recoveredValue38;
      com.spire.presentation.TextLineFormat recoveredValue40 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
      com.spire.presentation.packages.sprepr recoveredValue41 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
      com.spire.presentation.ShapeType recoveredValue42 = ((com.spire.presentation.packages.sprepr)(recoveredValue41)).spr_u2584__u253D_();
      com.spire.presentation.LineJoinType recoveredValue43 = com.spire.presentation.packages.spronca.spr_u2102__u2154_((com.spire.presentation.ShapeType)(recoveredValue42));
      ((com.spire.presentation.TextLineFormat)(recoveredValue40)).spr_u2592__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2), (boolean)(((1 & 1) != 0)), (com.spire.presentation.LineJoinType)(recoveredValue43), (boolean)(((0 & 1) != 0)));
      com.spire.presentation.drawing.EffectDag recoveredValue44 = ((com.spire.presentation.Shape)(this)).spr_u203C_;
      ((com.spire.presentation.drawing.EffectDag)(recoveredValue44)).spr_u2555__u2539_((com.spire.presentation.packages.sprksaa)(arg1));
      com.spire.presentation.packages.sprjoaa recoveredValue45 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u25CF__u258A_();
      if (recoveredValue45 == null) {
         com.spire.presentation.packages.sprepr recoveredValue46 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
         com.spire.presentation.ShapeAdjust[] recoveredValue47 = ((com.spire.presentation.packages.sprepr)(recoveredValue46)).spr_u00A7_;
         if (recoveredValue47 == null) {
            java.lang.Object recoveredValue48 = null;
            com.spire.presentation.packages.sprmy recoveredValue49 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u201D_;
            java.lang.Object recoveredValue50 = ((com.spire.presentation.packages.sprmy)(recoveredValue49)).spr_u2447__u00A9_((java.lang.Object)(arg1));
            com.spire.presentation.packages.sprlrca recoveredValue51 = (com.spire.presentation.packages.sprlrca)((java.lang.Object)(recoveredValue50));
            com.spire.presentation.packages.sprlrca recoveredValue52 = recoveredValue51;
            joinrecoveredValue53: {
      if (recoveredValue51 == null) {
               com.spire.presentation.packages.sprxbca recoveredValue54 = com.spire.presentation.packages.sprxbca.spr_u21A0__u3028_((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
               this.spr_u201C_ = recoveredValue54;
               
               break joinrecoveredValue53;
            } else {
               com.spire.presentation.packages.sprqjy recoveredValue56 = ((com.spire.presentation.packages.sprlrca)(recoveredValue52)).spr_u2031_;
               if (recoveredValue56 == null) {
                  com.spire.presentation.packages.sprxbca recoveredValue57 = com.spire.presentation.packages.sprxbca.spr_u21A0__u3028_((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
                  this.spr_u201C_ = recoveredValue57;
                  
                  break joinrecoveredValue53;
               } else {
                  tryExitrecoveredValue59: {
            try {
                     com.spire.presentation.packages.sprxbca recoveredValue61 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprlrca)(recoveredValue52), (com.spire.presentation.packages.sprgoca)(arg2));
                     this.spr_u201C_ = recoveredValue61;
                     
                     break tryExitrecoveredValue59;
                  } catch (java.lang.Exception recoveredValue63) {
                     ((java.lang.Exception)(recoveredValue63)).printStackTrace();
                     
                     break tryExitrecoveredValue59;
                  }
                  }
                  
                  break joinrecoveredValue53;
               }
            }
            }
            long recoveredValue66 = ((com.spire.presentation.packages.sprenr)(this)).spr_u201D_();
            ((com.spire.presentation.Shape)(this)).spr_uFE3C_ = recoveredValue66;
            return;
         } else {
            com.spire.presentation.packages.sprlraa recoveredValue67 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u2582__u2520_();
            com.spire.presentation.packages.sprgvaa recoveredValue68 = ((com.spire.presentation.packages.sprlraa)(recoveredValue67)).spr_u201D__u253C_();
            int recoveredValue69 = ((com.spire.presentation.packages.sprgvaa)(recoveredValue68)).spr_u2540_();
            com.spire.presentation.packages.sprubba recoveredValue70 = com.spire.presentation.packages.sprubba.spr_u2157__u322C__u20DD_((int)(recoveredValue69));
            com.spire.presentation.packages.sprzkba recoveredValue71 = com.spire.presentation.packages.sprzkba.spr_u251C__u322F__u20E0_((com.spire.presentation.packages.sprubba)(recoveredValue70));
            com.spire.presentation.packages.sprzkba recoveredValue72 = recoveredValue71;
            int[] recoveredValue99;
            joinrecoveredValue73: {
      if (recoveredValue71 == null) {
               com.spire.presentation.packages.sprepr recoveredValue74 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
               com.spire.presentation.ShapeAdjust[] recoveredValue75 = ((com.spire.presentation.packages.sprepr)(recoveredValue74)).spr_u00A7_;
               int recoveredValue76 = recoveredValue75.length;
               int[] recoveredValue77 = new int[recoveredValue76];
               int[] recoveredValue78 = recoveredValue77;
               recoveredValue99 = (int[])(recoveredValue78);
               break joinrecoveredValue73;
            } else {
               int[] recoveredValue80 = ((com.spire.presentation.packages.sprraba)(recoveredValue72)).spr_u21A1_;
               if (recoveredValue80 == null) {
                  com.spire.presentation.packages.sprepr recoveredValue81 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                  com.spire.presentation.ShapeAdjust[] recoveredValue82 = ((com.spire.presentation.packages.sprepr)(recoveredValue81)).spr_u00A7_;
                  int recoveredValue83 = recoveredValue82.length;
                  int[] recoveredValue84 = new int[recoveredValue83];
                  int[] recoveredValue85 = recoveredValue84;
                  recoveredValue99 = (int[])(recoveredValue85);
                  break joinrecoveredValue73;
               } else {
                  com.spire.presentation.packages.sprepr recoveredValue87 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                  com.spire.presentation.ShapeAdjust[] recoveredValue88 = ((com.spire.presentation.packages.sprepr)(recoveredValue87)).spr_u00A7_;
                  int recoveredValue89 = recoveredValue88.length;
                  int[] recoveredValue90 = ((com.spire.presentation.packages.sprraba)(recoveredValue72)).spr_u21A1_;
                  int recoveredValue91 = recoveredValue90.length;
                  int recoveredValue92 = java.lang.Math.max((int)(recoveredValue89), (int)(recoveredValue91));
                  int[] recoveredValue93 = new int[recoveredValue92];
                  int[] recoveredValue94 = recoveredValue93;
                  int[] recoveredValue95 = ((com.spire.presentation.packages.sprraba)(recoveredValue72)).spr_u21A1_;
                  int[] recoveredValue96 = ((com.spire.presentation.packages.sprraba)(recoveredValue72)).spr_u21A1_;
                  int recoveredValue97 = recoveredValue96.length;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue95), (int)(0), (java.lang.Object)(recoveredValue94), (int)(0), (int)(recoveredValue97));
                  recoveredValue99 = (int[])(recoveredValue94);
                  break joinrecoveredValue73;
               }
            }
            }
            int recoveredValue100 = 0;
            int recoveredValue101 = (int)(recoveredValue100);
            int recoveredValue102 = (int)(0);
            looprecoveredValue103: while (true) {
               int recoveredValue104 = recoveredValue99.length;
               if (recoveredValue102 >= recoveredValue104) {
                  int recoveredValue105 = 0;
                  int recoveredValue106 = (int)(recoveredValue105);
                  int recoveredValue107 = (int)(0);
                  looprecoveredValue108: while (true) {
                     com.spire.presentation.packages.sprepr recoveredValue109 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                     com.spire.presentation.ShapeAdjust[] recoveredValue110 = ((com.spire.presentation.packages.sprepr)(recoveredValue109)).spr_u00A7_;
                     int recoveredValue111 = recoveredValue110.length;
                     if (recoveredValue107 >= recoveredValue111) {
                        com.spire.presentation.packages.sprepr recoveredValue112 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                        com.spire.presentation.ShapeAdjust[] recoveredValue113 = ((com.spire.presentation.packages.sprepr)(recoveredValue112)).spr_u00A7_;
                        com.spire.presentation.packages.sprepr recoveredValue114 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                        com.spire.presentation.ShapeType recoveredValue115 = ((com.spire.presentation.packages.sprepr)(recoveredValue114)).spr_u2584__u253D_();
                        float recoveredValue116 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getWidth();
                        float recoveredValue117 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getHeight();
                        com.spire.presentation.packages.spronca.spr_u2534__u2154_((com.spire.presentation.ShapeAdjust[])(recoveredValue113), (com.spire.presentation.ShapeType)(recoveredValue115), (int[])(recoveredValue99), (float)(recoveredValue116), (float)(recoveredValue117));
                        com.spire.presentation.ShapeType recoveredValue118 = com.spire.presentation.ShapeType.CURVED_ARC;
                        joinrecoveredValue119: {
                  if (((java.lang.Object)(recoveredValue14)) != ((java.lang.Object)(recoveredValue118))) {
                           
                           break joinrecoveredValue119;
                        } else {
                           com.spire.presentation.packages.sprepr recoveredValue121 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                           com.spire.presentation.ShapeAdjust[] recoveredValue122 = ((com.spire.presentation.packages.sprepr)(recoveredValue121)).spr_u00A7_;
                           com.spire.presentation.ShapeAdjust recoveredValue123 = recoveredValue122[0];
                           float recoveredValue124 = ((com.spire.presentation.ShapeAdjust)(recoveredValue123)).getValue();
                           float recoveredValue125 = (recoveredValue124 % 360.0F);
                           double recoveredValue126 = (double)(recoveredValue125);
                           double recoveredValue127 = recoveredValue126;
                           com.spire.presentation.packages.sprepr recoveredValue128 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                           com.spire.presentation.ShapeAdjust[] recoveredValue129 = ((com.spire.presentation.packages.sprepr)(recoveredValue128)).spr_u00A7_;
                           com.spire.presentation.ShapeAdjust recoveredValue130 = recoveredValue129[1];
                           float recoveredValue131 = ((com.spire.presentation.ShapeAdjust)(recoveredValue130)).getValue();
                           float recoveredValue132 = (recoveredValue131 % 360.0F);
                           double recoveredValue133 = (double)(recoveredValue132);
                           double recoveredValue134 = recoveredValue133;
                           double recoveredValue135 = (recoveredValue127 / 180.0D);
                           double recoveredValue136 = (recoveredValue135 * 3.141592653589793D);
                           double recoveredValue137 = recoveredValue136;
                           double recoveredValue138 = (recoveredValue134 / 180.0D);
                           double recoveredValue139 = (recoveredValue138 * 3.141592653589793D);
                           double recoveredValue140 = recoveredValue139;
                           double recoveredValue141 = java.lang.Math.cos((double)(recoveredValue137));
                           double recoveredValue142 = (recoveredValue141 / 2.0D);
                           double recoveredValue143 = (recoveredValue142 + 0.5D);
                           double recoveredValue144 = recoveredValue143;
                           double recoveredValue145 = java.lang.Math.sin((double)(recoveredValue137));
                           double recoveredValue146 = (recoveredValue145 / 2.0D);
                           double recoveredValue147 = (recoveredValue146 + 0.5D);
                           double recoveredValue148 = recoveredValue147;
                           double recoveredValue149 = java.lang.Math.cos((double)(recoveredValue140));
                           double recoveredValue150 = (recoveredValue149 / 2.0D);
                           double recoveredValue151 = (recoveredValue150 + 0.5D);
                           double recoveredValue152 = recoveredValue151;
                           double recoveredValue153 = java.lang.Math.sin((double)(recoveredValue140));
                           double recoveredValue154 = (recoveredValue153 / 2.0D);
                           double recoveredValue155 = (recoveredValue154 + 0.5D);
                           double recoveredValue156 = recoveredValue155;
                           double recoveredValue157 = java.lang.Math.min((double)(recoveredValue144), (double)(recoveredValue152));
                           double recoveredValue158 = recoveredValue157;
                           double recoveredValue159 = java.lang.Math.min((double)(recoveredValue148), (double)(recoveredValue156));
                           double recoveredValue160 = recoveredValue159;
                           double recoveredValue161 = java.lang.Math.max((double)(recoveredValue144), (double)(recoveredValue152));
                           double recoveredValue162 = recoveredValue161;
                           double recoveredValue163 = java.lang.Math.max((double)(recoveredValue148), (double)(recoveredValue156));
                           double recoveredValue164 = recoveredValue163;
                           int recoveredValue165 = (recoveredValue158 > 0.5D ? 1 : recoveredValue158 == 0.5D ? 0 : -1);
                           double recoveredValue170;
                           joinrecoveredValue166: {
                     if (recoveredValue165 <= 0) {
                              recoveredValue170 = (double)(recoveredValue158);
                              break joinrecoveredValue166;
                           } else {
                              double recoveredValue168 = 0.5D;
                              recoveredValue170 = (double)(recoveredValue168);
                              break joinrecoveredValue166;
                           }
                           }
                           int recoveredValue171 = (recoveredValue162 < 0.5D ? -1 : recoveredValue162 == 0.5D ? 0 : 1);
                           double recoveredValue176;
                           joinrecoveredValue172: {
                     if (recoveredValue171 >= 0) {
                              recoveredValue176 = (double)(recoveredValue162);
                              break joinrecoveredValue172;
                           } else {
                              double recoveredValue174 = 0.5D;
                              recoveredValue176 = (double)(recoveredValue174);
                              break joinrecoveredValue172;
                           }
                           }
                           int recoveredValue177 = (recoveredValue160 > 0.5D ? 1 : recoveredValue160 == 0.5D ? 0 : -1);
                           double recoveredValue182;
                           joinrecoveredValue178: {
                     if (recoveredValue177 <= 0) {
                              recoveredValue182 = (double)(recoveredValue160);
                              break joinrecoveredValue178;
                           } else {
                              double recoveredValue180 = 0.5D;
                              recoveredValue182 = (double)(recoveredValue180);
                              break joinrecoveredValue178;
                           }
                           }
                           int recoveredValue183 = (recoveredValue164 < 0.5D ? -1 : recoveredValue164 == 0.5D ? 0 : 1);
                           double recoveredValue188;
                           joinrecoveredValue184: {
                     if (recoveredValue183 >= 0) {
                              recoveredValue188 = (double)(recoveredValue164);
                              break joinrecoveredValue184;
                           } else {
                              double recoveredValue186 = 0.5D;
                              recoveredValue188 = (double)(recoveredValue186);
                              break joinrecoveredValue184;
                           }
                           }
                           int recoveredValue189 = (recoveredValue127 > recoveredValue134 ? 1 : recoveredValue127 == recoveredValue134 ? 0 : -1);
                           double recoveredValue195;
                           joinrecoveredValue190: {
                     if (recoveredValue189 <= 0) {
                              recoveredValue195 = (double)(recoveredValue134);
                              break joinrecoveredValue190;
                           } else {
                              double recoveredValue192 = (recoveredValue134 + 360.0D);
                              double recoveredValue193 = recoveredValue192;
                              recoveredValue195 = (double)(recoveredValue193);
                              break joinrecoveredValue190;
                           }
                           }
                           int recoveredValue196 = (recoveredValue195 > 360.0D ? 1 : recoveredValue195 == 360.0D ? 0 : -1);
                           double recoveredValue201;
                           joinrecoveredValue197: {
                     if (recoveredValue196 <= 0) {
                              recoveredValue201 = (double)(recoveredValue176);
                              break joinrecoveredValue197;
                           } else {
                              double recoveredValue199 = 1.0D;
                              recoveredValue201 = (double)(recoveredValue199);
                              break joinrecoveredValue197;
                           }
                           }
                           int recoveredValue202 = (recoveredValue127 < 90.0D ? -1 : recoveredValue127 == 90.0D ? 0 : 1);
                           double recoveredValue209;
                           joinrecoveredValue203: {
                     if (recoveredValue202 >= 0) {
                              recoveredValue209 = (double)(recoveredValue188);
                              break joinrecoveredValue203;
                           } else {
                              int recoveredValue205 = (recoveredValue195 > 90.0D ? 1 : recoveredValue195 == 90.0D ? 0 : -1);
                              if (recoveredValue205 <= 0) {
                                 recoveredValue209 = (double)(recoveredValue188);
                                 break joinrecoveredValue203;
                              } else {
                                 double recoveredValue207 = 1.0D;
                                 recoveredValue209 = (double)(recoveredValue207);
                                 break joinrecoveredValue203;
                              }
                           }
                           }
                           int recoveredValue210 = (recoveredValue127 < 180.0D ? -1 : recoveredValue127 == 180.0D ? 0 : 1);
                           double recoveredValue217;
                           joinrecoveredValue211: {
                     if (recoveredValue210 >= 0) {
                              recoveredValue217 = (double)(recoveredValue170);
                              break joinrecoveredValue211;
                           } else {
                              int recoveredValue213 = (recoveredValue195 > 180.0D ? 1 : recoveredValue195 == 180.0D ? 0 : -1);
                              if (recoveredValue213 <= 0) {
                                 recoveredValue217 = (double)(recoveredValue170);
                                 break joinrecoveredValue211;
                              } else {
                                 double recoveredValue215 = 0.0D;
                                 recoveredValue217 = (double)(recoveredValue215);
                                 break joinrecoveredValue211;
                              }
                           }
                           }
                           int recoveredValue218 = (recoveredValue127 < 270.0D ? -1 : recoveredValue127 == 270.0D ? 0 : 1);
                           double recoveredValue225;
                           joinrecoveredValue219: {
                     if (recoveredValue218 >= 0) {
                              recoveredValue225 = (double)(recoveredValue182);
                              break joinrecoveredValue219;
                           } else {
                              int recoveredValue221 = (recoveredValue195 > 270.0D ? 1 : recoveredValue195 == 270.0D ? 0 : -1);
                              if (recoveredValue221 <= 0) {
                                 recoveredValue225 = (double)(recoveredValue182);
                                 break joinrecoveredValue219;
                              } else {
                                 double recoveredValue223 = 0.0D;
                                 recoveredValue225 = (double)(recoveredValue223);
                                 break joinrecoveredValue219;
                              }
                           }
                           }
                           float recoveredValue226 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getWidth();
                           double recoveredValue227 = (double)(recoveredValue226);
                           double recoveredValue228 = (recoveredValue201 - recoveredValue217);
                           double recoveredValue229 = (recoveredValue227 / recoveredValue228);
                           double recoveredValue230 = recoveredValue229;
                           float recoveredValue231 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getHeight();
                           double recoveredValue232 = (double)(recoveredValue231);
                           double recoveredValue233 = (recoveredValue209 - recoveredValue225);
                           double recoveredValue234 = (recoveredValue232 / recoveredValue233);
                           double recoveredValue235 = recoveredValue234;
                           float recoveredValue236 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getLeft();
                           double recoveredValue237 = (double)(recoveredValue236);
                           double recoveredValue238 = (recoveredValue217 * recoveredValue230);
                           double recoveredValue239 = (recoveredValue237 - recoveredValue238);
                           double recoveredValue240 = recoveredValue239;
                           float recoveredValue241 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getTop();
                           double recoveredValue242 = (double)(recoveredValue241);
                           double recoveredValue243 = (recoveredValue225 * recoveredValue235);
                           double recoveredValue244 = (recoveredValue242 - recoveredValue243);
                           double recoveredValue245 = recoveredValue244;
                           com.spire.presentation.drawing.GraphicFrame recoveredValue250 = new com.spire.presentation.drawing.GraphicFrame((double)(recoveredValue240), (double)(recoveredValue245), (double)(recoveredValue230), (double)(recoveredValue235), (boolean)((((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).isFlipX())), (boolean)((((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).isFlipY())), (float)((((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getRotation())));
                           ((com.spire.presentation.packages.sprenr)(this)).setFrame((com.spire.presentation.drawing.GraphicFrame)(recoveredValue250));
                           
                           break joinrecoveredValue119;
                        }
                        }
                        java.lang.Object recoveredValue252 = null;
                        com.spire.presentation.packages.sprmy recoveredValue253 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u201D_;
                        java.lang.Object recoveredValue254 = ((com.spire.presentation.packages.sprmy)(recoveredValue253)).spr_u2447__u00A9_((java.lang.Object)(arg1));
                        com.spire.presentation.packages.sprlrca recoveredValue255 = (com.spire.presentation.packages.sprlrca)((java.lang.Object)(recoveredValue254));
                        com.spire.presentation.packages.sprlrca recoveredValue256 = recoveredValue255;
                        joinrecoveredValue257: {
                  if (recoveredValue255 == null) {
                           com.spire.presentation.packages.sprxbca recoveredValue258 = com.spire.presentation.packages.sprxbca.spr_u21A0__u3028_((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
                           this.spr_u201C_ = recoveredValue258;
                           
                           break joinrecoveredValue257;
                        } else {
                           com.spire.presentation.packages.sprqjy recoveredValue260 = ((com.spire.presentation.packages.sprlrca)(recoveredValue256)).spr_u2031_;
                           if (recoveredValue260 == null) {
                              com.spire.presentation.packages.sprxbca recoveredValue261 = com.spire.presentation.packages.sprxbca.spr_u21A0__u3028_((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
                              this.spr_u201C_ = recoveredValue261;
                              
                              break joinrecoveredValue257;
                           } else {
                              tryExitrecoveredValue263: {
                        try {
                                 com.spire.presentation.packages.sprxbca recoveredValue265 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprlrca)(recoveredValue256), (com.spire.presentation.packages.sprgoca)(arg2));
                                 this.spr_u201C_ = recoveredValue265;
                                 
                                 break tryExitrecoveredValue263;
                              } catch (java.lang.Exception recoveredValue267) {
                                 ((java.lang.Exception)(recoveredValue267)).printStackTrace();
                                 
                                 break tryExitrecoveredValue263;
                              }
                              }
                              
                              break joinrecoveredValue257;
                           }
                        }
                        }
                        long recoveredValue270 = ((com.spire.presentation.packages.sprenr)(this)).spr_u201D_();
                        ((com.spire.presentation.Shape)(this)).spr_uFE3C_ = recoveredValue270;
                        return;
                     } else {
                        com.spire.presentation.packages.sprepr recoveredValue271 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                        com.spire.presentation.ShapeAdjust[] recoveredValue272 = ((com.spire.presentation.packages.sprepr)(recoveredValue271)).spr_u00A7_;
                        com.spire.presentation.ShapeAdjust recoveredValue280 = new com.spire.presentation.ShapeAdjust((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(("adj")))))).append((int)(recoveredValue106))))).toString())), (long)(0L));
                        int recoveredValue281 = recoveredValue106 + (1);
                        ((java.lang.Object[])(recoveredValue272))[recoveredValue106] = recoveredValue280;
                        int recoveredValue282 = (int)(recoveredValue281);
                        int recoveredValue283 = (int)(recoveredValue281);
                        recoveredValue106 = recoveredValue282;
                        recoveredValue107 = recoveredValue283;
                        continue looprecoveredValue108;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprvqaa recoveredValue284 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u215E__u25A4_();
                  com.spire.presentation.packages.sprfuaa recoveredValue285 = ((com.spire.presentation.packages.sprvqaa)(recoveredValue284)).spr_u25A5__u251F_();
                  int recoveredValue286 = (recoveredValue101 + 327);
                  java.lang.Integer recoveredValue287 = java.lang.Integer.valueOf((int)(recoveredValue286));
                  java.lang.Object recoveredValue288 = ((com.spire.presentation.packages.sprfuaa)(recoveredValue285)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue287));
                  java.lang.Class recoveredValue289 = com.spire.presentation.packages.sprotaa.class;
                  java.lang.Object recoveredValue290 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue288), (java.lang.Class)(recoveredValue289));
                  com.spire.presentation.packages.sprotaa recoveredValue291 = (com.spire.presentation.packages.sprotaa)((java.lang.Object)(recoveredValue290));
                  com.spire.presentation.packages.sprotaa recoveredValue292 = recoveredValue291;
                  joinrecoveredValue293: {
            if (recoveredValue291 == null) {
                     
                     break joinrecoveredValue293;
                  } else {
                     long recoveredValue295 = ((com.spire.presentation.packages.sprotaa)(recoveredValue292)).spr_u2540_();
                     long recoveredValue296 = (recoveredValue295 & 4294967295L);
                     int recoveredValue297 = (int)(recoveredValue296);
                     recoveredValue99[recoveredValue101] = recoveredValue297;
                     
                     break joinrecoveredValue293;
                  }
                  }
                  int recoveredValue299 = recoveredValue101 + (1);
                  int recoveredValue300 = (int)(recoveredValue299);
                  int recoveredValue301 = (int)(recoveredValue299);
                  recoveredValue101 = recoveredValue300;
                  recoveredValue102 = recoveredValue301;
                  continue looprecoveredValue103;
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprtxba recoveredValue302 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u00B6_;
         if (recoveredValue302 == null) {
            com.spire.presentation.packages.sprepr recoveredValue303 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
            com.spire.presentation.ShapeAdjust[] recoveredValue304 = ((com.spire.presentation.packages.sprepr)(recoveredValue303)).spr_u00A7_;
            if (recoveredValue304 == null) {
               java.lang.Object recoveredValue305 = null;
               com.spire.presentation.packages.sprmy recoveredValue306 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u201D_;
               java.lang.Object recoveredValue307 = ((com.spire.presentation.packages.sprmy)(recoveredValue306)).spr_u2447__u00A9_((java.lang.Object)(arg1));
               com.spire.presentation.packages.sprlrca recoveredValue308 = (com.spire.presentation.packages.sprlrca)((java.lang.Object)(recoveredValue307));
               com.spire.presentation.packages.sprlrca recoveredValue309 = recoveredValue308;
               joinrecoveredValue310: {
         if (recoveredValue308 == null) {
                  com.spire.presentation.packages.sprxbca recoveredValue311 = com.spire.presentation.packages.sprxbca.spr_u21A0__u3028_((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
                  this.spr_u201C_ = recoveredValue311;
                  
                  break joinrecoveredValue310;
               } else {
                  com.spire.presentation.packages.sprqjy recoveredValue313 = ((com.spire.presentation.packages.sprlrca)(recoveredValue309)).spr_u2031_;
                  if (recoveredValue313 == null) {
                     com.spire.presentation.packages.sprxbca recoveredValue314 = com.spire.presentation.packages.sprxbca.spr_u21A0__u3028_((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
                     this.spr_u201C_ = recoveredValue314;
                     
                     break joinrecoveredValue310;
                  } else {
                     tryExitrecoveredValue316: {
               try {
                        com.spire.presentation.packages.sprxbca recoveredValue318 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprlrca)(recoveredValue309), (com.spire.presentation.packages.sprgoca)(arg2));
                        this.spr_u201C_ = recoveredValue318;
                        
                        break tryExitrecoveredValue316;
                     } catch (java.lang.Exception recoveredValue320) {
                        ((java.lang.Exception)(recoveredValue320)).printStackTrace();
                        
                        break tryExitrecoveredValue316;
                     }
                     }
                     
                     break joinrecoveredValue310;
                  }
               }
               }
               long recoveredValue323 = ((com.spire.presentation.packages.sprenr)(this)).spr_u201D_();
               ((com.spire.presentation.Shape)(this)).spr_uFE3C_ = recoveredValue323;
               return;
            } else {
               com.spire.presentation.packages.sprlraa recoveredValue324 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u2582__u2520_();
               com.spire.presentation.packages.sprgvaa recoveredValue325 = ((com.spire.presentation.packages.sprlraa)(recoveredValue324)).spr_u201D__u253C_();
               int recoveredValue326 = ((com.spire.presentation.packages.sprgvaa)(recoveredValue325)).spr_u2540_();
               com.spire.presentation.packages.sprubba recoveredValue327 = com.spire.presentation.packages.sprubba.spr_u2157__u322C__u20DD_((int)(recoveredValue326));
               com.spire.presentation.packages.sprzkba recoveredValue328 = com.spire.presentation.packages.sprzkba.spr_u251C__u322F__u20E0_((com.spire.presentation.packages.sprubba)(recoveredValue327));
               com.spire.presentation.packages.sprzkba recoveredValue329 = recoveredValue328;
               int[] recoveredValue356;
               joinrecoveredValue330: {
         if (recoveredValue328 == null) {
                  com.spire.presentation.packages.sprepr recoveredValue331 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                  com.spire.presentation.ShapeAdjust[] recoveredValue332 = ((com.spire.presentation.packages.sprepr)(recoveredValue331)).spr_u00A7_;
                  int recoveredValue333 = recoveredValue332.length;
                  int[] recoveredValue334 = new int[recoveredValue333];
                  int[] recoveredValue335 = recoveredValue334;
                  recoveredValue356 = (int[])(recoveredValue335);
                  break joinrecoveredValue330;
               } else {
                  int[] recoveredValue337 = ((com.spire.presentation.packages.sprraba)(recoveredValue329)).spr_u21A1_;
                  if (recoveredValue337 == null) {
                     com.spire.presentation.packages.sprepr recoveredValue338 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                     com.spire.presentation.ShapeAdjust[] recoveredValue339 = ((com.spire.presentation.packages.sprepr)(recoveredValue338)).spr_u00A7_;
                     int recoveredValue340 = recoveredValue339.length;
                     int[] recoveredValue341 = new int[recoveredValue340];
                     int[] recoveredValue342 = recoveredValue341;
                     recoveredValue356 = (int[])(recoveredValue342);
                     break joinrecoveredValue330;
                  } else {
                     com.spire.presentation.packages.sprepr recoveredValue344 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                     com.spire.presentation.ShapeAdjust[] recoveredValue345 = ((com.spire.presentation.packages.sprepr)(recoveredValue344)).spr_u00A7_;
                     int recoveredValue346 = recoveredValue345.length;
                     int[] recoveredValue347 = ((com.spire.presentation.packages.sprraba)(recoveredValue329)).spr_u21A1_;
                     int recoveredValue348 = recoveredValue347.length;
                     int recoveredValue349 = java.lang.Math.max((int)(recoveredValue346), (int)(recoveredValue348));
                     int[] recoveredValue350 = new int[recoveredValue349];
                     int[] recoveredValue351 = recoveredValue350;
                     int[] recoveredValue352 = ((com.spire.presentation.packages.sprraba)(recoveredValue329)).spr_u21A1_;
                     int[] recoveredValue353 = ((com.spire.presentation.packages.sprraba)(recoveredValue329)).spr_u21A1_;
                     int recoveredValue354 = recoveredValue353.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue352), (int)(0), (java.lang.Object)(recoveredValue351), (int)(0), (int)(recoveredValue354));
                     recoveredValue356 = (int[])(recoveredValue351);
                     break joinrecoveredValue330;
                  }
               }
               }
               int recoveredValue357 = 0;
               int recoveredValue358 = (int)(recoveredValue357);
               int recoveredValue359 = (int)(0);
               looprecoveredValue360: while (true) {
                  int recoveredValue361 = recoveredValue356.length;
                  if (recoveredValue359 >= recoveredValue361) {
                     int recoveredValue362 = 0;
                     int recoveredValue363 = (int)(recoveredValue362);
                     int recoveredValue364 = (int)(0);
                     looprecoveredValue365: while (true) {
                        com.spire.presentation.packages.sprepr recoveredValue366 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                        com.spire.presentation.ShapeAdjust[] recoveredValue367 = ((com.spire.presentation.packages.sprepr)(recoveredValue366)).spr_u00A7_;
                        int recoveredValue368 = recoveredValue367.length;
                        if (recoveredValue364 >= recoveredValue368) {
                           com.spire.presentation.packages.sprepr recoveredValue369 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                           com.spire.presentation.ShapeAdjust[] recoveredValue370 = ((com.spire.presentation.packages.sprepr)(recoveredValue369)).spr_u00A7_;
                           com.spire.presentation.packages.sprepr recoveredValue371 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                           com.spire.presentation.ShapeType recoveredValue372 = ((com.spire.presentation.packages.sprepr)(recoveredValue371)).spr_u2584__u253D_();
                           float recoveredValue373 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getWidth();
                           float recoveredValue374 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getHeight();
                           com.spire.presentation.packages.spronca.spr_u2534__u2154_((com.spire.presentation.ShapeAdjust[])(recoveredValue370), (com.spire.presentation.ShapeType)(recoveredValue372), (int[])(recoveredValue356), (float)(recoveredValue373), (float)(recoveredValue374));
                           com.spire.presentation.ShapeType recoveredValue375 = com.spire.presentation.ShapeType.CURVED_ARC;
                           joinrecoveredValue376: {
                     if (((java.lang.Object)(recoveredValue14)) != ((java.lang.Object)(recoveredValue375))) {
                              
                              break joinrecoveredValue376;
                           } else {
                              com.spire.presentation.packages.sprepr recoveredValue378 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                              com.spire.presentation.ShapeAdjust[] recoveredValue379 = ((com.spire.presentation.packages.sprepr)(recoveredValue378)).spr_u00A7_;
                              com.spire.presentation.ShapeAdjust recoveredValue380 = recoveredValue379[0];
                              float recoveredValue381 = ((com.spire.presentation.ShapeAdjust)(recoveredValue380)).getValue();
                              float recoveredValue382 = (recoveredValue381 % 360.0F);
                              double recoveredValue383 = (double)(recoveredValue382);
                              double recoveredValue384 = recoveredValue383;
                              com.spire.presentation.packages.sprepr recoveredValue385 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                              com.spire.presentation.ShapeAdjust[] recoveredValue386 = ((com.spire.presentation.packages.sprepr)(recoveredValue385)).spr_u00A7_;
                              com.spire.presentation.ShapeAdjust recoveredValue387 = recoveredValue386[1];
                              float recoveredValue388 = ((com.spire.presentation.ShapeAdjust)(recoveredValue387)).getValue();
                              float recoveredValue389 = (recoveredValue388 % 360.0F);
                              double recoveredValue390 = (double)(recoveredValue389);
                              double recoveredValue391 = recoveredValue390;
                              double recoveredValue392 = (recoveredValue384 / 180.0D);
                              double recoveredValue393 = (recoveredValue392 * 3.141592653589793D);
                              double recoveredValue394 = recoveredValue393;
                              double recoveredValue395 = (recoveredValue391 / 180.0D);
                              double recoveredValue396 = (recoveredValue395 * 3.141592653589793D);
                              double recoveredValue397 = recoveredValue396;
                              double recoveredValue398 = java.lang.Math.cos((double)(recoveredValue394));
                              double recoveredValue399 = (recoveredValue398 / 2.0D);
                              double recoveredValue400 = (recoveredValue399 + 0.5D);
                              double recoveredValue401 = recoveredValue400;
                              double recoveredValue402 = java.lang.Math.sin((double)(recoveredValue394));
                              double recoveredValue403 = (recoveredValue402 / 2.0D);
                              double recoveredValue404 = (recoveredValue403 + 0.5D);
                              double recoveredValue405 = recoveredValue404;
                              double recoveredValue406 = java.lang.Math.cos((double)(recoveredValue397));
                              double recoveredValue407 = (recoveredValue406 / 2.0D);
                              double recoveredValue408 = (recoveredValue407 + 0.5D);
                              double recoveredValue409 = recoveredValue408;
                              double recoveredValue410 = java.lang.Math.sin((double)(recoveredValue397));
                              double recoveredValue411 = (recoveredValue410 / 2.0D);
                              double recoveredValue412 = (recoveredValue411 + 0.5D);
                              double recoveredValue413 = recoveredValue412;
                              double recoveredValue414 = java.lang.Math.min((double)(recoveredValue401), (double)(recoveredValue409));
                              double recoveredValue415 = recoveredValue414;
                              double recoveredValue416 = java.lang.Math.min((double)(recoveredValue405), (double)(recoveredValue413));
                              double recoveredValue417 = recoveredValue416;
                              double recoveredValue418 = java.lang.Math.max((double)(recoveredValue401), (double)(recoveredValue409));
                              double recoveredValue419 = recoveredValue418;
                              double recoveredValue420 = java.lang.Math.max((double)(recoveredValue405), (double)(recoveredValue413));
                              double recoveredValue421 = recoveredValue420;
                              int recoveredValue422 = (recoveredValue415 > 0.5D ? 1 : recoveredValue415 == 0.5D ? 0 : -1);
                              double recoveredValue427;
                              joinrecoveredValue423: {
                        if (recoveredValue422 <= 0) {
                                 recoveredValue427 = (double)(recoveredValue415);
                                 break joinrecoveredValue423;
                              } else {
                                 double recoveredValue425 = 0.5D;
                                 recoveredValue427 = (double)(recoveredValue425);
                                 break joinrecoveredValue423;
                              }
                              }
                              int recoveredValue428 = (recoveredValue419 < 0.5D ? -1 : recoveredValue419 == 0.5D ? 0 : 1);
                              double recoveredValue433;
                              joinrecoveredValue429: {
                        if (recoveredValue428 >= 0) {
                                 recoveredValue433 = (double)(recoveredValue419);
                                 break joinrecoveredValue429;
                              } else {
                                 double recoveredValue431 = 0.5D;
                                 recoveredValue433 = (double)(recoveredValue431);
                                 break joinrecoveredValue429;
                              }
                              }
                              int recoveredValue434 = (recoveredValue417 > 0.5D ? 1 : recoveredValue417 == 0.5D ? 0 : -1);
                              double recoveredValue439;
                              joinrecoveredValue435: {
                        if (recoveredValue434 <= 0) {
                                 recoveredValue439 = (double)(recoveredValue417);
                                 break joinrecoveredValue435;
                              } else {
                                 double recoveredValue437 = 0.5D;
                                 recoveredValue439 = (double)(recoveredValue437);
                                 break joinrecoveredValue435;
                              }
                              }
                              int recoveredValue440 = (recoveredValue421 < 0.5D ? -1 : recoveredValue421 == 0.5D ? 0 : 1);
                              double recoveredValue445;
                              joinrecoveredValue441: {
                        if (recoveredValue440 >= 0) {
                                 recoveredValue445 = (double)(recoveredValue421);
                                 break joinrecoveredValue441;
                              } else {
                                 double recoveredValue443 = 0.5D;
                                 recoveredValue445 = (double)(recoveredValue443);
                                 break joinrecoveredValue441;
                              }
                              }
                              int recoveredValue446 = (recoveredValue384 > recoveredValue391 ? 1 : recoveredValue384 == recoveredValue391 ? 0 : -1);
                              double recoveredValue452;
                              joinrecoveredValue447: {
                        if (recoveredValue446 <= 0) {
                                 recoveredValue452 = (double)(recoveredValue391);
                                 break joinrecoveredValue447;
                              } else {
                                 double recoveredValue449 = (recoveredValue391 + 360.0D);
                                 double recoveredValue450 = recoveredValue449;
                                 recoveredValue452 = (double)(recoveredValue450);
                                 break joinrecoveredValue447;
                              }
                              }
                              int recoveredValue453 = (recoveredValue452 > 360.0D ? 1 : recoveredValue452 == 360.0D ? 0 : -1);
                              double recoveredValue458;
                              joinrecoveredValue454: {
                        if (recoveredValue453 <= 0) {
                                 recoveredValue458 = (double)(recoveredValue433);
                                 break joinrecoveredValue454;
                              } else {
                                 double recoveredValue456 = 1.0D;
                                 recoveredValue458 = (double)(recoveredValue456);
                                 break joinrecoveredValue454;
                              }
                              }
                              int recoveredValue459 = (recoveredValue384 < 90.0D ? -1 : recoveredValue384 == 90.0D ? 0 : 1);
                              double recoveredValue466;
                              joinrecoveredValue460: {
                        if (recoveredValue459 >= 0) {
                                 recoveredValue466 = (double)(recoveredValue445);
                                 break joinrecoveredValue460;
                              } else {
                                 int recoveredValue462 = (recoveredValue452 > 90.0D ? 1 : recoveredValue452 == 90.0D ? 0 : -1);
                                 if (recoveredValue462 <= 0) {
                                    recoveredValue466 = (double)(recoveredValue445);
                                    break joinrecoveredValue460;
                                 } else {
                                    double recoveredValue464 = 1.0D;
                                    recoveredValue466 = (double)(recoveredValue464);
                                    break joinrecoveredValue460;
                                 }
                              }
                              }
                              int recoveredValue467 = (recoveredValue384 < 180.0D ? -1 : recoveredValue384 == 180.0D ? 0 : 1);
                              double recoveredValue474;
                              joinrecoveredValue468: {
                        if (recoveredValue467 >= 0) {
                                 recoveredValue474 = (double)(recoveredValue427);
                                 break joinrecoveredValue468;
                              } else {
                                 int recoveredValue470 = (recoveredValue452 > 180.0D ? 1 : recoveredValue452 == 180.0D ? 0 : -1);
                                 if (recoveredValue470 <= 0) {
                                    recoveredValue474 = (double)(recoveredValue427);
                                    break joinrecoveredValue468;
                                 } else {
                                    double recoveredValue472 = 0.0D;
                                    recoveredValue474 = (double)(recoveredValue472);
                                    break joinrecoveredValue468;
                                 }
                              }
                              }
                              int recoveredValue475 = (recoveredValue384 < 270.0D ? -1 : recoveredValue384 == 270.0D ? 0 : 1);
                              double recoveredValue482;
                              joinrecoveredValue476: {
                        if (recoveredValue475 >= 0) {
                                 recoveredValue482 = (double)(recoveredValue439);
                                 break joinrecoveredValue476;
                              } else {
                                 int recoveredValue478 = (recoveredValue452 > 270.0D ? 1 : recoveredValue452 == 270.0D ? 0 : -1);
                                 if (recoveredValue478 <= 0) {
                                    recoveredValue482 = (double)(recoveredValue439);
                                    break joinrecoveredValue476;
                                 } else {
                                    double recoveredValue480 = 0.0D;
                                    recoveredValue482 = (double)(recoveredValue480);
                                    break joinrecoveredValue476;
                                 }
                              }
                              }
                              float recoveredValue483 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getWidth();
                              double recoveredValue484 = (double)(recoveredValue483);
                              double recoveredValue485 = (recoveredValue458 - recoveredValue474);
                              double recoveredValue486 = (recoveredValue484 / recoveredValue485);
                              double recoveredValue487 = recoveredValue486;
                              float recoveredValue488 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getHeight();
                              double recoveredValue489 = (double)(recoveredValue488);
                              double recoveredValue490 = (recoveredValue466 - recoveredValue482);
                              double recoveredValue491 = (recoveredValue489 / recoveredValue490);
                              double recoveredValue492 = recoveredValue491;
                              float recoveredValue493 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getLeft();
                              double recoveredValue494 = (double)(recoveredValue493);
                              double recoveredValue495 = (recoveredValue474 * recoveredValue487);
                              double recoveredValue496 = (recoveredValue494 - recoveredValue495);
                              double recoveredValue497 = recoveredValue496;
                              float recoveredValue498 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getTop();
                              double recoveredValue499 = (double)(recoveredValue498);
                              double recoveredValue500 = (recoveredValue482 * recoveredValue492);
                              double recoveredValue501 = (recoveredValue499 - recoveredValue500);
                              double recoveredValue502 = recoveredValue501;
                              com.spire.presentation.drawing.GraphicFrame recoveredValue507 = new com.spire.presentation.drawing.GraphicFrame((double)(recoveredValue497), (double)(recoveredValue502), (double)(recoveredValue487), (double)(recoveredValue492), (boolean)((((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).isFlipX())), (boolean)((((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).isFlipY())), (float)((((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getRotation())));
                              ((com.spire.presentation.packages.sprenr)(this)).setFrame((com.spire.presentation.drawing.GraphicFrame)(recoveredValue507));
                              
                              break joinrecoveredValue376;
                           }
                           }
                           java.lang.Object recoveredValue509 = null;
                           com.spire.presentation.packages.sprmy recoveredValue510 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u201D_;
                           java.lang.Object recoveredValue511 = ((com.spire.presentation.packages.sprmy)(recoveredValue510)).spr_u2447__u00A9_((java.lang.Object)(arg1));
                           com.spire.presentation.packages.sprlrca recoveredValue512 = (com.spire.presentation.packages.sprlrca)((java.lang.Object)(recoveredValue511));
                           com.spire.presentation.packages.sprlrca recoveredValue513 = recoveredValue512;
                           joinrecoveredValue514: {
                     if (recoveredValue512 == null) {
                              com.spire.presentation.packages.sprxbca recoveredValue515 = com.spire.presentation.packages.sprxbca.spr_u21A0__u3028_((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
                              this.spr_u201C_ = recoveredValue515;
                              
                              break joinrecoveredValue514;
                           } else {
                              com.spire.presentation.packages.sprqjy recoveredValue517 = ((com.spire.presentation.packages.sprlrca)(recoveredValue513)).spr_u2031_;
                              if (recoveredValue517 == null) {
                                 com.spire.presentation.packages.sprxbca recoveredValue518 = com.spire.presentation.packages.sprxbca.spr_u21A0__u3028_((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
                                 this.spr_u201C_ = recoveredValue518;
                                 
                                 break joinrecoveredValue514;
                              } else {
                                 tryExitrecoveredValue520: {
                           try {
                                    com.spire.presentation.packages.sprxbca recoveredValue522 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprlrca)(recoveredValue513), (com.spire.presentation.packages.sprgoca)(arg2));
                                    this.spr_u201C_ = recoveredValue522;
                                    
                                    break tryExitrecoveredValue520;
                                 } catch (java.lang.Exception recoveredValue524) {
                                    ((java.lang.Exception)(recoveredValue524)).printStackTrace();
                                    
                                    break tryExitrecoveredValue520;
                                 }
                                 }
                                 
                                 break joinrecoveredValue514;
                              }
                           }
                           }
                           long recoveredValue527 = ((com.spire.presentation.packages.sprenr)(this)).spr_u201D_();
                           ((com.spire.presentation.Shape)(this)).spr_uFE3C_ = recoveredValue527;
                           return;
                        } else {
                           com.spire.presentation.packages.sprepr recoveredValue528 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                           com.spire.presentation.ShapeAdjust[] recoveredValue529 = ((com.spire.presentation.packages.sprepr)(recoveredValue528)).spr_u00A7_;
                           com.spire.presentation.ShapeAdjust recoveredValue537 = new com.spire.presentation.ShapeAdjust((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(("adj")))))).append((int)(recoveredValue363))))).toString())), (long)(0L));
                           int recoveredValue538 = recoveredValue363 + (1);
                           ((java.lang.Object[])(recoveredValue529))[recoveredValue363] = recoveredValue537;
                           int recoveredValue539 = (int)(recoveredValue538);
                           int recoveredValue540 = (int)(recoveredValue538);
                           recoveredValue363 = recoveredValue539;
                           recoveredValue364 = recoveredValue540;
                           continue looprecoveredValue365;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprvqaa recoveredValue541 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u215E__u25A4_();
                     com.spire.presentation.packages.sprfuaa recoveredValue542 = ((com.spire.presentation.packages.sprvqaa)(recoveredValue541)).spr_u25A5__u251F_();
                     int recoveredValue543 = (recoveredValue358 + 327);
                     java.lang.Integer recoveredValue544 = java.lang.Integer.valueOf((int)(recoveredValue543));
                     java.lang.Object recoveredValue545 = ((com.spire.presentation.packages.sprfuaa)(recoveredValue542)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue544));
                     java.lang.Class recoveredValue546 = com.spire.presentation.packages.sprotaa.class;
                     java.lang.Object recoveredValue547 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue545), (java.lang.Class)(recoveredValue546));
                     com.spire.presentation.packages.sprotaa recoveredValue548 = (com.spire.presentation.packages.sprotaa)((java.lang.Object)(recoveredValue547));
                     com.spire.presentation.packages.sprotaa recoveredValue549 = recoveredValue548;
                     joinrecoveredValue550: {
               if (recoveredValue548 == null) {
                        
                        break joinrecoveredValue550;
                     } else {
                        long recoveredValue552 = ((com.spire.presentation.packages.sprotaa)(recoveredValue549)).spr_u2540_();
                        long recoveredValue553 = (recoveredValue552 & 4294967295L);
                        int recoveredValue554 = (int)(recoveredValue553);
                        recoveredValue356[recoveredValue358] = recoveredValue554;
                        
                        break joinrecoveredValue550;
                     }
                     }
                     int recoveredValue556 = recoveredValue358 + (1);
                     int recoveredValue557 = (int)(recoveredValue556);
                     int recoveredValue558 = (int)(recoveredValue556);
                     recoveredValue358 = recoveredValue557;
                     recoveredValue359 = recoveredValue558;
                     continue looprecoveredValue360;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprjoaa recoveredValue559 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u25CF__u258A_();
            com.spire.presentation.packages.sprwvn recoveredValue560 = ((com.spire.presentation.packages.sprjoaa)(recoveredValue559)).spr_u251F__u2556_();
            java.util.Iterator recoveredValue561 = ((com.spire.presentation.packages.sprwvn)(recoveredValue560)).iterator();
            java.util.Iterator recoveredValue562 = recoveredValue561;
            looprecoveredValue563: while (true) {
               boolean recoveredValue564 = ((java.util.Iterator)(recoveredValue562)).hasNext();
               if ((recoveredValue564 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprepr recoveredValue565 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                  com.spire.presentation.ShapeAdjust[] recoveredValue566 = ((com.spire.presentation.packages.sprepr)(recoveredValue565)).spr_u00A7_;
                  if (recoveredValue566 == null) {
                     java.lang.Object recoveredValue567 = null;
                     com.spire.presentation.packages.sprmy recoveredValue568 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u201D_;
                     java.lang.Object recoveredValue569 = ((com.spire.presentation.packages.sprmy)(recoveredValue568)).spr_u2447__u00A9_((java.lang.Object)(arg1));
                     com.spire.presentation.packages.sprlrca recoveredValue570 = (com.spire.presentation.packages.sprlrca)((java.lang.Object)(recoveredValue569));
                     com.spire.presentation.packages.sprlrca recoveredValue571 = recoveredValue570;
                     joinrecoveredValue572: {
               if (recoveredValue570 == null) {
                        com.spire.presentation.packages.sprxbca recoveredValue573 = com.spire.presentation.packages.sprxbca.spr_u21A0__u3028_((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
                        this.spr_u201C_ = recoveredValue573;
                        
                        break joinrecoveredValue572;
                     } else {
                        com.spire.presentation.packages.sprqjy recoveredValue575 = ((com.spire.presentation.packages.sprlrca)(recoveredValue571)).spr_u2031_;
                        if (recoveredValue575 == null) {
                           com.spire.presentation.packages.sprxbca recoveredValue576 = com.spire.presentation.packages.sprxbca.spr_u21A0__u3028_((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
                           this.spr_u201C_ = recoveredValue576;
                           
                           break joinrecoveredValue572;
                        } else {
                           tryExitrecoveredValue578: {
                     try {
                              com.spire.presentation.packages.sprxbca recoveredValue580 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprlrca)(recoveredValue571), (com.spire.presentation.packages.sprgoca)(arg2));
                              this.spr_u201C_ = recoveredValue580;
                              
                              break tryExitrecoveredValue578;
                           } catch (java.lang.Exception recoveredValue582) {
                              ((java.lang.Exception)(recoveredValue582)).printStackTrace();
                              
                              break tryExitrecoveredValue578;
                           }
                           }
                           
                           break joinrecoveredValue572;
                        }
                     }
                     }
                     long recoveredValue585 = ((com.spire.presentation.packages.sprenr)(this)).spr_u201D_();
                     ((com.spire.presentation.Shape)(this)).spr_uFE3C_ = recoveredValue585;
                     return;
                  } else {
                     com.spire.presentation.packages.sprlraa recoveredValue586 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u2582__u2520_();
                     com.spire.presentation.packages.sprgvaa recoveredValue587 = ((com.spire.presentation.packages.sprlraa)(recoveredValue586)).spr_u201D__u253C_();
                     int recoveredValue588 = ((com.spire.presentation.packages.sprgvaa)(recoveredValue587)).spr_u2540_();
                     com.spire.presentation.packages.sprubba recoveredValue589 = com.spire.presentation.packages.sprubba.spr_u2157__u322C__u20DD_((int)(recoveredValue588));
                     com.spire.presentation.packages.sprzkba recoveredValue590 = com.spire.presentation.packages.sprzkba.spr_u251C__u322F__u20E0_((com.spire.presentation.packages.sprubba)(recoveredValue589));
                     com.spire.presentation.packages.sprzkba recoveredValue591 = recoveredValue590;
                     int[] recoveredValue618;
                     joinrecoveredValue592: {
               if (recoveredValue590 == null) {
                        com.spire.presentation.packages.sprepr recoveredValue593 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                        com.spire.presentation.ShapeAdjust[] recoveredValue594 = ((com.spire.presentation.packages.sprepr)(recoveredValue593)).spr_u00A7_;
                        int recoveredValue595 = recoveredValue594.length;
                        int[] recoveredValue596 = new int[recoveredValue595];
                        int[] recoveredValue597 = recoveredValue596;
                        recoveredValue618 = (int[])(recoveredValue597);
                        break joinrecoveredValue592;
                     } else {
                        int[] recoveredValue599 = ((com.spire.presentation.packages.sprraba)(recoveredValue591)).spr_u21A1_;
                        if (recoveredValue599 == null) {
                           com.spire.presentation.packages.sprepr recoveredValue600 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                           com.spire.presentation.ShapeAdjust[] recoveredValue601 = ((com.spire.presentation.packages.sprepr)(recoveredValue600)).spr_u00A7_;
                           int recoveredValue602 = recoveredValue601.length;
                           int[] recoveredValue603 = new int[recoveredValue602];
                           int[] recoveredValue604 = recoveredValue603;
                           recoveredValue618 = (int[])(recoveredValue604);
                           break joinrecoveredValue592;
                        } else {
                           com.spire.presentation.packages.sprepr recoveredValue606 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                           com.spire.presentation.ShapeAdjust[] recoveredValue607 = ((com.spire.presentation.packages.sprepr)(recoveredValue606)).spr_u00A7_;
                           int recoveredValue608 = recoveredValue607.length;
                           int[] recoveredValue609 = ((com.spire.presentation.packages.sprraba)(recoveredValue591)).spr_u21A1_;
                           int recoveredValue610 = recoveredValue609.length;
                           int recoveredValue611 = java.lang.Math.max((int)(recoveredValue608), (int)(recoveredValue610));
                           int[] recoveredValue612 = new int[recoveredValue611];
                           int[] recoveredValue613 = recoveredValue612;
                           int[] recoveredValue614 = ((com.spire.presentation.packages.sprraba)(recoveredValue591)).spr_u21A1_;
                           int[] recoveredValue615 = ((com.spire.presentation.packages.sprraba)(recoveredValue591)).spr_u21A1_;
                           int recoveredValue616 = recoveredValue615.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue614), (int)(0), (java.lang.Object)(recoveredValue613), (int)(0), (int)(recoveredValue616));
                           recoveredValue618 = (int[])(recoveredValue613);
                           break joinrecoveredValue592;
                        }
                     }
                     }
                     int recoveredValue619 = 0;
                     int recoveredValue620 = (int)(recoveredValue619);
                     int recoveredValue621 = (int)(0);
                     looprecoveredValue622: while (true) {
                        int recoveredValue623 = recoveredValue618.length;
                        if (recoveredValue621 >= recoveredValue623) {
                           int recoveredValue624 = 0;
                           int recoveredValue625 = (int)(recoveredValue624);
                           int recoveredValue626 = (int)(0);
                           looprecoveredValue627: while (true) {
                              com.spire.presentation.packages.sprepr recoveredValue628 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                              com.spire.presentation.ShapeAdjust[] recoveredValue629 = ((com.spire.presentation.packages.sprepr)(recoveredValue628)).spr_u00A7_;
                              int recoveredValue630 = recoveredValue629.length;
                              if (recoveredValue626 >= recoveredValue630) {
                                 com.spire.presentation.packages.sprepr recoveredValue631 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                                 com.spire.presentation.ShapeAdjust[] recoveredValue632 = ((com.spire.presentation.packages.sprepr)(recoveredValue631)).spr_u00A7_;
                                 com.spire.presentation.packages.sprepr recoveredValue633 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                                 com.spire.presentation.ShapeType recoveredValue634 = ((com.spire.presentation.packages.sprepr)(recoveredValue633)).spr_u2584__u253D_();
                                 float recoveredValue635 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getWidth();
                                 float recoveredValue636 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getHeight();
                                 com.spire.presentation.packages.spronca.spr_u2534__u2154_((com.spire.presentation.ShapeAdjust[])(recoveredValue632), (com.spire.presentation.ShapeType)(recoveredValue634), (int[])(recoveredValue618), (float)(recoveredValue635), (float)(recoveredValue636));
                                 com.spire.presentation.ShapeType recoveredValue637 = com.spire.presentation.ShapeType.CURVED_ARC;
                                 joinrecoveredValue638: {
                           if (((java.lang.Object)(recoveredValue14)) != ((java.lang.Object)(recoveredValue637))) {
                                    
                                    break joinrecoveredValue638;
                                 } else {
                                    com.spire.presentation.packages.sprepr recoveredValue640 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                                    com.spire.presentation.ShapeAdjust[] recoveredValue641 = ((com.spire.presentation.packages.sprepr)(recoveredValue640)).spr_u00A7_;
                                    com.spire.presentation.ShapeAdjust recoveredValue642 = recoveredValue641[0];
                                    float recoveredValue643 = ((com.spire.presentation.ShapeAdjust)(recoveredValue642)).getValue();
                                    float recoveredValue644 = (recoveredValue643 % 360.0F);
                                    double recoveredValue645 = (double)(recoveredValue644);
                                    double recoveredValue646 = recoveredValue645;
                                    com.spire.presentation.packages.sprepr recoveredValue647 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                                    com.spire.presentation.ShapeAdjust[] recoveredValue648 = ((com.spire.presentation.packages.sprepr)(recoveredValue647)).spr_u00A7_;
                                    com.spire.presentation.ShapeAdjust recoveredValue649 = recoveredValue648[1];
                                    float recoveredValue650 = ((com.spire.presentation.ShapeAdjust)(recoveredValue649)).getValue();
                                    float recoveredValue651 = (recoveredValue650 % 360.0F);
                                    double recoveredValue652 = (double)(recoveredValue651);
                                    double recoveredValue653 = recoveredValue652;
                                    double recoveredValue654 = (recoveredValue646 / 180.0D);
                                    double recoveredValue655 = (recoveredValue654 * 3.141592653589793D);
                                    double recoveredValue656 = recoveredValue655;
                                    double recoveredValue657 = (recoveredValue653 / 180.0D);
                                    double recoveredValue658 = (recoveredValue657 * 3.141592653589793D);
                                    double recoveredValue659 = recoveredValue658;
                                    double recoveredValue660 = java.lang.Math.cos((double)(recoveredValue656));
                                    double recoveredValue661 = (recoveredValue660 / 2.0D);
                                    double recoveredValue662 = (recoveredValue661 + 0.5D);
                                    double recoveredValue663 = recoveredValue662;
                                    double recoveredValue664 = java.lang.Math.sin((double)(recoveredValue656));
                                    double recoveredValue665 = (recoveredValue664 / 2.0D);
                                    double recoveredValue666 = (recoveredValue665 + 0.5D);
                                    double recoveredValue667 = recoveredValue666;
                                    double recoveredValue668 = java.lang.Math.cos((double)(recoveredValue659));
                                    double recoveredValue669 = (recoveredValue668 / 2.0D);
                                    double recoveredValue670 = (recoveredValue669 + 0.5D);
                                    double recoveredValue671 = recoveredValue670;
                                    double recoveredValue672 = java.lang.Math.sin((double)(recoveredValue659));
                                    double recoveredValue673 = (recoveredValue672 / 2.0D);
                                    double recoveredValue674 = (recoveredValue673 + 0.5D);
                                    double recoveredValue675 = recoveredValue674;
                                    double recoveredValue676 = java.lang.Math.min((double)(recoveredValue663), (double)(recoveredValue671));
                                    double recoveredValue677 = recoveredValue676;
                                    double recoveredValue678 = java.lang.Math.min((double)(recoveredValue667), (double)(recoveredValue675));
                                    double recoveredValue679 = recoveredValue678;
                                    double recoveredValue680 = java.lang.Math.max((double)(recoveredValue663), (double)(recoveredValue671));
                                    double recoveredValue681 = recoveredValue680;
                                    double recoveredValue682 = java.lang.Math.max((double)(recoveredValue667), (double)(recoveredValue675));
                                    double recoveredValue683 = recoveredValue682;
                                    int recoveredValue684 = (recoveredValue677 > 0.5D ? 1 : recoveredValue677 == 0.5D ? 0 : -1);
                                    double recoveredValue689;
                                    joinrecoveredValue685: {
                              if (recoveredValue684 <= 0) {
                                       recoveredValue689 = (double)(recoveredValue677);
                                       break joinrecoveredValue685;
                                    } else {
                                       double recoveredValue687 = 0.5D;
                                       recoveredValue689 = (double)(recoveredValue687);
                                       break joinrecoveredValue685;
                                    }
                                    }
                                    int recoveredValue690 = (recoveredValue681 < 0.5D ? -1 : recoveredValue681 == 0.5D ? 0 : 1);
                                    double recoveredValue695;
                                    joinrecoveredValue691: {
                              if (recoveredValue690 >= 0) {
                                       recoveredValue695 = (double)(recoveredValue681);
                                       break joinrecoveredValue691;
                                    } else {
                                       double recoveredValue693 = 0.5D;
                                       recoveredValue695 = (double)(recoveredValue693);
                                       break joinrecoveredValue691;
                                    }
                                    }
                                    int recoveredValue696 = (recoveredValue679 > 0.5D ? 1 : recoveredValue679 == 0.5D ? 0 : -1);
                                    double recoveredValue701;
                                    joinrecoveredValue697: {
                              if (recoveredValue696 <= 0) {
                                       recoveredValue701 = (double)(recoveredValue679);
                                       break joinrecoveredValue697;
                                    } else {
                                       double recoveredValue699 = 0.5D;
                                       recoveredValue701 = (double)(recoveredValue699);
                                       break joinrecoveredValue697;
                                    }
                                    }
                                    int recoveredValue702 = (recoveredValue683 < 0.5D ? -1 : recoveredValue683 == 0.5D ? 0 : 1);
                                    double recoveredValue707;
                                    joinrecoveredValue703: {
                              if (recoveredValue702 >= 0) {
                                       recoveredValue707 = (double)(recoveredValue683);
                                       break joinrecoveredValue703;
                                    } else {
                                       double recoveredValue705 = 0.5D;
                                       recoveredValue707 = (double)(recoveredValue705);
                                       break joinrecoveredValue703;
                                    }
                                    }
                                    int recoveredValue708 = (recoveredValue646 > recoveredValue653 ? 1 : recoveredValue646 == recoveredValue653 ? 0 : -1);
                                    double recoveredValue714;
                                    joinrecoveredValue709: {
                              if (recoveredValue708 <= 0) {
                                       recoveredValue714 = (double)(recoveredValue653);
                                       break joinrecoveredValue709;
                                    } else {
                                       double recoveredValue711 = (recoveredValue653 + 360.0D);
                                       double recoveredValue712 = recoveredValue711;
                                       recoveredValue714 = (double)(recoveredValue712);
                                       break joinrecoveredValue709;
                                    }
                                    }
                                    int recoveredValue715 = (recoveredValue714 > 360.0D ? 1 : recoveredValue714 == 360.0D ? 0 : -1);
                                    double recoveredValue720;
                                    joinrecoveredValue716: {
                              if (recoveredValue715 <= 0) {
                                       recoveredValue720 = (double)(recoveredValue695);
                                       break joinrecoveredValue716;
                                    } else {
                                       double recoveredValue718 = 1.0D;
                                       recoveredValue720 = (double)(recoveredValue718);
                                       break joinrecoveredValue716;
                                    }
                                    }
                                    int recoveredValue721 = (recoveredValue646 < 90.0D ? -1 : recoveredValue646 == 90.0D ? 0 : 1);
                                    double recoveredValue728;
                                    joinrecoveredValue722: {
                              if (recoveredValue721 >= 0) {
                                       recoveredValue728 = (double)(recoveredValue707);
                                       break joinrecoveredValue722;
                                    } else {
                                       int recoveredValue724 = (recoveredValue714 > 90.0D ? 1 : recoveredValue714 == 90.0D ? 0 : -1);
                                       if (recoveredValue724 <= 0) {
                                          recoveredValue728 = (double)(recoveredValue707);
                                          break joinrecoveredValue722;
                                       } else {
                                          double recoveredValue726 = 1.0D;
                                          recoveredValue728 = (double)(recoveredValue726);
                                          break joinrecoveredValue722;
                                       }
                                    }
                                    }
                                    int recoveredValue729 = (recoveredValue646 < 180.0D ? -1 : recoveredValue646 == 180.0D ? 0 : 1);
                                    double recoveredValue736;
                                    joinrecoveredValue730: {
                              if (recoveredValue729 >= 0) {
                                       recoveredValue736 = (double)(recoveredValue689);
                                       break joinrecoveredValue730;
                                    } else {
                                       int recoveredValue732 = (recoveredValue714 > 180.0D ? 1 : recoveredValue714 == 180.0D ? 0 : -1);
                                       if (recoveredValue732 <= 0) {
                                          recoveredValue736 = (double)(recoveredValue689);
                                          break joinrecoveredValue730;
                                       } else {
                                          double recoveredValue734 = 0.0D;
                                          recoveredValue736 = (double)(recoveredValue734);
                                          break joinrecoveredValue730;
                                       }
                                    }
                                    }
                                    int recoveredValue737 = (recoveredValue646 < 270.0D ? -1 : recoveredValue646 == 270.0D ? 0 : 1);
                                    double recoveredValue744;
                                    joinrecoveredValue738: {
                              if (recoveredValue737 >= 0) {
                                       recoveredValue744 = (double)(recoveredValue701);
                                       break joinrecoveredValue738;
                                    } else {
                                       int recoveredValue740 = (recoveredValue714 > 270.0D ? 1 : recoveredValue714 == 270.0D ? 0 : -1);
                                       if (recoveredValue740 <= 0) {
                                          recoveredValue744 = (double)(recoveredValue701);
                                          break joinrecoveredValue738;
                                       } else {
                                          double recoveredValue742 = 0.0D;
                                          recoveredValue744 = (double)(recoveredValue742);
                                          break joinrecoveredValue738;
                                       }
                                    }
                                    }
                                    float recoveredValue745 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getWidth();
                                    double recoveredValue746 = (double)(recoveredValue745);
                                    double recoveredValue747 = (recoveredValue720 - recoveredValue736);
                                    double recoveredValue748 = (recoveredValue746 / recoveredValue747);
                                    double recoveredValue749 = recoveredValue748;
                                    float recoveredValue750 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getHeight();
                                    double recoveredValue751 = (double)(recoveredValue750);
                                    double recoveredValue752 = (recoveredValue728 - recoveredValue744);
                                    double recoveredValue753 = (recoveredValue751 / recoveredValue752);
                                    double recoveredValue754 = recoveredValue753;
                                    float recoveredValue755 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getLeft();
                                    double recoveredValue756 = (double)(recoveredValue755);
                                    double recoveredValue757 = (recoveredValue736 * recoveredValue749);
                                    double recoveredValue758 = (recoveredValue756 - recoveredValue757);
                                    double recoveredValue759 = recoveredValue758;
                                    float recoveredValue760 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getTop();
                                    double recoveredValue761 = (double)(recoveredValue760);
                                    double recoveredValue762 = (recoveredValue744 * recoveredValue754);
                                    double recoveredValue763 = (recoveredValue761 - recoveredValue762);
                                    double recoveredValue764 = recoveredValue763;
                                    com.spire.presentation.drawing.GraphicFrame recoveredValue769 = new com.spire.presentation.drawing.GraphicFrame((double)(recoveredValue759), (double)(recoveredValue764), (double)(recoveredValue749), (double)(recoveredValue754), (boolean)((((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).isFlipX())), (boolean)((((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).isFlipY())), (float)((((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getRotation())));
                                    ((com.spire.presentation.packages.sprenr)(this)).setFrame((com.spire.presentation.drawing.GraphicFrame)(recoveredValue769));
                                    
                                    break joinrecoveredValue638;
                                 }
                                 }
                                 java.lang.Object recoveredValue771 = null;
                                 com.spire.presentation.packages.sprmy recoveredValue772 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u201D_;
                                 java.lang.Object recoveredValue773 = ((com.spire.presentation.packages.sprmy)(recoveredValue772)).spr_u2447__u00A9_((java.lang.Object)(arg1));
                                 com.spire.presentation.packages.sprlrca recoveredValue774 = (com.spire.presentation.packages.sprlrca)((java.lang.Object)(recoveredValue773));
                                 com.spire.presentation.packages.sprlrca recoveredValue775 = recoveredValue774;
                                 joinrecoveredValue776: {
                           if (recoveredValue774 == null) {
                                    com.spire.presentation.packages.sprxbca recoveredValue777 = com.spire.presentation.packages.sprxbca.spr_u21A0__u3028_((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
                                    this.spr_u201C_ = recoveredValue777;
                                    
                                    break joinrecoveredValue776;
                                 } else {
                                    com.spire.presentation.packages.sprqjy recoveredValue779 = ((com.spire.presentation.packages.sprlrca)(recoveredValue775)).spr_u2031_;
                                    if (recoveredValue779 == null) {
                                       com.spire.presentation.packages.sprxbca recoveredValue780 = com.spire.presentation.packages.sprxbca.spr_u21A0__u3028_((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
                                       this.spr_u201C_ = recoveredValue780;
                                       
                                       break joinrecoveredValue776;
                                    } else {
                                       tryExitrecoveredValue782: {
                                 try {
                                          com.spire.presentation.packages.sprxbca recoveredValue784 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprlrca)(recoveredValue775), (com.spire.presentation.packages.sprgoca)(arg2));
                                          this.spr_u201C_ = recoveredValue784;
                                          
                                          break tryExitrecoveredValue782;
                                       } catch (java.lang.Exception recoveredValue786) {
                                          ((java.lang.Exception)(recoveredValue786)).printStackTrace();
                                          
                                          break tryExitrecoveredValue782;
                                       }
                                       }
                                       
                                       break joinrecoveredValue776;
                                    }
                                 }
                                 }
                                 long recoveredValue789 = ((com.spire.presentation.packages.sprenr)(this)).spr_u201D_();
                                 ((com.spire.presentation.Shape)(this)).spr_uFE3C_ = recoveredValue789;
                                 return;
                              } else {
                                 com.spire.presentation.packages.sprepr recoveredValue790 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                                 com.spire.presentation.ShapeAdjust[] recoveredValue791 = ((com.spire.presentation.packages.sprepr)(recoveredValue790)).spr_u00A7_;
                                 com.spire.presentation.ShapeAdjust recoveredValue799 = new com.spire.presentation.ShapeAdjust((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(("adj")))))).append((int)(recoveredValue625))))).toString())), (long)(0L));
                                 int recoveredValue800 = recoveredValue625 + (1);
                                 ((java.lang.Object[])(recoveredValue791))[recoveredValue625] = recoveredValue799;
                                 int recoveredValue801 = (int)(recoveredValue800);
                                 int recoveredValue802 = (int)(recoveredValue800);
                                 recoveredValue625 = recoveredValue801;
                                 recoveredValue626 = recoveredValue802;
                                 continue looprecoveredValue627;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprvqaa recoveredValue803 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u215E__u25A4_();
                           com.spire.presentation.packages.sprfuaa recoveredValue804 = ((com.spire.presentation.packages.sprvqaa)(recoveredValue803)).spr_u25A5__u251F_();
                           int recoveredValue805 = (recoveredValue620 + 327);
                           java.lang.Integer recoveredValue806 = java.lang.Integer.valueOf((int)(recoveredValue805));
                           java.lang.Object recoveredValue807 = ((com.spire.presentation.packages.sprfuaa)(recoveredValue804)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue806));
                           java.lang.Class recoveredValue808 = com.spire.presentation.packages.sprotaa.class;
                           java.lang.Object recoveredValue809 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue807), (java.lang.Class)(recoveredValue808));
                           com.spire.presentation.packages.sprotaa recoveredValue810 = (com.spire.presentation.packages.sprotaa)((java.lang.Object)(recoveredValue809));
                           com.spire.presentation.packages.sprotaa recoveredValue811 = recoveredValue810;
                           joinrecoveredValue812: {
                     if (recoveredValue810 == null) {
                              
                              break joinrecoveredValue812;
                           } else {
                              long recoveredValue814 = ((com.spire.presentation.packages.sprotaa)(recoveredValue811)).spr_u2540_();
                              long recoveredValue815 = (recoveredValue814 & 4294967295L);
                              int recoveredValue816 = (int)(recoveredValue815);
                              recoveredValue618[recoveredValue620] = recoveredValue816;
                              
                              break joinrecoveredValue812;
                           }
                           }
                           int recoveredValue818 = recoveredValue620 + (1);
                           int recoveredValue819 = (int)(recoveredValue818);
                           int recoveredValue820 = (int)(recoveredValue818);
                           recoveredValue620 = recoveredValue819;
                           recoveredValue621 = recoveredValue820;
                           continue looprecoveredValue622;
                        }
                     }
                  }
               } else {
                  java.lang.Object recoveredValue821 = ((java.util.Iterator)(recoveredValue562)).next();
                  java.lang.Object recoveredValue822 = recoveredValue821;
                  boolean recoveredValue823 = ((java.lang.Object)(recoveredValue821) instanceof com.spire.presentation.packages.sprfwy);
                  if ((recoveredValue823 ? 1 : 0) == 0) {
                     continue looprecoveredValue563;
                  } else {
                     com.spire.presentation.packages.sprfwy recoveredValue824 = (com.spire.presentation.packages.sprfwy)((java.lang.Object)(recoveredValue822));
                     com.spire.presentation.packages.sprfwy recoveredValue825 = recoveredValue824;
                     com.spire.presentation.packages.sprrcz recoveredValue826 = ((com.spire.presentation.packages.sprfwy)(recoveredValue824)).spr_u2584__u2587_();
                     com.spire.presentation.packages.sprrcz recoveredValue827 = recoveredValue826;
                     if (recoveredValue826 == null) {
                        continue looprecoveredValue563;
                     } else {
                        long recoveredValue828 = ((com.spire.presentation.packages.sprrcz)(recoveredValue827)).spr_u2528__u258F_();
                        int recoveredValue829 = (recoveredValue828 > 0L ? 1 : recoveredValue828 == 0L ? 0 : -1);
                        if (recoveredValue829 <= 0) {
                           continue looprecoveredValue563;
                        } else {
                           com.spire.presentation.packages.sprtxba recoveredValue830 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u00B6_;
                           com.spire.presentation.ClickHyperlink recoveredValue831 = com.spire.presentation.ClickHyperlink.spr_u2547__u2157_((com.spire.presentation.packages.sprrcz)(recoveredValue827), (com.spire.presentation.packages.sprtxba)(recoveredValue830));
                           ((com.spire.presentation.packages.sprenr)(this)).setClick((com.spire.presentation.ClickHyperlink)(recoveredValue831));
                           com.spire.presentation.packages.sprepr recoveredValue832 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                           com.spire.presentation.ShapeAdjust[] recoveredValue833 = ((com.spire.presentation.packages.sprepr)(recoveredValue832)).spr_u00A7_;
                           if (recoveredValue833 == null) {
                              java.lang.Object recoveredValue834 = null;
                              com.spire.presentation.packages.sprmy recoveredValue835 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u201D_;
                              java.lang.Object recoveredValue836 = ((com.spire.presentation.packages.sprmy)(recoveredValue835)).spr_u2447__u00A9_((java.lang.Object)(arg1));
                              com.spire.presentation.packages.sprlrca recoveredValue837 = (com.spire.presentation.packages.sprlrca)((java.lang.Object)(recoveredValue836));
                              com.spire.presentation.packages.sprlrca recoveredValue838 = recoveredValue837;
                              joinrecoveredValue839: {
                        if (recoveredValue837 == null) {
                                 com.spire.presentation.packages.sprxbca recoveredValue840 = com.spire.presentation.packages.sprxbca.spr_u21A0__u3028_((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
                                 this.spr_u201C_ = recoveredValue840;
                                 
                                 break joinrecoveredValue839;
                              } else {
                                 com.spire.presentation.packages.sprqjy recoveredValue842 = ((com.spire.presentation.packages.sprlrca)(recoveredValue838)).spr_u2031_;
                                 if (recoveredValue842 == null) {
                                    com.spire.presentation.packages.sprxbca recoveredValue843 = com.spire.presentation.packages.sprxbca.spr_u21A0__u3028_((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
                                    this.spr_u201C_ = recoveredValue843;
                                    
                                    break joinrecoveredValue839;
                                 } else {
                                    tryExitrecoveredValue845: {
                              try {
                                       com.spire.presentation.packages.sprxbca recoveredValue847 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprlrca)(recoveredValue838), (com.spire.presentation.packages.sprgoca)(arg2));
                                       this.spr_u201C_ = recoveredValue847;
                                       
                                       break tryExitrecoveredValue845;
                                    } catch (java.lang.Exception recoveredValue849) {
                                       ((java.lang.Exception)(recoveredValue849)).printStackTrace();
                                       
                                       break tryExitrecoveredValue845;
                                    }
                                    }
                                    
                                    break joinrecoveredValue839;
                                 }
                              }
                              }
                              long recoveredValue852 = ((com.spire.presentation.packages.sprenr)(this)).spr_u201D_();
                              ((com.spire.presentation.Shape)(this)).spr_uFE3C_ = recoveredValue852;
                              return;
                           } else {
                              com.spire.presentation.packages.sprlraa recoveredValue853 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u2582__u2520_();
                              com.spire.presentation.packages.sprgvaa recoveredValue854 = ((com.spire.presentation.packages.sprlraa)(recoveredValue853)).spr_u201D__u253C_();
                              int recoveredValue855 = ((com.spire.presentation.packages.sprgvaa)(recoveredValue854)).spr_u2540_();
                              com.spire.presentation.packages.sprubba recoveredValue856 = com.spire.presentation.packages.sprubba.spr_u2157__u322C__u20DD_((int)(recoveredValue855));
                              com.spire.presentation.packages.sprzkba recoveredValue857 = com.spire.presentation.packages.sprzkba.spr_u251C__u322F__u20E0_((com.spire.presentation.packages.sprubba)(recoveredValue856));
                              com.spire.presentation.packages.sprzkba recoveredValue858 = recoveredValue857;
                              int[] recoveredValue885;
                              joinrecoveredValue859: {
                        if (recoveredValue857 == null) {
                                 com.spire.presentation.packages.sprepr recoveredValue860 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                                 com.spire.presentation.ShapeAdjust[] recoveredValue861 = ((com.spire.presentation.packages.sprepr)(recoveredValue860)).spr_u00A7_;
                                 int recoveredValue862 = recoveredValue861.length;
                                 int[] recoveredValue863 = new int[recoveredValue862];
                                 int[] recoveredValue864 = recoveredValue863;
                                 recoveredValue885 = (int[])(recoveredValue864);
                                 break joinrecoveredValue859;
                              } else {
                                 int[] recoveredValue866 = ((com.spire.presentation.packages.sprraba)(recoveredValue858)).spr_u21A1_;
                                 if (recoveredValue866 == null) {
                                    com.spire.presentation.packages.sprepr recoveredValue867 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                                    com.spire.presentation.ShapeAdjust[] recoveredValue868 = ((com.spire.presentation.packages.sprepr)(recoveredValue867)).spr_u00A7_;
                                    int recoveredValue869 = recoveredValue868.length;
                                    int[] recoveredValue870 = new int[recoveredValue869];
                                    int[] recoveredValue871 = recoveredValue870;
                                    recoveredValue885 = (int[])(recoveredValue871);
                                    break joinrecoveredValue859;
                                 } else {
                                    com.spire.presentation.packages.sprepr recoveredValue873 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                                    com.spire.presentation.ShapeAdjust[] recoveredValue874 = ((com.spire.presentation.packages.sprepr)(recoveredValue873)).spr_u00A7_;
                                    int recoveredValue875 = recoveredValue874.length;
                                    int[] recoveredValue876 = ((com.spire.presentation.packages.sprraba)(recoveredValue858)).spr_u21A1_;
                                    int recoveredValue877 = recoveredValue876.length;
                                    int recoveredValue878 = java.lang.Math.max((int)(recoveredValue875), (int)(recoveredValue877));
                                    int[] recoveredValue879 = new int[recoveredValue878];
                                    int[] recoveredValue880 = recoveredValue879;
                                    int[] recoveredValue881 = ((com.spire.presentation.packages.sprraba)(recoveredValue858)).spr_u21A1_;
                                    int[] recoveredValue882 = ((com.spire.presentation.packages.sprraba)(recoveredValue858)).spr_u21A1_;
                                    int recoveredValue883 = recoveredValue882.length;
                                    java.lang.System.arraycopy((java.lang.Object)(recoveredValue881), (int)(0), (java.lang.Object)(recoveredValue880), (int)(0), (int)(recoveredValue883));
                                    recoveredValue885 = (int[])(recoveredValue880);
                                    break joinrecoveredValue859;
                                 }
                              }
                              }
                              int recoveredValue886 = 0;
                              int recoveredValue887 = (int)(recoveredValue886);
                              int recoveredValue888 = (int)(0);
                              looprecoveredValue889: while (true) {
                                 int recoveredValue890 = recoveredValue885.length;
                                 if (recoveredValue888 >= recoveredValue890) {
                                    int recoveredValue891 = 0;
                                    int recoveredValue892 = (int)(recoveredValue891);
                                    int recoveredValue893 = (int)(0);
                                    looprecoveredValue894: while (true) {
                                       com.spire.presentation.packages.sprepr recoveredValue895 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                                       com.spire.presentation.ShapeAdjust[] recoveredValue896 = ((com.spire.presentation.packages.sprepr)(recoveredValue895)).spr_u00A7_;
                                       int recoveredValue897 = recoveredValue896.length;
                                       if (recoveredValue893 >= recoveredValue897) {
                                          com.spire.presentation.packages.sprepr recoveredValue898 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                                          com.spire.presentation.ShapeAdjust[] recoveredValue899 = ((com.spire.presentation.packages.sprepr)(recoveredValue898)).spr_u00A7_;
                                          com.spire.presentation.packages.sprepr recoveredValue900 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                                          com.spire.presentation.ShapeType recoveredValue901 = ((com.spire.presentation.packages.sprepr)(recoveredValue900)).spr_u2584__u253D_();
                                          float recoveredValue902 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getWidth();
                                          float recoveredValue903 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getHeight();
                                          com.spire.presentation.packages.spronca.spr_u2534__u2154_((com.spire.presentation.ShapeAdjust[])(recoveredValue899), (com.spire.presentation.ShapeType)(recoveredValue901), (int[])(recoveredValue885), (float)(recoveredValue902), (float)(recoveredValue903));
                                          com.spire.presentation.ShapeType recoveredValue904 = com.spire.presentation.ShapeType.CURVED_ARC;
                                          joinrecoveredValue905: {
                                    if (((java.lang.Object)(recoveredValue14)) != ((java.lang.Object)(recoveredValue904))) {
                                             
                                             break joinrecoveredValue905;
                                          } else {
                                             com.spire.presentation.packages.sprepr recoveredValue907 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                                             com.spire.presentation.ShapeAdjust[] recoveredValue908 = ((com.spire.presentation.packages.sprepr)(recoveredValue907)).spr_u00A7_;
                                             com.spire.presentation.ShapeAdjust recoveredValue909 = recoveredValue908[0];
                                             float recoveredValue910 = ((com.spire.presentation.ShapeAdjust)(recoveredValue909)).getValue();
                                             float recoveredValue911 = (recoveredValue910 % 360.0F);
                                             double recoveredValue912 = (double)(recoveredValue911);
                                             double recoveredValue913 = recoveredValue912;
                                             com.spire.presentation.packages.sprepr recoveredValue914 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                                             com.spire.presentation.ShapeAdjust[] recoveredValue915 = ((com.spire.presentation.packages.sprepr)(recoveredValue914)).spr_u00A7_;
                                             com.spire.presentation.ShapeAdjust recoveredValue916 = recoveredValue915[1];
                                             float recoveredValue917 = ((com.spire.presentation.ShapeAdjust)(recoveredValue916)).getValue();
                                             float recoveredValue918 = (recoveredValue917 % 360.0F);
                                             double recoveredValue919 = (double)(recoveredValue918);
                                             double recoveredValue920 = recoveredValue919;
                                             double recoveredValue921 = (recoveredValue913 / 180.0D);
                                             double recoveredValue922 = (recoveredValue921 * 3.141592653589793D);
                                             double recoveredValue923 = recoveredValue922;
                                             double recoveredValue924 = (recoveredValue920 / 180.0D);
                                             double recoveredValue925 = (recoveredValue924 * 3.141592653589793D);
                                             double recoveredValue926 = recoveredValue925;
                                             double recoveredValue927 = java.lang.Math.cos((double)(recoveredValue923));
                                             double recoveredValue928 = (recoveredValue927 / 2.0D);
                                             double recoveredValue929 = (recoveredValue928 + 0.5D);
                                             double recoveredValue930 = recoveredValue929;
                                             double recoveredValue931 = java.lang.Math.sin((double)(recoveredValue923));
                                             double recoveredValue932 = (recoveredValue931 / 2.0D);
                                             double recoveredValue933 = (recoveredValue932 + 0.5D);
                                             double recoveredValue934 = recoveredValue933;
                                             double recoveredValue935 = java.lang.Math.cos((double)(recoveredValue926));
                                             double recoveredValue936 = (recoveredValue935 / 2.0D);
                                             double recoveredValue937 = (recoveredValue936 + 0.5D);
                                             double recoveredValue938 = recoveredValue937;
                                             double recoveredValue939 = java.lang.Math.sin((double)(recoveredValue926));
                                             double recoveredValue940 = (recoveredValue939 / 2.0D);
                                             double recoveredValue941 = (recoveredValue940 + 0.5D);
                                             double recoveredValue942 = recoveredValue941;
                                             double recoveredValue943 = java.lang.Math.min((double)(recoveredValue930), (double)(recoveredValue938));
                                             double recoveredValue944 = recoveredValue943;
                                             double recoveredValue945 = java.lang.Math.min((double)(recoveredValue934), (double)(recoveredValue942));
                                             double recoveredValue946 = recoveredValue945;
                                             double recoveredValue947 = java.lang.Math.max((double)(recoveredValue930), (double)(recoveredValue938));
                                             double recoveredValue948 = recoveredValue947;
                                             double recoveredValue949 = java.lang.Math.max((double)(recoveredValue934), (double)(recoveredValue942));
                                             double recoveredValue950 = recoveredValue949;
                                             int recoveredValue951 = (recoveredValue944 > 0.5D ? 1 : recoveredValue944 == 0.5D ? 0 : -1);
                                             double recoveredValue956;
                                             joinrecoveredValue952: {
                                       if (recoveredValue951 <= 0) {
                                                recoveredValue956 = (double)(recoveredValue944);
                                                break joinrecoveredValue952;
                                             } else {
                                                double recoveredValue954 = 0.5D;
                                                recoveredValue956 = (double)(recoveredValue954);
                                                break joinrecoveredValue952;
                                             }
                                             }
                                             int recoveredValue957 = (recoveredValue948 < 0.5D ? -1 : recoveredValue948 == 0.5D ? 0 : 1);
                                             double recoveredValue962;
                                             joinrecoveredValue958: {
                                       if (recoveredValue957 >= 0) {
                                                recoveredValue962 = (double)(recoveredValue948);
                                                break joinrecoveredValue958;
                                             } else {
                                                double recoveredValue960 = 0.5D;
                                                recoveredValue962 = (double)(recoveredValue960);
                                                break joinrecoveredValue958;
                                             }
                                             }
                                             int recoveredValue963 = (recoveredValue946 > 0.5D ? 1 : recoveredValue946 == 0.5D ? 0 : -1);
                                             double recoveredValue968;
                                             joinrecoveredValue964: {
                                       if (recoveredValue963 <= 0) {
                                                recoveredValue968 = (double)(recoveredValue946);
                                                break joinrecoveredValue964;
                                             } else {
                                                double recoveredValue966 = 0.5D;
                                                recoveredValue968 = (double)(recoveredValue966);
                                                break joinrecoveredValue964;
                                             }
                                             }
                                             int recoveredValue969 = (recoveredValue950 < 0.5D ? -1 : recoveredValue950 == 0.5D ? 0 : 1);
                                             double recoveredValue974;
                                             joinrecoveredValue970: {
                                       if (recoveredValue969 >= 0) {
                                                recoveredValue974 = (double)(recoveredValue950);
                                                break joinrecoveredValue970;
                                             } else {
                                                double recoveredValue972 = 0.5D;
                                                recoveredValue974 = (double)(recoveredValue972);
                                                break joinrecoveredValue970;
                                             }
                                             }
                                             int recoveredValue975 = (recoveredValue913 > recoveredValue920 ? 1 : recoveredValue913 == recoveredValue920 ? 0 : -1);
                                             double recoveredValue981;
                                             joinrecoveredValue976: {
                                       if (recoveredValue975 <= 0) {
                                                recoveredValue981 = (double)(recoveredValue920);
                                                break joinrecoveredValue976;
                                             } else {
                                                double recoveredValue978 = (recoveredValue920 + 360.0D);
                                                double recoveredValue979 = recoveredValue978;
                                                recoveredValue981 = (double)(recoveredValue979);
                                                break joinrecoveredValue976;
                                             }
                                             }
                                             int recoveredValue982 = (recoveredValue981 > 360.0D ? 1 : recoveredValue981 == 360.0D ? 0 : -1);
                                             double recoveredValue987;
                                             joinrecoveredValue983: {
                                       if (recoveredValue982 <= 0) {
                                                recoveredValue987 = (double)(recoveredValue962);
                                                break joinrecoveredValue983;
                                             } else {
                                                double recoveredValue985 = 1.0D;
                                                recoveredValue987 = (double)(recoveredValue985);
                                                break joinrecoveredValue983;
                                             }
                                             }
                                             int recoveredValue988 = (recoveredValue913 < 90.0D ? -1 : recoveredValue913 == 90.0D ? 0 : 1);
                                             double recoveredValue995;
                                             joinrecoveredValue989: {
                                       if (recoveredValue988 >= 0) {
                                                recoveredValue995 = (double)(recoveredValue974);
                                                break joinrecoveredValue989;
                                             } else {
                                                int recoveredValue991 = (recoveredValue981 > 90.0D ? 1 : recoveredValue981 == 90.0D ? 0 : -1);
                                                if (recoveredValue991 <= 0) {
                                                   recoveredValue995 = (double)(recoveredValue974);
                                                   break joinrecoveredValue989;
                                                } else {
                                                   double recoveredValue993 = 1.0D;
                                                   recoveredValue995 = (double)(recoveredValue993);
                                                   break joinrecoveredValue989;
                                                }
                                             }
                                             }
                                             int recoveredValue996 = (recoveredValue913 < 180.0D ? -1 : recoveredValue913 == 180.0D ? 0 : 1);
                                             double recoveredValue1003;
                                             joinrecoveredValue997: {
                                       if (recoveredValue996 >= 0) {
                                                recoveredValue1003 = (double)(recoveredValue956);
                                                break joinrecoveredValue997;
                                             } else {
                                                int recoveredValue999 = (recoveredValue981 > 180.0D ? 1 : recoveredValue981 == 180.0D ? 0 : -1);
                                                if (recoveredValue999 <= 0) {
                                                   recoveredValue1003 = (double)(recoveredValue956);
                                                   break joinrecoveredValue997;
                                                } else {
                                                   double recoveredValue1001 = 0.0D;
                                                   recoveredValue1003 = (double)(recoveredValue1001);
                                                   break joinrecoveredValue997;
                                                }
                                             }
                                             }
                                             int recoveredValue1004 = (recoveredValue913 < 270.0D ? -1 : recoveredValue913 == 270.0D ? 0 : 1);
                                             double recoveredValue1011;
                                             joinrecoveredValue1005: {
                                       if (recoveredValue1004 >= 0) {
                                                recoveredValue1011 = (double)(recoveredValue968);
                                                break joinrecoveredValue1005;
                                             } else {
                                                int recoveredValue1007 = (recoveredValue981 > 270.0D ? 1 : recoveredValue981 == 270.0D ? 0 : -1);
                                                if (recoveredValue1007 <= 0) {
                                                   recoveredValue1011 = (double)(recoveredValue968);
                                                   break joinrecoveredValue1005;
                                                } else {
                                                   double recoveredValue1009 = 0.0D;
                                                   recoveredValue1011 = (double)(recoveredValue1009);
                                                   break joinrecoveredValue1005;
                                                }
                                             }
                                             }
                                             float recoveredValue1012 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getWidth();
                                             double recoveredValue1013 = (double)(recoveredValue1012);
                                             double recoveredValue1014 = (recoveredValue987 - recoveredValue1003);
                                             double recoveredValue1015 = (recoveredValue1013 / recoveredValue1014);
                                             double recoveredValue1016 = recoveredValue1015;
                                             float recoveredValue1017 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getHeight();
                                             double recoveredValue1018 = (double)(recoveredValue1017);
                                             double recoveredValue1019 = (recoveredValue995 - recoveredValue1011);
                                             double recoveredValue1020 = (recoveredValue1018 / recoveredValue1019);
                                             double recoveredValue1021 = recoveredValue1020;
                                             float recoveredValue1022 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getLeft();
                                             double recoveredValue1023 = (double)(recoveredValue1022);
                                             double recoveredValue1024 = (recoveredValue1003 * recoveredValue1016);
                                             double recoveredValue1025 = (recoveredValue1023 - recoveredValue1024);
                                             double recoveredValue1026 = recoveredValue1025;
                                             float recoveredValue1027 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getTop();
                                             double recoveredValue1028 = (double)(recoveredValue1027);
                                             double recoveredValue1029 = (recoveredValue1011 * recoveredValue1021);
                                             double recoveredValue1030 = (recoveredValue1028 - recoveredValue1029);
                                             double recoveredValue1031 = recoveredValue1030;
                                             com.spire.presentation.drawing.GraphicFrame recoveredValue1036 = new com.spire.presentation.drawing.GraphicFrame((double)(recoveredValue1026), (double)(recoveredValue1031), (double)(recoveredValue1016), (double)(recoveredValue1021), (boolean)((((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).isFlipX())), (boolean)((((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).isFlipY())), (float)((((com.spire.presentation.drawing.GraphicFrame)(recoveredValue39)).getRotation())));
                                             ((com.spire.presentation.packages.sprenr)(this)).setFrame((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1036));
                                             
                                             break joinrecoveredValue905;
                                          }
                                          }
                                          java.lang.Object recoveredValue1038 = null;
                                          com.spire.presentation.packages.sprmy recoveredValue1039 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u201D_;
                                          java.lang.Object recoveredValue1040 = ((com.spire.presentation.packages.sprmy)(recoveredValue1039)).spr_u2447__u00A9_((java.lang.Object)(arg1));
                                          com.spire.presentation.packages.sprlrca recoveredValue1041 = (com.spire.presentation.packages.sprlrca)((java.lang.Object)(recoveredValue1040));
                                          com.spire.presentation.packages.sprlrca recoveredValue1042 = recoveredValue1041;
                                          joinrecoveredValue1043: {
                                    if (recoveredValue1041 == null) {
                                             com.spire.presentation.packages.sprxbca recoveredValue1044 = com.spire.presentation.packages.sprxbca.spr_u21A0__u3028_((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
                                             this.spr_u201C_ = recoveredValue1044;
                                             
                                             break joinrecoveredValue1043;
                                          } else {
                                             com.spire.presentation.packages.sprqjy recoveredValue1046 = ((com.spire.presentation.packages.sprlrca)(recoveredValue1042)).spr_u2031_;
                                             if (recoveredValue1046 == null) {
                                                com.spire.presentation.packages.sprxbca recoveredValue1047 = com.spire.presentation.packages.sprxbca.spr_u21A0__u3028_((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
                                                this.spr_u201C_ = recoveredValue1047;
                                                
                                                break joinrecoveredValue1043;
                                             } else {
                                                tryExitrecoveredValue1049: {
                                          try {
                                                   com.spire.presentation.packages.sprxbca recoveredValue1051 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)(this), (com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprlrca)(recoveredValue1042), (com.spire.presentation.packages.sprgoca)(arg2));
                                                   this.spr_u201C_ = recoveredValue1051;
                                                   
                                                   break tryExitrecoveredValue1049;
                                                } catch (java.lang.Exception recoveredValue1053) {
                                                   ((java.lang.Exception)(recoveredValue1053)).printStackTrace();
                                                   
                                                   break tryExitrecoveredValue1049;
                                                }
                                                }
                                                
                                                break joinrecoveredValue1043;
                                             }
                                          }
                                          }
                                          long recoveredValue1056 = ((com.spire.presentation.packages.sprenr)(this)).spr_u201D_();
                                          ((com.spire.presentation.Shape)(this)).spr_uFE3C_ = recoveredValue1056;
                                          return;
                                       } else {
                                          com.spire.presentation.packages.sprepr recoveredValue1057 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                                          com.spire.presentation.ShapeAdjust[] recoveredValue1058 = ((com.spire.presentation.packages.sprepr)(recoveredValue1057)).spr_u00A7_;
                                          com.spire.presentation.ShapeAdjust recoveredValue1066 = new com.spire.presentation.ShapeAdjust((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(("adj")))))).append((int)(recoveredValue892))))).toString())), (long)(0L));
                                          int recoveredValue1067 = recoveredValue892 + (1);
                                          ((java.lang.Object[])(recoveredValue1058))[recoveredValue892] = recoveredValue1066;
                                          int recoveredValue1068 = (int)(recoveredValue1067);
                                          int recoveredValue1069 = (int)(recoveredValue1067);
                                          recoveredValue892 = recoveredValue1068;
                                          recoveredValue893 = recoveredValue1069;
                                          continue looprecoveredValue894;
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprvqaa recoveredValue1070 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u215E__u25A4_();
                                    com.spire.presentation.packages.sprfuaa recoveredValue1071 = ((com.spire.presentation.packages.sprvqaa)(recoveredValue1070)).spr_u25A5__u251F_();
                                    int recoveredValue1072 = (recoveredValue887 + 327);
                                    java.lang.Integer recoveredValue1073 = java.lang.Integer.valueOf((int)(recoveredValue1072));
                                    java.lang.Object recoveredValue1074 = ((com.spire.presentation.packages.sprfuaa)(recoveredValue1071)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue1073));
                                    java.lang.Class recoveredValue1075 = com.spire.presentation.packages.sprotaa.class;
                                    java.lang.Object recoveredValue1076 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1074), (java.lang.Class)(recoveredValue1075));
                                    com.spire.presentation.packages.sprotaa recoveredValue1077 = (com.spire.presentation.packages.sprotaa)((java.lang.Object)(recoveredValue1076));
                                    com.spire.presentation.packages.sprotaa recoveredValue1078 = recoveredValue1077;
                                    joinrecoveredValue1079: {
                              if (recoveredValue1077 == null) {
                                       
                                       break joinrecoveredValue1079;
                                    } else {
                                       long recoveredValue1081 = ((com.spire.presentation.packages.sprotaa)(recoveredValue1078)).spr_u2540_();
                                       long recoveredValue1082 = (recoveredValue1081 & 4294967295L);
                                       int recoveredValue1083 = (int)(recoveredValue1082);
                                       recoveredValue885[recoveredValue887] = recoveredValue1083;
                                       
                                       break joinrecoveredValue1079;
                                    }
                                    }
                                    int recoveredValue1085 = recoveredValue887 + (1);
                                    int recoveredValue1086 = (int)(recoveredValue1085);
                                    int recoveredValue1087 = (int)(recoveredValue1085);
                                    recoveredValue887 = recoveredValue1086;
                                    recoveredValue888 = recoveredValue1087;
                                    continue looprecoveredValue889;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }


   public void spr_u222B__u253F_/* $VF was: spr∫┿ */(Shape[] ashape, float f, float f1) {
      if (this.spr_u201C_ != null) {
         sprphja a = this.spr_u25CD__u253F_/* $VF was: spr◍┿ */(ashape, f, f1);
         GraphicFrame ax = this.getFrame();
         this.setFrame(
            new GraphicFrame(
               ax.getLeft(), ax.getTop(), a.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), ax.isFlipX(), ax.isFlipY(), ax.getRotation()
            )
         );
      }
   }

   private sprgeja spr_u2589__u253F_(GraphicFrame frame, Shape[] prototypes, float[] lm, float[] tm, float[] rm, float[] bm, sprxbca[][] protoFrames) {
      return this.spr_u2046__u2540_(frame.getLeft(), frame.getTop(), frame.getWidth(), frame.getHeight(), prototypes, lm, tm, rm, bm, protoFrames);
   }
}
