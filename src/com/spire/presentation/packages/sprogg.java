package com.spire.presentation.packages;

import java.io.OutputStream;
import javax.crypto.Mac;
import javax.crypto.SecretKey;

public class sprogg implements sprsf {
   public final sprdig spr_u203C_;
   public final javax.crypto.Mac spr_u201D_;
   public final javax.crypto.SecretKey spr_u2031_;

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u201D_.doFinal();
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return new sprddm(
         sprdl.spr_u2508_,
         new sprtmm(
            new sprddm(
               sprdl.spr_u00B6_,
               new spryrm(
                  sprdig.spr_u2242__u2327_/* $VF was: spr≂⌧ */(this.spr_u203C_),
                  sprdig.spr_u232C__u2327_/* $VF was: spr⌬⌧ */(this.spr_u203C_),
                  (sprdig.spr_u2155__u2327_/* $VF was: spr⅕⌧ */(this.spr_u203C_) + 7) / 8,
                  sprdig.spr_u222C__u2327_/* $VF was: spr∬⌧ */(this.spr_u203C_)
               )
            ),
            sprdig.spr_u21A1__u2327_/* $VF was: spr↡⌧ */(this.spr_u203C_)
         )
      );
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return new sprtck(this.spr_u201D_);
   }

   @Override
   public sprnfg spr_u2447_/* $VF was: spr⑇ */() {
      return new sprnfg(this.spr_u250C_/* $VF was: spr┌ */(), this.spr_u2031_.getEncoded());
   }

   public sprogg(sprdig sprdig, Mac mac, SecretKey secretkey) {
      this.spr_u203C_ = sprdig;
      this.spr_u201D_ = mac;
      this.spr_u2031_ = secretkey;
   }
}
