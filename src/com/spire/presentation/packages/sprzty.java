package com.spire.presentation.packages;

@sprtea
public class sprzty {
   private static final sprusca spr_u2031_;

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "bldP";
      astring[1] = "bldDgm";
      astring[2] = "bldOleChart";
      spr_u2031_ = new sprusca(astring);
   }

   public static void spr_u224B__u258E_/* $VF was: spr≋▎ */(sprgst sprgst, sprgyx sprgyx, spryvx spryvx) {
      if (sprgst != null) {
         if (sprgst.spr_u2517__u2551_/* $VF was: spr┗║ */() != null && sprgst.spr_u2517__u2551_/* $VF was: spr┗║ */().spr_u2587__u254B_/* $VF was: spr▇╋ */().length != 0) {
            sprzzx sprzzx = new sprzzx();
            sprgyx.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprzzx);
            sprgvx[] a = sprgst.spr_u2517__u2551_/* $VF was: spr┗║ */().spr_u2587__u254B_/* $VF was: spr▇╋ */();
            int i = a.length;

            int ax;
            for (int k = ax = 0; k < i; k = ++ax) {
               sprgvx sprgvx = a[ax];
               switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
                  case 0:

                     sprety.spr_u2593__u258E_/* $VF was: spr▓▎ */((sprept)sprgvx.spr_u2514__u2022_/* $VF was: spr└• */(), sprzzx, spryvx);
                     break;
                  case 1:
                     sprety.spr_u257A__u258E_/* $VF was: spr╺▎ */((sprovt)sprgvx.spr_u2514__u2022_/* $VF was: spr└• */(), sprzzx, spryvx);
                     break;
                  case 2:
                     sprety.spr_u2013__u258E_/* $VF was: spr–▎ */((sprykt)sprgvx.spr_u2514__u2022_/* $VF was: spr└• */(), sprzzx, spryvx);
               }
            }
         }
      }
   }
}
