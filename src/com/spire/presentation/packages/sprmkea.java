package com.spire.presentation.packages;

public class sprmkea extends sprtmea {
   private String spr_u2026_;
   private int spr_u203C_;
   private byte[] spr_u201D_;
   public static final String spr_u2031_ = "iCCP";

   public void spr_u201D__u2013__uFEFF__u2014_/* $VF was: spr”–﻿— */(String s, String s1) {
      this.spr_u2157__u2013__uFEFF__u2014_/* $VF was: spr⅗–﻿— */(s, spriiea.spr_u201D_.spr_u2557__u2513_/* $VF was: spr╗┓ */(s1));
   }

   @Override
   public void spr_u203C__u2013__uFEFF__u2014_/* $VF was: spr‼–﻿— */(sprwkea sprwkea) {
      sprmkea sprmkeax;
      sprmkea sprmkeax__local16_15 = sprmkeax = (sprmkea)sprwkea;
      this.spr_u2026_ = sprmkeax__local16_15.spr_u2026_;
      byte[] abyte = new byte[sprmkeax__local16_15.spr_u201D_.length];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      System.arraycopy(sprmkeax__local16_15.spr_u201D_, 0, this.spr_u201D_, 0, sprmkeax__local16_15.spr_u201D_.length);
   }

   @Override
   public void spr_u253A__u2013__uFEFF__u2014_/* $VF was: spr┺–﻿— */(sprpfea sprpfea) {
      int i = sprafea.spr_u2578__u2013__uFEFF__u2014_/* $VF was: spr╸–﻿— */(sprpfea.spr_u2031_);
      this.spr_u2026_ = spriiea.spr_u201D_.spr_u252C__u215B_/* $VF was: spr┬⅛ */(sprpfea.spr_u2031_, 0, i);
      this.spr_u203C_ = sprpfea.spr_u2031_[i + 1] & 255;
      if (this.spr_u203C_ != 0) {
         throw new sprseea(
            sprmbba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004(\u0002i\u0005&\u000b9\u0014,\u0015:\u000f&\bi\u0000&\u0014i%!\u0013'\r\u001d\u001f9\u0003\u0000%\n6")
         );
      }

      int j = sprpfea.spr_u2031_.length - (i + 2);
      byte[] abyte = new byte[j];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      System.arraycopy(sprpfea.spr_u2031_, i + 2, this.spr_u201D_, 0, j);
   }

   public byte[] spr_u2510__u2013__uFEFF__u2014_/* $VF was: spr┐–﻿— */() {
      return sprafea.spr_u25A0__u2013__uFEFF__u2014_/* $VF was: spr■–﻿— */(this.spr_u201D_, false);
   }

   public String spr_u2121__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr℡﻿—﻿— */() {
      return spriiea.spr_u201D_.spr_u2532__u2518_/* $VF was: spr┲┘ */(this.spr_u2510__u2013__uFEFF__u2014_/* $VF was: spr┐–﻿— */());
   }

   public byte[] spr_u2538__u2013__uFEFF__u2014_/* $VF was: spr┸–﻿— */() {
      return this.spr_u201D_;
   }

   public sprmkea(sprndea sprndea) {
      super("iCCP", sprndea);
   }

   @Override
   public sprpfea spr_u2121__u2013__uFEFF__u2014_/* $VF was: spr℡–﻿— */() {
      sprpfea sprpfeax;
      sprpfea sprpfeax__local61_15 = sprpfeax = this.spr_u2594__u2013__uFEFF__u2014_/* $VF was: spr▔–﻿— */(this.spr_u2026_.length() + this.spr_u201D_.length + 2, true);
      System.arraycopy(sprafea.spr_u2030__u2013__uFEFF__u2014_/* $VF was: spr‰–﻿— */(this.spr_u2026_), 0, sprpfeax__local61_15.spr_u2031_, 0, this.spr_u2026_.length());
      sprpfeax__local61_15.spr_u2031_[this.spr_u2026_.length()] = 0;
      sprpfeax__local61_15.spr_u2031_[this.spr_u2026_.length() + 1] = 0;
      System.arraycopy(this.spr_u201D_, 0, sprpfeax__local61_15.spr_u2031_, this.spr_u2026_.length() + 2, this.spr_u201D_.length);
      return sprpfeax__local61_15;
   }

   public String spr_u2585__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▅﻿—﻿— */() {
      return this.spr_u2026_;
   }

   public int spr_u250B__u2502_/* $VF was: spr┋│ */() {
      return this.spr_u203C_;
   }

   public void spr_u2157__u2013__uFEFF__u2014_/* $VF was: spr⅗–﻿— */(String s, byte[] abyte) {
      this.spr_u2026_ = s;
      this.spr_u201D_ = sprafea.spr_u25A0__u2013__uFEFF__u2014_/* $VF was: spr■–﻿— */(abyte, true);
   }

   @Override
   public sprtfea spr_u215B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅛﻿—﻿— */() {
      return sprtfea.spr_u201D_;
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
