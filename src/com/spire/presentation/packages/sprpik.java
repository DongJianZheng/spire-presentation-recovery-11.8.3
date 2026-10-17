package com.spire.presentation.packages;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprpik extends sprklk {
   public int spr_u00A7_;
   public static final int spr_u2046_ = 101;
   public int spr_u2122_;
   public int spr_u2021_;
   public int spr_u2022_;
   public int spr_u00AE_;
   public static final int spr_u00A9_ = 3;
   public static final int spr_u2019_ = 4;
   public static final int spr_u00B6_ = 1;
   public static final int spr_u201C_ = 2;
   public int spr_u2018_;
   private static final int spr_u2020_ = 6;
   public int spr_u2026_ = -1;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 0;
   public byte[] spr_u2031_;

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u00A7_;
   }

   public byte[] spr_u252A_/* $VF was: spr┪ */() {
      return this.spr_u2031_;
   }

   public int spr_u2122__u2440_/* $VF was: spr™⑀ */() {
      return this.spr_u2021_;
   }

   public int spr_u21C7__u2444_/* $VF was: spr⇇⑄ */() {
      return this.spr_u2022_;
   }

   public static sprpik spr_u2514__u2440_/* $VF was: spr└⑀ */(sprxdm sprxdm) {
      return new sprpik(sprxdm);
   }

   public static sprpik spr_u203B__u2444_/* $VF was: spr※⑄ */(int i, byte[] abyte, int j) {
      return new sprpik(i, abyte, j);
   }

   public static sprpik spr_u246B__u2444_/* $VF was: spr⑫⑄ */(sprmjm sprmjm) {
      return new sprpik(sprmjm);
   }

   public static sprpik spr_u253A__u2440_/* $VF was: spr┺⑀ */(int i, byte[] abyte) {
      return new sprpik(i, abyte);
   }

   public int spr_u2541__u2013_/* $VF was: spr╁– */() {
      return this.spr_u2018_;
   }

   public static sprpik spr_u2511__u2440_/* $VF was: spr┑⑀ */(int i) {
      return new sprpik(i);
   }

   public sprpik(int i, byte[] abyte, int j) {
      this.spr_u2022_ = -1;
      this.spr_u2021_ = -1;
      this.spr_u00A7_ = 3;
      this.spr_u2018_ = i;
      this.spr_u2031_ = abyte;
      if (j >= 256 && j <= 65536) {
         throw new IllegalArgumentException(sprmuda.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u001fQ\u0010K\u0018CQN\u0005d\u001eR\u001fS"));
      }

      this.spr_u2026_ = j;
   }

   @Override
   public void spr_u2504__u2013_/* $VF was: spr┄– */(sprjah sprjah) throws IOException {
      switch (this.spr_u00A7_) {
         case 0:

            sprjah.write(this.spr_u00A7_);
            sprjah.write(this.spr_u2018_);
            return;
         case 1:
            sprjah.write(this.spr_u00A7_);
            sprjah.write(this.spr_u2018_);
            sprjah.write(this.spr_u2031_);
            return;
         case 3:
            sprjah.write(this.spr_u00A7_);
            sprjah.write(this.spr_u2018_);
            sprjah.write(this.spr_u2031_);
            this.spr_u2507__u2440_/* $VF was: spr┇⑀ */(sprjah, this.spr_u2026_, sprnfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ammkimavf9kv}w|"));
            return;
         case 4:
            sprjah.write(this.spr_u00A7_);
            sprjah.write(this.spr_u2031_);
            this.spr_u2507__u2440_/* $VF was: spr┇⑀ */(sprjah, this.spr_u2022_, sprmuda.spr_u2156__u201C_/* $VF was: spr⅖“ */("!F\u0002T\u0014T"));
            this.spr_u2507__u2440_/* $VF was: spr┇⑀ */(sprjah, this.spr_u00AE_, sprnfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Xxzxdumuaje"));
            this.spr_u2507__u2440_/* $VF was: spr┇⑀ */(
               sprjah, this.spr_u2122_, sprmuda.spr_u2156__u201C_/* $VF was: spr⅖“ */("<B\u001cH\u0003^QT\u0018]\u0014\u0007\u0014_\u0001H\u001fB\u001fS")
            );
            return;
         case 101:
            sprjah.write(this.spr_u00A7_);
            sprjah.write(this.spr_u2018_);
            sprjah.write(71);
            sprjah.write(78);
            sprjah.write(85);
            sprjah.write(this.spr_u2021_);
            return;
         default:
            throw new IllegalStateException(new StringBuilder().insert(0, sprnfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("]wcwgnf9[+C9|`x|(")).append(this.spr_u00A7_).toString());
      }
   }

   public sprpik(int i) {
      this.spr_u2022_ = -1;
      this.spr_u2021_ = -1;
      this.spr_u00A7_ = 0;
      this.spr_u2018_ = i;
   }

   public sprpik(sprmjm sprmjm) {
      this.spr_u2022_ = -1;
      this.spr_u2021_ = -1;
      this.spr_u00A7_ = 4;
      this.spr_u2031_ = sprmjm.spr_u2501__u2031_/* $VF was: spr━‱ */();
      this.spr_u2022_ = sprmjm.spr_u21C7__u2444_/* $VF was: spr⇇⑄ */();
      this.spr_u00AE_ = sprmjm.spr_u222F__u2440_/* $VF was: spr∯⑀ */();
      this.spr_u2122_ = sprmjm.spr_u222E__u2476_/* $VF was: spr∮⑶ */();
   }

   public sprpik(int i, byte[] abyte) {
      this.spr_u2022_ = -1;
      this.spr_u2021_ = -1;
      this.spr_u00A7_ = 1;
      this.spr_u2018_ = i;
      this.spr_u2031_ = abyte;
   }

   public sprpik(InputStream inputstream) throws IOException {
      this.spr_u2022_ = -1;
      this.spr_u2021_ = -1;
      DataInputStream datainputstream;
      this.spr_u00A7_ = (datainputstream = new DataInputStream(inputstream)).read();
      switch (this.spr_u00A7_) {
         case 0:

            this.spr_u2018_ = datainputstream.read();
            return;
         case 1:
            this.spr_u2018_ = datainputstream.read();
            byte[] abyte = new byte[8];
            boolean flag = true;
            this.spr_u2031_ = abyte;
            datainputstream.readFully(this.spr_u2031_, 0, this.spr_u2031_.length);
            return;
         case 3:
            this.spr_u2018_ = datainputstream.read();
            byte[] abyte1 = new byte[8];
            boolean flag1 = true;
            this.spr_u2031_ = abyte1;
            datainputstream.readFully(this.spr_u2031_, 0, this.spr_u2031_.length);
            this.spr_u2026_ = datainputstream.read();
            return;
         case 4:
            byte[] abyte2 = new byte[16];
            boolean flag2 = true;
            this.spr_u2031_ = abyte2;
            datainputstream.readFully(this.spr_u2031_);
            this.spr_u2022_ = datainputstream.read();
            this.spr_u00AE_ = datainputstream.read();
            this.spr_u2122_ = datainputstream.read();
            return;
         case 101:
            this.spr_u2018_ = datainputstream.read();
            datainputstream.read();
            datainputstream.read();
            datainputstream.read();
            this.spr_u2021_ = datainputstream.read();
            return;
         default:
            throw new sprwhm(
               new StringBuilder()
                  .insert(0, sprmuda.spr_u2156__u201C_/* $VF was: spr⅖“ */("8I\u0007F\u001dN\u0015\u0007\"\u0015:\u0007\u0005^\u0001BK\u0007"))
                  .append(this.spr_u00A7_)
                  .toString()
            );
      }
   }

   public sprpik(sprxdm sprxdm) {
      this.spr_u2022_ = -1;
      this.spr_u2021_ = -1;
      this.spr_u00A7_ = 101;
      this.spr_u2021_ = sprxdm.spr_u2122__u2440_/* $VF was: spr™⑀ */();
   }

   public int spr_u2018__u2444_/* $VF was: spr‘⑄ */() {
      return this.spr_u2122_;
   }

   public long spr_u25A7__u2030_/* $VF was: spr▧‰ */() {
      return this.spr_u2026_ >= 256 ? this.spr_u2026_ : 16 + (this.spr_u2026_ & 15) << (this.spr_u2026_ >> 4) + 6;
   }

   public int spr_u222F__u2440_/* $VF was: spr∯⑀ */() {
      return this.spr_u00AE_;
   }

   private void spr_u2507__u2440_(sprjah arg0, int arg1, String arg2) throws IOException {
      if (arg1 >= 256) {
         throw new IllegalStateException((new StringBuilder()).insert(0, arg2).append(sprnfo.spr_u2156__u201C_("9fv|9mwkvlxjum")).toString());
      } else {
         arg0.write(arg1);
      }
   }
}
