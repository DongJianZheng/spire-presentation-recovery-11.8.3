package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class sprfdm extends sprzcm {
   private int spr_u2018_;
   private long spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public void spr_u2504__u2013_/* $VF was: spr┄– */(sprjah sprjah) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      sprjah sprjahx = new sprjah(bytearrayoutputstream);
      sprjahx.write(this.spr_u2026_);
      sprjahx.write(this.spr_u203C_);
      sprjahx.write(this.spr_u2018_);
      sprjahx.write(this.spr_u201D_);
      sprjahx.write((byte)(this.spr_u2020_ >> 56));
      sprjahx.write((byte)(this.spr_u2020_ >> 48));
      sprjahx.write((byte)(this.spr_u2020_ >> 40));
      sprjahx.write((byte)(this.spr_u2020_ >> 32));
      sprjahx.write((byte)(this.spr_u2020_ >> 24));
      sprjahx.write((byte)(this.spr_u2020_ >> 16));
      sprjahx.write((byte)(this.spr_u2020_ >> 8));
      sprjahx.write((byte)this.spr_u2020_);
      sprjahx.write(this.spr_u2031_);
      sprjahx.close();
      sprjah.spr_u2515__u232C_/* $VF was: spr┕⌬ */(4, bytearrayoutputstream.toByteArray());
   }

   public int spr_u2446__u2013_/* $VF was: spr⑆– */() {
      return this.spr_u201D_;
   }

   public int spr_u2541__u2013_/* $VF was: spr╁– */() {
      return this.spr_u2018_;
   }

   public sprfdm(int i, int j, int k, long l, boolean i1) {
      this.spr_u2026_ = 3;
      this.spr_u203C_ = i;
      this.spr_u2018_ = j;
      this.spr_u201D_ = k;
      this.spr_u2020_ = l;
      this.spr_u2031_ = i1 ? 0 : 1;
   }

   public sprfdm(sprmam sprmam) throws IOException {
      this.spr_u2026_ = sprmam.read();
      this.spr_u203C_ = sprmam.read();
      this.spr_u2018_ = sprmam.read();
      this.spr_u201D_ = sprmam.read();
      this.spr_u2020_ = this.spr_u2020_ | (long)sprmam.read() << 56;
      this.spr_u2020_ = this.spr_u2020_ | (long)sprmam.read() << 48;
      this.spr_u2020_ = this.spr_u2020_ | (long)sprmam.read() << 40;
      this.spr_u2020_ = this.spr_u2020_ | (long)sprmam.read() << 32;
      this.spr_u2020_ = this.spr_u2020_ | (long)sprmam.read() << 24;
      this.spr_u2020_ = this.spr_u2020_ | (long)sprmam.read() << 16;
      this.spr_u2020_ = this.spr_u2020_ | (long)sprmam.read() << 8;
      this.spr_u2020_ = this.spr_u2020_ | sprmam.read();
      this.spr_u2031_ = sprmam.read();
   }

   public int spr_u2447__u2013_/* $VF was: spr⑇– */() {
      return this.spr_u203C_;
   }

   public long spr_u2595__u2013_/* $VF was: spr▕– */() {
      return this.spr_u2020_;
   }

   public boolean spr_u00AC__u232C_/* $VF was: spr¬⌬ */() {
      return this.spr_u2031_ == 1;
   }
}
