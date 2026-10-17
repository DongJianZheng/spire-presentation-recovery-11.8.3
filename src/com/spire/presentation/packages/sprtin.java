package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprtin implements sprdr {
   private static Object spr_u2026_ = new Object();
   private sprdr spr_u203C_;
   private sprtyo spr_u201D_;
   private boolean spr_u2031_ = false;

   public sprtin(sprdr sprdr) {
      this.spr_u201D_ = new sprtyo();
      if (sprdr == null) {
         throw new NullPointerException(sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("L]IHENS"));
      }

      this.spr_u203C_ = sprdr;
   }

   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (!this.spr_u2031_) {
         sprtin sprtin;
         if (i) {
            synchronized (spr_u2026_) {
               if (this.spr_u203C_ != null) {
                  this.spr_u203C_ = null;
               }

               if (this.spr_u201D_ != null) {
                  Iterator iterator = this.spr_u201D_.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator();

                  while (iterator.hasNext()) {
                     if ((sprxy)iterator.next() != null) {
                     }
                  }

                  this.spr_u201D_ = null;
               }
            }

            sprtin = this;
         } else {
            sprtin = this;
         }

         sprtin.spr_u2031_ = true;
      }
   }

   @Override
   public sprxy spr_uFE3B__u00A9_/* $VF was: spr︻© */(String s, int i) {
      if (s == null) {
         throw new NullPointerException(sprudz.spr_u2156__u201C_/* $VF was: spr⅖“ */("AbIywlSe"));
      }

      String s2 = sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\fW\u0006Q\rW");
      Object[] aobject = new Object[2];
      boolean flag3 = true;
      aobject[0] = sprraia.spr_u222E__u222B__uFEFF__u2014_/* $VF was: spr∮∫﻿— */(s);
      aobject[1] = i;
      String s1 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s2, aobject);
      sprxy sprxy = null;
      sprxy[] asprxy1 = new sprxy[1];
      boolean flag2 = true;
      asprxy1[0] = sprxy;
      sprxy[] asprxy = asprxy1;
      boolean flag = this.spr_u2532__u2507_/* $VF was: spr┲┇ */().spr_u257B__u00AC_/* $VF was: spr╻¬ */(s1, asprxy) && sprxy != null;
      sprxy = asprxy[0];
      if (flag) {
         return sprxy;
      }

      synchronized (spr_u2026_) {
         asprxy[0] = sprxy;
         boolean flag1 = !this.spr_u2532__u2507_/* $VF was: spr┲┇ */().spr_u257B__u00AC_/* $VF was: spr╻¬ */(s1, asprxy);
         sprxy = asprxy[0];
         if (flag1) {
            sprxy = this.spr_u203C_.spr_uFE3B__u00A9_/* $VF was: spr︻© */(s, i);
            this.spr_u2532__u2507_/* $VF was: spr┲┇ */().spr_u2545__u00AC_/* $VF was: spr╅¬ */(s1, sprxy);
         }

         return sprxy;
      }
   }

   @Override
   public void dispose() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

   @Override
   public sprxy spr_uFEFF__u2014__u00A9_/* $VF was: spr﻿—© */(String s, byte[] abyte, int i) {
      if (s == null) {
         throw new NullPointerException("fontId");
      }

      if (abyte == null) {
         throw new NullPointerException(sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZER^~FSH"));
      }

      String s2 = sprudz.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u0017p\u001dv\u0016p");
      Object[] aobject = new Object[2];
      boolean flag3 = true;
      aobject[0] = s;
      aobject[1] = i;
      String s1 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s2, aobject);
      sprxy sprxy = null;
      sprxy[] asprxy1 = new sprxy[1];
      boolean flag2 = true;
      asprxy1[0] = sprxy;
      sprxy[] asprxy = asprxy1;
      boolean flag = this.spr_u2532__u2507_/* $VF was: spr┲┇ */().spr_u257B__u00AC_/* $VF was: spr╻¬ */(s1, asprxy) && sprxy != null;
      sprxy = asprxy[0];
      if (flag) {
         return sprxy;
      }

      synchronized (spr_u2026_) {
         asprxy[0] = sprxy;
         boolean flag1 = !this.spr_u2532__u2507_/* $VF was: spr┲┇ */().spr_u257B__u00AC_/* $VF was: spr╻¬ */(s1, asprxy);
         sprxy = asprxy[0];
         if (flag1) {
            sprxy = this.spr_u203C_.spr_uFEFF__u2014__u00A9_/* $VF was: spr﻿—© */(s, abyte, i);
            this.spr_u2532__u2507_/* $VF was: spr┲┇ */().spr_u2545__u00AC_/* $VF was: spr╅¬ */(s1, sprxy);
         }

         return sprxy;
      }
   }

   private sprtyo spr_u2532__u2507_() {
      if (this.spr_u203C_ == null) {
         throw new IllegalStateException(sprudz.spr_u2156__u201C_("IN~WbThC-HoMhDy\u001d-elTdDYBuS^OlWhUNFnOh"));
      } else {
         return this.spr_u201D_;
      }
   }
}
