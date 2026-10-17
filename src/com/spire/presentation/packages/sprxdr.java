package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprxdr extends sprbgr {
   public sprpjr spr_u203C_obj;
   public String spr_u2026_;
   public String spr_u203C_ = "http://schemas.openxmlformats.org/drawingml/2006/diagram";
   public String spr_u2031_ = "";

   public sprxdr() {
      this.spr_u2026_ = "";
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) throws sprpvaa {
      this.spr_u203C_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("minVer", "", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
      this.spr_u2031_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("uniqueId", "", "");
      this.spr_u2026_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("defStyle", "", "");
      super.spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr);
   }

   @Override
   public void spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("minVer", "", this.spr_u203C_, "http://schemas.openxmlformats.org/drawingml/2006/diagram");
      sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("uniqueId", "", this.spr_u2031_, "");
      sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("defStyle", "", this.spr_u2026_, "");
      super.spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr);
   }
}
