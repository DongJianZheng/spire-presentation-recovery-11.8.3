package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprrfn implements sprkn {
   private sprudn spr_u201D_;
   private sprden spr_u2031_;

   @Override
   public InputStream spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */() throws IOException {
      return this.spr_u201D_ = new sprudn(this.spr_u2031_, true);
   }

   @Override
   public sprxgf spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */() throws IOException {
      return spr_u2538__u2502_/* $VF was: spr┸│ */(this.spr_u2031_);
   }

   @Override
   public InputStream spr_u25A7_/* $VF was: spr▧ */() throws IOException {
      return this.spr_u201D_ = new sprudn(this.spr_u2031_, false);
   }

   @Override
   public int spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */() {
      return this.spr_u201D_.spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */();
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      try {
         return this.spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */();
      } catch (IOException ioexception) {
         throw new sprhbn(
            new StringBuilder()
               .insert(0, sprfhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001Q\rf+{8j!q&>+q&h-l<w&yhm<l-\u007f%><qh|1j->)l:\u007f1$h"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public static sprwwm spr_u2538__u2502_/* $VF was: spr┸│ */(sprden sprden) throws IOException {
      sprudn sprudn = new sprudn(sprden, false);
      byte[] abyte = sprkqe.spr_u203C__u201D_/* $VF was: spr‼” */(sprudn);
      int i = sprudn.spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */();
      return new sprwwm(abyte, i);
   }

   public sprrfn(sprden sprden) {
      this.spr_u2031_ = sprden;
   }
}
