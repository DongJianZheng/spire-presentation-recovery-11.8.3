package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcrg;
import com.spire.presentation.packages.sprdm;
import com.spire.presentation.packages.sprjzg;
import com.spire.presentation.packages.sprmah;
import com.spire.presentation.packages.sprtqg;
import com.spire.presentation.packages.sprvbh;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.KeyPair;
import java.util.Date;

public class sprvyg extends sprcrg {
   public sprvyg(int i, sprdm sprdm, KeyPair keypair, Date date) throws sprtqg {
      this.spr_u201D_ = spr_u2513__u232B_/* $VF was: spr┓⌫ */(i, sprdm, keypair.getPublic(), date);
      this.spr_u2031_ = spr_u2030__u232B_/* $VF was: spr‰⌫ */(this.spr_u201D_, keypair.getPrivate());
   }

   public sprvyg(int i, KeyPair keypair, Date date) throws sprtqg {
      this.spr_u201D_ = spr_u252A__u232B_/* $VF was: spr┪⌫ */(i, keypair.getPublic(), date);
      this.spr_u2031_ = spr_u2030__u232B_/* $VF was: spr‰⌫ */(this.spr_u201D_, keypair.getPrivate());
   }

   private static /* synthetic */ sprmah spr_u2030__u232B_(sprvbh arg0, PrivateKey arg1) throws sprtqg {
        return new sprjzg().spr_u21C7__u232B_(arg0, arg1);
    }

   private static com.spire.presentation.packages.sprvbh spr_u252A__u232B_(int arg0, java.security.PublicKey arg1, java.util.Date arg2) throws com.spire.presentation.packages.sprtqg {
      com.spire.presentation.packages.sprjzg recoveredValue1 = new com.spire.presentation.packages.sprjzg();
      com.spire.presentation.packages.sprvbh recoveredValue2 = ((com.spire.presentation.packages.sprjzg)(recoveredValue1)).spr_u2530__u232B_((int)(arg0), (java.security.PublicKey)(arg1), (java.util.Date)(arg2));
      return (com.spire.presentation.packages.sprvbh)(recoveredValue2);
   }

   private static com.spire.presentation.packages.sprvbh spr_u2513__u232B_(int arg0, com.spire.presentation.packages.sprdm arg1, java.security.PublicKey arg2, java.util.Date arg3) throws com.spire.presentation.packages.sprtqg {
      com.spire.presentation.packages.sprjzg recoveredValue1 = new com.spire.presentation.packages.sprjzg();
      com.spire.presentation.packages.sprvbh recoveredValue2 = ((com.spire.presentation.packages.sprjzg)(recoveredValue1)).spr_u224B__u232B_((int)(arg0), (com.spire.presentation.packages.sprdm)(arg1), (java.security.PublicKey)(arg2), (java.util.Date)(arg3));
      return (com.spire.presentation.packages.sprvbh)(recoveredValue2);
   }
}
