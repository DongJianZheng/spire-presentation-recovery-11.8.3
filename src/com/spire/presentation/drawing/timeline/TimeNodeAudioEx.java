package com.spire.presentation.drawing.timeline;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.DocumentReadException;
import com.spire.presentation.packages.spredz;
import com.spire.presentation.packages.sprfrca;
import com.spire.presentation.packages.sprgfja;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprrbca;
import com.spire.presentation.packages.sprzdja;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.InvocationTargetException;

public class TimeNodeAudioEx extends TimeNodeMedia {
   public boolean spr_u203C_ = false;
   public sprrbca spr_u201D_;
   public ActiveSlide spr_u2031_;

   public byte[] getAudioData() {
      String a = this.spr_u2020_.spr_u201C_;
      spredz ax = this.spr_u2031_.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u251A_/* $VF was: spr┚ */(a);
      return (byte[])this.spr_u2157__u2539_/* $VF was: spr⅗┹ */()
         .spr_u322B__u20E1__u2154_/* $VF was: spr㈫⃡⅔ */()
         .spr_u21A0__u3004_/* $VF was: spr↠〄 */(ax.spr_u2504__u21C7_/* $VF was: spr┄⇇ */())
         .spr_u2541__u2539_/* $VF was: spr╁┹ */()
         .clone();
   }

   public void spr_u2243__u253A_/* $VF was: spr≃┺ */(sprzdja sprzdja) throws Exception {
      String a = this.spr_u2020_.spr_u201C_;
      spredz ax = this.spr_u2031_.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u251A_/* $VF was: spr┚ */(a);
      sprfrca sprfrca = this.spr_u2157__u2539_/* $VF was: spr⅗┹ */().spr_u322B__u20E1__u2154_/* $VF was: spr㈫⃡⅔ */().spr_u21A0__u3004_/* $VF was: spr↠〄 */(ax.spr_u2504__u21C7_/* $VF was: spr┄⇇ */());
      sprgfja sprgfja = sprzdja.spr_u2503__u2326__uFEFF__u2014_/* $VF was: spr┃⌦﻿— */();
      byte[] abyte1 = new byte[Integer.valueOf(String.valueOf(sprgfja.spr_u2031__u2013_/* $VF was: spr‱– */()))];
      boolean flag = true;
      byte[] axx = abyte1;
      sprgfja.spr_u2586__u00AC_/* $VF was: spr▆¬ */(axx, 0, axx.length);
      sprfrca.spr_u2503__u2158_/* $VF was: spr┃⅘ */(axx);
      this.spr_u2020_.spr_u203B_ = sprzdja.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
   }

   public String getSoundName() {
      String s = "";
      s = this.spr_u2020_.spr_u203B_;
      return this.spr_u2020_.spr_u203B_;
   }

   public boolean isMute() {
      return this.spr_u2026_;
   }

   public void setAudioData(File file1) throws Exception {
      String a = this.spr_u2020_.spr_u201C_;
      spredz ax = this.spr_u2031_.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u251A_/* $VF was: spr┚ */(a);
      sprfrca sprfrca = this.spr_u2157__u2539_/* $VF was: spr⅗┹ */().spr_u322B__u20E1__u2154_/* $VF was: spr㈫⃡⅔ */().spr_u21A0__u3004_/* $VF was: spr↠〄 */(ax.spr_u2504__u21C7_/* $VF was: spr┄⇇ */());
      FileInputStream fileinputstream = new FileInputStream(file1);
      byte[] abyte1 = new byte[fileinputstream.available()];
      boolean flag = true;
      byte[] axx = abyte1;
      fileinputstream.read(abyte1);
      sprfrca.spr_u2503__u2158_/* $VF was: spr┃⅘ */(axx);
      this.spr_u2020_.spr_u203B_ = file1.getName();
   }

   public void isMute(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   public void setVolume(float f) {
      if (f < 0.0F) {
         this.spr_u2018_ = 0.0F;
      } else if (f > 1.0) {
         this.spr_u2018_ = 1.0F;
      } else {
         this.spr_u2018_ = f;
      }
   }

   public float getVolume() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) throws IllegalAccessException, DocumentReadException, InstantiationException, InvocationTargetException {
      this.spr_u2511__u2539_/* $VF was: spr┑┹ */(sprhfr, "cMediaNode", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u203C_ = sprhfr.spr_u00AE__u253C_/* $VF was: spr®┼ */("isNarration", "", false);
   }

   public sprrbca spr_u2157__u2539_/* $VF was: spr⅗┹ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      this.spr_u2517__u2539_/* $VF was: spr┗┹ */(sprhfr, "cMediaNode", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      sprhfr.spr_u258B__u253A_/* $VF was: spr▋┺ */("isNarration", "", this.spr_u203C_, false);
   }

   public void spr_u25A8__u2539_/* $VF was: spr▨┹ */(sprrbca sprrbca) {
      this.spr_u201D_ = sprrbca;
   }
}
