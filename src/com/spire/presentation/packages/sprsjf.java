package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PrivateKey;

public class sprsjf implements PrivateKey {
   private transient sprwxe spr_u201D_;
   private static final long spr_u2031_ = 1L;

   public sprnhf spr_u2580__u2020_/* $VF was: spr▀† */() {
      return this.spr_u201D_.spr_u2580__u2020_/* $VF was: spr▀† */();
   }

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u201D_.spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
   }

   public spryye spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u201D_;
   }

   @Override
   public byte[] getEncoded() {
      try {
         sprlkg sprlkg = new sprlkg(
            this.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            this.spr_u2522__u2046_/* $VF was: spr┢⁆ */(),
            this.spr_u2580__u2020_/* $VF was: spr▀† */(),
            this.spr_u2242__u2042_/* $VF was: spr≂⁂ */(),
            this.spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
            sprmdi.spr_u254B__u233C_/* $VF was: spr╋⌼ */(this.spr_u201D_.spr_u2525_/* $VF was: spr┥ */())
         );
         sprddm sprddm = new sprddm(sprbn.spr_u2022_);
         return new sprcom(sprddm, sprlkg).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public boolean equals(Object object) {
      if (object != null && object instanceof sprsjf) {
         sprsjf sprsjf = (sprsjf)object;
         return this.spr_u2444__u00AC_/* $VF was: spr⑄¬ */() == sprsjf.spr_u2444__u00AC_/* $VF was: spr⑄¬ */()
            && this.spr_u2522__u2046_/* $VF was: spr┢⁆ */() == sprsjf.spr_u2522__u2046_/* $VF was: spr┢⁆ */()
            && this.spr_u2580__u2020_/* $VF was: spr▀† */().equals(sprsjf.spr_u2580__u2020_/* $VF was: spr▀† */())
            && this.spr_u2242__u2042_/* $VF was: spr≂⁂ */().equals(sprsjf.spr_u2242__u2042_/* $VF was: spr≂⁂ */())
            && this.spr_u2523__u2046_/* $VF was: spr┣⁆ */().equals(sprsjf.spr_u2523__u2046_/* $VF was: spr┣⁆ */())
            && this.spr_u2507__u2046_/* $VF was: spr┇⁆ */().equals(sprsjf.spr_u2507__u2046_/* $VF was: spr┇⁆ */());
      } else {
         return false;
      }
   }

   public int spr_u2522__u2046_/* $VF was: spr┢⁆ */() {
      return this.spr_u201D_.spr_u2522__u2046_/* $VF was: spr┢⁆ */();
   }

   public spraye spr_u2507__u2046_/* $VF was: spr┇⁆ */() {
      return this.spr_u201D_.spr_u2507__u2046_/* $VF was: spr┇⁆ */();
   }

   public spricf[] spr_u2542__u2046_/* $VF was: spr╂⁆ */() {
      return this.spr_u201D_.spr_u2542__u2046_/* $VF was: spr╂⁆ */();
   }

   public sprsjf(sprwxe sprwxe) {
      this.spr_u201D_ = sprwxe;
   }

   @Override
   public int hashCode() {
      return (
               (
                        (
                                 (this.spr_u201D_.spr_u2522__u2046_/* $VF was: spr┢⁆ */() * 37 + this.spr_u201D_.spr_u2444__u00AC_/* $VF was: spr⑄¬ */()) * 37
                                    + this.spr_u201D_.spr_u2580__u2020_/* $VF was: spr▀† */().hashCode()
                              )
                              * 37
                           + this.spr_u201D_.spr_u2242__u2042_/* $VF was: spr≂⁂ */().hashCode()
                     )
                     * 37
                  + this.spr_u201D_.spr_u2523__u2046_/* $VF was: spr┣⁆ */().hashCode()
            )
            * 37
         + this.spr_u201D_.spr_u2507__u2046_/* $VF was: spr┇⁆ */().hashCode();
   }

   @Override
   public String getAlgorithm() {
      return sprhxr.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\u0012%\u001d\t\u0014\u0003\u0014M2#0R");
   }

   public spricf spr_u2242__u2042_/* $VF was: spr≂⁂ */() {
      return this.spr_u201D_.spr_u2242__u2042_/* $VF was: spr≂⁂ */();
   }

   public sprwff spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u201D_.spr_u2523__u2046_/* $VF was: spr┣⁆ */();
   }

   @Override
   public String getFormat() {
      return sprjjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\u0005\u0012\u001drv");
   }

   public int spr_u2449__u2046_/* $VF was: spr⑉⁆ */() {
      return this.spr_u201D_.spr_u2242__u2042_/* $VF was: spr≂⁂ */().spr_u2528_/* $VF was: spr┨ */();
   }
}
