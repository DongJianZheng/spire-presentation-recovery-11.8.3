package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprhxl {
   public static void spr_u2243__u2500_/* $VF was: spr≃─ */(sprqqe sprqqe, OutputStream outputstream) {
      try {
         sprqqe.spr_u2512__u222D_/* $VF was: spr┒∭ */(outputstream, "DER");
         outputstream.close();
      } catch (IOException ioexception) {
         throw new sprhtl(
            new StringBuilder()
               .insert(
                  0,
                  sprkyp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0003\u001a\u0017\u0016\u001a\u0011V\u0000\u0019T21$T\u0013\u001a\u0015\u001b\u0012\u0011V\u001b\u0014\u001e\u0013\u0017\u0002NV"
                  )
               )
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public static void spr_u2589__u222D_/* $VF was: spr▉∭ */(sprgem sprgem, sprlem sprlem, boolean i, sprco sprco) throws sprznl {
      try {
         sprgem.spr_u21C6__u222C_/* $VF was: spr⇆∬ */(sprlem, (boolean)i, sprco);
      } catch (IOException ioexception) {
         throw new sprznl(
            new StringBuilder().insert(0, spretz.spr_u2156__u201C_/* $VF was: spr⅖“ */("M/@ A:\u000e+@-A*KnK6Z+@=G!@t\u000e")).append(ioexception.getMessage()).toString(),
            ioexception
         );
      }
   }
}
