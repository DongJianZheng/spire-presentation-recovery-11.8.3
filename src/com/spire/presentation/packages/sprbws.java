package com.spire.presentation.packages;

import com.spire.presentation.drawing.ColorFormat;

public class sprbws {
   private static final sprusca spr_u2031_;

   public static void spr_u2517__u2556_/* $VF was: spr┗╖ */(Object object, sprvwt sprvwt) throws Exception {
      if (object instanceof String) {
         ((sprstt)sprvwt.spr_u2503__u2551_/* $VF was: spr┃║ */().spr_u25A7__u2506_/* $VF was: spr▧┆ */("strVal").spr_u2514__u2022_/* $VF was: spr└• */()).spr_u2591__u2554_/* $VF was: spr░╔ */((String)object);
      } else if (object instanceof Integer) {
         ((spramt)sprvwt.spr_u2503__u2551_/* $VF was: spr┃║ */().spr_u25A7__u2506_/* $VF was: spr▧┆ */("intVal").spr_u2514__u2022_/* $VF was: spr└• */())
            .spr_u252B__u2555_/* $VF was: spr┫╕ */((Integer)object);
      } else if (object instanceof Float) {
         ((sprhtt)sprvwt.spr_u2503__u2551_/* $VF was: spr┃║ */().spr_u25A7__u2506_/* $VF was: spr▧┆ */("fltVal").spr_u2514__u2022_/* $VF was: spr└• */()).spr_u2543__u2554_/* $VF was: spr╃╔ */((Float)object);
      } else if (object instanceof Boolean) {
         ((sprlqt)sprvwt.spr_u2503__u2551_/* $VF was: spr┃║ */().spr_u25A7__u2506_/* $VF was: spr▧┆ */("boolVal").spr_u2514__u2022_/* $VF was: spr└• */())
            .spr_u3027__u2551_/* $VF was: spr〧║ */((Boolean)object);
      } else if (object instanceof ColorFormat) {
         sprhpw sprhpw = (sprhpw)sprvwt.spr_u2503__u2551_/* $VF was: spr┃║ */().spr_u25A7__u2506_/* $VF was: spr▧┆ */("clrVal").spr_u2514__u2022_/* $VF was: spr└• */();
         sprmsr.spr_u232D__u2543_/* $VF was: spr⌭╃ */((ColorFormat)object, sprhpw);
      } else {
         throw new Exception();
      }
   }

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "strVal";
      astring[1] = "intVal";
      astring[2] = "fltVal";
      astring[3] = "boolVal";
      astring[4] = "clrVal";
      spr_u2031_ = new sprusca(astring);
   }

   public static Object spr_u258E__u2556_/* $VF was: spr▎╖ */(sprvwt sprvwt) throws Exception {
      switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprvwt.spr_u2540_/* $VF was: spr╀ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
         case 0:

            return ((sprstt)sprvwt.spr_u2540_/* $VF was: spr╀ */().spr_u2514__u2022_/* $VF was: spr└• */()).spr_u2157__u2555_/* $VF was: spr⅗╕ */();
         case 1:
            return ((spramt)sprvwt.spr_u2540_/* $VF was: spr╀ */().spr_u2514__u2022_/* $VF was: spr└• */()).spr_u2157__u2555_/* $VF was: spr⅗╕ */();
         case 2:
            return ((sprhtt)sprvwt.spr_u2540_/* $VF was: spr╀ */().spr_u2514__u2022_/* $VF was: spr└• */()).spr_u2157__u2555_/* $VF was: spr⅗╕ */();
         case 3:
            return ((sprlqt)sprvwt.spr_u2540_/* $VF was: spr╀ */().spr_u2514__u2022_/* $VF was: spr└• */()).spr_u2157__u2555_/* $VF was: spr⅗╕ */();
         case 4:
            sprhpw sprhpw = (sprhpw)sprvwt.spr_u2540_/* $VF was: spr╀ */().spr_u2514__u2022_/* $VF was: spr└• */();
            ColorFormat colorformat = new ColorFormat(null);
            sprmsr.spr_u21AE__u2543_/* $VF was: spr↮╃ */(colorformat, sprhpw);
            return colorformat;
         default:
            throw new Exception();
      }
   }
}
