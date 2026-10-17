package com.spire.presentation;

import com.spire.presentation.collections.ParagraphCollection;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.ColorType;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.packages.sprenr;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprnwba;
import com.spire.presentation.packages.sprodr;
import com.spire.presentation.packages.sprxbca;

public class TextCharacterProperties implements ISlideComponent {
   public ActiveSlide spr_u2026_;
   private static TextCharacterProperties spr_u203C_ = new TextCharacterProperties();
   public ISlideComponent spr_u201D_ = null;
   public PortionFormatEx spr_u2031_;

   public float getFontHeight() {
      float a;
      if (!Float.isNaN(a = this.spr_u2031_.getFontHeight())) {
         return this.spr_u2042__u2156_/* $VF was: spr⁂⅖ */(a);
      }

      try {
         return this.spr_u2042__u2156_/* $VF was: spr⁂⅖ */(this.spr_u25D1__u2156_/* $VF was: spr◑⅖ */().getFontHeight());
      } catch (Exception exception) {
         return Float.NaN;
      }
   }

   public TriState isBold() {
      return this.spr_u2031_.isBold();
   }

   public TriState isInheritUnderlineFill() {
      return this.spr_u2031_.spr_u2506__u2156_/* $VF was: spr┆⅖ */();
   }

   public void setFontMinSize(float f) {
      this.spr_u2031_.setFontMinSize(f);
   }

   public void setAlternativeLanguage(String s) {
      this.spr_u2031_.setAlternativeLanguage(s);
   }

   public boolean hasClickAction() {
      return this.spr_u2031_.getClick() != null;
   }

   public TriState getKumimoji() {
      return this.spr_u2031_.getKumimoji();
   }

   public void spr_u25A4__u2155_/* $VF was: spr▤⅕ */(long i) {
      this.spr_u2031_.spr_u25A4__u2155_/* $VF was: spr▤⅕ */(i);
   }

   public FillFormat getFill() {
      return this.spr_u2031_.getFill();
   }

   public float getFontMinSize() {
      return this.spr_u2031_.getFontMinSize();
   }

   public void setNoProofing(TriState tristate) {
      this.spr_u2031_.setNoProofing(tristate);
   }

   public void setMouseOverAction(ClickHyperlink clickhyperlink) {
      this.spr_u2031_.setMouseOver(clickhyperlink);
   }

   public TextCharacterProperties(TextCharacterProperties textcharacterproperties1) throws Exception {
      this();
      this.spr_u2504__u2156_/* $VF was: spr┄⅖ */(textcharacterproperties1);
   }

   public TextCapType getTextCapType() {
      return this.spr_u2031_.getTextCapType();
   }

   public float spr_u2022__u2156_/* $VF was: spr•⅖ */() {
      return this.spr_u2031_.getFontHeight();
   }

   public static TextCharacterProperties spr_u257A__u2156_/* $VF was: spr╺⅖ */(PortionFormatEx portionformatex) throws Exception {
      TextCharacterProperties textcharacterproperties = new TextCharacterProperties();
      textcharacterproperties.spr_u2031_ = portionformatex;
      return textcharacterproperties;
   }

   public void setSmartTagClean(boolean i) {
      this.spr_u2031_.setSmartTagClean((boolean)i);
   }

   public void setComplexScriptFont(TextFont textfont) {
      this.spr_u2031_.setComplexScriptFont(textfont);
   }

   public TextFont getEastAsianFont() {
      return this.spr_u2031_.getEastAsianFont();
   }

   public TriState getNoProofing() {
      return this.spr_u2031_.getNoProofing();
   }

   public PortionFormatEx getFormat() {
      return this.spr_u2031_;
   }

   public ColorFormat getHighlightColor() {
      return this.spr_u2031_.getHighlightColor();
   }

   public void setTextUnderlineType(TextUnderlineType textunderlinetype) {
      this.spr_u2031_.setTextUnderlineType(textunderlinetype);
      PortionEx a;
      ParagraphEx ax;
      ParagraphCollection axx;
      if (this.spr_u2031_.spr_u222F__u2026_/* $VF was: spr∯… */() instanceof PortionEx
         && (a = (PortionEx)this.spr_u2031_.spr_u222F__u2026_/* $VF was: spr∯… */()) != null
         && (ax = a.getParagraph()) != null
         && (axx = ax.spr_u2594__u2156_/* $VF was: spr▔⅖ */()) != null
         && axx.spr_u201C_ != null) {
         axx.spr_u201C_.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public void setDefaultLatinFont(TextFont textfont) {
      this.spr_u2031_.spr_u233C__u2156_/* $VF was: spr⌼⅖ */(textfont);
   }

   public ClickHyperlink getMouseOverAction() {
      if (this.spr_u2031_.getMouseOver() == null) {
         this.spr_u2031_.setMouseOver(new ClickHyperlink());
      }

      return this.spr_u2031_.getMouseOver();
   }

   public void isBold(TriState tristate) {
      this.spr_u2031_.isBold(tristate);
   }

   public void setFontHeight(float f) {
      this.spr_u2031_.setFontHeight(f);
   }

   public TextFont getDefaultLatinFont() {
      return this.spr_u2031_.spr_u2546__u2156_/* $VF was: spr╆⅖ */();
   }

   public float getLineSpacing() {
      return this.spr_u2031_.getLineSpacing();
   }

   public String getLanguage() {
      return this.spr_u2031_.getLanguage();
   }

   public TextStrikethroughType getTextStrikethroughType() {
      return this.spr_u2031_.getTextStrikethroughType();
   }

   public TextFont getLatinFont() {
      return this.spr_u2031_.getLatinFont();
   }

   public String getAlternativeLanguage() {
      return this.spr_u2031_.getAlternativeLanguage();
   }

   public TextLineFormat getTextLineFormat() {
      return this.spr_u2031_.getTextLineFormat();
   }

   public TextFont getComplexScriptFont() {
      return this.spr_u2031_.getComplexScriptFont();
   }

   public void setLatinFont(TextFont textfont) {
      this.spr_u2031_.setLatinFont(textfont);
   }

   public void isItalic(TriState tristate) {
      this.spr_u2031_.isItalic(tristate);
   }

   public void setBookmarkId(String s) {
      this.spr_u2031_.setBookmarkId(s);
   }

   public TriState isItalic() {
      return this.spr_u2031_.isItalic();
   }

   public TextFont getSymbolFont() {
      return this.spr_u2031_.getSymbolFont();
   }

   public void isInheritUnderlineFill(TriState tristate) {
      this.spr_u2031_.spr_u2121__u2156_/* $VF was: spr℡⅖ */(tristate);
   }

   public void setEastAsianFont(TextFont textfont) {
      this.spr_u2031_.setEastAsianFont(textfont);
   }

   public void setSymbolFont(TextFont textfont) {
      this.spr_u2031_.setSymbolFont(textfont);
   }

   public TextCharacterProperties() {
      this(new PortionFormatEx());
   }

   @Override
   public Presentation getPresentation() throws Exception {
      return this.spr_u201D_ != null ? this.spr_u201D_.getPresentation() : null;
   }

   public void setLineSpacing(float f) {
      this.spr_u2031_.setLineSpacing(f);
   }

   public com.spire.presentation.PortionEx spr_u25D1__u2156_() throws java.lang.Exception {
      com.spire.presentation.PortionEx recoveredValue0 = (com.spire.presentation.PortionEx)((java.lang.Object)(this));
      com.spire.presentation.ParagraphEx recoveredValue1 = ((com.spire.presentation.PortionEx)(recoveredValue0)).getParagraph();
      com.spire.presentation.ParagraphEx recoveredValue2 = recoveredValue1;
      com.spire.presentation.ISlideComponent recoveredValue3 = ((com.spire.presentation.ParagraphPropertiesEx)(recoveredValue1)).spr_u2031_;
      com.spire.presentation.collections.ParagraphCollection recoveredValue4 = (com.spire.presentation.collections.ParagraphCollection)((java.lang.Object)(recoveredValue3));
      com.spire.presentation.packages.sprxbca recoveredValue5 = ((com.spire.presentation.collections.ParagraphList)(recoveredValue4)).spr_u201C_;
      com.spire.presentation.packages.sprxbca recoveredValue6 = recoveredValue5;
      java.lang.Object recoveredValue7 = null;
      java.lang.Object recoveredValue8 = null;
      java.lang.Object recoveredValue9 = null;
      int recoveredValue10 = 0;
      com.spire.presentation.ISlideComponent recoveredValue11 = ((com.spire.presentation.packages.sprxbca)(recoveredValue6)).spr_u06E9_;
      boolean recoveredValue12 = ((java.lang.Object)(recoveredValue11) instanceof com.spire.presentation.IAutoShape);
      com.spire.presentation.packages.sprenr recoveredValue48;
      com.spire.presentation.ShapeStyleEx recoveredValue49;
      com.spire.presentation.ActiveSlide recoveredValue50;
      int recoveredValue51;
      joinrecoveredValue13: {
if ((recoveredValue12 ? 1 : 0) == 0) {
         com.spire.presentation.ISlideComponent recoveredValue14 = ((com.spire.presentation.packages.sprxbca)(recoveredValue6)).spr_u06E9_;
         boolean recoveredValue15 = ((java.lang.Object)(recoveredValue14) instanceof com.spire.presentation.Cell);
         com.spire.presentation.ActiveSlide recoveredValue27;
         int recoveredValue28;
         joinrecoveredValue16: {
   if ((recoveredValue15 ? 1 : 0) == 0) {
            recoveredValue27 = (com.spire.presentation.ActiveSlide)((com.spire.presentation.ActiveSlide)(recoveredValue9));
   recoveredValue28 = (int)(recoveredValue10);
            break joinrecoveredValue16;
         } else {
            com.spire.presentation.ISlideComponent recoveredValue18 = ((com.spire.presentation.packages.sprxbca)(recoveredValue6)).spr_u06E9_;
            com.spire.presentation.Cell recoveredValue19 = (com.spire.presentation.Cell)((java.lang.Object)(recoveredValue18));
            com.spire.presentation.packages.sprdgca recoveredValue20 = ((com.spire.presentation.Cell)(recoveredValue19)).spr_u3004__u2557_();
            com.spire.presentation.ActiveSlide recoveredValue21 = ((com.spire.presentation.packages.sprdgca)(recoveredValue20)).getSlide();
            com.spire.presentation.ActiveSlide recoveredValue22 = recoveredValue21;
            com.spire.presentation.packages.sprnwba recoveredValue23 = (com.spire.presentation.packages.sprnwba)((java.lang.Object)(recoveredValue21));
            int recoveredValue24 = ((com.spire.presentation.packages.sprnwba)(recoveredValue23)).getSlideNumber();
            int recoveredValue25 = recoveredValue24;
            recoveredValue27 = (com.spire.presentation.ActiveSlide)(recoveredValue22);
   recoveredValue28 = (int)(recoveredValue25);
            break joinrecoveredValue16;
         }
         }
         recoveredValue48 = (com.spire.presentation.packages.sprenr)((com.spire.presentation.packages.sprenr)(recoveredValue7));
recoveredValue49 = (com.spire.presentation.ShapeStyleEx)((com.spire.presentation.ShapeStyleEx)(recoveredValue8));
recoveredValue50 = (com.spire.presentation.ActiveSlide)(recoveredValue27);
recoveredValue51 = (int)(recoveredValue28);
         break joinrecoveredValue13;
      } else {
         com.spire.presentation.ISlideComponent recoveredValue30 = ((com.spire.presentation.packages.sprxbca)(recoveredValue6)).spr_u06E9_;
         com.spire.presentation.packages.sprenr recoveredValue31 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue30));
         com.spire.presentation.packages.sprenr recoveredValue32 = recoveredValue31;
         com.spire.presentation.ActiveSlide recoveredValue33 = ((com.spire.presentation.Shape)(recoveredValue31)).spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue34 = recoveredValue33;
         com.spire.presentation.ActiveSlide recoveredValue35 = ((com.spire.presentation.Shape)(recoveredValue31)).spr_u203B_;
         boolean recoveredValue36 = ((java.lang.Object)(recoveredValue35) instanceof com.spire.presentation.packages.sprnwba);
         int recoveredValue44;
         joinrecoveredValue37: {
   if ((recoveredValue36 ? 1 : 0) == 0) {
            recoveredValue44 = (int)(recoveredValue10);
            break joinrecoveredValue37;
         } else {
            com.spire.presentation.ActiveSlide recoveredValue39 = ((com.spire.presentation.Shape)(recoveredValue32)).spr_u203B_;
            com.spire.presentation.packages.sprnwba recoveredValue40 = (com.spire.presentation.packages.sprnwba)((java.lang.Object)(recoveredValue39));
            int recoveredValue41 = ((com.spire.presentation.packages.sprnwba)(recoveredValue40)).getSlideNumber();
            int recoveredValue42 = recoveredValue41;
            recoveredValue44 = (int)(recoveredValue42);
            break joinrecoveredValue37;
         }
         }
         com.spire.presentation.ShapeStyleEx recoveredValue45 = ((com.spire.presentation.ShapeNode)(recoveredValue32)).spr_u203C_;
         com.spire.presentation.ShapeStyleEx recoveredValue46 = recoveredValue45;
         recoveredValue48 = (com.spire.presentation.packages.sprenr)(recoveredValue32);
recoveredValue49 = (com.spire.presentation.ShapeStyleEx)(recoveredValue46);
recoveredValue50 = (com.spire.presentation.ActiveSlide)(recoveredValue34);
recoveredValue51 = (int)(recoveredValue44);
         break joinrecoveredValue13;
      }
      }
      com.spire.presentation.TextParagraphProperties[] recoveredValue52 = ((com.spire.presentation.packages.sprxbca)(recoveredValue6)).getTextStyleCache();
      com.spire.presentation.TextParagraphProperties[] recoveredValue53 = recoveredValue52;
      java.lang.Object recoveredValue54 = null;
      com.spire.presentation.packages.sprodr recoveredValue61;
      joinrecoveredValue55: {
if (recoveredValue49 == null) {
         recoveredValue61 = (com.spire.presentation.packages.sprodr)((com.spire.presentation.packages.sprodr)(recoveredValue54));
         break joinrecoveredValue55;
      } else {
         com.spire.presentation.drawing.ColorFormat recoveredValue57 = ((com.spire.presentation.ShapeStyleEx)(recoveredValue49)).getFontColor();
         com.spire.presentation.packages.sprodr recoveredValue58 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue57)).spr_u2554__u2547_();
         com.spire.presentation.packages.sprodr recoveredValue59 = recoveredValue58;
         recoveredValue61 = (com.spire.presentation.packages.sprodr)(recoveredValue59);
         break joinrecoveredValue55;
      }
      }
      com.spire.presentation.packages.sprodr recoveredValue68;
      joinrecoveredValue62: {
if (recoveredValue61 != null) {
         recoveredValue68 = (com.spire.presentation.packages.sprodr)(recoveredValue61);
         break joinrecoveredValue62;
      } else {
         com.spire.presentation.packages.sprodr recoveredValue65 = new com.spire.presentation.packages.sprodr((float)(0.0F), (float)(0.0F), (float)(0.0F));
         com.spire.presentation.packages.sprodr recoveredValue66 = recoveredValue65;
         recoveredValue68 = (com.spire.presentation.packages.sprodr)(recoveredValue66);
         break joinrecoveredValue62;
      }
      }
      int recoveredValue69 = 0;
      int recoveredValue70 = (int)(recoveredValue69);
      int recoveredValue71 = (int)(0);
      looprecoveredValue72: while (true) {
         int recoveredValue73 = recoveredValue53.length;
         if (recoveredValue71 >= recoveredValue73) {
            int recoveredValue74 = 0;
            int recoveredValue75 = (int)(recoveredValue74);
            int recoveredValue76 = (int)(0);
            looprecoveredValue77: while (true) {
               int recoveredValue78 = recoveredValue53.length;
               if (recoveredValue76 >= recoveredValue78) {
                  short recoveredValue79 = ((com.spire.presentation.ParagraphEx)(recoveredValue2)).getDepth();
                  com.spire.presentation.TextParagraphProperties recoveredValue80 = recoveredValue53[recoveredValue79];
                  com.spire.presentation.packages.sprrbca recoveredValue81 = ((com.spire.presentation.ActiveSlide)(recoveredValue50)).spr_u222F__u2026_();
                  com.spire.presentation.ParagraphEx recoveredValue82 = ((com.spire.presentation.ParagraphEx)(recoveredValue2)).spr_u25A5__u2155_((com.spire.presentation.TextParagraphProperties)(recoveredValue80), (com.spire.presentation.packages.sprrbca)(recoveredValue81), (int)(recoveredValue51));
                  com.spire.presentation.ParagraphEx recoveredValue83 = recoveredValue82;
                  com.spire.presentation.PortionEx recoveredValue84 = (com.spire.presentation.PortionEx)((java.lang.Object)(this));
                  com.spire.presentation.TextParagraphProperties recoveredValue85 = ((com.spire.presentation.ParagraphPropertiesEx)(recoveredValue83)).spr_u201D_;
                  com.spire.presentation.PortionFormatEx recoveredValue86 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue85)).spr_u00B6_;
                  com.spire.presentation.packages.sprrbca recoveredValue87 = ((com.spire.presentation.ActiveSlide)(recoveredValue50)).spr_u222F__u2026_();
                  com.spire.presentation.PortionEx recoveredValue88 = ((com.spire.presentation.PortionEx)(recoveredValue84)).spr_u2580__u2156_((com.spire.presentation.PortionFormatEx)(recoveredValue86), (com.spire.presentation.packages.sprrbca)(recoveredValue87), (int)(recoveredValue51));
                  com.spire.presentation.PortionEx recoveredValue89 = recoveredValue88;
                  com.spire.presentation.drawing.FillFormat recoveredValue90 = ((com.spire.presentation.PortionEx)(recoveredValue88)).getFill();
                  com.spire.presentation.drawing.FillFormatType recoveredValue91 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue90)).getFillType();
                  com.spire.presentation.drawing.FillFormatType recoveredValue92 = com.spire.presentation.drawing.FillFormatType.SOLID;
                  joinrecoveredValue93: {
            if (((java.lang.Object)(recoveredValue91)) != ((java.lang.Object)(recoveredValue92))) {
                     
                     break joinrecoveredValue93;
                  } else {
                     com.spire.presentation.drawing.FillFormat recoveredValue95 = ((com.spire.presentation.PortionEx)(recoveredValue89)).getFill();
                     com.spire.presentation.drawing.ColorFormat recoveredValue96 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue95)).getSolidColor();
                     com.spire.presentation.drawing.ColorType recoveredValue97 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue96)).getColorType();
                     com.spire.presentation.drawing.ColorType recoveredValue98 = com.spire.presentation.drawing.ColorType.SCHEME;
                     if (((java.lang.Object)(recoveredValue97)) != ((java.lang.Object)(recoveredValue98))) {
                        
                        break joinrecoveredValue93;
                     } else {
                        if (recoveredValue50 == null) {
                           
                           break joinrecoveredValue93;
                        } else {
                           com.spire.presentation.drawing.FillFormat recoveredValue101 = ((com.spire.presentation.PortionEx)(recoveredValue89)).getFill();
                           com.spire.presentation.drawing.ColorFormat recoveredValue102 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue101)).getSolidColor();
                           com.spire.presentation.packages.sprodr recoveredValue104 = new com.spire.presentation.packages.sprodr((com.spire.presentation.packages.sprodr)(recoveredValue68));
                           com.spire.presentation.packages.sprodr recoveredValue105 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue102)).spr_u2528__u2557_((com.spire.presentation.ActiveSlide)(recoveredValue50), (com.spire.presentation.packages.sprodr)(recoveredValue104));
                           com.spire.presentation.packages.sprodr recoveredValue106 = recoveredValue105;
                           com.spire.presentation.drawing.FillFormat recoveredValue107 = ((com.spire.presentation.PortionEx)(recoveredValue89)).getFill();
                           com.spire.presentation.drawing.ColorFormat recoveredValue108 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue107)).getSolidColor();
                           com.spire.presentation.drawing.ColorType recoveredValue109 = com.spire.presentation.drawing.ColorType.RGB;
                           ((com.spire.presentation.drawing.ColorFormat)(recoveredValue108)).setColorType((com.spire.presentation.drawing.ColorType)(recoveredValue109));
                           com.spire.presentation.drawing.FillFormat recoveredValue110 = ((com.spire.presentation.PortionEx)(recoveredValue89)).getFill();
                           com.spire.presentation.drawing.ColorFormat recoveredValue111 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue110)).getSolidColor();
                           com.spire.presentation.packages.sprmqja recoveredValue112 = ((com.spire.presentation.packages.sprodr)(recoveredValue106)).spr_u224C__u00B6_();
                           ((com.spire.presentation.drawing.ColorFormat)(recoveredValue111)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue112));
                           
                           break joinrecoveredValue93;
                        }
                     }
                  }
                  }
                  com.spire.presentation.drawing.FillFormat recoveredValue114 = ((com.spire.presentation.PortionEx)(recoveredValue89)).getFill();
                  com.spire.presentation.drawing.FillFormatType recoveredValue115 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue114)).getFillType();
                  com.spire.presentation.drawing.FillFormatType recoveredValue116 = com.spire.presentation.drawing.FillFormatType.GRADIENT;
                  joinrecoveredValue117: {
            if (((java.lang.Object)(recoveredValue115)) != ((java.lang.Object)(recoveredValue116))) {
                     
                     break joinrecoveredValue117;
                  } else {
                     if (recoveredValue50 == null) {
                        
                        break joinrecoveredValue117;
                     } else {
                        if (recoveredValue2 == null) {
                           
                           break joinrecoveredValue117;
                        } else {
                           ((com.spire.presentation.PortionEx)(recoveredValue89)).spr_u201D_ = recoveredValue2;
                           
                           break joinrecoveredValue117;
                        }
                     }
                  }
                  }
                  return (com.spire.presentation.PortionEx)(recoveredValue89);
               } else {
                  int recoveredValue122 = recoveredValue75 + (1);
                  com.spire.presentation.TextParagraphProperties recoveredValue123 = recoveredValue53[recoveredValue75];
                  this.spr_u25D1__u2155_((com.spire.presentation.TextParagraphProperties)(recoveredValue123));
                  int recoveredValue124 = (int)(recoveredValue122);
                  int recoveredValue125 = (int)(recoveredValue122);
                  recoveredValue75 = recoveredValue124;
                  recoveredValue76 = recoveredValue125;
                  continue looprecoveredValue77;
               }
            }
         } else {
            com.spire.presentation.TextParagraphProperties recoveredValue126 = recoveredValue53[recoveredValue70];
            com.spire.presentation.PortionFormatEx recoveredValue127 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue126)).getDefaultTextRangeProperties();
            com.spire.presentation.drawing.FillFormat recoveredValue128 = ((com.spire.presentation.PortionFormatEx)(recoveredValue127)).getFill();
            com.spire.presentation.drawing.FillFormatType recoveredValue129 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue128)).spr_u00B6_;
            com.spire.presentation.drawing.FillFormatType recoveredValue130 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
            joinrecoveredValue131: {
      if (((java.lang.Object)(recoveredValue129)) != ((java.lang.Object)(recoveredValue130))) {
               
               break joinrecoveredValue131;
            } else {
               com.spire.presentation.TextParagraphProperties recoveredValue133 = recoveredValue53[recoveredValue70];
               com.spire.presentation.PortionFormatEx recoveredValue134 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue133)).getDefaultTextRangeProperties();
               com.spire.presentation.drawing.FillFormat recoveredValue135 = ((com.spire.presentation.PortionFormatEx)(recoveredValue134)).getFill();
               com.spire.presentation.drawing.FillFormatType recoveredValue136 = com.spire.presentation.drawing.FillFormatType.SOLID;
               ((com.spire.presentation.drawing.FillFormat)(recoveredValue135)).spr_u00B6_ = recoveredValue136;
               com.spire.presentation.TextParagraphProperties recoveredValue137 = recoveredValue53[recoveredValue70];
               com.spire.presentation.PortionFormatEx recoveredValue138 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue137)).getDefaultTextRangeProperties();
               com.spire.presentation.drawing.FillFormat recoveredValue139 = ((com.spire.presentation.PortionFormatEx)(recoveredValue138)).getFill();
               com.spire.presentation.drawing.ColorFormat recoveredValue140 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue139)).getSolidColor();
               com.spire.presentation.packages.sprmqja recoveredValue141 = ((com.spire.presentation.packages.sprodr)(recoveredValue68)).spr_u224C__u00B6_();
               ((com.spire.presentation.drawing.ColorFormat)(recoveredValue140)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue141));
               
               break joinrecoveredValue131;
            }
            }
            int recoveredValue143 = recoveredValue70 + (1);
            int recoveredValue144 = (int)(recoveredValue143);
            int recoveredValue145 = (int)(recoveredValue143);
            recoveredValue70 = recoveredValue144;
            recoveredValue71 = recoveredValue145;
            continue looprecoveredValue72;
         }
      }
   }

   public void setLanguage(String s) {
      this.spr_u2031_.setLanguage(s);
   }

   public void setScriptDistance(float f) {
      this.spr_u2031_.setScriptDistance(f);
   }

   public long spr_u233B__u2156_/* $VF was: spr⌻⅖ */() {
      return this.spr_u2031_.spr_u233B__u2156_/* $VF was: spr⌻⅖ */();
   }

   public void setTextCapType(TextCapType textcaptype) {
      this.spr_u2031_.setTextCapType(textcaptype);
   }

   public TextLineFormat getUnderlineFormat() {
      return this.spr_u2031_.spr_u2042_;
   }

   public void spr_u2501__u2156_/* $VF was: spr━⅖ */(TriState tristate) {
      this.spr_u2031_.spr_u2501__u2156_/* $VF was: spr━⅖ */(tristate);
   }

   public void setTextStrikethroughType(TextStrikethroughType textstrikethroughtype) {
      this.spr_u2031_.setTextStrikethroughType(textstrikethroughtype);
   }

   public FillFormat getDisplayFill() throws Exception {
      PortionEx portionex = new PortionEx();
      if (this.spr_u2031_.getFill().getFillType() != FillFormatType.UN_DEFINED) {
         portionex.getFill().spr_u2589__u2539_/* $VF was: spr▉┹ */(this.spr_u2031_.getFill());
      }

      try {
         Cell a;
         sprodr sprodr;
         if (this instanceof PortionEx
            && ((PortionEx)this).spr_u201D_ != null
            && ((PortionEx)this).spr_u201D_.spr_u2594__u2156_/* $VF was: spr▔⅖ */().spr_u201C_ != null
            && ((PortionEx)this).spr_u201D_.spr_u2594__u2156_/* $VF was: spr▔⅖ */().spr_u201C_.spr_u06E9_ instanceof Cell
            && (
                  sprodr = (a = (Cell)((PortionEx)this).spr_u201D_.spr_u2594__u2156_/* $VF was: spr▔⅖ */().spr_u201C_.spr_u06E9_)
                     .spr_u2551__u2157_/* $VF was: spr║⅗ */()
                     .spr_u2528__u2557_/* $VF was: spr┨╗ */(a.getSlide(), new sprodr(sprmqja.spr_u252C__u25A1_/* $VF was: spr┬□ */()))
               )
               != null) {
            portionex.getFill().setFillType(FillFormatType.SOLID);
            portionex.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprodr.spr_u224C__u00B6_/* $VF was: spr≌¶ */());
            return portionex.getFill();
         } else {
            return this.spr_u25D1__u2156_/* $VF was: spr◑⅖ */().getFill();
         }
      } catch (Exception exception) {
         FillFormat fillformat = portionex.getFill();
         fillformat.spr_u2589__u2539_/* $VF was: spr▉┹ */(this.spr_u2031_.getFill());
         ColorFormat a = fillformat.getSolidColor();
         if (fillformat.getFillType() == FillFormatType.SOLID && a.getColorType() == ColorType.SCHEME && this.spr_u2026_ != null) {
            sprodr ax = a.spr_u2528__u2557_/* $VF was: spr┨╗ */(this.spr_u2026_, new sprodr(sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */()));
            a.setColorType(ColorType.RGB);
            a.spr_u25A9__u00A7_/* $VF was: spr▩§ */(ax.spr_u224C__u00B6_/* $VF was: spr≌¶ */());
         }

         return portionex.getFill();
      }
   }

   public float getScriptDistance() {
      return this.spr_u2031_.getScriptDistance();
   }

   public boolean getSmartTagClean() {
      return this.spr_u2031_.getSmartTagClean();
   }

   public FillFormat getUnderlineFillFormat() {
      return this.spr_u2031_.getUnderlineFill();
   }

   public void spr_u232C__u322E__u20DE_/* $VF was: spr⌬㈮⃞ */() {
   }

   public ClickHyperlink getClickAction() {
      if (this.spr_u2031_.getClick() == null) {
         this.spr_u2031_.setClick(new ClickHyperlink());
      }

      return this.spr_u2031_.getClick();
   }

   public TextUnderlineType getTextUnderlineType() {
      return this.spr_u2031_.getTextUnderlineType();
   }

   public EffectDag getEffectDag() {
      return this.spr_u2031_.getEffectDag();
   }

   public String getBookmarkId() {
      return this.spr_u2031_.getBookmarkId();
   }

   @Override
   public ActiveSlide getSlide() throws Exception {
      return this.spr_u201D_ != null ? this.spr_u201D_.getSlide() : null;
   }

   public boolean spr_u215C__u2156_/* $VF was: spr⅜⅖ */(TextCharacterProperties textcharacterproperties1) {
      return this.spr_u2031_.spr_u25A2__u2155_/* $VF was: spr▢⅕ */(textcharacterproperties1.spr_u2031_);
   }

   public TriState spr_u2154__u2156_/* $VF was: spr⅔⅖ */() {
      return this.spr_u2031_.spr_u2154__u2156_/* $VF was: spr⅔⅖ */();
   }

   public void setNormalizeHeights(TriState tristate) {
      this.spr_u2031_.setNormaliseHeight(tristate);
   }

   public void setKumimoji(TriState tristate) {
      this.spr_u2031_.setKumimoji(tristate);
   }

   public TriState getNormalizeHeights() {
      return this.spr_u2031_.getNormaliseHeight();
   }

   public TextCharacterProperties(PortionFormatEx portionformatex) {
      this.spr_u2026_ = null;
      this.spr_u2031_ = portionformatex;
      this.spr_u2031_.spr_u2554__u253A_/* $VF was: spr╔┺ */(this);
   }

   public void spr_u2504__u2156_/* $VF was: spr┄⅖ */(TextCharacterProperties textcharacterproperties1) {
      this.spr_u2031_.spr_u2242__u2156_/* $VF was: spr≂⅖ */(textcharacterproperties1.spr_u2031_);
   }

   public void setClickAction(ClickHyperlink clickhyperlink) {
      this.spr_u2031_.setClick(clickhyperlink);
   }

   private float spr_u2042__u2156_(float arg0) {
      boolean recoveredValue0 = (this instanceof com.spire.presentation.PortionEx);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         return (float)(arg0);
      } else {
         com.spire.presentation.PortionEx recoveredValue1 = (com.spire.presentation.PortionEx)(this);
         com.spire.presentation.ParagraphEx recoveredValue2 = ((com.spire.presentation.PortionEx)(recoveredValue1)).getParagraph();
         com.spire.presentation.ParagraphEx recoveredValue3 = recoveredValue2;
         boolean recoveredValue4 = (this instanceof com.spire.presentation.PortionEx);
         if ((recoveredValue4 ? 1 : 0) == 0) {
            return (float)(arg0);
         } else {
            if (recoveredValue3 == null) {
               return (float)(arg0);
            } else {
               com.spire.presentation.ISlideComponent recoveredValue5 = ((com.spire.presentation.ParagraphPropertiesEx)(recoveredValue3)).spr_u2031_;
               com.spire.presentation.collections.ParagraphCollection recoveredValue6 = (com.spire.presentation.collections.ParagraphCollection)(recoveredValue5);
               if (recoveredValue6 == null) {
                  return (float)(arg0);
               } else {
                  com.spire.presentation.ISlideComponent recoveredValue7 = ((com.spire.presentation.ParagraphPropertiesEx)(recoveredValue3)).spr_u2031_;
                  com.spire.presentation.collections.ParagraphCollection recoveredValue8 = (com.spire.presentation.collections.ParagraphCollection)(recoveredValue7);
                  com.spire.presentation.packages.sprxbca recoveredValue9 = ((com.spire.presentation.collections.ParagraphList)(recoveredValue8)).spr_u201C_;
                  if (recoveredValue9 == null) {
                     return (float)(arg0);
                  } else {
                     com.spire.presentation.ISlideComponent recoveredValue10 = ((com.spire.presentation.ParagraphPropertiesEx)(recoveredValue3)).spr_u2031_;
                     com.spire.presentation.collections.ParagraphCollection recoveredValue11 = (com.spire.presentation.collections.ParagraphCollection)(recoveredValue10);
                     com.spire.presentation.packages.sprxbca recoveredValue12 = ((com.spire.presentation.collections.ParagraphList)(recoveredValue11)).spr_u201C_;
                     float recoveredValue13 = ((com.spire.presentation.packages.sprxbca)(recoveredValue12)).spr_u21A0_;
                     float recoveredValue14 = recoveredValue13;
                     float recoveredValue15 = (arg0 * recoveredValue14);
                     float recoveredValue16 = recoveredValue15;
                     int recoveredValue17 = (recoveredValue14 > 1.0F ? 1 : recoveredValue14 == 1.0F ? 0 : -1);
                     if (recoveredValue17 == 0) {
                        return (float)(recoveredValue16);
                     } else {
                        int recoveredValue18 = java.lang.Math.round((float)(recoveredValue16));
                        float recoveredValue19 = (float)(recoveredValue18);
                        return (float)(recoveredValue19);
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u25D1__u2155_(com.spire.presentation.TextParagraphProperties arg0) {
      float recoveredValue0 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u232D_;
      boolean recoveredValue1 = java.lang.Float.isNaN((float)(recoveredValue0));
      if ((recoveredValue1 ? 1 : 0) == 0) {
         double recoveredValue2 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2018_;
         boolean recoveredValue3 = java.lang.Double.isNaN((double)(recoveredValue2));
         if ((recoveredValue3 ? 1 : 0) == 0) {
            double recoveredValue4 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_uFE3C_;
            boolean recoveredValue5 = java.lang.Double.isNaN((double)(recoveredValue4));
            if ((recoveredValue5 ? 1 : 0) == 0) {
               double recoveredValue6 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_;
               boolean recoveredValue7 = java.lang.Double.isNaN((double)(recoveredValue6));
               if ((recoveredValue7 ? 1 : 0) == 0) {
                  com.spire.presentation.PortionFormatEx recoveredValue8 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue9 = recoveredValue8;
                  float recoveredValue10 = ((com.spire.presentation.PortionFormatEx)(recoveredValue8)).getScriptDistance();
                  boolean recoveredValue11 = java.lang.Float.isNaN((float)(recoveredValue10));
                  if ((recoveredValue11 ? 1 : 0) == 0) {
                     float recoveredValue12 = ((com.spire.presentation.PortionFormatEx)(recoveredValue9)).getFontHeight();
                     boolean recoveredValue13 = java.lang.Float.isNaN((float)(recoveredValue12));
                     if ((recoveredValue13 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue14 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue15 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue14)) != ((java.lang.Object)(recoveredValue15))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue16 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue16));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue9)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue17 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue18 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue17)) != ((java.lang.Object)(recoveredValue18))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue19 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue19));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue9)).setScriptDistance((float)(0.0F));
                     float recoveredValue20 = ((com.spire.presentation.PortionFormatEx)(recoveredValue9)).getFontHeight();
                     boolean recoveredValue21 = java.lang.Float.isNaN((float)(recoveredValue20));
                     if ((recoveredValue21 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue22 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue23 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue22)) != ((java.lang.Object)(recoveredValue23))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue24 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue24));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue9)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue25 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue26 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue25)) != ((java.lang.Object)(recoveredValue26))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue27 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue27));
                           return;
                        }
                     }
                  }
               } else {
                  ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_ = 0.0D;
                  com.spire.presentation.PortionFormatEx recoveredValue28 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue29 = recoveredValue28;
                  float recoveredValue30 = ((com.spire.presentation.PortionFormatEx)(recoveredValue28)).getScriptDistance();
                  boolean recoveredValue31 = java.lang.Float.isNaN((float)(recoveredValue30));
                  if ((recoveredValue31 ? 1 : 0) == 0) {
                     float recoveredValue32 = ((com.spire.presentation.PortionFormatEx)(recoveredValue29)).getFontHeight();
                     boolean recoveredValue33 = java.lang.Float.isNaN((float)(recoveredValue32));
                     if ((recoveredValue33 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue34 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue35 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue34)) != ((java.lang.Object)(recoveredValue35))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue36 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue36));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue29)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue37 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue38 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue37)) != ((java.lang.Object)(recoveredValue38))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue39 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue39));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue29)).setScriptDistance((float)(0.0F));
                     float recoveredValue40 = ((com.spire.presentation.PortionFormatEx)(recoveredValue29)).getFontHeight();
                     boolean recoveredValue41 = java.lang.Float.isNaN((float)(recoveredValue40));
                     if ((recoveredValue41 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue42 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue43 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue42)) != ((java.lang.Object)(recoveredValue43))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue44 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue44));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue29)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue45 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue46 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue45)) != ((java.lang.Object)(recoveredValue46))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue47 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue47));
                           return;
                        }
                     }
                  }
               }
            } else {
               ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_uFE3C_ = 0.0D;
               double recoveredValue48 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_;
               boolean recoveredValue49 = java.lang.Double.isNaN((double)(recoveredValue48));
               if ((recoveredValue49 ? 1 : 0) == 0) {
                  com.spire.presentation.PortionFormatEx recoveredValue50 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue51 = recoveredValue50;
                  float recoveredValue52 = ((com.spire.presentation.PortionFormatEx)(recoveredValue50)).getScriptDistance();
                  boolean recoveredValue53 = java.lang.Float.isNaN((float)(recoveredValue52));
                  if ((recoveredValue53 ? 1 : 0) == 0) {
                     float recoveredValue54 = ((com.spire.presentation.PortionFormatEx)(recoveredValue51)).getFontHeight();
                     boolean recoveredValue55 = java.lang.Float.isNaN((float)(recoveredValue54));
                     if ((recoveredValue55 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue56 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue57 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue56)) != ((java.lang.Object)(recoveredValue57))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue58 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue58));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue51)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue59 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue60 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue59)) != ((java.lang.Object)(recoveredValue60))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue61 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue61));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue51)).setScriptDistance((float)(0.0F));
                     float recoveredValue62 = ((com.spire.presentation.PortionFormatEx)(recoveredValue51)).getFontHeight();
                     boolean recoveredValue63 = java.lang.Float.isNaN((float)(recoveredValue62));
                     if ((recoveredValue63 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue64 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue65 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue64)) != ((java.lang.Object)(recoveredValue65))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue66 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue66));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue51)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue67 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue68 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue67)) != ((java.lang.Object)(recoveredValue68))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue69 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue69));
                           return;
                        }
                     }
                  }
               } else {
                  ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_ = 0.0D;
                  com.spire.presentation.PortionFormatEx recoveredValue70 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue71 = recoveredValue70;
                  float recoveredValue72 = ((com.spire.presentation.PortionFormatEx)(recoveredValue70)).getScriptDistance();
                  boolean recoveredValue73 = java.lang.Float.isNaN((float)(recoveredValue72));
                  if ((recoveredValue73 ? 1 : 0) == 0) {
                     float recoveredValue74 = ((com.spire.presentation.PortionFormatEx)(recoveredValue71)).getFontHeight();
                     boolean recoveredValue75 = java.lang.Float.isNaN((float)(recoveredValue74));
                     if ((recoveredValue75 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue76 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue77 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue76)) != ((java.lang.Object)(recoveredValue77))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue78 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue78));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue71)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue79 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue80 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue79)) != ((java.lang.Object)(recoveredValue80))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue81 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue81));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue71)).setScriptDistance((float)(0.0F));
                     float recoveredValue82 = ((com.spire.presentation.PortionFormatEx)(recoveredValue71)).getFontHeight();
                     boolean recoveredValue83 = java.lang.Float.isNaN((float)(recoveredValue82));
                     if ((recoveredValue83 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue84 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue85 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue84)) != ((java.lang.Object)(recoveredValue85))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue86 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue86));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue71)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue87 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue88 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue87)) != ((java.lang.Object)(recoveredValue88))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue89 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue89));
                           return;
                        }
                     }
                  }
               }
            }
         } else {
            ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2018_ = 0.0D;
            double recoveredValue90 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_uFE3C_;
            boolean recoveredValue91 = java.lang.Double.isNaN((double)(recoveredValue90));
            if ((recoveredValue91 ? 1 : 0) == 0) {
               double recoveredValue92 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_;
               boolean recoveredValue93 = java.lang.Double.isNaN((double)(recoveredValue92));
               if ((recoveredValue93 ? 1 : 0) == 0) {
                  com.spire.presentation.PortionFormatEx recoveredValue94 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue95 = recoveredValue94;
                  float recoveredValue96 = ((com.spire.presentation.PortionFormatEx)(recoveredValue94)).getScriptDistance();
                  boolean recoveredValue97 = java.lang.Float.isNaN((float)(recoveredValue96));
                  if ((recoveredValue97 ? 1 : 0) == 0) {
                     float recoveredValue98 = ((com.spire.presentation.PortionFormatEx)(recoveredValue95)).getFontHeight();
                     boolean recoveredValue99 = java.lang.Float.isNaN((float)(recoveredValue98));
                     if ((recoveredValue99 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue100 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue101 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue100)) != ((java.lang.Object)(recoveredValue101))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue102 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue102));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue95)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue103 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue104 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue103)) != ((java.lang.Object)(recoveredValue104))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue105 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue105));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue95)).setScriptDistance((float)(0.0F));
                     float recoveredValue106 = ((com.spire.presentation.PortionFormatEx)(recoveredValue95)).getFontHeight();
                     boolean recoveredValue107 = java.lang.Float.isNaN((float)(recoveredValue106));
                     if ((recoveredValue107 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue108 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue109 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue108)) != ((java.lang.Object)(recoveredValue109))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue110 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue110));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue95)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue111 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue112 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue111)) != ((java.lang.Object)(recoveredValue112))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue113 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue113));
                           return;
                        }
                     }
                  }
               } else {
                  ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_ = 0.0D;
                  com.spire.presentation.PortionFormatEx recoveredValue114 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue115 = recoveredValue114;
                  float recoveredValue116 = ((com.spire.presentation.PortionFormatEx)(recoveredValue114)).getScriptDistance();
                  boolean recoveredValue117 = java.lang.Float.isNaN((float)(recoveredValue116));
                  if ((recoveredValue117 ? 1 : 0) == 0) {
                     float recoveredValue118 = ((com.spire.presentation.PortionFormatEx)(recoveredValue115)).getFontHeight();
                     boolean recoveredValue119 = java.lang.Float.isNaN((float)(recoveredValue118));
                     if ((recoveredValue119 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue120 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue121 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue120)) != ((java.lang.Object)(recoveredValue121))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue122 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue122));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue115)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue123 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue124 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue123)) != ((java.lang.Object)(recoveredValue124))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue125 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue125));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue115)).setScriptDistance((float)(0.0F));
                     float recoveredValue126 = ((com.spire.presentation.PortionFormatEx)(recoveredValue115)).getFontHeight();
                     boolean recoveredValue127 = java.lang.Float.isNaN((float)(recoveredValue126));
                     if ((recoveredValue127 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue128 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue129 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue128)) != ((java.lang.Object)(recoveredValue129))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue130 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue130));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue115)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue131 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue132 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue131)) != ((java.lang.Object)(recoveredValue132))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue133 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue133));
                           return;
                        }
                     }
                  }
               }
            } else {
               ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_uFE3C_ = 0.0D;
               double recoveredValue134 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_;
               boolean recoveredValue135 = java.lang.Double.isNaN((double)(recoveredValue134));
               if ((recoveredValue135 ? 1 : 0) == 0) {
                  com.spire.presentation.PortionFormatEx recoveredValue136 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue137 = recoveredValue136;
                  float recoveredValue138 = ((com.spire.presentation.PortionFormatEx)(recoveredValue136)).getScriptDistance();
                  boolean recoveredValue139 = java.lang.Float.isNaN((float)(recoveredValue138));
                  if ((recoveredValue139 ? 1 : 0) == 0) {
                     float recoveredValue140 = ((com.spire.presentation.PortionFormatEx)(recoveredValue137)).getFontHeight();
                     boolean recoveredValue141 = java.lang.Float.isNaN((float)(recoveredValue140));
                     if ((recoveredValue141 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue142 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue143 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue142)) != ((java.lang.Object)(recoveredValue143))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue144 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue144));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue137)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue145 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue146 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue145)) != ((java.lang.Object)(recoveredValue146))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue147 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue147));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue137)).setScriptDistance((float)(0.0F));
                     float recoveredValue148 = ((com.spire.presentation.PortionFormatEx)(recoveredValue137)).getFontHeight();
                     boolean recoveredValue149 = java.lang.Float.isNaN((float)(recoveredValue148));
                     if ((recoveredValue149 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue150 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue151 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue150)) != ((java.lang.Object)(recoveredValue151))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue152 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue152));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue137)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue153 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue154 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue153)) != ((java.lang.Object)(recoveredValue154))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue155 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue155));
                           return;
                        }
                     }
                  }
               } else {
                  ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_ = 0.0D;
                  com.spire.presentation.PortionFormatEx recoveredValue156 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue157 = recoveredValue156;
                  float recoveredValue158 = ((com.spire.presentation.PortionFormatEx)(recoveredValue156)).getScriptDistance();
                  boolean recoveredValue159 = java.lang.Float.isNaN((float)(recoveredValue158));
                  if ((recoveredValue159 ? 1 : 0) == 0) {
                     float recoveredValue160 = ((com.spire.presentation.PortionFormatEx)(recoveredValue157)).getFontHeight();
                     boolean recoveredValue161 = java.lang.Float.isNaN((float)(recoveredValue160));
                     if ((recoveredValue161 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue162 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue163 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue162)) != ((java.lang.Object)(recoveredValue163))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue164 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue164));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue157)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue165 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue166 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue165)) != ((java.lang.Object)(recoveredValue166))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue167 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue167));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue157)).setScriptDistance((float)(0.0F));
                     float recoveredValue168 = ((com.spire.presentation.PortionFormatEx)(recoveredValue157)).getFontHeight();
                     boolean recoveredValue169 = java.lang.Float.isNaN((float)(recoveredValue168));
                     if ((recoveredValue169 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue170 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue171 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue170)) != ((java.lang.Object)(recoveredValue171))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue172 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue172));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue157)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue173 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue174 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue173)) != ((java.lang.Object)(recoveredValue174))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue175 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue175));
                           return;
                        }
                     }
                  }
               }
            }
         }
      } else {
         ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u232D_ = 100.0F;
         double recoveredValue176 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2018_;
         boolean recoveredValue177 = java.lang.Double.isNaN((double)(recoveredValue176));
         if ((recoveredValue177 ? 1 : 0) == 0) {
            double recoveredValue178 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_uFE3C_;
            boolean recoveredValue179 = java.lang.Double.isNaN((double)(recoveredValue178));
            if ((recoveredValue179 ? 1 : 0) == 0) {
               double recoveredValue180 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_;
               boolean recoveredValue181 = java.lang.Double.isNaN((double)(recoveredValue180));
               if ((recoveredValue181 ? 1 : 0) == 0) {
                  com.spire.presentation.PortionFormatEx recoveredValue182 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue183 = recoveredValue182;
                  float recoveredValue184 = ((com.spire.presentation.PortionFormatEx)(recoveredValue182)).getScriptDistance();
                  boolean recoveredValue185 = java.lang.Float.isNaN((float)(recoveredValue184));
                  if ((recoveredValue185 ? 1 : 0) == 0) {
                     float recoveredValue186 = ((com.spire.presentation.PortionFormatEx)(recoveredValue183)).getFontHeight();
                     boolean recoveredValue187 = java.lang.Float.isNaN((float)(recoveredValue186));
                     if ((recoveredValue187 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue188 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue189 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue188)) != ((java.lang.Object)(recoveredValue189))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue190 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue190));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue183)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue191 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue192 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue191)) != ((java.lang.Object)(recoveredValue192))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue193 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue193));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue183)).setScriptDistance((float)(0.0F));
                     float recoveredValue194 = ((com.spire.presentation.PortionFormatEx)(recoveredValue183)).getFontHeight();
                     boolean recoveredValue195 = java.lang.Float.isNaN((float)(recoveredValue194));
                     if ((recoveredValue195 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue196 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue197 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue196)) != ((java.lang.Object)(recoveredValue197))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue198 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue198));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue183)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue199 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue200 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue199)) != ((java.lang.Object)(recoveredValue200))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue201 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue201));
                           return;
                        }
                     }
                  }
               } else {
                  ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_ = 0.0D;
                  com.spire.presentation.PortionFormatEx recoveredValue202 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue203 = recoveredValue202;
                  float recoveredValue204 = ((com.spire.presentation.PortionFormatEx)(recoveredValue202)).getScriptDistance();
                  boolean recoveredValue205 = java.lang.Float.isNaN((float)(recoveredValue204));
                  if ((recoveredValue205 ? 1 : 0) == 0) {
                     float recoveredValue206 = ((com.spire.presentation.PortionFormatEx)(recoveredValue203)).getFontHeight();
                     boolean recoveredValue207 = java.lang.Float.isNaN((float)(recoveredValue206));
                     if ((recoveredValue207 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue208 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue209 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue208)) != ((java.lang.Object)(recoveredValue209))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue210 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue210));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue203)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue211 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue212 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue211)) != ((java.lang.Object)(recoveredValue212))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue213 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue213));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue203)).setScriptDistance((float)(0.0F));
                     float recoveredValue214 = ((com.spire.presentation.PortionFormatEx)(recoveredValue203)).getFontHeight();
                     boolean recoveredValue215 = java.lang.Float.isNaN((float)(recoveredValue214));
                     if ((recoveredValue215 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue216 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue217 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue216)) != ((java.lang.Object)(recoveredValue217))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue218 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue218));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue203)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue219 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue220 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue219)) != ((java.lang.Object)(recoveredValue220))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue221 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue221));
                           return;
                        }
                     }
                  }
               }
            } else {
               ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_uFE3C_ = 0.0D;
               double recoveredValue222 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_;
               boolean recoveredValue223 = java.lang.Double.isNaN((double)(recoveredValue222));
               if ((recoveredValue223 ? 1 : 0) == 0) {
                  com.spire.presentation.PortionFormatEx recoveredValue224 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue225 = recoveredValue224;
                  float recoveredValue226 = ((com.spire.presentation.PortionFormatEx)(recoveredValue224)).getScriptDistance();
                  boolean recoveredValue227 = java.lang.Float.isNaN((float)(recoveredValue226));
                  if ((recoveredValue227 ? 1 : 0) == 0) {
                     float recoveredValue228 = ((com.spire.presentation.PortionFormatEx)(recoveredValue225)).getFontHeight();
                     boolean recoveredValue229 = java.lang.Float.isNaN((float)(recoveredValue228));
                     if ((recoveredValue229 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue230 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue231 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue230)) != ((java.lang.Object)(recoveredValue231))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue232 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue232));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue225)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue233 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue234 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue233)) != ((java.lang.Object)(recoveredValue234))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue235 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue235));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue225)).setScriptDistance((float)(0.0F));
                     float recoveredValue236 = ((com.spire.presentation.PortionFormatEx)(recoveredValue225)).getFontHeight();
                     boolean recoveredValue237 = java.lang.Float.isNaN((float)(recoveredValue236));
                     if ((recoveredValue237 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue238 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue239 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue238)) != ((java.lang.Object)(recoveredValue239))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue240 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue240));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue225)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue241 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue242 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue241)) != ((java.lang.Object)(recoveredValue242))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue243 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue243));
                           return;
                        }
                     }
                  }
               } else {
                  ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_ = 0.0D;
                  com.spire.presentation.PortionFormatEx recoveredValue244 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue245 = recoveredValue244;
                  float recoveredValue246 = ((com.spire.presentation.PortionFormatEx)(recoveredValue244)).getScriptDistance();
                  boolean recoveredValue247 = java.lang.Float.isNaN((float)(recoveredValue246));
                  if ((recoveredValue247 ? 1 : 0) == 0) {
                     float recoveredValue248 = ((com.spire.presentation.PortionFormatEx)(recoveredValue245)).getFontHeight();
                     boolean recoveredValue249 = java.lang.Float.isNaN((float)(recoveredValue248));
                     if ((recoveredValue249 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue250 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue251 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue250)) != ((java.lang.Object)(recoveredValue251))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue252 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue252));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue245)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue253 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue254 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue253)) != ((java.lang.Object)(recoveredValue254))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue255 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue255));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue245)).setScriptDistance((float)(0.0F));
                     float recoveredValue256 = ((com.spire.presentation.PortionFormatEx)(recoveredValue245)).getFontHeight();
                     boolean recoveredValue257 = java.lang.Float.isNaN((float)(recoveredValue256));
                     if ((recoveredValue257 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue258 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue259 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue258)) != ((java.lang.Object)(recoveredValue259))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue260 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue260));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue245)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue261 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue262 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue261)) != ((java.lang.Object)(recoveredValue262))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue263 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue263));
                           return;
                        }
                     }
                  }
               }
            }
         } else {
            ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2018_ = 0.0D;
            double recoveredValue264 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_uFE3C_;
            boolean recoveredValue265 = java.lang.Double.isNaN((double)(recoveredValue264));
            if ((recoveredValue265 ? 1 : 0) == 0) {
               double recoveredValue266 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_;
               boolean recoveredValue267 = java.lang.Double.isNaN((double)(recoveredValue266));
               if ((recoveredValue267 ? 1 : 0) == 0) {
                  com.spire.presentation.PortionFormatEx recoveredValue268 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue269 = recoveredValue268;
                  float recoveredValue270 = ((com.spire.presentation.PortionFormatEx)(recoveredValue268)).getScriptDistance();
                  boolean recoveredValue271 = java.lang.Float.isNaN((float)(recoveredValue270));
                  if ((recoveredValue271 ? 1 : 0) == 0) {
                     float recoveredValue272 = ((com.spire.presentation.PortionFormatEx)(recoveredValue269)).getFontHeight();
                     boolean recoveredValue273 = java.lang.Float.isNaN((float)(recoveredValue272));
                     if ((recoveredValue273 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue274 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue275 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue274)) != ((java.lang.Object)(recoveredValue275))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue276 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue276));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue269)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue277 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue278 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue277)) != ((java.lang.Object)(recoveredValue278))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue279 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue279));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue269)).setScriptDistance((float)(0.0F));
                     float recoveredValue280 = ((com.spire.presentation.PortionFormatEx)(recoveredValue269)).getFontHeight();
                     boolean recoveredValue281 = java.lang.Float.isNaN((float)(recoveredValue280));
                     if ((recoveredValue281 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue282 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue283 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue282)) != ((java.lang.Object)(recoveredValue283))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue284 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue284));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue269)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue285 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue286 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue285)) != ((java.lang.Object)(recoveredValue286))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue287 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue287));
                           return;
                        }
                     }
                  }
               } else {
                  ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_ = 0.0D;
                  com.spire.presentation.PortionFormatEx recoveredValue288 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue289 = recoveredValue288;
                  float recoveredValue290 = ((com.spire.presentation.PortionFormatEx)(recoveredValue288)).getScriptDistance();
                  boolean recoveredValue291 = java.lang.Float.isNaN((float)(recoveredValue290));
                  if ((recoveredValue291 ? 1 : 0) == 0) {
                     float recoveredValue292 = ((com.spire.presentation.PortionFormatEx)(recoveredValue289)).getFontHeight();
                     boolean recoveredValue293 = java.lang.Float.isNaN((float)(recoveredValue292));
                     if ((recoveredValue293 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue294 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue295 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue294)) != ((java.lang.Object)(recoveredValue295))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue296 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue296));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue289)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue297 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue298 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue297)) != ((java.lang.Object)(recoveredValue298))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue299 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue299));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue289)).setScriptDistance((float)(0.0F));
                     float recoveredValue300 = ((com.spire.presentation.PortionFormatEx)(recoveredValue289)).getFontHeight();
                     boolean recoveredValue301 = java.lang.Float.isNaN((float)(recoveredValue300));
                     if ((recoveredValue301 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue302 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue303 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue302)) != ((java.lang.Object)(recoveredValue303))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue304 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue304));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue289)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue305 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue306 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue305)) != ((java.lang.Object)(recoveredValue306))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue307 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue307));
                           return;
                        }
                     }
                  }
               }
            } else {
               ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_uFE3C_ = 0.0D;
               double recoveredValue308 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_;
               boolean recoveredValue309 = java.lang.Double.isNaN((double)(recoveredValue308));
               if ((recoveredValue309 ? 1 : 0) == 0) {
                  com.spire.presentation.PortionFormatEx recoveredValue310 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue311 = recoveredValue310;
                  float recoveredValue312 = ((com.spire.presentation.PortionFormatEx)(recoveredValue310)).getScriptDistance();
                  boolean recoveredValue313 = java.lang.Float.isNaN((float)(recoveredValue312));
                  if ((recoveredValue313 ? 1 : 0) == 0) {
                     float recoveredValue314 = ((com.spire.presentation.PortionFormatEx)(recoveredValue311)).getFontHeight();
                     boolean recoveredValue315 = java.lang.Float.isNaN((float)(recoveredValue314));
                     if ((recoveredValue315 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue316 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue317 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue316)) != ((java.lang.Object)(recoveredValue317))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue318 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue318));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue311)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue319 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue320 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue319)) != ((java.lang.Object)(recoveredValue320))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue321 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue321));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue311)).setScriptDistance((float)(0.0F));
                     float recoveredValue322 = ((com.spire.presentation.PortionFormatEx)(recoveredValue311)).getFontHeight();
                     boolean recoveredValue323 = java.lang.Float.isNaN((float)(recoveredValue322));
                     if ((recoveredValue323 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue324 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue325 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue324)) != ((java.lang.Object)(recoveredValue325))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue326 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue326));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue311)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue327 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue328 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue327)) != ((java.lang.Object)(recoveredValue328))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue329 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue329));
                           return;
                        }
                     }
                  }
               } else {
                  ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_ = 0.0D;
                  com.spire.presentation.PortionFormatEx recoveredValue330 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue331 = recoveredValue330;
                  float recoveredValue332 = ((com.spire.presentation.PortionFormatEx)(recoveredValue330)).getScriptDistance();
                  boolean recoveredValue333 = java.lang.Float.isNaN((float)(recoveredValue332));
                  if ((recoveredValue333 ? 1 : 0) == 0) {
                     float recoveredValue334 = ((com.spire.presentation.PortionFormatEx)(recoveredValue331)).getFontHeight();
                     boolean recoveredValue335 = java.lang.Float.isNaN((float)(recoveredValue334));
                     if ((recoveredValue335 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue336 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue337 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue336)) != ((java.lang.Object)(recoveredValue337))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue338 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue338));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue331)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue339 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue340 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue339)) != ((java.lang.Object)(recoveredValue340))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue341 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue341));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue331)).setScriptDistance((float)(0.0F));
                     float recoveredValue342 = ((com.spire.presentation.PortionFormatEx)(recoveredValue331)).getFontHeight();
                     boolean recoveredValue343 = java.lang.Float.isNaN((float)(recoveredValue342));
                     if ((recoveredValue343 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue344 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue345 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue344)) != ((java.lang.Object)(recoveredValue345))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue346 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue346));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue331)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue347 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue348 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue347)) != ((java.lang.Object)(recoveredValue348))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue349 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue349));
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
