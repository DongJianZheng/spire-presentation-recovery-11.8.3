package com.spire.presentation.packages;

import com.spire.presentation.IAutoShape;
import com.spire.presentation.NumberedBulletStyle;
import com.spire.presentation.PlaceholderEx;
import com.spire.presentation.PlaceholderType;
import com.spire.presentation.Shape;

public class sprfiz {
   private sprcxo spr_u2026_;
   private int spr_u203C_;
   private float spr_u201D_;
   private sprrbca spr_u2031_;

   public void spr_u2504__u25A0_/* $VF was: spr┄■ */(sprcxo sprcxo, sprrbca sprrbca) {
      this.spr_u2026_ = sprcxo;
      this.spr_u2031_ = sprrbca;

      try {
         this.spr_u00AE__u2595_/* $VF was: spr®▕ */();
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public void spr_u2158__u2594_/* $VF was: spr⅘▔ */(int i, IAutoShape iautoshape) {
      if (i != 1) {
         PlaceholderEx a = new PlaceholderEx();
         a.spr_u222D__u2156_/* $VF was: spr∭⅖ */(PlaceholderType.BODY);
         ((Shape)iautoshape).spr_u2042_ = a;
      }

      switch (i) {
         case 1:
            PlaceholderEx placeholderex1 = new PlaceholderEx();
            placeholderex1.spr_u222D__u2156_/* $VF was: spr∭⅖ */(PlaceholderType.TITLE);
            ((Shape)iautoshape).spr_u2042_ = placeholderex1;
            return;
         case 2:

            iautoshape.getTextFrame().getParagraphs().get(iautoshape.getTextFrame().getParagraphs().getCount() - 1).setDepth((short)1);
            iautoshape.getTextFrame().getParagraphs().get(iautoshape.getTextFrame().getParagraphs().getCount() - 1).setIndent(0.0F);
            return;
         case 3:
            iautoshape.getTextFrame().getParagraphs().get(iautoshape.getTextFrame().getParagraphs().getCount() - 1).setDepth((short)2);
            iautoshape.getTextFrame().getParagraphs().get(iautoshape.getTextFrame().getParagraphs().getCount() - 1).setIndent(0.0F);
            return;
         case 4:
            iautoshape.getTextFrame().getParagraphs().get(iautoshape.getTextFrame().getParagraphs().getCount() - 1).setDepth((short)3);
            iautoshape.getTextFrame().getParagraphs().get(iautoshape.getTextFrame().getParagraphs().getCount() - 1).setIndent(0.0F);
            return;
         case 5:
            iautoshape.getTextFrame().getParagraphs().get(iautoshape.getTextFrame().getParagraphs().getCount() - 1).setDepth((short)4);
            iautoshape.getTextFrame().getParagraphs().get(iautoshape.getTextFrame().getParagraphs().getCount() - 1).setIndent(0.0F);
            return;
         case 6:
            iautoshape.getTextFrame().getParagraphs().get(iautoshape.getTextFrame().getParagraphs().getCount() - 1).setDepth((short)5);
            iautoshape.getTextFrame().getParagraphs().get(iautoshape.getTextFrame().getParagraphs().getCount() - 1).setIndent(0.0F);
            return;
         default:
            iautoshape.getTextFrame().getParagraphs().get(iautoshape.getTextFrame().getParagraphs().getCount() - 1).setDepth((short)6);
            iautoshape.getTextFrame().getParagraphs().get(iautoshape.getTextFrame().getParagraphs().getCount() - 1).setIndent(0.0F);
      }
   }

   public NumberedBulletStyle spr_u322F__u20E0__u2595_/* $VF was: spr㈯⃠▕ */(int i) {
      if (i == 0) {
         return NumberedBulletStyle.BULLET_ARABIC_PERIOD;
      } else {
         return i != 1 ? NumberedBulletStyle.BULLET_ALPHA_LC_PERIOD : NumberedBulletStyle.BULLET_ROMAN_LC_PERIOD;
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 3 ^ 5;
      int k1 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
      int l1 = (3 ^ 5) << 4 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   private void spr_u00AE__u2595_() throws java.lang.Exception {
      com.spire.presentation.packages.sprrbca recoveredValue0 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
      com.spire.presentation.collections.SlideCollection recoveredValue1 = ((com.spire.presentation.packages.sprrbca)(recoveredValue0)).spr_u250A__u3181_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u203C_;
      com.spire.presentation.ISlide recoveredValue3 = ((com.spire.presentation.collections.SlideCollection)(recoveredValue1)).get((int)(recoveredValue2));
      com.spire.presentation.ISlide recoveredValue4 = recoveredValue3;
      int[] recoveredValue5 = new int[1];
      recoveredValue5[0] = 0;
      int[] recoveredValue6 = recoveredValue5;
      boolean[] recoveredValue7 = new boolean[1];
      recoveredValue7[0] = ((0 & 1) != 0);
      boolean[] recoveredValue8 = recoveredValue7;
      int recoveredValue9 = 0;
      com.spire.presentation.ISlide recoveredValue10 = (com.spire.presentation.ISlide)(recoveredValue4);
      int recoveredValue11 = (int)(recoveredValue9);
      int recoveredValue12 = (int)(0);
      looprecoveredValue13: while (true) {
         com.spire.presentation.packages.sprcxo recoveredValue14 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2026_;
         com.spire.presentation.packages.sprvrx recoveredValue15 = ((com.spire.presentation.packages.sprcxo)(recoveredValue14)).spr_u2476__u2516_();
         int recoveredValue16 = ((com.spire.presentation.packages.sprvrx)(recoveredValue15)).size();
         if (recoveredValue12 >= recoveredValue16) {
            return;
         } else {
            com.spire.presentation.packages.sprcxo recoveredValue17 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2026_;
            com.spire.presentation.packages.sprvrx recoveredValue18 = ((com.spire.presentation.packages.sprcxo)(recoveredValue17)).spr_u2476__u2516_();
            java.lang.Object recoveredValue19 = ((com.spire.presentation.packages.sprvrx)(recoveredValue18)).get((int)(recoveredValue11));
            com.spire.presentation.packages.sprjt recoveredValue20 = (com.spire.presentation.packages.sprjt)(recoveredValue19);
            com.spire.presentation.packages.sprjt recoveredValue21 = recoveredValue20;
            com.spire.presentation.packages.sprrbca recoveredValue22 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
            com.spire.presentation.collections.SlideCollection recoveredValue23 = ((com.spire.presentation.packages.sprrbca)(recoveredValue22)).spr_u250A__u3181_();
            int recoveredValue24 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u203C_;
            com.spire.presentation.ISlide recoveredValue25 = ((com.spire.presentation.collections.SlideCollection)(recoveredValue23)).get((int)(recoveredValue24));
            com.spire.presentation.ISlide recoveredValue26 = recoveredValue25;
            boolean recoveredValue27 = (recoveredValue21 instanceof com.spire.presentation.packages.sprppo);
            if ((recoveredValue27 ? 1 : 0) == 0) {
               boolean recoveredValue28 = (recoveredValue21 instanceof com.spire.presentation.packages.sprkap);
               if ((recoveredValue28 ? 1 : 0) == 0) {
                  boolean recoveredValue29 = (recoveredValue21 instanceof com.spire.presentation.packages.sprhqo);
                  if ((recoveredValue29 ? 1 : 0) == 0) {
                     boolean recoveredValue30 = (recoveredValue21 instanceof com.spire.presentation.packages.sprjap);
                     if ((recoveredValue30 ? 1 : 0) == 0) {
                        int recoveredValue31 = recoveredValue11 + (1);
                        com.spire.presentation.ISlide recoveredValue32 = (com.spire.presentation.ISlide)(recoveredValue26);
                        int recoveredValue33 = (int)(recoveredValue31);
                        int recoveredValue34 = (int)(recoveredValue31);
                        recoveredValue10 = recoveredValue32;
                        recoveredValue11 = recoveredValue33;
                        recoveredValue12 = recoveredValue34;
                        continue looprecoveredValue13;
                     } else {
                        com.spire.presentation.packages.sprjap recoveredValue35 = (com.spire.presentation.packages.sprjap)(recoveredValue21);
                        this.spr_u21A1__u25A0_((com.spire.presentation.packages.sprjap)(recoveredValue35), (com.spire.presentation.ISlide)(recoveredValue26), (int)(recoveredValue11));
                        int recoveredValue36 = recoveredValue11 + (1);
                        com.spire.presentation.ISlide recoveredValue37 = (com.spire.presentation.ISlide)(recoveredValue26);
                        int recoveredValue38 = (int)(recoveredValue36);
                        int recoveredValue39 = (int)(recoveredValue36);
                        recoveredValue10 = recoveredValue37;
                        recoveredValue11 = recoveredValue38;
                        recoveredValue12 = recoveredValue39;
                        continue looprecoveredValue13;
                     }
                  } else {
                     com.spire.presentation.packages.sprhqo recoveredValue40 = (com.spire.presentation.packages.sprhqo)(recoveredValue21);
                     this.spr_u232B__u25A0_((com.spire.presentation.packages.sprhqo)(recoveredValue40), (com.spire.presentation.ISlide)(recoveredValue26), (int[])(recoveredValue6), (int)(recoveredValue11), (boolean[])(recoveredValue8));
                     int recoveredValue41 = recoveredValue11 + (1);
                     com.spire.presentation.ISlide recoveredValue42 = (com.spire.presentation.ISlide)(recoveredValue26);
                     int recoveredValue43 = (int)(recoveredValue41);
                     int recoveredValue44 = (int)(recoveredValue41);
                     recoveredValue10 = recoveredValue42;
                     recoveredValue11 = recoveredValue43;
                     recoveredValue12 = recoveredValue44;
                     continue looprecoveredValue13;
                  }
               } else {
                  this.spr_u2121__u2594_((com.spire.presentation.ISlide)(recoveredValue26));
                  int recoveredValue45 = recoveredValue11 + (1);
                  com.spire.presentation.ISlide recoveredValue46 = (com.spire.presentation.ISlide)(recoveredValue26);
                  int recoveredValue47 = (int)(recoveredValue45);
                  int recoveredValue48 = (int)(recoveredValue45);
                  recoveredValue10 = recoveredValue46;
                  recoveredValue11 = recoveredValue47;
                  recoveredValue12 = recoveredValue48;
                  continue looprecoveredValue13;
               }
            } else {
               com.spire.presentation.packages.sprppo recoveredValue49 = (com.spire.presentation.packages.sprppo)(recoveredValue21);
               this.spr_u2508__u25A0_((com.spire.presentation.packages.sprppo)(recoveredValue49), (com.spire.presentation.ISlide)(recoveredValue26));
               int recoveredValue50 = recoveredValue11 + (1);
               com.spire.presentation.ISlide recoveredValue51 = (com.spire.presentation.ISlide)(recoveredValue26);
               int recoveredValue52 = (int)(recoveredValue50);
               int recoveredValue53 = (int)(recoveredValue50);
               recoveredValue10 = recoveredValue51;
               recoveredValue11 = recoveredValue52;
               recoveredValue12 = recoveredValue53;
               continue looprecoveredValue13;
            }
         }
      }
   }

   private void spr_u2121__u2594_(com.spire.presentation.ISlide arg0) throws java.lang.Exception {
      float recoveredValue0 = 0.0F;
      com.spire.presentation.ShapeCollection recoveredValue1 = ((com.spire.presentation.ISlide)(arg0)).getShapes();
      int recoveredValue2 = ((com.spire.presentation.ShapeCollection)(recoveredValue1)).getCount();
      if (recoveredValue2 == 0) {
         com.spire.presentation.ShapeCollection recoveredValue3 = ((com.spire.presentation.ISlide)(arg0)).getShapes();
         com.spire.presentation.ShapeType recoveredValue4 = com.spire.presentation.ShapeType.LINE;
         com.spire.presentation.packages.sprgeja recoveredValue11 = new com.spire.presentation.packages.sprgeja((float)(0.0F), (float)(recoveredValue0), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getWidth())))), (float)(0.5F));
         com.spire.presentation.IAutoShape recoveredValue12 = ((com.spire.presentation.ShapeCollection)(recoveredValue3)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue4), (com.spire.presentation.packages.sprgeja)(recoveredValue11));
         com.spire.presentation.IAutoShape recoveredValue13 = recoveredValue12;
         com.spire.presentation.TextLineFormat recoveredValue14 = ((com.spire.presentation.IAutoShape)(recoveredValue13)).getLine();
         com.spire.presentation.drawing.FillFormatType recoveredValue15 = com.spire.presentation.drawing.FillFormatType.SOLID;
         ((com.spire.presentation.TextLineFormat)(recoveredValue14)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue15));
         com.spire.presentation.TextLineFormat recoveredValue16 = ((com.spire.presentation.IAutoShape)(recoveredValue13)).getLine();
         com.spire.presentation.drawing.ColorFormat recoveredValue17 = ((com.spire.presentation.TextLineFormat)(recoveredValue16)).getSolidFillColor();
         com.spire.presentation.packages.sprmqja recoveredValue18 = com.spire.presentation.packages.sprmqja.spr_u254B__u25A1_();
         ((com.spire.presentation.drawing.ColorFormat)(recoveredValue17)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue18));
         float recoveredValue19 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
         float recoveredValue20 = (recoveredValue19 + 30.0F);
         ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_ = recoveredValue20;
         return;
      } else {
         com.spire.presentation.ShapeCollection recoveredValue21 = ((com.spire.presentation.ISlide)(arg0)).getShapes();
         com.spire.presentation.ShapeCollection recoveredValue22 = ((com.spire.presentation.ISlide)(arg0)).getShapes();
         int recoveredValue23 = ((com.spire.presentation.ShapeCollection)(recoveredValue22)).getCount();
         int recoveredValue24 = (recoveredValue23 - 1);
         com.spire.presentation.IShape recoveredValue25 = ((com.spire.presentation.ShapeCollection)(recoveredValue21)).get((int)(recoveredValue24));
         com.spire.presentation.IShape recoveredValue26 = recoveredValue25;
         float recoveredValue27 = ((com.spire.presentation.IShape)(recoveredValue25)).getTop();
         float recoveredValue28 = ((com.spire.presentation.IShape)(recoveredValue26)).getHeight();
         float recoveredValue29 = (recoveredValue27 + recoveredValue28);
         float recoveredValue30 = (recoveredValue29 + 30.0F);
         float recoveredValue31 = recoveredValue30;
         com.spire.presentation.ShapeCollection recoveredValue32 = ((com.spire.presentation.ISlide)(arg0)).getShapes();
         com.spire.presentation.ShapeType recoveredValue33 = com.spire.presentation.ShapeType.LINE;
         com.spire.presentation.packages.sprgeja recoveredValue40 = new com.spire.presentation.packages.sprgeja((float)(0.0F), (float)(recoveredValue31), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getWidth())))), (float)(0.5F));
         com.spire.presentation.IAutoShape recoveredValue41 = ((com.spire.presentation.ShapeCollection)(recoveredValue32)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue33), (com.spire.presentation.packages.sprgeja)(recoveredValue40));
         com.spire.presentation.IAutoShape recoveredValue42 = recoveredValue41;
         com.spire.presentation.TextLineFormat recoveredValue43 = ((com.spire.presentation.IAutoShape)(recoveredValue42)).getLine();
         com.spire.presentation.drawing.FillFormatType recoveredValue44 = com.spire.presentation.drawing.FillFormatType.SOLID;
         ((com.spire.presentation.TextLineFormat)(recoveredValue43)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue44));
         com.spire.presentation.TextLineFormat recoveredValue45 = ((com.spire.presentation.IAutoShape)(recoveredValue42)).getLine();
         com.spire.presentation.drawing.ColorFormat recoveredValue46 = ((com.spire.presentation.TextLineFormat)(recoveredValue45)).getSolidFillColor();
         com.spire.presentation.packages.sprmqja recoveredValue47 = com.spire.presentation.packages.sprmqja.spr_u254B__u25A1_();
         ((com.spire.presentation.drawing.ColorFormat)(recoveredValue46)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue47));
         float recoveredValue48 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
         float recoveredValue49 = (recoveredValue48 + 30.0F);
         ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_ = recoveredValue49;
         return;
      }
   }

   private void spr_u232B__u25A0_(com.spire.presentation.packages.sprhqo arg0, com.spire.presentation.ISlide arg1, int[] arg2, int arg3, boolean[] arg4) throws java.lang.Exception {
      com.spire.presentation.ISlide[] recoveredValue0 = new com.spire.presentation.ISlide[1];
      ((java.lang.Object[])(recoveredValue0))[0] = arg1;
      com.spire.presentation.ISlide[] recoveredValue1 = recoveredValue0;
      float recoveredValue2 = this.spr_u2513__u2595_((com.spire.presentation.ISlide[])(recoveredValue1));
      float recoveredValue3 = recoveredValue2;
      com.spire.presentation.ISlide recoveredValue4 = recoveredValue1[0];
      com.spire.presentation.ISlide recoveredValue5 = recoveredValue4;
      com.spire.presentation.ShapeCollection recoveredValue6 = ((com.spire.presentation.ISlide)(recoveredValue4)).getShapes();
      com.spire.presentation.ShapeType recoveredValue7 = com.spire.presentation.ShapeType.RECTANGLE;
      com.spire.presentation.packages.sprgeja recoveredValue19 = new com.spire.presentation.packages.sprgeja((float)(0.0F), (float)(recoveredValue3), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getWidth())))), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getHeight())))));
      com.spire.presentation.IAutoShape recoveredValue20 = ((com.spire.presentation.ShapeCollection)(recoveredValue6)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue7), (com.spire.presentation.packages.sprgeja)(recoveredValue19));
      com.spire.presentation.IAutoShape recoveredValue21 = recoveredValue20;
      if (arg0 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprvrx recoveredValue22 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u21C6__u2516_();
         int recoveredValue23 = ((com.spire.presentation.packages.sprvrx)(recoveredValue22)).size();
         if (recoveredValue23 <= 0) {
            return;
         } else {
            com.spire.presentation.drawing.FillFormat recoveredValue24 = ((com.spire.presentation.IAutoShape)(recoveredValue21)).getFill();
            com.spire.presentation.drawing.FillFormatType recoveredValue25 = com.spire.presentation.drawing.FillFormatType.NONE;
            ((com.spire.presentation.drawing.FillFormat)(recoveredValue24)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue25));
            com.spire.presentation.TextLineFormat recoveredValue26 = ((com.spire.presentation.IAutoShape)(recoveredValue21)).getLine();
            com.spire.presentation.drawing.FillFormatType recoveredValue27 = com.spire.presentation.drawing.FillFormatType.NONE;
            ((com.spire.presentation.TextLineFormat)(recoveredValue26)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue27));
            com.spire.presentation.ITextFrameProperties recoveredValue28 = ((com.spire.presentation.IAutoShape)(recoveredValue21)).getTextFrame();
            java.lang.String recoveredValue29 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue28)).getText();
            boolean recoveredValue30 = ((java.lang.String)(recoveredValue29)).isEmpty();
            if ((recoveredValue30 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprizo recoveredValue31 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u00AE__u251A_();
               if (recoveredValue31 == null) {
                  com.spire.presentation.ParagraphEx recoveredValue33 = new com.spire.presentation.ParagraphEx();
                  com.spire.presentation.ParagraphEx recoveredValue34 = recoveredValue33;
                  com.spire.presentation.TextAlignmentType recoveredValue35 = com.spire.presentation.TextAlignmentType.LEFT;
                  ((com.spire.presentation.ParagraphEx)(recoveredValue34)).setAlignment((com.spire.presentation.TextAlignmentType)(recoveredValue35));
                  com.spire.presentation.ITextFrameProperties recoveredValue36 = ((com.spire.presentation.IAutoShape)(recoveredValue21)).getTextFrame();
                  com.spire.presentation.collections.ParagraphCollection recoveredValue37 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue36)).getParagraphs();
                  int recoveredValue38 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue37)).append((com.spire.presentation.ParagraphEx)(recoveredValue34));
                  int recoveredValue39 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u2155__u2516_();
                  ((com.spire.presentation.packages.sprfiz)(this)).spr_u2158__u2594_((int)(recoveredValue39), (com.spire.presentation.IAutoShape)(recoveredValue21));
                  com.spire.presentation.packages.sprvrx recoveredValue40 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u21C6__u2516_();
                  int recoveredValue41 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u2155__u2516_();
                  this.spr_u233E__u2595_((com.spire.presentation.IAutoShape)(recoveredValue21), (com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprbv>)(recoveredValue40), (int)(recoveredValue41), (com.spire.presentation.ISlide)(recoveredValue5), (com.spire.presentation.ParagraphEx)(recoveredValue34));
                  com.spire.presentation.ShapeCollection recoveredValue42 = ((com.spire.presentation.ISlide)(recoveredValue5)).getShapes();
                  com.spire.presentation.ShapeCollection recoveredValue43 = ((com.spire.presentation.ISlide)(recoveredValue5)).getShapes();
                  int recoveredValue44 = ((com.spire.presentation.ShapeCollection)(recoveredValue43)).getCount();
                  int recoveredValue45 = (recoveredValue44 - 1);
                  com.spire.presentation.IShape recoveredValue46 = ((com.spire.presentation.ShapeCollection)(recoveredValue42)).get((int)(recoveredValue45));
                  if (((java.lang.Object)(recoveredValue21)) == ((java.lang.Object)(recoveredValue46))) {
                     com.spire.presentation.packages.sprtwo recoveredValue47 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u2512__u2516_();
                     this.spr_u203C__u25A0_((com.spire.presentation.packages.sprtwo)(recoveredValue47), (com.spire.presentation.IAutoShape)(recoveredValue21), (int[])(arg2), (int)(arg3), (boolean[])(arg4));
                     com.spire.presentation.drawing.FillFormat recoveredValue48 = ((com.spire.presentation.IAutoShape)(recoveredValue21)).getFill();
                     com.spire.presentation.drawing.FillFormatType recoveredValue49 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue48)).getFillType();
                     com.spire.presentation.drawing.FillFormatType recoveredValue50 = com.spire.presentation.drawing.FillFormatType.PICTURE;
                     if (((java.lang.Object)(recoveredValue49)) == ((java.lang.Object)(recoveredValue50))) {
                        return;
                     } else {
                        com.spire.presentation.ITextFrameProperties recoveredValue51 = ((com.spire.presentation.IAutoShape)(recoveredValue21)).getTextFrame();
                        com.spire.presentation.TextAnchorType recoveredValue52 = com.spire.presentation.TextAnchorType.TOP;
                        ((com.spire.presentation.ITextFrameProperties)(recoveredValue51)).setAnchoringType((com.spire.presentation.TextAnchorType)(recoveredValue52));
                        com.spire.presentation.ITextFrameProperties recoveredValue53 = ((com.spire.presentation.IAutoShape)(recoveredValue21)).getTextFrame();
                        com.spire.presentation.TextAutofitType recoveredValue54 = com.spire.presentation.TextAutofitType.SHAPE;
                        ((com.spire.presentation.ITextFrameProperties)(recoveredValue53)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue54));
                        return;
                     }
                  } else {
                     com.spire.presentation.ShapeCollection recoveredValue55 = ((com.spire.presentation.ISlide)(recoveredValue5)).getShapes();
                     com.spire.presentation.ShapeCollection recoveredValue56 = ((com.spire.presentation.ISlide)(recoveredValue5)).getShapes();
                     int recoveredValue57 = ((com.spire.presentation.ShapeCollection)(recoveredValue56)).getCount();
                     int recoveredValue58 = (recoveredValue57 - 1);
                     com.spire.presentation.IShape recoveredValue59 = ((com.spire.presentation.ShapeCollection)(recoveredValue55)).get((int)(recoveredValue58));
                     com.spire.presentation.IAutoShape recoveredValue60 = (com.spire.presentation.IAutoShape)((java.lang.Object)(recoveredValue59));
                     com.spire.presentation.IAutoShape recoveredValue61 = recoveredValue60;
                     int recoveredValue62 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u2155__u2516_();
                     ((com.spire.presentation.packages.sprfiz)(this)).spr_u2158__u2594_((int)(recoveredValue62), (com.spire.presentation.IAutoShape)(recoveredValue61));
                     com.spire.presentation.packages.sprtwo recoveredValue63 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u2512__u2516_();
                     this.spr_u203C__u25A0_((com.spire.presentation.packages.sprtwo)(recoveredValue63), (com.spire.presentation.IAutoShape)(recoveredValue61), (int[])(arg2), (int)(arg3), (boolean[])(arg4));
                     com.spire.presentation.drawing.FillFormat recoveredValue64 = ((com.spire.presentation.IAutoShape)(recoveredValue61)).getFill();
                     com.spire.presentation.drawing.FillFormatType recoveredValue65 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue64)).getFillType();
                     com.spire.presentation.drawing.FillFormatType recoveredValue66 = com.spire.presentation.drawing.FillFormatType.PICTURE;
                     if (((java.lang.Object)(recoveredValue65)) == ((java.lang.Object)(recoveredValue66))) {
                        return;
                     } else {
                        com.spire.presentation.ITextFrameProperties recoveredValue67 = ((com.spire.presentation.IAutoShape)(recoveredValue61)).getTextFrame();
                        com.spire.presentation.TextAnchorType recoveredValue68 = com.spire.presentation.TextAnchorType.TOP;
                        ((com.spire.presentation.ITextFrameProperties)(recoveredValue67)).setAnchoringType((com.spire.presentation.TextAnchorType)(recoveredValue68));
                        com.spire.presentation.ITextFrameProperties recoveredValue69 = ((com.spire.presentation.IAutoShape)(recoveredValue61)).getTextFrame();
                        com.spire.presentation.TextAutofitType recoveredValue70 = com.spire.presentation.TextAutofitType.SHAPE;
                        ((com.spire.presentation.ITextFrameProperties)(recoveredValue69)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue70));
                        return;
                     }
                  }
               } else {
                  com.spire.presentation.ParagraphEx recoveredValue72 = new com.spire.presentation.ParagraphEx();
                  com.spire.presentation.ParagraphEx recoveredValue73 = recoveredValue72;
                  com.spire.presentation.TextAlignmentType recoveredValue74 = com.spire.presentation.TextAlignmentType.LEFT;
                  ((com.spire.presentation.ParagraphEx)(recoveredValue73)).setAlignment((com.spire.presentation.TextAlignmentType)(recoveredValue74));
                  com.spire.presentation.ITextFrameProperties recoveredValue75 = ((com.spire.presentation.IAutoShape)(recoveredValue21)).getTextFrame();
                  com.spire.presentation.collections.ParagraphCollection recoveredValue76 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue75)).getParagraphs();
                  int recoveredValue77 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue76)).append((com.spire.presentation.ParagraphEx)(recoveredValue73));
                  int recoveredValue78 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u2155__u2516_();
                  ((com.spire.presentation.packages.sprfiz)(this)).spr_u2158__u2594_((int)(recoveredValue78), (com.spire.presentation.IAutoShape)(recoveredValue21));
                  com.spire.presentation.packages.sprvrx recoveredValue79 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u21C6__u2516_();
                  int recoveredValue80 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u2155__u2516_();
                  this.spr_u233E__u2595_((com.spire.presentation.IAutoShape)(recoveredValue21), (com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprbv>)(recoveredValue79), (int)(recoveredValue80), (com.spire.presentation.ISlide)(recoveredValue5), (com.spire.presentation.ParagraphEx)(recoveredValue73));
                  com.spire.presentation.ShapeCollection recoveredValue81 = ((com.spire.presentation.ISlide)(recoveredValue5)).getShapes();
                  com.spire.presentation.ShapeCollection recoveredValue82 = ((com.spire.presentation.ISlide)(recoveredValue5)).getShapes();
                  int recoveredValue83 = ((com.spire.presentation.ShapeCollection)(recoveredValue82)).getCount();
                  int recoveredValue84 = (recoveredValue83 - 1);
                  com.spire.presentation.IShape recoveredValue85 = ((com.spire.presentation.ShapeCollection)(recoveredValue81)).get((int)(recoveredValue84));
                  if (((java.lang.Object)(recoveredValue21)) == ((java.lang.Object)(recoveredValue85))) {
                     com.spire.presentation.packages.sprtwo recoveredValue86 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u2512__u2516_();
                     this.spr_u203C__u25A0_((com.spire.presentation.packages.sprtwo)(recoveredValue86), (com.spire.presentation.IAutoShape)(recoveredValue21), (int[])(arg2), (int)(arg3), (boolean[])(arg4));
                     com.spire.presentation.drawing.FillFormat recoveredValue87 = ((com.spire.presentation.IAutoShape)(recoveredValue21)).getFill();
                     com.spire.presentation.drawing.FillFormatType recoveredValue88 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue87)).getFillType();
                     com.spire.presentation.drawing.FillFormatType recoveredValue89 = com.spire.presentation.drawing.FillFormatType.PICTURE;
                     if (((java.lang.Object)(recoveredValue88)) == ((java.lang.Object)(recoveredValue89))) {
                        return;
                     } else {
                        com.spire.presentation.ITextFrameProperties recoveredValue90 = ((com.spire.presentation.IAutoShape)(recoveredValue21)).getTextFrame();
                        com.spire.presentation.TextAnchorType recoveredValue91 = com.spire.presentation.TextAnchorType.TOP;
                        ((com.spire.presentation.ITextFrameProperties)(recoveredValue90)).setAnchoringType((com.spire.presentation.TextAnchorType)(recoveredValue91));
                        com.spire.presentation.ITextFrameProperties recoveredValue92 = ((com.spire.presentation.IAutoShape)(recoveredValue21)).getTextFrame();
                        com.spire.presentation.TextAutofitType recoveredValue93 = com.spire.presentation.TextAutofitType.SHAPE;
                        ((com.spire.presentation.ITextFrameProperties)(recoveredValue92)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue93));
                        return;
                     }
                  } else {
                     com.spire.presentation.ShapeCollection recoveredValue94 = ((com.spire.presentation.ISlide)(recoveredValue5)).getShapes();
                     com.spire.presentation.ShapeCollection recoveredValue95 = ((com.spire.presentation.ISlide)(recoveredValue5)).getShapes();
                     int recoveredValue96 = ((com.spire.presentation.ShapeCollection)(recoveredValue95)).getCount();
                     int recoveredValue97 = (recoveredValue96 - 1);
                     com.spire.presentation.IShape recoveredValue98 = ((com.spire.presentation.ShapeCollection)(recoveredValue94)).get((int)(recoveredValue97));
                     com.spire.presentation.IAutoShape recoveredValue99 = (com.spire.presentation.IAutoShape)((java.lang.Object)(recoveredValue98));
                     com.spire.presentation.IAutoShape recoveredValue100 = recoveredValue99;
                     int recoveredValue101 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u2155__u2516_();
                     ((com.spire.presentation.packages.sprfiz)(this)).spr_u2158__u2594_((int)(recoveredValue101), (com.spire.presentation.IAutoShape)(recoveredValue100));
                     com.spire.presentation.packages.sprtwo recoveredValue102 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u2512__u2516_();
                     this.spr_u203C__u25A0_((com.spire.presentation.packages.sprtwo)(recoveredValue102), (com.spire.presentation.IAutoShape)(recoveredValue100), (int[])(arg2), (int)(arg3), (boolean[])(arg4));
                     com.spire.presentation.drawing.FillFormat recoveredValue103 = ((com.spire.presentation.IAutoShape)(recoveredValue100)).getFill();
                     com.spire.presentation.drawing.FillFormatType recoveredValue104 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue103)).getFillType();
                     com.spire.presentation.drawing.FillFormatType recoveredValue105 = com.spire.presentation.drawing.FillFormatType.PICTURE;
                     if (((java.lang.Object)(recoveredValue104)) == ((java.lang.Object)(recoveredValue105))) {
                        return;
                     } else {
                        com.spire.presentation.ITextFrameProperties recoveredValue106 = ((com.spire.presentation.IAutoShape)(recoveredValue100)).getTextFrame();
                        com.spire.presentation.TextAnchorType recoveredValue107 = com.spire.presentation.TextAnchorType.TOP;
                        ((com.spire.presentation.ITextFrameProperties)(recoveredValue106)).setAnchoringType((com.spire.presentation.TextAnchorType)(recoveredValue107));
                        com.spire.presentation.ITextFrameProperties recoveredValue108 = ((com.spire.presentation.IAutoShape)(recoveredValue100)).getTextFrame();
                        com.spire.presentation.TextAutofitType recoveredValue109 = com.spire.presentation.TextAutofitType.SHAPE;
                        ((com.spire.presentation.ITextFrameProperties)(recoveredValue108)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue109));
                        return;
                     }
                  }
               }
            } else {
               com.spire.presentation.ITextFrameProperties recoveredValue110 = ((com.spire.presentation.IAutoShape)(recoveredValue21)).getTextFrame();
               com.spire.presentation.collections.ParagraphCollection recoveredValue111 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue110)).getParagraphs();
               ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue111)).clear();
               com.spire.presentation.packages.sprizo recoveredValue112 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u00AE__u251A_();
               if (recoveredValue112 == null) {
                  com.spire.presentation.ParagraphEx recoveredValue114 = new com.spire.presentation.ParagraphEx();
                  com.spire.presentation.ParagraphEx recoveredValue115 = recoveredValue114;
                  com.spire.presentation.TextAlignmentType recoveredValue116 = com.spire.presentation.TextAlignmentType.LEFT;
                  ((com.spire.presentation.ParagraphEx)(recoveredValue115)).setAlignment((com.spire.presentation.TextAlignmentType)(recoveredValue116));
                  com.spire.presentation.ITextFrameProperties recoveredValue117 = ((com.spire.presentation.IAutoShape)(recoveredValue21)).getTextFrame();
                  com.spire.presentation.collections.ParagraphCollection recoveredValue118 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue117)).getParagraphs();
                  int recoveredValue119 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue118)).append((com.spire.presentation.ParagraphEx)(recoveredValue115));
                  int recoveredValue120 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u2155__u2516_();
                  ((com.spire.presentation.packages.sprfiz)(this)).spr_u2158__u2594_((int)(recoveredValue120), (com.spire.presentation.IAutoShape)(recoveredValue21));
                  com.spire.presentation.packages.sprvrx recoveredValue121 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u21C6__u2516_();
                  int recoveredValue122 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u2155__u2516_();
                  this.spr_u233E__u2595_((com.spire.presentation.IAutoShape)(recoveredValue21), (com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprbv>)(recoveredValue121), (int)(recoveredValue122), (com.spire.presentation.ISlide)(recoveredValue5), (com.spire.presentation.ParagraphEx)(recoveredValue115));
                  com.spire.presentation.ShapeCollection recoveredValue123 = ((com.spire.presentation.ISlide)(recoveredValue5)).getShapes();
                  com.spire.presentation.ShapeCollection recoveredValue124 = ((com.spire.presentation.ISlide)(recoveredValue5)).getShapes();
                  int recoveredValue125 = ((com.spire.presentation.ShapeCollection)(recoveredValue124)).getCount();
                  int recoveredValue126 = (recoveredValue125 - 1);
                  com.spire.presentation.IShape recoveredValue127 = ((com.spire.presentation.ShapeCollection)(recoveredValue123)).get((int)(recoveredValue126));
                  if (((java.lang.Object)(recoveredValue21)) == ((java.lang.Object)(recoveredValue127))) {
                     com.spire.presentation.packages.sprtwo recoveredValue128 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u2512__u2516_();
                     this.spr_u203C__u25A0_((com.spire.presentation.packages.sprtwo)(recoveredValue128), (com.spire.presentation.IAutoShape)(recoveredValue21), (int[])(arg2), (int)(arg3), (boolean[])(arg4));
                     com.spire.presentation.drawing.FillFormat recoveredValue129 = ((com.spire.presentation.IAutoShape)(recoveredValue21)).getFill();
                     com.spire.presentation.drawing.FillFormatType recoveredValue130 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue129)).getFillType();
                     com.spire.presentation.drawing.FillFormatType recoveredValue131 = com.spire.presentation.drawing.FillFormatType.PICTURE;
                     if (((java.lang.Object)(recoveredValue130)) == ((java.lang.Object)(recoveredValue131))) {
                        return;
                     } else {
                        com.spire.presentation.ITextFrameProperties recoveredValue132 = ((com.spire.presentation.IAutoShape)(recoveredValue21)).getTextFrame();
                        com.spire.presentation.TextAnchorType recoveredValue133 = com.spire.presentation.TextAnchorType.TOP;
                        ((com.spire.presentation.ITextFrameProperties)(recoveredValue132)).setAnchoringType((com.spire.presentation.TextAnchorType)(recoveredValue133));
                        com.spire.presentation.ITextFrameProperties recoveredValue134 = ((com.spire.presentation.IAutoShape)(recoveredValue21)).getTextFrame();
                        com.spire.presentation.TextAutofitType recoveredValue135 = com.spire.presentation.TextAutofitType.SHAPE;
                        ((com.spire.presentation.ITextFrameProperties)(recoveredValue134)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue135));
                        return;
                     }
                  } else {
                     com.spire.presentation.ShapeCollection recoveredValue136 = ((com.spire.presentation.ISlide)(recoveredValue5)).getShapes();
                     com.spire.presentation.ShapeCollection recoveredValue137 = ((com.spire.presentation.ISlide)(recoveredValue5)).getShapes();
                     int recoveredValue138 = ((com.spire.presentation.ShapeCollection)(recoveredValue137)).getCount();
                     int recoveredValue139 = (recoveredValue138 - 1);
                     com.spire.presentation.IShape recoveredValue140 = ((com.spire.presentation.ShapeCollection)(recoveredValue136)).get((int)(recoveredValue139));
                     com.spire.presentation.IAutoShape recoveredValue141 = (com.spire.presentation.IAutoShape)((java.lang.Object)(recoveredValue140));
                     com.spire.presentation.IAutoShape recoveredValue142 = recoveredValue141;
                     int recoveredValue143 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u2155__u2516_();
                     ((com.spire.presentation.packages.sprfiz)(this)).spr_u2158__u2594_((int)(recoveredValue143), (com.spire.presentation.IAutoShape)(recoveredValue142));
                     com.spire.presentation.packages.sprtwo recoveredValue144 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u2512__u2516_();
                     this.spr_u203C__u25A0_((com.spire.presentation.packages.sprtwo)(recoveredValue144), (com.spire.presentation.IAutoShape)(recoveredValue142), (int[])(arg2), (int)(arg3), (boolean[])(arg4));
                     com.spire.presentation.drawing.FillFormat recoveredValue145 = ((com.spire.presentation.IAutoShape)(recoveredValue142)).getFill();
                     com.spire.presentation.drawing.FillFormatType recoveredValue146 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue145)).getFillType();
                     com.spire.presentation.drawing.FillFormatType recoveredValue147 = com.spire.presentation.drawing.FillFormatType.PICTURE;
                     if (((java.lang.Object)(recoveredValue146)) == ((java.lang.Object)(recoveredValue147))) {
                        return;
                     } else {
                        com.spire.presentation.ITextFrameProperties recoveredValue148 = ((com.spire.presentation.IAutoShape)(recoveredValue142)).getTextFrame();
                        com.spire.presentation.TextAnchorType recoveredValue149 = com.spire.presentation.TextAnchorType.TOP;
                        ((com.spire.presentation.ITextFrameProperties)(recoveredValue148)).setAnchoringType((com.spire.presentation.TextAnchorType)(recoveredValue149));
                        com.spire.presentation.ITextFrameProperties recoveredValue150 = ((com.spire.presentation.IAutoShape)(recoveredValue142)).getTextFrame();
                        com.spire.presentation.TextAutofitType recoveredValue151 = com.spire.presentation.TextAutofitType.SHAPE;
                        ((com.spire.presentation.ITextFrameProperties)(recoveredValue150)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue151));
                        return;
                     }
                  }
               } else {
                  com.spire.presentation.ParagraphEx recoveredValue153 = new com.spire.presentation.ParagraphEx();
                  com.spire.presentation.ParagraphEx recoveredValue154 = recoveredValue153;
                  com.spire.presentation.TextAlignmentType recoveredValue155 = com.spire.presentation.TextAlignmentType.LEFT;
                  ((com.spire.presentation.ParagraphEx)(recoveredValue154)).setAlignment((com.spire.presentation.TextAlignmentType)(recoveredValue155));
                  com.spire.presentation.ITextFrameProperties recoveredValue156 = ((com.spire.presentation.IAutoShape)(recoveredValue21)).getTextFrame();
                  com.spire.presentation.collections.ParagraphCollection recoveredValue157 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue156)).getParagraphs();
                  int recoveredValue158 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue157)).append((com.spire.presentation.ParagraphEx)(recoveredValue154));
                  int recoveredValue159 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u2155__u2516_();
                  ((com.spire.presentation.packages.sprfiz)(this)).spr_u2158__u2594_((int)(recoveredValue159), (com.spire.presentation.IAutoShape)(recoveredValue21));
                  com.spire.presentation.packages.sprvrx recoveredValue160 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u21C6__u2516_();
                  int recoveredValue161 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u2155__u2516_();
                  this.spr_u233E__u2595_((com.spire.presentation.IAutoShape)(recoveredValue21), (com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprbv>)(recoveredValue160), (int)(recoveredValue161), (com.spire.presentation.ISlide)(recoveredValue5), (com.spire.presentation.ParagraphEx)(recoveredValue154));
                  com.spire.presentation.ShapeCollection recoveredValue162 = ((com.spire.presentation.ISlide)(recoveredValue5)).getShapes();
                  com.spire.presentation.ShapeCollection recoveredValue163 = ((com.spire.presentation.ISlide)(recoveredValue5)).getShapes();
                  int recoveredValue164 = ((com.spire.presentation.ShapeCollection)(recoveredValue163)).getCount();
                  int recoveredValue165 = (recoveredValue164 - 1);
                  com.spire.presentation.IShape recoveredValue166 = ((com.spire.presentation.ShapeCollection)(recoveredValue162)).get((int)(recoveredValue165));
                  if (((java.lang.Object)(recoveredValue21)) == ((java.lang.Object)(recoveredValue166))) {
                     com.spire.presentation.packages.sprtwo recoveredValue167 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u2512__u2516_();
                     this.spr_u203C__u25A0_((com.spire.presentation.packages.sprtwo)(recoveredValue167), (com.spire.presentation.IAutoShape)(recoveredValue21), (int[])(arg2), (int)(arg3), (boolean[])(arg4));
                     com.spire.presentation.drawing.FillFormat recoveredValue168 = ((com.spire.presentation.IAutoShape)(recoveredValue21)).getFill();
                     com.spire.presentation.drawing.FillFormatType recoveredValue169 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue168)).getFillType();
                     com.spire.presentation.drawing.FillFormatType recoveredValue170 = com.spire.presentation.drawing.FillFormatType.PICTURE;
                     if (((java.lang.Object)(recoveredValue169)) == ((java.lang.Object)(recoveredValue170))) {
                        return;
                     } else {
                        com.spire.presentation.ITextFrameProperties recoveredValue171 = ((com.spire.presentation.IAutoShape)(recoveredValue21)).getTextFrame();
                        com.spire.presentation.TextAnchorType recoveredValue172 = com.spire.presentation.TextAnchorType.TOP;
                        ((com.spire.presentation.ITextFrameProperties)(recoveredValue171)).setAnchoringType((com.spire.presentation.TextAnchorType)(recoveredValue172));
                        com.spire.presentation.ITextFrameProperties recoveredValue173 = ((com.spire.presentation.IAutoShape)(recoveredValue21)).getTextFrame();
                        com.spire.presentation.TextAutofitType recoveredValue174 = com.spire.presentation.TextAutofitType.SHAPE;
                        ((com.spire.presentation.ITextFrameProperties)(recoveredValue173)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue174));
                        return;
                     }
                  } else {
                     com.spire.presentation.ShapeCollection recoveredValue175 = ((com.spire.presentation.ISlide)(recoveredValue5)).getShapes();
                     com.spire.presentation.ShapeCollection recoveredValue176 = ((com.spire.presentation.ISlide)(recoveredValue5)).getShapes();
                     int recoveredValue177 = ((com.spire.presentation.ShapeCollection)(recoveredValue176)).getCount();
                     int recoveredValue178 = (recoveredValue177 - 1);
                     com.spire.presentation.IShape recoveredValue179 = ((com.spire.presentation.ShapeCollection)(recoveredValue175)).get((int)(recoveredValue178));
                     com.spire.presentation.IAutoShape recoveredValue180 = (com.spire.presentation.IAutoShape)((java.lang.Object)(recoveredValue179));
                     com.spire.presentation.IAutoShape recoveredValue181 = recoveredValue180;
                     int recoveredValue182 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u2155__u2516_();
                     ((com.spire.presentation.packages.sprfiz)(this)).spr_u2158__u2594_((int)(recoveredValue182), (com.spire.presentation.IAutoShape)(recoveredValue181));
                     com.spire.presentation.packages.sprtwo recoveredValue183 = ((com.spire.presentation.packages.sprhqo)(arg0)).spr_u2512__u2516_();
                     this.spr_u203C__u25A0_((com.spire.presentation.packages.sprtwo)(recoveredValue183), (com.spire.presentation.IAutoShape)(recoveredValue181), (int[])(arg2), (int)(arg3), (boolean[])(arg4));
                     com.spire.presentation.drawing.FillFormat recoveredValue184 = ((com.spire.presentation.IAutoShape)(recoveredValue181)).getFill();
                     com.spire.presentation.drawing.FillFormatType recoveredValue185 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue184)).getFillType();
                     com.spire.presentation.drawing.FillFormatType recoveredValue186 = com.spire.presentation.drawing.FillFormatType.PICTURE;
                     if (((java.lang.Object)(recoveredValue185)) == ((java.lang.Object)(recoveredValue186))) {
                        return;
                     } else {
                        com.spire.presentation.ITextFrameProperties recoveredValue187 = ((com.spire.presentation.IAutoShape)(recoveredValue181)).getTextFrame();
                        com.spire.presentation.TextAnchorType recoveredValue188 = com.spire.presentation.TextAnchorType.TOP;
                        ((com.spire.presentation.ITextFrameProperties)(recoveredValue187)).setAnchoringType((com.spire.presentation.TextAnchorType)(recoveredValue188));
                        com.spire.presentation.ITextFrameProperties recoveredValue189 = ((com.spire.presentation.IAutoShape)(recoveredValue181)).getTextFrame();
                        com.spire.presentation.TextAutofitType recoveredValue190 = com.spire.presentation.TextAutofitType.SHAPE;
                        ((com.spire.presentation.ITextFrameProperties)(recoveredValue189)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue190));
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u2508__u25A0_(com.spire.presentation.packages.sprppo arg0, com.spire.presentation.ISlide arg1) throws java.lang.Exception {
      com.spire.presentation.ISlide[] recoveredValue0 = new com.spire.presentation.ISlide[1];
      ((java.lang.Object[])(recoveredValue0))[0] = arg1;
      com.spire.presentation.ISlide[] recoveredValue1 = recoveredValue0;
      float recoveredValue2 = this.spr_u2513__u2595_((com.spire.presentation.ISlide[])(recoveredValue1));
      float recoveredValue3 = recoveredValue2;
      com.spire.presentation.ISlide recoveredValue4 = recoveredValue1[0];
      com.spire.presentation.ISlide recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprtvp recoveredValue6 = ((com.spire.presentation.packages.sprppo)(arg0)).spr_u258F__u2516_();
      int recoveredValue7 = ((com.spire.presentation.packages.sprtvp)(recoveredValue6)).spr_u2593__u00AC_();
      int recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprvrx recoveredValue9 = ((com.spire.presentation.packages.sprppo)(arg0)).spr_u21A1__u224B_();
      int recoveredValue10 = ((com.spire.presentation.packages.sprvrx)(recoveredValue9)).size();
      int recoveredValue11 = recoveredValue10;
      java.lang.Double[] recoveredValue12 = new java.lang.Double[recoveredValue8];
      java.lang.Double[] recoveredValue13 = recoveredValue12;
      java.lang.Double[] recoveredValue14 = new java.lang.Double[recoveredValue11];
      java.lang.Double[] recoveredValue15 = recoveredValue14;
      com.spire.presentation.packages.sprrbca recoveredValue16 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
      com.spire.presentation.SlideSize recoveredValue17 = ((com.spire.presentation.packages.sprrbca)(recoveredValue16)).spr_u2539__u2589_();
      java.awt.geom.Dimension2D recoveredValue18 = ((com.spire.presentation.SlideSize)(recoveredValue17)).getSize();
      double recoveredValue19 = ((java.awt.geom.Dimension2D)(recoveredValue18)).getWidth();
      double recoveredValue20 = (double)(recoveredValue8);
      double recoveredValue21 = (recoveredValue19 / recoveredValue20);
      double recoveredValue22 = recoveredValue21;
      int recoveredValue23 = 0;
      int recoveredValue24 = (int)(recoveredValue23);
      int recoveredValue25 = (int)(0);
      looprecoveredValue26: while (true) {
         if (recoveredValue25 >= recoveredValue8) {
            int recoveredValue27 = 0;
            int recoveredValue28 = (int)(recoveredValue27);
            int recoveredValue29 = (int)(0);
            looprecoveredValue30: while (true) {
               if (recoveredValue29 >= recoveredValue11) {
                  com.spire.presentation.ShapeCollection recoveredValue31 = ((com.spire.presentation.ISlide)(recoveredValue5)).getShapes();
                  com.spire.presentation.ITable recoveredValue32 = ((com.spire.presentation.ShapeCollection)(recoveredValue31)).appendTable((float)(0.0F), (float)(recoveredValue3), (java.lang.Double[])(recoveredValue13), (java.lang.Double[])(recoveredValue15));
                  com.spire.presentation.ITable recoveredValue33 = recoveredValue32;
                  this.spr_u253B__u2595_((com.spire.presentation.packages.sprppo)(arg0), (com.spire.presentation.ITable)(recoveredValue33));
                  return;
               } else {
                  java.lang.Double recoveredValue34 = java.lang.Double.valueOf((double)(1.0D));
                  int recoveredValue35 = recoveredValue28 + (1);
                  ((java.lang.Object[])(recoveredValue15))[recoveredValue28] = recoveredValue34;
                  int recoveredValue36 = (int)(recoveredValue35);
                  int recoveredValue37 = (int)(recoveredValue35);
                  recoveredValue28 = recoveredValue36;
                  recoveredValue29 = recoveredValue37;
                  continue looprecoveredValue30;
               }
            }
         } else {
            java.lang.Double recoveredValue38 = java.lang.Double.valueOf((double)(recoveredValue22));
            int recoveredValue39 = recoveredValue24 + (1);
            ((java.lang.Object[])(recoveredValue13))[recoveredValue24] = recoveredValue38;
            int recoveredValue40 = (int)(recoveredValue39);
            int recoveredValue41 = (int)(recoveredValue39);
            recoveredValue24 = recoveredValue40;
            recoveredValue25 = recoveredValue41;
            continue looprecoveredValue26;
         }
      }
   }

   private void spr_u21A1__u25A0_(com.spire.presentation.packages.sprjap arg0, com.spire.presentation.ISlide arg1, int arg2) throws java.lang.Exception {
      if (arg0 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprvrx recoveredValue0 = ((com.spire.presentation.packages.sprjap)(arg0)).spr_u257C__u2519_();
         boolean recoveredValue1 = ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).isEmpty();
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            return;
         }
         com.spire.presentation.packages.sprvrx recoveredValue2 = ((com.spire.presentation.packages.sprjap)(arg0)).spr_u257C__u2519_();
         com.spire.presentation.packages.sprvrx recoveredValue3 = recoveredValue2;
         com.spire.presentation.ISlide[] recoveredValue4 = new com.spire.presentation.ISlide[1];
         ((java.lang.Object[])(recoveredValue4))[0] = arg1;
         com.spire.presentation.ISlide[] recoveredValue5 = recoveredValue4;
         float recoveredValue6 = this.spr_u2513__u2595_((com.spire.presentation.ISlide[])(recoveredValue5));
         float recoveredValue7 = recoveredValue6;
         com.spire.presentation.ISlide recoveredValue8 = recoveredValue5[0];
         com.spire.presentation.ISlide recoveredValue9 = recoveredValue8;
         float recoveredValue10 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
         int recoveredValue11 = (recoveredValue7 > recoveredValue10 ? 1 : recoveredValue7 == recoveredValue10 ? 0 : -1);
         if (recoveredValue11 <= 0) {
            com.spire.presentation.ShapeCollection recoveredValue12 = ((com.spire.presentation.ISlide)(recoveredValue9)).getShapes();
            com.spire.presentation.ShapeType recoveredValue13 = com.spire.presentation.ShapeType.RECTANGLE;
            com.spire.presentation.packages.sprgeja recoveredValue25 = new com.spire.presentation.packages.sprgeja((float)(0.0F), (float)(recoveredValue7), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getWidth())))), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getHeight())))));
            com.spire.presentation.IAutoShape recoveredValue26 = ((com.spire.presentation.ShapeCollection)(recoveredValue12)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue13), (com.spire.presentation.packages.sprgeja)(recoveredValue25));
            com.spire.presentation.IAutoShape recoveredValue27 = recoveredValue26;
            com.spire.presentation.ITextFrameProperties recoveredValue28 = ((com.spire.presentation.IAutoShape)(recoveredValue27)).getTextFrame();
            com.spire.presentation.collections.ParagraphCollection recoveredValue29 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue28)).getParagraphs();
            ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue29)).clear();
            java.util.Iterator recoveredValue30 = ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).iterator();
            java.util.Iterator recoveredValue31 = recoveredValue30;
            com.spire.presentation.ISlide recoveredValue32 = (com.spire.presentation.ISlide)(recoveredValue9);
            com.spire.presentation.IAutoShape recoveredValue33 = (com.spire.presentation.IAutoShape)(recoveredValue27);
            looprecoveredValue34: while (true) {
               boolean recoveredValue35 = ((java.util.Iterator)(recoveredValue31)).hasNext();
               if ((recoveredValue35 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue36 = ((java.util.Iterator)(recoveredValue31)).next();
                  java.lang.String recoveredValue37 = (java.lang.String)((java.lang.Object)(recoveredValue36));
                  java.lang.String recoveredValue38 = recoveredValue37;
                  java.lang.String recoveredValue39 = "\n";
                  boolean recoveredValue40 = ((java.lang.String)(recoveredValue37)).endsWith((java.lang.String)(recoveredValue39));
                  if ((recoveredValue40 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue41 = recoveredValue38;
                     com.spire.presentation.ParagraphEx recoveredValue43 = new com.spire.presentation.ParagraphEx();
                     com.spire.presentation.ParagraphEx recoveredValue44 = recoveredValue43;
                     ((com.spire.presentation.ParagraphEx)(recoveredValue44)).setText((java.lang.String)(recoveredValue41));
                     com.spire.presentation.collections.TextRangeCollection recoveredValue45 = ((com.spire.presentation.ParagraphEx)(recoveredValue44)).getTextRanges();
                     com.spire.presentation.PortionEx recoveredValue46 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue45)).get((int)(0));
                     com.spire.presentation.drawing.FillFormat recoveredValue47 = ((com.spire.presentation.PortionEx)(recoveredValue46)).getFill();
                     com.spire.presentation.drawing.FillFormatType recoveredValue48 = com.spire.presentation.drawing.FillFormatType.SOLID;
                     ((com.spire.presentation.drawing.FillFormat)(recoveredValue47)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue48));
                     com.spire.presentation.collections.TextRangeCollection recoveredValue49 = ((com.spire.presentation.ParagraphEx)(recoveredValue44)).getTextRanges();
                     com.spire.presentation.PortionEx recoveredValue50 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue49)).get((int)(0));
                     com.spire.presentation.drawing.FillFormat recoveredValue51 = ((com.spire.presentation.PortionEx)(recoveredValue50)).getFill();
                     com.spire.presentation.drawing.ColorFormat recoveredValue52 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue51)).getSolidColor();
                     com.spire.presentation.packages.sprmqja recoveredValue53 = com.spire.presentation.packages.sprmqja.spr_u254B__u25A1_();
                     ((com.spire.presentation.drawing.ColorFormat)(recoveredValue52)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue53));
                     com.spire.presentation.ITextFrameProperties recoveredValue54 = ((com.spire.presentation.IAutoShape)(recoveredValue33)).getTextFrame();
                     com.spire.presentation.collections.ParagraphCollection recoveredValue55 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue54)).getParagraphs();
                     int recoveredValue56 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue55)).append((com.spire.presentation.ParagraphEx)(recoveredValue44));
                     boolean recoveredValue57 = ((com.spire.presentation.packages.sprjap)(arg0)).spr_u2580__u2516_();
                     if ((recoveredValue57 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue58 = "<2\u00119\u001b(\u0010863\u00119";
                        java.lang.String recoveredValue59 = com.spire.presentation.packages.sprcye.spr_u2156__u201C_((java.lang.String)(recoveredValue58));
                        java.lang.String recoveredValue60 = recoveredValue59;
                        this.spr_u2449__u2595_((com.spire.presentation.IAutoShape)(recoveredValue33), (java.lang.String)(recoveredValue60));
                        this.spr_u00AE__u25A0_((int)(-1), (com.spire.presentation.ISlide)(recoveredValue32));
                        float recoveredValue61 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
                        int recoveredValue62 = (recoveredValue61 > 0.0F ? 1 : recoveredValue61 == 0.0F ? 0 : -1);
                        if (recoveredValue62 != 0) {
                           com.spire.presentation.ISlide recoveredValue63 = (com.spire.presentation.ISlide)(recoveredValue32);
                           com.spire.presentation.IAutoShape recoveredValue64 = (com.spire.presentation.IAutoShape)(recoveredValue33);
                           recoveredValue32 = recoveredValue63;
                           recoveredValue33 = recoveredValue64;
                           continue looprecoveredValue34;
                        } else {
                           this.spr_u00A9__u25A0_();
                           com.spire.presentation.packages.sprrbca recoveredValue65 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
                           com.spire.presentation.collections.SlideCollection recoveredValue66 = ((com.spire.presentation.packages.sprrbca)(recoveredValue65)).spr_u250A__u3181_();
                           int recoveredValue67 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u203C_;
                           com.spire.presentation.ISlide recoveredValue68 = ((com.spire.presentation.collections.SlideCollection)(recoveredValue66)).get((int)(recoveredValue67));
                           com.spire.presentation.ISlide recoveredValue69 = recoveredValue68;
                           com.spire.presentation.ShapeCollection recoveredValue70 = ((com.spire.presentation.ISlide)(recoveredValue68)).getShapes();
                           com.spire.presentation.ShapeType recoveredValue71 = com.spire.presentation.ShapeType.RECTANGLE;
                           com.spire.presentation.packages.sprgeja recoveredValue83 = new com.spire.presentation.packages.sprgeja((float)(0.0F), (float)(0.0F), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getWidth())))), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getHeight())))));
                           com.spire.presentation.IAutoShape recoveredValue84 = ((com.spire.presentation.ShapeCollection)(recoveredValue70)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue71), (com.spire.presentation.packages.sprgeja)(recoveredValue83));
                           com.spire.presentation.IAutoShape recoveredValue85 = recoveredValue84;
                           com.spire.presentation.ISlide recoveredValue86 = (com.spire.presentation.ISlide)(recoveredValue69);
                           com.spire.presentation.IAutoShape recoveredValue87 = (com.spire.presentation.IAutoShape)(recoveredValue85);
                           recoveredValue32 = recoveredValue86;
                           recoveredValue33 = recoveredValue87;
                           continue looprecoveredValue34;
                        }
                     } else {
                        java.lang.String recoveredValue88 = "FencedCode";
                        java.lang.String recoveredValue89 = recoveredValue88;
                        this.spr_u2449__u2595_((com.spire.presentation.IAutoShape)(recoveredValue33), (java.lang.String)(recoveredValue89));
                        this.spr_u00AE__u25A0_((int)(-1), (com.spire.presentation.ISlide)(recoveredValue32));
                        float recoveredValue90 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
                        int recoveredValue91 = (recoveredValue90 > 0.0F ? 1 : recoveredValue90 == 0.0F ? 0 : -1);
                        if (recoveredValue91 != 0) {
                           com.spire.presentation.ISlide recoveredValue92 = (com.spire.presentation.ISlide)(recoveredValue32);
                           com.spire.presentation.IAutoShape recoveredValue93 = (com.spire.presentation.IAutoShape)(recoveredValue33);
                           recoveredValue32 = recoveredValue92;
                           recoveredValue33 = recoveredValue93;
                           continue looprecoveredValue34;
                        } else {
                           this.spr_u00A9__u25A0_();
                           com.spire.presentation.packages.sprrbca recoveredValue94 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
                           com.spire.presentation.collections.SlideCollection recoveredValue95 = ((com.spire.presentation.packages.sprrbca)(recoveredValue94)).spr_u250A__u3181_();
                           int recoveredValue96 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u203C_;
                           com.spire.presentation.ISlide recoveredValue97 = ((com.spire.presentation.collections.SlideCollection)(recoveredValue95)).get((int)(recoveredValue96));
                           com.spire.presentation.ISlide recoveredValue98 = recoveredValue97;
                           com.spire.presentation.ShapeCollection recoveredValue99 = ((com.spire.presentation.ISlide)(recoveredValue97)).getShapes();
                           com.spire.presentation.ShapeType recoveredValue100 = com.spire.presentation.ShapeType.RECTANGLE;
                           com.spire.presentation.packages.sprgeja recoveredValue112 = new com.spire.presentation.packages.sprgeja((float)(0.0F), (float)(0.0F), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getWidth())))), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getHeight())))));
                           com.spire.presentation.IAutoShape recoveredValue113 = ((com.spire.presentation.ShapeCollection)(recoveredValue99)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue100), (com.spire.presentation.packages.sprgeja)(recoveredValue112));
                           com.spire.presentation.IAutoShape recoveredValue114 = recoveredValue113;
                           com.spire.presentation.ISlide recoveredValue115 = (com.spire.presentation.ISlide)(recoveredValue98);
                           com.spire.presentation.IAutoShape recoveredValue116 = (com.spire.presentation.IAutoShape)(recoveredValue114);
                           recoveredValue32 = recoveredValue115;
                           recoveredValue33 = recoveredValue116;
                           continue looprecoveredValue34;
                        }
                     }
                  } else {
                     int recoveredValue117 = ((java.lang.String)(recoveredValue38)).length();
                     int recoveredValue118 = (recoveredValue117 - 1);
                     java.lang.String recoveredValue119 = ((java.lang.String)(recoveredValue38)).substring((int)(0), (int)(recoveredValue118));
                     java.lang.String recoveredValue120 = recoveredValue119;
                     com.spire.presentation.ParagraphEx recoveredValue122 = new com.spire.presentation.ParagraphEx();
                     com.spire.presentation.ParagraphEx recoveredValue123 = recoveredValue122;
                     ((com.spire.presentation.ParagraphEx)(recoveredValue123)).setText((java.lang.String)(recoveredValue120));
                     com.spire.presentation.collections.TextRangeCollection recoveredValue124 = ((com.spire.presentation.ParagraphEx)(recoveredValue123)).getTextRanges();
                     com.spire.presentation.PortionEx recoveredValue125 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue124)).get((int)(0));
                     com.spire.presentation.drawing.FillFormat recoveredValue126 = ((com.spire.presentation.PortionEx)(recoveredValue125)).getFill();
                     com.spire.presentation.drawing.FillFormatType recoveredValue127 = com.spire.presentation.drawing.FillFormatType.SOLID;
                     ((com.spire.presentation.drawing.FillFormat)(recoveredValue126)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue127));
                     com.spire.presentation.collections.TextRangeCollection recoveredValue128 = ((com.spire.presentation.ParagraphEx)(recoveredValue123)).getTextRanges();
                     com.spire.presentation.PortionEx recoveredValue129 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue128)).get((int)(0));
                     com.spire.presentation.drawing.FillFormat recoveredValue130 = ((com.spire.presentation.PortionEx)(recoveredValue129)).getFill();
                     com.spire.presentation.drawing.ColorFormat recoveredValue131 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue130)).getSolidColor();
                     com.spire.presentation.packages.sprmqja recoveredValue132 = com.spire.presentation.packages.sprmqja.spr_u254B__u25A1_();
                     ((com.spire.presentation.drawing.ColorFormat)(recoveredValue131)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue132));
                     com.spire.presentation.ITextFrameProperties recoveredValue133 = ((com.spire.presentation.IAutoShape)(recoveredValue33)).getTextFrame();
                     com.spire.presentation.collections.ParagraphCollection recoveredValue134 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue133)).getParagraphs();
                     int recoveredValue135 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue134)).append((com.spire.presentation.ParagraphEx)(recoveredValue123));
                     boolean recoveredValue136 = ((com.spire.presentation.packages.sprjap)(arg0)).spr_u2580__u2516_();
                     if ((recoveredValue136 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue137 = "<2\u00119\u001b(\u0010863\u00119";
                        java.lang.String recoveredValue138 = com.spire.presentation.packages.sprcye.spr_u2156__u201C_((java.lang.String)(recoveredValue137));
                        java.lang.String recoveredValue139 = recoveredValue138;
                        this.spr_u2449__u2595_((com.spire.presentation.IAutoShape)(recoveredValue33), (java.lang.String)(recoveredValue139));
                        this.spr_u00AE__u25A0_((int)(-1), (com.spire.presentation.ISlide)(recoveredValue32));
                        float recoveredValue140 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
                        int recoveredValue141 = (recoveredValue140 > 0.0F ? 1 : recoveredValue140 == 0.0F ? 0 : -1);
                        if (recoveredValue141 != 0) {
                           com.spire.presentation.ISlide recoveredValue142 = (com.spire.presentation.ISlide)(recoveredValue32);
                           com.spire.presentation.IAutoShape recoveredValue143 = (com.spire.presentation.IAutoShape)(recoveredValue33);
                           recoveredValue32 = recoveredValue142;
                           recoveredValue33 = recoveredValue143;
                           continue looprecoveredValue34;
                        } else {
                           this.spr_u00A9__u25A0_();
                           com.spire.presentation.packages.sprrbca recoveredValue144 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
                           com.spire.presentation.collections.SlideCollection recoveredValue145 = ((com.spire.presentation.packages.sprrbca)(recoveredValue144)).spr_u250A__u3181_();
                           int recoveredValue146 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u203C_;
                           com.spire.presentation.ISlide recoveredValue147 = ((com.spire.presentation.collections.SlideCollection)(recoveredValue145)).get((int)(recoveredValue146));
                           com.spire.presentation.ISlide recoveredValue148 = recoveredValue147;
                           com.spire.presentation.ShapeCollection recoveredValue149 = ((com.spire.presentation.ISlide)(recoveredValue147)).getShapes();
                           com.spire.presentation.ShapeType recoveredValue150 = com.spire.presentation.ShapeType.RECTANGLE;
                           com.spire.presentation.packages.sprgeja recoveredValue162 = new com.spire.presentation.packages.sprgeja((float)(0.0F), (float)(0.0F), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getWidth())))), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getHeight())))));
                           com.spire.presentation.IAutoShape recoveredValue163 = ((com.spire.presentation.ShapeCollection)(recoveredValue149)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue150), (com.spire.presentation.packages.sprgeja)(recoveredValue162));
                           com.spire.presentation.IAutoShape recoveredValue164 = recoveredValue163;
                           com.spire.presentation.ISlide recoveredValue165 = (com.spire.presentation.ISlide)(recoveredValue148);
                           com.spire.presentation.IAutoShape recoveredValue166 = (com.spire.presentation.IAutoShape)(recoveredValue164);
                           recoveredValue32 = recoveredValue165;
                           recoveredValue33 = recoveredValue166;
                           continue looprecoveredValue34;
                        }
                     } else {
                        java.lang.String recoveredValue167 = "FencedCode";
                        java.lang.String recoveredValue168 = recoveredValue167;
                        this.spr_u2449__u2595_((com.spire.presentation.IAutoShape)(recoveredValue33), (java.lang.String)(recoveredValue168));
                        this.spr_u00AE__u25A0_((int)(-1), (com.spire.presentation.ISlide)(recoveredValue32));
                        float recoveredValue169 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
                        int recoveredValue170 = (recoveredValue169 > 0.0F ? 1 : recoveredValue169 == 0.0F ? 0 : -1);
                        if (recoveredValue170 != 0) {
                           com.spire.presentation.ISlide recoveredValue171 = (com.spire.presentation.ISlide)(recoveredValue32);
                           com.spire.presentation.IAutoShape recoveredValue172 = (com.spire.presentation.IAutoShape)(recoveredValue33);
                           recoveredValue32 = recoveredValue171;
                           recoveredValue33 = recoveredValue172;
                           continue looprecoveredValue34;
                        } else {
                           this.spr_u00A9__u25A0_();
                           com.spire.presentation.packages.sprrbca recoveredValue173 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
                           com.spire.presentation.collections.SlideCollection recoveredValue174 = ((com.spire.presentation.packages.sprrbca)(recoveredValue173)).spr_u250A__u3181_();
                           int recoveredValue175 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u203C_;
                           com.spire.presentation.ISlide recoveredValue176 = ((com.spire.presentation.collections.SlideCollection)(recoveredValue174)).get((int)(recoveredValue175));
                           com.spire.presentation.ISlide recoveredValue177 = recoveredValue176;
                           com.spire.presentation.ShapeCollection recoveredValue178 = ((com.spire.presentation.ISlide)(recoveredValue176)).getShapes();
                           com.spire.presentation.ShapeType recoveredValue179 = com.spire.presentation.ShapeType.RECTANGLE;
                           com.spire.presentation.packages.sprgeja recoveredValue191 = new com.spire.presentation.packages.sprgeja((float)(0.0F), (float)(0.0F), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getWidth())))), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getHeight())))));
                           com.spire.presentation.IAutoShape recoveredValue192 = ((com.spire.presentation.ShapeCollection)(recoveredValue178)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue179), (com.spire.presentation.packages.sprgeja)(recoveredValue191));
                           com.spire.presentation.IAutoShape recoveredValue193 = recoveredValue192;
                           com.spire.presentation.ISlide recoveredValue194 = (com.spire.presentation.ISlide)(recoveredValue177);
                           com.spire.presentation.IAutoShape recoveredValue195 = (com.spire.presentation.IAutoShape)(recoveredValue193);
                           recoveredValue32 = recoveredValue194;
                           recoveredValue33 = recoveredValue195;
                           continue looprecoveredValue34;
                        }
                     }
                  }
               }
            }
         } else {
            ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_ = recoveredValue7;
            com.spire.presentation.ShapeCollection recoveredValue196 = ((com.spire.presentation.ISlide)(recoveredValue9)).getShapes();
            com.spire.presentation.ShapeType recoveredValue197 = com.spire.presentation.ShapeType.RECTANGLE;
            com.spire.presentation.packages.sprgeja recoveredValue209 = new com.spire.presentation.packages.sprgeja((float)(0.0F), (float)(recoveredValue7), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getWidth())))), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getHeight())))));
            com.spire.presentation.IAutoShape recoveredValue210 = ((com.spire.presentation.ShapeCollection)(recoveredValue196)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue197), (com.spire.presentation.packages.sprgeja)(recoveredValue209));
            com.spire.presentation.IAutoShape recoveredValue211 = recoveredValue210;
            com.spire.presentation.ITextFrameProperties recoveredValue212 = ((com.spire.presentation.IAutoShape)(recoveredValue211)).getTextFrame();
            com.spire.presentation.collections.ParagraphCollection recoveredValue213 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue212)).getParagraphs();
            ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue213)).clear();
            java.util.Iterator recoveredValue214 = ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).iterator();
            java.util.Iterator recoveredValue215 = recoveredValue214;
            com.spire.presentation.ISlide recoveredValue216 = (com.spire.presentation.ISlide)(recoveredValue9);
            com.spire.presentation.IAutoShape recoveredValue217 = (com.spire.presentation.IAutoShape)(recoveredValue211);
            looprecoveredValue218: while (true) {
               boolean recoveredValue219 = ((java.util.Iterator)(recoveredValue215)).hasNext();
               if ((recoveredValue219 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue220 = ((java.util.Iterator)(recoveredValue215)).next();
                  java.lang.String recoveredValue221 = (java.lang.String)((java.lang.Object)(recoveredValue220));
                  java.lang.String recoveredValue222 = recoveredValue221;
                  java.lang.String recoveredValue223 = "\n";
                  boolean recoveredValue224 = ((java.lang.String)(recoveredValue221)).endsWith((java.lang.String)(recoveredValue223));
                  if ((recoveredValue224 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue225 = recoveredValue222;
                     com.spire.presentation.ParagraphEx recoveredValue227 = new com.spire.presentation.ParagraphEx();
                     com.spire.presentation.ParagraphEx recoveredValue228 = recoveredValue227;
                     ((com.spire.presentation.ParagraphEx)(recoveredValue228)).setText((java.lang.String)(recoveredValue225));
                     com.spire.presentation.collections.TextRangeCollection recoveredValue229 = ((com.spire.presentation.ParagraphEx)(recoveredValue228)).getTextRanges();
                     com.spire.presentation.PortionEx recoveredValue230 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue229)).get((int)(0));
                     com.spire.presentation.drawing.FillFormat recoveredValue231 = ((com.spire.presentation.PortionEx)(recoveredValue230)).getFill();
                     com.spire.presentation.drawing.FillFormatType recoveredValue232 = com.spire.presentation.drawing.FillFormatType.SOLID;
                     ((com.spire.presentation.drawing.FillFormat)(recoveredValue231)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue232));
                     com.spire.presentation.collections.TextRangeCollection recoveredValue233 = ((com.spire.presentation.ParagraphEx)(recoveredValue228)).getTextRanges();
                     com.spire.presentation.PortionEx recoveredValue234 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue233)).get((int)(0));
                     com.spire.presentation.drawing.FillFormat recoveredValue235 = ((com.spire.presentation.PortionEx)(recoveredValue234)).getFill();
                     com.spire.presentation.drawing.ColorFormat recoveredValue236 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue235)).getSolidColor();
                     com.spire.presentation.packages.sprmqja recoveredValue237 = com.spire.presentation.packages.sprmqja.spr_u254B__u25A1_();
                     ((com.spire.presentation.drawing.ColorFormat)(recoveredValue236)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue237));
                     com.spire.presentation.ITextFrameProperties recoveredValue238 = ((com.spire.presentation.IAutoShape)(recoveredValue217)).getTextFrame();
                     com.spire.presentation.collections.ParagraphCollection recoveredValue239 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue238)).getParagraphs();
                     int recoveredValue240 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue239)).append((com.spire.presentation.ParagraphEx)(recoveredValue228));
                     boolean recoveredValue241 = ((com.spire.presentation.packages.sprjap)(arg0)).spr_u2580__u2516_();
                     if ((recoveredValue241 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue242 = "<2\u00119\u001b(\u0010863\u00119";
                        java.lang.String recoveredValue243 = com.spire.presentation.packages.sprcye.spr_u2156__u201C_((java.lang.String)(recoveredValue242));
                        java.lang.String recoveredValue244 = recoveredValue243;
                        this.spr_u2449__u2595_((com.spire.presentation.IAutoShape)(recoveredValue217), (java.lang.String)(recoveredValue244));
                        this.spr_u00AE__u25A0_((int)(-1), (com.spire.presentation.ISlide)(recoveredValue216));
                        float recoveredValue245 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
                        int recoveredValue246 = (recoveredValue245 > 0.0F ? 1 : recoveredValue245 == 0.0F ? 0 : -1);
                        if (recoveredValue246 != 0) {
                           com.spire.presentation.ISlide recoveredValue247 = (com.spire.presentation.ISlide)(recoveredValue216);
                           com.spire.presentation.IAutoShape recoveredValue248 = (com.spire.presentation.IAutoShape)(recoveredValue217);
                           recoveredValue216 = recoveredValue247;
                           recoveredValue217 = recoveredValue248;
                           continue looprecoveredValue218;
                        } else {
                           this.spr_u00A9__u25A0_();
                           com.spire.presentation.packages.sprrbca recoveredValue249 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
                           com.spire.presentation.collections.SlideCollection recoveredValue250 = ((com.spire.presentation.packages.sprrbca)(recoveredValue249)).spr_u250A__u3181_();
                           int recoveredValue251 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u203C_;
                           com.spire.presentation.ISlide recoveredValue252 = ((com.spire.presentation.collections.SlideCollection)(recoveredValue250)).get((int)(recoveredValue251));
                           com.spire.presentation.ISlide recoveredValue253 = recoveredValue252;
                           com.spire.presentation.ShapeCollection recoveredValue254 = ((com.spire.presentation.ISlide)(recoveredValue252)).getShapes();
                           com.spire.presentation.ShapeType recoveredValue255 = com.spire.presentation.ShapeType.RECTANGLE;
                           com.spire.presentation.packages.sprgeja recoveredValue267 = new com.spire.presentation.packages.sprgeja((float)(0.0F), (float)(0.0F), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getWidth())))), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getHeight())))));
                           com.spire.presentation.IAutoShape recoveredValue268 = ((com.spire.presentation.ShapeCollection)(recoveredValue254)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue255), (com.spire.presentation.packages.sprgeja)(recoveredValue267));
                           com.spire.presentation.IAutoShape recoveredValue269 = recoveredValue268;
                           com.spire.presentation.ISlide recoveredValue270 = (com.spire.presentation.ISlide)(recoveredValue253);
                           com.spire.presentation.IAutoShape recoveredValue271 = (com.spire.presentation.IAutoShape)(recoveredValue269);
                           recoveredValue216 = recoveredValue270;
                           recoveredValue217 = recoveredValue271;
                           continue looprecoveredValue218;
                        }
                     } else {
                        java.lang.String recoveredValue272 = "FencedCode";
                        java.lang.String recoveredValue273 = recoveredValue272;
                        this.spr_u2449__u2595_((com.spire.presentation.IAutoShape)(recoveredValue217), (java.lang.String)(recoveredValue273));
                        this.spr_u00AE__u25A0_((int)(-1), (com.spire.presentation.ISlide)(recoveredValue216));
                        float recoveredValue274 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
                        int recoveredValue275 = (recoveredValue274 > 0.0F ? 1 : recoveredValue274 == 0.0F ? 0 : -1);
                        if (recoveredValue275 != 0) {
                           com.spire.presentation.ISlide recoveredValue276 = (com.spire.presentation.ISlide)(recoveredValue216);
                           com.spire.presentation.IAutoShape recoveredValue277 = (com.spire.presentation.IAutoShape)(recoveredValue217);
                           recoveredValue216 = recoveredValue276;
                           recoveredValue217 = recoveredValue277;
                           continue looprecoveredValue218;
                        } else {
                           this.spr_u00A9__u25A0_();
                           com.spire.presentation.packages.sprrbca recoveredValue278 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
                           com.spire.presentation.collections.SlideCollection recoveredValue279 = ((com.spire.presentation.packages.sprrbca)(recoveredValue278)).spr_u250A__u3181_();
                           int recoveredValue280 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u203C_;
                           com.spire.presentation.ISlide recoveredValue281 = ((com.spire.presentation.collections.SlideCollection)(recoveredValue279)).get((int)(recoveredValue280));
                           com.spire.presentation.ISlide recoveredValue282 = recoveredValue281;
                           com.spire.presentation.ShapeCollection recoveredValue283 = ((com.spire.presentation.ISlide)(recoveredValue281)).getShapes();
                           com.spire.presentation.ShapeType recoveredValue284 = com.spire.presentation.ShapeType.RECTANGLE;
                           com.spire.presentation.packages.sprgeja recoveredValue296 = new com.spire.presentation.packages.sprgeja((float)(0.0F), (float)(0.0F), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getWidth())))), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getHeight())))));
                           com.spire.presentation.IAutoShape recoveredValue297 = ((com.spire.presentation.ShapeCollection)(recoveredValue283)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue284), (com.spire.presentation.packages.sprgeja)(recoveredValue296));
                           com.spire.presentation.IAutoShape recoveredValue298 = recoveredValue297;
                           com.spire.presentation.ISlide recoveredValue299 = (com.spire.presentation.ISlide)(recoveredValue282);
                           com.spire.presentation.IAutoShape recoveredValue300 = (com.spire.presentation.IAutoShape)(recoveredValue298);
                           recoveredValue216 = recoveredValue299;
                           recoveredValue217 = recoveredValue300;
                           continue looprecoveredValue218;
                        }
                     }
                  } else {
                     int recoveredValue301 = ((java.lang.String)(recoveredValue222)).length();
                     int recoveredValue302 = (recoveredValue301 - 1);
                     java.lang.String recoveredValue303 = ((java.lang.String)(recoveredValue222)).substring((int)(0), (int)(recoveredValue302));
                     java.lang.String recoveredValue304 = recoveredValue303;
                     com.spire.presentation.ParagraphEx recoveredValue306 = new com.spire.presentation.ParagraphEx();
                     com.spire.presentation.ParagraphEx recoveredValue307 = recoveredValue306;
                     ((com.spire.presentation.ParagraphEx)(recoveredValue307)).setText((java.lang.String)(recoveredValue304));
                     com.spire.presentation.collections.TextRangeCollection recoveredValue308 = ((com.spire.presentation.ParagraphEx)(recoveredValue307)).getTextRanges();
                     com.spire.presentation.PortionEx recoveredValue309 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue308)).get((int)(0));
                     com.spire.presentation.drawing.FillFormat recoveredValue310 = ((com.spire.presentation.PortionEx)(recoveredValue309)).getFill();
                     com.spire.presentation.drawing.FillFormatType recoveredValue311 = com.spire.presentation.drawing.FillFormatType.SOLID;
                     ((com.spire.presentation.drawing.FillFormat)(recoveredValue310)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue311));
                     com.spire.presentation.collections.TextRangeCollection recoveredValue312 = ((com.spire.presentation.ParagraphEx)(recoveredValue307)).getTextRanges();
                     com.spire.presentation.PortionEx recoveredValue313 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue312)).get((int)(0));
                     com.spire.presentation.drawing.FillFormat recoveredValue314 = ((com.spire.presentation.PortionEx)(recoveredValue313)).getFill();
                     com.spire.presentation.drawing.ColorFormat recoveredValue315 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue314)).getSolidColor();
                     com.spire.presentation.packages.sprmqja recoveredValue316 = com.spire.presentation.packages.sprmqja.spr_u254B__u25A1_();
                     ((com.spire.presentation.drawing.ColorFormat)(recoveredValue315)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue316));
                     com.spire.presentation.ITextFrameProperties recoveredValue317 = ((com.spire.presentation.IAutoShape)(recoveredValue217)).getTextFrame();
                     com.spire.presentation.collections.ParagraphCollection recoveredValue318 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue317)).getParagraphs();
                     int recoveredValue319 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue318)).append((com.spire.presentation.ParagraphEx)(recoveredValue307));
                     boolean recoveredValue320 = ((com.spire.presentation.packages.sprjap)(arg0)).spr_u2580__u2516_();
                     if ((recoveredValue320 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue321 = "<2\u00119\u001b(\u0010863\u00119";
                        java.lang.String recoveredValue322 = com.spire.presentation.packages.sprcye.spr_u2156__u201C_((java.lang.String)(recoveredValue321));
                        java.lang.String recoveredValue323 = recoveredValue322;
                        this.spr_u2449__u2595_((com.spire.presentation.IAutoShape)(recoveredValue217), (java.lang.String)(recoveredValue323));
                        this.spr_u00AE__u25A0_((int)(-1), (com.spire.presentation.ISlide)(recoveredValue216));
                        float recoveredValue324 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
                        int recoveredValue325 = (recoveredValue324 > 0.0F ? 1 : recoveredValue324 == 0.0F ? 0 : -1);
                        if (recoveredValue325 != 0) {
                           com.spire.presentation.ISlide recoveredValue326 = (com.spire.presentation.ISlide)(recoveredValue216);
                           com.spire.presentation.IAutoShape recoveredValue327 = (com.spire.presentation.IAutoShape)(recoveredValue217);
                           recoveredValue216 = recoveredValue326;
                           recoveredValue217 = recoveredValue327;
                           continue looprecoveredValue218;
                        } else {
                           this.spr_u00A9__u25A0_();
                           com.spire.presentation.packages.sprrbca recoveredValue328 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
                           com.spire.presentation.collections.SlideCollection recoveredValue329 = ((com.spire.presentation.packages.sprrbca)(recoveredValue328)).spr_u250A__u3181_();
                           int recoveredValue330 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u203C_;
                           com.spire.presentation.ISlide recoveredValue331 = ((com.spire.presentation.collections.SlideCollection)(recoveredValue329)).get((int)(recoveredValue330));
                           com.spire.presentation.ISlide recoveredValue332 = recoveredValue331;
                           com.spire.presentation.ShapeCollection recoveredValue333 = ((com.spire.presentation.ISlide)(recoveredValue331)).getShapes();
                           com.spire.presentation.ShapeType recoveredValue334 = com.spire.presentation.ShapeType.RECTANGLE;
                           com.spire.presentation.packages.sprgeja recoveredValue346 = new com.spire.presentation.packages.sprgeja((float)(0.0F), (float)(0.0F), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getWidth())))), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getHeight())))));
                           com.spire.presentation.IAutoShape recoveredValue347 = ((com.spire.presentation.ShapeCollection)(recoveredValue333)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue334), (com.spire.presentation.packages.sprgeja)(recoveredValue346));
                           com.spire.presentation.IAutoShape recoveredValue348 = recoveredValue347;
                           com.spire.presentation.ISlide recoveredValue349 = (com.spire.presentation.ISlide)(recoveredValue332);
                           com.spire.presentation.IAutoShape recoveredValue350 = (com.spire.presentation.IAutoShape)(recoveredValue348);
                           recoveredValue216 = recoveredValue349;
                           recoveredValue217 = recoveredValue350;
                           continue looprecoveredValue218;
                        }
                     } else {
                        java.lang.String recoveredValue351 = "FencedCode";
                        java.lang.String recoveredValue352 = recoveredValue351;
                        this.spr_u2449__u2595_((com.spire.presentation.IAutoShape)(recoveredValue217), (java.lang.String)(recoveredValue352));
                        this.spr_u00AE__u25A0_((int)(-1), (com.spire.presentation.ISlide)(recoveredValue216));
                        float recoveredValue353 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
                        int recoveredValue354 = (recoveredValue353 > 0.0F ? 1 : recoveredValue353 == 0.0F ? 0 : -1);
                        if (recoveredValue354 != 0) {
                           com.spire.presentation.ISlide recoveredValue355 = (com.spire.presentation.ISlide)(recoveredValue216);
                           com.spire.presentation.IAutoShape recoveredValue356 = (com.spire.presentation.IAutoShape)(recoveredValue217);
                           recoveredValue216 = recoveredValue355;
                           recoveredValue217 = recoveredValue356;
                           continue looprecoveredValue218;
                        } else {
                           this.spr_u00A9__u25A0_();
                           com.spire.presentation.packages.sprrbca recoveredValue357 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
                           com.spire.presentation.collections.SlideCollection recoveredValue358 = ((com.spire.presentation.packages.sprrbca)(recoveredValue357)).spr_u250A__u3181_();
                           int recoveredValue359 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u203C_;
                           com.spire.presentation.ISlide recoveredValue360 = ((com.spire.presentation.collections.SlideCollection)(recoveredValue358)).get((int)(recoveredValue359));
                           com.spire.presentation.ISlide recoveredValue361 = recoveredValue360;
                           com.spire.presentation.ShapeCollection recoveredValue362 = ((com.spire.presentation.ISlide)(recoveredValue360)).getShapes();
                           com.spire.presentation.ShapeType recoveredValue363 = com.spire.presentation.ShapeType.RECTANGLE;
                           com.spire.presentation.packages.sprgeja recoveredValue375 = new com.spire.presentation.packages.sprgeja((float)(0.0F), (float)(0.0F), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getWidth())))), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getHeight())))));
                           com.spire.presentation.IAutoShape recoveredValue376 = ((com.spire.presentation.ShapeCollection)(recoveredValue362)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue363), (com.spire.presentation.packages.sprgeja)(recoveredValue375));
                           com.spire.presentation.IAutoShape recoveredValue377 = recoveredValue376;
                           com.spire.presentation.ISlide recoveredValue378 = (com.spire.presentation.ISlide)(recoveredValue361);
                           com.spire.presentation.IAutoShape recoveredValue379 = (com.spire.presentation.IAutoShape)(recoveredValue377);
                           recoveredValue216 = recoveredValue378;
                           recoveredValue217 = recoveredValue379;
                           continue looprecoveredValue218;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private float spr_u2513__u2595_(com.spire.presentation.ISlide[] arg0) throws java.lang.Exception {
      com.spire.presentation.ISlide recoveredValue0 = arg0[0];
      com.spire.presentation.ISlide recoveredValue1 = recoveredValue0;
      float recoveredValue2 = 0.0F;
      com.spire.presentation.ShapeCollection recoveredValue3 = ((com.spire.presentation.ISlide)(recoveredValue1)).getShapes();
      int recoveredValue4 = ((com.spire.presentation.ShapeCollection)(recoveredValue3)).getCount();
      if (recoveredValue4 == 0) {
         return (float)(recoveredValue2);
      } else {
         com.spire.presentation.ShapeCollection recoveredValue5 = ((com.spire.presentation.ISlide)(recoveredValue1)).getShapes();
         com.spire.presentation.ShapeCollection recoveredValue6 = ((com.spire.presentation.ISlide)(recoveredValue1)).getShapes();
         int recoveredValue7 = ((com.spire.presentation.ShapeCollection)(recoveredValue6)).getCount();
         int recoveredValue8 = (recoveredValue7 - 1);
         com.spire.presentation.IShape recoveredValue9 = ((com.spire.presentation.ShapeCollection)(recoveredValue5)).get((int)(recoveredValue8));
         com.spire.presentation.IShape recoveredValue10 = recoveredValue9;
         boolean recoveredValue11 = this.spr_u250F__u2595_((com.spire.presentation.IShape)(recoveredValue10));
         if ((recoveredValue11 ? 1 : 0) == 0) {
            float recoveredValue12 = ((com.spire.presentation.IShape)(recoveredValue10)).getTop();
            float recoveredValue13 = ((com.spire.presentation.IShape)(recoveredValue10)).getHeight();
            float recoveredValue14 = (recoveredValue12 + recoveredValue13);
            float recoveredValue15 = (recoveredValue14 + 30.0F);
            float recoveredValue16 = recoveredValue15;
            double recoveredValue17 = (double)(recoveredValue15);
            com.spire.presentation.packages.sprrbca recoveredValue18 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
            com.spire.presentation.SlideSize recoveredValue19 = ((com.spire.presentation.packages.sprrbca)(recoveredValue18)).spr_u2539__u2589_();
            java.awt.geom.Dimension2D recoveredValue20 = ((com.spire.presentation.SlideSize)(recoveredValue19)).getSize();
            double recoveredValue21 = ((java.awt.geom.Dimension2D)(recoveredValue20)).getHeight();
            int recoveredValue22 = (recoveredValue17 > recoveredValue21 ? 1 : recoveredValue17 == recoveredValue21 ? 0 : -1);
            if (recoveredValue22 <= 0) {
               float recoveredValue23 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
               float recoveredValue24 = (recoveredValue16 - recoveredValue23);
               float recoveredValue25 = java.lang.Math.abs((float)(recoveredValue24));
               int recoveredValue26 = (recoveredValue25 > 30.0F ? 1 : recoveredValue25 == 30.0F ? 0 : -1);
               if (recoveredValue26 < 0) {
                  return (float)(recoveredValue16);
               } else {
                  ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_ = recoveredValue16;
                  return (float)(recoveredValue16);
               }
            } else {
               this.spr_u00A9__u25A0_();
               com.spire.presentation.packages.sprrbca recoveredValue27 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
               com.spire.presentation.collections.SlideCollection recoveredValue28 = ((com.spire.presentation.packages.sprrbca)(recoveredValue27)).spr_u250A__u3181_();
               int recoveredValue29 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u203C_;
               com.spire.presentation.ISlide recoveredValue30 = ((com.spire.presentation.collections.SlideCollection)(recoveredValue28)).get((int)(recoveredValue29));
               ((java.lang.Object[])(arg0))[0] = recoveredValue30;
               float recoveredValue31 = 0.0F;
               float recoveredValue32 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
               float recoveredValue33 = (recoveredValue31 - recoveredValue32);
               float recoveredValue34 = java.lang.Math.abs((float)(recoveredValue33));
               int recoveredValue35 = (recoveredValue34 > 30.0F ? 1 : recoveredValue34 == 30.0F ? 0 : -1);
               if (recoveredValue35 < 0) {
                  return (float)(recoveredValue31);
               } else {
                  ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_ = recoveredValue31;
                  return (float)(recoveredValue31);
               }
            }
         } else {
            com.spire.presentation.ShapeCollection recoveredValue36 = ((com.spire.presentation.ISlide)(recoveredValue1)).getShapes();
            com.spire.presentation.ShapeCollection recoveredValue37 = ((com.spire.presentation.ISlide)(recoveredValue1)).getShapes();
            int recoveredValue38 = ((com.spire.presentation.ShapeCollection)(recoveredValue37)).getCount();
            int recoveredValue39 = (recoveredValue38 - 1);
            ((com.spire.presentation.ShapeCollection)(recoveredValue36)).removeAt((int)(recoveredValue39));
            com.spire.presentation.ShapeCollection recoveredValue40 = ((com.spire.presentation.ISlide)(recoveredValue1)).getShapes();
            int recoveredValue41 = ((com.spire.presentation.ShapeCollection)(recoveredValue40)).getCount();
            if (recoveredValue41 <= 0) {
               return (float)(recoveredValue2);
            } else {
               com.spire.presentation.ShapeCollection recoveredValue42 = ((com.spire.presentation.ISlide)(recoveredValue1)).getShapes();
               com.spire.presentation.ShapeCollection recoveredValue43 = ((com.spire.presentation.ISlide)(recoveredValue1)).getShapes();
               int recoveredValue44 = ((com.spire.presentation.ShapeCollection)(recoveredValue43)).getCount();
               int recoveredValue45 = (recoveredValue44 - 1);
               com.spire.presentation.IShape recoveredValue46 = ((com.spire.presentation.ShapeCollection)(recoveredValue42)).get((int)(recoveredValue45));
               com.spire.presentation.IShape recoveredValue47 = recoveredValue46;
               float recoveredValue48 = ((com.spire.presentation.IShape)(recoveredValue46)).getTop();
               float recoveredValue49 = ((com.spire.presentation.IShape)(recoveredValue47)).getHeight();
               float recoveredValue50 = (recoveredValue48 + recoveredValue49);
               float recoveredValue51 = (recoveredValue50 + 30.0F);
               float recoveredValue52 = recoveredValue51;
               return (float)(recoveredValue51);
            }
         }
      }
   }

   private void spr_u2449__u2595_(com.spire.presentation.IAutoShape arg0, java.lang.String arg1) {
      java.lang.String recoveredValue0 = "FencedCode";
      com.spire.presentation.drawing.FillFormat recoveredValue1 = ((com.spire.presentation.IAutoShape)(arg0)).getFill();
      com.spire.presentation.drawing.FillFormatType recoveredValue2 = com.spire.presentation.drawing.FillFormatType.SOLID;
      ((com.spire.presentation.drawing.FillFormat)(recoveredValue1)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue2));
      com.spire.presentation.drawing.FillFormat recoveredValue3 = ((com.spire.presentation.IAutoShape)(arg0)).getFill();
      com.spire.presentation.drawing.ColorFormat recoveredValue4 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue3)).getSolidColor();
      com.spire.presentation.packages.sprmqja recoveredValue5 = com.spire.presentation.packages.sprmqja.spr_u2581__u2528_((int)(226), (int)(226), (int)(226));
      ((com.spire.presentation.drawing.ColorFormat)(recoveredValue4)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue5));
      com.spire.presentation.TextLineFormat recoveredValue6 = ((com.spire.presentation.IAutoShape)(arg0)).getLine();
      com.spire.presentation.drawing.FillFormatType recoveredValue7 = com.spire.presentation.drawing.FillFormatType.NONE;
      ((com.spire.presentation.TextLineFormat)(recoveredValue6)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue7));
      com.spire.presentation.ITextFrameProperties recoveredValue8 = ((com.spire.presentation.IAutoShape)(arg0)).getTextFrame();
      com.spire.presentation.TextAnchorType recoveredValue9 = com.spire.presentation.TextAnchorType.TOP;
      ((com.spire.presentation.ITextFrameProperties)(recoveredValue8)).setAnchoringType((com.spire.presentation.TextAnchorType)(recoveredValue9));
      com.spire.presentation.ITextFrameProperties recoveredValue10 = ((com.spire.presentation.IAutoShape)(arg0)).getTextFrame();
      com.spire.presentation.TextAutofitType recoveredValue11 = com.spire.presentation.TextAutofitType.SHAPE;
      ((com.spire.presentation.ITextFrameProperties)(recoveredValue10)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue11));
      if (((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue0))) {
         return;
      } else {
         return;
      }
   }

   private void spr_u00A9__u25A0_() throws java.lang.Exception {
      com.spire.presentation.packages.sprrbca recoveredValue0 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
      com.spire.presentation.collections.SlideCollection recoveredValue1 = ((com.spire.presentation.packages.sprrbca)(recoveredValue0)).spr_u250A__u3181_();
      com.spire.presentation.ISlide recoveredValue2 = ((com.spire.presentation.collections.SlideCollection)(recoveredValue1)).append();
      int recoveredValue3 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u203C_;
      int recoveredValue4 = (recoveredValue3 + 1);
      ((com.spire.presentation.packages.sprfiz)(this)).spr_u203C_ = recoveredValue4;
      ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_ = 0.0F;
      return;
   }

   private boolean spr_u250F__u2595_(com.spire.presentation.IShape arg0) throws java.lang.Exception {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.IAutoShape);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         return ((0 & 1) != 0);
      } else {
         com.spire.presentation.drawing.FillFormat recoveredValue1 = ((com.spire.presentation.IShape)(arg0)).getFill();
         com.spire.presentation.drawing.FillFormatType recoveredValue2 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1)).getFillType();
         com.spire.presentation.drawing.FillFormatType recoveredValue3 = com.spire.presentation.drawing.FillFormatType.PICTURE;
         if (((java.lang.Object)(recoveredValue2)) == ((java.lang.Object)(recoveredValue3))) {
            return ((0 & 1) != 0);
         } else {
            float recoveredValue4 = ((com.spire.presentation.IShape)(arg0)).getHeight();
            int recoveredValue5 = (recoveredValue4 > 0.5F ? 1 : recoveredValue4 == 0.5F ? 0 : -1);
            if (recoveredValue5 == 0) {
               return ((0 & 1) != 0);
            } else {
               com.spire.presentation.IAutoShape recoveredValue6 = (com.spire.presentation.IAutoShape)((java.lang.Object)(arg0));
               com.spire.presentation.ITextFrameProperties recoveredValue7 = ((com.spire.presentation.IAutoShape)(recoveredValue6)).getTextFrame();
               java.lang.String recoveredValue8 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue7)).getText();
               boolean recoveredValue9 = ((java.lang.String)(recoveredValue8)).isEmpty();
               if ((recoveredValue9 ? 1 : 0) == 0) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            }
         }
      }
   }

   private void spr_u00AE__u25A0_(int arg0, com.spire.presentation.ISlide arg1) throws java.lang.Exception {
      if (arg0 == -1) {
         float recoveredValue0 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
         float recoveredValue1 = (recoveredValue0 + 22.651203155517578F);
         ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_ = recoveredValue1;
         if (arg1 == null) {
            return;
         } else {
            float recoveredValue2 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
            double recoveredValue3 = (double)(recoveredValue2);
            com.spire.presentation.packages.sprrbca recoveredValue4 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
            com.spire.presentation.SlideSize recoveredValue5 = ((com.spire.presentation.packages.sprrbca)(recoveredValue4)).spr_u2539__u2589_();
            java.awt.geom.Dimension2D recoveredValue6 = ((com.spire.presentation.SlideSize)(recoveredValue5)).getSize();
            double recoveredValue7 = ((java.awt.geom.Dimension2D)(recoveredValue6)).getHeight();
            int recoveredValue8 = (recoveredValue3 > recoveredValue7 ? 1 : recoveredValue3 == recoveredValue7 ? 0 : -1);
            if (recoveredValue8 < 0) {
               return;
            } else {
               ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_ = 0.0F;
               return;
            }
         }
      } else {
         switch (arg0) {
            case 0: {
            com.spire.presentation.packages.sprfiz recoveredValue9 = (com.spire.presentation.packages.sprfiz)(this);
            looprecoveredValue10: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprfiz recoveredValue11 = (com.spire.presentation.packages.sprfiz)(recoveredValue9);
                  recoveredValue9 = recoveredValue11;
                  continue looprecoveredValue10;
               } else {
                  float recoveredValue12 = ((com.spire.presentation.packages.sprfiz)(recoveredValue9)).spr_u201D_;
                  float recoveredValue13 = (recoveredValue12 + 61.231201171875F);
                  ((com.spire.presentation.packages.sprfiz)(recoveredValue9)).spr_u201D_ = recoveredValue13;
                  if (arg1 == null) {
                     return;
                  } else {
                     float recoveredValue14 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
                     double recoveredValue15 = (double)(recoveredValue14);
                     com.spire.presentation.packages.sprrbca recoveredValue16 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
                     com.spire.presentation.SlideSize recoveredValue17 = ((com.spire.presentation.packages.sprrbca)(recoveredValue16)).spr_u2539__u2589_();
                     java.awt.geom.Dimension2D recoveredValue18 = ((com.spire.presentation.SlideSize)(recoveredValue17)).getSize();
                     double recoveredValue19 = ((java.awt.geom.Dimension2D)(recoveredValue18)).getHeight();
                     int recoveredValue20 = (recoveredValue15 > recoveredValue19 ? 1 : recoveredValue15 == recoveredValue19 ? 0 : -1);
                     if (recoveredValue20 < 0) {
                        return;
                     } else {
                        ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_ = 0.0F;
                        return;
                     }
                  }
               }
            }
            }
            case 1: {
            float recoveredValue21 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
            float recoveredValue22 = (recoveredValue21 + 90.05999755859375F);
            ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_ = recoveredValue22;
            if (arg1 == null) {
               return;
            } else {
               float recoveredValue23 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
               double recoveredValue24 = (double)(recoveredValue23);
               com.spire.presentation.packages.sprrbca recoveredValue25 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
               com.spire.presentation.SlideSize recoveredValue26 = ((com.spire.presentation.packages.sprrbca)(recoveredValue25)).spr_u2539__u2589_();
               java.awt.geom.Dimension2D recoveredValue27 = ((com.spire.presentation.SlideSize)(recoveredValue26)).getSize();
               double recoveredValue28 = ((java.awt.geom.Dimension2D)(recoveredValue27)).getHeight();
               int recoveredValue29 = (recoveredValue24 > recoveredValue28 ? 1 : recoveredValue24 == recoveredValue28 ? 0 : -1);
               if (recoveredValue29 < 0) {
                  return;
               } else {
                  ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_ = 0.0F;
                  return;
               }
            }
            }
            case 2: {
            float recoveredValue30 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
            float recoveredValue31 = (recoveredValue30 + 70.84080505371094F);
            ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_ = recoveredValue31;
            if (arg1 == null) {
               return;
            } else {
               float recoveredValue32 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
               double recoveredValue33 = (double)(recoveredValue32);
               com.spire.presentation.packages.sprrbca recoveredValue34 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
               com.spire.presentation.SlideSize recoveredValue35 = ((com.spire.presentation.packages.sprrbca)(recoveredValue34)).spr_u2539__u2589_();
               java.awt.geom.Dimension2D recoveredValue36 = ((com.spire.presentation.SlideSize)(recoveredValue35)).getSize();
               double recoveredValue37 = ((java.awt.geom.Dimension2D)(recoveredValue36)).getHeight();
               int recoveredValue38 = (recoveredValue33 > recoveredValue37 ? 1 : recoveredValue33 == recoveredValue37 ? 0 : -1);
               if (recoveredValue38 < 0) {
                  return;
               } else {
                  ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_ = 0.0F;
                  return;
               }
            }
            }
            case 3: {
            float recoveredValue39 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
            float recoveredValue40 = (recoveredValue39 + 66.03600311279297F);
            ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_ = recoveredValue40;
            if (arg1 == null) {
               return;
            } else {
               float recoveredValue41 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
               double recoveredValue42 = (double)(recoveredValue41);
               com.spire.presentation.packages.sprrbca recoveredValue43 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
               com.spire.presentation.SlideSize recoveredValue44 = ((com.spire.presentation.packages.sprrbca)(recoveredValue43)).spr_u2539__u2589_();
               java.awt.geom.Dimension2D recoveredValue45 = ((com.spire.presentation.SlideSize)(recoveredValue44)).getSize();
               double recoveredValue46 = ((java.awt.geom.Dimension2D)(recoveredValue45)).getHeight();
               int recoveredValue47 = (recoveredValue42 > recoveredValue46 ? 1 : recoveredValue42 == recoveredValue46 ? 0 : -1);
               if (recoveredValue47 < 0) {
                  return;
               } else {
                  ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_ = 0.0F;
                  return;
               }
            }
            }
            case 4: {
            float recoveredValue48 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
            float recoveredValue49 = (recoveredValue48 + 61.231201171875F);
            ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_ = recoveredValue49;
            if (arg1 == null) {
               return;
            } else {
               float recoveredValue50 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
               double recoveredValue51 = (double)(recoveredValue50);
               com.spire.presentation.packages.sprrbca recoveredValue52 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
               com.spire.presentation.SlideSize recoveredValue53 = ((com.spire.presentation.packages.sprrbca)(recoveredValue52)).spr_u2539__u2589_();
               java.awt.geom.Dimension2D recoveredValue54 = ((com.spire.presentation.SlideSize)(recoveredValue53)).getSize();
               double recoveredValue55 = ((java.awt.geom.Dimension2D)(recoveredValue54)).getHeight();
               int recoveredValue56 = (recoveredValue51 > recoveredValue55 ? 1 : recoveredValue51 == recoveredValue55 ? 0 : -1);
               if (recoveredValue56 < 0) {
                  return;
               } else {
                  ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_ = 0.0F;
                  return;
               }
            }
            }
            case 5: {
            if (arg1 == null) {
               return;
            } else {
               float recoveredValue57 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
               double recoveredValue58 = (double)(recoveredValue57);
               com.spire.presentation.packages.sprrbca recoveredValue59 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
               com.spire.presentation.SlideSize recoveredValue60 = ((com.spire.presentation.packages.sprrbca)(recoveredValue59)).spr_u2539__u2589_();
               java.awt.geom.Dimension2D recoveredValue61 = ((com.spire.presentation.SlideSize)(recoveredValue60)).getSize();
               double recoveredValue62 = ((java.awt.geom.Dimension2D)(recoveredValue61)).getHeight();
               int recoveredValue63 = (recoveredValue58 > recoveredValue62 ? 1 : recoveredValue58 == recoveredValue62 ? 0 : -1);
               if (recoveredValue63 < 0) {
                  return;
               } else {
                  ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_ = 0.0F;
                  return;
               }
            }
            }
            case 6: default: {
            if (arg1 == null) {
               return;
            } else {
               float recoveredValue64 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
               double recoveredValue65 = (double)(recoveredValue64);
               com.spire.presentation.packages.sprrbca recoveredValue66 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
               com.spire.presentation.SlideSize recoveredValue67 = ((com.spire.presentation.packages.sprrbca)(recoveredValue66)).spr_u2539__u2589_();
               java.awt.geom.Dimension2D recoveredValue68 = ((com.spire.presentation.SlideSize)(recoveredValue67)).getSize();
               double recoveredValue69 = ((java.awt.geom.Dimension2D)(recoveredValue68)).getHeight();
               int recoveredValue70 = (recoveredValue65 > recoveredValue69 ? 1 : recoveredValue65 == recoveredValue69 ? 0 : -1);
               if (recoveredValue70 < 0) {
                  return;
               } else {
                  ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_ = 0.0F;
                  return;
               }
            }
            }
         }
      }
   }

   private void spr_u253B__u2595_(com.spire.presentation.packages.sprppo arg0, com.spire.presentation.ITable arg1) throws java.lang.Exception {
      int recoveredValue0 = 0;
      com.spire.presentation.packages.sprvrx recoveredValue1 = ((com.spire.presentation.packages.sprppo)(arg0)).spr_u21A1__u224B_();
      java.util.Iterator recoveredValue2 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1)).iterator();
      java.util.Iterator recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (int)(recoveredValue0);
      java.util.Iterator recoveredValue5 = (java.util.Iterator)(recoveredValue2);
      looprecoveredValue6: while (true) {
         boolean recoveredValue7 = ((java.util.Iterator)(recoveredValue5)).hasNext();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            float recoveredValue8 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
            float recoveredValue9 = ((com.spire.presentation.ITable)(arg1)).getHeight();
            float recoveredValue10 = (recoveredValue9 + 30.0F);
            float recoveredValue11 = (recoveredValue8 + recoveredValue10);
            ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_ = recoveredValue11;
            return;
         } else {
            java.lang.Object recoveredValue12 = ((java.util.Iterator)(recoveredValue3)).next();
            com.spire.presentation.packages.spreap recoveredValue13 = (com.spire.presentation.packages.spreap)((java.lang.Object)(recoveredValue12));
            com.spire.presentation.packages.spreap recoveredValue14 = recoveredValue13;
            com.spire.presentation.collections.TableRowCollection recoveredValue15 = ((com.spire.presentation.ITable)(arg1)).getTableRows();
            com.spire.presentation.TableRow recoveredValue16 = ((com.spire.presentation.collections.TableRowCollection)(recoveredValue15)).get((int)(recoveredValue4));
            com.spire.presentation.TableRow recoveredValue17 = recoveredValue16;
            int recoveredValue18 = 0;
            int recoveredValue19 = (int)(recoveredValue18);
            int recoveredValue20 = (int)(0);
            looprecoveredValue21: while (true) {
               com.spire.presentation.packages.sprvrx recoveredValue22 = ((com.spire.presentation.packages.spreap)(recoveredValue14)).spr_u257E__u2516_();
               int recoveredValue23 = ((com.spire.presentation.packages.sprvrx)(recoveredValue22)).size();
               if (recoveredValue20 >= recoveredValue23) {
                  int recoveredValue24 = recoveredValue4 + (1);
                  int recoveredValue25 = (int)(recoveredValue24);
                  java.util.Iterator recoveredValue26 = (java.util.Iterator)(recoveredValue3);
                  recoveredValue4 = recoveredValue25;
                  recoveredValue5 = recoveredValue26;
                  continue looprecoveredValue6;
               } else {
                  com.spire.presentation.packages.sprvrx recoveredValue27 = ((com.spire.presentation.packages.spreap)(recoveredValue14)).spr_u257E__u2516_();
                  java.lang.Object recoveredValue28 = ((com.spire.presentation.packages.sprvrx)(recoveredValue27)).get((int)(recoveredValue19));
                  com.spire.presentation.packages.sprrqo recoveredValue29 = (com.spire.presentation.packages.sprrqo)((java.lang.Object)(recoveredValue28));
                  com.spire.presentation.packages.sprrqo recoveredValue30 = recoveredValue29;
                  com.spire.presentation.Cell recoveredValue31 = ((com.spire.presentation.TableRow)(recoveredValue17)).get((int)(recoveredValue19));
                  com.spire.presentation.Cell recoveredValue32 = recoveredValue31;
                  com.spire.presentation.drawing.FillFormat recoveredValue33 = ((com.spire.presentation.Cell)(recoveredValue31)).getFillFormat();
                  com.spire.presentation.drawing.FillFormatType recoveredValue34 = com.spire.presentation.drawing.FillFormatType.NONE;
                  ((com.spire.presentation.drawing.FillFormat)(recoveredValue33)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue34));
                  com.spire.presentation.TextLineFormat recoveredValue35 = ((com.spire.presentation.Cell)(recoveredValue31)).getBorderBottom();
                  com.spire.presentation.drawing.FillFormatType recoveredValue36 = com.spire.presentation.drawing.FillFormatType.SOLID;
                  ((com.spire.presentation.TextLineFormat)(recoveredValue35)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue36));
                  com.spire.presentation.TextLineFormat recoveredValue37 = ((com.spire.presentation.Cell)(recoveredValue31)).getBorderTop();
                  com.spire.presentation.drawing.FillFormatType recoveredValue38 = com.spire.presentation.drawing.FillFormatType.SOLID;
                  ((com.spire.presentation.TextLineFormat)(recoveredValue37)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue38));
                  com.spire.presentation.TextLineFormat recoveredValue39 = ((com.spire.presentation.Cell)(recoveredValue31)).getBorderLeft();
                  com.spire.presentation.drawing.FillFormatType recoveredValue40 = com.spire.presentation.drawing.FillFormatType.SOLID;
                  ((com.spire.presentation.TextLineFormat)(recoveredValue39)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue40));
                  com.spire.presentation.TextLineFormat recoveredValue41 = ((com.spire.presentation.Cell)(recoveredValue31)).getBorderRight();
                  com.spire.presentation.drawing.FillFormatType recoveredValue42 = com.spire.presentation.drawing.FillFormatType.SOLID;
                  ((com.spire.presentation.TextLineFormat)(recoveredValue41)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue42));
                  com.spire.presentation.ParagraphEx recoveredValue44 = new com.spire.presentation.ParagraphEx();
                  com.spire.presentation.ParagraphEx recoveredValue45 = recoveredValue44;
                  com.spire.presentation.ITextFrameProperties recoveredValue46 = ((com.spire.presentation.Cell)(recoveredValue31)).getTextFrame();
                  com.spire.presentation.collections.ParagraphCollection recoveredValue47 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue46)).getParagraphs();
                  ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue47)).clear();
                  com.spire.presentation.packages.sprvrx recoveredValue48 = ((com.spire.presentation.packages.sprrqo)(recoveredValue30)).spr_u2339__u00A7_();
                  java.util.Iterator recoveredValue49 = ((com.spire.presentation.packages.sprvrx)(recoveredValue48)).iterator();
                  java.util.Iterator recoveredValue50 = recoveredValue49;
                  looprecoveredValue51: while (true) {
                     boolean recoveredValue52 = ((java.util.Iterator)(recoveredValue50)).hasNext();
                     if ((recoveredValue52 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue53 = ((com.spire.presentation.ParagraphEx)(recoveredValue45)).getText();
                        java.lang.String recoveredValue54 = " ";
                        java.lang.String recoveredValue55 = "";
                        java.lang.String recoveredValue56 = ((java.lang.String)(recoveredValue53)).replace((java.lang.CharSequence)(recoveredValue54), (java.lang.CharSequence)(recoveredValue55));
                        java.lang.String recoveredValue57 = recoveredValue56;
                        com.spire.presentation.packages.sprvrx recoveredValue58 = ((com.spire.presentation.packages.spreap)(recoveredValue14)).spr_u257E__u2516_();
                        int recoveredValue59 = ((com.spire.presentation.packages.sprvrx)(recoveredValue58)).size();
                        if (recoveredValue59 != 6) {
                           com.spire.presentation.ITextFrameProperties recoveredValue60 = ((com.spire.presentation.Cell)(recoveredValue32)).getTextFrame();
                           com.spire.presentation.collections.ParagraphCollection recoveredValue61 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue60)).getParagraphs();
                           int recoveredValue62 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue61)).append((com.spire.presentation.ParagraphEx)(recoveredValue45));
                           com.spire.presentation.ITextFrameProperties recoveredValue63 = ((com.spire.presentation.Cell)(recoveredValue32)).getTextFrame();
                           com.spire.presentation.collections.ParagraphCollection recoveredValue64 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue63)).getParagraphs();
                           com.spire.presentation.ParagraphEx recoveredValue65 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue64)).get((int)(0));
                           com.spire.presentation.packages.sprtvp recoveredValue66 = ((com.spire.presentation.packages.sprppo)(arg0)).spr_u258F__u2516_();
                           int recoveredValue67 = recoveredValue19 + (1);
                           int recoveredValue68 = ((com.spire.presentation.packages.sprtvp)(recoveredValue66)).spr_u2534_((int)(recoveredValue19));
                           com.spire.presentation.TextAlignmentType recoveredValue69 = this.spr_u2503__u2595_((int)(recoveredValue68));
                           ((com.spire.presentation.ParagraphEx)(recoveredValue65)).setAlignment((com.spire.presentation.TextAlignmentType)(recoveredValue69));
                           int recoveredValue70 = (int)(recoveredValue67);
                           int recoveredValue71 = (int)(recoveredValue67);
                           recoveredValue19 = recoveredValue70;
                           recoveredValue20 = recoveredValue71;
                           continue looprecoveredValue21;
                        } else {
                           int recoveredValue72 = ((java.lang.String)(recoveredValue57)).length();
                           if (recoveredValue72 <= 5) {
                              com.spire.presentation.ITextFrameProperties recoveredValue73 = ((com.spire.presentation.Cell)(recoveredValue32)).getTextFrame();
                              com.spire.presentation.collections.ParagraphCollection recoveredValue74 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue73)).getParagraphs();
                              int recoveredValue75 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue74)).append((com.spire.presentation.ParagraphEx)(recoveredValue45));
                              com.spire.presentation.ITextFrameProperties recoveredValue76 = ((com.spire.presentation.Cell)(recoveredValue32)).getTextFrame();
                              com.spire.presentation.collections.ParagraphCollection recoveredValue77 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue76)).getParagraphs();
                              com.spire.presentation.ParagraphEx recoveredValue78 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue77)).get((int)(0));
                              com.spire.presentation.packages.sprtvp recoveredValue79 = ((com.spire.presentation.packages.sprppo)(arg0)).spr_u258F__u2516_();
                              int recoveredValue80 = recoveredValue19 + (1);
                              int recoveredValue81 = ((com.spire.presentation.packages.sprtvp)(recoveredValue79)).spr_u2534_((int)(recoveredValue19));
                              com.spire.presentation.TextAlignmentType recoveredValue82 = this.spr_u2503__u2595_((int)(recoveredValue81));
                              ((com.spire.presentation.ParagraphEx)(recoveredValue78)).setAlignment((com.spire.presentation.TextAlignmentType)(recoveredValue82));
                              int recoveredValue83 = (int)(recoveredValue80);
                              int recoveredValue84 = (int)(recoveredValue80);
                              recoveredValue19 = recoveredValue83;
                              recoveredValue20 = recoveredValue84;
                              continue looprecoveredValue21;
                           } else {
                              int recoveredValue85 = ((java.lang.String)(recoveredValue57)).length();
                              int recoveredValue86 = (recoveredValue85 - 5);
                              int recoveredValue87 = (2 * recoveredValue86);
                              float recoveredValue88 = (float)(recoveredValue87);
                              float recoveredValue89 = recoveredValue88;
                              float recoveredValue90 = (18.0F - recoveredValue89);
                              float recoveredValue91 = recoveredValue90;
                              com.spire.presentation.TextCharacterProperties recoveredValue92 = ((com.spire.presentation.ParagraphEx)(recoveredValue45)).getDefaultCharacterProperties();
                              ((com.spire.presentation.TextCharacterProperties)(recoveredValue92)).setFontHeight((float)(recoveredValue91));
                              com.spire.presentation.ITextFrameProperties recoveredValue93 = ((com.spire.presentation.Cell)(recoveredValue32)).getTextFrame();
                              com.spire.presentation.collections.ParagraphCollection recoveredValue94 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue93)).getParagraphs();
                              int recoveredValue95 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue94)).append((com.spire.presentation.ParagraphEx)(recoveredValue45));
                              com.spire.presentation.ITextFrameProperties recoveredValue96 = ((com.spire.presentation.Cell)(recoveredValue32)).getTextFrame();
                              com.spire.presentation.collections.ParagraphCollection recoveredValue97 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue96)).getParagraphs();
                              com.spire.presentation.ParagraphEx recoveredValue98 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue97)).get((int)(0));
                              com.spire.presentation.packages.sprtvp recoveredValue99 = ((com.spire.presentation.packages.sprppo)(arg0)).spr_u258F__u2516_();
                              int recoveredValue100 = recoveredValue19 + (1);
                              int recoveredValue101 = ((com.spire.presentation.packages.sprtvp)(recoveredValue99)).spr_u2534_((int)(recoveredValue19));
                              com.spire.presentation.TextAlignmentType recoveredValue102 = this.spr_u2503__u2595_((int)(recoveredValue101));
                              ((com.spire.presentation.ParagraphEx)(recoveredValue98)).setAlignment((com.spire.presentation.TextAlignmentType)(recoveredValue102));
                              int recoveredValue103 = (int)(recoveredValue100);
                              int recoveredValue104 = (int)(recoveredValue100);
                              recoveredValue19 = recoveredValue103;
                              recoveredValue20 = recoveredValue104;
                              continue looprecoveredValue21;
                           }
                        }
                     } else {
                        java.lang.Object recoveredValue105 = ((java.util.Iterator)(recoveredValue50)).next();
                        java.lang.Object recoveredValue106 = recoveredValue105;
                        boolean recoveredValue107 = ((java.lang.Object)(recoveredValue105) instanceof com.spire.presentation.packages.sprxap);
                        if ((recoveredValue107 ? 1 : 0) == 0) {
                           continue looprecoveredValue51;
                        } else {
                           com.spire.presentation.packages.sprxap recoveredValue108 = (com.spire.presentation.packages.sprxap)((java.lang.Object)(recoveredValue106));
                           com.spire.presentation.packages.sprxap recoveredValue109 = recoveredValue108;
                           com.spire.presentation.collections.TextRangeCollection recoveredValue110 = ((com.spire.presentation.ParagraphEx)(recoveredValue45)).getTextRanges();
                           java.lang.String recoveredValue111 = ((com.spire.presentation.packages.sprxap)(recoveredValue109)).spr_u2523__u00AC_();
                           com.spire.presentation.packages.sprsso recoveredValue112 = ((com.spire.presentation.packages.sprxap)(recoveredValue109)).spr_u2530__u2516_();
                           com.spire.presentation.PortionEx recoveredValue113 = this.spr_uFE3B__u2595_((java.lang.String)(recoveredValue111), (com.spire.presentation.packages.sprsso)(recoveredValue112));
                           int recoveredValue114 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue110)).append((com.spire.presentation.PortionEx)(recoveredValue113));
                           continue looprecoveredValue51;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private com.spire.presentation.PortionEx spr_uFE3B__u2595_(java.lang.String arg0, com.spire.presentation.packages.sprsso arg1) throws java.lang.Exception {
      com.spire.presentation.PortionEx recoveredValue1 = new com.spire.presentation.PortionEx();
      com.spire.presentation.PortionEx recoveredValue2 = recoveredValue1;
      com.spire.presentation.drawing.FillFormat recoveredValue3 = ((com.spire.presentation.PortionEx)(recoveredValue2)).getFill();
      com.spire.presentation.drawing.FillFormatType recoveredValue4 = com.spire.presentation.drawing.FillFormatType.SOLID;
      ((com.spire.presentation.drawing.FillFormat)(recoveredValue3)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue4));
      com.spire.presentation.drawing.FillFormat recoveredValue5 = ((com.spire.presentation.PortionEx)(recoveredValue2)).getFill();
      com.spire.presentation.drawing.ColorFormat recoveredValue6 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue5)).getSolidColor();
      com.spire.presentation.packages.sprmqja recoveredValue7 = com.spire.presentation.packages.sprmqja.spr_u254B__u25A1_();
      ((com.spire.presentation.drawing.ColorFormat)(recoveredValue6)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue7));
      java.lang.String recoveredValue8 = java.lang.String.valueOf((char)((char)(124)));
      java.lang.String recoveredValue9 = this.spr_u2524__u2595_((java.lang.String)(arg0), (java.lang.String)(recoveredValue8));
      ((com.spire.presentation.PortionEx)(recoveredValue2)).setText((java.lang.String)(recoveredValue9));
      boolean recoveredValue10 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u322B__u20E1__u2511_();
      if ((recoveredValue10 ? 1 : 0) == 0) {
         com.spire.presentation.TriState recoveredValue11 = com.spire.presentation.TriState.FALSE;
         ((com.spire.presentation.PortionEx)(recoveredValue2)).isBold((com.spire.presentation.TriState)(recoveredValue11));
         boolean recoveredValue12 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u322D__u20DF__u2511_();
         if ((recoveredValue12 ? 1 : 0) == 0) {
            com.spire.presentation.TriState recoveredValue13 = com.spire.presentation.TriState.FALSE;
            ((com.spire.presentation.PortionEx)(recoveredValue2)).isItalic((com.spire.presentation.TriState)(recoveredValue13));
            boolean recoveredValue14 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2505__u2516_();
            if ((recoveredValue14 ? 1 : 0) == 0) {
               com.spire.presentation.TextStrikethroughType recoveredValue15 = com.spire.presentation.TextStrikethroughType.NONE;
               ((com.spire.presentation.PortionEx)(recoveredValue2)).setTextStrikethroughType((com.spire.presentation.TextStrikethroughType)(recoveredValue15));
               int recoveredValue16 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
               if (recoveredValue16 != 0) {
                  int recoveredValue17 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
                  if (recoveredValue17 != 1) {
                     int recoveredValue18 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
                     if (recoveredValue18 != 2) {
                        boolean recoveredValue19 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                        if ((recoveredValue19 ? 1 : 0) == 0) {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        } else {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        }
                     } else {
                        ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(-25.0F));
                        boolean recoveredValue20 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                        if ((recoveredValue20 ? 1 : 0) == 0) {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        } else {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(30.0F));
                     boolean recoveredValue21 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                     if ((recoveredValue21 ? 1 : 0) == 0) {
                        return (com.spire.presentation.PortionEx)(recoveredValue2);
                     } else {
                        return (com.spire.presentation.PortionEx)(recoveredValue2);
                     }
                  }
               } else {
                  ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(0.0F));
                  boolean recoveredValue22 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                  if ((recoveredValue22 ? 1 : 0) == 0) {
                     return (com.spire.presentation.PortionEx)(recoveredValue2);
                  } else {
                     return (com.spire.presentation.PortionEx)(recoveredValue2);
                  }
               }
            } else {
               com.spire.presentation.TextStrikethroughType recoveredValue23 = com.spire.presentation.TextStrikethroughType.SINGLE;
               ((com.spire.presentation.PortionEx)(recoveredValue2)).setTextStrikethroughType((com.spire.presentation.TextStrikethroughType)(recoveredValue23));
               int recoveredValue24 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
               if (recoveredValue24 != 0) {
                  int recoveredValue25 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
                  if (recoveredValue25 != 1) {
                     int recoveredValue26 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
                     if (recoveredValue26 != 2) {
                        boolean recoveredValue27 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                        if ((recoveredValue27 ? 1 : 0) == 0) {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        } else {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        }
                     } else {
                        ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(-25.0F));
                        boolean recoveredValue28 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                        if ((recoveredValue28 ? 1 : 0) == 0) {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        } else {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(30.0F));
                     boolean recoveredValue29 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                     if ((recoveredValue29 ? 1 : 0) == 0) {
                        return (com.spire.presentation.PortionEx)(recoveredValue2);
                     } else {
                        return (com.spire.presentation.PortionEx)(recoveredValue2);
                     }
                  }
               } else {
                  ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(0.0F));
                  boolean recoveredValue30 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                  if ((recoveredValue30 ? 1 : 0) == 0) {
                     return (com.spire.presentation.PortionEx)(recoveredValue2);
                  } else {
                     return (com.spire.presentation.PortionEx)(recoveredValue2);
                  }
               }
            }
         } else {
            com.spire.presentation.TriState recoveredValue31 = com.spire.presentation.TriState.TRUE;
            ((com.spire.presentation.PortionEx)(recoveredValue2)).isItalic((com.spire.presentation.TriState)(recoveredValue31));
            boolean recoveredValue32 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2505__u2516_();
            if ((recoveredValue32 ? 1 : 0) == 0) {
               com.spire.presentation.TextStrikethroughType recoveredValue33 = com.spire.presentation.TextStrikethroughType.NONE;
               ((com.spire.presentation.PortionEx)(recoveredValue2)).setTextStrikethroughType((com.spire.presentation.TextStrikethroughType)(recoveredValue33));
               int recoveredValue34 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
               if (recoveredValue34 != 0) {
                  int recoveredValue35 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
                  if (recoveredValue35 != 1) {
                     int recoveredValue36 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
                     if (recoveredValue36 != 2) {
                        boolean recoveredValue37 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                        if ((recoveredValue37 ? 1 : 0) == 0) {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        } else {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        }
                     } else {
                        ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(-25.0F));
                        boolean recoveredValue38 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                        if ((recoveredValue38 ? 1 : 0) == 0) {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        } else {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(30.0F));
                     boolean recoveredValue39 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                     if ((recoveredValue39 ? 1 : 0) == 0) {
                        return (com.spire.presentation.PortionEx)(recoveredValue2);
                     } else {
                        return (com.spire.presentation.PortionEx)(recoveredValue2);
                     }
                  }
               } else {
                  ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(0.0F));
                  boolean recoveredValue40 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                  if ((recoveredValue40 ? 1 : 0) == 0) {
                     return (com.spire.presentation.PortionEx)(recoveredValue2);
                  } else {
                     return (com.spire.presentation.PortionEx)(recoveredValue2);
                  }
               }
            } else {
               com.spire.presentation.TextStrikethroughType recoveredValue41 = com.spire.presentation.TextStrikethroughType.SINGLE;
               ((com.spire.presentation.PortionEx)(recoveredValue2)).setTextStrikethroughType((com.spire.presentation.TextStrikethroughType)(recoveredValue41));
               int recoveredValue42 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
               if (recoveredValue42 != 0) {
                  int recoveredValue43 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
                  if (recoveredValue43 != 1) {
                     int recoveredValue44 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
                     if (recoveredValue44 != 2) {
                        boolean recoveredValue45 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                        if ((recoveredValue45 ? 1 : 0) == 0) {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        } else {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        }
                     } else {
                        ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(-25.0F));
                        boolean recoveredValue46 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                        if ((recoveredValue46 ? 1 : 0) == 0) {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        } else {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(30.0F));
                     boolean recoveredValue47 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                     if ((recoveredValue47 ? 1 : 0) == 0) {
                        return (com.spire.presentation.PortionEx)(recoveredValue2);
                     } else {
                        return (com.spire.presentation.PortionEx)(recoveredValue2);
                     }
                  }
               } else {
                  ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(0.0F));
                  boolean recoveredValue48 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                  if ((recoveredValue48 ? 1 : 0) == 0) {
                     return (com.spire.presentation.PortionEx)(recoveredValue2);
                  } else {
                     return (com.spire.presentation.PortionEx)(recoveredValue2);
                  }
               }
            }
         }
      } else {
         com.spire.presentation.TriState recoveredValue49 = com.spire.presentation.TriState.TRUE;
         ((com.spire.presentation.PortionEx)(recoveredValue2)).isBold((com.spire.presentation.TriState)(recoveredValue49));
         boolean recoveredValue50 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u322D__u20DF__u2511_();
         if ((recoveredValue50 ? 1 : 0) == 0) {
            com.spire.presentation.TriState recoveredValue51 = com.spire.presentation.TriState.FALSE;
            ((com.spire.presentation.PortionEx)(recoveredValue2)).isItalic((com.spire.presentation.TriState)(recoveredValue51));
            boolean recoveredValue52 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2505__u2516_();
            if ((recoveredValue52 ? 1 : 0) == 0) {
               com.spire.presentation.TextStrikethroughType recoveredValue53 = com.spire.presentation.TextStrikethroughType.NONE;
               ((com.spire.presentation.PortionEx)(recoveredValue2)).setTextStrikethroughType((com.spire.presentation.TextStrikethroughType)(recoveredValue53));
               int recoveredValue54 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
               if (recoveredValue54 != 0) {
                  int recoveredValue55 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
                  if (recoveredValue55 != 1) {
                     int recoveredValue56 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
                     if (recoveredValue56 != 2) {
                        boolean recoveredValue57 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                        if ((recoveredValue57 ? 1 : 0) == 0) {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        } else {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        }
                     } else {
                        ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(-25.0F));
                        boolean recoveredValue58 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                        if ((recoveredValue58 ? 1 : 0) == 0) {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        } else {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(30.0F));
                     boolean recoveredValue59 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                     if ((recoveredValue59 ? 1 : 0) == 0) {
                        return (com.spire.presentation.PortionEx)(recoveredValue2);
                     } else {
                        return (com.spire.presentation.PortionEx)(recoveredValue2);
                     }
                  }
               } else {
                  ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(0.0F));
                  boolean recoveredValue60 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                  if ((recoveredValue60 ? 1 : 0) == 0) {
                     return (com.spire.presentation.PortionEx)(recoveredValue2);
                  } else {
                     return (com.spire.presentation.PortionEx)(recoveredValue2);
                  }
               }
            } else {
               com.spire.presentation.TextStrikethroughType recoveredValue61 = com.spire.presentation.TextStrikethroughType.SINGLE;
               ((com.spire.presentation.PortionEx)(recoveredValue2)).setTextStrikethroughType((com.spire.presentation.TextStrikethroughType)(recoveredValue61));
               int recoveredValue62 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
               if (recoveredValue62 != 0) {
                  int recoveredValue63 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
                  if (recoveredValue63 != 1) {
                     int recoveredValue64 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
                     if (recoveredValue64 != 2) {
                        boolean recoveredValue65 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                        if ((recoveredValue65 ? 1 : 0) == 0) {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        } else {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        }
                     } else {
                        ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(-25.0F));
                        boolean recoveredValue66 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                        if ((recoveredValue66 ? 1 : 0) == 0) {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        } else {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(30.0F));
                     boolean recoveredValue67 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                     if ((recoveredValue67 ? 1 : 0) == 0) {
                        return (com.spire.presentation.PortionEx)(recoveredValue2);
                     } else {
                        return (com.spire.presentation.PortionEx)(recoveredValue2);
                     }
                  }
               } else {
                  ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(0.0F));
                  boolean recoveredValue68 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                  if ((recoveredValue68 ? 1 : 0) == 0) {
                     return (com.spire.presentation.PortionEx)(recoveredValue2);
                  } else {
                     return (com.spire.presentation.PortionEx)(recoveredValue2);
                  }
               }
            }
         } else {
            com.spire.presentation.TriState recoveredValue69 = com.spire.presentation.TriState.TRUE;
            ((com.spire.presentation.PortionEx)(recoveredValue2)).isItalic((com.spire.presentation.TriState)(recoveredValue69));
            boolean recoveredValue70 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2505__u2516_();
            if ((recoveredValue70 ? 1 : 0) == 0) {
               com.spire.presentation.TextStrikethroughType recoveredValue71 = com.spire.presentation.TextStrikethroughType.NONE;
               ((com.spire.presentation.PortionEx)(recoveredValue2)).setTextStrikethroughType((com.spire.presentation.TextStrikethroughType)(recoveredValue71));
               int recoveredValue72 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
               if (recoveredValue72 != 0) {
                  int recoveredValue73 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
                  if (recoveredValue73 != 1) {
                     int recoveredValue74 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
                     if (recoveredValue74 != 2) {
                        boolean recoveredValue75 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                        if ((recoveredValue75 ? 1 : 0) == 0) {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        } else {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        }
                     } else {
                        ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(-25.0F));
                        boolean recoveredValue76 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                        if ((recoveredValue76 ? 1 : 0) == 0) {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        } else {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(30.0F));
                     boolean recoveredValue77 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                     if ((recoveredValue77 ? 1 : 0) == 0) {
                        return (com.spire.presentation.PortionEx)(recoveredValue2);
                     } else {
                        return (com.spire.presentation.PortionEx)(recoveredValue2);
                     }
                  }
               } else {
                  ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(0.0F));
                  boolean recoveredValue78 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                  if ((recoveredValue78 ? 1 : 0) == 0) {
                     return (com.spire.presentation.PortionEx)(recoveredValue2);
                  } else {
                     return (com.spire.presentation.PortionEx)(recoveredValue2);
                  }
               }
            } else {
               com.spire.presentation.TextStrikethroughType recoveredValue79 = com.spire.presentation.TextStrikethroughType.SINGLE;
               ((com.spire.presentation.PortionEx)(recoveredValue2)).setTextStrikethroughType((com.spire.presentation.TextStrikethroughType)(recoveredValue79));
               int recoveredValue80 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
               if (recoveredValue80 != 0) {
                  int recoveredValue81 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
                  if (recoveredValue81 != 1) {
                     int recoveredValue82 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2446__u251A_();
                     if (recoveredValue82 != 2) {
                        boolean recoveredValue83 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                        if ((recoveredValue83 ? 1 : 0) == 0) {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        } else {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        }
                     } else {
                        ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(-25.0F));
                        boolean recoveredValue84 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                        if ((recoveredValue84 ? 1 : 0) == 0) {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        } else {
                           return (com.spire.presentation.PortionEx)(recoveredValue2);
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(30.0F));
                     boolean recoveredValue85 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                     if ((recoveredValue85 ? 1 : 0) == 0) {
                        return (com.spire.presentation.PortionEx)(recoveredValue2);
                     } else {
                        return (com.spire.presentation.PortionEx)(recoveredValue2);
                     }
                  }
               } else {
                  ((com.spire.presentation.PortionEx)(recoveredValue2)).setScriptDistance((float)(0.0F));
                  boolean recoveredValue86 = ((com.spire.presentation.packages.sprsso)(arg1)).spr_u2583__u2516_();
                  if ((recoveredValue86 ? 1 : 0) == 0) {
                     return (com.spire.presentation.PortionEx)(recoveredValue2);
                  } else {
                     return (com.spire.presentation.PortionEx)(recoveredValue2);
                  }
               }
            }
         }
      }
   }

   private com.spire.presentation.TextAlignmentType spr_u2503__u2595_(int arg0) {
      if (arg0 != 0) {
         if (arg0 != 1) {
            if (arg0 != 2) {
               com.spire.presentation.TextAlignmentType recoveredValue0 = com.spire.presentation.TextAlignmentType.LEFT;
               return (com.spire.presentation.TextAlignmentType)(recoveredValue0);
            } else {
               com.spire.presentation.TextAlignmentType recoveredValue1 = com.spire.presentation.TextAlignmentType.CENTER;
               return (com.spire.presentation.TextAlignmentType)(recoveredValue1);
            }
         } else {
            com.spire.presentation.TextAlignmentType recoveredValue2 = com.spire.presentation.TextAlignmentType.RIGHT;
            return (com.spire.presentation.TextAlignmentType)(recoveredValue2);
         }
      } else {
         com.spire.presentation.TextAlignmentType recoveredValue3 = com.spire.presentation.TextAlignmentType.LEFT;
         return (com.spire.presentation.TextAlignmentType)(recoveredValue3);
      }
   }

   private java.lang.String spr_u2524__u2595_(java.lang.String arg0, java.lang.String arg1) {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
      java.lang.String recoveredValue2 = "\\";
      java.lang.StringBuilder recoveredValue3 = ((java.lang.StringBuilder)(recoveredValue1)).append((java.lang.String)(recoveredValue2));
      java.lang.StringBuilder recoveredValue4 = ((java.lang.StringBuilder)(recoveredValue3)).append((java.lang.String)(arg1));
      java.lang.String recoveredValue5 = ((java.lang.StringBuilder)(recoveredValue4)).toString();
      boolean recoveredValue6 = ((java.lang.String)(arg0)).contains((java.lang.CharSequence)(recoveredValue5));
      if ((recoveredValue6 ? 1 : 0) == 0) {
         return (java.lang.String)(arg0);
      } else {
         java.lang.StringBuilder recoveredValue8 = new java.lang.StringBuilder();
         java.lang.String recoveredValue9 = "p\u001f";
         java.lang.String recoveredValue10 = com.spire.presentation.packages.sprouaa.spr_u2156__u201C_((java.lang.String)(recoveredValue9));
         java.lang.StringBuilder recoveredValue11 = ((java.lang.StringBuilder)(recoveredValue8)).insert((int)(0), (java.lang.String)(recoveredValue10));
         java.lang.StringBuilder recoveredValue12 = ((java.lang.StringBuilder)(recoveredValue11)).append((java.lang.String)(arg1));
         java.lang.String recoveredValue13 = ((java.lang.StringBuilder)(recoveredValue12)).toString();
         boolean recoveredValue14 = ((java.lang.String)(arg0)).contains((java.lang.CharSequence)(recoveredValue13));
         if (!((recoveredValue14 ? 1 : 0) == 0)) {
            java.lang.StringBuilder recoveredValue16 = new java.lang.StringBuilder();
            java.lang.String recoveredValue17 = ")\u0000";
            java.lang.String recoveredValue18 = com.spire.presentation.packages.sprcye.spr_u2156__u201C_((java.lang.String)(recoveredValue17));
            java.lang.StringBuilder recoveredValue19 = ((java.lang.StringBuilder)(recoveredValue16)).insert((int)(0), (java.lang.String)(recoveredValue18));
            java.lang.StringBuilder recoveredValue20 = ((java.lang.StringBuilder)(recoveredValue19)).append((java.lang.String)(arg1));
            java.lang.String recoveredValue21 = ((java.lang.StringBuilder)(recoveredValue20)).toString();
            java.lang.String recoveredValue22 = ((java.lang.String)(arg0)).replace((java.lang.CharSequence)(recoveredValue21), (java.lang.CharSequence)(arg1));
            java.lang.String recoveredValue23 = recoveredValue22;
            return (java.lang.String)(recoveredValue22);
         }
         java.lang.StringBuilder recoveredValue25 = new java.lang.StringBuilder();
         java.lang.String recoveredValue26 = "\\";
         java.lang.StringBuilder recoveredValue27 = ((java.lang.StringBuilder)(recoveredValue25)).insert((int)(0), (java.lang.String)(recoveredValue26));
         java.lang.StringBuilder recoveredValue28 = ((java.lang.StringBuilder)(recoveredValue27)).append((java.lang.String)(arg1));
         java.lang.String recoveredValue29 = ((java.lang.StringBuilder)(recoveredValue28)).toString();
         java.lang.String recoveredValue30 = ((java.lang.String)(arg0)).replace((java.lang.CharSequence)(recoveredValue29), (java.lang.CharSequence)(arg1));
         java.lang.String recoveredValue31 = recoveredValue30;
         return (java.lang.String)(recoveredValue31);
      }
   }

   private void spr_u233E__u2595_(com.spire.presentation.IAutoShape arg0, com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprbv> arg1, int arg2, com.spire.presentation.ISlide arg3, com.spire.presentation.ParagraphEx arg4) throws java.lang.Exception {
      com.spire.presentation.IAutoShape recoveredValue0 = arg0;
      com.spire.presentation.ParagraphEx recoveredValue1 = arg4;
      com.spire.presentation.ISlide recoveredValue2 = arg3;
      int recoveredValue3 = 0;
      com.spire.presentation.IAutoShape recoveredValue4 = (com.spire.presentation.IAutoShape)(recoveredValue0);
      com.spire.presentation.ParagraphEx recoveredValue5 = (com.spire.presentation.ParagraphEx)(recoveredValue1);
      com.spire.presentation.ISlide recoveredValue6 = (com.spire.presentation.ISlide)(recoveredValue2);
      int recoveredValue7 = (int)(recoveredValue3);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         int recoveredValue10 = ((com.spire.presentation.packages.sprvrx)(arg1)).size();
         if (recoveredValue8 >= recoveredValue10) {
            boolean recoveredValue11 = this.spr_u222B__u25A0_((com.spire.presentation.IAutoShape)(recoveredValue4), (com.spire.presentation.ISlide)(recoveredValue6));
            com.spire.presentation.IAutoShape recoveredValue27;
            com.spire.presentation.ISlide recoveredValue28;
            joinrecoveredValue12: {
      if ((recoveredValue11 ? 1 : 0) == 0) {
               recoveredValue27 = (com.spire.presentation.IAutoShape)(recoveredValue4);
      recoveredValue28 = (com.spire.presentation.ISlide)(recoveredValue6);
               break joinrecoveredValue12;
            } else {
               com.spire.presentation.packages.sprrbca recoveredValue14 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
               com.spire.presentation.collections.SlideCollection recoveredValue15 = ((com.spire.presentation.packages.sprrbca)(recoveredValue14)).spr_u250A__u3181_();
               int recoveredValue16 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u203C_;
               com.spire.presentation.ISlide recoveredValue17 = ((com.spire.presentation.collections.SlideCollection)(recoveredValue15)).get((int)(recoveredValue16));
               com.spire.presentation.ISlide recoveredValue18 = recoveredValue17;
               com.spire.presentation.ShapeCollection recoveredValue19 = ((com.spire.presentation.ISlide)(recoveredValue17)).getShapes();
               com.spire.presentation.ShapeCollection recoveredValue20 = ((com.spire.presentation.ISlide)(recoveredValue18)).getShapes();
               int recoveredValue21 = ((com.spire.presentation.ShapeCollection)(recoveredValue20)).getCount();
               int recoveredValue22 = (recoveredValue21 - 1);
               com.spire.presentation.IShape recoveredValue23 = ((com.spire.presentation.ShapeCollection)(recoveredValue19)).get((int)(recoveredValue22));
               com.spire.presentation.IAutoShape recoveredValue24 = (com.spire.presentation.IAutoShape)((java.lang.Object)(recoveredValue23));
               com.spire.presentation.IAutoShape recoveredValue25 = recoveredValue24;
               recoveredValue27 = (com.spire.presentation.IAutoShape)(recoveredValue25);
      recoveredValue28 = (com.spire.presentation.ISlide)(recoveredValue18);
               break joinrecoveredValue12;
            }
            }
            com.spire.presentation.IAutoShape recoveredValue29 = recoveredValue27;
            com.spire.presentation.ParagraphEx recoveredValue30 = recoveredValue5;
            com.spire.presentation.ISlide recoveredValue31 = recoveredValue28;
            return;
         } else {
            java.lang.Object recoveredValue32 = ((com.spire.presentation.packages.sprvrx)(arg1)).get((int)(recoveredValue7));
            com.spire.presentation.packages.sprbv recoveredValue33 = (com.spire.presentation.packages.sprbv)((java.lang.Object)(recoveredValue32));
            com.spire.presentation.packages.sprbv recoveredValue34 = recoveredValue33;
            boolean recoveredValue35 = ((java.lang.Object)(recoveredValue33) instanceof com.spire.presentation.packages.sprfxo);
            com.spire.presentation.IAutoShape recoveredValue139;
            com.spire.presentation.ParagraphEx recoveredValue140;
            com.spire.presentation.ISlide recoveredValue141;
            joinrecoveredValue36: {
      if ((recoveredValue35 ? 1 : 0) == 0) {
               boolean recoveredValue37 = ((java.lang.Object)(recoveredValue34) instanceof com.spire.presentation.packages.sprfuo);
               if ((recoveredValue37 ? 1 : 0) == 0) {
                  boolean recoveredValue38 = ((java.lang.Object)(recoveredValue34) instanceof com.spire.presentation.packages.sprxap);
                  if ((recoveredValue38 ? 1 : 0) == 0) {
                     recoveredValue139 = (com.spire.presentation.IAutoShape)(recoveredValue4);
      recoveredValue140 = (com.spire.presentation.ParagraphEx)(recoveredValue5);
      recoveredValue141 = (com.spire.presentation.ISlide)(recoveredValue6);
                     break joinrecoveredValue36;
                  } else {
                     com.spire.presentation.IAutoShape recoveredValue68;
                     com.spire.presentation.ParagraphEx recoveredValue69;
                     joinrecoveredValue40: {
               if (recoveredValue7 < 1) {
                        recoveredValue68 = (com.spire.presentation.IAutoShape)(recoveredValue4);
               recoveredValue69 = (com.spire.presentation.ParagraphEx)(recoveredValue5);
                        break joinrecoveredValue40;
                     } else {
                        int recoveredValue42 = (recoveredValue7 - 1);
                        java.lang.Object recoveredValue43 = ((com.spire.presentation.packages.sprvrx)(arg1)).get((int)(recoveredValue42));
                        boolean recoveredValue44 = ((java.lang.Object)(recoveredValue43) instanceof com.spire.presentation.packages.sprfuo);
                        if ((recoveredValue44 ? 1 : 0) == 0) {
                           recoveredValue68 = (com.spire.presentation.IAutoShape)(recoveredValue4);
               recoveredValue69 = (com.spire.presentation.ParagraphEx)(recoveredValue5);
                           break joinrecoveredValue40;
                        } else {
                           com.spire.presentation.IAutoShape recoveredValue46 = this.spr_u2511__u2595_((com.spire.presentation.ISlide)(arg3));
                           com.spire.presentation.IAutoShape recoveredValue47 = recoveredValue46;
                           com.spire.presentation.drawing.FillFormat recoveredValue48 = ((com.spire.presentation.IAutoShape)(recoveredValue46)).getFill();
                           com.spire.presentation.drawing.FillFormatType recoveredValue49 = com.spire.presentation.drawing.FillFormatType.NONE;
                           ((com.spire.presentation.drawing.FillFormat)(recoveredValue48)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue49));
                           com.spire.presentation.TextLineFormat recoveredValue50 = ((com.spire.presentation.IAutoShape)(recoveredValue46)).getLine();
                           com.spire.presentation.drawing.FillFormatType recoveredValue51 = com.spire.presentation.drawing.FillFormatType.NONE;
                           ((com.spire.presentation.TextLineFormat)(recoveredValue50)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue51));
                           com.spire.presentation.ITextFrameProperties recoveredValue52 = ((com.spire.presentation.IAutoShape)(recoveredValue46)).getTextFrame();
                           java.lang.String recoveredValue53 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue52)).getText();
                           boolean recoveredValue54 = ((java.lang.String)(recoveredValue53)).isEmpty();
                           joinrecoveredValue55: {
                     if ((recoveredValue54 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue55;
                           } else {
                              com.spire.presentation.ITextFrameProperties recoveredValue57 = ((com.spire.presentation.IAutoShape)(recoveredValue47)).getTextFrame();
                              com.spire.presentation.collections.ParagraphCollection recoveredValue58 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue57)).getParagraphs();
                              ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue58)).clear();
                              
                              break joinrecoveredValue55;
                           }
                           }
                           com.spire.presentation.ParagraphEx recoveredValue61 = new com.spire.presentation.ParagraphEx();
                           com.spire.presentation.ParagraphEx recoveredValue62 = recoveredValue61;
                           com.spire.presentation.TextAlignmentType recoveredValue63 = com.spire.presentation.TextAlignmentType.LEFT;
                           ((com.spire.presentation.ParagraphEx)(recoveredValue62)).setAlignment((com.spire.presentation.TextAlignmentType)(recoveredValue63));
                           com.spire.presentation.ITextFrameProperties recoveredValue64 = ((com.spire.presentation.IAutoShape)(recoveredValue47)).getTextFrame();
                           com.spire.presentation.collections.ParagraphCollection recoveredValue65 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue64)).getParagraphs();
                           int recoveredValue66 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue65)).append((com.spire.presentation.ParagraphEx)(recoveredValue62));
                           recoveredValue68 = (com.spire.presentation.IAutoShape)(recoveredValue47);
               recoveredValue69 = (com.spire.presentation.ParagraphEx)(recoveredValue62);
                           break joinrecoveredValue40;
                        }
                     }
                     }
                     com.spire.presentation.packages.sprxap recoveredValue70 = (com.spire.presentation.packages.sprxap)((java.lang.Object)(recoveredValue34));
                     com.spire.presentation.packages.sprxap recoveredValue71 = recoveredValue70;
                     java.lang.String recoveredValue72 = ((com.spire.presentation.packages.sprxap)(recoveredValue70)).spr_u2523__u00AC_();
                     java.lang.String recoveredValue73 = recoveredValue72;
                     int recoveredValue74 = ((com.spire.presentation.packages.sprvrx)(arg1)).size();
                     int recoveredValue75 = (recoveredValue74 - 1);
                     java.lang.String recoveredValue86;
                     joinrecoveredValue76: {
               if (recoveredValue7 != recoveredValue75) {
                        recoveredValue86 = (java.lang.String)(recoveredValue73);
                        break joinrecoveredValue76;
                     } else {
                        java.lang.String recoveredValue78 = "\n";
                        boolean recoveredValue79 = ((java.lang.String)(recoveredValue73)).endsWith((java.lang.String)(recoveredValue78));
                        if ((recoveredValue79 ? 1 : 0) == 0) {
                           recoveredValue86 = (java.lang.String)(recoveredValue73);
                           break joinrecoveredValue76;
                        } else {
                           int recoveredValue81 = ((java.lang.String)(recoveredValue73)).length();
                           int recoveredValue82 = (recoveredValue81 - 1);
                           java.lang.String recoveredValue83 = ((java.lang.String)(recoveredValue73)).substring((int)(0), (int)(recoveredValue82));
                           java.lang.String recoveredValue84 = recoveredValue83;
                           recoveredValue86 = (java.lang.String)(recoveredValue84);
                           break joinrecoveredValue76;
                        }
                     }
                     }
                     java.lang.String recoveredValue87 = "&c";
                     java.lang.String recoveredValue88 = com.spire.presentation.packages.sprouaa.spr_u2156__u201C_((java.lang.String)(recoveredValue87));
                     boolean recoveredValue89 = ((java.lang.String)(recoveredValue86)).equals((java.lang.Object)(recoveredValue88));
                     if ((recoveredValue89 ? 1 : 0) != 0) {
                        recoveredValue139 = (com.spire.presentation.IAutoShape)(recoveredValue68);
      recoveredValue140 = (com.spire.presentation.ParagraphEx)(recoveredValue69);
      recoveredValue141 = (com.spire.presentation.ISlide)(recoveredValue6);
                        break joinrecoveredValue36;
                     } else {
                        java.lang.String recoveredValue91 = "\n";
                        boolean recoveredValue92 = ((java.lang.String)(recoveredValue86)).equals((java.lang.Object)(recoveredValue91));
                        if ((recoveredValue92 ? 1 : 0) == 0) {
                           java.lang.String recoveredValue93 = "\n";
                           boolean recoveredValue94 = ((java.lang.String)(recoveredValue86)).endsWith((java.lang.String)(recoveredValue93));
                           com.spire.presentation.IAutoShape recoveredValue119;
                           com.spire.presentation.ParagraphEx recoveredValue120;
                           com.spire.presentation.ISlide recoveredValue121;
                           joinrecoveredValue95: {
                     if ((recoveredValue94 ? 1 : 0) == 0) {
                              recoveredValue119 = (com.spire.presentation.IAutoShape)(recoveredValue68);
                     recoveredValue120 = (com.spire.presentation.ParagraphEx)(recoveredValue69);
                     recoveredValue121 = (com.spire.presentation.ISlide)(recoveredValue6);
                              break joinrecoveredValue95;
                           } else {
                              boolean recoveredValue97 = this.spr_u222B__u25A0_((com.spire.presentation.IAutoShape)(recoveredValue68), (com.spire.presentation.ISlide)(recoveredValue6));
                              if ((recoveredValue97 ? 1 : 0) == 0) {
                                 recoveredValue119 = (com.spire.presentation.IAutoShape)(recoveredValue68);
                     recoveredValue120 = (com.spire.presentation.ParagraphEx)(recoveredValue69);
                     recoveredValue121 = (com.spire.presentation.ISlide)(recoveredValue6);
                                 break joinrecoveredValue95;
                              } else {
                                 com.spire.presentation.packages.sprrbca recoveredValue99 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
                                 com.spire.presentation.collections.SlideCollection recoveredValue100 = ((com.spire.presentation.packages.sprrbca)(recoveredValue99)).spr_u250A__u3181_();
                                 int recoveredValue101 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u203C_;
                                 com.spire.presentation.ISlide recoveredValue102 = ((com.spire.presentation.collections.SlideCollection)(recoveredValue100)).get((int)(recoveredValue101));
                                 com.spire.presentation.ISlide recoveredValue103 = recoveredValue102;
                                 com.spire.presentation.ShapeCollection recoveredValue104 = ((com.spire.presentation.ISlide)(recoveredValue102)).getShapes();
                                 com.spire.presentation.ShapeCollection recoveredValue105 = ((com.spire.presentation.ISlide)(recoveredValue103)).getShapes();
                                 int recoveredValue106 = ((com.spire.presentation.ShapeCollection)(recoveredValue105)).getCount();
                                 int recoveredValue107 = (recoveredValue106 - 1);
                                 com.spire.presentation.IShape recoveredValue108 = ((com.spire.presentation.ShapeCollection)(recoveredValue104)).get((int)(recoveredValue107));
                                 com.spire.presentation.IAutoShape recoveredValue109 = (com.spire.presentation.IAutoShape)((java.lang.Object)(recoveredValue108));
                                 com.spire.presentation.IAutoShape recoveredValue110 = recoveredValue109;
                                 com.spire.presentation.ParagraphEx recoveredValue112 = new com.spire.presentation.ParagraphEx();
                                 com.spire.presentation.ParagraphEx recoveredValue113 = recoveredValue112;
                                 com.spire.presentation.TextAlignmentType recoveredValue114 = com.spire.presentation.TextAlignmentType.LEFT;
                                 ((com.spire.presentation.ParagraphEx)(recoveredValue113)).setAlignment((com.spire.presentation.TextAlignmentType)(recoveredValue114));
                                 com.spire.presentation.ITextFrameProperties recoveredValue115 = ((com.spire.presentation.IAutoShape)(recoveredValue110)).getTextFrame();
                                 com.spire.presentation.collections.ParagraphCollection recoveredValue116 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue115)).getParagraphs();
                                 int recoveredValue117 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue116)).append((com.spire.presentation.ParagraphEx)(recoveredValue113));
                                 recoveredValue119 = (com.spire.presentation.IAutoShape)(recoveredValue110);
                     recoveredValue120 = (com.spire.presentation.ParagraphEx)(recoveredValue113);
                     recoveredValue121 = (com.spire.presentation.ISlide)(recoveredValue103);
                                 break joinrecoveredValue95;
                              }
                           }
                           }
                           com.spire.presentation.collections.TextRangeCollection recoveredValue122 = ((com.spire.presentation.ParagraphEx)(recoveredValue120)).getTextRanges();
                           com.spire.presentation.packages.sprsso recoveredValue123 = ((com.spire.presentation.packages.sprxap)(recoveredValue71)).spr_u2530__u2516_();
                           com.spire.presentation.PortionEx recoveredValue124 = this.spr_uFE3B__u2595_((java.lang.String)(recoveredValue86), (com.spire.presentation.packages.sprsso)(recoveredValue123));
                           int recoveredValue125 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue122)).append((com.spire.presentation.PortionEx)(recoveredValue124));
                           recoveredValue139 = (com.spire.presentation.IAutoShape)(recoveredValue119);
      recoveredValue140 = (com.spire.presentation.ParagraphEx)(recoveredValue120);
      recoveredValue141 = (com.spire.presentation.ISlide)(recoveredValue121);
                           break joinrecoveredValue36;
                        } else {
                           recoveredValue139 = (com.spire.presentation.IAutoShape)(recoveredValue68);
      recoveredValue140 = (com.spire.presentation.ParagraphEx)(recoveredValue69);
      recoveredValue141 = (com.spire.presentation.ISlide)(recoveredValue6);
                           break joinrecoveredValue36;
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprfuo recoveredValue128 = (com.spire.presentation.packages.sprfuo)((java.lang.Object)(recoveredValue34));
                  this.spr_u2339__u25A0_((com.spire.presentation.packages.sprfuo)(recoveredValue128), (com.spire.presentation.IAutoShape)(arg0));
                  recoveredValue139 = (com.spire.presentation.IAutoShape)(recoveredValue4);
      recoveredValue140 = (com.spire.presentation.ParagraphEx)(recoveredValue5);
      recoveredValue141 = (com.spire.presentation.ISlide)(recoveredValue6);
                  break joinrecoveredValue36;
               }
            } else {
               com.spire.presentation.packages.sprfxo recoveredValue130 = (com.spire.presentation.packages.sprfxo)((java.lang.Object)(recoveredValue34));
               com.spire.presentation.packages.sprfxo recoveredValue131 = recoveredValue130;
               com.spire.presentation.collections.TextRangeCollection recoveredValue132 = ((com.spire.presentation.ParagraphEx)(arg4)).getTextRanges();
               java.lang.String recoveredValue133 = ((com.spire.presentation.packages.sprfxo)(recoveredValue131)).spr_u2517__u2516_();
               com.spire.presentation.packages.sprsso recoveredValue134 = ((com.spire.presentation.packages.sprfxo)(recoveredValue131)).spr_u2530__u2516_();
               com.spire.presentation.PortionEx recoveredValue135 = this.spr_uFE3B__u2595_((java.lang.String)(recoveredValue133), (com.spire.presentation.packages.sprsso)(recoveredValue134));
               int recoveredValue136 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue132)).append((com.spire.presentation.PortionEx)(recoveredValue135));
               com.spire.presentation.packages.sprfxo recoveredValue137 = (com.spire.presentation.packages.sprfxo)((java.lang.Object)(recoveredValue34));
               this.spr_u25CF__u2595_((com.spire.presentation.packages.sprfxo)(recoveredValue137), (com.spire.presentation.ParagraphEx)(arg4));
               recoveredValue139 = (com.spire.presentation.IAutoShape)(recoveredValue4);
      recoveredValue140 = (com.spire.presentation.ParagraphEx)(recoveredValue5);
      recoveredValue141 = (com.spire.presentation.ISlide)(recoveredValue6);
               break joinrecoveredValue36;
            }
            }
            int recoveredValue142 = recoveredValue7 + (1);
            com.spire.presentation.IAutoShape recoveredValue143 = (com.spire.presentation.IAutoShape)(recoveredValue139);
            com.spire.presentation.ParagraphEx recoveredValue144 = (com.spire.presentation.ParagraphEx)(recoveredValue140);
            com.spire.presentation.ISlide recoveredValue145 = (com.spire.presentation.ISlide)(recoveredValue141);
            int recoveredValue146 = (int)(recoveredValue142);
            int recoveredValue147 = (int)(recoveredValue142);
            recoveredValue4 = recoveredValue143;
            recoveredValue5 = recoveredValue144;
            recoveredValue6 = recoveredValue145;
            recoveredValue7 = recoveredValue146;
            recoveredValue8 = recoveredValue147;
            continue looprecoveredValue9;
         }
      }
   }

   private void spr_u203C__u25A0_(com.spire.presentation.packages.sprtwo arg0, com.spire.presentation.IAutoShape arg1, int[] arg2, int arg3, boolean[] arg4) {
      if (arg0 == null) {
         arg2[0] = 0;
         com.spire.presentation.ITextFrameProperties recoveredValue0 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
         com.spire.presentation.collections.ParagraphCollection recoveredValue1 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue0)).getParagraphs();
         com.spire.presentation.ITextFrameProperties recoveredValue2 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
         com.spire.presentation.collections.ParagraphCollection recoveredValue3 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue2)).getParagraphs();
         int recoveredValue4 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue3)).getCount();
         int recoveredValue5 = (recoveredValue4 - 1);
         com.spire.presentation.ParagraphEx recoveredValue6 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue1)).get((int)(recoveredValue5));
         com.spire.presentation.TextBulletType recoveredValue7 = com.spire.presentation.TextBulletType.NONE;
         ((com.spire.presentation.ParagraphEx)(recoveredValue6)).setBulletType((com.spire.presentation.TextBulletType)(recoveredValue7));
         return;
      } else {
         int recoveredValue8 = ((com.spire.presentation.packages.sprtwo)(arg0)).spr_u2588__u2516_();
         int recoveredValue9 = recoveredValue8;
         com.spire.presentation.ITextFrameProperties recoveredValue10 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
         com.spire.presentation.collections.ParagraphCollection recoveredValue11 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue10)).getParagraphs();
         com.spire.presentation.ITextFrameProperties recoveredValue12 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
         com.spire.presentation.collections.ParagraphCollection recoveredValue13 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue12)).getParagraphs();
         int recoveredValue14 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue13)).getCount();
         int recoveredValue15 = (recoveredValue14 - 1);
         com.spire.presentation.ParagraphEx recoveredValue16 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue11)).get((int)(recoveredValue15));
         ((com.spire.presentation.ParagraphEx)(recoveredValue16)).setIndent((float)(-20.0F));
         com.spire.presentation.ITextFrameProperties recoveredValue17 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
         com.spire.presentation.collections.ParagraphCollection recoveredValue18 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue17)).getParagraphs();
         com.spire.presentation.ITextFrameProperties recoveredValue19 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
         com.spire.presentation.collections.ParagraphCollection recoveredValue20 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue19)).getParagraphs();
         int recoveredValue21 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue20)).getCount();
         int recoveredValue22 = (recoveredValue21 - 1);
         com.spire.presentation.ParagraphEx recoveredValue23 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue18)).get((int)(recoveredValue22));
         java.lang.String recoveredValue24 = ((com.spire.presentation.ParagraphEx)(recoveredValue23)).getText();
         java.lang.String recoveredValue25 = "J";
         java.lang.String recoveredValue26 = com.spire.presentation.packages.sprouaa.spr_u2156__u201C_((java.lang.String)(recoveredValue25));
         boolean recoveredValue27 = ((java.lang.String)(recoveredValue24)).contains((java.lang.CharSequence)(recoveredValue26));
         if (!((recoveredValue27 ? 1 : 0) == 0)) {
            com.spire.presentation.ITextFrameProperties recoveredValue28 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
            com.spire.presentation.collections.ParagraphCollection recoveredValue29 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue28)).getParagraphs();
            com.spire.presentation.ITextFrameProperties recoveredValue30 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
            com.spire.presentation.collections.ParagraphCollection recoveredValue31 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue30)).getParagraphs();
            int recoveredValue32 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue31)).getCount();
            int recoveredValue33 = (recoveredValue32 - 1);
            com.spire.presentation.ParagraphEx recoveredValue34 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue29)).get((int)(recoveredValue33));
            com.spire.presentation.TextBulletType recoveredValue35 = com.spire.presentation.TextBulletType.NONE;
            ((com.spire.presentation.ParagraphEx)(recoveredValue34)).setBulletType((com.spire.presentation.TextBulletType)(recoveredValue35));
            return;
         }
         joinrecoveredValue36: {
   if (arg3 == 0) {
            boolean recoveredValue37 = ((com.spire.presentation.packages.sprtwo)(arg0)).spr_u252B__u2516_();
            joinrecoveredValue38: {
      if ((recoveredValue37 ? 1 : 0) == 0) {
               com.spire.presentation.ITextFrameProperties recoveredValue39 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
               com.spire.presentation.collections.ParagraphCollection recoveredValue40 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue39)).getParagraphs();
               com.spire.presentation.ITextFrameProperties recoveredValue41 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
               com.spire.presentation.collections.ParagraphCollection recoveredValue42 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue41)).getParagraphs();
               int recoveredValue43 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue42)).getCount();
               int recoveredValue44 = (recoveredValue43 - 1);
               com.spire.presentation.ParagraphEx recoveredValue45 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue40)).get((int)(recoveredValue44));
               com.spire.presentation.TextBulletType recoveredValue46 = com.spire.presentation.TextBulletType.SYMBOL;
               ((com.spire.presentation.ParagraphEx)(recoveredValue45)).setBulletType((com.spire.presentation.TextBulletType)(recoveredValue46));
               
               break joinrecoveredValue38;
            } else {
               com.spire.presentation.ITextFrameProperties recoveredValue48 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
               com.spire.presentation.collections.ParagraphCollection recoveredValue49 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue48)).getParagraphs();
               com.spire.presentation.ITextFrameProperties recoveredValue50 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
               com.spire.presentation.collections.ParagraphCollection recoveredValue51 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue50)).getParagraphs();
               int recoveredValue52 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue51)).getCount();
               int recoveredValue53 = (recoveredValue52 - 1);
               com.spire.presentation.ParagraphEx recoveredValue54 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue49)).get((int)(recoveredValue53));
               com.spire.presentation.TextBulletType recoveredValue55 = com.spire.presentation.TextBulletType.NUMBERED;
               ((com.spire.presentation.ParagraphEx)(recoveredValue54)).setBulletType((com.spire.presentation.TextBulletType)(recoveredValue55));
               
               break joinrecoveredValue38;
            }
            }
            boolean recoveredValue57 = arg4[0];
            joinrecoveredValue58: {
      if ((recoveredValue57 ? 1 : 0) == 0) {
               
               break joinrecoveredValue58;
            } else {
               
               break joinrecoveredValue58;
            }
            }
            arg4[0] = ((1 & 1) != 0);
            
            break joinrecoveredValue36;
         } else {
            if (arg3 <= 0) {
               if (arg3 <= 0) {
                  
                  break joinrecoveredValue36;
               } else {
                  com.spire.presentation.packages.sprcxo recoveredValue63 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2026_;
                  com.spire.presentation.packages.sprvrx recoveredValue64 = ((com.spire.presentation.packages.sprcxo)(recoveredValue63)).spr_u2476__u2516_();
                  int recoveredValue65 = (arg3 - 1);
                  java.lang.Object recoveredValue66 = ((com.spire.presentation.packages.sprvrx)(recoveredValue64)).get((int)(recoveredValue65));
                  boolean recoveredValue67 = ((java.lang.Object)(recoveredValue66) instanceof com.spire.presentation.packages.sprhqo);
                  if ((recoveredValue67 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue36;
                  } else {
                     com.spire.presentation.packages.sprcxo recoveredValue69 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2026_;
                     com.spire.presentation.packages.sprvrx recoveredValue70 = ((com.spire.presentation.packages.sprcxo)(recoveredValue69)).spr_u2476__u2516_();
                     int recoveredValue71 = (arg3 - 1);
                     java.lang.Object recoveredValue72 = ((com.spire.presentation.packages.sprvrx)(recoveredValue70)).get((int)(recoveredValue71));
                     com.spire.presentation.packages.sprhqo recoveredValue73 = (com.spire.presentation.packages.sprhqo)((java.lang.Object)(recoveredValue72));
                     com.spire.presentation.packages.sprtwo recoveredValue74 = ((com.spire.presentation.packages.sprhqo)(recoveredValue73)).spr_u2512__u2516_();
                     if (recoveredValue74 != null) {
                        
                        break joinrecoveredValue36;
                     } else {
                        boolean recoveredValue76 = ((com.spire.presentation.packages.sprtwo)(arg0)).spr_u252B__u2516_();
                        joinrecoveredValue77: {
                  if ((recoveredValue76 ? 1 : 0) == 0) {
                           com.spire.presentation.ITextFrameProperties recoveredValue78 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
                           com.spire.presentation.collections.ParagraphCollection recoveredValue79 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue78)).getParagraphs();
                           com.spire.presentation.ITextFrameProperties recoveredValue80 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
                           com.spire.presentation.collections.ParagraphCollection recoveredValue81 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue80)).getParagraphs();
                           int recoveredValue82 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue81)).getCount();
                           int recoveredValue83 = (recoveredValue82 - 1);
                           com.spire.presentation.ParagraphEx recoveredValue84 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue79)).get((int)(recoveredValue83));
                           com.spire.presentation.TextBulletType recoveredValue85 = com.spire.presentation.TextBulletType.SYMBOL;
                           ((com.spire.presentation.ParagraphEx)(recoveredValue84)).setBulletType((com.spire.presentation.TextBulletType)(recoveredValue85));
                           
                           break joinrecoveredValue77;
                        } else {
                           com.spire.presentation.ITextFrameProperties recoveredValue87 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
                           com.spire.presentation.collections.ParagraphCollection recoveredValue88 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue87)).getParagraphs();
                           com.spire.presentation.ITextFrameProperties recoveredValue89 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
                           com.spire.presentation.collections.ParagraphCollection recoveredValue90 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue89)).getParagraphs();
                           int recoveredValue91 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue90)).getCount();
                           int recoveredValue92 = (recoveredValue91 - 1);
                           com.spire.presentation.ParagraphEx recoveredValue93 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue88)).get((int)(recoveredValue92));
                           com.spire.presentation.TextBulletType recoveredValue94 = com.spire.presentation.TextBulletType.NUMBERED;
                           ((com.spire.presentation.ParagraphEx)(recoveredValue93)).setBulletType((com.spire.presentation.TextBulletType)(recoveredValue94));
                           
                           break joinrecoveredValue77;
                        }
                        }
                        boolean recoveredValue96 = arg4[0];
                        joinrecoveredValue97: {
                  if ((recoveredValue96 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue97;
                        } else {
                           
                           break joinrecoveredValue97;
                        }
                        }
                        arg4[0] = ((1 & 1) != 0);
                        
                        break joinrecoveredValue36;
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprcxo recoveredValue101 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2026_;
               com.spire.presentation.packages.sprvrx recoveredValue102 = ((com.spire.presentation.packages.sprcxo)(recoveredValue101)).spr_u2476__u2516_();
               int recoveredValue103 = (arg3 - 1);
               java.lang.Object recoveredValue104 = ((com.spire.presentation.packages.sprvrx)(recoveredValue102)).get((int)(recoveredValue103));
               boolean recoveredValue105 = ((java.lang.Object)(recoveredValue104) instanceof com.spire.presentation.packages.sprhqo);
               if ((recoveredValue105 ? 1 : 0) == 0) {
                  boolean recoveredValue106 = ((com.spire.presentation.packages.sprtwo)(arg0)).spr_u252B__u2516_();
                  joinrecoveredValue107: {
            if ((recoveredValue106 ? 1 : 0) == 0) {
                     com.spire.presentation.ITextFrameProperties recoveredValue108 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
                     com.spire.presentation.collections.ParagraphCollection recoveredValue109 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue108)).getParagraphs();
                     com.spire.presentation.ITextFrameProperties recoveredValue110 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
                     com.spire.presentation.collections.ParagraphCollection recoveredValue111 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue110)).getParagraphs();
                     int recoveredValue112 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue111)).getCount();
                     int recoveredValue113 = (recoveredValue112 - 1);
                     com.spire.presentation.ParagraphEx recoveredValue114 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue109)).get((int)(recoveredValue113));
                     com.spire.presentation.TextBulletType recoveredValue115 = com.spire.presentation.TextBulletType.SYMBOL;
                     ((com.spire.presentation.ParagraphEx)(recoveredValue114)).setBulletType((com.spire.presentation.TextBulletType)(recoveredValue115));
                     
                     break joinrecoveredValue107;
                  } else {
                     com.spire.presentation.ITextFrameProperties recoveredValue117 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
                     com.spire.presentation.collections.ParagraphCollection recoveredValue118 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue117)).getParagraphs();
                     com.spire.presentation.ITextFrameProperties recoveredValue119 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
                     com.spire.presentation.collections.ParagraphCollection recoveredValue120 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue119)).getParagraphs();
                     int recoveredValue121 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue120)).getCount();
                     int recoveredValue122 = (recoveredValue121 - 1);
                     com.spire.presentation.ParagraphEx recoveredValue123 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue118)).get((int)(recoveredValue122));
                     com.spire.presentation.TextBulletType recoveredValue124 = com.spire.presentation.TextBulletType.NUMBERED;
                     ((com.spire.presentation.ParagraphEx)(recoveredValue123)).setBulletType((com.spire.presentation.TextBulletType)(recoveredValue124));
                     
                     break joinrecoveredValue107;
                  }
                  }
                  boolean recoveredValue126 = arg4[0];
                  joinrecoveredValue127: {
            if ((recoveredValue126 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue127;
                  } else {
                     
                     break joinrecoveredValue127;
                  }
                  }
                  arg4[0] = ((1 & 1) != 0);
                  
                  break joinrecoveredValue36;
               } else {
                  if (arg3 <= 0) {
                     
                     break joinrecoveredValue36;
                  } else {
                     com.spire.presentation.packages.sprcxo recoveredValue132 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2026_;
                     com.spire.presentation.packages.sprvrx recoveredValue133 = ((com.spire.presentation.packages.sprcxo)(recoveredValue132)).spr_u2476__u2516_();
                     int recoveredValue134 = (arg3 - 1);
                     java.lang.Object recoveredValue135 = ((com.spire.presentation.packages.sprvrx)(recoveredValue133)).get((int)(recoveredValue134));
                     boolean recoveredValue136 = ((java.lang.Object)(recoveredValue135) instanceof com.spire.presentation.packages.sprhqo);
                     if ((recoveredValue136 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue36;
                     } else {
                        com.spire.presentation.packages.sprcxo recoveredValue138 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2026_;
                        com.spire.presentation.packages.sprvrx recoveredValue139 = ((com.spire.presentation.packages.sprcxo)(recoveredValue138)).spr_u2476__u2516_();
                        int recoveredValue140 = (arg3 - 1);
                        java.lang.Object recoveredValue141 = ((com.spire.presentation.packages.sprvrx)(recoveredValue139)).get((int)(recoveredValue140));
                        com.spire.presentation.packages.sprhqo recoveredValue142 = (com.spire.presentation.packages.sprhqo)((java.lang.Object)(recoveredValue141));
                        com.spire.presentation.packages.sprtwo recoveredValue143 = ((com.spire.presentation.packages.sprhqo)(recoveredValue142)).spr_u2512__u2516_();
                        if (recoveredValue143 != null) {
                           
                           break joinrecoveredValue36;
                        } else {
                           boolean recoveredValue145 = ((com.spire.presentation.packages.sprtwo)(arg0)).spr_u252B__u2516_();
                           joinrecoveredValue146: {
                     if ((recoveredValue145 ? 1 : 0) == 0) {
                              com.spire.presentation.ITextFrameProperties recoveredValue147 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
                              com.spire.presentation.collections.ParagraphCollection recoveredValue148 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue147)).getParagraphs();
                              com.spire.presentation.ITextFrameProperties recoveredValue149 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
                              com.spire.presentation.collections.ParagraphCollection recoveredValue150 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue149)).getParagraphs();
                              int recoveredValue151 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue150)).getCount();
                              int recoveredValue152 = (recoveredValue151 - 1);
                              com.spire.presentation.ParagraphEx recoveredValue153 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue148)).get((int)(recoveredValue152));
                              com.spire.presentation.TextBulletType recoveredValue154 = com.spire.presentation.TextBulletType.SYMBOL;
                              ((com.spire.presentation.ParagraphEx)(recoveredValue153)).setBulletType((com.spire.presentation.TextBulletType)(recoveredValue154));
                              
                              break joinrecoveredValue146;
                           } else {
                              com.spire.presentation.ITextFrameProperties recoveredValue156 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
                              com.spire.presentation.collections.ParagraphCollection recoveredValue157 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue156)).getParagraphs();
                              com.spire.presentation.ITextFrameProperties recoveredValue158 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
                              com.spire.presentation.collections.ParagraphCollection recoveredValue159 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue158)).getParagraphs();
                              int recoveredValue160 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue159)).getCount();
                              int recoveredValue161 = (recoveredValue160 - 1);
                              com.spire.presentation.ParagraphEx recoveredValue162 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue157)).get((int)(recoveredValue161));
                              com.spire.presentation.TextBulletType recoveredValue163 = com.spire.presentation.TextBulletType.NUMBERED;
                              ((com.spire.presentation.ParagraphEx)(recoveredValue162)).setBulletType((com.spire.presentation.TextBulletType)(recoveredValue163));
                              
                              break joinrecoveredValue146;
                           }
                           }
                           boolean recoveredValue165 = arg4[0];
                           joinrecoveredValue166: {
                     if ((recoveredValue165 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue166;
                           } else {
                              
                              break joinrecoveredValue166;
                           }
                           }
                           arg4[0] = ((1 & 1) != 0);
                           
                           break joinrecoveredValue36;
                        }
                     }
                  }
               }
            }
         }
         }
         boolean recoveredValue170 = ((com.spire.presentation.packages.sprtwo)(arg0)).spr_u252B__u2516_();
         if (!((recoveredValue170 ? 1 : 0) == 0)) {
            com.spire.presentation.ITextFrameProperties recoveredValue171 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
            com.spire.presentation.collections.ParagraphCollection recoveredValue172 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue171)).getParagraphs();
            com.spire.presentation.ITextFrameProperties recoveredValue173 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
            com.spire.presentation.collections.ParagraphCollection recoveredValue174 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue173)).getParagraphs();
            int recoveredValue175 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue174)).getCount();
            int recoveredValue176 = (recoveredValue175 - 1);
            com.spire.presentation.ParagraphEx recoveredValue177 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue172)).get((int)(recoveredValue176));
            com.spire.presentation.TextBulletType recoveredValue178 = com.spire.presentation.TextBulletType.NUMBERED;
            ((com.spire.presentation.ParagraphEx)(recoveredValue177)).setBulletType((com.spire.presentation.TextBulletType)(recoveredValue178));
            com.spire.presentation.ITextFrameProperties recoveredValue179 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
            com.spire.presentation.collections.ParagraphCollection recoveredValue180 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue179)).getParagraphs();
            com.spire.presentation.ITextFrameProperties recoveredValue181 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
            com.spire.presentation.collections.ParagraphCollection recoveredValue182 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue181)).getParagraphs();
            int recoveredValue183 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue182)).getCount();
            int recoveredValue184 = (recoveredValue183 - 1);
            com.spire.presentation.ParagraphEx recoveredValue185 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue180)).get((int)(recoveredValue184));
            int recoveredValue186 = arg2[0];
            com.spire.presentation.NumberedBulletStyle recoveredValue187 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u322F__u20E0__u2595_((int)(recoveredValue186));
            ((com.spire.presentation.ParagraphEx)(recoveredValue185)).setBulletStyle((com.spire.presentation.NumberedBulletStyle)(recoveredValue187));
            com.spire.presentation.ITextFrameProperties recoveredValue188 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
            com.spire.presentation.collections.ParagraphCollection recoveredValue189 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue188)).getParagraphs();
            com.spire.presentation.ITextFrameProperties recoveredValue190 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
            com.spire.presentation.collections.ParagraphCollection recoveredValue191 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue190)).getParagraphs();
            int recoveredValue192 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue191)).getCount();
            int recoveredValue193 = (recoveredValue192 - 1);
            com.spire.presentation.ParagraphEx recoveredValue194 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue189)).get((int)(recoveredValue193));
            java.lang.String recoveredValue195 = ((com.spire.presentation.packages.sprtwo)(arg0)).spr_u25A8__u2516_();
            java.lang.String recoveredValue196 = ((java.lang.String)(recoveredValue195)).trim();
            java.lang.String recoveredValue197 = "q^x";
            java.lang.String recoveredValue198 = com.spire.presentation.packages.sprcye.spr_u2156__u201C_((java.lang.String)(recoveredValue197));
            java.lang.String recoveredValue199 = "";
            java.lang.String recoveredValue200 = ((java.lang.String)(recoveredValue196)).replaceAll((java.lang.String)(recoveredValue198), (java.lang.String)(recoveredValue199));
            int recoveredValue201 = this.spr_u25A4__u2019_((java.lang.Object)(recoveredValue200));
            short recoveredValue202 = (short)(recoveredValue201);
            ((com.spire.presentation.ParagraphEx)(recoveredValue194)).setBulletNumber((short)(recoveredValue202));
            return;
         }
         return;
      }
   }

   private void spr_u2339__u25A0_(com.spire.presentation.packages.sprfuo arg0, com.spire.presentation.IAutoShape arg1) throws java.lang.Exception {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprfuo)(arg0)).spr_u2013__u2508_();
      if (!(recoveredValue0 != null)) {
         return;
      }
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprfuo)(arg0)).spr_u2013__u2508_();
      byte[] recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprpdja recoveredValue4 = new com.spire.presentation.packages.sprpdja((byte[])(recoveredValue2));
      com.spire.presentation.packages.sprpdja recoveredValue5 = recoveredValue4;
      com.spire.presentation.Presentation recoveredValue6 = ((com.spire.presentation.IAutoShape)(arg1)).getPresentation();
      com.spire.presentation.collections.ImageCollection recoveredValue7 = ((com.spire.presentation.Presentation)(recoveredValue6)).getImages();
      com.spire.presentation.drawing.IImageData recoveredValue8 = ((com.spire.presentation.collections.ImageCollection)(recoveredValue7)).spr_u2580__u3004_((com.spire.presentation.packages.spreen)(recoveredValue5));
      com.spire.presentation.drawing.IImageData recoveredValue9 = recoveredValue8;
      com.spire.presentation.drawing.FillFormat recoveredValue10 = ((com.spire.presentation.IAutoShape)(arg1)).getFill();
      com.spire.presentation.drawing.FillFormatType recoveredValue11 = com.spire.presentation.drawing.FillFormatType.PICTURE;
      ((com.spire.presentation.drawing.FillFormat)(recoveredValue10)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue11));
      com.spire.presentation.drawing.FillFormat recoveredValue12 = ((com.spire.presentation.IAutoShape)(arg1)).getFill();
      com.spire.presentation.drawing.PictureFillFormat recoveredValue13 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue12)).getPictureFill();
      com.spire.presentation.PictureShape recoveredValue14 = ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue13)).getPicture();
      ((com.spire.presentation.PictureShape)(recoveredValue14)).setEmbedImage((com.spire.presentation.drawing.IImageData)(recoveredValue9));
      com.spire.presentation.drawing.FillFormat recoveredValue15 = ((com.spire.presentation.IAutoShape)(arg1)).getFill();
      com.spire.presentation.drawing.PictureFillFormat recoveredValue16 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue15)).getPictureFill();
      com.spire.presentation.drawing.PictureFillType recoveredValue17 = com.spire.presentation.drawing.PictureFillType.STRETCH;
      ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue16)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue17));
      java.lang.String recoveredValue18 = ((com.spire.presentation.packages.sprfuo)(arg0)).spr_u2021__u2509_();
      java.lang.String recoveredValue19 = "";
      boolean recoveredValue20 = ((java.lang.String)(recoveredValue18)).equals((java.lang.Object)(recoveredValue19));
      if ((recoveredValue20 ? 1 : 0) == 0) {
         com.spire.presentation.ITextFrameProperties recoveredValue21 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
         java.lang.String recoveredValue22 = ((com.spire.presentation.packages.sprfuo)(arg0)).spr_u2021__u2509_();
         ((com.spire.presentation.ITextFrameProperties)(recoveredValue21)).setText((java.lang.String)(recoveredValue22));
         int recoveredValue23 = ((com.spire.presentation.drawing.IImageData)(recoveredValue9)).getHeight();
         float recoveredValue24 = (float)(recoveredValue23);
         ((com.spire.presentation.IAutoShape)(arg1)).setHeight((float)(recoveredValue24));
         int recoveredValue25 = ((com.spire.presentation.drawing.IImageData)(recoveredValue9)).getWidth();
         float recoveredValue26 = (float)(recoveredValue25);
         ((com.spire.presentation.IAutoShape)(arg1)).setWidth((float)(recoveredValue26));
         float recoveredValue27 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
         int recoveredValue28 = ((com.spire.presentation.drawing.IImageData)(recoveredValue9)).getHeight();
         float recoveredValue29 = (float)(recoveredValue28);
         float recoveredValue30 = (recoveredValue27 + recoveredValue29);
         ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_ = recoveredValue30;
         return;
      } else {
         com.spire.presentation.ITextFrameProperties recoveredValue31 = ((com.spire.presentation.IAutoShape)(arg1)).getTextFrame();
         java.lang.String recoveredValue32 = " ";
         ((com.spire.presentation.ITextFrameProperties)(recoveredValue31)).setText((java.lang.String)(recoveredValue32));
         int recoveredValue33 = ((com.spire.presentation.drawing.IImageData)(recoveredValue9)).getHeight();
         float recoveredValue34 = (float)(recoveredValue33);
         ((com.spire.presentation.IAutoShape)(arg1)).setHeight((float)(recoveredValue34));
         int recoveredValue35 = ((com.spire.presentation.drawing.IImageData)(recoveredValue9)).getWidth();
         float recoveredValue36 = (float)(recoveredValue35);
         ((com.spire.presentation.IAutoShape)(arg1)).setWidth((float)(recoveredValue36));
         float recoveredValue37 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
         int recoveredValue38 = ((com.spire.presentation.drawing.IImageData)(recoveredValue9)).getHeight();
         float recoveredValue39 = (float)(recoveredValue38);
         float recoveredValue40 = (recoveredValue37 + recoveredValue39);
         ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_ = recoveredValue40;
         return;
      }
   }

   private boolean spr_u222B__u25A0_(com.spire.presentation.IAutoShape arg0, com.spire.presentation.ISlide arg1) throws java.lang.Exception {
      this.spr_u00AE__u25A0_((int)(-1), (com.spire.presentation.ISlide)(arg1));
      float recoveredValue0 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_;
      int recoveredValue1 = (recoveredValue0 > 0.0F ? 1 : recoveredValue0 == 0.0F ? 0 : -1);
      if (!(recoveredValue1 != 0)) {
         this.spr_u215E__u2595_();
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }

   private void spr_u25CF__u2595_(com.spire.presentation.packages.sprfxo arg0, com.spire.presentation.ParagraphEx arg1) {
      com.spire.presentation.collections.TextRangeCollection recoveredValue0 = ((com.spire.presentation.ParagraphEx)(arg1)).getTextRanges();
      com.spire.presentation.collections.TextRangeCollection recoveredValue1 = ((com.spire.presentation.ParagraphEx)(arg1)).getTextRanges();
      int recoveredValue2 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1)).getCount();
      int recoveredValue3 = (recoveredValue2 - 1);
      com.spire.presentation.PortionEx recoveredValue4 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue0)).get((int)(recoveredValue3));
      com.spire.presentation.ClickHyperlink recoveredValue5 = ((com.spire.presentation.PortionEx)(recoveredValue4)).getClickAction();
      java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprfxo)(arg0)).spr_u2547__u232E_();
      ((com.spire.presentation.ClickHyperlink)(recoveredValue5)).setAddress((java.lang.String)(recoveredValue6));
      java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprfxo)(arg0)).spr_u250A__u2509_();
      if (recoveredValue7 != null) {
         return;
      } else {
         com.spire.presentation.collections.TextRangeCollection recoveredValue8 = ((com.spire.presentation.ParagraphEx)(arg1)).getTextRanges();
         com.spire.presentation.collections.TextRangeCollection recoveredValue9 = ((com.spire.presentation.ParagraphEx)(arg1)).getTextRanges();
         int recoveredValue10 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue9)).getCount();
         int recoveredValue11 = (recoveredValue10 - 1);
         com.spire.presentation.PortionEx recoveredValue12 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue8)).get((int)(recoveredValue11));
         com.spire.presentation.ClickHyperlink recoveredValue13 = ((com.spire.presentation.PortionEx)(recoveredValue12)).getClickAction();
         java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprfxo)(arg0)).spr_u250A__u2509_();
         ((com.spire.presentation.ClickHyperlink)(recoveredValue13)).spr_u2502__u257F_((java.lang.String)(recoveredValue14));
         return;
      }
   }

   private com.spire.presentation.IAutoShape spr_u2511__u2595_(com.spire.presentation.ISlide arg0) throws java.lang.Exception {
      float recoveredValue0 = 0.0F;
      com.spire.presentation.ShapeCollection recoveredValue1 = ((com.spire.presentation.ISlide)(arg0)).getShapes();
      int recoveredValue2 = ((com.spire.presentation.ShapeCollection)(recoveredValue1)).getCount();
      if (recoveredValue2 <= 0) {
         com.spire.presentation.ShapeCollection recoveredValue3 = ((com.spire.presentation.ISlide)(arg0)).getShapes();
         com.spire.presentation.ShapeType recoveredValue4 = com.spire.presentation.ShapeType.RECTANGLE;
         com.spire.presentation.packages.sprgeja recoveredValue16 = new com.spire.presentation.packages.sprgeja((float)(0.0F), (float)(recoveredValue0), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getWidth())))), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getHeight())))));
         com.spire.presentation.IAutoShape recoveredValue17 = ((com.spire.presentation.ShapeCollection)(recoveredValue3)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue4), (com.spire.presentation.packages.sprgeja)(recoveredValue16));
         return (com.spire.presentation.IAutoShape)(recoveredValue17);
      } else {
         com.spire.presentation.ShapeCollection recoveredValue18 = ((com.spire.presentation.ISlide)(arg0)).getShapes();
         com.spire.presentation.ShapeCollection recoveredValue19 = ((com.spire.presentation.ISlide)(arg0)).getShapes();
         int recoveredValue20 = ((com.spire.presentation.ShapeCollection)(recoveredValue19)).getCount();
         int recoveredValue21 = (recoveredValue20 - 1);
         com.spire.presentation.IShape recoveredValue22 = ((com.spire.presentation.ShapeCollection)(recoveredValue18)).get((int)(recoveredValue21));
         com.spire.presentation.IShape recoveredValue23 = recoveredValue22;
         float recoveredValue24 = ((com.spire.presentation.IShape)(recoveredValue22)).getTop();
         float recoveredValue25 = ((com.spire.presentation.IShape)(recoveredValue23)).getHeight();
         float recoveredValue26 = (recoveredValue24 + recoveredValue25);
         float recoveredValue27 = (recoveredValue26 + 30.0F);
         float recoveredValue28 = recoveredValue27;
         double recoveredValue29 = (double)(recoveredValue27);
         com.spire.presentation.packages.sprrbca recoveredValue30 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
         com.spire.presentation.SlideSize recoveredValue31 = ((com.spire.presentation.packages.sprrbca)(recoveredValue30)).spr_u2539__u2589_();
         java.awt.geom.Dimension2D recoveredValue32 = ((com.spire.presentation.SlideSize)(recoveredValue31)).getSize();
         double recoveredValue33 = ((java.awt.geom.Dimension2D)(recoveredValue32)).getHeight();
         int recoveredValue34 = (recoveredValue29 > recoveredValue33 ? 1 : recoveredValue29 == recoveredValue33 ? 0 : -1);
         if (!(recoveredValue34 <= 0)) {
            this.spr_u215E__u2595_();
            com.spire.presentation.packages.sprrbca recoveredValue35 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
            com.spire.presentation.collections.SlideCollection recoveredValue36 = ((com.spire.presentation.packages.sprrbca)(recoveredValue35)).spr_u250A__u3181_();
            int recoveredValue37 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u203C_;
            com.spire.presentation.ISlide recoveredValue38 = ((com.spire.presentation.collections.SlideCollection)(recoveredValue36)).get((int)(recoveredValue37));
            com.spire.presentation.ISlide recoveredValue39 = recoveredValue38;
            com.spire.presentation.ShapeCollection recoveredValue40 = ((com.spire.presentation.ISlide)(recoveredValue38)).getShapes();
            com.spire.presentation.ShapeCollection recoveredValue41 = ((com.spire.presentation.ISlide)(recoveredValue39)).getShapes();
            int recoveredValue42 = ((com.spire.presentation.ShapeCollection)(recoveredValue41)).getCount();
            int recoveredValue43 = (recoveredValue42 - 1);
            com.spire.presentation.IShape recoveredValue44 = ((com.spire.presentation.ShapeCollection)(recoveredValue40)).get((int)(recoveredValue43));
            com.spire.presentation.IAutoShape recoveredValue45 = (com.spire.presentation.IAutoShape)((java.lang.Object)(recoveredValue44));
            return (com.spire.presentation.IAutoShape)(recoveredValue45);
         }
         com.spire.presentation.ShapeCollection recoveredValue46 = ((com.spire.presentation.ISlide)(arg0)).getShapes();
         com.spire.presentation.ShapeType recoveredValue47 = com.spire.presentation.ShapeType.RECTANGLE;
         com.spire.presentation.packages.sprgeja recoveredValue59 = new com.spire.presentation.packages.sprgeja((float)(0.0F), (float)(recoveredValue28), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getWidth())))), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getHeight())))));
         com.spire.presentation.IAutoShape recoveredValue60 = ((com.spire.presentation.ShapeCollection)(recoveredValue46)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue47), (com.spire.presentation.packages.sprgeja)(recoveredValue59));
         return (com.spire.presentation.IAutoShape)(recoveredValue60);
      }
   }

   private void spr_u215E__u2595_() throws java.lang.Exception {
      com.spire.presentation.packages.sprrbca recoveredValue0 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
      com.spire.presentation.collections.SlideCollection recoveredValue1 = ((com.spire.presentation.packages.sprrbca)(recoveredValue0)).spr_u250A__u3181_();
      com.spire.presentation.ISlide recoveredValue2 = ((com.spire.presentation.collections.SlideCollection)(recoveredValue1)).append();
      int recoveredValue3 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u203C_;
      int recoveredValue4 = (recoveredValue3 + 1);
      ((com.spire.presentation.packages.sprfiz)(this)).spr_u203C_ = recoveredValue4;
      com.spire.presentation.packages.sprrbca recoveredValue5 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_;
      com.spire.presentation.collections.SlideCollection recoveredValue6 = ((com.spire.presentation.packages.sprrbca)(recoveredValue5)).spr_u250A__u3181_();
      int recoveredValue7 = ((com.spire.presentation.packages.sprfiz)(this)).spr_u203C_;
      com.spire.presentation.ISlide recoveredValue8 = ((com.spire.presentation.collections.SlideCollection)(recoveredValue6)).get((int)(recoveredValue7));
      com.spire.presentation.ISlide recoveredValue9 = recoveredValue8;
      ((com.spire.presentation.packages.sprfiz)(this)).spr_u201D_ = 0.0F;
      com.spire.presentation.ShapeCollection recoveredValue10 = ((com.spire.presentation.ISlide)(recoveredValue9)).getShapes();
      com.spire.presentation.ShapeType recoveredValue11 = com.spire.presentation.ShapeType.RECTANGLE;
      com.spire.presentation.packages.sprgeja recoveredValue23 = new com.spire.presentation.packages.sprgeja((float)(0.0F), (float)(0.0F), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getWidth())))), (float)(((float)((((java.awt.geom.Dimension2D)((((com.spire.presentation.SlideSize)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.packages.sprfiz)(this)).spr_u2031_))).spr_u2539__u2589_()))).getSize()))).getHeight())))));
      com.spire.presentation.IAutoShape recoveredValue24 = ((com.spire.presentation.ShapeCollection)(recoveredValue10)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue11), (com.spire.presentation.packages.sprgeja)(recoveredValue23));
      return;
   }

   private int spr_u25A4__u2019_(java.lang.Object arg0) {
      if (!(arg0 != null)) {
         return (int)(0);
      }
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof java.lang.String);
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         java.lang.String recoveredValue1 = (java.lang.String)((java.lang.Object)(arg0));
         java.lang.String recoveredValue2 = ((java.lang.String)(recoveredValue1)).trim();
         java.lang.String recoveredValue3 = recoveredValue2;
         boolean recoveredValue4 = ((java.lang.String)(recoveredValue2)).isEmpty();
         if (!((recoveredValue4 ? 1 : 0) == 0)) {
            return (int)(0);
         }
         try {
            int recoveredValue5 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue3));
            return (int)(recoveredValue5);
         } catch (java.lang.NumberFormatException recoveredValue6) {
            try {
               double recoveredValue7 = java.lang.Double.parseDouble((java.lang.String)(recoveredValue3));
               double recoveredValue8 = recoveredValue7;
               int recoveredValue9 = (int)(recoveredValue7);
               return (int)(recoveredValue9);
            } catch (java.lang.NumberFormatException recoveredValue10) {
               java.lang.NumberFormatException recoveredValue20 = new java.lang.NumberFormatException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(("")))))).append((java.lang.Object)(arg0))))).append((java.lang.String)(("")))))).toString())));
               throw recoveredValue20;
            }
         }
      }
      boolean recoveredValue21 = ((java.lang.Object)(arg0) instanceof java.lang.Integer);
      if (!((recoveredValue21 ? 1 : 0) == 0)) {
         java.lang.Integer recoveredValue22 = (java.lang.Integer)((java.lang.Object)(arg0));
         int recoveredValue23 = ((java.lang.Integer)(recoveredValue22)).intValue();
         return (int)(recoveredValue23);
      }
      boolean recoveredValue24 = ((java.lang.Object)(arg0) instanceof java.lang.Short);
      if (!((recoveredValue24 ? 1 : 0) == 0)) {
         java.lang.Short recoveredValue25 = (java.lang.Short)((java.lang.Object)(arg0));
         int recoveredValue26 = ((java.lang.Short)(recoveredValue25)).intValue();
         return (int)(recoveredValue26);
      }
      boolean recoveredValue27 = ((java.lang.Object)(arg0) instanceof java.lang.Byte);
      if (!((recoveredValue27 ? 1 : 0) == 0)) {
         java.lang.Byte recoveredValue28 = (java.lang.Byte)((java.lang.Object)(arg0));
         int recoveredValue29 = ((java.lang.Byte)(recoveredValue28)).intValue();
         return (int)(recoveredValue29);
      }
      boolean recoveredValue30 = ((java.lang.Object)(arg0) instanceof java.lang.Double);
      if (!((recoveredValue30 ? 1 : 0) == 0)) {
         java.lang.Double recoveredValue31 = (java.lang.Double)((java.lang.Object)(arg0));
         int recoveredValue32 = ((java.lang.Double)(recoveredValue31)).intValue();
         return (int)(recoveredValue32);
      }
      boolean recoveredValue33 = ((java.lang.Object)(arg0) instanceof java.lang.Float);
      if (!((recoveredValue33 ? 1 : 0) == 0)) {
         java.lang.Float recoveredValue34 = (java.lang.Float)((java.lang.Object)(arg0));
         int recoveredValue35 = ((java.lang.Float)(recoveredValue34)).intValue();
         return (int)(recoveredValue35);
      }
      boolean recoveredValue36 = ((java.lang.Object)(arg0) instanceof java.lang.Long);
      if (!((recoveredValue36 ? 1 : 0) == 0)) {
         java.lang.Long recoveredValue37 = (java.lang.Long)((java.lang.Object)(arg0));
         long recoveredValue38 = ((java.lang.Long)(recoveredValue37)).longValue();
         long recoveredValue39 = recoveredValue38;
         int recoveredValue40 = (recoveredValue38 > 2147483647L ? 1 : recoveredValue38 == 2147483647L ? 0 : -1);
         if (!(recoveredValue40 <= 0)) {
            return (int)(2147483647);
         }
         int recoveredValue41 = (recoveredValue39 > -2147483648L ? 1 : recoveredValue39 == -2147483648L ? 0 : -1);
         if (!(recoveredValue41 >= 0)) {
            return (int)(-2147483648);
         }
         int recoveredValue42 = (int)(recoveredValue39);
         return (int)(recoveredValue42);
      }
      boolean recoveredValue43 = ((java.lang.Object)(arg0) instanceof java.lang.Boolean);
      if (!((recoveredValue43 ? 1 : 0) == 0)) {
         java.lang.Boolean recoveredValue44 = (java.lang.Boolean)((java.lang.Object)(arg0));
         boolean recoveredValue45 = ((java.lang.Boolean)(recoveredValue44)).booleanValue();
         if (!((recoveredValue45 ? 1 : 0) == 0)) {
            return (int)(1);
         }
         return (int)(0);
      }
      boolean recoveredValue46 = ((java.lang.Object)(arg0) instanceof java.lang.Character);
      if (!((recoveredValue46 ? 1 : 0) == 0)) {
         java.lang.Character recoveredValue47 = (java.lang.Character)((java.lang.Object)(arg0));
         char recoveredValue48 = ((java.lang.Character)(recoveredValue47)).charValue();
         return (int)(recoveredValue48);
      }
      try {
         java.lang.String recoveredValue49 = ((java.lang.Object)(arg0)).toString();
         int recoveredValue50 = this.spr_u25A4__u2019_((java.lang.Object)(recoveredValue49));
         return (int)(recoveredValue50);
      } catch (java.lang.Exception recoveredValue51) {
         java.lang.NumberFormatException recoveredValue63 = new java.lang.NumberFormatException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(("")))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).append((java.lang.String)(("")))))).toString())));
         throw recoveredValue63;
      }
   }
}
