package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.Camera;
import com.spire.presentation.LightRig;
import com.spire.presentation.PresetMaterialType;
import com.spire.presentation.ShapeBevelStyle;
import com.spire.presentation.drawing.Backdrop;
import com.spire.presentation.drawing.BevelColorType;
import com.spire.presentation.drawing.FormatThreeD;

public class sprqbca {
   public sprmqja spr_u2122_;
   public Backdrop spr_u2021_;
   public boolean spr_u2022_;
   public ShapeBevelStyle spr_u00AE_;
   public double spr_u00A9_;
   public Camera spr_u2019_;
   public LightRig spr_u00B6_;
   public float spr_u201C_;
   public sprmqja spr_u2018_;
   public ShapeBevelStyle spr_u2020_;
   public double spr_u2026_;
   public BevelColorType spr_u203C_;
   public PresetMaterialType spr_u201D_ = PresetMaterialType.NONE;
   public double spr_u2031_;

   public double spr_u25A0__u2544_/* $VF was: spr■╄ */() {
      return this.spr_u00A9_;
   }

   public double spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */() {
      return this.spr_u2026_;
   }

   public ShapeBevelStyle spr_u21A1__u3028_/* $VF was: spr↡〨 */() {
      return this.spr_u2020_;
   }

   public sprqbca(FormatThreeD formatthreed, ActiveSlide activeslide, sprodr sprodr) {
      this();
      this.spr_u252E__u3028_/* $VF was: spr┮〨 */(formatthreed, activeslide, sprodr);
   }

   public sprmqja spr_u253B__u2544_/* $VF was: spr┻╄ */() {
      return this.spr_u2122_;
   }

   public void spr_u252E__u3028_/* $VF was: spr┮〨 */(FormatThreeD formatthreed, ActiveSlide activeslide, sprodr sprodr) {
      if (formatthreed != null) {
         if (!Double.isNaN(formatthreed.getShapeThreeD().spr_u201D_)) {
            this.spr_u2031_ = formatthreed.getShapeThreeD().spr_u201D_;
         }

         if (!Double.isNaN(formatthreed.getShapeThreeD().spr_u2020_)) {
            this.spr_u00A9_ = formatthreed.getShapeThreeD().spr_u2020_;
         }

         if (!Double.isNaN(formatthreed.getShapeThreeD().spr_u2019_)) {
            this.spr_u2026_ = formatthreed.getShapeThreeD().spr_u2019_;
         }

         if (formatthreed.getShapeThreeD().spr_u2018_ != null) {
            this.spr_u2020_.spr_u203C_ = formatthreed.getShapeThreeD().spr_u2018_.spr_u203C_;
            this.spr_u2020_.spr_u2020_ = formatthreed.getShapeThreeD().spr_u2018_.spr_u2020_;
            this.spr_u2020_.spr_u2026_ = formatthreed.getShapeThreeD().spr_u2018_.spr_u2026_;
         }

         if (formatthreed.getShapeThreeD().spr_u00B6_ != null) {
            this.spr_u00AE_.spr_u203C_ = formatthreed.getShapeThreeD().spr_u00B6_.spr_u203C_;
            this.spr_u00AE_.spr_u2020_ = formatthreed.getShapeThreeD().spr_u00B6_.spr_u2020_;
            this.spr_u00AE_.spr_u2026_ = formatthreed.getShapeThreeD().spr_u00B6_.spr_u2026_;
         }

         if (formatthreed.getShapeThreeD().spr_u203C_ != null) {
            this.spr_u2018_ = formatthreed.getShapeThreeD().spr_u203C_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr);
         }

         if (formatthreed.getShapeThreeD().spr_u201C_ != null) {
            this.spr_u2122_ = formatthreed.getShapeThreeD().spr_u201C_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr);
         }

         this.spr_u203C_ = formatthreed.getShapeThreeD().spr_u2026_;
         if (formatthreed.spr_u2018_ != null) {
            this.spr_u2019_.spr_u2026_ = formatthreed.spr_u2018_.spr_u2026_;
            this.spr_u2019_.spr_u2020_ = formatthreed.spr_u2018_.spr_u2020_;
            this.spr_u2019_.spr_u201C_ = formatthreed.spr_u2018_.spr_u201C_;
            this.spr_u2019_.spr_u201D_.clear();
            if (formatthreed.spr_u2018_.spr_u201D_ != null) {
               this.spr_u2019_.spr_u201D_ = (spragp)formatthreed.spr_u2018_.spr_u201D_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
            }

            this.spr_u2019_.spr_u2031_ = formatthreed.spr_u2018_.spr_u2031_;
         }

         if (formatthreed.spr_u00B6_ != null) {
            this.spr_u00B6_.spr_u2026_ = formatthreed.spr_u00B6_.spr_u2026_;
            this.spr_u00B6_.spr_u2031_ = formatthreed.spr_u00B6_.spr_u2031_;
            this.spr_u00B6_.spr_u201D_ = formatthreed.spr_u00B6_.spr_u201D_;
         }

         if (formatthreed.getShapeThreeD().spr_u2031_ != PresetMaterialType.NONE) {
            this.spr_u201D_ = formatthreed.getShapeThreeD().spr_u2031_;
         }
      }
   }

   public double spr_u2519__u2545_/* $VF was: spr┙╅ */() {
      return this.spr_u2031_;
   }

   public PresetMaterialType spr_u253E__u2545_/* $VF was: spr┾╅ */() {
      return this.spr_u201D_;
   }

   public BevelColorType spr_u258F__u3028_/* $VF was: spr▏〨 */() {
      return this.spr_u203C_;
   }

   public sprmqja spr_u2543__u2545_/* $VF was: spr╃╅ */() {
      return this.spr_u2018_;
   }

   public LightRig spr_u2551__u2545_/* $VF was: spr║╅ */() {
      return this.spr_u00B6_;
   }

   public sprqbca() {
      this.spr_u2020_ = new ShapeBevelStyle(true);
      this.spr_u00AE_ = new ShapeBevelStyle(false);
      this.spr_u203C_ = BevelColorType.CONTOUR;
      this.spr_u2019_ = new Camera();
      this.spr_u00B6_ = new LightRig();
      this.spr_u2021_ = new Backdrop();
      this.spr_u2022_ = false;
      this.spr_u201C_ = 0.0F;
   }

   public Camera spr_u2528__u2544_/* $VF was: spr┨╄ */() {
      return this.spr_u2019_;
   }

   public ShapeBevelStyle spr_u251B__u3028_/* $VF was: spr┛〨 */() {
      return this.spr_u00AE_;
   }
}
