package com.spire.presentation.packages;


import com.spire.presentation.packages.sprsdp;
import com.spire.presentation.packages.sprtj;
import com.spire.presentation.packages.sprvzca;
public class sprstc implements sprtj {
   private final sprtj spr_u203C_;
   private int spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public void spr_u251B__uFEFF__u2014_/* $VF was: spr┛﻿— */(byte[] abyte) {
      synchronized (this) {
         this.spr_u201D_ = 0;
         this.spr_u203C_.spr_u251B__uFEFF__u2014_/* $VF was: spr┛﻿— */(abyte);
      }
   }

   @Override
   public void spr_u2580__uFEFF__u2014_/* $VF was: spr▀﻿— */(long i) {
      synchronized (this) {
         this.spr_u201D_ = 0;
         this.spr_u203C_.spr_u2580__uFEFF__u2014_/* $VF was: spr▀﻿— */(i);
      }
   }

   @Override
   public void spr_u2120_/* $VF was: spr℠ */(byte[] abyte) {
      this.spr_u2505__uFE3B_/* $VF was: spr┅︻ */(abyte, 0, abyte.length);
   }

   @Override
   public void spr_u250C__uFEFF__u2014_/* $VF was: spr┌﻿— */(byte[] abyte, int i, int j) {
      this.spr_u2505__uFE3B_/* $VF was: spr┅︻ */(abyte, i, j);
   }

   public sprstc(sprtj sprtj, int i) {
      if (sprtj == null) {
         throw new IllegalArgumentException(sprsdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eM\u0017M\u000bI\rG\u000b\b\u001aI\u0017F\u0016\\YJ\u001c\b\u0017]\u0015D"));
      }

      if (i < 2) {
         throw new IllegalArgumentException(
            sprvzca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\t\u0016\u0004\u0017\u0017+\t\u0002\u0005X\r\r\u0013\f@\u001a\u0005X\u0001\f@\u0014\u0005\u0019\u0013\f@J")
         );
      }

      this.spr_u203C_ = sprtj;
      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u2031_ = abyte;
   }

   private /* synthetic */ void spr_u2505__uFE3B_(byte[] arg0, int arg1, int arg2) {
        sprstc sprstc2 = this;
        synchronized (sprstc2) {
            int n;
            int n2 = n = 0;
            while (n2 < arg2) {
                if (this.spr_u201D_ < 1) {
                    sprstc sprstc3 = this;
                    sprstc3.spr_u203C_.spr_u250C__uFEFF__u2014_(sprstc3.spr_u2031_, 0, this.spr_u2031_.length);
                    this.spr_u201D_ = this.spr_u2031_.length;
                }
                int n3 = arg1 + n;
                arg0[n3] = this.spr_u2031_[--this.spr_u201D_];
                n2 = ++n;
            }
            return;
        }
    }
}
