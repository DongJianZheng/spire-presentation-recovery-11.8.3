package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.SecureRandom;

public class sprmfl {
   private sprdul spr_u201D_ = new sprdul(new sprjrl());
   private SecureRandom spr_u2031_;

   public sprmfl spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u201D_ = new sprdul(new sprpfl(s));
      return this;
   }

   public sprmfl spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u201D_ = new sprdul(new sprdhl(provider));
      return this;
   }

   public AlgorithmParameters spr_u2542__u244A_/* $VF was: spr╂⑊ */(sprddm sprddm) throws sprlyl {
      if (sprddm.spr_u25D1_/* $VF was: spr◑ */() == null) {
         return null;
      }

      try {
         AlgorithmParameters algorithmparameters;
         sproul.spr_u3027__u233C_/* $VF was: spr〧⌼ */(
            algorithmparameters = this.spr_u201D_.spr_u2545__u246B_/* $VF was: spr╅⑫ */(sprddm.spr_u250F_/* $VF was: spr┏ */()), sprddm.spr_u25D1_/* $VF was: spr◑ */()
         );
         return algorithmparameters;
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprlyl(
            sproyh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0019w\u00141\u000e6\u001c\u007f\u0014rZf\u001bd\u001b{\u001fb\u001fd\t6\u001cy\b6\u001bz\u001dy\b\u007f\u000e~\u0017"
            ),
            nosuchalgorithmexception
         );
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new sprlyl(sprpcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\\O\u001aU\u001dGTOY\u0001MSRWTEXS\u001dGRS\u001d@QFRSTUUL"), nosuchproviderexception);
      }
   }
}
