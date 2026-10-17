package com.spire.presentation.packages;

import java.io.IOException;

public final class sprtwm extends sprxgf {
   private final spruwm spr_u201D_;
   public static final sprqbn spr_u2031_ = new sprpbn(sprtwm.class, 7);

   public static sprtwm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object != null && !(object instanceof sprtwm)) {
         if (object instanceof sprco) {
            sprxgf sprxgf;
            if ((sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */()) instanceof sprtwm) {
               return (sprtwm)sprxgf;
            }
         } else if (object instanceof byte[]) {
            try {
               return (sprtwm)spr_u2031_.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
            } catch (IOException ioexception) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(
                        0,
                        sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "g\u0013h\u001ed\u0016!\u0006nRb\u001do\u0001u\u0000t\u0011uRn\u0010k\u0017b\u0006!\u0016d\u0001b\u0000h\u0002u\u001dsRg\u0000n\u001f!\u0010x\u0006d)\\H!"
                        )
                     )
                     .append(ioexception.getMessage())
                     .toString()
               );
            }
         }

         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprlrl.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0014M\u0011D\u001a@\u0011\u0001\u0012C\u0017D\u001eU]H\u0013\u0001\u001aD\th\u0013R\t@\u0013B\u0018\u001b]"
                  )
               )
               .append(object.getClass().getName())
               .toString()
         );
      } else {
         return (sprtwm)object;
      }
   }

   @Override
   public int hashCode() {
      return ~this.spr_u201D_.hashCode();
   }

   @Override
   public void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u2031__u2503_/* $VF was: spr‱┃ */((boolean)i, 7);
      this.spr_u201D_.spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen, false);
   }

   @Override
   public boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return false;
   }

   @Override
   public int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) {
      return this.spr_u201D_.spr_u2578__u222E_/* $VF was: spr╸∮ */((boolean)i);
   }

   public static sprtwm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return (sprtwm)spr_u2031_.spr_u253E__u2502_/* $VF was: spr┾│ */(sprnvm, (boolean)i);
   }

   @Override
   public sprxgf spr_u06E9__u201D_/* $VF was: spr۩” */() {
      spruwm spruwm;
      return (spruwm = (spruwm)this.spr_u201D_.spr_u06E9__u201D_/* $VF was: spr۩” */()) == this.spr_u201D_ ? this : new sprtwm(spruwm);
   }

   public sprtwm(spruwm spruwm) {
      if (null == spruwm) {
         throw new NullPointerException(
            sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Uc\u0013r\u0017F\u0000`\u0002i\u001bb!u\u0000h\u001cfU!\u0011`\u001co\u001duRc\u0017!\u001ct\u001em")
         );
      }

      this.spr_u201D_ = spruwm;
   }

   @Override
   public boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      if (!(sprxgf instanceof sprtwm)) {
         return false;
      }

      sprtwm sprtwm = (sprtwm)sprxgf;
      return this.spr_u201D_.spr_u2528__u222D_/* $VF was: spr┨∭ */(sprtwm.spr_u201D_);
   }

   public static sprtwm spr_u2557__u222D_/* $VF was: spr╗∭ */(byte[] abyte) {
      return new sprtwm(spruwm.spr_u2557__u222D_/* $VF was: spr╗∭ */(abyte));
   }

   public spruwm spr_uFEFF__u2014__u2502_/* $VF was: spr﻿—│ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprxgf spr_u253C__u201D_/* $VF was: spr┼” */() {
      spruwm spruwm;
      return (spruwm = (spruwm)this.spr_u201D_.spr_u253C__u201D_/* $VF was: spr┼” */()) == this.spr_u201D_ ? this : new sprtwm(spruwm);
   }
}
