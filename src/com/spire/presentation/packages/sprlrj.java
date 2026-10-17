package com.spire.presentation.packages;

import java.security.cert.CRLException;

public class sprlrj extends sprjpj {
   private final CRLException spr_u203C_;
   private final byte[] spr_u201D_;

   @Override
   public byte[] getEncoded() throws CRLException {
      if (null != this.spr_u203C_) {
         throw this.spr_u203C_;
      } else if (null == this.spr_u201D_) {
         throw new CRLException();
      } else {
         return this.spr_u201D_;
      }
   }

   


   public sprlrj(com.spire.presentation.packages.sprrr arg0, com.spire.presentation.packages.sprffm arg1, java.lang.String arg2, byte[] arg3, boolean arg4, byte[] arg5, java.security.cert.CRLException arg6) {
      super((com.spire.presentation.packages.sprrr)(arg0), (com.spire.presentation.packages.sprffm)(arg1), (java.lang.String)(arg2), (byte[])(arg3), (boolean)(arg4));
      this.spr_u201D_ = arg5;
      this.spr_u203C_ = arg6;
      return;
   }
}
