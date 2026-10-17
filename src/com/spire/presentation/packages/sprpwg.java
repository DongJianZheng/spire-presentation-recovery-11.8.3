package com.spire.presentation.packages;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Date;

public class sprpwg implements sprqm {
   public static final char spr_u2018_ = 't';
   public static final Date spr_u2020_ = sprpzg.spr_u201D_;
   private sprrbh spr_u2026_;
   public static final String spr_u203C_ = "_CONSOLE";
   public static final char spr_u201D_ = 'u';
   private boolean spr_u2031_ = false;

   public OutputStream spr_u2547__u232B_/* $VF was: spr╇⌫ */(OutputStream outputstream, char i, File file1) throws IOException {
      return this.spr_u2594__u232B_/* $VF was: spr▔⌫ */(outputstream, (char)i, file1.getName(), new Date(file1.lastModified()));
   }

   public OutputStream spr_u2589__u232C_/* $VF was: spr▉⌬ */(OutputStream outputstream, char i, String s, Date date, File file1) throws IOException {
      if (this.spr_u2026_ != null) {
         throw new IllegalStateException(sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("up|p`tfz`5sy`psqk5{{2zbp|5aasaw"));
      }

      this.spr_u2026_ = new sprrbh(this.spr_u2031_);
      return new sprrug(outputstream, this.spr_u2026_, (char)i, s, new Date(date.getTime()), file1);
   }

   public sprpwg(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public sprpwg() {
   }

   public OutputStream spr_u2594__u232B_/* $VF was: spr▔⌫ */(OutputStream outputstream, char i, String s, Date date) throws IOException {
      if (this.spr_u2026_ != null) {
         throw new IllegalStateException(sprksz.spr_u2156__u201C_/* $VF was: spr⅖“ */("y^p^lZjTl\u001b\u007fWl^\u007f_g\u001bwU>Tn^p\u001bmO\u007fO{"));
      }

      this.spr_u2026_ = new sprrbh(this.spr_u2031_);
      return new sprxyg(outputstream, this.spr_u2026_, (char)i, s, new Date(date.getTime()));
   }

   public OutputStream spr_u25D1__u232B_/* $VF was: spr◑⌫ */(OutputStream outputstream, char i, String s, Date date, byte[] abyte) throws IOException {
      if (this.spr_u2026_ != null) {
         throw new IllegalStateException(sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("up|p`tfz`5sy`psqk5{{2zbp|5aasaw"));
      }

      this.spr_u2026_ = new sprrbh(this.spr_u2031_);
      return new sprksg(outputstream, this.spr_u2026_, (char)i, s, new Date(date.getTime()), abyte);
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() throws IOException {
      if (this.spr_u2026_ != null) {
         this.spr_u2026_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         this.spr_u2026_ = null;
      }
   }
}
