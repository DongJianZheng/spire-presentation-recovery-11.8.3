package com.spire.presentation;

import com.spire.presentation.collections.ParagraphCollection;
import com.spire.presentation.collections.TabStopCollection;
import com.spire.presentation.drawing.ColorFormat;

public class ParagraphPropertiesEx extends PptObject implements ISlideComponent {
   public TextCharacterProperties spr_u203C_;
   public TextParagraphProperties spr_u201D_;
   public ISlideComponent spr_u2031_ = null;

   public void setFontAlignment(FontAlignmentType fontalignmenttype) {
      this.spr_u201D_.setFontAlignment(fontalignmenttype);
   }

   public ColorFormat getParagraphBulletColor() {
      return this.spr_u201D_.getBulletColor();
   }

   public boolean getCustomBulletColor() {
      return this.spr_u201D_.spr_u250B__u3028_/* $VF was: spr┋〨 */() == TriState.TRUE;
   }

   public void setLatinLineBreak(TriState tristate) {
      this.spr_u201D_.setLatinLineBreak(tristate);
   }

   public ColorFormat getBulletColor() {
      return this.spr_u201D_.spr_u257B__u3027_/* $VF was: spr╻〧 */();
   }

   public void spr_u2512__u2156_/* $VF was: spr┒⅖ */(TriState tristate) {
      this.spr_u201D_.spr_u215D__u3027_/* $VF was: spr⅝〧 */(tristate);
   }

   public void setCustomBulletFont(boolean i) {
      if (i) {
         this.spr_u201D_.isBulletInheritFont(TriState.TRUE);
      } else {
         this.spr_u201D_.isBulletInheritFont(TriState.FALSE);
      }
   }

   @Override
   public ActiveSlide getSlide() throws Exception {
      return this.spr_u2031_ != null ? this.spr_u2031_.getSlide() : null;
   }

   public void setEastAsianLineBreak(TriState tristate) {
      this.spr_u201D_.setEastAsianLineBreak(tristate);
   }

   public void setLineSpacing(float f) {
      this.spr_u201D_.setLineSpacing(f);
   }

   public void setBulletFont(TextFont textfont) {
      this.spr_u201D_.setBulletFont(textfont);
   }

   public float getBulletSize() {
      return this.spr_u201D_.getBulletSize();
   }

   public float getLeftMargin() {
      return this.spr_u201D_.getLeftMargin();
   }

   public NumberedBulletStyle getBulletStyle() {
      return this.spr_u201D_.getNumberedBulletStyle();
   }

   public void setLeftMargin(float f) {
      this.spr_u201D_.setLeftMargin(f);
   }

   public FontAlignmentType getFontAlignment() {
      return this.spr_u201D_.getFontAlignment();
   }

   public TriState spr_u252E__u3181_/* $VF was: spr┮ㆁ */() {
      return this.spr_u201D_.isBulletInheritFont();
   }

   public void setBulletType(TextBulletType textbullettype) {
      this.spr_u201D_.setTextTextBulletType(textbullettype);
   }

   public boolean getCustomBulletFont() {
      return this.spr_u201D_.isBulletInheritFont() == TriState.TRUE;
   }

   public void setRightMargin(float f) {
      this.spr_u201D_.setRightMargin(f);
   }

   public TextAlignmentType getAlignment() {
      if (this.spr_u201D_.spr_u203C_ == TextAlignmentType.NONE && this.spr_u2031_ instanceof ParagraphCollection) {
         try {
            TextParagraphProperties[] a;
            if ((a = ((ParagraphCollection)this.spr_u2031_).spr_u201C_.getTextStyleCache()) != null) {
               this.spr_u201D_.setAlignment(a[this.getDepth() > 0 ? this.getDepth() : 0].spr_u203C_);
            }
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      return this.spr_u201D_.spr_u203C_;
   }

   public TriState getLatinLineBreak() {
      return this.spr_u201D_.getLatinLineBreak();
   }

   public short getBulletNumber() {
      return this.spr_u201D_.getNumberedBulletStartWith();
   }

   public void spr_u2595__u2156_/* $VF was: spr▕⅖ */(TriState tristate) {
      this.spr_u201D_.isBulletInheritFont(tristate);
   }

   public void setDepth(short i) {
      this.spr_u201D_.setLevel((short)i);
   }

   public float getDefaultTabSize() {
      return this.spr_u201D_.getDefaultTabSize();
   }

   public short getDepth() {
      return this.spr_u201D_.getLevel();
   }

   public static ParagraphPropertiesEx spr_u2591__u2155_/* $VF was: spr░⅕ */(TextParagraphProperties textparagraphproperties) throws Exception {
      ParagraphPropertiesEx a = new ParagraphPropertiesEx();
      a.spr_u201D_ = textparagraphproperties;
      a.spr_u203C_ = TextCharacterProperties.spr_u257A__u2156_/* $VF was: spr╺⅖ */(textparagraphproperties.getDefaultTextRangeProperties());
      return a;
   }

   public void setSpaceAfter(float f) {
      this.spr_u201D_.setSpaceAfter(f);
   }

   public TextFont getBulletFont() {
      return this.spr_u201D_.getBulletFont();
   }

   public void setDefaultTabSize(float f) {
      this.spr_u201D_.setDefaultTabSize(f);
   }

   public float getLineSpacing() {
      return this.spr_u201D_.getLineSpacing();
   }

   public TextCharacterProperties getDefaultCharacterProperties() {
      return this.spr_u203C_;
   }

   public void setBulletStyle(NumberedBulletStyle numberedbulletstyle) {
      this.spr_u201D_.setNumberedBulletStyle(numberedbulletstyle);
   }

   public PictureShape getBulletPicture() {
      return this.spr_u201D_.spr_u257A__u3027_/* $VF was: spr╺〧 */();
   }

   public void setHangingPunctuation(TriState tristate) {
      this.spr_u201D_.setHangingPunctuation(tristate);
   }

   public void setBulletNumber(short i) {
      this.spr_u201D_.setNumberedBulletStartWith((short)i);
   }

   public void setSpaceBefore(float f) {
      this.spr_u201D_.setSpaceBefore(f);
   }

   public ParagraphPropertiesEx() {
      this.spr_u203C_ = null;
   }

   public TriState getHangingPunctuation() {
      return this.spr_u201D_.getHangingPunctuation();
   }

   public float getRightMargin() {
      return this.spr_u201D_.getRightMargin();
   }

   public void setCustomBulletColor(boolean i) {
      if (i) {
         this.spr_u201D_.spr_u215D__u3027_/* $VF was: spr⅝〧 */(TriState.TRUE);
      } else {
         this.spr_u201D_.spr_u215D__u3027_/* $VF was: spr⅝〧 */(TriState.FALSE);
      }
   }

   public void setAlignment(TextAlignmentType textalignmenttype) {
      this.spr_u201D_.setAlignment(textalignmenttype);
   }

   public float getSpaceAfter() {
      return this.spr_u201D_.getSpaceAfter();
   }

   public float getSpaceBefore() {
      return this.spr_u201D_.getSpaceBefore();
   }

   public void setIndent(float f) {
      this.spr_u201D_.setIndent(f);
   }

   @Override
   public Presentation getPresentation() throws Exception {
      return this.spr_u2031_ != null ? this.spr_u2031_.getPresentation() : null;
   }

   public TextBulletType getBulletType() {
      return this.spr_u201D_.getTextTextBulletType();
   }

   public boolean hasBullet() {
      return this.getBulletType() != TextBulletType.NONE && this.getBulletType() != TextBulletType.UN_DEFINED;
   }

   public void setRightToLeft(TriState tristate) {
      this.spr_u201D_.setRightToLeft(tristate);
   }

   public TriState spr_u2515__u322E__u20DE_/* $VF was: spr┕㈮⃞ */() {
      return this.spr_u201D_.spr_u250B__u3028_/* $VF was: spr┋〨 */();
   }

   public void setBulletChar(char i) {
      this.spr_u201D_.setBulletChar((char)i);
   }

   public TriState getEastAsianLineBreak() {
      return this.spr_u201D_.getEastAsianLineBreak();
   }

   public TriState getRightToLeft() {
      return this.spr_u201D_.getRightToLeft();
   }

   public float getIndent() {
      return this.spr_u201D_.getIndent();
   }

   public void setBulletSize(float f) {
      this.spr_u201D_.setBulletSize(f);
   }

   public TabStopCollection getTabs() {
      return this.spr_u201D_.getTabStopsList();
   }

   public char getBulletChar() {
      return this.spr_u201D_.getBulletChar();
   }
}
