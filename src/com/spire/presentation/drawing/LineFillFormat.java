package com.spire.presentation.drawing;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.ISlideComponent;
import com.spire.presentation.KnownColors;
import com.spire.presentation.PptObject;
import com.spire.presentation.Presentation;
import com.spire.presentation.TriState;
import com.spire.presentation.packages.sprefa;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprlfr;
import com.spire.presentation.packages.sprnzq;
import com.spire.presentation.packages.sprusca;
import java.lang.reflect.InvocationTargetException;

public class LineFillFormat extends PptObject implements ISlideComponent, sprefa {
   public ColorFormat spr_u2019_;
   private ISlideComponent spr_u00B6_;
   public GradientFillFormat spr_u201C_;
   public TriState spr_u2018_;
   public ColorFormat spr_u2020_;
   public FillFormatType spr_u2026_ = FillFormatType.UN_DEFINED;
   private static final sprusca spr_u203C_;
   public PatternFillFormat spr_u201D_;
   private static String[] spr_u2031_;

   public void setFillType(FillFormatType fillformattype) {
      if (fillformattype != FillFormatType.PICTURE) {
         this.spr_u2026_ = fillformattype;
      }
   }

   @Override
   public Presentation getPresentation() throws Exception {
      return this.spr_u00B6_ != null ? this.spr_u00B6_.getPresentation() : null;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean equals(Object object) {
      LineFillFormat a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, LineFillFormat.class)) == null) {
         return false;
      }

      if (this.spr_u2026_ != a.spr_u2026_) {
         return false;
      }

      switch (sprnzq.spr_u2031_[this.spr_u2026_.ordinal()]) {
         case 1:
         case 2:
         default:
            return true;
         case 3:

            return this.spr_u201D_ == a.spr_u201D_ && this.spr_u2018_ == a.spr_u2018_;
         case 4:
            if (this.spr_u2019_ == a.spr_u2019_) {
               return true;
            }

            return false;
         case 5:
            return this.spr_u201C_ == a.spr_u201C_ && this.spr_u2018_ == a.spr_u2018_;
      }
   }

   public void spr_u25D0__u2539_/* $VF was: spr◐┹ */(sprlfr sprlfr) {
      this.spr_u2026_ = sprlfr.spr_u2031_;
      this.spr_u2019_.spr_u224C__u2557_/* $VF was: spr≌╗ */(sprlfr.spr_u2020_);

      LineFillFormat linefillformat1;
      label20: {
         try {
            this.spr_u201C_.spr_u253B__u253A_/* $VF was: spr┻┺ */(sprlfr.spr_u2026_);
         } catch (Exception exception) {
            linefillformat1 = this;
            exception.printStackTrace();
            break label20;
         }

         linefillformat1 = this;
      }

      linefillformat1.spr_u201D_.spr_u2519__u2539_/* $VF was: spr┙┹ */(sprlfr.spr_u203C_);
      this.spr_u2018_ = sprlfr.spr_u201D_ ? TriState.TRUE : TriState.FALSE;
   }

   public FillFormatType getFillType() {
      return this.spr_u2026_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr sprhfrx = null;
      int i = 0;
      int j;
      switch (sprnzq.spr_u2031_[this.spr_u2026_.ordinal()]) {
         case 1:
         default:
            sprhfr.spr_u322C__u20DD__u253B_/* $VF was: spr㈬⃝┻ */(spr_u2031_, s);
            j = i;
            break;
         case 2:

            sprhfr.spr_u2536__u253B_/* $VF was: spr┶┻ */(spr_u2031_, "noFill", s);
            j = i;
            break;
         case 3:
            sprhfrx = sprhfr.spr_u2536__u253B_/* $VF was: spr┶┻ */(spr_u2031_, "pattFill", s);
            j = 1;
            this.spr_u201D_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx);
            boolean flag1 = true;
            break;
         case 4:
            sprhfr.spr_u322C__u20DD__u253B_/* $VF was: spr㈬⃝┻ */(spr_u2031_, s);
            j = i;
            this.spr_u2019_.spr_u2447__u2557_/* $VF was: spr⑇╗ */(sprhfr, "solidFill", true);
            break;
         case 5:
            sprhfrx = sprhfr.spr_u2536__u253B_/* $VF was: spr┶┻ */(spr_u2031_, "gradFill", s);
            j = 1;
            this.spr_u201C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx);
            boolean flag = true;
      }

      if (j != 0) {
         sprhfrx.spr_u3004__u253B_/* $VF was: spr〄┻ */("rotWithShape", "", this.spr_u2018_);
      }
   }

   @Override
   public ActiveSlide getSlide() throws Exception {
      return this.spr_u00B6_ != null ? this.spr_u00B6_.getSlide() : null;
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u2031_, s)) == null) {
         this.spr_u2026_ = FillFormatType.UN_DEFINED;
      } else {
         sprhfrx.spr_u251D__u253B_/* $VF was: spr┝┻ */("rotWithShape", "");
         switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            case 0:
            default:
               this.spr_u2026_ = FillFormatType.NONE;
               return;
            case 1:

               this.spr_u2026_ = FillFormatType.SOLID;
               this.spr_u2019_.spr_u252A__u2547_/* $VF was: spr┪╇ */(sprhfrx, false);
               return;
            case 2:
               this.spr_u2026_ = FillFormatType.GRADIENT;

               try {
                  this.spr_u201C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx);
                  return;
               } catch (Exception exception) {
                  exception.printStackTrace();
                  return;
               }
            case 3:
               this.spr_u2026_ = FillFormatType.PATTERN;
               this.spr_u201D_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx);
         }
      }
   }

   @Override
   public int hashCode() {
      return 33793;
   }

   public LineFillFormat(ISlideComponent islidecomponent) {
      this.spr_u2019_ = null;
      this.spr_u2020_ = null;
      this.spr_u201C_ = null;
      this.spr_u201D_ = null;
      this.spr_u2018_ = TriState.NULL;
      this.spr_u00B6_ = null;
      this.spr_u00B6_ = islidecomponent;

      LineFillFormat linefillformat1;
      label14: {
         try {
            this.spr_u2019_ = new ColorFormat(this, KnownColors.BLACK);
         } catch (Exception exception) {
            linefillformat1 = this;
            exception.printStackTrace();
            break label14;
         }

         linefillformat1 = this;
      }

      linefillformat1.spr_u201C_ = new GradientFillFormat(islidecomponent);
      this.spr_u201D_ = new PatternFillFormat(this);
      this.spr_u2018_ = TriState.NULL;
   }

   public PatternFillFormat getPattern() {
      return this.spr_u201D_;
   }

   public GradientFillFormat getGradient() {
      return this.spr_u201C_;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void spr_uFE34__u253A_/* $VF was: spr︴┺ */(LineFillFormat linefillformat1) {
      this.spr_u2026_ = linefillformat1.spr_u2026_;

      LineFillFormat linefillformat2;
      label32: {
         label27: {
            try {
               this.spr_u2019_.spr_u224C__u2557_/* $VF was: spr≌╗ */(linefillformat1.spr_u2019_.spr_u2121__u2539_/* $VF was: spr℡┹ */());
            } catch (Exception exception2) {
               exception2.printStackTrace();

               try {
                  linefillformat2 = this;
                  break label27;
               } catch (Exception exception1) {
                  linefillformat2 = this;
                  exception1.printStackTrace();
                  break label32;
               }
            }

            linefillformat2 = this;
         }

         try {
            linefillformat2.spr_u201C_.spr_u2500__u253A_/* $VF was: spr─┺ */(linefillformat1.spr_u201C_);
         } catch (Exception exception) {
            linefillformat2 = this;
            exception.printStackTrace();
            break label32;
         }

         linefillformat2 = this;
      }

      linefillformat2.spr_u201D_.spr_u2519__u253A_/* $VF was: spr┙┺ */(linefillformat1.spr_u201D_);
      this.spr_u2018_ = linefillformat1.spr_u2018_;
   }

   public TriState getRotateWithShape() {
      return this.spr_u2018_;
   }

   public void setRotateWithShape(TriState tristate) {
      this.spr_u2018_ = tristate;
   }

   public ColorFormat getSolidFillColor() {
      return this.spr_u2019_;
   }

   static {
      String[] astring1 = new String[4];
      boolean flag = true;
      astring1[0] = "noFill";
      astring1[1] = "solidFill";
      astring1[2] = "gradFill";
      astring1[3] = "pattFill";
      spr_u2031_ = astring1;
      String[] astring = new String[4];
      boolean flag1 = true;
      astring[0] = "noFill";
      astring[1] = "solidFill";
      astring[2] = "gradFill";
      astring[3] = "pattFill";
      spr_u203C_ = new sprusca(astring);
   }
}
