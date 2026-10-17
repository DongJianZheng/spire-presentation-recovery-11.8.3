package com.spire.presentation.packages;

public final class sprygs extends sprois {
   private sprlms spr_u201D_;
   private static final sprusca spr_u2031_;

   static {
      String[] astring = new String[11];
      boolean flag = true;
      astring[0] = "dash";
      astring[1] = "dashDot";
      astring[2] = "dot";
      astring[3] = "lgDash";
      astring[4] = "lgDashDot";
      astring[5] = "lgDashDotDot";
      astring[6] = "solid";
      astring[7] = "sysDash";
      astring[8] = "sysDashDot";
      astring[9] = "sysDashDotDot";
      astring[10] = "sysDot";
      spr_u2031_ = new sprusca(astring);
   }

   public sprygs(sprlms sprlms) {
      this.spr_u201D_ = sprlms;
   }

   @Override
   public sprois spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprygs(this.spr_u201D_);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprues spr_u2527__u2557_/* $VF was: spr┧╗ */() {
      sprues sprues = new sprues();
      switch (spryos.spr_u2031_[this.spr_u201D_.ordinal()]) {
         case 1:

            sprues.spr_u00A9__u2557_/* $VF was: spr©╗ */().spr_u251F__u2557_/* $VF was: spr┟╗ */(new sprvns(400000, 300000));
            return sprues;
         case 2:
            sprues.spr_u00A9__u2557_/* $VF was: spr©╗ */().spr_u251F__u2557_/* $VF was: spr┟╗ */(new sprvns(400000, 300000));
            sprues.spr_u00A9__u2557_/* $VF was: spr©╗ */().spr_u251F__u2557_/* $VF was: spr┟╗ */(new sprvns(100000, 300000));
            return sprues;
         case 3:
            sprues.spr_u00A9__u2557_/* $VF was: spr©╗ */().spr_u251F__u2557_/* $VF was: spr┟╗ */(new sprvns(100000, 300000));
            return sprues;
         case 4:
            sprues.spr_u00A9__u2557_/* $VF was: spr©╗ */().spr_u251F__u2557_/* $VF was: spr┟╗ */(new sprvns(800000, 300000));
            return sprues;
         case 5:
            sprues.spr_u00A9__u2557_/* $VF was: spr©╗ */().spr_u251F__u2557_/* $VF was: spr┟╗ */(new sprvns(800000, 300000));
            sprues.spr_u00A9__u2557_/* $VF was: spr©╗ */().spr_u251F__u2557_/* $VF was: spr┟╗ */(new sprvns(100000, 300000));
            return sprues;
         case 6:
            sprues.spr_u00A9__u2557_/* $VF was: spr©╗ */().spr_u251F__u2557_/* $VF was: spr┟╗ */(new sprvns(800000, 300000));
            sprues.spr_u00A9__u2557_/* $VF was: spr©╗ */().spr_u251F__u2557_/* $VF was: spr┟╗ */(new sprvns(100000, 300000));
            sprues.spr_u00A9__u2557_/* $VF was: spr©╗ */().spr_u251F__u2557_/* $VF was: spr┟╗ */(new sprvns(100000, 300000));
            return sprues;
         case 7:
            return sprues;
         case 8:
            sprues.spr_u00A9__u2557_/* $VF was: spr©╗ */().spr_u251F__u2557_/* $VF was: spr┟╗ */(new sprvns(300000, 100000));
            return sprues;
         case 9:
            sprues.spr_u00A9__u2557_/* $VF was: spr©╗ */().spr_u251F__u2557_/* $VF was: spr┟╗ */(new sprvns(300000, 100000));
            sprues.spr_u00A9__u2557_/* $VF was: spr©╗ */().spr_u251F__u2557_/* $VF was: spr┟╗ */(new sprvns(100000, 100000));
            return sprues;
         case 10:
            sprues.spr_u00A9__u2557_/* $VF was: spr©╗ */().spr_u251F__u2557_/* $VF was: spr┟╗ */(new sprvns(300000, 100000));
            sprues.spr_u00A9__u2557_/* $VF was: spr©╗ */().spr_u251F__u2557_/* $VF was: spr┟╗ */(new sprvns(100000, 100000));
            sprues.spr_u00A9__u2557_/* $VF was: spr©╗ */().spr_u251F__u2557_/* $VF was: spr┟╗ */(new sprvns(100000, 100000));
            return sprues;
         case 11:
            sprues.spr_u00A9__u2557_/* $VF was: spr©╗ */().spr_u251F__u2557_/* $VF was: spr┟╗ */(new sprvns(100000, 100000));
            return sprues;
         default:
            throw new UnsupportedOperationException();
      }
   }

   public static sprlms spr_u253F__u2557_/* $VF was: spr┿╗ */(String s) {
      switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:

            return sprlms.spr_u2020_;
         case 1:
            return sprlms.spr_u00A9_;
         case 2:
            return sprlms.spr_u2021_;
         case 3:
            return sprlms.spr_u201D_;
         case 4:
            return sprlms.spr_u2019_;
         case 5:
            return sprlms.spr_u2022_;
         case 6:
            return sprlms.spr_u203C_;
         case 7:
            return sprlms.spr_u2026_;
         case 8:
            return sprlms.spr_u2031_;
         case 9:
            return sprlms.spr_u201C_;
         case 10:
            return sprlms.spr_u00B6_;
         default:
            throw new IllegalArgumentException(
               sprdiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u0012\u001a\u0012\u0005\u0016\u001c\u0016\u001aS\u0006\u0012\u0005\u0016RS\u001e\u0012\u0004\u0006\r")
            );
      }
   }

   public sprygs() {
      this(sprlms.spr_u203C_);
   }

   public sprlms spr_u25A5__u2530_/* $VF was: spr▥┰ */() {
      return this.spr_u201D_;
   }

   public void spr_u222E__u2557_/* $VF was: spr∮╗ */(sprlms sprlms) {
      this.spr_u201D_ = sprlms;
   }
}
