package com.spire.presentation.packages;

@sprtea
public class sprgkn implements sprdr {
   @Override
   public void dispose() {
   }

   @Override
   public sprxy spr_uFEFF__u2014__u00A9_/* $VF was: spr﻿—© */(String s, byte[] abyte, int i) {
      if (s == null) {
         throw new NullPointerException("fontId");
      } else if (abyte == null) {
         throw new NullPointerException(sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cl\u0014w8o\u0015a"));
      } else {
         return new sprfrn(abyte, i);
      }
   }

   @Override
   public sprxy spr_uFE3B__u00A9_/* $VF was: spr︻© */(String s, int i) {
      if (s == null) {
         throw new NullPointerException(sprizc.spr_u2156__u201C_/* $VF was: spr⅖“ */("zqrjL\u007fhv"));
      } else {
         return new sprfrn(s, i);
      }
   }

   public static sprdr spr_u2447__u203B_/* $VF was: spr⑇※ */() {
      return new sprtin(new sprgkn());
   }
}
