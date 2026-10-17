package com.spire.presentation.packages;

import java.io.IOException;

public class sprtvm implements sprju {
   public final sprden spr_u203C_;
   public final int spr_u201D_;
   public final int spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      try {
         return this.spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */();
      } catch (IOException ioexception) {
         throw new sprhbn(ioexception.getMessage());
      }
   }

   @Override
   public sprco spr_u3027__uFEFF__u2014_/* $VF was: spr〧﻿— */(boolean i, int j) throws IOException {
      return i ? this.spr_u203C_.spr_u00AE__u2502_/* $VF was: spr®│ */(j) : this.spr_u203C_.spr_u25A2__u2502_/* $VF was: spr▢│ */(j);
   }

   public sprtvm(int i, int j, sprden sprden) {
      this.spr_u201D_ = i;
      this.spr_u2031_ = j;
      this.spr_u203C_ = sprden;
   }

   @Override
   public sprxgf spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */() throws IOException {
      return this.spr_u203C_.spr_u257D__u2502_/* $VF was: spr╽│ */(this.spr_u201D_, this.spr_u2031_);
   }

   @Override
   public boolean spr_u00AE__u00AC_/* $VF was: spr®¬ */(int i) {
      return this.spr_u201D_ == 128 && this.spr_u2031_ == i;
   }

   @Override
   public boolean spr_u2476__u2013_/* $VF was: spr⑶– */(int i, int j) {
      return this.spr_u201D_ == i && this.spr_u2031_ == j;
   }

   @Override
   public sprco spr_u251E__u2013_/* $VF was: spr┞– */() throws IOException {
      return this.spr_u203C_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
   }

   @Override
   public int spr_u251D__u2013_/* $VF was: spr┝– */() {
      return this.spr_u201D_;
   }

   @Override
   public sprju spr_u201C__u2013_/* $VF was: spr“– */(int i, int j) throws IOException {
      return new sprtvm(i, j, this.spr_u203C_);
   }

   @Override
   public sprju spr_u2553__u2013_/* $VF was: spr╓– */() throws IOException {
      return this.spr_u203C_.spr_u257B__u2502_/* $VF was: spr╻│ */();
   }

   @Override
   public int spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() {
      return this.spr_u2031_;
   }
}
