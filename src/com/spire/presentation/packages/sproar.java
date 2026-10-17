package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.LinearGradientFill;
import com.spire.presentation.PptObject;
import com.spire.presentation.RelativeRectangle;
import com.spire.presentation.TileFlipMode;
import com.spire.presentation.TriState;
import com.spire.presentation.collections.GradientStopDataCollection;
import com.spire.presentation.drawing.GradientFillFormat;
import com.spire.presentation.drawing.GradientShapeType;
import com.spire.presentation.drawing.GradientStop;
import com.spire.presentation.drawing.GradientStyle;
import java.util.Iterator;

public final class sproar extends PptObject {
   public RelativeRectangle spr_u201C_ = new RelativeRectangle();
   public RelativeRectangle spr_u2018_ = new RelativeRectangle();
   public GradientStopDataCollection spr_u2020_ = new GradientStopDataCollection();
   private LinearGradientFill spr_u2026_;
   public GradientStyle spr_u203C_;
   public TileFlipMode spr_u201D_ = TileFlipMode.UN_DEFINED;
   public GradientShapeType spr_u2031_;

   public GradientStopDataCollection spr_u2543__u00A7_/* $VF was: spr╃§ */() {
      return this.spr_u2020_;
   }

   public TileFlipMode spr_u322D__u20DF__u2539_/* $VF was: spr㈭⃟┹ */() {
      return this.spr_u201D_;
   }

   public void spr_u2556__u2539_/* $VF was: spr╖┹ */(GradientFillFormat gradientfillformat, ActiveSlide activeslide, sprodr sprodr) {
      if (gradientfillformat != null) {
         this.spr_u201D_ = gradientfillformat.spr_u2031_;
         this.spr_u203C_ = gradientfillformat.spr_u2022_;
         this.spr_u2026_.setAngle(gradientfillformat.getLinearGradientFill().spr_u2031_);
         this.spr_u2026_.isScaled(gradientfillformat.getLinearGradientFill().spr_u201D_);
         this.spr_u2031_ = gradientfillformat.spr_u2021_;
         this.spr_u201C_.spr_u2526__u2153_/* $VF was: spr┦⅓ */(gradientfillformat.spr_u2122_);
         this.spr_u2018_.spr_u2526__u2153_/* $VF was: spr┦⅓ */(gradientfillformat.spr_u00A9_);
         this.spr_u2020_.spr_u222D_/* $VF was: spr∭ */();
         Iterator a;
         Iterator iterator1 = a = gradientfillformat.spr_u201D_.iterator();

         while (iterator1.hasNext()) {
            GradientStop ax = (GradientStop)a.next();
            iterator1 = a;
            this.spr_u2020_.spr_u2592__u3020_/* $VF was: spr▒〠 */(ax.getPosition(), ax.getColor().spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr));
         }
      }
   }

   public sproar(GradientFillFormat gradientfillformat, ActiveSlide activeslide, sprodr sprodr) {
      this();
      this.spr_u2505__u2539_/* $VF was: spr┅┹ */(gradientfillformat, activeslide, sprodr);
      this.spr_u2026_ = new LinearGradientFill();
   }

   public GradientStyle spr_u2530__u2539_/* $VF was: spr┰┹ */() {
      return this.spr_u203C_;
   }

   @Override
   public int hashCode() {
      return 33796;
   }

   public void spr_u2505__u2539_/* $VF was: spr┅┹ */(GradientFillFormat gradientfillformat, ActiveSlide activeslide, sprodr sprodr) {
      if (gradientfillformat != null) {
         if (gradientfillformat.spr_u2031_ != TileFlipMode.UN_DEFINED) {
            this.spr_u201D_ = gradientfillformat.spr_u2031_;
         }

         if (gradientfillformat.spr_u2022_ != GradientStyle.NONE) {
            this.spr_u203C_ = gradientfillformat.spr_u2022_;
         }

         if (!Float.isNaN(gradientfillformat.getLinearGradientFill().spr_u2031_)) {
            this.spr_u2026_.setAngle(gradientfillformat.getLinearGradientFill().spr_u2031_);
         }

         if (gradientfillformat.getLinearGradientFill().spr_u201D_ != TriState.NULL) {
            this.spr_u2026_.isScaled(gradientfillformat.getLinearGradientFill().spr_u201D_);
         }

         if (gradientfillformat.spr_u2021_ != GradientShapeType.NONE) {
            this.spr_u2031_ = gradientfillformat.spr_u2021_;
         }

         if (gradientfillformat.spr_u2122_ != null) {
            this.spr_u201C_.spr_u2526__u2153_/* $VF was: spr┦⅓ */(gradientfillformat.spr_u2122_);
         }

         if (gradientfillformat.spr_u00A9_ != null) {
            this.spr_u2018_.spr_u2526__u2153_/* $VF was: spr┦⅓ */(gradientfillformat.spr_u00A9_);
         }

         if (gradientfillformat.spr_u201D_ != null && gradientfillformat.spr_u201D_.getCount() > 0) {
            this.spr_u2020_.spr_u222D_/* $VF was: spr∭ */();
            Iterator a;
            Iterator iterator1 = a = gradientfillformat.spr_u201D_.iterator();

            while (iterator1.hasNext()) {
               GradientStop ax = (GradientStop)a.next();
               iterator1 = a;
               this.spr_u2020_.spr_u2592__u3020_/* $VF was: spr▒〠 */(ax.getPosition(), ax.getColor().spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr));
            }
         }
      }
   }

   public GradientShapeType spr_u2339__u253A_/* $VF was: spr⌹┺ */() {
      return this.spr_u2031_;
   }

   public LinearGradientFill spr_u2544__u2539_/* $VF was: spr╄┹ */() {
      return this.spr_u2026_;
   }

   public sproar() {
      this.spr_u203C_ = GradientStyle.NONE;
      this.spr_u2026_ = new LinearGradientFill();
      this.spr_u2031_ = GradientShapeType.NONE;
      this.spr_u2020_.spr_u222D_/* $VF was: spr∭ */();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean equals(Object object) {
      sproar a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sproar.class)) == null) {
         return super.equals(object);
      }

      if (this.spr_u203C_ != a.spr_u203C_) {
         return false;
      }

      if (this.spr_u2031_ != a.spr_u2031_) {
         return false;
      }

      switch (sprkar.spr_u2031_[this.spr_u2031_.ordinal()]) {
         case 1:
         default:
            return true;
         case 2:

            if (this.spr_u2026_.getAngle() != a.spr_u2026_.getAngle() || this.spr_u2026_.isScaled() != a.spr_u2026_.isScaled()) {
               return false;
            } else if (this.spr_u201D_ == a.spr_u201D_ && this.spr_u2020_.getCount() == this.spr_u2020_.getCount()) {
               int ax;
               for (int j = ax = 0; j < this.spr_u2020_.getCount(); j = ++ax) {
                  if (this.spr_u2020_.get(ax).getPosition() != a.spr_u2020_.get(ax).getPosition() || this.spr_u2020_.get(ax).getColor() != a.spr_u2020_.get(ax).getColor()) {
                     return false;
                  }
               }

               return true;
            } else {
               return false;
            }
         case 3:
         case 4:
            return this.spr_u203C_ == a.spr_u203C_;
      }
   }
}
