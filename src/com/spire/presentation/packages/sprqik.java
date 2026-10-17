package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;

@sprtea
public class sprqik {
   private final ByteBuffer spr_u2031_;

   public void spr_u2550__u2440_/* $VF was: spr═⑀ */(int i) {
      if (i > this.spr_u2120__u233E_/* $VF was: spr℠⌾ */()) {
         throw new IllegalArgumentException(sprbcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("j<c090a6|0}&97l3\u007f0kuk0t4p;p;~"));
      }

      while (--i >= 0) {
         this.spr_u2031_.get();
      }
   }

   public byte[] spr_u2449__u2444_/* $VF was: spr⑉⑄ */(int i, int j) {
      if (j - i < 0 || i < 0) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fz\u0013u\t}\u00014\u0017u\u000bs\u00004"))
               .append(i)
               .append(":")
               .append(j)
               .toString()
         );
      }

      if (j > this.spr_u2031_.limit()) {
         throw new IllegalArgumentException(sprbcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("'x;~090a6|0}&97l3\u007f0kuk0t4p;p;~"));
      }

      int k = this.spr_u2031_.position();
      ((Buffer)this.spr_u2031_).position(i);
      byte[] abyte1 = new byte[j - i];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2031_.get(abyte);
      ((Buffer)this.spr_u2031_).position(k);
      return abyte;
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.limit() - 20;
   }

   @sprtea
   public static sprqik spr_u2339__u2444_/* $VF was: spr⌹⑄ */(Object object) throws IOException {
      if (object == null) {
         return null;
      }

      if (object instanceof sprqik) {
         return (sprqik)object;
      }

      if (object instanceof ByteBuffer) {
         return new sprqik((ByteBuffer)object);
      }

      if (object instanceof byte[]) {
         return spr_u2339__u2444_/* $VF was: spr⌹⑄ */(ByteBuffer.wrap((byte[])object));
      }

      if (object instanceof ByteArrayOutputStream) {
         return spr_u2339__u2444_/* $VF was: spr⌹⑄ */(((ByteArrayOutputStream)object).toByteArray());
      }

      if (!(object instanceof InputStream)) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("&{\u0010x\u00014\u000b{\u00114\u0006{\u000bb\u0000f\u00114"))
               .append(object.getClass().getCanonicalName())
               .append(sprbcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("um:9\u001e|,[:a\u0017`!|\u0017l3\u007f0k"))
               .toString()
         );
      }

      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      byte[] abyte1 = new byte[4096];
      boolean flag = true;
      byte[] abyte = abyte1;
      Object object1 = object;

      int i;
      while ((i = ((InputStream)object1).read(abyte)) >= 0) {
         object1 = object;
         bytearrayoutputstream.write(abyte, 0, i);
      }

      bytearrayoutputstream.flush();
      bytearrayoutputstream.close();
      return spr_u2339__u2444_/* $VF was: spr⌹⑄ */(bytearrayoutputstream);
   }

   public byte[] spr_u257D__u2440_/* $VF was: spr╽⑀ */(int i) {
      if (i < 0) {
         throw new IllegalArgumentException(sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016}\u001fqEx\u0000g\u00164\u0011|\u0004zE$"));
      }

      if (i > this.spr_u2120__u233E_/* $VF was: spr℠⌾ */()) {
         throw new IllegalArgumentException(sprbcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("j<c090a6|0}&97l3\u007f0kuk0t4p;p;~"));
      }

      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2031_.get(abyte);
      return abyte;
   }

   public void spr_u252C__u2440_/* $VF was: spr┬⑀ */(int i) {
      ((Buffer)this.spr_u2031_).position(i);
   }

   public boolean spr_u215E__u2440_/* $VF was: spr⅞⑀ */() {
      return this.spr_u2031_.hasRemaining();
   }

   public int spr_u2103__u2440_/* $VF was: spr℃⑀ */() {
      return this.spr_u2031_.get() & 0xFF;
   }

   public int spr_u2021__u2440_/* $VF was: spr‡⑀ */() {
      return this.spr_u2031_.position();
   }

   public int spr_u2120__u233E_/* $VF was: spr℠⌾ */() {
      return this.spr_u2031_.remaining();
   }

   public ByteBuffer spr_u2157__uFE3B_/* $VF was: spr⅗︻ */() {
      return this.spr_u2031_;
   }

   public int spr_u251F__u2440_/* $VF was: spr┟⑀ */() {
      return this.spr_u2103__u2440_/* $VF was: spr℃⑀ */() << 8 | this.spr_u2103__u2440_/* $VF was: spr℃⑀ */();
   }

   public long spr_u2339__u2440_/* $VF was: spr⌹⑀ */() {
      return this.spr_u2103__u2440_/* $VF was: spr℃⑀ */() << 24
         | this.spr_u2103__u2440_/* $VF was: spr℃⑀ */() << 16
         | this.spr_u2103__u2440_/* $VF was: spr℃⑀ */() << 8
         | this.spr_u2103__u2440_/* $VF was: spr℃⑀ */();
   }

   public sprqik(ByteBuffer bytebuffer) {
      this.spr_u2031_ = bytebuffer;
   }
}
