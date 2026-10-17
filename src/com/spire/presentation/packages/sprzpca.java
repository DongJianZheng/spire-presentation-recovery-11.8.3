package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.FontAlignmentType;
import com.spire.presentation.ISlideComponent;
import com.spire.presentation.NumberedBulletStyle;
import com.spire.presentation.PictureShape;
import com.spire.presentation.PptObject;
import com.spire.presentation.Presentation;
import com.spire.presentation.TextAlignmentType;
import com.spire.presentation.TextBulletType;
import com.spire.presentation.TextCharacterProperties;
import com.spire.presentation.TextFont;
import com.spire.presentation.TextParagraphProperties;
import com.spire.presentation.TriState;
import com.spire.presentation.collections.TabStopCollection;
import com.spire.presentation.drawing.ColorFormat;

public class sprzpca extends PptObject implements ISlideComponent {
   public TextCharacterProperties spr_u203C_;
   public ISlideComponent spr_u201D_ = null;
   public TextParagraphProperties spr_u2031_;

   public void spr_u2551__u2156_/* $VF was: spr║⅖ */(TextFont textfont) {
      this.spr_u2031_.setBulletFont(textfont);
   }

   public void spr_u2447__u2156_/* $VF was: spr⑇⅖ */(char i) {
      this.spr_u2031_.setBulletChar((char)i);
   }

   public void spr_u215A__u2155_/* $VF was: spr⅚⅕ */(TriState tristate) {
      this.spr_u2031_.setLatinLineBreak(tristate);
   }

   public sprzpca() {
      this.spr_u203C_ = null;
   }

   public void spr_u2103__u2155_/* $VF was: spr℃⅕ */(NumberedBulletStyle numberedbulletstyle) {
      this.spr_u2031_.setNumberedBulletStyle(numberedbulletstyle);
   }

   public float spr_u3004__u2544_/* $VF was: spr〄╄ */() {
      return this.spr_u2031_.getDefaultTabSize();
   }

   public void spr_u215B__u2155_/* $VF was: spr⅛⅕ */(float f) {
      this.spr_u2031_.setDefaultTabSize(f);
   }

   public FontAlignmentType spr_u2553__u2545_/* $VF was: spr╓╅ */() {
      return this.spr_u2031_.getFontAlignment();
   }

   public boolean spr_u251C__u2156_/* $VF was: spr├⅖ */() {
      return this.spr_u2031_.spr_u250B__u3028_/* $VF was: spr┋〨 */() == TriState.TRUE;
   }

   public TriState spr_u3028__u2544_/* $VF was: spr〨╄ */() {
      return this.spr_u2031_.getRightToLeft();
   }

   public void spr_u2553__u2156_/* $VF was: spr╓⅖ */(TriState tristate) {
      this.spr_u2031_.setHangingPunctuation(tristate);
   }

   public void spr_u246B__u2156_/* $VF was: spr⑫⅖ */(float f) {
      this.spr_u2031_.setSpaceBefore(f);
   }

   public void spr_u2157__u2156_/* $VF was: spr⅗⅖ */(boolean i) {
      if (i) {
         this.spr_u2031_.isBulletInheritFont(TriState.TRUE);
      } else {
         this.spr_u2031_.isBulletInheritFont(TriState.FALSE);
      }
   }

   public NumberedBulletStyle spr_u250F__u2590_/* $VF was: spr┏▐ */() {
      return this.spr_u2031_.getNumberedBulletStyle();
   }

   public float spr_u2534__u00A9_/* $VF was: spr┴© */() {
      return this.spr_u2031_.getRightMargin();
   }

   public short spr_u2517__u2156_/* $VF was: spr┗⅖ */() {
      return this.spr_u2031_.getNumberedBulletStartWith();
   }

   public void spr_u2593__u2156_/* $VF was: spr▓⅖ */(float f) {
      this.spr_u2031_.setIndent(f);
   }

   public void spr_u258B__u2156_/* $VF was: spr▋⅖ */(TextBulletType textbullettype) {
      this.spr_u2031_.setTextTextBulletType(textbullettype);
   }

   public float spr_u2528__u2586_/* $VF was: spr┨▆ */() {
      return this.spr_u2031_.getBulletSize();
   }

   public void spr_u2327__u2156_/* $VF was: spr⌧⅖ */(float f) {
      this.spr_u2031_.setBulletSize(f);
   }

   public void spr_u215A__u2156_/* $VF was: spr⅚⅖ */(boolean i) {
      if (i) {
         this.spr_u2031_.spr_u215D__u3027_/* $VF was: spr⅝〧 */(TriState.TRUE);
      } else {
         this.spr_u2031_.spr_u215D__u3027_/* $VF was: spr⅝〧 */(TriState.FALSE);
      }
   }

   public short spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */() {
      return this.spr_u2031_.getLevel();
   }

   public TriState spr_u2515__u322E__u20DE_/* $VF was: spr┕㈮⃞ */() {
      return this.spr_u2031_.spr_u250B__u3028_/* $VF was: spr┋〨 */();
   }

   public TriState spr_u252E__u3181_/* $VF was: spr┮ㆁ */() {
      return this.spr_u2031_.isBulletInheritFont();
   }

   @Override
   public ActiveSlide getSlide() throws Exception {
      return this.spr_u201D_ != null ? this.spr_u201D_.getSlide() : null;
   }

   public TriState spr_u258D__u2545_/* $VF was: spr▍╅ */() {
      return this.spr_u2031_.getHangingPunctuation();
   }

   public TextAlignmentType spr_u2526__u00AC_/* $VF was: spr┦¬ */() {
      return this.spr_u2031_.spr_u203C_;
   }

   public void spr_u233A__u2156_/* $VF was: spr⌺⅖ */(TriState tristate) {
      this.spr_u2031_.setRightToLeft(tristate);
   }

   public void spr_u2520__u2156_/* $VF was: spr┠⅖ */(TriState tristate) {
      this.spr_u2031_.setEastAsianLineBreak(tristate);
   }

   public void spr_u252F__u2591_/* $VF was: spr┯░ */(short i) {
      this.spr_u2031_.setLevel((short)i);
   }

   public float spr_u322F__u20E0__u00AC_/* $VF was: spr㈯⃠¬ */() {
      return this.spr_u2031_.getSpaceAfter();
   }

   public void spr_u2440__u2156_/* $VF was: spr⑀⅖ */(float f) {
      this.spr_u2031_.setLeftMargin(f);
   }

   public TriState spr_u2515__u2545_/* $VF was: spr┕╅ */() {
      return this.spr_u2031_.getLatinLineBreak();
   }

   public float spr_u2542__u00AC_/* $VF was: spr╂¬ */() {
      return this.spr_u2031_.getLineSpacing();
   }

   public void spr_u2595__u2156_/* $VF was: spr▕⅖ */(TriState tristate) {
      this.spr_u2031_.isBulletInheritFont(tristate);
   }

   public boolean spr_u3028__u2155_/* $VF was: spr〨⅕ */() {
      return this.spr_u2031_.isBulletInheritFont() == TriState.TRUE;
   }

   public TextBulletType spr_u252D__u322E__u20DE_/* $VF was: spr┭㈮⃞ */() {
      return this.spr_u2031_.getTextTextBulletType();
   }

   public char spr_u2592__u2586_/* $VF was: spr▒▆ */() {
      return this.spr_u2031_.getBulletChar();
   }

   public void spr_u258F__u2155_/* $VF was: spr▏⅕ */(TextAlignmentType textalignmenttype) {
      this.spr_u2031_.setAlignment(textalignmenttype);
   }

   public void spr_u2509__u2156_/* $VF was: spr┉⅖ */(FontAlignmentType fontalignmenttype) {
      this.spr_u2031_.setFontAlignment(fontalignmenttype);
   }

   public void spr_u215E__u2156_/* $VF was: spr⅞⅖ */(short i) {
      this.spr_u2031_.setNumberedBulletStartWith((short)i);
   }

   public ColorFormat spr_u2592__u2155_/* $VF was: spr▒⅕ */() {
      return this.spr_u2031_.getBulletColor();
   }

   public void spr_u25A1__u2155_/* $VF was: spr□⅕ */(float f) {
      this.spr_u2031_.setRightMargin(f);
   }

   public float spr_u2508__u00AC_/* $VF was: spr┈¬ */() {
      return this.spr_u2031_.getSpaceBefore();
   }

   public void spr_u2512__u2156_/* $VF was: spr┒⅖ */(TriState tristate) {
      this.spr_u2031_.spr_u215D__u3027_/* $VF was: spr⅝〧 */(tristate);
   }

   public ColorFormat spr_u2532__u2586_/* $VF was: spr┲▆ */() {
      return this.spr_u2031_.spr_u257B__u3027_/* $VF was: spr╻〧 */();
   }

   public PictureShape spr_u257A__u3027_/* $VF was: spr╺〧 */() {
      return this.spr_u2031_.spr_u257A__u3027_/* $VF was: spr╺〧 */();
   }

   public boolean spr_u252F__u2586_/* $VF was: spr┯▆ */() {
      return this.spr_u252D__u322E__u20DE_/* $VF was: spr┭㈮⃞ */() != TextBulletType.NONE && this.spr_u252D__u322E__u20DE_/* $VF was: spr┭㈮⃞ */() != TextBulletType.UN_DEFINED;
   }

   public TextCharacterProperties spr_u2021__u2157_/* $VF was: spr‡⅗ */() {
      return this.spr_u203C_;
   }

   public TabStopCollection spr_u2519__u258F_/* $VF was: spr┙▏ */() {
      return this.spr_u2031_.getTabStopsList();
   }

   public void spr_u2524__u2156_/* $VF was: spr┤⅖ */(float f) {
      this.spr_u2031_.setSpaceAfter(f);
   }

   public float spr_u21AE__u00A9_/* $VF was: spr↮© */() {
      return this.spr_u2031_.getLeftMargin();
   }

   @Override
   public Presentation getPresentation() throws Exception {
      return this.spr_u201D_ != null ? this.spr_u201D_.getPresentation() : null;
   }

   public void spr_u253B__u2156_/* $VF was: spr┻⅖ */(float f) {
      this.spr_u2031_.setLineSpacing(f);
   }

   public float spr_u2595__u2544_/* $VF was: spr▕╄ */() {
      return this.spr_u2031_.getIndent();
   }

   public TextFont spr_u322F__u20E0__u2155_/* $VF was: spr㈯⃠⅕ */() {
      return this.spr_u2031_.getBulletFont();
   }

   public TriState spr_u222D__u2545_/* $VF was: spr∭╅ */() {
      return this.spr_u2031_.getEastAsianLineBreak();
   }

   public static sprzpca spr_u2591__u2155_/* $VF was: spr░⅕ */(TextParagraphProperties textparagraphproperties) {
      sprzpca a;
      (a = new sprzpca()).spr_u2031_ = textparagraphproperties;

      try {
         a.spr_u203C_ = TextCharacterProperties.spr_u257A__u2156_/* $VF was: spr╺⅖ */(textparagraphproperties.getDefaultTextRangeProperties());
         return a;
      } catch (Exception exception) {
         exception.printStackTrace();
         return a;
      }
   }
}
