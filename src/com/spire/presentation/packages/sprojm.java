package com.spire.presentation.packages;

import java.io.IOException;

public class sprojm extends sprxam implements sprcu, spreq {
   private final byte spr_u2018_;
   private final byte spr_u2020_;
   public static final int spr_u2026_ = 1;
   private final byte[] spr_u203C_;
   private final byte spr_u201D_;
   private final byte spr_u2031_;

   public byte[] spr_u2533__u2476_/* $VF was: spr┳⑶ */() {
      return spr_u2522__u2476_/* $VF was: spr┢⑶ */(
         this.spr_u201D_/* $VF was: spr” */(), this.spr_u250F_/* $VF was: spr┏ */(), this.spr_u21AE__u00AC_/* $VF was: spr↮¬ */(), this.spr_u233E__u00AC_/* $VF was: spr⌾¬ */()
      );
   }

   public sprojm(sprmam sprmam) throws IOException {
      super(sprmam);
      this.spr_u2031_ = (byte)sprmam.read();
      if (this.spr_u2031_ != 1) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bJ\u0013V\u001b\u0018=}=|\\H\u001d[\u0017]\b\u0018\n]\u000eK\u0015W\u0012\u0002\\"))
               .append(this.spr_u2031_)
               .toString()
         );
      }

      this.spr_u2018_ = (byte)sprmam.read();
      this.spr_u2020_ = (byte)sprmam.read();
      this.spr_u201D_ = (byte)sprmam.read();
      byte[] abyte = new byte[sprsgm.spr_u2591__u2476_/* $VF was: spr░⑶ */(this.spr_u2020_)];
      boolean flag = true;
      this.spr_u203C_ = abyte;
      sprmam.spr_u21A0__u00A9_/* $VF was: spr↠© */(this.spr_u203C_);
   }

   public static byte[] spr_u2522__u2476_/* $VF was: spr┢⑶ */(int i, int j, int k, int l) {
      byte[] abyte1 = new byte[5];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = -44;
      abyte[1] = (byte)(i & 0xFF);
      abyte[2] = (byte)(j & 0xFF);
      abyte[3] = (byte)(k & 0xFF);
      abyte[4] = (byte)(l & 0xFF);
      return abyte;
   }

   public byte spr_u250F_/* $VF was: spr┏ */() {
      return this.spr_u2018_;
   }

   @Override
   public int spr_u2583_/* $VF was: spr▃ */() {
      return 20;
   }

   @Override
   public void spr_u2504__u2013_/* $VF was: spr┄– */(sprjah sprjah) throws IOException {
      sprjah.write(1);
      sprjah.write(this.spr_u250F_/* $VF was: spr┏ */());
      sprjah.write(this.spr_u21AE__u00AC_/* $VF was: spr↮¬ */());
      sprjah.write(this.spr_u233E__u00AC_/* $VF was: spr⌾¬ */());
      sprjah.write(this.spr_u203C_);
   }

   public int spr_u233E__u00AC_/* $VF was: spr⌾¬ */() {
      return this.spr_u201D_;
   }

   public byte spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_;
   }

   public sprojm(int i, int j, int k, byte[] abyte) {
      super(null);
      this.spr_u2031_ = 1;
      this.spr_u2018_ = (byte)i;
      this.spr_u2020_ = (byte)j;
      this.spr_u201D_ = (byte)k;
      this.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   public byte spr_u21AE__u00AC_/* $VF was: spr↮¬ */() {
      return this.spr_u2020_;
   }

   public byte[] spr_u252A_/* $VF was: spr┪ */() {
      return this.spr_u203C_;
   }

   /** @deprecated */
   public static int spr_u2579__u2501_/* $VF was: spr╹━ */(byte i) {
      return sprsgm.spr_u2591__u2476_/* $VF was: spr░⑶ */(i);
   }
}
