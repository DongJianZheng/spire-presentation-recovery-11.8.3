package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprudn extends InputStream {
   private boolean spr_u2018_ = true;
   private final boolean spr_u2020_;
   private InputStream spr_u2026_;
   private final sprden spr_u203C_;
   private sprkn spr_u201D_;
   private int spr_u2031_ = 0;

   public sprudn(sprden sprden, boolean i) {
      this.spr_u203C_ = sprden;
      this.spr_u2020_ = (boolean)i;
   }

   public int spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      if (this.spr_u2026_ == null) {
         if (!this.spr_u2018_) {
            return -1;
         }

         this.spr_u201D_ = this.spr_u222B__u2502_/* $VF was: spr∫│ */();
         if (this.spr_u201D_ == null) {
            return -1;
         }

         this.spr_u2018_ = false;
         this.spr_u2026_ = this.spr_u201D_.spr_u25A7_/* $VF was: spr▧ */();
      }

      int k = 0;

      int l;
      do {
         while ((l = this.spr_u2026_.read(abyte, i + k, j - k)) < 0) {
            this.spr_u2031_ = this.spr_u201D_.spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */();
            this.spr_u201D_ = this.spr_u222B__u2502_/* $VF was: spr∫│ */();
            if (this.spr_u201D_ == null) {
               this.spr_u2026_ = null;
               if (k < 1) {
                  return -1;
               }

               return k;
            }

            this.spr_u2026_ = this.spr_u201D_.spr_u25A7_/* $VF was: spr▧ */();
         }
      } while ((k += l) != j);

      return k;
   }

   @Override
   public int read() throws IOException {
      if (this.spr_u2026_ == null) {
         if (!this.spr_u2018_) {
            return -1;
         }

         this.spr_u201D_ = this.spr_u222B__u2502_/* $VF was: spr∫│ */();
         if (this.spr_u201D_ == null) {
            return -1;
         }

         this.spr_u2018_ = false;
         this.spr_u2026_ = this.spr_u201D_.spr_u25A7_/* $VF was: spr▧ */();
      }

      int i;
      for (sprudn sprudn = this; (i = sprudn.spr_u2026_.read()) < 0; this.spr_u2026_ = this.spr_u201D_.spr_u25A7_/* $VF was: spr▧ */()) {
         this.spr_u2031_ = this.spr_u201D_.spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */();
         this.spr_u201D_ = this.spr_u222B__u2502_/* $VF was: spr∫│ */();
         if (this.spr_u201D_ == null) {
            this.spr_u2026_ = null;
            return -1;
         }

         sprudn = this;
      }

      return i;
   }

   private sprkn spr_u222B__u2502_() throws IOException {
      sprco var1;
      if ((var1 = this.spr_u203C_.spr_u2500__uFEFF__u2014_()) == null) {
         if (this.spr_u2020_ && this.spr_u2031_ != 0) {
            throw new IOException((new StringBuilder()).insert(0, sprtua.spr_u2156__u201C_("\u0000M\u0015P\u0006A\u0000QEZ\u0006A\u0000AHT\t\\\u0002[\u0000QEW\fA\u0016A\u0017\\\u000bRI\u0015\u0007@\u0011\u0015\u0003Z\u0010[\u0001\u0015\u0015T\u0001w\fA\u0016\u000fE")).append(this.spr_u2031_).toString());
         } else {
            return null;
         }
      } else if (var1 instanceof sprkn) {
         if (this.spr_u2031_ != 0) {
            throw new IOException(sprumn.spr_u2156__u201C_("hmkz'wof'ofps#iftwbg'anwtwujid'`fm'kfub#wbcgnm`"));
         } else {
            return (sprkn)var1;
         }
      } else {
         throw new IOException((new StringBuilder()).insert(0, sprtua.spr_u2156__u201C_("@\u000b^\u000bZ\u0012[EZ\u0007_\u0000V\u0011\u0015\u0000[\u0006Z\u0010[\u0011P\u0017P\u0001\u000fE")).append(var1.getClass()).toString());
      }
   }
}
