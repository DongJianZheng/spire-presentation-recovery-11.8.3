package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.RectangleAlignment;
import com.spire.presentation.RelativeRectangle;
import com.spire.presentation.TileFlipMode;
import com.spire.presentation.drawing.PictureDataEx;
import com.spire.presentation.drawing.PictureFillFormat;
import com.spire.presentation.drawing.PictureFillType;

public class sprcar implements sprefa {
   private PictureFillType spr_u00AE_;
   private PictureDataEx spr_u00A9_;
   private float spr_u2019_;
   private float spr_u00B6_;
   private RelativeRectangle spr_u201C_ = new RelativeRectangle();
   private double spr_u2018_;
   private double spr_u2020_;
   private TileFlipMode spr_u2026_;
   private RectangleAlignment spr_u203C_;
   private int spr_u201D_;
   private RelativeRectangle spr_u2031_ = new RelativeRectangle();

   public sprcar(PictureFillFormat picturefillformat, ActiveSlide activeslide, sprodr sprodr) {
      this();
      this.spr_u233A__u253A_/* $VF was: spr⌺┺ */(picturefillformat, activeslide, sprodr);
   }

   public void spr_u233A__u253A_/* $VF was: spr⌺┺ */(PictureFillFormat picturefillformat, ActiveSlide activeslide, sprodr sprodr) {
      if (picturefillformat != null) {
         this.spr_u00A9_ = new PictureDataEx(picturefillformat.getPicture(), activeslide, sprodr);
         this.spr_u201C_.spr_u2526__u2153_/* $VF was: spr┦⅓ */(picturefillformat.spr_u00B6_);
         this.spr_u00AE_ = picturefillformat.getFillType();
         this.spr_u2031_.spr_u2526__u2153_/* $VF was: spr┦⅓ */(picturefillformat.spr_u2122_);
         this.spr_u2018_ = picturefillformat.getHorizontalOffset();
         this.spr_u2020_ = picturefillformat.getVerticalOffset();
         this.spr_u00B6_ = picturefillformat.getScaleX();
         this.spr_u2019_ = picturefillformat.getScaleY();
         this.spr_u2026_ = picturefillformat.getFlip();
         this.spr_u203C_ = picturefillformat.getAlignment();
         this.spr_u201D_ = picturefillformat.getDpi();
      }
   }

   public PictureDataEx spr_u2500__u250E_/* $VF was: spr─┎ */() {
      return this.spr_u00A9_;
   }

   public void spr_u2512__u2539_/* $VF was: spr┒┹ */(PictureFillFormat picturefillformat, ActiveSlide activeslide, sprodr sprodr) {
      if (picturefillformat != null) {
         this.spr_u00A9_ = new PictureDataEx(picturefillformat.getPicture(), activeslide, sprodr);
         this.spr_u201C_.spr_u2526__u2153_/* $VF was: spr┦⅓ */(picturefillformat.spr_u00B6_);
         this.spr_u00AE_ = picturefillformat.getFillType();
         this.spr_u2031_.spr_u2526__u2153_/* $VF was: spr┦⅓ */(picturefillformat.spr_u2122_);
         if (!Double.isNaN(picturefillformat.getHorizontalOffset())) {
            this.spr_u2018_ = picturefillformat.getHorizontalOffset();
         }

         if (!Double.isNaN(picturefillformat.getVerticalOffset())) {
            this.spr_u2020_ = picturefillformat.getVerticalOffset();
         }

         if (!Float.isNaN(picturefillformat.getScaleX())) {
            this.spr_u00B6_ = picturefillformat.getScaleX();
         }

         if (!Float.isNaN(picturefillformat.getScaleY())) {
            this.spr_u2019_ = picturefillformat.getScaleY();
         }

         if (picturefillformat.getFlip() != TileFlipMode.UN_DEFINED) {
            this.spr_u2026_ = picturefillformat.getFlip();
         }

         if (picturefillformat.getAlignment() != RectangleAlignment.NONE) {
            this.spr_u203C_ = picturefillformat.getAlignment();
         }

         this.spr_u201D_ = picturefillformat.getDpi();
      }
   }

   public RectangleAlignment spr_u232B__u253A_/* $VF was: spr⌫┺ */() {
      return this.spr_u203C_;
   }

   public float spr_u2013__u253A_/* $VF was: spr–┺ */() {
      return this.spr_u201C_.getTop() * 100.0F;
   }

   public sprcar() {
      this.spr_u2018_ = 0.0;
      this.spr_u2020_ = 0.0;
      this.spr_u00B6_ = 1.0F;
      this.spr_u2019_ = 1.0F;
      this.spr_u2026_ = TileFlipMode.NONE;
      this.spr_u203C_ = RectangleAlignment.TOP_LEFT;
   }

   public sprgeja spr_u2585__u2539_/* $VF was: spr▅┹ */() throws Exception {
      return this.spr_u201C_
         .spr_u25A4__u250C_/* $VF was: spr▤┌ */(new sprgeja(0.0F, 0.0F, this.spr_u00A9_.getSourceEmbedImage().getWidth(), this.spr_u00A9_.getSourceEmbedImage().getHeight()));
   }

   public double spr_u253E__u2539_/* $VF was: spr┾┹ */() {
      return this.spr_u2018_;
   }

   public TileFlipMode spr_u322D__u20DF__u2539_/* $VF was: spr㈭⃟┹ */() {
      return this.spr_u2026_;
   }

   public PictureFillType spr_u2583__u2539_/* $VF was: spr▃┹ */() {
      return this.spr_u00AE_;
   }

   public double spr_u222C__u253A_/* $VF was: spr∬┺ */() {
      return this.spr_u2020_;
   }

   public int spr_u2327__u253A_/* $VF was: spr⌧┺ */() {
      return this.spr_u201D_;
   }

   public RelativeRectangle spr_u2518__u2539_/* $VF was: spr┘┹ */() {
      return this.spr_u2031_;
   }

   public float spr_u2557__u253A_/* $VF was: spr╗┺ */() {
      return (1.0F - this.spr_u201C_.getBottom()) * 100.0F;
   }

   public float spr_u251A__u2539_/* $VF was: spr┚┹ */() {
      return (1.0F - this.spr_u201C_.getRight()) * 100.0F;
   }

   public float spr_u201C__u253A_/* $VF was: spr“┺ */() {
      return this.spr_u201C_.getLeft() * 100.0F;
   }

   public float spr_u2520__u2539_/* $VF was: spr┠┹ */() {
      return this.spr_u2019_;
   }

   public float spr_u2516__u253A_/* $VF was: spr┖┺ */() {
      return this.spr_u00B6_;
   }
}
