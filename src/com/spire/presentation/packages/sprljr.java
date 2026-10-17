package com.spire.presentation.packages;

public abstract class sprljr {
   private sprwir spr_u203C_ = sprwir.spr_u201D_;
   private sprior spr_u201D_ = sprior.spr_u201C_;
   private static final sprusca spr_u2031_;

   public sprsor spr_u2513__u253C_/* $VF was: spr┓┼ */(String s) {
      switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 6:

            return sprsor.spr_u201C_;
         case 7:
            return sprsor.spr_u2031_;
         case 8:
            return sprsor.spr_u2026_;
         case 9:
            return sprsor.spr_u2020_;
         default:
            return sprsor.spr_u2020_;
      }
   }

   static {
      String[] astring = new String[12];
      boolean flag = true;
      astring[0] = "l";
      astring[1] = "ctr";
      astring[2] = "r";
      astring[3] = "b";
      astring[4] = "mid";
      astring[5] = "t";
      astring[6] = "fromB";
      astring[7] = "fromL";
      astring[8] = "fromR ";
      astring[9] = "fromT";
      astring[10] = spropo.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\u0000");
      astring[11] = "2D";
      spr_u2031_ = new sprusca(astring);
   }

   public static double spr_u246B__u253C_/* $VF was: spr⑫┼ */(String s, double d0) {
      try {
         return spruwga.spr_u2120__u2530_/* $VF was: spr℠┰ */(s);
      } catch (NumberFormatException numberformatexception) {
         return d0;
      }
   }

   public sprior spr_uFE3B__u253C_/* $VF was: spr︻┼ */(String s) {
      switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 3:

            return sprior.spr_u2031_;
         case 4:
            return sprior.spr_u203C_;
         case 5:
            return sprior.spr_u201D_;
         default:
            return sprior.spr_u201D_;
      }
   }

   public sprirr spr_u2503__u253D_/* $VF was: spr┃┽ */(String s) {
      switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 10:

            return sprirr.spr_u2020_;
         case 11:
            return sprirr.spr_u2026_;
         default:
            return sprirr.spr_u2020_;
      }
   }

   public void spr_u2592__u253C_/* $VF was: spr▒┼ */(sprwir sprwir) {
      this.spr_u203C_ = sprwir;
   }

   public sprwir spr_u2509__u253C_/* $VF was: spr┉┼ */(String s) {
      switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:

            return sprwir.spr_u2026_;
         case 1:
            return sprwir.spr_u2018_;
         case 2:
            return sprwir.spr_u2020_;
         default:
            return sprwir.spr_u2026_;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static sprljr spr_u2516__u253D_/* $VF was: spr┖┽ */(sprcir sprcir) {
      sprljr sprljr = null;
      switch (sprknr.spr_u2031_[sprcir.spr_u203C_.ordinal()]) {
         case 1:
            return new sprprr(sprcir);
         case 2:
            return new sprkqr(sprcir);
         case 3:
            return new sprwqr(sprcir);
         case 4:
            return new sprvmr(sprcir);
         case 5:
            return new sprrmr(sprcir);
         case 6:
            return new sprimr(sprcir);
         case 7:
            return new spropr(sprcir);
         case 8:
            return new sprdjr(sprcir);
         case 9:
            return new sprrgr(sprcir);
         case 10:
            return new sprhqr(sprcir);
         default:
            return sprljr;
      }
   }

   public void spr_u2326__u253C_/* $VF was: spr⌦┼ */(sprior sprior) {
      this.spr_u201D_ = sprior;
   }

   public sprwir spr_u215E__u253C_/* $VF was: spr⅞┼ */() {
      return this.spr_u203C_;
   }

   public sprior spr_u250D__u253D_/* $VF was: spr┍┽ */() {
      return this.spr_u201D_;
   }
}
