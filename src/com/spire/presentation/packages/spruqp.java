package com.spire.presentation.packages;

import java.io.IOException;

public class spruqp implements sprwda {
   public final sprwda spr_u201D_;
   public final sprlxp spr_u2031_;

   @Override
   public spratp spr_u2527__u00A9_/* $VF was: spr┧© */() {
      return this.spr_u2031_;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp sprhrp, long i) throws IOException {
      boolean flag = false;
      this.spr_u2031_.spr_u2587__u252B_/* $VF was: spr▇┫ */();

      try {
         try {
            this.spr_u201D_.spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp, i);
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

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void close() throws IOException {
      boolean flag = false;
      this.spr_u2031_.spr_u2587__u252B_/* $VF was: spr▇┫ */();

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

   public spruqp(sprlxp sprlxp, sprwda sprwda) {
      this.spr_u2031_ = sprlxp;
      this.spr_u201D_ = sprwda;
   }

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, sprucaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("$G\u001cZ\u0006`\fY\u0000[\u0010@KG\fZ\u000e\u001c"))
         .append(this.spr_u201D_)
         .append(")")
         .toString();
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void flush() throws IOException {
      boolean flag = false;
      this.spr_u2031_.spr_u2587__u252B_/* $VF was: spr▇┫ */();

      try {
         try {
            this.spr_u201D_.flush();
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
}
