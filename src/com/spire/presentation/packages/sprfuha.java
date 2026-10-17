package com.spire.presentation.packages;

public final class sprfuha {
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public boolean spr_u233B__u222D__uFEFF__u2014_/* $VF was: spr⌻∭﻿— */(int i) {
      int j;
      boolean flag = (j = i - this.spr_u00B6__u222E__uFEFF__u2014_/* $VF was: spr¶∮﻿— */()) >= 0 && i <= this.spr_u2505__u2534_/* $VF was: spr┅┴ */();
      return this.spr_u222C__u222E__uFEFF__u2014_/* $VF was: spr∬∮﻿— */() == 0 ? flag : flag && j % this.spr_u222C__u222E__uFEFF__u2014_/* $VF was: spr∬∮﻿— */() == 0;
   }

   public int spr_u222C__u222E__uFEFF__u2014_/* $VF was: spr∬∮﻿— */() {
      return this.spr_u203C_;
   }

   public int spr_u2505__u2534_/* $VF was: spr┅┴ */() {
      return this.spr_u201D_;
   }

   public int spr_u00B6__u222E__uFEFF__u2014_/* $VF was: spr¶∮﻿— */() {
      return this.spr_u2031_;
   }

   public sprfuha(int i, int j, int k) {
      this.spr_u201D_ = j;
      this.spr_u2031_ = i;
      this.spr_u203C_ = k;
   }

   public static boolean spr_u2538__u222E__uFEFF__u2014_/* $VF was: spr┸∮﻿— */(sprfuha[] asprfuha, int i) {
      sprfuha[] asprfuha1 = asprfuha;
      int j = asprfuha.length;

      int k;
      for (int l = k = 0; l < j; l = ++k) {
         if (asprfuha1[k].spr_u233B__u222D__uFEFF__u2014_/* $VF was: spr⌻∭﻿— */(i)) {
            return true;
         }
      }

      return false;
   }
}
