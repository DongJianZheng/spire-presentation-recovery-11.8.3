package com.spire.presentation.packages;

import java.io.PrintStream;

public class sprhoja extends spreen {
   private PrintStream spr_u2031_;

   @Override
   public long spr_u2509__u2502_/* $VF was: spr┉│ */(long i, int j) {
      throw new sprmmia();
   }

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(@sprbqa @sprkua byte[] abyte, int i, int j) {
      throw new sprmmia();
   }

   @Override
   public boolean spr_u251D__u2502_/* $VF was: spr┝│ */() {
      return false;
   }

   @Override
   public long spr_u25A6_/* $VF was: spr▦ */() {
      return 1L;
   }

   @Override
   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      this.spr_u2031_.write(abyte, i, j);
   }

   @Override
   public void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i) {
      throw new sprmmia();
   }

   @Override
   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      return 0L;
   }

   @Override
   public void spr_u25CF__u2501_/* $VF was: spr●━ */(long i) {
      throw new sprmmia();
   }

   @Override
   public boolean spr_u201D__u2502_/* $VF was: spr”│ */() {
      return true;
   }

   @Override
   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
      this.spr_u2031_.flush();
   }

   @Override
   public boolean spr_u2046__u2502_/* $VF was: spr⁆│ */() {
      return true;
   }

   public sprhoja(java.io.PrintStream arg0, com.spire.presentation.packages.sprulja arg1) {
      this((java.io.PrintStream)(arg0));
   }

   private sprhoja(java.io.PrintStream arg0) {
      super();
      this.spr_u2031_ = arg0;
   }
}
