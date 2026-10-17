package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Vector;

public class sprnzl extends sprzcm {
   private sprqbm[] spr_u2031_;

   public sprnzl(sprmam sprmam) throws IOException {
      sprlbm sprlbmx = new sprlbm(sprmam);
      Vector vector = new Vector();
      sprlbm sprlbmx__local13_14 = sprlbmx;

      sprqbm sprqbmx;
      while ((sprqbmx = sprlbmx__local13_14.spr_u2446__u2476_/* $VF was: spr⑆⑶ */()) != null) {
         sprlbmx__local13_14 = sprlbmx__local13_14;
         vector.addElement(sprqbmx);
      }

      sprqbm[] asprqbm1 = new sprqbm[vector.size()];
      boolean flag = true;
      this.spr_u2031_ = asprqbm1;

      int i;
      for (int j = i = 0; j != this.spr_u2031_.length; j = i) {
         sprqbm[] asprqbm = this.spr_u2031_;
         int k = i;
         sprqbm sprqbmx__local29_17 = (sprqbm)vector.elementAt(i);
         i++;
         asprqbm[k] = sprqbmx__local29_17;
      }
   }

   @Override
   public void spr_u2504__u2013_/* $VF was: spr┄– */(sprjah sprjah) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();

      int i;
      for (int j = i = 0; j != this.spr_u2031_.length; j = i) {
         this.spr_u2031_[i++].spr_u251C__u2023_/* $VF was: spr├‣ */(bytearrayoutputstream);
      }

      sprjah.spr_u2515__u232C_/* $VF was: spr┕⌬ */(17, bytearrayoutputstream.toByteArray());
   }

   public sprqbm[] spr_u2517__u2476_/* $VF was: spr┗⑶ */() {
      return this.spr_u2031_;
   }

   public sprnzl(sprqbm[] asprqbm) {
      this.spr_u2031_ = asprqbm;
   }
}
