package com.spire.presentation.packages;

import com.spire.presentation.AppException;

public class sprdyq extends sprkyq {
   public static final String spr_u201C_ = "http://schemas.microsoft.com/office/drawing/2008/diagram";
   public static final String spr_u2018_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/diagramData";
   public static final String spr_u2020_ = "http://schemas.openxmlformats.org/drawingml/2006/diagram";
   public sprdrr spr_u2026_ = new sprdrr();
   public static sprpyy spr_u203C_;
   public static final String spr_u201D_ = "http://schemas.openxmlformats.org/drawingml/2006/main";

   static {
      try {
         spr_u203C_ = new sprpyy("http://schemas.openxmlformats.org/drawingml/2006/diagram", sprhfr.class);
         spr_u203C_.spr_u2031_ = "DiagramDataDocument";
         spr_u203C_.spr_u2529__u2590_/* $VF was: spr┩▐ */("http://schemas.openxmlformats.org/drawingml/2006/diagram", spraar.spr_u201D_[0], spraar.class);
         spr_u203C_.spr_u2529__u2590_/* $VF was: spr┩▐ */("http://schemas.openxmlformats.org/drawingml/2006/main", sprbiz.spr_u2031_, sprbiz.class);
         spr_u203C_.spr_u2529__u2590_/* $VF was: spr┩▐ */("http://schemas.openxmlformats.org/drawingml/2006/diagram", sprecz.spr_u201D_, sprecz.class);
      } catch (NoSuchMethodException nosuchmethodexception) {
         nosuchmethodexception.printStackTrace();
      } catch (AppException appexception) {
         appexception.printStackTrace();
      }
   }

   @Override
   public sprpyy spr_u2586__u253B_/* $VF was: spr▆┻ */() {
      return spr_u203C_;
   }

   public sprdyq(sprqkz sprqkz) {
      super(sprqkz);
   }

   @Override
   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() throws sprpvaa {
      this.spr_u2026_.spr_u2504__u2538_/* $VF was: spr┄┸ */(this.spr_u252F__u253B_/* $VF was: spr┯┻ */());
      super.spr_u2515__u253B_/* $VF was: spr┕┻ */();
   }

   @Override
   public void spr_u254B__u253A_/* $VF was: spr╋┺ */() throws Exception {
      this.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
      this.spr_u2026_.spr_u2505__u253B_/* $VF was: spr┅┻ */(this);
      super.spr_u254B__u253A_/* $VF was: spr╋┺ */();
   }
}
