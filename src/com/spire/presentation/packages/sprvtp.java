package com.spire.presentation.packages;

import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

public class sprvtp extends Inflater {
   public final sprwvp spr_u2031_;

   public sprvtp(sprwvp sprwvp) {
      this.spr_u2031_ = sprwvp;
   }

   @Override
   public int inflate(byte[] abyte, int i, int j) throws DataFormatException {
      int k;
      if ((k = super.inflate(abyte, i, j)) == 0 && this.needsDictionary()) {
         this.setDictionary(sprfrp.spr_u00AE_);
         k = super.inflate(abyte, i, j);
      }

      return k;
   }
}
