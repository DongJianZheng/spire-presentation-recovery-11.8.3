package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PublicKey;

public class sproof implements sprbj, PublicKey {
   private static final long spr_u201D_ = 1L;
   private transient sprvef spr_u2031_;

   @Override
   public byte[] getEncoded() {
      sprkhg sprkhg = new sprkhg(
         this.spr_u2031_.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
         this.spr_u2031_.spr_u2449__u2046_/* $VF was: spr⑉⁆ */(),
         this.spr_u2031_.spr_u2584__u2020_/* $VF was: spr▄† */(),
         sprmdi.spr_u254B__u233C_/* $VF was: spr╋⌼ */(this.spr_u2031_.spr_u2525_/* $VF was: spr┥ */())
      );
      sprddm sprddm = new sprddm(sprbn.spr_u2022_);

      try {
         return new sprvhm(sprddm, sprkhg).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   public sproof(sprvef sprvef) {
      this.spr_u2031_ = sprvef;
   }

   @Override
   public String getAlgorithm() {
      return sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\fd\u0003H\nB\n\f,b.\u0013");
   }

   @Override
   public String getFormat() {
      return sprfbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("G3*-&");
   }

   public spraye spr_u2584__u2020_/* $VF was: spr▄† */() {
      return this.spr_u2031_.spr_u2584__u2020_/* $VF was: spr▄† */();
   }

   public int spr_u2449__u2046_/* $VF was: spr⑉⁆ */() {
      return this.spr_u2031_.spr_u2449__u2046_/* $VF was: spr⑉⁆ */();
   }

   @Override
   public String toString() {
      String s = sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\fd\u0003H\nB\nq\u001aC\u0003H\fj\nXU+");
      s = new StringBuilder()
         .insert(0, s)
         .append(sprfbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("=sxqzku?ry=kuz=|r{x?=?=?=?=?'?"))
         .append(this.spr_u2031_.spr_u2444__u00AC_/* $VF was: spr⑄¬ */())
         .append("\n")
         .toString();
      s = new StringBuilder()
         .insert(0, s)
         .append(sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("OD\u001dS\u0000SOB\u0000S\u001dD\fU\u0006N\u0001\u0001\f@\u001f@\rH\u0003H\u001bXU\u0001"))
         .append(this.spr_u2031_.spr_u2449__u2046_/* $VF was: spr⑉⁆ */())
         .append("\n")
         .toString();
      return new StringBuilder()
         .insert(0, s)
         .append(sprfbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("=xxqxm|krm=r|kove?=?=?=?=?=?'?"))
         .append(this.spr_u2031_.spr_u2584__u2020_/* $VF was: spr▄† */().toString())
         .toString();
   }

   public int spr_u2522__u2046_/* $VF was: spr┢⁆ */() {
      return this.spr_u2031_.spr_u2522__u2046_/* $VF was: spr┢⁆ */();
   }

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u2031_.spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
   }

   @Override
   public boolean equals(Object object) {
      if (object != null && object instanceof sproof) {
         sproof sproof = (sproof)object;
         return this.spr_u2031_.spr_u2444__u00AC_/* $VF was: spr⑄¬ */() == sproof.spr_u2444__u00AC_/* $VF was: spr⑄¬ */()
            && this.spr_u2031_.spr_u2449__u2046_/* $VF was: spr⑉⁆ */() == sproof.spr_u2449__u2046_/* $VF was: spr⑉⁆ */()
            && this.spr_u2031_.spr_u2584__u2020_/* $VF was: spr▄† */().equals(sproof.spr_u2584__u2020_/* $VF was: spr▄† */());
      } else {
         return false;
      }
   }

   public spryye spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u2031_;
   }

   @Override
   public int hashCode() {
      return 37 * (this.spr_u2031_.spr_u2444__u00AC_/* $VF was: spr⑄¬ */() + 37 * this.spr_u2031_.spr_u2449__u2046_/* $VF was: spr⑉⁆ */()) + this.spr_u2031_.spr_u2584__u2020_/* $VF was: spr▄† */().hashCode();
   }
}
