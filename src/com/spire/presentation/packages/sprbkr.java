package com.spire.presentation.packages;

import com.spire.presentation.DocumentReadException;

public class sprbkr extends sprepr {
   public sprbkr(spronr spronr, spronr[] aspronr) {
      sprwvq sprwvq = new sprwvq(null);
      sprhfr sprhfr = null;
      sprhfr = (sprhfr)sprwvq.spr_u2156__u253B_/* $VF was: spr⅖┻ */(1, "custGeom", "http://schemas.openxmlformats.org/drawingml/2006/main");
      sprhfr sprhfrx = null;
      sprhfrx = (sprhfr)sprwvq.spr_u2156__u253B_/* $VF was: spr⅖┻ */(1, "pathLst", "http://schemas.openxmlformats.org/drawingml/2006/main");
      sprhfr sprhfrxx = null;
      sprhfrxx = (sprhfr)sprwvq.spr_u2156__u253B_/* $VF was: spr⅖┻ */(1, "path", "http://schemas.openxmlformats.org/drawingml/2006/main");

      int a;
      for (int j = a = 0; j < aspronr.length; j = a) {
         String s = a == 0 ? "moveTo" : "lnTo";
         sprhfr sprhfrxxx = null;
         sprhfrxxx = (sprhfr)sprwvq.spr_u2156__u253B_/* $VF was: spr⅖┻ */(1, s, "http://schemas.openxmlformats.org/drawingml/2006/main");
         sprhfr sprhfrxxxx = null;
         sprhfrxxxx = (sprhfr)sprwvq.spr_u2156__u253B_/* $VF was: spr⅖┻ */(1, "pt", "http://schemas.openxmlformats.org/drawingml/2006/main");
         sprhfrxxxx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */(
            "x", Integer.toString((int)(aspronr[a].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - spronr.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) * 12700)
         );
         sprhfrxxxx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("y", Integer.toString((int)(aspronr[a].spr_u3181_() - spronr.spr_u3181_()) * 12700));
         sprhfrxxx.spr_u2554__u253B_/* $VF was: spr╔┻ */(sprhfrxxxx);
         a++;
         sprhfrxx.spr_u2554__u253B_/* $VF was: spr╔┻ */(sprhfrxxx);
      }

      sprhfrx.spr_u2554__u253B_/* $VF was: spr╔┻ */(sprhfrxx);
      sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(sprhfrx);

      try {
         this.spr_u2527__u2539_/* $VF was: spr┧┹ */(sprhfr);
      } catch (DocumentReadException documentreadexception) {
         documentreadexception.printStackTrace();
      }
   }
}
