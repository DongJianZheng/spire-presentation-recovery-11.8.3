package com.spire.presentation.packages;

import com.spire.presentation.TextFont;
import java.lang.reflect.InvocationTargetException;

public class sprnkz extends sprhfr {
   private TextFont spr_u2031_;

   @Override
   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() {
      super.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      this.spr_u2031_ = TextFont.spr_u2534__u3027_/* $VF was: spr┴〧 */(this);
   }

   @Override
   public void spr_u2157__u253B_/* $VF was: spr⅗┻ */() throws IllegalAccessException, InvocationTargetException, InstantiationException {
      super.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
      this.spr_u2031_ = new TextFont("Arial");
   }

   public TextFont spr_u2022__u250D_/* $VF was: spr•┍ */() {
      return this.spr_u2031_;
   }

   public void spr_u250B__u2591_/* $VF was: spr┋░ */(TextFont textfont) {
      this.spr_u2031_ = textfont;
   }

   @Override
   public void spr_u254B__u253A_/* $VF was: spr╋┺ */() throws IllegalAccessException, InvocationTargetException, InstantiationException {
      super.spr_u254B__u253A_/* $VF was: spr╋┺ */();
      this.spr_u2031_.spr_u2120__u2539_/* $VF was: spr℠┹ */(this);
   }

   public sprnkz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }
}
