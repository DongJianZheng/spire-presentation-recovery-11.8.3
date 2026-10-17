package com.spire.presentation.packages;

import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class sprycl extends sprvll {
   private sprdul spr_u2031_ = new sprdul(new sprjrl());

   public sprycl spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprdul(new sprpfl(s));
      return this;
   }

   @Override
   public byte[] spr_u3028__u244A_/* $VF was: spr〨⑊ */(sprddm sprddm, byte[] abyte, sprnfg sprnfg) throws sprlyl {
      Key key = this.spr_u2031_.spr_u3027__u2328_/* $VF was: spr〧⌨ */(sprnfg);
      Cipher cipher = this.spr_u2031_.spr_u224B__u246B_/* $VF was: spr≋⑫ */(sprddm.spr_u250F_/* $VF was: spr┏ */());

      try {
         IvParameterSpec ivparameterspec = new IvParameterSpec(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprddm.spr_u25D1_/* $VF was: spr◑ */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
         byte b0 = 3;
         cipher.init(3, new SecretKeySpec(abyte, cipher.getAlgorithm()), ivparameterspec);
         return cipher.wrap(key);
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprlyl(
            new StringBuilder()
               .insert(0, sprbtaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("a)l&m<\"8p'a-q;\"+m&v-l<\"-l+p1r<k'lhi-{r\""))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   @Override
   public byte[] spr_u2026__u00AC_/* $VF was: spr…¬ */(int i, sprddm sprddm, int j) throws sprlyl {
      return this.spr_u2031_.spr_u2547__u246B_/* $VF was: spr╇⑫ */(i, this.spr_u2020_, sprddm, j);
   }

   public sprycl(sprlem sprlem, char[] achar) {
      super(sprlem, achar);
   }

   public sprycl spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprdul(new sprdhl(provider));
      return this;
   }
}
