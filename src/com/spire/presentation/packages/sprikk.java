package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprikk implements sprmq {
   private final byte[] spr_u201C_;
   private final sprzuk spr_u2018_;
   private final sprddm spr_u2020_;
   private final sprlem spr_u2026_;
   private final sprgf spr_u203C_;
   private final spryhk spr_u201D_;
   private final byte[] spr_u2031_;

   @Override
   public spryhk spr_u2514_/* $VF was: spr└ */() {
      return this.spr_u201D_;
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return new sprpwk(this.spr_u203C_);
   }

   @Override
   public byte[] spr_u2046_/* $VF was: spr⁆ */() {
      byte[] abyte1 = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      sprlok sprlok;
      (sprlok = new sprlok(new sprplk(), this.spr_u203C_)).spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, this.spr_u2018_);
      sprlok.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      sprlok.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2031_, 0, this.spr_u2031_.length);
      return sprlok.spr_u2511_/* $VF was: spr┑ */();
   }

   public sprikk(sprzuk sprzuk, spryhk spryhk) {
      this.spr_u2018_ = sprzuk;
      this.spr_u2026_ = ((sprxrk)sprzuk.spr_u25D1_/* $VF was: spr◑ */()).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
      this.spr_u201D_ = spryhk;
      sprikk sprikk;
      if (this.spr_u2026_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprhr.spr_u2026_)) {
         sprikk = this;
         this.spr_u2020_ = new sprddm(sprwr.spr_u233B_);
      } else if (this.spr_u2026_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(spris.spr_uFE3B_)) {
         sprikk = this;
         this.spr_u2020_ = new sprddm(sprwr.spr_u233B_);
      } else {
         if (!this.spr_u2026_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(spris.spr_u00AE_)) {
            throw new IllegalArgumentException(spronb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010M\u000eM\nT\u000b\u0003\u000eF\u001c\u0003\u0011Z\u0015F"));
         }

         sprikk = this;
         this.spr_u2020_ = new sprddm(sprwr.spr_u00B6_);
      }

      try {
         this.spr_u203C_ = sprifg.spr_u201D_.spr_u2013__u00AC_/* $VF was: spr–¬ */(this.spr_u2020_);
      } catch (sprhjg sprhjg) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprpoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("rs\u007f|~f1`tq~u\u007f{bw1vxutae2ekaw+2"))
               .append(this.spr_u2020_.spr_u250F_/* $VF was: spr┏ */())
               .toString()
         );
      }

      if (spryhk != null) {
         try {
            this.spr_u201C_ = spryhk.spr_u2018_/* $VF was: spr‘ */();
            byte[] abyte = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
            boolean flag = true;
            this.spr_u2031_ = abyte;
            this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u201C_, 0, this.spr_u201C_.length);
            this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(this.spr_u2031_, 0);
         } catch (IOException ioexception) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(
                     0,
                     spronb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0016J\u0002M\u0000QE@\u0000Q\u0011J\u0003J\u0006B\u0011FEF\u000b@\nG\fM\u0002\u0003\u0003B\fO\u0000G_\u0003"
                     )
                  )
                  .append(ioexception.getMessage())
                  .toString()
            );
         }
      } else {
         this.spr_u201C_ = null;
         byte[] abyte1 = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
         boolean flag1 = true;
         this.spr_u2031_ = abyte1;
         this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(this.spr_u2031_, 0);
      }
   }

   public sprikk(sprzuk sprzuk) {
      this(sprzuk, null);
   }

   @Override
   public sprlem spr_u257D__u2013_/* $VF was: spr╽– */() {
      return this.spr_u2026_;
   }

   @Override
   public sprddm spr_u2555__u2013_/* $VF was: spr╕– */() {
      return this.spr_u2020_;
   }

   @Override
   public byte[] spr_u2022__u2013_/* $VF was: spr•– */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   @Override
   public boolean spr_u2159__uFEFF__u2014_/* $VF was: spr⅙﻿— */() {
      return this.spr_u201C_ == null;
   }
}
