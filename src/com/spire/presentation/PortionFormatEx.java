package com.spire.presentation;

import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.SchemeColor;
import com.spire.presentation.packages.spraqaa;
import com.spire.presentation.packages.sprarja;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprgfr;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprvwja;

public class PortionFormatEx implements ISlideComponent {
   public TextLineFormat spr_u2042_;
   public TextFont spr_u2030_;
   public String spr_uFE3C_;
   public TextFont spr_u2023_;
   public String spr_u2013_;
   public ISlideComponent spr_uFEFF__u2014_;
   public int spr_u00AC_ = 524288;
   public EffectDag spr_uFE3B_;
   private TextParagraphProperties spr_u203B_;
   public String spr_u00A7_;
   public float spr_u2046_;
   public TextFont spr_u2122_;
   public TextLineFormat spr_u2021_;
   public ColorFormat spr_u2022_;
   public ClickHyperlink spr_u00AE_;
   public float spr_u00A9_;
   public FillFormat spr_u2019_;
   private static PortionFormatEx spr_u00B6_;
   public float spr_u201C_;
   public float spr_u2018_;
   public long spr_u2020_;
   public FillFormat spr_u2026_;
   public TextFont spr_u203C_;
   public ClickHyperlink spr_u201D_;
   public TextFont spr_u2031_;

   public PortionFormatEx(PortionFormatEx portionformatex1) throws Exception {
      this();
      this.spr_u2242__u2156_/* $VF was: spr≂⅖ */(portionformatex1);
   }

   public void spr_u2153__u2156_/* $VF was: spr⅓⅖ */(boolean i) {
      if (i) {
         this.spr_u00AC_ |= 16777216;
      } else {
         this.spr_u00AC_ &= -16777217;
      }
   }

   public void setNoProofing(TriState tristate) {
      this.spr_u2020__u2157_/* $VF was: spr†⅗ */(8, tristate);
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public TextLineFormat getTextLineFormat() {
      return this.spr_u2021_;
   }

   public void spr_u2121__u2156_/* $VF was: spr℡⅖ */(TriState tristate) {
      this.spr_u2020__u2157_/* $VF was: spr†⅗ */(22, tristate);
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public ISlideComponent spr_u222F__u2026_/* $VF was: spr∯… */() {
      return this.spr_uFEFF__u2014_;
   }

   public boolean spr_u251F__u3028_/* $VF was: spr┟〨 */() {
      return !this.spr_u25A2__u2155_/* $VF was: spr▢⅕ */(spr_u00B6_) || this.spr_u2046__u2157_/* $VF was: spr⁆⅗ */();
   }

   public void setScriptDistance(float f) {
      if (this.spr_u2046_ != f) {
         this.spr_u2046_ = f;
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public TriState spr_u2506__u2156_/* $VF was: spr┆⅖ */() {
      return this.spr_u258A__u2155_/* $VF was: spr▊⅕ */(22);
   }

   public TriState getNormaliseHeight() {
      return this.spr_u258A__u2155_/* $VF was: spr▊⅕ */(6);
   }

   public float getLineSpacing() {
      return this.spr_u00A9_;
   }

   public void setFontMinSize(float f) {
      if (this.spr_u2018_ != f) {
         this.spr_u2018_ = sprhfr.spr_u3027__u253A_/* $VF was: spr〧┺ */(f, 0.0F, 4000.0F);
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public void setSmartTagClean(boolean i) {
      if (i) {
         this.spr_u00AC_ |= 524288;
      } else {
         this.spr_u00AC_ &= -524289;
      }
   }

   static {
      try {
         spr_u00B6_ = new PortionFormatEx();
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public void spr_u2501__u2156_/* $VF was: spr━⅖ */(TriState tristate) {
      this.spr_u2020__u2157_/* $VF was: spr†⅗ */(20, tristate);
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public float getScriptDistance() {
      return this.spr_u2046_;
   }

   public TriState getNoProofing() {
      return this.spr_u258A__u2155_/* $VF was: spr▊⅕ */(8);
   }

   public EffectDag getEffectDag() {
      return this.spr_uFE3B_;
   }

   @Override
   public ActiveSlide getSlide() {
      try {
         return this.spr_uFEFF__u2014_ != null ? this.spr_uFEFF__u2014_.getSlide() : null;
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   public void setBookmarkId(String s) {
      this.spr_u2013_ = s;
   }

   public TextStrikethroughType getTextStrikethroughType() {
      long i = 393216L;
      return TextStrikethroughType.getTextStrikethroughTypeFromValue(((this.spr_u00AC_ & i & 4294967295L) >> 17) - 1L);
   }

   public boolean spr_u25A2__u2155_/* $VF was: spr▢⅕ */(PortionFormatEx portionformatex1) {
      return this.spr_u00AC_ == portionformatex1.spr_u00AC_
         && this.spr_u2031_ == portionformatex1.spr_u2031_
         && this.spr_u2030_ == portionformatex1.spr_u2030_
         && this.spr_u2122_ == portionformatex1.spr_u2122_
         && this.spr_u2023_ == portionformatex1.spr_u2023_
         && this.spr_u2021_.equals(portionformatex1.spr_u2021_)
         && this.spr_u2026_.equals(portionformatex1.spr_u2026_)
         && this.spr_u2042_.equals(portionformatex1.spr_u2042_)
         && this.spr_u2019_.equals(portionformatex1.spr_u2019_)
         && this.spr_u2022_.equals(portionformatex1.spr_u2022_)
         && spraqaa.spr_u252E__u25A5_/* $VF was: spr┮▥ */(this.spr_u201C_, portionformatex1.spr_u201C_)
         && spraqaa.spr_u252E__u25A5_/* $VF was: spr┮▥ */(this.spr_u2018_, portionformatex1.spr_u2018_)
         && spraqaa.spr_u252E__u25A5_/* $VF was: spr┮▥ */(this.spr_u2046_, portionformatex1.spr_u2046_)
         && spraqaa.spr_u252E__u25A5_/* $VF was: spr┮▥ */(this.spr_u00A9_, portionformatex1.spr_u00A9_)
         && this.spr_u2020_ == portionformatex1.spr_u2020_
         && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u00A7_, portionformatex1.spr_u00A7_)
         && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_uFE3C_, portionformatex1.spr_uFE3C_)
         && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2013_, portionformatex1.spr_u2013_)
         && ClickHyperlink.op_Equality(this.spr_u201D_, portionformatex1.spr_u201D_)
         && ClickHyperlink.op_Equality(this.spr_u00AE_, portionformatex1.spr_u00AE_);
   }

   public TextFont spr_u2546__u2156_/* $VF was: spr╆⅖ */() {
      return this.spr_u203C_;
   }

   public void setTextStrikethroughType(TextStrikethroughType textstrikethroughtype) {
      int i = -393217;
      this.spr_u00AC_ &= i;
      this.spr_u00AC_ = this.spr_u00AC_ | textstrikethroughtype.getValue() + 1 << 17;
   }

   public void setComplexScriptFont(TextFont textfont) {
      this.spr_u2122_ = textfont;
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public void setEastAsianFont(TextFont textfont) {
      this.spr_u2030_ = textfont;
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public PortionFormatEx() {
      this.spr_u2042_ = null;
      this.spr_u201C_ = Float.NaN;
      this.spr_u2018_ = Float.NaN;
      this.spr_u2046_ = Float.NaN;
      this.spr_u00A9_ = Float.NaN;
      this.spr_u2021_ = new TextLineFormat(this);
      this.spr_u2026_ = new FillFormat(this);
      this.spr_u2042_ = new TextLineFormat(this);
      this.spr_u2019_ = new FillFormat(this);

      PortionFormatEx portionformatex1;
      label14: {
         try {
            this.spr_u2022_ = new ColorFormat(this);
         } catch (Exception exception) {
            portionformatex1 = this;
            exception.printStackTrace();
            break label14;
         }

         portionformatex1 = this;
      }

      portionformatex1.spr_uFE3B_ = new EffectDag(this);
   }

   public void spr_u25A4__u2155_/* $VF was: spr▤⅕ */(long i) {
      this.spr_u2020_ = i;
   }

   public TextFont getEastAsianFont() {
      return this.spr_u2030_;
   }

   public TriState getKumimoji() {
      return this.spr_u258A__u2155_/* $VF was: spr▊⅕ */(4);
   }

   public String getAlternativeLanguage() {
      return this.spr_uFE3C_;
   }

   public void setClick(ClickHyperlink clickhyperlink) {
      this.spr_u201D_ = clickhyperlink;
   }

   public void setNormaliseHeight(TriState tristate) {
      this.spr_u2020__u2157_/* $VF was: spr†⅗ */(6, tristate);
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public void setAlternativeLanguage(String s) {
      if (s != null && s.length() == 0) {
         s = null;
      }

      this.spr_uFE3C_ = s;
   }

   public void spr_u232C__u322E__u20DE_/* $VF was: spr⌬㈮⃞ */() {
   }

   public ClickHyperlink getClick() {
      return this.spr_u201D_;
   }

   public void setLineSpacing(float f) {
      if (this.spr_u00A9_ != f) {
         this.spr_u00A9_ = spraqaa.spr_u3027__u253A_/* $VF was: spr〧┺ */(f, -1000.0F, 1000.0F);
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public void spr_u2242__u2156_/* $VF was: spr≂⅖ */(PortionFormatEx portionformatex1) {
      this.spr_u00AC_ = portionformatex1.spr_u00AC_;
      this.spr_u2031_ = portionformatex1.spr_u2031_;
      this.spr_u2030_ = portionformatex1.spr_u2030_;
      this.spr_u2122_ = portionformatex1.spr_u2122_;
      this.spr_u2023_ = portionformatex1.spr_u2023_;
      this.spr_u2021_.spr_u232C__u3028_/* $VF was: spr⌬〨 */(portionformatex1.spr_u2021_);
      this.spr_u2042_.spr_u232C__u3028_/* $VF was: spr⌬〨 */(portionformatex1.spr_u2042_);
      this.spr_u2026_.spr_u2589__u2539_/* $VF was: spr▉┹ */(portionformatex1.spr_u2026_);
      this.spr_uFE3B_.spr_u252B__u253A_/* $VF was: spr┫┺ */(portionformatex1.spr_uFE3B_);
      this.spr_u2019_.spr_u2589__u2539_/* $VF was: spr▉┹ */(portionformatex1.spr_u2019_);
      this.spr_u2022_.spr_u25A4__u2547_/* $VF was: spr▤╇ */(portionformatex1.spr_u2022_);
      this.spr_u201D_ = portionformatex1.spr_u201D_;
      this.spr_u00AE_ = portionformatex1.spr_u00AE_;
      this.spr_u201C_ = portionformatex1.spr_u201C_;
      this.spr_u2018_ = portionformatex1.spr_u2018_;
      this.spr_u2046_ = portionformatex1.spr_u2046_;
      this.spr_u00A9_ = portionformatex1.spr_u00A9_;
      this.spr_u2020_ = portionformatex1.spr_u2020_;
      this.spr_u00A7_ = portionformatex1.spr_u00A7_;
      this.spr_uFE3C_ = portionformatex1.spr_uFE3C_;
      this.spr_u2013_ = portionformatex1.spr_u2013_;
   }

   public FillFormat getUnderlineFill() {
      return this.spr_u2019_;
   }

   public long spr_u233B__u2156_/* $VF was: spr⌻⅖ */() {
      return this.spr_u2020_;
   }

   public String getLanguage() {
      return this.spr_u00A7_;
   }

   public TriState spr_u2154__u2156_/* $VF was: spr⅔⅖ */() {
      return this.spr_u258A__u2155_/* $VF was: spr▊⅕ */(20);
   }

   public TextCapType getTextCapType() {
      long i = 98304L;
      return TextCapType.getTextCapTypeFromValue(((this.spr_u00AC_ & i & 4294967295L) >> 15) - 1L);
   }

   public void setLatinFont(TextFont textfont) {
      this.spr_u2031_ = textfont;
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public void isBold(TriState tristate) {
      this.spr_u2020__u2157_/* $VF was: spr†⅗ */(0, tristate);
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public void spr_u2546__u253F_/* $VF was: spr╆┿ */() {
      if (this.spr_u203B_ != null) {
         this.spr_u203B_.spr_u2446__u3028_/* $VF was: spr⑆〨 */(this);
      }
   }

   public ClickHyperlink getMouseOver() {
      return this.spr_u00AE_;
   }

   public float getFontHeight() {
      return this.spr_u201C_;
   }

   public TextFont getLatinFont() {
      return this.spr_u2031_;
   }

   public TriState isItalic() {
      return this.spr_u258A__u2155_/* $VF was: spr▊⅕ */(2);
   }

   public void isItalic(TriState tristate) {
      this.spr_u2020__u2157_/* $VF was: spr†⅗ */(2, tristate);
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public void spr_u2554__u253A_/* $VF was: spr╔┺ */(ISlideComponent islidecomponent) {
      this.spr_uFEFF__u2014_ = islidecomponent;
      this.spr_u203B_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(islidecomponent, TextParagraphProperties.class);
   }

   public String getBookmarkId() {
      return this.spr_u2013_;
   }

   public void spr_u233C__u2156_/* $VF was: spr⌼⅖ */(TextFont textfont) {
      this.spr_u203C_ = textfont;
   }

   public void setSymbolFont(TextFont textfont) {
      this.spr_u2023_ = textfont;
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public void setFontHeight(float f) {
      this.spr_u201C_ = spraqaa.spr_u3027__u253A_/* $VF was: spr〧┺ */(f, 1.0F, 4000.0F);
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public void spr_u2586__u2155_/* $VF was: spr▆⅕ */(PortionFormatEx portionformatex1) {
      if (this.spr_u2031_ == null && this.spr_u2030_ == null && this.spr_u2122_ == null && this.spr_u2023_ == null) {
         this.spr_u2031_ = portionformatex1.spr_u2031_;
         this.spr_u2030_ = portionformatex1.spr_u2030_;
         this.spr_u2122_ = portionformatex1.spr_u2122_;
         this.spr_u2023_ = portionformatex1.spr_u2023_;
      }

      if (portionformatex1.getLatinFont() != null) {
         this.spr_u2031_ = portionformatex1.getLatinFont();
      }

      if (!this.spr_u2021_.spr_u2582__u3027_/* $VF was: spr▂〧 */()) {
         this.spr_u2021_.spr_u232C__u3028_/* $VF was: spr⌬〨 */(portionformatex1.spr_u2021_);
      }

      if (!this.spr_u2042_.spr_u2582__u3027_/* $VF was: spr▂〧 */()) {
         this.spr_u2042_.spr_u232C__u3028_/* $VF was: spr⌬〨 */(portionformatex1.spr_u2042_);
      }

      if (this.spr_u2026_.getFillType() == FillFormatType.UN_DEFINED) {
         this.spr_u2026_.spr_u2589__u2539_/* $VF was: spr▉┹ */(portionformatex1.spr_u2026_);
      }

      if (this.spr_u2019_.getFillType() == FillFormatType.UN_DEFINED) {
         this.spr_u2019_.spr_u2589__u2539_/* $VF was: spr▉┹ */(portionformatex1.spr_u2019_);
      }

      if (this.spr_u2022_.spr_u2522__u2547_/* $VF was: spr┢╇ */() == sprgfr.spr_u2018_) {
         this.spr_u2022_.spr_u25A4__u2547_/* $VF was: spr▤╇ */(portionformatex1.spr_u2022_);
      }

      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = portionformatex1.spr_u201D_;
      }

      if (this.spr_u00AE_ == null) {
         this.spr_u00AE_ = portionformatex1.spr_u00AE_;
      }

      if (!Float.isNaN(portionformatex1.spr_u201C_)) {
         this.spr_u201C_ = portionformatex1.spr_u201C_;
      }

      if (!ColorFormat.spr_u251A__u2547_/* $VF was: spr┚╇ */(
         portionformatex1.getFill().getSolidColor().spr_u2121__u2539_/* $VF was: spr℡┹ */(),
         sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("A}R}R}R"))
      )) {
         this.getFill().getSolidColor().setColor(portionformatex1.getFill().getSolidColor().getColor());
      }

      if (Float.isNaN(this.spr_u201C_)) {
         this.spr_u201C_ = portionformatex1.spr_u201C_;
      }

      if (Float.isNaN(this.spr_u2018_)) {
         this.spr_u2018_ = portionformatex1.spr_u2018_;
      }

      if (Float.isNaN(this.spr_u2046_)) {
         this.spr_u2046_ = portionformatex1.spr_u2046_;
      }

      if (Float.isNaN(this.spr_u00A9_)) {
         this.spr_u00A9_ = portionformatex1.spr_u00A9_;
      }

      if (this.spr_u00A7_ == null) {
         this.spr_u00A7_ = portionformatex1.spr_u00A7_;
      }

      if (this.spr_uFE3C_ == null) {
         this.spr_uFE3C_ = portionformatex1.spr_uFE3C_;
      }

      if (this.spr_u2013_ == null) {
         this.spr_u2013_ = portionformatex1.spr_u2013_;
      }

      if (this.isBold() == TriState.NULL) {
         this.isBold(portionformatex1.isBold());
      }

      if (this.isItalic() == TriState.NULL) {
         this.isItalic(portionformatex1.isItalic());
      }

      if (this.getKumimoji() == TriState.NULL) {
         this.setKumimoji(portionformatex1.getKumimoji());
      }

      if (this.getNormaliseHeight() == TriState.NULL) {
         this.setNormaliseHeight(portionformatex1.getNormaliseHeight());
      }

      if (this.getNoProofing() == TriState.NULL) {
         this.setNoProofing(portionformatex1.getNoProofing());
      }

      if (this.getTextUnderlineType() == TextUnderlineType.UN_DEFINED) {
         this.setTextUnderlineType(portionformatex1.getTextUnderlineType());
      }

      if (this.getTextCapType() == TextCapType.UN_DEFINED) {
         this.setTextCapType(portionformatex1.getTextCapType());
      }

      if (this.getTextStrikethroughType() == TextStrikethroughType.UN_DEFINED) {
         this.setTextStrikethroughType(portionformatex1.getTextStrikethroughType());
      }

      this.setSmartTagClean(portionformatex1.getSmartTagClean());
      if (this.spr_u2154__u2156_/* $VF was: spr⅔⅖ */() == TriState.NULL) {
         this.spr_u2501__u2156_/* $VF was: spr━⅖ */(portionformatex1.spr_u2154__u2156_/* $VF was: spr⅔⅖ */());
      }

      if (this.spr_u2506__u2156_/* $VF was: spr┆⅖ */() == TriState.NULL) {
         this.spr_u2121__u2156_/* $VF was: spr℡⅖ */(portionformatex1.spr_u2506__u2156_/* $VF was: spr┆⅖ */());
      }

      if (portionformatex1.spr_u2046__u2157_/* $VF was: spr⁆⅗ */()) {
         this.spr_u2153__u2156_/* $VF was: spr⅓⅖ */(true);
      }
   }

   public void setTextCapType(TextCapType textcaptype) {
      int i = -98305;
      this.spr_u00AC_ &= i;
      this.spr_u00AC_ = this.spr_u00AC_ | textcaptype.getValue() + 1 << 15;
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public void setMouseOver(ClickHyperlink clickhyperlink) {
      this.spr_u00AE_ = clickhyperlink;
   }

   public TextFont getSymbolFont() {
      return this.spr_u2023_;
   }

   public void setKumimoji(TriState tristate) {
      this.spr_u2020__u2157_/* $VF was: spr†⅗ */(4, tristate);
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public PortionFormatEx spr_u2542__u2156_/* $VF was: spr╂⅖ */(PortionFormatEx portionformatex1) throws Exception {
      PortionFormatEx portionformatex2 = new PortionFormatEx(portionformatex1);
      this.spr_u253A__u2156_/* $VF was: spr┺⅖ */(portionformatex2);
      return portionformatex2;
   }

   public TextFont getComplexScriptFont() {
      return this.spr_u2122_;
   }

   public void setTextUnderlineType(TextUnderlineType textunderlinetype) {
      int i = -31745;
      this.spr_u00AC_ &= i;
      this.spr_u00AC_ = this.spr_u00AC_ | textunderlinetype.getValue() + 1 << 10;
   }

   public boolean getSmartTagClean() {
      int i = 524288;
      return (this.spr_u00AC_ & i) != 0;
   }

   @Override
   public Presentation getPresentation() {
      try {
         return this.spr_u222F__u2026_/* $VF was: spr∯… */() != null ? this.spr_u222F__u2026_/* $VF was: spr∯… */().getPresentation() : null;
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   public void setLanguage(String s) {
      if (s != null && s.length() == 0) {
         s = null;
      }

      this.spr_u00A7_ = s;
   }

   public TextUnderlineType getTextUnderlineType() {
      long i = 31744L;
      return TextUnderlineType.getTextUnderlineTypeFromValue(((this.spr_u00AC_ & i & 4294967295L) >> 10) - 1L);
   }

   public void spr_u253A__u2156_/* $VF was: spr┺⅖ */(PortionFormatEx portionformatex1) {
      if (this.spr_u2031_ != null) {
         portionformatex1.spr_u2031_ = this.spr_u2031_;
      }

      if (this.spr_u2030_ != null) {
         portionformatex1.spr_u2030_ = this.spr_u2030_;
      }

      if (this.spr_u2122_ != null) {
         portionformatex1.spr_u2122_ = this.spr_u2122_;
      }

      if (this.spr_u2023_ != null) {
         portionformatex1.spr_u2023_ = this.spr_u2023_;
      }

      if (this.spr_u2021_.spr_u2582__u3027_/* $VF was: spr▂〧 */()) {
         portionformatex1.spr_u2021_.spr_u232C__u3028_/* $VF was: spr⌬〨 */(this.spr_u2021_);
      }

      if (this.spr_u2042_.spr_u2582__u3027_/* $VF was: spr▂〧 */()) {
         portionformatex1.spr_u2042_.spr_u232C__u3028_/* $VF was: spr⌬〨 */(this.spr_u2042_);
      }

      if (this.spr_u2026_.getFillType() != FillFormatType.UN_DEFINED) {
         portionformatex1.spr_u2026_.spr_u2589__u2539_/* $VF was: spr▉┹ */(this.spr_u2026_);
      }

      if (this.spr_u2019_.getFillType() != FillFormatType.UN_DEFINED) {
         portionformatex1.spr_u2019_.spr_u2589__u2539_/* $VF was: spr▉┹ */(this.spr_u2019_);
      }

      if (this.spr_u2022_.spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
         portionformatex1.spr_u2022_.spr_u25A4__u2547_/* $VF was: spr▤╇ */(this.spr_u2022_);
      }

      if (this.spr_u201D_ != null) {
         portionformatex1.spr_u201D_ = this.spr_u201D_;
      }

      if (this.spr_u00AE_ != null) {
         portionformatex1.spr_u00AE_ = this.spr_u00AE_;
      }

      if (!Float.isNaN(this.spr_u201C_)) {
         portionformatex1.spr_u201C_ = this.spr_u201C_;
      }

      if (!Float.isNaN(this.spr_u2018_)) {
         portionformatex1.spr_u2018_ = this.spr_u2018_;
      }

      if (!Float.isNaN(this.spr_u2046_)) {
         portionformatex1.spr_u2046_ = this.spr_u2046_;
      }

      if (!Float.isNaN(this.spr_u00A9_)) {
         portionformatex1.spr_u00A9_ = this.spr_u00A9_;
      }

      if (this.spr_u00A7_ != null) {
         portionformatex1.spr_u00A7_ = this.spr_u00A7_;
      }

      if (this.spr_uFE3C_ != null) {
         portionformatex1.spr_uFE3C_ = this.spr_uFE3C_;
      }

      if (this.spr_u2013_ != null) {
         portionformatex1.spr_u2013_ = this.spr_u2013_;
      }

      if (this.isBold() != TriState.NULL) {
         portionformatex1.isBold(this.isBold());
      }

      if (this.isItalic() != TriState.NULL) {
         portionformatex1.isItalic(this.isItalic());
      }

      if (this.getKumimoji() != TriState.NULL) {
         portionformatex1.setKumimoji(this.getKumimoji());
      }

      if (this.getNormaliseHeight() != TriState.NULL) {
         portionformatex1.setNormaliseHeight(this.getNormaliseHeight());
      }

      if (this.getNoProofing() != TriState.NULL) {
         portionformatex1.setNoProofing(this.getNoProofing());
      }

      if (this.getTextUnderlineType() != TextUnderlineType.UN_DEFINED) {
         portionformatex1.setTextUnderlineType(this.getTextUnderlineType());
      }

      if (this.getTextCapType() != TextCapType.UN_DEFINED) {
         portionformatex1.setTextCapType(this.getTextCapType());
      }

      if (this.getTextStrikethroughType() != TextStrikethroughType.UN_DEFINED) {
         portionformatex1.setTextStrikethroughType(this.getTextStrikethroughType());
      }

      portionformatex1.setSmartTagClean(this.getSmartTagClean());
      if (this.spr_u2154__u2156_/* $VF was: spr⅔⅖ */() != TriState.NULL) {
         portionformatex1.spr_u2501__u2156_/* $VF was: spr━⅖ */(this.spr_u2154__u2156_/* $VF was: spr⅔⅖ */());
      }

      if (this.spr_u2506__u2156_/* $VF was: spr┆⅖ */() != TriState.NULL) {
         portionformatex1.spr_u2121__u2156_/* $VF was: spr℡⅖ */(this.spr_u2506__u2156_/* $VF was: spr┆⅖ */());
      }

      if (this.spr_u2046__u2157_/* $VF was: spr⁆⅗ */()) {
         portionformatex1.spr_u2153__u2156_/* $VF was: spr⅓⅖ */(true);
      }

      if (this.spr_uFE3B_ != null && this.spr_uFE3B_.getOuterShadowEffect() != null) {
         portionformatex1.spr_uFE3B_.setOuterShadowEffect(this.spr_uFE3B_.getOuterShadowEffect());
         portionformatex1.spr_uFE3B_.spr_u2026_ = true;
      }
   }

   public ColorFormat getHighlightColor() {
      return this.spr_u2022_;
   }

   public boolean spr_u2046__u2157_/* $VF was: spr⁆⅗ */() {
      int i = 16777216;
      return (this.spr_u00AC_ & i) != 0;
   }

   public float getFontMinSize() {
      return this.spr_u2018_;
   }

   public TriState isBold() {
      return this.spr_u258A__u2155_/* $VF was: spr▊⅕ */(0);
   }

   public TextLineFormat getUnderlineFormat() {
      return this.spr_u2042_;
   }

   public void spr_u2444__u2156_/* $VF was: spr⑄⅖ */(PortionFormatEx portionformatex1, PortionFormatEx portionformatex2) throws Exception {
      PortionFormatEx portionformatex3;
      label334: {
         if (this.spr_u2031_ == null) {
            if (portionformatex1.spr_u2031_ != null) {
               portionformatex3 = this;
               this.spr_u2031_ = portionformatex1.spr_u2031_;
               break label334;
            }

            if (portionformatex2.spr_u2031_ != null) {
               this.spr_u2031_ = TextFont.spr_u2031_;
            }
         }

         portionformatex3 = this;
      }

      label328: {
         if (portionformatex3.spr_u2030_ == null) {
            if (portionformatex1.spr_u2030_ != null) {
               portionformatex3 = this;
               this.spr_u2030_ = portionformatex1.spr_u2030_;
               break label328;
            }

            if (portionformatex2.spr_u2030_ != null) {
               this.spr_u2030_ = TextFont.spr_u2031_;
            }
         }

         portionformatex3 = this;
      }

      label322: {
         if (portionformatex3.spr_u2122_ == null) {
            if (portionformatex1.spr_u2122_ != null) {
               portionformatex3 = this;
               this.spr_u2122_ = portionformatex1.spr_u2122_;
               break label322;
            }

            if (portionformatex2.spr_u2122_ != null) {
               this.spr_u2122_ = TextFont.spr_u2031_;
            }
         }

         portionformatex3 = this;
      }

      label316: {
         if (portionformatex3.spr_u2023_ == null) {
            if (portionformatex1.spr_u2023_ != null) {
               portionformatex3 = this;
               this.spr_u2023_ = portionformatex1.spr_u2023_;
               break label316;
            }

            if (portionformatex2.spr_u2023_ != null) {
               this.spr_u2023_ = TextFont.spr_u2031_;
            }
         }

         portionformatex3 = this;
      }

      label310: {
         if (!portionformatex3.spr_u2021_.spr_u2582__u3027_/* $VF was: spr▂〧 */()) {
            if (portionformatex1.spr_u2021_.spr_u2582__u3027_/* $VF was: spr▂〧 */()) {
               portionformatex3 = this;
               this.spr_u2021_.spr_u232C__u3028_/* $VF was: spr⌬〨 */(portionformatex1.spr_u2021_);
               break label310;
            }

            if (portionformatex2.spr_u2021_.spr_u2582__u3027_/* $VF was: spr▂〧 */()) {
               this.spr_u2021_.getFillFormat().setFillType(FillFormatType.NONE);
            }
         }

         portionformatex3 = this;
      }

      label304: {
         if (!portionformatex3.spr_u2042_.spr_u2582__u3027_/* $VF was: spr▂〧 */()) {
            if (portionformatex1.spr_u2042_.spr_u2582__u3027_/* $VF was: spr▂〧 */()) {
               portionformatex3 = this;
               this.spr_u2042_.spr_u232C__u3028_/* $VF was: spr⌬〨 */(portionformatex1.spr_u2042_);
               break label304;
            }

            if (portionformatex2.spr_u2042_.spr_u2582__u3027_/* $VF was: spr▂〧 */()) {
               this.spr_u2042_.getFillFormat().setFillType(FillFormatType.NONE);
            }
         }

         portionformatex3 = this;
      }

      label298: {
         if (portionformatex3.spr_u2026_.getFillType() == FillFormatType.UN_DEFINED) {
            if (portionformatex1.spr_u2026_.getFillType() != FillFormatType.UN_DEFINED) {
               portionformatex3 = this;
               this.spr_u2026_.spr_u2589__u2539_/* $VF was: spr▉┹ */(portionformatex1.spr_u2026_);
               break label298;
            }

            if (portionformatex2.spr_u2026_.getFillType() != FillFormatType.UN_DEFINED) {
               this.spr_u2026_.setFillType(FillFormatType.SOLID);
               this.spr_u2026_.getSolidColor().setSchemeColor(SchemeColor.STYLE_COLOR);
            }
         }

         portionformatex3 = this;
      }

      label292: {
         if (portionformatex3.spr_u2019_.getFillType() == FillFormatType.UN_DEFINED) {
            if (portionformatex1.spr_u2019_.getFillType() != FillFormatType.UN_DEFINED) {
               portionformatex3 = this;
               this.spr_u2019_.spr_u2589__u2539_/* $VF was: spr▉┹ */(portionformatex1.spr_u2019_);
               break label292;
            }

            if (portionformatex2.spr_u2019_.getFillType() != FillFormatType.UN_DEFINED) {
               this.spr_u2026_.setFillType(FillFormatType.SOLID);
               this.spr_u2026_.getSolidColor().setSchemeColor(SchemeColor.STYLE_COLOR);
            }
         }

         portionformatex3 = this;
      }

      label286: {
         if (portionformatex3.spr_u2022_.spr_u2522__u2547_/* $VF was: spr┢╇ */() == sprgfr.spr_u2018_) {
            if (portionformatex1.spr_u2022_.spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
               portionformatex3 = this;
               this.spr_u2022_.spr_u25A4__u2547_/* $VF was: spr▤╇ */(portionformatex1.spr_u2022_);
               break label286;
            }

            if (portionformatex2.spr_u2022_.spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
               this.spr_u2022_.setKnownColor(KnownColors.WHITE);
            }
         }

         portionformatex3 = this;
      }

      if (portionformatex3.spr_u201D_ == null && !ClickHyperlink.op_Equality(portionformatex1.spr_u201D_, this.spr_u201D_)) {
         this.spr_u201D_ = portionformatex1.spr_u201D_;
      }

      if (this.spr_u00AE_ == null && portionformatex1.spr_u201D_ != null) {
         this.spr_u201D_ = portionformatex1.spr_u201D_;
      }

      label277: {
         if (Float.isNaN(this.spr_u201C_)) {
            if (!Float.isNaN(portionformatex1.spr_u201C_)) {
               portionformatex3 = this;
               this.spr_u201C_ = portionformatex1.spr_u201C_;
               break label277;
            }

            if (!Float.isNaN(portionformatex2.spr_u201C_)) {
               this.spr_u201C_ = 18.0F;
            }
         }

         portionformatex3 = this;
      }

      label271: {
         if (Float.isNaN(portionformatex3.spr_u2018_)) {
            if (!Float.isNaN(portionformatex1.spr_u2018_)) {
               portionformatex3 = this;
               this.spr_u2018_ = portionformatex1.spr_u2018_;
               break label271;
            }

            if (!Float.isNaN(portionformatex2.spr_u2018_)) {
               this.spr_u2018_ = 12.0F;
            }
         }

         portionformatex3 = this;
      }

      label265: {
         if (Float.isNaN(portionformatex3.spr_u2046_)) {
            if (!Float.isNaN(portionformatex1.spr_u2046_)) {
               portionformatex3 = this;
               this.spr_u2046_ = portionformatex1.spr_u2046_;
               break label265;
            }

            if (!Float.isNaN(portionformatex2.spr_u2046_)) {
               this.spr_u2046_ = 0.0F;
            }
         }

         portionformatex3 = this;
      }

      label259: {
         if (Float.isNaN(portionformatex3.spr_u00A9_)) {
            if (!Float.isNaN(portionformatex1.spr_u00A9_)) {
               portionformatex3 = this;
               this.spr_u00A9_ = portionformatex1.spr_u00A9_;
               break label259;
            }

            if (!Float.isNaN(portionformatex2.spr_u00A9_)) {
               this.spr_u00A9_ = 0.0F;
            }
         }

         portionformatex3 = this;
      }

      if (portionformatex3.spr_u00A7_ == null && portionformatex1.spr_u00A7_ != null) {
         this.spr_u00A7_ = portionformatex1.spr_u00A7_;
      }

      if (this.spr_uFE3C_ == null && portionformatex1.spr_uFE3C_ != null) {
         this.spr_uFE3C_ = portionformatex1.spr_uFE3C_;
      }

      if (this.spr_u2013_ == null && portionformatex1.spr_u2013_ != null) {
         this.spr_u2013_ = portionformatex1.spr_u2013_;
      }

      label249: {
         if (this.isBold() == TriState.NULL) {
            if (portionformatex1.isBold() != TriState.NULL) {
               portionformatex3 = this;
               this.isBold(portionformatex1.isBold());
               break label249;
            }

            if (portionformatex2.isBold() != TriState.NULL) {
               this.isBold(TriState.FALSE);
            }
         }

         portionformatex3 = this;
      }

      label243: {
         if (portionformatex3.isItalic() == TriState.NULL) {
            if (portionformatex1.isItalic() != TriState.NULL) {
               portionformatex3 = this;
               this.isItalic(portionformatex1.isItalic());
               break label243;
            }

            if (portionformatex2.isItalic() != TriState.NULL) {
               this.isItalic(TriState.FALSE);
            }
         }

         portionformatex3 = this;
      }

      label237: {
         if (portionformatex3.getKumimoji() == TriState.NULL) {
            if (portionformatex1.getKumimoji() != TriState.NULL) {
               portionformatex3 = this;
               this.setKumimoji(portionformatex1.getKumimoji());
               break label237;
            }

            if (portionformatex2.getKumimoji() != TriState.NULL) {
               this.setKumimoji(TriState.FALSE);
            }
         }

         portionformatex3 = this;
      }

      label231: {
         if (portionformatex3.getNormaliseHeight() == TriState.NULL) {
            if (portionformatex1.getNormaliseHeight() != TriState.NULL) {
               portionformatex3 = this;
               this.setNormaliseHeight(portionformatex1.getNormaliseHeight());
               break label231;
            }

            if (portionformatex2.getNormaliseHeight() != TriState.NULL) {
               this.setNormaliseHeight(TriState.FALSE);
            }
         }

         portionformatex3 = this;
      }

      label225: {
         if (portionformatex3.getNoProofing() == TriState.NULL) {
            if (portionformatex1.getNormaliseHeight() != TriState.NULL) {
               portionformatex3 = this;
               this.setNormaliseHeight(portionformatex1.getNormaliseHeight());
               break label225;
            }

            if (portionformatex2.getNormaliseHeight() != TriState.NULL) {
               this.setNormaliseHeight(TriState.FALSE);
            }
         }

         portionformatex3 = this;
      }

      label219: {
         if (portionformatex3.getTextUnderlineType() == TextUnderlineType.UN_DEFINED) {
            if (portionformatex1.getTextUnderlineType() != TextUnderlineType.UN_DEFINED) {
               portionformatex3 = this;
               this.setTextUnderlineType(portionformatex1.getTextUnderlineType());
               break label219;
            }

            if (portionformatex2.getTextUnderlineType() != TextUnderlineType.UN_DEFINED) {
               this.setTextUnderlineType(TextUnderlineType.NONE);
            }
         }

         portionformatex3 = this;
      }

      label213: {
         if (portionformatex3.getTextCapType() == TextCapType.UN_DEFINED) {
            if (portionformatex1.getTextCapType() != TextCapType.UN_DEFINED) {
               portionformatex3 = this;
               this.setTextCapType(portionformatex1.getTextCapType());
               break label213;
            }

            if (portionformatex2.getTextCapType() != TextCapType.UN_DEFINED) {
               this.setTextCapType(TextCapType.NONE);
            }
         }

         portionformatex3 = this;
      }

      label207: {
         if (portionformatex3.getTextStrikethroughType() == TextStrikethroughType.UN_DEFINED) {
            if (portionformatex1.getTextStrikethroughType() != TextStrikethroughType.UN_DEFINED) {
               portionformatex3 = this;
               this.setTextStrikethroughType(portionformatex1.getTextStrikethroughType());
               break label207;
            }

            if (portionformatex2.getTextStrikethroughType() != TextStrikethroughType.UN_DEFINED) {
               this.setTextStrikethroughType(TextStrikethroughType.NONE);
            }
         }

         portionformatex3 = this;
      }

      label201: {
         portionformatex3.setSmartTagClean(this.getSmartTagClean() | portionformatex1.getSmartTagClean());
         if (this.spr_u2154__u2156_/* $VF was: spr⅔⅖ */() == TriState.NULL) {
            if (portionformatex1.spr_u2154__u2156_/* $VF was: spr⅔⅖ */() != TriState.NULL) {
               portionformatex3 = this;
               this.spr_u2501__u2156_/* $VF was: spr━⅖ */(portionformatex1.spr_u2154__u2156_/* $VF was: spr⅔⅖ */());
               break label201;
            }

            if (portionformatex2.spr_u2154__u2156_/* $VF was: spr⅔⅖ */() != TriState.NULL) {
               this.spr_u2501__u2156_/* $VF was: spr━⅖ */(TriState.FALSE);
            }
         }

         portionformatex3 = this;
      }

      label195: {
         if (portionformatex3.spr_u2506__u2156_/* $VF was: spr┆⅖ */() == TriState.NULL) {
            if (portionformatex1.spr_u2506__u2156_/* $VF was: spr┆⅖ */() != TriState.NULL) {
               portionformatex3 = this;
               this.spr_u2121__u2156_/* $VF was: spr℡⅖ */(portionformatex1.spr_u2506__u2156_/* $VF was: spr┆⅖ */());
               break label195;
            }

            if (portionformatex2.spr_u2506__u2156_/* $VF was: spr┆⅖ */() != TriState.NULL) {
               this.spr_u2121__u2156_/* $VF was: spr℡⅖ */(TriState.FALSE);
            }
         }

         portionformatex3 = this;
      }

      portionformatex3.spr_u2153__u2156_/* $VF was: spr⅓⅖ */(this.spr_u2046__u2157_/* $VF was: spr⁆⅗ */() | portionformatex1.spr_u2046__u2157_/* $VF was: spr⁆⅗ */());
   }

   public FillFormat getFill() {
      return this.spr_u2026_;
   }


   private TriState spr_u258A__u2155_/* $VF was: spr▊⅕ */(int bitShift) {
      long a = 3 << bitShift;
      return TriState.getTriStateFromValue(((this.spr_u00AC_ & a & 4294967295L) >> bitShift) - 1L);
   }

   private void spr_u2020__u2157_/* $VF was: spr†⅗ */(int bitShift, TriState value) {
      int a = ~(3 << bitShift);
      this.spr_u00AC_ &= a;
      this.spr_u00AC_ = this.spr_u00AC_ | value.getValue() + 1 << bitShift;
   }
}
