package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Set;

public class sprcyd {
   private sprszd spr_u201D_;
   private sprcge spr_u2031_;

   public boolean spr_u2557__u2042_/* $VF was: spr╗⁂ */(sprja sprja) throws sprexd {
      sprbee sprbee;
      if (!sprlod.spr_u2536__u2030_/* $VF was: spr┶‰ */((sprbee = this.spr_u2031_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */()).spr_u2046_/* $VF was: spr⁆ */(), this.spr_u2031_.spr_u2518__u203B_/* $VF was: spr┘※ */())) {
         throw new sprexd(sprwry.spr_u2156__u201C_/* $VF was: spr⅖“ */("N(Z/\\5H3XaT/K Q(Ya\u0010a\\-Z.O(I)PaT%X/I([(X3\u001d,T2P I\"U"));
      }

      sprga sprga;
      try {
         OutputStream outputstream = (sprga = sprja.spr_u2446_/* $VF was: spr⑆ */(sprbee.spr_u2046_/* $VF was: spr⁆ */())).spr_u233C_/* $VF was: spr⌼ */();
         new sprpve(outputstream).spr_u2158__u21C6_/* $VF was: spr⅘⇆ */(sprbee);
         outputstream.close();
      } catch (Exception exception) {
         throw new sprexd(
            new StringBuilder().insert(0, sprvmz.spr_u2156__u201C_/* $VF was: spr⅖“ */("$r0~=yqh><!n>\u007f4o\"<\"u6r0h$n4&q")).append(exception.getMessage()).toString(),
            exception
         );
      }

      return sprga.spr_u2519_/* $VF was: spr┙ */(this.spr_u2031_.spr_u2046_/* $VF was: spr⁆ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */());
   }

   public sprdce spr_u2503__u203B_/* $VF was: spr┃※ */() {
      return this.spr_u2031_.spr_u2503__u203B_/* $VF was: spr┃※ */();
   }

   public sprcyd(sprcge sprcge) {
      this.spr_u2031_ = sprcge;
      this.spr_u201D_ = sprcge.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u25A1__u201D_/* $VF was: spr□” */();
   }

   public byte[] spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u2031_.spr_u2046_/* $VF was: spr⁆ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   public List spr_u322E__u20DE__u201D_/* $VF was: spr㈮⃞” */() {
      return sprlod.spr_u244A__u201D_/* $VF was: spr⑊” */(this.spr_u201D_);
   }

   public Date spr_u00A9_/* $VF was: spr© */() {
      return this.spr_u2031_.spr_u3180__u21A0_/* $VF was: sprㆀ↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
   }

   public Set spr_u2515__u2021_/* $VF was: spr┕‡ */() {
      return sprlod.spr_u2446__u21AE_/* $VF was: spr⑆↮ */(this.spr_u201D_);
   }

   public int spr_u2546__u21AE_/* $VF was: spr╆↮ */() {
      return this.spr_u2031_.spr_u2546__u21AE_/* $VF was: spr╆↮ */();
   }

   public sprcyd(byte[] abyte) throws IOException {
      this(spr_u233E__u203B_/* $VF was: spr⌾※ */(abyte));
   }

   public spruhe spr_u2019__u203B_/* $VF was: spr’※ */() {
      return spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2019__u203B_/* $VF was: spr’※ */());
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */();
   }

   public Set spr_uFEFF__u2014__u2021_/* $VF was: spr﻿—‡ */() {
      return sprlod.spr_u2102__u21AE_/* $VF was: sprℂ↮ */(this.spr_u201D_);
   }

   public spruhe spr_u2022_/* $VF was: spr• */() {
      return spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2022_/* $VF was: spr• */());
   }

   public sprije spr_u2518__u203B_/* $VF was: spr┘※ */() {
      return this.spr_u2031_.spr_u2518__u203B_/* $VF was: spr┘※ */();
   }

   public sprcge spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprcyd)) {
         return false;
      }

      sprcyd sprcyd = (sprcyd)object;
      return this.spr_u2031_.equals(sprcyd.spr_u2031_);
   }

   public boolean spr_u2536__u201D_/* $VF was: spr┶” */() {
      return this.spr_u201D_ != null;
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   public boolean spr_u2580__u21AE_/* $VF was: spr▀↮ */(Date date) {
      return !date.before(this.spr_u2031_.spr_u215C__u21A0_/* $VF was: spr⅜↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */())
         && !date.after(this.spr_u2031_.spr_u3180__u21A0_/* $VF was: sprㆀ↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */());
   }

   public sprtie spr_u2530__u201D_/* $VF was: spr┰” */(sprtzd sprtzd) {
      return this.spr_u201D_ != null ? this.spr_u201D_.spr_u2530__u201D_/* $VF was: spr┰” */(sprtzd) : null;
   }

   public BigInteger spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u2031_.spr_u00AC_/* $VF was: spr¬ */().spr_u2540_/* $VF was: spr╀ */();
   }

   public Date spr_u2020_/* $VF was: spr† */() {
      return this.spr_u2031_.spr_u215C__u21A0_/* $VF was: spr⅜↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
   }

   public sprszd spr_u25A1__u201D_/* $VF was: spr□” */() {
      return this.spr_u201D_;
   }

   /** @deprecated */
   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_.spr_u2546__u21AE_/* $VF was: spr╆↮ */();
   }











   /** @deprecated */

   private static sprcge spr_u233E__u203B_(byte[] arg0) throws IOException {
      try {
         return sprcge.spr_u2531__u201C_(sprvva.spr_u25D1__u2019_(arg0));
      } catch (ClassCastException var2) {
         throw new sprqwd((new StringBuilder()).insert(0, sprwry.spr_u2156__u201C_(",\\-[.O,X%\u001d%\\5\\{\u001d")).append(var2.getMessage()).toString(), var2);
      } catch (IllegalArgumentException var3) {
         throw new sprqwd((new StringBuilder()).insert(0, sprvmz.spr_u2156__u201C_("q0p7s#q4xqx0h0&q")).append(var3.getMessage()).toString(), var3);
      }
   }
}
