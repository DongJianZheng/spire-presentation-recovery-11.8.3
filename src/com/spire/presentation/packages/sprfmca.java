package com.spire.presentation.packages;

import com.spire.presentation.FontScheme;
import com.spire.presentation.IActivePresentation;
import com.spire.presentation.Presentation;
import com.spire.presentation.drawing.ColorScheme;
import com.spire.presentation.drawing.ExtensionList;
import com.spire.presentation.drawing.FormatScheme;
import java.lang.reflect.InvocationTargetException;

public class sprfmca implements IActivePresentation {
   private ExtensionList spr_u2020_;
   public FontScheme spr_u2026_;
   public FormatScheme spr_u203C_;
   private IActivePresentation spr_u201D_;
   public ColorScheme spr_u2031_;

   public sprfmca(IActivePresentation iactivepresentation) {
      this.spr_u201D_ = iactivepresentation;
      this.spr_u2031_ = new ColorScheme(this);
      this.spr_u2026_ = new FontScheme();
      this.spr_u203C_ = new FormatScheme(this);
      this.spr_u2020_ = new ExtensionList();
   }

   public void spr_u2587__u2539_(sprhfr sprhfr, String s, String s1) {
      sprhfr sprhfrx = sprhfr.spr_u2120__u253A_(s, s1);
      this.spr_u2527__u2539_(sprhfrx);
   }

   public void spr_u25A6__u2539_(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_(s, s1);
      this.spr_u2120__u2539_(sprhfrx);
   }

   @Override
   public Presentation getPresentation() throws Exception {
      return this.spr_u201D_.getPresentation();
   }


   private void spr_u2120__u2539_(sprhfr target) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      this.spr_u2031_.spr_u25A6__u2539_(target, "clrScheme", a);
      this.spr_u2026_.spr_u25A6__u2539_(target, "fontScheme", a);
      this.spr_u203C_.spr_u25A6__u2539_(target, "fmtScheme", a);
      this.spr_u2020_.spr_u2021__u2539_(target);
   }

   private void spr_u2527__u2539_(sprhfr source) {
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      this.spr_u2031_.spr_u2587__u2539_(source, "clrScheme", a);
      this.spr_u2026_.spr_u2587__u2539_(source, "fontScheme", a);
      this.spr_u203C_.spr_u2587__u2539_(source, "fmtScheme", a);
      this.spr_u2020_.spr_u2504__u2538_(source);
   }
}
