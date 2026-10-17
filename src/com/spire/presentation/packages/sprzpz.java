package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import java.lang.reflect.InvocationTargetException;

public class sprzpz extends sprhfr {
   private sprtmz[] spr_u2031_;

   public sprtmz spr_u2534_/* $VF was: spr┴ */(int i) throws DocumentEditException {
      if (i >= 0 && i <= 9) {
         sprhfr sprhfr = this.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprtmz.spr_u232B_[i], this.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         return new sprtmz(sprhfr);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   @Override
   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() {
      int j = 0;
      super.spr_u2515__u253B_/* $VF was: spr┕┻ */();

      for (int a = 0; j < this.spr_u2031_.length; j = ++a) {
         try {
            this.spr_u2031_[a] = new sprtmz(this.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprtmz.spr_u232B_[a], this.spr_u25A0__u250E_/* $VF was: spr■┎ */()));
         } catch (DocumentEditException documenteditexception) {
            documenteditexception.printStackTrace();
         }
      }
   }

   public sprzpz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
      sprtmz[] asprtmz = new sprtmz[10];
      boolean flag = true;
      this.spr_u2031_ = asprtmz;
   }

   @Override
   public void spr_u254B__u253A_/* $VF was: spr╋┺ */() throws IllegalAccessException, InstantiationException, InvocationTargetException {
      int j = 0;
      this.spr_u322C__u20DD__u253B_/* $VF was: spr㈬⃝┻ */(sprtmz.spr_u232B_, "http://schemas.openxmlformats.org/drawingml/2006/main");

      for (int a = 0; j < this.spr_u2031_.length; j = a) {
         sprhfr ax = this.spr_u25A1__u253B_/* $VF was: spr□┻ */(sprtmz.spr_u232B_[a], this.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         this.spr_u2031_[a++].spr_u2021__u2539_/* $VF was: spr‡┹ */(ax);
      }

      super.spr_u254B__u253A_/* $VF was: spr╋┺ */();
   }
}
