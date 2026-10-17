package com.spire.presentation.packages;

public class sprhkea extends sprdeea {
   public static final String spr_u2122_ = "tEXt";

   @Override
   public void spr_u203C__u2013__uFEFF__u2014_/* $VF was: spr‼–﻿— */(sprwkea sprwkea) {
      sprhkea sprhkeax;
      sprhkea sprhkeax__local9_15 = sprhkeax = (sprhkea)sprwkea;
      this.spr_u00B6_ = sprhkeax__local9_15.spr_u00B6_;
      this.spr_u201C_ = sprhkeax__local9_15.spr_u201C_;
   }

   public sprhkea(sprndea sprndea) {
      super("tEXt", sprndea);
   }

   @Override
   public void spr_u253A__u2013__uFEFF__u2014_/* $VF was: spr┺–﻿— */(sprpfea sprpfea) {
      int i;
      int j = i = 0;

      while (true) {
         if (j >= sprpfea.spr_u2031_.length) {
            break;
         }

         if (sprpfea.spr_u2031_[i] == 0) {
            break;
         }

         j = ++i;
      }

      this.spr_u00B6_ = spriiea.spr_u201D_.spr_u252C__u215B_/* $VF was: spr┬⅛ */(sprpfea.spr_u2031_, 0, i++);
      this.spr_u201C_ = i < sprpfea.spr_u2031_.length ? spriiea.spr_u201D_.spr_u252C__u215B_/* $VF was: spr┬⅛ */(sprpfea.spr_u2031_, i, sprpfea.spr_u2031_.length - i) : "";
   }

   @Override
   public sprpfea spr_u2121__u2013__uFEFF__u2014_/* $VF was: spr℡–﻿— */() {
      if (this.spr_u00B6_.isEmpty()) {
         throw new sprseea(sprbnq.spr_u2156__u201C_/* $VF was: spr⅖“ */("Wy{h#\u007fkimw#wfe#qvow<ay#rlr#ynlwe"));
      }

      byte[] abyte = spriiea.spr_u201D_
         .spr_u2557__u2513_/* $VF was: spr╗┓ */(new StringBuilder().insert(0, this.spr_u00B6_).append(sprhyo.spr_u2156__u201C_/* $VF was: spr⅖“ */(")")).append(this.spr_u201C_).toString());
      sprpfea sprpfea = this.spr_u2594__u2013__uFEFF__u2014_/* $VF was: spr▔–﻿— */(abyte.length, false);
      sprpfea.spr_u2031_ = abyte;
      return sprpfea;
   }
}
