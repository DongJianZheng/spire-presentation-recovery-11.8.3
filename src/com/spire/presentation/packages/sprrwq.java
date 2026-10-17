package com.spire.presentation.packages;

import com.spire.presentation.AppException;

public class sprrwq extends sprkyq {
   public static final String spr_u00AE_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/diagramQuickStyle";
   public static final String spr_u201C_ = "http://schemas.openxmlformats.org/drawingml/2006/main";
   public static sprpyy spr_u2018_;
   public static final String spr_u2020_ = "urn:microsoft.com/office/officeart/2005/8/quickstyle/simple1";
   public sprgyq spr_u203C_ = new sprgyq();
   public static final String spr_u201D_ = "http://schemas.openxmlformats.org/drawingml/2006/diagram";

   @Override
   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() throws sprpvaa {
      this.spr_u203C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(this.spr_u252F__u253B_/* $VF was: spr┯┻ */());
      super.spr_u2515__u253B_/* $VF was: spr┕┻ */();
   }

   public sprrwq(sprqkz sprqkz) {
      super(sprqkz);
   }

   @Override
   public void spr_u254B__u253A_/* $VF was: spr╋┺ */() throws Exception {
      super.spr_u254B__u253A_/* $VF was: spr╋┺ */();
   }

   static {
      try {
         spr_u2018_ = new sprpyy("http://schemas.openxmlformats.org/drawingml/2006/diagram", sprhfr.class);
         spr_u2018_.spr_u2031_ = "DiagramStyleDocument";
         spr_u2018_.spr_u2529__u2590_/* $VF was: spr┩▐ */("http://schemas.openxmlformats.org/drawingml/2006/diagram", sprawq.spr_u201D_[0], sprwbr.class);
      } catch (NoSuchMethodException nosuchmethodexception) {
         nosuchmethodexception.printStackTrace();
      } catch (AppException appexception) {
         appexception.printStackTrace();
      }
   }

   @Override
   public sprpyy spr_u2586__u253B_/* $VF was: spr▆┻ */() {
      return spr_u2018_;
   }
}
