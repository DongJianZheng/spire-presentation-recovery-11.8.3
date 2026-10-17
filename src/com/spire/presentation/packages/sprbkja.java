package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprbkja extends spreen {
   private InputStream spr_u2031_;

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(@sprbqa @sprkua byte[] abyte, int i, int j) {
      try {
         return this.spr_u2031_.read(abyte, i, j);
      } catch (IOException ioexception) {
         throw new RuntimeException(ioexception);
      }
   }

   @Override
   public long spr_u25A6_/* $VF was: spr▦ */() {
      return 0L;
   }

   @Override
   public void spr_u25CF__u2501_/* $VF was: spr●━ */(long i) {
      throw new sprmmia();
   }

   @Override
   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      return 0L;
   }

   @Override
   public boolean spr_u201D__u2502_/* $VF was: spr”│ */() {
      return false;
   }

   @Override
   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
      throw new sprmmia();
   }

   @Override
   public void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i) {
      throw new sprmmia();
   }

   @Override
   public boolean spr_u251D__u2502_/* $VF was: spr┝│ */() {
      return true;
   }

   @Override
   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      throw new sprmmia();
   }

   @Override
   public boolean spr_u2046__u2502_/* $VF was: spr⁆│ */() {
      return false;
   }

   @Override
   public long spr_u2509__u2502_/* $VF was: spr┉│ */(long i, int j) {
      throw new sprmmia();
   }

   public sprbkja(java.io.InputStream arg0, com.spire.presentation.packages.sprulja arg1) {
      this((java.io.InputStream)(arg0));
   }

   private sprbkja(java.io.InputStream arg0) {
      super();
      this.spr_u2031_ = arg0;
   }
}
