package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;

public class sprggea extends sprtmea {
   private int spr_u00A9_;
   private int spr_u2019_;
   private int spr_u00B6_;
   private int spr_u2018_;
   private int spr_u2020_;
   public static final String spr_u2026_ = "IHDR";
   private int spr_u203C_;
   private int spr_u2031_;

   public void spr_u233C__u2013__uFEFF__u2014_/* $VF was: spr⌼–﻿— */(int i) {
      this.spr_u2019_ = i;
   }

   public int spr_u222F__u2013__uFEFF__u2014_/* $VF was: spr∯–﻿— */() {
      return this.spr_u2019_;
   }

   @Override
   public sprtfea spr_u215B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅛﻿—﻿— */() {
      return sprtfea.spr_u2026_;
   }

   public int spr_u21A1__u224B_/* $VF was: spr↡≋ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u203C__u2013__uFEFF__u2014_/* $VF was: spr‼–﻿— */(sprwkea sprwkea) {
      sprggea sprggeax;
      sprggea sprggeax__local35_15 = sprggeax = (sprggea)sprwkea;
      this.spr_u00B6_ = sprggeax__local35_15.spr_u00B6_;
      this.spr_u2018_ = sprggeax__local35_15.spr_u2018_;
      this.spr_u2019_ = sprggeax__local35_15.spr_u2019_;
      this.spr_u2020_ = sprggeax__local35_15.spr_u2020_;
      this.spr_u203C_ = sprggeax__local35_15.spr_u203C_;
      this.spr_u2031_ = sprggeax__local35_15.spr_u2031_;
      this.spr_u00A9_ = sprggeax__local35_15.spr_u00A9_;
   }

   public void spr_u251A__u2013__uFEFF__u2014_/* $VF was: spr┚–﻿— */(int i) {
      this.spr_u2018_ = i;
   }

   public int spr_u2155__u2013__uFEFF__u2014_/* $VF was: spr⅕–﻿— */() {
      return this.spr_u203C_;
   }

   public void spr_u3181__u2013__uFEFF__u2014_/* $VF was: sprㆁ–﻿— */(int i) {
      this.spr_u203C_ = i;
   }

   public int spr_u2581__u2013__uFEFF__u2014_/* $VF was: spr▁–﻿— */() {
      return this.spr_u2031_;
   }

   public int spr_u215F__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅟﻿—﻿— */() {
      return this.spr_u00B6_;
   }

   public int spr_u2590__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▐﻿—﻿— */() {
      return this.spr_u00A9_;
   }

   public void spr_u2545__u2013__uFEFF__u2014_/* $VF was: spr╅–﻿— */(int i) {
      this.spr_u2031_ = i;
   }

   public sprggea(sprndea sprndea) {
      super("IHDR", sprndea);
   }

   public void spr_u2588__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr█﻿—﻿— */(int i) {
      this.spr_u2020_ = i;
   }

   public int spr_u25A6__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▦﻿—﻿— */() {
      return this.spr_u2020_;
   }

   @Override
   public sprpfea spr_u2121__u2013__uFEFF__u2014_/* $VF was: spr℡–﻿— */() {
      sprpfea sprpfea = new sprpfea(13, sprafea.spr_u2020_, true);
      int i = 0;
      spriiea.spr_u257F__u2013__uFEFF__u2014_/* $VF was: spr╿–﻿— */(this.spr_u00B6_, sprpfea.spr_u2031_, i);
      i += 4;
      spriiea.spr_u257F__u2013__uFEFF__u2014_/* $VF was: spr╿–﻿— */(this.spr_u2018_, sprpfea.spr_u2031_, i);
      i += 4;
      int j1 = i;
      byte b4 = (byte)this.spr_u2019_;
      i++;
      sprpfea.spr_u2031_[j1] = b4;
      int i1 = i;
      byte b3 = (byte)this.spr_u2020_;
      i++;
      sprpfea.spr_u2031_[i1] = b3;
      int l = i;
      byte b2 = (byte)this.spr_u203C_;
      i++;
      sprpfea.spr_u2031_[l] = b2;
      int k = i;
      byte b1 = (byte)this.spr_u2031_;
      i++;
      sprpfea.spr_u2031_[k] = b1;
      int j = i;
      byte b0 = (byte)this.spr_u00A9_;
      i++;
      sprpfea.spr_u2031_[j] = b0;
      return sprpfea;
   }

   public void spr_u2557__u2013__uFEFF__u2014_/* $VF was: spr╗–﻿— */(int i) {
      this.spr_u00A9_ = i;
   }

   @Override
   public void spr_u253A__u2013__uFEFF__u2014_/* $VF was: spr┺–﻿— */(sprpfea sprpfea) {
      if (sprpfea.spr_u203C_ != 13) {
         throw new sprseea(
            new StringBuilder().insert(0, sprfym.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u001a^[s?r)\u001a\u0017_\u0015\u001a")).append(sprpfea.spr_u203C_).toString()
         );
      }

      ByteArrayInputStream bytearrayinputstream;
      ByteArrayInputStream bytearrayinputstream1 = bytearrayinputstream = sprpfea.spr_u215A__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅚﻿—﻿— */();
      this.spr_u00B6_ = spriiea.spr_u322C__u20DD__u2013__uFEFF__u2014_/* $VF was: spr㈬⃝–﻿— */(bytearrayinputstream);
      this.spr_u2018_ = spriiea.spr_u322C__u20DD__u2013__uFEFF__u2014_/* $VF was: spr㈬⃝–﻿— */(bytearrayinputstream);
      this.spr_u2019_ = spriiea.spr_u2446__u2013__uFEFF__u2014_/* $VF was: spr⑆–﻿— */(bytearrayinputstream);
      this.spr_u2020_ = spriiea.spr_u2446__u2013__uFEFF__u2014_/* $VF was: spr⑆–﻿— */(bytearrayinputstream);
      this.spr_u203C_ = spriiea.spr_u2446__u2013__uFEFF__u2014_/* $VF was: spr⑆–﻿— */(bytearrayinputstream);
      this.spr_u2031_ = spriiea.spr_u2446__u2013__uFEFF__u2014_/* $VF was: spr⑆–﻿— */(bytearrayinputstream);
      this.spr_u00A9_ = spriiea.spr_u2446__u2013__uFEFF__u2014_/* $VF was: spr⑆–﻿— */(bytearrayinputstream1);
   }

   public void spr_u2595__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▕﻿—﻿— */(int i) {
      this.spr_u00B6_ = i;
   }

   public boolean equals(java.lang.Object arg0) {
      boolean recoveredValue0 = super.equals((java.lang.Object)(arg0));
      return recoveredValue0;
   }

   public int hashCode() {
      int recoveredValue0 = super.hashCode();
      return (int)(recoveredValue0);
   }

}
