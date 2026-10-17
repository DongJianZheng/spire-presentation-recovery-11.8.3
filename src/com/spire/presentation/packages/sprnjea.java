package com.spire.presentation.packages;

public class sprnjea extends sprtmea {
   public static final int spr_u00B6_ = 2;
   public static final String spr_u2018_ = "sRGB";
   private int spr_u2020_;
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 1;
   public static final int spr_u2031_ = 0;

   @Override
   public void spr_u253A__u2013__uFEFF__u2014_/* $VF was: spr┺–﻿— */(sprpfea sprpfea) {
      if (sprpfea.spr_u203C_ != 1) {
         throw new sprseea(
            new StringBuilder().insert(0, sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u0018rYu\u0011c\u0017}Yz\u001cx\u001eb\u00116")).append(sprpfea).toString()
         );
      }

      this.spr_u2020_ = spriiea.spr_u2339__u2013__uFEFF__u2014_/* $VF was: spr⌹–﻿— */(sprpfea.spr_u2031_, 0);
   }

   public int spr_u2523__u2013__uFEFF__u2014_/* $VF was: spr┣–﻿— */() {
      return this.spr_u2020_;
   }

   public void spr_u2511__u2013__uFEFF__u2014_/* $VF was: spr┑–﻿— */(int i) {
      this.spr_u2020_ = i;
   }

   @Override
   public sprtfea spr_u215B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅛﻿—﻿— */() {
      return sprtfea.spr_u201D_;
   }

   public sprnjea(sprndea sprndea) {
      super("sRGB", sprndea);
   }

   @Override
   public sprpfea spr_u2121__u2013__uFEFF__u2014_/* $VF was: spr℡–﻿— */() {
      Object object = null;
      sprpfea sprpfea = this.spr_u2594__u2013__uFEFF__u2014_/* $VF was: spr▔–﻿— */(1, true);
      sprpfea.spr_u2031_[0] = (byte)this.spr_u2020_;
      return sprpfea;
   }

   @Override
   public void spr_u203C__u2013__uFEFF__u2014_/* $VF was: spr‼–﻿— */(sprwkea sprwkea) {
      sprnjea sprnjea = (sprnjea)sprwkea;
      this.spr_u2020_ = sprnjea.spr_u2020_;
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
