package com.spire.presentation.packages;

import java.io.File;

public class sprvhr implements Comparable<sprvhr> {
   private final int spr_u203C_;
   private final int spr_u201D_;
   private final File spr_u2031_;

   public int spr_u2513__u2540_/* $VF was: spr┓╀ */() {
      return this.spr_u203C_;
   }

   public File spr_u250F__u250E_/* $VF was: spr┏┎ */() {
      return this.spr_u2031_;
   }

   public sprvhr(File file1, int i, int j) {
      this.spr_u2031_ = file1;
      this.spr_u201D_ = i;
      this.spr_u203C_ = j;
   }

   public int spr_u2500__u2540_/* $VF was: spr─╀ */() {
      return this.spr_u201D_;
   }

   public int spr_u252B__u2540_/* $VF was: spr┫╀ */(sprvhr sprvhr) {
      int i = this.spr_u201D_ < sprvhr.spr_u201D_ ? -1 : (this.spr_u201D_ == sprvhr.spr_u201D_ ? 0 : 1);
      if (i != 0) {
         return i;
      } else if (this.spr_u203C_ < sprvhr.spr_u203C_) {
         return -1;
      } else {
         return this.spr_u203C_ == sprvhr.spr_u203C_ ? 0 : 1;
      }
   }
   @Override
   public int compareTo(sprvhr left) { return this.spr_u252B__u2540_(left); }
}
