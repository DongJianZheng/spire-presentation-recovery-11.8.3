package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprdrd {
   public static void spr_u322C__u20DD__u21AE_/* $VF was: spr㈬⃝↮ */(spra spra, OutputStream outputstream) {
      sprpve sprpve = new sprpve(outputstream);

      try {
         sprpve.spr_u2158__u21C6_/* $VF was: spr⅘⇆ */(spra);
         sprpve.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      } catch (IOException ioexception) {
         throw new sprjod(
            new StringBuilder()
               .insert(
                  0,
                  sprejy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0002\u0007\u0016\u000b\u001b\fW\u001d\u0018I3,%I\u0012\u0007\u0014\u0006\u0013\fW\u0006\u0015\u0003\u0012\n\u0003SW"
                  )
               )
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }
}
