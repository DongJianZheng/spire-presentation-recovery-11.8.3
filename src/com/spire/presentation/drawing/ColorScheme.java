package com.spire.presentation.drawing;
import com.spire.presentation.packages.sprvqz;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.IActivePresentation;
import com.spire.presentation.ISlideComponent;
import com.spire.presentation.PptObject;
import com.spire.presentation.Presentation;
import com.spire.presentation.packages.spraqaa;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprksa;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprpyq;
import com.spire.presentation.packages.sprurr;
import com.spire.presentation.packages.sprzvy;
import java.lang.reflect.InvocationTargetException;

public class ColorScheme extends PptObject implements ISlideComponent {
   private String spr_u2026_;
   private ExtensionList spr_u203C_;
   private IActivePresentation spr_u201D_;
   private ColorFormat[] spr_u2031_;

   public ColorFormat getDark2() {
      return this.getByColorSchemeIndex(ColorSchemeIndex.DARK_2);
   }

   @Override
   public ActiveSlide getSlide() {
      return null;
   }

   public void spr_u25A6__u2539_(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_(s, s1);
      this.spr_u2120__u2539_(sprhfrx);
   }

   public void spr_u2503__u00AC_(String s) {
      this.spr_u2026_ = s;
   }

   public void spr_u2587__u2539_(sprhfr sprhfr, String s, String s1) {
      sprhfr sprhfrx = sprhfr.spr_u2120__u253A_(s, s1);
      this.spr_u2527__u2539_(sprhfrx);
   }

   public ColorFormat getAccent3() {
      return this.getByColorSchemeIndex(ColorSchemeIndex.ACCENT_3);
   }

   public ColorFormat getAccent1() {
      return this.getByColorSchemeIndex(ColorSchemeIndex.ACCENT_1);
   }

   public ColorFormat getAccent6() {
      return this.getByColorSchemeIndex(ColorSchemeIndex.ACCENT_6);
   }

   public ColorFormat getAccent4() {
      return this.getByColorSchemeIndex(ColorSchemeIndex.ACCENT_4);
   }

   public void spr_u2578__u253B_(sprzvy sprzvy, sprpyq sprpyq) {
      sprmqja[] asprmqja1 = new sprmqja[8];
      boolean flag = true;
      sprmqja[] asprmqja = asprmqja1;

      int a;
      for (int j = a = 0; j < 8; j = a) {
         int k = a;
         sprmqja sprmqja = spraqaa.spr_u2541__u25A5_(255, sprzvy.spr_u2508__u2018_(a));
         a++;
         asprmqja[k] = sprmqja;
      }

      ColorScheme colorscheme1;
      if (spr_u257F__u253A_(asprmqja[0]) >= spr_u257F__u253A_(asprmqja[1])) {
         colorscheme1 = this;
         sprpyq.spr_u258C__u253A_(SchemeColor.BACKGROUND_1, ColorSchemeIndex.LIGHT_1);
         sprpyq.spr_u258C__u253A_(SchemeColor.TEXT_1, ColorSchemeIndex.DARK_1);
      } else {
         sprpyq.spr_u258C__u253A_(SchemeColor.BACKGROUND_1, ColorSchemeIndex.DARK_1);
         sprpyq.spr_u258C__u253A_(SchemeColor.TEXT_1, ColorSchemeIndex.LIGHT_1);
         colorscheme1 = this;
      }

      colorscheme1.getByColorSchemeIndex(sprpyq.spr_u2590__u253B_(SchemeColor.BACKGROUND_1)).spr_u25A9__u00A7_(asprmqja[0]);
      this.getByColorSchemeIndex(sprpyq.spr_u2590__u253B_(SchemeColor.TEXT_1)).spr_u25A9__u00A7_(asprmqja[1]);
      ColorScheme colorscheme2;
      if (spr_u257F__u253A_(asprmqja[2]) >= spr_u257F__u253A_(asprmqja[3])) {
         sprpyq.spr_u258C__u253A_(SchemeColor.BACKGROUND_2, ColorSchemeIndex.LIGHT_2);
         colorscheme2 = this;
         sprpyq.spr_u258C__u253A_(SchemeColor.TEXT_2, ColorSchemeIndex.DARK_2);
      } else {
         sprpyq.spr_u258C__u253A_(SchemeColor.BACKGROUND_2, ColorSchemeIndex.DARK_2);
         colorscheme2 = this;
         sprpyq.spr_u258C__u253A_(SchemeColor.TEXT_2, ColorSchemeIndex.LIGHT_2);
      }

      colorscheme2.getByColorSchemeIndex(sprpyq.spr_u2590__u253B_(SchemeColor.BACKGROUND_2)).spr_u25A9__u00A7_(asprmqja[2]);
      this.getByColorSchemeIndex(sprpyq.spr_u2590__u253B_(SchemeColor.TEXT_2)).spr_u25A9__u00A7_(asprmqja[3]);
      this.getByColorSchemeIndex(ColorSchemeIndex.ACCENT_1).spr_u25A9__u00A7_(asprmqja[4]);
      this.getByColorSchemeIndex(ColorSchemeIndex.ACCENT_2).spr_u25A9__u00A7_(asprmqja[5]);
      this.getByColorSchemeIndex(ColorSchemeIndex.HYPERLINK).spr_u25A9__u00A7_(asprmqja[6]);
      this.getByColorSchemeIndex(ColorSchemeIndex.FOLLOWED_HYPERLINK).spr_u25A9__u00A7_(asprmqja[7]);
      this.getByColorSchemeIndex(ColorSchemeIndex.ACCENT_3).spr_u25A9__u00A7_(sprmqja.spr_u2581__u2528_(155, 187, 89));
      this.getByColorSchemeIndex(ColorSchemeIndex.ACCENT_4).spr_u25A9__u00A7_(sprmqja.spr_u2581__u2528_(128, 100, 162));
      this.getByColorSchemeIndex(ColorSchemeIndex.ACCENT_5).spr_u25A9__u00A7_(sprmqja.spr_u2581__u2528_(75, 172, 198));
      this.getByColorSchemeIndex(ColorSchemeIndex.ACCENT_6).spr_u25A9__u00A7_(sprmqja.spr_u2581__u2528_(247, 150, 70));
   }

   public ColorFormat getLight1() {
      return this.getByColorSchemeIndex(ColorSchemeIndex.LIGHT_1);
   }

   public ColorFormat getFollowedHyperlink() {
      return this.getByColorSchemeIndex(ColorSchemeIndex.FOLLOWED_HYPERLINK);
   }

   public ColorScheme(IActivePresentation iactivepresentation) {
      ColorFormat[] acolorformat = new ColorFormat[ColorSchemeIndex.FOLLOWED_HYPERLINK.getValue() - ColorSchemeIndex.DARK_1.getValue() + 1];
      boolean flag = true;
      this.spr_u2031_ = acolorformat;
      int j = 0;
      this.spr_u203C_ = new ExtensionList();
      this.spr_u201D_ = iactivepresentation;

      for (int a = 0; j < this.spr_u2031_.length; j = ++a) {
         try {
            this.spr_u2031_[a] = new ColorFormat(this);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

   public ColorFormat getAccent5() {
      return this.getByColorSchemeIndex(ColorSchemeIndex.ACCENT_5);
   }

   public void spr_u2507__u253B_(ColorScheme colorscheme1) {
      int a;
      for (int j = a = 0; j < colorscheme1.spr_u2031_.length; j = a) {
         this.spr_u2031_[a].spr_u25A4__u2547_(colorscheme1.spr_u2031_[a++]);
      }

      this.spr_u2026_ = colorscheme1.spr_u2026_;
      this.spr_u203C_.spr_u253A__u2539_(colorscheme1.spr_u203C_);
   }

   @Override
   public Presentation getPresentation() {
      try {
         return this.spr_u201D_.getPresentation();
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   public ColorFormat spr_u21C6__u253B_(String s) {
      if ("dk1".equals(s) || sprurr.spr_u2156__u201C_("_nId\n").equals(s)) {
         return this.getDark1();
      }

      if ("dk2".equals(s) || sprksa.spr_u2156__u201C_("N\u0004X\u000e\u0018").equals(s)) {
         return this.getDark2();
      }

      if ("lt1".equals(s) || sprurr.spr_u2156__u201C_("cRhS{\n").equals(s)) {
         return this.getLight1();
      }

      if ("lt2".equals(s) || sprksa.spr_u2156__u201C_("\tC\u0002B\u0011\u0018").equals(s)) {
         return this.getLight2();
      }

      if ("accent1".equals(s)) {
         return this.getAccent1();
      }

      if ("accent2".equals(s)) {
         return this.getAccent2();
      }

      if ("accent3".equals(s)) {
         return this.getAccent3();
      }

      if ("accent4".equals(s)) {
         return this.getAccent4();
      }

      if ("accent5".equals(s)) {
         return this.getAccent5();
      }

      if ("accent6".equals(s)) {
         return this.getAccent6();
      }

      if ("hlink".equals(s)) {
         return this.getHyperlinkColor();
      }

      if ("folHlink".equals(s)) {
         return this.getFollowedHyperlink();
      }

      try {
         return new ColorFormat(this.getAccent1().spr_u222F__u2026_(), sprmqja.spr_u252C__u25A1_());
      } catch (Exception exception) {
         throw new RuntimeException();
      }
   }

   public ColorFormat getAccent2() {
      return this.getByColorSchemeIndex(ColorSchemeIndex.ACCENT_2);
   }

   public ColorFormat getDark1() {
      return this.getByColorSchemeIndex(ColorSchemeIndex.DARK_1);
   }

   public ColorFormat getLight2() {
      return this.getByColorSchemeIndex(ColorSchemeIndex.LIGHT_2);
   }

   public ColorFormat getHyperlinkColor() {
      return this.getByColorSchemeIndex(ColorSchemeIndex.HYPERLINK);
   }

   public String spr_u232D__uFEFF__u2014_() {
      return this.spr_u2026_;
   }

   public ColorFormat getByColorSchemeIndex(ColorSchemeIndex colorschemeindex) {
      int a;
      return (a = colorschemeindex.getValue() - ColorSchemeIndex.DARK_1.getValue()) >= 0 && a < this.spr_u2031_.length ? this.spr_u2031_[a] : null;
   }

   private static float spr_u257F__u253A_(sprmqja c) {
      return 0.2126F * (float)c.spr_u201D__u233E__uFEFF__u2014_() + 0.7152F * (float)c.spr_u2156__u233C__uFEFF__u2014_() + 0.0722F * (float)c.spr_u2018__u233E__uFEFF__u2014_();
   }


   private void spr_u2120__u2539_(sprhfr target) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";

      int ax;
      for (int var10000 = ax = 0; var10000 < this.spr_u2031_.length; var10000 = ax) {
         ColorFormat var4 = this.spr_u2031_[ax];
         sprvqz var10002 = sprpyq.spr_u2031_;
         int var10003 = ColorSchemeIndex.DARK_1.getValue() + ax;
         ax++;
         var4.spr_u201D__u2557_(target, var10002.spr_u2534_(var10003), a);
      }

      this.spr_u203C_.spr_u2021__u2539_(target);
      target.spr_u252E__u253B_("name", "", this.spr_u2026_);
   }

   private void spr_u2527__u2539_(sprhfr source) {
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";

      int ax;
      for (int var10000 = ax = 0; var10000 < this.spr_u2031_.length; var10000 = ++ax) {
         try {
            this.spr_u2031_[ax].spr_u2543__u2557_(source, sprpyq.spr_u2031_.spr_u2534_(ColorSchemeIndex.DARK_1.getValue() + ax), a);
         } catch (Exception axx) {
            axx.printStackTrace();
         }
      }

      this.spr_u203C_.spr_u2504__u2538_(source);
      this.spr_u2026_ = source.spr_u258B__u253B_("name", "");
   }
}
