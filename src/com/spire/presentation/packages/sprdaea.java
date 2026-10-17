package com.spire.presentation.packages;

import java.nio.ByteBuffer;

public class sprdaea implements sprjba<spritda, Object> {
   public final sprarda spr_u2020_;
   public final spriwia spr_u2026_;
   public final sprljda spr_u203C_;
   public final sprasda spr_u201D_;
   public final int spr_u2031_;

   public sprdaea(sprasda sprasda, spriwia spriwia, int i, sprarda sprarda, sprljda sprljda) {
      this.spr_u201D_ = sprasda;
      this.spr_u2026_ = spriwia;
      this.spr_u2031_ = i;
      this.spr_u2020_ = sprarda;
      this.spr_u203C_ = sprljda;
   }

   @Override
   public void spr_u251D__u2019_/* $VF was: spr┝’ */(Throwable throwable, Object object) {
      this.spr_u2020_.spr_u257C__u2122_/* $VF was: spr╼™ */(throwable);
   }

   public void spr_u2547__u2122_/* $VF was: spr╇™ */(spritda spritda, Object object) {
      sprasda sprasda = (sprasda)this.spr_u2026_.spr_u2158__u224B__uFEFF__u2014_/* $VF was: spr⅘≋﻿— */();
      sprasda.spr_u258E__u215F_/* $VF was: spr▎⅟ */(sprasda, spritda);
      byte[] abyte1 = new byte[this.spr_u2031_];
      boolean flag = true;
      byte[] abyte = abyte1;
      ByteBuffer bytebuffer = ByteBuffer.wrap(abyte1, 0, this.spr_u2031_);
      spritda spritdax = sprasda.spr_u257E__u215F_/* $VF was: spr╾⅟ */(sprasda);
      Object object1 = null;
      spritdax.spr_u2243__u2122_/* $VF was: spr≃™ */(bytebuffer, null, new sprgaea(this, abyte));
   }

   public void spr_u00AC__u2019_(java.lang.Object arg0, java.lang.Object arg1) {
      com.spire.presentation.packages.spritda recoveredValue0 = (com.spire.presentation.packages.spritda)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprdaea)(this)).spr_u2547__u2122_((com.spire.presentation.packages.spritda)(recoveredValue0), (java.lang.Object)(arg1));
      return;
   }

}
