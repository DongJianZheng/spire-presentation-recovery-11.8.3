package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PublicKey;

public class sprjif implements PublicKey {
   private static final long spr_u201D_ = 1L;
   private sprxxe spr_u2031_;

   public sprjif(sprxxe sprxxe) {
      this.spr_u2031_ = sprxxe;
   }

   public int spr_u2449__u2046_/* $VF was: spr⑉⁆ */() {
      return this.spr_u2031_.spr_u2449__u2046_/* $VF was: spr⑉⁆ */();
   }

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u2031_.spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
   }

   @Override
   public int hashCode() {
      return 37 * (this.spr_u2031_.spr_u2444__u00AC_/* $VF was: spr⑄¬ */() + 37 * this.spr_u2031_.spr_u2449__u2046_/* $VF was: spr⑉⁆ */()) + this.spr_u2031_.spr_u2584__u2020_/* $VF was: spr▄† */().hashCode();
   }

   public spraye spr_u2584__u2020_/* $VF was: spr▄† */() {
      return this.spr_u2031_.spr_u2584__u2020_/* $VF was: spr▄† */();
   }

   @Override
   public String getAlgorithm() {
      return sprhao.spr_u2156__u201C_/* $VF was: spr⅖“ */("XjPe|lvl");
   }

   @Override
   public String toString() {
      String s = sprdmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d`\u0015o9f3f\u0000v2o9`\u001bf)9Z");
      s = new StringBuilder()
         .insert(0, s)
         .append(sprhao.spr_u2156__u201C_/* $VF was: spr⅖“ */("5epgr}})zo5}}l5jzmp)5)5)5)5)/)"))
         .append(this.spr_u2031_.spr_u2444__u00AC_/* $VF was: spr⑄¬ */())
         .append("\n")
         .toString();
      s = new StringBuilder()
         .insert(0, s)
         .append(sprdmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("#5q\"l\"#3l\"q5`$j?mp`1s1a9o9w)9p"))
         .append(this.spr_u2031_.spr_u2449__u2046_/* $VF was: spr⑉⁆ */())
         .append("\n")
         .toString();
      return new StringBuilder()
         .insert(0, s)
         .append(sprhao.spr_u2156__u201C_/* $VF was: spr⅖“ */("5npgp{t}z{5dt}g`m)5)5)5)5)5)/)"))
         .append(this.spr_u2031_.spr_u2584__u2020_/* $VF was: spr▄† */())
         .toString();
   }

   public spryye spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u2031_;
   }

   @Override
   public String getFormat() {
      return sprdmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b-e3i");
   }

   @Override
   public boolean equals(Object object) {
      if (object instanceof sprjif) {
         sprjif sprjif = (sprjif)object;
         return this.spr_u2031_.spr_u2444__u00AC_/* $VF was: spr⑄¬ */() == sprjif.spr_u2444__u00AC_/* $VF was: spr⑄¬ */()
            && this.spr_u2031_.spr_u2449__u2046_/* $VF was: spr⑉⁆ */() == sprjif.spr_u2449__u2046_/* $VF was: spr⑉⁆ */()
            && this.spr_u2031_.spr_u2584__u2020_/* $VF was: spr▄† */().equals(sprjif.spr_u2584__u2020_/* $VF was: spr▄† */());
      } else {
         return false;
      }
   }

   public int spr_u2522__u2046_/* $VF was: spr┢⁆ */() {
      return this.spr_u2031_.spr_u2522__u2046_/* $VF was: spr┢⁆ */();
   }

   @Override
   public byte[] getEncoded() {
      sprppg sprppg = new sprppg(this.spr_u2031_.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(), this.spr_u2031_.spr_u2449__u2046_/* $VF was: spr⑉⁆ */(), this.spr_u2031_.spr_u2584__u2020_/* $VF was: spr▄† */());
      sprddm sprddm = new sprddm(sprbn.spr_u00B6_);

      try {
         return new sprvhm(sprddm, sprppg).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }
}
