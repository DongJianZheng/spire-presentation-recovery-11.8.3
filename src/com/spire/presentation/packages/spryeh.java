package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class spryeh extends OutputStream {
   public final sprylh spr_u2031_;

   private final ByteArrayOutputStream spr_u2020_;
   private final OutputStream spr_u2026_;
   private final OutputStream spr_u203C_;
   private final OutputStream spr_u201D_;

   @Override
   public void write(byte[] abyte) throws IOException {
      this.spr_u2026_.write(abyte);
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u2026_.write(abyte, i, j);
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u2026_.write(i);
   }

   public spryeh(sprylh sprylh, OutputStream outputstream, OutputStream outputstream1, ByteArrayOutputStream bytearrayoutputstream, OutputStream outputstream2) {
      this.spr_u2031_ = sprylh;
      this.spr_u2026_ = outputstream;
      this.spr_u203C_ = outputstream1;
      this.spr_u2020_ = bytearrayoutputstream;
      this.spr_u201D_ = outputstream2;
   }

   @Override
   public void close() throws IOException {
      if (sprylh.spr_u00AE__u233B_/* $VF was: spr®⌻ */(this.spr_u2031_) != null) {
         this.spr_u2026_.close();
         this.spr_u203C_.write(sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(sprjxq.spr_u2156__u201C_/* $VF was: spr⅖“ */("tLTk")));
         this.spr_u203C_.write(sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(sprylh.spr_u00AE__u233B_/* $VF was: spr®⌻ */(this.spr_u2031_)));
         this.spr_u203C_.write(sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */("\r\n"));
         this.spr_u203C_
            .write(
               sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(
                  spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "y\u0007T\u001c_\u0006NEn\u0011J\r\u0000H[\u0018J\u0004S\u000b[\u001cS\u0007TGJ\u0003Y\u001b\rEI\u0001]\u0006[\u001cO\u001a_S\u001a\u0006[\u0005_U\u0018\u001bW\u0001W\r\u0014\u0018\r\u001b\u0018e0"
                  )
               )
            );
         this.spr_u203C_
            .write(
               sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(
                  sprjxq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u0016(\r#\u00172T\u0012\u000b'\u00175\u001f#\u000bk<(\u001a)\u001d/\u0017!Cf\u001b'\n#OrtL")
               )
            );
         this.spr_u203C_
            .write(
               sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(
                  spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "y\u0007T\u001c_\u0006NE~\u0001I\u0018U\u001bS\u001cS\u0007TR\u001a\tN\u001c[\u000bR\u0005_\u0006NS\u001a\u000eS\u0004_\u0006[\u0005_U\u0018\u001bW\u0001W\r\u0014\u0018\r\u001b\u0018e0"
                  )
               )
            );
         this.spr_u203C_.write(sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */("\r\n"));
         if (this.spr_u201D_ != null) {
            this.spr_u201D_.close();
         }

         this.spr_u203C_.write(this.spr_u2020_.toByteArray());
         this.spr_u203C_.write(sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(sprjxq.spr_u2156__u201C_/* $VF was: spr⅖“ */("tLTk")));
         this.spr_u203C_.write(sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(sprylh.spr_u00AE__u233B_/* $VF was: spr®⌻ */(this.spr_u2031_)));
         this.spr_u203C_.write(sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\u0017e0")));
      }

      if (this.spr_u203C_ != null) {
         this.spr_u203C_.close();
      }
   }
}
