package com.spire.presentation.packages;

import com.spire.presentation.drawing.IImageData;
import java.awt.image.BufferedImage;
import java.lang.ref.WeakReference;

public class sprrar implements IImageData {
   public sprpeja spr_u201C_;
   private WeakReference spr_u2018_;
   public spryfz spr_u2020_;
   private boolean spr_u2026_;
   public float spr_u203C_;
   public float spr_u201D_;
   public sprrbca spr_u2031_;

   @Override
   public int getY() throws Exception {
      if (!this.spr_u2026_) {
         this.spr_u224B__u253A_/* $VF was: spr≋┺ */();
      }

      return this.spr_u201C_.spr_u3181_();
   }

   public sprrar(spryfz spryfz, sprqkz sprqkz, sprgmja sprgmja, sprpeja sprpeja) throws Exception {
      this(spryfz, sprqkz);
      this.spr_u2018_ = new WeakReference<>(sprgmja);
      this.spr_u201C_ = sprpeja;
   }

   public sprgmja spr_u2532__u253A_/* $VF was: spr┲┺ */() throws Exception {
      sprgmja sprgmja = this.spr_u2018_ != null ? spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2018_.get(), sprgmja.class) : null;
      if (sprgmja == null) {
         sprgmja = this.spr_u224B__u253A_/* $VF was: spr≋┺ */();
      }

      this.spr_u2018_ = new WeakReference<>(sprgmja);
      return sprgmja;
   }

   @Override
   public int getX() throws Exception {
      if (!this.spr_u2026_) {
         this.spr_u224B__u253A_/* $VF was: spr≋┺ */();
      }

      return this.spr_u201C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
   }

   @Override
   public byte[] getData() {
      return (byte[])this.spr_u2020_.spr_u2026_.clone();
   }

   @Override
   public String getContentType() {
      return this.spr_u2020_.spr_u201C_;
   }

   @Override
   public int getHeight() throws Exception {
      if (!this.spr_u2026_) {
         this.spr_u224B__u253A_/* $VF was: spr≋┺ */();
      }

      return this.spr_u201C_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   public byte[] spr_u2541__u2539_/* $VF was: spr╁┹ */() {
      return this.spr_u2020_.spr_u2026_;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprrar(spryfz spryfz, sprqkz sprqkz) throws Exception {
      spryfz spryfzx;
      label62: {
         this.spr_u2026_ = false;
         this.spr_u2020_ = spryfz;
         if (this.spr_u2020_.spr_u2026_ == null) {
            spryfz spryfzxx = this.spr_u2020_;
            byte[] abyte = new byte[(int)this.spr_u2020_.spr_u252F__u2013_/* $VF was: spr┯– */()];
            boolean flag1 = true;
            spryfzxx.spr_u2026_ = abyte;
            spreen spreen = this.spr_u2020_.spr_u2031_.spr_u2527__u2505_/* $VF was: spr┧┅ */();
            boolean flag = false /* VF: Semaphore variable */;

            try {
               flag = true;
               int a = 0;

               int j;
               do {
                  j = spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(this.spr_u2020_.spr_u2026_, a, this.spr_u2020_.spr_u2026_.length - a);
                  a += j;
               } while (j > 0 && this.spr_u2020_.spr_u2026_.length - a > 0);

               spryfz.spr_u2031_ = null;
               flag = false;
            } finally {
               if (flag) {
                  if (spreen != null) {
                     spreen.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                  }
               }
            }

            if (spreen != null) {
               spryfzx = spryfz;
               spreen.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
               break label62;
            }
         }

         spryfzx = spryfz;
      }

      spryfzx.spr_u201D_ = this;
   }

   @Override
   public BufferedImage getImage() throws Exception {
      return this.spr_u2578__u00AE_/* $VF was: spr╸® */().spr_u2593__u233A__uFEFF__u2014_/* $VF was: spr▓⌺﻿— */();
   }

   @Override
   public String getRelativePath() {
      return this.spr_u2020_ == null ? null : this.spr_u2020_.spr_u2018_;
   }

   @Override
   public int getWidth() throws Exception {
      if (!this.spr_u2026_) {
         this.spr_u224B__u253A_/* $VF was: spr≋┺ */();
      }

      return this.spr_u201C_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
   }

   @Override
   public int hashCode() {
      return (int)(this.spr_u2536__u2539_/* $VF was: spr┶┹ */() & 4294967295L);
   }

   public long spr_u2536__u2539_/* $VF was: spr┶┹ */() {
      return this.spr_u2020_.spr_u25CD__u2501_/* $VF was: spr◍━ */();
   }

   public String spr_u25D1__u2539_/* $VF was: spr◑┹ */() {
      return this.spr_u2020_.spr_u2018_;
   }

   @Override
   public sprgmja spr_u2578__u00AE_/* $VF was: spr╸® */() throws Exception {
      return (sprgmja)this.spr_u2532__u253A_/* $VF was: spr┲┺ */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
   }

   public sprsuja spr_u2327__u253A_/* $VF was: spr⌧┺ */() throws Exception {
      if (!this.spr_u2026_) {
         this.spr_u224B__u253A_/* $VF was: spr≋┺ */();
      }

      return new sprsuja(this.spr_u201D_, this.spr_u203C_);
   }

   private com.spire.presentation.packages.sprgmja spr_u224B__u253A_() throws java.lang.Exception {
      com.spire.presentation.packages.sprpdja recoveredValue3 = new com.spire.presentation.packages.sprpdja((byte[])((((com.spire.presentation.packages.spryfz)((((com.spire.presentation.packages.sprrar)(this)).spr_u2020_))).spr_u2026_)), (boolean)(((0 & 1) != 0)));
      com.spire.presentation.packages.sprpdja recoveredValue4 = recoveredValue3;
      java.lang.Object recoveredValue5 = null;
      com.spire.presentation.packages.sprgmja recoveredValue6 = com.spire.presentation.packages.sprgmja.spr_u21C7__u201C_((com.spire.presentation.packages.spreen)(recoveredValue4));
      com.spire.presentation.packages.sprgmja recoveredValue7 = recoveredValue6;
      ((com.spire.presentation.packages.sprrar)(this)).spr_u2026_ = ((1 & 1) != 0);
      float recoveredValue8 = ((com.spire.presentation.packages.sprgmja)(recoveredValue7)).spr_u2026__u2513_();
      ((com.spire.presentation.packages.sprrar)(this)).spr_u201D_ = recoveredValue8;
      float recoveredValue9 = ((com.spire.presentation.packages.sprgmja)(recoveredValue7)).spr_u2544__u250F_();
      ((com.spire.presentation.packages.sprrar)(this)).spr_u203C_ = recoveredValue9;
      boolean recoveredValue10 = ((java.lang.Object)(recoveredValue7) instanceof com.spire.presentation.packages.sprvkja);
      if ((recoveredValue10 ? 1 : 0) == 0) {
         java.lang.String recoveredValue11 = "image/x-emf";
         com.spire.presentation.packages.spryfz recoveredValue12 = ((com.spire.presentation.packages.sprrar)(this)).spr_u2020_;
         java.lang.String recoveredValue13 = ((com.spire.presentation.packages.spryfz)(recoveredValue12)).spr_u201C_;
         boolean recoveredValue14 = ((java.lang.String)(recoveredValue11)).equals((java.lang.Object)(recoveredValue13));
         if ((recoveredValue14 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprpeja recoveredValue18 = new com.spire.presentation.packages.sprpeja((int)(0), (int)(0), (int)((((com.spire.presentation.packages.sprgmja)(recoveredValue7)).spr_u222B__u00AC_())), (int)((((com.spire.presentation.packages.sprgmja)(recoveredValue7)).spr_u2525__uFEFF__u2014_())));
            ((com.spire.presentation.packages.sprrar)(this)).spr_u201C_ = recoveredValue18;
            ((com.spire.presentation.packages.sprpdja)(recoveredValue4)).spr_u222C__uFEFF__u2014_();
            return (com.spire.presentation.packages.sprgmja)(recoveredValue7);
         } else {
            byte[] recoveredValue36;
            com.spire.presentation.packages.sprczo recoveredValue37;
            tryExitrecoveredValue19: {
      try {
               byte[] recoveredValue20 = ((com.spire.presentation.packages.sprpdja)(recoveredValue4)).spr_u2584__u222B_();
               byte[] recoveredValue21 = recoveredValue20;
               com.spire.presentation.packages.sprczo recoveredValue22 = com.spire.presentation.packages.sprzyaa.spr_u2503__u25A5_((byte[])(recoveredValue20));
               com.spire.presentation.packages.sprczo recoveredValue23 = recoveredValue22;
               com.spire.presentation.packages.sprpeja recoveredValue29 = new com.spire.presentation.packages.sprpeja((int)((((com.spire.presentation.packages.sprczo)(recoveredValue23)).spr_u2580__u2509_())), (int)((((com.spire.presentation.packages.sprczo)(recoveredValue23)).spr_u250E__u250A_())), (int)((((com.spire.presentation.packages.sprczo)(recoveredValue23)).spr_u222B__u00AC_())), (int)((((com.spire.presentation.packages.sprczo)(recoveredValue23)).spr_u2525__uFEFF__u2014_())));
               ((com.spire.presentation.packages.sprrar)(this)).spr_u201C_ = recoveredValue29;
               recoveredValue36 = (byte[])(recoveredValue21);
      recoveredValue37 = (com.spire.presentation.packages.sprczo)(recoveredValue23);
               break tryExitrecoveredValue19;
            } catch (java.lang.Exception recoveredValue31) {
               com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue31));
               com.spire.presentation.packages.sprpeja recoveredValue35 = new com.spire.presentation.packages.sprpeja((int)(0), (int)(0), (int)((((com.spire.presentation.packages.sprgmja)(recoveredValue7)).spr_u222B__u00AC_())), (int)((((com.spire.presentation.packages.sprgmja)(recoveredValue7)).spr_u2525__uFEFF__u2014_())));
               ((com.spire.presentation.packages.sprrar)(this)).spr_u201C_ = recoveredValue35;
               ((com.spire.presentation.packages.sprpdja)(recoveredValue4)).spr_u222C__uFEFF__u2014_();
               return (com.spire.presentation.packages.sprgmja)(recoveredValue7);
            }
            }
            ((com.spire.presentation.packages.sprpdja)(recoveredValue4)).spr_u222C__uFEFF__u2014_();
            return (com.spire.presentation.packages.sprgmja)(recoveredValue7);
         }
      } else {
         com.spire.presentation.packages.sprvkja recoveredValue39 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprgmja)(recoveredValue7));
         com.spire.presentation.packages.sprvkja recoveredValue40 = recoveredValue39;
         float recoveredValue41 = ((com.spire.presentation.packages.sprrar)(this)).spr_u201D_;
         float recoveredValue42 = ((com.spire.presentation.packages.sprrar)(this)).spr_u203C_;
         ((com.spire.presentation.packages.sprvkja)(recoveredValue40)).spr_u215F__u2517_((float)(recoveredValue41), (float)(recoveredValue42));
         ((com.spire.presentation.packages.sprgmja)(recoveredValue7)).dispose();
         com.spire.presentation.packages.sprvkja recoveredValue43 = recoveredValue40;
         java.lang.String recoveredValue44 = "image/x-emf";
         com.spire.presentation.packages.spryfz recoveredValue45 = ((com.spire.presentation.packages.sprrar)(this)).spr_u2020_;
         java.lang.String recoveredValue46 = ((com.spire.presentation.packages.spryfz)(recoveredValue45)).spr_u201C_;
         boolean recoveredValue47 = ((java.lang.String)(recoveredValue44)).equals((java.lang.Object)(recoveredValue46));
         if ((recoveredValue47 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprpeja recoveredValue51 = new com.spire.presentation.packages.sprpeja((int)(0), (int)(0), (int)((((com.spire.presentation.packages.sprgmja)(recoveredValue43)).spr_u222B__u00AC_())), (int)((((com.spire.presentation.packages.sprgmja)(recoveredValue43)).spr_u2525__uFEFF__u2014_())));
            ((com.spire.presentation.packages.sprrar)(this)).spr_u201C_ = recoveredValue51;
            ((com.spire.presentation.packages.sprpdja)(recoveredValue4)).spr_u222C__uFEFF__u2014_();
            return (com.spire.presentation.packages.sprgmja)(recoveredValue43);
         } else {
            byte[] recoveredValue69;
            com.spire.presentation.packages.sprczo recoveredValue70;
            tryExitrecoveredValue52: {
      try {
               byte[] recoveredValue53 = ((com.spire.presentation.packages.sprpdja)(recoveredValue4)).spr_u2584__u222B_();
               byte[] recoveredValue54 = recoveredValue53;
               com.spire.presentation.packages.sprczo recoveredValue55 = com.spire.presentation.packages.sprzyaa.spr_u2503__u25A5_((byte[])(recoveredValue53));
               com.spire.presentation.packages.sprczo recoveredValue56 = recoveredValue55;
               com.spire.presentation.packages.sprpeja recoveredValue62 = new com.spire.presentation.packages.sprpeja((int)((((com.spire.presentation.packages.sprczo)(recoveredValue56)).spr_u2580__u2509_())), (int)((((com.spire.presentation.packages.sprczo)(recoveredValue56)).spr_u250E__u250A_())), (int)((((com.spire.presentation.packages.sprczo)(recoveredValue56)).spr_u222B__u00AC_())), (int)((((com.spire.presentation.packages.sprczo)(recoveredValue56)).spr_u2525__uFEFF__u2014_())));
               ((com.spire.presentation.packages.sprrar)(this)).spr_u201C_ = recoveredValue62;
               recoveredValue69 = (byte[])(recoveredValue54);
      recoveredValue70 = (com.spire.presentation.packages.sprczo)(recoveredValue56);
               break tryExitrecoveredValue52;
            } catch (java.lang.Exception recoveredValue64) {
               com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue64));
               com.spire.presentation.packages.sprpeja recoveredValue68 = new com.spire.presentation.packages.sprpeja((int)(0), (int)(0), (int)((((com.spire.presentation.packages.sprgmja)(recoveredValue43)).spr_u222B__u00AC_())), (int)((((com.spire.presentation.packages.sprgmja)(recoveredValue43)).spr_u2525__uFEFF__u2014_())));
               ((com.spire.presentation.packages.sprrar)(this)).spr_u201C_ = recoveredValue68;
               ((com.spire.presentation.packages.sprpdja)(recoveredValue4)).spr_u222C__uFEFF__u2014_();
               return (com.spire.presentation.packages.sprgmja)(recoveredValue43);
            }
            }
            ((com.spire.presentation.packages.sprpdja)(recoveredValue4)).spr_u222C__uFEFF__u2014_();
            return (com.spire.presentation.packages.sprgmja)(recoveredValue43);
         }
      }
   }
}
