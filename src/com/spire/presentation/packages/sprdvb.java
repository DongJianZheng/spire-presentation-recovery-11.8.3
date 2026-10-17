package com.spire.presentation.packages;

import com.spire.presentation.converter.equation.word.dls.collections.entityCollection.ObjectMethod;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;

public class sprdvb extends sprcrb {
   private int spr_u2122_;

   public sprdvb(String s, int i) {
      super(s, sprm.spr_u2510_);
      this.spr_u2122_ = i;
   }

   @Override
   public SecretKey engineGenerateSecret(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof PBEKeySpec) {
         PBEKeySpec pbekeyspec;
         if ((pbekeyspec = (PBEKeySpec)keyspec).getSalt() == null) {
            throw new InvalidKeySpecException(ObjectMethod.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018*\u00060\u001c-\u0012c\u0007&\u00046\u001c1\u0010'U0\u0014/\u0001"));
         } else if (pbekeyspec.getIterationCount() <= 0) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(0, sprbye.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fg|a{aym/a{m}i{a`f/k`}a|/zjyza}mk2/"))
                  .append(pbekeyspec.getIterationCount())
                  .toString()
            );
         } else if (pbekeyspec.getKeyLength() <= 0) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(
                     0, ObjectMethod.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u001a0\u001c7\u001c5\u0010c\u001e&\fc\u0019&\u001b$\u0001+U1\u00102\u0000*\u0007&\u0011yU")
                  )
                  .append(pbekeyspec.getKeyLength())
                  .toString()
            );
         } else if (pbekeyspec.getPassword().length == 0) {
            throw new IllegalArgumentException(sprbye.spr_u2156__u201C_/* $VF was: spr⅖“ */("xn{|\u007f`zk(je\u007f|v"));
         } else if (pbekeyspec instanceof sprylb) {
            sprylb sprylb = (sprylb)pbekeyspec;
            int j = this.spr_u224B__u2022_/* $VF was: spr≋• */(sprylb.spr_u2243__u2022_/* $VF was: spr≃• */().spr_u250F_/* $VF was: spr┏ */());
            int k = pbekeyspec.getKeyLength();
            byte b2 = -1;
            sprt sprt = sprvqb.spr_u00A9__u2022_/* $VF was: spr©• */(pbekeyspec, this.spr_u2122_, j, k);
            return new sprmpb(this.spr_u2031_, this.spr_u201D_, this.spr_u2122_, j, k, b2, pbekeyspec, sprt);
         } else {
            byte b0 = 1;
            int i = pbekeyspec.getKeyLength();
            byte b1 = -1;
            sprt sprtx = sprvqb.spr_u00A9__u2022_/* $VF was: spr©• */(pbekeyspec, this.spr_u2122_, b0, i);
            return new sprmpb(this.spr_u2031_, this.spr_u201D_, this.spr_u2122_, b0, i, b1, pbekeyspec, sprtx);
         }
      } else {
         throw new InvalidKeySpecException(ObjectMethod.spr_u2156__u201C_/* $VF was: spr⅖“ */("<-\u0003\"\u0019*\u0011c>&\f\u0010\u0005&\u0016"));
      }
   }

   private int spr_u224B__u2022_(com.spire.presentation.packages.sprtzd arg0) throws java.security.spec.InvalidKeySpecException {
      com.spire.presentation.packages.sprtzd recoveredValue0 = com.spire.presentation.packages.sprji.spr_u2030_;
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprtzd)(arg0)).equals((java.lang.Object)(recoveredValue0));
      if (!((recoveredValue1 ? 1 : 0) == 0)) {
         return (int)(6);
      }
      com.spire.presentation.packages.sprtzd recoveredValue2 = com.spire.presentation.packages.sprm.spr_u2449__uFEFF__u2014_;
      boolean recoveredValue3 = ((com.spire.presentation.packages.sprtzd)(arg0)).equals((java.lang.Object)(recoveredValue2));
      if (!((recoveredValue3 ? 1 : 0) == 0)) {
         return (int)(1);
      }
      java.security.spec.InvalidKeySpecException recoveredValue12 = new java.security.spec.InvalidKeySpecException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(("Ffyicak(Dmv[\u007fml2/}acagxf/X]N/ico`zf|ge/"))))))))).append((java.lang.Object)(arg0))))).toString())));
      throw recoveredValue12;
   }
}
