package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class spraxm extends InputStream {
   private InputStream spr_u203C_;
   private final sprden spr_u201D_;
   private boolean spr_u2031_ = true;

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      if (this.spr_u203C_ == null) {
         if (!this.spr_u2031_) {
            return -1;
         }

         sprme sprmex;
         if ((sprmex = this.spr_u222B__u2502_/* $VF was: spr∫│ */()) == null) {
            return -1;
         }

         this.spr_u2031_ = false;
         this.spr_u203C_ = sprmex.spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */();
      }

      int l = 0;

      int k;
      do {
         while ((k = this.spr_u203C_.read(abyte, i + l, j - l)) < 0) {
            sprme sprme;
            if ((sprme = this.spr_u222B__u2502_/* $VF was: spr∫│ */()) == null) {
               this.spr_u203C_ = null;
               if (l < 1) {
                  return -1;
               }

               return l;
            }

            this.spr_u203C_ = sprme.spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */();
         }
      } while ((l += k) != j);

      return l;
   }

   public spraxm(sprden sprden) {
      this.spr_u201D_ = sprden;
   }

   @Override
   public int read() throws IOException {
      if (this.spr_u203C_ == null) {
         if (!this.spr_u2031_) {
            return -1;
         }

         sprme sprmex;
         if ((sprmex = this.spr_u222B__u2502_/* $VF was: spr∫│ */()) == null) {
            return -1;
         }

         this.spr_u2031_ = false;
         this.spr_u203C_ = sprmex.spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */();
      }

      spraxm spraxm = this;

      int i;
      while ((i = spraxm.spr_u203C_.read()) < 0) {
         sprme sprme;
         if ((sprme = this.spr_u222B__u2502_/* $VF was: spr∫│ */()) == null) {
            this.spr_u203C_ = null;
            return -1;
         }

         spraxm = this;
         this.spr_u203C_ = sprme.spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */();
      }

      return i;
   }

   private sprme spr_u222B__u2502_() throws IOException {
      sprco var1;
      if ((var1 = this.spr_u201D_.spr_u2500__uFEFF__u2014_()) == null) {
         return null;
      } else if (var1 instanceof sprme) {
         return (sprme)var1;
      } else {
         throw new IOException((new StringBuilder()).insert(0, spruhm.spr_u2156__u201C_("4N*N.W/\u0000.B+E\"TaE/C.U/T$R$D{\u0000")).append(var1.getClass()).toString());
      }
   }
}
