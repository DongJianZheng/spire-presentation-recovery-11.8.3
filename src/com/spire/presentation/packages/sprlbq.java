package com.spire.presentation.packages;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

public final class sprlbq extends sprhfq {
   public URI spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException {
      if (sprndq.spr_u2579__u2506_/* $VF was: spr╹┆ */() == sprijq.spr_u00AE_) {
         sprndq.spr_u258B__u2532_/* $VF was: spr▋┲ */();
         return null;
      }

      try {
         String s = sprndq.spr_u222E__u2532_/* $VF was: spr∮┲ */();
         return "null".equals(s) ? null : new URI(s);
      } catch (URISyntaxException urisyntaxexception) {
         throw new sprfdq(urisyntaxexception);
      }
   }

   public void spr_uFE34__u2531_/* $VF was: spr︴┱ */(sprwzp sprwzp, URI uri) throws IOException {
      sprwzp.spr_u2019__u2531_/* $VF was: spr’┱ */(uri == null ? null : uri.toASCIIString());
   }

   public void spr_u21C6__u2532_(com.spire.presentation.packages.sprwzp arg0, java.lang.Object arg1) throws java.io.IOException {
      java.net.URI recoveredValue0 = (java.net.URI)((java.lang.Object)(arg1));
      ((com.spire.presentation.packages.sprlbq)(this)).spr_uFE34__u2531_((com.spire.presentation.packages.sprwzp)(arg0), (java.net.URI)(recoveredValue0));
      return;
   }

}
