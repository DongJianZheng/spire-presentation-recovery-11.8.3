package com.spire.presentation.packages;

import java.io.IOException;

public class sprbeg implements sprgm {
   private sprbxf spr_u201D_;
   private spriyf spr_u2031_;

   @Override
   public boolean spr_u2506_/* $VF was: spr┆ */(byte[] abyte, byte[] abyte1) {
      try {
         return spruzf.spr_u2544__u224B_/* $VF was: spr╄≋ */(this.spr_u201D_, sprlyf.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte1), abyte);
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sproxl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002L\u0016@\u001bGWV\u0018\u0002\u0013G\u0014M\u0013GWQ\u001eE\u0019C\u0003W\u0005GM\u0002"))
               .append(ioexception.getMessage())
               .toString()
         );
      }
   }

   @Override
   public byte[] spr_u2476_/* $VF was: spr⑶ */(byte[] abyte) {
      try {
         return spruzf.spr_u257B__u2243_/* $VF was: spr╻≃ */(this.spr_u2031_, abyte).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprcnx.spr_u2156__u201C_/* $VF was: spr⅖“ */("9+-'  l1#e)+/*( l6%\"\"$80> ve")).append(ioexception.getMessage()).toString()
         );
      }
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (i) {
         this.spr_u2031_ = (spriyf)sprbj;
      } else {
         this.spr_u201D_ = (sprbxf)sprbj;
      }
   }
}
