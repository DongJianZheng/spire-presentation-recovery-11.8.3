package com.spire.presentation.packages;

import java.io.IOException;

public class sprpaq extends sprbeq {
   private final sprbeq spr_u201D_;
   private final sprfka spr_u2031_;

   @Override
   public sprmiq spr_u2527__u2536_/* $VF was: spr┧┶ */() {
      return this.spr_u201D_.spr_u2527__u2536_/* $VF was: spr┧┶ */();
   }

   @Override
   public long spr_u2592__u2536_/* $VF was: spr▒┶ */() throws IOException {
      return this.spr_u201D_.spr_u2592__u2536_/* $VF was: spr▒┶ */();
   }

   @Override
   public void spr_u2557__u2533_/* $VF was: spr╗┳ */(sprhla sprhla) throws IOException {
      sprhla sprhlax = sprvwp.spr_u2595__u252B_/* $VF was: spr▕┫ */(this.spr_u2023__u2536_/* $VF was: spr‣┶ */(sprhla));
      this.spr_u201D_.spr_u2557__u2533_/* $VF was: spr╗┳ */(sprhlax);
      sprhlax.flush();
   }

   public sprpaq(sprbeq sprbeq, sprfka sprfka) {
      this.spr_u201D_ = sprbeq;
      this.spr_u2031_ = sprfka;
   }

   public static com.spire.presentation.packages.sprfka spr_u3028__u2533_(com.spire.presentation.packages.sprpaq arg0) {
      com.spire.presentation.packages.sprfka recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprwda spr_u2023__u2536_(com.spire.presentation.packages.sprwda arg0) {
      com.spire.presentation.packages.sprabq recoveredValue1 = new com.spire.presentation.packages.sprabq((com.spire.presentation.packages.sprpaq)(this), (com.spire.presentation.packages.sprwda)(arg0));
      return (com.spire.presentation.packages.sprwda)(recoveredValue1);
   }
}
