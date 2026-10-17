package com.spire.presentation.packages;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Date;

public class sprrug extends sprerg {
   private final OutputStream spr_u2018_;
   private final Date spr_u2020_;
   private final sprrbh spr_u2026_;
   private final String spr_u203C_;
   private final char spr_u201D_;
   private final File spr_u2031_;

   public sprrug(OutputStream outputstream, sprrbh sprrbh, char i, String s, Date date, File file1) throws FileNotFoundException {
      super(new BufferedOutputStream(new FileOutputStream(file1)), i == 98);
      this.spr_u2018_ = outputstream;
      this.spr_u2026_ = sprrbh;
      this.spr_u201D_ = (char)i;
      this.spr_u203C_ = s;
      this.spr_u2020_ = date;
      this.spr_u2031_ = file1;
   }

   @Override
   public void close() throws IOException {
      super.close();
      OutputStream outputstream = this.spr_u2026_.spr_u215F__u232C_/* $VF was: spr⅟⌬ */(this.spr_u2018_, this.spr_u201D_, this.spr_u203C_, this.spr_u2031_.length(), this.spr_u2020_);
      sprmxg.spr_u253B__u2326_/* $VF was: spr┻⌦ */(this.spr_u2031_, outputstream, 32678);
   }
}
