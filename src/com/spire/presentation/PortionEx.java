package com.spire.presentation;

import com.spire.presentation.drawing.ColorType;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.GlowEffect;
import com.spire.presentation.packages.sprbaca;
import com.spire.presentation.packages.sprbhz;
import com.spire.presentation.packages.sprcjz;
import com.spire.presentation.packages.sprcqq;
import com.spire.presentation.packages.sprdgz;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfoz;
import com.spire.presentation.packages.sprmmz;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprnwba;
import com.spire.presentation.packages.sprodr;
import com.spire.presentation.packages.sprofz;
import com.spire.presentation.packages.sprokz;
import com.spire.presentation.packages.sprpaia;
import com.spire.presentation.packages.sprpmz;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrbca;
import com.spire.presentation.packages.sprsgz;
import com.spire.presentation.packages.sprvfja;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprxjy;
import com.spire.presentation.packages.sprxrc;
import com.spire.presentation.packages.sprzjca;
import com.spire.presentation.packages.sprzlz;
import com.spire.presentation.packages.sprzmz;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;

public final class PortionEx extends TextCharacterProperties implements ISlideComponent {
   private WeakReference spr_u201C_;
   private boolean spr_u2018_;
   public String spr_u2020_;
   private sprzjca spr_u2026_;
   public String spr_u203C_ = "";
   public ParagraphEx spr_u201D_;
   public Field spr_u2031_ = null;

   public void spr_u2523__u3180_/* $VF was: spr┣ㆀ */(String s) {
      this.spr_u203C_ = s;
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public String getText() {
      return this.spr_u2531__u3180_/* $VF was: spr┱ㆀ */();
   }

   @Override
   public PortionFormatEx getFormat() {
      return super.spr_u2031_;
   }

   public PortionEx(PortionEx portionex1) throws Exception {
      super(portionex1);
      this.spr_u201D_ = null;
      this.spr_u2018_ = false;
      this.spr_u2020_ = "";
      super.spr_u2031_.spr_u2554__u253A_/* $VF was: spr╔┺ */(this);
      this.spr_u203C_ = portionex1.spr_u203C_;
      this.spr_u2020_ = portionex1.spr_u2020_;
      if (portionex1.spr_u251E__u2156_/* $VF was: spr┞⅖ */()) {
         this.spr_u2031_ = new Field(portionex1.spr_u2031_);
      }
   }

   @Override
   public Presentation getPresentation() {
      try {
         return this.spr_u201D_ != null ? this.spr_u201D_.getPresentation() : null;
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   public boolean spr_u25A1__u2156_/* $VF was: spr□⅖ */() {
      return this.spr_u2018_;
   }

   public PortionEx(PortionFormatEx portionformatex, String s) throws Exception {
      this();
      this.spr_u203C_ = s;
      super.spr_u2031_.spr_u2242__u2156_/* $VF was: spr≂⅖ */(portionformatex);
   }

   public void spr_u251F__u2156_/* $VF was: spr┟⅖ */(Field field) {
      this.spr_u2031_ = field;
   }

   public void setText(String s) {
      this.spr_u2523__u3180_/* $VF was: spr┣ㆀ */(s);
   }

   public ParagraphEx getParagraph() {
      return this.spr_u201D_;
   }

   public PortionFormatEx getDisplayFormat() throws Exception {
      PortionFormatEx portionformatex = new PortionFormatEx();
      if (super.spr_u2031_ != null) {
         portionformatex.spr_u2242__u2156_/* $VF was: spr≂⅖ */(super.spr_u2031_);
      }

      TextParagraphProperties[] a = this.spr_u201D_.spr_u2594__u2156_/* $VF was: spr▔⅖ */().spr_u201C_.getTextStyleCache();
      this.getParagraph()
         .spr_u25A5__u2155_/* $VF was: spr▥⅕ */(
            a[this.getParagraph().getDepth()],
            this.getParagraph().getSlide().spr_u222F__u2026_/* $VF was: spr∯… */(),
            this.getParagraph().getSlide().spr_u222F__u2026_/* $VF was: spr∯… */().spr_u250A__u3181_/* $VF was: spr┊ㆁ */().size()
         );
      PortionFormatEx ax = ((ParagraphPropertiesEx)new ParagraphEx(a[this.getParagraph().getDepth()])).spr_u201D_.spr_u00B6_;
      if (portionformatex.isItalic().getValue() == -1) {
         portionformatex.isItalic(ax.isItalic());
      }

      if (portionformatex.isBold().getValue() == -1) {
         portionformatex.isBold(ax.isBold());
      }

      if (portionformatex.spr_u2031_ == null) {
         portionformatex.spr_u2031_ = ax.spr_u2031_;
      }

      if (portionformatex.getEastAsianFont() == null) {
         portionformatex.setEastAsianFont(ax.getEastAsianFont());
      }

      if (portionformatex.spr_u2122_ == null) {
         portionformatex.spr_u2122_ = ax.spr_u2122_;
      }

      if (portionformatex.spr_u2023_ == null) {
         portionformatex.spr_u2023_ = ax.spr_u2023_;
      }

      if (Double.isNaN(portionformatex.spr_u201C_)) {
         portionformatex.spr_u201C_ = ax.spr_u201C_;
      }

      GlowEffect gloweffect = portionformatex.getEffectDag().getGlowEffect();
      ActiveSlide activeslide = this.getSlide();
      if (gloweffect != null && activeslide != null && gloweffect.getColorFormat().getColorType() == ColorType.SCHEME) {
         sprodr axx = gloweffect.getColorFormat().spr_u2528__u2557_/* $VF was: spr┨╗ */(activeslide, new sprodr(sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */()));
         gloweffect.getColorFormat().setColorType(ColorType.RGB);
         gloweffect.getColorFormat().spr_u25A9__u00A7_/* $VF was: spr▩§ */(axx.spr_u224C__u00B6_/* $VF was: spr≌¶ */());
      }

      return portionformatex;
   }

   public PortionEx spr_u2542__u2156_/* $VF was: spr╂⅖ */(PortionFormatEx portionformatex) {
      PortionEx portionex1 = null;

      PortionEx portionex2;
      label18: {
         try {
            portionex1 = new PortionEx(portionformatex);
         } catch (Exception exception) {
            portionex2 = this;
            exception.printStackTrace();
            break label18;
         }

         portionex2 = this;
      }

      portionex2.getFormat().spr_u253A__u2156_/* $VF was: spr┺⅖ */(portionex1.getFormat());
      portionex1.spr_u203C_ = this.spr_u203C_;
      if (this.spr_u2031_ != null) {
         portionex1.spr_u2031_ = new Field(this.spr_u2031_);
      }

      return portionex1;
   }

   public sprzjca spr_u2583__u2156_/* $VF was: spr▃⅖ */() {
      if (this.spr_u201D_ == null) {
         if (this.spr_u2026_ == null) {
            this.spr_u2026_ = new sprzjca(super.spr_u2031_, null, sprodr.spr_u201D_);
         }

         return this.spr_u2026_;
      } else {
         ActiveSlide activeslide = null;
         sprodr sprodr = null;
         ActiveSlide[] aactiveslide1 = new ActiveSlide[1];
         boolean flag = true;
         aactiveslide1[0] = activeslide;
         ActiveSlide[] aactiveslide = aactiveslide1;
         sprodr[] asprodr1 = new sprodr[1];
         flag = true;
         asprodr1[0] = sprodr;
         sprodr[] asprodr = asprodr1;
         TextParagraphProperties textparagraphproperties = this.spr_u201D_.spr_u2515__u2156_/* $VF was: spr┕⅖ */(aactiveslide, asprodr);
         activeslide = aactiveslide[0];
         sprodr = asprodr[0];
         if (this.spr_u2026_ == null || this.spr_u201C_ == null || this.spr_u201C_.get() != textparagraphproperties) {
            this.spr_u2026_ = new sprzjca(textparagraphproperties.getDefaultTextRangeProperties(), activeslide, sprodr);
            this.spr_u2026_.spr_u222F__u2156_/* $VF was: spr∯⅖ */(super.spr_u2031_, activeslide, sprodr);
            this.spr_u201C_ = new WeakReference<>(textparagraphproperties);
         }

         return this.spr_u2026_;
      }
   }

   @Override
   public ActiveSlide getSlide() {
      try {
         return this.spr_u201D_ != null ? this.spr_u201D_.getSlide() : null;
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   public String spr_u2531__u3180_/* $VF was: spr┱ㆀ */() {
      Field a;
      if (this.spr_u251E__u2156_/* $VF was: spr┞⅖ */() && (a = this.getField()).getType() != null) {
         if (sprxjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\rH\u0005D\u000fT\f").equals(a.getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */())) {
            sprnwba sprnwba = null;

            sprnwba sprnwbax;
            label47: {
               try {
                  sprnwba = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.getSlide(), sprnwba.class);
               } catch (Exception exception1) {
                  sprnwbax = sprnwba;
                  exception1.printStackTrace();
                  break label47;
               }

               sprnwbax = sprnwba;
            }

            if (sprnwbax != null) {
               sprrbca ax;
               if ((ax = sprnwba.spr_u222F__u2026_/* $VF was: spr∯… */()) != null && ax.spr_u2513__u2155_/* $VF was: spr┓⅕ */()) {
                  this.spr_u203C_ = Integer.toString(sprnwba.spr_u2553__u2153_/* $VF was: spr╓⅓ */());
               }
            } else {
               this.spr_u203C_ = "‹#›";
            }
         } else if (a.getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */().startsWith(sprxrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("[UKQK]RQ"))) {
            sprnwba sprnwba = null;

            try {
               try {
                  sprnwba = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.getSlide(), sprnwba.class);
               } catch (Exception exception) {
                  exception.printStackTrace();
               }
            } catch (sprcqq sprcqq) {
               sprcqq.printStackTrace();
            }

            sprrbca sprrbca;
            if (sprnwba != null && (sprrbca = sprnwba.spr_u222F__u2026_/* $VF was: spr∯… */()) != null && sprrbca.spr_u25CF__u2154_/* $VF was: spr●⅔ */()) {
               this.spr_u203C_ = sprbaca.spr_u2527__u2155_/* $VF was: spr┧⅕ */(
                  sprrbca.spr_u257F__u2154_/* $VF was: spr╿⅔ */(), this.spr_u2583__u2156_/* $VF was: spr▃⅖ */().spr_u2522__u3181_/* $VF was: spr┢ㆁ */(), a.getType()
               );
            }
         }
      }

      return this.spr_u203C_;
   }

   public PortionEx(String s) throws Exception {
      this();
      this.spr_u203C_ = s;
   }

   public void spr_u2511__u2156_/* $VF was: spr┑⅖ */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   public void addField(FieldType fieldtype) {
      this.spr_u2031_ = new Field(fieldtype);
   }

   public Field getField() {
      return this.spr_u2031_;
   }

   public void spr_u2156__u2155_/* $VF was: spr⅖⅕ */(sprcjz sprcjz, sprfoz sprfoz, sprmmz sprmmz) {
      sprzjca sprzjca = this.spr_u2583__u2156_/* $VF was: spr▃⅖ */();
      String s = "urn:oasis:names:tc:opendocument:xmlns:text:1.0";
      sprdgz sprdgz = null;

      sprfoz sprfozx;
      label59: {
         try {
            sprdgz = (sprdgz)sprmmz.spr_u25A1__u253B_/* $VF was: spr□┻ */("span", s);
         } catch (IllegalAccessException illegalaccessexception) {
            sprfozx = sprfoz;
            illegalaccessexception.printStackTrace();
            break label59;
         } catch (InvocationTargetException invocationtargetexception) {
            sprfozx = sprfoz;
            invocationtargetexception.printStackTrace();
            break label59;
         } catch (InstantiationException instantiationexception) {
            sprfozx = sprfoz;
            instantiationexception.printStackTrace();
            break label59;
         }

         sprfozx = sprfoz;
      }

      sprokz a = sprfozx.spr_u2518__u2592_/* $VF was: spr┘▒ */(new StringBuilder().insert(0, sprxjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("5")).append(sprcjz.spr_u203B_++).toString());
      a.spr_u252A__u2593_/* $VF was: spr┪▓ */(sprsgz.spr_u00A9_);
      sprdgz.spr_u2154__u2591_/* $VF was: spr⅔░ */(a);
      a.spr_u257E__u2592_/* $VF was: spr╾▒ */();
      sprdgz.spr_u2517__u253B_/* $VF was: spr┗┻ */(this.spr_u2531__u3180_/* $VF was: spr┱ㆀ */());
      a.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */().spr_u2506__u00AC_/* $VF was: spr┆¬ */(sprzjca.spr_u2021_);
      a.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */().spr_u2580__u2591_/* $VF was: spr▀░ */(sprzjca.spr_u2594__u2026_/* $VF was: spr▔… */().spr_u2553__u2539_/* $VF was: spr╓┹ */());
      if (sprzjca.spr_u2529__u2543_/* $VF was: spr┩╃ */() != null) {
         a.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */()
            .spr_u2444__u252C_/* $VF was: spr⑄┬ */(
               new StringBuilder()
                  .insert(0, sprxrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013"))
                  .append(sprzjca.spr_u2529__u2543_/* $VF was: spr┩╃ */().getFontName())
                  .append(sprxjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("F"))
                  .toString()
            );
      }

      if (sprzjca.spr_u203B__u2544_/* $VF was: spr※╄ */() != null) {
         try {
            try {
               a.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */()
                  .spr_u2517__u2591_/* $VF was: spr┗░ */(
                     new StringBuilder()
                        .insert(0, sprxrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013"))
                        .append(sprzjca.spr_u203B__u2544_/* $VF was: spr※╄ */().getFontName(((ParagraphPropertiesEx)this.spr_u201D_).spr_u2031_.getSlide().getTheme()))
                        .append(sprxjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("F"))
                        .toString()
                  );
            } catch (Exception exception) {
               exception.printStackTrace();
            }
         } catch (sprcqq sprcqq) {
            sprcqq.printStackTrace();
         }
      }

      if (sprzjca.spr_u2544__u2543_/* $VF was: spr╄╃ */() != null) {
         a.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */()
            .spr_u2507__u2591_/* $VF was: spr┇░ */(
               new StringBuilder()
                  .insert(0, sprxrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013"))
                  .append(sprzjca.spr_u2544__u2543_/* $VF was: spr╄╃ */().getFontName())
                  .append(sprxjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("F"))
                  .toString()
            );
      }

      if (sprzjca.spr_u2444__u3181_/* $VF was: spr⑄ㆁ */()) {
         a.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */().spr_u25A2__u2590_/* $VF was: spr▢▐ */("bold");
      }

      if (sprzjca.spr_u2550__u25A2_/* $VF was: spr═▢ */()) {
         a.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */().spr_u2026__u2592_/* $VF was: spr…▒ */(sprbhz.spr_u2018_);
      }

      if (sprzjca.spr_u2517__u25A2_/* $VF was: spr┗▢ */() != TextUnderlineType.NONE && sprzjca.spr_u2517__u25A2_/* $VF was: spr┗▢ */() != TextUnderlineType.UN_DEFINED) {
         a.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */().spr_u2242__u2591_/* $VF was: spr≂░ */(sprzlz.spr_u00AE_);
      }

      if (!Float.isNaN(sprzjca.spr_u258D__u2513_/* $VF was: spr▍┓ */()) && sprzjca.spr_u258D__u2513_/* $VF was: spr▍┓ */() != 0.0F) {
         sprpmz sprpmz = a.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */();
         String s1 = sprxrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u000fI\u001a\u0014\t\u0002\u0011\u0002\t\u0002\b\u0011");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = sprzjca.spr_u258D__u2513_/* $VF was: spr▍┓ */();
         sprpmz.spr_u25CD__u2591_/* $VF was: spr◍░ */(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject));
      }

      a.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */().spr_u2503__u2591_/* $VF was: spr┃░ */(false);
      a.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */().spr_u2545__u2591_/* $VF was: spr╅░ */(sprzlz.spr_u2018_);
      a.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */().spr_u2046__u2591_/* $VF was: spr⁆░ */(sprofz.spr_u2031_);
   }

   public void spr_u2550__u2156_/* $VF was: spr═⅖ */(sprokz sprokz) {
      if (sprokz.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */() != null) {
         if (!Double.isNaN(sprokz.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */().spr_u3004__u2013_/* $VF was: spr〄– */())) {
            this.getFormat().setFontHeight((float)sprokz.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */().spr_u3004__u2013_/* $VF was: spr〄– */());
         }

         if (sprmqja.spr_u250B__u233E__uFEFF__u2014_/* $VF was: spr┋⌾﻿— */(sprokz.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */().spr_u232E__u2515_/* $VF was: spr⌮┕ */(), sprmqja.spr_u2031_)) {
            this.getFill().setFillType(FillFormatType.SOLID);
            this.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprokz.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */().spr_u232E__u2515_/* $VF was: spr⌮┕ */());
         }

         if (!"".equals(sprokz.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */().spr_u25A2__u00A9_/* $VF was: spr▢© */())) {
            this.getFormat()
               .setLatinFont(new TextFont(sprokz.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */().spr_u25A2__u00A9_/* $VF was: spr▢© */().replace(sprxjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("F"), "")));
         }

         if (!"".equals(sprokz.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */().spr_u25A9__u2591_/* $VF was: spr▩░ */())) {
            this.getFormat()
               .setEastAsianFont(
                  new TextFont(sprokz.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */().spr_u25A9__u2591_/* $VF was: spr▩░ */().replace(sprxrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013"), ""))
               );
         }

         if (!"".equals(sprokz.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */().spr_u21AE__u2592_/* $VF was: spr↮▒ */())) {
            this.getFormat()
               .setComplexScriptFont(
                  new TextFont(sprokz.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */().spr_u21AE__u2592_/* $VF was: spr↮▒ */().replace(sprxjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("F"), ""))
               );
         }

         if (sprokz.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */().spr_u2444__u2591_/* $VF was: spr⑄░ */().indexOf("bold") > -1) {
            this.getFormat().isBold(TriState.TRUE);
         }

         if (sprokz.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */().spr_u2155__u00A9_/* $VF was: spr⅕© */() == sprbhz.spr_u2018_) {
            this.getFormat().isItalic(TriState.TRUE);
         }

         if (sprokz.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */().spr_u2589__u2591_/* $VF was: spr▉░ */() != sprzlz.spr_u2018_) {
            this.getFormat().setTextUnderlineType(TextUnderlineType.SINGLE);
         }

         if (!"".equals(sprokz.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */().spr_u215D__u2590_/* $VF was: spr⅝▐ */())) {
            String a = sprokz.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */().spr_u215D__u2590_/* $VF was: spr⅝▐ */();
            int ax = a.indexOf(37);
            this.getFormat()
               .setScriptDistance(
                  sprpaia.spr_u258C__u215A_/* $VF was: spr▌⅚ */(ax < 0 ? a : a.substring(0, 0 + ax), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */().spr_u2156__u322C__u20DD_/* $VF was: spr⅖㈬⃝ */())
               );
         }
      }
   }

   public void spr_u2578__u2156_/* $VF was: spr╸⅖ */(PortionEx portionex1) {
      super.spr_u2504__u2156_/* $VF was: spr┄⅖ */(portionex1);
      if (portionex1.spr_u251E__u2156_/* $VF was: spr┞⅖ */()) {
         this.spr_u2031_ = new Field(portionex1.spr_u2031_);
      }
   }

   public String spr_u2554__u2156_/* $VF was: spr╔⅖ */(sprrbca sprrbca, int i) {
      Field a;
      if (this.spr_u251E__u2156_/* $VF was: spr┞⅖ */() && (a = this.getField()).getType() != null) {
         if (sprxrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("LXVPZZJY").equals(a.getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */())) {
            if (sprrbca != null && sprrbca.spr_u2513__u2155_/* $VF was: spr┓⅕ */()) {
               if (i >= 0) {
                  return Integer.toString(i);
               }

               return "‹#›";
            }
         } else if (a.getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */().startsWith(sprxjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\u0000U\u0004U\bL\u0004"))
            && sprrbca != null
            && sprrbca.spr_u25CF__u2154_/* $VF was: spr●⅔ */()) {
            return sprbaca.spr_u2527__u2155_/* $VF was: spr┧⅕ */(
               sprrbca.spr_u257F__u2154_/* $VF was: spr╿⅔ */(), this.spr_u2583__u2156_/* $VF was: spr▃⅖ */().spr_u2522__u3181_/* $VF was: spr┢ㆁ */(), a.getType()
            );
         }
      }

      if (this.spr_u203C_.contains(sprxrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("ℝ︻"))) {
         this.spr_u203C_ = this.spr_u203C_.replace(sprxjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("℃\ufe6e"), sprxrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("№"));
      }

      return this.spr_u203C_;
   }

   public boolean spr_u251E__u2156_/* $VF was: spr┞⅖ */() {
      return this.spr_u2031_ != null;
   }

   public PortionEx(PortionFormatEx portionformatex) throws Exception {
      this();
      this.spr_u203C_ = "";
      super.spr_u2031_.spr_u2242__u2156_/* $VF was: spr≂⅖ */(portionformatex);
   }

   public void spr_u2595__u2155_/* $VF was: spr▕⅕ */(String s, sprwvn sprwvn, sprokz sprokz) {
      this.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */());
      this.getFill().setFillType(FillFormatType.SOLID);

      for (Object __recoveredObject491 : sprwvn) { sprzmz sprzmz = (sprzmz)__recoveredObject491;
         if ("style".equals(sprzmz.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            this.spr_u2550__u2156_/* $VF was: spr═⅖ */((sprokz)sprzmz);
         }
      }

      if (sprokz != null) {
         this.spr_u2550__u2156_/* $VF was: spr═⅖ */(sprokz);
      }

      if (s != null) {
         this.spr_u2523__u3180_/* $VF was: spr┣ㆀ */(s);
      }
   }

   public void removeField() {
      this.spr_u2031_ = null;
   }

   public void spr_u2546__u253F_/* $VF was: spr╆┿ */() {
      this.spr_u2026_ = null;
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public PortionEx spr_u2580__u2156_/* $VF was: spr▀⅖ */(PortionFormatEx portionformatex, sprrbca sprrbca, int i) {
      PortionEx portionex1 = null;

      PortionEx portionex2;
      label14: {
         try {
            portionex1 = new PortionEx(portionformatex);
         } catch (Exception exception) {
            portionex2 = this;
            exception.printStackTrace();
            break label14;
         }

         portionex2 = this;
      }

      portionex2.getFormat().spr_u253A__u2156_/* $VF was: spr┺⅖ */(portionex1.getFormat());
      portionex1.spr_u203C_ = this.spr_u2554__u2156_/* $VF was: spr╔⅖ */(sprrbca, i);
      portionex1.spr_u2511__u2156_/* $VF was: spr┑⅖ */(this.spr_u25A1__u2156_/* $VF was: spr□⅖ */());
      return portionex1;
   }

   public PortionEx() throws Exception {
      this.spr_u201D_ = null;
      this.spr_u2018_ = false;
      this.spr_u2020_ = "";

      PortionEx portionex1;
      label14: {
         try {
            super.spr_u2031_ = new PortionFormatEx();
         } catch (Exception exception) {
            portionex1 = this;
            exception.printStackTrace();
            break label14;
         }

         portionex1 = this;
      }

      super.spr_u2031_.spr_u2554__u253A_/* $VF was: spr╔┺ */(this);
   }
}
