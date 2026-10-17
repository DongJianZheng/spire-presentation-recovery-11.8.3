package com.spire.presentation.packages;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.crypto.Cipher;

public class sprwwi extends sproaj {
   @Override
   public void engineStore(OutputStream outputstream, char[] achar) throws IOException {
      DataOutputStream dataoutputstream = new DataOutputStream(outputstream);
      byte[] abyte2 = new byte[20];
      boolean flag = true;
      byte[] abyte = abyte2;
      int i = 1024 + (this.spr_u2046_.nextInt() & 1023);
      this.spr_u2046_.nextBytes(abyte);
      dataoutputstream.writeInt(this.spr_u203C_);
      dataoutputstream.writeInt(abyte.length);
      dataoutputstream.write(abyte);
      dataoutputstream.writeInt(i);
      Cipher cipher = this.spr_u2528__u2022_/* $VF was: spr┨• */("PBEWithSHAAndTwofish-CBC", 1, achar, abyte, i);
      sprgek sprgek = new sprgek(dataoutputstream, cipher);
      sprpwk sprpwk = new sprpwk(new sprwil());
      this.spr_u215A__u2031_/* $VF was: spr⅚‱ */(new sprmve(sprgek, sprpwk));
      byte[] abyte1 = sprpwk.spr_u2525_/* $VF was: spr┥ */();
      sprgek.write(abyte1);
      sprgek.close();
   }

   @Override
   public void engineLoad(InputStream inputstream, char[] achar) throws IOException {
      this.spr_u203B_.clear();
      if (inputstream != null) {
         DataInputStream datainputstream;
         int i;
         if ((i = (datainputstream = new DataInputStream(inputstream)).readInt()) != 2 && i != 0 && i != 1) {
            throw new IOException(sprvuca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017}/a'/6j2|)`.//i`d%v`|4`2jn"));
         }

         byte[] abyte3 = new byte[datainputstream.readInt()];
         boolean flag = true;
         byte[] abyte = abyte3;
         if (abyte3.length != 20) {
            throw new IOException(sprbho.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bZ:\u001f0K,M&\u001f P1M6O7Z'\u0011"));
         }

         datainputstream.readFully(abyte);
         int j;
         if ((j = datainputstream.readInt()) >= 0 && j <= 65536) {
            String s;
            sprwwi sprwwi;
            if (i == 0) {
               s = sprbho.spr_u2156__u201C_/* $VF was: spr⅖“ */("p/[\u0013}\u0006h*K+l\u000b~\u0002Q'k4P%V0Wn|\u0001|");
               sprwwi = this;
            } else {
               s = "PBEWithSHAAndTwofish-CBC";
               sprwwi = this;
            }

            Cipher cipher = sprwwi.spr_u2528__u2022_/* $VF was: spr┨• */(s, 2, achar, abyte, j);
            sprsvj sprsvj = new sprsvj(datainputstream, cipher);
            sprwil sprwil = new sprwil();
            sprhal sprhal = new sprhal(sprsvj, sprwil);
            this.spr_u215F__u2031_/* $VF was: spr⅟‱ */(sprhal);
            byte[] abyte4 = new byte[sprwil.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
            boolean flag1 = true;
            byte[] abyte1 = abyte4;
            sprwil.spr_u257E_/* $VF was: spr╾ */(abyte4, 0);
            abyte4 = new byte[sprwil.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
            flag1 = true;
            byte[] abyte2 = abyte4;
            sprkqe.spr_u222F__u201D_/* $VF was: spr∯” */(sprsvj, abyte2);
            if (!sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte1, abyte2)) {
               this.spr_u203B_.clear();
               throw new IOException(sprvuca.spr_u2156__u201C_/* $VF was: spr⅖“ */("D%v\u0013{/}%/)a4j'}){9/#g%l+/&n)c%kn"));
            }
         } else {
            throw new IOException(sprvuca.spr_u2156__u201C_/* $VF was: spr⅖“ */("D%v`|4`2j`l/}2z0{%kn"));
         }
      }
   }

   public sprwwi() {
      super(1);
   }
}
