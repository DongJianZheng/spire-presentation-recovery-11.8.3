package com.spire.presentation.packages;

public final class sprsjy extends sprliy {
   private long spr_u201D_;
   private spreky[] spr_u2031_;

   public spreky[] spr_u2031__u258A_/* $VF was: spr‱▊ */() {
      return this.spr_u2031_;
   }

   public void spr_uFE3C__u258A_/* $VF was: spr︼▊ */(long i) {
      this.spr_u201D_ = i;
   }

   @Override
   public long spr_u252F__u2013_/* $VF was: spr┯– */() {
      if ((this.spr_u201D__u258B_/* $VF was: spr”▋ */() & 4294967295L) == 0L) {
         return 4L;
      }

      long i = 4L;
      spreky[] a;
      int j = (a = this.spr_u2031__u258A_/* $VF was: spr‱▊ */()).length;

      int ax;
      for (int i1 = ax = 0; i1 < j; i1 = ax) {
         spreky spreky = a[ax];
         long l = i & 4294967295L;
         long j1 = spreky.spr_u252F__u2013_/* $VF was: spr┯– */();
         ax++;
         i = l + (j1 & 4294967295L);
      }

      return i;
   }

   @Override
   public void spr_u322B__u20E1__u2515_/* $VF was: spr㈫⃡┕ */(sprujo sprujo) throws Exception {
      this.spr_uFE3C__u258A_/* $VF was: spr︼▊ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
      spreky[] aspreky1 = new spreky[(int)this.spr_u201D__u258B_/* $VF was: spr”▋ */()];
      boolean flag = true;
      this.spr_u25D0__u258A_/* $VF was: spr◐▊ */(aspreky1);

      int a;
      for (int k = a = 0; k < (this.spr_u201D__u258B_/* $VF was: spr”▋ */() & 4294967295L); k = a) {
         spreky[] aspreky = this.spr_u2031__u258A_/* $VF was: spr‱▊ */();
         int j = a;
         spreky spreky = new spreky(sprujo);
         a++;
         aspreky[j] = spreky;
      }
   }

   public long spr_u201D__u258B_/* $VF was: spr”▋ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u201D__u258B_/* $VF was: spr”▋ */());
      if (this.spr_u2031__u258A_/* $VF was: spr‱▊ */() != null) {
         spreky[] a;
         int i = (a = this.spr_u2031__u258A_/* $VF was: spr‱▊ */()).length;

         int ax;
         for (int k = ax = 0; k < i; k = ax) {
            a[ax++].spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja);
         }
      }
   }

   @Override
   public sprlzia spr_u257B__u2588_/* $VF was: spr╻█ */() {
      return sprvgy.spr_u2031_;
   }

   @Override
   public String spr_u2022__u2506_/* $VF was: spr•┆ */() {
      if (this.spr_u2031__u258A_/* $VF was: spr‱▊ */() != null && this.spr_u2031__u258A_/* $VF was: spr‱▊ */().length != 0) {
         StringBuilder stringbuilder = new StringBuilder();
         spreky[] a;
         int i = (a = this.spr_u2031__u258A_/* $VF was: spr‱▊ */()).length;

         int ax;
         for (int k = ax = 0; k < i; k = ax) {
            spreky spreky = a[ax];
            ax++;
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, spreky.spr_u2534__u00AE_/* $VF was: spr┴® */().spr_u2022__u2506_/* $VF was: spr•┆ */());
         }

         return stringbuilder.toString();
      } else {
         return "";
      }
   }

   public void spr_u25D0__u258A_/* $VF was: spr◐▊ */(spreky[] aspreky) {
      this.spr_u2031_ = aspreky;
   }
}
