package com.spire.presentation;

import com.spire.presentation.packages.sprdrja;
import com.spire.presentation.packages.sprfrja;
import com.spire.presentation.packages.sprfvja;
import com.spire.presentation.packages.sprgmja;
import com.spire.presentation.packages.spricja;
import com.spire.presentation.packages.sprpeja;
import com.spire.presentation.packages.sprpgja;

import com.spire.presentation.drawing.ExtensionList;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.GraphicFrame;
import com.spire.presentation.drawing.PictureFillFormat;
import com.spire.presentation.drawing.PictureFillType;
import com.spire.presentation.drawing.SchemeColor;
import com.spire.presentation.packages.spraeca;
import com.spire.presentation.packages.spraqaa;
import com.spire.presentation.packages.sprauaa;
import com.spire.presentation.packages.sprbyaa;
import com.spire.presentation.packages.sprcfca;
import com.spire.presentation.packages.sprdpz;
import com.spire.presentation.packages.sprdtz;
import com.spire.presentation.packages.sprecz;
import com.spire.presentation.packages.sprepr;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfkha;
import com.spire.presentation.packages.sprfwy;
import com.spire.presentation.packages.sprfxaa;
import com.spire.presentation.packages.sprgeja;
import com.spire.presentation.packages.sprgoca;
import com.spire.presentation.packages.sprgsaa;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprhtc;
import com.spire.presentation.packages.sprksaa;
import com.spire.presentation.packages.sprkyy;
import com.spire.presentation.packages.sprlfja;
import com.spire.presentation.packages.sprmgba;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprmy;
import com.spire.presentation.packages.sprneca;
import com.spire.presentation.packages.sprnpz;
import com.spire.presentation.packages.sprnxy;
import com.spire.presentation.packages.spronca;
import com.spire.presentation.packages.sprotaa;
import com.spire.presentation.packages.sprowy;
import com.spire.presentation.packages.sprpvaa;
import com.spire.presentation.packages.sprrar;
import com.spire.presentation.packages.sprrcz;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprtqaa;
import com.spire.presentation.packages.sprtxaa;
import com.spire.presentation.packages.sprvkja;
import com.spire.presentation.packages.sprvhca;
import com.spire.presentation.packages.sprzlp;
import java.util.Iterator;

public class SlidePicture extends ShapeNode implements IEmbedImage {
   public static boolean spr_u2156__u2031_(ShapeType shapetype) {
      return spr_u2031_switch_.spr_u2444__u00A9_(shapetype);
   }
   private PictureFillFormat spr_u201C_;
   private PictureFrameLockEx spr_u2018_ = new PictureFrameLockEx();
   private ExtensionList spr_u2020_ = new ExtensionList();
   private boolean spr_u2026_;
   private ExtensionList spr_u201D_ = new ExtensionList();
   private static sprmy spr_u2031_switch_;

   @Override
   public PictureFillFormat getPictureFill() {
      return this.spr_u201C_;
   }

   @Override
   public void setShapeType(ShapeType shapetype) {
      if (!spr_u2031_switch_.spr_u2444__u00A9_/* $VF was: spr⑄© */(shapetype)) {
         try {
            throw new DocumentEditException(
               new StringBuilder().insert(0, sprhtc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t{#z2g%v453}!e%54l0pz5")).append(shapetype).toString()
            );
         } catch (DocumentEditException documenteditexception1) {
            documenteditexception1.printStackTrace();
         }
      }

      try {
         super.setShapeType(shapetype);
      } catch (DocumentEditException documenteditexception) {
         documenteditexception.printStackTrace();
      }
   }

   public SlidePicture(ShapeCollection shapecollection, sprksaa sprksaa, sprgoca sprgoca) throws DocumentEditException {
      super(shapecollection, sprksaa, sprgoca);
      this.spr_u2026_ = true;
      this.spr_u2031_ = new sprepr();
      this.spr_u2031_.spr_u2590__u253E_/* $VF was: spr▐┾ */(ShapeType.RECTANGLE);
      this.spr_u201C_ = new PictureFillFormat(this);
      this.spr_u201C_.setFillType(PictureFillType.STRETCH);

      SlidePicture slidepicture1;
      label172: {
         try {
            this.spr_u233B_.spr_u215D__u2539_/* $VF was: spr⅝┹ */(sprksaa, sprgoca);
         } catch (sprpvaa sprpvaa) {
            slidepicture1 = this;
            sprpvaa.printStackTrace();
            break label172;
         }

         slidepicture1 = this;
      }

      GraphicFrame graphicframe = slidepicture1.getFrame();
      this.spr_u232B_
         .spr_u2592__u3028_/* $VF was: spr▒〨 */(
            sprksaa, sprgoca, false, spronca.spr_u2102__u2154_/* $VF was: sprℂ⅔ */(this.spr_u2031_.spr_u2584__u253D_/* $VF was: spr▄┽ */()), graphicframe.isFlipX() ^ graphicframe.isFlipY()
         );
      ((com.spire.presentation.Shape)this).spr_u203C_.spr_u2555__u2539_/* $VF was: spr╕┹ */(sprksaa);
      int a;
      if ((a = sprksaa.spr_u2046__u258B_/* $VF was: spr⁆▋ */()) == 0) {
         this.spr_u201C_.getPicture().spr_u2018_ = "";
         sprtqaa ax;
         char[] axx;
         if (sprksaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */() != null
            && (
                  ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                     sprksaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(261), sprtqaa.class
                  )
               )
               != null
            && (axx = new sprfkha().spr_u2449__u215C_/* $VF was: spr⑉⅜ */(ax.spr_u2540_/* $VF was: spr╀ */())) != null
            && axx.length > 0) {
            if (axx[axx.length - 1] == 0) {
               this.spr_u201C_.getPicture().spr_u2018_ = new String(axx, 0, axx.length - 1);
            } else {
               this.spr_u201C_.getPicture().spr_u2018_ = new String(axx);
            }
         }
      } else {
         this.spr_u201C_.getPicture().setEmbedImage((sprrar)sprgoca.spr_u00B6_.spr_u2122_.spr_u2447__u00A9_/* $VF was: spr⑇© */(a));
      }

      label167: {
         if (sprksaa.spr_u25CF__u258A_/* $VF was: spr●▊ */() != null && sprgoca.spr_u00B6_ != null) {
            Iterator iterator = sprksaa.spr_u25CF__u258A_/* $VF was: spr●▊ */().spr_u251F__u2556_/* $VF was: spr┟╖ */().iterator();

            while (iterator.hasNext()) {
               Object ax;
               sprrcz axx;
               sprfwy sprfwy;
               if ((ax = iterator.next()) instanceof sprfwy
                  && (axx = (sprfwy = (sprfwy)ax).spr_u2584__u2587_/* $VF was: spr▄▇ */()) != null
                  && axx.spr_u2528__u258F_/* $VF was: spr┨▏ */() > 0L) {
                                    this.setClick(ClickHyperlink.spr_u2547__u2157_/* $VF was: spr╇⅗ */(axx, sprgoca.spr_u00B6_));
                  break label167;
               }
            }
         }

               }

      if (sprksaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */() != null) {
         sprotaa ax;
         sprksaa sprksaax;
         if ((
               ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                  sprksaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(256), sprotaa.class
               )
            )
            != null) {
            this.spr_u201C_.spr_u2529__u2539_/* $VF was: spr┩┹ */((float)sprtxaa.spr_uFE3C__u25A4_/* $VF was: spr︼▤ */(ax.spr_u2540_/* $VF was: spr╀ */()) * 100.0F);
            sprksaax = sprksaa;
         } else {
            this.spr_u201C_.spr_u2529__u2539_/* $VF was: spr┩┹ */(0.0F);
            sprksaax = sprksaa;
         }

         sprksaa sprksaaxx;
         if ((
               ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                  sprksaax.spr_u215E__u25A4_/* $VF was: spr⅞▤ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(257), sprotaa.class
               )
            )
            != null) {
            this.spr_u201C_.spr_u2534__u2539_/* $VF was: spr┴┹ */((float)sprtxaa.spr_uFE3C__u25A4_/* $VF was: spr︼▤ */(ax.spr_u2540_/* $VF was: spr╀ */()) * 100.0F);
            sprksaaxx = sprksaa;
         } else {
            this.spr_u201C_.spr_u2534__u2539_/* $VF was: spr┴┹ */(0.0F);
            sprksaaxx = sprksaa;
         }

         sprksaa sprksaaxxx;
         if ((
               ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                  sprksaaxx.spr_u215E__u25A4_/* $VF was: spr⅞▤ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(258), sprotaa.class
               )
            )
            != null) {
            this.spr_u201C_.spr_u3028__u2539_/* $VF was: spr〨┹ */((float)sprtxaa.spr_uFE3C__u25A4_/* $VF was: spr︼▤ */(ax.spr_u2540_/* $VF was: spr╀ */()) * 100.0F);
            sprksaaxxx = sprksaa;
         } else {
            this.spr_u201C_.spr_u3028__u2539_/* $VF was: spr〨┹ */(0.0F);
            sprksaaxxx = sprksaa;
         }

         sprksaa sprksaaxxxx;
         if ((
               ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                  sprksaaxxx.spr_u215E__u25A4_/* $VF was: spr⅞▤ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(259), sprotaa.class
               )
            )
            != null) {
            this.spr_u201C_.spr_u252C__u2539_/* $VF was: spr┬┹ */((float)sprtxaa.spr_uFE3C__u25A4_/* $VF was: spr︼▤ */(ax.spr_u2540_/* $VF was: spr╀ */()) * 100.0F);
            sprksaaxxxx = sprksaa;
         } else {
            this.spr_u201C_.spr_u252C__u2539_/* $VF was: spr┬┹ */(0.0F);
            sprksaaxxxx = sprksaa;
         }

         if ((
               ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                  sprksaaxxxx.spr_u215E__u25A4_/* $VF was: spr⅞▤ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(263), sprotaa.class
               )
            )
            != null) {
            sprmqja sprmqja = spraqaa.spr_u252D__u25A5_/* $VF was: spr┭▥ */(ax.spr_u2540_/* $VF was: spr╀ */());
            sprmqja sprmqjax = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(0, sprmqja);
            this.spr_u201C_.getPicture().spr_u2031__u2156_/* $VF was: spr‱⅖ */().add(new sprfxaa(sprmqja, sprmqjax, true));
         }
      }

      byte[] abyte;
      if (sprksaa.spr_u25CF__u258A_/* $VF was: spr●▊ */() != null
         && sprksaa.spr_u25CF__u258A_/* $VF was: spr●▊ */().spr_u215D__u2589_/* $VF was: spr⅝▉ */() != null
         && (abyte = sprksaa.spr_u25CF__u258A_/* $VF was: spr●▊ */().spr_u215D__u2589_/* $VF was: spr⅝▉ */().spr_u250D__u2587_/* $VF was: spr┍▇ */()) != null
         && abyte.length >= 12) {
         int k1 = sprtxaa.spr_u2536__u25A4_/* $VF was: spr┶▤ */(abyte, 2);
         int l1 = sprtxaa.spr_u2536__u25A4_/* $VF was: spr┶▤ */(abyte, 4);
         if (k1 <= 64 && l1 <= 64 && (k1 + l1) * 44 + 12 == abyte.length) {
            int j = 12;
            int k = k1;

            int ax;
            for (int j2 = ax = 0; j2 < 2; j2 = ax) {
               for (int k2 = k; k2 > 0; k2 = --k) {
                  int axx = sprtxaa.spr_u2536__u25A4_/* $VF was: spr┶▤ */(abyte, j);
                  int l2 = axx & 1;
                  j += 2;
                  if (l2 != 0) {
                     int axxx = abyte[j + 1];
                     int axxxx = abyte[j + 3];
                     int j3 = j + 5;
                     j += 6;
                     int axxxxx = abyte[j3];
                     long axxxxxx = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, j);
                     sprmqja sprmqja = com.spire.presentation.packages.sprmqja.spr_u2031_;
                     j += 4;
                     SchemeColor schemecolor = SchemeColor.NONE;
                     byte[] abyte1;
                     if ((axxxxxx & 65535L) < 8L) {
                        schemecolor = spronca.spr_u25A5__u2156_/* $VF was: spr▥⅖ */((int)(axxxxxx & 65535L));
                        abyte1 = abyte;
                     } else {
                        sprmqja = sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(axxx, axxxx, axxxxx);
                        abyte1 = abyte;
                     }

                     axxx = abyte1[j + 1];
                     axxxx = abyte[j + 3];
                     int i3 = j + 5;
                     j += 6;
                     axxxxx = abyte[i3];
                     j += 4;
                     j += 22;
                     sprmqja sprmqjax = sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(axxx, axxxx, axxxxx);
                     if (schemecolor != SchemeColor.NONE) {
                        this.spr_u201C_.getPicture().spr_u2031__u2156_/* $VF was: spr‱⅖ */().add(new sprfxaa(sprmqjax, schemecolor, false));
                     } else {
                        this.spr_u201C_.getPicture().spr_u2031__u2156_/* $VF was: spr‱⅖ */().add(new sprfxaa(sprmqjax, sprmqja, false));
                     }
                  } else {
                     j += 42;
                  }
               }

               ax++;
               k = l1;
            }
         }
      }

      if (sprksaa != null && sprksaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */() != null) {
         double d0 = 0.0;
         sprotaa sprotaax;
         if ((
               sprotaax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                  sprksaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(265), sprotaa.class
               )
            )
            != null) {
            d0 = sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(sprtxaa.spr_uFE3C__u25A4_/* $VF was: spr︼▤ */(sprotaax.spr_u2540_/* $VF was: spr╀ */()) * 200.0);
         }

         double d1;
         double d2;
         label130: {
            d1 = 0.0;
            if ((
                  sprotaax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                     sprksaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(264), sprotaa.class
                  )
               )
               != null) {
               int i2;
               if ((i2 = (int)(sprotaax.spr_u2540_/* $VF was: spr╀ */() & 4294967295L)) > 65536) {
                  d2 = d1 = sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(100.0 - 3277300.0 / i2 * 2.0);
                  break label130;
               }

               if (i2 == 65536) {
                  d2 = d1 = 0.0;
                  break label130;
               }

               d1 = spraqaa.spr_u2327__u253B_/* $VF was: spr⌧┻ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(i2 * 100.0 / 65536.0 - 100.0), -100.0, 100.0);
            }

            d2 = d1;
         }

         if (d2 != 0.0 || d0 != 0.0) {
            this.spr_u201C_.getPicture().spr_u2031__u2156_/* $VF was: spr‱⅖ */().add(new sprbyaa((float)d0, (float)d1));
         }

         if ((
               sprotaax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                  sprksaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(319), sprotaa.class
               )
            )
            != null) {
            switch ((int)(sprotaax.spr_u2540_/* $VF was: spr╀ */() & 4294967295L & 6L)) {
               case 4:

                  this.spr_u201C_.getPicture().spr_u2031__u2156_/* $VF was: spr‱⅖ */().add(new sprauaa());
                  return;
               case 6:
                  this.spr_u201C_.getPicture().spr_u2031__u2156_/* $VF was: spr‱⅖ */().add(new sprauaa());
                  this.spr_u201C_.getPicture().spr_u2031__u2156_/* $VF was: spr‱⅖ */().add(new sprgsaa(50.0F));
            }
         }
      }
   }

   @Override
   public void spr_u258E__u253F_(com.spire.presentation.packages.sprdtz arg0, com.spire.presentation.packages.spraeca arg1) throws java.lang.Exception {
      boolean recoveredValue0 = ((com.spire.presentation.SlidePicture)(this)).isHidden();
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         return;
      }
      com.spire.presentation.packages.sprepr recoveredValue1 = ((com.spire.presentation.SlidePicture)(this)).spr_u257C__u2026_();
      com.spire.presentation.ShapeType recoveredValue2 = ((com.spire.presentation.packages.sprepr)(recoveredValue1)).spr_u2584__u253D_();
      com.spire.presentation.ShapeType recoveredValue3 = com.spire.presentation.ShapeType.NONE;
      if (((java.lang.Object)(recoveredValue2)) != ((java.lang.Object)(recoveredValue3))) {
         com.spire.presentation.ClickHyperlink recoveredValue4 = ((com.spire.presentation.SlidePicture)(this)).getClick();
         joinrecoveredValue5: {
   if (recoveredValue4 == null) {
            
            break joinrecoveredValue5;
         } else {
            com.spire.presentation.ClickHyperlink recoveredValue7 = ((com.spire.presentation.SlidePicture)(this)).getClick();
            ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u2516__u25A0_((com.spire.presentation.ClickHyperlink)(recoveredValue7));
            com.spire.presentation.ClickHyperlink recoveredValue8 = ((com.spire.presentation.SlidePicture)(this)).getClick();
            com.spire.presentation.ActiveSlide recoveredValue9 = ((com.spire.presentation.SlidePicture)(this)).getSlide();
            ((com.spire.presentation.ClickHyperlink)(recoveredValue8)).spr_u2013_ = recoveredValue9;
            
            break joinrecoveredValue5;
         }
         }
         com.spire.presentation.Shape[] recoveredValue11 = ((com.spire.presentation.SlidePicture)(this)).spr_u2510__u253F_();
         com.spire.presentation.Shape[] recoveredValue12 = recoveredValue11;
         com.spire.presentation.drawing.GraphicFrame recoveredValue13 = ((com.spire.presentation.SlidePicture)(this)).spr_u246B__u253F_((com.spire.presentation.Shape[])(recoveredValue11));
         com.spire.presentation.drawing.GraphicFrame recoveredValue14 = recoveredValue13;
         float recoveredValue15 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue13)).getLeft();
         float recoveredValue16 = recoveredValue15;
         float recoveredValue17 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue13)).getTop();
         float recoveredValue18 = recoveredValue17;
         float recoveredValue19 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue13)).getWidth();
         float recoveredValue20 = recoveredValue19;
         float recoveredValue21 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue13)).getHeight();
         float recoveredValue22 = recoveredValue21;
         boolean recoveredValue23 = java.lang.Float.isNaN((float)(recoveredValue16));
         if ((recoveredValue23 ? 1 : 0) != 0) {
            return;
         } else {
            boolean recoveredValue24 = java.lang.Float.isNaN((float)(recoveredValue18));
            if ((recoveredValue24 ? 1 : 0) != 0) {
               return;
            } else {
               boolean recoveredValue25 = java.lang.Float.isNaN((float)(recoveredValue20));
               if ((recoveredValue25 ? 1 : 0) != 0) {
                  return;
               } else {
                  boolean recoveredValue26 = java.lang.Float.isNaN((float)(recoveredValue22));
                  if (!((recoveredValue26 ? 1 : 0) == 0)) {
                     return;
                  }
                  com.spire.presentation.ActiveSlide recoveredValue27 = ((com.spire.presentation.SlidePicture)(this)).getSlide();
                  com.spire.presentation.packages.sprrbca recoveredValue28 = ((com.spire.presentation.ActiveSlide)(recoveredValue27)).spr_u222F__u2026_();
                  com.spire.presentation.SlideSize recoveredValue29 = ((com.spire.presentation.packages.sprrbca)(recoveredValue28)).spr_u2539__u2589_();
                  com.spire.presentation.SlideSize recoveredValue30 = recoveredValue29;
                  com.spire.presentation.packages.sprgeja recoveredValue36 = new com.spire.presentation.packages.sprgeja((float)(0.0F), (float)(0.0F), (float)(((float)((((com.spire.presentation.SlideSize)(recoveredValue30)).spr_u203C_)))), (float)(((float)((((com.spire.presentation.SlideSize)(recoveredValue30)).spr_u201C_)))));
                  com.spire.presentation.packages.sprgeja recoveredValue38 = new com.spire.presentation.packages.sprgeja((float)(recoveredValue16), (float)(recoveredValue18), (float)(recoveredValue20), (float)(recoveredValue22));
                  float recoveredValue39 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue14)).getRotation();
                  boolean recoveredValue40 = ((com.spire.presentation.SlidePicture)(this)).spr_u2543__u3028_((com.spire.presentation.packages.sprgeja)(recoveredValue36), (com.spire.presentation.packages.sprgeja)(recoveredValue38), (float)(recoveredValue39));
                  if (!((recoveredValue40 ? 1 : 0) != 0)) {
                     return;
                  }
                  com.spire.presentation.packages.sprqgp recoveredValue41 = com.spire.presentation.SlidePicture.spr_u25A2__u253F_((com.spire.presentation.drawing.GraphicFrame)(recoveredValue14));
                  ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u2523__u250B_((com.spire.presentation.packages.sprqgp)(recoveredValue41));
                  com.spire.presentation.packages.sprepr recoveredValue42 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprepr recoveredValue43 = recoveredValue42;
                  com.spire.presentation.ShapeType recoveredValue44 = ((com.spire.presentation.packages.sprepr)(recoveredValue42)).spr_u2584__u253D_();
                  com.spire.presentation.ShapeType recoveredValue45 = com.spire.presentation.ShapeType.NONE;
                  if (((java.lang.Object)(recoveredValue44)) != ((java.lang.Object)(recoveredValue45))) {
                     com.spire.presentation.packages.sprneca[] recoveredValue46 = ((com.spire.presentation.packages.sprepr)(recoveredValue43)).spr_u258D__u253E_((com.spire.presentation.Shape)(this), (float)(recoveredValue16), (float)(recoveredValue18), (float)(recoveredValue20), (float)(recoveredValue22));
                     com.spire.presentation.packages.sprneca[] recoveredValue47 = recoveredValue46;
                     com.spire.presentation.drawing.EffectDag recoveredValue48 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                     com.spire.presentation.drawing.OuterShadowEffect recoveredValue49 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue48)).getOuterShadowEffect();
                     joinrecoveredValue50: {
               if (recoveredValue49 == null) {
                        
                        break joinrecoveredValue50;
                     } else {
                        this.spr_u2508__u3028_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprepr)(recoveredValue43), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue14), (com.spire.presentation.Shape[])(recoveredValue12));
                        
                        break joinrecoveredValue50;
                     }
                     }
                     com.spire.presentation.drawing.FillFormat recoveredValue53 = ((com.spire.presentation.SlidePicture)(this)).getFill();
                     ((com.spire.presentation.SlidePicture)(this)).spr_u00B6__u2540_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(recoveredValue47), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue14), (com.spire.presentation.packages.sprefa)(recoveredValue53), (com.spire.presentation.Shape[])(recoveredValue12));
                     com.spire.presentation.drawing.PictureFillFormat recoveredValue54 = ((com.spire.presentation.SlidePicture)(this)).getPictureFill();
                     ((com.spire.presentation.SlidePicture)(this)).spr_u00B6__u2540_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(recoveredValue47), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue14), (com.spire.presentation.packages.sprefa)(recoveredValue54), (com.spire.presentation.Shape[])(recoveredValue12));
                     com.spire.presentation.packages.sprqgp recoveredValue55 = ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u203B__u2122_();
                     com.spire.presentation.packages.sprneca recoveredValue56 = recoveredValue47[0];
                     com.spire.presentation.packages.sprdrja recoveredValue57 = ((com.spire.presentation.packages.sprneca)(recoveredValue56)).spr_u201D_;
                     com.spire.presentation.packages.sprmgba recoveredValue58 = ((com.spire.presentation.SlidePicture)(this)).spr_u232B__u2540_((com.spire.presentation.drawing.GraphicFrame)(recoveredValue14), (com.spire.presentation.packages.sprqgp)(recoveredValue55), (com.spire.presentation.packages.sprdrja)(recoveredValue57), (com.spire.presentation.Shape[])(recoveredValue12), (com.spire.presentation.packages.spraeca)(arg1));
                     com.spire.presentation.packages.sprmgba recoveredValue59 = recoveredValue58;
                     double recoveredValue60 = ((com.spire.presentation.packages.sprmgba)(recoveredValue58)).spr_u222B__u00AC_();
                     int recoveredValue61 = (recoveredValue60 > 4.0D ? 1 : recoveredValue60 == 4.0D ? 0 : -1);
                     com.spire.presentation.packages.sprneca[] recoveredValue83;
                     joinrecoveredValue62: {
               if (recoveredValue61 < 0) {
                        com.spire.presentation.packages.sprneca[] recoveredValue63 = ((com.spire.presentation.packages.sprepr)(recoveredValue43)).spr_u258D__u253E_((com.spire.presentation.Shape)(this), (float)(recoveredValue16), (float)(recoveredValue18), (float)(recoveredValue20), (float)(recoveredValue22));
                        com.spire.presentation.packages.sprneca[] recoveredValue64 = recoveredValue63;
                        recoveredValue83 = (com.spire.presentation.packages.sprneca[])(recoveredValue64);
                        break joinrecoveredValue62;
                     } else {
                        double recoveredValue66 = ((com.spire.presentation.packages.sprmgba)(recoveredValue59)).spr_u222B__u00AC_();
                        float recoveredValue67 = (float)(recoveredValue66);
                        float recoveredValue68 = (recoveredValue67 / 2.0F);
                        float recoveredValue69 = (recoveredValue16 - recoveredValue68);
                        double recoveredValue70 = ((com.spire.presentation.packages.sprmgba)(recoveredValue59)).spr_u222B__u00AC_();
                        float recoveredValue71 = (float)(recoveredValue70);
                        float recoveredValue72 = (recoveredValue71 / 2.0F);
                        float recoveredValue73 = (recoveredValue18 - recoveredValue72);
                        double recoveredValue74 = ((com.spire.presentation.packages.sprmgba)(recoveredValue59)).spr_u222B__u00AC_();
                        float recoveredValue75 = (float)(recoveredValue74);
                        float recoveredValue76 = (recoveredValue20 + recoveredValue75);
                        double recoveredValue77 = ((com.spire.presentation.packages.sprmgba)(recoveredValue59)).spr_u222B__u00AC_();
                        float recoveredValue78 = (float)(recoveredValue77);
                        float recoveredValue79 = (recoveredValue22 + recoveredValue78);
                        com.spire.presentation.packages.sprneca[] recoveredValue80 = ((com.spire.presentation.packages.sprepr)(recoveredValue43)).spr_u258D__u253E_((com.spire.presentation.Shape)(this), (float)(recoveredValue69), (float)(recoveredValue73), (float)(recoveredValue76), (float)(recoveredValue79));
                        com.spire.presentation.packages.sprneca[] recoveredValue81 = recoveredValue80;
                        recoveredValue83 = (com.spire.presentation.packages.sprneca[])(recoveredValue81);
                        break joinrecoveredValue62;
                     }
                     }
                     ((com.spire.presentation.SlidePicture)(this)).spr_u232D__u253F_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(recoveredValue83), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue14), (com.spire.presentation.Shape[])(recoveredValue12));
                     com.spire.presentation.drawing.EffectDag recoveredValue84 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                     com.spire.presentation.drawing.ReflectionEffect recoveredValue85 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue84)).getReflectionEffect();
                     joinrecoveredValue86: {
               if (recoveredValue85 == null) {
                        
                        break joinrecoveredValue86;
                     } else {
                        com.spire.presentation.packages.sprvkja recoveredValue93 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)((((com.spire.presentation.drawing.IImageData)((((com.spire.presentation.PictureShape)((((com.spire.presentation.drawing.PictureFillFormat)((((com.spire.presentation.SlidePicture)(this)).getPictureFill()))).getPicture()))).getEmbedImage()))).spr_u2578__u00AE_())));
                        com.spire.presentation.packages.sprvkja recoveredValue94 = recoveredValue93;
                        com.spire.presentation.packages.sprvkja recoveredValue100 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)(recoveredValue94), (com.spire.presentation.packages.sprlfja)((new com.spire.presentation.packages.sprlfja((int)(((int)(recoveredValue20))), (int)(((int)(recoveredValue22)))))));
                        com.spire.presentation.packages.sprvkja recoveredValue101 = recoveredValue100;
                        com.spire.presentation.drawing.EffectDag recoveredValue102 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                        com.spire.presentation.drawing.ReflectionEffect recoveredValue103 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue102)).getReflectionEffect();
                        com.spire.presentation.drawing.EffectDag recoveredValue104 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                        com.spire.presentation.drawing.ReflectionEffect recoveredValue105 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue104)).getReflectionEffect();
                        com.spire.presentation.packages.sprvkja recoveredValue106 = ((com.spire.presentation.drawing.ReflectionEffect)(recoveredValue103)).spr_u222D__u253A_((com.spire.presentation.packages.sprvkja)(recoveredValue101), (com.spire.presentation.drawing.ReflectionEffect)(recoveredValue105));
                        com.spire.presentation.packages.sprvkja recoveredValue107 = recoveredValue106;
                        int recoveredValue108 = java.lang.Math.round((float)(recoveredValue18));
                        int recoveredValue109 = java.lang.Math.round((float)(recoveredValue22));
                        int recoveredValue110 = (recoveredValue108 + recoveredValue109);
                        com.spire.presentation.drawing.EffectDag recoveredValue111 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                        com.spire.presentation.drawing.ReflectionEffect recoveredValue112 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue111)).getReflectionEffect();
                        double recoveredValue113 = ((com.spire.presentation.drawing.ReflectionEffect)(recoveredValue112)).getDistance();
                        long recoveredValue114 = java.lang.Math.round((double)(recoveredValue113));
                        int recoveredValue115 = (int)(recoveredValue114);
                        int recoveredValue116 = (recoveredValue110 + recoveredValue115);
                        int recoveredValue117 = recoveredValue116;
                        com.spire.presentation.ShapeType recoveredValue118 = ((com.spire.presentation.SlidePicture)(this)).getShapeType();
                        com.spire.presentation.ShapeType recoveredValue119 = com.spire.presentation.ShapeType.ROUND_CORNER_RECTANGLE;
                        com.spire.presentation.packages.sprvkja recoveredValue137;
                        joinrecoveredValue120: {
                  if (((java.lang.Object)(recoveredValue118)) != ((java.lang.Object)(recoveredValue119))) {
                           recoveredValue137 = (com.spire.presentation.packages.sprvkja)(recoveredValue107);
                           break joinrecoveredValue120;
                        } else {
                           com.spire.presentation.collections.ShapeAdjustCollection recoveredValue122 = ((com.spire.presentation.SlidePicture)(this)).getAdjustments();
                           com.spire.presentation.ShapeAdjust recoveredValue123 = ((com.spire.presentation.collections.ShapeAdjustCollection)(recoveredValue122)).get((int)(0));
                           long recoveredValue124 = ((com.spire.presentation.ShapeAdjust)(recoveredValue123)).spr_u2506__u2544_();
                           long recoveredValue125 = recoveredValue124;
                           com.spire.presentation.packages.sprvkja recoveredValue129 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)((com.spire.presentation.SlidePicture.spr_u250A__u3028_((com.spire.presentation.packages.sprgmja)(recoveredValue107), (com.spire.presentation.packages.sprcfca)((com.spire.presentation.packages.sprcfca.spr_u203C_)), (long)(recoveredValue125)))));
                           com.spire.presentation.packages.sprvkja recoveredValue130 = recoveredValue129;
                           com.spire.presentation.packages.sprvkja recoveredValue134 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)((com.spire.presentation.SlidePicture.spr_u250A__u3028_((com.spire.presentation.packages.sprgmja)(recoveredValue130), (com.spire.presentation.packages.sprcfca)((com.spire.presentation.packages.sprcfca.spr_u2026_)), (long)(recoveredValue125)))));
                           com.spire.presentation.packages.sprvkja recoveredValue135 = recoveredValue134;
                           recoveredValue137 = (com.spire.presentation.packages.sprvkja)(recoveredValue135);
                           break joinrecoveredValue120;
                        }
                        }
                        int recoveredValue138 = java.lang.Math.round((float)(recoveredValue16));
                        ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u2541__u25A0_((com.spire.presentation.packages.sprvkja)(recoveredValue137), (int)(recoveredValue138), (int)(recoveredValue117));
                        
                        break joinrecoveredValue86;
                     }
                     }
                     com.spire.presentation.ClickHyperlink recoveredValue140 = ((com.spire.presentation.SlidePicture)(this)).getClick();
                     joinrecoveredValue141: {
               if (recoveredValue140 == null) {
                        
                        break joinrecoveredValue141;
                     } else {
                        ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u253F__u25A1_();
                        
                        break joinrecoveredValue141;
                     }
                     }
                     return;
                  } else {
                     int recoveredValue144 = 0;
                     com.spire.presentation.packages.sprepr recoveredValue145 = (com.spire.presentation.packages.sprepr)(recoveredValue43);
                     int recoveredValue146 = (int)(recoveredValue144);
                     int recoveredValue147 = (int)(0);
                     looprecoveredValue148: while (true) {
                        int recoveredValue149 = recoveredValue12.length;
                        if (recoveredValue147 >= recoveredValue149) {
                           com.spire.presentation.packages.sprneca[] recoveredValue150 = ((com.spire.presentation.packages.sprepr)(recoveredValue145)).spr_u258D__u253E_((com.spire.presentation.Shape)(this), (float)(recoveredValue16), (float)(recoveredValue18), (float)(recoveredValue20), (float)(recoveredValue22));
                           com.spire.presentation.packages.sprneca[] recoveredValue151 = recoveredValue150;
                           com.spire.presentation.drawing.EffectDag recoveredValue152 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                           com.spire.presentation.drawing.OuterShadowEffect recoveredValue153 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue152)).getOuterShadowEffect();
                           joinrecoveredValue154: {
                     if (recoveredValue153 == null) {
                              
                              break joinrecoveredValue154;
                           } else {
                              this.spr_u2508__u3028_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprepr)(recoveredValue145), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue14), (com.spire.presentation.Shape[])(recoveredValue12));
                              
                              break joinrecoveredValue154;
                           }
                           }
                           com.spire.presentation.drawing.FillFormat recoveredValue157 = ((com.spire.presentation.SlidePicture)(this)).getFill();
                           ((com.spire.presentation.SlidePicture)(this)).spr_u00B6__u2540_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(recoveredValue151), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue14), (com.spire.presentation.packages.sprefa)(recoveredValue157), (com.spire.presentation.Shape[])(recoveredValue12));
                           com.spire.presentation.drawing.PictureFillFormat recoveredValue158 = ((com.spire.presentation.SlidePicture)(this)).getPictureFill();
                           ((com.spire.presentation.SlidePicture)(this)).spr_u00B6__u2540_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(recoveredValue151), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue14), (com.spire.presentation.packages.sprefa)(recoveredValue158), (com.spire.presentation.Shape[])(recoveredValue12));
                           com.spire.presentation.packages.sprqgp recoveredValue159 = ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u203B__u2122_();
                           com.spire.presentation.packages.sprneca recoveredValue160 = recoveredValue151[0];
                           com.spire.presentation.packages.sprdrja recoveredValue161 = ((com.spire.presentation.packages.sprneca)(recoveredValue160)).spr_u201D_;
                           com.spire.presentation.packages.sprmgba recoveredValue162 = ((com.spire.presentation.SlidePicture)(this)).spr_u232B__u2540_((com.spire.presentation.drawing.GraphicFrame)(recoveredValue14), (com.spire.presentation.packages.sprqgp)(recoveredValue159), (com.spire.presentation.packages.sprdrja)(recoveredValue161), (com.spire.presentation.Shape[])(recoveredValue12), (com.spire.presentation.packages.spraeca)(arg1));
                           com.spire.presentation.packages.sprmgba recoveredValue163 = recoveredValue162;
                           double recoveredValue164 = ((com.spire.presentation.packages.sprmgba)(recoveredValue162)).spr_u222B__u00AC_();
                           int recoveredValue165 = (recoveredValue164 > 4.0D ? 1 : recoveredValue164 == 4.0D ? 0 : -1);
                           com.spire.presentation.packages.sprneca[] recoveredValue187;
                           joinrecoveredValue166: {
                     if (recoveredValue165 < 0) {
                              com.spire.presentation.packages.sprneca[] recoveredValue167 = ((com.spire.presentation.packages.sprepr)(recoveredValue145)).spr_u258D__u253E_((com.spire.presentation.Shape)(this), (float)(recoveredValue16), (float)(recoveredValue18), (float)(recoveredValue20), (float)(recoveredValue22));
                              com.spire.presentation.packages.sprneca[] recoveredValue168 = recoveredValue167;
                              recoveredValue187 = (com.spire.presentation.packages.sprneca[])(recoveredValue168);
                              break joinrecoveredValue166;
                           } else {
                              double recoveredValue170 = ((com.spire.presentation.packages.sprmgba)(recoveredValue163)).spr_u222B__u00AC_();
                              float recoveredValue171 = (float)(recoveredValue170);
                              float recoveredValue172 = (recoveredValue171 / 2.0F);
                              float recoveredValue173 = (recoveredValue16 - recoveredValue172);
                              double recoveredValue174 = ((com.spire.presentation.packages.sprmgba)(recoveredValue163)).spr_u222B__u00AC_();
                              float recoveredValue175 = (float)(recoveredValue174);
                              float recoveredValue176 = (recoveredValue175 / 2.0F);
                              float recoveredValue177 = (recoveredValue18 - recoveredValue176);
                              double recoveredValue178 = ((com.spire.presentation.packages.sprmgba)(recoveredValue163)).spr_u222B__u00AC_();
                              float recoveredValue179 = (float)(recoveredValue178);
                              float recoveredValue180 = (recoveredValue20 + recoveredValue179);
                              double recoveredValue181 = ((com.spire.presentation.packages.sprmgba)(recoveredValue163)).spr_u222B__u00AC_();
                              float recoveredValue182 = (float)(recoveredValue181);
                              float recoveredValue183 = (recoveredValue22 + recoveredValue182);
                              com.spire.presentation.packages.sprneca[] recoveredValue184 = ((com.spire.presentation.packages.sprepr)(recoveredValue145)).spr_u258D__u253E_((com.spire.presentation.Shape)(this), (float)(recoveredValue173), (float)(recoveredValue177), (float)(recoveredValue180), (float)(recoveredValue183));
                              com.spire.presentation.packages.sprneca[] recoveredValue185 = recoveredValue184;
                              recoveredValue187 = (com.spire.presentation.packages.sprneca[])(recoveredValue185);
                              break joinrecoveredValue166;
                           }
                           }
                           ((com.spire.presentation.SlidePicture)(this)).spr_u232D__u253F_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(recoveredValue187), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue14), (com.spire.presentation.Shape[])(recoveredValue12));
                           com.spire.presentation.drawing.EffectDag recoveredValue188 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                           com.spire.presentation.drawing.ReflectionEffect recoveredValue189 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue188)).getReflectionEffect();
                           joinrecoveredValue190: {
                     if (recoveredValue189 == null) {
                              
                              break joinrecoveredValue190;
                           } else {
                              com.spire.presentation.packages.sprvkja recoveredValue197 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)((((com.spire.presentation.drawing.IImageData)((((com.spire.presentation.PictureShape)((((com.spire.presentation.drawing.PictureFillFormat)((((com.spire.presentation.SlidePicture)(this)).getPictureFill()))).getPicture()))).getEmbedImage()))).spr_u2578__u00AE_())));
                              com.spire.presentation.packages.sprvkja recoveredValue198 = recoveredValue197;
                              com.spire.presentation.packages.sprvkja recoveredValue204 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)(recoveredValue198), (com.spire.presentation.packages.sprlfja)((new com.spire.presentation.packages.sprlfja((int)(((int)(recoveredValue20))), (int)(((int)(recoveredValue22)))))));
                              com.spire.presentation.packages.sprvkja recoveredValue205 = recoveredValue204;
                              com.spire.presentation.drawing.EffectDag recoveredValue206 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                              com.spire.presentation.drawing.ReflectionEffect recoveredValue207 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue206)).getReflectionEffect();
                              com.spire.presentation.drawing.EffectDag recoveredValue208 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                              com.spire.presentation.drawing.ReflectionEffect recoveredValue209 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue208)).getReflectionEffect();
                              com.spire.presentation.packages.sprvkja recoveredValue210 = ((com.spire.presentation.drawing.ReflectionEffect)(recoveredValue207)).spr_u222D__u253A_((com.spire.presentation.packages.sprvkja)(recoveredValue205), (com.spire.presentation.drawing.ReflectionEffect)(recoveredValue209));
                              com.spire.presentation.packages.sprvkja recoveredValue211 = recoveredValue210;
                              int recoveredValue212 = java.lang.Math.round((float)(recoveredValue18));
                              int recoveredValue213 = java.lang.Math.round((float)(recoveredValue22));
                              int recoveredValue214 = (recoveredValue212 + recoveredValue213);
                              com.spire.presentation.drawing.EffectDag recoveredValue215 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                              com.spire.presentation.drawing.ReflectionEffect recoveredValue216 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue215)).getReflectionEffect();
                              double recoveredValue217 = ((com.spire.presentation.drawing.ReflectionEffect)(recoveredValue216)).getDistance();
                              long recoveredValue218 = java.lang.Math.round((double)(recoveredValue217));
                              int recoveredValue219 = (int)(recoveredValue218);
                              int recoveredValue220 = (recoveredValue214 + recoveredValue219);
                              int recoveredValue221 = recoveredValue220;
                              com.spire.presentation.ShapeType recoveredValue222 = ((com.spire.presentation.SlidePicture)(this)).getShapeType();
                              com.spire.presentation.ShapeType recoveredValue223 = com.spire.presentation.ShapeType.ROUND_CORNER_RECTANGLE;
                              com.spire.presentation.packages.sprvkja recoveredValue241;
                              joinrecoveredValue224: {
                        if (((java.lang.Object)(recoveredValue222)) != ((java.lang.Object)(recoveredValue223))) {
                                 recoveredValue241 = (com.spire.presentation.packages.sprvkja)(recoveredValue211);
                                 break joinrecoveredValue224;
                              } else {
                                 com.spire.presentation.collections.ShapeAdjustCollection recoveredValue226 = ((com.spire.presentation.SlidePicture)(this)).getAdjustments();
                                 com.spire.presentation.ShapeAdjust recoveredValue227 = ((com.spire.presentation.collections.ShapeAdjustCollection)(recoveredValue226)).get((int)(0));
                                 long recoveredValue228 = ((com.spire.presentation.ShapeAdjust)(recoveredValue227)).spr_u2506__u2544_();
                                 long recoveredValue229 = recoveredValue228;
                                 com.spire.presentation.packages.sprvkja recoveredValue233 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)((com.spire.presentation.SlidePicture.spr_u250A__u3028_((com.spire.presentation.packages.sprgmja)(recoveredValue211), (com.spire.presentation.packages.sprcfca)((com.spire.presentation.packages.sprcfca.spr_u203C_)), (long)(recoveredValue229)))));
                                 com.spire.presentation.packages.sprvkja recoveredValue234 = recoveredValue233;
                                 com.spire.presentation.packages.sprvkja recoveredValue238 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)((com.spire.presentation.SlidePicture.spr_u250A__u3028_((com.spire.presentation.packages.sprgmja)(recoveredValue234), (com.spire.presentation.packages.sprcfca)((com.spire.presentation.packages.sprcfca.spr_u2026_)), (long)(recoveredValue229)))));
                                 com.spire.presentation.packages.sprvkja recoveredValue239 = recoveredValue238;
                                 recoveredValue241 = (com.spire.presentation.packages.sprvkja)(recoveredValue239);
                                 break joinrecoveredValue224;
                              }
                              }
                              int recoveredValue242 = java.lang.Math.round((float)(recoveredValue16));
                              ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u2541__u25A0_((com.spire.presentation.packages.sprvkja)(recoveredValue241), (int)(recoveredValue242), (int)(recoveredValue221));
                              
                              break joinrecoveredValue190;
                           }
                           }
                           com.spire.presentation.ClickHyperlink recoveredValue244 = ((com.spire.presentation.SlidePicture)(this)).getClick();
                           joinrecoveredValue245: {
                     if (recoveredValue244 == null) {
                              
                              break joinrecoveredValue245;
                           } else {
                              ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u253F__u25A1_();
                              
                              break joinrecoveredValue245;
                           }
                           }
                           return;
                        } else {
                           com.spire.presentation.Shape recoveredValue248 = recoveredValue12[recoveredValue146];
                           java.lang.Class recoveredValue249 = com.spire.presentation.ShapeNode.class;
                           java.lang.Object recoveredValue250 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue248), (java.lang.Class)(recoveredValue249));
                           com.spire.presentation.ShapeNode recoveredValue251 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue250));
                           com.spire.presentation.ShapeNode recoveredValue252 = recoveredValue251;
                           if (recoveredValue251 == null) {
                              int recoveredValue253 = recoveredValue146 + (1);
                              com.spire.presentation.packages.sprepr recoveredValue254 = (com.spire.presentation.packages.sprepr)(recoveredValue145);
                              int recoveredValue255 = (int)(recoveredValue253);
                              int recoveredValue256 = (int)(recoveredValue253);
                              recoveredValue145 = recoveredValue254;
                              recoveredValue146 = recoveredValue255;
                              recoveredValue147 = recoveredValue256;
                              continue looprecoveredValue148;
                           } else {
                              com.spire.presentation.packages.sprepr recoveredValue257 = ((com.spire.presentation.ShapeNode)(recoveredValue252)).spr_u2031_;
                              com.spire.presentation.ShapeType recoveredValue258 = ((com.spire.presentation.packages.sprepr)(recoveredValue257)).spr_u2584__u253D_();
                              com.spire.presentation.ShapeType recoveredValue259 = com.spire.presentation.ShapeType.NONE;
                              if (((java.lang.Object)(recoveredValue258)) == ((java.lang.Object)(recoveredValue259))) {
                                 int recoveredValue260 = recoveredValue146 + (1);
                                 com.spire.presentation.packages.sprepr recoveredValue261 = (com.spire.presentation.packages.sprepr)(recoveredValue145);
                                 int recoveredValue262 = (int)(recoveredValue260);
                                 int recoveredValue263 = (int)(recoveredValue260);
                                 recoveredValue145 = recoveredValue261;
                                 recoveredValue146 = recoveredValue262;
                                 recoveredValue147 = recoveredValue263;
                                 continue looprecoveredValue148;
                              } else {
                                 com.spire.presentation.packages.sprepr recoveredValue264 = ((com.spire.presentation.ShapeNode)(recoveredValue252)).spr_u2031_;
                                 com.spire.presentation.packages.sprepr recoveredValue265 = recoveredValue264;
                                 com.spire.presentation.packages.sprneca[] recoveredValue266 = ((com.spire.presentation.packages.sprepr)(recoveredValue264)).spr_u258D__u253E_((com.spire.presentation.Shape)(this), (float)(recoveredValue16), (float)(recoveredValue18), (float)(recoveredValue20), (float)(recoveredValue22));
                                 com.spire.presentation.packages.sprneca[] recoveredValue267 = recoveredValue266;
                                 com.spire.presentation.drawing.EffectDag recoveredValue268 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                                 com.spire.presentation.drawing.OuterShadowEffect recoveredValue269 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue268)).getOuterShadowEffect();
                                 joinrecoveredValue270: {
                           if (recoveredValue269 == null) {
                                    
                                    break joinrecoveredValue270;
                                 } else {
                                    this.spr_u2508__u3028_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprepr)(recoveredValue265), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue14), (com.spire.presentation.Shape[])(recoveredValue12));
                                    
                                    break joinrecoveredValue270;
                                 }
                                 }
                                 com.spire.presentation.drawing.FillFormat recoveredValue273 = ((com.spire.presentation.SlidePicture)(this)).getFill();
                                 ((com.spire.presentation.SlidePicture)(this)).spr_u00B6__u2540_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(recoveredValue267), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue14), (com.spire.presentation.packages.sprefa)(recoveredValue273), (com.spire.presentation.Shape[])(recoveredValue12));
                                 com.spire.presentation.drawing.PictureFillFormat recoveredValue274 = ((com.spire.presentation.SlidePicture)(this)).getPictureFill();
                                 ((com.spire.presentation.SlidePicture)(this)).spr_u00B6__u2540_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(recoveredValue267), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue14), (com.spire.presentation.packages.sprefa)(recoveredValue274), (com.spire.presentation.Shape[])(recoveredValue12));
                                 com.spire.presentation.packages.sprqgp recoveredValue275 = ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u203B__u2122_();
                                 com.spire.presentation.packages.sprneca recoveredValue276 = recoveredValue267[0];
                                 com.spire.presentation.packages.sprdrja recoveredValue277 = ((com.spire.presentation.packages.sprneca)(recoveredValue276)).spr_u201D_;
                                 com.spire.presentation.packages.sprmgba recoveredValue278 = ((com.spire.presentation.SlidePicture)(this)).spr_u232B__u2540_((com.spire.presentation.drawing.GraphicFrame)(recoveredValue14), (com.spire.presentation.packages.sprqgp)(recoveredValue275), (com.spire.presentation.packages.sprdrja)(recoveredValue277), (com.spire.presentation.Shape[])(recoveredValue12), (com.spire.presentation.packages.spraeca)(arg1));
                                 com.spire.presentation.packages.sprmgba recoveredValue279 = recoveredValue278;
                                 double recoveredValue280 = ((com.spire.presentation.packages.sprmgba)(recoveredValue278)).spr_u222B__u00AC_();
                                 int recoveredValue281 = (recoveredValue280 > 4.0D ? 1 : recoveredValue280 == 4.0D ? 0 : -1);
                                 com.spire.presentation.packages.sprneca[] recoveredValue303;
                                 joinrecoveredValue282: {
                           if (recoveredValue281 < 0) {
                                    com.spire.presentation.packages.sprneca[] recoveredValue283 = ((com.spire.presentation.packages.sprepr)(recoveredValue265)).spr_u258D__u253E_((com.spire.presentation.Shape)(this), (float)(recoveredValue16), (float)(recoveredValue18), (float)(recoveredValue20), (float)(recoveredValue22));
                                    com.spire.presentation.packages.sprneca[] recoveredValue284 = recoveredValue283;
                                    recoveredValue303 = (com.spire.presentation.packages.sprneca[])(recoveredValue284);
                                    break joinrecoveredValue282;
                                 } else {
                                    double recoveredValue286 = ((com.spire.presentation.packages.sprmgba)(recoveredValue279)).spr_u222B__u00AC_();
                                    float recoveredValue287 = (float)(recoveredValue286);
                                    float recoveredValue288 = (recoveredValue287 / 2.0F);
                                    float recoveredValue289 = (recoveredValue16 - recoveredValue288);
                                    double recoveredValue290 = ((com.spire.presentation.packages.sprmgba)(recoveredValue279)).spr_u222B__u00AC_();
                                    float recoveredValue291 = (float)(recoveredValue290);
                                    float recoveredValue292 = (recoveredValue291 / 2.0F);
                                    float recoveredValue293 = (recoveredValue18 - recoveredValue292);
                                    double recoveredValue294 = ((com.spire.presentation.packages.sprmgba)(recoveredValue279)).spr_u222B__u00AC_();
                                    float recoveredValue295 = (float)(recoveredValue294);
                                    float recoveredValue296 = (recoveredValue20 + recoveredValue295);
                                    double recoveredValue297 = ((com.spire.presentation.packages.sprmgba)(recoveredValue279)).spr_u222B__u00AC_();
                                    float recoveredValue298 = (float)(recoveredValue297);
                                    float recoveredValue299 = (recoveredValue22 + recoveredValue298);
                                    com.spire.presentation.packages.sprneca[] recoveredValue300 = ((com.spire.presentation.packages.sprepr)(recoveredValue265)).spr_u258D__u253E_((com.spire.presentation.Shape)(this), (float)(recoveredValue289), (float)(recoveredValue293), (float)(recoveredValue296), (float)(recoveredValue299));
                                    com.spire.presentation.packages.sprneca[] recoveredValue301 = recoveredValue300;
                                    recoveredValue303 = (com.spire.presentation.packages.sprneca[])(recoveredValue301);
                                    break joinrecoveredValue282;
                                 }
                                 }
                                 ((com.spire.presentation.SlidePicture)(this)).spr_u232D__u253F_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(recoveredValue303), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue14), (com.spire.presentation.Shape[])(recoveredValue12));
                                 com.spire.presentation.drawing.EffectDag recoveredValue304 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                                 com.spire.presentation.drawing.ReflectionEffect recoveredValue305 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue304)).getReflectionEffect();
                                 joinrecoveredValue306: {
                           if (recoveredValue305 == null) {
                                    
                                    break joinrecoveredValue306;
                                 } else {
                                    com.spire.presentation.packages.sprvkja recoveredValue313 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)((((com.spire.presentation.drawing.IImageData)((((com.spire.presentation.PictureShape)((((com.spire.presentation.drawing.PictureFillFormat)((((com.spire.presentation.SlidePicture)(this)).getPictureFill()))).getPicture()))).getEmbedImage()))).spr_u2578__u00AE_())));
                                    com.spire.presentation.packages.sprvkja recoveredValue314 = recoveredValue313;
                                    com.spire.presentation.packages.sprvkja recoveredValue320 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)(recoveredValue314), (com.spire.presentation.packages.sprlfja)((new com.spire.presentation.packages.sprlfja((int)(((int)(recoveredValue20))), (int)(((int)(recoveredValue22)))))));
                                    com.spire.presentation.packages.sprvkja recoveredValue321 = recoveredValue320;
                                    com.spire.presentation.drawing.EffectDag recoveredValue322 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                                    com.spire.presentation.drawing.ReflectionEffect recoveredValue323 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue322)).getReflectionEffect();
                                    com.spire.presentation.drawing.EffectDag recoveredValue324 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                                    com.spire.presentation.drawing.ReflectionEffect recoveredValue325 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue324)).getReflectionEffect();
                                    com.spire.presentation.packages.sprvkja recoveredValue326 = ((com.spire.presentation.drawing.ReflectionEffect)(recoveredValue323)).spr_u222D__u253A_((com.spire.presentation.packages.sprvkja)(recoveredValue321), (com.spire.presentation.drawing.ReflectionEffect)(recoveredValue325));
                                    com.spire.presentation.packages.sprvkja recoveredValue327 = recoveredValue326;
                                    int recoveredValue328 = java.lang.Math.round((float)(recoveredValue18));
                                    int recoveredValue329 = java.lang.Math.round((float)(recoveredValue22));
                                    int recoveredValue330 = (recoveredValue328 + recoveredValue329);
                                    com.spire.presentation.drawing.EffectDag recoveredValue331 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                                    com.spire.presentation.drawing.ReflectionEffect recoveredValue332 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue331)).getReflectionEffect();
                                    double recoveredValue333 = ((com.spire.presentation.drawing.ReflectionEffect)(recoveredValue332)).getDistance();
                                    long recoveredValue334 = java.lang.Math.round((double)(recoveredValue333));
                                    int recoveredValue335 = (int)(recoveredValue334);
                                    int recoveredValue336 = (recoveredValue330 + recoveredValue335);
                                    int recoveredValue337 = recoveredValue336;
                                    com.spire.presentation.ShapeType recoveredValue338 = ((com.spire.presentation.SlidePicture)(this)).getShapeType();
                                    com.spire.presentation.ShapeType recoveredValue339 = com.spire.presentation.ShapeType.ROUND_CORNER_RECTANGLE;
                                    com.spire.presentation.packages.sprvkja recoveredValue357;
                                    joinrecoveredValue340: {
                              if (((java.lang.Object)(recoveredValue338)) != ((java.lang.Object)(recoveredValue339))) {
                                       recoveredValue357 = (com.spire.presentation.packages.sprvkja)(recoveredValue327);
                                       break joinrecoveredValue340;
                                    } else {
                                       com.spire.presentation.collections.ShapeAdjustCollection recoveredValue342 = ((com.spire.presentation.SlidePicture)(this)).getAdjustments();
                                       com.spire.presentation.ShapeAdjust recoveredValue343 = ((com.spire.presentation.collections.ShapeAdjustCollection)(recoveredValue342)).get((int)(0));
                                       long recoveredValue344 = ((com.spire.presentation.ShapeAdjust)(recoveredValue343)).spr_u2506__u2544_();
                                       long recoveredValue345 = recoveredValue344;
                                       com.spire.presentation.packages.sprvkja recoveredValue349 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)((com.spire.presentation.SlidePicture.spr_u250A__u3028_((com.spire.presentation.packages.sprgmja)(recoveredValue327), (com.spire.presentation.packages.sprcfca)((com.spire.presentation.packages.sprcfca.spr_u203C_)), (long)(recoveredValue345)))));
                                       com.spire.presentation.packages.sprvkja recoveredValue350 = recoveredValue349;
                                       com.spire.presentation.packages.sprvkja recoveredValue354 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)((com.spire.presentation.SlidePicture.spr_u250A__u3028_((com.spire.presentation.packages.sprgmja)(recoveredValue350), (com.spire.presentation.packages.sprcfca)((com.spire.presentation.packages.sprcfca.spr_u2026_)), (long)(recoveredValue345)))));
                                       com.spire.presentation.packages.sprvkja recoveredValue355 = recoveredValue354;
                                       recoveredValue357 = (com.spire.presentation.packages.sprvkja)(recoveredValue355);
                                       break joinrecoveredValue340;
                                    }
                                    }
                                    int recoveredValue358 = java.lang.Math.round((float)(recoveredValue16));
                                    ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u2541__u25A0_((com.spire.presentation.packages.sprvkja)(recoveredValue357), (int)(recoveredValue358), (int)(recoveredValue337));
                                    
                                    break joinrecoveredValue306;
                                 }
                                 }
                                 com.spire.presentation.ClickHyperlink recoveredValue360 = ((com.spire.presentation.SlidePicture)(this)).getClick();
                                 joinrecoveredValue361: {
                           if (recoveredValue360 == null) {
                                    
                                    break joinrecoveredValue361;
                                 } else {
                                    ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u253F__u25A1_();
                                    
                                    break joinrecoveredValue361;
                                 }
                                 }
                                 return;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.PlaceholderEx recoveredValue364 = ((com.spire.presentation.SlidePicture)(this)).getPlaceholder();
         if (!(recoveredValue364 != null)) {
            return;
         }
         com.spire.presentation.ClickHyperlink recoveredValue365 = ((com.spire.presentation.SlidePicture)(this)).getClick();
         joinrecoveredValue366: {
   if (recoveredValue365 == null) {
            
            break joinrecoveredValue366;
         } else {
            com.spire.presentation.ClickHyperlink recoveredValue368 = ((com.spire.presentation.SlidePicture)(this)).getClick();
            ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u2516__u25A0_((com.spire.presentation.ClickHyperlink)(recoveredValue368));
            com.spire.presentation.ClickHyperlink recoveredValue369 = ((com.spire.presentation.SlidePicture)(this)).getClick();
            com.spire.presentation.ActiveSlide recoveredValue370 = ((com.spire.presentation.SlidePicture)(this)).getSlide();
            ((com.spire.presentation.ClickHyperlink)(recoveredValue369)).spr_u2013_ = recoveredValue370;
            
            break joinrecoveredValue366;
         }
         }
         com.spire.presentation.Shape[] recoveredValue372 = ((com.spire.presentation.SlidePicture)(this)).spr_u2510__u253F_();
         com.spire.presentation.Shape[] recoveredValue373 = recoveredValue372;
         com.spire.presentation.drawing.GraphicFrame recoveredValue374 = ((com.spire.presentation.SlidePicture)(this)).spr_u246B__u253F_((com.spire.presentation.Shape[])(recoveredValue372));
         com.spire.presentation.drawing.GraphicFrame recoveredValue375 = recoveredValue374;
         float recoveredValue376 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue374)).getLeft();
         float recoveredValue377 = recoveredValue376;
         float recoveredValue378 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue374)).getTop();
         float recoveredValue379 = recoveredValue378;
         float recoveredValue380 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue374)).getWidth();
         float recoveredValue381 = recoveredValue380;
         float recoveredValue382 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue374)).getHeight();
         float recoveredValue383 = recoveredValue382;
         boolean recoveredValue384 = java.lang.Float.isNaN((float)(recoveredValue377));
         if ((recoveredValue384 ? 1 : 0) != 0) {
            return;
         } else {
            boolean recoveredValue385 = java.lang.Float.isNaN((float)(recoveredValue379));
            if ((recoveredValue385 ? 1 : 0) != 0) {
               return;
            } else {
               boolean recoveredValue386 = java.lang.Float.isNaN((float)(recoveredValue381));
               if ((recoveredValue386 ? 1 : 0) != 0) {
                  return;
               } else {
                  boolean recoveredValue387 = java.lang.Float.isNaN((float)(recoveredValue383));
                  if (!((recoveredValue387 ? 1 : 0) == 0)) {
                     return;
                  }
                  com.spire.presentation.ActiveSlide recoveredValue388 = ((com.spire.presentation.SlidePicture)(this)).getSlide();
                  com.spire.presentation.packages.sprrbca recoveredValue389 = ((com.spire.presentation.ActiveSlide)(recoveredValue388)).spr_u222F__u2026_();
                  com.spire.presentation.SlideSize recoveredValue390 = ((com.spire.presentation.packages.sprrbca)(recoveredValue389)).spr_u2539__u2589_();
                  com.spire.presentation.SlideSize recoveredValue391 = recoveredValue390;
                  com.spire.presentation.packages.sprgeja recoveredValue397 = new com.spire.presentation.packages.sprgeja((float)(0.0F), (float)(0.0F), (float)(((float)((((com.spire.presentation.SlideSize)(recoveredValue391)).spr_u203C_)))), (float)(((float)((((com.spire.presentation.SlideSize)(recoveredValue391)).spr_u201C_)))));
                  com.spire.presentation.packages.sprgeja recoveredValue399 = new com.spire.presentation.packages.sprgeja((float)(recoveredValue377), (float)(recoveredValue379), (float)(recoveredValue381), (float)(recoveredValue383));
                  float recoveredValue400 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue375)).getRotation();
                  boolean recoveredValue401 = ((com.spire.presentation.SlidePicture)(this)).spr_u2543__u3028_((com.spire.presentation.packages.sprgeja)(recoveredValue397), (com.spire.presentation.packages.sprgeja)(recoveredValue399), (float)(recoveredValue400));
                  if (!((recoveredValue401 ? 1 : 0) != 0)) {
                     return;
                  }
                  com.spire.presentation.packages.sprqgp recoveredValue402 = com.spire.presentation.SlidePicture.spr_u25A2__u253F_((com.spire.presentation.drawing.GraphicFrame)(recoveredValue375));
                  ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u2523__u250B_((com.spire.presentation.packages.sprqgp)(recoveredValue402));
                  com.spire.presentation.packages.sprepr recoveredValue403 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprepr recoveredValue404 = recoveredValue403;
                  com.spire.presentation.ShapeType recoveredValue405 = ((com.spire.presentation.packages.sprepr)(recoveredValue403)).spr_u2584__u253D_();
                  com.spire.presentation.ShapeType recoveredValue406 = com.spire.presentation.ShapeType.NONE;
                  if (((java.lang.Object)(recoveredValue405)) != ((java.lang.Object)(recoveredValue406))) {
                     com.spire.presentation.packages.sprneca[] recoveredValue407 = ((com.spire.presentation.packages.sprepr)(recoveredValue404)).spr_u258D__u253E_((com.spire.presentation.Shape)(this), (float)(recoveredValue377), (float)(recoveredValue379), (float)(recoveredValue381), (float)(recoveredValue383));
                     com.spire.presentation.packages.sprneca[] recoveredValue408 = recoveredValue407;
                     com.spire.presentation.drawing.EffectDag recoveredValue409 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                     com.spire.presentation.drawing.OuterShadowEffect recoveredValue410 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue409)).getOuterShadowEffect();
                     joinrecoveredValue411: {
               if (recoveredValue410 == null) {
                        
                        break joinrecoveredValue411;
                     } else {
                        this.spr_u2508__u3028_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprepr)(recoveredValue404), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue375), (com.spire.presentation.Shape[])(recoveredValue373));
                        
                        break joinrecoveredValue411;
                     }
                     }
                     com.spire.presentation.drawing.FillFormat recoveredValue414 = ((com.spire.presentation.SlidePicture)(this)).getFill();
                     ((com.spire.presentation.SlidePicture)(this)).spr_u00B6__u2540_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(recoveredValue408), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue375), (com.spire.presentation.packages.sprefa)(recoveredValue414), (com.spire.presentation.Shape[])(recoveredValue373));
                     com.spire.presentation.drawing.PictureFillFormat recoveredValue415 = ((com.spire.presentation.SlidePicture)(this)).getPictureFill();
                     ((com.spire.presentation.SlidePicture)(this)).spr_u00B6__u2540_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(recoveredValue408), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue375), (com.spire.presentation.packages.sprefa)(recoveredValue415), (com.spire.presentation.Shape[])(recoveredValue373));
                     com.spire.presentation.packages.sprqgp recoveredValue416 = ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u203B__u2122_();
                     com.spire.presentation.packages.sprneca recoveredValue417 = recoveredValue408[0];
                     com.spire.presentation.packages.sprdrja recoveredValue418 = ((com.spire.presentation.packages.sprneca)(recoveredValue417)).spr_u201D_;
                     com.spire.presentation.packages.sprmgba recoveredValue419 = ((com.spire.presentation.SlidePicture)(this)).spr_u232B__u2540_((com.spire.presentation.drawing.GraphicFrame)(recoveredValue375), (com.spire.presentation.packages.sprqgp)(recoveredValue416), (com.spire.presentation.packages.sprdrja)(recoveredValue418), (com.spire.presentation.Shape[])(recoveredValue373), (com.spire.presentation.packages.spraeca)(arg1));
                     com.spire.presentation.packages.sprmgba recoveredValue420 = recoveredValue419;
                     double recoveredValue421 = ((com.spire.presentation.packages.sprmgba)(recoveredValue419)).spr_u222B__u00AC_();
                     int recoveredValue422 = (recoveredValue421 > 4.0D ? 1 : recoveredValue421 == 4.0D ? 0 : -1);
                     com.spire.presentation.packages.sprneca[] recoveredValue444;
                     joinrecoveredValue423: {
               if (recoveredValue422 < 0) {
                        com.spire.presentation.packages.sprneca[] recoveredValue424 = ((com.spire.presentation.packages.sprepr)(recoveredValue404)).spr_u258D__u253E_((com.spire.presentation.Shape)(this), (float)(recoveredValue377), (float)(recoveredValue379), (float)(recoveredValue381), (float)(recoveredValue383));
                        com.spire.presentation.packages.sprneca[] recoveredValue425 = recoveredValue424;
                        recoveredValue444 = (com.spire.presentation.packages.sprneca[])(recoveredValue425);
                        break joinrecoveredValue423;
                     } else {
                        double recoveredValue427 = ((com.spire.presentation.packages.sprmgba)(recoveredValue420)).spr_u222B__u00AC_();
                        float recoveredValue428 = (float)(recoveredValue427);
                        float recoveredValue429 = (recoveredValue428 / 2.0F);
                        float recoveredValue430 = (recoveredValue377 - recoveredValue429);
                        double recoveredValue431 = ((com.spire.presentation.packages.sprmgba)(recoveredValue420)).spr_u222B__u00AC_();
                        float recoveredValue432 = (float)(recoveredValue431);
                        float recoveredValue433 = (recoveredValue432 / 2.0F);
                        float recoveredValue434 = (recoveredValue379 - recoveredValue433);
                        double recoveredValue435 = ((com.spire.presentation.packages.sprmgba)(recoveredValue420)).spr_u222B__u00AC_();
                        float recoveredValue436 = (float)(recoveredValue435);
                        float recoveredValue437 = (recoveredValue381 + recoveredValue436);
                        double recoveredValue438 = ((com.spire.presentation.packages.sprmgba)(recoveredValue420)).spr_u222B__u00AC_();
                        float recoveredValue439 = (float)(recoveredValue438);
                        float recoveredValue440 = (recoveredValue383 + recoveredValue439);
                        com.spire.presentation.packages.sprneca[] recoveredValue441 = ((com.spire.presentation.packages.sprepr)(recoveredValue404)).spr_u258D__u253E_((com.spire.presentation.Shape)(this), (float)(recoveredValue430), (float)(recoveredValue434), (float)(recoveredValue437), (float)(recoveredValue440));
                        com.spire.presentation.packages.sprneca[] recoveredValue442 = recoveredValue441;
                        recoveredValue444 = (com.spire.presentation.packages.sprneca[])(recoveredValue442);
                        break joinrecoveredValue423;
                     }
                     }
                     ((com.spire.presentation.SlidePicture)(this)).spr_u232D__u253F_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(recoveredValue444), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue375), (com.spire.presentation.Shape[])(recoveredValue373));
                     com.spire.presentation.drawing.EffectDag recoveredValue445 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                     com.spire.presentation.drawing.ReflectionEffect recoveredValue446 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue445)).getReflectionEffect();
                     joinrecoveredValue447: {
               if (recoveredValue446 == null) {
                        
                        break joinrecoveredValue447;
                     } else {
                        com.spire.presentation.packages.sprvkja recoveredValue454 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)((((com.spire.presentation.drawing.IImageData)((((com.spire.presentation.PictureShape)((((com.spire.presentation.drawing.PictureFillFormat)((((com.spire.presentation.SlidePicture)(this)).getPictureFill()))).getPicture()))).getEmbedImage()))).spr_u2578__u00AE_())));
                        com.spire.presentation.packages.sprvkja recoveredValue455 = recoveredValue454;
                        com.spire.presentation.packages.sprvkja recoveredValue461 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)(recoveredValue455), (com.spire.presentation.packages.sprlfja)((new com.spire.presentation.packages.sprlfja((int)(((int)(recoveredValue381))), (int)(((int)(recoveredValue383)))))));
                        com.spire.presentation.packages.sprvkja recoveredValue462 = recoveredValue461;
                        com.spire.presentation.drawing.EffectDag recoveredValue463 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                        com.spire.presentation.drawing.ReflectionEffect recoveredValue464 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue463)).getReflectionEffect();
                        com.spire.presentation.drawing.EffectDag recoveredValue465 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                        com.spire.presentation.drawing.ReflectionEffect recoveredValue466 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue465)).getReflectionEffect();
                        com.spire.presentation.packages.sprvkja recoveredValue467 = ((com.spire.presentation.drawing.ReflectionEffect)(recoveredValue464)).spr_u222D__u253A_((com.spire.presentation.packages.sprvkja)(recoveredValue462), (com.spire.presentation.drawing.ReflectionEffect)(recoveredValue466));
                        com.spire.presentation.packages.sprvkja recoveredValue468 = recoveredValue467;
                        int recoveredValue469 = java.lang.Math.round((float)(recoveredValue379));
                        int recoveredValue470 = java.lang.Math.round((float)(recoveredValue383));
                        int recoveredValue471 = (recoveredValue469 + recoveredValue470);
                        com.spire.presentation.drawing.EffectDag recoveredValue472 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                        com.spire.presentation.drawing.ReflectionEffect recoveredValue473 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue472)).getReflectionEffect();
                        double recoveredValue474 = ((com.spire.presentation.drawing.ReflectionEffect)(recoveredValue473)).getDistance();
                        long recoveredValue475 = java.lang.Math.round((double)(recoveredValue474));
                        int recoveredValue476 = (int)(recoveredValue475);
                        int recoveredValue477 = (recoveredValue471 + recoveredValue476);
                        int recoveredValue478 = recoveredValue477;
                        com.spire.presentation.ShapeType recoveredValue479 = ((com.spire.presentation.SlidePicture)(this)).getShapeType();
                        com.spire.presentation.ShapeType recoveredValue480 = com.spire.presentation.ShapeType.ROUND_CORNER_RECTANGLE;
                        com.spire.presentation.packages.sprvkja recoveredValue498;
                        joinrecoveredValue481: {
                  if (((java.lang.Object)(recoveredValue479)) != ((java.lang.Object)(recoveredValue480))) {
                           recoveredValue498 = (com.spire.presentation.packages.sprvkja)(recoveredValue468);
                           break joinrecoveredValue481;
                        } else {
                           com.spire.presentation.collections.ShapeAdjustCollection recoveredValue483 = ((com.spire.presentation.SlidePicture)(this)).getAdjustments();
                           com.spire.presentation.ShapeAdjust recoveredValue484 = ((com.spire.presentation.collections.ShapeAdjustCollection)(recoveredValue483)).get((int)(0));
                           long recoveredValue485 = ((com.spire.presentation.ShapeAdjust)(recoveredValue484)).spr_u2506__u2544_();
                           long recoveredValue486 = recoveredValue485;
                           com.spire.presentation.packages.sprvkja recoveredValue490 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)((com.spire.presentation.SlidePicture.spr_u250A__u3028_((com.spire.presentation.packages.sprgmja)(recoveredValue468), (com.spire.presentation.packages.sprcfca)((com.spire.presentation.packages.sprcfca.spr_u203C_)), (long)(recoveredValue486)))));
                           com.spire.presentation.packages.sprvkja recoveredValue491 = recoveredValue490;
                           com.spire.presentation.packages.sprvkja recoveredValue495 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)((com.spire.presentation.SlidePicture.spr_u250A__u3028_((com.spire.presentation.packages.sprgmja)(recoveredValue491), (com.spire.presentation.packages.sprcfca)((com.spire.presentation.packages.sprcfca.spr_u2026_)), (long)(recoveredValue486)))));
                           com.spire.presentation.packages.sprvkja recoveredValue496 = recoveredValue495;
                           recoveredValue498 = (com.spire.presentation.packages.sprvkja)(recoveredValue496);
                           break joinrecoveredValue481;
                        }
                        }
                        int recoveredValue499 = java.lang.Math.round((float)(recoveredValue377));
                        ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u2541__u25A0_((com.spire.presentation.packages.sprvkja)(recoveredValue498), (int)(recoveredValue499), (int)(recoveredValue478));
                        
                        break joinrecoveredValue447;
                     }
                     }
                     com.spire.presentation.ClickHyperlink recoveredValue501 = ((com.spire.presentation.SlidePicture)(this)).getClick();
                     joinrecoveredValue502: {
               if (recoveredValue501 == null) {
                        
                        break joinrecoveredValue502;
                     } else {
                        ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u253F__u25A1_();
                        
                        break joinrecoveredValue502;
                     }
                     }
                     return;
                  } else {
                     int recoveredValue505 = 0;
                     com.spire.presentation.packages.sprepr recoveredValue506 = (com.spire.presentation.packages.sprepr)(recoveredValue404);
                     int recoveredValue507 = (int)(recoveredValue505);
                     int recoveredValue508 = (int)(0);
                     looprecoveredValue509: while (true) {
                        int recoveredValue510 = recoveredValue373.length;
                        if (recoveredValue508 >= recoveredValue510) {
                           com.spire.presentation.packages.sprneca[] recoveredValue511 = ((com.spire.presentation.packages.sprepr)(recoveredValue506)).spr_u258D__u253E_((com.spire.presentation.Shape)(this), (float)(recoveredValue377), (float)(recoveredValue379), (float)(recoveredValue381), (float)(recoveredValue383));
                           com.spire.presentation.packages.sprneca[] recoveredValue512 = recoveredValue511;
                           com.spire.presentation.drawing.EffectDag recoveredValue513 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                           com.spire.presentation.drawing.OuterShadowEffect recoveredValue514 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue513)).getOuterShadowEffect();
                           joinrecoveredValue515: {
                     if (recoveredValue514 == null) {
                              
                              break joinrecoveredValue515;
                           } else {
                              this.spr_u2508__u3028_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprepr)(recoveredValue506), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue375), (com.spire.presentation.Shape[])(recoveredValue373));
                              
                              break joinrecoveredValue515;
                           }
                           }
                           com.spire.presentation.drawing.FillFormat recoveredValue518 = ((com.spire.presentation.SlidePicture)(this)).getFill();
                           ((com.spire.presentation.SlidePicture)(this)).spr_u00B6__u2540_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(recoveredValue512), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue375), (com.spire.presentation.packages.sprefa)(recoveredValue518), (com.spire.presentation.Shape[])(recoveredValue373));
                           com.spire.presentation.drawing.PictureFillFormat recoveredValue519 = ((com.spire.presentation.SlidePicture)(this)).getPictureFill();
                           ((com.spire.presentation.SlidePicture)(this)).spr_u00B6__u2540_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(recoveredValue512), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue375), (com.spire.presentation.packages.sprefa)(recoveredValue519), (com.spire.presentation.Shape[])(recoveredValue373));
                           com.spire.presentation.packages.sprqgp recoveredValue520 = ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u203B__u2122_();
                           com.spire.presentation.packages.sprneca recoveredValue521 = recoveredValue512[0];
                           com.spire.presentation.packages.sprdrja recoveredValue522 = ((com.spire.presentation.packages.sprneca)(recoveredValue521)).spr_u201D_;
                           com.spire.presentation.packages.sprmgba recoveredValue523 = ((com.spire.presentation.SlidePicture)(this)).spr_u232B__u2540_((com.spire.presentation.drawing.GraphicFrame)(recoveredValue375), (com.spire.presentation.packages.sprqgp)(recoveredValue520), (com.spire.presentation.packages.sprdrja)(recoveredValue522), (com.spire.presentation.Shape[])(recoveredValue373), (com.spire.presentation.packages.spraeca)(arg1));
                           com.spire.presentation.packages.sprmgba recoveredValue524 = recoveredValue523;
                           double recoveredValue525 = ((com.spire.presentation.packages.sprmgba)(recoveredValue523)).spr_u222B__u00AC_();
                           int recoveredValue526 = (recoveredValue525 > 4.0D ? 1 : recoveredValue525 == 4.0D ? 0 : -1);
                           com.spire.presentation.packages.sprneca[] recoveredValue548;
                           joinrecoveredValue527: {
                     if (recoveredValue526 < 0) {
                              com.spire.presentation.packages.sprneca[] recoveredValue528 = ((com.spire.presentation.packages.sprepr)(recoveredValue506)).spr_u258D__u253E_((com.spire.presentation.Shape)(this), (float)(recoveredValue377), (float)(recoveredValue379), (float)(recoveredValue381), (float)(recoveredValue383));
                              com.spire.presentation.packages.sprneca[] recoveredValue529 = recoveredValue528;
                              recoveredValue548 = (com.spire.presentation.packages.sprneca[])(recoveredValue529);
                              break joinrecoveredValue527;
                           } else {
                              double recoveredValue531 = ((com.spire.presentation.packages.sprmgba)(recoveredValue524)).spr_u222B__u00AC_();
                              float recoveredValue532 = (float)(recoveredValue531);
                              float recoveredValue533 = (recoveredValue532 / 2.0F);
                              float recoveredValue534 = (recoveredValue377 - recoveredValue533);
                              double recoveredValue535 = ((com.spire.presentation.packages.sprmgba)(recoveredValue524)).spr_u222B__u00AC_();
                              float recoveredValue536 = (float)(recoveredValue535);
                              float recoveredValue537 = (recoveredValue536 / 2.0F);
                              float recoveredValue538 = (recoveredValue379 - recoveredValue537);
                              double recoveredValue539 = ((com.spire.presentation.packages.sprmgba)(recoveredValue524)).spr_u222B__u00AC_();
                              float recoveredValue540 = (float)(recoveredValue539);
                              float recoveredValue541 = (recoveredValue381 + recoveredValue540);
                              double recoveredValue542 = ((com.spire.presentation.packages.sprmgba)(recoveredValue524)).spr_u222B__u00AC_();
                              float recoveredValue543 = (float)(recoveredValue542);
                              float recoveredValue544 = (recoveredValue383 + recoveredValue543);
                              com.spire.presentation.packages.sprneca[] recoveredValue545 = ((com.spire.presentation.packages.sprepr)(recoveredValue506)).spr_u258D__u253E_((com.spire.presentation.Shape)(this), (float)(recoveredValue534), (float)(recoveredValue538), (float)(recoveredValue541), (float)(recoveredValue544));
                              com.spire.presentation.packages.sprneca[] recoveredValue546 = recoveredValue545;
                              recoveredValue548 = (com.spire.presentation.packages.sprneca[])(recoveredValue546);
                              break joinrecoveredValue527;
                           }
                           }
                           ((com.spire.presentation.SlidePicture)(this)).spr_u232D__u253F_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(recoveredValue548), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue375), (com.spire.presentation.Shape[])(recoveredValue373));
                           com.spire.presentation.drawing.EffectDag recoveredValue549 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                           com.spire.presentation.drawing.ReflectionEffect recoveredValue550 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue549)).getReflectionEffect();
                           joinrecoveredValue551: {
                     if (recoveredValue550 == null) {
                              
                              break joinrecoveredValue551;
                           } else {
                              com.spire.presentation.packages.sprvkja recoveredValue558 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)((((com.spire.presentation.drawing.IImageData)((((com.spire.presentation.PictureShape)((((com.spire.presentation.drawing.PictureFillFormat)((((com.spire.presentation.SlidePicture)(this)).getPictureFill()))).getPicture()))).getEmbedImage()))).spr_u2578__u00AE_())));
                              com.spire.presentation.packages.sprvkja recoveredValue559 = recoveredValue558;
                              com.spire.presentation.packages.sprvkja recoveredValue565 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)(recoveredValue559), (com.spire.presentation.packages.sprlfja)((new com.spire.presentation.packages.sprlfja((int)(((int)(recoveredValue381))), (int)(((int)(recoveredValue383)))))));
                              com.spire.presentation.packages.sprvkja recoveredValue566 = recoveredValue565;
                              com.spire.presentation.drawing.EffectDag recoveredValue567 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                              com.spire.presentation.drawing.ReflectionEffect recoveredValue568 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue567)).getReflectionEffect();
                              com.spire.presentation.drawing.EffectDag recoveredValue569 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                              com.spire.presentation.drawing.ReflectionEffect recoveredValue570 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue569)).getReflectionEffect();
                              com.spire.presentation.packages.sprvkja recoveredValue571 = ((com.spire.presentation.drawing.ReflectionEffect)(recoveredValue568)).spr_u222D__u253A_((com.spire.presentation.packages.sprvkja)(recoveredValue566), (com.spire.presentation.drawing.ReflectionEffect)(recoveredValue570));
                              com.spire.presentation.packages.sprvkja recoveredValue572 = recoveredValue571;
                              int recoveredValue573 = java.lang.Math.round((float)(recoveredValue379));
                              int recoveredValue574 = java.lang.Math.round((float)(recoveredValue383));
                              int recoveredValue575 = (recoveredValue573 + recoveredValue574);
                              com.spire.presentation.drawing.EffectDag recoveredValue576 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                              com.spire.presentation.drawing.ReflectionEffect recoveredValue577 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue576)).getReflectionEffect();
                              double recoveredValue578 = ((com.spire.presentation.drawing.ReflectionEffect)(recoveredValue577)).getDistance();
                              long recoveredValue579 = java.lang.Math.round((double)(recoveredValue578));
                              int recoveredValue580 = (int)(recoveredValue579);
                              int recoveredValue581 = (recoveredValue575 + recoveredValue580);
                              int recoveredValue582 = recoveredValue581;
                              com.spire.presentation.ShapeType recoveredValue583 = ((com.spire.presentation.SlidePicture)(this)).getShapeType();
                              com.spire.presentation.ShapeType recoveredValue584 = com.spire.presentation.ShapeType.ROUND_CORNER_RECTANGLE;
                              com.spire.presentation.packages.sprvkja recoveredValue602;
                              joinrecoveredValue585: {
                        if (((java.lang.Object)(recoveredValue583)) != ((java.lang.Object)(recoveredValue584))) {
                                 recoveredValue602 = (com.spire.presentation.packages.sprvkja)(recoveredValue572);
                                 break joinrecoveredValue585;
                              } else {
                                 com.spire.presentation.collections.ShapeAdjustCollection recoveredValue587 = ((com.spire.presentation.SlidePicture)(this)).getAdjustments();
                                 com.spire.presentation.ShapeAdjust recoveredValue588 = ((com.spire.presentation.collections.ShapeAdjustCollection)(recoveredValue587)).get((int)(0));
                                 long recoveredValue589 = ((com.spire.presentation.ShapeAdjust)(recoveredValue588)).spr_u2506__u2544_();
                                 long recoveredValue590 = recoveredValue589;
                                 com.spire.presentation.packages.sprvkja recoveredValue594 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)((com.spire.presentation.SlidePicture.spr_u250A__u3028_((com.spire.presentation.packages.sprgmja)(recoveredValue572), (com.spire.presentation.packages.sprcfca)((com.spire.presentation.packages.sprcfca.spr_u203C_)), (long)(recoveredValue590)))));
                                 com.spire.presentation.packages.sprvkja recoveredValue595 = recoveredValue594;
                                 com.spire.presentation.packages.sprvkja recoveredValue599 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)((com.spire.presentation.SlidePicture.spr_u250A__u3028_((com.spire.presentation.packages.sprgmja)(recoveredValue595), (com.spire.presentation.packages.sprcfca)((com.spire.presentation.packages.sprcfca.spr_u2026_)), (long)(recoveredValue590)))));
                                 com.spire.presentation.packages.sprvkja recoveredValue600 = recoveredValue599;
                                 recoveredValue602 = (com.spire.presentation.packages.sprvkja)(recoveredValue600);
                                 break joinrecoveredValue585;
                              }
                              }
                              int recoveredValue603 = java.lang.Math.round((float)(recoveredValue377));
                              ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u2541__u25A0_((com.spire.presentation.packages.sprvkja)(recoveredValue602), (int)(recoveredValue603), (int)(recoveredValue582));
                              
                              break joinrecoveredValue551;
                           }
                           }
                           com.spire.presentation.ClickHyperlink recoveredValue605 = ((com.spire.presentation.SlidePicture)(this)).getClick();
                           joinrecoveredValue606: {
                     if (recoveredValue605 == null) {
                              
                              break joinrecoveredValue606;
                           } else {
                              ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u253F__u25A1_();
                              
                              break joinrecoveredValue606;
                           }
                           }
                           return;
                        } else {
                           com.spire.presentation.Shape recoveredValue609 = recoveredValue373[recoveredValue507];
                           java.lang.Class recoveredValue610 = com.spire.presentation.ShapeNode.class;
                           java.lang.Object recoveredValue611 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue609), (java.lang.Class)(recoveredValue610));
                           com.spire.presentation.ShapeNode recoveredValue612 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue611));
                           com.spire.presentation.ShapeNode recoveredValue613 = recoveredValue612;
                           if (recoveredValue612 == null) {
                              int recoveredValue614 = recoveredValue507 + (1);
                              com.spire.presentation.packages.sprepr recoveredValue615 = (com.spire.presentation.packages.sprepr)(recoveredValue506);
                              int recoveredValue616 = (int)(recoveredValue614);
                              int recoveredValue617 = (int)(recoveredValue614);
                              recoveredValue506 = recoveredValue615;
                              recoveredValue507 = recoveredValue616;
                              recoveredValue508 = recoveredValue617;
                              continue looprecoveredValue509;
                           } else {
                              com.spire.presentation.packages.sprepr recoveredValue618 = ((com.spire.presentation.ShapeNode)(recoveredValue613)).spr_u2031_;
                              com.spire.presentation.ShapeType recoveredValue619 = ((com.spire.presentation.packages.sprepr)(recoveredValue618)).spr_u2584__u253D_();
                              com.spire.presentation.ShapeType recoveredValue620 = com.spire.presentation.ShapeType.NONE;
                              if (((java.lang.Object)(recoveredValue619)) == ((java.lang.Object)(recoveredValue620))) {
                                 int recoveredValue621 = recoveredValue507 + (1);
                                 com.spire.presentation.packages.sprepr recoveredValue622 = (com.spire.presentation.packages.sprepr)(recoveredValue506);
                                 int recoveredValue623 = (int)(recoveredValue621);
                                 int recoveredValue624 = (int)(recoveredValue621);
                                 recoveredValue506 = recoveredValue622;
                                 recoveredValue507 = recoveredValue623;
                                 recoveredValue508 = recoveredValue624;
                                 continue looprecoveredValue509;
                              } else {
                                 com.spire.presentation.packages.sprepr recoveredValue625 = ((com.spire.presentation.ShapeNode)(recoveredValue613)).spr_u2031_;
                                 com.spire.presentation.packages.sprepr recoveredValue626 = recoveredValue625;
                                 com.spire.presentation.packages.sprneca[] recoveredValue627 = ((com.spire.presentation.packages.sprepr)(recoveredValue625)).spr_u258D__u253E_((com.spire.presentation.Shape)(this), (float)(recoveredValue377), (float)(recoveredValue379), (float)(recoveredValue381), (float)(recoveredValue383));
                                 com.spire.presentation.packages.sprneca[] recoveredValue628 = recoveredValue627;
                                 com.spire.presentation.drawing.EffectDag recoveredValue629 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                                 com.spire.presentation.drawing.OuterShadowEffect recoveredValue630 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue629)).getOuterShadowEffect();
                                 joinrecoveredValue631: {
                           if (recoveredValue630 == null) {
                                    
                                    break joinrecoveredValue631;
                                 } else {
                                    this.spr_u2508__u3028_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprepr)(recoveredValue626), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue375), (com.spire.presentation.Shape[])(recoveredValue373));
                                    
                                    break joinrecoveredValue631;
                                 }
                                 }
                                 com.spire.presentation.drawing.FillFormat recoveredValue634 = ((com.spire.presentation.SlidePicture)(this)).getFill();
                                 ((com.spire.presentation.SlidePicture)(this)).spr_u00B6__u2540_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(recoveredValue628), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue375), (com.spire.presentation.packages.sprefa)(recoveredValue634), (com.spire.presentation.Shape[])(recoveredValue373));
                                 com.spire.presentation.drawing.PictureFillFormat recoveredValue635 = ((com.spire.presentation.SlidePicture)(this)).getPictureFill();
                                 ((com.spire.presentation.SlidePicture)(this)).spr_u00B6__u2540_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(recoveredValue628), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue375), (com.spire.presentation.packages.sprefa)(recoveredValue635), (com.spire.presentation.Shape[])(recoveredValue373));
                                 com.spire.presentation.packages.sprqgp recoveredValue636 = ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u203B__u2122_();
                                 com.spire.presentation.packages.sprneca recoveredValue637 = recoveredValue628[0];
                                 com.spire.presentation.packages.sprdrja recoveredValue638 = ((com.spire.presentation.packages.sprneca)(recoveredValue637)).spr_u201D_;
                                 com.spire.presentation.packages.sprmgba recoveredValue639 = ((com.spire.presentation.SlidePicture)(this)).spr_u232B__u2540_((com.spire.presentation.drawing.GraphicFrame)(recoveredValue375), (com.spire.presentation.packages.sprqgp)(recoveredValue636), (com.spire.presentation.packages.sprdrja)(recoveredValue638), (com.spire.presentation.Shape[])(recoveredValue373), (com.spire.presentation.packages.spraeca)(arg1));
                                 com.spire.presentation.packages.sprmgba recoveredValue640 = recoveredValue639;
                                 double recoveredValue641 = ((com.spire.presentation.packages.sprmgba)(recoveredValue639)).spr_u222B__u00AC_();
                                 int recoveredValue642 = (recoveredValue641 > 4.0D ? 1 : recoveredValue641 == 4.0D ? 0 : -1);
                                 com.spire.presentation.packages.sprneca[] recoveredValue664;
                                 joinrecoveredValue643: {
                           if (recoveredValue642 < 0) {
                                    com.spire.presentation.packages.sprneca[] recoveredValue644 = ((com.spire.presentation.packages.sprepr)(recoveredValue626)).spr_u258D__u253E_((com.spire.presentation.Shape)(this), (float)(recoveredValue377), (float)(recoveredValue379), (float)(recoveredValue381), (float)(recoveredValue383));
                                    com.spire.presentation.packages.sprneca[] recoveredValue645 = recoveredValue644;
                                    recoveredValue664 = (com.spire.presentation.packages.sprneca[])(recoveredValue645);
                                    break joinrecoveredValue643;
                                 } else {
                                    double recoveredValue647 = ((com.spire.presentation.packages.sprmgba)(recoveredValue640)).spr_u222B__u00AC_();
                                    float recoveredValue648 = (float)(recoveredValue647);
                                    float recoveredValue649 = (recoveredValue648 / 2.0F);
                                    float recoveredValue650 = (recoveredValue377 - recoveredValue649);
                                    double recoveredValue651 = ((com.spire.presentation.packages.sprmgba)(recoveredValue640)).spr_u222B__u00AC_();
                                    float recoveredValue652 = (float)(recoveredValue651);
                                    float recoveredValue653 = (recoveredValue652 / 2.0F);
                                    float recoveredValue654 = (recoveredValue379 - recoveredValue653);
                                    double recoveredValue655 = ((com.spire.presentation.packages.sprmgba)(recoveredValue640)).spr_u222B__u00AC_();
                                    float recoveredValue656 = (float)(recoveredValue655);
                                    float recoveredValue657 = (recoveredValue381 + recoveredValue656);
                                    double recoveredValue658 = ((com.spire.presentation.packages.sprmgba)(recoveredValue640)).spr_u222B__u00AC_();
                                    float recoveredValue659 = (float)(recoveredValue658);
                                    float recoveredValue660 = (recoveredValue383 + recoveredValue659);
                                    com.spire.presentation.packages.sprneca[] recoveredValue661 = ((com.spire.presentation.packages.sprepr)(recoveredValue626)).spr_u258D__u253E_((com.spire.presentation.Shape)(this), (float)(recoveredValue650), (float)(recoveredValue654), (float)(recoveredValue657), (float)(recoveredValue660));
                                    com.spire.presentation.packages.sprneca[] recoveredValue662 = recoveredValue661;
                                    recoveredValue664 = (com.spire.presentation.packages.sprneca[])(recoveredValue662);
                                    break joinrecoveredValue643;
                                 }
                                 }
                                 ((com.spire.presentation.SlidePicture)(this)).spr_u232D__u253F_((com.spire.presentation.packages.sprdtz)(arg0), (com.spire.presentation.packages.spraeca)(arg1), (com.spire.presentation.packages.sprneca[])(recoveredValue664), (com.spire.presentation.drawing.GraphicFrame)(recoveredValue375), (com.spire.presentation.Shape[])(recoveredValue373));
                                 com.spire.presentation.drawing.EffectDag recoveredValue665 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                                 com.spire.presentation.drawing.ReflectionEffect recoveredValue666 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue665)).getReflectionEffect();
                                 joinrecoveredValue667: {
                           if (recoveredValue666 == null) {
                                    
                                    break joinrecoveredValue667;
                                 } else {
                                    com.spire.presentation.packages.sprvkja recoveredValue674 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)((((com.spire.presentation.drawing.IImageData)((((com.spire.presentation.PictureShape)((((com.spire.presentation.drawing.PictureFillFormat)((((com.spire.presentation.SlidePicture)(this)).getPictureFill()))).getPicture()))).getEmbedImage()))).spr_u2578__u00AE_())));
                                    com.spire.presentation.packages.sprvkja recoveredValue675 = recoveredValue674;
                                    com.spire.presentation.packages.sprvkja recoveredValue681 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)(recoveredValue675), (com.spire.presentation.packages.sprlfja)((new com.spire.presentation.packages.sprlfja((int)(((int)(recoveredValue381))), (int)(((int)(recoveredValue383)))))));
                                    com.spire.presentation.packages.sprvkja recoveredValue682 = recoveredValue681;
                                    com.spire.presentation.drawing.EffectDag recoveredValue683 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                                    com.spire.presentation.drawing.ReflectionEffect recoveredValue684 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue683)).getReflectionEffect();
                                    com.spire.presentation.drawing.EffectDag recoveredValue685 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                                    com.spire.presentation.drawing.ReflectionEffect recoveredValue686 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue685)).getReflectionEffect();
                                    com.spire.presentation.packages.sprvkja recoveredValue687 = ((com.spire.presentation.drawing.ReflectionEffect)(recoveredValue684)).spr_u222D__u253A_((com.spire.presentation.packages.sprvkja)(recoveredValue682), (com.spire.presentation.drawing.ReflectionEffect)(recoveredValue686));
                                    com.spire.presentation.packages.sprvkja recoveredValue688 = recoveredValue687;
                                    int recoveredValue689 = java.lang.Math.round((float)(recoveredValue379));
                                    int recoveredValue690 = java.lang.Math.round((float)(recoveredValue383));
                                    int recoveredValue691 = (recoveredValue689 + recoveredValue690);
                                    com.spire.presentation.drawing.EffectDag recoveredValue692 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                                    com.spire.presentation.drawing.ReflectionEffect recoveredValue693 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue692)).getReflectionEffect();
                                    double recoveredValue694 = ((com.spire.presentation.drawing.ReflectionEffect)(recoveredValue693)).getDistance();
                                    long recoveredValue695 = java.lang.Math.round((double)(recoveredValue694));
                                    int recoveredValue696 = (int)(recoveredValue695);
                                    int recoveredValue697 = (recoveredValue691 + recoveredValue696);
                                    int recoveredValue698 = recoveredValue697;
                                    com.spire.presentation.ShapeType recoveredValue699 = ((com.spire.presentation.SlidePicture)(this)).getShapeType();
                                    com.spire.presentation.ShapeType recoveredValue700 = com.spire.presentation.ShapeType.ROUND_CORNER_RECTANGLE;
                                    com.spire.presentation.packages.sprvkja recoveredValue718;
                                    joinrecoveredValue701: {
                              if (((java.lang.Object)(recoveredValue699)) != ((java.lang.Object)(recoveredValue700))) {
                                       recoveredValue718 = (com.spire.presentation.packages.sprvkja)(recoveredValue688);
                                       break joinrecoveredValue701;
                                    } else {
                                       com.spire.presentation.collections.ShapeAdjustCollection recoveredValue703 = ((com.spire.presentation.SlidePicture)(this)).getAdjustments();
                                       com.spire.presentation.ShapeAdjust recoveredValue704 = ((com.spire.presentation.collections.ShapeAdjustCollection)(recoveredValue703)).get((int)(0));
                                       long recoveredValue705 = ((com.spire.presentation.ShapeAdjust)(recoveredValue704)).spr_u2506__u2544_();
                                       long recoveredValue706 = recoveredValue705;
                                       com.spire.presentation.packages.sprvkja recoveredValue710 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)((com.spire.presentation.SlidePicture.spr_u250A__u3028_((com.spire.presentation.packages.sprgmja)(recoveredValue688), (com.spire.presentation.packages.sprcfca)((com.spire.presentation.packages.sprcfca.spr_u203C_)), (long)(recoveredValue706)))));
                                       com.spire.presentation.packages.sprvkja recoveredValue711 = recoveredValue710;
                                       com.spire.presentation.packages.sprvkja recoveredValue715 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)((com.spire.presentation.SlidePicture.spr_u250A__u3028_((com.spire.presentation.packages.sprgmja)(recoveredValue711), (com.spire.presentation.packages.sprcfca)((com.spire.presentation.packages.sprcfca.spr_u2026_)), (long)(recoveredValue706)))));
                                       com.spire.presentation.packages.sprvkja recoveredValue716 = recoveredValue715;
                                       recoveredValue718 = (com.spire.presentation.packages.sprvkja)(recoveredValue716);
                                       break joinrecoveredValue701;
                                    }
                                    }
                                    int recoveredValue719 = java.lang.Math.round((float)(recoveredValue377));
                                    ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u2541__u25A0_((com.spire.presentation.packages.sprvkja)(recoveredValue718), (int)(recoveredValue719), (int)(recoveredValue698));
                                    
                                    break joinrecoveredValue667;
                                 }
                                 }
                                 com.spire.presentation.ClickHyperlink recoveredValue721 = ((com.spire.presentation.SlidePicture)(this)).getClick();
                                 joinrecoveredValue722: {
                           if (recoveredValue721 == null) {
                                    
                                    break joinrecoveredValue722;
                                 } else {
                                    ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u253F__u25A1_();
                                    
                                    break joinrecoveredValue722;
                                 }
                                 }
                                 return;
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

   public boolean isCropped() {
      return this.spr_u201C_.getSourceRectangle().getHeight() != 1.0F || this.spr_u201C_.getSourceRectangle().getWidth() != 1.0F;
   }

   @Override
   public PictureFrameLockEx getShapeLocking() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u232C__u2540_(com.spire.presentation.packages.sprdpz arg0) throws java.lang.Exception {
      com.spire.presentation.packages.sprhfr recoveredValue0 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
      if (recoveredValue0 != null) {
         java.lang.String recoveredValue1 = "http://schemas.openxmlformats.org/presentationml/2006/main";
         java.lang.String recoveredValue2 = recoveredValue1;
         com.spire.presentation.packages.sprpvy recoveredValue3 = ((com.spire.presentation.SlidePicture)(this)).spr_u2586__u253F_();
         java.lang.String recoveredValue4 = "cNvPicPr";
         com.spire.presentation.packages.sprpvy recoveredValue5 = ((com.spire.presentation.SlidePicture)(this)).spr_u2586__u253F_();
         java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprpvy)(recoveredValue5)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue7 = ((com.spire.presentation.packages.sprpvy)(recoveredValue3)).spr_u2120__u253A_((java.lang.String)(recoveredValue4), (java.lang.String)(recoveredValue6));
         com.spire.presentation.packages.sprhfr recoveredValue8 = recoveredValue7;
         ((com.spire.presentation.packages.sprhfr)(recoveredValue7)).spr_u25A9__u250E_();
         com.spire.presentation.PictureFrameLockEx recoveredValue9 = ((com.spire.presentation.SlidePicture)(this)).spr_u2018_;
         java.lang.String recoveredValue10 = "picLocks";
         java.lang.String recoveredValue11 = "http://schemas.openxmlformats.org/drawingml/2006/main";
         ((com.spire.presentation.PictureFrameLockEx)(recoveredValue9)).spr_u25A6__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue8), (java.lang.String)(recoveredValue10), (java.lang.String)(recoveredValue11));
         com.spire.presentation.drawing.ExtensionList recoveredValue12 = ((com.spire.presentation.SlidePicture)(this)).spr_u2020_;
         ((com.spire.presentation.drawing.ExtensionList)(recoveredValue12)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue8));
         java.lang.String recoveredValue13 = "preferRelativeResize";
         java.lang.String recoveredValue14 = "";
         boolean recoveredValue15 = ((com.spire.presentation.SlidePicture)(this)).spr_u2026_;
         ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u258B__u253A_((java.lang.String)(recoveredValue13), (java.lang.String)(recoveredValue14), (boolean)(recoveredValue15), (boolean)(((1 & 1) != 0)));
         com.spire.presentation.packages.sprhfr recoveredValue16 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
         com.spire.presentation.packages.sprowy recoveredValue17 = (com.spire.presentation.packages.sprowy)((java.lang.Object)(recoveredValue16));
         com.spire.presentation.packages.sprecz recoveredValue18 = ((com.spire.presentation.packages.sprowy)(recoveredValue17)).spr_u2541__u2591_();
         com.spire.presentation.packages.sprecz recoveredValue19 = recoveredValue18;
         com.spire.presentation.packages.sprhfr recoveredValue20 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
         java.lang.String recoveredValue21 = "extLst";
         com.spire.presentation.packages.sprhfr recoveredValue22 = ((com.spire.presentation.packages.sprhfr)(recoveredValue20)).spr_u2120__u253A_((java.lang.String)(recoveredValue21), (java.lang.String)(recoveredValue2));
         com.spire.presentation.packages.sprhfr recoveredValue23 = recoveredValue22;
         com.spire.presentation.packages.sprhfr recoveredValue24 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
         ((com.spire.presentation.packages.sprhfr)(recoveredValue24)).spr_u25A9__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue25 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
         com.spire.presentation.packages.sprpvy recoveredValue26 = ((com.spire.presentation.SlidePicture)(this)).spr_u2586__u253F_();
         com.spire.presentation.packages.sprkgr recoveredValue27 = ((com.spire.presentation.packages.sprhfr)(recoveredValue25)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue26));
         com.spire.presentation.packages.sprhfr recoveredValue28 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
         java.lang.String recoveredValue29 = "blipFill";
         com.spire.presentation.packages.sprhfr recoveredValue30 = ((com.spire.presentation.packages.sprhfr)(recoveredValue28)).spr_u25A1__u253B_((java.lang.String)(recoveredValue29), (java.lang.String)(recoveredValue2));
         com.spire.presentation.packages.sprhfr recoveredValue31 = recoveredValue30;
         com.spire.presentation.drawing.PictureFillFormat recoveredValue32 = ((com.spire.presentation.SlidePicture)(this)).spr_u201C_;
         ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue32)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue31));
         com.spire.presentation.packages.sprhfr recoveredValue33 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
         com.spire.presentation.packages.sprkgr recoveredValue34 = ((com.spire.presentation.packages.sprhfr)(recoveredValue33)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue19));
         ((com.spire.presentation.packages.sprecz)(recoveredValue19)).spr_u25A9__u250E_();
         com.spire.presentation.packages.sprnpz recoveredValue35 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
         java.lang.String recoveredValue36 = "xfrm";
         ((com.spire.presentation.packages.sprnpz)(recoveredValue35)).spr_u2153__u253B_((com.spire.presentation.packages.sprhfr)(recoveredValue19), (java.lang.String)(recoveredValue36));
         com.spire.presentation.packages.sprepr recoveredValue37 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprepr)(recoveredValue37)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue19));
         com.spire.presentation.drawing.FillFormat recoveredValue38 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
         ((com.spire.presentation.drawing.FillFormat)(recoveredValue38)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue19));
         com.spire.presentation.TextLineFormat recoveredValue39 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
         java.lang.String recoveredValue40 = "ln";
         ((com.spire.presentation.TextLineFormat)(recoveredValue39)).spr_u2153__u253B_((com.spire.presentation.packages.sprhfr)(recoveredValue19), (java.lang.String)(recoveredValue40));
         com.spire.presentation.drawing.EffectDag recoveredValue41 = ((com.spire.presentation.Shape)(this)).spr_u203C_;
         ((com.spire.presentation.drawing.EffectDag)(recoveredValue41)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue19));
         com.spire.presentation.drawing.FormatThreeD recoveredValue42 = ((com.spire.presentation.Shape)(this)).spr_u2018_;
         ((com.spire.presentation.drawing.FormatThreeD)(recoveredValue42)).spr_u2512__u253A_((com.spire.presentation.packages.sprhfr)(recoveredValue19), (boolean)(((1 & 1) != 0)));
         com.spire.presentation.drawing.ExtensionList recoveredValue43 = ((com.spire.presentation.SlidePicture)(this)).spr_u201D_;
         ((com.spire.presentation.drawing.ExtensionList)(recoveredValue43)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue19));
         com.spire.presentation.ShapeStyleEx recoveredValue44 = ((com.spire.presentation.ShapeNode)(this)).spr_u203C_;
         if (recoveredValue44 == null) {
            joinrecoveredValue45: {
      if (recoveredValue23 == null) {
               
               break joinrecoveredValue45;
            } else {
               com.spire.presentation.packages.sprhfr recoveredValue47 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
               com.spire.presentation.packages.sprkgr recoveredValue48 = ((com.spire.presentation.packages.sprhfr)(recoveredValue47)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue23));
               
               break joinrecoveredValue45;
            }
            }
            try {
               super.spr_u232C__u2540_((com.spire.presentation.packages.sprdpz)(arg0));
               return;
            } catch (java.lang.Exception recoveredValue50) {
               ((java.lang.Exception)(recoveredValue50)).printStackTrace();
               return;
            }
         } else {
            com.spire.presentation.ShapeStyleEx recoveredValue51 = ((com.spire.presentation.ShapeNode)(this)).spr_u203C_;
            com.spire.presentation.packages.sprhfr recoveredValue52 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
            java.lang.String recoveredValue53 = "style";
            ((com.spire.presentation.ShapeStyleEx)(recoveredValue51)).spr_u25A6__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue52), (java.lang.String)(recoveredValue53), (java.lang.String)(recoveredValue2));
            joinrecoveredValue54: {
      if (recoveredValue23 == null) {
               
               break joinrecoveredValue54;
            } else {
               com.spire.presentation.packages.sprhfr recoveredValue56 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
               com.spire.presentation.packages.sprkgr recoveredValue57 = ((com.spire.presentation.packages.sprhfr)(recoveredValue56)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue23));
               
               break joinrecoveredValue54;
            }
            }
            try {
               super.spr_u232C__u2540_((com.spire.presentation.packages.sprdpz)(arg0));
               return;
            } catch (java.lang.Exception recoveredValue59) {
               ((java.lang.Exception)(recoveredValue59)).printStackTrace();
               return;
            }
         }
      } else {
         com.spire.presentation.packages.sprnxy recoveredValue133;
         tryExitrecoveredValue60: {
   try {
            com.spire.presentation.ActiveSlide recoveredValue61 = ((com.spire.presentation.SlidePicture)(this)).getParent();
            com.spire.presentation.packages.sprnxy recoveredValue62 = ((com.spire.presentation.ActiveSlide)(recoveredValue61)).spr_u203B__u2591_();
            com.spire.presentation.packages.sprnxy recoveredValue63 = recoveredValue62;
            recoveredValue133 = (com.spire.presentation.packages.sprnxy)(recoveredValue63);
            break tryExitrecoveredValue60;
         } catch (java.lang.Exception recoveredValue65) {
            ((java.lang.Exception)(recoveredValue65)).printStackTrace();
            com.spire.presentation.ShapeCollection recoveredValue66 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
            com.spire.presentation.GroupShape recoveredValue67 = ((com.spire.presentation.collections.ShapeList)(recoveredValue66)).spr_u2023_;
            com.spire.presentation.packages.sprhfr recoveredValue68 = ((com.spire.presentation.Shape)(recoveredValue67)).spr_uFE3B_;
            java.lang.String recoveredValue69 = "pic";
            java.lang.String recoveredValue70 = "http://schemas.openxmlformats.org/presentationml/2006/main";
            com.spire.presentation.packages.sprhfr recoveredValue71 = ((com.spire.presentation.packages.sprhfr)(recoveredValue68)).spr_u25A1__u253B_((java.lang.String)(recoveredValue69), (java.lang.String)(recoveredValue70));
            ((com.spire.presentation.Shape)(this)).spr_uFE3B_ = recoveredValue71;
            java.lang.String recoveredValue72 = "nvPicPr";
            java.lang.String recoveredValue73 = "spPr";
            ((com.spire.presentation.SlidePicture)(this)).spr_u2587__u253F_((java.lang.String)(recoveredValue72), (java.lang.String)(recoveredValue73));
            java.lang.String recoveredValue74 = "http://schemas.openxmlformats.org/presentationml/2006/main";
            java.lang.String recoveredValue75 = recoveredValue74;
            com.spire.presentation.packages.sprpvy recoveredValue76 = ((com.spire.presentation.SlidePicture)(this)).spr_u2586__u253F_();
            java.lang.String recoveredValue77 = "cNvPicPr";
            com.spire.presentation.packages.sprpvy recoveredValue78 = ((com.spire.presentation.SlidePicture)(this)).spr_u2586__u253F_();
            java.lang.String recoveredValue79 = ((com.spire.presentation.packages.sprpvy)(recoveredValue78)).spr_u25A0__u250E_();
            com.spire.presentation.packages.sprhfr recoveredValue80 = ((com.spire.presentation.packages.sprpvy)(recoveredValue76)).spr_u2120__u253A_((java.lang.String)(recoveredValue77), (java.lang.String)(recoveredValue79));
            com.spire.presentation.packages.sprhfr recoveredValue81 = recoveredValue80;
            ((com.spire.presentation.packages.sprhfr)(recoveredValue80)).spr_u25A9__u250E_();
            com.spire.presentation.PictureFrameLockEx recoveredValue82 = ((com.spire.presentation.SlidePicture)(this)).spr_u2018_;
            java.lang.String recoveredValue83 = "picLocks";
            java.lang.String recoveredValue84 = "http://schemas.openxmlformats.org/drawingml/2006/main";
            ((com.spire.presentation.PictureFrameLockEx)(recoveredValue82)).spr_u25A6__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue81), (java.lang.String)(recoveredValue83), (java.lang.String)(recoveredValue84));
            com.spire.presentation.drawing.ExtensionList recoveredValue85 = ((com.spire.presentation.SlidePicture)(this)).spr_u2020_;
            ((com.spire.presentation.drawing.ExtensionList)(recoveredValue85)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue81));
            java.lang.String recoveredValue86 = "preferRelativeResize";
            java.lang.String recoveredValue87 = "";
            boolean recoveredValue88 = ((com.spire.presentation.SlidePicture)(this)).spr_u2026_;
            ((com.spire.presentation.packages.sprhfr)(recoveredValue81)).spr_u258B__u253A_((java.lang.String)(recoveredValue86), (java.lang.String)(recoveredValue87), (boolean)(recoveredValue88), (boolean)(((1 & 1) != 0)));
            com.spire.presentation.packages.sprhfr recoveredValue89 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
            com.spire.presentation.packages.sprowy recoveredValue90 = (com.spire.presentation.packages.sprowy)((java.lang.Object)(recoveredValue89));
            com.spire.presentation.packages.sprecz recoveredValue91 = ((com.spire.presentation.packages.sprowy)(recoveredValue90)).spr_u2541__u2591_();
            com.spire.presentation.packages.sprecz recoveredValue92 = recoveredValue91;
            com.spire.presentation.packages.sprhfr recoveredValue93 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
            java.lang.String recoveredValue94 = "extLst";
            com.spire.presentation.packages.sprhfr recoveredValue95 = ((com.spire.presentation.packages.sprhfr)(recoveredValue93)).spr_u2120__u253A_((java.lang.String)(recoveredValue94), (java.lang.String)(recoveredValue75));
            com.spire.presentation.packages.sprhfr recoveredValue96 = recoveredValue95;
            com.spire.presentation.packages.sprhfr recoveredValue97 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
            ((com.spire.presentation.packages.sprhfr)(recoveredValue97)).spr_u25A9__u250E_();
            com.spire.presentation.packages.sprhfr recoveredValue98 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
            com.spire.presentation.packages.sprpvy recoveredValue99 = ((com.spire.presentation.SlidePicture)(this)).spr_u2586__u253F_();
            com.spire.presentation.packages.sprkgr recoveredValue100 = ((com.spire.presentation.packages.sprhfr)(recoveredValue98)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue99));
            com.spire.presentation.packages.sprhfr recoveredValue101 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
            java.lang.String recoveredValue102 = "blipFill";
            com.spire.presentation.packages.sprhfr recoveredValue103 = ((com.spire.presentation.packages.sprhfr)(recoveredValue101)).spr_u25A1__u253B_((java.lang.String)(recoveredValue102), (java.lang.String)(recoveredValue75));
            com.spire.presentation.packages.sprhfr recoveredValue104 = recoveredValue103;
            com.spire.presentation.drawing.PictureFillFormat recoveredValue105 = ((com.spire.presentation.SlidePicture)(this)).spr_u201C_;
            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue105)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue104));
            com.spire.presentation.packages.sprhfr recoveredValue106 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
            com.spire.presentation.packages.sprkgr recoveredValue107 = ((com.spire.presentation.packages.sprhfr)(recoveredValue106)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue92));
            ((com.spire.presentation.packages.sprecz)(recoveredValue92)).spr_u25A9__u250E_();
            com.spire.presentation.packages.sprnpz recoveredValue108 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
            java.lang.String recoveredValue109 = "xfrm";
            ((com.spire.presentation.packages.sprnpz)(recoveredValue108)).spr_u2153__u253B_((com.spire.presentation.packages.sprhfr)(recoveredValue92), (java.lang.String)(recoveredValue109));
            com.spire.presentation.packages.sprepr recoveredValue110 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprepr)(recoveredValue110)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue92));
            com.spire.presentation.drawing.FillFormat recoveredValue111 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
            ((com.spire.presentation.drawing.FillFormat)(recoveredValue111)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue92));
            com.spire.presentation.TextLineFormat recoveredValue112 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
            java.lang.String recoveredValue113 = "ln";
            ((com.spire.presentation.TextLineFormat)(recoveredValue112)).spr_u2153__u253B_((com.spire.presentation.packages.sprhfr)(recoveredValue92), (java.lang.String)(recoveredValue113));
            com.spire.presentation.drawing.EffectDag recoveredValue114 = ((com.spire.presentation.Shape)(this)).spr_u203C_;
            ((com.spire.presentation.drawing.EffectDag)(recoveredValue114)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue92));
            com.spire.presentation.drawing.FormatThreeD recoveredValue115 = ((com.spire.presentation.Shape)(this)).spr_u2018_;
            ((com.spire.presentation.drawing.FormatThreeD)(recoveredValue115)).spr_u2512__u253A_((com.spire.presentation.packages.sprhfr)(recoveredValue92), (boolean)(((1 & 1) != 0)));
            com.spire.presentation.drawing.ExtensionList recoveredValue116 = ((com.spire.presentation.SlidePicture)(this)).spr_u201D_;
            ((com.spire.presentation.drawing.ExtensionList)(recoveredValue116)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue92));
            com.spire.presentation.ShapeStyleEx recoveredValue117 = ((com.spire.presentation.ShapeNode)(this)).spr_u203C_;
            if (recoveredValue117 == null) {
               joinrecoveredValue118: {
         if (recoveredValue96 == null) {
                  
                  break joinrecoveredValue118;
               } else {
                  com.spire.presentation.packages.sprhfr recoveredValue120 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
                  com.spire.presentation.packages.sprkgr recoveredValue121 = ((com.spire.presentation.packages.sprhfr)(recoveredValue120)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue96));
                  
                  break joinrecoveredValue118;
               }
               }
               try {
                  super.spr_u232C__u2540_((com.spire.presentation.packages.sprdpz)(arg0));
                  return;
               } catch (java.lang.Exception recoveredValue123) {
                  ((java.lang.Exception)(recoveredValue123)).printStackTrace();
                  return;
               }
            } else {
               com.spire.presentation.ShapeStyleEx recoveredValue124 = ((com.spire.presentation.ShapeNode)(this)).spr_u203C_;
               com.spire.presentation.packages.sprhfr recoveredValue125 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
               java.lang.String recoveredValue126 = "style";
               ((com.spire.presentation.ShapeStyleEx)(recoveredValue124)).spr_u25A6__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue125), (java.lang.String)(recoveredValue126), (java.lang.String)(recoveredValue75));
               joinrecoveredValue127: {
         if (recoveredValue96 == null) {
                  
                  break joinrecoveredValue127;
               } else {
                  com.spire.presentation.packages.sprhfr recoveredValue129 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
                  com.spire.presentation.packages.sprkgr recoveredValue130 = ((com.spire.presentation.packages.sprhfr)(recoveredValue129)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue96));
                  
                  break joinrecoveredValue127;
               }
               }
               try {
                  super.spr_u232C__u2540_((com.spire.presentation.packages.sprdpz)(arg0));
                  return;
               } catch (java.lang.Exception recoveredValue132) {
                  ((java.lang.Exception)(recoveredValue132)).printStackTrace();
                  return;
               }
            }
         }
         }
         com.spire.presentation.ShapeCollection recoveredValue134 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
         com.spire.presentation.GroupShape recoveredValue135 = ((com.spire.presentation.collections.ShapeList)(recoveredValue134)).spr_u2023_;
         com.spire.presentation.packages.sprhfr recoveredValue136 = ((com.spire.presentation.Shape)(recoveredValue135)).spr_uFE3B_;
         java.lang.String recoveredValue137 = "pic";
         java.lang.String recoveredValue138 = "http://schemas.openxmlformats.org/presentationml/2006/main";
         com.spire.presentation.packages.sprhfr recoveredValue139 = ((com.spire.presentation.packages.sprhfr)(recoveredValue136)).spr_u25A1__u253B_((java.lang.String)(recoveredValue137), (java.lang.String)(recoveredValue138));
         ((com.spire.presentation.Shape)(this)).spr_uFE3B_ = recoveredValue139;
         java.lang.String recoveredValue140 = "nvPicPr";
         java.lang.String recoveredValue141 = "spPr";
         ((com.spire.presentation.SlidePicture)(this)).spr_u2587__u253F_((java.lang.String)(recoveredValue140), (java.lang.String)(recoveredValue141));
         java.lang.String recoveredValue142 = "http://schemas.openxmlformats.org/presentationml/2006/main";
         java.lang.String recoveredValue143 = recoveredValue142;
         com.spire.presentation.packages.sprpvy recoveredValue144 = ((com.spire.presentation.SlidePicture)(this)).spr_u2586__u253F_();
         java.lang.String recoveredValue145 = "cNvPicPr";
         com.spire.presentation.packages.sprpvy recoveredValue146 = ((com.spire.presentation.SlidePicture)(this)).spr_u2586__u253F_();
         java.lang.String recoveredValue147 = ((com.spire.presentation.packages.sprpvy)(recoveredValue146)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue148 = ((com.spire.presentation.packages.sprpvy)(recoveredValue144)).spr_u2120__u253A_((java.lang.String)(recoveredValue145), (java.lang.String)(recoveredValue147));
         com.spire.presentation.packages.sprhfr recoveredValue149 = recoveredValue148;
         ((com.spire.presentation.packages.sprhfr)(recoveredValue148)).spr_u25A9__u250E_();
         com.spire.presentation.PictureFrameLockEx recoveredValue150 = ((com.spire.presentation.SlidePicture)(this)).spr_u2018_;
         java.lang.String recoveredValue151 = "picLocks";
         java.lang.String recoveredValue152 = "http://schemas.openxmlformats.org/drawingml/2006/main";
         ((com.spire.presentation.PictureFrameLockEx)(recoveredValue150)).spr_u25A6__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue149), (java.lang.String)(recoveredValue151), (java.lang.String)(recoveredValue152));
         com.spire.presentation.drawing.ExtensionList recoveredValue153 = ((com.spire.presentation.SlidePicture)(this)).spr_u2020_;
         ((com.spire.presentation.drawing.ExtensionList)(recoveredValue153)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue149));
         java.lang.String recoveredValue154 = "preferRelativeResize";
         java.lang.String recoveredValue155 = "";
         boolean recoveredValue156 = ((com.spire.presentation.SlidePicture)(this)).spr_u2026_;
         ((com.spire.presentation.packages.sprhfr)(recoveredValue149)).spr_u258B__u253A_((java.lang.String)(recoveredValue154), (java.lang.String)(recoveredValue155), (boolean)(recoveredValue156), (boolean)(((1 & 1) != 0)));
         com.spire.presentation.packages.sprhfr recoveredValue157 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
         com.spire.presentation.packages.sprowy recoveredValue158 = (com.spire.presentation.packages.sprowy)((java.lang.Object)(recoveredValue157));
         com.spire.presentation.packages.sprecz recoveredValue159 = ((com.spire.presentation.packages.sprowy)(recoveredValue158)).spr_u2541__u2591_();
         com.spire.presentation.packages.sprecz recoveredValue160 = recoveredValue159;
         com.spire.presentation.packages.sprhfr recoveredValue161 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
         java.lang.String recoveredValue162 = "extLst";
         com.spire.presentation.packages.sprhfr recoveredValue163 = ((com.spire.presentation.packages.sprhfr)(recoveredValue161)).spr_u2120__u253A_((java.lang.String)(recoveredValue162), (java.lang.String)(recoveredValue143));
         com.spire.presentation.packages.sprhfr recoveredValue164 = recoveredValue163;
         com.spire.presentation.packages.sprhfr recoveredValue165 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
         ((com.spire.presentation.packages.sprhfr)(recoveredValue165)).spr_u25A9__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue166 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
         com.spire.presentation.packages.sprpvy recoveredValue167 = ((com.spire.presentation.SlidePicture)(this)).spr_u2586__u253F_();
         com.spire.presentation.packages.sprkgr recoveredValue168 = ((com.spire.presentation.packages.sprhfr)(recoveredValue166)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue167));
         com.spire.presentation.packages.sprhfr recoveredValue169 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
         java.lang.String recoveredValue170 = "blipFill";
         com.spire.presentation.packages.sprhfr recoveredValue171 = ((com.spire.presentation.packages.sprhfr)(recoveredValue169)).spr_u25A1__u253B_((java.lang.String)(recoveredValue170), (java.lang.String)(recoveredValue143));
         com.spire.presentation.packages.sprhfr recoveredValue172 = recoveredValue171;
         com.spire.presentation.drawing.PictureFillFormat recoveredValue173 = ((com.spire.presentation.SlidePicture)(this)).spr_u201C_;
         ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue173)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue172));
         com.spire.presentation.packages.sprhfr recoveredValue174 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
         com.spire.presentation.packages.sprkgr recoveredValue175 = ((com.spire.presentation.packages.sprhfr)(recoveredValue174)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue160));
         ((com.spire.presentation.packages.sprecz)(recoveredValue160)).spr_u25A9__u250E_();
         com.spire.presentation.packages.sprnpz recoveredValue176 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
         java.lang.String recoveredValue177 = "xfrm";
         ((com.spire.presentation.packages.sprnpz)(recoveredValue176)).spr_u2153__u253B_((com.spire.presentation.packages.sprhfr)(recoveredValue160), (java.lang.String)(recoveredValue177));
         com.spire.presentation.packages.sprepr recoveredValue178 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprepr)(recoveredValue178)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue160));
         com.spire.presentation.drawing.FillFormat recoveredValue179 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
         ((com.spire.presentation.drawing.FillFormat)(recoveredValue179)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue160));
         com.spire.presentation.TextLineFormat recoveredValue180 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
         java.lang.String recoveredValue181 = "ln";
         ((com.spire.presentation.TextLineFormat)(recoveredValue180)).spr_u2153__u253B_((com.spire.presentation.packages.sprhfr)(recoveredValue160), (java.lang.String)(recoveredValue181));
         com.spire.presentation.drawing.EffectDag recoveredValue182 = ((com.spire.presentation.Shape)(this)).spr_u203C_;
         ((com.spire.presentation.drawing.EffectDag)(recoveredValue182)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue160));
         com.spire.presentation.drawing.FormatThreeD recoveredValue183 = ((com.spire.presentation.Shape)(this)).spr_u2018_;
         ((com.spire.presentation.drawing.FormatThreeD)(recoveredValue183)).spr_u2512__u253A_((com.spire.presentation.packages.sprhfr)(recoveredValue160), (boolean)(((1 & 1) != 0)));
         com.spire.presentation.drawing.ExtensionList recoveredValue184 = ((com.spire.presentation.SlidePicture)(this)).spr_u201D_;
         ((com.spire.presentation.drawing.ExtensionList)(recoveredValue184)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue160));
         com.spire.presentation.ShapeStyleEx recoveredValue185 = ((com.spire.presentation.ShapeNode)(this)).spr_u203C_;
         if (recoveredValue185 == null) {
            joinrecoveredValue186: {
      if (recoveredValue164 == null) {
               
               break joinrecoveredValue186;
            } else {
               com.spire.presentation.packages.sprhfr recoveredValue188 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
               com.spire.presentation.packages.sprkgr recoveredValue189 = ((com.spire.presentation.packages.sprhfr)(recoveredValue188)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue164));
               
               break joinrecoveredValue186;
            }
            }
            try {
               super.spr_u232C__u2540_((com.spire.presentation.packages.sprdpz)(arg0));
               return;
            } catch (java.lang.Exception recoveredValue191) {
               ((java.lang.Exception)(recoveredValue191)).printStackTrace();
               return;
            }
         } else {
            com.spire.presentation.ShapeStyleEx recoveredValue192 = ((com.spire.presentation.ShapeNode)(this)).spr_u203C_;
            com.spire.presentation.packages.sprhfr recoveredValue193 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
            java.lang.String recoveredValue194 = "style";
            ((com.spire.presentation.ShapeStyleEx)(recoveredValue192)).spr_u25A6__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue193), (java.lang.String)(recoveredValue194), (java.lang.String)(recoveredValue143));
            joinrecoveredValue195: {
      if (recoveredValue164 == null) {
               
               break joinrecoveredValue195;
            } else {
               com.spire.presentation.packages.sprhfr recoveredValue197 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
               com.spire.presentation.packages.sprkgr recoveredValue198 = ((com.spire.presentation.packages.sprhfr)(recoveredValue197)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue164));
               
               break joinrecoveredValue195;
            }
            }
            try {
               super.spr_u232C__u2540_((com.spire.presentation.packages.sprdpz)(arg0));
               return;
            } catch (java.lang.Exception recoveredValue200) {
               ((java.lang.Exception)(recoveredValue200)).printStackTrace();
               return;
            }
         }
      }
   }

      public boolean spr_u2543__u3028_(com.spire.presentation.packages.sprgeja arg0, com.spire.presentation.packages.sprgeja arg1, float arg2) {
      com.spire.presentation.packages.sprsuja[] recoveredValue0 = com.spire.presentation.packages.sprzlp.spr_u2526__u2527_((com.spire.presentation.packages.sprgeja)(arg1), (float)(arg2));
      com.spire.presentation.packages.sprsuja[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = recoveredValue0.length;
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= recoveredValue3) {
            com.spire.presentation.packages.sprsuja[] recoveredValue8 = com.spire.presentation.packages.sprzlp.spr_u2120__u2527_((com.spire.presentation.packages.sprgeja)(arg0));
            com.spire.presentation.packages.sprsuja[] recoveredValue9 = recoveredValue8;
            com.spire.presentation.packages.sprsuja recoveredValue10 = com.spire.presentation.packages.sprzlp.spr_u253B__u2520_((com.spire.presentation.packages.sprgeja)(arg1));
            com.spire.presentation.packages.sprsuja recoveredValue11 = recoveredValue10;
            com.spire.presentation.packages.sprsuja[] recoveredValue12 = recoveredValue9;
            int recoveredValue13 = recoveredValue9.length;
            int recoveredValue14 = recoveredValue13;
            int recoveredValue15 = 0;
            int recoveredValue16 = (int)(recoveredValue15);
            int recoveredValue17 = (int)(0);
            looprecoveredValue18: while (true) {
               if (recoveredValue17 >= recoveredValue14) {
                  return ((0 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprsuja recoveredValue19 = recoveredValue12[recoveredValue16];
                  float recoveredValue20 = -(arg2);
                  com.spire.presentation.packages.sprsuja recoveredValue21 = com.spire.presentation.packages.sprzlp.spr_u2519__u2520_((com.spire.presentation.packages.sprsuja)(recoveredValue19), (com.spire.presentation.packages.sprsuja)(recoveredValue11), (float)(recoveredValue20));
                  com.spire.presentation.packages.sprsuja recoveredValue22 = recoveredValue21;
                  boolean recoveredValue23 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u250F__u2521_((com.spire.presentation.packages.sprsuja)(recoveredValue22));
                  if (!((recoveredValue23 ? 1 : 0) == 0)) {
                     return ((1 & 1) != 0);
                  }
                  int recoveredValue24 = recoveredValue16 + (1);
                  int recoveredValue25 = (int)(recoveredValue24);
                  int recoveredValue26 = (int)(recoveredValue24);
                  recoveredValue16 = recoveredValue25;
                  recoveredValue17 = recoveredValue26;
                  continue looprecoveredValue18;
               }
            }
         } else {
            com.spire.presentation.packages.sprsuja recoveredValue27 = recoveredValue1[recoveredValue5];
            com.spire.presentation.packages.sprsuja recoveredValue28 = recoveredValue27;
            boolean recoveredValue29 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u250F__u2521_((com.spire.presentation.packages.sprsuja)(recoveredValue28));
            if (!((recoveredValue29 ? 1 : 0) == 0)) {
               return ((1 & 1) != 0);
            }
            int recoveredValue30 = recoveredValue5 + (1);
            int recoveredValue31 = (int)(recoveredValue30);
            int recoveredValue32 = (int)(recoveredValue30);
            recoveredValue5 = recoveredValue31;
            recoveredValue6 = recoveredValue32;
            continue looprecoveredValue7;
         }
      }
   }


   public void PictureAdjust() throws Exception {
      this.spr_u252A__u3028_/* $VF was: spr┪〨 */();
   }

   static {
      ShapeType[] ashapetype = new ShapeType[10];
      boolean flag = true;
      ashapetype[0] = ShapeType.LINE;
      ashapetype[1] = ShapeType.STRAIGHT_CONNECTOR_1;
      ashapetype[2] = ShapeType.BENT_CONNECTOR_2;
      ashapetype[3] = ShapeType.BENT_CONNECTOR_3;
      ashapetype[4] = ShapeType.BENT_CONNECTOR_4;
      ashapetype[5] = ShapeType.BENT_CONNECTOR_5;
      ashapetype[6] = ShapeType.CURVED_CONNECTOR_2;
      ashapetype[7] = ShapeType.CURVED_CONNECTOR_3;
      ashapetype[8] = ShapeType.CURVED_CONNECTOR_4;
      ashapetype[9] = ShapeType.CURVED_CONNECTOR_5;
      spr_u2031_switch_ = spr_u2031__u2540_/* $VF was: spr‱╀ */(true, ashapetype);
   }

   public void crop(float f, float f1, float f2, float f3) {
      this.spr_u2545__u3027_/* $VF was: spr╅〧 */(f, f1, f2, f3);
   }

   public SlidePicture(ActiveSlide activeslide, sprowy sprowy) throws DocumentReadException {
      super(activeslide);
      this.spr_u2026_ = true;
      String s = "http://schemas.openxmlformats.org/presentationml/2006/main";
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      this.spr_uFE3B_ = sprowy;
      sprecz ax;
      sprhfr axx;
      SlidePicture slidepicture1;
      if ((axx = (ax = sprowy.spr_u2541__u2591_/* $VF was: spr╁░ */()).spr_u2120__u253A_/* $VF was: spr℠┺ */("xfrm", a)) != null) {
         slidepicture1 = this;
         this.spr_u00B6_ = new sprnpz(axx);
      } else {
         slidepicture1 = this;
         this.spr_u00B6_ = new sprnpz();
      }

      slidepicture1.spr_u2031_ = new sprepr();
      this.spr_u2031_.spr_u2504__u2538_/* $VF was: spr┄┸ */(ax);
      this.spr_u233B_ = new FillFormat(this);
      this.spr_u233B_.spr_u2504__u2538_/* $VF was: spr┄┸ */(ax);
      if ((axx = ax.spr_u2120__u253A_/* $VF was: spr℠┺ */("ln", a)) != null) {
         this.spr_u232B_.spr_u2504__u2538_/* $VF was: spr┄┸ */(axx);
      }

      ((com.spire.presentation.Shape)this).spr_u203C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(ax);
      ((com.spire.presentation.Shape)this).spr_u2018_.spr_u25A5__u2539_/* $VF was: spr▥┹ */(ax, a);
      this.spr_u201D_.spr_u25A5__u2539_/* $VF was: spr▥┹ */(ax, a);
      sprhfr axxx = sprowy.spr_u2120__u253A_/* $VF was: spr℠┺ */("blipFill", s);
      this.spr_u201C_ = new PictureFillFormat(this);
      this.spr_u201C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(axxx);

      label21: {
         try {
            this.spr_u203C_ = ShapeStyleEx.spr_u2538__u3028_/* $VF was: spr┸〨 */(this, sprowy, "style", s);
         } catch (Exception exception) {
            sprowy = sprowy;
            exception.printStackTrace();
            break label21;
         }

         sprowy = sprowy;
      }

      sprkyy sprkyy = sprowy.spr_u2155__u2591_/* $VF was: spr⅕░ */();
      this.spr_u06E9__u253F_/* $VF was: spr۩┿ */(sprkyy);
      sprhfr axxxx = sprkyy.spr_u2120__u253A_/* $VF was: spr℠┺ */("cNvPicPr", s);
      this.spr_u2018_.spr_u2587__u2539_/* $VF was: spr▇┹ */(axxxx, "picLocks", a);
      this.spr_u2020_.spr_u2504__u2538_/* $VF was: spr┄┸ */(axxxx);
      this.spr_u2026_ = axxxx.spr_u00AE__u253C_/* $VF was: spr®┼ */("preferRelativeResize", "", true);
   }

   public void spr_u25A4__u3028_/* $VF was: spr▤〨 */() throws Exception {
      float a = (float)this.getPictureFill().getPicture().getEmbedImage().getWidth() / this.getPictureFill().getPicture().getEmbedImage().getHeight();
      if (this.getPictureFill().spr_u2031_ instanceof SlidePicture) {
         SlidePicture ax;
         if ((ax = (SlidePicture)this.getPictureFill().spr_u2031_).getWidth() > ax.getHeight() * a) {
            float f1 = (ax.getHeight() - ax.getWidth() / a) / 2.0F;
            this.getPictureFill().getSourceRectangle().setY(-f1 / (ax.getWidth() / a));
            this.getPictureFill().getSourceRectangle().setHeight(1.0F - 2.0F * this.getPictureFill().getSourceRectangle().getY());
            this.getPictureFill().getSourceRectangle().setWidth(1.0F);
            this.getPictureFill().getSourceRectangle().setX(0.0F);
            return;
         }

         float f2 = (ax.getWidth() - ax.getHeight() * a) / 2.0F;
         this.getPictureFill().getSourceRectangle().setX(-f2 / (ax.getHeight() * a));
         this.getPictureFill().getSourceRectangle().setWidth(1.0F - 2.0F * this.getPictureFill().getSourceRectangle().getX());
         this.getPictureFill().getSourceRectangle().setHeight(1.0F);
         this.getPictureFill().getSourceRectangle().setY(0.0F);
      }
   }

   @Override
   public ShapeType getShapeType() {
      return super.getShapeType();
   }

   private static sprgmja spr_u250A__u3028_(sprgmja image, sprcfca roundCorner, long rawvalue) {
      sprfrja graphics = sprfrja.spr_u222C__u2339__uFEFF__u2014_(image);
      graphics.spr_u251D__u00A7_(2);
      graphics.spr_u253D__u250F_(7);
      graphics.spr_u2122__u00A7_(2);
      sprdrja roundedRectangle = spr_u2545__u3028_(
         new sprpeja(0, 0, image.spr_u222B__u00AC_(), image.spr_u2525__uFEFF__u2014_()),
         (int)((double)rawvalue * 0.0023), roundCorner
      );
      sprpgja imageBrush = new sprpgja(sprmqja.spr_u252C__u25A1_());
      graphics.spr_u2446__u00B6_(new sprfvja((spricja)imageBrush), roundedRectangle);
      graphics.spr_u2546__u00B6_((spricja)imageBrush, roundedRectangle);
      graphics.dispose();
      return image;
   }


    private static  sprdrja spr_u2545__u3028_(sprpeja rect, int radius, sprcfca rrPosition) {
        sprdrja a = new sprdrja();
        switch (sprvhca.spr_u2031_[rrPosition.ordinal()]) {
            case 1: {
                sprdrja sprdrja2 = a;
                sprdrja2.spr_u2538__u233E__uFEFF__u2014_(rect.spr_u2580__u2509_(), rect.spr_u250E__u250A_(), radius * 2, radius * 2, 180.0f, 90.0f);
                sprdrja2.spr_u2592__u233C__uFEFF__u2014_(rect.spr_u2580__u2509_(), rect.spr_u250E__u250A_(), rect.spr_u2580__u2509_(), rect.spr_u250E__u250A_() + radius);
                return a;
            }
            case 2: {
                sprdrja sprdrja3 = a;
                sprdrja3.spr_u2538__u233E__uFEFF__u2014_(rect.spr_u2109__u2513_() - radius * 2, rect.spr_u250E__u250A_(), radius * 2, radius * 2, 270.0f, 90.0f);
                sprdrja3.spr_u2592__u233C__uFEFF__u2014_(rect.spr_u2109__u2513_(), rect.spr_u250E__u250A_(), rect.spr_u2109__u2513_() - radius, rect.spr_u250E__u250A_());
                return a;
            }
            case 3: {
                sprdrja sprdrja4 = a;
                sprdrja4.spr_u2538__u233E__uFEFF__u2014_(rect.spr_u2580__u2509_(), rect.spr_u2518__u250A_() - radius * 2, radius * 2, radius * 2, 90.0f, 90.0f);
                sprdrja4.spr_u2592__u233C__uFEFF__u2014_(rect.spr_u2580__u2509_(), rect.spr_u2518__u250A_() - radius, rect.spr_u2580__u2509_(), rect.spr_u2518__u250A_());
                return a;
            }
            case 4: {
                sprdrja sprdrja5 = a;
                sprpeja sprpeja2 = rect;
                sprdrja5.spr_u2538__u233E__uFEFF__u2014_(rect.spr_u2109__u2513_() - radius * 2, sprpeja2.spr_u2518__u250A_() - radius * 2, radius * 2, radius * 2, 0.0f, 90.0f);
                sprdrja5.spr_u2592__u233C__uFEFF__u2014_(sprpeja2.spr_u2109__u2513_() - radius, rect.spr_u2518__u250A_(), rect.spr_u2109__u2513_(), rect.spr_u2518__u250A_());
                return a;
            }
        }
        return a;
    }


   private void spr_u252A__u3028_() throws Exception {
      float imageAspect = (float)this.getPictureFill().getPicture().getEmbedImage().getWidth()
         / (float)this.getPictureFill().getPicture().getEmbedImage().getHeight();
      if (this.getPictureFill().spr_u2031_ instanceof SlidePicture) {
         SlidePicture picture = (SlidePicture)this.getPictureFill().spr_u2031_;
         if (picture.getWidth() <= picture.getHeight() * imageAspect) {
            float verticalCrop = (picture.getHeight() - picture.getWidth() / imageAspect) / 2.0F;
            this.getPictureFill().getSourceRectangle().setY(-verticalCrop / (picture.getWidth() / imageAspect));
            this.getPictureFill().getSourceRectangle().setHeight(1.0F - 2.0F * this.getPictureFill().getSourceRectangle().getY());
            this.getPictureFill().getSourceRectangle().setWidth(1.0F);
            this.getPictureFill().getSourceRectangle().setX(0.0F);
            return;
         }

         float horizontalCrop = (picture.getWidth() - picture.getHeight() * imageAspect) / 2.0F;
         this.getPictureFill().getSourceRectangle().setX(-horizontalCrop / (picture.getHeight() * imageAspect));
         this.getPictureFill().getSourceRectangle().setWidth(1.0F - 2.0F * this.getPictureFill().getSourceRectangle().getX());
         this.getPictureFill().getSourceRectangle().setHeight(1.0F);
         this.getPictureFill().getSourceRectangle().setY(0.0F);
      }
   }


   private void spr_u2545__u3027_(float arg0, float arg1, float arg2, float arg3) {
      com.spire.presentation.packages.sprnpz recoveredValue0 = ((com.spire.presentation.SlidePicture)(this)).spr_u222F__u2540_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprnpz)(recoveredValue0)).spr_u222B__u00AC_();
      float recoveredValue2 = recoveredValue1;
      float recoveredValue3 = ((com.spire.presentation.packages.sprnpz)(recoveredValue0)).spr_u2525__uFEFF__u2014_();
      float recoveredValue4 = recoveredValue3;
      float recoveredValue5 = ((com.spire.presentation.packages.sprnpz)(recoveredValue0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue6 = recoveredValue5;
      float recoveredValue7 = ((com.spire.presentation.packages.sprnpz)(recoveredValue0)).spr_u3181_();
      float recoveredValue8 = recoveredValue7;
      ((com.spire.presentation.packages.sprnpz)(recoveredValue0)).spr_u25A0__u253F_((float)(arg0));
      ((com.spire.presentation.packages.sprnpz)(recoveredValue0)).spr_u2514__u253F_((float)(arg1));
      ((com.spire.presentation.packages.sprnpz)(recoveredValue0)).spr_u2339__u00AC_((float)(arg2));
      ((com.spire.presentation.packages.sprnpz)(recoveredValue0)).spr_u2581__u2539_((float)(arg3));
      com.spire.presentation.drawing.PictureFillFormat recoveredValue13 = ((com.spire.presentation.SlidePicture)(this)).getPictureFill();
      com.spire.presentation.RelativeRectangle recoveredValue14 = ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue13)).getSourceRectangle();
      com.spire.presentation.RelativeRectangle recoveredValue15 = recoveredValue14;
      float recoveredValue16 = (arg1 - recoveredValue8);
      float recoveredValue17 = (recoveredValue16 / recoveredValue4);
      ((com.spire.presentation.RelativeRectangle)(recoveredValue15)).setTop((float)(recoveredValue17));
      float recoveredValue19 = (arg0 - recoveredValue6);
      float recoveredValue20 = (recoveredValue19 / recoveredValue2);
      ((com.spire.presentation.RelativeRectangle)(recoveredValue15)).setLeft((float)(recoveredValue20));
      float recoveredValue22 = (arg2 / recoveredValue2);
      ((com.spire.presentation.RelativeRectangle)(recoveredValue15)).setWidth((float)(recoveredValue22));
      float recoveredValue24 = (arg3 / recoveredValue4);
      ((com.spire.presentation.RelativeRectangle)(recoveredValue15)).setHeight((float)(recoveredValue24));
      return;
   }

   private void spr_u2508__u3028_(com.spire.presentation.packages.sprdtz arg0, com.spire.presentation.packages.spraeca arg1, com.spire.presentation.packages.sprepr arg2, com.spire.presentation.drawing.GraphicFrame arg3, com.spire.presentation.Shape[] arg4) {
      com.spire.presentation.drawing.EffectDag recoveredValue0 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
      com.spire.presentation.drawing.OuterShadowEffect recoveredValue1 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue0)).getOuterShadowEffect();
      float recoveredValue2 = ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue1)).spr_u201D_;
      com.spire.presentation.drawing.EffectDag recoveredValue3 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
      com.spire.presentation.drawing.OuterShadowEffect recoveredValue4 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue3)).getOuterShadowEffect();
      float recoveredValue5 = ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue4)).spr_u2031_;
      int recoveredValue6 = (recoveredValue2 > recoveredValue5 ? 1 : recoveredValue2 == recoveredValue5 ? 0 : -1);
      if (recoveredValue6 != 0) {
         return;
      } else {
         com.spire.presentation.drawing.EffectDag recoveredValue7 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
         com.spire.presentation.drawing.OuterShadowEffect recoveredValue8 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue7)).getOuterShadowEffect();
         double recoveredValue9 = ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue8)).getDistance();
         float recoveredValue10 = (float)(recoveredValue9);
         float recoveredValue11 = recoveredValue10;
         com.spire.presentation.drawing.EffectDag recoveredValue12 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
         com.spire.presentation.drawing.OuterShadowEffect recoveredValue13 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue12)).getOuterShadowEffect();
         double recoveredValue14 = ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue13)).getBlurRadius();
         float recoveredValue15 = (float)(recoveredValue14);
         float recoveredValue16 = recoveredValue15;
         com.spire.presentation.drawing.EffectDag recoveredValue17 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
         com.spire.presentation.drawing.OuterShadowEffect recoveredValue18 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue17)).getOuterShadowEffect();
         float recoveredValue19 = ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue18)).getDirection();
         float recoveredValue20 = ((com.spire.presentation.SlidePicture)(this)).getRotation();
         float recoveredValue21 = (recoveredValue19 + recoveredValue20);
         double recoveredValue22 = (double)(recoveredValue21);
         double recoveredValue23 = (recoveredValue22 * 3.141592653589793D);
         double recoveredValue24 = (recoveredValue23 / 180.0D);
         double recoveredValue25 = recoveredValue24;
         double recoveredValue26 = java.lang.Math.cos((double)(recoveredValue25));
         float recoveredValue27 = (float)(recoveredValue26);
         float recoveredValue28 = (recoveredValue11 * recoveredValue27);
         float recoveredValue29 = recoveredValue28;
         double recoveredValue30 = java.lang.Math.sin((double)(recoveredValue25));
         float recoveredValue31 = (float)(recoveredValue30);
         float recoveredValue32 = (recoveredValue11 * recoveredValue31);
         float recoveredValue33 = recoveredValue32;
         com.spire.presentation.packages.sprnpz recoveredValue34 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
         boolean recoveredValue35 = ((com.spire.presentation.packages.sprnpz)(recoveredValue34)).spr_u2590__u2578_();
         float recoveredValue41;
         joinrecoveredValue36: {
   if ((recoveredValue35 ? 1 : 0) == 0) {
            recoveredValue41 = (float)(recoveredValue29);
            break joinrecoveredValue36;
         } else {
            float recoveredValue38 = -(recoveredValue29);
            float recoveredValue39 = recoveredValue38;
            recoveredValue41 = (float)(recoveredValue39);
            break joinrecoveredValue36;
         }
         }
         com.spire.presentation.packages.sprnpz recoveredValue42 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
         boolean recoveredValue43 = ((com.spire.presentation.packages.sprnpz)(recoveredValue42)).spr_u2534__u2578_();
         float recoveredValue49;
         joinrecoveredValue44: {
   if ((recoveredValue43 ? 1 : 0) == 0) {
            recoveredValue49 = (float)(recoveredValue33);
            break joinrecoveredValue44;
         } else {
            float recoveredValue46 = -(recoveredValue33);
            float recoveredValue47 = recoveredValue46;
            recoveredValue49 = (float)(recoveredValue47);
            break joinrecoveredValue44;
         }
         }
         com.spire.presentation.drawing.EffectDag recoveredValue50 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
         com.spire.presentation.drawing.OuterShadowEffect recoveredValue51 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue50)).getOuterShadowEffect();
         float recoveredValue52 = ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue51)).spr_u201D_;
         float recoveredValue53 = recoveredValue52;
         com.spire.presentation.drawing.EffectDag recoveredValue54 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
         com.spire.presentation.drawing.OuterShadowEffect recoveredValue55 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue54)).getOuterShadowEffect();
         float recoveredValue56 = ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue55)).spr_u2031_;
         float recoveredValue57 = recoveredValue56;
         float recoveredValue58 = ((com.spire.presentation.drawing.GraphicFrame)(arg3)).getWidth();
         float recoveredValue59 = (recoveredValue53 / 100.0F);
         float recoveredValue60 = (recoveredValue58 * recoveredValue59);
         float recoveredValue61 = recoveredValue60;
         float recoveredValue62 = ((com.spire.presentation.drawing.GraphicFrame)(arg3)).getHeight();
         float recoveredValue63 = (recoveredValue57 / 100.0F);
         float recoveredValue64 = (recoveredValue62 * recoveredValue63);
         float recoveredValue65 = recoveredValue64;
         float recoveredValue66 = ((com.spire.presentation.drawing.GraphicFrame)(arg3)).getLeft();
         float recoveredValue67 = ((com.spire.presentation.drawing.GraphicFrame)(arg3)).getWidth();
         float recoveredValue68 = (recoveredValue53 / 100.0F);
         float recoveredValue69 = (recoveredValue68 - 1.0F);
         float recoveredValue70 = (recoveredValue67 * recoveredValue69);
         float recoveredValue71 = (recoveredValue70 / 2.0F);
         float recoveredValue72 = (recoveredValue66 - recoveredValue71);
         float recoveredValue73 = recoveredValue72;
         float recoveredValue74 = ((com.spire.presentation.drawing.GraphicFrame)(arg3)).getTop();
         float recoveredValue75 = ((com.spire.presentation.drawing.GraphicFrame)(arg3)).getHeight();
         float recoveredValue76 = (recoveredValue57 / 100.0F);
         float recoveredValue77 = (recoveredValue76 - 1.0F);
         float recoveredValue78 = (recoveredValue75 * recoveredValue77);
         float recoveredValue79 = (recoveredValue78 / 2.0F);
         float recoveredValue80 = (recoveredValue74 - recoveredValue79);
         float recoveredValue81 = recoveredValue80;
         float recoveredValue82 = (recoveredValue16 / 2.0F);
         float recoveredValue83 = (recoveredValue73 - recoveredValue82);
         float recoveredValue84 = recoveredValue83;
         float recoveredValue85 = (recoveredValue16 / 2.0F);
         float recoveredValue86 = (recoveredValue81 - recoveredValue85);
         float recoveredValue87 = recoveredValue86;
         com.spire.presentation.packages.sprneca[] recoveredValue88 = ((com.spire.presentation.packages.sprepr)(arg2)).spr_u258D__u253E_((com.spire.presentation.Shape)(this), (float)(recoveredValue73), (float)(recoveredValue81), (float)(recoveredValue61), (float)(recoveredValue65));
         com.spire.presentation.packages.sprneca[] recoveredValue89 = recoveredValue88;
         int recoveredValue90 = recoveredValue88.length;
         if (recoveredValue90 <= 0) {
            return;
         } else {
            float recoveredValue91 = (recoveredValue61 + recoveredValue16);
            int recoveredValue92 = (int)(recoveredValue91);
            int recoveredValue93 = recoveredValue92;
            float recoveredValue94 = (recoveredValue65 + recoveredValue16);
            int recoveredValue95 = (int)(recoveredValue94);
            int recoveredValue96 = recoveredValue95;
            com.spire.presentation.packages.sprvkja recoveredValue98 = new com.spire.presentation.packages.sprvkja((int)(recoveredValue93), (int)(recoveredValue96));
            com.spire.presentation.packages.sprvkja recoveredValue99 = recoveredValue98;
            com.spire.presentation.packages.sprfrja recoveredValue100 = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(recoveredValue98));
            com.spire.presentation.packages.sprfrja recoveredValue101 = recoveredValue100;
            float recoveredValue102 = -(recoveredValue84);
            float recoveredValue103 = -(recoveredValue87);
            ((com.spire.presentation.packages.sprfrja)(recoveredValue100)).spr_u2535__u00B6_((float)(recoveredValue102), (float)(recoveredValue103));
            int recoveredValue104 = com.spire.presentation.ShapeNode.spr_u2026_;
            com.spire.presentation.packages.sprybba[] recoveredValue105 = new com.spire.presentation.packages.sprybba[recoveredValue104];
            com.spire.presentation.packages.sprybba[] recoveredValue106 = recoveredValue105;
            com.spire.presentation.drawing.FillFormat recoveredValue108 = new com.spire.presentation.drawing.FillFormat((com.spire.presentation.ISlideComponent)(this));
            com.spire.presentation.drawing.FillFormat recoveredValue109 = ((com.spire.presentation.SlidePicture)(this)).getFill();
            ((com.spire.presentation.drawing.FillFormat)(recoveredValue108)).spr_u2589__u2539_((com.spire.presentation.drawing.FillFormat)(recoveredValue109));
            com.spire.presentation.drawing.FillFormat recoveredValue110 = ((com.spire.presentation.SlidePicture)(this)).getFill();
            com.spire.presentation.drawing.FillFormatType recoveredValue111 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue110)).getFillType();
            com.spire.presentation.drawing.FillFormatType recoveredValue112 = com.spire.presentation.drawing.FillFormatType.SOLID;
            if (((java.lang.Object)(recoveredValue111)) == ((java.lang.Object)(recoveredValue112))) {
               com.spire.presentation.packages.sprpgja recoveredValue118 = new com.spire.presentation.packages.sprpgja((com.spire.presentation.packages.sprmqja)((((com.spire.presentation.drawing.ColorFormat)((((com.spire.presentation.drawing.OuterShadowEffect)((((com.spire.presentation.drawing.EffectDag)((((com.spire.presentation.SlidePicture)(this)).getEffectDag()))).getOuterShadowEffect()))).getColorFormat()))).spr_u2121__u2539_())));
               com.spire.presentation.packages.sprpgja recoveredValue119 = recoveredValue118;
               com.spire.presentation.packages.sprneca recoveredValue120 = recoveredValue89[0];
               com.spire.presentation.packages.sprdrja recoveredValue121 = ((com.spire.presentation.packages.sprneca)(recoveredValue120)).spr_u201D_;
               ((com.spire.presentation.packages.sprfrja)(recoveredValue101)).spr_u2546__u00B6_((com.spire.presentation.packages.spricja)(recoveredValue119), (com.spire.presentation.packages.sprdrja)(recoveredValue121));
               com.spire.presentation.packages.spryar recoveredValue124 = new com.spire.presentation.packages.spryar((int)(((int)(recoveredValue16))));
               com.spire.presentation.packages.spryar recoveredValue125 = recoveredValue124;
               com.spire.presentation.drawing.EffectDag recoveredValue126 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
               com.spire.presentation.drawing.OuterShadowEffect recoveredValue127 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue126)).getOuterShadowEffect();
               com.spire.presentation.drawing.ColorFormat recoveredValue128 = ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue127)).getColorFormat();
               com.spire.presentation.packages.sprmqja recoveredValue129 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue128)).spr_u2121__u2539_();
               com.spire.presentation.packages.sprmqja recoveredValue130 = recoveredValue129;
               com.spire.presentation.packages.sprvkja recoveredValue131 = ((com.spire.presentation.packages.spryar)(recoveredValue125)).spr_u253D__u253A_((com.spire.presentation.packages.sprgmja)(recoveredValue99), (com.spire.presentation.packages.sprmqja)(recoveredValue130));
               com.spire.presentation.packages.sprvkja recoveredValue132 = recoveredValue131;
               float recoveredValue133 = (recoveredValue16 * 0.4000000059604645F);
               float recoveredValue134 = (recoveredValue73 - recoveredValue133);
               float recoveredValue135 = (recoveredValue134 + recoveredValue41);
               int recoveredValue136 = (int)(recoveredValue135);
               float recoveredValue137 = (recoveredValue16 * 0.4000000059604645F);
               float recoveredValue138 = (recoveredValue81 - recoveredValue137);
               float recoveredValue139 = (recoveredValue138 + recoveredValue49);
               int recoveredValue140 = (int)(recoveredValue139);
               ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u2541__u25A0_((com.spire.presentation.packages.sprvkja)(recoveredValue132), (int)(recoveredValue136), (int)(recoveredValue140));
               return;
            } else {
               com.spire.presentation.packages.sprneca[] recoveredValue255;
               java.lang.Object recoveredValue256;
               tryExitrecoveredValue141: {
         try {
                  com.spire.presentation.drawing.EffectDag recoveredValue142 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
                  com.spire.presentation.drawing.OuterShadowEffect recoveredValue143 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue142)).getOuterShadowEffect();
                  com.spire.presentation.drawing.ColorFormat recoveredValue144 = ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue143)).getColorFormat();
                  com.spire.presentation.packages.sprmqja recoveredValue145 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue144)).spr_u2121__u2539_();
                  com.spire.presentation.packages.sprmqja recoveredValue146 = recoveredValue145;
                  int recoveredValue147 = (int)(recoveredValue61);
                  int recoveredValue148 = recoveredValue147;
                  int recoveredValue149 = (int)(recoveredValue65);
                  int recoveredValue150 = recoveredValue149;
                  float recoveredValue151 = (float)(recoveredValue148);
                  float recoveredValue152 = (float)(recoveredValue150);
                  com.spire.presentation.packages.sprneca[] recoveredValue153 = ((com.spire.presentation.packages.sprepr)(arg2)).spr_u258D__u253E_((com.spire.presentation.Shape)(this), (float)(0.0F), (float)(0.0F), (float)(recoveredValue151), (float)(recoveredValue152));
                  com.spire.presentation.packages.sprneca[] recoveredValue154 = recoveredValue153;
                  com.spire.presentation.packages.sprvkja recoveredValue156 = new com.spire.presentation.packages.sprvkja((int)(recoveredValue148), (int)(recoveredValue150));
                  com.spire.presentation.packages.sprvkja recoveredValue157 = recoveredValue156;
                  com.spire.presentation.packages.sprfrja recoveredValue158 = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(recoveredValue156));
                  com.spire.presentation.packages.sprfrja recoveredValue159 = recoveredValue158;
                  java.lang.Object recoveredValue195;
                  tryExitrecoveredValue160: {
            try {
                     com.spire.presentation.drawing.PictureFillFormat recoveredValue161 = ((com.spire.presentation.SlidePicture)(this)).getPictureFill();
                     com.spire.presentation.PictureShape recoveredValue162 = ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue161)).getPicture();
                     com.spire.presentation.drawing.IImageData recoveredValue163 = ((com.spire.presentation.PictureShape)(recoveredValue162)).getEmbedImage();
                     com.spire.presentation.packages.sprgmja recoveredValue164 = ((com.spire.presentation.drawing.IImageData)(recoveredValue163)).spr_u2578__u00AE_();
                     com.spire.presentation.packages.sprgmja recoveredValue165 = recoveredValue164;
                     com.spire.presentation.drawing.PictureFillFormat recoveredValue166 = ((com.spire.presentation.SlidePicture)(this)).getPictureFill();
                     com.spire.presentation.RelativeRectangle recoveredValue167 = ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue166)).getSourceRectangle();
                     com.spire.presentation.RelativeRectangle recoveredValue168 = recoveredValue167;
                     com.spire.presentation.packages.sprgeja recoveredValue186 = new com.spire.presentation.packages.sprgeja((float)((((((com.spire.presentation.RelativeRectangle)(recoveredValue168)).getX()) * ((float)((((com.spire.presentation.packages.sprgmja)(recoveredValue165)).spr_u222B__u00AC_())))))), (float)((((((com.spire.presentation.RelativeRectangle)(recoveredValue168)).getY()) * ((float)((((com.spire.presentation.packages.sprgmja)(recoveredValue165)).spr_u2525__uFEFF__u2014_())))))), (float)((((((com.spire.presentation.RelativeRectangle)(recoveredValue168)).getWidth()) * ((float)((((com.spire.presentation.packages.sprgmja)(recoveredValue165)).spr_u222B__u00AC_())))))), (float)((((((com.spire.presentation.RelativeRectangle)(recoveredValue168)).getHeight()) * ((float)((((com.spire.presentation.packages.sprgmja)(recoveredValue165)).spr_u2525__uFEFF__u2014_())))))));
                     com.spire.presentation.packages.sprgeja recoveredValue187 = recoveredValue186;
                     com.spire.presentation.packages.sprgeja recoveredValue191 = new com.spire.presentation.packages.sprgeja((float)(0.0F), (float)(0.0F), (float)(((float)(recoveredValue148))), (float)(((float)(recoveredValue150))));
                     ((com.spire.presentation.packages.sprfrja)(recoveredValue159)).spr_u25A8__u00A7_((com.spire.presentation.packages.sprgmja)(recoveredValue165), (com.spire.presentation.packages.sprgeja)(recoveredValue191), (com.spire.presentation.packages.sprgeja)(recoveredValue187), (int)(2));
                     recoveredValue195 = (java.lang.Object)(recoveredValue165);
                     break tryExitrecoveredValue160;
                  } catch (java.lang.Exception recoveredValue193) {
                     ((java.lang.Exception)(recoveredValue193)).printStackTrace();
                     recoveredValue195 = (java.lang.Object)(recoveredValue193);
                     break tryExitrecoveredValue160;
                  }
                  }
                  com.spire.presentation.drawing.PictureFillFormat recoveredValue196 = ((com.spire.presentation.SlidePicture)(this)).getPictureFill();
                  com.spire.presentation.PictureShape recoveredValue197 = ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue196)).getPicture();
                  com.spire.presentation.collections.ImageTransformEffectCollection recoveredValue198 = ((com.spire.presentation.PictureShape)(recoveredValue197)).spr_u2031__u2156_();
                  com.spire.presentation.ActiveSlide recoveredValue199 = ((com.spire.presentation.SlidePicture)(this)).getSlide();
                  com.spire.presentation.packages.sprgmja recoveredValue200 = ((com.spire.presentation.collections.ImageTransformEffectCollection)(recoveredValue198)).spr_u258E__u3004_((com.spire.presentation.ActiveSlide)(recoveredValue199), (com.spire.presentation.packages.sprodr)(null), (com.spire.presentation.packages.sprvkja)(recoveredValue157));
                  com.spire.presentation.packages.sprvkja recoveredValue201 = (com.spire.presentation.packages.sprvkja)((java.lang.Object)(recoveredValue200));
                  com.spire.presentation.packages.sprvkja recoveredValue202 = recoveredValue201;
                  int recoveredValue203 = (int)(recoveredValue16);
                  int recoveredValue204 = (recoveredValue203 / 2);
                  int recoveredValue205 = recoveredValue204;
                  int recoveredValue206 = (int)(recoveredValue16);
                  int recoveredValue207 = (recoveredValue206 / 2);
                  int recoveredValue208 = recoveredValue207;
                  int recoveredValue209 = 0;
                  int recoveredValue210 = (int)(recoveredValue209);
                  looprecoveredValue211: while (true) {
                     int recoveredValue212 = ((com.spire.presentation.packages.sprvkja)(recoveredValue202)).spr_u222B__u00AC_();
                     if (recoveredValue210 >= recoveredValue212) {
                        recoveredValue255 = (com.spire.presentation.packages.sprneca[])(recoveredValue154);
         recoveredValue256 = (java.lang.Object)(recoveredValue146);
                        break tryExitrecoveredValue141;
                     } else {
                        int recoveredValue214 = 0;
                        int recoveredValue215 = (int)(recoveredValue214);
                        int recoveredValue216 = (int)(0);
                        looprecoveredValue217: while (true) {
                           int recoveredValue218 = ((com.spire.presentation.packages.sprvkja)(recoveredValue202)).spr_u2525__uFEFF__u2014_();
                           if (recoveredValue216 >= recoveredValue218) {
                              int recoveredValue219 = recoveredValue210 + (1);
                              int recoveredValue220 = (int)(recoveredValue219);
                              recoveredValue210 = recoveredValue220;
                              continue looprecoveredValue211;
                           } else {
                              com.spire.presentation.packages.sprmqja recoveredValue221 = ((com.spire.presentation.packages.sprvkja)(recoveredValue202)).spr_u2156__u251A_((int)(recoveredValue210), (int)(recoveredValue215));
                              int recoveredValue222 = ((com.spire.presentation.packages.sprmqja)(recoveredValue221)).spr_u2589__u233C__uFEFF__u2014_();
                              joinrecoveredValue223: {
                        if (recoveredValue222 == 0) {
                                 int recoveredValue224 = (recoveredValue210 + recoveredValue205);
                                 int recoveredValue225 = (recoveredValue215 + recoveredValue208);
                                 com.spire.presentation.packages.sprmqja recoveredValue226 = com.spire.presentation.packages.sprmqja.spr_u2020__u233E__uFEFF__u2014_((int)(0), (com.spire.presentation.packages.sprmqja)(recoveredValue146));
                                 ((com.spire.presentation.packages.sprvkja)(recoveredValue99)).spr_u2519__u233E__uFEFF__u2014_((int)(recoveredValue224), (int)(recoveredValue225), (com.spire.presentation.packages.sprmqja)(recoveredValue226));
                                 
                                 break joinrecoveredValue223;
                              } else {
                                 com.spire.presentation.packages.sprneca recoveredValue228 = recoveredValue154[0];
                                 com.spire.presentation.packages.sprdrja recoveredValue229 = ((com.spire.presentation.packages.sprneca)(recoveredValue228)).spr_u222E__u2153_();
                                 boolean recoveredValue230 = ((com.spire.presentation.packages.sprdrja)(recoveredValue229)).spr_uFE3B__u00A7_((int)(recoveredValue210), (int)(recoveredValue215));
                                 if ((recoveredValue230 ? 1 : 0) == 0) {
                                    int recoveredValue231 = (recoveredValue210 + recoveredValue205);
                                    int recoveredValue232 = (recoveredValue215 + recoveredValue208);
                                    com.spire.presentation.packages.sprmqja recoveredValue233 = com.spire.presentation.packages.sprmqja.spr_u2020__u233E__uFEFF__u2014_((int)(0), (com.spire.presentation.packages.sprmqja)(recoveredValue146));
                                    ((com.spire.presentation.packages.sprvkja)(recoveredValue99)).spr_u2519__u233E__uFEFF__u2014_((int)(recoveredValue231), (int)(recoveredValue232), (com.spire.presentation.packages.sprmqja)(recoveredValue233));
                                    
                                    break joinrecoveredValue223;
                                 } else {
                                    com.spire.presentation.packages.sprmqja recoveredValue235 = ((com.spire.presentation.packages.sprvkja)(recoveredValue202)).spr_u2156__u251A_((int)(recoveredValue210), (int)(recoveredValue215));
                                    int recoveredValue236 = ((com.spire.presentation.packages.sprmqja)(recoveredValue235)).spr_u2589__u233C__uFEFF__u2014_();
                                    float recoveredValue237 = (float)(recoveredValue236);
                                    float recoveredValue238 = (recoveredValue237 / 255.0F);
                                    int recoveredValue239 = ((com.spire.presentation.packages.sprmqja)(recoveredValue146)).spr_u2589__u233C__uFEFF__u2014_();
                                    float recoveredValue240 = (float)(recoveredValue239);
                                    float recoveredValue241 = (recoveredValue240 / 255.0F);
                                    float recoveredValue242 = (recoveredValue238 * recoveredValue241);
                                    float recoveredValue243 = (recoveredValue242 * 255.0F);
                                    int recoveredValue244 = (int)(recoveredValue243);
                                    int recoveredValue245 = recoveredValue244;
                                    int recoveredValue246 = (recoveredValue210 + recoveredValue205);
                                    int recoveredValue247 = (recoveredValue215 + recoveredValue208);
                                    com.spire.presentation.packages.sprmqja recoveredValue248 = com.spire.presentation.packages.sprmqja.spr_u2020__u233E__uFEFF__u2014_((int)(recoveredValue245), (com.spire.presentation.packages.sprmqja)(recoveredValue146));
                                    ((com.spire.presentation.packages.sprvkja)(recoveredValue99)).spr_u2519__u233E__uFEFF__u2014_((int)(recoveredValue246), (int)(recoveredValue247), (com.spire.presentation.packages.sprmqja)(recoveredValue248));
                                    
                                    break joinrecoveredValue223;
                                 }
                              }
                              }
                              int recoveredValue250 = recoveredValue215 + (1);
                              int recoveredValue251 = (int)(recoveredValue250);
                              int recoveredValue252 = (int)(recoveredValue250);
                              recoveredValue215 = recoveredValue251;
                              recoveredValue216 = recoveredValue252;
                              continue looprecoveredValue217;
                           }
                        }
                     }
                  }
               } catch (java.lang.Exception recoveredValue253) {
                  ((java.lang.Exception)(recoveredValue253)).printStackTrace();
                  recoveredValue255 = (com.spire.presentation.packages.sprneca[])(recoveredValue89);
         recoveredValue256 = (java.lang.Object)(recoveredValue253);
                  break tryExitrecoveredValue141;
               }
               }
               com.spire.presentation.packages.spryar recoveredValue259 = new com.spire.presentation.packages.spryar((int)(((int)(recoveredValue16))));
               com.spire.presentation.packages.spryar recoveredValue260 = recoveredValue259;
               com.spire.presentation.drawing.EffectDag recoveredValue261 = ((com.spire.presentation.SlidePicture)(this)).getEffectDag();
               com.spire.presentation.drawing.OuterShadowEffect recoveredValue262 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue261)).getOuterShadowEffect();
               com.spire.presentation.drawing.ColorFormat recoveredValue263 = ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue262)).getColorFormat();
               com.spire.presentation.packages.sprmqja recoveredValue264 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue263)).spr_u2121__u2539_();
               com.spire.presentation.packages.sprmqja recoveredValue265 = recoveredValue264;
               com.spire.presentation.packages.sprvkja recoveredValue266 = ((com.spire.presentation.packages.spryar)(recoveredValue260)).spr_u253D__u253A_((com.spire.presentation.packages.sprgmja)(recoveredValue99), (com.spire.presentation.packages.sprmqja)(recoveredValue265));
               com.spire.presentation.packages.sprvkja recoveredValue267 = recoveredValue266;
               float recoveredValue268 = (recoveredValue16 * 0.4000000059604645F);
               float recoveredValue269 = (recoveredValue73 - recoveredValue268);
               float recoveredValue270 = (recoveredValue269 + recoveredValue41);
               int recoveredValue271 = (int)(recoveredValue270);
               float recoveredValue272 = (recoveredValue16 * 0.4000000059604645F);
               float recoveredValue273 = (recoveredValue81 - recoveredValue272);
               float recoveredValue274 = (recoveredValue273 + recoveredValue49);
               int recoveredValue275 = (int)(recoveredValue274);
               ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u2541__u25A0_((com.spire.presentation.packages.sprvkja)(recoveredValue267), (int)(recoveredValue271), (int)(recoveredValue275));
               return;
            }
         }
      }
   }
}
