package com.spire.presentation.packages;

public class sprdada implements spryn {
   private boolean spr_u201D_;
   private final sprjdda spr_u2031_;

   public sprdada(sprjdda sprjdda) {
      this.spr_u2031_ = sprjdda;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      throw new sprmmia(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("??,>9$r19\"\u001d:;9.?(>1\u0018=;9~um"));
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      this.spr_u201D_ = (boolean)i;
      this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
   }

   @Override
   public byte[] spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(byte[] abyte, int i, int j) {
      if (this.spr_u201D_) {
         throw new spreica(sprasg.spr_u2156__u201C_/* $VF was: spr⅖“ */("tON\u0000SNSTSAVIIE^\u0000\\OH\u0000oNMR[PJITG"));
      }

      try {
         return this.spr_u2031_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, i, j);
      } catch (sprpjd sprpjd) {
         throw new sprlcia(sprpjd.getMessage());
      }
   }

   @Override
   public byte[] spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(byte[] abyte, int i, int j) {
      if (!this.spr_u201D_) {
         throw new spreica(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00129(v585\"570?/38v:9.v+$=&,?21"));
      }

      try {
         return this.spr_u2031_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, i, j);
      } catch (sprpjd sprpjd) {
         throw new sprlcia(sprpjd.getMessage());
      }
   }
}
