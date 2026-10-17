package com.spire.presentation.packages;

import com.spire.presentation.IAudioData;
import java.io.InputStream;

public class sprfrca implements IAudioData {
   public sprrbca spr_u201D_;
   private spryfz spr_u2031_;

   @Override
   public InputStream getStream() throws Exception {
      return spreen.spr_u201C__u2502_/* $VF was: spr“│ */(this.spr_u2109__u00B6_/* $VF was: spr℉¶ */());
   }

   public byte[] spr_u2541__u2539_/* $VF was: spr╁┹ */() {
      return this.spr_u2031_.spr_u2026_;
   }

   @Override
   public void saveToFile(String s) throws Exception {
      if (this.spr_u2541__u2539_/* $VF was: spr╁┹ */() != null && this.spr_u2541__u2539_/* $VF was: spr╁┹ */().length > 0) {
         int i = 2;
         sprgfja sprgfja = new sprgfja(s, i, 2);

         try {
            sprgfja.spr_u215F__u00A9_/* $VF was: spr⅟© */(this.spr_u2541__u2539_/* $VF was: spr╁┹ */(), 0, this.spr_u2541__u2539_/* $VF was: spr╁┹ */().length);
         } finally {
            if (sprgfja != null) {
               sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }
      }
   }

   public spreen spr_u3020__u2536_/* $VF was: spr〠┶ */() throws Exception {
      return this.spr_u2109__u00B6_/* $VF was: spr℉¶ */();
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprfrca(spryfz spryfz, sprqkz sprqkz) throws Exception {
      spryfz spryfzx;
      label62: {
         this.spr_u2031_ = spryfz;
         if (this.spr_u2031_.spr_u2026_ == null) {
            spryfz spryfzxx = this.spr_u2031_;
            byte[] abyte = new byte[(int)this.spr_u2031_.spr_u2031_.spr_u2546__u2504_/* $VF was: spr╆┄ */()];
            boolean flag1 = true;
            spryfzxx.spr_u2026_ = abyte;
            spreen spreen = this.spr_u2031_.spr_u2031_.spr_u2527__u2505_/* $VF was: spr┧┅ */();
            boolean flag = false /* VF: Semaphore variable */;

            try {
               flag = true;
               int a = 0;

               int j;
               do {
                  j = spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(this.spr_u2031_.spr_u2026_, a, this.spr_u2031_.spr_u2026_.length - a);
                  a += j;
               } while (j > 0 && this.spr_u2031_.spr_u2026_.length - a > 0);

               spryfz.spr_u2031_ = null;
               flag = false;
            } finally {
               if (flag) {
                  if (spreen != null) {
                     spreen.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                  }
               }
            }

            if (spreen != null) {
               spryfzx = spryfz;
               spreen.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
               break label62;
            }
         }

         spryfzx = spryfz;
      }

      spryfzx.spr_u201D_ = this;
   }

   public void spr_u2503__u2158_/* $VF was: spr┃⅘ */(byte[] abyte) {
      this.spr_u2031_.spr_u2026_ = abyte;
   }

   @Override
   public String getPartName() {
      return this.spr_u2031_.spr_u2018_;
   }

   @Override
   public spreen spr_u2109__u00B6_/* $VF was: spr℉¶ */() throws Exception {
      return this.spr_u2541__u2539_/* $VF was: spr╁┹ */() != null ? new sprpdja(this.spr_u2541__u2539_/* $VF was: spr╁┹ */()) : null;
   }

   @Override
   public String getContentType() {
      return this.spr_u2031_.spr_u201C_;
   }

   public long spr_u2536__u2539_/* $VF was: spr┶┹ */() {
      return this.spr_u2031_.spr_u25CD__u2501_/* $VF was: spr◍━ */();
   }

   @Override
   public byte[] getData() {
      return (byte[])this.spr_u2031_.spr_u2026_.clone();
   }
}
