package com.spire.presentation.packages;

@sprtea
public class sprzco extends sprwbo {
   private boolean spr_u201D_;
   private String spr_u2031_;

   @sprtea
   @Override
   public void spr_u257C__u2510_/* $VF was: spr╼┐ */(spryjn spryjn) {
      spryjn.spr_u2327__u250A_/* $VF was: spr⌧┊ */(spriai.spr_u2156__u201C_/* $VF was: spr⅖“ */("$)Y5"), this.spr_u2031_, true);
      if (this.spr_u201D_) {
         spryjn.spr_u257D__u250A_/* $VF was: spr╽┊ */(sprxik.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00134O0]\r"), true);
      }
   }

   @sprtea
   public sprzco(String s, boolean i) {
      if (s == null) {
         throw new NullPointerException("uri");
      }

      this.spr_u2031_ = spr_u2547__u2510_/* $VF was: spr╇┐ */(s);
      this.spr_u201D_ = (boolean)i;
   }

   @sprtea
   @Override
   public String spr_u00B6__u2510_/* $VF was: spr¶┐ */() {
      return spriai.spr_u2156__u201C_/* $VF was: spr⅖“ */(")Y5");
   }

   @sprtea
   public sprzco(String s) {
      this(s, false);
   }

   @sprtea
   public static String spr_u2547__u2510_/* $VF was: spr╇┐ */(String s) {
      try {
         sprspga sprspga;
         if ((sprspga = new sprspga(s, 0)).spr_u2584__u2022__uFEFF__u2014_/* $VF was: spr▄•﻿— */()) {
            return sprspga.spr_u25CF__u2022__uFEFF__u2014_/* $VF was: spr●•﻿— */()
               ? sprspga.spr_u25A5__u2022__uFEFF__u2014_/* $VF was: spr▥•﻿— */()
               : sprspga.spr_u2023__uFE3B__uFEFF__u2014_/* $VF was: spr‣︻﻿— */(sprspga.spr_u2019__u2023__uFEFF__u2014_/* $VF was: spr’‣﻿— */(sprspga.spr_u25A5__u2022__uFEFF__u2014_/* $VF was: spr▥•﻿— */()));
         } else {
            return sprspga.spr_u2023__uFE3B__uFEFF__u2014_/* $VF was: spr‣︻﻿— */(s);
         }
      } catch (Exception exception) {
         return s;
      }
   }
}
