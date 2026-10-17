package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprcxq extends sprbgr {
   public String spr_u2018_;
   public String spr_u2020_ = "";
   public sprjgr spr_u2026_;
   public String spr_u203C_ = "";
   public sprqpr spr_u2031_;

   public sprcxq() {
      this.spr_u2018_ = "";
      this.spr_u2026_ = new sprjgr();
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) throws sprpvaa {
      String s = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("chOrder", "", "b");
      this.spr_u2031_ = "b".equals(s) ? sprqpr.spr_u203C_ : sprqpr.spr_u201D_;
      this.spr_u2020_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("moveWith", "", "");
      this.spr_u203C_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("name", "", "");
      this.spr_u2018_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("styleLbl", "", "");
      this.spr_u2026_.spr_u25D0__u253B_/* $VF was: spr◐┻ */(sprhfr, "varLst");
      super.spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr);
   }

   @Override
   public void spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("chOrder", "", this.spr_u2031_ == sprqpr.spr_u203C_ ? "b" : "t", "b");
      sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("moveWith", "", this.spr_u2020_, "");
      sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("name", "", this.spr_u203C_, "");
      sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("styleLbl", "", this.spr_u2018_, "");
      this.spr_u2026_.spr_u2153__u253B_/* $VF was: spr⅓┻ */(sprhfr, "varLst");
      super.spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr);
   }
}
