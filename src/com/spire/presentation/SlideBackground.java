package com.spire.presentation;

import com.spire.presentation.drawing.BackgroundType;
import com.spire.presentation.drawing.BlackWhiteMode;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.ColorType;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.ExtensionList;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.GradientStop;
import com.spire.presentation.packages.spradr;
import com.spire.presentation.packages.sprcjz;
import com.spire.presentation.packages.sprgoca;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.spricr;
import com.spire.presentation.packages.sprksaa;
import com.spire.presentation.packages.sprkvaa;
import com.spire.presentation.packages.sprmzaa;
import com.spire.presentation.packages.sprokz;
import com.spire.presentation.packages.sprpvaa;
import com.spire.presentation.packages.sprsqz;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class SlideBackground implements ISlideComponent {
   public BlackWhiteMode spr_u00AE_ = BlackWhiteMode.WHITE;
   private EffectDag spr_u00A9_;
   public boolean spr_u2019_ = false;
   private ColorFormat spr_u00B6_;
   private ColorFormat spr_u201C_;
   private long spr_u2018_;
   private static String[] spr_u2020_;
   private ActiveSlide spr_u2026_;
   private ExtensionList spr_u203C_;
   private FillFormat spr_u201D_;
   public BackgroundType spr_u2031_ = BackgroundType.NONE;

   public int getThemeIndex() {
      return (int)((this.spr_u2018_ & 4294967295L) % 1000L);
   }

   public void setType(BackgroundType backgroundtype) {
      this.spr_u2031_ = backgroundtype;
   }

   public SlideBackground(ActiveSlide activeslide, sprksaa sprksaa, sprgoca sprgoca) throws sprpvaa {
      this(activeslide);
      this.spr_u2031_ = BackgroundType.CUSTOM;
      this.spr_u201D_.spr_u215D__u2539_/* $VF was: spr⅝┹ */(sprksaa, sprgoca);
   }

   public SlideBackground(ActiveSlide activeslide, sprmzaa sprmzaa, sprgoca sprgoca) {
      this(activeslide);
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "bgPr";
      astring[1] = "bgRef";
      spr_u2020_ = astring;
   }

   public void setThemeIndex(int i) {
      if ((i & 65535) == 0) {
         this.spr_u2018_ = 0L;
      } else {
         this.spr_u2018_ = 1000 + (i & 65535);
      }
   }

   public void spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr sprhfr, String s, String s1) throws Exception {
      sprhfr sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1);
      this.spr_u2527__u2539_/* $VF was: spr┧┹ */(sprhfrx);
   }

   public EffectDag getEffectDag() {
      return this.spr_u00A9_;
   }

   public ColorFormat spr_u25A6__u2547_/* $VF was: spr▦╇ */() {
      return this.spr_u00B6_;
   }

   public BackgroundType getType() {
      return this.spr_u2031_;
   }

   public ColorFormat getThemeColor() {
      return this.spr_u201C_;
   }

   @Override
   public Presentation getPresentation() {
      return this.spr_u2026_ != null ? new Presentation(this.spr_u2026_.spr_u222F__u2026_/* $VF was: spr∯… */()) : null;
   }

   public void spr_u2500__u2153_/* $VF was: spr─⅓ */(SlideBackground slidebackground1) {
      this.spr_u00AE_ = slidebackground1.spr_u00AE_;
      this.spr_u201D_.spr_u2589__u2539_/* $VF was: spr▉┹ */(slidebackground1.spr_u201D_);
      this.spr_u00A9_.spr_u252B__u253A_/* $VF was: spr┫┺ */(slidebackground1.spr_u00A9_);
      this.spr_u203C_.spr_u253A__u2539_/* $VF was: spr┺┹ */(slidebackground1.spr_u203C_);
      this.spr_u2019_ = slidebackground1.spr_u2019_;
      this.spr_u2031_ = slidebackground1.spr_u2031_;
      this.spr_u201C_.spr_u25A4__u2547_/* $VF was: spr▤╇ */(slidebackground1.spr_u201C_);
      this.spr_u00B6_.spr_u25A4__u2547_/* $VF was: spr▤╇ */(slidebackground1.spr_u00B6_);
      this.spr_u2018_ = slidebackground1.spr_u2018_;
   }

   public FillFormat getFill() {
      return this.spr_u201D_;
   }

   public void spr_u257E__u3027_/* $VF was: spr╾〧 */(sprokz sprokz, sprcjz sprcjz) throws Exception {
      if (sprokz.spr_u2530__u2593_/* $VF was: spr┰▓ */() != null) {
         if (sprokz.spr_u2530__u2593_/* $VF was: spr┰▓ */().spr_u2556__u254B_/* $VF was: spr╖╋ */().spr_u250E__u2594_/* $VF was: spr┎▔ */() != sprsqz.spr_u2020_) {
            this.setType(BackgroundType.CUSTOM);
         }

         this.getFill().spr_u2449__u253A_/* $VF was: spr⑉┺ */(sprokz.spr_u2530__u2593_/* $VF was: spr┰▓ */().spr_u2556__u254B_/* $VF was: spr╖╋ */(), sprcjz);
      }
   }

      public com.spire.presentation.drawing.FillFormat spr_u2511__u2153_(com.spire.presentation.ActiveSlide arg0) {
      com.spire.presentation.drawing.BackgroundType recoveredValue0 = ((com.spire.presentation.SlideBackground)(this)).spr_u2031_;
      com.spire.presentation.drawing.BackgroundType recoveredValue1 = com.spire.presentation.drawing.BackgroundType.CUSTOM;
      if (!(((java.lang.Object)(recoveredValue0)) != ((java.lang.Object)(recoveredValue1)))) {
         com.spire.presentation.drawing.FillFormat recoveredValue2 = ((com.spire.presentation.SlideBackground)(this)).spr_u201D_;
         return (com.spire.presentation.drawing.FillFormat)(recoveredValue2);
      }
      com.spire.presentation.drawing.BackgroundType recoveredValue3 = ((com.spire.presentation.SlideBackground)(this)).spr_u2031_;
      com.spire.presentation.drawing.BackgroundType recoveredValue4 = com.spire.presentation.drawing.BackgroundType.THEMED;
      if (((java.lang.Object)(recoveredValue3)) != ((java.lang.Object)(recoveredValue4))) {
         return (com.spire.presentation.drawing.FillFormat)(null);
      } else {
         int recoveredValue5 = ((com.spire.presentation.SlideBackground)(this)).getThemeIndex();
         if (!(recoveredValue5 <= 0)) {
            com.spire.presentation.Theme recoveredValue6 = ((com.spire.presentation.ActiveSlide)(arg0)).getTheme();
            com.spire.presentation.drawing.FormatScheme recoveredValue7 = ((com.spire.presentation.Theme)(recoveredValue6)).getFormatScheme();
            com.spire.presentation.drawing.FillStyleCollection recoveredValue8 = ((com.spire.presentation.drawing.FormatScheme)(recoveredValue7)).getBackgroundFillStyles();
            int recoveredValue9 = ((com.spire.presentation.SlideBackground)(this)).getThemeIndex();
            int recoveredValue10 = (recoveredValue9 - 1);
            com.spire.presentation.drawing.FillFormat recoveredValue11 = ((com.spire.presentation.drawing.FillStyleCollection)(recoveredValue8)).get((int)(recoveredValue10));
            return (com.spire.presentation.drawing.FillFormat)(recoveredValue11);
         }
         return (com.spire.presentation.drawing.FillFormat)(null);
      }
   }


      private void spr_u2527__u2539_(com.spire.presentation.packages.sprhfr arg0) throws java.lang.Exception {
      com.spire.presentation.drawing.BackgroundType recoveredValue0 = com.spire.presentation.drawing.BackgroundType.NONE;
      ((com.spire.presentation.SlideBackground)(this)).spr_u2031_ = recoveredValue0;
      if (!(arg0 != null)) {
         return;
      }
      com.spire.presentation.packages.sprvqz recoveredValue1 = com.spire.presentation.packages.sprecz.spr_u2031_;
      java.lang.String recoveredValue2 = "bwMode";
      java.lang.String recoveredValue3 = "";
      com.spire.presentation.drawing.BlackWhiteMode recoveredValue4 = com.spire.presentation.drawing.BlackWhiteMode.WHITE;
      byte recoveredValue5 = ((com.spire.presentation.drawing.BlackWhiteMode)(recoveredValue4)).getValue();
      int recoveredValue6 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2534__u253B_((com.spire.presentation.packages.sprvqz)(recoveredValue1), (java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue3), (int)(recoveredValue5));
      com.spire.presentation.drawing.BlackWhiteMode recoveredValue7 = com.spire.presentation.drawing.BlackWhiteMode.getBlackWhiteModeFromValue((int)(recoveredValue6));
      ((com.spire.presentation.SlideBackground)(this)).spr_u00AE_ = recoveredValue7;
      java.lang.String[] recoveredValue8 = com.spire.presentation.SlideBackground.spr_u2020_;
      java.lang.String recoveredValue9 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue10 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2501__u253B_((java.lang.String[])(recoveredValue8), (java.lang.String)(recoveredValue9));
      com.spire.presentation.packages.sprhfr recoveredValue11 = recoveredValue10;
      if (!(recoveredValue10 != null)) {
         return;
      }
      java.lang.String recoveredValue12 = "bgPr";
      java.lang.String recoveredValue13 = ((com.spire.presentation.packages.sprhfr)(recoveredValue11)).spr_u25A7__u253B_();
      boolean recoveredValue14 = ((java.lang.String)(recoveredValue12)).equals((java.lang.Object)(recoveredValue13));
      if (!((recoveredValue14 ? 1 : 0) == 0)) {
         com.spire.presentation.drawing.BackgroundType recoveredValue15 = com.spire.presentation.drawing.BackgroundType.CUSTOM;
         ((com.spire.presentation.SlideBackground)(this)).spr_u2031_ = recoveredValue15;
         java.lang.String recoveredValue16 = "shadeToTitle";
         com.spire.presentation.drawing.FillFormat recoveredValue17 = ((com.spire.presentation.SlideBackground)(this)).spr_u201D_;
         ((com.spire.presentation.drawing.FillFormat)(recoveredValue17)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue11));
         com.spire.presentation.drawing.EffectDag recoveredValue18 = ((com.spire.presentation.SlideBackground)(this)).spr_u00A9_;
         ((com.spire.presentation.drawing.EffectDag)(recoveredValue18)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue11));
         com.spire.presentation.drawing.ExtensionList recoveredValue19 = ((com.spire.presentation.SlideBackground)(this)).spr_u203C_;
         ((com.spire.presentation.drawing.ExtensionList)(recoveredValue19)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue11));
         java.lang.String recoveredValue20 = "";
         boolean recoveredValue21 = ((com.spire.presentation.packages.sprhfr)(recoveredValue11)).spr_u00AE__u253C_((java.lang.String)(recoveredValue16), (java.lang.String)(recoveredValue20), (boolean)(((0 & 1) != 0)));
         ((com.spire.presentation.SlideBackground)(this)).spr_u2019_ = recoveredValue21;
         return;
      }
      com.spire.presentation.drawing.BackgroundType recoveredValue22 = com.spire.presentation.drawing.BackgroundType.THEMED;
      ((com.spire.presentation.SlideBackground)(this)).spr_u2031_ = recoveredValue22;
      java.lang.String recoveredValue23 = "idx";
      java.lang.String recoveredValue24 = "";
      long recoveredValue25 = ((com.spire.presentation.packages.sprhfr)(recoveredValue11)).spr_u252D__u253B_((java.lang.String)(recoveredValue23), (java.lang.String)(recoveredValue24), (long)(0L));
      ((com.spire.presentation.SlideBackground)(this)).spr_u2018_ = recoveredValue25;
      com.spire.presentation.drawing.ColorFormat recoveredValue26 = ((com.spire.presentation.SlideBackground)(this)).spr_u00B6_;
      com.spire.presentation.drawing.SchemeColor recoveredValue27 = com.spire.presentation.drawing.SchemeColor.BACKGROUND_1;
      ((com.spire.presentation.drawing.ColorFormat)(recoveredValue26)).setSchemeColor((com.spire.presentation.drawing.SchemeColor)(recoveredValue27));
      com.spire.presentation.drawing.ColorFormat recoveredValue28 = ((com.spire.presentation.SlideBackground)(this)).spr_u201C_;
      ((com.spire.presentation.drawing.ColorFormat)(recoveredValue28)).spr_u252A__u2547_((com.spire.presentation.packages.sprhfr)(recoveredValue11), (boolean)(((0 & 1) != 0)));
      return;
   }


   public SlideBackground(ActiveSlide activeslide) {
      this.spr_u2018_ = 0L;
      this.spr_u2026_ = activeslide;
      this.spr_u201D_ = new FillFormat(this);
      this.spr_u00A9_ = new EffectDag(this);

      SlideBackground slidebackground1;
      label14: {
         try {
            this.spr_u201C_ = new ColorFormat(this);
            this.spr_u00B6_ = new ColorFormat(this);
         } catch (Exception exception) {
            slidebackground1 = this;
            exception.printStackTrace();
            break label14;
         }

         slidebackground1 = this;
      }

      slidebackground1.spr_u203C_ = new ExtensionList();
   }

      private void spr_u2120__u2539_(com.spire.presentation.packages.sprhfr arg0) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
      int[] recoveredValue0 = com.spire.presentation.packages.sprcgca.spr_u2031_;
      com.spire.presentation.drawing.BackgroundType recoveredValue1 = ((com.spire.presentation.SlideBackground)(this)).spr_u2031_;
      int recoveredValue2 = ((com.spire.presentation.drawing.BackgroundType)(recoveredValue1)).ordinal();
      int recoveredValue3 = recoveredValue0[recoveredValue2];
      switch ((int)(recoveredValue3)) {
         case 1: {
         return;
         }
         case 2: {
         java.lang.String recoveredValue4 = "bgPr";
         java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue6 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A1__u253B_((java.lang.String)(recoveredValue4), (java.lang.String)(recoveredValue5));
         com.spire.presentation.packages.sprhfr recoveredValue7 = recoveredValue6;
         java.lang.String recoveredValue8 = "shadeToTitle";
         com.spire.presentation.drawing.FillFormat recoveredValue9 = ((com.spire.presentation.SlideBackground)(this)).spr_u201D_;
         ((com.spire.presentation.drawing.FillFormat)(recoveredValue9)).spr_u203B__u253A_((com.spire.presentation.packages.sprhfr)(recoveredValue7));
         com.spire.presentation.drawing.EffectDag recoveredValue10 = ((com.spire.presentation.SlideBackground)(this)).spr_u00A9_;
         ((com.spire.presentation.drawing.EffectDag)(recoveredValue10)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue7));
         com.spire.presentation.drawing.ExtensionList recoveredValue11 = ((com.spire.presentation.SlideBackground)(this)).spr_u203C_;
         ((com.spire.presentation.drawing.ExtensionList)(recoveredValue11)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue7));
         java.lang.String recoveredValue12 = "";
         boolean recoveredValue13 = ((com.spire.presentation.SlideBackground)(this)).spr_u2019_;
         ((com.spire.presentation.packages.sprhfr)(recoveredValue7)).spr_u258B__u253A_((java.lang.String)(recoveredValue8), (java.lang.String)(recoveredValue12), (boolean)(recoveredValue13), (boolean)(((0 & 1) != 0)));
         return;
         }
         case 3: {
         com.spire.presentation.drawing.ColorFormat recoveredValue14 = ((com.spire.presentation.SlideBackground)(this)).spr_u201C_;
         java.lang.String recoveredValue15 = "bgRef";
         java.lang.String recoveredValue16 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue17 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue14)).spr_u21C7__u2557_((com.spire.presentation.packages.sprhfr)(arg0), (java.lang.String)(recoveredValue15), (java.lang.String)(recoveredValue16), (boolean)(((1 & 1) != 0)));
         com.spire.presentation.packages.sprhfr recoveredValue18 = recoveredValue17;
         java.lang.String recoveredValue19 = "idx";
         java.lang.String recoveredValue20 = "";
         long recoveredValue21 = ((com.spire.presentation.SlideBackground)(this)).spr_u2018_;
         long recoveredValue22 = (recoveredValue21 & 4294967295L);
         ((com.spire.presentation.packages.sprhfr)(recoveredValue17)).spr_u257C__u253A_((java.lang.String)(recoveredValue19), (java.lang.String)(recoveredValue20), (long)(recoveredValue22));
         return;
         }
         default: {
         return;
         }
      }
   }


   @Override
   public ActiveSlide getSlide() {
      return this.spr_u2026_ != null ? this.spr_u2026_ : null;
   }

   public void spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      if (this.spr_u2031_ != BackgroundType.NONE) {
         sprhfr sprhfrx = null;

         SlideBackground slidebackground1;
         label21: {
            try {
               sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1);
            } catch (IllegalAccessException illegalaccessexception) {
               slidebackground1 = this;
               illegalaccessexception.printStackTrace();
               break label21;
            } catch (InvocationTargetException invocationtargetexception) {
               slidebackground1 = this;
               invocationtargetexception.printStackTrace();
               break label21;
            } catch (InstantiationException instantiationexception) {
               slidebackground1 = this;
               instantiationexception.printStackTrace();
               break label21;
            }

            slidebackground1 = this;
         }

         slidebackground1.spr_u2120__u2539_/* $VF was: spr℠┹ */(sprhfrx);
      }
   }

   public FillFormat spr_u2328__u2153_/* $VF was: spr⌨⅓ */(ActiveSlide activeslide) {
      if (this.spr_u2031_ == BackgroundType.CUSTOM) {
         return this.spr_u201D_;
      }

      if (this.spr_u2031_ == BackgroundType.THEMED && this.getThemeIndex() > 0) {
         FillFormat fillformat = activeslide.getTheme().getFormatScheme().getBackgroundFillStyles().get(this.getThemeIndex() - 1);
         FillFormat a = new FillFormat(activeslide);
         a.spr_u2589__u2539_/* $VF was: spr▉┹ */(fillformat);
         ColorFormat ax;
         if ((ax = this.getThemeColor()).getColorType() != ColorType.NONE) {
            if (a.getFillType() == FillFormatType.SOLID) {
               a.getSolidColor().spr_u25A4__u2547_/* $VF was: spr▤╇ */(ax);
               return a;
            }

            if (a.getFillType() == FillFormatType.PICTURE) {
               Iterator axx;
               Iterator iterator3 = axx = a.getPictureFill().getPicture().spr_u2031__u2156_/* $VF was: spr‱⅖ */().spr_u2020_.iterator();

               while (iterator3.hasNext()) {
                  sprkvaa axxx = (sprkvaa)axx.next();
                  iterator3 = axx;
                  axxx.spr_u2509__u2539_/* $VF was: spr┉┹ */().spr_u25A4__u2547_/* $VF was: spr▤╇ */(ax);
                  axxx.spr_u258F__u2539_/* $VF was: spr▏┹ */().spr_u25A4__u2547_/* $VF was: spr▤╇ */(ax);
               }
            } else {
               if (a.getFillType() == FillFormatType.PATTERN) {
                  a.getPattern().getForegroundColor().spr_u25A4__u2547_/* $VF was: spr▤╇ */(ax);
                  return a;
               }

               int i;
               if (a.getFillType() == FillFormatType.GRADIENT) {
                  for (int j = i = 0; j < a.getGradient().getGradientStops().getCount(); j = ++i) {
                     GradientStop gradientstop = a.getGradient().getGradientStops().get(i);
                     spricr spricr = (spricr)fillformat.getGradient()
                        .getGradientStops()
                        .get(i)
                        .getColor()
                        .spr_u2122__u2557_/* $VF was: spr™╗ */()
                        .spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
                     gradientstop.getColor().spr_u25A4__u2547_/* $VF was: spr▤╇ */(ax);

                     Iterator axx;
                     for (Iterator iterator2 = axx = spricr.iterator(); iterator2.hasNext(); iterator2 = axx) {
                        Object object = axx.next();
                        gradientstop.getColor()
                           .spr_u2122__u2557_/* $VF was: spr™╗ */()
                           .spr_u2551__u2539_/* $VF was: spr║┹ */(((spradr)object).spr_u00AC__u253C_/* $VF was: spr¬┼ */(), ((spradr)object).spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */());
                     }
                  }
               }
            }
         }

         return a;
      } else {
         return null;
      }
   }
}
