package com.spire.presentation.packages;

import java.io.IOException;

public class sprjqp implements sprrca {
   public final sprrca spr_u201D_;
   public final sprlxp spr_u2031_;

   @Override
   public String toString() {
      return new StringBuilder().insert(0, sprqyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("}vEk_QUhYjIq\u0012vSpNfY-")).append(this.spr_u201D_).append(")").toString();
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void close() throws IOException {
      boolean flag = false;

      try {
         try {
            this.spr_u201D_.close();
            flag = true;
         } catch (IOException ioexception) {
            throw this.spr_u2031_.spr_u253D__u2536_/* $VF was: spr┽┶ */(ioexception);
         }
      } catch (Throwable throwable) {
         this.spr_u2031_.spr_u2446__u2536_/* $VF was: spr⑆┶ */(flag);
         throw throwable;
      }

      this.spr_u2031_.spr_u2446__u2536_/* $VF was: spr⑆┶ */(flag);
   }

   public sprjqp(sprlxp sprlxp, sprrca sprrca) {
      this.spr_u2031_ = sprlxp;
      this.spr_u201D_ = sprrca;
   }

   @Override
   public spratp spr_u2527__u00A9_/* $VF was: spr┧© */() {
      return this.spr_u2031_;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public long spr_u251F__u00A9_/* $VF was: spr┟© */(sprhrp sprhrp, long i) throws IOException {
      boolean flag = false;
      this.spr_u2031_.spr_u2587__u252B_/* $VF was: spr▇┫ */();

      long k;
      try {
         try {
            long j = this.spr_u201D_.spr_u251F__u00A9_/* $VF was: spr┟© */(sprhrp, i);
            flag = true;
            k = j;
         } catch (IOException ioexception) {
            throw this.spr_u2031_.spr_u253D__u2536_/* $VF was: spr┽┶ */(ioexception);
         }
      } catch (Throwable throwable) {
         this.spr_u2031_.spr_u2446__u2536_/* $VF was: spr⑆┶ */(flag);
         throw throwable;
      }

      this.spr_u2031_.spr_u2446__u2536_/* $VF was: spr⑆┶ */(flag);
      return k;
   }
}
