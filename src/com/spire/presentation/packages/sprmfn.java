package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

public class sprmfn extends sprazm {
   private int spr_u203C_;
   private final int spr_u201D_;
   private static final byte[] spr_u2031_;

   public void spr_u2547__u2502_/* $VF was: spr╇│ */(byte[] abyte) throws IOException {
      if (this.spr_u203C_ != abyte.length) {
         throw new IllegalArgumentException(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("qTuGvS3MvOtU{\u0001}Ng\u0001aHtIg\u0001uNa\u0001w@g@"));
      }

      if (this.spr_u203C_ != 0) {
         int i = this.spr_u2589__u222B_/* $VF was: spr▉∫ */();
         if (this.spr_u203C_ >= i) {
            throw new IOException(
               new StringBuilder()
                  .insert(
                     0,
                     sproxfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0004l\u0015q\u0012s\u0013f\u0003#\u0014w\u0015f\u0006nG.Gl\u0012wGl\u0001#\u0005l\u0012m\u0003pGo\u0002m\u0000w\u000f#\u0001l\u0012m\u00039G"
                     )
                  )
                  .append(this.spr_u203C_)
                  .append(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u001f.\u0001"))
                  .append(i)
                  .toString()
            );
         }

         if ((this.spr_u203C_ = this.spr_u203C_ - sprkqe.spr_u2542__u201D_/* $VF was: spr╂” */(super.spr_u201D_, abyte, 0, abyte.length)) != 0) {
            throw new EOFException(
               new StringBuilder()
                  .insert(0, sproxfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("#F!#\u000bf\td\u0013kG"))
                  .append(this.spr_u201D_)
                  .append(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001|CyDpU3UaT}BrUvE3Cj\u0001"))
                  .append(this.spr_u203C_)
                  .toString()
            );
         }

         this.spr_u2582__u21C6_/* $VF was: spr▂⇆ */(true);
      }
   }

   public int spr_u257A__u21C6_/* $VF was: spr╺⇆ */() {
      return this.spr_u203C_;
   }

   @Override
   public int read() throws IOException {
      if (this.spr_u203C_ == 0) {
         return -1;
      }

      int i;
      if ((i = super.spr_u201D_.read()) < 0) {
         throw new EOFException(
            new StringBuilder()
               .insert(0, sproxfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("#F!#\u000bf\td\u0013kG"))
               .append(this.spr_u201D_)
               .append(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001|CyDpU3UaT}BrUvE3Cj\u0001"))
               .append(this.spr_u203C_)
               .toString()
         );
      }

      if (--this.spr_u203C_ == 0) {
         this.spr_u2582__u21C6_/* $VF was: spr▂⇆ */(true);
      }

      return i;
   }

   public sprmfn(InputStream inputstream, int i, int j) {
      super(inputstream, j);
      if (i <= 0) {
         if (i < 0) {
            throw new IllegalArgumentException(
               sproxfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\u0002d\u0006w\u000eu\u0002#\u000bf\td\u0013k\u0014#\tl\u0013#\u0006o\u000bl\u0010f\u0003")
            );
         }

         this.spr_u2582__u21C6_/* $VF was: spr▂⇆ */(true);
      }

      this.spr_u203C_ = this.spr_u201D_ = i;
   }

   public byte[] spr_u21C7_/* $VF was: spr⇇ */() throws IOException {
      if (this.spr_u203C_ == 0) {
         return spr_u2031_;
      }

      int i = this.spr_u2589__u222B_/* $VF was: spr▉∫ */();
      if (this.spr_u203C_ >= i) {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("B|SaTcUvE3RgSv@~\u0001>\u0001|Tg\u0001|G3C|T}E`\u0001\u007fD}FgI3G|T}E)\u0001"))
               .append(this.spr_u203C_)
               .append(sproxfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("#Y>G"))
               .append(i)
               .toString()
         );
      }

      byte[] abyte1 = new byte[this.spr_u203C_];
      boolean flag = true;
      byte[] abyte = abyte1;
      if ((this.spr_u203C_ = this.spr_u203C_ - sprkqe.spr_u2542__u201D_/* $VF was: spr╂” */(super.spr_u201D_, abyte, 0, abyte.length)) != 0) {
         throw new EOFException(
            new StringBuilder()
               .insert(0, sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("eVg3MvOtU{\u0001"))
               .append(this.spr_u201D_)
               .append(sproxfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Gl\u0005i\u0002`\u0013#\u0013q\u0012m\u0004b\u0013f\u0003#\u0005zG"))
               .append(this.spr_u203C_)
               .toString()
         );
      }

      this.spr_u2582__u21C6_/* $VF was: spr▂⇆ */(true);
      return abyte;
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      if (this.spr_u203C_ == 0) {
         return -1;
      }

      int k = Math.min(j, this.spr_u203C_);
      int l;
      if ((l = super.spr_u201D_.read(abyte, i, k)) < 0) {
         throw new EOFException(
            new StringBuilder()
               .insert(0, sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("eVg3MvOtU{\u0001"))
               .append(this.spr_u201D_)
               .append(sproxfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Gl\u0005i\u0002`\u0013#\u0013q\u0012m\u0004b\u0013f\u0003#\u0005zG"))
               .append(this.spr_u203C_)
               .toString()
         );
      }

      if ((this.spr_u203C_ -= l) == 0) {
         this.spr_u2582__u21C6_/* $VF was: spr▂⇆ */(true);
      }

      return l;
   }

   static {
      byte[] abyte = new byte[0];
      boolean flag = true;
      spr_u2031_ = abyte;
   }
}
