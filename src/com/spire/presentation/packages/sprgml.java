package com.spire.presentation.packages;

import java.io.OutputStream;
import java.util.zip.DeflaterOutputStream;

public class sprgml implements sprzt {
   @Override
   public OutputStream spr_u2440_/* $VF was: spr⑀ */(OutputStream outputstream) {
      return new DeflaterOutputStream(outputstream);
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return new sprddm(sprgz.spr_u00B6_);
   }
}
