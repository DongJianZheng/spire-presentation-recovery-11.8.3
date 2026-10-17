package com.spire.presentation.packages;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;

public class sprgfc extends spruec {
   @Override
   public void engineStore(OutputStream outputstream, char[] achar) throws IOException {
      DataOutputStream dataoutputstream = new DataOutputStream(outputstream);
      byte[] abyte2 = new byte[20];
      boolean flag = true;
      byte[] abyte = abyte2;
      int i = 1024 + (this.spr_u2031_.nextInt() & 1023);
      this.spr_u2031_.nextBytes(abyte);
      dataoutputstream.writeInt(this.spr_u2019_);
      dataoutputstream.writeInt(abyte.length);
      dataoutputstream.write(abyte);
      dataoutputstream.writeInt(i);
      Cipher cipher = this.spr_u2528__u2022_/* $VF was: spr┨• */("PBEWithSHAAndTwofish-CBC", 1, achar, abyte, i);
      CipherOutputStream cipheroutputstream = new CipherOutputStream(dataoutputstream, cipher);
      sprkgd sprkgd = new sprkgd(new sprlid());
      this.spr_u215A__u2031_/* $VF was: spr⅚‱ */(new spruva(cipheroutputstream, sprkgd));
      byte[] abyte1 = sprkgd.spr_u2525_/* $VF was: spr┥ */();
      cipheroutputstream.write(abyte1);
      cipheroutputstream.close();
   }

   public sprgfc() {
      super(1);
   }

   @Override
   public void engineLoad(InputStream inputstream, char[] achar) throws IOException {
      this.spr_u201D_.clear();
      if (inputstream != null) {
         DataInputStream datainputstream;
         int i;
         if ((i = (datainputstream = new DataInputStream(inputstream)).readInt()) != 2 && i != 0 && i != 1) {
            throw new IOException(spruao.spr_u2156__u201C_/* $VF was: spr⅖“ */("bdZxR6CsGe\\y[6Zp\u0015}Po\u0015eAyGs\u001b"));
         }

         byte[] abyte3 = new byte[datainputstream.readInt()];
         boolean flag = true;
         byte[] abyte = abyte3;
         if (abyte3.length != 20) {
            throw new IOException(sprylaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("@Wr\u0012xFd@n\u0012h]y@~B\u007fWo\u001c"));
         }

         datainputstream.readFully(abyte);
         int j;
         if ((j = datainputstream.readInt()) >= 0 && j <= 4096) {
            String s;
            sprgfc sprgfc;
            if (i == 0) {
               s = sprylaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("}gV[pNebFcaCsJ\\of|]m[xZ&qIq");
               sprgfc = this;
            } else {
               s = "PBEWithSHAAndTwofish-CBC";
               sprgfc = this;
            }

            Cipher cipher = sprgfc.spr_u2528__u2022_/* $VF was: spr┨• */(s, 2, achar, abyte, j);
            CipherInputStream cipherinputstream = new CipherInputStream(datainputstream, cipher);
            sprlid sprlid = new sprlid();
            sprwjd sprwjd = new sprwjd(cipherinputstream, sprlid);
            this.spr_u215F__u2031_/* $VF was: spr⅟‱ */(sprwjd);
            byte[] abyte4 = new byte[sprlid.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
            boolean flag1 = true;
            byte[] abyte1 = abyte4;
            sprlid.spr_u257E_/* $VF was: spr╾ */(abyte4, 0);
            abyte4 = new byte[sprlid.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
            flag1 = true;
            byte[] abyte2 = abyte4;
            sprbsa.spr_u222F__u201D_/* $VF was: spr∯” */(cipherinputstream, abyte2);
            if (!sprzra.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte1, abyte2)) {
               this.spr_u201D_.clear();
               throw new IOException(spruao.spr_u2156__u201C_/* $VF was: spr⅖“ */("]PofbZdP6\\xAsRd\\bL6V~Pu^6Sw\\zPr\u001b"));
            }
         } else {
            throw new IOException(spruao.spr_u2156__u201C_/* $VF was: spr⅖“ */("]Po\u0015eAyGs\u0015uZdGcEbPr\u001b"));
         }
      }
   }
}
