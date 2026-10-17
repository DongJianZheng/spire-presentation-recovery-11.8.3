package com.spire.presentation.packages;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;

public abstract class sprboi extends sprpfi {
   private sprlem spr_u201D_ = sprqo.spr_uFEFF__u2014_;
   private byte[] spr_u2031_;

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (algorithmparameterspec instanceof IvParameterSpec) {
         this.spr_u2031_ = ((IvParameterSpec)algorithmparameterspec).getIV();
      } else if (algorithmparameterspec instanceof sprprh) {
         this.spr_u2031_ = ((sprprh)algorithmparameterspec).spr_u252A_/* $VF was: spr┪ */();

         try {
            this.spr_u201D_ = spr_u2551__u233E_/* $VF was: spr║⌾ */(((sprprh)algorithmparameterspec).spr_u251D__uFE34_/* $VF was: spr┝︴ */());
         } catch (IllegalArgumentException illegalargumentexception) {
            throw new InvalidParameterSpecException(illegalargumentexception.getMessage());
         }
      } else {
         throw new InvalidParameterSpecException(
            sprbeea.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "0T)C\u000bC\u0014G\rG\u000bq\tG\u001a\u0002\u000bG\bW\u0010P\u001cFYV\u0016\u0002\u0010L\u0010V\u0010C\u0015K\nGYCYk/\u0002\tC\u000bC\u0014G\rG\u000bQYC\u0015E\u0016P\u0010V\u0011OYR\u0018P\u0018O\u001cV\u001cP\n\u0002\u0016@\u0013G\u001aV"
            )
         );
      }
   }

   public static sprlem spr_u25A8__u233C_/* $VF was: spr▨⌼ */(String s) {
      sprlem sprlem = null;
      if (s != null) {
         sprlem = (sprlem)sprwpi.spr_u2584__u2022_/* $VF was: spr▄• */().get(sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s));
      }

      if (sprlem == null) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprcqy.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\n\u0010\n\u0014\u0013\u0015D(&4<[\n\u001a\t\u001e^[")).append(s).toString()
         );
      } else {
         return sprlem;
      }
   }

   public static sprlem spr_u2551__u233E_/* $VF was: spr║⌾ */(byte[] abyte) {
      return spr_u25A8__u233C_/* $VF was: spr▨⌼ */(spruml.spr_u251D__u244A_/* $VF was: spr┝⑊ */(abyte));
   }

   @Override
   public final byte[] engineGetEncoded(String s) throws IOException {
      if (this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         return this.spr_u222D__u233E_/* $VF was: spr∭⌾ */();
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprbeea.spr_u2156__u201C_/* $VF was: spr⅖“ */(",L\u0012L\u0016U\u0017\u0002\tC\u000bC\u0014G\rG\u000b\u0002\u001fM\u000bO\u0018VC\u0002"))
               .append(s)
               .toString()
         );
      }
   }

   @Override
   public final void engineInit(byte[] abyte, String s) throws IOException {
      if (abyte == null) {
         throw new NullPointerException(
            sprcqy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ">\n\u0018\u000b\u001f\u0001\u001fD\u000b\u0005\t\u0005\u0016\u0001\u000f\u0001\t\u0017[\u0007\u001a\n\u0015\u000b\u000fD\u0019\u0001[\n\u000e\b\u0017"
            )
         );
      }

      if (this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         try {
            this.spr_u251C__u233E_/* $VF was: spr├⌾ */(abyte);
         } catch (IOException ioexception) {
            throw ioexception;
         } catch (Exception exception) {
            throw new IOException(
               new StringBuilder()
                  .insert(0, sprbeea.spr_u2156__u201C_/* $VF was: spr⅖“ */(")C\u000bC\u0014G\rG\u000b\u0002\tC\u000bQ\u0010L\u001e\u0002\u001fC\u0010N\u001cFC\u0002"))
                  .append(exception.getMessage())
                  .toString()
            );
         }
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(
                  0,
                  sprcqy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "1\u0015\u000f\u0015\u000b\f\n[\u0014\u001a\u0016\u001a\t\u001e\u0010\u001e\u0016[\u0002\u0014\u0016\u0016\u0005\u000f^["
                  )
               )
               .append(s)
               .toString()
         );
      }
   }

   public byte[] spr_u222D__u233E_/* $VF was: spr∭⌾ */() throws IOException {
      return new sprvom(this.spr_u2031_, this.spr_u201D_).spr_u2018_/* $VF was: spr‘ */();
   }

   @Override
   public final void engineInit(byte[] abyte) throws IOException {
      this.engineInit(abyte, "ASN.1");
   }

   public abstract void spr_u251C__u233E_/* $VF was: spr├⌾ */(byte[] abyte) throws IOException;

   @Override
   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass == IvParameterSpec.class) {
         return new IvParameterSpec(this.spr_u2031_);
      } else if (oclass != sprprh.class && oclass != AlgorithmParameterSpec.class) {
         throw new InvalidParameterSpecException(
            new StringBuilder()
               .insert(
                  0,
                  sprbeea.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "c\u0015E\u0016P\u0010V\u0011O)C\u000bC\u0014G\rG\u000bq\tG\u001a\u0002\u0017M\r\u0002\u000bG\u001aM\u001eL\u0010X\u001cFC\u0002"
                  )
               )
               .append(oclass.getName())
               .toString()
         );
      } else {
         return new sprprh(this.spr_u201D_, this.spr_u2031_);
      }
   }

   @Override
   public final byte[] engineGetEncoded() throws IOException {
      return this.engineGetEncoded("ASN.1");
   }
}
