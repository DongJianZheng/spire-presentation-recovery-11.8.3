package com.spire.presentation.packages;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;

public class sprhni extends sprodi {
   private int spr_uFE3C_;
   private int spr_u2023_;

   @Override
   public SecretKey engineGenerateSecret(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof PBEKeySpec) {
         PBEKeySpec pbekeyspec;
         if ((pbekeyspec = (PBEKeySpec)keyspec).getSalt() == null) {
            return new sprhtj(((PBEKeySpec)keyspec).getPassword(), this.spr_uFE3C_ == 1 ? sprhhl.spr_u201D_ : sprhhl.spr_u203C_);
         } else if (pbekeyspec.getIterationCount() <= 0) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(
                     0,
                     sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "(\b+\u000e,\u000e.\u0002x\u000e,\u0002*\u0006,\u000e7\tx\u00047\u00126\u0013x\u0015=\u0016-\u000e*\u0002<]x"
                     )
                  )
                  .append(pbekeyspec.getIterationCount())
                  .toString()
            );
         } else if (pbekeyspec.getKeyLength() <= 0) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(
                     0, sproyh.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0015e\u0013b\u0013`\u001f6\u0011s\u00036\u0016s\u0014q\u000e~Zd\u001fg\u000f\u007f\bs\u001e,Z")
                  )
                  .append(pbekeyspec.getKeyLength())
                  .toString()
            );
         } else if (pbekeyspec.getPassword().length == 0) {
            throw new IllegalArgumentException(sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00179\u0014+\u00107\u0015<G=\n(\u0013!"));
         } else if (pbekeyspec instanceof sprfdi) {
            sprfdi sprfdi = (sprfdi)pbekeyspec;
            int k = this.spr_u2503__u233E_/* $VF was: spr┃⌾ */(sprfdi.spr_u2243__u2022_/* $VF was: spr≃• */().spr_u250F_/* $VF was: spr┏ */());
            int l = pbekeyspec.getKeyLength();
            byte b1 = -1;
            sprbj sprbj = sprjdi.spr_u00A9__u2022_/* $VF was: spr©• */(pbekeyspec, this.spr_uFE3C_, k, l);
            return new sprgbi(this.spr_u2031_, this.spr_u201D_, this.spr_uFE3C_, k, l, b1, pbekeyspec, sprbj);
         } else {
            int i = this.spr_u2023_;
            int j = pbekeyspec.getKeyLength();
            byte b0 = -1;
            sprbj sprbjx = sprjdi.spr_u00A9__u2022_/* $VF was: spr©• */(pbekeyspec, this.spr_uFE3C_, i, j);
            return new sprgbi(this.spr_u2031_, this.spr_u201D_, this.spr_uFE3C_, i, j, b0, pbekeyspec, sprbjx);
         }
      } else {
         throw new InvalidKeySpecException(sproyh.spr_u2156__u201C_/* $VF was: spr⅖“ */("3x\fw\u0016\u007f\u001e61s\u0003E\ns\u0019"));
      }
   }

   public sprhni(String s, int i) {
      this(s, i, 1);
   }

   public sprhni(String s, int i, int j) {
      super(s, sprdl.spr_u244A__uFEFF__u2014_);
      this.spr_uFE3C_ = i;
      this.spr_u2023_ = j;
   }

   private int spr_u2503__u233E_(com.spire.presentation.packages.sprlem arg0) throws java.security.spec.InvalidKeySpecException {
      java.util.Map recoveredValue0 = com.spire.presentation.packages.sprivi.spr_u2584__u2022_();
      java.lang.Object recoveredValue1 = ((java.util.Map)(recoveredValue0)).get((java.lang.Object)(arg0));
      java.lang.Integer recoveredValue2 = (java.lang.Integer)((java.lang.Object)(recoveredValue1));
      java.lang.Integer recoveredValue3 = recoveredValue2;
      if (!(recoveredValue2 == null)) {
         int recoveredValue4 = ((java.lang.Integer)(recoveredValue3)).intValue();
         return (int)(recoveredValue4);
      }
      java.security.spec.InvalidKeySpecException recoveredValue13 = new java.security.spec.InvalidKeySpecException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sproyh.spr_u2156__u201C_((java.lang.String)(("3x\fw\u0016\u007f\u001e61s\u0003E\ns\u0019,Zc\u0014}\u0014y\rxZF(PZw\u0016q\u0015d\u0013b\u0012{Z"))))))))).append((java.lang.Object)(arg0))))).toString())));
      throw recoveredValue13;
   }
}
