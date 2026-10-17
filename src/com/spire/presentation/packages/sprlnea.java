package com.spire.presentation.packages;


import java.util.Arrays;import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.CRC32;

public class sprlnea extends InputStream {
   public List<sprngea> spr_u2019_;
   private final InputStream spr_u00B6_;
   private boolean spr_u201C_;
   private byte[] spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private final CRC32 spr_u203C_;
   private long spr_u201D_;
   private boolean spr_u2031_ = true;

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      if (this.spr_u201C_) {
         return -1;
      }

      if (this.spr_u2020_ == 0) {
         throw new sprmnea(sprqufa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00187\u0005,L,\u00040\u00193\b\u007f\u00020\u0018\u007f\u0004>\u001c/\t1"));
      }

      int k;
      if ((k = this.spr_u00B6_.read(abyte, i, j >= this.spr_u2020_ ? this.spr_u2020_ : j)) > 0) {
         if (this.spr_u2031_) {
            this.spr_u203C_.update(abyte, i, k);
         }

         this.spr_u201D_ += k;
         this.spr_u2020_ -= k;
      }

      if (this.spr_u2020_ == 0) {
         this.spr_u00AE__u2013__uFEFF__u2014_/* $VF was: spr®–﻿— */();
      }

      return k;
   }

   @Override
   public void close() throws IOException {
      super.close();
   }

   public sprlnea(InputStream inputstream, int i, long j) {
      byte[] abyte = new byte[4];
      boolean flag = true;
      this.spr_u2018_ = abyte;
      this.spr_u2020_ = 0;
      this.spr_u201C_ = false;
      this.spr_u2019_ = new ArrayList<>();
      this.spr_u201D_ = j;
      this.spr_u00B6_ = inputstream;
      this.spr_u2026_ = i;
      this.spr_u2020_ = i;
      System.arraycopy(sprafea.spr_u201C_, 0, this.spr_u2018_, 0, 4);
      this.spr_u203C_ = new CRC32();
      this.spr_u203C_.update(this.spr_u2018_, 0, 4);
      this.spr_u2019_.add(new sprngea(this.spr_u2026_, j - 8L, null));
      if (this.spr_u2026_ == 0) {
         this.spr_u00AE__u2013__uFEFF__u2014_/* $VF was: spr®–﻿— */();
      }
   }

   public boolean spr_u3027__u2013__uFEFF__u2014_/* $VF was: spr〧–﻿— */() {
      return this.spr_u201C_;
   }

   public int spr_u2553__u2013__uFEFF__u2014_/* $VF was: spr╓–﻿— */() {
      return this.spr_u2026_;
   }

   @Override
   public int read(byte[] abyte) throws IOException {
      return this.read(abyte, 0, abyte.length);
   }

   public byte[] spr_u2590__u2013__uFEFF__u2014_/* $VF was: spr▐–﻿— */() {
      return this.spr_u2018_;
   }

   public void spr_u215C__u2013__uFEFF__u2014_/* $VF was: spr⅜–﻿— */() {
      this.spr_u2031_ = false;
   }

   public void spr_u2122__u2013__uFEFF__u2014_/* $VF was: spr™–﻿— */() {
      if (!this.spr_u201C_) {
         byte[] abyte1 = new byte[this.spr_u2020_];
         boolean flag = true;
         byte[] abyte = abyte1;
         spriiea.spr_u322B__u20E1__u2013__uFEFF__u2014_/* $VF was: spr㈫⃡–﻿— */(this.spr_u00B6_, abyte, 0, this.spr_u2020_);
         if (this.spr_u2031_) {
            this.spr_u203C_.update(abyte, 0, this.spr_u2020_);
         }

         this.spr_u00AE__u2013__uFEFF__u2014_/* $VF was: spr®–﻿— */();
      }
   }

   @Override
   public int read() throws IOException {
      byte[] abyte1 = new byte[1];
      boolean flag = true;
      byte[] abyte = abyte1;
      return this.read(abyte, 0, 1) < 0 ? -1 : abyte[0];
   }

   public long spr_u257B__u00A7_/* $VF was: spr╻§ */() {
      return this.spr_u201D_;
   }

   private void spr_u00AE__u2013__uFEFF__u2014_() {
      do {
         int var1 = spriiea.spr_u322C__u20DD__u2013__uFEFF__u2014_(this.spr_u00B6_);
         this.spr_u201D_ += 4L;
         if (this.spr_u2031_) {
            int var2 = (int)this.spr_u203C_.getValue();
            if (this.spr_u2026_ > 0 && var1 != var2) {
               throw new sprqdea((new StringBuilder()).insert(0, spryhs.spr_u2156__u201C_("j]}@}\u000f}JnKfAh\u000ffKn[4\u000f`Ii\\j[5\u000f")).append(this.spr_u201D_).toString());
            }

            this.spr_u203C_.reset();
         }

         this.spr_u2026_ = spriiea.spr_u322C__u20DD__u2013__uFEFF__u2014_(this.spr_u00B6_);
         this.spr_u2020_ = this.spr_u2026_;
         spriiea.spr_u322B__u20E1__u2013__uFEFF__u2014_(this.spr_u00B6_, this.spr_u2018_, 0, 4);
         this.spr_u201D_ += 8L;
         this.spr_u201C_ = !Arrays.equals(this.spr_u2018_, sprafea.spr_u201C_);
         if (!this.spr_u201C_) {
            this.spr_u2019_.add(new sprngea(this.spr_u2026_, this.spr_u201D_ - 8L, (sprwgea)null));
            if (this.spr_u2031_) {
               this.spr_u203C_.update(this.spr_u2018_, 0, 4);
            }
         }
      } while(this.spr_u2026_ == 0 && !this.spr_u201C_);

   }
}
