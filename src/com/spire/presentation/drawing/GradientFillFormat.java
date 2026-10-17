package com.spire.presentation.drawing;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.ISlideComponent;
import com.spire.presentation.LinearGradientFill;
import com.spire.presentation.Presentation;
import com.spire.presentation.RelativeRectangle;
import com.spire.presentation.TileFlipMode;
import com.spire.presentation.TriState;
import com.spire.presentation.collections.GradientStopCollection;
import com.spire.presentation.packages.spragp;
import com.spire.presentation.packages.sprcjz;
import com.spire.presentation.packages.sprefa;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfcba;
import com.spire.presentation.packages.sprfrja;
import com.spire.presentation.packages.sprfuaa;
import com.spire.presentation.packages.sprgoca;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprhkz;
import com.spire.presentation.packages.spricja;
import com.spire.presentation.packages.spricr;
import com.spire.presentation.packages.sprkgba;
import com.spire.presentation.packages.sprksaa;
import com.spire.presentation.packages.sprmoz;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprnqz;
import com.spire.presentation.packages.sprnyja;
import com.spire.presentation.packages.sproar;
import com.spire.presentation.packages.sprodr;
import com.spire.presentation.packages.sprotaa;
import com.spire.presentation.packages.sproyaa;
import com.spire.presentation.packages.sprpvaa;
import com.spire.presentation.packages.sprqgp;
import com.spire.presentation.packages.sprqjz;
import com.spire.presentation.packages.sprrar;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprsqz;
import com.spire.presentation.packages.sprtqaa;
import com.spire.presentation.packages.sprtxaa;
import com.spire.presentation.packages.sprusca;
import com.spire.presentation.packages.sprvkja;
import com.spire.presentation.packages.sprybba;
import com.spire.presentation.packages.sprydr;
import com.spire.presentation.packages.sprywea;
import com.spire.presentation.packages.sprzdr;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public final class GradientFillFormat implements ISlideComponent, sprefa {
   private static final sprusca spr_u2046_;
   public RelativeRectangle spr_u2122_ = new RelativeRectangle();
   public GradientShapeType spr_u2021_;
   public GradientStyle spr_u2022_;
   private static final float spr_u00AE_ = 2.2F;
   public RelativeRectangle spr_u00A9_ = new RelativeRectangle();
   private static final float spr_u2019_ = 0.45454544F;
   private LinearGradientFill spr_u00B6_;
   private ISlideComponent spr_u201C_;
   private static float[] spr_u2018_;
   private static float[] spr_u2020_;
   private static String[] spr_u2026_;
   private static float[][] spr_u203C_;
   public GradientStopCollection spr_u201D_ = new GradientStopCollection(this);
   public TileFlipMode spr_u2031_;

   public GradientFillFormat(ISlideComponent islidecomponent) {
      this.spr_u201C_ = islidecomponent;
      this.spr_u00B6_ = new LinearGradientFill();
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   public void setGradientShape(GradientShapeType gradientshapetype) {
      this.spr_u2021_ = gradientshapetype;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
      if (this.spr_u201D_.getCount() >= 2) {
         sprhfr ax = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("gsLst", a);
         ax.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
         Iterator axx;
         Iterator iterator1 = axx = this.spr_u201D_.iterator();

         while (iterator1.hasNext()) {
            GradientStop axxx = (GradientStop)axx.next();
            iterator1 = axx;
            axxx.getColor().spr_u2521__u2557_/* $VF was: spr┡╗ */(ax, "gs", true).spr_u258D__u253A_/* $VF was: spr▍┺ */("pos", "", axxx.getPosition() * 100.0F);
         }
      }

      String ax;
      sprhfr sprhfrx;
      switch (sprzdr.spr_u201D_[this.spr_u2031_.ordinal()]) {
         case 1:
         default:
            ax = null;
            sprhfrx = sprhfr;
            break;
         case 2:

            ax = "none";
            sprhfrx = sprhfr;
            break;
         case 3:
            ax = "x";
            sprhfrx = sprhfr;
            break;
         case 4:
            ax = "y";
            sprhfrx = sprhfr;
            break;
         case 5:
            ax = "xy";
            sprhfrx = sprhfr;
      }

      sprhfrx.spr_u250F__u253B_/* $VF was: spr┏┻ */("flip", "", ax);
      GradientFillFormat gradientfillformat1;
      if (this.spr_u2021_ == GradientShapeType.LINEAR) {
         sprhfr sprhfrx__local124_17 = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("lin", a);
         gradientfillformat1 = this;
         sprhfrx__local124_17.spr_u257A__u253B_/* $VF was: spr╺┻ */("ang", "", this.getLinearGradientFill().getAngle(), Float.NaN);
         sprhfrx__local124_17.spr_u3004__u253B_/* $VF was: spr〄┻ */("scaled", "", this.getLinearGradientFill().isScaled());
      } else if (this.spr_u2021_ == GradientShapeType.NONE) {
         gradientfillformat1 = this;
      } else {
         sprhfr sprhfrx__local131_17 = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("path", a);
         switch (sprzdr.spr_u203C_[this.spr_u2021_.ordinal()]) {
            case 1:
            case 2:
            default:
               ax = null;
               sprhfrx__local131_17 = sprhfrx__local131_17;
               break;
            case 3:

               ax = "rect";
               sprhfrx__local131_17 = sprhfrx__local131_17;
               break;
            case 4:
               ax = "circle";
               sprhfrx__local131_17 = sprhfrx__local131_17;
               break;
            case 5:
               ax = "shape";
               sprhfrx__local131_17 = sprhfrx__local131_17;
         }

         sprhfrx__local131_17.spr_u250F__u253B_/* $VF was: spr┏┻ */("path", "", ax);
         if (this.spr_u2022_ != GradientStyle.NONE) {
            gradientfillformat1 = this;
            int i = this.spr_u2022_.getValue() - GradientStyle.FROM_CORNER_1.getValue();
            this.spr_u00A9_.setY(spr_u203C_[i][0]);
            this.spr_u00A9_.setX(spr_u203C_[i][1]);
            this.spr_u00A9_.setHeight(0.0F);
            this.spr_u00A9_.setWidth(0.0F);
            this.spr_u2122_.setY(spr_u203C_[i][2]);
            this.spr_u2122_.setX(spr_u203C_[i][3]);
            this.spr_u2122_.setHeight(spr_u203C_[i][4]);
            this.spr_u2122_.setWidth(spr_u203C_[i][5]);
            this.spr_u00A9_.spr_u2153__u253B_/* $VF was: spr⅓┻ */(sprhfrx__local131_17, "fillToRect");
         } else {
            gradientfillformat1 = this;
            this.spr_u00A9_.spr_u2153__u253B_/* $VF was: spr⅓┻ */(sprhfrx__local131_17, "fillToRect");
         }
      }

      gradientfillformat1.spr_u2122_.spr_u2153__u253B_/* $VF was: spr⅓┻ */(sprhfr, "tileRect");
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) throws Exception {
      String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
      GradientFillFormat gradientfillformat1;
      switch (spr_u2046_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("flip", "", null))) {
         case 0:
            gradientfillformat1 = this;


            this.spr_u2031_ = TileFlipMode.NONE;
            break;
         case 1:
            gradientfillformat1 = this;
            this.spr_u2031_ = TileFlipMode.HORIZONTAL;
            break;
         case 2:
            gradientfillformat1 = this;
            this.spr_u2031_ = TileFlipMode.VERTICAL;
            break;
         case 3:
            gradientfillformat1 = this;
            this.spr_u2031_ = TileFlipMode.HORIZONTAL_AND_VERTICAL;
            break;
         default:
            gradientfillformat1 = this;
            this.spr_u2031_ = TileFlipMode.UN_DEFINED;
      }

      gradientfillformat1.spr_u2122_.spr_u25D0__u253B_/* $VF was: spr◐┻ */(sprhfr, "tileRect");
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u2026_, s)) == null) {
         gradientfillformat1 = this;
         this.spr_u2022_ = GradientStyle.NONE;
      } else if ("lin".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
         gradientfillformat1 = this;
         this.spr_u2022_ = GradientStyle.NONE;
         this.spr_u2021_ = GradientShapeType.LINEAR;
         this.getLinearGradientFill().setAngle(sprhfrx.spr_u25A4__u253A_/* $VF was: spr▤┺ */("ang", "", 0.0F));
         this.getLinearGradientFill().isScaled(sprhfrx.spr_u251D__u253B_/* $VF was: spr┝┻ */("scaled", ""));
      } else {
         label104: {
            if ("path".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
               switch (spr_u2046_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("path", "", null))) {
                  case 4:
                     gradientfillformat1 = this;


                     this.spr_u2021_ = GradientShapeType.RECTANGLE;
                     break;
                  case 5:
                     gradientfillformat1 = this;
                     this.spr_u2021_ = GradientShapeType.RADIAL;
                     break;
                  case 6:
                     gradientfillformat1 = this;
                     this.spr_u2021_ = GradientShapeType.PATH;
                     break;
                  default:
                     gradientfillformat1 = this;
                     this.spr_u2021_ = GradientShapeType.NONE;
               }

               gradientfillformat1.spr_u00A9_.spr_u25D0__u253B_/* $VF was: spr◐┻ */(sprhfrx, "fillToRect");
               if (this.spr_u00A9_.getWidth() != 0.0F || this.spr_u00A9_.getHeight() != 0.0F) {
                  gradientfillformat1 = this;
                  this.spr_u2022_ = GradientStyle.NONE;
                  break label104;
               }

               if (this.spr_u00A9_.getX() == 0.0F) {
                  if (this.spr_u00A9_.getY() == 0.0F) {
                     this.spr_u2022_ = GradientStyle.FROM_CORNER_1;
                     gradientfillformat1 = this;
                  } else if (this.spr_u00A9_.getY() == 1.0F) {
                     this.spr_u2022_ = GradientStyle.FROM_CORNER_2;
                     gradientfillformat1 = this;
                  } else {
                     this.spr_u2022_ = GradientStyle.NONE;
                     gradientfillformat1 = this;
                  }
                  break label104;
               }

               if (this.spr_u00A9_.getX() == 1.0F) {
                  if (this.spr_u00A9_.getY() == 0.0F) {
                     this.spr_u2022_ = GradientStyle.FROM_CORNER_3;
                     gradientfillformat1 = this;
                  } else if (this.spr_u00A9_.getY() == 1.0F) {
                     this.spr_u2022_ = GradientStyle.FROM_CORNER_4;
                     gradientfillformat1 = this;
                  } else {
                     this.spr_u2022_ = GradientStyle.NONE;
                     gradientfillformat1 = this;
                  }
                  break label104;
               }

               if (this.spr_u00A9_.getX() == 0.5F && this.spr_u00A9_.getY() == 0.5F) {
                  gradientfillformat1 = this;
                  this.spr_u2022_ = GradientStyle.FROM_CENTER;
                  break label104;
               }
            } else {
               this.spr_u2022_ = GradientStyle.NONE;
            }

            gradientfillformat1 = this;
         }
      }

      gradientfillformat1.spr_u201D_ = new GradientStopCollection(this);
      sprhfr ax;
      if ((ax = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("gsLst", s)) != null) {
         sprhfr[] axx;
         int i = (axx = ax.spr_u2122__u253C_/* $VF was: spr™┼ */("gs", s)).length;

         int axxx;
         for (int k = axxx = 0; k < i; k = axxx) {
            sprhfr axxxx = axx[axxx];
            float axxxxx = axxxx.spr_u2511__u253B_/* $VF was: spr┑┻ */("pos", "", 0.0F) / 100.0F;
            ColorFormat colorformat = ColorFormat.spr_u2515__u2557_/* $VF was: spr┕╗ */(axxxx, this);
            axxx++;
            this.spr_u201D_.spr_u2508__u3020_/* $VF was: spr┈〠 */(axxxxx, colorformat);
         }
      }
   }

   public GradientStopCollection getGradientStops() {
      return this.spr_u201D_;
   }

   public void spr_u2546__u253A_/* $VF was: spr╆┺ */(sprksaa sprksaa, sprksaa sprksaa2, sprgoca sprgoca) throws Exception {
      sprksaa sprksaax;
      label248: {
         sprtqaa a = sproyaa.spr_u21C6__u25A2_/* $VF was: spr⇆▢ */(sprksaa, sprksaa, 407);
         sprotaa sprotaa = sproyaa.spr_u2242__u25A2_/* $VF was: spr≂▢ */(sprksaa, sprksaa, 412);
         if (a != null && a.spr_u258D__u25A2_/* $VF was: spr▍▢ */() > 6) {
            float f1 = (float)(sproyaa.spr_u252E__u25A4_/* $VF was: spr┮▤ */(sprksaa, sprksaa, 386, 65536L) & 4294967295L) / 65536.0F;
            float f3 = (float)(sproyaa.spr_u252E__u25A4_/* $VF was: spr┮▤ */(sprksaa, sprksaa, 388, 65536L) & 4294967295L) / 65536.0F - f1;
            byte[] abyte = a.spr_u2540_/* $VF was: spr╀ */();
            int i2 = 0;
            int j2 = i2 + 4;
            int ax = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i2);
            int axx = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, j2);
            if (a.spr_u258D__u25A2_/* $VF was: spr▍▢ */() < 6 + axx * ax || axx != 8) {
               throw new sprpvaa(sprkgba.spr_u2156__u201C_/* $VF was: spr⅖“ */(")d\u001ey\u001e6\u001es\rr\u0005x\u000b6\u000bd\rr\u0005s\u0002bLe\u0018y\u001ceB"));
            }

            int axxx;
            for (int k2 = axxx = 0; k2 < ax; k2 = ++axxx) {
               int l = 6 + axx * axxx;
               float axxxx;
               if ((axxxx = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, l + 4) / 65536.0F) >= 0.0F && axxxx <= 1.0F) {
                  int axxxxx;
                  if ((axxxxx = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(255.0F * (f1 + axxxx * f3))) > 255) {
                     axxxxx = 255;
                  }

                  if (axxxxx < 0) {
                     axxxxx = 0;
                  }

                  this.spr_u201D_
                     .spr_u2501__u3027_/* $VF was: spr━〧 */(axxxx, sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(axxxxx & 0xFF, abyte[l] & 255, abyte[l + 1] & 255, abyte[l + 2] & 255));
               }
            }

            if (this.spr_u201D_.spr_u222C__u3020_/* $VF was: spr∬〠 */(0.0F) == null) {
               ColorFormat colorformat5 = new ColorFormat(this);
               colorformat5.spr_u2476__u2557_/* $VF was: spr⑶╗ */(sprksaa, sprksaa, 385, 386, 16777215L);
               this.spr_u201D_.spr_u258F__u3020_/* $VF was: spr▏〠 */(0, 0.0F, colorformat5);
            }

            if (this.spr_u201D_.spr_u222C__u3020_/* $VF was: spr∬〠 */(1.0F) == null) {
               ColorFormat colorformat6 = new ColorFormat(this);
               colorformat6.spr_u2476__u2557_/* $VF was: spr⑶╗ */(sprksaa, sprksaa, 387, 388, 16777215L);
               this.spr_u201D_.spr_u2508__u3020_/* $VF was: spr┈〠 */(1.0F, colorformat6);
            }
         } else {
            if (sprotaa == null || (sprotaa.spr_u2540_/* $VF was: spr╀ */() & 4294967295L) == 1073741827L) {
               this.spr_u201D_.spr_u2501__u3027_/* $VF was: spr━〧 */(0.0F, sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */());
               this.spr_u201D_.spr_u2501__u3027_/* $VF was: spr━〧 */(1.0F, sprmqja.spr_u252C__u25A1_/* $VF was: spr┬□ */());
               this.spr_u201D_.get(0).getColor().spr_u2476__u2557_/* $VF was: spr⑶╗ */(sprksaa, sprksaa, 385, 386, 16777215L);
               this.spr_u201D_.get(1).getColor().spr_u2476__u2557_/* $VF was: spr⑶╗ */(sprksaa, sprksaa, 387, 388, 16777215L);
               sprksaax = sprksaa;
               break label248;
            }

            if ((sprotaa.spr_u2540_/* $VF was: spr╀ */() & 4294967295L) == 1073741835L) {
               this.spr_u201D_.spr_u2501__u3027_/* $VF was: spr━〧 */(0.0F, sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */());
               this.spr_u201D_.spr_u2501__u3027_/* $VF was: spr━〧 */(1.0F, sprmqja.spr_u252C__u25A1_/* $VF was: spr┬□ */());
               this.spr_u201D_.get(0).getColor().spr_u2476__u2557_/* $VF was: spr⑶╗ */(sprksaa, sprksaa, 385, 386, 16777215L);
               sprotaa ax = sproyaa.spr_u2242__u25A2_/* $VF was: spr≂▢ */(sprksaa, sprksaa, 387);
               ColorFormat axx;
               (axx = this.spr_u201D_.get(1).getColor()).spr_u25A4__u2547_/* $VF was: spr▤╇ */(this.spr_u201D_.get(0).getColor());
               int axxx = 0;
               int l3 = axxx;

               while (l3 < axx.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */()) {
                  if (axx.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2534_/* $VF was: spr┴ */(axxx).spr_u215E__u253A_/* $VF was: spr⅞┺ */()) {
                     spricr spricr = axx.spr_u2122__u2557_/* $VF was: spr™╗ */();
                     l3 = axxx;
                     spricr.spr_u233B__u00A9_/* $VF was: spr⌻© */(axxx);
                  } else {
                     l3 = ++axxx;
                  }
               }

               long j1;
               if (((j1 = sproyaa.spr_u252E__u25A4_/* $VF was: spr┮▤ */(sprksaa, sprksaa, 388, 65536L)) & 4294967295L) < 65536L) {
                  axx.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u2022_, (float)(j1 & 4294967295L) / 65536.0F);
               }

               int j = 0;
               if (ax != null) {
                  axx.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u232D_, 0.0F);
                  j = (int)((ax.spr_u2540_/* $VF was: spr╀ */() & 4294967295L) >> 16 & 255L);
                  ColorFormat colorformat7;
                  if ((ax.spr_u2540_/* $VF was: spr╀ */() & 4294967295L & 65535L) == 496L) {
                     colorformat7 = axx;
                     axx.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u224B_, j / 255.0F);
                  } else {
                     if ((ax.spr_u2540_/* $VF was: spr╀ */() & 4294967295L & 65535L) == 752L) {
                        axx.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u00A9_, j / 255.0F);
                     }

                     colorformat7 = axx;
                  }

                  colorformat7.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u232C_, 0.0F);
               }
            }
         }

         sprksaax = sprksaa;
      }

      float f2;
      label195: {
         sprotaa sprotaa = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sproyaa.spr_u25A1__u25A2_/* $VF was: spr□▢ */(sprksaax, 384), sprotaa.class);
         sprfuaa sprfuaa = sproyaa.spr_u2158__u25A4_/* $VF was: spr⅘▤ */(sprksaa);
         f2 = (int)(sproyaa.spr_u252E__u25A4_/* $VF was: spr┮▤ */(sprksaa, sprksaa, 396, 0L) & 4294967295L) / 100.0F;
         if (sprotaa != null) {
            switch ((int)sprotaa.spr_u2540_/* $VF was: spr╀ */()) {
               case 4:
               case 7:

                  this.setGradientShape(GradientShapeType.LINEAR);
                  this.getLinearGradientFill().setAngle(0.0F);
                  this.getLinearGradientFill()
                     .setAngle(Math.abs((int)(sproyaa.spr_u252E__u25A4_/* $VF was: spr┮▤ */(sprksaa, sprksaa, 395, 0L) & 4294967295L) / 65536.0F) + 90.0F);
                  if (this.getLinearGradientFill().getAngle() != 90.0F) {
                     f2 = f2 > 0.0F ? f2 - 1.0F : f2 + 1.0F;
                  }

                  this.getLinearGradientFill().isScaled(TriState.TRUE);
                  break label195;
               case 5:
                  this.setGradientShape(GradientShapeType.RECTANGLE);
                  sprotaa sprotaax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprfuaa.spr_u2447__u00A9_/* $VF was: spr⑇© */(397), sprotaa.class);
                  sprotaa sprotaaxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprfuaa.spr_u2447__u00A9_/* $VF was: spr⑇© */(398), sprotaa.class);
                  sprotaa sprotaaxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprfuaa.spr_u2447__u00A9_/* $VF was: spr⑇© */(399), sprotaa.class);
                  sprotaa sprotaaxxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprfuaa.spr_u2447__u00A9_/* $VF was: spr⑇© */(400), sprotaa.class);
                  this.spr_u00A9_ = RelativeRectangle.spr_u2530__u2153_/* $VF was: spr┰⅓ */(
                     (sprotaax != null ? (int)(sprotaax.spr_u2540_/* $VF was: spr╀ */() & 4294967295L) : 0) / 65536.0F,
                     (sprotaaxx != null ? (int)(sprotaaxx.spr_u2540_/* $VF was: spr╀ */() & 4294967295L) : 0) / 65536.0F,
                     (sprotaaxxx != null ? (int)(sprotaaxxx.spr_u2540_/* $VF was: spr╀ */() & 4294967295L) : 0) / 65536.0F,
                     (sprotaaxxxx != null ? (int)(sprotaaxxxx.spr_u2540_/* $VF was: spr╀ */() & 4294967295L) : 0) / 65536.0F
                  );
                  if (this.spr_u00A9_.getWidth() != 0.0F || this.spr_u00A9_.getHeight() != 0.0F) {
                     this.spr_u2022_ = GradientStyle.NONE;
                  } else if (this.spr_u00A9_.getX() == 0.0F) {
                     if (this.spr_u00A9_.getY() == 0.0F) {
                        this.spr_u2022_ = GradientStyle.FROM_CORNER_1;
                     } else if (this.spr_u00A9_.getY() == 1.0F) {
                        this.spr_u2022_ = GradientStyle.FROM_CORNER_2;
                     } else {
                        this.spr_u2022_ = GradientStyle.NONE;
                     }
                  } else if (this.spr_u00A9_.getX() == 1.0F) {
                     if (this.spr_u00A9_.getY() == 0.0F) {
                        this.spr_u2022_ = GradientStyle.FROM_CORNER_3;
                     } else if (this.spr_u00A9_.getY() == 1.0F) {
                        this.spr_u2022_ = GradientStyle.FROM_CORNER_4;
                     } else {
                        this.spr_u2022_ = GradientStyle.NONE;
                     }
                  } else if (this.spr_u00A9_.getX() == 0.5F && this.spr_u00A9_.getY() == 0.5F) {
                     this.spr_u2022_ = GradientStyle.FROM_CENTER;
                  } else {
                     this.spr_u2022_ = GradientStyle.NONE;
                  }
                  break label195;
               case 6:
                  this.setGradientShape(GradientShapeType.PATH);
                  this.spr_u2022_ = GradientStyle.FROM_CENTER;
                  this.spr_u00A9_ = new RelativeRectangle(0.5F, 0.5F, 0.0F, 0.0F);
                  break label195;
            }
         }

      }

      if (f2 != 1.0F) {
         if (f2 >= 0.0F) {
            GradientStopCollection gradientstopcollection1 = new GradientStopCollection(this);
            int l1;
            if (f2 > 0.0F) {
               for (int j3 = l1 = 0; j3 < this.spr_u201D_.getCount() - 1; j3 = l1) {
                  ColorFormat colorformat3 = new ColorFormat(this, this.spr_u201D_.get(l1).getColor());
                  float f6 = this.spr_u201D_.get(l1).getPosition();
                  l1++;
                  gradientstopcollection1.spr_u2508__u3020_/* $VF was: spr┈〠 */(f6 * f2, colorformat3);
               }
            }

            for (int k3 = l1 = this.spr_u201D_.getCount() - 1; k3 >= 0; k3 = l1) {
               ColorFormat colorformat4 = new ColorFormat(this, this.spr_u201D_.get(l1).getColor());
               float f8 = this.spr_u201D_.get(l1).getPosition() * (1.0F - f2);
               l1--;
               gradientstopcollection1.spr_u2508__u3020_/* $VF was: spr┈〠 */(1.0F - f8, colorformat4);
            }

            this.spr_u201D_ = gradientstopcollection1;
         } else {
            if (f2 < 0.0F) {
               GradientStopCollection gradientstopcollection = new GradientStopCollection(this);
               int k1;
               if (f2 > -1.0F) {
                  for (int l2 = k1 = this.spr_u201D_.getCount() - 1; l2 > 0; l2 = k1) {
                     ColorFormat colorformat1 = new ColorFormat(this, this.spr_u201D_.get(k1).getColor());
                     float f5 = 1.0F - this.spr_u201D_.get(k1).getPosition();
                     float f9 = 1.0F + f2;
                     k1--;
                     gradientstopcollection.spr_u2508__u3020_/* $VF was: spr┈〠 */(f5 * f9, colorformat1);
                  }
               }

               for (int i3 = k1 = 0; i3 < this.spr_u201D_.getCount(); i3 = k1) {
                  ColorFormat colorformat2 = new ColorFormat(this, this.spr_u201D_.get(k1).getColor());
                  float f7 = (1.0F - this.spr_u201D_.get(k1).getPosition()) * -f2;
                  k1++;
                  gradientstopcollection.spr_u2508__u3020_/* $VF was: spr┈〠 */(1.0F - f7, colorformat2);
               }

               this.spr_u201D_ = gradientstopcollection;
            }
         }
      }
   }

   public spragp spr_u258D__u2539_/* $VF was: spr▍┹ */(ActiveSlide activeslide, sprodr sprodr) {
      if (this.spr_u201D_.getCount() < 2) {
         return null;
      }

      spragp spragp = new spragp();
      float f = -1.0F;
      ColorFormat colorformat = null;

      for (Object __recoveredObject546 : this.spr_u201D_) { GradientStop gradientstop = (GradientStop)__recoveredObject546;
         if (!spragp.spr_u2444__u00A9_/* $VF was: spr⑄© */(gradientstop.getPosition())) {
            spragp.spr_u2545__u00AC_/* $VF was: spr╅¬ */(gradientstop.getPosition(), gradientstop.getColor().spr_u2528__u2557_/* $VF was: spr┨╗ */(activeslide, sprodr));
         }

         if (gradientstop.getPosition() >= f) {
            f = gradientstop.getPosition();
            colorformat = gradientstop.getColor();
         }
      }

      if ((Float)spragp.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(spragp.size() - 1) < 1.0F) {
         spragp.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1.0F, colorformat.spr_u2528__u2557_/* $VF was: spr┨╗ */(activeslide, sprodr));
      }

      if (this.spr_u201D_.getCount() == 2
         && spragp.size() == 2
         && (Float)spragp.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(0) == 0.0F
         && (Float)spragp.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(1) == 1.0F) {
         sprodr sprodrx = (sprodr)spragp.spr_u253C__u250D_/* $VF was: spr┼┍ */(0);
         sprodr sprodrxx;
         if (!(sprodrxx = (sprodr)spragp.spr_u253C__u250D_/* $VF was: spr┼┍ */(1)).spr_u2121__u253B_/* $VF was: spr℡┻ */(sprodrx)) {
            float f10 = spr_u250E__u2539_/* $VF was: spr┎┹ */(sprodrx.spr_u2020_);
            float f11 = spr_u250E__u2539_/* $VF was: spr┎┹ */(sprodrx.spr_u203C_);
            float f12 = spr_u250E__u2539_/* $VF was: spr┎┹ */(sprodrx.spr_u2026_);
            float f13 = spr_u250E__u2539_/* $VF was: spr┎┹ */(sprodrx.spr_u2031_);
            float f14 = spr_u250E__u2539_/* $VF was: spr┎┹ */(sprodrxx.spr_u2020_);
            float f15 = spr_u250E__u2539_/* $VF was: spr┎┹ */(sprodrxx.spr_u203C_);
            float f16 = spr_u250E__u2539_/* $VF was: spr┎┹ */(sprodrxx.spr_u2026_);
            float f17 = spr_u250E__u2539_/* $VF was: spr┎┹ */(sprodrxx.spr_u2031_);
            spragp.spr_u233E__u2507_/* $VF was: spr⌾┇ */(2 + spr_u2018_.length * 2);

            int k;
            for (int l = k = 0; l < spr_u2018_.length; l = k) {
               spragp.spr_u2545__u00AC_/* $VF was: spr╅¬ */(
                  spr_u2020_[k],
                  new sprodr(
                     spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(f10 + (f14 - f10) * spr_u2018_[k]),
                     spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(f11 + (f15 - f11) * spr_u2018_[k]),
                     spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(f12 + (f16 - f12) * spr_u2018_[k]),
                     spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(f13 + (f17 - f13) * spr_u2018_[k])
                  )
               );
               Float f18 = 1.0F - spr_u2020_[k];
               float f19 = spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(f10 + (f14 - f10) * (1.0F - spr_u2018_[k]));
               float f20 = spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(f11 + (f15 - f11) * (1.0F - spr_u2018_[k]));
               float f21 = spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(f12 + (f16 - f12) * (1.0F - spr_u2018_[k]));
               float f22 = f13 + (f17 - f13) * (1.0F - spr_u2018_[k]);
               k++;
               spragp.spr_u2545__u00AC_/* $VF was: spr╅¬ */(f18, new sprodr(f19, f20, f21, spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(f22)));
            }
         }
      } else if (this.spr_u201D_.getCount() == 3
         && spragp.size() == 3
         && ((sprodr)spragp.spr_u253C__u250D_/* $VF was: spr┼┍ */(0)).spr_u2121__u253B_/* $VF was: spr℡┻ */((sprodr)spragp.spr_u253C__u250D_/* $VF was: spr┼┍ */(2))
         && (Float)spragp.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(0) == 0.0F
         && (Float)spragp.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(2) == 1.0F) {
         sprodr sprodrx = (sprodr)spragp.spr_u253C__u250D_/* $VF was: spr┼┍ */(0);
         sprodr sprodrx__local604_17;
         if (!(sprodrx__local604_17 = (sprodr)spragp.spr_u253C__u250D_/* $VF was: spr┼┍ */(1)).spr_u2121__u253B_/* $VF was: spr℡┻ */(sprodrx__local604_17)) {
            float a = spr_u250E__u2539_/* $VF was: spr┎┹ */(sprodrx__local604_17.spr_u2020_);
            float ax = spr_u250E__u2539_/* $VF was: spr┎┹ */(sprodrx__local604_17.spr_u203C_);
            float axx = spr_u250E__u2539_/* $VF was: spr┎┹ */(sprodrx__local604_17.spr_u2026_);
            float f4 = spr_u250E__u2539_/* $VF was: spr┎┹ */(sprodrx__local604_17.spr_u2031_);
            float axxx = spr_u250E__u2539_/* $VF was: spr┎┹ */(sprodrx__local604_17.spr_u2020_);
            float axxxx = spr_u250E__u2539_/* $VF was: spr┎┹ */(sprodrx__local604_17.spr_u203C_);
            float axxxxx = spr_u250E__u2539_/* $VF was: spr┎┹ */(sprodrx__local604_17.spr_u2026_);
            float axxxxxx = spr_u250E__u2539_/* $VF was: spr┎┹ */(sprodrx__local604_17.spr_u2031_);
            spragp.spr_u233E__u2507_/* $VF was: spr⌾┇ */(2 + spr_u2018_.length * 2);
            float f9 = (Float)spragp.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(1);

            int axxxxxxx;
            for (int k1 = axxxxxxx = 0; k1 < spr_u2018_.length; k1 = axxxxxxx) {
               spragp.spr_u2545__u00AC_/* $VF was: spr╅¬ */(
                  f9 * spr_u2020_[axxxxxxx],
                  new sprodr(
                     spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(a + (axxx - a) * spr_u2018_[axxxxxxx]),
                     spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(ax + (axxxx - ax) * spr_u2018_[axxxxxxx]),
                     spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(axx + (axxxxx - axx) * spr_u2018_[axxxxxxx]),
                     spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(f4 + (axxxxxx - f4) * spr_u2018_[axxxxxxx])
                  )
               );
               spragp.spr_u2545__u00AC_/* $VF was: spr╅¬ */(
                  f9 * (1.0F - spr_u2020_[axxxxxxx]),
                  new sprodr(
                     spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(a + (axxx - a) * (1.0F - spr_u2018_[axxxxxxx])),
                     spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(ax + (axxxx - ax) * (1.0F - spr_u2018_[axxxxxxx])),
                     spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(axx + (axxxxx - axx) * (1.0F - spr_u2018_[axxxxxxx])),
                     spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(f4 + (axxxxxx - f4) * (1.0F - spr_u2018_[axxxxxxx]))
                  )
               );
               spragp.spr_u2545__u00AC_/* $VF was: spr╅¬ */(
                  1.0F - (1.0F - f9) * spr_u2020_[axxxxxxx],
                  new sprodr(
                     spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(a + (axxx - a) * spr_u2018_[axxxxxxx]),
                     spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(ax + (axxxx - ax) * spr_u2018_[axxxxxxx]),
                     spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(axx + (axxxxx - axx) * spr_u2018_[axxxxxxx]),
                     spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(f4 + (axxxxxx - f4) * spr_u2018_[axxxxxxx])
                  )
               );
               Float f23 = f9 + (1.0F - f9) * spr_u2020_[axxxxxxx];
               float f24 = spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(a + (axxx - a) * (1.0F - spr_u2018_[axxxxxxx]));
               float f25 = spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(ax + (axxxx - ax) * (1.0F - spr_u2018_[axxxxxxx]));
               float f26 = spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(axx + (axxxxx - axx) * (1.0F - spr_u2018_[axxxxxxx]));
               float f27 = f4 + (axxxxxx - f4) * (1.0F - spr_u2018_[axxxxxxx]);
               axxxxxxx++;
               spragp.spr_u2545__u00AC_/* $VF was: spr╅¬ */(f23, new sprodr(f24, f25, f26, spr_u322B__u20E1__u2539_/* $VF was: spr㈫⃡┹ */(f27)));
            }
         }
      }

      int j;
      for (int i1 = j = 0; i1 < spragp.size(); i1 = j) {
         int j1 = j;
         Object object = spragp.spr_u253C__u250D_/* $VF was: spr┼┍ */(j);
         j++;
         spragp.spr_u2557__u251F_/* $VF was: spr╗┟ */(j1, ((sprodr)object).spr_u224C__u00B6_/* $VF was: spr≌¶ */());
      }

      return spragp;
   }

   @Override
   public int hashCode() {
      return 33796;
   }

   static {
      float[] afloat6 = new float[5];
      boolean flag = true;
      afloat6[0] = 0.05F;
      afloat6[1] = 0.1F;
      afloat6[2] = 0.2F;
      afloat6[3] = 0.3F;
      afloat6[4] = 0.4F;
      spr_u2020_ = afloat6;
      afloat6 = new float[5];
      flag = true;
      afloat6[0] = 0.014F;
      afloat6[1] = 0.033F;
      afloat6[2] = 0.096F;
      afloat6[3] = 0.2F;
      afloat6[4] = 0.333F;
      spr_u2018_ = afloat6;
      String[] astring = new String[2];
      flag = true;
      astring[0] = "lin";
      astring[1] = "path";
      spr_u2026_ = astring;
      float[][] afloat = new float[5][];
      flag = true;
      float[] afloat1 = new float[6];
      boolean flag1 = true;
      afloat1[0] = 0.0F;
      afloat1[1] = 0.0F;
      afloat1[2] = -1.0F;
      afloat1[3] = -1.0F;
      afloat1[4] = 2.0F;
      afloat1[5] = 2.0F;
      afloat[0] = afloat1;
      float[] afloat2 = new float[6];
      flag1 = true;
      afloat2[0] = 1.0F;
      afloat2[1] = 0.0F;
      afloat2[2] = 0.0F;
      afloat2[3] = -1.0F;
      afloat2[4] = 2.0F;
      afloat2[5] = 2.0F;
      afloat[1] = afloat2;
      float[] afloat3 = new float[6];
      flag1 = true;
      afloat3[0] = 0.0F;
      afloat3[1] = 1.0F;
      afloat3[2] = -1.0F;
      afloat3[3] = 0.0F;
      afloat3[4] = 2.0F;
      afloat3[5] = 2.0F;
      afloat[2] = afloat3;
      float[] afloat4 = new float[6];
      flag1 = true;
      afloat4[0] = 1.0F;
      afloat4[1] = 1.0F;
      afloat4[2] = 0.0F;
      afloat4[3] = 0.0F;
      afloat4[4] = 2.0F;
      afloat4[5] = 2.0F;
      afloat[3] = afloat4;
      float[] afloat5 = new float[6];
      flag1 = true;
      afloat5[0] = 0.5F;
      afloat5[1] = 0.5F;
      afloat5[2] = 0.0F;
      afloat5[3] = 0.0F;
      afloat5[4] = 1.0F;
      afloat5[5] = 1.0F;
      afloat[4] = afloat5;
      spr_u203C_ = afloat;
      String[] astring1 = new String[7];
      flag1 = true;
      astring1[0] = "none";
      astring1[1] = "x";
      astring1[2] = "y";
      astring1[3] = "xy";
      astring1[4] = "rect";
      astring1[5] = "circle";
      astring1[6] = "shape";
      spr_u2046_ = new sprusca(astring1);
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_ = TileFlipMode.UN_DEFINED;
      this.spr_u2022_ = GradientStyle.NONE;
      this.getLinearGradientFill().setAngle(Float.NaN);
      this.getLinearGradientFill().isScaled(TriState.NULL);
      this.spr_u2021_ = GradientShapeType.NONE;
      this.spr_u201D_.removeAll();
   }

   public void setTileRectangle(RelativeRectangle relativerectangle) {
      this.spr_u00A9_ = relativerectangle;
   }

   public GradientShapeType getGradientShape() {
      return this.spr_u2021_;
   }

   public void spr_u253B__u253A_/* $VF was: spr┻┺ */(sproar sproar) throws Exception {
      this.spr_u2031_ = sproar.spr_u322D__u20DF__u2539_/* $VF was: spr㈭⃟┹ */();
      this.getLinearGradientFill().setAngle(sproar.spr_u2544__u2539_/* $VF was: spr╄┹ */().getAngle());
      this.getLinearGradientFill().isScaled(sproar.spr_u2544__u2539_/* $VF was: spr╄┹ */().isScaled());
      this.spr_u2021_ = sproar.spr_u2339__u253A_/* $VF was: spr⌹┺ */();
      this.spr_u201D_.removeAll();
      Iterator a;
      Iterator iterator1 = a = sproar.spr_u2543__u00A7_/* $VF was: spr╃§ */().iterator();

      while (iterator1.hasNext()) {
         GradientStopData ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(((sprnyja)a.next()).getValue(), GradientStopData.class);
         iterator1 = a;
         this.spr_u201D_.append(ax.getPosition(), ax.getColor());
      }
   }

   public void setTileFlip(TileFlipMode tileflipmode) {
      this.spr_u2031_ = tileflipmode;
   }

   public void spr_u2500__u253A_/* $VF was: spr─┺ */(GradientFillFormat gradientfillformat1) throws Exception {
      this.spr_u2031_ = gradientfillformat1.spr_u2031_;
      this.spr_u2022_ = gradientfillformat1.spr_u2022_;
      this.getLinearGradientFill().setAngle(gradientfillformat1.getLinearGradientFill().getAngle());
      this.getLinearGradientFill().isScaled(gradientfillformat1.getLinearGradientFill().isScaled());
      this.spr_u2021_ = gradientfillformat1.spr_u2021_;
      this.spr_u2122_.spr_u2526__u2153_/* $VF was: spr┦⅓ */(gradientfillformat1.spr_u2122_);
      this.spr_u00A9_.spr_u2526__u2153_/* $VF was: spr┦⅓ */(gradientfillformat1.spr_u00A9_);
      this.spr_u201D_.removeAll();
      Iterator a;
      Iterator iterator1 = a = gradientfillformat1.spr_u201D_.iterator();

      while (iterator1.hasNext()) {
         GradientStop ax = (GradientStop)a.next();
         iterator1 = a;
         this.spr_u201D_.spr_u2508__u3020_/* $VF was: spr┈〠 */(ax.getPosition(), new ColorFormat(this, ax.getColor()));
      }
   }

   public LinearGradientFill getLinearGradientFill() {
      return this.spr_u00B6_;
   }

   public GradientStyle getGradientStyle() {
      return this.spr_u2022_;
   }

   public RelativeRectangle getTileRectangle() {
      return this.spr_u00A9_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2503__u253A_/* $VF was: spr┃┺ */(sprnqz sprnqz) throws Exception {
      sprnqz sprnqzx;
      switch (sprzdr.spr_u2031_[sprnqz.spr_u2156__u00AE_/* $VF was: spr⅖® */().ordinal()]) {
         case 1:

            this.setGradientShape(GradientShapeType.RADIAL);
            sprnqzx = sprnqz;
            break;
         case 2:
            this.setGradientShape(GradientShapeType.RECTANGLE);
            sprnqzx = sprnqz;
            break;
         case 3:
            this.setGradientShape(GradientShapeType.LINEAR);
            sprnqzx = sprnqz;
            break;
         case 4:
            this.setGradientShape(GradientShapeType.LINEAR);
            sprnqzx = sprnqz;
            break;
         case 5:
            this.setGradientShape(GradientShapeType.PATH);
            sprnqzx = sprnqz;
            break;
         case 6:
            this.setGradientShape(GradientShapeType.RADIAL);
            sprnqzx = sprnqz;
            break;
         default:
            this.setGradientShape(GradientShapeType.NONE);
            sprnqzx = sprnqz;
      }

      GradientFillFormat gradientfillformat1;
      if (sprnqzx.spr_u2156__u00AE_/* $VF was: spr⅖® */() == sprhkz.spr_u2020_) {
         float a = sprnqz.spr_u252D__u00B6_/* $VF was: spr┭¶ */() / 100.0F;
         this.spr_u201D_.spr_u2501__u3027_/* $VF was: spr━〧 */(a / 2.0F, sprnqz.spr_u2556__u2527_/* $VF was: spr╖┧ */());
         this.spr_u201D_.spr_u2501__u3027_/* $VF was: spr━〧 */(0.5F, sprnqz.spr_u2545__u2520_/* $VF was: spr╅┠ */());
         gradientfillformat1 = this;
         this.spr_u201D_.spr_u2501__u3027_/* $VF was: spr━〧 */(1.0F - a / 2.0F, sprnqz.spr_u2556__u2527_/* $VF was: spr╖┧ */());
      } else {
         float f1 = 1.0F - sprnqz.spr_u252D__u00B6_/* $VF was: spr┭¶ */() / 100.0F;
         this.spr_u201D_.spr_u2501__u3027_/* $VF was: spr━〧 */(f1, sprnqz.spr_u2545__u2520_/* $VF was: spr╅┠ */());
         gradientfillformat1 = this;
         this.spr_u201D_.spr_u2501__u3027_/* $VF was: spr━〧 */(0.0F, sprnqz.spr_u2556__u2527_/* $VF was: spr╖┧ */());
      }

      gradientfillformat1.getLinearGradientFill().setAngle(Math.abs(360.0F - sprnqz.spr_u2447__u00B6_/* $VF was: spr⑇¶ */()));
      int j = sprnqz.spr_u25CF__u2594_/* $VF was: spr●▔ */();
      int i = sprnqz.spr_u25D0__u2594_/* $VF was: spr◐▔ */();
      if (j >= 40 && i <= 60) {
         this.setGradientStyle(GradientStyle.FROM_CENTER);
      }

      if (j < 40 && i < 50) {
         this.setGradientStyle(GradientStyle.FROM_CORNER_1);
      }

      if (j < 40 && i > 50) {
         this.setGradientStyle(GradientStyle.FROM_CORNER_3);
      }

      if (j > 60 && i <= 50) {
         this.setGradientStyle(GradientStyle.FROM_CORNER_2);
      }

      if (j > 60 && i >= 50) {
         this.setGradientStyle(GradientStyle.FROM_CORNER_4);
      }
   }

   @Override
   public ActiveSlide getSlide() throws Exception {
      return this.spr_u201C_ != null ? this.spr_u201C_.getSlide() : null;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean equals(Object object) {
      GradientFillFormat a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, GradientFillFormat.class)) == null) {
         return super.equals(object);
      }

      if (this.spr_u2022_ != a.spr_u2022_) {
         return false;
      }

      if (this.spr_u2021_ != a.spr_u2021_) {
         return false;
      }

      switch (sprzdr.spr_u203C_[this.spr_u2021_.ordinal()]) {
         case 1:
         default:
            return true;
         case 2:

            if (this.getLinearGradientFill().getAngle() != a.getLinearGradientFill().getAngle()
               || this.getLinearGradientFill().isScaled() != a.getLinearGradientFill().isScaled()) {
               return false;
            } else if (this.spr_u2031_ == a.spr_u2031_ && this.spr_u201D_.getCount() == this.spr_u201D_.getCount()) {
               int ax;
               for (int j = ax = 0; j < this.spr_u201D_.getCount(); j = ++ax) {
                  if (this.spr_u201D_.get(ax).getPosition() != a.spr_u201D_.get(ax).getPosition() || this.spr_u201D_.get(ax).getColor() != a.spr_u201D_.get(ax).getColor()) {
                     return false;
                  }
               }

               return true;
            } else {
               return false;
            }
         case 3:
         case 4:
            return this.spr_u2022_ == a.spr_u2022_;
      }
   }

   public void setGradientStyle(GradientStyle gradientstyle) {
      this.spr_u2022_ = gradientstyle;
   }

   @Override
   public Presentation getPresentation() throws Exception {
      return this.spr_u201C_ != null ? this.spr_u201C_.getPresentation() : null;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2550__u2539_/* $VF was: spr═┹ */(sprmoz sprmoz, ActiveSlide activeslide, sprcjz sprcjz) throws Exception {
      int i = this.getGradientStops().getCount() <= 2
            && this.getGradientStops().get(0).getPosition() == 0.0F
            && this.getGradientStops().get(this.getGradientStops().getCount() - 1).getPosition() == 1.0F
         ? 0
         : 1;
      if (i != 0) {
         sprmoz.spr_u250C__u2594_/* $VF was: spr┌▔ */(sprsqz.spr_u2019_);
         if (this.getGradientShape() == GradientShapeType.LINEAR) {
            sprvkja sprvkjax;
            sprvkja sprvkjax__local966_21 = sprvkjax = new sprvkja(256, this.getLinearGradientFill().getAngle() % 180.0F == 0.0F ? 1 : 256);
            sprvkjax__local966_21.spr_u215F__u2517_/* $VF was: spr⅟┗ */(96.0F, 96.0F);
            sprfrja sprfrja = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(sprvkjax__local966_21);
            sprfcba sprfcbax = new sprfcba(
               new GraphicFrame(0.0F, 0.0F, sprvkjax__local966_21.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprvkjax__local966_21.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), false, false, 0.0F),
               new sprqgp(),
               null,
               activeslide,
               null
            );
            sprefa[] asprefa = new sprefa[1];
            boolean flag = true;
            asprefa[0] = this;
            sprybba sprybba = new sprybba(sprfcbax, asprefa);
            sprybba.spr_u2518__u322D__u20DF_/* $VF was: spr┘㈭⃟ */(0.0F);
            spricja spricja = sprybba.spr_u2122__u322D__u20DF_/* $VF was: spr™㈭⃟ */();
            sprfrja.spr_u2513__u2122_/* $VF was: spr┓™ */(spricja, 0, 0, sprvkjax__local966_21.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprvkjax__local966_21.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
            spricja.dispose();
            sprfrja.dispose();
            sprmoz.spr_u2592__u2593_/* $VF was: spr▒▓ */(sprqjz.spr_u2018_);
            String s2 = new StringBuilder().insert(0, sprywea.spr_u2156__u201C_/* $VF was: spr⅖“ */(" &\u000e")).append(sprcjz.spr_u203B_++).toString();
            sprmoz.spr_u250D__u2594_/* $VF was: spr┍▔ */(s2);
            sprcjz.spr_u203C_
               .spr_u2504__u2592_/* $VF was: spr┄▒ */(
                  s2,
                  sprcjz.spr_u2533__u2594_/* $VF was: spr┳▔ */(
                     spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                        activeslide.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u251C__u2155_/* $VF was: spr├⅕ */().spr_u258B__u3004_/* $VF was: spr▋〄 */(sprvkjax__local966_21), sprrar.class
                     )
                  )
               );
         } else {
            sprvkja sprvkjaxxx;
            sprvkja sprvkjax = sprvkjaxxx = new sprvkja(256, 256);
            sprvkjax.spr_u215F__u2517_/* $VF was: spr⅟┗ */(96.0F, 96.0F);
            sprfrja sprfrja = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(sprvkjax);
            sprfcba sprfcba = new sprfcba(new GraphicFrame(0.0F, 0.0F, 256.0F, 256.0F, false, false, 0.0F), new sprqgp(), null, activeslide, null);
            sprefa[] asprefa1 = new sprefa[1];
            boolean flag1 = true;
            asprefa1[0] = this;
            spricja spricja = new sprybba(sprfcba, asprefa1).spr_u2122__u322D__u20DF_/* $VF was: spr™㈭⃟ */();
            sprfrja.spr_u2513__u2122_/* $VF was: spr┓™ */(spricja, 0, 0, sprvkjaxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprvkjaxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
            spricja.dispose();
            sprfrja.dispose();
            sprmoz.spr_u2592__u2593_/* $VF was: spr▒▓ */(sprqjz.spr_u2018_);
            String a = new StringBuilder().insert(0, sprkgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("%{\u000b")).append(sprcjz.spr_u203B_++).toString();
            sprmoz.spr_u250D__u2594_/* $VF was: spr┍▔ */(a);
            sprcjz.spr_u203C_
               .spr_u2504__u2592_/* $VF was: spr┄▒ */(
                  a,
                  sprcjz.spr_u2533__u2594_/* $VF was: spr┳▔ */(
                     spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                        activeslide.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u251C__u2155_/* $VF was: spr├⅕ */().spr_u258B__u3004_/* $VF was: spr▋〄 */(sprvkjaxxx), sprrar.class
                     )
                  )
               );
         }
      } else {
         sprmoz.spr_u250C__u2594_/* $VF was: spr┌▔ */(sprsqz.spr_u2031_);
         String a = new StringBuilder().insert(0, sprywea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\u001b*\r\"\f%\u001d")).append(sprcjz.spr_u203B_++).toString();
         sprmoz.spr_u2534__u2593_/* $VF was: spr┴▓ */(a);
         sprnqz ax;
         (ax = sprcjz.spr_u203C_.spr_u2534__u2593_/* $VF was: spr┴▓ */(a)).spr_u2544__u2592_/* $VF was: spr╄▒ */(a);
         GradientFillFormat gradientfillformat1;
         switch (sprzdr.spr_u203C_[this.getGradientShape().ordinal()]) {
            case 2:

               ax.spr_u2579__u2593_/* $VF was: spr╹▓ */(sprhkz.spr_u203C_);
               gradientfillformat1 = this;
               break;
            case 3:
               ax.spr_u2579__u2593_/* $VF was: spr╹▓ */(sprhkz.spr_u201D_);
               gradientfillformat1 = this;
               break;
            case 4:
               ax.spr_u2579__u2593_/* $VF was: spr╹▓ */(sprhkz.spr_u201C_);
               gradientfillformat1 = this;
               break;
            case 5:
               ax.spr_u2579__u2593_/* $VF was: spr╹▓ */(sprhkz.spr_u2026_);
               gradientfillformat1 = this;
               break;
            default:
               gradientfillformat1 = this;
         }

         if (gradientfillformat1.spr_u201D_.getCount() > 2) {
            ax.spr_u2579__u2593_/* $VF was: spr╹▓ */(sprhkz.spr_u2020_);
            ax.spr_u322F__u20E0__u2594_/* $VF was: spr㈯⃠▔ */(this.spr_u201D_.get(1).getColor().spr_u2121__u2539_/* $VF was: spr℡┹ */());
            ax.spr_uFE34__u2594_/* $VF was: spr︴▔ */(this.spr_u201D_.get(0).getColor().spr_u2121__u2539_/* $VF was: spr℡┹ */());
            ax.spr_u2522__u2594_/* $VF was: spr┢▔ */(50);
         } else {
            ax.spr_u322F__u20E0__u2594_/* $VF was: spr㈯⃠▔ */(this.spr_u201D_.get(0).getColor().spr_u2121__u2539_/* $VF was: spr℡┹ */());
            ax.spr_uFE34__u2594_/* $VF was: spr︴▔ */(this.spr_u201D_.get(1).getColor().spr_u2121__u2539_/* $VF was: spr℡┹ */());
            ax.spr_u2522__u2594_/* $VF was: spr┢▔ */((int)(100.0F - this.spr_u201D_.get(0).getPosition() * 100.0F));
         }

         switch (sprzdr.spr_u2026_[this.getGradientStyle().ordinal()]) {
            case 1:

               ax.spr_u258F__u2594_/* $VF was: spr▏▔ */(50);
               ax.spr_u2538__u2594_/* $VF was: spr┸▔ */(50);
               gradientfillformat1 = this;
               break;
            case 2:
               ax.spr_u258F__u2594_/* $VF was: spr▏▔ */(20);
               ax.spr_u2538__u2594_/* $VF was: spr┸▔ */(20);
               gradientfillformat1 = this;
               break;
            case 3:
               ax.spr_u258F__u2594_/* $VF was: spr▏▔ */(80);
               ax.spr_u2538__u2594_/* $VF was: spr┸▔ */(20);
               gradientfillformat1 = this;
               break;
            case 4:
               ax.spr_u258F__u2594_/* $VF was: spr▏▔ */(20);
               ax.spr_u2538__u2594_/* $VF was: spr┸▔ */(80);
               gradientfillformat1 = this;
               break;
            case 5:
               ax.spr_u258F__u2594_/* $VF was: spr▏▔ */(80);
               ax.spr_u2538__u2594_/* $VF was: spr┸▔ */(80);
               gradientfillformat1 = this;
               break;
            default:
               ax.spr_u258F__u2594_/* $VF was: spr▏▔ */(50);
               ax.spr_u2538__u2594_/* $VF was: spr┸▔ */(50);
               gradientfillformat1 = this;
         }

         if (gradientfillformat1.getLinearGradientFill().getAngle() > 0.0F) {
            ax.spr_u2590__u2594_/* $VF was: spr▐▔ */((int)this.getLinearGradientFill().getAngle() + 360);
         }
      }
   }

   public TileFlipMode getTileFlip() {
      return this.spr_u2031_;
   }

   private static float spr_u322B__u20E1__u2539_(float component) {
      return (float)Math.pow((double)component, (double)0.45454544F);
   }

   private static float spr_u250E__u2539_(float component) {
      return (float)Math.pow((double)component, (double)2.2F);
   }
}
