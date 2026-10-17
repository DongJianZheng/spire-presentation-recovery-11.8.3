package com.spire.presentation;

import com.spire.presentation.drawing.ExtensionList;
import com.spire.presentation.packages.sprhfr;
import java.lang.reflect.InvocationTargetException;

public class FontScheme extends PptObject {
   private LocaleFonts spr_u2020_ = new LocaleFonts();
   private ExtensionList spr_u2026_;
   private String spr_u203C_;
   private static TextFont spr_u201D_ = new TextFont("Arial");
   private LocaleFonts spr_u2031_ = new LocaleFonts();

   public void spr_u25A6__u2539_(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_(s, s1);
      this.spr_u2120__u2539_(sprhfrx);
   }

   public FontScheme() {
      this.spr_u2026_ = new ExtensionList();
   }

   public void spr_u2533__u2539_() {
      this.spr_u2020_.setLatinFont(spr_u201D_);
      this.spr_u2020_.setEastAsianFont(spr_u201D_);
      this.spr_u2020_.setComplexScriptFont(spr_u201D_);
      this.spr_u2031_.setLatinFont(spr_u201D_);
      this.spr_u2031_.setEastAsianFont(spr_u201D_);
      this.spr_u2031_.setComplexScriptFont(spr_u201D_);
   }

   public String getName() {
      return this.spr_u203C_;
   }

   public LocaleFonts getMinorFont() {
      return this.spr_u2031_;
   }

   public void spr_u2587__u2539_(sprhfr sprhfr, String s, String s1) {
      sprhfr sprhfrx = sprhfr.spr_u2120__u253A_(s, s1);
      this.spr_u2527__u2539_(sprhfrx);
   }

   public LocaleFonts getMajorFont() {
      return this.spr_u2020_;
   }


   private void spr_u2120__u2539_(sprhfr target) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      this.spr_u2020_.spr_u25A6__u2539_(target, "majorFont", a);
      this.spr_u2031_.spr_u25A6__u2539_(target, "minorFont", a);
      this.spr_u2026_.spr_u2021__u2539_(target);
      target.spr_u252E__u253B_("name", "", this.spr_u203C_);
   }

   private void spr_u2527__u2539_(sprhfr source) {
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      this.spr_u2020_.spr_u2587__u2539_(source, "majorFont", a);
      this.spr_u2031_.spr_u2587__u2539_(source, "minorFont", a);
      this.spr_u2026_.spr_u2504__u2538_(source);
      this.spr_u203C_ = source.spr_u258B__u253B_("name", "");
   }
}
