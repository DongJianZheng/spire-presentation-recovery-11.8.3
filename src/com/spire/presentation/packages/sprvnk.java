package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.net.URL;
import java.util.Map;

public class sprvnk {
   public final sprwt spr_u201C_;
   public final String spr_u2018_;
   public final URL spr_u2020_;
   public final sprkt spr_u2026_;
   public final byte[] spr_u203C_;
   public sprijk spr_u201D_ = new sprijk();
   public final sprlx spr_u2031_;

   public sprkt spr_u2582__u2446_/* $VF was: spr▂⑆ */() {
      return this.spr_u2026_;
   }

   public sprlx spr_u2522__u2444_/* $VF was: spr┢⑄ */() {
      return this.spr_u2031_;
   }

   public sprwt spr_u00AE__u2446_/* $VF was: spr®⑆ */() {
      return this.spr_u201C_;
   }

   public void spr_u258F__u2446_/* $VF was: spr▏⑆ */(OutputStream outputstream) throws IOException {
      if (this.spr_u203C_ != null) {
         outputstream.write(this.spr_u203C_);
      }
   }

   public URL spr_uFE3C__u2023_/* $VF was: spr︼‣ */() {
      return this.spr_u2020_;
   }

   public Map<String, String[]> spr_u2540__u201D_/* $VF was: spr╀” */() {
      return (Map<String, String[]>)this.spr_u201D_.clone();
   }

   public sprvnk(String s, URL url, byte[] abyte, sprwt sprwt, sprlx sprlx, sprijk sprijk, sprkt sprkt) {
      this.spr_u2018_ = s;
      this.spr_u2020_ = url;
      this.spr_u203C_ = abyte;
      this.spr_u201C_ = sprwt;
      this.spr_u2031_ = sprlx;
      this.spr_u201D_ = sprijk;
      this.spr_u2026_ = sprkt;
   }

   public String spr_u2551__u2446_/* $VF was: spr║⑆ */() {
      return this.spr_u2018_;
   }
}
