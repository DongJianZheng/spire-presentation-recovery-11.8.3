package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.security.PrivilegedAction;

public class sprsxi implements PrivilegedAction<InputStream> {
   public final java.net.URL spr_u201D_;
   public final spryaj spr_u2031_;

   public sprsxi(spryaj spryaj, URL url) {
      this.spr_u2031_ = spryaj;
      this.spr_u201D_ = url;
   }

   public InputStream spr_u2515__u201C_/* $VF was: spr┕“ */() {
      try {
         return this.spr_u201D_.openStream();
      } catch (IOException ioexception) {
         throw new IllegalStateException(sprugg.spr_u2156__u201C_/* $VF was: spr⅖“ */("prd~iy%hj<jl`r%ndrash<vspnfy"));
      }
   }
   @Override
   public InputStream run() {
      return this.spr_u2515__u201C_();
   }
}
