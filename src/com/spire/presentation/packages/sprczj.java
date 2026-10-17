package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;

public class sprczj implements DHPublicKey {
   private BigInteger spr_u2020_;
   private transient sprryk spr_u2026_;
   public static final long spr_u203C_ = -216691575254424324L;
   private transient DHParameterSpec spr_u201D_;
   private transient sprvhm spr_u2031_;

   public sprczj(sprvhm sprvhm) {
      this.spr_u2031_ = sprvhm;

      sprktm sprktm;
      try {
         sprktm = (sprktm)sprvhm.spr_u2156__u21A0_/* $VF was: spr⅖↠ */();
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            sprwmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\bq\u0007k\u000fcFn\ba\t'\u0015s\u0014r\u0005s\u0013u\u0003'\u000fiFC.'\u0016r\u0004k\u000fdFl\u0003~")
         );
      }

      this.spr_u2020_ = sprktm.spr_u2540_/* $VF was: spr╀ */();
      sprszm sprszm = com.spire.presentation.packages.sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */());
      sprlem sprlem;
      if ((sprlem = sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */()).spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u2509_) || this.spr_u252D__u233E_/* $VF was: spr┭⌾ */(sprszm)
         )
       {
         sproom sproom;
         if ((sproom = com.spire.presentation.packages.sproom.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm)).spr_u2535__uFE3C_/* $VF was: spr┵︼ */() != null) {
            this.spr_u201D_ = new DHParameterSpec(
               sproom.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sproom.spr_u2584__u2020_/* $VF was: spr▄† */(), sproom.spr_u2535__uFE3C_/* $VF was: spr┵︼ */().intValue()
            );
            this.spr_u2026_ = new sprryk(this.spr_u2020_, new sprwsk(this.spr_u201D_.getP(), this.spr_u201D_.getG(), null, this.spr_u201D_.getL()));
         } else {
            this.spr_u201D_ = new DHParameterSpec(sproom.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sproom.spr_u2584__u2020_/* $VF was: spr▄† */());
            this.spr_u2026_ = new sprryk(this.spr_u2020_, new sprwsk(this.spr_u201D_.getP(), this.spr_u201D_.getG()));
         }
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprbr.spr_u2023_)) {
         sprdgm sprdgm;
         sprhdm sprhdm;
         sprczj sprczj;
         if ((sprhdm = (sprdgm = com.spire.presentation.packages.sprdgm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm)).spr_u2585__u2501_/* $VF was: spr▅━ */()) != null) {
            this.spr_u2026_ = new sprryk(
               this.spr_u2020_,
               new sprwsk(
                  sprdgm.spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
                  sprdgm.spr_u2584__u2020_/* $VF was: spr▄† */(),
                  sprdgm.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(),
                  sprdgm.spr_u215B__uFE3B_/* $VF was: spr⅛︻ */(),
                  new sprsuk(sprhdm.spr_u222E__u2031_/* $VF was: spr∮‱ */(), sprhdm.spr_u2553__u21AE_/* $VF was: spr╓↮ */().intValue())
               )
            );
            sprczj = this;
         } else {
            this.spr_u2026_ = new sprryk(
               this.spr_u2020_,
               new sprwsk(
                  sprdgm.spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
                  sprdgm.spr_u2584__u2020_/* $VF was: spr▄† */(),
                  sprdgm.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(),
                  sprdgm.spr_u215B__uFE3B_/* $VF was: spr⅛︻ */(),
                  null
               )
            );
            sprczj = this;
         }

         sprczj.spr_u201D_ = new sprrhi(this.spr_u2026_.spr_u25D1_/* $VF was: spr◑ */());
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprpfm.spr_u2156__u201C_/* $VF was: spr⅖“ */("n2p2t+u|z0|3i5o4v|o%k9!|")).append(sprlem).toString()
         );
      }
   }

   @Override
   public int hashCode() {
      return this.getY().hashCode() ^ this.getParams().getG().hashCode() ^ this.getParams().getP().hashCode() ^ this.getParams().getL();
   }

   public sprryk spr_u2158__u233C_/* $VF was: spr⅘⌼ */() {
      return this.spr_u2026_;
   }

   @Override
   public String toString() {
      return sprdwj.spr_u203C__u2440_/* $VF was: spr‼⑀ */(sprwmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"O"), this.spr_u2020_, new sprwsk(this.spr_u201D_.getP(), this.spr_u201D_.getG()));
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof DHPublicKey)) {
         return false;
      }

      DHPublicKey dhpublickey = (DHPublicKey)object;
      return this.getY().equals(dhpublickey.getY())
         && this.getParams().getG().equals(dhpublickey.getParams().getG())
         && this.getParams().getP().equals(dhpublickey.getParams().getP())
         && this.getParams().getL() == dhpublickey.getParams().getL();
   }

   public sprczj(BigInteger biginteger, DHParameterSpec dhparameterspec) {
      this.spr_u2020_ = biginteger;
      this.spr_u201D_ = dhparameterspec;
      if (dhparameterspec instanceof sprrhi) {
         this.spr_u2026_ = new sprryk(biginteger, ((sprrhi)dhparameterspec).spr_u2121__uFE3B_/* $VF was: spr℡︻ */());
      } else {
         this.spr_u2026_ = new sprryk(biginteger, new sprwsk(dhparameterspec.getP(), dhparameterspec.getG()));
      }
   }

   @Override
   public byte[] getEncoded() {
      if (this.spr_u2031_ != null) {
         return sprjij.spr_u2504__u222F_/* $VF was: spr┄∯ */(this.spr_u2031_);
      }

      if (this.spr_u201D_ instanceof sprrhi && ((sprrhi)this.spr_u201D_).spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() != null) {
         sprwsk sprwsk;
         sprsuk sprsuk = (sprwsk = ((sprrhi)this.spr_u201D_).spr_u2121__uFE3B_/* $VF was: spr℡︻ */()).spr_u232D__uFE3C_/* $VF was: spr⌭︼ */();
         sprhdm sprhdm = null;
         if (sprsuk != null) {
            sprhdm = new sprhdm(sprsuk.spr_u222E__u2031_/* $VF was: spr∮‱ */(), sprsuk.spr_u322D__u20DF__uFE3B_/* $VF was: spr㈭⃟︻ */());
         }

         return sprjij.spr_u2046__u2242_/* $VF was: spr⁆≂ */(
            new sprddm(
               sprbr.spr_u2023_,
               new sprdgm(
                     sprwsk.spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
                     sprwsk.spr_u2584__u2020_/* $VF was: spr▄† */(),
                     sprwsk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(),
                     sprwsk.spr_u215B__uFE3B_/* $VF was: spr⅛︻ */(),
                     sprhdm
                  )
                  .spr_u201C_/* $VF was: spr“ */()
            ),
            new sprktm(this.spr_u2020_)
         );
      } else {
         return sprjij.spr_u2046__u2242_/* $VF was: spr⁆≂ */(
            new sprddm(sprdl.spr_u2509_, new sproom(this.spr_u201D_.getP(), this.spr_u201D_.getG(), this.spr_u201D_.getL()).spr_u201C_/* $VF was: spr“ */()), new sprktm(this.spr_u2020_)
         );
      }
   }

   @Override
   public String getAlgorithm() {
      return sprpfm.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u0014");
   }

   @Override
   public String getFormat() {
      return sprwmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("_H2V>");
   }

   public sprczj(DHPublicKeySpec dhpublickeyspec) {
      this.spr_u2020_ = dhpublickeyspec.getY();
      sprczj sprczj;
      if (dhpublickeyspec instanceof sprtdi) {
         this.spr_u201D_ = ((sprtdi)dhpublickeyspec).spr_u253E__u2013_/* $VF was: spr┾– */();
         sprczj = this;
      } else {
         sprczj = this;
         this.spr_u201D_ = new DHParameterSpec(dhpublickeyspec.getP(), dhpublickeyspec.getG());
      }

      if (sprczj.spr_u201D_ instanceof sprrhi) {
         sprrhi sprrhi = (sprrhi)this.spr_u201D_;
         this.spr_u2026_ = new sprryk(this.spr_u2020_, sprrhi.spr_u2121__uFE3B_/* $VF was: spr℡︻ */());
      } else {
         this.spr_u2026_ = new sprryk(this.spr_u2020_, new sprwsk(dhpublickeyspec.getP(), dhpublickeyspec.getG()));
      }
   }

   public sprczj(DHPublicKey dhpublickey) {
      this.spr_u2020_ = dhpublickey.getY();
      this.spr_u201D_ = dhpublickey.getParams();
      if (this.spr_u201D_ instanceof sprrhi) {
         sprrhi sprrhi = (sprrhi)this.spr_u201D_;
         this.spr_u2026_ = new sprryk(this.spr_u2020_, sprrhi.spr_u2121__uFE3B_/* $VF was: spr℡︻ */());
      } else {
         this.spr_u2026_ = new sprryk(this.spr_u2020_, new sprwsk(this.spr_u201D_.getP(), this.spr_u201D_.getG()));
      }
   }

   @Override
   public BigInteger getY() {
      return this.spr_u2020_;
   }

   @Override
   public DHParameterSpec getParams() {
      return this.spr_u201D_;
   }

   public sprczj(sprryk sprryk) {
      this.spr_u2020_ = sprryk.spr_u3181_();
      this.spr_u201D_ = new sprrhi(sprryk.spr_u25D1_/* $VF was: spr◑ */());
      this.spr_u2026_ = sprryk;
   }

   private boolean spr_u252D__u233E_(com.spire.presentation.packages.sprszm arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue0 != 2) {
         int recoveredValue1 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (recoveredValue1 <= 3) {
            com.spire.presentation.packages.sprco recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
            com.spire.presentation.packages.sprktm recoveredValue3 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
            com.spire.presentation.packages.sprktm recoveredValue4 = recoveredValue3;
            com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
            com.spire.presentation.packages.sprktm recoveredValue6 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
            com.spire.presentation.packages.sprktm recoveredValue7 = recoveredValue6;
            java.math.BigInteger recoveredValue8 = ((com.spire.presentation.packages.sprktm)(recoveredValue4)).spr_u2540_();
            java.math.BigInteger recoveredValue9 = ((com.spire.presentation.packages.sprktm)(recoveredValue7)).spr_u2540_();
            int recoveredValue10 = ((java.math.BigInteger)(recoveredValue9)).bitLength();
            long recoveredValue11 = (long)(recoveredValue10);
            java.math.BigInteger recoveredValue12 = java.math.BigInteger.valueOf((long)(recoveredValue11));
            int recoveredValue13 = ((java.math.BigInteger)(recoveredValue8)).compareTo((java.math.BigInteger)(recoveredValue12));
            if (recoveredValue13 <= 0) {
               return ((1 & 1) != 0);
            } else {
               return ((0 & 1) != 0);
            }
         } else {
            return ((0 & 1) != 0);
         }
      } else {
         return ((1 & 1) != 0);
      }
   }
}
