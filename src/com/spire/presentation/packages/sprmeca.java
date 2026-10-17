package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprmeca {
   public int spr_u203C_;
   public static sprvqz spr_u201D_;
   public static String spr_u2031_ = "lblAlgn";

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) {
      sprhfr sprhfrx;
      label18: {
         try {
            sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         } catch (IllegalAccessException illegalaccessexception) {
            sprhfrx = sprhfr;
            illegalaccessexception.printStackTrace();
            break label18;
         } catch (InvocationTargetException invocationtargetexception) {
            sprhfrx = sprhfr;
            invocationtargetexception.printStackTrace();
            break label18;
         } catch (InstantiationException instantiationexception) {
            sprhfrx = sprhfr;
            instantiationexception.printStackTrace();
            break label18;
         }

         sprhfrx = sprhfr;
      }

      sprhfrx.spr_u25CD__u253B_/* $VF was: spr◍┻ */(spr_u201D_, "val", "", this.spr_u203C_);
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u203C_ = sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u201D_, "val", "", 0);
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "ctr";
      astring[1] = "l";
      astring[2] = "r";
      spr_u201D_ = new sprvqz(astring);
   }
}
