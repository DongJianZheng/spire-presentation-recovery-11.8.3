package com.spire.presentation.packages;

import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.ColorSchemeIndex;
import com.spire.presentation.drawing.ExtensionList;
import com.spire.presentation.drawing.SchemeColor;
import java.lang.reflect.InvocationTargetException;

public class sprpyq {
   public ColorSchemeIndex[] spr_u00B6_;
   public static String[] spr_u201C_;
   private ExtensionList spr_u2018_ = new ExtensionList();
   public boolean spr_u2020_;
   public static SchemeColor[] spr_u2026_;
   private static sprooaa spr_u203C_;
   private static final String spr_u201D_ = "clrMap";
   public static sprvqz spr_u2031_;

   static {
      String[] astring1 = new String[12];
      boolean flag2 = true;
      astring1[0] = "dk1";
      astring1[1] = "lt1";
      astring1[2] = "dk2";
      astring1[3] = "lt2";
      astring1[4] = "accent1";
      astring1[5] = "accent2";
      astring1[6] = "accent3";
      astring1[7] = "accent4";
      astring1[8] = "accent5";
      astring1[9] = "accent6";
      astring1[10] = "hlink";
      astring1[11] = "folHlink";
      spr_u2031_ = new sprvqz(astring1);
      SchemeColor[] aschemecolor = new SchemeColor[12];
      boolean flag = true;
      aschemecolor[0] = SchemeColor.BACKGROUND_1;
      aschemecolor[1] = SchemeColor.TEXT_1;
      aschemecolor[2] = SchemeColor.BACKGROUND_2;
      aschemecolor[3] = SchemeColor.TEXT_2;
      aschemecolor[4] = SchemeColor.ACCENT_1;
      aschemecolor[5] = SchemeColor.ACCENT_2;
      aschemecolor[6] = SchemeColor.ACCENT_3;
      aschemecolor[7] = SchemeColor.ACCENT_4;
      aschemecolor[8] = SchemeColor.ACCENT_5;
      aschemecolor[9] = SchemeColor.ACCENT_6;
      aschemecolor[10] = SchemeColor.HYPERLINK;
      aschemecolor[11] = SchemeColor.FOLLOWED_HYPERLINK;
      spr_u2026_ = aschemecolor;
      Object[] aenum = new Object[10];
      flag2 = true;
      aenum[0] = SchemeColor.STYLE_COLOR;
      aenum[1] = ColorSchemeIndex.ACCENT_1;
      aenum[2] = SchemeColor.DARK_1;
      aenum[3] = ColorSchemeIndex.DARK_1;
      aenum[4] = SchemeColor.LIGHT_1;
      aenum[5] = ColorSchemeIndex.LIGHT_1;
      aenum[6] = SchemeColor.DARK_2;
      aenum[7] = ColorSchemeIndex.DARK_2;
      aenum[8] = SchemeColor.LIGHT_2;
      aenum[9] = ColorSchemeIndex.LIGHT_2;
      spr_u203C_ = new sprooaa(aenum);
      String[] astring = new String[2];
      boolean flag1 = true;
      astring[0] = "masterClrMapping";
      astring[1] = "overrideClrMapping";
      spr_u201C_ = astring;
   }

   public void spr_u2578__u253A_/* $VF was: spr╸┺ */(sprpyq sprpyq) {
      if (sprpyq != null && sprpyq.spr_u2020_) {
         this.spr_u2020_ = true;

         int a;
         for (int j = a = 0; j < this.spr_u00B6_.length; j = a) {
            int k = a;
            ColorSchemeIndex colorschemeindex = sprpyq.spr_u00B6_[a];
            a++;
            this.spr_u00B6_[k] = colorschemeindex;
         }
      } else {
         this.spr_u2020_ = false;
      }
   }

   public void spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (this.spr_u2020_) {
         sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1);
         int j = 0;
         this.spr_u2018_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx);

         for (int ax = 0; j < spr_u2026_.length; j = ax) {
            sprvqz sprvqz = spr_u2031_;
            String s2 = ColorFormat.spr_u201D_.spr_u2534_/* $VF was: spr┴ */(spr_u2026_[ax].getValue());
            ColorSchemeIndex[] acolorschemeindex = this.spr_u00B6_;
            int k = spr_u2026_[ax].getValue() - SchemeColor.BACKGROUND_1.getValue();
            ax++;
            sprhfrx.spr_u25CD__u253B_/* $VF was: spr◍┻ */(sprvqz, s2, "", acolorschemeindex[k].getValue());
         }
      }
   }

   public void spr_u2527__u2539_/* $VF was: spr┧┹ */(sprhfr sprhfr) {
      this.spr_u2020_ = sprhfr != null;
      if (this.spr_u2020_) {
         this.spr_u2018_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);

         int a;
         for (int j = a = 0; j < spr_u2026_.length; j = a) {
            ColorSchemeIndex[] acolorschemeindex = this.spr_u00B6_;
            int k = spr_u2026_[a].getValue() - SchemeColor.BACKGROUND_1.getValue();
            ColorSchemeIndex colorschemeindex = ColorSchemeIndex.getColorSchemeIndexFromValue(
               sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2031_, ColorFormat.spr_u201D_.spr_u2534_/* $VF was: spr┴ */(spr_u2026_[a].getValue()), "", 0)
            );
            a++;
            acolorschemeindex[k] = colorschemeindex;
         }
      }
   }

   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      this.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfr, "clrMap", "http://schemas.openxmlformats.org/presentationml/2006/main");
   }

   public sprpyq() {
      ColorSchemeIndex[] acolorschemeindex = new ColorSchemeIndex[SchemeColor.FOLLOWED_HYPERLINK.getValue() - SchemeColor.BACKGROUND_1.getValue() + 1];
      boolean flag = true;
      this.spr_u00B6_ = acolorschemeindex;
      this.spr_u2020_ = false;
      this.spr_u2526__u253B_/* $VF was: spr┦┻ */();
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      this.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr, "clrMap", "http://schemas.openxmlformats.org/presentationml/2006/main");
   }

   public sprpyq(sprhfr sprhfr) {
      ColorSchemeIndex[] acolorschemeindex = new ColorSchemeIndex[SchemeColor.FOLLOWED_HYPERLINK.getValue() - SchemeColor.BACKGROUND_1.getValue() + 1];
      boolean flag = true;
      this.spr_u00B6_ = acolorschemeindex;
      this.spr_u2020_ = false;
      this.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
   }

   public static void spr_u00A7__u253B_/* $VF was: spr§┻ */(sprhfr sprhfr, sprpyq sprpyq) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      String s = "http://schemas.openxmlformats.org/presentationml/2006/main";
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("clrMapOvr", s);
      if (sprpyq != null && sprpyq.spr_u2020_) {
         sprpyq.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfrx, "overrideClrMapping", "http://schemas.openxmlformats.org/drawingml/2006/main");
      } else {
         sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */("masterClrMapping", "http://schemas.openxmlformats.org/drawingml/2006/main");
      }
   }

   public static sprpyq spr_u3028__u253A_/* $VF was: spr〨┺ */(sprhfr sprhfr) {
      String s = "http://schemas.openxmlformats.org/presentationml/2006/main";
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("clrMapOvr", s)) == null) {
         return null;
      }

      sprhfrx = sprhfrx.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u201C_, "http://schemas.openxmlformats.org/drawingml/2006/main");
      if (!"overrideClrMapping".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
         return null;
      }

      sprpyq sprpyq = new sprpyq();
      sprpyq.spr_u2527__u2539_/* $VF was: spr┧┹ */(sprhfrx);
      return sprpyq;
   }

   public void spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr sprhfr, String s, String s1) {
      sprhfr sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1);
      this.spr_u2527__u2539_/* $VF was: spr┧┹ */(sprhfrx);
   }

   public void spr_u2526__u253B_/* $VF was: spr┦┻ */() {
      this.spr_u00B6_[SchemeColor.BACKGROUND_1.getValue() - SchemeColor.BACKGROUND_1.getValue()] = ColorSchemeIndex.LIGHT_1;
      this.spr_u00B6_[SchemeColor.TEXT_1.getValue() - SchemeColor.BACKGROUND_1.getValue()] = ColorSchemeIndex.DARK_1;
      this.spr_u00B6_[SchemeColor.BACKGROUND_2.getValue() - SchemeColor.BACKGROUND_1.getValue()] = ColorSchemeIndex.LIGHT_2;
      this.spr_u00B6_[SchemeColor.TEXT_2.getValue() - SchemeColor.BACKGROUND_1.getValue()] = ColorSchemeIndex.DARK_2;
      this.spr_u00B6_[SchemeColor.ACCENT_1.getValue() - SchemeColor.BACKGROUND_1.getValue()] = ColorSchemeIndex.ACCENT_1;
      this.spr_u00B6_[SchemeColor.ACCENT_2.getValue() - SchemeColor.BACKGROUND_1.getValue()] = ColorSchemeIndex.ACCENT_2;
      this.spr_u00B6_[SchemeColor.ACCENT_3.getValue() - SchemeColor.BACKGROUND_1.getValue()] = ColorSchemeIndex.ACCENT_3;
      this.spr_u00B6_[SchemeColor.ACCENT_4.getValue() - SchemeColor.BACKGROUND_1.getValue()] = ColorSchemeIndex.ACCENT_4;
      this.spr_u00B6_[SchemeColor.ACCENT_5.getValue() - SchemeColor.BACKGROUND_1.getValue()] = ColorSchemeIndex.ACCENT_5;
      this.spr_u00B6_[SchemeColor.ACCENT_6.getValue() - SchemeColor.BACKGROUND_1.getValue()] = ColorSchemeIndex.ACCENT_6;
      this.spr_u00B6_[SchemeColor.HYPERLINK.getValue() - SchemeColor.BACKGROUND_1.getValue()] = ColorSchemeIndex.HYPERLINK;
      this.spr_u00B6_[SchemeColor.FOLLOWED_HYPERLINK.getValue() - SchemeColor.BACKGROUND_1.getValue()] = ColorSchemeIndex.FOLLOWED_HYPERLINK;
   }

   public void spr_u258C__u253A_/* $VF was: spr▌┺ */(SchemeColor schemecolor, ColorSchemeIndex colorschemeindex) {
      if (schemecolor.getValue() <= SchemeColor.FOLLOWED_HYPERLINK.getValue()) {
         this.spr_u00B6_[schemecolor.getValue() - SchemeColor.BACKGROUND_1.getValue()] = colorschemeindex;
      }
   }

   public ColorSchemeIndex spr_u2590__u253B_/* $VF was: spr▐┻ */(SchemeColor schemecolor) {
      return schemecolor.getValue() > SchemeColor.FOLLOWED_HYPERLINK.getValue()
         ? (ColorSchemeIndex)spr_u203C_.spr_u2580__u2521_/* $VF was: spr▀┡ */(schemecolor)
         : this.spr_u00B6_[schemecolor.getValue() - SchemeColor.BACKGROUND_1.getValue()];
   }

   public boolean spr_u06E9__u253B_/* $VF was: spr۩┻ */() {
      return this.spr_u2020_;
   }
}
