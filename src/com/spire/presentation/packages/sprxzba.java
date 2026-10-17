package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprxzba {
   public sprszba spr_u203C_;
   public static String spr_u201D_ = "externalData";
   public String spr_u2031_;

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2031_ = sprhfr.spr_u258B__u253B_/* $VF was: spr▋┻ */("id", "http://schemas.openxmlformats.org/officeDocument/2006/relationships");
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprszba.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u203C_ = new sprszba();
         this.spr_u203C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx;
      label22: {
         try {
            sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         } catch (IllegalAccessException illegalaccessexception) {
            sprhfrx = sprhfr;
            illegalaccessexception.printStackTrace();
            break label22;
         } catch (InvocationTargetException invocationtargetexception) {
            sprhfrx = sprhfr;
            invocationtargetexception.printStackTrace();
            break label22;
         } catch (InstantiationException instantiationexception) {
            sprhfrx = sprhfr;
            instantiationexception.printStackTrace();
            break label22;
         }

         sprhfrx = sprhfr;
      }

      sprhfrx.spr_u252E__u253B_/* $VF was: spr┮┻ */("id", "http://schemas.openxmlformats.org/officeDocument/2006/relationships", this.spr_u2031_);
      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }
   }
}
