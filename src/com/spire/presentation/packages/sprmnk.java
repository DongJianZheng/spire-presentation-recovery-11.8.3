package com.spire.presentation.packages;

import java.net.URL;

public class sprmnk {
   public sprwt spr_u201C_;
   private final String spr_u2018_;
   public sprlx spr_u2020_;
   private sprijk spr_u2026_;
   private byte[] spr_u203C_;
   public sprkt spr_u201D_;
   private URL spr_u2031_;

   public sprmnk spr_u250F__u2446_/* $VF was: spr┏⑆ */(String s, String s1) {
      this.spr_u2026_.spr_u2533__u2444_/* $VF was: spr┳⑄ */(s, s1);
      return this;
   }

   public sprmnk spr_u2327__u2446_/* $VF was: spr⌧⑆ */(String s, String s1) {
      this.spr_u2026_.spr_u2530__u2444_/* $VF was: spr┰⑄ */(s, s1);
      return this;
   }

   public sprmnk spr_u251E__u2444_/* $VF was: spr┞⑄ */(sprkt sprkt) {
      this.spr_u201D_ = sprkt;
      return this;
   }

   public sprmnk spr_u2513__u2444_/* $VF was: spr┓⑄ */(byte[] abyte) {
      this.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      return this;
   }

   public sprmnk spr_u2527__u2446_/* $VF was: spr┧⑆ */(sprlx sprlx) {
      this.spr_u2020_ = sprlx;
      return this;
   }

   public sprvnk spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new sprvnk(this.spr_u2018_, this.spr_u2031_, this.spr_u203C_, this.spr_u201C_, this.spr_u2020_, this.spr_u2026_, this.spr_u201D_);
   }

   public sprmnk(String s, URL url) {
      this.spr_u2018_ = s;
      this.spr_u2031_ = url;
      this.spr_u2026_ = new sprijk();
   }

   public sprmnk spr_u2545__u2444_/* $VF was: spr╅⑄ */(URL url) {
      this.spr_u2031_ = url;
      return this;
   }

   public sprmnk spr_u253D__u2444_/* $VF was: spr┽⑄ */(sprwt sprwt) {
      this.spr_u201C_ = sprwt;
      return this;
   }

   public sprmnk(sprvnk sprvnk) {
      this.spr_u2018_ = sprvnk.spr_u2018_;
      this.spr_u2031_ = sprvnk.spr_u2020_;
      this.spr_u2020_ = sprvnk.spr_u2031_;
      this.spr_u203C_ = sprvnk.spr_u203C_;
      this.spr_u201C_ = sprvnk.spr_u201C_;
      this.spr_u2026_ = (sprijk)sprvnk.spr_u201D_.clone();
      this.spr_u201D_ = sprvnk.spr_u2582__u2446_/* $VF was: spr▂⑆ */();
   }
}
