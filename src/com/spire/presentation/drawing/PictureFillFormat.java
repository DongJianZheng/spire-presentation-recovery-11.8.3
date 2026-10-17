package com.spire.presentation.drawing;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.packages.sprotaa;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.ISlideComponent;
import com.spire.presentation.PictureShape;
import com.spire.presentation.Presentation;
import com.spire.presentation.RectangleAlignment;
import com.spire.presentation.RelativeRectangle;
import com.spire.presentation.SlidePicture;
import com.spire.presentation.TileFlipMode;
import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprcar;
import com.spire.presentation.packages.sprcjz;
import com.spire.presentation.packages.sprefa;
import com.spire.presentation.packages.sprenr;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprgeja;
import com.spire.presentation.packages.sprgmja;
import com.spire.presentation.packages.sprgoca;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprkbz;
import com.spire.presentation.packages.sprksaa;
import com.spire.presentation.packages.sprmoz;
import com.spire.presentation.packages.sprooaa;
import com.spire.presentation.packages.sprplz;
import com.spire.presentation.packages.sprqjz;
import com.spire.presentation.packages.sprrar;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprsdr;
import com.spire.presentation.packages.sprusca;
import java.awt.geom.Rectangle2D;
import java.lang.reflect.InvocationTargetException;

public class PictureFillFormat implements ISlideComponent, sprefa {
   private float spr_u00A7_;
   public static String spr_u2046_ = "blipFill";
   public RelativeRectangle spr_u2122_;
   private float spr_u2021_;
   private double spr_u2022_;
   public PictureFillType spr_u00AE_;
   private int spr_u00A9_;
   private double spr_u2019_;
   public RelativeRectangle spr_u00B6_ = new RelativeRectangle();
   private static final sprusca spr_u201C_;
   private PictureShape spr_u2018_;
   public static sprooaa spr_u2020_;
   public static String[] spr_u2026_;
   private RectangleAlignment spr_u203C_;
   private TileFlipMode spr_u201D_;
   public ISlideComponent spr_u2031_;

   public void spr_u252C__u2539_/* $VF was: spr┬┹ */(float f) {
      this.spr_u00B6_.setRight(1.0F - f / 100.0F);
   }

   public void spr_u2522__u2539_/* $VF was: spr┢┹ */(sprcar sprcar) {
      this.spr_u2018_.spr_u2502__u2156_/* $VF was: spr│⅖ */(sprcar.spr_u2500__u250E_/* $VF was: spr─┎ */());
      this.spr_u00AE_ = sprcar.spr_u2583__u2539_/* $VF was: spr▃┹ */();
      this.spr_u2122_.spr_u2526__u2153_/* $VF was: spr┦⅓ */(sprcar.spr_u2518__u2539_/* $VF was: spr┘┹ */());
      this.spr_u2019_ = sprcar.spr_u253E__u2539_/* $VF was: spr┾┹ */();
      this.spr_u2022_ = sprcar.spr_u222C__u253A_/* $VF was: spr∬┺ */();
      this.spr_u00A7_ = sprcar.spr_u2516__u253A_/* $VF was: spr┖┺ */();
      this.spr_u2021_ = sprcar.spr_u2520__u2539_/* $VF was: spr┠┹ */();
      this.spr_u201D_ = sprcar.spr_u322D__u20DF__u2539_/* $VF was: spr㈭⃟┹ */();
      this.spr_u203C_ = sprcar.spr_u232B__u253A_/* $VF was: spr⌫┺ */();
      this.spr_u00A9_ = sprcar.spr_u2327__u253A_/* $VF was: spr⌧┺ */();
   }

   @Override
   public Presentation getPresentation() {
      try {
         return this.spr_u2031_.getPresentation();
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   public void spr_u2534__u2539_/* $VF was: spr┴┹ */(float f) {
      this.spr_u00B6_.setBottom(1.0F - f / 100.0F);
   }

   @Override
   public ActiveSlide getSlide() {
      try {
         return this.spr_u2031_.getSlide();
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   public void setFlip(TileFlipMode tileflipmode) {
      this.spr_u201D_ = tileflipmode;
   }

   public TileFlipMode getFlip() {
      return this.spr_u201D_;
   }

   public void setScaleY(float f) {
      this.spr_u2021_ = f;
   }

   public float getScaleY() {
      return this.spr_u2021_;
   }

   public ISlideComponent spr_u222F__u2026_/* $VF was: spr∯… */() {
      return this.spr_u2031_;
   }

   public void setSourceRectangle(RelativeRectangle relativerectangle) {
      this.spr_u00B6_ = relativerectangle;
   }

   public void spr_u2529__u2539_/* $VF was: spr┩┹ */(float f) {
      this.spr_u00B6_.setTop(f / 100.0F);
   }

   public int getDpi() {
      return this.spr_u00A9_;
   }

   public void setScaleX(float f) {
      this.spr_u00A7_ = f;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
      sprhfr.spr_u2593__u253A_/* $VF was: spr▓┺ */("dpi", "", this.spr_u00A9_, -1);
      this.spr_u2018_.spr_u251C__u3020_/* $VF was: spr├〠 */(sprhfr, "blip");
      this.spr_u00B6_.spr_u2153__u253B_/* $VF was: spr⅓┻ */(sprhfr, "srcRect");
      if (this.spr_u00AE_ != PictureFillType.TILE) {
         if (this.spr_u00AE_ == PictureFillType.STRETCH) {
            sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("stretch", a);
            this.spr_u2122_.spr_u2153__u253B_/* $VF was: spr⅓┻ */(sprhfrx, "fillRect");
         }
      } else {
         sprhfr ax = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("tile", a);
         ax.spr_u2550__u253B_/* $VF was: spr═┻ */("tx", "", this.spr_u2019_, Double.NaN);
         ax.spr_u2550__u253B_/* $VF was: spr═┻ */("ty", "", this.spr_u2022_, Double.NaN);
         ax.spr_u2013__u253C_/* $VF was: spr–┼ */("sx", "", this.spr_u00A7_ * 100.0F, Float.NaN);
         ax.spr_u2013__u253C_/* $VF was: spr–┼ */("sy", "", this.spr_u2021_ * 100.0F, Float.NaN);
         String axx;
         sprhfr sprhfrxx;
         switch (sprsdr.spr_u2031_[this.spr_u201D_.ordinal()]) {
            case 1:
            default:
               axx = "none";
               sprhfrxx = ax;
               break;
            case 2:

               axx = "x";
               sprhfrxx = ax;
               break;
            case 3:
               axx = "y";
               sprhfrxx = ax;
               break;
            case 4:
               axx = "xy";
               sprhfrxx = ax;
         }

         sprhfrxx.spr_u250F__u253B_/* $VF was: spr┏┻ */("flip", "", axx);
         ax.spr_u2103__u253B_/* $VF was: spr℃┻ */("algn", "", this.spr_u203C_, RectangleAlignment.NONE);
      }
   }

   public float spr_u201C__u253A_/* $VF was: spr“┺ */() {
      return this.spr_u00B6_.getLeft() * 100.0F;
   }

   static {
      String[] astring1 = new String[2];
      boolean flag = true;
      astring1[0] = "stretch";
      astring1[1] = "tile";
      spr_u2026_ = astring1;
      Object[] aenum = new Object[20];
      boolean flag1 = true;
      aenum[0] = RectangleAlignment.TOP_LEFT;
      aenum[1] = sprplz.spr_u2026_;
      aenum[2] = RectangleAlignment.TOP;
      aenum[3] = sprplz.spr_u203C_;
      aenum[4] = RectangleAlignment.TOP_RIGHT;
      aenum[5] = sprplz.spr_u00AE_;
      aenum[6] = RectangleAlignment.LEFT;
      aenum[7] = sprplz.spr_u201C_;
      aenum[8] = RectangleAlignment.CENTER;
      aenum[9] = sprplz.spr_u201D_;
      aenum[10] = RectangleAlignment.RIGHT;
      aenum[11] = sprplz.spr_u2031_;
      aenum[12] = RectangleAlignment.BOTTOM_LEFT;
      aenum[13] = sprplz.spr_u00B6_;
      aenum[14] = RectangleAlignment.BOTTOM;
      aenum[15] = sprplz.spr_u00B6_;
      aenum[16] = RectangleAlignment.BOTTOM_RIGHT;
      aenum[17] = sprplz.spr_u2018_;
      aenum[18] = RectangleAlignment.NONE;
      aenum[19] = sprplz.spr_u2026_;
      spr_u2020_ = new sprooaa(aenum);
      String[] astring = new String[4];
      flag1 = true;
      astring[0] = "none";
      astring[1] = "x";
      astring[2] = "y";
      astring[3] = "xy";
      spr_u201C_ = new sprusca(astring);
   }

   public void spr_u2449__u253A_/* $VF was: spr⑉┺ */(sprmoz sprmoz, sprcjz sprcjz) throws Exception {
      int a;
      if ((a = sprcjz.spr_u250B__u2594_/* $VF was: spr┋▔ */(sprcjz.spr_u203C_.spr_u251F__u2593_/* $VF was: spr┟▓ */(sprmoz.spr_uFE3C__u2594_/* $VF was: spr︼▔ */()).spr_u3028__u2594_/* $VF was: spr〨▔ */())) != -1) {
         this.getPicture()
            .setEmbedImage(
               spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2031_.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u251C__u2155_/* $VF was: spr├⅕ */().get(a), sprrar.class)
            );
      }

      if (sprmoz.spr_u3020__u2593_/* $VF was: spr〠▓ */() == sprqjz.spr_u2018_) {
         this.setFillType(PictureFillType.STRETCH);
      } else {
         this.setFillType(PictureFillType.TILE);
         this.spr_u203C_ = (RectangleAlignment)spr_u2020_.spr_u2580__u2521_/* $VF was: spr▀┡ */(sprmoz.spr_u252E__u2594_/* $VF was: spr┮▔ */());
         sprgmja ax = this.getPicture().getEmbedImage().spr_u2578__u00AE_/* $VF was: spr╸® */();
         float axx = ax.spr_u2026__u2513_/* $VF was: spr…┓ */();
         float axxx = ax.spr_u2544__u250F_/* $VF was: spr╄┏ */();
         sprmoz sprmozx;
         if (!Double.isNaN(sprmoz.spr_u2553__u2593_/* $VF was: spr╓▓ */())) {
            sprmozx = sprmoz;
            this.spr_u00A7_ = (float)(sprmoz.spr_u2553__u2593_/* $VF was: spr╓▓ */() * axx / 96.0 / ax.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
         } else {
            this.spr_u00A7_ = 1.0F;
            sprmozx = sprmoz;
         }

         sprgmja sprgmjax;
         if (!Double.isNaN(sprmozx.spr_u2553__u2593_/* $VF was: spr╓▓ */())) {
            this.spr_u2021_ = (float)(sprmoz.spr_u25CD__u2593_/* $VF was: spr◍▓ */() * axxx / 96.0 / ax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
            sprgmjax = ax;
         } else {
            this.spr_u2021_ = 1.0F;
            sprgmjax = ax;
         }

         float f2 = sprgmjax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 96 / axx * this.spr_u00A7_;
         float axxxx = ax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 96 / axxx * this.spr_u2021_;
         this.spr_u2019_ = sprmoz.spr_u253B__u2594_/* $VF was: spr┻▔ */() / 100.0F * f2;
         this.spr_u2022_ = sprmoz.spr_u2591__u2594_/* $VF was: spr░▔ */() / 100.0F * axxxx;
      }
   }

   public RelativeRectangle getFillRectangle() {
      return this.spr_u2122_;
   }

   public PictureFillFormat(ISlideComponent islidecomponent) {
      this.spr_u2122_ = new RelativeRectangle();
      this.spr_u2019_ = 0.0;
      this.spr_u2022_ = 0.0;
      this.spr_u00A7_ = 1.0F;
      this.spr_u2021_ = 1.0F;
      this.spr_u201D_ = TileFlipMode.NONE;
      this.spr_u203C_ = RectangleAlignment.TOP_LEFT;
      this.spr_u2018_ = new PictureShape(this);
      this.spr_u2031_ = islidecomponent;
   }

   public RelativeRectangle getSourceRectangle() {
      return this.spr_u00B6_;
   }

   public PictureFillType getFillType() {
      return this.spr_u00AE_;
   }

   public void spr_u2541__u253A_/* $VF was: spr╁┺ */(PictureFillFormat picturefillformat1) {
      this.spr_u2018_.spr_u2158__u2155_/* $VF was: spr⅘⅕ */(picturefillformat1.spr_u2018_);
      this.spr_u00B6_.spr_u2526__u2153_/* $VF was: spr┦⅓ */(picturefillformat1.spr_u00B6_);
      this.spr_u00AE_ = picturefillformat1.spr_u00AE_;
      this.spr_u2122_.spr_u2526__u2153_/* $VF was: spr┦⅓ */(picturefillformat1.spr_u2122_);
      this.spr_u2019_ = picturefillformat1.spr_u2019_;
      this.spr_u2022_ = picturefillformat1.spr_u2022_;
      this.spr_u00A7_ = picturefillformat1.spr_u00A7_;
      this.spr_u2021_ = picturefillformat1.spr_u2021_;
      this.spr_u201D_ = picturefillformat1.spr_u201D_;
      this.spr_u203C_ = picturefillformat1.spr_u203C_;
      this.spr_u00A9_ = picturefillformat1.spr_u00A9_;
   }

   public Rectangle2D getCropPosition() {
      if (this.spr_u222F__u2026_/* $VF was: spr∯… */() instanceof SlidePicture) {
         return ((SlidePicture)this.spr_u222F__u2026_/* $VF was: spr∯… */()).getFrame().getRectangle();
      } else {
         return this.spr_u222F__u2026_/* $VF was: spr∯… */() instanceof FillFormat
               && ((FillFormat)this.spr_u222F__u2026_/* $VF was: spr∯… */()).spr_u222F__u2026_/* $VF was: spr∯… */() instanceof sprenr
            ? ((sprenr)((FillFormat)this.spr_u222F__u2026_/* $VF was: spr∯… */()).spr_u222F__u2026_/* $VF was: spr∯… */()).getFrame().getRectangle()
            : sprgeja.spr_u257D__u232E__uFEFF__u2014_/* $VF was: spr╽⌮﻿— */(sprgeja.spr_u2031_);
      }
   }

   public double getHorizontalOffset() {
      return this.spr_u2019_;
   }

   public float getScaleX() {
      return this.spr_u00A7_;
   }

   public void spr_u2510__u253A_/* $VF was: spr┐┺ */(sprksaa sprksaa, sprgoca sprgoca) {
      this.spr_u215D__u2539_/* $VF was: spr⅝┹ */(sprksaa, sprgoca);
      this.spr_u00AE_ = PictureFillType.STRETCH;
   }

   public void setFillType(PictureFillType picturefilltype) {
      this.spr_u00AE_ = picturefilltype;
   }

   public double getVerticalOffset() {
      return this.spr_u2022_;
   }

   public sprgeja spr_u215A__u2539_/* $VF was: spr⅚┹ */(int i, int j) {
      return this.spr_u00B6_.spr_u25A4__u250C_/* $VF was: spr▤┌ */(new sprgeja(0.0F, 0.0F, i, j));
   }

   public void setHorizontalOffset(double d0) {
      this.spr_u2019_ = d0;
   }

   public float spr_u251A__u2539_/* $VF was: spr┚┹ */() {
      return (1.0F - this.spr_u00B6_.getRight()) * 100.0F;
   }

   public RectangleAlignment getAlignment() {
      return this.spr_u203C_;
   }

   public Rectangle2D getPicturePosition() {
      float a = this.spr_u251A__u2539_/* $VF was: spr┚┹ */() + this.spr_u201C__u253A_/* $VF was: spr“┺ */();
      float f1 = this.spr_u2557__u253A_/* $VF was: spr╗┺ */() + this.spr_u2013__u253A_/* $VF was: spr–┺ */();
      a = 1.0F - a / 100.0F;
      f1 = 1.0F - f1 / 100.0F;
      sprgeja sprgeja = com.spire.presentation.packages.sprgeja.spr_u2031_;
      float f2 = 0.0F;
      float ax = 0.0F;
      sprgeja sprgejax;
      if (this.spr_u222F__u2026_/* $VF was: spr∯… */() instanceof SlidePicture) {
         sprgeja = new sprgeja(0.0F, 0.0F, (float)this.getCropPosition().getWidth() / a, (float)this.getCropPosition().getHeight() / f1);
         float f6 = (this.spr_u251A__u2539_/* $VF was: spr┚┹ */() - this.spr_u201C__u253A_/* $VF was: spr“┺ */()) / 200.0F;
         sprgejax = sprgeja;
         f2 = f6 * sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         ax = (this.spr_u2557__u253A_/* $VF was: spr╗┺ */() - this.spr_u2013__u253A_/* $VF was: spr–┺ */()) / 200.0F * sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      } else {
         sprgeja = new sprgeja(
            0.0F,
            0.0F,
            (float)this.getCropPosition().getWidth() * this.getFillRectangle().getWidth(),
            (float)this.getCropPosition().getHeight() * this.getFillRectangle().getHeight()
         );
         float f4 = 1.0F - this.getFillRectangle().getX() - this.getFillRectangle().getWidth();
         float f5 = 1.0F - this.getFillRectangle().getY() - this.getFillRectangle().getHeight();
         f2 = (f4 - this.getFillRectangle().getX()) / 2.0F * sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         ax = (f5 - this.getFillRectangle().getY()) / 2.0F * sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         sprgejax = sprgeja;
      }

      sprgejax.spr_u25A0__u253F_/* $VF was: spr■┿ */(f2);
      sprgeja.spr_u2514__u253F_/* $VF was: spr└┿ */(ax);
      return sprgeja.spr_u257D__u232E__uFEFF__u2014_/* $VF was: spr╽⌮﻿— */(sprgeja);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2550__u2539_/* $VF was: spr═┹ */(sprmoz sprmoz, ActiveSlide activeslide, sprcjz sprcjz) throws Exception {
      switch (sprsdr.spr_u201D_[this.getFillType().ordinal()]) {
         case 1:

            sprmoz.spr_u2592__u2593_/* $VF was: spr▒▓ */(sprqjz.spr_u2018_);
            break;
         case 2:
            sprmoz.spr_u2592__u2593_/* $VF was: spr▒▓ */(sprqjz.spr_u203C_);
            sprmoz.spr_u3180__u2594_/* $VF was: sprㆀ▔ */((sprplz)spr_u2020_.spr_u2580__u2521_/* $VF was: spr▀┡ */(this.spr_u203C_));
            sprgmja a;
            sprgmja sprgmjax = a = this.getPicture().getEmbedImage().spr_u2578__u00AE_/* $VF was: spr╸® */();
            float ax = sprgmjax.spr_u2026__u2513_/* $VF was: spr…┓ */();
            float axx = sprgmjax.spr_u2544__u250F_/* $VF was: spr╄┏ */();
            sprmoz.spr_u322D__u20DF__u2593_/* $VF was: spr㈭⃟▓ */(a.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 96 / ax * this.spr_u00A7_);
            sprmoz.spr_u2339__u2594_/* $VF was: spr⌹▔ */(a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 96 / axx * this.spr_u2021_);
            sprmoz.spr_u250A__u2594_/* $VF was: spr┊▔ */((int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u2019_ / sprmoz.spr_u2553__u2593_/* $VF was: spr╓▓ */() * 100.0));
            sprmoz.spr_u2526__u2594_/* $VF was: spr┦▔ */((int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u2022_ / sprmoz.spr_u25CD__u2593_/* $VF was: spr◍▓ */() * 100.0));
            break;
         default:
            sprmoz.spr_u2592__u2593_/* $VF was: spr▒▓ */(sprqjz.spr_u2026_);
      }

      String s = new StringBuilder().insert(0, sprkbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("JLd")).append(sprcjz.spr_u203B_++).toString();
      sprmoz.spr_u250D__u2594_/* $VF was: spr┍▔ */(s);
      sprcjz.spr_u203C_
         .spr_u2504__u2592_/* $VF was: spr┄▒ */(s, sprcjz.spr_u2533__u2594_/* $VF was: spr┳▔ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.getPicture().getEmbedImage(), sprrar.class)));
   }

   public void spr_u2554__u253A_/* $VF was: spr╔┺ */(ISlideComponent islidecomponent) {
      this.spr_u2031_ = islidecomponent;
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u00A9_ = -1;
      this.spr_u00B6_.setY(0.0F);
      this.spr_u00B6_.setX(0.0F);
      this.spr_u00B6_.setHeight(1.0F);
      this.spr_u00B6_.setWidth(1.0F);
      this.spr_u2122_.setY(0.0F);
      this.spr_u2122_.setX(0.0F);
      this.spr_u2122_.setHeight(1.0F);
      this.spr_u2122_.setWidth(1.0F);
      this.spr_u00AE_ = PictureFillType.STRETCH;
      this.spr_u2019_ = Double.NaN;
      this.spr_u2022_ = Double.NaN;
      this.spr_u00A7_ = Float.NaN;
      this.spr_u2021_ = Float.NaN;
      this.spr_u201D_ = TileFlipMode.UN_DEFINED;
      this.spr_u203C_ = RectangleAlignment.TOP_LEFT;
   }

   public void spr_u3028__u2539_/* $VF was: spr〨┹ */(float f) {
      this.spr_u00B6_.setLeft(f / 100.0F);
   }

   public void setVerticalOffset(double d0) {
      this.spr_u2022_ = d0;
   }

   public float spr_u2013__u253A_/* $VF was: spr–┺ */() {
      return this.spr_u00B6_.getTop() * 100.0F;
   }

   public void spr_u25A2__u2539_/* $VF was: spr▢┹ */(sprksaa sprksaa, sprgoca sprgoca) {
      this.spr_u215D__u2539_/* $VF was: spr⅝┹ */(sprksaa, sprgoca);
      this.spr_u00AE_ = PictureFillType.TILE;
   }

   public PictureShape getPicture() {
      return this.spr_u2018_;
   }

   public boolean getCompressImage(boolean arg0, float arg1) {
      int recoveredValue0 = (arg1 < 1.0F ? -1 : arg1 == 1.0F ? 0 : 1);
      if (recoveredValue0 < 0) {
         com.spire.presentation.packages.sprawja recoveredValue5 = new com.spire.presentation.packages.sprawja((java.lang.String)(("dpi")), (java.lang.String)((com.spire.presentation.packages.sprkbz.spr_u2156__u201C_((java.lang.String)(("gQj\u0001pIlToE#Cf\u0001aDwVfDm\u00012\u0001.\u00015\u00113"))))));
         throw recoveredValue5;
      } else {
         int recoveredValue6 = (arg1 > 600.0F ? 1 : arg1 == 600.0F ? 0 : -1);
         if (!(recoveredValue6 <= 0)) {
            com.spire.presentation.packages.sprawja recoveredValue11 = new com.spire.presentation.packages.sprawja((java.lang.String)(("dpi")), (java.lang.String)((com.spire.presentation.packages.sprkbz.spr_u2156__u201C_((java.lang.String)(("gQj\u0001pIlToE#Cf\u0001aDwVfDm\u00012\u0001.\u00015\u00113"))))));
            throw recoveredValue11;
         }
         boolean recoveredValue12 = this.spr_uFEFF__u2014__u253A_((boolean)(arg0), (float)(arg1));
         return recoveredValue12;
      }
   }

   public float spr_u2557__u253A_/* $VF was: spr╗┺ */() {
      return (1.0F - this.spr_u00B6_.getBottom()) * 100.0F;
   }

   public void setDpi(int i) {
      this.spr_u00A9_ = sprhfr.spr_u2582__u253A_/* $VF was: spr▂┺ */(i, -1, 1000000);
   }

   public void setAlignment(RectangleAlignment rectanglealignment) {
      this.spr_u203C_ = rectanglealignment;
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("blip", s)) != null) {
         this.spr_u2018_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx);
      }

      this.spr_u00B6_.spr_u25D0__u253B_/* $VF was: spr◐┻ */(sprhfr, "srcRect");
      sprhfrx = sprhfr.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u2026_, s);
      this.spr_u00A9_ = sprhfr.spr_u251F__u253B_/* $VF was: spr┟┻ */("dpi", "", -1);
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("blip", s) == null || sprhfr.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() != 1) {
         if (sprhfrx == null) {
            this.spr_u00AE_ = PictureFillType.STRETCH;
            this.spr_u2122_ = new RelativeRectangle(0.0F, 0.0F, 1.0F, 1.0F);
         } else if (!"tile".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            this.spr_u00AE_ = PictureFillType.STRETCH;
            this.spr_u2122_.spr_u25D0__u253B_/* $VF was: spr◐┻ */(sprhfrx, "fillRect");
         } else {
            this.spr_u00AE_ = PictureFillType.TILE;
            this.spr_u2019_ = sprhfrx.spr_u2023__u253B_/* $VF was: spr‣┻ */("tx", "", Double.NaN);
            this.spr_u2022_ = sprhfrx.spr_u2023__u253B_/* $VF was: spr‣┻ */("ty", "", Double.NaN);
            this.spr_u00A7_ = sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("sx", "", Float.NaN) / 100.0F;
            this.spr_u2021_ = sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("sy", "", Float.NaN) / 100.0F;
            String s1 = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("flip", "", "none");
            PictureFillFormat picturefillformat1;
            switch (spr_u201C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s1)) {
               case 0:
               default:
                  picturefillformat1 = this;
                  this.spr_u201D_ = TileFlipMode.NONE;
                  break;
               case 1:
                  picturefillformat1 = this;


                  this.spr_u201D_ = TileFlipMode.HORIZONTAL;
                  break;
               case 2:
                  picturefillformat1 = this;
                  this.spr_u201D_ = TileFlipMode.VERTICAL;
                  break;
               case 3:
                  picturefillformat1 = this;
                  this.spr_u201D_ = TileFlipMode.HORIZONTAL_AND_VERTICAL;
            }

            picturefillformat1.spr_u203C_ = sprhfrx.spr_u253E__u253B_/* $VF was: spr┾┻ */("algn", "", RectangleAlignment.NONE);
         }
      }
   }

   private void spr_u215D__u2539_(com.spire.presentation.packages.sprksaa arg0, com.spire.presentation.packages.sprgoca arg1) {
      com.spire.presentation.packages.sprany recoveredValue0 = com.spire.presentation.packages.sproyaa.spr_u25A1__u25A2_((com.spire.presentation.packages.sprksaa)(arg0), (int)(390));
      java.lang.Class recoveredValue1 = com.spire.presentation.packages.sprotaa.class;
      java.lang.Object recoveredValue2 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue0), (java.lang.Class)(recoveredValue1));
      com.spire.presentation.packages.sprotaa recoveredValue3 = (com.spire.presentation.packages.sprotaa)((java.lang.Object)(recoveredValue2));
      com.spire.presentation.packages.sprotaa recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue23;
      joinrecoveredValue6: {
if (recoveredValue4 == null) {
         recoveredValue23 = (int)(recoveredValue5);
         break joinrecoveredValue6;
      } else {
         long recoveredValue8 = ((com.spire.presentation.packages.sprotaa)(recoveredValue4)).spr_u2540_();
         long recoveredValue9 = recoveredValue8;
         long recoveredValue10 = (recoveredValue8 & 4294967295L);
         long recoveredValue11 = (recoveredValue10 & 4294901760L);
         int recoveredValue12 = (recoveredValue11 > 4294901760L ? 1 : recoveredValue11 == 4294901760L ? 0 : -1);
         if (recoveredValue12 != 0) {
            long recoveredValue13 = (recoveredValue9 & 4294967295L);
            int recoveredValue14 = (int)(recoveredValue13);
            int recoveredValue15 = recoveredValue14;
            recoveredValue23 = (int)(recoveredValue15);
            break joinrecoveredValue6;
         } else {
            long recoveredValue17 = (recoveredValue9 & 65535L);
            long recoveredValue18 = recoveredValue17;
            long recoveredValue19 = (recoveredValue18 & 4294967295L);
            int recoveredValue20 = (int)(recoveredValue19);
            int recoveredValue21 = recoveredValue20;
            recoveredValue23 = (int)(recoveredValue21);
            break joinrecoveredValue6;
         }
      }
      }
      try {
         com.spire.presentation.PictureShape recoveredValue24 = ((com.spire.presentation.drawing.PictureFillFormat)(this)).spr_u2018_;
         com.spire.presentation.packages.sprtxba recoveredValue25 = ((com.spire.presentation.packages.sprgoca)(arg1)).spr_u00B6_;
         com.spire.presentation.packages.sprmy recoveredValue26 = ((com.spire.presentation.packages.sprtxba)(recoveredValue25)).spr_u2122_;
         java.lang.Integer recoveredValue27 = java.lang.Integer.valueOf((int)(recoveredValue23));
         java.lang.Object recoveredValue28 = ((com.spire.presentation.packages.sprmy)(recoveredValue26)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue27));
         com.spire.presentation.packages.sprrar recoveredValue29 = (com.spire.presentation.packages.sprrar)((java.lang.Object)(recoveredValue28));
         ((com.spire.presentation.PictureShape)(recoveredValue24)).setEmbedImage((com.spire.presentation.drawing.IImageData)(recoveredValue29));
         return;
      } catch (com.spire.presentation.DocumentEditException recoveredValue30) {
         ((com.spire.presentation.DocumentEditException)(recoveredValue30)).printStackTrace();
         return;
      }
   }

   private boolean spr_uFEFF__u2014__u253A_(boolean arg0, float arg1) {
      java.lang.Object recoveredValue0 = null;
      java.lang.Object recoveredValue1 = null;
      int recoveredValue2 = 0;
      int recoveredValue3 = 0;
      int[] recoveredValue4 = new int[1];
      recoveredValue4[0] = recoveredValue2;
      int[] recoveredValue5 = recoveredValue4;
      int[] recoveredValue6 = new int[1];
      recoveredValue6[0] = recoveredValue3;
      int[] recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprvkja recoveredValue8 = (com.spire.presentation.packages.sprvkja)((com.spire.presentation.packages.sprvkja)(recoveredValue0));
      com.spire.presentation.packages.sprvkja recoveredValue32;
      int recoveredValue33;
      int recoveredValue34;
      int recoveredValue35;
      com.spire.presentation.packages.sprvkja recoveredValue36;
      int recoveredValue37;
      int recoveredValue38;
      tryExitrecoveredValue9: {
tryExitrecoveredValue10: {
try {
         com.spire.presentation.PictureShape recoveredValue11 = ((com.spire.presentation.drawing.PictureFillFormat)(this)).getPicture();
         com.spire.presentation.drawing.IImageData recoveredValue12 = ((com.spire.presentation.PictureShape)(recoveredValue11)).getEmbedImage();
         byte[] recoveredValue13 = ((com.spire.presentation.drawing.IImageData)(recoveredValue12)).getData();
         com.spire.presentation.packages.sprvkja recoveredValue14 = this.spr_u2522__u253A_((byte[])(recoveredValue13));
         com.spire.presentation.packages.sprvkja recoveredValue15 = recoveredValue14;
         recoveredValue8 = (com.spire.presentation.packages.sprvkja)(recoveredValue15);
         int recoveredValue16 = ((com.spire.presentation.packages.sprvkja)(recoveredValue14)).spr_u222B__u00AC_();
         int recoveredValue17 = recoveredValue16;
         int recoveredValue18 = ((com.spire.presentation.packages.sprvkja)(recoveredValue14)).spr_u2525__uFEFF__u2014_();
         int recoveredValue19 = recoveredValue18;
         if (recoveredValue17 < 100) {
            int recoveredValue20 = 0;
            recoveredValue32 = (com.spire.presentation.packages.sprvkja)(recoveredValue15);
recoveredValue33 = (int)(recoveredValue17);
recoveredValue34 = (int)(recoveredValue19);
recoveredValue35 = (int)(recoveredValue20);
            break tryExitrecoveredValue9;
         } else {
            if (!(recoveredValue19 >= 100)) {
               int recoveredValue22 = 0;
               recoveredValue32 = (com.spire.presentation.packages.sprvkja)(recoveredValue15);
recoveredValue33 = (int)(recoveredValue17);
recoveredValue34 = (int)(recoveredValue19);
recoveredValue35 = (int)(recoveredValue22);
               break tryExitrecoveredValue9;
            }
            recoveredValue36 = (com.spire.presentation.packages.sprvkja)(recoveredValue15);
recoveredValue37 = (int)(recoveredValue17);
recoveredValue38 = (int)(recoveredValue19);
            break tryExitrecoveredValue10;
         }
      } catch (java.lang.Exception recoveredValue25) {
         com.spire.presentation.packages.sprvkja recoveredValue26 = recoveredValue8;
         tryExitrecoveredValue27: {
   try {
            
            break tryExitrecoveredValue27;
         } catch (java.lang.Throwable recoveredValue29) {
            if (recoveredValue26 == null) {
               if (recoveredValue1 == null) {
                  throw recoveredValue29;
               } else {
                  ((com.spire.presentation.packages.sprvkja)(recoveredValue1)).dispose();
                  throw recoveredValue29;
               }
            } else {
               ((com.spire.presentation.packages.sprvkja)(recoveredValue26)).dispose();
               if (recoveredValue1 == null) {
                  throw recoveredValue29;
               } else {
                  ((com.spire.presentation.packages.sprvkja)(recoveredValue1)).dispose();
                  throw recoveredValue29;
               }
            }
         }
         }
         if (recoveredValue26 == null) {
            if (recoveredValue1 == null) {
               return ((1 & 1) != 0);
            } else {
               ((com.spire.presentation.packages.sprvkja)(recoveredValue1)).dispose();
               return ((1 & 1) != 0);
            }
         } else {
            ((com.spire.presentation.packages.sprvkja)(recoveredValue26)).dispose();
            if (recoveredValue1 == null) {
               return ((1 & 1) != 0);
            } else {
               ((com.spire.presentation.packages.sprvkja)(recoveredValue1)).dispose();
               return ((1 & 1) != 0);
            }
         }
      } catch (java.lang.Throwable recoveredValue30) {
         com.spire.presentation.packages.sprvkja recoveredValue31 = recoveredValue8;
         if (recoveredValue31 == null) {
            if (recoveredValue1 == null) {
               throw recoveredValue30;
            } else {
               ((com.spire.presentation.packages.sprvkja)(recoveredValue1)).dispose();
               throw recoveredValue30;
            }
         } else {
            ((com.spire.presentation.packages.sprvkja)(recoveredValue31)).dispose();
            if (recoveredValue1 == null) {
               throw recoveredValue30;
            } else {
               ((com.spire.presentation.packages.sprvkja)(recoveredValue1)).dispose();
               throw recoveredValue30;
            }
         }
      }
      }
      int recoveredValue49;
      tryExitrecoveredValue39: {
tryExitrecoveredValue40: {
try {
         if (!(recoveredValue36 != null)) {
            int recoveredValue41 = 0;
            recoveredValue49 = (int)(recoveredValue41);
            break tryExitrecoveredValue39;
         }
         
         break tryExitrecoveredValue40;
      } catch (java.lang.Exception recoveredValue44) {
         tryExitrecoveredValue45: {
   try {
            
            break tryExitrecoveredValue45;
         } catch (java.lang.Throwable recoveredValue47) {
            if (recoveredValue36 == null) {
               if (recoveredValue1 == null) {
                  throw recoveredValue47;
               } else {
                  ((com.spire.presentation.packages.sprvkja)(recoveredValue1)).dispose();
                  throw recoveredValue47;
               }
            } else {
               ((com.spire.presentation.packages.sprvkja)(recoveredValue36)).dispose();
               if (recoveredValue1 == null) {
                  throw recoveredValue47;
               } else {
                  ((com.spire.presentation.packages.sprvkja)(recoveredValue1)).dispose();
                  throw recoveredValue47;
               }
            }
         }
         }
         if (recoveredValue36 == null) {
            if (recoveredValue1 == null) {
               return ((1 & 1) != 0);
            } else {
               ((com.spire.presentation.packages.sprvkja)(recoveredValue1)).dispose();
               return ((1 & 1) != 0);
            }
         } else {
            ((com.spire.presentation.packages.sprvkja)(recoveredValue36)).dispose();
            if (recoveredValue1 == null) {
               return ((1 & 1) != 0);
            } else {
               ((com.spire.presentation.packages.sprvkja)(recoveredValue1)).dispose();
               return ((1 & 1) != 0);
            }
         }
      } catch (java.lang.Throwable recoveredValue48) {
         if (recoveredValue36 == null) {
            if (recoveredValue1 == null) {
               throw recoveredValue48;
            } else {
               ((com.spire.presentation.packages.sprvkja)(recoveredValue1)).dispose();
               throw recoveredValue48;
            }
         } else {
            ((com.spire.presentation.packages.sprvkja)(recoveredValue36)).dispose();
            if (recoveredValue1 == null) {
               throw recoveredValue48;
            } else {
               ((com.spire.presentation.packages.sprvkja)(recoveredValue1)).dispose();
               throw recoveredValue48;
            }
         }
      }
      }
      com.spire.presentation.packages.sprvkja recoveredValue50 = (com.spire.presentation.packages.sprvkja)((com.spire.presentation.packages.sprvkja)(recoveredValue1));
      com.spire.presentation.packages.sprvkja recoveredValue112;
      int recoveredValue113;
      int recoveredValue114;
      com.spire.presentation.packages.sprclja recoveredValue115;
      byte[] recoveredValue116;
      int recoveredValue117;
      com.spire.presentation.packages.sprvkja recoveredValue118;
      int recoveredValue119;
      int recoveredValue120;
      com.spire.presentation.packages.sprclja recoveredValue121;
      byte[] recoveredValue122;
      tryExitrecoveredValue51: {
tryExitrecoveredValue52: {
try {
         com.spire.presentation.packages.sprclja recoveredValue53 = com.spire.presentation.packages.sprclja.spr_u06E9__u233A__uFEFF__u2014_();
         com.spire.presentation.packages.sprclja recoveredValue54 = recoveredValue53;
         com.spire.presentation.PictureShape recoveredValue55 = ((com.spire.presentation.drawing.PictureFillFormat)(this)).getPicture();
         com.spire.presentation.packages.spryfz recoveredValue56 = ((com.spire.presentation.PictureShape)(recoveredValue55)).spr_u2026_;
         java.lang.String recoveredValue57 = ((com.spire.presentation.packages.spryfz)(recoveredValue56)).spr_u201C_;
         java.lang.String recoveredValue58 = ((java.lang.String)(recoveredValue57)).toLowerCase();
         java.lang.String recoveredValue59 = "png";
         boolean recoveredValue60 = ((java.lang.String)(recoveredValue58)).contains((java.lang.CharSequence)(recoveredValue59));
         com.spire.presentation.packages.sprclja recoveredValue89;
         joinrecoveredValue61: {
   if ((recoveredValue60 ? 1 : 0) == 0) {
            com.spire.presentation.PictureShape recoveredValue62 = ((com.spire.presentation.drawing.PictureFillFormat)(this)).getPicture();
            com.spire.presentation.packages.spryfz recoveredValue63 = ((com.spire.presentation.PictureShape)(recoveredValue62)).spr_u2026_;
            java.lang.String recoveredValue64 = ((com.spire.presentation.packages.spryfz)(recoveredValue63)).spr_u201C_;
            java.lang.String recoveredValue65 = ((java.lang.String)(recoveredValue64)).toLowerCase();
            java.lang.String recoveredValue66 = "dHe";
            java.lang.String recoveredValue67 = com.spire.presentation.packages.sprkbz.spr_u2156__u201C_((java.lang.String)(recoveredValue66));
            boolean recoveredValue68 = ((java.lang.String)(recoveredValue65)).contains((java.lang.CharSequence)(recoveredValue67));
            if ((recoveredValue68 ? 1 : 0) == 0) {
               com.spire.presentation.PictureShape recoveredValue69 = ((com.spire.presentation.drawing.PictureFillFormat)(this)).getPicture();
               com.spire.presentation.packages.spryfz recoveredValue70 = ((com.spire.presentation.PictureShape)(recoveredValue69)).spr_u2026_;
               java.lang.String recoveredValue71 = ((com.spire.presentation.packages.spryfz)(recoveredValue70)).spr_u201C_;
               java.lang.String recoveredValue72 = ((java.lang.String)(recoveredValue71)).toLowerCase();
               java.lang.String recoveredValue73 = "aLs";
               java.lang.String recoveredValue74 = com.spire.presentation.packages.sprkbz.spr_u2156__u201C_((java.lang.String)(recoveredValue73));
               boolean recoveredValue75 = ((java.lang.String)(recoveredValue72)).contains((java.lang.CharSequence)(recoveredValue74));
               com.spire.presentation.packages.sprclja recoveredValue81;
               joinrecoveredValue76: {
         if ((recoveredValue75 ? 1 : 0) == 0) {
                  recoveredValue81 = (com.spire.presentation.packages.sprclja)(recoveredValue54);
                  break joinrecoveredValue76;
               } else {
                  com.spire.presentation.packages.sprclja recoveredValue78 = com.spire.presentation.packages.sprclja.spr_u25A8__u233A__uFEFF__u2014_();
                  com.spire.presentation.packages.sprclja recoveredValue79 = recoveredValue78;
                  recoveredValue81 = (com.spire.presentation.packages.sprclja)(recoveredValue79);
                  break joinrecoveredValue76;
               }
               }
               recoveredValue89 = (com.spire.presentation.packages.sprclja)(recoveredValue81);
               break joinrecoveredValue61;
            } else {
               com.spire.presentation.packages.sprclja recoveredValue83 = com.spire.presentation.packages.sprclja.spr_u21A0__u233A__uFEFF__u2014_();
               com.spire.presentation.packages.sprclja recoveredValue84 = recoveredValue83;
               recoveredValue89 = (com.spire.presentation.packages.sprclja)(recoveredValue84);
               break joinrecoveredValue61;
            }
         } else {
            com.spire.presentation.packages.sprclja recoveredValue86 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
            com.spire.presentation.packages.sprclja recoveredValue87 = recoveredValue86;
            recoveredValue89 = (com.spire.presentation.packages.sprclja)(recoveredValue87);
            break joinrecoveredValue61;
         }
         }
         this.spr_u2580__u2539_((float)(arg1), (int)(recoveredValue37), (int)(recoveredValue38), (int[])(recoveredValue5), (int[])(recoveredValue7));
         int recoveredValue90 = recoveredValue5[0];
         int recoveredValue91 = recoveredValue90;
         int recoveredValue92 = recoveredValue7[0];
         int recoveredValue93 = recoveredValue92;
         com.spire.presentation.packages.sprvkja recoveredValue94 = this.spr_u2031__u253A_((com.spire.presentation.packages.sprvkja)(recoveredValue36), (int)(recoveredValue91));
         com.spire.presentation.packages.sprvkja recoveredValue95 = recoveredValue94;
         recoveredValue50 = (com.spire.presentation.packages.sprvkja)(recoveredValue95);
         com.spire.presentation.PictureShape recoveredValue96 = ((com.spire.presentation.drawing.PictureFillFormat)(this)).getPicture();
         com.spire.presentation.drawing.IImageData recoveredValue97 = ((com.spire.presentation.PictureShape)(recoveredValue96)).getEmbedImage();
         byte[] recoveredValue98 = ((com.spire.presentation.drawing.IImageData)(recoveredValue97)).getData();
         int recoveredValue99 = recoveredValue98.length;
         byte[] recoveredValue100 = this.spr_u252D__u253A_((com.spire.presentation.packages.sprvkja)(recoveredValue94), (com.spire.presentation.packages.sprclja)(recoveredValue89), (int)(recoveredValue93), (int)(recoveredValue99));
         byte[] recoveredValue101 = recoveredValue100;
         if (!(recoveredValue100 != null)) {
            int recoveredValue102 = 0;
            recoveredValue112 = (com.spire.presentation.packages.sprvkja)(recoveredValue95);
recoveredValue113 = (int)(recoveredValue91);
recoveredValue114 = (int)(recoveredValue93);
recoveredValue115 = (com.spire.presentation.packages.sprclja)(recoveredValue89);
recoveredValue116 = (byte[])(recoveredValue101);
recoveredValue117 = (int)(recoveredValue102);
            break tryExitrecoveredValue51;
         }
         recoveredValue118 = (com.spire.presentation.packages.sprvkja)(recoveredValue95);
recoveredValue119 = (int)(recoveredValue91);
recoveredValue120 = (int)(recoveredValue93);
recoveredValue121 = (com.spire.presentation.packages.sprclja)(recoveredValue89);
recoveredValue122 = (byte[])(recoveredValue101);
         break tryExitrecoveredValue52;
      } catch (java.lang.Exception recoveredValue105) {
         com.spire.presentation.packages.sprvkja recoveredValue106 = recoveredValue50;
         tryExitrecoveredValue107: {
   try {
            
            break tryExitrecoveredValue107;
         } catch (java.lang.Throwable recoveredValue109) {
            if (recoveredValue36 == null) {
               if (recoveredValue106 == null) {
                  throw recoveredValue109;
               } else {
                  ((com.spire.presentation.packages.sprvkja)(recoveredValue106)).dispose();
                  throw recoveredValue109;
               }
            } else {
               ((com.spire.presentation.packages.sprvkja)(recoveredValue36)).dispose();
               if (recoveredValue106 == null) {
                  throw recoveredValue109;
               } else {
                  ((com.spire.presentation.packages.sprvkja)(recoveredValue106)).dispose();
                  throw recoveredValue109;
               }
            }
         }
         }
         if (recoveredValue36 == null) {
            if (recoveredValue106 == null) {
               return ((1 & 1) != 0);
            } else {
               ((com.spire.presentation.packages.sprvkja)(recoveredValue106)).dispose();
               return ((1 & 1) != 0);
            }
         } else {
            ((com.spire.presentation.packages.sprvkja)(recoveredValue36)).dispose();
            if (recoveredValue106 == null) {
               return ((1 & 1) != 0);
            } else {
               ((com.spire.presentation.packages.sprvkja)(recoveredValue106)).dispose();
               return ((1 & 1) != 0);
            }
         }
      } catch (java.lang.Throwable recoveredValue110) {
         com.spire.presentation.packages.sprvkja recoveredValue111 = recoveredValue50;
         if (recoveredValue36 == null) {
            if (recoveredValue111 == null) {
               throw recoveredValue110;
            } else {
               ((com.spire.presentation.packages.sprvkja)(recoveredValue111)).dispose();
               throw recoveredValue110;
            }
         } else {
            ((com.spire.presentation.packages.sprvkja)(recoveredValue36)).dispose();
            if (recoveredValue111 == null) {
               throw recoveredValue110;
            } else {
               ((com.spire.presentation.packages.sprvkja)(recoveredValue111)).dispose();
               throw recoveredValue110;
            }
         }
      }
      }
      com.spire.presentation.packages.sprpdja recoveredValue138;
      com.spire.presentation.drawing.IImageData recoveredValue139;
      tryExitrecoveredValue123: {
try {
         com.spire.presentation.packages.sprpdja recoveredValue125 = new com.spire.presentation.packages.sprpdja((byte[])(recoveredValue122));
         com.spire.presentation.packages.sprpdja recoveredValue126 = recoveredValue125;
         com.spire.presentation.Presentation recoveredValue127 = ((com.spire.presentation.drawing.PictureFillFormat)(this)).getPresentation();
         com.spire.presentation.collections.ImageCollection recoveredValue128 = ((com.spire.presentation.Presentation)(recoveredValue127)).getImages();
         com.spire.presentation.drawing.IImageData recoveredValue129 = ((com.spire.presentation.collections.ImageCollection)(recoveredValue128)).spr_u2580__u3004_((com.spire.presentation.packages.spreen)(recoveredValue126));
         com.spire.presentation.drawing.IImageData recoveredValue130 = recoveredValue129;
         com.spire.presentation.PictureShape recoveredValue131 = ((com.spire.presentation.drawing.PictureFillFormat)(this)).getPicture();
         ((com.spire.presentation.PictureShape)(recoveredValue131)).setEmbedImage((com.spire.presentation.drawing.IImageData)(recoveredValue130));
         recoveredValue138 = (com.spire.presentation.packages.sprpdja)(recoveredValue126);
recoveredValue139 = (com.spire.presentation.drawing.IImageData)(recoveredValue130);
         break tryExitrecoveredValue123;
      } catch (java.lang.Exception recoveredValue133) {
         tryExitrecoveredValue134: {
   try {
            
            break tryExitrecoveredValue134;
         } catch (java.lang.Throwable recoveredValue136) {
            if (recoveredValue36 == null) {
               if (recoveredValue118 == null) {
                  throw recoveredValue136;
               } else {
                  ((com.spire.presentation.packages.sprvkja)(recoveredValue118)).dispose();
                  throw recoveredValue136;
               }
            } else {
               ((com.spire.presentation.packages.sprvkja)(recoveredValue36)).dispose();
               if (recoveredValue118 == null) {
                  throw recoveredValue136;
               } else {
                  ((com.spire.presentation.packages.sprvkja)(recoveredValue118)).dispose();
                  throw recoveredValue136;
               }
            }
         }
         }
         if (recoveredValue36 == null) {
            if (recoveredValue118 == null) {
               return ((1 & 1) != 0);
            } else {
               ((com.spire.presentation.packages.sprvkja)(recoveredValue118)).dispose();
               return ((1 & 1) != 0);
            }
         } else {
            ((com.spire.presentation.packages.sprvkja)(recoveredValue36)).dispose();
            if (recoveredValue118 == null) {
               return ((1 & 1) != 0);
            } else {
               ((com.spire.presentation.packages.sprvkja)(recoveredValue118)).dispose();
               return ((1 & 1) != 0);
            }
         }
      } catch (java.lang.Throwable recoveredValue137) {
         if (recoveredValue36 == null) {
            if (recoveredValue118 == null) {
               throw recoveredValue137;
            } else {
               ((com.spire.presentation.packages.sprvkja)(recoveredValue118)).dispose();
               throw recoveredValue137;
            }
         } else {
            ((com.spire.presentation.packages.sprvkja)(recoveredValue36)).dispose();
            if (recoveredValue118 == null) {
               throw recoveredValue137;
            } else {
               ((com.spire.presentation.packages.sprvkja)(recoveredValue118)).dispose();
               throw recoveredValue137;
            }
         }
      }
      }
      joinrecoveredValue140: {
if (recoveredValue36 == null) {
         
         break joinrecoveredValue140;
      } else {
         ((com.spire.presentation.packages.sprvkja)(recoveredValue36)).dispose();
         
         break joinrecoveredValue140;
      }
      }
      joinrecoveredValue143: {
if (recoveredValue118 == null) {
         
         break joinrecoveredValue143;
      } else {
         ((com.spire.presentation.packages.sprvkja)(recoveredValue118)).dispose();
         
         break joinrecoveredValue143;
      }
      }
      return ((1 & 1) != 0);

      }
      joinrecoveredValue146: {
if (recoveredValue36 == null) {
         
         break joinrecoveredValue146;
      } else {
         ((com.spire.presentation.packages.sprvkja)(recoveredValue36)).dispose();
         
         break joinrecoveredValue146;
      }
      }
      joinrecoveredValue149: {
if (recoveredValue112 == null) {
         
         break joinrecoveredValue149;
      } else {
         ((com.spire.presentation.packages.sprvkja)(recoveredValue112)).dispose();
         
         break joinrecoveredValue149;
      }
      }
      return ((recoveredValue117 & 1) != 0);


      }
      joinrecoveredValue152: {
if (recoveredValue36 == null) {
         
         break joinrecoveredValue152;
      } else {
         ((com.spire.presentation.packages.sprvkja)(recoveredValue36)).dispose();
         
         break joinrecoveredValue152;
      }
      }
      joinrecoveredValue155: {
if (recoveredValue1 == null) {
         
         break joinrecoveredValue155;
      } else {
         ((com.spire.presentation.packages.sprvkja)(recoveredValue1)).dispose();
         
         break joinrecoveredValue155;
      }
      }
      return ((recoveredValue49 & 1) != 0);


      }
      joinrecoveredValue158: {
if (recoveredValue32 == null) {
         
         break joinrecoveredValue158;
      } else {
         ((com.spire.presentation.packages.sprvkja)(recoveredValue32)).dispose();
         
         break joinrecoveredValue158;
      }
      }
      joinrecoveredValue161: {
if (recoveredValue1 == null) {
         
         break joinrecoveredValue161;
      } else {
         ((com.spire.presentation.packages.sprvkja)(recoveredValue1)).dispose();
         
         break joinrecoveredValue161;
      }
      }
      return ((recoveredValue35 & 1) != 0);

   }

   private void spr_u2580__u2539_(float arg0, int arg1, int arg2, int[] arg3, int[] arg4) {
      int recoveredValue0 = java.lang.Math.min((int)(arg1), (int)(arg2));
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (arg0 < 96.0F ? -1 : arg0 == 96.0F ? 0 : 1);
      if (!(recoveredValue2 > 0)) {
         float recoveredValue3 = (float)(recoveredValue1);
         float recoveredValue4 = (recoveredValue3 * 0.5F);
         int recoveredValue5 = (int)(recoveredValue4);
         int recoveredValue6 = java.lang.Math.max((int)(400), (int)(recoveredValue5));
         arg3[0] = recoveredValue6;
         arg4[0] = 65;
         return;
      }
      int recoveredValue7 = (arg0 < 150.0F ? -1 : arg0 == 150.0F ? 0 : 1);
      if (!(recoveredValue7 > 0)) {
         float recoveredValue8 = (float)(recoveredValue1);
         float recoveredValue9 = (recoveredValue8 * 0.699999988079071F);
         int recoveredValue10 = (int)(recoveredValue9);
         int recoveredValue11 = java.lang.Math.max((int)(500), (int)(recoveredValue10));
         arg3[0] = recoveredValue11;
         arg4[0] = 75;
         return;
      }
      int recoveredValue12 = (arg0 < 220.0F ? -1 : arg0 == 220.0F ? 0 : 1);
      if (!(recoveredValue12 > 0)) {
         float recoveredValue13 = (float)(recoveredValue1);
         float recoveredValue14 = (recoveredValue13 * 0.8500000238418579F);
         int recoveredValue15 = (int)(recoveredValue14);
         int recoveredValue16 = java.lang.Math.max((int)(600), (int)(recoveredValue15));
         arg3[0] = recoveredValue16;
         arg4[0] = 80;
         return;
      }
      int recoveredValue17 = (arg0 < 330.0F ? -1 : arg0 == 330.0F ? 0 : 1);
      if (!(recoveredValue17 > 0)) {
         float recoveredValue18 = (float)(recoveredValue1);
         float recoveredValue19 = (recoveredValue18 * 0.8999999761581421F);
         int recoveredValue20 = (int)(recoveredValue19);
         int recoveredValue21 = java.lang.Math.max((int)(700), (int)(recoveredValue20));
         arg3[0] = recoveredValue21;
         arg4[0] = 85;
         return;
      }
      float recoveredValue22 = (float)(recoveredValue1);
      float recoveredValue23 = (recoveredValue22 * 0.949999988079071F);
      int recoveredValue24 = (int)(recoveredValue23);
      int recoveredValue25 = java.lang.Math.max((int)(800), (int)(recoveredValue24));
      arg3[0] = recoveredValue25;
      arg4[0] = 90;
      return;
   }

   private byte[] spr_u252D__u253A_(com.spire.presentation.packages.sprvkja arg0, com.spire.presentation.packages.sprclja arg1, int arg2, int arg3) {
      java.lang.Object recoveredValue0 = null;
      byte[] recoveredValue1 = this.spr_u2590__u2539_((com.spire.presentation.packages.sprvkja)(arg0), (com.spire.presentation.packages.sprclja)(arg1), (int)(arg2));
      byte[] recoveredValue2 = recoveredValue1;
      if (recoveredValue1 == null) {
         return (byte[])(null);
      } else {
         int recoveredValue3 = recoveredValue2.length;
         if (!(recoveredValue3 >= arg3)) {
            return (byte[])(recoveredValue2);
         }
         return (byte[])(null);
      }
   }

   private com.spire.presentation.packages.sprvkja spr_u2031__u253A_(com.spire.presentation.packages.sprvkja arg0, int arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprvkja)(arg0)).spr_u222B__u00AC_();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprvkja)(arg0)).spr_u2525__uFEFF__u2014_();
      int recoveredValue3 = recoveredValue2;
      int recoveredValue25;
      int recoveredValue26;
      joinrecoveredValue4: {
if (recoveredValue1 <= recoveredValue3) {
         int recoveredValue5 = java.lang.Math.min((int)(arg1), (int)(recoveredValue3));
         int recoveredValue6 = recoveredValue5;
         float recoveredValue7 = (float)(recoveredValue1);
         float recoveredValue8 = (float)(recoveredValue3);
         float recoveredValue9 = (recoveredValue7 / recoveredValue8);
         float recoveredValue10 = (float)(recoveredValue6);
         float recoveredValue11 = (recoveredValue9 * recoveredValue10);
         int recoveredValue12 = (int)(recoveredValue11);
         int recoveredValue13 = recoveredValue12;
         recoveredValue25 = (int)(recoveredValue13);
recoveredValue26 = (int)(recoveredValue6);
         break joinrecoveredValue4;
      } else {
         int recoveredValue15 = java.lang.Math.min((int)(arg1), (int)(recoveredValue1));
         int recoveredValue16 = recoveredValue15;
         float recoveredValue17 = (float)(recoveredValue3);
         float recoveredValue18 = (float)(recoveredValue1);
         float recoveredValue19 = (recoveredValue17 / recoveredValue18);
         float recoveredValue20 = (float)(recoveredValue16);
         float recoveredValue21 = (recoveredValue19 * recoveredValue20);
         int recoveredValue22 = (int)(recoveredValue21);
         int recoveredValue23 = recoveredValue22;
         recoveredValue25 = (int)(recoveredValue16);
recoveredValue26 = (int)(recoveredValue23);
         break joinrecoveredValue4;
      }
      }
      com.spire.presentation.packages.sprvkja recoveredValue28 = new com.spire.presentation.packages.sprvkja((int)(recoveredValue25), (int)(recoveredValue26), (int)(2498570));
      com.spire.presentation.packages.sprvkja recoveredValue29 = recoveredValue28;
      try {
         com.spire.presentation.packages.sprfrja recoveredValue30 = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(recoveredValue29));
         com.spire.presentation.packages.sprfrja recoveredValue31 = recoveredValue30;
         ((com.spire.presentation.packages.sprfrja)(recoveredValue31)).spr_u2122__u00A7_((int)(2));
         ((com.spire.presentation.packages.sprfrja)(recoveredValue31)).spr_u253D__u250F_((int)(7));
         ((com.spire.presentation.packages.sprfrja)(recoveredValue31)).spr_u251D__u00A7_((int)(2));
         ((com.spire.presentation.packages.sprfrja)(recoveredValue31)).spr_u2526__u232E__uFEFF__u2014_((int)(2));
         com.spire.presentation.packages.sprmqja recoveredValue32 = com.spire.presentation.packages.sprmqja.spr_u2446__u25A2_();
         ((com.spire.presentation.packages.sprfrja)(recoveredValue31)).spr_u06E9__u2122_((com.spire.presentation.packages.sprmqja)(recoveredValue32));
         ((com.spire.presentation.packages.sprfrja)(recoveredValue31)).spr_u25A1__u00B6_((com.spire.presentation.packages.sprgmja)(arg0), (int)(0), (int)(0), (int)(recoveredValue25), (int)(recoveredValue26));
         return (com.spire.presentation.packages.sprvkja)(recoveredValue29);
      } catch (java.lang.Exception recoveredValue33) {
         ((com.spire.presentation.packages.sprvkja)(recoveredValue29)).dispose();
         com.spire.presentation.packages.sprvkja recoveredValue35 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)(arg0));
         return (com.spire.presentation.packages.sprvkja)(recoveredValue35);
      }
   }

   private byte[] spr_u2590__u2539_(com.spire.presentation.packages.sprvkja arg0, com.spire.presentation.packages.sprclja arg1, int arg2) {
      try {
         com.spire.presentation.packages.sprpdja recoveredValue1 = new com.spire.presentation.packages.sprpdja();
         com.spire.presentation.packages.sprpdja recoveredValue2 = recoveredValue1;
         com.spire.presentation.packages.sprclja recoveredValue3 = com.spire.presentation.packages.sprclja.spr_u06E9__u233A__uFEFF__u2014_();
         if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue3)))) {
            com.spire.presentation.packages.sprctja recoveredValue5 = new com.spire.presentation.packages.sprctja((int)(1));
            com.spire.presentation.packages.sprctja recoveredValue6 = recoveredValue5;
            com.spire.presentation.packages.sprjuja[] recoveredValue7 = ((com.spire.presentation.packages.sprctja)(recoveredValue6)).spr_u2544__u2022_();
            com.spire.presentation.packages.sprjuja recoveredValue10 = new com.spire.presentation.packages.sprjuja((com.spire.presentation.packages.sprfkja)((com.spire.presentation.packages.sprfkja.spr_u00AE_)), (int)(arg2));
            ((java.lang.Object[])(recoveredValue7))[0] = recoveredValue10;
            com.spire.presentation.packages.sprclja recoveredValue11 = com.spire.presentation.packages.sprclja.spr_u06E9__u233A__uFEFF__u2014_();
            com.spire.presentation.packages.sprpnja recoveredValue12 = this.spr_u251B__u2539_((com.spire.presentation.packages.sprclja)(recoveredValue11));
            com.spire.presentation.packages.sprpnja recoveredValue13 = recoveredValue12;
            ((com.spire.presentation.packages.sprvkja)(arg0)).spr_u2553__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue2), (com.spire.presentation.packages.sprpnja)(recoveredValue13), (com.spire.presentation.packages.sprctja)(recoveredValue6));
            byte[] recoveredValue14 = ((com.spire.presentation.packages.sprpdja)(recoveredValue2)).spr_u2584__u222B_();
            return (byte[])(recoveredValue14);
         }
         ((com.spire.presentation.packages.sprvkja)(arg0)).spr_u2154__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue2), (com.spire.presentation.packages.sprclja)(arg1));
         byte[] recoveredValue15 = ((com.spire.presentation.packages.sprpdja)(recoveredValue2)).spr_u2584__u222B_();
         return (byte[])(recoveredValue15);
      } catch (java.lang.Exception recoveredValue16) {
         return (byte[])(null);
      }
   }

   private com.spire.presentation.packages.sprpnja spr_u251B__u2539_(com.spire.presentation.packages.sprclja arg0) {
      com.spire.presentation.packages.sprpnja[] recoveredValue9;
      com.spire.presentation.packages.sprpnja[] recoveredValue10;
      int recoveredValue11;
      int recoveredValue12;
      tryExitrecoveredValue0: {
try {
         com.spire.presentation.packages.sprpnja[] recoveredValue1 = com.spire.presentation.packages.sprpnja.spr_u215C__u2339__uFEFF__u2014_();
         com.spire.presentation.packages.sprpnja[] recoveredValue2 = recoveredValue1;
         com.spire.presentation.packages.sprpnja[] recoveredValue3 = recoveredValue1;
         int recoveredValue4 = recoveredValue3.length;
         int recoveredValue5 = recoveredValue4;
         int recoveredValue6 = 0;
         recoveredValue9 = (com.spire.presentation.packages.sprpnja[])(recoveredValue2);
recoveredValue10 = (com.spire.presentation.packages.sprpnja[])(recoveredValue3);
recoveredValue11 = (int)(recoveredValue5);
recoveredValue12 = (int)(recoveredValue6);
         break tryExitrecoveredValue0;
      } catch (java.lang.Exception recoveredValue8) {
         return (com.spire.presentation.packages.sprpnja)(null);
      }
      }
      int recoveredValue13 = (int)(recoveredValue12);
      looprecoveredValue14: while (true) {
         if (recoveredValue13 >= recoveredValue11) {
            return (com.spire.presentation.packages.sprpnja)(null);
         } else {
            try {
               com.spire.presentation.packages.sprpnja recoveredValue15 = recoveredValue10[recoveredValue13];
               com.spire.presentation.packages.sprpnja recoveredValue16 = recoveredValue15;
               com.spire.presentation.packages.sprlzia recoveredValue17 = ((com.spire.presentation.packages.sprclja)(arg0)).spr_u2590__u2157_();
               com.spire.presentation.packages.sprlzia recoveredValue18 = ((com.spire.presentation.packages.sprpnja)(recoveredValue16)).spr_u322F__u20E0__u233B__uFEFF__u2014_();
               boolean recoveredValue19 = ((com.spire.presentation.packages.sprlzia)(recoveredValue17)).equals((java.lang.Object)(recoveredValue18));
               if (!((recoveredValue19 ? 1 : 0) == 0)) {
                  return (com.spire.presentation.packages.sprpnja)(recoveredValue16);
               }
               int recoveredValue20 = recoveredValue13 + (1);
               int recoveredValue21 = (int)(recoveredValue20);
               recoveredValue13 = recoveredValue21;
               continue looprecoveredValue14;
            } catch (java.lang.Exception recoveredValue22) {
               return (com.spire.presentation.packages.sprpnja)(null);
            }
         }
      }
   }

   private com.spire.presentation.packages.sprvkja spr_u2522__u253A_(byte[] arg0) {
      try {
         com.spire.presentation.packages.sprpdja recoveredValue1 = new com.spire.presentation.packages.sprpdja((byte[])(arg0));
         com.spire.presentation.packages.sprpdja recoveredValue2 = recoveredValue1;
         ((com.spire.presentation.packages.sprpdja)(recoveredValue1)).spr_u25CF__u2501_((long)(0L));
         com.spire.presentation.packages.sprvkja recoveredValue4 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.spreen)(recoveredValue2));
         return (com.spire.presentation.packages.sprvkja)(recoveredValue4);
      } catch (com.spire.presentation.packages.sprquha recoveredValue5) {
         try {
            java.lang.String recoveredValue6 = com.spire.presentation.packages.sprazia.spr_u2525__u2326__uFEFF__u2014_();
            java.lang.String recoveredValue7 = recoveredValue6;
            com.spire.presentation.packages.sprgmja recoveredValue17;
            com.spire.presentation.packages.sprvkja recoveredValue18;
            tryExitrecoveredValue8: {
      try {
               com.spire.presentation.packages.sprbhja.spr_u251A__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue7), (byte[])(arg0));
               com.spire.presentation.packages.sprgmja recoveredValue9 = com.spire.presentation.packages.sprgmja.spr_u222E__u2507_((java.lang.String)(recoveredValue7));
               com.spire.presentation.packages.sprgmja recoveredValue10 = recoveredValue9;
               com.spire.presentation.packages.sprvkja recoveredValue12 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)(recoveredValue10));
               com.spire.presentation.packages.sprvkja recoveredValue13 = recoveredValue12;
               recoveredValue17 = (com.spire.presentation.packages.sprgmja)(recoveredValue10);
      recoveredValue18 = (com.spire.presentation.packages.sprvkja)(recoveredValue13);
               break tryExitrecoveredValue8;
            } catch (java.lang.Throwable recoveredValue15) {
               boolean recoveredValue16 = com.spire.presentation.packages.sprbhja.spr_u2547__u2516_((java.lang.String)(recoveredValue7));
               if ((recoveredValue16 ? 1 : 0) == 0) {
                  throw recoveredValue15;
               } else {
                  com.spire.presentation.packages.sprbhja.spr_u222F__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue7));
                  throw recoveredValue15;
               }
            }
            }
            boolean recoveredValue19 = com.spire.presentation.packages.sprbhja.spr_u2547__u2516_((java.lang.String)(recoveredValue7));
            joinrecoveredValue20: {
      if ((recoveredValue19 ? 1 : 0) == 0) {
               
               break joinrecoveredValue20;
            } else {
               com.spire.presentation.packages.sprbhja.spr_u222F__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue7));
               
               break joinrecoveredValue20;
            }
            }
            return (com.spire.presentation.packages.sprvkja)(recoveredValue18);
         } catch (java.lang.Exception recoveredValue23) {
            return (com.spire.presentation.packages.sprvkja)(null);
         }
      }
   }
}
