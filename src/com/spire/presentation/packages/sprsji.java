package com.spire.presentation.packages;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;

public class sprsji extends sprpfi {
   private byte[] spr_u2031_;

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         try {
            sproug sproug = (sproug)sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte);
            this.engineInit(sproug.spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
         } catch (Exception exception) {
            throw new IOException(
               new StringBuilder().insert(0, sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */(",k\nv\u0019g\u0000|\u00073\rv\n|\rz\u0007tS3")).append(exception).toString()
            );
         }
      } else if (s.equals(sprcvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017C\u0012"))) {
         this.engineInit(abyte);
      } else {
         throw new IOException(
            sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u0007x\u0007|\u001e}Ic\ba\b~\fg\fa\u001a3\u000f|\u001b~\bgIz\u00073 EIc\ba\b~\fg\fa\u001a3\u0006q\u0003v\ng")
         );
      }
   }

   @Override
   public byte[] engineGetEncoded(String s) throws IOException {
      if (this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         return new sprfvg(this.engineGetEncoded(sprcvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017C\u0012"))).spr_u2018_/* $VF was: spr‘ */();
      } else {
         return s.equals(sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("A(D")) ? sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_) : null;
      }
   }

   @Override
   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass != IvParameterSpec.class && oclass != AlgorithmParameterSpec.class) {
         throw new InvalidParameterSpecException(sprcvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("w+i+m2ler$p$o v peq5g&\"5c6q fev*\"\fTer$p$o v p6\"*`/g&vk"));
      } else {
         return new IvParameterSpec(this.spr_u2031_);
      }
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      if (abyte.length % 8 != 0 && abyte[0] == 4 && abyte[1] == abyte.length - 2) {
         abyte = ((sproug)sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
      }

      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   @Override
   public String engineToString() {
      return sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z?39r\u001br\u0004v\u001dv\u001b`");
   }

   @Override
   public byte[] engineGetEncoded() throws IOException {
      return this.engineGetEncoded("ASN.1");
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (!(algorithmparameterspec instanceof IvParameterSpec)) {
         throw new InvalidParameterSpecException(
            sprcvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("K3R$p$o v p\u0016r aep s0k7g!\"1mek+k1k$n,q \"$\"\fTer$p$o v p6\"$n\"m7k1j(\"5c7c(g1g7qem'h a1")
         );
      }

      this.spr_u2031_ = ((IvParameterSpec)algorithmparameterspec).getIV();
   }
}
