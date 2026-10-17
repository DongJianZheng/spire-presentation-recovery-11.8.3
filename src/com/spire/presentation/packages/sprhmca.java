package com.spire.presentation.packages;

import com.spire.presentation.drawing.ExtensionList;
import java.lang.reflect.InvocationTargetException;

public class sprhmca {
   private ExtensionList spr_u2018_ = new ExtensionList();
   private boolean spr_u2020_;
   private boolean spr_u2026_;
   private boolean spr_u203C_;
   private static final String spr_u201D_ = "hf";
   private boolean spr_u2031_;

   public boolean spr_u2122__u2590_/* $VF was: spr™▐ */() {
      return this.spr_u2031_;
   }

   public void spr_u2500__u2590_/* $VF was: spr─▐ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   public boolean spr_u2013__u2590_/* $VF was: spr–▐ */() {
      return this.spr_u203C_;
   }

   public sprhmca(sprhfr sprhfr) {
      this.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
   }

   public void spr_u2516__u2590_/* $VF was: spr┖▐ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public void spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr sprhfr, String s, String s1) {
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1)) != null) {
         this.spr_u2026_ = sprhfrx.spr_u00AE__u253C_/* $VF was: spr®┼ */("hdr", "", true);
         this.spr_u203C_ = sprhfrx.spr_u00AE__u253C_/* $VF was: spr®┼ */("dt", "", true);
         this.spr_u2031_ = sprhfrx.spr_u00AE__u253C_/* $VF was: spr®┼ */("ftr", "", true);
         this.spr_u2020_ = sprhfrx.spr_u00AE__u253C_/* $VF was: spr®┼ */("sldNum", "", true);
         this.spr_u2018_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx);
      } else {
         this.spr_u2042__u2540_/* $VF was: spr⁂╀ */();
      }
   }

   public void spr_u2550__u2590_/* $VF was: spr═▐ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public boolean spr_u258A__u2156_/* $VF was: spr▊⅖ */() {
      return this.spr_u2020_;
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (this.spr_u2026_ || this.spr_u2031_ || this.spr_u2020_ || this.spr_u203C_ || !this.spr_u2018_.isEmpty()) {
         sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("hf", "http://schemas.openxmlformats.org/presentationml/2006/main");
         sprhfrx.spr_u258B__u253A_/* $VF was: spr▋┺ */("hdr", "", this.spr_u2026_, true);
         sprhfrx.spr_u258B__u253A_/* $VF was: spr▋┺ */("dt", "", this.spr_u203C_, true);
         sprhfrx.spr_u258B__u253A_/* $VF was: spr▋┺ */("ftr", "", this.spr_u2031_, true);
         sprhfrx.spr_u258B__u253A_/* $VF was: spr▋┺ */("sldNum", "", this.spr_u2020_, true);
         this.spr_u2018_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx);
      }
   }

   public boolean spr_u2514__u258F_/* $VF was: spr└▏ */() {
      return this.spr_u2026_;
   }

   public void spr_u2042__u2540_/* $VF was: spr⁂╀ */() {
      this.spr_u2018_.spr_u222D_/* $VF was: spr∭ */();
      this.spr_u2026_ = false;
      this.spr_u2031_ = false;
      this.spr_u2020_ = false;
      this.spr_u203C_ = false;
   }

   public sprhmca() {
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      this.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr, "hf", "http://schemas.openxmlformats.org/presentationml/2006/main");
   }

   public void spr_u2156__u2156_/* $VF was: spr⅖⅖ */(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }
}
